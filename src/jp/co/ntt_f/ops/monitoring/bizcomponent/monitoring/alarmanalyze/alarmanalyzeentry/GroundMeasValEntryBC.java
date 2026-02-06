package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.alarmanalyzeentry;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.eis.node.MsgAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.common.AbstractAlarmInfoGroup;
import jp.co.ntt_f.ops.message.eis.node.group.MeasValAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.group.MeasValAlarmInfoList;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.EditMsgAlarmInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.ntt_f.ops.monitoring.common.message.group.EditAlarmInfoList;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 地気計測値登録処理クラスです。</p>
 * <p>[詳 細] 地気警報情報に含まれる計測値を警報計測値履歴テーブルに登録します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] 2006/02/17 CWK2-0089 SI3 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伴 宏瑛
 * @author 2006/2/20 伴 宏瑛 CWK2-0089 SI3 バグ修正
 */
public final class GroundMeasValEntryBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GroundMeasValEntryBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "地気計測値登録処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(GroundMeasValEntryBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public GroundMeasValEntryBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // 前回処理した監視装置ＩＤ
        String strBeforeSotiId = "";
        // 前回処理した警報計測値グループＩＤ
        long lngBeforeKeisokuGid = NullValueConstants.LONG_NULL;
        // 最後に処理した計測値一覧の場所
        int intMeasValLastIndex = 0;


        // コネクションの取得
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // 計測値履歴地気登録処理クラスのインスタンスを作成
        MeasValHistoryGroundEntryDAO measValHistoryGroundEntryDAO
            = new MeasValHistoryGroundEntryDAO(null);

        // 編集用警報情報電文の取得
        EditMsgAlarmInfoBO editMsgAlarmInfoBO
            = (EditMsgAlarmInfoBO)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);

        // 警報一覧を取得
        EditAlarmInfoList editAlarmInfoList = editMsgAlarmInfoBO.getEditAlarmInfoList();

        // 警報数を取得
        int intEditAlarmCount = editAlarmInfoList.size();

        // 警報情報電文の取得
        MsgAlarmInfoBO msgAlarmInfoBO = (MsgAlarmInfoBO)context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        // 計測値一覧を取得
        MeasValAlarmInfoList measValAlarmInfoList = msgAlarmInfoBO.getMeasValAlarmInfoList();

        // 計測値数を取得
        int intMeasValCount = measValAlarmInfoList.size();

// CWK2-0089 SI3 追加行
        try {

        // 以下、警報数分だけ繰り返す
        for (int i = 0; i < intEditAlarmCount; i++) {

            // 編集用警報情報を取得
            AbstractEditAlarmInfoGroup editAlarmInfoGroup = editAlarmInfoList.get(i);

            // 警報情報を取得
            AbstractAlarmInfoGroup alarmInfoGroup = editAlarmInfoGroup.getAlarmInfoGroup();

            // 地気以外の警報であれば処理しない
            if (!alarmInfoGroup.getKeihoSibtCd().isGround()) {
                continue;
            }

            // 判定後発生・復旧フラグが発生または復旧でなければ処理しない
            if (editAlarmInfoGroup.getHanteiHeHuFlg() != HeHuFlgConstants.GENERATING
                    && editAlarmInfoGroup.getHanteiHeHuFlg() != HeHuFlgConstants.RESTORATION) {
                continue;
            }

            // 監視装置ＩＤを取得
            String strSotiId = alarmInfoGroup.getSotiId().getValue();

            // 前回処理した監視装置ＩＤと同じ場合
            if (strSotiId.equals(strBeforeSotiId)) {

                // 同じ警報計測値グループＩＤを設定
                editAlarmInfoGroup.setKeisokuGid(lngBeforeKeisokuGid);

                // 次の警報の処理へ移る
                continue;
            }

            // 計測値一覧から警報情報の監視装置ＩＤと一致する計測値を検索
            for (int intMeasValIndex = intMeasValLastIndex; intMeasValIndex < intMeasValCount; intMeasValIndex++) {

                // 計測値情報を取得
                MeasValAlarmInfoBO measValAlarmInfoBO
                    = (MeasValAlarmInfoBO)measValAlarmInfoList.get(intMeasValIndex);

                // 計測値情報の監視装置ＩＤと警報情報の監視装置ＩＤが一致した場合
                if (measValAlarmInfoBO.getSotiIdKeisoku().getValue().equals(strSotiId)) {

// CWK2-0089 SI3 削除行
//                  try {
                        // 警報計測値グループＩＤを採番
                        lngBeforeKeisokuGid = OracleSequenceGenerator.nextLongValue(conn, "A_KEISOKU_GID_SEQ");

                        MHH.debug("警報計測値グループＩＤを採番=" + lngBeforeKeisokuGid);
// CWK2-0089 SI3 削除開始
//                  } catch (SQLException e) {
//                      throw new BusinessComponentException(e.getMessage(), e);
//                  }
// CWK2-0089 SI3 削除終了

                    // 警報計測値グループＩＤを設定
                    editAlarmInfoGroup.setKeisokuGid(lngBeforeKeisokuGid);

                    // 計測値履歴地気登録用ＢＯを作成
                    MeasValHistoryGroundEntryBO measValHistoryGroundEntryBO
                        = new MeasValHistoryGroundEntryBO();
                    // 警報計測値グループＩＤを設定
                    measValHistoryGroundEntryBO.setKeisokuGid(lngBeforeKeisokuGid);

                    // 処理を行う監視装置ＩＤを保持
                    strBeforeSotiId = strSotiId;

                    // 以降の同監視装置ＩＤの計測値について処理を行う
                    for (; intMeasValIndex < intMeasValCount; intMeasValIndex++) {

                        // 計測値情報を取得
                        measValAlarmInfoBO = (MeasValAlarmInfoBO)measValAlarmInfoList.get(intMeasValIndex);

                        // 計測値情報の監視装置ＩＤと警報情報の監視装置ＩＤが一致しなかった場合
                        if (!measValAlarmInfoBO.getSotiIdKeisoku().getValue().equals(strSotiId)) {
                            // 次の監視装置ＩＤの計測値の処理へ移る
                            break;
                        }

                        // 計測値履歴地気登録用ＢＯに計測値情報を設定
                        measValHistoryGroundEntryBO.setMeasValAlarmInfoBO(measValAlarmInfoBO);

// CWK2-0089 SI3 削除行
//                      try {
                            // 警報計測値履歴Ｅに設定値を登録
                            measValHistoryGroundEntryDAO.insert(conn, measValHistoryGroundEntryBO);
// CWK2-0089 SI3 削除開始
//                      } catch (SQLException e) {
//                          throw new BusinessComponentException(e.getMessage(), e);
//                      }
// CWK2-0089 SI3 削除終了

                    }

                    intMeasValLastIndex = intMeasValIndex;

                    // 次の警報情報の処理へ移る
                    break;
                }

            }

        }

// CWK2-0089 SI3 追加開始
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
// CWK2-0089 SI3 追加終了

    }

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }

}

/*
 * $Log: GroundMeasValEntryBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

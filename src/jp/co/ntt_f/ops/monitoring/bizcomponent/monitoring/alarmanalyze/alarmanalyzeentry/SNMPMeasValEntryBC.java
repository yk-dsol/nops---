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
 * <p>[概 要] ＳＮＭＰ計測値登録処理クラスです。</p>
 * <p>[詳 細] ＳＮＭＰ警報情報に含まれる計測値を警報計測値履歴テーブルに登録します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] 2006/02/17 CWK2-0089 SI3 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伴 宏瑛
 * @author 2006/2/20 伴 宏瑛 CWK2-0089 SI3 バグ修正
 */
public final class SNMPMeasValEntryBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SNMPMeasValEntryBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＳＮＭＰ計測値登録処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SNMPMeasValEntryBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SNMPMeasValEntryBC(BusinessComponentContext context) {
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

        // 地気警報の計測値の登録済みかを示すフラグ
        boolean blnGroundRegistered = false;
        // 地気警報の警報計測値グループＩＤ
        long lngGroundKeisokuGid = NullValueConstants.LONG_NULL;


        // コネクションの取得
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // 計測値履歴計測しきい値登録処理クラスのインスタンスを作成
        MeasValHistoryMeasThrhldEntryDAO measValHistoryMeasThrhldEntryDAO
            = new MeasValHistoryMeasThrhldEntryDAO(null);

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

        // 計測値が１件も無い場合
        if (intMeasValCount <= 0) {
            // 地気計測値登録は登録済みとする
            blnGroundRegistered = true;
        }

// CWK2-0089 SI3 追加行
        try {

        // 以下、警報数分だけ繰り返す
        for (int i = 0; i < intEditAlarmCount; i++) {

            // 編集用警報情報を取得
            AbstractEditAlarmInfoGroup editAlarmInfoGroup = editAlarmInfoList.get(i);

            // 判定後発生・復旧フラグが発生または復旧でなければ処理しない
            if (editAlarmInfoGroup.getHanteiHeHuFlg() != HeHuFlgConstants.GENERATING
                    && editAlarmInfoGroup.getHanteiHeHuFlg() != HeHuFlgConstants.RESTORATION) {
                continue;
            }

            // 警報情報を取得
            AbstractAlarmInfoGroup alarmInfoGroup = editAlarmInfoGroup.getAlarmInfoGroup();

            if (alarmInfoGroup.getKeihoSibtCd().isGround()) {

                // 地気警報の場合

                // 既に地気の計測値を登録済みの場合
                if (blnGroundRegistered) {

                    // 先に処理した時の地気警報の警報計測値グループＩＤを設定
                    editAlarmInfoGroup.setKeisokuGid(lngGroundKeisokuGid);

                } else {

                    // 初回の地気計測値登録処理

// CWK2-0089 SI3 削除行
//                  try {
                        // 警報計測値グループＩＤを採番
                        lngGroundKeisokuGid = OracleSequenceGenerator.nextLongValue(conn, "A_KEISOKU_GID_SEQ");

                        MHH.debug("警報計測値グループＩＤを採番=" + lngGroundKeisokuGid);
// CWK2-0089 SI3 削除開始
//                  } catch (SQLException e) {
//                      throw new BusinessComponentException(e.getMessage(), e);
//                  }
// CWK2-0089 SI3 削除終了

                    // 計測値履歴地気登録用ＢＯを作成
                    MeasValHistoryGroundEntryBO measValHistoryGroundEntryBO
                        = new MeasValHistoryGroundEntryBO();
                    // 警報計測値グループＩＤを設定
                    measValHistoryGroundEntryBO.setKeisokuGid(lngGroundKeisokuGid);

                    // 計測値履歴地気登録処理クラスのインスタンスを作成
                    MeasValHistoryGroundEntryDAO measValHistoryGroundEntryDAO
                        = new MeasValHistoryGroundEntryDAO(null);

                    // すべての計測値情報について処理を行う
                    for (int j = 0; j < intMeasValCount; j++) {

                        // 計測値情報を取得
                        MeasValAlarmInfoBO measValAlarmInfoBO = (MeasValAlarmInfoBO)measValAlarmInfoList.get(j);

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

                    // 地気警報の警報計測値グループＩＤを設定
                    editAlarmInfoGroup.setKeisokuGid(lngGroundKeisokuGid);

                    // 地気計測値登録は登録済みとする
                    blnGroundRegistered = true;
                }

                continue;
            } else if (alarmInfoGroup.getKeihoSibtCd().isMeasThrhld()) {

                // 計測しきい値警報の場合

                // 警報計測値グループＩＤ
                long lngKeisokuGid;

// CWK2-0089 SI3 削除行
//              try {
                    // 警報計測値グループＩＤを採番
                    lngKeisokuGid = OracleSequenceGenerator.nextLongValue(conn, "A_KEISOKU_GID_SEQ");

                    MHH.debug("警報計測値グループＩＤを採番=" + lngKeisokuGid);
// CWK2-0089 SI3 削除開始
//              } catch (SQLException e) {
//                  throw new BusinessComponentException(e.getMessage(), e);
//              }
// CWK2-0089 SI3 削除終了

                // 警報計測値グループＩＤを設定
                editAlarmInfoGroup.setKeisokuGid(lngKeisokuGid);

// CWK2-0089 SI3 削除行
//              try {
                    // 警報計測値履歴Ｅに設定値を登録
                    measValHistoryMeasThrhldEntryDAO.insert(conn, editAlarmInfoGroup);
// CWK2-0089 SI3 削除開始
//              } catch (SQLException e) {
//                  throw new BusinessComponentException(e.getMessage(), e);
//              }
// CWK2-0089 SI3 削除終了

                continue;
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
 * $Log: SNMPMeasValEntryBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

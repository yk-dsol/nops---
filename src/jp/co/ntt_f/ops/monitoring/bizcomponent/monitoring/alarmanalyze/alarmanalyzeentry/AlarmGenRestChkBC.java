package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.alarmanalyzeentry;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.message.eis.node.common.AbstractAlarmInfoGroup;
import jp.co.ntt_f.ops.message.eis.node.items.HeHuFlg;
import jp.co.ntt_f.ops.message.eis.node.items.KeihoSistCd;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.EditMsgAlarmInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.ntt_f.ops.monitoring.common.message.group.EditAlarmInfoList;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 警報発生／復旧チェック処理クラスです。</p>
 * <p>[詳 細] 編集用警報情報電文に含まれる編集用警報情報に対して、
 *            発生・復旧が妥当であるかをチェックします。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] 2006/01/26 CWK2-0018 SI3 対応。
 *            2006/02/17 CWK2-0089 SI3 対応。
 *            2006/06/02 CWK2-0065 PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伴 宏瑛
 * @author 2006/2/20 伴 宏瑛 CWK2-0089 SI3 バグ修正
 * @author 2006/06/05 津崎 真一 CWK2-0065 PT2 対応により追加
 */
public final class AlarmGenRestChkBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmGenRestChkBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報発生／復旧チェック処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(AlarmGenRestChkBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public AlarmGenRestChkBC(BusinessComponentContext context) {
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

        // コネクションの取得
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // 編集用警報情報電文の取得
        EditMsgAlarmInfoBO editMsgAlarmInfoBO
            = (EditMsgAlarmInfoBO)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);

        // 警報一覧を取得
        EditAlarmInfoList editAlarmInfoList
            = editMsgAlarmInfoBO.getEditAlarmInfoList();

        UdgenAlarmGenRestGetDAO udgenAlarmGenRestGetDAO = new UdgenAlarmGenRestGetDAO(null);
        List lst;

// CWK2-0089 SI3 追加行
        try {

        // 警報一件ごとにループ
        for (int i = 0; i < editAlarmInfoList.size(); i++) {

            // 編集用警報情報を取得
            AbstractEditAlarmInfoGroup editAlarmInfoGroup
                = editAlarmInfoList.get(i);

            // 警報情報を取得
            AbstractAlarmInfoGroup alarmInfoGroup
                = editAlarmInfoGroup.getAlarmInfoGroup();

            // Ｔｒａｐ警報の場合は処理しない
            if (alarmInfoGroup.getMsgKind().isSnmpTrap()) {

                if (MHH.isDebug()) {
                    MHH.debug("発生復旧:Trap警報未処理:" + editAlarmInfoGroup);
                }

                // 次の警報の処理に移る
                continue;
            }

            // 警報識別詳細ＣＤを取得
            KeihoSistCd keihoSistCd = alarmInfoGroup.getKeihoSistCd();

            // 次の警報については処理しない
            //   ・時間しきい値１警報
            //   ・時間しきい値２警報
            //   ・ＲＥ通信異常警報
            //   ・装置通信異常警報
            //   ・ＲＥ・Ｕ通信異常警報
            //   ・ＳＮＭＰ装置通信異常警報
// CWK2-0065 PT2 追加行
            //   ・業務規制
            //   ・基板異常警報（通信異常を伴うもののみ）
            if (keihoSistCd.isTimeThrhld1()
                    || keihoSistCd.isTimeThrhld2()
                    || keihoSistCd.isReCommTrbl()
                    || keihoSistCd.isEquipCommTrbll()
                    || alarmInfoGroup.getTikitansiSbtCd().isREUTrbl()
                    || keihoSistCd.isSnmpCommTrbl()
// CWK2-0065 PT2 追加行
                    || keihoSistCd.isRglt()
                    || (keihoSistCd.isSubstrtTrbl() && alarmInfoGroup.getKeihouSbtCd().isCommTrbl())) {

                if (MHH.isDebug()) {
                    MHH.debug("発生復旧:対象外警報未処理:" + editAlarmInfoGroup);
                }

                // 次の警報の処理に移る
                continue;
            }

            // 発生中警報Ｅより警報ＩＤを取得
// CWK2-0089 SI3 削除行
//          try {

                lst = (List)udgenAlarmGenRestGetDAO.select(conn, alarmInfoGroup);

// CWK2-0089 SI3 削除開始
//          } catch (SQLException e) {
//              throw new BusinessComponentException(e.getMessage(), e);
//          }
// CWK2-0089 SI3 削除終了

            // 発生・復旧フラグを取得
            HeHuFlg heHuFlg = alarmInfoGroup.getHeHuFlg();

            // 警報ＩＤが取得できなかった場合
            if (lst.isEmpty()) {
                // 発生・復旧フラグが発生の場合
                if (heHuFlg.isGen()) {
                    // 判定後発生・復旧フラグに発生を設定
                    editAlarmInfoGroup.setHanteiHeHuFlg((byte)HeHuFlgConstants.GENERATING);
                    if (MHH.isDebug()) {
                        MHH.debug("発生復旧:復旧⇒発生警報:" + editAlarmInfoGroup);
                    }
                } else {
                    if (MHH.isDebug()) {
                        MHH.debug("発生復旧:発生＝発生警報:" + editAlarmInfoGroup);
                    }
                }
            } else {
                // 発生・復旧フラグが復旧またはnullの場合
                if (heHuFlg.isRest() || heHuFlg.isNull()) {
                    // 判定後発生・復旧フラグに復旧を設定
                    editAlarmInfoGroup.setHanteiHeHuFlg((byte)HeHuFlgConstants.RESTORATION);
                    // 取得した警報ＩＤを設定
                    editAlarmInfoGroup.setHAKeihoId(((AlarmIdInfoBO)lst.get(0)).getKeihoId());
                    if (MHH.isDebug()) {
                        MHH.debug("発生復旧:発生⇒復旧警報:" + editAlarmInfoGroup);
                    }
                } else {
                    if (MHH.isDebug()) {
                        MHH.debug("発生復旧:復旧＝復旧警報:" + editAlarmInfoGroup);
                    }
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
 * $Log: AlarmGenRestChkBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

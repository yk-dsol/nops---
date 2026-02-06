package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.alarmanalyzenotice;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.comalarmanalyze.CommTrblMaskEndNoticeRecvBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
// CWK2-0116MA 削除行
//import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage.MaskManageBC;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.EditMsgAlarmInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.ntt_f.ops.monitoring.common.message.group.EditAlarmInfoList;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 通信異常マスクタイムアウト処理クラスです。</p>
 * <p>[詳 細] 通信異常管理より電文を受信し、マスク管理機能への処理依頼、
 *            発生中警報の削除と警報履歴の更新を行います。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] 2006/10/27 CWK2-0116 MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 大介
 * @author 2006/10/27 野崎 啓史 CWK2-0116 MA 故障対応
 */
public final class CommTrblMaskTimeoutBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CommTrblMaskTimeoutBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "通信異常マスクタイムアウト処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(CommTrblMaskTimeoutBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public CommTrblMaskTimeoutBC(BusinessComponentContext context) {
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

        IBusinessComponent bc;

        // 編集用警報電文を受取ります。
        EditMsgAlarmInfoBO editMsgAlarmInfoBO
        = (EditMsgAlarmInfoBO)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);

        // コネクションの取得を行います。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        try {

            // 共有警報分析機能へ編集用警報電文を渡して処理を依頼します。
            bc = new CommTrblMaskEndNoticeRecvBC(context);
            bc.action();

            // CWK2-0116MA 削除開始
            //// マスク管理機能へ警報電文を渡して処理を依頼します。
            //bc = new MaskManageBC(context);
            //bc.action();
            // CWK2-0116MA 削除終了

            // 編集用警報情報のリストを取得します。
            EditAlarmInfoList editAlarmInfoLst = editMsgAlarmInfoBO.getEditAlarmInfoList();
            for (int i = 0; i < editAlarmInfoLst.size(); i++) {
                AbstractEditAlarmInfoGroup editAlarmInfoGBO = editAlarmInfoLst.get(i);
                if (MHH.isDebug()) {
                    MHH.debug("|" + FUNCTION_NAME + "|警報情報 >>>" + editAlarmInfoGBO.toString());
                }

                UdgenAlarmDeleteDAO udgenAlarmDeleteDAO = new UdgenAlarmDeleteDAO(null);
                // 発生中警報削除処理です。
                MHH.debug("UdgenAlarmDeleteDAO 起動：");
                udgenAlarmDeleteDAO.delete(conn, editAlarmInfoGBO);

                AlarmHistoryTimeoutUpdDAO alarmHistoryTimeoutUpdDAO = new AlarmHistoryTimeoutUpdDAO(null);
                // 警報履歴更新処理です。
                MHH.debug("alarmHistoryTimeoutUpdDAO 起動：");
                alarmHistoryTimeoutUpdDAO.update(conn, editAlarmInfoGBO, true);
            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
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
 * $Log: CommTrblMaskTimeoutBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

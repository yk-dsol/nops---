package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.alarmanalyzeentry;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.EditMsgAlarmInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] ＳＮＭＰ接続通信サーバ判定機能ビジネスコンポーネントです。</p>
 * <p>[詳 細] ＳＮＭＰ接続通信サーバ判定処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 大介
 */
public class SNMPTargetServerIPJudgeBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SNMPTargetServerIPJudgeBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＳＮＭＰ接続通信サーバ判定";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SNMPTargetServerIPJudgeBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SNMPTargetServerIPJudgeBC(BusinessComponentContext context) {
        super(context);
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

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        try {

            //コネクション取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            //通信サーバから送信された警報情報電文を受信
            AbstractNodeMessage receveMessage =
                (AbstractNodeMessage) context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

            // 編集用警報情報電文の取得
            EditMsgAlarmInfoBO editMsgAlarmInfoBO
                = (EditMsgAlarmInfoBO)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);

            // 編集用警報情報を取得
            AbstractEditAlarmInfoGroup editAlarmInfoGroup
                = editMsgAlarmInfoBO.getEditAlarmInfoList().get(0);

            SNMPTargetServerIPGetDAO serverIPGet = new SNMPTargetServerIPGetDAO(null);
            if (MHH.isDebug()) {
                MHH.debug("SNMPTargetServerIPGetDAO 起動：");
            }
            List serverIPLst = (List)serverIPGet.select(conn, editAlarmInfoGroup);

            if (serverIPLst.size() > 0) {
                String serverIp = (String)serverIPLst.get(0);
                if (!receveMessage.getSenderIpAddress().getValue().equals(serverIp)) {
                    if (MHH.isDebug()) {
                        MHH.debug("装置ＩＤ［" + editAlarmInfoGroup.getAlarmInfoGroup().getSotiId()
                                  + "］は通信サーバＩＰが異なる為、未処理になりました。"
                                  + "【接続通信サーバＩＰ：" + receveMessage.getSenderIpAddress()
                                  + ", 受信電文サーバＩＰ：" + serverIp + "】");
                    }
                    throw new EscapeBusinessComponentException();
                }
            } else {
                // 対象となるセンタ接続装置情報が存在しない場合、ログを出力します。
                String[] messageValue = new String[]{
                              "サーバ管理情報"
                            , ",送信元ＩＰアドレス = " + receveMessage.getSenderIpAddress()
                            + " ,装置ＩＤ = " + editAlarmInfoGroup.getAlarmInfoGroup().getSotiId()};
                writeNoDataLog(messageValue);
                throw new EscapeBusinessComponentException();
            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }
}

/*
 * $Log: SNMPTargetServerIPJudgeBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

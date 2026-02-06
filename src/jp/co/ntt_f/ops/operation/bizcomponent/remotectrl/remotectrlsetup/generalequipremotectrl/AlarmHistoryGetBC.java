package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.generalequipremotectrl;

import java.sql.SQLException;
import java.util.List;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.BillAlarmDispInfo;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.IReplyAlarmHistoryGetParamBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.IReqAlarmHistoryGetParamBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 警報履歴取得処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public final class AlarmHistoryGetBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmHistoryGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報履歴取得処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(AlarmHistoryGetBC.class);


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public AlarmHistoryGetBC(BusinessComponentContext context) {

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

        // クライアント要求電文（共通ヘッダ）の取得
        AbstractCsMessage commonHeader = (AbstractCsMessage) context
                        .get(ICsMessage.REQUEST_MESSAGE_KEY);
        // ユーザＩＤを取得
        String userId = commonHeader.getUserId();

        // 警報履歴取得要求パラメータ
        IReqAlarmHistoryGetParamBO reqParam = (IReqAlarmHistoryGetParamBO) context
                        .get(ICsMessage.REQUEST_MESSAGE_KEY);
        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("***** " + FUNCTION_NAME + "(START) ***** [" + commonHeader.toString() + "]");
        }

        try {
            // コネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // 警報履歴の取得格納クラス生成
            AlarmHistoryGetBO alarmHistoryGetBO = new AlarmHistoryGetBO();
            alarmHistoryGetBO.setBillId(reqParam.getBillId());
            alarmHistoryGetBO.setLastGenDate(reqParam.getLastGenDate());

            // 警報履歴取得処理の実行★DAO★
            AlarmHistoryGetDAO alarmHistoryGetDAO = new AlarmHistoryGetDAO(userId);
            List alarmRelInfoList = (List) alarmHistoryGetDAO.select(conn,
                            alarmHistoryGetBO);
            if (alarmRelInfoList.size() > 0) {
                // 警報履歴取得応答パラメータを取得
                IReplyAlarmHistoryGetParamBO replyParam = (IReplyAlarmHistoryGetParamBO) context
                                .get(ICsMessage.RESPONSE_MESSAGE_KEY);
                replyParam.setBillAlarmDispInfo((BillAlarmDispInfo[]) alarmRelInfoList
                                .toArray(new BillAlarmDispInfo[0]));
                replyParam.setBillAlarmDispCount(alarmRelInfoList.size());
                // コンポーネントコンテキストに警報履歴取得応答パラメータをセット
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, replyParam);
            }
        } catch (SQLException e) {

            throw new BusinessComponentException(e.getMessage(), e);
        } finally {

            // ログ出力
            if (MHH.isDebug()) {
                AbstractCsMessage reply = (AbstractCsMessage) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
                MHH.debug("***** " + FUNCTION_NAME + "(END) ***** [" + reply.toString() + "]");
            }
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
 * $Log: AlarmHistoryGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

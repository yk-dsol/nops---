package jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.noticeinfo.noticeinfo;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.eventhistory.EventHistoryManageBO;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.util.db.EventHistoryUtil;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.NoticeInfoCancelReqBO;
import jp.co.ntt_f.ops.operation.bizcomponent.support.common.operatorfirstactionsupport.AbstractOperatorFirstActionBT;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] アラーム通知解除のビジネストランザクションです。</p>
 * <p>[詳 細] 端末からのアラーム通知解除要求電文を受けた場合に起動され、</p>
 * <p>        アラーム通知解除を行うビジネストランザクションを実装します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2008/01/21 v3_2-35 新規</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/21 米谷 幸城 初版
 */
public final class NoticeInfoCancelBT extends AbstractOperatorFirstActionBT {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NoticeInfoCancelBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "アラーム通知解除機能";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(NoticeInfoCancelBT.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public NoticeInfoCancelBT(BusinessComponentContext context) {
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
     * <p>[概 要] 業務処理を実行します。</p>
     * <p>[詳 細] データベース接続の取得とビジネスコンポーネントの実行を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("▼" + FUNCTION_NAME + " 開始▼");
        }

        // コンテキストからアラーム通知解除要求電文を取得する。
        NoticeInfoCancelReqBO reqMsg = (NoticeInfoCancelReqBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        if (MHH.isDebug()) {
            MHH.debug(" アラーム通知解除要求電文=" + reqMsg);
        }

        DBConnection conn = null;
        try {
            // アラーム通知画面共通処理を実行する。
            doCommonKanniNotice(context, reqMsg);

            // 共通処理結果からDBコネクションを取得する。
            conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // 処理結果が初期値の場合、処理を継続する。
            if (reqMsg.getProcessResult() == null) {
                // アラーム通知解除処理を実行する。
                IBusinessComponent bc = new NoticeInfoCancelBC(context);
                bc.action();

                // 処理が正常終了した場合、コミット
                conn.commit();

                // イベント履歴登録情報の編集
                EventHistoryManageBO sendBo = new EventHistoryManageBO(reqMsg);
                // 項番ID(固定値4)
                sendBo.setItemNumId(EventHistoryManageBO.ITEMNUMID_DELETE);
                // 内部置換文字列
                String[] eventContentsValues = new String[1];
                eventContentsValues[0] = reqMsg.getAlarmNm();
                sendBo.setEventContentsValues(eventContentsValues);

                if (MHH.isDebug()) {
                    MHH.debug("操作履歴登録電文[ " + sendBo.toString() + "]");
                }

                // イベント履歴管理機能に電文を送信
                EventHistoryUtil.addEventHistory(sendBo);

                // 正常終了を設定する。
                reqMsg.setProcessResult(ProcessResultConstants.NORMAL);
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, reqMsg);

            }
        } catch (SQLException ex) {

            // トランザクションをロールバックします。
            rollbackDBConnection(conn);
            throw new BusinessComponentException(ex.getMessage(), ex);

        } catch (BusinessComponentException ex) {

            // トランザクションをロールバックします。
            rollbackDBConnection(conn);
            throw ex;

        } catch (EscapeBusinessComponentException ex) {

            // トランザクションをロールバックします。
            rollbackDBConnection(conn);
            throw ex;

        } finally {

            // コネクションのクローズを行う。
            closeDBConnection(conn, reqMsg);
        }
    }
}

/*
 * $Log: NoticeInfoCancelBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

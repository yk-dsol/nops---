package jp.co.ntt_f.ops.operation.bizcomponent.test.test.remotetestcollect;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.soap.AbstractSoapRequestMessage;
import jp.co.ntt_f.ops.base.message.soap.ISoapMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.operation.common.bizcomponent.soap.AbstractSoapCheckBusinessComponent;
import jp.co.ntt_f.ops.operation.soap.remotetestcollect.ReqRemoteTestEnd;
import jp.co.ntt_f.ops.operation.soap.remotetestcollect.ReqRemoteTestStart;
import jp.co.ntt_f.ops.operation.soap.remotetestcollect.ReqRemoteTestStop;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] SOAP要求電文個別項目チェック処理を実行するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
final class RemoteTestCollectSoapMsgCheckBC extends AbstractSoapCheckBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemoteTestCollectSoapMsgCheckBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SOAP要求電文個別項目チェック処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(RemoteTestCollectSoapMsgCheckBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public RemoteTestCollectSoapMsgCheckBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 入力電文内容チェックを行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        // SOAP要求電文の取得
        AbstractSoapRequestMessage message = (AbstractSoapRequestMessage)
                                              context.get(ISoapMessage.REQUEST_MESSAGE_KEY);

        String[] logMsg = new String[2];

        if (message instanceof ReqRemoteTestStart) {
            // 遠隔試験開始要求電文の場合
            ReqRemoteTestStart req = (ReqRemoteTestStart)message;

            logMsg[0] = "ReqRemoteTestStart";
            if (StringUtil.toNull(StringUtil.rtrim(req.getSotiId())) == null
                                                    || req.getSotiId().length() != 32) {
                logMsg[1] = "sotiId = " + req.getSotiId();

            } else if (StringUtil.toNull(StringUtil.rtrim(req.getShoriNo())) == null
                                                    || req.getShoriNo().length() != 2) {
                logMsg[1] = "shoriNo = " + req.getShoriNo();
            }

        } else if (message instanceof ReqRemoteTestEnd) {
            // 遠隔試験終了要求電文の場合
            ReqRemoteTestEnd req = (ReqRemoteTestEnd)message;

            logMsg[0] = "ReqRemoteTestEnd";
            if (!checkEnsknId(req.getEnsknId())) {
                logMsg[1] = "ensknId = " + req.getEnsknId();
            }

        } else if (message instanceof ReqRemoteTestStop) {
            // 遠隔試験中止要求電文の場合
            ReqRemoteTestStop req = (ReqRemoteTestStop)message;

            logMsg[0] = "ReqRemoteTestStop";
            if (!checkEnsknId(req.getEnsknId())) {
                logMsg[1] = "ensknId = " + req.getEnsknId();
            }

        }

        if (logMsg[1] != null) {
            // エラーログ出力
            writeErrorLogParam(FUNCTION_NAME, message.getUserId(), logMsg);
            throw new EscapeBusinessComponentException();
        }

    }

    /**
     * <p>[概 要] 遠隔試験管理IDの値をチェックします。</p>
     * <p>[詳 細] ①必須チェック、②桁数チェックを行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ensknId 遠隔試験管理ID
     * @return 値が正しい場合はtrue、不正な場合はfalse
     */
    private boolean checkEnsknId(String ensknId) {

        return (StringUtil.toNull(StringUtil.rtrim(ensknId)) != null && ensknId.length() == 16);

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
 * $Log: RemoteTestCollectSoapMsgCheckBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

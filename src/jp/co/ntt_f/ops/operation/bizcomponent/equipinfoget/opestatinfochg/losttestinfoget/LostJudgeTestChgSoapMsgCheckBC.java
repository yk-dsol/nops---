package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.losttestinfoget;

import java.text.SimpleDateFormat;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.soap.AbstractSoapRequestMessage;
import jp.co.ntt_f.ops.base.message.soap.ISoapMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.operation.common.bizcomponent.soap.AbstractSoapCheckBusinessComponent;
import jp.co.ntt_f.ops.operation.soap.lostjudgetestinfochg.ReqLostJudgeTestInfoChg;
import jp.co.ntt_f.ops.operation.soap.lostjudgetestinfochg.ResLostJudgeTestInfoChg;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] SOAP電文個別項目チェッククラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 平田 幸士
 */
final class LostJudgeTestChgSoapMsgCheckBC extends AbstractSoapCheckBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: LostJudgeTestChgSoapMsgCheckBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SOAP電文個別項目チェック処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH
      = MessageHandlerUtil.getMessageHandlingHelper(LostJudgeTestChgSoapMsgCheckBC.class);

    /**
     * 日時のフォーマットです。
     */
    private final SimpleDateFormat df = new SimpleDateFormat("yyyyMMddHHmmss");

    /**
     * 入力電文不正の場合に出力する異常ログのメッセージＩＤです。
     */
    public static final String MESSAGE_ERROR = "LZ00111";


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public LostJudgeTestChgSoapMsgCheckBC(BusinessComponentContext context) {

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
        AbstractSoapRequestMessage message = (AbstractSoapRequestMessage) context
                        .get(ISoapMessage.REQUEST_MESSAGE_KEY);

        try {

            if (MHH.isDebug()) {
                MHH.debug("SOAP電文個別項目チェック処理 開始");
            }

            String[] msgvalues = new String[2];

            if (message instanceof ReqLostJudgeTestInfoChg) {
                // 劣化判定試験情報変更要求電文の場合
                ReqLostJudgeTestInfoChg req = (ReqLostJudgeTestInfoChg) message;

                msgvalues[0] = "ReqLostJudgeTestInfoChg";
                // ユーザＩＤ
                String userId = req.getUserId();

                // 監視装置ＩＤチェック
                String sotiId = req.getSotiId();
                sotiIdCheck(userId, sotiId, msgvalues);

            } else {

                String[] msgvalue = new String[1];
                msgvalue[0] = MESSAGE_ERROR;
                String userId = message.getUserId();
                writeErrorLogParam(FUNCTION_NAME, userId, msgvalue);
                throw new EscapeBusinessComponentException();
            }

            if (MHH.isDebug()) {
                MHH.debug("SOAP電文個別項目チェック処理 正常終了");
            }

        } catch (EscapeBusinessComponentException e) {

                // 劣化判定試験情報変更応答電文の生成
                ResLostJudgeTestInfoChg reply = new ResLostJudgeTestInfoChg();
                // エラー情報をSOAP応答電文へ格納
                reply.editAsFatalErrorMessage();
                // SOAP応答電文をコンポーネントコンテキストに格納
                context.put(ISoapMessage.RESPONSE_MESSAGE_KEY, reply);

            if (MHH.isDebug()) {
                MHH.debug("SOAP電文個別項目チェック処理 エラー終了");
            }
            throw e;
        }
    }

    /**
     * <p>[概 要] 監視装置ＩＤの入力チェックを行います。</p>
     * <p>[詳 細] ①必須チェック、②桁数チェック を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     * @param sotiId 監視装置ＩＤ
     * @param msgvalues 埋め込み文字列
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void sotiIdCheck(String userId, String sotiId, String[] msgvalues)
                    throws EscapeBusinessComponentException {

        boolean errorFlg = false;
        StringBuffer sb = new StringBuffer();
        if (sotiId == null) {
            errorFlg = true;
            sb.append("sotiId = ");
            sb.append(sotiId);
        } else {
            if ((StringUtil.toNull(StringUtil.rtrim(sotiId)) == null)
                            || ((sotiId.getBytes()).length != 32)) {
                errorFlg = true;
                sb.append("sotiId = ");
                sb.append(sotiId);
            }
        }
        if (errorFlg) {
            msgvalues[1] = sb.toString();
            writeErrorLogParam(FUNCTION_NAME, userId, msgvalues);
            throw new EscapeBusinessComponentException();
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
 * $Log: LostJudgeTestChgSoapMsgCheckBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

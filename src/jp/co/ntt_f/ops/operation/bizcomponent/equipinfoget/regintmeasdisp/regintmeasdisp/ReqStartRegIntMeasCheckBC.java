package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdisp;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.rmi.AbstractRmiResponseMessage;
import jp.co.ntt_f.ops.base.message.rmi.IRmiMessage;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.common.bizcomponent.rmi.AbstractRmiCheckBusinessComponent;
import jp.co.ntt_f.ops.operation.rmi.equipinfoget.ReqStartRegIntMeas;

/**
 * <p>[概 要] 定間隔計測開始要求パラメータ個別項目チェック処理を実行するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
public final class ReqStartRegIntMeasCheckBC extends AbstractRmiCheckBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ReqStartRegIntMeasCheckBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "定間隔計測開始要求パラメータ個別項目チェック処理";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public ReqStartRegIntMeasCheckBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 定間隔計測開始要求パラメータ個別項目チェック処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        ReqStartRegIntMeas message = (ReqStartRegIntMeas)context.get(IRmiMessage.REQUEST_MESSAGE_KEY);

        // ビルID
        if (StringUtil.toNull(StringUtil.rtrim(message.getBillId())) == null
                                            || message.getBillId().length() != 32) {
            // エラーログ出力
            writeErrorLogParam(FUNCTION_NAME, message.getUserId(),
                               new String[]{"ReqStartRegIntMeas", "billId = " + message.getBillId()});

            // 応答電文がシステム異常発生を示すよう編集する
            AbstractRmiResponseMessage resMsg = (AbstractRmiResponseMessage)
                                                 context.get(IRmiMessage.RESPONSE_MESSAGE_KEY);
            resMsg.editAsFatalErrorMessage();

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
 * $Log: ReqStartRegIntMeasCheckBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

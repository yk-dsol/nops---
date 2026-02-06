package jp.co.ntt_f.ops.common.bizcomponent.rmi;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.rmi.AbstractRmiRequestMessage;
import jp.co.ntt_f.ops.base.message.rmi.AbstractRmiResponseMessage;
import jp.co.ntt_f.ops.base.message.rmi.IRmiMessage;

/**
 * <p>[概 要] RMI共通ヘッダ項目チェック処理を実行するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
public final class RmiCommonHeaderCheckBC extends AbstractRmiCheckBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RmiCommonHeaderCheckBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "RMI共通ヘッダ項目チェック処理";

    /**
     * パラメータの設定誤りのメッセージIDです。
     */
    private static final String MSG_PARAM_ERROR = "LZ00111";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RmiCommonHeaderCheckBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public RmiCommonHeaderCheckBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] RMI共通ヘッダ項目チェック処理を行います。</p>
     * <p>[詳 細] RMI要求パラメータのヘッダ項目の妥当性を検証します。電文内容が不正な場合は、
     *            パラメータ設定誤りを表すログを出力します</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // 要求パラメータ取得
        AbstractRmiRequestMessage message = (AbstractRmiRequestMessage)
                                             context.get(IRmiMessage.REQUEST_MESSAGE_KEY);

        // ログ出力メッセージ
        String logMsg = null;

        if (!message.isValidIpAddress()) {
            // IPアドレス
            logMsg = "ipAddress = " + message.getIpAddress();

        } else if (!message.isValidSessIdFrameId()) {
            // セッションID + 画面ID
            logMsg = "sessIdFrameId = " + message.getSessIdFrameId();

        } else if (!message.isValidOpcSbtCd()) {
            // 東西OPC識別CD
            logMsg = "opcSbtCd = " + message.getOpcSbtCd();

        } else if (!message.isValidUserId()) {
            // ユーザID
            logMsg = "userId = " + message.getUserId();

        } else if (!message.isValidUserName()) {
            // ユーザ名称
            logMsg = "userName = " + message.getUserName();

        } else if (!message.isValidCompanyNm()) {
            // ユーザ所属会社名
            logMsg = "companyNm = " + message.getCompanyNm();

        } else if (!message.isValidBusyoNm()) {
            // ユーザ所属部署名
            logMsg = "busyoNm = " + message.getBusyoNm();
        }

        if (logMsg != null) {
            // 不正な項目がある場合
            // エラーログ出力
            writeErrorLogParam(getFunctionName(), message.getUserId(),
                               new String[]{getRequestClassName(message), logMsg});

            // 応答電文がシステム異常発生を示すよう編集する
            AbstractRmiResponseMessage resMsg = (AbstractRmiResponseMessage)
                                                 context.get(IRmiMessage.RESPONSE_MESSAGE_KEY);
            resMsg.editAsFatalErrorMessage();

            throw new EscapeBusinessComponentException();
        }
    }

    /**
     * <p>[概 要] RMI要求パラメータクラスのクラス名を取得して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message RMI要求パラメータ
     * @return RMI要求パラメータのクラス名
     */
    private String getRequestClassName(AbstractRmiRequestMessage message) {
        String className = message.getClass().getName();
        return className.substring(className.lastIndexOf(".") + 1);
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
 * $Log: RmiCommonHeaderCheckBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

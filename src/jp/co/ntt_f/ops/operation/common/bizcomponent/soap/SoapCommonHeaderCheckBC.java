package jp.co.ntt_f.ops.operation.common.bizcomponent.soap;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.soap.AbstractSoapRequestMessage;
import jp.co.ntt_f.ops.base.message.soap.ISoapMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import java.io.UnsupportedEncodingException;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;

/**
 * <p>[概 要] SOAP共通ヘッダ項目チェック処理を実行するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 平田 幸士
 */
public final class SoapCommonHeaderCheckBC extends AbstractSoapCheckBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SoapCommonHeaderCheckBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SOAP共通ヘッダ項目チェック処理";

    /**
     * パラメータの設定誤りのメッセージIDです。
     */
    private static final String MSG_PARAM_ERROR = "LZ00111";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH
      = MessageHandlerUtil.getMessageHandlingHelper(SoapCommonHeaderCheckBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SoapCommonHeaderCheckBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public SoapCommonHeaderCheckBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] SOAP共通ヘッダ項目チェック処理を行います。</p>
     * <p>[詳 細] SOAP要求パラメータのヘッダ項目の妥当性を検証します。電文内容が不正な場合は、
     *            パラメータ設定誤りを表すログを出力します</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("SOAP共通ヘッダ項目チェック処理 開始");
        }

        // 要求パラメータ取得
        AbstractSoapRequestMessage message = (AbstractSoapRequestMessage)
                                             context.get(ISoapMessage.REQUEST_MESSAGE_KEY);

        // ログ出力メッセージ
        String logMsg = null;

        if (!isValidIpAddress(message)) {
            // IPアドレス
            logMsg = "ipAddress = " + message.getIpAddress();

        } else if (!isValidSessIdFrameId(message)) {
            // セッションID + 画面ID
            logMsg = "sessIdFrameId = " + message.getSessIdFrameId();

        } else if (!isValidOpcSbtCd(message)) {
            // 東西OPC識別CD
            logMsg = "opcSbtCd = " + message.getOpcSbtCd();

        } else if (!isValidUserId(message)) {
            // ユーザID
            logMsg = "userId = " + message.getUserId();

        } else if (!isValidUserName(message)) {
            // ユーザ名称
            logMsg = "userName = " + message.getUserName();

        } else if (!isValidCompanyNm(message)) {
            // ユーザ所属会社名
            logMsg = "companyNm = " + message.getCompanyNm();

        } else if (!isValidBusyoNm(message)) {
            // ユーザ所属部署名
            logMsg = "busyoNm = " + message.getBusyoNm();
        }

        if (logMsg != null) {
            // 不正な項目がある場合
            // エラーログ出力
            writeErrorLogParam(getFunctionName(), message.getUserId(),
                               new String[]{getRequestClassName(message), logMsg});

            if (MHH.isDebug()) {
                MHH.debug("SOAP共通ヘッダ項目チェック処理 エラー終了");
            }

            throw new EscapeBusinessComponentException();
        }

        if (MHH.isDebug()) {
            MHH.debug("SOAP共通ヘッダ項目チェック処理 正常終了");
        }
    }


    /**
     * <p>[概 要] IPアドレスの妥当性を検証します。</p>
     * <p>[詳 細] 必須チェック、桁数チェックを行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param msg Soapの依頼電文
     * @return 正しい値なら true、そうでなければ false
     */
    public boolean isValidIpAddress(AbstractSoapRequestMessage msg) {
        return (StringUtil.toNull(StringUtil.rtrim(msg.getIpAddress())) != null && msg.getIpAddress().length() <= 39);
    }

    /**
     * <p>[概 要] セッションID + 画面IDの妥当性を検証します。</p>
     * <p>[詳 細] 必須チェック、桁数チェックを行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param msg Soapの依頼電文
     * @return 正しい値なら true、そうでなければ false
     */
    public boolean isValidSessIdFrameId(AbstractSoapRequestMessage msg) {
        return (msg.getSessIdFrameId() != null && msg.getSessIdFrameId().length() == 25);
    }

    /**
     * <p>[概 要] 東西OPC識別CDの妥当性を検証します。</p>
     * <p>[詳 細] 必須チェック、範囲チェックを行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param msg Soapの依頼電文
     * @return 正しい値なら true、そうでなければ false
     */
    public boolean isValidOpcSbtCd(AbstractSoapRequestMessage msg) {
        return (msg.getOpcSbtCd() != null && (msg.getOpcSbtCd().equals(String.valueOf(OpsSbtCdConstants.EAST))
                || msg.getOpcSbtCd().equals(String.valueOf(OpsSbtCdConstants.WEST))));
    }

    /**
     * <p>[概 要] ユーザIDの妥当性を検証します。</p>
     * <p>[詳 細] 必須チェック、桁数チェックを行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param msg Soapの依頼電文
     * @return 正しい値なら true、そうでなければ false
     */
    public boolean isValidUserId(AbstractSoapRequestMessage msg) {
        return (StringUtil.toNull(StringUtil.rtrim(msg.getUserId())) != null && msg.getUserId().length() <= 15);
    }

    /**
     * <p>[概 要] ユーザ名称の妥当性を検証します。</p>
     * <p>[詳 細] 桁数(バイト数)チェックを行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param msg Soapの依頼電文
     * @return 正しい値なら true、そうでなければ false
     */
    public boolean isValidUserName(AbstractSoapRequestMessage msg) {
        if (msg.getUserName() == null) {
            return true;
        }
        return (lengthByte(msg.getUserName()) <= 30);
    }

    /**
     * <p>[概 要] ユーザ所属会社名の妥当性を検証します。</p>
     * <p>[詳 細] 桁数(バイト数)チェックを行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param msg Soapの依頼電文
     * @return 正しい値なら true、そうでなければ false
     */
    public boolean isValidCompanyNm(AbstractSoapRequestMessage msg) {
        if (msg.getCompanyNm() == null) {
            return true;
        }
        return (lengthByte(msg.getCompanyNm()) <= 40);
    }

    /**
     * <p>[概 要] ユーザ所属部署名の妥当性を検証します。</p>
     * <p>[詳 細] 桁数(バイト数)チェックを行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param msg Soapの依頼電文
     * @return 正しい値なら true、そうでなければ false
     */
    public boolean isValidBusyoNm(AbstractSoapRequestMessage msg) {
        if (msg.getBusyoNm() == null) {
            return true;
        }
        return (lengthByte(msg.getBusyoNm()) <= 60);
    }

    /**
     * <p>[概 要] 文字列のバイト数を返します。</p>
     * <p>[詳 細] 文字エンコーディングはMS932です</p>
     * <p>[備 考] 特にありません。</p>
     * @param s 文字列
     * @return 文字列のバイト数
     */
    private int lengthByte(String s) {

        int length = 0;
        try {
            length = s.getBytes("MS932").length;
        } catch (UnsupportedEncodingException e) {
            // 起こりえないので処理しない
        }
        return length;
    }

    /**
     * <p>[概 要] SOAP要求パラメータクラスのクラス名を取得して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message SOAP要求パラメータ
     * @return SOAP要求パラメータのクラス名
     */
    private String getRequestClassName(AbstractSoapRequestMessage message) {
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
 * $Log: SoapCommonHeaderCheckBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */

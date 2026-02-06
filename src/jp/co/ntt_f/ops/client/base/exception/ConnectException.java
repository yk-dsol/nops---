package jp.co.ntt_f.ops.client.base.exception;

import jp.co.ntt_f.ops.client.common.constants.ConnectExceptionKindCdConstants;


/**
 * <p>[概 要] クライアントの接続の例外を格納します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西村 正英
 */
public class ConnectException extends AbstractClientException {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ConnectException.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 接続例外種別 CD です。
     */
    private int connectExceptionKindCd;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 接続例外種別 CD に「デフォルト」を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param exceptionMessage 例外メッセージ
     */
    public ConnectException(String exceptionMessage) {

        super(exceptionMessage);
        this.connectExceptionKindCd = ConnectExceptionKindCdConstants.DEFAULT;
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param exceptionMessage          例外メッセージ
     * @param newConnectExceptionKindCd 接続例外種別 CD
     */
    public ConnectException(String exceptionMessage, int newConnectExceptionKindCd) {

        super(exceptionMessage);
        this.connectExceptionKindCd = newConnectExceptionKindCd;
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 接続例外種別 CD に「デフォルト」を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param cause 例外の原因
     */
    public ConnectException(Throwable cause) {

        super(cause);
        this.connectExceptionKindCd = ConnectExceptionKindCdConstants.DEFAULT;
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param cause                     例外の原因
     * @param newConnectExceptionKindCd 接続例外種別 CD
     */
    public ConnectException(Throwable cause, int newConnectExceptionKindCd) {

        super(cause);
        this.connectExceptionKindCd = newConnectExceptionKindCd;
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param exceptionMessage 例外メッセージ
     * @param cause            例外の原因
     */
    public ConnectException(String exceptionMessage, Throwable cause) {

        super(exceptionMessage, cause);
        this.connectExceptionKindCd = ConnectExceptionKindCdConstants.DEFAULT;
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param exceptionMessage          例外メッセージ
     * @param cause                     例外の原因
     * @param newConnectExceptionKindCd 接続例外種別 CD
     */
    public ConnectException(String exceptionMessage, Throwable cause, int newConnectExceptionKindCd) {

        super(exceptionMessage, cause);
        this.connectExceptionKindCd = newConnectExceptionKindCd;
    }

    /**
     * <p>[概 要] 激甚業務規制中かどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 激甚業務規制中の場合は true、そうでなければ false
     */
    public boolean isSevereRegulated() {

        // 接続例外種別CDが激甚業務規制中の場合
        if (connectExceptionKindCd == ConnectExceptionKindCdConstants.SEVERE_REGULATED) {

            return true;
        }
        return false;
    }
}

/*
 * $Log: ConnectException.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
package jp.co.ntt_f.ops.client.monitoring.exception;

import jp.co.ntt_f.ops.client.base.exception.AbstractClientException;

/**
 * <p>[概 要] 監視画面クライアントの例外クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大畑 康一
 */
public class MonitoringClientException extends AbstractClientException {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitoringClientException.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newExceptionMessage 例外メッセージ
     */
    public MonitoringClientException(String newExceptionMessage) {
        super(newExceptionMessage);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newExceptionMessage 例外メッセージ
     * @param newCause            例外の原因
     */
    public MonitoringClientException(String newExceptionMessage, Throwable newCause) {
        super(newExceptionMessage, newCause);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCause 例外の原因
     */
    public MonitoringClientException(Throwable newCause) {
        super(newCause);
    }

}


/*
 * $Log: MonitoringClientException.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

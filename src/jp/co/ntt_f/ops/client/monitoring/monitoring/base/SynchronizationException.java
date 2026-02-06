package jp.co.ntt_f.ops.client.monitoring.monitoring.base;

import jp.co.ntt_f.ops.client.monitoring.exception.MonitoringClientException;

/**
 * <p>[概 要] 同期オペレーションに失敗したことを示す例外です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public final class SynchronizationException extends MonitoringClientException {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SynchronizationException.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newExceptionMessage 例外メッセージ
     */
    SynchronizationException(String newExceptionMessage) {

        super(newExceptionMessage);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newExceptionMessage 例外メッセージ
     * @param newCause            例外の原因
     */
    SynchronizationException(String newExceptionMessage, Throwable newCause) {
        super(newExceptionMessage, newCause);
    }
}

/*
 * $Log: SynchronizationException.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
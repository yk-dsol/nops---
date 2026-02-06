package jp.co.ntt_f.ops.client.monitoring.monitoring.base;

/**
 * <p>[概 要] 監視業務で使用するイベントのパラメータ情報を表現するインターフェースです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public interface IMonitoringEventParameters {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IMonitoringEventParameters.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] ビル ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル ID
     */
    String getBillId();

    /**
     * <p>[概 要] 発生警報 ID のリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生警報 ID のリスト
     */
    long[] getGenIdList();
}

/*
 * $Log: IMonitoringEventParameters.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
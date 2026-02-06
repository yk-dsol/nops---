package jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailmonitor.powerfailmonitor;

/**
 * <p>[概 要] 停電監視受取パラメータを表現するインターフェースです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/16 v2_2-18 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/16 浅野 智博 初版
 */
public interface IPowerfailMonitorCP {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IPowerfailMonitorCP.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 表示区分（監視情報管理からの起動）を表します。
     */
    int TYPE_MONITOR = 1;

    /**
     * 表示区分（メニューインジケータからの起動）を表します。
     */
    int TYPE_MENU = 2;

    /**
     * <p>[概 要] 表示区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示区分
     */
    int getType();
}

/*
 * $Log: IPowerfailMonitorCP.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

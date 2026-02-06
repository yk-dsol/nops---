package jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailmonitor.powerfailmonitor;

import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;

/**
 * <p>[概 要] 停電監視消去の受け取りパラメータを表現するインターフェースです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/16 v2_2-18 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/16 原口 雅則 初版
 */
public interface IPowerfailMonitorEraseCP {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IPowerfailMonitorEraseCP.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] 処理対象画面クラスのインスタンスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理対象画面クラスのインスタンス
     */
    AbstractFrame getParentFrame();

    /**
     * <p>[概 要] 処理対象の警報情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理対象の警報情報
     */
    PowerfailMonitorAlarmInfo getAlarmInfo();
}

/*
 * $Log: IPowerfailMonitorEraseCP.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

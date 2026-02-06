package jp.co.ntt_f.ops.client.monitoring.base;

import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;


/**
 * <p>[概 要] 監視業務で使用する画面の骨格実装です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西村 正英
 */
public abstract class AbstractMonitoringFrame extends AbstractFrame {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractMonitoringFrame.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 最大化不可で、最小化を指定します。</p>
     * <p>[備 考] 監視業務専用のコンストラクタです。</p>
     * @param iconifiedFlag 最小化フラグ
     */
    protected AbstractMonitoringFrame(boolean iconifiedFlag) {
        super(iconifiedFlag, false, 0);
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 最小化及び最大化可能で、リサイズ時の幅を指定します。</p>
     * <p>[備 考] 監視業務専用のコンストラクタです。</p>
     * @param resizeWidth リサイズ時の幅
     */
    protected AbstractMonitoringFrame(int resizeWidth) {
        super(true, true, resizeWidth);
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 全業務共通のコンストラクタです。</p>
     * @param iconifiedFlag 最小化フラグ
     * @param maximizedFlag 最大化フラグ
     * @param resizeWidth   リサイズ時の幅
     */
    protected AbstractMonitoringFrame(boolean iconifiedFlag, boolean maximizedFlag, int resizeWidth) {
        super(iconifiedFlag, maximizedFlag, resizeWidth);
    }

}


/*
 * $Log: AbstractMonitoringFrame.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
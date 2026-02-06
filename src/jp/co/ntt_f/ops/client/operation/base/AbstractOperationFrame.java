package jp.co.ntt_f.ops.client.operation.base;

import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;


/**
 * <p>[概 要] 制御業務で使用する画面の骨格実装です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西村 正英
 */
public abstract class AbstractOperationFrame extends AbstractFrame {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractOperationFrame.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 最大化不可で、最小化を指定します。</p>
     * <p>[備 考] 制御業務専用のコンストラクタです。</p>
     * @param iconifiedFlag 最小化フラグ
     */
    protected AbstractOperationFrame(boolean iconifiedFlag) {
        super(iconifiedFlag, false, 0);
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 全業務共通のコンストラクタです。</p>
     * @param iconifiedFlag 最小化フラグ
     * @param maximizedFlag 最大化フラグ
     * @param resizeWidth   リサイズ時の幅
     */
    protected AbstractOperationFrame(boolean iconifiedFlag, boolean maximizedFlag, int resizeWidth) {
        super(iconifiedFlag, maximizedFlag, resizeWidth);
    }

}


/*
 * $Log: AbstractOperationFrame.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
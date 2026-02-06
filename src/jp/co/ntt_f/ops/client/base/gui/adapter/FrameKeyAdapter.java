package jp.co.ntt_f.ops.client.base.gui.adapter;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;


/**
 * <p>[概 要] フレームのキーイベントを受け取るためのアダプターです。</p>
 * <p>[詳 細] キーを離したときに対応しています。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西村 正英
 */
public class FrameKeyAdapter extends KeyAdapter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FrameKeyAdapter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public FrameKeyAdapter() {
    }


    /**
     * <p>[概 要] キーを離したときに呼び出されるメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e キーイベント
     */
    public void keyReleased(KeyEvent e) {
    }

}


/*
 * $Log: FrameKeyAdapter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
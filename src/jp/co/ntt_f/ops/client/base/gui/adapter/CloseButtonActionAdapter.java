package jp.co.ntt_f.ops.client.base.gui.adapter;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
// CWK2-0260 PT 対応により追加
import jp.co.ntt_f.ops.client.common.gui.StartUpErrorFrame;


/**
 * <p>[概 要] 閉じるボタンのアクションイベントを受け取るためのアダプターです。</p>
 * <p>[詳 細] 引き数の isRectangleFlg が true の場合に Rectangle を格納します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/2/14 CWK2-0260 PT 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西村 正英
 * @author 2006/2/14 西村 正英 CWK2-0260 PT 対応
 */
public class CloseButtonActionAdapter implements ActionListener {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CloseButtonActionAdapter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 参照するフレームです。
     */
    private AbstractFrame frame;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFrame フレーム
     */
    public CloseButtonActionAdapter(AbstractFrame newFrame) {
        this.frame = newFrame;
    }


    /**
     * <p>[概 要] 閉じるボタンのアクションが発生すると呼び出されます。</p>
     * <p>[詳 細] Rectangle を格納します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    public void actionPerformed(ActionEvent e) {

        // コンポーネントのインスタンスを判定
        if (!(frame instanceof StartUpErrorFrame)) {
            // Rectangleを格納
            ClientUtil.setKeepRectangle(frame.getFunctionId(), frame.getBounds());
        }
        // 画面終了処理
        frame.closeActionPerformed();

    }

}


/*
 * $Log: CloseButtonActionAdapter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
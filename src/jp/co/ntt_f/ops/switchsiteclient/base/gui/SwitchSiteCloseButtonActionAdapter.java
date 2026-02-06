package jp.co.ntt_f.ops.switchsiteclient.base.gui;

import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.gui.StartUpErrorFrame;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * <p>[概 要] サイト切替切り戻し画面の閉じるボタンのアクションイベントを受け取るためのアダプターです。</p>
 * <p>[詳 細] 特にありません。<br>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2017/06/01 III-V1-5-1 新規。</p>
 * <p>Copyright(c) 2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 2017/06/01 土屋 裕児
 */
public class SwitchSiteCloseButtonActionAdapter implements ActionListener {
    
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SwitchSiteCloseButtonActionAdapter.java,v 1.2 2017/06/14 04:42:11 y-tuchiya Exp $";

    /**
     * 参照するフレームです。
     */
    private AbstractFrame frame;

    /**
     * <p>[概 要] コンストラクタ。</p>
     * <p>[詳 細] 画面フレームを取得する。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/01 III-V1-5-1 新規</p>
     * @param newFrame 画面オブジェクト
     */
    public SwitchSiteCloseButtonActionAdapter(AbstractFrame newFrame) {
        this.frame = newFrame;
    }

    /**
     * <p>[概 要] 閉じるボタン押下時の実行処理。</p>
     * <p>[詳 細] 画面側で実装されたclose処理を呼び出す。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/01 III-V1-5-1 新規</p>
     * @param e アクションイベント
     */
    public void actionPerformed(ActionEvent e) {
        
        // コンポーネントのインスタンスを判定
        if (!(frame instanceof StartUpErrorFrame)) {
            // Rectangleを格納
            ClientUtil.setKeepRectangle(frame.getFunctionId(), frame.getBounds());
        }
        // 画面終了処理
        frame.switchSiteCloseActionPerformed();
    }
}

/*
 * $Log: SwitchSiteCloseButtonActionAdapter.java,v $
 * Revision 1.2  2017/06/14 04:42:11  y-tuchiya
 * III-V1-5-1 サイト切替切戻機能 コメント反映(ログ、ダイアログは除く)
 *
 */
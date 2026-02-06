package jp.co.ntt_f.ops.client.base.gui.widgets;

import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
//故障管理ID:0000367 追加開始
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
//故障管理ID:0000367 追加終了
//v2_2-52 追加行
import java.awt.im.InputSubset;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import jp.co.ntt_f.ops.client.base.util.BasePlainDocument;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;


/**
 * <p>[概 要] 汎用テキストエリアです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] 2006/07/31 CWK2-0005FC2 対応。</p>
 * <p>[履 歴] 2006/12/15 v2_2-52 変更
 *            2007/06/04 故障管理ID:0000354 対応
 *            2007/07/31 故障管理ID:0000367 対応
 *            2008/03/04 故障管理ID(v3):0000292 対応</p>
 * <p>Copyright(c) 2005,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 * @author 2006/07/31 西村 正英 CWK2-0005FC2 対応
 * @author 2006/12/15 重井 真   v2_2-52 変更
 * @author 2007/06/04 方頴慧    故障管理ID:0000354 対応
 * @author 2007/07/31 方頴慧    故障管理ID:0000367 対応
 * @author 2008/03/04 田中 壮一 故障管理ID(v3):0000292 対応
 */
public class BaseTextArea extends JScrollPane {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BaseTextArea.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デフォルトの幅です。
     */
    private static final int DEFAULT_WIDTH = 210;

    /**
     * デフォルトの高さです。
     */
    private static final int DEFAULT_HEIGHT = 100;

    /**
     * テキストエリアです。
     */
    private JTextArea ta;

    //v2_2-52 追加開始
    /**
     * IME を自動起動するかどうかを示します。
     */
    //故障管理ID:0000354 修正開始
    //private boolean imeEnabled = false;
    private boolean imeEnabled = true;
    //故障管理ID:0000354 修正終了
    //v2_2-52 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public BaseTextArea() {
        super();
        ta = new JTextArea();
        ta.setLineWrap(true);
        // CWK2-0005FC2 追加開始
        ta.setWrapStyleWord(true);
        // CWK2-0005FC2 追加終了
        ta.setBackground(BaseColorConstants.BACK_WIDGETS_FIELD);
        ta.setForeground(BaseColorConstants.FORE_WIDGETS);
        //v2_2-52 修正開始
        //ta.addFocusListener(new FocusAdapter() {
        //    public void focusGained(FocusEvent e) {
        //
        //        ta.setCaretPosition(0);
        //    }
        //});
        ta.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {

                ta.setCaretPosition(0);

                Character.Subset[] subsets = null;

                if (isImeEnabled()) {
                    subsets = new Character.Subset[] {InputSubset.KANJI};
                }
                ta.getInputContext().setCharacterSubsets(subsets);

            }

            public void focusLost(FocusEvent e) {
                //故障管理ID:0000354 削除行
                //ta.getInputContext().setCharacterSubsets(null);
            }
        });
        //v2_2-52 修正終了
        //故障管理ID:0000367 追加開始
        ta.addKeyListener(new KeyListener() {
            
            public void keyPressed(KeyEvent e) {
                //SHIFT+TABキー フォーカス上移動
                if(e.isShiftDown()){
                    if(e.getKeyCode() == KeyEvent.VK_TAB) {
                        ta.transferFocusBackward();
                        // 故障管理ID(v3):0000292 追加行
                        e.consume();
                    }
                } else {
                    //TABキー フォーカス下移動
                    if(e.getKeyCode() == KeyEvent.VK_TAB) {
                        ta.transferFocus();
                        // 故障管理ID(v3):0000292 変更開始
                        //ta.setTabSize(0);
                        e.consume();
                        // 故障管理ID(v3):0000292 変更終了
                    }
                }
                              
            }
            public void keyReleased(KeyEvent e) {
                
            }
            public void keyTyped(KeyEvent e) {
               
            }
            
        });
        //故障管理ID:0000367 追加終了
        getViewport().add(ta);
        setSize(DEFAULT_WIDTH, DEFAULT_HEIGHT);
    }


    /**
     * <p>[概 要] テキストエリアにテキストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param text テキスト
     */
    public void setText(String text) {
        ta.setText(text);
    }


    /**
     * <p>[概 要] テキストエリアのテキストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テキスト
     */
    public String getText() {
        return ta.getText();
    }


    /**
     * <p>[概 要] テキストエリアを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テキストエリア
     */
    public JTextArea getTextArea() {
        return ta;
    }


    /**
     * <p>[概 要] このコンポーネントが有効かどうかを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param enabled このコンポーネントを有効化する場合は true、そうでない場合は false
     */
    public void setEnabled(boolean enabled) {
        ta.setEnabled(enabled);
        // 有効化する場合
        if (enabled) {
            ta.setBackground(BaseColorConstants.BACK_WIDGETS_FIELD);
        } else {
            ta.setBackground(BaseColorConstants.BACK_WIDGETS_ENABLEDFIELD);
        }
    }


    /**
     * <p>[概 要] 入力状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param arg0 入力状態フラグ
     */
    public void setEditable(boolean arg0) {
        ta.setEditable(arg0);
        // 入力状態フラグを判定
        if (arg0) {
            ta.setBackground(BaseColorConstants.BACK_WIDGETS_FIELD);
        } else {
            ta.setBackground(BaseColorConstants.BACK_WIDGETS_EDITABLEFIELD);
        }
    }


    /**
     * <p>[概 要] 入力可能なバイト数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param limit バイト数
     */
    public void setLimitLen(int limit) {
        ta.setDocument(new BasePlainDocument(limit, false));
    }

    /**
     * <p>[概 要] IME を自動起動するかどうかを返します。</p>
     * <p>[詳 細] このテキストフィールドがフォーカスを取得したときに
     *            IME を自動起動するかどうかを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/12/15 v2_2-52 追加</p>
     * @return IME を自動起動する場合は true、そうでなければ false
     */
    public boolean isImeEnabled() {
        return imeEnabled;
    }

    /**
     * <p>[概 要] IME を自動起動するかどうかを設定します。</p>
     * <p>[詳 細] このテキストフィールドがフォーカスを取得したときに
     *            IME を自動起動するかどうかを設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/12/15 v2_2-52 追加</p>
     * @param b IME を自動起動する場合は true、そうでなければ false
     */
    public void setImeEnabled(boolean b) {
        imeEnabled = b;
    }

}


/*
 * $Log: BaseTextArea.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
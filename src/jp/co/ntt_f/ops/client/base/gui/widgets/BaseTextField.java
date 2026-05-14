package jp.co.ntt_f.ops.client.base.gui.widgets;

import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
//v2_2-52 追加行
import java.awt.im.InputSubset;
import jp.co.ntt_f.ops.client.base.util.AlphaNumericPlainDocument;
import jp.co.ntt_f.ops.client.base.util.BasePlainDocument;
import jp.co.ntt_f.ops.client.base.util.NumericPlainDocument;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
//IV-V1-2-1 変更行
//import com.klg.jclass.field.JCTextField;
import javax.swing.JTextField;

/**
 * <p>[概 要] 汎用テキストフィールドです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JDK 21.0.8</p>
 * <p>[履 歴] 2006/12/15 v2_2-52 変更
 *            2007/06/04 故障管理ID:0000354 対応</p>
 *            2026/03/04 IV-V1-2-1 変更
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 鎌田 佳代子
 * @author 2006/12/15 重井 真 v2_2-52 変更
 * @author 2007/06/04 方頴慧 故障管理ID:0000354 対応
 * @author 2026/03/04 松山勝彦 IV-V1-2-1 変更
 */
//IV-V1-2-1 変更行
//public class BaseTextField extends JCTextField {
public class BaseTextField extends JTextField {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BaseTextField.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デフォルトの幅です。
     */
    private static final int DEFAULT_WIDTH = 130;

    /**
     * デフォルトの高さです。
     */
    private static final int DEFAULT_HEIGHT = 25;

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
    public BaseTextField() {
        super();
        setSize(DEFAULT_WIDTH, DEFAULT_HEIGHT);
        setBackground(BaseColorConstants.BACK_WIDGETS_FIELD);
        setForeground(BaseColorConstants.FORE_WIDGETS);
        //v2_2-52 修正開始
        //addFocusListener(new FocusAdapter() {
        //    public void focusGained(FocusEvent e) {
        //
        //        setCaretPosition(0);
        //    }
        //});
        addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {

                setCaretPosition(0);

                Character.Subset[] subsets = null;

                if (isImeEnabled()) {
                    subsets = new Character.Subset[] {InputSubset.KANJI};
                }
                getInputContext().setCharacterSubsets(subsets);

            }

            public void focusLost(FocusEvent e) {
                //故障管理ID:0000354 削除行
                //getInputContext().setCharacterSubsets(null);
            }
        });
        //v2_2-52 修正終了
    }


    /**
     * <p>[概 要] このコンポーネントが有効かどうかを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param enabled このコンポーネントを有効化する場合は true、そうでない場合は false
     */
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        // 有効化する場合
        if (enabled) {
            setBackground(BaseColorConstants.BACK_WIDGETS_FIELD);
        } else {
            setBackground(BaseColorConstants.BACK_WIDGETS_ENABLEDFIELD);
        }
    }


    /**
     * <p>[概 要] 入力状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param arg0 入力状態フラグ
     */
    public void setEditable(boolean arg0) {
        super.setEditable(arg0);
        // 入力状態フラグを判定
        if (arg0) {
            setBackground(BaseColorConstants.BACK_WIDGETS_FIELD);
        } else {
            setBackground(BaseColorConstants.BACK_WIDGETS_EDITABLEFIELD);
        }
    }


    /**
     * <p>[概 要] 入力可能なバイト数及び半角数字のみにするかどうかを設定します。</p>
     * <p>[詳 細] isNumberFlg が true の場合は、半角数字のみ入力可能です。</p>
     * <p>[備 考] 特にありません。</p>
     * @param limit       バイト数
     * @param isNumberFlg 半角数字フラグ
     */
    public void setLimitLen(int limit, boolean isNumberFlg) {
        if (isNumberFlg) {
            setDocument(new NumericPlainDocument(limit));
        } else {
            setDocument(new BasePlainDocument(limit, false));
        }
    }


    /**
     * <p>[概 要] 入力可能なバイト数を設定します。</p>
     * <p>[詳 細] 半角英数字のみ入力可能です。</p>
     * <p>[備 考] 特にありません。</p>
     * @param limit バイト数
     */
    public void setAlphaNumericLimitLen(int limit) {
        setDocument(new AlphaNumericPlainDocument(limit));
    }


    /**
     * <p>[概 要] 入力可能なバイト数を設定します。</p>
     * <p>[詳 細] メールアドレスのみ入力可能です。</p>
     * <p>[備 考] 特にありません。</p>
     * @param limit バイト数
     */
    public void setMailAddressLimitLen(int limit) {
        setDocument(new BasePlainDocument(limit, true));
    }

    /**
     * <p>[概 要] テキストフィールドの値の切取りを不可にします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void cut() {
    }

    /**
     * <p>[概 要] テキストフィールドの値のコピーを不可にします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void copy() {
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
    //IV-V1-2-1 追加開始
    /**
     * <p>[概 要] テキストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value
     */
    public void setValue (String value) {
        //通信監視処理としては文字列しか扱ってないので文字列を設定する
        setText(value);
    }
	//IV-V1-2-1 追加終了

}


/*
 * $Log: BaseTextField.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
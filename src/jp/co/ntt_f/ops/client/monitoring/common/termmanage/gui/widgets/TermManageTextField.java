package jp.co.ntt_f.ops.client.monitoring.common.termmanage.gui.widgets;

import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextField;


/**
 * <p>[概 要] 端末管理画面で使用する特殊テキストフィールドです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 */
public class TermManageTextField extends BaseTextField {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TermManageTextField.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TermManageTextField() {
        super();

        addFocusListener(new FocusAdapter() {
            public void focusLost(FocusEvent e) {
                // フォーカスが外れた時に前後の空白を削除する。
                setText(getTextTrim(getText()));
            }
        });

    }

    /**
     * <p>[概 要] この TextField に格納されたテキストの
     *            先頭と最後の空白の省略された文字列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value テキスト
     * @return テキスト
     */
    private String getTextTrim(String value) {

        String ret = value;

        if (ret == null) {
            return ret;
        }

        char[] charArray = ret.toCharArray();

        int len = charArray.length;
        int endPos = len;
        int startPos = 0;

        // 前部の半角空白、全角空白を削除
        for (; startPos < len; startPos++) {

            if (!(charArray[startPos] <= ' ' || charArray[startPos] == '　')) {
                break;
            }
        }
        // 後部の半角空白、全角空白を削除
        for (; endPos > startPos; endPos--) {

            if (!(charArray[endPos - 1] <= ' ' || charArray[endPos - 1] == '　')) {
                break;
            }
        }

        // 前部、または、後部に空白が存在する場合
        if (!(startPos <= 0 && endPos >= len)) {
            return ret.substring(startPos, endPos);
        }

        return ret;
    }

}


/*
 * $Log: TermManageTextField.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
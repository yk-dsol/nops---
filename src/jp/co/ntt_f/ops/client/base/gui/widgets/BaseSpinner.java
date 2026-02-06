package jp.co.ntt_f.ops.client.base.gui.widgets;

import java.awt.Toolkit;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.awt.im.InputSubset;

import javax.swing.JFormattedTextField;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;


/**
 * <p>[概 要] 汎用スピンボタンです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] 2007/01/09 v2_2-52 変更</p>
 *            2008/04/09 CW32-0431SI 修正</p>
 * <p>Copyright(c) 2005,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 * @author 2007/01/09 重井 真 v2_2-52 変更
 * @author 2008/04/09 宮澤 宇寛 CW32-0431SI 修正
 */
public class BaseSpinner extends JSpinner {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BaseSpinner.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デフォルトの幅です。
     */
    private static final int DEFAULT_WIDTH = 80;

    /**
     * デフォルトの高さです。
     */
    private static final int DEFAULT_HEIGHT = 25;

    /**
     * 浮動小数点型の最大値です。
     */
    private double doubleMax;

    /**
     * 浮動小数点型の最小値です。
     */
    private double doubleMin;

    /**
     * 浮動小数点型の前回入力値です。
     */
    private double doublePrev;

    /**
     * エディタです。
     */
    private JSpinner.NumberEditor editor;

    /**
     * テキストフィールドです。
     */
    private JFormattedTextField ftf;

    /**
     * 整数型の最大値です。
     */
    private int intMax;

    /**
     * 整数型の最小値です。
     */
    private int intMin;

    /**
     * 整数型の前回入力値です。
     */
    private int intPrev;

    /**
     * スピナーモデルです。
     */
    private SpinnerNumberModel model;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public BaseSpinner() {
    }


    /**
     * <p>[概 要] スピンボタンの定義を設定します。</p>
     * <p>[詳 細] 整数型の値の場合に使用します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value    初期値
     * @param min      最小値
     * @param max      最大値
     * @param stepSize 増減値
     * @param format   表示フォーマット
     */
    public void setDefinition(int value, int min, int max, int stepSize, String format) {
        intMin = min;
        intMax = max;

        setSize(DEFAULT_WIDTH, DEFAULT_HEIGHT);

        model = new SpinnerNumberModel(value, min, max, stepSize);
        model.setMaximum(null);
        model.setMinimum(null);
        model.addChangeListener(new CheckChangeListener());
        setModel(model);

        editor = new JSpinner.NumberEditor(this, format);
        setEditor(editor);

        ftf = ((JSpinner.NumberEditor) getEditor()).getTextField();
        ftf.setBackground(BaseColorConstants.BACK_WIDGETS_FIELD);
        ftf.setForeground(BaseColorConstants.FORE_WIDGETS);
        ftf.setHorizontalAlignment(JTextField.CENTER);
        ftf.addFocusListener(new CheckFocusListener());
    }


    /**
     * <p>[概 要] スピンボタンの定義を設定します。</p>
     * <p>[詳 細] 浮動小数点型の値の場合に使用します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value    初期値
     * @param min      最小値
     * @param max      最大値
     * @param stepSize 増減値
     * @param format   表示フォーマット
     */
    public void setDefinition(double value, double min, double max, double stepSize,
                    String format) {
        doubleMin = min;
        doubleMax = max;

        setSize(DEFAULT_WIDTH, DEFAULT_HEIGHT);

        model = new SpinnerNumberModel(value, min, max, stepSize);
        model.setMaximum(null);
        model.setMinimum(null);
        model.addChangeListener(new CheckDoubleChangeListener());
        setModel(model);

        editor = new JSpinner.NumberEditor(this, format);
        setEditor(editor);

        ftf = ((JSpinner.NumberEditor) getEditor()).getTextField();
        ftf.setBackground(BaseColorConstants.BACK_WIDGETS_FIELD);
        ftf.setForeground(BaseColorConstants.FORE_WIDGETS);
        ftf.setHorizontalAlignment(JTextField.CENTER);
        ftf.addFocusListener(new CheckDoubleFocusListener());
    }


    /**
     * <p>[概 要] 定義がプリミティブ型[int]時のChangeEvent に待機するリスナーオブジェクトを定義します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 鎌田 佳代子
     */
    private class CheckChangeListener implements ChangeListener {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: BaseSpinner.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";


        /**
         * <p>[概 要] リスナーの対象の状態が変更されたときに呼び出されます。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param ev ChangeEvent オブジェクト
         */
        public void stateChanged(ChangeEvent ev) {

            int value;

            try {
                value = Integer.parseInt(model.getValue().toString());

                //v2_2-52 修正開始
                // 範囲外の場合、音を鳴らす
                //if (value < intMin || value > intMax) {
                //
                //    Toolkit.getDefaultToolkit().beep();
                //    if (value < intMin || value > intMax) {
                //        model.setValue(new Integer(intPrev));
                //    }
                //}
                if (value < intMin) {
                    model.setValue(new Integer(intMax));
                } else if (value > intMax) {
                    model.setValue(new Integer(intMin));
                }
                //v2_2-52 修正終了
            } catch (NumberFormatException e) {
                // 数値以外の場合、音を鳴らす
                Toolkit.getDefaultToolkit().beep();
            }

            intPrev = Integer.parseInt(ftf.getText());
        }

    }


    /**
     * <p>[概 要] 定義がプリミティブ型[double]時のChangeEvent に待機するリスナーオブジェクトを定義します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 鎌田 佳代子
     */
    private class CheckDoubleChangeListener implements ChangeListener {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: BaseSpinner.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";


        /**
         * <p>[概 要] リスナーの対象の状態が変更されたときに呼び出されます。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param ev ChangeEvent オブジェクト
         */
        public void stateChanged(ChangeEvent ev) {

            double value;

            try {
                value = Double.parseDouble(model.getValue().toString());

                //v2_2-52 修正開始
                // 範囲外の場合、音を鳴らす
                //if (value < doubleMin || value > doubleMax) {
                //
                //    Toolkit.getDefaultToolkit().beep();
                //    if (value < doubleMin || value > doubleMax) {
                //        model.setValue(new Double(doublePrev));
                //    }
                //}
                if (value < doubleMin) {
                    model.setValue(new Double(doubleMax));
                } else if (value > doubleMax) {
                    model.setValue(new Double(doubleMin));
                }
                //v2_2-52 修正終了
            } catch (NumberFormatException e) {
                // 数値以外の場合、音を鳴らす
                Toolkit.getDefaultToolkit().beep();
            }

            doublePrev = Double.parseDouble(ftf.getText());

        }

    }


    /**
     * <p>[概 要] 定義がプリミティブ型[int]時のコンポーネント上のキーボードフォーカスイベントを受け取ります。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 鎌田 佳代子
     */
    private class CheckFocusListener implements FocusListener {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: BaseSpinner.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";


        /**
         * <p>[概 要] コンポーネントがキーボードフォーカスを取得すると呼び出されます。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param ev フォーカスイベント
         */
        public void focusGained(FocusEvent ev) {

            //CW32-0431SI 追加開始
            ftf.setCaretPosition(0);

            Character.Subset[] subsets = null;

            getInputContext().setCharacterSubsets(subsets);
            //CW32-0431SI 追加終了

        }


        /**
         * <p>[概 要] コンポーネントがキーボードフォーカスを失うと呼び出されます。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param ev フォーカスイベント
         */
        public void focusLost(FocusEvent ev) {

            int value;

            try {
                value = Integer.parseInt(ftf.getText());

                //v2_2-52 修正開始
                // 範囲外の場合、音を鳴らす
                //if (value < intMin || value > intMax) {
                //    Toolkit.getDefaultToolkit().beep();
                //}
                if (value < intMin) {
                    model.setValue(new Integer(intMax));
                } else if (value > intMax) {
                    model.setValue(new Integer(intMin));
                }
                //v2_2-52 修正終了
            } catch (NumberFormatException e) {
                // 数値以外の場合、音を鳴らす
                Toolkit.getDefaultToolkit().beep();
            }
        }
    }


    /**
     * <p>[概 要] 定義がプリミティブ型[double]時のコンポーネント上のキーボードフォーカスイベントを受け取ります。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 鎌田 佳代子
     */
    private class CheckDoubleFocusListener implements FocusListener {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: BaseSpinner.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";


        /**
         * <p>[概 要] コンポーネントがキーボードフォーカスを取得すると呼び出されます。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param ev フォーカスイベント
         */
        public void focusGained(FocusEvent ev) {

            //CW32-0431SI 追加開始
            ftf.setCaretPosition(0);

            Character.Subset[] subsets = null;

            getInputContext().setCharacterSubsets(subsets);
            //CW32-0431SI 追加終了

        }


        /**
         * <p>[概 要] コンポーネントがキーボードフォーカスを失うと呼び出されます。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param ev フォーカスイベント
         */
        public void focusLost(FocusEvent ev) {

            double value;

            try {
                value = Double.parseDouble(ftf.getText());

                //v2_2-52 修正開始
                // 範囲外の場合、音を鳴らす
                //if (value < doubleMin || value > doubleMax) {
                //    Toolkit.getDefaultToolkit().beep();
                //}
                if (value < doubleMin) {
                    model.setValue(new Double(doubleMax));
                } else if (value > doubleMax) {
                    model.setValue(new Double(doubleMin));
                }
                //v2_2-52 修正終了
            } catch (NumberFormatException e) {
                // 数値以外の場合、音を鳴らす
                Toolkit.getDefaultToolkit().beep();
            }

        }

    }
}


/*
 * $Log: BaseSpinner.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
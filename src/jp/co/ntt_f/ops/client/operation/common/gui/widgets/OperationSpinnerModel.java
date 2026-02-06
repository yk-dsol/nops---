package jp.co.ntt_f.ops.client.operation.common.gui.widgets;

import java.awt.Toolkit;
import java.math.BigDecimal;
import javax.swing.SpinnerNumberModel;


/**
 * <p>[概 要] 制御業務汎用スピナーモデルです。</p>
 * <p>[詳 細] 数値のシーケンスを表す <code>SpinnerModel</code> です。
 * シーケンスの上限と下限は、<code>minimum</code> および <code>maximum</code>
 *  というプロパティによって定義します。
 * <code>nextValue</code> メソッドと <code>previousValue</code> メソッドによって計算される
 * 増加分または減少分は、<code>stepSize</code> というプロパティによって定義します。
 * シーケンスに上限または下限のないことを示すために、<code>minimum</code>
 *  プロパティまたは <code>maximum</code> プロパティを <code>null</code> にすることができます。
 * <code>minimum</code> プロパティ <code>maximum</code> プロパティに達するときに
 * ＯＳのビープ音を鳴らします。
 * <pre>
 * Toolkit.getDefaultToolkit().beep();
 * </pre>
 * このクラスのプロパティはすべて、<code>java.math.BigDecimal</code> を定義します。
 * 内部的には、<code>java.math.BigDecimal</code> 型を持つ値しかサポートしていません。
 * <p>
 * 初期値が 50 で、0 ～ 100 の整数を表す <code>OperationSpinnerModel</code> を作成するには、次のように記述することができます。
 * <pre>
 * BigDecimal value = new BigDecimal(50);
 * BigDecimal min = new BigDecimal(0);
 * BigDecimal max = new BigDecimal(100);
 * BigDecimal step = new BigDecimal(1);
 * OperationSpinnerModel model = new OperationSpinnerModel(value, min, max, step);
 * BigDecimal fifty = (BigDecimal)model.getNumber();
 * </pre>
 * <p>
 * このモデルは </code>ChangeListener<code> を継承します。
 * モデルの </code>value<code>、<code>stepSize<code>、<code>minimum</code>、
 * <code>maximum</code> の各プロパティが変更されたときには、
 * <code>ChangeListeners</code> に変更が通知されます。
 * <P>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6 raspberry1.3.7</p>
 * <p>[履 歴] 2012/3/28 II-V1-4 変更</p>
 * <p>Copyright(c) 2005,2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2012/3/28 水野 陽一 II-V1-4 変更
 */
public class OperationSpinnerModel extends SpinnerNumberModel {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OperationSpinnerModel.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 初期情報です。
     */
    private BigDecimal defValue = null;

    /**
     * 入力可能最小値です。
     */
    private BigDecimal entryMinValue = null;

    /**
     * 入力可能最大値です。
     */
    private BigDecimal entryMaxValue = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OperationSpinnerModel() {
        this(new BigDecimal("0"), null, null, new BigDecimal("1"));
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newValue モデルの現在の値 (null 以外)
     * @param newMinimum シーケンスの先頭の数値または null
     * @param newMaximum シーケンスの最後の数値または null
     * @param newStepSize シーケンスの要素間の差
     */
    public OperationSpinnerModel(BigDecimal newValue, BigDecimal newMinimum,
                    BigDecimal newMaximum, BigDecimal newStepSize) {

        // 入力チェック
        if ((newValue == null) || (newStepSize == null)) {
            throw new IllegalArgumentException("value and stepSize must be non-null");
        }
        if (0 < newMinimum.compareTo(newMaximum)) {
            throw new IllegalArgumentException("value and stepSize must be non-null");
        }

        // 設定値と設定可能範囲を取得
        this.defValue = newValue;
        this.entryMinValue = newMinimum;
        this.entryMaxValue = newMaximum;
        if (0 > defValue.compareTo(entryMinValue)) {
            setMinimum(defValue);
        } else {
            setMinimum(entryMinValue);
        }
        if (0 < defValue.compareTo(entryMaxValue)) {
            setMaximum(defValue);
        } else {
            setMaximum(entryMaxValue);
        }
        setValue(defValue);
        setStepSize(newStepSize);
    }

    /**
     * <p>[概 要] シーケンスの次の数値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return value + stepSize、この値が maximum を超える場合は null
     */
    public Object getNextValue() {

        BigDecimal value = (BigDecimal) getValue();
        BigDecimal step = (BigDecimal) getStepSize();
        value = value.add(step);
        if (entryMaxValue != null && 0 < value.compareTo(entryMaxValue)) {
            // II-V1-4 変更行
            // if (getMaximum() != null && 0 < value.compareTo(getMaximum())) {
            if (getMaximum() != null && 0 < value.compareTo((BigDecimal) getMaximum())) {
                // 最大値が設定されていて最大値より大
                Toolkit.getDefaultToolkit().beep();
                return null;
            } else {
                Toolkit.getDefaultToolkit().beep();
                value = defValue;
            }
        }
        if (entryMinValue != null && value.compareTo(entryMinValue) < 0) {
            // II-V1-4 変更行
            // if (getMinimum() != null && value.compareTo(getMinimum()) < 0) {
            if (getMinimum() != null && value.compareTo((BigDecimal) getMinimum()) < 0) {
                // 最小値が設定されていて最小値より小
                Toolkit.getDefaultToolkit().beep();
                return null;
            } else {
                value = entryMinValue;
            }
        }
        return value;
    }


    /**
     * <p>[概 要] シーケンスの前の数値を返します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return value - stepSize、この値が minimum を下回る場合は null
     */
    public Object getPreviousValue() {

        BigDecimal value = (BigDecimal) getValue();
        BigDecimal step = (BigDecimal) getStepSize();
        value = value.subtract(step);
        if (entryMaxValue != null && 0 < value.compareTo(entryMaxValue)) {
            // II-V1-4 変更行
            // if (getMaximum() != null && 0 < value.compareTo(getMaximum())) {
            if (getMaximum() != null && 0 < value.compareTo((BigDecimal) getMaximum())) {
                // 最大値が設定されていて最大値より大
                Toolkit.getDefaultToolkit().beep();
                return null;
            } else {
                // 入力最大値より初期設定値が大きい場合は入力最大値を表示
                value = entryMaxValue;
            }
        }
        if (entryMinValue != null && value.compareTo(entryMinValue) < 0) {
            // II-V1-4 変更行
            // if (getMinimum() != null && value.compareTo(getMinimum()) < 0) {
            if (getMinimum() != null && value.compareTo((BigDecimal) getMinimum()) < 0) {
                // 最小値が設定されていて最小値より小
                Toolkit.getDefaultToolkit().beep();
                return null;
            } else {
                Toolkit.getDefaultToolkit().beep();
                // 入力最小値より初期設定値が小さい場合は初期設定値を表示
                value = defValue;
            }
        }
        return value;
    }


    /**
     * <p>[概 要] 値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 値
     * @throws NullPointerException value が null の場合
     * @throws IllegalArgumentException value が java.math.BigDecimal 以外の場合、 maximum を超える場合か minimum を下回る場合
     */
    public void setValue(Object value) {

        if (value == null) {
            // ロールバック
            Toolkit.getDefaultToolkit().beep();
            throw new NullPointerException("value is null");
        }
        if (value instanceof BigDecimal) {
            BigDecimal bigDecimal = (BigDecimal) value;
            if ((entryMaxValue != null && 0 < bigDecimal.compareTo(entryMaxValue))
                && bigDecimal.compareTo(defValue) != 0) {
                // 最大値が設定されていて最大値より大、かつ初期設定値と異なる

                // ロールバック
                Toolkit.getDefaultToolkit().beep();
                throw new IllegalArgumentException("value is over the maximum.");
            }
            if ((entryMinValue != null && bigDecimal.compareTo(entryMinValue) < 0)
                && bigDecimal.compareTo(defValue) != 0) {
                // 最小値が設定されていて最小値より小、かつ初期設定値と異なる

                // ロールバック
                Toolkit.getDefaultToolkit().beep();
                throw new IllegalArgumentException(
                                "value is under the minimum.");

            }
            super.setValue(bigDecimal);

        } else {
            // 数値ではない場合（EEE, 111rなど SampleSpinnerFormat#parseObject() が
            // java.math.BigDecimal 以外のインスタンスを返したとき）
            // ロールバック
            Toolkit.getDefaultToolkit().beep();
            throw new IllegalArgumentException(
                            "value is not instance of java.math.BigDecimal");
        }
    }
}

/*
 * $Log: OperationSpinnerModel.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
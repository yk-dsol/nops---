package jp.co.ntt_f.ops.client.operation.common.gui.widgets;

import javax.swing.JFormattedTextField;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.text.DefaultFormatterFactory;
import javax.swing.text.InternationalFormatter;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.operation.common.text.OperationFormat;


/**
 * <p>[概 要] 制御業務汎用スピナーです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 汎用スピナー (<code>jp.co.ntt_f.ops.client.base.gui.widgets.BaseSpinner</code>) を継承したコンポネントではありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public class OperationSpinner extends JSpinner {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OperationSpinner.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デフォルトの幅です。
     */
    private static final int DEFAULT_WIDTH = 80;

    /**
     * デフォルトの高さです。
     */
    private static final int DEFAULT_HEIGHT = 25;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OperationSpinner() {

        this(new OperationSpinnerModel());
        this.setSize(DEFAULT_WIDTH, DEFAULT_HEIGHT);
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newModel モデル
     */
    public OperationSpinner(OperationSpinnerModel newModel) {

        super(newModel);

        JFormattedTextField formattedTextField = getTextField();
        formattedTextField.setBackground(BaseColorConstants.BACK_WIDGETS_FIELD);
        formattedTextField.setForeground(BaseColorConstants.FORE_WIDGETS);
        formattedTextField.setHorizontalAlignment(JTextField.CENTER);

        OperationFormat format = new OperationFormat();
        setFormat(format);
    }


    /**
     * <p>[概 要] OperationSpinnerFormat を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param format OperationSpinnerFormat
     * @throws NullPointerException format が null の場合
     */
    public void setFormat(OperationFormat format) {

        if (format == null) {
            throw new NullPointerException("format is null");
        }
        JFormattedTextField formattedTextField = getTextField();
        InternationalFormatter formatter = new InternationalFormatter(format);
        DefaultFormatterFactory factory = new DefaultFormatterFactory(formatter);
        formattedTextField.setFormatterFactory(factory);
    }


    /**
     * <p>[概 要] スピナーのテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テキストフィールド
     */
    public JFormattedTextField getTextField() {

        DefaultEditor editor = (DefaultEditor) super.getEditor();
        return editor.getTextField();
    }
}

/*
 * $Log: OperationSpinner.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

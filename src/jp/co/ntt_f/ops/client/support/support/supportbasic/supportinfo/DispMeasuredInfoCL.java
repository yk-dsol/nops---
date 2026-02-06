package jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfo;

import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.awt.event.WindowEvent;
import java.text.DecimalFormat;
import java.util.List;

import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.client.base.gui.AbstractDialog;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextArea;
//CWK2-0101FC 追加
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeisokuErrCdConstants;
import jp.co.ntt_f.ops.common.constants.KeisokuTansiSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.SetteisbtCdConstants;
import jp.co.ntt_f.ops.common.constants.SotiIfCdConstants;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportMeasureBO;

/**
 * <p>[概 要] 対応情報詳細・計測情報表示画面です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/05/22 CWK2-0101FC 対応。</p>
 * <p>[履 歴] 2007/01/30 v2_2-28 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 宋 万発 初版
 * @author 2006/05/22 内海 淳 CWK2-0101FC 対応
 * @author 2007/01/30 小西仁志 v2_2-28 変更
 */
class DispMeasuredInfoCL extends AbstractDialog {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DispMeasuredInfoCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 画面名を設定します。
     */
    private static final String FUNCTION_NAME = "計測値";

    /**
     * 親画面です。
     */
    private AbstractFrame parentFrame = null;

    /**
     * メインパネルです。
     */
    private BasePanel mainPanel = null;

    /**
     * 計測値テキストエリアです。
     */
    protected BaseTextArea keisokuTextArea = null;

    /**
     * 閉じるボタンです。
     */
    private BaseButton closeBtn = null;

    /**
     * 表示情報（計測値）です。
     */
    private List keisokuList = null;

    /**
     * 表示情報（対応履歴ID）です。
     */
    private long taiouRid = NullValueConstants.LONG_NULL;

    /**
     * タイトル表示固定長です。
     */
    private static final int LEFT = 16;

    /**
     * 計測値・設定値表示固定長です。
     */
    //CWK2-0101FC 修正開始
    //private static final int RIGHT = 16;
    private static final int RIGHT = 13;
    //CWK2-0101FC 修正終了

    // v2_2-28追加開始
    /**
     * 設定値状態識別がデータ作成中です。
     */
    private static final int SETTEI_JYOTAI_SAKUSEICHU = 1;

    /**
     * 設定値状態識別が設定値解除です。
     */
    private static final int SETTEI_JYOTAI_KAIJO = 2;
    //v2_2-28追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parentFrame 所有者
     * @param keisokuList 計測値情報
     * @param taiouRid 対応履歴ID
     */
    public DispMeasuredInfoCL(AbstractFrame parentFrame,
            List keisokuList, long taiouRid) {

        super(parentFrame);
        this.keisokuList = keisokuList;
        this.taiouRid = taiouRid;
        initialize();
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {

        // タイトルを設定
        this.setTitle(FUNCTION_NAME);
        // サイズを設定
        this.setSize(345, 380);
        // 所有者の中心に表示位置を設定
        this.setLocationRelativeTo(this.getParentFrame());
        // ウィンドウリスナーを登録
        this.addWindowListener(new DialogWindowAdapter());
        // コンテントペインを設定
        this.setContentPane(getMainPanel());

        // フォーカストラヴァーサルポリシーを生成
        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
        // 「閉じるボタン」をフォーカスオーダーの最後に設定
        order.addOrderComponent(closeBtn);
        // フォーカストラヴァーサルポリシーをフレームに設定
        this.setFocusTraversalPolicy(order);
    }

    /**
     * <p>[概 要] メインパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メインパネル
     */
    private BasePanel getMainPanel() {

        if (mainPanel == null) {
            mainPanel = new BasePanel();
            mainPanel.setLayout(null);
            mainPanel.add(getKeisokuTextArea(), null);
            mainPanel.add(getCloseBtn(), null);
        }
        return mainPanel;
    }

    /**
     * <p>[概 要] 計測値テキストエリアを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値テキストエリア
     */

    protected BaseTextArea getKeisokuTextArea() {
        if (keisokuTextArea == null) {
            keisokuTextArea = new BaseTextArea();
            keisokuTextArea.setBounds(10, 10, 320, 300);
            keisokuTextArea.setEditable(false);
        }
        return keisokuTextArea;
    }

    /**
     * <p>[概 要] 閉じるボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 閉じるボタン
     */
    private BaseButton getCloseBtn() {

        if (closeBtn == null) {
            closeBtn = new BaseButton("閉じる");
            closeBtn.setLocation(220, 320);
            closeBtn.addActionListener(new DialogButtonAdapter(this));
            closeBtn.addKeyListener(new DialogButtonAdapter(this));
        }
        return closeBtn;
    }

    /**
     * <p>[概 要] ダイアログのボタンを押下すると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 親フレームに押下結果を返してダイアログを破棄します。</p>
     * @param e アクションイベント
     */
    protected void buttonActionPerformed(ActionEvent e) {

        // 画面を終了
        closeActionPerformed(null);
    }

    /**
     * <p>[概 要] ダイアログでキーを離したときに呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 親フレームにキーを離された結果を返してダイアログを破棄します。</p>
     * @param e キーイベント
     */
    protected void dialogKeyReleased(KeyEvent e) {

        // 画面を終了
        closeActionPerformed(null);
    }

    /**
     * <p>[概 要] ダイアログ終了時に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e ウインドウイベント
     */
    protected void closeActionPerformed(WindowEvent e) {
        if (parentFrame != null) {
            parentFrame.setEnabled(true);
        }
        // 画面を終了
        this.closeDialog();
    }

    /**
     * <p>[概 要] 初期情報を表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 親フレームを使用不可能に設定します。</p>
     * @param newParentFrame 親画面
     */
    public void displayMeasuredInfo(AbstractFrame newParentFrame) {

        if (newParentFrame != null) {
            parentFrame = newParentFrame;
            parentFrame.setEnabled(false);
        }

        if (taiouRid == NullValueConstants.LONG_NULL) {
            // 画面を終了
            closeActionPerformed(null);
            throw new IllegalArgumentException("対応履歴ID未指定");
        }
        StringBuffer displayInf = new StringBuffer();

        if (keisokuList != null) {
            for (int i = 0; i < keisokuList.size(); i++) {
                SupportMeasureBO measureBO = (SupportMeasureBO)keisokuList.get(i);

                if (taiouRid > 0 && taiouRid == measureBO.getTaiouRid()) {
                    //CWK2-0101FC 修正開始
                    //displayInf.append(measureBO.getKeisokuNm() + "\n");
                    //
                    //String left = "計測値";
                    //StringBuffer right = new StringBuffer();
                    //
                    //if (measureBO.getKeisokuErrCd() == KeisokuErrCdConstants.MEASUREMENT_BAD) {
                    //    right.append("計測不能");
                    //} else if (measureBO.getKeisokuErrCd() == KeisokuErrCdConstants.MEASUREMENT_VALUE_TROUBLE) {
                    //    right.append("計測値異常");
                    //} else {
                    //    right.append(measureBO.getKyokusei());
                    //    if (measureBO.getKeisokutansisbtCd() == KeisokuTansiSbtCdConstants.TIME) {
                    //        int hour = (measureBO.getKeisoku().intValue()) / 60;
                    //        String minuts = new DecimalFormat("00").format((measureBO.getKeisoku().intValue()) % 60);
                    //        right.append(hour + ":" + minuts);
                    //    } else if (measureBO.getSotiIfCd() == SotiIfCdConstants.SNMP) {
                    //        right.append(measureBO.getKeisoku());
                    //    } else {
                    //        right.append(new DecimalFormat("0.000").format(measureBO.getKeisoku()));
                    //    }
                    //    right.append(measureBO.getKeisokutaniNm());
                    //}
                    //
                    //displayInf.append(StringUtil.rightPadding(left, " ", LEFT));
                    //displayInf.append(":");
                    //displayInf.append(StringUtil.leftPadding(right.toString(), " ", RIGHT));
                    //displayInf.append("\n");
                    //
                    //if (measureBO.getSetteisbtCd() != SetteisbtCdConstants.NONE) {
                    //    left = measureBO.getSetteisbtNm();
                    //    right = new StringBuffer();
                    //
                    //    right.append(measureBO.getKyokusei());
                    //    if (measureBO.getKeisokutansisbtCd() == KeisokuTansiSbtCdConstants.TIME) {
                    //        int hour = (measureBO.getSikiValue().intValue()) / 60;
                    //        String minuts = new DecimalFormat("00").format((measureBO.getSikiValue().intValue()) % 60);
                    //        right.append(hour + ":" + minuts);
                    //    } else if (measureBO.getSotiIfCd() == SotiIfCdConstants.SNMP) {
                    //        right.append(measureBO.getSikiValue());
                    //    } else {
                    //        right.append(new DecimalFormat("0.000").format(measureBO.getSikiValue()));
                    //    }
                    //    right.append(measureBO.getKeisokutaniNm());
                    //
                    //    displayInf.append(StringUtil.rightPadding(left, " ", LEFT));
                    //    displayInf.append(":");
                    //    displayInf.append(StringUtil.leftPadding(right.toString(), " ", RIGHT));
                    //    displayInf.append("\n");
                    //}
                    String left = measureBO.getKeisokuNm();
                    displayInf.append(StringUtil.rightPadding(left, " ", LEFT));
                    displayInf.append(":");
                    StringBuffer right = new StringBuffer();

                    if (measureBO.getKeisokuErrCd() == KeisokuErrCdConstants.MEASUREMENT_BAD) {
                        right.append("計測不能");
                        displayInf.append(StringUtil.leftPadding(right.toString(), " ", RIGHT));
                        displayInf.append("\n");
                    } else if (measureBO.getKeisokuErrCd() == KeisokuErrCdConstants.MEASUREMENT_VALUE_TROUBLE) {
                        right.append("計測値異常");
                        displayInf.append(StringUtil.leftPadding(right.toString(), " ", RIGHT));
                        displayInf.append("\n");
                    } else {
                        right.append(measureBO.getKyokusei());
                        if (measureBO.getKeisokutansisbtCd() == KeisokuTansiSbtCdConstants.TIME
                                || measureBO.getKeihoSibtCd() == KeihoSibtCdConstants.TIME_THRESHOLD) {
                            int hour = (measureBO.getKeisoku().intValue()) / 60;
                            String minuts = new DecimalFormat("00").format((measureBO.getKeisoku().intValue()) % 60);
                            right.append(hour + ":" + minuts);
                        } else if (measureBO.getSotiIfCd() == SotiIfCdConstants.SNMP) {
                            right.append(measureBO.getKeisoku());
                        } else {
                            right.append(new DecimalFormat("0.000").format(measureBO.getKeisoku()));
                        }
                        displayInf.append(StringUtil.leftPadding(right.toString(), " ", RIGHT));
                        displayInf.append(" ");
                        displayInf.append(measureBO.getKeisokutaniNm());
                        displayInf.append("\n");
                    }

                    if (measureBO.getSetteisbtCd() != SetteisbtCdConstants.NONE) {
                        //v2_2-28追加開始
                        if (measureBO.getSetteiJyotaisbtCd() == SETTEI_JYOTAI_SAKUSEICHU
                                || measureBO.getSetteiJyotaisbtCd() == SETTEI_JYOTAI_KAIJO) {
                            //設定値状態識別CDが1:作成中,2:解除の場合
                            left = measureBO.getSetteisbtNm();
                            displayInf.append(StringUtil.rightPadding(left, " ", LEFT));
                            displayInf.append(":");
                            displayInf.append(StringUtil.leftPadding(
                                    measureBO.getSetteiJyotaiSbtNm().toString(), " ", RIGHT));
                            displayInf.append("\n");
                        } else {
                        //v2_2-28追加終了
                            left = measureBO.getSetteisbtNm();
                            displayInf.append(StringUtil.rightPadding(left, " ", LEFT));
                            displayInf.append(":");
                            right = new StringBuffer();

                            right.append(measureBO.getKyokusei());
                            if (measureBO.getKeisokutansisbtCd() == KeisokuTansiSbtCdConstants.TIME
                                    || measureBO.getKeihoSibtCd() == KeihoSibtCdConstants.TIME_THRESHOLD) {
                                int hour = (measureBO.getSikiValue().intValue()) / 60;
                                String minuts = new DecimalFormat("00").format((measureBO.getSikiValue().intValue()) % 60);
                                right.append(hour + ":" + minuts);
                            } else if (measureBO.getSotiIfCd() == SotiIfCdConstants.SNMP) {
                                right.append(measureBO.getSikiValue());
                            } else {
                                right.append(new DecimalFormat("0.000").format(measureBO.getSikiValue()));
                            }

                            displayInf.append(StringUtil.leftPadding(right.toString(), " ", RIGHT));
                            displayInf.append(" ");
                            displayInf.append(measureBO.getKeisokutaniNm());
                            displayInf.append("\n");
                        //v2_2-28追加行
                        }
                    }
                }

            }
        }

        // 画面を表示
        keisokuTextArea.setText(displayInf.toString());
        this.showDialog();
    }

}

/*
 * $Log: DispMeasuredInfoCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

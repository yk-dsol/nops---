package jp.co.ntt_f.ops.client.operation.equipinfoget.checkinfodisp.checkinfodisp;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import javax.swing.border.BevelBorder;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.client.operation.base.AbstractOperationFrame;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.adapter.ContentPaneComponentAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
// IV-V1-2-1 削除行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFilterPopupMenu;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextField;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTitledBorder;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBox;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
// IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.util.GraphicsUtil;
import jp.co.ntt_f.ops.client.base.util.XsltHelper;
import jp.co.ntt_f.ops.client.common.constants.ClientCommonPathConstants;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
import jp.co.ntt_f.ops.client.common.util.misc.FileNameMaker;
import jp.co.ntt_f.ops.client.common.util.misc.HtmlUtil;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.equipinfoget.checkinfodisp.checkinfodisp.SubordntCheckInfo;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 診断情報表示画面です。</p>
 * <p>[詳 細] このクラスにコールバック機能はありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
 * <p>[履 歴] 2006/02/24 CWK2-0089 SI3対応</p>
 * <p>[履 歴] 2006/05/15 CWK2-0005 FC 対応</p>
 * <p>[履 歴] 2006/09/08 CWK2-0133 MA 対応</p>
 * <p>[履 歴] 2007/01/23 v2_2-22 変更</p>
 * <p>[履 歴] 2007/02/09 CW22-5003 SI 修正</p>
 * <p>[履 歴] 2007/02/22 CW22-0041 SI 修正</p>
 * <p>[履 歴] 2026/04/13 IV-V1-2-1 削除</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆 初版
 * @author 2006/02/24 伊藤 正顕 CWK2-0089 SI3 JTEST改善
 * @author 2006/05/15 伊藤 正顕 CWK2-0005 FC 故障改修
 * @author 2006/09/08 野崎 啓史 CWK2-0133 MA 故障対応
 * @author 2007/01/23 野崎 啓史 v2_2-22 変更
 * @author 2007/02/09 野崎 啓史 CW22-5003 SI 設計変更
 * @author 2007/02/22 野崎 啓史 CW22-0041 SI 修正
 * @author 2026/04/13 竹村 昇丸 IV-V1-2-1 削除
 */
public final class CheckInfoDispCL extends AbstractOperationFrame {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CheckInfoDispCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 機能ＩＤ（画面ＩＤ）です。
     */
    static final String FUNCTION_ID = "C100100";

    /**
     * 機能名です。
     */
    static final String FUNCTION_NAME = "診断情報表示";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
        .getMessageHandlingHelper(CheckInfoDispCL.class);

    /**
     * 閉じるボタンです。
     */
    private BaseButton buttonClose = null;

    /**
     * 次ボタンです。
     */
    private BaseButton buttonNext = null;

    /**
     * 前ボタンです。
     */
    private BaseButton buttonPrev = null;

    /**
     * 印刷ボタンです。
     */
    private BaseButton buttonPrintOut = null;

    /**
     * 診断情報表示画面です。
     */
    private CheckInfoDispCL checkInfoDispCL = this;

    /**
     * 診断情報表示画面受取パラメータです。
     */
    private ICheckInfoDispCP checkInfoDispReqCP = null;

    //v2_2-22 削除開始
    ///**
    // * 設備・号器コンボボックスです。
    // */
    //private BaseComboBox comboBoxEquipGoki = null;
    //v2_2-22 削除終了

    /**
     * コンボボックスフラグです。
     */
    private boolean comboboxFlag = false;

    /**
     * コンテントペインです。
     */
    private BasePanel jContentPane = null;

    /**
     * ビルラベルです。
     */
    private BaseLabel labelBill = null;

    /**
     * 診断情報ラベルです。
     */
    private BaseLabel labelCheckInfo = null;

    /**
     * 県域ラベルです。
     */
    private BaseLabel labelEigyo = null;

    /**
     * 設備・号器ラベルです。
     */
    private BaseLabel labelEquipGoki = null;

    /**
     * フロアラベルです。
     */
    private BaseLabel labelFloor = null;

    /**
     * メッセージ表示欄です。
     */
    private BaseLabel labelMessage = null;

    /**
     * サービスセンタラベルです。
     */
    private BaseLabel labelSc = null;

    //v2_2-22 削除開始
    ///**
    // * 資産管理事業所です。
    // */
    //private BaseLabel labelSisnjgsh = null;

    ///**
    // * 資産管理会社ラベルです。
    // */
    //private BaseLabel labelSisnkai = null;
    //v2_2-22 削除終了

    /**
     * エリアラベルです。
     */
    private BaseLabel labelSiten = null;

    /**
     * ビル情報パネルです。
     */
    private BasePanel panelBillInfo = null;

    /**
     * 設備情報パネルです。
     */
    private BasePanel panelEquipInfo = null;

    // IV-V1-2-1 削除開始
    ///**
    // * コンテキストメニューです。
    // */
    //private BaseFilterPopupMenu popup = null;
    // IV-V1-2-1 削除終了

    /**
     * スクロールペインです。
     */
    private JScrollPane scrollPaneCheckInfo;

    /**
     * ビルテキストフィールドです。
     */
    private BaseTextField textFieldBill = null;

    /**
     * 県域テキストフィールドです。
     */
    private BaseTextField textFieldEigyo = null;

    /**
     * フロアテキストフィールドです。
     */
    private BaseTextField textFieldFloor = null;

    /**
     * サービスセンタテキストフィールドです。
     */
    private BaseTextField textFieldSc = null;

    //v2_2-22 削除開始
    ///**
    // * 資産管理事業所テキストフィールドです。
    // */
    //private BaseTextField textFieldSisnjgsh = null;

    ///**
    // * 資産管理会社テキストフィールドです。
    // */
    //private BaseTextField textFieldSisnkai = null;
    //v2_2-22 削除終了

    /**
     * エリアテキストフィールドです。
     */
    private BaseTextField textFieldSiten = null;

    //v2_2-22 追加開始
    /**
     * 従属診断情報です。
     */
    SubordntCheckInfo[] subordntCheckInfo = null;

    /**
     * 診断情報単位コンボボックスです。
     */
    private BaseComboBox comboBoxCheckInfoUnit = null;

    /**
     * 設備・号機テキストフィールドです。
     */
    private BaseTextField textFieldEquipGoki = null;

    /**
     * 診断情報単位ラベルです。
     */
    private BaseLabel labelCheckInfoUnit = null;

    /**
     * 「すべて」です。
     */
    static final String ALL_SELECT = "すべて";

    /**
     * 一つ前に選択していたコンボボックスアイテムです。
     */
    private Object lastSelectedItem = null;
    //v2_2-22 追加終了

    //CW22-5003SI 追加開始
    /**
     * ダイアログ押下時の画面操作フラグです。
     */
    boolean closeFlg = false;
    //CW22-5003SI 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CheckInfoDispCL() {

        //IV-V1-2-1 修正行
        //super(true, true, 750);
        super(true, true, 750 + GraphicsUtil.WINDOW_MARGIN_LEFT + GraphicsUtil.WINDOW_MARGIN_RIGHT);

        initialize();
    }

    /**
     * <p>[概 要] 画面終了時に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {

        this.dispose();
    }

    /**
     * <p>[概 要] 画面の初期要求処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void displayCheckInfoDisp() {

        ScrInitCtrlEventThread eventThread = new ScrInitCtrlEventThread(this);
        eventThread.start();
    }

    /**
     * <p>[概 要] ダイアログのボタンが押下されたときのアクションを行います。</p>
     * <p>[詳 細] 何も行いません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {

        //CW22-5003SI 追加開始
        if (this.closeFlg) {
            this.closeActionPerformed();
        }
        //CW22-5003SI 追加終了
    }

    /**
     * <p>[概 要] 診断情報表示画面引渡パラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCheckInfoDispCP 診断情報表示画面引渡パラメータ
     */
    public void receiveParentParameter(ICheckInfoDispCP newCheckInfoDispCP) {

        this.checkInfoDispReqCP = newCheckInfoDispCP;
        if (MHH.isDebug()) {
            MHH.debug("診断情報表示画面引渡パラメータ：" + checkInfoDispReqCP.toString());
        }
        // 画面情報を更新
        String title = createTitleText(checkInfoDispReqCP.getBillNm(),
            checkInfoDispReqCP.getSotNm1(), checkInfoDispReqCP.getSotNm2(),
            checkInfoDispReqCP.getGoki());

        super.setTitle(title);
        updateBillInfo(this.checkInfoDispReqCP);
    }

    /**
     * <p>[概 要] 引数のアイテムの情報でタイトル、設備情報パネル、
     *            診断情報テキストエリアを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param selectedItem アイテム
     */
    void fireChangedEquipGokiComboboxItem(CheckInfoDispComboBoxItem selectedItem) {

        //v2_2-22 削除開始
        //SubordntCheckInfo tempInfo = selectedItem.getSubordntCheckInfo();

        //// タイトル
        //String title = createTitleText(tempInfo.getBillNm(), tempInfo
        //    .getSotNm1(), tempInfo.getSotNm2(), tempInfo.getGoki());

        //this.setTitle(title);

        //// エリアを設定
        //textFieldSiten.setText(tempInfo.getSitenNm());

        //// 県域を設定
        //textFieldEigyo.setText(tempInfo.getEigyoNm());

        //// サービスセンタを設定
        //textFieldSc.setText(tempInfo.getScNm());

        //// ビルを設定
        //textFieldBill.setText(createBillText(tempInfo.getBlrankCd(), tempInfo
        //    .getBlrankMark(), tempInfo.getBillNm()));

        //// ビルツールチップを設定
        //textFieldBill.setToolTipText(createToolTipText(tempInfo.getBillId(),
        //    tempInfo.getBillKnm(), tempInfo.getSisnkaiBiNm()));

        //// 設備情報パネル
        //this.textFieldFloor.setText(tempInfo.getFloorNm());
        //if (tempInfo.getSisnkaiNm() == null) {
        //    this.textFieldSisnkai.setText("？？？？？？？？？？？？？？？？？？？？");
        //} else {
        //    this.textFieldSisnkai.setText(tempInfo.getSisnkaiNm());
        //}

        //if (tempInfo.getSisnjgshNm() == null) {
        //    this.textFieldSisnjgsh.setText("？？？？？？？？？？？？？？？？？？？？");
        //} else {
        //    this.textFieldSisnjgsh.setText(tempInfo.getSisnjgshNm());
        //}

        //// メッセージ内容
        //this.setMessage(selectedItem.getMessageNyu());
        //v2_2-22 削除終了
        try {

            MHH.debug("[XML編集開始]");
            //v2_2-22 変更開始
            //String xml = CheckInfoDispXMLHelper
            //    .toCheckInfoDispXML(selectedItem);
            //CW22-0041SI 修正開始
            //String xml;
            //if (ALL_SELECT.equals(selectedItem.getSubordntCheckInfo().getSotNm1())) {
            //    xml = CheckInfoDispXMLHelper.toCheckInfoDispXML(subordntCheckInfo, checkInfoDispReqCP,
            //            textFieldEquipGoki.getText());
            //} else {
            //    xml = CheckInfoDispXMLHelper.toCheckInfoDispXML(
            //            selectedItem.getSubordntCheckInfo(), selectedItem.getShindan2(), checkInfoDispReqCP,
            //            textFieldEquipGoki.getText(), selectedItem.toString(), true);
            //}
            String xml = CheckInfoDispXMLHelper.toCheckInfoDispXML(subordntCheckInfo, checkInfoDispReqCP,
                    textFieldEquipGoki.getText(), selectedItem);
            //CW22-0041SI 修正終了
            //v2_2-22 変更終了

            MHH.debug("[XML編集結果]" + xml);
            // xml → html 変換
            String html = XsltHelper.transform(xml, "LabelCheckInfoDisp.xsl");
            MHH.debug("[HTML]" + html);
            this.getLabelCheckInfo().setText(html);

        } catch (Exception e) {
            //v2_2-22 変更開始
            //// メッセージを取得
            //String message = MessageHandlerUtil.getMessage("CZ00102", null);
            //// メッセージ内容
            //this.setMessage(message);
            // ダイアログを作成し表示
            BaseDialog dialog = BaseDialog.createDialog(this,
                FUNCTION_NAME, null, DialogConstants.BUTTON_KIND_OK,
                DialogConstants.MESSAGE_KIND_ERROR, "CZ00102");
            dialog.showDialog();
            //v2_2-22 変更終了
        }
    }

    /**
     * <p>[概 要] 画面引継ぎパラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 画面引継ぎパラメータ
     */
    ICheckInfoDispCP getCheckInfoDispReqCP() {

        return checkInfoDispReqCP;
    }

    /**
     * <p>[概 要] 選択状態のコンボボックスアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return コンボボックスアイテム
     */
    CheckInfoDispComboBoxItem getSelectedComboBoxItem() {

        //v2_2-22 変更行
        //return (CheckInfoDispComboBoxItem) this.comboBoxEquipGoki
        return (CheckInfoDispComboBoxItem) this.comboBoxCheckInfoUnit
            .getSelectedItem();
    }

    /**
     * <p>[概 要] メッセージパネル（ステータスパネル）へ表示する文字列を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newText メッセージパネル（ステータスパネル）へ表示する文字列
     */
    void setMessage(String newText) {

        labelMessage.setText(newText);
    }

    /**
     * <p>[概 要] 引数の診断情報、従属診断情報を画面の診断情報スプレッドシートへ反映します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/23 v2_2-22 追加</p>
     * @param resSubordntCheckInfo 従属診断情報
     * @param checkInfoUnit 診断情報単位
     * @param messageNyu メッセージ内容
     */
    void updateEquipInfo(SubordntCheckInfo[] resSubordntCheckInfo, String checkInfoUnit, String messageNyu) {

        this.subordntCheckInfo = resSubordntCheckInfo;

        // 画面の診断情報スプレッドシートの情報をクリア
        this.comboboxFlag = false;
        labelCheckInfo.setText(null);
        comboBoxCheckInfoUnit.removeAllItems();

        //CW22-5003SI 追加行
        comboBoxCheckInfoUnit.setEnabled(true);

        SubordntCheckInfo itemAll = new SubordntCheckInfo();
        itemAll.setSotNm1(ALL_SELECT);
        itemAll.setShindanG(subordntCheckInfo[0].getShindanG());
        comboBoxCheckInfoUnit.addItem(new CheckInfoDispComboBoxItem(itemAll));

        int length = subordntCheckInfo.length;
        boolean foundSelectedItemFlag = false;
        if (subordntCheckInfo != null && length > 0) {
            ArrayList checkInfoArrayList = new ArrayList(length);
            for (int i = 0; i < length; i++) {
                CheckInfoDispComboBoxItem item = null;
                int size = checkInfoArrayList.size();
                for (int j = 0; j < size; j++) {
                    CheckInfoDispComboBoxItem temp = (CheckInfoDispComboBoxItem) checkInfoArrayList.get(j);
                    if (temp.equalEquipGokiStat(subordntCheckInfo[i].getSotiId(),
                            subordntCheckInfo[i].getKoSotiId())) {
                        item = temp;
                    }
                }

                if (item == null) {
                    item = new CheckInfoDispComboBoxItem(subordntCheckInfo[i]);
                    boolean addFlg = false;
                    for (int j = 0; j < size; j++) {
                        String souchiNo = ((CheckInfoDispComboBoxItem)checkInfoArrayList.get(j))
                            .getSubordntCheckInfo().getSouchiNo();
                        if (souchiNo.compareTo(item.getSubordntCheckInfo().getSouchiNo()) > 0) {
                            checkInfoArrayList.add(j, item);
                            addFlg = true;
                            break;
                        }
                    }
                    if (!addFlg) {
                        checkInfoArrayList.add(item);
                    }
                }
                if (subordntCheckInfo[i].getSindan2() != null) {
                    item.add(subordntCheckInfo[i].getSindan2());
                }
            }
            for (Iterator i = checkInfoArrayList.iterator(); i.hasNext();) {
                CheckInfoDispComboBoxItem item = (CheckInfoDispComboBoxItem) i.next();
                comboBoxCheckInfoUnit.addItem(item);
                // 診断情報単位が設定されている場合
                if (!foundSelectedItemFlag && item.equalEquipGokiStat(checkInfoUnit)) {
                    MHH.debug("選択状態を設定");
                    comboBoxCheckInfoUnit.setSelectedItem(item);
                    foundSelectedItemFlag = true;
                }
            }
            if (!foundSelectedItemFlag) {
                comboBoxCheckInfoUnit.setSelectedIndex(0);
            }
        }
        comboboxFlag = true;
        this.setMessage(messageNyu);
        fireChangedEquipGokiComboboxItem((CheckInfoDispComboBoxItem) comboBoxCheckInfoUnit
            .getSelectedItem());
    }

    /**
     * <p>[概 要] スプレッドシート・コンボボックスをクリアします。</p>
     * <p>[詳 細] 該当データ無しの場合に呼び出されます。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/23 v2_2-22 追加</p>
     * @param shindanG 診断グループ識別
     */
    void updateEquipInfo(String shindanG) {

        // 画面の診断情報スプレッドシートの情報をクリア
        this.comboboxFlag = false;
        labelCheckInfo.setText(null);
        //CW22-5003SI 削除開始
        //comboBoxCheckInfoUnit.removeAllItems();

        //SubordntCheckInfo itemAll = new SubordntCheckInfo();
        //itemAll.setSotNm1(ALL_SELECT);
        //itemAll.setShindanG(shindanG);
        //comboBoxCheckInfoUnit.addItem(new CheckInfoDispComboBoxItem(itemAll));
        //CW22-5003SI 削除終了
        comboboxFlag = true;
        //CW22-5003SI 削除行
        //fireChangedEquipGokiComboboxItem((CheckInfoDispComboBoxItem) comboBoxCheckInfoUnit.getSelectedItem());
    }

    //v2_2-22 削除開始
    ///**
    // * <p>[概 要] 引数の診断情報、従属診断情報を画面に反映します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param checkInfo 診断情報
    // * @param subordntCheckInfo 従属診断情報
    // */
    //void updateEquipInfo(CheckInfo[] checkInfo,
    //    SubordntCheckInfo[] subordntCheckInfo) {

    //    // 選択アイテム無し
    //    this.updateEquipInfo(checkInfo, subordntCheckInfo, checkInfoDispReqCP
    //        .getSotiId(), checkInfoDispReqCP.getKoSotiId());
    //}

    ///**
    // * <p>[概 要] 引数の診断情報、従属診断情報を画面に反映します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param checkInfo 診断情報
    // * @param subordntCheckInfo 従属診断情報
    // * @param selectedItem 選択状態の設備・号器コンボボックス
    // */
    //void updateEquipInfo(CheckInfo[] checkInfo,
    //    SubordntCheckInfo[] subordntCheckInfo,
    //    CheckInfoDispComboBoxItem selectedItem) {

    //    if (selectedItem == null) {
    //        // 選択アイテムがないとき

    //        updateEquipInfo(checkInfo, subordntCheckInfo);
    //    } else {

    //        SubordntCheckInfo sci = selectedItem.getSubordntCheckInfo();

    //        this.updateEquipInfo(checkInfo, subordntCheckInfo, sci.getSotiId(),
    //            sci.getKoSotiId());
    //    }
    //}

    ///**
    // * <p>[概 要] 引数の診断情報、従属診断情報を画面の設備情報パネル、
    // *            診断情報スプレッドシートへ反映します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param checkInfo 診断情報
    // * @param subordntCheckInfo 従属診断情報
    // * @param sotiId 監視装置ＩＤ
    // * @param koSotiId 子監視装置ＩＤ
    // */
    //void updateEquipInfo(CheckInfo[] checkInfo,
    //    SubordntCheckInfo[] subordntCheckInfo, String sotiId, String koSotiId) {

    //    // 画面の設備情報パネル、診断情報スプレッドシートの情報をクリア
    //    this.clearEquipInfo();
    //    this.comboboxFlag = false;
    //    boolean foundSelectedItemFlag = false;
    //    if (subordntCheckInfo != null && 0 < subordntCheckInfo.length) {
    //        ArrayList checkInfoArrayList = new ArrayList(
    //            subordntCheckInfo.length);
    //        int length = subordntCheckInfo.length;
    //        for (int i = 0; i < length; i++) {
    //            CheckInfoDispComboBoxItem item = null;
    //            int size = checkInfoArrayList.size();
    //            for (int j = 0; j < size; j++) {
    //                CheckInfoDispComboBoxItem temp = (CheckInfoDispComboBoxItem) checkInfoArrayList
    //                    .get(j);
    //                if (temp.equalEquipGokiStat(subordntCheckInfo[i]
    //                    .getSotiId(), subordntCheckInfo[i].getKoSotiId())) {
    //                    item = temp;
    //                }
    //            }

    //            if (item == null) {
    //                item = new CheckInfoDispComboBoxItem(subordntCheckInfo[i]);
    //                checkInfoArrayList.add(item);
    //            }
    //            if (subordntCheckInfo[i].getSindan2() != null) {
    //                item.add(subordntCheckInfo[i].getSindan2());
    //            }
    //            if (subordntCheckInfo[i].getKizokuFlg() == KizokuFlgConstants.FLAG_OFF) {
    //                // 継続無しのレコードの場合
    //                item.setMessageNyu(subordntCheckInfo[i].getMessageNyu());
    //            }
    //        }
    //        for (Iterator i = checkInfoArrayList.iterator(); i.hasNext();) {
    //            CheckInfoDispComboBoxItem item = (CheckInfoDispComboBoxItem) i
    //                .next();
    //            comboBoxEquipGoki.addItem(item);
    //            // 監視装置、子監視装置ＩＤ、設備
    //            if (!foundSelectedItemFlag
    //                && item.equalEquipGokiStat(sotiId, koSotiId)) {
    //                MHH.debug("選択状態を設定");
    //                comboBoxEquipGoki.setSelectedItem(item);
    //                foundSelectedItemFlag = true;
    //            }
    //        }
    //        if (!foundSelectedItemFlag) {
    //            comboBoxEquipGoki.setSelectedIndex(0);
    //        }
    //        buttonPrintOut.setEnabled(true);
    //        comboBoxEquipGoki.setEnabled(true);
    //    }
    //    comboboxFlag = true;
    //    fireChangedEquipGokiComboboxItem((CheckInfoDispComboBoxItem) comboBoxEquipGoki
    //        .getSelectedItem());
    //}
    //v2_2-22 削除終了

    /**
     * <p>[概 要] 印刷ボタンのアクションを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event アクションイベント
     */
    private void buttonPrintOutActionPerformed(ActionEvent event) {

        //v2_2-22 変更行
        //CheckInfoDispComboBoxItem selection = (CheckInfoDispComboBoxItem) getComboBoxEquipGoki()
        CheckInfoDispComboBoxItem selection = (CheckInfoDispComboBoxItem) getComboBoxCheckInfoUnit()
            .getSelectedItem();

        // ①　xml 作成処理
        String xml = null;
        try {
            //v2_2-22 変更開始
            //xml = CheckInfoDispXMLHelper.toCheckInfoDispXML(selection);
            //CW22-0041SI 修正開始
            //if (ALL_SELECT.equals(selection.getSubordntCheckInfo().getSotNm1())) {
            //    xml = CheckInfoDispXMLHelper.toCheckInfoDispXML(subordntCheckInfo,
            //            checkInfoDispReqCP, textFieldEquipGoki.getText());
            //} else {
            //    xml = CheckInfoDispXMLHelper.toCheckInfoDispXML(
            //            selection.getSubordntCheckInfo(), selection.getShindan2(),
            //            checkInfoDispReqCP, textFieldEquipGoki.getText(), selection.toString(), true);
            //}
            xml = CheckInfoDispXMLHelper.toCheckInfoDispXML(subordntCheckInfo, checkInfoDispReqCP,
                    textFieldEquipGoki.getText(), selection);
            //CW22-0041SI 修正終了
            //v2_2-22 変更終了
        } catch (Exception e) {
            // エラーログを出力
            ErrorLogHelper logHelper = new ErrorLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId("CZ00102");
            logHelper.setException(e);
            logHelper.writeLog();

            // ダイアログを作成し表示
            BaseDialog dialog = BaseDialog.createDialog(this,
                FUNCTION_NAME, null, DialogConstants.BUTTON_KIND_OK,
                DialogConstants.MESSAGE_KIND_ERROR, "CZ00115");
            dialog.showDialog();
            return;
        }

        MHH.debug(xml);

        // ②　xml → html 変換処理
        String html = null;
        try {
            html = XsltHelper.transform(xml, "CheckInfoDisp.xsl");
        } catch (Exception e) {
            // エラーログを出力
            ErrorLogHelper logHelper = new ErrorLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId("CZ00112");
            logHelper.setException(e);
            logHelper.writeLog();
            // ダイアログを作成し表示
            BaseDialog dialog = BaseDialog.createDialog(this,
                FUNCTION_NAME, null, DialogConstants.BUTTON_KIND_OK,
                DialogConstants.MESSAGE_KIND_ERROR, "CZ00115");
            dialog.showDialog();
            return;
        }
        MHH.debug(html);

        // ③ html ファイル出力処理
        FileOutputStream fos = null;
        String path = null;
        boolean output = false;
        try {
            // ファイル名の取得
            String filename = FileNameMaker.makeHtmlFileName(FUNCTION_NAME);

            // ファイルを出力するディレクトリのチェック
            File f = new File(ClientCommonPathConstants.HTML_PATH);
            if (!f.exists()) {

                // ディレクトリが存在しなければ作成
                f.mkdirs();
                if (MHH.isDebug()) {
                    MHH.debug("ディレクトリを作成しました[" + f.getAbsolutePath() + "]");
                }
            }

            path = ClientCommonPathConstants.HTML_PATH
                + ClientUtil.FILE_SEPARATOR + filename;
            // FileOutputStream
            fos = new FileOutputStream(path);
            fos.write(html.getBytes());
        } catch (Exception e) {

            // エラーログを出力
            ErrorLogHelper logHelper = new ErrorLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId("CZ00112");
            logHelper.setException(e);
            logHelper.writeLog();

            // ダイアログを作成し表示
            BaseDialog dialog = BaseDialog.createDialog(this,
                FUNCTION_NAME, null, DialogConstants.BUTTON_KIND_OK,
                DialogConstants.MESSAGE_KIND_ERROR, "CZ00115");
            dialog.showDialog();

        } finally {
            if (fos != null) {
                try {
                    fos.close();
                    output = true;
                } catch (IOException e) {
                    // エラーログを出力
                    ErrorLogHelper logHelper = new ErrorLogHelper();
                    logHelper.setExecutorName(FUNCTION_NAME);
                    logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
                    logHelper.setMessageId("CZ00112");
                    logHelper.setException(e);
                    logHelper.writeLog();

                    // ダイアログを作成し表示
                    BaseDialog dialog = BaseDialog.createDialog(this,
                        FUNCTION_NAME, null, DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_ERROR, "CZ00115");
                    dialog.showDialog();
                }
            }
        }

        // ④ ブラウザ表示処理
        if (output) {
            MHH.debug(path);
            try {
                HtmlUtil.showie(path);
            } catch (IOException e) {

                // エラーログを出力
                ErrorLogHelper logHelper = new ErrorLogHelper();
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setUserId((ClientCommonInfo.getInstance())
                    .getUserId());
                logHelper.setMessageId("CZ00115");
                logHelper.setException(e);
                logHelper.writeLog();

                // ダイアログを作成し表示
                BaseDialog dialog = BaseDialog.createDialog(this,
                    FUNCTION_NAME, null, DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_ERROR, "CZ00115");
                dialog.showDialog();
            }
        }
    }

    //v2_2-22 削除開始
    ///**
    // * <p>[概 要] 画面の設備情報パネル、診断情報スプレッドシートの情報をクリアします。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // */
    //private void clearEquipInfo() {

    //    comboboxFlag = false;
    //    this.labelCheckInfo.setText(null);
    //    this.textFieldFloor.setText(null);
    //    this.comboBoxEquipGoki.removeAllItems();
    //    this.textFieldSisnkai.setText(null);
    //    this.textFieldSisnjgsh.setText(null);
    //    comboboxFlag = true;
    //}
    //v2_2-22 削除終了

    /**
     * <p>[概 要] 閉じるボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 閉じるボタン
     */
    private BaseButton getButtonClose() {

        if (buttonClose == null) {
            buttonClose = new BaseButton();
            buttonClose.setLocation(625, 400);
            buttonClose.setText("閉じる");
            buttonClose.addActionListener(new CloseButtonActionAdapter(this));
        }
        return buttonClose;
    }

    /**
     * <p>[概 要] 次ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 次ボタン
     */
    private BaseButton getButtonNext() {

        if (buttonNext == null) {
            buttonNext = new BaseButton();
            buttonNext.setLocation(505, 400);
            buttonNext.setText("次＞");
            buttonNext.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {

                    new AfterCheckInfoGetEventThread(checkInfoDispCL, labelMessage.getText()).start();
                }
            });
        }
        return buttonNext;
    }

    /**
     * <p>[概 要] 前ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 前ボタン
     */
    BaseButton getButtonPrev() {

        if (buttonPrev == null) {
            buttonPrev = new BaseButton();
            buttonPrev.setLocation(385, 400);
            buttonPrev.setText("＜前");
            buttonPrev.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {

                    //v2_2-22 変更行
                    //new BeforeCheckInfoGetEventThread(checkInfoDispCL).start();
                    new BeforeCheckInfoGetEventThread(checkInfoDispCL, labelMessage.getText()).start();
                }
            });
        }
        return buttonPrev;
    }

    /**
     * <p>[概 要] 印刷ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 印刷ボタン
     */
    BaseButton getButtonPrintOut() {

        if (buttonPrintOut == null) {
            buttonPrintOut = new BaseButton();
            buttonPrintOut.setLocation(10, 10);
            buttonPrintOut.setText("印刷");
            buttonPrintOut.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent event) {

                    buttonPrintOutActionPerformed(event);
                }
            });
        }
        return buttonPrintOut;
    }

    //v2_2-22 削除開始
    ///**
    // * <p>[概 要] 設備・号器コンボボックスを返します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @return 設備・号器コンボボックス
    // */
    //private BaseComboBox getComboBoxEquipGoki() {

    //    if (comboBoxEquipGoki == null) {
    //        comboBoxEquipGoki = new BaseComboBox();
    //        comboBoxEquipGoki.setLocation(215, 15);
    //        comboBoxEquipGoki.setSize(450, 25);
    //        comboBoxEquipGoki.addActionListener(new ActionListener() {

    //            public void actionPerformed(ActionEvent e) {

    //                if (comboboxFlag) {
    //                    MHH.debug("アイテム選択変更");
    //                    fireChangedEquipGokiComboboxItem((CheckInfoDispComboBoxItem) comboBoxEquipGoki
    //                        .getSelectedItem());
    //                }
    //            }
    //        });
    //    }
    //    return comboBoxEquipGoki;
    //}
    //v2_2-22 削除終了

    /**
     * <p>[概 要] 診断情報単位コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/23 v2_2-22 追加</p>
     * @return 診断情報単位コンボボックス
     */
    private BaseComboBox getComboBoxCheckInfoUnit() {

        if (comboBoxCheckInfoUnit == null) {
            comboBoxCheckInfoUnit = new BaseComboBox();
            comboBoxCheckInfoUnit.setLocation(110, 155);
            comboBoxCheckInfoUnit.setSize(425, 25);
            comboBoxCheckInfoUnit.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {

                    if (comboboxFlag) {
                        if (comboBoxCheckInfoUnit.getSelectedItem() != null
                                && comboBoxCheckInfoUnit.getSelectedItem().equals(lastSelectedItem)) {
                            if (MHH.isDebug()) {
                                MHH.debug("同一アイテム選択");
                            }
                            return;
                        }
                        lastSelectedItem = comboBoxCheckInfoUnit.getSelectedItem();
                        if (MHH.isDebug()) {
                            MHH.debug("アイテム選択変更");
                        }
                        fireChangedEquipGokiComboboxItem((CheckInfoDispComboBoxItem) comboBoxCheckInfoUnit
                            .getSelectedItem());
                    }
                }
            });
            //CW22-5003SI 追加行
            comboBoxCheckInfoUnit.setEnabled(false);
        }
        return comboBoxCheckInfoUnit;
    }

    /**
     * <p>[概 要] コンテントペインを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return コンテントペイン
     */
    private BasePanel getJContentPane() {

        if (jContentPane == null) {

            jContentPane = new BasePanel();
            jContentPane.setLayout(null);
            jContentPane.add(getButtonPrintOut());
            jContentPane.add(getPanelBillInfo(), null);
            jContentPane.add(getPanelEquipInfo(), null);

            //v2_2-22 追加開始
            labelCheckInfoUnit = new BaseLabel();
            labelCheckInfoUnit.setText("診断情報単位：");
            labelCheckInfoUnit.setLocation(15, 155);
            labelCheckInfoUnit.setSize(90, 25);
            jContentPane.add(labelCheckInfoUnit);
            jContentPane.add(getComboBoxCheckInfoUnit());
            //v2_2-22 追加終了

            jContentPane.add(getScrollPaneCheckInfo(), null);
            jContentPane.add(getButtonClose(), null);
            jContentPane.add(getButtonNext(), null);
            jContentPane.add(getButtonPrev(), null);
            jContentPane.add(getLabelMessage(), null);

            ContentPaneComponentAdapter cpca = new ContentPaneComponentAdapter();
            cpca.setViewHeight(465);
            cpca.setHeaderHeight(185);
            cpca.setMinimumResizeHeight(45);
            cpca.setFooterHeight(80);
            cpca.addResizeComponent(getScrollPaneCheckInfo());
            cpca.addRelocationComponent(getButtonClose());
            cpca.addRelocationComponent(getButtonNext());
            cpca.addRelocationComponent(getButtonPrev());
            cpca.addRelocationComponent(labelMessage);
            jContentPane.addComponentListener(cpca);
        }
        return jContentPane;
    }

    /**
     * <p>[概 要] 診断情報ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 診断情報テキストエリア
     */
    private BaseLabel getLabelCheckInfo() {

        if (labelCheckInfo == null) {
            labelCheckInfo = new BaseLabel();
            labelCheckInfo.setOpaque(true);
            labelCheckInfo.setBackground(ScreenColorConstants.BACK_HTML_SPRE);
            labelCheckInfo.setVerticalAlignment(SwingConstants.TOP);
        }
        return labelCheckInfo;
    }

    /**
     * <p>[概 要] ステータスラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ステータスラベル
     */
    private BaseLabel getLabelMessage() {

        if (labelMessage == null) {
            labelMessage = new BaseLabel();
            labelMessage.setLocation(10, 430);
            labelMessage.setSize(725, 25);
            labelMessage.setText("");
            labelMessage.setBorder(new BevelBorder(BevelBorder.LOWERED));
        }
        return labelMessage;
    }

    /**
     * <p>[概 要] ビル情報パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル情報パネル
     */
    private BasePanel getPanelBillInfo() {

        if (panelBillInfo == null) {

            panelBillInfo = new BasePanel();
            panelBillInfo.setLayout(null);

            panelBillInfo.setLocation(10, 45);
            panelBillInfo.setSize(725, 50);
            panelBillInfo.setBorder(new BaseTitledBorder("ビル"));

            labelSiten = new BaseLabel();
            labelSiten.setText("エリア：");
            labelSiten.setLocation(10, 15);
            labelSiten.setSize(50, 25);

            labelEigyo = new BaseLabel();
            labelEigyo.setText("県域：");
            labelEigyo.setLocation(140, 15);
            labelEigyo.setSize(40, 25);

            labelSc = new BaseLabel();
            labelSc.setLocation(260, 15);
            labelSc.setText("サービスセンタ：");
            labelSc.setSize(100, 25);

            labelBill = new BaseLabel();
            labelBill.setLocation(505, 15);
            labelBill.setText("ビル：");
            labelBill.setSize(40, 25);

            panelBillInfo.add(labelSiten);
            panelBillInfo.add(labelEigyo);
            panelBillInfo.add(labelSc, null);
            panelBillInfo.add(labelBill, null);
            panelBillInfo.add(getTextFieldSiten(), null);
            panelBillInfo.add(getTextFieldEigyo(), null);
            panelBillInfo.add(getTextFieldSc(), null);
            panelBillInfo.add(getTextFieldBill(), null);
        }
        return panelBillInfo;
    }

    /**
     * <p>[概 要] 設備情報パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備情報パネル
     */
    private BasePanel getPanelEquipInfo() {

        if (panelEquipInfo == null) {

            panelEquipInfo = new BasePanel();

            panelEquipInfo.setLayout(null);
            panelEquipInfo.setLocation(10, 100);
            //v2_2-22 変更行
            //panelEquipInfo.setSize(725, 80);
            panelEquipInfo.setSize(725, 50);
            panelEquipInfo.setBorder(new BaseTitledBorder("設備"));

            labelFloor = new BaseLabel();
            labelFloor.setText("フロア：");
            labelFloor.setLocation(10, 15);
            labelFloor.setSize(50, 25);

            labelEquipGoki = new BaseLabel();
            labelEquipGoki.setText("設備・号器：");
            labelEquipGoki.setLocation(135, 14);
            labelEquipGoki.setSize(80, 25);

            //v2_2-22 削除開始
            //labelSisnkai = new BaseLabel();
            //labelSisnkai.setText("資産管理会社：");
            //labelSisnkai.setLocation(10, 45);
            //labelSisnkai.setSize(90, 25);

            //labelSisnjgsh = new BaseLabel();
            //labelSisnjgsh.setText("資産管理事業所：");
            //labelSisnjgsh.setLocation(355, 45);
            //labelSisnjgsh.setSize(100, 25);

            //panelEquipInfo.add(labelEquipGoki, null);
            //panelEquipInfo.add(labelSisnkai, null);
            //panelEquipInfo.add(labelSisnjgsh, null);
            //panelEquipInfo.add(getTextFieldFloor(), null);
            //panelEquipInfo.add(getTextFieldSisnkai(), null);
            //panelEquipInfo.add(getTextFieldSisnjgsh(), null);
            //panelEquipInfo.add(getComboBoxEquipGoki(), null);

            //panelEquipInfo.add(labelFloor, null);
            //v2_2-22 削除終了
            //v2_2-22 追加開始
            panelEquipInfo.add(labelFloor, null);
            panelEquipInfo.add(getTextFieldFloor(), null);
            panelEquipInfo.add(labelEquipGoki, null);
            panelEquipInfo.add(getTextEquipGoki(), null);
            //v2_2-22 追加終了
        }
        return panelEquipInfo;
    }

    /**
     * <p>[概 要] スクロールペインを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return スクロールペイン
     */
    private JScrollPane getScrollPaneCheckInfo() {

        if (scrollPaneCheckInfo == null) {

            scrollPaneCheckInfo = new JScrollPane();
            scrollPaneCheckInfo.setViewportView(getLabelCheckInfo());
            scrollPaneCheckInfo.setLocation(10, 185);
            scrollPaneCheckInfo.setSize(725, 200);
        }
        return scrollPaneCheckInfo;
    }

    /**
     * <p>[概 要] ビルテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルテキストフィールド
     */
    private BaseTextField getTextFieldBill() {

        if (textFieldBill == null) {
            textFieldBill = new BaseTextField();
            textFieldBill.setLocation(545, 15);
            textFieldBill.setSize(170, 25);
            textFieldBill.setLimitLen(26, false);
            textFieldBill.setEditable(false);
        }
        return textFieldBill;
    }

    /**
     * <p>[概 要] 県域テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域テキストフィールド
     */
    private BaseTextField getTextFieldEigyo() {

        if (textFieldEigyo == null) {
            textFieldEigyo = new BaseTextField();
            textFieldEigyo.setLocation(180, 15);
            textFieldEigyo.setSize(75, 25);
            textFieldEigyo.setLimitLen(10, false);
            textFieldEigyo.setEditable(false);
        }
        return textFieldEigyo;
    }

    /**
     * <p>[概 要] フロアテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フロアテキストフィールド
     */
    private BaseTextField getTextFieldFloor() {

        if (textFieldFloor == null) {
            textFieldFloor = new BaseTextField();
            textFieldFloor.setLocation(60, 15);
            textFieldFloor.setSize(70, 25);
            textFieldFloor.setLimitLen(10, false);
            textFieldFloor.setEditable(false);
        }
        return textFieldFloor;
    }

    /**
     * <p>[概 要] サービスセンタテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域テキストフィールド
     */
    private BaseTextField getTextFieldSc() {

        if (textFieldSc == null) {
            textFieldSc = new BaseTextField();
            textFieldSc.setLocation(360, 15);
            textFieldSc.setSize(140, 25);
            textFieldSc.setLimitLen(40, false);
            textFieldSc.setEditable(false);
        }
        return textFieldSc;
    }

    //v2_2-22 削除開始
    ///**
    // * <p>[概 要] 資産管理事業所テキストフィールドを返します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @return 資産管理事業所テキストフィールド
    // */
    //private BaseTextField getTextFieldSisnjgsh() {

    //    if (textFieldSisnjgsh == null) {
    //        textFieldSisnjgsh = new BaseTextField();
    //        textFieldSisnjgsh.setLocation(455, 45);
    //        textFieldSisnjgsh.setSize(250, 25);
    //        textFieldSisnjgsh.setLimitLen(40, false);
    //        textFieldSisnjgsh.setEditable(false);
    //    }
    //    return textFieldSisnjgsh;
    //}

    ///**
    // * <p>[概 要] 資産管理会社テキストフィールドを返します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @return 資産管理会社テキストフィールド
    // */
    //private BaseTextField getTextFieldSisnkai() {

    //    if (textFieldSisnkai == null) {
    //        textFieldSisnkai = new BaseTextField();
    //        textFieldSisnkai.setLocation(100, 45);
    //        textFieldSisnkai.setSize(250, 25);
    //        textFieldSisnkai.setLimitLen(40, false);
    //        textFieldSisnkai.setEditable(false);
    //    }
    //    return textFieldSisnkai;
    //}
    //v2_2-22 削除終了

    /**
     * <p>[概 要] 設備・号器テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/23 v2_2-22 追加</p>
     * @return 設備・号器テキストフィールド
     */
    private BaseTextField getTextEquipGoki() {

        if (textFieldEquipGoki == null) {
            textFieldEquipGoki = new BaseTextField();
            textFieldEquipGoki.setLocation(215, 15);
            textFieldEquipGoki.setSize(410, 25);
            textFieldEquipGoki.setLimitLen(66, false);
            textFieldEquipGoki.setEditable(false);
        }
        return textFieldEquipGoki;
    }

    /**
     * <p>[概 要] エリアテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エリアテキストフィールド
     */
    private BaseTextField getTextFieldSiten() {

        if (textFieldSiten == null) {
            textFieldSiten = new BaseTextField();
            textFieldSiten.setLocation(60, 15);
            textFieldSiten.setSize(75, 25);
            textFieldSiten.setLimitLen(10, false);
            textFieldSiten.setEditable(false);
        }
        return textFieldSiten;
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {

        //IV-V1-2-1 修正行
        //super.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 750, 500));
        super.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 750 + GraphicsUtil.WINDOW_MARGIN_LEFT
             + GraphicsUtil.WINDOW_MARGIN_RIGHT, 500 + GraphicsUtil.WINDOW_MARGIN_TOP + GraphicsUtil.WINDOW_MARGIN_BOTTOM));

        super.setFunctionId(FUNCTION_ID);

        super.setContentPane(getJContentPane());

        super.setTitle(FUNCTION_NAME);

        // マウスアダプタの登録
        this.addMouseListener(new CheckInfoDispMouseAdapter(this));

        //v2_2-22 削除開始
        //// 初期の活性化制御
        //buttonPrintOut.setEnabled(false);
        //comboBoxEquipGoki.setEnabled(false);
        //v2_2-22 削除終了
    }

    /**
     * <p>[概 要] フォーカスポリシーを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    void setFocusPolicy() {

        BaseFocusTraversalPolicy policy = new BaseFocusTraversalPolicy();
        policy.addOrderComponent(getButtonPrintOut());
        //v2_2-22 変更行
        //policy.addOrderComponent(getComboBoxEquipGoki());
        policy.addOrderComponent(getComboBoxCheckInfoUnit());
        policy.addOrderComponent(getButtonPrev());
        policy.addOrderComponent(getButtonNext());
        policy.addOrderComponent(getButtonClose());
        super.setFocusTraversalPolicy(policy);
    }

    /**
     * <p>[概 要] ビル情報パネルを引数の診断情報表示画面受取パラメータで
     *            更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCp 診断情報表示画面受取パラメータ
     */
    private void updateBillInfo(ICheckInfoDispCP newCp) {

        // エリアを設定
        textFieldSiten.setText(newCp.getSitenNm());

        // 県域を設定
        textFieldEigyo.setText(newCp.getEigyoNm());

        // サービスセンタを設定
        textFieldSc.setText(newCp.getScNm());

        // ビルを設定
        textFieldBill.setText(createBillText(newCp.getBlrankCd(), newCp
            .getBlrankNm(), newCp.getBillNm()));

        // ビルツールチップを設定
        textFieldBill.setToolTipText(createToolTipText(newCp.getBillId(), newCp
            .getBillKnm(), newCp.getSisnkaiNm()));

        //v2_2-22 追加開始
        // フロアを設定
        textFieldFloor.setText(newCp.getFloorNm());

        // 設備・号機を設定
        textFieldEquipGoki.setText(createEquipGokiText(newCp.getSotNm1(), newCp.getSotNm2(), newCp.getGoki()));
        //v2_2-22 追加終了
    }

    /**
     * <p>[概 要] ビルテキストフィールドに表示させるテキストを作成し
     *            その文字列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bilrankCd ビルランクコード
     * @param blrankNm ビルランク名称
     * @param billNm ビル名称
     * @return ビルテキストフィールドに表示させるテキスト
     */
    static String createBillText(int bilrankCd, String blrankNm, String billNm) {

        StringBuffer billText = new StringBuffer();
        if (bilrankCd == NullValueConstants.INT_NULL) {
            billText.append("－");
        } else if (blrankNm == null) {
            billText.append("？");
        } else if (blrankNm.equals("　")) {
            billText.append("");
        } else {
            billText.append(blrankNm);
        }
        if (billNm != null) {
            billText.append(billNm);
        }
        return billText.toString();
    }

    /**
     * <p>[概 要] 画面タイトルに表示させるテキストを作成し
     *            その文字列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billNm ビル名称
     * @param sotNm1 監視装置名称(共有)
     * @param sotNm2 監視装置名称(個別)
     * @param goki 号器
     * @return 画面タイトルに表示させるフォーマットに編集作成した文字列
     */
    private static String createTitleText(String billNm, String sotNm1,
        String sotNm2, int goki) {

        StringBuffer title = new StringBuffer(FUNCTION_NAME);
        title.append("　");
        title.append(billNm == null ? "？？？？？？？？？？？？" : billNm);
        title.append("　");
        title.append(sotNm1 == null ? "？？？？？？？？？？？？？？？" : sotNm1);
        if (sotNm2 != null) {
            title.append(" ");
            title.append(sotNm2);
        }
        if (goki != NullValueConstants.INT_NULL) {
            title.append(" ");
            title.append(goki);
        }
        return title.toString();
    }

    /**
     * <p>[概 要] ビルテキストフィールドに表示させるツールチップテキストを作成し
     *            その文字列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billId ビルID
     * @param billKnm ビル読み仮名
     * @param sisnkaiNm ビル資産管理会社
     * @return ビルテキストフィールドに表示させるツールチップテキスト
     */
    private static String createToolTipText(String billId, String billKnm,
        String sisnkaiNm) {

        StringBuffer tooltipText = new StringBuffer();

        tooltipText.append(ClientUtil.TOOL_TIP_HEAD_TEXT);

        tooltipText.append("ビル読み仮名　　：");

        if (billId == null) {
            tooltipText.append("？？？？？？？？？？？？？？？？？？？？？？？？？？？？？？");
        } else if (billKnm == null) {
            tooltipText.append("－");
        } else {
            tooltipText.append(billKnm);
        }
        tooltipText.append("<br>");
        tooltipText.append("ビル資産管理会社：");

        if (sisnkaiNm != null) {
            tooltipText.append(sisnkaiNm);
        }

        tooltipText.append(ClientUtil.TOOL_TIP_FOOT_TEXT);

        return tooltipText.toString();
    }

    /**
     * <p>[概 要] 設備・号機テキストフィールドに表示させるテキストを作成し
     *            その文字列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/02/01 v2_2-22 追加</p>
     * @param sotNm1 監視装置名称(共有)
     * @param sotNm2 監視装置名称(個別)
     * @param goki 号器
     * @return 設備・号機テキストフィールドに表示させるフォーマットに編集作成した文字列
     */
    static String createEquipGokiText(String sotNm1, String sotNm2, int goki) {
        StringBuffer equip = new StringBuffer();

        if (sotNm1 != null) {
            equip.append(sotNm1);
        }
        equip.append(" ");
        if (sotNm2 != null) {
            equip.append(sotNm2);
        }

        equip.append(" ");

        String gokiNm;
        if (goki != NullValueConstants.INT_NULL) {

            gokiNm = String.valueOf(goki);
        } else {

            gokiNm = "";
        }

        return StringUtil.rightPadding(equip.toString(), " ", 62)
            + StringUtil.leftPadding(gokiNm, " ", 4);
    }
}

/*
 * $Log: CheckInfoDispCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
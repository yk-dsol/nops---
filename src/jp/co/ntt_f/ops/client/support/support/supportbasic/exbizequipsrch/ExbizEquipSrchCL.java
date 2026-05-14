package jp.co.ntt_f.ops.client.support.support.supportbasic.exbizequipsrch;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import javax.swing.SwingUtilities;

import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
// IV-V1-2-1 修正行
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCheckBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
// IV-V1-2-1 修正開始
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableCellInfo;
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableCellInfo;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRowGroup;
// IV-V1-2-1 修正終了
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextField;
// IV-V1-2-1 修正行
// import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.support.base.AbstractSupportFrame;
import jp.co.ntt_f.ops.client.support.common.IMessageReceiver;
import jp.co.ntt_f.ops.client.support.common.SComEventThread;
import jp.co.ntt_f.ops.client.support.common.SComFomatter;
import jp.co.ntt_f.ops.client.support.common.StringSplitter;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.exbizequipsrch.ExbizEquipSrchBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.exbizequipsrch.ExbizEquipSrchListBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

// IV-V1-2-1 削除行
// import com.klg.jclass.table.JCTableEnum;

/**
 * <p>[概 要] 業拡設備検索画面です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
 * <p>[履 歴] 2006/05/22 CWK2-0078 FC バグ修正。
 *            2006/05/22 CWK2-0174 SI4 バグ修正。
 *            2006/06/16 CWK2-0112 PT2 対応。
 *            2026/02/13 IV-V1-2-1 削除。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 松丸政明 初版
 * @author 2006/05/22 相原 淳二 CWK2-0078 FC バグ修正
 * @author 2006/05/22 相原 淳二 CWK2-0174 SI4 バグ修正
 * @author 2006/06/16 山口 優 CWK2-0112 PT2 ビルテキスト幅修正
 * @author 2026/02/13 久保田 萌実 IV-V1-2-1 削除
 */
public class ExbizEquipSrchCL extends AbstractSupportFrame implements IMessageReceiver {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ExbizEquipSrchCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 機能IDに画面IDを設定します。
     */
    private static final String FUNCTION_ID = "F010900";

    /**
     * 機能名に画面名を設定します。
     */
    private static final String FUNCTION_NAME = "業拡設備検索";

    /**
     * メッセージIDです。
     */
    private static final String MESSAGE_ID = "BF0800";

    /**
     * メインパネルです。
     */
    private BasePanel  mainPanel = null;

    /**
     * 資産管理会社ラベルです。
     */
    private BaseLabel labelMngComp = null;

    /**
     * エリアラベルです。
     */
    private BaseLabel labelArea = null;

    /**
     * 県域ラベルです。
     */
    private BaseLabel labelPrereg = null;

    /**
     * サービスセンタラベルです。
     */
    private BaseLabel labelServCnt = null;

    /**
     * ビル名称ラベルです。
     */
    private BaseLabel labelBil = null;

    /**
     * 資産管理会社名称テキストフィールドです。
     */
    private BaseTextField sisnkaiTextFild = null;

    /**
     * エリア名称テキストフィールドです。
     */
    private BaseTextField areaTextFild = null;

    /**
     * 県域名称テキストフィールドです。
     */
    private BaseTextField kenikiTextFild = null;

    /**
     * サービスセンタ名称テキストフィールドです。
     */
    private BaseTextField scTextFild = null;

    /**
     * ビル名称テキストフィールドです。
     */
    private BaseTextField bilNameTextField = null;

    /**
     * 検索ボタンです。
     */
    private BaseButton searchBtn = null;

    /**
     * クリアボタンです。
     */
    private BaseButton clearBtn = null;

    /**
     * 閉じるボタンです。
     */
    private BaseButton closeBtn = null;

    /**
     * 確定ボタンです。
     */
    private BaseButton fixBtn = null;

    //*******************テーブル項目***********************
    /**
     * テーブルカラムヘッダです。
     */
    // CWK2-0078 FC 追加開始
//    public static final String[][] TABLE_COLUMN_HEDAER =
//        {{"選択", "エリア", "県域", "サービスセンタ", "ビル", "設置場所", "装置名"}};
    public static final String[][] TABLE_COLUMN_HEDAER =
          {{"選択", "エリア", "県域", "サービスセンタ", "ビル", "設置場所", "設備"}};
    // CWK2-0078 FC 追加終了

    /**
     * テーブルカラムヘッダの数です。
     */
    public static final int TABLE_COLUMN_SIZE = TABLE_COLUMN_HEDAER[0].length;

    /**
     * テーブルカラムの幅です。
     */
    int[] columnWidth =  {31, 66, 66, 140, 140, 140, 252};

    /**
     * テーブル各カラムの桁数です。
     */
    int[] columnByte =  {1, 10, 10, 20, 20, 20, 40};

    /**
     * テーブル表示可能最大行数です。
     */
    private static final int MAX_TABLE_ROW  = 100;

    /**
     * テーブルデータ追加時の改行数です。
     */
    private static final int INCREMENT_GAP = 1;

    /**
     * 画面間パラメータを渡すためのインターフェースです。
     */
    private IExbizEquipSrchCallBack callBack;

    /**
     * テーブルです。
     */
    private BaseTable tableList;

    /**
     * テーブルです。
     */
    private BaseTable bufferTableList;

    /**
     * 現在選択されているチェックボックスです。
     */
    private BaseCheckBox currentCheckBox = null;

    /**
     * チェックボックス格納リストです。
     */
    private ArrayList checkBoxList = new ArrayList();

    /**
     * １行の高さです。
     */
    private static final int ROW_HEIGHT = 21;

    /**
     * 業拡設備検索画面の受取情報です。
     */
    private ExbizEquipSrchTransferCP paramCp;

    /**
     * 業拡設備検索結果情報です。
     */
    private ExbizEquipSrchListBO res;

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(ExbizEquipSrchCL.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ExbizEquipSrchCL() {
        super(false);
        initialize();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param callBack 画面間パラメータ
     * @param newParameter 画面間パラメータ
     */
    public ExbizEquipSrchCL(IExbizEquipSrchCallBack callBack, ExbizEquipSrchTransferCP newParameter) {
        super(true);
        initialize();
        receiveParentParameter(callBack, newParameter);
    }

    /**
     * <p>[概 要] 画面間パラメータを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCallBack 画面間パラメータ
     * @param newParameter 画面間パラメータ
     */
    public void receiveParentParameter(IExbizEquipSrchCallBack newCallBack,
             ExbizEquipSrchTransferCP newParameter) {
        // IV-V1-2-1 削除開始
//        this.callBack = newCallBack;
//        this.paramCp = newParameter;
//        ((AbstractFrame)callBack).setEnabled(false);
//        setDisplay();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概要] サーバからのレスポンスメッセージ受けます。</p>
     * <p>[詳細] 特にありません。</p>
     * <p>[備考] 特にありません。</p>
     * @param message メッセージ
     */
    public void receiveMessage(ICsMessage message) {
        // IV-V1-2-1 削除開始
//        // 検索の場合
//        if (message instanceof ExbizEquipSrchListBO) {
//            // テーブルのデータを生成
//            this.res = (ExbizEquipSrchListBO) message;
//            updExbizEquipSrchListTable();
//        }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {
    }

    /**
     * <p>[概要] 画面終了時に呼ばれます。</p>
     * <p>[詳細] 特にありません。</p>
     * <p>[備考] 特にありません。</p>
     */
    public void closeActionPerformed() {
        // IV-V1-2-1 削除開始
//        ((AbstractFrame)callBack).setEnabled(true);
//        dispose();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概要] 初期処理を実行します。</p>
     * <p>[詳細] 特にありません。</p>
     * <p>[備考] 特にありません。</p>
     */
    private void initialize() {
        // IV-V1-2-1 削除開始
//        this.setTitle(FUNCTION_NAME);
//
//        // 実行時及び商用環境にはコメントアウト(VisualEditor編集用)
//        //this.setBounds(0, 0, 900, 579);
//        // 実行時及び商用環境ではコメント解除(実行時及び商用環境用)
//        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 900, 579));
//
//        this.setContentPane(getMainPanel());
//
//        // フォーカストラヴァーサルポリシーを生成
//        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
//        // フォーカスオーダーを設定
//        order.addOrderComponent(bilNameTextField);
//        order.addOrderComponent(searchBtn);
//        order.addOrderComponent(clearBtn);
//        order.addOrderComponent(fixBtn);
//        order.addOrderComponent(closeBtn);
//        this.setFocusTraversalPolicy(order);
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 画面に値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void setDisplay() {
        // IV-V1-2-1 削除開始
//        // タイトルの設定をします。
//        this.setTitle(FUNCTION_NAME);
//        // 画面間パラメータを画面に設定します。
//        setParameter();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概要] 画面間パラメータを画面に設定します。</p>
     * <p>[詳細] 特にありません。</p>
     * <p>[備考] 特にありません。</p>
     */
    public void setParameter() {
        // IV-V1-2-1 削除開始
//        if (MHH.isDebug()) {
//            MHH.debug("自画面パラメータ:" + paramCp.toString());
//        }
//        // 資産管理会社名称を表示します。
//        sisnkaiTextFild.setText(SComFomatter.n2FullDisp(paramCp.getSisnkaiNm()));
//        // エリア
//        areaTextFild.setText(SComFomatter.n2FullDisp(paramCp.getSitenNm()));
//        // 県域名称を表示します。
//        kenikiTextFild.setText(SComFomatter.n2FullDisp(paramCp.getEigyoNm()));
//        // サービスセンタ名称を表示します。
//        scTextFild.setText(SComFomatter.n2FullDisp(paramCp.getScNm()));
//        // ビル名称を表示します。
//        bilNameTextField.setText(paramCp.getBillNm());
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] メインパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メインパネル
     */
    private BasePanel getMainPanel() {
        // IV-V1-2-1 削除開始
        // if (mainPanel == null) {
        //     // パネル
        //     mainPanel = new BasePanel();
        //     mainPanel.setLayout(null);
        //     // ラベル
        //     mainPanel.add(getLabelArea(), null);
        //     mainPanel.add(getLabelPrereg(), null);
        //     mainPanel.add(getLabelServCnt(), null);
        //     mainPanel.add(getLabelMngComp(), null);
        //     mainPanel.add(getLabelBil(), null);
        //     // テキストフィールド
        //     mainPanel.add(getSisnkaiTextFild(), null);
        //     mainPanel.add(getAreaTextFild(), null);
        //     mainPanel.add(getKenikiTextFild(), null);
        //     mainPanel.add(getScTextFild(), null);
        //     mainPanel.add(getBilNameTextField(), null);
        //     // ボタン
        //     mainPanel.add(getFixBtn(), null);
        //     mainPanel.add(getSearchBtn(), null);
        //     mainPanel.add(getClearBtn(), null);
        //     mainPanel.add(getCloseBtn(), null);
        //     // テーブル
        //     mainPanel.add(getTableList(), null);
        //     mainPanel.add(getBufferTableList(), null);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
//        return mainPanel;
        return null;
    }

    /**
     * <p>[概 要] 資産管理会社ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社ラベル
     */
    private BaseLabel getLabelMngComp() {
        // IV-V1-2-1 削除開始
        // if (labelMngComp == null) {
        //     labelMngComp = new BaseLabel();
        //     labelMngComp.setBounds(21, 14, 93, 25);
        //     labelMngComp.setText("お客様会社：");
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
//        return labelMngComp;
        return null;
    }

    /**
     * <p>[概 要] エリアラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エリアラベル
     */
    private BaseLabel getLabelArea() {
        // IV-V1-2-1 削除開始
        // if (labelArea == null) {
        //     labelArea = new BaseLabel();
        //     labelArea.setBounds(21, 47, 53, 25);
        //     labelArea.setText("エリア：");
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
//        return labelArea;
        return null;
    }

    /**
     * <p>[概 要] 県域ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域ラベル
     */
    private BaseLabel getLabelPrereg() {
        // IV-V1-2-1 削除開始
        // if (labelPrereg == null) {
        //     labelPrereg = new BaseLabel();
        //     labelPrereg.setBounds(189, 47, 48, 25);
        //     labelPrereg.setText("県域：");
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
//        return labelPrereg;
        return null;
    }

    /**
     * <p>[概 要] サービスセンタラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタラベル
     */
    private BaseLabel getLabelServCnt() {
        // IV-V1-2-1 削除開始
        // if (labelServCnt == null) {
        //     labelServCnt = new BaseLabel();
        //     labelServCnt.setBounds(343, 47, 101, 25);
        //     labelServCnt.setText("サービスセンタ：");
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
//        return labelServCnt;
        return null;
    }

    /**
     * <p>[概 要] ビルラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルラベル
     */
    private BaseLabel getLabelBil() {
        // IV-V1-2-1 削除開始
        // if (labelBil == null) {
        //     labelBil = new BaseLabel();
        //     labelBil.setBounds(21, 81, 68, 26);
        //     labelBil.setText("ビル名称：");
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
//        return labelBil;
        return null;
    }

    /**
     * <p>[概 要] テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社テキストフィールド
     */
    private BaseTextField getSisnkaiTextFild() {
        // IV-V1-2-1 削除開始
        // if (sisnkaiTextFild == null) {
        //     sisnkaiTextFild = new BaseTextField();
        //     // 文字数制限
        //     sisnkaiTextFild.setLimitLen(60, false);
        //     sisnkaiTextFild.setEditable(false);
        //     sisnkaiTextFild.setBounds(131, 15, 378, 25);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
//        return sisnkaiTextFild;
        return null;
    }

    /**
     * <p>[概 要] テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エリアテキストフィールド
     */
    private BaseTextField getAreaTextFild() {
        // IV-V1-2-1 削除開始
        // if (areaTextFild == null) {
        //     areaTextFild = new BaseTextField();
        //     // 文字数制限
        //     areaTextFild.setLimitLen(10, false);
        //     areaTextFild.setEditable(false);
        //     areaTextFild.setBounds(96, 48, 66, 25);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
//        return areaTextFild;
        return null;
    }

    /**
     * <p>[概 要] テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域テキストフィールド
     */
    private BaseTextField getKenikiTextFild() {

        // IV-V1-2-1 削除開始
        // if (kenikiTextFild == null) {

        //     kenikiTextFild = new BaseTextField();
        //     // 文字数制限
        //     kenikiTextFild.setLimitLen(10, false);
        //     kenikiTextFild.setEditable(false);
        //     kenikiTextFild.setBounds(243, 47, 66, 25);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
//        return kenikiTextFild;
        return null;
    }

    /**
     * <p>[概 要] テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタテキストフィールド
     */
    private BaseTextField getScTextFild() {

        // IV-V1-2-1 削除開始
        // if (scTextFild == null) {

        //     scTextFild = new BaseTextField();
        //     // 文字数制限
        //     scTextFild.setLimitLen(20, false);
        //     scTextFild.setEditable(false);
        //     scTextFild.setBounds(476, 47, 133, 25);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
//        return scTextFild;
        return null;
    }

    /**
     * <p>[概 要] テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル名称テキストフィールド
     */
    private BaseTextField getBilNameTextField() {
        // IV-V1-2-1 削除開始
//         if (bilNameTextField == null) {
//             bilNameTextField = new BaseTextField();
//             // 文字数制限
//             // CWK2-0112 PT2 修正行
// //            bilNameTextField.setLimitLen(26, false);
//             bilNameTextField.setLimitLen(40, false);
//             bilNameTextField.setEditable(true);
//             // CWK2-0112 PT2 修正行
// //            bilNameTextField.setBounds(97, 80, 184, 25);
//             bilNameTextField.setBounds(97, 80, 252, 25);
//         }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
//        return bilNameTextField;
        return null;
    }

    /**
     * <p>[概 要] 閉じるボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton 閉じるボタン
     */
    private BaseButton getCloseBtn() {
        // IV-V1-2-1 削除開始
        // if (closeBtn == null) {
        //     closeBtn = new BaseButton("閉じる");
        //     closeBtn.setLocation(767, 504);
        //     closeBtn.addActionListener(new CloseButtonActionAdapter(this));
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
//        return closeBtn;
        return null;
    }

    /**
     * <p>[概 要] 確定ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton 確定ボタン
     */
    private BaseButton getFixBtn() {
        // IV-V1-2-1 削除開始
        // if (fixBtn == null) {
        //     fixBtn = new BaseButton("確 定");
        //     fixBtn.setLocation(23, 504);
        //     fixBtn.setEnabled(false);
        //     fixBtn.addActionListener(new ActionListener() {
        //         public void actionPerformed(ActionEvent e) {
        //             fixBtnActnPerformed();
        //         }
        //     });
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
//        return fixBtn;
        return null;
    }

    /**
     * <p>[概 要] 確定ボタン押下時の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void fixBtnActnPerformed() {
        // IV-V1-2-1 削除開始
//        // 返却値用です。
//        ExbizEquipSrchDelivCP delivCp = new ExbizEquipSrchDelivCP();
//        // 選択されている行を選択します。
//        for (int i = 0; i < checkBoxList.size(); i++) {
//            if (((BaseCheckBox)checkBoxList.get(i)).isSelected()) {
//                Map wkMap = (Map) res.getResult().get(i);
//                // ブロック支店
//                delivCp.setSitenCd(((Integer) wkMap.get(ExbizEquipSrchListBO.SITEN_CD_KEY)).intValue());
//                delivCp.setSitenNm(SComFomatter.convertToNull((String) wkMap.get(ExbizEquipSrchListBO.SITEN_NM_KEY)));
//                // 県域支店
//                delivCp.setEigyoCd(((Integer) wkMap.get(ExbizEquipSrchListBO.EIGYO_CD_KEY)).intValue());
//                delivCp.setEigyoNm(SComFomatter.convertToNull((String) wkMap.get(ExbizEquipSrchListBO.EIGYO_NM_KEY)));
//                // サービスセンタ
//                delivCp.setScCd(((Integer) wkMap.get(ExbizEquipSrchListBO.SCD_KEY)).intValue());
//                delivCp.setScNm(SComFomatter.convertToNull((String) wkMap.get(ExbizEquipSrchListBO.SNM_KEY)));
//                // ビル
//                delivCp.setBillId((String) wkMap.get(ExbizEquipSrchListBO.BILL_ID_KEY));
//                delivCp.setBillNm(SComFomatter.convertToNull((String) wkMap.get(ExbizEquipSrchListBO.BILL_NM_KEY)));
//                // 設置場所
//                delivCp.setBasyo(SComFomatter.convertToNull((String) wkMap.get(ExbizEquipSrchListBO.SECHI_KEY)));
//                // 本体装置
//                delivCp.setHontaiSotiId((String) wkMap.get(ExbizEquipSrchListBO.HONTAISOTI_ID_KEY));
//                delivCp.setSotiNm(SComFomatter.convertToNull((String) wkMap.get(ExbizEquipSrchListBO.HONTAISOTI_NM_KEY)));
//            }
//        }
//        if (MHH.isDebug()) {
//            MHH.debug("[業拡設備検索]→[親画面]:" + delivCp.toString());
//        }
//        // 選択された行を戻します。
//        callBack.exbizEquipSrchCallBack(delivCp);
//        // 画面を閉じます。
//        closeActionPerformed();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 検索ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton 検索ボタン
     */
    private BaseButton getSearchBtn() {
        // IV-V1-2-1 削除開始
        // if (searchBtn == null) {
        //     searchBtn = new BaseButton("検 索");
        //     searchBtn.setLocation(592, 81);
        //     searchBtn.addActionListener(new ActionListener() {
        //         public void actionPerformed(ActionEvent e) {
        //             searchBtnActnPerformed();
        //         }
        //     });
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
//        return searchBtn;
        return null;
    }

    /**
     * <p>[概 要] 検索ボタン押下時の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void searchBtnActnPerformed() {
        // IV-V1-2-1 削除開始
//        // リクエストBOを取得
//        ExbizEquipSrchBO req = getRequest();
//        // 検索処理を非同期で行うスレッド
//        SComEventThread thrd = new SComEventThread(this, req);
//        thrd.start();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] クリアボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton クリアボタン
     */
    private BaseButton getClearBtn() {
        // IV-V1-2-1 削除開始
        // if (clearBtn == null) {
        //     clearBtn = new BaseButton("クリア");
        //     clearBtn.setLocation(711, 81);
        //     clearBtn.addActionListener(new ActionListener() {
        //         public void actionPerformed(ActionEvent e) {
        //             clearBtnActnPerformed();
        //         }
        //     });
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
//        return clearBtn;
        return null;
    }

    /**
     * <p>[概 要] クリアボタン押下時の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void clearBtnActnPerformed() {
        // IV-V1-2-1 削除開始
//        // CWK2-0174 SI4 追加開始
//        // ビル名称を元に戻す
//        //bilNameTextField.setText(paramCp.getBillNm());
//        // ビル名称をクリア（空白"")する
//        bilNameTextField.setText("");
//        // CWK2-0174 SI4 追加終了
        // IV-V1-2-1 削除終了
        
    }

    /**
     * <p>[概 要] テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テーブル
     */
    private BaseTable getTableList() {
        // IV-V1-2-1 削除開始
        // if (tableList == null) {
        //     tableList = createTable();
        //     tableList.setVisible(true);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
//        return tableList;
        return null;
    }

    /**
     * <p>[概 要] テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テーブル
     */
    private BaseTable getBufferTableList() {
        // IV-V1-2-1 削除開始
        // if (bufferTableList == null) {
        //     bufferTableList = createTable();
        //     bufferTableList.setVisible(false);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
//        return bufferTableList;
        return null;
    }

    /**
     * <p>[概 要] テーブルを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テーブル
     */
    private BaseTable createTable() {

        // IV-V1-2-1 削除開始
        // // テーブルを生成
        // BaseTable tmpTable = new BaseTable();

        // // 行選択不可
        // tmpTable.setSelectionPolicy(JCTableEnum.SELECT_NONE);
        // tmpTable.setBounds(23, 121, 858, 357);

        // tmpTable.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
        // // カラムヘッダーを生成
        // IBaseTableRowGroup columnHeader = createTableHeader();
        // // テーブルにヘッダを追加。
        // tmpTable.setColumnHeader(columnHeader, columnWidth);
        // IV-V1-2-1 削除終了
        
        // IV-V1-2-1 変更行
//        return tmpTable;
        return null;
    }

    /**
     * <p>[概 要] テーブルのヘッダを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 生成されたカラムヘッダ
     */
    private IBaseTableRowGroup createTableHeader() {

        // IV-V1-2-1 削除開始
        // // ヘッダ行(複数行のヘッダをグループ化するためにBaseTableRowGroupを用いる)
        // BaseTableRowGroup columnHeader = new BaseTableRowGroup(TABLE_COLUMN_SIZE);
        // // ボーダーサイド
        // int cellBorderSide;
        // // セルスタイル
        // BaseCellStyle cellStyle;
        // // データ行
        // BaseTableRow tablerow;

        // for (int i = 0; i < TABLE_COLUMN_HEDAER.length; i++) {
        //     // カラム数を指定して、行のインスタンスを作成
        //     tablerow = new BaseTableRow(TABLE_COLUMN_SIZE);
        //     tablerow.setHeight(ROW_HEIGHT);
        //     for (int j = 0; j < TABLE_COLUMN_SIZE; j++) {
        //         // カラム名称をセット
        //         tablerow.setValueAt(TABLE_COLUMN_HEDAER[i][j], j);
        //         // セルスタイルを作成し以下設定する。
        //         cellStyle = new BaseCellStyle();

        //         // カラムのボーダー設定変数を初期化
        //         cellBorderSide = 0;
        //         cellBorderSide = cellBorderSide
        //                                 | JCTableEnum.BORDERSIDE_LEFT
        //                                 | JCTableEnum.BORDERSIDE_RIGHT;

        //         // 左右のボーダー有り。
        //         if (j == 6) {
        //             cellBorderSide = cellBorderSide
        //                     | JCTableEnum.BORDERSIDE_RIGHT;
        //         }
        //         cellBorderSide = cellBorderSide
        //                     | JCTableEnum.BORDERSIDE_LEFT;

        //         if (i == 0) {
        //             // 上下のボーダー有り。
        //             cellBorderSide = cellBorderSide
        //                         | JCTableEnum.BORDERSIDE_TOP
        //                         | JCTableEnum.BORDERSIDE_BOTTOM;
        //         }

        //         // 水平位置を中央に設定
        //         cellStyle.setHorizontalAlignment(BaseLabel.CENTER);
        //         cellStyle.setVerticalAlignment(BaseLabel.CENTER);
        //         // カラムヘッダセルのボーダーサイド設定
        //         cellStyle.setCellBorderSides(cellBorderSide);
        //         // セルの編集不可に設定。
        //         cellStyle.setEditable(false);
        //         // スタイルをセット
        //         tablerow.setCellStyleAt(cellStyle, j);
        //     }
        //     // 作成した行をヘッダーに設定
        //     columnHeader.addTableRow(tablerow);
        // }
        // IV-V1-2-1 削除終了
        // ヘッダーを返します。
        // IV-V1-2-1 変更行
//        return columnHeader;
        return null;
    }

    /**
     * <p>[概 要] テーブルを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void updExbizEquipSrchListTable() {
        // IV-V1-2-1 削除開始
//        // 可視テーブル
//        final BaseTable viewTable;
//        // バッファテーブル
//        final BaseTable bufferTable;
//
//        // 業拡設備検索情報表示テーブルが可視の場合
//        if (tableList.isVisible()) {
//            viewTable = tableList;
//            bufferTable = bufferTableList;
//        } else {
//            viewTable = bufferTableList;
//            bufferTable = tableList;
//        }
//
//        // チェックボックスをクリアします。
//        checkBoxList.clear();
//        currentCheckBox = null;
//
//        if (MHH.isDebug()) {
//            MHH.debug("テーブルの論理行数[" + bufferTable.getNumRows() + "]");
//        }
//
//        // メインデータのリストの数だけループ
//        int mainMaxSize = res.getResultCount();
//        ArrayList tableRows = new ArrayList(mainMaxSize);
//
//        for (int rowGroupCnt = 0; rowGroupCnt < mainMaxSize; rowGroupCnt++) {
//            // バッファテーブルに行グループを作成して追加
//            tableRows.add(createTableData(rowGroupCnt));
//        }
//
//        bufferTable.addTableRowGroups(tableRows);
//        if (MHH.isDebug()) {
//            MHH.debug("テーブルの論理行数[" + bufferTable.getNumRows() + "]");
//        }
//
//        // AWTイベントディスパッチスレッドで非同期的に実行
//        SwingUtilities.invokeLater(new Runnable() {
//            public void run() {
//                viewTable.setVisible(false);
//                bufferTable.setVisible(true);
//            }
//        });
//
//        // 可視テーブルのカラムヘッダー以外の全行を削除
//        viewTable.removeAllData();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] テーブルの明細行を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowGroupCnt 表示情報リスト
     * @return 生成された行グループ
     */
    private BaseTableRowGroup createTableData(int rowGroupCnt) {
        // IV-V1-2-1 削除開始
        // // レスポンスＢＯから検索結果レコードを取得
        // ArrayList detailData = res.getResult();
        // // セルスタイル
        // BaseCellStyle cellStyle;
        // // 明細行グループ
        // BaseTableRowGroup columnData = null;
        // // データ行
        // BaseTableRow tablerow = null;
        // // 取得データ
        // HashMap record = null;
        // // カラム名称
        // String[] columnName = {null,
        //                        ExbizEquipSrchListBO.SITEN_NM_KEY,
        //                        ExbizEquipSrchListBO.EIGYO_NM_KEY,
        //                        ExbizEquipSrchListBO.SNM_KEY,
        //                        ExbizEquipSrchListBO.BILL_NM_KEY,
        //                        ExbizEquipSrchListBO.SECHI_KEY,
        //                        ExbizEquipSrchListBO.HONTAISOTI_NM_KEY};

        // // 明細行グループ
        // columnData = new BaseTableRowGroup(TABLE_COLUMN_SIZE, MAX_TABLE_ROW, INCREMENT_GAP);
        // // カラム数を指定して、行のインスタンスを作成
        // tablerow = new BaseTableRow(TABLE_COLUMN_SIZE);
        // tablerow.setHeight(ROW_HEIGHT * 2);

        // // 結果を取得します。
        // record = (HashMap) detailData.get((rowGroupCnt));

        // // リストに検索結果を1件追加します。
        // for (int j = 0; j < TABLE_COLUMN_SIZE; j++) {
        //     // セルスタイルを作成し以下設定する。
        //     cellStyle = new BaseCellStyle();

        //     // ボーダーサイド設定
        //     cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_ALL);

        //     // セルの編集可不可設定
        //     if (j == 0) {
        //         // チェックボックスだった場合
        //         // チェックボックスを作成。
        //         BaseCheckBox checkBox = new BaseCheckBox();

        //         // チェックボックスを非選択状態に設定します。
        //         checkBox.setSelected(false);

        //         // チェックボックスを透明化に設定
        //         checkBox.setOpaque(false);
        //         // サイズを設定
        //         checkBox.setSize(20, 15);
        //         // チェックボックスにアクションを追加
        //         checkBox.addItemListener(new ItemListener() {
        //             public void itemStateChanged(ItemEvent e) {
        //                 changeCheckCount((BaseCheckBox)e.getSource(), e.getStateChange());
        //             }
        //         });

        //         // チェックボックスをリストに格納
        //         checkBoxList.add(checkBox);
        //         // チェックボックスをアイテムに設置
        //         tablerow.setValueAt(checkBox, j);
        //     } else {
        //         // データをセット
        //         String strData = (String)record.get(columnName[j]);
        //         String[] clmnData = StringSplitter.split(strData, columnByte[j]);
        //         String dispData = "";
        //         if (clmnData.length > 1) {
        //             dispData = clmnData[0] + "\n\r" + clmnData[1];
        //         } else {
        //             dispData = clmnData.length != 0 ? clmnData[0] : "";
        //         }
        //         tablerow.setValueAt(SComFomatter.n2FullDisp(dispData), j);

        //         // チェックボックスの場合はセルの編集を不可にする
        //         cellStyle.setEditable(false);
        //         // 水平位置を左に設定
        //         cellStyle.setVerticalAlignment(BaseLabel.LEFT);
        //     }

        //     // セル内のレイアウト
        //     if (j == 0) {
        //         // 公開状態の場合
        //         // 水平位置を中央に設定
        //         cellStyle.setHorizontalAlignment(BaseLabel.CENTER);
        //     } else {
        //         // 水平位置を左に設定
        //         cellStyle.setVerticalAlignment(BaseLabel.LEFT);
        //     }
        //     // スタイルをセット
        //     tablerow.setCellStyleAt(cellStyle, j);
        // }
        // // テーブルに追加。
        // columnData.addTableRow(tablerow);
        // IV-V1-2-1 削除終了

        // 行グループを返却します。
        // IV-V1-2-1 変更行
//        return columnData;
        return null;
    }

    /**
     * <p>[概 要] チェックボックス選択個数を更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param source 変更されたチェックボックス
     * @param state チェックボックス選択区分
     */
    private void changeCheckCount(BaseCheckBox source, int state) {
        // IV-V1-2-1 削除開始
//        // チェックボックス選択区分の判定
//        if (state == ItemEvent.SELECTED) {
//            // 選択の場合
//            // 選択されていた行を非選択にします。
//            if (currentCheckBox != null) {
//                currentCheckBox.setSelected(false);
//            }
//            currentCheckBox = source;
//            getFixBtn().setEnabled(true);
//
//        } else {
//            // 非選択の場合
//            currentCheckBox = null;
//            getFixBtn().setEnabled(false);
//        }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] リクエストBOに値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return AbstractSupportRequestMsgBO リクエストメッセージ
     */
    private ExbizEquipSrchBO getRequest() {

        // IV-V1-2-1 削除開始
        // // リクエストＢＯを作成
        // ExbizEquipSrchBO req = new ExbizEquipSrchBO();
        // // 東西OPC識別CDを設定します。
        // req.setOpcSbtCd(Integer.parseInt(ClientCommonInfo.getInstance().getConnOpcKbn()));

        // // 画面間パラメータを設定します。
        // req.setKkkId(paramCp.getKkkId());
        // req.setSitenCd(paramCp.getSitenCd());
        // req.setEigyoCd(paramCp.getEigyoCd());
        // req.setScCd(paramCp.getScCd());

        // // 入力されたビル名称を設定します。
        // req.setBillNm(bilNameTextField.getText());
        // // ビルIDに空白を設定します。
        // req.setBillId("");

        // if (MHH.isDebug()) {
        //     MHH.debug("リクエストBO(ExbizEquipSrchBO)：" + req.toString());
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
//        return req;
        return null;
    }
 }

/*
 * $Log: ExbizEquipSrchCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

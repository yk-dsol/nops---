package jp.co.ntt_f.ops.client.support.support.supportbasic.custsearch;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.swing.ButtonGroup;
import javax.swing.SwingUtilities;

import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
// IV-V1-2-1 修正行
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCheckBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseRadioButton;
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
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTitledBorder;
// IV-V1-2-1 修正行
// import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.base.util.FontFactory;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.support.base.AbstractSupportFrame;
import jp.co.ntt_f.ops.client.support.common.GetScrollBarUtil;
import jp.co.ntt_f.ops.client.support.common.IMessageReceiver;
import jp.co.ntt_f.ops.client.support.common.SComEventThread;
import jp.co.ntt_f.ops.client.support.common.SComFomatter;
import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.custsearch.CustSearchListGetReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.custsearch.CustSearchListGetResBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

// IV-V1-2-1 削除行
// import com.klg.jclass.table.JCTableEnum;

/**
 * <p>[概 要] お客様検索画面です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
 * <p>[履 歴] 2026/02/13 IV-V1-2-1 削除。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2026/02/13 久保田 萌実 IV-V1-2-1 削除
 * 
 */
public class CustSearchCL extends AbstractSupportFrame implements IMessageReceiver {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CustSearchCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 機能IDに画面IDを設定します。
     */
    private static final String FUNCTION_ID = "F010800";

    /**
     * 機能名に画面名を設定します。
     */
    private static final String FUNCTION_NAME = "お客様検索";

    /**
     * デバッグログの出力を行うためのMessageHandlingHelperです。
     */
    private static final MessageHandlingHelper MHH
       = MessageHandlerUtil.getMessageHandlingHelper(CustSearchCL.class);

    /**
     * コンテントペインです。
     */
    private BasePanel jContentPane = null;

    /**
     * お客様検索パネルです。
     */
    private BasePanel searchPanel = null;

    /**
     * 顧客区分ラベルです。
     */
    private BaseLabel kokyakuLabel = null;

    /**
     * お客様会社ラベルです。
     */
    private BaseLabel okyakuLabel = null;

    /**
     * 電話番号ラベルです。
     */
    private BaseLabel telLabel = null;

    /**
     * 両方ラジオボタンです。
     */
    private BaseRadioButton bothRadioButton = null;

    /**
     * 法人ラジオボタンです。
     */
    private BaseRadioButton houjinRadioButton = null;

    /**
     * 個人ラジオボタンです。
     */
    private BaseRadioButton kojinRadioButton = null;

    /**
     * ボタングループです。
     */
    private ButtonGroup groupNumber = new ButtonGroup();

    /**
     * お客様会社入力テキストフィールドです。
     */
    private BaseTextField okyakuInputTextField = null;

    /**
     * 電話番号入力テキストフィールドです。
     */
    private BaseTextField telInputTextField = null;

    /**
     * 検索ボタンです。
     */
    private BaseButton searchButton = null;

    /**
     * 確定ボタンです。
     */
    private BaseButton decisionButton = null;

    /**
     * 閉じるボタンです。
     */
    private BaseButton closeButton = null;

    /**
     * テーブルです。
     */
    private BaseTable tableList;

    /**
     * テーブルです。
     */
    private BaseTable bufferTableList;

    /**
     * テーブルカラムヘッダのデータです。
     */
    private static final String[][] TABLE_COLUMN_HEADER = {
            {"選択", "顧客区分", "お客様会社", "お客様部署", "担当者", "電話番号"}};

    /**
     * 検索実行時のレスポンスＢＯです。
     */
    private CustSearchListGetResBO res;

    /**
     * テーブルカラムヘッダの数です。
     */
    private static final int TABLE_COLUMN_SIZE = TABLE_COLUMN_HEADER[0].length;

    /**
     * 表示可能最大行数です。
     */
    private static final int MAX_TABLE_ROW  = 1000;

    /**
     * データ追加時の改行数です。
     */
    private static final int INCREMENT_GAP = 1;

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
     * 入力チェックに失敗した場合に出力するダイアログのメッセージＩＤです。
     */
    private static final String PLACE_WARNING_DIALOG = "CF34001";

    /**
     * 前画面からのパラメータです。
     */
    private CustSearchinfoCP cp;

    /**
     * 画面間パラメータを渡すためのインターフェースです。
     */
    private ICustSearchCallBack callBack;

    /**
     * お客様検索画面受取情報です。
     */
    private Object receParameters;

//////////////////////////////////////////

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CustSearchCL() {
        //******* コンストラクタ設定 *******//
        super(true, false, 731);
        initialize();
        //*********************************************//
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param callBack   画面間パラメータ
     * @param parameters 画面間パラメータ
     */
    public CustSearchCL(ICustSearchCallBack callBack, CustSearchinfoCP parameters) {
        super(true);
        receiveParentParameter(callBack, parameters);
        initialize();
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {
        // IV-V1-2-1 削除開始
//        //******* 初期設定 *******//
//        // 機能IDを設定
//        this.setFunctionId(FUNCTION_ID);
//
//        // タイトル
//        this.setTitle("お客様検索");
//
//        // 位置とサイズを設定(VisualEditorでは動的な処理を認識しない為、下記を規約とする)
//        // 実行時及び商用環境にはコメントアウト(VisualEditor編集用)
//        //this.setBounds(0, 0, 800, 483);
//        // 実行時及び商用環境ではコメント解除(実行時及び商用環境用)
//        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 800, 483));
//        //***********************************//
//
//        this.setContentPane(getJContentPane());
//
//        //**** フォーカス設定 ****//
//        // フォーカストラヴァーサルポリシーを生成
//        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
//
//        // 「顧客区分 RB」をフォーカスオーダーの最初に設定
//        order.addOrderComponent(bothRadioButton);
//        order.addOrderComponent(houjinRadioButton);
//        order.addOrderComponent(kojinRadioButton);
//        // 「お客様会社 TB」をフォーカスオーダー次に設定
//        order.addOrderComponent(okyakuInputTextField);
//        // 「電話番号 TB」をフォーカスオーダー次に設定
//        order.addOrderComponent(telInputTextField);
//        // 「検索ボタン」をフォーカスオーダー次に設定
//        order.addOrderComponent(searchButton);
//        // 「確定ボタン」をフォーカスオーダー次に設定
//        order.addOrderComponent(decisionButton);
//        // 「閉じるボタン」をフォーカスオーダー次に設定
//        order.addOrderComponent(closeButton);
//        // フォーカストラヴァーサルポリシーをフレームに設定
//        this.setFocusTraversalPolicy(order);
//        //***********************************//
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] コンテントペインを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return コンテントペイン
     */
    private BasePanel getJContentPane() {

        // IV-V1-2-1 削除開始
        // if (jContentPane == null) {
        //     jContentPane = new BasePanel();
        //     jContentPane.setLayout(null);
        //     jContentPane.add(getSearchPanel(), null);
        //     jContentPane.add(getSearchButton(), null);
        //     jContentPane.add(getDecisionButton(), null);
        //     jContentPane.add(getCloseButton(), null);
        //     jContentPane.add(getTableList(), null);
        //     jContentPane.add(getBufferTableList(), null);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
//        return jContentPane;
        return null;
    }

    /**
     * <p>[概 要] 検索条件パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 検索条件
     */
    private BasePanel getSearchPanel() {

        // IV-V1-2-1 削除開始
        // if (searchPanel == null) {
        //     searchPanel = new BasePanel();
        //     searchPanel.setLayout(null);
        //     searchPanel.setBorder(new BaseTitledBorder("検索条件"));
        //     searchPanel.setLocation(12, 12);
        //     searchPanel.setSize(506, 108);
        //     // ラベル
        //     searchPanel.add(getKokyakuLabel(), null);
        //     searchPanel.add(getOkyakuLabel(), null);
        //     searchPanel.add(getTelLabel(), null);
        //     // ラジオボタン
        //     searchPanel.add(getBothRadioButton(), null);
        //     searchPanel.add(getHoujinRadioButton(), null);
        //     searchPanel.add(getKojinRadioButton(), null);
        //     // テキストフィールド
        //     searchPanel.add(getOkyakuInputTextField(), null);
        //     searchPanel.add(getTelInputTextField(), null);
        //     // ラジオボタンをグループ化
        //     ButtonGroup btnTypeGrp = new ButtonGroup();
        //     btnTypeGrp.add(bothRadioButton);
        //     btnTypeGrp.add(houjinRadioButton);
        //     btnTypeGrp.add(kojinRadioButton);

        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
//        return searchPanel;
        return null;
    }

    /**
     * <p>[概 要] ラジオボタン両方を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 両方 ラジオボタン
     */
    private BaseRadioButton getBothRadioButton()  {
        // IV-V1-2-1 削除開始
    //     if (bothRadioButton == null) {
    //       bothRadioButton = new BaseRadioButton();
    //       bothRadioButton.setSelected(true);
    //       bothRadioButton.setText("両方");
    //       bothRadioButton.setBounds(120, 20, 60, 25);
    //       groupNumber.add(bothRadioButton);
    //   }
        // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更行
//      return bothRadioButton;
      return null;
    }

    /**
     * <p>[概 要] ラジオボタン法人を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 法人 ラジオボタン
     */
    private BaseRadioButton getHoujinRadioButton()  {
        // IV-V1-2-1 削除開始
        // if (houjinRadioButton == null) {
        // houjinRadioButton = new BaseRadioButton();
        //     houjinRadioButton.setText("法人");
        //     houjinRadioButton.setBounds(200, 20, 60, 25);
        //     groupNumber.add(houjinRadioButton);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
//        return houjinRadioButton;
        return null;
    }

    /**
     * <p>[概 要] ラジオボタン個人を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 個人 ラジオボタン
     */
    private BaseRadioButton getKojinRadioButton()  {
        // IV-V1-2-1 削除開始
        // if (kojinRadioButton == null) {
        //     kojinRadioButton = new BaseRadioButton();
        //     kojinRadioButton.setText("個人");
        //     kojinRadioButton.setBounds(280, 20, 60, 25);
        //     groupNumber.add(kojinRadioButton);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
//        return kojinRadioButton;
        return null;
    }

    /**
     * <p>[概 要] ラベル顧客区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 顧客区分 ラベル
     */
    private BaseLabel getKokyakuLabel() {
        // IV-V1-2-1 削除開始
        // if (kokyakuLabel == null) {
        //     kokyakuLabel = new BaseLabel();
        //     kokyakuLabel.setBounds(12, 20, 80, 25);
        //     kokyakuLabel.setText("顧客区分：");
        //     kokyakuLabel.setFont(FontFactory.getDefaultBoldFont());
        //     kokyakuLabel.setOpaque(false);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
//        return kokyakuLabel;
        return null;
    }

    /**
     * <p>[概 要] ラベルお客様会社を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return お客様会社 ラベル
     */
    private BaseLabel getOkyakuLabel() {
        // IV-V1-2-1 削除開始
        // if (okyakuLabel == null) {
        //     okyakuLabel = new BaseLabel();
        //     okyakuLabel.setBounds(12, 46, 80, 25);
        //     okyakuLabel.setText("お客様会社：");
        //     okyakuLabel.setOpaque(false);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
//        return okyakuLabel;
        return null;
    }

    /**
     * <p>[概 要] ラベル電話番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電話番号 ラベル
     */
    private BaseLabel getTelLabel() {
        // IV-V1-2-1 削除開始
        // if (telLabel == null) {
        //     telLabel = new BaseLabel();
        //     telLabel.setBounds(12, 72, 80, 25);
        //     telLabel.setText("電話番号：");
        //     telLabel.setOpaque(false);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
//        return telLabel;
        return null;
    }

    /**
     * <p>[概 要] お客様会社テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return お客様会社テキストフィールド
     */
    private BaseTextField getOkyakuInputTextField() {
        // IV-V1-2-1 削除開始
        // if (okyakuInputTextField == null) {
        //     okyakuInputTextField = new BaseTextField();
        //     // 位置
        //     okyakuInputTextField.setBounds(103, 46, 384, 25);
        //     // 文字数制限
        //     okyakuInputTextField.setLimitLen(60, false);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
//        return okyakuInputTextField;
        return null;
    }

    /**
     * <p>[概 要] 電話番号テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電話番号テキストフィールド
     */
    private BaseTextField getTelInputTextField() {
        // IV-V1-2-1 削除開始
        // if (telInputTextField == null) {
        //     telInputTextField = new BaseTextField();
        //     // 文字数制限
        //     telInputTextField.setBounds(103, 72, 114, 25);
        //     telInputTextField.setLimitLen(17, false);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
//        return telInputTextField;
        return null;
    }

    /**
     * <p>[概 要] 検索ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 検索ボタン
     */
    private BaseButton getSearchButton() {

        // IV-V1-2-1 削除開始
        // if (searchButton == null) {
        //     searchButton = new BaseButton("検 索");
        //     searchButton.setLocation(524, 80);
        //     searchButton.addActionListener(new ActionListener() {
        //         public void actionPerformed(ActionEvent event) {
        //             search();
        //         }
        //     });

        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
//        return searchButton;
        return null;
    }

    /**
     * <p>[概 要] 検索を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void search() {

        // IV-V1-2-1 削除開始
//        // 電話番号入力チェック
//        if (chkTelNumberValidation(getTelInputTextField().getText())) {
//            // 入力チェックが正常の場合
//
//            // スレッドの起動
//            // リクエストBOを取得
//            AbstractSupportRequestMsgBO req = getRequest();
//
//            // お客様検索処理を非同期で行うスレッド
//            SComEventThread thrd = new SComEventThread(this, req);
//            thrd.setPriority(4);
//            thrd.start();
//
//        } else {
//            // 入力チェックの結果エラーの場合
//
//            // エラーダイアログを表示
//            SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
//            BaseDialog dialog = BaseDialog.createDialog(
//                    this,
//                    this.getTitle(),
//                    sdf.format(new Date()),
//                    DialogConstants.BUTTON_KIND_OK,
//                    DialogConstants.MESSAGE_KIND_WARNING,
//                    "CZ00012",
//                    new String[]{getTelInputTextField().getText()});
//
//            // ダイアログを表示します。
//            dialog.showDialog();
//        }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 電話番号チェックします。</p>
     * <p>[詳 細] 半角数字、全角数字のチェックが可能です。</p>
     * <p>[備 考] 文字列が数値ならばtrueを返します。</p>
     * @param str チェック対象文字列
     * @return チェック結果
     */
    private boolean chkTelNumberValidation(String str) {
        // IV-V1-2-1 削除開始
//        // 前後の空白を削除したものをチェック対象とする
//        String trimStr = StringUtil.ltrim(StringUtil.rtrim(str));
//
//        if (trimStr == null || trimStr.equals("")) {
//            // 入力した文字列が空だった場合はチェックなし
//            return true;
//        }
//
//        if (!chkSpacePosition(trimStr)) {
//            // 番号の途中にスペースが入っていた場合はエラー
//            return false;
//        }
//
//        if (!chkHyphenPosition(trimStr)) {
//            // 文字列の先頭と末尾にハイフンがある場合エラー
//            return false;
//        }
//
//        if (!(trimStr.indexOf("--") == -1)) {
//            // 連続したハイフンがある場合エラー
//            return false;
//        }
//
//        if (!chkInvalidString(trimStr)) {
//            // 電話番号として妥当でない文字列がはいている場合はエラー
//            return false;
//        }
//        
//        // 全てのチェックで正常だった場合はtrue
        // IV-V1-2-1 削除終了
        return true;
    }

    /**
     * <p>[概 要] 文字列にスペースが含まれているかどうかをチェックします。</p>
     * <p>[詳 細] 文字列にスペースが含まれている場合はfalseを返します。
     * 文字列の前後のスペースは判定対象としません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value チェック対象文字列
     * @return チェック結果
     */
    private boolean chkSpacePosition(String value) {
        // IV-V1-2-1 変更開始
//        // 前後の空白を削除
//        String trimStr = StringUtil.ltrim(StringUtil.rtrim(value));
//
//        // 全角の空白を除きます。
//        String tmp = trimStr.replaceAll("　", "");
//        // 半角の空白を除きます。
//        tmp = tmp.replaceAll(" ", "");
//
//        return tmp.equals(trimStr);
         return false;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 電話番号として妥当でない文字列が存在しているかをチェックします。</p>
     * <p>[詳 細] value内の文字が半角ハイフンを数値のみの場合trueと返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value チェック対象文字列
     * @return ハイフン削除文字列
     */
    private boolean chkInvalidString (String value) {
        // IV-V1-2-1 変更開始
//        // 文字列に入っている半角ハイフンを取り除きます。
//        value = value.replaceAll("-", "");
//
//        // 半角ハイフンを取り除いた結果が数値のみであるかをチェックします。
//        Pattern pattern = Pattern.compile("^[0-9]+$");
//        Matcher matcher = pattern.matcher(value);
//        return matcher.matches();
        // IV-V1-2-1 変更終了
        return false;
    }

    /**
     * <p>[概 要] 文字列先頭後尾にハイフンがないかチェックします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 文字先頭後尾にハイフンがなければtrueを返します。</p>
     * @param str チェック対象文字列
     * @return チェック結果
     */
    private boolean chkHyphenPosition(String str) {
        // IV-V1-2-1 削除開始
//        // 先頭の文字をチェックします。
//        if (str.startsWith("-") || str.startsWith("‐")
//                || str.startsWith("－")) {
//            return false;
//        }
//        // 後尾の文字をチェックします。
//        if (str.endsWith("-") || str.endsWith("‐")
//                || str.endsWith("－")) {
//            return false;
//        }
        // IV-V1-2-1 削除終了
        return true;
    }

    /**
     * <p>[概 要] 確定ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 確定ボタン
     */
    private BaseButton getDecisionButton() {
        // IV-V1-2-1 削除開始
        // if (decisionButton == null) {
        //     decisionButton = new BaseButton("確 定");
        //     decisionButton.setLocation(12, 416);
        //     decisionButton.setEnabled(false);
        //     decisionButton.addActionListener(new ActionListener() {
        //         public void actionPerformed(ActionEvent e) {
        //             // 親画面に戻す実行処理
        //             submitActionPerformed();
        //         }
        //     });
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
//        return decisionButton;
        return null;
    }

    /**
     * <p>[概 要] 閉じるボタンを返します。</p>
     * <p>[詳 細] 閉じるボタン専用のアクションリスナーを登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 閉じるボタン
     */
    private BaseButton getCloseButton() {
        // IV-V1-2-1 削除開始
        // if (closeButton == null) {
        //     closeButton = new BaseButton("閉じる");
        //     closeButton.setLocation(673, 416);
        //     closeButton.addActionListener(new CloseButtonActionAdapter(this));
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
//        return closeButton;
        return null;
    }

    /**
     * <p>[概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>[詳 細] 何もしません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {
    }

    /**
     * <p>[概 要] 画面終了時に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {
        // IV-V1-2-1 削除開始
//        ((AbstractFrame)callBack).setEnabled(true);
//        // フレームを破棄
//        dispose();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 確定ボタン押下する時の処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void submitActionPerformed() {
        // IV-V1-2-1 削除開始
//        List delivArray = new ArrayList();
//
//        // 選択されている行を選択します。
//        for (int i = 0; i < checkBoxList.size(); i++) {
//            if (((BaseCheckBox)checkBoxList.get(i)).isSelected()) {
//                Map wkMap = (Map) res.getResult().get(i);
//                CustSearchinfoCP searchInfoCp = new CustSearchinfoCP();
//                searchInfoCp.setKokyakuId(SComFomatter.convertToNull((String)wkMap.get(CustSearchListGetResBO.KOKYAKU_ID_KEY)));
//                searchInfoCp.setBusyoNm(SComFomatter.convertToNull((String)wkMap.get(CustSearchListGetResBO.BUSYO_NM_KEY)));
//                searchInfoCp.setCostomerNm(SComFomatter.convertToNull((String)wkMap.get(CustSearchListGetResBO.KOKYAKU_NM_KEY)));
//                searchInfoCp.setTantoNm(SComFomatter.convertToNull((String)wkMap.get(CustSearchListGetResBO.TANTO_NM_KEY)));
//                searchInfoCp.setTelNo(SComFomatter.convertToNull((String)wkMap.get(CustSearchListGetResBO.TELNO_KEY)));
//
//                delivArray.add(searchInfoCp);
//            }
//        }
//
//        // 選択された行を戻します。
//        callBack.custSearchCallBack(delivArray);
//        // 画面を閉じます。
//        closeActionPerformed();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] テーブルのインスタンスを返します。</p>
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
     * <p>[概 要] テーブル（バッファ）のインスタンスを返します。</p>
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
        // テーブルを生成
        // BaseTable tmpTable = new BaseTable();

        // // 行選択不可
        // tmpTable.setSelectionPolicy(JCTableEnum.SELECT_NONE);
        // tmpTable.setLocation(12, 130);
        // tmpTable.setSize(776, 269);
        // // 固定行を設定
        // tmpTable.setFrozenColumns(3);

        // tmpTable.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
        // // カラムヘッダーを生成
        // IBaseTableRowGroup columnHeader = createTableHeader();
        // // カラムの幅を作成。
        // int[] columnWidth = {36, 56, 372, 252, 252, 114};
        // // テーブルにヘッダを追加。
        // tmpTable.setColumnHeader(columnHeader, columnWidth);
        // IV-V1-2-1 削除終了

        // IV-V1-2-1 変更行
//        return tmpTable;
        return null;
    }

    /**
     * <p>[概 要] テーブルのヘッダを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 生成されたカラムヘッダ
     */
    private IBaseTableRowGroup createTableHeader() {

        // IV-V1-2-1 削除開始
        // // ヘッダ行(複数行のヘッダをグループ化するためにBaseTableRowGroupを用いる)
        // BaseTableRowGroup columnHeader = new BaseTableRowGroup(TABLE_COLUMN_SIZE);

        // // ボーダーサイド。
        // int cellBorderSide;

        // // セルスタイル
        // BaseCellStyle cellStyle;

        // // データ行
        // BaseTableRow tablerow;

        // for (int i = 0; i < TABLE_COLUMN_HEADER.length; i++) {

        //     // カラム数を指定して、行のインスタンスを作成
        //     tablerow = new BaseTableRow(TABLE_COLUMN_SIZE);
        //     tablerow.setHeight(ROW_HEIGHT);
        //     for (int j = 0; j < TABLE_COLUMN_SIZE; j++) {

        //         // カラム名称をセット
        //         tablerow.setValueAt(TABLE_COLUMN_HEADER[i][j], j);

        //         // セルスタイルを作成し以下設定する。
        //         cellStyle = new BaseCellStyle();

        //         // カラムのボーダー設定変数を初期化
        //         cellBorderSide = 0;
        //         cellBorderSide = cellBorderSide
        //                                 | JCTableEnum.BORDERSIDE_LEFT
        //                                 | JCTableEnum.BORDERSIDE_RIGHT;

        //         // 上下のボーダー有り
        //         if (j == 5) {
        //             cellBorderSide = cellBorderSide
        //                         | JCTableEnum.BORDERSIDE_RIGHT;
        //         }
        //         cellBorderSide = cellBorderSide
        //                     | JCTableEnum.BORDERSIDE_LEFT;

        //         // 上下のボーダー有り。
        //         if (i == 0) {
        //             cellBorderSide = cellBorderSide
        //                         | JCTableEnum.BORDERSIDE_TOP
        //                         | JCTableEnum.BORDERSIDE_BOTTOM;
        //         }

        //         // 水平位置を中央に設定
        //         cellStyle.setHorizontalAlignment(BaseLabel.CENTER);

        //         // 垂直位置を中央に設定
        //         cellStyle.setVerticalAlignment(BaseLabel.TOP);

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
    public void updCustSearchListTable() {
         // IV-V1-2-1 削除開始
//        // 可視テーブル
//        final BaseTable viewTable;
//        // バッファテーブル
//        final BaseTable bufferTable;
//
//        // お客様検索情報表示テーブルが可視の場合
//        if (tableList.isVisible()) {
//
//            // 可視テーブルより水平スクロールバー位置の取得
//            bufferTableList = GetScrollBarUtil.getScrollBarAsEqualsPosition(
//                                tableList, bufferTableList);
//
//            viewTable = tableList;
//            bufferTable = bufferTableList;
//        } else {
//
//            // 可視テーブルより水平スクロールバー位置の取得
//            tableList = GetScrollBarUtil.getScrollBarAsEqualsPosition(
//                                bufferTableList, tableList);
//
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
        // IV-V1-2-1 削除開始
    }

    /**
     * <p>[概 要] テーブルの明細行を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowGroupCnt 表示情報リスト
     * @return 生成された行グループ
     */
    private BaseTableRowGroup createTableData(int rowGroupCnt) {

        // IV-V1-2-1 削除開始
        // // レスポンスＢＯから検索結果レコードを取得
        // ArrayList detailData = res.getResult();

        // // ボーダーサイド。
        // int cellBorderSide = 0;

        // // セルスタイル
        // BaseCellStyle cellStyle = null;

        // // 明細行グループ
        // BaseTableRowGroup rowGroup = null;

        // // データ行
        // BaseTableRow tablerow = null;

        // // 取得データ
        // HashMap record = null;

        // // カラム名称
        // String[] columnName = {null,
        //                         CustSearchListGetResBO.KOKAKU_KBN_KEY,
        //                         CustSearchListGetResBO.KOKYAKU_NM_KEY,
        //                         CustSearchListGetResBO.BUSYO_NM_KEY,
        //                         CustSearchListGetResBO.TANTO_NM_KEY,
        //                         CustSearchListGetResBO.TELNO_KEY};

        // // 明細行グループ
        // rowGroup = new BaseTableRowGroup(TABLE_COLUMN_SIZE, MAX_TABLE_ROW, INCREMENT_GAP);

        // // カラム数を指定して、行のインスタンスを作成
        // tablerow = new BaseTableRow(TABLE_COLUMN_SIZE);
        // for (int j = 0; j < TABLE_COLUMN_SIZE; j++) {

        //     // 高さを決定
        //     tablerow.setHeight(ROW_HEIGHT);

        //     // １レコード分のデータを取得
        //     record = (HashMap)detailData.get(rowGroupCnt);

        //     // １カラム分のデータを取得
        //     String column = (String)record.get(columnName[j]);

        //     // データがない場合ハイフン
        //     if (j != 0) {
        //         if (columnName[j].equals(CustSearchListGetResBO.TELNO_KEY)) {
        //             record.put(columnName[j], SComFomatter.n2HalfDisp(column));
        //         } else {
        //             record.put(columnName[j], SComFomatter.n2FullDisp(column));
        //         }
        //     }

        //     // データをセット
        //     if (j == 0) {
        //         // １列目だった場合チェックボックスを配置
        //         // チェックボックスを作成。
        //         BaseCheckBox checkBox = new BaseCheckBox();
        //         // チェックボックスを非選択状態に設定
        //         checkBox.setSelected(false);
        //         // チェックボックスを透明化に設定
        //         checkBox.setOpaque(false);
        //         // チェックボックスにアクションを追加
        //         checkBox.addItemListener(new ItemListener() {
        //             public void itemStateChanged(ItemEvent e) {
        //                 changeCheckCount((BaseCheckBox)e.getSource(), e.getStateChange());
        //             }
        //         });
        //         // サイズを設定
        //         checkBox.setSize(20, 15);
        //         // チェックボックスをリストに格納
        //         checkBoxList.add(checkBox);
        //         // チェックボックスをアイテムに設置
        //         tablerow.setValueAt(checkBox, j);

        //     } else {
        //         // データをセルにセット
        //         tablerow.setValueAt(record.get(columnName[j]), j);
        //     }

        //     // セルスタイルを作成し以下設定する。
        //     cellStyle = new BaseCellStyle();

        //     // カラムのボーダー設定変数
        //     cellBorderSide = 0;

        //     // 上下左右のボーダー有り。
        //     cellBorderSide = cellBorderSide
        //                     | JCTableEnum.BORDERSIDE_LEFT
        //                     | JCTableEnum.BORDERSIDE_RIGHT
        //                     | JCTableEnum.BORDERSIDE_TOP
        //                     | JCTableEnum.BORDERSIDE_BOTTOM;

        //     // ボーダーサイド設定
        //     cellStyle.setCellBorderSides(cellBorderSide);

        //     // セルの編集可不可設定
        //     if (j == 0) {
        //         // チェックボックスの場合はセルの編集を可能にする
        //         cellStyle.setEditable(true);

        //     } else {
        //         // チェックボックス以外の場合はセルの編集を不可にする
        //         cellStyle.setEditable(false);
        //     }

        //     // セル内のレイアウト
        //     if (j == 0 || j == 1) {
        //         // 選択の場合
        //         // 水平位置を中央に設定
        //         cellStyle.setHorizontalAlignment(BaseLabel.CENTER);
        //     } else {
        //         // 水平位置を左に設定
        //         cellStyle.setHorizontalAlignment(BaseLabel.LEFT);
        //     }
        //     // 垂直位置を中央に設定
        //     cellStyle.setVerticalAlignment(BaseLabel.CENTER);

        //     // スタイルをセット
        //     tablerow.setCellStyleAt(cellStyle, j);
        // }
        // rowGroup.addTableRow(tablerow);

        // 行グループを返却します。
        // IV-V1-2-1 変更行
//        return rowGroup;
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
//            getDecisionButton().setEnabled(true);
//
//        } else {
//            // 非選択の場合
//            currentCheckBox = null;
//            getDecisionButton().setEnabled(false);
//        }
        // IV-V1-2-1 削除開始
    }

    /**
     * <p>[概 要] リクエストBOに値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return リクエストメッセージ
     */
    private AbstractSupportRequestMsgBO getRequest() {

        AbstractSupportRequestMsgBO request = null;
         // IV-V1-2-1 削除開始
//        // リクエストＢＯを作成
//        CustSearchListGetReqBO req = new CustSearchListGetReqBO();
//        int typeId = 0; //選択した<BL>
//
//        if (getBothRadioButton().isSelected()) {
//            typeId = 1;
//        } else if (getHoujinRadioButton().isSelected()) {
//            typeId = 2;
//        } else if (getKojinRadioButton().isSelected()) {
//            typeId = 3;
//        }
//        req.setKokyakuKbn(typeId);
//        req.setCustomerNm(getOkyakuInputTextField().getText());
//        req.setTelno(StringUtil.ltrim(StringUtil.rtrim(getTelInputTextField().getText())));
//
//        request = req;
//
//        // 東西ＯＰＣ識別ＣＤをセット
//        request.setOpcSbtCd(Integer.parseInt(ClientCommonInfo.getInstance().getConnOpcKbn()));
//        // 送信元機能名をセット
//        request.setSenderFunctionName(FUNCTION_NAME);
         // IV-V1-2-1 削除終了
        return request;
    }

    /**
     * <p>[概 要] サーバからのレスポンスメッセージを受信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message レスポンスメッセージ
     */
    public void receiveMessage(ICsMessage message) {
         // IV-V1-2-1 削除開始
//        // 検索の場合
//        if (message instanceof CustSearchListGetResBO) {
//            // テーブルのデータを生成
//            this.res = (CustSearchListGetResBO)message;
//            updCustSearchListTable();
//        }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 画面間パラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCallBack 親画面
     * @param parameter 画面間パラメータ
     */
    public void receiveParentParameter(ICustSearchCallBack newCallBack,
            CustSearchinfoCP parameter) {
         // IV-V1-2-1 削除開始
//        this.callBack = newCallBack;
//        this.receParameters = parameter;
//        ((AbstractFrame)callBack).setEnabled(false);
        // IV-V1-2-1 削除終了
    }
}

/*
 * $Log: CustSearchCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

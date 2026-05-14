package jp.co.ntt_f.ops.client.support.support.supportbasic.coresssharesrch;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
// CWK2-0297 SI4 削除開始
//import java.util.HashMap;
// CWK2-0297 SI4 削除終了
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.swing.ButtonGroup;
import javax.swing.SwingUtilities;

import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
//CWK2-0030FC2 追加開始
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
//CWK2-0030FC2 追加終了
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
//CWK2-0030FC2 削除開始
////CWK2-0089 SI3 リソース改善 対応により追加
//import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
//CWK2-0030FC2 削除終了
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
// IV-V1-2-1 修正行
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCheckBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBoxItem;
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
// IV-V1-2-1 修正行
// import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.base.util.FontFactory;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.support.base.AbstractSupportFrame;
import jp.co.ntt_f.ops.client.support.common.IMessageReceiver;
import jp.co.ntt_f.ops.client.support.common.IParameterReceiver;
import jp.co.ntt_f.ops.client.support.common.SComEventThread;
import jp.co.ntt_f.ops.client.support.common.SComFomatter;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.BilDataCP;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.BilSrchCL;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.BilSrchCP;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.IBilSrchCallBack;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
//CWK2-0004MA 削除
//import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.SophiaRenrakuKbnCdConstants;
import jp.co.ntt_f.ops.message.cs.general.bilsrch.bilsrch.BilDataReqBO;
import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;
// CWK2-0297 SI4 追加開始
import jp.co.ntt_f.ops.message.cs.support.supportbasic.coresssharesrch.CoressShareSrchKeyGetReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.coresssharesrch.CoressShareSrchKeyGetResBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.coresssharesrch.CoressShareSrchReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.coresssharesrch.CoressShareSrchResBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.coresssharesrch.CoressShareSrchResDataBO;
// CWK2-0297 SI4 追加終了
// CWK2-0297 SI4 削除開始
//import jp.co.ntt_f.ops.message.cs.support.supportbasic.coresssharesrch.SupaheadSearchInitBO;
//import jp.co.ntt_f.ops.message.cs.support.supportbasic.coresssharesrch.SupaheadSearchListGetReqBO;
//import jp.co.ntt_f.ops.message.cs.support.supportbasic.coresssharesrch.SupaheadSearchListGetResBO;
// CWK2-0297 SI4 削除終了
import jp.co.nttcom.parts.io.MessageHandlingHelper;

// IV-V1-2-1 削除行
// import com.klg.jclass.table.JCTableEnum;

/**
 * <p>[概 要] 対応先検索画面です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
 * <p>[履 歴] 2006/02/16 CWK2-0089 SI3 リソース改善対応。
 *            2006/06/01 CWK2-0146 FC  対応。
 *            2006/06/01 CWK2-0297 SI4 対応。
 *            2006/07/25 CWK2-0004 MA  対応。
 *            2006/08/01 CWK2-0052 MA  対応。
 *            2006/08/21 CWK2-0030FC2 対応。
 *            2006/12/21 v2_2-49 変更。
 *            2012/08/27 CWII-1533 SIバグ修正。
 *            2026/02/13 IV-V1-2-1 削除。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 張 健 初版
 * @author 2006/02/16 千葉 哲也 CWK2-0089 SI3 リソース改善対応
 * @author 2006/06/01 森 美也子 CWK2-0146 FC  対応
 * @author 2006/06/01 森 美也子 CWK2-0297 SI4 対応
 * @author 2006/07/25 内海 淳   CWK2-0004 MA  対応
 * @author 2006/08/01 山口 優   CWK2-0052 MA  対応
 * @author 2006/08/21 内海 淳 CWK2-0030FC2 対応
 * @author 2006/12/21 松島 寿 v2_2-49 変更
 * @author 2012/08/27 林 範そく CWII-1533 SIバグ修正
 * @author 2026/02/13 久保田 萌実 IV-V1-2-1 削除
 * 
 */
public class CoressShareSrchCL
    extends AbstractSupportFrame
    implements  IMessageReceiver, IParameterReceiver, IBilSrchCallBack {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CoressShareSrchCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 検索結果がゼロ件だった場合のメッセージIDです。
     */
    private static final String SEARCH_RESULT_ZERO = "CZ00013";

    /**
     * 機能名に画面名を設定します。
     */
    private static final String FUNCTION_NAME = "対応先検索";

    /**
     * メッセージIDです。
     */
    private static final String MESSAGE_ID = "BF0900";

    /**
     * 機能IDに画面IDを設定します。
     */
    private static final String FUNCTION_ID = "F0110";

    /**
     * 連絡先区分CD：お客様（業拡）です。
     */
    // CWK2-0297 SI4 修正開始
//    private static final String RENRAKU_KBN_CD_GYOKAKU = "0";
    private static final int RENRAKU_KBN_CD_GYOKAKU = 0;
    // CWK2-0297 SI4 修正終了

    /**
     * 連絡先区分名称：お客様（業拡）です。
     */
    private static final String RENRAKU_KBN_NM_GYOKAKU = "お客様（業拡）";

    /**
     * 検索タイプ コンボボックスの場合です。
     */
    private static final int COMBO_SEARCH = 1;

    /**
     * 検索タイプ 連絡先名称指定の場合です。
     */
    private static final int DIRECT_SEARCH = 2;

    /**
     * 電話FAXテキストフィールドチェック結果です。
     */
    private boolean telErrorFlg = false;

    /**
     * 初期表示フラグです。
     */
    private boolean blInitFlg = true;

    /**
     * 連絡先区分格納変数です。
     */
    private int tmpRenrakuKbn = NullValueConstants.INT_NULL;

    /**
     * コンテントペインです。
     */
    private BasePanel mainPane = null;

    /**
     * 確定ボタンです。
     */
    private BaseButton decisionButton = null;

    /**
     * 閉じるボタンです。
     */
    private BaseButton closeButton = null;

    /**
     * 所有者です。
     */
    private ICoressShareSrchCallBack callBack;

    // CWK2-0052 MA 追加開始
    /**
     * ビル検索画面です。
     */
    private BilSrchCL bilSrchCL;
    // CWK2-0052 MA 追加終了

    /**
     * テーブルカラムヘッダのデータです。
     */
    private static final String[] TABLE_COLUMN_HEADER =
            {"選択", "連絡先", "連絡番号"};

    /**
     * ビルの場合、テーブルカラムヘッダです。
     */
    private static final String[] TABLE_COLUMN_HEADER_BILL =
            {"選択", "ビル", "電話番号"};

    /**
     * テーブルカラムヘッダの数です。
     */
    private static final int TABLE_COLUMN_SIZE = TABLE_COLUMN_HEADER.length;

    /**
     * 表示可能最大行数です。
     */
    private static final int MAX_TABLE_ROW  = 1000;

    /**
     * スクロールさせずに表示できる最大の行数です。
     */
    private static final int MAX_DISP_ROW  = 25;

    /**
     * データ追加時の改行数です。
     */
    private static final int INCREMENT_GAP = 1;

    /**
     * チェックボックス選択個数です。
     */
    private int checkCount = 0;

    /**
     * チェックボックス格納リストです。
     */
    private ArrayList checkBoxList = new ArrayList();

    /**
     * 選択チェックボックスです。
     */
    private BaseCheckBox selectedCheckBox = null;

    /**
     * １行の高さです。
     */
    private static final int ROW_HEIGHT = 55;

    /**
     * ヘッダ部１行の高さです。
     */
    private static final int HEADER_ROW_HEIGHT = 21;

    // CWK2-0146 FC 削除開始
//    /**
//     * 入力チェックに失敗した場合に出力するダイアログのメッセージＩＤです。
//     */
//    private static final String PLACE_WARNING_DIALOG = "CF34001";
    // CWK2-0146 FC 削除終了

    /**
     * 前画面からのパラメータです。
     */
    private CoressShareSrchCP cp;

    /**
     * エリア画面ラベルです。
     */
    private BaseLabel areaLabel = null;

    /**
     * 県域画面ラベルです。
     */
    private BaseLabel eigyoLabel = null;

    /**
     * サービスセンタ画面ラベルです。
     */
    private BaseLabel scLabel = null;

    /**
     * ビル画面ラベルです。
     */
    private BaseLabel billLabel = null;

    /**
     * フロア画面ラベルです。
     */
    private BaseLabel floorLabel = null;

    /**
     * 設備・号器画面ラベルです。
     */
    private BaseLabel equipLabel = null;

    /**
     * エリアコンボボックスです。
     */
    private BaseComboBox areaComboBox = null;

    /**
     * 県域コンボボックスです。
     */
    private BaseComboBox eigyoComboBox = null;

    /**
     * サービスセンタコンボボックスです。
     */
    private BaseComboBox scComboBox = null;

    /**
     * ビルコンボボックスです。
     */
    private BaseComboBox billComboBox = null;

    /**
     * フロアコンボボックスです。
     */
    private BaseComboBox floorComboBox = null;

    /**
     * 設備・号器コンボボックスです。
     */
    private BaseComboBox equipComboBox = null;

    /**
     * ビル検索ボタンです。
     */
    private BaseButton searchbuildButton = null;

    /**
     * クリアボタンです。
     */
    private BaseButton clearButton = null;

    /**
     * 検索パネルです。
     */
    private BasePanel searchPanel = null;

    /**
     * 検索入力パネルです。
     */
    private BasePanel inputPanel = null;

    /**
     * 検索入力パネル２です。
     */
    private BasePanel inputPanel2 = null;

    /**
     * 連絡先名称ラベルです。
     */
    private BaseLabel renrakusakinameLabel = null;

    /**
     * 電話番号ラベルです。
     */
    private BaseLabel telnumLabel = null;

    /**
     * 連絡先名称テキストフィールドです。
     */
    private BaseTextField renrakusakinameTextField = null;

    /**
     * 電話番号テキストフィールドです。
     */
    private BaseTextField telnumTextField = null;

    /**
     * 検索表示ボタンです。
     */
    private BaseButton searchButton = null;

    /**
     * テーブルです。
     */
    private BaseTable tableList = null;

    /**
     * バッファテーブルです。
     */
    private BaseTable bufferTableList = null;

    /**
     * テーブル(ビル)です。
     */
    private BaseTable tableListBill = null;

    /**
     * バッファテーブル(ビル)です。
     */
    private BaseTable bufferTableListBill = null;

    /**
     * 連絡先区分ラベルです。
     */
    private BaseLabel renrakusakiLabel = null;

    /**
     * 顧客ラベルです。
     */
    private BaseLabel kokyakuLabel = null;

    /**
     * 連絡先コンボボックスです。
     */
    private BaseComboBox renrakusakiComboBox = null;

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
     * ラジオボタングループです。
     */
    private ButtonGroup groupNumber = new ButtonGroup();

    /**
     * ラジオボタングループです。
     */
    private ButtonGroup groupNumber2 = new ButtonGroup();

    /**
     * 入力ラジオボタンです。
     */
    private BaseRadioButton comboInputRadioButton = null;
    /**
     * 入力ラジオボタン２です。
     */
    private BaseRadioButton directInputRadioButton = null;

    /**
     * イベント有効・無効フラグです。
     */
    private boolean invalFlg = true;

    /**
     * ビル検索の子画面から受け取った遷移パラメータです。
     */
    private List delivListBil = null;

    /**
     * ビル表示フラグです。
     */
    private boolean selBillFlg = false;

    /**
     * ダイアログです。
     */
    private BaseDialog dialog;

    /**
     * 親画面です。
     */
    private AbstractFrame parentFrame = null;

    // CWK2-0146 FC 削除開始
//    /**
//     * ダイアログ回答です。
//     */
//    private int dialogAnswer;
    // CWK2-0146 FC 削除終了

    // CWK2-0297 SI4 削除開始
//    /**
//     * サーバリクエスト情報です。
//     */
//    private SupaheadSearchListGetReqBO reqBO;
//
//    /**
//     * サーバ応答情報です。
//     */
//    private SupaheadSearchListGetResBO resBO;
    // CWK2-0297 SI4 削除終了

    // CWK2-0146 FC 削除開始
//    /**
//     * 初期処理サーバ応答情報です。
//     */
//    private SupaheadSearchInitBO initResBO;
    // CWK2-0146 FC 削除終了

    // CWK2-0297 SI4 追加開始
    /**
     * サーバリクエスト情報（一覧情報検索用）です。
     */
    private CoressShareSrchKeyGetReqBO reqBO;

    /**
     * サーバ応答情報（一覧情報検索用）です。
     */
    private CoressShareSrchKeyGetResBO resBO;

    /**
     * サーバリクエスト情報（一覧情報検索用）です。
     */
    private CoressShareSrchReqBO srchReqBO;

    /**
     * サーバ応答情報（一覧情報検索用）です。
     */
    private CoressShareSrchResBO srchResBO;
    // CWK2-0297 SI4 追加終了

    /**
     * エリアコンボボックスを表します。
     */
    private static final int COMBOBOX_AREA = 0;

    /**
     * 県域コンボボックスを表します。
     */
    private static final int COMBOBOX_EIGYO = 1;

    /**
     * サービスセンタコンボボックスを表します。
     */
    private static final int COMBOBOX_SC = 2;

    /**
     * ビルコンボボックスを表します。
     */
    private static final int COMBOBOX_BILL = 3;

    /**
     * フロアコンボボックスを表します。
     */
    private static final int COMBOBOX_FLOOR = 4;

    /**
     * 設備・号器コンボボックスを表します。
     */
    private static final int COMBOBOX_EQUIP = 5;

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(CoressShareSrchCL.class);

    /**
     * 東西ＯＰＣ識別コード格納変数です。
     */
    private int opcSbtCd = NullValueConstants.INT_NULL;

    /**
     * エリアコンボボックスのリストです。
     */
    private List areaCmbList = new ArrayList();

    // CWK2-0297 SI4 追加開始
    /**
     * 顧客区分（両方）です。
     */
    private static final String KOKYAKU_KBN_BOTH = "0";

    /**
     * 顧客区分（法人）です。
     */
    private static final String KOKYAKU_KBN_HOJIN = "1";

    /**
     * 顧客区分（個人）です。
     */
    private static final String KOKYAKU_KBN_KOJIN = "2";

    /**
     * 処理区分（初期表示）です。
     */
    private static final int PROCESS_KBN_INIT = 0;

    /**
     * 処理区分（コンボ情報取得）です。
     */
    private static final int PROCESS_KBN_COMBO = 1;

    /**
     * 処理区分（一覧情報取得）です。
     */
    private static final int PROCESS_KBN_LIST = 2;

    /**
     * 処理区分です。（初期表示：0、コンボ情報取得：1、一覧情報取得：2）
     */
    private int processKbn = PROCESS_KBN_INIT;
    // CWK2-0297 SI4 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CoressShareSrchCL() {
        super(true);
        initialize();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param callBack 所有者
     */
    public CoressShareSrchCL(ICoressShareSrchCallBack callBack) {
        super(true);
        this.callBack = callBack;
        initialize();
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {
        // IV-V1-2-1 削除開始
//        // 機能IDを設定します。
//        this.setFunctionId(FUNCTION_ID);
//
//        // タイトルです。
//        this.setTitle(FUNCTION_NAME);
//
//        // 位置とサイズを設定(VisualEditorでは動的な処理を認識しない為、下記を規約とする)
//        // 実行時及び商用環境にはコメントアウト(VisualEditor編集用)
////      this.setBounds(0, 0, 1024, 697);
//        // 実行時及び商用環境ではコメント解除(実行時及び商用環境用)
//        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 1024, 697));
//
//        this.setContentPane(getMainPane());
//        // 連絡先名称、電話番号を無効化します。
//        renrakusakinameTextField.setEnabled(false);
//        telnumTextField.setEnabled(false);
//        // 確定ボタンを無効化します。
//        decisionButton.setEnabled(false);
//
//        // 顧客区分を無効化します。
//        bothRadioButton.setEnabled(false);
//        houjinRadioButton.setEnabled(false);
//        kojinRadioButton.setEnabled(false);
//
//        //**** フォーカス設定 ****//
//        // フォーカストラヴァーサルポリシーを生成します。
//        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
//
//        // 「連絡先区分」をフォーカスオーダー次に設定します。
//        order.addOrderComponent(renrakusakiComboBox);
//        // 「顧客区分」をフォーカスオーダー次に設定します。
//        order.addOrderComponent(bothRadioButton);
//        order.addOrderComponent(houjinRadioButton);
//        order.addOrderComponent(kojinRadioButton);
//        // 「コンボ選択ラジオボタン」をフォーカスオーダー次に設定します。
//        order.addOrderComponent(comboInputRadioButton);
//        // 「エリア」をフォーカスオーダー次に設定します。
//        order.addOrderComponent(areaComboBox);
//        // 「県域」をフォーカスオーダー次に設定します。
//        order.addOrderComponent(eigyoComboBox);
//        // 「サービスセンタ」をフォーカスオーダー次に設定します。
//        order.addOrderComponent(scComboBox);
//        // 「ビル」をフォーカスオーダー次に設定します。
//        order.addOrderComponent(billComboBox);
//        // 「フロア」をフォーカスオーダー次に設定します。
//        order.addOrderComponent(floorComboBox);
//        // 「設備・号器」をフォーカスオーダー次に設定します。
//        order.addOrderComponent(equipComboBox);
//        // 「ビル検索ボタン」をフォーカスオーダー次に設定します。
//        order.addOrderComponent(searchbuildButton);
//        // 「クリアボタン」をフォーカスオーダー次に設定します。
//        order.addOrderComponent(clearButton);
//        // 「直接入力ラジオボタン」をフォーカスオーダー次に設定します。
//        order.addOrderComponent(directInputRadioButton);
//        // 「連絡先名称」をフォーカスオーダー次に設定します。
//        order.addOrderComponent(renrakusakinameTextField);
//        // 「電話番号」をフォーカスオーダー次に設定します。
//        order.addOrderComponent(telnumTextField);
//        // 「検索表示」をフォーカスオーダー次に設定します。
//        order.addOrderComponent(searchButton);
//        // 「確定ボタン」をフォーカスオーダー次に設定します。
//        order.addOrderComponent(decisionButton);
//        // 「閉じるボタン」をフォーカスオーダー次に設定します。
//        order.addOrderComponent(closeButton);
//        // フォーカストラヴァーサルポリシーをフレームに設定します。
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
    private BasePanel getMainPane() {

        // IV-V1-2-1 削除開始
        // if (mainPane == null) {
        //     mainPane = new BasePanel();
        //     mainPane.setLayout(null);
        //     mainPane.add(getDecisionButton(), null);
        //     mainPane.add(getCloseButton(), null);
        //     mainPane.setSize(933, 612);
        //     mainPane.add(getSearchPanel(), null);
        //     mainPane.add(getTableList(), null);
        //     mainPane.add(getBufferTableList(), null);
        //     mainPane.add(getTableListBill(), null);
        //     mainPane.add(getBufferTableListBill(), null);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return mainPane;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] エリアコンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エリアコンボボックス
     */
    private BaseComboBox getAreaComboBox() {
        // IV-V1-2-1 削除開始
        // if (areaComboBox == null) {
        //     areaComboBox = new BaseComboBox();
        //     // CWII-1533 SI 修正行
        //     //areaComboBox.setBounds(78, 24, 88, 25);
        //     areaComboBox.setBounds(78, 24, 108, 25);
        //     areaComboBox.addItemListener(new ItemListener() {
        //         public void itemStateChanged(ItemEvent e) {
        //             if (e.getStateChange() == ItemEvent.SELECTED) {
        //                 combAreaChangeActionPerformed(COMBOBOX_AREA);
        //             }
        //         }
        //     });
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return areaComboBox;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 県域コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域コンボボックス
     */
    private BaseComboBox getEigyoComboBox() {

        // IV-V1-2-1 削除開始
        // if (eigyoComboBox == null) {
        //     eigyoComboBox = new BaseComboBox();
        //     // CWII-1533 SI 修正行
        //     //eigyoComboBox.setBounds(226, 24, 88, 25);
        //     eigyoComboBox.setBounds(246, 24, 108, 25);
        //     eigyoComboBox.addItemListener(new ItemListener() {
        //         public void itemStateChanged(ItemEvent e) {
        //             if (e.getStateChange() == ItemEvent.SELECTED) {
        //                 combAreaChangeActionPerformed(COMBOBOX_EIGYO);
        //             }
        //         }
        //     });
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return eigyoComboBox;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] サービスセンタコンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタコンボボックス
     */
    private BaseComboBox getScComboBox() {

        // IV-V1-2-1 削除開始
        // if (scComboBox == null) {
        //     scComboBox = new BaseComboBox();
        //     // CWII-1533 SI 修正行
        //     //scComboBox.setBounds(437, 24, 148, 25);
        //     scComboBox.setBounds(477, 24, 168, 25);
        //     scComboBox.addItemListener(new ItemListener() {
        //         public void itemStateChanged(ItemEvent e) {
        //             if (e.getStateChange() == ItemEvent.SELECTED) {
        //                 combAreaChangeActionPerformed(COMBOBOX_SC);
        //             }
        //         }
        //     });
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return scComboBox;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] ビルコンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルコンボボックス
     */
    private BaseComboBox getBillComboBox() {

        // IV-V1-2-1 削除開始
        // if (billComboBox == null) {
        //     billComboBox = new BaseComboBox();
        //     // CWII-1533 SI 修正行
        //     //billComboBox.setBounds(667, 23, 184, 25);
        //     billComboBox.setBounds(727, 23, 184, 25);
        //     billComboBox.addItemListener(new ItemListener() {
        //         public void itemStateChanged(ItemEvent e) {
        //             if (e.getStateChange() == ItemEvent.SELECTED) {
        //                 combAreaChangeActionPerformed(COMBOBOX_BILL);
        //             }
        //         }
        //     });
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return billComboBox;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] フロアコンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フロアコンボボックス
     */
    private BaseComboBox getFloorComboBox() {

        // IV-V1-2-1 削除開始
        // if (floorComboBox == null) {
        //     floorComboBox = new BaseComboBox();
        //     // CWII-1533 SI 修正行
        //     //floorComboBox.setBounds(78, 55, 88, 25);
        //     floorComboBox.setBounds(78, 55, 108, 25);
        //     floorComboBox.addItemListener(new ItemListener() {
        //         public void itemStateChanged(ItemEvent e) {
        //             if (e.getStateChange() == ItemEvent.SELECTED) {
        //                 combAreaChangeActionPerformed(COMBOBOX_FLOOR);
        //             }
        //         }
        //     });
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return floorComboBox;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 設備・号器コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備・号器コンボボックス
     */
    private BaseComboBox getEquipComboBox() {

        // IV-V1-2-1 削除開始
        // if (equipComboBox == null) {
        //     equipComboBox = new BaseComboBox();
        //     // CWII-1533 SI 修正行
        //     //equipComboBox.setBounds(262, 55, 430, 25);
        //     equipComboBox.setBounds(282, 55, 430, 25);
        //     // CWK2-0297 SI4 追加開始
        //     equipComboBox.addItemListener(new ItemListener() {
        //         public void itemStateChanged(ItemEvent e) {
        //             if (e.getStateChange() == ItemEvent.SELECTED) {
        //                 setSearchButtonEnabled();
        //             }
        //         }
        //     });
        //     // CWK2-0297 SI4 追加終了
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return equipComboBox;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] ビル検索を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル検索ボタン
     */
    private BaseButton getSearchbuildButton() {
        // IV-V1-2-1 削除開始
        // if (searchbuildButton == null) {
        //     searchbuildButton = new BaseButton();
        //     // CWII-1533 SI 修正行
        //     //searchbuildButton.setLocation(703, 54);
        //     searchbuildButton.setLocation(716, 54);
        //     searchbuildButton.setText("ビル検索");
        //     searchbuildButton.addActionListener(new java.awt.event.ActionListener() {
        //         public void actionPerformed(java.awt.event.ActionEvent e) {
        //             callBilSrch();
        //         }
        //     });
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return searchbuildButton;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] ビル検索画面を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void callBilSrch() {
        // IV-V1-2-1 削除開始
//        // CWK2-0052 MA 追加開始
//        if (bilSrchCL != null && bilSrchCL.isDisplayable()) {
//            if (MHH.isDebug()) {
//                MHH.debug("ビル検索画面は起動済みです。");
//            }
//            return;
//        }
//        // CWK2-0052 MA 追加終了
//
//        // 子画面から遷移パラメータです。
//        if (delivListBil == null) {
//            delivListBil = new ArrayList();
//        }
//
//        // ビル検索画面を生成します
//        // CWK2-0052 MA 修正行
////        BilSrchCL bilSrchCL = new BilSrchCL(this);
//        bilSrchCL = new BilSrchCL(this);
//        // ビル検索画面を表示します
//        bilSrchCL.setVisible(true);
//        // ビル検索画面に遷移パラメータ情報を譲渡します
//        bilSrchCL.receiveParentParameter(getBilSrchCp());
//        // ビル検索画面の初期情報表示処理を実行します
//        bilSrchCL.displayBilSrch();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] ビル検索画面への引渡しパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return BilSrchCP ビル検索引渡しパラメータ
     */
    private BilSrchCP getBilSrchCp() {
        // IV-V1-2-1 削除開始
        // // ビル検索引渡しパラメータを設定します。
        // BilSrchCP newCp = new BilSrchCP();

        // // 端末共通情報オブジェクト
        // ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();

        // // 東西ＯＰＣ識別ＣＤをセットします。
        // if (clientInfo.isAllAreasClient()) {
        //     newCp.setWeOpcFlg(BilDataReqBO.WEOPC_FLG_ALL);
        // } else {
        //     newCp.setWeOpcFlg(opcSbtCd);
        // }

        // // 選択数判別フラグ(選択数判別フラグ（単一行選択）)を設定します。
        // newCp.setChoiceSelectedFlg(BilSrchCP.SELECTION_MODE_SINGLE);
        // if (areaComboBox.getItemCount() > 0) {
        //     // ブロック支店CDを設定します。
        //     newCp.setSitenCd(parseInt(areaComboBox.getSelectedCode()));
        //     // ブロック支店名称です。
        //     newCp.setSitenNm(areaComboBox.getSelectedItem().toString());
        // }
        // if (eigyoComboBox.getItemCount() > 0) {
        //     // 県域支店CDを設定します。
        //     newCp.setEigyoCd(parseInt(eigyoComboBox.getSelectedCode()));
        //     // 県域支店名称を設定します。
        //     newCp.setEigyoNm(eigyoComboBox.getSelectedItem().toString());
        // }
        // if (scComboBox.getItemCount() > 0) {
        //     // サービスセンタCDを設定します。
        //     newCp.setScCd(parseInt(scComboBox.getSelectedCode()));
        //     // サービスセンタ名称を設定します。
        //     newCp.setScNm(scComboBox.getSelectedItem().toString());
        // }

        // // v2_2-49 削除開始
        // //if (billComboBox.getItemCount() > 0) {
        //     //// ビルIDを設定します。
        //     //newCp.setBillId(billComboBox.getSelectedCode());
        //     //// ビル名称を設定します。
        //     //newCp.setBillNm(billComboBox.getSelectedItem().toString());
        // //}
        // // v2_2-49 削除終了

        // // 業拡判断フラグを設定します。
        // newCp.setGyokakuFlg(BilSrchCP.GYOKAKU_MODE_OFF);

        // if (MHH.isDebug()) {
        //     MHH.debug("ビル検索引渡しパラメータ:" + newCp.toString());
        // }
        // IV-V1-2-1 削除終了
        
        // IV-V1-2-1 変更開始
//        return newCp;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] StringをInteger.parseIntして返します。</p>
     * <p>[詳 細] 引数がNullの場合はNullValueConstants.INT_NULLを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param string int変換するString
     * @return n int値
     */
    private int parseInt(String string) {
        int n = NullValueConstants.INT_NULL;
        // IV-V1-2-1 削除開始
//        // CWK2-0089 SI3 リソース改善 修正開始
////      try {
////          n = Integer.parseInt(string);
////      } catch (NumberFormatException nfe) {
////
////      }
//
//        try {
//            if  (string != null && !string.equals("")) {
//                n = Integer.parseInt(string);
//            }
//        }  catch (NumberFormatException nfe) {
//
//            //CWK2-0030FC2 修正開始
//            //// 警告ログを出力
//            //WarningLogHelper warningLogHelper = new WarningLogHelper();
//            //warningLogHelper.setExecutorName(FUNCTION_NAME);
//            //warningLogHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
//            //warningLogHelper.setMessageId("LF16001");
//            //warningLogHelper.setMessageValues(new String[] {string});
//            //warningLogHelper.setException(nfe);
//            //warningLogHelper.writeLog();
//            // エラーログを出力
//            ErrorLogHelper errorLogHelper = new ErrorLogHelper();
//            errorLogHelper.setExecutorName(FUNCTION_NAME);
//            errorLogHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
//            errorLogHelper.setMessageId("LF16001");
//            errorLogHelper.setMessageValues(new String[] {string});
//            errorLogHelper.setException(nfe);
//            errorLogHelper.writeLog();
//            //CWK2-0030FC2 修正終了
//        }
//        // CWK2-0089 SI3 リソース改善 修正終了
        // IV-V1-2-1 削除終了
        return n;
    }

    /**
     * <p>[概 要] ビル検索子画面から遷移パラメータを受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDelivListBil 結果
     */
    public void bilSrchCallBack(List newDelivListBil) {
        // IV-V1-2-1 削除開始
//        this.delivListBil = newDelivListBil;
//
//        // 戻り値が取得できた場合、戻り値を設定します。
//        if (delivListBil.size() > 0) {
//            BilDataCP bilDataCp = (BilDataCP)delivListBil.get(0);
//            if (MHH.isDebug()) {
//                MHH.debug("ビル検索戻りパラメータ:" + bilDataCp.toString());
//            }
//
//            // 各コンボボックスをクリアします。
//            clearComboBox();
//
//            // CWK2-0297 SI4 追加開始
//            // 処理区分に「コンボ情報取得」をセットします。
//            processKbn = PROCESS_KBN_COMBO;
//            // CWK2-0297 SI4 追加終了
//
//            // リクエストＢＯを作成します。
//            // CWK2-0297 SI4 修正開始
////            reqBO = new SupaheadSearchListGetReqBO();
//            reqBO = new CoressShareSrchKeyGetReqBO();
//            // CWK2-0297 SI4 修正終了
//
//            // 初期フラグをセットします。
//            reqBO.setInitFlg(1);
//            // メッセージIDをセットします。
//            reqBO.setMessageId(MESSAGE_ID);
//            // 東西ＯＰＣ識別ＣＤをセットします。
//            reqBO.setOpcSbtCd(bilDataCp.getOpssbtCd());
//            // 東西ＯＰＣ識別ＣＤをセットします。
//            if (ClientCommonInfo.getInstance().isAllAreasClient()) {
//                reqBO.setOpssbtCd(NullValueConstants.INT_NULL);
//            } else {
//                reqBO.setOpssbtCd(opcSbtCd);
//            }
//            // 処理区分をセットします。
//            reqBO.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_1);
//
//            int siten = bilDataCp.getSitenCd();
//            int eigyo = bilDataCp.getEigyoCd();
//            int sc = bilDataCp.getScCd();
//            String billId = bilDataCp.getBillId();
//
//            String srchType = "";
//
//            if (siten != NullValueConstants.INT_NULL) {
//                reqBO.setSitenCd(siten);
//                if (eigyo != NullValueConstants.INT_NULL) {
//                    reqBO.setEigyoCd(eigyo);
//                    if (sc != NullValueConstants.INT_NULL) {
//                        reqBO.setScCd(sc);
//                        if (billId != null && !billId.equals("")) {
//                            reqBO.setBillId(billId);
//                            srchType = "1111100";
//                        } else {
//                            srchType = "1111000";
//                        }
//                    } else {
//                        srchType = "1110000";
//                    }
//                } else {
//                    srchType = "1100000";
//                }
//            } else {
//                srchType = "1000000"; // エリアのみ取得します。
//            }
//
//            // 取得モードをセットします。
//            reqBO.setSrchType(srchType);
//
//            // 画面再処理を非同期で行うスレッドを呼び出します。
//            SComEventThread thrd = new SComEventThread(this, reqBO, true);
//            thrd.start();
//        }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] クリアを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return クリアボタン
     */
    private BaseButton getClearButton() {
        // IV-V1-2-1 削除開始
        // if (clearButton == null) {
        //     clearButton = new BaseButton();
        //     // CWII-1533 SI 修正行
        //     //clearButton.setLocation(819, 54);
        //     clearButton.setLocation(830, 54);
        //     clearButton.setText("クリア");
        //     clearButton.addActionListener(new ActionListener() {
        //         public void actionPerformed(ActionEvent e) {
        //             doClearBtn();
        //         }
        //     });
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return clearButton;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[[概 要] クリアボタンを押下時の処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void doClearBtn() {
        // IV-V1-2-1 削除開始
//        this.getAreaComboBox().setSelectedIndex(0);
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 入力検索パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 入力検索パネル
     */
    private BasePanel getInputPanel() {

        // IV-V1-2-1 削除開始
        // if (inputPanel == null) {
        //     inputPanel = new BasePanel();
        //     inputPanel.setLayout(null);

        //     inputPanel.add(getAreaLabel(), null);   // エリアラベルです。
        //     inputPanel.add(getEigyoLabel(), null);  // 県域ラベルです。
        //     inputPanel.add(getScLabel(), null);     // サービスセンタラベルです。
        //     inputPanel.add(getBillLabel(), null);   // 県域ラベルです。
        //     inputPanel.add(getFloorLabel(), null);  // フロアラベルです。
        //     inputPanel.add(getEquipLabel(), null);  // 設備・号器ラベルです。

        //     inputPanel.add(getAreaComboBox(), null);
        //     inputPanel.add(getEigyoComboBox(), null);
        //     inputPanel.add(getScComboBox(), null);
        //     inputPanel.add(getBillComboBox(), null);
        //     inputPanel.add(getFloorComboBox(), null);
        //     inputPanel.add(getEquipComboBox(), null);

        //     inputPanel.add(getSearchbuildButton(), null);   // ビル検索ボタンです。
        //     inputPanel.add(getClearButton(), null);     // クリアボタンです。

        //     inputPanel.setBounds(37, 58, 946, 92);
        //     inputPanel.setBorder(javax.swing.BorderFactory.createEtchedBorder(javax.swing.border.EtchedBorder.LOWERED));
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return inputPanel;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] エリアラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エリアラベル
     */
    private BaseLabel getAreaLabel() {
        // IV-V1-2-1 削除開始
        // if (areaLabel == null) {
        //     areaLabel = new BaseLabel();
        //     areaLabel.setText("エリア：");
        //     areaLabel.setBounds(12, 24, 60, 25);
        //     areaLabel.setFont(FontFactory.getDefaultBoldFont());
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return areaLabel;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 県域ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域ラベル
     */
    private BaseLabel getEigyoLabel() {
        // IV-V1-2-1 削除開始
        // if (eigyoLabel == null) {
        //     eigyoLabel = new BaseLabel();
        //     eigyoLabel.setText("県域：");
        //     // CWII-1533 SI 修正行
        //     //eigyoLabel.setBounds(172, 24, 48, 25);
        //     eigyoLabel.setBounds(192, 24, 48, 25);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return eigyoLabel;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] サービスセンタラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタラベル
     */
    private BaseLabel getScLabel() {
        // IV-V1-2-1 削除開始
        // if (scLabel == null) {
        //     scLabel = new BaseLabel();
        //     scLabel.setText("サービスセンタ:");
        //     // CWII-1533 SI 修正行
        //     //scLabel.setBounds(323, 24, 108, 25);
        //     scLabel.setBounds(363, 24, 108, 25);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return scLabel;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] ビルラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルラベル
     */
    private BaseLabel getBillLabel() {
        // IV-V1-2-1 削除開始
        // if (billLabel == null) {
        //     billLabel = new BaseLabel();
        //     billLabel.setText("ビル：  ");
        //     // CWII-1533 SI 修正行
        //     //billLabel.setBounds(597, 23, 60, 25);
        //     billLabel.setBounds(657, 23, 60, 25);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return billLabel;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] フロアラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フロアラベル
     */
    private BaseLabel getFloorLabel() {
        // IV-V1-2-1 削除開始
        // if (floorLabel == null) {
        //     floorLabel = new BaseLabel();
        //     floorLabel.setText("フロア：");
        //     floorLabel.setBounds(12, 55, 60, 25);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return floorLabel;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 設備・号器ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備・号器ラベル
     */
    private BaseLabel getEquipLabel() {
        // IV-V1-2-1 削除開始
        // if (equipLabel == null) {
        //     equipLabel = new BaseLabel();
        //     equipLabel.setText("設備・号器：");
        //     // CWII-1533 SI 修正行
        //     //equipLabel.setBounds(172, 55, 84, 25);
        //     equipLabel.setBounds(192, 55, 84, 25);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return equipLabel;
        return null;
        // IV-V1-2-1 変更終了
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
        //     decisionButton = new BaseButton("確定");
        //     decisionButton.setBounds(13, 629, 105, 25);
        //     //************* 確定ボタンの実行設定 ********************************//
        //     decisionButton.addActionListener(new ActionListener() {
        //         public void actionPerformed(ActionEvent e) {
        //             // 親画面に戻す実行処理します。
        //             submitActionPerformed();
        //         }
        //     });
        //     //*******************************************************************//
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return decisionButton;
        return null;
        // IV-V1-2-1 変更終了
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
        //     closeButton.setLocation(900, 629);
        //     //************* 閉じるボタンのアダプター設定 ************************//
        //     closeButton.addActionListener(new CloseButtonActionAdapter(this));
        //     //*******************************************************************//
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return closeButton;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {
        // IV-V1-2-1 削除開始
//        if ((answer == DialogConstants.YES_OPTION || answer == DialogConstants.OK_OPTION)) {
//            if (blInitFlg) {
//                // 初期表示でエラーの場合、画面を終了します。
//                closeActionPerformed();
//            // CWK2-0297 SI4 修正開始
////            } else if (!telErrorFlg && resBO != null
////                    && resBO.getDialogMessageId() != null
////                    && resBO.getDialogMessageId().equals(SEARCH_RESULT_ZERO)) {
//
//            } else if (!telErrorFlg) {
//                if ((srchResBO != null
//                        && srchResBO.getDialogMessageId() != null
//                        && srchResBO.getDialogMessageId().equals(SEARCH_RESULT_ZERO))
//                    || (resBO != null
//                            && resBO.getDialogMessageId() != null
//                            && resBO.getDialogMessageId().equals(SEARCH_RESULT_ZERO))) {
//            // CWK2-0297 SI4 修正終了
//                // 検索結果がない場合、テーブルをクリアします。
//                updCoressShareSrchListTable();
//                }
//            }
//        }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 画面終了時に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {
        // IV-V1-2-1 削除開始
//        // 親画面がある場合、親画面を触れるようにします。
//        if (parentFrame != null) {
//            parentFrame.setEnabled(true);
//        }
//        // フレームを破棄します。
//        dispose();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] コンボボックス選択値が変更された場合、呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param comboDiv コンボボックス選択区分
     */
    protected void combAreaChangeActionPerformed(int comboDiv) {
        // IV-V1-2-1 削除開始
//        // 画面表示中イベントを無効にします。
//        if (invalFlg) {
//            return;
//        }
//
//        // CWK2-0297 SI4 追加開始
//        // 処理区分に「コンボ情報取得」をセットします。
//        processKbn = PROCESS_KBN_COMBO;
//        // CWK2-0297 SI4 追加終了
//
//        // 検索フラグです。
//        String[] srchFlg = {"", "", "", "", "", "", "", "", ""};
//        String srchType = "";
//
//        // 検索フラグの初期化します。
//        for (int i = 0; i < srchFlg.length; i++) {
//            // CWK2-0297 SI4 修正開始
////            srchFlg[i] = SupaheadSearchListGetReqBO.SEARCH_TYPE_0;
//            srchFlg[i] = CoressShareSrchKeyGetReqBO.SEARCH_TYPE_0;
//            // CWK2-0297 SI4 修正終了
//        }
//
//        // 画面検索条件の取得します。
//        String sitendCd = areaComboBox.getSelectedCode();
//        String eigyoCd = eigyoComboBox.getSelectedCode();
//        String scCd = scComboBox.getSelectedCode();
//        String billId = billComboBox.getSelectedCode();
//        String floorCd = floorComboBox.getSelectedCode();
//
//        // 一時変数です。
//        String wkSitenCd = "";
//        String wkOpcCd   = "";
//        Map wkMap = null;
//        // エリアに対応する東西ＯＰＣコードを取得します。
//        if (areaCmbList != null && areaCmbList.size() > 0) {
//            for (int i = 0; i < areaCmbList.size(); i++) {
//                wkMap = (Map)areaCmbList.get(i);
//                // CWK2-0297 SI4 修正開始
////                wkSitenCd = wkMap.get(SupaheadSearchListGetResBO.SITEN_CD).toString().trim();
////                wkOpcCd = wkMap.get(SupaheadSearchListGetResBO.OPSSBT_CD).toString().trim();
//                wkSitenCd = wkMap.get(CoressShareSrchKeyGetResBO.SITEN_CD).toString().trim();
//                wkOpcCd = wkMap.get(CoressShareSrchKeyGetResBO.OPSSBT_CD).toString().trim();
//                // CWK2-0297 SI4 修正終了
//
//                if (sitendCd.equals(wkSitenCd)) {
//                    opcSbtCd = Integer.parseInt(wkOpcCd);
//                }
//            }
//        }
//
//        // コンボボックスの配列を生成します。
//        BaseComboBox[] cbx = new BaseComboBox[] {areaComboBox, eigyoComboBox,
//                scComboBox, billComboBox, floorComboBox, equipComboBox};
//
//        // 選択されたコンボボックスのインデックスです。
//        int selectedIndex = cbx[comboDiv].getSelectedIndex();
//
//        // 選択されたコンボボックスよりも下位のコンボボックスからアイテムを消去します。
//        for (int i = 5; i > comboDiv; i--) {
//            cbx[i].removeAllItems();
//        }
//
//        // コンボボックスの非活性化制御を行ないます。
//        int disenabledIndex = selectedIndex > 0 ? comboDiv + 1 : comboDiv;
//        for (int i = 5; i > disenabledIndex; i--) {
//            cbx[i].setEnabled(false);
//        }
//
//        // リクエストＢＯを作成します。
//        // CWK2-0297 SI4 修正開始
////        reqBO = new SupaheadSearchListGetReqBO();
//        reqBO = new CoressShareSrchKeyGetReqBO();
//        // CWK2-0297 SI4 修正終了
//
//        if (comboDiv == COMBOBOX_AREA && selectedIndex > 0) {
//            // エリアを選択した場合
//            // 検索フラグをタイプ１でセットします。
//            // CWK2-0297 SI4 修正開始
////            srchFlg[1] = SupaheadSearchListGetReqBO.SEARCH_TYPE_1;
//            srchFlg[1] = CoressShareSrchKeyGetReqBO.SEARCH_TYPE_1;
//            // CWK2-0297 SI4 修正終了
//            reqBO.setSitenCd(Integer.parseInt(sitendCd));
//
//        } else if (comboDiv == COMBOBOX_EIGYO && selectedIndex > 0) {
//            // 県域を選択した場合
//            // 検索フラグをタイプ１でセットします。
//            // CWK2-0297 SI4 修正開始
////            srchFlg[2] = SupaheadSearchListGetReqBO.SEARCH_TYPE_1;
//            srchFlg[2] = CoressShareSrchKeyGetReqBO.SEARCH_TYPE_1;
//            // CWK2-0297 SI4 修正終了
//            reqBO.setSitenCd(Integer.parseInt(sitendCd));
//            reqBO.setEigyoCd(Integer.parseInt(eigyoCd));
//
//        } else if (comboDiv == COMBOBOX_SC && selectedIndex > 0) {
//            // サービスセンタを選択した場合
//            // 検索フラグをタイプ１でセットします。
//            // CWK2-0297 SI4 修正開始
////            srchFlg[3] = SupaheadSearchListGetReqBO.SEARCH_TYPE_1;
//            srchFlg[3] = CoressShareSrchKeyGetReqBO.SEARCH_TYPE_1;
//            // CWK2-0297 SI4 修正終了
//            reqBO.setSitenCd(Integer.parseInt(sitendCd));
//            reqBO.setEigyoCd(Integer.parseInt(eigyoCd));
//            reqBO.setScCd(Integer.parseInt(scCd));
//
//        } else if (comboDiv == COMBOBOX_BILL && selectedIndex > 0) {
//            // ビルを選択した場合
//            // 検索フラグをタイプ１でセットします。
//            // CWK2-0297 SI4 修正開始
////            srchFlg[4] = SupaheadSearchListGetReqBO.SEARCH_TYPE_1;
//            srchFlg[4] = CoressShareSrchKeyGetReqBO.SEARCH_TYPE_1;
//            // CWK2-0297 SI4 修正終了
//            reqBO.setSitenCd(Integer.parseInt(sitendCd));
//            reqBO.setEigyoCd(Integer.parseInt(eigyoCd));
//            reqBO.setScCd(Integer.parseInt(scCd));
//            reqBO.setBillId(billId);
//
//        } else if (comboDiv == COMBOBOX_FLOOR && selectedIndex > 0) {
//            // フロアを選択した場合
//            // 検索フラグをタイプ１でセットします。
//            // CWK2-0297 SI4 修正開始
////            srchFlg[5] = SupaheadSearchListGetReqBO.SEARCH_TYPE_1;
//            srchFlg[5] = CoressShareSrchKeyGetReqBO.SEARCH_TYPE_1;
//            // CWK2-0297 SI4 修正終了
//            reqBO.setSitenCd(Integer.parseInt(sitendCd));
//            reqBO.setEigyoCd(Integer.parseInt(eigyoCd));
//            reqBO.setScCd(Integer.parseInt(scCd));
//            reqBO.setBillId(billId);
//            reqBO.setFloorCd(Integer.parseInt(floorCd));
//        }
//
//        // 初期フラグをセットします。
//        reqBO.setInitFlg(1);
//
//        // メッセージIDをセットします。
//        reqBO.setMessageId(MESSAGE_ID);
//
//        // 端末共通情報オブジェクト
//        ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
//
//        // 東西ＯＰＣ識別ＣＤをセットします。
//        reqBO.setOpcSbtCd(opcSbtCd);
//
//        if (MHH.isDebug()) {
//            MHH.debug("エリア選択後の東西ＯＰＣ識別コード:" + opcSbtCd);
//        }
//
//        // 東西ＯＰＣ識別ＣＤをセットします。
//        if (clientInfo.isAllAreasClient()) {
//            reqBO.setOpssbtCd(NullValueConstants.INT_NULL);
//        } else {
//            reqBO.setOpssbtCd(opcSbtCd);
//        }
//
//        // CWK2-0297 SI4 削除開始
////        if (getComboInputRadioButton().isSelected()) {
////            // 上のパターン
////            reqBO.setPattern(COMBO_SEARCH);
////        } else {
////            // 下のパターン
////            reqBO.setPattern(DIRECT_SEARCH);
////        }
////        if (getKojinRadioButton().isSelected()) {
////            // 個人
////            reqBO.setKokyakuKbn("2");
////        } else if (getHoujinRadioButton().isSelected()) {
////            // 法人
////            reqBO.setKokyakuKbn("1");
////        } else if (getBothRadioButton().isSelected()) {
////            // 両方
////            reqBO.setKokyakuKbn("0");
////        }
//        // CWK2-0297 SI4 削除終了
//
//        // 処理区分をセットします。
//        reqBO.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_1);
//
//        // 送信元機能名をセットします。
//        reqBO.setSenderFunctionId(FUNCTION_ID);
//        reqBO.setSenderFunctionName(FUNCTION_NAME);
//
//        // 検索タイプを生成します。
//        for (int j = 0; j < srchFlg.length; j++) {
//            srchType = srchType + srchFlg[j];
//        }
//
//        // 検索タイプをセットします。
//        reqBO.setSrchType(srchType);
//
//        // 画面再処理を非同期で行うスレッド
//        SComEventThread thrd = new SComEventThread(this, reqBO, true);
//        thrd.start();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 連絡先区分コンボボックス選択値が変更された場合、呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void combRenrakuChangeActionPerformed() {
        // IV-V1-2-1 削除開始
//        // 検索ボタンの活性 or 非活性を制御します。
//        setSearchButtonEnabled();
//        // サービスセンタ以降のプルダウンを設定します。
//        setGyokakuComboBox();
//        // CWK2-0146 FC 修正開始
////        // フロアと設備のコンボボックスを設定します。
////        setFloorEquipComboBox();
//
//        // 連絡先区分が「お客様（業拡）」以外の場合
//        if (!String.valueOf(RENRAKU_KBN_CD_GYOKAKU).equals(renrakusakiComboBox.getSelectedCode())) {
//            // フロアと設備のコンボボックスを設定します。
//            setFloorEquipComboBox();
//        }
//        // CWK2-0146 FC 修正終了
//
//        if (renrakusakiComboBox.getSelectedCode().equals(String.valueOf(SophiaRenrakuKbnCdConstants.BILL))) {
//            selBillFlg = true;
//        } else {
//            selBillFlg = false;
//        }
//
//        // 連絡先区分がお客様（業拡）の場合、顧客区分を活性にします。
//        // CWK2-0297 SI4 修正開始
////        if (renrakusakiComboBox.getSelectedCode().equals(RENRAKU_KBN_CD_GYOKAKU)) {
//        if (String.valueOf(RENRAKU_KBN_CD_GYOKAKU).equals(renrakusakiComboBox.getSelectedCode())) {
//        // CWK2-0297 SI4 修正終了
//            // 業拡ボタンを活性にします。
//            bothRadioButton.setEnabled(true);
//            houjinRadioButton.setEnabled(true);
//            kojinRadioButton.setEnabled(true);
//
//            // CWK2-0146 FC 削除開始
////            // ボタンを非活性にします。
////            searchbuildButton.setEnabled(false);
////            clearButton.setEnabled(false);
//            // CWK2-0146 FC 削除終了
//
//            // CWK2-0146 FC 追加開始
//            // 名称指定ラジオボタンを選択状態にします。
//            directInputRadioButton.setSelected(true);
//
//            // コンボ選択ラジオボタンを非活性にします。
//            comboInputRadioButton.setEnabled(false);
//            // CWK2-0146 FC 追加終了
//
//        } else {
//            // 業拡ボタンを非活性にします。
//            bothRadioButton.setEnabled(false);
//            houjinRadioButton.setEnabled(false);
//            kojinRadioButton.setEnabled(false);
//
//            // CWK2-0146 FC 削除開始
////            // ボタンを活性化にします。
////            searchbuildButton.setEnabled(true);
////            clearButton.setEnabled(true);
//            // CWK2-0146 FC 削除終了
//
//            // CWK2-0146 FC 追加開始
//            // コンボ選択ラジオボタンを活性にします。
//            comboInputRadioButton.setEnabled(true);
//            // CWK2-0146 FC 追加終了
//        }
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
//        for (int i = 0; i < checkBoxList.size(); i++) {
//            if (((BaseCheckBox)checkBoxList.get(i)).isSelected()) {
//                // CWK2-0297 SI4 修正開始
////                Map wkMap = (Map) resBO.getResult().get(i);
//                CoressShareSrchResDataBO data = srchResBO.getCoressShareSrchResDataBO()[i];
//                // CWK2-0297 SI4 修正終了
//                CoressShareSrchCP searchInfoCp = new CoressShareSrchCP();
//                // NTT、お客様、電力会社、調達先、その他の場合
//                if (Integer.parseInt(getRenrakusakiComboBox().getSelectedCode())
//                        == SophiaRenrakuKbnCdConstants.NTTFFE_ORGANIZATION
//                    || Integer.parseInt(getRenrakusakiComboBox().getSelectedCode())
//                        == SophiaRenrakuKbnCdConstants.CUSTOMER
//                    || Integer.parseInt(getRenrakusakiComboBox().getSelectedCode())
//                        == SophiaRenrakuKbnCdConstants.EPC
//                    || Integer.parseInt(getRenrakusakiComboBox().getSelectedCode())
//                        == SophiaRenrakuKbnCdConstants.SUPPLIER
//                    || Integer.parseInt(getRenrakusakiComboBox().getSelectedCode())
//                        == SophiaRenrakuKbnCdConstants.OTHER) {
//                    // 顧客IDです。
//                    searchInfoCp.setKokyakuId(cp.getKokyakuId());
//                    // CWK2-0297 SI4 修正開始
////                    // 会社です。
////                    searchInfoCp.setKaishaCd(SComFomatter.convertToNull((String)wkMap.get(SupaheadSearchListGetResBO.KAISYA_NM)));
////                    // 部署名です。
////                    searchInfoCp.setBushoNm(SComFomatter.convertToNull((String)wkMap.get(SupaheadSearchListGetResBO.RENRAKU_NM)));
////                    // 担当者名です。
////                    searchInfoCp.setTantouNm(SComFomatter.convertToNull((String)wkMap.get(SupaheadSearchListGetResBO.TANTO_NM)));
//                    // 会社です。
//                    searchInfoCp.setKaishaCd(SComFomatter.convertToNull(data.getKaisyaNm()));
//                    // 部署名です。
//                    searchInfoCp.setBushoNm(SComFomatter.convertToNull(data.getRenrakuNm()));
//                    // 担当者名です。
//                    searchInfoCp.setTantouNm(SComFomatter.convertToNull(data.getTantoNm()));
//                    // CWK2-0297 SI4 修正終了
//
//                    String renrakuNo = null;
//                    // CWK2-0297 SI4 修正開始
////                    // 電話番号です。
////                    if ((String)wkMap.get(SupaheadSearchListGetResBO.TELNO) != null) {
////                        renrakuNo = SComFomatter.convertToNull((String)wkMap.get(SupaheadSearchListGetResBO.TELNO));
////                    }
////                    // メールアドレスです。
////                    if ((String)wkMap.get(SupaheadSearchListGetResBO.MAIL) != null) {
////                        renrakuNo = SComFomatter.convertToNull((String)wkMap.get(SupaheadSearchListGetResBO.MAIL));
////                    }
////                    // FAX番号です。
////                    if ((String)wkMap.get(SupaheadSearchListGetResBO.FAX_TEL) != null) {
////                        renrakuNo = SComFomatter.convertToNull((String)wkMap.get(SupaheadSearchListGetResBO.FAX_TEL));
////                    }
////                    // ポケットベル番号です。
////                    if ((String)wkMap.get(SupaheadSearchListGetResBO.POKEBELL_TEL) != null) {
////                        renrakuNo = SComFomatter.convertToNull((String)wkMap.get(SupaheadSearchListGetResBO.POKEBELL_TEL));
////                    }
//                    // 電話番号です。
//                    if (data.getTel() != null) {
//                        renrakuNo = SComFomatter.convertToNull(data.getTel());
//                    }
//                    // メールアドレスです。
//                    if (data.getMail() != null) {
//                        renrakuNo = SComFomatter.convertToNull(data.getMail());
//                    }
//                    // FAX番号です。
//                    if (data.getFax() != null) {
//                        renrakuNo = SComFomatter.convertToNull(data.getFax());
//                    }
//                    // ポケットベル番号です。
//                    if (data.getPokebellTel() != null) {
//                        renrakuNo = SComFomatter.convertToNull(data.getPokebellTel());
//                    }
//                    // CWK2-0297 SI4 修正終了
//                    // 連絡番号です。
//                    searchInfoCp.setTelno(renrakuNo);
//                }
//                // メーカの場合
//                if (Integer.parseInt(getRenrakusakiComboBox().getSelectedCode())
//                        == SophiaRenrakuKbnCdConstants.MAKER) {
//                    // 顧客IDです。
//                    searchInfoCp.setKokyakuId(cp.getKokyakuId());
//                    // CWK2-0297 SI4 修正開始
////                    // 会社です。
////                    searchInfoCp.setKaishaCd(SComFomatter.convertToNull((String)wkMap.get(SupaheadSearchListGetResBO.KAISYA_NM)));
////                    // 部署名です。
////                    searchInfoCp.setBushoNm(SComFomatter.convertToNull((String)wkMap.get(SupaheadSearchListGetResBO.RENRAKU_NM)));
//                    // 会社です。
//                    searchInfoCp.setKaishaCd(SComFomatter.convertToNull(data.getKaisyaNm()));
//                    // 部署名です。
//                    searchInfoCp.setBushoNm(SComFomatter.convertToNull(data.getRenrakuNm()));
//                    // CWK2-0297 SI4 修正終了
//
//                    String renrakuNo = null;
//                    // CWK2-0297 SI4 修正開始
////                    // 電話番号です。
////                    if ((String)wkMap.get(SupaheadSearchListGetResBO.TELNO) != null) {
////                        renrakuNo = SComFomatter.convertToNull((String)wkMap.get(SupaheadSearchListGetResBO.TELNO));
////                    }
////                    // メールアドレスです。
////                    if ((String)wkMap.get(SupaheadSearchListGetResBO.MAIL) != null) {
////                        renrakuNo = SComFomatter.convertToNull((String)wkMap.get(SupaheadSearchListGetResBO.MAIL));
////                    }
////                    // FAX番号です。
////                    if ((String)wkMap.get(SupaheadSearchListGetResBO.FAX_TEL) != null) {
////                        renrakuNo = SComFomatter.convertToNull((String)wkMap.get(SupaheadSearchListGetResBO.FAX_TEL));
////                    }
////                    // ポケットベル番号です。
////                    if ((String)wkMap.get(SupaheadSearchListGetResBO.POKEBELL_TEL) != null) {
////                        renrakuNo = SComFomatter.convertToNull((String)wkMap.get(SupaheadSearchListGetResBO.POKEBELL_TEL));
////                    }
//                    // 電話番号です。
//                    if (data.getTel() != null) {
//                        renrakuNo = SComFomatter.convertToNull(data.getTel());
//                    }
//                    // メールアドレスです。
//                    if (data.getMail() != null) {
//                        renrakuNo = SComFomatter.convertToNull(data.getMail());
//                    }
//                    // FAX番号です。
//                    if (data.getFax() != null) {
//                        renrakuNo = SComFomatter.convertToNull(data.getFax());
//                    }
//                    // ポケットベル番号です。
//                    if (data.getPokebellTel() != null) {
//                        renrakuNo = SComFomatter.convertToNull(data.getPokebellTel());
//                    }
//                    // CWK2-0297 SI4 修正終了
//                    // 連絡番号です。
//                    searchInfoCp.setTelno(renrakuNo);
//                }
//                // ビルの場合
//                if (Integer.parseInt(getRenrakusakiComboBox().getSelectedCode())
//                        == SophiaRenrakuKbnCdConstants.BILL) {
//                    // 顧客IDです。
//                    searchInfoCp.setKokyakuId(cp.getKokyakuId());
//                    // CWK2-0297 SI4 修正開始
////                    // 会社です。
////                    searchInfoCp.setKaishaCd(SComFomatter.convertToNull((String)wkMap.get(SupaheadSearchListGetResBO.BILL_NM)));
////                    // 電話番号です。
////                    searchInfoCp.setTelno(SComFomatter.convertToNull((String)wkMap.get(SupaheadSearchListGetResBO.RENRAKU_TEL)));
//                    // 会社です。
//                    searchInfoCp.setKaishaCd(SComFomatter.convertToNull(data.getBillNm()));
//                    // 電話番号です。
//                    searchInfoCp.setTelno(SComFomatter.convertToNull(data.getRenrakuTel()));
//                    // CWK2-0297 SI4 修正終了
//                }
//                // CWK2-0297 SI4 修正開始
////                // お客様（業拡）の場合
////                if (getRenrakusakiComboBox().getSelectedCode().equals(RENRAKU_KBN_CD_GYOKAKU)) {
////                    // 顧客IDです。
////                    searchInfoCp.setKokyakuId(SComFomatter.convertToNull((String)wkMap.get(SupaheadSearchListGetResBO.KOKYAKU_ID)));
////                    // 会社（お客様）です。
////                    searchInfoCp.setKaishaCd(SComFomatter.convertToNull((String)wkMap.get(SupaheadSearchListGetResBO.CUSTOMER_NM)));
////                    // 部署名です。
////                    searchInfoCp.setBushoNm(SComFomatter.convertToNull((String)wkMap.get(SupaheadSearchListGetResBO.BUSYO_NM)));
////                    // 担当者名です。
////                    searchInfoCp.setTantouNm(SComFomatter.convertToNull((String)wkMap.get(SupaheadSearchListGetResBO.TANTO_NM)));
////
////                    String renrakuNo = null;
////                    // 電話番号です。
////                    if ((String)wkMap.get(SupaheadSearchListGetResBO.TELNO) != null) {
////                        renrakuNo = SComFomatter.convertToNull((String)wkMap.get(SupaheadSearchListGetResBO.TELNO));
////                    }
////                    // メールアドレスです。
////                    if ((String)wkMap.get(SupaheadSearchListGetResBO.MAIL) != null) {
////                        renrakuNo = SComFomatter.convertToNull((String)wkMap.get(SupaheadSearchListGetResBO.MAIL));
////                    }
////                    // FAX番号です。
////                    if ((String)wkMap.get(SupaheadSearchListGetResBO.FAX_TEL) != null) {
////                        renrakuNo = SComFomatter.convertToNull((String)wkMap.get(SupaheadSearchListGetResBO.FAX_TEL));
////                    }
////                    // ポケットベル番号です。
////                    if ((String)wkMap.get(SupaheadSearchListGetResBO.POKEBELL_TEL) != null) {
////                        renrakuNo = SComFomatter.convertToNull((String)wkMap.get(SupaheadSearchListGetResBO.POKEBELL_TEL));
////                    }
//                // お客様（業拡）の場合
//                if (Integer.parseInt(getRenrakusakiComboBox().getSelectedCode())
//                        == RENRAKU_KBN_CD_GYOKAKU) {
//                    // 顧客IDです。
//                    searchInfoCp.setKokyakuId(SComFomatter.convertToNull(data.getKokyakuId()));
//                    // 会社（お客様）です。
//                    searchInfoCp.setKaishaCd(SComFomatter.convertToNull(data.getCustomerNm()));
//                    // 部署名です。
//                    searchInfoCp.setBushoNm(SComFomatter.convertToNull(data.getBusyoNm()));
//                    // 担当者名です。
//                    searchInfoCp.setTantouNm(SComFomatter.convertToNull(data.getTantoNm()));
//
//                    String renrakuNo = null;
//                    // 電話番号です。
//                    if (data.getTel() != null) {
//                        renrakuNo = SComFomatter.convertToNull(data.getTel());
//                    }
//                    // メールアドレスです。
//                    if (data.getMail() != null) {
//                        renrakuNo = SComFomatter.convertToNull(data.getMail());
//                    }
//                    // FAX番号です。
//                    if (data.getFax() != null) {
//                        renrakuNo = SComFomatter.convertToNull(data.getFax());
//                    }
//                    // ポケットベル番号です。
//                    if (data.getPokebellTel() != null) {
//                        renrakuNo = SComFomatter.convertToNull(data.getPokebellTel());
//                    }
//                    // CWK2-0297 SI4 修正終了
//                    // 連絡番号です。
//                    searchInfoCp.setTelno(renrakuNo);
//
//                }
//                delivArray.add(searchInfoCp);
//            }
//        }
//
//        for (int i = 0; i < delivArray.size(); i++) {
//            CoressShareSrchCP coressShareSrchCp = (CoressShareSrchCP) delivArray.get(i);
//
//            if (MHH.isDebug()) {
//                MHH.debug("CoressShareSrchCL return CoressShareSrchCP[" + i + "] = " + coressShareSrchCp);
//            }
//        }
//        callBack.coressShareSrchCallBack(delivArray);
//        closeActionPerformed();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] ラジオボタンの押下に応じて、顧客区分を切り替えます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0297 SI4 対応により削除。</p>
     * @param source チェックされたラジオボタン
     */
//    private void changeKokyakuKbn(Object source) {
//
//        if (source == getKojinRadioButton()) {
//            // 個人
//            reqBO.setKokyakuKbn("2");
//        } else if (source == getHoujinRadioButton()) {
//            // 法人
//            reqBO.setKokyakuKbn("1");
//        } else if (source == getBothRadioButton()) {
//            // 両方
//            reqBO.setKokyakuKbn("0");
//        }
//    }

    /**
     * <p>[概 要] ラジオボタンの押下に応じて、検索方法を切り替えます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void changeSearchMode() {
        // IV-V1-2-1 削除開始
//        // イベントを無効にします。
//        invalFlg = true;
//
//        // 上のパターンを選択した場合
//        if (comboInputRadioButton.isSelected()) {
//            // CWK2-0297 SI4 削除行
////            reqBO.setPattern(COMBO_SEARCH);
//
//            // 上部パネル内のコンポーネントを有効化します。
//            clearButton.setEnabled(true);
//            searchbuildButton.setEnabled(true);
//            areaComboBox.setEnabled(true);
//            setComboEnabled();
//
//            // 下部パネル内のコンポーネントを無効化します。
//            renrakusakinameTextField.setEnabled(false);
//            telnumTextField.setEnabled(false);
//
//            // イベントを有効にします。
//            invalFlg = false;
//
//            // 検索ボタンの活性 or 非活性を制御します。
//            setSearchButtonEnabled();
//
//            // 連絡先区分が変更されている場合です。
//            if (renrakusakiComboBox.getSelectedIndex() > 0
//                    && tmpRenrakuKbn != Integer.parseInt(renrakusakiComboBox.getSelectedCode())) {
//                // サービスセンタ以降のプルダウンを設定します。
//                setGyokakuComboBox();
//                // フロアと設備のコンボボックスを設定します。
//                setFloorEquipComboBox();
//            }
//
//            // 前回の連絡先区分をクリアします。
//            tmpRenrakuKbn = NullValueConstants.INT_NULL;
//
//        } else {
//            // CWK2-0297 SI4 削除行
////            reqBO.setPattern(DIRECT_SEARCH);
//
//            // ラジオボタン変更前の連絡先区分を取得します。
//            if (renrakusakiComboBox.getSelectedIndex() < 1) {
//                tmpRenrakuKbn = NullValueConstants.INT_NULL;
//            } else {
//                // 現在選択中の連絡先区分を設定します。
//                tmpRenrakuKbn = Integer.parseInt(renrakusakiComboBox.getSelectedCode());
//            }
//
//            // 検索ボタンの活性 or 非活性を制御します。
//            setSearchButtonEnabled();
//
//            // 上部パネル内のコンポーネントを無効化します。
//            areaComboBox.setEnabled(false);
//            eigyoComboBox.setEnabled(false);
//            scComboBox.setEnabled(false);
//            billComboBox.setEnabled(false);
//            floorComboBox.setEnabled(false);
//            equipComboBox.setEnabled(false);
//            clearButton.setEnabled(false);
//            searchbuildButton.setEnabled(false);
//
//            // 下部パネル内のコンポーネントを有効化します。
//            renrakusakinameTextField.setEnabled(true);
//            telnumTextField.setEnabled(true);
//
//        }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] コンボボックスの使用可否を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setComboEnabled() {
        // IV-V1-2-1 削除開始
//        // 支店が選択されたら県域を有効化します。
//        if (!isCombo(areaComboBox)) {
//            eigyoComboBox.setEnabled(false);
//        } else {
//            eigyoComboBox.setEnabled(true);
//        }
//        // 県域が選択されたらサービスセンタを有効化します。
//        if (!isCombo(eigyoComboBox)) {
//            scComboBox.setEnabled(false);
//        } else {
//            scComboBox.setEnabled(true);
//        }
//        // サービスセンタが選択されたらビルを有効化します。
//        if (!isCombo(scComboBox)) {
//            billComboBox.setEnabled(false);
//        } else {
//            billComboBox.setEnabled(true);
//        }
//
//        // 連絡先区分がメーカとお客様のときフロア、設備・号器を活性にします。
//        if (blInitFlg
//                || renrakusakiComboBox.getSelectedCode().equals(
//                String.valueOf(SophiaRenrakuKbnCdConstants.CUSTOMER))
//                || renrakusakiComboBox.getSelectedCode().equals(
//                        String.valueOf(SophiaRenrakuKbnCdConstants.MAKER))) {
//            // ビルが選択されたらフロアを有効化します。
//            if (!isCombo(billComboBox)) {
//                floorComboBox.setEnabled(false);
//            } else {
//                floorComboBox.setEnabled(true);
//            }
//            // フロアが選択されたら設備・号器を有効化します。
//            if (!isCombo(floorComboBox)) {
//                equipComboBox.setEnabled(false);
//            } else {
//                equipComboBox.setEnabled(true);
//            }
//        } else {
//            floorComboBox.setEnabled(false);
//            equipComboBox.setEnabled(false);
//        }
//        if (MHH.isDebug()) {
//            MHH.debug("連絡先区分：" + renrakusakiComboBox.getSelectedCode());
//        }
        // IV-V1-2-1 削除終了
        // CWK2-0146 FC 削除開始
//        // 連絡先区分がお客様（業拡）の場合、
//        // サービスセンタ、ビル、フロア、設備・号機、ビル検索、クリアは非活性にします。
//        if (!blInitFlg
//                && renrakusakiComboBox.getSelectedCode().equals(RENRAKU_KBN_CD_GYOKAKU)) {
//            scComboBox.setEnabled(false);
//            searchbuildButton.setEnabled(false);
//            clearButton.setEnabled(false);
//            if (MHH.isDebug()) {
//                MHH.debug("連絡先区分：お客様（業拡）");
//            }
//        }
        // CWK2-0146 FC 削除終了
    }

    /**
     * <p>[概 要] コンボボックスに値が設定されているかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param comboBox コンボボックス
     * @return コンボボックスが設定されているかどうか
     */
    private boolean isCombo(BaseComboBox comboBox) {

        boolean result = false;
        // IV-V1-2-1 削除開始
//        if (comboBox == null || comboBox.getItemCount() < 1
//                || !comboBox.isEnabled() || comboBox.getSelectedCode().equals("")) {
//            result = false;
//        } else {
//            result = true;
//        }
        // IV-V1-2-1 削除終了
        return result;
    }

    /**
     * <p>[概 要] 検索ボタンの活性 or 非活性を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setSearchButtonEnabled() {
        // IV-V1-2-1 削除開始
//        // 連絡先区分が選択されていない場合です。
//        if (renrakusakiComboBox.getSelectedIndex() < 1) {
//            // 連絡先区分を設定します。
//            searchButton.setEnabled(false);
//        } else {
//            // CWK2-0297 SI4 修正開始
////            // エリアが選択されているまたは検索タイプが連絡指定でない場合、検索ボタンを活性化します。
////            if (areaComboBox.getSelectedIndex() > 0 || directInputRadioButton.isSelected()) {
////                searchButton.setEnabled(true);
////            } else {
////                searchButton.setEnabled(false);
////            }
//
//            // 検索タイプが連絡先指定の場合、検索表示ボタンを活性化します。
//            if (directInputRadioButton.isSelected()) {
//                searchButton.setEnabled(true);
//            } else {
//                // 検索タイプがコンボボックス指定の場合
//
//                // 連絡先区分がサービスセンタまでを必須項目とする場合、かつ
//                // エリア、県域、ＳＣが選択されている場合
//                if (isScIndispensability()
//                        && isCombo(areaComboBox)
//                        && isCombo(eigyoComboBox)
//                        && isCombo(scComboBox)) {
//                    // 検索表示ボタンを活性化します。
//                    searchButton.setEnabled(true);
//
//                } else if (isBuilIndispensability()
//                        && isCombo(areaComboBox)
//                        && isCombo(eigyoComboBox)
//                        && isCombo(scComboBox)
//                        && isCombo(billComboBox)) {
//                    // 連絡先区分がビルまでを必須項目とする場合、かつ
//                    // エリア、県域、ＳＣ、ビルが選択されている場合
//                    // 検索表示ボタンを活性化します。
//                    searchButton.setEnabled(true);
//
//                } else if (isSetsubiIndispensability()
//                        && isCombo(areaComboBox)
//                        && isCombo(eigyoComboBox)
//                        && isCombo(scComboBox)
//                        && isCombo(billComboBox)
//                        && isCombo(floorComboBox)
//                        && isCombo(equipComboBox)) {
//                    // 連絡先区分が設備までを必須項目とする場合、かつ
//                    // エリア、県域、ＳＣ、ビル、フロア、設備が選択されている場合
//                    // 検索表示ボタンを活性化します。
//                    searchButton.setEnabled(true);
//                } else {
//                    // 検索表示ボタンを非活性にします。
//                    searchButton.setEnabled(false);
//                }
//            }
//            // CWK2-0297 SI4 修正終了
//        }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] フロアと設備のコンボボックスをクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void clearComboBox() {
        // IV-V1-2-1 削除開始
//        BaseComboBox[] cbx
//            = new BaseComboBox[] {eigyoComboBox, scComboBox, billComboBox, floorComboBox, equipComboBox};
//        for (int i = 0; i < cbx.length; i++) {
//            cbx[i].removeAllBaseComboBoxItem();
//            cbx[i].setEnabled(false);
//        }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] フロアと設備のコンボボックスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setFloorEquipComboBox() {
        // IV-V1-2-1 削除開始
//        // 検索タイプがコンボボックスの場合です。
//        if (comboInputRadioButton.isSelected()) {
//            // 連絡先区分がメーカとお客様のときフロア情報を取得します。
//            if (renrakusakiComboBox.getSelectedCode().equals(String.valueOf(SophiaRenrakuKbnCdConstants.CUSTOMER))
//                || renrakusakiComboBox.getSelectedCode().equals(String.valueOf(SophiaRenrakuKbnCdConstants.MAKER))) {
//                // ビルが選択されている場合は、ビル情報を取得します。
//                if (billComboBox.getSelectedIndex() > 0
//                        && floorComboBox.getSelectedIndex() < 1) {
//                    combAreaChangeActionPerformed(COMBOBOX_BILL);
//                } else if (floorComboBox.getSelectedIndex() > 0
//                        && equipComboBox.getSelectedIndex() < 1) {
//                    combAreaChangeActionPerformed(COMBOBOX_FLOOR);
//                } else if (equipComboBox.getSelectedIndex() > 0) {
//                    combAreaChangeActionPerformed(COMBOBOX_EQUIP);
//                }
//            } else {
//                // 連絡先区分がメーカとお客様でないときフロア、設備・号器を非活性にします。
//                // 各コンボボックスをクリアします。
//                clearFloorEquipComboBox();
//            }
//        }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] フロアと設備のコンボボックスをクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void clearFloorEquipComboBox() {
        // IV-V1-2-1 削除開始
//        BaseComboBox[] cbx = new BaseComboBox[] {floorComboBox, equipComboBox};
//        for (int i = 0; i < cbx.length; i++) {
//            cbx[i].removeAllBaseComboBoxItem();
//            cbx[i].setEnabled(false);
//        }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] サービスセンタ以降のコンボボックスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setGyokakuComboBox() {
        // IV-V1-2-1 削除開始
//        // 検索タイプがコンボボックスの場合です。
//        if (comboInputRadioButton.isSelected()) {
//            // 連絡先区分がお客様（業拡）以外のときサービスセンタ情報を取得します。
//            if (!renrakusakiComboBox.getSelectedCode().equals(String.valueOf(RENRAKU_KBN_CD_GYOKAKU))) {
//                // 県域が選択されている場合は、サービスセンタ情報を取得します。
//                if (eigyoComboBox.getSelectedIndex() > 0
//                        && scComboBox.getSelectedIndex() < 1) {
//                    combAreaChangeActionPerformed(COMBOBOX_EIGYO);
//                }
//            // CWK2-0146 FC 削除開始
////            } else {
////                // 連絡先区分がメーカとお客様でないときフロア、設備・号器を非活性にします。
////                // 各コンボボックスをクリアします。
////                clearGyokakuComboBox();
//            // CWK2-0146 FC 削除終了
//            }
//        }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] サービスセンタ以降のコンボボックスをクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0146 FC 対応により削除。</p>
     */
//    private void clearGyokakuComboBox() {
//        BaseComboBox[] cbx = new BaseComboBox[] {scComboBox, billComboBox, floorComboBox, equipComboBox};
//        for (int i = 0; i < cbx.length; i++) {
//            cbx[i].removeAllBaseComboBoxItem();
//            cbx[i].setEnabled(false);
//        }
//    }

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

        // // 行選択不可します。
        // tmpTable.setSelectionPolicy(JCTableEnum.SELECT_NONE);
        // tmpTable.setLocation(12, 130);

        // tmpTable.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
        // // カラムヘッダーを生成
        // IBaseTableRowGroup columnHeader = createTableHeader();
        // // カラムの幅を作成します。
        // int[] columnWidth = {40, 500, 320};
        // // テーブルにヘッダを追加します。
        // tmpTable.setColumnHeader(columnHeader, columnWidth);
        // // テーブルのサイズを設定します。
        // tmpTable.setSize(776, ROW_HEIGHT * MAX_DISP_ROW + HEADER_ROW_HEIGHT);
        // IV-V1-2-1 削除終了
        
        // IV-V1-2-1 変更開始
//        return tmpTable;
        return null;
        // IV-V1-2-1 変更終了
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

        // // セルスタイルです。
        // BaseCellStyle cellStyle;

        // // データ行です。
        // BaseTableRow tablerow;

        // // カラム数を指定して、行のインスタンスを作成します。
        // tablerow = new BaseTableRow(TABLE_COLUMN_SIZE);

        // for (int j = 0; j < TABLE_COLUMN_SIZE; j++) {
        //     tablerow.setHeight(HEADER_ROW_HEIGHT);

        //     // ビルの場合はヘッダを変更します。
        //     if (selBillFlg) {
        //         // ビルの場合のヘッダーです。
        //         tablerow.setValueAt(TABLE_COLUMN_HEADER_BILL[j], j);
        //     } else {
        //         // データをセットします。
        //         tablerow.setValueAt(TABLE_COLUMN_HEADER[j], j);
        //     }

        //     // セルスタイルを作成し以下設定します。
        //     cellStyle = new BaseCellStyle();

        //     // カラムヘッダセルのボーダーサイド設定します。
        //     cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_ALL);

        //     // セルの編集不可に設定します。
        //     cellStyle.setEditable(false);

        //     //  タイトルの位置を中央に設定します。
        //     cellStyle.setHorizontalAlignment(JCTableEnum.CENTER);
        //     cellStyle.setVerticalAlignment(JCTableEnum.CENTER);

        //     // スタイルをセットします。
        //      tablerow.setCellStyleAt(cellStyle, j);
        // }
        // // 作成した行をヘッダーに設定します。
        // columnHeader.addTableRow(tablerow);
        // IV-V1-2-1 削除終了
        // ヘッダーを返します。
        // IV-V1-2-1 変更開始
//        return columnHeader;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] テーブルを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void updCoressShareSrchListTable() {
        // IV-V1-2-1 削除開始
//        // 可視テーブル
//        final BaseTable viewTable;
//        // バッファテーブル
//        final BaseTable bufferTable;
//
//        if (tableList.isVisible()) {
//        // 通常テーブルが可視の場合
//            viewTable = tableList;
//            // ビルの場合はビルテーブルを設定します。
//            if (selBillFlg) {
//                bufferTable = tableListBill;
//            } else {
//                bufferTable = bufferTableList;
//            }
//        } else if (bufferTableList.isVisible()) {
//        // 通常バッファテーブルが可視の場合
//            viewTable = bufferTableList;
//            // ビルの場合はビルテーブルを設定します。
//            if (selBillFlg) {
//                bufferTable = tableListBill;
//            } else {
//                bufferTable = tableList;
//            }
//        } else if (tableListBill.isVisible()) {
//        // ビルテーブルが可視の場合
//            viewTable = tableListBill;
//            // ビルの場合はビルテーブルを設定します。
//            if (selBillFlg) {
//                bufferTable = bufferTableListBill;
//            } else {
//                bufferTable = tableList;
//            }
//        } else {
//        // ビルバッファテーブルが可視の場合
//            viewTable = bufferTableListBill;
//            // ビルの場合はビルテーブルを設定します。
//            if (selBillFlg) {
//                bufferTable = tableListBill;
//            } else {
//                bufferTable = tableList;
//            }
//        }
//
//        // チェックボックスをクリアします。
//        checkBoxList.clear();
//        // チェックボックスのカウントをクリアします。
//        checkCount = 0;
//        // チェックボックスをクリアします。
//        selectedCheckBox = null;
//
//        if (MHH.isDebug()) {
//            MHH.debug("テーブルの論理行数[" + bufferTable.getNumRows() + "]");
//        }
//
//        // メインデータのリストの数だけループ
//        // CWK2-0297 SI4 修正開始
////        int mainMaxSize = new Long(resBO.getResultCount()).intValue();
//        int mainMaxSize = 0;
//        if (srchResBO != null && srchResBO.getCoressShareSrchResDataBO() != null) {
//            mainMaxSize = srchResBO.getCoressShareSrchResDataBO().length;
//        }
//        // CWK2-0297 SI4 修正終了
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
     * <p>[概 要] テーブルの明細行を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowGroupCnt 表示情報リスト
     * @return 生成された行グループ
     */
    private BaseTableRowGroup createTableData(int rowGroupCnt) {

        // IV-V1-2-1 削除開始
//         String kaisyaNM = null;
//         String rennrakuNm = null;
//         String tantoNm = null;
//         String renrakusakiNm = null;
//         String customerNm = null;
//         String busyoNm = null;

//         // レスポンスＢＯから検索結果レコードを取得します。
//         // CWK2-0297 SI4 修正開始
//         //List detailData = resBO.getResult();
//         CoressShareSrchResDataBO[] resData = srchResBO.getCoressShareSrchResDataBO();
//         // CWK2-0297 SI4 修正終了

//         // セルスタイルです。
//         BaseCellStyle cellStyle = null;

//         // 明細行グループです。
//         BaseTableRowGroup rowGroup = null;

//         // データ行です。
//         BaseTableRow tablerow = null;

//         // 取得データです。
//         // CWK2-0297 SI4 修正開始
// //        HashMap record = null;
//         CoressShareSrchResDataBO detailData = null;
//         // CWK2-0297 SI4 修正終了

//         // 明細行グループです。
//         rowGroup = new BaseTableRowGroup(TABLE_COLUMN_SIZE, MAX_TABLE_ROW, INCREMENT_GAP);

//         // カラム数を指定して、行のインスタンスを作成します。
//         tablerow = new BaseTableRow(TABLE_COLUMN_SIZE);

//         for (int j = 0; j < TABLE_COLUMN_SIZE; j++) {

//             // 高さを決定します。
//             tablerow.setHeight(ROW_HEIGHT);

//             // １レコード分のデータを取得します。
//             // CWK2-0297 SI4 修正開始
// //            record = (HashMap)detailData.get(rowGroupCnt);
//             detailData = resData[rowGroupCnt];
//             // CWK2-0297 SI4 修正終了

//             // データをセットします。
//             if (j == 0) {
//                 // １列目だった場合チェックボックスを配置します。
//                 // チェックボックスを作成します。
//                 BaseCheckBox checkBox = new BaseCheckBox();
//                 // チェックボックスを非選択状態に設定します。
//                 checkBox.setSelected(false);
//                 // チェックボックスを透明化に設定します。
//                 checkBox.setOpaque(false);
//                 // チェックボックスにアクションを追加します。
//                 checkBox.addItemListener(new ItemListener() {
//                     public void itemStateChanged(ItemEvent e) {
//                         changeCheckCount(e);
//                     }
//                 });
//                 // サイズを設定します。
//                 checkBox.setSize(20, 15);
//                 // チェックボックスをリストに格納します。
//                 checkBoxList.add(checkBox);
//                 // チェックボックスをアイテムに設置します。
//                 tablerow.setValueAt(checkBox, j);
//             } else if (j == 1) {
//                 // CWK2-0297 SI4 修正開始
// //                // データをセルにセットします。
// //                kaisyaNM = SComFomatter.n2FullDisp(record.get(SupaheadSearchListGetResBO.KAISYA_NM));
// //                rennrakuNm = SComFomatter.n2FullDisp(record.get(SupaheadSearchListGetResBO.RENRAKU_NM));
// //                tantoNm = SComFomatter.n2FullDisp(record.get(SupaheadSearchListGetResBO.TANTO_NM));
// //                customerNm = SComFomatter.n2FullDisp(record.get(SupaheadSearchListGetResBO.CUSTOMER_NM));
// //                busyoNm = SComFomatter.n2FullDisp(record.get(SupaheadSearchListGetResBO.BUSYO_NM));
// //
// //                // NTT、お客様、電力会社、調達先、その他の場合
// //                if (Integer.parseInt(reqBO.getRenrakuKbn()) == SophiaRenrakuKbnCdConstants.NTTFFE_ORGANIZATION
// //                        || Integer.parseInt(reqBO.getRenrakuKbn()) == SophiaRenrakuKbnCdConstants.CUSTOMER
// //                        || Integer.parseInt(reqBO.getRenrakuKbn()) == SophiaRenrakuKbnCdConstants.EPC
// //                        || Integer.parseInt(reqBO.getRenrakuKbn()) == SophiaRenrakuKbnCdConstants.SUPPLIER
// //                        || Integer.parseInt(reqBO.getRenrakuKbn()) == SophiaRenrakuKbnCdConstants.OTHER) {
// //
// //                    renrakusakiNm = kaisyaNM  + "\n" + rennrakuNm + "\n" + tantoNm;
// //                }
// //                // メーカの場合
// //                if (Integer.parseInt(reqBO.getRenrakuKbn()) == SophiaRenrakuKbnCdConstants.MAKER) {
// //                    renrakusakiNm = kaisyaNM + "\n" + rennrakuNm;
// //                }
// //
// //                // ビルの場合
// //                if (Integer.parseInt(reqBO.getRenrakuKbn()) == SophiaRenrakuKbnCdConstants.BILL) {
// //                    if (record.get(SupaheadSearchListGetResBO.BILL_NM) != null) {
// //                        renrakusakiNm = (String)record.get(SupaheadSearchListGetResBO.BILL_NM);
// //                    }
// //                }
// //                // お客様（業拡）の場合
// //                if (reqBO.getRenrakuKbn().equals(RENRAKU_KBN_CD_GYOKAKU)) {
// //                    renrakusakiNm = customerNm + "\n" + busyoNm + "\n" + tantoNm;
// //                }
// //
// //                tablerow.setValueAt(renrakusakiNm, j);

//                 // データをセルにセットします。
//                 kaisyaNM = SComFomatter.n2FullDisp(detailData.getKaisyaNm());     // 会社名
//                 rennrakuNm = SComFomatter.n2FullDisp(detailData.getRenrakuNm());  // 連絡先
//                 tantoNm = SComFomatter.n2FullDisp(detailData.getTantoNm());       // 担当者名
//                 customerNm = SComFomatter.n2FullDisp(detailData.getCustomerNm()); // 会社（お客様）
//                 busyoNm = SComFomatter.n2FullDisp(detailData.getBusyoNm());       // 部署名

//                 // NTT、お客様、電力会社、調達先、その他の場合
//                 if (srchReqBO.getRenrakuKbn() == SophiaRenrakuKbnCdConstants.NTTFFE_ORGANIZATION
//                         || srchReqBO.getRenrakuKbn() == SophiaRenrakuKbnCdConstants.CUSTOMER
//                         || srchReqBO.getRenrakuKbn() == SophiaRenrakuKbnCdConstants.EPC
//                         || srchReqBO.getRenrakuKbn() == SophiaRenrakuKbnCdConstants.SUPPLIER
//                         || srchReqBO.getRenrakuKbn() == SophiaRenrakuKbnCdConstants.OTHER) {

//                     renrakusakiNm = kaisyaNM  + "\n" + rennrakuNm + "\n" + tantoNm;
//                 }
//                 // メーカの場合
//                 if (srchReqBO.getRenrakuKbn() == SophiaRenrakuKbnCdConstants.MAKER) {
//                     renrakusakiNm = kaisyaNM + "\n" + rennrakuNm;
//                 }

//                 // ビルの場合
//                 if (srchReqBO.getRenrakuKbn() == SophiaRenrakuKbnCdConstants.BILL) {
//                     if (detailData.getBillNm() != null) {
//                         renrakusakiNm = (detailData.getBillNm());
//                     }
//                 }
//                 // お客様（業拡）の場合
//                 if (srchReqBO.getRenrakuKbn() == RENRAKU_KBN_CD_GYOKAKU) {
//                     renrakusakiNm = customerNm + "\n" + busyoNm + "\n" + tantoNm;
//                 }

//                 tablerow.setValueAt(renrakusakiNm, j);
//                 // CWK2-0297 SI4 修正終了
//             } else if (j == 2) {
//                 // CWK2-0297 SI4 修正開始
// //                String telNum = null;
// //                // NTT、お客様、電力会社、調達先、その他の場合
// //                if (Integer.parseInt(reqBO.getRenrakuKbn()) == SophiaRenrakuKbnCdConstants.NTTFFE_ORGANIZATION
// //                        || Integer.parseInt(reqBO.getRenrakuKbn()) == SophiaRenrakuKbnCdConstants.CUSTOMER
// //                        || Integer.parseInt(reqBO.getRenrakuKbn()) == SophiaRenrakuKbnCdConstants.EPC
// //                        || Integer.parseInt(reqBO.getRenrakuKbn()) == SophiaRenrakuKbnCdConstants.SUPPLIER
// //                        || Integer.parseInt(reqBO.getRenrakuKbn()) == SophiaRenrakuKbnCdConstants.OTHER) {
// //
// //                    if (record.get(SupaheadSearchListGetResBO.TELNO) != null) {
// //                        telNum = (String)record.get(SupaheadSearchListGetResBO.TELNO);
// //                    }
// //                    telNum = SComFomatter.n2HalfDisp(telNum);
// //                }
// //                // メーカの場合
// //                if (Integer.parseInt(reqBO.getRenrakuKbn()) == SophiaRenrakuKbnCdConstants.MAKER) {
// //                    if (record.get(SupaheadSearchListGetResBO.TELNO) != null) {
// //                        telNum = (String)record.get(SupaheadSearchListGetResBO.TELNO);
// //                    }
// //                }
// //                // ビルの場合
// //                if (Integer.parseInt(reqBO.getRenrakuKbn()) == SophiaRenrakuKbnCdConstants.BILL) {
// //                    if (record.get(SupaheadSearchListGetResBO.RENRAKU_TEL) != null) {
// //                        telNum = (String)record.get(SupaheadSearchListGetResBO.RENRAKU_TEL);
// //                    }
// //                }
// //                // お客様（業拡）の場合
// //                if (reqBO.getRenrakuKbn().equals(RENRAKU_KBN_CD_GYOKAKU)) {
// //                    if (record.get(SupaheadSearchListGetResBO.TELNO) != null) {
// //                        telNum = (String)record.get(SupaheadSearchListGetResBO.TELNO);
// //                    }
// //                }
// //                // メールアドレスです。
// //                if (record.get(SupaheadSearchListGetResBO.MAIL) != null) {
// //                    telNum = (String)record.get(SupaheadSearchListGetResBO.MAIL);
// //                }
// //                // FAX番号です。
// //                if (record.get(SupaheadSearchListGetResBO.FAX_TEL) != null) {
// //                    telNum = (String)record.get(SupaheadSearchListGetResBO.FAX_TEL);
// //                }
// //                // ポケットベル番号です。
// //                if (record.get(SupaheadSearchListGetResBO.POKEBELL_TEL) != null) {
// //                    telNum = (String)record.get(SupaheadSearchListGetResBO.POKEBELL_TEL);
// //                }
// //
// //                // 取得できない場合ハイフン。
// //                telNum = SComFomatter.n2HalfDisp(telNum);
// //
// //                tablerow.setValueAt(telNum, j);

//                 String telNum = null;
//                 // NTT、お客様、電力会社、調達先、その他の場合
//                 if (srchReqBO.getRenrakuKbn() == SophiaRenrakuKbnCdConstants.NTTFFE_ORGANIZATION
//                         || srchReqBO.getRenrakuKbn() == SophiaRenrakuKbnCdConstants.CUSTOMER
//                         || srchReqBO.getRenrakuKbn() == SophiaRenrakuKbnCdConstants.EPC
//                         || srchReqBO.getRenrakuKbn() == SophiaRenrakuKbnCdConstants.SUPPLIER
//                         || srchReqBO.getRenrakuKbn() == SophiaRenrakuKbnCdConstants.OTHER) {

//                     if (detailData.getTel() != null) {
//                         telNum = detailData.getTel();
//                     }
//                 }
//                 // メーカの場合
//                 if (srchReqBO.getRenrakuKbn() == SophiaRenrakuKbnCdConstants.MAKER) {
//                     if (detailData.getTel() != null) {
//                         telNum = detailData.getTel();
//                     }
//                 }
//                 // ビルの場合
//                 if (srchReqBO.getRenrakuKbn() == SophiaRenrakuKbnCdConstants.BILL) {
//                     if (detailData.getRenrakuTel() != null) {
//                         telNum = detailData.getRenrakuTel();
//                     }
//                 }
//                 // お客様（業拡）の場合
//                 if (srchReqBO.getRenrakuKbn() == RENRAKU_KBN_CD_GYOKAKU) {
//                     if (detailData.getTel() != null) {
//                         telNum = detailData.getTel();
//                     }
//                 }
//                 // メールアドレスです。
//                 if (detailData.getMail() != null) {
//                     telNum = detailData.getMail();
//                 }
//                 // FAX番号です。
//                 if (detailData.getFax() != null) {
//                     telNum = detailData.getFax();
//                 }
//                 // ポケットベル番号です。
//                 if (detailData.getPokebellTel() != null) {
//                     telNum = detailData.getPokebellTel();
//                 }

//                 // 取得できない場合ハイフン。
//                 telNum = SComFomatter.n2HalfDisp(telNum);

//                 tablerow.setValueAt(telNum, j);
//                 // CWK2-0297 SI4 修正終了
//             }
//             // セルスタイルを作成し以下設定します。
//             cellStyle = new BaseCellStyle();

//             // ボーダーサイド設定します。
//             cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_ALL);

//             // セルの編集可不可設定します。
//             if (j == 0) {
//                 // チェックボックスの場合はセルの編集を可能にします。
//                 cellStyle.setEditable(true);

//             } else {
//                 // チェックボックス以外の場合はセルの編集を不可にします。
//                 cellStyle.setEditable(false);
//             }

//             // セル内のレイアウトです。
//             if (j == 0) {
//                 // 選択の場合
//                 // 水平位置を中央に設定します。
//                 cellStyle.setHorizontalAlignment(BaseLabel.CENTER);

//             } else {

//                 // 水平位置を左に設定します。
//                 cellStyle.setHorizontalAlignment(BaseLabel.LEFT);
//             }
//             // 垂直位置を中央に設定します。
//             cellStyle.setVerticalAlignment(BaseLabel.CENTER);

//             // セルの編集可不可設定
//             if (j == 0) {
//                 // チェックボックスの場合はセルの編集を可能にする
//                 cellStyle.setEditable(true);
//             } else {
//                 // チェックボックス以外の場合はセルの編集を不可にする
//                 cellStyle.setEditable(false);
//             }

//             // スタイルをセットします。
//             tablerow.setCellStyleAt(cellStyle, j);
//         }
//         rowGroup.addTableRow(tablerow);
        // IV-V1-2-1 削除終了

        // IV-V1-2-1 変更開始
//        // 行グループを返却します。
//        return rowGroup;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] チェックボックス選択個数を更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e イベント
     */
    private void changeCheckCount(ItemEvent e) {
        // IV-V1-2-1 削除開始
//        // チェックボックス選択区分の判定です。
//        if (e.getStateChange() == ItemEvent.SELECTED) {
//            if (selectedCheckBox == null) {
//                // 現在チェックボックスを選択チェックボックスに設定します。
//                selectedCheckBox = (BaseCheckBox)e.getItemSelectable();
//                // 選択の場合
//                checkCount++;
//            } else {
//                // 他のチェックボックスが選択されている場合は、クリアします。
//                BaseCheckBox checkbox = selectedCheckBox;
//                checkbox.setSelected(false);
//                // 現在チェックボックスを選択チェックボックスに設定します。
//                selectedCheckBox = (BaseCheckBox)e.getItemSelectable();
//                // 選択の場合
//                checkCount++;
//            }
//        } else {
//            if (selectedCheckBox != null
//                    && selectedCheckBox == (BaseCheckBox)e.getItemSelectable()) {
//                selectedCheckBox = null;
//                // 非選択の場合
//                checkCount--;
//            }
//        }
//
//        // ボタン制御を行います。
//        if (checkCount == 1) {
//            getDecisionButton().setEnabled(true);
//        } else {
//            getDecisionButton().setEnabled(false);
//        }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] サーバからのメッセージ受信通知を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message メッセージ。
     */
    public void receiveMessage(ICsMessage message) {
        // IV-V1-2-1 削除開始
//        if (message != null && message.getMessageId().equals(MESSAGE_ID)) {
//
//            // CWK2-0297 SI4 修正開始
////            int initFlg = reqBO.getInitFlg();
////            if (initFlg == 0) {
//            // 処理区分が「初期表示」
//            if (PROCESS_KBN_INIT == processKbn) {
//            // CWK2-0297 SI4 修正終了
//
//                // CWK2-0297 SI4 削除開始
////                if (message instanceof SupaheadSearchInitBO) {
////                    //初期画面でエラーが起きた場合終了
////                    return;
////                }
////                // 画面の初期表示します。
//                // CWK2-0297 SI4 削除終了
//
//                // CWK2-0297 SI4 修正開始
////                resBO = (SupaheadSearchListGetResBO) message;
////                if (resBO.isProcessResultError()) {
////
////                    if (resBO.getProcessResult().equals(
////                            ProcessResultConstants.ERROR)
////                            || resBO.getProcessResult().equals(
////                                    SupaheadSearchListGetResBO.RESULT_NO_AREA_DATA)) {
////                        return;
////                    }
////                }
//                resBO = (CoressShareSrchKeyGetResBO) message;
//                if (resBO.isProcessResultError()) {
//                    return;
//                }
//                // CWK2-0297 SI4 修正終了
//
//                // 初期処理です。
//                initDisplay();
//                // 画面表示します。
//                doDisplay(reqBO.getSrchType());
//                // 初期フラグをfalseにします。
//                blInitFlg = false;
//
//            // CWK2-0297 SI4 修正開始
////            } else if (initFlg == 1) {
//            // 処理区分が「コンボ情報取得」
//            } else if (PROCESS_KBN_COMBO == processKbn) {
//            // CWK2-0297 SI4 修正終了
//
//                // CWK2-0297 SI4 修正開始
////                resBO = (SupaheadSearchListGetResBO) message;
////                if (resBO.isProcessResultError()) {
////
////                    if (resBO.getProcessResult().equals(
////                            ProcessResultConstants.ERROR)
////                            || resBO.getProcessResult().equals(
////                                    SupaheadSearchListGetResBO.RESULT_NO_AREA_DATA)) {
////                        return;
////                    }
////                }
//
//                resBO = (CoressShareSrchKeyGetResBO) message;
//                if (resBO.isProcessResultError()) {
//                    return;
//                }
//                // CWK2-0297 SI4 修正終了
//
//                // 画面表示します。
//                doDisplay(reqBO.getSrchType());
//
//            // CWK2-0297 SI4 修正開始
////            } else if (initFlg == 2) {
////
////                resBO = (SupaheadSearchListGetResBO) message;
////
////                if (resBO.isProcessResultError()) {
////
////                    if (resBO.getProcessResult().equals(
////                            ProcessResultConstants.ERROR)
////                            || resBO.getProcessResult().equals(
////                                    SupaheadSearchListGetResBO.RESULT_NO_AREA_DATA)) {
////                        return;
////                    }
////                }
////                // テーブルを更新します。
////                updCoressShareSrchListTable();
//
//            // 処理区分が「一覧情報取得」
//            } else if (PROCESS_KBN_LIST == processKbn) {
//
//                srchResBO = (CoressShareSrchResBO) message;
//
//                if (srchResBO.isProcessResultError()) {
//                    return;
//                }
//                // テーブルを更新します。
//                updCoressShareSrchListTable();
//            // CWK2-0297 SI4 修正終了
//            }
//        }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 画面初期表示処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initDisplay() {
        // IV-V1-2-1 削除開始
//        // イベントを無効にします。
//        invalFlg = true;
//        String selCode = "";
//
//        // 連絡先区分コンボボックスです。
//        // CWK2-0297 SI4 修正開始
////        setComboboxList(renrakusakiComboBox, resBO.getRenrakuKbnList(),
////                SupaheadSearchListGetResBO.CODE_PROP1,
////                SupaheadSearchListGetResBO.CODE_PROP3, selCode);
////        BaseComboBoxItem item = new BaseComboBoxItem(RENRAKU_KBN_NM_GYOKAKU, RENRAKU_KBN_CD_GYOKAKU);
//        setComboboxList(renrakusakiComboBox, resBO.getRenrakuKbnList(),
//                CoressShareSrchKeyGetResBO.CODE_PROP1,
//                CoressShareSrchKeyGetResBO.CODE_PROP3, selCode);
//        BaseComboBoxItem item = new BaseComboBoxItem(
//                RENRAKU_KBN_NM_GYOKAKU, String.valueOf(RENRAKU_KBN_CD_GYOKAKU));
//        // CWK2-0297 SI4 修正終了
//        renrakusakiComboBox.addBaseComboBoxItem(item);
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 画面表示を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param srchType 検索種別
     */
    private void doDisplay(String srchType) {
        // IV-V1-2-1 削除開始
//        // 連絡先コンボボックスで選択されているコードです。
//        String rerakuComboSelectedCode = getRenrakusakiComboBox().getSelectedCode();
//
//        // 検索種別です。
//        String sitenFlg = srchType.substring(0, 1);
//        String eigyoFlg = srchType.substring(1, 2);
//        String scFlg = srchType.substring(2, 3);
//        String billFlg = srchType.substring(3, 4);
//        String floorFlg = srchType.substring(4, 5);
//        String setubiFlg = srchType.substring(5, 6);
//
//        // イベントを無効にします。
//        invalFlg = true;
//        String selCode = "";
//
//        // エリアコンボボックスです。
//        // CWK2-0297 SI4 修正開始
////        if (!sitenFlg.equals(SupaheadSearchListGetReqBO.SEARCH_TYPE_0)) {
//        if (!sitenFlg.equals(CoressShareSrchKeyGetReqBO.SEARCH_TYPE_0)) {
//        // CWK2-0297 SI4 修正終了
//            selCode = "";
//            if (reqBO.getSitenCd() != NullValueConstants.INT_NULL) {
//                selCode = Integer.toString(reqBO.getSitenCd());
//            }
//            // CWK2-0297 SI4 修正開始
////            setComboboxList(areaComboBox, resBO.getSiteList(),
////                    SupaheadSearchListGetResBO.SITEN_NM,
////                    SupaheadSearchListGetResBO.SITEN_CD, selCode);
//            setComboboxList(areaComboBox, resBO.getSiteList(),
//                    CoressShareSrchKeyGetResBO.SITEN_NM,
//                    CoressShareSrchKeyGetResBO.SITEN_CD, selCode);
//            // CWK2-0297 SI4 修正終了
//            areaCmbList = resBO.getSiteList();
//        }
//
//        // 県域コンボボックスです。
//        //CWK2-0004MA 修正開始
//        //// CWK2-0297 SI4 修正開始
//        ////if (!eigyoFlg.equals(SupaheadSearchListGetReqBO.SEARCH_TYPE_0)) {
//        //if (!eigyoFlg.equals(CoressShareSrchKeyGetReqBO.SEARCH_TYPE_0)) {
//        //// CWK2-0297 SI4 修正終了
//        if (!eigyoFlg.equals(CoressShareSrchKeyGetReqBO.SEARCH_TYPE_0)
//                && areaComboBox.getSelectedIndex() > 0) {
//        //CWK2-0004MA 修正終了
//
//            selCode = "";
//            if (reqBO.getEigyoCd() != NullValueConstants.INT_NULL) {
//                selCode = Integer.toString(reqBO.getEigyoCd());
//            }
//            // CWK2-0297 SI4 修正開始
////            setComboboxList(eigyoComboBox, resBO.getEigyoList(),
////                    SupaheadSearchListGetResBO.EIGYO_NM,
////                    SupaheadSearchListGetResBO.EIGYO_CD, selCode);
//            setComboboxList(eigyoComboBox, resBO.getEigyoList(),
//                    CoressShareSrchKeyGetResBO.EIGYO_NM,
//                    CoressShareSrchKeyGetResBO.EIGYO_CD, selCode);
//            // CWK2-0297 SI4 修正終了
//        }
//
//        // CWK2-0297 SI4 削除開始
////        // 検索ボタンの活性 or 非活性を制御します。
////        setSearchButtonEnabled();
//        // CWK2-0297 SI4 削除終了
//
//        // CWK2-0146 FC 削除開始
////        // お客様（業拡）の場合はサービスセンタ以後のコンボボックスを無効します。
////        if (!blInitFlg
////                && rerakuComboSelectedCode.equals(RENRAKU_KBN_CD_GYOKAKU)) {
////            setComboEnabled();
////            invalFlg = false;
////            return;
////        }
//        // CWK2-0146 FC 削除終了
//
//        // サービスセンタコンボボックスです。
//        //CWK2-0004MA 修正開始
//        //// CWK2-0297 SI4 修正開始
//        ////if (!scFlg.equals(SupaheadSearchListGetReqBO.SEARCH_TYPE_0)) {
//        //if (!scFlg.equals(CoressShareSrchKeyGetReqBO.SEARCH_TYPE_0)) {
//        //// CWK2-0297 SI4 修正終了
//        if (!scFlg.equals(CoressShareSrchKeyGetReqBO.SEARCH_TYPE_0)
//                && eigyoComboBox.getSelectedIndex() > 0) {
//        //CWK2-0004MA 修正終了
//            selCode = "";
//            if (reqBO.getScCd() != NullValueConstants.INT_NULL) {
//                selCode = Integer.toString(reqBO.getScCd());
//            }
//            // CWK2-0297 SI4 修正開始
////            setComboboxList(scComboBox, resBO.getScList(),
////                    SupaheadSearchListGetResBO.SC_NM,
////                    SupaheadSearchListGetResBO.SC_CD,
////                    selCode);
//            setComboboxList(scComboBox, resBO.getScList(),
//                    CoressShareSrchKeyGetResBO.SC_NM,
//                    CoressShareSrchKeyGetResBO.SC_CD,
//                    selCode);
//            // CWK2-0297 SI4 修正終了
//        }
//
//        // ビルコンボボックスです。
//        //CWK2-0004MA 修正開始
//        //// CWK2-0297 SI4 修正開始
//        ////if (!billFlg.equals(SupaheadSearchListGetReqBO.SEARCH_TYPE_0)) {
//        //if (!billFlg.equals(CoressShareSrchKeyGetReqBO.SEARCH_TYPE_0)) {
//        //// CWK2-0297 SI4 修正終了
//        if (!billFlg.equals(CoressShareSrchKeyGetReqBO.SEARCH_TYPE_0)
//                && scComboBox.getSelectedIndex() > 0) {
//        //CWK2-0004MA 修正終了
//            selCode = "";
//            if (reqBO.getBillId() != null) {
//                selCode = reqBO.getBillId();
//            }
//            // CWK2-0297 SI4 修正開始
////            setComboboxList(billComboBox, resBO.getBillList(),
////                    SupaheadSearchListGetResBO.BILL_NM,
////                    SupaheadSearchListGetResBO.BILL_ID, selCode);
//            setComboboxList(billComboBox, resBO.getBillList(),
//                    CoressShareSrchKeyGetResBO.BILL_NM,
//                    CoressShareSrchKeyGetResBO.BILL_ID, selCode);
//            // CWK2-0297 SI4 修正終了
//        }
//
//        // CWK2-0297 SI4 修正開始
////        // メーカ、お客さま以外はビル以後のコンボボックスを無効します。
////        if (!blInitFlg
////                && !rerakuComboSelectedCode.equals(Integer.toString(SophiaRenrakuKbnCdConstants.MAKER))
////                && !rerakuComboSelectedCode.equals(Integer.toString(SophiaRenrakuKbnCdConstants.CUSTOMER))) {
////            setComboEnabled();
////            invalFlg = false;
////            return;
////        }
////
////        // フロアコンボボックスです。
////        if (!floorFlg.equals(SupaheadSearchListGetReqBO.SEARCH_TYPE_0)) {
////            selCode = "";
////            if (reqBO.getFloorCd() != NullValueConstants.INT_NULL) {
////                selCode = Integer.toString(reqBO.getFloorCd());
////            }
////            setComboboxList(floorComboBox, resBO.getFloorList(),
////                    SupaheadSearchListGetResBO.FLOOR_NM,
////                    SupaheadSearchListGetResBO.FLOOR_CD, selCode);
////        }
////
////        // 設備・号器コンボボックスです。
////        if (!setubiFlg.equals(SupaheadSearchListGetReqBO.SEARCH_TYPE_0)) {
////            selCode = "";
////            if (reqBO.getSetubigouki() != null) {
////                selCode = reqBO.getSetubigouki().trim();
////            }
////            setComboboxList(equipComboBox, resBO.getSetubiResultList(),
////                    SupaheadSearchListGetResBO.SOTI_NAME1,
////                    SupaheadSearchListGetResBO.SOTI_ID, selCode);
////        }
//
//        // 初期表示時、メーカ、お客様の場合のみフロアコンボ、設備・号器コンボを設定します。
//        if (blInitFlg
//                || rerakuComboSelectedCode.equals(Integer.toString(SophiaRenrakuKbnCdConstants.MAKER))
//                || rerakuComboSelectedCode.equals(Integer.toString(SophiaRenrakuKbnCdConstants.CUSTOMER))) {
//            // フロアコンボボックスです。
//            //CWK2-0004MA 修正開始
//            //if (!floorFlg.equals(CoressShareSrchKeyGetReqBO.SEARCH_TYPE_0)) {
//            if (!floorFlg.equals(CoressShareSrchKeyGetReqBO.SEARCH_TYPE_0)
//                    && billComboBox.getSelectedIndex() > 0) {
//            //CWK2-0004MA 修正終了
//                selCode = "";
//                if (reqBO.getFloorCd() != NullValueConstants.INT_NULL) {
//                    selCode = Integer.toString(reqBO.getFloorCd());
//                }
//                setComboboxList(floorComboBox, resBO.getFloorList(),
//                        CoressShareSrchKeyGetResBO.FLOOR_NM,
//                        CoressShareSrchKeyGetResBO.FLOOR_CD, selCode);
//            }
//
//            // 設備・号器コンボボックスです。
//            //CWK2-0004MA 修正開始
//            //if (!setubiFlg.equals(CoressShareSrchKeyGetReqBO.SEARCH_TYPE_0)) {
//            if (!setubiFlg.equals(CoressShareSrchKeyGetReqBO.SEARCH_TYPE_0)
//                    && floorComboBox.getSelectedIndex() > 0) {
//            //CWK2-0004MA 修正終了
//                selCode = "";
//                if (reqBO.getSetubigouki() != null) {
//                    selCode = reqBO.getSetubigouki().trim();
//                }
//                setComboboxList(equipComboBox, resBO.getSetubiResultList(),
//                        CoressShareSrchKeyGetResBO.SOTI_NAME1,
//                        CoressShareSrchKeyGetResBO.SOTI_ID, selCode);
//            }
//        }
//        // CWK2-0297 SI4 修正終了
//
//        setComboEnabled();
//        invalFlg = false;
//
//        // CWK2-0297 SI4 追加開始
//        // 検索ボタンの活性 or 非活性を制御します。
//        setSearchButtonEnabled();
//        // CWK2-0297 SI4 追加終了
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] コンボボックスの選択肢リストを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param comboBox コンボボックス
     * @param dataList データリスト
     * @param keyView 表示内容キー
     * @param keyCode コードキー
     * @param selCode 選択状態
     */
    private void setComboboxList(BaseComboBox comboBox, List dataList,
            String keyView, String keyCode, String selCode) {
        // IV-V1-2-1 削除開始
//        setComboboxList(comboBox, dataList, keyView, keyCode, selCode, null);
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] コンボボックスの選択肢リストを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param comboBox コンボボックス
     * @param dataList データリスト
     * @param keyView 表示内容キー
     * @param keyCode コードキー
     * @param selCode 選択状態
     * @param addCode 付加情報
     */
    private void setComboboxList(BaseComboBox comboBox, List dataList,
            String keyView, String keyCode, String selCode, String addCode) {
        // IV-V1-2-1 削除開始
//        // 一旦すべて削除します。
//        comboBox.setEnabled(true);
//        comboBox.removeAllItems();
//
//        // 空の要素を追加します。
//        BaseComboBoxItem empty = new BaseComboBoxItem("");
//        comboBox.addBaseComboBoxItem(empty);
//
//        int idx = 0;
//        if (dataList != null) {
//            for (int i = 0; i < dataList.size(); i++) {
//                Map row = (Map) dataList.get(i);
//                String code = null;
//                if (row.get(keyCode) != null) {
//                    code = row.get(keyCode).toString();
//                }
//                String view = null;
//                if (row.get(keyView) != null) {
//                    view = row.get(keyView).toString();
//                }
//
//                // 選択状態を判断します。
//                if (idx == 0 && selCode != null && code != null
//                        && (selCode.trim()).equals(code.trim())) {
//                    idx = i + 1;
//                }
//
//                // 付加情報をコードに追加します。
//                String addStr = "";
//                if (addCode != null) {
//                    if (row.get(addCode) != null) {
//                        addStr = row.get(addCode).toString();
//                    }
//                }
//                if (code != null) {
//                    code = addStr + code;
//                }
//
//                if (MHH.isDebug()) {
//                    MHH.debug("code=" + code + ",view=" + view);
//                }
//
//                BaseComboBoxItem item = new BaseComboBoxItem(view, code);
//                comboBox.addBaseComboBoxItem(item);
//
//            }
//        }
//        comboBox.setSelectedIndex(idx);
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 画面間パラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParameter 画面間パラメータ
     */
    public void receiveParameter(Object newParameter) {
        // IV-V1-2-1 削除開始
//        receiveParameter(null, newParameter);
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 画面間パラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame 親画面
     * @param newParameter 画面間パラメータ
     */
    public void receiveParameter(AbstractFrame newParentFrame, Object newParameter) {
        // IV-V1-2-1 削除開始
//        // 画面間パラメータを格納します。
//        parentFrame = newParentFrame;
//
//        // 親画面を触れなくします。
//        if (parentFrame != null) {
//            parentFrame.setEnabled(false);
//        }
//
//        cp = (CoressShareSrchCP) newParameter;
//
//        if (MHH.isDebug()) {
//            MHH.debug("画面間パラメータ => 対応先検索:" + cp.toString());
//        }
//
//        // 東西ＯＰＣ識別コードを格納します。
//        if (cp.getOpcSbtCd() != NullValueConstants.INT_NULL) {
//            opcSbtCd = cp.getOpcSbtCd();
//        } else {
//            // 端末共通情報オブジェクト
//            ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
//            opcSbtCd = Integer.parseInt(clientInfo.getConnOpcKbn());
//        }
//
//        // 情報表示処理実行します。
//        getInitData();
        // IV-V1-2-1 削除終了

    }

    /**
     * <p>[概 要] 初期データ取得を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */

    private void getInitData() {
        // IV-V1-2-1 削除開始
//        // CWK2-0297 SI4 追加開始
//        // 処理区分に「初期表示」をセットします。
//        processKbn = PROCESS_KBN_INIT;
//        // CWK2-0297 SI4 追加終了
//
//        // リクエストBOを作成します。
//        // CWK2-0297 SI4 修正開始
////        reqBO = new SupaheadSearchListGetReqBO();
//        reqBO = new CoressShareSrchKeyGetReqBO();
//        // CWK2-0297 SI4 修正終了
//
//        // メッセージIDをセットします。
//        reqBO.setMessageId(MESSAGE_ID);
//
//        // 端末共通情報オブジェクト
//        ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
//
//        // 東西ＯＰＣ識別ＣＤをセットします。
//        reqBO.setOpcSbtCd(opcSbtCd);
//
//        // 東西ＯＰＣ識別ＣＤをセットします。
//        if (clientInfo.isAllAreasClient()) {
//            reqBO.setOpssbtCd(NullValueConstants.INT_NULL);
//        } else {
//            reqBO.setOpssbtCd(opcSbtCd);
//        }
//
//        // 処理区分をセットします。
//        reqBO.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_1);
//
//        // 送信元機能名をセットします。
//        reqBO.setSenderFunctionId(FUNCTION_ID);
//        reqBO.setSenderFunctionName(FUNCTION_NAME);
//
//        // 初期データのセットします。
//        String srchType = getInitSrchType(reqBO, cp);
//        reqBO.setSrchType(srchType);
//
//        reqBO.setInitFlg(0);
//        // CWK2-0297 SI4 削除開始
////        // 顧客区分 デフォルト（両方：０）
////        reqBO.setKokyakuKbn("0");
////        // パターン デフォルト（上：１）
////        reqBO.setPattern(COMBO_SEARCH);
//        // CWK2-0297 SI4 削除終了
//        // 下部パネル内のコンポーネントを無効化します。
//        getRenrakusakinameTextField().setEnabled(false);
//        getTelnumTextField().setEnabled(false);
//        // 初期表示処理を非同期で行うスレッド
//        SComEventThread thrd = new SComEventThread(this, reqBO);
//        thrd.start();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 検索タイプを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req リクエスト
     * @param newCp 画面間パラメータです
     * @return 検索タイプ
     */
    // CWK2-0297 SI4 修正開始
//    private String getInitSrchType(SupaheadSearchListGetReqBO req, CoressShareSrchCP newCp) {
    private String getInitSrchType(CoressShareSrchKeyGetReqBO req, CoressShareSrchCP newCp) {
    // CWK2-0297 SI4 修正終了
        // IV-V1-2-1 削除開始
//         // 検索フラグです。
//         String[] srchFlg = {"", "", "", "", "", "", "", "", ""};
//         String srchType = "";
//         for (int i = 0; i < srchFlg.length; i++) {
//             // CWK2-0297 SI4 修正開始
// //            srchFlg[i] = SupaheadSearchListGetReqBO.SEARCH_TYPE_0;
//             srchFlg[i] = CoressShareSrchKeyGetReqBO.SEARCH_TYPE_0;
//             // CWK2-0297 SI4 修正終了
//         }

//         // ブロック支店CDです。
//         int wkInt = newCp.getSitenCd();
//         req.setSitenCd(wkInt);
//         // CWK2-0297 SI4 修正開始
// //        srchFlg[0] = SupaheadSearchListGetReqBO.SEARCH_TYPE_1;
// //        if (wkInt != NullValueConstants.INT_NULL) {
// //            srchFlg[1] = SupaheadSearchListGetReqBO.SEARCH_TYPE_1;
// //        }
//         srchFlg[0] = CoressShareSrchKeyGetReqBO.SEARCH_TYPE_1;
//         if (wkInt != NullValueConstants.INT_NULL) {
//             srchFlg[1] = CoressShareSrchKeyGetReqBO.SEARCH_TYPE_1;
//         }
//         // CWK2-0297 SI4 修正終了

//         // 県域支店CDです。
//         wkInt = newCp.getEigyoCd();
//         if (wkInt != NullValueConstants.INT_NULL) {
//             req.setEigyoCd(wkInt);
//             // CWK2-0297 SI4 修正開始
// //            srchFlg[2] = SupaheadSearchListGetReqBO.SEARCH_TYPE_1;
//             srchFlg[2] = CoressShareSrchKeyGetReqBO.SEARCH_TYPE_1;
//             // CWK2-0297 SI4 修正終了
//         }

//         // サービスセンタCDです。
//         wkInt = newCp.getScCd();
//         if (wkInt != NullValueConstants.INT_NULL) {
//             req.setScCd(wkInt);
//             // CWK2-0297 SI4 修正開始
// //            srchFlg[3] = SupaheadSearchListGetReqBO.SEARCH_TYPE_1;
//             srchFlg[3] = CoressShareSrchKeyGetReqBO.SEARCH_TYPE_1;
//             // CWK2-0297 SI4 修正終了
//         }

//         // ビルIDです。
//         String wkStr = newCp.getBillId();
//         if (wkStr != null && wkStr.length() > 0) {
//             req.setBillId(wkStr);
//             // CWK2-0297 SI4 修正開始
// //            srchFlg[4] = SupaheadSearchListGetReqBO.SEARCH_TYPE_1;
//             srchFlg[4] = CoressShareSrchKeyGetReqBO.SEARCH_TYPE_1;
//             // CWK2-0297 SI4 修正終了
//         }

//         // フロアCDの設定です。
//         wkInt = newCp.getFloorCd();
//         if (wkInt != NullValueConstants.INT_NULL) {
//             req.setFloorCd(wkInt);
//             // CWK2-0297 SI4 修正開始
// //            srchFlg[5] = SupaheadSearchListGetReqBO.SEARCH_TYPE_1;
//             srchFlg[5] = CoressShareSrchKeyGetReqBO.SEARCH_TYPE_1;
//             // CWK2-0297 SI4 修正終了
//         }

//         // 設備・号機の設定です。
//         wkStr = newCp.getSetubigouki();
//         if (wkInt != NullValueConstants.INT_NULL) {
//             req.setSetubigouki(wkStr);
//             // CWK2-0297 SI4 修正開始
// //            srchFlg[6] = SupaheadSearchListGetReqBO.SEARCH_TYPE_1;
//             srchFlg[6] = CoressShareSrchKeyGetReqBO.SEARCH_TYPE_1;
//             // CWK2-0297 SI4 修正終了
//         }

//         // 検索タイプを生成します。
//         for (int j = 0; j < srchFlg.length; j++) {
//             srchType = srchType + srchFlg[j];
//         }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return srchType;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 検索タイプを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0297 SI4 対応により削除。</p>
     * @return 検索タイプ
     */
//    private String getInitSrchType() {
//        // 検索フラグです。
//        String[] srchFlg = {"", "", "", "", "", "", "", "", ""};
//        String srchType = "";
//        for (int i = 0; i < srchFlg.length; i++) {
//            srchFlg[i] = SupaheadSearchListGetReqBO.SEARCH_TYPE_0;
//        }
//
//        // エリアCDです。
//        srchFlg[0] = SupaheadSearchListGetReqBO.SEARCH_TYPE_1;
//        if (getAreaComboBox().getSelectedIndex() > 0) {
//            srchFlg[1] = SupaheadSearchListGetReqBO.SEARCH_TYPE_1;
//        }
//
//        // 県域支店CDです。
//        if (getEigyoComboBox().getSelectedIndex() > 0) {
//            srchFlg[2] = SupaheadSearchListGetReqBO.SEARCH_TYPE_1;
//        }
//
//        // サービスセンタCDです。
//        if (getScComboBox().getSelectedIndex() > 0) {
//            srchFlg[3] = SupaheadSearchListGetReqBO.SEARCH_TYPE_1;
//        }
//        // ビルIDです。
//        if (getBillComboBox().getSelectedIndex() > 0) {
//            srchFlg[4] = SupaheadSearchListGetReqBO.SEARCH_TYPE_1;
//        }
//        // フロアCDの設定です。
//        if (getFloorComboBox().getSelectedIndex() > 0) {
//            srchFlg[5] = SupaheadSearchListGetReqBO.SEARCH_TYPE_1;
//        }
//        // 検索タイプを生成します。
//        for (int j = 0; j < srchFlg.length; j++) {
//            srchType = srchType + srchFlg[j];
//        }
//        return srchType;
//    }

    /**
     * <p>[概 要] 検索表示ボタン押下時の処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void searchDisplay() {
        // IV-V1-2-1 削除開始
//        // CWK2-0297 SI4 追加開始
//        // 処理区分に「一覧情報取得」をセットします。
//        processKbn = PROCESS_KBN_LIST;
//        // CWK2-0297 SI4 追加終了
//
//        // 電話番号エラーフラグをfalseに設定します。
//        telErrorFlg = false;
//
//        if (directInputRadioButton.isSelected()) {
//            // 電話番号のチェックをします。
//            if (!chkTelNumberValidation(telnumTextField.getText())) {
//                // 電話番号エラーフラグをtrueに設定します。
//                telErrorFlg = true;
//                // エラーダイアログを表示
//                SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
//                dialog = BaseDialog.createDialog(
//                        this,
//                        this.getTitle(),
//                        sdf.format(new Date()),
//                        DialogConstants.BUTTON_KIND_OK,
//                        DialogConstants.MESSAGE_KIND_WARNING,
//                        "CZ00012",
//                        new String[]{telnumTextField.getText()});
//                // ダイアログを表示します。
//                dialog.showDialog();
//
//                return;
//            }
//        }
//
//        // 可視テーブル
//        BaseTable viewTable;
//        if (tableList.isVisible()) {
//        // 通常テーブルが可視の場合
//            viewTable = tableList;
//        } else if (bufferTableList.isVisible()) {
//        // 通常バッファテーブルが可視の場合
//            viewTable = bufferTableList;
//        } else if (tableListBill.isVisible()) {
//        // ビルテーブルが可視の場合
//            viewTable = tableListBill;
//        } else {
//        // ビルバッファテーブルが可視の場合
//            viewTable = bufferTableListBill;
//        }
//        // 可視テーブルのカラムヘッダー以外の全行を削除
//        viewTable.removeAllData();
//
//        // リクエストＢＯを作成します。
//        // CWK2-0297 SI4 修正開始
////        reqBO = new SupaheadSearchListGetReqBO();
//        srchReqBO = new CoressShareSrchReqBO();
//        // CWK2-0297 SI4 修正終了
//        // 確定ボタン無効します。
//        getDecisionButton().setEnabled(false);
//
//        // CWK2-0297 SI4 削除開始
////        // 初期フラグをセットします。
////        reqBO.setInitFlg(2);
//        // CWK2-0297 SI4 削除終了
//
//        // メッセージIDをセットします。
//        // CWK2-0297 SI4 修正開始
////        reqBO.setMessageId(MESSAGE_ID);
//        srchReqBO.setMessageId(MESSAGE_ID);
//        // CWK2-0297 SI4 修正終了
//
//        // 東西ＯＰＣ識別ＣＤをセットします。
//        // CWK2-0297 SI4 修正開始
////        reqBO.setOpcSbtCd(opcSbtCd);
//        srchReqBO.setOpcSbtCd(opcSbtCd);
//        // CWK2-0297 SI4 修正終了
//
//        // 処理区分をセットします。
//        // CWK2-0297 SI4 修正開始
////        reqBO.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_2);
//        srchReqBO.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_2);
//        // CWK2-0297 SI4 修正終了
//
//        // CWK2-0297 SI4 修正開始
////        if (getComboInputRadioButton().isSelected()) {
////            reqBO.setPattern(COMBO_SEARCH);
////        } else {
////            reqBO.setPattern(DIRECT_SEARCH);
////        }
//        // 検索パターンをセットします。
//        if (getComboInputRadioButton().isSelected()) {
//            srchReqBO.setPattern(COMBO_SEARCH);
//        } else {
//            srchReqBO.setPattern(DIRECT_SEARCH);
//        }
//        // CWK2-0297 SI4 修正終了
//
//        // CWK2-0297 SI4 修正開始
////        if (getKojinRadioButton().isSelected()) {
////            // 個人
////            reqBO.setKokyakuKbn("2");
////        } else if (getHoujinRadioButton().isSelected()) {
////            // 法人
////            reqBO.setKokyakuKbn("1");
////        } else if (getBothRadioButton().isSelected()) {
////            // 両方
////            reqBO.setKokyakuKbn("0");
////        }
//        if (getKojinRadioButton().isSelected()) {
//            // 個人
//            srchReqBO.setKokyakuKbn(KOKYAKU_KBN_KOJIN);
//        } else if (getHoujinRadioButton().isSelected()) {
//            // 法人
//            srchReqBO.setKokyakuKbn(KOKYAKU_KBN_HOJIN);
//        } else if (getBothRadioButton().isSelected()) {
//            // 両方
//            srchReqBO.setKokyakuKbn(KOKYAKU_KBN_BOTH);
//        }
//        // CWK2-0297 SI4 修正終了
//
//        // 送信元機能名をセットします。
//        // CWK2-0297 SI4 修正開始
////        reqBO.setSenderFunctionId(FUNCTION_ID);
////        reqBO.setSenderFunctionName(FUNCTION_NAME);
//        srchReqBO.setSenderFunctionId(FUNCTION_ID);
//        srchReqBO.setSenderFunctionName(FUNCTION_NAME);
//        // CWK2-0297 SI4 修正終了
//
//        // CWK2-0297 SI4 修正開始
////        reqBO.setRenrakuKbn(getRenrakusakiComboBox().getSelectedCode());   // 連絡先区分
////        reqBO.setRenrakusakiNm(getRenrakusakinameTextField().getText());   // 連絡先名称
////        reqBO.setTelno(getTelnumTextField().getText());   // 電話番号
//        srchReqBO.setRenrakuKbn(
//            Integer.parseInt(getRenrakusakiComboBox().getSelectedCode())); // 連絡先区分
//        srchReqBO.setRenrakuNm(getRenrakusakinameTextField().getText());   // 連絡先名称
//        srchReqBO.setTelNo(getTelnumTextField().getText());                // 電話番号
//        // CWK2-0297 SI4 修正終了
//
//        // ブロック支店コードです。
//        if (getAreaComboBox().getSelectedIndex() > 0) {
//            // CWK2-0297 SI4 修正開始
////            reqBO.setSitenCd(Integer.parseInt(getAreaComboBox().getSelectedCode()));
//            srchReqBO.setSitenCd(Integer.parseInt(getAreaComboBox().getSelectedCode()));
//            // CWK2-0297 SI4 修正終了
//        }
//        // 県域支店コードです。
//        if (getEigyoComboBox().getSelectedIndex() > 0) {
//            // CWK2-0297 SI4 修正開始
////            reqBO.setEigyoCd(Integer.parseInt(getEigyoComboBox().getSelectedCode()));
//            srchReqBO.setEigyoCd(Integer.parseInt(getEigyoComboBox().getSelectedCode()));
//            // CWK2-0297 SI4 修正終了
//        }
//        // サービスセンタコードです。
//        if (getScComboBox().getSelectedIndex() > 0) {
//            // CWK2-0297 SI4 修正開始
////            reqBO.setScCd(Integer.parseInt(getScComboBox().getSelectedCode()));
//            srchReqBO.setScCd(Integer.parseInt(getScComboBox().getSelectedCode()));
//            // CWK2-0297 SI4 修正終了
//        }
//        // ビルIDです。
//        if (getBillComboBox().getSelectedIndex() > 0) {
//            // CWK2-0297 SI4 修正開始
////            reqBO.setBillId(getBillComboBox().getSelectedCode());
//            srchReqBO.setBillId(getBillComboBox().getSelectedCode());
//            // CWK2-0297 SI4 修正終了
//        }
//        // フロアコードです。
//        if (getFloorComboBox().getSelectedIndex() > 0) {
//            // CWK2-0297 SI4 修正開始
////            reqBO.setFloorCd(Integer.parseInt(getFloorComboBox().getSelectedCode()));
//            srchReqBO.setFloorCd(Integer.parseInt(getFloorComboBox().getSelectedCode()));
//            // CWK2-0297 SI4 修正終了
//        }
//        // 設備・号器です。
//        if (getEquipComboBox().getSelectedIndex() > 0) {
//            // CWK2-0297 SI4 修正開始
////            reqBO.setSetubigouki(getEquipComboBox().getSelectedCode());
//            srchReqBO.setSotiId(getEquipComboBox().getSelectedCode());
//            // CWK2-0297 SI4 修正終了
//        }
//
//        // CWK2-0297 SI4 修正開始
////        SComEventThread thrd = new SComEventThread(this, reqBO, true);
//        SComEventThread thrd = new SComEventThread(this, srchReqBO, true);
//        // CWK2-0297 SI4 修正終了
//        thrd.start();
        // IV-V1-2-1 削除終了
    }


    /**
     * <p>[概 要] 検索パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 検索パネル
     */
    private BasePanel getSearchPanel() {
        // IV-V1-2-1 削除開始
        // if (searchPanel == null) {
        //     kokyakuLabel = new BaseLabel();
        //     renrakusakiLabel = new BaseLabel();
        //     searchPanel = new BasePanel();
        //     searchPanel.setBounds(9, 16, 994, 241);
        //     searchPanel.setBorder(javax.swing.BorderFactory.createEtchedBorder(
        //             javax.swing.border.EtchedBorder.LOWERED));
        //     searchPanel.add(getInputPanel(), null);
        //     searchPanel.setLayout(null);
        //     renrakusakiLabel.setText("連絡先区分：");
        //     renrakusakiLabel.setBounds(9, 21, 84, 25);
        //     renrakusakiLabel.setFont(FontFactory.getDefaultBoldFont());
        //     kokyakuLabel.setText("顧客区分：");
        //     kokyakuLabel.setBounds(274, 21, 72, 25);
        //     searchPanel.add(getInputPanel2(), null);
        //     searchPanel.add(getSearchButton(), null);
        //     searchPanel.add(renrakusakiLabel, null);
        //     searchPanel.add(kokyakuLabel, null);
        //     searchPanel.add(getRenrakusakiComboBox(), null);
        //     searchPanel.add(getComboInputRadioButton(), null);
        //     searchPanel.add(getDirectInputRadioButton(), null);

        //     searchPanel.add(getBothRadioButton(), null);
        //     searchPanel.add(getHoujinRadioButton(), null);
        //     searchPanel.add(getKojinRadioButton(), null);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return searchPanel;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 入力検索パネル２を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 入力検索パネル２
     */
    private BasePanel getInputPanel2() {
        // IV-V1-2-1 削除開始
        // if (inputPanel2 == null) {
        //     renrakusakinameLabel = new BaseLabel();
        //     telnumLabel = new BaseLabel();
        //     inputPanel2 = new BasePanel();
        //     inputPanel2.setBounds(38, 162, 750, 61);
        //     inputPanel2.setBorder(javax.swing.BorderFactory.createEtchedBorder(
        //             javax.swing.border.EtchedBorder.LOWERED));
        //     inputPanel2.setLayout(null);
        //     renrakusakinameLabel.setText("連絡先名称：");
        //     renrakusakinameLabel.setLocation(12, 23);
        //     renrakusakinameLabel.setSize(79, 25);
        //     telnumLabel.setText("電話番号：");
        //     telnumLabel.setLocation(548, 23);
        //     telnumLabel.setSize(65, 25);
        //     inputPanel2.add(renrakusakinameLabel, null);
        //     inputPanel2.add(telnumLabel, null);
        //     inputPanel2.add(getTelnumTextField(), null);
        //     inputPanel2.add(getRenrakusakinameTextField(), null);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return inputPanel2;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 連絡先名称テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡先名称テキストフィールド
     */
    private BaseTextField getRenrakusakinameTextField() {
        // IV-V1-2-1 削除開始
        // if (renrakusakinameTextField == null) {
        //     renrakusakinameTextField = new BaseTextField();
        //     renrakusakinameTextField.setLimitLen(60, false);
        //     renrakusakinameTextField.setBounds(97, 23, 372, 25);
        //     renrakusakinameTextField.setEnabled(true);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return renrakusakinameTextField;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 電話番号テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電話番号テキストフィールド
     */
    private BaseTextField getTelnumTextField() {
        // IV-V1-2-1 削除開始
        // if (telnumTextField == null) {
        //     telnumTextField = new BaseTextField();
        //     telnumTextField.setLimitLen(17, false);
        //     telnumTextField.setBounds(620, 23, 114, 25);
        //     telnumTextField.setEnabled(true);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return telnumTextField;
        return null;
        // IV-V1-2-1 変更終了  
    }

    /**
     * <p>[概 要] 検索表示ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 検索表示ボタン
     */
    private BaseButton getSearchButton() {
        // IV-V1-2-1 削除開始
        // if (searchButton == null) {
        //     searchButton = new BaseButton();
        //     searchButton.setText("検索表示");
        //     searchButton.setPreferredSize(new java.awt.Dimension(85, 25));
        //     searchButton.setLocation(802, 185);
        //     searchButton.setSize(110, 25);
        //     searchButton.setEnabled(false);
        //     searchButton.addActionListener(new ActionListener() {

        //         public void actionPerformed(ActionEvent e) {
        //             searchDisplay();
        //         }
        //     });
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return searchButton;
        return null;
        // IV-V1-2-1 変更終了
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
        //     // ビルフラグを無効にします。
        //     selBillFlg = false;
        //     tableList = createTable();
        //     tableList.setBounds(13, 270, 888, 351);
        //     tableList.setVisible(true);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return tableList;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] バッファテーブルのインスタンスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テーブル
     */
    private BaseTable getBufferTableList() {
        // IV-V1-2-1 削除開始
        // if (bufferTableList == null) {
        //     // ビルフラグを無効にします。
        //     selBillFlg = false;
        //     bufferTableList = createTable();
        //     bufferTableList.setBounds(13, 270, 888, 351);
        //     bufferTableList.setVisible(false);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return bufferTableList;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] テーブル(ビル)のインスタンスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テーブル
     */
    private BaseTable getTableListBill() {
        // IV-V1-2-1 削除開始
        // if (tableListBill == null) {
        //     // ビルフラグを有効にします。
        //     selBillFlg = true;
        //     tableListBill = createTable();
        //     tableListBill.setBounds(13, 270, 888, 351);
        //     tableListBill.setVisible(false);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return tableListBill;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] バッファテーブル(ビル)のインスタンスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テーブル
     */
    private BaseTable getBufferTableListBill() {
        // IV-V1-2-1 削除開始
        // if (bufferTableListBill == null) {
        //     // ビルフラグを有効にします。
        //     selBillFlg = true;
        //     bufferTableListBill = createTable();
        //     bufferTableListBill.setBounds(13, 270, 888, 351);
        //     bufferTableListBill.setVisible(false);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return bufferTableListBill;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 連絡先コンボボックスのインスタンスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return コンボボックス
     */
    private BaseComboBox getRenrakusakiComboBox() {
        // IV-V1-2-1 削除開始
        // if (renrakusakiComboBox == null) {
        //     renrakusakiComboBox = new BaseComboBox();
        //     renrakusakiComboBox.setBounds(100, 21, 124, 25);

        //     renrakusakiComboBox.addItemListener(new ItemListener() {
        //         public void itemStateChanged(ItemEvent e) {
        //             if (e.getStateChange() == ItemEvent.SELECTED) {
        //                 combRenrakuChangeActionPerformed();
        //             }
        //         }
        //     });
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return renrakusakiComboBox;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] ラジオボタン法人を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 法人 ラジオボタン
     */
    private BaseRadioButton getHoujinRadioButton()  {
        // IV-V1-2-1 削除開始
//         if (houjinRadioButton == null) {
//             houjinRadioButton = new BaseRadioButton();
//             houjinRadioButton.setText("法人");
//             houjinRadioButton.setBounds(418, 21, 60, 25);
//             groupNumber.add(houjinRadioButton);
//             // CWK2-0297 SI4 削除開始
// //            houjinRadioButton.addItemListener(new ItemListener() {
// //                public void itemStateChanged(ItemEvent e) {
// //                    changeKokyakuKbn(e.getSource());
// //                }
// //            });
//             // CWK2-0297 SI4 削除終了
//         }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return houjinRadioButton;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] ラジオボタン個人を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 個人 ラジオボタン
     */
    private BaseRadioButton getKojinRadioButton()  {
        // IV-V1-2-1 削除開始
//         if (kojinRadioButton == null) {
//             kojinRadioButton = new BaseRadioButton();
//             kojinRadioButton.setText("個人");
//             kojinRadioButton.setBounds(484, 21, 60, 25);
//             groupNumber.add(kojinRadioButton);
//             // CWK2-0297 SI4 削除開始
// //            kojinRadioButton.addItemListener(new ItemListener() {
// //                public void itemStateChanged(ItemEvent e) {
// //                    changeKokyakuKbn(e.getSource());
// //                }
// //            });
//             // CWK2-0297 SI4 削除終了
//         }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return kojinRadioButton;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] ラジオボタン両方を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 両方 ラジオボタン
     */
    private BaseRadioButton getBothRadioButton()  {
        // IV-V1-2-1 削除開始
//         if (bothRadioButton == null) {
//             bothRadioButton = new BaseRadioButton();
//             bothRadioButton.setSelected(true);
//             bothRadioButton.setText("両方");
//             bothRadioButton.setBounds(352, 21, 60, 25);
//             groupNumber.add(bothRadioButton);
//             // CWK2-0297 SI4 削除開始
// //            bothRadioButton.addItemListener(new ItemListener() {
// //                public void itemStateChanged(ItemEvent e) {
// //                    changeKokyakuKbn(e.getSource());
// //                }
// //            });
//             // CWK2-0297 SI4 削除終了
//         }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return bothRadioButton;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 入力ラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 入力ラジオボタン
     */
    private BaseRadioButton getComboInputRadioButton() {
        // IV-V1-2-1 削除開始
        // if (comboInputRadioButton == null) {
        //     comboInputRadioButton = new BaseRadioButton();
        //     comboInputRadioButton.setBounds(9, 91, 23, 25);
        //     comboInputRadioButton.setSelected(true);
        //     groupNumber2.add(comboInputRadioButton);
        //     comboInputRadioButton.addItemListener(new ItemListener() {
        //         public void itemStateChanged(ItemEvent e) {
        //             if (e.getStateChange() == ItemEvent.SELECTED) {
        //                 changeSearchMode();
        //             }
        //         }
        //     });
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return comboInputRadioButton;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 入力ラジオボタン２を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 入力ラジオボタン２
     */
    private BaseRadioButton getDirectInputRadioButton() {
        // IV-V1-2-1 削除開始
        // if (directInputRadioButton == null) {
        //     directInputRadioButton = new BaseRadioButton();
        //     directInputRadioButton.setBounds(9, 183, 24, 28);
        //     groupNumber2.add(directInputRadioButton);
        //     directInputRadioButton.addItemListener(new ItemListener() {
        //         public void itemStateChanged(ItemEvent e) {
        //             if (e.getStateChange() == ItemEvent.SELECTED) {
        //                 changeSearchMode();
        //             }
        //         }
        //     });
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return directInputRadioButton;
        return null;
        // IV-V1-2-1 変更終了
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
//        if (value == null || value.equals("")) {
//            return false;
//        }
//
//        // 前後の空白を削除
//        String trimStr = StringUtil.ltrim(StringUtil.rtrim(value));
//
//        // 全角の空白を除きます。
//        String tmp = trimStr.replaceAll("　", "");
//        // 半角の空白を除きます。
//        tmp = tmp.replaceAll(" ", "");
      
//        return tmp.equals(trimStr);
        return false;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 電話番号として妥当でない文字列が存在しているかをチェックします。</p>
     * <p>[詳 細] 両端の空白を除いてから、文字列の長さをチェックします。</p>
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
        return false;
        // IV-V1-2-1 変更終了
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
     * <p>[概 要] 必須項目がサービスセンタまでを対象とする連絡先区分かを判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0297 SI4 対応により追加。</p>
     * @return チェック結果
     */
    private boolean isScIndispensability() {
        // IV-V1-2-1 削除開始
//        // 連絡先区分が「NTT-F/FE」の場合
//        if (String.valueOf(SophiaRenrakuKbnCdConstants.NTTFFE_ORGANIZATION)
//                .equals(renrakusakiComboBox.getSelectedCode())) {
//            return true;
//        }
        // IV-V1-2-1 削除終了
        return false;
    }

    /**
     * <p>[概 要] 必須項目がビルまでを対象とする連絡先区分かを判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0297 SI4 対応により追加。</p>
     * @return チェック結果
     */
    private boolean isBuilIndispensability() {
        // IV-V1-2-1 削除開始
//        // 連絡先区分が「お客様」「電力会社」「調達先」「ビル」「その他」の場合
//        if (String.valueOf(SophiaRenrakuKbnCdConstants.CUSTOMER)
//                .equals(renrakusakiComboBox.getSelectedCode())
//            || String.valueOf(SophiaRenrakuKbnCdConstants.EPC)
//                .equals(renrakusakiComboBox.getSelectedCode())
//            || String.valueOf(SophiaRenrakuKbnCdConstants.SUPPLIER)
//                .equals(renrakusakiComboBox.getSelectedCode())
//            || String.valueOf(SophiaRenrakuKbnCdConstants.BILL)
//                .equals(renrakusakiComboBox.getSelectedCode())
//            || String.valueOf(SophiaRenrakuKbnCdConstants.OTHER)
//                .equals(renrakusakiComboBox.getSelectedCode())) {
//            return true;
//        }
        // IV-V1-2-1 削除終了
        return false;
    }

    /**
     * <p>[概 要] 必須項目が設備までを対象とする連絡先区分かを判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0297 SI4 対応により追加。</p>
     * @return チェック結果
     */
    private boolean isSetsubiIndispensability() {
        // IV-V1-2-1 削除開始
//        // 連絡先区分が「メーカ」の場合
//        if (String.valueOf(SophiaRenrakuKbnCdConstants.MAKER)
//                .equals(renrakusakiComboBox.getSelectedCode())) {
//            return true;
//        }
        // IV-V1-2-1 削除終了
        return false;
    }

}

/*
 * $Log: CoressShareSrchCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

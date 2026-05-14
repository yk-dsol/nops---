package jp.co.ntt_f.ops.client.support.support.troublecard.troublecardpublish;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import javax.swing.SwingUtilities;

import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
// CWK2-0022 MA 追加行
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
//IV-V1-2-1 修正行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCheckBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextField;
////IV-V1-2-1 修正開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableCellInfo;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableCellInfo;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRowGroup;
////IV-V1-2-1 修正終了
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.support.base.AbstractSupportFrame;
import jp.co.ntt_f.ops.client.support.common.IMessageReceiver;
// CWK2-0022 MA 追加行
import jp.co.ntt_f.ops.client.support.common.IMsgDialogCallBack;
import jp.co.ntt_f.ops.client.support.common.IParameterReceiver;
import jp.co.ntt_f.ops.client.support.common.IVbCallBack;
import jp.co.ntt_f.ops.client.support.common.SComEventThread;
import jp.co.ntt_f.ops.client.support.common.SComFomatter;
// CWK2-0075FC 修正開始
//import jp.co.ntt_f.ops.client.support.common.SortUtil;
// CWK2-0075FC 修正終了
import jp.co.ntt_f.ops.client.support.common.StringSplitter;
import jp.co.ntt_f.ops.client.support.common.TroubleCardEventThread;
import jp.co.ntt_f.ops.client.support.support.troublecard.troublecardlist.TroubleCardListCL;
import jp.co.ntt_f.ops.client.support.support.troublecard.troublecardlist.TroubleCardListCP;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.JohosbtCdConstants;
//CWK2-0083PT2 追加
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.SophiaHakenCdConstants;
import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;
import jp.co.ntt_f.ops.message.cs.support.troublecard.troublecardpublish.RelatedEquipListReqBO;
import jp.co.ntt_f.ops.message.cs.support.troublecard.troublecardpublish.TroubleCardPublishInsBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

//IV-V1-2-1 削除開始
//import com.klg.jclass.table.JCCellRange;
//import com.klg.jclass.table.JCTableEnum;
//IV-V1-2-1 削除終了

/**
 * <p>[概 要] ＦＤＣ発行画面です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/02/17 CWK2-0089 SI3 対応。
 *            2006/05/04 CWK2-0075 FC  対応。
 *            2006/06/03 CWK2-0083 PT2 対応。
 *            2006/06/15 CWK2-0165 PT2 対応。
 *            2006/06/30 CWK2-0019 PT2 対応。
 *            2006/07/13 CWK2-0281 PT2 対応。
 *            2006/07/20 CWK2-0022 MA  対応。
 *            2008/05/09 故障管理ID:0000219 対応。
 *            2026/03/06 IV-V1-2-1 削除。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩 初版
 * @author 2006/02/17 武正 貴嗣 CWK2-0089 SI3
 * @author 2006/05/09 武正 貴嗣 CWK2-0075 FC
 * @author 2006/06/03 内海 淳   CWK2-0083 PT2 対応
 * @author 2006/06/15 内海 淳   CWK2-0165 PT2 対応
 * @author 2006/06/30 内海 淳   CWK2-0019 PT2 対応
 * @author 2006/07/13 内海 淳   CWK2-0281 PT2 対応
 * @author 2006/07/20 山口 優   CWK2-0022 MA  対応
 * @author 2008/05/09 阿部 雄太 故障管理ID:0000219 対応
 * @author 2026/03/06 西川 徹   IV-V1-2-1 削除
 */
public class TroubleCardPublishCL extends AbstractSupportFrame
    // CWK2-0022 MA 修正行
//    implements IParameterReceiver, IMessageReceiver, IVbCallBack {
    implements IParameterReceiver, IMessageReceiver, IVbCallBack, IMsgDialogCallBack {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TroubleCardPublishCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(TroubleCardPublishCL.class);

    /**
     * ダイアログです。
     */
    private BaseDialog dialog;

    /**
     * 実行区分：通常です。
     */
    private static final int EXEC_KBN_NORMAL = 0;

    /**
     * 実行区分：初期表示です。
     */
    private static final int EXEC_KBN_INIT = 1;

    /**
     * 実行区分です。
     */
    private int execKbn = EXEC_KBN_NORMAL;

    /**
     * 画面IDです。
     */
    private static final String FUNCTION_ID = "F030200";

    /**
     * 画面名です。
     */
    private static final String FUNCTION_NAME = "FDC発行（設備選択）";

    /**
     * 検索結果がゼロ件だった場合のメッセージIDです。
     */
    private static final String SEARCH_RESULT_ZERO = "CZ00013";

    // CWK2-0022 MA 追加開始
    /**
     * システム異常の場合に出力するダイアログのメッセージＩＤです。
     */
    private static final String SYSTEM_ERROR_DIALOG = "CZ00102";

    /**
     * システムエラーの場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String SYSTEM_ERROR_LOG = "LZ00104";

    /**
     * システムエラー用のダイアログです。
     */
    private BaseDialog systemErrorDialog = null;

    /**
     * エラーフラグです。
     */
    private boolean errorFlg = false;
    // CWK2-0022 MA 追加終了

    /**
     * コンテントペインです。
     */
    private BasePanel jContentPane = null;

    /**
     * ＦＤＣ発行ボタンです。
     */
    private BaseButton fdcPublicButton = null;

    /**
     * エリアラベルです。
     */
    private BaseLabel areaLabel = null;

    /**
     * 県域ラベルです。
     */
    private BaseLabel kenikiLabel = null;

    /**
     * サービスセンタラベルです。
     */
    private BaseLabel scLabel = null;

    /**
     * ビルラベルです。
     */
    private BaseLabel billLabel = null;

    /**
     * フロアラベルです。
     */
    private BaseLabel floorLabel = null;

    /**
     * 設備・号器ラベルです。
     */
    private BaseLabel setubiGoukiLabel = null;

    /**
     * 対応番号ラベルです。
     */
    private BaseLabel taiouNoLabel = null;

    /**
     * 対応番号テキストフィールドです。
     */
    private BaseTextField taiouNoTextField = null;

    /**
     * 設備・号器テキストフィールドです。
     */
    private BaseTextField setubiGoukiTextField = null;

    /**
     * フロアテキストフィールドです。
     */
    private BaseTextField floorTextField = null;

    /**
     * ビルテキストフィールドです。
     */
    private BaseTextField billTextField = null;

    /**
     * サービスセンタテキストフィールドです。
     */
    private BaseTextField scTextField = null;

    /**
     * 県域テキストフィールドです。
     */
    private BaseTextField kenikiTextField = null;

    /**
     * エリアテキストフィールドです。
     */
    private BaseTextField areaTextField = null;

    /**
     * ヘッダー部パネルです。
     */
    private BasePanel headerPanel = null;

    /**
     * 閉じるボタンです。
     */
    private BaseButton closeButton = null;

    /**
     * 呼び出し元フレームです。
     */
    private TroubleCardListCL parentFrame = null;

    /**
     * テーブルです。
     */
    private BaseTable table = null;

    /**
     * テーブル（バッファ）です。
     */
    private BaseTable table2 = null;

    /**
     * テーブルカラムヘッダです。
     */
    private static final String[][] TABLE_COLUMN_HEADER = {
            {"選択", "フロア", "本体設備", "号器", "内訳本体", "ユニ", "構成品", "ユニ"} ,
            {""    ,       "",         "",     "",         "", "ット",       "", "ット"}};

    /**
     * レコードからデータを取得するためのキーです。
     */
    private static final String[] TABLE_DATA_GET_KEYS =
            {null,
             RelatedEquipListReqBO.HONTAI_FLOOR_NM_KEY,
             RelatedEquipListReqBO.HONTAI_SOTI_NM_KEY,
             RelatedEquipListReqBO.HONTAI_SOTI_GOKI_KEY,
             RelatedEquipListReqBO.UTI_HONTAI_NM_KEY,
             RelatedEquipListReqBO.UTI_HONTAI_UNIT_KEY,
             RelatedEquipListReqBO.KOUSEIHIN_NM_KEY,
             RelatedEquipListReqBO.KOUSEIHIN_UNIT_KEY};

    /**
     * 検索実行時のレスポンスＢＯです。
     */
    private RelatedEquipListReqBO res;

    /**
     * チェックボックス選択個数です。
     */
    private int checkCount = 0;

    /**
     * チェックボックス格納リストです。
     */
    private List checkBoxList = new ArrayList();

    /**
     * １行の高さです。
     */
    private static final int ROW_HEIGHT = 21;

    /**
     * ヘッダ部の１行の高さです。
     */
    private static final int HEADER_ROW_HEIGHT = 21;

    /**
     * テーブルカラムヘッダの数です。
     */
    private static final int TABLE_COLUMN_SIZE = TABLE_COLUMN_HEADER[0].length;

    /**
     * テーブルの幅です。
     */
    private static final int TABLE_WIDTH = 989;

    /**
     * 行グループのサイズです。
     */
    private static final int ROW_GROUP_SIZE = 2;

    /**
     * 表示可能最大行数です。
     */
    private static final int MAX_TABLE_ROW  = 10;

    /**
     * データ追加時の改行数です。
     */
    private static final int INCREMENT_GAP = 1;

    /**
     * 前画面からのパラメータです。
     */
    private TroubleCardPublishCP cp;

    /**
     * 故障カード発行画面からの戻り値です。
     */
    private String[] vbReturn;

    /**
     * ini ファイル名です。
     */
    private static final String INI_FILE_NAME = "FDCINST.ini";

    /**
     * ini ファイル存在フラグです。
     */
    private boolean iniFileExistFlg = true;

    //CWK2-0165PT2 追加開始
    /**
     * 半角ハイフンです。
     */
    public static final String HALF_HYPHEN = "-";
    //CWK2-0165PT2 追加終了

    //CWK2-0165PT2 追加開始
    /**
     * 全角ハイフンです。
     */
    public static final String FULL_HYPHEN = "－";
    //CWK2-0165PT2 追加終了

    //CWK2-0165PT2 追加開始
    /**
     * 半角疑問符です。
     */
    public static final String HALF_QUESTION = "?";
    //CWK2-0165PT2 追加終了

    //CWK2-0165PT2 追加開始
    /**
     * 全角疑問符です。
     */
    public static final String FULL_QUESTION = "？";
    //CWK2-0165PT2 追加終了

    //CWK2-0281PT2 追加開始
    /**
     * 対応存在チェックのダイアログ判定です。
     */
    private static boolean isTaiouCheckFlg = false;
    //CWK2-0281PT2 追加終了

    /**
     * <p>[概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {
      // IV-V1-2-1 削除開始
//        // 初期表示の場合ダイアログ表示後、画面を閉じる
//        if (execKbn == EXEC_KBN_INIT) {
//            closeActionPerformed();
//            // 実行区分を通常に変更
//            execKbn = EXEC_KBN_NORMAL;
//        }
//        //CWK2-0281PT2 追加開始
//        if (isTaiouCheckFlg) {
//            // 対応基本が存在しない場合、ダイアログ出力後、画面を終了する。
//            closeActionPerformed();
//        }
//        //CWK2-0281PT2 追加終了
//
//        // CWK2-0022 MA 追加開始
//        if (errorFlg) {
//            closeActionPerformed();
//        }
//        // CWK2-0022 MA 追加終了
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] サーバからレスポンスメッセージを受け取ります。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param response レスポンスメッセージ前画面から受け取った画面間パラメータ
     */
    public void receiveMessage(ICsMessage response) {
      // IV-V1-2-1 削除開始
//        // CWK2-0022 MA 追加行
//        try {
//            if (response == null) {
//                return;
//            }
//            //CWK2-0281PT2 追加開始
//            isTaiouCheckFlg = false;
//            //CWK2-0281PT2 追加終了
//            // レスポンスの判別
//            if (response instanceof RelatedEquipListReqBO) {
//                // レスポンスメッセージを取得
//                res = (RelatedEquipListReqBO)response;
//
//                if (res.getDialogMessageId() != null
//                        && res.getDialogMessageId().equals("")) {
//                    execKbn = EXEC_KBN_NORMAL;
//                }
//                // データが１件もない場合
//                if (res.getDialogMessageId() != null
//                        && res.getDialogMessageId().equals(SEARCH_RESULT_ZERO)) {
//                    execKbn = EXEC_KBN_NORMAL;
//                }
//
//                // 検索結果をソートする
//                res.setResult(sort(res.getResult()));
//
//                // コンポーネントの状態を初期化
//                initializeComponent();
//                // テーブルを再度ペイント
//                createTableData();
//            } else if (response instanceof TroubleCardPublishInsBO) {
//                //CWK2-0281PT2 追加開始
//                TroubleCardPublishInsBO resFdcBo = (TroubleCardPublishInsBO)response;
//                if (resFdcBo.getDialogMessageId() != null) {
//                    isTaiouCheckFlg = true;
//                    return;
//                }
//                //CWK2-0281PT2 追加終了
//                // ＦＤＣ発行が正常終了の場合、画面を終了する。
//                closeActionPerformed();
//            }
//        // CWK2-0022 MA 追加開始
//        } catch (Exception e) {
//            setErrorMsgDlg(e);
//            SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
//            systemErrorDialog = BaseDialog.createDialog(this,
//                    this.getTitle(),
//                    sdf.format(new Date()),
//                    DialogConstants.BUTTON_KIND_OK,
//                    DialogConstants.MESSAGE_KIND_ERROR,
//                    SYSTEM_ERROR_DIALOG);
//            errorFlg = true;
//        }
//        // CWK2-0022 MA 追加終了
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TroubleCardPublishCL() {
        super(true);
        initialize();
        // 実行区分を初期表示に設定
        execKbn = EXEC_KBN_INIT;
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {
      // IV-V1-2-1 削除開始
//        // 機能IDを設定
//        setFunctionId(FUNCTION_ID);
//        this.setTitle(FUNCTION_NAME);
//
//        // 実行時及び商用環境ではコメント解除(実行時及び商用環境用)
//        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 1024, 637));
//
//        this.setContentPane(getJContentPane());
//
//        // 設備管理側故障カード登録APの接続要求
//        this.iniExist();
//
//        // コンポーネントの状態を初期化
//        initializeComponent();
//        // フォーカストラヴァーサルポリシーを生成
//        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
//        // フォーカスオーダーを設定
//        order.addOrderComponent(getCloseButton());
//        order.addOrderComponent(getFdcPublicButton());
//        this.setFocusTraversalPolicy(order);
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概要] 設備管理側故障カード登録APの接続要求を判断します。
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void iniExist() {
      // IV-V1-2-1 削除開始
//        // プロパティオブジェクトを生成
//        Properties props = new Properties();
//        // iniファイルのパスを取得
//        // 故障管理ID:0000219 変更開始
//        //String iniFilePath = "C:" + ClientUtil.FILE_SEPARATOR
//        //                     + "Program Files" + ClientUtil.FILE_SEPARATOR
//        //                     + "NOPS" + ClientUtil.FILE_SEPARATOR
//        //                     + "KosyoFDC" + ClientUtil.FILE_SEPARATOR + INI_FILE_NAME;
//        String iniFilePath = "C:" + ClientUtil.FILE_SEPARATOR
//                             + "WINDOWS" + ClientUtil.FILE_SEPARATOR + INI_FILE_NAME;
//        // 故障管理ID:0000219 変更終了
//
//        // CWK2-0089 SI3 修正開始
////      try {
////          // 入力ストリームを生成
////          FileInputStream inputStream = new FileInputStream(iniFilePath);
////          // iniファイルの読込み
////          props.load(inputStream);
////          // 入力ストリームを閉じる
////          inputStream.close();
////      } catch (Exception e) {
////          props = null;
////      }
//
//      FileInputStream inputStream = null;
//      try {
//          // 入力ストリームを生成
//          inputStream = new FileInputStream(iniFilePath);
//          // iniファイルの読込み
//          props.load(inputStream);
//      } catch (Exception e) {
//          props = null;
//      } finally {
//          // 入力ストリームを閉じる
//          if (inputStream != null) {
//              try {
//                  inputStream.close();
//              } catch (IOException e) {
//                  // 警告ログを出力
//                  WarningLogHelper warningLogHelper = new WarningLogHelper();
//                  warningLogHelper.setUserId(ClientCommonInfo.getInstance().getPersonalUserId());
//                  warningLogHelper.setMessageId("LZ00110");
//                  warningLogHelper.setException(e);
//                  warningLogHelper.writeLog();
//              }
//          }
//      }
//      // CWK2-0089 SI3 修正開始
//
//        // iniファイルがある場合
//        if (props != null) {
//            iniFileExistFlg = true;
//        } else {
//            iniFileExistFlg = false;
//        }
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
//        if (jContentPane == null) {
//            jContentPane = new BasePanel();
//            jContentPane.setLayout(null);
//            jContentPane.add(getHeaderPanel());
//            headerPanel.setLocation(12, 12);
//            jContentPane.add(getFdcPublicButton(), null);
//            jContentPane.add(getCloseButton(), null);
//            jContentPane.add(getTable(), null);
//            jContentPane.add(getTable2(), null);
//        }
     // IV-V1-2-1 削除終了
        
     // IV-V1-2-1 変更行
     // return jContentPane;
     return null;
    }

    /**
     * <p>[概 要] 画面内のコンポーネントを初期状態にします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initializeComponent() {
      // IV-V1-2-1 削除開始
//        // チェックボックス選択個数を初期化します。
//        checkCount = 0;
//        // チェックボックスリストを初期化します。
//        checkBoxList.clear();
//        // テーブルからすべてのデータを削除します。
//        getTable().removeAllData();
//        // ボタンの状態を初期化します。
//        fdcPublicButton.setEnabled(false);
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] ＦＤＣ発行ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＦＤＣ発行ボタン
     */
    private BaseButton getFdcPublicButton() {
      // IV-V1-2-1 削除開始
//        if (fdcPublicButton == null) {
//            fdcPublicButton = new BaseButton();
//            fdcPublicButton.setText("ＦＤＣ発行");
//            fdcPublicButton.setLocation(12, 573);
//            fdcPublicButton.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent event) {
//                    // 激甚フラグチェック
//                    if (isGekijin(cp.getOpcSbtCd())) {
//                        return;
//                    }
//                    fdcPublish();
//                }
//            });
//        }
     // IV-V1-2-1 削除終了
      
     // IV-V1-2-1 変更行
     // return fdcPublicButton;
     return null;
    }

    /**
     * <p>[概 要] 画面終了時に呼ばれます。</p>
     * <p>[詳 細] 画面終了処理の前に、画面生成時に登録した CS 間メッセージのリスナーを削除します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {
      // IV-V1-2-1 削除開始
//        if (parentFrame != null) {
//            parentFrame.troubleCardPublishCallBack(null);
//            // 呼び出し元フレームのロックを解除します。
//            parentFrame.setEnabled(true);
//            // 呼び出し元フレームを前面に表示します。
//            parentFrame.toFront();
//        }
//
//        // 終了処理です。
//        dispose();
     // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 対応番号テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テキストフィールド
     */
    private BaseTextField getTaiouNoTextField() {
      // IV-V1-2-1 削除開始
//        if (taiouNoTextField == null) {
//            taiouNoTextField = new BaseTextField();
//            taiouNoTextField.setBounds(76, 10, 78, 25);
//            taiouNoTextField.setBounds(78, 0, 78, 25);
//            taiouNoTextField.setLimitLen(11, false);
//            taiouNoTextField.setEditable(false);
//        }
      // IV-V1-2-1 削除終了
      
      // IV-V1-2-1 変更行
      // return taiouNoTextField;
      return null;
    }

    /**
     * <p>[概 要] 設備・号器テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備・号器テキストフィールド
     */
    private BaseTextField getSetubiGoukiTextField() {
      // IV-V1-2-1 削除開始
//        if (setubiGoukiTextField == null) {
//            setubiGoukiTextField = new BaseTextField();
//            setubiGoukiTextField.setLimitLen(80, false);
//            //CWK2-0083PT2 修正
//            //setubiGoukiTextField.setBounds(258, 62, 400, 25);
//            setubiGoukiTextField.setBounds(258, 62, 410, 25);
//            setubiGoukiTextField.setEditable(false);
//        }
      // IV-V1-2-1 削除終了
      
      // IV-V1-2-1 変更行
      // return setubiGoukiTextField;
      return null;
    }

    /**
     * <p>[概 要] フロアテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フロアテキストフィールド
     */
    private BaseTextField getFloorTextField() {
      // IV-V1-2-1 削除開始
//        if (floorTextField == null) {
//            floorTextField = new BaseTextField();
//            floorTextField.setLimitLen(40, false);
//            floorTextField.setBounds(78, 62, 72, 25);
//            floorTextField.setEditable(false);
//        }
      // IV-V1-2-1 削除終了
      
      // IV-V1-2-1 変更行
      // return floorTextField;
      return null;
    }

    /**
     * <p>[概 要] ビルテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルテキストフィールド
     */
    private BaseTextField getBillTextField() {
      // IV-V1-2-1 削除開始
//        if (billTextField == null) {
//            billTextField = new BaseTextField();
//            billTextField.setLimitLen(26, false);
//            billTextField.setBounds(594, 31, 184, 25);
//            billTextField.setEditable(false);
//        }
      // IV-V1-2-1 削除終了
      
      // IV-V1-2-1 変更行
      // return billTextField;
      return null;
    }

    /**
     * <p>[概 要] サービスセンタテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタテキストフィールド
     */
    private BaseTextField getScTextField() {
      // IV-V1-2-1 削除開始
//        if (scTextField == null) {
//            scTextField = new BaseTextField();
//            scTextField.setLimitLen(20, false);
//            scTextField.setBounds(402, 31, 132, 25);
//            scTextField.setEditable(false);
//        }
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 変更行
      // return scTextField;
      return null;
    }

    /**
     * <p>[概 要] 県域テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域テキストフィールド
     */
    private BaseTextField getKenikiTextField() {
      // IV-V1-2-1 削除開始
//        if (kenikiTextField == null) {
//            kenikiTextField = new BaseTextField();
//            kenikiTextField.setLimitLen(10, false);
//            kenikiTextField.setBounds(210, 31, 72, 25);
//            kenikiTextField.setEditable(false);
//        }
      // IV-V1-2-1 削除終了
      
      // IV-V1-2-1 変更行
      // return kenikiTextField;
      return null;
    }

    /**
     * <p>[概 要] エリアテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エリアテキストフィールド
     */
    private  BaseTextField getAreaTextField() {
      // IV-V1-2-1 削除開始
//        if (areaTextField == null) {
//            areaTextField = new BaseTextField();
//            areaTextField.setLimitLen(10, false);
//            areaTextField.setBounds(78, 31, 72, 25);
//            areaTextField.setEditable(false);
//        }
      // IV-V1-2-1 削除終了
      
      // IV-V1-2-1 変更行
      // return areaTextField;
      return null;
    }

    /**
     * <p>[概 要] ヘッダーパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ヘッダーパネル
     */
    private BasePanel getHeaderPanel() {
      // IV-V1-2-1 削除開始
//        if (headerPanel == null) {
//
//            headerPanel = new BasePanel();
//            headerPanel.setLayout(null);
//            headerPanel.setSize(1000, 87);
//
//            setubiGoukiLabel = new BaseLabel();
//            floorLabel = new BaseLabel();
//            billLabel = new BaseLabel();
//            scLabel = new BaseLabel();
//            areaLabel = new BaseLabel();
//            kenikiLabel = new BaseLabel();
//            taiouNoLabel = new BaseLabel();
//
//            taiouNoLabel.setText("対応番号：");
//            taiouNoLabel.setBounds(0, 0, 72, 25);
//            areaLabel.setText("エリア：");
//            areaLabel.setBounds(0, 31, 60, 25);
//            kenikiLabel.setText("県域：");
//            kenikiLabel.setBounds(156, 31, 48, 25);
//            scLabel.setText("サービスセンタ：");
//            scLabel.setBounds(288, 31, 108, 25);
//            billLabel.setText("ビル：");
//            billLabel.setBounds(540, 31, 48, 25);
//            floorLabel.setText("フロア：");
//            floorLabel.setBounds(0, 62, 60, 25);
//            setubiGoukiLabel.setText("設備・号器：");
//            setubiGoukiLabel.setBounds(156, 62, 84, 25);
//
//            headerPanel.add(taiouNoLabel, null);
//            headerPanel.add(areaLabel, null);
//            headerPanel.add(kenikiLabel, null);
//            headerPanel.add(scLabel, null);
//            headerPanel.add(billLabel, null);
//            headerPanel.add(floorLabel, null);
//            headerPanel.add(setubiGoukiLabel, null);
//            headerPanel.add(getTaiouNoTextField(), null);
//            headerPanel.add(getAreaTextField(), null);
//            headerPanel.add(getKenikiTextField(), null);
//            headerPanel.add(getScTextField(), null);
//            headerPanel.add(getBillTextField(), null);
//            headerPanel.add(getFloorTextField(), null);
//            headerPanel.add(getSetubiGoukiTextField(), null);
//        }
      // IV-V1-2-1 削除終了
      
      // IV-V1-2-1 変更行
      // return headerPanel;
      return null;
    }

    /**
     * <p>[概 要] 閉じるボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 閉じるボタン
     */
    private BaseButton getCloseButton() {
      // IV-V1-2-1 削除開始
//        if (closeButton == null) {
//            closeButton = new BaseButton();
//            closeButton.setText("閉じる");
//            closeButton.setLocation(894, 573);
//            closeButton.addActionListener(new CloseButtonActionAdapter(this));
//        }
      // IV-V1-2-1 削除終了
      
      // IV-V1-2-1 変更行
      // return closeButton;
      return null;
    }

    /**
     * <p>[概 要] テーブルのインスタンスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テーブル
     */
    private BaseTable getTable() {
      // IV-V1-2-1 削除開始
//        if (table == null) {
//            table = new BaseTable();
//            createTable(table);
//        }
      // IV-V1-2-1 削除終了
        
      // IV-V1-2-1 変更行
      // return table;
      return null;
    }

    /**
     * <p>[概 要] テーブルのインスタンスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テーブル
     */
    private BaseTable getTable2() {
      // IV-V1-2-1 削除開始
//        if (table2 == null) {
//            table2 = new BaseTable();
//            createTable(table2);
//            table2.setVisible(false);
//        }
      // IV-V1-2-1 削除終了
      
      // IV-V1-2-1 変更行
      // return table2;
      return null;
    }

    /**
     * <p>[概 要] 検索処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void search() {
      // IV-V1-2-1 削除開始
//        // スレッドの起動
//        // リクエストBOを取得
//        AbstractSupportRequestMsgBO req = getRequest(AbstractSupportRequestMsgBO.DESISION_TYPE_P_1);
//        // サーバ側処理を非同期で行うスレッド
//        SComEventThread thrd = new SComEventThread(this, req);
//        thrd.start();
     // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] FDC発行処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void fdcPublish() {
      // IV-V1-2-1 削除開始
//        // VB戻り値を初期化
//        vbReturn = null;
//        // VBアプリケーションを起動
//        showTroubleCardMake();
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] VBアプリケーションを呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void showTroubleCardMake() {
      // IV-V1-2-1 削除開始
//
//        // チェックされたテーブル行に対応するレコードを取得
//        Map record = null;
//        for (int i = 0; i < checkBoxList.size(); i++) {
//            if (((BaseCheckBox)checkBoxList.get(i)).isSelected()) {
//                record = (Map)res.getResult().get(i);
//                break;
//            }
//        }
//
//        // 故障カード作成画面への入力パラメータを設定
//        String[] param = {
//                "1",                                                               // 起動モード
//                "",                                                                // SOPHIA故障カードID
//                Integer.toString(cp.getEigyoCd()),                                 // 県域支店コード
//                Integer.toString(cp.getScCd()),                                    // サービスセンタコード
//                cp.getBillId(),                                                    // ビルID
//                //CWK2-0165PT2 修正開始
//                //(String)record.get(RelatedEquipListReqBO.HONTAI_SOTI_ID_KEY),      // 本体装置ID
//                //(String)record.get(RelatedEquipListReqBO.UTI_HONTAI_ID_KEY),       // 内訳本体ID
//                //(String)record.get(RelatedEquipListReqBO.KOUSEIHIN_INFO_ID_KEY),   // 構成品ID
//                StringUtil.toEmptyString(
//                        (String)record.get(RelatedEquipListReqBO.HONTAI_SOTI_ID_KEY)),      // 本体装置ID
//                StringUtil.toEmptyString(
//                        (String)record.get(RelatedEquipListReqBO.UTI_HONTAI_ID_KEY)),       // 内訳本体ID
//                StringUtil.toEmptyString(
//                        (String)record.get(RelatedEquipListReqBO.KOUSEIHIN_INFO_ID_KEY)),   // 構成品ID
//                //CWK2-0165PT2 修正終了
//                Integer.toString(getHakenCd(cp.getJohosbtCd())),                   // 発見別コード
//                "",                                                                // 警報種別名称１
//                "",                                                                // 警報内容名称１
//                "",                                                                // 警報発生日１
//                "",                                                                // 警報発生時間１
//                "",                                                                // 警報種別名称２
//                "",                                                                // 警報内容名称２
//                "",                                                                // 警報発生日２
//                "",                                                                // 警報発生時間２
//                "",                                                                // FDC番号
//                res.getUserId(),                                                   // 登録ユーザID
//                "",                                                                // 更新ユーザID
//                "",                                                                // 処理結果コード
//                "",                                                                // 処理結果詳細コード
//                ""                                                                 // 処理結果詳細
//        };
//
//        TroubleCardEventThread thrd = new TroubleCardEventThread(this, param);
//        thrd.start();
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 故障カード発行アプリケーションからの戻り値を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param returnCd 故障カード発行からの戻り値
     */
    public void vbCallBack(String[] returnCd) {
      // IV-V1-2-1 削除開始
//        // VB戻り値を格納
//        vbReturn = returnCd;
//
//        // 故障カード作成画面からの戻り値が正常だった場合。
//        if (vbReturn != null && vbReturn.length == 24 && vbReturn[23].equals("0")) {
//            if (cp.getFdcKidoFlg() == TroubleCardListCP.FDC_KIDO_FLG_RELATION) {
//                // 関連付けモードだった場合、関連済み故障カードを設定する。
//
//                TroubleCardPublishCP callBackCp = new TroubleCardPublishCP();
//
//                // CP格納用配列を作成
//                // カード番号
//                String[] cardNoArry = {(String)vbReturn[17]};
//                // SOPHIA故障カードID
//                String[] fdcIdArry  = {(String)vbReturn[1]};
//
//                callBackCp.setCardNo(cardNoArry);
//                callBackCp.setSophiaCardNo(fdcIdArry);
//                callBackCp.setFdcInfoNum(1);
//
//                parentFrame.troubleCardPublishCallBack(callBackCp);
//                closeActionPerformed();
//
//            } else {
//                // リクエストBOを取得
//                AbstractSupportRequestMsgBO req = getRequest(AbstractSupportRequestMsgBO.DESISION_TYPE_P_2);
//
//                // サーバ側処理を非同期で行うスレッド
//                SComEventThread thrd = new SComEventThread(this, req);
//                thrd.start();
//            }
//        } else {
//            // キャンセル等VB側の処理が終了した時に、画面を終了する。
//            closeActionPerformed();
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] リクエストBOに値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param desisionType メッセージＩＤ
     * @return リクエストメッセージ
     */
    private AbstractSupportRequestMsgBO getRequest(int desisionType) {
      // IV-V1-2-1 削除開始
//        // 返却用リクエストメッセージ
//        AbstractSupportRequestMsgBO request = null;
//
//        // 実行する機能により作成するBOを切り替える
//        if (desisionType == AbstractSupportRequestMsgBO.DESISION_TYPE_P_1) {
//            // 初期処理の場合
//
//            // リクエストＢＯを作成
//            RelatedEquipListReqBO req = new RelatedEquipListReqBO();
//
//            // 処理分岐区分を設定
//            req.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_1);
//            req.setTaiouId(cp.getTaiouId());
//            req.setKansiSetubiId(cp.getKanshiSetubiId());
//            req.setTaiouSotisbtCd(cp.getTaiouSotiSbtCd());
//            req.setEigyoCd(cp.getEigyoCd());
//            request = req;
//
//        } else {
//            // ＦＤＣ発行処理の場合
//            // リクエストＢＯを作成
//            TroubleCardPublishInsBO req = new TroubleCardPublishInsBO();
//
//            // 処理分岐区分を設定
//            req.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_2);
//
//            // リクエストに値を設定
//            req.setTaiouId(cp.getTaiouId());
//            req.setTaiouNo(cp.getTaiouNo());
//            req.setFdcNo(vbReturn[17]);
//            req.setSophiaTroubleCardId(vbReturn[1]);
//
//            request = req;
//        }
//
//        // 共通部分を設定
//        // 東西ＯＰＣ識別ＣＤをセット
//        request.setOpcSbtCd(cp.getOpcSbtCd());
//        // 送信元機能名をセット
//        request.setSenderFunctionName(FUNCTION_NAME);
      // IV-V1-2-1 削除終了
      
      // IV-V1-2-1 変更行
      // return request;
      return null;
    }

    /**
     * <p>[概 要] テーブルを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param target テーブル
     */
    private void createTable(BaseTable target) {
      // IV-V1-2-1 削除開始
//        // 行選択不可
//        target.setSelectionPolicy(JCTableEnum.SELECT_NONE);
//
//        target.setEnabled(true);
//        target.setLocation(12, 105);
//
//        // ヘッダ情報を取得
//        createTableHeader(target);
//
//        // テーブルのサイズを設定
//        target.setSize(TABLE_WIDTH, (ROW_HEIGHT * MAX_TABLE_ROW * ROW_GROUP_SIZE
//                                    + HEADER_ROW_HEIGHT * TABLE_COLUMN_HEADER.length));
//
//        // CWK2-0022 MA 修正行
////        setTableSpanned(target);
//        spannedRangeHeader(target);
//        target.repaint();
//        target.setVisible(true);
      // IV-V1-2-1 削除終了
    }

    // CWK2-0022 MA 追加開始
    /**
     * <p>[概 要] ヘッダのセル編集をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] CWK2-0022 MA対応により追加。</p>
     * @param target テーブル
     */
    private void spannedRangeHeader(BaseTable target) {
      // IV-V1-2-1 削除開始
//        target.addSpannedRange(new JCCellRange(0, 0, 1, 0));
//        target.addSpannedRange(new JCCellRange(0, 1, 1, 1));
//        target.addSpannedRange(new JCCellRange(0, 2, 1, 2));
//        target.addSpannedRange(new JCCellRange(0, 3, 1, 3));
//        target.addSpannedRange(new JCCellRange(0, 4, 1, 4));
//        target.addSpannedRange(new JCCellRange(0, 6, 1, 6));
      // IV-V1-2-1 削除終了
    }
    // CWK2-0022 MA 追加終了

    // CWK2-0022 MA 削除開始
//    /**
//     * <p>[概 要] テーブルの結合設定を行ないます。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] CWK2-0022 MA対応により削除。</p>
//     * @param targetTable 対象テーブル
//     */
//    private void setTableSpanned(BaseTable targetTable) {
//        /*
//         * 既存のセル結合を解除
//         */
//        Collection con = targetTable.getSpannedRanges();
//        if (con != null) {
//            Iterator itr = con.iterator();
//            while (itr.hasNext()) {
//                JCCellRange range = (JCCellRange)itr.next();
//                targetTable.removeSpannedRange(range);
//            }
//        }
//
//        /*
//         * ヘッダ部のセル結合を設定
//         */
//        targetTable.addSpannedRange(new JCCellRange(0, 0, 1, 0));
//        targetTable.addSpannedRange(new JCCellRange(0, 1, 1, 1));
//        targetTable.addSpannedRange(new JCCellRange(0, 2, 1, 2));
//        targetTable.addSpannedRange(new JCCellRange(0, 3, 1, 3));
//        targetTable.addSpannedRange(new JCCellRange(0, 4, 1, 4));
//        targetTable.addSpannedRange(new JCCellRange(0, 6, 1, 6));
//
//        /*
//         * 明細部の結合
//         */
//        if (res != null) {
//            int startRow = 0;
//            int endRow = 0;
//            startRow = TABLE_COLUMN_HEADER.length;
//            // 行グループの件数分繰り返す
//            for (int i = 0; i < res.getRecordCount(); i++) {
//                endRow = startRow + 1;
//                targetTable.addSpannedRange(new JCCellRange(startRow, 0, endRow, 0));
//                // スタート行数に行グループの行数を加えます。
//                startRow += targetTable.getTableRowGroup(i).getGroupRowCount();
//            }
//        }
//    }
    // CWK2-0022 MA 削除終了

    /**
     * <p>[概 要] テーブルのヘッダを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param target テーブル
     */
    private void createTableHeader(BaseTable target) {
      // IV-V1-2-1 削除開始
//        target.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
//
//        // ヘッダ行(複数行のヘッダをグループ化するためにBaseTableRowGroupを用いる)
//        BaseTableRowGroup headerGroup = new BaseTableRowGroup(TABLE_COLUMN_SIZE);
//
//        // ボーダーサイド。
//        int cellBorderSide;
//
//        // セルスタイル
//        BaseCellStyle cellStyle;
//
//        // データ行
//        BaseTableRow tablerow;
//
//        for (int i = 0; i < TABLE_COLUMN_HEADER.length; i++) {
//
//            // カラム数を指定して、行のインスタンスを作成
//            tablerow = new BaseTableRow(TABLE_COLUMN_SIZE);
//
//            for (int j = 0; j < TABLE_COLUMN_SIZE; j++) {
//                // 高さを決定
//                tablerow.setHeight(HEADER_ROW_HEIGHT);
//
//                // カラム名称をセット
//                tablerow.setValueAt(TABLE_COLUMN_HEADER[i][j], j);
//
//                // セルスタイルを作成し以下設定する。
//                cellStyle = new BaseCellStyle();
//
//                // カラムのボーダー設定変数を初期化
//                cellBorderSide = 0;
//
//                // 左右のボーダー有り。
//                cellBorderSide = cellBorderSide
//                                | JCTableEnum.BORDERSIDE_LEFT
//                                | JCTableEnum.BORDERSIDE_RIGHT;
//
//                if (i == 0) {
//                    // １行目なら上ボーダーあり
//                    cellBorderSide = cellBorderSide
//                                            | JCTableEnum.BORDERSIDE_TOP;
//                    if (j == 0 || j == 1 || j == 2 || j == 3 || j == 4 || j == 6) {
//                        cellBorderSide = cellBorderSide
//                        | JCTableEnum.BORDERSIDE_BOTTOM;
//                    }
//
//                } else if (i == TABLE_COLUMN_HEADER.length - 1) {
//                    // 最終行のときは下側にセルボーダーを設定。
//                    cellBorderSide = cellBorderSide
//                                    | JCTableEnum.BORDERSIDE_BOTTOM;
//                }
//
//                // 水平位置を中央に設定
//                cellStyle.setHorizontalAlignment(BaseLabel.CENTER);
//
//                // 垂直位置を中央に設定
//                cellStyle.setVerticalAlignment(BaseLabel.CENTER);
//
//                // カラムヘッダセルのボーダーサイド設定
//                cellStyle.setCellBorderSides(cellBorderSide);
//
//                // セルの編集不可に設定。
//                cellStyle.setEditable(false);
//
//                // セルボーダーの参考
//                // くぼんで表示されるボーダーを作成。 JCTableEnum.BORDER_ETCHED_IN
//                // 浮き出して表示されるボーダーを作成。JCTableEnum.BORDER_ETCHED_OUT
//                // 内部のセルおよびラベルがくぼんで表示されるフレームボーダーを作成。 JCTableEnum.BORDER_FRAME_IN
//                // 内部のセルおよびラベルがくぼんで表示されるボーダーを作成。 JCTableEnum.BORDER_IN
//                // 内部のセルおよびラベルが浮き出して表示されるフレームボーダーを作成。 JCTableEnum.BORDER_FRAME_OUT
//                // 内部のセルおよびラベルが浮き出して表示されるボーダーを作成。 JCTableEnum.BORDER_OUT
//                // 凹凸のないフレームボーダーを作成。 JCTableEnum.BORDER_PLAIN
//                // 幅の細いフレームボーダーを作成。 JCTableEnum.BORDER_THIN
//                // フレームボーダーを表示しない（デフォルト）。 JCTableEnum.BORDER_NONE
//
//                // スタイルをセット
//                tablerow.setCellStyleAt(cellStyle, j);
//            }
//
//            // 作成した行をヘッダーに設定
//            headerGroup.addTableRow(tablerow);
//        }
//
//        // カラムの幅を作成。
//        int[] columnWidth = {36, 72, 252, 36, 252, 36, 252, 36};
//        // テーブルにヘッダを追加。
//        target.setColumnHeader(headerGroup, columnWidth);
      // IV-V1-2-1 削除終了
    }

    // CWK2-0022 MA 追加開始
    /**
     * <p>[概 要] テーブルの明細行を初期化します。</p>
     * <p>[詳 細] テーブルデータの初期化、結合の解除を行います。</p>
     * <p>[備 考] 再表示契機で行います。</p>
     * CWK2-0022 MA追加
     * @param target テーブル
     */
    private void reInitialize(BaseTable target) {
      // IV-V1-2-1 削除開始
//        // テーブルデータを初期化します。
//        target.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
//        target.removeAllData();
//        checkBoxList.clear();
//
//        // 結合を外します。
//        // 明細部の結合です。
//        int startRow = 0;
//        // ヘッダの行数だけスタート行数に加えます。
//        startRow = TABLE_COLUMN_HEADER.length;
//
//        // スパンレンジ（セルの結合情報）をヘッダ以外の場合はセルの結合情報を削除します。
//        Collection con = target.getSpannedRanges();
//        if (con != null) {
//            Iterator itr = con.iterator();
//            while (itr.hasNext()) {
//                JCCellRange range = ( JCCellRange )itr.next();
//                if (range.start_row >= startRow) {
//                    target.removeSpannedRange(range);
//                }
//            }
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] データ行のセル編集をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] CWK2-0022 MA対応により追加。</p>
     * @param target テーブル
     */
    private void spannedRangeData(BaseTable target) {
      // IV-V1-2-1 削除開始
//        // 明細部の結合です。
//        int startRow = 0;
//        int endRow = 0;
//        // ヘッダの行数だけスタート行数に加えます。
//        startRow = TABLE_COLUMN_HEADER.length;
//
//        if (res != null) {
//            // 行グループの件数分繰り返す
//            for (int i = 0; i < res.getRecordCount(); i++) {
//                endRow = startRow + ROW_GROUP_SIZE - 1;
//                // 結合を設定します。
//                target.addSpannedRange(new JCCellRange(startRow, 0, endRow, 0));
//                // スタート行数に行グループの行数を加えます。
//                startRow += target.getTableRowGroup(i).getGroupRowCount();
//            }
//        }
      // IV-V1-2-1 削除終了
    }
    // CWK2-0022 MA 追加終了

    /**
     * <p>[概 要] テーブルの明細行を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void createTableData() {
      // IV-V1-2-1 削除開始
//        // 可視テーブル
//        final BaseTable viewTable;
//        // バッファテーブル
//        final BaseTable bufferTable;
//
//        if (table.isVisible()) {
//            viewTable = table;
//            bufferTable = table2;
//        } else {
//            viewTable = table2;
//            bufferTable = table;
//        }
//
//        // CWK2-0022 MA 修正行
////        bufferTable.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
//        reInitialize(bufferTable);
//
//        // レスポンスからデータリストを取得
//        List tableData = res.getResult();
//
//        // ボーダーサイド。
//        int cellBorderSide = 0;
//
//        // セルスタイル
//        BaseCellStyle cellStyle;
//
//        // 明細行グループ
//        BaseTableRowGroup rowGroup = null;
//
//        // データ行
//        BaseTableRow tablerow;
//
//        // 取得したレコード数のループ
//        List tableRows = new ArrayList();
//        for (int i = 0; i < res.getRecordCount(); i++) {
//
//            // 行グループを設定
//            rowGroup = new BaseTableRowGroup(TABLE_COLUMN_SIZE, ROW_GROUP_SIZE, INCREMENT_GAP);
//            // レコード情報を取得
//            HashMap record = (HashMap)tableData.get(i);
//            // 最大文字数をカラムのサイズを超える文字列を分割し、複数行表示させる。
//            //CWK2-0165PT2 修正開始
//            //String[][] splitString =
//            //        {StringSplitter.split(SComFomatter.n2FullDisp((String)record.get(TABLE_DATA_GET_KEYS[2])), 40),
//            //         StringSplitter.split(SComFomatter.n2FullDisp((String)record.get(TABLE_DATA_GET_KEYS[4])), 40),
//            //         StringSplitter.split(SComFomatter.n2FullDisp((String)record.get(TABLE_DATA_GET_KEYS[6])), 40)};
//            String[][] splitString =
//                    {StringSplitter.split(
//                            convertDispValue((String)record.get(RelatedEquipListReqBO.HONTAI_SOTI_ID_KEY),
//                                    (String)record.get(TABLE_DATA_GET_KEYS[2]),
//                                    (String)record.get(TABLE_DATA_GET_KEYS[2]),
//                                    FULL_QUESTION,
//                                    40,
//                                    FULL_HYPHEN), 40),
//                     StringSplitter.split(
//                            convertDispValue((String)record.get(RelatedEquipListReqBO.UTI_HONTAI_ID_KEY),
//                                    (String)record.get(TABLE_DATA_GET_KEYS[4]),
//                                    (String)record.get(TABLE_DATA_GET_KEYS[4]),
//                                    FULL_QUESTION,
//                                    40,
//                                    FULL_HYPHEN), 40),
//                     StringSplitter.split(
//                            convertDispValue((String)record.get(RelatedEquipListReqBO.KOUSEIHIN_INFO_ID_KEY),
//                                    (String)record.get(TABLE_DATA_GET_KEYS[6]),
//                                    (String)record.get(TABLE_DATA_GET_KEYS[6]),
//                                    FULL_QUESTION,
//                                    40,
//                                    FULL_HYPHEN), 40)};
//            //CWK2-0165PT2 修正終了
//            // 行グループのループ
//            for (int k = 0; k < ROW_GROUP_SIZE; k++) {
//
//                // カラム数を指定して、行のインスタンスを作成
//                tablerow = new BaseTableRow(TABLE_COLUMN_SIZE);
//                // 高さを決定
//                tablerow.setHeight(ROW_HEIGHT);
//
//                // カラム数のループ
//                for (int j = 0; j < TABLE_COLUMN_SIZE; j++) {
//
//                    if (rowGroup.getGroupRowCount() == 0) {
//                        // データをセット
//                        if (j == 0) {
//                            // １列目だった場合チェックボックスを配置
//                            // パネルを作成
//                            // チェックボックスを作成。
//                            BaseCheckBox checkBox = new BaseCheckBox();
//                            // チェックボックスを非選択状態に設定
//                            checkBox.setSelected(false);
//                            // チェックボックスを透明化に設定
//                            checkBox.setOpaque(false);
//                            // チェックボックスにアクションを追加
//                            checkBox.addItemListener(new ItemListener() {
//                                public void itemStateChanged(ItemEvent e) {
//                                    changeCheckCount(e.getStateChange());
//                                }
//                            });
//                            // サイズを設定
//                            checkBox.setSize(20, 15);
//                            // チェックボックスをリストに格納
//                            checkBoxList.add(checkBox);
//                            // パネルをアイテムに設置
//                            tablerow.setValueAt(checkBox, j);
//                        } else if (j == 1) {
//                            // 1列目はフロアを表示する。
//                            //CWK2-0165PT2 修正開始
//                            //tablerow.setValueAt(SComFomatter.n2HalfDisp(record.get(TABLE_DATA_GET_KEYS[1])), j);
//                            tablerow.setValueAt(
//                                    convertDispValue((String)record.get(RelatedEquipListReqBO.HONTAI_SOTI_ID_KEY),
//                                        (String)record.get(TABLE_DATA_GET_KEYS[2]),
//                                        (String)record.get(TABLE_DATA_GET_KEYS[1]),
//                                        FULL_QUESTION,
//                                        5,
//                                        FULL_HYPHEN), j);
//                            //CWK2-0165PT2 修正終了
//
//                        } else if (j == 2) {
//                            // 2列目
//                            if (splitString[0].length > k) {
//                                tablerow.setValueAt(SComFomatter.n2FullDisp(splitString[0][k]), j);
//                            }
//                        } else if (j == 4) {
//                            // 4列目
//                            if (splitString[1].length > k) {
//                                tablerow.setValueAt(SComFomatter.n2FullDisp(splitString[1][k]), j);
//                            }
//                        } else if (j == 6) {
//                            // 6列目
//                            if (splitString[2].length > k) {
//                                tablerow.setValueAt(SComFomatter.n2FullDisp(splitString[2][k]), j);
//                            }
//                        //CWK2-0165PT2 追加開始
//                        } else if (j == 3) {
//                            tablerow.setValueAt(
//                                    convertDispValue((String)record.get(RelatedEquipListReqBO.HONTAI_SOTI_ID_KEY),
//                                        (String)record.get(TABLE_DATA_GET_KEYS[2]),
//                                        (String)record.get(TABLE_DATA_GET_KEYS[3]),
//                                        HALF_QUESTION,
//                                        4,
//                                        HALF_HYPHEN), j);
//                        } else if (j == 5) {
//                            tablerow.setValueAt(
//                                    convertDispValue((String)record.get(RelatedEquipListReqBO.UTI_HONTAI_ID_KEY),
//                                        (String)record.get(TABLE_DATA_GET_KEYS[4]),
//                                        (String)record.get(TABLE_DATA_GET_KEYS[5]),
//                                        HALF_QUESTION,
//                                        4,
//                                        HALF_HYPHEN), j);
//                        } else if (j == 7) {
//                            tablerow.setValueAt(
//                                    convertDispValue((String)record.get(RelatedEquipListReqBO.KOUSEIHIN_INFO_ID_KEY),
//                                        (String)record.get(TABLE_DATA_GET_KEYS[6]),
//                                        (String)record.get(TABLE_DATA_GET_KEYS[7]),
//                                        HALF_QUESTION,
//                                        4,
//                                        HALF_HYPHEN), j);
//                        //CWK2-0165PT2 追加終了
//                        } else {
//                            // データをセルにセット
//                            tablerow.setValueAt(SComFomatter.n2HalfDisp(record.get(TABLE_DATA_GET_KEYS[j])), j);
//                        }
//                    } else {
//                        if (j == 2) {
//                            // 2列目
//                            if (splitString[0].length > k) {
//                                tablerow.setValueAt(splitString[0][k], j);
//                            }
//                        } else if (j == 4) {
//                            // 4列目
//                            if (splitString[1].length > k) {
//                                tablerow.setValueAt(splitString[1][k], j);
//                            }
//                        } else if (j == 6) {
//                            // 6列目
//                            if (splitString[2].length > k) {
//                                tablerow.setValueAt(splitString[2][k], j);
//                            }
//                        }
//                    }
//
//                    // セルスタイルを作成し以下設定する。
//                    cellStyle = new BaseCellStyle();
//
//                    // カラムのボーダー設定変数
//                    cellBorderSide = 0;
//
//                    // 行グループ内の一行目なら上ボーダーあり
//                    if (rowGroup.getGroupRowCount() == 0) {
//                        cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_TOP;
//                    // 行グループ内の最後の行なら下ボーダーあり
//
//                    } else {
//                        cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_BOTTOM;
//                    }
//                    // 左右のボーダー有り。
//                    cellBorderSide = cellBorderSide
//                                    | JCTableEnum.BORDERSIDE_LEFT
//                                    | JCTableEnum.BORDERSIDE_RIGHT;
//
//                    // ボーダーサイド設定
//                    cellStyle.setCellBorderSides(cellBorderSide);
//                    // セルの編集可不可設定
//                    if (j == 0) {
//                        // チェックボックスの場合はセルの編集を可能にする
//                        cellStyle.setEditable(true);
//
//                    } else {
//                        // チェックボックス以外の場合はセルの編集を不可にする
//                        cellStyle.setEditable(false);
//                    }
//
//                    // 垂直位置の設定
//                    if (j == 2 || j == 4 || j == 6) {
//                        // 2,4,6列目の場合は垂直位置を上に設定。
//                        cellStyle.setVerticalAlignment(BaseLabel.TOP);
//                    } else {
//                        // 垂直位置を中央に設定
//                        cellStyle.setVerticalAlignment(BaseLabel.CENTER);
//                    }
//
//                    // 水平位置の指定
//                    if (j == 3 || j == 5 || j == 7) {
//                        // 3,5,7列目の場合は水平位置を右に設定。
//                        cellStyle.setHorizontalAlignment(BaseLabel.RIGHT);
//                    } else  {
//                        // 水平位置を左に設定
//                        cellStyle.setHorizontalAlignment(BaseLabel.LEFT);
//                    }
//
//                    // セルボーダーの参考
//                    // くぼんで表示されるボーダーを作成。 JCTableEnum.BORDER_ETCHED_IN
//                    // 浮き出して表示されるボーダーを作成。JCTableEnum.BORDER_ETCHED_OUT
//                    // 内部のセルおよびラベルがくぼんで表示されるフレームボーダーを作成。 JCTableEnum.BORDER_FRAME_IN
//                    // 内部のセルおよびラベルがくぼんで表示されるボーダーを作成。 JCTableEnum.BORDER_IN
//                    // 内部のセルおよびラベルが浮き出して表示されるフレームボーダーを作成。 JCTableEnum.BORDER_FRAME_OUT
//                    // 内部のセルおよびラベルが浮き出して表示されるボーダーを作成。 JCTableEnum.BORDER_OUT
//                    // 凹凸のないフレームボーダーを作成。 JCTableEnum.BORDER_PLAIN
//                    // 幅の細いフレームボーダーを作成。 JCTableEnum.BORDER_THIN
//                    // フレームボーダーを表示しない（デフォルト）。 JCTableEnum.BORDER_NONE
//
//                    // スタイルをセット
//                    tablerow.setCellStyleAt(cellStyle, j);
//                }
//
//                // 行グループに登録
//                rowGroup.addTableRow(tablerow);
////                tableRows.add(tablerow);
//            }
//            // テーブルに追加。
//            //bufferTable.addTableRowGroup(rowGroup);
//            tableRows.add(rowGroup);
//        }
//        bufferTable.addTableRowGroups(tableRows);
//        // CWK2-0022 MA 修正行
////        setTableSpanned(bufferTable);
//        spannedRangeData(bufferTable);
//        viewTable.removeAllData();
//
//        // AWTイベントディスパッチスレッドで非同期的に実行
//        SwingUtilities.invokeLater(new Runnable() {
//            public void run() {
//                viewTable.setVisible(false);
//                bufferTable.setVisible(true);
//            }
//        });
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] チェックボックス選択個数を更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param state チェックボックス選択区分
     */
    private void changeCheckCount(int state) {
      // IV-V1-2-1 削除開始
//        // チェックボックス選択区分の判定
//        if (state == ItemEvent.SELECTED) {
//            // 選択の場合、他のチェックを外す
//            for (int i = 0; i < checkBoxList.size(); i++) {
//                if (((BaseCheckBox)checkBoxList.get(i)).isSelected()) {
//                    if (((BaseCheckBox)checkBoxList.get(i)).isFocusOwner()) {
//                        // 今選択した行のチェックボックスは何もしない
//                    } else {
//                        ((BaseCheckBox)checkBoxList.get(i)).setSelected(false);
//                    }
//                }
//            }
//            checkCount = 1;
//        } else {
//            // 非選択の場合
//            checkCount--;
//        }
//
//        // ボタン制御を行う
//        if (checkCount == 1) {
//            if (iniFileExistFlg) {
//                // 設備管理側故障カード登録APがインストールされていればボタンを活性化
//                getFdcPublicButton().setEnabled(true);
//            } else {
//                // 設備管理側故障カード登録APがインストールされていなければボタンを非活性化
//                getFdcPublicButton().setEnabled(false);
//            }
//        } else {
//            getFdcPublicButton().setEnabled(false);
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 前画面のインスタンスとのパラメータを受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame 前画面のインスタンス
     * @param parameter 前画面から受け取った画面間パラメータ
     */
    public void receiveParameter(AbstractFrame newParentFrame, Object parameter) {
      // IV-V1-2-1 削除開始
//        if (newParentFrame != null) {
//            // 呼び出し元フレームを格納
//            parentFrame = (TroubleCardListCL)newParentFrame;
//            // 呼び出し元フレームをロックする
//            parentFrame.setEnabled(false);
//        }
//        receiveParameter(parameter);
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 呼び元の画面からパラメータを受け取ります。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parameter パラメータ
     */
    public void receiveParameter(Object parameter) {
      // IV-V1-2-1 削除開始
//        if (parameter != null) {
//            // 画面間パラメータを格納
//            cp = (TroubleCardPublishCP)parameter;
//            // コンポーネントに値を設定
//            setComponentValue();
//        }
//
//        // 検索を実行
//        search();
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 画面間パラメータを各コンポーネントに設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setComponentValue() {
      // IV-V1-2-1 削除開始
//        taiouNoTextField.setText(SComFomatter.n2HalfDisp(cp.getTaiouNo()));
//        areaTextField.setText(SComFomatter.n2FullDisp(cp.getArea()));
//        kenikiTextField.setText(SComFomatter.n2FullDisp(cp.getKeniki()));
//        scTextField.setText(SComFomatter.n2FullDisp(cp.getSc()));
//        billTextField.setText(SComFomatter.n2FullDisp(cp.getBill()));
//        floorTextField.setText(SComFomatter.n2HalfDisp(cp.getFloor()));
//        //CWK2-0083PT2 修正開始
//        ////setubiGoukiTextField.setText(StringUtil.rightPadding(cp.getSetubi(), " ", 61)
//        ////+ StringUtil.leftPadding(Integer.toString(cp.getGoki()), " ", 19));
//        //setubiGoukiTextField.setText(StringUtil.rightPadding(SComFomatter.n2FullDisp(cp.getSetubi()), " ", 61) + cp.getGoki());
//        // 設備名称 + 号器の編集
//        int intGoki = cp.getGoki();
//        String goki;
//        if (intGoki == NullValueConstants.INT_NULL) {
//            goki = "";
//        } else {
//            goki = Integer.toString(intGoki);
//        }
//        setubiGoukiTextField.setText(StringUtil.rightPadding(cp.getSetubi(), " ", 61)
//                + " " + StringUtil.leftPadding(goki, " ", 4));
//        //CWK2-0083PT2 修正終了
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 激甚フラグチェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param opcSbtCd 東西OPC識別コード
     * @return チェック結果
     */
    private boolean isGekijin(int opcSbtCd) {
      // IV-V1-2-1 削除開始
//        if ((opcSbtCd == OpsSbtCdConstants.EAST
//            && ClientCommonInfo.getInstance().getEastOpcSvreFlag() == GekijinFlgConstants.CHANGE_DELIVERY)
//            || (opcSbtCd == OpsSbtCdConstants.WEST
//                && ClientCommonInfo.getInstance().getWestOpcSvreFlag() == GekijinFlgConstants.CHANGE_DELIVERY)) {
//            SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
//            dialog = BaseDialog.createDialog(this,
//                    this.getTitle(),
//                    sdf.format(new Date()),
//                    DialogConstants.BUTTON_KIND_OK,
//                    DialogConstants.MESSAGE_KIND_ERROR,
//                    "CZ00116");
//
//            // ダイアログを表示します。
//            dialog.showDialog();
//            return true;
//        }
      // IV-V1-2-1 削除終了
        return false;
    }

    /**
     * <p>[概 要] 情報種別ＣＤから発見別ＣＤを取得します。</p>
     * <p>[詳 細] 発見別ＣＤと情報種別ＣＤのマッピングを定義します。<br>
     *            不明な情報種別CDな場合、-1を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param johoSbtCd 情報種別ＣＤ
     * @return 発見別ＣＤ
     */
    private int getHakenCd(int johoSbtCd) {
      // IV-V1-2-1 削除開始
//        switch (johoSbtCd) {
//            case JohosbtCdConstants.ALARM:
//                // 「警報」だった場合「警報」を表す発見別CDを返す
//                return SophiaHakenCdConstants.KEIHOU;
//
//            case JohosbtCdConstants.DECLARATION:
//                // 「申告」だった場合「申告」を表す発見別CDを返す
//                return SophiaHakenCdConstants.SINKOKU;
//
//            case JohosbtCdConstants.INQUIRY:
//                // 「問い合わせ」だった場合「申告」を表す発見別CDを返す
//                return SophiaHakenCdConstants.SINKOKU;
//
//            case JohosbtCdConstants.WORK_DISCOVERY:
//                // 「作業発見」だった場合「作業」を表す発見別CDを返す
//                return SophiaHakenCdConstants.SAGYOU;
//
//            default:
//                // 不明な情報種別CDだった場合、-1を返します。
//                return -1;
//        }
      // IV-V1-2-1 削除終了
      
      // IV-V1-2-1 追加行
      return Integer.MIN_VALUE;
    }

    /**
     * <p>[概 要] 並べ替えを実行します。</p>
     * <p>[詳 細] リストが空である、または要素数が１の場合はソートを行ないません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param source 並べ替え前のリスト
     * @return 並べ替え後のリスト
     */
    private List sort(List source) {
      // IV-V1-2-1 削除開始
//      
//        // CWK2-0075FC 修正開始
////        // 並べ替え実行オブジェクト
////        SortUtil sortObj = null;
//        // CWK2-0075FC 修正終了
//
//        // 結果返却用リスト
//        List returnList = null;
//
//        // 並べ替えの必要があるかどうかを判定
//        if (source != null && source.size() >= 2) {
//            // CWK2-0075FC 修正開始
////            sortObj = new SortUtil();
////            sortObj.addAscOrder(RelatedEquipListReqBO.HONTAI_KIKI_CD_KEY);
////            sortObj.addAscOrder(RelatedEquipListReqBO.UTI_HINTAI_KIKI_CD_KEY);
////            sortObj.addAscOrder(RelatedEquipListReqBO.KOUSEIHIN_KIKI_CD_KEY);
////            returnList = sortObj.sort(source);
//            returnList = sortThisFuncOnly(source);
//            // CWK2-0075FC 修正終了
//        } else {
//            returnList = source;
//        }
//
//        if (MHH.isDebug()) {
//            for (int i = 0; i < returnList.size(); i++) {
//                Map record = (Map)returnList.get(i);
//                Object[] keys = record.keySet().toArray();
//                StringBuffer strb = new StringBuffer();
//                strb.append("◆RECORD:").append(i + 1).append("\t");
//                for (int j = 0; j < keys.length; j++) {
//                   strb.append("【").append((String)keys[j])
//                       .append(" : ")
//                       //CWK2-0165PT2 修正開始
//                       //.append(record.get(keys[j]).toString())
//                       .append((String)record.get(keys[j]))
//                       //CWK2-0165PT2 修正終了
//                       .append("】");
//                }
//                MHH.debug(strb.toString());
//            }
//        }
      // IV-V1-2-1 削除終了
      
      // IV-V1-2-1 変更行
      // return returnList;
      return null;
    }

    /**
     * <p>[概 要] 並べ替えを実行します。</p>
     * <p>[詳 細] 本体機器コード、号器、内訳機器コード、内訳ユニット、構成品機器コード、構成品ユニットの<br>
     *            昇順で並べ替えをします。</p>
     * <p>[備 考] オブジェクトはすべてString型で返却されていますが、<br>
     *            HONTAI_SOTI_GOKI_KEY,UTI_HONTAI_UNIT_KEY,KOUSEIHIN_UNIT_KEYは<br>
     *            数値項目として(ハイフンやハテナは除く)処理します。</p>
     * CWK2-0075 FC バグ修正により追加
     * @param source 並べ替え前のリスト
     * @return 並べ替え後のリスト
     */
    private List sortThisFuncOnly(List source) {
      // IV-V1-2-1 削除開始
//        String[] key = {RelatedEquipListReqBO.HONTAI_KIKI_CD_KEY,
//                RelatedEquipListReqBO.HONTAI_SOTI_GOKI_KEY,
//                RelatedEquipListReqBO.UTI_HINTAI_KIKI_CD_KEY,
//                RelatedEquipListReqBO.UTI_HONTAI_UNIT_KEY,
//                RelatedEquipListReqBO.KOUSEIHIN_KIKI_CD_KEY,
//                RelatedEquipListReqBO.KOUSEIHIN_UNIT_KEY};
//
//        // 本体機器コードで並べ替えます。
//        for (int i = 0; i < source.size() - 1; i++) {
//            for (int j = 0; j < source.size() - 1 - i; j++) {
//                // 比較対象の情報を取得します。
//                Map preMp = (Map) source.get(j);
//                Map nxtMp = (Map) source.get(j + 1);
//
//                // オブジェクトを比較し、ソートします。
//                compareString(source, preMp, nxtMp, (j + 1), key, 0);
//            }
//        }
//
//        if (MHH.isDebug()) {
//            for (int i = 0; i < source.size(); i++) {
//                Map record = (Map)source.get(i);
//                Object[] keys = record.keySet().toArray();
//                StringBuffer strb = new StringBuffer();
//                strb.append("◆RECORD:").append(i + 1).append("\t");
//                for (int j = 0; j < keys.length; j++) {
//                   strb.append("【").append((String)keys[j])
//                       .append(" : ")
//                       //CWK2-0019PT2 修正開始
//                       //.append(record.get(keys[j]).toString())
//                       .append((String)record.get(keys[j]))
//                       //CWK2-0019PT2 修正終了
//                       .append("】");
//                }
//                MHH.debug(strb.toString());
//            }
//        }
      // IV-V1-2-1 削除終了
      
      // IV-V1-2-1 変更行
      // return source;
      return null;
    }

    /**
     * <p>[概 要] Mapから情報を取得します。</p>
     * <p>[詳 細] StringはString型で、数値型はInteger型で戻します。</p>
     * <p>[備 考] 情報は必ず存在することを前提条件とします。<br>
     *            パラメータをString型以外で取得するロジックに変更する際に修正してください。</p>
     * CWK2-0075 FC バグ修正により追加
     * @param mp レコード情報
     * @param key Mapから情報を取得するためのキー
     * @param form 戻りの型
     * @return 並べ替え後のリスト
     */
    private Object convert2Object(Map mp, String key, String form) {
      // IV-V1-2-1 削除開始
//        if ("String".equals(form)) {
//            return (String) mp.get(key);
//        } else if ("Integer".equals(form)) {
//            String wkCd = (String) mp.get(key);
//            if (wkCd.indexOf("-") != -1 || wkCd.indexOf("?") != -1) {
//                // ユニットCDも号器も2桁までの整数なので、MAX値を設定します。
//                return new Integer(999);
//            } else {
//                return new Integer(wkCd);
//            }
//        }
//        // 上記以外の場合は保証しないため、空文字を返却します。(戻り値が必要なため用意)
      // IV-V1-2-1 削除終了
      
      // IV-V1-2-1 変更行
      // return "";
      return null;
    }

    /**
     * <p>[概 要] 文字列の比較をします。</p>
     * <p>[詳 細] String型のみの対応で、昇順にソートします。</p>
     * <p>[備 考] String型の後には必ずIntegerが呼ばれる仕様なので、<br>
     *            仕様に偏ったメソッドとします。</p>
     * CWK2-0075 FC バグ修正により追加
     * @param source リスト情報
     * @param preMp 比較元Map情報
     * @param nxtMp 比較先Map情報
     * @param nxtCnt 比較先Map格納カウント(Listの添字)
     * @param key Mapから情報を取得するためのキー
     * @param keyCnt キーを呼び出すためのカウント
     */
    private void compareString(List source, Map preMp, Map nxtMp, int nxtCnt, String[] key, int keyCnt) {
      // IV-V1-2-1 削除開始
//        if (keyCnt == 6) {
//            // 比較対象は6カラムなので、比較せずに終了
//            return;
//        }
//
//        String preStr = (String) convert2Object(preMp, key[keyCnt], "String");
//        String nxtStr = (String) convert2Object(nxtMp, key[keyCnt], "String");
//
//        if (preStr.compareTo(nxtStr) > 0) {
//            source.remove(nxtCnt);
//            source.add(nxtCnt - 1, nxtMp);
//        } else if (preStr.compareTo(nxtStr) == 0) {
//            compareInteger(source, preMp, nxtMp, nxtCnt, key, (keyCnt + 1));
//        }
//        return;
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 文字列の比較をします。</p>
     * <p>[詳 細] String型のみの対応で、昇順にソートします。</p>
     * <p>[備 考] String型の後には必ずIntegerが呼ばれる仕様なので、<br>
     *            仕様に偏ったメソッドとします。</p>
     * CWK2-0075 FC バグ修正により追加
     * @param source リスト情報
     * @param preMp 比較元Map情報
     * @param nxtMp 比較先Map情報
     * @param nxtCnt 比較先Map格納カウント(Listの添字)
     * @param key Mapから情報を取得するためのキー
     * @param keyCnt キーを呼び出すためのカウント
     */
    private void compareInteger(List source, Map preMp, Map nxtMp, int nxtCnt, String[] key, int keyCnt) {
      // IV-V1-2-1 削除開始
//        if (keyCnt == 6) {
//            // 比較対象は6カラムなので、比較せずに終了
//            return;
//        }
//
//        Integer preInt = (Integer) convert2Object(preMp, key[keyCnt], "Integer");
//        Integer nxtInt = (Integer) convert2Object(nxtMp, key[keyCnt], "Integer");
//
//        if (preInt.compareTo(nxtInt) > 0) {
//            source.remove(nxtCnt);
//            source.add(nxtCnt - 1, nxtMp);
//        } else if (preInt.compareTo(nxtInt) == 0) {
//            compareString(source, preMp, nxtMp, nxtCnt, key, (keyCnt + 1));
//        }
//        return;
      // IV-V1-2-1 削除終了
    }

    //CWK2-0165PT2 追加開始
    /**
     * <p>[概 要] 親子判定が正しく無い項目に対して、指定文字の繰り返し文字列を返却する。</p>
     * <p>[詳 細] 取得情報が外部結合の場合用の親子判定。</p>
     * <p>[備 考] 特にありません。</p>
     * @param strKey1 親キー項目値
     * @param strKey2 子キー項目値
     * @param strVal1 子設定値
     * @param strVal2 繰り返し文字
     * @param iStrCnt 繰り返し文字数
     * @param strVal3 null値の置き換え文字
     * @return 判定結果
     */
    private static final String convertDispValue(String strKey1,
                                                String strKey2,
                                                String strVal1,
                                                String strVal2,
                                                int iStrCnt,
                                                String strVal3) {
      // IV-V1-2-1 削除開始
//        if ((strKey1 != null && !strKey1.equals(""))
//                && (strKey2 == null || strKey2.equals(""))) {
//            // 設定値が異常な場合は対象外。
//            if ((strVal2 == null || strVal2.equals(""))
//                    || (iStrCnt <= 0)) {
//                return null;
//            }
//            // 繰り返し文字を繰り返し文字数分 連結する。
//            StringBuffer strbWork = new StringBuffer();
//            for (int i = 0; i < iStrCnt; i++) {
//                strbWork.append(strVal2);
//            }
//            return strbWork.toString();
//        }
      // IV-V1-2-1 削除終了
      
      // IV-V1-2-1 変更行
      // return (strVal1 == null || strVal1.length() == 0) ? strVal3 : strVal1;
      return null;
    }
    //CWK2-0165PT2 追加終了

    // CWK2-0022 MA 追加開始
    /**
     * <p>[概 要] エラーダイアログを出します。</p>
     * <p>[詳 細] Exceptionを受け取りエラーログを出します。</p>
     * <p>[備 考] CWK2-0022 MA 対応により追加。</p>
     * @param e Exception（エラー）
     */
    private void setErrorMsgDlg(Exception e) {
      // IV-V1-2-1 削除開始
//        // ログ出力します。
//        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
//        logHelper.setExecutorName(this.getTitle());
//        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
//        logHelper.setMessageId(SYSTEM_ERROR_LOG);
//        logHelper.setException(e);
//        logHelper.writeLog();
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 処理完了時のダイアログを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] CWK2-0022 MA 対応により追加。</p>
     * @return ダイアログ
     */
    public BaseDialog resultDialog() {
      // IV-V1-2-1 削除開始
//        if (errorFlg) {
//            return systemErrorDialog;
//        }
//        errorFlg = false;
      // IV-V1-2-1 削除終了
        return null;
    }
    // CWK2-0022 MA 追加終了
}

/*
 * $Log: TroubleCardPublishCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

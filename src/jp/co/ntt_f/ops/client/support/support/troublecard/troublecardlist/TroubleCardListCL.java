package jp.co.ntt_f.ops.client.support.support.troublecard.troublecardlist;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.io.FileInputStream;
//CWK2-0089 SI3 修正開始
import java.io.IOException;
//CWK2-0089 SI3 修正終了
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import javax.swing.AbstractButton;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.SwingUtilities;

import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
// CWK2-0069SP 追加開始
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
// CWK2-0069SP 追加終了
// CWK2-0021 MA 追加行
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
//CWK2-0089 SI3 修正開始
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
//CWK2-0089 SI3 修正終了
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
// CWK2-0021 MA 削除行
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.support.base.AbstractSupportFrame;
import jp.co.ntt_f.ops.client.support.common.IMessageReceiver;
// CWK2-0021 MA 追加行
import jp.co.ntt_f.ops.client.support.common.IMsgDialogCallBack;
import jp.co.ntt_f.ops.client.support.common.IParameterReceiver;
import jp.co.ntt_f.ops.client.support.common.IVbCallBack;
import jp.co.ntt_f.ops.client.support.common.SComEventThread;
import jp.co.ntt_f.ops.client.support.common.SComTableRowGroupActionListener;
import jp.co.ntt_f.ops.client.support.common.SortUtil;
import jp.co.ntt_f.ops.client.support.common.StringSplitter;
import jp.co.ntt_f.ops.client.support.common.TroubleCardEventThread;
import jp.co.ntt_f.ops.client.support.support.supportbasic.common.SupportBasicTroubleRelatedCP;
import jp.co.ntt_f.ops.client.support.support.troublecard.troublecardpublish.ITroubleCardPublishCallBack;
import jp.co.ntt_f.ops.client.support.support.troublecard.troublecardpublish.TroubleCardPublishCL;
import jp.co.ntt_f.ops.client.support.support.troublecard.troublecardpublish.TroubleCardPublishCP;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
//CWK2-0083PT2 追加
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.SophiaHakenCdConstants;
import jp.co.ntt_f.ops.common.constants.SophiaHakenNmConstants;
import jp.co.ntt_f.ops.common.constants.TcardUmFlgConstants;
import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;
import jp.co.ntt_f.ops.message.cs.support.troublecard.troublecardlist.TroubleCardChangeBO;
import jp.co.ntt_f.ops.message.cs.support.troublecard.troublecardlist.TroubleCardListGetBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

// IV-V1-2-1 削除開始
// import com.klg.jclass.table.JCCellRange;
// import com.klg.jclass.table.JCTableEnum;
// IV-V1-2-1 削除終了

/**
 * <p>[概 要] 故障カード一覧画面です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
 * <p>[履 歴] 2006/02/17 CWK2-0089 SI3 対応。
 *            2006/04/17 CWK2-0069 SP  対応。
 *            2006/06/03 CWK2-0083 PT2 対応。
 *            2006/06/15 CWK2-0154 PT2 対応。
 *            2006/06/20 CWK2-0165 PT2 対応。
 *            2006/07/20 CWK2-0021 MA  対応。
 *            2006/12/20 v2_2-15 変更。
 *            2008/05/09 故障管理ID:0000219 対応。
 *            2026/03/09 IV-V1-2-1 削除</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩 初版
 * @author 2006/02/17 武正 貴嗣 CWK2-0089 SI3
 * @author 2006/04/17 中村 哲也 CWK2-0069 SP
 * @author 2006/06/03 内海 淳   CWK2-0083 PT2 対応
 * @author 2006/06/15 武正 貴嗣 CWK2-0154 PT2 対応
 * @author 2006/06/20 内海 淳   CWK2-0165 PT2 対応
 * @author 2006/07/20 山口 優   CWK2-0021 MA  対応
 * @author 2006/12/20 田中 正晃 v2_2-15 変更
 * @author 2008/05/09 阿部 雄太 故障管理ID:0000219 対応
 * @author 2026/03/09 西川 徹   IV-V1-2-1 削除
 */
public class TroubleCardListCL extends AbstractSupportFrame
    // CWK2-0021 MA 修正開始
//    implements IParameterReceiver, IMessageReceiver, IVbCallBack, ITroubleCardPublishCallBack {
    implements IParameterReceiver, IMessageReceiver, IVbCallBack,
    ITroubleCardPublishCallBack, IMsgDialogCallBack {
    // CWK2-0021 MA 修正終了
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TroubleCardListCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 実行区分
     */
    private int execKbn = EXEC_KBN_NORMAL;

    /**
     * 実行区分：通常
     */
    private static final int EXEC_KBN_NORMAL = 0;

    /**
     * 実行区分：初期表示
     */
    private static final int EXEC_KBN_INIT = 1;

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(TroubleCardListCL.class);

    /**
     * 画面IDです。
     */
    private static final String FUNCTION_ID = "F030100";

    /**
     * 実行機能名称です。
     */
    private static final String FUNCTION_NAME = "故障カード一覧";

    /**
     * 検索結果がゼロ件だった場合のメッセージIDです。
     */
    private static final String SEARCH_RESULT_ZERO = "CZ00013";

    // CWK2-0069SP 追加開始
    /**
     * 選択数上限値エラーのメッセージＩＤです。
     */
    private static final String SELECT_UPPER_LIMIT_ERROR = "CF00001";

    /**
     * 選択できる上限値のデフォルト値です。
     */
    private static final int DEFAULT_SELECT_UPPER_LIMIT = 500;
    // CWK2-0069SP 追加終了

    // CWK2-0154 PT2 追加開始
    /**
     * 他端末で対応基本情報が削除された場合のメッセージＩＤです。
     */
    private static final String NO_TAIOUID_ERR_MESSAGE = "CZ00121";

    // CWK2-0021 MA 追加開始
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
    // CWK2-0021 MA 追加終了

    /**
     * 他端末で対応基本情報が削除された場合のフラグです。
     */
    private boolean noTaiouIdFlg = false;

    /**
     * 関連付けする場合のC/Sレスポンス情報です。
     */
    private TroubleCardChangeBO tmpRes = null;
    // CWK2-0154 PT2 追加終了

    /**
     * ダイアログです。
     */
    private BaseDialog dialog;

    /**
     * コンテントペインです。
     */
    private BasePanel jContentPane = null;

    /**
     * 関連付けボタンです。
     */
    private BaseButton relateButton = null;

    /**
     * 関連解除ボタンです。
     */
    private BaseButton releaseButton = null;

    /**
     * ＦＤＣ発行ボタンです。
     */
    private BaseButton fdcPublishButton = null;

    /**
     * ＦＤＣ編集ボタンです。
     */
    private BaseButton fdcEditButton = null;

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
     *  ヘッダー部パネルです。
     */
    private BasePanel headerPanel = null;

    /**
     * 閉じるボタンです。
     */
    private BaseButton closeButton = null;

    /**
     * 画面間パラメータです。
     */
    private TroubleCardListCP cp = null;

    /**
     * チェックボックス選択個数です。
     */
    private int checkCount = 0;

    /**
     * 検索実行時のレスポンスＢＯです。
     */
    private TroubleCardListGetBO res;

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

    // CWK2-0021 MA 削除開始
//    /**
//     * ボタンを設定した行グループです。
//     */
//    private IBaseTableRowGroup group;
    // CWK2-0021 MA 削除終了

    /**
     * テーブルの幅です。
     */
    private static final int TABLE_WIDTH = 992;

    /**
     * デフォルト状態で表示されている行グループ内の行数です。
     */
    private static final int DISP_ROW_SIZE = 2;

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
        {"選択", "関連", "作成", "故障カード番号", "フロア", "本体設備", "号器", "内訳本体", "ユニ", "構成品", "ユニ", "発見別",
         "警報種別", "発生日時１",   "警報種別", "発生日時２", "故障状況詳細", "",   "発行", "発行者", "作成者"},
        {""    , "済み", "完了",               "",       "",         "",     "",         "", "ット",       "", "ット",       "",
         "警報内容１",           "", "警報内容２",           "",             "", "", "年月日",       "",       ""}};

    /**
     * テーブルカラムヘッダの項目数です。
     */
    private static final int TABLE_COLUMN_SIZE = TABLE_COLUMN_HEADER[0].length;

    // CWK2-0021 MA 追加開始
    /**
     * テーブルカラムの幅です。
     */
    // v2_2-15 修正開始
    //private int[] columnWidth = {36, 36, 36, 96, 72, 252, 36, 252, 36, 252,
    //        36, 48, 192, 108, 192, 108, 252, 26, 72, 192, 192};
    // CWK2-0021 MA 追加終了
    private int[] columnWidth = {36, 36, 36, 96, 72, 252, 36, 252, 36, 252,
            36, 48, 192, 130, 192, 130, 252, 26, 72, 192, 192};
    // v2_2-15 修正完了
    
    /**
     * レコードからデータを取得するためのキーです。
     */
    private static final String[][] TABLE_DATA_GET_KEYS =
        {{null},    // 選択
         {TroubleCardListGetBO.RELATED_FLG_KEY},
         {TroubleCardListGetBO.CARD_END_KEY},
         {TroubleCardListGetBO.CARD_NO_KEY},
         {TroubleCardListGetBO.HONTAI_FLOOR_NM_KEY},    // フロア
         {TroubleCardListGetBO.HONTAI_NM_KEY},
         {TroubleCardListGetBO.GOKI_KEY},
         {TroubleCardListGetBO.UTIWAKE_NM_KEY},
         {TroubleCardListGetBO.UTIWAKE_UNIT_NO_KEY},
         {TroubleCardListGetBO.KOUSEI_NM_KEY},
         {TroubleCardListGetBO.KOUSEI_UNIT_NO_KEY},
         {TroubleCardListGetBO.HAKEN_CD_KEY},
         {TroubleCardListGetBO.KEIHO1_KEY, TroubleCardListGetBO.TIKI1_KEY},
         {TroubleCardListGetBO.KEIHO_DT1_KEY},
         {TroubleCardListGetBO.KEIHO2_KEY, TroubleCardListGetBO.TIKI2_KEY},
         {TroubleCardListGetBO.KEIHO_DT2_KEY},
         {TroubleCardListGetBO.JYOKYO_KIJI_KEY},
         {null},    // セル拡張ボタン
         {TroubleCardListGetBO.MAKE_YMD_KEY},
         {TroubleCardListGetBO.HAKKOSYA_KEY},
         {TroubleCardListGetBO.AUTHER_KEY}};

    /**
     * 表示可能最大行数です。
     */
    private static final int MAX_TABLE_ROW  = 10;

    /**
     * データ追加時の改行数です。
     */
    private static final int INCREMENT_GAP = 1;

    /**
     * 呼び出し元フレームです。
     */
    private AbstractFrame parentFrame = null;

    /**
     * 故障カード発行画面からの戻り値です。
     */
    private String[] vbReturn;

    /**
     *  関連付けモード時、既に公開済みとみなす故障カード情報を保持します。
     */
    private List reletedFdcRecordList = new ArrayList();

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
    private static final String HALF_HYPHEN = "-";
    //CWK2-0165PT2 追加終了

    //CWK2-0165PT2 追加開始
    /**
     * 全角ハイフンです。
     */
    private static final String FULL_HYPHEN = "－";
    //CWK2-0165PT2 追加終了

    //CWK2-0165PT2 追加開始
    /**
     * 半角疑問符です。
     */
    private static final String HALF_QUESTION = "?";
    //CWK2-0165PT2 追加終了

    //CWK2-0165PT2 追加開始
    /**
     * 全角疑問符です。
     */
    private static final String FULL_QUESTION = "？";
    //CWK2-0165PT2 追加終了

    /**
     * <p>[概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {
      // IV-V1-2-1 削除開始
//        // 実行区分が初期表示の場合は画面を閉じる
//        if (execKbn == EXEC_KBN_INIT) {
//            closeActionPerformed();
//            // 実行区分を通常に切り替える
//            execKbn = EXEC_KBN_NORMAL;
//        // CWK2-0154 PT2 修正開始
////        }
//        // 他端末により対応基本情報が削除されていた場合は、画面を消去します。
//        } else if (noTaiouIdFlg) {
//            noTaiouIdFlg = false;
//            closeActionPerformed();
//        // CWK2-0021 MA 追加開始
//        } else if (errorFlg) {
//            closeActionPerformed();
//        }
//        // CWK2-0021 MA 追加終了
//        // CWK2-0154 PT2 修正終了
//        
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
//        // CWK2-0021 MA 追加行
//        try {
//            if (response == null) {
//                return;
//            }
//            // レスポンスメッセージの判定
//            if (response instanceof TroubleCardListGetBO) {
//
//                // 検索結果一時保存
//                TroubleCardListGetBO tmpres = (TroubleCardListGetBO)response;
//
//                // 処理結果を取得します
//                if (!tmpres.isProcessResultNormal()) {
//                    String errCd = tmpres.getProcessResult();
//                    // システムエラー、ヘッダ情報なしの場合画面を閉じます。
//                    if (errCd.equals(ProcessResultConstants.ERROR)) {
//                        // チェックボックス選択個数を初期化
//                        checkCount = 0;
//                        // 終了。
//                        return;
//                    }
//                }
//
//                // 検索結果だった場合
//                res = (TroubleCardListGetBO)response;
//                // 検索結果をソートする
//                res.setResult(sort(res.getResult()));
//                // コンポーネントの状態を初期化
//                initializeComponent();
//                // テーブルを更新
//                updTroubleCardListTable();
//
//                // データが１件もない場合
//                if (res.getDialogMessageId() != null
//                        && res.getDialogMessageId().equals(SEARCH_RESULT_ZERO)) {
//                    execKbn = EXEC_KBN_NORMAL;
//                }
//            // CWK2-0154 PT2 修正開始
////            }
//            // 関連付けボタン押下の場合の処理
//            } else if (response instanceof TroubleCardChangeBO) {
//
//                // 検索結果一時保存
//                tmpRes = (TroubleCardChangeBO) response;
//
//                // 処理結果が異常の場合
//                if (ProcessResultConstants.ERROR.equals(tmpRes.getProcessResult())) {
//                    // 他端末により対応基本情報が削除された場合
//                    if (NO_TAIOUID_ERR_MESSAGE.equals(tmpRes.getDialogMessageId())) {
//                        noTaiouIdFlg = true;
//                    }
//                } else {
//                    // 画面表示情報を更新
//                    List lst = res.getResult();
//                    for (int i = 0; i < checkBoxList.size(); i++) {
//                        // チェックされたレコードの場合
//                        if (((BaseCheckBox)checkBoxList.get(i)).isSelected()) {
//
//                            String rerationFlg = (String)((Map)lst.get(i)).get(TroubleCardListGetBO.RELATED_FLG_KEY);
//                            // 関連付け、関連解除フラグの設定
//                            if (rerationFlg.equals(Integer.toString(TcardUmFlgConstants.FLAG_ON))) {
//                                // 既に関連付けフラグがONの場合は、OFFにする
//                                ((Map)lst.get(i)).put(TroubleCardListGetBO.RELATED_FLG_KEY,
//                                                      (Integer.toString(TcardUmFlgConstants.FLAG_OFF)));
//                            } else {
//                                // 既に関連付けフラグがOFFの場合は、ONにする
//                                ((Map)lst.get(i)).put(TroubleCardListGetBO.RELATED_FLG_KEY,
//                                                      (Integer.toString(TcardUmFlgConstants.FLAG_ON)));
//                            }
//                        }
//                    }
//
//                    // 検索結果をソートする
//                    res.setResult(sort(lst));
//
//                    // コンポーネントの状態を初期化
//                    initializeComponent();
//                    // テーブルを更新
//                    updTroubleCardListTable();
//                }
//            }
//            // CWK2-0154 PT2 修正終了
//        // CWK2-0021 MA 追加開始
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
//        // CWK2-0021 MA 追加終了
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TroubleCardListCL() {
        super(true);
        initialize();
        // 実行区分を初期表示とする
        execKbn = EXEC_KBN_INIT;
    }

    /**
     * <p>[概 要] 前画面のインスタンスとパラメータを受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame 前画面のインスタンス
     * @param parameter 前画面から受け取った画面間パラメータ
     */
    public void receiveParameter(AbstractFrame newParentFrame, Object parameter) {
      // IV-V1-2-1 削除開始
//        if (newParentFrame != null) {
//            // 呼び出し元フレームを格納
//            parentFrame = newParentFrame;
//            // 呼び出し元フレームをロックする
//            parentFrame.setEnabled(false);
//        }
//        receiveParameter(parameter);
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 画面間パラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parameter 画面間パラメータ
     */
    public void receiveParameter(Object parameter) {
      // IV-V1-2-1 削除開始
//        if (parameter != null) {
//            // 画面間パラメータを格納
//            cp = (TroubleCardListCP)parameter;
//            // コンポーネントに値を設定
//            setComponentValue();
//
//        }
//
//        /*
//         * 関連付けモードだった場合、かつ対応情報登録からのコールバックがあるならば、関連済み故障カードを設定する。
//         */
//        if (cp.getReturnCallBackCP() != null && cp.getFdcKidoFlg() == TroubleCardListCP.FDC_KIDO_FLG_RELATION) {
//            // 対応情報登録画面からのコールバックがある場合
//            setReletedRecords(cp.getReturnCallBackCP().getFdcInfoNum(),
//                              cp.getReturnCallBackCP().getSophiaCardNo(),
//                              cp.getReturnCallBackCP().getCardNo());
//        }
//
//        // 検索を実行
//        initializeSearch();
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] FDC発行（設備選択）画面から遷移パラメータを受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 故障カード検索画面呼び出しに必要です。</p>
     * @param newCallBackCp 故障カード一覧の画面間パラメータ
     */
    public void troubleCardPublishCallBack(TroubleCardPublishCP newCallBackCp) {
      // IV-V1-2-1 削除開始
//        if (newCallBackCp != null) {
//            setReletedRecords(newCallBackCp.getFdcInfoNum(),
//                              newCallBackCp.getSophiaCardNo(),
//                              newCallBackCp.getCardNo());
//        } else {
//            // 初期処理
//            execKbn = EXEC_KBN_INIT;
//            // 再検索
//            initializeSearch();
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概要] 関連済みの故障カード情報を設定します。</p>
     * <p>[詳細] 画面上で関連付け済みマークがついているレコード及び、パラメータで指定された故障カードデータをまとめます。</p>
     * <p>[備考] 特にありません。</p>
     * @param infoNum 情報数
     * @param sophiaFdcIdArray SOPHIA故障カードID
     * @param cardNoArray カード番号
     */
    private void setReletedRecords(int infoNum, String[] sophiaFdcIdArray, String[] cardNoArray) {
      // IV-V1-2-1 削除開始
//        reletedFdcRecordList.clear();
//        /*
//         * 一覧表示中の情報
//         */
//        if (res != null) {
//            // 既に一覧表示がされている場合（既に初期表示処理を行っている場合）
//            // 可視テーブルを取得
//            BaseTable viewTable = null;
//            if (tableList.isVisible()) {
//                viewTable = tableList;
//            } else {
//                viewTable = bufferTableList;
//            }
//            for (int i = 0; i < res.getRecordCount(); i++) {
//                BaseTableRow row = (BaseTableRow)viewTable.getTableRowGroup(i).getTableRow(0);
//                if (((String)row.getValueAt(1)).equals("●")) {
//                    //  画面上で関連済みとなっている故障カードを公開済みリストに追加する。
//                    reletedFdcRecordList.add(res.getResult().get(i));
//                }
//            }
//        }
//
//        /*
//         * パラメータ指定の情報
//         */
//        for (int arrayCnt = 0; arrayCnt < infoNum; arrayCnt++) {
//            Map record = new HashMap();
//            record.put(TroubleCardListGetBO.SOPHIA_CARD_NO_KEY, sophiaFdcIdArray[arrayCnt]);
//            record.put(TroubleCardListGetBO.CARD_NO_KEY, cardNoArray[arrayCnt]);
//            reletedFdcRecordList.add(record);
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概要]画面終了時に呼ばれます。</p>
     * <p>[詳細]特にありません。</p>
     * <p>[備考]特にありません。</p>
     */
    public void closeActionPerformed() {
     // IV-V1-2-1 削除開始
//        if (cp.getFdcKidoFlg() == TroubleCardListCP.FDC_KIDO_FLG_RELATION) {
//            // 起動モードが関連付けモードの場合、呼び元に登録情報を返す
//
//            // 関連付けされたレコードのチェック
//            List selectedList = new ArrayList();
//            List lst = new ArrayList();
//            if (res != null) {
//                lst = res.getResult();
//            }
//            for (int i = 0; i < lst.size(); i++) {
//                String rerationFlg = (String)((Map)lst.get(i)).get(TroubleCardListGetBO.RELATED_FLG_KEY);
//                // 関連付け、関連解除フラグの設定
//                if (rerationFlg.equals(Integer.toString(TcardUmFlgConstants.FLAG_ON))) {
//                     // 返却用用レコードリストに追加
//                    selectedList.add(lst.get(i));
//                }
//            }
//
//            SupportBasicTroubleRelatedCP callBackCp = new SupportBasicTroubleRelatedCP();
//
//            // CP格納用配列を作成
//            String[] cardNoArry = new String[selectedList.size()];
//            String[] fdcIdArry  = new String[selectedList.size()];
//
//            for (int i = 0; i < selectedList.size(); i++) {
//                Map record = (Map)selectedList.get(i);
//                cardNoArry[i] = (String)record.get(TroubleCardListGetBO.CARD_NO_KEY);
//                fdcIdArry[i]  = (String)record.get(TroubleCardListGetBO.SOPHIA_CARD_NO_KEY);
//            }
//            callBackCp.setCardNo(cardNoArry);
//            callBackCp.setSophiaCardNo(fdcIdArry);
//            callBackCp.setFdcInfoNum(selectedList.size());
//
//            ITroubleCardListCallBack parent = (ITroubleCardListCallBack)parentFrame;
//            parent.troubleCardListCallBack(callBackCp);
//        }
//
//        if (parentFrame != null) {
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
     * <p>[概 要] 画面間パラメータを各コンポーネントに設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setComponentValue() {
      // IV-V1-2-1 削除開始
//        taiouNoTextField.setText(cp.getTaiouNo());
//        areaTextField.setText(cp.getArea());
//        kenikiTextField.setText(cp.getKeniki());
//        scTextField.setText(cp.getSc());
//        billTextField.setText(cp.getBill());
//        floorTextField.setText(cp.getFloor());
//        //CWK2-0083PT2 修正開始
//        //setubiGoukiTextField.setText(StringUtil.rightPadding(cp.getSetubi(), " ", 61) + cp.getGoki());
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
     * <p>[概 要] 画面内のコンポーネントと画面制御のために用いる変数を初期化します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initializeComponent() {
      // IV-V1-2-1 削除開始
//        // チェックボックス選択個数を初期化
//        checkCount = 0;
//        // チェックボックスリストを初期化
//        checkBoxList.clear();
//
//        // ボタンの状態を初期化
//        getRelateButton().setEnabled(false);
//        getReleaseButton().setEnabled(false);
//        if (this.iniFileExistFlg) {
//            //設備管理側故障カード登録APがインストールされていればボタンを活性化
//            getFdcEditButton().setEnabled(false);
//            getFdcPublishButton().setEnabled(true);
//        } else {
//            //設備管理側故障カード登録APがインストールされていなければボタンを非活性化
//            getFdcEditButton().setEnabled(false);
//            getFdcPublishButton().setEnabled(false);
//        }
      // IV-V1-2-1 削除終了
    }

    // CWK2-0069SP 追加開始
    /**
     * <p>[概 要] 選択状態リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 選択状態
     */
    private boolean[] getSelectedIndex() {
      // IV-V1-2-1 変更開始
      // boolean[] selList = new boolean[checkBoxList.size()];
      boolean[] selList = new boolean[1];
      selList[0] = true;
      // IV-V1-2-1 変更終了
      
      // IV-V1-2-1 削除開始
//        for (int i = 0; i < checkBoxList.size(); i++) {
//            BaseCheckBox checkBox = (BaseCheckBox) checkBoxList.get(i);
//            selList[i] = checkBox.isSelected();
//        }
      // IV-V1-2-1 削除終了
      return selList;
    }
    // CWK2-0069SP 追加終了

    /**
     * <p>[概 要] 初期処理を行います。</p>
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
//        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 1024, 665));
//
//        this.setContentPane(getJContentPane());
//
//        //設備管理側故障カード登録APの接続要求
//        this.iniExist();
//
//        // コンポーネントの状態を初期化
//        initializeComponent();
//        // フォーカストラヴァーサルポリシーを生成
//        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
//        // フォーカスオーダーを設定
//        order.addOrderComponent(getCloseButton());
//        order.addOrderComponent(getRelateButton());
//        order.addOrderComponent(getReleaseButton());
//        order.addOrderComponent(getFdcPublishButton());
//        order.addOrderComponent(getFdcEditButton());
//        this.setFocusTraversalPolicy(order);
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概要] 設備管理側故障カード登録APの接続要求を判断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * CWK2-0089 SI3により修正 OPT.CIO-1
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
////        try {
////            // 入力ストリームを生成
////            FileInputStream inputStream = new FileInputStream(iniFilePath);
////            // iniファイルの読込み
////            props.load(inputStream);
////            // 入力ストリームを閉じる
////            inputStream.close();
////        } catch (Exception e) {
////            props = null;
////        }
//
//        FileInputStream inputStream = null;
//        try {
//            // 入力ストリームを生成
//            inputStream = new FileInputStream(iniFilePath);
//            // iniファイルの読込み
//            props.load(inputStream);
//        } catch (Exception e) {
//            props = null;
//        } finally {
//            // 入力ストリームを閉じる
//            if (inputStream != null) {
//                try {
//                    inputStream.close();
//                } catch (IOException e) {
//                    // 警告ログを出力
//                    WarningLogHelper warningLogHelper = new WarningLogHelper();
//                    warningLogHelper.setUserId(ClientCommonInfo.getInstance().getPersonalUserId());
//                    warningLogHelper.setMessageId("LZ00110");
//                    warningLogHelper.setException(e);
//                    warningLogHelper.writeLog();
//                }
//            }
//        }
//        // CWK2-0089 SI3 修正開始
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
//      if (jContentPane == null) {
//        jContentPane = new BasePanel();
//        jContentPane.setLayout(null);
//
//        // コンポーネントを配置
//        jContentPane.add(getHeaderPanel());
//        headerPanel.setLocation(12, 12);
//        jContentPane.add(getRelateButton(), null);
//        jContentPane.add(getReleaseButton(), null);
//        jContentPane.add(getFdcPublishButton(), null);
//        jContentPane.add(getFdcEditButton(), null);
//        jContentPane.add(getCloseButton(), null);
//        jContentPane.add(getTableList(), null);
//        jContentPane.add(getBufferTableList(), null);
//      }
      // IV-V1-2-1 削除終了
      
      // IV-V1-2-1 変更行
      // return jContentPane;
      return null;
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
//            //setubiGoukiTextField.setBounds(258, 63, 400, 25);
//            setubiGoukiTextField.setBounds(258, 63, 410, 25);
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
     * <p>[概 要] 関連付けボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 関連付けボタン
     */
    private BaseButton getRelateButton() {
      // IV-V1-2-1 削除開始
//        if (relateButton == null) {
//            relateButton = new BaseButton();
//            relateButton.setText("関連付け");
//            relateButton.setBounds(12, 595, 110, 25);
//            relateButton.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    // 激甚フラグチェック
//                    if (isGekijin(cp.getOpcSbtCd())) {
//                        return;
//                    }
//                    relatedChange(TroubleCardChangeBO.ENTRY);
//                }
//            });
//        }
      // IV-V1-2-1 削除終了
      
      // IV-V1-2-1 変更行
      // return relateButton;
      return null;
    }

    /**
     * <p>[概 要] 関連解除ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 関連解除ボタン
     */
    private BaseButton getReleaseButton() {
      // IV-V1-2-1 削除開始
//        if (releaseButton == null) {
//            releaseButton = new BaseButton();
//            releaseButton.setText("関連解除");
//            releaseButton.setLocation(128, 595);
//            releaseButton.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    // 激甚フラグチェック
//                    if (isGekijin(cp.getOpcSbtCd())) {
//                        return;
//                    }
//                    relatedChange(TroubleCardChangeBO.DELETE);
//                }
//            });
//        }
      // IV-V1-2-1 削除終了
      
      // IV-V1-2-1 変更行
      // return releaseButton;
      return null;
    }

    /**
     * <p>[概 要] ＦＤＣ発行ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＦＤＣ発行ボタン
     */
    private BaseButton getFdcPublishButton() {
      // IV-V1-2-1 削除開始
//        if (fdcPublishButton == null) {
//            fdcPublishButton = new BaseButton();
//            fdcPublishButton.setText("ＦＤＣ発行");
//            fdcPublishButton.setLocation(244, 595);
//            fdcPublishButton.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    // 激甚フラグチェック
//                    if (isGekijin(cp.getOpcSbtCd())) {
//                        return;
//                    }
//                    fdcPublishActionPerformed();
//                }
//            });
//        }
      // IV-V1-2-1 削除終了
      
      // IV-V1-2-1 変更行
      // return fdcPublishButton;
      return null;
    }

    /**
     * <p>[概 要] ＦＤＣ編集ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＦＤＣ編集ボタン
     */
    private BaseButton getFdcEditButton() {
      // IV-V1-2-1 削除開始
//        if (fdcEditButton == null) {
//            fdcEditButton = new BaseButton();
//            fdcEditButton.setText("ＦＤＣ編集");
//            fdcEditButton.setLocation(360, 595);
//            fdcEditButton.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent event) {
//                    // 激甚フラグチェック
//                    if (isGekijin(cp.getOpcSbtCd())) {
//                        return;
//                    }
//                    fdcEdit();
//                }
//            });
//        }
      // IV-V1-2-1 削除終了
      
      // IV-V1-2-1 変更行
      // return fdcEditButton;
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
//            closeButton.setLocation(894, 595);
//            closeButton.addActionListener(new CloseButtonActionAdapter(this));
//        }
      // IV-V1-2-1 削除終了
      
      // IV-V1-2-1 変更行
      // return closeButton;
      return null;
    }

    /**
     * <p>[概 要] テーブルのインスタンス返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テーブル
     */
    private BaseTable getTableList() {
      // IV-V1-2-1 削除開始
//        if (tableList == null) {
//            // CWK2-0021 MA 修正開始
////            tableList = createTable();
//            tableList = new BaseTable();
//
//            createTableHeader();
//
//            // テーブルの不変となる項目を設定
//            tableList.setLocation(12, 105);
//            tableList.setFrozenColumns(4);
//            tableList.setSelectionPolicy(JCTableEnum.SELECT_NONE);
//
//            // テーブルのサイズを設定
//            tableList.setSize(TABLE_WIDTH,
//                    (ROW_HEIGHT * MAX_TABLE_ROW * 2 + HEADER_ROW_HEIGHT * TABLE_COLUMN_HEADER.length)
//                                        + 16);
//
//            spannedRangeHeader();
//            // CWK2-0021 MA 修正終了
//            tableList.setVisible(true);
//        }
      // IV-V1-2-1 削除終了
      
      // IV-V1-2-1 変更行
      // return tableList;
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
//        if (bufferTableList == null) {
//            // CWK2-0021 MA 修正開始
////            bufferTableList = createTable();
//            bufferTableList = new BaseTable();
//
//            createTableHeader(bufferTableList);
//
//            // テーブルの不変となる項目を設定
//            bufferTableList.setLocation(12, 105);
//            bufferTableList.setFrozenColumns(4);
//            bufferTableList.setSelectionPolicy(JCTableEnum.SELECT_NONE);
//
//            // テーブルのサイズを設定
//            bufferTableList.setSize(TABLE_WIDTH,
//                    (ROW_HEIGHT * MAX_TABLE_ROW * 2 + HEADER_ROW_HEIGHT * TABLE_COLUMN_HEADER.length)
//                                        + 16);
//
//            spannedRangeHeader(bufferTableList);
//            // CWK2-0021 MA 修正終了
//            bufferTableList.setVisible(false);
//        }
      // IV-V1-2-1 削除終了
      
      // IV-V1-2-1 変更行
      // return bufferTableList;
      return null;
    }

    // CWK2-0021 MA 追加開始
    /**
     * <p>[概 要] ヘッダのセル編集をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] CWK2-0021 MA対応により追加。</p>
     */
    private void spannedRangeHeader() {
      // IV-V1-2-1 削除行
      // spannedRangeHeader(tableList);
    }

    /**
     * <p>[概 要] ヘッダのセル編集をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] CWK2-0021 MA対応により追加。</p>
     * @param target テーブル
     */
    private void spannedRangeHeader(BaseTable target) {
      // IV-V1-2-1 削除開始
//        target.addSpannedRange(new JCCellRange(0, 0, 1, 0));
//        target.addSpannedRange(new JCCellRange(0, 3, 1, 3));
//        target.addSpannedRange(new JCCellRange(0, 4, 1, 4));
//        target.addSpannedRange(new JCCellRange(0, 5, 1, 5));
//        target.addSpannedRange(new JCCellRange(0, 6, 1, 6));
//        target.addSpannedRange(new JCCellRange(0, 7, 1, 7));
//        target.addSpannedRange(new JCCellRange(0, 9, 1, 9));
//        target.addSpannedRange(new JCCellRange(0, 11, 1, 11));
//        target.addSpannedRange(new JCCellRange(0, 13, 1, 13));
//        target.addSpannedRange(new JCCellRange(0, 15, 1, 15));
//        target.addSpannedRange(new JCCellRange(0, 16, 1, 16));
//        target.addSpannedRange(new JCCellRange(0, 19, 1, 19));
//        target.addSpannedRange(new JCCellRange(0, 20, 1, 20));
      // IV-V1-2-1 削除終了
    }
    // CWK2-0021 MA 追加終了

    // CWK2-0021 MA 修正開始
//    /**
//     * <p>[概 要] テーブルを作成します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] CWK2-0021 MAにより削除。</p>
//     * @return テーブル
//     */
//    private BaseTable createTable() {
//
//        // テーブルを生成
//        BaseTable tmpTable = new BaseTable();
//
//        // テーブルの不変となる項目を設定
//        tmpTable.setLocation(12, 105);
//        tmpTable.setFrozenColumns(4);
//        tmpTable.setSelectionPolicy(JCTableEnum.SELECT_NONE);
//
//        tmpTable.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
//        // カラムヘッダーを生成
//        IBaseTableRowGroup columnHeader = createTableHeader();
//        // カラムの幅を作成。
//        int[] columnWidth = {36, 36, 36, 96, 72, 252, 36, 252, 36, 252,
//                36, 48, 192, 108, 192, 108, 252, 26, 72, 192, 192};
//        // テーブルにヘッダを追加。
//        tmpTable.setColumnHeader(columnHeader, columnWidth);
//
//        // テーブルのサイズを設定
//        tmpTable.setSize(TABLE_WIDTH, (ROW_HEIGHT * MAX_TABLE_ROW * 2
//                                    + HEADER_ROW_HEIGHT * TABLE_COLUMN_HEADER.length)
//                                    + 16);
//        setTableSpanned(tmpTable);
//        return tmpTable;
//    }
//
//    /**
//     * <p>[概 要] テーブルの結合設定を行ないます。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] CWK2-0021 MAにより削除。</p>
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
//        targetTable.addSpannedRange(new JCCellRange(0, 3, 1, 3));
//        targetTable.addSpannedRange(new JCCellRange(0, 4, 1, 4));
//        targetTable.addSpannedRange(new JCCellRange(0, 5, 1, 5));
//        targetTable.addSpannedRange(new JCCellRange(0, 6, 1, 6));
//        targetTable.addSpannedRange(new JCCellRange(0, 7, 1, 7));
//        targetTable.addSpannedRange(new JCCellRange(0, 9, 1, 9));
//        targetTable.addSpannedRange(new JCCellRange(0, 11, 1, 11));
//        targetTable.addSpannedRange(new JCCellRange(0, 13, 1, 13));
//        targetTable.addSpannedRange(new JCCellRange(0, 15, 1, 15));
//        targetTable.addSpannedRange(new JCCellRange(0, 16, 1, 16));
//        targetTable.addSpannedRange(new JCCellRange(0, 19, 1, 19));
//        targetTable.addSpannedRange(new JCCellRange(0, 20, 1, 20));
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
//
//    /**
//     * <p>[概 要] テーブルのヘッダ行を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] CWK2-0021 MAにより削除。</p>
//     * @return 生成されたカラムヘッダ
//     */
//    private IBaseTableRowGroup createTableHeader() {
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
//            // 高さを決定
//            tablerow.setHeight(HEADER_ROW_HEIGHT);
//            for (int j = 0; j < TABLE_COLUMN_SIZE; j++) {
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
//                if (j == 17) {
//                    cellBorderSide = cellBorderSide
//                                    | JCTableEnum.BORDERSIDE_RIGHT;
//                } else if (j == 16) {
//                    cellBorderSide = cellBorderSide
//                                    | JCTableEnum.BORDERSIDE_LEFT;
//                } else {
//                    cellBorderSide = cellBorderSide
//                                    | JCTableEnum.BORDERSIDE_LEFT
//                                    | JCTableEnum.BORDERSIDE_RIGHT;
//                }
//
//
//                if (i == 0) {
//                    // １行目なら上ボーダーあり
//                    cellBorderSide = cellBorderSide
//                                | JCTableEnum.BORDERSIDE_TOP;
//                    if (j == 0 || j == 3 || j == 4 || j == 5 || j == 6 || j == 7
//                            || j == 9 || j == 11 || j == 13 || j == 15 || j == 16
//                            || j == 19 || j == 20) {
//                        cellBorderSide = cellBorderSide
//                        | JCTableEnum.BORDERSIDE_BOTTOM;
//                    }
//
//                } else if (i == TABLE_COLUMN_HEADER.length - 1) {
//                    // 最終行のときは下側にセルボーダーを設定。
//                    cellBorderSide = cellBorderSide
//                                | JCTableEnum.BORDERSIDE_BOTTOM;
//                }
//
//                // 水平位置を中央に設定
//                cellStyle.setHorizontalAlignment(JCTableEnum.CENTER);
//                cellStyle.setVerticalAlignment(JCTableEnum.CENTER);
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
//            // 作成した行をヘッダーに設定
//            headerGroup.addTableRow(tablerow);
//        }
//        // ヘッダーを返します。
//        return headerGroup;
//    }
    /**
     * <p>[概 要] テーブルのヘッダ行を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] CWK2-0021 MAにより追加。</p>
     */
    private void createTableHeader() {
      // IV-V1-2-1 削除行
      // createTableHeader(tableList);
    }

    /**
     * <p>[概 要] テーブルのヘッダ行を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] CWK2-0021 MAにより追加。</p>
     * @param target テーブル
     */
    private void createTableHeader(BaseTable target) {
      // IV-V1-2-1 削除開始
//        target.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
//        // ヘッダ行(複数行のヘッダをグループ化するためにBaseTableRowGroupを用いる)
//        BaseTableRowGroup columnHeader = new BaseTableRowGroup(TABLE_COLUMN_SIZE);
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
//        // 行作成
//        for (int i = 0; i < TABLE_COLUMN_HEADER.length; i++) {
//
//            // カラム数を指定して、行のインスタンスを作成
//            tablerow = new BaseTableRow(TABLE_COLUMN_SIZE);
//            tablerow.setHeight(ROW_HEIGHT);
//
//            // 列作成
//            for (int j = 0; j < TABLE_COLUMN_SIZE; j++) {
//                // カラム名称をセット
//                tablerow.setValueAt(TABLE_COLUMN_HEADER[i][j], j);
//                // セルスタイルを作成し以下設定する
//                cellStyle = new BaseCellStyle();
//                // カラムのボーダー設定変数を初期化
//                cellBorderSide = 0;
//
//                if (j == 17) {
//                    cellBorderSide = cellBorderSide
//                                    | JCTableEnum.BORDERSIDE_RIGHT;
//                } else if (j == 16) {
//                    cellBorderSide = cellBorderSide
//                                    | JCTableEnum.BORDERSIDE_LEFT;
//                } else {
//                    cellBorderSide = cellBorderSide
//                                    | JCTableEnum.BORDERSIDE_LEFT
//                                    | JCTableEnum.BORDERSIDE_RIGHT;
//                }
//
//                if (i == 0) {
//                    // １行目なら上ボーダーあり
//                    cellBorderSide = cellBorderSide
//                                | JCTableEnum.BORDERSIDE_TOP;
//                    if (j == 0 || j == 3 || j == 4 || j == 5 || j == 6 || j == 7
//                            || j == 9 || j == 11 || j == 13 || j == 15 || j == 16
//                            || j == 19 || j == 20) {
//                        cellBorderSide = cellBorderSide
//                        | JCTableEnum.BORDERSIDE_BOTTOM;
//                    }
//
//                } else if (i == TABLE_COLUMN_HEADER.length - 1) {
//                    // 最終行のときは下側にセルボーダーを設定。
//                    cellBorderSide = cellBorderSide
//                                | JCTableEnum.BORDERSIDE_BOTTOM;
//                }
//
//                // 水平位置を中央に設定
//                cellStyle.setHorizontalAlignment(JCTableEnum.CENTER);
//                cellStyle.setVerticalAlignment(JCTableEnum.CENTER);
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
//            // 作成した行をヘッダーに設定
//            columnHeader.addTableRow(tablerow);
//        }
//        // テーブルにヘッダを追加
//        target.setColumnHeader(columnHeader, columnWidth);
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] テーブルの明細行を初期化します。</p>
     * <p>[詳 細] テーブルデータの初期化、結合の解除を行います。</p>
     * <p>[備 考] 再表示契機で行います。</p>
     * CWK2-0021 MA追加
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
     * <p>[備 考] CWK2-0021 MA対応により追加。</p>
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
//                endRow = startRow + DISP_ROW_SIZE - 1;
//                // 結合を設定します。
//                target.addSpannedRange(new JCCellRange(startRow, 0, endRow, 0));
//                // スタート行数に行グループの行数を加えます。
//                startRow += target.getTableRowGroup(i).getGroupRowCount();
//            }
//        }
      // IV-V1-2-1 削除終了
    }
    // CWK2-0021 MA 修正終了

    /**
     * <p>[概 要] テーブルを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void updTroubleCardListTable() {
      // IV-V1-2-1 削除開始
//        // 可視テーブル
//        final BaseTable viewTable;
//        // バッファテーブル
//        final BaseTable bufferTable;
//
//        // 表示テーブルが可視の場合
//        if (tableList.isVisible()) {
//            viewTable = tableList;
//            bufferTable = bufferTableList;
//        } else {
//            viewTable = bufferTableList;
//            bufferTable = tableList;
//        }
//
//        if (MHH.isDebug()) {
//            MHH.debug("テーブルの論理行数[" + bufferTable.getNumRows() + "]");
//        }
//
//        // CWK2-0021 MA 追加行
//        reInitialize(bufferTable);
//
//        // メインデータのリストの数だけループ
//        int mainMaxSize = res.getRecordCount();
//        ArrayList tableRows = new ArrayList(mainMaxSize);
//
//        for (int rowGroupCnt = 0; rowGroupCnt < mainMaxSize; rowGroupCnt++) {
//            // バッファテーブルに行グループを作成して追加
//            tableRows.add(createTableData(rowGroupCnt));
//        }
//
//        // テーブルに行を追加
//        bufferTable.addTableRowGroups(tableRows);
//
//        // CWK2-0021 MA 修正開始
////        // セルの結合設定
////        setTableSpanned(bufferTable);
//        spannedRangeData(bufferTable);
//        // CWK2-0021 MA 修正終了
//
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
     * <p>[詳 細] 検索結果リストからテーブル行グループを返します特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowGroupCnt 表示情報リスト
     * @return 生成された行グループ
     */
    public BaseTableRowGroup createTableData(int rowGroupCnt) {
      // IV-V1-2-1 削除開始
//        BaseTable bufferTable;
//        // 表示テーブルが可視の場合
//        if (tableList.isVisible()) {
//            bufferTable = bufferTableList;
//        } else {
//            bufferTable = tableList;
//        }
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
//        // 総行数
//        int totalRowCount = 0;
//
//        // レコード情報を取得
//        HashMap record = (HashMap)tableData.get(rowGroupCnt);
//        // 最大文字数をカラムのサイズを超える文字列を分割し、複数行表示させる。
//        //CWK2-0165PT2 修正開始
//        //String[][] splitString =
//        //    {StringSplitter.split((String)record.get(TABLE_DATA_GET_KEYS[5][0]), 40),
//        //     StringSplitter.split((String)record.get(TABLE_DATA_GET_KEYS[7][0]), 40),
//        //     StringSplitter.split((String)record.get(TABLE_DATA_GET_KEYS[9][0]), 40),
//        //     StringSplitter.split((String)record.get(TABLE_DATA_GET_KEYS[16][0]), 40, ClientUtil.LINE_SEPARATOR)};
//        String[][] splitString =
//            {StringSplitter.split(
//                    convertDispValue((String)record.get(TroubleCardListGetBO.HONTAI_ID_KEY),
//                            (String)record.get(TABLE_DATA_GET_KEYS[5][0]),
//                            (String)record.get(TABLE_DATA_GET_KEYS[5][0]),
//                            FULL_QUESTION,
//                            40,
//                            FULL_HYPHEN), 40),
//             StringSplitter.split(
//                    convertDispValue((String)record.get(TroubleCardListGetBO.UTIWAKE_ID_KEY),
//                            (String)record.get(TABLE_DATA_GET_KEYS[7][0]),
//                            (String)record.get(TABLE_DATA_GET_KEYS[7][0]),
//                            FULL_QUESTION,
//                            40,
//                            FULL_HYPHEN), 40),
//             StringSplitter.split(
//                    convertDispValue((String)record.get(TroubleCardListGetBO.KOSEI_ID_KEY),
//                            (String)record.get(TABLE_DATA_GET_KEYS[9][0]),
//                            (String)record.get(TABLE_DATA_GET_KEYS[9][0]),
//                            FULL_QUESTION,
//                            40,
//                            FULL_HYPHEN), 40),
//             StringSplitter.split((String)record.get(TABLE_DATA_GET_KEYS[16][0]), 40, ClientUtil.LINE_SEPARATOR)};
//        //CWK2-0165PT2 修正終了
//
//        // 行グループのサイズ
//        int rowGroupSize = splitString[3].length > DISP_ROW_SIZE ? splitString[3].length : DISP_ROW_SIZE;
//
//        // 行グループを作成
//        rowGroup = new BaseTableRowGroup(TABLE_COLUMN_SIZE, rowGroupSize, INCREMENT_GAP);
//        // チェックボックスを作成。
//        BaseCheckBox checkBox = new BaseCheckBox();
//        ActionDispatcher eventDispatcher = new ActionDispatcher(checkBox);
//        // 行グループ内のループ
//        int rowCount = 0;
//        for (rowCount = 0; rowCount < rowGroupSize; rowCount++) {
//
//            // 総行数に1加える
//            totalRowCount++;
//
//            // カラム数を指定して、行のインスタンスを作成
//            tablerow = new BaseTableRow(TABLE_COLUMN_SIZE);
//            // 高さを決定
//            tablerow.setHeight(ROW_HEIGHT);
//
//            // 3行目以降ならデフォルトで非表示に設定する
//            if (rowGroup.getGroupRowCount() >= 2) {
//                // チェックボックスをアイテムに設置
//                tablerow.setValueAt(eventDispatcher, 0);
//                tablerow.setHidden(true);
//            }
//
//            // カラム数のループ
//            for (int cellIndex = 0; cellIndex < TABLE_COLUMN_SIZE; cellIndex++) {
//                // データをセット
//                if (cellIndex == 0 && rowGroup.getGroupRowCount() == 0) {
//                    // チェックボックスだった場合
//                    // チェックボックスを非選択状態に設定
//                    checkBox.setSelected(false);
//                    // チェックボックスを透明化に設定
//                    checkBox.setOpaque(false);
//                    // チェックボックスにアクションを追加
//                    checkBox.addItemListener(new ItemListener() {
//                        public void itemStateChanged(ItemEvent e) {
//                            changeCheckCount(e);
//                        }
//                    });
//                    // サイズを設定
//                    checkBox.setSize(20, 15);
//                    // チェックボックスをリストに格納
//                    checkBoxList.add(checkBox);
//                    // チェックボックスをアイテムに設置
//                    tablerow.setValueAt(checkBox, cellIndex);
//
//                } else if (cellIndex == 1 && rowGroup.getGroupRowCount() == 0) {
//                    // 1列目
//                    String relatedFlg = (String)record.get(TABLE_DATA_GET_KEYS[cellIndex][0]);
//                    String relatedMark = "";
//
//                    if (relatedFlg.equals(Integer.toString(TcardUmFlgConstants.FLAG_ON))) {
//                        if (record.get(TroubleCardListGetBO.EIGYO_CD_KEY) != null
//                                && !((String)record.get(TroubleCardListGetBO.EIGYO_CD_KEY)).equals("")) {
//                            // 関連付けがあるレコードの場合
//                            relatedMark = "●";
//                        } else {
//                            // 関連付けが失われたレコードの場合
//                            relatedMark = "?";
//                        }
//                    }
//                    tablerow.setValueAt(relatedMark, cellIndex);
//
//                } else if (cellIndex == 2 && rowGroup.getGroupRowCount() == 0) {
//                    // 2列目
//                    String page = (String)record.get(TABLE_DATA_GET_KEYS[cellIndex][0]);
//                    tablerow.setValueAt(
//                            page.equals(Integer.toString(1)) ? "●" : "", cellIndex);
//                } else if (cellIndex == 4 && rowGroup.getGroupRowCount() == 0) {
//                    // 4列目
//                    if (!((String)tablerow.getValueAt(1)).equals("?")) {
//                        tablerow.setValueAt(cp.getFloor(), cellIndex);
//                    }
//
//                } else if (cellIndex == 5) {
//                    // 5列目
//                    if (splitString[0].length > rowCount) {
//                        tablerow.setValueAt(splitString[0][rowCount], cellIndex);
//                    }
//                } else if (cellIndex == 7) {
//                    // 7列目
//                    if (splitString[1].length > rowCount) {
//                        tablerow.setValueAt(splitString[1][rowCount], cellIndex);
//                    }
//                } else if (cellIndex == 9) {
//                    // 9列目
//                    if (splitString[2].length > rowCount) {
//                        tablerow.setValueAt(splitString[2][rowCount], cellIndex);
//                    }
//                } else if (cellIndex == 11 && rowGroup.getGroupRowCount() == 0) {
//                    // 11列目
//                    String hakenCd = (String)record.get(TABLE_DATA_GET_KEYS[cellIndex][0]);
//
//                    // 取得した発見別CDに対応する文字列をセルに設定する
//                    tablerow.setValueAt(getHakenNm(hakenCd), cellIndex);
//
//                } else if ((cellIndex == 13 || cellIndex == 15) && rowGroup.getGroupRowCount() == 0) {
//
//                    String value = (String)record.get(TABLE_DATA_GET_KEYS[cellIndex][0]);
//                    //v2_2-15 変更開始
//                    //if (value != null && value.length() >= 16) {
//                    //    value = value.substring(0, 16);
//                    if (value != null && value.length() >= 19) {
//                        value = value.substring(0, 19);
//                    //v2_2-15 変更終了
//                    }
//                    tablerow.setValueAt(value, cellIndex);
//
//                } else if (cellIndex == 16) {
//                    // 16列目
//                    if (splitString[3].length > rowCount) {
//                        tablerow.setValueAt(splitString[3][rowCount], cellIndex);
//                    }
//
//                } else if (cellIndex == 17 && rowGroup.getGroupRowCount() == 0) {
//                    if (rowGroupSize > DISP_ROW_SIZE) {
//                        // 全文表示用のボタンを生成
//                        BaseButton buttonAllShow = new BaseButton(SComTableRowGroupActionListener.OPEN_UP_TEXT);
//
//                        //全詳細行非表示ボタンを生成
//                        buttonAllShow.setBorder(BorderFactory.createEmptyBorder());
//                        buttonAllShow.setOpaque(false);
//
//                        // サイズを設定
//                        buttonAllShow.setSize(26, 20);
//
//                        // ボタン名を設定
//                        buttonAllShow.setName(Integer.toString(rowGroupCnt));
//
//                        // ボタンのアクションを追加
//                        buttonAllShow.addActionListener(
//                                new SComTableRowGroupActionListener(
//                                        rowGroup, buttonAllShow, DISP_ROW_SIZE, bufferTable, cellIndex, false));
//                        // 行グループのサイズが、縮小表示時の表示数より多ければボタン押下可能
//                        buttonAllShow.setEnabled(true);
//                        // ボタンをアイテムに設置
//                        tablerow.setValueAt(buttonAllShow, cellIndex);
//                    }
//
//                } else if (cellIndex == 18 && rowGroup.getGroupRowCount() == 0) {
//
//                    String value = (String)record.get(TABLE_DATA_GET_KEYS[cellIndex][0]);
//                    if (value != null && value.length() >= 10) {
//                        value = value.substring(0, 10);
//                    }
//                    tablerow.setValueAt(value, cellIndex);
//
//                } else {
//                    // データをセルにセット
//                    if (TABLE_DATA_GET_KEYS[cellIndex].length > rowCount) {
//                        //CWK2-0165PT2 修正開始
//                        //if (cellIndex == 3
//                        //        || cellIndex == 6
//                        //        || cellIndex == 8
//                        //        || cellIndex == 10) {
//                        //    // 半角項目
//                        //    tablerow.setValueAt(record.get(TABLE_DATA_GET_KEYS[cellIndex][rowCount]), cellIndex);
//                        //} else {
//                        //    // 全角項目
//                        //    tablerow.setValueAt(record.get(TABLE_DATA_GET_KEYS[cellIndex][rowCount]), cellIndex);
//                        //}
//                        if (cellIndex == 3) {
//                            // 半角項目
//                            tablerow.setValueAt(record.get(TABLE_DATA_GET_KEYS[cellIndex][rowCount]), cellIndex);
//                        } else if (cellIndex == 6) {
//                            // 半角項目（号器 ユニット)
//                            tablerow.setValueAt(convertDispValue((String)record.get(TroubleCardListGetBO.HONTAI_ID_KEY),
//                                    (String)record.get(TABLE_DATA_GET_KEYS[5][0]),
//                                    (String)record.get(TABLE_DATA_GET_KEYS[6][0]),
//                                    HALF_QUESTION,
//                                    4,
//                                    HALF_HYPHEN), cellIndex);
//                        } else if (cellIndex == 8) {
//                            // 半角項目（号器 ユニット)
//                            tablerow.setValueAt(convertDispValue((String)record.get(TroubleCardListGetBO.UTIWAKE_ID_KEY),
//                                    (String)record.get(TABLE_DATA_GET_KEYS[7][0]),
//                                    (String)record.get(TABLE_DATA_GET_KEYS[8][0]),
//                                    HALF_QUESTION,
//                                    4,
//                                    HALF_HYPHEN), cellIndex);
//                        } else if (cellIndex == 10) {
//                            // 半角項目（号器 ユニット)
//                            tablerow.setValueAt(convertDispValue((String)record.get(TroubleCardListGetBO.KOSEI_ID_KEY),
//                                    (String)record.get(TABLE_DATA_GET_KEYS[9][0]),
//                                    (String)record.get(TABLE_DATA_GET_KEYS[10][0]),
//                                    HALF_QUESTION,
//                                    4,
//                                    HALF_HYPHEN), cellIndex);
//                        } else {
//                            // 全角項目
//                            tablerow.setValueAt(record.get(TABLE_DATA_GET_KEYS[cellIndex][rowCount]), cellIndex);
//                        }
//                        //CWK2-0165PT2 修正開始
//                    }
//                }
//
//                // セルスタイルを作成し以下設定する
//                cellStyle = new BaseCellStyle();
//
//                // カラムのボーダー設定変数
//                cellBorderSide = 0;
//
//                // 左右のボーダーの設定
//                if (cellIndex == 17) {
//                    cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_RIGHT;
//                } else if (cellIndex == 16) {
//                    cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_LEFT;
//                } else {
//                    cellBorderSide = cellBorderSide
//                                    | JCTableEnum.BORDERSIDE_LEFT
//                                    | JCTableEnum.BORDERSIDE_RIGHT;
//                }
//
//                // 1行目なら上ボーダーあり
//                if (rowGroup.getGroupRowCount() == 0) {
//                    cellBorderSide = cellBorderSide
//                                | JCTableEnum.BORDERSIDE_TOP;
//
//                // 3数行目なら下ボーダーあり
//                } else if (rowGroup.getGroupRowCount() == (rowGroupSize - 1)) {
//                    cellBorderSide = cellBorderSide
//                                | JCTableEnum.BORDERSIDE_BOTTOM;
//                }
//
//                // ボーダーサイド設定
//                cellStyle.setCellBorderSides(cellBorderSide);
//
//                // セルの編集可不可設定
//                if (cellIndex == 0 && rowGroup.getGroupRowCount() == 0) {
//                    // チェックボックスの場合はセルの編集を可能にする
//                    cellStyle.setEditable(true);
//
//                } else {
//                    // チェックボックス以外の場合はセルの編集を不可にする
//                    cellStyle.setEditable(false);
//                }
//
//                // 垂直位置を中央に設定
//                cellStyle.setVerticalAlignment(BaseLabel.CENTER);
//
//                // 水平位置の指定
//                if (cellIndex == 0 || cellIndex == 1 || cellIndex == 2) {
//                    // 選択、関連済み、作成完了の場合、水平位置を中央揃え
//                    cellStyle.setHorizontalAlignment(BaseLabel.CENTER);
//
//                } else if (cellIndex == 6 || cellIndex == 8 || cellIndex == 10) {
//                    // 号器、ユニットの場合水平位置を右揃えに設定
//                    cellStyle.setHorizontalAlignment(BaseLabel.RIGHT);
//
//                } else {
//                    // その他は左揃え
//                    cellStyle.setHorizontalAlignment(BaseLabel.LEFT);
//                }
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
//                tablerow.setCellStyleAt(cellStyle, cellIndex);
//            }
//            rowGroup.addTableRow(tablerow);
//        }
//        // 行グループを返却します。
      // IV-V1-2-1 削除終了
      
      // IV-V1-2-1 変更行
      // return rowGroup;
      return null;
    }

    /**
     * <p>[概 要] チェックボックス選択個数を更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アイテムイベント
     */
    private void changeCheckCount(ItemEvent e) {
//      // IV-V1-2-1 削除開始
//       // チェックボックス選択区分の判定
//        int state = e.getStateChange();
//        if (state == ItemEvent.SELECTED) {
//
//            //  選択の場合
//            checkCount++;
//
//        } else {
//
//            // 非選択の場合
//            checkCount--;
//        }
//
//        // チェックボックス選択数が0個の場合
//        if (checkCount == 0) {
//            // 全チェックボックスを活性化させる
//            for (int i = 0; i < checkBoxList.size(); i++) {
//                ((BaseCheckBox)checkBoxList.get(i)).setEnabled(true);
//            }
//
//            // ボタンを非活性化とフォーカスの移動
//            getRelateButton().setEnabled(false);
//            getReleaseButton().setEnabled(false);
//            if (iniFileExistFlg) {
//                //設備管理側故障カード登録APがインストールされていればボタンを活性化
//                getFdcPublishButton().setEnabled(true);
//                getFdcEditButton().setEnabled(false);
//            } else {
//                //設備管理側故障カード登録APがインストールされていなければボタンを非活性化
//                getFdcPublishButton().setEnabled(false);
//                getFdcEditButton().setEnabled(false);
//            }
//            getCloseButton().requestFocus();
//
//        // チェックボックス選択個数が1個の場合
//        } else if (checkCount == 1) {
//
//            // 押下されたチェックボックスを取得
//            BaseCheckBox chkBox = (BaseCheckBox)e.getSource();
//            List lst = res.getResult();
//            // チェックされたレコードの関連付け状態
//            String targetRelateFlg = null;
//            // 押下したチェックボックスを取得
//            for (int i = 0; i < checkBoxList.size(); i++) {
//                if (chkBox.equals(checkBoxList.get(i))) {
//                    // 押下したチェックボックスの関連付け状態を取得
//                    targetRelateFlg = (String)((Map)lst.get(i)).get(TroubleCardListGetBO.RELATED_FLG_KEY);
//                }
//            }
//
//            // チェックボックス選択数が0個から1個になった場合
//            if (e.getStateChange() == ItemEvent.SELECTED) {
//                // 押下したチェックボックス以外のチェックボックスの活性化、非活性化を行う。
//                for (int i = 0; i < checkBoxList.size(); i++) {
//                    // チェックボックスを取得
//                    String otherRelateFlg = (String)((Map)lst.get(i)).get(TroubleCardListGetBO.RELATED_FLG_KEY);
//                    // 押下されたチェックボックスと関連付けフラグが同じであれば活性化、異なれば非活性化する。
//                    ((BaseCheckBox)checkBoxList.get(i)).setEnabled(targetRelateFlg.equals(otherRelateFlg));
//                }
//            }
//
//            // 変更されたチェックボックスにより、押下可能にするボタンを変更する。
//            getReleaseButton().setEnabled(targetRelateFlg.equals(Integer.toString(TcardUmFlgConstants.FLAG_ON)));
//            getRelateButton().setEnabled(targetRelateFlg.equals(Integer.toString(TcardUmFlgConstants.FLAG_OFF)));
//            if (this.iniFileExistFlg) {
//                //設備管理側故障カード登録APがインストールされていればボタンを活性化
//                getFdcEditButton().setEnabled(true);
//                getFdcPublishButton().setEnabled(true);
//            } else {
//                //設備管理側故障カード登録APがインストールされていなければボタンを非活性化
//                getFdcEditButton().setEnabled(false);
//                getFdcPublishButton().setEnabled(false);
//            }
//
//        } else if (checkCount >= 2) {
//           getFdcEditButton().setEnabled(false);
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] FDC発行画面を開きます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void fdcPublishActionPerformed() {
      // IV-V1-2-1 削除開始
//        // 実行区分を通常に切り替える
//        execKbn = EXEC_KBN_NORMAL;
//
//        // 画面間パラメータを作成します。
//        TroubleCardPublishCP nextCp = new TroubleCardPublishCP();
//        nextCp.setSitenCd(cp.getSitenCd());
//        nextCp.setArea(cp.getArea());
//        nextCp.setEigyoCd(cp.getEigyoCd());
//        nextCp.setKeniki(cp.getKeniki());
//        nextCp.setScCd(cp.getScCd());
//        nextCp.setSc(cp.getSc());
//        nextCp.setBillId(cp.getBillId());
//        nextCp.setBill(cp.getBill());
//        nextCp.setFloorCd(cp.getFloorCd());
//        nextCp.setFloor(cp.getFloor());
//        nextCp.setKanshiSetubiId(cp.getKanshiSetubiId());
//        nextCp.setSetubi(cp.getSetubi());
//        nextCp.setGoki(cp.getGoki());
//        nextCp.setTaiouSotiSbtCd(cp.getTaiouSotiSbtCd());
//        nextCp.setTaiouId(cp.getTaiouId());
//        nextCp.setTaiouNo(cp.getTaiouNo());
//        nextCp.setJohosbtCd(cp.getJohosbtCd());
//        nextCp.setOpcSbtCd(cp.getOpcSbtCd());
//
//        // 次画面は自画面と同様のモードで起動
//        nextCp.setFdcKidoFlg(cp.getFdcKidoFlg());
//
//        // 次画面
//        TroubleCardPublishCL nextFrame = new TroubleCardPublishCL();
//        nextFrame.receiveParameter(this, nextCp);
//        nextFrame.setVisible(true);
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 検索処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initializeSearch() {
      // IV-V1-2-1 削除開始
//        // リクエストBOを取得
//        AbstractSupportRequestMsgBO req = getRequest(AbstractSupportRequestMsgBO.DESISION_TYPE_P_1);
//        // サーバ側処理を非同期で行うスレッド
//        SComEventThread thrd = new SComEventThread(this, req);
//        thrd.start();
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 関連付け／関連解除を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param processDiv 処理区分
     */
    private void relatedChange(int processDiv) {
      // IV-V1-2-1 削除開始
//        // 実行区分を通常に切り替える
//        execKbn = EXEC_KBN_NORMAL;
//
//        // CWK2-0069SP 追加開始
//        if (!checkUpperLimitValue()) {
//            showLimitErrorDialog();
//            return;
//        }
//        // CWK2-0069SP 追加終了
//
//        // リクエストBOを取得
//        if (cp.getFdcKidoFlg() == TroubleCardListCP.FDC_KIDO_FLG_UPD) {
//            // 起動モードが発行修正モードの場合、DB更新を行う。
//
//            TroubleCardChangeBO req = (TroubleCardChangeBO)getRequest(AbstractSupportRequestMsgBO.DESISION_TYPE_P_2);
//            req.setProcessDiv(processDiv);
//            // サーバ側処理を非同期で行うスレッド
//            SComEventThread thrd = new SComEventThread(this, req);
//            thrd.start();
//        }
//
//        // CWK2-0154 PT2 削除開始
////            // 画面表示情報を更新
////            List lst = res.getResult();
////            for (int i = 0; i < checkBoxList.size(); i++) {
////                // チェックされたレコードの場合
////                if (((BaseCheckBox)checkBoxList.get(i)).isSelected()) {
////
////                    String rerationFlg = (String)((Map)lst.get(i)).get(TroubleCardListGetBO.RELATED_FLG_KEY);
////                    // 関連付け、関連解除フラグの設定
////                    if (rerationFlg.equals(Integer.toString(TcardUmFlgConstants.FLAG_ON))) {
////                        // 既に関連付けフラグがONの場合は、OFFにする
////                        ((Map)lst.get(i)).put(TroubleCardListGetBO.RELATED_FLG_KEY,
////                                              (Integer.toString(TcardUmFlgConstants.FLAG_OFF)));
////                    } else {
////                        // 既に関連付けフラグがOFFの場合は、ONにする
////                        ((Map)lst.get(i)).put(TroubleCardListGetBO.RELATED_FLG_KEY,
////                                              (Integer.toString(TcardUmFlgConstants.FLAG_ON)));
////                    }
////                }
////            }
////
////            // 検索結果をソートする
////            res.setResult(sort(lst));
////
////            // コンポーネントの状態を初期化
////            initializeComponent();
////            // テーブルを更新
////            updTroubleCardListTable();
//        // CWK2-0154 PT2 削除終了
      // IV-V1-2-1 削除終了
    }

    // CWK2-0069SP 追加開始
    /**
     * <p>[概 要] 上限値チェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return チェック結果
     */
    private boolean checkUpperLimitValue() {
      // IV-V1-2-1 削除開始
//        int selection = 0;
//        boolean[] idx = getSelectedIndex();
//        for (int i = 0; i < idx.length; i++) {
//            if (idx[i]) {
//                selection++;
//            }
//        }
//        if (MHH.isDebug()) {
//            MHH.debug("選択数 = " + selection);
//        }
//
//        // 上限値のデフォルト値
//        int limit = DEFAULT_SELECT_UPPER_LIMIT;
//        // 選択数の上限値を取得
//        String str = AdhocConfigMap.get(AdhocConfigMapKeys.SELECT_UPPER_LIMIT_VALUE);
//        if (str != null) {
//            limit = Integer.parseInt(str);
//        }
//
//        if (MHH.isDebug()) {
//            MHH.debug("選択数の上限値 = " + limit);
//        }
//
//        // 選択数が上限値を超えた場合
//        if (selection > limit) {
//            return false;
//        }
      // IV-V1-2-1 削除終了
        return true;
    }

    /**
     * <p>[概 要] 上限値エラーダイアログの表示を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void showLimitErrorDialog() {
      // IV-V1-2-1 削除開始
//        SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
//
//        // 選択数の上限値を取得
//        String limit = AdhocConfigMap.get(AdhocConfigMapKeys.SELECT_UPPER_LIMIT_VALUE);
//        if (limit == null) {
//            limit = String.valueOf(DEFAULT_SELECT_UPPER_LIMIT);
//        }
//
//        BaseDialog errorDialog = BaseDialog.createDialog(this,
//                this.getTitle(),
//                sdf.format(new Date()),
//                DialogConstants.BUTTON_KIND_OK,
//                DialogConstants.MESSAGE_KIND_ERROR,
//                SELECT_UPPER_LIMIT_ERROR,
//                new String[]{limit});
//
//        errorDialog.showDialog();
      // IV-V1-2-1 削除終了
    }
    // CWK2-0069SP 追加終了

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
//            TroubleCardListGetBO req = new TroubleCardListGetBO();
//
//            // 処理分岐区分を設定
//            req.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_1);
//            req.setTaiouId(cp.getTaiouId());
//            req.setKansiSetubiId(cp.getKanshiSetubiId());
//            req.setTaiouSotisbtCd(cp.getTaiouSotiSbtCd());
//            req.setEigyoCd(cp.getEigyoCd());
//
//            /*
//             * 関連付けモードの場合、既に関連済みとなっている故障カードをリクエストに設定する。
//             */
//            if (cp.getFdcKidoFlg() == TroubleCardListCP.FDC_KIDO_FLG_RELATION) {
//                // 関連済み故障カードをリクエストBOに設定
//                req.setRelatedFdcList(reletedFdcRecordList);
//            }
//            request = req;
//
//        } else {
//            // 関連付け変更の場合の場合
//            // リクエストＢＯを作成
//            TroubleCardChangeBO req = new TroubleCardChangeBO();
//            // 処理分岐区分を設定
//            req.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_2);
//
//            // チェックされたレコードのリストを作成
//            List selectedList = new ArrayList();
//            List lst = res.getResult();
//            for (int i = 0; i < checkBoxList.size(); i++) {
//                // チェックされたレコードの場合
//                if (((BaseCheckBox)checkBoxList.get(i)).isSelected()) {
//                    // 登録用レコードリストに追加
//                    selectedList.add(lst.get(i));
//                }
//            }
//
//            // リクエストに値を設定
//            req.setTaiouId(cp.getTaiouId());
//            req.setResult(selectedList);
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
     * <p>[概 要] FDC発行処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void fdcEdit() {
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
//                "2",                                                           // 起動モード
//                (String)record.get(TroubleCardListGetBO.SOPHIA_CARD_NO_KEY),   // SOPHIA故障カードID
//                Integer.toString(cp.getEigyoCd()),                             // 県域支店コード
//                Integer.toString(cp.getScCd()),                                // サービスセンタコード
//                "",                                                            // ビルID
//                "",                                                            // 本体装置ID
//                "",                                                            // 内訳本体ID
//                "",                                                            // 構成品ID
//                "",                                                            // 発見別コード
//                "",                                                            // 警報種別名称１
//                "",                                                            // 警報内容名称１
//                "",                                                            // 警報発生日１
//                "",                                                            // 警報発生時間１
//                "",                                                            // 警報種別名称２
//                "",                                                            // 警報内容名称２
//                "",                                                            // 警報発生日２
//                "",                                                            // 警報発生時間２
//                "",                                                            // FDC番号
//                "",                                                            // 登録ユーザID
//                res.getUserId(),                                               // 更新ユーザID
//                "",                                                            // 処理結果コード
//                "",                                                            // 処理結果詳細コード
//                ""                                                             // 処理結果詳細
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
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 発見別のコードと名称のマッピングを定義し、コードから名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param hakenCd 発見別ＣＤ
     * @return 発見別名称
     */
    private String getHakenNm(String hakenCd) {
      // IV-V1-2-1 削除開始
//        if (hakenCd.equals(Integer.toString(SophiaHakenCdConstants.KEIHOU))) {
//            // 「警報」だった場合
//            return SophiaHakenNmConstants.KEIHOU;
//
//        } else if (hakenCd.equals(Integer.toString(SophiaHakenCdConstants.SAGYOU))) {
//            // 「作業」だった場合
//            return SophiaHakenNmConstants.SAGYOU;
//
//        } else if (hakenCd.equals(Integer.toString(SophiaHakenCdConstants.SINKOKU))) {
//            // 「申告」だった場合
//            return SophiaHakenNmConstants.SINKOKU;
//
//        } else {
//            // 不明なCDだった場合はCDを返す。
//            return hakenCd;
//        }
      // IV-V1-2-1 削除終了
      
      // IV-V1-2-1 追加行
      return null;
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
//        // 並べ替え実行オブジェクト
//        SortUtil sortObj = null;
      // IV-V1-2-1 削除終了
      
      // 結果返却用リスト
      List returnList = null;
      
      // IV-V1-2-1 削除開始
//        // 並べ替えの必要があるかどうかを判定
//        if (source != null && source.size() >= 2) {
//            sortObj = new SortUtil();
//            sortObj.addDescOrder(TroubleCardListGetBO.RELATED_FLG_KEY);
//            sortObj.addAscOrder(TroubleCardListGetBO.CARD_END_KEY);
//            sortObj.addDescOrder(TroubleCardListGetBO.CARD_NO_KEY);
//            returnList = sortObj.sort(source);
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
//                       .append((String)record.get(keys[j]))
//                       .append("】");
//                }
//                MHH.debug(strb.toString());
//            }
//        }
      // IV-V1-2-1 削除終了

        return returnList;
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

    // CWK2-0021 MA 追加開始
    /**
     * <p>[概 要] エラーダイアログを出します。</p>
     * <p>[詳 細] Exceptionを受け取りエラーログを出します。</p>
     * <p>[備 考] CWK2-0021 MA 対応により追加。</p>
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
     * <p>[備 考] CWK2-0021 MA 対応により追加。</p>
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
    // CWK2-0021 MA 追加終了

    /**
     * <p>[概 要] 故障カード一覧機能で使用するチェックボックスのディスパッチャーです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 西村 正英
     */
    private final class ActionDispatcher extends JButton {
        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: TroubleCardListCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * ディスパッチ対象です。
         */
        private AbstractButton dispatchTarget = null;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newDispatchTarget ディスパッチ対象
         */
        ActionDispatcher(AbstractButton newDispatchTarget) {

            this.dispatchTarget = newDispatchTarget;
            setOpaque(false);
            setFocusable(false);
            addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {

                    eventDispatch();
                }
            });
        }

        /**
         * <p>[概 要] ディスパッチ対象のイベントを実行します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        private void eventDispatch() {
          // IV-V1-2-1 削除開始
          // dispatchTarget.doClick();
          // IV-V1-2-1 削除終了
        }
    }
}

/*
 * $Log: TroubleCardListCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
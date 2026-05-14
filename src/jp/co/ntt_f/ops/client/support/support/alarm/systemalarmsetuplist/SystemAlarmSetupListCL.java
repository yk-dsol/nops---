package jp.co.ntt_f.ops.client.support.support.alarm.systemalarmsetuplist;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import javax.swing.SwingUtilities;

import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
// CWK2-0072 SP 追加開始
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
// CWK2-0072 SP 追加終了
// CWK2-0020 MA 追加行
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
//IV-V1-2-1 修正行
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCheckBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
//IV-V1-2-1 修正開始
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableCellInfo;
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRowGroup;
// import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableCellInfo;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRowGroup;
//IV-V1-2-1 修正終了
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.support.base.AbstractSupportFrame;
import jp.co.ntt_f.ops.client.support.common.IAllAreaMessageReceiver;
// CWK2-0020 MA 追加行
import jp.co.ntt_f.ops.client.support.common.IMsgDialogCallBack;
import jp.co.ntt_f.ops.client.support.common.IParameterReceiver;
import jp.co.ntt_f.ops.client.support.common.SComAllAreaEventThread;
import jp.co.ntt_f.ops.client.support.common.SComFomatter;
import jp.co.ntt_f.ops.client.support.common.StringSplitter;
import jp.co.ntt_f.ops.client.support.general.menuindicator.menuindicator.MenuIndicatorCL;
import jp.co.ntt_f.ops.client.support.support.alarm.systemalarmsetup.SystemAlarmSetupCL;
import jp.co.ntt_f.ops.client.support.support.alarm.systemalarmsetup.SystemAlarmSetupCP;
import jp.co.ntt_f.ops.common.bizcomponent.alarm.SComSystemAlarmDelBO;
import jp.co.ntt_f.ops.common.bizcomponent.alarm.SComSystemAlarmListBO;
import jp.co.ntt_f.ops.common.constants.AlmKidoFlgConstants;
import jp.co.ntt_f.ops.common.constants.AlmStEdFlgConstants;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.common.constants.MukoFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.message.cs.support.alarm.systemalarmsetuplist.SystemAlarmSetupListBO;
import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

//IV-V1-2-1 削除開始
// import com.klg.jclass.table.JCCellBorder;
// import com.klg.jclass.table.JCCellRange;
// import com.klg.jclass.table.JCTableEnum;
//IV-V1-2-1 削除終了

/**
 * <p>[概 要] システムアラーム設定一覧画面です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
 * <p>[履 歴] 2006/04/17 CWK2-0072 SP 対応。
 *            2006/07/19 CWK2-0020 MA 対応。
 *            2006/08/04 CWK2-0056 MA 対応。
 *            2006/08/11 CWK2-0030 MA 対応。
 *            2026/02/13 IV-V1-2-1 削除。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩
 * @author 2006/04/17 前田 淳子 CWK2-0072 SP 対応
 * @author 2006/07/19 山口 優   CWK2-0020 MA 対応
 * @author 2006/08/04 山口 優   CWK2-0056 MA 対応
 * @author 2005/08/11 藤本 勇人 CWK2-0030 MA 対応
 * @author 2026/02/13 久保田 萌実 IV-V1-2-1 削除
 */
// CWK2-0020 MA 修正開始
//public class SystemAlarmSetupListCL extends AbstractSupportFrame implements IAllAreaMessageReceiver, IParameterReceiver {
public class SystemAlarmSetupListCL
        extends AbstractSupportFrame
        implements IAllAreaMessageReceiver, IParameterReceiver, IMsgDialogCallBack {
// CWK2-0020 MA 修正終了

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid  = "$Id: SystemAlarmSetupListCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 機能 ID です。
     */
    private static final String FUNCTION_ID = "F040200";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
       = MessageHandlerUtil.getMessageHandlingHelper(SystemAlarmSetupListCL.class);

    /**
     * 詳細行格納変数です。
     */
    private ArrayList list = new ArrayList();

    /**
     * 削除選択した場合に確認するため出力するダイアログのメッセージＩＤです。
     */
    private static final String DELETE_CONFIRM_DIALOG = "CZ00016";

    /**
     * 削除選択した場合確認するため出力するダイアログのメッセージです。
     */
    private static final String[] DELETE_MESSAGE = {"システムアラームの削除"};

    // CWK2-0072 SP 追加開始
    /**
     * 選択数上限値エラーのメッセージＩＤです。
     */
    private static final String SELECT_UPPER_LIMIT_ERROR = "CF00001";

    /**
     * 選択できる上限値のデフォルト値です。
     */
    private static final int DEFAULT_SELECT_UPPER_LIMIT = 500;
    // CWK2-0072 SP 追加終了

    /**
     * アラーム開始の定数定義です。
     */
    private static final String KAISHI = "開始";

    /**
     * アラーム完了の定数定義です。
     */
    private static final String KANRYO = "完了";

    /**
     * 半角クエスチョンです。
     */
    public static final String ASCII_QUESTION = "?";

    /**
     * 全角クエスチョンです。
     */
    public static final String MULTI_QUESTION = "？";

    /**
     * 空白表示の定数定義（全角スペース）です。
     */
    private static final String BLANK_DISP = "　";

    /**
     * ダイアログです。
     */
    private BaseDialog dialog;

    // CWK2-0056 MA 追加開始
    /**
     * 設定削除用のダイアログです。
     */
    private BaseDialog deleteDialog = null;
    // CWK2-0056 MA 追加終了

    /**
     * 改行コードです。
     */
    private static final String NR = System.getProperty("line.separator");

    /**
     * 効化フラグの定数定義です。
     */
    private int yukoFlg = MukoFlgConstants.FLG_YUKO;

    /**
     * 無化フラグの定数定義です。
     */
    private int mukoFlg = MukoFlgConstants.FLG_MUKO;

    /**
     * システムアラーム設定一覧電文です。
     */
    private SystemAlarmSetupListBO[] req = null;

    /**
     * パネルです。
     */
    private BasePanel baseContentPane = null;

    /**
     * 新規設定のボタンです。
     */
    private BaseButton newSetupButton = null;

    /**
     * 設定変更のボタンです。
     */
    private BaseButton setChgButton = null;

    /**
     * 設定削除のボタンです。
     */
    private BaseButton setDelButton = null;

    /**
     * 閉めるのボタンです。
     */
    private BaseButton closeButton = null;

    /**
     * チェックボックス選択個数です。
     */
    private int checkCount = 0;

    /**
     * テーブルです。
     */
    private BaseTable tableList = null;

    /**
     * テーブルです。
     */
    private BaseTable bufferTableList = null;

    /**
     * チェックボックス格納リストです。
     */
    private ArrayList checkBoxList = new ArrayList();

    /**
     * サーバから取得した検索結果格納リストです。
     */
    private ArrayList listData = new ArrayList();

    // CWK2-0056 MA 追加開始
    /**
     * システムアラーム設定画面です。
     */
    private SystemAlarmSetupCL setupFrame = null;
    // CWK2-0056 MA 追加終了

    /**
     * 端末東西OPC区分
     */
    private final int opcKbn = Integer.parseInt(ClientCommonInfo.getInstance().getConnOpcKbn());

    /**
     * １行の高さです。
     */
    private static final int ROW_HEIGHT = 21;

    /**
     * 全国時のエラーフラグです。
     */
    private boolean allAreaErrorFlg = false;

    /**
     * 削除時の再表示フラグです。
     */
    private boolean reIndicatFlg = false;

    // CWK2-0020 MA 追加開始
    /**
     * システム異常の場合に出力するダイアログのメッセージＩＤです。
     */
    private static final String SYSTEM_ERROR_DIALOG = "CZ00102";

    /**
     * システムエラーの場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String SYSTEM_ERROR_LOG = "LZ00104";

    // CWK2-0030MA 追加開始
    /**
     * 監視上限の編集値
     */
    private static final String KN_UP = "上限";

    /**
     * 監視下限の編集値
     */
    private static final String KN_DN = "下限";

    /**
     * 全角スペース
     */
    private static final String FULL_HALF = "　";
    // CWK2-0030MA 追加終了

    /**
     * システムエラー用のダイアログです。
     */
    private BaseDialog systemErrorDialog = null;

    /**
     * エラーフラグです。
     */
    private boolean errorFlg = false;
    // CWK2-0020 MA 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SystemAlarmSetupListCL() {
        super(true);
        initialize();
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {
        // IV-V1-2-1 削除開始
//        // ボタンの有効・無効の制御をします。
//        buttonController();
//
//        // 機能IDを設定します。
//        this.setFunctionId(FUNCTION_ID);
//
//        // タイトルを設定します。
//        this.setTitle("システムアラーム設定一覧");
//
//        // 実行時及び本番環境ではコメントアウト(VisualEditor編集用)
//        //this.setBounds(0, 0, 833, 525);
//        // 実行時及び本番環境ではコメント解除(実行時及び本番環境用)
//        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 833, 542));
//
//        // メインパネルをコンテンツに設定します。
//        this.setContentPane(getBaseContentPane());
//
//        // フォーカスオーダの設定をします。
//        this.setFocusOrder();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] フォーカスオーダを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setFocusOrder() {
        // IV-V1-2-1 削除開始
//        // フォーカストラヴァーサルポリシーを生成します。
//        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
//        // フォーカスオーダーを設定します。
//        order.addOrderComponent(getNewSetupButton());
//        order.addOrderComponent(getSetChaButton());
//        order.addOrderComponent(getSetDelButton());
//        order.addOrderComponent(getCloseButton());
//        // フォーカストラヴァーサルポリシーをフレームに設定します。
//        this.setFocusTraversalPolicy(order);
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] サーバからのメッセージ受信通知を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message サーバからのメッセージ
     */
    public void receiveMessage(ICsMessage[] message) {
        // IV-V1-2-1 削除開始
//        // CWK2-0020 MA 追加行
//        try {
//            // プロセスを判断します。
//            int desType = req[0].getDesisionType();
//
//            // エラーフラグ
//            boolean isErrFlg = false;
//            allAreaErrorFlg = false;
//            reIndicatFlg = false;
//
//            // 処理結果を取得します。
//            // エラーが発生した場合です。
//            if (message.length == 1) {
//                if (message[0] == null || ((SystemAlarmSetupListBO)message[0]).isProcessResultError()) {
//                    isErrFlg = true;
//                }
//            } else if (message.length == 2) {
//                // 全国の場合
//                if ((message[0] == null || ((SystemAlarmSetupListBO)message[0]).isProcessResultError())
//                        && (message[1] == null || ((SystemAlarmSetupListBO)message[1]).isProcessResultError())) {
//                    isErrFlg = true;
//                }
//            }
//
//            if (desType == AbstractSupportRequestMsgBO.DESISION_TYPE_P_1) {
//
//                // 全国端末の場合、東西から取得します。
//                if ((ClientCommonInfo.getInstance()).isAllAreasClient()) {
//                    // 東西両方がエラーの場合、一覧画面の閉じるフラグを立てる。
//                    if (isErrFlg) {
//                        allAreaErrorFlg = true;
//                    } else {
//                        // 受信メッセージから詳細データを取得します。
//                        ArrayList listDataA = new ArrayList();
//                        ArrayList listDataB = new ArrayList();
//                        if (message[0] != null) {
//                            listDataA = ((SystemAlarmSetupListBO)message[0]).getResult();
//                        }
//                        if (message[1] != null) {
//                            listDataB = ((SystemAlarmSetupListBO)message[1]).getResult();
//                        }
//
//                        // 東西データをマージします。
//                        listData = mergeDetailData(listDataA, listDataB);
//
//                        // テーブル情報の更新を行う。
//                        updSystemAlarmSetupListTable();
//                    }
//                } else {
//                    // 全国端末以外の場合です。
//                    // エラーの場合、一覧画面の閉じるフラグを立てる。
//                    if (isErrFlg) {
//                        allAreaErrorFlg = true;
//                    } else {
//                        // 受信メッセージから詳細データを取得します。
//                        listData = ((SystemAlarmSetupListBO)message[0]).getResult();
//
//                        // テーブル情報の更新を行う。
//                        updSystemAlarmSetupListTable();
//                    }
//                }
//            }
//
//            // 削除の場合です。
//            if (desType == AbstractSupportRequestMsgBO.DESISION_TYPE_P_2) {
//                if (message.length == 1) {
//                    // 片側の場合、エラーが返されなければ、画面の再表示処理。
//                    if (message[0] != null && (!((SystemAlarmSetupListBO)message[0]).isProcessResultError())) {
//                        select();
//                    }
//                } else if (message.length == 2) {
//                    // 全国の場合、東西 両方でエラーが返されなければ、画面の再表示処理。
//                    if ((message[0] != null && (!((SystemAlarmSetupListBO)message[0]).isProcessResultError()))
//                            && (message[1] != null && (!((SystemAlarmSetupListBO)message[1]).isProcessResultError()))) {
//                        select();
//                    }
//                }
//                if (!isErrFlg) {
//                    // 画面の再表示フラグをＯＮにします。
//                    reIndicatFlg = true;
//                }
//            }
//        // CWK2-0020 MA 追加開始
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
//        // CWK2-0020 MA 追加終了
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] ログインしているOPC種別コードと逆のOPC種別を返却します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param loginOpsSbtCd OPC種別コード
     * @return OPC種別
     */
    public int getNotLoginOpsSbtCd(int loginOpsSbtCd) {
        // IV-V1-2-1 削除開始 
//         if (loginOpsSbtCd == OpsSbtCdConstants.EAST) {
//           // IV-V1-2-1 変更開始
// //            return OpsSbtCdConstants.WEST;
//           return Integer.MIN_VALUE;
//           // IV-V1-2-1 変更終了
//         } else {
        // IV-V1-2-1 削除終了
          // IV-V1-2-1 変更開始
//            return OpsSbtCdConstants.EAST;
          return Integer.MIN_VALUE;
        // }
          // IV-V1-2-1 変更終了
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
//        // ボタンの状態を初期化します。
//        buttonController();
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
     * @param newParameter 画面間パラメータ
     * @param newParentFrame 親の画面
     */
    public void receiveParameter(AbstractFrame newParentFrame, Object newParameter) {
        // IV-V1-2-1 削除開始
//        // データ取得処理をおこないます。
//        select();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 画面終了時に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
    */
    public void closeActionPerformed() {
        // IV-V1-2-1 削除開始
//        // メニュインジケータのアラム設定メニューを活性状態にする
//        MenuIndicatorCL.getInstance().menuReturn(FUNCTION_ID);
//        // フレームを破棄します。
//        dispose();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 変更するデータの情報をCPに格納します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void infoModifyStart() {
        // IV-V1-2-1 削除開始
//        // CWK2-0056 MA 追加開始
//        // システムアラーム設定画面が表示可能かを判定します。
//        if (!canDisplayChildFrame()) {
//            return;
//        }
//        // CWK2-0056 MA 追加終了
//
//        // 画面間パラメータを格納するCPを生成します。
//        SystemAlarmSetupCP paramCp = new SystemAlarmSetupCP();
//
//        HashMap sysResult = new HashMap();
//
//        for (int i = 0; i < checkBoxList.size(); i++) {
//
//            // チェックされたレコードの場合です。
//            if (((BaseCheckBox)checkBoxList.get(i)).isSelected()) {
//
//                sysResult = (HashMap)list.get(i);
//
//                // システムアラーム設定IDを設定します。
//                paramCp.setSysAlmRid(Long.parseLong((String)sysResult.get(SystemAlarmSetupListBO.SETLIST_SYS_ALM_ID)));
//
//                // 無効化フラグを設定します。
//                if (sysResult.get(SystemAlarmSetupListBO.SETLIST_MUKO_FLG) != null) {
//                    paramCp.setMukoFlg
//                        (new Integer((String)sysResult.get(SystemAlarmSetupListBO.SETLIST_MUKO_FLG)).intValue());
//                }
//                // アラーム名称を設定します。
//                if (sysResult.get(SystemAlarmSetupListBO.SETLIST_ALM_NM) != null) {
//                    paramCp.setAlmNm((String)sysResult.get(SystemAlarmSetupListBO.SETLIST_ALM_NM));
//                }
//                // アラーム起動設定フラグを設定します。
//                if (sysResult.get(SystemAlarmSetupListBO.SETLIST_ALM_KIDO_FLG) != null) {
//                    paramCp.setAlmKidoFlg
//                        (((BigDecimal)sysResult.get(SystemAlarmSetupListBO.SETLIST_ALM_KIDO_FLG)).intValue());
//                }
//                // 進捗状況区分CD(起動)を設定します。
//                if (sysResult.get(SystemAlarmSetupListBO.SETLIST_SINCYOKU_S_CD) != null) {
//                    paramCp.setSincyokuSCd
//                        (new Integer((String)sysResult.get(SystemAlarmSetupListBO.SETLIST_SINCYOKU_S_CD)).intValue());
//                }
//                // 開始･完了フラグ(起動)を設定します。
//                if (sysResult.get(SystemAlarmSetupListBO.SETLIST_ST_ED_S_FLG) != null) {
//                    paramCp.setStEdSFlg
//                        (new Integer((String)sysResult.get(SystemAlarmSetupListBO.SETLIST_ST_ED_S_FLG)).intValue());
//                }
//                // 進捗状況区分CD(解除)を設定します。
//                if (sysResult.get(SystemAlarmSetupListBO.SETLIST_SINCYOKU_E_CD) != null) {
//                    paramCp.setSincyokuECd
//                        (new Integer((String)sysResult.get(SystemAlarmSetupListBO.SETLIST_SINCYOKU_E_CD)).intValue());
//                }
//                // 開始･完了フラグ(解除)を設定します。
//                if (sysResult.get(SystemAlarmSetupListBO.SETLIST_ST_ED_E_FLG) != null) {
//                    paramCp.setStEdEFlg
//                        (new Integer((String)sysResult.get(SystemAlarmSetupListBO.SETLIST_ST_ED_E_FLG)).intValue());
//                }
//                // 通知間隔を設定します。
//                paramCp.setTuchiIntval((String)sysResult.get(SystemAlarmSetupListBO.SETLIST_TUCHI_INTVAL));
//                // 繰り返し有効フラグを設定します。
//                paramCp.setOrikaeFlg
//                    (new Integer((String)sysResult.get(SystemAlarmSetupListBO.SETLIST_ORIKAE_FLG)).intValue());
//                // 通知端末種別CDを設定します。
//                paramCp.setTermTuchi
//                    (new Integer((String)sysResult.get(SystemAlarmSetupListBO.SETLIST_TERM_TUCHI)).intValue());
//                // 通知内容を設定します。
//                paramCp.setTuchiNm((String)sysResult.get(SystemAlarmSetupListBO.SETLIST_TUCHI_NM));
//                // ブロック支店CDを設定します。
//                if (sysResult.get(SystemAlarmSetupListBO.SETLIST_SITEN_CD) != null) {
//                    paramCp.setSitenCd(new Integer
//                            ((String)sysResult.get(SystemAlarmSetupListBO.SETLIST_SITEN_CD)).intValue());
//                }
//                // 県域支店CDを設定します。
//                if (sysResult.get(SystemAlarmSetupListBO.SETLIST_EIGYO_CD) != null) {
//                    paramCp.setEigyoCd
//                        (new Integer((String)sysResult.get(SystemAlarmSetupListBO.SETLIST_EIGYO_CD)).intValue());
//                }
//                // サービスセンタCDを設定します。
//                if (sysResult.get(SystemAlarmSetupListBO.SETLIST_SC_CD) != null) {
//                    paramCp.setScCd
//                        (new Integer((String)sysResult.get(SystemAlarmSetupListBO.SETLIST_SC_CD)).intValue());
//                }
//                // ビルIDを設定します。
//                if (sysResult.get(SystemAlarmSetupListBO.SETLIST_BILL_ID) != null) {
//                    paramCp.setBillId((String)sysResult.get(SystemAlarmSetupListBO.SETLIST_BILL_ID));
//                }
//                // 監視装置IDを設定します。
//                if (sysResult.get(SystemAlarmSetupListBO.SETLIST_SOTI_ID) != null) {
//                    paramCp.setSotiId((String)sysResult.get(SystemAlarmSetupListBO.SETLIST_SOTI_ID));
//                }
//
//                // 設置フロアCDを設定します。
//                if (sysResult.get(SystemAlarmSetupListBO.SETLIST_FLOOR_CD) != null) {
//                      String floorCd = (String)sysResult.get(SystemAlarmSetupListBO.SETLIST_FLOOR_CD);
//                    paramCp.setFloorCd(new Integer(floorCd).intValue());
//                }
//
//                // 装置群CDを設定します。
//                if (sysResult.get(SystemAlarmSetupListBO.SETLIST_SOTIGN_CD) != null) {
//                    paramCp.setSotignCd
//                        (new Integer((String)sysResult.get(SystemAlarmSetupListBO.SETLIST_SOTIGN_CD)).intValue());
//                }
//                // 装置種別群CDを設定します。
//                if (sysResult.get(SystemAlarmSetupListBO.SETLIST_SOTISBT_CD) != null) {
//                    paramCp.setSotisbtCd
//                        (new Integer((String)sysResult.get(SystemAlarmSetupListBO.SETLIST_SOTISBT_CD)).intValue());
//                }
//                // 資産管理会社CDを設定します。
//                if (sysResult.get(SystemAlarmSetupListBO.SETLIST_SISNKAI_CD) != null) {
//                    paramCp.setSisnkaiCd
//                        (new Integer((String)sysResult.get(SystemAlarmSetupListBO.SETLIST_SISNKAI_CD)).intValue());
//                }
//                // 警報内容CDを設定します。
//                if (sysResult.get(SystemAlarmSetupListBO.SETLIST_KEIHOU_CD) != null) {
//                    paramCp.setKeihouCd
//                        (new Integer((String)sysResult.get(SystemAlarmSetupListBO.SETLIST_KEIHOU_CD)).intValue());
//                }
//                // 警報種別CDを設定します。
//                if (sysResult.get(SystemAlarmSetupListBO.SETLIST_KEIHOUSBT_CD) != null) {
//                    paramCp.setKeihousbtCd
//                        (new Integer((String)sysResult.get(SystemAlarmSetupListBO.SETLIST_KEIHOUSBT_CD)).intValue());
//                }
//                // 警報識別CDを設定します。
//                if (sysResult.get(SystemAlarmSetupListBO.SETLIST_KEIHO_SIBT_CD) != null) {
//                    paramCp.setKeihoSibtCd
//                        (new Integer((String)sysResult.get(SystemAlarmSetupListBO.SETLIST_KEIHO_SIBT_CD)).intValue());
//                }
//                // 警報識別詳細CDを設定します。
//                if (sysResult.get(SystemAlarmSetupListBO.SETLIST_KEIHO_SIST_CD) != null) {
//                    paramCp.setKeihoSistCd
//                        (new Integer((String)sysResult.get(SystemAlarmSetupListBO.SETLIST_KEIHO_SIST_CD)).intValue());
//                }
//                // 有効期間開始日時を設定します。
//                if (sysResult.get(SystemAlarmSetupListBO.SETLIST_YUKO_FROM_MDT) != null) {
//                    paramCp.setYukoFromMdt
//                        (Timestamp.valueOf((String)sysResult.get(SystemAlarmSetupListBO.SETLIST_YUKO_FROM_MDT)));
//                }
//                // 有効期間完了日時を設定します。
//                if (sysResult.get(SystemAlarmSetupListBO.SETLIST_YUKO_END_MDT) != null) {
//                    paramCp.setYukoEndMdt
//                        (Timestamp.valueOf((String)sysResult.get(SystemAlarmSetupListBO.SETLIST_YUKO_END_MDT)));
//                }
//                // 東西OPCコードを設定します。
//                if (sysResult.get(SystemAlarmSetupListBO.SETLIST_OPSSBT_CD) != null) {
//                    paramCp.setWeOpcFlg(Integer.parseInt(
//                            (String) sysResult.get(SystemAlarmSetupListBO.SETLIST_OPSSBT_CD)));
//                }
//
//                if (MHH.isDebug()) {
//                    MHH.debug("*** 変更時（システムアラーム設定ID）***" + paramCp.getSysAlmRid());
//                    MHH.debug("*** 変更時（無効化フラグ）***" + paramCp.getMukoFlg());
//                    // アラーム名称です。
//                    MHH.debug("*** 変更時（アラーム名称）***" + paramCp.getAlmNm());
//                    // アラーム起動設定フラグです。
//                    MHH.debug("*** 変更時（ラーム起動設定フラグ）***" + paramCp.getAlmKidoFlg());
//                    // 進捗状況区分CD(起動)です。
//                    MHH.debug("*** 変更時（進捗状況区分CD(起動)）***" + paramCp.getSincyokuSCd());
//                    // 開始･完了フラグ(起動)です。
//                    MHH.debug("*** 変更時（開始･完了フラグ(起動)）***" + paramCp.getStEdSFlg());
//                    // 進捗状況区分CD(解除)です。
//                    MHH.debug("*** 変更時（進捗状況区分CD(解除)）***" +    paramCp.getSincyokuECd());
//                    // 開始･完了フラグ(解除)です。
//                    MHH.debug("*** 変更時（開始･完了フラグ(解除)）***" +    paramCp.getStEdEFlg());
//                    // 通知間隔です。
//                    MHH.debug("*** 変更時（通知間隔）***" + paramCp.getTuchiIntval());
//                    // 繰り返し有効フラグです。
//                    MHH.debug("*** 変更時（繰り返し有効フラグ）***" + paramCp.getOrikaeFlg());
//                    // 通知端末種別CDです。
//                    MHH.debug("*** 変更時（通知端末種別CD）***" + paramCp.getTermTuchi());
//                    // 通知内容です。
//                    MHH.debug("*** 変更時（通知内容）***" + paramCp.getTuchiNm());
//                    // ブロック支店CDです。
//                    MHH.debug("*** 変更時（ブロック支店CD）***" +   paramCp.getSitenCd());
//                    // 県域支店CDです。
//                    MHH.debug("*** 変更時（県域支店CD）***" +    paramCp.getEigyoCd());
//                    // サービスセンタCDです。
//                    MHH.debug("*** 変更時（サービスセンタCD）***" +    paramCp.getScCd());
//                    // ビルIDです。
//                    MHH.debug("*** 変更時（ビルID）***" +     paramCp.getBillId());
//                    // 監視装置IDです。
//                    MHH.debug("*** 変更時（監視装置ID）***" +     paramCp.getSotiId());
//                    // 設置フロアCDです。
//                    MHH.debug("*** 変更時（設置フロアCD）***" +    paramCp.getFloorCd());
//                    // 装置群CDです。
//                    MHH.debug("*** 変更時（装置群CD）***" +    paramCp.getSotignCd());
//                    // 装置種別群CDです。
//                    MHH.debug("*** 変更時（装置種別群CD）***" +     paramCp.getSotisbtCd());
//                    // 資産管理会社CDです。
//                    MHH.debug("*** 変更時（資産管理会社CD）***" +    paramCp.getSisnkaiCd());
//                    // 警報内容CDです。
//                    MHH.debug("*** 変更時（警報内容CD）***" +     paramCp.getKeihouCd());
//                    // 警報種別CDです。
//                    MHH.debug("*** 変更時（警報種別CD）***" +    paramCp.getKeihousbtCd());
//                    // 警報識別CDです。
//                    MHH.debug("*** 変更時（警報識別CD）***" +    paramCp.getKeihoSibtCd());
//                    // 警報識別詳細CDです。
//                    MHH.debug("*** 変更時（警報識別詳細CD）***" +      paramCp.getKeihoSistCd());
//                    // 有効期間開始日時です。
//                    MHH.debug("*** 変更時（有効期間開始日時）***" + paramCp.getYukoFromMdt());
//                    // 有効期間完了日時です。
//                    MHH.debug("*** 変更時（有効期間完了日時）***" + paramCp.getYukoEndMdt());
//                }
//            }
//        }
//
//        // CWK2-0056 MA 修正開始
////        SystemAlarmSetupCL frame = new SystemAlarmSetupCL();
////        frame.receiveParameter(this, paramCp);
////        frame.setVisible(true);
//        setupFrame = new SystemAlarmSetupCL();
//        setupFrame.receiveParameter(this, paramCp);
//        setupFrame.setVisible(true);
//        // CWK2-0056 MA 修正終了
        // IV-V1-2-1 削除終了
    }

    // CWK2-0056 MA 追加開始
    /**
     * <p>[概 要] 子画面を開くことが可能である状態かを判定します。</p>
     * <p>[詳 細] メソッドないに記述されている子画面がひとつでも開いている、</p>
     * <p>      または開こうとしている場合は、falseを返します。
     * <p>[備 考] CWK2-0056 MA 対応により追加。</p>
     * @return 判定結果
     */
    private boolean canDisplayChildFrame() {
        // IV-V1-2-1 削除開始
//        // システムアラーム設定画面が表示中、又は表示/終了途中であるかを判定します。
//        if (setupFrame != null && setupFrame.isDisplayable()) {
//            if (MHH.isDebug()) {
//                MHH.debug("システムアラーム設定画面が起動済みです。");
//            }
//            return false;
//        }
//
//        // システムアラーム削除ダイアログが表示中、又は表示/終了途中であるかを判定します。
//        if (deleteDialog != null && deleteDialog.isDisplayable()) {
//            if (MHH.isDebug()) {
//                MHH.debug("システムアラーム削除確認ダイアログが起動済みです。");
//            }
//            return false;
//        }
//
//        // 全ての画面が表示されていない、または表示/終了途中でない場合trueを返します。
        // IV-V1-2-1 削除終了
        return true;
    }
    // CWK2-0056 MA 追加終了

    /**
     * <p>[概 要] 検索処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void select() {
        // IV-V1-2-1 削除開始
//        // 初期処理の場合です。
//        // リクエストＢＯを作成します。
//        SystemAlarmSetupListBO reqBo = new SystemAlarmSetupListBO();
//        // メッセージIDをセットします。
//        reqBo.setMessageId(SystemAlarmSetupListBO.MESSAGE_ID);
//
//        // 処理分岐区分をセットします。
//        reqBo.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_1);
//
//        // 送信元機能IDをセットします。
//        reqBo.setSenderFunctionId(FUNCTION_ID);
//        // 送信元機能名をセットします。
//        reqBo.setSenderFunctionName(this.getTitle());
//
//        // リクエストBOを配列にします。
//        req = getReqAllArea(reqBo);
//
//        // コンポーネントの状態を初期化します。
//        initializeComponent();
//
//        // サーバ側処理を非同期で行うスレッドを生成します。
//        SComAllAreaEventThread thrd = new SComAllAreaEventThread(this, req);
//        thrd.start();
        // IV-V1-2-1 削除終了

    }

    /**
     * <p>[概 要] 削除処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void delProcess() {
        // IV-V1-2-1 削除開始
//        // 選択された項目の削除の場合です。
//        // リクエストＢＯを作成します。
//        SystemAlarmSetupListBO reqBo = new SystemAlarmSetupListBO();
//
//        // メッセージIDをセットします。
//        reqBo.setMessageId(SystemAlarmSetupListBO.MESSAGE_ID);
//
//        // 処理分岐区分をセットします。
//        reqBo.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_2);
//
//        // 送信元機能IDをセットします。
//        reqBo.setSenderFunctionId(FUNCTION_ID);
//        // 送信元機能名をセット
//        reqBo.setSenderFunctionName(this.getTitle());
//
//        // リクエストBOを配列にします。
//        req = getReqAllArea(reqBo);
//
//        // 削除IDをセットします。
//        if ((ClientCommonInfo.getInstance()).isAllAreasClient()) {
//            req[0].setSysAlmRidList(getDeleteDataList(req[0].getOpcSbtCd()));
//            req[1].setSysAlmRidList(getDeleteDataList(req[1].getOpcSbtCd()));
//            if (req[1].getSysAlmRidList().size() == 0) {
//                removeReqAllArea(1);
//            }
//            if (req[0].getSysAlmRidList().size() == 0) {
//                removeReqAllArea(0);
//            }
//        } else {
//            req[0].setSysAlmRidList(getDeleteDataList(req[0].getOpcSbtCd()));
//        }
//
//        // サーバ側処理を非同期で行うスレッドを生成します。
//        SComAllAreaEventThread thrd = new SComAllAreaEventThread(this, req);
//        thrd.start();
        // IV-V1-2-1 削除終了

    }

    /**
     * <p>[概 要] 削除データリストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param opcSsbtCd 東西識別コード
     * @return 削除データリスト
     */
    private List getDeleteDataList(int opcSsbtCd) {
        // IV-V1-2-1 削除開始 
        // // 選択された項目の削除の場合です。
        // HashMap sysResult = new HashMap();
        // List delAlmIdList = new ArrayList();
        // // CWK2-0030MA 削除開始
        // // String id = null;
        // // CWK2-0030MA 削除終了
        // String opcCd = null;
        // // wk変数
        // int wkSetupKind;
        // int wkKeihoSistCd;
        // for (int i = 0; i < checkBoxList.size(); i++) {
        //     // チェックされたレコードの場合です。
        //     if (((BaseCheckBox)checkBoxList.get(i)).isSelected()) {
        //         sysResult = (HashMap)list.get(i);
        //         // CWK2-0030MA 削除開始
        //         // id = (String)sysResult.get(SystemAlarmSetupListBO.SETLIST_SYS_ALM_ID);
        //         // CWK2-0030MA 削除開始
        //         opcCd = (String)sysResult.get(SystemAlarmSetupListBO.SETLIST_OPSSBT_CD);
        //         if (Integer.parseInt(opcCd) == opcSsbtCd) {
        //             // CWK2-0030MA 修正開始
        //             // delAlmIdList.add(id);
        //             SComSystemAlarmDelBO delBo = new SComSystemAlarmDelBO();
        //             // システムアラーム設定ＩＤ
        //             delBo.setSysAlmRid(Long.parseLong(
        //                     (String)sysResult.get(SystemAlarmSetupListBO.SETLIST_SYS_ALM_ID)));
        //             // アラーム名称
        //             delBo.setAlmNm((String)sysResult.get(SystemAlarmSetupListBO.SETLIST_ALM_NM));
        //             // ブロック支店ＣＤ
        //             if (sysResult.get(SystemAlarmSetupListBO.SETLIST_SITEN_CD) == null) {
        //                 delBo.setSitenCd(NullValueConstants.INT_NULL);
        //             } else {
        //                 delBo.setSitenCd(Integer.parseInt(
        //                         (String)sysResult.get(SystemAlarmSetupListBO.SETLIST_SITEN_CD)));
        //             }
        //             // 県域支店ＣＤ
        //             if (sysResult.get(SystemAlarmSetupListBO.SETLIST_EIGYO_CD) == null) {
        //                 delBo.setEigyoCd(NullValueConstants.INT_NULL);
        //             } else {
        //                 delBo.setEigyoCd(Integer.parseInt(
        //                         (String)sysResult.get(SystemAlarmSetupListBO.SETLIST_EIGYO_CD)));
        //             }
        //             // サービスセンタＣＤ
        //             if (sysResult.get(SystemAlarmSetupListBO.SETLIST_SC_CD) == null) {
        //                 delBo.setScCd(NullValueConstants.INT_NULL);
        //             } else {
        //                 delBo.setScCd(Integer.parseInt(
        //                         (String)sysResult.get(SystemAlarmSetupListBO.SETLIST_SC_CD)));
        //             }
        //             // ビルＩＤ
        //             delBo.setBillId(
        //                     (String)sysResult.get(SystemAlarmSetupListBO.SETLIST_BILL_ID));
        //             // ビル名称
        //             delBo.setBillNm(SComFomatter.convertToNull(
        //                     (String)sysResult.get(SystemAlarmSetupListBO.SETLIST_BILL_NM)));
        //             // 設置フロアＣＤ
        //             if (sysResult.get(SystemAlarmSetupListBO.SETLIST_FLOOR_CD) == null) {
        //                 delBo.setFloorCd(NullValueConstants.INT_NULL);
        //             } else {
        //                 delBo.setFloorCd(Integer.parseInt(
        //                         (String)sysResult.get(SystemAlarmSetupListBO.SETLIST_FLOOR_CD)));
        //             }
        //             // 設置フロア名称
        //             delBo.setFloorNm(SComFomatter.convertToNull(
        //                     (String)sysResult.get(SystemAlarmSetupListBO.SETLIST_FLOOR_NM)));
        //             // 監視装置ＩＤ
        //             delBo.setSotiId(
        //                     (String)sysResult.get(SystemAlarmSetupListBO.SETLIST_SOTI_ID));
        //             // 資産管理会社ＣＤ（装置・混在）
        //             if (sysResult.get(SystemAlarmSetupListBO.SETLIST_SISNKAI_CD) == null) {
        //                 delBo.setSisnkaiCd(NullValueConstants.INT_NULL);
        //             } else {
        //                 delBo.setSisnkaiCd(Integer.parseInt(
        //                         (String)sysResult.get(SystemAlarmSetupListBO.SETLIST_SISNKAI_CD)));
        //             }
        //             // 資産管理会社名称（混在）
        //             delBo.setSisnkaiNm(SComFomatter.convertToNull(
        //                     (String)sysResult.get(SystemAlarmSetupListBO.SETLIST_SISNKAI_NM)));

        //             // アラーム起動設定フラグ
        //             if (sysResult.get(SystemAlarmSetupListBO.SETLIST_ALM_KIDO_FLG) != null) {
        //                 wkSetupKind =
        //                         ((BigDecimal)sysResult.get(SystemAlarmSetupListBO.SETLIST_ALM_KIDO_FLG)).intValue();

        //                 // 対応進捗以外の場合、警報内容名称・警報種別名称の編集を行なう。
        //                 if (wkSetupKind != AlmKidoFlgConstants.FLG_TAIYO) {

        //                     // 計測しきい値の場合は、警報識別詳細の編集を行なう。
        //                     if (wkSetupKind == AlmKidoFlgConstants.FLG_KEISOKU) {
        //                         // 警報識別詳細
        //                         if (sysResult.get(SystemAlarmSetupListBO.SETLIST_KEIHO_SIST_CD) != null) {
        //                             wkKeihoSistCd = Integer.parseInt(
        //                                     (String)sysResult.get(SystemAlarmSetupListBO.SETLIST_KEIHO_SIST_CD));
        //                         } else {
        //                             wkKeihoSistCd = NullValueConstants.INT_NULL;
        //                         }

        //                         if (wkKeihoSistCd == KeihoSistCdConstants.MONITOR_MAX) {
        //                             // 警報内容名称
        //                             delBo.setKeihouNm(
        //                                     (String)sysResult.get(SystemAlarmSetupListBO.SETLIST_A_KEISOKU_NM)
        //                                     + FULL_HALF + KN_UP);
        //                         } else if (wkKeihoSistCd == KeihoSistCdConstants.MONITOR_MIN) {
        //                             // 警報内容名称
        //                             delBo.setKeihouNm(
        //                                     (String)sysResult.get(SystemAlarmSetupListBO.SETLIST_A_KEISOKU_NM)
        //                                     + FULL_HALF + KN_DN);
        //                         } else {
        //                             // 警報内容名称
        //                             delBo.setKeihouNm(
        //                                     (String)sysResult.get(SystemAlarmSetupListBO.SETLIST_A_KEISOKU_NM));
        //                         }
        //                     } else {
        //                         // 警報内容名称
        //                         delBo.setKeihouNm(
        //                                 (String)sysResult.get(SystemAlarmSetupListBO.SETLIST_KEIHOU_NM));
        //                     }

        //                     // 警報種別名称
        //                     delBo.setKeihousbtNm(
        //                             (String)sysResult.get(SystemAlarmSetupListBO.SETLIST_KEIHOUSBT_NM));

        //                 }
        //             }

        //             delAlmIdList.add(delBo);
        //             // CWK2-0030MA 修正開始
        //         }
        //     }
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return delAlmIdList;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] コンテントペインを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return コンテントペイン
     */
    private BasePanel getBaseContentPane() {
        // IV-V1-2-1 削除開始
        // if (baseContentPane == null) {
        //     baseContentPane = new BasePanel();
        //     baseContentPane.setLayout(null);
        //     baseContentPane.add(getNewSetupButton(), null);
        //     baseContentPane.add(getSetChaButton(), null);
        //     baseContentPane.add(getSetDelButton(), null);
        //     baseContentPane.add(getTableList(), null);
        //     baseContentPane.add(getBufferTableList(), null);
        //     baseContentPane.add(getCloseButton(), null);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return baseContentPane;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 新規設定ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新規設定ボタン
     */
    private BaseButton getNewSetupButton() {
        // IV-V1-2-1 削除開始
        // if (newSetupButton == null) {
        //     newSetupButton = new BaseButton();
        //     newSetupButton.setBounds(12, 477, 96, 25);
        //     newSetupButton.setText("新規設定");
        //     newSetupButton.addActionListener(new ActionListener() {
        //         public void actionPerformed(ActionEvent e) {
        //             // 激甚フラグチェックをします。
        //             if (isGekijin(req[0].getOpcSbtCd())) {
        //                 return;
        //             }
        //             runNewSetup();
        //         }
        //     });
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return newSetupButton;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 新規設定ボタンを押下時の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void runNewSetup() {
        // IV-V1-2-1 削除開始
//        // CWK2-0056 MA 追加開始
//        // システムアラーム設定画面が表示可能かを判定します。
//        if (!canDisplayChildFrame()) {
//            return;
//        }
//        // CWK2-0056 MA 追加終了
//        // システムアラーム設定を呼び出します。
//        // CWK2-0056 MA 修正行
////        SystemAlarmSetupCL frame = new SystemAlarmSetupCL();
//        setupFrame = new SystemAlarmSetupCL();
//        SystemAlarmSetupCP cp = new SystemAlarmSetupCP();
//        // cp に東西OPC識別CDだけ設定します。
//        cp.setWeOpcFlg(opcKbn);
//        // CWK2-0056 MA 修正開始
////        frame.receiveParameter(this, cp);
////        frame.setVisible(true);
//        setupFrame.receiveParameter(this, cp);
//        setupFrame.setVisible(true);
//        // CWK2-0056 MA 修正終了
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 設定変更ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定変更ボタン
     */
    private BaseButton getSetChaButton() {
        // IV-V1-2-1 削除開始
        // if (setChgButton == null) {
        //     setChgButton = new BaseButton();
        //     setChgButton.setBounds(114, 477, 96, 25);
        //     setChgButton.setText("設定変更");
        //     setChgButton.addActionListener(new ActionListener() {
        //         public void actionPerformed(ActionEvent e) {
        //             // 激甚フラグチェックをします。
        //             if (isGekijin(req[0].getOpcSbtCd())) {
        //                 return;
        //             }
        //             setChgBtnActnPerformed();
        //         }
        //     });
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return setChgButton;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 設定変更ボタン押下時の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void setChgBtnActnPerformed() {
         // IV-V1-2-1 削除開始
//        // 選択された情報変更プロセスを実行します。
//        infoModifyStart();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 設定削除ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定削除ボタン
     */
    private BaseButton getSetDelButton() {
        // IV-V1-2-1 削除開始
        // if (setDelButton == null) {
        //     setDelButton = new BaseButton();
        //     setDelButton.setBounds(216, 477, 96, 25);
        //     setDelButton.setText("設定削除");
        //     setDelButton.addActionListener(new ActionListener() {
        //         public void actionPerformed(ActionEvent e) {
        //             // 激甚フラグチェックをします。
        //             if (isGekijin(req[0].getOpcSbtCd())) {
        //                 return;
        //             }
        //             // CWK2-0072 SP 追加開始
        //             if (!checkUpperLimitValue()) {
        //                 showLimitErrorDialog();
        //                 return;
        //             }
        //             // CWK2-0072 SP 追加終了
        //             setDelBtnActnPerformed();
        //         }
        //     });
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return setDelButton;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 設定削除ボタン押下時の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void setDelBtnActnPerformed() {
        // IV-V1-2-1 削除開始
//        // 削除確認ログを出力します。
//        sysAlmDelete();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] チェック条件の対するダイアログを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void sysAlmDelete() {
        // IV-V1-2-1 削除開始
//        // CWK2-0056 MA 追加開始
//        // 削除確認ダイアログが表示可能か判定します。
//        if (!canDisplayChildFrame()) {
//            return;
//        }
//        // CWK2-0056 MA 追加終了
//        SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
//        // CWK2-0056 MA 修正開始
////        // ダイアログを生成します。
////        dialog = BaseDialog.createDialog(this,
////                        this.getTitle(),
////                        sdf.format(new Date()),
////                        DialogConstants.BUTTON_KIND_YESNO,
////                        DialogConstants.MESSAGE_KIND_QUESTION,
////                        DELETE_CONFIRM_DIALOG,
////                        DELETE_MESSAGE);
////        // ダイアログを表示します。
////        dialog.showDialog();
//        // ダイアログを生成します。
//        deleteDialog = BaseDialog.createDialog(this,
//                        this.getTitle(),
//                        sdf.format(new Date()),
//                        DialogConstants.BUTTON_KIND_YESNO,
//                        DialogConstants.MESSAGE_KIND_QUESTION,
//                        DELETE_CONFIRM_DIALOG,
//                        DELETE_MESSAGE);
//        // ダイアログを表示します。
//        deleteDialog.showDialog();
//        // CWK2-0056 MA 修正終了
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] ダイアログのボタン押下を受け取ります。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {
        // IV-V1-2-1 削除開始
//        if (answer == DialogConstants.YES_OPTION) {
//            // 削除行います。
//            delProcess();
//        } else if (answer == DialogConstants.OK_OPTION) {
//            // サーバエラーが発生した場合です。
//            if ((ClientCommonInfo.getInstance()).isAllAreasClient()) {
//                // CWK2-0020 MA 修正行
////                if (allAreaErrorFlg) {
//                if (allAreaErrorFlg || !errorFlg) {
//                    // 東西両方エラーの場合は、画面を閉じる。
//                    closeActionPerformed();
//                }
//            } else {
//                // CWK2-0020 MA 修正行
////                if (allAreaErrorFlg) {
//                if (allAreaErrorFlg || errorFlg) {
//                    // 画面を閉じる必要が有る場合。
//                    closeActionPerformed();
//                }
//            }
//            // 画面の再表示
//            if (reIndicatFlg) {
//                select();
//            }
//        }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 閉じるボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 閉じるボタン
     */
    private BaseButton getCloseButton() {

        // IV-V1-2-1 削除開始
        // if (closeButton == null) {
        //     closeButton = new BaseButton();
        //     closeButton.setText("閉じる");
        //     closeButton.setLocation(705, 477);
        //     closeButton.addActionListener(new CloseButtonActionAdapter(this));
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更完了
//        return closeButton;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] テーブルカラムヘッダのデータです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public static final String[][] TABLE_COLUMN_HEDAER = {
        {"選択", "", "アラーム名称", "エリア",
            "フロア" + ClientUtil.LINE_SEPARATOR + "設備" + ClientUtil.LINE_SEPARATOR + "号器",
            "設備群" + ClientUtil.LINE_SEPARATOR + "設備種別群" + ClientUtil.LINE_SEPARATOR + "設備資産管理会社",
            "起動契機", "解除契機", "通知時間", "通知端末", "有効期間", "通知内容"},
        {"", "無効", "", "県域", "", "",
            "", "", "", "", "", ""},
        {"", "アラーム", "", "サービスセンタ", "", "",
            "", "", "", "", "", ""},
        {"", "", "", "ビル", "", "",
            "", "", "", "", "", ""}
        };

    /**
     * テーブルカラムヘッダの数です。
     */
    private static final int TABLE_COLUMN_SIZE = TABLE_COLUMN_HEDAER[0].length;

    /**
     * データ追加時の改行数です。
     */
    private static final int INCREMENT_GAP = 4;

    /**
     * グループ化行数です。
     */
    private static final int ROW_GROUP_SIZE = 4;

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
        //     // スクロールバーの制御をします。
        //     tableList.setHorizSBDisplay(JCTableEnum.SBDISPLAY_NEVER);
        //     tableList.setVisible(true);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return tableList;
        return null;
        // IV-V1-2-1 変更終了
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
        //     // スクロールバーの制御をします。
        //     tableList.setHorizSBDisplay(JCTableEnum.SBDISPLAY_NEVER);
        //     bufferTableList.setVisible(false);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return bufferTableList;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] テーブルを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テーブル
     */
    private BaseTable createTable() {
        // IV-V1-2-1 削除開始
        // // テーブルを生成します。
        // BaseTable tmpTable = new BaseTable();

        // // 行選択不可を設定します。
        // tmpTable.setSelectionPolicy(JCTableEnum.SELECT_NONE);
        // tmpTable.setBounds(12, 12, 800, 453);
        // // 固定項目の設定（アラーム名称まで）します。
        // tmpTable.setFrozenColumns(3);

        // tmpTable.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
        // // カラムヘッダーを生成します。
        // IBaseTableRowGroup columnHeader = createTableHeader();
        // // カラムの幅を作成します。
        // int[] columnWidth = {36, 60, 200, 168, 240, 300, 188, 84, 84, 72, 120, 316};
        // // テーブルにヘッダを追加します。
        // tmpTable.setColumnHeader(columnHeader, columnWidth);

        // tmpTable.addSpannedRange(new JCCellRange(0, 0, 3, 0));
        // tmpTable.addSpannedRange(new JCCellRange(0, 2, 3, 2));
        // tmpTable.addSpannedRange(new JCCellRange(0, 4, 3, 4));
        // tmpTable.addSpannedRange(new JCCellRange(0, 5, 3, 5));
        // tmpTable.addSpannedRange(new JCCellRange(0, 6, 3, 6));
        // tmpTable.addSpannedRange(new JCCellRange(0, 7, 3, 7));
        // tmpTable.addSpannedRange(new JCCellRange(0, 8, 3, 8));
        // tmpTable.addSpannedRange(new JCCellRange(0, 9, 3, 9));
        // tmpTable.addSpannedRange(new JCCellRange(0, 10, 3, 10));
        // tmpTable.addSpannedRange(new JCCellRange(0, 11, 3, 11));
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return tmpTable;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] テーブルを返します。</p>
     * <p>[詳 細] カラムヘッダの設定まで行ってください。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 生成されたカラムヘッダ
     */
    private IBaseTableRowGroup createTableHeader() {

        // IV-V1-2-1 削除開始
        // // ヘッダ行(複数行のヘッダをグループ化するためにBaseTableRowGroupを用いる)
        // BaseTableRowGroup columnHeader = null;
        // // ボーダーサイドです。
        // int cellBorderSide = 0;
        // // セルスタイルです。
        // BaseCellStyle cellStyle = null;
        // // データ行です。
        // BaseTableRow tablerow = null;

        // columnHeader = new BaseTableRowGroup(TABLE_COLUMN_SIZE);

        // for (int i = 0; i < TABLE_COLUMN_HEDAER.length; i++) {

        //     // カラム数を指定して、行のインスタンスを作成します。
        //     tablerow = new BaseTableRow(TABLE_COLUMN_SIZE);
        //     // 高さを決定
        //     tablerow.setHeight(ROW_HEIGHT);
        //     for (int j = 0; j < TABLE_COLUMN_SIZE; j++) {

        //         // カラム名称をセットします。
        //         tablerow.setValueAt(TABLE_COLUMN_HEDAER[i][j], j);

        //         // セルスタイルを作成し以下を設定します。
        //         cellStyle = new BaseCellStyle();

        //         // カラムのボーダー設定変数を初期化します。
        //         cellBorderSide = 0;
        //         cellBorderSide = cellBorderSide
        //                                 | JCTableEnum.BORDERSIDE_LEFT
        //                                 | JCTableEnum.BORDERSIDE_RIGHT;
        //         if (i == 0) {
        //             // １行目なら上ボーダー有りを設定します。
        //             cellBorderSide = cellBorderSide
        //                                 | JCTableEnum.BORDERSIDE_TOP;
        //             if (j == 0 || j == 2 || j == 4 || j == 5 || j == 6 || j == 7 || j == 8
        //                 || j == 9 || j == 10 || j == 11 || j == 12) {
        //                 cellBorderSide = cellBorderSide
        //                 | JCTableEnum.BORDERSIDE_BOTTOM;
        //             }
        //         } else if (i == TABLE_COLUMN_HEDAER.length - 1) {
        //             // １行目なら上ボーダー有りを設定します。
        //             cellBorderSide = cellBorderSide
        //                                 | JCTableEnum.BORDERSIDE_BOTTOM;
        //         }

        //         // 水平位置を中央に設定します。
        //         cellStyle.setHorizontalAlignment(BaseLabel.CENTER);
        //         // 垂直位置を中央に設定します。
        //         cellStyle.setVerticalAlignment(BaseLabel.CENTER);

        //         // カラムヘッダセルのボーダーサイドを設定します。
        //         cellStyle.setCellBorderSides(cellBorderSide);

        //         // セルの編集不可に設定します。
        //         cellStyle.setEditable(false);

        //         // カラムヘッダのボーダーを設定します。
        //         cellStyle.setCellBorder(new JCCellBorder(JCTableEnum.BORDER_OUT));

        //         // スタイルをセットします。
        //         tablerow.setCellStyleAt(cellStyle, j);
        //     }
        //     // 作成した行をヘッダーに設定します。
        //     columnHeader.addTableRow(tablerow);
        // }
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
    public void updSystemAlarmSetupListTable() {
        // IV-V1-2-1 削除開始
//        // 可視テーブルです。
//        final BaseTable viewTable;
//        // バッファテーブルです。
//        final BaseTable bufferTable;
//
//        // 表示テーブルが可視の場合です。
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
//        // CWK2-0020 MA 追加開始
//        // テーブルの初期化です。
//        bufferTable.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
//        bufferTable.removeAllData();
//        checkBoxList.clear();
//        // CWK2-0020 MA 追加終了
//
//        // ヘッダ以外の行の場合は、スパンレンジ（セルの結合情報）を削除（初期化）します。
//        // ヘッダの行数だけスタート行数に加えます。
//        int startRow = TABLE_COLUMN_HEDAER.length;
//        int endRow = 0;
//        Collection con = bufferTable.getSpannedRanges();
//        if (con != null) {
//            Iterator itr = con.iterator();
//            while (itr.hasNext()) {
//                JCCellRange range = (JCCellRange) itr.next();
//                if (range.start_row >= startRow) {
//                    bufferTable.removeSpannedRange(range);
//                }
//            }
//        }
//
//        // メインデータのリストの数だけループします。
//        int mainMaxSize = listData.size();
//        ArrayList tableRows = new ArrayList(mainMaxSize);
//
//        for (int rowGroupCnt = 0; rowGroupCnt < mainMaxSize; rowGroupCnt++) {
//            // バッファテーブルに行グループを作成して追加します。
//            tableRows.add(createTableData(rowGroupCnt));
//        }
//
//        bufferTable.addTableRowGroups(tableRows);
//        if (MHH.isDebug()) {
//            MHH.debug("テーブルの論理行数[" + bufferTable.getNumRows() + "]");
//        }
//
//        // 明細部の結合です。
//        // 行グループの件数分繰り返す
//        for (int i = 0; i < mainMaxSize; i++) {
//            endRow = startRow + INCREMENT_GAP - 1;
//            // 結合を設定します。
//            bufferTable.addSpannedRange(new JCCellRange(startRow, 0,
//                    endRow, 0));
//            // スタート行数に行グループの行数を加えます。
//            startRow += bufferTable.getTableRowGroup(i).getGroupRowCount();
//        }
//
//        // AWTイベントディスパッチスレッドで非同期的に実行します。
//        SwingUtilities.invokeLater(new Runnable() {
//            public void run() {
//                viewTable.setVisible(false);
//                bufferTable.setVisible(true);
//            }
//        });
//
//        // 可視テーブルのカラムヘッダー以外の全行を削除します。
//        viewTable.removeAllData();
//        if (mainMaxSize > 0) {
//            // スクロールバーの制御をします。
//            bufferTable.setHorizSBDisplay(JCTableEnum.SBDISPLAY_AS_NEEDED);
//        } else {
//            // スクロールバーの制御をします。
//            bufferTable.setHorizSBDisplay(JCTableEnum.SBDISPLAY_NEVER);
//        }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 通知間隔を表示用に変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param str DBから取得した通知時間(4桁数字)文字列
     * @param orikaeFlg 繰り返し有効フラグ
     * @return 表示用の通知時間
     */
    private String getFormattedInterval(String str, String orikaeFlg) {
        // IV-V1-2-1 削除開始
        // String ret = "";
        // if (str != null && str.length() > 0) {
        //     // 時間です。
        //     int hour = new Integer(str.substring(0, 2)).intValue();
        //     if (hour > 0) {
        //         ret += String.valueOf(hour) + "時間";
        //     }
        //     // 分です。
        //     int min = new Integer(str.substring(2, 4)).intValue();
        //     if (min > 0) {
        //         ret += min + "分";
        //     }
        //     // 繰り返し有効フラグによる表示形式。
        //     if (orikaeFlg != null && orikaeFlg.equals("1")) {
        //         ret += "毎";
        //     } else {
        //         ret += "後";
        //     }
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return ret;
        return null;
        // IV-V1-2-1 変更終了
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
        // list = listData;

        // // ボーダーサイドです。
        // int cellBorderSide = 0;

        // // セルスタイルです。
        // BaseCellStyle cellStyle = null;

        // // 明細行グループです。
        // BaseTableRowGroup columnData = null;

        // // データ行です。
        // BaseTableRow tablerow = null;

        // // 検索データを取得します。
        // HashMap sysResultMap = new HashMap();

        // columnData = new BaseTableRowGroup(TABLE_COLUMN_SIZE, ROW_GROUP_SIZE, INCREMENT_GAP);

        // // アラーム起動設定フラグ
        // int almKidoFlg = NullValueConstants.INT_NULL;

        // // ４行ループ　Ｉ
        // for (int i = 0; i < 4; i++) {
        //     if (i == 0) {
        //         sysResultMap = (HashMap)list.get(rowGroupCnt);

        //         // アラーム起動設定フラグを取得します。
        //         almKidoFlg = ((BigDecimal)sysResultMap.get(
        //                 SystemAlarmSetupListBO.SETLIST_ALM_KIDO_FLG)).intValue();
        //     }
        //     // カラム数を指定して、行のインスタンスを作成します。
        //     tablerow = new BaseTableRow(TABLE_COLUMN_SIZE);

        //     // 列ループ　Ｊ
        //     for (int j = 0; j < TABLE_COLUMN_SIZE; j++) {
        //         // データをセットします。
        //         if (j == 0 && columnData.getGroupRowCount() == 0) {
        //             // チェックボックスを作成します。
        //             BaseCheckBox checkBox = new BaseCheckBox();
        //             // チェックボックスを非選択状態に設定します。
        //             checkBox.setSelected(false);
        //             // チェックボックスを透明化に設定します。
        //             checkBox.setOpaque(false);
        //             //チェックボックスにアクションを追加します。
        //             checkBox.addItemListener(new ItemListener() {
        //                 public void itemStateChanged(ItemEvent e) {
        //                     changeCheckCount(e.getStateChange());
        //                 }
        //             });
        //             // チェックボックスをリストに格納します。
        //             checkBoxList.add(checkBox);
        //             // サイズを設定します。
        //             checkBox.setSize(20, 15);

        //             // チェックボックスをアイテムに設置します。
        //             tablerow.setValueAt(checkBox, j);
        //             BaseCellStyle cellStyle2 = new BaseCellStyle();
        //             tablerow.getTableCellItemAt(j).setCellStyle(cellStyle2);
        //         }

        //         // 通知内容を５０桁４行に分割格納します。
        //         String[] naiyo = StringSplitter.split
        //             ((String)sysResultMap.get(SystemAlarmSetupListBO.SETLIST_TUCHI_NM), 50, NR);
        //         if (i == 0) { // １行目
        //             if (j == 1) { // (NULL -> ‐)
        //                 // 無効化アラームを表示します。
        //                 if (sysResultMap.get(SystemAlarmSetupListBO.SETLIST_MUKO_FLG) != null) {
        //                     String myko = (String)sysResultMap.get(SystemAlarmSetupListBO.SETLIST_MUKO_FLG);
        //                     if (new Integer(myko).intValue() == yukoFlg) {
        //                         tablerow.setValueAt(" ", j);
        //                     } else if (new Integer(myko).intValue() == mukoFlg) {
        //                        tablerow.setValueAt("●", j);
        //                     }
        //                 } else {
        //                     // (NULL -> ‐)
        //                     tablerow.setValueAt(SComFomatter.n2FullDisp(
        //                             sysResultMap.get(SystemAlarmSetupListBO.SETLIST_MUKO_FLG)), j);
        //                 }
        //             } else if (j == 2) { // NN
        //                 //アラーム名称を表示します。
        //                 if (sysResultMap.get(SystemAlarmSetupListBO.SETLIST_ALM_NM) != null) {
        //                     tablerow.setValueAt(sysResultMap.get(SystemAlarmSetupListBO.SETLIST_ALM_NM), j);
        //                 }
        //             } else if (j == 3) { // ???
        //                 // エリアを表示します。(ブロック支店名称) (NULL -> 全角)
        //                 if (sysResultMap.get(SystemAlarmSetupListBO.SETLIST_SITEN_NM) != null) {
        //                     tablerow.setValueAt(sysResultMap.get(SystemAlarmSetupListBO.SETLIST_SITEN_NM), j);
        //                 } else {
        //                     tablerow.setValueAt(BLANK_DISP, j);
        //                 }
        //             } else if (j == 4) { // ???
        //                 // 監視装置のフロア名称を表示します。
        //                 if (sysResultMap.get(SystemAlarmSetupListBO.SETLIST_FLOOR_NM) != null) {
        //                     tablerow.setValueAt(sysResultMap.get(SystemAlarmSetupListBO.SETLIST_FLOOR_NM), j);
        //                 }
        //             } else if (j == 5) { // NN
        //                 // 装置群名称(設備群)を表示します。
        //                 if (sysResultMap.get(SystemAlarmSetupListBO.SETLIST_SOTIGN_NM) != null) {
        //                     tablerow.setValueAt(sysResultMap.get(SystemAlarmSetupListBO.SETLIST_SOTIGN_NM), j);
        //                 }
        //             } else if (j == 6) { // CM
        //                 // アラーム起動設定名称を表示します。
        //                 if (sysResultMap.get(SystemAlarmSetupListBO.SETLIST_ALM_KIDO_NM) != null) {
        //                     tablerow.setValueAt
        //                         (sysResultMap.get(SystemAlarmSetupListBO.SETLIST_ALM_KIDO_NM), j);
        //                 }
        //             } else if (j == 7) { // CM
        //                 // アラーム解除契機名称を表示します。
        //                 if (sysResultMap.get(SystemAlarmSetupListBO.SETLIST_ALM_KAIJYO_NM) != null) {
        //                     tablerow.setValueAt
        //                         (sysResultMap.get(SystemAlarmSetupListBO.SETLIST_ALM_KAIJYO_NM), j);
        //                 }
        //             } else if (j == 8) { // NN
        //                 // 通知時間を表示します。
        //                 if (sysResultMap.get(SystemAlarmSetupListBO.SETLIST_TUCHI_INTVAL) != null) {
        //                     // 通知間隔を取得します。
        //                     String tuchiIntval = (String)sysResultMap.get(SystemAlarmSetupListBO.SETLIST_TUCHI_INTVAL);
        //                     if (tuchiIntval != null && tuchiIntval.length() > 0) {
        //                         // 繰り返し有効フラグを取得します。
        //                         String orikaeFlg = (String)sysResultMap.get(SystemAlarmSetupListBO.SETLIST_ORIKAE_FLG);
        //                         // テーブルに追加します。
        //                         tablerow.setValueAt(getFormattedInterval(tuchiIntval, orikaeFlg), j);
        //                     }
        //                 }
        //             } else if (j == 9) { // CM
        //                 // 通知端末を表示します。
        //                 if (sysResultMap.get(SystemAlarmSetupListBO.SETLIST_TSUCHI_NM) != null) {
        //                     tablerow.setValueAt(sysResultMap.get(SystemAlarmSetupListBO.SETLIST_TSUCHI_NM), j);
        //                 }
        //             } else if (j == 10) { // (NULL -> ‐)
        //                 // 有効期間開始日時表示します。
        //                 if (sysResultMap.get(SystemAlarmSetupListBO.SETLIST_YUKO_FROM_MDT) != null) {
        //                     String time = (String)sysResultMap.get(SystemAlarmSetupListBO.SETLIST_YUKO_FROM_MDT);
        //                     String year = time.substring(0, 4) + "/";
        //                     String month = time.substring(5, 7) + "/";
        //                     tablerow.setValueAt(year + month +  time.substring(8, 16), j);
        //                 } else {
        //                     // NULL -> -
        //                     tablerow.setValueAt(SComFomatter.n2HalfDisp(
        //                         sysResultMap.get(SystemAlarmSetupListBO.SETLIST_YUKO_FROM_MDT)), j);
        //                 }
        //             } else if (j == 11) { // NN
        //                 // 通知内容表示します。
        //                 if (sysResultMap.get(SystemAlarmSetupListBO.SETLIST_TUCHI_NM) != null) {
        //                     if (naiyo.length - 1 >= columnData.getGroupRowCount()) {
        //                         tablerow.setValueAt(naiyo[columnData.getGroupRowCount()], j);
        //                     }
        //                 }
        //             }
        //         } else if (i == 1) { // ２行目
        //             if (j == 3) { // (NULL -> 全角)
        //                 // 県域支店名称を表示します。
        //                 if (sysResultMap.get(SystemAlarmSetupListBO.SETLIST_EIGYO_NM) != null) {
        //                     tablerow.setValueAt(sysResultMap.get(SystemAlarmSetupListBO.SETLIST_EIGYO_NM), j);
        //                 } else {
        //                     tablerow.setValueAt(BLANK_DISP, j);
        //                 }
        //             } else if (j == 4) { // CMM
        //                 // 監視装置の設備（共有）を表示します。
        //                 if (sysResultMap.get(SystemAlarmSetupListBO.SETLIST_SOT_NM1) != null) {
        //                     tablerow.setValueAt(sysResultMap.get(SystemAlarmSetupListBO.SETLIST_SOT_NM1), j);
        //                 }
        //             } else if (j == 5) { // CMM
        //                 // 装置群名称(設備種別群)を表示します。
        //                 if (sysResultMap.get(SystemAlarmSetupListBO.SETLIST_SOTISBT_NM) != null) {
        //                     tablerow.setValueAt(sysResultMap.get(SystemAlarmSetupListBO.SETLIST_SOTISBT_NM), j);
        //                 }
        //             } else if (j == 6) { // CM
        //                 if (almKidoFlg == AlmKidoFlgConstants.FLG_KEHO
        //                         || almKidoFlg == AlmKidoFlgConstants.FLG_KEISOKU
        //                         || almKidoFlg == AlmKidoFlgConstants.FLG_MAKRO) {
        //                     // アラーム起動設定フラグ[警報、計測しきい値、マクロ警報] → 警報種別を表示します。
        //                     if (sysResultMap.get(SystemAlarmSetupListBO.SETLIST_KEIHOUSBT_NM) != null) {
        //                         tablerow.setValueAt
        //                             (sysResultMap.get(SystemAlarmSetupListBO.SETLIST_KEIHOUSBT_NM), j);
        //                     }
        //                 } else if (almKidoFlg == AlmKidoFlgConstants.FLG_TAIYO) {
        //                     // アラーム起動設定フラグ[対応進捗] → 対応進捗区分を表示します。
        //                     if (sysResultMap.get(SystemAlarmSetupListBO.SETLIST_ST_SINCYOKU_NM) != null) {
        //                         tablerow.setValueAt
        //                             (sysResultMap.get(SystemAlarmSetupListBO.SETLIST_ST_SINCYOKU_NM), j);
        //                     }
        //                 }
        //             } else if (j == 7) { // CM
        //                 // 進捗状況区分名称終了を表示します。
        //                 if (sysResultMap.get(SystemAlarmSetupListBO.SETLIST_EN_SINCYOKU_NM) != null) {
        //                     tablerow.setValueAt
        //                         (sysResultMap.get(SystemAlarmSetupListBO.SETLIST_EN_SINCYOKU_NM), j);
        //                 }
        //             } else if (j == 10) { // NA
        //                 if (sysResultMap.get(SystemAlarmSetupListBO.SETLIST_YUKO_FROM_MDT) != null
        //                         && sysResultMap.get(SystemAlarmSetupListBO.SETLIST_YUKO_END_MDT) != null) {
        //                     // 有効期間開始日時表示します。
        //                     tablerow.setValueAt("        ～ ", j);
        //                 }
        //             } else if (j == 11) { // NN
        //                 if (sysResultMap.get(SystemAlarmSetupListBO.SETLIST_TUCHI_NM) != null) {
        //                     if (naiyo.length - 1 >= columnData.getGroupRowCount()) {
        //                             tablerow.setValueAt(naiyo[columnData.getGroupRowCount()], j);
        //                     }
        //                 }
        //             }
        //         } else if (i == 2) { // ３行目
        //             if (j == 3) { // (NULL -> 全角)
        //                 // サービスセンタ名称 を表示します。
        //                 if (sysResultMap.get(SystemAlarmSetupListBO.SETLIST_SC_NM) != null) {
        //                     tablerow.setValueAt(sysResultMap.get(SystemAlarmSetupListBO.SETLIST_SC_NM), j);
        //                 } else {
        //                     tablerow.setValueAt(BLANK_DISP, j);
        //                 }
        //             } else if (j == 4) { // CM
        //                 // 監視装置の設備（個別）を表示します。
        //                 tablerow.setValueAt(sysResultMap.get(SystemAlarmSetupListBO.SETLIST_SOT_NM2), j);
        //             } else if (j == 5) { // ???
        //                 // 資産管理名称を表示します。
        //                 if (sysResultMap.get(SystemAlarmSetupListBO.SETLIST_SISNKAI_NM) != null) {
        //                     tablerow.setValueAt(sysResultMap.get(SystemAlarmSetupListBO.SETLIST_SISNKAI_NM), j);
        //                 }
        //             } else if (j == 6) { // CM
        //                 if (almKidoFlg == AlmKidoFlgConstants.FLG_KEHO
        //                         || almKidoFlg == AlmKidoFlgConstants.FLG_MAKRO) {
        //                     // アラーム起動設定フラグ[警報、マクロ警報] → 警報内容を表示します。
        //                     if (sysResultMap.get(SystemAlarmSetupListBO.SETLIST_KEIHOU_NM) != null) {
        //                         tablerow.setValueAt
        //                             (sysResultMap.get(SystemAlarmSetupListBO.SETLIST_KEIHOU_NM), j);
        //                     }
        //                 } else if (almKidoFlg == AlmKidoFlgConstants.FLG_KEISOKU) {
        //                     // アラーム起動設定フラグ[計測しきい値] → 計測内容を表示します。
        //                     if (sysResultMap.get(SystemAlarmSetupListBO.SETLIST_A_KEISOKU_NM) != null) {
        //                         tablerow.setValueAt
        //                             (sysResultMap.get(SystemAlarmSetupListBO.SETLIST_A_KEISOKU_NM), j);
        //                     }
        //                 } else if (almKidoFlg == AlmKidoFlgConstants.FLG_TAIYO) {
        //                     // アラーム起動設定フラグ[対応進捗] → 開始／完了を表示します。
        //                     String stFlg = (String)sysResultMap.get(SystemAlarmSetupListBO.SETLIST_ST_ED_S_FLG);
        //                     if (sysResultMap.get(SystemAlarmSetupListBO.SETLIST_ST_ED_S_FLG) != null) {
        //                         if ((new Integer(stFlg).intValue()) == AlmStEdFlgConstants.FLG_KAISHI) {
        //                             tablerow.setValueAt(KAISHI, j);
        //                         } else if ((new Integer(stFlg).intValue()) == AlmStEdFlgConstants.FLG_KANRYO) {
        //                             tablerow.setValueAt(KANRYO, j);
        //                         }
        //                     } else {
        //                         // NULL -> -
        //                         tablerow.setValueAt(SComFomatter.n2FullDisp(
        //                                 sysResultMap.get(SystemAlarmSetupListBO.SETLIST_ST_ED_S_FLG)), j);
        //                     }
        //                 }
        //             } else if (j == 7) { // (NULL->‐)
        //                 // 開始・完了フラグ（解除）を表示します。
        //                 String stFlg = (String)sysResultMap.get(SystemAlarmSetupListBO.SETLIST_ST_ED_E_FLG);
        //                 if (sysResultMap.get(SystemAlarmSetupListBO.SETLIST_ST_ED_E_FLG) != null) {
        //                     if ((new Integer(stFlg).intValue()) == AlmStEdFlgConstants.FLG_KAISHI) {
        //                         tablerow.setValueAt(KAISHI, j);
        //                     } else if ((new Integer(stFlg).intValue()) == AlmStEdFlgConstants.FLG_KANRYO) {
        //                         tablerow.setValueAt(KANRYO, j);
        //                     }
        //                 } else {
        //                     // NULL -> -
        //                     tablerow.setValueAt(SComFomatter.n2FullDisp(
        //                             sysResultMap.get(SystemAlarmSetupListBO.SETLIST_ST_ED_E_FLG)), j);
        //                 }
        //             } else if (j == 10) { // (NULL->‐)
        //                 // 有効期間終了日時 表示します。
        //                 if (sysResultMap.get(SystemAlarmSetupListBO.SETLIST_YUKO_END_MDT) != null) {
        //                     String time = (String)sysResultMap.get(SystemAlarmSetupListBO.SETLIST_YUKO_END_MDT);
        //                     String year = time.substring(0, 4) + "/";
        //                     String month = time.substring(5, 7) + "/";
        //                     tablerow.setValueAt(year + month +  time.substring(8, 16), j);
        //                 } else {
        //                     // NULL -> -
        //                     tablerow.setValueAt(SComFomatter.n2HalfDisp(
        //                             sysResultMap.get(SystemAlarmSetupListBO.SETLIST_YUKO_END_MDT)), j);
        //                 }
        //             } else if (j == 11) { // NN
        //                 if (sysResultMap.get(SystemAlarmSetupListBO.SETLIST_TUCHI_NM) != null) {
        //                     if (naiyo.length - 1 >= columnData.getGroupRowCount()) {
        //                         tablerow.setValueAt(naiyo[columnData.getGroupRowCount()], j);
        //                     }
        //                 }

        //             }
        //         } else if (i == 3) { // ４行目
        //             if (j == 3) { // (NULL -> 全角)
        //                 // ビル名を表示します。
        //                 if (sysResultMap.get(SystemAlarmSetupListBO.SETLIST_BILL_NM) != null) {
        //                     tablerow.setValueAt(sysResultMap.get(SystemAlarmSetupListBO.SETLIST_BILL_NM), j);
        //                 } else {
        //                     tablerow.setValueAt(BLANK_DISP, j);
        //                 }
        //             } else if (j == 4) { // ???
        //                 // 号器を表示します。
        //                 if (sysResultMap.get(SystemAlarmSetupListBO.SETLIST_GOKI) != null) {
        //                     tablerow.setValueAt(sysResultMap.get(SystemAlarmSetupListBO.SETLIST_GOKI), j);
        //                 }
        //             } else if (j == 6) { // CM
        //                 if (almKidoFlg == AlmKidoFlgConstants.FLG_KEISOKU) {
        //                     // アラーム起動設定フラグ[計測しきい値] → 警報識別詳細を表示します。
        //                     if (sysResultMap.get(SystemAlarmSetupListBO.SETLIST_KEIHO_SHIKIBETSU_SHOSAI_NM) != null) {
        //                         tablerow.setValueAt(sysResultMap.get(
        //                                 SystemAlarmSetupListBO.SETLIST_KEIHO_SHIKIBETSU_SHOSAI_NM), j);
        //                     }
        //                 } else {
        //                     // NULL -> -
        //                     tablerow.setValueAt(SComFomatter.n2FullDisp(null), j);
        //                 }
        //             } else if (j == 11) { // NN
        //                 if (sysResultMap.get(SystemAlarmSetupListBO.SETLIST_TUCHI_NM) != null) {
        //                     if (naiyo.length - 1 >= columnData.getGroupRowCount()) {
        //                         tablerow.setValueAt(naiyo[columnData.getGroupRowCount()], j);
        //                     }
        //                 }

        //             }
        //         }
        //         // セルスタイルを作成し以下を設定します。
        //         cellStyle = new BaseCellStyle();
        //         // カラムのボーダー設定変数です。
        //         cellBorderSide = 0;
        //         cellBorderSide = cellBorderSide
        //             | JCTableEnum.BORDERSIDE_LEFT
        //             | JCTableEnum.BORDERSIDE_RIGHT;
        //         // 上ボーダー有りを設定します。
        //         if (columnData.getGroupRowCount() == 0) {
        //             cellBorderSide = cellBorderSide
        //                 | JCTableEnum.BORDERSIDE_TOP;
        //         } else if (columnData.getGroupRowCount() == 3) {
        //             cellBorderSide = cellBorderSide
        //                 | JCTableEnum.BORDERSIDE_BOTTOM;
        //         }
        //         if (j == 0) {
        //             cellBorderSide = cellBorderSide
        //                 | JCTableEnum.BORDERSIDE_TOP
        //                 | JCTableEnum.BORDERSIDE_BOTTOM;
        //         }

        //         // ボーダーサイドを設定します。
        //         cellStyle.setCellBorderSides(cellBorderSide);

        //         // セルの編集可不可を設定します。
        //         if (j == 0 && columnData.getGroupRowCount() == 0) {
        //             // チェックボックスの場合はセルの編集を可能にします。
        //             cellStyle.setEditable(true);
        //         } else {
        //             // チェックボックス以外の場合はセルの編集を不可にします。
        //             cellStyle.setEditable(false);
        //         }

        //         // 水平位置の指定します。
        //         if (j == 0 || j == 1 || j == 2 || j == 11) {
        //             // 選択、関連済み、作成完了の場合、水平位置を中央揃えを設定します。
        //             cellStyle.setHorizontalAlignment(BaseLabel.CENTER);
        //         }
        //         if (j == 4) {
        //             if (i == 3) {
        //                 // 号器の場合水平位置を右揃えに設定します。
        //                 cellStyle.setHorizontalAlignment(BaseLabel.RIGHT);
        //             } else {
        //                 cellStyle.setHorizontalAlignment(BaseLabel.LEFT);
        //             }
        //         }
        //         if (j == 2 || j == 11) {
        //             // その他は左揃えに設定します。
        //             cellStyle.setHorizontalAlignment(BaseLabel.LEFT);
        //         }
        //         if (i == 1) {
        //             // 垂直位置を中央に設定します。
        //             cellStyle.setVerticalAlignment(BaseLabel.CENTER);
        //         }
        //         // 垂直位置を中央に設定します。
        //         cellStyle.setVerticalAlignment(BaseLabel.CENTER);

        //         // スタイルをセットします。
        //         tablerow.setCellStyleAt(cellStyle, j);

        //     }
        //     columnData.addTableRow(tablerow);
        // }
        // IV-V1-2-1 削除終了
        // 返却します。
        // IV-V1-2-1 変更開始
//        return columnData;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] チェックボックス選択個数を更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param state チェックボックス選択区分
     */
    private void changeCheckCount(int state) {
        // IV-V1-2-1 削除開始
//        // チェックボックス選択区分の判定をします。
//        if (state == ItemEvent.SELECTED) {
//            // 選択の場合です。
//            checkCount++;
//        } else {
//            // 非選択の場合です。
//            checkCount--;
//        }
//        // ボタン制御を行います。
//        buttonController();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] ボタンの有効・無効の制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void buttonController() {
        // IV-V1-2-1 削除開始
//        if (checkCount > 1) {
//            getNewSetupButton().setEnabled(true);
//            getSetChaButton().setEnabled(false);
//            getSetDelButton().setEnabled(true);
//        } else if (checkCount == 1) {
//            getNewSetupButton().setEnabled(true);
//            getSetChaButton().setEnabled(true);
//            getSetDelButton().setEnabled(true);
//        } else {
//            getNewSetupButton().setEnabled(true);
//            getSetChaButton().setEnabled(false);
//            getSetDelButton().setEnabled(false);
//        }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 東OPCと西OPCから取得した詳細データをマージします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param listA 詳細データＡ
     * @param listB 詳細データＢ
     * @return 詳細データＡ＋Ｂ
     */
    private ArrayList mergeDetailData(ArrayList listA, ArrayList listB) {
        // IV-V1-2-1 削除開始
        // // ワークリストです。
        // ArrayList wkList = new ArrayList();

        // // 詳細データＡを設定します。
        // if (listA != null) {
        //     wkList.addAll(listA);
        // }
        // // 詳細データＢを設定します。
        // if (listB != null) {
        //     wkList.addAll(listB);
        // }
        // IV-V1-2-1 削除終了

        // マージした詳細情報を返却します。
        // IV-V1-2-1 変更開始
//        return wkList;
        return null;
        // IV-V1-2-1 変更終了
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
     * <p>[概 要] 全国検索用のリクエストオブジェクトの取得を行う。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqBo リクエストオブジェクト
     * @return 全国検索用リクエストオブジェクト
     */
    private SystemAlarmSetupListBO[] getReqAllArea(SystemAlarmSetupListBO reqBo) {
        // IV-V1-2-1 削除開始
        // SystemAlarmSetupListBO[] returnReq;
        // // 東西ＯＰＣ識別ＣＤをセットします。
        // if ((ClientCommonInfo.getInstance()).isAllAreasClient()) {
        //     // 全国の場合、東西の２セットのリクエストオブジェクトを用意する。
        //     returnReq = new SystemAlarmSetupListBO[2];
        //     returnReq[0] = new SystemAlarmSetupListBO();
        //     returnReq[1] = new SystemAlarmSetupListBO();
        //     returnReq[0].setOpcSbtCd(opcKbn);
        //     returnReq[1].setOpcSbtCd(getNotLoginOpsSbtCd(opcKbn));
        // } else {
        //     // 全国端末以外の場合、片側分のリクエストオブジェクトを用意する
        //     returnReq = new SystemAlarmSetupListBO[1];
        //     returnReq[0] = new SystemAlarmSetupListBO();
        //     returnReq[0].setOpcSbtCd(opcKbn);
        // }
        // for (int i = 0; i < returnReq.length; i++) {
        //     returnReq[i].setMessageId(reqBo.getMessageId());
        //     returnReq[i].setDesisionType(reqBo.getDesisionType());
        //     returnReq[i].setSenderFunctionId(reqBo.getSenderFunctionId());
        //     returnReq[i].setSenderFunctionName(reqBo.getSenderFunctionName());
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始        
//        return returnReq;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] リクエストオブジェクトの対象となるインデックス情報削除。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param index インデックス 0 or 1
     */
    private void removeReqAllArea(int index) {
        // IV-V1-2-1 削除開始
//        SystemAlarmSetupListBO[] returnReq = new SystemAlarmSetupListBO[1];
//        if (index == 0) {
//            // 削除対象が０の場合は、リクエストオブジェクトに１を設定する。
//            returnReq[0] = req[1];
//        } else if (index == 1) {
//            // 削除対象が１の場合は、リクエストオブジェクトに０を設定する。
//            returnReq[0] = req[0];
//        }
//
//        req = returnReq;
        // IV-V1-2-1 削除終了
    }

    // CWK2-0072 SP 追加開始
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
//        // 選択数の上限値を取得
//        String limit = AdhocConfigMap.get(AdhocConfigMapKeys.SELECT_UPPER_LIMIT_VALUE);
//        if (limit == null) {
//            limit = String.valueOf(DEFAULT_SELECT_UPPER_LIMIT);
//        }
//        SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
//
//        BaseDialog errorDialog = BaseDialog.createDialog(this,
//                this.getTitle(),
//                sdf.format(new Date()),
//                DialogConstants.BUTTON_KIND_OK,
//                DialogConstants.MESSAGE_KIND_WARNING,
//                SELECT_UPPER_LIMIT_ERROR,
//                new String[]{limit});
//
//        errorDialog.showDialog();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 選択状態リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 選択状態
     */
    private boolean[] getSelectedIndex() {
        boolean[] selList = new boolean[checkBoxList.size()];
        // IV-V1-2-1 削除開始
//        for (int i = 0; i < checkBoxList.size(); i++) {
//            BaseCheckBox checkBox = (BaseCheckBox) checkBoxList.get(i);
//            selList[i] = checkBox.isSelected();
//        }
        // IV-V1-2-1 削除終了
        return selList;
    }
    // CWK2-0072 SP 追加終了

    // CWK2-0020 MA 追加開始
    /**
     * <p>[概 要] エラーダイアログを出します。</p>
     * <p>[詳 細] Exceptionを受け取りエラーログを出します。</p>
     * <p>[備 考] CWK2-0020 MA 対応により追加。</p>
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
     * <p>[備 考] CWK2-0020 MA 対応により追加。</p>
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
    // CWK2-0020 MA 追加終了
}

/*
 * $Log: SystemAlarmSetupListCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

package jp.co.ntt_f.ops.client.monitoring.monitoring.manyalarmmasklist.manyalarmmasklist;

import java.util.ArrayList;
import java.util.List;
import javax.swing.JLabel;
// IV-V1-2-1 追加開始
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JViewport;
import javax.swing.SwingConstants;
import javax.swing.border.BevelBorder;
import javax.swing.border.LineBorder;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Point;
// IV-V1-2-1 追加終了
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

// IV-V1-2-1 削除開始
// import com.klg.jclass.table.JCCellBorder;
// import com.klg.jclass.table.JCCellRange;
// import com.klg.jclass.table.JCTableEnum;
// import com.klg.jclass.table.JCCellPosition;
// IV-V1-2-1 削除終了

import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
// CWK2-0259 PT 追加行
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
// IV-V1-2-1 削除行
// import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
// IV-V1-2-1 変更行
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenuItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePopupMenu;
// IV-V1-2-1 削除開始
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableCellInfo;
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRowGroup;
// import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroup;
// IV-V1-2-1 削除終了
// IV-V1-2-1 追加開始
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableDataModel;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.MyBevelBorder;
// IV-V1-2-1 追加終了
import jp.co.ntt_f.ops.client.base.util.FontFactory;
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
// IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
// CWK2-0259 PT 追加行
import jp.co.ntt_f.ops.client.common.util.misc.MenuIndicatorUtil;
import jp.co.ntt_f.ops.client.monitoring.base.AbstractMonitoringFrame;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.ManyAlrmMskUnLockEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.MonitoringEvent;
// CWK2-0259 PT 追加行
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.InitialLoadUtil;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmCacheException;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmCacheManager;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.MonitoringScreenManager;
// CWK2-0054 S後 追加行
import jp.co.ntt_f.ops.common.constants.KeihoDtSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.PaddingCharConstants;
import jp.co.ntt_f.ops.message.cs.monitoring.manyalarmmasklist.manyalarmmasklist.ManyAlarmMaskListSelectReqMsgBO;
import jp.co.ntt_f.ops.message.cs.monitoring.manyalarmmasklist.manyalarmmasklist.ManyAlarmMaskListSelectRsltMsgBO;
import jp.co.ntt_f.ops.message.cs.monitoring.manyalarmmasklist.manyalarmmasklist.ManyAlarmMaskListCancelReqMsgBO;
import jp.co.ntt_f.ops.message.cs.monitoring.manyalarmmasklist.manyalarmmasklist.ManyAlarmMaskListBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

//IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.util.GraphicsUtil;

/**
 * <p>[概 要] 多発警報マスク一覧表示画面クラスです。</p>
 * <p>[詳 細] 多発警報マスク一覧表示と多発警報解除を行います。</p>
 * <p>[備 考] 非常駐、同期通信についてはスレッドを呼び出して処理を行います。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/3/13  CWK2-0259 PT 対応
 *            2006/8/23  CWK2-0083 FC2 対応。
 *            2006/12/26 v2_2-15 変更。
 *            2007/02/15 CWK2-0054 S後 対応。
 *            2007/05/18 CW22-0180 バグ修正。
 *            2012/03/29 II-V1-4 変更。</p>
 *            2026/02/09 IV-V1-2-1 変更。
 *            2026/02/09 IV-V1-2-3 変更。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 * @author 2006/3/13 橋本 浩一 CWK2-0259 PT バグ修正
 * @author 2006/08/23 鈴木 加奈 CWK2-0083 FC2 メッセージ変更
 * @author 2006/12/26 鄭林琳 v2_2-15 変更
 * @author 2007/02/15 梶村 健太 CWK2-0054 S後 バグ修正
 * @author 2007/05/18 山田 直樹 CW22-0180 バグ修正
 * @author 2012/03/29 尹 喜眞 II-V1-4 変更
 * @author 2026/02/09 閔 太盈 IV-V1-2-1 変更
 * @author 2026/02/09 閔 太盈 IV-V1-2-3 変更
 */
public class ManyAlarmMaskListCL extends AbstractMonitoringFrame {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ManyAlarmMaskListCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 機能IDに多発警報マスク一覧の画面IDを設定します。
     */
    public static final String FUNCTION_ID = "A060100";

    /**
     * 機能名に多発警報マスク一覧の画面名を設定します。
     */
    private static final String FUNCTION_NAME = "多発警報マスク一覧";

    /**
     * 多発警報解除の実行機能名です。
     */
    private static final String EXECUTOR_ALARMMASK_CANCEL = "多発警報解除";

    /**
     * 多発警報マスク解除実行時メッセージです。
     */
    private static final String[] EXECUTOR_MESSAGE = {"選択された警報に対して多発警報マスク解除"};

    /**
     * 多発警報マスク解除開始時に出力する画面メッセージＩＤです。
     */
    private static final String CANCEL_START_DIALOG = "CZ00016";

    /**
     * 接続時タイムアウトの場合に出力する異常ログ（画面）のメッセージＩＤです。
     */
    private static final String SYSTEM_ERROR_DIALOG = "CZ00102";

    /**
     * ログ用のエラーメッセージＩＤ（マスク解除は既にされている状態）です。
     */
    // CWK2-0083 FC2 修正行
    //private static final String MASK_NO_DATA_FOUND_LOG = "CA01006";
    private static final String MASK_NO_DATA_FOUND_LOG = "LA01006";

    /**
     * システムエラーの場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String SYSTEM_ERROR_LOG = "LZ00104";

    // CWK2-0083 FC2 追加開始
    /**
     * 画面用のエラーメッセージＩＤ（初期ロード中）です。
     */
    private static final String MASK_INITIALLOAD = "CA01016";
    // CWK2-0083 FC2 追加終了

    // CWK2-0259 PT 追加開始
    /**
     * ログ用のエラーメッセージＩＤ（初期ロード中）です。
     */
    // CWK2-0083 FC2 修正行
    //private static final String MASK_INITIALLOAD_LOG = "CA01012";
    private static final String MASK_INITIALLOAD_LOG = "LA01012";
    // CWK2-0259 PT 追加終了

    /**
     * 発生の場合のコード属性１です。
     */
    private static final String HEHUCD_HA_CODE = "発生";

    /**
     * 復旧の場合のコード属性１です。
     */
    private static final String HEHUCD_FU_CODE = "復旧";

    /**
     * メインパネルです。
     */
    private BasePanel mainPanel = null;

    /**
     * 端末構成一覧テーブルです。
     */
    private BaseTable termComposeTable = null;

    // IV-V1-2-1 追加行
    /**
     * 端末構成一覧データです。
     */
    private BaseTable termComposeData = null;

    /**
     * 閉じるボタンです。
     */
    private BaseButton closeButton = null;

    /**
     * メッセージ表示ダイアログです。
     */
    private BaseDialog dialog = null;

    /**
     * テーブルカラムヘッダグループの列数です。
     */
    private static final int TABLE_COLUMN_SIZE = 8;

    /**
     * 詳細行グループの行数です。
     */
    private static final int DETAIL_ROW_SIZE = 3;

    /**
     * 行列の境界値です。
     */
    private static final int ROW_COLUMN_ERROR = -999;

    /**
     * 監視装置名称（共有）の代用文字列長（byte）です。
     */
    private static final int LEN_SOTI_NUM = 36;

    /**
     * 設定者の代用文字列長（byte）です。
     */
    private static final int LEN_SETTEI_NUM = 60;

    // IV-V1-2-1 追加行
    /**
     * テーブル行のサイズです。
     */
    private static final int TABLE_ROW_HEIGHT = 21;

    /**
     * マスク解除は既にされている状態フラグです。
     */
    private boolean bMaskDeleteFlag = false;

    /**
     * テーブルカラムヘッダのデータです。
     */
    // IV-V1-2-1 変更開始
    // private static final String[][] TABLE_COLUMN_HEDAER =
    //     {{"エリア" + ClientUtil.LINE_SEPARATOR + "県域" + ClientUtil.LINE_SEPARATOR + "サービスセンタ"
    //         , "ビル" + ClientUtil.LINE_SEPARATOR + "資産管理会社" + ClientUtil.LINE_SEPARATOR + "フロア"
    //         , "設備・号器" + ClientUtil.LINE_SEPARATOR + "資産管理会社"
    //         , "警報種別" + ClientUtil.LINE_SEPARATOR + "警報内容" + ClientUtil.LINE_SEPARATOR + "対応分類"
    //         , ClientUtil.LINE_SEPARATOR + "設定日時" + ClientUtil.LINE_SEPARATOR
    //         , "最新情報"
    //         , "   "
    //         , "会社" + ClientUtil.LINE_SEPARATOR + "部署" + ClientUtil.LINE_SEPARATOR + "オペレータ"}
    //     , {"   "
    //         , "   "
    //         , "   "
    //         , "   "
    //         , "   "
    //         , "状況"
    //         , "日時"
    //         , "   "}
    //     , {"   "
    //         , "   "
    //         , "   "
    //         , "   "
    //         , "   "
    //         , "   "
    //         , "   "
    //         , "   "
    //        }
    //     };
    private static final String[][] TABLE_COLUMN_HEDAER = {
        {"エリア", "ビル", "設備・号器", "警報種別", "", "", "最新情報", "会社"},
        {"県域", "資産管理会社", "資産管理会社", "警報内容", "設定日時", "状況","日時", "部署"},
        {"サービスセンタ", "フロア", "", "対応分類", "", "", "", "オペレータ"}
    };
    // IV-V1-2-1 変更終了

    /**
     * 多発警報マスク一覧表示画面受取パラメータです。
     */
    private IManyAlarmMaskListCP manyAlarmMaskListReqCP = null;

    /**
     * 多発警報マスク要求電文項目です。
     */
    private List manyAlarmMaskReqList = null;

    /**
     * 一覧結果電文取得情報結果です。
     */
    private ManyAlarmMaskListSelectRsltMsgBO bkMAlarmMaskSelRslt;

    /**
     * 一覧結果電文に対する、多発マスク解除抑止のための行番号です。
     */
    private int maMaskListFlagRow = -1;

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                     .getMessageHandlingHelper(ManyAlarmMaskListCL.class);

    /**
     * 表示用に作成した列（配列）です。
     */
    private ArrayList col;

    /**
     * 警報種別ＣＤ格納用配列です。
     */
    private ArrayList arrayKeihousbtCd;

    /**
     * 発生復旧画面表示フラグ格納用配列です。
     */
    private ArrayList arrayHaFuFlg;

    /**
     * 多発警報マスク消しこみ用格納用BOです。
     */
    private ManyAlarmMaskUnlockBO targetUnlock;

    /**
     * 画面終了フラグです。
     */
    private boolean frameEndFlg = true;

    /**
     * <p>[概 要] 画面を終了するかどうかを返します。</p>
     * <p>[詳 細] ダイアログのボタン押下結果を受けた際に使用します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 画面を終了するなら true、そうでなければ false
     */
    private boolean isFrameClosed() {

        return frameEndFlg;
    }

    // IV-V1-2-1 追加開始
    /**
     *  スクロールペインです。
     */
    private JScrollPane sPane;
    
    /**
     *  ヘッダースクロールペインです。
     */
    private JScrollPane sPaneHeader;
    //IV-V1-2-1 追加終了

    /**
     * <p>[概 要] 画面終了フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 多発警報マスク設定時に他クラスから使用するため、アクセス修飾子を付与していません。</p>
     * @param newFrameEndFlg 画面終了フラグ
     */
    private void setFrameEndFlg(boolean newFrameEndFlg) {
        frameEndFlg = newFrameEndFlg;
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 初期化を行います。</p>
     * <p>[備 考] 特にありません。</p>
     *
     */
    public ManyAlarmMaskListCL() {
        // 継承元コンストラクタ呼び出し
        super(true);
        
        // 初期化
        initialize();
    }

    /**
     * <p>[概 要] 初期処理です。</p>
     * <p>[詳 細] 画面を作成します。</p>
     * <p>[備 考] デフォルト画面を作成します。</p>
     */
    private void initialize() {
        // 機能IDを設定
        this.setFunctionId(FUNCTION_ID);
        // タイトルを設定
        this.setTitle(FUNCTION_NAME);
        // 位置とサイズを設定(VisualEditorでは動的な処理を認識しない為、下記を規約とする)
        // 実行時及び商用環境にはコメントアウト(VisualEditor編集用)
        // this.setBounds(0, 0, 1024, 385);
        // 実行時及び商用環境ではコメント解除(実行時及び商用環境用)
        
        // IV-V1-2-1 変更行
        // this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 1024, 385));
        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 1024 + GraphicsUtil.WINDOW_MARGIN_LEFT + GraphicsUtil.WINDOW_MARGIN_RIGHT, 385 + GraphicsUtil.WINDOW_MARGIN_TOP + GraphicsUtil.WINDOW_MARGIN_BOTTOM));
        
        // コンテントペインを設定
        this.setContentPane(getMainPanel());
        // フォーカスオーダの設定
        this.setFocusOrder();
    }

    /**
     * <p>[概 要] メインパネルを返します。</p>
     * <p>[詳 細] BasePanelを作成します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BasePanel メインパネル
     */
    private BasePanel getMainPanel() {
        if (mainPanel == null) {
            mainPanel = new BasePanel();
            mainPanel.setLayout(null);
            mainPanel.add(getCloseButton(), null);
            mainPanel.add(getTermComposeTableDefault(), null);
    
            // IV-V1-2-1 追加開始
            // ヘッダーテーブル用のスクロールペインを生成
            sPaneHeader = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_NEVER, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
            sPaneHeader.setLocation(8, 8);
            sPaneHeader.setSize(980, 64);
            sPaneHeader.setVisible(true);
            sPaneHeader.setViewportView(getTermComposeTableDefault());
            sPaneHeader.setBorder(new LineBorder(Color.BLACK, 0));
            // スクロールペインのスクロールバー表示領域の背景色を設定
            sPaneHeader.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            mainPanel.add(sPaneHeader,null);
            // IV-V1-2-1 追加終了
        }
        return mainPanel;
    }

    /**
     * <p>[概 要] フォーカスオーダを設定します。</p>
     * <p>[詳 細] フォーカストラヴァーサルポリシーにてタブ移動を制御します。</p>
     * <p>[備 考] タブ移動順を決定します。</p>
     */
    private void setFocusOrder() {
        // フォーカストラヴァーサルポリシー生成
        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
        order.addOrderComponent(closeButton);  // 閉じるボタン
        super.setFocusTraversalPolicy(order);
    }

    /**
     * <p>[概 要] 閉じるボタンを返します。</p>
     * <p>[詳 細] 閉じた時の画面の位置を記憶させるように基盤側の実装にあわせてあります。</p>
     * <p>[備 考] 閉じた時の画面の位置を記憶させています。</p>
     * @return 閉じるボタン
     */
    private BaseButton getCloseButton() {
        if (closeButton == null) {
            closeButton = new BaseButton();
            // IV-V1-2-1 変更行
            // closeButton.setLocation(900, 325);
            closeButton.setLocation(875, 328);
            closeButton.setSize(110, 25);
            closeButton.setText("閉じる");
            closeButton.addActionListener(new CloseButtonActionAdapter(this));
        }
        return closeButton;
    }

    /**
     * <p>[概 要] 閉じるボタン押下結果を受けます。</p>
     * <p>[詳 細] 多発警報マスク一覧画面のリソースを開放します。</p>
     * <p>[備 考] disposeメソッドでリソースを開放します。</p>
     */
    public void closeActionPerformed() {
        // 多発警報マスク一覧画面のリソースを開放
        this.dispose();
    }

    /**
     * <p>[概 要] 親画面から遷移パラメータ受け取ります。</p>
     * <p>[詳 細] メニュークリエーターと連動します。</p>
     * <p>[備 考] 遷移パラメータ情報はこのメソッドでのみ受け取ります。</p>
     * @param newBeInfoCP 遷移パラメータ情報
     */
    public void receiveParentParameter(IManyAlarmMaskListCP newBeInfoCP) {
        // 多発警報マスク一覧要求電文項目
        manyAlarmMaskReqList = new ArrayList();
        try {
            this.manyAlarmMaskListReqCP = newBeInfoCP;
            if (manyAlarmMaskListReqCP == null) {
                setErrorMsgDlg(new Exception());
                return;
            }
            // 東西ＯＰＣ識別ＣＤを配列に設定
            manyAlarmMaskReqList.add(new Integer(manyAlarmMaskListReqCP.getA060100eandwOpcDistingCd()));
            // 全国監視端末フラグを配列に設定
            // CWK2-0259 PT 修正行
            // manyAlarmMaskReqList.add(new Boolean(ClientCommonInfo.getInstance().isCommunicationAllAreasClient()));
            manyAlarmMaskReqList.add(Boolean.valueOf(ClientCommonInfo.getInstance().isAllAreasClient()));
            if (MHH.isDebug()) {
                MHH.debug("initialize 初期処理 コンストラクタで受け取った変数の確認：" + manyAlarmMaskListReqCP.toString());
            }
        } catch (Exception e) {
            setErrorMsgDlg(e);
        }
    }

    /**
     * <p>[概 要] インフォメーションログとダイアログを出します。</p>
     * <p>[詳 細] 初期ロード中の場合にインフォメーションログとダイアログを出します。</p>
     * <p>[備 考] ダイアログのタイトル部に時間を出します。</p>
     * <p>[履 歴] CWK2-0259 PT対応により追加。</p>
     */
    private void setInformationMsgDlg() {
        // ダイアログを生成
        dialog = BaseDialog.createDialog(this,
                FUNCTION_NAME,
                null,
                DialogConstants.BUTTON_KIND_OK,
                DialogConstants.MESSAGE_KIND_INFORMATION,
                // CWK2-0083 FC2 修正行
                //MASK_INITIALLOAD_LOG
                MASK_INITIALLOAD
                );
        // ダイアログを表示
        dialog.showDialog();
        // ログ出力
        InformationLogHelper logHelper = new InformationLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
        logHelper.setMessageId(MASK_INITIALLOAD_LOG);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] エラーダイアログを出します。</p>
     * <p>[詳 細] Exceptionを受け取りエラーダイアログを出します。</p>
     * <p>[備 考] タイトルにエラーが起きた時間を出します。</p>
     * @param e Exception（エラー）
     */
    private void setErrorMsgDlg(Exception e) {
        if (MHH.isDebug()) {
            MHH.error(e);
        }
        // ファイル出力失敗
        // ダイアログを生成
        dialog = BaseDialog.createDialog(this,
                FUNCTION_NAME,
                null,
                DialogConstants.BUTTON_KIND_OK,
                DialogConstants.MESSAGE_KIND_ERROR,
                SYSTEM_ERROR_DIALOG);
        // ダイアログを表示
        dialog.showDialog();
        // ログ出力
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
        logHelper.setMessageId(SYSTEM_ERROR_LOG);
        logHelper.setException(e);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 画面の初期要求処理を行います。</p>
     * <p>[詳 細] 多発警報マスク一覧表示取得処理を非同期で行うスレッドを呼び出します。</p>
     * <p>[備 考] 画面表示に必要なデータを取得するためにスレッドを呼び出します。</p>
     */
    public void displayManyAlarmMaskList() {
        // 多発警報マスク一覧表示取得処理を非同期で行うスレッド呼出
        ManyAlarmMaskListSelectEventThread thrdPSelect = new ManyAlarmMaskListSelectEventThread(this,
                ManyAlarmMaskListSelectReqMsgBO.MANYALARM_MASKLIST_MESSAGE_ID,
                manyAlarmMaskReqList);
        thrdPSelect.start();
    }

    /**
     * <p>[概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>[詳 細] YESボタン押下で多発警報解除処理を非同期で行うスレッドを呼び出します。</p>
     * <p>[備 考] 多発警報マスク一覧表示取得処理を非同期で行うスレッドを呼び出します。</p>
     * @param answer ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {
        if (answer == DialogConstants.YES_OPTION) {
            // マスク解除は既にされている状態フラグを元に戻す
            bMaskDeleteFlag = false;
            // 多発警報マスク解除処理を非同期で行うスレッド呼出
            ManyAlarmMaskListCancelEventThread thrdPCancel = new ManyAlarmMaskListCancelEventThread(this,
                    ManyAlarmMaskListCancelReqMsgBO.MANYALARM_MASKLIST_MESSAGE_ID,
                    manyAlarmMaskReqList);
            thrdPCancel.start();

            return;
        }

        if (isFrameClosed()) {
            // 画面表示フラグが終了設定の場合

            // 画面を閉じる
            closeActionPerformed();

            return;
        }

        if (bMaskDeleteFlag) {
            // 既にマスク解除の場合
            try {
                // 画面表示処理を実行
                executeDeleteInfoDispNoDataFound();
            } catch (Exception e) {
                // その他のエラー
                // ログ出力
                FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
                logHelper.setMessageId(SYSTEM_ERROR_LOG);
                logHelper.setException(e);
                logHelper.writeLog();
                // ダイアログを生成
                dialog = BaseDialog.createDialog(this,
                        this.getTitle(),
                        null,
                        DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_ERROR,
                        SYSTEM_ERROR_DIALOG);
            }
            // マスク解除は既にされている状態フラグを元に戻す
            bMaskDeleteFlag = false;
        }
    }

    /**
     * <p>[概 要] 結果電文取得情報の表示処理です。</p>
     * <p>[詳 細] 正常結果の出力が行われます。</p>
     * <p>[備 考] 多発警報マスク一覧スレッドから呼ばれます。</p>
     * @param rslt 結果電文
     * @exception Exception 例外
     */
    public void executeInfoDisp(ManyAlarmMaskListSelectRsltMsgBO rslt) throws Exception {
        try {
            if (MHH.isDebug()) {
                MHH.debug("executeInfoDisp 結果電文取得情報の確認:start");
            }
            List cellRowData = null;
            // メッセージデータオブジェクトから値を取り出す。
            if (rslt != null) {
                bkMAlarmMaskSelRslt = rslt;
                if (MHH.isDebug()) {
                    MHH.debug("executeInfoDisp 結果電文取得情報の確認：bkMAlarmMaskRslt NOT NULL.");
                }
                cellRowData = rslt.getListManyAlarmMaskBO();
                if (cellRowData.size() > 0) {
                    if (MHH.isDebug()) {
                        MHH.debug("executeInfoDisp 結果電文取得情報の確認:cellRowDataCnt > 0：Data Found. Table create start");
                    }
                    // 多発警報マスク一覧データ作成
                    setData(cellRowData);
                    // 多発警報マスク一覧テーブル作成
                    // IV-V1-2-1 変更開始
                    // termComposeTable = getTermComposeTable();
                    // termComposeTable.repaint();
                    termComposeData = getTermComposeTable();
                    termComposeData.repaint();

                    // 多発警報マスク一覧テーブルにマウスイベントリスナー登録
                    // termComposeTable.addMouseListener(new ManyAlarmMaskListPopupTableMouseAdapter());
                    termComposeData.addMouseListener(new ManyAlarmMaskListPopupTableMouseAdapter());
                    // IV-V1-2-1 変更終了
                    // 多発警報マスク一覧テーブルにマウスイベントリスナー登録
                    // IV-V1-2-1 削除行
                    // termComposeTable.addMouseListener(new ManyAlarmMaskListPopupTableMouseAdapter());
                // IV-V1-2-1 追加開始
                } else {
                    // データがない場合からのテーブルを生成し横のスクロールバーを活性化
                    BaseTableDataModel model = new BaseTableDataModel();
                    int[] columnWidth = {130, 260, 250, 210, 90, 30, 105, 365};
                    termComposeData = new BaseTable(model, columnWidth);
                }
                // IV-V1-2-1 追加終了
            }

            // 画面終了フラグにfalseを設定
            this.setFrameEndFlg(false);
            // IV-V1-2-1 追加開始
            // スクロールバーの表示設定を垂直は必要になったら表示、水平も必要になったら表示に設定して生成
            sPane = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS, JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
            sPane.setLocation(8, 71);
            sPane.setSize(996, 250);
            sPane.setViewport(new JViewport());
            sPane.setViewportView(termComposeData);
            sPane.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            sPane.setBorder(new LineBorder(Color.BLACK, 0));
            sPane.setVisible(true);

            mainPanel.add(sPane, null);

            // ヘッダーカラムをデータのスクロールに連動設定
            sPaneHeader.getHorizontalScrollBar().setModel(
                sPane.getHorizontalScrollBar().getModel()
            );
            // IV-V1-2-1 追加終了
        } catch (Exception e) {
            if (MHH.isDebug()) {
                MHH.debug(e);
            }
            throw e;
        }
    }

    /**
     * <p>[概 要] 多発警報マスク解除の後処理です。</p>
     * <p>[詳 細] 正常結果での処理が行われます。</p>
     * <p>[備 考] 多発警報マスク解除スレッドから呼ばれます。</p>
     * @param rslt 結果電文
     * @exception Exception 例外
     */
    public void executeDeleteInfoDisp(ICsMessage rslt) throws Exception {
        try {
            if (MHH.isDebug()) {
                MHH.debug("executeDeleteInfoDisp マスク解除処理:start");
            }
            // マスク解除対象行を削除
            delMaskListLine(maMaskListFlagRow);

            // 選択データを削除
            delMaskListData(maMaskListFlagRow);

            // 選択データを警報キャッシュからデータ削除
            try {
                monitorInfoAlarmMaskUnlock();
            } catch (AlarmCacheException acex) {
                // エラー時のメッセージ
                String [] strErrMessageValues = new String[7];
                // ビルID
                strErrMessageValues[0] = StringUtil.toEmptyString(targetUnlock.getBilId());
                // 発生警報ID
                strErrMessageValues[1] = String.valueOf(targetUnlock.getGenIdOld());
                // 監視装置ID
                strErrMessageValues[2] = targetUnlock.getSotiId();
                // 警報種別CD
                strErrMessageValues[3] = String.valueOf(targetUnlock.getKeihousbtCd());
                // 警報内容CD
                strErrMessageValues[4] = String.valueOf(targetUnlock.getKeihouCd());
                // 警報識別CD
                strErrMessageValues[5] = String.valueOf(targetUnlock.getKeihoSibtCd());
                // 警報識別詳細CD
                strErrMessageValues[6] = String.valueOf(targetUnlock.getKeihoSistCd());
                // ログ出力
                // CW22-0180 変更行
                //WarningLogHelper logHelper = new WarningLogHelper();
                InformationLogHelper logHelper = new InformationLogHelper();
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
                logHelper.setMessageId(MASK_NO_DATA_FOUND_LOG);
                logHelper.setMessageValues(strErrMessageValues);
                // CWK2-0083 FC 削除行
                //logHelper.setException(acex);
                logHelper.writeLog();
            }
            if (MHH.isDebug()) {
                MHH.debug("executeDeleteInfoDisp マスク解除処理:end");
            }
        } catch (Exception e) {
            if (MHH.isDebug()) {
                MHH.debug(e);
            }
            throw e;
        }
    }

    /**
     * <p>[概 要] 多発警報マスク解除の後処理です。</p>
     * <p>[詳 細] 正常結果での処理が行われます。</p>
     * <p>[備 考] 多発警報マスク解除スレッドから呼ばれます。</p>
     * @exception Exception 例外
     */
    public void executeDeleteInfoDispNoDataFound() throws Exception {
        try {
            if (MHH.isDebug()) {
                MHH.debug("executeDeleteInfoDispNoDataFound マスク解除処理:start");
            }
            // マスク解除対象行を削除
            delMaskListLine(maMaskListFlagRow);

            // 選択データを削除
            delMaskListData(maMaskListFlagRow);
            if (MHH.isDebug()) {
                MHH.debug("executeDeleteInfoDispNoDataFound マスク解除処理:end");
            }
        } catch (Exception e) {
            if (MHH.isDebug()) {
                MHH.debug(e);
            }
            throw e;
        }
    }

    /**
     * <p>[概 要] 多発警報マスク解除結果設定処理です。</p>
     * <p>[詳 細] 正常結果での処理が行われます。</p>
     * <p>[備 考] 多発警報マスク解除スレッドから呼ばれます。</p>
     * @param newbMaskDeleteFlag 多発警報マスク解除結果
     */
    public void executeDeleteInfoDispNoDataFoundSet(boolean newbMaskDeleteFlag) {
        bMaskDeleteFlag = newbMaskDeleteFlag;
    }

    /**
     * <p>[概 要] 初期ロード中判定処理を行います。</p>
     * <p>[詳 細] false:初期ロード中でない場合に多発警報マスク解除を行います。</p>
     * <p>[備 考] 初期ロード中の場合は呼び元でログを表示します。</p>
     * <p>[履 歴] CWK2-0259 PT対応により追加。</p>
     * @return true:初期ロード中である false:初期ロード中でない
     */
    private boolean isInitialLoad() {
        return InitialLoadUtil.getInstance().isInitialLoad(
                ClientCommonInfo.getInstance(),
                MenuIndicatorUtil.getInstance());
    }

    /**
     * <p>[概 要] 多発警報マスク解除要求処理を行います。</p>
     * <p>[詳 細] 「YES」を選択した場合に多発警報マスク解除を行います。</p>
     * <p>[備 考] 多発警報マスク解除確認ダイアログを表示します。</p>
     */
    private void maskManyAlarmMaskCancel() {
        // ダイアログを生成
        dialog = BaseDialog.createDialog(this,
                        EXECUTOR_ALARMMASK_CANCEL,
                        null,
                        DialogConstants.BUTTON_KIND_YESNO,
                        DialogConstants.MESSAGE_KIND_NOTHING,
                        CANCEL_START_DIALOG,
                        EXECUTOR_MESSAGE);

        // ダイアログを表示
        dialog.showDialog();
    }

    /**
     * <p>[概 要] 多発警報マスク解除の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @throws AlarmCacheException 警報キャッシュ書き込み時例外
     */
    private void monitorInfoAlarmMaskUnlock() throws AlarmCacheException {
        if (MHH.isDebug()) {
            MHH.debug("targetUnlock =" + targetUnlock.toString());
        }

        // 警報キャッシュ多発警報マスク解除更新処理
        AlarmCacheManager.getInstance().writeCache(new ManyAlarmMaskUnLockCacheWriter(),
                                                    targetUnlock);
        // 多発マスク解除イベントパラメータ生成
        ManyAlrmMskUnLockEventParameters params = new ManyAlrmMskUnLockEventParameters();
        // ビルID設定
        params.setBillId(targetUnlock.getBilId());
        // 発生警報ID設定
        params.setGenIdList(new long[] {targetUnlock.getGenIdOld()});
        // 監視装置ID設定
        params.setSotiId(targetUnlock.getSotiId());
        // 警報種別CD設定
        params.setKeihousbtCd(targetUnlock.getKeihousbtCd());
        // 警報内容CD設定
        params.setKeihouCd(targetUnlock.getKeihouCd());
        // 警報識別CD設定
        params.setKeihoSibtCd(targetUnlock.getKeihoSibtCd());
        // 警報識別詳細CD設定
        params.setKeihoSistCd(targetUnlock.getKeihoSistCd());

        // イベントオブジェクト生成
        MonitoringEvent event = new MonitoringEvent(this, MonitoringEvent.MASK_OFF, params);
        // イベント通知
        MonitoringScreenManager.getInstance().fireBillAlarmEvent(event);
    }

    /**
     * <p>[概 要] マスク解除データ削除を行います。</p>
     * <p>[詳 細] 多発警報マスク解除の抑制を行います。</p>
     * <p>[備 考] 削除した行はマスク解除ができなくなります。</p>
     * @param rowNum 対象の行の番号
     */
    private void delMaskListLine(int rowNum) {
        // 表示されているテーブルデータを取得
        // IV-V1-2-1 変更開始
        // List tableDataList = termComposeTable.getSnapShotGroupRowList();
        List tableDataList = termComposeData.getSnapShotGroupRowList();
        // final IBaseTableRowGroup removeTarget =
        // (IBaseTableRowGroup) tableDataList.remove(rowNum - 1);
        // termComposeTable.removeTableRowGroup(removeTarget);
        // termComposeTable.repaint();
        final IBaseTableRowGroup removeTarget = (IBaseTableRowGroup) tableDataList.remove(rowNum);
        termComposeData.removeTableRowGroup(removeTarget);
        termComposeData.repaint();
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] マスク解除データ削除を行います。</p>
     * <p>[詳 細] 多発警報マスク解除の抑制を行います。</p>
     * <p>[備 考] 削除した行はマスク解除ができなくなります。</p>
     * @param rowNum 対象の行の番号
     */
    private void delMaskListData(int rowNum) {
        // Listで取り出す
        List rowData = bkMAlarmMaskSelRslt.getListManyAlarmMaskBO();
        // マスク解除データの削除
        // IV-V1-2-1 変更行
        // rowData.remove((rowNum - 1));
        rowData.remove((rowNum));
        // 配列の再セットを行う。
        bkMAlarmMaskSelRslt.setListManyAlarmMaskBO(rowData);
    }

    /**
     * <p>[概 要] ＤＢから取得したデータ処理です。</p>
     * <p>[詳 細] ＤＢから取得したデータを処理します。</p>
     * <p>[備 考] 画面用データを作成します。</p>
     * @param data 結果電文
     */
    private void setData(List data) {

        int cntEnd = data.size();
        col = new ArrayList();
        arrayKeihousbtCd = new ArrayList();
        arrayHaFuFlg = new ArrayList();
        ManyAlarmMaskListBO bo;
        for (int i = 0; i < cntEnd; i++) {
            bo = (ManyAlarmMaskListBO)data.get(i);
            // 1行目
            ArrayList row = new ArrayList();
            row.add(bo.getSitenNm());       //ブロック支店名称
            StringBuffer sbBill = new StringBuffer(bo.getBlrank());
            sbBill.append(bo.getBillNm());
            row.add(sbBill.toString());     // ビルランク+ビル名称
            StringBuffer sbSoti = new StringBuffer(
                    StringUtil.rightPadding(bo.getSotNm1(), PaddingCharConstants.PADDING_CHAR, LEN_SOTI_NUM));
            sbSoti.append(StringUtil.leftPadding(bo.getGoki(), PaddingCharConstants.PADDING_CHAR , 4));
            row.add(sbSoti.toString());     // 監視装置名称（共有）+号器
            row.add(bo.getKeihousbtNm());   // 警報種別名称
            row.add(bo.getChattSetMdt());   // 設定日時
            row.add(bo.getHeHuFlgNm());

            // CWK2-0054S後 修正開始
            //row.add(bo.getKhafuDt());       // 警報発生・復旧日時
            row.add(getEditGenDate(bo.getKhafuDt(), bo.getKeihodtSbt()));                       // 警報発生・復旧日時
            // CWK2-0054S後 修正終了

            row.add(StringUtil.rightPadding(
                    bo.getSetteiCompNm(), PaddingCharConstants.PADDING_CHAR, LEN_SETTEI_NUM));  // 設定者会社名称
            col.add(row);

            // 2行目
            row = new ArrayList();
            row.add(bo.getEigyoNm());       // 県域支店名称
            row.add(bo.getBillSisnkai());   // ビル管理会社
            row.add(bo.getSotNm2());        // 監視装置名称（個別）
            row.add(bo.getKeihouNm());      // 警報内容
            row.add("");                    // 表示なし
            row.add("");                    // 表示なし
            row.add("");                    // 表示なし
            row.add(StringUtil.rightPadding(
                    bo.getSetteiBumnNm(), PaddingCharConstants.PADDING_CHAR, LEN_SETTEI_NUM));  // 設定者部署名称
            col.add(row);

            // 3行目
            row = new ArrayList();
            row.add(bo.getScNm());          // サービスセンタ名称
            row.add(bo.getFloorNm());       // 設置フロア名称
            row.add(bo.getSotiSisnkai());   // 設備資産管理会社
            // 対応分類名称
            if (isCustomerFlg()) {
                // お客様端末の場合は全角マイナスを設定
                row.add(PaddingCharConstants.DOUBLE_HYPHEN); // 対応分類名称
            } else {
                // お客様端末でない場合はサーバからの取得値を設定
                row.add(bo.getTaioubunruiNm()); // 対応分類名称
            }
            row.add("");                    // 表示なし
            row.add("");                    // 表示なし
            row.add("");                    // 表示なし
            row.add(StringUtil.rightPadding(
                    bo.getSetteiNm(), PaddingCharConstants.PADDING_CHAR, LEN_SETTEI_NUM));  // 設定者名称
            row.add("");                    // 表示なし
            col.add(row);

            // 表示色決定用の値格納
            // CWK2-0259 PT 修正行
            // if (bo.getKeihousbtCd() == NullValueConstants.INT_NULL || bo == null) {
            if (bo.getKeihousbtCd() == NullValueConstants.INT_NULL) {
                arrayKeihousbtCd.add(new Integer(NullValueConstants.INT_NULL));
            } else {
                arrayKeihousbtCd.add(new Integer(bo.getKeihousbtCd()));
            }
            // 発生復旧画面表示フラグ
            // CWK2-0259 PT 修正行
            // if (bo.getHeHuFlgNm() == null || bo == null) {
            if (bo.getHeHuFlgNm() == null) {
                arrayHaFuFlg.add("");
            } else {
                arrayHaFuFlg.add(bo.getHeHuFlgNm());
            }
        }
    }

    /**
     * <p>[概 要] 多発警報マスク一覧表示用の対応分類表示有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返却が true の場合は表示無し(全角マイナス表示)です。</p>
     * @return 多発警報マスク一覧表示用の対応分類表示有無
     */
    private boolean isCustomerFlg() {
        // お客様端末の場合trueを返す。
        return ClientCommonInfo.getInstance().isCustomerUser();
    }

    /**
     * <p>[概 要] 端末構成一覧テーブルを返します。</p>
     * <p>[詳 細] 多発警報マスク一覧情報ヘッダのみ作成します。</p>
     * <p>[備 考] 多発警報マスク一覧情報データは作成しません。</p>
     * @return BaseTable 端末構成一覧テーブル
     */
    private BaseTable getTermComposeTableDefault() {
        if (termComposeTable == null) {
            // IV-V1-2-1 削除開始
            // テーブルの生成
            // termComposeTable = new BaseTable();
            // Cellヘッダ
            // termComposeTable.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
            // カラムヘッダ行グループの生成
            // BaseTableRowGroup columnHeader = new BaseTableRowGroup(TABLE_COLUMN_SIZE);

            // セルスタイル
            // BaseCellStyle cellStyle;

            // BaseTableRow tablerow;
            // for (int i = 0; i < TABLE_COLUMN_HEDAER.length; i++) {
            //     tablerow = new BaseTableRow(TABLE_COLUMN_SIZE);
            //     for (int j = 0; j < TABLE_COLUMN_SIZE; j++) {
            //
            //         tablerow.setValueAt(TABLE_COLUMN_HEDAER[i][j], j);
            //
            //         // セルスタイルを作成し以下設定する。
            //         cellStyle = new BaseCellStyle();
            //         cellStyle.setCellBorder(new JCCellBorder(JCTableEnum.BORDER_ETCHED_OUT));
            //         tablerow.setCellStyleAt(cellStyle, j);
            //         cellStyle.setHorizontalAlignment(JLabel.CENTER);
            //         cellStyle.setVerticalAlignment(JLabel.CENTER);
            //         cellStyle.setEditable(false);
            //     }
            //     columnHeader.addTableRow(tablerow);
            // }
            
            // 列幅
            // v2_2-15変更開始
            // int [] columnWidth = {130, 260, 250, 210, 90, 30, 90, 370};
            // int [] columnWidth = {130, 260, 250, 210, 90, 30, 96, 370};
            // int[] columnWidth = {130, 260, 250, 210, 90, 30, 105, 370};
            // v2_2-15変更終了


            // テーブルヘッダ行の設定
            // termComposeTable.setColumnHeader(columnHeader, columnWidth);

            // テーブルの設定

            // カラムヘッダのスパン(マージ)を設定。
            // termComposeTable.addSpannedRange(new JCCellRange(0, 0, 2, 0));
            // termComposeTable.addSpannedRange(new JCCellRange(0, 1, 2, 1));
            // termComposeTable.addSpannedRange(new JCCellRange(0, 2, 2, 2));
            // termComposeTable.addSpannedRange(new JCCellRange(0, 3, 2, 3));
            // termComposeTable.addSpannedRange(new JCCellRange(0, 4, 2, 4));
            // termComposeTable.addSpannedRange(new JCCellRange(0, 5, 0, 6));
            // termComposeTable.addSpannedRange(new JCCellRange(1, 5, 2, 5));
            // termComposeTable.addSpannedRange(new JCCellRange(1, 6, 2, 6));
            // termComposeTable.addSpannedRange(new JCCellRange(0, 7, 2, 7));

            // コンパレータを設定
            // termComposeTable.setPixelHeight(JCTableEnum.ALL, 21);
            // termComposeTable.setLocation(10, 5);
            // termComposeTable.setSize(1000, 315);
            // termComposeTable.setPreferredSize(new java.awt.Dimension(10, 10));
            // termComposeTable.setVertSBDisplay(1);
            // termComposeTable.setHorizSBDisplay(0);
            // IV-V1-2-1 削除終了

            // IV-V1-2-1 追加開始
            BaseTableDataModel model = new BaseTableDataModel();
            int[] columnWidth = {130, 260, 250, 210, 90, 30, 105, 365};
            termComposeTable = new BaseTable(model, columnWidth);

            BaseTableRowGroup columnHeader = new BaseTableRowGroup(TABLE_COLUMN_SIZE);
            
            for(int grouploop = 0; grouploop < TABLE_COLUMN_HEDAER.length; grouploop++) {
                  
                //カラムヘッダ行の生成
                BaseTableRow colRow = new BaseTableRow(TABLE_COLUMN_SIZE);
                  
                for(int rowloop = 0; rowloop < TABLE_COLUMN_SIZE; rowloop++) {
                    
                    // 行の高さを設定
                    colRow.setHeight(TABLE_ROW_HEIGHT);
                    
                    // カラムヘッダセルの値を設定(grouploop:列)
                    colRow.setValueAt(TABLE_COLUMN_HEDAER[grouploop][rowloop], rowloop);
                    
                    // カラムヘッダ行のセルスタイルの設定
                    BaseCellStyle cellStyle = new BaseCellStyle();
                    
                    // セルスタイルに水平表示位置を設定
                    cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
                    // セルスタイルに垂直表示位置を設定
                    cellStyle.setVerticalAlignment(SwingConstants.CENTER);
                    // セルスタイルに背景色を設定
                    cellStyle.setBackground(new Color(205, 205, 205));
                    if(grouploop == 0) {
                        if(rowloop == 5) {
                            cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, true, true, true, false));
                        } else if(rowloop == 6) {
                            cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, true, false, true, true));
                            // IV-V1-2-1 追加行
                            cellStyle.setHorizontalAlignment(SwingConstants.LEFT);
                        } else if(rowloop == 7) {
                            cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, true, true, false, true));
                        } else {
                            cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, true, true, false, true)); 
                        }
                    } else if(grouploop == 1) {
                        cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, false, true, false, true));
                    } else {
                        cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, false, true, true, true));
                    }
                    colRow.setCellStyleAt(cellStyle, rowloop);
                }
                  
                columnHeader.addTableRow(colRow);
            }
            termComposeTable.setColumnHeader(columnHeader);
            // IV-V1-2-1 追加終了
        }
        termComposeTable.repaint();
        return termComposeTable;

    }

    /**
     * <p>[概 要] 端末構成一覧テーブルを返します。</p>
     * <p>[詳 細] 多発警報マスク一覧情報を作成します。</p>
     * <p>[備 考] 多発警報マスク一覧情報データを作成します。</p>
     * @return BaseTable 端末構成一覧テーブル
     */
    private BaseTable getTermComposeTable() {
        // IV-V1-2-1 変更行
        // if (termComposeTable == null) {
        if (termComposeData == null) {
            // テーブルの生成
            // IV-V1-2-1 追加行
            BaseTableDataModel model = new BaseTableDataModel();
            int[] columnWidth = {130, 260, 250, 210, 90, 30, 105, 365};
            // IV-V1-2-1 追加終了
            // IV-V1-2-1 変更行
            // termComposeTable = new BaseTable();
            termComposeData = new BaseTable(model, columnWidth);
            
            // Cellヘッダ
            // IV-V1-2-1 削除行
            // termComposeTable.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
            // カラムヘッダ行グループの生成
            BaseTableRowGroup columnHeader = new BaseTableRowGroup(TABLE_COLUMN_SIZE);

            // セルスタイル
            BaseCellStyle cellStyle;

            BaseTableRow tablerow;
            for (int i = 0; i < TABLE_COLUMN_HEDAER.length; i++) {
                tablerow = new BaseTableRow(TABLE_COLUMN_SIZE);
                for (int j = 0; j < TABLE_COLUMN_SIZE; j++) {

                    tablerow.setValueAt(TABLE_COLUMN_HEDAER[i][j], j);

                    // セルスタイルを作成し以下設定する。
                    cellStyle = new BaseCellStyle();
                    // IV-V1-2-1 削除行
                    // cellStyle.setCellBorder(new JCCellBorder(JCTableEnum.BORDER_ETCHED_OUT));
                    tablerow.setCellStyleAt(cellStyle, j);
                    cellStyle.setHorizontalAlignment(JLabel.CENTER);
                    cellStyle.setVerticalAlignment(JLabel.CENTER);
                    cellStyle.setEditable(false);

                }
                columnHeader.addTableRow(tablerow);
            }

            // 列幅
            //v2_2-15変更開始
            //int [] columnWidth = {130, 260, 250, 210, 90, 30, 90, 370};
            //int [] columnWidth = {130, 260, 250, 210, 90, 30, 96, 370};
            // IV-V1-2-1 削除行
            // int[] columnWidth = {130, 260, 250, 210, 90, 30, 105, 370};
            //v2_2-15変更終了

            // テーブルへヘッダ行の設定
            // IV-V1-2-1 削除行
            // termComposeTable.setColumnHeader(columnHeader, columnWidth);

            // テーブルの設定
            // IV-V1-2-1 削除開始
            // カラムヘッダのスパン(マージ)を設定。
            // termComposeTable.addSpannedRange(new JCCellRange(0, 0, 2, 0));
            // termComposeTable.addSpannedRange(new JCCellRange(0, 1, 2, 1));
            // termComposeTable.addSpannedRange(new JCCellRange(0, 2, 2, 2));
            // termComposeTable.addSpannedRange(new JCCellRange(0, 3, 2, 3));
            // termComposeTable.addSpannedRange(new JCCellRange(0, 4, 2, 4));
            // termComposeTable.addSpannedRange(new JCCellRange(0, 5, 0, 6));
            // termComposeTable.addSpannedRange(new JCCellRange(1, 5, 2, 5));
            // termComposeTable.addSpannedRange(new JCCellRange(1, 6, 2, 6));
            // termComposeTable.addSpannedRange(new JCCellRange(0, 7, 2, 7));
            // IV-V1-2-1 削除終了

            // コンパレータを設定
            // IV-V1-2-1 削除開始
            // termComposeTable.setPixelHeight(JCTableEnum.ALL, 21);
            // termComposeTable.setLocation(10, 5);
            // termComposeTable.setSize(1000, 315);
            // termComposeTable.setPreferredSize(new java.awt.Dimension(10, 10));
            // termComposeTable.setVertSBDisplay(1);
            // termComposeTable.setHorizSBDisplay(0);
            // IV-V1-2-1 削除終了
              
        }
        int rowcnt = 0;
        long loopend = col.size() / DETAIL_ROW_SIZE;
        for (int grouploop = 0; grouploop < loopend; grouploop++) {
            BaseTableRowGroup detailRowGroup = new BaseTableRowGroup(TABLE_COLUMN_SIZE);
            // グループ行内ループ
            for (int rowloop = 0; rowloop < DETAIL_ROW_SIZE; rowloop++) {
                // 警報種別ＣＤを取得
                int iKeihousbtCd = NullValueConstants.INT_NULL;
                if (arrayKeihousbtCd != null && arrayKeihousbtCd.get(grouploop) != null) {
                    iKeihousbtCd = ((Integer)arrayKeihousbtCd.get(grouploop)).intValue();
                }
                // 発生復旧画面表示フラグを取得
                String newDispRest = (String)arrayHaFuFlg.get(grouploop);
                detailRowGroup.addTableRow(makeRow((ArrayList)(col.get(rowcnt)), rowloop, iKeihousbtCd, newDispRest));
                // CWK2-0259 PT 修正行
                // rowcnt = ++rowcnt;
                rowcnt++;
            }
            // IV-V1-2-1 変更行
            // 行グループに行を設定
            // termComposeTable.addTableRowGroup(detailRowGroup);
            termComposeData.addTableRowGroup(detailRowGroup);
        }
        // IV-V1-2-1 変更開始
        // termComposeTable.repaint();
        // return termComposeTable;
        termComposeData.repaint();
        return termComposeData;
        // IV-V1-2-1 変更終了

    }

    /**
     * <p>[概 要] テーブルに挿入する行を作成します。</p>
     * <p>[詳 細] テーブルの見栄えを決定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowData 行
     * @param rowloop 行カウント
     * @param iKeihousbtCd 警報種別ＣＤ
     * @param newDispRest 発生復旧画面表示フラグ
     * @return 行グループのベーステーブル
     */
    private BaseTableRow makeRow(ArrayList rowData, int rowloop, int iKeihousbtCd, String newDispRest) {
        String value;       // セル表示用文字列
        // IV-V1-2-1 削除行
        // int cellBorderSide; // ボーダーサイド
        BaseTableRow detailRow = new BaseTableRow(TABLE_COLUMN_SIZE);
        // 列ループ
        for (int colloop = 0; colloop < TABLE_COLUMN_SIZE; colloop++) {
            // IV-V1-2-1 削除行
            // cellBorderSide = 0;
            value = (String)rowData.get(colloop);
            detailRow.setValueAt(value, colloop);
            // セルスタイルの設定
            BaseCellStyle cellStyle = new BaseCellStyle();
            // 以外はセルスタイルにセルの編集不可に設定
            cellStyle.setEditable(false);
            
            // IV-V1-2-1 追加行
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // セル文字色設定 セル背景色設定
            if (colloop == 3) {
                cellStyle.setFont(FontFactory.getDefaultBoldFont());
                // セル背景色とセル文字を設定する
                setCellColor(cellStyle,
                        iKeihousbtCd,
                        newDispRest);
            }
            if (colloop == 7) {
                // 水平位置設定(左詰)
                cellStyle.setHorizontalAlignment(JLabel.CENTER);
            } else {
                // 水平位置設定(左詰)
                cellStyle.setHorizontalAlignment(JLabel.LEFT);
            }
            // 垂直位置設定(中央)
            cellStyle.setVerticalAlignment(JLabel.CENTER);
            // 行にスタイルを設定
            detailRow.setCellStyleAt(cellStyle, colloop);
            // IV-V1-2-1 削除開始
            // ボーダー設定
            // if (rowloop == 0) {
            //     cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_TOP;
            // } else if (rowloop == 2) {
            //     cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_BOTTOM;
            // }
            // cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_LEFT | JCTableEnum.BORDERSIDE_RIGHT;
            // cellStyle.setCellBorderSides(cellBorderSide);
            // IV-V1-2-1 削除終了
            
            // IV-V1-2-1 追加開始
            if(rowloop == 0) {
                cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, false, true));
    
            } else if(rowloop == 1 ) {
                cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
    
            } else {
                cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, true, true));
                  
            }
            // IV-V1-2-1 追加終了

        }
        // IV-V1-2-1 追加行
        detailRow.setHeight(TABLE_ROW_HEIGHT);
        // テーブルに行グループを設定
        return detailRow;

    }

    /**
     * <p>[概 要] 警報種別、警報内容、対応分類列のセルの色設定処理を行います。</p>
     * <p>[詳 細] 警報種別CDによって、発生情報のセル色設定処理、復旧情報のセル色設定処理を呼び出します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCellStyle 設定対象セルのセルスタイルオブジェクト
     * @param newKeihousbtCd 警報種別CD
     * @param newDispRest 画面表示フラグ（発生ないしは復旧）
     */
    private static void setCellColor(BaseCellStyle newCellStyle,
                                       int newKeihousbtCd,
                                       String newDispRest) {

        // 確認画面表示フラグ（復旧）を判定
        if (HEHUCD_FU_CODE.equals(newDispRest)) {
            // 復旧の場合
            setRestCellColor(newCellStyle, newKeihousbtCd);
        } else if (HEHUCD_HA_CODE.equals(newDispRest)) {
            // 発生の場合
            setGenCellColor(newCellStyle, newKeihousbtCd);
        } else {
            // 上記以外は何も設定しない(デフォルト設定)
            if (MHH.isDebug()) {
                MHH.debug("セルの色設定処理：設定しない(デフォルト設定)");
            }
        }
    }

    /**
     * <p>[概 要] 発生警報の場合の警報種別、警報内容、対応分類列のセルの色設定処理を行います。</p>
     * <p>[詳 細] 警報種別CDによって、文字色、背景色の設定を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCellStyle 設定対象のセルのセルスタイルオブジェクト
     * @param newKeihousbtCd 警報種別CD
     */
    private static void setGenCellColor(BaseCellStyle newCellStyle, int newKeihousbtCd) {

        // 警報種別CD判定
        switch (newKeihousbtCd) {
            case KeihouSbtCdConstants.MJ:
                // MJの場合
                // 文字色(黒色)設定
                newCellStyle.setForeground(ScreenColorConstants.CHAR_MJ);
                // 背景色(赤色)設定
                newCellStyle.setBackground(ScreenColorConstants.BACK_MJ);

                break;

            case KeihouSbtCdConstants.MN:
                // MNの場合
                // 文字色(黒色)設定
                newCellStyle.setForeground(ScreenColorConstants.CHAR_MN);
                // 背景色(橙色)設定
                newCellStyle.setBackground(ScreenColorConstants.BACK_MN);

                break;

            case KeihouSbtCdConstants.ST:
                // STの場合
                // 文字色(黒色)設定
                newCellStyle.setForeground(ScreenColorConstants.CHAR_ST);
                // 背景色(緑色)設定
                newCellStyle.setBackground(ScreenColorConstants.BACK_ST);

                break;

            case KeihouSbtCdConstants.POWER_FAILURE:
                // 停電の場合
                // 文字色(黒色)設定
                newCellStyle.setForeground(ScreenColorConstants.CHAR_POWERFAIL);
                // 背景色(緑色)設定
                newCellStyle.setBackground(ScreenColorConstants.BACK_POWERFAIL);

                break;

                // IV-V1-2-3 追加開始
            case KeihouSbtCdConstants.SMJ:
                // SMJの場合
                // 文字色(白色)設定
                newCellStyle.setForeground(ScreenColorConstants.CHAR_SMJ);
                // 背景色(赤色)設定
                newCellStyle.setBackground(ScreenColorConstants.BACK_SMJ);
            
                break;
  
            case KeihouSbtCdConstants.COMM_TROUBLE:
                // 通信異常の場合
                // 文字色(黒色)設定
                newCellStyle.setForeground(ScreenColorConstants.CHAR_COMM_TRBL);
                // 背景色(赤色)設定
                newCellStyle.setBackground(ScreenColorConstants.BACK_COMM_TRBL);
            
                break;
                // IV-V1-2-3 追加終了

            default:
                // 上記以外は何も設定しない(デフォルト設定)
                break;
        }
    }

    /**
     * <p>[概 要] 復旧警報の場合の警報種別、警報内容、対応分類列セルの色設定処理を行います。</p>
     * <p>[詳 細] 警報種別CDによって、文字色、背景色の設定を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCellStyle 設定対象のセルのセルスタイルオブジェクト
     * @param newKeihousbtCd 警報種別CD
     */
    private static void setRestCellColor(BaseCellStyle newCellStyle, int newKeihousbtCd) {

        // 警報種別CD判定
        switch (newKeihousbtCd) {
            case KeihouSbtCdConstants.MJ:
                // MJの場合
                // 文字色(黒色)設定
                newCellStyle.setForeground(ScreenColorConstants.CHAR_MJ);

                break;

            case KeihouSbtCdConstants.MN:
                // MNの場合
                // 文字色(黒色)設定
                newCellStyle.setForeground(ScreenColorConstants.CHAR_MN);

                break;

            case KeihouSbtCdConstants.ST:
                // STの場合
                // 文字色(黒色)設定
                newCellStyle.setForeground(ScreenColorConstants.CHAR_ST);

                break;

            case KeihouSbtCdConstants.POWER_FAILURE:
                // 停電の場合
                // 文字色(黒色)設定
                newCellStyle.setForeground(ScreenColorConstants.CHAR_POWERFAIL);

                break;
                
                // IV-V1-2-3 追加開始
            case KeihouSbtCdConstants.SMJ:
                // SMJの場合
                // 文字色(赤色)設定
                newCellStyle.setForeground(ScreenColorConstants.CHAR_SMJ_REST);
             
                break;

            case KeihouSbtCdConstants.COMM_TROUBLE:
                // 通信異常の場合
                // 文字色(黒色)設定
                newCellStyle.setForeground(ScreenColorConstants.CHAR_COMM_TRBL);
             
                break;
                // IV-V1-2-3 追加終了

            default:
                // 上記以外は何も設定しない(デフォルト設定)
                break;
        }
    }

    /**
     * <p>[概 要] 配列の指定位置の値を取得します。</p>
     * <p>[詳 細] 多発警報マスク解除に必要な値を取得します。</p>
     * <p>[備 考] 多発警報マスク解除に必要な値は配列で返します。</p>
     * @param rowNum    対象の行の番号
     * @return 対象の行列の値
     */
    private List getArrayValue(int rowNum) {
        List rowData = bkMAlarmMaskSelRslt.getListManyAlarmMaskBO();
        ArrayList setData = new ArrayList();
        targetUnlock = new ManyAlarmMaskUnlockBO();
        int loopEnd = rowData.size();
        for (int i = 0; i < loopEnd; i++) {
            ManyAlarmMaskListBO bo = (ManyAlarmMaskListBO)rowData.get(i);
            // IV-V1-2-1 変更行
            // int comp = (rowNum - 1);
            int comp = (rowNum);
            if (i == comp) {
                // 東西ＯＰＣ識別ＣＤ
                setData.add(new Integer(bo.getOpcSbtCd()));
                setData.add(bo.getChattSetMdtCancel()); // 設定日時
                setData.add(new Integer(bo.getKeihouCd())); // 警報内容ＣＤ
                setData.add(new Integer(bo.getKeihousbtCd())); // 警報種別ＣＤ
                setData.add(new Integer(bo.getKeihoSibtCd())); // 警報識別ＣＤ
                setData.add(new Integer(bo.getKeihoSistCd())); // 警報識別詳細ＣＤ
                setData.add(bo.getSotiId()); // 監視装置ＩＤ
                setData.add(bo.getKeihouNm()); // 警報内容名称
                setData.add(bo.getKeihousbtNm()); //警報種別名称
                setData.add(bo.getGenId()); // 発生警報ＩＤ(旧)
                setData.add(bo.getChattSetMdtInfo()); // 設定日時(Timestamp型)
                // 発行者ブロック支店ＣＤ
                if (ClientCommonInfo.getInstance().getSitenCd() == null) {
                    setData.add(new Integer(NullValueConstants.INT_NULL));
                } else {
                    setData.add(new Integer(ClientCommonInfo.getInstance().getSitenCd()[0]));
                }

                targetUnlock.setChattSetMdt(bo.getChattSetMdtCancel()); // 設定日時 YYYYMMDDHH24MISS
                targetUnlock.setKeihouCd(bo.getKeihouCd()); // 警報内容ＣＤ
                targetUnlock.setKeihousbtCd(bo.getKeihousbtCd()); // 警報種別ＣＤ
                targetUnlock.setKeihoSibtCd(bo.getKeihoSibtCd()); // 警報識別ＣＤ
                targetUnlock.setKeihoSistCd(bo.getKeihoSistCd()); // 警報識別詳細ＣＤ
                targetUnlock.setSotiId(bo.getSotiId()); // 監視装置ＩＤ
                targetUnlock.setBilId(bo.getBilId()); // ビルＩＤ
                targetUnlock.setGenIdOld(bo.getGenId()); // 発生警報ＩＤ(旧)
                break;
            }
        }
        return setData;
    }

    /**
     * <p>[概 要] 警報日時を表示用に編集した文字列を返します。</p>
     * <p>[詳 細] 警報日時の表示用文字列を取得する場合に呼び出されます。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0054 S後 対応により追加。</p>
     * @param dateString 日付文字列
     * @param keihoDtSbt 警報日時識別
     * @return 表示用に編集した日付文字列(MM/dd HH:mmの形式または(MM/dd HH:mm))
     */
    private String getEditGenDate(String dateString, int keihoDtSbt) {

        // 画面表示用日付けフォーマット設定
        StringBuffer sb = new StringBuffer(dateString);

        // 警報日時識別(発生)の判定
        if (keihoDtSbt == KeihoDtSbtFlgConstants.INIT_INFO) {
            // 初期情報の場合
            // ()で括る
            sb.insert(0, "(").append(")");
        }
        return sb.toString();
    }

    /**
     * <p>[概 要] 多発警報マスク一覧・多発警報解除のマウスアダプタです。</p>
     * <p>[詳 細] 行が右クリックされたときにコンテキストメニューを表示させます。</p>
     * <p>[備 考] 選択行は、MaMaskTableRowGroupクラスでグループ化されます。</p>
     * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
     * <p>[履 歴] 2026/02/09 IV-V1-2-1 変更</p>
     * <p>Copyright(c) 2005, 2027 NTT Anode Energy Corporation. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 橋本 浩一
     * @author 2026/02/09 閔 太盈 IV-V1-2-1 変更
     */
    private class ManyAlarmMaskListPopupTableMouseAdapter extends MouseAdapter {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: ManyAlarmMaskListCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * <p>[概 要] コンポーネント上でマウスがクリックされると呼び出されます。</p>
         * <p>[詳 細] マウスのクリックされたX,Y座標から
         *            テーブルのセルの行インデックス、列インデックスを取得し、
         *            選択行を決定します。</p>
         * <p>[備 考] 選択行を決定し、MaMaskTableRowGroupクラスを呼び出します。</p>
         * @param event マウスイベント
         */
        public void mouseClicked(MouseEvent event) {
            // 右クリックされたとき
            try {
                // II-V1-4 変更行
                // if (event.getButton() == MouseEvent.BUTTON3) {
                if (event.getModifiers() == MouseEvent.BUTTON3_MASK) {
                    // マウスのクリックされたX,Y座標からテーブルのセルの行インデックス、列インデックスを取得
                    // IV-V1-2-1 削除開始
                    // JCCellPosition cp = termComposeTable.XYToCell(event.getX(), event.getY());
                    // int cpRow = cp.row;
                    // int cpColumn = cp.column;
                    // 行列が境界値ならエラー
                    // if (cpRow == ROW_COLUMN_ERROR || cpColumn == ROW_COLUMN_ERROR) {
                    //     return;
                    // }
                    // if (cpRow < 3) {
                    //     ヘッダではもともと多発警報マスク解除は選べない
                    //     return;
                    // }
                    // IV-V1-2-1 削除終了
                    // IV-V1-2-1 追加開始
                    Point pt = event.getPoint();
                    BaseTable table = (BaseTable) event.getComponent();
                    int cpRow = table.rowAtPoint(pt);
                    int cpColumn = table.columnAtPoint(pt);
                    // IV-V1-2-1 追加終了
                    // 詳細行グループの位置取得(詳細行グループの行数で割る)
                    maMaskListFlagRow = (int)Math.floor(cpRow / DETAIL_ROW_SIZE);
                    // 行グループにイベント通知
                    MaMaskTableRowGroup groupMenu2 = new MaMaskTableRowGroup(cpColumn);
                    if (MHH.isDebug()) {
                        MHH.debug("mouseClicked cpRow =" + cpRow);
                        MHH.debug("mouseClicked maMaskListFlagRow =" + maMaskListFlagRow);
                    }
                    // 配列の指定位置の値を取得
                    manyAlarmMaskReqList.removeAll(manyAlarmMaskReqList);
                    manyAlarmMaskReqList = getArrayValue(maMaskListFlagRow);
                    // マウスでクリックされたイベントを通知
                    groupMenu2.mouseClicked(event, maMaskListFlagRow, cpColumn);
                    // IV-V1-2-1 追加開始
                    // マウスで左クリックされたとき
                } else if(event.getButton() == MouseEvent.BUTTON1) {
                      // ポップアップメニューが表示されていたら消去する
                      BaseTable table = (BaseTable) event.getComponent();
                      // マウスのクリックされたX,Y座標からテーブルのセルの行インデックス、列インデックスを取得
                      Point pt = event.getPoint();
                      int cpRow = table.rowAtPoint(pt);
                      int cpColumn = table.columnAtPoint(pt);
                      if (ROW_COLUMN_ERROR == cpRow || ROW_COLUMN_ERROR == cpColumn) {
                          return;
                      }
                      // マウスクリックを通知する処理
                      if (cpRow < table.getRowCount() && cpRow >= 0 &&
                          cpColumn < table.getColumnCount() && cpColumn >= 0) {
                        
                          Object value = table.getValueAt(cpRow, cpColumn);
                      
                          // クリックされたオブジェクトがボタンか否かを判定
                          if (value instanceof JButton) {
                              if(((JButton)value).isVisible()) {
                                  ((JButton)value).doClick();
                              }
                          }
                      
                          // テーブルからデータソースを取得
                          BaseTableDataModel tableDataModel1 = (BaseTableDataModel) table.getBaseTableDataModel();
                          // マウスでクリックされたテーブル行のインスタンスを取得
                          IBaseTableRow tableRowGroup1 = tableDataModel1.getTableRowView(cpRow);
                          // 行が所属する行グループを取得
                          IBaseTableRowGroup group1 = tableRowGroup1.getTableRowGroup();
                        
                          if (group1 != null) {
                              table.setSelection(group1);
                          }
                      }
                      // カーソルが変更されていなければ処理しない
                      if (table.getCursor().getType() != Cursor.HAND_CURSOR) {
                          return;
                      }
                      // IV-V1-2-1 追加終了
                }
            } catch (Exception e) {
                if (MHH.isDebug()) {
                    MHH.error(e);
                }
                setErrorMsgDlg(e);
            }
        }
    }

    /**
     * <p>[概 要] 多発警報マスク一覧・多発警報解除のマウスアダプタです。</p>
     * <p>[詳 細] 行が右クリックされたときにコンテキストメニューを表示させます。</p>
     * <p>[備 考] 選択行は、このクラスではグループ化されて処理されます。</p>
     * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
     * <p>[履 歴] 2026/02/09 IV-V1-2-1 変更</p>
     * <p>Copyright(c) 2005, 2027 NTT Anode Energy Corporation. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 橋本 浩一
     * @author 2026/02/09 閔 太盈 IV-V1-2-1 変更
     */
    public class MaMaskTableRowGroup extends BaseTableRowGroup {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: ManyAlarmMaskListCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 初期化を行います。</p>
         * <p>[備 考] 特にありません。</p>
         * @param columnSize カラムサイズ
         *
         */
        public MaMaskTableRowGroup(int columnSize) {
            super(columnSize);
        }

        /**
         * <p>[概 要] コンポーネント上でマウスがクリックされると呼び出されます。</p>
         * <p>[概 要] マウスでクリックされたイベントを通知します。</p>
         * <p>[詳 細] グループ化されたテーブルのセルの行インデックス、列インデックスを取得し、
         *            選択行を決定後、多発警報解除を呼び出します。</p>
         * <p>[備 考] 選択行を決定し、MaMaskTableRowGroupクラスを呼び出します。</p>
         * @param event マウスイベント
         * @param row 行
         * @param column 列
         */
        public void mouseClicked(
                MouseEvent event,
                int row,
                int column) {
            String menuTitle = "多発警報解除";
            if (MHH.isDebug()) {
                MHH.debug("mouseClicked:" + menuTitle);
                MHH.debug("row = " + row);
                MHH.debug("column = " + column);
            }
            // II-V1-4 変更行
            // if (event.getButton() == MouseEvent.BUTTON3) {
            if (event.getModifiers() == MouseEvent.BUTTON3_MASK) {
                try {
                    // 右クリックされた
                    if (MHH.isDebug()) {
                        MHH.debug("BaseMenuItem Create");
                    }
                    // コンテキストメニューのためにメニュー作成
                    BaseMenuItem nemuItem = new BaseMenuItem();
                    nemuItem.setText(menuTitle);
                    nemuItem.addActionListener(new ActionListener() {
                        public void actionPerformed(ActionEvent e) {
                            try {
                                if (MHH.isDebug()) {
                                    MHH.debug("多発警報解除!");
                                }
                                // CWK2-0259 PT 修正開始
                                // //  多発警報マスク解除要求処理呼び出し
                                // maskManyAlarmMaskCancel();
                                // 初期ロード中判定処理呼び出し
                                if (!isInitialLoad()) {
                                    // 初期ロード中でない場合に多発警報マスク解除要求処理呼び出し
                                    maskManyAlarmMaskCancel();
                                } else {
                                    // インフォメーションログとダイアログを表示
                                    setInformationMsgDlg();
                                }
                                // CWK2-0259 PT 修正終了
                            } catch (Exception ex) {
                                if (MHH.isDebug()) {
                                    MHH.error(ex);
                                }
                                setErrorMsgDlg(ex);
                            }
                        }
                    });

                    // コンテキストメニューを作成
                    BasePopupMenu popupMenu = new BasePopupMenu();
                    popupMenu.add(nemuItem);
                    // コンテキストメニューを表示
                    // IV-V1-2-1 変更行
                    // popupMenu.show(termComposeTable, event.getX(), event.getY());
                    popupMenu.show(termComposeData, event.getX(), event.getY());
                } catch (Exception e) {
                    if (MHH.isDebug()) {
                        MHH.error(e);
                    }
                    setErrorMsgDlg(e);
                }
            }
        }
    }

}

/*
* $Log: ManyAlarmMaskListCL.java,v $
* Revision 1.1.1.1  2017/04/26 10:02:12  cvs
*
*
*/

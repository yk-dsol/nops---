package jp.co.ntt_f.ops.client.monitoring.monitoring.accominfodetail.accominfodetail;

// IV-V1-2-1 追加開始 
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Point;
// IV-V1-2-1 追加終了
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
// IV-V1-2-1 追加開始
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
// IV-V1-2-1 追加終了
import java.util.ArrayList;
import java.util.List;

//IV-V1-2-1 追加行
import javax.swing.JButton;
import javax.swing.JLabel;
// IV-V1-2-1 追加開始
import javax.swing.JScrollPane;
import javax.swing.border.BevelBorder;
import javax.swing.border.LineBorder;
// IV-V1-2-1 追加終了

import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;

//IV-V1-2-1 削除開始
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableCellInfo;
// IV-V1-2-1 変更開始
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCellStyle;
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRowGroup;
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRow;
// IV-V1-2-1 変更終了

// IV-V1-2-1 追加開始
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableDataModel;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.MyBevelBorder;
// IV-V1-2-1 追加終了
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.base.util.CsvHelper;
import jp.co.ntt_f.ops.client.base.util.CsvHelperException;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
import jp.co.ntt_f.ops.client.common.util.misc.FileNameMaker;
import jp.co.ntt_f.ops.client.monitoring.base.AbstractMonitoringFrame;
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorymanage.eventhistorymanage.MoniterinigEventHistoryBO;
import jp.co.ntt_f.ops.message.cs.monitoring.accominfodetail.accominfodetail.AccomInfoDetailBO;
import jp.co.ntt_f.ops.message.cs.monitoring.accominfodetail.accominfodetail.AccomInfoDetailReqMsgBO;
import jp.co.ntt_f.ops.message.cs.monitoring.accominfodetail.accominfodetail.AccomInfoDetailRsltMsgBO;
import jp.co.ntt_f.ops.client.monitoring.monitoring.accominfodetail.tracert.TraceRouteDispCL;
import jp.co.ntt_f.ops.client.monitoring.monitoring.accominfodetail.tracert.TraceRouteDispCP;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.EventHistoryEntryThread;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.PaddingCharConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

//IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.util.GraphicsUtil;

// IV-V1-2-1 削除開始
// import com.klg.jclass.table.JCCellBorder;
// import com.klg.jclass.table.JCCellRange;
// import com.klg.jclass.table.JCTableEnum;
// IV-V1-2-1 削除終了


/**
 * <p>[概 要] 収容情報詳細クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/3/28 CWK2-0061 SP 対応。
 *           2026/03/02 IV-V1-2-1 変更。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田島 邦彦
 * @author 2006/3/28 橋本 浩一 CWK2-0061 SP バグ修正
 * @author 2026/03/02 閔 太盈 IV-V1-2-1 変更
 */
public class AccomInfoDetailCL extends AbstractMonitoringFrame {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AccomInfoDetailCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 機能IDに収容情報詳細表示の画面IDを設定します。
     */
    public static final String FUNCTION_ID = "A050100";

    /**
     * 機能名に収容情報詳細表示の画面名を設定します。
     */
    private static final String FUNCTION_NAME = "収容情報詳細";

    /**
     * OPCの場合の代替文字です。
     */
    private static final String RES_OPC = "ＯＰＣ";

    /**
     * 収容情報詳細・イベント操作履歴の電文ＩＤです。
     */
    public static final String ACCOM_EVENT_MESSAGE_ID = "BA16002";

    /**
     * 収容情報詳細・イベント操作履歴のイベント内容です。
     */
    public static final String ACCOM_EVENT_MESSAGE = "通信状況確認";

    /**
     * システムエラーの場合に出力する異常ダイアログのメッセージＩＤです。
     */
    private static final String SYSTEM_ERROR_DIALOG = "CZ00102";

    /**
     * システムエラーの場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String SYSTEM_ERROR_LOG = "LZ00104";

    /**
     * ファイル出力エラーの場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String CSV_ERROR_DIALOG = "CZ00112";

    /**
     * メインパネルです。
     */
    private BasePanel panelMain = null;

    /**
     * ファイル出力ボタンです。
     */
    private BaseButton buttonOutPut = null;

    /**
     * メッセージ表示ダイアログです。
     */
    private BaseDialog dialog = null;

    /**
     * 閉じるボタンです。
     */
    private BaseButton buttonClose = null;

    /**
     * 区間情報画面テーブルです。
     */
    private BaseTable tableSrcListSect = null;
    
    /**
     * 対象設備一覧画面テーブルです。
     */
    private BaseTable tableSrcList = null;
    
    // IV-V1-2-1 追加開始
    /**
     * ヘッダテーブルの背景色です。
     */
    private Color headerColor = new Color(205, 205, 205);
    /**
     * 区間情報画面テーブルの列幅です。
     */
    private int[] tableSrcListSectColumnWidth = {10, 258, 66, 258};
    /**
     * 区間情報画面データテーブルです。
     */
    private BaseTable tableSrcListSectData = null;
    
    /**
     * 区間情報画面データの横幅サイズです。
     */
    private int tableSrcListSectHorSize = 618;
    
    /**
     * 対象設備一覧画面データテーブルの列幅です。
     */
    private int[] tableSrcListColumnWidth = {248, 66, 248 , 247};
    
    /**
     * 対象設備一覧画面データテーブルです。
     */
    private BaseTable tableSrcListData = null;
    
    /**
     * 対象設備一覧画面データの横幅サイズです。
     */
    private int tableSrcListHorSize = 826;
    
    /**
     * 対象設備一覧画面データテーブルクロールペインです。
     */
    private JScrollPane tableSrcListDataSPane;
    
    /**
     * テーブル行のサイズです。
     */
    private static final int TABLE_ROW_HEIGHT = 21;
    
    /**
     * 行列の境界値です。
     */
    private static final int ROW_COLUMN_ERROR = -999;
    
    // IV-V1-2-1 追加終了
    
    /**
     * OPCの場合の判定フラグです。
     */
    private boolean bOpcFlag = false;

    /**
     * 結果電文取得情報です。
     */
    private ICsMessage acRslt;

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(AccomInfoDetailCL.class);

    /**
     * 区間情報（自）ヘッダです。
     */
    private static final String TABLE_ROW_HEDAER_SELF = "自";

    /**
     * 区間情報（至）ヘッダです。
     */
    private static final String TABLE_ROW_HEDAER_ITA = "至";

    // IV-V1-2-1 変更開始
    /**
     * 区間情報テーブルカラムヘッダのデータです。
     */
    // private static final String[][] SECT_TABLE_COLUMN_HEDAER = {
    //         {"", "ビル" + ClientUtil.LINE_SEPARATOR + "資産管理会社",
    //             "フロア",
    //             "設備・号器" + ClientUtil.LINE_SEPARATOR + "資産管理会社"},
    //         {"", "", "", "", ""}
    //         };
    private static final String[][] SECT_TABLE_COLUMN_HEDAER = {
            {"", "ビル", "フロア", "設備・号器"},
            {"", "資産管理会社", "", "資産管理会社"}
            };

    /**
     * 対象設備一覧テーブルカラムヘッダのデータです。
     */
    // private static final String[][] TABLE_COLUMN_HEDAER = {
    //         {"ビル" + ClientUtil.LINE_SEPARATOR + "資産管理会社",
    //             "フロア",
    //             "設備・号器" + ClientUtil.LINE_SEPARATOR + "資産管理会社",
    //             "Ｂ系装置"},
    //         {"", "", "" , ""}
    //         };
    
    private static final String[][] TABLE_COLUMN_HEDAER = {
            {"ビル", "フロア", "設備・号器", "Ｂ系装置"},
            {"資産管理会社", "", "資産管理会社" , ""}
            };
    // IV-V1-2-1 変更終了
    /**
     * 区間情報の項目です。
     */
    private static final String[] SECTLIST = {"区間情報"};

    /**
     * 対象設備一覧の項目です。
     */
    private static final String[] EQUIPLIST = {"対象設備一覧"};

    /**
     * 区間情報CSVカラムヘッダ一行目のデータです。
     */
    private static final String[] CSV_HEDAER1 = {"区間情報", "ビルランク", "ビル", "ビル資産管理会社", "フロア", "設備名（共有）",
            "設備名（個別）", "号器", "設備資産管理会社", "", "", "", "", ""};

    /**
     * 対象設備CSVカラムヘッダ一行目のデータです。
     */
    private static final String[] CSV_HEDAER4 = {"対象設備一覧", "", "", "", "", "", "", "", "", "", "", "", "", ""};

    /**
     * 対象設備CSVカラムヘッダ二行目のデータです。
     */
    private static final String[] CSV_HEDAER5 = {"ビルランク", "ビル", "ビル資産管理会社", "フロア", "設備名（共有）",
            "設備名（個別）", "号器", "設備資産管理会社", "Ｂ系装置設置ビルランク", "Ｂ系装置設置ビル", "Ｂ系装置設置フロア",
            "Ｂ系設備名（共有）", "Ｂ系設備名（個別）", "Ｂ系号器"};

    /**
     * 対象設備テーブルカラムヘッダグループの列数です。
     */
    private static final int TABLE_COLUMN_SIZE = TABLE_COLUMN_HEDAER[0].length;

    /**
     * 区間情報テーブルカラムヘッダグループの列数です。
     */
    private static final int SECT_TABLE_COLUMN_SIZE = SECT_TABLE_COLUMN_HEDAER[0].length;

    /**
     * 区間情報を表示するラベルです。
     */
    private BaseLabel labelSectInfo = null;

    /**
     * 対象設備一覧を表示するラベルです。
     */
    private BaseLabel labelTarget = null;

    /**
     * 通信状況確認ボタンです。
     */
    private BaseButton buttonCommSttn = null;

    /**
     * 通信状況確認用ＩＰアドレスです。
     */
    // CWK2-0061 SP 修正行
    // private static String conIpAd = "";
    private String conIpAd = "";

    /**
     * 収容情報詳細要求電文項目です。
     */
    private List acReqList = null;

    /**
     * 収容情報詳細画面受取パラメータです。
     */
    private IAccomInfoDetailCP accomInfoDetailReqCP = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AccomInfoDetailCL () {
        // IV-V1-2-1 変更行
        // super(true);
        super(true, false, 900);
        initialize();
    }

    /**
     * <p>[概 要] 初期処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {
        // 機能ＩＤを設定
        this.setFunctionId(FUNCTION_ID);
        // タイトルを設定
        this.setTitle(FUNCTION_NAME);
        // IV-V1-2-1 追加行
        // this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 875, 613));
        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 875 + GraphicsUtil.WINDOW_MARGIN_LEFT + GraphicsUtil.WINDOW_MARGIN_RIGHT, 613 + GraphicsUtil.WINDOW_MARGIN_TOP + GraphicsUtil.WINDOW_MARGIN_BOTTOM));
        
        this.setContentPane(getPanelMain());
        // フォーカスオーダーの設定
        // 通信状況確認ボタンはタブ移動なし
        this.setFocusOrder();

        // ボタン非活性
        buttonOutPut.setEnabled(false);
        buttonCommSttn.setEnabled(false);
    }

    /**
     * <p>[概 要] エラーダイアログを出します。</p>
     * <p>[詳 細] Exceptionを受け取りエラーダイアログを出します。</p>
     * <p>[備 考] タイトルにエラーが起きた時間を出します。</p>
     * @param e Exception（エラー）
     * @param messageId ダイアログメッセージ ID
     * @param logMessageId ログメッセージ ID
     */
    private void setErrorMsgDlg(Exception e,
            String messageId,
            String logMessageId) {
        if (MHH.isDebug()) {
            MHH.error(e);
        }
        // ダイアログを生成
        dialog = BaseDialog.createDialog(this,
                FUNCTION_NAME,
                null,
                DialogConstants.BUTTON_KIND_OK,
                DialogConstants.MESSAGE_KIND_ERROR,
                messageId);
        // ダイアログを表示
        dialog.showDialog();
        // ログ出力
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
        logHelper.setMessageId(logMessageId);
        logHelper.setException(e);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 親画面から遷移パラメータ受け取ります。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAccomCP 遷移パラメータ情報
     */
    public void receiveParentParameter(IAccomInfoDetailCP newAccomCP) {
        // 収容情報詳細要求電文項目
        acReqList = new ArrayList();
        try {
            // 画面間パラメータ受け取り
            this.accomInfoDetailReqCP = newAccomCP;
            if (accomInfoDetailReqCP == null) {
                setErrorMsgDlg(new Exception("画面間パラメータ受け取りエラー"), SYSTEM_ERROR_DIALOG, SYSTEM_ERROR_LOG);
                return;
            }
            // 東西ＯＰＣ識別ＣＤ
            acReqList.add(new Integer(accomInfoDetailReqCP.getA050100eandwOpcDistingCd()));
            // 警報ＩＤ
            acReqList.add(new Long(accomInfoDetailReqCP.getA050100alarmId()));
            // ブロック支店ＣＤです。
            acReqList.add(new Integer(accomInfoDetailReqCP.getA050100blockBranchCd()));
            // 県域支店ＣＤです。
            acReqList.add(new Integer(accomInfoDetailReqCP.getA050100kenikiBranchCd()));
            // サービスセンタＣＤです。
            acReqList.add(new Integer(accomInfoDetailReqCP.getA050100scCd()));
            // ビルＩＤです。
            acReqList.add((accomInfoDetailReqCP.getA050100bilId()));
            // 監視装置ＩＤです。
            acReqList.add((accomInfoDetailReqCP.getA050100sotiId()));

            if (MHH.isDebug()) {
                MHH.debug("initialize 初期処理 コンストラクタで受け取った変数の確認：" + accomInfoDetailReqCP.toString());
            }
        } catch (Exception e) {
            setErrorMsgDlg(e, SYSTEM_ERROR_DIALOG, SYSTEM_ERROR_LOG);
        }
    }

    /**
     * <p>[概 要] 画面の初期要求処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void displayAccomInfoDetail() {
        // 収容情報詳細取得処理を非同期で行うスレッド呼出
        AccomInfoDetailEventThread thrd = new AccomInfoDetailEventThread(this,
                AccomInfoDetailReqMsgBO.ACCOM_INFO_DETAIL_MESSAGE_ID,
                acReqList);
        thrd.start();
    }

    /**
     * <p>[概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {
        // 閉じる実行処理
        closeActionPerformed();
    }

    /**
     * <p>[概 要] 画面を閉じるための処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {
        // フレームを破棄
        dispose();
    }

    /**
     * <p>[概 要] メインパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メインパネル
     */
    private BasePanel getPanelMain() {
        if (panelMain == null) {
            // ラベルクラス
            labelSectInfo = new BaseLabel();
            labelTarget = new BaseLabel();
            // パネルクラス メイン
            panelMain = new BasePanel();
            panelMain.setLayout(null);

            labelSectInfo.setLocation(10, 35);
            labelSectInfo.setSize(90, 20);
            labelSectInfo.setText(SECTLIST[0]);

            labelTarget.setLocation(10, 236);
            labelTarget.setSize(90, 20);
            labelTarget.setText(EQUIPLIST[0]);

            // パネルクラス コンポーネント追加
            panelMain.add(getbuttonOutPut(), null);
            panelMain.add(getSectTableSrcList(), null);
            panelMain.add(getTableSrcList(), null);
            panelMain.add(getButtonClose(), null);
            panelMain.add(labelSectInfo, null);
            panelMain.add(labelTarget, null);
            panelMain.add(getbuttonCommSttn(), null);
        }
        return panelMain;
    }

    /**
     * <p>[概 要] ファイル出力ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ファイル出力
     */
    private BaseButton getbuttonOutPut() {
        if (buttonOutPut == null) {
            buttonOutPut = new BaseButton();
            buttonOutPut.setLocation(10, 5);
            buttonOutPut.setSize(110, 25);
            buttonOutPut.setText("ファイル出力");
            buttonOutPut.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent evt) {
                    createCSV();
                }
            });
        }
        return buttonOutPut;
    }

    /**
     * <p>[概 要] CSVファイルを作成します。</p>
     * <p>[詳 細] CSVファイル出力ダイアログを出します。</p>
     * <p>[備 考] CSVのヘルパークラスを利用します。</p>
     */
    private void createCSV() {
        try {
            // ＣＳＶ出力ボタン非活性
            buttonOutPut.setEnabled(false);
            // CSVファイル名決定
            String csvFileName = FileNameMaker.makeCsvFileName(FUNCTION_NAME);
            // CSVファイル出力
            CsvHelper.saveFile(setCsvList(), this, csvFileName);
        } catch (CsvHelperException e) {
            setErrorMsgDlg(e, CSV_ERROR_DIALOG, CSV_ERROR_DIALOG);
        } catch (Exception e) {
            setErrorMsgDlg(e, SYSTEM_ERROR_DIALOG, SYSTEM_ERROR_LOG);
        } finally {
            // ＣＳＶ出力ボタン活性
            buttonOutPut.setEnabled(true);
        }
    }

    /**
     * <p>[概 要] 通信状況確認ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通信状況確認
     */
    private BaseButton getbuttonCommSttn() {
        if (buttonCommSttn == null) {
            buttonCommSttn = new BaseButton();
            // IV-V1-2-1 変更行
            buttonCommSttn.setLocation(10, 546);
            buttonCommSttn.setSize(110, 25);
            buttonCommSttn.setText("通信状況確認");
            buttonCommSttn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // 通信状況確認実行
                    commSttnConfirm();
                }
            });
        }
        return buttonCommSttn;
    }

    /**
     * <p>[概 要] 通信状況確認を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void commSttnConfirm() {
        // IPアドレス設定
        // CWK2-0061 SP 修正行
        // String strIPaddress = new String(conIpAd);
        String strIPaddress = conIpAd;
        try {
            if (MHH.isDebug()) {
                MHH.debug("IPAddress:" + strIPaddress);
            }
            // tracerouteコマンド起動
            // 画面間パラメータを生成
            TraceRouteDispCP traceCP = new TraceRouteDispCP();
            // ＩＰアドレスを設定
            traceCP.setipAddress(strIPaddress);
            // 通信状態確認画面を生成
            TraceRouteDispCL traceCL = new TraceRouteDispCL();
            // 画面を表示
            traceCL.setVisible(true);
            // パラメータを設定
            traceCL.receiveParentParameter(traceCP);
            // 初期情報取得処理を実行
            traceCL.displayTraceRouteDisp();
            // イベント履歴登録
            MoniterinigEventHistoryBO requestMessage = new MoniterinigEventHistoryBO();
            setEventHistoryBO(this, requestMessage);
            setEventHistoryStart(requestMessage);
        } catch (Exception ex) {
            setErrorMsgDlg(ex, SYSTEM_ERROR_DIALOG, SYSTEM_ERROR_DIALOG);
        }
    }

    /**
     * <p>[概 要] イベント履歴登録を行うための値を登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param frame 呼び出し元フレーム
     * @param requestMessage 操作履歴登録パラメータ
     */
    private void setEventHistoryBO(AbstractFrame frame, MoniterinigEventHistoryBO requestMessage) {

        // 送信元機能名を設定
        requestMessage.setSenderFunctionName(frame.getTitle());
        // 電文ＩＤを設定
        requestMessage.setMessageId(ACCOM_EVENT_MESSAGE_ID);
        // 送信元機能IDを設定
        requestMessage.setSenderFunctionId(AccomInfoDetailCL.FUNCTION_ID);
        // 東西ＯＰＣ識別ＣＤを設定
        requestMessage.setOpcSbtCd(accomInfoDetailReqCP.getA050100eandwOpcDistingCd());
        // 県域支店ＣＤを設定
        requestMessage.setEigyoCd(accomInfoDetailReqCP.getA050100kenikiBranchCd());
        // ビルＩＤを設定
        requestMessage.setBillId(accomInfoDetailReqCP.getA050100bilId());
        // イベント内容を設定
        requestMessage.setEventNaiyo(ACCOM_EVENT_MESSAGE);
        // 項番ＩＤを設定
        requestMessage.setItemNumId(MoniterinigEventHistoryBO.ITEMNUMID_SELECT);
        // サービスセンタを設定
        requestMessage.setScCd(accomInfoDetailReqCP.getA050100scCd());
        // ブロック支店ＣＤを設定
        requestMessage.setSitenCd(accomInfoDetailReqCP.getA050100blockBranchCd());
        // 監視装置ＩＤを設定
        requestMessage.setSotiId(accomInfoDetailReqCP.getA050100sotiId());

        if (MHH.isDebug()) {
            MHH.debug("イベント履歴登録処理 変数の確認：" + requestMessage.toString());
        }

    }

    /**
     * <p>[概 要] イベント履歴登録を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 操作履歴登録パラメータ
     */
    private void setEventHistoryStart(MoniterinigEventHistoryBO requestMessage) {
        // イベント履歴を非同期で登録する為のスレッド開始
        new EventHistoryEntryThread(requestMessage).start();
    }

    /**
     * <p>[概 要] 閉じるボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 閉じるボタン
     */
    private BaseButton getButtonClose() {
        if (buttonClose == null) {
            buttonClose = new BaseButton();
            // IV-V1-2-1 変更行
            buttonClose.setLocation(734, 546);
            buttonClose.setSize(110, 25);
            buttonClose.setText("閉じる");
            buttonClose.addActionListener(new CloseButtonActionAdapter(this));
        }
        return buttonClose;
    }

    /**
     * <p>[概 要] 区間情報テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 区間情報テーブル
     */
    private BaseTable getSectTableSrcList() {
        if (tableSrcListSect == null) {
            // テーブルの生成
            // IV-V1-2-1 削除行
            // tableSrcListSect = new BaseTable();
            
            // IV-V1-2-1 追加開始
            BaseTableDataModel model = new BaseTableDataModel();
            tableSrcListSect = new BaseTable(model, tableSrcListSectColumnWidth);
            // IV-V1-2-1 追加終了
            
            // テーブルサイズ
            tableSrcListSect.setLocation(10, 60);
            // IV-V1-2-1 変更行
            // tableSrcListSect.setSize(618, 177);
            tableSrcListSect.setSize(tableSrcListSectHorSize, SECT_TABLE_COLUMN_HEDAER.length * TABLE_ROW_HEIGHT);
            
            // IV-V1-2-1 削除開始
            // tableSrcListSect.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
            // スクロールバー(縦)は「必要に応じて表示」に設定
            // tableSrcListSect.setVertSBDisplay(2);
            // スクロールバー(横)は「非表示」に設定
            // tableSrcListSect.setHorizSBDisplay(0);
            // IV-V1-2-1 削除終了
            
            BaseTableRowGroup columnHeader = new BaseTableRowGroup(SECT_TABLE_COLUMN_SIZE);
            // IV-V1-2-1 削除行
            // tableSrcListSect.setPixelHeight(JCTableEnum.ALL, 22);
            
            // テーブルヘッダー作成
            for (int grouploop = 0; grouploop < SECT_TABLE_COLUMN_HEDAER.length; grouploop++) {
                // カラムヘッダ行の生成
                BaseTableRow colRow = new BaseTableRow(SECT_TABLE_COLUMN_SIZE);
                for (int rowloop = 0; rowloop < SECT_TABLE_COLUMN_SIZE; rowloop++) {

                    // カラムヘッダセルの値を設定
                    colRow.setValueAt(SECT_TABLE_COLUMN_HEDAER[grouploop][rowloop], rowloop);
                    // カラムヘッダ行のセルスタイルの設定
                    BaseCellStyle cellStyle = new BaseCellStyle();
                    cellStyle.setEditable(false);
                    
                    // IV-V1-2-1 追加開始
                    // 行の高さを設定
                    colRow.setHeight(TABLE_ROW_HEIGHT);
                    
                    if (grouploop == 0) {
                        cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, true, true,
                              false, true));
                    } else {
                        cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, false, true,
                              true, true));
                    }
                    cellStyle.setBackground(headerColor);
                    // IV-V1-2-1 追加終了
                    
                    // IV-V1-2-1 削除行
                    // cellStyle.setCellBorder(new JCCellBorder(JCTableEnum.BORDER_OUT));
                    
                    cellStyle.setHorizontalAlignment(JLabel.CENTER);
                    cellStyle.setVerticalAlignment(JLabel.CENTER);
                    colRow.setCellStyleAt(cellStyle, rowloop);
                }
                
                // カラムヘッダ行グループに追加する
                columnHeader.addTableRow(colRow);
            }
            // IV-V1-2-1 削除行
            // 列幅
            // int[] columnWidth = {20, 258, 66, 258};
            
            // IV-V1-2-1 変更行
            // テーブルへヘッダ行の設定
            // tableSrcListSect.setColumnHeader(columnHeader, columnWidth);
            tableSrcListSect.setColumnHeader(columnHeader);
            
            // IV-V1-2-1 削除開始
            // カラムヘッダのスパン(マージ)を設定。
            // tableSrcListSect.addSpannedRange(new JCCellRange(0, 0, 1, 0));
            // tableSrcListSect.addSpannedRange(new JCCellRange(0, 1, 1, 1));
            // tableSrcListSect.addSpannedRange(new JCCellRange(0, 2, 1, 2));
            // tableSrcListSect.addSpannedRange(new JCCellRange(0, 3, 1, 3));
            // IV-V1-2-1 削除終了
        }
        // IV-V1-2-1 削除開始
        // データが無いときは何もしない
        // ArrayList dataSect = createSectData();
        // if (dataSect == null) {
        //     return tableSrcListSect;
        // }

        // 詳細行を設定する
        // for (int detailloop = 0; detailloop < dataSect.size(); detailloop += 3) {
        //     tableSrcListSect.addTableRowGroup(makeGroupSect(detailloop, dataSect));
        // }
        // IV-V1-2-1 削除終了
        return tableSrcListSect;
    }

    /**
     * <p>[概 要] 対象設備一覧テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対象設備一覧テーブル
     */
    private BaseTable getTableSrcList() {
        if (tableSrcList == null) {
            // IV-V1-2-1 削除開始
            // テーブルの生成
            // tableSrcList = new BaseTable();
            // テーブルサイズ10, 251, 856, 280
            // 高さ
            // tableSrcList.setPixelHeight(JCTableEnum.ALL, 22);
            // IV-V1-2-1 削除終了
          
            // IV-V1-2-1 追加開始
            BaseTableDataModel model = new BaseTableDataModel();
            tableSrcList = new BaseTable(model, tableSrcListColumnWidth);
            // IV-V1-2-1 追加終了
          
            tableSrcList.setLocation(10, 261);
            // IV-V1-2-1 変更行
            // tableSrcList.setSize(856, 280);
            tableSrcList.setSize(809, TABLE_COLUMN_HEDAER.length * TABLE_ROW_HEIGHT);
            
            // IV-V1-2-1 削除開始
            // tableSrcList.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
            // スクロールバー(縦)は「必要に応じて表示」に設定
            // tableSrcListSect.setVertSBDisplay(2);
            // スクロールバー(横)は「非表示」に設定
            // tableSrcListSect.setHorizSBDisplay(0);
            // IV-V1-2-1 削除終了
            
            BaseTableRowGroup columnHeader = new BaseTableRowGroup(TABLE_COLUMN_SIZE);
            
            // IV-V1-2-1 削除行
            // tableSrcList.setPixelHeight(JCTableEnum.ALL, 22);
            
            // テーブルヘッダー作成
            for (int grouploop = 0; grouploop < TABLE_COLUMN_HEDAER.length; grouploop++) {
                // カラムヘッダ行の生成
                BaseTableRow colRow = new BaseTableRow(TABLE_COLUMN_SIZE);
                for (int rowloop = 0; rowloop < TABLE_COLUMN_SIZE; rowloop++) {
                    // カラムヘッダセルの値を設定
                    colRow.setValueAt(TABLE_COLUMN_HEDAER[grouploop][rowloop], rowloop);
                    // カラムヘッダ行のセルスタイルの設定
                    BaseCellStyle cellStyle = new BaseCellStyle();
                    cellStyle.setEditable(false);
                    
                    // IV-V1-2-1 追加開始
                    // 行の高さを設定
                    colRow.setHeight(TABLE_ROW_HEIGHT);
                    
                    if (grouploop == 0) {
                        cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, true, true,
                              false, true));
                    } else {
                        cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, false, true,
                              true, true));
                    }
                    cellStyle.setBackground(headerColor);
                    // IV-V1-2-1 追加終了
                     
                    // IV-V1-2-1 削除行
                    // cellStyle.setCellBorder(new JCCellBorder(JCTableEnum.BORDER_OUT));

                    cellStyle.setHorizontalAlignment(JLabel.CENTER);
                    cellStyle.setVerticalAlignment(JLabel.CENTER);
                    colRow.setCellStyleAt(cellStyle, rowloop);
                }
                // カラムヘッダ行グループに追加する
                columnHeader.addTableRow(colRow);
            }
            // IV-V1-2-1 削除行
            // 列幅
            // int[] columnWidth = {258, 66, 258 , 257};
            
            // IV-V1-2-1 変更行
            // テーブルへヘッダ行の設定
            // tableSrcList.setColumnHeader(columnHeader, columnWidth);
            tableSrcList.setColumnHeader(columnHeader);

            // IV-V1-2-1 削除開始
            // カラムヘッダのスパン(マージ)を設定。
            // tableSrcList.addSpannedRange(new JCCellRange(0, 0, 1, 0));
            // tableSrcList.addSpannedRange(new JCCellRange(0, 1, 1, 1));
            // tableSrcList.addSpannedRange(new JCCellRange(0, 2, 1, 2));
            // tableSrcList.addSpannedRange(new JCCellRange(0, 3, 1, 3));
            // IV-V1-2-1 削除終了
            
        }
        // IV-V1-2-1 削除開始
        // データが無いときは何もしない
        // ArrayList equipData = createEquipData();
        // if (equipData == null) {
        //     return tableSrcList;
        // }

        // 詳細行を設定する
        // ArrayList cellRowData = equipData;
        // int iSetCnt = cellRowData.size();

        // for (int detailloop = 0; detailloop < iSetCnt; detailloop++) {
               // セルの背景色は判別する
        //     tableSrcList.addTableRowGroup(makeGroup(detailloop, cellRowData.get(detailloop)));
        // }
        // IV-V1-2-1 削除終了
        
        return tableSrcList;
    }

    /**
     * <p>[概 要] 区間情報の行グループを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param grouploop カラム行
     * @param dataSect 区間情報データ
     * @return 区間情報テーブル行グループ
     */
    private BaseTableRowGroup makeGroupSect(int grouploop, ArrayList dataSect) {
        // 行グループの単位を設定
        BaseTableRowGroup detailRowGroup = new BaseTableRowGroup(SECT_TABLE_COLUMN_SIZE, 3, 0);
        // IV-V1-2-1 削除行
        // tableSrcListSect.setPixelHeight(JCTableEnum.ALL, 22);

        BaseTableRow detailRow = new BaseTableRow(SECT_TABLE_COLUMN_SIZE);
        BaseTableRow detailRow1 = new BaseTableRow(SECT_TABLE_COLUMN_SIZE);
        BaseTableRow detailRow2 = new BaseTableRow(SECT_TABLE_COLUMN_SIZE);
        
        // IV-V1-2-1 追加開始
        detailRow.setHeight(TABLE_ROW_HEIGHT);
        detailRow1.setHeight(TABLE_ROW_HEIGHT);
        detailRow2.setHeight(TABLE_ROW_HEIGHT);
        // IV-V1-2-1 追加終了
        
        // 一段目の行
        ArrayList newRowList = (ArrayList) dataSect.get(grouploop);
        // 二段目の行
        ArrayList newRowList1 = (ArrayList) dataSect.get(grouploop + 1);
        // 三段目の行
        ArrayList newRowList2 = (ArrayList) dataSect.get(grouploop + 2);

        // 列ループ
        for (int rowloop = 0; rowloop < newRowList.size(); rowloop++) {
            // 一段目データ格納
            detailRow.setValueAt(newRowList.get(rowloop), rowloop);
            // 二段目データ格納
            detailRow1.setValueAt(newRowList1.get(rowloop), rowloop);
            // 三段目データ格納
            detailRow2.setValueAt(newRowList2.get(rowloop), rowloop);

            // 一段目セルスタイルの生成
            BaseCellStyle cellStyle = new BaseCellStyle();
            // 二段目セルスタイルの生成
            BaseCellStyle cellStyle1 = new BaseCellStyle();
            // 三段目セルスタイルの生成
            BaseCellStyle cellStyle2 = new BaseCellStyle();


            // セルの編集不可に設定
            cellStyle.setEditable(false);
            cellStyle1.setEditable(false);
            cellStyle2.setEditable(false);

            // 一段目データ格納
            detailRow.setCellStyleAt(setSectCellStyle(1, rowloop, newRowList.get(rowloop)),
                    rowloop);
            // 二段目データ格納
            detailRow1.setCellStyleAt(setSectCellStyle(2, rowloop, newRowList1.get(rowloop)), rowloop);
            // 三段目データ格納
            detailRow2.setCellStyleAt(setSectCellStyle(3, rowloop, newRowList2.get(rowloop)), rowloop);
        }
        
        // 行グループに行を設定
        detailRowGroup.addTableRow(detailRow);
        detailRowGroup.addTableRow(detailRow1);
        detailRowGroup.addTableRow(detailRow2);
        
        // テーブルに行グループを設定
        return detailRowGroup;
    }

    /**
     * <p>[概 要] 対象設備一覧の行グループを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param grouploop カラム行
     * @param cellRowData 対象設備一覧のデータ
     * @return テーブル行グループ
     */
    private BaseTableRowGroup makeGroup(int grouploop, Object cellRowData) {
        // 行グループの単位を設定
        BaseTableRowGroup detailRowGroup = new BaseTableRowGroup(TABLE_COLUMN_SIZE);
        // IV-V1-2-1 削除行
        // tableSrcList.setPixelHeight(JCTableEnum.ALL, 22);

        BaseTableRow detailRow = new BaseTableRow(TABLE_COLUMN_SIZE);
        BaseTableRow detailRow1 = new BaseTableRow(TABLE_COLUMN_SIZE);
        BaseTableRow detailRow2 = new BaseTableRow(TABLE_COLUMN_SIZE);
        BaseTableRow detailRow3 = new BaseTableRow(TABLE_COLUMN_SIZE);
        
        // IV-V1-2-1 追加開始
        detailRow.setHeight(TABLE_ROW_HEIGHT);
        detailRow1.setHeight(TABLE_ROW_HEIGHT);
        detailRow2.setHeight(TABLE_ROW_HEIGHT);
        detailRow3.setHeight(TABLE_ROW_HEIGHT);
        // IV-V1-2-1 追加終了
        
        
        ArrayList equipData = (ArrayList)cellRowData;
        // 一段目の行
        ArrayList newRowList = (ArrayList) equipData.get(0);
        // 二段目の行
        ArrayList newRowList1 = (ArrayList) equipData.get(1);
        // 三段目の行
        ArrayList newRowList2 = (ArrayList) equipData.get(2);
        // 四段目の行
        ArrayList newRowList3 = (ArrayList) equipData.get(3);
        // 五段目はセルの色識別情報
        String cellColor = (((ArrayList) equipData.get(4)).get(0)).toString();
        // 列ループ
        for (int rowloop = 0; rowloop < newRowList.size(); rowloop++) {
            // 一段目データ格納
            detailRow.setValueAt(newRowList.get(rowloop), rowloop);
            // 二段目データ格納
            detailRow1.setValueAt(newRowList1.get(rowloop), rowloop);
            // 三段目データ格納
            detailRow2.setValueAt(newRowList2.get(rowloop), rowloop);
            // 四段目データ格納
            detailRow3.setValueAt(newRowList3.get(rowloop), rowloop);

            // 一段目セルスタイルの生成
            BaseCellStyle cellStyle = new BaseCellStyle();
            // 二段目セルスタイルの生成
            BaseCellStyle cellStyle1 = new BaseCellStyle();
            // 三段目セルスタイルの生成
            BaseCellStyle cellStyle2 = new BaseCellStyle();
            // 四段目セルスタイルの生成
            BaseCellStyle cellStyle3 = new BaseCellStyle();

            // セルの編集不可に設定
            cellStyle.setEditable(false);
            cellStyle1.setEditable(false);
            cellStyle2.setEditable(false);
            cellStyle3.setEditable(false);

            // 一段目データ格納
            detailRow.setCellStyleAt(setEquipCellStyle(1, rowloop, cellColor), rowloop);
            // 二段目データ格納
            detailRow1.setCellStyleAt(setEquipCellStyle(2, rowloop, cellColor), rowloop);
            // 三段目データ格納
            detailRow2.setCellStyleAt(setEquipCellStyle(3, rowloop, cellColor), rowloop);
            // 四段目データ格納
            detailRow3.setCellStyleAt(setEquipCellStyle(4, rowloop, cellColor), rowloop);
        }
        
        // 行グループに行を設定
        detailRowGroup.addTableRow(detailRow);
        detailRowGroup.addTableRow(detailRow1);
        detailRowGroup.addTableRow(detailRow2);
        detailRowGroup.addTableRow(detailRow3);
        // テーブルに行グループを設定
        return detailRowGroup;
    }

    /**
     * <p>[概 要] 区間情報テーブルのセルスタイルを返します。</p>
     * <p>[詳 細] 一セル内の制御を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param row 列
     * @param col 項目
     * @param val 値
     * @return 区間情報テーブルのセルスタイル
     */
    private BaseCellStyle setSectCellStyle(int row, int col, Object val) {
        BaseCellStyle cellStyle = new BaseCellStyle(); //セルスタイルの生成
        // セルの編集不可に設定
        cellStyle.setEditable(false);

        // セルボーダーサイド
        int cellBorderSide = 0;
        switch (col) {
            case 0: // 自・至
                // 水平位置設定(左)
                cellStyle.setHorizontalAlignment(JLabel.LEFT);
                // 垂直位置設定(中央)
                cellStyle.setVerticalAlignment(JLabel.CENTER);
                 // セル文字色設定
                cellStyle.setForeground(ScreenColorConstants.CHAR_BASE);
                
                // IV-V1-2-1 追加行
                cellStyle.setBackground(new Color(205, 205, 205));
                if (row == 1) {
                    // IV-V1-2-1 追加行
                    cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, true, true, false, true));
                    
                    // IV-V1-2-1 削除開始
                    // セル線消し
                    // cellStyle.setCellBorder(new JCCellBorder(JCTableEnum.BORDER_OUT));
                    // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP | JCTableEnum.BORDERSIDE_RIGHT
                    //        | JCTableEnum.BORDERSIDE_LEFT);
                    // cellStyle.setBackground(BaseColorConstants.BACK_TABLE_COLUMN);
                    // IV-V1-2-1 削除終了
                    
                } else if (row == 2) {
                    // IV-V1-2-1 追加行
                    cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, false, true, false, true));
                    
                    // IV-V1-2-1 削除開始
                    // cellStyle.setCellBorder(new JCCellBorder(JCTableEnum.BORDER_OUT));
                    // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_RIGHT | JCTableEnum.BORDERSIDE_LEFT);
                    // cellStyle.setBackground(BaseColorConstants.BACK_TABLE_COLUMN);
                    // IV-V1-2-1 削除終了
                    
                } else if (row == 3) {
                    // IV-V1-2-1 追加行
                    cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, false, true, true, true));
                    
                    // IV-V1-2-1 削除開始
                    // セル線消し
                    // cellStyle.setCellBorder(new JCCellBorder(JCTableEnum.BORDER_OUT));
                    // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_BOTTOM | JCTableEnum.BORDERSIDE_RIGHT
                    //         | JCTableEnum.BORDERSIDE_LEFT);
                    // cellStyle.setBackground(BaseColorConstants.BACK_TABLE_COLUMN);
                    // IV-V1-2-1 削除終了
                    
                }

                break;
            case 1: // ビル・資産管理会社
                // 水平位置設定(左)
                cellStyle.setHorizontalAlignment(JLabel.LEFT);
                // 垂直位置設定(中央)
                cellStyle.setVerticalAlignment(JLabel.CENTER);
                // セル文字色設定
                cellStyle.setForeground(ScreenColorConstants.CHAR_BASE);

                // IV-V1-2-1 変更行
                // if (row == 0) {
                if (row == 1) {
                    // IV-V1-2-1 追加行  
                    cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, false, true));
                    
                    // IV-V1-2-1 削除行
                    // 1行目は上側にセルボーダー有り。下側はなし。
                    // cellBorderSide = JCTableEnum.PLACE_TOP;
                   
                // IV-V1-2-1 変更行   
                // } else if (row == 1) {
                } else if (row == 2) {
                    // IV-V1-2-1 追加行   
                    cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
                  
                  
                    // IV-V1-2-1 削除行
                    //セル線消し
                    // cellBorderSide = JCTableEnum.PLACE_BOTTOM;
                } else if (row == 3) {
                    // IV-V1-2-1 追加行 
                    cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, true, true));
                    
                    // IV-V1-2-1 削除行
                    // 最終行のときは下側にセルボーダーを設定。
                    // cellBorderSide = JCTableEnum.BORDERSIDE_BOTTOM;
                } else {
                    // 以外は上下のセルボーダー無し
                    cellBorderSide = 0;
                }
                // IV-V1-2-1 追加行
                cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
                
                // IV-V1-2-1 削除開始
                // 左右のセルボーダー有り。
                // cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_LEFT
                //         | JCTableEnum.BORDERSIDE_RIGHT;
                // セルボーダーサイドを設定
                // cellStyle.setCellBorderSides(cellBorderSide);
                // IV-V1-2-1 削除終了
                break;
            case 2: // フロア
                // 水平位置設定(中央)
                cellStyle.setHorizontalAlignment(JLabel.LEFT);
                // 垂直位置設定(中央)
                cellStyle.setVerticalAlignment(JLabel.CENTER);
                // セル文字色設定
                cellStyle.setForeground(ScreenColorConstants.CHAR_BASE);
                
                // IV-V1-2-1 変更行
                // if (row == 0) {
                if (row == 1) {
                    // IV-V1-2-1 追加行  
                    cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, false, true));
                   
                    // IV-V1-2-1 削除行
                    // 1行目は上側にセルボーダー有り。下側はなし。
                    // cellBorderSide = JCTableEnum.PLACE_TOP;
                
                // IV-V1-2-1 変更行
                // } else if (row == 1) {
                } else if (row == 2) {
                    // IV-V1-2-1 追加行   
                    cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
                    
                    // IV-V1-2-1 削除行
                    //セル線消し
                    // cellBorderSide = JCTableEnum.PLACE_BOTTOM;
                
                } else if (row == 3) {
                    // IV-V1-2-1 追加行 
                    cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, true, true));
                  
                    // IV-V1-2-1 削除行
                    // 最終行のときは下側にセルボーダーを設定。
                    // cellBorderSide = JCTableEnum.BORDERSIDE_BOTTOM;
                } else {
                    // 以外は上下のセルボーダー無し
                    cellBorderSide = 0;
                }
                // IV-V1-2-1 追加業
                cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
                
                // IV-V1-2-1 削除開始
                // 左右のセルボーダー有り。
                // cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_LEFT
                //         | JCTableEnum.BORDERSIDE_RIGHT;
                // セルボーダーサイドを設定
                // cellStyle.setCellBorderSides(cellBorderSide);
                // IV-V1-2-1 削除終了
                break;

            case 3: // 設備・号器 資産管理会社   Ｂ系装置
                // 水平位置設定(中央)
                cellStyle.setHorizontalAlignment(JLabel.LEFT);
                // 垂直位置設定(中央)
                cellStyle.setVerticalAlignment(JLabel.CENTER);
                // セル文字色設定
                cellStyle.setForeground(ScreenColorConstants.CHAR_BASE);
                
                // IV-V1-2-1 変更行
                // if (row == 0) {
                if (row == 1) {
                    // IV-V1-2-1 追加行  
                    cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, false, true));
                    
                    // IV-V1-2-1 削除行
                    // 1行目は上側にセルボーダー有り。下側はなし。
                    // cellBorderSide = JCTableEnum.PLACE_TOP;
                    
                // IV-V1-2-1 変更行
                // } else if (row == 1) {
                } else if (row == 2) {
                    // IV-V1-2-1 追加行   
                    cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
                    
                    // IV-V1-2-1 削除行
                    //セル線消し
                    // cellBorderSide = JCTableEnum.PLACE_BOTTOM;
                } else if (row == 3) {
                    // IV-V1-2-1 追加行 
                    cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, true, true));
                  
                    // IV-V1-2-1 削除行
                    // 最終行のときは下側にセルボーダーを設定。
                    // cellBorderSide = JCTableEnum.BORDERSIDE_BOTTOM;
                } else {
                    // 以外は上下のセルボーダー無し
                    cellBorderSide = 0;
                }
                // IV-V1-2-1 追加行
                cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
                
                // IV-V1-2-1 削除開始
                // 左右のセルボーダー有り。
                // cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_LEFT
                //         | JCTableEnum.BORDERSIDE_RIGHT;
                // セルボーダーサイドを設定
                // cellStyle.setCellBorderSides(cellBorderSide);
                // IV-V1-2-1 削除終了
                break;
            default:
                break;
        }
        
        return cellStyle;
    }

    /**
     * <p>[概 要] 対象設備一覧テーブルのセルスタイルを返します。</p>
     * <p>[詳 細] 一セル内の制御を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param row 列
     * @param col 項目
     * @param judg セル背景色判別値
     * @return 対象設備一覧テーブルのセルスタイル
     */
    private BaseCellStyle setEquipCellStyle(int row, int col, String judg) {
        BaseCellStyle cellStyle = new BaseCellStyle(); //セルスタイルの生成
        // セルの編集不可に設定
        cellStyle.setEditable(false);
        // セルボーダーサイド
        int cellBorderSide = 0;
        switch (col) {
            case 0: // ビル・資産管理会社
                // 水平位置設定(左)
                cellStyle.setHorizontalAlignment(JLabel.LEFT);
                // 垂直位置設定(中央)
                cellStyle.setVerticalAlignment(JLabel.CENTER);
                
                if (judg.equals("0")) {
                    // セル背景色設定(水色）
                    cellStyle.setBackground(ScreenColorConstants.BACK_ACCOM_INFO_SPRE);
                // IV-V1-2-1 追加開始
                } else {

                  cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
                }
                // IV-V1-2-1 追加終了

                // セル文字色設定
                cellStyle.setForeground(ScreenColorConstants.CHAR_BASE);
                 
                // IV-V1-2-1 削除行
                // if (row == 0) {
                  
                    // IV-V1-2-1 削除行
                    // 1行目は上側にセルボーダー有り。下側はなし。
                    // cellBorderSide = JCTableEnum.PLACE_TOP;
                // IV-V1-2-1 変更行
                // } else if (row == 1) {
                if (row == 1) {
                    // IV-V1-2-1 追加行  
                    cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, false, true));
                    // IV-V1-2-1 削除行  
                    //セル線消し
                    // cellBorderSide = JCTableEnum.PLACE_BOTTOM;
                } else if (row == 4) {
                    // IV-V1-2-1 追加行 
                    cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, true, true));
                  
                    // IV-V1-2-1 削除行  
                    // 最終行のときは下側にセルボーダーを設定。
                    // cellBorderSide = JCTableEnum.BORDERSIDE_BOTTOM;
                } else {
                    // IV-V1-2-1 追加行   
                    cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
                  
                    // 以外は上下のセルボーダー無し
                    cellBorderSide = 0;
                }
                // IV-V1-2-1 削除開始
                // 左右のセルボーダー有り。
                // cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_LEFT
                //         | JCTableEnum.BORDERSIDE_RIGHT;
                // セルボーダーサイドを設定
                // cellStyle.setCellBorderSides(cellBorderSide);
                // IV-V1-2-1 削除終了
                break;
            case 1: // フロア
                // 水平位置設定(左)
                cellStyle.setHorizontalAlignment(JLabel.LEFT);
                // 垂直位置設定(中央)
                cellStyle.setVerticalAlignment(JLabel.CENTER);
                // セル文字色設定
                cellStyle.setForeground(ScreenColorConstants.CHAR_BASE);

                if (judg.equals("0")) {
                    // セル背景色設定(水色）
                    cellStyle.setBackground(ScreenColorConstants.BACK_ACCOM_INFO_SPRE);
                // IV-V1-2-1 追加開始
                } else {
                  
                  cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
                }
                // IV-V1-2-1 追加終了

                // IV-V1-2-1 削除開始
                // if (row == 0) {           
                    // 1行目は上側にセルボーダー有り。下側はなし。
                    // cellBorderSide = JCTableEnum.PLACE_TOP;
                // IV-V1-2-1 削除終了
                
                // IV-V1-2-1 変更行
                // } else if (row == 1) {
                if (row == 1) {
                    // IV-V1-2-1 追加行  
                    cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, false, true));
                    // IV-V1-2-1 削除行  
                    //セル線消し
                    // cellBorderSide = JCTableEnum.PLACE_BOTTOM;
                } else if (row == 4) {
                    // IV-V1-2-1 追加行 
                    cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, true, true));
                    
                    // IV-V1-2-1 削除行  
                    // 最終行のときは下側にセルボーダーを設定。
                    // cellBorderSide = JCTableEnum.BORDERSIDE_BOTTOM;
                } else {
                    // IV-V1-2-1 追加行   
                    cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
                  
                    // 以外は上下のセルボーダー無し
                    cellBorderSide = 0;
                }
                // IV-V1-2-1 削除開始
                // 左右のセルボーダー有り。
                // cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_LEFT
                //         | JCTableEnum.BORDERSIDE_RIGHT;
                // セルボーダーサイドを設定
                // cellStyle.setCellBorderSides(cellBorderSide);
                // IV-V1-2-1 削除終了
                break;
            case 2: // 設備・号器 資産管理会社
                // 水平位置設定(中央)
                cellStyle.setHorizontalAlignment(JLabel.LEFT);
                // 垂直位置設定(中央)
                cellStyle.setVerticalAlignment(JLabel.CENTER);
                // セル文字色設定
                cellStyle.setForeground(ScreenColorConstants.CHAR_BASE);

                if (judg.equals("0")) {
                    // セル背景色設定(水色）
                    cellStyle.setBackground(ScreenColorConstants.BACK_ACCOM_INFO_SPRE);
                // IV-V1-2-1 追加開始
                } else {
                  
                  cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
                }
                // IV-V1-2-1 追加終了

                if (row == 0) {
                    // IV-V1-2-1 削除行
                    // 1行目は上側にセルボーダー有り。下側はなし。
                    // cellBorderSide = JCTableEnum.PLACE_TOP;
                } else if (row == 1) {
                    // IV-V1-2-1 追加行  
                    cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, false, true));
                  
                    // IV-V1-2-1 削除行
                    //セル線消し
                    // cellBorderSide = JCTableEnum.PLACE_BOTTOM;
                } else if (row == 4) {
                    // IV-V1-2-1 追加行 
                    cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, true, true));
                  
                    // IV-V1-2-1 削除行  
                    // 最終行のときは下側にセルボーダーを設定。
                    // cellBorderSide = JCTableEnum.BORDERSIDE_BOTTOM;
                } else {
                    // IV-V1-2-1 追加行   
                    cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
                  
                    // 以外は上下のセルボーダー無し
                    cellBorderSide = 0;
                }
                // IV-V1-2-1 削除開始
                // 左右のセルボーダー有り。
                // cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_LEFT
                //         | JCTableEnum.BORDERSIDE_RIGHT;
                // セルボーダーサイドを設定
                // cellStyle.setCellBorderSides(cellBorderSide);
                // IV-V1-2-1 削除終了
                break;

            case 3: // Ｂ系装置
                // 水平位置設定(中央)
                cellStyle.setHorizontalAlignment(JLabel.LEFT);
                // 垂直位置設定(中央)
                cellStyle.setVerticalAlignment(JLabel.CENTER);
                // セル文字色設定
                cellStyle.setForeground(ScreenColorConstants.CHAR_BASE);

                if (judg.equals("0")) {
                    // セル背景色設定(水色）
                    cellStyle.setBackground(ScreenColorConstants.BACK_ACCOM_INFO_SPRE);
                // IV-V1-2-1 追加開始
                } else {
                  
                  cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
                }
                // IV-V1-2-1 追加終了
                
                if (row == 0) {
                    // IV-V1-2-1 削除行
                    // 1行目は上側にセルボーダー有り。下側はなし。
                    // cellBorderSide = JCTableEnum.PLACE_TOP;
                } else if (row == 1) {
                    // IV-V1-2-1 追加行
                    cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, false, true));
                  
                    // IV-V1-2-1 削除行  
                    //セル線消し
                    // cellBorderSide = JCTableEnum.PLACE_BOTTOM;
                } else if (row == 4) {
                    // IV-V1-2-1 追加行 
                    cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, true, true));
                    
                    // IV-V1-2-1 削除行
                    // 最終行のときは下側にセルボーダーを設定。
                    // cellBorderSide = JCTableEnum.BORDERSIDE_BOTTOM;
                } else {
                    // IV-V1-2-1 追加行   
                    cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
                  
                    // IV-V1-2-1 削除行
                    // 以外は上下のセルボーダー無し
                    // cellBorderSide = 0;
                }
                // IV-V1-2-1 削除開始
                // 左右のセルボーダー有り。
                // cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_LEFT
                //      | JCTableEnum.BORDERSIDE_RIGHT;
                // セルボーダーサイドを設定
                // cellStyle.setCellBorderSides(cellBorderSide);
                // IV-V1-2-1 削除終了
                
                break;
            default:
                break;
        }
        
        return cellStyle;
    }

    /**
     * <p>[概 要] フォーカスオーダを設定します。</p>
     * <p>[詳 細] フォーカストラヴァーサルポリシーにてタブ移動を制御します。</p>
     * <p>[備 考] タブ移動順を決定します。</p>
     */
    private void setFocusOrder() {
        // フォーカストラヴァーサルポリシー生成
        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
        order.addOrderComponent(buttonOutPut); // ファイル出力ボタン
        order.addOrderComponent(buttonClose);  // 閉じるボタン
        if (bOpcFlag) {
            order.addOrderComponent(buttonCommSttn); // 通信状況確認ボタン
        }
        super.setFocusTraversalPolicy(order);
    }

    /**
     * <p>[概 要] ＣＳＶに使うLISTを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＣＳＶリスト
     */
    private ArrayList setCsvList() {

        ArrayList setCsvList = new ArrayList();
        ArrayList arrayHeader1 = new ArrayList();

        // タイトル設定
        arrayHeader1.add(FUNCTION_NAME);
        setCsvList.add(arrayHeader1);

        // ヘッダ情報(区間情報)作成
        arrayHeader1 = new ArrayList();
        for (int i = 0; i < CSV_HEDAER1.length; i++) {
            String strWk1 = CSV_HEDAER1[i];
            arrayHeader1.add(strWk1);
        }
        setCsvList.add(arrayHeader1);

        // 区間情報を取得します
        ArrayList csvHere = createSectCSVData();
        int createSectCSVDataCnt = csvHere.size();
        if (MHH.isDebug()) {
            MHH.debug("区間情報CSVデータ作成:件数" + createSectCSVDataCnt);
        }
        for (int i = 0; i < createSectCSVDataCnt; i++) {
            ArrayList csvlist = (ArrayList)csvHere.get(i);
            setCsvList.add(csvlist);
        }

        // ボディ情報(対象設備一覧)作成
        ArrayList arrayHeader5 = new ArrayList();
        for (int i = 0; i < CSV_HEDAER4.length; i++) {
            String strWk1 = CSV_HEDAER4[i];
            arrayHeader5.add(strWk1);
        }
        setCsvList.add(arrayHeader5);
        ArrayList arrayHeader6 = new ArrayList();
        for (int i = 0; i < CSV_HEDAER5.length; i++) {
            String strWk1 = CSV_HEDAER5[i];
            arrayHeader6.add(strWk1);
        }
        setCsvList.add(arrayHeader6);

        // 対象設備一覧を取得します
        ArrayList csvEquip = createEquipCSVData();
        if (csvEquip == null) {
            return setCsvList;
        }
        int csvEquipCnt = csvEquip.size();
        if (MHH.isDebug()) {
            MHH.debug("対象設備一覧CSVデータ作成:件数" + csvEquipCnt);
        }
        for (int i = 0; i < csvEquipCnt; i++) {
            ArrayList csvlist = (ArrayList)csvEquip.get(i);
            setCsvList.add(csvlist);
        }

        return setCsvList;
    }

    /**
     * <p>[概 要] 区間情報CSVデータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 区間情報CSVデータ
     */
    private ArrayList createSectCSVData() {
        ArrayList cellRowData = new ArrayList();
        // メッセージデータオブジェクトから値を取り出す
        AccomInfoDetailRsltMsgBO rsbo = (AccomInfoDetailRsltMsgBO)acRslt;
        // 区間情報(自)
        AccomInfoDetailBO acbo1 = rsbo.getAcInfoRsltHeaderBOhere();
        // 区間情報(至)
        AccomInfoDetailBO acbo2 = rsbo.getAcInfoRsltHeaderBOover();

        // 一行目 区間情報(自)
        ArrayList detailRowData1 = new ArrayList();
        // ヘッダ"自"を加える
        detailRowData1.add(TABLE_ROW_HEDAER_SELF);
        // 監視装置名称（共有)(ビルランク判定のため、先に取得)
        String moniEqu0 = StringUtil.toEmptyString(acbo1.getMonitorEquipNm1());
        // 監視装置名称（共有)がOPCの場合はビルランクは付加しない
        if (!moniEqu0.equals(RES_OPC)) {
            // ビルランク
            detailRowData1.add(acbo1.getBilRank());
        } else {
            detailRowData1.add("");
        }
        // ビル名称
        detailRowData1.add(acbo1.getBilNm());
        // 資産管理会社名（ビル）
        detailRowData1.add(acbo1.getAsstManageNmBill());
        // 設置フロア名称
        detailRowData1.add(acbo1.getFloorNm());
        // 監視装置名称（共通）
        detailRowData1.add(moniEqu0);
        // 監視装置名称（個別）
        detailRowData1.add(acbo1.getMonitorEquipNm2());
        // 号器
        String strGoki = "";
        if (!moniEqu0.equals(PaddingCharConstants.DOUBLE_HYPHEN) && !moniEqu0.equals(RES_OPC)) {
            if (acbo1.getNum() == NullValueConstants.INT_NULL) {
                strGoki = StringUtil.leftPadding("", PaddingCharConstants.SINGLE_QUEST, 4);
            } else {
                strGoki = Integer.toString(acbo1.getNum());
            }
        }
        detailRowData1.add(strGoki);
        // 資産管理会社（設備）
        detailRowData1.add(acbo1.getAsstManageNmEquip());
        detailRowData1.add("");
        detailRowData1.add("");
        detailRowData1.add("");
        detailRowData1.add("");
        detailRowData1.add("");
        cellRowData.add(detailRowData1);

        // 一行目 区間情報(至)
        ArrayList detailRowData2 = new ArrayList();
        // ヘッダ"至"を加える
        detailRowData2.add(TABLE_ROW_HEDAER_ITA);
        // ビルランクとビル名称を結合して表示
        detailRowData2.add(acbo2.getBilRank());
        detailRowData2.add(acbo2.getBilNm());
        // 資産管理会社名称（ビル)
        detailRowData2.add(acbo2.getAsstManageNmBill());
        // 設置フロア名称
        detailRowData2.add(acbo2.getFloorNm());
        // 監視装置名称（共有)
        detailRowData2.add(acbo2.getMonitorEquipNm1());
        // 監視装置名称（個別）
        detailRowData2.add(acbo2.getMonitorEquipNm2());
        // 号器
        String strGoki2 = "";
        if (acbo2.getNum() == NullValueConstants.INT_NULL) {
            strGoki2 = StringUtil.leftPadding("", PaddingCharConstants.SINGLE_QUEST, 4);
        } else {
            strGoki2 = Integer.toString(acbo2.getNum());
        }
        detailRowData2.add(strGoki2);
        // 資産管理会社（設備）
        detailRowData2.add(acbo2.getAsstManageNmEquip());
        // ボディ部にあわせて空文字を追加
        detailRowData2.add("");
        detailRowData2.add("");
        detailRowData2.add("");
        detailRowData2.add("");
        detailRowData2.add("");
        cellRowData.add(detailRowData2);

        return cellRowData;
    }

    /**
     * <p>[概 要] 対象設備一覧CSVデータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対象設備一覧CSVデータ
     */
    private ArrayList createEquipCSVData() {
        ArrayList resRowData = new ArrayList();

        // メッセージデータオブジェクトから値を取り出す
        AccomInfoDetailRsltMsgBO rsbo = (AccomInfoDetailRsltMsgBO)acRslt;

        // 対象設備一覧
        List accomList = rsbo.getArrayAccomInfoRsltBody();
        if (accomList == null) {
            return null;
        }

        // 対象設備一覧件数
        int listCnt = accomList.size();

        // CSVデータを作成
        for (int i = 0; i < listCnt; i++) {
            AccomInfoDetailBO listBo = (AccomInfoDetailBO)accomList.get(i);
            ArrayList detailList = editEquipCSVData(listBo);
            resRowData.add(detailList);
        }

        return resRowData;
    }

    /**
     * <p>[概 要] 対象設備一覧のデータを編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対象設備一覧
     * @param acList 収容情報詳細
     */
    private ArrayList editEquipCSVData(AccomInfoDetailBO acList) {
        // 対象設備一覧データ
        ArrayList detailRowData1 = new ArrayList();

        // ビルランク
        detailRowData1.add(acList.getBilRank());
        // ビル名称
        detailRowData1.add(acList.getBilNm());
        // 資産管理会社名(ビル)
        detailRowData1.add(acList.getAsstManageNmBill());
        // 設置フロア名称
        detailRowData1.add(acList.getFloorNm());
        // 監視装置名称（共有)
        detailRowData1.add(acList.getMonitorEquipNm1());
        // 監視装置名称(個別)
        detailRowData1.add(acList.getMonitorEquipNm2());
        // 号器
        String strGoki = "";
        if (acList.getNum() == NullValueConstants.INT_NULL) {
            strGoki = StringUtil.leftPadding(
                              PaddingCharConstants.SINGLE_QUEST,
                              PaddingCharConstants.SINGLE_QUEST,
                              4);
        } else {
            strGoki = Integer.toString(acList.getNum());
        }
        detailRowData1.add(strGoki);
        // 資産管理会社（設備）
        detailRowData1.add(acList.getAsstManageNmEquip());
        // ビルランク
        detailRowData1.add(acList.getBilRankBkup());
        // ビル名称
        detailRowData1.add(acList.getBilNmBkup());
        // Ｂ系装置 フロア名称
        detailRowData1.add(acList.getFloorNmBkup());
        // Ｂ系装置 監視装置名称(共有)
        detailRowData1.add(acList.getMonitorEquipNm1Bkup());
        // Ｂ系装置 監視装置名称(個別)
        detailRowData1.add(acList.getMonitorEquipNm2Bkup());

        // Ｂ系装置 ビルランクとビル名称を結合してＢ系装置 号器の判定用の値を作成
        StringBuffer sbBkup = new StringBuffer();
        // ビルランク＋ビル名称
        sbBkup.append(acList.getBilRankBkup());
        sbBkup.append(acList.getBilNmBkup());
        // Ｂ系装置 号器
        String strGokiBkup = "";
        if (acList.getNumBkup() == NullValueConstants.INT_NULL) {
            strGokiBkup = StringUtil.leftPadding(
                    PaddingCharConstants.SINGLE_QUEST,
                    PaddingCharConstants.SINGLE_QUEST,
                    4);
        } else if (AccomInfoDetailBO.TBSE_B.equals(sbBkup.toString())
                || PaddingCharConstants.DOUBLE_HYPHEN.equals(sbBkup.toString())
                || "".equals(sbBkup.toString())) {
            // Ｂ系装置がTBSE-B
            // Ｂ系装置がTBSE-Bでもなく、登録もされていない場合
            // Ｂ系装置 ビルランク＋ビル名称が空の場合
            // Ｂ系装置 号器を空文字に設定
            strGokiBkup = "";
        } else {
            String moniEquBkupWk = Integer.toString(acList.getNumBkup());
            strGokiBkup = StringUtil.leftPadding(moniEquBkupWk, PaddingCharConstants.PADDING_CHAR, 4);
        }
        detailRowData1.add(strGokiBkup);

        return detailRowData1;

    }

    /**
     * <p>[概 要] 区間情報データを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 区間情報データ
     */
    private ArrayList createSectData() {
        ArrayList cellRowData = new ArrayList();
        // メッセージデータオブジェクトから値を取り出す
        AccomInfoDetailRsltMsgBO accomInfoRslt = (AccomInfoDetailRsltMsgBO)acRslt;
        if (accomInfoRslt == null) {
            return null;
        }

        // 区間情報取得
        AccomInfoDetailBO acSetBo = accomInfoRslt.getAcInfoRsltHeaderBOhere();
        // メッセージデータオブジェクトがnullの場合は設定値無し
        if (acSetBo == null) {
            return null;
        }

        AccomInfoDetailRsltMsgBO rsbo = (AccomInfoDetailRsltMsgBO)acRslt;
        // 区間情報(自)
        AccomInfoDetailBO acbo1 = rsbo.getAcInfoRsltHeaderBOhere();
        // 区間情報(至)
        AccomInfoDetailBO acbo2 = rsbo.getAcInfoRsltHeaderBOover();

        // 一行目
        ArrayList detailRowData1 = new ArrayList();
        // ヘッダの分を加える
        detailRowData1.add("");
        // ビルランクとビル名称を結合して表示
        // 設備(ビルランク判定のため、先に取得)
        String moniEqu01 = StringUtil.toEmptyString(acbo1.getMonitorEquipNm1());
        // ビルランク＋ビル名称
        // OPCの場合はビルランクは付加しない
        StringBuffer sbBill = new StringBuffer();
        if (!moniEqu01.equals(RES_OPC)) {
            sbBill.append(acbo1.getBilRank());
        }
        sbBill.append(acbo1.getBilNm());
        detailRowData1.add(sbBill.toString());
        // 設置フロア名称
        detailRowData1.add(acbo1.getFloorNm());
        // 設備
        String moniEqu = StringUtil.rightPadding(moniEqu01, PaddingCharConstants.PADDING_CHAR, 36);
        StringBuffer sbMG = new StringBuffer();
        sbMG.append(moniEqu);
        // 号器
        if (!moniEqu01.equals(PaddingCharConstants.DOUBLE_HYPHEN) && !moniEqu01.equals(RES_OPC)) {
            String strGoki = "";
            if (acbo1.getNum() == NullValueConstants.INT_NULL) {
                strGoki = StringUtil.leftPadding(
                              PaddingCharConstants.SINGLE_QUEST,
                              PaddingCharConstants.SINGLE_QUEST,
                              4);
            } else {
                String strGoki0 = Integer.toString(acbo1.getNum());
                strGoki = StringUtil.leftPadding(strGoki0, PaddingCharConstants.PADDING_CHAR, 4);
            }
            sbMG.append(strGoki);
        }
        detailRowData1.add(sbMG.toString());
        cellRowData.add(detailRowData1);

        // 二行目
        ArrayList detailRowData2 = new ArrayList();
        detailRowData2.add(TABLE_ROW_HEDAER_SELF);
        // 資産管理会社名（ビル）
        StringBuffer asstManageNmBill1 = new StringBuffer();
        if (!moniEqu01.equals(PaddingCharConstants.DOUBLE_HYPHEN) && !moniEqu01.equals(RES_OPC)) {
            asstManageNmBill1.append(
                StringUtil.rightPadding(
                        PaddingCharConstants.PADDING_CHAR,
                        PaddingCharConstants.PADDING_CHAR, 2));
        }
        asstManageNmBill1.append(acbo1.getAsstManageNmBill());
        detailRowData2.add(
                StringUtil.rightPadding(
                        asstManageNmBill1.toString(),
                        PaddingCharConstants.PADDING_CHAR, 40));
        // 空の値(フロア項目欄)
        detailRowData2.add("");
        // 監視装置名称（個別）
        String kanniReKnmWk = StringUtil.rtrim((StringUtil.ltrim(acbo1.getMonitorEquipNm2())));
        detailRowData2.add(StringUtil.rightPadding(kanniReKnmWk, PaddingCharConstants.PADDING_CHAR, 40));
        cellRowData.add(detailRowData2);

        // 三行目
        ArrayList detailRowData3 = new ArrayList();
        // 空の値
        detailRowData3.add("");
        // 空の値
        detailRowData3.add("");
        // 空の値
        detailRowData3.add("");
        // 資産管理会社（設備）
        detailRowData3.add(StringUtil.rightPadding(
                               acbo1.getAsstManageNmEquip(),
                               PaddingCharConstants.PADDING_CHAR,
                               40));
        cellRowData.add(detailRowData3);

        // 四行目
        ArrayList detailRowData4 = new ArrayList();
        // ビルランクとビル名称を結合して表示
        detailRowData4.add("");
        StringBuffer sbBill2 = new StringBuffer();
        sbBill2.append(acbo2.getBilRank());
        sbBill2.append(acbo2.getBilNm());
        detailRowData4.add(sbBill2.toString());
        // 設置フロア名称
        detailRowData4.add(acbo2.getFloorNm());
        // 監視装置名称（共有) + 号器
        // 監視装置名称（共有)
        String moniEqu02 = StringUtil.toEmptyString(acbo2.getMonitorEquipNm1());
        String moniEqu2 = StringUtil.rightPadding(moniEqu02, PaddingCharConstants.PADDING_CHAR, 36);
        StringBuffer sbMG2 = new StringBuffer();
        sbMG2.append(moniEqu2);
        // 号器
        String strGoki2 = "";
        if (acbo2.getNum() == NullValueConstants.INT_NULL) {
            strGoki2 = StringUtil.leftPadding(
                              PaddingCharConstants.SINGLE_QUEST,
                              PaddingCharConstants.SINGLE_QUEST,
                              4);
        } else {
            String strGoki02 = Integer.toString(acbo2.getNum());
            strGoki2 = StringUtil.leftPadding(strGoki02, PaddingCharConstants.PADDING_CHAR, 4);
        }
        sbMG2.append(strGoki2);
        detailRowData4.add(sbMG2.toString());
        cellRowData.add(detailRowData4);

        // 五行目
        ArrayList detailRowData5 = new ArrayList();
        detailRowData5.add(TABLE_ROW_HEDAER_ITA);
        // 資産管理会社名（ビル）
        StringBuffer asstManageNmBill2 = new StringBuffer();
        asstManageNmBill2.append(
            StringUtil.rightPadding(
                    PaddingCharConstants.PADDING_CHAR,
                    PaddingCharConstants.PADDING_CHAR, 2));
        asstManageNmBill2.append(acbo2.getAsstManageNmBill());
        detailRowData5.add(
                StringUtil.rightPadding(
                        asstManageNmBill2.toString(),
                        PaddingCharConstants.PADDING_CHAR, 40));
        // 空の値(フロア項目欄)
        detailRowData5.add("");
        // 監視装置名称（個別）
        String kanniReKnmWk2 = StringUtil.rtrim((StringUtil.ltrim(acbo2.getMonitorEquipNm2())));
        detailRowData5.add(StringUtil.rightPadding(kanniReKnmWk2, PaddingCharConstants.PADDING_CHAR, 40));
        cellRowData.add(detailRowData5);

        // 六行目
        ArrayList detailRowData6 = new ArrayList();
        // 空の値
        detailRowData6.add("");
        // 空の値
        detailRowData6.add("");
        // 空の値
        detailRowData6.add("");
        // 資産管理会社（設備）
        detailRowData6.add(StringUtil.rightPadding(
                               acbo2.getAsstManageNmEquip(),
                               PaddingCharConstants.PADDING_CHAR,
                               40));
        cellRowData.add(detailRowData6);

        return cellRowData;
    }

    /**
     * <p>[概 要] 対象設備一覧を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対象設備一覧
     */
    private ArrayList createEquipData() {
        ArrayList cellRowData = new ArrayList();
        ArrayList resRowData = new ArrayList();

        AccomInfoDetailRsltMsgBO rsbo = (AccomInfoDetailRsltMsgBO)acRslt;
        if (rsbo == null) {
            return null;
        }
        // 対象設備一覧
        List accomList = rsbo.getArrayAccomInfoRsltBody();
        if (accomList == null) {
            return null;
        }
        // 対象設備一覧件数
        int listCnt = accomList.size();

        // 表示データを作成
        for (int i = 0; i < listCnt; i++) {
            AccomInfoDetailBO listBo = (AccomInfoDetailBO)accomList.get(i);
            ArrayList detailList = editEquipData(listBo);
            cellRowData = new ArrayList();
            for (int j = 0; j < 5; j++) {
                cellRowData.add(detailList.get(j));
            }
            resRowData.add(cellRowData);
        }

        return resRowData;
    }

    /**
     * <p>[概 要] 対象設備一覧のデータを編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対象設備一覧
     * @param acList 収容情報詳細
     */
    private ArrayList editEquipData(AccomInfoDetailBO acList) {
        ArrayList cellRowData = new ArrayList();
        // 一行目
        ArrayList detailRowData1 = new ArrayList();

        // ビルランクとビル名称を結合して表示
        StringBuffer sbBill = new StringBuffer();
        // ビルランク＋ビル名称
        sbBill.append(acList.getBilRank());
        sbBill.append(acList.getBilNm());
        detailRowData1.add(sbBill.toString());
        // 設置フロア名称
        detailRowData1.add(acList.getFloorNm());
        // 監視装置名称（共有) + 号器
        // 監視装置名称（共有)
        String moniEqu0 = StringUtil.toEmptyString(acList.getMonitorEquipNm1());
        String moniEqu = StringUtil.rightPadding(moniEqu0, PaddingCharConstants.PADDING_CHAR, 36);
        StringBuffer sbMG = new StringBuffer();
        sbMG.append(moniEqu);
        // 号器
        String strGoki = "";
        if (acList.getNum() == NullValueConstants.INT_NULL) {
            strGoki = StringUtil.leftPadding(
                              PaddingCharConstants.SINGLE_QUEST,
                              PaddingCharConstants.SINGLE_QUEST,
                              4);
        } else {
            String strGoki02 = Integer.toString(acList.getNum());
            strGoki = StringUtil.leftPadding(strGoki02, PaddingCharConstants.PADDING_CHAR, 4);
        }
        sbMG.append(strGoki);
        detailRowData1.add(sbMG.toString());
        // Ｂ系装置 ビルランクとビル名称を結合して表示
        StringBuffer sbBkup = new StringBuffer();
        // ビルランク＋ビル名称
        sbBkup.append(acList.getBilRankBkup());
        sbBkup.append(acList.getBilNmBkup());
        detailRowData1.add(sbBkup.toString());
        cellRowData.add(detailRowData1);

        // 二行目
        ArrayList detailRowData2 = new ArrayList();
        // 資産管理会社名(ビル)
        StringBuffer sbSisnKaiBill = new StringBuffer(
                StringUtil.rightPadding(
                        PaddingCharConstants.PADDING_CHAR,
                        PaddingCharConstants.PADDING_CHAR, 2));
        sbSisnKaiBill.append(acList.getAsstManageNmBill());
        detailRowData2.add(StringUtil.rightPadding(sbSisnKaiBill.toString(), PaddingCharConstants.PADDING_CHAR, 40));
        // 空の値(フロア項目欄)
        detailRowData2.add("");
        // 監視装置名称(個別)
        String strMoniEqu2 = acList.getMonitorEquipNm2();
        detailRowData2.add(
                StringUtil.rightPadding(
                        StringUtil.ltrim(strMoniEqu2),
                        PaddingCharConstants.PADDING_CHAR, 40));
        // Ｂ系装置 フロア名称
        detailRowData2.add(acList.getFloorNmBkup());
        cellRowData.add(detailRowData2);

        // 三行目
        ArrayList detailRowData3 = new ArrayList();
        // 空の値
        detailRowData3.add("");
        // 空の値
        detailRowData3.add("");
        // 資産管理会社（設備）
        String strAsstNmEqu = acList.getAsstManageNmEquip();
        detailRowData3.add(
                StringUtil.rightPadding(
                        StringUtil.ltrim(strAsstNmEqu),
                        PaddingCharConstants.PADDING_CHAR, 40));
        // Ｂ系装置 監視装置名称(共有) + Ｂ系装置号器
        StringBuffer sbMGBkup = new StringBuffer();
        // Ｂ系装置 監視装置名称（共有)
        String moniEquBkupWk = StringUtil.toEmptyString(acList.getMonitorEquipNm1Bkup());
        String moniEquBkup = StringUtil.rightPadding(moniEquBkupWk, PaddingCharConstants.PADDING_CHAR, 36);
        sbMGBkup.append(moniEquBkup);
        // Ｂ系装置 号器
        String strGokiBkup = "";
        if (acList.getNumBkup() == NullValueConstants.INT_NULL) {
            strGokiBkup = StringUtil.leftPadding(
                    PaddingCharConstants.SINGLE_QUEST,
                    PaddingCharConstants.SINGLE_QUEST,
                    4);
        } else if (AccomInfoDetailBO.TBSE_B.equals(sbBkup.toString())
                || PaddingCharConstants.DOUBLE_HYPHEN.equals(sbBkup.toString())
                || "".equals(sbBkup.toString())) {
            // Ｂ系装置がTBSE-B
            // Ｂ系装置がTBSE-Bでもなく、登録もされていない場合
            // Ｂ系装置 ビルランク＋ビル名称が空の場合
            // Ｂ系装置 号器を空文字に設定
            strGokiBkup = "";
        } else {
            moniEquBkupWk = Integer.toString(acList.getNumBkup());
            strGokiBkup = StringUtil.leftPadding(moniEquBkupWk, PaddingCharConstants.PADDING_CHAR, 4);
        }
        sbMGBkup.append(strGokiBkup);
        detailRowData3.add(sbMGBkup.toString());
        cellRowData.add(detailRowData3);

        // 四行目
        ArrayList detailRowData4 = new ArrayList();
        // 空の値
        detailRowData4.add("");
        // 空の値
        detailRowData4.add("");
        // 空の値
        detailRowData4.add("");
        // Ｂ系装置 監視装置名称(個別)
        detailRowData4.add(acList.getMonitorEquipNm2Bkup());
        cellRowData.add(detailRowData4);

        // 色のフラグ格納行
        ArrayList detailRowData5 = new ArrayList();
        detailRowData5.add(Integer.toString(acList.getCellColor()));
        cellRowData.add(detailRowData5);
        cellRowData.add(detailRowData5);

        return cellRowData;

    }

    /**
     * <p>[概 要] 結果電文取得情報の表示処理です。</p>
     * <p>[詳 細] 正常結果の出力が行われます。</p>
     * <p>[備 考] スレッドから呼ばれます。</p>
     * @param rslt 結果電文
     * @exception Exception 例外
     */
    public void executeInfoDisp(ICsMessage rslt) throws Exception {
        try {
            if (MHH.isDebug()) {
                MHH.debug("executeInfoDisp 結果電文取得情報の表示処理：start");
            }
            // メッセージデータオブジェクトから値を取り出す。
            AccomInfoDetailRsltMsgBO acinfoRslt = (AccomInfoDetailRsltMsgBO) rslt;
            if (acinfoRslt != null) {
                if (MHH.isDebug()) {
                    MHH.debug("executeInfoDisp 結果電文取得情報の確認：acinfoRslt NOT NULL.です");
                }
            }
            acRslt = rslt;
            
            // IV-V1-2-1 削除開始
            // 区間情報画面テーブルです。
            // BaseTable newtableSrcListBkup = getSectTableSrcList();
            // tableSrcListSect = newtableSrcListBkup;
            // tableSrcListSectData = getSectTableSrcList();
            // 対象設備一覧画面テーブルです。
            // BaseTable newtableSrcList = getTableSrcList();
            // tableSrcList = newtableSrcList;
            // tableSrcListSect.repaint();
            // tableSrcListSectData.repaint();
            // tableSrcList.repaint();
            // IV-V1-2-1 削除終了
            
            // IV-V1-2-1 追加開始
            BaseTableDataModel tableSrcListSectModel = new BaseTableDataModel();
            BaseTableDataModel tableSrcListModel = new BaseTableDataModel();
            
            tableSrcListSectData = new BaseTable(tableSrcListSectModel, tableSrcListSectColumnWidth);
            tableSrcListData = new BaseTable(tableSrcListModel, tableSrcListColumnWidth);
            
            // データが無いときは何もしない
            ArrayList dataSect = createSectData();
            if (dataSect != null) {
                // 詳細行を設定する
                for (int detailloop = 0; detailloop < dataSect.size(); detailloop += 3) {
                    tableSrcListSectData.addTableRowGroup(makeGroupSect(detailloop, dataSect));
                }
                tableSrcListSectData.setLocation(10, 60 + (SECT_TABLE_COLUMN_HEDAER.length * TABLE_ROW_HEIGHT));
                tableSrcListSectData.setSize(tableSrcListSectHorSize, TABLE_ROW_HEIGHT * 6);
                tableSrcListSectData.addMouseListener(new AccomInfoDetailMouseAdapter());
                
                panelMain.add(tableSrcListSectData);
            }
                     
            
            // データが無いときは何もしない
            ArrayList equipData = createEquipData();
            int tableSrcListDataVerSize = 0;
            if (equipData != null) {
                // 詳細行を設定する
                ArrayList cellRowData = equipData;
                int iSetCnt = cellRowData.size();
                for (int detailloop = 0; detailloop < iSetCnt; detailloop++) {
                    // セルの背景色は判別する
                    tableSrcListData.addTableRowGroup(makeGroup(detailloop, cellRowData.get(detailloop)));
                }
                tableSrcListDataVerSize = (iSetCnt * 4) * TABLE_ROW_HEIGHT > 230 ? 230 : (iSetCnt * 4) * TABLE_ROW_HEIGHT;
                tableSrcListData.setLocation(10, 261 + (SECT_TABLE_COLUMN_HEDAER.length * TABLE_ROW_HEIGHT));
                tableSrcListData.setSize(tableSrcListHorSize, tableSrcListDataVerSize);
                tableSrcListData.setAutoCreateRowSorter(false);
                tableSrcListData.setUpdateSelectionOnSort(false);
                
                tableSrcListData.setRowSelectionAllowed(true);
                tableSrcListData.setColumnSelectionAllowed(false);
                tableSrcListData.addMouseListener(new AccomInfoDetailMouseAdapter());
                tableSrcListData.setSelectionBackground(new Color(255,255,255));
                tableSrcListDataSPane = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED , JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
                tableSrcListDataSPane.setLocation(10, 261 + (SECT_TABLE_COLUMN_HEDAER.length * TABLE_ROW_HEIGHT));
                tableSrcListDataSPane.setSize(tableSrcListHorSize, tableSrcListDataVerSize);
                tableSrcListDataSPane.setAutoscrolls(false);
                
                tableSrcListDataSPane.setViewportView(tableSrcListData);
                tableSrcListDataSPane.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
                tableSrcListDataSPane.setBorder(new LineBorder(Color.BLACK, 0));
                tableSrcListDataSPane.setVisible(true);
                tableSrcListData.repaint();
                panelMain.add(tableSrcListDataSPane, null);
            }
            panelMain.repaint();
            // IV-V1-2-1 追加終了
            
            
            
            // IV-V1-2-1 変更行
            // if (tableSrcListSect == null) {
            if (tableSrcListSectData == null) { 
                // 各ボタン非活性
                buttonOutPut.setEnabled(false);
                buttonCommSttn.setEnabled(false);
                throw new Exception("区間情報画面テーブルエラー");
            } else {
                // ボタン活性化
                buttonOutPut.setEnabled(true);
                if (acinfoRslt.isCommBtnFlag()) {
                    // 通信状況確認ボタンフラグがtrueならばボタンを活性化
                    buttonCommSttn.setEnabled(true);
                    // tracerouteのために値を設定
                    conIpAd = acinfoRslt.getIpAddress();
                    // 通信状況確認ボタンのタブ移動設定
                    bOpcFlag = true;
                    // フォーカスオーダーの設定
                    setFocusOrder();
                }
            }

            AccomInfoDetailBO infoBO = acinfoRslt.getAcInfoRsltHeaderBOover();
            // 号器の設定
            String goki = null;
            if (infoBO.getNum() == NullValueConstants.INT_NULL) {
                StringUtil.rightPadding("",
                        PaddingCharConstants.SINGLE_QUEST,
                        4);
            } else {
                goki = StringUtil.leftPadding(
                        (new Integer(infoBO.getNum())).toString(),
                        PaddingCharConstants.PADDING_CHAR, 4);
            }

            // 監視装置名称（個別)の設定
            StringBuffer sbEquipNm2 = new StringBuffer();
            sbEquipNm2.append("");
            if (!infoBO.getMonitorEquipNm2().equals(PaddingCharConstants.DOUBLE_HYPHEN)) {
                // 全角マイナスでなければ設定
                sbEquipNm2.append(infoBO.getMonitorEquipNm2());
                sbEquipNm2.append(PaddingCharConstants.DOUBLE_PADDING_CHAR);
            }

            // タイトルの再設定
            StringBuffer sbTitle = new StringBuffer();
            sbTitle.append(FUNCTION_NAME)
                   .append(PaddingCharConstants.DOUBLE_PADDING_CHAR)
                   .append(infoBO.getBilNm())
                   .append(PaddingCharConstants.DOUBLE_PADDING_CHAR)
                   .append(infoBO.getMonitorEquipNm1())
                   .append(PaddingCharConstants.DOUBLE_PADDING_CHAR)
                   .append(sbEquipNm2.toString())
                   .append(goki);
            this.setTitle(sbTitle.toString());

        } catch (Exception e) {
            // 各ボタン非活性
            buttonOutPut.setEnabled(false);
            buttonCommSttn.setEnabled(false);

            if (MHH.isDebug()) {
                MHH.debug(e);
            }
            throw e;
        }
    }
    // IV-V1-2-1 追加開始
    /**
     * <p>[概 要] エラーダイアログを出します。</p>
     * <p>[詳 細] Exceptionを受け取りエラーダイアログを出します。</p>
     * <p>[備 考] タイトルにエラーが起きた時間を出します。</p>
     * <p>[履 歴] 2026/03/02 IV-V1-2-1 追加</p>
     * @param e Exception（エラー）
     */
    private void setErrorMsgDlg(Exception e) {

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
    // IV-V1-2-1 追加終了
    
    // IV-V1-2-1 追加開始
    /**
     * <p>[概 要] 収容情報詳細表示画面のマウスアダプタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
     * <p>[履 歴] 2026/03/02 IV-V1-2-1 追加</p>
     */
    private class AccomInfoDetailMouseAdapter extends MouseAdapter { 

        /**
         * <p>[概 要] コンポーネント上でマウスがクリックされると呼び出されます。</p>
         * <p>[詳 細] マウスのクリックされたX,Y座標から
         *            テーブルのセルの行インデックス、列インデックスを取得し、
         *        選択行を決定します。</p>
         * <p>[備 考] 選択行を決定し、MaMaskTableRowGroupクラスを呼び出します。</p>
         * 
         * @param event マウスイベント
         */
        public void mouseClicked(MouseEvent event) {
            // 右クリックされたとき
            try {
                // II-V1-4 変更行
                if(event.getButton() == MouseEvent.BUTTON1) {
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
                        IBaseTableRow tableRowGroup = tableDataModel1.getTableRowView(cpRow);

                        // 行が所属する行グループを取得
                        IBaseTableRowGroup group1 = tableRowGroup.getTableRowGroup();
                        
                        // IV-V1-2-1 課題９番対応中
                        if (group1 != null && !group1.isSelected()) {
                            table.setSelection(group1);
                        }
                    }
                    // カーソルが変更されていなければ処理しない
                    if (table.getCursor().getType() != Cursor.HAND_CURSOR) {
                        return;
                    }
                }
            } catch (Exception e) {
                setErrorMsgDlg(e);
            }
        }
    }
    // IV-V1-2-1 追加終了
}


/*
 * $Log: AccomInfoDetailCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

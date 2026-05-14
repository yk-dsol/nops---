package jp.co.ntt_f.ops.client.support.eventhistory.eventhistorydisp.eventhistorydisp;

//IV-V1-2-1 追加開始
import java.awt.Color;
import java.awt.Point;
//IV-V1-2-1 追加終了
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
//IV-V1-2-1 追加開始
import java.awt.event.MouseEvent;
import java.awt.event.MouseAdapter;
//IV-V1-2-1 追加終了
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
// IV-V1-2-1 削除行
//import java.util.Iterator;
import java.util.List;

import javax.swing.BorderFactory;
//IV-V1-2-1 追加開始
import javax.swing.JScrollPane;
import javax.swing.JViewport;
import javax.swing.ListSelectionModel;
//IV-V1-2-1 追加終了
import javax.swing.SwingUtilities;
//IV-V1-2-1 追加開始
import javax.swing.border.BevelBorder;
import javax.swing.border.LineBorder;
//IV-V1-2-1 追加終了

import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.control.ICsMessageListener;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.IParentFrameIconifiedControl;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.adapter.ContentPaneComponentAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
//IV-V1-2-1 修正行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
//IV-V1-2-1 削除開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableCellInfo;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRowGroup;
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroup;
//IV-V1-2-1 削除終了
//IV-V1-2-1 追加開始
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableDataModel;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.MyBevelBorder;
//IV-V1-2-1 追加終了
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
//IV-V1-2-1 追加開始
import jp.co.ntt_f.ops.client.base.util.GraphicsUtil;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
//IV-V1-2-1 追加終了
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
// IV-V1-2-1 削除開始
//import jp.co.ntt_f.ops.client.common.transitioncontrol.AlreadyCreatedException;
//import jp.co.ntt_f.ops.client.common.transitioncontrol.FrameFactory;
//import jp.co.ntt_f.ops.client.common.transitioncontrol.TransitionException;
// IV-V1-2-1 削除終了
import jp.co.ntt_f.ops.client.operation.equipinfoget.checkinfodisp.checkinfodisp.CheckInfoDispCL;
import jp.co.ntt_f.ops.client.operation.equipinfoget.checkinfodisp.checkinfodisp.CheckInfoDispCP;
import jp.co.ntt_f.ops.client.support.base.AbstractSupportFrame;
import jp.co.ntt_f.ops.client.support.common.IMessageReceiver;
import jp.co.ntt_f.ops.client.support.common.IMsgDialogCallBack;
import jp.co.ntt_f.ops.client.support.common.IParameterReceiver;
import jp.co.ntt_f.ops.client.support.common.SComEventThread;
// IV-V1-2-1 削除開始
//import jp.co.ntt_f.ops.client.support.contact.contactlist.contactlist.ContactListCL;
//import jp.co.ntt_f.ops.client.support.contact.contactlist.contactlist.ContactListCP;
// IV-V1-2-1 削除終了
import jp.co.ntt_f.ops.client.support.eventhistory.common.EventHistoryComProcess;
import jp.co.ntt_f.ops.client.support.eventhistory.common.EventHistoryDispFormat;
import jp.co.ntt_f.ops.client.support.eventhistory.common.SupportHistoryAddEdit;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch.EventHistoryFileOutput;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchCL;
import jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfo.SupportInfoCL;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoDtSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorydisp.eventhistorydisp.SupportInfoEntryChgBO;
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchDataBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

//IV-V1-2-1 削除開始
//import com.klg.jclass.table.JCCellBorder;
//import com.klg.jclass.table.JCCellRange;
//import com.klg.jclass.table.JCSelectAdapter;
//import com.klg.jclass.table.JCSelectEvent;
//import com.klg.jclass.table.JCTableEnum;
//IV-V1-2-1 削除終了

/**
 * <p>[概 要] イベント履歴情報表示画面（発生・復旧ペア）です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
 * <p>[履 歴] 2007/01/11 v2_2-33 新規。
 *            2007/03/21 CW22-0195SI 対応。
 *            2026/03/18 IV-V1-2-1 対応。</p>
 * <p>Copyright(c) 2007,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/11 松島 寿 初版
 * @author 2007/03/21 松島 寿 CW22-0195SI 対応
 * @author 2026/03/18 竹村 昇丸 IV-V1-2-1 変更
 */
public class EventHistoryDispPairCL extends AbstractSupportFrame
        implements ICsMessageListener, IParameterReceiver, IMessageReceiver,
                    IMsgDialogCallBack, IParentFrameIconifiedControl {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EventHistoryDispPairCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 機能IDにイベント履歴情報表示画面の画面IDを設定します。
     */
    private static final String FUNCTION_ID = "H010200";

    /**
     * 機能名にEventHistoryDispAlarmCLの画面名を設定します。
     */
    private static final String FUNCTION_NAME = "イベント履歴情報表示画面（発生・復旧ペア）";

    /**
     * 機能名にEventHistoryDispAlarmCLの画面名を設定します。
     */
    private static final String TITLE = "イベント履歴情報表示";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(EventHistoryDispPairCL.class);

    /**
     * コンテントペインです。
     */
    private BasePanel jContentPane = null;

    /**
     * 再検索ボタンです。
     */
    private BaseButton searchButton = null;
    // IV-V1-2-1 削除開始
    ///**
    // * 連絡・配信ボタンです。
    // */
    //private BaseButton reportButton = null;
    // IV-V1-2-1 削除終了
    /**
     * ファイル出力ボタンです。
     */
    private BaseButton outputButton = null;

    /**
     * 対応発行/対応履歴追加ボタンです。
     */
    private BaseButton supportButton = null;

    /**
     * 閉じるボタンです。
     */
    private BaseButton closeButton = null;

    /**
     * 行が選択されていない場合のメッセージＩＤです。
     */
    private static final String ERROR_SELECT_ROWS = "CH00005";

    /**
     * 登録処理結果のメッセージＩＤです。
     */
    private static final String RESULT_MESSAGE = "CH00006";

    /**
     * ファイル出力が失敗した場合のメッセージＩＤです。
     */
    private static final String ERROR_CSV_OUT = "CZ00112";

    /**
     * 選択数上限値エラーのメッセージＩＤです。
     */
    private static final String SELECT_UPPER_LIMIT_ERROR = "CH00010";

    /**
     * 東西OPC識別CD不正エラーのメッセージＩＤです。
     */
    private static final String OPC_SBT_CD_ERROR = "CH00011";

    /**
     * ダイアログです。
     */
    private BaseDialog dialog = null;

    /**
     * イベント履歴情報表示テーブルです。
     */
    private BaseTable tableEventHistoryDisp = null;

    /**
     * イベント履歴情報表示バッファテーブルです。
     */
    private BaseTable bufferTableEventHistoryDisp = null;

    /**
     * テーブルカラムヘッダのデータです。
     */
    private static final String[][] TABLE_COLUMN_HEDAER = {
            //IV-V1-2-1 修正開始
            //{"発生日時", "復旧日時", "エリア", "ビル",
            //    "設備・号器" + ClientUtil.LINE_SEPARATOR + "設備資産管理会社",
            //    "設備" + ClientUtil.LINE_SEPARATOR + "状態", "警報種別",
            //    "診断" + ClientUtil.LINE_SEPARATOR + "情報"},
            {"発生日時", "復旧日時", "エリア", "ビル", "設備・号器", "設備", "警報種別", "診断"},
            //{"", "", "県域", "フロア", "", "", "警報内容", ""},
            {"", "", "県域", "フロア", "設備資産管理会社", "状態", "警報内容", "情報"},
            //IV-V1-2-1 修正終了
            {"", "", "サービスセンタ", "ＲＥ状態", "", "", "対応分類", ""}
    };

    /**
     * テーブルカラムの幅です。
     */
    private static final int[] COLUMN_WIDTH = {78, 78, 128, 165, 248, 45, 190, 40};

    /**
     * テーブルカラムデータデータです。
     */
    private ArrayList tableColumnDataList = null;

    /**
     * テーブルカラムヘッダの数です。
     */
    private static final int TABLE_COLUMN_SIZE = TABLE_COLUMN_HEDAER[0].length;

    /**
     * 表示可能最大行数です。
     */
    private static final int MAX_TABLE_ROW  = 22;

    /**
     * データ追加時の改行数です。
     */
    private static final int INCREMENT_GAP = 1;

    /**
     * １行の高さ(ヘッダ）です。
     */
    private static final int ROW_HEIGHT_HEADER = 21;

    /**
     * 親画面です。
     */
      private AbstractFrame parentFrame = null;

    /**
     * 前画面からのパラメータです。
     */
    private EventHistoryDispCP cp = null;

    /**
     * イベント履歴データ格納用リストです。
     * BOが格納されます。
     */
    private ArrayList evnetHistoryDataList = null;

    /**
     * 発生日時の列インデックスです。
     */
    private static final int COL_HA_DT = 0;

    /**
     * 復旧日時の列インデックスです。
     */
    private static final int COL_HU_DT = 1;

    /**
     * エリアの列インデックスです。
     */
    private static final int COL_AREA = 2;

    /**
     * ビルの列インデックスです。
     */
    private static final int COL_BILL = 3;

    /**
     * 設備・号器の列インデックスです。
     */
    private static final int COL_SETSUBI_GOKI = 4;

    /**
     * 設備状態の列インデックスです。
     */
    private static final int COL_SETSUBI_JOTAI = 5;

    /**
     * 警報種別の列インデックスです。
     */
    private static final int COL_KEIHO_SHUBETSU = 6;

    /**
     * 診断情報の列インデックスです。
     */
    // CW22-0195SI 変更行
    // private static final int COL_SINDAN_JOHO = 7;
    protected static final int COL_SINDAN_JOHO = 7;

    // 行の定数です。
    /**
     * １行目のインデックスです。
     */
    private static final int ROW_0 = 0;

    /**
     * ２行目のインデックスです。
     */
    private static final int ROW_1 = 1;

    /**
     * ３行目のインデックスです。
     */
    private static final int ROW_2 = 2;

    /**
     * デフォルトの行数です。
     */
    private static final int DEF_MAX_ROW = 3;

    // 詳細情報表示用変数です。

    /**
     * 定数「-（半角）」です。
     */
    private static final String STR_NULL_HALF = "-";

    /**
     * 定数「－（全角）」です。
     */
    private static final String STR_NULL = "－";

    /**
     * CSV処理区分の警報です。
     */
    private static final int CSV_SYORI_PAIR = 3;

    /**
     * ウィンドウサイズ幅です。
     */
    private static final int WINDOW_SIZE_W = 1020;

    /**
     * 選択できる上限値(デフォルト値:500)です。
     */
    private static int selectUpperLimit = 500;

    /**
     * 前画面を消すかどうかのフラグです。
     */
    private boolean parentFrameDelFlg = true;

    /**
     * ダイアログ表示フラグです。
     */
    protected boolean dialogShowFlag = false;

    /**
     * ダイアログです。
     */
    protected BaseDialog theDialog = null;

    //IV-V1-2-1 追加開始
    /**
     * テーブル用スクロールペインです。
     */
    private JScrollPane sPane;
    
    /**
     * テーブルヘッダです。
     */
    private BaseTable headerTable = null;

    /**
     * 行列の境界値です。
     */
    private static final int ROW_COLUMN_ERROR = -999;
    //IV-V1-2-1 追加終了

    // CW22-0195SI 追加開始
    /**
     * マウスモーションアダプタです。
     */
    private EventHistoryMouseMotionAdapter mouseMotionAdapter = new EventHistoryMouseMotionAdapter();
    // CW22-0195SI 追加終了

    /**
     * <p>[概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) { }

    /**
     * <p>[概 要] 画面間パラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame 親画面
     * @param newParameter 画面間パラメータ
     */
    public void receiveParameter(AbstractFrame newParentFrame,
              Object newParameter) {
        // 画面間パラメータを格納します。
        parentFrame = newParentFrame;
        // 親画面を使用不可にします。
        parentFrame.setEnabled(false);
        // フレームを取得する以外は同様の処理です。
        receiveParameter(newParameter);
      }

    /**
     * <p>[概 要] 画面間パラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParameter 画面間パラメータ
     */
    public void receiveParameter(Object newParameter) {

        cp = (EventHistoryDispCP)newParameter;
        // テーブルの選択方法、表示を設定します
        setEventTableSelectionPolicy();
        // ボタンの活性／非活性
        if (cp.getGamenFlg() == EventHistoryDispCP.GAMEN_FLG_BASIC
                || cp.getGamenFlg() == EventHistoryDispCP.GAMEN_FLG_HISTORY) {
            //IV-V1-2-1 削除行
            //getReportButton().setEnabled(false);
            getOutputButton().setEnabled(false);
        } else {
            //IV-V1-2-1 削除行
            //getReportButton().setEnabled(true);
            getOutputButton().setEnabled(true);
        }

        // イベント履歴情報表示テーブルの更新を非同期で行う為のスレッドを生成
        EventHistoryDispTableUpdThread thread = new EventHistoryDispTableUpdThread(this);
        thread.setPriority(4);
        // イベント履歴情報表示テーブルの更新を非同期で行う為のスレッドを開始
        thread.start();
      }

    /**
     * <p>[概 要] 画面終了時に呼ばれます。</p>
     * <p>[詳 細] 画面終了処理の前に、画面生成時に登録した CS 間メッセージのリスナーを削除します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {

        if (parentFrame != null && parentFrameDelFlg) {
            // 閉じる時
            // 親画面を消します。
            parentFrame.setVisible(false);
            parentFrame.closeActionPerformed();
        } else {
            // 再検索時
            // 検索条件設定画面のロックを解除
            parentFrame.setEnabled(true);
            parentFrame.toFront();
            this.toBack();

            ((EventHistorySrchCL)parentFrame).releaseDispCL(EventHistorySrchDataBO.LIST_PTN_PAIR);
        }
        // フレームを破棄
        dispose();
    }

    /**
     * <p>[概要]サーバからのメッセージ受信通知を受けます。</p>
     * <p>[詳細]特にありません。</p>
     * <p>[備考]特にありません。</p>
     * @param message メッセージ受信通知
     */
    public void csMessageArrived(ICsMessage message) { }

    /**
     * <p>[概 要] サーバからのレスポンスメッセージを受信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message レスポンスメッセージ
     */
    public void receiveMessage(ICsMessage message) {
        // 登録処理が正常に行われた場合、メッセージを表示します。
        if (message.isProcessResultNormal()) {
            SupportInfoEntryChgBO res = (SupportInfoEntryChgBO)message;
            String successCount = String.valueOf(res.getSuccessCount());
            String failureCount = String.valueOf(res.getFailureCount());
            errorDialog(RESULT_MESSAGE, new String[]{successCount, failureCount});

            // 対応情報詳細画面の再表示
            if (parentFrame instanceof EventHistorySrchCL) {
                if (((EventHistorySrchCL) parentFrame).getParentFrame() instanceof SupportInfoCL) {
                    ((SupportInfoCL) ((EventHistorySrchCL) parentFrame).getParentFrame()).doRefreshAction(false);
                }
            }
        }
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EventHistoryDispPairCL() {
        //IV-V1-2-1 修正行
          //super(true, true, WINDOW_SIZE_W);
          super(true, true, WINDOW_SIZE_W + GraphicsUtil.WINDOW_MARGIN_LEFT + GraphicsUtil.WINDOW_MARGIN_RIGHT);
          initialize();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param i 引数
     */
    public EventHistoryDispPairCL(int i) {
        //IV-V1-2-1 修正行
          //super(true, true, WINDOW_SIZE_W);
          super(true, true, WINDOW_SIZE_W + GraphicsUtil.WINDOW_MARGIN_LEFT + GraphicsUtil.WINDOW_MARGIN_RIGHT);
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {

        // 機能IDを設定します。
        this.setFunctionId(FUNCTION_ID);
        // タイトルを設定します。
        this.setTitle(TITLE);
        // 実行時及び本番環境ではコメントアウト(VisualEditor編集用)
        //this.setBounds(0, 0, 1024, 690);
        // 実行時及び本番環境ではコメント解除(実行時及び本番環境用)
        //IV-V1-2-1 修正行
        //this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, WINDOW_SIZE_W, 469));
        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, WINDOW_SIZE_W + GraphicsUtil.WINDOW_MARGIN_LEFT
             + GraphicsUtil.WINDOW_MARGIN_RIGHT, 469 + GraphicsUtil.WINDOW_MARGIN_TOP + GraphicsUtil.WINDOW_MARGIN_BOTTOM));
        // CS間メッセージのリスナーを登録します。
//        SupportCsMessageDispatcher.getInstance().addCsMessageListener(this);

        this.setContentPane(getJContentPane());
        // フォーカストラヴァーサルポリシーを生成します。
        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();

        // フォーカスオーダーを設定
        order.addOrderComponent(searchButton);
        //IV-V1-2-1 削除行
        //order.addOrderComponent(reportButton);
        order.addOrderComponent(outputButton);
        order.addOrderComponent(supportButton);
        order.addOrderComponent(closeButton);
        this.setFocusTraversalPolicy(order);

        // 対応発行/対応履歴追加ボタン不活性
        supportButton.setEnabled(false);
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
            jContentPane.add(getSearchButton(), null);
            //IV-V1-2-1 削除行
            //jContentPane.add(getReportButton(), null);
            jContentPane.add(getOutputButton(), null);
            jContentPane.add(getSupportButton(), null);
            jContentPane.add(getCloseButton(), null);
            //IV-V1-2-1 削除開始
            //jContentPane.add(getTableEventHistoryDisp(), null);
            //jContentPane.add(getBufferTableEventHistoryDisp(), null);
            //IV-V1-2-1 削除終了

            //IV-V1-2-1 追加開始
            //テーブル用のスクロールペインを生成
            sPane = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS,JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
            sPane.setLocation(12, 77);
            sPane.setSize(990, 503);
            sPane.setViewport(new JViewport());
            sPane.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            sPane.setBorder(new LineBorder(Color.BLACK,0));
            sPane.setVisible(true);

            //ヘッダーテーブル作成
            headerTable = createHeaderTable();
            headerTable.setLocation(12, 12);
            
            //ヘッダーテーブル用のスクロールペインを生成
            JScrollPane sPaneHeader = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_NEVER,JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
            sPaneHeader.setLocation(12, 12);
            sPaneHeader.setSize(990, 65);
            sPaneHeader.setViewportView(headerTable);
            sPaneHeader.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            sPaneHeader.setBorder(new LineBorder(Color.BLACK,0));
            sPaneHeader.setVisible(true);
            jContentPane.add(sPaneHeader,null);

            //テーブルを作成
            getTableEventHistoryDisp();
            getBufferTableEventHistoryDisp();
            jContentPane.add(sPane,null);
            //IV-V1-2-1 追加終了

            // コンテントペインコンポーネントリスナーを生成
            ContentPaneComponentAdapter cpca = new ContentPaneComponentAdapter();
            // 描画する領域の高さを設定
            cpca.setViewHeight(670);
            // ヘッダ区画の高さを設定
            //IV-V1-2-1 修正行
            //cpca.setHeaderHeight(12);
            cpca.setHeaderHeight(77);
            // リサイズコンポネント区画の最低描画の高さを設定
            cpca.setMinimumResizeHeight(128);
            // フッタ区画の高さを設定
            cpca.setFooterHeight(40);
            // リサイズと再配置するコンポーネントを登録
            cpca.addResizeComponent(getTableEventHistoryDisp());
            cpca.addResizeComponent(getBufferTableEventHistoryDisp());
            //IV-V1-2-1 追加行
            cpca.addResizeComponent(sPane);
            // 再配置するコンポーネントを登録(リサイズしない)
            cpca.addRelocationComponent(getSearchButton());
            //IV-V1-2-1 削除行
            //cpca.addRelocationComponent(getReportButton());
            cpca.addRelocationComponent(getOutputButton());
            cpca.addRelocationComponent(getSupportButton());
            cpca.addRelocationComponent(getCloseButton());
            // メインパネルにコンテントペインコンポーネントリスナーを登録
            jContentPane.addComponentListener(cpca);
        }
        return jContentPane;
      }

      /**
       * <p>[概 要] テーブルの選択方法を設定します。</p>
       * <p>[詳 細] 特にありません。</p>
       * <p>[備 考] 特にありません。</p>
       */
      public void setEventTableSelectionPolicy() {
          // 画面フラグ (０：他画面 １：対応基本 ２：対応履歴)により選択行を制御します。
          if (cp.getGamenFlg() == EventHistoryDispCP.GAMEN_FLG_BASIC) {
              // 単行選択を設定します。
              //IV-V1-2-1 修正開始
              //tableEventHistoryDisp.setSelectionPolicy(JCTableEnum.SELECT_SINGLE);
              tableEventHistoryDisp.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
              //bufferTableEventHistoryDisp.setSelectionPolicy(JCTableEnum.SELECT_SINGLE);
              bufferTableEventHistoryDisp.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
              //IV-V1-2-1 修正終了
              // ボタンの文言を設定します。
              supportButton.setText("対応発行");
          } else if (cp.getGamenFlg() == EventHistoryDispCP.GAMEN_FLG_HISTORY) {
              // 複数範囲選択を設定します。
              //IV-V1-2-1 修正開始
              //tableEventHistoryDisp.setSelectionPolicy(JCTableEnum.SELECT_MULTIRANGE);
              tableEventHistoryDisp.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
              //bufferTableEventHistoryDisp.setSelectionPolicy(JCTableEnum.SELECT_MULTIRANGE);
              bufferTableEventHistoryDisp.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
              //IV-V1-2-1 修正終了
              // ボタンの文言を設定します。
              supportButton.setText("対応履歴追加");
          } else {
              // 選択なしを設定します。
              //IV-V1-2-1 修正開始
              //tableEventHistoryDisp.setSelectionPolicy(JCTableEnum.SELECT_NONE);
              tableEventHistoryDisp.setRowSelectionAllowed(false);
              //bufferTableEventHistoryDisp.setSelectionPolicy(JCTableEnum.SELECT_NONE);
              bufferTableEventHistoryDisp.setColumnSelectionAllowed(false);
              //IV-V1-2-1 修正終了
              supportButton.setVisible(false);
          }

          if (!supportButton.isVisible()) {
              return;
          }

          // リスナー追加処理
          //IV-V1-2-1 削除開始
          //bufferTableEventHistoryDisp.addSelectListener(new JCSelectAdapter() {
          //    public void select(JCSelectEvent e) {
          //        if (bufferTableEventHistoryDisp.isVisible()) {
                      // 対応発行/対応履歴追加の活性制御をします。
          //            boolean supportBtnFlg = false;
          //            if (e.getAction() == JCSelectEvent.ADD || e.getAction() == JCSelectEvent.EXTEND) {
          //                supportBtnFlg = true;

          //            } else if (e.getAction() == JCSelectEvent.DESELECT) {
          //                List selectRowList = getSelectRow();
          //                if (!selectRowList.isEmpty() && selectRowList.size() > 0) {
          //                    supportBtnFlg = true;
          //                }
          //            }
          //            supportButton.setEnabled(supportBtnFlg);
          //        }
          //    }
          //});
          //IV-V1-2-1 削除終了
      }

      /**
       *      * <p>[概 要] 画面パラメータを画面表示用のListに格納します。</p>
       *      * <p>[詳 細] 特にありません。</p>
       *      * <p>[備 考] 特にありません。</p>
       *      * @return 検索結果をマージソートした結果
       *      */
      public ArrayList setEvnetHistoryDataList() {

          // 警報一時格納用リストです。
          ArrayList tmpKeihoList = new ArrayList();

          // 警報（発生）一時格納用リストです。
          ArrayList outbreakList = null;
          // 警告（復旧）一時格納用リストです。
          ArrayList restorationList = null;
          // 診断情報（親監視装置）一時格納用リストです。
          ArrayList sindanTempList = null;
          // 警報マスク一時格納用リストです。
          ArrayList maskTempList = null;
          // 診断情報（子監視装置）一時格納用リストです。
          ArrayList sindanKoTempList = null;

          // イベント履歴のBOです。
          EventHistorySrchDataBO dataBo = null;

          // 一時格納用リストです。
          ArrayList alDataBoTmp = null;

          // 警報履歴項目です。
          alDataBoTmp = (ArrayList)cp.getEventAlarmHistoryGetList();
          if (alDataBoTmp != null) {
              // 発生警報一時格納用リストです。
              outbreakList = new ArrayList();
              // 復旧警報一時格納用リストです。
              restorationList = new ArrayList();
              // 診断情報一時格納用リストです。
              sindanTempList = new ArrayList();
              // 警報マスク一時格納用リストです。
              maskTempList = null;
              // 診断情報一時格納用リストです。
              sindanKoTempList = null;

              for (int i = 0; i < alDataBoTmp.size(); i++) {

                  // リクエストBOを取得します。
                  dataBo = (EventHistorySrchDataBO)alDataBoTmp.get(i);

                  // イベント履歴大区分に「警報」を設定
                  dataBo.setEventLCd(EventHistorySrchDataBO.L_CD_KEIHO);
                  dataBo.setEventLNm("警報");

                  // ソートキーの設定
                  dataBo.setSortKey(EventHistoryDispFormat.getKeihoSortKey(
                          dataBo.getEventDt(), dataBo.getKeihoId(),
                          EventHistorySrchDataBO.S_KBN_BRN_KEIHOR, dataBo.getHeHuFlg(),
                          EventHistorySrchDataBO.S_KBN_SHINDAN_G, EventHistorySrchDataBO.S_KBN_SOTI_ID,
                          EventHistorySrchDataBO.S_KBN_KOSOTI_ID));

                  // Listに格納します。
                  outbreakList.add(dataBo);
              }
          }

          // 検索結果が存在する場合
          if (outbreakList != null && outbreakList.size() > 0) {

              // 警報のリストを設定
              tmpKeihoList = EventHistoryComProcess.setKeihoList(
                      outbreakList, restorationList, sindanTempList, sindanKoTempList,
                      maskTempList,  EventHistorySrchDataBO.LIST_PTN_PAIR);

              // ソート処理を行います。
              tmpKeihoList = EventHistoryComProcess.sortDataList(tmpKeihoList);

              // 開放
              outbreakList = null;
          }

          return tmpKeihoList;
      }

      /**
       * <p>[概 要] テーブルデータを設定します。</p>
       * <p>[詳 細] 特にありません。</p>
       * <p>[備 考] 特にありません。</p>
       */
      public void setTableData() {

          // イベント履歴データ格納用Listのインスタンスを生成します。
          evnetHistoryDataList = new ArrayList();
          // 画面間パラメータをListに設定します。
          evnetHistoryDataList = setEvnetHistoryDataList();

          // Listが設定されている場合、テーブル表示用のデータに格納します。
          if (evnetHistoryDataList != null) {
              // 詳細情報格納用です。

              // テーブル表示用リストを初期化します。
              tableColumnDataList = new ArrayList();

              // 件数確認用です。
              int rowGrpCount = 0;
              EventHistorySrchDataBO dataBo = null;

              // 件数分テーブル明細データを設定します。
              for (rowGrpCount = 0; rowGrpCount < evnetHistoryDataList.size(); rowGrpCount++) {
                  // イベント履歴の項目を表示します。
                  dataBo = (EventHistorySrchDataBO)evnetHistoryDataList.get(rowGrpCount);

                  // テーブル表示用のリストに格納します。
                  tableColumnDataList.add(getTableData(dataBo, EventHistoryComProcess.getDetails(dataBo)));
              }

              // 件数を表示します。
              if (MHH.isDebug()) {
                  MHH.debug("イベント履歴情報表示（発生・復旧ペア）:件数" + rowGrpCount);
              }
          }
      }

      /**
       * <p>[概 要] テーブルデータ表示用の配列を取得します。</p>
       * <p>[詳 細] 特にありません。</p>
       * <p>[備 考] 特にありません。</p>
       * @param dataBo イベント履歴確認項目を格納したBO
       * @param altDetails 詳細情報
       * @return テーブルデータ表示用の配列
       */
      public String[][] getTableData(EventHistorySrchDataBO dataBo, List altDetails) {
          String[][] tableColumnData = null;

          // 行数を取得します。
          int rowSize = DEF_MAX_ROW;

          // 文字列一時格納用
          String wk1;
          String wk2;

          // テーブル表示用のデータを初期化します。
          tableColumnData = new String[rowSize][TABLE_COLUMN_SIZE];

          // 発生日時を設定
          wk1 = EventHistoryDispFormat.getEventDate(dataBo.getEventDt(), dataBo.getKeihodtSbt());
          wk2 = EventHistoryDispFormat.getEventTime(dataBo.getEventDt(), dataBo.getKeihodtSbt());
          if (dataBo.getKeihodtSbt() == KeihoDtSbtFlgConstants.INIT_INFO) {
              tableColumnData[ROW_0][COL_HA_DT] = wk1.toString();
              tableColumnData[ROW_1][COL_HA_DT] = wk2.toString();
          } else {
              tableColumnData[ROW_0][COL_HA_DT] = " " + wk1.toString();
              tableColumnData[ROW_1][COL_HA_DT] = " " + wk2.toString();
          }

          // 復旧日時を設定
          wk1 = EventHistoryDispFormat.getEventDate(dataBo.getHukuDt(), dataBo.getKeihodtFuSbt());
          wk2 = EventHistoryDispFormat.getEventTime(dataBo.getHukuDt(), dataBo.getKeihodtFuSbt());
          if (dataBo.getKeihodtFuSbt() == KeihoDtSbtFlgConstants.INIT_INFO) {
              tableColumnData[ROW_0][COL_HU_DT] = strNullCheck(wk1.toString());
              tableColumnData[ROW_1][COL_HU_DT] = strNullCheck(wk2.toString());
          } else {
              tableColumnData[ROW_0][COL_HU_DT] = " " + strNullCheck(wk1.toString());
              tableColumnData[ROW_1][COL_HU_DT] = " " + strNullCheck(wk2.toString());
          }

          // エリアを設定
          tableColumnData[ROW_0][COL_AREA] = EventHistoryDispFormat.replaceFull(dataBo.getSitenNm(), 5);
          // 県域を設定
          tableColumnData[ROW_1][COL_AREA] = EventHistoryDispFormat.replaceFull(dataBo.getEigyoNm(), 5);
          // サービスセンタを設定
          tableColumnData[ROW_2][COL_AREA] = EventHistoryDispFormat.replaceFull(dataBo.getScNm(), 10);

          // ビルを設定
          tableColumnData[ROW_0][COL_BILL] =
              EventHistoryDispFormat.getDispBillNm(dataBo.getBlrankNm(), dataBo.getBillNm(), 13);
          // フロアを設定
          tableColumnData[ROW_1][COL_BILL] = EventHistoryDispFormat.replaceFull(dataBo.getFloorNm(), 5);
          // ＲＥ状態を設定
          wk1 = EventHistoryDispFormat.replaceFlg(
                  dataBo.getResikenFlg(), EventHistoryDispFormat.getConstValue(
                          EventHistoryDispFormat.SIKEN_FLG_STR,
                          EventHistoryDispFormat.replaceZero(dataBo.getResikenFlg())), 3);
          tableColumnData[ROW_2][COL_BILL] = strNullCheck(wk1.toString());

          // 設備・号器を設定
          tableColumnData[ROW_0][COL_SETSUBI_GOKI] =
              new StringBuffer(StringUtil.rightPadding(
                      EventHistoryDispFormat.replaceFull(dataBo.getSotNm1(), 15), " ", 30))
                      .append("      ").append(StringUtil.leftPadding(
                              EventHistoryDispFormat.replaceInt(dataBo.getGoki()), " ", 4)).toString();
          tableColumnData[ROW_1][COL_SETSUBI_GOKI] = EventHistoryDispFormat.replaceFull(dataBo.getSotNm2(), 15);
          // 設備資産管理会社を設定
          tableColumnData[ROW_2][COL_SETSUBI_GOKI] = EventHistoryDispFormat.replaceFull(dataBo.getSisnkaiNmSet(), 20);

          // 設備状態を設定
          wk1 = EventHistoryDispFormat.replaceFlg(
                  dataBo.getSinsetuFlg(), EventHistoryDispFormat.getConstValue(
                          EventHistoryDispFormat.SINSETU_FLG_STR,
                          EventHistoryDispFormat.replaceZero(dataBo.getSinsetuFlg())), 3);
          wk2 = EventHistoryDispFormat.replaceFlg(
                  dataBo.getSikenFlg(), EventHistoryDispFormat.getConstValue(
                          EventHistoryDispFormat.SIKEN_FLG_STR,
                          EventHistoryDispFormat.replaceZero(dataBo.getSikenFlg())), 3);
          if (EventHistoryDispFormat.STR_NULL.equals(wk1)) {
              // 新設状態が存在しない場合
              tableColumnData[ROW_0][COL_SETSUBI_JOTAI] = strNullCheck(wk2.toString());
          } else {
              // 新設状態が存在する場合
              tableColumnData[ROW_0][COL_SETSUBI_JOTAI] = wk1.toString();
              tableColumnData[ROW_1][COL_SETSUBI_JOTAI] = strNullCheck(wk2.toString());
          }

          // 警報種別を設定
          tableColumnData[ROW_0][COL_KEIHO_SHUBETSU] = EventHistoryDispFormat.replaceFull(dataBo.getKeihousbtNm(), 10);
          // 警報内容を設定
          String wk4 = EventHistoryDispFormat.replaceFull(dataBo.getKeihouNm(), 5);
          tableColumnData[ROW_1][COL_KEIHO_SHUBETSU] = strNullCheck(wk4.toString());
          // 対応分類を設定
          String wk3 = EventHistoryDispFormat.replaceFull(dataBo.getTaioubunruiNm(), 15);
          tableColumnData[ROW_2][COL_KEIHO_SHUBETSU] = strNullCheck(wk3.toString());

          // 診断情報を設定
          wk1 = EventHistoryDispFormat.checkShindanDisp(dataBo.getShindanG());
          tableColumnData[ROW_0][COL_SINDAN_JOHO] = strNullCheck(wk1.toString());

          return tableColumnData;
      }

      /**
       * <p>[概要] 文字列が"－","-"の場合""を返します。</p>
       * <p>[詳細] 特にありません。</p>
       * <p>[備考] 特にありません。</p>
       * @param str 変換対象文字列
       * @return str 変換後文字列
       */
      private String strNullCheck(String str) {
          if (STR_NULL.equals(str) || STR_NULL_HALF.equals(str)) {
              return "";
          } else {
              return str;
          }
      }

      /**
       * <p>[概 要] 再検索ボタンを返します。</p>
       * <p>[詳 細] 特にありません。</p>
       * <p>[備 考] 特にありません。</p>
       * @return 再検索ボタン
       */
      private BaseButton getSearchButton() {
          if (searchButton == null) {
              searchButton = new BaseButton();
              searchButton.setText("再検索");
              searchButton.setLocation(12, 635);
              searchButton.addActionListener(new ActionListener() {
                  public void actionPerformed(ActionEvent event) {
                      searchButtonActionPerformed();
                  }
              });
          }
          return searchButton;
      }

      /**
       * <p>[概 要] 再検索ボタン押下時の処理です。</p>
       * <p>[詳 細] 特にありません。</p>
       * <p>[備 考] 特にありません。</p>
       */
      private void searchButtonActionPerformed() {
          ClientUtil.setKeepRectangle(FUNCTION_ID, this.getBounds());
          // 親画面を使用可能にします。
          parentFrameDelFlg = false;
          // 画面を終了します。
          closeActionPerformed();
      }

      /**
       * <p>[概 要] 連絡・配信ボタンを返します。</p>
       * <p>[詳 細] 特にありません。</p>
       * <p>[備 考] 特にありません。</p>
       * @return 連絡・配信ボタン
       */
      // IV-V1-2-1 削除開始
      //private BaseButton getReportButton() {
          //if (reportButton == null) {
          //    reportButton = new BaseButton();
          //    reportButton.setText("連絡・配信");
          //    reportButton.setLocation(125, 635);
          //    reportButton.addActionListener(new ActionListener() {
          //        public void actionPerformed(ActionEvent event) {
          //            reportButtonActionPerformed();
          //        }
          //    });
          //}
          //return reportButton;
      //}
      //IV-V1-2-1 削除終了

      /**
       * <p>[概 要] 連絡・配信ボタン押下時に押されます。</p>
       * <p>[詳 細] 特にありません。</p>
       * <p>[備 考] 特にありません。</p>
       */
      //IV-V1-2-1 削除開始
      //private void reportButtonActionPerformed() {
          // 連絡先一覧画面を呼び出します。
          //ContactListCP clcp = new ContactListCP();
          //ContactListCL frame = null;
          //try {
          //    frame = (ContactListCL)FrameFactory.createOrShow(this, ContactListCL.class, clcp);
          //} catch (AlreadyCreatedException e1) {
              // 他で既に開かれている。
          //    return;
          //} catch (TransitionException e1) {
              // ログ出力、ダイアログ表示は共通部品で実施。
          //    return;
          //}
          //frame.receiveParameter(clcp);
          //frame.setVisible(true);
      //}
      //IV-V1-2-1 削除終了

      /**
       * <p>[概 要] ファイル出力ボタンを返します。</p>
       * <p>[詳 細] 特にありません。</p>
       * <p>[備 考] 特にありません。</p>
       * @return ファイル出力ボタン
       */
      private BaseButton getOutputButton() {
          if (outputButton == null) {
              outputButton = new BaseButton();
              outputButton.setText("ファイル出力");
              //IV-V1-2-1 修正行
              //outputButton.setLocation(238, 635);
              outputButton.setLocation(125, 635);
              outputButton.addActionListener(new ActionListener() {
                  public void actionPerformed(ActionEvent event) {
                      outputCsvHandler(cp, CSV_SYORI_PAIR);
                  }
              });
          }
          return outputButton;
      }

      /**
       * <p>[概 要] 条件に応じてＣＳＶ出力処理を行います。</p>
       * <p>[詳 細] 特にありません。</p>
       * <p>[備 考] 特にありません。</p>
       * @param newCp            メインデータ
       * @param csvflg           CSV処理フラグ
       */
      private void outputCsvHandler(EventHistoryDispCP newCp, int csvflg) {
          try {
              // CSV出力 イベント履歴情報表示画面を行います。
              (new EventHistoryFileOutput()).outputCsv(newCp, this, csvflg);
          } catch (Exception exception) {

              // 処理異常ログを出力
              ErrorLogHelper logHelper = new ErrorLogHelper();
              logHelper.setExecutorName(FUNCTION_NAME);
              logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
              logHelper.setMessageId(ERROR_CSV_OUT);
              logHelper.setException(exception);
              logHelper.writeLog();

              // ダイアログを生成
              dialog = BaseDialog.createDialog(this,
                      FUNCTION_NAME,
                      null,
                      DialogConstants.BUTTON_KIND_OK,
                      DialogConstants.MESSAGE_KIND_ERROR,
                      ERROR_CSV_OUT);
              // ダイアログを表示
              dialog.showDialog();
          }
      }

      /**
       * <p>[概 要] 対応発行/対応履歴追加ボタンを返します。</p>
       * <p>[詳 細] 特にありません。</p>
       * <p>[備 考] 特にありません。</p>
       * @return 対応発行ボタン
       */
      private BaseButton getSupportButton() {
          if (supportButton == null) {
              supportButton = new BaseButton();
              supportButton.setText("対応発行/対応履歴追加");
              //IV-V1-2-1 修正行
              //supportButton.setLocation(351, 635);
              supportButton.setLocation(238, 635);
              supportButton.addActionListener(new ActionListener() {
                  public void actionPerformed(ActionEvent event) {
                      supportButtonActionPerformed();
                  }
              });
          }
          return supportButton;
      }

      /**
       * <p>[概 要] 対応発行/対応履歴追加ボタン押下時に押されます。</p>
       * <p>[詳 細] 特にありません。</p>
       * <p>[備 考] 特にありません。</p>
       */
      private void supportButtonActionPerformed() {
          // 画面フラグ (０：他画面 １：対応基本 ２：対応履歴)により選択行を制御します。
          if (cp.getGamenFlg() == EventHistoryDispCP.GAMEN_FLG_BASIC) {
              // 対応発行の処理です。
              basicButtonActionPerformed();
          } else if (cp.getGamenFlg() == EventHistoryDispCP.GAMEN_FLG_HISTORY) {
              // 対応履歴登録の処理です。
              historyButtonActionPerformed();
          }
      }

      /**
       * <p>[概 要] 対応発行ボタン押下時に押されます。</p>
       * <p>[詳 細] 特にありません。</p>
       * <p>[備 考] 特にありません。</p>
       */
      private void basicButtonActionPerformed() {
          ArrayList selectRowgroupList = null;

          // 選択されている行番号を取得します。
          selectRowgroupList = getSelectRow();
          // 選択されていない場合は、エラーを出力します。
          if (selectRowgroupList == null || selectRowgroupList.size() <= 0) {
              errorDialog(ERROR_SELECT_ROWS);
          } else {

              // 複数選択されることはないので１行目だけ取得します。
              int rowGroupIndex = ((Integer)selectRowgroupList.get(0)).intValue();
              // BOを取得します。
              EventHistorySrchDataBO dataBo = (EventHistorySrchDataBO)evnetHistoryDataList.get(rowGroupIndex);

              int opsSbtCd = dataBo.getOpsSbtCd();
              long keihoId = dataBo.getKeihoId();
              if (keihoId > 0 && cp != null && parentFrame != null) {
                  if (cp.getGamenFlg() ==  EventHistoryDispCP.GAMEN_FLG_BASIC
                          && parentFrame instanceof IAlarmHistorySelCallBack) {
                      // 自画面を非表示
                      this.setVisible(false);
                      // 親画面を使用可能にします。
                      parentFrameDelFlg = false;
                      // コールバック処理を呼出
                      ((IAlarmHistorySelCallBack)parentFrame).alarmHistorySelCallBack(opsSbtCd, keihoId);
                      // 自画面を閉じる
                      closeActionPerformed();
                  }
              }
          }
      }

      /**
       * <p>[概 要] 選択された行番号を取得します。</p>
       * <p>[詳 細] 特にありません。</p>
       * <p>[備 考] 特にありません。</p>
       * @return 選択された行のリスト番号
       */
      private ArrayList getSelectRow() {
          // 可視テーブル
          BaseTable viewTable;
          // 選択された行のリストです。
          ArrayList selectRowgroupList = new ArrayList();

          // イベント履歴情報表示テーブルが可視の場合
          if (tableEventHistoryDisp.isVisible()) {
              viewTable = tableEventHistoryDisp;
          } else {
              viewTable = bufferTableEventHistoryDisp;
          }

          //IV-V1-2-1 修正開始
          //Iterator itr = viewTable.getSelectedTableRowGroup().iterator();
          int[] selectedNum = viewTable.getSelectedRows();
          // 選択されている行を取得します。
          //while (itr.hasNext()) {
          for (int count = 0; selectedNum.length >= count; count++) {
              //EventTableRowGroup group = (EventTableRowGroup)itr.next();
              EventTableRowGroup group 
              = (EventTableRowGroup)viewTable.getSelectedTableRowGroup(selectedNum[count]);
              //IV-V1-2-1 修正終了
              // グループのインデックスを取得します。
              int rowGroupCnt = group.getRowGroupCnt();
              if (MHH.isDebug()) {
                  MHH.debug("選択された行:" + group.getRowGroupCnt());
              }
              // 選択行番号を設定します。
              selectRowgroupList.add(new Integer(rowGroupCnt));
          }

          return selectRowgroupList;
      }

      /**
       * <p>[概 要] 対応履歴登録ボタン押下時に押されます。</p>
       * <p>[詳 細] 特にありません。</p>
       * <p>[備 考] 特にありません。</p>
       */
      private void historyButtonActionPerformed() {
          ArrayList selectRowgroupList = null;

          // 選択されている行番号を取得します。
          selectRowgroupList = getSelectRow();
          // 選択されていない場合は、エラーを出力します。
          if (selectRowgroupList == null || selectRowgroupList.size() <= 0) {
              errorDialog(ERROR_SELECT_ROWS);

          } else if (!checkUpperLimitValue(selectRowgroupList)) {
              String[] limit = {String.valueOf(selectUpperLimit)};
              showLimitErrorDialog(SELECT_UPPER_LIMIT_ERROR, limit);
          } else {
              for (int i = 0; i < selectRowgroupList.size(); i++) {
                  int rowGroupIndex = ((Integer)selectRowgroupList.get(i)).intValue();
                  EventHistorySrchDataBO dataBo = (EventHistorySrchDataBO)evnetHistoryDataList.get(rowGroupIndex);

                  if (MHH.isDebug()) {
                      MHH.debug("前画面OPCFLG[" + cp.getWeOpcFlg() + "]：データOPCFLG[" + dataBo.getOpsSbtCd() + "]");
                  }

                  // 東西OPC識別CDチェック
                  if (cp.getWeOpcFlg() != dataBo.getOpsSbtCd()) {
                      informationDialog(OPC_SBT_CD_ERROR);
                      return;
                  }
              }

              SupportInfoEntryChgBO bo = getSupportInfoEntryChgBO(selectRowgroupList);
              // 激甚フラグチェック
              if (isGekijin(bo.getOpcSbtCd())) {
                  return;
              }

              // サーバ処理実行します。
              SComEventThread thrd =
                  new SComEventThread(this, bo);
              thrd.start();
          }
      }

      /**
       * <p>[概 要] 対応履歴登録のパラメータを設定します。</p>
       * <p>[詳 細] 特にありません。</p>
       * <p>[備 考] 特にありません。</p>
       * @param selectRowgroupList 選択された行番号のリスト
       * @return 対応履歴登録のBO
       */
      private SupportInfoEntryChgBO getSupportInfoEntryChgBO(ArrayList selectRowgroupList) {
          // 対応履歴登録のBOを取得します。
          SupportInfoEntryChgBO chgBo = new SupportInfoEntryChgBO();

          // 対応履歴登録用のBOに値を設定します。
          (new SupportHistoryAddEdit()).setSupportInfoEntryChgBO(selectRowgroupList, evnetHistoryDataList, cp, chgBo);

          // 東西ＯＰＣ区分を設定します。
          chgBo.setOpcSbtCd(cp.getWeOpcFlg());
          // 送信元機能名をセットします。
          chgBo.setSenderFunctionName(FUNCTION_ID);

          return chgBo;
      }

      /**
       * <p>[概 要] 閉じるボタンを返します。</p>
       * <p>[詳 細] 特にありません。</p>
       * <p>[備 考] 特にありません。</p>
       * @return 閉じるボタン
       */
      private BaseButton getCloseButton() {
          if (closeButton == null) {
              closeButton = new BaseButton();
              closeButton.setText("閉じる");
              closeButton.setLocation(880, 635);
              // アクションリスナーに規定アダプターを追加します。
              closeButton.addActionListener(new CloseButtonActionAdapter(this));
          }
          return closeButton;
      }

      /**
       * <p>[概 要] イベント履歴情報表示テーブルのインスタンスを返します。</p>
       * <p>[詳 細] 特にありません。</p>
       * <p>[備 考] 特にありません。</p>
       * @return テーブル
       */
      private BaseTable getTableEventHistoryDisp() {
          if (tableEventHistoryDisp == null) {
              // テーブルを作成します。
              //IV-V1-2-1 修正開始
              //tableEventHistoryDisp = createTable();
              tableEventHistoryDisp = createTable(this);
              // テーブルの位置を設定します。
              //tableEventHistoryDisp.setLocation(12, 12);
              tableEventHistoryDisp.setLocation(12, 77);
              // テーブルの高さを設定します。
              //tableEventHistoryDisp.setSize(991, 610);
              tableEventHistoryDisp.setSize(972, 503);
              tableEventHistoryDisp.setBounds(12, 77, 972, 503);
              //IV-V1-2-1 修正終了
          }
          tableEventHistoryDisp.setVisible(true);
          return tableEventHistoryDisp;
      }

      /**
       * <p>[概 要] イベント履歴情報表示バッファテーブルのインスタンスを返します。</p>
       * <p>[詳 細] 特にありません。</p>
       * <p>[備 考] 特にありません。</p>
       * @return テーブル
       */
      private BaseTable getBufferTableEventHistoryDisp() {
          if (bufferTableEventHistoryDisp == null) {
              // テーブルを作成します。
              //IV-V1-2-1 修正開始
              //bufferTableEventHistoryDisp = createTable();
              bufferTableEventHistoryDisp = createTable(this);
              // テーブルの位置を設定します。
              //bufferTableEventHistoryDisp.setLocation(12, 12);
              bufferTableEventHistoryDisp.setLocation(12, 77);
              // テーブルの高さを設定します。
              //bufferTableEventHistoryDisp.setSize(991, 610);
              bufferTableEventHistoryDisp.setSize(972, 503);
              bufferTableEventHistoryDisp.setBounds(12, 77, 972, 503);
              //IV-V1-2-1 修正終了
          }
          bufferTableEventHistoryDisp.setVisible(false);
          return bufferTableEventHistoryDisp;
      }

      //IV-V1-2-1 追加開始
      /**
       * <p>[概 要] テーブルヘッダを生成して返します。</p>
       * <p>[詳 細] 特にありません。</p>
       * <p>[備 考] 特にありません。</p>
       * @return 生成されたテーブル
       */
      private BaseTable createHeaderTable() {

          // テーブルを生成
          BaseTableDataModel model = new BaseTableDataModel();
          BaseTable table = new BaseTable(model, COLUMN_WIDTH);
          table.setRowHeight(ROW_HEIGHT_HEADER);

          // カラムヘッダーを生成
          IBaseTableRowGroup columnHeader = createColumnHeader();

          // テーブルにカラムヘッダーを設定
          table.setColumnHeader(columnHeader);
          table.setBackground(Color.LIGHT_GRAY);

          return table;
      }
      //IV-V1-2-1 追加終了

      /**
       * <p>[概 要] テーブルを生成して返します。</p>
       * <p>[詳 細] 特にありません。</p>
       * <p>[備 考] 特にありません。</p>
       * @return 生成されたテーブル
       */
      //IV-V1-2-1 修正開始
      //private BaseTable createTable() {
      private BaseTable createTable(EventHistoryDispPairCL newEventHistoryDispPairCL) {
          // テーブルを生成
          //BaseTable table = new BaseTable();
          BaseTableDataModel model = new BaseTableDataModel();
          BaseTable table = new BaseTable(model, COLUMN_WIDTH);

          table.setRowHeight(ROW_HEIGHT_HEADER);
          //IV-V1-2-1 修正終了

          // セルタイプを設定
          //IV-V1-2-1 削除開始
          //table.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());

          // カラムヘッダーを生成
          //IBaseTableRowGroup columnHeader = createColumnHeader();

          // テーブルにカラムヘッダーを設定
          //table.setColumnHeader(columnHeader, COLUMN_WIDTH);

          //table.addSpannedRange(new JCCellRange(ROW_0, COL_HA_DT, ROW_2, COL_HA_DT));
          //table.addSpannedRange(new JCCellRange(ROW_0, COL_HU_DT, ROW_2, COL_HU_DT));
          //table.addSpannedRange(new JCCellRange(ROW_0, COL_SETSUBI_GOKI, ROW_2, COL_SETSUBI_GOKI));
          //table.addSpannedRange(new JCCellRange(ROW_0, COL_SETSUBI_JOTAI, ROW_2, COL_SETSUBI_JOTAI));
          //table.addSpannedRange(new JCCellRange(ROW_0, COL_SINDAN_JOHO, ROW_2, COL_SINDAN_JOHO));
          //IV-V1-2-1 削除終了

          // 枠線
          table.setBorder(BorderFactory.createEtchedBorder());

          // 縦スクロールバーを常時表示する
          //IV-V1-2-1 削除行
          //table.setVertSBDisplay(JCTableEnum.SCROLLBAR_ALWAYS);

          // CW22-0195SI 追加開始
          table.addMouseMotionListener(mouseMotionAdapter);
          //IV-V1-2-1 削除開始
          //table.getVertSB().addMouseMotionListener(mouseMotionAdapter);
          //table.getHorizSB().addMouseMotionListener(mouseMotionAdapter);
          //IV-V1-2-1 削除終了
          // CW22-0195SI 追加終了
          //IV-V1-2-1 追加開始
          // マウスリスナーを登録
          table.addMouseListener(new MouseAdapter() {
              public void mouseClicked(MouseEvent event) {
                  if(event.getButton() == MouseEvent.BUTTON1) {
                      newEventHistoryDispPairCL.mouseLeftClickActnPerformed(event, newEventHistoryDispPairCL);
                  }
              }
          });
          //IV-V1-2-1 追加終了

          return table;
      }

      /**
       * <p>[概 要] カラムヘッダーを生成して返します。</p>
       * <p>[詳 細] 特にありません。</p>
       * <p>[備 考] 特にありません。</p>
       * @return 生成されたカラムヘッダー
       */
      private IBaseTableRowGroup createColumnHeader() {

          // ヘッダ行(複数行のヘッダをグループ化するためにBaseTableRowGroupを用いる)
          BaseTableRowGroup headerGroup = new BaseTableRowGroup(TABLE_COLUMN_SIZE);

          // カウンタ変数
          int i = 0;
          int j = 0;

          // ボーダーサイド。
          //IV-V1-2-1 修正行
          //int cellBorderSide;
          MyBevelBorder cellBorder = null;

          // セルスタイル
          BaseCellStyle cellStyle;

          // データ行
          BaseTableRow tablerow;

          for (i = 0; i < TABLE_COLUMN_HEDAER.length; i++) {

              // カラム数を指定して、行のインスタンスを作成
              tablerow = new BaseTableRow(TABLE_COLUMN_SIZE);
              for (j = 0; j < TABLE_COLUMN_SIZE; j++) {

                  // 高さを決定
                  tablerow.setHeight(ROW_HEIGHT_HEADER);

                  // カラム名称をセット
                  tablerow.setValueAt(TABLE_COLUMN_HEDAER[i][j], j);

                  // セルスタイルを作成し以下設定する。
                  cellStyle = new BaseCellStyle();

                  // カラムのボーダー設定変数を初期化
                  //IV-V1-2-1 削除行
                  //cellBorderSide = 0;

                  // 左右のボーダー有り。
                  //IV-V1-2-1 修正開始
                  //cellBorderSide = JCTableEnum.BORDERSIDE_RIGHT
                  //| JCTableEnum.BORDERSIDE_LEFT;
                  cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, false, true);

                  // 上下のボーダー有り。
                  if (i == ROW_0) {
                      //cellBorderSide = cellBorderSide
                      //| JCTableEnum.BORDERSIDE_TOP;
                      cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, 
                          cellBorder.isLeftDrawFlag(), false, cellBorder.isRightDrawFlag());
                      if (j != COL_AREA && j != COL_BILL && j != COL_KEIHO_SHUBETSU) {
                          //cellBorderSide = cellBorderSide
                          //| JCTableEnum.BORDERSIDE_BOTTOM;
                      }
                  } else if (i == ROW_2) {
                      //if (j == COL_AREA || j == COL_BILL || j == COL_KEIHO_SHUBETSU) {
                        //cellBorderSide = cellBorderSide
                        //        | JCTableEnum.BORDERSIDE_BOTTOM;
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, 
                            cellBorder.isLeftDrawFlag(), true, cellBorder.isRightDrawFlag());
                      //}
                  }

                  // カラムヘッダセルのボーダーサイド設定
                  //cellStyle.setCellBorderSides(cellBorderSide);
                  cellStyle.setBorder(cellBorder);
                  //IV-V1-2-1 修正終了

                  // 水平位置を中央に設定
                  cellStyle.setHorizontalAlignment(BaseLabel.CENTER);

                  // 垂直位置を中央に設定
                  cellStyle.setVerticalAlignment(BaseLabel.CENTER);

                  // セルの編集不可に設定。
                  cellStyle.setEditable(false);

                  // カラムヘッダのボーダーを設定。
                  //IV-V1-2-1 削除行
                  //cellStyle.setCellBorder(new JCCellBorder(JCTableEnum.BORDER_OUT));

                  // スタイルをセット
                  tablerow.setCellStyleAt(cellStyle, j);
              }

              // 作成した行をヘッダーに設定
              headerGroup.addTableRow(tablerow);
          }
          return headerGroup;
      }

      /**
       * <p>[概 要] イベント履歴情報表示テーブルを更新します。</p>
       * <p>[詳 細] 特にありません。</p>
       * <p>[備 考] 特にありません。</p>
       */
      public void updEventHistoryDispTable() {
          // 可視テーブル
          final BaseTable viewTable;
          // バッファテーブル
          final BaseTable bufferTable;

          // 検索したデータを画面に設定します。
          setTableData();

          // イベント履歴情報表示テーブルが可視の場合
          if (tableEventHistoryDisp.isVisible()) {
              viewTable = tableEventHistoryDisp;
              bufferTable = bufferTableEventHistoryDisp;
              //IV-V1-2-1 追加行
              sPane.setViewportView(viewTable);
          } else {
              viewTable = bufferTableEventHistoryDisp;
              bufferTable = tableEventHistoryDisp;
              //IV-V1-2-1 追加行
              sPane.setViewportView(viewTable);
          }

          if (MHH.isDebug()) {
              //IV-V1-2-1 修正行
              //MHH.debug("１行の論理行数[" + bufferTable.getNumRows() + "]");
              MHH.debug("１行の論理行数[" + bufferTable.getRowCount() + "]");
          }

          // メインデータのリストの数だけループ
          int mainMaxSize = tableColumnDataList.size();
          ArrayList tableRows = new ArrayList(mainMaxSize);

          for (int rowGroupCnt = 0; rowGroupCnt < mainMaxSize; rowGroupCnt++) {
              // バッファテーブルに行グループを作成して追加
              tableRows.add(createTableRowGroup(rowGroupCnt));
          }

          bufferTable.addTableRowGroups(tableRows);
          if (MHH.isDebug()) {
              //IV-V1-2-1 修正行
              //MHH.debug("テーブルの論理行数[" + bufferTable.getNumRows() + "]");
              MHH.debug("テーブルの論理行数[" + bufferTable.getRowCount() + "]");
          }

          // AWTイベントディスパッチスレッドで非同期的に実行
          SwingUtilities.invokeLater(new Runnable() {
              public void run() {
                  viewTable.setVisible(false);
                  bufferTable.setVisible(true);
              }
          });
          // 可視テーブルのカラムヘッダー以外の全行を削除
          viewTable.removeAllData();
          // 実行ログ出力
          writeInformationLog("LZ00107", new String[]{"EventHistoryDispPairCL：画面描画"});
      }

      /**
       * <p>[概 要] 行グループを生成して返します。</p>
       * <p>[詳 細] 特にありません。</p>
       * <p>[備 考] 特にありません。</p>
       * @param rowGroupCnt      行数
       * @return 生成された行グループ
       */
      protected BaseTableRowGroup createTableRowGroup(int rowGroupCnt) {
          // カウンタ変数
          int i = 0;
          int j = 0;

          // ボーダーサイド。
          //IV-V1-2-1 修正行
          //int cellBorderSide = 0;
          MyBevelBorder cellBorder = null;
          // セルスタイル
          BaseCellStyle cellStyle = null;
          // 明細行グループ
          EventTableRowGroup rowGroup = null;
          // データ行
          BaseTableRow tablerow = null;

          // テーブル表示用のリストから取得します。
          String[][] tableColumnData = (String[][])tableColumnDataList.get(rowGroupCnt);

          // 明細行グループ
          rowGroup = new EventTableRowGroup(TABLE_COLUMN_SIZE, MAX_TABLE_ROW, INCREMENT_GAP, rowGroupCnt);

          for (i = 0; i < tableColumnData.length; i++) {

              // 3行目以降の場合なら非表示設定
              if (i > ROW_2) {
                  tablerow.setHidden(true);
                  continue;
              }

              // カラム数を指定して、行のインスタンスを作成
              tablerow = new BaseTableRow(TABLE_COLUMN_SIZE);
              for (j = 0; j < TABLE_COLUMN_SIZE; j++) {

                  // 高さを決定
                  tablerow.setHeight(ROW_HEIGHT_HEADER);

                  // セルボタン列の表示制御です。

                  // 診断情報列の表示制御です。
                  if (j == COL_SINDAN_JOHO && i == ROW_0
                          && EventHistoryDispFormat.SINDAN_STR[1].equals(tableColumnData[i][j])) {

                      // 全文表示用のボタンを生成
                      BaseButton buttonRelated = new BaseButton(EventHistoryDispFormat.SINDAN_STR[1]);
                      buttonRelated.setBorder(BorderFactory.createEmptyBorder());
                      buttonRelated.setOpaque(false);
                      // サイズを設定
                      buttonRelated.setSize(30, 20);
                      // ボタン名を設定
                      buttonRelated.setName(Integer.toString(i));

                      // ボタンのアクションを追加
                      buttonRelated.addActionListener(new SindanButtonActionListener(rowGroupCnt));

                      // ボタンをアイテムに設置
                      tablerow.setValueAt(buttonRelated, j);

                      // 上記以外の列の表示
                  } else {
                      tablerow.setValueAt(tableColumnData[i][j], j);
                  }

                  // セルスタイルを作成し以下設定する。
                  cellStyle = new BaseCellStyle();

                  // カラムのボーダー設定変数
                  //IV-V1-2-1 修正開始
                  //cellBorderSide = 0;

                  // 左右のボーダー設定です。
                  //cellBorderSide = JCTableEnum.BORDERSIDE_RIGHT | JCTableEnum.BORDERSIDE_LEFT;
                  cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, false, true);

                  // 上下のボーダー設定です。
                  if (i == ROW_0) {
                      //cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_TOP;
                      cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, 
                          cellBorder.isLeftDrawFlag(), false, cellBorder.isRightDrawFlag());
                  } else if (i == ROW_2) {
                      //cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_BOTTOM;
                    cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, 
                        cellBorder.isLeftDrawFlag(), true, cellBorder.isRightDrawFlag());
                  }

                  // ボーダーサイド設定
                  //cellStyle.setCellBorderSides(cellBorderSide);
                  cellStyle.setBorder(cellBorder);
                  //IV-V1-2-1 修正終了

                  // セルの編集可不可設定
                  cellStyle.setEditable(false);

                  // セル内のレイアウト
                  // 水平位置を左に設定
                  cellStyle.setHorizontalAlignment(BaseLabel.LEFT);

                  // 垂直位置を上に設定
                  cellStyle.setVerticalAlignment(BaseLabel.NORTH);

                  // カラムのボーダーを設定。
                  //IV-V1-2-1 削除行
                  //cellStyle.setCellBorder(new JCCellBorder(JCTableEnum.BORDER_IN));

                  // スタイルをセット
                  tablerow.setCellStyleAt(cellStyle, j);
              }
              // グループに追加します。
              rowGroup.addTableRow(tablerow);
          }

          return rowGroup;
      }

      /**
       * <p>[概 要] Errorダイアログを表示します。</p>
       * <p>[詳 細] 特にありません。</p>
       * <p>[備 考] 特にありません。</p>
       * @param messageId メッセージID
       */
      public void errorDialog(String messageId) {
          // ダイアログを生成します。
          SimpleDateFormat sdf = ClientUtil.SYSTEM_DATE_FORMAT;
          dialog = BaseDialog.createDialog(this, this.getTitle(),
                  sdf.format(new Date()), DialogConstants.BUTTON_KIND_OK,
                  DialogConstants.MESSAGE_KIND_WARNING, messageId);

          // ダイアログを表示します。
          dialog.showDialog();
      }

      /**
       * <p>[概 要] Informationダイアログを表示します。</p>
       * <p>[詳 細] 特にありません。</p>
       * @param messageId メッセージID
       */
      public void informationDialog(String messageId) {
          // ダイアログを生成します。
          SimpleDateFormat sdf = ClientUtil.SYSTEM_DATE_FORMAT;
          dialog = BaseDialog.createDialog(this, this.getTitle(),
                  sdf.format(new Date()), DialogConstants.BUTTON_KIND_OK,
                  DialogConstants.MESSAGE_KIND_INFORMATION, messageId);

          // ダイアログを表示します。
          dialog.showDialog();
      }

      /**
       * <p>[概 要] Errorダイアログを表示します。</p>
       * <p>[詳 細] 特にありません。</p>
       * <p>[備 考] 特にありません。</p>
       * @param messageId メッセージID
       * @param massage メッセージに埋め込む文字列
       */
      public void errorDialog(String messageId, String[] massage) {
          // ダイアログを生成します。
          SimpleDateFormat sdf = ClientUtil.SYSTEM_DATE_FORMAT;
          theDialog = BaseDialog.createDialog(this, this.getTitle(),
                  sdf.format(new Date()), DialogConstants.BUTTON_KIND_OK,
                  DialogConstants.MESSAGE_KIND_INFORMATION, messageId, massage);

          // ダイアログを表示します。
          dialogShowFlag = true;
      }

      /**
       * <p>[概 要] 上限値チェックを行います。</p>
       * <p>[詳 細] 特にありません。</p>
       * <p>[備 考] 特にありません。</p>
       * @param dataList 選択リスト
       * @return チェック結果
       */
      private boolean checkUpperLimitValue(List dataList) {

          int selection = dataList.size();

          // 選択数の上限値を取得
          String str = AdhocConfigMap.get(AdhocConfigMapKeys.SELECT_UPPER_LIMIT_VALUE);
          if (str != null) {
              selectUpperLimit = Integer.parseInt(str);
          }

          if (MHH.isDebug()) {
              MHH.debug("選択数 = " + selection);
              MHH.debug("選択数の上限値 = " + selectUpperLimit);
          }

          // 選択数が上限値を超えた場合
          if (selection > selectUpperLimit) {
              return false;
          }
          return true;
      }

      /**
       * <p>[概 要] 上限値エラーダイアログの表示を行います。</p>
       * <p>[詳 細] 特にありません。</p>
       * <p>[備 考] 特にありません。</p>
       * @param messageId メッセージID
       * @param massage メッセージに埋め込む文字列
       */
      private void showLimitErrorDialog(String messageId, String[] massage) {
          // ダイアログを生成します。
          SimpleDateFormat sdf = ClientUtil.SYSTEM_DATE_FORMAT;

          dialog = BaseDialog.createDialog(this,
                  this.getTitle(),
                  sdf.format(new Date()),
                  DialogConstants.BUTTON_KIND_OK,
                  DialogConstants.MESSAGE_KIND_WARNING,
                  messageId, massage);

          dialog.showDialog();
      }

      /**
       * <p>[概 要] 激甚フラグチェックを行います。</p>
       * <p>[詳 細] 特にありません。</p>
       * <p>[備 考] 特にありません。</p>
       * @param opcSbtCd 東西OPC識別コード
       * @return チェック結果
       */
      private boolean isGekijin(int opcSbtCd) {
          if ((opcSbtCd == OpsSbtCdConstants.EAST
                  && ClientCommonInfo.getInstance().getEastOpcSvreFlag() == GekijinFlgConstants.CHANGE_DELIVERY)
                  || (opcSbtCd == OpsSbtCdConstants.WEST
                          && ClientCommonInfo.getInstance().getWestOpcSvreFlag()
                          == GekijinFlgConstants.CHANGE_DELIVERY)) {
              SimpleDateFormat sdf = ClientUtil.SYSTEM_DATE_FORMAT;
              dialog = BaseDialog.createDialog(this,
                      this.getTitle(),
                      sdf.format(new Date()),
                      DialogConstants.BUTTON_KIND_OK,
                      DialogConstants.MESSAGE_KIND_ERROR,
                      "CZ00116");

              // ダイアログを表示します。
              dialog.showDialog();
              return true;
          }
          return false;
      }

      /**
       * <p>[概 要] 処理完了時のダイアログを返します。</p>
       * <p>[詳 細] 特にありません。</p>
       * <p>[備 考] 特にありません。</p>
       * @return ダイアログ
       */
      public BaseDialog resultDialog() {
          if (dialogShowFlag) {
              dialogShowFlag = false;
              return theDialog;
          }
          dialogShowFlag = false;
          return null;
      }

      /**
       * <p>[概 要] 行グループを拡張したクラスです。</p>
       * <p>[詳 細] 特にありません。</p>
       * <p>[備 考] 特にありません。</p>
       * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
       * <p>[履 歴] 2007/01/11 v2_2-33 新規
       * <p>Copyright(c) 2007,2027 NTT Anode Energy Corporation. All rights reserved.</p>
       * <p>$Revision: 1.1.1.1 $</p>
       * @author 2007/01/11 松島 寿 v2_2-33 新規
       */
      private class EventTableRowGroup extends BaseTableRowGroup {
          /**
           * グループのインデックスです。
           */
          private int rowGroupCnt = 0;

          /**
           * <p>[概 要] コンストラクタです。</p>
           * <p>[詳 細] 特にありません。</p>
           * <p>[備 考] 特にありません。</p>
           * @param columnSize カラムサイズ
           * @param rowCapcety 行の容量
           * @param rowCapcetyIncrement 使いません
           * @param rowGroupCnt 行のインデックスです。
           */
          public EventTableRowGroup(int columnSize, int rowCapcety,
                  int rowCapcetyIncrement, int rowGroupCnt) {
              super(columnSize, rowCapcety, rowCapcetyIncrement);
              // 行のインデックスを設定します。
              this.rowGroupCnt = rowGroupCnt;
          }

          /**
           * <p>[概 要] グループのインデックスを設定します。</p>
           * <p>[詳 細] 特にありません。</p>
           * <p>[備 考] 特にありません。</p>
           * @param newRowGroupCnt グループのインデックス
           */
          // IV-V1-2-1 削除開始
          //public void setRowGroupCnt(int newRowGroupCnt) {
          //    rowGroupCnt = newRowGroupCnt;
          //}
          // IV-V1-2-1 削除終了

          /**
           * <p>[概 要] グループのインデックスを返します。</p>
           * <p>[詳 細] 特にありません。</p>
           * <p>[備 考] 特にありません。</p>
           * @return グループのインデックス
           */
          public int getRowGroupCnt() {
              return rowGroupCnt;
          }

      }

      /**
       * <p>[概 要] 情報ログを出力します。</p>
       * <p>[詳 細] 特にありません。</p>
       * <p>[備 考] 特にありません。</p>
       * @param messageId メッセージ ID
       * @param messageValues メッセージのプレースホルダに設定する文字列
       */
      private void writeInformationLog(String messageId, String[] messageValues) {

          InformationLogHelper logHelper = new InformationLogHelper();

          logHelper.setExecutorName(FUNCTION_NAME);
          logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
          logHelper.setMessageId(messageId);
          logHelper.setMessageValues(messageValues);

          logHelper.writeLog();

      }

      /**
       * <p>[概 要] セルに埋め込むボタンのアクションリスナのクラスです。</p>
       * <p>[詳 細] 診断情報のボタンのリスナークラス。</p>
       * <p>[備 考] 特にありません。</p>
       * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
       * <p>[履 歴] 2007/01/11 v2_2-33 新規
       * <p>Copyright(c) 2007,2027 NTT Anode Energy Corporation. All rights reserved.</p>
       * <p>$Revision: 1.1.1.1 $</p>
       * @author 2007/01/11 松島 寿 v2_2-33 新規
       */
      private class SindanButtonActionListener implements ActionListener {

          /**
           * 履歴情報格納変数です。
           */
          private static final String rcsid = "$Id: EventHistoryDispPairCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

          /**
           * ボタンが設定されたグループのインデックスです。
           */
          private int rowGroupCnt = 0;

          /**
           * <p>[概 要] コンストラクタです。</p>
           * <p>[詳 細] 特にありません。</p>
           * <p>[備 考] 特にありません。</p>
           * @param rowGroupCnt セルに埋め込むボタン
           */
          public SindanButtonActionListener(int rowGroupCnt) {
              this.rowGroupCnt = rowGroupCnt;
          }

          /**
           * <p>[概 要] セルに埋め込むボタンのアクションを実行します。</p>
           * <p>[詳 細] 診断情報有りボタン押下時のアクションです。</p>
           * <p>[備 考] 特にありません。</p>
           * @param event アクションイベント
           */
          public void actionPerformed(ActionEvent event) {
              CheckInfoDispCL frame = new CheckInfoDispCL();

              frame.setVisible(true);
              frame.receiveParentParameter(getParameter());
              frame.displayCheckInfoDisp();
          }
          /**
           * <p>[概 要] 診断情報へ渡すパラメータを取得します。</p>
           * <p>[詳 細] 特にありません。</p>
           * <p>[備 考] 特にありません。</p>
           * @return 診断情報画面パラメータ
           */
          public CheckInfoDispCP getParameter() {
              // 診断情報パラメータのインスタンスを生成します。
              CheckInfoDispCP checkInfoCp = new CheckInfoDispCP();
              // BOを取得します。
              EventHistorySrchDataBO dataBo = (EventHistorySrchDataBO)evnetHistoryDataList.get(rowGroupCnt);

              // ブロック支店ＣＤ
              checkInfoCp.setSitenCd(dataBo.getSitenCd());
              // ブロック支店名称
              checkInfoCp.setSitenNm(dataBo.getSitenNm());
              // 東西ＯＰＣ識別ＣＤ
              checkInfoCp.setOpssbtCd(dataBo.getOpsSbtCd());
              // 県域支店ＣＤ
              checkInfoCp.setEigyoCd(dataBo.getEigyoCd());
              // 県域支店名称
              checkInfoCp.setEigyoNm(dataBo.getEigyoNm());
              // サービスセンタＣＤ
              checkInfoCp.setScCd(dataBo.getScCd());
              // サービスセンタ名称
              checkInfoCp.setScNm(dataBo.getScNm());
              // 資産管理会社ＣＤ
              checkInfoCp.setSisnkaiCd(dataBo.getSisnkaiBiCd());
              // 資産管理会社名称
              checkInfoCp.setSisnkaiNm(dataBo.getSisnkaiNmBil());
              // ビルＩＤ
              checkInfoCp.setBillId(dataBo.getBillId());
              // ビル名称
              checkInfoCp.setBillNm(dataBo.getBillNm());
              // ビル読み仮名
              checkInfoCp.setBillKnm(dataBo.getBillKnm());
              // ビルランクＣＤ
              checkInfoCp.setBlrankCd(dataBo.getBlrankCd());
              // ビルランク名称
              checkInfoCp.setBlrankNm(dataBo.getBlrankNm());
              // 監視装置ＩＤ
              checkInfoCp.setSotiId(dataBo.getSotiId());
              // 子監視装置ＩＤ
              checkInfoCp.setKoSotiId(dataBo.getKoSotiId());
              // 設置フロアＣＤ
              checkInfoCp.setFloorCd(dataBo.getFloorCd());
              // 設置フロア名称
              checkInfoCp.setFloorNm(dataBo.getFloorNm());
              // 監視装置名称（共有）
              checkInfoCp.setSotNm1(dataBo.getSotNm1());
              // 監視装置名称（個別）
              checkInfoCp.setSotNm2(dataBo.getSotNm2());
              // 号器
              checkInfoCp.setGoki(dataBo.getGoki());
              // 設備資産管理会社ＣＤ
              checkInfoCp.setSisnkaiCd2(dataBo.getSisnkaiSoCd());
              // 設備資産管理会社名称
              checkInfoCp.setSisnkaiNm2(dataBo.getSisnkaiNmSet());
              // 設備資産管理事業所ＣＤ
              checkInfoCp.setSisnjgshCd(dataBo.getSisnjgshCd());
              // 設備資産管理事業所名称
              checkInfoCp.setSisnjgshNm(dataBo.getSisnjgshNm());
              // 診断グループ識別
              checkInfoCp.setShindanG(dataBo.getShindanG());

              if (MHH.isDebug()) {
                  MHH.debug("checkInfoCp = " + checkInfoCp.toString());
              }

              return checkInfoCp;
          }
      }

      /**
       * <p>[概 要] 親画面を返します。</p>
       * <p>[詳 細] 特にありません。</p>
       * <p>[備 考] 特にありません。</p>
       * @return 親画面
       */
      public AbstractFrame getParentFrame() {
          return parentFrame;
      }

      //IV-V1-2-1 追加開始
      /**
     * <p>[概 要] 左クリックのマウスイベントです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e マウスイベント
     */
    private void mouseLeftClickActnPerformed(MouseEvent e, EventHistoryDispPairCL eventHistoryDispPairCL) {
        if (e.getComponent() instanceof BaseTable) {
          BaseTable table = (BaseTable) e.getComponent();
            // マウスのクリックされたX,Y座標からテーブルのセルの行インデックス、列インデックスを取得
            Point pt = e.getPoint();
            int cpRow = table.rowAtPoint(pt);
            int cpColumn = table.columnAtPoint(pt);
            // テーブル外を選択していた場合は処理を終了
            if (ROW_COLUMN_ERROR == cpRow || ROW_COLUMN_ERROR == cpColumn) {
                return;
            }
            if(cpRow < table.getRowCount() && cpRow >= 0 &&
                   cpColumn < table.getColumnCount() && cpColumn >= 0) {
               Object value = table.getValueAt(cpRow, cpColumn);
               if (value instanceof BaseButton) {
                   ((BaseButton) value).doClick();
               }
            }
        }
    }
    //IV-V1-2-1 追加終了
}

/*
 * $Log: EventHistoryDispPairCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

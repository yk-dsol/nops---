package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttndetail;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
// IV-V1-2-1 削除行
//import java.util.ArrayList;
import java.util.Collections;
// IV-V1-2-1 削除行
//import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
// IV-V1-2-1 削除行
//import java.util.Map;
import javax.swing.SwingUtilities;
import javax.swing.border.LineBorder;

// IV-V1-2-1 追加開始
import java.awt.Color;
import javax.swing.JScrollPane;
import javax.swing.JViewport;
//IV-V1-2-1 追加終了

import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// CWK2-0269SI4 追加行
import jp.co.ntt_f.ops.base.util.misc.XMLUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
//IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.gui.adapter.ContentPaneComponentAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
// IV-V1-2-1 変更行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
// IV-V1-2-1 削除行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableCellInfo;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextField;
// IV-V1-2-1 変更行
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRow;
// IV-V1-2-1 変更行
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuItemCreation;
// IV-V1-2-1 追加開始
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableDataModel;
//IV-V1-2-1 追加終了
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.base.util.CsvHelper;
import jp.co.ntt_f.ops.client.base.util.CsvHelperException;
import jp.co.ntt_f.ops.client.base.util.FontFactory;
//IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.util.GraphicsUtil;
import jp.co.ntt_f.ops.client.base.util.XsltHelper;
import jp.co.ntt_f.ops.client.base.util.XsltHelperException;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.common.constants.ClientCommonPathConstants;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
// II-V1-5-7 削除開始
//import jp.co.ntt_f.ops.client.common.mapsys.IEmScrDispReqBO;
//import jp.co.ntt_f.ops.client.common.mapsys.IMapSysTarget;
// II-V1-5-7 削除終了
import jp.co.ntt_f.ops.client.common.util.misc.FileNameMaker;
import jp.co.ntt_f.ops.client.common.util.misc.HtmlUtil;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.AbstractAsyncFrame;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.CommonAlarmEventParameters;
// IV-V1-2-1 変更行
//import jp.co.ntt_f.ops.client.monitoring.monitoring.base.IDoubleBufferedTableOwner;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IDoubleBufferedTableOwner;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.IMonitoringEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.ManyAlrmMskUnLockEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.MonitoringDialog;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.MonitoringEvent;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.TokuteiFlgEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.DoubleBufferingJuge;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.SingleSpaceReplace;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.TextHelper;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.GenRestDistingConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.UdgenScrDispFlgConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmCacheException;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmCacheManager;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.MonitoringScreenManager;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttndetail.BilSttnDetailRowGroup.FirstTableRow;
// CWK2-0091 MA 追加開始
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttndetail.BilSttnDetailRowGroup.FourthTableRow;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttndetail.BilSttnDetailRowGroup.SecondTableRow;
// CWK2-0091 MA 追加終了
// CWK2-0236PT2 削除行
//import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttndetail.BilSttnDetailRowGroup.FourthTableRow;
// CWK2-0218PT 削除行
//import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttndetail.BilSttnDetailRowGroup.SecondTableRow;
import jp.co.ntt_f.ops.client.support.general.sort.sort.ISortCondInputCallBack;
import jp.co.ntt_f.ops.client.support.general.sort.sort.SortCondInputCL;
import jp.co.ntt_f.ops.client.support.general.sort.sort.SortCondInputCP;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.KyoyuFlgConstants;
import jp.co.ntt_f.ops.common.constants.MbFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.PaddingCharConstants;
import jp.co.ntt_f.ops.common.constants.TikiTansiSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.TokuteiFlgConstants;
import jp.co.ntt_f.ops.common.constants.TokuteiOnFlgConstants;
import jp.co.ntt_f.ops.common.constants.XslFileNameConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
//IV-V1-2-1 削除開始
//import com.klg.jclass.table.JCCellRange;
//import com.klg.jclass.table.JCTableEnum;
//IV-V1-2-1 削除終了
/**
 * <p>[概 要] 設備監視システムビル状況詳細機能です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2005/09/27 CWK2-0484 対応。
 *            2006/02/15 CWK2-0089 SI3 対応。
 *            2006/03/22 CWK2-0008 SP(CWK2-0130 SI3) 対応。
 *            2006/04/20 CWK2-0218 PT  対応。
 *            2006/06/05 CWK2-0269 SI4 対応。
 *            2006/06/21 CWK2-0236 PT2 対応。
 *            2006/07/11 CWK2-0270 PT2 対応。
 *            2006/08/23 CWK2-0087 FC2 対応。
 *            2006/09/06 CWK2-0050 PT3 対応。
 *            2006/10/13 CWK2-0136 MA  対応。
 *            2006/10/20 CWK2-0091 MA  対応。
 *            2006/12/21 v2_2-04,14,22変更
 *            2007/3/16  CW22-0193SI 修正
 *            2012/06/25 II-V1-5-7 変更
 *            2026/02/09 IV-V1-2-1 変更。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 辻本 雅章
 * @author 2006/02/15 橋本 浩一 CWK2-0089 SI3 バグ修正
 * @author 2006/03/22 梶村 健太 CWK2-0008 SP(CWK2-0130 SI3) バグ修正
 * @author 2006/04/20 梶村 健太 CWK2-0218 PT  バグ修正
 * @author 2006/06/05 梶村 健太 CWK2-0269 SI4 バグ修正
 * @author 2006/06/21 梶村 健太 CWK2-0236 PT2 バグ修正
 * @author 2006/07/11 梶村 健太 CWK2-0270 PT2 バグ修正
 * @author 2006/08/23 鈴木 加奈 CWK2-0087 FC2 メッセージ変更
 * @author 2006/09/06 西村 正英 CWK2-0050 PT3 バグ修正
 * @author 2006/10/13 原口 雅則 CWK2-0136 MA  バグ修正
 * @author 2006/10/20 原口 雅則 CWK2-0091 MA  バグ修正
 * @author 2006/12/21 田中 久夫 v2_2-04,14,22変更
 * @author 2007/3/16  田中 久夫 CW22-0193SI バグ修正
 * @author 2012/06/25 林 範そく II-V1-5-7 変更
 * @author 2026/02/09 申 晙燮 IV-V1-2-1 変更
 */

public class BilSttnDetailCL extends AbstractAsyncFrame
    // II-V1-5-7 変更行
    //implements IDoubleBufferedTableOwner, ISortCondInputCallBack, IMapSysTarget {
    implements IDoubleBufferedTableOwner, ISortCondInputCallBack {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ClientMainProcess.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
        .getMessageHandlingHelper(BilSttnDetailCL.class);
    
    // IV-V1-2-1 追加行
    /**
     * スクロールペインです。
     */
    private JScrollPane sPane;
    // IV-V1-2-1 追加行

    //v2_2-04追加開始
    /**
     * このクラスの唯一のインスタンスです。
     */
    private static  BilSttnDetailCL instance = null;
    //v2_2-04追加終了
    /**
     * ビル状況詳細用の警報・端子種別設定情報です。
     */
    private static final BilSttnDetailComAlarmKindInfo AKI = BilSttnDetailComAlarmKindInfo.getInstance();

    /**
     * 機能 ID にビル状況詳細の画面 ID を設定します。
     */
    public static final String FUNCTION_ID = "A021200";

    /**
     * 機能名にビル状況詳細の画面名を設定します。
     */
    static final String FUNCTION_NAME = "ビル状況詳細";

    /**
     * ブラウザの表示に失敗した際に使用するメッセージ ID です。
     */
    private static final String ID_DISP_ERROR = "CZ00115";

    /**
     * ファイル出力に失敗した際に使用するメッセージ ID です。
     */
    private static final String ID_OUTPUT_ERROR = "CZ00112";

    /**
     * システムエラーの際に使用するメッセージ ID です。 ( クライアント側 )
     */
    private static final String ID_SYSTEM_ERROR = "CZ00102";

    // CWK2-0087 FC2 追加開始
    /**
     * ログ用のシステムエラーの際に使用するメッセージ ID です。
     */
    private static final String ID_SYSTEM_ERROR_LOG = "LZ00104";
    // CWK2-0087 FC2 追加終了

    /**
     * 並べ替え条件入力画面に設定する優先されるキーのリスト項目の値です。
     */
    static final String[][] LIST_ITEM_VALUE = {
            {"", "00"},
            {"設備", "01"},
            {"警報種別", "02"},
            {"発生日時", "03"},
            {"警報内容", "04"},
            {"対応分類", "05"}
    };

    /**
     * 計測値が初めて表示される (x) 行目です。
     */
    private static final int KEISOKUTI_ROW_NO = 4;

    /**
     * 警報情報の最低表示行数です。
     */
    private static final int MIN_ROW_SIZE = 6;

    // CWK2-0136 MA 追加開始
    /**
     * １頁の規定行数です。
     */
    private static final int PAGE_LINE = 28;

    /**
     * 全角スペースです。
     */
    private static final String FULLSPACE = "　";
    // CWK2-0136 MA 追加終了

    /**
     * 通信異常を表す文字列です。
     */
    private static final String COMM_TRBL_CHAR = "通信異常";

    /**
     * 停電を表す文字列です。
     */
    private static final String POWER_FAILUE_CHAR = "停電";

    /**
     * ＥＮＧを表す文字列です。
     */
    private static final String ENGINE_CHAR = "ＥＮＧ";

    /**
     * ＥＮＧ（運転）を表す文字列です。
     */
    private static final String ENG_OPERATION_CHAR = "ＥＮＧ運転";

    /**
     * ＥＮＧ（故障）を表す文字列です。
     */
    private static final String ENG_TROUBLE_CHAR = "ＥＮＧ故障";

    /**
     * Ｂ系を表す文字列です。
     */
    private static final String COM_ALARM_B_CHAR = "Ｂ系";

    /**
     * 入局中を表す文字列です。
     */
    private static final String CHAR_STATUS_ENTER = "入局中";

    /**
     * 特定作業中を表す文字列です。
     */
    private static final String CHAR_TOKUTEI_WORK = "特定作業";

    // CWK2-0050 PT3 追加開始
    /**
     * マウスアダプターです。
     */
    private BilSttnDetailMouseAdapter mouseAdapter = new BilSttnDetailMouseAdapter(this);
    // CWK2-0050 PT3 追加終了

    /**
     * メインパネルです。
     */
    private BasePanel panelMain = null;

    /**
     * ヘッダーパネルです。
     */
    private BasePanel panelHeader = null;

    /**
     * フッターパネルです。
     */
    private BasePanel panelFooter = null;

    /**
     * 並べ替えボタンです。
     */
    private BaseButton buttonSort = null;

    /**
     * 印刷ボタンです。
     */
    private BaseButton buttonPrint = null;

    /**
     * ファイル出力ボタンです。
     */
    private BaseButton buttonOutPut = null;

    /**
     * 閉じるボタンです。
     */
    private BaseButton buttonClose = null;

    /**
     * 警報キャッシュより取得したビル情報を保持します。
     */
    private BilSttnDetailBillInfo bilInfo = null;

    /**
     * エリアラベルです。
     */
    private BaseLabel labelArea = null;

    /**
     * サービルセンタラベルです。
     */
    private BaseLabel labelServiceCenter = null;

    /**
     * 県域ラベルです。
     */
    private BaseLabel labelPrefecture = null;

    /**
     * ビルラベルです。
     */
    private BaseLabel labelBil = null;

    /**
     * 資産管理会社ラベルです。
     */
    private BaseLabel labelAsstManageCmpy = null;

    /**
     * エンジン装置ラベルです。
     */
    private BaseLabel labelENGEquip = null;

    /**
     * 共有警報ラベルです。
     */
    private BaseLabel labelComAlarm = null;

    /**
     * ビル状態ラベルです。
     */
    private BaseLabel labelBilStat = null;

    /**
     * エリアテキストボックスです。
     */
    private BaseTextField textFieldArea = null;

    /**
     * 県域テキストボックスです。
     */
    private BaseTextField textFieldPrefecture = null;

    /**
     * サービスセンタテキストボックスです。
     */
    private BaseTextField textFieldServiceCenter = null;

    // IV-V1-2-1 追加開始
    /**
     * ヘッダーテーブルです。
     */
    private BaseTable headerTable = null;
    // IV-V1-2-1 追加終了
    
    //v2_2-04変更開始
    /**
     * 呼び出し元機能コード（オペレータ操作による更新要求）
     */
    private static final int CALL_FUNCTION_OPERATION = 1;

    /**
     * 呼び出し元機能コード（監視管理機能からの更新要求）
     */
    private static final int CALL_FUNCTION_SYSTEM = 0;

    /**
     * ビルコンボボックスに表示される履歴リストの上限数
     */
    private static final int MAX_BILL_COUNT = 30;

    /**
     * ビル名コンボボックスです。
     */
    private BaseComboBox bilNameCmbBx = null;

    /**
     * エラーダイアログが表示されているかどうかの判断フラグです。
     */
    private boolean errorDialogFlg = false;

    /**
     * 処理中ダイアログが表示されているかどうかの判断フラグです。
     */
    private boolean runningDialogFlg = false;

    /**
     * コンボボックス変更抑制フラグです。
     */
    private boolean cmbBxItemChangeStopFlg = true;

    /**
     * 画面初回表示かどうかを判断するフラグです。
     */
    private boolean isFirstTimeLoad = true;

    /**
     * ビル名テキストボックスです。
     */
    //private BaseTextField textFieldBil = null;

    //  v2_2-04変更終了


    /**
     * ビルかなテキストボックスです。
     */
    private BaseTextField textFieldBilKana = null;

    /**
     * 資産管理会社テキストボックスです。
     */
    private BaseTextField textFieldAsstManageCmpy = null;

    /**
     * エンジン装置テキストボックスです。
     */
    private BaseTextField textFieldENGEquip = null;

    /**
     * 共有警報通信異常テキストボックスです。
     */
    private BaseTextField textFieldComAlarmCommTrbl = null;

    /**
     * 共有警報停電テキストボックスです。
     */
    private BaseTextField textFieldPowerFail = null;

    /**
     * 共有警報エンジンテキストボックスです。
     */
    private BaseTextField textFieldComAlarmENG = null;

    /**
     * 共有警報Ｂ系テキストボックスです。
     */
    private BaseTextField textFieldComAlarmB = null;

    /**
     * ビル状態・入局中テキストボックスです。
     */
    private BaseTextField textFieldBilStatEnter = null;

    /**
     * ビル状態・特定作業中テキストボックスです。
     */
    private BaseTextField textFieldBilStatSpecifyWork = null;

    /**
     * ダイアログです。
     */
    private MonitoringDialog dialog;

    /**
     * ビル状況詳細テーブル です。
     */
    private BaseTable tableBilSttnDetail = null;

    /**
     * ビル状況詳細バッファテーブル です。
     */
    private BaseTable bufferTableBilSttnDetail = null;

    /**
     * 並べ替え条件入力画面です。
     */
    private SortCondInputCL sortCondInputCL = null;

    /**
     * 所有者／並べ替え条件入力画面間の遷移パラメータ情報です。
     */
    private SortCondInputCP sortCondInputCP = null;

    /**
     * 優先されるキーのコードです。
     */
    private String[] priorityCode;

    /**
     * 優先されるキーの昇順・降順条件です。
     */
    private boolean[] priorityOrder;

    /**
     * 画面終了フラグです。
     */
    private boolean frameEndFlag;

    /**
     * 画面遷移パラメータのビルＩＤです。
     */
    private String builId = null;

    /**
     * 画面遷移パラメータの東西ＯＰＣ識別ＣＤです。
     */
    private int eandwOpcDistingCd = NullValueConstants.INT_NULL;

    /**
     * 自ビルで発生した通信異常(共有)件数です。
     */
    private int selfCommTrblComCnt = 0;

    /**
     * 自ビルで発生したＢ系(共有)件数です。
     */
    private int selfBcComCnt = 0;

    /**
     * 自ビルで発生した ENG(運転)(共有)件数です。
     */
    private int selfEngOpeComCnt = 0;

    /**
     * 自ビルで発生した ENG(故障)(共有)件数です。
     */
    private int selfEngTrblComCnt = 0;

    /**
     * 自ビルで発生した停電（共有）件数です。
     */
    private int selfPowerFailComCnt = 0;

    /**
     * 自ビルで発生した通信異常件数です。
     */
    private int selfCommTrblCnt = 0;

    /**
     * 自ビルで発生したＢ系件数です。
     */
    private int selfBcCnt = 0;

    /**
     * 自ビルで発生した ENG(運転)件数です。
     */
    private int selfEngOpeCnt = 0;

    /**
     * 自ビルで発生した ENG(故障)件数です。
     */
    private int selfEngTrblCnt = 0;

    /**
     * 自ビルで発生した停電件数です。
     */
    private int selfPowerFailCnt = 0;

    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-04追加</p>
     * @return このクラスのインスタンス
     */
    public static final synchronized BilSttnDetailCL getInstance() {
        if (instance == null) {
            instance = new BilSttnDetailCL();
        }
        return instance;
    }
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-04変更</p>
     */
    //v2_2-04変更行
    //public BilSttnDetailCL() {
    private BilSttnDetailCL() {
        // IV-V1-2-1 変更行
        //super(770);
        super(770 + GraphicsUtil.WINDOW_MARGIN_RIGHT + GraphicsUtil.WINDOW_MARGIN_LEFT);
        initialize();
    }

    /**
     * <p>[概 要] 初期処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {

        // 機能IDを設定
        this.setFunctionId(FUNCTION_ID);
        // タイトルを設定
        this.setTitle(FUNCTION_NAME);
        // 位置とサイズを設定
        // IV-V1-2-1 変更行
        //this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 760, 662));
        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 770 + GraphicsUtil.WINDOW_MARGIN_RIGHT + GraphicsUtil.WINDOW_MARGIN_LEFT, 
        662 + GraphicsUtil.WINDOW_MARGIN_TOP + GraphicsUtil.WINDOW_MARGIN_BOTTOM ));
        // コンテントペインを設定
        this.setContentPane(getPanelMain());
        // フォーカストラヴァーサルポリシーを生成します。
        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
        // 「並べ替えボタン」をフォーカスオーダー次に設定します。
        order.addOrderComponent(buttonSort);
        // 「印刷ボタン」をフォーカスオーダー次に設定します。
        order.addOrderComponent(buttonPrint);
        // 「ファイル出力ボタン」をフォーカスオーダー次に設定します。
        order.addOrderComponent(buttonOutPut);

        //v2_2-04変更開始
        //「ビルコンボボックス」をフォーカスオーダー次に設定します。
        order.addOrderComponent(bilNameCmbBx);
        this.isFirstTimeLoad = true;
        //v2_2-04変更終了
        // 「閉じるボタン」をフォーカスオーダー次に設定します。
        order.addOrderComponent(buttonClose);
        // フォーカストラヴァーサルポリシーをフレームに設定
        this.setFocusTraversalPolicy(order);
    }

    /**
     * <p>[概 要] メインパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BasePanel メインパネル
     */
    private BasePanel getPanelMain() {

        if (panelMain == null) {

            panelMain = new BasePanel();
            panelMain.setLayout(null);
            panelMain.add(getPanelHeader(), null);
            // IV-V1-2-1 削除開始
            //panelMain.add(getTableBilSttnDetail(), null);
            //panelMain.add(getBufferTableBilSttnDetail(), null);
            //panelMain.add(getPanelFooter(), null);
            // IV-V1-2-1 削除終了

            // IV-V1-2-1 追加開始
            // スクロールバーの表示設定を垂直は必要になったら表示、水平も必要になったら表示に設定して生成
            sPane = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
            sPane.setLocation(5, 210);
            sPane.setSize(750, 359);
            sPane.setViewport(new JViewport());
            sPane.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            sPane.setBorder(new LineBorder(Color.BLACK, 0));
            sPane.setVisible(true);

            // ヘッダーテーブル作成
            headerTable = createTable();
            
            // カラムヘッダーを生成
            IBaseTableRowGroup columnHeader = BilSttnDetailRowGroup.createColumnHeader(this);
            
            // ヘッダーテーブルにカラムヘッダーを設定
            headerTable.setColumnHeader(columnHeader);
            headerTable.setLocation(5,140);
            headerTable.setSize(800, 70);
            
            // ヘッダーテーブル用のスクロールペインを生成
            JScrollPane sPaneHeader = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_NEVER, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
            sPaneHeader.setLocation(5, 141);
            sPaneHeader.setSize(800, 70);
            sPaneHeader.setVisible(true);
            sPaneHeader.setViewportView(headerTable);
            sPaneHeader.setBorder(new LineBorder(Color.BLACK, 0));
            // スクロールペインのスクロールバー表示領域の背景色を設定
            sPaneHeader.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            panelMain.add(sPaneHeader,null);
            
             // テーブル作成
            getTableBilSttnDetail();
            
             // バッファーテーブル作成
             getBufferTableBilSttnDetail();
            
             panelMain.add(sPane,null);
             // IV-V1-2-1 追加終了
             
             panelMain.add(getPanelFooter(), null);
             
             // コンテントペインコンポーネントリスナーを生成
             ContentPaneComponentAdapter cpca = new ContentPaneComponentAdapter();
             // 描画する領域の高さを設定
             cpca.setViewHeight(630);
             // ヘッダ区画の高さを設定
             // IV-V1-2-1 変更行
             //cpca.setHeaderHeight(140);
             cpca.setHeaderHeight(210);
             // リサイズコンポネント区画の最低描画の高さを設定
             // IV-V1-2-1 変更行
             //cpca.setMinimumResizeHeight(160);
             cpca.setMinimumResizeHeight(80);
             // フッタ区画の高さを設定
             cpca.setFooterHeight(40);
             // リサイズと再配置するコンポーネントを登録
             // IV-V1-2-1 削除開始
             //cpca.addResizeComponent(getTableBilSttnDetail());
             //cpca.addResizeComponent(getBufferTableBilSttnDetail());
             // IV-V1-2-1 削除終了
             // IV-V1-2-1 追加行
             cpca.addResizeComponent(sPane);
             // 再配置するコンポーネントを登録(リサイズしない)
             cpca.addRelocationComponent(getPanelFooter());
  
             // メインパネルにコンテントペインコンポーネントリスナーを登録
             panelMain.addComponentListener(cpca);
        }
        return panelMain;
    }

    /**
     * <p>[概 要] ヘッダーパネルを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-04 変更</p>
     * @return ヘッダーパネル
     */
    private BasePanel getPanelHeader() {

        if (panelHeader == null) {

            labelBilStat = new BaseLabel();
            labelComAlarm = new BaseLabel();
            labelENGEquip = new BaseLabel();
            labelAsstManageCmpy = new BaseLabel();
            labelBil = new BaseLabel();
            labelPrefecture = new BaseLabel();
            labelServiceCenter = new BaseLabel();
            labelArea = new BaseLabel();
            labelArea.setLocation(10, 35);
            labelArea.setSize(50, 20);
            labelArea.setText("エリア：");
            labelPrefecture.setLocation(220, 35);
            labelPrefecture.setSize(38, 20);
            labelPrefecture.setText("県域：");
            //v2_2-04 変更開始
            //labelServiceCenter.setLocation(405, 35);
            labelServiceCenter.setLocation(425, 35);
            //v2_2-04 変更終了
            labelServiceCenter.setSize(100, 20);
            labelServiceCenter.setText("サービスセンタ：");
            labelBil.setLocation(10, 62);
            labelBil.setSize(46, 20);
            labelBil.setText("ビル：");
            labelAsstManageCmpy.setLocation(10, 87);
            labelAsstManageCmpy.setSize(85, 20);
            labelAsstManageCmpy.setText("資産管理会社：");
            labelENGEquip.setLocation(480, 87);
            labelENGEquip.setSize(75, 20);
            labelENGEquip.setText("ＥＮＧ設置：");
            labelComAlarm.setLocation(10, 109);
            labelComAlarm.setSize(60, 20);
            labelComAlarm.setText("共有警報：");
            labelBilStat.setLocation(480, 109);
            labelBilStat.setSize(75, 20);
            labelBilStat.setText("ビル状態　：");

            panelHeader = new BasePanel();
            panelHeader.setLayout(null);
            panelHeader.setLocation(5, 5);
            panelHeader.setSize(750, 130);
            panelHeader.add(getButtonPrint(), null);
            panelHeader.add(getButtonOutPut(), null);
            panelHeader.add(getButtonSort(), null);
            panelHeader.add(labelArea, null);
            panelHeader.add(labelServiceCenter, null);
            panelHeader.add(labelPrefecture, null);
            panelHeader.add(labelBil, null);
            panelHeader.add(labelAsstManageCmpy, null);
            panelHeader.add(labelENGEquip, null);
            panelHeader.add(labelComAlarm, null);
            panelHeader.add(labelBilStat, null);
            panelHeader.add(getTextFieldArea(), null);
            panelHeader.add(getTextFieldPrefecture(), null);
            panelHeader.add(getTextFieldServiceCenter(), null);
            //v2_2-04 削除行
            //panelHeader.add(getTextFieldBil(), null);
            //v2_2-04 追加行
            panelHeader.add(getBilNameCmbBx(), null);
            panelHeader.add(getTextFieldBilKana(), null);
            panelHeader.add(getTextFieldAsstManageCmpy(), null);
            panelHeader.add(getTextFieldENGEquip(), null);
            panelHeader.add(getTextFieldComAlarmCommTrbl(), null);
            panelHeader.add(getTextFieldPowerFail(), null);
            panelHeader.add(getTextFieldComAlarmENG(), null);
            panelHeader.add(getTextFieldComAlarmB(), null);
            panelHeader.add(getTextFieldBilStatEnter(), null);
            panelHeader.add(getTextFieldBilStatSpecifyWork(), null);
        }
        return panelHeader;
    }

    /**
     * <p>[概 要] フッターパネルを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-14変更</p>
     * @return フッターパネル
     */
    private BasePanel getPanelFooter() {

        if (panelFooter == null) {

            panelFooter = new BasePanel();
            panelFooter.setLayout(null);
            panelFooter.setLocation(5, 590);
            // IV-V1-2-1 変更行
            //panelFooter.setSize(740, 35);
            //panelFooter.setSize(800, 35);
            panelFooter.setSize(740, 35);

            //v2_2-14 追加開始
            panelFooter.add(getFootLabel1(), null);
            panelFooter.add(getFootLabel2(), null);
            panelFooter.add(getFootLabel3(), null);
            //v2_2-14 追加終了
            panelFooter.add(getButtonClose(), null);
        }
        return panelFooter;
    }
    /**
     * <p>[概 要] フッターラベル１を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-14 追加</p>
     * @return フッターラベル１
     */
    private BaseLabel getFootLabel1() {
        BaseLabel footlabel1 = new BaseLabel("背景色");
        footlabel1.setBounds(0, 5, 37, 15);
        return footlabel1;
    }

    /**
     * <p>[概 要] フッターラベル２を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-14 追加</p>
     * @return フッターラベル２
     */
    private BaseLabel getFootLabel2() {
        BaseLabel footlabel2 = new BaseLabel();
        footlabel2.setBackground(ScreenColorConstants.BACK_MAIN_TRBL_LINE);
        //デフォルト背景色を変更する
        footlabel2.setOpaque(true);
        footlabel2.setBounds(38, 5, 50, 15);
        footlabel2.setBorder(new LineBorder(BaseColorConstants.FORE_WIDGETS, 1, true));
        return footlabel2;
    }

    /**
     * <p>[概 要] フッターラベル３を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-14 追加</p>
     * @return フッターラベル３
     */
    private BaseLabel getFootLabel3() {
        BaseLabel footlabel3 = new BaseLabel("の設備は情報更新できません");
        footlabel3.setBounds(90, 5, 200, 15);
        return footlabel3;
    }

    /**
     * <p>[概 要] 並べ替えボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 並べ替えボタン
     */
    private BaseButton getButtonSort() {

        if (buttonSort == null) {

            buttonSort = new BaseButton("並べ替え");
            buttonSort.setLocation(10, 5);
            buttonSort.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {

                    try {

                        // 並べ替え実行処理
                        buttonSortActionPerformed(e);
                    } catch (Exception exception) {

                        // システム異常ログを出力
                        // CWK2-0087 FC2 修正行
                        //writeFatalErroLog(ID_SYSTEM_ERROR, exception);
                        writeFatalErroLog(ID_SYSTEM_ERROR_LOG, exception);

                        // 画面終了フラグを終了に設定
                        setFrameEndFlag(true);

                        // エラーダイアログを表示
                        showErrorDialog(ID_SYSTEM_ERROR);
                    }
                }
            });
        }
        return buttonSort;
    }

    /**
     * <p>[概 要] 印刷ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 印刷ボタン
     */
    private BaseButton getButtonPrint() {

        if (buttonPrint == null) {

            buttonPrint = new BaseButton("印刷");
            buttonPrint.setLocation(125, 5);
            buttonPrint.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {

                    try {

                        // 印刷実行処理
                        buttonPrintActionPerformed(e);
                    } catch (Exception exception) {

                        // システム異常ログを出力
                        // CWK2-0087 FC2 修正行
                        //writeFatalErroLog(ID_SYSTEM_ERROR, exception);
                        writeFatalErroLog(ID_SYSTEM_ERROR_LOG, exception);

                        // 画面終了フラグを終了に設定
                        setFrameEndFlag(true);

                        // エラーダイアログを表示
                        showErrorDialog(ID_SYSTEM_ERROR);
                    }
                }
            });
        }
        return buttonPrint;
    }

    /**
     * <p>[概 要] ファイル出力ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ファイル出力ボタン
     */
    private BaseButton getButtonOutPut() {

        if (buttonOutPut == null) {

            buttonOutPut = new BaseButton("ファイル出力");
            buttonOutPut.setLocation(240, 5);
            buttonOutPut.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {

                    try {

                        // ファイル出力実行処理
                        buttonOutPutActionPerformed(e);
                    } catch (Exception exception) {

                        // システム異常ログを出力
                        // CWK2-0087 FC2 修正行
                        //writeFatalErroLog(ID_SYSTEM_ERROR, exception);
                        writeFatalErroLog(ID_SYSTEM_ERROR_LOG, exception);

                        // 画面終了フラグを終了に設定
                        setFrameEndFlag(true);

                        // エラーダイアログを表示
                        showErrorDialog(ID_SYSTEM_ERROR);
                    }
                }
            });
        }
        return buttonOutPut;
    }

    /**
     * <p>[概 要] エリアテキストボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エリアテキストボックス
     */
    private BaseTextField getTextFieldArea() {

        if (textFieldArea == null) {

            textFieldArea = new BaseTextField();
            textFieldArea.setLimitLen(10, false);
            textFieldArea.setEditable(false);
            textFieldArea.setLocation(100, 35);
            textFieldArea.setSize(75, 20);
        }
        return textFieldArea;
    }

    /**
     * <p>[概 要] 県域テキストボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域テキストボックス
     */
    private BaseTextField getTextFieldPrefecture() {

        if (textFieldPrefecture == null) {

            textFieldPrefecture = new BaseTextField();
            textFieldPrefecture.setLimitLen(10, false);
            textFieldPrefecture.setEditable(false);
            textFieldPrefecture.setLocation(275, 35);
            textFieldPrefecture.setSize(75, 20);
        }
        return textFieldPrefecture;
    }

    /**
     * <p>[概 要] サービスセンタテキストボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-04変更</p>
     * @return サービスセンタテキストボックス
     */
    private BaseTextField getTextFieldServiceCenter() {

        if (textFieldServiceCenter == null) {

            textFieldServiceCenter = new BaseTextField();
            textFieldServiceCenter.setLimitLen(20, false);
            textFieldServiceCenter.setEditable(false);
            //v2_2-04 変更行
            //textFieldServiceCenter.setLocation(515, 35);
            textFieldServiceCenter.setLocation(535, 35);
            textFieldServiceCenter.setSize(130, 20);
        }
        return textFieldServiceCenter;
    }

    /**
     * <p>[概 要] ビル名テキストボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-04　削除</p>
     * @return ビルテキストボックス
     */
//    private BaseTextField getTextFieldBil() {
//
//        if (textFieldBil == null) {
//
//            textFieldBil = new BaseTextField();
//            textFieldBil.setLimitLen(30, false);
//            textFieldBil.setEditable(false);
//            textFieldBil.setLocation(100, 60);
//            textFieldBil.setSize(170, 20);
//        }
//        return textFieldBil;
//    }
    /**
     * <p>[概 要] ビル名称コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-04　追加</p>
     * @return ビル名称コンボボックス
     */
    public BaseComboBox getBilNameCmbBx() {

        if (bilNameCmbBx == null) {
            bilNameCmbBx = new BaseComboBox();
            bilNameCmbBx.setLocation(100, 60);
            bilNameCmbBx.setSize(190, 20);
            bilNameCmbBx.setMaximumRowCount(10);
            bilNameCmbBx.addItemListener(new ItemListener() {
                public void itemStateChanged(ItemEvent e) {
                    if (e.getStateChange() == ItemEvent.SELECTED) {
                        cmbBxItemStateChanged();
                    }
                }
            });
         }
        return bilNameCmbBx;
    }

    /**
     * <p>[概 要] コンボボックスの項目が選択または選択解除されたときに呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-04　追加</p>
     * <p>[履 歴] CW22-0193SI バグ修正</p>
     */
    protected  void cmbBxItemStateChanged() {
        //ビルコンボボックスがクリック選択された場合に画面再描画を行う。
        if (!cmbBxItemChangeStopFlg) {
            //CW22-0193SI 修正開始
            //String wkBillId = ((BilSttnDetailBillComboBoxInfo)bilNameCmbBx.getSelectedItem()).getBillId();
            //BilSttnDetailTableUpdThread thread = new BilSttnDetailTableUpdThread(
            //     this, priorityCode, priorityOrder, wkBillId, true,
            //     CALL_FUNCTION_OPERATION, false);
            //選択されたビルアイテムを表示対象ビルにセット
            String selectedItemBillId = ((BilSttnDetailBillComboBoxInfo)bilNameCmbBx.getSelectedItem()).getBillId();
            this.setBillId(selectedItemBillId);
            //ビル状況詳細画面テーブルの更新を非同期で行う為のスレッドを生成
            BilSttnDetailTableUpdThread thread = new BilSttnDetailTableUpdThread(
                    this, priorityCode, priorityOrder, this.getBillId(), true,
                    CALL_FUNCTION_OPERATION, false);
            //CW22-0193SI 修正終了
            thread.start();
            cmbBxItemChangeStopFlg = true;
        }

    }

    /**
     * <p>[概 要] ビル名かなテキストボックスを返します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-04変更</p>
     *
     * @return ビル名かなテキストボックス
     */
    private BaseTextField getTextFieldBilKana() {

        if (textFieldBilKana == null) {

            textFieldBilKana = new BaseTextField();
            textFieldBilKana.setLimitLen(60, false);
            textFieldBilKana.setEditable(false);
            //v2_2-04 変更行
            //textFieldBilKana.setLocation(275, 60);
            textFieldBilKana.setLocation(295, 60);
            textFieldBilKana.setSize(370, 20);
        }
        return textFieldBilKana;
    }

    /**
     * <p>[概 要] 資産管理会社テキストボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社テキストボックス
     */
    private BaseTextField getTextFieldAsstManageCmpy() {

        if (textFieldAsstManageCmpy == null) {

            textFieldAsstManageCmpy = new BaseTextField();
            textFieldAsstManageCmpy.setLimitLen(40, false);
            textFieldAsstManageCmpy.setEditable(false);
            textFieldAsstManageCmpy.setLocation(100, 85);
            textFieldAsstManageCmpy.setSize(250, 20);
        }
        return textFieldAsstManageCmpy;
    }

    /**
     * <p>[概 要] ENG装置テキストボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ENG装置テキストボックス
     */
    private BaseTextField getTextFieldENGEquip() {

        if (textFieldENGEquip == null) {

            textFieldENGEquip = new BaseTextField();
            textFieldENGEquip.setLimitLen(10, false);
            textFieldENGEquip.setHorizontalAlignment(BaseTextField.LEFT);
            textFieldENGEquip.setEditable(false);
            textFieldENGEquip.setLocation(555, 85);
            textFieldENGEquip.setSize(90, 20);
        }
        return textFieldENGEquip;
    }

    /**
     * <p>[概 要] 共有警報の通信異常テキストボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 共有警報の通信異常テキストボックス
     */
    private BaseTextField getTextFieldComAlarmCommTrbl() {

        if (textFieldComAlarmCommTrbl == null) {

            textFieldComAlarmCommTrbl = new BaseTextField();
            textFieldComAlarmCommTrbl.setLimitLen(10, false);
            textFieldComAlarmCommTrbl.setHorizontalAlignment(BaseTextField.CENTER);
            textFieldComAlarmCommTrbl.setEnabled(false);
            textFieldComAlarmCommTrbl.setFont(FontFactory.getDefaultBoldFont());
            textFieldComAlarmCommTrbl.setText(COMM_TRBL_CHAR);
            textFieldComAlarmCommTrbl.setDisabledTextColor(ScreenColorConstants.CHAR_COMM_TRBL_OFF);
            textFieldComAlarmCommTrbl.setBackground(ScreenColorConstants.BACK_COMM_TRBL_OFF);
            textFieldComAlarmCommTrbl.setLocation(100, 110);
            textFieldComAlarmCommTrbl.setSize(80, 20);
        }
        return textFieldComAlarmCommTrbl;
    }

    /**
     * <p>[概 要] 共有警報の停電テキストボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 共有警報の停電テキストボックス
     */
    private BaseTextField getTextFieldPowerFail() {

        if (textFieldPowerFail == null) {

            textFieldPowerFail = new BaseTextField();
            textFieldPowerFail.setLimitLen(10, false);
            textFieldPowerFail.setHorizontalAlignment(BaseTextField.CENTER);
            textFieldPowerFail.setEnabled(false);
            textFieldPowerFail.setFont(FontFactory.getDefaultBoldFont());
            textFieldPowerFail.setText(POWER_FAILUE_CHAR);
            textFieldPowerFail.setDisabledTextColor(ScreenColorConstants.CHAR_COMM_TRBL_OFF);
            textFieldPowerFail.setBackground(ScreenColorConstants.BACK_COMM_TRBL_OFF);
            textFieldPowerFail.setLocation(185, 110);
            textFieldPowerFail.setSize(80, 20);
        }
        return textFieldPowerFail;
    }

    /**
     * <p>[概 要] 共有警報のＥＮＧテキストボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 共有警報のＥＮＧテキストボックス
     */
    private BaseTextField getTextFieldComAlarmENG() {

        if (textFieldComAlarmENG == null) {

            textFieldComAlarmENG = new BaseTextField();
            textFieldComAlarmENG.setLimitLen(10, false);
            textFieldComAlarmENG.setHorizontalAlignment(BaseTextField.CENTER);
            textFieldComAlarmENG.setEnabled(false);
            textFieldComAlarmENG.setFont(FontFactory.getDefaultBoldFont());
            textFieldComAlarmENG.setText(ENGINE_CHAR);
            textFieldComAlarmENG.setDisabledTextColor(ScreenColorConstants.CHAR_COMM_TRBL_OFF);
            textFieldComAlarmENG.setBackground(ScreenColorConstants.BACK_INTO_WORK_OFF);
            textFieldComAlarmENG.setLocation(270, 110);
            textFieldComAlarmENG.setSize(80, 20);
        }
        return textFieldComAlarmENG;
    }

    /**
     * <p>[概 要] 共有警報のＢ系テキストボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 共有警報のＢ系テキストボックス
     */
    private BaseTextField getTextFieldComAlarmB() {

        if (textFieldComAlarmB == null) {

            textFieldComAlarmB = new BaseTextField();
            textFieldComAlarmB.setLimitLen(10, false);
            textFieldComAlarmB.setHorizontalAlignment(BaseTextField.CENTER);
            textFieldComAlarmB.setEnabled(false);
            textFieldComAlarmB.setFont(FontFactory.getDefaultBoldFont());
            textFieldComAlarmB.setText(COM_ALARM_B_CHAR);
            textFieldComAlarmB.setDisabledTextColor(ScreenColorConstants.CHAR_COMM_TRBL_OFF);
            textFieldComAlarmB.setBackground(ScreenColorConstants.BACK_INTO_WORK_OFF);
            textFieldComAlarmB.setLocation(355, 110);
            textFieldComAlarmB.setSize(80, 20);
        }
        return textFieldComAlarmB;
    }

    /**
     * <p>[概 要] ビル状態の入局中テキストボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル状態の入局中テキストボックス
     */
    private BaseTextField getTextFieldBilStatEnter() {

        if (textFieldBilStatEnter == null) {

            textFieldBilStatEnter = new BaseTextField();
            textFieldBilStatEnter.setLimitLen(10, false);
            textFieldBilStatEnter.setHorizontalAlignment(BaseTextField.CENTER);
            textFieldBilStatEnter.setEnabled(false);
            textFieldBilStatEnter.setFont(FontFactory.getDefaultBoldFont());
            textFieldBilStatEnter.setText(CHAR_STATUS_ENTER);
            textFieldBilStatEnter.setDisabledTextColor(ScreenColorConstants.CHAR_INTO_WORK_OFF);
            textFieldBilStatEnter.setBackground(ScreenColorConstants.BACK_INTO_WORK_OFF);
            textFieldBilStatEnter.setLocation(555, 110);
            textFieldBilStatEnter.setSize(90, 20);
        }
        return textFieldBilStatEnter;
    }

    /**
     * <p>[概 要] ビル状態の特定作業中テキストボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル状態の特定作業中テキストボックス
     */
    private BaseTextField getTextFieldBilStatSpecifyWork() {

        if (textFieldBilStatSpecifyWork == null) {

            textFieldBilStatSpecifyWork = new BaseTextField();
            textFieldBilStatSpecifyWork.setLimitLen(10, false);
            textFieldBilStatSpecifyWork.setHorizontalAlignment(BaseTextField.CENTER);
            textFieldBilStatSpecifyWork.setForeground(ScreenColorConstants.CHAR_SPE_WORK_SPRE);
            textFieldBilStatSpecifyWork.setEnabled(false);
            textFieldBilStatSpecifyWork.setFont(FontFactory.getDefaultBoldFont());
            textFieldBilStatSpecifyWork.setText(CHAR_TOKUTEI_WORK);
            textFieldBilStatSpecifyWork.setDisabledTextColor(ScreenColorConstants.CHAR_INTO_WORK_OFF);
            textFieldBilStatSpecifyWork.setBackground(ScreenColorConstants.BACK_INTO_WORK_OFF);
            textFieldBilStatSpecifyWork.setLocation(650, 110);
            textFieldBilStatSpecifyWork.setSize(90, 20);
        }
        return textFieldBilStatSpecifyWork;
    }

    /**
     * <p>[概 要] ビル状況詳細テーブルを返します。</p>
     * <p>[詳 細] カラムヘッダーを生成します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル状況詳細テーブル
     */
    private BaseTable getTableBilSttnDetail() {

        if (tableBilSttnDetail == null) {

            tableBilSttnDetail = createTable();
            // IV-V1-2-1 変更開始
            // テーブルのサイズと位置を設定
            //tableBilSttnDetail.setLocation(5, 140);
            tableBilSttnDetail.setLocation(0, 0);
            //tableBilSttnDetail.setSize(752, 437);
            // IV-V1-2-1 変更終了
            // テーブルを表示に設定
            tableBilSttnDetail.setVisible(true);
            
        }
        return tableBilSttnDetail;
    }

    /**
     * <p>[概 要] ビル状況詳細バッファテーブルを返します。</p>
     * <p>[詳 細] カラムヘッダーを生成します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル状況詳細バッファテーブル
     */
    private BaseTable getBufferTableBilSttnDetail() {

        if (bufferTableBilSttnDetail == null) {

            bufferTableBilSttnDetail = createTable();
            // IV-V1-2-1 変更開始
            // テーブルのサイズと位置を設定
            //bufferTableBilSttnDetail.setLocation(5, 140);
            bufferTableBilSttnDetail.setLocation(0, 0);
            //bufferTableBilSttnDetail.setSize(752, 437);
            // IV-V1-2-1 変更終了
            // テーブルを表示に設定
            bufferTableBilSttnDetail.setVisible(false);
        }
        return bufferTableBilSttnDetail;
    }

    /**
     * <p>[概 要] テーブルを生成して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 生成されたテーブル
     */
    private BaseTable createTable() {

        // IV-V1-2-1 削除開始
        // テーブルを生成
        //BaseTable table = new BaseTable();
        // IV-V1-2-1 削除終了  

        // IV-V1-2-1 追加開始
        // テーブルのデータモデルを生成
        BaseTableDataModel model = new BaseTableDataModel();
        BaseTable table = new BaseTable(model, BilSttnDetailRowGroup.TABLE_COLUMN_WIDTH);
        // IV-V1-2-1 追加終了
        // IV-V1-2-1 削除開始
        // テーブルの行の高さを23ピクセルで設定
        //table.setPixelHeight(JCTableEnum.ALL, 23);

        // セルタイプを設定
        //table.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
        
        // カラムヘッダーを生成
        //IBaseTableRowGroup columnHeader = BilSttnDetailRowGroup.createColumnHeader(this);

        // テーブルにカラムヘッダーを設定
        // table.setColumnHeader(columnHeader, BilSttnDetailRowGroup.TABLE_COLUMN_WIDTH);

        //カラムヘッダのスパン(マージ)を設定します。
        //table.addSpannedRange(new JCCellRange(0, 0, 2, 0));
        //table.addSpannedRange(new JCCellRange(0, 1, 2, 1));
        //table.addSpannedRange(new JCCellRange(0, 2, 2, 2));
        //table.addSpannedRange(new JCCellRange(0, 3, 0, 3));
        //table.addSpannedRange(new JCCellRange(0, 4, 2, 4));
        //table.addSpannedRange(new JCCellRange(0, 5, 0, 8));
        //table.addSpannedRange(new JCCellRange(1, 5, 2, 5));
        //table.addSpannedRange(new JCCellRange(1, 6, 2, 6));
        //table.addSpannedRange(new JCCellRange(1, 7, 2, 7));
        //table.addSpannedRange(new JCCellRange(1, 8, 2, 8));
        // IV-V1-2-1 削除終了
        // テーブルにマウスリスナを登録
        // CWK2-0050 PT3 削除行
//        BilSttnDetailMouseAdapter mouseAdapter = new BilSttnDetailMouseAdapter(this);
        table.addMouseListener(mouseAdapter);
        // CWK2-0050 PT3 削除行
//        table.getDataSource().addTableDataListener(mouseAdapter.createTableDataListener());

        return table;
    }

    /**
     * <p>[概 要] 閉じるボタンを返します。</p>
     * <p>[詳 細] 閉じるボタン専用のアクションリスナーを登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 閉じるボタン
     */
    private BaseButton getButtonClose() {

        if (buttonClose == null) {

            buttonClose = new BaseButton("閉じる");
            buttonClose.setLocation(620, 5);
            // 閉じるボタン専用のアクションリスナーを登録
            buttonClose.addActionListener(new CloseButtonActionAdapter(this));
        }
        return buttonClose;
    }

    /**
     * <p>[概 要] 並べ替えボタンを押下すると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    private void buttonSortActionPerformed(ActionEvent e) {

        // 並べ替え条件入力画面を生成
        sortCondInputCL = new SortCondInputCL(this, LIST_ITEM_VALUE);
        // 並べ替え条件入力画面を表示
        sortCondInputCL.displaySortCondInput();
    }

    /**
     * <p>[概 要] 印刷ボタンを押下すると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    private void buttonPrintActionPerformed(ActionEvent e) {

        // xml 作成処理
        String xml = getXml(bilInfo, getVisibleTable().getSnapShotGroupRowList());

        // xml → html 変換処理
        String html = null;
        try {

            html = XsltHelper.transform(xml, XslFileNameConstants.PC_XSL_MONITOR_07);
        } catch (XsltHelperException exception) {

            // システム異常ログを出力
            writeFatalErroLog(ID_OUTPUT_ERROR, exception);

            // 画面終了フラグを未終了に設定
            setFrameEndFlag(false);

            // エラーダイアログを表示
            showErrorDialog(ID_OUTPUT_ERROR);
            return;
        }

        // html ファイル出力処理
        FileOutputStream fos = null;
        String path = null;
        try {

            // ファイル名の取得
            String filename = FileNameMaker.makeHtmlFileName(FUNCTION_NAME);

            // ファイルを出力するディレクトリのチェック
            File f = new File(ClientCommonPathConstants.HTML_PATH);
            if (!f.exists()) {

                // ディレクトリが存在しなければ作成
                f.mkdirs();
            }

            path = ClientCommonPathConstants.HTML_PATH + ClientUtil.FILE_SEPARATOR + filename;
            // FileOutputStream
            fos = new FileOutputStream(path);
            fos.write(html.getBytes());
        } catch (FileNotFoundException exception) {

            // システム異常ログを出力
            writeFatalErroLog(ID_OUTPUT_ERROR, exception);

            // 画面終了フラグを未終了に設定
            setFrameEndFlag(false);

            // エラーダイアログを表示
            showErrorDialog(ID_OUTPUT_ERROR);
        } catch (IOException exception) {

            // システム異常ログを出力
            writeFatalErroLog(ID_OUTPUT_ERROR, exception);

            // 画面終了フラグを未終了に設定
            setFrameEndFlag(false);

            // エラーダイアログを表示
            showErrorDialog(ID_OUTPUT_ERROR);
        } finally {

            if (fos != null) {

                try {

                    fos.close();
                } catch (IOException exception) {

                    // システム異常ログを出力
                    writeFatalErroLog(ID_OUTPUT_ERROR, exception);

                    // 画面終了フラグを未終了に設定
                    setFrameEndFlag(false);

                    // エラーダイアログを表示
                    showErrorDialog(ID_OUTPUT_ERROR);
                }
            }
        }

        // ブラウザ表示処理
        if (path != null) {

            try {

                HtmlUtil.showie(path);
            } catch (IOException exception) {

                // システム異常ログを出力
                writeFatalErroLog(ID_DISP_ERROR, exception);

                // 画面終了フラグを未終了に設定
                setFrameEndFlag(false);

                // エラーダイアログを表示
                showErrorDialog(ID_DISP_ERROR);
            }
        }
    }

    /**
     * <p>[概 要] ファイル出力ボタンを押下すると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    private void buttonOutPutActionPerformed(ActionEvent e) {

        try {

            //ファイル名の取得
            String filename = FileNameMaker.makeCsvFileName(FUNCTION_NAME);
            List rowList = getVisibleTable().getSnapShotGroupRowList();
            CsvHelper.saveFile(BilSttnDetailCsvWriter.getCsvList(this, rowList), this, filename);
        } catch (CsvHelperException exception) {

            // システム異常ログを出力
            writeFatalErroLog(ID_OUTPUT_ERROR, exception);

            // 画面終了フラグを未終了に設定
            setFrameEndFlag(false);

            // エラーダイアログを表示
            showErrorDialog(ID_OUTPUT_ERROR);
        }
    }

    /**
     * <p>[概 要] 画面表示するXMLを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billInfo     画面が保持するビル情報
     * @param rowGroupList 行グループリスト
     * @return 画面表示するXML
     */
    String getXml(BilSttnDetailBillInfo billInfo, List rowGroupList) {

        // CWK2-0136 MA 追加開始
        if (MHH.isDebug()) {
            MHH.debug("帳票用XML生成処理開始");
        }
        // CWK2-0136 MA 追加終了

        StringBuffer strXml = new StringBuffer();
        // CWK2-0269 SI4 修正開始
        //// XML作成
        //strXml.append("<?xml version=\"1.0\" encoding=\"Shift-JIS\"?>");
        //strXml.append("<syousai>");
        //
        //strXml.append("<bil>");
        //// エリア
        //strXml.append("<area>");
        //strXml.append(billInfo.getXmlSitenNm());
        //strXml.append("</area>");
        //// 県域
        //strXml.append("<keniki>");
        //strXml.append(billInfo.getXmlEigyoNm());
        //strXml.append("</keniki>");
        //// サービスセンタ
        //strXml.append("<sc>");
        //strXml.append(billInfo.getXmlScNm());
        //strXml.append("</sc>");
        //// ビル
        //strXml.append("<bild>");
        //strXml.append(billInfo.getXmlBillNm());
        //strXml.append("</bild>");
        //// ビル読み仮名
        //strXml.append("<yomi>");
        //strXml.append(billInfo.getXmlBillKnm());
        //strXml.append("</yomi>");
        //// 資産管理会社
        //strXml.append("<sisan>");
        //strXml.append(billInfo.getXmlKSisnkaiNm());
        //strXml.append("</sisan>");
        //// ＥＮＧ装置
        //strXml.append("<engsetti>");
        //strXml.append(billInfo.getXmlEngEstabl());
        //strXml.append("</engsetti>");
        //
        //// ■共有警報
        //// 通信異常
        //if (!AKI.isCommTroubleKyoyuFlg()
        //        && (billInfo.getCommTrblCnt() + getSelfCommTrblCnt()
        //                + billInfo.getCommTrblComCnt() + getSelfCommTrblComCnt()) > 0) {
        //    strXml.append("<tuusin>");
        //    strXml.append(COMM_TRBL_CHAR);
        //    strXml.append("</tuusin>");
        //} else {
        //    strXml.append("<tuusin>　</tuusin>");
        //}
        //// 停電
        //if (!AKI.isPowerFailureKyoyuFlg()
        //        && (billInfo.getPowerFailCnt() + getSelfPowerFailCnt()
        //                + billInfo.getPowerFailComCnt() + getSelfPowerFailComCnt()) > 0) {
        //    strXml.append("<teiden>");
        //    strXml.append(POWER_FAILUE_CHAR);
        //    strXml.append("</teiden>");
        //} else {
        //    strXml.append("<teiden>　</teiden>");
        //}
        //// ＥＮＧ警報
        //if (!AKI.isEngineTroubleFlgKyoyuFlg()
        //        && (billInfo.getEngTrblCnt() + getSelfEngTrblCnt()
        //                + billInfo.getEngTrblComCnt() + getSelfEngTrblComCnt()) > 0) {
        //    strXml.append("<eng>");
        //    strXml.append(ENG_TROUBLE_CHAR);
        //    strXml.append("</eng>");
        //} else if (!AKI.isEngineOperationKyoyuFlg()
        //        && (billInfo.getEngOpeCnt() + getSelfEngOpeCnt()
        //                + billInfo.getEngOpeComCnt() + getSelfEngOpeComCnt()) > 0) {
        //    strXml.append("<eng>");
        //    strXml.append(ENG_OPERATION_CHAR);
        //    strXml.append("</eng>");
        //} else {
        //    strXml.append("<eng>　</eng>");
        //}
        //// Ｂ系
        //if (!AKI.isMbKyoyuFlg()
        //        && (billInfo.getBcCnt() + getSelfBcCnt()
        //                + billInfo.getBcComCnt() + getSelfBcComCnt()) > 0) {
        //    strXml.append("<bkei>");
        //    strXml.append(COM_ALARM_B_CHAR);
        //    strXml.append("</bkei>");
        //} else {
        //    strXml.append("<bkei>　</bkei>");
        //}
        //
        //// ■ビル状態
        //// 入局状態
        //if (!AKI.isNyukyokuFlg() && billInfo.getEnterStat() > 0) {
        //    strXml.append("<nyukyoku>");
        //    strXml.append(CHAR_STATUS_ENTER);
        //    strXml.append("</nyukyoku>");
        //} else {
        //    strXml.append("<nyukyoku>　</nyukyoku>");
        //}
        //// 特定作業中
        //if (!AKI.isTokuteiSagyouFlg() && billInfo.getTokuteiOnFlg() == TokuteiFlgConstants.FLAG_ON) {
        //    strXml.append("<tokutei>");
        //    strXml.append(CHAR_TOKUTEI_WORK);
        //    strXml.append("</tokutei>");
        //} else {
        //    strXml.append("<tokutei>　</tokutei>");
        //}
        //strXml.append("</bil>");
        //
        //int rowSize = (rowGroupList != null ? rowGroupList.size() : 0);
        //BilSttnDetailAlarmInfo alarmInfo;
        ////  警報情報の編集処理の警報情報分処理を行う
        //for (int i = 0; i < rowSize; i++) {
        //
        //    // 計測値が表示されるまでに存在する行数を定義する
        //    int rowNumSize = KEISOKUTI_ROW_NO - 1;
        //
        //    // 警報情報を取得
        //    alarmInfo = ((BilSttnDetailRowGroup) rowGroupList.get(i)).getAlarmInfo();
        //    strXml.append("<keihou>");
        //    // フロア
        //    strXml.append("<floor>");
        //    strXml.append(alarmInfo.getXmlNewestFloorNm());
        //    strXml.append("</floor>");
        //    // Ｍ系異常
        //    strXml.append("<mtrbl>");
        //    strXml.append(alarmInfo.getXmlNewestMTroublecFlg());
        //    strXml.append("</mtrbl>");
        //    // 最新試験中
        //    strXml.append("<test>");
        //    strXml.append(alarmInfo.getXmlNewestResikenFlg());
        //    strXml.append("</test>");
        //    // 設備（共有）
        //    strXml.append("<kyouyou>");
        //    strXml.append(alarmInfo.getXmlNewestSotNm1());
        //    strXml.append("</kyouyou>");
        //    // 号器
        //    strXml.append("<gouki>");
        //    strXml.append(alarmInfo.getXmlNewestGoki());
        //    strXml.append("</gouki>");
        //    // 設備（個別）
        //    strXml.append("<kobetu>");
        //    strXml.append(alarmInfo.getXmlNewestSotNm2());
        //    strXml.append("</kobetu>");
        //    // ユニット数
        //    strXml.append("<yunitto>");
        //    strXml.append(alarmInfo.getXmlNewestUnitSu());
        //    strXml.append("</yunitto>");
        //    // 資産管理会社
        //    strXml.append("<kaisya>");
        //    strXml.append(alarmInfo.getXmlNewestSSisnkaiNm());
        //    strXml.append("</kaisya>");
        //    // 資産管理事業所
        //    strXml.append("<jigyousyo>");
        //    strXml.append(alarmInfo.getXmlNewestSisnjgshNm());
        //    strXml.append("</jigyousyo>");
        //    // ＲＥ試験中フラグ
        //    strXml.append("<siken>");
        //    strXml.append(alarmInfo.getXmlNewestSikenFlg());
        //    strXml.append("</siken>");
        //    // 新設中試験モード
        //    strXml.append("<sinsetu>");
        //    strXml.append(alarmInfo.getXmlNewestSinsetuFlg());
        //    strXml.append("</sinsetu>");
        //    // 警報種別名称
        //    strXml.append("<syubetu>");
        //    strXml.append(alarmInfo.getXmlNewestKeihousbtNm());
        //    strXml.append("</syubetu>");
        //    // 警報日時識別
        //    strXml.append("<hassei>");
        //    strXml.append(alarmInfo.getXmlAlarmGenDt());
        //    strXml.append("</hassei>");
        //    // 警報内容
        //    strXml.append("<naiyou>");
        //    strXml.append(alarmInfo.getXmlNewestKeihouNm());
        //    strXml.append("</naiyou>");
        //    // 対応分類名称
        //    strXml.append("<bunnrui>");
        //    strXml.append(alarmInfo.getXmlNewestTaioubunruiNm());
        //    strXml.append("</bunnrui>");
        //
        //    // 計測値の編集処理
        //    List measList = alarmInfo.getGenMeasValInfoList();
        //    int measSize = (measList != null ? measList.size() : 0);
        //    if (measSize > 0) {
        //        strXml.append("<jyouhou>");
        //        BilSttnDetailMeasValInfo measInfo;
        //        for (int j = 0; j < measSize; j++) {
        //            // 計測値情報の取得
        //            measInfo = (BilSttnDetailMeasValInfo) measList.get(j);
        //
        //            strXml.append("<jyouhou_s>");
        //
        //            String measValue;
        //            // 計測内容名称設定
        //            // 計測値取得
        //            String[] measValueDisp = measInfo.getTableMeasValue(
        //                    alarmInfo.getKeihoSibtCd(),
        //                    alarmInfo.getSotiIfCd(),
        //                    alarmInfo.getNewestTm1Value(),
        //                    alarmInfo.getNewestTm2Value());
        //
        //            // 1行目計測値設定
        //            measValue = measValueDisp[0];
        //            strXml.append(SingleSpaceReplace.replace(measValue));
        //
        //            // 行のサイズを１加算
        //            rowNumSize++;
        //            strXml.append("</jyouhou_s>");
        //
        //            // 2行目が計測値nullでない場合
        //            if (measValueDisp[1] != null) {
        //                // 2行目計測値設定
        //                strXml.append("<jyouhou_s>");
        //                strXml.append(SingleSpaceReplace.replace(measValueDisp[1]));
        //
        //                rowNumSize++;
        //                strXml.append("</jyouhou_s>");
        //            }
        //        }
        //        strXml.append("</jyouhou>");
        //
        //    } else {
        //
        //        String[] measValueDisp = TextHelper.createTimeThrhld(
        //                alarmInfo.getKeihoSibtCd(),
        //                alarmInfo.getSotiIfCd(),
        //                alarmInfo.getNewestSetteisbtCd1(),
        //                alarmInfo.getNewestTm1Value(),
        //                alarmInfo.getNewestSetteisbtCd2(),
        //                alarmInfo.getNewestTm2Value());
        //
        //        strXml.append("<jyouhou>");
        //        for (int j = 0; j < measValueDisp.length; j++) {
        //            // 計測値がnullの場合は以降もnullのはずなので処理を抜ける
        //            if (measValueDisp[j] == null) {
        //                break;
        //            }
        //            strXml.append("<jyouhou_s>");
        //            // 計測値設定
        //            strXml.append(SingleSpaceReplace.replace(measValueDisp[j]));
        //            strXml.append("</jyouhou_s>");
        //            // 行のサイズを１加算
        //            rowNumSize++;
        //        }
        //        strXml.append("</jyouhou>");
        //    }
        //
        //    // ROWNUM
        //    strXml.append("<rownum>");
        //    strXml.append(rowNumSize > MIN_ROW_SIZE ? rowNumSize : MIN_ROW_SIZE);
        //    strXml.append("</rownum>");
        //
        //    // 診断グループ識別（発生）
        //    strXml.append("<sindan>");
        //    strXml.append(alarmInfo.getXmlGenShindanG());
        //    strXml.append("</sindan>");
        //    // 警報マスク中フラグ
        //    strXml.append("<keihou>");
        //    strXml.append(alarmInfo.getXmlNewestKeihoMskcFlg());
        //    strXml.append("</keihou>");
        //    // 停電マスク中フラグ
        //    strXml.append("<teiden>");
        //    strXml.append(alarmInfo.getXmlNewestTidenmskcFlg());
        //    strXml.append("</teiden>");
        //    // 多発警報マスク中フラグ
        //    strXml.append("<tahatu>");
        //    strXml.append(alarmInfo.getXmlNewestManyMaskFlg());
        //    strXml.append("</tahatu>");
        //    // 遠隔試験中フラグ
        //    strXml.append("<ensi>");
        //    strXml.append(alarmInfo.getXmlNewestEnsikenFlg());
        //    strXml.append("</ensi>");
        //
        //    strXml.append("</keihou>");
        //
        //}
        //strXml.append("</syousai>");

        // XML作成
        strXml.append("<?xml version=\"1.0\" encoding=\"Shift-JIS\"?>");
        strXml.append("<syousai>");

        // CWK2-0136 MA 修正開始
        //strXml.append("<bil>");
        //// エリア
        //strXml.append("<area>");
        //strXml.append(XMLUtil.createCDATASection(billInfo.getXmlSitenNm()));
        //strXml.append("</area>");
        //// 県域
        //strXml.append("<keniki>");
        //strXml.append(XMLUtil.createCDATASection(billInfo.getXmlEigyoNm()));
        //strXml.append("</keniki>");
        //// サービスセンタ
        //strXml.append("<sc>");
        //strXml.append(XMLUtil.createCDATASection(billInfo.getXmlScNm()));
        //strXml.append("</sc>");
        //// ビル
        //strXml.append("<bild>");
        //strXml.append(XMLUtil.createCDATASection(billInfo.getXmlBillNm()));
        //strXml.append("</bild>");
        //// ビル読み仮名
        //strXml.append("<yomi>");
        //strXml.append(XMLUtil.createCDATASection(billInfo.getXmlBillKnm()));
        //strXml.append("</yomi>");
        //// 資産管理会社
        //strXml.append("<sisan>");
        //strXml.append(XMLUtil.createCDATASection(billInfo.getXmlKSisnkaiNm()));
        //strXml.append("</sisan>");
        //// ＥＮＧ装置
        //strXml.append("<engsetti>");
        //strXml.append(XMLUtil.createCDATASection(billInfo.getXmlEngEstabl()));
        //strXml.append("</engsetti>");
        //
        //// ■共有警報
        //// 通信異常
        //if (!AKI.isCommTroubleKyoyuFlg()
        //        && (billInfo.getCommTrblCnt() + getSelfCommTrblCnt()
        //                + billInfo.getCommTrblComCnt() + getSelfCommTrblComCnt()) > 0) {
        //    strXml.append("<tuusin>");
        //    strXml.append(COMM_TRBL_CHAR);
        //    strXml.append("</tuusin>");
        //} else {
        //    strXml.append("<tuusin>　</tuusin>");
        //}
        //// 停電
        //if (!AKI.isPowerFailureKyoyuFlg()
        //        && (billInfo.getPowerFailCnt() + getSelfPowerFailCnt()
        //                + billInfo.getPowerFailComCnt() + getSelfPowerFailComCnt()) > 0) {
        //    strXml.append("<teiden>");
        //    strXml.append(POWER_FAILUE_CHAR);
        //    strXml.append("</teiden>");
        //} else {
        //    strXml.append("<teiden>　</teiden>");
        //}
        //// ＥＮＧ警報
        //if (!AKI.isEngineTroubleFlgKyoyuFlg()
        //        && (billInfo.getEngTrblCnt() + getSelfEngTrblCnt()
        //                + billInfo.getEngTrblComCnt() + getSelfEngTrblComCnt()) > 0) {
        //    strXml.append("<eng>");
        //    strXml.append(ENG_TROUBLE_CHAR);
        //    strXml.append("</eng>");
        //} else if (!AKI.isEngineOperationKyoyuFlg()
        //        && (billInfo.getEngOpeCnt() + getSelfEngOpeCnt()
        //                + billInfo.getEngOpeComCnt() + getSelfEngOpeComCnt()) > 0) {
        //    strXml.append("<eng>");
        //    strXml.append(ENG_OPERATION_CHAR);
        //    strXml.append("</eng>");
        //} else {
        //    strXml.append("<eng>　</eng>");
        //}
        //// Ｂ系
        //if (!AKI.isMbKyoyuFlg()
        //        && (billInfo.getBcCnt() + getSelfBcCnt()
        //                + billInfo.getBcComCnt() + getSelfBcComCnt()) > 0) {
        //    strXml.append("<bkei>");
        //    strXml.append(COM_ALARM_B_CHAR);
        //    strXml.append("</bkei>");
        //} else {
        //    strXml.append("<bkei>　</bkei>");
        //}
        //
        //// ■ビル状態
        //// 入局状態
        //if (!AKI.isNyukyokuFlg() && billInfo.getEnterStat() > 0) {
        //    strXml.append("<nyukyoku>");
        //    strXml.append(CHAR_STATUS_ENTER);
        //    strXml.append("</nyukyoku>");
        //} else {
        //    strXml.append("<nyukyoku>　</nyukyoku>");
        //}
        //// 特定作業中
        //if (!AKI.isTokuteiSagyouFlg() && billInfo.getTokuteiOnFlg() == TokuteiFlgConstants.FLAG_ON) {
        //    strXml.append("<tokutei>");
        //    strXml.append(CHAR_TOKUTEI_WORK);
        //    strXml.append("</tokutei>");
        //} else {
        //    strXml.append("<tokutei>　</tokutei>");
        //}
        //strXml.append("</bil>");
        //
        //int rowSize = (rowGroupList != null ? rowGroupList.size() : 0);
        //BilSttnDetailAlarmInfo alarmInfo;
        //
        ////  警報情報の編集処理の警報情報分処理を行う
        //for (int i = 0; i < rowSize; i++) {
        //
        //    // 計測値が表示されるまでに存在する行数を定義する
        //    int rowNumSize = KEISOKUTI_ROW_NO - 1;
        //
        //    // 警報情報を取得
        //    alarmInfo = ((BilSttnDetailRowGroup) rowGroupList.get(i)).getAlarmInfo();
        //    strXml.append("<keihou>");
        //    // フロア
        //    strXml.append("<floor>");
        //    strXml.append(XMLUtil.createCDATASection(alarmInfo.getXmlNewestFloorNm()));
        //    strXml.append("</floor>");
        //    // Ｍ系異常
        //    strXml.append("<mtrbl>");
        //    strXml.append(XMLUtil.createCDATASection(alarmInfo.getXmlNewestMTroublecFlg()));
        //    strXml.append("</mtrbl>");
        //    // 最新試験中
        //    strXml.append("<test>");
        //    strXml.append(XMLUtil.createCDATASection(alarmInfo.getXmlNewestResikenFlg()));
        //    strXml.append("</test>");
        //    // 設備（共有）
        //    strXml.append("<kyouyou>");
        //    // getメソッド内の処理で対応済みのためXMLUtil.createCDATASection()不要
        //    strXml.append(alarmInfo.getXmlNewestSotNm1());
        //    strXml.append("</kyouyou>");
        //    // 号器
        //    strXml.append("<gouki>");
        //    // getメソッド内の処理で対応済みのためXMLUtil.createCDATASection()不要
        //    strXml.append(alarmInfo.getXmlNewestGoki());
        //    strXml.append("</gouki>");
        //    // 設備（個別）
        //    strXml.append("<kobetu>");
        //    strXml.append(XMLUtil.createCDATASection(alarmInfo.getXmlNewestSotNm2()));
        //    strXml.append("</kobetu>");
        //    // ユニット数
        //    strXml.append("<yunitto>");
        //    // getメソッド内の処理で対応済みのためXMLUtil.createCDATASection()不要
        //    strXml.append(alarmInfo.getXmlNewestUnitSu());
        //    strXml.append("</yunitto>");
        //    // 資産管理会社
        //    strXml.append("<kaisya>");
        //    strXml.append(XMLUtil.createCDATASection(alarmInfo.getXmlNewestSSisnkaiNm()));
        //    strXml.append("</kaisya>");
        //    // 資産管理事業所
        //    strXml.append("<jigyousyo>");
        //    strXml.append(XMLUtil.createCDATASection(alarmInfo.getXmlNewestSisnjgshNm()));
        //    strXml.append("</jigyousyo>");
        //    // ＲＥ試験中フラグ
        //    strXml.append("<siken>");
        //    strXml.append(XMLUtil.createCDATASection(alarmInfo.getXmlNewestSikenFlg()));
        //    strXml.append("</siken>");
        //    // 新設中試験モード
        //    strXml.append("<sinsetu>");
        //    strXml.append(XMLUtil.createCDATASection(alarmInfo.getXmlNewestSinsetuFlg()));
        //    strXml.append("</sinsetu>");
        //    // 警報種別名称
        //    strXml.append("<syubetu>");
        //    // getメソッド内の処理で対応済みのためXMLUtil.createCDATASection()不要
        //    strXml.append(alarmInfo.getXmlNewestKeihousbtNm());
        //    strXml.append("</syubetu>");
        //    // 警報日時識別
        //    strXml.append("<hassei>");
        //    // getメソッド内の処理で対応済みのためXMLUtil.createCDATASection()不要
        //    strXml.append(alarmInfo.getXmlAlarmGenDt());
        //    strXml.append("</hassei>");
        //    // 警報内容
        //    strXml.append("<naiyou>");
        //    strXml.append(XMLUtil.createCDATASection(alarmInfo.getXmlNewestKeihouNm()));
        //    strXml.append("</naiyou>");
        //    // 対応分類名称
        //    strXml.append("<bunnrui>");
        //    strXml.append(XMLUtil.createCDATASection(alarmInfo.getXmlNewestTaioubunruiNm()));
        //    strXml.append("</bunnrui>");
        //
        //    // 計測値の編集処理
        //    List measList = alarmInfo.getGenMeasValInfoList();
        //    int measSize = (measList != null ? measList.size() : 0);
        //    if (measSize > 0) {
        //        strXml.append("<jyouhou>");
        //        BilSttnDetailMeasValInfo measInfo;
        //        for (int j = 0; j < measSize; j++) {
        //            // 計測値情報の取得
        //            measInfo = (BilSttnDetailMeasValInfo) measList.get(j);
        //
        //            strXml.append("<jyouhou_s>");
        //
        //            String measValue;
        //            // 計測内容名称設定
        //            // 計測値取得
        //            String[] measValueDisp = measInfo.getTableMeasValue(
        //                    alarmInfo.getKeihoSibtCd(),
        //                    alarmInfo.getSotiIfCd(),
        //                    alarmInfo.getNewestTm1Value(),
        //                    alarmInfo.getNewestTm2Value());
        //
        //            // 1行目計測値設定
        //            measValue = measValueDisp[0];
        //            strXml.append(SingleSpaceReplace.replace(measValue));
        //
        //            // 行のサイズを１加算
        //            rowNumSize++;
        //            strXml.append("</jyouhou_s>");
        //
        //            // 2行目が計測値nullでない場合
        //            if (measValueDisp[1] != null) {
        //                // 2行目計測値設定
        //                strXml.append("<jyouhou_s>");
        //                strXml.append(SingleSpaceReplace.replace(measValueDisp[1]));
        //
        //                rowNumSize++;
        //                strXml.append("</jyouhou_s>");
        //            }
        //        }
        //        strXml.append("</jyouhou>");
        //
        //    } else {
        //
        //        String[] measValueDisp = TextHelper.createTimeThrhld(
        //                alarmInfo.getKeihoSibtCd(),
        //                alarmInfo.getSotiIfCd(),
        //                alarmInfo.getNewestSetteisbtCd1(),
        //                alarmInfo.getNewestTm1Value(),
        //                alarmInfo.getNewestSetteisbtCd2(),
        //                alarmInfo.getNewestTm2Value());
        //
        //        strXml.append("<jyouhou>");
        //        for (int j = 0; j < measValueDisp.length; j++) {
        //            // 計測値がnullの場合は以降もnullのはずなので処理を抜ける
        //            if (measValueDisp[j] == null) {
        //                break;
        //            }
        //            strXml.append("<jyouhou_s>");
        //            // 計測値設定
        //            strXml.append(SingleSpaceReplace.replace(measValueDisp[j]));
        //            strXml.append("</jyouhou_s>");
        //            // 行のサイズを１加算
        //            rowNumSize++;
        //        }
        //        strXml.append("</jyouhou>");
        //    }
        //
        //    // ROWNUM
        //    strXml.append("<rownum>");
        //    strXml.append(rowNumSize > MIN_ROW_SIZE ? rowNumSize : MIN_ROW_SIZE);
        //    strXml.append("</rownum>");
        //
        //    // 診断グループ識別（発生）
        //    strXml.append("<sindan>");
        //    strXml.append(XMLUtil.createCDATASection(alarmInfo.getXmlGenShindanG()));
        //    strXml.append("</sindan>");
        //    // 警報マスク中フラグ
        //    strXml.append("<keihou>");
        //    strXml.append(XMLUtil.createCDATASection(alarmInfo.getXmlNewestKeihoMskcFlg()));
        //    strXml.append("</keihou>");
        //    // 停電マスク中フラグ
        //    strXml.append("<teiden>");
        //    strXml.append(XMLUtil.createCDATASection(alarmInfo.getXmlNewestTidenmskcFlg()));
        //    strXml.append("</teiden>");
        //    // 多発警報マスク中フラグ
        //    strXml.append("<tahatu>");
        //    strXml.append(XMLUtil.createCDATASection(alarmInfo.getXmlNewestManyMaskFlg()));
        //    strXml.append("</tahatu>");
        //    // 遠隔試験中フラグ
        //    strXml.append("<ensi>");
        //    strXml.append(XMLUtil.createCDATASection(alarmInfo.getXmlNewestEnsikenFlg()));
        //    strXml.append("</ensi>");
        //
        //    strXml.append("</keihou>");
        //
        //}

        int rowSize = (rowGroupList != null ? rowGroupList.size() : 0);
        BilSttnDetailAlarmInfo alarmInfo;
        int addRowCnt = 0;

        strXml.append("<page>");
        setBillTag(strXml, billInfo);
        strXml.append("<keiho>");
        strXml.append("<keihou_header/>");
        strXml.append("<keihou_detail>");

        // 警報情報の編集処理の警報情報分処理を行う
        for (int i = 0; i < rowSize; i++) {

            // １レコード当たりの行数
            int rowLineCnt = 0;
            // １レコードで規定行数を超えているかを判定するフラグ
            boolean lineOverFlg = false;

            // 警報情報を取得
            alarmInfo = ((BilSttnDetailRowGroup) rowGroupList.get(i)).getAlarmInfo();

            // 計測情報の件数取得
            int measValLineCnt = alarmInfo.getGenMeasValInfoList().size();

            // １レコードの行数取得
            rowLineCnt = getRowCnt(alarmInfo, measValLineCnt);

            if (MHH.isDebug()) {
                MHH.debug("レコード数：" + rowLineCnt);
            }

            // １レコードで１頁を超えていないかチェックする
            if (rowLineCnt > PAGE_LINE) {
                if (MHH.isDebug()) {
                    MHH.debug("頁越：" + (i + 1) + "頁");
                }
                lineOverFlg = true;
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("頁内：" + (i + 1) + "頁");
                }
                lineOverFlg = false;
            }

            // 行数を加算
            addRowCnt += rowLineCnt;

            // 加算後の行数が規定行数を超えている場合は改頁し、次頁から始める。
            if (addRowCnt > PAGE_LINE && rowLineCnt < PAGE_LINE) {

                if (MHH.isDebug()) {
                    MHH.debug("頁：" + (i + 1) + "頁");
                }
                // 改頁処理
                pageBreak(strXml, billInfo);
                // 行数設定
                addRowCnt = rowLineCnt;

            // 加算する行数も規定行を超えている場合は規定行以下になるまで減算する。
            } else if (addRowCnt > PAGE_LINE && rowLineCnt >= PAGE_LINE) {

                // 初回頁以外は警報詳細情報タグを開く。
                if (i != 0) {
                    if (MHH.isDebug()) {
                        MHH.debug("開始頁" + (i + 1) + "頁");
                    }
                    // 改頁処理
                    pageBreak(strXml, billInfo);
                }

                // 加算する行数が規定行以下になるまで減算する。
                int divCnt = rowLineCnt / PAGE_LINE;
                addRowCnt = rowLineCnt * divCnt;

            } else {
                // 初回頁以外は警報詳細情報タグを開く。
                if (i != 0) {

                    if (MHH.isDebug()) {
                        MHH.debug("開始頁" + (i + 1) + "頁");
                    }
                    strXml.append("<keihou_detail>");
                }
            }

            // 1レコードが規定行数を超えている場合
            if (lineOverFlg) {
                // 変数の宣言
                int retryCnt = rowLineCnt / PAGE_LINE + 1;  // 1レコードが跨る頁数(少なくとも1以上の値になる)
                int holdCnt = 0;                            // 頁跨りが生じたときのループ開始位置

                // 行数が１頁分ちょうどの場合は減算します。
                int wkCnt = rowLineCnt % PAGE_LINE;
                if (wkCnt == 0) {
                    retryCnt--;
                }
                // 頁跨り分繰り返す
                for (int j = 0; j < retryCnt; j++) {
                    // 単一階層タグを設定
                    if (j == 0) {
                        // 1レコードの初回頁のみ単一階層タグを設定する。
                        setSingleTag(true, strXml, alarmInfo);
                        // 複数階層タグを設定
                        holdCnt = setMultiTagOver(strXml, alarmInfo, measValLineCnt, holdCnt, j, PAGE_LINE - 3);

                    } else {
                        if (MHH.isDebug()) {
                            MHH.debug("頁跨り2ページ目以降");
                            MHH.debug("ホールド値" + holdCnt);
                            MHH.debug("件数" + holdCnt);
                        }
                        strXml.append("</keihou_detail>");
                        // 改頁処理
                        pageBreak(strXml, billInfo);
                        // 1レコードの2頁以降はタグのみ設定する。
                        setSingleTag(false, strXml, alarmInfo);
                        // 複数階層タグを設定
                        holdCnt = setMultiTagOver(strXml, alarmInfo, measValLineCnt, holdCnt, j, PAGE_LINE);
                    }
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("規定行以内");
                }
                // 編集処理
                // 単一階層タグ設定
                setSingleTag(true, strXml, alarmInfo);
                // 複数階層タグ設定
                setMultiTagIn(strXml, alarmInfo, measValLineCnt);
            }

            // 最終頁以外は警報詳細情報タグを閉じる。
            if (i != rowSize - 1) {
                if (MHH.isDebug()) {
                    MHH.debug("〆頁" + (i + 1) + "頁");
                }

                strXml.append("</keihou_detail>");
            }
        }

        strXml.append("</keihou_detail>");
        strXml.append("</keiho>");
        strXml.append("</page>");
        // CWK2-0136 MA 修正終了

        strXml.append("</syousai>");
        // CWK2-0269 SI4 修正終了

        // CWK2-0136 MA 追加開始
        if (MHH.isDebug()) {
            MHH.debug("ビル状況詳細XML情報 = " + strXml.toString());
        }
        // CWK2-0136 MA 追加終了

        return strXml.toString();
    }

    /**
     * <p>[概 要] 計測情報から1レコード分の行数を返します。</p>
     * <p>[詳 細] 規定行数より計測情報の行数が多い場合は計測情報の行数を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0136 MA 対応により追加</p>
     * @param alarmInfo 警報情報
     * @param genMeasValueListCount 計測情報件数
     * @return 1レコード当たりの行数
     */
    private int getRowCnt(
            BilSttnDetailAlarmInfo alarmInfo,
            int genMeasValueListCount) {

        // 行数カウンタ
        int rowNumSize = KEISOKUTI_ROW_NO - 1;

        if (genMeasValueListCount > 0) {

            for (int i = 0; i < genMeasValueListCount; i++) {

                BilSttnDetailMeasValInfo measValueList
                        = (BilSttnDetailMeasValInfo) alarmInfo.getGenMeasValInfoList().get(i);

                // 計測値取得
                String[] measValueDisp = measValueList.getTableMeasValue(
                        alarmInfo.getKeihoSibtCd(),
                        alarmInfo.getSotiIfCd(),
                        alarmInfo.getNewestTm1Value(),
                        alarmInfo.getNewestTm2Value());

                // 1行目計測値設定
                rowNumSize++;
                // 2行目が計測値nullでない場合
                if (measValueDisp[1] != null) {
                    rowNumSize++;
                }
            }

        } else {

            String[] measValueDisp = TextHelper.createTimeThrhld(
                    alarmInfo.getKeihoSibtCd(),
                    alarmInfo.getSotiIfCd(),
                    alarmInfo.getNewestSetteisbtCd1(),
                    alarmInfo.getNewestTm1Value(),
                    alarmInfo.getNewestSetteisbtCd2(),
                    alarmInfo.getNewestTm2Value());

            for (int i = 0; i < measValueDisp.length; i++) {
                // 計測値がnullの場合は以降もnullのはずなので処理を抜ける
                if (measValueDisp[i] == null) {
                    break;
                }
                rowNumSize++;
            }
        }

        // １明細分の行数設定
        return rowNumSize > MIN_ROW_SIZE ? rowNumSize : MIN_ROW_SIZE;
    }

    /**
     * <p>[概 要] 改頁処理のXML情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0136 MA 対応により追加</p>
     * @param strXml XML
     * @param billInfo ビル情報
     */
    private void pageBreak(StringBuffer strXml, BilSttnDetailBillInfo billInfo) {

        strXml.append("</keiho>");
        strXml.append("<pagebreak1/>");
        strXml.append("</page>");
        strXml.append("<page>");
        setBillTag(strXml, billInfo);
        strXml.append("<keiho>");
        strXml.append("<keihou_header/>");
        strXml.append("<keihou_detail>");
    }

    /**
     * <p>[概 要] ビルタグの設定をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0136 MA 対応により追加</p>
     * @param strXml XML
     * @param billInfo ビル情報
     */
    private void setBillTag(StringBuffer strXml,
            BilSttnDetailBillInfo billInfo) {

        strXml.append("<bil>");
        // エリア
        strXml.append("<area>");
        strXml.append(XMLUtil.createCDATASection(billInfo.getXmlSitenNm()));
        strXml.append("</area>");
        // 県域
        strXml.append("<keniki>");
        strXml.append(XMLUtil.createCDATASection(billInfo.getXmlEigyoNm()));
        strXml.append("</keniki>");
        // サービスセンタ
        strXml.append("<sc>");
        strXml.append(XMLUtil.createCDATASection(billInfo.getXmlScNm()));
        strXml.append("</sc>");
        // ビル
        strXml.append("<bild>");
        strXml.append(XMLUtil.createCDATASection(billInfo.getXmlBillNm()));
        strXml.append("</bild>");
        // ビル読み仮名
        strXml.append("<yomi>");
        strXml.append(XMLUtil.createCDATASection(billInfo.getXmlBillKnm()));
        strXml.append("</yomi>");
        // 資産管理会社
        strXml.append("<sisan>");
        strXml.append(XMLUtil.createCDATASection(billInfo.getXmlKSisnkaiNm()));
        strXml.append("</sisan>");
        // ＥＮＧ装置
        strXml.append("<engsetti>");
        strXml.append(XMLUtil.createCDATASection(billInfo.getXmlEngEstabl()));
        strXml.append("</engsetti>");

        // ■共有警報
        // 通信異常
        if (!AKI.isCommTroubleKyoyuFlg()
                && (billInfo.getCommTrblCnt() + getSelfCommTrblCnt()
                        + billInfo.getCommTrblComCnt() + getSelfCommTrblComCnt()) > 0) {
            strXml.append("<tuusin>");
            strXml.append(COMM_TRBL_CHAR);
            strXml.append("</tuusin>");
        } else {
            strXml.append("<tuusin>　</tuusin>");
        }
        // 停電
        if (!AKI.isPowerFailureKyoyuFlg()
                && (billInfo.getPowerFailCnt() + getSelfPowerFailCnt()
                        + billInfo.getPowerFailComCnt() + getSelfPowerFailComCnt()) > 0) {
            strXml.append("<teiden>");
            strXml.append(POWER_FAILUE_CHAR);
            strXml.append("</teiden>");
        } else {
            strXml.append("<teiden>　</teiden>");
        }
        // ＥＮＧ警報
        if (!AKI.isEngineTroubleFlgKyoyuFlg()
                && (billInfo.getEngTrblCnt() + getSelfEngTrblCnt()
                        + billInfo.getEngTrblComCnt() + getSelfEngTrblComCnt()) > 0) {
            strXml.append("<eng>");
            strXml.append(ENG_TROUBLE_CHAR);
            strXml.append("</eng>");
        } else if (!AKI.isEngineOperationKyoyuFlg()
                && (billInfo.getEngOpeCnt() + getSelfEngOpeCnt()
                        + billInfo.getEngOpeComCnt() + getSelfEngOpeComCnt()) > 0) {
            strXml.append("<eng>");
            strXml.append(ENG_OPERATION_CHAR);
            strXml.append("</eng>");
        } else {
            strXml.append("<eng>　</eng>");
        }
        // Ｂ系
        if (!AKI.isMbKyoyuFlg()
                && (billInfo.getBcCnt() + getSelfBcCnt()
                        + billInfo.getBcComCnt() + getSelfBcComCnt()) > 0) {
            strXml.append("<bkei>");
            strXml.append(COM_ALARM_B_CHAR);
            strXml.append("</bkei>");
        } else {
            strXml.append("<bkei>　</bkei>");
        }

        // ■ビル状態
        // 入局状態
        if (!AKI.isNyukyokuFlg() && billInfo.getEnterStat() > 0) {
            strXml.append("<nyukyoku>");
            strXml.append(CHAR_STATUS_ENTER);
            strXml.append("</nyukyoku>");
        } else {
            strXml.append("<nyukyoku>　</nyukyoku>");
        }
        // 特定作業中
        if (!AKI.isTokuteiSagyouFlg() && billInfo.getTokuteiOnFlg() == TokuteiFlgConstants.FLAG_ON) {
            strXml.append("<tokutei>");
            strXml.append(CHAR_TOKUTEI_WORK);
            strXml.append("</tokutei>");
        } else {
            strXml.append("<tokutei>　</tokutei>");
        }
        strXml.append("</bil>");
    }

    /**
     * <p>[概 要] 単一階層タグの設定をします。</p>
     * <p>[詳 細] 1レコードが2頁に跨る場合は、2頁以降はタグのみ設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0136 MA 対応により追加</p>
     * @param setFlg 1レコードが複数頁にまたがったときに、2頁以降か判定するフラグ
     * @param strXml XML
     * @param alarmInfo 警報情報
     */
    private void setSingleTag(
            boolean setFlg,
            StringBuffer strXml,
            BilSttnDetailAlarmInfo alarmInfo) {

        if (setFlg) {
            // フロア
            strXml.append("<floor>");
            strXml.append(XMLUtil.createCDATASection(alarmInfo.getXmlNewestFloorNm()));
            strXml.append("</floor>");
            // Ｍ系異常
            strXml.append("<mtrbl>");
            strXml.append(XMLUtil.createCDATASection(alarmInfo.getXmlNewestMTroublecFlg()));
            strXml.append("</mtrbl>");
            // 最新試験中
            strXml.append("<test>");
            strXml.append(XMLUtil.createCDATASection(alarmInfo.getXmlNewestResikenFlg()));
            strXml.append("</test>");
            // 設備（共有）
            strXml.append("<kyouyou>");
            strXml.append(alarmInfo.getXmlNewestSotNm1());
            strXml.append("</kyouyou>");
            // 号器
            strXml.append("<gouki>");
            strXml.append(alarmInfo.getXmlNewestGoki());
            strXml.append("</gouki>");
            // 設備（個別）
            strXml.append("<kobetu>");
            strXml.append(XMLUtil.createCDATASection(alarmInfo.getXmlNewestSotNm2()));
            strXml.append("</kobetu>");
            // ユニット数
            strXml.append("<unit>");
            strXml.append(alarmInfo.getXmlNewestUnitSu());
            strXml.append("</unit>");
            // 資産管理会社
            strXml.append("<kaisya>");
            strXml.append(XMLUtil.createCDATASection(alarmInfo.getXmlNewestSSisnkaiNm()));
            strXml.append("</kaisya>");
            // 資産管理事業所
            strXml.append("<jigyousyo>");
            strXml.append(XMLUtil.createCDATASection(alarmInfo.getXmlNewestSisnjgshNm()));
            strXml.append("</jigyousyo>");
            // 試験中フラグ
            strXml.append("<siken>");
            strXml.append(XMLUtil.createCDATASection(alarmInfo.getXmlNewestSikenFlg()));
            strXml.append("</siken>");
            // 新設中試験モード
            strXml.append("<sinsetu>");
            strXml.append(XMLUtil.createCDATASection(alarmInfo.getXmlNewestSinsetuFlg()));
            strXml.append("</sinsetu>");
            // 警報種別名称
            strXml.append("<syubetu>");
            strXml.append(alarmInfo.getXmlNewestKeihousbtNm());
            strXml.append("</syubetu>");
            // 警報日時識別
            strXml.append("<hassei>");
            strXml.append(alarmInfo.getXmlAlarmGenDt());
            strXml.append("</hassei>");
            // 警報内容
            strXml.append("<naiyou>");
            strXml.append(XMLUtil.createCDATASection(alarmInfo.getXmlNewestKeihouNm()));
            strXml.append("</naiyou>");
            // 対応分類名称
            strXml.append("<bunnrui>");
            strXml.append(XMLUtil.createCDATASection(alarmInfo.getXmlNewestTaioubunruiNm()));
            strXml.append("</bunnrui>");
            // 診断グループ識別（発生）
            strXml.append("<sindan>");
            strXml.append(XMLUtil.createCDATASection(alarmInfo.getXmlGenShindanG()));
            strXml.append("</sindan>");
            // 警報マスク中フラグ
            strXml.append("<keihou>");
            strXml.append(XMLUtil.createCDATASection(alarmInfo.getXmlNewestKeihoMskcFlg()));
            strXml.append("</keihou>");
            // 停電マスク中フラグ
            strXml.append("<teiden>");
            strXml.append(XMLUtil.createCDATASection(alarmInfo.getXmlNewestTidenmskcFlg()));
            strXml.append("</teiden>");
            // 多発警報マスク中フラグ
            strXml.append("<tahatu>");
            strXml.append(XMLUtil.createCDATASection(alarmInfo.getXmlNewestManyMaskFlg()));
            strXml.append("</tahatu>");
            // 遠隔試験中フラグ
            strXml.append("<ensi>");
            strXml.append(XMLUtil.createCDATASection(alarmInfo.getXmlNewestEnsikenFlg()));
            strXml.append("</ensi>");
        } else {
            // フロア
            strXml.append("<floor/>");
            // Ｍ系異常
            strXml.append("<mtrbl/>");
            // 最新試験中
            strXml.append("<test/>");
            // 設備（共有）
            strXml.append("<kyouyou/>");
            // 号器
            strXml.append("<gouki/>");
            // 設備（個別）
            strXml.append("<kobetu/>");
            // ユニット数
            strXml.append("<unit/>");
            // 資産管理会社
            strXml.append("<kaisya/>");
            // 資産管理事業所
            strXml.append("<jigyousyo/>");
            // 試験中フラグ
            strXml.append("<siken/>");
            // 新設中試験モード
            strXml.append("<sinsetu/>");
            // 警報種別名称
            strXml.append("<syubetu/>");
            // 警報日時識別
            strXml.append("<hassei/>");
            // 警報内容
            strXml.append("<naiyou/>");
            // 対応分類名称
            strXml.append("<bunnrui/>");
            // 診断グループ識別（発生）
            strXml.append("<sindan>");
            strXml.append(XMLUtil.createCDATASection(FULLSPACE));
            strXml.append("</sindan>");
            // 警報マスク中フラグ
            strXml.append("<keihou>");
            strXml.append(XMLUtil.createCDATASection(FULLSPACE));
            strXml.append("</keihou>");
            // 停電マスク中フラグ
            strXml.append("<teiden>");
            strXml.append(XMLUtil.createCDATASection(FULLSPACE));
            strXml.append("</teiden>");
            // 多発警報マスク中フラグ
            strXml.append("<tahatu>");
            strXml.append(XMLUtil.createCDATASection(FULLSPACE));
            strXml.append("</tahatu>");
            // 遠隔試験中フラグ
            strXml.append("<ensi>");
            strXml.append(XMLUtil.createCDATASection(FULLSPACE));
            strXml.append("</ensi>");
        }
    }

    /**
     * <p>[概 要] 計測情報をXMLタグ情報に設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 1頁に収まるレコード情報のみ設定します。</p>
     * <p>[履 歴] CWK2-0136 MA 対応により追加</p>
     * @param strXml XML
     * @param alarmInfo 警報情報
     * @param genMeasValueListCount 計測情報件数
     * @param holdCnt 頁跨りが生じたときのループ開始位置
     * @param j 頁跨りカウント
     * @param breakCount 改ページ行数
     * @return 頁跨りが生じたときのループ開始位置
     */
    private int setMultiTagOver(StringBuffer strXml,
            BilSttnDetailAlarmInfo alarmInfo,
            int genMeasValueListCount,
            int holdCnt,
            int j,
            int breakCount) {

        // 件数カウント
        int rowNumSize = 0;

        // 繰り返し分の文字列の設定
        if (genMeasValueListCount > 0) {

            strXml.append("<jyouhou>");
            for (int i = holdCnt; i < genMeasValueListCount; i++) {

                BilSttnDetailMeasValInfo measValueList
                        = (BilSttnDetailMeasValInfo) alarmInfo.getGenMeasValInfoList().get(i);

                // 計測値取得
                String[] measValueDisp = measValueList.getTableMeasValue(
                        alarmInfo.getKeihoSibtCd(),
                        alarmInfo.getSotiIfCd(),
                        alarmInfo.getNewestTm1Value(),
                        alarmInfo.getNewestTm2Value());

                strXml.append("<jyouhou_s>");
                // 1行目計測値設定
                strXml.append(SingleSpaceReplace.replace(measValueDisp[0]));
                strXml.append("</jyouhou_s>");
                rowNumSize++;

                if (rowNumSize >= breakCount) {
                    holdCnt = i + 1;
                    break;
                }
                // 2行目が計測値nullでない場合
                if (measValueDisp[1] != null) {

                    strXml.append("<jyouhou_s>");
                    // 2行目計測値設定
                    strXml.append(SingleSpaceReplace.replace(measValueDisp[1]));
                    strXml.append("</jyouhou_s>");
                    rowNumSize++;
                    if (rowNumSize >= breakCount) {
                        holdCnt = i + 1;
                        break;
                    }
                }
            }
            strXml.append("</jyouhou>");

        } else {

            String[] measValueDisp = TextHelper.createTimeThrhld(
                    alarmInfo.getKeihoSibtCd(),
                    alarmInfo.getSotiIfCd(),
                    alarmInfo.getNewestSetteisbtCd1(),
                    alarmInfo.getNewestTm1Value(),
                    alarmInfo.getNewestSetteisbtCd2(),
                    alarmInfo.getNewestTm2Value());

            strXml.append("<jyouhou>");
            for (int i = holdCnt; i < measValueDisp.length; i++) {

                // 計測値がnullの場合は以降もnullのはずなので処理を抜ける
                if (measValueDisp[i] == null) {
                    break;
                }
                strXml.append("<jyouhou_s>");
                // 計測値設定
                strXml.append(SingleSpaceReplace.replace(measValueDisp[i]));
                strXml.append("</jyouhou_s>");
                // 規定行数を超えた場合
                if (i > j * PAGE_LINE) {
                    holdCnt = i + 1;
                    break;
                }
            }
            strXml.append("</jyouhou>");
        }
        return holdCnt;
    }

    /**
     * <p>[概 要] 計測情報をXMLタグ情報に設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 1頁に収まるレコード情報のみ設定します。</p>
     * <p>[履 歴] CWK2-0136 MA 対応により追加</p>
     * @param strXml XML
     * @param alarmInfo 警報情報
     * @param genMeasValueListCount 計測情報件数
     */
    private void setMultiTagIn(StringBuffer strXml,
            BilSttnDetailAlarmInfo alarmInfo,
            int genMeasValueListCount) {

        // 繰り返し分の文字列の設定
        if (genMeasValueListCount > 0) {

            strXml.append("<jyouhou>");
            for (int i = 0; i < genMeasValueListCount; i++) {

                BilSttnDetailMeasValInfo measValueList
                        = (BilSttnDetailMeasValInfo) alarmInfo.getGenMeasValInfoList().get(i);

                strXml.append("<jyouhou_s>");

                // 計測値取得
                String[] measValueDisp = measValueList.getTableMeasValue(
                        alarmInfo.getKeihoSibtCd(),
                        alarmInfo.getSotiIfCd(),
                        alarmInfo.getNewestTm1Value(),
                        alarmInfo.getNewestTm2Value());

                // 1行目計測値設定
                strXml.append(SingleSpaceReplace.replace(measValueDisp[0]));
                strXml.append("</jyouhou_s>");

                // 2行目が計測値nullでない場合
                if (measValueDisp[1] != null) {

                    strXml.append("<jyouhou_s>");
                    // 2行目計測値設定
                    strXml.append(SingleSpaceReplace.replace(measValueDisp[1]));
                    strXml.append("</jyouhou_s>");
                }
            }
            strXml.append("</jyouhou>");

        } else {

            String[] measValueDisp = TextHelper.createTimeThrhld(
                    alarmInfo.getKeihoSibtCd(),
                    alarmInfo.getSotiIfCd(),
                    alarmInfo.getNewestSetteisbtCd1(),
                    alarmInfo.getNewestTm1Value(),
                    alarmInfo.getNewestSetteisbtCd2(),
                    alarmInfo.getNewestTm2Value());

            strXml.append("<jyouhou>");
            for (int j = 0; j < measValueDisp.length; j++) {
                // 計測値がnullの場合は以降もnullのはずなので処理を抜ける
                if (measValueDisp[j] == null) {
                    break;
                }
                strXml.append("<jyouhou_s>");
                // 計測値設定
                strXml.append(SingleSpaceReplace.replace(measValueDisp[j]));
                strXml.append("</jyouhou_s>");
            }
            strXml.append("</jyouhou>");
        }
    }

    /**
     * <p>[概 要] カラムヘッダーの全詳細行表示ボタン又は全詳細行非表示ボタンを押下すると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e          アクションイベント
     * @param hiddenFlag 非表示の場合は true、そうでなければ false
     */
    void buttonAllHiddenChangedActionPerformed(ActionEvent e, boolean hiddenFlag) {

        // 表示されているテーブルを取得
        BaseTable visibleTable = getVisibleTable();

        // IV-V1-2-1 削除行
        // スナップショットを取得
        //List snapshot = visibleTable.getSnapShotGroupRowList();

        // IV-V1-2-1 変更行
        // int maxSize = snapshot.size();
        int maxSize = visibleTable.getBaseTableDataModel().getNumRows();
        
        for (int i = 0; i < maxSize; i++) {

            // IV-V1-2-1 変更行
            // 行グループを取得
            // IBaseTableRowGroup tableRowGroup = (IBaseTableRowGroup) snapshot.get(i);
            IBaseTableRowGroup tableRowGroup = visibleTable.getTableRowGroup(i);
            // 行グループの行数を取得
            int rowCount = tableRowGroup.getGroupRowCount();
            // 行グループの行数を判定(3行以上の場合は、詳細行有り)
            if (BilSttnDetailRowGroup.DISP_ROW_BOUND < rowCount) {

                // 行グループより1番目の行を取得
                IBaseTableRow tablerow = tableRowGroup.getTableRow(0);
                // 1番目の行に詳細行表示ボタン又は詳細行非表示ボタンがある場合
                if (!tablerow.getValueAt(BilSttnDetailRowGroup.CELL_CHANGESHOW_BTN).equals("")) {

                    // 1番目の行より詳細行表示ボタン又は詳細行非表示ボタンを取得
                    BaseButton button = (BaseButton) tablerow.getValueAt(BilSttnDetailRowGroup.CELL_CHANGESHOW_BTN);
                    // IV-V1-2-1 変更開始
                    // 詳細行表示の場合
                    if (!hiddenFlag) {
                      
                        button.setText("▲");
                        
                        // 展開
                        // 行格納処理呼び出し
                        ((BilSttnDetailRowGroup)tableRowGroup).rowOpenAction(rowCount, hiddenFlag, visibleTable);
                        
                        i += (rowCount - 1);
                        
                    } else {

                        button.setText("▼");
                        
                        // 格納
                        // 行展開処理呼び出し
                        ((BilSttnDetailRowGroup)tableRowGroup).rowCloseAction(rowCount, hiddenFlag, visibleTable);
                        
                        i += (rowCount - 1);
                        
                    }
                    // IV-V1-2-1 変更終了
                }

                // IV-V1-2-1 削除開始
                // データヴューを取得
                //BaseTableDataView dataView = (BaseTableDataView) visibleTable.getDataView();
                //int viewRowIndex = dataView.getViewRowIndex(tableRowGroup);
                //if (0 <= viewRowIndex) {

                    //for (int j = BilSttnDetailRowGroup.DISP_ROW_BOUND; j < rowCount; j++) {

                        //int index = viewRowIndex + j;
                        // 行グループより行を取得
                        //tablerow = tableRowGroup.getTableRow(j);
                        // 行の表示フラグを設定
                        //tablerow.setHidden(hiddenFlag);
                        // 行グループの表示フラグを設定
                        //visibleTable.setRowHidden(index, tablerow.isHidden());
                    //}
                //}
                // IV-V1-2-1 削除終了
            }
        }
    }

    /**
     * <p>[概 要] 親画面から遷移パラメータ受け取ります。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bilcp 遷移パラメータ情報
     */
    public void receiveParentParameter(IBilSttnDetailCP bilcp) {
        IBilSttnDetailCP bilCp = bilcp;
        if (bilCp == null) {
            return;
        }
        this.builId = bilCp.getbilId();
        this.eandwOpcDistingCd = bilCp.geteandwOpcDistingCd();
    }

    /**
     * <p>[概 要] 現在表示中のビルIDに設定する。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-04　追加</p>
     * <p>[履 歴] CW22-0193SIバグ修正</p>
     * @param newbilId 設定対象のビルID
     */
    //CW22-0193SI修正開始
    //private void setCurrentBillId(String newbilId) {
    protected void setBillId(String newbilId) {
    //CW22-0193SI修正終了
        this.builId = newbilId;
    }

    /**
     * <p>[概 要] 地図システムから遷移パラメータ受け取ります。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/06/25 II-V1-5-7 削除</p>
     * @param iScrDispReqBo 遷移パラメータ情報
     */
    //public void receiveMapSysParameter(IEmScrDispReqBO iScrDispReqBo) {
    //    // ビルID取得
    //    this.builId = iScrDispReqBo.getBilId();
    //}

    /**
     * <p>[概 要] ビル状況詳細機能の初期情報表示を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-04 削除</p>
     */
//    public void displayBilSttnDetail() {
//
//        // 画面終了フラグを終了に設定
//        setFrameEndFlag(true);
//
//        // 警報キャッシュへ初期読み込みを行うスレッドを生成
//        BilSttnDetailFrameInitThread thread = new BilSttnDetailFrameInitThread(this);
//        // 警報キャッシュへ初期読み込みを行うスレッドを開始
//        thread.start();
//    }

    /**
     * <p>[概 要] ビル状況詳細機能の初期情報表示を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-04 追加</p>
     */
    public synchronized void displayBilSttnDetail() {
        // 画面終了フラグを終了に設定
        setFrameEndFlag(true);
        if (isFirstTimeLoad) {
            // 警報キャッシュへ初期読み込みを行うスレッドを生成
            BilSttnDetailFrameInitThread thread = new BilSttnDetailFrameInitThread(this);
            // 警報キャッシュへ初期読み込みを行うスレッドを開始
            thread.start();
            isFirstTimeLoad = false;
        } else {
            // ビル状況詳細画面テーブルの更新を非同期で行う為のスレッドを生成
            BilSttnDetailTableUpdThread thread = new BilSttnDetailTableUpdThread(this,
                                                                                priorityCode,
                                                                                priorityOrder,
                                                                                this.getBillId(),
                                                                                true,
                                                                                CALL_FUNCTION_OPERATION,
                                                                                false);
            thread.start();
        }
    }
    //v2_2-04　追加終了

    /**
     * <p>[概 要] ビル状況詳細テーブルを初期表示を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRowGroupList  ビル状況詳細機能で使用する行グループリスト
     * @param newPriorityCode  優先されるキーのコード
     * @param newPriorityOrder 優先されるキーの昇順・降順条件
     */
    public void initDispTable(List newRowGroupList,
                              String[] newPriorityCode,
                              boolean[] newPriorityOrder) {

        priorityCode = newPriorityCode;
        priorityOrder = newPriorityOrder;
        // CWK2-0236PT2 削除開始
        //// ビル情報、設備情報更新
        //updateBilStateOfAlarm(newRowGroupList);
        // CWK2-0236PT2 削除終了
        // テーブルの更新
        updBilSttnDetailTable(newRowGroupList);
    }

    /**
     * <p>[概 要] ビル状況詳細テーブルを初期ロードイベントを実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRowGroupList ビル状況詳細機能で使用する行グループリスト
     */
    public void initLoadTable(List newRowGroupList) {

        // CWK2-0236PT2 削除開始
        //// ビル情報、設備情報更新
        //updateBilStateOfAlarm(newRowGroupList);
        // CWK2-0236PT2 削除終了
        // テーブルの更新
        updBilSttnDetailTable(newRowGroupList);
    }

    /**
     * <p>[概 要] ビル状況詳細テーブルを並べ替え処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRowGroupList ビル状況詳細機能で使用する行グループリスト
     */
    public void sortTable(List newRowGroupList) {

        // テーブルの更新
        updBilSttnDetailTable(newRowGroupList);
    }

    /**
     * <p>[概 要] ビル状況詳細テーブルを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRowGroupList ビル状況詳細機能で使用する行グループリスト
     */
    private void updBilSttnDetailTable(List newRowGroupList) {

        // 表示されているテーブル
        final BaseTable visibleTable;
        // バッファテーブル
        final BaseTable bufferTable;

        // ビル状況詳細テーブルが表示されている場合
        if (tableBilSttnDetail.isVisible()) {

            visibleTable = tableBilSttnDetail;
            bufferTable = bufferTableBilSttnDetail;
        } else {

            visibleTable = bufferTableBilSttnDetail;
            bufferTable = tableBilSttnDetail;
        }

        // バッファテーブルに行グループを全て追加
        bufferTable.addTableRowGroups(newRowGroupList);

        try {
            // AWTイベントディスパッチスレッドで非同期的に実行
            SwingUtilities.invokeAndWait(new Runnable() {
                public void run() {
                    visibleTable.setVisible(false);
                    bufferTable.setVisible(true);
                    // IV-V1-2-1 追加行
                    sPane.setViewportView(bufferTable);
                }
            });
        } catch (InterruptedException e) {

            // 対応する必要はありません
        } catch (InvocationTargetException e) {

            // 対応する必要はありません
        }

        // 表示されているテーブルのカラムヘッダー以外の全行を削除
        visibleTable.removeAllData();

        // ボタンを活性化または非活性化
        doEnabledButton();
    }

    /**
     * <p>[概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>[詳 細] テーブルの更新処理で表示したエラーダイアログに関しては、
     *            OKボタン押下または閉じるボタン押下の際に所有者画面を閉じます。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-04 変更</p>
     * <p>[履 歴] CW22-0193SI バグ修正</p>
     * @param answer ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {

        // 画面を終了する場合
        if (isFrameClosed()) {

            // 閉じる実行処理
            closeActionPerformed();
            //v2_2-04 追加開始
        } else {
            //エラーダイアログフラグをセット
            this.setErrorDialogFlg(false);

            //CW22-0193SI 修正開始
            //BilSttnDetailTableUpdThread thread = new BilSttnDetailTableUpdThread(this,
            //                                                                    priorityCode,
            //                                                                    priorityOrder,
            //                                                                    this.getBillId(),
            //                                                                    true,
            //                                                                    CALL_FUNCTION_OPERATION,
            //                                                                    true);
            //thread.start();
            //表示履歴リストの先頭ビルアイテムのビルIDを取得
            String selectedItemBillId =
                ((BilSttnDetailBillComboBoxInfo)this.getBilNameCmbBx().getItemAt(0)).getBillId();
            //ビル状況詳細画面テーブルの更新を非同期で行う為のスレッドを生成
            BilSttnDetailTableUpdThread thread = new BilSttnDetailTableUpdThread(this,
                                                                                priorityCode,
                                                                                priorityOrder,
                                                                                selectedItemBillId,
                                                                                true,
                                                                                CALL_FUNCTION_OPERATION,
                                                                                true);

            thread.start();
            cmbBxItemChangeStopFlg = true;
            //CW22-0193SI 修正終了
      } //v2_2-04 追加終了
    }

    /**
     * <p>[概 要] 画面終了時に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {

        // 監視画面管理よりビル状況詳細画面を削除
        MonitoringScreenManager.getInstance().removeAlarmListener(FUNCTION_ID);

        // フレームを破棄
        dispose();

        instance = null;
    }

    /**
     * <p>[概 要] ビル状況詳細メニューアイテムクリエイターを作成しそれを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル状況詳細メニューアイテム
     */
    public static IFilterMenuItemCreation createFilterPopupMenuItemCreator() {

        BilSttnDetailFilterPopupMenuItemCreator filterPopupMenuItemCreator
            = new BilSttnDetailFilterPopupMenuItemCreator();
        return filterPopupMenuItemCreator;
    }

    /**
     * <p>[概 要] ビル状況詳細の表示、非表示を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/06/25 II-V1-5-7 削除</p>
     * @return 表示(true)、非表示(false)
     */
    //public boolean isCanVisibleMapSys() {
    //
    //    if (MonitoringScreenManager.getInstance().isValid(FUNCTION_ID)) {
    //
    //        return false;
    //    }
    //    return true;
    //}

    /**
     * <p>[概 要] ビル状況詳細の初期表示を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/06/25 II-V1-5-7 削除</p>
     */
    //public void dispMapSys() {
    //
    //    displayBilSttnDetail();
    //}
    /**
     * <p>[概 要] フロアＣＤと装置ＩＤそれぞれに対応した、最新の警報を設定した Map を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRowGroupList ビル状況詳細機能で使用する行グループリスト
     * @return オブジェクト配列（[1]フロアＣＤに対する最新の警報を保持する Map, [2]設備に対する最新の警報を保持する Map）
     *          なお、null が返却されることはありません。
     */
    // IV-V1-2-1 削除開始
//    private Map[] getNewestInfoMap(List newRowGroupList) {
//
//        // テーブルに入れるリストを新しいリストを作成
//        List copyRowGroupList = new ArrayList();
//        // 行グループリストのコピー生成
//        copyRowGroupList.addAll(newRowGroupList);
//
//        // CWK2-0008SP(CWK2-0130SI3) 修正開始
//        //// 並べ替え処理を実行(システムデフォルトソートの並べ替え条件)
//        //BilSttnDetailSystemDefaultSorter.sortSystemdefault(copyRowGroupList);
//
//        // 発生日付の昇順に並べ替え
//        Collections.sort(copyRowGroupList, new BilSttnDetailComparator(new String[]{"03", "00", "00"},
//                                                             new boolean[]{true, true, true}));
//        // CWK2-0008SP(CWK2-0130SI3) 修正終了
//
//        // フロアＣＤに対する最新の警報を保持する Map
//        HashMap newestReMap = new HashMap();
//        // 設備に対する最新の警報を保持する Map
//        HashMap newestSetsubiMap = new HashMap();
//        // 返却用オブジェクトの生成
//        Map[] returnMap = new HashMap[] {newestReMap, newestSetsubiMap};
//
//        BilSttnDetailRowGroup beforRowGroup;
//        BilSttnDetailAlarmInfo beforAlarmInfo;
//
//        // 行グループの件数により、処理を振り分ける
//        int copyList = copyRowGroupList.size();
//        switch (copyList) {
//            case 0:
//                // 行グループが０件の場合、処理を終了
//                return returnMap;
//            case 1:
//                // 行グループが１件の場合、Map に１件つめて返却
//                beforRowGroup = (BilSttnDetailRowGroup) copyRowGroupList.get(0);
//                beforAlarmInfo = beforRowGroup.getAlarmInfo();
//
//                newestReMap.put(new Integer(beforAlarmInfo.getFloorCd()), beforAlarmInfo);
//                newestSetsubiMap.put(beforAlarmInfo.getSotiId(), beforAlarmInfo);
//                // 処理を終了
//                return returnMap;
//            default:
//                // 行グループが１件より大きい場合、Map に１件目をつめる
//                beforRowGroup = (BilSttnDetailRowGroup) copyRowGroupList.get(0);
//                beforAlarmInfo = beforRowGroup.getAlarmInfo();
//
//                newestReMap.put(new Integer(beforAlarmInfo.getFloorCd()), beforAlarmInfo);
//                newestSetsubiMap.put(beforAlarmInfo.getSotiId(), beforAlarmInfo);
//        }
//
//        // 最新の警報保持マップを作成する処理（２行目から処理を行う）
//        // なお、１行目の設定は上部で処理済である
//        for (int i = 1; i < copyList; i++) {
//            // 現在行の情報を取得
//            BilSttnDetailRowGroup afterRowGroup = (BilSttnDetailRowGroup) copyRowGroupList.get(i);
//            BilSttnDetailAlarmInfo afterAlarmInfo = afterRowGroup.getAlarmInfo();
//
//            // 前行の情報を取得
//            beforRowGroup = (BilSttnDetailRowGroup) copyRowGroupList.get(i - 1);
//            beforAlarmInfo = beforRowGroup.getAlarmInfo();
//
//            // 前行とフロアＣＤが違う、もしくは最後の行の場合 Map に追加する
//            if (afterAlarmInfo.getFloorCd() != beforAlarmInfo.getFloorCd()) {
//                // 前行と違う場合、前行の警報情報を設定しておく
//                newestReMap.put(new Integer(beforAlarmInfo.getFloorCd()), beforAlarmInfo);
//            }
//
//            // 前行と装置ＩＤが違う、もしくは最後の行の場合 Map に追加する
//            if (!afterAlarmInfo.getSotiId().equals(beforAlarmInfo.getSotiId())) {
//                // 前行と違う場合、前行の警報情報を設定しておく
//                newestSetsubiMap.put(beforAlarmInfo.getSotiId(), beforAlarmInfo);
//            }
//
//            // 最後の行の場合最後の行は最新発生警報のはずである
//            if (i == copyList - 1) {
//                newestReMap.put(new Integer(afterAlarmInfo.getFloorCd()), afterAlarmInfo);
//                newestSetsubiMap.put(afterAlarmInfo.getSotiId(), afterAlarmInfo);
//            }
//        }
//
//        return returnMap;
//    }
    //IV-V1-2-1 削除終了

    ///**
    // * <p>[概 要] テーブル表示されているビル状態、設備状態を最新に更新します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <P>[履 歴] CWK2-0236 PT2 バグ修正により削除
    // * @param newRowGroupList ビル状況詳細機能で使用する行グループリスト
    // */
    //private void updateBilStateOfAlarm(List newRowGroupList) {
    //
    //  // フロアＣＤ、設備に対する最新の警報を保持する Mapを取得する
    //  Map[] mapObj = getNewestInfoMap(newRowGroupList);
    //
    //  // CWK2-0218PT 削除開始
    //  //// フロアＣＤに対する最新の警報を保持する Map
    //  //Map newestReMap = mapObj[0];
    //  // CWK2-0218PT 削除終了
    //
    //  // 設備に対する最新の警報を保持する Map
    //  Map newestSetsubiMap = mapObj[1];
    //
    //  // CWK2-0218PT 削除開始
    //  //BilSttnDetailAlarmInfo newestReAlmInfo;
    //  // CWK2-0218PT 削除終了
    //
    //  BilSttnDetailAlarmInfo newestSetsubiAlmInfo;
    //
    //  // 件数の判定（１件以下なら処理を終了する）
    //  int rowGroupListCount = newRowGroupList.size();
    //  switch (rowGroupListCount) {
    //      case 0:
    //      case 1:
    //          // １件以下の場合は処理を行わない
    //          return;
    //      default:
    //          // ２件以上の場合は、フロアＣＤ・装置ＩＤに対する最新警報を取得する
    //          BilSttnDetailAlarmInfo firstAlmInfo
    //                  = ((BilSttnDetailRowGroup) newRowGroupList.get(0)).getAlarmInfo();
    //
    //          // CWK2-0218PT 削除開始
    //          //newestReAlmInfo = (BilSttnDetailAlarmInfo) newestReMap.get(new Integer(firstAlmInfo.getFloorCd()));
    //          // CWK2-0218PT 削除終了
    //
    //          newestSetsubiAlmInfo = (BilSttnDetailAlarmInfo) newestSetsubiMap.get(firstAlmInfo.getSotiId());
    //
    //          // １件目を更新する
    //
    //          // CWK2-0218PT 削除開始
    //          //// 最新RE試験中フラグ
    //          //firstAlmInfo.setNewestResikenFlg(newestReAlmInfo.getNewestResikenFlg());
    //          //// 最新M系異常中フラグ
    //          //firstAlmInfo.setNewestMTroublecFlg(newestReAlmInfo.getNewestMTroublecFlg());
    //          // CWK2-0218PT 削除終了
    //
    //          // 最新装置試験中フラグ
    //          firstAlmInfo.setNewestSikenFlg(newestSetsubiAlmInfo.getNewestSikenFlg());
    //          // 最新新設中試験モードフラグ
    //          firstAlmInfo.setNewestSinsetuFlg(newestSetsubiAlmInfo.getNewestSinsetuFlg());
    //          break;
    //  }
    //
    //  // 現在行のＲＥ状態と設備状態を最新のものに更新する（２件以上の場合、処理を行う）
    //  for (int i = 1; i < rowGroupListCount; i++) {
    //
    //      // 現在行を取得する
    //      BilSttnDetailRowGroup nowRowGroup = (BilSttnDetailRowGroup) newRowGroupList.get(i);
    //      BilSttnDetailAlarmInfo nowAlarmInfo = nowRowGroup.getAlarmInfo();
    //
    //      // 前行を取得する
    //      BilSttnDetailRowGroup beforeRowGroup = (BilSttnDetailRowGroup) newRowGroupList.get(i - 1);
    //      BilSttnDetailAlarmInfo beforeAlarmInfo = beforeRowGroup.getAlarmInfo();
    //
    //      // CWK2-0218PT 削除開始
    //      //// 現在行と前行でフロアＣＤが違う場合
    //      //if (nowAlarmInfo.getFloorCd() != beforeAlarmInfo.getFloorCd()) {
    //      //    // 現在行のフロアＣＤに対する最新警報を取得する
    //      //    newestReAlmInfo = (BilSttnDetailAlarmInfo) newestReMap.get(new Integer(nowAlarmInfo.getFloorCd()));
    //      //}
    //      //
    //      //// 最新RE試験中フラグ
    //      //nowAlarmInfo.setNewestResikenFlg(newestReAlmInfo.getNewestResikenFlg());
    //      //// 最新M系異常中フラグ
    //      //nowAlarmInfo.setNewestMTroublecFlg(newestReAlmInfo.getNewestMTroublecFlg());
    //      // CWK2-0218PT 削除終了
    //
    //      // 現在行と前行で監視装置ＣＤが違う場合
    //      if (!nowAlarmInfo.getSotiId().equals(beforeAlarmInfo.getSotiId())) {
    //          // 現在行の装置ＩＤに対する最新警報を取得する
    //          newestSetsubiAlmInfo = (BilSttnDetailAlarmInfo) newestSetsubiMap.get(nowAlarmInfo.getSotiId());
    //      }
    //
    //      // 最新装置試験中フラグ
    //      nowAlarmInfo.setNewestSikenFlg(newestSetsubiAlmInfo.getNewestSikenFlg());
    //      // 最新新設中試験モードフラグ
    //      nowAlarmInfo.setNewestSinsetuFlg(newestSetsubiAlmInfo.getNewestSinsetuFlg());
    //  }
    //
    //  // 行グループリストのセルの表示・非表示を設定
    //  BilSttnDetailCellOnOff.setCellOnOff(newRowGroupList);
    //}

    /**
     * <p>[概 要] 画面上部ビル情報に値を設定します。</p>
     * <p>[詳 細] 画面初期表示処理で呼び出されます。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-04変更</p>
     * @param aBillInfo 警報キャッシュから取得したビル情報オブジェクト
     */

    void setBuilInfo(final BilSttnDetailBillInfo aBillInfo) {

        // 警報キャッシュより取得したビル情報を画面に保持する。
        this.bilInfo = aBillInfo;

        // ■自ビルで発生した発生中警報情報の初期化を行う
        // B系(共有)件数を初期化
        setSelfBcComCnt(aBillInfo.getSelfBcComCnt());
        // 通信異常(共有)件数を初期化
        setSelfCommTrblComCnt(aBillInfo.getSelfCommTrblComCnt());
        // ENG(運転)(共有)件数を初期化
        setSelfEngOpeComCnt(aBillInfo.getSelfEngOpeComCnt());
        // ENG(故障)(共有)件数を初期化
        setSelfEngTrblComCnt(aBillInfo.getSelfEngTrblComCnt());
        // 停電(共有)件数を初期化
        setSelfPowerFailComCnt(aBillInfo.getSelfPowerFailComCnt());

        // B系件数を初期化
        setSelfBcCnt(aBillInfo.getSelfBcCnt());
        // 通信異常件数を初期化
        setSelfCommTrblCnt(aBillInfo.getSelfCommTrblCnt());
        // ENG(運転)件数を初期化
        setSelfEngOpeCnt(aBillInfo.getSelfEngOpeCnt());
        // ENG(故障)件数を初期化
        setSelfEngTrblCnt(aBillInfo.getSelfEngTrblCnt());
        // 停電件数を初期化
        setSelfPowerFailCnt(aBillInfo.getSelfPowerFailCnt());

        // エリア
        textFieldArea.setText(aBillInfo.getTextBoxSitenNm());
        // 県域
        textFieldPrefecture.setText(aBillInfo.getTextBoxEigyoNm());
        // サービスセンタ
        textFieldServiceCenter.setText(aBillInfo.getTextBoxScNm());
        //v2_2-04 削除行
        // ビル
        //textFieldBil.setText(aBillInfo.getTextBoxBillNm());
        //v2_2-04 追加開始
        setBilCmbBx(aBillInfo);

        //画面タイトルにビル名称を合わせて表示
        this.setTitle(aBillInfo.getBillNm() + PaddingCharConstants.PADDING_CHAR
                + "-" + PaddingCharConstants.PADDING_CHAR + FUNCTION_NAME);
        //v2_2-04 追加終了

        // ビル仮名
        textFieldBilKana.setText(aBillInfo.getTextBoxBillKnm());
        // 資産管理会社
        textFieldAsstManageCmpy.setText(aBillInfo.getTextBoxKSisnkaiNm());

        // ■警報情報（親ビルと子ビルの情報を足しこむ）
        // 共有警報通信異常
        setComAlarmCommTrbl(aBillInfo.getCommTrblCnt(),
                getSelfCommTrblCnt(),
                aBillInfo.getCommTrblComCnt(),
                getSelfCommTrblComCnt());
        // 共有警報停電
        setPowerFail(aBillInfo.getPowerFailCnt(),
                getSelfPowerFailCnt(),
                aBillInfo.getPowerFailComCnt(),
                getSelfPowerFailComCnt());
        // 共有警報B系
        setComAlarmB(aBillInfo.getBcCnt(),
                getSelfBcCnt(),
                aBillInfo.getBcComCnt(),
                getSelfBcComCnt());
        // 共有警報ENG
        setComAlarmENG(aBillInfo,
                getSelfEngOpeCnt(), getSelfEngTrblCnt(),
                getSelfEngOpeComCnt(), getSelfEngTrblComCnt());

        // 入局中
        setBilStatEnter(aBillInfo.getEnterStat());
        // ＥＮＧ設置
        setEngEstabl(aBillInfo.getEngEstabl());
        // 特定作業中
        setBilStatSpecifyWork(aBillInfo.getTokuteiOnFlg());
    }

    /**
     * <p>[概 要] ビルコンボボックスにビル情報を設定します。</p>
     * <p>[詳 細] 画面初期表示処理で呼び出されます。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履歴] v2_2-04 追加 </p>
     * @param aBillInfo 警報キャッシュから取得したビル情報オブジェクト
     */
    protected void setBilCmbBx(BilSttnDetailBillInfo aBillInfo) {
        BilSttnDetailBillComboBoxInfo aBillComboBoxInfo = new BilSttnDetailBillComboBoxInfo();

        //コンボボックスの変更抑制
        cmbBxItemChangeStopFlg = true;

        //表示履歴リストに存在するかどうかチェック
        int checkedResult = isContainInList(aBillInfo.getBillId());
        if (checkedResult == -1) {
            //表示履歴リストに存在しない場合
            int itemCount = bilNameCmbBx.getItemCount();
            if (itemCount >= MAX_BILL_COUNT) {
                bilNameCmbBx.removeItemAt(itemCount - 1);
            }
        } else {
            //すでに表示履歴リストに存在する場合
            bilNameCmbBx.removeItemAt(checkedResult);
        }

        //表示対象ビル情報をコンボボックスのビル表示管理履歴情報に設定する。
        aBillComboBoxInfo.setBlockBranchCd(aBillInfo.getSitenCd());
        aBillComboBoxInfo.setKenikiBranchCd(aBillInfo.getEigyoCd());
        aBillComboBoxInfo.setScCd(aBillInfo.getScCd());
        aBillComboBoxInfo.setBillId(aBillInfo.getBillId());
        aBillComboBoxInfo.setBillComBoxNm(aBillInfo.getTextBoxBillNm());
        aBillComboBoxInfo.setBillComBoxNmNoRk(aBillInfo.getBillNm());

        //コンボボックスに設定したビル情報を画面表示中ビルIDに設定する。
        setBillId(aBillInfo.getBillId());

        bilNameCmbBx.insertItemAt(aBillComboBoxInfo, 0);
        bilNameCmbBx.setSelectedIndex(0);

        //コンボボックスの変更抑制解除
        cmbBxItemChangeStopFlg = false;
    }

    /**
     * <p>[概 要] セットする対象のビルIDが表示履歴リストにあるかどうかをチェックする。</p>
     * <p>[詳 細] 画面初期表示処理で呼び出されます。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履歴] v2_2-04 追加 </p>
     * <p>[履 歴] 2007/3/16 CW22-0193SI対応により修正</p>
     * @param billId チェック対象ビルID
     * @return 表示履歴リストにあるかどうかをチェックする
     */
    //CW22-0193SI 修正開始
    //private int isContainInList(String billId) {
    protected int isContainInList(String billId) {
    //CW22-0193SI 修正終了
        int matchedNumber = -1;

        //表示履歴リストに該当ビル情報を検索する
        for (int i = 0; i < bilNameCmbBx.getItemCount(); i++) {

            String wcode = ((BilSttnDetailBillComboBoxInfo)bilNameCmbBx.getItemAt(i)).getBillId();

           if (billId.equals(wcode)) {
               matchedNumber = i;
               break;
            }
        }
        return matchedNumber;
    }

    /**
     * <p>[概 要] エラーダイアログが表示されているかどうかをチェックする。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履歴] v2_2-04 追加 </p>
     * @return errorDialogFlg を戻します。
     */
    protected boolean isErrorDialogFlg() {
        return errorDialogFlg;
    }

    /**
     * <p>[概 要] エラーダイアログが表示されているかどうかをチェックする。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履歴] v2_2-04 追加 </p>
     * @param newErrorDialogFlg errorDialogFlg を設定。
     */
    protected void setErrorDialogFlg(boolean newErrorDialogFlg) {
        errorDialogFlg = newErrorDialogFlg;
    }

    /**
     * <p>[概 要] 処理中ダイアログが表示されているかどうかをチェックする。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履歴] v2_2-04 追加 </p>
     * @return runningDialogFlg を戻します。
     */
    protected boolean isRunningDialogFlg() {
        return runningDialogFlg;
    }

    /**
     * <p>[概 要] 処理中ダイアログが表示されているかどうかをチェックする。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履歴] v2_2-04 追加 </p>
     * @param newRunningDialogFlg runningDialogFlg を設定。
     */
    protected void setRunningDialogFlg(boolean newRunningDialogFlg) {
        runningDialogFlg = newRunningDialogFlg;
    }


    /**
     * <p>[概 要] 画面が保持している自ビル共有警報発生件数を増減する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param aInfo 警報情報（警報キャッシュ）
     * @param addFlg 警報をカウントアップする場合 true / カウントダウンする場合 false
     */
    private void countComCnt(BilSttnDetailAlarmInfo aInfo, boolean addFlg) {
        // 共有警報でない場合
        if (aInfo.getKyoyuFlg() != KyoyuFlgConstants.EXIST) {
            countComCntProcess(aInfo, addFlg);
        // 共有警報の場合
        } else {
            countComCntExist(aInfo, addFlg);
        }
    }

    /**
     * <p>[概 要] 共有警報の場合に画面が保持している自ビル共有警報発生件数を増減する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param aInfo 警報情報（警報キャッシュ）
     * @param addFlg 警報をカウントアップする場合 true / カウントダウンする場合 false
     */
    private void countComCntExist(BilSttnDetailAlarmInfo aInfo, boolean addFlg) {
        // Ｍ系である
        if (aInfo.getMbFlg() == MbFlgConstants.M) {

            // 警報種別の判別
            switch (aInfo.getKeihousbtCd()) {
                // 通信異常の場合
                case KeihouSbtCdConstants.COMM_TROUBLE:
                    // 自ビルで発生した発生中警報情報の通信異常(共有)件数を 1増減
                    if (addFlg) {
                        incSelfCommTrblComCnt(1);
                    } else {
                        incSelfCommTrblComCnt(-1);
                    }
                    // インジケータ更新
                    setComAlarmCommTrbl(bilInfo.getCommTrblCnt(),
                            getSelfCommTrblCnt(),
                            bilInfo.getCommTrblComCnt(),
                            getSelfCommTrblComCnt());
                    break;
                // 停電の場合
                case KeihouSbtCdConstants.POWER_FAILURE:
                    // 自ビルで発生した発生中警報情報の停電(共有)件数を 1増減
                    if (addFlg) {
                        incSelfPowerFailComCnt(1);
                    } else {
                        incSelfPowerFailComCnt(-1);
                    }
                    // インジケータ更新
                    setPowerFail(bilInfo.getPowerFailCnt(),
                            getSelfPowerFailCnt(),
                            bilInfo.getSelfPowerFailComCnt(),
                            getSelfPowerFailComCnt());
                    break;
                default:
                    break;
            }
            // 地気端子種別の判別
            switch (aInfo.getTikitansisbtCd()) {
                // ＥＮＧ（運転）の場合
                case TikiTansiSbtCdConstants.ENGINE_OPERATION:
                    // 自ビルで発生した発生中警報情報のENG(運転)(共有)件数を 1増減
                    if (addFlg) {
                        incSelfEngOpeComCnt(1);
                    } else {
                        incSelfEngOpeComCnt(-1);
                    }
                    // インジケータ更新
                    setComAlarmENG(bilInfo,
                            getSelfEngOpeCnt(), getSelfEngTrblCnt(),
                            getSelfEngOpeComCnt(), getSelfEngTrblComCnt());
                    break;
                // ＥＮＧ（故障）の場合
                case TikiTansiSbtCdConstants.ENGINE_TROUBLE:
                    // 自ビルで発生した発生中警報情報のENG(故障)(共有)件数を 1増減
                    if (addFlg) {
                        incSelfEngTrblComCnt(1);
                    } else {
                        incSelfEngTrblComCnt(-1);
                    }
                    // インジケータ更新
                    setComAlarmENG(bilInfo,
                            getSelfEngOpeCnt(), getSelfEngTrblCnt(),
                            getSelfEngOpeComCnt(), getSelfEngTrblComCnt());
                    break;
                default:
                    break;
            }
        // Ｂ系である
        } else if (aInfo.getMbFlg() == MbFlgConstants.BKUPRE) {
            if (addFlg) {
                incSelfBcComCnt(1);
            } else {
                incSelfBcComCnt(-1);
            }
            // B系(共有)インジケータ更新
            setComAlarmB(bilInfo.getBcCnt(),
                    getSelfBcCnt(),
                    bilInfo.getBcComCnt(),
                    getSelfBcComCnt());
        }
    }

    /**
     * <p>[概 要] 共有警報でない場合に画面が保持している自ビル共有警報発生件数を増減する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param aInfo 警報情報（警報キャッシュ）
     * @param addFlg 警報をカウントアップする場合 true / カウントダウンする場合 false
     */
    private void countComCntProcess(BilSttnDetailAlarmInfo aInfo, boolean addFlg) {
        // Ｍ系である
        if (aInfo.getMbFlg() == MbFlgConstants.M) {
            // 警報種別の判別
            switch (aInfo.getKeihousbtCd()) {
                // 通信異常の場合
                case KeihouSbtCdConstants.COMM_TROUBLE:
                    // 自ビルで発生した発生中警報情報の通信異常件数を 1増減
                    if (addFlg) {
                        incSelfCommTrblCnt(1);
                    } else {
                        incSelfCommTrblCnt(-1);
                    }
                    // インジケータ更新
                    setComAlarmCommTrbl(bilInfo.getCommTrblCnt(),
                            getSelfCommTrblCnt(),
                            bilInfo.getCommTrblComCnt(),
                            getSelfCommTrblComCnt());
                    break;
                // 停電の場合
                case KeihouSbtCdConstants.POWER_FAILURE:
                    // 自ビルで発生した発生中警報情報の停電件数を 1増減
                    if (addFlg) {
                        incSelfPowerFailCnt(1);
                    } else {
                        incSelfPowerFailCnt(-1);
                    }
                    // インジケータ更新
                    setPowerFail(bilInfo.getPowerFailCnt(),
                            getSelfPowerFailCnt(),
                            bilInfo.getSelfPowerFailComCnt(),
                            getSelfPowerFailComCnt());
                    break;
                default:
                    break;
            }
            // 地気端子種別の判別
            switch (aInfo.getTikitansisbtCd()) {
                // ＥＮＧ（運転）の場合
                case TikiTansiSbtCdConstants.ENGINE_OPERATION:
                    // 自ビルで発生した発生中警報情報のENG(運転)件数を 1増減
                    if (addFlg) {
                        incSelfEngOpeCnt(1);
                    } else {
                        incSelfEngOpeCnt(-1);
                    }
                    // インジケータ更新
                    setComAlarmENG(bilInfo,
                            getSelfEngOpeCnt(), getSelfEngTrblCnt(),
                            getSelfEngOpeComCnt(), getSelfEngTrblComCnt());
                    break;
                // ＥＮＧ（故障）の場合
                case TikiTansiSbtCdConstants.ENGINE_TROUBLE:
                    // 自ビルで発生した発生中警報情報のENG(故障)件数を 1増減
                    if (addFlg) {
                        incSelfEngTrblCnt(1);
                    } else {
                        incSelfEngTrblCnt(-1);
                    }
                    // インジケータ更新
                    setComAlarmENG(bilInfo,
                            getSelfEngOpeCnt(), getSelfEngTrblCnt(),
                            getSelfEngOpeComCnt(), getSelfEngTrblComCnt());
                    break;
                default:
                    break;
            }
        // Ｂ系である
        } else if (aInfo.getMbFlg() == MbFlgConstants.BKUPRE) {
            // 警報種別の判別
            switch (aInfo.getKeihousbtCd()) {
                // SMJ、MJ、MN、通信異常、停電の場合
                case KeihouSbtCdConstants.SMJ:
                case KeihouSbtCdConstants.MJ:
                case KeihouSbtCdConstants.MN:
                case KeihouSbtCdConstants.COMM_TROUBLE:
                case KeihouSbtCdConstants.POWER_FAILURE:
                    // 自ビルで発生した発生中警報情報のＢ系件数を 1増減
                    if (addFlg) {
                        incSelfBcCnt(1);
                    } else {
                        incSelfBcCnt(-1);
                    }
                    // B系インジケータ更新
                    setComAlarmB(bilInfo.getBcCnt(),
                            getSelfBcCnt(),
                            bilInfo.getBcComCnt(),
                            getSelfBcComCnt());
                    break;
                default:
                    break;
            }
        }
    }

    /**
     * <p>[概 要] ENG設置に値をセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param engEstabl エンジン有無
     */
    private void setEngEstabl(String engEstabl) {
        // ＥＮＧ設置は常に表示
        textFieldENGEquip.setText(engEstabl);
    }

    /**
     * <p>[概 要] 共有警報通信異常のスタイルをセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 親ビル、子ビルで発生した件数を合計し判定する。</p>
     * @param alarmCommTrbl 通信異常発生件数
     * @param selfAlarmCommTrbl 自ビルで発生した通信異常発生件数
     * @param comAlarmCommTrbl 通信異常(共有)発生件数
     * @param selfComAlarmCommTrbl 自ビルで発生した通信異常(共有)発生件数
     */
    private void setComAlarmCommTrbl(int alarmCommTrbl,
            int selfAlarmCommTrbl,
            int comAlarmCommTrbl,
            int selfComAlarmCommTrbl) {
        // 通信異常を求める
        int count = alarmCommTrbl
            + selfAlarmCommTrbl;
        // 通信異常（共有）を求める
        int comCount = comAlarmCommTrbl
            + selfComAlarmCommTrbl;
        // 通信異常件数ないしは通信異常（共有）件数が1件以上あるかどうか
        if (!AKI.isCommTroubleKyoyuFlg() && (count > 0 || comCount > 0)) {
            // 発生している場合
            textFieldComAlarmCommTrbl.setDisabledTextColor(ScreenColorConstants.CHAR_BASE);
            textFieldComAlarmCommTrbl.setBackground(ScreenColorConstants.BACK_COMM_TRBL);
        } else {
            // 発生していない場合
            textFieldComAlarmCommTrbl.setDisabledTextColor(ScreenColorConstants.CHAR_COMM_TRBL_OFF);
            textFieldComAlarmCommTrbl.setBackground(ScreenColorConstants.BACK_COMM_TRBL_OFF);
        }
    }

    /**
     * <p>[概 要] 共有警報停電のスタイルをセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 親ビル、子ビルで発生した件数を合計し判定する。</p>
     * @param powerFailCount 停電件数
     * @param selfPowerFailCount 自ビルで発生した停電件数
     * @param comPowerFailCount 共有警報停電件数
     * @param selfComPowerFailCount 自ビルで発生した共有警報停電件数
     */
    private void setPowerFail(int powerFailCount,
            int selfPowerFailCount,
            int comPowerFailCount,
            int selfComPowerFailCount) {
        // 停電を求める
        int counter = powerFailCount
            + selfPowerFailCount;
        // 停電（共有）を求める
        int comCounter = comPowerFailCount
            + selfComPowerFailCount;
        // 停電件数ないしは停電（共有）件数が1件以上あるかどうか
        if (!AKI.isPowerFailureMskFlg() && (counter > 0 || comCounter > 0)) {
            // 発生している場合
            textFieldPowerFail.setDisabledTextColor(ScreenColorConstants.CHAR_POWERFAIL);
            textFieldPowerFail.setBackground(ScreenColorConstants.BACK_POWERFAIL);
        } else {
            // 発生していない場合
            textFieldPowerFail.setDisabledTextColor(ScreenColorConstants.CHAR_COMM_TRBL_OFF);
            textFieldPowerFail.setBackground(ScreenColorConstants.BACK_COMM_TRBL_OFF);
        }
    }

    /**
     * <p>[概 要] 共有警報 ENGのスタイルをセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 親ビル、子ビルで発生した件数を合計し判定する。</p>
     * @param billInfo ビル情報
     * @param selfEngOpe 自ビルで発生した ENG(運転)件数
     * @param selfEngGtb 自ビルで発生した ENG(故障)件数
     * @param selfComEngOpe 自ビルで発生した ENG(運転)（共有）件数
     * @param selfComEngGtb 自ビルで発生した ENG(故障)（共有）件数
     */
    private void setComAlarmENG(BilSttnDetailBillInfo billInfo,
            int selfEngOpe,
            int selfEngGtb,
            int selfComEngOpe,
            int selfComEngGtb) {
        int engOpe = billInfo.getEngOpeCnt();
        int engGtb = billInfo.getEngTrblCnt();
        int comEngOpe = billInfo.getEngOpeComCnt();
        int comEngGtb = billInfo.getEngTrblComCnt();
        // ENG(運転)を求める
        int countEngOpe = engOpe + selfEngOpe;
        // ENG(運転)（共有）を求める
        int comCountEngOpe = comEngOpe + selfComEngOpe;
        // ENG(故障)を求める
        int countEngGtb = engGtb + selfEngGtb;
        // ENG(故障)（共有）を求める
        int comCountEngGtb = comEngGtb + selfComEngGtb;
        // ENG(運転)件数ないしはENG(運転)（共有）件数が1件以上あるかどうか
        if (!AKI.isEngineTroubleFlgKyoyuFlg() && (countEngGtb > 0 || comCountEngGtb > 0)) {
            // ENG故障が発生している場合
            textFieldComAlarmENG.setDisabledTextColor(ScreenColorConstants.CHAR_ENG_TRBL);
            textFieldComAlarmENG.setBackground(ScreenColorConstants.BACK_ENG_TRBL);
        } else if (!AKI.isEngineOperationKyoyuFlg() && (countEngOpe > 0 || comCountEngOpe > 0)) {
            // ENG故障が発生していなく、かつ ENG運転が発生している場合
            textFieldComAlarmENG.setDisabledTextColor(ScreenColorConstants.CHAR_ENG_OPE);
            textFieldComAlarmENG.setBackground(ScreenColorConstants.BACK_ENG_OPE);
        } else {
            // 発生していない場合
            textFieldComAlarmENG.setDisabledTextColor(ScreenColorConstants.CHAR_ENG_OFF);
            textFieldComAlarmENG.setBackground(ScreenColorConstants.BACK_ENG_OFF);
        }
    }

    /**
     * <p>[概 要] 共有警報B系のスタイルをセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 親ビル、子ビルで発生した件数を合計し判定する。</p>
     * @param bcCnt B系(共有)件数
     * @param selBcCnt 自ビルで発生したB系件数
     * @param bcComCnt B系(共有)件数
     * @param selfComBcCnt 自ビルで発生したB系(共有)件数
     */
    private void setComAlarmB(int bcCnt,
            int selBcCnt,
            int bcComCnt,
            int selfComBcCnt) {
        // B系を求める
        int counter = bcCnt + selBcCnt;
        // B系(共有)を求める
        int comCounter = bcComCnt + selfComBcCnt;
        // B系件数ないしはB系(共有)件数が1件以上あるかどうか
        if (!AKI.isMbKyoyuFlg() && (counter > 0 || comCounter > 0)) {
            // 発生している場合
            textFieldComAlarmB.setDisabledTextColor(ScreenColorConstants.CHAR_BKUP);
            textFieldComAlarmB.setBackground(ScreenColorConstants.BACK_BKUP);
        } else {
            // 発生していない場合
            textFieldComAlarmB.setDisabledTextColor(ScreenColorConstants.CHAR_BKUP_OFF);
            textFieldComAlarmB.setBackground(ScreenColorConstants.BACK_BKUP_OFF);
        }
    }

    /**
     * <p>[概 要] 入局中のスタイルをセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param enterStat 入局状態
     */
    private void setBilStatEnter(int enterStat) {
        if (!AKI.isNyukyokuFlg() && enterStat > 0) {
            // 入居中の場合
            textFieldBilStatEnter.setDisabledTextColor(ScreenColorConstants.CHAR_INTO_WORK);
            textFieldBilStatEnter.setBackground(ScreenColorConstants.BACK_INTO_WORK);
        } else {
            // 入居中でない場合
            textFieldBilStatEnter.setDisabledTextColor(ScreenColorConstants.CHAR_INTO_WORK_OFF);
            textFieldBilStatEnter.setBackground(ScreenColorConstants.BACK_INTO_WORK_OFF);
        }
    }

    /**
     * <p>[概 要] 特定作業中のスタイルをセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param tokuteiOnFlg 特定作業中フラグ
     */
    private void setBilStatSpecifyWork(int tokuteiOnFlg) {
        if (!AKI.isTokuteiSagyouFlg() && tokuteiOnFlg == TokuteiOnFlgConstants.FLAG_ON) {
            textFieldBilStatSpecifyWork.setDisabledTextColor(ScreenColorConstants.CHAR_SPE_WORK_SPRE);
            textFieldBilStatSpecifyWork.setBackground(ScreenColorConstants.BACK_SPE_WORK);
        } else {
            textFieldBilStatSpecifyWork.setDisabledTextColor(ScreenColorConstants.CHAR_INTO_WORK_OFF);
            textFieldBilStatSpecifyWork.setBackground(ScreenColorConstants.BACK_INTO_WORK_OFF);
        }
    }

    /**
     * <p>[概 要] 現在、ビル状況詳細画面に表示されているテーブルを返します。</p>
     * <p>[詳 細] ダブルバッファリングされたテーブルのうち、このメソッドが呼び出された
     *            時点でビル状況詳細画面に表示されているテーブルを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 現在、ビル状況詳細画面に表示されているテーブル
     */
    public BaseTable getVisibleTable() {

        // ビル状況詳細テーブルが表示されている場合
        if (getTableBilSttnDetail().isVisible()) {

            return getTableBilSttnDetail();
        } else {

            return getBufferTableBilSttnDetail();
        }
    }

    /**
     * <p>[概 要] 発生した複数の監視イベントの通知を受けます。</p>
     * <p>[詳 細] テーブルの描画に関する処理をダブルバッファリングで実装します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-04　変更</p>
     * @param event 監視イベント
     */
    protected void monitoringEventDispatched(MonitoringEvent[] event) {

        // 表示されているテーブル
        final BaseTable visibleTable;
        // バッファテーブル
        final BaseTable bufferTable;

        //v2_2-04 追加開始
        //もしエラーダイアログが表示されている間はイベントを無視する。
        if (this.isErrorDialogFlg()) {
            return;
        }
        //v2_2-04 追加終了

        // ビル状況詳細テーブルが表示されている場合
        if (tableBilSttnDetail.isVisible()) {

            visibleTable = tableBilSttnDetail;
            bufferTable = bufferTableBilSttnDetail;
        } else {

            visibleTable = bufferTableBilSttnDetail;
            bufferTable = tableBilSttnDetail;
        }

        // IV-V1-2-1 変更行
        // 表示されているテーブル行数
        //int visibleTableCount = visibleTable.getNumRows();
        int visibleTableCount = visibleTable.getSnapShotGroupRowViewList().size();
        // 全イベントの警報情報数
        int allEventAlarmInfoCount = 0;
        for (int i = 0; i < event.length; i++) {

            if (event[i].getEventParameters() != null
                && event[i].getEventParameters().getGenIdList() != null) {

                allEventAlarmInfoCount += event[i].getEventParameters().getGenIdList().length;
            }
        }

        // ダブルバッファリングを行わない場合
        if (!DoubleBufferingJuge.isDoubleBuffering(visibleTableCount, allEventAlarmInfoCount)) {

            for (int i = 0; i < event.length; i++) {

                monitoringEventDispatched(event[i]);
            }
            // ボタンを活性化または非活性化
            doEnabledButton();
            return;
        }

        // 表示されているテーブルよりスナップショットを取得
        List snapShot = visibleTable.getSnapShotGroupRowList();

        // テーブル更新フラグ
        boolean tableUpdateFlag = false;

        // CWK2-0089 SI3 修正開始
        // for (int i = 0; i < event.length; i++) {
        //
        //     try {
        //
        //         // イベントIDを判定
        //         switch (event[i].getId()) {
        //         // イベントIDが初期ロード情報表示通知の場合
        //         case MonitoringEvent.INITIAL_LOAD_DISP:
        //
        //             // 初期ロード情報開始通知
        //             evtInitializeLoadDisp();
        //             return;
        //         // イベントIDが非同期警報受信通知の場合
        //         case MonitoringEvent.ASYNC_ALARM:
        //
        //             // 非同期警報受信通知
        //             evtHidokiAlarm(event[i].getEventParameters(), snapShot);
        //             // テーブル更新フラグを更新に設定
        //             tableUpdateFlag = true;
        //             break;
        //         // イベントIDが状態変化受信通知の場合
        //         case MonitoringEvent.STATE_CHANGE_ALARM:
        //
        //             // 状態変化受信通知
        //             evtChangeState(event[i].getEventParameters(), snapShot);
        //             // テーブル更新フラグを更新に設定
        //             tableUpdateFlag = true;
        //             break;
        //         // イベントIDがマスク設定通知の場合
        //         case MonitoringEvent.MASK_ON:
        //
        //             // マスク設定通知
        //             evtMaskOn(event[i].getEventParameters(), snapShot);
        //             // テーブル更新フラグを更新に設定
        //             tableUpdateFlag = true;
        //             break;
        //         // イベントIDがマスク解除通知の場合
        //         case MonitoringEvent.MASK_OFF:
        //
        //             // マスク解除通知
        //             evtMaskOff(event[i].getEventParameters(), snapShot);
        //             // テーブル更新フラグを更新に設定
        //             tableUpdateFlag = true;
        //             break;
        //         // イベントIDが特定作業中フラグ更新通知の場合
        //         case MonitoringEvent.TOKUTEI_FLG_UPDATE:
        //
        //             // 特定作業中フラグ更新通知
        //             evtUpdSpecifyWork((TokuteiFlgEventParameters) event[i].getEventParameters());
        //             // テーブル更新フラグを更新に設定
        //             tableUpdateFlag = true;
        //             break;
        //         // イベントIDが共有警報受信通知の場合
        //         case MonitoringEvent.COMMON_ALARM:
        //
        //             // 共有警報受信通知
        //             eventReceiveCommonAlarm((CommonAlarmEventParameters) event[i].getEventParameters());
        //             // テーブル更新フラグを更新に設定
        //             tableUpdateFlag = true;
        //             break;
        //         default:
        //
        //             break;
        //         }
        //     } catch (AlarmCacheException e) {
        //
        //         // 例外が存在しない場合及びインスタンスが InterruptedException 以外の場合
        //         if (!(e.getCause() != null && e.getCause() instanceof InterruptedException)) {
        //
        //             // システム異常ログを出力
        //             writeFatalErroLog(ID_SYSTEM_ERROR, e);
        //
        //             // 画面終了フラグを終了に設定
        //             setFrameEndFlag(true);
        //
        //             // エラーダイアログを表示
        //             showErrorDialog(ID_SYSTEM_ERROR);
        //         }
        //     }
        // }
        try {
            for (int i = 0; i < event.length; i++) {

                // イベントIDを判定
                switch (event[i].getId()) {
                // イベントIDが初期ロード情報表示通知の場合
                case MonitoringEvent.INITIAL_LOAD_DISP:

                    // 初期ロード情報開始通知
                    evtInitializeLoadDisp();
                return;
                // イベントIDが非同期警報受信通知の場合
                case MonitoringEvent.ASYNC_ALARM:

                    // 非同期警報受信通知
                    evtHidokiAlarm(event[i].getEventParameters(), snapShot);
                    // テーブル更新フラグを更新に設定
                    tableUpdateFlag = true;
                    break;
                // イベントIDが状態変化受信通知の場合
                case MonitoringEvent.STATE_CHANGE_ALARM:

                    // 状態変化受信通知
                    evtChangeState(event[i].getEventParameters(), snapShot);
                    // テーブル更新フラグを更新に設定
                    tableUpdateFlag = true;
                    break;
                // イベントIDがマスク設定通知の場合
                case MonitoringEvent.MASK_ON:

                    // マスク設定通知
                    evtMaskOn(event[i].getEventParameters(), snapShot);
                    // テーブル更新フラグを更新に設定
                    tableUpdateFlag = true;
                    break;
                // イベントIDがマスク解除通知の場合
                case MonitoringEvent.MASK_OFF:

                    // マスク解除通知
                    evtMaskOff(event[i].getEventParameters(), snapShot);
                    // テーブル更新フラグを更新に設定
                    tableUpdateFlag = true;
                    break;
                // イベントIDが特定作業中フラグ更新通知の場合
                case MonitoringEvent.TOKUTEI_FLG_UPDATE:

                    // 特定作業中フラグ更新通知
                    evtUpdSpecifyWork((TokuteiFlgEventParameters) event[i].getEventParameters());
                    // テーブル更新フラグを更新に設定
                    tableUpdateFlag = true;
                    break;
                // イベントIDが共有警報受信通知の場合
                case MonitoringEvent.COMMON_ALARM:

                    // 共有警報受信通知
                    eventReceiveCommonAlarm((CommonAlarmEventParameters) event[i].getEventParameters());
                    // テーブル更新フラグを更新に設定
                    tableUpdateFlag = true;
                    break;
                default:

                    break;
                }
            }
        } catch (AlarmCacheException e) {

            // 例外が存在しない場合及びインスタンスが InterruptedException 以外の場合
            if (!(e.getCause() instanceof InterruptedException)) {

                // システム異常ログを出力
                // CWK2-0087 FC2 修正行
                //writeFatalErroLog(ID_SYSTEM_ERROR, e);
                writeFatalErroLog(ID_SYSTEM_ERROR_LOG, e);

                // 画面終了フラグを終了に設定
                setFrameEndFlag(true);

                // エラーダイアログを表示
                 showErrorDialog(ID_SYSTEM_ERROR);
            }
        }
        // CWK2-0089 SI3 修正終了

        // テーブル更新フラグが更新以外の場合
        if (!tableUpdateFlag) {

            return;
        }

        // 並べ替えキーのコードが未設定の場合
        if (priorityCode == null) {
            return;
        }

        // システムデフォルトソートの条件の場合
        if (priorityCode[0] == LIST_ITEM_VALUE[0][1]
            && priorityCode[1] == LIST_ITEM_VALUE[0][1]
            && priorityCode[2] == LIST_ITEM_VALUE[0][1]) {

            // 並べ替え処理を実行(システムデフォルトソートの並べ替え条件)
            snapShot = BilSttnDetailSystemDefaultSorter.sortSystemdefault(snapShot);
        } else {

            // 並べ替え条件がこの画面に適応されている場合
            Collections.sort(snapShot, new BilSttnDetailComparator(priorityCode, priorityOrder));
        }

        // 行グループリストのセルの表示・非表示を設定
        BilSttnDetailCellOnOff.setCellOnOff(snapShot);

        // バッファテーブルに行グループを全て追加
        bufferTable.addTableRowGroups(snapShot);

        try {

            // AWTイベントディスパッチスレッドで非同期的に実行
            SwingUtilities.invokeAndWait(new Runnable() {
                public void run() {
                    visibleTable.setVisible(false);
                    bufferTable.setVisible(true);
                    // IV-V1-2-1 削除行
                    // bufferTable.getVertSB().setValue(visibleTable.getVertSB().getValue());
                    // IV-V1-2-1 追加行
                    sPane.setViewportView(bufferTable);
                }
            });
        } catch (InterruptedException e) {

            // 対応する必要はありません
        } catch (InvocationTargetException e) {

            // 対応する必要はありません
        }

        // 表示されているテーブルのカラムヘッダー以外の全行を削除
        visibleTable.removeAllData();

        // ボタンを活性化または非活性化
        doEnabledButton();
    }

    /**
     * <p>[概 要] 監視情報管理よりメッセージ受信通知を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @param event 監視情報管理から送られてくる非同期警報
     */
    public void monitoringEventDispatched(final MonitoringEvent event) {

        try {

            // イベントIDを判定
            switch (event.getId()) {
            // イベントIDが初期ロード情報表示通知の場合
            case MonitoringEvent.INITIAL_LOAD_DISP:

                // 初期ロード情報開始通知
                evtInitializeLoadDisp();
                break;
                // イベントIDが非同期警報受信通知の場合
            case MonitoringEvent.ASYNC_ALARM:

                // 非同期警報受信通知
                evtHidokiAlarm(event.getEventParameters());
                break;
            // イベントIDが状態変化受信通知の場合
            case MonitoringEvent.STATE_CHANGE_ALARM:

                // 状態変化受信通知
                evtChangeState(event.getEventParameters());
                break;
                // イベントIDがマスク設定通知の場合
            case MonitoringEvent.MASK_ON:

                // マスク設定通知
                evtMaskOn(event.getEventParameters());
                break;
            // イベントIDがマスク解除通知の場合
            case MonitoringEvent.MASK_OFF:

                // マスク解除通知
                evtMaskOff((ManyAlrmMskUnLockEventParameters) event.getEventParameters());
                break;
            // イベントIDが特定作業中フラグ更新通知の場合
            case MonitoringEvent.TOKUTEI_FLG_UPDATE:

                // 特定作業中フラグ更新通知
                evtUpdSpecifyWork((TokuteiFlgEventParameters) event.getEventParameters());
                break;
            // イベントIDが共有警報受信通知の場合
            case MonitoringEvent.COMMON_ALARM:

                // 共有警報受信通知
                eventReceiveCommonAlarm((CommonAlarmEventParameters) event.getEventParameters());
                break;
            default:

                break;
            }

            // コンポーネントの再描画
            repaint();
        } catch (AlarmCacheException e) {

            // 例外が存在しない場合及びインスタンスが InterruptedException 以外の場合
            if (!(e.getCause() != null && e.getCause() instanceof InterruptedException)) {

                // システム異常ログを出力
                // CWK2-0087 FC2 修正行
                //writeFatalErroLog(ID_SYSTEM_ERROR, e);
                writeFatalErroLog(ID_SYSTEM_ERROR_LOG, e);

                // 画面終了フラグを終了に設定
                setFrameEndFlag(true);

                // エラーダイアログを表示
                showErrorDialog(ID_SYSTEM_ERROR);
            }
        }
    }

    /**
     * <p>[概 要] 並べ替え条件入力画面から遷移パラメータ情報を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-04　変更</p>
     * @param newSortCondInputCP 並べ替え条件入力画面から受け取った遷移パラメータ情報
     */
    public void sortCondInputCallBack(SortCondInputCP newSortCondInputCP) {

        // 前回の遷移パラメータ情報と同じ場合
        if (!newSortCondInputCP.hasChanged()) {

            return;
        }

        // 並べ替え条件入力画面から受け取った遷移パラメータ情報を設定
        this.sortCondInputCP = newSortCondInputCP;

        priorityCode[0] = LIST_ITEM_VALUE[newSortCondInputCP.getFirstSelectedIndex()][1];
        priorityCode[1] = LIST_ITEM_VALUE[newSortCondInputCP.getSecondSelectedIndex()][1];
        priorityCode[2] = LIST_ITEM_VALUE[newSortCondInputCP.getThirdSelectedIndex()][1];
        priorityCode[3] = LIST_ITEM_VALUE[0][1];

        priorityOrder[0] = sortCondInputCP.isFirstOrderAscending();
        priorityOrder[1] = sortCondInputCP.isSecondOrderAscending();
        priorityOrder[2] = sortCondInputCP.isThirdOrderAscending();
        priorityOrder[3] = true;

        // 画面終了フラグを未終了に設定
        setFrameEndFlag(false);

        // ビル状況詳細テーブルの更新を非同期で行う為のスレッドを生成
        //v2_2-04 変更開始
        //BilSttnDetailTableUpdThread thread = new BilSttnDetailTableUpdThread(this,
        //                                                                     this.priorityCode,
        //                                                                     this.priorityOrder,
        //                                                                     true, true);
        BilSttnDetailTableUpdThread thread = new BilSttnDetailTableUpdThread(this,
                                                                             this.priorityCode,
                                                                             this.priorityOrder,
                                                                             null,
                                                                             false,
                                                                             CALL_FUNCTION_OPERATION,
                                                                             false);
        //v2_2-04 変更終了
        // ビル状況詳細テーブルの更新を非同期で行う為のスレッドを開始
        thread.start();
    }

    /**
     * <p>[概 要] 並べ替え条件入力画面へ譲渡する遷移パラメータ情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 並べ替え条件入力画面へ譲渡する遷移パラメータ情報
     */
    public SortCondInputCP getSortCondInputCP() {

        // 遷移パラメータ情報がない場合
        if (sortCondInputCP == null) {

            // 遷移パラメータ情報を生成
            sortCondInputCP = new SortCondInputCP();
        }
        return sortCondInputCP;
    }

    /**
     * <p>[概 要] 画面を終了するかどうかを返します。</p>
     * <p>[詳 細] ダイアログのボタン押下結果を受けた際に使用します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 画面を終了するなら true、そうでなければ false
     */
    private boolean isFrameClosed() {

        return frameEndFlag;
    }

    /**
     * <p>[概 要] 画面終了フラグを設定します。</p>
     * <p>[詳 細] OK ボタンのダイアログを生成する際に設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFrameEndFlag 画面終了フラグ
     */
    void setFrameEndFlag(boolean newFrameEndFlag) {

        this.frameEndFlag = newFrameEndFlag;
    }

    /**
     * <p>[概 要] 初期ロード情報表示イベントが発生した場合に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-04変更</p>
     * <p>[履 歴] CW22-0193SIバグ修正</p>
     */
    private void evtInitializeLoadDisp() {

        // 画面終了フラグを終了に設定
        setFrameEndFlag(true);

        //v2_2-04 変更開始
        //    // ビル状況詳細画面テーブルの更新を非同期で行う為のスレッドを生成
        //    BilSttnDetailTableUpdThread thread = new BilSttnDetailTableUpdThread(this,
        //                                                                         priorityCode,
        //                                                                         priorityOrder,
        //                                                                         true);
        //thread.start();

        BilSttnDetailTableUpdThread thread = new BilSttnDetailTableUpdThread(this,
                                                                              priorityCode,
                                                                              priorityOrder,
                                                                              this.getBillId(),
                                                                              true,
                                                                              CALL_FUNCTION_SYSTEM,
                                                                              false);
            thread.start();
            //CW22-0193SI追加開始
            cmbBxItemChangeStopFlg = true;
            //CW22-0193SI追加終了

            //v2_2-04 変更終了
    }

    /**
     * <p>[概 要] 非同期イベントのビルＩＤと画面遷移時のビルＩＤが等しいかをチェックします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param readHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @return 等しい場合 true / そうでない場合 false
     */
    private boolean checkBillId(IMonitoringEventParameters readHelper) {

        // 非同期イベントのビルＩＤと画面遷移時のビルＩＤが等しいかをチェックする
        return builId.equals(readHelper.getBillId());
    }

    /**
     * <p>[概 要] 非同期警報受信イベントが発生した場合に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param readHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @throws AlarmCacheException 警報キャッシュの I/O に失敗した場合
     */
    private void evtHidokiAlarm(IMonitoringEventParameters readHelper) throws AlarmCacheException {

        if (MHH.isDebug()) {

            MHH.debug("非同期警報受信イベント処理開始 ビルＩＤ：" + readHelper.getBillId());
        }

        // 非同期イベントが対象のビルでない場合、処理を終了する。
        if (!checkBillId(readHelper)) {

            return;
        }
        // ビル状況詳細機能で使用するビル情報リスト
        List billInfoList = null;
        // ビル状況詳細機能で使用する警報情報リスト
        List alarmInfoList = null;
        // 表示されているテーブルを取得
        BaseTable visibleTable = getVisibleTable();
        // ビル状況詳細機能で使用する警報キャッシュの参照処理のオブジェクトを生成
        BilSttnDetailCacheUpdReader reader = new BilSttnDetailCacheUpdReader();
        // 警報キャッシュマネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();
        // 警報キャッシュの参照処理を実行
        billInfoList = (List) manager.readCache(reader, readHelper);
        // 表示されているテーブルより行グループリストを取得
        List rowGroupList = visibleTable.getSnapShotGroupRowList();
        // ビル状況詳細機能で使用するビル情報
        BilSttnDetailBillInfo billInfo;
        // ビル状況詳細機能で使用する警報情報
        BilSttnDetailAlarmInfo alarmInfo;

        // ビル情報、警報情報の取得
        if (billInfoList == null || billInfoList.size() < 1) {

            // ビル情報が存在しなかった場合終了する
            return;
        }
        billInfo = (BilSttnDetailBillInfo) billInfoList.get(0);
        alarmInfoList = billInfo.getAlarmInfoList();

        // 並べ替え条件が変更されていない場合
        if (priorityCode[0] == LIST_ITEM_VALUE[0][1]
            && priorityCode[1] == LIST_ITEM_VALUE[0][1]
            && priorityCode[2] == LIST_ITEM_VALUE[0][1]) {

            int alarmInfoListCount = alarmInfoList.size();
            for (int i = 0; i < alarmInfoListCount; i++) {

                // 警報情報リストより警報情報取得
                alarmInfo = (BilSttnDetailAlarmInfo) alarmInfoList.get(i);

                // 発生・復旧識別が「発生」及び発生中画面表示フラグが「表示」の場合
                if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.GENERATING
                    && alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_YES) {

                    // 警報ID一致フラグ
                    boolean genidChkFlg = false;

                    int rowGroupListCount = rowGroupList.size();
                    for (int j = 0; j < rowGroupListCount; j++) {

                        // 行グループリストより行グループを取得
                        BilSttnDetailRowGroup tableRowGroup = (BilSttnDetailRowGroup) rowGroupList.get(j);

                        // 発生警報IDが一致した場合
                        if (alarmInfo.getGenId() == tableRowGroup.getAlarmInfo().getGenId()) {

                            genidChkFlg = true;
                            break;
                        }
                    }

                    // 警報ID一致フラグが一致しなかった場合
                    if (!genidChkFlg) {

                        // 警報情報より行グループを生成
                        BilSttnDetailRowGroup rowGroup = new BilSttnDetailRowGroup(this, alarmInfo);
                        // 追加する行グループの位置を取得
                        int rowIndex = BilSttnDetailSystemDefaultSorter.getIndex(rowGroupList, alarmInfo) + 1;
                        // 行グループリストの指定位置に行グループを追加
                        rowGroupList.add(rowIndex, rowGroup);
                        // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
                        BilSttnDetailCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, rowIndex);
                        // 表示されているテーブルの指定位置に行グループを挿入
                        visibleTable.insertTableRowGroup(rowGroup, rowIndex);
                        // 共有警報をカウントアップする
                        countComCnt(alarmInfo, true);
                    }
                // 発生・復旧識別が「発生・復旧」の場合
                } else if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.GEN_AND_REST) {

                    int rowGroupListCount = rowGroupList.size();
                    for (int j = 0; j < rowGroupListCount; j++) {

                        // 行グループリストより行グループを取得
                        BilSttnDetailRowGroup rowGroup = (BilSttnDetailRowGroup) rowGroupList.get(j);

                        // 発生警報IDが一致した場合
                        if (alarmInfo.getGenId() == rowGroup.getAlarmInfo().getGenId()) {

                            // 行グループリストより行グループを削除
                            IBaseTableRowGroup removeTarget = (IBaseTableRowGroup) rowGroupList.remove(j);
                            // 行グループリストの指定位置の行を削除した場合の表示・非表示を設定
                            BilSttnDetailCellOnOff.setDeleteRowGroupCellOnOff(rowGroupList, j);
                            // テーブルより行グループを削除
                            visibleTable.removeTableRowGroup(removeTarget);
                            // 共有警報をカウントダウンする
                            countComCnt(rowGroup.getAlarmInfo(), false);
                            // 以降の処理は不要
                            break;
                        }
                    }
                }
            }
        // 並べ替え条件が変更されている場合
        } else {

            // ソート用比較オブジェクトを設定
            visibleTable.setComparator(new BilSttnDetailComparator(priorityCode, priorityOrder));

            int alarmInfoListCount = alarmInfoList.size();
            for (int i = 0; i < alarmInfoListCount; i++) {

                // 警報情報リストより警報情報を取得
                alarmInfo = (BilSttnDetailAlarmInfo) alarmInfoList.get(i);

                // 発生・復旧識別が「発生」及び発生中画面表示フラグが「表示」の場合
                if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.GENERATING
                    && alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_YES) {

                    // 警報ID一致フラグ
                    boolean genIdChkFlg = false;

                    int rowGroupListCount = rowGroupList.size();
                    for (int j = 0; j < rowGroupListCount; j++) {

                        // 行グループリストより行グループを取得
                        BilSttnDetailRowGroup tableRowGroup = (BilSttnDetailRowGroup) rowGroupList.get(j);

                        // 発生警報IDが一致する場合
                        if (alarmInfo.getGenId() == tableRowGroup.getAlarmInfo().getGenId()) {

                            genIdChkFlg = true;
                            break;
                        }
                    }

                    // 警報IDフラグが一致しなかった場合
                    if (!genIdChkFlg) {

                        // 警報情報より行グループを生成
                        BilSttnDetailRowGroup rowGroup = new BilSttnDetailRowGroup(this, alarmInfo);
                        // 追加する行グループの位置を取得
                        int rowIndex = visibleTable.getComparedTableRowIndex(rowGroup);
                        // 行グループリストに追加
                        rowGroupList.add(rowIndex, rowGroup);
                        // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
                        BilSttnDetailCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, rowIndex);
                        // 表示されているテーブルの指定位置に行グループを挿入
                        visibleTable.insertTableRowGroup(rowGroup, rowIndex);
                        // 共有警報をカウントアップする
                        countComCnt(alarmInfo, true);
                    }
                // 発生・復旧識別が「発生・復旧」の場合
                } else if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.GEN_AND_REST) {

                    for (int j = 0; j < rowGroupList.size(); j++) {

                        // 行グループリストより行グループを取得
                        BilSttnDetailRowGroup rowGroup = (BilSttnDetailRowGroup) rowGroupList.get(j);

                        // 発生警報IDが一致した場合
                        if (alarmInfo.getGenId() == rowGroup.getAlarmInfo().getGenId()) {

                            // 行グループリストより行グループを削除
                            IBaseTableRowGroup removeTarget = (IBaseTableRowGroup) rowGroupList.remove(j);
                            // 行グループリストの指定位置の行を削除した場合の表示・非表示を設定
                            BilSttnDetailCellOnOff.setDeleteRowGroupCellOnOff(rowGroupList, j);
                            // テーブルより行グループを削除
                            visibleTable.removeTableRowGroup(removeTarget);
                            // 共有警報をカウントダウンする
                            countComCnt(rowGroup.getAlarmInfo(), false);
                            // 以降の処理は不要
                            break;
                        }
                    }
                }
            }
        }

        // イベントパラメータのビルＩＤがnullでない場合
        if (readHelper.getBillId() != null) {
            // 警報確認無しのステータスで電文受信した場合、警報キャッシュ側の情報は削除される
            // 同様に、画面上の警報も削除を行う
            // 警報ＩＤ重複チェックを行うためのHashSetを取得
            // ビル状況詳細機能で使用する警報キャッシュの参照処理のオブジェクトを生成
            BilSttnDetailCacheInitReader initReader = new BilSttnDetailCacheInitReader();
            // 警報キャッシュからビルIDに該当するビル情報及び、警報情報を取得する
            List bilInfoList = (List) manager.readCache(initReader, readHelper.getBillId());
            HashSet genIdCheckSet = this.getGenIdCheckSet(bilInfoList);
            for (int i = rowGroupList.size() - 1; i >= 0; i--) {

                // 行グループリストより行グループを取得
                BilSttnDetailRowGroup rowGroup = (BilSttnDetailRowGroup) rowGroupList.get(i);
                // 行グループ削除判定フラグがtrueの場合
                if (this.judgeDeleteRowGroup(genIdCheckSet, rowGroup, readHelper)) {
                    // 行グループリストより行グループを削除
                    IBaseTableRowGroup removeTarget = (IBaseTableRowGroup) rowGroupList.remove(i);
                    // 行グループリストの指定位置の行を削除した場合の表示・非表示を設定
                    BilSttnDetailCellOnOff.setDeleteRowGroupCellOnOff(rowGroupList, i);
                    // テーブルより行グループを削除
                    visibleTable.removeTableRowGroup(removeTarget);
                    // 共有警報をカウントダウンする
                    countComCnt(rowGroup.getAlarmInfo(), false);
                }
            }
        }

        // ビル状態等、インジケータ情報を更新
        updateBilInfo(billInfo);
        // テーブルの状態をリストに更新
        rowGroupList = visibleTable.getSnapShotGroupRowList();

        // CWK2-0236PT2 削除開始
        //// 同じビルの警報情報をすべて更新する
        //setTableBillInfo(rowGroupList);
        // CWK2-0236PT2 削除終了
    }

    /**
     * <p>[概 要] 非同期警報受信イベントが発生した場合に呼ばれます。</p>
     * <p>[詳 細] テーブルの描画に関する処理をダブルバッファリングで実装します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param readHelper   警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @param rowGroupList 行グループリスト
     * @throws AlarmCacheException 警報キャッシュの I/O に失敗した場合
     */
    private void evtHidokiAlarm(Object readHelper, List rowGroupList) throws AlarmCacheException {

        if (MHH.isDebug()) {
            MHH.debug("非同期警報受信イベント（ダブルバッファ）処理開始 画面遷移パラメータのビルＩＤ = "
                    + builId
                    + "：警報キャッシュのビルＩＤ = "
                    + ((IMonitoringEventParameters)readHelper).getBillId());
        }

        // 非同期イベントが対象のビルでない場合、処理を終了する。
        if (!checkBillId((IMonitoringEventParameters)readHelper)) {

            return;
        }

        // ビル状況詳細機能で使用するビル情報リスト
        List billInfoList = null;
        // ビル状況詳細機能で使用する警報情報リスト
        List alarmInfoList = null;
        // ビル状況詳細機能で使用する警報キャッシュの参照処理のオブジェクトを生成
        BilSttnDetailCacheUpdReader reader = new BilSttnDetailCacheUpdReader();
        // 警報キャッシュマネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();
        // 警報キャッシュの参照処理を実行
        billInfoList = (List) manager.readCache(reader, readHelper);
        // ビル状況詳細機能で使用するビル情報
        BilSttnDetailBillInfo billInfo;
        // ビル状況詳細機能で使用する警報情報
        BilSttnDetailAlarmInfo alarmInfo;

        // ビル情報、警報情報の取得
        if (billInfoList == null || billInfoList.size() < 1) {
            if (MHH.isDebug()) {
                MHH.debug("非同期警報受信イベント処理：ビル情報が存在しなかった");
            }

            // ビル情報が存在しなかった場合終了する
            return;
        }
        // ビル情報から警報情報リストを取得
        billInfo = (BilSttnDetailBillInfo) billInfoList.get(0);
        alarmInfoList = billInfo.getAlarmInfoList();

        int alarmInfoListCount = alarmInfoList.size();
        for (int i = 0; i < alarmInfoListCount; i++) {

            // 警報情報リストより警報情報を取得
            alarmInfo = (BilSttnDetailAlarmInfo) alarmInfoList.get(i);

            // 発生・復旧識別が「発生」及び発生中画面表示フラグが「表示」の場合
            if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.GENERATING
                && alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_YES) {

                // 警報ID一致フラグ
                boolean genidChkFlg = false;

                int rowGroupListCount = rowGroupList.size();
                for (int j = 0; j < rowGroupListCount; j++) {

                    // 行グループリストより行グループを取得
                    BilSttnDetailRowGroup rowGroup = (BilSttnDetailRowGroup) rowGroupList.get(j);

                    // 発生警報IDが一致した場合
                    if (alarmInfo.getGenId() == rowGroup.getAlarmInfo().getGenId()) {

                        // 行グループリストの指定位置に行グループを更新
                        rowGroupList.set(j, new BilSttnDetailRowGroup(this, alarmInfo));
                        genidChkFlg = true;
                        if (MHH.isDebug()) {
                            MHH.debug("非同期警報受信イベント処理：行グループリストの指定位置に行グループを更新");
                        }
                        break;
                    }
                }

                // 警報ID一致フラグが一致しなかった場合
                if (!genidChkFlg) {

                    // 行グループリストに行グループを追加
                    rowGroupList.add(new BilSttnDetailRowGroup(this, alarmInfo));
                    // 共有警報をカウントアップする
                    countComCnt(alarmInfo, true);
                }
            // 発生・復旧識別が「発生・復旧」の場合
            } else if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.GEN_AND_REST) {

                int rowGroupListCount = rowGroupList.size();
                long rowGroupAlarmGenId = NullValueConstants.LONG_NULL;
                for (int j = 0; j < rowGroupListCount; j++) {

                    // 行グループリストより行グループを取得
                    BilSttnDetailRowGroup rowGroup = (BilSttnDetailRowGroup) rowGroupList.get(j);

                    // 発生警報IDが一致した場合
                    rowGroupAlarmGenId = rowGroup.getAlarmInfo().getGenId();
                    if (alarmInfo.getGenId() == rowGroupAlarmGenId) {

                        // 行グループリストより行グループを削除
                        rowGroupList.remove(j);
                        // 共有警報をカウントダウンする
                        countComCnt(rowGroup.getAlarmInfo(), false);
                        if (MHH.isDebug()) {
                            MHH.debug("非同期警報受信イベント処理：行グループリストより行グループを削除");
                        }
                        break;
                    }
                }
                if (MHH.isDebug()) {
                    MHH.debug("警報情報発生警報ＩＤ = "
                            + alarmInfo.getGenId()
                            + ":行グループの発生警報ＩＤ = "
                            + rowGroupAlarmGenId);
                }
            }
        }

        // イベントパラメータのビルＩＤがnullでない場合
        if (((IMonitoringEventParameters) readHelper).getBillId() != null) {
            // 警報確認無しのステータスで電文受信した場合、警報キャッシュ側の情報は削除される
            // 同様に、画面上の警報も削除を行う
            // 警報ＩＤ重複チェックを行うためのHashSetを取得
            // ビル状況詳細機能で使用する警報キャッシュの参照処理のオブジェクトを生成
            BilSttnDetailCacheInitReader initReader = new BilSttnDetailCacheInitReader();
            // 警報キャッシュからビルIDに該当するビル情報及び、警報情報を取得する
            List bilInfoList
                    = (List) manager.readCache(initReader, ((IMonitoringEventParameters) readHelper).getBillId());
            HashSet genIdCheckSet = this.getGenIdCheckSet(bilInfoList);
            for (int i = rowGroupList.size() - 1; i >= 0; i--) {

                // 行グループリストより行グループを取得
                BilSttnDetailRowGroup rowGroup = (BilSttnDetailRowGroup) rowGroupList.get(i);
                // 行グループ削除判定フラグがtrueの場合
                if (this.judgeDeleteRowGroup(genIdCheckSet, rowGroup, readHelper)) {
                    // 行グループリストより行グループを削除
                    rowGroupList.remove(i);
                    // 共有警報をカウントダウンする
                    countComCnt(rowGroup.getAlarmInfo(), false);
                    if (MHH.isDebug()) {
                        MHH.debug("非同期警報受信イベント処理：イベントパラメータのビルＩＤで行グループリストより行グループを削除");
                    }
                }
            }
        }

        // ビル状態等、インジケータ情報を更新
        updateBilInfo(billInfo);

        // CWK2-0236PT2 削除開始
        //// 同じビルの警報情報をすべて更新する
        //setTableBillInfo(rowGroupList);
        // CWK2-0236PT2 削除終了
    }

    /**
     * <p>[概 要] 状態変化受信イベントが発生した場合に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-22 変更</p>
     * @param eventParameters 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @throws AlarmCacheException 警報キャッシュの I/O に失敗した場合
     */
    private void evtChangeState(IMonitoringEventParameters eventParameters) throws AlarmCacheException {

        if (MHH.isDebug()) {

            MHH.debug("状態変化受信イベント処理開始");
        }

        // 非同期イベントが対象のビルでない場合、処理を終了する。
        if (!checkBillId(eventParameters)) {

            return;
        }

        // 状態変化では以下の処理がある。
        //  １．発生→１．１更新
        //            １．２追加
        //  ２．削除
        // 自画面で発生した共有警報をリーダーから取得するが、
        // すでに表示されている発生警報については -1 件としてカウントする必要がある

        // ビル状況詳細機能で使用する警報情報リスト
        List alarmInfoList = null;
        // 表示されているテーブルを取得
        BaseTable visibleTable = getVisibleTable();
        // ビル状況詳細機能で使用する警報キャッシュの参照処理のオブジェクトを生成
        BilSttnDetailCacheUpdReader reader = new BilSttnDetailCacheUpdReader();
        // 警報キャッシュマネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();
        // 状態変化受信警報キャッシュの参照処理を実行
        List bilInfoList = (List) manager.readCache(reader, eventParameters);

        // ※警報キャッシュに該当のビル情報が存在しない場合
        if (bilInfoList == null || bilInfoList.size() < 1) {
            // 処理を終了
            return;
        }

        BilSttnDetailBillInfo rkBilInfo = (BilSttnDetailBillInfo) bilInfoList.get(0);

        alarmInfoList = rkBilInfo.getAlarmInfoList();

        // 表示されているテーブルより行グループリストを取得
        List rowGroupList = visibleTable.getSnapShotGroupRowList();
        // ビル状況詳細機能で使用する警報情報
        BilSttnDetailAlarmInfo alarmInfo;

        // ソート用比較オブジェクトを設定
        visibleTable.setComparator(new BilSttnDetailComparator(priorityCode, priorityOrder));

        int alarmInfoListCount = alarmInfoList.size();
        for (int i = 0; i < alarmInfoListCount; i++) {

            // 警報情報リストより警報情報取得
            alarmInfo = (BilSttnDetailAlarmInfo) alarmInfoList.get(i);

            int rowGroupListCount = rowGroupList.size();
            int j = 0;
            do {

                if (j ==  rowGroupListCount) {

                    // 発生・復旧識別が「発生」及び発生中画面表示フラグが「表示」の場合
                    if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.GENERATING
                        && alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_YES) {

                        // 警報情報より行グループを生成
                        BilSttnDetailRowGroup rowGroup = new BilSttnDetailRowGroup(this, alarmInfo);

                        // 並べ替え条件が変更されていない場合
                        if (priorityCode[0] == BilSttnDetailCL.LIST_ITEM_VALUE[0][1]
                            && priorityCode[1] == BilSttnDetailCL.LIST_ITEM_VALUE[0][1]
                            && priorityCode[2] == BilSttnDetailCL.LIST_ITEM_VALUE[0][1]
                            && priorityCode[3] == BilSttnDetailCL.LIST_ITEM_VALUE[0][1]) {

                            // 追加する行グループの位置を取得
                            int rowIndex = BilSttnDetailSystemDefaultSorter.getIndex(rowGroupList, alarmInfo) + 1;
                            // 行グループリストの指定位置に行グループを追加
                            rowGroupList.add(rowIndex, rowGroup);
                            // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
                            BilSttnDetailCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, rowIndex);
                            // 表示されているテーブルの指定位置に行グループを挿入
                            visibleTable.insertTableRowGroup(rowGroup, rowIndex);
                        } else {

                            // 追加する行グループの位置を取得
                            int rowIndex = visibleTable.getComparedTableRowIndex(rowGroup);
                            // 行グループリストに行グループを追加
                            rowGroupList.add(rowIndex, rowGroup);
                            // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
                            BilSttnDetailCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, rowIndex);
                            // 表示されているテーブルの指定位置に行グループを挿入
                            visibleTable.insertTableRowGroup(rowGroup, rowIndex);
                        }
                        // 共有警報をカウントアップする
                        countComCnt(alarmInfo, true);
                    }

                    break;
                }

                // 行グループリストより行グループを取得
                BilSttnDetailRowGroup rowGroup = (BilSttnDetailRowGroup) rowGroupList.get(j);

                // 発生警報IDが一致した場合
                if (alarmInfo.getGenId() ==  rowGroup.getAlarmInfo().getGenId()) {

                    // 発生・復旧識別が「発生」及び発生中画面表示フラグが「表示」の場合
                    if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.GENERATING
                        && alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_YES) {

                        // 行グループより1行目の行を取得
                        FirstTableRow firstRow =
                            (FirstTableRow) rowGroup.getTableRow(BilSttnDetailRowGroup.FIRST_TABLE_ROW);
                        // 診断を設定
                        firstRow.setCheck(alarmInfo.getTableGenShindanG());
                        //v2_2-22 追加開始
                        rowGroup.setShindanCharColor(firstRow.getCellStyleAt(BilSttnDetailRowGroup.CELL_CHECK),
                                alarmInfo.getShindanStateFlag(),
                                alarmInfo.getGenShindanG());
                        //v2_2-22 追加終了

                        // マスク設定(警報)を設定
                        firstRow.setMaskAlarm(alarmInfo.getTableNewestKeihoMskcFlg());
                        // マスク設定(停電)を設定
                        firstRow.setMaskPowerFail(alarmInfo.getTableNewestTidenmskcFlg());
                        // マスク設定(多発)を設定
                        firstRow.setMaskMany(alarmInfo.getTableNewestManyMaskFlg());
                        // マスク設定(遠試)を設定
                        firstRow.setMaskRemote(alarmInfo.getTableNewestEnsikenFlg());

                        // 行グループ内の警報情報の最新診断グループ識別(発生)を設定
                        rowGroup.getAlarmInfo().setGenShindanG(alarmInfo.getGenShindanG());
                        //v2_2-22 追加行
                        //行グループ内の警報情報の診断情報採取状態フラグを設定
                        rowGroup.getAlarmInfo().setShindanStateFlag(alarmInfo.getShindanStateFlag());
                        // 行グループ内の警報情報の最新警報マスク中フラグを設定
                        rowGroup.getAlarmInfo().setNewestKeihoMskcFlg(alarmInfo.getNewestKeihoMskcFlg());
                        // 行グループ内の警報情報の最新停電マスク中フラグを設定
                        rowGroup.getAlarmInfo().setNewestTidenmskcFlg(alarmInfo.getNewestTidenmskcFlg());
                        // 行グループ内の警報情報の最新多発警報マスク中フラグを設定
                        rowGroup.getAlarmInfo().setNewestManyMaskFlg(alarmInfo.getNewestManyMaskFlg());
                        // 行グループ内の警報情報の最新遠隔試験中フラグを設定
                        rowGroup.getAlarmInfo().setNewestEnsikenFlg(alarmInfo.getNewestEnsikenFlg());
                        // 行グループ内の警報情報の最新RE試験中フラグ
                        rowGroup.getAlarmInfo().setNewestResikenFlg(alarmInfo.getNewestResikenFlg());
                        // 行グループ内の警報情報の最新M系異常中フラグ
                        rowGroup.getAlarmInfo().setNewestMTroublecFlg(alarmInfo.getNewestMTroublecFlg());
                        // 行グループ内の警報情報の最新装置試験中フラグ
                        rowGroup.getAlarmInfo().setNewestSikenFlg(alarmInfo.getNewestSikenFlg());
                        // 行グループ内の警報情報の最新新設中試験モードフラグ
                        rowGroup.getAlarmInfo().setNewestSinsetuFlg(alarmInfo.getNewestSinsetuFlg());

                        // 行グループリストの指定位置の行グループを更新
                        rowGroupList.set(j, rowGroup);

                        // CWK2-0218PT 追加開始
                        // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
                        BilSttnDetailCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, j);
                        // CWK2-0218PT 追加終了
                    } else if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.GEN_AND_REST) {

                        // 行グループリストより行グループを削除
                        IBaseTableRowGroup removeTarget = (IBaseTableRowGroup) rowGroupList.remove(j);
                        // 行グループリストの指定位置の行を削除した場合の表示・非表示を設定
                        BilSttnDetailCellOnOff.setDeleteRowGroupCellOnOff(rowGroupList, j);
                        // テーブルより行グループを削除
                        visibleTable.removeTableRowGroup(removeTarget);
                        // 共有警報をカウントダウンする
                        countComCnt(rowGroup.getAlarmInfo(), false);
                    }

                    break;
                }

                j++;
            } while (j < rowGroupListCount + 1);
        }

        // イベントパラメータのビルＩＤがnullでない場合
        if (eventParameters.getBillId() != null) {
            // 警報確認無しのステータスで電文受信した場合、警報キャッシュ側の情報は削除される
            // 同様に、画面上の警報も削除を行う
            // 警報ＩＤ重複チェックを行うためのHashSetを取得
            // ビル状況詳細機能で使用する警報キャッシュの参照処理のオブジェクトを生成
            BilSttnDetailCacheInitReader initReader = new BilSttnDetailCacheInitReader();
            // 警報キャッシュからビルIDに該当するビル情報及び、警報情報を取得する
            List cacheBilInfoList = (List) manager.readCache(initReader, eventParameters.getBillId());
            HashSet genIdCheckSet = this.getGenIdCheckSet(cacheBilInfoList);
            for (int i = rowGroupList.size() - 1; i >= 0; i--) {

                // 行グループリストより行グループを取得
                BilSttnDetailRowGroup rowGroup = (BilSttnDetailRowGroup) rowGroupList.get(i);
                // 行グループ削除判定フラグがtrueの場合
                if (this.judgeDeleteRowGroup(genIdCheckSet, rowGroup, eventParameters)) {
                    // 行グループリストより行グループを削除
                    IBaseTableRowGroup removeTarget = (IBaseTableRowGroup) rowGroupList.remove(i);
                    // 行グループリストの指定位置の行を削除した場合の表示・非表示を設定
                    BilSttnDetailCellOnOff.setDeleteRowGroupCellOnOff(rowGroupList, i);
                    // テーブルより行グループを削除
                    visibleTable.removeTableRowGroup(removeTarget);
                    // 共有警報をカウントダウンする
                    countComCnt(rowGroup.getAlarmInfo(), false);
                }
            }
        }

        // ビル状態等、インジケータ情報を更新
        updateBilInfo(rkBilInfo);
        // 表示されているテーブルより行グループリストを取得
        rowGroupList = visibleTable.getSnapShotGroupRowList();

        // CWK2-0236PT2 削除開始
        //// 同じビルの警報情報をすべて更新
        //setTableBillInfo(rowGroupList);
        // CWK2-0236PT2 削除開始

        // 行グループリストのセルの表示・非表示を設定
        BilSttnDetailCellOnOff.setCellOnOff(rowGroupList);
    }

    /**
     * <p>[概 要] 状態変化受信イベントが発生した場合に呼ばれます。</p>
     * <p>[詳 細] テーブルの描画に関する処理をダブルバッファリングで実装します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-22 変更</p>
     * @param readHelper   警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @param rowGroupList 行グループリスト
     * @throws AlarmCacheException 警報キャッシュの I/O に失敗した場合
     */
    private void evtChangeState(Object readHelper, List rowGroupList) throws AlarmCacheException {

        if (MHH.isDebug()) {

            MHH.debug("状態変化受信イベント（ダブルバッファ）処理開始");
        }

        // 非同期イベントが対象のビルでない場合、処理を終了する。
        if (!checkBillId((IMonitoringEventParameters)readHelper)) {

            return;
        }

        // 状態変化では以下の処理がある。
        //  １．発生→１．１更新
        //            １．２追加
        //  ２．削除
        // 自画面で発生した共有警報をリーダーから取得するが、
        // すでに表示されている発生警報については -1 件としてカウントする必要がある

        // ビル状況詳細機能で使用する警報情報リスト
        List alarmInfoList = null;
        // ビル状況詳細機能で使用する警報キャッシュの参照処理のオブジェクトを生成
        BilSttnDetailCacheUpdReader reader = new BilSttnDetailCacheUpdReader();
        // 警報キャッシュマネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();
        // 状態変化受信警報キャッシュの参照処理を実行
        List bilInfoList = (List) manager.readCache(reader, readHelper);
        // ビル状況詳細機能で使用する警報情報
        BilSttnDetailAlarmInfo alarmInfo;

        // ※警報キャッシュに該当のビル情報が存在しない場合
        if (bilInfoList == null || bilInfoList.size() < 1) {

            // 処理を終了
            return;
        }
        // ビル情報から警報情報リストを取得
        BilSttnDetailBillInfo rkBilInfo = (BilSttnDetailBillInfo) bilInfoList.get(0);
        alarmInfoList = rkBilInfo.getAlarmInfoList();

        int alarmInfoListCount = alarmInfoList.size();
        for (int i = 0; i < alarmInfoListCount; i++) {

            // 警報情報リストより警報情報を取得
            alarmInfo = (BilSttnDetailAlarmInfo) alarmInfoList.get(i);

            int rowGroupListCount = rowGroupList.size();
            int j = 0;
            do {

                if (j ==  rowGroupListCount) {

                    // 発生・復旧識別が「発生」及び発生中画面表示フラグが「表示」の場合
                    if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.GENERATING
                        && alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_YES) {

                        // 警報情報より行グループを生成
                        BilSttnDetailRowGroup rowGroup = new BilSttnDetailRowGroup(this, alarmInfo);
                        // 行グループリストに行グループを追加
                        rowGroupList.add(rowGroup);
                        // 共有警報をカウントアップする
                        countComCnt(alarmInfo, true);
                    }

                    break;
                }

                // 行グループリストより行グループを取得
                BilSttnDetailRowGroup rowGroup = (BilSttnDetailRowGroup) rowGroupList.get(j);

                // 発生警報IDが一致した場合
                if (alarmInfo.getGenId() == rowGroup.getAlarmInfo().getGenId()) {

                    // 発生・復旧識別が「発生」及び発生中画面表示フラグが「表示」の場合
                    if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.GENERATING
                        && alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_YES) {

                        // 行グループより1行目の行を取得
                        FirstTableRow firstRow =
                            (FirstTableRow) rowGroup.getTableRow(BilSttnDetailRowGroup.FIRST_TABLE_ROW);
                        // 診断を設定
                        firstRow.setCheck(alarmInfo.getTableGenShindanG());

                        //v2_2-22 追加開始
                        rowGroup.setShindanCharColor(firstRow.getCellStyleAt(BilSttnDetailRowGroup.CELL_CHECK),
                                alarmInfo.getShindanStateFlag(),
                                alarmInfo.getGenShindanG());
                        //v2_2-22 追加終了
                        // マスク設定(警報)を設定
                        firstRow.setMaskAlarm(alarmInfo.getTableNewestKeihoMskcFlg());
                        // マスク設定(停電)を設定
                        firstRow.setMaskPowerFail(alarmInfo.getTableNewestTidenmskcFlg());
                        // マスク設定(多発)を設定
                        firstRow.setMaskMany(alarmInfo.getTableNewestManyMaskFlg());
                        // マスク設定(遠試)を設定
                        firstRow.setMaskRemote(alarmInfo.getTableNewestEnsikenFlg());

                        // 行グループ内の警報情報の最新診断グループ識別(発生)を設定
                        rowGroup.getAlarmInfo().setGenShindanG(alarmInfo.getGenShindanG());
                        //v2_2-22 追加行
                        //行グループ内の警報情報の診断情報採取状態フラグを設定
                        rowGroup.getAlarmInfo().setShindanStateFlag(alarmInfo.getShindanStateFlag());
                        // 行グループ内の警報情報の最新警報マスク中フラグを設定
                        rowGroup.getAlarmInfo().setNewestKeihoMskcFlg(alarmInfo.getNewestKeihoMskcFlg());
                        // 行グループ内の警報情報の最新停電マスク中フラグを設定
                        rowGroup.getAlarmInfo().setNewestTidenmskcFlg(alarmInfo.getNewestTidenmskcFlg());
                        // 行グループ内の警報情報の最新多発警報マスク中フラグを設定
                        rowGroup.getAlarmInfo().setNewestManyMaskFlg(alarmInfo.getNewestManyMaskFlg());
                        // 行グループ内の警報情報の最新遠隔試験中フラグを設定
                        rowGroup.getAlarmInfo().setNewestEnsikenFlg(alarmInfo.getNewestEnsikenFlg());
                        // 行グループ内の警報情報の最新RE試験中フラグ
                        rowGroup.getAlarmInfo().setNewestResikenFlg(alarmInfo.getNewestResikenFlg());
                        // 行グループ内の警報情報の最新M系異常中フラグ
                        rowGroup.getAlarmInfo().setNewestMTroublecFlg(alarmInfo.getNewestMTroublecFlg());
                        // 行グループ内の警報情報の最新装置試験中フラグ
                        rowGroup.getAlarmInfo().setNewestSikenFlg(alarmInfo.getNewestSikenFlg());
                        // 行グループ内の警報情報の最新新設中試験モードフラグ
                        rowGroup.getAlarmInfo().setNewestSinsetuFlg(alarmInfo.getNewestSinsetuFlg());

                        // 行グループリストの指定位置の行グループを更新
                        rowGroupList.set(j, rowGroup);
                    // 発生・復旧識別が「発生・復旧」の場合
                    } else if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.GEN_AND_REST) {

                        // 行グループリストより行グループを削除
                        rowGroupList.remove(j);
                        // 共有警報をカウントダウンする
                        countComCnt(rowGroup.getAlarmInfo(), false);
                    }

                    break;
                }

                j++;
            } while (j < rowGroupListCount + 1);
        }

        // イベントパラメータのビルＩＤがnullでない場合
        if (((IMonitoringEventParameters) readHelper).getBillId() != null) {
            // 警報確認無しのステータスで電文受信した場合、警報キャッシュ側の情報は削除される
            // 同様に、画面上の警報も削除を行う
            // 警報ＩＤ重複チェックを行うためのHashSetを取得
            // ビル状況詳細機能で使用する警報キャッシュの参照処理のオブジェクトを生成
            BilSttnDetailCacheInitReader initReader = new BilSttnDetailCacheInitReader();
            // 警報キャッシュからビルIDに該当するビル情報及び、警報情報を取得する
            List cacheBilInfoList
                    = (List) manager.readCache(initReader, ((IMonitoringEventParameters) readHelper).getBillId());
            HashSet genIdCheckSet = this.getGenIdCheckSet(cacheBilInfoList);
            for (int i = rowGroupList.size() - 1; i >= 0; i--) {

                // 行グループリストより行グループを取得
                BilSttnDetailRowGroup rowGroup = (BilSttnDetailRowGroup) rowGroupList.get(i);
                // 行グループ削除判定フラグがtrueの場合
                if (this.judgeDeleteRowGroup(genIdCheckSet, rowGroup, readHelper)) {
                    // 行グループリストより行グループを削除
                    rowGroupList.remove(i);
                    // 共有警報をカウントダウンする
                    countComCnt(rowGroup.getAlarmInfo(), false);
                    if (MHH.isDebug()) {
                        MHH.debug("非同期警報受信イベント処理：イベントパラメータのビルＩＤで行グループリストより行グループを削除");
                    }
                }
            }
        }

        // ビル状態等、インジケータ情報を更新
        updateBilInfo(rkBilInfo);

        // CWK2-0236PT2 削除開始
        //// 同じビルの警報情報をすべて更新
        //setTableBillInfo(rowGroupList);
        // CWK2-0236PT2 削除終了
    }

    /**
     * <p>[概 要] 多発マスク設定イベントが発生した場合に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param readHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @throws AlarmCacheException 警報キャッシュの I/O に失敗した場合
     */
    private void evtMaskOn(IMonitoringEventParameters readHelper) throws AlarmCacheException {

        if (MHH.isDebug()) {
            MHH.debug("多発マスク設定イベント処理開始");
        }

        // 非同期イベントが対象のビルでない場合、処理を終了する。
        if (!checkBillId(readHelper)) {

            return;
        }
        // ビル状況詳細機能で使用するビル情報リスト
        List billInfoList = null;
        // ビル状況詳細機能で使用する警報情報リスト
        List alarmInfoList = null;
        // 表示されているテーブルを取得
        BaseTable visibleTable = getVisibleTable();
        // ビル状況詳細機能で使用する警報キャッシュの参照処理のオブジェクトを生成
        BilSttnDetailCacheUpdReader reader = new BilSttnDetailCacheUpdReader();
        // 警報キャッシュマネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();
        // 警報キャッシュの参照処理を実行
        billInfoList = (List) manager.readCache(reader, readHelper);
        // 表示されているテーブルより行グループリストを取得
        List rowGroupList = visibleTable.getSnapShotGroupRowList();
        // ビル状況詳細機能で使用するビル情報
        BilSttnDetailBillInfo billInfo;
        // ビル状況詳細機能で使用する警報情報
        BilSttnDetailAlarmInfo alarmInfo;

        // ビル情報、警報情報の取得
        if (billInfoList == null || billInfoList.size() < 1) {

            // ビル情報が存在しなかった場合終了する
            return;
        }
        billInfo = (BilSttnDetailBillInfo) billInfoList.get(0);
        alarmInfoList = billInfo.getAlarmInfoList();

        // 並べ替え条件が変更されていない場合
        if (priorityCode[0] == LIST_ITEM_VALUE[0][1]
            && priorityCode[1] == LIST_ITEM_VALUE[0][1]
            && priorityCode[2] == LIST_ITEM_VALUE[0][1]) {

            int alarmInfoListCount = alarmInfoList.size();
            for (int i = 0; i < alarmInfoListCount; i++) {

                // 警報情報リストより警報情報取得
                alarmInfo = (BilSttnDetailAlarmInfo) alarmInfoList.get(i);

                // 発生中画面表示フラグが「表示」の場合
                if (alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_YES) {

                    // 警報ID一致フラグ
                    boolean isFinder = false;

                    int rowGroupListCount = rowGroupList.size();
                    for (int j = 0; j < rowGroupListCount; j++) {

                        // 行グループリストより行グループを取得
                        BilSttnDetailRowGroup tableRowGroup = (BilSttnDetailRowGroup) rowGroupList.get(j);

                        // 発生警報IDが一致した場合
                        if (alarmInfo.getGenId() == tableRowGroup.getAlarmInfo().getGenId()) {

                            // 警報情報に多発警報マスクフラグを設定
                            tableRowGroup.getAlarmInfo().setNewestManyMaskFlg(alarmInfo.getNewestManyMaskFlg());
                            // 行グループリストの指定位置の行グループを更新
                            // CWK2-0091 MA 修正開始
                            //rowGroupList.set(i, tableRowGroup);
                            rowGroupList.set(j, tableRowGroup);
                            // CWK2-0091 MA 修正終了
                            // 行グループより1行目の行を取得
                            FirstTableRow firstRow =
                                (FirstTableRow) tableRowGroup.getTableRow(BilSttnDetailRowGroup.FIRST_TABLE_ROW);
                            // マスク設定(多発)を設定
                            firstRow.setMaskMany(tableRowGroup.getAlarmInfo().getTableNewestManyMaskFlg());
                            // CWK2-0091 MA 追加開始
                            // 行グループより２行目の行を取得
                            SecondTableRow secondRow =
                                (SecondTableRow) tableRowGroup.getTableRow(BilSttnDetailRowGroup.SECOND_TABLE_ROW);
                            // ＲＥ状態を消去する
                            secondRow.setFloorErase();
                            // 行グループより４行目の行を取得
                            FourthTableRow fourthRow =
                                (FourthTableRow) tableRowGroup.getTableRow(BilSttnDetailRowGroup.FORTH_TABLE_ROW);
                            // 設備状態を消去する
                            fourthRow.setEquipStateErase();
                            // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
                            BilSttnDetailCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, j);
                            // CWK2-0091 MA 追加終了
                            isFinder = true;
                            break;
                        }
                    }

                    // 警報ID一致フラグが一致しなかった場合
                    if (!isFinder) {

                        // 警報情報より行グループを生成
                        BilSttnDetailRowGroup rowGroup = new BilSttnDetailRowGroup(this, alarmInfo);
                        // 追加する行グループの位置を取得
                        int rowIndex = BilSttnDetailSystemDefaultSorter.getIndex(rowGroupList, alarmInfo) + 1;
                        // 行グループリストの指定位置に行グループを追加
                        rowGroupList.add(rowIndex, rowGroup);
                        // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
                        BilSttnDetailCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, rowIndex);
                        // 表示されているテーブルの指定位置に行グループを挿入
                        visibleTable.insertTableRowGroup(rowGroup, rowIndex);
                        // 共有警報をカウントアップする
                        countComCnt(alarmInfo, true);
                    }
                }
            }

        // 並べ替え条件が変更されている場合
        } else {

            // ソート用比較オブジェクトを設定
            visibleTable.setComparator(new BilSttnDetailComparator(priorityCode, priorityOrder));

            int alarmInfoListCount = alarmInfoList.size();
            for (int i = 0; i < alarmInfoListCount; i++) {

                // 警報情報リストより警報情報を取得
                alarmInfo = (BilSttnDetailAlarmInfo) alarmInfoList.get(i);

                // 発生中画面表示フラグが「表示」の場合
                if (alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_YES) {

                    // 警報ID一致フラグ
                    boolean isFinder = false;

                    int rowGroupListCount = rowGroupList.size();
                    for (int j = 0; j < rowGroupListCount; j++) {

                        // 行グループリストより行グループを取得
                        BilSttnDetailRowGroup tableRowGroup = (BilSttnDetailRowGroup) rowGroupList.get(j);

                        // 発生警報IDが一致する場合
                        if (alarmInfo.getGenId() == tableRowGroup.getAlarmInfo().getGenId()) {

                            // 警報情報に多発警報マスクフラグを設定
                            tableRowGroup.getAlarmInfo().setNewestManyMaskFlg(alarmInfo.getNewestManyMaskFlg());
                            // 行グループリストの指定位置の行グループを更新
                            // CWK2-0091 MA 修正開始
                            //rowGroupList.set(i, tableRowGroup);
                            rowGroupList.set(j, tableRowGroup);
                            // CWK2-0091 MA 修正終了
                            // 行グループより1行目の行を取得
                            FirstTableRow firstRow =
                                (FirstTableRow) tableRowGroup.getTableRow(BilSttnDetailRowGroup.FIRST_TABLE_ROW);
                            // マスク設定(多発)を設定
                            firstRow.setMaskMany(tableRowGroup.getAlarmInfo().getTableNewestManyMaskFlg());
                            // CWK2-0091 MA 追加開始
                            // 行グループより２行目の行を取得
                            SecondTableRow secondRow =
                                (SecondTableRow) tableRowGroup.getTableRow(BilSttnDetailRowGroup.SECOND_TABLE_ROW);
                            // ＲＥ状態を消去する
                            secondRow.setFloorErase();
                            // 行グループより４行目の行を取得
                            FourthTableRow fourthRow =
                                (FourthTableRow) tableRowGroup.getTableRow(BilSttnDetailRowGroup.FORTH_TABLE_ROW);
                            // 設備状態を消去する
                            fourthRow.setEquipStateErase();
                            // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
                            BilSttnDetailCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, j);
                            // CWK2-0091 MA 追加終了
                            isFinder = true;
                            break;
                        }
                    }

                    // 警報IDフラグが一致しなかった場合
                    if (!isFinder) {

                        // 警報情報より行グループを生成
                        BilSttnDetailRowGroup rowGroup = new BilSttnDetailRowGroup(this, alarmInfo);
                        // 追加する行グループの位置を取得
                        int rowIndex = visibleTable.getComparedTableRowIndex(rowGroup);
                        // 行グループリストに追加
                        rowGroupList.add(rowIndex, rowGroup);
                        // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
                        BilSttnDetailCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, rowIndex);
                        // 表示されているテーブルの指定位置に行グループを挿入
                        visibleTable.insertTableRowGroup(rowGroup, rowIndex);
                        // 共有警報をカウントアップする
                        countComCnt(alarmInfo, true);
                    }
                }
            }
        }

        // 警報インジケータの更新
        updateMenuIndicator(billInfo);

    }

    /**
     * <p>[概 要] 多発マスク設定イベントが発生した場合に呼ばれます。</p>
     * <p>[詳 細] テーブルの描画に関する処理をダブルバッファリングで実装します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param readHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @param rowGroupList 行グループリスト
     * @throws AlarmCacheException 警報キャッシュの I/O に失敗した場合
     */
    private void evtMaskOn(Object readHelper, List rowGroupList) throws AlarmCacheException {

        if (MHH.isDebug()) {
            MHH.debug("多発マスク設定イベント（ダブルバッファ）処理開始");
        }

        // 非同期イベントが対象のビルでない場合、処理を終了する。
        if (!checkBillId((IMonitoringEventParameters)readHelper)) {
            return;
        }

        // ビル状況詳細機能で使用するビル情報リスト
        List billInfoList = null;
        // ビル状況詳細機能で使用する警報情報リスト
        List alarmInfoList = null;
        // ビル状況詳細機能で使用する警報キャッシュの参照処理のオブジェクトを生成
        BilSttnDetailCacheUpdReader reader = new BilSttnDetailCacheUpdReader();
        // 警報キャッシュマネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();
        // 警報キャッシュの参照処理を実行
        billInfoList = (List) manager.readCache(reader, readHelper);
        // ビル状況詳細機能で使用するビル情報
        BilSttnDetailBillInfo billInfo;
        // ビル状況詳細機能で使用する警報情報
        BilSttnDetailAlarmInfo alarmInfo;

        // ビル情報、警報情報の取得
        if (billInfoList == null || billInfoList.size() < 1) {
            if (MHH.isDebug()) {
                MHH.debug("非同期警報受信イベント処理：ビル情報が存在しなかった");
            }

            // ビル情報が存在しなかった場合終了する
            return;
        }
        // ビル情報から警報情報リストを取得
        billInfo = (BilSttnDetailBillInfo) billInfoList.get(0);
        alarmInfoList = billInfo.getAlarmInfoList();

        int alarmInfoListCount = alarmInfoList.size();
        for (int i = 0; i < alarmInfoListCount; i++) {

            // 警報情報リストより警報情報を取得
            alarmInfo = (BilSttnDetailAlarmInfo) alarmInfoList.get(i);

            // 発生中画面表示フラグが「表示」の場合
            if (alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_YES) {

                // 警報ID一致フラグ
                boolean isFinder = false;

                int rowGroupListCount = rowGroupList.size();
                for (int j = 0; j < rowGroupListCount; j++) {

                    // 行グループリストより行グループを取得
                    BilSttnDetailRowGroup rowGroup = (BilSttnDetailRowGroup) rowGroupList.get(j);

                    // 発生警報IDが一致した場合
                    if (alarmInfo.getGenId() == rowGroup.getAlarmInfo().getGenId()) {

                        // 行グループリストの指定位置に行グループを更新
                        rowGroupList.set(j, new BilSttnDetailRowGroup(this, alarmInfo));
                        isFinder = true;
                        if (MHH.isDebug()) {
                            MHH.debug("非同期警報受信イベント処理：行グループリストの指定位置に行グループを更新");
                        }
                        break;
                    }
                }

                // 警報ID一致フラグが一致しなかった場合
                if (!isFinder) {

                    // 行グループリストに行グループを追加
                    rowGroupList.add(new BilSttnDetailRowGroup(this, alarmInfo));
                    // 共有警報をカウントアップする
                    countComCnt(alarmInfo, true);
                }
            }
        }

        // 警報インジケータの更新
        updateMenuIndicator(billInfo);

    }

    /**
     * <p>[概 要] 多発マスク解除イベントが発生した場合に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param eventParams 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @throws AlarmCacheException 警報キャッシュの I/O に失敗した場合
     */
    private void evtMaskOff(ManyAlrmMskUnLockEventParameters eventParams) throws AlarmCacheException {

        if (MHH.isDebug()) {

            MHH.debug("多発マスク解除イベント処理開始");
        }

        // 非同期イベントが対象のビルでない場合、処理を終了する。
        if (!checkBillId(eventParams)) {

            return;
        }
        // ビル状況詳細機能で使用する警報情報リスト
        List alarmInfoList = null;
        // 表示されているテーブルを取得
        final BaseTable visibleTable = getVisibleTable();
        // ビル状況詳細機能多発マスク解除イベントで使用する警報キャッシュの参照処理のオブジェクトを生成
        BilSttnDetailManyAlrmMskUnLockCacheReader reader = new BilSttnDetailManyAlrmMskUnLockCacheReader();
        // 警報キャッシュマネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();
        // 警報キャッシュの参照処理を実行
        List bilInfoList = (List) manager.readCache(reader, eventParams);
        // 画面上に多発マスク解除の警報情報が存在するかを判定するフラグ
        boolean isFinder = false;

        if (bilInfoList == null || bilInfoList.size() < 1) {
            // 警報キャッシュに該当のビル情報が存在しない場合
            if (MHH.isDebug()) {
                MHH.debug("該当のビル情報が存在しない - 多発マスク解除イベント処理終了");
            }
            return;
        }

        BilSttnDetailBillInfo rkBilInfo = (BilSttnDetailBillInfo) bilInfoList.get(0);
        alarmInfoList = rkBilInfo.getAlarmInfoList();

        // 表示されているテーブルより行グループリストを取得
        List rowGroupList = visibleTable.getSnapShotGroupRowList();

        // 多発マスク解除イベントのパラメータ情報より発生警報IDを取得
        long genId = eventParams.getGenIdList()[0];

        int rowGroupListCount = rowGroupList.size();
        for (int i = 0; i < rowGroupListCount; i++) {

            // 行グループリストより行グループを取得
            BilSttnDetailRowGroup rowGroup = (BilSttnDetailRowGroup) rowGroupList.get(i);
            // この行グループに紐付く警報情報を取得
            BilSttnDetailAlarmInfo alarmInfo = rowGroup.getAlarmInfo();

            // 発生警報IDが一致した場合
            if (genId == alarmInfo.getGenId()) {

                // キャッシュから取得した項目が0件の場合
                if (alarmInfoList.isEmpty()) {

                    // 行グループリストより行グループを削除
                    IBaseTableRowGroup removeTarget = (IBaseTableRowGroup) rowGroupList.remove(i);
                    // テーブルより行グループを削除
                    visibleTable.removeTableRowGroup(removeTarget);

                    // ０件の場合警報が存在しなくなったので自ビルで発生した共有警報の件数を減らす
                    countComCnt(alarmInfo, false);

                } else {

                    // 警報情報より行グループを作成
                    final BilSttnDetailRowGroup newRowGroup = new BilSttnDetailRowGroup(this,
                            (BilSttnDetailAlarmInfo) alarmInfoList.get(0));

                    // 行グループリストの行グループを更新
                    rowGroupList.set(i, newRowGroup);
                    // CWK2-0091 MA 追加開始
                    // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
                    BilSttnDetailCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, i);
                    // CWK2-0091 MA 追加終了

                    final int index = i;

                    try {

                        // AWTイベントディスパッチスレッドで非同期的に実行
                        SwingUtilities.invokeAndWait(new Runnable() {
                            public void run() {
                                // 表示されているテーブルより行グループを削除
                                visibleTable.removeTableRowGroup(index);
                                // 表示されているテーブルの指定位置に行グループを挿入
                                visibleTable.insertTableRowGroup(newRowGroup, index);
                            }
                        });
                    } catch (InterruptedException e) {

                        // 対応する必要はありません
                    } catch (InvocationTargetException e) {

                        // 対応する必要はありません
                    }
                    // 警報種別が変わるのでカウントダウンする
                    countComCnt(alarmInfo, false);
                    // 新しくカウントアップする
                    countComCnt(newRowGroup.getAlarmInfo(), true);

                }
                isFinder = true;
                break;
            }
        }

        // 画面上にマスク解除の警報情報が存在しない場合
        if (!isFinder && !alarmInfoList.isEmpty()) {

            // 警報情報リストよりビル状況一覧機能で使用する警報情報を取得
            BilSttnDetailAlarmInfo alarmInfo = (BilSttnDetailAlarmInfo) alarmInfoList.get(0);

            // 警報情報より行グループを生成
            BilSttnDetailRowGroup rowGroup = new BilSttnDetailRowGroup(this, alarmInfo);

            // 並べ替え条件が変更されていない場合
            if (priorityCode[0] == BilSttnDetailCL.LIST_ITEM_VALUE[0][1]
                && priorityCode[1] == BilSttnDetailCL.LIST_ITEM_VALUE[0][1]
                && priorityCode[2] == BilSttnDetailCL.LIST_ITEM_VALUE[0][1]
                && priorityCode[3] == BilSttnDetailCL.LIST_ITEM_VALUE[0][1]) {

                // 追加する行グループの位置を取得
                int rowIndex = BilSttnDetailSystemDefaultSorter.getIndex(rowGroupList, alarmInfo) + 1;
                // 行グループリストの指定位置に行グループを追加
                rowGroupList.add(rowIndex, rowGroup);
                // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
                BilSttnDetailCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, rowIndex);
                // 表示されているテーブルの指定位置に行グループを挿入
                visibleTable.insertTableRowGroup(rowGroup, rowIndex);

            } else {

                // 追加する行グループの位置を取得
                int rowIndex = visibleTable.getComparedTableRowIndex(rowGroup);
                // 行グループリストに行グループを追加
                rowGroupList.add(rowIndex, rowGroup);
                // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
                BilSttnDetailCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, rowIndex);
                // 表示されているテーブルの指定位置に行グループを挿入
                visibleTable.insertTableRowGroup(rowGroup, rowIndex);
            }
            // 新しくカウントアップする
            countComCnt(alarmInfo, true);

        }

        // 発生中警報情報の通信異常件数更新
        bilInfo.setCommTrblCnt(rkBilInfo.getCommTrblCnt());
        // 発生中警報情報の停電件数更新
        bilInfo.setPowerFailCnt(rkBilInfo.getPowerFailCnt());
        // 発生中警報情報のENG(運転)件数、発生中警報情報のENG(故障)件数更新
        bilInfo.setEngOpeCnt(rkBilInfo.getEngOpeCnt());
        bilInfo.setEngTrblCnt(rkBilInfo.getEngTrblCnt());
        // 発生中警報情報のB系件数更新
        bilInfo.setBcCnt(rkBilInfo.getBcCnt());
        // 警報インジケータの更新
        updateMenuIndicator(rkBilInfo);

        if (MHH.isDebug()) {
            MHH.debug("多発マスク解除イベント処理終了");
        }
    }

    /**
     * <p>[概 要] 多発マスク解除イベントが発生した場合に呼ばれます。</p>
     * <p>[詳 細] テーブルの描画に関する処理をダブルバッファリングで実装します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param readHelper   警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @param rowGroupList 行グループリスト
     * @throws AlarmCacheException 警報キャッシュの I/O に失敗したことを示す例外
     */
    private void evtMaskOff(Object readHelper, List rowGroupList) throws AlarmCacheException {

        if (MHH.isDebug()) {
            MHH.debug("多発マスク解除イベント（ダブルバッファ）処理開始");
        }
        // 非同期イベントが対象のビルでない場合、処理を終了する。
        if (!checkBillId((ManyAlrmMskUnLockEventParameters)readHelper)) {

            if (MHH.isDebug()) {

                MHH.debug("対象外のイベント - 多発マスク解除イベント処理終了");
            }
            return;
        }

        // ビル状況詳細機能で使用する警報情報リスト
        List alarmInfoList = null;
        // 多発警報マスク解除
        BilSttnDetailManyAlrmMskUnLockCacheReader reader
                = new BilSttnDetailManyAlrmMskUnLockCacheReader();
        // 警報キャッシュマネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();
        // 警報キャッシュの参照処理を実行
        List bilInfoList = (List) manager.readCache(reader, readHelper);
        // 画面上に多発マスク解除の警報情報が存在するかを判定するフラグ
        boolean isFinder = false;

        if (bilInfoList == null || bilInfoList.size() < 1) {

            // 警報キャッシュに該当のビル情報が存在しない場合
            if (MHH.isDebug()) {

                MHH.debug("該当のビル情報が存在しない - 多発マスク解除イベント処理終了");
            }
            return;
        }
        // ビル情報より警報情報リストを取得
        BilSttnDetailBillInfo rkBilInfo = (BilSttnDetailBillInfo) bilInfoList.get(0);
        alarmInfoList = rkBilInfo.getAlarmInfoList();

        // 非同期警報受信通知イベントのパラメータ情報を取得
        ManyAlrmMskUnLockEventParameters parameters = (ManyAlrmMskUnLockEventParameters) readHelper;
        // ビル状況詳細機能で使用する警報情報
        BilSttnDetailAlarmInfo alarmInfo;

        // 多発マスク解除イベントのパラメータ情報より発生警報IDを取得
        long genId = parameters.getGenIdList()[0];

        int rowGroupListCount = rowGroupList.size();
        for (int i = 0; i < rowGroupListCount; i++) {

            // 行グループリストより行グループを取得
            BilSttnDetailRowGroup rowGroup = (BilSttnDetailRowGroup) rowGroupList.get(i);
            // この行グループに紐付く警報情報を取得
            alarmInfo = rowGroup.getAlarmInfo();

            //発生警報IDが一致した場合
            if (genId == alarmInfo.getGenId()) {

                // キャッシュから取得した項目が0件の場合
                if (alarmInfoList.isEmpty()) {

                    // 行グループリストより行グループを削除
                    rowGroupList.remove(i);
                    // ０件の場合警報が存在しなくなったので自ビルで発生した共有警報の件数を減らす
                    countComCnt(alarmInfo, false);

                } else {

                    // 警報情報より行グループを作成
                    BilSttnDetailRowGroup newRowGroup = new BilSttnDetailRowGroup(this,
                            (BilSttnDetailAlarmInfo) alarmInfoList.get(0));

                    // 行グループリストの行グループを更新
                    rowGroupList.set(i, newRowGroup);

                    // 警報種別が変わるのでカウントダウンする
                    countComCnt(alarmInfo, false);
                    // 新しくカウントアップする
                    countComCnt(rowGroup.getAlarmInfo(), true);

                }
                isFinder = true;
                break;
            }
        }

        // 画面上にマスク解除の警報情報が存在しない場合
        if (!isFinder && !alarmInfoList.isEmpty()) {

            // 警報情報リストよりビル状況一覧機能で使用する警報情報を取得
            alarmInfo = (BilSttnDetailAlarmInfo) alarmInfoList.get(0);

            // 警報情報より行グループを作成
            BilSttnDetailRowGroup rowGroup =
                new BilSttnDetailRowGroup(this, alarmInfo);

            // 行グループリストの指定位置に行グループを追加
            rowGroupList.add(rowGroup);

            // 新しくカウントアップする
            countComCnt(alarmInfo, true);

        }

        // 発生中警報情報の通信異常件数更新
        bilInfo.setCommTrblCnt(rkBilInfo.getCommTrblCnt());
        // 発生中警報情報の停電件数更新
        bilInfo.setPowerFailCnt(rkBilInfo.getPowerFailCnt());
        // 発生中警報情報のENG(運転)件数、発生中警報情報のENG(故障)件数更新
        bilInfo.setEngOpeCnt(rkBilInfo.getEngOpeCnt());
        bilInfo.setEngTrblCnt(rkBilInfo.getEngTrblCnt());
        // 発生中警報情報のB系件数更新
        bilInfo.setBcCnt(rkBilInfo.getBcCnt());
        // 警報インジケータの更新
        updateMenuIndicator(rkBilInfo);

    }

    /**
     * <p>[概 要] 特定作業中更新イベントが発生した場合に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param aEventParams 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @throws AlarmCacheException 警報キャッシュの I/O に失敗した場合
     */
    private void evtUpdSpecifyWork(final TokuteiFlgEventParameters aEventParams) throws AlarmCacheException {
        if (MHH.isDebug()) {
            MHH.debug("特定作業中更新イベント処理開始");
        }

        // 警報確認詳細機能で使用する警報キャッシュの参照処理のオブジェクトを生成
        BilSttnDetailUpdSpecificWorkCacheReader reader = new BilSttnDetailUpdSpecificWorkCacheReader();
        // 警報キャッシュマネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();

        // ビルＩＤの取得
        String[] billIdList = aEventParams.getBillIdList();

        for (int i = 0; i < billIdList.length; i++) {

            // イベントパラメータのビルＩＤと画面上で保持しているのビルＩＤが一致した場合
            if (billIdList[i].equals(this.getBillId())) {

                // 警報キャッシュの参照処理を実行
                List specificWorkFlgList = (List) manager.readCache(reader, this.getBillId());

                // 特定作業中リストが取得出来た場合
                if (specificWorkFlgList.size() > 0) {

                    // 特定作業中フラグの取得
                    int specificWorkFlg = Integer.parseInt(specificWorkFlgList.get(0).toString());

                    // 画面情報の更新
                    this.bilInfo.setTokuteiOnFlg(specificWorkFlg);
                    // 特定作業中テキストボックスのスタイルを設定
                    this.setBilStatSpecifyWork(specificWorkFlg);
                }
                break;
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("特定作業中更新イベント処理終了");
        }
    }

    /**
     * <p>[概 要] 共有警報受信イベントが発生した場合に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param eventParams 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @throws AlarmCacheException 警報キャッシュの I/O に失敗した場合
     */
    private void eventReceiveCommonAlarm(CommonAlarmEventParameters eventParams) throws AlarmCacheException {
        if (MHH.isDebug()) {
            MHH.debug("共有警報受信イベント処理開始");
        }
        // 非同期イベントが対象のビルでない場合、処理を終了する。
        if (!checkBillId(eventParams)) {
            if (MHH.isDebug()) {
                MHH.debug("対象外のイベントにより、処理を終了します。");
            }
            return;
        }

        // ビル状況詳細機能で使用する警報キャッシュの参照処理のオブジェクトを生成
        BilSttnDetailReceiveCommonAlarmCacheReader reader
                = new BilSttnDetailReceiveCommonAlarmCacheReader();
        // 警報キャッシュマネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();

        List receiveCommonAlarmList = (List) manager.readCache(reader, eventParams);

        if (receiveCommonAlarmList != null
                && receiveCommonAlarmList.size() > 0) {

            // ビル情報を取得する
            BilSttnDetailBillInfo rkBilInfo
                    = (BilSttnDetailBillInfo) receiveCommonAlarmList.get(0);

            // 通信異常(共有)件数
            bilInfo.setCommTrblComCnt(rkBilInfo.getCommTrblComCnt());
            // Ｂ系(共有)件数
            bilInfo.setBcComCnt(rkBilInfo.getBcComCnt());
            // ENG(運転)(共有)件数
            bilInfo.setEngOpeComCnt(rkBilInfo.getEngOpeComCnt());
            // ENG(故障)(共有)件数
            bilInfo.setEngTrblComCnt(rkBilInfo.getEngTrblComCnt());
            // 停電（共有）件数
            bilInfo.setPowerFailComCnt(rkBilInfo.getPowerFailComCnt());

            // 通信異常件数
            bilInfo.setCommTrblCnt(rkBilInfo.getCommTrblCnt());
            // Ｂ系件数
            bilInfo.setBcCnt(rkBilInfo.getBcCnt());
            // ENG(運転)件数
            bilInfo.setEngOpeCnt(rkBilInfo.getEngOpeCnt());
            // ENG(故障)件数
            bilInfo.setEngTrblCnt(rkBilInfo.getEngTrblCnt());
            // 停電件数
            bilInfo.setPowerFailCnt(rkBilInfo.getPowerFailCnt());

            // 通信異常(共有)インジケータ更新
            setComAlarmCommTrbl(rkBilInfo.getCommTrblCnt(),
                    getSelfCommTrblCnt(),
                    rkBilInfo.getCommTrblComCnt(),
                    getSelfCommTrblComCnt());
            // 停電(共有)インジケータ更新
            setPowerFail(rkBilInfo.getPowerFailCnt(),
                    getSelfPowerFailCnt(),
                    rkBilInfo.getPowerFailComCnt(),
                    getSelfPowerFailComCnt());
            // B系(共有)インジケータ更新
            setComAlarmB(rkBilInfo.getBcCnt(),
                    getSelfBcCnt(),
                    rkBilInfo.getBcComCnt(),
                    getSelfBcComCnt());
            // ENG(共有)インジケータ更新
            setComAlarmENG(rkBilInfo,
                    getSelfEngOpeCnt(), getSelfEngTrblCnt(),
                    getSelfEngOpeComCnt(), getSelfEngTrblComCnt());

        } else if (MHH.isDebug()) {
            MHH.debug("共有警報受信イベント：該当のビルはありません。");
        }
    }

    /**
     * <p>[概 要] メニューインジケータ更新する。</p>
     * <p>[詳 細] ビル状況詳細画面で使用するビル情報でメニューインジケータを更新します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bilMenuIndicator ビル状況詳細画面で使用するビル情報
     */
    private void updateMenuIndicator(BilSttnDetailBillInfo bilMenuIndicator) {
        // 通信異常のインジケータ更新
        setComAlarmCommTrbl(bilMenuIndicator.getCommTrblCnt(),
                getSelfCommTrblCnt(),
                bilMenuIndicator.getCommTrblComCnt(),
                getSelfCommTrblComCnt());
        // 停電のインジケータ更新
        setPowerFail(bilMenuIndicator.getPowerFailCnt(),
                getSelfPowerFailCnt(),
                bilMenuIndicator.getPowerFailComCnt(),
                getSelfPowerFailComCnt());
        // ＥＮＧインジケータ更新
        setComAlarmENG(bilMenuIndicator,
                getSelfEngOpeCnt(), getSelfEngTrblCnt(),
                getSelfEngOpeComCnt(), getSelfEngTrblComCnt());
        // B系インジケータ更新
        setComAlarmB(bilMenuIndicator.getBcCnt(),
                getSelfBcCnt(),
                bilMenuIndicator.getBcComCnt(),
                getSelfBcComCnt());
    }

    /**
     * <p>[概 要] 警報ＩＤ重複チェックを行うためのHashSetを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param aBillInfoList ビル情報リスト
     * @return 警報ＩＤ重複チェック用HashSet
     */
    private HashSet getGenIdCheckSet(List aBillInfoList) {

        // 警報ＩＤ重複チェックを行うための変数
        HashSet genIdCheckSet = new HashSet();

        // ビル情報リスト件数分処理繰返し
        int billInfoListCount = aBillInfoList.size();
        for (int i = 0; i < billInfoListCount; i++) {

            // ビル情報取得
            BilSttnDetailBillInfo billInfo = (BilSttnDetailBillInfo) aBillInfoList.get(i);
            // 警報情報リスト取得
            List alarmInfoList = billInfo.getAlarmInfoList();
            // 警報情報リスト件数分処理繰返し
            int alarmInfoListCount = alarmInfoList.size();
            for (int j = 0; j < alarmInfoListCount; j++) {

                // 警報情報取得
                BilSttnDetailAlarmInfo alarmInfo = (BilSttnDetailAlarmInfo) alarmInfoList.get(j);
                // 警報ＩＤ重複チェック用の変数に設定
                genIdCheckSet.add(new Long(alarmInfo.getGenId()));
            }
        }
        return genIdCheckSet;
    }

    /**
     * <p>[概 要] 行グループを削除するかどうかの判定フラグを取得します。</p>
     * <p>[詳 細] 警報確認無しのステータスで電文受信した場合、警報キャッシュ側の情報は削除されます。
     *            画面に不要な警報表示が残らないために、削除対象判定用に使用します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param aGenIdCheckSet 警報ＩＤ重複チェック用HashSet
     * @param aRowGroup 行グループ
     * @param aReadHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @return 行グループ削除フラグ
     */
    private boolean judgeDeleteRowGroup(HashSet aGenIdCheckSet
                                        , BilSttnDetailRowGroup aRowGroup
                                        , Object aReadHelper) {

        // 監視業務で使用するイベントのパラメータ情報を取得
        IMonitoringEventParameters eventParameters = (IMonitoringEventParameters) aReadHelper;
        // 非同期警報受信通知イベントのパラメータ情報が存在する場合
        if (eventParameters != null) {

            // イベントパラメータのビルＩＤが行グループのビルＩＤと等しい
            // かつ、行グループに紐付く発生警報ＩＤが警報キャッシュに存在しない場合
            if (eventParameters.getBillId() != null
                    && eventParameters.getBillId().equals(this.getBillId())
                    && !aGenIdCheckSet.contains(new Long(aRowGroup.getAlarmInfo().getGenId()))) {

                // 対象の行グループ削除
                return true;
            }
        }
        // 条件に一致しない場合、削除処理を行わない
        return false;
    }

    /**
     * <p>[概 要] 画面のビル情報のビル情報・ビル状態・発生中警報情報を更新します。</p>
     * <p>[詳 細] 画面が保持しているビル情報、ビル状態（入局状態・特定作業中フラグ・エンジン有無）
     *            共有警報インジケータを更新します。</p>
     * <p>[備 考] 更新時に使用します。</p>
     * <p>[履 歴] v2_2-04 変更</p>
     * @param billInfo ビル情報
     */
    private void updateBilInfo(BilSttnDetailBillInfo billInfo) {

        // CWK2-0270 PT2 追加開始
        // ■ビルID
        this.bilInfo.setBillId(billInfo.getBillId());
        // ■ブロック支店CD
        this.bilInfo.setSitenCd(billInfo.getSitenCd());
        // ■ブロック支店名称
        this.bilInfo.setSitenNm(billInfo.getSitenNm());
        this.textFieldArea.setText(this.bilInfo.getTextBoxSitenNm());
        // ■県域支店CD
        this.bilInfo.setEigyoCd(billInfo.getEigyoCd());
        // ■県域支店名称
        this.bilInfo.setEigyoNm(billInfo.getEigyoNm());
        this.textFieldPrefecture.setText(this.bilInfo.getTextBoxEigyoNm());
        // ■サービスセンタCD
        this.bilInfo.setScCd(billInfo.getScCd());
        // ■サービスセンタ名称
        this.bilInfo.setScNm(billInfo.getScNm());
        this.textFieldServiceCenter.setText(this.bilInfo.getTextBoxScNm());
        // ■ビルランクCD
        this.bilInfo.setBlrankCd(billInfo.getBlrankCd());
        // ■ビルランク記号
        this.bilInfo.setBillRkMark(billInfo.getBillRkMark());
        // ■ビル名称
        this.bilInfo.setBillNm(billInfo.getBillNm());
        //v2_2-04 変更開始
        //this.textFieldBil.setText(this.bilInfo.getTextBoxBillNm());
        this.setBilCmbBx(billInfo);
        //v2_2-04 変更終了
        // ■ビル読み仮名
        this.bilInfo.setBillKnm(billInfo.getBillKnm());
        this.textFieldBilKana.setText(this.bilInfo.getTextBoxBillKnm());
        // ■資産管理会社CD
        this.bilInfo.setKSisnkaiCd(billInfo.getKSisnkaiCd());
        // ■資産管理会社名称
        this.bilInfo.setKSisnkaiNm(billInfo.getKSisnkaiNm());
        this.textFieldAsstManageCmpy.setText(this.bilInfo.getTextBoxKSisnkaiNm());
        // CWK2-0270 PT2 追加終了

        // ■入局状態
        bilInfo.setEnterStat(billInfo.getEnterStat());
        setBilStatEnter(billInfo.getEnterStat());
        // ■特定作業中フラグ
        bilInfo.setTokuteiOnFlg(billInfo.getTokuteiOnFlg());
        setBilStatSpecifyWork(billInfo.getTokuteiOnFlg());
        // ■エンジン有無
        bilInfo.setEngFlag(billInfo.getEngFlag());
        setEngEstabl(billInfo.getEngEstabl());

        // ■通信異常（共有）
        // 通信異常(共有)件数
        bilInfo.setCommTrblComCnt(billInfo.getCommTrblComCnt());
        // 通信異常件数
        bilInfo.setCommTrblCnt(billInfo.getCommTrblCnt());
        // 警報インジケータの更新
        setComAlarmCommTrbl(billInfo.getCommTrblCnt(),
                getSelfCommTrblCnt(),
                billInfo.getCommTrblComCnt(),
                getSelfCommTrblComCnt());

        // ■停電（共有）
        // 停電(共有)件数
        bilInfo.setPowerFailComCnt(billInfo.getPowerFailComCnt());
        // 停電件数
        bilInfo.setPowerFailCnt(billInfo.getPowerFailCnt());
        // 警報インジケータの更新
        setPowerFail(billInfo.getPowerFailCnt(),
                getSelfPowerFailCnt(),
                billInfo.getPowerFailComCnt(),
                getSelfPowerFailComCnt());

        // ■B系(共有)
        // B系(共有)件数
        bilInfo.setBcComCnt(billInfo.getBcComCnt());
        // B系件数
        bilInfo.setBcCnt(billInfo.getBcCnt());
        // 警報インジケータの更新
        setComAlarmB(billInfo.getBcCnt(),
                getSelfBcCnt(),
                billInfo.getBcComCnt(),
                getSelfBcComCnt());

        // ■ENG(運転)
        // ENG(運転)(共有)件数
        bilInfo.setEngOpeComCnt(billInfo.getEngOpeComCnt());
        // ENG(故障)(共有)件数
        bilInfo.setEngTrblComCnt(billInfo.getEngTrblComCnt());
        // ENG(運転)件数
        bilInfo.setEngOpeCnt(billInfo.getEngOpeCnt());
        // ENG(故障)件数
        bilInfo.setEngTrblCnt(billInfo.getEngTrblCnt());
        // 警報インジケータの更新
        setComAlarmENG(billInfo,
                getSelfEngOpeCnt(), getSelfEngTrblCnt(),
                getSelfEngOpeComCnt(), getSelfEngTrblComCnt());
    }

    /**
     * <p>[概 要] ビル状況詳細テーブルを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRowGroupList ビル状況詳細機能で使用する行グループリスト
     * @param newPriorityCode     優先されるキーのコード
     * @param newPriorityOrder    優先されるキーの昇順・降順条件
     */
    void updBilSttnDetailTable(List newRowGroupList,
                                        String[] newPriorityCode,
                                        boolean[] newPriorityOrder) {

        this.priorityCode = newPriorityCode;
        priorityOrder = newPriorityOrder;
        updBilSttnDetailTable(newRowGroupList);
    }

    ///**
    // * <p>[概 要] イベントが通知されたときに最新のビル情報をすべての行に更新します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <P>[履 歴] CWK2-0236 PT2 バグ修正により削除
    // * @param aRowGroupList 行グループリスト
    // */
    //private void setTableBillInfo(List aRowGroupList) {
    //
    //    // フロアＣＤ、設備に対する最新の警報を保持する Mapを取得する
    //    Map[] mapObj = getNewestInfoMap(aRowGroupList);
    //
    //    // CWK2-0218PT 削除開始
    //    /// フロアＣＤに対する最新の警報を保持する Map
    //    //Map newestReMap = mapObj[0];
    //    // CWK2-0218PT 削除終了
    //
    //    // 設備に対する最新の警報を保持する Map
    //    Map newestSetsubiMap = mapObj[1];
    //
    //    // CWK2-0218PT 削除開始
    //    //BilSttnDetailAlarmInfo newestReAlmInfo;
    //    // CWK2-0218PT 削除終了
    //
    //   BilSttnDetailAlarmInfo newestSetsubiAlmInfo;
    //
    //    // ビル状況詳細機能で使用する警報情報
    //    BilSttnDetailAlarmInfo alarmInfo;
    //    // ビル状況詳細機能で使用する行グループ
    //    BilSttnDetailRowGroup rowGroup;
    //
    //    // CWK2-0218PT 削除開始
    //    //// 2行目
    //    //SecondTableRow secondRow;
    //    // CWK2-0218PT 削除終了
    //
    //    // 4行目
    //    FourthTableRow fourthRow;
    //
    //    // テーブルの行グループのサイズ
    //    int rowGroupListCount = aRowGroupList.size();
    //    for (int i = 0; i < rowGroupListCount; i++) {
    //        // 行グループリストより行グループを取得
    //        rowGroup = (BilSttnDetailRowGroup) aRowGroupList.get(i);
    //        // この行グループに紐付く警報情報を取得
    //        alarmInfo = rowGroup.getAlarmInfo();
    //
    //      // CWK2-0218PT 削除開始
    //      //// フロアＣＤに対する最新の警報情報
    //      //newestReAlmInfo = (BilSttnDetailAlarmInfo) newestReMap.get(new Integer(alarmInfo.getFloorCd()));
    //      // CWK2-0218PT 削除終了
    //
    //      // 監視装置ＩＤに対する最新の警報情報
    //      newestSetsubiAlmInfo = (BilSttnDetailAlarmInfo) newestSetsubiMap.get(alarmInfo.getSotiId());
    //
    //      // CWK2-0218PT 削除開始
    //      //// 警報情報に警報情報更新
    //      //if (newestReAlmInfo != null) {
    //      //    // 最新RE試験中フラグ
    //      //    alarmInfo.setNewestResikenFlg(newestReAlmInfo.getNewestResikenFlg());
    //      //    // 最新M系異常中フラグ
    //      //    alarmInfo.setNewestMTroublecFlg(newestReAlmInfo.getNewestMTroublecFlg());
    //      //
    //      //
    //      //    // セル状態の更新
    //      //    if (rowGroup.getCellBillFlag()) {
    //      //        // ***2行目更新***
    //      //        secondRow = (SecondTableRow) rowGroup.getTableRow(BilSttnDetailRowGroup.SECOND_TABLE_ROW);
    //      //        // RE試験中フラグ、M系異常設定
    //      //        secondRow.setReState(alarmInfo.getTableNewestResikenFlg()
    //      //                + alarmInfo.getTableNewestMTroublecFlg());
    //      //    }
    //      //}
    //      // CWK2-0218PT 削除終了
    //
    //      if (newestSetsubiAlmInfo != null) {
    //          // 最新装置試験中フラグ
    //          alarmInfo.setNewestSikenFlg(newestSetsubiAlmInfo.getNewestSikenFlg());
    //          // 最新新設中試験モードフラグ
    //          alarmInfo.setNewestSinsetuFlg(newestSetsubiAlmInfo.getNewestSinsetuFlg());
    //
    //
    //          // セル状態の更新
    //          if (rowGroup.getCellEquipFlag()) {
    //              // ***4行目更新***
    //              fourthRow = (FourthTableRow) rowGroup.getTableRow(BilSttnDetailRowGroup.FORTH_TABLE_ROW);
    //              // 設備状態設定
    //              fourthRow.setEquipState(alarmInfo.getTableNewestSikenFlg()
    //                                    + alarmInfo.getTableNewestSinsetuFlg());
    //          }
    //      }
    //  }
    //}

    /**
     * <p>[概 要] ボタンを活性化または非活性化にします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    void doEnabledButton() {

        // 表示されているテーブルを取得
        BaseTable visibleTable = getVisibleTable();

        // 表示されているテーブルに該当データがない場合
        if (0 < visibleTable.getSnapShotGroupRowList().size()) {

            // 並べ替えボタンを活性化
            buttonSort.setEnabled(true);
            // 印刷ボタンを活性化
            buttonPrint.setEnabled(true);
            // ファイル出力ボタンを活性化
            buttonOutPut.setEnabled(true);
        } else {

            // 並べ替えボタンを非活性化
            buttonSort.setEnabled(false);
            // 印刷ボタンを非活性化
            buttonPrint.setEnabled(false);
            // ファイル出力ボタンを非活性化
            buttonOutPut.setEnabled(false);
        }
    }

    /**
     * <p>[概 要] エラーダイアログを表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージ ID
     */
    private void showErrorDialog(String messageId) {

        // エラーダイアログを表示
        dialog = MonitoringDialog.createDialog(this,
                                               FUNCTION_NAME,
                                               null,
                                               DialogConstants.BUTTON_KIND_OK,
                                               DialogConstants.MESSAGE_KIND_ERROR,
                                               messageId);

        // エラーダイアログを表示
        dialog.showDialog();
    }

    /**
     * <p>[概 要] システム異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージ ID
     * @param exception 例外
     */
    private void writeFatalErroLog(String messageId, Exception exception) {

        // システム異常ログを出力
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
        logHelper.setMessageId(messageId);
        logHelper.setException(exception);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 画面遷移パラメータであるビルIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルID
     */
    String getBillId() {
        return this.builId;
    }

    /**
     * <p>[概 要] 画面遷移パラメータである東西ＯＰＣ識別ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西ＯＰＣ識別ＣＤ
     */
    int getEandwOpcDistingCd() {
        return this.eandwOpcDistingCd;
    }

    /**
     * <p>[概 要] ビル情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル情報
     */
    BilSttnDetailBillInfo getBilSttnDetailBillInfo() {
        return this.bilInfo;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報のB系(共有)件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自ビルで発生したB系(共有)件数
     */
    int getSelfBcComCnt() {
        return this.selfBcComCnt;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報のB系(共有)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBcComCnt 自ビルで発生したB系(共有)件数
     */
    private void setSelfBcComCnt(int newBcComCnt) {
        this.selfBcComCnt = newBcComCnt;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報のB系(共有)件数を加算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param addCount 加算する件数
     */
    private void incSelfBcComCnt(int addCount) {
        this.selfBcComCnt += addCount;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報の通信異常(共有)件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自ビルで発生した通信異常(共有)件数
     */
    int getSelfCommTrblComCnt() {
        return this.selfCommTrblComCnt;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報の通信異常(共有)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCommTrblComCnt 自ビルで発生した通信異常(共有)件数
     */
    private void setSelfCommTrblComCnt(int newCommTrblComCnt) {
        this.selfCommTrblComCnt = newCommTrblComCnt;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報の通信異常(共有)件数を加算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param addCount 加算する件数
     */
    private void incSelfCommTrblComCnt(int addCount) {
        this.selfCommTrblComCnt += addCount;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報のENG(運転)(共有)件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自ビルで発生したENG(運転)(共有)件数
     */
    int getSelfEngOpeComCnt() {
        return this.selfEngOpeComCnt;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報のENG(運転)(共有)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEngOpeComCnt 自ビルで発生したENG(運転)(共有)件数
     */
    private void setSelfEngOpeComCnt(int newEngOpeComCnt) {
        this.selfEngOpeComCnt = newEngOpeComCnt;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報のENG(運転)(共有)件数を加算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param addCount 加算する件数
     */
    private void incSelfEngOpeComCnt(int addCount) {
        this.selfEngOpeComCnt += addCount;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報のENG(故障)(共有)件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自ビルで発生したENG(故障)(共有)件数
     */
    int getSelfEngTrblComCnt() {
        return this.selfEngTrblComCnt;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報のENG(故障)(共有)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEngTrblComCnt 自ビルで発生したENG(故障)(共有)件数
     */
    private void setSelfEngTrblComCnt(int newEngTrblComCnt) {
        this.selfEngTrblComCnt = newEngTrblComCnt;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報のENG(故障)(共有)件数を加算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param addCount 加算する件数
     */
    private void incSelfEngTrblComCnt(int addCount) {
        this.selfEngTrblComCnt += addCount;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報の停電(共有)件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自ビルで発生した停電(共有)件数
     */
    int getSelfPowerFailComCnt() {
        return this.selfPowerFailComCnt;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報の停電(共有)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param powerFailComCnt 自ビルで発生した停電(共有)件数
     */
    private void setSelfPowerFailComCnt(int powerFailComCnt) {
        this.selfPowerFailComCnt = powerFailComCnt;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報の停電(共有)件数を加算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param addCount 加算する件数
     **/
    private void incSelfPowerFailComCnt(int addCount) {
        this.selfPowerFailComCnt += addCount;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報のB系件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自ビルで発生したB系件数
     */
    int getSelfBcCnt() {
        return this.selfBcCnt;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報のB系件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBcCnt 自ビルで発生したB系件数
     */
    private void setSelfBcCnt(int newBcCnt) {
        this.selfBcCnt = newBcCnt;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報のB系件数を加算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param addCount 加算する件数
     */
    private void incSelfBcCnt(int addCount) {
        this.selfBcCnt += addCount;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報の通信異常件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自ビルで発生した通信異常件数
     */
    int getSelfCommTrblCnt() {
        return this.selfCommTrblCnt;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報の通信異常件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCommTrblCnt 自ビルで発生した通信異常件数
     */
    private void setSelfCommTrblCnt(int newCommTrblCnt) {
        this.selfCommTrblCnt = newCommTrblCnt;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報の通信異常件数を加算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param addCount 加算する件数
     */
    private void incSelfCommTrblCnt(int addCount) {
        this.selfCommTrblCnt += addCount;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報のENG(運転)件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自ビルで発生したENG(運転)件数
     */
    int getSelfEngOpeCnt() {
        return this.selfEngOpeCnt;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報のENG(運転)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEngOpeCnt 自ビルで発生したENG(運転)件数
     */
    private void setSelfEngOpeCnt(int newEngOpeCnt) {
        this.selfEngOpeCnt = newEngOpeCnt;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報のENG(運転)件数を加算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param addCount 加算する件数
     */
    private void incSelfEngOpeCnt(int addCount) {
        this.selfEngOpeCnt += addCount;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報のENG(故障)件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自ビルで発生したENG(故障)件数
     */
    int getSelfEngTrblCnt() {
        return this.selfEngTrblCnt;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報のENG(故障)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEngTrblCnt 自ビルで発生したENG(故障)件数
     */
    private void setSelfEngTrblCnt(int newEngTrblCnt) {
        this.selfEngTrblCnt = newEngTrblCnt;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報のENG(故障)件数を加算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param addCount 加算する件数
     */
    private void incSelfEngTrblCnt(int addCount) {
        this.selfEngTrblCnt += addCount;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報の停電件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自ビルで発生した停電件数
     */
    int getSelfPowerFailCnt() {
        return this.selfPowerFailCnt;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報の停電件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param powerFailCnt 自ビルで発生した停電件数
     */
    private void setSelfPowerFailCnt(int powerFailCnt) {
        this.selfPowerFailCnt = powerFailCnt;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報の停電件数を加算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param addCount 加算する件数
     **/
    private void incSelfPowerFailCnt(int addCount) {
        this.selfPowerFailCnt += addCount;
    }
}

/*
 * $Log: BilSttnDetailCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
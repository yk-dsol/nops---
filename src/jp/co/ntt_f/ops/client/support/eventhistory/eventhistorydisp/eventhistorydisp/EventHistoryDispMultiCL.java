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
// CWK2-0040SI4 修正開始
//import java.util.Arrays;
//import java.util.Comparator;
// CWK2-0040SI4 修正終了
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.StringTokenizer;
import javax.swing.BorderFactory;
//IV-V1-2-1 追加開始
import javax.swing.JScrollPane;
import javax.swing.JViewport;
import javax.swing.ListSelectionModel;
import javax.swing.SwingUtilities;
import javax.swing.border.BevelBorder;
import javax.swing.border.LineBorder;
//IV-V1-2-1 追加終了

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
// CWK2-0074SP 追加開始
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
// CWK2-0074SP 追加終了
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
// CWK2-0143FC 追加行
import jp.co.ntt_f.ops.client.base.gui.IParentFrameIconifiedControl;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
// CWK2-0248SI4 追加行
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
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableDataView;
//IV-V1-2-1 削除終了
//IV-V1-2-1 削除開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRowGroup;
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRow;
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroup;
//IV-V1-2-1 削除終了
//IV-V1-2-1 追加開始
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableCellRange;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableDataModel;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.MyBevelBorder;
//IV-V1-2-1 追加終了
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
//IV-V1-2-1 追加開始
import jp.co.ntt_f.ops.client.base.util.GraphicsUtil;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
//IV-V1-2-1 追加終了
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
// CWK2-0051PT2 追加開始
import jp.co.ntt_f.ops.client.common.transitioncontrol.AlreadyCreatedException;
import jp.co.ntt_f.ops.client.common.transitioncontrol.FrameFactory;
import jp.co.ntt_f.ops.client.common.transitioncontrol.TransitionException;
// CWK2-0051PT2 追加終了
import jp.co.ntt_f.ops.client.support.base.AbstractSupportFrame;
import jp.co.ntt_f.ops.client.support.common.ICsMessageExchange;
import jp.co.ntt_f.ops.client.support.common.IMsgDialogCallBack;
import jp.co.ntt_f.ops.client.support.common.IParameterReceiver;
import jp.co.ntt_f.ops.client.support.common.SComEventThread;
import jp.co.ntt_f.ops.client.support.common.StringSplitter;
// IV-V1-2-1 削除開始
//import jp.co.ntt_f.ops.client.support.contact.contactlist.contactlist.ContactListCL;
//import jp.co.ntt_f.ops.client.support.contact.contactlist.contactlist.ContactListCP;
// IV-V1-2-1 削除終了
import jp.co.ntt_f.ops.client.support.eventhistory.common.EventHistoryComProcess;
import jp.co.ntt_f.ops.client.support.eventhistory.common.EventHistoryDispFormat;
import jp.co.ntt_f.ops.client.support.eventhistory.common.SupportHistoryAddEdit;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch.EventHistoryFileOutput;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchCL;
import jp.co.ntt_f.ops.client.support.support.supportbasic.relatedfile.RelatedFileCL;
import jp.co.ntt_f.ops.client.support.support.supportbasic.relatedfile.RelatedFileCP;
import jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfo.SupportInfoCL;
import jp.co.ntt_f.ops.common.constants.AutoKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
// CWK2-0040SI4 修正行
//import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.JohoKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.JyotaiKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoDtSbtFlgConstants;
// CWK2-0250PT2 追加開始
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
// CWK2-0250PT2 追加終了
import jp.co.ntt_f.ops.common.constants.MbFlgConstants;
// CWK2-0051PT2 削除行
//import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
// CWK2-0030MA 削除行
//import jp.co.ntt_f.ops.common.constants.RenrakuKekaConstants;
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorydisp.eventhistorydisp.HistoryInfoExistChkBO;
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorydisp.eventhistorydisp.SupportInfoEntryChgBO;
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorysrch.eventhistorysrch.EventAlarmConfirmInfoGetBO;
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchDataBO;
import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
//IV-V1-2-1 削除開始
//import com.klg.jclass.table.JCCellBorder;
//import com.klg.jclass.table.JCCellRange;
// CWK2-0025FC 追加開始
//import com.klg.jclass.table.JCSelectAdapter;
//import com.klg.jclass.table.JCSelectEvent;
// CWK2-0025FC 追加終了
//import com.klg.jclass.table.JCTableEnum;
//IV-V1-2-1 削除終了

/**
 * <p>[概 要] イベント履歴情報表示画面（複合）です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
 * <p>[履 歴] 2006/02/08 CWK2-0052PT、CWK2-0574SI2 対応。
 *            2006/03/27 CWK2-0071SI4 対応。
 *            2006/04/05 CWK2-0066SI4 対応。
 *            2006/04/17 CWK2-0074SP  対応。
 *            2006/04/17 CWK2-0111SI4 対応。
 *            2006/04/20 CWK2-0025FC  対応。
 *            2006/04/20 CWK2-0026FC  対応。
 *            2006/04/20 CWK2-0039SI4 対応。
 *            2006/05/01 CWK2-0083FC、CWK2-0141FC 対応。
 *            2006/05/10 CWK2-0040SI4 対応。
 *            2006/06/05 CWK2-0082PT2 対応。
 *            2006/06/06 CWK2-0248SI4 対応。
 *            2006/06/06 CWK2-0143FC  対応。
 *            2006/07/04 CWK2-0051PT2 対応。
 *            2006/07/05 CWK2-0250PT2 対応。
 *            2006/07/27 CWK2-0024MA、CWK2-0025MA 対応。
 *            2006/08/01 CWK2-0066MA  対応。
 *            2006/08/01 CWK2-0030MA  対応。
 *            2007/03/23 CW22-0229SI  対応。
 *            2026/03/16 IV-V1-2-1 対応。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田尻 秀信 初版
 * @author 2006/02/08 千葉 哲也 CWK2-0052PT、CWK2-0574SI2 バグ修正
 * @author 2006/03/27 千葉 哲也 CWK2-0071SI4 バグ修正
 * @author 2006/04/05 千葉 哲也 CWK2-0066SI4 バグ修正
 * @author 2006/04/17 山口 優   CWK2-0074SP  対応
 * @author 2006/04/17 山口 優   CWK2-0111SI4 対応
 * @author 2006/04/20 山口 優   CWK2-0025FC  対応
 * @author 2006/04/20 山口 優   CWK2-0026FC  対応
 * @author 2006/04/20 山口 優   CWK2-0039SI4 対応
 * @author 2006/05/01 山口 優   CWK2-0083FC  対応
 * @author 2006/05/01 山口 優   CWK2-0141FC  対応
 * @author 2006/04/10 千葉 哲也 CWK2-0040SI4 診断情報のイベント内容部分修正
 * @author 2006/06/03 森 照寿   CWK2-0040SI4 バグ修正
 * @author 2006/06/05 山口 優   CWK2-0082PT2 警報確認取得項目変更
 * @author 2006/06/06 相原 淳二 CWK2-0248SI4 対応
 * @author 2006/06/06 相原 淳二 CWK2-0143FC  対応
 * @author 2006/07/04 西村 正英 CWK2-0051PT2 対応
 * @author 2006/07/05 山口 優   CWK2-0250PT2 警報画面表示日時対応
 * @author 2006/07/27 山口 優   CWK2-0024MA  ＭＡＣＳ遠隔制御温度値表示編集
 * @author 2006/07/27 山口 優   CWK2-0025MA  連絡・情報配信表示情報修正
 * @author 2006/08/01 山口 優   CWK2-0066MA  連絡・情報配信表示情報修正
 * @author 2006/08/01 山口 優   CWK2-0030MA  アラーム通知検索対応
 * @author 2007/03/23 松島 寿   CW22-0229SI  対応
 * @author 2026/03/16 竹村 昇丸 IV-V1-2-1 変更
 */
public class EventHistoryDispMultiCL extends AbstractSupportFrame
// CWK2-0143 FC 追加開始
//        implements IParameterReceiver, ICsMessageExchange, IMsgDialogCallBack  {
        implements IParameterReceiver, ICsMessageExchange, IMsgDialogCallBack, IParentFrameIconifiedControl {
// CWK2-0143 FC 追加終了
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EventHistoryDispMultiCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 機能IDにイベント履歴情報表示画面の画面IDを設定します。
     */
    private static final String FUNCTION_ID = "H010200";

    /**
     * 機能名にEventHistoryDispMultiCLの画面名を設定します。
     */
    private static final String FUNCTION_NAME = "イベント履歴情報表示画面（複合）";

    /**
     * 機能名にEventHistoryDispMultiCLの画面名を設定します。
     */
    private static final String TITLE = "イベント履歴情報表示";

    /**z
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(EventHistoryDispMultiCL.class);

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
     * 対応発行/対応履歴追加ボタンです。
     */
    private BaseButton supportButton = null;

    /**
     * ファイル出力ボタンです。
     */
    private BaseButton outputButton = null;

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

    // CWK2-0074SP 追加開始
    /**
     * 選択数上限値エラーのメッセージＩＤです。
     */
    private static final String SELECT_UPPER_LIMIT_ERROR = "CH00010";
    // CWK2-0074SP 追加終了

    // CWK2-0039SI4 追加開始
    /**
     * 東西OPC識別CD不正エラーのメッセージＩＤです。
     */
    private static final String OPC_SBT_CD_ERROR = "CH00011";
    // CWK2-0039SI4 追加終了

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
        //{"", "区分", "エリア" + ClientUtil.LINE_SEPARATOR + "県域" + ClientUtil.LINE_SEPARATOR + "サービスセンタ"
        //    , "ビル" + ClientUtil.LINE_SEPARATOR + "資産管理会社" + ClientUtil.LINE_SEPARATOR + "フロア"
        //    , "", "警報種別", "詳細情報", "", "", ""
        //    , "会社" + ClientUtil.LINE_SEPARATOR + "部署" + ClientUtil.LINE_SEPARATOR + "担当者"},
        {"", "", "エリア", "ビル", "", "警報種別", "", "", "", "", "会社"},
        //{"イベント", "", "", "", "設備・号器", "警報内容", "", "", "関連", "端末種別", ""},
        {"イベント", "区分", "県域", "資産管理会社", "設備・号器", "警報内容", "詳細情報", "", "関連", "端末種別", "部署"},
        //{"日時", "", "", "", "資産管理会社", "対応分類", "", "", "ファイル", "ＩＰアドレス", ""},
        {"日時", "", "サービスセンタ", "フロア", "資産管理会社", "対応分類", "", "", "ファイル", "ＩＰアドレス", "担当者"},
        //IV-V1-2-1 修正終了
        {"", "", "", "", "", "発生／復旧", "", "", "", "", ""}
    };

    // CWK2-0026FC 修正開始
//    /**
//     * テーブルカラムの幅です。
//     */
//    private static final int[] COLUMN_WIDTH = {85, 165, 126, 370, 310, 190, 790, 26, 70, 250, 370};
    /**
     * テーブルカラムの幅です。
     */
    private static final int[] COLUMN_WIDTH = {85, 165, 126, 280, 310, 190, 790, 26, 70, 250, 370};
    // CWK2-0026FC 修正終了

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
     * 1行の最大文字数です。
     */
    private static final int MAX_ROW_STR_LEN = 130;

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

    // 列の定数です。
    /**
     * イベント日時の列インデックスです。
     */
    private static final int COL_EVENT_DT = 0;

    /**
     * 区分の列インデックスです。
     */
    private static final int COL_EVENT_KBN = 1;

    /**
     * エリアの列インデックスです。
     */
    private static final int COL_EREA = 2;

    /**
     * ビルの列インデックスです。
     */
    private static final int COL_BILL = 3;

    /**
     * 設備の列インデックスです。
     */
    private static final int COL_SETSUBI = 4;

    /**
     * 警報種別の列インデックスです。
     */
    private static final int COL_ALARM = 5;

    /**
     * イベント種別の列インデックスです。
     */
    private static final int COL_EVENT_NAIYO = 6;

    /**
     * セルボタンの列インデックスです。
     */
    private static final int COL_CELL_BUTTON = 7;

    /**
     * 関連ファイルの列インデックスです。
     */
    private static final int COL_RELATED_FILE = 8;

    /**
     * 端末種別の列インデックスです。
     */
    private static final int COL_TERM_SBT = 9;

    /**
     * 会社の列インデックスです。
     */
    private static final int COL_KAISYA = 10;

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
     * ４行目のインデックスです。
     */
    private static final int ROW_3 = 3;

    /**
     * デフォルトの行数です。
     */
    private static final int DEF_MIN_ROW = 3;

    /**
     * デフォルトの行数です。
     */
    private static final int DEF_MAX_ROW = 4;

    // イベント種別表示用変数です。
    /**
     * イベント種別の区切り文字です。
     */
    private static final String SEPARATOR_CONENT = ", ";

    /**
     * ヘッダーの区切り文字です。
     */
    private static final String SEPARATOR_HEADER = ":";

    /**
     * 定数「-（半角）」です。
     */
    private static final String STR_NULL_HALF = "-";

    /**
     * 定数「－」です。
     */
    private static final String STR_NULL = "－";

    /**
     * 関連ファイルありの文字です。
     */
    private static final String RELATED_FILE_STR = "●";

    /**
     * 発生中の表示項目です。
     */
    private static final String[] HASSEI_FLG_STR = {STR_NULL, "発生中"};

    /**
     * ＳＣ引継フラグの表示項目です。
     */
    // CW22-0229SI 修正行
    //private static final String[] SC_HIKITUGI_FLG_STR = {"未", "済"};
    private static final String[] SC_HIKITUGI_FLG_STR = {"未", "済", "再"};

    /**
     * 発生・復旧フラグの表示項目です。
     */
    private static final String[] HE_HU_FLG_STR = {"復旧", "発生"};

    /**
     * 制御区分の表示項目です。
     */
    private static final String[] CONTL_KBN_STR = {"初期値", "リレー一般", "シリアル一般", "シリアルＭＡＣＳ"
            , "温度取得", "温度変更"};

    /**
     * 運転モードＣＤの表示項目です。
     */
    private static final String[] UNTN_CD_STR = {"吸込み温度優先モード", "吹出し温度設定モード"};

    /**
     * 測定情報、診断情報の表示項目です。
     */
    private static final String[] SONZAI_STR = {STR_NULL, "有り"};

    // CWK2-0141FC 修正開始
//    /**
//     * 試験中フラグの表示項目です。
//     */
//    private static final String[] SIKEN_FLG_STR = {"未試験", "試験中"};
//
//    /**
//     * 遠隔試験中フラグの表示項目です。
//     */
//    private static final String[] ENK_SIKEN_FLG_STR = {"試験未実施", "試験実施中"};
//
//    /**
//     * マスク中フラグの表示項目です。
//     */
//    private static final String[] MASK_FLG_STR = {"通常", "マスク中"};
//
//    /**
//     * 停電マスク中フラグの表示項目です。
//     */
//    private static final String[] TIDEN_MASK_FLG_STR = {"通常", "マスク中"};
//
//    /**
//     * 放電マスク中フラグの表示項目です。
//     */
//    private static final String[] HOUDEN_MASK_FLG_STR = {"通常", "マスク中"};
    /**
     * 試験中フラグの表示項目です。
     */
    private static final String[] SIKEN_FLG_STR = {STR_NULL, "試験中"};

    /**
     * 遠隔試験中フラグの表示項目です。
     */
    private static final String[] ENK_SIKEN_FLG_STR = {STR_NULL, "試験中"};

    /**
     * マスク中フラグの表示項目です。
     */
    private static final String[] MASK_FLG_STR = {STR_NULL, "マスク中"};

    /**
     * 停電マスク中フラグの表示項目です。
     */
    private static final String[] TIDEN_MASK_FLG_STR = {STR_NULL, "マスク中", "判断前"};

    /**
     * 放電マスク中フラグの表示項目です。
     */
    private static final String[] HOUDEN_MASK_FLG_STR = {STR_NULL, "マスク中", "判断前"};

    /**
     * 設備新設の表示項目です。
     */
    private static final String[] SHINSETSU_STR = {STR_NULL, "新設中"};
    // CWK2-0141FC 修正終了

    /**
     * 警報マスク設定の表示項目です。
     */
    private static final String[] KEIHO_MASK_STR = {"対象外", "対象", "中断"};

    /**
     * 停電マスク設定の表示項目です。
     */
    private static final String[] TIDEN_MASK_STR = {"対象外", "対象", "解除"};

    /**
     * 連絡方向の表示項目です。
     */
    private static final String[] RENRAKU_DOM_STR = {STR_NULL, "←", "→"};

    /**
     * エンジンの表示項目です。
     */
    private static final String[] ENGINE_FLG_STR = {"無", "有", "有（共有）", "無（共有）"};

    /**
     * 連絡先区分の表示項目です。
     */
    private static final String[] RENRAKU_KBN_STR = {STR_NULL, "ＮＴＴ－Ｆ／ＦＥ連絡", "お客様連絡", "電力会社連絡", "その他",
                                                        "ＮＴＴ－Ｆ／ＦＥ連絡", "メーカ連絡", "調達先連絡", "ビル連絡"};

    /**
     * 情報種別(ビル)の表示項目です。
     */
    private static final String[] JOHO_SBT_BILL = {"警報(BL)", "申告(BL)", "問合せ(BL)", "作業発見(BL)"};

    /**
     * 情報種別(業拡)の表示項目です。
     */
    private static final String[] JOHO_SBT_GYOKAKU = {"警報(業拡)", "申告(業拡)", "問合せ(業拡)", "作業発見(業拡)"};

    /**
     * ０報・終報連絡必要数が０場合の表示項目です。
     */
    private static final String ZEROHOUSU_ENP = "未実施";

    /**
     * CSV処理区分の複合です。
     */
    private static final int CSV_SYORI_MULTI = 2;

    /**
     * メイン行のヘッダー行数です。
     */
    private static final int MAIN_HEADER_ROW = 4;

    /**
     * イベント種別中区分(機能起動）です。
     */
    private static final int EVENT_M_CD_KINOU = 1;

    /**
     * イベント種別中区分(データ操作）です。
     */
    private static final int EVENT_M_CD_DATA = 2;

    /**
     * イベント種別中区分(警報確認）です。
     */
    private static final int EVENT_M_CD_KEIHO = 3;

    // CWK2-0074SP 追加開始
    /**
     * 選択できる上限値(デフォルト値:500)です。
     */
    private static int selectUpperLimit = 500;
    // CWK2-0074SP 追加終了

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
    protected BaseDialog theDialog;

    /**
     * ダイアログ表示時の例外判断フラグです。
     */
    private boolean blnCritical = false;

    /**
     * 履歴登録を実行するかを表すフラグです。
     */
    private boolean entryExecFlg = false;
    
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
    
    /**
     * <p>[概 要] 致命的エラーフラグを取得する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エラー状況
     */
    public boolean isCriticalErr() {
        // 致命的なエラーかの判断
        return blnCritical;
    }

    /**
     * <p>[概 要] 致命的なエラーフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCritical 設定する致命的エラーフラグ
     */
    public void setCriticalErr(boolean newCritical) {
        // 致命的エラーフラグを設定
        blnCritical = newCritical;
    }

    /**
     * <p>[概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {
        // 致命的なエラーであるか
        if (isCriticalErr()) {
            // 画面を閉じます。
            closeActionPerformed();
        }

        // 登録情報チェック時処理続行する場合
        if (answer == DialogConstants.YES_OPTION) {
            // 登録処理の実行を許可
            entryProcess();
        }
    }

    /**
     * <p>[概 要] 画面間パラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame 親画面
     * @param newParameter 画面間パラメータ
     */
    public void receiveParameter(AbstractFrame newParentFrame,
            Object newParameter) {

        // 親画面を使用不可にします。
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
            // 親画面を消します。
            parentFrame.setVisible(false);
            parentFrame.closeActionPerformed();
        } else {
            // 検索条件設定画面のロックを解除
            parentFrame.setEnabled(true);
            parentFrame.toFront();
            this.toBack();
            // CWK2-0040SI4 修正行
            ((EventHistorySrchCL)parentFrame).releaseDispCL(EventHistorySrchDataBO.LIST_PTN_MULTI);
        }
        // フレームを破棄
        dispose();
    }

    /**
     * <p>[概 要] サーバからのレスポンスメッセージを受信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message レスポンスメッセージ
     */
    public void receiveMessage(ICsMessage message) {
        if (message instanceof HistoryInfoExistChkBO) {
            // 登録情報チェック処理の場合

            // 処理結果が正常であれば履歴登録実行フラグを更新
            entryExecFlg = message.isProcessResultNormal();

        } else if (message instanceof SupportInfoEntryChgBO) {
            // 登録処理の場合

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

            // 登録処理終了
            entryExecFlg = false;
        }
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EventHistoryDispMultiCL() {
        super(true, true, 1024 + GraphicsUtil.WINDOW_MARGIN_LEFT + GraphicsUtil.WINDOW_MARGIN_RIGHT);
        initialize();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param i 引数
     */
    public EventHistoryDispMultiCL(int i) {
        super(true, true, 1024 + GraphicsUtil.WINDOW_MARGIN_LEFT + GraphicsUtil.WINDOW_MARGIN_RIGHT);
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
        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 1024 + GraphicsUtil.WINDOW_MARGIN_LEFT
             + GraphicsUtil.WINDOW_MARGIN_RIGHT, 700 + GraphicsUtil.WINDOW_MARGIN_TOP + GraphicsUtil.WINDOW_MARGIN_BOTTOM));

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

        // CWK2-0025FC 追加開始
        // 対応発行/対応履歴追加ボタン不活性
        supportButton.setEnabled(false);
        // CWK2-0025FC 追加終了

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
            sPane = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS, JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
            sPane.setLocation(12, 97);
            sPane.setSize(992, 525);
            sPane.setViewport(new JViewport());
            sPane.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            sPane.setBorder(new LineBorder(Color.BLACK,0));
            sPane.setVisible(true);

            //ヘッダーテーブル作成
            headerTable = createHeaderTable();
            headerTable.setLocation(12, 12);
            
            //ヘッダーテーブル用のスクロールペインを生成
            JScrollPane sPaneHeader = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_NEVER, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
            sPaneHeader.setLocation(12, 12);
            sPaneHeader.setSize(975, 85);
            sPaneHeader.setViewportView(headerTable);
            sPaneHeader.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            sPaneHeader.setBorder(new LineBorder(Color.BLACK,0));
            sPaneHeader.setVisible(true);
            jContentPane.add(sPaneHeader,null);

            //テーブルを作成
            getTableEventHistoryDisp();
            getBufferTableEventHistoryDisp();
            sPane.getHorizontalScrollBar().addAdjustmentListener(e->{
              headerTable.setLocation(-e.getValue(), headerTable.getLocation().y);
          });
            jContentPane.add(sPane,null);
            //IV-V1-2-1 追加終了

            // CWK2-0248 SI4 追加開始
            // コンテントペインコンポーネントリスナーを生成
            ContentPaneComponentAdapter cpca = new ContentPaneComponentAdapter();
            // 描画する領域の高さを設定
            cpca.setViewHeight(670);
            // ヘッダ区画の高さを設定
            //IV-V1-2-1 修正行
            //cpca.setHeaderHeight(12);
            cpca.setHeaderHeight(97);
            // リサイズコンポネント区画の最低描画の高さを設定
            cpca.setMinimumResizeHeight(0);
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
            // CWK2-0248 SI4 追加終了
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
            // ボタンの文言を設定します。
            supportButton.setText("対応発行");
            // 単行選択を設定します。
            //IV-V1-2-1 修正開始
            //tableEventHistoryDisp.setSelectionPolicy(JCTableEnum.SELECT_SINGLE);
            tableEventHistoryDisp.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
            //bufferTableEventHistoryDisp.setSelectionPolicy(JCTableEnum.SELECT_SINGLE);
            bufferTableEventHistoryDisp.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
            //IV-V1-2-1 修正終了
        } else if (cp.getGamenFlg() == EventHistoryDispCP.GAMEN_FLG_HISTORY) {
            // ボタンの文言を設定します。
            supportButton.setText("対応履歴追加");
            // 複数範囲選択を設定します。
            //IV-V1-2-1 修正開始
            //tableEventHistoryDisp.setSelectionPolicy(JCTableEnum.SELECT_MULTIRANGE);
            tableEventHistoryDisp.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
            //bufferTableEventHistoryDisp.setSelectionPolicy(JCTableEnum.SELECT_MULTIRANGE);
            bufferTableEventHistoryDisp.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
            //IV-V1-2-1 修正終了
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

        // CWK2-0025FC 追加開始
        if (!supportButton.isVisible()) {
            return;
        }
        //IV-V1-2-1 削除開始
        // リスナー追加処理
        //bufferTableEventHistoryDisp.addSelectListener(new JCSelectAdapter() {
        //    public void select(JCSelectEvent e) {
        //        if (bufferTableEventHistoryDisp.isVisible()) {
        //            // 対応発行/対応履歴追加の活性制御をします。
        //            boolean supportBtnFlg = false;
        //            if (e.getAction() == JCSelectEvent.ADD || e.getAction() == JCSelectEvent.EXTEND) {
        //                supportBtnFlg = true;
        //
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
        // CWK2-0025FC 追加終了
    }

    /**
     * <p>[概 要] 引継ぎパラメータから画面表示用のリストを作成します。</p>
     * <p>[詳 細] 検索されたデータを画面表示のリストに格納します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 画面表示用オブジェクト
     */
    public ArrayList setevnetHistoryDataList() {
        // イベント履歴一時格納用リストです。
        ArrayList tmpEventList = new ArrayList();
        // 対応履歴一時格納用リストです。
        ArrayList supportHistoryList = null;
        // CWK2-0066SI4 修正開始
        // 警告（復旧）一時格納用リストです。
//        ArrayList restorationList = null;
        // 対応基本一時格納用リストです。
        ArrayList supportInfoList = null;
        // CWK2-0066SI4 修正終了

        // CWK2-0040SI4 修正開始
        // 診断情報（親監視装置）一時格納用リストです。
        ArrayList sindanTempList = null;
        // 診断情報（子監視装置）一時格納用リストです。
        ArrayList sindanKoTempList = null;
        // CWK2-0040SI4 修正終了

        // イベント履歴のBOです。
        EventHistorySrchDataBO dataBo = null;
        // 一時格納用リストです。
        ArrayList alDataBoTmp = null;

        // 操作履歴(機能起動・データ操作)のリストを画面間パラメータから取得します。
        alDataBoTmp = (ArrayList)cp.getEventHistoryGetList();
        if (alDataBoTmp != null) {
            for (int i = 0; i < alDataBoTmp.size(); i++) {
                // リクエストBOを取得します。
                dataBo = (EventHistorySrchDataBO)alDataBoTmp.get(i);
                // 操作履歴項目のイベント区分を設定します
                setEventHistoryEventKbn(dataBo);
                // CWK2-0066SI4 修正行
                // ソートキーを設定
                // CWK2-0040SI4 修正開始
//                dataBo.setSortKey(EventHistoryDispFormat.getMultSortKey(
//                        dataBo.getEventDt(), EventHistorySrchDataBO.S_KBN_BRN_SOUSA,
//                        EventHistorySrchDataBO.S_KBN_TAIOU_ID, dataBo.getEventDt()));
                dataBo.setSortKey(EventHistoryDispFormat.getMultSortKey(
                        dataBo.getEventDt(), EventHistorySrchDataBO.S_KBN_BRN_SOUSA,
                        EventHistorySrchDataBO.S_KBN_TAIOU_ID, dataBo.getEventDt(),
                        EventHistorySrchDataBO.S_KBN_SHINDAN_G, EventHistorySrchDataBO.S_KBN_SOTI_ID,
                        EventHistorySrchDataBO.S_KBN_KOSOTI_ID));
                // CWK2-0040SI4 修正終了
                // Listに格納します。
                tmpEventList.add(dataBo);
            }
        }

        // 操作履歴(警報確認)のリストを画面間パラメータから取得します。
        alDataBoTmp = (ArrayList)cp.getEventHistoryAlarmGetList();
        if (alDataBoTmp != null) {
            for (int i = 0; i < alDataBoTmp.size(); i++) {
                // リクエストBOを取得します。
                dataBo = (EventHistorySrchDataBO)alDataBoTmp.get(i);
                // 操作履歴項目のイベント区分を設定します
                setEventHistoryEventKbn(dataBo);
                // CWK2-0066SI4 修正行
                // ソートキーを設定
                // CWK2-0040SI4 修正開始
//                dataBo.setSortKey(EventHistoryDispFormat.getMultSortKey(
//                        dataBo.getEventDt(), EventHistorySrchDataBO.S_KBN_BRN_SOUSA,
//                        EventHistorySrchDataBO.S_KBN_TAIOU_ID, dataBo.getEventDt()));
                dataBo.setSortKey(EventHistoryDispFormat.getMultSortKey(
                        dataBo.getEventDt(), EventHistorySrchDataBO.S_KBN_BRN_SOUSA,
                        EventHistorySrchDataBO.S_KBN_TAIOU_ID, dataBo.getEventDt(),
                        EventHistorySrchDataBO.S_KBN_SHINDAN_G, EventHistorySrchDataBO.S_KBN_SOTI_ID,
                        EventHistorySrchDataBO.S_KBN_KOSOTI_ID));
                // CWK2-0040SI4 修正終了
                // Listに格納します。
                tmpEventList.add(dataBo);
            }
        }

        // 警報履歴のリストを画面間パラメータから取得します。
        alDataBoTmp = (ArrayList)cp.getEventAlarmHistoryGetList();
        if (alDataBoTmp != null) {
            // CWK2-0066SI4 修正行
            // 復旧警報一時格納用リストです。
//            restorationList = new ArrayList();

            for (int i = 0; i < alDataBoTmp.size(); i++) {
                // リクエストBOを取得します。
                dataBo = (EventHistorySrchDataBO)alDataBoTmp.get(i);
                // 警報履歴項目のイベント区分を設定します
                setAlarmHistoryEventKbn(dataBo);

                // CWK2-0066SI4 修正開始
//                // 発生の場合は通常のListに格納します。
//                if (dataBo.getHeHuFlg() == HeHuFlgConstants.GENERATING) {
//                    // Listに格納します。
//                    tmpEventList.add(dataBo);
//                // 復旧の場合は、復旧のリストに格納します。
//                } else if (dataBo.getHeHuFlg() == HeHuFlgConstants.RESTORATION) {
//                    // Listに格納します。
//                    restorationList.add(dataBo);
//                }

                // ソートキーを設定
                // CWK2-0040SI4 修正開始
//                dataBo.setSortKey(EventHistoryDispFormat.getKeihoSortKey(
//                        dataBo.getEventDt(), dataBo.getKeihoId(),
//                            EventHistorySrchDataBO.S_KBN_BRN_KEIHOR, dataBo.getHeHuFlg()));
                dataBo.setSortKey(EventHistoryDispFormat.getMultSortKey(
                        dataBo.getEventDt(), EventHistorySrchDataBO.S_KBN_BRN_KEIHOR,
                        EventHistorySrchDataBO.S_KBN_TAIOU_ID, dataBo.getEventDt(),
                        EventHistorySrchDataBO.S_KBN_SHINDAN_G, EventHistorySrchDataBO.S_KBN_SOTI_ID,
                        EventHistorySrchDataBO.S_KBN_KOSOTI_ID));
                // CWK2-0040SI4 修正終了
                // Listに格納します。
                tmpEventList.add(dataBo);
                // CWK2-0066SI4 修正終了
            }
        }

        // 警報マスク履歴のリストを画面間パラメータから取得します。
        alDataBoTmp = (ArrayList)cp.getEventAlarmMaskHistoryGetList();
        if (alDataBoTmp != null) {
            for (int i = 0; i < alDataBoTmp.size(); i++) {
                // リクエストBOを取得します。
                dataBo = (EventHistorySrchDataBO)alDataBoTmp.get(i);
                // 警報マスク履歴項目のイベント区分を設定します
                setAlarmMaskHistoryEventKbn(dataBo);
                // CWK2-0066SI4 修正行
                // ソートキーを設定
                // CWK2-0040SI4 修正開始
//                dataBo.setSortKey(EventHistoryDispFormat.getMultSortKey(
//                        dataBo.getEventDt(), EventHistorySrchDataBO.S_KBN_BRN_MASK,
//                        EventHistorySrchDataBO.S_KBN_TAIOU_ID, dataBo.getEventDt()));
                dataBo.setSortKey(EventHistoryDispFormat.getMultSortKey(
                        dataBo.getEventDt(), EventHistorySrchDataBO.S_KBN_BRN_MASK,
                        EventHistorySrchDataBO.S_KBN_TAIOU_ID, dataBo.getEventDt(),
                        EventHistorySrchDataBO.S_KBN_SHINDAN_G, EventHistorySrchDataBO.S_KBN_SOTI_ID,
                        EventHistorySrchDataBO.S_KBN_KOSOTI_ID));
                // CWK2-0040SI4 修正終了
                // Listに格納します。
                tmpEventList.add(dataBo);
            }
        }

        // 診断情報のリストを画面間パラメータから取得します。
        alDataBoTmp = (ArrayList)cp.getSindanInfoGetList();
        if (alDataBoTmp != null) {
            // CWK2-0040SI4 修正開始
            sindanTempList = new ArrayList();
            sindanKoTempList  = new ArrayList();
            // CWK2-0040SI4 修正終了

            for (int i = 0; i < alDataBoTmp.size(); i++) {
                // リクエストBOを取得します。
                dataBo = (EventHistorySrchDataBO)alDataBoTmp.get(i);
                // 診断項目のイベント区分を設定します
                setSindanInfoHistoryEventKbn(dataBo);
                // CWK2-0066SI4 修正行
                // ソートキーを設定
                // CWK2-0040SI4 修正開始
//                dataBo.setSortKey(EventHistoryDispFormat.getMultSortKey(
//                        dataBo.getEventDt(), EventHistorySrchDataBO.S_KBN_BRN_SINDAN,
//                        EventHistorySrchDataBO.S_KBN_TAIOU_ID, dataBo.getEventDt()));
                dataBo.setSortKey(EventHistoryDispFormat.getMultSortKey(
                        dataBo.getEventDt(), EventHistorySrchDataBO.S_KBN_BRN_SINDAN,
                        EventHistorySrchDataBO.S_KBN_TAIOU_ID, dataBo.getEventDt(),
                        dataBo.getShindanG(), dataBo.getSotiId(), dataBo.getKoSotiId()));

                // Listに格納します。
//                tmpEventList.add(dataBo);

                // 親監視装置の場合
                if (dataBo.getSotiId().equals(dataBo.getKoSotiId())) {
                    sindanTempList.add(dataBo);
                } else {
                    sindanKoTempList.add(dataBo);
                }
                // CWK2-0040SI4 修正終了
            }
        }

        // 対応基本項目のリストを画面間パラメータから取得します。
        alDataBoTmp = (ArrayList)cp.getEventSupportBasicGetList();
        if (alDataBoTmp != null) {
            // CWK2-0066SI4 修正行
            supportInfoList = new ArrayList();
            for (int i = 0; i < alDataBoTmp.size(); i++) {
                // リクエストBOを取得します。
                dataBo = (EventHistorySrchDataBO)alDataBoTmp.get(i);
                // 対応基本項目のイベント区分を設定します
                setSupportBasicEventKbn(dataBo);
                // CWK2-0066SI4 修正開始
                // ソートキーを設定
//                dataBo.setSortKey(EventHistoryDispFormat.getMultSortKey(
//                        dataBo.getEventDt(), EventHistorySrchDataBO.S_KBN_BRN_TAIOU,
//                        dataBo.getTaiouId(), dataBo.getEventDt()));
                dataBo.setSortKey(EventHistoryDispFormat.getMultSortKey(
                        dataBo.getEventDt(), EventHistorySrchDataBO.S_KBN_BRN_TAIOU,
                        dataBo.getTaiouId(), dataBo.getEventDt(),
                        EventHistorySrchDataBO.S_KBN_SHINDAN_G, EventHistorySrchDataBO.S_KBN_SOTI_ID,
                        EventHistorySrchDataBO.S_KBN_KOSOTI_ID));
                // CWK2-0040SI4 修正終了
                // Listに格納します。
//                tmpEventList.add(dataBo);
                supportInfoList.add(dataBo);
                // CWK2-0066SI4 修正終了
            }
        }

        // 連絡・情報配信項目のリストを画面間パラメータから取得します。
        alDataBoTmp = (ArrayList)cp.getEventContactInfoPublishGetList();
        if (alDataBoTmp != null) {
            for (int i = 0; i < alDataBoTmp.size(); i++) {
                // リクエストBOを取得します。
                dataBo = (EventHistorySrchDataBO)alDataBoTmp.get(i);
                // 連絡・情報配信項目のイベント区分を設定します
                setContactInfoPublishEventKbn(dataBo);
                // CWK2-0066SI4 修正行
                // ソートキーを設定
                // CWK2-0040SI4 修正開始
//                dataBo.setSortKey(EventHistoryDispFormat.getMultSortKey(
//                        dataBo.getEventDt(), EventHistorySrchDataBO.S_KBN_BRN_RENRAKU,
//                        EventHistorySrchDataBO.S_KBN_TAIOU_ID, dataBo.getEventDt()));
                dataBo.setSortKey(EventHistoryDispFormat.getMultSortKey(
                        dataBo.getEventDt(), EventHistorySrchDataBO.S_KBN_BRN_RENRAKU,
                        EventHistorySrchDataBO.S_KBN_TAIOU_ID, dataBo.getEventDt(),
                        EventHistorySrchDataBO.S_KBN_SHINDAN_G, EventHistorySrchDataBO.S_KBN_SOTI_ID,
                        EventHistorySrchDataBO.S_KBN_KOSOTI_ID));
                // CWK2-0040SI4 修正終了
                // Listに格納します。
                tmpEventList.add(dataBo);
            }
        }

        // 一般遠隔制御項目のリストを画面間パラメータから取得します。
        alDataBoTmp = (ArrayList)cp.getEventGeneralRemoteOperaGetList();
        if (alDataBoTmp != null) {
            for (int i = 0; i < alDataBoTmp.size(); i++) {
                // リクエストBOを取得します。
                dataBo = (EventHistorySrchDataBO)alDataBoTmp.get(i);
                // 一般遠隔制御項目のイベント区分を設定します
                setGeneralRemoteOperaEventKbn(dataBo);
                // CWK2-0066SI4 修正行
                // ソートキーを設定
                // CWK2-0040SI4 修正開始
//                dataBo.setSortKey(EventHistoryDispFormat.getMultSortKey(
//                        dataBo.getEventDt(), EventHistorySrchDataBO.S_KBN_BRN_ENKAKU,
//                        EventHistorySrchDataBO.S_KBN_TAIOU_ID, dataBo.getEventDt()));
                dataBo.setSortKey(EventHistoryDispFormat.getMultSortKey(
                        dataBo.getEventDt(), EventHistorySrchDataBO.S_KBN_BRN_ENKAKU,
                        EventHistorySrchDataBO.S_KBN_TAIOU_ID, dataBo.getEventDt(),
                        EventHistorySrchDataBO.S_KBN_SHINDAN_G, EventHistorySrchDataBO.S_KBN_SOTI_ID,
                        EventHistorySrchDataBO.S_KBN_KOSOTI_ID));
                // CWK2-0040SI4 修正終了
                // Listに格納します。
                tmpEventList.add(dataBo);
            }
        }

        // MACS空調設備制御項目のリストを画面間パラメータから取得します。
        alDataBoTmp = (ArrayList)cp.getEventMACSEqipOperaGetList();
        if (alDataBoTmp != null) {
            for (int i = 0; i < alDataBoTmp.size(); i++) {
                // リクエストBOを取得します。
                dataBo = (EventHistorySrchDataBO)alDataBoTmp.get(i);
                // MACS空調設備制御項目のイベント区分を設定します
                setMACSEqipOperaEventKbn(dataBo);
                // CWK2-0066SI4 修正行
                // ソートキーを設定
                // CWK2-0040SI4 修正開始
//                dataBo.setSortKey(EventHistoryDispFormat.getMultSortKey(
//                        dataBo.getEventDt(), EventHistorySrchDataBO.S_KBN_BRN_ENKAKU,
//                        EventHistorySrchDataBO.S_KBN_TAIOU_ID, dataBo.getEventDt()));
                dataBo.setSortKey(EventHistoryDispFormat.getMultSortKey(
                        dataBo.getEventDt(), EventHistorySrchDataBO.S_KBN_BRN_ENKAKU,
                        EventHistorySrchDataBO.S_KBN_TAIOU_ID, dataBo.getEventDt(),
                        EventHistorySrchDataBO.S_KBN_SHINDAN_G, EventHistorySrchDataBO.S_KBN_SOTI_ID,
                        EventHistorySrchDataBO.S_KBN_KOSOTI_ID));
                // CWK2-0040SI4 修正終了
                // リストに格納します。
                tmpEventList.add(dataBo);
            }
        }

        // システム警報試験項目のリストを画面間パラメータから取得します。
        alDataBoTmp = (ArrayList)cp.getEventSystemAlarmTestGetList();
        if (alDataBoTmp != null) {
            for (int i = 0; i < alDataBoTmp.size(); i++) {
                // リクエストBOを取得します。
                dataBo = (EventHistorySrchDataBO)alDataBoTmp.get(i);
                // システム警報試験項目のイベント区分を設定します
                setSystemAlarmEventKbn(dataBo);
                // CWK2-0066SI4 修正行
                // ソートキーを設定
                // CWK2-0040SI4 修正開始
//                dataBo.setSortKey(EventHistoryDispFormat.getMultSortKey(
//                        dataBo.getEventDt(), EventHistorySrchDataBO.S_KBN_BRN_KEIHOSIKEN,
//                        EventHistorySrchDataBO.S_KBN_TAIOU_ID, dataBo.getEventDt()));
                dataBo.setSortKey(EventHistoryDispFormat.getMultSortKey(
                        dataBo.getEventDt(), EventHistorySrchDataBO.S_KBN_BRN_KEIHOSIKEN,
                        EventHistorySrchDataBO.S_KBN_TAIOU_ID, dataBo.getEventDt(),
                        EventHistorySrchDataBO.S_KBN_SHINDAN_G, EventHistorySrchDataBO.S_KBN_SOTI_ID,
                        EventHistorySrchDataBO.S_KBN_KOSOTI_ID));
                // CWK2-0040SI4 修正終了
                // リストに格納します。
                tmpEventList.add(dataBo);
            }
        }

        // アラーム通知項目のリストを画面間パラメータから取得します。
        alDataBoTmp = (ArrayList)cp.getAlarmeNotificationGetList();
        if (alDataBoTmp != null) {
            for (int i = 0; i < alDataBoTmp.size(); i++) {
                // リクエストBOを取得します。
                dataBo = (EventHistorySrchDataBO)alDataBoTmp.get(i);
                // アラーム通知項目のイベント区分を設定します
                setAlarmeNotificationEventKbn(dataBo);
                // CWK2-0066SI4 修正行
                // ソートキーを設定
                // CWK2-0040SI4 修正開始
//                dataBo.setSortKey(EventHistoryDispFormat.getMultSortKey(
//                        dataBo.getEventDt(), EventHistorySrchDataBO.S_KBN_BRN_ALARM,
//                        EventHistorySrchDataBO.S_KBN_TAIOU_ID, dataBo.getEventDt()));
                dataBo.setSortKey(EventHistoryDispFormat.getMultSortKey(
                        dataBo.getEventDt(), EventHistorySrchDataBO.S_KBN_BRN_ALARM,
                        EventHistorySrchDataBO.S_KBN_TAIOU_ID, dataBo.getEventDt(),
                        EventHistorySrchDataBO.S_KBN_SHINDAN_G, EventHistorySrchDataBO.S_KBN_SOTI_ID,
                        EventHistorySrchDataBO.S_KBN_KOSOTI_ID));
                // CWK2-0040SI4 修正終了
                // リストに格納します。
                tmpEventList.add(dataBo);
            }
        }

        // 対応履歴をリストに設定します。
        // CWK2-0066SI4 修正開始
//        if ((tmpEventList != null && tmpEventList.size() > 0)
//                || (ArrayList)cp.getEventSupportHistoryGetList() != null) {
        if ((supportInfoList != null && supportInfoList.size() > 0)
            || (ArrayList)cp.getEventSupportHistoryGetList() != null) {
        // CWK2-0066SI4 修正終了

            // 対応基本項目の件数を取得します。
            int basicCount = 0;
            if (cp.getEventSupportBasicGetList() != null) {
                basicCount = cp.getEventSupportBasicGetList().size();
            }

            // 対応履歴項目のリストを画面間パラメータから取得します。
            alDataBoTmp = (ArrayList)cp.getEventSupportHistoryGetList();
            if (alDataBoTmp != null) {
                supportHistoryList = new ArrayList();
                for (int i = 0; i < alDataBoTmp.size(); i++) {
                    // リクエストBOを取得します。
                    dataBo = (EventHistorySrchDataBO)alDataBoTmp.get(i);
                    // 対応履歴項目のイベント区分を設定します
                    setSupportHistoryEventKbn(dataBo);

                    // 対応履歴のみの場合は、イベント履歴のリストに設定します。
                    if (basicCount > 0) {
                        // Listに格納します。
                        supportHistoryList.add(dataBo);
                    } else {
                        // CWK2-0066SI4 修正行
                        // ソートキーを設定
                        // CWK2-0040SI4 修正開始
//                        dataBo.setSortKey(EventHistoryDispFormat.getMultSortKey(
//                                dataBo.getEventDt(), EventHistorySrchDataBO.S_KBN_BRN_TAIOUR,
//                                dataBo.getTaiouId(), dataBo.getEventDt()));
                        dataBo.setSortKey(EventHistoryDispFormat.getMultSortKey(
                                dataBo.getEventDt(), EventHistorySrchDataBO.S_KBN_BRN_TAIOUR,
                                dataBo.getTaiouId(), dataBo.getEventDt(),
                                EventHistorySrchDataBO.S_KBN_SHINDAN_G, EventHistorySrchDataBO.S_KBN_SOTI_ID,
                                EventHistorySrchDataBO.S_KBN_KOSOTI_ID));
                        // CWK2-0040SI4 修正終了
                        // リストに格納します。
                        tmpEventList.add(dataBo);
                    }
                }
            }

            // CWK2-0066SI4 修正開始
//            // ソート処理を行います。
//            tmpEventList = sortDataList(tmpEventList);

            // 対応履歴処理です。
//            if (supportHistoryList != null && supportHistoryList.size() > 0) {
//                // ソート処理を行います。
//                supportHistoryList = sortDataList(supportHistoryList);
//                // 対応基本に紐づくように対応履歴を画面表示用のリストに設定します。
//                tmpEventList = addSupportHistoryDataList(tmpEventList, supportHistoryList);
//            }

//          // 警報（復旧）処理です。
//          if (restorationList != null && restorationList.size() > 0) {
//              // ソート処理を行います。
//              restorationList = eventHstDspMtCL.sortDataList(restorationList);
//              // 発生に紐づくように復旧を画面表示用のリストに設定します。
//              tmpEventList = eventHstDspMtCL.addRestorationDataList(tmpEventList, restorationList);
//          }

            // CWK2-0040SI4 修正開始
            if ((sindanTempList != null && sindanTempList.size() > 0)
                 || (sindanKoTempList != null && sindanKoTempList.size() > 0)) {
                // 診断情報を設定
                tmpEventList.addAll(EventHistoryComProcess.setSindanList(
                        sindanTempList, sindanKoTempList, EventHistorySrchDataBO.LIST_PTN_MULTI));
            }
            // CWK2-0040SI4 修正終了

            // 対応履歴処理です。
            if ((supportInfoList != null && supportInfoList.size() > 0)
                || (supportHistoryList != null && supportHistoryList.size() > 0)) {

                if (supportHistoryList != null && supportHistoryList.size() > 0) {

                    // 対応基本に紐づくように対応履歴を画面表示用のリストに設定します。
                    tmpEventList.addAll(EventHistoryComProcess.setTaiouList(supportInfoList, supportHistoryList));
                } else if (supportInfoList != null && supportInfoList.size() > 0) {

                    // 対応基本を設定
                    tmpEventList.addAll(supportInfoList);
                }
                // 開放
                supportInfoList    = null;
                supportHistoryList = null;
            }

            // ソート処理を行います。
            tmpEventList = EventHistoryComProcess.sortDataList(tmpEventList);
            // CWK2-0066SI4 修正終了
        }
        return tmpEventList;
    }

    /**
     * <p>[概 要] 対応基本に紐付く対応履歴のリストを追加します。</p>
     * <p>[詳 細] 対応基本に紐付く対応履歴のみ表示用のリストに格納します。
     * <p>        対応基本IDが紐付かないデータは対応基本のみの表示になります。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0066SI4対応により削除。</p>
     * @param eventList イベント履歴のリスト
     * @param supportHistoryList 対応履歴のリスト
     * @return イベント履歴に対応履歴を追加したリスト
     */
//    public ArrayList addSupportHistoryDataList(ArrayList eventList, ArrayList supportHistoryList) {
//
//        int i = 0;
//        int j = 0;
//        ArrayList resultList = new ArrayList();
//        EventHistorySrchDataBO dataBo = null;
//        EventHistorySrchDataBO historyBo = null;
//
//        // 対応基本の情報を取得します。
//        for (i = 0; i < eventList.size(); i++) {
//            dataBo = (EventHistorySrchDataBO)eventList.get(i);
//            // イベント履歴のリストを格納します。
//            resultList.add(dataBo);
//            // 対応基本のデータを取得します。
//            if (dataBo.getEventLCd() == EventHistorySrchDataBO.L_CD_TAIOU
//                && dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_KIHON) {
//                for (j = 0; j < supportHistoryList.size(); j++) {
//                    historyBo = (EventHistorySrchDataBO)supportHistoryList.get(j);
//                    // 対応基本IDが同じ場合情報を格納します。
//                    if (dataBo.getTaiouId() != NullValueConstants.LONG_NULL
//                            && historyBo.getTaiouId() != NullValueConstants.LONG_NULL
//                            && dataBo.getTaiouId() == historyBo.getTaiouId()) {
//                        // イベント履歴のリストを格納します。
//                        resultList.add(historyBo);
//                    }
//                }
//            }
//        }
//        return resultList;
//    }

    /**
     * <p>[概 要] 発生に紐付く復旧のリストを作成します。</p>
     * <p>[詳 細] 発生警報に紐付く復旧警報のみ表示用のリストに格納します。
     * <p>        警報IDが復旧警報IDに紐付かないデータは発生のみの表示になります。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0066SI4対応により削除。</p>
     * @param eventList イベント履歴のリスト
     * @param restorationList 復旧のリスト
     * @return イベント履歴に復旧を追加したリスト
     */
//    public ArrayList addRestorationDataList(ArrayList eventList, ArrayList restorationList) {
//
//        int i = 0;
//        int j = 0;
//        ArrayList resultList = new ArrayList();
//        EventHistorySrchDataBO dataBo = null;
//        EventHistorySrchDataBO restorationBo = null;
//
//        // 警報履歴の情報を取得します。
//        for (i = 0; i < eventList.size(); i++) {
//            dataBo = (EventHistorySrchDataBO)eventList.get(i);
//            // イベント履歴のリストを格納します。
//            resultList.add(dataBo);
//            if (dataBo.getEventLCd() == EventHistorySrchDataBO.L_CD_KEIHO) {
//                for (j = 0; j < restorationList.size(); j++) {
//                    restorationBo = (EventHistorySrchDataBO)restorationList.get(j);
//                    // 警報IDと復旧警報IDが同じ場合、画面表示用のリストに格納します。
//                    if (dataBo.getKeihoId() != NullValueConstants.LONG_NULL
//                            && restorationBo.getRecvId() != NullValueConstants.LONG_NULL
//                            && dataBo.getKeihoId() == restorationBo.getRecvId()) {
//                        // イベント履歴のリストを格納します。
//                        resultList.add(restorationBo);
//                    }
//                }
//            }
//        }
//        return resultList;
//    }

    /**
     * <p>[概 要] リストをイベント日付で並び替えします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0066SI4対応により削除。</p>
     * @param list 並び替えをするリスト
     * @return 並び替え後のリスト
     */
//    public ArrayList sortDataList(ArrayList list) {
//        int length = list.size();
//        Object[][] array = new Object[length][2];
//
//        // ソート用に配列に格納します。
//        for (int i = 0; i < length; i++) {
//            EventHistorySrchDataBO dataBo = (EventHistorySrchDataBO)list.get(i);
//            // イベント日時を１番目に格納する。
//            array[i][0] = EventHistoryDispFormat.getDateFormat(dataBo.getEventDt());
//
//            // BOを２番目に格納する。
//            array[i][1] = dataBo;
//        }
//
//        EventComparator comparator = new EventComparator();
//        // ソート実施
//        Arrays.sort(array, comparator);
//
//        // ソート結果をリストに設定します。
//        list = new ArrayList();
//        for (int i = 0; i < array.length; i++) {
//            list.add(array[i][1]);
//        }
//        return list;
//    }

    /**
     * <p>[概 要] ソート処理のためにComparatorクラスを拡張したクラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0066SI4対応により削除。</p>
     */
//    public class EventComparator implements Comparator {
//
//        /** ソート対象のカラムの位置 */
//        private int index = 0;
//
//        /**
//         * <p>[概 要] 操作履歴項目のイベント区分を設定します。</p>
//         * <p>[詳 細] 特にありません。</p>
//         * <p>[備 考] 特にありません。</p>
//         * @param newIndex ソート対象のインデックス
//         */
//        public void setIndex(int newIndex) {
//            this.index = newIndex;
//        }
//
//        /**
//         * <p>[概 要] 操作履歴項目のイベント区分を設定します。</p>
//         * <p>[詳 細] 特にありません。</p>
//         * <p>[備 考] 特にありません。</p>
//         * @param o1 比較対象の最初のオブジェクト
//         * @param o2 比較対象の2番目のオブジェクト
//         * @return 最初の引数が2番目の引数より小さい場合は負の整数、両方が等しい場合は 0、
//         * 最初の引数が 2 番目の引数より大きい場合は正の整数
//         */
//        public int compare(Object o1 , Object o2) {
//            Object[] obj1 = (Object[]) o1;
//            Object[] obj2 = (Object[]) o2;
//
//            String str1 = (String)obj1[index];
//            String str2 = (String)obj2[index];
//            return (str1.compareTo(str2));
//        }
//    }

    /**
     * <p>[概 要] 警報履歴項目のイベント区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataBo イベント履歴検索設定機能用データ BO
     */
    public void setAlarmHistoryEventKbn(EventHistorySrchDataBO dataBo) {

        // イベント履歴大区分に「警報」を設定
        dataBo.setEventLCd(EventHistorySrchDataBO.L_CD_KEIHO);
        dataBo.setEventLNm("警報");

        // 警報パターンが故障「1」の場合
        if (dataBo.getAlarmPattern() == EventHistorySrchDataBO.M_CD_TROUBLE) {

            // イベント履歴中区分に「故障」を設定
            dataBo.setEventMCd(EventHistorySrchDataBO.M_CD_TROUBLE);
            dataBo.setEventMNm("故障");

        // 警報パターンが停電「2」の場合
        } else if (dataBo.getAlarmPattern() == EventHistorySrchDataBO.M_CD_TEIDEN) {

            // イベント履歴中区分に「停電」を設定
            dataBo.setEventMCd(EventHistorySrchDataBO.M_CD_TEIDEN);
            dataBo.setEventMNm("停電");

        // 警報パターンがしきい値「3」の場合
        } else if (dataBo.getAlarmPattern() == EventHistorySrchDataBO.M_CD_SIKI) {

            // イベント履歴中区分に「しきい値」を設定
            dataBo.setEventMCd(EventHistorySrchDataBO.M_CD_SIKI);
            dataBo.setEventMNm("しきい値");

        // 警報パターンが通信異常「4」の場合
        } else if (dataBo.getAlarmPattern() == EventHistorySrchDataBO.M_CD_COMMERR) {

            // イベント履歴中区分に「通信異常」を設定
            dataBo.setEventMCd(EventHistorySrchDataBO.M_CD_COMMERR);
            dataBo.setEventMNm("通信異常");

        // 警報パターンが診断情報「5」の場合
        } else if (dataBo.getAlarmPattern() == EventHistorySrchDataBO.M_CD_SINDAN) {

            // イベント履歴中区分に「診断情報」を設定
            dataBo.setEventMCd(EventHistorySrchDataBO.M_CD_SINDAN);
            dataBo.setEventMNm("診断情報");

        // 警報パターンが試験情報（警報履歴）「6」の場合
        } else {

            // イベント履歴中区分に「試験情報（警報履歴）」を設定
            dataBo.setEventMCd(EventHistorySrchDataBO.M_CD_TESTRIREKI);
            dataBo.setEventMNm("試験情報");
        }
        // イベント履歴小区分に｢ー｣を設定
        dataBo.setEventSNm(STR_NULL);
    }

    /**
     * <p>[概 要] 警報マスク履歴項目のイベント区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataBo イベント履歴検索設定機能用データ BO
     */
    public void setAlarmMaskHistoryEventKbn(EventHistorySrchDataBO dataBo) {

        // イベント履歴大区分に「警報」を設定
        dataBo.setEventLCd(EventHistorySrchDataBO.L_CD_KEIHO);
        dataBo.setEventLNm("警報");

        // イベント履歴中区分に「試験情報（警報マスク履歴）」を設定
        dataBo.setEventMCd(EventHistorySrchDataBO.M_CD_TESTMASK);
        dataBo.setEventMNm("試験情報");

        // イベント履歴小区分に空文字を設定
        dataBo.setEventSNm("");

        // 警報マスク履歴のフラグを設定
        dataBo.setKeihoMskrFlg(true);
    }

    /**
     * <p>[概 要] 診断情報項目のイベント区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataBo イベント履歴検索設定機能用データ BO
     */
    public void setSindanInfoHistoryEventKbn(EventHistorySrchDataBO dataBo) {

        // イベント履歴大区分に「警報」を設定
        dataBo.setEventLCd(EventHistorySrchDataBO.L_CD_KEIHO);
        dataBo.setEventLNm("警報");

        // イベント履歴中区分に「試験情報（警報マスク履歴）」を設定
        dataBo.setEventMCd(EventHistorySrchDataBO.M_CD_SINDAN);
        dataBo.setEventMNm("診断情報");

        // イベント履歴小区分に空文字を設定
        dataBo.setEventSNm("");
    }

    /**
     * <p>[概 要] 対応基本項目のイベント区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataBo イベント履歴検索設定機能用データ BO
     */
    public void setSupportBasicEventKbn(EventHistorySrchDataBO dataBo) {

        // イベント履歴大区分に「対応」を設定
        dataBo.setEventLCd(EventHistorySrchDataBO.L_CD_TAIOU);
        dataBo.setEventLNm("対応");

        // イベント履歴中区分に「対応基本情報」を設定
        dataBo.setEventMCd(EventHistorySrchDataBO.M_CD_KIHON);
        dataBo.setEventMNm("対応基本");

        // 情報区分CDがＢＬ（監視対象）「1」またはＢＬ（監視対象外）「2」の場合
        if (dataBo.getJohokbnCd() == JohoKbnCdConstants.BL_MONITOR_ON
            || dataBo.getJohokbnCd() == JohoKbnCdConstants.BL_MONITOR_OFF) {

            // イベント履歴小区分に情報種別(ビル)を設定
            dataBo.setEventSNm(EventHistoryDispFormat.replaceFlg(dataBo.getJohosbtCd(),
                    EventHistoryDispFormat.getConstValue(JOHO_SBT_BILL,
                        EventHistoryDispFormat.replaceZero(dataBo.getJohosbtCd())), 13));
        // 情報区分CDが業拡（監視対象）「3」または業拡（監視対象外）「4」の場合
        } else if (dataBo.getJohokbnCd() == JohoKbnCdConstants.EXBIZ_MONITOR_ON
                   || dataBo.getJohokbnCd() == JohoKbnCdConstants.EXBIZ_MONITOR_OFF) {

            // イベント履歴小区分に情報種別(業拡)を設定
            dataBo.setEventSNm(EventHistoryDispFormat.replaceFlg(dataBo.getJohosbtCd(),
                    EventHistoryDispFormat.getConstValue(JOHO_SBT_GYOKAKU,
                        EventHistoryDispFormat.replaceZero(dataBo.getJohosbtCd())), 13));
        }
    }

    /**
     * <p>[概 要] 対応履歴項目のイベント区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataBo イベント履歴検索設定機能用データ BO
     */
    public void setSupportHistoryEventKbn(EventHistorySrchDataBO dataBo) {

        // イベント履歴大区分に「対応」を設定
        dataBo.setEventLCd(EventHistorySrchDataBO.L_CD_TAIOU);
        dataBo.setEventLNm("対応");

        // イベント履歴中区分に「対応履歴情報」を設定
        dataBo.setEventMCd(EventHistorySrchDataBO.M_CD_RIREKI);
        dataBo.setEventMNm("対応履歴");

        // イベント履歴小区分に対応区分名称を設定
        // 対応履歴の場合は、イベント小区分の部分に対応区分名称を表示する為
        dataBo.setEventSNm(EventHistoryDispFormat.replaceFull(dataBo.getTaiouKbnNm(), 13));
    }

    /**
     * <p>[概 要] アラーム通知項目のイベント区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataBo イベント履歴検索設定機能用データ BO
     */
    public void setAlarmeNotificationEventKbn(EventHistorySrchDataBO dataBo) {

        // イベント履歴大区分に「対応」を設定
        dataBo.setEventLCd(EventHistorySrchDataBO.L_CD_TAIOU);
        dataBo.setEventLNm("対応");

        // イベント履歴中区分に「アラーム通知」を設定
        dataBo.setEventMCd(EventHistorySrchDataBO.M_CD_ALARM);
        dataBo.setEventMNm("アラーム通知");

        // イベント履歴小区分に空文字を設定
        dataBo.setEventSNm("");
    }

    /**
     * <p>[概 要] 連絡・情報配信項目のイベント区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataBo イベント履歴検索設定機能用データ BO
     */
    public void setContactInfoPublishEventKbn(EventHistorySrchDataBO dataBo) {

        // イベント履歴大区分に「連絡・情報配信」を設定
        dataBo.setEventLCd(EventHistorySrchDataBO.L_CD_RENRAKU);
        dataBo.setEventLNm("連絡・情報配信");

        // イベント履歴中区分に連絡先区分を設定
        dataBo.setEventMCd(0);
        // 連絡先区分により分岐します。
        dataBo.setEventMNm(EventHistoryDispFormat.replaceFlg(dataBo.getRenrakuKbn(),
                EventHistoryDispFormat.getConstValue(RENRAKU_KBN_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getRenrakuKbn())), 12));

        // イベント履歴小区分に空文字を設定
        dataBo.setEventSNm("");
    }

    /**
     * <p>[概 要] 一般遠隔制御項目のイベント区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataBo イベント履歴検索設定機能用データ BO
     */
    public void setGeneralRemoteOperaEventKbn(EventHistorySrchDataBO dataBo) {

        // イベント履歴大区分に「遠隔制御」を設定
        dataBo.setEventLCd(EventHistorySrchDataBO.L_CD_ENKAKU);
        dataBo.setEventLNm("遠隔制御");

        // イベント履歴中区分に「一般設備制御」を設定
        dataBo.setEventMCd(EventHistorySrchDataBO.M_CD_IPPAN);
        dataBo.setEventMNm("一般設備制御");

        // イベント履歴小区分に空文字を設定
        dataBo.setEventSNm("");
    }

    /**
     * <p>[概 要] MACS空調設備制御項目のイベント区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataBo イベント履歴検索設定機能用データ BO
     */
    public void setMACSEqipOperaEventKbn(EventHistorySrchDataBO dataBo) {

        // イベント履歴大区分に「遠隔制御」を設定
        dataBo.setEventLCd(EventHistorySrchDataBO.L_CD_ENKAKU);
        dataBo.setEventLNm("遠隔制御");

        // イベント履歴中区分に「ＭＡＣＳ設備制御」を設定
        dataBo.setEventMCd(EventHistorySrchDataBO.M_CD_MACS);
        dataBo.setEventMNm("ＭＡＣＳ設備制御");

        // イベント履歴小区分に空文字を設定
        dataBo.setEventSNm("");
    }

    /**
     * <p>[概 要] 操作履歴項目(機能起動・データ操作・警報確認)のイベント区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataBo イベント履歴検索設定機能用データ BO
     */
    public void setEventHistoryEventKbn(EventHistorySrchDataBO dataBo) {

        // イベント履歴大区分に「操作」を設定
        dataBo.setEventLCd(EventHistorySrchDataBO.L_CD_SOUSA);
        dataBo.setEventLNm("操作");

        // イベント種別CDが機能起動「1」の場合 操作履歴En/警報種別の値
        if (dataBo.getEventSbt() == EVENT_M_CD_KINOU) {

            // イベント履歴中区分に「機能起動」を設定
            dataBo.setEventMCd(EventHistorySrchDataBO.M_CD_KINOU);
            dataBo.setEventMNm("機能起動");
        // イベント種別CDがデータ操作「2」の場合 操作履歴En/警報種別の値
        } else if (dataBo.getEventSbt() == EVENT_M_CD_DATA) {

            // イベント履歴中区分に「データ操作」を設定
            dataBo.setEventMCd(EventHistorySrchDataBO.M_CD_DATA);
            dataBo.setEventMNm("データ操作");
        // イベント種別CDが警報確認「3」の場合 操作履歴En/警報種別の値
        } else  if (dataBo.getEventSbt() == EVENT_M_CD_KEIHO) {

            // イベント履歴中区分に「警報確認」を設定
            dataBo.setEventMCd(EventHistorySrchDataBO.M_CD_KAKUNIN);
            dataBo.setEventMNm("警報確認");
        }

        // イベント履歴小区分に空文字を設定
        dataBo.setEventSNm("");
    }

    /**
     * <p>[概 要] システム警報試験項目のイベント区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataBo イベント履歴検索設定機能用データ BO
     */
    public void setSystemAlarmEventKbn(EventHistorySrchDataBO dataBo) {

        // イベント履歴大区分に「警報試験」を設定
        dataBo.setEventLCd(EventHistorySrchDataBO.L_CD_KEIHOSIKEN);
        dataBo.setEventLNm("システム警報");

        // イベント履歴中区分に空文字を設定
        dataBo.setEventMNm("");

        // イベント履歴小区分に空文字を設定
        dataBo.setEventSNm("");
    }

    /**
     * <p>[概 要] テーブルデータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void setTableData() {

        // 画面間パラメータをListに設定します。
        evnetHistoryDataList = setevnetHistoryDataList();

        // Listが設定されている場合、テーブル表示用のデータに格納します。
        if (evnetHistoryDataList != null) {
            // イベント履歴の検索結果です。
            EventHistorySrchDataBO dataBo = null;

            // イベント種別格納用です。
            List altEventNaiyo = null;

            // テーブル表示用リストを初期化します。
            tableColumnDataList = new ArrayList(evnetHistoryDataList.size());

            // 件数確認用です。
            int rowGrpCount = 0;

            // 件数分テーブル明細データを設定します。
            for (rowGrpCount = 0; rowGrpCount < evnetHistoryDataList.size(); rowGrpCount++) {
                // イベント履歴の項目を表示します。
                dataBo = (EventHistorySrchDataBO)evnetHistoryDataList.get(rowGrpCount);

                // イベント履歴大区分を判定
                switch (dataBo.getEventLCd()) {

                    // 警報「1」の場合
                    case EventHistorySrchDataBO.L_CD_KEIHO:

                        // 詳細情報を取得
                        altEventNaiyo = EventHistoryComProcess.getStrDetails(dataBo);

                        // イベント履歴中区分が診断情報「5」の場合
                        if (dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_SINDAN) {

                            // 診断情報項目のフォーマットに編集してリストに追加
                            tableColumnDataList.add(getTableData(dataBo, altEventNaiyo));
                        // イベント履歴中区分が試験情報（警報マスク履歴）「7」の場合
                        } else if (dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_TESTMASK) {

                            // 警報マスク履歴項目のフォーマットに編集してリストに追加
                            tableColumnDataList.add(getTableData(dataBo, altEventNaiyo));
                        // 上記以外の場合
                        } else {

                            // 警報履歴項目のイベント種別を取得
                            altEventNaiyo = getAlarmHistoryEventNaiyo(dataBo, altEventNaiyo);
                            // 警報履歴項目のフォーマットに編集してリストに追加
                            tableColumnDataList.add(getTableData(dataBo, altEventNaiyo));
                        }
                        break;
                    // 対応「2」の場合
                    case EventHistorySrchDataBO.L_CD_TAIOU:

                        // イベント履歴中区分が対応基本情報「8」の場合
                        if (dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_KIHON) {

                            // 対応基本項目のイベント種別を取得
                            altEventNaiyo = getSupportBasicEventNaiyo(dataBo);
                            // 対応基本項目のフォーマットに編集してリストに追加
                            tableColumnDataList.add(getTableData(dataBo, altEventNaiyo));
                        // イベント履歴中区分が対応履歴情報「9」の場合
                        } else if (dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_RIREKI) {

                            // 対応履歴項目のイベント種別を取得
                            altEventNaiyo = getSupportHistoryEventNaiyo(dataBo);
                            // 対応履歴項目のフォーマットに編集してリストに追加
                            tableColumnDataList.add(getTableData(dataBo, altEventNaiyo));
                        // 上記以外の場合(イベント履歴中区分がアラーム通知「10」の場合)
                        } else {

                            // アラーム通知項目のイベント種別を取得
                            altEventNaiyo = getAlarmeNotificationNaiyo(dataBo);
                            // アラーム通知項目のフォーマットに編集してリストに追加
                            tableColumnDataList.add(getTableData(dataBo, altEventNaiyo));
                        }
                        break;
                    // 連絡・情報配信「3」の場合
                    case EventHistorySrchDataBO.L_CD_RENRAKU:

                        // 連絡・情報配信項目のイベント種別を取得
                        altEventNaiyo = getContactInfoPublishEventNaiyo(dataBo);
                        // 連絡・情報配信項目のフォーマットに編集してリストに追加
                        tableColumnDataList.add(getTableData(dataBo, altEventNaiyo));
                        break;
                    // 遠隔制御「4」の場合
                    case EventHistorySrchDataBO.L_CD_ENKAKU:

                        // イベント履歴中区分が一般設備制御「11」の場合
                        if (dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_IPPAN) {

                            // 一般遠隔制御項目のイベント種別を取得
                            altEventNaiyo = getGeneralRemoteOperaEventNaiyo(dataBo);
                            // 一般遠隔制御項目のフォーマットに編集してリストに追加
                            tableColumnDataList.add(getTableData(dataBo, altEventNaiyo));
                        // 上記以外の場合(イベント履歴中区分がMACS整備制御「12」の場合)
                        } else {

                            // MACS空調設備制御項目のイベント種別を取得
                            altEventNaiyo = getMACSEqipOperaEventNaiyo(dataBo);
                            // MACS空調設備制御項目のフォーマットに編集してリストに追加
                            tableColumnDataList.add(getTableData(dataBo, altEventNaiyo));
                        }
                        break;
                    // 操作「5」の場合
                    case EventHistorySrchDataBO.L_CD_SOUSA:

                        // 操作履歴項目のイベント種別を取得
                        altEventNaiyo = getEventHistoryEventNaiyo(dataBo);
                        // 操作履歴項目のフォーマットに編集してリストに追加
                        tableColumnDataList.add(getTableData(dataBo, altEventNaiyo));
                        break;
                    // 警報試験「6」の場合
                    case EventHistorySrchDataBO.L_CD_KEIHOSIKEN:

                        // システム警報試験項目のイベント種別を取得
                        altEventNaiyo = getSystemAlarmNaiyo(dataBo);
                        // システム警報試験項目のフォーマットに編集してリストに追加
                        tableColumnDataList.add(getTableData(dataBo, altEventNaiyo));
                        break;
                    default:

                        break;
                }
            }
        }
    }

    /**
     * <p>[概 要] テーブルデータ表示用の配列を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataBo イベント履歴確認項目を格納したBO
     * @param altEventNaiyo イベント種別
     * @return テーブルデータ表示用の配列
     */
    public String[][] getTableData(EventHistorySrchDataBO dataBo, List altEventNaiyo) {

        String[][] tableColumnData = null;

        // デフォルト行数を取得
        int rowSize = DEF_MAX_ROW;
        // イベント種別の行数を取得
        int naiyoSize = altEventNaiyo.size();
        // 設備資産管理会社表示用
        String sisanKanKonNm = "";

        // イベント種別の行数がデフォルト行数以上の場合
        if (naiyoSize > DEF_MIN_ROW) {

            // デフォルト行数にイベント種別の行数を設定
            rowSize = naiyoSize;
        }

        // テーブル表示用のデータを初期化
        tableColumnData = new String[rowSize][TABLE_COLUMN_SIZE];


        // イベント発生日時がない場合
        if (dataBo.getEventDt() == null) {

            // イベント日時に「-（半角マイナス）」を設定
            tableColumnData[ROW_0][COL_EVENT_DT] = STR_NULL_HALF;
        } else {

            // イベント履歴大区分を判定
            switch (dataBo.getEventLCd()) {

                // 警報「1」の場合
                case EventHistorySrchDataBO.L_CD_KEIHO:

                    // イベント履歴中区分が診断情報「5」及び
                    // 試験情報（警報履歴）「6」及び試験情報（警報マスク履歴）「7」以外の場合
                    if (dataBo.getEventMCd() != EventHistorySrchDataBO.M_CD_SINDAN
                        && dataBo.getEventMCd() != EventHistorySrchDataBO.M_CD_TESTRIREKI
                        && dataBo.getEventMCd() != EventHistorySrchDataBO.M_CD_TESTMASK) {

                        // イベント日時を設定
                        tableColumnData[ROW_0][COL_EVENT_DT] = EventHistoryDispFormat.getEventDate(dataBo.getEventDt(),
                                                                                        dataBo.getKeihodtSbt());
                        tableColumnData[ROW_1][COL_EVENT_DT] = EventHistoryDispFormat.getEventTime(dataBo.getEventDt(),
                                                                                        dataBo.getKeihodtSbt());
                        break;
                    }
                // 対応「2」の場合
                case EventHistorySrchDataBO.L_CD_TAIOU:

                    // イベント履歴中区分が対応履歴情報「9」の場合
                    if (dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_RIREKI) {

                        // イベント日時を設定
                        tableColumnData[ROW_0][COL_EVENT_DT] = EventHistoryDispFormat.getEventDate(dataBo.getEventDt(),
                                                                                        dataBo.getKeihodtSbt());
                        tableColumnData[ROW_1][COL_EVENT_DT] = EventHistoryDispFormat.getEventTime(dataBo.getEventDt(),
                                                                                        dataBo.getKeihodtSbt());
                        break;
                    }
                default:

                    // イベント日時を設定（括弧の表示はしない）
                    tableColumnData[ROW_0][COL_EVENT_DT] = EventHistoryDispFormat.getEventDate(dataBo.getEventDt(),
                                                                                KeihoDtSbtFlgConstants.CHG_INFO);
                    tableColumnData[ROW_1][COL_EVENT_DT] = EventHistoryDispFormat.getEventTime(dataBo.getEventDt(),
                                                                                KeihoDtSbtFlgConstants.CHG_INFO);
                    break;
            }
        }

        // 区分を設定
        tableColumnData[ROW_0][COL_EVENT_KBN] = EventHistoryDispFormat.replaceFull(dataBo.getEventLNm(), 8);
        tableColumnData[ROW_1][COL_EVENT_KBN] = EventHistoryDispFormat.replaceFull(dataBo.getEventMNm(), 12);
        tableColumnData[ROW_2][COL_EVENT_KBN] = EventHistoryDispFormat.replaceFull(dataBo.getEventSNm(), 13);

        // イベント履歴大区分を判定
        switch (dataBo.getEventLCd()) {

            // 対応「2」の場合
            case EventHistorySrchDataBO.L_CD_TAIOU:

                // イベント履歴中区分がアラーム通知「10」の場合
                if (dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_ALARM) {

                    // CWK2-0030MA 修正開始
//                    // エリア,県域,サービスセンタを設定
//                    tableColumnData[ROW_0][COL_EREA] = STR_NULL;
//                    tableColumnData[ROW_1][COL_EREA] = STR_NULL;
//                    tableColumnData[ROW_2][COL_EREA] = STR_NULL;
//
//                    // ビル,資産管理会社,フロアを設定
//                    tableColumnData[ROW_0][COL_BILL] = STR_NULL;
//                    tableColumnData[ROW_1][COL_BILL] = STR_NULL;
//                    tableColumnData[ROW_2][COL_BILL] = STR_NULL;
//
//                    // 設備・号器,資産管理会社を設定
//                    // CWK2-0040SI4 修正開始
////                    tableColumnData[ROW_0][COL_SETSUBI] = STR_NULL;
////                    tableColumnData[ROW_1][COL_SETSUBI] = STR_NULL;
//                    int len = 0;
//
//                    // バイト数を取得
//                    if (dataBo.getTaiouSotNm() != null) {
//                        len = dataBo.getTaiouSotNm().getBytes().length;
//                    }
//
//                    // 設備
//                    StringBuffer setubi = null;
//
//                    // 号器を取得
//                    String goki = EventHistoryDispFormat.replaceInt(dataBo.getGoki());
//
//                    if (len <= 40) {
//                        // 監視装置名称（共有）もしくは対応装置名称
//                        setubi = new StringBuffer(StringUtil.rightPadding(
//                                EventHistoryDispFormat.replaceFull(EventHistoryDispFormat.getViewNm(
//                                dataBo.getSotiRid(), dataBo.getTaiouSotNm(), dataBo.getSotNm1()), 20), " ", 40));
//
//                        // 号器を設定(監視装置名称（共有）もしくは対応装置名称の後ろ)
//                        setubi.append("　　　").append(StringUtil.leftPadding(goki, " ", 4));
//                        tableColumnData[ROW_0][COL_SETSUBI] = setubi.toString();
//
//                        // 監視装置名称（個別）
//                        setubi = new StringBuffer(StringUtil.rightPadding(
//                                EventHistoryDispFormat.replaceFull(EventHistoryDispFormat.getViewNm(
//                                dataBo.getSotiRid(), null, dataBo.getSotNm2()), 20), " ", 40));
//                        tableColumnData[ROW_1][COL_SETSUBI] = setubi.toString();
//
//                    } else {
//                        // 対応装置名称を40Byteで分割
//                        String[] arrTaiouSotNm = null;
//                        if (dataBo.getTaiouSotNm() != null) {
//                            arrTaiouSotNm = StringSplitter.split(
//                                    EventHistoryDispFormat.replaceFull(dataBo.getTaiouSotNm(), 40), 40);
//                        }
//
//                        // 監視装置名称（共有）もしくは対応装置の前半40Byte
//                        setubi = new StringBuffer(StringUtil.rightPadding(
//                                EventHistoryDispFormat.replaceFull(EventHistoryDispFormat.getViewNm(
//                                dataBo.getSotiRid(), arrTaiouSotNm[0], dataBo.getSotNm1()), 20), " ", 40));
//
//                        // 号器を設定(監視装置名称（共有）もしくは対応装置名称の後ろ)
//                        setubi.append("　　　").append(StringUtil.leftPadding(goki, " ", 4));
//                        tableColumnData[ROW_0][COL_SETSUBI] = setubi.toString();
//
//                        // 監視装置名称（個別）もしくは対応装置の後半40Byte
//                        setubi = new StringBuffer(StringUtil.rightPadding(
//                                EventHistoryDispFormat.replaceFull(EventHistoryDispFormat.getViewNm(
//                                dataBo.getSotiRid(), arrTaiouSotNm[1], dataBo.getSotNm2()), 20), " ", 41));
//                        tableColumnData[ROW_1][COL_SETSUBI] = setubi.toString();
//                    }
//                    // 設備資産管理会社
//                    sisanKanKonNm = EventHistoryDispFormat.getViewNm(
//                            dataBo.getSisnkaiSoRid(), dataBo.getSisnkaiTaNm(), dataBo.getSisnkaiNmSet());
//                    // 資産管理会社名称
//                    if (sisanKanKonNm != null && !sisanKanKonNm.equals("")) {
//                        // 資産管理会社名称（混在）が40バイト未満の場合
//                        if (sisanKanKonNm.getBytes().length <= 40) {
//                            tableColumnData[ROW_2][COL_SETSUBI] = sisanKanKonNm;
//                        } else {
//                            // 指定バイトで資産管理会社名称（混在）を改行
//                            String[] arrsisanKanKonNm = StringSplitter.split(sisanKanKonNm, 40);
//                            tableColumnData[ROW_2][COL_SETSUBI] = arrsisanKanKonNm[0];
//                            tableColumnData[ROW_3][COL_SETSUBI] = arrsisanKanKonNm[1];
//                        }
//                    }
//                    // CWK2-0040SI4 修正終了
                    // エリア,県域,サービスセンタを設定
                    tableColumnData[ROW_0][COL_EREA] = EventHistoryDispFormat.replaceFull(dataBo.getSitenNm(), 5);
                    tableColumnData[ROW_1][COL_EREA] = EventHistoryDispFormat.replaceFull(dataBo.getEigyoNm(), 5);
                    tableColumnData[ROW_2][COL_EREA] = EventHistoryDispFormat.replaceFull(dataBo.getScNm(), 10);

                    // ビル,資産管理会社,フロアを設定
                    tableColumnData[ROW_0][COL_BILL] = EventHistoryDispFormat.getDispBillLank(dataBo.getBillRid(),
                            dataBo.getBillTaNm(), dataBo.getBillNm(), dataBo.getBlrankNm(), 12);
                    tableColumnData[ROW_1][COL_BILL] = EventHistoryDispFormat.replaceFull(dataBo.getSisnkaiNmBil(), 20);
                    tableColumnData[ROW_2][COL_BILL] = EventHistoryDispFormat.replaceFull(
                            EventHistoryDispFormat.getViewNm(
                                    dataBo.getFloorCd(), dataBo.getFloorTaNm(), dataBo.getFloorNm()), 20);

                    // 設備・号器,資産管理会社を設定
                    int len = 0;

                    // バイト数を取得
                    if (dataBo.getTaiouSotNm() != null) {
                        len = dataBo.getTaiouSotNm().getBytes().length;
                    }

                    // 設備
                    StringBuffer setubi = null;
                    // 号器を取得
                    String goki = EventHistoryDispFormat.replaceInt(dataBo.getGoki());

                    if (len <= 40) {
                        // 監視装置名称（共有）もしくは対応装置名称
                        setubi = new StringBuffer(StringUtil.rightPadding(
                                EventHistoryDispFormat.replaceFull(EventHistoryDispFormat.getViewNm(
                                dataBo.getSotiRid(), dataBo.getTaiouSotNm(), dataBo.getSotNm1()), 20), " ", 40));

                        // 号器を設定(監視装置名称（共有）もしくは対応装置名称の後ろ)
                        setubi.append("　　　").append(StringUtil.leftPadding(goki, " ", 4));
                        tableColumnData[ROW_0][COL_SETSUBI] = setubi.toString();

                        // 監視装置名称（個別）
                        setubi = new StringBuffer(StringUtil.rightPadding(
                                EventHistoryDispFormat.replaceFull(EventHistoryDispFormat.getViewNm(
                                dataBo.getSotiRid(), null, dataBo.getSotNm2()), 20), " ", 40));
                        tableColumnData[ROW_1][COL_SETSUBI] = setubi.toString();

                    } else {
                        // 対応装置名称を40Byteで分割
                        String[] arrTaiouSotNm = null;
                        if (dataBo.getTaiouSotNm() != null) {
                            arrTaiouSotNm = StringSplitter.split(
                                    EventHistoryDispFormat.replaceFull(dataBo.getTaiouSotNm(), 40), 40);
                        }

                        // 監視装置名称（共有）もしくは対応装置の前半40Byte
                        setubi = new StringBuffer(StringUtil.rightPadding(
                                EventHistoryDispFormat.replaceFull(EventHistoryDispFormat.getViewNm(
                                dataBo.getSotiRid(), arrTaiouSotNm[0], dataBo.getSotNm1()), 20), " ", 40));

                        // 号器を設定(監視装置名称（共有）もしくは対応装置名称の後ろ)
                        setubi.append("　　　").append(StringUtil.leftPadding(goki, " ", 4));
                        tableColumnData[ROW_0][COL_SETSUBI] = setubi.toString();

                        // 監視装置名称（個別）もしくは対応装置の後半40Byte
                        setubi = new StringBuffer(StringUtil.rightPadding(
                                EventHistoryDispFormat.replaceFull(EventHistoryDispFormat.getViewNm(
                                dataBo.getSotiRid(), arrTaiouSotNm[1], dataBo.getSotNm2()), 20), " ", 41));
                        tableColumnData[ROW_1][COL_SETSUBI] = setubi.toString();
                    }

                    // 設備資産管理会社
                    sisanKanKonNm = EventHistoryDispFormat.getViewNm(
                            dataBo.getSisnkaiSoRid(), dataBo.getSisnkaiTaNm(), dataBo.getSisnkaiNmSet());
                    // 資産管理会社名称
                    if (sisanKanKonNm != null && !sisanKanKonNm.equals("")) {
                        // 資産管理会社名称（混在）が40バイト未満の場合
                        if (sisanKanKonNm.getBytes().length <= 40) {
                            tableColumnData[ROW_2][COL_SETSUBI] = sisanKanKonNm;
                        } else {
                            // 指定バイトで資産管理会社名称（混在）を改行
                            String[] arrsisanKanKonNm = StringSplitter.split(sisanKanKonNm, 40);
                            tableColumnData[ROW_2][COL_SETSUBI] = arrsisanKanKonNm[0];
                            tableColumnData[ROW_3][COL_SETSUBI] = arrsisanKanKonNm[1];
                        }
                    }
                    // CWK2-0030MA 修正修了
                // 上記以外の場合
                } else {

                    // エリア,県域,サービスセンタを設定
                    tableColumnData[ROW_0][COL_EREA] = EventHistoryDispFormat.replaceFull(dataBo.getSitenNm(), 5);
                    tableColumnData[ROW_1][COL_EREA] = EventHistoryDispFormat.replaceFull(dataBo.getEigyoNm(), 5);
                    tableColumnData[ROW_2][COL_EREA] = EventHistoryDispFormat.replaceFull(dataBo.getScNm(), 10);

                    // ビル,資産管理会社,フロアを設定
                    // CWK2-0026FC 修正開始
//                    tableColumnData[ROW_0][COL_BILL] = EventHistoryDispFormat.getDispBillNm(
//                                                        dataBo.getBlrankNm(), dataBo.getBillTaNm(), 12);
                    tableColumnData[ROW_0][COL_BILL] = EventHistoryDispFormat.getDispBillNm(
                                                        dataBo.getBlrankNm(), dataBo.getBillTaNm(), 21);
                    // CWK2-0026FC 修正終了
                    tableColumnData[ROW_1][COL_BILL] = EventHistoryDispFormat.replaceFull(dataBo.getSisnkaiNmBil(), 20);
                    // CWK2-0083FC 修正行
//                    tableColumnData[ROW_2][COL_BILL] = EventHistoryDispFormat.replaceFull(dataBo.getFloorNm(), 5);
                    tableColumnData[ROW_2][COL_BILL] = EventHistoryDispFormat.replaceFull(dataBo.getFloorNm(), 20);

                    // 対応装置名称を取得
                    String taiouSotNm = EventHistoryDispFormat.replaceFull(dataBo.getTaiouSotNm(), 20);
                    // 号器を取得
                    String goki = EventHistoryDispFormat.replaceInt(dataBo.getGoki());
                    // 対応装置名称が40バイト未満の場合
                    if (taiouSotNm.getBytes().length <= 40) {

                        // 設備・号器,資産管理会社を設定
                        tableColumnData[ROW_0][COL_SETSUBI] = new StringBuffer(
                                                                StringUtil.rightPadding(taiouSotNm, " ", 40))
                                                              .append("　　　")
                                                              .append(StringUtil.leftPadding(goki, " ", 4)).toString();
                        tableColumnData[ROW_1][COL_SETSUBI] = EventHistoryDispFormat.replaceFull(
                                                                                        dataBo.getSotNm2(), 15);
                    } else {

                        // 指定バイトで対応装置名称を改行
                        String[] arrTaiouSotNm = StringSplitter.split(taiouSotNm, 40);
                        // 設備・号器,資産管理会社を設定
                        tableColumnData[ROW_0][COL_SETSUBI] = new StringBuffer(
                                                                arrTaiouSotNm[0])
                                                               .append("　　　")
                        // CWK2-0111SI4 修正行
//                                                             .append(StringUtil.leftPadding(goki, "", 4)).toString();
                                                               .append(StringUtil.leftPadding(goki, " ", 4)).toString();
                        tableColumnData[ROW_1][COL_SETSUBI] = arrTaiouSotNm[1];
                    }

                    // 資産管理会社名称（混在）
                    if (dataBo.getSisnkaiNmSet() != null && !dataBo.getSisnkaiNmSet().equals("")) {
                        // 資産管理会社名称（混在）を取得
                        sisanKanKonNm = EventHistoryDispFormat.replaceFull(dataBo.getSisnkaiNmSet(), 30);
                        // CWK2-0083FC 修正開始
//                        // 資産管理会社名称（混在）が30バイト未満の場合
//                        if (sisanKanKonNm.getBytes().length <= 30) {
//                            tableColumnData[ROW_2][COL_SETSUBI] = sisanKanKonNm;
//                        } else {
//                            // 指定バイトで資産管理会社名称（混在）を改行
//                            String[] arrsisanKanKonNm = StringSplitter.split(sisanKanKonNm, 30);
//                            tableColumnData[ROW_2][COL_SETSUBI] = arrsisanKanKonNm[0];
//                            tableColumnData[ROW_3][COL_SETSUBI] = arrsisanKanKonNm[1];
//                        }
                        // 資産管理会社名称（混在）が40バイト未満の場合
                        if (sisanKanKonNm.getBytes().length <= 40) {
                            tableColumnData[ROW_2][COL_SETSUBI] = sisanKanKonNm;
                        } else {
                            // 指定バイトで資産管理会社名称（混在）を改行
                            String[] arrsisanKanKonNm = StringSplitter.split(sisanKanKonNm, 40);
                            tableColumnData[ROW_2][COL_SETSUBI] = arrsisanKanKonNm[0];
                            tableColumnData[ROW_3][COL_SETSUBI] = arrsisanKanKonNm[1];
                        }
                        // CWK2-0083FC 修正終了
                    }
                }
                break;
            // 操作「5」の場合
            case EventHistorySrchDataBO.L_CD_SOUSA:

                // エリア,県域,サービスセンタを設定
                tableColumnData[ROW_0][COL_EREA] = EventHistoryDispFormat.replaceFull(dataBo.getSitenNm(), 5);
                tableColumnData[ROW_1][COL_EREA] = EventHistoryDispFormat.replaceFull(dataBo.getEigyoNm(), 5);
                tableColumnData[ROW_2][COL_EREA] = EventHistoryDispFormat.replaceFull(dataBo.getScNm(), 10);

                // ビル,資産管理会社,フロアを設定
                tableColumnData[ROW_0][COL_BILL] = EventHistoryDispFormat.getDispBillLank(dataBo.getBillRid(),
                        dataBo.getBillTaNm(), dataBo.getBillNm(), dataBo.getBlrankNm(), 12);
                tableColumnData[ROW_1][COL_BILL] = EventHistoryDispFormat.replaceFull(dataBo.getSisnkaiNmBil(), 20);
                // CWK2-0083FC 修正開始
//                tableColumnData[ROW_2][COL_BILL] = EventHistoryDispFormat.replaceFull(
//                                        EventHistoryDispFormat.getViewNm(
//                                                dataBo.getFloorCd(), dataBo.getFloorTaNm(), dataBo.getFloorNm()), 5);
                tableColumnData[ROW_2][COL_BILL] = EventHistoryDispFormat.replaceFull(
                        EventHistoryDispFormat.getViewNm(
                                dataBo.getFloorCd(), dataBo.getFloorTaNm(), dataBo.getFloorNm()), 20);
                // CWK2-0083FC 修正終了

                // 設備・号器,資産管理会社を設定
                int len = 0;

                // CWK2-0040SI4 修正開始
//                StringBuffer setubi = null;
//
//                if (dataBo.getTaiouSotNm() != null) {
//                    len = dataBo.getTaiouSotNm().length();
//                }
//                if (len > 20) {
//                    setubi = new StringBuffer(
//                            StringUtil.rightPadding(
//                            EventHistoryDispFormat.replaceFull(EventHistoryDispFormat.getViewNm(
//                            dataBo.getSotiRid(), dataBo.getTaiouSotNm().substring(0, 20),
//                            dataBo.getSotNm1()), 20), " ", 40));
//                } else {
//                    setubi = new StringBuffer(
//                            StringUtil.rightPadding(
//                            EventHistoryDispFormat.replaceFull(EventHistoryDispFormat.getViewNm(
//                            dataBo.getSotiRid(), dataBo.getTaiouSotNm(), dataBo.getSotNm1()), 20), " ", 40));
//                }
//                if (dataBo.getSotiRid() != NullValueConstants.LONG_NULL && !(dataBo.getSotNm1().equals(STR_NULL))) {
//                    setubi.append("　　　").
//                        append(StringUtil.leftPadding(EventHistoryDispFormat.replaceInt(dataBo.getGoki()), " ", 4));
//                }
//
//                tableColumnData[ROW_0][COL_SETSUBI] = setubi.toString();
//
//                // 監視装置名称（個別）
//                // 対応装置名称だった場合
//                if (dataBo.getSotiRid() == NullValueConstants.LONG_NULL) {
//                    if (len > 20) {
//                        tableColumnData[ROW_1][COL_SETSUBI] = dataBo.getTaiouSotNm().substring(20, len);
//                    } else {
//                        tableColumnData[ROW_1][COL_SETSUBI] = null;
//                    }
//                } else {
//                    tableColumnData[ROW_1][COL_SETSUBI] = EventHistoryDispFormat.replaceFull(dataBo.getSotNm2(), 15);
//                }

                // バイト数を取得
                if (dataBo.getTaiouSotNm() != null) {
                    len = dataBo.getTaiouSotNm().getBytes().length;
                }

                // 設備
                StringBuffer setubi = null;
                // 号器を取得
                String goki = EventHistoryDispFormat.replaceInt(dataBo.getGoki());

                if (len <= 40) {
                    // 監視装置名称（共有）もしくは対応装置名称
                    setubi = new StringBuffer(StringUtil.rightPadding(
                            EventHistoryDispFormat.replaceFull(EventHistoryDispFormat.getViewNm(
                            dataBo.getSotiRid(), dataBo.getTaiouSotNm(), dataBo.getSotNm1()), 20), " ", 40));

                    // 号器を設定(監視装置名称（共有）もしくは対応装置名称の後ろ)
                    setubi.append("　　　").append(StringUtil.leftPadding(goki, " ", 4));
                    tableColumnData[ROW_0][COL_SETSUBI] = setubi.toString();

                    // 監視装置名称（個別）
                    setubi = new StringBuffer(StringUtil.rightPadding(
                            EventHistoryDispFormat.replaceFull(EventHistoryDispFormat.getViewNm(
                            dataBo.getSotiRid(), null, dataBo.getSotNm2()), 20), " ", 40));
                    tableColumnData[ROW_1][COL_SETSUBI] = setubi.toString();

                } else {
                    // 対応装置名称を40Byteで分割
                    String[] arrTaiouSotNm = null;
                    if (dataBo.getTaiouSotNm() != null) {
                        arrTaiouSotNm = StringSplitter.split(
                                EventHistoryDispFormat.replaceFull(dataBo.getTaiouSotNm(), 40), 40);
                    }

                    // 監視装置名称（共有）もしくは対応装置の前半40Byte
                    setubi = new StringBuffer(StringUtil.rightPadding(
                            EventHistoryDispFormat.replaceFull(EventHistoryDispFormat.getViewNm(
                            dataBo.getSotiRid(), arrTaiouSotNm[0], dataBo.getSotNm1()), 20), " ", 40));

                    // 号器を設定(監視装置名称（共有）もしくは対応装置名称の後ろ)
                    setubi.append("　　　").append(StringUtil.leftPadding(goki, " ", 4));
                    tableColumnData[ROW_0][COL_SETSUBI] = setubi.toString();

                    // 監視装置名称（個別）もしくは対応装置の後半40Byte
                    setubi = new StringBuffer(StringUtil.rightPadding(
                            EventHistoryDispFormat.replaceFull(EventHistoryDispFormat.getViewNm(
                            dataBo.getSotiRid(), arrTaiouSotNm[1], dataBo.getSotNm2()), 20), " ", 41));
                    tableColumnData[ROW_1][COL_SETSUBI] = setubi.toString();
                }
                // CWK2-0040SI4 修正終了

                // 設備資産管理会社
                sisanKanKonNm = EventHistoryDispFormat.getViewNm(
                                        dataBo.getSisnkaiSoRid(), dataBo.getSisnkaiTaNm(), dataBo.getSisnkaiNmSet());
                // 資産管理会社名称
                if (sisanKanKonNm != null && !sisanKanKonNm.equals("")) {
                    // CWK2-0083FC 修正開始
//                    // 資産管理会社名称（混在）を取得
//                    // 資産管理会社名称（混在）が30バイト未満の場合
//                    if (sisanKanKonNm.getBytes().length <= 30) {
//                        tableColumnData[ROW_2][COL_SETSUBI] = sisanKanKonNm;
//                    } else {
//                        // 指定バイトで資産管理会社名称（混在）を改行
//                        String[] arrsisanKanKonNm = StringSplitter.split(sisanKanKonNm, 30);
//                        tableColumnData[ROW_2][COL_SETSUBI] = arrsisanKanKonNm[0];
//                        tableColumnData[ROW_3][COL_SETSUBI] = arrsisanKanKonNm[1];
//                    }
                    // 資産管理会社名称（混在）が40バイト未満の場合
                    if (sisanKanKonNm.getBytes().length <= 40) {
                        tableColumnData[ROW_2][COL_SETSUBI] = sisanKanKonNm;
                    } else {
                        // 指定バイトで資産管理会社名称（混在）を改行
                        String[] arrsisanKanKonNm = StringSplitter.split(sisanKanKonNm, 40);
                        tableColumnData[ROW_2][COL_SETSUBI] = arrsisanKanKonNm[0];
                        tableColumnData[ROW_3][COL_SETSUBI] = arrsisanKanKonNm[1];
                    }
                // CWK2-0083FC 修正終了
                }
                break;
            // 連絡・情報配信「3」の場合
            case EventHistorySrchDataBO.L_CD_RENRAKU:

                // 自動/手動区分CDが手動「1」の場合
                if (dataBo.getAutoKbnCd() == AutoKbnCdConstants.MANUAL) {

                    // エリア,県域,サービスセンタを設定
                    tableColumnData[ROW_0][COL_EREA] = STR_NULL;
                    tableColumnData[ROW_1][COL_EREA] = STR_NULL;
                    tableColumnData[ROW_2][COL_EREA] = STR_NULL;

                    // ビル,資産管理会社,フロアを設定
                    tableColumnData[ROW_0][COL_BILL] = STR_NULL;
                    tableColumnData[ROW_1][COL_BILL] = STR_NULL;
                    tableColumnData[ROW_2][COL_BILL] = STR_NULL;

                    // 設備・号器,資産管理会社を設定
                    // CWK2-0040 SI4 修正行
//                    tableColumnData[ROW_0][COL_SETSUBI] = STR_NULL;
                    tableColumnData[ROW_0][COL_SETSUBI] = new StringBuffer(
                                                StringUtil.rightPadding(STR_NULL, " ", 40))
                                                .append("　　　")
                                                .append(StringUtil.leftPadding(STR_NULL_HALF, " ", 4)).toString();
                    tableColumnData[ROW_1][COL_SETSUBI] = STR_NULL;
                    break;
                }
            default:

                // エリア,県域,サービスセンタを設定
                tableColumnData[ROW_0][COL_EREA] = EventHistoryDispFormat.replaceFull(dataBo.getSitenNm(), 5);
                tableColumnData[ROW_1][COL_EREA] = EventHistoryDispFormat.replaceFull(dataBo.getEigyoNm(), 5);
                tableColumnData[ROW_2][COL_EREA] = EventHistoryDispFormat.replaceFull(dataBo.getScNm(), 10);

                // ビル,資産管理会社,フロアを設定
                tableColumnData[ROW_0][COL_BILL] = EventHistoryDispFormat.getDispBillNm(
                                                                    dataBo.getBlrankNm(), dataBo.getBillNm(), 12);
                tableColumnData[ROW_1][COL_BILL] = EventHistoryDispFormat.replaceFull(dataBo.getSisnkaiNmBil(), 20);
                tableColumnData[ROW_2][COL_BILL] = EventHistoryDispFormat.replaceFull(dataBo.getFloorNm(), 5);

                // CWK2-0040SI4 修正開始
                // 設備・号器,資産管理会社を設定
//                tableColumnData[ROW_0][COL_SETSUBI] = new StringBuffer(
//                                        StringUtil.rightPadding(EventHistoryDispFormat.replaceFull(
//                                               dataBo.getSotNm1(), 20), " ", 40))
//                                        .append("　　　")
//                                        .append(StringUtil.leftPadding(
//                                            EventHistoryDispFormat.replaceInt(
//                                                    dataBo.getGoki()), " ", 4)).toString();
//                tableColumnData[ROW_1][COL_SETSUBI] = EventHistoryDispFormat.replaceFull(dataBo.getSotNm2(), 15);

                // 診断情報でないもしくは、診断情報で親監視装置の場合
                if (dataBo.getEventMCd() != EventHistorySrchDataBO.M_CD_SINDAN
                       || (dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_SINDAN
                               && dataBo.getSotiId().equals(dataBo.getKoSotiId()))) {

                    tableColumnData[ROW_0][COL_SETSUBI] = new StringBuffer(
                                            StringUtil.rightPadding(EventHistoryDispFormat.replaceFull(
                                                   dataBo.getSotNm1(), 20), " ", 40))
                                            .append("　　　")
                                            .append(StringUtil.leftPadding(
                                                EventHistoryDispFormat.replaceInt(
                                                        dataBo.getGoki()), " ", 4)).toString();
                    tableColumnData[ROW_1][COL_SETSUBI] = EventHistoryDispFormat.replaceFull(dataBo.getSotNm2(), 15);
                } else {

                    tableColumnData[ROW_0][COL_SETSUBI] = new StringBuffer(
                                            StringUtil.rightPadding(EventHistoryDispFormat.replaceFull(
                                                   dataBo.getKoSotiNm1(), 20), " ", 40))
                                            .append("　　　")
                                            .append(StringUtil.leftPadding(
                                                EventHistoryDispFormat.replaceInt(
                                                        dataBo.getKoGoki()), " ", 4)).toString();
                    tableColumnData[ROW_1][COL_SETSUBI] = EventHistoryDispFormat.replaceFull(dataBo.getKoSotiNm2(), 15);
                }
                // CWK2-0040SI4 修正終了

                // CWK2-0083FC 修正開始
//                // 資産管理会社名称
//                if (dataBo.getSisnkaiNmSet() != null && !dataBo.getSisnkaiNmSet().equals("")) {
//                    // 資産管理会社名称（混在）を取得
//                    sisanKanKonNm = EventHistoryDispFormat.replaceFull(dataBo.getSisnkaiNmSet(), 30);
//                    // 資産管理会社名称（混在）が30バイト未満の場合
//                    if (sisanKanKonNm.getBytes().length <= 30) {
//                        tableColumnData[ROW_2][COL_SETSUBI] = sisanKanKonNm;
//                    } else {
//                        // 指定バイトで資産管理会社名称（混在）を改行
//                        String[] arrsisanKanKonNm = StringSplitter.split(sisanKanKonNm, 30);
//                        tableColumnData[ROW_2][COL_SETSUBI] = arrsisanKanKonNm[0];
//                        tableColumnData[ROW_3][COL_SETSUBI] = arrsisanKanKonNm[1];
//                    }
//                }
                // 資産管理会社名称
                tableColumnData[ROW_2][COL_SETSUBI] = EventHistoryDispFormat.replaceFull(dataBo.getSisnkaiNmSet(), 20);
                // CWK2-0083FC 修正終了
                break;
        }

        // イベント履歴大区分を判定
        switch (dataBo.getEventLCd()) {

            // 警報「1」の場合
            case EventHistorySrchDataBO.L_CD_KEIHO:

                // イベント履歴中区分が診断情報「5」の場合
                if (dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_SINDAN) {

                    // 警報種別,警報内容,対応区分,発生／復旧を設定
                    tableColumnData[ROW_0][COL_ALARM] = "診断情報";
                    tableColumnData[ROW_1][COL_ALARM] = STR_NULL;
                    tableColumnData[ROW_2][COL_ALARM] = STR_NULL;
                    tableColumnData[ROW_3][COL_ALARM] = STR_NULL;
                // イベント履歴中区分が試験情報（警報マスク履歴）「7」の場合
                } else if (dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_TESTMASK) {

                    // 警報種別,警報内容,対応区分,発生／復旧を設定
                    tableColumnData[ROW_0][COL_ALARM] = "試験情報";
                    tableColumnData[ROW_1][COL_ALARM] = STR_NULL;
                    tableColumnData[ROW_2][COL_ALARM] = STR_NULL;
                    tableColumnData[ROW_3][COL_ALARM] = STR_NULL;
                // 上記以外の場合
                } else {

                    // 警報種別,警報内容,対応区分,発生／復旧を設定
                    tableColumnData[ROW_0][COL_ALARM] = EventHistoryDispFormat.replaceFull(dataBo.getKeihousbtNm(), 10)
                                                        + EventHistoryDispFormat.getDispKyoyuFlg(dataBo.getKyoyuFlg());
                    tableColumnData[ROW_1][COL_ALARM] = EventHistoryDispFormat.replaceFull(dataBo.getKeihouNm(), 5);
                    tableColumnData[ROW_2][COL_ALARM] = EventHistoryDispFormat.replaceFull(
                                                                                        dataBo.getTaioubunruiNm(), 15);
                    tableColumnData[ROW_3][COL_ALARM] = EventHistoryDispFormat.replaceFlg(dataBo.getHeHuFlg(),
                            EventHistoryDispFormat.getConstValue(HE_HU_FLG_STR,
                                EventHistoryDispFormat.replaceZero(dataBo.getHeHuFlg())), 2);
                }
                break;
            // 対応「2」の場合
            case EventHistorySrchDataBO.L_CD_TAIOU:

                // イベント履歴中区分がアラーム通知「10」の場合
                if (dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_ALARM) {

                    // 警報種別,警報内容,対応区分,発生／復旧を設定
                    // CWK2-0030MA 修正開始
//                    tableColumnData[ROW_0][COL_ALARM] = STR_NULL;
//                    tableColumnData[ROW_1][COL_ALARM] = STR_NULL;
//                    tableColumnData[ROW_2][COL_ALARM] = STR_NULL;
//                    tableColumnData[ROW_3][COL_ALARM] = STR_NULL;
                    tableColumnData[ROW_0][COL_ALARM] = new StringBuffer(
                            EventHistoryDispFormat.replaceFull(dataBo.getKeihousbtNm(), 10)).append(
                                    EventHistoryDispFormat.getDispKyoyuFlg(dataBo.getKyoyuFlg())).toString();
                    tableColumnData[ROW_1][COL_ALARM] = EventHistoryDispFormat.replaceFull(dataBo.getKeihouNm(), 5);
                    tableColumnData[ROW_2][COL_ALARM] =
                        EventHistoryDispFormat.replaceFull(dataBo.getTaioubunruiNm(), 15);
                    tableColumnData[ROW_3][COL_ALARM] = EventHistoryDispFormat.replaceFlg(
                            dataBo.getHeHuFlg(), EventHistoryDispFormat.getConstValue(HE_HU_FLG_STR,
                                    EventHistoryDispFormat.replaceZero(dataBo.getHeHuFlg())), 2);
                    // CWK2-0030MA 修正修了
                // 上記以外の場合
                } else {

                    // 警報種別,警報内容,対応区分を設定
                    tableColumnData[ROW_0][COL_ALARM] = new StringBuffer(
                                    EventHistoryDispFormat.replaceFull(dataBo.getKeihousbtNm(), 10))
                                    .append(EventHistoryDispFormat.getDispKyoyuFlg(dataBo.getKyoyuFlg())).toString();
                    tableColumnData[ROW_1][COL_ALARM] = EventHistoryDispFormat.replaceFull(dataBo.getKeihouNm(), 5);
                    tableColumnData[ROW_2][COL_ALARM] = EventHistoryDispFormat.replaceFull(
                                                                                        dataBo.getTaioubunruiNm(), 15);
                    // イベント履歴中区分が対応履歴情報「9」の場合
                    if (dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_RIREKI) {

                        // 発生／復旧を設定
                        tableColumnData[ROW_3][COL_ALARM] = EventHistoryDispFormat.replaceFlg(dataBo.getHeHuFlg(),
                                EventHistoryDispFormat.getConstValue(HE_HU_FLG_STR,
                                    EventHistoryDispFormat.replaceZero(dataBo.getHeHuFlg())), 2);
                    // 上記以外の場合
                    } else {

                        // 発生／復旧を設定
                        tableColumnData[ROW_3][COL_ALARM] = STR_NULL;
                    }
                }
                break;
            // 遠隔制御「4」の場合
            case EventHistorySrchDataBO.L_CD_ENKAKU:
            // 警報試験「6」の場合
            case EventHistorySrchDataBO.L_CD_KEIHOSIKEN:

                // 警報種別,警報内容,対応区分,発生／復旧を設定
                tableColumnData[ROW_0][COL_ALARM] = STR_NULL;
                tableColumnData[ROW_1][COL_ALARM] = STR_NULL;
                tableColumnData[ROW_2][COL_ALARM] = STR_NULL;
                tableColumnData[ROW_3][COL_ALARM] = STR_NULL;
                break;
            // 連絡・情報配信「3」の場合
            case EventHistorySrchDataBO.L_CD_RENRAKU:

                // 自動/手動区分CDが手動「1」の場合
                if (dataBo.getAutoKbnCd() == AutoKbnCdConstants.MANUAL) {

                    // 警報種別,警報内容,対応区分,発生／復旧を設定
                    tableColumnData[ROW_0][COL_ALARM] = STR_NULL;
                    tableColumnData[ROW_1][COL_ALARM] = STR_NULL;
                    tableColumnData[ROW_2][COL_ALARM] = STR_NULL;
                    tableColumnData[ROW_3][COL_ALARM] = STR_NULL;
                } else if (dataBo.getAutoKbnCd() == AutoKbnCdConstants.AUTOMATIC) {

                    // 警報種別,警報内容,対応区分,発生／復旧を設定
                    tableColumnData[ROW_0][COL_ALARM] = new StringBuffer(
                            EventHistoryDispFormat.replaceFull(dataBo.getKeihousbtNm(), 10))
                            .append(EventHistoryDispFormat.getDispKyoyuFlg(dataBo.getKyoyuFlg())).toString();
                    tableColumnData[ROW_1][COL_ALARM] = EventHistoryDispFormat.replaceFull(dataBo.getKeihouNm(), 5);
                    tableColumnData[ROW_2][COL_ALARM] = EventHistoryDispFormat.replaceFull(
                                                                                        dataBo.getTaioubunruiNm(), 15);
                    tableColumnData[ROW_3][COL_ALARM] = EventHistoryDispFormat.replaceFlg(dataBo.getHeHuFlg(),
                            EventHistoryDispFormat.getConstValue(HE_HU_FLG_STR,
                                EventHistoryDispFormat.replaceZero(dataBo.getHeHuFlg())), 2);
                }
                break;
            // 操作「5」の場合
            case EventHistorySrchDataBO.L_CD_SOUSA:

                // 警報種別,警報内容,対応区分,発生／復旧を設定
                tableColumnData[ROW_0][COL_ALARM] = new StringBuffer(
                        EventHistoryDispFormat.replaceFull(dataBo.getKeihousbtNm(), 10))
                        .append(EventHistoryDispFormat.getDispKyoyuFlg(dataBo.getKyoyuFlg())).toString();
                tableColumnData[ROW_1][COL_ALARM] = EventHistoryDispFormat.replaceFull(dataBo.getKeihouNm(), 5);
                tableColumnData[ROW_2][COL_ALARM] = EventHistoryDispFormat.replaceFull(dataBo.getTaioubunruiNm(), 15);
                tableColumnData[ROW_3][COL_ALARM] = EventHistoryDispFormat.replaceFlg(dataBo.getHeHuFlg(),
                        EventHistoryDispFormat.getConstValue(HE_HU_FLG_STR,
                            EventHistoryDispFormat.replaceZero(dataBo.getHeHuFlg())), 2);
                break;
            default:

                break;
        }

        // イベント種別を設定
        for (int i = 0; i < altEventNaiyo.size(); i++) {
            tableColumnData[i][COL_EVENT_NAIYO] = altEventNaiyo.get(i).toString();
        }

        // 関連ファイルリストがある場合
        if (dataBo.getRelatedFileList() != null && dataBo.getRelatedFileList().size() > 0) {

            // 関連ファイルに「●（全角丸印）」を設定
            tableColumnData[ROW_0][COL_RELATED_FILE] = RELATED_FILE_STR;
        } else {

            // 関連ファイルに「－（全角マイナス）」を設定
            tableColumnData[ROW_0][COL_RELATED_FILE] = STR_NULL;
        }

        // イベント履歴大区分を判定
        switch (dataBo.getEventLCd()) {

            // 警報「1」の場合
            case EventHistorySrchDataBO.L_CD_KEIHO:

                // 端末種別,ＩＰアドレスを設定
                tableColumnData[ROW_0][COL_TERM_SBT] = STR_NULL;
                tableColumnData[ROW_1][COL_TERM_SBT] = STR_NULL;

                // 会社,部署,担当者を設定
                tableColumnData[ROW_0][COL_KAISYA] = STR_NULL;
                tableColumnData[ROW_1][COL_KAISYA] = STR_NULL;
                tableColumnData[ROW_2][COL_KAISYA] = STR_NULL;
                break;
            // 対応「2」の場合
            case EventHistorySrchDataBO.L_CD_TAIOU:

                // イベント履歴中区分がアラーム通知「10」の場合
                if (dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_ALARM) {

                    // CWK2-0030MA 修正開始
//                    // 端末種別,ＩＰアドレスを設定
//                    tableColumnData[ROW_0][COL_TERM_SBT] = STR_NULL;
//                    tableColumnData[ROW_1][COL_TERM_SBT] = EventHistoryDispFormat.replaceHalf(
//                                                                                    dataBo.getIpAddress(), 19);
//
//                    // 会社,部署,担当者を設定
//                    tableColumnData[ROW_0][COL_KAISYA] = STR_NULL;
//                    tableColumnData[ROW_1][COL_KAISYA] = STR_NULL;
//                    tableColumnData[ROW_2][COL_KAISYA] = "システム自動";
                    // 端末種別,ＩＰアドレスを設定
                    tableColumnData[ROW_0][COL_TERM_SBT] =
                        EventHistoryDispFormat.replaceFull(dataBo.getKtermSbtNm(), 10);
                    tableColumnData[ROW_1][COL_TERM_SBT] =
                        EventHistoryDispFormat.replaceHalf(dataBo.getIpAddress(), 19);

                    // 会社,部署,担当者を設定
                    tableColumnData[ROW_0][COL_KAISYA] = EventHistoryDispFormat.replaceFull(dataBo.getKaisyaNm(), 20);
                    tableColumnData[ROW_1][COL_KAISYA] = EventHistoryDispFormat.replaceFull(dataBo.getBusyoNm(), 30);
                    tableColumnData[ROW_2][COL_KAISYA] = EventHistoryDispFormat.replaceFull(dataBo.getTantosyaNm(), 15);
                    // CWK2-0030MA 修正修了
                // 上記以外の場合
                } else {

                    // 端末種別,ＩＰアドレスを設定
                    tableColumnData[ROW_0][COL_TERM_SBT] = STR_NULL;
                    tableColumnData[ROW_1][COL_TERM_SBT] = STR_NULL;

                    // 会社,部署,担当者を設定
                    tableColumnData[ROW_0][COL_KAISYA] = EventHistoryDispFormat.replaceFull(dataBo.getKaisyaNm(), 20);
                    tableColumnData[ROW_1][COL_KAISYA] = EventHistoryDispFormat.replaceFull(dataBo.getBusyoNm(), 30);
                    tableColumnData[ROW_2][COL_KAISYA] = EventHistoryDispFormat.replaceFull(dataBo.getTantosyaNm(), 15);
                }
                break;
            // CWK2-0025MA 追加開始
            // 連絡・情報配信「3」の場合
            case EventHistorySrchDataBO.L_CD_RENRAKU:

                // 端末種別,ＩＰアドレスを設定
                tableColumnData[ROW_0][COL_TERM_SBT] = EventHistoryDispFormat.replaceFull(dataBo.getKtermSbtNm(), 10);
                tableColumnData[ROW_1][COL_TERM_SBT] = EventHistoryDispFormat.replaceHalf(dataBo.getIpAddress(), 19);

                // 会社,部署,担当者を設定
                tableColumnData[ROW_0][COL_KAISYA] = EventHistoryDispFormat.replaceFull(dataBo.getTaiouCompNm(), 20);
                tableColumnData[ROW_1][COL_KAISYA] = EventHistoryDispFormat.replaceFull(dataBo.getTaiouBumnNm(), 30);
                tableColumnData[ROW_2][COL_KAISYA] = EventHistoryDispFormat.replaceFull(dataBo.getTaiouNm(), 15);
                break;
            // CWK2-0025MA 追加終了
            default:

                // 端末種別,ＩＰアドレスを設定
                tableColumnData[ROW_0][COL_TERM_SBT] = EventHistoryDispFormat.replaceFull(dataBo.getKtermSbtNm(), 10);
                tableColumnData[ROW_1][COL_TERM_SBT] = EventHistoryDispFormat.replaceHalf(dataBo.getIpAddress(), 19);

                // 会社,部署,担当者を設定
                tableColumnData[ROW_0][COL_KAISYA] = EventHistoryDispFormat.replaceFull(dataBo.getKaisyaNm(), 20);
                tableColumnData[ROW_1][COL_KAISYA] = EventHistoryDispFormat.replaceFull(dataBo.getBusyoNm(), 30);
                tableColumnData[ROW_2][COL_KAISYA] = EventHistoryDispFormat.replaceFull(dataBo.getTantosyaNm(), 15);
                break;
        }

        return tableColumnData;
    }

    /**
     * <p>[概 要] 操作履歴項目のイベント種別を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataBo 操作履歴項目を格納したBO
     * @return イベント種別の配列
     */
    public List getEventHistoryEventNaiyo(EventHistorySrchDataBO dataBo) {
        // イベント種別格納用です。
        List alEventNaiyo = new ArrayList();
        // 表示内容格納用です。
        StringBuffer strbNaiyo = new StringBuffer();

        // イベント種別を取得します。
        String setMessageNyu = EventHistoryDispFormat.replaceFull(dataBo.getEventNaiyo(), 250);
        // 警報確認の場合は「警報確認」を表示します。
        if (dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_KAKUNIN) {
            setMessageNyu = "警報確認";
        }
        String[] strArray = StringSplitter.split(setMessageNyu, MAX_ROW_STR_LEN, "\n\r");

        // イベント種別を設定します。
        for (int i = 0; i < strArray.length; i++) {
            strbNaiyo.delete(0, strbNaiyo.length());
            strbNaiyo.append("操作内容：");
            strbNaiyo.append(strArray[i]);
            // イベント種別に設定します。
            alEventNaiyo.add(strbNaiyo.toString());
        }

        // イベント種別を返します
        return alEventNaiyo;
    }

    /**
     * <p>[概 要] 警報履歴項目のイベント種別を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataBo 警報履歴項目を格納したBO
     * @param strVal 共通処理で取得した計測情報
     * @return イベント種別の配列
     */
    public List getAlarmHistoryEventNaiyo(EventHistorySrchDataBO dataBo, List strVal) {

        // イベント種別格納用です。
        List alEventNaiyo = new ArrayList();
        // 表示内容格納用です。
        StringBuffer strbNaiyo = new StringBuffer();

        // 計測情報の設定
        if (strVal != null && strVal.size() > 0) {
            alEventNaiyo.addAll(strVal);
        }

        if ((dataBo.getEventMCd() != EventHistorySrchDataBO.M_CD_TESTMASK)
                && (dataBo.getEventMCd() != EventHistorySrchDataBO.M_CD_SINDAN)) {
            // Ｍ系・簡易ＲＥ識別フラグを設定します。
            strbNaiyo.append("Ｍ／Ｂ").append(SEPARATOR_HEADER);
            if (dataBo.getMbFlg() == MbFlgConstants.BKUPRE) {
                strbNaiyo.append("Ｂ系");
            } else if (dataBo.getMbFlg() == MbFlgConstants.M) {
                strbNaiyo.append("Ｍ系");
            } else {
                strbNaiyo.append(STR_NULL);
            }
            // イベント種別に設定します。
            alEventNaiyo.add(strbNaiyo.toString());
            strbNaiyo.delete(0, strbNaiyo.length());
        }

        // ＲＥ試験、設備試験を設定します。
        strbNaiyo.append("ＲＥ状態").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFlg(dataBo.getResikenFlg(),
                EventHistoryDispFormat.getConstValue(SIKEN_FLG_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getResikenFlg())), 3));
        strbNaiyo.append(SEPARATOR_CONENT);
        strbNaiyo.append("設備試験").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFlg(dataBo.getSikenFlg(),
                EventHistoryDispFormat.getConstValue(SIKEN_FLG_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getSikenFlg())), 3));
        // イベント種別に設定します。
        alEventNaiyo.add(strbNaiyo.toString());

        strbNaiyo.delete(0, strbNaiyo.length());

        // 遠隔試験、設備新設を設定します。
        strbNaiyo.append("設備新設").append(SEPARATOR_HEADER);
        // CWK2-0141FC 修正開始
//        strbNaiyo.append(EventHistoryDispFormat.replaceFlg(dataBo.getSinsetuFlg(),
//                EventHistoryDispFormat.getConstValue(SONZAI_STR,
//                    EventHistoryDispFormat.replaceZero(dataBo.getSinsetuFlg())), 3));
        strbNaiyo.append(EventHistoryDispFormat.replaceFlg(dataBo.getSinsetuFlg(),
                EventHistoryDispFormat.getConstValue(SHINSETSU_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getSinsetuFlg())), 3));
        // CWK2-0141FC 修正終了
        strbNaiyo.append(SEPARATOR_CONENT);
        strbNaiyo.append("遠隔試験").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFlg(dataBo.getEnsikenFlg(),
                EventHistoryDispFormat.getConstValue(SIKEN_FLG_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getEnsikenFlg())), 3));
        // イベント種別に設定します。
        alEventNaiyo.add(strbNaiyo.toString());

        strbNaiyo.delete(0, strbNaiyo.length());
        // 警報マスク設定、警報マスクを設定します。
        strbNaiyo.append("警報マスク").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFlg(dataBo.getKeihoMskFlg(),
                EventHistoryDispFormat.getConstValue(KEIHO_MASK_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getKeihoMskFlg())), 3));
        strbNaiyo.append(SEPARATOR_CONENT);
        strbNaiyo.append("警報マスク中").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFlg(dataBo.getKeihoMskcFlg(),
                EventHistoryDispFormat.getConstValue(MASK_FLG_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getKeihoMskcFlg())), 3));
        // イベント種別に設定します。
        alEventNaiyo.add(strbNaiyo.toString());

        strbNaiyo.delete(0, strbNaiyo.length());
        // 停電マスク設定、停電マスクを設定します。
        strbNaiyo.append("停電マスク").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFlg(dataBo.getTidenmskFlg(),
                EventHistoryDispFormat.getConstValue(TIDEN_MASK_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getTidenmskFlg())), 3));
        strbNaiyo.append(SEPARATOR_CONENT);
        strbNaiyo.append("停電マスク中").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFlg(dataBo.getTidenmskcFlg(),
                EventHistoryDispFormat.getConstValue(TIDEN_MASK_FLG_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getTidenmskcFlg())), 3));
        // イベント種別に設定します。
        alEventNaiyo.add(strbNaiyo.toString());

        strbNaiyo.delete(0, strbNaiyo.length());
        // 放電中マスク、通信異常マスクを設定します。
        strbNaiyo.append("放電中マスク").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFlg(dataBo.getHoudenFlg(),
                EventHistoryDispFormat.getConstValue(HOUDEN_MASK_FLG_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getHoudenFlg())), 3));
        strbNaiyo.append(SEPARATOR_CONENT);
        strbNaiyo.append("通信異常マスク").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFlg(dataBo.getTushincFlg(),
                EventHistoryDispFormat.getConstValue(MASK_FLG_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getTushincFlg())), 3));
        // イベント種別に設定します。
        alEventNaiyo.add(strbNaiyo.toString());

        strbNaiyo.delete(0, strbNaiyo.length());
        // Ｂ系マスク、停電原因を設定します。
        strbNaiyo.append("Ｂ系マスク").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFlg(dataBo.getBkeiFlg(),
                EventHistoryDispFormat.getConstValue(MASK_FLG_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getBkeiFlg())), 3));
        strbNaiyo.append(SEPARATOR_CONENT);
        strbNaiyo.append("停電原因").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFull(dataBo.getTidenGein(), 10));
        // イベント種別に設定します。
        alEventNaiyo.add(strbNaiyo.toString());

        strbNaiyo.delete(0, strbNaiyo.length());
        // 警報画面表示日時を設定します。
        strbNaiyo.append("警報画面表示日時").append(SEPARATOR_HEADER);
        // CWK2-0250PT2 修正開始
//        strbNaiyo.append(EventHistoryDispFormat.getDateFormat(dataBo.getYokukaiMdt()));
        if ((dataBo.getKeihousbtCd() == KeihouSbtCdConstants.COMM_TROUBLE
                && dataBo.getKeihoSistCd() == KeihoSistCdConstants.BIZ_RGLT)
                || dataBo.getKeihousbtCd() == KeihouSbtCdConstants.DT
                || dataBo.getKeihousbtCd() == KeihouSbtCdConstants.US
                || dataBo.getKeihousbtCd() == KeihouSbtCdConstants.RE_TESTING) {
            strbNaiyo.append(STR_NULL_HALF);
        } else {
            strbNaiyo.append(EventHistoryDispFormat.getDateFormat(dataBo.getYokukaiMdt()));
        }
        // CWK2-0250PT2 修正終了
        // イベント種別に設定します。
        alEventNaiyo.add(strbNaiyo.toString());

        // 警報確認項目を表示します。
        if (dataBo.getAlarmConfirmInfoList() != null && dataBo.getAlarmConfirmInfoList().size() > 0) {
            setAlarmConfirmInfoList(dataBo, alEventNaiyo);
        }

        // イベント種別を返します
        return alEventNaiyo;
    }

    /**
     * <p>[概 要] 警報履歴項目の警報確認情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataBo 警報履歴項目を格納したBO
     * @param alEventNaiyo イベント種別のリスト
     */
    public void setAlarmConfirmInfoList(EventHistorySrchDataBO dataBo, List alEventNaiyo) {
        // 表示内容格納用です。
        StringBuffer strbNaiyo = new StringBuffer();
        // 確認インデックスです。
        int alarmConfCount = 1;

        Iterator itrAlarmConf = dataBo.getAlarmConfirmInfoList().iterator();
        while (itrAlarmConf.hasNext()) {
            EventAlarmConfirmInfoGetBO alarmConfBo = (EventAlarmConfirmInfoGetBO)itrAlarmConf.next();

            String alarmCount = null;
            if (alarmConfCount == 1) {
                alarmCount = "１";
            } else if (alarmConfCount == 2) {
                alarmCount = "２";
            } else if (alarmConfCount == 3) {
                alarmCount = "３";
            } else if (alarmConfCount == 4) {
                alarmCount = "４";
            } else if (alarmConfCount == 5) {
                alarmCount = "５";
            } else {
                return;
            }

            strbNaiyo.delete(0, strbNaiyo.length());
            // 警報確認日時、警報確認端末名称を設定します。
            strbNaiyo.append("警報確認").append(alarmCount).append("確認日時").append(SEPARATOR_HEADER);
            strbNaiyo.append(EventHistoryDispFormat.getDateFormat(alarmConfBo.getKakuninMdt()));
            strbNaiyo.append(SEPARATOR_CONENT);
            // CWK2-0082PT2 修正開始
//            strbNaiyo.append("警報確認").append(alarmCount).append("警報確認端末").append(SEPARATOR_HEADER);
//            strbNaiyo.append(EventHistoryDispFormat.replaceFullHyphen(alarmConfBo.getTermNm()));
            strbNaiyo.append("警報確認").append(alarmCount).append("警報確認端末種別").append(SEPARATOR_HEADER);
            strbNaiyo.append(EventHistoryDispFormat.replaceFullHyphen(alarmConfBo.getUserKbnNm()));
            // CWK2-0082PT2 修正終了
            // イベント種別に設定します。
            alEventNaiyo.add(strbNaiyo.toString());

            strbNaiyo.delete(0, strbNaiyo.length());
            // IPアドレス、警報確認会社を設定します。
            strbNaiyo.append("警報確認").append(alarmCount).append("IPアドレス").append(SEPARATOR_HEADER);
            strbNaiyo.append(EventHistoryDispFormat.replaceFull(alarmConfBo.getIpAddress(), 19));
            strbNaiyo.append(SEPARATOR_CONENT);
            strbNaiyo.append("警報確認").append(alarmCount).append("警報確認会社").append(SEPARATOR_HEADER);
            strbNaiyo.append(EventHistoryDispFormat.replaceFull(alarmConfBo.getKakuCompNm(), 30));
            // イベント種別に設定します。
            alEventNaiyo.add(strbNaiyo.toString());

            strbNaiyo.delete(0, strbNaiyo.length());
            // 警報確認部署、警報確認担当者を設定します。
            strbNaiyo.append("警報確認").append(alarmCount).append("警報確認部署").append(SEPARATOR_HEADER);
            strbNaiyo.append(EventHistoryDispFormat.replaceFull(alarmConfBo.getKakuBumnNm(), 30));
            strbNaiyo.append(SEPARATOR_CONENT);
            strbNaiyo.append("警報確認").append(alarmCount).append("警報確認担当者").append(SEPARATOR_HEADER);
            // CWK2-0082PT2 修正行
//            strbNaiyo.append(EventHistoryDispFormat.replaceFull(alarmConfBo.getKakuBumnNm(), 20));
            strbNaiyo.append(EventHistoryDispFormat.replaceFull(alarmConfBo.getKakuninNm(), 20));
            // イベント種別に設定します。
            alEventNaiyo.add(strbNaiyo.toString());

            alarmConfCount++;
        }
    }

    /**
     * <p>[概 要] 診断情報項目のイベント種別を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0040SI4 対応により削除。</p>
     * @param dataBo 警報履歴項目を格納したBO
     * @return イベント種別の配列
     */
//    public List getAlarmHistoryDIEventNaiyo(EventHistorySrchDataBO dataBo) {
//
//        // イベント種別格納用です。
//        List alEventNaiyo = new ArrayList();
//
//        // 診断情報情報がない場合
//        if (dataBo.getSindan1() == null || StringUtil.rtrim(dataBo.getSindan1()).equals("")) {
//            alEventNaiyo.add(STR_NULL);
//        } else {
//            String[] strArray = StringSplitter.split(dataBo.getSindan1(), MAX_ROW_STR_LEN, "\n\r");
//
//            for (int i = 0; i < strArray.length; i++) {
//                // イベント種別に診断情報リストを設定
//                alEventNaiyo.add(strArray[i]);
//            }
//        }
//        // イベント種別を返却
//        return alEventNaiyo;
//    }

    /**
     * <p>[概 要] 警報履歴項目(試験情報)のイベント種別を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataBo 警報履歴項目を格納したBO
     * @return イベント種別の配列
     */
    public List getAlarmHistoryDTEventNaiyo(EventHistorySrchDataBO dataBo) {

        List altEventNaiyo = null;

        // 状態区分CDが設定日時「0」の場合
        if (dataBo.getJyotaiKbnCd() == JyotaiKbnCdConstants.SETUP) {

            altEventNaiyo = new ArrayList();
            altEventNaiyo.add("警報マスク開始");
        // 上記以外の場合(状態区分CDが解除日時「1」の場合)
        } else if (dataBo.getJyotaiKbnCd() == JyotaiKbnCdConstants.CANCEL) {
            altEventNaiyo = new ArrayList();
            altEventNaiyo.add("警報マスク終了");
        }

        // イベント種別を返却
        return altEventNaiyo;
    }

    /**
     * <p>[概 要] 対応基本項目のイベント種別を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataBo 対応基本項目を格納したBO
     * @return イベント種別の配列
     */
    public List getSupportBasicEventNaiyo(EventHistorySrchDataBO dataBo) {
        // イベント種別格納用です。
        List alEventNaiyo = new ArrayList();
        // 表示内容格納用です。
        StringBuffer strbNaiyo = new StringBuffer();

        // 対応番号、対応状態を設定します。
        strbNaiyo.append("対応番号").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFull(dataBo.getTaiouNo(), 11));
        strbNaiyo.append(SEPARATOR_CONENT);
        strbNaiyo.append("対応状態").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFull(dataBo.getTaiouJyoutaiNm(), 5));
        // イベント種別に設定します。
        alEventNaiyo.add(strbNaiyo.toString());

        strbNaiyo.delete(0, strbNaiyo.length());
        // ＳＣ引継、対応優先度を設定します。
        strbNaiyo.append("ＳＣ引継").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFlg(dataBo.getScHikitugiFlg(),
                EventHistoryDispFormat.getConstValue(SC_HIKITUGI_FLG_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getScHikitugiFlg())), 1));
        strbNaiyo.append(SEPARATOR_CONENT);
        strbNaiyo.append("対応優先度").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFull(dataBo.getTaiouYusenNm(), 5));
        // イベント種別に設定します。
        alEventNaiyo.add(strbNaiyo.toString());

        strbNaiyo.delete(0, strbNaiyo.length());
        // 情報区分、情報種別を設定します。
        strbNaiyo.append("情報区分").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFull(dataBo.getJohokbnNm(), 10));
        strbNaiyo.append(SEPARATOR_CONENT);
        strbNaiyo.append("情報種別").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFull(dataBo.getJohosbtNm(), 5));
        // イベント種別に設定します。
        alEventNaiyo.add(strbNaiyo.toString());

        strbNaiyo.delete(0, strbNaiyo.length());
        // 発生日時、復旧日時を設定します。
        strbNaiyo.append("発生日時").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.getHatuDate(dataBo.getHatuDt(), dataBo.getKeihodtHaSbt()));
        strbNaiyo.append(SEPARATOR_CONENT);
        strbNaiyo.append("復旧日時").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.getHukuDate(dataBo.getHukuDt(), dataBo.getKeihodtFuSbt()));
        // イベント種別に設定します。
        alEventNaiyo.add(strbNaiyo.toString());

        strbNaiyo.delete(0, strbNaiyo.length());
        // ０報連絡、電力会社連絡を設定します。
        strbNaiyo.append("０報連絡").append(SEPARATOR_HEADER);
        // ０報･終報連絡必要数
        if (dataBo.getZerohouSu() == 0) {
            strbNaiyo.append(ZEROHOUSU_ENP);
        } else {

            // ０報連絡の文字列を設定します。
            StringBuffer sbfZerohou = new StringBuffer();
                sbfZerohou.append(EventHistoryDispFormat.replaceInt(dataBo.getZerohouE())).append("/")
                .append(EventHistoryDispFormat.replaceInt(dataBo.getZerohouSu()))
                .append(" ")
                .append(EventHistoryDispFormat.replaceFull(dataBo.getZerohouNm(), 5));

            strbNaiyo.append(sbfZerohou);
        }
        strbNaiyo.append(SEPARATOR_CONENT);
        strbNaiyo.append("電力会社連絡").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFull(dataBo.getRenDenNm(), 5));
        // イベント種別に設定します。
        alEventNaiyo.add(strbNaiyo.toString());

        strbNaiyo.delete(0, strbNaiyo.length());
        // 駆付け要請、駆付けを設定します。
        strbNaiyo.append("駆付け要請").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFull(dataBo.getKaketukeReNm(), 5));
        strbNaiyo.append(SEPARATOR_CONENT);
        strbNaiyo.append("駆付け").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFull(dataBo.getKaketukeNm(), 5));
        // イベント種別に設定します。
        alEventNaiyo.add(strbNaiyo.toString());

        strbNaiyo.delete(0, strbNaiyo.length());
        // 修理・措置、終報連絡を設定します。
        strbNaiyo.append("修理・措置").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFull(dataBo.getSyuuriNm(), 6));
        strbNaiyo.append(SEPARATOR_CONENT);

        strbNaiyo.append("終報連絡").append(SEPARATOR_HEADER);
        // ０報･終報連絡必要数
        if (dataBo.getZerohouSu() == 0) {

            strbNaiyo.append(ZEROHOUSU_ENP);
        } else {

            // 終報連絡の文字列を設定します。
            StringBuffer sbfRenEnd = new StringBuffer();
                sbfRenEnd.append(EventHistoryDispFormat.replaceInt(dataBo.getRenEndE())).append("/")
                               .append(EventHistoryDispFormat.replaceInt(dataBo.getZerohouSu()))
                               .append(" ")
                               .append(EventHistoryDispFormat.replaceFull(dataBo.getRenEndNm(), 5));

            strbNaiyo.append(sbfRenEnd);
        }
        // イベント種別に設定します。
        alEventNaiyo.add(strbNaiyo.toString());

        strbNaiyo.delete(0, strbNaiyo.length());
        // 最終検査を設定します。
        strbNaiyo.append("最終検査").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFull(dataBo.getEknsaNm(), 5));
        // イベント種別に設定します。
        alEventNaiyo.add(strbNaiyo.toString());

        // 記事を取得します。
        StringBuffer setMessageNyu = new StringBuffer("記事")
                .append(SEPARATOR_HEADER).append(EventHistoryDispFormat.replaceFull(dataBo.getKiji400(), 200));
        String[] strArray = StringSplitter.split(setMessageNyu.toString(), MAX_ROW_STR_LEN, "\n\r");
        // 記事を設定します。
        for (int i = 0; i < strArray.length; i++) {
            // イベント種別に設定します。
            alEventNaiyo.add(strArray[i].toString());
        }

        strbNaiyo.delete(0, strbNaiyo.length());
        // 停電原因、集計区分を設定します。
        strbNaiyo.append("停電原因").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFull(dataBo.getTidenGein(), 10));
        strbNaiyo.append(SEPARATOR_CONENT);
        strbNaiyo.append("集計区分").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFull(dataBo.getSyukeiKbn(), 10));
        // イベント種別に設定します。
        alEventNaiyo.add(strbNaiyo.toString());

        strbNaiyo.delete(0, strbNaiyo.length());
        // メーカ公開、集計区分を設定します。
        strbNaiyo.append("メーカ公開").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFlg(dataBo.getJohosbtFlg(),
                EventHistoryDispFormat.getConstValue(SONZAI_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getJohosbtFlg())), 2));
        strbNaiyo.append(SEPARATOR_CONENT);
        strbNaiyo.append("ＦＤＣ").append(SEPARATOR_HEADER);

        if (dataBo.getTcardUmList() == null || dataBo.getTcardUmList().size() <= 0) {
            strbNaiyo.append(STR_NULL);
            // イベント種別に設定します。
            alEventNaiyo.add(strbNaiyo.toString());
        } else {
            // カード番号格納用です。
            String cardNum = null;
            int index = 3;
            Iterator itr = dataBo.getTcardUmList().iterator();
            while (itr.hasNext()) {
                cardNum = (String)itr.next();
                strbNaiyo.append(EventHistoryDispFormat.replaceFull(cardNum, 11));
                // １行の大きさを超えた場合です。
                if (index % 7 == 0 || !itr.hasNext()) {
                    // イベント種別に設定します。
                    alEventNaiyo.add(strbNaiyo.toString());
                    strbNaiyo.delete(0, strbNaiyo.length());
                } else {
                    // セパレータをセットします。
                    strbNaiyo.append(SEPARATOR_CONENT);
                }
                index++;
            }
        }

        strbNaiyo.delete(0, strbNaiyo.length());
        // 対応発行日時、対応発行会社を設定します。
        strbNaiyo.append("対応発行日時").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.getDateFormat(dataBo.getTaiouHakkouMdt()));
        strbNaiyo.append(SEPARATOR_CONENT);
        strbNaiyo.append("対応発行会社").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFull(dataBo.getTaiouHakkouKnm(), 20));
        // イベント種別に設定します。
        alEventNaiyo.add(strbNaiyo.toString());

        strbNaiyo.delete(0, strbNaiyo.length());
        // 対応発行部署、対応発行者を設定します。
        strbNaiyo.append("対応発行部署").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFull(dataBo.getTaiouHakkouBnm(), 30));
        strbNaiyo.append(SEPARATOR_CONENT);
        strbNaiyo.append("対応発行者").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFull(dataBo.getTaiouHakkouNm(), 15));
        // イベント種別に設定します。
        alEventNaiyo.add(strbNaiyo.toString());

        strbNaiyo.delete(0, strbNaiyo.length());
        // 対応完了日時、対応完了会社を設定します。
        strbNaiyo.append("対応完了日時").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.getDateFormat(dataBo.getTaiouKanMdt()));
        strbNaiyo.append(SEPARATOR_CONENT);
        strbNaiyo.append("対応完了会社").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFull(dataBo.getTaiouEndKnm(), 20));
        // イベント種別に設定します。
        alEventNaiyo.add(strbNaiyo.toString());

        strbNaiyo.delete(0, strbNaiyo.length());
        // 対応完了部署、対応完了者を設定します。
        strbNaiyo.append("対応完了部署").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFull(dataBo.getTaiouEndBnm(), 30));
        strbNaiyo.append(SEPARATOR_CONENT);
        strbNaiyo.append("対応完了者").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFull(dataBo.getTaiouEndNm(), 15));
        // イベント種別に設定します。
        alEventNaiyo.add(strbNaiyo.toString());

        // イベント種別を返します
        return alEventNaiyo;
    }

    /**
     * <p>[概 要] 対応履歴項目のイベント種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataBo 対応履歴項目を格納したBO
     * @return イベント種別
     */
    public List getSupportHistoryEventNaiyo(EventHistorySrchDataBO dataBo) {
        // イベント種別格納用です。
        List alEventNaiyo = new ArrayList();
        // 表示内容格納用です。
        StringBuffer strbNaiyo = new StringBuffer();

        // 対応番号、対応区分を設定します。
        strbNaiyo.append("対応番号").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFull(dataBo.getTaiouNo(), 11));
        strbNaiyo.append(SEPARATOR_CONENT);
        strbNaiyo.append("対応区分").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFull(dataBo.getTaiouKbnNm(), 10));
        // イベント種別に設定します。
        alEventNaiyo.add(strbNaiyo.toString());

        strbNaiyo.delete(0, strbNaiyo.length());
        // 対応先会社、対応先部署を設定します。
        strbNaiyo.append("対応先会社").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFull(dataBo.getAudiCompNm(), 30));
        strbNaiyo.append(SEPARATOR_CONENT);
        strbNaiyo.append("対応先部署").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFull(dataBo.getAudiBumnNm(), 30));
        // イベント種別に設定します。
        alEventNaiyo.add(strbNaiyo.toString());

        strbNaiyo.delete(0, strbNaiyo.length());
        // 対応先担当者、連絡方向を設定します。
        strbNaiyo.append("対応先担当者").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFull(dataBo.getAudiTaioTaNm(), 20));
        strbNaiyo.append(SEPARATOR_CONENT);
        strbNaiyo.append("連絡方向").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFlg(dataBo.getRenrakuDom(),
                EventHistoryDispFormat.getConstValue(RENRAKU_DOM_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getRenrakuDom())), 1));
        // イベント種別に設定します。
        alEventNaiyo.add(strbNaiyo.toString());

        strbNaiyo.delete(0, strbNaiyo.length());
        // 対応元会社、対応元部署を設定します。
        strbNaiyo.append("対応元会社").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFull(dataBo.getJisya(), 30));
        strbNaiyo.append(SEPARATOR_CONENT);
        strbNaiyo.append("対応元部署").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFull(dataBo.getJibmn(), 30));
        // イベント種別に設定します。
        alEventNaiyo.add(strbNaiyo.toString());

        strbNaiyo.delete(0, strbNaiyo.length());
        // 対応元担当者を設定します。
        strbNaiyo.append("対応元担当者").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFull(dataBo.getTaiouNm(), 20));
        // イベント種別に設定します。
        alEventNaiyo.add(strbNaiyo.toString());

        // 対応内容を取得します。
        StringBuffer setMessageNyu = new StringBuffer("対応内容");
                        setMessageNyu.append(SEPARATOR_HEADER)
                                     .append(EventHistoryDispFormat.replaceFull(dataBo.getTaiouNaiyo(), 200));
        String[] strArray = StringSplitter.split(setMessageNyu.toString(), MAX_ROW_STR_LEN, "\n\r");
        // 対応内容を設定します。
        for (int i = 0; i < strArray.length; i++) {
            // イベント種別に設定します。
            alEventNaiyo.add(strArray[i].toString());
        }

        strbNaiyo.delete(0, strbNaiyo.length());
        // 連絡手段、連絡番号を設定します。
        strbNaiyo.append("連絡手段").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFull(dataBo.getRenrakuSNm(), 3));
        strbNaiyo.append(SEPARATOR_CONENT);
        strbNaiyo.append("連絡番号").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFull(dataBo.getAudiTel(), 25));
        // イベント種別に設定します。
        alEventNaiyo.add(strbNaiyo.toString());

        strbNaiyo.delete(0, strbNaiyo.length());
        // 連絡結果、メール受領確認を設定します。
        strbNaiyo.append("連絡結果").append(SEPARATOR_HEADER);
        StringBuffer renrakuKeka = new StringBuffer(EventHistoryDispFormat.replaceFull(dataBo.getRenrakuKekaNm(), 2));
        // エラーの場合はNG要因を付加します。
        // CWK2-0066MA 修正開始
//        if (dataBo.getRenrakuKeka() == RenrakuKekaConstants.ERROR) {
//            renrakuKeka.append("(").append(EventHistoryDispFormat.replaceFull(dataBo.getNgYouin(), 5)).append(")");
//        }
        if (dataBo.getNgYouin() != null && !"".equals(dataBo.getNgYouin())) {
            renrakuKeka.append("(").append(dataBo.getNgYouin()).append(")");
        }
        // CWK2-0066MA 修正終了
        strbNaiyo.append(renrakuKeka);
        strbNaiyo.append(SEPARATOR_CONENT);
        strbNaiyo.append("メール受領確認").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.getDateFormat(dataBo.getAudiJryoDt()));
        // イベント種別に設定します。
        alEventNaiyo.add(strbNaiyo.toString());

        strbNaiyo.delete(0, strbNaiyo.length());
        // 計測情報、診断情報を設定します。
        strbNaiyo.append("計測情報").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.checkKeisokuGID(dataBo.getKeisokuGid()));
        strbNaiyo.append(SEPARATOR_CONENT);
        strbNaiyo.append("診断情報").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.checkShindanG(dataBo.getShindanG()));
        // イベント種別に設定します。
        alEventNaiyo.add(strbNaiyo.toString());

        strbNaiyo.delete(0, strbNaiyo.length());
        // ＲＥ試験、設備試験を設定します。
        strbNaiyo.append("ＲＥ試験").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFlg(dataBo.getResikenFlg(),
                EventHistoryDispFormat.getConstValue(SIKEN_FLG_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getResikenFlg())), 3));
        strbNaiyo.append(SEPARATOR_CONENT);
        strbNaiyo.append("設備試験").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFlg(dataBo.getSikenFlg(),
                EventHistoryDispFormat.getConstValue(SIKEN_FLG_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getSikenFlg())), 3));
        // イベント種別に設定します。
        alEventNaiyo.add(strbNaiyo.toString());

        strbNaiyo.delete(0, strbNaiyo.length());
        // 遠隔試験、設備新設を設定します。
        strbNaiyo.append("遠隔試験").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFlg(dataBo.getEnsikenFlg(),
                EventHistoryDispFormat.getConstValue(ENK_SIKEN_FLG_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getEnsikenFlg())), 3));
        strbNaiyo.append(SEPARATOR_CONENT);
        strbNaiyo.append("設備新設").append(SEPARATOR_HEADER);
        // CWK2-0141FC 修正開始
//        strbNaiyo.append(EventHistoryDispFormat.replaceFlg(dataBo.getSinsetuFlg(),
//                EventHistoryDispFormat.getConstValue(SONZAI_STR,
//                    EventHistoryDispFormat.replaceZero(dataBo.getSinsetuFlg())), 3));
        strbNaiyo.append(EventHistoryDispFormat.replaceFlg(dataBo.getSinsetuFlg(),
                EventHistoryDispFormat.getConstValue(SHINSETSU_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getSinsetuFlg())), 3));
        // CWK2-0141FC 修正終了
        // イベント種別に設定します。
        alEventNaiyo.add(strbNaiyo.toString());

        strbNaiyo.delete(0, strbNaiyo.length());
        // 警報マスク設定、警報マスクを設定します。
        strbNaiyo.append("警報マスク設定").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFlg(dataBo.getKeihoMskFlg(),
                EventHistoryDispFormat.getConstValue(KEIHO_MASK_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getKeihoMskFlg())), 3));
        strbNaiyo.append(SEPARATOR_CONENT);
        strbNaiyo.append("警報マスク").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFlg(dataBo.getKeihoMskcFlg(),
                EventHistoryDispFormat.getConstValue(MASK_FLG_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getKeihoMskcFlg())), 4));
        // イベント種別に設定します。
        alEventNaiyo.add(strbNaiyo.toString());

        strbNaiyo.delete(0, strbNaiyo.length());
        // 停電マスク設定、停電マスクを設定します。
        strbNaiyo.append("停電マスク設定").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFlg(dataBo.getTidenmskFlg(),
                EventHistoryDispFormat.getConstValue(TIDEN_MASK_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getTidenmskFlg())), 3));
        strbNaiyo.append(SEPARATOR_CONENT);
        strbNaiyo.append("停電マスク").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFlg(dataBo.getTidenmskcFlg(),
                EventHistoryDispFormat.getConstValue(TIDEN_MASK_FLG_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getTidenmskcFlg())), 4));
        // イベント種別に設定します。
        alEventNaiyo.add(strbNaiyo.toString());

        strbNaiyo.delete(0, strbNaiyo.length());
        // 放電中マスク、通信異常マスクを設定します。
        strbNaiyo.append("放電中マスク").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFlg(dataBo.getHoudenFlg(),
                EventHistoryDispFormat.getConstValue(HOUDEN_MASK_FLG_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getHoudenFlg())), 4));
        strbNaiyo.append(SEPARATOR_CONENT);
        strbNaiyo.append("通信異常マスク").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFlg(dataBo.getTushincFlg(),
                EventHistoryDispFormat.getConstValue(MASK_FLG_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getTushincFlg())), 4));
        // イベント種別に設定します。
        alEventNaiyo.add(strbNaiyo.toString());

        strbNaiyo.delete(0, strbNaiyo.length());
        // Ｂ系マスクを設定します。
        strbNaiyo.append("Ｂ系マスク").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFlg(dataBo.getBkeiFlg(),
                EventHistoryDispFormat.getConstValue(
                        MASK_FLG_STR, EventHistoryDispFormat.replaceZero(dataBo.getBkeiFlg())), 1));
        // イベント種別に設定します。
        alEventNaiyo.add(strbNaiyo.toString());

        // イベント種別を返します
        return alEventNaiyo;
    }

    /**
     * <p>[概 要] 連絡・配信項目のイベント種別を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataBo 連絡・配信項目を格納したBO
     * @return イベント種別の配列
     */
    public List getContactInfoPublishEventNaiyo(EventHistorySrchDataBO dataBo) {

        // イベント種別格納用です。
        List alEventNaiyo = new ArrayList();
        // 表示内容格納用です。
        StringBuffer strbNaiyo = new StringBuffer();

        // 連絡内容を取得します。
        StringBuffer setMessageNyu = new StringBuffer("連絡内容");
                                setMessageNyu.append(SEPARATOR_HEADER)
                                            .append(EventHistoryDispFormat.replaceFull(dataBo.getRenrakuNaiyo(), 100));
        String[] strArray = StringSplitter.split(setMessageNyu.toString(), MAX_ROW_STR_LEN, "\n\r");

        // 連絡識別、連絡番号を設定します。
        strbNaiyo.append("連絡識別").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFull(dataBo.getRenHaisnSbtNm(), 10));
        strbNaiyo.append(SEPARATOR_CONENT);
        strbNaiyo.append("連絡番号").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceHalf(dataBo.getRenrakuTfm(), 50));
        // イベント種別に設定します。
        alEventNaiyo.add(strbNaiyo.toString());

        strbNaiyo.delete(0, strbNaiyo.length());
        // 連絡先会社、連絡先部署を設定します。
        strbNaiyo.append("連絡先会社").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFull(dataBo.getRenrakuCompNm(), 20));
        strbNaiyo.append(SEPARATOR_CONENT);
        strbNaiyo.append("連絡先部署").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFull(dataBo.getRenrakuBumnNm(), 30));
        // イベント種別に設定します。
        alEventNaiyo.add(strbNaiyo.toString());

        strbNaiyo.delete(0, strbNaiyo.length());
        // 連絡先担当者を設定します。
        strbNaiyo.append("連絡先担当者").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFull(dataBo.getRenrakuAiteNm(), 15));
        // イベント種別に設定します。
        alEventNaiyo.add(strbNaiyo.toString());

        strbNaiyo.delete(0, strbNaiyo.length());
        // 連絡先担当者を設定します。
        strbNaiyo.append("連絡方向").append(SEPARATOR_HEADER);
        strbNaiyo.append(RENRAKU_DOM_STR[1]);
        // イベント種別に設定します。
        alEventNaiyo.add(strbNaiyo.toString());

        strbNaiyo.delete(0, strbNaiyo.length());
        // 連絡元会社、連絡元部署を設定します。
        strbNaiyo.append("連絡元会社").append(SEPARATOR_HEADER);
        // CWK2-0025MA 修正行
//        strbNaiyo.append(EventHistoryDispFormat.replaceFull(dataBo.getTaiouCompNm(), 20));
        strbNaiyo.append(EventHistoryDispFormat.replaceFull(dataBo.getKaisyaNm(), 20));
        strbNaiyo.append(SEPARATOR_CONENT);
        strbNaiyo.append("連絡元部署").append(SEPARATOR_HEADER);
        // CWK2-0025MA 修正行
//        strbNaiyo.append(EventHistoryDispFormat.replaceFull(dataBo.getTaiouBumnNm(), 30));
        strbNaiyo.append(EventHistoryDispFormat.replaceFull(dataBo.getBusyoNm(), 30));
        // イベント種別に設定します。
        alEventNaiyo.add(strbNaiyo.toString());

        strbNaiyo.delete(0, strbNaiyo.length());
        // 連絡元担当者を設定します。
        strbNaiyo.append("連絡元担当者").append(SEPARATOR_HEADER);
        // CWK2-0025MA 修正行
//        strbNaiyo.append(EventHistoryDispFormat.replaceFull(dataBo.getTaiouNm(), 15));
        strbNaiyo.append(EventHistoryDispFormat.replaceFull(dataBo.getTantosyaNm(), 15));
        // イベント種別に設定します。
        alEventNaiyo.add(strbNaiyo.toString());

        // 連絡内容を設定します。
        for (int i = 0; i < strArray.length; i++) {
            // イベント種別に設定します。
            alEventNaiyo.add(strArray[i].toString());
        }
        strbNaiyo.delete(0, strbNaiyo.length());

        // 連絡手段、自動／手動を設定します。
        strbNaiyo.append("連絡手段").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFull(dataBo.getSoshinNm(), 3));
        strbNaiyo.append(SEPARATOR_CONENT);
        // 連絡結果、メール受領確認を設定します。
        strbNaiyo.append("連絡結果").append(SEPARATOR_HEADER);
        StringBuffer renrakuKeka = new StringBuffer(EventHistoryDispFormat.replaceFull(dataBo.getRenrakuKekaNm(), 2));
        // エラーの場合はNG要因を付加します。
        // CWK2-0066 MA 修正開始
//        if (dataBo.getRenrakuKeka() == RenrakuKekaConstants.ERROR) {
//            renrakuKeka.append("(").append(EventHistoryDispFormat.replaceFull(dataBo.getNgYouin(), 5)).append(")");
//        }
        if (dataBo.getNgYouin() != null && !"".equals(dataBo.getNgYouin())) {
            renrakuKeka.append("(").append(dataBo.getNgYouin()).append(")");
        }
        // CWK2-0066 MA 修正終了
        strbNaiyo.append(renrakuKeka);
        // イベント種別に設定します。
        alEventNaiyo.add(strbNaiyo.toString());
        strbNaiyo.delete(0, strbNaiyo.length());

        strbNaiyo.append("メール受領確認日時").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.getDateFormat(dataBo.getAudiJryoDt()));
        // イベント種別に設定します。
        alEventNaiyo.add(strbNaiyo.toString());

        // イベント種別を返します
        return alEventNaiyo;
    }

    /**
     * <p>[概 要] 一般遠隔制御項目のイベント種別を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataBo 一般遠隔制御項目を格納したHashMap
     * @return イベント種別の配列
     */
    public List getGeneralRemoteOperaEventNaiyo(EventHistorySrchDataBO dataBo) {

        // イベント種別格納用です。
        List alEventNaiyo = new ArrayList();
        // 表示内容格納用です。
        StringBuffer strbNaiyo = new StringBuffer();

        // 制御項目、制御区分を設定します。
        strbNaiyo.append("制御項目").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFull(dataBo.getSeigyokomoku(), 11));
        strbNaiyo.append(SEPARATOR_CONENT);
        strbNaiyo.append("制御区分").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFlg(dataBo.getContlKbn(),
                EventHistoryDispFormat.getConstValue(CONTL_KBN_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getContlKbn())), 8));
        // イベント種別に設定します。
        alEventNaiyo.add(strbNaiyo.toString());

        strbNaiyo.delete(0, strbNaiyo.length());
        // 制御・リレー番号、制御実施デバイスを設定します。
        strbNaiyo.append("制御・リレー番号").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceInt(dataBo.getSeigyoRelayNo()));
        strbNaiyo.append(SEPARATOR_CONENT);
        strbNaiyo.append("制御実施デバイス").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFull(dataBo.getDivNm(), 8));
        // イベント種別に設定します。
        alEventNaiyo.add(strbNaiyo.toString());

        // 制御結果、制御不可情報を取得します。
        StringBuffer setMessageNyu = new StringBuffer("制御結果");
                        setMessageNyu.append(SEPARATOR_HEADER)
                                .append(EventHistoryDispFormat.replaceFull(dataBo.getMessageNyu(), 250))
                                .append(SEPARATOR_CONENT)
                                .append("制御不可情報")
                                .append(SEPARATOR_HEADER)
                                .append(EventHistoryDispFormat.replaceFull(dataBo.getSeigyofukainfoNm(), 20));
        String[] strArray = StringSplitter.split(setMessageNyu.toString(), MAX_ROW_STR_LEN, "\n\r");
        // 制御結果、制御不可情報を設定します。
        for (int i = 0; i < strArray.length; i++) {
            // イベント種別に設定します。
            alEventNaiyo.add(strArray[i].toString());
        }

        // イベント種別を返します
        return alEventNaiyo;
    }

    /**
     * <p>[概 要] MACS空調設備制御項目のイベント種別を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataBo MACS空調設備制御項目を格納したBO
     * @return イベント種別の配列
     */
    public List getMACSEqipOperaEventNaiyo(EventHistorySrchDataBO dataBo) {

        // イベント種別格納用です。
        List alEventNaiyo = new ArrayList();
        // 表示内容格納用です。
        StringBuffer strbNaiyo = new StringBuffer();

        // 制御項目、制御区分を設定します。
        strbNaiyo.append("制御項目").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFull(dataBo.getSeigyokomoku(), 11));
        strbNaiyo.append(SEPARATOR_CONENT);
        strbNaiyo.append("制御区分").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFlg(dataBo.getContlKbn(),
                EventHistoryDispFormat.getConstValue(CONTL_KBN_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getContlKbn())), 8));
        // イベント種別に設定します。
        alEventNaiyo.add(strbNaiyo.toString());

        strbNaiyo.delete(0, strbNaiyo.length());
        // 制御・リレー番号、制御実施デバイスを設定します。
        strbNaiyo.append("制御・リレー番号").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceInt(dataBo.getSeigyoNo()));
        strbNaiyo.append(SEPARATOR_CONENT);
        strbNaiyo.append("制御実施デバイス").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFull(dataBo.getDivNm(), 8));
        // イベント種別に設定します。
        alEventNaiyo.add(strbNaiyo.toString());

        strbNaiyo.delete(0, strbNaiyo.length());
        // ゾーン番号、ユニット番号を設定します。
        strbNaiyo.append("ゾーン番号").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFull(dataBo.getZoneNo(), 1));
        strbNaiyo.append(SEPARATOR_CONENT);
        strbNaiyo.append("ユニット番号").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFull(dataBo.getUnitNo(), 2));
        // イベント種別に設定します。
        alEventNaiyo.add(strbNaiyo.toString());

        strbNaiyo.delete(0, strbNaiyo.length());
        // 室内温度（制御前）、運転モードを設定します。
        strbNaiyo.append("室内温度（制御前）").append(SEPARATOR_HEADER);
        // CWK2-0024MA 修正行
//        strbNaiyo.append(EventHistoryDispFormat.replaceFull(dataBo.getSituOndoMae(), 4));
        strbNaiyo.append(EventHistoryDispFormat.getOndoFormat(dataBo.getSituOndoMae()));
        strbNaiyo.append(SEPARATOR_CONENT);
        strbNaiyo.append("運転モード").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFlg(dataBo.getUntnCd(),
                EventHistoryDispFormat.getConstValue(UNTN_CD_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getUntnCd())), 10));
        // イベント種別に設定します。
        alEventNaiyo.add(strbNaiyo.toString());

        strbNaiyo.delete(0, strbNaiyo.length());
        // 吸込み温度設定値（制御前）、吹出し温度設定値（制御前）を設定します。
        strbNaiyo.append("吸込み温度設定値（制御前）").append(SEPARATOR_HEADER);
        // CWK2-0024MA 修正行
//        strbNaiyo.append(EventHistoryDispFormat.replaceFull(dataBo.getOndoMaeS(), 3));
        strbNaiyo.append(EventHistoryDispFormat.getOndoFormat(dataBo.getOndoMaeS()));
        strbNaiyo.append(SEPARATOR_CONENT);
        strbNaiyo.append("吹出し温度設定値（制御前）").append(SEPARATOR_HEADER);
        // CWK2-0024MA 修正行
//        strbNaiyo.append(EventHistoryDispFormat.replaceFull(dataBo.getOndoMaeH(), 3));
        strbNaiyo.append(EventHistoryDispFormat.getOndoFormat(dataBo.getOndoMaeH()));
        // イベント種別に設定します。
        alEventNaiyo.add(strbNaiyo.toString());

        strbNaiyo.delete(0, strbNaiyo.length());
        // 温度設定値（設定）、温度設定値（設定結果）を設定します。
        strbNaiyo.append("温度設定値（設定）").append(SEPARATOR_HEADER);
        // CWK2-0024MA 修正行
//        strbNaiyo.append(EventHistoryDispFormat.replaceFull(dataBo.getOndoSet(), 3));
        strbNaiyo.append(EventHistoryDispFormat.getOndoFormat(dataBo.getOndoSet()));
        strbNaiyo.append(SEPARATOR_CONENT);
        strbNaiyo.append("温度設定値（設定結果）").append(SEPARATOR_HEADER);
        // CWK2-0024MA 修正行
//        strbNaiyo.append(EventHistoryDispFormat.replaceFull(dataBo.getOndoSetAfter(), 3));
        strbNaiyo.append(EventHistoryDispFormat.getOndoFormat(dataBo.getOndoSetAfter()));
        // イベント種別に設定します。
        alEventNaiyo.add(strbNaiyo.toString());

        String strSteHukaNm;
        // 設定不可情報CDが「1」の場合
        if (dataBo.getSteHukaCd() != null && dataBo.getSteHukaCd().equals("1")) {
            strSteHukaNm = "異常応答";
        } else {
            // 設定不可情報に「－（全角）」を設定
            strSteHukaNm = STR_NULL;
        }
        // 制御結果、設定不可情報を取得します。
        StringBuffer setMessageNyu = new StringBuffer("制御結果");
                        setMessageNyu.append(SEPARATOR_HEADER)
                                .append(EventHistoryDispFormat.replaceFull(dataBo.getMessageNyu(), 250))
                                .append(SEPARATOR_CONENT)
                                .append("設定不可情報")
                                .append(SEPARATOR_HEADER)
                                .append(strSteHukaNm);
        String[] strArray = StringSplitter.split(setMessageNyu.toString(), MAX_ROW_STR_LEN, "\n\r");
        // 制御結果、設定不可情報を設定します。
        for (int i = 0; i < strArray.length; i++) {
            // イベント種別に設定します。
            alEventNaiyo.add(strArray[i].toString());
        }

        strbNaiyo.delete(0, strbNaiyo.length());
        // 制御不可情報を設定します。
        strbNaiyo.append("制御不可情報").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFull(dataBo.getSeigyofukainfoNm(), 20));
        // イベント種別に設定します。
        alEventNaiyo.add(strbNaiyo.toString());

        // イベント種別を返します
        return alEventNaiyo;
    }

    /**
     * <p>[概 要] システム警報試験項目のイベント種別を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataBo システム警報試験項目を格納したBO
     * @return イベント種別の配列
     */
    public List getSystemAlarmNaiyo(EventHistorySrchDataBO dataBo) {

        // イベント種別格納用です。
        List alEventNaiyo = new ArrayList();
        // 表示内容格納用です。
        StringBuffer strbNaiyo = new StringBuffer();

        // 試験開始日時、試験終了日時を設定します。
        strbNaiyo.append("試験開始日時").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.getDateFormat(dataBo.getSikenYokyuDt()));
        strbNaiyo.append(SEPARATOR_CONENT);
        strbNaiyo.append("試験終了日時").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.getDateFormat(dataBo.getSikenEndDt()));
        // イベント種別に設定します。
        alEventNaiyo.add(strbNaiyo.toString());

        strbNaiyo.delete(0, strbNaiyo.length());
        String strSikenkmNm = STR_NULL;
        // エラーＣＤが「0000」の場合
        if (dataBo.getErrorCd() != null && dataBo.getErrorCd().equals("0000")) {
            strSikenkmNm = dataBo.getSikenkm();
        }
        // Ｍ系試験結果、Ｂ系試験結果を設定します。
        strbNaiyo.append("Ｍ系試験結果").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFull(strSikenkmNm, 10));
        strbNaiyo.append(SEPARATOR_CONENT);
        strbNaiyo.append("Ｂ系試験結果").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFull(dataBo.getSikenkb(), 10));
        // イベント種別に設定します。
        alEventNaiyo.add(strbNaiyo.toString());

        strbNaiyo.delete(0, strbNaiyo.length());
        // Ｍ系ＳＭＪ、Ｍ系ＭＪを設定します。
        strbNaiyo.append("Ｍ系ＳＭＪ").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFlg(dataBo.getKeihoSmjmFlg(),
                EventHistoryDispFormat.getConstValue(HASSEI_FLG_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getKeihoSmjmFlg())), 3));
        strbNaiyo.append(SEPARATOR_CONENT);
        strbNaiyo.append("Ｍ系ＭＪ").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFlg(dataBo.getKeihoMjmFlg(),
                EventHistoryDispFormat.getConstValue(HASSEI_FLG_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getKeihoMjmFlg())), 3));
        // イベント種別に設定します。
        alEventNaiyo.add(strbNaiyo.toString());

        strbNaiyo.delete(0, strbNaiyo.length());
        // Ｍ系停電、Ｍ系ＭＮを設定します。
        strbNaiyo.append("Ｍ系停電").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFlg(dataBo.getKeihoTeimFlg(),
                EventHistoryDispFormat.getConstValue(HASSEI_FLG_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getKeihoTeimFlg())), 3));
        strbNaiyo.append(SEPARATOR_CONENT);
        strbNaiyo.append("Ｍ系ＭＮ").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFlg(dataBo.getKeihoMnmFlg(),
                EventHistoryDispFormat.getConstValue(HASSEI_FLG_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getKeihoMnmFlg())), 3));
        // イベント種別に設定します。
        alEventNaiyo.add(strbNaiyo.toString());

        strbNaiyo.delete(0, strbNaiyo.length());
        // Ｂ系ＭＪ、Ｂ系ＭＮを設定します。
        strbNaiyo.append("Ｂ系ＭＪ").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFlg(dataBo.getKeihoMjbFlg(),
                EventHistoryDispFormat.getConstValue(HASSEI_FLG_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getKeihoMjbFlg())), 3));
        strbNaiyo.append(SEPARATOR_CONENT);
        strbNaiyo.append("Ｂ系ＭＮ").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFlg(dataBo.getKeihoMnbFlg(),
                EventHistoryDispFormat.getConstValue(HASSEI_FLG_STR,
                    EventHistoryDispFormat.replaceZero(dataBo.getKeihoMnbFlg())), 3));
        // イベント種別に設定します。
        alEventNaiyo.add(strbNaiyo.toString());

        strbNaiyo.delete(0, strbNaiyo.length());
        // 試験状態を設定します。
        strbNaiyo.append("試験状態").append(SEPARATOR_HEADER);
        strbNaiyo.append(EventHistoryDispFormat.replaceFull(dataBo.getSknjis(), 10));
        // イベント種別に設定します。
        alEventNaiyo.add(strbNaiyo.toString());

        // イベント種別を返します
        return alEventNaiyo;
    }

    /**
     * <p>[概 要] アラーム通知項目のイベント種別を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataBo アラーム通知項目を格納したBO
     * @return イベント種別の配列
     */
    public List getAlarmeNotificationNaiyo(EventHistorySrchDataBO dataBo) {
        // イベント種別格納用です。
        List alEventNaiyo = new ArrayList();
        // 表示内容格納用です。
        StringBuffer strbNaiyo = new StringBuffer();

        // イベント種別を取得します。
        String eventNaiyo = EventHistoryDispFormat.replaceFull(dataBo.getEventNaiyo(), 160);
        // イベント種別を「,」で分割します。
        StringTokenizer strToken = new StringTokenizer(eventNaiyo, ",");

        // イベント種別の分割数が4でない場合は、不正のためそのまま出力します。
        if (strToken.countTokens() != 4) {
            // アラーム内容を取得します。
            String[] strArray = StringSplitter.split(eventNaiyo, MAX_ROW_STR_LEN, "\n\r");
            // 対応内容を設定します。
            for (int i = 0; i < strArray.length; i++) {
                strbNaiyo.delete(0, strbNaiyo.length());
                strbNaiyo.append("操作内容：");
                strbNaiyo.append(strArray[i]);
                // イベント種別に設定します。
                alEventNaiyo.add(strbNaiyo.toString());
            }
        // 正常に分割できた場合は、きちんと出力します。
        } else {
            int count = 1;
            String message = "";
            // トークンした値を取得
            while (strToken.hasMoreTokens()) {
                // 値を取得します。
                message = strToken.nextToken();

                // 対応番号を表示します。
                if (count == 1) {
                    // 値を設定します。
                    strbNaiyo.append(message);
                    strbNaiyo.append(SEPARATOR_CONENT);
                // アラーム識別、アラーム名称を表示します。
                } else if (count == 2 || count == 3) {
                    // 値を設定します。
                    strbNaiyo.append(message);
                    // イベント種別に設定します。
                    alEventNaiyo.add(strbNaiyo.toString());
                    strbNaiyo.delete(0, strbNaiyo.length());
                } else if (count == 4) {
                    // アラーム内容を取得します。
                    String[] strArray = StringSplitter.split(message, MAX_ROW_STR_LEN, "\n\r");
                    // 対応内容を設定します。
                    for (int i = 0; i < strArray.length; i++) {
                        // イベント種別に設定します。
                        alEventNaiyo.add(strArray[i].toString());
                    }
                }
                // カウントアップします。
                count++;
            }
        }

        // イベント種別を返します
        return alEventNaiyo;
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
        // CWK2-0248 SI4 追加開始
        ClientUtil.setKeepRectangle(FUNCTION_ID, this.getBounds());
        // CWK2-0248 SI4 追加終了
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
    //IV-V1-2-1 削除開始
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
        // CWK2-0051PT2 修正開始
        // 連絡先一覧画面を呼び出します。
//        ContactListCL frame = new ContactListCL();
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
        // CWK2-0051PT2 修正終了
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
                    outputCsvHandler(cp, CSV_SYORI_MULTI);
                }
            });
        }
        return outputButton;
    }

    /**
     * <p>[概 要] 条件に応じてＣＳＶ出力処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCp メインデータ
     * @param csvflg CSV処理フラグ
     */
    private void outputCsvHandler(EventHistoryDispCP newCp, int csvflg) {
        try {
            // CSV出力 イベント履歴情報表示画面（警報のみ or 複合）を行います。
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
            // 対応履歴の処理です。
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

        // CWK2-0074SP 追加開始
        } else if (!checkUpperLimitValue(selectRowgroupList)) {
            String[] limit = {String.valueOf(selectUpperLimit)};
            showLimitErrorDialog(SELECT_UPPER_LIMIT_ERROR, limit);
        // CWK2-0074SP 追加開始

        } else {
            // CWK2-0039SI4 修正開始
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
            // CWK2-0039SI4 修正終了

            HistoryInfoExistChkBO bo = getHistoryInfoExistChkBO(selectRowgroupList);
            // 激甚フラグチェック
            if (isGekijin(bo.getOpcSbtCd())) {
                return;
            }
            // サーバ処理実行します。
            new SComEventThread(this, bo).start();
        }
    }

    /**
     * <p>[概 要] 対応履歴登録処理を実行します。</p>
     * <p>[詳 細] 対応履歴登録を行う場合、履歴登録用リクエストメッセージを返します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void entryProcess() {
        // 登録処理実行
        entryExecFlg = true;
        new SComEventThread(this, requestMessage()).start();
    }

    /**
     * <p>[概 要] 対応履歴情報存在チェックのBOを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param selectRowgroupList 選択された行番号のリスト
     * @return 履歴情報チェックBO
     */
    private HistoryInfoExistChkBO getHistoryInfoExistChkBO(ArrayList selectRowgroupList) {
        // 返却用BO
        HistoryInfoExistChkBO chgBo = new HistoryInfoExistChkBO();

        // 対応履歴ID格納用配列
        long[] taiouRId = new long[selectRowgroupList.size()];
        // 連絡・配信履歴ID格納用配列
        long[] renHaisnSId = new long[selectRowgroupList.size()];
        // 関連ファイル登録有無フラグ
        boolean[] fileExistFlg = new boolean[selectRowgroupList.size()];

        // イベント履歴検索結果BOを取得
        for (int i = 0; i < selectRowgroupList.size(); i++) {
            // 選択行を取得
            int rowGroupIndex = ((Integer)selectRowgroupList.get(i)).intValue();
            // BOを取得します。
            EventHistorySrchDataBO srchBo = (EventHistorySrchDataBO)evnetHistoryDataList.get(rowGroupIndex);
            // 対応履歴IDを設定
            taiouRId[i] = srchBo.getTaiouRid();
            // 連絡・配信履歴IDを設定
            renHaisnSId[i] = srchBo.getRenHaisnSId();
            // 関連ファイル登録有無フラグを設定
            fileExistFlg[i] = (srchBo.getRelatedFileList() != null
                            && srchBo.getRelatedFileList().size() > 0);
        }

        // BOに値を設定
        chgBo.setTaiouRId(taiouRId);
        chgBo.setRenHaisnSId(renHaisnSId);
        chgBo.setCount(selectRowgroupList.size());
        chgBo.setRelatedFileExistFlg(fileExistFlg);

        // 電文共通部を設定
        // CWK2-0052PT、CWK2-0574SI2 修正行
        // chgBo.setOpcSbtCd(Integer.parseInt(ClientCommonInfo.getInstance().getConnOpcKbn()));
        chgBo.setOpcSbtCd(cp.getWeOpcFlg());
        chgBo.setSenderFunctionName(FUNCTION_NAME);
        chgBo.setSenderFunctionId(FUNCTION_ID);

        // 処理区分を設定します
        chgBo.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_2);
        return chgBo;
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

        // CWK2-0052PT、CWK2-0574SI2 修正行
        // 東西ＯＰＣ区分を設定します。（遷移元から引継いだＯＰＣを設定）
        // chgBo.setOpcSbtCd(Integer.parseInt(ClientCommonInfo.getInstance().getConnOpcKbn()));
        chgBo.setOpcSbtCd(cp.getWeOpcFlg());
        // 送信元機能名をセットします。
        chgBo.setSenderFunctionName(FUNCTION_ID);
        // 処理区分を設定します
        chgBo.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_1);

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
            closeButton.setLocation(890, 635);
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
            tableEventHistoryDisp.setLocation(12, 97);
            // テーブルの高さを設定します。
            //tableEventHistoryDisp.setSize(1000, 610);
            tableEventHistoryDisp.setSize(2662, 505);
            tableEventHistoryDisp.setBounds(12, 97, 2662, 505);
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
            bufferTableEventHistoryDisp.setLocation(12, 97);
            // テーブルの高さを設定します。
            //bufferTableEventHistoryDisp.setSize(1000, 610);
            bufferTableEventHistoryDisp.setSize(2662, 505);
            bufferTableEventHistoryDisp.setBounds(12, 97, 2662, 505);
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
    private BaseTable createTable(EventHistoryDispMultiCL newEventHistoryDispMultiCL) {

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

        // ヘッダー項目のテーブル結合設定
        //table.addSpannedRange(new JCCellRange(0, 1, 3, 1));
        //table.addSpannedRange(new JCCellRange(0, 2, 3, 2));
        //table.addSpannedRange(new JCCellRange(0, 3, 3, 3));
        //table.addSpannedRange(new JCCellRange(0, 6, 3, 6));
        //table.addSpannedRange(new JCCellRange(0, 10, 3, 10));
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 追加開始
        // マウスリスナーを登録
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent event) {
                if(event.getButton() == MouseEvent.BUTTON1) {
                    newEventHistoryDispMultiCL.mouseLeftClickActnPerformed(event, newEventHistoryDispMultiCL);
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

        // ボーダーサイド。
        //IV-V1-2-1 修正行
        //int cellBorderSide;
        MyBevelBorder cellBorder = null;

        // セルスタイル
        BaseCellStyle cellStyle;

        // データ行
        BaseTableRow tablerow;

        for (int i = 0; i < TABLE_COLUMN_HEDAER.length; i++) {

            // カラム数を指定して、行のインスタンスを作成
            tablerow = new BaseTableRow(TABLE_COLUMN_SIZE);
            for (int j = 0; j < TABLE_COLUMN_SIZE; j++) {

                // 高さを決定
                tablerow.setHeight(ROW_HEIGHT_HEADER);

                // カラム名称をセット
                tablerow.setValueAt(TABLE_COLUMN_HEDAER[i][j], j);

                // セルスタイルを作成し以下設定する。
                cellStyle = new BaseCellStyle();

                // カラムのボーダー設定変数を初期化
                //IV-V1-2-1 削除行
                //cellBorderSide = 0;

                // 2行5列目の場合("▲")
                if (i == 1 && j == COL_CELL_BUTTON) {

                    // 全詳細行非表示ボタンを生成
                    BaseButton buttonAllHidden = new BaseButton("▲");
                    buttonAllHidden.setSize(20, 19);
                    // 透過プロパティを設定
                    buttonAllHidden.setContentAreaFilled(false);
                    // 空のボーダを設定
                    buttonAllHidden.setBorder(BorderFactory.createEmptyBorder());
                    // 全詳細行非表示ボタンのアクションを登録
                    buttonAllHidden.addActionListener(new ActionListener() {
                        public void actionPerformed(ActionEvent e) {
                            // 全詳細行非表示実行処理
                            buttonAllHiddenChangedActionPerformed(e, true);
                        }
                    });
                    // 行オブジェクトに全詳細行非表示ボタンを設定
                    tablerow.setValueAt(buttonAllHidden, j);
                // 3行5列目の場合("▼")
                } else if (i == 2 && j == COL_CELL_BUTTON) {

                    // 全詳細行表示ボタンを生成
                    BaseButton buttonAllShow = new BaseButton("▼");
                    buttonAllShow.setSize(20, 19);
                    // 透過プロパティを設定
                    buttonAllShow.setContentAreaFilled(false);
                    // 空のボーダを設定
                    buttonAllShow.setBorder(BorderFactory.createEmptyBorder());
                    // 全詳細行表示ボタンのアクションを登録
                    buttonAllShow.addActionListener(new ActionListener() {
                        public void actionPerformed(ActionEvent e) {
                            // 全詳細行表示実行処理
                            buttonAllHiddenChangedActionPerformed(e, false);
                        }
                    });
                    // 行オブジェクトに全詳細行表示ボタンを設定
                    tablerow.setValueAt(buttonAllShow, j);
                }

                // 左右のボーダー有り。
                //IV-V1-2-1 修正開始
                if (j == COL_EVENT_NAIYO) {
                    // イベント種別の場合の場合は右のボーダーは無しです。
                    //cellBorderSide = JCTableEnum.BORDERSIDE_LEFT;
                    cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, false, false);
                } else if (j == COL_CELL_BUTTON) {
                    // セルボタンの場合は左のボーダーは無しです。
                    //cellBorderSide = JCTableEnum.BORDERSIDE_RIGHT;
                    cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, false, false, true);
                } else {
                    //cellBorderSide = JCTableEnum.BORDERSIDE_RIGHT
                    //        | JCTableEnum.BORDERSIDE_LEFT;
                    cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, false, true);
                }

                //上下のボーダー有り。
                if (i == 0) {
                    //cellBorderSide = cellBorderSide
                    //        | JCTableEnum.BORDERSIDE_TOP;
                    cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, 
                        cellBorder.isLeftDrawFlag(), false, cellBorder.isRightDrawFlag());
                    // 縦に結合した場合に使用するボーダーを設定します。
                    //if (j == 1 || j == 2 || j == 3 || j == 6 || j == 10) {
                        //cellBorderSide = cellBorderSide
                        //        | JCTableEnum.BORDERSIDE_BOTTOM;
                    //}
                } else if (i == 3) {
                    //cellBorderSide = cellBorderSide
                    //        | JCTableEnum.BORDERSIDE_BOTTOM;
                    cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, 
                        cellBorder.isLeftDrawFlag(), true, cellBorder.isRightDrawFlag());
                }

                // 水平位置を中央に設定
                cellStyle.setHorizontalAlignment(BaseLabel.CENTER);

                // 垂直位置を中央に設定
                cellStyle.setVerticalAlignment(BaseLabel.CENTER);

                // カラムヘッダセルのボーダーサイド設定
                //cellStyle.setCellBorderSides(cellBorderSide);
                cellStyle.setBorder(cellBorder);
                //IV-V1-2-1 修正終了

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
            sPane.setViewportView(bufferTable);
        } else {
            viewTable = bufferTableEventHistoryDisp;
            bufferTable = tableEventHistoryDisp;
            //IV-V1-2-1 追加行
            sPane.setViewportView(bufferTable);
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
        writeInformationLog("LZ00107", new String[]{"EventHistoryDispMultiCL：画面描画"});
    }

    /**
     * <p>[概 要] 行グループを生成して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowGroupCnt      行数
     * @return 生成された行グループ
     */
    protected BaseTableRowGroup createTableRowGroup(int rowGroupCnt) {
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

        // 列のループ
        for (int i = 0; i < tableColumnData.length; i++) {

            // カラム数を指定して、行のインスタンスを作成
            tablerow = new BaseTableRow(TABLE_COLUMN_SIZE);
            // 4行目移行の場合なら非表示設定
            if (i > ROW_3) {
                tablerow.setHidden(true);
            }
            // 行のループ
            for (int j = 0; j < TABLE_COLUMN_SIZE; j++) {

                // 高さを決定
                tablerow.setHeight(ROW_HEIGHT_HEADER);

                // セルボタン列の表示制御です。
                if (j == COL_CELL_BUTTON && i == ROW_0
                            && tableColumnData.length > DEF_MAX_ROW) {
                    // 全文表示用のボタンを生成
                    BaseButton buttonAllShow = new BaseButton("▼");
                    buttonAllShow.setBorder(BorderFactory.createEmptyBorder());
                    buttonAllShow.setOpaque(false);
                    // サイズを設定
                    buttonAllShow.setSize(30, 20);
                    // ボタン名を設定
                    buttonAllShow.setName(Integer.toString(i));

                    // ボタンのアクションを追加
                    buttonAllShow.addActionListener(new CellButtonActionListener(rowGroup, buttonAllShow));

                    // ボタンをアイテムに設置
                    tablerow.setValueAt(buttonAllShow, j);

                // 関連ファイル列の表示制御です。
                } else if (j == COL_RELATED_FILE && i == ROW_0
                                    && tableColumnData[i][j] == RELATED_FILE_STR) {
                    // 全文表示用のボタンを生成
                    BaseButton buttonRelated = new BaseButton(RELATED_FILE_STR);
                    buttonRelated.setBorder(BorderFactory.createEmptyBorder());
                    buttonRelated.setOpaque(false);
                    // サイズを設定
                    buttonRelated.setSize(30, 20);
                    // ボタン名を設定
                    buttonRelated.setName(Integer.toString(i));

                    // ボタンのアクションを追加
                    // CWK2-0051PT2 修正行
//                    buttonRelated.addActionListener(new RelatedFileButtonActionListener(rowGroupCnt));
                    buttonRelated.addActionListener(new RelatedFileButtonActionListener(this, rowGroupCnt));

                    // ボタンをアイテムに設置
                    tablerow.setValueAt(buttonRelated, j);

                // その他の列です。
                } else {
                    tablerow.setValueAt(tableColumnData[i][j], j);
                }

                // セルスタイルを作成し以下設定する。
                cellStyle = new BaseCellStyle();

                // カラムのボーダー設定変数
                //IV-V1-2-1 修正開始
                //cellBorderSide = 0;

                // 左右のボーダー設定です。
                if (j == COL_EVENT_NAIYO) {
                    // イベント種別の場合の場合は右のボーダーは無しです。
                    //cellBorderSide = JCTableEnum.BORDERSIDE_LEFT;
                    cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, false, false);
                    } else if (j == COL_CELL_BUTTON) {
                    // セルボタンの場合は左のボーダーは無しです。
                    //cellBorderSide = JCTableEnum.BORDERSIDE_RIGHT;
                    cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, false, false, true);
                } else {
                    //cellBorderSide = JCTableEnum.BORDERSIDE_RIGHT
                    //    | JCTableEnum.BORDERSIDE_LEFT;
                    cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, false, true);
                }

                //上下のボーダー設定です。
                if (i == 0) {
                    //cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_TOP;
                    cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, 
                        cellBorder.isLeftDrawFlag(), false, cellBorder.isRightDrawFlag());
                // IV-V1-2-1 修正行
                //} else if (i == tableColumnData.length - 1) {
                } else if (i == ROW_3) {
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
                if (j == COL_RELATED_FILE) {
                    // 水平位置を中央に設定
                    cellStyle.setHorizontalAlignment(BaseLabel.CENTER);
                } else {
                    // 水平位置を左に設定
                    cellStyle.setHorizontalAlignment(BaseLabel.LEFT);
                }

                // 垂直位置を中央に設定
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

        // BOを取得します。
        EventHistorySrchDataBO dataBo = (EventHistorySrchDataBO)evnetHistoryDataList.get(rowGroupCnt);

        // CWK2-0071SI4 修正開始
        // 連絡・情報配信（手動)以外の場合にツールチップを表示します。
//        if (!(dataBo.getEventLCd() == EventHistorySrchDataBO.L_CD_RENRAKU
//                && dataBo.getAutoKbnCd() == AutoKbnCdConstants.MANUAL)) {
//
            // CWK2-0071SI4 修正開始
//            // イベント履歴大区分を判定
//            switch (dataBo.getEventLCd()) {
//
//                // 警報「1」の場合
//                case EventHistorySrchDataBO.L_CD_KEIHO:
//                // 連絡・情報配信「3」の場合
//                case EventHistorySrchDataBO.L_CD_RENRAKU:
//                // 遠隔制御「4」の場合
//                case EventHistorySrchDataBO.L_CD_ENKAKU:
//                // 操作「5」の場合
//                case EventHistorySrchDataBO.L_CD_SOUSA:
//                // 警報試験「6」の場合
//                case EventHistorySrchDataBO.L_CD_KEIHOSIKEN:
//
//                    // ビル／資産管理会社の項目にツールチップを設定（3列目）
//                    rowGroup.addToolTipText(new JCCellRange(ROW_0, COL_BILL, ROW_1, COL_BILL),
//                                            getToolTipTextBill(dataBo));
//                    // 設備・号器／資産管理会社の項目にツールチップを設定（4列目）
//                    rowGroup.addToolTipText(new JCCellRange(ROW_0, COL_SETSUBI, ROW_1, COL_SETSUBI),
//                                            getToolTipTextSetsubi(dataBo));
//                    break;
//                // 対応「2」の場合
//                case EventHistorySrchDataBO.L_CD_TAIOU:
//                    // イベント履歴中区分が対応基本情報「8」または対応履歴情報「9」の場合
//                    if (dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_KIHON
//                        || dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_RIREKI) {
//
//                        // ビル／資産管理会社の項目にツールチップを設定（3列目）
//                        rowGroup.addToolTipText(new JCCellRange(ROW_0, COL_BILL, ROW_1, COL_BILL),
//                                                getToolTipTextBill(dataBo));
//                        // 設備・号器／資産管理会社の項目にツールチップを設定（4列目）
//                        rowGroup.addToolTipText(new JCCellRange(ROW_0, COL_SETSUBI, ROW_1, COL_SETSUBI),
//                                                getToolTipTextSetsubi(dataBo));
//                        break;
//                    }
//                default:
//
//                    break;
//            }

        // アラーム通知、連絡・情報配信（手動)以外の場合にツールチップを表示します。
        // CWK2-0030MA 修正開始
//        if (dataBo.getEventMCd() != EventHistorySrchDataBO.M_CD_ALARM
//            && !(dataBo.getEventLCd() == EventHistorySrchDataBO.L_CD_RENRAKU
//                    && dataBo.getAutoKbnCd() == AutoKbnCdConstants.MANUAL)) {
        if (!(dataBo.getEventLCd() == EventHistorySrchDataBO.L_CD_RENRAKU
                        && dataBo.getAutoKbnCd() == AutoKbnCdConstants.MANUAL)) {
        // CWK2-0030MA 修正修了

            // 列の3行目まで設定する
            int intSelRowLen = 2;

            // ビル／資産管理会社の項目にツールチップを設定（3列目）
            //IV-V1-2-1 修正開始
            //rowGroup.addToolTipText(new JCCellRange(ROW_0, COL_BILL, intSelRowLen, COL_BILL),
            //                        getToolTipTextBill(dataBo));
            rowGroup.addToolTipText(new BaseTableCellRange(ROW_0, COL_BILL, intSelRowLen, COL_BILL),
                getToolTipTextBill(dataBo));
            // 設備・号器／資産管理会社の項目にツールチップを設定（4列目）
            //rowGroup.addToolTipText(new JCCellRange(ROW_0, COL_SETSUBI, intSelRowLen, COL_SETSUBI),
            //                        getToolTipTextSetsubi(dataBo));
            rowGroup.addToolTipText(new BaseTableCellRange(ROW_0, COL_SETSUBI, intSelRowLen, COL_SETSUBI),
                getToolTipTextSetsubi(dataBo));
            //IV-V1-2-1 修正終了
            // CWK2-0071SI4 修正終了
        }

        // rowGroupを返却します。
        return rowGroup;
    }

    /**
     * <p>[概 要] ビルの列にツールチップを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataBo  イベント履歴検索設定機能用データ BO
     * @return ツールチップに表示する文字列
     */
    private String getToolTipTextBill(EventHistorySrchDataBO dataBo) {

        // 返却値格納用です。
        StringBuffer toolTipText = new StringBuffer();
        // ビル読み仮名です。
        String billKnm = null;

        // 対応の場合は名称のみチェックします。
        if (dataBo.getEventLCd() == EventHistorySrchDataBO.L_CD_TAIOU) {
            // ビル読み仮名です。
            billKnm = EventHistoryDispFormat.replaceFull(dataBo.getBillKnm() , 30);
        // その他の場合はコードもチェックします。
        } else {
            // ビル読み仮名です。
            billKnm = EventHistoryDispFormat.repBillKnm(dataBo.getBillKnm(), dataBo.getEventMCd());
        }

        toolTipText.append(ClientUtil.TOOL_TIP_HEAD_TEXT).append("<font>");
        // ビル読み仮名を設定します。
        toolTipText.append("ビル読み仮名").append(SEPARATOR_HEADER).append(billKnm);

        // イベント履歴大区分が警報「1」の場合
        if (dataBo.getEventLCd() == EventHistorySrchDataBO.L_CD_KEIHO) {

            // エンジン有無を設定します。
            toolTipText.append("<BR>")
                               .append("ＥＮＧ設置　")
                               .append(SEPARATOR_HEADER)
                               .append(EventHistoryDispFormat.replaceFlg(dataBo.getEngineFlg(),
                                            EventHistoryDispFormat.getConstValue(ENGINE_FLG_STR,
                                                    EventHistoryDispFormat.replaceZero(dataBo.getEngineFlg())), 5));
        }
        toolTipText.append("</font>").append(ClientUtil.TOOL_TIP_FOOT_TEXT);

        return toolTipText.toString();
    }

    /**
     * <p>[概 要] 設備の列にツールチップを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataBo  イベント履歴検索設定機能用データ BO
     * @return ツールチップに表示する文字列
     */
    private String getToolTipTextSetsubi(EventHistorySrchDataBO dataBo) {

        // 返却値格納用です。
        StringBuffer toolTipText = new StringBuffer();
        // 資産管理事業所です。
        String sisnjgshNm = null;
        // 設備群です。
        String sotignNm = null;
        // 設備種別群です。
        String sotisbtNm = null;

        toolTipText.append(ClientUtil.TOOL_TIP_HEAD_TEXT).append("<font>");
        // 資産管理事業所です。
        sisnjgshNm = EventHistoryDispFormat.replaceFull(dataBo.getSisnjgshNm(), 20);

        // CWK2-0040SI4 修正開始
//        // 設備群です。
//        sotignNm = EventHistoryDispFormat.replaceFull(dataBo.getSotignNm(), 12);
//        // 設備種別群です。
//        sotisbtNm = EventHistoryDispFormat.replaceFull(dataBo.getSotisbtNm(), 24);

        // 診断情報でないもしくは、診断情報で親監視装置の場合
        if (dataBo.getEventMCd() != EventHistorySrchDataBO.M_CD_SINDAN
               || (dataBo.getEventMCd() == EventHistorySrchDataBO.M_CD_SINDAN
                    && dataBo.getSotiId().equals(dataBo.getKoSotiId()))) {

            // 設備群です。
            sotignNm = EventHistoryDispFormat.replaceFull(dataBo.getSotignNm(), 12);
            // 設備種別群です。
            sotisbtNm = EventHistoryDispFormat.replaceFull(dataBo.getSotisbtNm(), 24);
        } else {

            // 設備群(子装置群名称）です。
            sotignNm = EventHistoryDispFormat.replaceFull(dataBo.getKoSotignNm(), 12);
            // 設備種別群（子設備種別郡名称）です。
            sotisbtNm = EventHistoryDispFormat.replaceFull(dataBo.getKoSotisbtNm(), 24);
        }
        // CWK2-0040SI4 修正終了

        // イベント履歴大区分を判定
        switch (dataBo.getEventLCd()) {

            // 警報「1」の場合
            case EventHistorySrchDataBO.L_CD_KEIHO:

                // イベント履歴中区分が診断情報「5」の場合
                if (dataBo.getEventMCd() != EventHistorySrchDataBO.M_CD_TESTMASK) {

                    // 資産管理事業所を設定します。
                    toolTipText.append("設備資産管理事業所").append(SEPARATOR_HEADER).append(sisnjgshNm);

                    // ユニット数取得日時がある場合
                    if (dataBo.getUnitSyuMdt() != null && !dataBo.getUnitSyuMdt().equals("")) {

                        // ユニット台数を設定します。
                        toolTipText.append("<BR>")
                                   .append("ユニット台数　　　")
                                   .append(SEPARATOR_HEADER)
                                   .append(EventHistoryDispFormat.replaceInt(dataBo.getUnitSu()));
                    }
                }
                break;
            // 対応「2」の場合
            case EventHistorySrchDataBO.L_CD_TAIOU:

                // 資産管理事業所を設定します。
                toolTipText.append("設備資産管理事業所").append(SEPARATOR_HEADER)
                            .append(EventHistoryDispFormat.replaceFull(dataBo.getSisnjgshNm(), 20));

                // ユニット数取得日時がある場合
                if (dataBo.getUnitSyuMdt() != null && !dataBo.getUnitSyuMdt().equals("")) {

                    // ユニット台数を設定します。
                    toolTipText.append("<BR>")
                               .append("ユニット台数　　　")
                               .append(SEPARATOR_HEADER)
                               .append(EventHistoryDispFormat.replaceInt(dataBo.getUnitSu()));
                }
                break;
            default:

                // 資産管理事業所を設定します。
                toolTipText.append("設備資産管理事業所").append(SEPARATOR_HEADER).append(sisnjgshNm);
                break;
        }

        // イベント履歴大区分が警報試験「6」以外の場合
        if (dataBo.getEventLCd() != EventHistorySrchDataBO.L_CD_KEIHOSIKEN) {

            // 設備群を設定します。
            toolTipText.append("<BR>").append("設備群　　　　　　").append(SEPARATOR_HEADER).append(sotignNm);
            // イベント履歴大区分が操作「5」以外の場合
            if (dataBo.getEventLCd() != EventHistorySrchDataBO.L_CD_SOUSA) {

                // 設備種別群を設定します。
                toolTipText.append("<BR>").append("設備種別群　　　　").append(SEPARATOR_HEADER).append(sotisbtNm);
            }
        }
        toolTipText.append("</font>").append(ClientUtil.TOOL_TIP_FOOT_TEXT);

        return toolTipText.toString();
    }

    /**
     * <p>[概 要] 行グループを拡張したクラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] J2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 田尻 秀信
     */
    public class EventTableRowGroup extends BaseTableRowGroup {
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
        public void setRowGroupCnt(int newRowGroupCnt) {
            rowGroupCnt = newRowGroupCnt;
        }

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
     * <p>[概 要] セルに埋め込むボタンのアクションリスナのクラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
     * <p>[履 歴] 2026/03/16 IV-V1-2-1 対応。</p>
     * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 田尻 秀信
     * @author 2026/03/13 竹村 昇丸 IV-V1-2-1 変更
     */
    private class CellButtonActionListener implements ActionListener {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: EventHistoryDispMultiCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * セルに埋め込むボタンです。
         */
        private BaseButton button;

        /**
         * ボタンを設定した行グループです。
         */
        private IBaseTableRowGroup group;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param group セルに埋め込むボタン
         * @param button ボタンを設定した行グループ
         */
        public CellButtonActionListener(IBaseTableRowGroup group, BaseButton button) {
            this.group = group;
            this.button = button;
        }

        /**
         * <p>[概 要] セルに埋め込むボタンのアクションを実行します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param event アクションイベント
         */
        public void actionPerformed(ActionEvent event) {
          // 可視テーブル
          BaseTable viewTable;

          // イベント履歴情報表示テーブルが可視の場合
          if (tableEventHistoryDisp.isVisible()) {
              viewTable = tableEventHistoryDisp;
          } else {
              viewTable = bufferTableEventHistoryDisp;
          }

          // 表示状態フラグを取得。
          // IV-V1-2-1 修正開始
          //boolean hidden = !group.getTableRow(4).isHidden();
          boolean hidden = group.getTableRow(4).isHidden();

          int rowCount = group.getGroupRowCount();

          // 詳細行があるとき。
          if (DEF_MAX_ROW <= rowCount) {

              //if (!hidden) {
              if (hidden) {
                  button.setText("▲");
              } else {
                  button.setText("▼");
              }

              //BaseTableDataView view = (BaseTableDataView) viewTable.getDataView();
              // IV-V1-2-1 削除行
              //BaseTableDataModel model = (BaseTableDataModel) viewTable.getBaseTableDataModel();
              //int viewRowIndex = view.getViewRowIndex(group);
              int viewRowIndex = viewTable.getRowIndexView(group);

              if (0 <= viewRowIndex) {
                  if (hidden) {
                      for (int i = DEF_MAX_ROW; i < rowCount; i++) {
                          int index = viewRowIndex + i;
                          IBaseTableRow tablerow = group.getTableRow(i);
                          if (i == (DEF_MAX_ROW - 1)) {
                              setVisibleBorder(viewTable, group, i);
//                              for (int j = 0; j < COLUMN_WIDTH.length; j++) {
//                                  MyBevelBorder cellBorder;
//                                  BaseCellStyle cellStyle;
//                                  cellStyle = tablerow.getCellStyleAt(j);
//                                  cellBorder = cellStyle.getBorder();
//                                  cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, 
//                                      cellBorder.isLeftDrawFlag(), false, cellBorder.isRightDrawFlag());
//                                  cellStyle.setBorder(cellBorder);
//                                  tablerow.setCellStyleAt(cellStyle, j);
//                              }
                          }
                          IBaseTableRowGroup rowGroup = tablerow.getTableRowGroup();
                          tablerow.setHidden(!hidden);
                          viewTable.setRowHidden(index, !hidden, rowGroup, tablerow);
                      }
                  } else {
                      for (int i = (rowCount - 1); i >= DEF_MAX_ROW; i--) {
                          int index = viewRowIndex + i;
                          //IBaseTableRow tablerow = group.getTableRow(i);
                          IBaseTableRow tablerow = group.getTableRow(i);
                          if (i == (DEF_MAX_ROW - 1)) {
                              setVisibleBorder(viewTable, group, i);
//                              for (int j = 0; j < COLUMN_WIDTH.length; j++) {
//                                  MyBevelBorder cellBorder;
//                                  BaseCellStyle cellStyle;
//                                  cellStyle = tablerow.getCellStyleAt(j);
//                                  cellBorder = cellStyle.getBorder();
//                                  cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, 
//                                      cellBorder.isLeftDrawFlag(), true, cellBorder.isRightDrawFlag());
//                                  cellStyle.setBorder(cellBorder);
//                                  tablerow.setCellStyleAt(cellStyle, j);
//                              }
                          }
                          //IBaseTableRow tablerow = model.getTableRow(index);
                          IBaseTableRowGroup rowGroup = tablerow.getTableRowGroup();
                          tablerow.setHidden(!hidden);
                          viewTable.setRowHidden(index, !hidden, rowGroup, tablerow);
                      }
                  }
                  setVisibleBorder(viewTable, group, ROW_3);
              }
          }
      }
      // IV-V1-2-1 修正終了
    }

    /**
     * <p>[概 要] セルに埋め込むボタンのアクションリスナのクラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
     * 
     * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 田尻 秀信
     */
    private class RelatedFileButtonActionListener implements ActionListener {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: EventHistoryDispMultiCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * ボタンが設定されたグループのインデックスです。
         */
        private int rowGroupCnt = 0;

        // CWK2-0051PT2 追加開始
        /**
         * 親画面です。
         */
        private AbstractFrame parentFrame = null;
        // CWK2-0051PT2 追加終了

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param rowGroupCnt セルに埋め込むボタン
         * @param newParentFrame 画面
         */
        // CWK2-0051PT2 修正開始
//        public RelatedFileButtonActionListener(int rowGroupCnt) {
        public RelatedFileButtonActionListener(AbstractFrame newParentFrame, int rowGroupCnt) {
            parentFrame = newParentFrame;
        // CWK2-0051PT2 修正終了
            this.rowGroupCnt = rowGroupCnt;
        }

        /**
         * <p>[概 要] セルに埋め込むボタンのアクションを実行します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param event アクションイベント
         */
        public void actionPerformed(ActionEvent event) {
            // CWK2-0051PT2 修正開始
            // 関連ファイル画面を呼び出します。
//            RelatedFileCL relatedFileCl = new RelatedFileCL();
            RelatedFileCL relatedFileCl = null;
            RelatedFileCP relatedFileCp = getParameter();
            try {
                relatedFileCl = (RelatedFileCL)FrameFactory.createOrDialog(
                        parentFrame, RelatedFileCL.class, relatedFileCp);
            } catch (AlreadyCreatedException e1) {
                // 他で既に開かれている。
                return;
            } catch (TransitionException e1) {
                // ログ出力、ダイアログ表示は共通部品で実施。
                return;
            }
            // CWK2-0051PT2 修正終了

            relatedFileCl.receiveParameter(getParameter());
            relatedFileCl.setVisible(true);
        }
        /**
         * <p>[概 要] セルに埋め込むボタンのアクションを実行します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 関連ファイル画面パラメータ
         */
        public RelatedFileCP getParameter() {
            // 関連ファイルパラメータのインスタンスを生成します。
            RelatedFileCP relatedFileCp = new RelatedFileCP();
            // BOを取得します。
            EventHistorySrchDataBO dataBo = (EventHistorySrchDataBO)evnetHistoryDataList.get(rowGroupCnt);
            // モードを設定します。
            relatedFileCp.setFuncMode(RelatedFileCP.FUNCMODE_REFER);

            // 対応番号です。
            relatedFileCp.setTaiouNo(dataBo.getTaiouNo());
            // ブロック支店名称です。
            relatedFileCp.setSitenNm(dataBo.getSitenNm());
            // 県域支店名称です。
            relatedFileCp.setEigyoNm(dataBo.getEigyoNm());
            // サービスセンタ名称です。
            relatedFileCp.setScNm(dataBo.getScNm());
            // ビル名称です。
            relatedFileCp.setBillNm(dataBo.getBillNm());
            // 設置フロア名称です。
            relatedFileCp.setFloorNm(dataBo.getFloorNm());

            // 対応装置名称です。
            // CWK2-0040SI4 修正開始
            //relatedFileCp.setTaiouSotNm(dataBo.getTaiouSotNm());
            // 対応の場合は対応装置名称を、連絡・情報配信の場合は装置（共有）を設定する。
            // イベント履歴大区分を判定
            switch (dataBo.getEventLCd()) {
            case EventHistorySrchDataBO.L_CD_TAIOU:
                // 対応装置名称です。
                relatedFileCp.setTaiouSotNm(dataBo.getTaiouSotNm());
                break;
            case EventHistorySrchDataBO.L_CD_RENRAKU:
                // 監視装置名称(共有)です。
                relatedFileCp.setTaiouSotNm(dataBo.getSotNm1());
                break;
            default:
                // 監視装置名称(共有)です。
                relatedFileCp.setTaiouSotNm(dataBo.getSotNm1());
                break;
            }
            // CWK2-0040SI4 修正終了

            // 監視装置名称(個別)です。
            relatedFileCp.setSotNm2(dataBo.getSotNm2());
            // 号器です。
            relatedFileCp.setGoki(dataBo.getGoki());

            // 対応履歴IDを設定します。
            relatedFileCp.setTaiouRId(dataBo.getTaiouRid());
            // 連絡・情報配信履歴ＩＤを設定します。
            relatedFileCp.setRenHaisnSId(dataBo.getRenHaisnSId());

            return relatedFileCp;
        }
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
     * <p>[備 考] CWK2-0039SI4 対応により追加。</p>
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

        // ダイアログを表示設定します。
        dialogShowFlag = true;
    }

    /**
     * <p>[概 要] 上限値チェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0074SP 対応により追加。</p>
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
     * <p>[履 歴] CWK2-0074SP 対応により追加。</p>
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
                && ClientCommonInfo.getInstance().getWestOpcSvreFlag() == GekijinFlgConstants.CHANGE_DELIVERY)) {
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
     * <p>[概 要] カラムヘッダーの全詳細行表示ボタン又は全詳細行非表示ボタンを押下すると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e          アクションイベント
     * @param hiddenFlag 非表示の場合は true、そうでなければ false
     */
    private void buttonAllHiddenChangedActionPerformed(ActionEvent e, boolean hiddenFlag) {

        // 可視テーブル
        BaseTable viewTable;

        // 故障発生状況一覧テーブルが可視の場合
        if (tableEventHistoryDisp.isVisible()) {
            viewTable = tableEventHistoryDisp;
        } else {
            viewTable = bufferTableEventHistoryDisp;
        }

        // スナップショットを取得
        List snapshot = viewTable.getSnapShotGroupRowList();

        int maxSize = snapshot.size();
        for (int i = 0; i < maxSize; i++) {

            // 行グループを取得
            IBaseTableRowGroup tableRowGroup = (IBaseTableRowGroup) snapshot.get(i);
            // 行グループの行数を取得
            int rowCount = tableRowGroup.getGroupRowCount();
            // 行グループの行数を判定(3行以上の場合は、詳細行有り)
            if (MAIN_HEADER_ROW < rowCount) {

                // 行グループより1番目の行を取得
                IBaseTableRow tablerow = tableRowGroup.getTableRow(0);
                // 1番目の行に詳細行表示ボタン又は詳細行非表示ボタンがある場合
                if (!tablerow.getValueAt(COL_CELL_BUTTON).equals("")) {

                    // 1番目の行より詳細行表示ボタン又は詳細行非表示ボタンを取得
                    BaseButton button = (BaseButton) tablerow.getValueAt(COL_CELL_BUTTON);

                    // 詳細行表示の場合
                    if (!hiddenFlag) {

                        button.setText("▲");
                    } else {

                        button.setText("▼");
                    }
                }

                // データヴューを取得
                //IV-V1-2-1 修正開始
                //BaseTableDataView dataView = (BaseTableDataView) viewTable.getDataView();
                //int viewRowIndex = dataView.getViewRowIndex(tableRowGroup);
                int viewRowIndex = viewTable.getRowIndexView(tableRowGroup);
                //IV-V1-2-1 修正終了
                if (0 <= viewRowIndex) {

                    for (int j = MAIN_HEADER_ROW; j < rowCount; j++) {

                        int index = viewRowIndex + j;
                        // 行グループより行を取得
                        tablerow = tableRowGroup.getTableRow(j);
                        // 行の表示フラグを設定
                        tablerow.setHidden(hiddenFlag);
                        // 行グループの表示フラグを設定
                        //IV-V1-2-1 修正開始
                        //viewTable.setRowHidden(index, tablerow.isHidden());
                        viewTable.setRowHidden(index, tablerow.isHidden(), tableRowGroup, tablerow);
                        sPane.setViewportView(viewTable);
                        //IV-V1-2-1 修正終了
                    }
                }
            }
        }
    }

    /**
     * <p>[概 要] 履歴登録用のリクエストBOを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 履歴登録用のリクエストBO
     */
    public AbstractCsMessage requestMessage() {
        // 処理実行チェック
        if (entryExecFlg) {
            return getSupportInfoEntryChgBO(getSelectRow());

        } else {
            return null;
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
     * <p>[概 要] 親画面を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0143FC 対応により追加。</p>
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
    private void mouseLeftClickActnPerformed(MouseEvent e, EventHistoryDispMultiCL eventHistoryDispMultiCL) {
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

    /**
     * <p>[概 要] 折り返し行のボーダーを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param table 表示テーブル
     * @return 
     * @return テーブルデータ行
     */
    public void setVisibleBorder(BaseTable table, IBaseTableRowGroup group, int rowNum) {
        int viewRowIndex = (table.getRowIndexView(group) + rowNum);
        //IBaseTableRowGroup tableGroup = table.getTableRowGroup(viewRowIndex);
        //IBaseTableRow tablerow = tableGroup.getTableRow(rowNum);
        IBaseTableRow tablerow = table.getTableRow(viewRowIndex);
        for (int j = 0; j < COLUMN_WIDTH.length; j++) {
            MyBevelBorder cellBorder;
            BaseCellStyle cellStyle;
            cellStyle = tablerow.getCellStyleAt(j);
            cellBorder = cellStyle.getBorder();
            cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, 
                cellBorder.isLeftDrawFlag(), false, cellBorder.isRightDrawFlag());
            cellStyle.setBorder(cellBorder);
            tablerow.setCellStyleAt(cellStyle, j);
        }
    }
    // IV-V1-2-1 追加終了
}

/*
 * $Log: EventHistoryDispMultiCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

package jp.co.ntt_f.ops.client.support.support.supportbasic.common;

import java.awt.Color;
// CWK2-0053FC 追加行
import java.awt.event.ActionEvent;
// CWK2-0053FC 追加行
import java.awt.event.ActionListener;
import java.util.ArrayList;
// IV-V1-2-1 削除行
//import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
// IV-V1-2-1 削除行
//import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.swing.BorderFactory;
// IV-V1-2-1 追加開始
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.border.BevelBorder;
// IV-V1-2-1 追加終了
//IV-V1-2-1 削除行
//import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
// IV-V1-2-1 削除開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableCellInfo;
// CWK2-0053FC 追加行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableDataView;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRowGroup;
// CWK2-0053FC 追加行
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRow;
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroup;
// IV-V1-2-1 削除終了
// IV-V1-2-1 追加開始
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableCellRange;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableDataModel;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.MyBevelBorder;
// IV-V1-2-1 追加終了
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
// CWK2-0016PT3 追加行
import jp.co.ntt_f.ops.client.base.util.FontFactory;
// IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
// CWK2-0053FC 追加行
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.ChngShowBtnConstants;
import jp.co.ntt_f.ops.client.support.base.AbstractSupportFrame;
import jp.co.ntt_f.ops.client.support.common.SComTableRowGroupActionListener;
import jp.co.ntt_f.ops.client.support.common.StringSplitter;
import jp.co.ntt_f.ops.common.constants.EKnsaConstants;
import jp.co.ntt_f.ops.common.constants.JohoKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.JohoKbnNmConstants;
import jp.co.ntt_f.ops.common.constants.KaketukeCdConstants;
import jp.co.ntt_f.ops.common.constants.KaketukeNmConstants;
import jp.co.ntt_f.ops.common.constants.KaketukeReCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.RenDenCdConstants;
import jp.co.ntt_f.ops.common.constants.RenEndCdConstants;
import jp.co.ntt_f.ops.common.constants.SyuuriCdConstants;
import jp.co.ntt_f.ops.common.constants.TaiouYusenCdConstants;
import jp.co.ntt_f.ops.common.constants.TokuteiFlgConstants;
import jp.co.ntt_f.ops.common.constants.ZerohouCdConstants;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportBasicOutputBO;
// IV-V1-2-1 削除行
//import jp.co.nttcom.parts.io.MessageHandlingHelper;
// IV-V1-2-1 削除開始
//import com.klg.jclass.table.JCCellRange;
//import com.klg.jclass.table.JCTableEnum;
// IV-V1-2-1 削除終了

/**
 * <p>[概 要] 対応情報一覧テーブルのベースクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
 * <p>[履 歴] 2005/11/15 CWK2-0050PT 対応。
 *            2006/04/27 CWK2-0052 FC,CWK2-0053 FC 対応。
 *            2006/05/19 CWK2-0009FC 対応。
 *            2006/07/10 CWK2-0009PT3, CWK2-0016PT3 対応。
 *            2006/08/16 CWK2-0103MA 対応。
 *            2006/12/20 v2_2-15 変更。
 *            2007/01/15 v2_2-32 変更。</p>
 *            2026/02/24 IV-V1-2-1 変更。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 馬場 宝伯 初版
 * @author 2006/04/27 山中 泉 CWK2-0052 FC,CWK2-0053 FC 対応
 * @author 2006/07/10 山口 優 CWK2-0009PT3 拡縮対応
 * @author 2006/07/10 山口 優 CWK2-0016PT3 特定作業ビル名称太字対応
 * @author 2006/08/16 内海 淳 CWK2-0103MA 対応
 * @author 2006/12/20 田中 正晃 v2_2-15 変更
 * @author 2007/01/15 田中 正晃 v2-2-32 変更
 * @author 2026/02/24 久保田 萌実 IV-V1-2-1 変更
 */
public class BaseSupportInfoListTable extends BaseTable {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BaseSupportInfoListTable.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * ヘッダ部です。
     * createTableHeaderで一部変更している箇所有り
     */
    private static final String[][] COLUMN_HEADER =
        {
            // IV-V1-2-1 修正開始
            //{"対応番号" + ClientUtil.LINE_SEPARATOR + "対応状態"
            //    + ClientUtil.LINE_SEPARATOR + "ＳＣ引継", "優先度", "エリア", "フロア"
            //    + ClientUtil.LINE_SEPARATOR + "設備" + ClientUtil.LINE_SEPARATOR + "号器",
            //    "警報種別" + ClientUtil.LINE_SEPARATOR + "警報内容" + ClientUtil.LINE_SEPARATOR
            //    + "対応分類", "", "対応進捗状況", "", "", "", "", "",
            //    "", "", "記事", "", "停電原因", "集計区分", "ＦＤＣ", "メーカ公開", "",
            //    "対応発行者", "", "対応完了者"},
            {"対応番号", "優先度", "エリア", "フロア", "警報種別", "", "", "", "対応", "進捗", "状況", "",
                "", "", "", "", "", "", "", "", "",
                "", "", ""},
            //{"", "情報区分", "県域", "", "", "発生日時", "０報" + ClientUtil.LINE_SEPARATOR
            //        + "連絡", "電力", "駆付" + ClientUtil.LINE_SEPARATOR + "要請", "", "修理"
            //        + ClientUtil.LINE_SEPARATOR + "措置", "終報"
            //        + ClientUtil.LINE_SEPARATOR + "連絡", "最終"
            //        + ClientUtil.LINE_SEPARATOR + "検査", "資産管理会社", "", "", "", "",
            //    "", "", "対応発行", "", "対応完了", ""},
            {"対応状態", "情報区分", "県域", "設備", "警報内容", "発生日時", "０報", "電力", "駆付", "", 
                "修理", "終報", "最終", "資産管理会社", "記事", "", "停電原因", "集計区分", "ＦＤＣ",
                "メーカ公開", "対応発行", "対応発行者", "対応完了", "対応完了者"},
            //{"", "監視設備", "サービスセンタ", "", "", "復旧日時", "",
            //    "会社", "", "駆付", "", "", "", "資産管理事業所", "", "", "", "", "",
            //    "", "日時", "", "日時", ""},
            {"ＳＣ引継", "監視設備", "サービスセンタ", "号器", "対応分類", "復旧日時", "連絡",
                  "会社", "要請", "駆付", "措置", "連絡", "検査", "資産管理事業所", "", "", "", "", "",
                  "", "日時", "", "日時", ""},
            // IV-V1-2-1 修正終了
            {"", "情報種別", "ビル", "", "", "", "", "連絡", "", "", "", "", "", "",
                "", "", "", "", "", "", "", "", "", ""}
        };

    /**
     * カラムの幅です。
     */
    // IV-V1-2-1 削除開始
    //private static final int[] COLUMN_WIDTH =
    //    {78, 66, 264, 258, 186, 90, 42, 42, 42, 42, 42, 42, 42, 198, 248, 26, 126, 126, 66, 66, 90, 372, 90, 372};
    // IV-V1-2-1 削除終了

    /**
     * カラム数です。
     */
    private static final int COLUMN_COUNT = COLUMN_HEADER[0].length;

    /**
     * ヘッダ部の行数です。
     */
    private static final int HEADER_ROWS = COLUMN_HEADER.length;

    /**
     * グループの最小表示行数です。
     */
    private static final int MIN_ROW_DISP_SIZE = 4;

    /**
     * 表示可能最大行数です。
     */
    private static final int MAX_TABLE_ROW = 100;

    /**
     * データ追加時の改行数です。
     */
    private static final int INCREMENT_GAP = 1;

    /**
     * 改行コードです。
     */
    private static final String NR = ClientUtil.LINE_SEPARATOR;

    /**
     * チェック行ＢＯ格納リストです。
     */
    private List checkBoList = new ArrayList();

    /**
     * 表示データのＢＯリストです。
     */
    private List dataBoList = new ArrayList();

    /**
     * 画面に表示されているＢＯリストです。
     */
    private List displayDataList = new ArrayList();

    /**
     * 表示データの件数です。
     */
    int dataCount = 0;

    /**
     * 隠しボタンマップです。
     */
    Map hiddenButtonMap = new HashMap();

    /**
     * チェックボックスのチェック状態です。
     */
    private Set chkBoxStatusSet;

    /**
     * 隠しボタン状態です。
     */
    private Set hiddenBtnStatusSet;

    /**
     * 対応区分状態です。
     */
    private int taiouJyoutaiFlg = NullValueConstants.INT_NULL;

    /**
     * ＳＣ引継状態です。
     */
    private int scKbn = NullValueConstants.INT_NULL;

    /**
     * チェック行対応ＩＤ格納リストです。
     */
    private ArrayList taiouIdList = new ArrayList();

    /**
     * １行の高さです。
     */
    private static final int ROW_HEIGHT = 21;

    /**
     * 呼び出し元フレームです。
     */
    private AbstractSupportFrame cl = null;

    /**
     * 資産管理会社名称の改行文字数です。
     */
    private static final int SISN_KAI_NM_CHG_LIN = 15;

    /**
     * 資産管理事業所名称の改行文字数です。
     */
    private static final int SISN_JGSH_NM_CHG_LIN = 15;

    /**
     * 対応装置名称の改行文字数です。
     */
    private static final int TAIOU_SOT_NM_CHG_LIN = 40;

    /**
     * ―です。
     */
    private static final String STR_YET = "－";

    /**
     * 中です。
     */
    private static final String STR_EXECUTING = "中";

    /**
     * 完了です。
     */
    private static final String STR_FIN = "完了";

    /**
     * 仮回復です。
     */
    private static final String SUB_RECOVERY = "仮回復";

    /**
     * 本回復です。
     */
    private static final String RECOVERY = "本回復";

    // v2_2-32 追加開始
    /**
     * 対応情報検索一覧機能です。
     */
    private static final String TAIOU_JOHO_KENSAKU_ICHIRAN = "対応情報検索一覧";

    /**
     * 対応情報検索一覧機能ＩＤです。
     */
    private static final String TAIOU_JOHO_KENSAKU_ICHIRAN_ID = "F010200";
    // v2_2-32 追加終了
    // IV-V1-2-1 削除開始
    /**
     * メッセージ出力変数です。
     */
    //private static final MessageHandlingHelper MHH =
    //    MessageHandlerUtil.getMessageHandlingHelper(BaseSupportInfoListTable.class);
    // IV-V1-2-1 削除終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param inputCl 呼び出し元のフレーム
     */
    // IV-V1-2-1 修正開始
    //public BaseSupportInfoListTable(AbstractSupportFrame inputCl) {
    public BaseSupportInfoListTable(AbstractSupportFrame inputCl, BaseTableDataModel model, int[] columnWidth) {
        //super();
        super(model, columnWidth);
        setRowHeight(21);

        // 呼び出し元フレームに引数で指定されたインスタンスを設定します。
        cl = inputCl;

        // テーブルを選択不可にします。
        //setSelectionPolicy(JCTableEnum.SELECT_NONE);
        setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        //setRowSelectionAllowed(false);
        //setColumnSelectionAllowed(false);
        // IV-V1-2-1 修正終了

        // ヘッダ情報を取得
        // v2_2-32 変更開始
        //createTableHeader();
        // IV-V1-2-1 削除行
        //createTableHeader(cl.getFunctionId());
        // v2_2-32 変更終了
    }

    /**
     * <p>[概 要] テーブルを返します。</p>
     * <p>[詳 細] カラムヘッダの設定まで行ってください。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionId 呼び出し元の機能ＩＤ
     */
    // v2_2-32 変更開始
    //private void createTableHeader() {
    // IV-V1-2-1 修正行
    //private void createTableHeader(String functionId) {
    public void createTableHeader(String functionId) {
        // IV-V1-2-1 削除行
        //getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());

        // CWK2-0052 FC 修正開始
        // 固定表示するカラム
//        setFrozenColumns(3);
        // IV-V1-2-1 削除行
        //setFrozenColumns(2);
        // CWK2-0052 FC 修正終了

        // ヘッダ行(複数行のヘッダをグループ化するためにBaseTableRowGroupを用いる)
        BaseTableRowGroup columnHeader = new BaseTableRowGroup(
                COLUMN_COUNT);

        // ボーダーサイド。
        // IV-V1-2-1 修正行
        //int cellBorderSide;
        MyBevelBorder cellBorder = null;

        // セルスタイル
        BaseCellStyle cellStyle;

        // データ行
        BaseTableRow tablerow;

        // v2_2-32 変更開始
        // ヘッダ部を対応情報検索一覧画面の場合にＯＰＣ表示を追加する。
        if (TAIOU_JOHO_KENSAKU_ICHIRAN_ID.equals(functionId)) {
            // IV-V1-2-1 修正開始
            //COLUMN_HEADER[0][0] = "対応番号" + ClientUtil.LINE_SEPARATOR + "対応状態"
            //+ ClientUtil.LINE_SEPARATOR + "ＳＣ引継" + ClientUtil.LINE_SEPARATOR + "ＯＰＣ表示";
            COLUMN_HEADER[0][0] = "対応番号";
            COLUMN_HEADER[1][0] = "対応状態";
            COLUMN_HEADER[2][0] = "ＳＣ引継";
            COLUMN_HEADER[3][0] = "ＯＰＣ表示";
        } else {
            //COLUMN_HEADER[0][0] = "対応番号" + ClientUtil.LINE_SEPARATOR + "対応状態"
            //+ ClientUtil.LINE_SEPARATOR + "ＳＣ引継";
            COLUMN_HEADER[0][0] = "対応番号";
            COLUMN_HEADER[1][0] = "対応状態";
            COLUMN_HEADER[2][0] = "ＳＣ引継";
        }
        // IV-V1-2-1 修正終了
        // v2_2-32 変更終了

        for (int i = 0; i < HEADER_ROWS; i++) {

            // カラム数を指定して、行のインスタンスを作成
            tablerow = new BaseTableRow(COLUMN_COUNT);

            for (int j = 0; j < COLUMN_COUNT; j++) {
                tablerow.setHeight(ROW_HEIGHT);

                // 行オブジェクトにテキストを設定
                tablerow.setValueAt(COLUMN_HEADER[i][j], j);

                // セルスタイルを作成し以下設定する。
                cellStyle = new BaseCellStyle();

                // CWK2-0053 FC追加開始
                // 1行14列目の場合("▲")
                if (i == 1 && j == 15) {

                    // 全詳細行非表示ボタンを生成
                    BaseButton buttonAllHidden = new BaseButton(ChngShowBtnConstants.TEXT_HIDDEN);
                    buttonAllHidden.setSize(ChngShowBtnConstants.HEAD_BTN_HEIGHT,
                            ChngShowBtnConstants.HEAD_BTN_WIDTH);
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
                // 2行14列目の場合("▼")
                } else if (i == 2 && j == 15) {

                    // 全詳細行表示ボタンを生成
                    BaseButton buttonAllShow = new BaseButton(ChngShowBtnConstants.TEXT_SHOW);
                    buttonAllShow.setSize(ChngShowBtnConstants.HEAD_BTN_HEIGHT,
                            ChngShowBtnConstants.HEAD_BTN_WIDTH);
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
                // CWK2-0053 FC追加終了

                // カラムのボーダー設定変数
                // IV-V1-2-1 削除行
                //cellBorderSide = 0;

                // CWK2-0053FC 修正開始
//                cellBorderSide = cellBorderSide
//                        | JCTableEnum.BORDERSIDE_LEFT
//                        | JCTableEnum.BORDERSIDE_RIGHT;
                // IV-V1-2-1 修正開始
                //if (j == 14) {
                if ((j == 6 && i == 0) || j == 14) {

                    // 6列目の1行目、14列目のセルの左側にのみボーダーを設定
                    //cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_LEFT;
                    cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, false, false);
                //} else if (j == 15) {
                } else if ((j == 12 && i == 0) || j == 15) {
                    // 6列目の1行目、もしくは15列目のセルの右側にのみボーダーを設定
                    //cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_RIGHT;
                    cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, false, false, true);
                } else if (j >= 7 && j <= 11 && i == 0){
                    //7~11列目の1行目のみセルの左右のボーダーを非表示
                    cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, false, false, false);
                } else {
                    // 左右のボーダーを設定
                    //cellBorderSide = cellBorderSide
                    //        | JCTableEnum.BORDERSIDE_LEFT
                    //        | JCTableEnum.BORDERSIDE_RIGHT;
                    cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, false, true);
                }
                // CWK2-0053FC 修正終了

                // 上下のボーダー有り。
                if (i == 0) {
                    //cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_TOP;
                    cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, 
                        cellBorder.isLeftDrawFlag(), false, cellBorder.isRightDrawFlag());
                    //結合セルのボーダー設定です。
                    //if (j == 0 || j == 3 || j == 4 || j == 6 || j == 7 || j == 8 || j == 9 || j == 10 || j == 11
                    //    || j == 12 || j == 14 || j == 16 || j == 17 || j == 18 || j == 19 || j == 21 || j == 23) {
                    if (j == 6 || j == 7 || j == 8 || j == 9 || j == 10 || j == 11 || j == 12) {
                        //cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_BOTTOM;
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, 
                            cellBorder.isLeftDrawFlag(), true, cellBorder.isRightDrawFlag());
                    }

                } else if (i == 1) {

                    //if (j == 6 || j == 8 || j == 10 || j == 11 || j == 12) {
                    if (j == 6 || j == 7 || j == 8 || j == 9 || j == 10 || j == 11 || j == 12) {
                        //cellBorderSide = cellBorderSide
                        //                | JCTableEnum.BORDERSIDE_BOTTOM
                        //                | JCTableEnum.BORDERSIDE_TOP;
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, 
                            cellBorder.isLeftDrawFlag(), false, cellBorder.isRightDrawFlag());
                    //} else if (j == 7 || j == 9) {
                        //cellBorderSide = cellBorderSide
                        //                | JCTableEnum.BORDERSIDE_TOP;
                    }

                } else if (i == 3) {

                    //cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_BOTTOM;
                    cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, 
                        cellBorder.isLeftDrawFlag(), true, cellBorder.isRightDrawFlag());
                }

                // カラムヘッダセルのボーダーサイド設定
                //cellStyle.setCellBorderSides(cellBorderSide);
                cellStyle.setBorder(cellBorder);
                // IV-V1-2-1 修正終了

                // セルの編集不可に設定。
                cellStyle.setEditable(false);

                // セルボーダーの参考
                // くぼんで表示されるボーダーを作成。 JCTableEnum.BORDER_ETCHED_IN
                // 浮き出して表示されるボーダーを作成。JCTableEnum.BORDER_ETCHED_OUT
                // 内部のセルおよびラベルがくぼんで表示されるフレームボーダーを作成。 JCTableEnum.BORDER_FRAME_IN
                // 内部のセルおよびラベルがくぼんで表示されるボーダーを作成。 JCTableEnum.BORDER_IN
                // 内部のセルおよびラベルが浮き出して表示されるフレームボーダーを作成。
                // JCTableEnum.BORDER_FRAME_OUT
                // 内部のセルおよびラベルが浮き出して表示されるボーダーを作成。 JCTableEnum.BORDER_OUT
                // 凹凸のないフレームボーダーを作成。 JCTableEnum.BORDER_PLAIN
                // 幅の細いフレームボーダーを作成。 JCTableEnum.BORDER_THIN
                // フレームボーダーを表示しない（デフォルト）。 JCTableEnum.BORDER_NONE

                // タイトルの位置を中央に設定。
                // IV-V1-2-1 修正開始
                //cellStyle.setHorizontalAlignment(JCTableEnum.CENTER);
                //cellStyle.setVerticalAlignment(JCTableEnum.CENTER);
                cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
                cellStyle.setVerticalAlignment(SwingConstants.CENTER);
                // IV-V1-2-1 修正終了
                // IV-V1-2-1 追加開始
                if (j == 8 && i == 0) {
                    cellStyle.setHorizontalAlignment(SwingConstants.RIGHT);
                } else if (j == 10 && i == 0) {
                    cellStyle.setHorizontalAlignment(SwingConstants.LEFT);
                }
                // IV-V1-2-1 追加終了
                // スタイルをセット
                tablerow.setCellStyleAt(cellStyle, j);
            }

            // 作成した行をヘッダーに設定
            columnHeader.addTableRow(tablerow);
        }
        // テーブルにヘッダを追加します。
        // IV-V1-2-1 修正行
        //setColumnHeader(columnHeader, COLUMN_WIDTH);
        setColumnHeader(columnHeader);

        // ヘッダー部のセルの結合です。
        // IV-V1-2-1 削除開始
        //addSpannedRange(new JCCellRange(0, 0, 3, 0));
        //addSpannedRange(new JCCellRange(0, 3, 3, 3));
        //addSpannedRange(new JCCellRange(0, 4, 3, 4));
        //addSpannedRange(new JCCellRange(0, 6, 0, 12));
        //addSpannedRange(new JCCellRange(1, 6, 3, 6));
        //addSpannedRange(new JCCellRange(1, 8, 3, 8));
        //addSpannedRange(new JCCellRange(1, 10, 3, 10));
        //addSpannedRange(new JCCellRange(1, 11, 3, 11));
        //addSpannedRange(new JCCellRange(1, 12, 3, 12));
        // CWK2-0053FC 修正開始
//        addSpannedRange(new JCCellRange(0, 14, 3, 15));
        //addSpannedRange(new JCCellRange(0, 14, 3, 14));
        // CWK2-0053FC 修正終了
        //addSpannedRange(new JCCellRange(0, 16, 3, 16));
        //addSpannedRange(new JCCellRange(0, 17, 3, 17));
        //addSpannedRange(new JCCellRange(0, 18, 3, 18));
        //addSpannedRange(new JCCellRange(0, 19, 3, 19));
        //addSpannedRange(new JCCellRange(0, 21, 3, 21));
        //addSpannedRange(new JCCellRange(0, 23, 3, 23));
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] テーブルを作成します。</p>
     * <p>[詳 細] 現在のテーブル情報をクリアした後、引数で指定されたリストを元にテーブルを再構築します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param resultList 検索結果
     * @param title 呼び出し機能タイトル
     */
    // v2_2-32 変更開始
    //public void createTableData(List resultList) {
    public void createTableData(List resultList, String title) {

        // 引数がＮＵＬＬの場合：空のリストを設定します。
        if (resultList == null) {
            resultList = new ArrayList();
        }

        /*
         * テーブル情報の削除
         */
        // スパンレンジ（セルの結合情報）を全て削除します。
        // IV-V1-2-1 削除開始
        //Collection con = this.getSpannedRanges();

        //if (con != null) {
        //    Iterator itr = con.iterator();
        //    while (itr.hasNext()) {
        //        JCCellRange range = ( JCCellRange )itr.next();
        //        this.removeSpannedRange(range);
        //    }
        //}
        // IV-V1-2-1 削除終了
        // すべてのデータを削除します。
        removeAllData();
        // チェックボックス格納リストを初期化します。
        clearSelection();
        taiouIdList.clear();
        hiddenButtonMap.clear();


        /*
         * テーブルの再構築
         */
        // 検索結果のリストを表示データのＢＯリストに設定します。
        dataBoList = (ArrayList)resultList;

        // IV-V1-2-1 削除行
        //getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());

        // CWK2-0053 FC 修正開始
//        setFrozenColumns(3);
        // IV-V1-2-1 削除行
        //setFrozenColumns(2);
        // CWK2-0053 FC 修正終了

        // 行グループＢＯです。
        SupportBasicOutputBO boRowGroup = null;

        // 行グループ格納用です。
        List tableRows = new ArrayList(resultList.size());
        dataCount = 0;
        displayDataList.clear();

        // 検索結果レコードの件数分、行グループを取得
        for (int i = 0; i < resultList.size(); i++) {
            // 検索結果レコードから行グループＢＯを取得します。
            boRowGroup = (SupportBasicOutputBO)resultList.get(i);
            // 行グループＢＯをテーブルに追加します。
            tableRows.add(getRowGroup(boRowGroup, title));
        }

        // 行グループをテーブルに追加します。
        addTableRowGroups(tableRows);

        // セルの結合を行います。
        // ヘッダー部のセルの結合です。
        // IV-V1-2-1 削除開始
        //addSpannedRange(new JCCellRange(0, 0, 3, 0));
        //addSpannedRange(new JCCellRange(0, 3, 3, 3));
        //addSpannedRange(new JCCellRange(0, 4, 3, 4));
        //addSpannedRange(new JCCellRange(0, 6, 0, 12));
        //addSpannedRange(new JCCellRange(1, 6, 3, 6));
        //addSpannedRange(new JCCellRange(1, 8, 3, 8));
        //addSpannedRange(new JCCellRange(1, 10, 3, 10));
        //addSpannedRange(new JCCellRange(1, 11, 3, 11));
        //addSpannedRange(new JCCellRange(1, 12, 3, 12));
        // CWK2-0053 FC 修正開始
//        addSpannedRange(new JCCellRange(0, 14, 3, 15));
        //addSpannedRange(new JCCellRange(0, 14, 3, 14));
        // CWK2-0053 FC 修正終了
        //addSpannedRange(new JCCellRange(0, 16, 3, 16));
        //addSpannedRange(new JCCellRange(0, 17, 3, 17));
        //addSpannedRange(new JCCellRange(0, 18, 3, 18));
        //addSpannedRange(new JCCellRange(0, 19, 3, 19));
        //addSpannedRange(new JCCellRange(0, 21, 3, 21));
        //addSpannedRange(new JCCellRange(0, 23, 3, 23));
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] デフォルトコンストラクタです。</p>
     * <p>[詳 細] 引数なしのインスタンス化を防止します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    // IV-V1-2-1 削除開始
    //private BaseSupportInfoListTable() {
    //}
    // IV-V1-2-1 削除終了

    /**
     * <p>[概 要] テーブルに行グループを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param boRowGroup 行グループＢＯ
     * @param title 呼び出し機能タイトル
     * @return 生成された行グループ
     */
    // v2_2-32 変更開始
    //private BaseTableRowGroup getRowGroup(SupportBasicOutputBO boRowGroup) {
    private BaseTableRowGroup getRowGroup(SupportBasicOutputBO boRowGroup, String title) {
        // 行グループです。
        BaseTableRowGroup rowGroup = null;
        // データ行（単行）です。
        BaseTableRow tablerow = null;
        // セルスタイルです。
        BaseCellStyle cellStyle = null;
        // 対応基本ＩＤ。
        long taiouId = NullValueConstants.LONG_NULL;
        // ボーダーサイド。
        // IV-V1-2-1 修正行
        //int cellBorderSide = NullValueConstants.INT_NULL;
        MyBevelBorder cellBorder = null;
        // 行グループの行数です。
        int rowSize = NullValueConstants.INT_NULL;
        // 記事（４００）の表示用配列です。
        String[] kiji400 = null;
        // 記事（４００）の表示行数です。
        int kijiSize = NullValueConstants.INT_NULL;
        // ビルランク名称です。
        String strBillrankNm = null;
        // 発生日時です。
        String strHatuDt = null;
        // 警報日時識別（発生）です。
        int keihodtHaSbt = NullValueConstants.INT_NULL;
        // 対応発行日時です。
        String strTaiouHakkouMdt = null;
        // 対応完了日時です。
        String strTaiouKanMdt = null;
        // 復旧日時です。
        String strHukuDt = null;
        // 警報日時識別（復旧）です。
        int keihodtFuSbt = NullValueConstants.INT_NULL;
        // 情報区分ＣＤです。
        int johokbnCd = NullValueConstants.INT_NULL;
        // 情報区分です。
        String strJohokbn = null;
        // 監視設備です。
        String strKanshiStb = null;
        // 号器です。
        int goki = NullValueConstants.INT_NULL;
        // 資産管理会社名称（ビル）です。
        String strSisnkaiNm = null;
        // 資産管理会社名称（設備）です。
        String strSisnkaiTaNm = null;
        // 資産管理会社名称の表示数超過文字列です。
        String strSisnkaiNmOverStr = null;
        // 資産管理事業所名称です。
        String strSisnjgshNm = null;
        // 資産管理事業所名称の表示数超過文字列です。
        String strSisnjgshNmOverStr = null;
        // 対応装置名称です。
        String strTaiouSotNm = null;
        // 対応装置名称の表示数超過文字列です。
        String strTaiouSotNmOverStr = null;
        // 警報種別ＣＤです。
        int keihousbtCd = NullValueConstants.INT_NULL;
        // ０報連絡状態ＣＤです。
        int zerohouCd = NullValueConstants.INT_NULL;
        // 電力会社連絡状態ＣＤです。
        int renDenCd = NullValueConstants.INT_NULL;
        // 駆付要請状態ＣＤです。
        int kaketukeReCd = NullValueConstants.INT_NULL;
        // 駆付状態ＣＤです。
        int kaketukeCd = NullValueConstants.INT_NULL;
        // 修理措置状態ＣＤです。
        int syuuriCd = NullValueConstants.INT_NULL;
        // 終報連絡状態ＣＤです。
        int renEndCd = NullValueConstants.INT_NULL;
        // 最終検査状態ＣＤです。
        int eknsaCd = NullValueConstants.INT_NULL;
        //CWK2-0103MA 削除開始
        //// 警報継続中フラグです。
        //int keizokuFlg = NullValueConstants.INT_NULL;
        //CWK2-0103MA 削除終了
        // 対応優先ＣＤです。
        int taiouYusenCd = NullValueConstants.INT_NULL;
        // 特定作業フラグです。
        int strTokuteiFlg = NullValueConstants.INT_NULL;

        // 記事（４００）の表示用配列・記事（４００）の表示行数を取得します。
        if (boRowGroup.getKiji400() == null) {
            kijiSize = 0;
        } else {
            kiji400 = StringSplitter.split(boRowGroup.getKiji400(), 40, NR);
            kijiSize = kiji400.length;
        }

        // 記事（４００）より行グループの行数を取得します。
        if (kijiSize <= MIN_ROW_DISP_SIZE) {
            // 最小表示行数（４行）を指定します。
            rowSize = MIN_ROW_DISP_SIZE;
        } else {
            rowSize = kijiSize;
        }

        // ＢＯから編集対象項目を全て取得します。
        taiouId = boRowGroup.getTaiouId();
        // ビルランク名称を取得します。
        strBillrankNm = StringUtil.toEmptyString(boRowGroup.getBlrankNm());
        // 発生日時を取得します。
        strHatuDt = StringUtil.toEmptyString(convTimeStamp(boRowGroup.getHatuDt()));
        // 警報日時識別（発生）を取得します。
        keihodtHaSbt = boRowGroup.getKeihodtHaSbt();
        // 対応発行日時を取得します。
        strTaiouHakkouMdt = StringUtil.toEmptyString(convTimeStamp(boRowGroup.getTaiouHakkouMdt()));
        // 対応完了日時を取得します。
        strTaiouKanMdt = StringUtil.toEmptyString(convTimeStamp(boRowGroup.getTaiouKanMdt()));
        // 復旧日時を取得します。
        strHukuDt = StringUtil.toEmptyString(convTimeStamp(boRowGroup.getHukuDt()));
        // 警報日時識別（復旧）を取得します。
        keihodtFuSbt = boRowGroup.getKeihodtFuSbt();
        // 情報区分ＣＤを取得します。
        johokbnCd = boRowGroup.getJohokbnCd();
        // 号器を取得します。
        goki = boRowGroup.getGoki();
        // 資産管理会社名称（ビル）を取得します。
        strSisnkaiNm = StringUtil.toEmptyString(boRowGroup.getSisnkaiNm());
        // 資産管理会社名称（設備）を取得します。
        strSisnkaiTaNm = StringUtil.toEmptyString(boRowGroup.getSisnkaiTaNm());
        // 資産管理事業所名称を取得します。
        strSisnjgshNm = StringUtil.toEmptyString(boRowGroup.getSisnjgshNm());
        // 対応装置名称を取得します。
        strTaiouSotNm = StringUtil.toEmptyString(boRowGroup.getTaiouSotNm());
        // 警報種別ＣＤを取得します。
        keihousbtCd = boRowGroup.getKeihousbtCd();
        // ０報連絡状態ＣＤを取得します。
        zerohouCd = boRowGroup.getZerohouCd();
        // 電力会社連絡状態ＣＤを取得します。
        renDenCd = boRowGroup.getRenDenCd();
        // 駆付要請状態ＣＤを取得します。
        kaketukeReCd = boRowGroup.getKaketukeReCd();
        // 駆付状態ＣＤを取得します。
        kaketukeCd = boRowGroup.getKaketukeCd();
        // 修理措置状態ＣＤを取得します。
        syuuriCd = boRowGroup.getSyuuriCd();
        // 終報連絡状態ＣＤを取得します。
        renEndCd = boRowGroup.getRenEndCd();
        // 最終検査状態ＣＤを取得します。
        eknsaCd = boRowGroup.getEknsaCd();
        //CWK2-0103MA 削除開始
        //// 警報継続中フラグを取得します。
        //keizokuFlg = boRowGroup.getKeizokuFlg();
        //CWK2-0103MA 削除終了
        // 対応優先ＣＤを取得します。
        taiouYusenCd = boRowGroup.getTaiouYusenCd();
        // 特定作業フラグを取得します。
        strTokuteiFlg = boRowGroup.getTokuteiFlg();

        // 列数・行数を指定し、行グループを作成します。
        rowGroup = new BaseTableRowGroup(COLUMN_COUNT, MAX_TABLE_ROW, INCREMENT_GAP);

        // 記事詳細の非表示フラグ
        boolean hiddenFlg = false;
        // 全行表示・非表示フラグ
        boolean allVisible = true;
        if (scKbn != NullValueConstants.INT_NULL) {
            if (boRowGroup.getScHikitugiFlg() != scKbn) {
                allVisible = false;
            }
        }
        if (taiouJyoutaiFlg != NullValueConstants.INT_NULL) {
            if (boRowGroup.getTaiouJyoutai() != taiouJyoutaiFlg) {
                allVisible = false;
            }
        }
        dataCount = dataCount + ((allVisible) ? 1 : 0);
        if (allVisible) {
            displayDataList.add(boRowGroup);
        }


        /*
         * BOから行グループにデータを反映
         */
        // 行グループの行数ごとに移行します。
        for (int i = 0; i < rowSize; i++) {
            //カラム数を指定して、行のインスタンスを作成
            tablerow = new BaseTableRow(COLUMN_COUNT);
            tablerow.setHeight(ROW_HEIGHT);

            // １行目の移行処理です。
            if (i == 0) {
                //----------その他データの設定です。----------
                // 対応番号：（対応番号）
                tablerow.setValueAt(boRowGroup.getTaiouNo(), 0);
                // 優先度：（優先度）
                tablerow.setValueAt(boRowGroup.getTaiouYusenNm(), 1);
                // ブロック支店名称：（エリア）
                tablerow.setValueAt(boRowGroup.getSitenNm(), 2);
                // 設置フロア名称（混在）：（フロア）
                tablerow.setValueAt(boRowGroup.getFloorTaNm(), 3);
                // 警報種別名称：（警報種別）
                tablerow.setValueAt(StringUtil.toEmptyString(boRowGroup.getKeihousbtNm())
                                    + StringUtil.toEmptyString(boRowGroup.getKyoyuFlgNm()), 4);

                // 発生日時：（発生日時）
                tablerow.setValueAt(returnDate(strHatuDt, keihodtHaSbt), 5);

                // 資産管理会社名称：（資産管理会社）
                if (strSisnkaiTaNm != null && strSisnkaiTaNm.getBytes().length > SISN_KAI_NM_CHG_LIN * 2) {
                    // 資産管理会社名称の表示数超過文字列に１５文字以降を設定します。
                    String[] sinsan = StringSplitter.split(strSisnkaiTaNm, SISN_KAI_NM_CHG_LIN * 2);
                    strSisnkaiTaNm = sinsan[0];
                    strSisnkaiNmOverStr = sinsan[1];
                }
                tablerow.setValueAt(strSisnkaiTaNm, 13);

                // 記事（４００）：記事
                if (i < kijiSize) {
                    tablerow.setValueAt(kiji400[i], 14);
                }

                // 全詳細行表示ボタン(▼ボタン)
                // グループの最小表示行数が記事の行数未満の場合
                //      ：全詳細行表示ボタンを表示します。
                if (MIN_ROW_DISP_SIZE < kijiSize) {
                    String buttonText = SComTableRowGroupActionListener.NARROW_DOWN_TEXT;
                    // CWK2-0009PT3 修正行
//                    if (hiddenBtnStatusSet != null && hiddenBtnStatusSet.contains(new Long(taiouId))) {
                    if (hiddenBtnStatusSet == null || (hiddenBtnStatusSet != null
                            && !hiddenBtnStatusSet.contains(new Long(taiouId)))) {
                        buttonText = SComTableRowGroupActionListener.OPEN_UP_TEXT;
                        hiddenFlg = true;
                    }
                    // 全詳細行非表示ボタンを生成
                    BaseButton buttonAllHidden = new BaseButton(buttonText);
                    buttonAllHidden.setBorder(BorderFactory.createEmptyBorder());
                    buttonAllHidden.setOpaque(false);

                    // ボタンのアクションを追加
                    buttonAllHidden.addActionListener(new SComTableRowGroupActionListener(
                            rowGroup, buttonAllHidden, MIN_ROW_DISP_SIZE, this, 15, false));

                    // 全詳細行非表示ボタンのサイズを設定
                    buttonAllHidden.setSize(26, 20);
                    // パネルをアイテムに設置
                    tablerow.setValueAt(buttonAllHidden, 15);
                    hiddenButtonMap.put(new Long(taiouId), buttonAllHidden);
                }

                // 停電原因名称：（停電原因）
                tablerow.setValueAt(boRowGroup.getTidenGein(), 16);
                // 集計区分：（集計区分）
                tablerow.setValueAt(boRowGroup.getSyukeiKbn(), 17);
                // 故障カード有無フラグ名称：（ＦＤＣ）
                tablerow.setValueAt(boRowGroup.getTcardUmFlgNm(), 18);
                // 情報公開フラグ名称：（メーカ公開）
                tablerow.setValueAt(boRowGroup.getJohosbtFlgNm(), 19);

                // 対応発行日時：（対応発行日時）
                tablerow.setValueAt(returnDate(strTaiouHakkouMdt, 1), 20);

                // 会社名（対応発行）：（対応発行者）
                String jisya = boRowGroup.getTaiouHakkouKnm();
                if (jisya == null || jisya.length() < 1) {
                    jisya = STR_YET;
                }
                tablerow.setValueAt(jisya, 21);

                // 対応完了日時：（対応完了日時）
                tablerow.setValueAt(returnDate(strTaiouKanMdt, 1), 22);

                // 会社名（対応完了）：（対応完了者）
                tablerow.setValueAt(boRowGroup.getTaiouEndKnm(), 23);
                tablerow.setHidden(!allVisible);

            // ２行目の移行処理です。
            } else if (i == 1) {
                // 対応状態名称：（対応状態）
                tablerow.setValueAt(boRowGroup.getTaiouJyoutaiNm(), 0);

                // 情報区分ＣＤ：（情報区分）
                if (johokbnCd == JohoKbnCdConstants.BL_MONITOR_ON) {
                    strJohokbn = JohoKbnNmConstants.STR_BL;
                    strKanshiStb = JohoKbnNmConstants.STR_MONITOR_ON;

                } else if (johokbnCd == JohoKbnCdConstants.BL_MONITOR_OFF) {
                    strJohokbn = JohoKbnNmConstants.STR_BL;
                    strKanshiStb = JohoKbnNmConstants.STR_MONITOR_OFF;

                } else if (johokbnCd == JohoKbnCdConstants.EXBIZ_MONITOR_ON) {
                    strJohokbn = JohoKbnNmConstants.STR_EXBIZ;
                    strKanshiStb = JohoKbnNmConstants.STR_MONITOR_ON;

                } else if (johokbnCd == JohoKbnCdConstants.EXBIZ_MONITOR_OFF) {
                    strJohokbn = JohoKbnNmConstants.STR_EXBIZ;
                    strKanshiStb = JohoKbnNmConstants.STR_MONITOR_OFF;
                } else {
                    strJohokbn = "";
                    strKanshiStb = "";
                }
                tablerow.setValueAt(strJohokbn, 1);

                // 県域支店名称：（県域）
                tablerow.setValueAt(boRowGroup.getEigyoNm(), 2);

                // 対応装置名称：（設備）
                if (strTaiouSotNm.getBytes().length > TAIOU_SOT_NM_CHG_LIN) {
                    // 対応装置名称が指定バイト数を超えていた場合、分割します。
                    String[] splitTaiouSoti = StringSplitter.split(strTaiouSotNm, TAIOU_SOT_NM_CHG_LIN);

                    // 対応装置名称の前半文字列を設定します。
                    strTaiouSotNm = splitTaiouSoti[0];

                    if (splitTaiouSoti.length == 2) {
                        // 対応装置名称の後半文字列を設定します。
                        strTaiouSotNmOverStr = splitTaiouSoti[1];
                    } else if (splitTaiouSoti.length == 3) {
                        // 対応装置名称の後半文字列を設定します。
                        strTaiouSotNmOverStr = splitTaiouSoti[1] + splitTaiouSoti[2];
                    }
                }
                tablerow.setValueAt(strTaiouSotNm, 3);

                // 警報内容名称（混在）：（警報内容）
                tablerow.setValueAt(boRowGroup.getKeihouTaNm(), 4);

                // 発生日時：（発生日時）
                tablerow.setValueAt(returnTime(strHatuDt, keihodtHaSbt), 5);

                // ０報連絡進捗数：（０報連絡）
                if (zerohouCd != ZerohouCdConstants.YET
                    && zerohouCd != NullValueConstants.INT_NULL) {
                    tablerow.setValueAt(formatFraction(boRowGroup.getZerohouE(), boRowGroup.getZerohouSu()), 6);
                }

                // 終報連絡状態ＣＤ：（終報連絡）
                if (renEndCd != RenEndCdConstants.YET
                    && renEndCd != NullValueConstants.INT_NULL) {
                    tablerow.setValueAt(formatFraction(boRowGroup.getRenEndE(), boRowGroup.getZerohouSu()), 11);
                }

                // 資産管理会社名称の表示数超過文字列：（資産管理会社）
                tablerow.setValueAt(strSisnkaiNmOverStr, 13);

                // 記事（４００）：記事
                if (i < kijiSize) {
                    tablerow.setValueAt(kiji400[i], 14);
                }

                // 対応発行日時：（対応発行日時）
                tablerow.setValueAt(returnTime(strTaiouHakkouMdt, 1), 20);

                // 部署名（対応発行）：（対応発行者）
                String jibmn = boRowGroup.getTaiouHakkouBnm();
                if (jibmn == null || jibmn.length() < 1) {
                    jibmn = STR_YET;
                }
                tablerow.setValueAt(jibmn, 21);

                // 対応完了日時：（対応完了日時）
                tablerow.setValueAt(returnTime(strTaiouKanMdt, 1), 22);

                // 部署名（対応完了）：（対応完了者）
                tablerow.setValueAt(boRowGroup.getTaiouEndBnm(), 23);
                tablerow.setHidden(!allVisible);

            // ３行目の移行処理です。
            } else if (i == 2) {
                // ＳＣ引継フラグ名：（ＳＣ引継ぎ）
                tablerow.setValueAt(boRowGroup.getScHikitugiFlgNm(), 0);
                // 情報区分ＣＤ：（監視設備）
                tablerow.setValueAt(strKanshiStb, 1);
                // サービスセンタ名称：（サービスセンタ）
                tablerow.setValueAt(boRowGroup.getScNm(), 2);

                // 監視装置名称（個別）：（設備）
                // 対応装置名称の表示数超過文字列がＮＵＬＬの場合：監視装置名称（個別）を表示
                if (strTaiouSotNmOverStr == null) {
                    tablerow.setValueAt(boRowGroup.getSotNm2(), 3);
                // その他の場合：対応装置名称の表示数超過文字列を表示
                } else {
                    tablerow.setValueAt(strTaiouSotNmOverStr, 3);
                }

                // 対応分類名称：（対応分類）
                tablerow.setValueAt(boRowGroup.getTaioubunruiNm(), 4);

                // 復旧日時：（復旧日時）
                tablerow.setValueAt(returnDate(strHukuDt, keihodtFuSbt), 5);

                // ０報連絡状態ＣＤ：（０報連絡）
                if (zerohouCd == ZerohouCdConstants.YET || zerohouCd == NullValueConstants.INT_NULL) {
                    tablerow.setValueAt(STR_YET, 6);
                } else if (zerohouCd == ZerohouCdConstants.EXECUTING) {
                    tablerow.setValueAt(STR_FIN, 6);
                } else if (zerohouCd == ZerohouCdConstants.FIN) {
                    tablerow.setValueAt(STR_FIN, 6);
                }

                // 電力会社連絡状態ＣＤ：（電力会社連絡）
                if (renDenCd == RenDenCdConstants.FIN) {
                    tablerow.setValueAt(STR_FIN, 7);
                } else {
                    tablerow.setValueAt(STR_YET, 7);
                }

                // 駆付要請状態ＣＤ：（駆付要請）
                if (kaketukeReCd == KaketukeReCdConstants.FIN) {
                    tablerow.setValueAt(STR_FIN, 8);
                } else {
                    tablerow.setValueAt(STR_YET, 8);
                }

                // 駆付状態ＣＤ：（駆付）
                if (kaketukeCd == KaketukeCdConstants.EXECUTING) {
                    tablerow.setValueAt(KaketukeNmConstants.STR_EXECUTING, 9);
                } else if (kaketukeCd == KaketukeCdConstants.FIN) {
                    tablerow.setValueAt(STR_FIN, 9);
                } else {
                    tablerow.setValueAt(STR_YET, 9);
                }

                // 修理措置状態ＣＤ：（修理措置）
                if (syuuriCd == SyuuriCdConstants.EXECUTING) {
                    tablerow.setValueAt(STR_EXECUTING, 10);
                } else if (syuuriCd == SyuuriCdConstants.SUB_RECOVERY) {
                    tablerow.setValueAt(SUB_RECOVERY, 10);
                } else if (syuuriCd == SyuuriCdConstants.RECOVERY) {
                    tablerow.setValueAt(RECOVERY, 10);
                } else {
                    tablerow.setValueAt(STR_YET, 10);
                }

                // 終報連絡状態ＣＤ：（終報連絡）
                if (renEndCd == RenEndCdConstants.YET || renEndCd == NullValueConstants.INT_NULL) {
                    tablerow.setValueAt(STR_YET, 11);
                } else if (renEndCd == RenEndCdConstants.EXECUTING) {
                    tablerow.setValueAt(STR_FIN, 11);
                } else if (renEndCd == RenEndCdConstants.FIN) {
                    tablerow.setValueAt(STR_FIN, 11);
                }

                // 最終検査状態ＣＤ：（最終検査）
                if (eknsaCd == EKnsaConstants.FIN) {
                    tablerow.setValueAt(STR_FIN, 12);
                } else {
                    tablerow.setValueAt(STR_YET, 12);
                }

                // 資産管理事業所名称（設備）：（資産管理事業所）
                if (strSisnjgshNm != null && strSisnjgshNm.getBytes().length > SISN_JGSH_NM_CHG_LIN * 2) {
                    // 資産管理会社名称の表示数超過文字列に１５文字以降を設定します。
                    String[] sinsanj = StringSplitter.split(strSisnjgshNm, SISN_JGSH_NM_CHG_LIN * 2);
                    strSisnjgshNm = sinsanj[0];
                    strSisnjgshNmOverStr = sinsanj[1];
                }
                tablerow.setValueAt(strSisnjgshNm, 13);

                // 記事（４００）：記事
                if (i < kijiSize) {
                    tablerow.setValueAt(kiji400[i], 14);
                }

                // 担当者（対応発行）：（対応発行者）
                String taiouNm = boRowGroup.getTaiouHakkouNm();
                if (taiouNm == null || taiouNm.length() < 1) {
                    taiouNm = STR_YET;
                }
                tablerow.setValueAt(taiouNm, 21);
                // 担当者（対応完了）：（対応完了者）
                tablerow.setValueAt(boRowGroup.getTaiouEndNm(), 23);
                tablerow.setHidden(!allVisible);

            // ４行目の移行処理です。
            } else if (i == 3) {
                // v2_2-32 追加開始
                if (TAIOU_JOHO_KENSAKU_ICHIRAN.equals(title)) {
                    // ＯＰＣ表示有無：（ＯＰＣ表示）
                    tablerow.setValueAt(boRowGroup.getOpcHyoujiNm(), 0);
                }
                // v2_2-32 追加終了
                // 情報種別名称：（情報種別）
                tablerow.setValueAt(boRowGroup.getJohosbtNm(), 1);

                // ビルランク名称＋ビル名称（混在）：（ビル）
                if (strBillrankNm.equals("　")) {
                    strBillrankNm = "";
                }
                tablerow.setValueAt(strBillrankNm + StringUtil.toEmptyString(boRowGroup.getBillTaNm()), 2);

                // 号器：（号器）
                // 号器が空だった場合：空文字を表示します。
                if (goki == NullValueConstants.INT_NULL) {
                    tablerow.setValueAt("－", 3);
                } else {
                    tablerow.setValueAt(String.valueOf(goki), 3);
                }

                // 復旧日時：（復旧日時）
                tablerow.setValueAt(returnTime(strHukuDt, keihodtFuSbt), 5);

                // 資産管理事業所名称の表示数超過文字列：（資産管理事業所）
                tablerow.setValueAt(strSisnjgshNmOverStr, 13);

                // 記事（４００）：記事
                if (i < kijiSize) {
                    tablerow.setValueAt(kiji400[i], 14);
                }
                tablerow.setHidden(!allVisible);

            // ４行目以降の処理です。
            } else {
                // ４行目以降を非表示にします。
                tablerow.setHidden(hiddenFlg || !allVisible);
                // 記事（４００）のデータ移行処理です。
                tablerow.setValueAt(kiji400[i], 14);
            }

            // セルスタイルの設定を行います。
            for (int j = 0; j < COLUMN_COUNT; j++) {
                // セルスタイルを作成し以下設定します。
                cellStyle = new BaseCellStyle();
                // カラムのボーダー設定
                // IV-V1-2-1 削除行
                //cellBorderSide = 0;

                // ボーダーの設定を行います。
                // 左右のボーダーです。
                if (j == 14) {
                    // IV-V1-2-1 修正開始
                    //cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_LEFT;
                    cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, false, false);
                } else if (j == 15) {
                    //cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_RIGHT;
                    cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, false, false, true);
                } else {
                    //cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_LEFT | JCTableEnum.BORDERSIDE_RIGHT;
                    cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, false, true);
                }

                // 上下のボーダーです。
                if (i == 0) {
                    //cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_TOP;
                    cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, 
                        cellBorder.isLeftDrawFlag(), false, cellBorder.isRightDrawFlag());
                } else if (i == rowSize - 1) {
                    //cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_BOTTOM;
                    cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, 
                        cellBorder.isLeftDrawFlag(), true, cellBorder.isRightDrawFlag());
                }

                // ボーダーサイド設定です。
                //cellStyle.setCellBorderSides(cellBorderSide);
                cellStyle.setBorder(cellBorder);
                // IV-V1-2-1 修正終了

                // 背景色の設定を行います。
                // 警報種別のセルです。
                if (j == 4) {
                    // 警報種別ＣＤにより判定します。
                    switch (keihousbtCd) {
                        case (KeihouSbtCdConstants.SMJ):
                            cellStyle.setBackground(ScreenColorConstants.BACK_SMJ);
                            break;
                        case (KeihouSbtCdConstants.MJ):
                            cellStyle.setBackground(ScreenColorConstants.BACK_MJ);
                            break;
                        case (KeihouSbtCdConstants.COMM_TROUBLE):
                            cellStyle.setBackground(ScreenColorConstants.BACK_COMM_TRBL);
                            break;
                        case (KeihouSbtCdConstants.POWER_FAILURE):
                            cellStyle.setBackground(ScreenColorConstants.BACK_POWERFAIL);
                            break;
                        case (KeihouSbtCdConstants.MN):
                            cellStyle.setBackground(ScreenColorConstants.BACK_MN);
                            break;
                        case (KeihouSbtCdConstants.ST):
                            cellStyle.setBackground(ScreenColorConstants.BACK_ST);
                            break;
                        case (KeihouSbtCdConstants.US):
                            cellStyle.setBackground(ScreenColorConstants.BACK_US);
                            break;
                        case (NullValueConstants.INT_NULL):
                            // 警報種別が論理null値ならばデフォルトの背景色のままにする
                            break;
                        default:
                            // その他の警報種別の場合
                            cellStyle.setBackground(ScreenColorConstants.BACK_OTHER);
                            break;
                    }
                // ０報連絡のセルです。
                } else if (j == 6) {
                    // ０報連絡状態ＣＤにより判定します。
                    if (zerohouCd == ZerohouCdConstants.EXECUTING) {
                        cellStyle.setBackground(Color.ORANGE);
                    } else if (zerohouCd == ZerohouCdConstants.FIN) {
                        cellStyle.setBackground(Color.MAGENTA);
                    // IV-V1-2-1 削除行
                    //}
                    // IV-V1-2-1 追加開始
                    } else {
                        cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
                    }
                    // IV-V1-2-1 追加終了
                // 電力会社連絡のセルです。
                } else if (j == 7) {
                    // 電力会社連絡状態ＣＤにより判定します。
                    if (renDenCd == RenDenCdConstants.FIN) {
                        cellStyle.setBackground(Color.MAGENTA);
                    // IV-V1-2-1 削除行
                    //}
                    // IV-V1-2-1 追加開始
                    } else {
                        cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
                    }
                    // IV-V1-2-1 追加終了
                // 駆付要請のセルです。
                } else if (j == 8) {
                    // 駆付要請状態ＣＤにより判定します。
                    if (kaketukeReCd == KaketukeReCdConstants.FIN) {
                        cellStyle.setBackground(Color.MAGENTA);
                    // IV-V1-2-1 削除行
                    //}
                    // IV-V1-2-1 追加開始
                    } else {
                        cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
                    }
                    // IV-V1-2-1 追加終了
                // 駆付のセルです。
                } else if (j == 9) {
                    // 駆付状態ＣＤにより判定します。
                    if (kaketukeCd == KaketukeCdConstants.EXECUTING) {
                        cellStyle.setBackground(Color.ORANGE);
                    } else if (kaketukeCd == KaketukeCdConstants.FIN) {
                        cellStyle.setBackground(Color.MAGENTA);
                    // IV-V1-2-1 削除行
                    //}
                    // IV-V1-2-1 追加開始
                    } else {
                        cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
                    }
                    // IV-V1-2-1 追加終了
                // 修理措置のセルです。
                } else if (j == 10) {
                    // 修理措置状態ＣＤにより判定します。
                    if (syuuriCd == SyuuriCdConstants.EXECUTING
                        || syuuriCd == SyuuriCdConstants.SUB_RECOVERY) {
                        cellStyle.setBackground(Color.ORANGE);
                    } else if (syuuriCd == SyuuriCdConstants.RECOVERY) {
                        cellStyle.setBackground(Color.MAGENTA);
                    // IV-V1-2-1 削除行
                    //}
                    // IV-V1-2-1 追加開始
                    } else {
                        cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
                    }
                    // IV-V1-2-1 追加終了
                // 終報連絡のセルです。
                } else if (j == 11) {
                    // 終報連絡状態ＣＤにより判定します。
                    if (renEndCd == RenEndCdConstants.EXECUTING) {
                        cellStyle.setBackground(Color.ORANGE);
                    } else if (renEndCd == RenEndCdConstants.FIN) {
                        cellStyle.setBackground(Color.MAGENTA);
                    // IV-V1-2-1 削除行
                    //}
                    // IV-V1-2-1 追加開始
                    } else {
                        cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
                    }
                    // IV-V1-2-1 追加終了
                // 最終検査のセルです。
                } else if (j == 12) {
                    // 最終検査状態ＣＤにより判定します。
                    if (eknsaCd == EKnsaConstants.FIN) {
                        cellStyle.setBackground(Color.MAGENTA);
                    // IV-V1-2-1 削除行
                    //}
                    // IV-V1-2-1 追加開始
                    } else {
                        cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
                    }
                    // IV-V1-2-1 追加終了
                // IV-V1-2-1 削除行
                //}
                // IV-V1-2-1 追加開始
                } else {
                    cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
                }
                // IV-V1-2-1 追加終了

                // 前景色(文字色)の設定を行います。
                // 優先度の表示文字列です。
                if (i == 0 && j == 1) {
                    // 対応優先ＣＤにより判定します。
                    if (taiouYusenCd == TaiouYusenCdConstants.IMPORTANT) {
                        cellStyle.setForeground(Color.RED);
                    }
                // ビルの表示文字列です。
                } else if (i == 3 && j == 2) {
                    // 特定作業フラグにより判定します。
                    if (TokuteiFlgConstants.FLAG_ON == strTokuteiFlg) {
                        cellStyle.setForeground(ScreenColorConstants.CHAR_SPE_WORK);
                        // CWK2-0016PT3 追加行
                        cellStyle.setFont(FontFactory.getDefaultBoldFont());
                    } else {
                        cellStyle.setForeground(ScreenColorConstants.CHAR_ENG_ESTA);
                    }
                // 警報種別のセルです。
                } else if (j == 4) {
                    // 警報種別ＣＤにより判定します。
                    switch(keihousbtCd) {
                        case (KeihouSbtCdConstants.SMJ):
                            cellStyle.setForeground(ScreenColorConstants.CHAR_SMJ);
                            break;
                        case (KeihouSbtCdConstants.MJ):
                            cellStyle.setForeground(ScreenColorConstants.CHAR_MJ);
                            break;
                        case (KeihouSbtCdConstants.COMM_TROUBLE):
                            cellStyle.setForeground(ScreenColorConstants.CHAR_COMM_TRBL);
                            break;
                        case (KeihouSbtCdConstants.POWER_FAILURE):
                            cellStyle.setForeground(ScreenColorConstants.CHAR_POWERFAIL);
                            break;
                        case (KeihouSbtCdConstants.MN):
                            cellStyle.setForeground(ScreenColorConstants.CHAR_MN);
                            break;
                        case (KeihouSbtCdConstants.ST):
                            cellStyle.setForeground(ScreenColorConstants.CHAR_ST);
                            break;
                        case (KeihouSbtCdConstants.US):
                            cellStyle.setForeground(ScreenColorConstants.CHAR_US);
                            break;
                        case (NullValueConstants.INT_NULL):
                            // 論理null値の場合デフォルトの背景色のままにする
                            break;
                        default:
                            // その他の警報種別の場合
                            cellStyle.setForeground(ScreenColorConstants.CHAR_OTHER);
                            break;
                    }
                //CWK2-0103MA 削除開始
                //// 発生日時の表示文字列です。
                //} else if (j == 5 && (i == 0 || i == 1)) {
                //    // 警報継続フラグが1のとき「発生日時を」赤にする
                //    if (keizokuFlg == 1) {
                //        cellStyle.setForeground(Color.RED);
                //    }
                //CWK2-0103MA 削除終了
                }

                // セルの編集不可に設定。
                cellStyle.setEditable(false);

                // セルボーダーの参考
                // くぼんで表示されるボーダーを作成。 JCTableEnum.BORDER_ETCHED_IN
                // 浮き出して表示されるボーダーを作成。JCTableEnum.BORDER_ETCHED_OUT
                // 内部のセルおよびラベルがくぼんで表示されるフレームボーダーを作成。 JCTableEnum.BORDER_FRAME_IN
                // 内部のセルおよびラベルがくぼんで表示されるボーダーを作成。 JCTableEnum.BORDER_IN
                // 内部のセルおよびラベルが浮き出して表示されるフレームボーダーを作成。
                // JCTableEnum.BORDER_FRAME_OUT
                // 内部のセルおよびラベルが浮き出して表示されるボーダーを作成。 JCTableEnum.BORDER_OUT
                // 凹凸のないフレームボーダーを作成。 JCTableEnum.BORDER_PLAIN
                // 幅の細いフレームボーダーを作成。 JCTableEnum.BORDER_THIN
                // フレームボーダーを表示しない（デフォルト）。 JCTableEnum.BORDER_NONE

                // タイトルの位置を中央に設定。
                if (j == 5 || j == 6 || j == 7 || j == 8 || j == 9 || j == 10
                    || j == 11 || j == 12 || j == 18 || j == 19 || j == 20 || j == 22) {
                    // セルの水平方向（左・中・右）
                    // IV-V1-2-1 修正開始
                    //cellStyle.setHorizontalAlignment(JCTableEnum.CENTER);
                    cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
                } else {
                    //cellStyle.setHorizontalAlignment(JCTableEnum.LEFT);
                    cellStyle.setHorizontalAlignment(SwingConstants.LEFT);
                }
                // セルの垂直方向（上・中・下）
                //cellStyle.setVerticalAlignment(JCTableEnum.CENTER);
                cellStyle.setVerticalAlignment(SwingConstants.CENTER);
                // IV-V1-2-1 修正終了

                // スタイルをセットします。
                tablerow.setCellStyleAt(cellStyle, j);
            }

            // データ移行済みの単行を行グループに追加します。
            rowGroup.addTableRow(tablerow);
        }

        /*
         * 既存選択行の保持
         */
        if (chkBoxStatusSet != null && chkBoxStatusSet.contains(new Long(taiouId))) {
            rowGroup.setSelected(true);
        } else {
            rowGroup.setSelected(false);
        }
        taiouIdList.add(new Long(taiouId));

        /*
         * ツールチップテキストを設定
         */
        // ビル読み仮名とビル資産管理会社が両方NULLの場合はツールチップは表示しない
        if (StringUtil.toNull(boRowGroup.getBillKnm()) != null
                || StringUtil.toNull(strSisnkaiNm) != null) {
            // エリア・県域・サービスセンタ・ビルにツールチップを設定
            // IV-V1-2-1 修正行
            //rowGroup.addToolTipText(new JCCellRange(0, 2, rowSize - 1, 2),
            rowGroup.addToolTipText(new BaseTableCellRange(0, 2, rowSize - 1, 2),
                    ClientUtil.TOOL_TIP_HEAD_TEXT
                    + "<p>ビル読み仮名　　："
                    + StringUtil.toEmptyString(boRowGroup.getBillKnm())
                    + "</p><p>ビル資産管理会社："
                    + StringUtil.toEmptyString(strSisnkaiNm)
                    + "</p>"
                    + ClientUtil.TOOL_TIP_FOOT_TEXT);
        }

        // ユニット台数がNULLだったときはツールチップを表示しない
        if (boRowGroup.getUnitSu() != NullValueConstants.INT_NULL) {
            // フロア・設備・号器にツールチップ設定
            // IV-V1-2-1 修正行
            //rowGroup.addToolTipText(new JCCellRange(0, 3, rowSize - 1, 3),
            rowGroup.addToolTipText(new BaseTableCellRange(0, 3, rowSize - 1, 3),
                    ClientUtil.TOOL_TIP_HEAD_TEXT
                    + "<p>ユニット台数："
                    + boRowGroup.getUnitSu()
                    + "</p>"
                    + ClientUtil.TOOL_TIP_FOOT_TEXT);
        }

        // 返却します。
        return rowGroup;
    }

    /**
     * <p>[概 要] ボタンの有効・無効の制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void buttonController() {

        // 呼び出し元が対応情報検索一覧表示系の画面だった場合
        if (cl instanceof AbstractSupportInfoListCL) {
            ((AbstractSupportInfoListCL)cl).chgCheckBoxState();
        }
    }

    /**
     * <p>[概 要] チェック行ＢＯ格納リストを返却します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return ArrayList チェック行ＢＯ格納リスト
     */
    public List getCheckBoList() {
        // 選択されている行グループのリスト
        // IV-V1-2-1 修正開始
        //List selection = getSelectedTableRowGroup();
        int[] selectedNum = getSelectedRows();
        // 選択行グループを初期化
        checkBoList.clear();
        //for (int i = 0; i < selection.size(); i++) {
        for (int i = 0; i < selectedNum.length; i++) {
            //データモデルを取得
            BaseTableDataModel tableDataModel = (BaseTableDataModel) getBaseTableDataModel();
            //選択されたテーブル行のインスタンスを取得
            IBaseTableRow tableRow = tableDataModel.getTableRow(selectedNum[i]);
            //IBaseTableRowGroup rowGroup = (IBaseTableRowGroup)selection.get(i);
            IBaseTableRowGroup rowGroup = tableRow.getTableRowGroup();
            // IV-V1-2-1 修正終了
            // CWK2-0009FC 修正開始
//            // チェックされていた場合：チェックされた行のＢＯをリストに格納します。
//            checkBoList.add(dataBoList.get(getRowIndex(rowGroup)));
            // 先頭行の表示フラグが表示の場合
            if (!rowGroup.getTableRow(0).isHidden()) {
                // チェックされていた場合：チェックされた行のＢＯをリストに格納します。
                // IV-V1-2-1 修正行
                //checkBoList.add(dataBoList.get(getRowIndex(rowGroup)));
                checkBoList.add(dataBoList.get(getRowIndex(rowGroup)));
            }
            // CWK2-0009FC 修正終了
        }

        // CWK2-0009FC 削除開始
//        if (MHH.isDebug()) {
//            StringBuffer sb = new StringBuffer();
//            for (int i = 0; i < selection.size(); i++) {
//                IBaseTableRowGroup rowGroup = (IBaseTableRowGroup)selection.get(i);
//                sb.append("[").append(getRowIndex(rowGroup)).append("]");
//            }
//            MHH.debug("選択行インデックス" + sb.toString());
//        }
        // CWK2-0009FC 削除終了
        return checkBoList;
    }

    /**
     * <p>[概 要] データ部の行数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データ部の行数
     */
    public int getDataCount() {
        return dataCount;
    }

    /**
     * <p>[概 要] 画面に表示しているデータリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データリスト
     */
    public List getDisplayList() {
        return displayDataList;
    }

    /**
     * <p>[概 要] 分数表示の編集処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @param value1 分子となる値
     * @param value2 分母となる値
     * @return String
     */
    private String formatFraction(int value1, int value2) {

        // 返却文字列です。
        StringBuffer sbReturnStr = null;

        // 引数が論理ＮＵＬＬまたは分母が０の場合：空文字を返却します。
        if (value1 == NullValueConstants.INT_NULL
            || value2 == NullValueConstants.INT_NULL
            || value2 == 0) {
            return "";
        }

        // 分子が分母を超える場合、分子の値を分母の値と同じにする。
        if (value1 > value2) {
            value1 = value2;
        }

        sbReturnStr = new StringBuffer();
        sbReturnStr.append(value1);
        sbReturnStr.append("/");
        sbReturnStr.append(value2);

        return sbReturnStr.toString();
    }

    /**
     * <p>[概 要] 日時の編集し、日付を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param str1 日時（YYYY/MM/DD HH:MM:SS）
     * @param flag （0 ⇒かっこ付で返却）
     * @return String 日付（YYYY/MM/DD）
     */
    private String returnDate(String str1, int flag) {

        // 返却文字列です。
        StringBuffer sbReturnStr = null;

        if (str1 == null || str1.length() < 10) {
            return str1;
        } else {
            str1 = str1.replace('-', '/');
            sbReturnStr = new StringBuffer();
            if (flag == 0) {
                sbReturnStr.append("(");
                sbReturnStr.append(str1.substring(0, 10));
                sbReturnStr.append(")");
            } else {
                sbReturnStr.append(str1.substring(0, 10));
            }
        }

        return sbReturnStr.toString();
    }

    /**
     * <p>[概 要] 日時の編集し、時刻を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param str1 日時（YYYY/MM/DD HH:MM:SS）
     * @param flag （0⇒かっこ付で返却）
     * @return String 時刻（HH:MM:SS）
     */
    private String returnTime(String str1, int flag) {

        // 返却文字列です。
        StringBuffer sbReturnStr = null;
        // v2_2-15 変更
        //if (str1 == null || str1.length() < 16) {
        if (str1 == null || str1.length() < 19) {
            return str1;
        } else {
            sbReturnStr = new StringBuffer();
            if (flag == 0) {
                sbReturnStr.append("(");
                //v2_2-15 変更
                //sbReturnStr.append(str1.substring(11, 16));
                sbReturnStr.append(str1.substring(11, 19));
                sbReturnStr.append(")");
            } else {
                //v2_2-15 変更
                //sbReturnStr.append(str1.substring(11, 16));
                sbReturnStr.append(str1.substring(11, 19));
            }
        }

        return sbReturnStr.toString();
    }

    /**
     * <p>[概 要] タイムスタンプをYYYY/MM/DD HH:mmの形で返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ts 変換前の日付
     * @return String 変換後の日付
     */
    private String convTimeStamp(Object ts) {
        String tmp = "";
        if (ts != null) {
            if (ts instanceof String) {
                tmp = (String) ts;
            } else {
                tmp = ts.toString();
            }
        }
        String ret = tmp.replaceAll("-", "/");
        // v2_2-15 変更開始
        //if (ret.length() > 16) {
        //    ret = ret.substring(0, 16);
        if (ret.length() > 19) {
            ret = ret.substring(0, 19);
        // v2_2-15 変更終了
        }
        return ret;
    }

    /**
     * <p>[概 要] チェックボックスと隠しボタンの選択状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rsltOkList 操作結果ＯＫリスト
     */
    public void setChkAndBtnStatus(List rsltOkList) {
        // IV-V1-2-1 修正開始
        //List rowGroupList = getSelectedTableRowGroup();
        int[] selectedNum = getSelectedRows();
        //if (rowGroupList.size() < 1) {
        if (selectedNum.length < 1) {
        // IV-V1-2-1 修正終了
            // CWK2-0009 PT3 追加開始
            // 選択状態をクリアします
            if (chkBoxStatusSet != null) {
                chkBoxStatusSet.clear();
            }
            // CWK2-0009 PT3 追加終了
            return;
        }
        // チェックボックス
        if (chkBoxStatusSet == null) {
            chkBoxStatusSet = new HashSet();
        }
        if (hiddenBtnStatusSet == null) {
            hiddenBtnStatusSet = new HashSet();
        }
        chkBoxStatusSet.clear();
        hiddenBtnStatusSet.clear();
        // IV-V1-2-1 修正開始
        //for (int i = 0; i < rowGroupList.size(); i++) {
        for (int i = 0; i < selectedNum.length; i++) {
            // チェックボックスの状態
            //IBaseTableRowGroup rowGroup = (IBaseTableRowGroup) rowGroupList.get(i);
            IBaseTableRowGroup rowGroup = getSelectedTableRowGroup(selectedNum[i]);
            // IV-V1-2-1 修正終了
            chkBoxStatusSet.add(taiouIdList.get(getRowIndex(rowGroup)));
        }
        for (int i = 0; i < taiouIdList.size(); i++) {
            // 隠しボタンの状態
            if (hiddenButtonMap.containsKey(taiouIdList.get(i))) {
                BaseButton buttonAllHidden = (BaseButton) hiddenButtonMap.get(taiouIdList.get(i));
                // 対応基本IDにひもづく拡張ボタンをマップから取得

                String btnText = buttonAllHidden.getText();
                // CWK2-0009PT3 修正行
//                if ((SComTableRowGroupActionListener.OPEN_UP_TEXT).equals(btnText)) {
                if ((SComTableRowGroupActionListener.NARROW_DOWN_TEXT).equals(btnText)) {
                    // 行が拡大表示中の場合
                    hiddenBtnStatusSet.add(taiouIdList.get(i));
                }
            }
        }
        // 操作結果ＯＫのデータをチェックボックス外します。
        if (rsltOkList != null && rsltOkList.size() > 0) {
            for (int i = 0; i < rsltOkList.size(); i++) {
                chkBoxStatusSet.remove(rsltOkList.get(i));
            }
        }
    }

    // CWK2-0009PT3 追加開始
    /**
     * <p>[概 要] 記事の拡縮状態が拡大表示中の場合のリストを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] CWK2-0009PT3 対応により追加</p>
     */
    public void setHiddenBtnStatusSet() {
        if (hiddenBtnStatusSet == null) {
            hiddenBtnStatusSet = new HashSet();
        }
        hiddenBtnStatusSet.clear();

        for (int i = 0; i < taiouIdList.size(); i++) {
            // 隠しボタンの状態
            if (hiddenButtonMap.containsKey(taiouIdList.get(i))) {
                BaseButton buttonAllHidden = (BaseButton) hiddenButtonMap.get(taiouIdList.get(i));
                // 対応基本IDにひもづく拡張ボタンをマップから取得

                String btnText = buttonAllHidden.getText();
                if ((SComTableRowGroupActionListener.NARROW_DOWN_TEXT).equals(btnText)) {
                    // 行が拡大表示中の場合
                    hiddenBtnStatusSet.add(taiouIdList.get(i));
                }
            }
        }
    }
    // CWK2-0009PT3 追加開始

    /**
     * <p>[概 要] chkBoxStatusSetを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return chkBoxStatusSet を戻します。
     */
    public Set getChkBoxStatusSet() {
        return chkBoxStatusSet;
    }
    /**
     * <p>[概 要] chkBoxStatusSet を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newChkBoxStatusSet chkBoxStatusSet を設定。
     */
    public void setChkBoxStatusSet(Set newChkBoxStatusSet) {
        chkBoxStatusSet = newChkBoxStatusSet;
    }
    /**
     * <p>[概 要] hiddenBtnStatusSet を戻します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return hiddenBtnStatusSet を戻します。
     */
    public Set getHiddenBtnStatusSet() {
        return hiddenBtnStatusSet;
    }
    /**
     * <p>[概 要] hiddenBtnStatusSet を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHiddenBtnStatusSet hiddenBtnStatusSet を設定。
     */
    public void setHiddenBtnStatusSet(Set newHiddenBtnStatusSet) {
        hiddenBtnStatusSet = newHiddenBtnStatusSet;
    }
    /**
     * @return scKbn を戻します。
     */
    public int getScKbn() {
        return scKbn;
    }
    /**
     * @param newScKbn scKbn を設定。
     */
    public void setScKbn(int newScKbn) {
        scKbn = newScKbn;
    }
    /**
     * @return taiouJyoutaiFlg を戻します。
     */
    public int getTaiouJyoutaiFlg() {
        return taiouJyoutaiFlg;
    }
    /**
     * @param newTaiouJyoutaiFlg taiouJyoutaiFlg を設定。
     */
    public void setTaiouJyoutaiFlg(int newTaiouJyoutaiFlg) {
        taiouJyoutaiFlg = newTaiouJyoutaiFlg;
    }
    
    // IV-V1-2-1 追加開始
    /**
     * <p>[概 要] 呼び出し元フレーム を戻します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return cl を戻します。
     */
    public AbstractSupportFrame getCl() {
        return cl;
    }
    // IV-V1-2-1 追加終了

    // CWK2-0053 FC 追加開始
    /**
     * <p>[概 要] カラムヘッダーの記事表示ボタン又は非表示ボタンを押下すると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     * @param hiddenFlag 非表示の場合は true、そうでなければ false
     */
    private void buttonAllHiddenChangedActionPerformed(ActionEvent e, boolean hiddenFlag) {

        // スナップショットを取得
        List snapshot = this.getSnapShotGroupRowList();

        int maxSize = snapshot.size();
        for (int i = 0; i < maxSize; i++) {

            // 行グループを取得
            IBaseTableRowGroup tableRowGroup = (IBaseTableRowGroup) snapshot.get(i);
            // 行グループの行数を取得
            int rowCount = tableRowGroup.getGroupRowCount();
            // 行グループの行数を判定(3行以上の場合は、詳細行有り)
            if (MIN_ROW_DISP_SIZE < rowCount) {

                // 行グループより1番目の行を取得
                IBaseTableRow tablerow = tableRowGroup.getTableRow(0);
                // 1番目の行に詳細行表示ボタン又は詳細行非表示ボタンがある場合
                if (!tablerow.getValueAt(15).equals("")) {

                    // 1番目の行より詳細行表示ボタン又は詳細行非表示ボタンを取得
                    BaseButton button = (BaseButton) tablerow.getValueAt(15);

                    // 詳細行表示の場合
                    if (!hiddenFlag) {

                        button.setText("▲");
                    } else {

                        button.setText("▼");
                    }
                }

                // データヴューを取得
                // CWK2-0009FC 修正開始
//                BaseTableDataView dataView = (BaseTableDataView) this.getDataView();
//                int viewRowIndex = dataView.getViewRowIndex(tableRowGroup);
                // IV-V1-2-1 修正開始
                //BaseTableDataView tableDataView = (BaseTableDataView) this.getDataView();
                //int viewRowIndex = tableDataView.getViewRowIndex(tableRowGroup);
                int viewRowIndex = this.getRowIndexView(tableRowGroup);
                // IV-V1-2-1 修正終了
                // CWK2-0009FC 修正終了
                if (0 <= viewRowIndex) {

                    for (int j = MIN_ROW_DISP_SIZE; j < rowCount; j++) {

                        int index = viewRowIndex + j;
                        // 行グループより行を取得
                        tablerow = tableRowGroup.getTableRow(j);
                        // 行の表示フラグを設定
                        tablerow.setHidden(hiddenFlag);
                        // 行グループの表示フラグを設定
                        // IV-V1-2-1 修正行
                        //this.setRowHidden(index, tablerow.isHidden());
                        this.setRowHidden(index, tablerow.isHidden(), tableRowGroup, tablerow);
                    }
                }
            }
        }
    }
    // CWK2-0053 FC 追加終了
}

/*
 * $Log: BaseSupportInfoListTable.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
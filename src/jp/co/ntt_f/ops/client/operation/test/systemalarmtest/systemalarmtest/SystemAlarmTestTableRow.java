package jp.co.ntt_f.ops.client.operation.test.systemalarmtest.systemalarmtest;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.List;

//IV-V1-2-1 削除開始
// import com.klg.jclass.table.JCCellBorder;
// import com.klg.jclass.table.JCCellRange;
// import com.klg.jclass.table.JCTableEnum;
//IV-V1-2-1 削除終了

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
//IV-V1-2-1 修正行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCheckBox;
// v3_1-56 追加行
//IV-V1-2-1 修正開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableDataModel;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRowGroup;
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableDataModel;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRow;
//IV-V1-2-1 修正終了
import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuTarget;
import jp.co.ntt_f.ops.client.base.util.FontFactory;
// v3_2-365 追加行
import jp.co.ntt_f.ops.client.common.constants.ImageIconConstants;
import jp.co.ntt_f.ops.common.constants.KeihoMjbFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoMjmFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoMnbFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoMnmFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSmjmFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoTeiMFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.SikenKBCdConstants;
import jp.co.ntt_f.ops.common.constants.SikenKMCdConstants;
// v3_2-365 追加行
import jp.co.ntt_f.ops.common.constants.TokuiInfoUmConstants;
import jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest.AbstractSystemAlarmTestResponseMsgBO;
import jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest.InfoTransEquipInfoBO;
// v3_1-56 追加行
import jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest.KeihorInfoBO;
import jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest.ServcntInfoBO;
import jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest.SknjisNmInfoBO;
import jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest.SknKekkaNmInfoBO;
import jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest.SystemAlarmTestActReplyMsgBO;
import jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest.SystemAlarmTestRsltGetReplyMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] システム警報試験テーブル行です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, JClass 6.3</p>
 * <p>[履 歴] 2007/11/08 v3_1-56,v3_2-365 変更</p>
 * <p>[履 歴] 2008/02/13 CW31-0172 SI 修正</p>
 * <p>[履 歴] 2026/02/26 IV-V1-2-1 削除</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 * @author 2007/11/08 原口 雅則 v3_1-56,v3_2-365 変更
 * @author 2008/02/13 原口 雅則 CW31-0172 SI 修正
 * @author 2026/02/26 竹村 昇丸 IV-V1-2-1 削除
 */
final class SystemAlarmTestTableRow extends BaseTableRowGroup implements
    IFilterMenuTarget {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SystemAlarmTestTableRow.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(SystemAlarmTestTableRow.class);

    /**
     * データ行のヘッダ行数です。
     */
    private static final int ROW_HEADER_SIZE = 2;

    /**
     * テーブルカラムヘッダデータです。
     */
    // v3_2-365 変更開始
    //public static final String[][] TABLE_COLUMN_HEDAER = {
    //    {"選択", "ビル", "フロア", "設備・号器", "試験結果", "", "発生中警報", "", "", "", "", "", "試験状態", "試験実施日時"},
    //    {"", "", "", "", "Ｍ系", "Ｂ系", "Ｍ系", "", "", "", "Ｂ系", "", "", ""},
    //    {"", "", "", "", "ＭＮ\nＭＪ", "ＭＮ\nＭＪ", "Ｓ\nＭ\nＪ", "Ｍ\nＪ", "停\n電", "Ｍ\nＮ", "Ｍ\nＪ", "Ｍ\nＮ", "", ""}};
    static final String[][] TABLE_COLUMN_HEDAER = {
        {"選択", "ビル", "特\n異\n情\n報", "フロア", "設備・号器", "試験結果", "", "", "",
                    "発生中警報", "", "", "", "", "", "試験状態", "試験実施日時"},
        {"", "", "", "", "", "Ｍ系", "", "Ｂ系", "",
                    "Ｍ系", "", "", "", "Ｂ系", "", "", ""},
        {"", "", "", "", "", "ＭＮ\nＭＪ", "特\n異\n情\n報", "ＭＮ\nＭＪ", "特\n異\n情\n報",
                    "Ｓ\nＭ\nＪ", "Ｍ\nＪ", "停\n電", "Ｍ\nＮ", "Ｍ\nＪ", "Ｍ\nＮ", "", ""}};
    // v3_2-365 変更終了

    /**
     * カラムヘッダサイズです。
     */
    // v3_2-365 変更行
    //public static final int COLUMN_HEADER_SIZE = TABLE_COLUMN_HEDAER[0].length;
    static final int COLUMN_HEADER_SIZE = TABLE_COLUMN_HEDAER[0].length;

    /**
     * カラム幅です。
     */
    // v3_2-365 変更行
    //public static final int[] COLUMN_WIDTH = {30, 165, 70, 220, 72, 72, 19, 19, 19, 19, 19, 19, 95, 123};
    static final int[] COLUMN_WIDTH = {30, 165, 30, 70, 220, 72, 30, 72, 30, 19, 19, 19, 19, 19, 19, 95, 123};

    /**
     * 発生中警報のテキスト（●）です。
     */
    static final String TEXT_BLACK_CIRCLE = "●";

    /**
     * 発生中警報のテキスト（○）です。
     */
    static final String TEXT_WHITE_CIRCLE = "○";

    /**
     * 発生中警報のテキスト（異常）です。
     */
    static final String TEXT_TRBL = "異常";

    // v3_1-56 追加開始
    /**
     * 試験結果のテキスト（TBSE-B）です。
     */
    static final String TEXT_TBSE_B = "TBSE-B";
    // v3_1-56 追加終了

    /**
     * 半角スペースです。
     */
    private static final String SPACE_HAN = " ";

    /**
     * 試験結果ＣＤ（旧Ｂ系接続）です。
     */
    private static final int SIKENKCD_OBLINE = 5;

    /**
     * 試験結果ＣＤ（通信異常）です。
     */
    private static final int SIKENKCD_COMMTRBL = 9;

    /**
     * システム警報試験画面です。
     */
    private SystemAlarmTestCL frameCL;

    /**
     * 情報転送装置情報です。
     */
    // v3_1-56 変更行
    //private InfoTransEquipInfoBO infoTransEquipInfoBO;
    private InfoTransEquipInfoBO infoTransEquipInfoBO = null;

    /**
     * サービスセンタ情報です。
     */
    // v3_1-56 変更行
    //private ServcntInfoBO servcntInfoBO;
    private ServcntInfoBO servcntInfoBO = null;

    /**
     * 実行フラグです。
     */
    private boolean executeFlg = false;

    /**
     * 強制実行フラグです。
     */
    // v3_1-56 変更行
    //private int compulExecuteFlg;
    private int compulExecuteFlg = NullValueConstants.INT_NULL;

    // v3_1-56 追加開始
    /**
     * 試験結果情報です。
     */
    private SystemAlarmTestRsltInfo rsltInfo = new SystemAlarmTestRsltInfo();

    /**
     * Ｍ系警報履歴情報です。
     */
    private KeihorInfoBO keihorInfoMKei = null;

    /**
     * Ｂ系警報履歴情報です。
     */
    private KeihorInfoBO keihorInfoBKei = null;

    /**
     * TBSE-B情報です。
     */
    private SystemAlarmTestTbseBInfo tbseBInfo = null;

    /**
     * 行が非表示かどうかを判定するフラグです。
     */
    private boolean isHidden = false;
    // v3_1-56 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFrameCL システム警報試験画面
     */
    private SystemAlarmTestTableRow(SystemAlarmTestCL newFrameCL) {

        super(COLUMN_HEADER_SIZE);
        frameCL = newFrameCL;
        // ヘッダ行の領域を確保する。
        for (int i = 0; i < ROW_HEADER_SIZE; i++) {
            this.addTableRow(new BaseTableRow(COLUMN_HEADER_SIZE));
        }
    }


    /**
     * <p>[概 要] このグループが所属している汎用テーブルデータモデルを返します。</p>
     * <p>[詳 細] 必ず null を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return null
     */
    public BaseTableDataModel getBaseTableDataModel() {
        return null;
    }


    /**
     * <p>[概 要] 実行フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newExecuteFlg 実行フラグ
     */
    public void setExecuteFlg(boolean newExecuteFlg) {
        //IV-V1-2-1 削除行
        //executeFlg = newExecuteFlg;
    }


    /**
     * <p>[概 要] 実行フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行フラグ
     */
    public boolean isExecuteFlg() {
        //IV-V1-2-1 修正行
        //return executeFlg;
        return false;
    }


    /**
     * <p>[概 要] 強制実行フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 強制実行フラグ
     */
    public int getCompulExecuteFlg() {
        //IV-V1-2-1 修正行
        //return compulExecuteFlg;
        return Integer.MIN_VALUE;
    }


    /**
     * <p>[概 要] 強制実行フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCompulExecuteFlg 強制実行フラグ
     */
    public void setCompulExecuteFlg(int newCompulExecuteFlg) {
        //IV-V1-2-1 削除行
        //compulExecuteFlg = newCompulExecuteFlg;
    }


    /**
     * <p>[概 要] サービスセンタ情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタ情報
     */
    public ServcntInfoBO getServcntInfoBO() {
        //IV-V1-2-1 修正行
        //return servcntInfoBO;
        return null;
    }


    /**
     * <p>[概 要] サービスセンタ情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newServcntInfoBO サービスセンタ情報
     */
    public void setServcntInfoBO(ServcntInfoBO newServcntInfoBO) {
        //IV-V1-2-1 削除行
        //servcntInfoBO = newServcntInfoBO;
    }


    /**
     * <p>[概 要] 情報転送装置情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置情報
     */
    public InfoTransEquipInfoBO getInfoTransEquipInfoBO() {
        //IV-V1-2-1 修正行
        //return infoTransEquipInfoBO;
        return null;
    }


    /**
     * <p>[概 要] 情報転送装置情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newInfoTransEquipInfoBO 情報転送装置情報
     */
    public void setInfoTransEquipInfoBO(InfoTransEquipInfoBO newInfoTransEquipInfoBO) {
        //IV-V1-2-1 削除行
        //infoTransEquipInfoBO = newInfoTransEquipInfoBO;
    }


    /**
     * <p>[概 要] システム警報試験テーブルの行を作成しそれを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFrameCL システム警報試験画面
     * @param newServcntInfoBO サービスセンタ情報
     * @param newInfoTransEquipInfoBO 情報転送装置情報
     * @return システム警報試験テーブルの行
     */
    static SystemAlarmTestTableRow createTableRow(
                SystemAlarmTestCL newFrameCL,
                ServcntInfoBO newServcntInfoBO,
                InfoTransEquipInfoBO newInfoTransEquipInfoBO) {

        //IV-V1-2-1 修正開始
//        SystemAlarmTestTableRow tableRow
//            = new SystemAlarmTestTableRow(newFrameCL);
//        tableRow.setServcntInfoBO(newServcntInfoBO);
//        tableRow.setInfoTransEquipInfoBO(newInfoTransEquipInfoBO);
//        tableRow.setInfoTransEquipInfo(newInfoTransEquipInfoBO, true);
//        tableRow.setDataCellStyle();
//        // v3_1-56 追加開始
//        tableRow.setTbseBInfo(new SystemAlarmTestTbseBInfo());
//        tableRow.setHidden(!newInfoTransEquipInfoBO.isSystemAlarmTestTargetFlg());
//        // v3_1-56 追加終了
//
//        return tableRow;
        return null;
        //IV-V1-2-1 修正終了
    }


    /**
     * <p>[概 要] 試験結果情報をクリアします。</p>
     * <p>[詳 細] テーブルの試験結果、発生中警報、試験状態、試験実施日時の
     *            セル内容をクリアします。</p>
     * <p>[備 考] 特にありません。</p>
     */
    void clearSystemAlarmTestRsltInfo() {

        //IV-V1-2-1 削除開始
//        IBaseTableRow row1 = getTableRow(0);
//        IBaseTableRow row2 = getTableRow(1);
//
//        // 試験結果（Ｍ系・ＭＮ）をクリア
//        row1.setValueAt("", SystemAlarmTestConstants.INDEX_SIKENKM);
//        // 試験結果（Ｍ系・ＭＪ）をクリア
//        row2.setValueAt("", SystemAlarmTestConstants.INDEX_SIKENKM);
//        // 試験結果（Ｂ系・ＭＮ）をクリア
//        row1.setValueAt("", SystemAlarmTestConstants.INDEX_SIKENKB);
//        // 試験結果（Ｂ系・ＭＪ）をクリア
//        row2.setValueAt("", SystemAlarmTestConstants.INDEX_SIKENKB);
//        // 発生中警報（Ｍ系・ＳＭＪ）をクリア
//        row1.setValueAt("", SystemAlarmTestConstants.INDEX_KEIHOSMJM);
//        // 発生中警報（Ｍ系・ＭＪ）をクリア
//        row1.setValueAt("", SystemAlarmTestConstants.INDEX_KEIHOMJM);
//        // 発生中警報（Ｍ系・停電）をクリア
//        row1.setValueAt("", SystemAlarmTestConstants.INDEX_KEIHOTEIM);
//        // 発生中警報（Ｍ系・ＭＮ）をクリア
//        row1.setValueAt("", SystemAlarmTestConstants.INDEX_KEIHOMNM);
//        // 発生中警報（Ｂ系・ＭＪ）をクリア
//        row1.setValueAt("", SystemAlarmTestConstants.INDEX_KEIHOMJB);
//        // 発生中警報（Ｂ系・ＭＮ）をクリア
//        row1.setValueAt("", SystemAlarmTestConstants.INDEX_KEIHOMNB);
//        // 試験状態をクリア
//        row1.setValueAt("", SystemAlarmTestConstants.INDEX_SKNJIS);
//        // 試験実施日時をクリア
//        row1.setValueAt("", SystemAlarmTestConstants.INDEX_SIKENMDT);
//
//        // v3_1-56 追加開始
//        // 試験結果（Ｍ系・ＭＮ）をクリア
//        rsltInfo.setSknKekkaMnm("");
//        // 試験結果（Ｍ系・ＭＪ）をクリア
//        rsltInfo.setSknKekkaMjm("");
//        // 試験結果（Ｂ系・ＭＮ）をクリア
//        rsltInfo.setSknKekkaMnb("");
//        // 試験結果（Ｂ系・ＭＪ）をクリア
//        rsltInfo.setSknKekkaMjb("");
        // v3_1-56 追加終了
        //IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] システム警報試験テーブルの行を更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rsltMessage 応答電文
     * @param pattern パターン
     */
    void updateTableRow(
            AbstractSystemAlarmTestResponseMsgBO rsltMessage, int pattern) {

        //IV-V1-2-1 削除開始
//        if (rsltMessage instanceof SystemAlarmTestActReplyMsgBO) {
//            // 応答電文がシステム警報試験実施依頼応答の場合
//
//            if (MHH.isDebug()) {
//                MHH.debug("応答電文がシステム警報試験実施依頼応答です");
//            }
//
//            SystemAlarmTestActReplyMsgBO reply = (SystemAlarmTestActReplyMsgBO) rsltMessage;
//
//            // v3_1-56 追加開始
//            // Ｍ系警報通知有り設定
//            if (reply.getKeihorInfoMKei() != null) {
//                // 警報通知有りを設定
//                setKeihorInfoMKei(reply.getKeihorInfoMKei());
//            }
//            // Ｂ系警報通知有り設定
//            if (reply.getKeihorInfoBKei() != null) {
//                // 警報通知有りを設定
//                setKeihorInfoBKei(reply.getKeihorInfoBKei());
//            }
//            // v3_1-56 追加終了
//
//            // CW31-0172 SI 追加開始
//            // 警報通知有りを設定
//            if (reply.getKeihorInfoMKei() != null) {
//                setAlarmNoticeMKei();
//            }
//            if (infoTransEquipInfoBO.getKanniReId() == null
//                    || "".equals(infoTransEquipInfoBO.getKanniReId().trim())) {
//                if (tbseBInfo.isAlarmNoticeUm()) {
//                    setAlarmNoticeBKei();
//                }
//            } else {
//                if (reply.getKeihorInfoBKei() != null) {
//                    setAlarmNoticeBKei();
//                }
//            }
//            // CW31-0172 SI 追加終了
//
//            // 試験結果を設定
//            setSknKekkaColumn(reply.getSikenkmCd(), reply.getSikenkbCd(), 0);
//
//            if (pattern == 0) {
//                // 発生中警報を設定
//                setKeihoColumn(reply.getKeihoSmjmFlg(), reply.getKeihoMjmFlg(),
//                        reply.getKeihoTeimFlg(), reply.getKeihoMnmFlg(),
//                        reply.getKeihoMjbFlg(), reply.getKeihoMnbFlg());
//                // 試験実施日時を設定
//                setSikenMdtColumn("実施中", 0);
//
//            // CW31-0172 SI 削除開始
//            // v3_1-56 追加開始
//            //} else if (pattern == 2) {
//            //    // 警報通知有りを設定
//            //    if (reply.getKeihorInfoMKei() != null) {
//            //        setAlarmNoticeMKei();
//            //    }
//            //    if (infoTransEquipInfoBO.getKanniReId() == null) {
//            //        if (tbseBInfo.isAlarmNoticeUm()) {
//            //            setAlarmNoticeBKei();
//            //        }
//            //    } else {
//            //        if (reply.getKeihorInfoBKei() != null) {
//            //            setAlarmNoticeBKei();
//            //        }
//            //    }
//            // v3_1-56 追加終了
//            // CW31-0172 SI 削除終了
//
//            } else {
//                // 試験状態を設定
//                setSknjColumn(reply.getSknjisCd());
//            }
//
//        } else if (rsltMessage instanceof SystemAlarmTestRsltGetReplyMsgBO) {
//            // 応答電文がシステム警報試験結果取得応答の場合
//
//            if (MHH.isDebug()) {
//                MHH.debug("応答電文がシステム警報試験結果取得応答です");
//            }
//
//            SystemAlarmTestRsltGetReplyMsgBO reply = (SystemAlarmTestRsltGetReplyMsgBO) rsltMessage;
//
//            if (pattern == 0) {
//                // 結果が正常（完了）の場合
//
//                if (reply.getServcntInfoBO() != null && reply.getInfoTransEquipInfoBO() != null) {
//                    setServcntInfoBO(reply.getServcntInfoBO());
//                    setInfoTransEquipInfoBO(reply.getInfoTransEquipInfoBO());
//                    // ビル、フロア、設備・号器、ビルツールチップを設定
//                    setInfoTransEquipInfo(reply.getInfoTransEquipInfoBO(), false);
//                }
//            }
//
//            // 試験結果を設定
//            setSknKekkaColumn(reply.getSikenkmCd(), reply.getSikenkbCd(), 1);
//
//            // 試験状態を設定
//            setSknjColumn(reply.getSknjisCd());
//
//            if (pattern == 0
//                    && reply.getSikenMdt() != null) {
//
//                SimpleDateFormat dateFormat = new SimpleDateFormat("yyyyMMddHHmm");
//                String sikenMdt = dateFormat.format(reply.getSikenMdt());
//                // 試験実施日時を設定
//                setSikenMdtColumn(formatDate(sikenMdt), 1);
//            }
//
//
//        }
        //IV-V1-2-1 削除終了
    }


    /**
     * <p>[概 要] テーブルの試験結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sikenkmCd 試験結果Ｍ系ＣＤ
     * @param sikenkbCd 試験結果Ｂ系ＣＤ
     * @param replyKbn 応答区分
     *                  （0:試験実施依頼  1:試験結果取得）
     */
    private void setSknKekkaColumn(int sikenkmCd, int sikenkbCd, int replyKbn) {

        //IV-V1-2-1 削除開始
//        IBaseTableRow row1 = getTableRow(0);
//        IBaseTableRow row2 = getTableRow(1);
//
//        // 試験結果（Ｍ系・ＭＮ）を設定
//        if (sikenkmCd != NullValueConstants.INT_NULL) {
//            row1.setValueAt(getMnSknKekkaNm(sikenkmCd), SystemAlarmTestConstants.INDEX_SIKENKM);
//            row1.setCellStyleAt(createSknKekkaMnmCellStyle(sikenkmCd),
//                    SystemAlarmTestConstants.INDEX_SIKENKM);
//            // v3_1-56 追加行
//            rsltInfo.setSknKekkaMnm(getMnSknKekkaNm(sikenkmCd));
//        }
//
//        // 試験結果（Ｍ系・ＭＪ）を設定
//        if (sikenkmCd != NullValueConstants.INT_NULL) {
//            String mjSknKekkaNm = "";
//            if (sikenkmCd != SikenKMCdConstants.MJ_MN) {
//                mjSknKekkaNm = getMjSknKekkaNm(sikenkmCd);
//            }
//            row2.setValueAt(mjSknKekkaNm, SystemAlarmTestConstants.INDEX_SIKENKM);
//            row2.setCellStyleAt(createSknKekkaMjmCellStyle(sikenkmCd),
//                    SystemAlarmTestConstants.INDEX_SIKENKM);
//            // v3_1-56 追加行
//            rsltInfo.setSknKekkaMjm(mjSknKekkaNm);
//        }
//
//
//        // 現在の試験結果（Ｂ系・ＭＮ）
//        String currentMnSknKekkaNm = (String) row1.getValueAt(SystemAlarmTestConstants.INDEX_SIKENKB);
//        // 現在の試験結果（Ｂ系・ＭＪ）
//        String currentMjSknKekkaNm = (String) row2.getValueAt(SystemAlarmTestConstants.INDEX_SIKENKB);
//
//        if (MHH.isDebug()) {
//            MHH.debug("応答区分 [" + replyKbn + "]");
//            MHH.debug("現在の試験結果（Ｂ系・ＭＮ） [" + currentMnSknKekkaNm + "]");
//            MHH.debug("現在の試験結果（Ｂ系・ＭＪ） [" + currentMjSknKekkaNm + "]");
//        }
//
//        // 試験結果（Ｂ系・ＭＮ）を設定
//        if (sikenkbCd != NullValueConstants.INT_NULL) {
//            String mnSknKekkaNm = getMnSknKekkaNm(sikenkbCd);
//
//            if (replyKbn == 1) {
//                // 試験結果取得の場合
//
//                if (sikenkbCd == SikenKBCdConstants.ORDER) {
//                    // 試験結果Ｂ系ＣＤが"検出順序異常"の場合
//
//                    if (currentMnSknKekkaNm != null
//                            && currentMnSknKekkaNm.equals(TEXT_WHITE_CIRCLE)) {
//                        // 現在の設定値が"○"の場合、上書きしない
//                        mnSknKekkaNm = currentMnSknKekkaNm;
//                    } else {
//
//                        if (currentMjSknKekkaNm != null
//                                && currentMjSknKekkaNm.equals(TEXT_WHITE_CIRCLE)) {
//                            // ＭＪが"○"の場合、"●"を設定
//                            mnSknKekkaNm = TEXT_BLACK_CIRCLE;
//                        }
//                    }
//
//
//                } else {
//                    if (currentMnSknKekkaNm != null
//                            && currentMnSknKekkaNm.equals(TEXT_WHITE_CIRCLE)) {
//                        // 現在の設定値が"○"の場合、上書きしない
//                        mnSknKekkaNm = currentMnSknKekkaNm;
//                    }
//                }
//            }
//
//            row1.setValueAt(mnSknKekkaNm, SystemAlarmTestConstants.INDEX_SIKENKB);
//            row1.setCellStyleAt(createSknKekkaMnbCellStyle(sikenkbCd, mnSknKekkaNm),
//                    SystemAlarmTestConstants.INDEX_SIKENKB);
//            // v3_1-56 追加開始
//            rsltInfo.setSknKekkaMnb(mnSknKekkaNm);
//        }
//
//        // 試験結果（Ｂ系・ＭＪ）を設定
//        if (sikenkbCd != NullValueConstants.INT_NULL) {
//            String mjSknKekkaNm = getMjSknKekkaNm(sikenkbCd);
//
//            if (replyKbn == 1) {
//                // 試験結果取得の場合
//
//                if (currentMjSknKekkaNm != null
//                        && currentMjSknKekkaNm.equals(TEXT_WHITE_CIRCLE)) {
//                    // 現在の設定値が"○"の場合、上書きしない
//                    mjSknKekkaNm = currentMjSknKekkaNm;
//                } else {
//
//                    if (sikenkbCd == SikenKBCdConstants.MJ_MN) {
//                        // 試験結果Ｂ系ＣＤが"ＭＪ／ＭＮ試験異常"の場合
//
//                        // 発生中警報（Ｂ系・ＭＪ）
//                        String keihoMjb = (String) row1.getValueAt(SystemAlarmTestConstants.INDEX_KEIHOMJB);
//                        // 発生中警報（Ｂ系・ＭＮ）
//                        String keihoMnb = (String) row1.getValueAt(SystemAlarmTestConstants.INDEX_KEIHOMNB);
//
//                        if ((keihoMjb == null || keihoMjb.equals(""))
//                                && (keihoMnb == null || keihoMnb.equals(""))) {
//                            // 発生中警報（Ｂ系・ＭＪ）、発生中警報（Ｂ系・ＭＮ）が両方とも
//                            // 警報なしの場合、""を設定
//                            mjSknKekkaNm = "";
//                        }
//                    }
//                    if (sikenkbCd == SikenKBCdConstants.ORDER) {
//                        // 試験結果Ｂ系ＣＤが"検出順序異常"の場合
//
//                        if (currentMnSknKekkaNm != null
//                                && currentMnSknKekkaNm.equals(TEXT_WHITE_CIRCLE)) {
//                            // ＭＮが"○"の場合、"●"を設定
//                            mjSknKekkaNm = TEXT_BLACK_CIRCLE;
//                        }
//                    }
//                }
//            }
//
//            row2.setValueAt(mjSknKekkaNm, SystemAlarmTestConstants.INDEX_SIKENKB);
//            row2.setCellStyleAt(createSknKekkaMjbCellStyle(sikenkbCd),
//                    SystemAlarmTestConstants.INDEX_SIKENKB);
//            // v3_1-56 追加行
//            rsltInfo.setSknKekkaMjb(mjSknKekkaNm);
//        }
      //IV-V1-2-1 削除終了

    }


    /**
     * <p>[概 要] テーブルの発生中警報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param keihoSmjmFlg 発生中警報（Ｍ系・ＳＭＪ）
     * @param keihoMjmFlg 発生中警報（Ｍ系・ＭＪ）
     * @param keihoTeimFlg 発生中警報（Ｍ系・停電）
     * @param keihoMnmFlg 発生中警報（Ｍ系・ＭＮ）
     * @param keihoMjbFlg 発生中警報（Ｂ系・ＭＪ）
     * @param keihoMnbFlg 発生中警報（Ｂ系・ＭＮ）
     */
    private void setKeihoColumn(
            int keihoSmjmFlg, int keihoMjmFlg, int keihoTeimFlg,
            int keihoMnmFlg, int keihoMjbFlg, int keihoMnbFlg) {

        //IV-V1-2-1 削除開始
//        IBaseTableRow row1 = getTableRow(0);
//
//        // 発生中警報（Ｍ系・ＳＭＪ）を設定
//        String text = "";
//        if (keihoSmjmFlg == KeihoSmjmFlgConstants.FLAG_ON) {
//            text = TEXT_BLACK_CIRCLE;
//        }
//        row1.setValueAt(text, SystemAlarmTestConstants.INDEX_KEIHOSMJM);
//        row1.setCellStyleAt(createKeihoCellStyle(0),
//                SystemAlarmTestConstants.INDEX_KEIHOSMJM);
//
//        // 発生中警報（Ｍ系・ＭＪ）を設定
//        text = "";
//        if (keihoMjmFlg == KeihoMjmFlgConstants.FLAG_ON) {
//            text = TEXT_BLACK_CIRCLE;
//        }
//        row1.setValueAt(text, SystemAlarmTestConstants.INDEX_KEIHOMJM);
//        row1.setCellStyleAt(createKeihoCellStyle(1),
//                SystemAlarmTestConstants.INDEX_KEIHOMJM);
//
//        // 発生中警報（Ｍ系・停電）を設定
//        text = "";
//        if (keihoTeimFlg == KeihoTeiMFlgConstants.FLAG_ON) {
//            text = TEXT_BLACK_CIRCLE;
//        }
//        row1.setValueAt(text, SystemAlarmTestConstants.INDEX_KEIHOTEIM);
//        row1.setCellStyleAt(createKeihoCellStyle(3),
//                SystemAlarmTestConstants.INDEX_KEIHOTEIM);
//
//        // 発生中警報（Ｍ系・ＭＮ）を設定
//        text = "";
//        if (keihoMnmFlg == KeihoMnmFlgConstants.FLAG_ON) {
//            text = TEXT_BLACK_CIRCLE;
//        }
//        row1.setValueAt(text, SystemAlarmTestConstants.INDEX_KEIHOMNM);
//        row1.setCellStyleAt(createKeihoCellStyle(2),
//                SystemAlarmTestConstants.INDEX_KEIHOMNM);
//
//        // 発生中警報（Ｂ系・ＭＪ）を設定
//        text = "";
//        if (keihoMjbFlg == KeihoMjbFlgConstants.FLAG_ON) {
//            text = TEXT_BLACK_CIRCLE;
//        }
//        row1.setValueAt(text, SystemAlarmTestConstants.INDEX_KEIHOMJB);
//        row1.setCellStyleAt(createKeihoCellStyle(1),
//                SystemAlarmTestConstants.INDEX_KEIHOMJB);
//
//        // 発生中警報（Ｂ系・ＭＮ）を設定
//        text = "";
//        if (keihoMnbFlg == KeihoMnbFlgConstants.FLAG_ON) {
//            text = TEXT_BLACK_CIRCLE;
//        }
//        row1.setValueAt(text, SystemAlarmTestConstants.INDEX_KEIHOMNB);
//        row1.setCellStyleAt(createKeihoCellStyle(2),
//                SystemAlarmTestConstants.INDEX_KEIHOMNB);
          //IV-V1-2-1 削除終了

    }


    /**
     * <p>[概 要] テーブルの試験状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sknjisCd 試験状態ＣＤ
     */
    private void setSknjColumn(String sknjisCd) {

        //IV-V1-2-1 削除開始
//        IBaseTableRow row1 = getTableRow(0);
//
//        // 試験状態を設定
//        String text = "";
//        if (sknjisCd != null) {
//            text = getSknjisNm(sknjisCd);
//            if (text != null) {
//                row1.setValueAt(text, SystemAlarmTestConstants.INDEX_SKNJIS);
//            }
//        }
        //IV-V1-2-1 削除終了

    }


    /**
     * <p>[概 要] テーブルの試験実施日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param text テキスト
     * @param pattern パターン
     */
    void setSikenMdtColumn(String text, int pattern) {

        //IV-V1-2-1 削除開始
//        IBaseTableRow row1 = getTableRow(0);
//
//        // 試験実施日時を設定
//        row1.setValueAt(text, SystemAlarmTestConstants.INDEX_SIKENMDT);
//        row1.setCellStyleAt(createSikenMdtCellStyle(pattern),
//                SystemAlarmTestConstants.INDEX_SIKENMDT);
        //IV-V1-2-1 削除終了

    }


    /**
     * <p>[概 要] 試験状態名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sknjisCd 試験状態ＣＤ
     * @return 試験状態名称
     */
    private String getSknjisNm(String sknjisCd) {

        //IV-V1-2-1 修正開始
//        SknjisNmInfoBO[] sknjisNmInfoBO
//            = frameCL.getInitInfo().getSknjisNmInfoBO();
//
//        int length = 0;
//        if (sknjisNmInfoBO != null) {
//            length = sknjisNmInfoBO.length;
//        }
//        for (int i = 0; i < length; i++) {
//            if (sknjisCd.equals(sknjisNmInfoBO[i].getSknjisCd())) {
//                return sknjisNmInfoBO[i].getSknjisNm();
//            }
//        }
//        return "？？？？？？？";
        return null;
        //IV-V1-2-1 修正終了
    }


    /**
     * <p>[概 要] ＭＮ試験結果名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sikenkCd 試験結果ＣＤ
     * @return ＭＮ試験結果名称
     */
    private String getMnSknKekkaNm(int sikenkCd) {

        //IV-V1-2-1 修正開始
//        SknKekkaNmInfoBO[] sknKekkaNmInfo
//        = frameCL.getInitInfo().getSknKekkaNmInfoBO();
//
//        for (int i = 0; i < sknKekkaNmInfo.length; i++) {
//            if (sikenkCd == sknKekkaNmInfo[i].getSknKekkaCd()) {
//                return sknKekkaNmInfo[i].getMnSknKekkaNm();
//            }
//        }
//
//        return "？";
        return null;
        //IV-V1-2-1 修正終了
    }


    /**
     * <p>[概 要] ＭＪ試験結果名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sikenkCd 試験結果ＣＤ
     * @return ＭＪ試験結果名称
     */
    private String getMjSknKekkaNm(int sikenkCd) {

        //IV-V1-2-1 修正開始
//        SknKekkaNmInfoBO[] sknKekkaNmInfo
//        = frameCL.getInitInfo().getSknKekkaNmInfoBO();
//
//        for (int i = 0; i < sknKekkaNmInfo.length; i++) {
//            if (sikenkCd == sknKekkaNmInfo[i].getSknKekkaCd()) {
//                return sknKekkaNmInfo[i].getMjSknKekkaNm();
//            }
//        }
//
//        return "？";
        return null;
        //IV-V1-2-1 修正終了
    }


    /**
     * <p>[概 要] 情報転送装置情報を設定します。</p>
     * <p>[詳 細] テーブルの選択、ビル、フロア、設備・号器を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newInfoTransEquipInfoBO 情報転送装置情報
     * @param initFlg 初期フラグ
     */
    private void setInfoTransEquipInfo(InfoTransEquipInfoBO newInfoTransEquipInfoBO, boolean initFlg) {

        //IV-V1-2-1 削除開始
//        IBaseTableRow row1 = getTableRow(0);
//        IBaseTableRow row2 = getTableRow(1);
//
//        if (initFlg) {
//            // 選択チェックボックスを設定
//            row1.setValueAt(getCheckBoxSelection(), SystemAlarmTestConstants.INDEX_SELECT);
//        }
//
//        // ビルを設定
//        row1.setValueAt(createBillText(
//                newInfoTransEquipInfoBO.getBillId(),
//                newInfoTransEquipInfoBO.getBlrankCd(),
//                newInfoTransEquipInfoBO.getBlrankNm(),
//                newInfoTransEquipInfoBO.getBillNm()), SystemAlarmTestConstants.INDEX_BILL);
//
//
//        // ビルツールチップをクリア
//        List toolTipText = getToolTipText();
//        if (toolTipText != null) {
//            toolTipText.clear();
//        }
//
//        // ビルツールチップを設定
//        addToolTipText(new JCCellRange(
//                0, SystemAlarmTestConstants.INDEX_BILL, 1, SystemAlarmTestConstants.INDEX_BILL),
//                SystemAlarmTestCL.createToolTipText(
//                        newInfoTransEquipInfoBO.getBillId(),
//                        newInfoTransEquipInfoBO.getBillKnm(),
//                        newInfoTransEquipInfoBO.getSisnkaiNm()));
//
//        // フロアを設定
//        row1.setValueAt(newInfoTransEquipInfoBO.getFloorNm(), SystemAlarmTestConstants.INDEX_FLOOR);
//
//        String[] equipGoki = createEquipGokiText(newInfoTransEquipInfoBO.getXferRid(),
//                                                newInfoTransEquipInfoBO.getXferCnm(),
//                                                newInfoTransEquipInfoBO.getXferKnm(),
//                                                newInfoTransEquipInfoBO.getGoki());
//        // 設備・号器を設定
//        row1.setValueAt(equipGoki[0], SystemAlarmTestConstants.INDEX_EQUIPGOKI);
//        row2.setValueAt(equipGoki[1], SystemAlarmTestConstants.INDEX_EQUIPGOKI);
//
//        // v3_2-365 追加開始
//        // 特異情報有無（ビル）を設定
//        if (newInfoTransEquipInfoBO.getTokuiInfoFlgBill() == TokuiInfoUmConstants.ARI) {
//            // 特異情報有りマークを設定
//            row1.setValueAt(ImageIconConstants.IMAGE_TOKUI_L.getImage(), SystemAlarmTestConstants.INDEX_TOKUI_BILL);
//            // 特異情報有りツールチップを設定
//            addToolTipText(new JCCellRange(
//                    0, SystemAlarmTestConstants.INDEX_TOKUI_BILL, 1, SystemAlarmTestConstants.INDEX_TOKUI_BILL),
//                    SystemAlarmTestConstants.TOOLTIPTEXT_TOKUI_ARI);
//        }
//        // 特異情報有無（情報転送装置）を設定
//        if (newInfoTransEquipInfoBO.getTokuiInfoFlgXfer() == TokuiInfoUmConstants.ARI) {
//            // 特異情報有りマークを設定
//            row1.setValueAt(ImageIconConstants.IMAGE_TOKUI_L.getImage(), SystemAlarmTestConstants.INDEX_TOKUI_M_KEI);
//            // 特異情報有りツールチップを設定
//            addToolTipText(new JCCellRange(
//                    0, SystemAlarmTestConstants.INDEX_TOKUI_M_KEI, 1, SystemAlarmTestConstants.INDEX_TOKUI_M_KEI),
//                    SystemAlarmTestConstants.TOOLTIPTEXT_TOKUI_ARI);
//        }
//        // 特異情報有無（ＳＩＲＵ）を設定
//        if (newInfoTransEquipInfoBO.getTokuiInfoFlgSiru() == TokuiInfoUmConstants.ARI) {
//            // 特異情報有りマークを設定
//            row1.setValueAt(ImageIconConstants.IMAGE_TOKUI_L.getImage(), SystemAlarmTestConstants.INDEX_TOKUI_B_KEI);
//            // 特異情報有りツールチップを設定
//            addToolTipText(new JCCellRange(
//                    0, SystemAlarmTestConstants.INDEX_TOKUI_B_KEI, 1, SystemAlarmTestConstants.INDEX_TOKUI_B_KEI),
//                    SystemAlarmTestConstants.TOOLTIPTEXT_TOKUI_ARI);
//        }
        // v3_2-365 追加終了
        //IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] テーブル行のビルのセルに表示させるテキストを作成し
     *            その文字列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billId ビルＩＤ
     * @param blrankCd ビルランクＣＤ
     * @param blrankNm ビルランク名称
     * @param billNm ビル名称
     * @return ビルテキストフィールドに表示させるテキスト
     */
    private String createBillText(String billId, int blrankCd, String blrankNm,
        String billNm) {

        //IV-V1-2-1 修正開始
//        String blrankText = blrankNm != null ? blrankNm : "";
//        String billText = billNm != null ? billNm : "";
//        return blrankText + billText;
        return null;
        //IV-V1-2-1 修正終了
    }

    /**
     * <p>[概 要] 設備・号器カラムに表示させるテキストを作成し
     *            その文字列を返します。</p>
     * <p>[詳 細] １行目：情報転送装置名称(共有) + 号器
     *            ２行目：情報転送装置名称(個別)
     *            また、号器は32バイト目の ZZZ9 に編集します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param xferRid 情報転送装置履歴ＩＤ
     * @param xferCnm 情報転送装置名称(共有)
     * @param xferKnm 情報転送装置名称(個別)
     * @param goki 号器
     * @return 設備・号器カラムに表示させるテキスト
     */
    private String[] createEquipGokiText(long xferRid, String xferCnm,
                            String xferKnm, int goki) {

        //IV-V1-2-1 修正開始
//        String[] equipGoki = new String[2];
//
//        String setEquip = "";
//        if (xferCnm != null) {
//            setEquip = xferCnm.trim() + " ";
//        }
//
//        String setGoki = "";
//        if (goki != NullValueConstants.INT_NULL) {
//
//            setGoki = String.valueOf(goki);
//        } else {
//
//            setGoki = "????";
//        }
//
//        equipGoki[0] = StringUtil.rightPadding(setEquip, " ", 31)
//                        + StringUtil.leftPadding(setGoki, " ", 4);
//
//        if (xferKnm != null) {
//            equipGoki[1] = xferKnm.trim();
//        } else {
//            equipGoki[1] = "－";
//        }
//
//        return equipGoki;
        return null;
        //IV-V1-2-1 修正終了
    }


    /**
     * <p>[概 要] 選択チェックボックスのアクションを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event アクションイベント
     * @param chkBox 選択チェックボックス
     */
    private void chkBoxActionPerformed(ActionEvent event, BaseCheckBox chkBox) {
        //IV-V1-2-1 削除開始
        // v3_1-56 変更開始
        //frameCL.chkBoxActionPerformed(event, chkBox);
        frameCL.chkBoxActionPerformed(event, chkBox, this);
        // v3_1-56 変更終了
        //IV-V1-2-1 削除終了
    }


    /**
     * <p>[概 要] 選択チェックボックスを返します。</p>
     * <p>[詳 細] 選択セルに設定する選択チェックボックスを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 選択チェックボックス
     */
    private BaseCheckBox getCheckBoxSelection() {

        //IV-V1-2-1 修正開始
//        // 選択チェックボックスを作成
//        final BaseCheckBox chkBox = new BaseCheckBox();
//        // 選択チェックボックスのアクションを設定
//        chkBox.addActionListener(new ActionListener() {
//            public void actionPerformed(ActionEvent e) {
//                chkBoxActionPerformed(e, chkBox);
//            }
//        });
//        // 選択チェックボックスのサイズを設定
//        chkBox.setSize(20, 20);
//        // 選択チェックボックスを非選択状態に設定
//        chkBox.setSelected(false);
//        // 選択チェックボックスを透明化に設定
//        chkBox.setOpaque(false);
//
//        return chkBox;
        return null;
        //IV-V1-2-1 修正終了
    }


    /**
     * <p>[概 要] 選択チェックボックスの活性状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param enabled 活性状態
     */
    void setEnabledSelChkBox(boolean enabled) {

        //IV-V1-2-1 削除開始
//        BaseCheckBox chkBox = (BaseCheckBox) getTableRow(0).getValueAt(
//                SystemAlarmTestConstants.INDEX_SELECT);
//
//        if (chkBox != null) {
//
//            // チェックボックスの活性状態を設定
//            chkBox.setEnabled(enabled);
//        }
        //IV-V1-2-1 削除終了

    }


    /**
     * <p>[概 要] 選択チェックボックスの選択状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param selected 選択状態
     */
    void setSelectedSelChkBox(boolean selected) {

        //IV-V1-2-1 削除開始
//        BaseCheckBox chkBox = (BaseCheckBox) getTableRow(0).getValueAt(
//                SystemAlarmTestConstants.INDEX_SELECT);
//
//        if (chkBox != null) {
//
//            // v3_1-56 変更開始
//            // チェックボックスの選択状態を設定
//            //chkBox.setSelected(selected);
//            if (!isHidden()) {
//                // 表示されている行の場合
//
//                // チェックボックスの選択状態を設定
//                chkBox.setSelected(selected);
//            }
//            if (frameCL.getCheckBoxNonDisp().isSelected() && !isSelectedSelChkBox()) {
//                setHidden(true);
//            }
//            // v3_1-56 変更終了
//        }
        //IV-V1-2-1 削除終了
    }


    /**
     * <p>[概 要] 選択チェックボックスの選択状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 選択状態
     */
    boolean isSelectedSelChkBox() {

        //IV-V1-2-1 削除開始
//        BaseCheckBox chkBox = (BaseCheckBox) getTableRow(0).getValueAt(
//                SystemAlarmTestConstants.INDEX_SELECT);
//
//        if (chkBox != null) {
//
//            // チェックボックスの選択状態を返す
//            return chkBox.isSelected();
//        }
        //IV-V1-2-1 削除終了
        return false;
    }


    /**
     * <p>[概 要] 試験実施日時のセルスタイルを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param pattern パターン
     */
    void setSikenMdtCellStyle(int pattern) {

        //IV-V1-2-1 削除開始
//        IBaseTableRow row = getTableRow(0);
//        row.setCellStyleAt(createSikenMdtCellStyle(pattern),
//                SystemAlarmTestConstants.INDEX_SIKENMDT);
        //IV-V1-2-1 削除終了
    }


    /**
     * <p>[概 要] 試験実施日時のセルスタイルを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param pattern パターン
     * @return セルスタイル
     */
    private BaseCellStyle createSikenMdtCellStyle(int pattern) {

        //IV-V1-2-1 修正開始
//        BaseCellStyle cellStyle = new BaseCellStyle();
//        cellStyle.setEditable(false);
//
//        if (pattern == 0) {
//            // 文字色：赤、強調表示
//            cellStyle.setForeground(SystemAlarmTestConstants.CHAR_DURING_SIKEN);
//            cellStyle.setFont(FontFactory.getDefaultBoldFont());
//        } else if (pattern == 1) {
//            // 文字色：青、強調表示
//            cellStyle.setForeground(SystemAlarmTestConstants.CHAR_SIKEN_MDT);
//            cellStyle.setFont(FontFactory.getDefaultBoldFont());
//        } else {
//            // 文字色：黒、強調表示なし
//            cellStyle.setForeground(SystemAlarmTestConstants.CHAR_BASE);
//            cellStyle.setFont(FontFactory.getDefaultPlainFont());
//        }
//
//        // ボーダーサイドを |￣| に設定
//        cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
//            | JCTableEnum.BORDERSIDE_RIGHT | JCTableEnum.BORDERSIDE_TOP);
//        cellStyle.setHorizontalAlignment(JCTableEnum.CENTER);
//        cellStyle.setVerticalAlignment(JCTableEnum.CENTER);
//
//        return cellStyle;
        return null;
        //IV-V1-2-1 修正終了
    }


    /**
     * <p>[概 要] 試験結果（Ｍ系・ＭＮ）のセルスタイルを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sikenkCd 試験結果ＣＤ
     * @return セルスタイル
     */
    private BaseCellStyle createSknKekkaMnmCellStyle(int sikenkCd) {

        //IV-V1-2-1 修正開始
//        BaseCellStyle cellStyle = new BaseCellStyle();
//        cellStyle.setEditable(false);
//
//        if (sikenkCd == SikenKMCdConstants.NOMAL
//                || sikenkCd == SikenKMCdConstants.MJ) {
//            // 文字色：黄、強調表示なし
//            cellStyle.setForeground(SystemAlarmTestConstants.CHAR_MN);
//            cellStyle.setFont(FontFactory.getDefaultPlainFont());
//        } else {
//            // 文字色：赤、強調表示
//            cellStyle.setForeground(SystemAlarmTestConstants.CHAR_TRBL);
//            cellStyle.setFont(FontFactory.getDefaultBoldFont());
//        }
//
//        // ボーダーサイドを |￣| に設定
//        cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
//            | JCTableEnum.BORDERSIDE_RIGHT | JCTableEnum.BORDERSIDE_TOP);
//        cellStyle.setHorizontalAlignment(JCTableEnum.CENTER);
//        cellStyle.setVerticalAlignment(JCTableEnum.CENTER);
//
//        return cellStyle;
        return null;
        //IV-V1-2-1 修正終了
    }


    /**
     * <p>[概 要] 試験結果（Ｍ系・ＭＪ）のセルスタイルを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sikenkCd 試験結果ＣＤ
     * @return セルスタイル
     */
    private BaseCellStyle createSknKekkaMjmCellStyle(int sikenkCd) {

        //IV-V1-2-1 修正開始
//        BaseCellStyle cellStyle = new BaseCellStyle();
//        cellStyle.setEditable(false);
//
//        if (sikenkCd == SikenKMCdConstants.NOMAL
//                || sikenkCd == SikenKMCdConstants.MN) {
//            // 文字色：赤、強調表示なし
//            cellStyle.setForeground(SystemAlarmTestConstants.CHAR_MJ);
//            cellStyle.setFont(FontFactory.getDefaultPlainFont());
//        } else {
//            // 文字色：赤、強調表示
//            cellStyle.setForeground(SystemAlarmTestConstants.CHAR_TRBL);
//            cellStyle.setFont(FontFactory.getDefaultBoldFont());
//        }
//
//        // ボーダーサイドを |＿| に設定
//        cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
//            | JCTableEnum.BORDERSIDE_RIGHT | JCTableEnum.BORDERSIDE_BOTTOM);
//        cellStyle.setHorizontalAlignment(JCTableEnum.CENTER);
//        cellStyle.setVerticalAlignment(JCTableEnum.CENTER);
//
//        return cellStyle;
        return null;
        //IV-V1-2-1 修正終了
    }


    /**
     * <p>[概 要] 試験結果（Ｂ系・ＭＮ）のセルスタイルを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sikenkCd 試験結果ＣＤ
     * @param sknKekkaNm 試験結果名称
     * @return セルスタイル
     */
    private BaseCellStyle createSknKekkaMnbCellStyle(int sikenkCd, String sknKekkaNm) {

        //IV-V1-2-1 修正開始
//        BaseCellStyle cellStyle = new BaseCellStyle();
//        cellStyle.setEditable(false);
//
//        if (sikenkCd == SIKENKCD_OBLINE) {
//            // 文字色：黒、強調表示なし
//            cellStyle.setForeground(SystemAlarmTestConstants.CHAR_BASE);
//            cellStyle.setFont(FontFactory.getDefaultPlainFont());
//        } else if (sikenkCd == SikenKBCdConstants.MN
//                || sikenkCd == SikenKBCdConstants.MJ_MN) {
//            if (sknKekkaNm.equals(TEXT_WHITE_CIRCLE)) {
//                // ○の場合、文字色：黄
//                cellStyle.setForeground(SystemAlarmTestConstants.CHAR_MN);
//            } else {
//                // ○以外の場合、文字色：赤
//                cellStyle.setForeground(SystemAlarmTestConstants.CHAR_TRBL);
//            }
//            // 強調表示
//            cellStyle.setFont(FontFactory.getDefaultBoldFont());
//        } else if (sikenkCd == SikenKBCdConstants.ORDER
//                || sikenkCd == SIKENKCD_COMMTRBL) {
//            // 文字色：赤、強調表示
//            cellStyle.setForeground(SystemAlarmTestConstants.CHAR_TRBL);
//            cellStyle.setFont(FontFactory.getDefaultBoldFont());
//        } else {
//            // 文字色：黄、強調表示
//            cellStyle.setForeground(SystemAlarmTestConstants.CHAR_MN);
//            cellStyle.setFont(FontFactory.getDefaultBoldFont());
//        }
//
//        // ボーダーサイドを |￣| に設定
//        cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
//            | JCTableEnum.BORDERSIDE_RIGHT | JCTableEnum.BORDERSIDE_TOP);
//        cellStyle.setHorizontalAlignment(JCTableEnum.CENTER);
//        cellStyle.setVerticalAlignment(JCTableEnum.CENTER);
//
//        return cellStyle;
        return null;
        //IV-V1-2-1 修正終了
    }


    /**
     * <p>[概 要] 試験結果（Ｂ系・ＭＪ）のセルスタイルを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sikenkCd 試験結果ＣＤ
     * @return セルスタイル
     */
    private BaseCellStyle createSknKekkaMjbCellStyle(int sikenkCd) {

        //IV-V1-2-1 修正開始
//        BaseCellStyle cellStyle = new BaseCellStyle();
//        cellStyle.setEditable(false);
//
//        // 文字色：赤、強調表示
//        cellStyle.setForeground(SystemAlarmTestConstants.CHAR_MJ);
//        cellStyle.setFont(FontFactory.getDefaultBoldFont());
//
//        // ボーダーサイドを |＿| に設定
//        cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
//            | JCTableEnum.BORDERSIDE_RIGHT | JCTableEnum.BORDERSIDE_BOTTOM);
//        cellStyle.setHorizontalAlignment(JCTableEnum.CENTER);
//        cellStyle.setVerticalAlignment(JCTableEnum.CENTER);
//
//        return cellStyle;
        return null;
        //IV-V1-2-1 修正終了
    }


    /**
     * <p>[概 要] 発生中警報のセルスタイルを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param pattern パターン
     * @return セルスタイル
     */
    private BaseCellStyle createKeihoCellStyle(int pattern) {

        //IV-V1-2-1 修正開始
//        BaseCellStyle cellStyle = new BaseCellStyle();
//        cellStyle.setEditable(false);
//
//        if (pattern == 0) {
//            // 文字色：赤
//            cellStyle.setForeground(SystemAlarmTestConstants.CHAR_SMJ);
//        } else if (pattern == 1) {
//            // 文字色：赤
//            cellStyle.setForeground(SystemAlarmTestConstants.CHAR_MJ);
//        } else if (pattern == 2) {
//            // 文字色：黄
//            cellStyle.setForeground(SystemAlarmTestConstants.CHAR_MN);
//        } else {
//            // 文字色：緑
//            cellStyle.setForeground(SystemAlarmTestConstants.CHAR_POWERFAIL);
//        }
//
//        // ボーダーサイドを □ に設定
//        cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_ALL);
//        cellStyle.setHorizontalAlignment(JCTableEnum.CENTER);
//        cellStyle.setVerticalAlignment(JCTableEnum.CENTER);
//
//        return cellStyle;
        return null;
        //IV-V1-2-1 削除終了
    }


    /**
     * <p>[概 要] ヘッダのセルスタイルを作成し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowIndex 行インデックス
     * @param columnIndex 列インデックス
     * @return セルスタイル
     */
    static BaseCellStyle createHeaderCellStyle(int rowIndex, int columnIndex) {

        //IV-V1-2-1 修正開始
//        BaseCellStyle cellStyle = new BaseCellStyle();
//        cellStyle.setEditable(false);
//        int cellBorderSide = 0;
//        // セルスタイルにセルボーダーを設定
//        cellStyle.setCellBorder(new JCCellBorder(JCTableEnum.BORDER_OUT));
//        cellBorderSide = JCTableEnum.BORDERSIDE_ALL;
//
//        cellStyle.setCellBorderSides(cellBorderSide);
//        cellStyle.setHorizontalAlignment(JCTableEnum.CENTER);
//        if (rowIndex == 2
//            // v3_2-365 変更行
//            //    && (columnIndex > 5 && columnIndex < 12)) {
//                && (columnIndex > 8 && columnIndex < 15)) {
//            cellStyle.setVerticalAlignment(JCTableEnum.BOTTOM);
//        } else {
//            cellStyle.setVerticalAlignment(JCTableEnum.CENTER);
//        }
//        return cellStyle;
        return null;
        //IV-V1-2-1 削除終了
    }


    /**
     * <p>[概 要] データ行のセルスタイルを作成し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setDataCellStyle() {

        //IV-V1-2-1 削除開始
//        IBaseTableRow row1 = getTableRow(0);
//        IBaseTableRow row2 = getTableRow(1);
//
//        BaseCellStyle cellStyle1 = new BaseCellStyle();
//        cellStyle1.setEditable(false);
//        int cellBorderSide1 = 0;
//        // セルスタイルにセルボーダーを設定
//        //cellStyle.setCellBorder(new JCCellBorder(JCTableEnum.BORDER_OUT));
//        cellBorderSide1 = JCTableEnum.BORDERSIDE_LEFT
//                | JCTableEnum.BORDERSIDE_RIGHT
//                | JCTableEnum.BORDERSIDE_TOP;
//
//        cellStyle1.setCellBorderSides(cellBorderSide1);
//
//        row1.setCellStyleAt(cellStyle1, SystemAlarmTestConstants.INDEX_BILL);
//        row1.setCellStyleAt(cellStyle1, SystemAlarmTestConstants.INDEX_FLOOR);
//        row1.setCellStyleAt(cellStyle1, SystemAlarmTestConstants.INDEX_EQUIPGOKI);
//        row1.setCellStyleAt(cellStyle1, SystemAlarmTestConstants.INDEX_SKNJIS);
//
//
//        BaseCellStyle cellStyle2 = new BaseCellStyle();
//        cellStyle2.setEditable(false);
//        int cellBorderSide2 = 0;
//        cellBorderSide2 = JCTableEnum.BORDERSIDE_LEFT
//                | JCTableEnum.BORDERSIDE_RIGHT
//                | JCTableEnum.BORDERSIDE_BOTTOM;
//
//        cellStyle2.setCellBorderSides(cellBorderSide2);
//
//        row2.setCellStyleAt(cellStyle2, SystemAlarmTestConstants.INDEX_BILL);
//        row2.setCellStyleAt(cellStyle2, SystemAlarmTestConstants.INDEX_FLOOR);
//        row2.setCellStyleAt(cellStyle2, SystemAlarmTestConstants.INDEX_EQUIPGOKI);
//        row2.setCellStyleAt(cellStyle2, SystemAlarmTestConstants.INDEX_SKNJIS);
//
//
//        BaseCellStyle cellStyle3 = new BaseCellStyle();
//        cellStyle3.setEditable(false);
//        int cellBorderSide3 = 0;
//        cellBorderSide3 = JCTableEnum.BORDERSIDE_LEFT
//                | JCTableEnum.BORDERSIDE_RIGHT
//                | JCTableEnum.BORDERSIDE_TOP;
//
//        cellStyle3.setCellBorderSides(cellBorderSide3);
//        cellStyle3.setHorizontalAlignment(JCTableEnum.CENTER);
//        cellStyle3.setVerticalAlignment(JCTableEnum.CENTER);
//
//        row1.setCellStyleAt(cellStyle3, SystemAlarmTestConstants.INDEX_SIKENKM);
//        row1.setCellStyleAt(cellStyle3, SystemAlarmTestConstants.INDEX_SIKENKB);
//        row1.setCellStyleAt(cellStyle3, SystemAlarmTestConstants.INDEX_SIKENMDT);
//
//
//        BaseCellStyle cellStyle4 = new BaseCellStyle();
//        cellStyle4.setEditable(false);
//        int cellBorderSide4 = 0;
//        cellBorderSide4 = JCTableEnum.BORDERSIDE_LEFT
//                | JCTableEnum.BORDERSIDE_RIGHT
//                | JCTableEnum.BORDERSIDE_BOTTOM;
//
//        cellStyle4.setCellBorderSides(cellBorderSide4);
//        cellStyle4.setHorizontalAlignment(JCTableEnum.CENTER);
//        cellStyle4.setVerticalAlignment(JCTableEnum.CENTER);
//
//        row2.setCellStyleAt(cellStyle4, SystemAlarmTestConstants.INDEX_SIKENKM);
//        row2.setCellStyleAt(cellStyle4, SystemAlarmTestConstants.INDEX_SIKENKB);
//        row2.setCellStyleAt(cellStyle4, SystemAlarmTestConstants.INDEX_SIKENMDT);
//
//
//        BaseCellStyle cellStyle5 = new BaseCellStyle();
//        cellStyle5.setEditable(false);
//        int cellBorderSide5 = 0;
//        cellBorderSide5 = JCTableEnum.BORDERSIDE_ALL;
//
//        cellStyle5.setCellBorderSides(cellBorderSide5);
//        cellStyle5.setHorizontalAlignment(JCTableEnum.CENTER);
//        cellStyle5.setVerticalAlignment(JCTableEnum.CENTER);
//
//        row1.setCellStyleAt(cellStyle5, SystemAlarmTestConstants.INDEX_SELECT);
//
//
//        BaseCellStyle cellStyle6 = new BaseCellStyle();
//        cellStyle6.setEditable(false);
//        int cellBorderSide6 = 0;
//        cellBorderSide6 = JCTableEnum.BORDERSIDE_ALL;
//
//        cellStyle6.setCellBorderSides(cellBorderSide6);
//        cellStyle6.setHorizontalAlignment(JCTableEnum.CENTER);
//        cellStyle6.setVerticalAlignment(JCTableEnum.CENTER);
//
//        row1.setCellStyleAt(cellStyle6, SystemAlarmTestConstants.INDEX_KEIHOSMJM);
//        row1.setCellStyleAt(cellStyle6, SystemAlarmTestConstants.INDEX_KEIHOMJM);
//        row1.setCellStyleAt(cellStyle6, SystemAlarmTestConstants.INDEX_KEIHOTEIM);
//        row1.setCellStyleAt(cellStyle6, SystemAlarmTestConstants.INDEX_KEIHOMNM);
//        row1.setCellStyleAt(cellStyle6, SystemAlarmTestConstants.INDEX_KEIHOMJB);
//        row1.setCellStyleAt(cellStyle6, SystemAlarmTestConstants.INDEX_KEIHOMNB);
//
//        // v3_2-365 追加開始
//        BaseCellStyle cellStyle7 = new BaseCellStyle();
//        cellStyle7.setEditable(false);
//        int cellBorderSide7 = 0;
//        cellBorderSide7 = JCTableEnum.BORDERSIDE_ALL;
//
//        cellStyle7.setCellBorderSides(cellBorderSide7);
//        cellStyle7.setHorizontalAlignment(JCTableEnum.CENTER);
//        cellStyle7.setVerticalAlignment(JCTableEnum.CENTER);
//
//        row1.setCellStyleAt(cellStyle7, SystemAlarmTestConstants.INDEX_TOKUI_BILL);
//
//        BaseCellStyle cellStyle8 = new BaseCellStyle();
//        cellStyle8.setEditable(false);
//        int cellBorderSide8 = 0;
//        cellBorderSide8 = JCTableEnum.BORDERSIDE_ALL;
//
//        cellStyle8.setCellBorderSides(cellBorderSide8);
//        cellStyle8.setHorizontalAlignment(JCTableEnum.CENTER);
//        cellStyle8.setVerticalAlignment(JCTableEnum.CENTER);
//
//        row1.setCellStyleAt(cellStyle8, SystemAlarmTestConstants.INDEX_TOKUI_M_KEI);
//
//        BaseCellStyle cellStyle9 = new BaseCellStyle();
//        cellStyle9.setEditable(false);
//        int cellBorderSide9 = 0;
//        cellBorderSide9 = JCTableEnum.BORDERSIDE_ALL;
//
//        cellStyle9.setCellBorderSides(cellBorderSide9);
//        cellStyle9.setHorizontalAlignment(JCTableEnum.CENTER);
//        cellStyle9.setVerticalAlignment(JCTableEnum.CENTER);
//
//        row1.setCellStyleAt(cellStyle9, SystemAlarmTestConstants.INDEX_TOKUI_B_KEI);
        // v3_2-365 追加終了      
        //IV-V1-2-1 削除終了
    }


    /**
     * <p>[概 要] 指定された日時を"YYYY/MM/DD HH:MI"の形式で返します。</p>
     * <p>[詳 細] 月、日、時はゼロサプレスして半角空白に置換します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param date 日付書式"YYYYMMDDHHMI"の文字列
     * @return フォーマットした日時
     */
    private String formatDate(String date) {

        //IV-V1-2-1 修正開始
//        if (date == null || date.length() < 12) {
//            return "";
//        }
//
//        // 月、日、時はゼロサプレス
//        String year = date.substring(0, 4);
//        String month = date.substring(4, 5).equals("0")
//                        ? SPACE_HAN + date.substring(5, 6) : date.substring(4, 6);
//        String day = date.substring(6, 7).equals("0")
//                        ? SPACE_HAN + date.substring(7, 8) : date.substring(6, 8);
//        String hour = date.substring(8, 9).equals("0")
//                        ? SPACE_HAN + date.substring(9, 10) : date.substring(8, 10);
//        String minute = date.substring(10, 12);
//
//        return year + "/" + month + "/" + day + SPACE_HAN + hour + ":" + minute;
        return null;
        //IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 行グループを表示変更フラグに沿った表示状態に設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     * @param hide 表示変更フラグ
     */
    void setHidden(boolean hide) {

        //IV-V1-2-1 削除開始
//        BaseTable viewTable = frameCL.getVisibleTable();
//        BaseTableDataModel dataModel = (BaseTableDataModel) viewTable.getDataSource();
//        int dataIndex = dataModel.getDataRowIndex(this);
//
//        // システム警報試験対象外の場合、パラメータの状態に関わらず常に非表示
//        if (!infoTransEquipInfoBO.isSystemAlarmTestTargetFlg()) {
//            hide = true;
//        }
//
//        int row = this.getGroupRowCount();
//
//        for (int i = 0; i < row; i++) {
//            IBaseTableRow rowTmp = this.getTableRow(i);
//            rowTmp.setHidden(hide);
//            if (-1 < dataIndex) {
//                viewTable.setRowHidden(dataIndex, hide);
//                dataIndex++;
//            }
//        }
//        isHidden = hide;
        //IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 表示フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     * @return 表示されている行かどうかを判定するフラグ
     */
    boolean isHidden() {

        //IV-V1-2-1 修正行
        //return isHidden;
        return false;
    }

    /**
     * <p>[概 要] Ｍ系の警報通知有りを編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     */
    void setAlarmNoticeMKei() {

        //IV-V1-2-1 削除開始
//        IBaseTableRow row1 = getTableRow(0);
//        IBaseTableRow row2 = getTableRow(1);
//
//        BaseCellStyle c1 = row1.getCellStyleAt(SystemAlarmTestConstants.INDEX_SIKENKM);
//        BaseCellStyle c2 = row2.getCellStyleAt(SystemAlarmTestConstants.INDEX_SIKENKM);
//
//        // 文字色：黒、強調表示なし
//        c1.setForeground(SystemAlarmTestConstants.CHAR_BASE);
//        c1.setFont(FontFactory.getDefaultPlainFont());
//        c2.setForeground(SystemAlarmTestConstants.CHAR_BASE);
//        c2.setFont(FontFactory.getDefaultPlainFont());
//
//        row1.setValueAt(SystemAlarmTestConstants.MESSAGE_ALARM_NOTICE_UPPER, SystemAlarmTestConstants.INDEX_SIKENKM);
//        row2.setValueAt(SystemAlarmTestConstants.MESSAGE_ALARM_NOTICE_LOWER, SystemAlarmTestConstants.INDEX_SIKENKM);
        //IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] Ｂ系の警報通知有りを編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     */
    void setAlarmNoticeBKei() {

        //IV-V1-2-1 削除開始
//        IBaseTableRow row1 = getTableRow(0);
//        IBaseTableRow row2 = getTableRow(1);
//
//        BaseCellStyle c1 = row1.getCellStyleAt(SystemAlarmTestConstants.INDEX_SIKENKB);
//        BaseCellStyle c2 = row2.getCellStyleAt(SystemAlarmTestConstants.INDEX_SIKENKB);
//
//        // 文字色：黒、強調表示なし
//        c1.setForeground(SystemAlarmTestConstants.CHAR_BASE);
//        c1.setFont(FontFactory.getDefaultPlainFont());
//        c2.setForeground(SystemAlarmTestConstants.CHAR_BASE);
//        c2.setFont(FontFactory.getDefaultPlainFont());
//
//        row1.setValueAt(SystemAlarmTestConstants.MESSAGE_ALARM_NOTICE_UPPER, SystemAlarmTestConstants.INDEX_SIKENKB);
//        row2.setValueAt(SystemAlarmTestConstants.MESSAGE_ALARM_NOTICE_LOWER, SystemAlarmTestConstants.INDEX_SIKENKB);
        //IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 試験結果情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     * @param newRsltInfo 試験結果情報
     */
    void setRsltInfo(SystemAlarmTestRsltInfo newRsltInfo) {
        //IV-V1-2-1 削除行
        //rsltInfo = newRsltInfo;
    }

    /**
     * <p>[概 要] 試験結果情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     * @return 試験結果情報
     */
    SystemAlarmTestRsltInfo getRsltInfo() {
        //IV-V1-2-1 削除行
        //return rsltInfo;
        return null;
    }

    /**
     * <p>[概 要] Ｍ系警報履歴情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     * @return Ｍ系警報履歴情報
     */
    KeihorInfoBO getKeihorInfoMKei() {
        //IV-V1-2-1 修正行
        //return keihorInfoMKei;
        return null;
    }

    /**
     * <p>[概 要] Ｍ系警報履歴情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihorInfoMKei Ｍ系警報履歴情報
     */
    void setKeihorInfoMKei(KeihorInfoBO newKeihorInfoMKei) {
        //IV-V1-2-1 削除行
        //keihorInfoMKei = newKeihorInfoMKei;
    }

    /**
     * <p>[概 要] Ｂ系警報履歴情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     * @return Ｂ系警報履歴情報
     */
    KeihorInfoBO getKeihorInfoBKei() {
        //IV-V1-2-1 修正行
        //return keihorInfoBKei;
        return null;
    }

    /**
     * <p>[概 要] Ｂ系警報履歴情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihorInfoBKei Ｂ系警報履歴情報
     */
    void setKeihorInfoBKei(KeihorInfoBO newKeihorInfoBKei) {
        //IV-V1-2-1 削除行
        //keihorInfoBKei = newKeihorInfoBKei;
    }

    /**
     * <p>[概 要] TBSE-B情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     * @param newTbseBInfo TBSE-B情報
     */
    void setTbseBInfo(SystemAlarmTestTbseBInfo newTbseBInfo) {
        //IV-V1-2-1 削除行
        //tbseBInfo = newTbseBInfo;
    }

    /**
     * <p>[概 要] TBSE-B情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     * @return TBSE-B情報
     */
    SystemAlarmTestTbseBInfo getTbseBInfo() {
        //IV-V1-2-1 修正行
        //return tbseBInfo;
        return null;
    }

    /**
     * <p>[概 要] 警報通知情報をクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     */
    void clearAlarmNotice() {

        //IV-V1-2-1 削除開始
        // 警報履歴をクリア
        //clearKeihor();
        // TBSE-B情報をクリア
        //clearTbseB();
        // 試験結果（Ｍ系）の警報通知有りをクリア
        //clearAlarmNoticeMKei();
        // 試験結果（Ｂ系）の警報通知有りをクリア
        //clearAlarmNoticeBKei();
        //IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 警報履歴をクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     */
    void clearKeihor() {

        //IV-V1-2-1 削除開始
        //keihorInfoMKei = null;
        //keihorInfoBKei = null;
        //IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 試験結果情報をクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     */
    void clearRsltInfo() {
        //IV-V1-2-1 削除行
        //rsltInfo = null;
    }

    /**
     * <p>[概 要] TBSE-B情報をクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     */
    void clearTbseB() {

        //IV-V1-2-1 削除開始
        //if (tbseBInfo != null) {
        //    tbseBInfo.clear();
        //}
        //IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] Ｍ系の警報通知有りをクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     */
    void clearAlarmNoticeMKei() {

        //IV-V1-2-1 削除開始
//        IBaseTableRow row1 = getTableRow(0);
//        IBaseTableRow row2 = getTableRow(1);
//
//        // 上段が「警報通知」
//        // 下段が「有り　　」
//        // と一致した場合、クリア
//        String s1 = (String) row1.getValueAt(SystemAlarmTestConstants.INDEX_SIKENKM);
//        String s2 = (String) row2.getValueAt(SystemAlarmTestConstants.INDEX_SIKENKM);
//        if (SystemAlarmTestConstants.MESSAGE_ALARM_NOTICE_UPPER.equals(s1)
//                && SystemAlarmTestConstants.MESSAGE_ALARM_NOTICE_LOWER.equals(s2)) {
//            row1.setValueAt("", SystemAlarmTestConstants.INDEX_SIKENKM);
//            row2.setValueAt("", SystemAlarmTestConstants.INDEX_SIKENKM);
//        }
        //IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] Ｂ系の警報通知有りをクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     */
    void clearAlarmNoticeBKei() {

        //IV-V1-2-1 削除開始
//        IBaseTableRow row1 = getTableRow(0);
//        IBaseTableRow row2 = getTableRow(1);
//
//        // 上段が「警報通知」
//        // 下段が「有り　　」
//        // と一致した場合、クリア
//        String s1 = (String) row1.getValueAt(SystemAlarmTestConstants.INDEX_SIKENKB);
//        String s2 = (String) row2.getValueAt(SystemAlarmTestConstants.INDEX_SIKENKB);
//        if (SystemAlarmTestConstants.MESSAGE_ALARM_NOTICE_UPPER.equals(s1)
//                && SystemAlarmTestConstants.MESSAGE_ALARM_NOTICE_LOWER.equals(s2)) {
//            row1.setValueAt("", SystemAlarmTestConstants.INDEX_SIKENKB);
//            row2.setValueAt("", SystemAlarmTestConstants.INDEX_SIKENKB);
//        }
        //IV-V1-2-1 削除終了
    }
}

/*
 * $Log: SystemAlarmTestTableRow.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
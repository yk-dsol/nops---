package jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmdetail;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.border.BevelBorder;
import javax.swing.border.LineBorder;

// CWK2-0100 SI4 追加行
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
// TODO JTable 削除
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseJTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseJTableCellRange;
//TODO JTable 追加
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseJTableCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableCellItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableDataView;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.MyBevelBorder;
import jp.co.ntt_f.ops.client.base.util.FontFactory;
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.AbstractMonitoringRowGroup;
// CWK2-0100 SI4 追加行
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.CommonAlarmTermKindInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.TextHelper;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.ChngShowBtnConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.ConfirmDispFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
// v3_2-365 追加開始
import javax.swing.ImageIcon;
import jp.co.ntt_f.ops.common.constants.TokuiFlgConstants;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.common.constants.ClientCommonPathConstants;
// v3_2-365 追加終了
//v2_2-22 追加行
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
// CWK2-0144 PT2 追加行
import jp.co.ntt_f.ops.common.constants.ShindanStateFlgConstants;

//import com.klg.jclass.table.JCCellRange;
//import com.klg.jclass.table.JCTableEnum;

/**
 * <p>[概 要] 警報確認詳細画面の行グループクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/18 CWK2-0100 SI4 対応。
 *            2006/08/24 CWK2-0144 PT2 対応。
 *            2006/12/26 v2_2-22,25 変更。
 *            2007/02/02 v2_2-18 変更。
 *            2008/01/29 v3_2-365 変更。</p>
 * <p>Copyright(c) 2005,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 久保 崇
 * @author 2006/04/18 橋本 浩一 CWK2-0100 SI4 バグ修正
 * @author 2006/08/24 原口 雅則 CWK2-0144 PT2 バグ修正
 * @author 2006/12/26 李 可 v2_2-22,25 変更
 * @author 2007/02/02 李 可 v2_2-18 変更
 * @author 2008/01/29 方 頴慧 v3_2-365 変更
 */
final class ConfirmAlarmDetailRowGroup extends AbstractMonitoringRowGroup {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * フロア、ＲＥ状態項目の列番です。
     */
    private static final int CELL_FLOOR = 0;

    /**
     * 設備・号器、資産管理会社、設備状態項目の列番です。
     */
    private static final int CELL_EQUIP = 1;
    // v3_2-365 変更開始
    /**
     * 設備・号器、資産管理会社、設備状態特異情報項目の列番です。
     */
    static final int CELL_EQUIP_TOKUI = 2;

    /**
     * 警報種別、警報内容、対応分類項目の列番です。
     */
    //private static final int CELL_ALARM = 2;
    private static final int CELL_ALARM = 3;

    /**
     * 警報種別、警報内容、対応分類特異情報項目の列番です。
     */
    static final int CELL_ALARM_TOKUI = 4;

    /**
     * 詳細情報内容項目の列番です。
     */
    //private static final int CELL_DETAIL = 3;
    private static final int CELL_DETAIL = 5;

    /**
     * 詳細情報表示変更ボタン項目の列番です。
     */
    //private static final int CELL_CHANGESHOW_BTN = 4;
    private static final int CELL_CHANGESHOW_BTN = 6;

    /**
     * 発生情報項目の列番です。
     */
    //private static final int CELL_DETAILGEN = 5;
    private static final int CELL_DETAILGEN = 7;

    /**
     * 復旧情報項目の列番です。
     */
    //private static final int CELL_DETAILREST = 6;
    private static final int CELL_DETAILREST = 8;

    /**
     * 診断項目の列番です。
     */
    //private static final int CELL_CHECK = 7;
    private static final int CELL_CHECK = 9;

    /**
     * 解除情報項目の列番です。
     */
    //private static final int CELL_MASKALARM = 8;
    private static final int CELL_MASKALARM = 10;

    /**
     * 行確認ボタン項目の列番です。
     */
    //private static final int CELL_CONFIRMBUTTON = 9;
    private static final int CELL_CONFIRMBUTTON = 11;
    // v3_2-365 変更終了

    //v2_2-25 追加開始
    /**
     * 配信対象を示す定数です。
     */
    private static final int FLG_HAISINTAISYOU = 1;
    //v2_2-25 追加終了

    /**
     * 警報確認詳細画面の警報情報保持クラスの変数です。
     */
    private ConfirmAlarmDetailCL frame = null;

    /**
     * 警報確認詳細画面の警報情報保持クラスの変数です。
     */
    private ConfirmAlarmDetailAlarmInfo alarmInfo = null;

    // CWK2-0100 SI4 追加開始
    /**
     * 共通の警報・端子種別設定情報を取得します。
     */
    private CommonAlarmTermKindInfo comAlarmTermInfo =
        CommonAlarmTermKindInfo.getInstance();

    /**
     * 端末共通情報を取得します。
     */
    private ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();

    // CWK2-0100 SI4 追加終了

    /**
     * 表示変更ボタン(▲/▼ボタン)です。
     */
    BaseButton buttonChangeShow = null;

    /**
     * 行確認ボタンです。
     */
    BaseButton buttonConfirm = null;
    // v3_2-365 追加開始
    /**
     * 特異情報有りマークです。
     */
    private static final ImageIcon IMAGE_ICON_UPDATE =
        new ImageIcon(ClientCommonPathConstants.IMAGE_PATH
                                + ClientUtil.FILE_SEPARATOR
                                + "tokui_mark_s.gif");
    // v3_2-365 追加終了
    
    // TODO JTable 追加開始
    /**
     * テーブル行のサイズです。
     */
    private static final int TABLE_ROW_HEIGHT = 23;
    // 追加終了
    
    /**
     * <p>[概 要] 警報種別、警報内容、対応分類列のセルの色設定処理を行います。</p>
     * <p>[詳 細] 警報種別CDによって、発生情報のセル色設定処理、復旧情報のセル色設定処理を呼び出します。</p>
     * <p>[備 考] Row作成処理より呼び出されます。</p>
     * @param newCellStyle 設定対象セルのセルスタイルオブジェクト
     * @param newKeihousbtCd 警報種別CD
     * @param newDispRestFlg 確認画面表示フラグ（復旧）
     */
    // TODO JTable 修正
//    private static void setCellColor(BaseCellStyle newCellStyle,
    private static void setCellColor(BaseJTableCellStyle newCellStyle,
                                       int newKeihousbtCd,
                                       int newDispRestFlg) {

        // 確認画面表示フラグ（復旧）を判定
        if (newDispRestFlg == ConfirmDispFlgConstants.DISP_YES) {
            // 復旧のみ､または発生/復旧の場合
            setRestCellColor(newCellStyle, newKeihousbtCd);
        } else {
            // 発生のみの場合
            setGenCellColor(newCellStyle, newKeihousbtCd);
        }
    }

    /**
     * <p>[概 要] 4行目復旧警報の場合の警報種別、警報内容、対応分類列セルの色設定処理を行います。</p>
     * <p>[詳 細] 文字色は 紺色に 設定を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-25 追加。</p>
     * @param newCellStyle 設定対象のセルのセルスタイルオブジェクト
     * @param newKeihousbtCd 警報種別CD
     */
    // TODO JTable 修正
//    private static void setRestCellColorFourth(BaseCellStyle newCellStyle, int newKeihousbtCd) {
    private static void setRestCellColorFourth(BaseJTableCellStyle newCellStyle, int newKeihousbtCd) {

        // 文字色(紺色)設定
        newCellStyle.setForeground(ScreenColorConstants.CHAR_SUPPORT);
    }
        
    /**
     * <p>[概 要] 4行目発生警報の場合の警報種別、警報内容、対応分類列のセルの色設定処理を行います。</p>
     * <p>[詳 細] 警報種別CDによって、背景色の設定を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-25 追加。</p>
     * @param newCellStyle 設定対象のセルのセルスタイルオブジェクト
     * @param newKeihousbtCd 警報種別CD
     */
    // TODO JTable 修正
//    private static void setGenCellColorFourth(BaseCellStyle newCellStyle, int newKeihousbtCd) {
    private static void setGenCellColorFourth(BaseJTableCellStyle newCellStyle, int newKeihousbtCd) {
        // 警報種別CD判定
        switch (newKeihousbtCd) {
            case KeihouSbtCdConstants.SMJ:
                // SMJの場合
                // 背景色(赤色)設定
                newCellStyle.setBackground(ScreenColorConstants.BACK_SMJ);

                break;

            case KeihouSbtCdConstants.MJ:
                // MJの場合
                // 背景色(赤色)設定
                newCellStyle.setBackground(ScreenColorConstants.BACK_MJ);

                break;

            case KeihouSbtCdConstants.MN:
                // MNの場合
                // 背景色(橙色)設定
                newCellStyle.setBackground(ScreenColorConstants.BACK_MN);

                break;

            case KeihouSbtCdConstants.ST:
                // STの場合
                // 背景色(緑色)設定
                newCellStyle.setBackground(ScreenColorConstants.BACK_ST);

                break;

            case KeihouSbtCdConstants.COMM_TROUBLE:
                // 通信異常の場合
                // 背景色(赤色)設定
                newCellStyle.setBackground(ScreenColorConstants.BACK_COMM_TRBL);    

                break;
            //v2_2-18 削除開始
            //case KeihouSbtCdConstants.POWER_FAILURE:
            //    // 停電の場合
            //    // 背景色(緑色)設定
            //    newCellStyle.setBackground(ScreenColorConstants.BACK_POWERFAIL);    

            //    break;
            //v2_2-18 削除終了

            default:
                // 上記以外は何も設定しない(デフォルト設定)
                break;
        }   
    }
    

    /**
     * <p>[概 要] 4行目警報種別、警報内容、対応分類列のセルの色設定処理を行います。</p>
     * <p>[詳 細] 警報種別CDによって、発生情報のセル色設定処理、復旧情報のセル色設定処理を呼び出します。</p>
     * <p>[備 考] Row作成処理より呼び出されます。</p>
     * <p>[履 歴] v2_2-25 追加。</p>
     * @param newCellStyle 設定対象セルのセルスタイルオブジェクト
     * @param newKeihousbtCd 警報種別CD
     * @param newDispRestFlg 確認画面表示フラグ（復旧）
     */
    // TODO JTable 修正
//    private static void setCellColorFourth(BaseCellStyle newCellStyle,
    private static void setCellColorFourth(BaseJTableCellStyle newCellStyle,
                                       int newKeihousbtCd,
                                       int newDispRestFlg) {

        // 確認画面表示フラグ（復旧）を判定
        if (newDispRestFlg == ConfirmDispFlgConstants.DISP_YES) {
            // 復旧のみ､または発生/復旧の場合
            // 文字色の設定
            setRestCellColorFourth(newCellStyle, newKeihousbtCd);
        } else {
            // 文字列の色の設定
            setRestCellColorFourth(newCellStyle, newKeihousbtCd);
            // 発生のみの場合
            // 背景色の設定
            setGenCellColorFourth(newCellStyle, newKeihousbtCd);
        }
    }
    

    /**
     * <p>[概 要] 発生警報の場合の警報種別、警報内容、対応分類列のセルの色設定処理を行います。</p>
     * <p>[詳 細] 警報種別CDによって、文字色、背景色の設定を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCellStyle 設定対象のセルのセルスタイルオブジェクト
     * @param newKeihousbtCd 警報種別CD
     */
    // TODO JTable 修正
//    private static void setGenCellColor(BaseCellStyle newCellStyle, int newKeihousbtCd) {
    private static void setGenCellColor(BaseJTableCellStyle newCellStyle, int newKeihousbtCd) {

        // 警報種別CD判定
        switch (newKeihousbtCd) {
            case KeihouSbtCdConstants.SMJ:
                // SMJの場合
                // 文字色(白色)設定
                newCellStyle.setForeground(ScreenColorConstants.CHAR_SMJ);
                // 背景色(赤色)設定
                newCellStyle.setBackground(ScreenColorConstants.BACK_SMJ);

                break;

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

            case KeihouSbtCdConstants.COMM_TROUBLE:
                // 通信異常の場合
                // 文字色(黒色)設定
                newCellStyle.setForeground(ScreenColorConstants.CHAR_COMM_TRBL);
                // 背景色(赤色)設定
                newCellStyle.setBackground(ScreenColorConstants.BACK_COMM_TRBL);

                break;
            //v2_2-18 削除開始
            //case KeihouSbtCdConstants.POWER_FAILURE:
            //    // 停電の場合
            //    // 文字色(黒色)設定
            //    newCellStyle.setForeground(ScreenColorConstants.CHAR_POWERFAIL);
            //    // 背景色(緑色)設定
            //    newCellStyle.setBackground(ScreenColorConstants.BACK_POWERFAIL);

            //    break;
            //v2_2-18 削除終了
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
    // TODO JTable 修正
//    private static void setRestCellColor(BaseCellStyle newCellStyle, int newKeihousbtCd) {
    private static void setRestCellColor(BaseJTableCellStyle newCellStyle, int newKeihousbtCd) {

        // 警報種別CD判定
        switch (newKeihousbtCd) {
            case KeihouSbtCdConstants.SMJ:
                // SMJの場合
                // 文字色(赤色)設定
                newCellStyle.setForeground(ScreenColorConstants.CHAR_SMJ_REST);

                break;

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

            case KeihouSbtCdConstants.COMM_TROUBLE:
                // 通信異常の場合
                // 文字色(黒色)設定
                newCellStyle.setForeground(ScreenColorConstants.CHAR_COMM_TRBL);

                break;
            //v2_2-18 削除開始
            //case KeihouSbtCdConstants.POWER_FAILURE:
            //    // 停電の場合
            //    // 文字色(黒色)設定
            //    newCellStyle.setForeground(ScreenColorConstants.CHAR_POWERFAIL);

            //    break;
            //v2_2-18 削除終了
            default:
                // 上記以外は何も設定しない(デフォルト設定)
                break;
        }
    }

    /**
     * <p>[概 要] 診断グループ識別の文字色を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0144 PT2 対応により追加。</p>
     * @param cellStyle 設定対象のセルのセルスタイルオブジェクト
     * @param shindanStateFlg 診断情報採取状態フラグ
     * @param shindanG 診断グループ識別
     */
    // TODO JTable 修正
//    private void setShindanCharColor(BaseCellStyle cellStyle,
    private void setShindanCharColor(BaseJTableCellStyle cellStyle,
            int shindanStateFlg,
            String shindanG) {
        //v2_2-22 変更開始
        //if (shindanG != null) {
            // 診断グループ識別が設定されている場合

            //cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
        //} else if (shindanStateFlg == ShindanStateFlgConstants.DURING) {
            // 診断情報採取状態フラグが「採取中」の場合

            //cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_COLLECT_SPRE);
        //}
        if (null != shindanG ){
            switch (shindanStateFlg) {
                // 診断情報採取状態フラグ：3
                case ShindanStateFlgConstants.OTHER :
                    cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_OTHER_SPRE);
                    break;
                // 診断情報採取状態フラグ：null
                case NullValueConstants.INT_NULL :
                // 診断情報採取状態フラグ：1
                case ShindanStateFlgConstants.DURING :
                // 診断情報採取状態フラグ：2
                case ShindanStateFlgConstants.FINISHED :
                    cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
                    break;
                default :
                    break;

            }
        } else if(shindanStateFlg == ShindanStateFlgConstants.DURING){
            // 診断情報採取状態フラグが「採取中」の場合
            
            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_COLLECT_SPRE);
        }
        //v2_2-22 変更終了
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFrame 画面インスタンス
     * @param newColumnSize 列サイズ
     * @param newAlarmInfo 警報情報保持クラス
     */
    public ConfirmAlarmDetailRowGroup(ConfirmAlarmDetailCL newFrame, int newColumnSize,
            ConfirmAlarmDetailAlarmInfo newAlarmInfo) {
        super(newColumnSize);
        this.frame = newFrame;
        this.alarmInfo = newAlarmInfo;
        // 行初期処理
        createRow();
    }

    /**
     * <p>[概 要] 行の初期処理を行います。</p>
     * <p>[詳 細] 行グループ内の行に初期設定、および値の設定を行います。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void createRow() {
        
        // 発生計測値情報リストを取得
        List gMeasInfoList = new ArrayList();
        if (this.alarmInfo.getGenMeasValInfoList() != null) {
            gMeasInfoList.addAll(this.alarmInfo.getGenMeasValInfoList());
        }
        // 復旧計測値情報リストを取得
        List rMeasInfoList = new ArrayList();
        if (this.alarmInfo.getRestMeasValInfoList() != null) {
            rMeasInfoList.addAll(this.alarmInfo.getRestMeasValInfoList());
        }

        // 発生計測値情報保持クラス変数定義
        ConfirmAlarmDetailMeasValInfo gMeasValInfo = null;
        // 復旧計測値情報保持クラス変数定義
        ConfirmAlarmDetailMeasValInfo rMeasValInfo = null;
        // 前行の計測値CD
        int tempKeisokuCd = 0;

        //----------------------------
        // 1行目の項目設定処理
        //----------------------------
        // 1行目クラスのインスタンスを生成
        FirstTableRow firstRow = new FirstTableRow(this.getColumnSize());
        // フロア設定
        firstRow.setFloor(this.alarmInfo.getTableFloorNm());
        // 設備名(共有)､号器設定
        firstRow.setEquipAndGoki(this.alarmInfo.getTableSotNm1() + this.alarmInfo.getTableGoki());
        // v3_2-365 追加開始
        if (!clientInfo.isCustomerUser() && this.alarmInfo.getSotiTokuiFlg() == TokuiFlgConstants.FLG_ON) {
            // JTable対応で修正
//            firstRow.setValueAt(IMAGE_ICON_UPDATE.getImage(), CELL_EQUIP_TOKUI);
            firstRow.setValueAt(IMAGE_ICON_UPDATE, CELL_EQUIP_TOKUI);
        } else {
            firstRow.setValueAt("", CELL_EQUIP_TOKUI);
        }
        // v3_2-365 追加終了
        // 警報種別設定
        firstRow.setKeihousbt(this.alarmInfo.getTableKeihousbtNm());
        // v3_2-365 追加開始
        if (!clientInfo.isCustomerUser() && this.alarmInfo.getKeihoTokuiFlg() == TokuiFlgConstants.FLG_ON) {
            // JTable対応で修正
//            firstRow.setValueAt(IMAGE_ICON_UPDATE.getImage(), CELL_ALARM_TOKUI);
            firstRow.setValueAt(IMAGE_ICON_UPDATE, CELL_ALARM_TOKUI);
        } else {
            firstRow.setValueAt("", CELL_ALARM_TOKUI);
        }
        // v3_2-365 追加終了
        // 詳細情報設定
        firstRow.setDetailInfo();
        // 表示変更ボタン設定
        firstRow.setChangeShowBtn();
        // 発生日時設定処理
        firstRow.setGeneratingDate(this.alarmInfo.getTableAlarmGenDt());
        // 復旧日時設定処理
        firstRow.setRestorationDate(this.alarmInfo.getTableAlarmRestDt());
        // 診断設定
        firstRow.setCheck(this.alarmInfo.getTableShindanG());
        // 解除情報設定
        firstRow.setCancellation(this.alarmInfo.getTableFirstYokukaiNm());
        // 確認ボタン設定
        firstRow.setConfirmBtn();
        
        // TODO JTable 追加開始
        // 背景色の設定
        for(int i = 0; i <= CELL_CONFIRMBUTTON; i++) {

            firstRow.getJTableCellStyleAt(i).setBackground(BaseColorConstants.BACK_TABLE_CELL);
            
        }
        
        // 確認ボタンの背景色の設定
        firstRow.getJTableCellStyleAt(CELL_CONFIRMBUTTON).setBackground(ScreenColorConstants.CONFIRM_BUTTON);
        // 追加終了

        // 警報種別/警報内容/対応分類セルの色設定処理
        // TODO JTable 修正
//        ConfirmAlarmDetailRowGroup.setCellColor(firstRow.getCellStyleAt(CELL_ALARM),
        ConfirmAlarmDetailRowGroup.setCellColor(firstRow.getJTableCellStyleAt(CELL_ALARM),
                
                                                alarmInfo.getKeihousbtCd(),
                                                alarmInfo.getRestConfirmDispFlg());
        
        // v3_2-365 追加開始
        // 警報特異情報マークセルの色設定処理
        // TODO JTable 修正
//        ConfirmAlarmDetailRowGroup.setCellColor(firstRow.getCellStyleAt(CELL_ALARM_TOKUI),
        ConfirmAlarmDetailRowGroup.setCellColor(firstRow.getJTableCellStyleAt(CELL_ALARM_TOKUI),
                alarmInfo.getKeihousbtCd(),
                alarmInfo.getRestConfirmDispFlg());
        // v3_2-365 追加終了
        
        // CWK2-0144 PT2 追加開始
        // TODO JTable 修正
//        setShindanCharColor(firstRow.getCellStyleAt(CELL_CHECK),
        setShindanCharColor(firstRow.getJTableCellStyleAt(CELL_CHECK),
                alarmInfo.getShindanStateFlg(),
                alarmInfo.getShindanG());
        // CWK2-0144 PT2 追加終了

        // 行グループに1行目追加
        this.addTableRow(firstRow);

        //----------------------------
        // 2行目の項目設定処理
        //----------------------------
        // 2行目クラスのインスタンスを生成
        SecondTableRow secondRow = new SecondTableRow(this.getColumnSize());
        // RE状態設定
        secondRow.setReState(this.alarmInfo.getTableResikenFlg());
        // 設備名(個別)設定
        secondRow.setEquipNm(this.alarmInfo.getTableSotNm2());
        // 警報内容設定
        secondRow.setKeihouContents(this.alarmInfo.getTableKeihouNm());

        // 2行目計測値設定処理
        // 計測値情報設定処理
        if (gMeasInfoList.size() >= 1 && rMeasInfoList.size() >= 1) {
            // 発生、復旧の計測値情報が共に1件以上存在する場合

            // リストから1件発生計測値情報を取得
            gMeasValInfo = (ConfirmAlarmDetailMeasValInfo) gMeasInfoList.get(0);
            for (int i = 0; i < rMeasInfoList.size(); i++) {

                // 復旧計測値情報取得
                rMeasValInfo = (ConfirmAlarmDetailMeasValInfo) rMeasInfoList.get(i);
                if (gMeasValInfo.getKeisokuCd() == rMeasValInfo.getKeisokuCd()) {
                    // 発生の計測内容CDと復旧の計測内容CDが一致した場合

                    // 発生、復旧の計測値を並べて表示する
                    // 計測内容名称設定（復旧の計測内容名称を優先）
                    secondRow.setMeasContents(rMeasValInfo.getTableMeasNm());
                    // 発生計測値設定
                    secondRow.setGenMeasValue(gMeasValInfo.getTableMeasVal());
                    // 復旧計測値設定
                    secondRow.setRestMeasValue(rMeasValInfo.getTableMeasVal());

                    // 計測内容CDを一時格納用変数に設定
                    tempKeisokuCd = gMeasValInfo.getKeisokuCd();

                    // 一致した計測値情報をリストから削除し、検索終了
                    gMeasInfoList.remove(0);
                    rMeasInfoList.remove(i);
                    break;
                }

                if (i == rMeasInfoList.size() - 1
                        && gMeasValInfo.getKeisokuCd() != rMeasValInfo.getKeisokuCd()) {
                    // 発生、復旧の計測内容CDが一致しなかった場合

                    // 計測内容名称設定
                    secondRow.setMeasContents(gMeasValInfo.getTableMeasNm());
                    // 発生計測値設定
                    secondRow.setGenMeasValue(gMeasValInfo.getTableMeasVal());

                    // 行クラスに格納した発生の計測値リストを削除
                    gMeasInfoList.remove(0);
                }
            }
        } else if (gMeasInfoList.size() >= 1 && rMeasInfoList.size() < 1) {
            // 発生の計測値のみ存在する場合

            // リストから1件目の発生計測値情報取得
            gMeasValInfo = (ConfirmAlarmDetailMeasValInfo) gMeasInfoList.get(0);

            // 計測内容名称設定
            secondRow.setMeasContents(gMeasValInfo.getTableMeasNm());
            // 発生計測値設定
            secondRow.setGenMeasValue(gMeasValInfo.getTableMeasVal());

            // 行クラスに格納した発生の計測値リストを削除
            gMeasInfoList.remove(0);
        } else if (gMeasInfoList.size() < 1 && rMeasInfoList.size() >= 1) {
            // 復旧の計測値のみ存在する場合

            // リストから1件目の復旧計測値情報取得
            rMeasValInfo = (ConfirmAlarmDetailMeasValInfo) rMeasInfoList.get(0);

            // 発生の計測内容名称を表示する
            // 計測内容名称設定
            secondRow.setMeasContents(rMeasValInfo.getTableMeasNm());
            // 発生計測値設定
            secondRow.setRestMeasValue(rMeasValInfo.getTableMeasVal());

            // 行クラスに格納した発生の計測値リストを削除
            rMeasInfoList.remove(0);
        }

        // 解除情報設定
        secondRow.setCancellation(this.alarmInfo.getTableSecondYokukaiNm());
        
        // TODO JTable 追加開始
        // 背景色の設定
        for(int i = 0; i <= CELL_CONFIRMBUTTON; i++) {

            secondRow.getJTableCellStyleAt(i).setBackground(BaseColorConstants.BACK_TABLE_CELL);
            
        }
        // 追加終了

        // 警報種別/警報内容/対応分類セルの色設定処理
        // TODO JTable 修正
//        ConfirmAlarmDetailRowGroup.setCellColor(secondRow.getCellStyleAt(CELL_ALARM),
        ConfirmAlarmDetailRowGroup.setCellColor(secondRow.getJTableCellStyleAt(CELL_ALARM),
                                                this.alarmInfo.getKeihousbtCd(),
                                                this.alarmInfo.getRestConfirmDispFlg());
        
        // v3_2-365 追加開始
        // 警報特異情報マークセルの色設定処理
        // TODO JTable 修正
//        ConfirmAlarmDetailRowGroup.setCellColor(secondRow.getCellStyleAt(CELL_ALARM_TOKUI),
        ConfirmAlarmDetailRowGroup.setCellColor(secondRow.getJTableCellStyleAt(CELL_ALARM_TOKUI),
                alarmInfo.getKeihousbtCd(),
                alarmInfo.getRestConfirmDispFlg());
        // v3_2-365 追加終了

        // 行グループに2行目追加
        this.addTableRow(secondRow);

        //----------------------------
        // 3行目の項目設定処理
        //----------------------------
        // 3行目クラスのインスタンスを生成
        ThirdTableRow thirdRow = new ThirdTableRow(this.getColumnSize());
        // 設備資産管理会社設定
        thirdRow.setSSisnkaiNm(this.alarmInfo.getTableSSisnkaiNm());
        // 対応分類設定
        thirdRow.setTaioubunruiNm(this.alarmInfo.getTableTaioubunruiNm());
        // 3行目計測値設定処理
        // 計測値情報設定処理
        if (gMeasInfoList.size() >= 1 && rMeasInfoList.size() >= 1) {
            // 発生、復旧の計測値情報が共に1件以上存在する場合

            // 前行で一致した計測内容CDの検索処理終了フラグ
            int srcEndFlg = 0;

            for (int i = 0; i < rMeasInfoList.size(); i++) {

                // 復旧計測値取得
                rMeasValInfo = (ConfirmAlarmDetailMeasValInfo) rMeasInfoList.get(i);

                if (tempKeisokuCd == rMeasValInfo.getKeisokuCd()
                        && srcEndFlg == 0) {
                    // 前行で一致した計測内容CDと復旧の計測内容CDが一致する場合

                    for (int j = 0; j < gMeasInfoList.size(); j++) {
                        // 発生情報の計測内容CDから前行の計測内容CDを検索

                        // リストから発生計測値情報を取得
                        gMeasValInfo = (ConfirmAlarmDetailMeasValInfo) gMeasInfoList.get(j);

                        if (tempKeisokuCd == gMeasValInfo.getKeisokuCd()) {
                            // 前行の計測値内容CDと発生、復旧の計測内容CDが一致した場合

                            // 検索終了
                            srcEndFlg = 1;

                            // 発生、復旧の計測内容名称を並べて表示する
                            // 計測内容名称設定
                            thirdRow.setMeasContents(rMeasValInfo.getTableMeasNm());
                            // 発生計測値設定
                            thirdRow.setGenMeasValue(gMeasValInfo.getTableMeasVal());
                            // 復旧計測値設定
                            thirdRow.setRestMeasValue(rMeasValInfo.getTableMeasVal());

                            // 行クラスに格納した発生の計測値リストを削除
                            gMeasInfoList.remove(j);
                            rMeasInfoList.remove(i);
                            break;
                        }

                        if (j == gMeasInfoList.size() - 1
                                && srcEndFlg == 0) {
                            // 前行の一致した計測内容CDが復旧の計測内容CDのみの場合

                            // 検索終了
                            srcEndFlg = 1;

                            // 計測内容名称設定
                            thirdRow.setMeasContents(rMeasValInfo.getTableMeasNm());
                            // 復旧計測値設定
                            thirdRow.setRestMeasValue(rMeasValInfo.getTableMeasVal());

                            // 行クラスに格納した発生の計測値リストを削除
                            rMeasInfoList.remove(i);
                            break;
                        }
                    }
                } else if (i == rMeasInfoList.size() - 1
                        && srcEndFlg == 0) {
                    // 前行で一致した計測内容CDが復旧の計測内容CDが一致しなかった場合

                    for (int j = 0; j < gMeasInfoList.size(); j++) {

                        // リストから発生計測値情報を取得
                        gMeasValInfo = (ConfirmAlarmDetailMeasValInfo) gMeasInfoList.get(j);
                        if (tempKeisokuCd == gMeasValInfo.getKeisokuCd()) {
                            // 検索終了
                            srcEndFlg = 1;
                            // 一時格納用計測内容CDのクリア
                            tempKeisokuCd = 0;

                            // 計測内容名称設定
                            thirdRow.setMeasContents(gMeasValInfo.getTableMeasNm());
                            // 発生計測値設定
                            thirdRow.setRestMeasValue(gMeasValInfo.getTableMeasVal());

                            // 行クラスに格納した発生の計測値リストを削除
                            gMeasInfoList.remove(i);
                            break;
                        }

                        if (j == gMeasInfoList.size() - 1
                                && srcEndFlg == 0) {
                            // 前行の計測内容CDと一致する計測値内容CDが発生、復旧情報でなかった場合

                            // 一時格納用計測内容CDのクリア
                            tempKeisokuCd = 0;
                            // 検索終了
                            srcEndFlg = 2;
                        }
                    }
                }
            }

            if (srcEndFlg == 2) {
                // 前行の計測内容CDが検索出来なかった場合

                // リストから1件発生計測値情報を取得
                gMeasValInfo = (ConfirmAlarmDetailMeasValInfo) gMeasInfoList.get(0);
                for (int i = 0; i < rMeasInfoList.size(); i++) {

                    // 復旧計測値取得
                    rMeasValInfo = (ConfirmAlarmDetailMeasValInfo) rMeasInfoList.get(i);
                    if (gMeasValInfo.getKeisokuCd() == rMeasValInfo.getKeisokuCd()) {
                        // 発生の計測値CDと復旧の計測値CDが一致した場合

                        // 発生、復旧の計測内容名称を並べて表示する
                        // 計測内容名称設定（復旧の計測内容名称を優先）
                        thirdRow.setMeasContents(rMeasValInfo.getTableMeasNm());
                        // 発生計測値設定
                        thirdRow.setGenMeasValue(gMeasValInfo.getTableMeasVal());
                        // 復旧計測値設定
                        thirdRow.setRestMeasValue(rMeasValInfo.getTableMeasVal());

                        // 計測内容CDを一時格納用変数に設定
                        tempKeisokuCd = gMeasValInfo.getKeisokuCd();

                        // 一致した計測値情報をリストから削除し、検索終了
                        gMeasInfoList.remove(0);
                        rMeasInfoList.remove(i);
                        break;
                    }

                    if (i == rMeasInfoList.size() - 1
                            && gMeasValInfo.getKeisokuCd() != rMeasValInfo.getKeisokuCd()) {
                        // 発生、復旧の計測内容CDが一致しなかった場合

                        // 計測内容名称設定
                        thirdRow.setMeasContents(gMeasValInfo.getTableMeasNm());
                        // 発生計測値設定
                        thirdRow.setGenMeasValue(gMeasValInfo.getTableMeasVal());

                        // 一時格納用計測内容CDのクリア
                        tempKeisokuCd = 0;

                        // 行クラスに格納した発生の計測値リストを削除
                        gMeasInfoList.remove(0);
                    }
                }
            }
        } else if (gMeasInfoList.size() >= 1 && rMeasInfoList.size() < 1) {
            // 発生の計測値のみ存在する場合

            // リストから1件目の発生計測値取得
            gMeasValInfo = (ConfirmAlarmDetailMeasValInfo) gMeasInfoList.get(0);

            // 計測内容名称設定
            thirdRow.setMeasContents(gMeasValInfo.getTableMeasNm());
            // 発生計測値設定
            thirdRow.setGenMeasValue(gMeasValInfo.getTableMeasVal());

            // 一時格納用計測内容CDのクリア
            tempKeisokuCd = 0;

            // 行クラスに格納した発生の計測値リストを削除
            gMeasInfoList.remove(0);
        } else if (gMeasInfoList.size() < 1 && rMeasInfoList.size() >= 1) {
            // 復旧の計測値のみ存在する場合

            // リストから1件目の発生計測値取得
            rMeasValInfo = (ConfirmAlarmDetailMeasValInfo) rMeasInfoList.get(0);

            // 計測内容名称設定
            thirdRow.setMeasContents(rMeasValInfo.getTableMeasNm());
            // 復旧計測値設定
            thirdRow.setRestMeasValue(rMeasValInfo.getTableMeasVal());

            // 一時格納用計測内容CDのクリア
            tempKeisokuCd = 0;

            // 行クラスに格納した発生の計測値リストを削除
            rMeasInfoList.remove(0);
        }
        
        // TODO JTable 追加開始
        // 背景色の設定
        for(int i = 0; i <= CELL_CONFIRMBUTTON; i++) {

            thirdRow.getJTableCellStyleAt(i).setBackground(BaseColorConstants.BACK_TABLE_CELL);
            
        }
        // 追加終了

        // 警報種別/警報内容/対応分類セルの色設定処理
        // TODO JTable 修正
//        ConfirmAlarmDetailRowGroup.setCellColor(thirdRow.getCellStyleAt(CELL_ALARM),
        ConfirmAlarmDetailRowGroup.setCellColor(thirdRow.getJTableCellStyleAt(CELL_ALARM),
                                                this.alarmInfo.getKeihousbtCd(),
                                                this.alarmInfo.getRestConfirmDispFlg());
        
        // v3_2-365 追加開始
        // 警報特異情報マークセルの色設定処理
        // TODO JTable 修正
//        ConfirmAlarmDetailRowGroup.setCellColor(thirdRow.getCellStyleAt(CELL_ALARM_TOKUI),
        ConfirmAlarmDetailRowGroup.setCellColor(thirdRow.getJTableCellStyleAt(CELL_ALARM_TOKUI),
                alarmInfo.getKeihousbtCd(),
                alarmInfo.getRestConfirmDispFlg());
        // v3_2-365 追加終了

        // 行グループに3行目追加
        this.addTableRow(thirdRow);

        //----------------------------
        // 4行目の項目設定処理
        //----------------------------
        // 4行目クラスのインスタンスを生成
        FourthTableRow fourthRow = new FourthTableRow(this.getColumnSize());
        // 設備状態設定
        fourthRow.setEquipState(this.alarmInfo.getTableSikenFlg()
                                + this.alarmInfo.getTableSinsetuFlg()
                                + this.alarmInfo.getTableTaiocyuFlg());
        // 自動配信対象設定
        //v2_2-25 追加行
        fourthRow.setJidouHaisinState(this.alarmInfo.getTableJidouHaisinFlg());

        // 3行目計測値設定処理
        // 計測値情報設定処理
        if (gMeasInfoList.size() >= 1 && rMeasInfoList.size() >= 1) {
            // 発生、復旧の計測値が共に1件以上存在する場合

            // 前行で一致した計測内容CDの検索処理終了フラグ
            int srcEndFlg = 0;

            for (int i = 0; i < rMeasInfoList.size(); i++) {

                // 復旧計測値取得
                rMeasValInfo = (ConfirmAlarmDetailMeasValInfo) rMeasInfoList.get(i);

                if (tempKeisokuCd == rMeasValInfo.getKeisokuCd()
                        && srcEndFlg == 0) {
                    // 前行で一致した計測内容CDと復旧の計測内容CDが一致する場合

                    for (int j = 0; j < gMeasInfoList.size(); j++) {
                        // 発生情報の計測内容CDから前行の計測内容CDを検索

                        // リストから発生計測値情報を取得
                        gMeasValInfo = (ConfirmAlarmDetailMeasValInfo) gMeasInfoList.get(j);

                        if (tempKeisokuCd == gMeasValInfo.getKeisokuCd()) {
                            // 前行の計測値内容CDと発生、復旧の計測内容CDが一致した場合

                            // 検索終了
                            srcEndFlg = 1;

                            // 発生、復旧の計測内容名称を並べて表示する
                            // 計測内容名称設定
                            fourthRow.setMeasContents(rMeasValInfo.getTableMeasNm());
                            // 発生計測値設定
                            fourthRow.setGenMeasValue(gMeasValInfo.getTableMeasVal());
                            // 復旧計測値設定
                            fourthRow.setRestMeasValue(rMeasValInfo.getTableMeasVal());

                            // 行クラスに格納した発生の計測値リストを削除
                            gMeasInfoList.remove(j);
                            rMeasInfoList.remove(i);
                            break;
                        }

                        if (j == gMeasInfoList.size() - 1) {
                            // 前行の一致した計測内容CDが復旧の計測内容CDのみの場合

                            // 検索終了
                            srcEndFlg = 1;

                            // 計測内容名称設定
                            fourthRow.setMeasContents(rMeasValInfo.getTableMeasNm());
                            // 復旧計測値設定
                            fourthRow.setRestMeasValue(rMeasValInfo.getTableMeasVal());

                            // 行クラスに格納した発生の計測値リストを削除
                            rMeasInfoList.remove(i);
                            break;
                        }
                    }
                } else if (i == rMeasInfoList.size() - 1
                        && srcEndFlg == 0) {
                    // 前行で一致した計測内容CDが復旧の計測内容CDが一致しなかった場合

                    for (int j = 0; j < gMeasInfoList.size(); j++) {

                        // リストから発生計測値情報を取得
                        gMeasValInfo = (ConfirmAlarmDetailMeasValInfo) gMeasInfoList.get(j);
                        if (tempKeisokuCd == gMeasValInfo.getKeisokuCd()) {

                            // 検索終了
                            srcEndFlg = 1;
                            // 一時格納用計測内容CDのクリア
                            tempKeisokuCd = 0;

                            // 計測内容名称設定
                            fourthRow.setMeasContents(gMeasValInfo.getTableMeasNm());
                            // 発生計測値設定
                            fourthRow.setGenMeasValue(gMeasValInfo.getTableMeasVal());

                            // 行クラスに格納した発生の計測値リストを削除
                            gMeasInfoList.remove(j);
                            break;
                        }

                        if (j == gMeasInfoList.size() - 1
                                && srcEndFlg == 0) {
                            // 前行の計測内容CDと一致する計測値内容CDが発生、復旧

                            // 一時格納用計測内容CDのクリア
                            tempKeisokuCd = 0;
                            // 検索終了
                            srcEndFlg = 2;
                        }
                    }
                }
            }

            if (srcEndFlg == 2) {
                // 前行の計測内容CDが検索出来なかった場合

                // リストから1件発生計測値情報を取得
                gMeasValInfo = (ConfirmAlarmDetailMeasValInfo) gMeasInfoList.get(0);
                for (int i = 0; i < rMeasInfoList.size(); i++) {

                    // 復旧計測値取得
                    rMeasValInfo = (ConfirmAlarmDetailMeasValInfo) rMeasInfoList.get(i);
                    if (gMeasValInfo.getKeisokuCd() == rMeasValInfo.getKeisokuCd()) {
                        // 発生の計測値CDと復旧の計測値CDが一致した場合

                        // 発生、復旧の計測内容名称を並べて表示する
                        // 計測内容名称設定（復旧の計測内容名称を優先）
                        fourthRow.setMeasContents(rMeasValInfo.getTableMeasNm());
                        // 発生計測値設定
                        fourthRow.setGenMeasValue(gMeasValInfo.getTableMeasVal());
                        // 復旧計測値設定
                        fourthRow.setRestMeasValue(rMeasValInfo.getTableMeasVal());

                        // 計測内容CDを一時格納用変数に設定
                        tempKeisokuCd = gMeasValInfo.getKeisokuCd();

                        // 一致した計測値情報をリストから削除し、検索終了
                        gMeasInfoList.remove(0);
                        rMeasInfoList.remove(i);
                        break;
                    }

                    if (i == rMeasInfoList.size() - 1
                            && gMeasValInfo.getKeisokuCd() != rMeasValInfo.getKeisokuCd()) {
                        // 発生、復旧の計測内容CDが一致しなかった場合

                        // 計測内容名称設定
                        fourthRow.setMeasContents(gMeasValInfo.getTableMeasNm());
                        // 発生計測値設定
                        fourthRow.setGenMeasValue(gMeasValInfo.getTableMeasVal());

                        // 一時格納用計測内容CDのクリア
                        tempKeisokuCd = 0;

                        // 行クラスに格納した発生の計測値リストを削除
                        gMeasInfoList.remove(0);
                    }
                }
            }
        } else if (gMeasInfoList.size() >= 1 && rMeasInfoList.size() < 1) {
            // 発生の計測値のみ存在する場合

            // リストから1件目の発生計測値取得
            gMeasValInfo = (ConfirmAlarmDetailMeasValInfo) gMeasInfoList.get(0);

            // 計測内容名称設定
            fourthRow.setMeasContents(gMeasValInfo.getTableMeasNm());
            // 発生計測値設定
            fourthRow.setGenMeasValue(gMeasValInfo.getTableMeasVal());

            // 一時格納用計測内容CDのクリア
            tempKeisokuCd = 0;

            // 行クラスに格納した発生の計測値リストを削除
            gMeasInfoList.remove(0);
        } else if (gMeasInfoList.size() < 1 && rMeasInfoList.size() >= 1) {
            // 復旧の計測値のみ存在する場合

            // リストから1件目の発生計測値取得
            rMeasValInfo = (ConfirmAlarmDetailMeasValInfo) rMeasInfoList.get(0);

            // 計測内容名称設定
            fourthRow.setMeasContents(rMeasValInfo.getTableMeasNm());
            // 復旧計測値設定
            fourthRow.setRestMeasValue(rMeasValInfo.getTableMeasVal());

            // 一時格納用計測内容CDのクリア
            tempKeisokuCd = 0;

            // 行クラスに格納した発生の計測値リストを削除
            rMeasInfoList.remove(0);
        }
        
        // TODO JTable 追加開始
        // 背景色の設定
        for(int i = 0; i <= CELL_CONFIRMBUTTON; i++) {

            fourthRow.getJTableCellStyleAt(i).setBackground(BaseColorConstants.BACK_TABLE_CELL);
            
        }
        // 追加終了

        // 警報種別/警報内容/対応分類セルの色設定処理
        //v2_2-25 変更開始
        //ConfirmAlarmDetailRowGroup.setCellColor(fourthRow.getCellStyleAt(CELL_ALARM),
        //        this.alarmInfo.getKeihousbtCd(),
        //        this.alarmInfo.getRestConfirmDispFlg());
        if (FLG_HAISINTAISYOU == this.alarmInfo.getJidouHaisintsFlg()) {
            // TODO JTable 修正
//            ConfirmAlarmDetailRowGroup.setCellColorFourth(fourthRow.getCellStyleAt(CELL_ALARM),
            ConfirmAlarmDetailRowGroup.setCellColorFourth(fourthRow.getJTableCellStyleAt(CELL_ALARM),
                    this.alarmInfo.getKeihousbtCd(),
                    this.alarmInfo.getRestConfirmDispFlg());
            
            // v3_2-365 追加開始
            // 警報特異情報マークセルの色設定処理
            // TODO JTable 修正
//            ConfirmAlarmDetailRowGroup.setCellColorFourth(fourthRow.getCellStyleAt(CELL_ALARM_TOKUI),
            ConfirmAlarmDetailRowGroup.setCellColorFourth(fourthRow.getJTableCellStyleAt(CELL_ALARM_TOKUI),
                    alarmInfo.getKeihousbtCd(),
                    alarmInfo.getRestConfirmDispFlg());
            // v3_2-365 追加終了

        } else {

            // TODO JTable 修正
//            ConfirmAlarmDetailRowGroup.setCellColor(fourthRow.getCellStyleAt(CELL_ALARM),
            ConfirmAlarmDetailRowGroup.setCellColor(fourthRow.getJTableCellStyleAt(CELL_ALARM),
                    this.alarmInfo.getKeihousbtCd(),
                    this.alarmInfo.getRestConfirmDispFlg());
            
            // v3_2-365 追加開始
            // 警報特異情報マークセルの色設定処理
            // TODO JTable 修正
//            ConfirmAlarmDetailRowGroup.setCellColor(fourthRow.getCellStyleAt(CELL_ALARM_TOKUI),
            ConfirmAlarmDetailRowGroup.setCellColor(fourthRow.getJTableCellStyleAt(CELL_ALARM_TOKUI),
                    alarmInfo.getKeihousbtCd(),
                    alarmInfo.getRestConfirmDispFlg());
            // v3_2-365 追加終了

        }
        
        // JTable対応で追加
        // 下の枠線を追加する
        //TODO 2501
//        fourthRow.setLastLineUnder();

        // 行グループに4行目追加
        this.addTableRow(fourthRow);

        //----------------------------
        // 残り計測値設定処理
        //-----------------------------
        // 4件目以降の計測値の設定を行う

        // 4行目以降を表す行クラス変数定義
        FourthTableRow afterRow = null;

        // 計測値情報設定処理
        while (gMeasInfoList.size() >= 1
                || rMeasInfoList.size() >= 1) {

            // インスタンス生成
            afterRow = new FourthTableRow(this.getColumnSize());
            if (gMeasInfoList.size() >= 1 && rMeasInfoList.size() >= 1) {
                // 発生、復旧の計測値が共に1件以上存在する場合

                // 前行で一致した計測内容CDの検索処理終了フラグ
                int srcEndFlg = 0;

                for (int i = 0; i < rMeasInfoList.size(); i++) {

                    // 復旧計測値取得
                    rMeasValInfo = (ConfirmAlarmDetailMeasValInfo) rMeasInfoList.get(i);

                    if (tempKeisokuCd == rMeasValInfo.getKeisokuCd()
                            && srcEndFlg == 0) {
                        // 前行で一致した計測内容CDと復旧の計測内容CDが一致する場合

                        for (int j = 0; j < gMeasInfoList.size(); j++) {
                            // 発生情報の計測内容CDから前行の計測内容CDを検索

                            // リストから発生計測値情報を取得
                            gMeasValInfo = (ConfirmAlarmDetailMeasValInfo) gMeasInfoList.get(j);

                            if (tempKeisokuCd == gMeasValInfo.getKeisokuCd()) {
                                // 前行の計測値内容CDと発生、復旧の計測内容CDが一致した場合

                                // 検索終了
                                srcEndFlg = 1;

                                // 発生、復旧の計測内容名称を並べて表示する
                                // 計測内容名称設定
                                afterRow.setMeasContents(rMeasValInfo.getTableMeasNm());
                                // 発生計測値設定
                                afterRow.setGenMeasValue(gMeasValInfo.getTableMeasVal());
                                // 復旧計測値設定
                                afterRow.setRestMeasValue(rMeasValInfo.getTableMeasVal());

                                // 行クラスに格納した発生の計測値リストを削除
                                gMeasInfoList.remove(j);
                                rMeasInfoList.remove(i);
                                break;
                            }

                            if (j == gMeasInfoList.size() - 1) {
                                // 前行の一致した計測内容CDが復旧の計測内容CDのみの場合

                                // 検索終了
                                srcEndFlg = 1;

                                // 計測内容名称設定
                                afterRow.setMeasContents(rMeasValInfo.getTableMeasNm());
                                // 復旧計測値設定
                                afterRow.setRestMeasValue(rMeasValInfo.getTableMeasVal());

                                // 行クラスに格納した発生の計測値リストを削除
                                rMeasInfoList.remove(i);
                                break;
                            }
                        }
                    } else if (i == rMeasInfoList.size() - 1
                            && srcEndFlg == 0) {
                        // 前行で一致した計測内容CDと復旧の計測内容CDが一致しなかった場合

                        for (int j = 0; j < gMeasInfoList.size(); j++) {

                            // リストから発生計測値情報を取得
                            gMeasValInfo = (ConfirmAlarmDetailMeasValInfo) gMeasInfoList.get(j);
                            if (tempKeisokuCd == gMeasValInfo.getKeisokuCd()) {

                                // 検索終了
                                srcEndFlg = 1;
                                // 一時格納用計測内容CDのクリア
                                tempKeisokuCd = 0;

                                // 計測内容名称設定
                                afterRow.setMeasContents(gMeasValInfo.getTableMeasNm());
                                // 発生計測値設定
                                afterRow.setGenMeasValue(gMeasValInfo.getTableMeasVal());

                                // 行クラスに格納した発生の計測値リストを削除
                                gMeasInfoList.remove(j);
                                break;
                            }

                            if (j == gMeasInfoList.size() - 1
                                    && srcEndFlg == 0) {
                                // 前行の計測内容CDと一致する計測値内容CDが発生、復旧

                                // 一時格納用計測内容CDのクリア
                                tempKeisokuCd = 0;
                                // 検索終了
                                srcEndFlg = 2;
                            }
                        }
                    }
                }

                if (srcEndFlg == 2) {
                    // 前行の計測内容CDが検索出来なかった場合

                    // リストから1件発生計測値情報を取得
                    gMeasValInfo = (ConfirmAlarmDetailMeasValInfo) gMeasInfoList.get(0);
                    for (int i = 0; i < rMeasInfoList.size(); i++) {

                        // 復旧計測値取得
                        rMeasValInfo = (ConfirmAlarmDetailMeasValInfo) rMeasInfoList.get(i);
                        if (gMeasValInfo.getKeisokuCd() == rMeasValInfo.getKeisokuCd()) {
                            // 発生の計測値CDと復旧の計測値CDが一致した場合

                            // 発生、復旧の計測内容名称を並べて表示する
                            // 計測内容名称設定（復旧の計測内容名称を優先）
                            afterRow.setMeasContents(rMeasValInfo.getTableMeasNm());
                            // 発生計測値設定
                            afterRow.setGenMeasValue(gMeasValInfo.getTableMeasVal());
                            // 復旧計測値設定
                            afterRow.setRestMeasValue(rMeasValInfo.getTableMeasVal());

                            // 計測内容CDを一時格納用変数に設定
                            tempKeisokuCd = gMeasValInfo.getKeisokuCd();

                            // 一致した計測値情報をリストから削除し、検索終了
                            gMeasInfoList.remove(0);
                            rMeasInfoList.remove(i);
                            break;
                        }

                        if (i == rMeasInfoList.size() - 1
                                && gMeasValInfo.getKeisokuCd() != rMeasValInfo.getKeisokuCd()) {
                            // 発生、復旧の計測内容CDが一致しなかった場合

                            // 計測内容名称設定
                            afterRow.setMeasContents(gMeasValInfo.getTableMeasNm());
                            // 発生計測値設定
                            afterRow.setGenMeasValue(gMeasValInfo.getTableMeasVal());

                            // 一時格納用計測内容CDのクリア
                            tempKeisokuCd = 0;

                            // 行クラスに格納した発生の計測値リストを削除
                            gMeasInfoList.remove(0);
                        }
                    }
                }
            } else if (gMeasInfoList.size() >= 1 && rMeasInfoList.size() < 1) {
                // 発生の計測値のみ存在する場合

                // リストから1件目の発生計測値取得
                gMeasValInfo = (ConfirmAlarmDetailMeasValInfo) gMeasInfoList.get(0);

                // 計測内容名称設定
                afterRow.setMeasContents(gMeasValInfo.getTableMeasNm());
                // 発生計測値設定
                afterRow.setGenMeasValue(gMeasValInfo.getTableMeasVal());

                // 一時格納用計測内容CDのクリア
                tempKeisokuCd = 0;

                // 行クラスに格納した発生の計測値リストを削除
                gMeasInfoList.remove(0);
            } else if (gMeasInfoList.size() < 1 && rMeasInfoList.size() >= 1) {
                // 復旧の計測値のみ存在する場合

                // リストから1件目の復旧計測値取得
                rMeasValInfo = (ConfirmAlarmDetailMeasValInfo) rMeasInfoList.get(0);

                // 計測内容名称設定
                afterRow.setMeasContents(rMeasValInfo.getTableMeasNm());
                // 復旧計測値設定
                afterRow.setRestMeasValue(rMeasValInfo.getTableMeasVal());

                // 一時格納用計測内容CDのクリア
                tempKeisokuCd = 0;

                // 行クラスに格納した発生の計測値リストを削除
                rMeasInfoList.remove(0);
            }
            
            // TODO JTable 追加開始
            // 背景色の設定
            for(int i = 0; i <= CELL_CONFIRMBUTTON; i++) {

                afterRow.getJTableCellStyleAt(i).setBackground(BaseColorConstants.BACK_TABLE_CELL);
                
            }
            // 追加終了

            // 警報種別/警報内容/対応分類セルの色設定処理
            // TODO JTable 修正
//            ConfirmAlarmDetailRowGroup.setCellColor(afterRow.getCellStyleAt(CELL_ALARM),
            ConfirmAlarmDetailRowGroup.setCellColor(afterRow.getJTableCellStyleAt(CELL_ALARM),
                                                    this.alarmInfo.getKeihousbtCd(),
                                                    this.alarmInfo.getRestConfirmDispFlg());
            
            // v3_2-365 追加開始
            // 警報特異情報マークセルの色設定処理
            // TODO JTable 修正
//            ConfirmAlarmDetailRowGroup.setCellColor(afterRow.getCellStyleAt(CELL_ALARM_TOKUI),
            ConfirmAlarmDetailRowGroup.setCellColor(afterRow.getJTableCellStyleAt(CELL_ALARM_TOKUI),
                    alarmInfo.getKeihousbtCd(),
                    alarmInfo.getRestConfirmDispFlg());
            // v3_2-365 追加終了
            
            //TODO 2501
            // JTable対応で追加 → 削除
            // 非表示に設定
//            afterRow.setHidden(true);
            
            // 行グループに4行目以降を追加
            this.addTableRow(afterRow);
        }

        // 最終行処理
        int rowCount = this.getGroupRowCount();

        // 最終追加行取得
        afterRow = (FourthTableRow) this.getTableRow(rowCount - 1);

        // 最終行に下線追加
        afterRow.setLastLineUnder();
        
        // ツールチップ設定処理
        // JTable対応で修正
//        this.addToolTipText(new JCCellRange(0, CELL_EQUIP, rowCount - 1, CELL_EQUIP),
//                TextHelper.createEquipToolTipText(alarmInfo.getUnitSu(), alarmInfo.getSisnjgshNm()));
      this.addToolTipText(new BaseJTableCellRange(0, CELL_EQUIP, rowCount - 1, CELL_EQUIP),
      TextHelper.createEquipToolTipText(alarmInfo.getUnitSu(), alarmInfo.getSisnjgshNm()));

        // v3_2-365 追加開始
        if (!clientInfo.isCustomerUser() && this.alarmInfo.getSotiTokuiFlg() == TokuiFlgConstants.FLG_ON) {
            // 装置特異情報セルにツールチップ設定処理
            // JTable対応で修正
//            this.addToolTipText(new JCCellRange(0, CELL_EQUIP_TOKUI, 0, CELL_EQUIP_TOKUI),
//                    TextHelper.createTokuiInfoToolTipText());
            this.addToolTipText(new BaseJTableCellRange(0, CELL_EQUIP_TOKUI, 0, CELL_EQUIP_TOKUI),
                  TextHelper.createTokuiInfoToolTipText());
        }
        if (!clientInfo.isCustomerUser() && this.alarmInfo.getKeihoTokuiFlg() == TokuiFlgConstants.FLG_ON) {
            // 警報特異情報セルにツールチップ設定処理
            // JTable対応で修正
//            this.addToolTipText(new JCCellRange(0, CELL_ALARM_TOKUI, 0, CELL_ALARM_TOKUI),
//                    TextHelper.createTokuiInfoToolTipText());
            this.addToolTipText(new BaseJTableCellRange(0, CELL_ALARM_TOKUI, 0, CELL_ALARM_TOKUI),
                  TextHelper.createTokuiInfoToolTipText());
        }
        // v3_2-365 追加終了
        // 表示変更ボタン表示判定処理
        // 行数が表示対象行数より大きい場合
        if (rowCount > ConfirmAlarmDetailCL.DISP_ROW_BOUND) {

            // 表示変更ボタン表示
            this.buttonChangeShow.setVisible(true);
        }
    }

    /**
     * <p>[概 要] この行クラスが保持する警報情報保持クラスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報情報保持クラス
     */
    ConfirmAlarmDetailAlarmInfo getAlarmInfo() {
        return this.alarmInfo;
    }

    /**
     * <p>[概 要] 行の表示行変更ボタン押下処理です。</p>
     * <p>[詳 細] 行の表示行変更ボタンが押下された場合に呼び出されます。
     *            その時々の状態において、表示、非表示処理が切り替わります。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e イベントオブジェクト
     */
    private void changeShowActionPerformed(ActionEvent e) {

        // 表示状態フラグを反転して取得。
        boolean hidden = !this.getTableRow(ConfirmAlarmDetailCL.DISP_ROW_BOUND).isHidden();

        int rowCount = this.getGroupRowCount();
        // 保持行数が表示変更対象以上の場合
        if (ConfirmAlarmDetailCL.DISP_ROW_BOUND < rowCount) {
            
            // JTable対応で追加
            // 可視テーブル
            BaseJTable viewTable = frame.getVisibleTable();

            // 表示テキスト変更処理
            // JTable対応で修正
//            if (!hidden) {
            if (hidden) {
                // 格納
                buttonChangeShow.setText(ChngShowBtnConstants.TEXT_HIDDEN);
                
                // JTable対応で追加
                // 行格納処理呼び出し
                rowCloseAction(rowCount, hidden, viewTable);
                
            } else {
                // 展開
                buttonChangeShow.setText(ChngShowBtnConstants.TEXT_SHOW);
                
                // JTable対応で追加
                // 行展開処理呼び出し
                rowOpenAction(rowCount, hidden, viewTable);
            }
            
            // 可視テーブル
            // JTable対応で削除
//            BaseTable viewTable = frame.getVisibleTable();

            // JTable対応で削除
            // データヴューを取得
//            BaseTableDataView view = (BaseTableDataView) viewTable.getDataView();
//            int viewRowIndex = view.getViewRowIndex(this);
//            if (0 <= viewRowIndex) {
//                for (int i = ConfirmAlarmDetailCL.DISP_ROW_BOUND; i < rowCount; i++) {
//
//                    int index = viewRowIndex + i;
//                    IBaseTableRow tablerow = this.getTableRow(i);
//                    tablerow.setHidden(hidden);
//                    viewTable.setRowHidden(index, tablerow.isHidden());
//                }
//            }
            
        }
    }
    
    // JTable対応で追加開始
    /**
     * <p>[概 要] 行の表示行変更ボタン押下時の行格納処理です。</p>
     * <p>[詳 細] 行の表示行変更ボタンが押下された場合に呼び出されます。
     *            その時々の状態において、表示、非表示処理が切り替わります。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowCount 行数
     * @param hidden 表示フラグ
     * @param viewTable 画面に表示されているテーブル
     */
    public void rowCloseAction(int rowCount, boolean hidden, BaseJTable viewTable) {
        
        // グループの4行目が展開中か否かを確認
        if(!this.getTableRow(ConfirmAlarmDetailCL.DISP_ROW_BOUND).isHidden()){
            // 展開中なら以下の処理を実行
            
            // 4行目の下の枠線を追加
            FourthTableRow forthTableRow = (FourthTableRow)this.getTableRow(3);
            forthTableRow.setLastLineUnder();
            
            for (int i = rowCount; i > ConfirmAlarmDetailCL.DISP_ROW_BOUND; i--) {

                int index = viewTable.getRowIndexView(this) + i - 1;
                IBaseTableRow tableRow = this.getTableRow(i - 1);
                tableRow.setHidden(hidden);
                viewTable.setRowHidden(index, tableRow.isHidden(), this, tableRow);
            }
            
        }
    }
    
    /**
     * <p>[概 要] 行の表示行変更ボタン押下時の行展開処理です。</p>
     * <p>[詳 細] 行の表示行変更ボタンが押下された場合に呼び出されます。
     *            その時々の状態において、表示、非表示処理が切り替わります。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e イベントオブジェクト
     */
    public void rowOpenAction(int rowCount, boolean hidden, BaseJTable viewTable) {
        
        // グループの4行目が展開中か否かを確認
        if(this.getTableRow(ConfirmAlarmDetailCL.DISP_ROW_BOUND).isHidden()){
            // 格納中なら以下の処理を実行
        
            // 4行目の下の枠線を削除
            FourthTableRow forthTableRow = (FourthTableRow)this.getTableRow(3);
            
            // 行が保持する列数取得
            int maxColum = this.getColumnSize();
            
            // 全てのセルに対し下線設定処理を行う
            for (int i = 0; i < maxColum; i++) {
    
                forthTableRow.getTableCellItemAt(i).getJTableCellStyle().getBorder().setBottomDrawFlag(false);
                
            }
            
            for (int i = ConfirmAlarmDetailCL.DISP_ROW_BOUND; i < rowCount; i++) {
    
                int index = viewTable.getRowIndexView(this) + i;
                IBaseTableRow tableRow = this.getTableRow(i);
                tableRow.setHidden(hidden);
                viewTable.setRowHidden(index, tableRow.isHidden(), this, tableRow);
            }
            
        }
    }
    // 追加終了

    /**
     * <p>[概 要] 行の確認ボタン押下処理を行います。</p>
     * <p>[詳 細] 対象行のインスタンスを画面クラスに渡します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e イベントオブジェクト
     */
    private void btnActionPerformed(ActionEvent e) {
        frame.confirmBtnActionPerformed(this);
    }

    /**
     * <p>[概 要] 行グループ内の1行目の行クラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision$</p>
     * @author 久保 崇
     */
    private final class FirstTableRow extends BaseTableRow {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id$";
        

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 各セルの初期化処理を呼び出します。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newColumnSize カラムサイズ
         */
        public FirstTableRow(int newColumnSize) {
            super(newColumnSize);

            // 各セル初期化処理
            initCell();
        }

        /**
         * <p>[概 要] 初期化処理を行います。</p>
         * <p>[詳 細] 各セルの初期化を行います。明示的に設定していないものはデフォルトです。</p>
         * <p>[備 考] 特にありません。</p>
         */
        private void initCell() {
            
            // TODO JTable 追加
            // 行の高さを設定
            this.setHeight(TABLE_ROW_HEIGHT);
            
            // セルスタイル設定処理
            // TODO JTable 修正
//            BaseCellStyle cellStyle;
            BaseJTableCellStyle cellStyle;

            // 1列目(フロア/RE状態)セルスタイル設定処理
            // TODO JTable 修正
//            cellStyle = new BaseCellStyle();
            cellStyle = new BaseJTableCellStyle();
            //上、左、右にボーダ設定
            // JTable対応で修正
//            cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP
//                    | JCTableEnum.BORDERSIDE_LEFT
//                    | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, false, true));

            // セルスタイル設定
            // TODO JTable 修正
//            this.setCellStyleAt(cellStyle, CELL_FLOOR);
            this.setJTableCellStyleAt(cellStyle, CELL_FLOOR);

            // 2列目(設備･号器/資産管理会社/設備状態)セルスタイル設定処理
            // TODO JTable 修正
//            cellStyle = new BaseCellStyle();
            cellStyle = new BaseJTableCellStyle();
            
            // v3_2-365 変更開始
            //上、左、右にボーダ設定
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP
            //        | JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            //上、左、にボーダ設定
            // JTable対応で修正
//            cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP
//                    | JCTableEnum.BORDERSIDE_LEFT);
            // v3_2-365 変更終了
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, false, false));
            
            // セルスタイル設定
            // TODO JTable 修正
//            this.setCellStyleAt(cellStyle, CELL_EQUIP);
            this.setJTableCellStyleAt(cellStyle, CELL_EQUIP);
            
            // v3_2-365 追加開始
            // 3列目(設備･号器/資産管理会社/設備状態)特異情報セルスタイル設定処理
            // TODO JTable 修正
//            cellStyle = new BaseCellStyle();
            cellStyle = new BaseJTableCellStyle();
            //上、左、右にボーダ設定
            // JTable対応で修正
//            cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP
//                    | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, false, false, true));
            
            cellStyle.setVerticalAlignment(JLabel.CENTER);
            
            // セルスタイル設定
            // TODO JTable 修正
//            this.setCellStyleAt(cellStyle, CELL_EQUIP_TOKUI);
            this.setJTableCellStyleAt(cellStyle, CELL_EQUIP_TOKUI);
            // v3_2-365 追加終了

            //4列目(警報種別/警報内容/対応分類)セルスタイル設定処理
            // TODO JTable 修正
//            cellStyle = new BaseCellStyle();
            cellStyle = new BaseJTableCellStyle();
            // v3_2-365 変更開始
            //上、左、右にボーダ設定
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP
            //        | JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            //上、左にボーダ設定
            // JTable対応で修正
//            cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP
//                    | JCTableEnum.BORDERSIDE_LEFT);
            // v3_2-365 変更終了
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, false, false));
            // 太字に設定
            cellStyle.setFont(FontFactory.getDefaultBoldFont());
            // 垂直位置を下端に設定
            cellStyle.setVerticalAlignment(JLabel.BOTTOM);
            // セルスタイル設定
            // TODO JTable 修正
//            this.setCellStyleAt(cellStyle, CELL_ALARM);
            this.setJTableCellStyleAt(cellStyle, CELL_ALARM);
            
            // v3_2-365 追加開始
            //5列目(警報種別/警報内容/対応分類)特異情報セルスタイル設定処理
            // TODO JTable 修正
//            cellStyle = new BaseCellStyle();
            cellStyle = new BaseJTableCellStyle();
            // JTable対応で修正
            //上、右にボーダ設定
//            cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP
//                    | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, false, false, true));
            // 垂直位置を中央に設定
            cellStyle.setVerticalAlignment(JLabel.CENTER);
            // セルスタイル設定
            // TODO JTable 修正
//            this.setCellStyleAt(cellStyle, CELL_ALARM_TOKUI);
            this.setJTableCellStyleAt(cellStyle, CELL_ALARM_TOKUI);
            // v3_2-365 追加終了

            // 6列目(詳細情報)セルスタイル設定処理
            // TODO JTable 修正
//            cellStyle = new BaseCellStyle();
            cellStyle = new BaseJTableCellStyle();
            // 上、左にボーダ設定
            // JTable対応で修正
//            cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP
//                    | JCTableEnum.BORDERSIDE_LEFT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, false, false));
            // セルスタイル設定
            // TODO JTable 修正
//            this.setCellStyleAt(cellStyle, CELL_DETAIL);
            this.setJTableCellStyleAt(cellStyle, CELL_DETAIL);

            // 7列目(▲/▼ボタン)セルスタイル設定処理
            // TODO JTable 修正
//            cellStyle = new BaseCellStyle();
            cellStyle = new BaseJTableCellStyle();
            // 上、右にボーダ設定
            // JTable対応で修正
//            cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP
//                    | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, false, false, true));
            // セルスタイル設定
            // TODO JTable 修正
//            this.setCellStyleAt(cellStyle, CELL_CHANGESHOW_BTN);
            this.setJTableCellStyleAt(cellStyle, CELL_CHANGESHOW_BTN);

            // 8列目(発生情報)セルスタイル設定処理
            // TODO JTable 修正
//            cellStyle = new BaseCellStyle();
            cellStyle = new BaseJTableCellStyle();
            // 上、左、右にボーダ設定
            // JTable対応で修正
//            cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP
//                    | JCTableEnum.BORDERSIDE_LEFT
//                    | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, false, true));
            // 太字に設定
            cellStyle.setFont(FontFactory.getDefaultBoldFont());
            // 垂直位置を下端に設定
            cellStyle.setVerticalAlignment(JLabel.BOTTOM);
            // セルスタイル設定
            // TODO JTable 修正
//            this.setCellStyleAt(cellStyle, CELL_DETAILGEN);
            this.setJTableCellStyleAt(cellStyle, CELL_DETAILGEN);

            // 9列目(復旧情報)セルスタイル設定処理
            // TODO JTable 修正
//            cellStyle = new BaseCellStyle();
            cellStyle = new BaseJTableCellStyle();
            // 上、左、右にボーダ設定
            // JTable対応で修正
//            cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP
//                    | JCTableEnum.BORDERSIDE_LEFT
//                    | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, false, true));
            // 太字に設定
            cellStyle.setFont(FontFactory.getDefaultBoldFont());
            // 垂直位置を下端に設定
            cellStyle.setVerticalAlignment(JLabel.BOTTOM);
            // セルスタイル設定
            // TODO JTable 修正
//            this.setCellStyleAt(cellStyle, CELL_DETAILREST);
            this.setJTableCellStyleAt(cellStyle, CELL_DETAILREST);

            // 10列目(診断)セルスタイル設定処理
            // TODO JTable 修正
//            cellStyle = new BaseCellStyle();
            cellStyle = new BaseJTableCellStyle();
            // 上、左、右にボーダ設定
            // JTable対応で修正
//            cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP
//                    | JCTableEnum.BORDERSIDE_LEFT
//                    | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, false, true));
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // CWK2-0144 PT2 削除開始
            //// セル文字色設定
            //cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
            // CWK2-0144 PT2 削除終了
            // セルスタイル設定
            // TODO JTable 修正
//            this.setCellStyleAt(cellStyle, CELL_CHECK);
            this.setJTableCellStyleAt(cellStyle, CELL_CHECK);
            // CWK2-0100 SI4 追加開始
            // お客様端末かつDI設定有無が無の場合グレーアウト
            if (clientInfo.isCustomerUser() && !comAlarmTermInfo.isDiFlg()) {
                cellStyle.setBackground(ScreenColorConstants.BACK_GRAY_OUT);
            }
            // CWK2-0100 SI4 追加終了

            // 11列目(解除情報)セルスタイルの設定
            // TODO JTable 修正
//            cellStyle = new BaseCellStyle();
            cellStyle = new BaseJTableCellStyle();
            // 上、左、右にボーダ設定
            // JTable対応で修正
//            cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP
//                    | JCTableEnum.BORDERSIDE_LEFT
//                    | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, false, true));
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_CLEARINFO_SPRE);
            // セルスタイル設定
            // TODO JTable 修正
//            this.setCellStyleAt(cellStyle, CELL_MASKALARM);
            this.setJTableCellStyleAt(cellStyle, CELL_MASKALARM);

            // 12列目(確認)セルスタイルの設定
            // TODO JTable 修正
//            cellStyle = new BaseCellStyle();
            cellStyle = new BaseJTableCellStyle();
            // 上、左、右にボーダ設定
            // JTable対応で修正
//            cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_TOP
//                    | JCTableEnum.BORDERSIDE_LEFT
//                    | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, false, true));
            // 水平位置設定(中央)
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セルスタイル設定
            // TODO JTable 修正
//            this.setCellStyleAt(cellStyle, CELL_CONFIRMBUTTON);
            this.setJTableCellStyleAt(cellStyle, CELL_CONFIRMBUTTON);
            
        }

        /**
         * <p>[概 要] フロアを設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newFloor フロア
         */
        void setFloor(String newFloor) {
            this.setValueAt(newFloor, CELL_FLOOR);
        }

        /**
         * <p>[概 要] 設備(共有)、号器を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newEquipAndGoki "設備(共有) + 号器"
         */
        void setEquipAndGoki(String newEquipAndGoki) {
            this.setValueAt(newEquipAndGoki, CELL_EQUIP);
        }

        /**
         * <p>[概 要] 警報種別を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newKeihousbt 警報種別
         */
        void setKeihousbt(String newKeihousbt) {
            this.setValueAt(newKeihousbt, CELL_ALARM);
        }

        /**
         * <p>[概 要] 詳細情報を設定します。</p>
         * <p>[詳 細] "日時"を固定でセットします。</p>
         * <p>[備 考] 特にありません。</p>
         */
        void setDetailInfo() {
            this.setValueAt("日時", CELL_DETAIL);
        }

        /**
         * <p>[概 要] 表示変更ボタン(▲/▼ボタン)を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        void setChangeShowBtn() {
            buttonChangeShow = new BaseButton();
            buttonChangeShow.setText(ChngShowBtnConstants.TEXT_HIDDEN);
            
            // JTable対応で修正
//            buttonChangeShow.setBorder(BorderFactory.createEmptyBorder());
            buttonChangeShow.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, false, false, true));
            // JTable対応で削除
//            buttonChangeShow.setOpaque(false);
            buttonChangeShow.setVisible(false);
            buttonChangeShow.addActionListener(
                new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        // 表示変更ボタン押下処理呼び出し
                        changeShowActionPerformed(e);
                    }
                }
            );

            this.setValueAt(buttonChangeShow, CELL_CHANGESHOW_BTN);
        }

        /**
         * <p>[概 要] 発生警報日時を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newGeneratingDate 発生警報日時
         */
        void setGeneratingDate(String newGeneratingDate) {
            this.setValueAt(newGeneratingDate, CELL_DETAILGEN);
        }

        /**
         * <p>[概 要] 復旧警報日時を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newRestorationDate 復旧警報日時
         */
        void setRestorationDate(String newRestorationDate) {
            this.setValueAt(newRestorationDate, CELL_DETAILREST);
        }

        /**
         * <p>[概 要] 診断を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newCheck 診断
         */
        void setCheck(String newCheck) {
            this.setValueAt(newCheck, CELL_CHECK);
        }

        /**
         * <p>[概 要] 解除情報を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newCancellation 解除情報
         */
        void setCancellation(String newCancellation) {
            this.setValueAt(newCancellation, CELL_MASKALARM);
        }

        /**
         * <p>[概 要] 確認ボタンを設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        void setConfirmBtn() {
            buttonConfirm = new BaseButton();
            buttonConfirm.setBackground(ScreenColorConstants.CONFIRM_BUTTON);
            // JTable対応で追加開始
            buttonConfirm.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, false, true));
            buttonConfirm.setSize(15, 30);
            // 追加終了
            buttonConfirm.addActionListener(
                    new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        // 行確認ボタン押下処理呼び出し
                        btnActionPerformed(e);
                    }
                }
            );

            this.setValueAt(buttonConfirm, CELL_CONFIRMBUTTON);
        }
    }

    /**
     * <p>[概 要] 行グループ内の2行目の行クラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision$</p>
     * @author 久保 崇
     */
    private final class SecondTableRow extends BaseTableRow {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id$";

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 各セルの初期化処理を呼び出します。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newColumnSize カラムサイズ
         */
        public SecondTableRow(int newColumnSize) {
            super(newColumnSize);

            // 各セル初期化処理
            initCell();

        }

        /**
         * <p>[概 要] 初期化処理を行います。</p>
         * <p>[詳 細] 各セルの初期化を行います。明示的に設定していないものはデフォルトです。</p>
         * <p>[備 考] 特にありません。</p>
         */
        private void initCell() {
            
            // TODO JTable 追加
            // 行の高さを設定
            this.setHeight(TABLE_ROW_HEIGHT);

            // セルスタイル設定処理
            // TODO JTable 修正
//            BaseCellStyle cellStyle;
            BaseJTableCellStyle cellStyle;

            // 1列目(フロア/RE状態)セルスタイル設定処理
            // TODO JTable 修正
//            cellStyle = new BaseCellStyle();
            cellStyle = new BaseJTableCellStyle();
            //左、右にボーダ設定
            // JTable対応で修正
//            cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
//                    | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // セル文字色設定
            cellStyle.setForeground(ScreenColorConstants.CHAR_TEST);
            // セルスタイル設定
            // TODO JTable 修正
//            this.setCellStyleAt(cellStyle, CELL_FLOOR);
            this.setJTableCellStyleAt(cellStyle, CELL_FLOOR);

            // 2列目(設備･号器/資産管理会社/設備状態)セルスタイル設定処理
            // TODO JTable 修正
//            cellStyle = new BaseCellStyle();
            cellStyle = new BaseJTableCellStyle();
            // v3_2-365 変更開始
            //左、右にボーダ設定
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            //左にボーダ設定
            // JTable対応で修正
//            cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, false));
            // v3_2-365 変更終了
            // セルスタイル設定
            // TODO JTable 修正
//            this.setCellStyleAt(cellStyle, CELL_EQUIP);
            this.setJTableCellStyleAt(cellStyle, CELL_EQUIP);
            
            // v3_2-365 追加開始
            // 3列目(設備･号器/資産管理会社/設備状態)特異情報セルスタイル設定処理
            // TODO JTable 修正
//            cellStyle = new BaseCellStyle();
            cellStyle = new BaseJTableCellStyle();
            //右にボーダ設定
            // JTable対応で修正
//            cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false,false, false, true));
            // セルスタイル設定
            // TODO JTable 修正
//            this.setCellStyleAt(cellStyle, CELL_EQUIP_TOKUI);
            this.setJTableCellStyleAt(cellStyle, CELL_EQUIP_TOKUI);
            // v3_2-365 追加終了
            
            // 4列目(警報種別/警報内容/対応分類)セルスタイル設定処理
            // TODO JTable 修正
//            cellStyle = new BaseCellStyle();
            cellStyle = new BaseJTableCellStyle();
            // v3_2-365 変更開始
            //左、右にボーダ設定
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            //左にボーダ設定
            // JTable対応で修正
//            cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT);
            // v3_2-365 変更終了
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, false));
            // 太字に設定
            cellStyle.setFont(FontFactory.getDefaultBoldFont());
            // 垂直位置を下端に設定
            cellStyle.setVerticalAlignment(JLabel.BOTTOM);
            // セルスタイル設定
            // TODO JTable 修正
//            this.setCellStyleAt(cellStyle, CELL_ALARM);
            this.setJTableCellStyleAt(cellStyle, CELL_ALARM);
            
            // v3_2-365 追加開始
            // 5列目(警報種別/警報内容/対応分類)特異情報セルスタイル設定処理
            // TODO JTable 修正
//            cellStyle = new BaseCellStyle();
            cellStyle = new BaseJTableCellStyle();
            //右にボーダ設定
            // JTable対応で修正
//            cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, false, false, true));
            // 垂直位置を中央に設定
            cellStyle.setVerticalAlignment(JLabel.CENTER);
            // セルスタイル設定
            // TODO JTable 修正
//            this.setCellStyleAt(cellStyle, CELL_ALARM_TOKUI);
            this.setJTableCellStyleAt(cellStyle, CELL_ALARM_TOKUI);
            // v3_2-365 追加終了

            // 6列目(詳細情報)セルスタイル設定処理
            // TODO JTable 修正
//            cellStyle = new BaseCellStyle();
            cellStyle = new BaseJTableCellStyle();
            // 左にボーダ設定
            // JTable対応で修正
//            cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, false));
            // セルスタイル設定
            // TODO JTable 修正
//            this.setCellStyleAt(cellStyle, CELL_DETAIL);
            this.setJTableCellStyleAt(cellStyle, CELL_DETAIL);

            // 7列目(▲/▼ボタン)セルスタイル設定処理
            // TODO JTable 修正
//            cellStyle = new BaseCellStyle();
            cellStyle = new BaseJTableCellStyle();
            // 右にボーダ設定
            // JTable対応で修正
//            cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, false, false, true));
            // セルスタイル設定
            // TODO JTable 修正
//            this.setCellStyleAt(cellStyle, CELL_CHANGESHOW_BTN);
            this.setJTableCellStyleAt(cellStyle, CELL_CHANGESHOW_BTN);

            // 8列目(発生情報)セルスタイル設定処理
            // TODO JTable 修正
//            cellStyle = new BaseCellStyle();
            cellStyle = new BaseJTableCellStyle();
            // 左、右にボーダ設定
            // JTable対応で修正
//            cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
//                    | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // 太字に設定
            cellStyle.setFont(FontFactory.getDefaultBoldFont());
            // 垂直位置を下端に設定
            cellStyle.setVerticalAlignment(JLabel.BOTTOM);
            // セルスタイル設定
            // TODO JTable 修正
//            this.setCellStyleAt(cellStyle, CELL_DETAILGEN);
            this.setJTableCellStyleAt(cellStyle, CELL_DETAILGEN);

            // 9列目(復旧情報)セルスタイル設定処理
            // TODO JTable 修正
//            cellStyle = new BaseCellStyle();
            cellStyle = new BaseJTableCellStyle();
            // 左、右にボーダ設定
            // JTable対応で修正
//            cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
//                    | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // 太字に設定
            cellStyle.setFont(FontFactory.getDefaultBoldFont());
            // 垂直位置を下端に設定
            cellStyle.setVerticalAlignment(JLabel.BOTTOM);
            // セルスタイル設定
            // TODO JTable 修正
//            this.setCellStyleAt(cellStyle, CELL_DETAILREST);
            this.setJTableCellStyleAt(cellStyle, CELL_DETAILREST);

            // 10列目(診断)セルスタイル設定処理
            // TODO JTable 修正
//            cellStyle = new BaseCellStyle();
            cellStyle = new BaseJTableCellStyle();
            // 左、右にボーダ設定
            // JTable対応で修正
//            cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
//                    | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // セルスタイル設定
            // TODO JTable 修正
//            this.setCellStyleAt(cellStyle, CELL_CHECK);
            this.setJTableCellStyleAt(cellStyle, CELL_CHECK);
            // CWK2-0100 SI4 追加開始
            // お客様端末かつDI設定有無が無の場合グレーアウト
            if (clientInfo.isCustomerUser() && !comAlarmTermInfo.isDiFlg()) {
                cellStyle.setBackground(ScreenColorConstants.BACK_GRAY_OUT);
            }
            // CWK2-0100 SI4 追加終了

            //11列目(解除情報)セルスタイルの設定
            // TODO JTable 修正
//            cellStyle = new BaseCellStyle();
            cellStyle = new BaseJTableCellStyle();
            // 左、右にボーダ設定
            // JTable対応で修正
//            cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
//                    | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            cellStyle.setForeground(ScreenColorConstants.CHAR_CLEARINFO_SPRE);
            // TODO JTable 修正
//            this.setCellStyleAt(cellStyle, CELL_MASKALARM);
            this.setJTableCellStyleAt(cellStyle, CELL_MASKALARM);

            // 12列目(確認)セルスタイルの設定
            // TODO JTable 修正
//            cellStyle = new BaseCellStyle();
            cellStyle = new BaseJTableCellStyle();
            // 左、右にボーダ設定
            // JTable対応で修正
//            cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
//                    | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // セルスタイル設定
            // TODO JTable 修正
//            this.setCellStyleAt(cellStyle, CELL_CONFIRMBUTTON);
            this.setJTableCellStyleAt(cellStyle, CELL_CONFIRMBUTTON);

        }

        /**
         * <p>[概 要] RE状態を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newReState RE状態
         */
        void setReState(String newReState) {
            this.setValueAt(newReState, CELL_FLOOR);
        }

        /**
         * <p>[概 要] 設備名(共有)を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newEquipNm 設備名(共有)
         */
        void setEquipNm(String newEquipNm) {
            this.setValueAt(newEquipNm, CELL_EQUIP);
        }

        /**
         * <p>[概 要] 警報内容を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newKeihouContents 警報内容
         */
        void setKeihouContents(String newKeihouContents) {
            this.setValueAt(newKeihouContents, CELL_ALARM);
        }

        /**
         * <p>[概 要] 計測内容を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newMeasContents 計測内容
         */
        void setMeasContents(String newMeasContents) {
            this.setValueAt(newMeasContents, CELL_DETAIL);
        }

        /**
         * <p>[概 要] 発生計測値を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newGenMeasValue 発生計測値
         */
        void setGenMeasValue(String newGenMeasValue) {
            this.setValueAt(newGenMeasValue, CELL_DETAILGEN);
        }

        /**
         * <p>[概 要] 復旧計測値を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newRestMeasValue 復旧計測値
         */
        void setRestMeasValue(String newRestMeasValue) {
            this.setValueAt(newRestMeasValue, CELL_DETAILREST);
        }

        /**
         * <p>[概 要] 解除情報を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newCancellation 解除情報
         */
        void setCancellation(String newCancellation) {
            this.setValueAt(newCancellation, CELL_MASKALARM);
        }
    }

    /**
     * <p>[概 要] 行グループ内の3行目の行クラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision$</p>
     * @author 久保 崇
     */
    private final class ThirdTableRow extends BaseTableRow {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id$";

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 各セルの初期化処理を呼び出します。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newColumnSize カラムサイズ
         */
        public ThirdTableRow(int newColumnSize) {
            super(newColumnSize);

            // 各セル初期化処理
            initCell();
        }

        /**
         * <p>[概 要] 初期化処理を行います。</p>
         * <p>[詳 細] 各セルの初期化を行います。明示的に設定していないものはデフォルトです。</p>
         * <p>[備 考] 特にありません。</p>
         */
        private void initCell() {
            
            // TODO JTable 追加
            // 行の高さを設定
            this.setHeight(TABLE_ROW_HEIGHT);

            // セルスタイル設定処理
            // TODO JTable 修正
//            BaseCellStyle cellStyle;
            BaseJTableCellStyle cellStyle;

            // 1列目(フロア/RE状態)セルスタイル設定処理
            // TODO JTable 修正
//            cellStyle = new BaseCellStyle();
            cellStyle = new BaseJTableCellStyle();
            //左、右にボーダ設定
            // JTable対応で修正
//            cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
//                    | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // セルスタイル設定
            // TODO JTable 修正
//            this.setCellStyleAt(cellStyle, CELL_FLOOR);
            this.setJTableCellStyleAt(cellStyle, CELL_FLOOR);

            // 2列目(設備･号器/資産管理会社/設備状態)セルスタイル設定処理
            // TODO JTable 修正
//            cellStyle = new BaseCellStyle();
            cellStyle = new BaseJTableCellStyle();
            // v3_2-365 変更開始
            //左、右にボーダ設定
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            //左にボーダ設定
            // JTable対応で修正
//            cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, false));
            // v3_2-365 変更終了
            // セルスタイル設定
            // TODO JTable 修正
//            this.setCellStyleAt(cellStyle, CELL_EQUIP);
            this.setJTableCellStyleAt(cellStyle, CELL_EQUIP);
            
            // v3_2-365 追加開始
            // 3列目(設備･号器/資産管理会社/設備状態)装置特異情報セルスタイル設定処理
            // TODO JTable 修正
//            cellStyle = new BaseCellStyle();
            cellStyle = new BaseJTableCellStyle();
            // 右にボーダ設定
            // JTable対応で修正
//            cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, false, false, true));
            // セルスタイル設定
            // TODO JTable 修正
//            this.setCellStyleAt(cellStyle, CELL_EQUIP_TOKUI);
            this.setJTableCellStyleAt(cellStyle, CELL_EQUIP_TOKUI);
            // v3_2-365 追加終了

            // 4列目(警報種別/警報内容/対応分類)セルスタイル設定処理
            // TODO JTable 修正
//            cellStyle = new BaseCellStyle();
            cellStyle = new BaseJTableCellStyle();
            // v3_2-365 変更開始
            //左、右にボーダ設定
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            //左にボーダ設定
            // JTable対応で修正
//            cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, false));
            // v3_2-365 変更終了
            // 太字に設定
            cellStyle.setFont(FontFactory.getDefaultBoldFont());
            // 垂直位置を下端に設定
            cellStyle.setVerticalAlignment(JLabel.BOTTOM);
            // セルスタイル設定
            // TODO JTable 修正
//            this.setCellStyleAt(cellStyle, CELL_ALARM);
            this.setJTableCellStyleAt(cellStyle, CELL_ALARM);
            
            // v3_2-365 追加開始
            // 5列目(警報種別/警報内容/対応分類)特異情報セルスタイル設定処理
            // TODO JTable 修正
//            cellStyle = new BaseCellStyle();
            cellStyle = new BaseJTableCellStyle();
            // 右にボーダ設定
            // JTable対応で修正
//            cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, false, false, true));
            // 垂直位置を中央に設定
            cellStyle.setVerticalAlignment(JLabel.CENTER);
            // セルスタイル設定
            // TODO JTable 修正
//            this.setCellStyleAt(cellStyle, CELL_ALARM_TOKUI);
            this.setJTableCellStyleAt(cellStyle, CELL_ALARM_TOKUI);
            // v3_2-365 追加終了

            // 6列目(詳細情報)セルスタイル設定処理
            // TODO JTable 修正
//            cellStyle = new BaseCellStyle();
            cellStyle = new BaseJTableCellStyle();
            // 左にボーダ設定
            // JTable対応で修正
//            cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, false));
            // セルスタイル設定
            // TODO JTable 修正
//            this.setCellStyleAt(cellStyle, CELL_DETAIL);
            this.setJTableCellStyleAt(cellStyle, CELL_DETAIL);

            // 7列目(▲/▼ボタン)セルスタイル設定処理
            // TODO JTable 修正
//            cellStyle = new BaseCellStyle();
            cellStyle = new BaseJTableCellStyle();
            // 右にボーダ設定
            // JTable対応で修正
//            cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, false, false, true));
            // セルスタイル設定
            // TODO JTable 修正
//            this.setCellStyleAt(cellStyle, CELL_CHANGESHOW_BTN);
            this.setJTableCellStyleAt(cellStyle, CELL_CHANGESHOW_BTN);

            // 8列目(発生情報)セルスタイル設定処理
            // TODO JTable 修正
//            cellStyle = new BaseCellStyle();
            cellStyle = new BaseJTableCellStyle();
            // 左、右にボーダ設定
            // JTable対応で修正
//            cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
//                    | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // 太字に設定
            cellStyle.setFont(FontFactory.getDefaultBoldFont());
            // 垂直位置を下端に設定
            cellStyle.setVerticalAlignment(JLabel.BOTTOM);
            // セルスタイル設定
            // TODO JTable 修正
//            this.setCellStyleAt(cellStyle, CELL_DETAILGEN);
            this.setJTableCellStyleAt(cellStyle, CELL_DETAILGEN);

            // 9列目(復旧情報)セルスタイル設定処理
            // TODO JTable 修正
//            cellStyle = new BaseCellStyle();
            cellStyle = new BaseJTableCellStyle();
            // 左、右にボーダ設定
            // JTable対応で修正
//            cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
//                    | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // 太字に設定
            cellStyle.setFont(FontFactory.getDefaultBoldFont());
            // 垂直位置を下端に設定
            cellStyle.setVerticalAlignment(JLabel.BOTTOM);
            // セルスタイル設定
            // TODO JTable 修正
//            this.setCellStyleAt(cellStyle, CELL_DETAILREST);
            this.setJTableCellStyleAt(cellStyle, CELL_DETAILREST);

            // 10列目(診断)セルスタイル設定処理
            // TODO JTable 修正
//            cellStyle = new BaseCellStyle();
            cellStyle = new BaseJTableCellStyle();
            // 左、右にボーダ設定
            // JTable対応で修正
//            cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
//                    | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // セルスタイル設定
            // TODO JTable 修正
//            this.setCellStyleAt(cellStyle, CELL_CHECK);
            this.setJTableCellStyleAt(cellStyle, CELL_CHECK);
            // CWK2-0100 SI4 追加開始
            // お客様端末かつDI設定有無が無の場合グレーアウト
            if (clientInfo.isCustomerUser() && !comAlarmTermInfo.isDiFlg()) {
                cellStyle.setBackground(ScreenColorConstants.BACK_GRAY_OUT);
            }
            // CWK2-0100 SI4 追加終了

            // 11列目(解除情報)セルスタイルの設定
            // TODO JTable 修正
//            cellStyle = new BaseCellStyle();
            cellStyle = new BaseJTableCellStyle();
            // 左、右にボーダ設定
            // JTable対応で修正
//            cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
//                    | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // セルスタイル設定
            // TODO JTable 修正
//            this.setCellStyleAt(cellStyle, CELL_MASKALARM);
            this.setJTableCellStyleAt(cellStyle, CELL_MASKALARM);

            // 12列目(確認)セルスタイルの設定
            // TODO JTable 修正
//            cellStyle = new BaseCellStyle();
            cellStyle = new BaseJTableCellStyle();
            // 左、右にボーダ設定
            // JTable対応で修正
//            cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
//                    | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // セルスタイル設定
            // TODO JTable 修正
//            this.setCellStyleAt(cellStyle, CELL_CONFIRMBUTTON);
            this.setJTableCellStyleAt(cellStyle, CELL_CONFIRMBUTTON);

        }

        /**
         * <p>[概 要] 設備資産管理会社を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newSSisnkaiNm 設備資産管理会社
         */
        void setSSisnkaiNm(String newSSisnkaiNm) {
            this.setValueAt(newSSisnkaiNm, CELL_EQUIP);
        }

        /**
         * <p>[概 要] 対応分類を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newTaioubunruiNm 対応分類
         */
        void setTaioubunruiNm(String newTaioubunruiNm) {
            this.setValueAt(newTaioubunruiNm, CELL_ALARM);
        }

        /**
         * <p>[概 要] 計測内容を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newMeasContents 計測内容
         */
        void setMeasContents(String newMeasContents) {
            this.setValueAt(newMeasContents, CELL_DETAIL);
        }

        /**
         * <p>[概 要] 発生計測値を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newGenMeasValue 発生計測値
         */
        void setGenMeasValue(String newGenMeasValue) {
            this.setValueAt(newGenMeasValue, CELL_DETAILGEN);
        }

        /**
         * <p>[概 要] 復旧計測値を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newRestMeasValue 復旧計測値
         */
        void setRestMeasValue(String newRestMeasValue) {
            this.setValueAt(newRestMeasValue, CELL_DETAILREST);
        }
    }

    /**
     * <p>[概 要] 行グループ内の4行目の行クラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision$</p>
     * @author 久保 崇
     */
    private final class FourthTableRow extends BaseTableRow {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id$";

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 各セルの初期化を行います。明示的に設定していないものはデフォルトです。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newColumnSize カラムサイズ
         */
        public FourthTableRow(int newColumnSize) {
            super(newColumnSize);

            // 各セル初期化処理
            initCell();
        }

        /**
         * <p>[概 要] 初期化処理を行います。</p>
         * <p>[詳 細] 各セルの初期化を行います。明示的に設定していないものはデフォルトです。</p>
         * <p>[備 考] 特にありません。</p>
         */
        private void initCell() {
            
            // TODO JTable 追加
            // 行の高さを設定
            this.setHeight(TABLE_ROW_HEIGHT);

            // セルスタイル設定処理
            // TODO JTable 修正
//            BaseCellStyle cellStyle;
            BaseJTableCellStyle cellStyle;

            // 1列目(フロア/RE状態)セルスタイル設定処理
            // TODO JTable 修正
//            cellStyle = new BaseCellStyle();
            cellStyle = new BaseJTableCellStyle();
            //左、右にボーダ設定
            // JTable対応で修正
//            cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
//                    | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // セルスタイル設定
            // TODO JTable 修正
//            this.setCellStyleAt(cellStyle, CELL_FLOOR);
            this.setJTableCellStyleAt(cellStyle, CELL_FLOOR);

            // 2列目(設備･号器/資産管理会社/設備状態)セルスタイル設定処理
            // TODO JTable 修正
//            cellStyle = new BaseCellStyle();
            cellStyle = new BaseJTableCellStyle();
            // v3_2-365 変更開始
            //左、右にボーダ設定
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            //左にボーダ設定
            // JTable対応で修正
//            cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, false));
            // v3_2-365 変更終了
            // セル文字色設定(項目は3つ存在するが、1つのセルなので試験中の文字色のみで設定しておく)
            cellStyle.setForeground(ScreenColorConstants.CHAR_SUPPORT);
            // 太字に設定
            cellStyle.setFont(FontFactory.getDefaultBoldFont());
            // 垂直位置設定(中央)
            cellStyle.setVerticalAlignment(JLabel.CENTER);
            // セルスタイル設定
            // TODO JTable 修正
//            this.setCellStyleAt(cellStyle, CELL_EQUIP);
            this.setJTableCellStyleAt(cellStyle, CELL_EQUIP);
            
            // v3_2-365 追加開始
            // 3列目(設備･号器/資産管理会社/設備状態)特異情報セルスタイル設定処理
            // TODO JTable 修正
//            cellStyle = new BaseCellStyle();
            cellStyle = new BaseJTableCellStyle();
            // 右にボーダ設定
            // JTable対応で修正
//            cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, false, false, true));
            // セル文字色設定(項目は3つ存在するが、1つのセルなので試験中の文字色のみで設定しておく)
            cellStyle.setForeground(ScreenColorConstants.CHAR_SUPPORT);
            // 太字に設定
            cellStyle.setFont(FontFactory.getDefaultBoldFont());
            // 垂直位置設定(中央)
            cellStyle.setVerticalAlignment(JLabel.CENTER);
            // セルスタイル設定
            // TODO JTable 修正
//            this.setCellStyleAt(cellStyle, CELL_EQUIP_TOKUI);
            this.setJTableCellStyleAt(cellStyle, CELL_EQUIP_TOKUI);
            // v3_2-365 追加終了

            // 4列目(警報種別/警報内容/対応分類)セルスタイル設定処理
            // TODO JTable 修正
//            cellStyle = new BaseCellStyle();
            cellStyle = new BaseJTableCellStyle();
            // v3_2-365 変更開始
            //左、右にボーダ設定
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
            //        | JCTableEnum.BORDERSIDE_RIGHT);
            //左にボーダ設定
            // JTable対応で修正
//            cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, false));
            // v3_2-365 変更終了
            // 太字に設定
            cellStyle.setFont(FontFactory.getDefaultBoldFont());
            // 垂直位置を下端に設定
            cellStyle.setVerticalAlignment(JLabel.BOTTOM);
            // セルスタイル設定
            // TODO JTable 修正
//            this.setCellStyleAt(cellStyle, CELL_ALARM);
            this.setJTableCellStyleAt(cellStyle, CELL_ALARM);

            // v3_2-365 追加開始
            // 5列目(警報種別/警報内容/対応分類)特異情報セルスタイル設定処理
            // TODO JTable 修正
//            cellStyle = new BaseCellStyle();
            cellStyle = new BaseJTableCellStyle();
            // 右にボーダ設定
            // JTable対応で修正
//            cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, false, false, true));
            // 垂直位置を中央に設定
            cellStyle.setVerticalAlignment(JLabel.CENTER);
            // セルスタイル設定
            // TODO JTable 修正
//            this.setCellStyleAt(cellStyle, CELL_ALARM_TOKUI);
            this.setJTableCellStyleAt(cellStyle, CELL_ALARM_TOKUI);
            // v3_2-365 追加終了

            // 6列目(詳細情報)セルスタイル設定処理
            // TODO JTable 修正
//            cellStyle = new BaseCellStyle();
            cellStyle = new BaseJTableCellStyle();
            // 左にボーダ設定
            // JTable対応で修正
//            cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, false));
            // セルスタイル設定
            // TODO JTable 修正
//            this.setCellStyleAt(cellStyle, CELL_DETAIL);
            this.setJTableCellStyleAt(cellStyle, CELL_DETAIL);

            // 7列目(▲/▼ボタン)セルスタイル設定処理
            // TODO JTable 修正
//            cellStyle = new BaseCellStyle();
            cellStyle = new BaseJTableCellStyle();
            // 右にボーダ設定
            // JTable対応で修正
//            cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, false, false, true));
            // セルスタイル設定
            // TODO JTable 修正
//            this.setCellStyleAt(cellStyle, CELL_CHANGESHOW_BTN);
            this.setJTableCellStyleAt(cellStyle, CELL_CHANGESHOW_BTN);

            // 8列目(発生情報)セルスタイル設定処理
            // TODO JTable 修正
//            cellStyle = new BaseCellStyle();
            cellStyle = new BaseJTableCellStyle();
            // 左、右にボーダ設定
            // JTable対応で修正
//            cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
//                    | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // 太字に設定
            cellStyle.setFont(FontFactory.getDefaultBoldFont());
            // 垂直位置を下端に設定
            cellStyle.setVerticalAlignment(JLabel.BOTTOM);
            // セルスタイル設定
            // TODO JTable 修正
//            this.setCellStyleAt(cellStyle, CELL_DETAILGEN);
            this.setJTableCellStyleAt(cellStyle, CELL_DETAILGEN);

            // 9列目(復旧情報)セルスタイル設定処理
            // TODO JTable 修正
//            cellStyle = new BaseCellStyle();
            cellStyle = new BaseJTableCellStyle();
            // 左、右にボーダ設定
            // JTable対応で修正
//            cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
//                    | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // 太字に設定
            cellStyle.setFont(FontFactory.getDefaultBoldFont());
            // 垂直位置を下端に設定
            cellStyle.setVerticalAlignment(JLabel.BOTTOM);
            // セルスタイル設定
            // TODO JTable 修正
//            this.setCellStyleAt(cellStyle, CELL_DETAILREST);
            this.setJTableCellStyleAt(cellStyle, CELL_DETAILREST);

            // 10列目(診断)セルスタイル設定処理
            // TODO JTable 修正
//            cellStyle = new BaseCellStyle();
            cellStyle = new BaseJTableCellStyle();
            // 左、右にボーダ設定
            // JTable対応で修正
//            cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
//                    | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // セルスタイル設定
            // TODO JTable 修正
//            this.setCellStyleAt(cellStyle, CELL_CHECK);
            this.setJTableCellStyleAt(cellStyle, CELL_CHECK);
            // CWK2-0100 SI4 追加開始
            // お客様端末かつDI設定有無が無の場合グレーアウト
            if (clientInfo.isCustomerUser() && !comAlarmTermInfo.isDiFlg()) {
                cellStyle.setBackground(ScreenColorConstants.BACK_GRAY_OUT);
            }
            // CWK2-0100 SI4 追加終了

            // 11列目(解除情報)セルスタイルの設定
            // TODO JTable 修正
//            cellStyle = new BaseCellStyle();
            cellStyle = new BaseJTableCellStyle();
            // 左、右にボーダ設定
            // JTable対応で修正
//            cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
//                    | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // セルスタイル設定
            // TODO JTable 修正
//            this.setCellStyleAt(cellStyle, CELL_MASKALARM);
            this.setJTableCellStyleAt(cellStyle, CELL_MASKALARM);
            
            // 12列目(確認)セルスタイルの設定
            // TODO JTable 修正
//            cellStyle = new BaseCellStyle();
            cellStyle = new BaseJTableCellStyle();
            // 左、右にボーダ設定
            // JTable対応で修正
//            cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
//                    | JCTableEnum.BORDERSIDE_RIGHT);
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            // セルスタイル設定
            // TODO JTable 修正
//            this.setCellStyleAt(cellStyle, CELL_CONFIRMBUTTON);
            this.setJTableCellStyleAt(cellStyle, CELL_CONFIRMBUTTON);
            
        }

        /**
         * <p>[概 要] 設備状態を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newEquipState "設備状態(試験中) + 設備状態(対応中) + 設備状態(新設中)"
         */
        void setEquipState(String newEquipState) {
            this.setValueAt(newEquipState, CELL_EQUIP);
        }

        /**
         * <p>[概 要] 自動配信状態を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * <p>[履 歴] v2_2-25 追加。</p>
         * @param jidouHaisinState "自動配信状態（配信対象）"
         */
        void setJidouHaisinState(String jidouHaisinState) {
            this.setValueAt(jidouHaisinState, CELL_ALARM);
        }

        /**
         * <p>[概 要] 計測内容を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newMeasContents 計測内容
         */
        void setMeasContents(String newMeasContents) {
            this.setValueAt(newMeasContents, CELL_DETAIL);
        }

        /**
         * <p>[概 要] 発生計測値を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newGenMeasValue 発生計測値
         */
        void setGenMeasValue(String newGenMeasValue) {
            this.setValueAt(newGenMeasValue, CELL_DETAILGEN);
        }

        /**
         * <p>[概 要] 復旧計測値を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newRestMeasValue 復旧計測値
         */
        void setRestMeasValue(String newRestMeasValue) {
            this.setValueAt(newRestMeasValue, CELL_DETAILREST);
        }

        /**
         * <p>[概 要] 各セルに下線を引きます。</p>
         * <p>[詳 細] この行が最終行の場合に呼び出され、各セルのボーダサイドに下線を追加します。</p>
         * <p>[備 考] 特にありません。</p>
         */
        void setLastLineUnder() {

            // 行が保持する列数取得
            int maxColum = this.getColumnSize();

                // JTable対応で削除
                // 全てのセルに対し下線設定処理を行う
                // BaseCellStyle cellStyle = null;
                for (int i = 0; i < maxColum; i++) {

                    // JTable対応で削除
                    // // セルスタイル取得
                    // cellStyle = this.getCellStyleAt(i);
                    // // 既存のボーダサイドにさらに下線ボーダサイドを設定する
                    // cellStyle.setCellBorderSides(cellStyle.getCellBorderSides()
                    // | JCTableEnum.BORDERSIDE_BOTTOM);

                    // JTable対応で追加
                    this.getTableCellItemAt(i).getJTableCellStyle().getBorder()
                            .setBottomDrawFlag(true);

                }
        }
    }
}

/*
 * $Log$
 */

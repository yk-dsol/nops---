package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttndetail;

import java.util.List;
// IV-V1-2-1 変更行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRow;
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttndetail.BilSttnDetailRowGroup.FirstTableRow;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttndetail.BilSttnDetailRowGroup.FourthTableRow;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttndetail.BilSttnDetailRowGroup.SecondTableRow;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttndetail.BilSttnDetailRowGroup.ThirdTableRow;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttndetail.BilSttnDetailRowGroup.FifthTableRow;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.constants.GenSttnRowGroupConstants;
// CWK2-0218PT 追加開始
import jp.co.ntt_f.ops.common.constants.MainDuringTrblFlagConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ReSikenFlgConstants;
// CWK2-0218PT 追加終了
// CWK2-0091 MA 追加開始
import jp.co.ntt_f.ops.common.constants.SikenFlgConstants;
import jp.co.ntt_f.ops.common.constants.SinsetuFlgConstants;
// CWK2-0091 MA 追加終了

/**
 * <p>[概 要] ビル状況詳細機能で使用するセルの表示、非表示処理を提供します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/03/28 CWK2-0060 SP 対応。
 *            2006/04/20 CWK2-0218 PT 対応。
 *            2006/10/12 CWK2-0091 MA 対応。
 *            2007/1/09  v2_2-14 変更
 *            2008/5/19 故障管理ID:0000427 対応
 *            2026/02/09 IV-V1-2-1 変更。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 辻本 雅章
 * @author 2006/03/28 橋本 浩一 CWK2-0060 SP バグ修正
 * @author 2006/04/20 梶村 健太 CWK2-0218 PT バグ修正
 * @author 2006/10/12 原口 雅則 CWK2-0091 MA バグ修正
 * @author 2007/1/09 田中 久夫 v2_2-14変更
 * @author 2007/02/06 田中 久夫 CW22-7006 SI バグ修正
 * @author 2008/5/19 山田 直樹 故障管理ID:0000427 対応
 * @author 2026/02/09 申 晙燮 IV-V1-2-1 変更
 */
final class BilSttnDetailCellOnOff {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ClientMainProcess.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * １列目を表現する定数です。
     */
    private static final int FIRST_COLUMN = 0;

    /**
     * ２列目を表現する定数です。
     */
    private static final int SECOND_COLUMN = 1;

    // CWK2-0060 SP 削除開始
    // /**
    //  * 1行目のRowクラスです。
    //  */
    // private static FirstTableRow firstTableRow = null;
    //
    // /**
    //  * 2行目のRowクラスです。
    //  */
    // private static SecondTableRow secondTableRow = null;
    //
    // /**
    //  * 3行目のRowクラスです。
    //  */
    // private static ThirdTableRow thirdTableRow = null;
    //
    // /**
    //  * 4行目のRowクラスです。
    //  */
    // private static FourthTableRow forthTableRow = null;
    // CWK2-0060 SP 削除終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private BilSttnDetailCellOnOff () {
    }

    /**
     * <p>[概 要] セルの非表示処理を実行します。</p>
     * <p>[詳 細] 1つ上の行と同じ情報の場合は非表示させます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowGroupList ビル状況詳細機能で使用する行グループリスト
     * @return 非表示処理後の行グループリスト
     */
    static List setCellOnOff(List rowGroupList) {
        // 0 件の場合返す
        if (rowGroupList == null || rowGroupList.size() < 1) {
            return rowGroupList;
        }

        // 1 行目は確実に ON 処理
        cellOn((BilSttnDetailRowGroup) rowGroupList.get(0), FIRST_COLUMN);
        cellOn((BilSttnDetailRowGroup) rowGroupList.get(0), SECOND_COLUMN);

        // 2 件より少ない場合（＝１件）の場合そのまま返却する
        if (rowGroupList.size() < 2) {
             return rowGroupList;
        }

        int rowGroupListCount = rowGroupList.size();
        for (int i = 1; i < rowGroupListCount; i++) {

            // 行グループリストから1行取得
            BilSttnDetailRowGroup rowGroup = (BilSttnDetailRowGroup) rowGroupList.get(i);
            // 行グループリストから前の行取得
            BilSttnDetailRowGroup beforeRowGroup = (BilSttnDetailRowGroup) rowGroupList.get(i - 1);

            // 1行目の生成
            // CWK2-0060 SP 修正行
            // firstTableRow = (FirstTableRow) rowGroup.getTableRow(BilSttnDetailRowGroup.FIRST_TABLE_ROW);
            FirstTableRow firstTableRow = (FirstTableRow) rowGroup.getTableRow(BilSttnDetailRowGroup.FIRST_TABLE_ROW);
            // 2行目の生成
            // CWK2-0060 SP 修正開始
            // secondTableRow = (SecondTableRow) rowGroup.getTableRow(BilSttnDetailRowGroup.SECOND_TABLE_ROW);
            SecondTableRow secondTableRow =
                (SecondTableRow) rowGroup.getTableRow(BilSttnDetailRowGroup.SECOND_TABLE_ROW);
            // CWK2-0060 SP 修正終了
            // 3行目の生成
            // CWK2-0060 SP 修正行
            // thirdTableRow = (ThirdTableRow) rowGroup.getTableRow(BilSttnDetailRowGroup.THIRD_TABLE_ROW);
            ThirdTableRow thirdTableRow = (ThirdTableRow) rowGroup.getTableRow(BilSttnDetailRowGroup.THIRD_TABLE_ROW);
            // 4行目の生成
            // CWK2-0060 SP 修正行
            // forthTableRow = (FourthTableRow) rowGroup.getTableRow(BilSttnDetailRowGroup.FORTH_TABLE_ROW);
            FourthTableRow forthTableRow = (FourthTableRow) rowGroup.getTableRow(BilSttnDetailRowGroup.FORTH_TABLE_ROW);

            // ビル、フロア、RE状態列の消去

            // CWK2-0218PT 修正開始
            //// フロアCDが一致した場合
            //if (rowGroup.getAlarmInfo().getFloorCd() == beforeRowGroup.getAlarmInfo().getFloorCd()) {

            // フロアCD、最新RE試験中フラグ、最新M系異常中フラグが一致した場合
            // 現在行の最新RE試験中フラグ取得
            int newestResikenFlg = rowGroup.getAlarmInfo().getNewestResikenFlg();
            if (newestResikenFlg == NullValueConstants.INT_NULL) {
                newestResikenFlg = ReSikenFlgConstants.FLAG_OFF;
            }
            // 前の行の最新RE試験中フラグ取得
            int beforeNewestResikenFlg = beforeRowGroup.getAlarmInfo().getNewestResikenFlg();
            if (beforeNewestResikenFlg == NullValueConstants.INT_NULL) {
                beforeNewestResikenFlg = ReSikenFlgConstants.FLAG_OFF;
            }
            // 現在の行の最新M系異常中フラグ取得
            int newestMTroublecFlg = rowGroup.getAlarmInfo().getNewestMTroublecFlg();
            if (newestMTroublecFlg == NullValueConstants.INT_NULL) {
                newestMTroublecFlg = MainDuringTrblFlagConstants.NORMAL;
            }
            // 前の行の最新M系異常中フラグ取得
            int beforeNewestMTroublecFlg = beforeRowGroup.getAlarmInfo().getNewestMTroublecFlg();
            if (beforeNewestMTroublecFlg == NullValueConstants.INT_NULL) {
                beforeNewestMTroublecFlg = MainDuringTrblFlagConstants.NORMAL;
            }

            // CWK2-0091 MA 修正開始
            //if (rowGroup.getAlarmInfo().getFloorCd() == beforeRowGroup.getAlarmInfo().getFloorCd()
            //    && newestResikenFlg == beforeNewestResikenFlg
            //    && newestMTroublecFlg == beforeNewestMTroublecFlg) {
            if (rowGroup.getAlarmInfo().getFloorCd() == beforeRowGroup.getAlarmInfo().getFloorCd()
                    && rowGroup.getAlarmInfo().getTableNewestResikenFlg().equals(
                            beforeRowGroup.getAlarmInfo().getTableNewestResikenFlg())
                    && rowGroup.getAlarmInfo().getTableNewestMTroublecFlg().equals(
                            beforeRowGroup.getAlarmInfo().getTableNewestMTroublecFlg())) {
            // CWK2-0091 MA 修正終了
            // CWK2-0218PT 修正終了

                // セルの表示・非表示フラグ
                rowGroup.setCellBillFlag(false);

                //CW22-7006 SI 修正開始
                //セルの背景色を淡灰色にする
                setCellOffBackColor(rowGroup);
                //CW22-7006 SI 修正終了

                // ビル消去
                firstTableRow.setBillErase();
                // フロア消去
                secondTableRow.setFloorErase();
                // RE 状態消去
                thirdTableRow.setReStateErase();
            } else {

                // セルの表示・非表示フラグ
                rowGroup.setCellBillFlag(true);

                // 一致しなかった場合表示
                cellOn(rowGroup, FIRST_COLUMN);
            }

            // 設備(共通)・号器、設備(個別)、資産管理会社、設備状態列の消去

            // CWK2-0091 MA 修正開始
            //// 監視装置IDが一致した場合
            //if (rowGroup.getAlarmInfo().getSotiId() != null
            //        && beforeRowGroup.getAlarmInfo().getSotiId() != null
            //        && rowGroup.getAlarmInfo().getSotiId().equals(beforeRowGroup.getAlarmInfo().getSotiId())) {

            // 現在の行の最新装置試験中フラグ取得
            int newestSikenFlg = rowGroup.getAlarmInfo().getNewestSikenFlg();
            if (newestSikenFlg == NullValueConstants.INT_NULL) {
                newestSikenFlg = SikenFlgConstants.FLAG_OFF;
            }
            // 前の行の最新装置試験中フラグ取得
            int beforeNewestSikenFlg = beforeRowGroup.getAlarmInfo().getNewestSikenFlg();
            if (beforeNewestSikenFlg == NullValueConstants.INT_NULL) {
                beforeNewestSikenFlg = SikenFlgConstants.FLAG_OFF;
            }
            // 現在の行の最新新設中試験モードフラグ取得
            int newestSinsetuFlg = rowGroup.getAlarmInfo().getNewestSinsetuFlg();
            if (newestSinsetuFlg == NullValueConstants.INT_NULL) {
                newestSinsetuFlg = SinsetuFlgConstants.FLAG_OFF;
            }
            // 前の行の最新新設中試験モードフラグ取得
            int beforeNewestSinsetuFlg = beforeRowGroup.getAlarmInfo().getNewestSinsetuFlg();
            if (beforeNewestSinsetuFlg == NullValueConstants.INT_NULL) {
                beforeNewestSinsetuFlg = SinsetuFlgConstants.FLAG_OFF;
            }

            // 監視装置ID、号器、資産管理会社CD、最新装置試験中フラグ、最新新設中試験モードフラグが一致した場合
            if (rowGroup.getAlarmInfo().getSotiId() != null
                    && beforeRowGroup.getAlarmInfo().getSotiId() != null
                    && rowGroup.getAlarmInfo().getSotiId().equals(beforeRowGroup.getAlarmInfo().getSotiId())
                    && rowGroup.getAlarmInfo().getNewestGoki() == beforeRowGroup.getAlarmInfo().getNewestGoki()
                    && rowGroup.getAlarmInfo().getSSisnkaiCd() == beforeRowGroup.getAlarmInfo().getSSisnkaiCd()
                    && rowGroup.getAlarmInfo().getTableNewestSikenFlg().equals(
                            beforeRowGroup.getAlarmInfo().getTableNewestSikenFlg())
                    && rowGroup.getAlarmInfo().getTableNewestSinsetuFlg().equals(
                            beforeRowGroup.getAlarmInfo().getTableNewestSinsetuFlg())) {
            // CWK2-0091 MA 修正終了

                // セルの表示・非表示フラグ
                rowGroup.setCellEquipFlag(false);

                // 設備(共通)・号器消去
                firstTableRow.setEquipAndGokiErase();
                // 設備(個別)消去
                secondTableRow.setEquipNmErase();
                // 資産管理会社消去
                thirdTableRow.setSisanComErase();
                // 設備状態消去
                forthTableRow.setEquipStateErase();
            } else {

                // セルの表示・非表示フラグ
                rowGroup.setCellEquipFlag(true);

                // 一致しなかった場合表示
                cellOn(rowGroup, SECOND_COLUMN);
            }
        }

        return rowGroupList;
    }

    /**
     * <p>[概 要] 行グループの追加処理をした場合の表示、非表示処理を実行します。</p>
     * <p>[詳 細] 1つ上の行と同じ情報の場合は非表示、違う場合は表示させます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowGroupList 発生状況一覧機能で使用する行グループリスト
     * @param rowGroupindex 挿入した行のインデックス
     * @return 行グループリスト
     */
    static List setInsertRowGroupCellOnOff(List rowGroupList, int rowGroupindex) {

        // 追加した上の行グループ取得
        BilSttnDetailRowGroup beforeRowGroup = null;
        // 挿入行が一番上でない場合
        if (rowGroupindex > 0) {
            beforeRowGroup = (BilSttnDetailRowGroup) rowGroupList.get(rowGroupindex - 1);
        }

        // 追加した行グループ取得
        BilSttnDetailRowGroup rowGroup = (BilSttnDetailRowGroup) rowGroupList.get(rowGroupindex);

        // 追加した下の行グループ取得
        BilSttnDetailRowGroup afterRowGroup = null;
        // 挿入行が最後でない場合
        if (rowGroupindex != rowGroupList.size() - 1) {
            afterRowGroup = (BilSttnDetailRowGroup) rowGroupList.get(rowGroupindex + 1);
        }

        // 上の行グループがnullの場合
        if (beforeRowGroup == null) {
            // 行の表示
            dispRowGroup(rowGroup);
        } else {
            // 行の表示・非表示
            compareRowGroup(rowGroup, beforeRowGroup);
        }

        // 下の行グループがnullでない場合
        if (afterRowGroup != null) {
            // 下の行の表示・非表示
            compareRowGroup(afterRowGroup, rowGroup);
        }

        return rowGroupList;
    }

    /**
     * <p>[概 要] セルの削除処理をした場合の表示、非表示処理を実行します。</p>
     * <p>[詳 細] 1つ上の行と同じ情報の場合は非表示、違う場合は表示させます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowGroupList 発生状況一覧機能で使用する行グループリスト
     * @param rowGroupindex 削除した行のインデックス
     * @return 行グループリスト
     */
    static List setDeleteRowGroupCellOnOff(List rowGroupList, int rowGroupindex) {

        // 削除した上の行グループ取得
        BilSttnDetailRowGroup beforeRowGroup = null;
        // 削除行が一行目でない場合
        if (rowGroupindex != 0) {
            beforeRowGroup = (BilSttnDetailRowGroup) rowGroupList.get(rowGroupindex - 1);
        }

        // 削除した下の行グループ取得
        BilSttnDetailRowGroup afterRowGroup = null;
        // 削除行が最後でない場合
        if (rowGroupindex < rowGroupList.size()) {
            afterRowGroup = (BilSttnDetailRowGroup) rowGroupList.get(rowGroupindex);
        }

        // 上の行グループがnull、かつ、下の行グループがnullでない場合
        if (beforeRowGroup == null && afterRowGroup != null) {

            // 下の行の表示
            dispRowGroup(afterRowGroup);

        // 上の行グループがnullでない、かつ、下の行グループがnullでない場合
        } else if (beforeRowGroup != null && afterRowGroup != null) {

            // 上の行の表示・非表示
            compareRowGroup(afterRowGroup, beforeRowGroup);
        }

        return rowGroupList;
    }

    /**
     * <p>[概 要] 行の表示処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowGroup 表示させる行グループ
     */
    private static void dispRowGroup(BilSttnDetailRowGroup rowGroup) {

        // CWK2-0060 SP 削除開始
        // // 1行目の生成
        // firstTableRow = (FirstTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.FIRST_TABLE_ROW);
        // // 2行目の生成
        // secondTableRow = (SecondTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.SECOND_TABLE_ROW);
        // // 3行目の生成
        // thirdTableRow = (ThirdTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.THIRD_TABLE_ROW);
        // // 4行目の生成
        // forthTableRow = (FourthTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.FORTH_TABLE_ROW);
        // CWK2-0060 SP 削除終了

        // 1 行目は確実に ON 処理
        cellOn(rowGroup, FIRST_COLUMN);
        cellOn(rowGroup, SECOND_COLUMN);
    }

    /**
     * <p>[概 要] 行の比較をして表示・非表示の判断をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param mainRowGroup 比較元の行グループ
     * @param subRowGroup 比較先の行グループ
     */
    private static void compareRowGroup(BilSttnDetailRowGroup mainRowGroup,
                                           BilSttnDetailRowGroup subRowGroup) {

        // 比較元の警報情報取得
        BilSttnDetailAlarmInfo mainAlarmInfo = mainRowGroup.getAlarmInfo();
        // 比較先の警報情報取得
        BilSttnDetailAlarmInfo subAlarmInfo = subRowGroup.getAlarmInfo();

        // 1行目の生成
        // CWK2-0060 SP 修正開始
        // firstTableRow = (FirstTableRow) mainRowGroup.getTableRow(GenSttnRowGroupConstants.FIRST_TABLE_ROW);
        FirstTableRow firstTableRow =
            (FirstTableRow) mainRowGroup.getTableRow(GenSttnRowGroupConstants.FIRST_TABLE_ROW);
        // CWK2-0060 SP 修正終了
        // 2行目の生成
        // CWK2-0060 SP 修正開始
        // secondTableRow = (SecondTableRow) mainRowGroup.getTableRow(GenSttnRowGroupConstants.SECOND_TABLE_ROW);
        SecondTableRow secondTableRow =
            (SecondTableRow) mainRowGroup.getTableRow(GenSttnRowGroupConstants.SECOND_TABLE_ROW);
        // CWK2-0060 SP 修正終了
        // 3行目の生成
        // CWK2-0060 SP 修正開始
        // thirdTableRow = (ThirdTableRow) mainRowGroup.getTableRow(GenSttnRowGroupConstants.THIRD_TABLE_ROW);
        ThirdTableRow thirdTableRow =
            (ThirdTableRow) mainRowGroup.getTableRow(GenSttnRowGroupConstants.THIRD_TABLE_ROW);
        // CWK2-0060 SP 修正終了
        // 4行目の生成
        // CWK2-0060 SP 修正開始
        // forthTableRow = (FourthTableRow) mainRowGroup.getTableRow(GenSttnRowGroupConstants.FORTH_TABLE_ROW);
        FourthTableRow forthTableRow =
            (FourthTableRow) mainRowGroup.getTableRow(GenSttnRowGroupConstants.FORTH_TABLE_ROW);
        // CWK2-0060 SP 修正終了

        // CWK2-0218PT 修正開始
        //// フロアCDが一致した場合
        //if (mainAlarmInfo.getFloorCd() == subAlarmInfo.getFloorCd()) {

        // フロアCD、最新RE試験中フラグ、最新M系異常中フラグが一致した場合
        // 比較元の最新RE試験中フラグ取得
        int mainNewestResikenFlg = mainAlarmInfo.getNewestResikenFlg();
        if (mainNewestResikenFlg == NullValueConstants.INT_NULL) {
            mainNewestResikenFlg = ReSikenFlgConstants.FLAG_OFF;
        }
        // 比較先の最新RE試験中フラグ取得
        int subNewestResikenFlg = subAlarmInfo.getNewestResikenFlg();
        if (subNewestResikenFlg == NullValueConstants.INT_NULL) {
            subNewestResikenFlg = ReSikenFlgConstants.FLAG_OFF;
        }
        // 比較元の最新M系異常中フラグ取得
        int mainNewestMTroublecFlg = mainAlarmInfo.getNewestMTroublecFlg();
        if (mainNewestMTroublecFlg == NullValueConstants.INT_NULL) {
            mainNewestMTroublecFlg = MainDuringTrblFlagConstants.NORMAL;
        }
        // 比較先の行の最新M系異常中フラグ取得
        int subNewestMTroublecFlg = subAlarmInfo.getNewestMTroublecFlg();
        if (subNewestMTroublecFlg == NullValueConstants.INT_NULL) {
            subNewestMTroublecFlg = MainDuringTrblFlagConstants.NORMAL;
        }
        // CWK2-0091 MA 修正開始
        //if (mainAlarmInfo.getFloorCd() == subAlarmInfo.getFloorCd()
        //        && mainNewestResikenFlg == subNewestResikenFlg
        //        && mainNewestMTroublecFlg == subNewestMTroublecFlg) {
        if (mainAlarmInfo.getFloorCd() == subAlarmInfo.getFloorCd()
                && mainAlarmInfo.getTableNewestResikenFlg().equals(
                        subAlarmInfo.getTableNewestResikenFlg())
                && mainAlarmInfo.getTableNewestMTroublecFlg().equals(
                        subAlarmInfo.getTableNewestMTroublecFlg())) {
        // CWK2-0091 MA 修正終了

            // セルの表示・非表示フラグ
            mainRowGroup.setCellBillFlag(false);

            //CW22-7006 SI 修正開始
            //セルの背景色を淡灰色にする
            setCellOffBackColor(mainRowGroup);
            //CW22-7006 SI 修正終了

            // ビル消去
            firstTableRow.setBillErase();
            // フロア消去
            secondTableRow.setFloorErase();
            // RE 状態消去
            thirdTableRow.setReStateErase();

        } else {

            // セルの表示・非表示フラグ
            mainRowGroup.setCellBillFlag(true);

            // 一致しなかった場合表示
            cellOn(mainRowGroup, FIRST_COLUMN);
        }

        // CWK2-0091 MA 修正開始
        //// 監視装置IDが一致した場合
        //if (mainAlarmInfo.getSotiId().equals(subAlarmInfo.getSotiId())) {

        // 比較元の最新装置試験中フラグ取得
        int mainNewestSikenFlg = mainAlarmInfo.getNewestSikenFlg();
        if (mainNewestSikenFlg == NullValueConstants.INT_NULL) {
            mainNewestSikenFlg = SikenFlgConstants.FLAG_OFF;
        }
        // 比較先の最新装置試験中フラグ取得
        int subNewestSikenFlg = subAlarmInfo.getNewestSikenFlg();
        if (subNewestSikenFlg == NullValueConstants.INT_NULL) {
            subNewestSikenFlg = SikenFlgConstants.FLAG_OFF;
        }
        // 比較元の最新新設中試験モードフラグ取得
        int mainNewestSinsetuFlg = mainAlarmInfo.getNewestSinsetuFlg();
        if (mainNewestSinsetuFlg == NullValueConstants.INT_NULL) {
            mainNewestSinsetuFlg = SinsetuFlgConstants.FLAG_OFF;
        }
        // 比較先の最新新設中試験モードフラグ取得
        int subNewestSinsetuFlg = subAlarmInfo.getNewestSinsetuFlg();
        if (subNewestSinsetuFlg == NullValueConstants.INT_NULL) {
            subNewestSinsetuFlg = SinsetuFlgConstants.FLAG_OFF;
        }

        // 監視装置ID、号器、資産管理会社CD、最新装置試験中フラグ、最新新設中試験モードフラグが一致した場合
        if (mainAlarmInfo.getSotiId().equals(subAlarmInfo.getSotiId())
                && mainAlarmInfo.getNewestGoki() == subAlarmInfo.getNewestGoki()
                && mainAlarmInfo.getSSisnkaiCd() == subAlarmInfo.getSSisnkaiCd()
                && mainAlarmInfo.getTableNewestSikenFlg().equals(
                        subAlarmInfo.getTableNewestSikenFlg())
                && mainAlarmInfo.getTableNewestSinsetuFlg().equals(
                        subAlarmInfo.getTableNewestSinsetuFlg())) {
        // CWK2-0091 MA 修正終了

            // セルの表示・非表示フラグ
            mainRowGroup.setCellEquipFlag(false);

            // 設備(共通)・号器消去
            firstTableRow.setEquipAndGokiErase();
            // 設備(個別)消去
            secondTableRow.setEquipNmErase();
            // 資産管理会社消去
            thirdTableRow.setSisanComErase();
            // 設備状態消去
            forthTableRow.setEquipStateErase();

        } else {

            // セルの表示・非表示フラグ
            mainRowGroup.setCellEquipFlag(true);

            // 一致しなかった場合表示
            cellOn(mainRowGroup, SECOND_COLUMN);
        }
    }

    /**
     * <p>[概 要] セルの表示処理を実行します。</p>
     * <p>[詳 細] 指定された列の情報を表示させます。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-14 変更</p>
     * @param aRowGroup 行グループ
     * @param columnNo セルを表示したい列番号
     */
    private static void cellOn(BilSttnDetailRowGroup aRowGroup, int columnNo) {
        // 行グループリストから1行取得
        BilSttnDetailAlarmInfo alarmInfo = aRowGroup.getAlarmInfo();

        // 1行目の生成
        // CWK2-0060 SP 修正行
        // firstTableRow = (FirstTableRow) aRowGroup.getTableRow(BilSttnDetailRowGroup.FIRST_TABLE_ROW);
        FirstTableRow firstTableRow = (FirstTableRow) aRowGroup.getTableRow(BilSttnDetailRowGroup.FIRST_TABLE_ROW);

        // IV-V1-2-1 変更開始
        //CW22-7006 SI 追加行
        //setBackColor(firstTableRow, alarmInfo);
        if ( !alarmInfo.getTableNewestMTroublecFlg().isEmpty() ) {
          setBackColor(firstTableRow, alarmInfo);
        }

        // 2行目の生成
        // CWK2-0060 SP 修正行
        // secondTableRow = (SecondTableRow) aRowGroup.getTableRow(BilSttnDetailRowGroup.SECOND_TABLE_ROW);
        SecondTableRow secondTableRow = (SecondTableRow) aRowGroup.getTableRow(BilSttnDetailRowGroup.SECOND_TABLE_ROW);

        //CW22-7006 SI 追加行
        //setBackColor(secondTableRow, alarmInfo);
        if ( !alarmInfo.getTableNewestMTroublecFlg().isEmpty() ) {
          setBackColor(secondTableRow, alarmInfo);
        }

        // 3行目の生成
        // CWK2-0060 SP 修正行
        // thirdTableRow = (ThirdTableRow) aRowGroup.getTableRow(BilSttnDetailRowGroup.THIRD_TABLE_ROW);
        ThirdTableRow thirdTableRow = (ThirdTableRow) aRowGroup.getTableRow(BilSttnDetailRowGroup.THIRD_TABLE_ROW);

        //CW22-7006 SI　追加行
        //setBackColor(thirdTableRow, alarmInfo);
        if ( !alarmInfo.getTableNewestMTroublecFlg().isEmpty() ) {
          setBackColor(thirdTableRow, alarmInfo);
        }

        // 4行目の生成
        // CWK2-0060 SP 修正行
        // forthTableRow = (FourthTableRow) aRowGroup.getTableRow(BilSttnDetailRowGroup.FORTH_TABLE_ROW);
        FourthTableRow forthTableRow = (FourthTableRow) aRowGroup.getTableRow(BilSttnDetailRowGroup.FORTH_TABLE_ROW);


        //CW22-7006 SI 追加開始
        if ( !alarmInfo.getTableNewestMTroublecFlg().isEmpty() ) {
          setBackColor(forthTableRow, alarmInfo);
        }
        //setBackColor(forthTableRow, alarmInfo);
        for (int i = 4; i < aRowGroup.getGroupRowCount(); i++) {
            // 5行目の生成
            FifthTableRow fifthTableRow = (FifthTableRow) aRowGroup.getTableRow(
                    i);
            if (null != fifthTableRow) {
                //setBackColorFifth(fifthTableRow, alarmInfo);
              if ( !alarmInfo.getTableNewestMTroublecFlg().isEmpty() ) {
                setBackColor(fifthTableRow, alarmInfo);
              }
            }
        }
        // IV-V1-2-1 変更終了
        //CW22-7006 SI 追加終了

        // 列の ON 処理
        switch(columnNo) {
            case FIRST_COLUMN:
                // フロア設定
                firstTableRow.setFloor(alarmInfo.getTableNewestFloorNm());
                //v2_2-14 変更開始
                // RE試験中フラグ、M系異常設定
                //secondTableRow.setReState(alarmInfo.getTableNewestResikenFlg()
                //     + alarmInfo.getTableNewestMTroublecFlg());
                secondTableRow.setReState(alarmInfo.getTableNewestMTroublecFlg()
                        + alarmInfo.getTableNewestResikenFlg());

                if (!"".equals(alarmInfo.getTableNewestResikenFlg())) {
                    secondTableRow.getCellStyleAt(0).setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
                }
                if (!"".equals(alarmInfo.getTableNewestMTroublecFlg())) {
                    secondTableRow.getCellStyleAt(0).setForeground(ScreenColorConstants.CHAR_MAIN_TRBL);
                }
                //v2_2-14 変更終了
                break;
            case SECOND_COLUMN:
                // 設備名(共有)､号器設定
                firstTableRow.setEquipAndGoki(alarmInfo.getTableNewestSotNm1()
                        + alarmInfo.getTableNewestGoki());
                // 設備(個別)設定
                secondTableRow.setEquipNm(alarmInfo.getTableNewestSotNm2());
                // 資産管理会社設定
                thirdTableRow.setSisanCom(alarmInfo.getTableNewestSSisnkaiNm());
                // 設備状態設定
                forthTableRow.setEquipState(alarmInfo.getTableNewestSikenFlg()
                        + alarmInfo.getTableNewestSinsetuFlg());
                break;
            default:
                break;
        }
    }


    /**
     * <p>[概 要] セルの非表示処理を実行します。</p>
     * <p>[詳 細] 指定された列の背景色を淡灰色に表示させます。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/2/7 CW22-7006 SI 修正により追加</p>
     * @param aRowGroup 行グループ
     */
    private static void setCellOffBackColor(BilSttnDetailRowGroup aRowGroup) {
        // 行グループリストから1行取得
        BilSttnDetailAlarmInfo alarmInfo = aRowGroup.getAlarmInfo();

        // IV-V1-2-1 変更開始
        // 1行目の生成
        FirstTableRow firstTableRow = (FirstTableRow) aRowGroup.getTableRow(BilSttnDetailRowGroup.FIRST_TABLE_ROW);
        //setBackColor(firstTableRow, alarmInfo);
        if ( !alarmInfo.getTableNewestMTroublecFlg().isEmpty() ) {
          setBackColor(firstTableRow, alarmInfo);
        }

        // 2行目の生成
        SecondTableRow secondTableRow = (SecondTableRow) aRowGroup.getTableRow(BilSttnDetailRowGroup.SECOND_TABLE_ROW);
        //setBackColor(secondTableRow, alarmInfo);
        if ( !alarmInfo.getTableNewestMTroublecFlg().isEmpty() ) {
          setBackColor(secondTableRow, alarmInfo);
        }
        // 3行目の生成
        ThirdTableRow thirdTableRow = (ThirdTableRow) aRowGroup.getTableRow(BilSttnDetailRowGroup.THIRD_TABLE_ROW);
        //setBackColor(thirdTableRow, alarmInfo);
        if ( !alarmInfo.getTableNewestMTroublecFlg().isEmpty() ) {
          setBackColor(thirdTableRow, alarmInfo);
        }

        // 4行目の生成
        FourthTableRow forthTableRow = (FourthTableRow) aRowGroup.getTableRow(BilSttnDetailRowGroup.FORTH_TABLE_ROW);
        //setBackColor(forthTableRow, alarmInfo);
        if ( !alarmInfo.getTableNewestMTroublecFlg().isEmpty() ) {
          setBackColor(forthTableRow, alarmInfo);
        }

        for (int i = 4; i < aRowGroup.getGroupRowCount(); i++) {
            // 5行目の生成
            FifthTableRow fifthTableRow = (FifthTableRow) aRowGroup.getTableRow(
                    i);
            if (null != fifthTableRow) {
                //setBackColorFifth(fifthTableRow, alarmInfo);
              if ( !alarmInfo.getTableNewestMTroublecFlg().isEmpty() ) {
                setBackColor(fifthTableRow, alarmInfo);
              }
        // IV-V1-2-1 変更終了
            }
        }

    }


    /**
     * <p>[概 要] M系異常のセルの色設定処理を行います。</p>
     * <p>[詳 細] M系異常によって、背景色の設定を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/2/7 CW22-7006 SI 修正により追加</p>
     * @param row テーブルの行です
     * @param alarmInfo 警報情報
     */

    private static void setBackColor(BaseTableRow row,
            BilSttnDetailAlarmInfo alarmInfo) {
        BilSttnDetailRowGroup.setCellColorbyM(row, alarmInfo.getTableNewestMTroublecFlg());
        // セル灰色設定処理呼び出し
        // 故障管理ID:0000427 変更開始
        //BilSttnDetailRowGroup.setCellColorGrayOutbyRow(row, BilSttnDetailComAlarmKindInfo.getInstance().isShindanFlg());
        // 診断欄セル灰色設定処理呼び出し
        BilSttnDetailRowGroup.setCellColorGrayOutbyRow(row,
                BilSttnDetailComAlarmKindInfo.getInstance().isShindanFlg(), BilSttnDetailRowGroup.CELL_CHECK);
        //停電欄セル灰色設定処理呼び出し
        BilSttnDetailRowGroup.setCellColorGrayOutbyRow(row,
                BilSttnDetailComAlarmKindInfo.getInstance().isPowerFailureMskFlg(), BilSttnDetailRowGroup.CELL_MASK_POWERFAIL);
        //多発欄セル灰色設定処理呼び出し
        BilSttnDetailRowGroup.setCellColorGrayOutbyRow(row,
                BilSttnDetailComAlarmKindInfo.getInstance().isManyMskFlg(), BilSttnDetailRowGroup.CELL_MASK_MANY);
        //遠試欄セル灰色設定処理呼び出し
        BilSttnDetailRowGroup.setCellColorGrayOutbyRow(row,
                BilSttnDetailComAlarmKindInfo.getInstance().isEnsikenMskFlg(), BilSttnDetailRowGroup.CELL_MASK_REMOTE);
        // 故障管理ID:0000427 変更終了
    }

    /**
     * <p>[概 要] M系異常のセルの色設定処理を行います。</p>
     * <p>[詳 細] M系異常によって、背景色の設定を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/2/7 CW22-7006 SI 修正により追加</p>
     * @param newFifthTableRow テーブルの5行目です
     * @param alarmInfo 警報情報
     */
      // IV-V1-2-1 削除開始
//    private static void setBackColorFifth(FifthTableRow newFifthTableRow,
//            BilSttnDetailAlarmInfo alarmInfo) {
//        // Ｍ系異常の色設定
//        BilSttnDetailRowGroup.setCellColorbyMFifth(newFifthTableRow, alarmInfo.getTableNewestMTroublecFlg());
//        // 故障管理ID:0000427 変更開始
//        //BilSttnDetailRowGroup.setCellColorGrayOutbyRow(newFifthTableRow, GenSttnListComAlarmKindInfo.getInstance().isShindanFlg());
//        //診断欄セル灰色設定処理呼び出し
//        BilSttnDetailRowGroup.setCellColorGrayOutbyRow(newFifthTableRow,
//                BilSttnDetailComAlarmKindInfo.getInstance().isShindanFlg(), BilSttnDetailRowGroup.CELL_CHECK);
//        //停電欄セル灰色設定処理呼び出し
//        BilSttnDetailRowGroup.setCellColorGrayOutbyRow(newFifthTableRow,
//                BilSttnDetailComAlarmKindInfo.getInstance().isPowerFailureMskFlg(), BilSttnDetailRowGroup.CELL_MASK_POWERFAIL);
//        //多発欄セル灰色設定処理呼び出し
//        BilSttnDetailRowGroup.setCellColorGrayOutbyRow(newFifthTableRow,
//                BilSttnDetailComAlarmKindInfo.getInstance().isManyMskFlg(), BilSttnDetailRowGroup.CELL_MASK_MANY);
//        //遠試欄セル灰色設定処理呼び出し
//        BilSttnDetailRowGroup.setCellColorGrayOutbyRow(newFifthTableRow,
//                BilSttnDetailComAlarmKindInfo.getInstance().isEnsikenMskFlg(), BilSttnDetailRowGroup.CELL_MASK_REMOTE);
//        // 故障管理ID:0000427 変更終了
//
//    }
    // IV-V1-2-1 削除終了

}







/*
 * $Log: BilSttnDetailCellOnOff.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
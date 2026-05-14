package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.trblgensttnlist;

import java.util.List;
//v2_2-14 追加開始
// IV-V1-2-1 変更行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRow;
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.GenSttnListComAlarmKindInfo;
//v2_2-14 追加終了
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.constants.GenSttnRowGroupConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.trblgensttnlist.TrblGenSttnListRowGroup.FirstTableRow;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.trblgensttnlist.TrblGenSttnListRowGroup.FourthTableRow;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.trblgensttnlist.TrblGenSttnListRowGroup.SecondTableRow;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.trblgensttnlist.TrblGenSttnListRowGroup.ThirdTableRow;
//v2_2-14 追加行
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.trblgensttnlist.TrblGenSttnListRowGroup.FifthTableRow;
// CWK2-0185SI4 追加開始
import jp.co.ntt_f.ops.common.constants.MainDuringTrblFlagConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ReSikenFlgConstants;
// CWK2-0185SI4 追加終了
// CWK2-0091 MA 追加開始
import jp.co.ntt_f.ops.common.constants.SikenFlgConstants;
import jp.co.ntt_f.ops.common.constants.SinsetuFlgConstants;
// CWK2-0091 MA 追加終了

/**
 * <p>[概 要] 故障発生状況一覧機能で使用するセルの表示、非表示処理を提供します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/03/27 CWK2-0022 SP  対応。
 *            2006/04/20 CWK2-0185 SI4 対応。
 *            2006/10/12 CWK2-0091 MA  対応。
 *            2006/12/22 v2_2-14 変更
 *            2007/02/06 CW22-7006SI バグ修正</p>
 *            2007/09/19 v3_1-20  変更
 *            2008/03/12 CW31-0356SI 修正
 *            2026/04/13 IV-V1-2-3 変更。</p>
 * <p>Copyright(c) 2005,2027 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 武藤 達彦
 * @author 2006/03/27 原口 雅則 CWK2-0022 SP  バグ修正
 * @author 2006/04/20 梶村 健太 CWK2-0185 SI4 バグ修正
 * @author 2006/10/12 原口 雅則 CWK2-0091 MA  バグ修正
 * @author 2006/12/22 李 可 v2_2-14 変更
 * @author 2007/02/06 李 可 CW22-7006SI バグ修正
 * @author 2007/09/19 方 頴慧 v3_1-20 変更
 * @author 2008/03/12 方 頴慧 CW31-0356SI 修正
 * @author 2026/04/13 金 スヒョン IV-V1-2-3 変更
 */
final class TrblGenSttnListCellOnOff {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TrblGenSttnListCellOnOff.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 1行目のRowクラスです。
     */
    // CWK2-0022 SP 修正行
    //private static FirstTableRow firstTableRow = null;

    /**
     * 2行目のRowクラスです。
     */
    // CWK2-0022 SP 修正行
    //private static SecondTableRow secondTableRow = null;

    /**
     * 3行目のRowクラスです。
     */
    // CWK2-0022 SP 修正行
    //private static ThirdTableRow thirdTableRow = null;

    /**
     * 4行目のRowクラスです。
     */
    // CWK2-0022 SP 修正行
    //private static FourthTableRow forthTableRow = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private TrblGenSttnListCellOnOff () {
    }

    /**
     * <p>[概 要] セルの表示、非表示処理を実行します。</p>
     * <p>[詳 細] 1つ上の行と同じ情報の場合は非表示、違う場合は表示させます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowGroupList 発生状況一覧機能で使用する行グループリスト
     */
    static void setCellOnOff(List rowGroupList) {

        int rowGroupListCount = rowGroupList.size();
        for (int i = 0; i < rowGroupListCount; i++) {

            // 行グループリストから1行取得
            TrblGenSttnListRowGroup rowGroup = (TrblGenSttnListRowGroup) rowGroupList.get(i);
            // 行グループリストから前の行取得
            TrblGenSttnListRowGroup beforeRowGroup = null;
            if (i != 0) {
                beforeRowGroup = (TrblGenSttnListRowGroup) rowGroupList.get(i - 1);
            }

            // 行グループの警報情報取得
            TrblGenSttnListAlarmInfo alarmInfo = (TrblGenSttnListAlarmInfo) rowGroup.getAlarmInfo();

            // CWK2-0022 SP 削除開始
            //// 1行目の生成
            //firstTableRow = (FirstTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.FIRST_TABLE_ROW);
            //// 2行目の生成
            //secondTableRow = (SecondTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.SECOND_TABLE_ROW);
            //// 3行目の生成
            //thirdTableRow = (ThirdTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.THIRD_TABLE_ROW);
            //// 4行目の生成
            //forthTableRow = (FourthTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.FORTH_TABLE_ROW);
            // CWK2-0022 SP 削除終了

            // 上の行がなかった場合
            if (beforeRowGroup == null) {

                // セルの表示設定
                // CWK2-0022 SP 修正行
                //setAreaCellOn(alarmInfo);
                setAreaCellOn(alarmInfo, rowGroup);
                setBillCellOn(alarmInfo, rowGroup);
                setEquipCellOn(alarmInfo, rowGroup);

                continue;
            }

            // エリア、県域、サービスセンタ列の表示・非表示
            // サービスセンタCDが一致した場合
            if (rowGroup.getAlarmInfo().getScCd() == beforeRowGroup.getAlarmInfo().getScCd()) {

                // セルの非表示設定
                // CWK2-0022 SP 修正行
                //setAreaCellOff();
                //CW22-7006SI 削除行
                //setAreaCellOff(rowGroup);
                setAreaCellOff(alarmInfo, rowGroup);
            } else {

                // セルの表示設定
                // CWK2-0022 SP 修正行
                //setAreaCellOn(alarmInfo);
                setAreaCellOn(alarmInfo, rowGroup);
            }

            // ビル、フロア、RE状態列の表示・非表示

            // CWK2-0185SI4 修正開始
            //// ビルIDとフロアCDが一致した場合
            //if (rowGroup.getAlarmInfo().getBillId().equals(beforeRowGroup.getAlarmInfo().getBillId())
            //        && rowGroup.getAlarmInfo().getFloorCd() == beforeRowGroup.getAlarmInfo().getFloorCd()) {

            // ビルID、フロアCD、最新RE試験中フラグ、最新M系異常中フラグが一致した場合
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
            //if (rowGroup.getAlarmInfo().getBillId().equals(beforeRowGroup.getAlarmInfo().getBillId())
            //        && rowGroup.getAlarmInfo().getFloorCd() == beforeRowGroup.getAlarmInfo().getFloorCd()
            //        && newestResikenFlg == beforeNewestResikenFlg
            //        && newestMTroublecFlg == beforeNewestMTroublecFlg) {
            if (rowGroup.getAlarmInfo().getBillId().equals(beforeRowGroup.getAlarmInfo().getBillId())
                    && rowGroup.getAlarmInfo().getFloorCd() == beforeRowGroup.getAlarmInfo().getFloorCd()
                    && rowGroup.getAlarmInfo().getTableNewestResikenFlg().equals(
                            beforeRowGroup.getAlarmInfo().getTableNewestResikenFlg())
                    && rowGroup.getAlarmInfo().getTableNewestMTroublecFlg().equals(
                            beforeRowGroup.getAlarmInfo().getTableNewestMTroublecFlg())) {
            // CWK2-0091 MA 修正終了
            // CWK2-0185SI4 修正終了

                // セルの非表示設定
                setBillCellOff(rowGroup);
            } else {

                // セルの表示設定
                setBillCellOn(alarmInfo, rowGroup);
            }

            // 設備(共通)・号器、設備(個別)、資産管理会社、設備状態列の消去

            // CWK2-0091 MA 修正開始
            //// 監視装置IDが一致した場合
            //if (rowGroup.getAlarmInfo().getSotiId().equals(beforeRowGroup.getAlarmInfo().getSotiId())) {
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
            if (rowGroup.getAlarmInfo().getSotiId().equals(beforeRowGroup.getAlarmInfo().getSotiId())
                    && rowGroup.getAlarmInfo().getNewestGoki() == beforeRowGroup.getAlarmInfo().getNewestGoki()
                    && rowGroup.getAlarmInfo().getSSisnkaiCd() == beforeRowGroup.getAlarmInfo().getSSisnkaiCd()
                    && rowGroup.getAlarmInfo().getTableNewestSikenFlg().equals(
                            beforeRowGroup.getAlarmInfo().getTableNewestSikenFlg())
                    && rowGroup.getAlarmInfo().getTableNewestSinsetuFlg().equals(
                            beforeRowGroup.getAlarmInfo().getTableNewestSinsetuFlg())) {
            // CWK2-0091 MA 修正終了

                // セルの非表示設定
                setEquipCellOff(rowGroup);
            } else {

                // セルの表示設定
                setEquipCellOn(alarmInfo, rowGroup);
            }
        }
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
        TrblGenSttnListRowGroup beforeRowGroup = null;
        // 挿入行が一番上でない場合
        if (rowGroupindex > 0) {
            beforeRowGroup = (TrblGenSttnListRowGroup) rowGroupList.get(rowGroupindex - 1);
        }

        // 追加した行グループ取得
        TrblGenSttnListRowGroup rowGroup = (TrblGenSttnListRowGroup) rowGroupList.get(rowGroupindex);

        // 追加した下の行グループ取得
        TrblGenSttnListRowGroup afterRowGroup = null;
        // 挿入行が最後でない場合
        if (rowGroupindex != rowGroupList.size() - 1) {
            afterRowGroup = (TrblGenSttnListRowGroup) rowGroupList.get(rowGroupindex + 1);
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
     * <p>[概 要] 行グループの削除処理をした場合の表示、非表示処理を実行します。</p>
     * <p>[詳 細] 1つ上の行と同じ情報の場合は非表示、違う場合は表示させます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowGroupList 発生状況一覧機能で使用する行グループリスト
     * @param rowGroupindex 削除した行のインデックス
     * @return 行グループリスト
     */
    static List setDeleteRowGroupCellOnOff(List rowGroupList, int rowGroupindex) {

        // 削除した上の行グループ取得
        TrblGenSttnListRowGroup beforeRowGroup = null;
        // 削除行が一行目でな場合
        if (rowGroupindex != 0) {
            beforeRowGroup = (TrblGenSttnListRowGroup) rowGroupList.get(rowGroupindex - 1);
        }

        // 削除した下の行グループ取得
        TrblGenSttnListRowGroup afterRowGroup = null;
        // 削除行が最後でない場合
        if (rowGroupindex < rowGroupList.size()) {
            afterRowGroup = (TrblGenSttnListRowGroup) rowGroupList.get(rowGroupindex);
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
    private static void dispRowGroup(TrblGenSttnListRowGroup rowGroup) {

        // CWK2-0022 SP 削除開始
        //// 1行目の生成
        //firstTableRow = (FirstTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.FIRST_TABLE_ROW);
        //// 2行目の生成
        //secondTableRow = (SecondTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.SECOND_TABLE_ROW);
        //// 3行目の生成
        //thirdTableRow = (ThirdTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.THIRD_TABLE_ROW);
        //// 4行目の生成
        //forthTableRow = (FourthTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.FORTH_TABLE_ROW);
        // CWK2-0022 SP 削除終了

        // 警報情報取得
        TrblGenSttnListAlarmInfo alarmInfo = (TrblGenSttnListAlarmInfo) rowGroup.getAlarmInfo();

        // エリアセルの表示設定
        // CWK2-0022 SP 修正行
        //setAreaCellOn(alarmInfo);
        setAreaCellOn(alarmInfo, rowGroup);
        // ビルセルの表示設定
        setBillCellOn(alarmInfo, rowGroup);
        // 設備セルの表示設定
        setEquipCellOn(alarmInfo, rowGroup);
    }

    /**
     * <p>[概 要] 行の比較をして表示・非表示の判断をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param mainRowGroup 比較元の行グループ
     * @param subRowGroup 比較先の行グループ
     */
    private static void compareRowGroup(TrblGenSttnListRowGroup mainRowGroup,
                                           TrblGenSttnListRowGroup subRowGroup) {

        // 比較元の警報情報取得
        TrblGenSttnListAlarmInfo mainAlarmInfo = (TrblGenSttnListAlarmInfo) mainRowGroup.getAlarmInfo();
        // 比較先の警報情報取得
        TrblGenSttnListAlarmInfo subAlarmInfo = (TrblGenSttnListAlarmInfo) subRowGroup.getAlarmInfo();

        // CWK2-0022 SP 削除開始
        //// 1行目の生成
        //firstTableRow = (FirstTableRow) mainRowGroup.getTableRow(GenSttnRowGroupConstants.FIRST_TABLE_ROW);
        //// 2行目の生成
        //secondTableRow = (SecondTableRow) mainRowGroup.getTableRow(GenSttnRowGroupConstants.SECOND_TABLE_ROW);
        //// 3行目の生成
        //thirdTableRow = (ThirdTableRow) mainRowGroup.getTableRow(GenSttnRowGroupConstants.THIRD_TABLE_ROW);
        //// 4行目の生成
        //forthTableRow = (FourthTableRow) mainRowGroup.getTableRow(GenSttnRowGroupConstants.FORTH_TABLE_ROW);
        // CWK2-0022 SP 削除終了

        // サービスセンタCDが一致した場合
        if (mainAlarmInfo.getScCd() == subAlarmInfo.getScCd()) {

            // セルの非表示設定
            // CWK2-0022 SP 修正行
            //setAreaCellOff();
            //CW22-7006SI 削除行
            //setAreaCellOff(mainRowGroup);
            setAreaCellOff(mainAlarmInfo, mainRowGroup);
        } else {

            // セルの表示設定
            // CWK2-0022 SP 修正行
            //setAreaCellOn(mainAlarmInfo);
            setAreaCellOn(mainAlarmInfo, mainRowGroup);
        }

        // CWK2-0185SI4 修正開始
        //// ビルIDとフロアCDが一致した場合
        //if (mainAlarmInfo.getBillId().equals(subAlarmInfo.getBillId())
        //        && mainAlarmInfo.getFloorCd() == subAlarmInfo.getFloorCd()) {

        // ビルID、フロアCD、最新RE試験中、最新M系異常中フラグが一致した場合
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
        //if (mainAlarmInfo.getBillId().equals(subAlarmInfo.getBillId())
        //        && mainAlarmInfo.getFloorCd() == subAlarmInfo.getFloorCd()
        //        && mainNewestResikenFlg == subNewestResikenFlg
        //        && mainNewestMTroublecFlg == subNewestMTroublecFlg) {
        if (mainAlarmInfo.getBillId().equals(subAlarmInfo.getBillId())
                && mainAlarmInfo.getFloorCd() == subAlarmInfo.getFloorCd()
                && mainAlarmInfo.getTableNewestResikenFlg().equals(
                        subAlarmInfo.getTableNewestResikenFlg())
                && mainAlarmInfo.getTableNewestMTroublecFlg().equals(
                        subAlarmInfo.getTableNewestMTroublecFlg())) {
        // CWK2-0091 MA 修正終了
        // CWK2-0185SI4 修正終了

            // セルの非表示設定
            setBillCellOff(mainRowGroup);
        } else {

            // セルの表示設定
            setBillCellOn(mainAlarmInfo, mainRowGroup);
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

            // セルの非表示設定
            setEquipCellOff(mainRowGroup);
        } else {

            // セルの表示設定
            setEquipCellOn(mainAlarmInfo, mainRowGroup);
        }
    }

    /**
     * <p>[概 要] エリアのセルを表示状態に設定します。</p>
     * <p>[詳 細] エリア、県域、サービスセンタを表示状態にします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarmInfo 警報情報
     * @param rowGroup 行グループ
     */
    // CWK2-0022 SP 修正開始
    //private static void setAreaCellOn(TrblGenSttnListAlarmInfo alarmInfo) {
    private static void setAreaCellOn(TrblGenSttnListAlarmInfo alarmInfo,
            TrblGenSttnListRowGroup rowGroup) {
    // CWK2-0022 SP 修正終了

        // CWK2-0022 SP 追加開始
        // 1行目の生成
        FirstTableRow firstTableRow = (FirstTableRow) rowGroup.getTableRow(
                GenSttnRowGroupConstants.FIRST_TABLE_ROW);
        // 2行目の生成
        SecondTableRow secondTableRow = (SecondTableRow) rowGroup.getTableRow(
                GenSttnRowGroupConstants.SECOND_TABLE_ROW);
        //v3_1-20 変更開始
        // 3行目の生成
        //ThirdTableRow thirdTableRow = (ThirdTableRow) rowGroup.getTableRow(
        //        GenSttnRowGroupConstants.THIRD_TABLE_ROW);
        // CWK2-0022 SP 追加終了
        // エリア設定
        //firstTableRow.setArea(alarmInfo.getTableSitenNm());
        // 県域設定
        //secondTableRow.setKeniki(alarmInfo.getTableEigyoNm());
        // サービスセンタ設定
        //thirdTableRow.setSc(alarmInfo.getTableScNm());
        // CW31-0356 修正開始
        //県域設定
        //firstTableRow.setKeniki(alarmInfo.getTableSitenNm());
        firstTableRow.setKeniki(alarmInfo.getTableEigyoNm());
        // CW31-0356 修正終了
        // サービスセンタ設定
        secondTableRow.setSc(alarmInfo.getTableScNm());
        //v3_1-20 変更終了
    }

    /**
     * <p>[概 要] エリアのセルを非表示状態に設定します。</p>
     * <p>[詳 細] エリア、県域、サービスセンタを非表示状態にします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarmInfo 警報情報
     * @param rowGroup 行グループ
     */
    // CWK2-0022 SP 修正開始
    //private static void setAreaCellOff() {
    //CW22-7006SI 修正開始
    //private static void setAreaCellOff(TrblGenSttnListRowGroup rowGroup) {
    private static void setAreaCellOff(TrblGenSttnListAlarmInfo alarmInfo, 
            TrblGenSttnListRowGroup rowGroup) {
    //CW22-7006SI 修正終了
    // CWK2-0022 SP 修正終了

        // CWK2-0022 SP 追加開始
        // 1行目の生成
        FirstTableRow firstTableRow = (FirstTableRow) rowGroup.getTableRow(
                GenSttnRowGroupConstants.FIRST_TABLE_ROW);
        //CW22-7006SI 追加行
        setBackColor(firstTableRow, alarmInfo);
        // 2行目の生成
        SecondTableRow secondTableRow = (SecondTableRow) rowGroup.getTableRow(
                GenSttnRowGroupConstants.SECOND_TABLE_ROW);
        //CW22-7006SI 追加行
        setBackColor(secondTableRow, alarmInfo);
        // 3行目の生成
        ThirdTableRow thirdTableRow = (ThirdTableRow) rowGroup.getTableRow(
                GenSttnRowGroupConstants.THIRD_TABLE_ROW);
        //CW22-7006SI 追加行
        setBackColor(thirdTableRow, alarmInfo);
        // CWK2-0022 SP 追加終了

        //CW22-7006SI 追加開始
        // 4行目の生成
        FourthTableRow fourthTableRow = (FourthTableRow) rowGroup.getTableRow(
                GenSttnRowGroupConstants.FORTH_TABLE_ROW);
        setBackColor(fourthTableRow, alarmInfo);
        for (int i = 4; i < rowGroup.getGroupRowCount() ; i++){
            // 5行目の生成
            FifthTableRow fifthTableRow = (FifthTableRow) rowGroup.getTableRow(
                    i);
            if(null != fifthTableRow){
                setBackColorFifth(fifthTableRow, alarmInfo);
            }
        }
        //CW22-7006SI 追加終了
        //v3_1-20 変更開始
        // エリア消去
        //firstTableRow.setAreaErase();
        // 県域消去
        //secondTableRow.setKenikiErase();
        // サービスセンタ消去
        //thirdTableRow.setScErase();
        // 県域消去
        firstTableRow.setKenikiErase();
        // サービスセンタ消去
        secondTableRow.setScErase();
        //v3_1-20 変更終了
    }

    /**
     * <p>[概 要] ビルのセルを表示状態に設定します。</p>
     * <p>[詳 細] ビル、フロア、RE状態を表示状態にします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarmInfo 警報情報
     * @param rowGroup 行グループ
     */
    private static void setBillCellOn(TrblGenSttnListAlarmInfo alarmInfo,
                                         TrblGenSttnListRowGroup rowGroup) {

        // セルの表示・非表示フラグ
        rowGroup.setCellBillFlag(true);

        // CWK2-0022 SP 追加開始
        // 1行目の生成
        FirstTableRow firstTableRow = (FirstTableRow) rowGroup.getTableRow(
                GenSttnRowGroupConstants.FIRST_TABLE_ROW);
        //v2_2-14 追加行
        setBackColor(firstTableRow, alarmInfo);
        // 2行目の生成
        SecondTableRow secondTableRow = (SecondTableRow) rowGroup.getTableRow(
                GenSttnRowGroupConstants.SECOND_TABLE_ROW);
        //v2_2-14 追加行
        setBackColor(secondTableRow, alarmInfo);
        // 3行目の生成
        ThirdTableRow thirdTableRow = (ThirdTableRow) rowGroup.getTableRow(
                GenSttnRowGroupConstants.THIRD_TABLE_ROW);
        //v2_2-14 追加行
        setBackColor(thirdTableRow, alarmInfo);
        // CWK2-0022 SP 追加終了

        //v2_2-14 追加開始
        // 4行目の生成
        FourthTableRow fourthTableRow = (FourthTableRow) rowGroup.getTableRow(
                GenSttnRowGroupConstants.FORTH_TABLE_ROW);
        setBackColor(fourthTableRow, alarmInfo);
        for (int i = 4; i < rowGroup.getGroupRowCount() ; i++){
            // 5行目の生成
            FifthTableRow fifthTableRow = (FifthTableRow) rowGroup.getTableRow(
                    i);
            if(null != fifthTableRow){
                setBackColorFifth(fifthTableRow, alarmInfo);
            }
        }
        //v2_2-14 追加終了

        // ビル設定
        firstTableRow.setBill(alarmInfo.getTableBillRk() + alarmInfo.getTableBillNm());
        // フロア設定
        secondTableRow.setFloor(alarmInfo.getTableNewestFloorNm());
        // RE試験中フラグ、M系異常設定
        //v2_2-14 変更開始
        // M系異常を左詰に設定する
        //thirdTableRow.setReState(alarmInfo.getTableNewestResikenFlg()
        //                       + alarmInfo.getTableNewestMTroublecFlg());
        thirdTableRow.setReState(alarmInfo.getTableNewestMTroublecFlg()
                + alarmInfo.getTableNewestResikenFlg());
        if (!"".equals(alarmInfo.getTableNewestResikenFlg())){
            thirdTableRow.getCellStyleAt(1).setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
        }
        if (!"".equals(alarmInfo.getTableNewestMTroublecFlg())) {
            thirdTableRow.getCellStyleAt(1).setForeground(ScreenColorConstants.CHAR_MAIN_TRBL);
        }
        //v2_2-14 変更終了
    }

    /**
     * <p>[概 要] M系異常のセルの色設定処理を行います。</p>
     * <p>[詳 細] M系異常によって、背景色の設定を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-14 追加</p>
     * @param newFifthTableRow テーブルの5行目です
     * @param alarmInfo 警報情報
     */
    private static void setBackColorFifth(FifthTableRow newFifthTableRow,
            TrblGenSttnListAlarmInfo alarmInfo) {
        // Ｍ系異常の色設定
        TrblGenSttnListRowGroup.setCellColorbyMFifth(newFifthTableRow, alarmInfo.getTableNewestMTroublecFlg());
        //v3_1-20 変更開始
        // セル灰色設定処理呼び出し
        //TrblGenSttnListRowGroup.setCellColorGrayOutbyRow(newFifthTableRow, GenSttnListComAlarmKindInfo.getInstance().isShindanFlg());
        //診断欄セル灰色設定処理呼び出し
        TrblGenSttnListRowGroup.setCellColorGrayOutbyRow(newFifthTableRow,
                GenSttnListComAlarmKindInfo.getInstance().isShindanFlg(), TrblGenSttnListRowGroup.CELL_CHECK);
        //入局欄セル灰色設定処理呼び出し
        TrblGenSttnListRowGroup.setCellColorGrayOutbyRow(newFifthTableRow,
                GenSttnListComAlarmKindInfo.getInstance().isReTestingFlg(), TrblGenSttnListRowGroup.CELL_ONSTAT);
        //RE試験欄セル灰色設定処理呼び出し
        TrblGenSttnListRowGroup.setCellColorGrayOutbyRow(newFifthTableRow,
                GenSttnListComAlarmKindInfo.getInstance().isReTestingFlg(), TrblGenSttnListRowGroup.CELL_RE_TEST);
        //装置試験欄セル灰色設定処理呼び出し
        TrblGenSttnListRowGroup.setCellColorGrayOutbyRow(newFifthTableRow,
                GenSttnListComAlarmKindInfo.getInstance().isSikenFlg(), TrblGenSttnListRowGroup.CELL_SOTI_TEST);
        //マスク（停電）欄セル灰色設定処理呼び出し
        TrblGenSttnListRowGroup.setCellColorGrayOutbyRow(newFifthTableRow,
                GenSttnListComAlarmKindInfo.getInstance().isPowerFailureMskFlg(), TrblGenSttnListRowGroup.CELL_MASK_POWERFAIL);
        //マスク（多発）欄セル灰色設定処理呼び出し
        TrblGenSttnListRowGroup.setCellColorGrayOutbyRow(newFifthTableRow,
                GenSttnListComAlarmKindInfo.getInstance().isManyMskFlg(), TrblGenSttnListRowGroup.CELL_MASK_MANY);
        //マスク（遠試）欄セル灰色設定処理呼び出し
        TrblGenSttnListRowGroup.setCellColorGrayOutbyRow(newFifthTableRow,
                GenSttnListComAlarmKindInfo.getInstance().isEnsikenMskFlg(), TrblGenSttnListRowGroup.CELL_MASK_REMOTE);
        //v3_1-20 変更終了

    }

    /**
     * <p>[概 要] M系異常のセルの色設定処理を行います。</p>
     * <p>[詳 細] M系異常によって、背景色の設定を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-14 追加</p>
     * @param row テーブルの行です
     * @param alarmInfo 警報情報
     */
    private static void setBackColor(BaseTableRow row,
            TrblGenSttnListAlarmInfo alarmInfo) {
        // Ｍ系異常の色設定
        TrblGenSttnListRowGroup.setCellColorbyM(row, alarmInfo.getTableNewestMTroublecFlg());
        //v3_1-20 変更開始
        // セル灰色設定処理呼び出し
        //TrblGenSttnListRowGroup.setCellColorGrayOutbyRow(row, GenSttnListComAlarmKindInfo.getInstance().isShindanFlg());
        //診断欄セル灰色設定処理呼び出し
        TrblGenSttnListRowGroup.setCellColorGrayOutbyRow(row,
                GenSttnListComAlarmKindInfo.getInstance().isShindanFlg(), TrblGenSttnListRowGroup.CELL_CHECK);
        //入局欄セル灰色設定処理呼び出し
        TrblGenSttnListRowGroup.setCellColorGrayOutbyRow(row,
                GenSttnListComAlarmKindInfo.getInstance().isReTestingFlg(), TrblGenSttnListRowGroup.CELL_ONSTAT);
        //RE欄セル灰色設定処理呼び出し
        TrblGenSttnListRowGroup.setCellColorGrayOutbyRow(row,
                GenSttnListComAlarmKindInfo.getInstance().isReTestingFlg(), TrblGenSttnListRowGroup.CELL_RE_TEST);
        //装置欄セル灰色設定処理呼び出し
        TrblGenSttnListRowGroup.setCellColorGrayOutbyRow(row,
                GenSttnListComAlarmKindInfo.getInstance().isSikenFlg(), TrblGenSttnListRowGroup.CELL_SOTI_TEST);
        //停電欄セル灰色設定処理呼び出し
        TrblGenSttnListRowGroup.setCellColorGrayOutbyRow(row,
                GenSttnListComAlarmKindInfo.getInstance().isPowerFailureMskFlg(), TrblGenSttnListRowGroup.CELL_MASK_POWERFAIL);
        //多発欄セル灰色設定処理呼び出し
        TrblGenSttnListRowGroup.setCellColorGrayOutbyRow(row,
                GenSttnListComAlarmKindInfo.getInstance().isManyMskFlg(), TrblGenSttnListRowGroup.CELL_MASK_MANY);
        //遠試欄セル灰色設定処理呼び出し
        TrblGenSttnListRowGroup.setCellColorGrayOutbyRow(row,
                GenSttnListComAlarmKindInfo.getInstance().isEnsikenMskFlg(), TrblGenSttnListRowGroup.CELL_MASK_REMOTE);
        //v3_1-20 変更終了
    }

    /**
     * <p>[概 要] ビルのセルを非表示状態に設定します。</p>
     * <p>[詳 細] ビル、フロア、RE状態を非表示状態にします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowGroup 行グループ
     */
    private static void setBillCellOff(TrblGenSttnListRowGroup rowGroup) {

        // セルの表示・非表示フラグ
        rowGroup.setCellBillFlag(false);

        // CWK2-0022 SP 追加開始
        // 1行目の生成
        FirstTableRow firstTableRow = (FirstTableRow) rowGroup.getTableRow(
                GenSttnRowGroupConstants.FIRST_TABLE_ROW);
        // 2行目の生成
        SecondTableRow secondTableRow = (SecondTableRow) rowGroup.getTableRow(
                GenSttnRowGroupConstants.SECOND_TABLE_ROW);
        // 3行目の生成
        ThirdTableRow thirdTableRow = (ThirdTableRow) rowGroup.getTableRow(
                GenSttnRowGroupConstants.THIRD_TABLE_ROW);
        // CWK2-0022 SP 追加終了

        // ビル消去
        firstTableRow.setBillErase();
        // フロア消去
        secondTableRow.setFloorErase();
        // RE状態消去
        thirdTableRow.setReStateErase();
        // IV-V1-2-3 追加開始
        // 特異情報セルを消去
        firstTableRow.setBillTokuiErase();
    }

    /**
     * <p>[概 要] 設備のセルを表示状態に設定します。</p>
     * <p>[詳 細] 設備(共有)・号器、設備(個別)、資産管理会社、設備状態を表示状態にします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarmInfo 警報情報
     * @param rowGroup 行グループ
     */
    private static void setEquipCellOn(TrblGenSttnListAlarmInfo alarmInfo,
                                          TrblGenSttnListRowGroup rowGroup) {

        // セルの表示・非表示フラグ
        rowGroup.setCellEquipFlag(true);

        // CWK2-0022 SP 追加開始
        // 1行目の生成
        FirstTableRow firstTableRow = (FirstTableRow) rowGroup.getTableRow(
                GenSttnRowGroupConstants.FIRST_TABLE_ROW);
        // 2行目の生成
        SecondTableRow secondTableRow = (SecondTableRow) rowGroup.getTableRow(
                GenSttnRowGroupConstants.SECOND_TABLE_ROW);
        // 3行目の生成
        ThirdTableRow thirdTableRow = (ThirdTableRow) rowGroup.getTableRow(
                GenSttnRowGroupConstants.THIRD_TABLE_ROW);
        // 4行目の生成
        FourthTableRow forthTableRow = (FourthTableRow) rowGroup.getTableRow(
                GenSttnRowGroupConstants.FORTH_TABLE_ROW);
        // CWK2-0022 SP 追加終了

        // 設備名(共有)､号器設定
        firstTableRow.setEquipAndGoki(alarmInfo.getTableNewestSotNm1()
                                    + alarmInfo.getTableNewestGoki());
        // 設備(個別)設定
        secondTableRow.setEquipNm(alarmInfo.getTableNewestSotNm2());
        // 設備資産管理会社設定
        thirdTableRow.setSisanCom(alarmInfo.getNewestSSisnkaiNm());
        // 設備状態設定
        forthTableRow.setEquipState(alarmInfo.getTableNewestSikenFlg()
                                  + alarmInfo.getTableNewestSinsetuFlg());
    }

    /**
     * <p>[概 要] 設備のセルを非表示状態に設定します。</p>
     * <p>[詳 細] 設備(共有)・号器、設備(個別)、資産管理会社、設備状態を非表示状態にします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowGroup 行グループ
     */
    private static void setEquipCellOff(TrblGenSttnListRowGroup rowGroup) {

        // セルの表示・非表示フラグ
        rowGroup.setCellEquipFlag(false);

        // CWK2-0022 SP 追加開始
        // 1行目の生成
        FirstTableRow firstTableRow = (FirstTableRow) rowGroup.getTableRow(
                GenSttnRowGroupConstants.FIRST_TABLE_ROW);
        // 2行目の生成
        SecondTableRow secondTableRow = (SecondTableRow) rowGroup.getTableRow(
                GenSttnRowGroupConstants.SECOND_TABLE_ROW);
        // 3行目の生成
        ThirdTableRow thirdTableRow = (ThirdTableRow) rowGroup.getTableRow(
                GenSttnRowGroupConstants.THIRD_TABLE_ROW);
        // 4行目の生成
        FourthTableRow forthTableRow = (FourthTableRow) rowGroup.getTableRow(
                GenSttnRowGroupConstants.FORTH_TABLE_ROW);
        // CWK2-0022 SP 追加終了

        // 設備(共通)・号器消去
        firstTableRow.setEquipAndGokiErase();
        // 設備(個別)消去
        secondTableRow.setEquipNmErase();
        // 設備資産管理会社消去
        thirdTableRow.setSisanComErase();
        // 設備状態消去
        forthTableRow.setEquipStateErase();
    }
}

/*
 * $Log: TrblGenSttnListCellOnOff.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
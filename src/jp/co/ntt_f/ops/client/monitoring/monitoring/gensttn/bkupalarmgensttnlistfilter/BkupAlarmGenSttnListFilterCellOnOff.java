package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bkupalarmgensttnlistfilter;

import java.util.List;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bkupalarmgensttnlistfilter.BkupAlarmGenSttnListFilterRowGroup.FirstTableRow;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bkupalarmgensttnlistfilter.BkupAlarmGenSttnListFilterRowGroup.SecondTableRow;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bkupalarmgensttnlistfilter.BkupAlarmGenSttnListFilterRowGroup.ThirdTableRow;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.constants.GenSttnRowGroupConstants;

/**
 * <p>[概 要] B系警報発生状況一覧（フィルタ）機能で使用するセルの表示、非表示処理を提供します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JDK21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/03/28 CWK2-0059 SP 対応。
 *            2006/10/12 CWK2-0091 MA 対応。
 *            2026/03/16 IV-V1-2-3 変更。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 梶村 健太
 * @author 2006/03/28 橋本 浩一 CWK2-0059 SP バグ修正
 * @author 2006/10/12 原口 雅則 CWK2-0091 MA バグ修正
 * @author 2026/03/16 申 晙燮 IV-V1-2-3 変更
 */
final class BkupAlarmGenSttnListFilterCellOnOff {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BkupAlarmGenSttnListFilterCellOnOff.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    // CWK2-0059 SP 削除開始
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
    // CWK2-0059 SP 削除終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private BkupAlarmGenSttnListFilterCellOnOff () {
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
            BkupAlarmGenSttnListFilterRowGroup rowGroup = (BkupAlarmGenSttnListFilterRowGroup) rowGroupList.get(i);
            // 行グループリストから前の行取得
            BkupAlarmGenSttnListFilterRowGroup beforeRowGroup = null;
            if (i != 0) {

                int beforeCnt = i - 1;
                // 行グループリストから前の行取得
                for (;;) {

                    beforeRowGroup = (BkupAlarmGenSttnListFilterRowGroup) rowGroupList.get(beforeCnt);
                    // 上の行がフィルタで表示設定になっていた場合
                    if (!beforeRowGroup.getRowGroupFilterFlg()) {
                        break;
                    }

                    beforeCnt--;
                    // 1行目に来た場合
                    if (beforeCnt < 0) {
                        beforeRowGroup = null;
                        break;
                    }
                }
            }

            // 行グループの警報情報取得
            BkupAlarmGenSttnListFilterAlarmInfo alarmInfo
                = (BkupAlarmGenSttnListFilterAlarmInfo) rowGroup.getAlarmInfo();

            // CWK2-0059 SP 削除開始
            // // 1行目の生成
            // firstTableRow = (FirstTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.FIRST_TABLE_ROW);
            // // 2行目の生成
            // secondTableRow = (SecondTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.SECOND_TABLE_ROW);
            // // 3行目の生成
            // thirdTableRow = (ThirdTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.THIRD_TABLE_ROW);
            // CWK2-0059 SP 削除終了

            // 上の行が無かった場合
            if (beforeRowGroup == null) {

                // セルの表示設定
                // CWK2-0059 SP 修正行
                // setAreaCellOn(alarmInfo);
                setAreaCellOn(alarmInfo, rowGroup);
                setBillCellOn(alarmInfo, rowGroup);
                setEquipCellOn(alarmInfo, rowGroup);

                continue;
            }

            // エリア、県域、サービスセンタ列の表示・非表示
            // サービスセンタCDが一致した場合
            if (rowGroup.getAlarmInfo().getScCd() == beforeRowGroup.getAlarmInfo().getScCd()) {

                // セルの非表示設定
                // CWK2-0059 SP 修正行
                // setAreaCellOff();
                setAreaCellOff(rowGroup);
            } else {

                // セルの表示設定
                // CWK2-0059 SP 修正行
                // setAreaCellOn(alarmInfo);
                setAreaCellOn(alarmInfo, rowGroup);
            }

            // ビル、フロア列の表示・非表示
            // ビルIDとフロアCDが一致した場合
            if (rowGroup.getAlarmInfo().getBillId().equals(beforeRowGroup.getAlarmInfo().getBillId())
                    && rowGroup.getAlarmInfo().getFloorCd() == beforeRowGroup.getAlarmInfo().getFloorCd()) {

                // セルの非表示設定
                setBillCellOff(rowGroup);
            } else {

                // セルの表示設定
                setBillCellOn(alarmInfo, rowGroup);
            }

            // 設備(共通)・号器、設備(個別)、資産管理会社列の消去
            // CWK2-0091 MA 修正開始
            //// 監視装置IDが一致した場合
            //if (rowGroup.getAlarmInfo().getSotiId().equals(beforeRowGroup.getAlarmInfo().getSotiId())) {
            // 監視装置ID、号器、資産管理会社CDが一致した場合
            if (rowGroup.getAlarmInfo().getSotiId().equals(beforeRowGroup.getAlarmInfo().getSotiId())
                    && rowGroup.getAlarmInfo().getNewestGoki() == beforeRowGroup.getAlarmInfo().getNewestGoki()
                    && rowGroup.getAlarmInfo().getSSisnkaiCd() == beforeRowGroup.getAlarmInfo().getSSisnkaiCd()) {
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
        BkupAlarmGenSttnListFilterRowGroup beforeRowGroup = null;
        // 挿入行が一番上でない場合
        if (rowGroupindex > 0) {

            int beforeCnt = rowGroupindex - 1;
            // 行グループリストから前の行取得
            for (;;) {

                beforeRowGroup = (BkupAlarmGenSttnListFilterRowGroup) rowGroupList.get(beforeCnt);
                // 上の行がフィルタで表示設定になっていた場合
                if (!beforeRowGroup.getRowGroupFilterFlg()) {
                    break;
                }

                beforeCnt--;
                // 1行目に来た場合
                if (beforeCnt < 0) {
                    beforeRowGroup = null;
                    break;
                }
            }
        }

        // 追加した行グループ取得
        BkupAlarmGenSttnListFilterRowGroup rowGroup =
            (BkupAlarmGenSttnListFilterRowGroup) rowGroupList.get(rowGroupindex);

        // 追加した下の行グループ取得
        BkupAlarmGenSttnListFilterRowGroup afterRowGroup = null;
        // 挿入行が最後でない場合
        if (rowGroupindex != rowGroupList.size() - 1) {

            int afterCnt = rowGroupindex + 1;
            // 行グループリストから後の行取得
            for (;;) {

                afterRowGroup = (BkupAlarmGenSttnListFilterRowGroup) rowGroupList.get(afterCnt);
                // 上の行がフィルタで表示設定になっていた場合
                if (!afterRowGroup.getRowGroupFilterFlg()) {
                    break;
                }

                afterCnt++;
                // 1行目に来た場合
                if (afterCnt >= rowGroupList.size()) {
                    afterRowGroup = null;
                    break;
                }
            }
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
        BkupAlarmGenSttnListFilterRowGroup beforeRowGroup = null;
        // 削除行が一行目でない場合
        if (rowGroupindex != 0) {

            int beforeCnt = rowGroupindex - 1;
            // 行グループリストから前の行取得
            for (;;) {

                beforeRowGroup = (BkupAlarmGenSttnListFilterRowGroup) rowGroupList.get(beforeCnt);
                // 上の行がフィルタで表示設定になっていた場合
                if (!beforeRowGroup.getRowGroupFilterFlg()) {
                    break;
                }

                beforeCnt--;
                // 1行目に来た場合
                if (beforeCnt < 0) {
                    beforeRowGroup = null;
                    break;
                }
            }
        }

        // 削除した下の行グループ取得
        BkupAlarmGenSttnListFilterRowGroup afterRowGroup = null;
        // 削除した行が最後でない場合
        if (rowGroupindex < rowGroupList.size()) {
            afterRowGroup = (BkupAlarmGenSttnListFilterRowGroup) rowGroupList.get(rowGroupindex);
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
    private static void dispRowGroup(BkupAlarmGenSttnListFilterRowGroup rowGroup) {

        // CWK2-0059 SP 削除開始
        // // 1行目の生成
        // firstTableRow = (FirstTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.FIRST_TABLE_ROW);
        // // 2行目の生成
        // secondTableRow = (SecondTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.SECOND_TABLE_ROW);
        // // 3行目の生成
        // thirdTableRow = (ThirdTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.THIRD_TABLE_ROW);
        // CWK2-0059 SP 削除終了

        // 警報情報取得
        BkupAlarmGenSttnListFilterAlarmInfo alarmInfo = (BkupAlarmGenSttnListFilterAlarmInfo) rowGroup.getAlarmInfo();

        // エリアセルの表示設定
        // CWK2-0059 SP 修正行
        // setAreaCellOn(alarmInfo);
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
    private static void compareRowGroup(BkupAlarmGenSttnListFilterRowGroup mainRowGroup,
                                           BkupAlarmGenSttnListFilterRowGroup subRowGroup) {

        // 比較元の警報情報取得
        BkupAlarmGenSttnListFilterAlarmInfo mainAlarmInfo =
            (BkupAlarmGenSttnListFilterAlarmInfo) mainRowGroup.getAlarmInfo();
        // 比較先の警報情報取得
        BkupAlarmGenSttnListFilterAlarmInfo subAlarmInfo =
            (BkupAlarmGenSttnListFilterAlarmInfo) subRowGroup.getAlarmInfo();

        // CWK2-0059 SP 削除開始
        // // 1行目の生成
        // firstTableRow = (FirstTableRow) mainRowGroup.getTableRow(GenSttnRowGroupConstants.FIRST_TABLE_ROW);
        // // 2行目の生成
        // secondTableRow = (SecondTableRow) mainRowGroup.getTableRow(GenSttnRowGroupConstants.SECOND_TABLE_ROW);
        // // 3行目の生成
        // thirdTableRow = (ThirdTableRow) mainRowGroup.getTableRow(GenSttnRowGroupConstants.THIRD_TABLE_ROW);
        // CWK2-0059 SP 削除終了

        // サービスセンタCDが一致した場合
        if (mainAlarmInfo.getScCd() == subAlarmInfo.getScCd()) {

            // セルの非表示設定
            // CWK2-0059 SP 修正行
            // setAreaCellOff();
            setAreaCellOff(mainRowGroup);
        } else {

            // セルの表示設定
            // CWK2-0059 SP 修正行
            // setAreaCellOn(mainAlarmInfo);
            setAreaCellOn(mainAlarmInfo, mainRowGroup);
        }

        // ビルIDとフロアCDが一致した場合
        if (mainAlarmInfo.getBillId().equals(subAlarmInfo.getBillId())
                && mainAlarmInfo.getFloorCd() == subAlarmInfo.getFloorCd()) {

            // セルの非表示設定
            setBillCellOff(mainRowGroup);
        } else {

            // セルの表示設定
            setBillCellOn(mainAlarmInfo, mainRowGroup);
        }

        // CWK2-0091 MA 修正開始
        //// 監視装置IDが一致した場合
        //if (mainAlarmInfo.getSotiId().equals(subAlarmInfo.getSotiId())) {
        // 監視装置ID、号器、資産管理会社CDが一致した場合
        if (mainAlarmInfo.getSotiId().equals(subAlarmInfo.getSotiId())
                && mainAlarmInfo.getNewestGoki() == subAlarmInfo.getNewestGoki()
                && mainAlarmInfo.getSSisnkaiCd() == subAlarmInfo.getSSisnkaiCd()) {
        // CWK2-0091 MA 修正終了

            // セルの非表示設定
            setEquipCellOff(mainRowGroup);
        } else {

            // セルの表示設定
            setEquipCellOn(mainAlarmInfo, mainRowGroup);
        }
    }

    /**
     * <p>[概 要] エリアのセルが表示状態に設定します。</p>
     * <p>[詳 細] エリア、県域、サービスセンタを表示状態にします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarmInfo 警報情報
     * @param rowGroup 行グループ
     */
    // CWK2-0059 SP 修正開始
    // private static void setAreaCellOn(BkupAlarmGenSttnListFilterAlarmInfo alarmInfo) {
    private static void setAreaCellOn(BkupAlarmGenSttnListFilterAlarmInfo alarmInfo,
            BkupAlarmGenSttnListFilterRowGroup rowGroup) {
    // CWK2-0059 SP 修正終了

        // CWK2-0059 SP 追加開始
        // 1行目の生成
        FirstTableRow firstTableRow = (FirstTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.FIRST_TABLE_ROW);
        // 2行目の生成
        SecondTableRow secondTableRow =
            (SecondTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.SECOND_TABLE_ROW);
        // 3行目の生成
        ThirdTableRow thirdTableRow = (ThirdTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.THIRD_TABLE_ROW);
        // CWK2-0059 SP 追加終了

        // エリア設定
        firstTableRow.setArea(alarmInfo.getTableSitenNm());
        // 県域設定
        secondTableRow.setKeniki(alarmInfo.getTableEigyoNm());
        // サービスセンタ設定
        thirdTableRow.setSc(alarmInfo.getTableScNm());
    }

    /**
     * <p>[概 要] エリアのセルが非表示状態に設定します。</p>
     * <p>[詳 細] エリア、県域、サービスセンタを非表示状態にします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowGroup 行グループ
     */
    // CWK2-0059 SP 修正開始
    // private static void setAreaCellOff() {
    private static void setAreaCellOff(BkupAlarmGenSttnListFilterRowGroup rowGroup) {
    // CWK2-0059 SP 修正終了

        // CWK2-0059 SP 追加開始
        // 1行目の生成
        FirstTableRow firstTableRow = (FirstTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.FIRST_TABLE_ROW);
        // 2行目の生成
        SecondTableRow secondTableRow =
            (SecondTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.SECOND_TABLE_ROW);
        // 3行目の生成
        ThirdTableRow thirdTableRow = (ThirdTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.THIRD_TABLE_ROW);
        // CWK2-0059 SP 追加終了

        // エリア消去
        firstTableRow.setAreaErase();
        // 県域消去
        secondTableRow.setKenikiErase();
        // サービスセンタ消去
        thirdTableRow.setScErase();
    }

    /**
     * <p>[概 要] ビルのセルを表示状態に設定します。</p>
     * <p>[詳 細] ビル、フロア、RE状態を表示状態にします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarmInfo 警報情報
     * @param rowGroup 行グループ
     */
    private static void setBillCellOn(BkupAlarmGenSttnListFilterAlarmInfo alarmInfo,
                                         BkupAlarmGenSttnListFilterRowGroup rowGroup) {

        // セルの表示・非表示フラグ
        rowGroup.setCellBillFlag(true);

        // CWK2-0059 SP 追加開始
        // 1行目の生成
        FirstTableRow firstTableRow = (FirstTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.FIRST_TABLE_ROW);
        // 2行目の生成
        SecondTableRow secondTableRow =
            (SecondTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.SECOND_TABLE_ROW);
        // CWK2-0059 SP 追加終了

        // ビル設定
        firstTableRow.setBill(alarmInfo.getTableBillRk() + alarmInfo.getTableBillNm());
        // フロア設定
        secondTableRow.setFloor(alarmInfo.getTableNewestFloorNm());
    }

    /**
     * <p>[概 要] ビルのセルを非表示状態に設定します。</p>
     * <p>[詳 細] ビル、フロア、RE状態を非表示状態にします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowGroup 行グループ
     */
    private static void setBillCellOff(BkupAlarmGenSttnListFilterRowGroup rowGroup) {

        // セルの表示・非表示フラグ
        rowGroup.setCellBillFlag(false);

        // CWK2-0059 SP 追加開始
        // 1行目の生成
        FirstTableRow firstTableRow = (FirstTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.FIRST_TABLE_ROW);
        // 2行目の生成
        SecondTableRow secondTableRow =
            (SecondTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.SECOND_TABLE_ROW);
        // CWK2-0059 SP 追加終了

        // ビル消去
        firstTableRow.setBillErase();
        // フロア消去
        secondTableRow.setFloorErase();
        // IV-V1-2-3 追加行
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
    private static void setEquipCellOn(BkupAlarmGenSttnListFilterAlarmInfo alarmInfo,
                                          BkupAlarmGenSttnListFilterRowGroup rowGroup) {

        // セルの表示・非表示フラグ
        rowGroup.setCellEquipFlag(true);

        // CWK2-0059 SP 追加開始
        // 1行目の生成
        FirstTableRow firstTableRow = (FirstTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.FIRST_TABLE_ROW);
        // 2行目の生成
        SecondTableRow secondTableRow =
            (SecondTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.SECOND_TABLE_ROW);
        // 3行目の生成
        ThirdTableRow thirdTableRow = (ThirdTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.THIRD_TABLE_ROW);
        // CWK2-0059 SP 追加終了

        // 設備名(共有)､号器設定
        firstTableRow.setEquipAndGoki(alarmInfo.getTableNewestSotNm1()
                                    + alarmInfo.getTableNewestGoki());
        // 設備(個別)設定
        secondTableRow.setEquipNm(alarmInfo.getTableNewestSotNm2());
        // 設備資産管理会社設定
        thirdTableRow.setSisanCom(alarmInfo.getNewestSSisnkaiNm());
    }

    /**
     * <p>[概 要] 設備のセルを非表示状態に設定します。</p>
     * <p>[詳 細] 設備(共有)・号器、設備(個別)、資産管理会社、設備状態を非表示状態にします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowGroup 行グループ
     */
    private static void setEquipCellOff(BkupAlarmGenSttnListFilterRowGroup rowGroup) {

        // セルの表示・非表示フラグ
        rowGroup.setCellEquipFlag(false);

        // CWK2-0059 SP 追加開始
        // 1行目の生成
        FirstTableRow firstTableRow = (FirstTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.FIRST_TABLE_ROW);
        // 2行目の生成
        SecondTableRow secondTableRow =
            (SecondTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.SECOND_TABLE_ROW);
        // 3行目の生成
        ThirdTableRow thirdTableRow = (ThirdTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.THIRD_TABLE_ROW);
        // CWK2-0059 SP 追加終了

        // 設備(共通)・号器消去
        firstTableRow.setEquipAndGokiErase();
        // 設備(個別)消去
        secondTableRow.setEquipNmErase();
        // 設備資産管理会社消去
        thirdTableRow.setSisanComErase();
    }
}

/*
 * $Log: BkupAlarmGenSttnListFilterCellOnOff.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
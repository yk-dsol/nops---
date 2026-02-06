package jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.equipstatcompare;

import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBoxItem;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 設備状態比較画面のフィルタ項目オジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, JClass 6.3</p>
 * <p>[履 歴] 2006/2/24 伊藤正顕 CWK2-0089 SI3対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 * @author 2006/2/24 伊藤正顕 CWK2-0089 SI3 JTEST改善
 */
final class EquipStatCompareCLFilterObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipStatCompareCLFilterObject.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 選択された設備群ＣＤです。
     */
    private int selectedEquipGunCd = NullValueConstants.INT_NULL;

    /**
     * 選択された設置フロアＣＤです。
     */
    private int selectedFloorCd = NullValueConstants.INT_NULL;

    /**
     * 選択された資産管理会社ＣＤです。
     */
    private int selectedSisnkaiCd = NullValueConstants.INT_NULL;

    /**
     * 選択された装置ＩＤです。
     */
    private String selectedSotiId;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    EquipStatCompareCLFilterObject() {

    }

    /**
     * <p>[概 要] このオブジェクトと他のオブジェクトが等しいかどうかを示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param obj 比較対象の参照オブジェクト
     * @return obj 引数に指定されたオブジェクトとこのオブジェクトが等しい場合は true、そうでない場合は false
     */
    public boolean equals(Object obj) {

        if (obj != null && obj instanceof EquipStatCompareCLFilterObject) {
            return this.equals((EquipStatCompareCLFilterObject) obj);
        }
        return false;
    }

    /**
     * <p>[概 要] フィルタ項目と比較します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param filterObj フィルタ項目オジェクト
     * @return 等しい場合は true、そうでない場合は false
     */
    public boolean equals(EquipStatCompareCLFilterObject filterObj) {

        //CWK2-0089 SI3 修正開始
//        if (filterObj == null) {
//            return false;
//        }
        if (filterObj.getClass() == null) {
            return false;
        }
        //CWK2-0089 SI3 修正終了
        if (this.selectedEquipGunCd != filterObj.selectedEquipGunCd) {
            return false;
        }
        if (this.selectedFloorCd != filterObj.selectedFloorCd) {
            return false;
        }
        if (this.selectedSisnkaiCd != filterObj.selectedSisnkaiCd) {
            return false;
        }
        if (this.selectedSotiId != null) {
            if (!selectedSotiId.equals(filterObj.selectedSotiId)) {
                return false;
            }
        } else {
            if (filterObj.selectedSotiId != null) {
                return false;
            }
        }
        return true;
    }

    /**
     * <p>[概 要] 選択された設備群ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 選択された設備群ＣＤ
     */
    public int getSelectedEquipGunCd() {

        return selectedEquipGunCd;
    }

    /**
     * <p>[概 要] 選択された設備群ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSelectedEquipGun 選択された設備群ＣＤ
     */
    public void setSelectedEquipGunCd(int newSelectedEquipGun) {

        selectedEquipGunCd = newSelectedEquipGun;
    }

    /**
     * <p>[概 要] 選択された設置フロアＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 選択された設置フロアＣＤ
     */
    public int getSelectedFloorCd() {

        return selectedFloorCd;
    }

    /**
     * <p>[概 要] 選択された設置フロアＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSelectedFloorCd 選択された設置フロアＣＤ
     */
    public void setSelectedFloorCd(int newSelectedFloorCd) {

        selectedFloorCd = newSelectedFloorCd;
    }

    /**
     * <p>[概 要] 選択された資産管理会社ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 選択された資産管理会社ＣＤ
     */
    public int getSelectedSisnkaiCd() {

        return selectedSisnkaiCd;
    }

    /**
     * <p>[概 要] 選択された資産管理会社ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSelectedSisnkaiCd 選択された資産管理会社ＣＤ
     */
    public void setSelectedSisnkaiCd(int newSelectedSisnkaiCd) {

        selectedSisnkaiCd = newSelectedSisnkaiCd;
    }

    /**
     * <p>[概 要] 選択された装置ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 選択された装置ＩＤ
     */
    public String getSelectedSotiId() {

        return selectedSotiId;
    }

    /**
     * <p>[概 要] 選択された装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSelectedSotiId 選択された装置ＩＤ
     */
    public void setSelectedSotiId(String newSelectedSotiId) {

        selectedSotiId = newSelectedSotiId;
    }

    /**
     * <p>[概 要] 指定された2つのコンボボックスアイテムが等しいかどうかを示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param item1 コンボボックスアイテム
     * @param item2 コンボボックスアイテム
     * @return 等しい場合は true、そうでない場合は false
     */
    private static boolean compare(BaseComboBoxItem item1,
            BaseComboBoxItem item2) {

        if (item1 == null && item2 == null) {
            return true;
        }
        if (item1 == null || item2 == null) {
            return false;
        }
        return item1.getCode() == item2.getCode();
    }
}

/*
 * $Log: EquipStatCompareCLFilterObject.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

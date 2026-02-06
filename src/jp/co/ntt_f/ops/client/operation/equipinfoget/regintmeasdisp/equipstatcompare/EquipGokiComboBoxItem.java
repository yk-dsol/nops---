package jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.equipstatcompare;

import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBoxItem;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.equipstatcompare.EquipInfoGetRsltBO;


/**
 * <p>[概 要] 設備状態比較画面の設備・号器コンボボックスのアイテムです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, JClass 6.3</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 */
public final class EquipGokiComboBoxItem extends BaseComboBoxItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipGokiComboBoxItem.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 設備・号器情報です。
     */
    private EquipInfoGetRsltBO equipInfoGetRsltBO;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEquipInfoGetRsltBO 設備・号器情報
     */
    public EquipGokiComboBoxItem(EquipInfoGetRsltBO newEquipInfoGetRsltBO) {

        super(null);

        super.view = TextHelper.createEquipGokiText(newEquipInfoGetRsltBO);

        this.equipInfoGetRsltBO = newEquipInfoGetRsltBO;
    }


    /**
     * <p>[概 要] 設備・号器情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備・号器情報
     */
    public EquipInfoGetRsltBO getEquipInfoGetRsltBO() {

        return equipInfoGetRsltBO;
    }


    /**
     * <p>[概 要] この設備・号器コンボボックスのアイテムの装置群ＣＤ、
     *            フロアＣＤ、資産管理会社ＣＤと引数の装置群ＣＤ、フロアＣＤ、
     *            資産管理会社ＣＤが等しいかどうかを判定します。</p>
     * <p>[詳 細] この判定で等しい場合は true、そうでない場合は false を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sotignCd 装置群ＣＤ
     * @param floorCd 設置フロアＣＤ
     * @param sisnkaiCd 資産管理会社ＣＤ
     * @return 等しい場合は true
     */
    public boolean equalEquipGokiStat(int sotignCd, int floorCd, int sisnkaiCd) {

        if (equipInfoGetRsltBO.getSotignCd() == sotignCd
            && equipInfoGetRsltBO.getFloorCd() == floorCd
            && equipInfoGetRsltBO.getSisnkaiCd() == sisnkaiCd) {

            return true;
        }
        return false;
    }


    /**
     * <p>[概 要] フィルタリング機能で判定して結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param obj フィルタ
     * @return フィルタ判定結果
     */
    protected boolean isAgreement(Object obj) {

        if (obj == null) {
            return false;
        }

        if (equipInfoGetRsltBO == null) {
            return true;
        }

        EquipStatCompareCLFilterObject selection = (EquipStatCompareCLFilterObject) obj;

        if (selection.getSelectedEquipGunCd() != NullValueConstants.INT_NULL) {
            if (selection.getSelectedEquipGunCd() != equipInfoGetRsltBO.getSotignCd()) {
                return false;
            }
        }
        if (selection.getSelectedFloorCd() != NullValueConstants.INT_NULL) {
            if (selection.getSelectedFloorCd() != equipInfoGetRsltBO.getFloorCd()) {
                return false;
            }
        }
        if (selection.getSelectedSisnkaiCd() != NullValueConstants.INT_NULL) {
            if (selection.getSelectedSisnkaiCd() != equipInfoGetRsltBO.getSisnkaiCd()) {
                return false;
            }
        }
        return true;
    }
}

/*
 * $Log: EquipGokiComboBoxItem.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

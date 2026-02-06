package jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.equipstatcompare;

import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBoxItem;


/**
 * <p>[概 要] ドロップダウンリスト（コンボボックス）の項目（アイテム）です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, JClass 6.3</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 */
final class EquipStatCompareComboBoxItem extends BaseComboBoxItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipStatCompareComboBoxItem.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * コード値です。
     */
    private int iCode;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param view 名称
     * @param code コード値
     */
    public EquipStatCompareComboBoxItem(String view, int code) {

        super(view);
        this.iCode = code;
    }


    /**
     * <p>[概 要] コード値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return コード値
     */
    public int getICode() {

        return iCode;
    }
}

/*
 * $Log: EquipStatCompareComboBoxItem.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

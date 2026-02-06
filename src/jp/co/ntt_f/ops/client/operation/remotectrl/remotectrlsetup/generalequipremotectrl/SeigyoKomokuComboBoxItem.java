package jp.co.ntt_f.ops.client.operation.remotectrl.remotectrlsetup.generalequipremotectrl;

import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBoxItem;


/**
 * <p>[概 要] 遠隔制御項目のコンボボックスアイテムです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
final class SeigyoKomokuComboBoxItem extends BaseComboBoxItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SeigyoKomokuComboBoxItem.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 遠隔制御項目名称です。
     */
    private String seigyoKomokuNm = null;

    /**
     * 制御区分です。
     */
    private int contlKbn = 0;

    /**
     * 制御・リレー番号です。
     */
    private int seigyoRelayNo = 0;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSeigyoKomokuNm 遠隔制御項目名称
     */
    SeigyoKomokuComboBoxItem(String newSeigyoKomokuNm) {

        super(newSeigyoKomokuNm);
        this.seigyoKomokuNm = view;
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSeigyoKomokuNm 遠隔制御項目名称
     * @param newContlKbn 制御区分
     * @param newSeigyoRelayNo 制御・リレー番号
     */
    SeigyoKomokuComboBoxItem(String newSeigyoKomokuNm, int newContlKbn,
                    int newSeigyoRelayNo) {

        super(newSeigyoKomokuNm);
        this.seigyoKomokuNm = newSeigyoKomokuNm;
        this.contlKbn = newContlKbn;
        this.seigyoRelayNo = newSeigyoRelayNo;
    }


    /**
     * <p>[概 要] 遠隔制御項目名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遠隔制御項目名称
     */
    String getSeigyoKomokuNm() {

        return seigyoKomokuNm;
    }


    /**
     * <p>[概 要] 制御区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 制御区分
     */
    int getContlKbn() {

        return contlKbn;
    }


    /**
     * <p>[概 要] 制御・リレー番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 制御・リレー番号
     */
    int getSeigyoRelayNo() {

        return seigyoRelayNo;
    }

}

/*
 * $Log: SeigyoKomokuComboBoxItem.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
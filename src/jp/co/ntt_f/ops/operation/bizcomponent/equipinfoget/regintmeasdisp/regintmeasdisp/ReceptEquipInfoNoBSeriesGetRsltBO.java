package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdisp;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 収容設備情報（Ｂ系収容なし）結果の１件です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public class ReceptEquipInfoNoBSeriesGetRsltBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ReceptEquipInfoNoBSeriesGetRsltBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 情報転送装置を表す設備種類です。
     */
    public static final int EQUIP_KIND_INFO = 1;

    /**
     * SNMP監視装置を表す設備種類です。
     */
    public static final int EQUIP_KIND_SNMP = 2;

    /**
     * 設備種類です。
     */
    private int equipKind;

    /**
     * 装置ID(情報転送装置ＩＤ)です。
     */
    private String divId;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ReceptEquipInfoNoBSeriesGetRsltBO() {

    }


    /**
     * <p>[概 要] 装置ID(情報転送装置ＩＤ)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置ID(情報転送装置ＩＤ)
     */
    public String getDivId() {

        return divId;
    }


    /**
     * <p>[概 要] 装置ID(情報転送装置ＩＤ)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDivId 装置ID(情報転送装置ＩＤ)
     */
    public void setDivId(String newDivId) {

        divId = newDivId;
    }


    /**
     * <p>[概 要] 設備種類を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備種類
     */
    public int getEquipKind() {

        return equipKind;
    }


    /**
     * <p>[概 要] 設備種類を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEquipKind 設備種類
     */
    public void setEquipKind(int newEquipKind) {

        equipKind = newEquipKind;
    }


    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] "name = value, name = value, ..." の書式で全てのパラメータの内容を
     *            書式編集した文字列を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("divId = ");
        sb.append(divId);
        sb.append(", equipKind = ");
        sb.append(equipKind);
        return sb.toString();
    }
}

/*
 * $Log: ReceptEquipInfoNoBSeriesGetRsltBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
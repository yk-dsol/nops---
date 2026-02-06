package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdisp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.DispEquipInfoBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 収容設備情報（Ｂ系）結果の１件です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public class ReceptEquipInfoBSeriesGetRsltBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ReceptEquipInfoBSeriesGetRsltBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 階層種別0です。
     */
    public static final int CLASS_TYPE_0 = 0;

    /**
     * 情報転送装置を表す設備種類です。
     */
    public static final int EQUIP_TYPE_INFO = 1;

    /**
     * SNMP監視装置ID表す設備種類です。
     */
    public static final int EQUIP_TYPE_SNMP = 2;

    /**
     * Ｂ系階層種別です。
     */
    private int bSeriesClassType = NullValueConstants.INT_NULL;

    /**
     * 簡易ＲＥ情報です。
     */
    private DispEquipInfoBO bkupREInfoBO;

    /**
     * 設備種類です。
     */
    private int equipType = NullValueConstants.INT_NULL;

    /**
     * 装置IDです。
     */
    private String equipId;

    /**
     * <p>[概 要] 簡易ＲＥ情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易ＲＥ情報
     */
    public DispEquipInfoBO getBkupREInfoBO() {
        return bkupREInfoBO;
    }

    /**
     * <p>[概 要] 簡易ＲＥ情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBkupREInfoBO 簡易ＲＥ情報
     */
    public void setBkupREInfoBO(DispEquipInfoBO newBkupREInfoBO) {
        bkupREInfoBO = newBkupREInfoBO;
    }

    /**
     * <p>[概 要] Ｂ系階層種別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return Ｂ系階層種別
     */
    public int getBSeriesClassType() {
        return bSeriesClassType;
    }

    /**
     * <p>[概 要] Ｂ系階層種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSeriesClassType Ｂ系階層種別
     */
    public void setBSeriesClassType(int newSeriesClassType) {
        bSeriesClassType = newSeriesClassType;
    }

    /**
     * <p>[概 要] 設備種類を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備種類
     */
    public int getEquipType() {
        return equipType;
    }

    /**
     * <p>[概 要] 設備種類を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEquipType 設備種類
     */
    public void setEquipType(int newEquipType) {
        equipType = newEquipType;
    }

    /**
     * <p>[概 要] 装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置ID
     */
    public String getEquipId() {
        return equipId;
    }

    /**
     * <p>[概 要] 装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEquipId 装置ID
     */
    public void setEquipId(String newEquipId) {
        equipId = newEquipId;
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
        sb.append("bSeriesClassType = ");
        sb.append(bSeriesClassType);
        sb.append(", bkupREInfoBO = {");
        sb.append(bkupREInfoBO);
        sb.append(", equipType = ");
        sb.append(equipType);
        sb.append(", equipId = ");
        sb.append(equipId);
        return sb.toString();
    }
}
/*
 * $Log: ReceptEquipInfoBSeriesGetRsltBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
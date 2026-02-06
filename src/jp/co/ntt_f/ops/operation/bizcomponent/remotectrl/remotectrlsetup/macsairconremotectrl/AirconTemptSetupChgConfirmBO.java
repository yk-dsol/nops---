package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 運転状態変更可否のチェック格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.3 WebLogic8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 平田 幸士
 */
public final class AirconTemptSetupChgConfirmBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AirconTemptSetupChgConfirmBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * ゾーン番号です。
     */
    private String zoneNo;

    /**
     * MACS空調ユニット番号です。
     */
    private String unitNo;

    //--------------------------------------------------------------------------
    /**
     * 温度情報IDです。
     */
    private long ondId;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AirconTemptSetupChgConfirmBO() {
        super();
    }

    /**
     * <p>[概 要] 監視装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ID
     */
    public String getSotiId() {
        return sotiId;
    }

    /**
     * <p>[概 要] 監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ID
     */
    public void setSotiId(String newSotiId) {
        sotiId = newSotiId;
    }

    /**
     * <p>[概 要] ゾーン番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ゾーン番号
     */
    public String getZoneNo() {
        return zoneNo;
    }

    /**
     * <p>[概 要] ゾーン番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newZone ゾーン番号
     */
    public void setZoneNo(String newZone) {
        zoneNo = newZone;
    }

    /**
     * <p>[概 要] MACS空調ユニット番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return MACS空調ユニット番号
     */
    public String getUnitNo() {
        return unitNo;
    }

    /**
     * <p>[概 要] MACS空調ユニット番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUnitNo MACS空調ユニット番号
     */
    public void setUnitNo(String newUnitNo) {
        unitNo = newUnitNo;
    }

    /**
     * <p>[概 要] 温度情報IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 温度情報ID
     */
    public long getOndId() {
        return ondId;
    }

    /**
     * <p>[概 要] 温度情報IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOndId 温度情報ID
     */
    public void setOndId(long newOndId) {
        ondId = newOndId;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", zoneNo = ");
        sb.append(zoneNo);
        sb.append(", unitNo = ");
        sb.append(unitNo);
        sb.append(", ondId = ");
        sb.append(ondId);

        return sb.toString();

    }
}
/*
 * $Log: AirconTemptSetupChgConfirmBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

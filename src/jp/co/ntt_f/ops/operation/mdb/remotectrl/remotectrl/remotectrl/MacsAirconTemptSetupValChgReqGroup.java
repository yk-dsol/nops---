package jp.co.ntt_f.ops.operation.mdb.remotectrl.remotectrl.remotectrl;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrloutsdconnect.AirconTemptSetupValChgReqGroup;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] ゾーン情報の繰り返し部分です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 */
public class MacsAirconTemptSetupValChgReqGroup implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MacsAirconTemptSetupValChgReqGroup.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * ゾーン番号です。
     */
    private String zoneNo;

    /**
     * ユニット情報繰り返し数です。
     */
    private int unitInfoNum = NullValueConstants.INT_NULL;

    /**
     * 繰り返し部です。
     */
    private MacsAirconTemptSetupValChgReqGroupGroup[] group;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] ゾーン情報繰り返し部分をコピーします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param zoneGroup ゾーン情報繰り返し部分
     */
    public MacsAirconTemptSetupValChgReqGroup(AirconTemptSetupValChgReqGroup zoneGroup) {
        zoneNo = zoneGroup.getZoneNo();
        unitInfoNum = zoneGroup.getUnitInfoNum();
        group = new MacsAirconTemptSetupValChgReqGroupGroup[unitInfoNum];
        for (int i = 0; i < unitInfoNum && i < zoneGroup.getGroup().length; i++) {
            group[i] = new MacsAirconTemptSetupValChgReqGroupGroup(zoneGroup.getGroup()[i]);
        }
    }

    /**
     * <p>[概 要] ユニット情報繰り返し数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユニット情報繰り返し数
     */
    public int getUnitInfoNum() {
        return unitInfoNum;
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
     * <p>[概 要] 繰り返し部を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 繰り返し部
     */
    public MacsAirconTemptSetupValChgReqGroupGroup[] getGroup() {
        return group;
    }

    /**
     * <p>[概 要] ユニット情報繰り返し数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUnitInfoNum ユニット情報繰り返し数
     */
    public void setUnitInfoNum(int newUnitInfoNum) {
        unitInfoNum = newUnitInfoNum;
    }

    /**
     * <p>[概 要] ゾーン番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newZoneNo ゾーン番号
     */
    public void setZoneNo(String newZoneNo) {
        zoneNo = newZoneNo;
    }

    /**
     * <p>[概 要] 繰り返し部を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGroup 繰り返し部
     */
    public void setGroup(MacsAirconTemptSetupValChgReqGroupGroup[] newGroup) {
        group = newGroup;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列表現
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append("{");
        sb.append("zoneNo = ");
        sb.append(zoneNo);
        sb.append(", unitInfoNum = ");
        sb.append(unitInfoNum);
        sb.append(", unitInfoGroup = {");
        for (int i = 0; i < unitInfoNum && i < group.length; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(String.valueOf(i));
            sb.append("] = ");
            sb.append(group[i].toString());
        }
        sb.append("}");
        sb.append("}");
        return sb.toString();
    }
}
/*
 * $Log: MacsAirconTemptSetupValChgReqGroup.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
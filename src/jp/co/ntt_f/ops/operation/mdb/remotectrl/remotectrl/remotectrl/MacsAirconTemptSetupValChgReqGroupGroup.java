package jp.co.ntt_f.ops.operation.mdb.remotectrl.remotectrl.remotectrl;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrloutsdconnect.AirconTemptSetupValChgReqGroupGroup;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] ユニット情報の繰り返し部分です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 */
public class MacsAirconTemptSetupValChgReqGroupGroup implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MacsAirconTemptSetupValChgReqGroupGroup.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * ユニット番号です。
     */
    private String unitNo;

    /**
     * 温度設定値です。
     */
    private String ondoSet;

    /**
     * 温度設定値変更フラグです。
     */
    private int ondoSetChgFlg = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] ユニット情報の項目をコピーします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param unitGroup ユニット情報グループ繰り返し部分
     */
    public MacsAirconTemptSetupValChgReqGroupGroup(
                    AirconTemptSetupValChgReqGroupGroup unitGroup) {
        unitNo = unitGroup.getUnitNo();
        ondoSet = unitGroup.getOndoSet();
        ondoSetChgFlg = unitGroup.getOndoSetChgFlg();
    }

    /**
     * <p>[概 要] 温度設定値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 温度設定値
     */
    public String getOndoSet() {
        return ondoSet;
    }

    /**
     * <p>[概 要] ユニット番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユニット番号
     */
    public String getUnitNo() {
        return unitNo;
    }

    /**
     * <p>[概 要] 温度設定値変更フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 温度設定値変更フラグ
     */
    public int getOndoSetChgFlg() {
        return ondoSetChgFlg;
    }

    /**
     * <p>[概 要] 温度設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOndoSet 温度設定値
     */
    public void setOndoSet(String newOndoSet) {
        ondoSet = newOndoSet;
    }

    /**
     * <p>[概 要] ユニット番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUnitNo ユニット番号
     */
    public void setUnitNo(String newUnitNo) {
        unitNo = newUnitNo;
    }

    /**
     * <p>[概 要] 温度設定値変更フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOndoSetChgFlg 温度設定値変更フラグ
     */
    public void setOndoSetChgFlg(int newOndoSetChgFlg) {
        ondoSetChgFlg = newOndoSetChgFlg;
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
        sb.append("unitNo = ");
        sb.append(unitNo);
        sb.append(", ondoSet = ");
        sb.append(ondoSet);
        sb.append(", ondoSetChgFlg = ");
        sb.append(ondoSetChgFlg);
        sb.append("}");
        return sb.toString();
    }
}
/*
 * $Log: MacsAirconTemptSetupValChgReqGroupGroup.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
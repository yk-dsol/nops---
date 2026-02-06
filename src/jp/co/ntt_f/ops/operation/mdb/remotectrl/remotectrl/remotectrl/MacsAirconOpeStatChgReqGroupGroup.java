package jp.co.ntt_f.ops.operation.mdb.remotectrl.remotectrl.remotectrl;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrloutsdconnect.MacsAirconSerialCtrlReqGroupGroup;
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
public class MacsAirconOpeStatChgReqGroupGroup implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MacsAirconOpeStatChgReqGroupGroup.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * ユニット番号です。
     */
    private String unitNo;

    /**
     * 遠隔制御項目です。
     */
    private String seigyokomoku;

    /**
     * 制御・リレー番号です。
     */
    private int seigyoRelayNo = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] ユニット情報の項目をコピーします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param unitGroup ユニット情報グループ繰り返し部分
     */
    public MacsAirconOpeStatChgReqGroupGroup(MacsAirconSerialCtrlReqGroupGroup unitGroup) {
        unitNo = unitGroup.getUnitNo();
        seigyokomoku = unitGroup.getSeigyokomoku();
        seigyoRelayNo = unitGroup.getSeigyoRelayNo();
    }

    /**
     * <p>[概 要] 遠隔制御項目を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遠隔制御項目
     */
    public String getSeigyokomoku() {
        return seigyokomoku;
    }

    /**
     * <p>[概 要] 制御・リレー番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 制御・リレー番号
     */
    public int getSeigyoRelayNo() {
        return seigyoRelayNo;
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
     * <p>[概 要] 遠隔制御項目を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSeigyokomoku 遠隔制御項目
     */
    public void setSeigyokomoku(String newSeigyokomoku) {
        seigyokomoku = newSeigyokomoku;
    }

    /**
     * <p>[概 要] 制御・リレー番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSeigyokomokuCd 制御・リレー番号
     */
    public void setSeigyoRelayNo(int newSeigyokomokuCd) {
        seigyoRelayNo = newSeigyokomokuCd;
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
        sb.append(", seigyokomoku = ");
        sb.append(seigyokomoku);
        sb.append(", seigyoRelayNo = ");
        sb.append(seigyoRelayNo);
        sb.append("}");
        return sb.toString();
    }
}
/*
 * $Log: MacsAirconOpeStatChgReqGroupGroup.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
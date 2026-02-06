package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.wattmeterextr.wattmeterextr;

import java.util.List;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 電力積算ユニット情報格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 */
public class WattmeterUnitInfoBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: WattmeterUnitInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * BusinessComponentContextに設定する時のキー名です。
     */
    public static final String PARAM_KEY = "WATTMETERUNITINFO_BO";

    /**
     * 東西 OPC 識別コードです。
     */
    protected int opcSbtCd = NullValueConstants.INT_NULL;

    /**
     * ユーザ ID です。
     */
    protected String userId;

    /**
     * 運転状態グループID格納リストです。
     */
    private List wattUnitList;

    /**
     * 起動開始時刻です。
     */
    private String startTime;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public WattmeterUnitInfoBO() {
    }

    /**
     * <p>[概 要] 運転状態グループID格納リスト を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態グループID格納リスト
     */
    public List getWattUnitList() {
        return wattUnitList;
    }

    /**
     * <p>[概 要] 東西 OPC 識別コードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西 OPC 識別コード
     */
    public int getOpcSbtCd() {
        return opcSbtCd;
    }

    /**
     * <p>[概 要] ユーザ ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ ID
     */
    public String getUserId() {
        return userId;
    }

    /**
     * <p>[概 要] 起動開始時刻を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 起動開始時刻
     */
    public String getStartTime() {
        return startTime;
    }

    /**
     * <p>[概 要] 運転状態グループID格納リスト を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newWattUnitList 運転状態グループID格納リスト
     */
    public void setWattUnitList(List newWattUnitList) {
        wattUnitList = newWattUnitList;
    }

    /**
     * <p>[概 要] 東西 OPC 識別コード を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpcSbtCd 東西 OPC 識別コード
     */
    public void setOpcSbtCd(int newOpcSbtCd) {
        opcSbtCd = newOpcSbtCd;
    }

    /**
     * <p>[概 要] ユーザ ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザ ID
     */
    public void setUserId(String newUserId) {
        userId = newUserId;
    }

    /**
     * <p>[概 要] 起動開始時刻を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newStartTime 起動開始時刻
     */
    public void setStartTime(String newStartTime) {
        startTime = newStartTime;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列表現
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append("opcSbtCd = ");
        sb.append(opcSbtCd);
        sb.append(", userId = ");
        sb.append(userId);
        sb.append(", wattUnitList = ");
        sb.append(wattUnitList);
        sb.append(", startTime = ");
        sb.append(startTime);
        return sb.toString();
    }
}
/*
 * $Log: WattmeterUnitInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
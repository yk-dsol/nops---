package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrloutsdconnect;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;


/**
 * <p>[概 要] 空調温度設定値変更要求電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 */
public class AirconTemptSetupValChgReqBO extends AbstractMacsAirconRemoteCtrlBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AirconTemptSetupValChgReqBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 振分区分です。
     */
    public static final int DISTRB_DIV = 4;

    /**
     * 装置区分CDです。
     */
    private int sotikbnCd = NullValueConstants.INT_NULL;

    /**
     * 要求管理IDです。
     */
    private long youkyukId = NullValueConstants.LONG_NULL;

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * 保守支援Web識別フラグです。
     */
    private int hwebFlg = NullValueConstants.INT_NULL;

    /**
     * 制御区分です。
     */
    private int contlKbn = NullValueConstants.INT_NULL;

    /**
     * ゾーン情報繰り返し数です。
     */
    private int zoneInfoNum = NullValueConstants.INT_NULL;

    /**
     * 繰り返し部です。
     */
    private AirconTemptSetupValChgReqGroup[] group;

    /**
     * デバイスフラグです。
     */
    private String divSbtFlag;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AirconTemptSetupValChgReqBO() {
        super();
    }

    /**
     * <p>[概 要] コピーコンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 対象の電文
     */
    public AirconTemptSetupValChgReqBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] 保守支援Web識別フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保守支援Web識別フラグ
     */
    public int getHwebFlg() {
        return hwebFlg;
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
     * <p>[概 要] 装置区分CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置区分CD
     */
    public int getSotikbnCd() {
        return sotikbnCd;
    }

    /**
     * <p>[概 要] 要求管理IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 要求管理ID
     */
    public long getYoukyukId() {
        return youkyukId;
    }

    /**
     * <p>[概 要] 制御区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 制御区分
     */
    public int getContlKbn() {
        return contlKbn;
    }

    /**
     * <p>[概 要] ゾーン情報繰り返し数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ゾーン情報繰り返し数
     */
    public int getZoneInfoNum() {
        return zoneInfoNum;
    }

    /**
     * <p>[概 要] 繰り返し部を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 繰り返し部
     */
    public AirconTemptSetupValChgReqGroup[] getGroup() {
        return group;
    }

    /**
     * <p>[概 要] 保守支援Web識別フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHwebFlg 保守支援Web識別フラグ
     */
    public void setHwebFlg(int newHwebFlg) {
        hwebFlg = newHwebFlg;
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
     * <p>[概 要] 装置区分CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotikbnCd 装置区分CD
     */
    public void setSotikbnCd(int newSotikbnCd) {
        sotikbnCd = newSotikbnCd;
    }

    /**
     * <p>[概 要] 要求管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYoukyukId 要求管理ID
     */
    public void setYoukyukId(long newYoukyukId) {
        youkyukId = newYoukyukId;
    }

    /**
     * <p>[概 要] 制御区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newContlKbn 制御区分
     */
    public void setContlKbn(int newContlKbn) {
        contlKbn = newContlKbn;
    }

    /**
     * <p>[概 要] ゾーン情報繰り返し数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newZoneInfoNum ゾーン情報繰り返し数
     */
    public void setZoneInfoNum(int newZoneInfoNum) {
        zoneInfoNum = newZoneInfoNum;
    }

    /**
     * <p>[概 要] 繰り返し部を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGroup 繰り返し部
     */
    public void setGroup(AirconTemptSetupValChgReqGroup[] newGroup) {
        group = newGroup;
    }

    /**
     * <p>[概 要] デバイスフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return デバイスフラグ
     */
    public String getDivSbtFlag() {

        return divSbtFlag;
    }

    /**
     * <p>[概 要] デバイスフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDivSbtFlag デバイスフラグ
     */
    public void setDivSbtFlag(String newDivSbtFlag) {

        divSbtFlag = newDivSbtFlag;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列表現
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());
        sb.append(", sotikbnCd = ");
        sb.append(sotikbnCd);
        sb.append(", youkyukId = ");
        sb.append(youkyukId);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", hwebFlg = ");
        sb.append(hwebFlg);
        sb.append(", contlKbn = ");
        sb.append(contlKbn);
        sb.append(", divSbtFlag = ");
        sb.append(divSbtFlag);
        sb.append(", zoneInfoNum = ");
        sb.append(zoneInfoNum);
        sb.append(", zoneInfoGroup = ");
        if (group != null) {
            sb.append("{");
            for (int i = 0; i < group.length; i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append("[");
                sb.append(String.valueOf(i));
                sb.append("] = ");
                sb.append(group[i].toString());
            }
            sb.append("}");
        } else {
            sb.append(group);
        }
        return sb.toString();
    }
}
/*
 * $Log: AirconTemptSetupValChgReqBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
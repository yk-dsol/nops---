package jp.co.ntt_f.ops.operation.mdb.remotectrl.remotectrl.remotectrl;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrloutsdconnect.AirconTemptSetupValChgReqBO;


/**
 * <p>[概 要] MACS空調温度設定値変更要求電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 */
public class MacsAirconTemptSetupValChgReqBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MacsAirconTemptSetupValChgReqBO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 電文IDです。
     */
    public static final String MESSAGE_ID = "LD1003";

    /**
     * MACS空調運転状態変更要求電文のJMS QUEUE の JNDI名です。
     */
    public static final String QUEUE = "jms/RemoteCtrlFuncReqAcceptMDBQueue";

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
     * 遠隔制御設定IDです。
     */
    private long enkseId = NullValueConstants.LONG_NULL;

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
    private MacsAirconTemptSetupValChgReqGroup[] group;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MacsAirconTemptSetupValChgReqBO() {
        super();
        setMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] MACS空調シリアル制御要求電文をコピーします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param msg MACS空調シリアル制御要求電文
     */
    public MacsAirconTemptSetupValChgReqBO(AirconTemptSetupValChgReqBO msg) {
        super(msg);
        setMessageId(MESSAGE_ID);
        sotikbnCd = msg.getSotikbnCd();
        youkyukId = msg.getYoukyukId();
        sotiId = msg.getSotiId();
        hwebFlg = msg.getHwebFlg();
        contlKbn = msg.getContlKbn();
        zoneInfoNum = msg.getZoneInfoNum();
        group = new MacsAirconTemptSetupValChgReqGroup[zoneInfoNum];
        for (int i = 0; i < zoneInfoNum && i < msg.getGroup().length; i++) {
            group[i] = new MacsAirconTemptSetupValChgReqGroup(msg.getGroup()[i]);
        }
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
    public MacsAirconTemptSetupValChgReqGroup[] getGroup() {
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
    public void setGroup(MacsAirconTemptSetupValChgReqGroup[] newGroup) {
        group = newGroup;
    }

    /**
     * <p>[概 要] 遠隔制御設定IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遠隔制御設定ID
     */
    public long getEnkseId() {
        return enkseId;
    }

    /**
     * <p>[概 要] 遠隔制御設定IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEnkseId 遠隔制御設定ID
     */
    public void setEnkseId(long newEnkseId) {
        enkseId = newEnkseId;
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
        sb.append(", enkseId = ");
        sb.append(enkseId);
        sb.append(", hwebFlg = ");
        sb.append(hwebFlg);
        sb.append(", contlKbn = ");
        sb.append(contlKbn);
        sb.append(", zoneInfoNum = ");
        sb.append(zoneInfoNum);
        sb.append(", zoneInfoGroup = {");
        for (int i = 0; i < zoneInfoNum && i < group.length; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(String.valueOf(i));
            sb.append("] = ");
            sb.append(group[i].toString());
        }
        sb.append("}");
        return sb.toString();
    }
}
/*
 * $Log: MacsAirconTemptSetupValChgReqBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
package jp.co.ntt_f.ops.operation.rmi.remotoctrl;

import jp.co.ntt_f.ops.base.message.rmi.AbstractRmiRequestMessage;


/**
 * <p>[概 要] ＭＡＣＳIV空調設備用遠隔制御要求パラメータオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public final class ReqDoAirconEquipRemoteCtrl extends AbstractRmiRequestMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ReqDoAirconEquipRemoteCtrl.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * ゾーン番号（１）です。
     */
    public static final String ZONENO_1 = "1";

    /**
     * ゾーン番号（２）です。
     */
    public static final String ZONENO_2 = "2";

    /**
     * ゾーン番号（３）です。
     */
    public static final String ZONENO_3 = "3";

    /**
     * ゾーン番号（４）です。
     */
    public static final String ZONENO_4 = "4";

    /**
     * ゾーン番号（５）です。
     */
    public static final String ZONENO_5 = "5";

    /**
     * 強制フラグ（通常実行）です。
     */
    public static final String COMPULACTFLAG_NORMAL = "0";

    /**
     * 強制フラグ（強制実行）です。
     */
    public static final String COMPULACTFLAG_COMPUL = "1";

    /**
     * デバイスフラグ（ＰＣ）です。
     */
    public static final String DIVSBTFLAG_PC = "1";

    /**
     * デバイスフラグ（ＰＤＡ）です。
     */
    public static final String DIVSBTFLAG_PDA = "2";

    /**
     * デバイスフラグ（携帯）です。
     */
    public static final String DIVSBTFLAG_PORTABLE = "3";

    /**
     * 監視装置ＩＤです。
     */
    private String sotiId;

    /**
     * 繰り返し数です。
     */
    private String roopCount;

    /**
     * ゾーン番号です。
     */
    private String[] zoneNo;

    /**
     * ユニット番号です。
     */
    private String[] unitNo;

    /**
     * 制御内容です。
     */
    private String[] seigyoNaiyo;

    /**
     * 強制フラグです。
     */
    private String compulActFlag;

    /**
     * デバイスフラグです。
     */
    private String divSbtFlag;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ReqDoAirconEquipRemoteCtrl() {

    }


    /**
     * <p>[概 要] 監視装置ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ＩＤ
     */
    public String getSotiId() {

        return sotiId;
    }


    /**
     * <p>[概 要] 監視装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ＩＤ
     */
    public void setSotiId(String newSotiId) {

        sotiId = newSotiId;
    }


    /**
     * <p>[概 要] 繰り返し数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 繰り返し数
     */
    public String getRoopCount() {

        return roopCount;
    }


    /**
     * <p>[概 要] 繰り返し数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRoopCount 繰り返し数
     */
    public void setRoopCount(String newRoopCount) {

        roopCount = newRoopCount;
    }


    /**
     * <p>[概 要] ゾーン番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ゾーン番号
     */
    public String[] getZoneNo() {

        return zoneNo;
    }


    /**
     * <p>[概 要] ゾーン番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newZoneNo ゾーン番号
     */
    public void setZoneNo(String[] newZoneNo) {

        zoneNo = newZoneNo;
    }


    /**
     * <p>[概 要] ユニット番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユニット番号
     */
    public String[] getUnitNo() {

        return unitNo;
    }


    /**
     * <p>[概 要] ユニット番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUnitNo ユニット番号
     */
    public void setUnitNo(String[] newUnitNo) {

        unitNo = newUnitNo;
    }


    /**
     * <p>[概 要] 制御内容を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 制御内容
     */
    public String[] getSeigyoNaiyo() {

        return seigyoNaiyo;
    }


    /**
     * <p>[概 要] 制御内容を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSeigyoNaiyo 制御内容
     */
    public void setSeigyoNaiyo(String[] newSeigyoNaiyo) {

        seigyoNaiyo = newSeigyoNaiyo;
    }


    /**
     * <p>[概 要] 強制フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 強制フラグ
     */
    public String getCompulActFlag() {

        return compulActFlag;
    }


    /**
     * <p>[概 要] 強制フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCompulActFlag 強制フラグ
     */
    public void setCompulActFlag(String newCompulActFlag) {

        compulActFlag = newCompulActFlag;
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
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] "name = value, name = value, ..." の書式で全てのパラメータの内容を
     *            書式編集した文字列を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer(super.toString());
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", roopCount = ");
        sb.append(roopCount);
        if (zoneNo != null) {
            int length = zoneNo.length;
            for (int i = 0; i < length; i++) {
                sb.append(", zoneNo[");
                sb.append(i);
                sb.append("] = ");
                sb.append(zoneNo[i]);
            }
        } else {
            sb.append(", zoneNo[] = ");
            sb.append(zoneNo);
        }
        if (unitNo != null) {
            int length = unitNo.length;
            for (int i = 0; i < length; i++) {
                sb.append(", unitNo[");
                sb.append(i);
                sb.append("] = ");
                sb.append(unitNo[i]);
            }
        } else {
            sb.append(", unitNo[] = ");
            sb.append(unitNo);
        }
        if (seigyoNaiyo != null) {
            int length = seigyoNaiyo.length;
            for (int i = 0; i < length; i++) {
                sb.append(", seigyoNaiyo[");
                sb.append(i);
                sb.append("] = ");
                sb.append(seigyoNaiyo[i]);
            }
        } else {
            sb.append(", seigyoNaiyo[] = ");
            sb.append(seigyoNaiyo);
        }
        sb.append(", compulActFlag = ");
        sb.append(compulActFlag);
        sb.append(", divSbtFlag = ");
        sb.append(divSbtFlag);
        return new String(sb);
    }
}

/*
 * $Log: ReqDoAirconEquipRemoteCtrl.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
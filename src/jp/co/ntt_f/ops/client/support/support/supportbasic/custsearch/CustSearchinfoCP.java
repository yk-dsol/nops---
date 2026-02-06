package jp.co.ntt_f.ops.client.support.support.supportbasic.custsearch;

/**
 * <p>[概 要] お客様検索画面の画面間パラメータです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 土屋 淳
 */
public class CustSearchinfoCP {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CustSearchinfoCP.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 顧客ＩＤです。
     */
    private String kokyakuId = null;

    /**
     * 会社（お客様）です。
     */
    private String costomerNm = null;

    /**
     * 部署名です。
     */
    private String busyoNm = null;

    /**
     * 担当者名です。
     */
    private String tantoNm = null;

    /**
     * 電話番号です。
     */
    private String telNo = null;



    /**
     * <p>[概 要] 顧客ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 顧客ＩＤ
     */
    public String getKokyakuId() {
        return this.kokyakuId;
    }

    /**
     * <p>[概 要] 顧客ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKokyakuId 顧客ＩＤ
     */
    public void setKokyakuId(String newKokyakuId) {
        this.kokyakuId = newKokyakuId;
    }

    /**
     * <p>[概 要] 会社（お客様）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 会社（お客様）
     */
    public String getCostomerNm() {
        return this.costomerNm;
    }

    /**
     * <p>[概 要] 会社（お客様）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCostomerNm 会社（お客様）
     */
    public void setCostomerNm(String newCostomerNm) {
        this.costomerNm = newCostomerNm;
    }

    /**
     * <p>[概 要] 部署名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 部署名
     */
    public String getBusyoNm() {
        return this.busyoNm;
    }

    /**
     * <p>[概 要] 部署名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBusyoNm 部署名
     */
    public void setBusyoNm(String newBusyoNm) {
        this.busyoNm = newBusyoNm;
    }

    /**
     * <p>[概 要] 担当者名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 担当者名
     */
    public String getTantoNm() {
        return this.tantoNm;
    }

    /**
     * <p>[概 要] 担当者名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTantoNm 担当者名
     */
    public void setTantoNm(String newTantoNm) {
        this.tantoNm = newTantoNm;
    }

    /**
     * <p>[概 要] 電話番号を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電話番号
     */
    public String getTelNo() {
        return this.telNo;
    }

    /**
     * <p>[概 要] 電話番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTelNo 電話番号
     */
    public void setTelNo(String newTelNo) {
        this.telNo = newTelNo;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("kokyakuId = ");
        sb.append(kokyakuId);
        sb.append(", costomerNm = ");
        sb.append(costomerNm);
        sb.append(", busyoNm = ");
        sb.append(busyoNm);
        sb.append(", tantoNm = ");
        sb.append(tantoNm);
        sb.append(", telNo = ");
        sb.append(telNo);

        return sb.toString();
    }
}

/*
 * $Log: CustSearchinfoCP.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

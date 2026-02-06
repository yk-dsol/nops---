package jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.regintmeasdisp;

/**
 * <p>[概 要] 共有警報、ビル状態です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
final class ComAlarmBilStatInfo {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ComAlarmBilStatInfo.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 共有警報（通信異常）です。
     */
    private int comAlarmCommTrbl;

    /**
     * 共有警報（停電・自ビル）です。
     */
    private int comAlarmPowerfailExistThisBil;

    /**
     * 共有警報（停電・他ビル）です。
     */
    private int comAlarmPowerfailExistOtherBil;

    /**
     * 共有警報（ＥＮＧ）です。
     */
    private int comAlarmEng;

    /**
     * 共有警報（Ｂ系・自ビル）です。
     */
    private int comAlarmBSeriesInfoThisBil;

    /**
     * 共有警報（Ｂ系・他ビル）です。
     */
    private int comAlarmBSeriesInfoOtherBil;

    /**
     * ビル状態（入局中）です。
     */
    private int bilStatEnterExist;

    /**
     * ビル状態（特定作業）です。
     */
    private int bilStatSpecifyWorkExist;

    /**
     * ビル状態（停電マスク中）です。
     */
    private int bilStatPowerfailMaskExist;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    ComAlarmBilStatInfo() {

    }

    /**
     * <p>[概 要] ビル状態（入局中）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル状態（入局中）
     */
    public int getBilStatEnterExist() {

        return bilStatEnterExist;
    }

    /**
     * <p>[概 要] ビル状態（停電マスク中）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル状態（停電マスク中）
     */
    public int getBilStatPowerfailMaskExist() {

        return bilStatPowerfailMaskExist;
    }

    /**
     * <p>[概 要] ビル状態（特定作業）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル状態（特定作業）
     */
    public int getBilStatSpecifyWorkExist() {

        return bilStatSpecifyWorkExist;
    }

    /**
     * <p>[概 要] 共有警報（Ｂ系・他ビル）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 共有警報（Ｂ系・他ビル）
     */
    public int getComAlarmBSeriesInfoOtherBil() {

        return comAlarmBSeriesInfoOtherBil;
    }

    /**
     * <p>[概 要] 共有警報（Ｂ系・自ビル）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 共有警報（Ｂ系・自ビル）
     */
    public int getComAlarmBSeriesInfoThisBil() {

        return comAlarmBSeriesInfoThisBil;
    }

    /**
     * <p>[概 要] 共有警報（通信異常）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 共有警報（通信異常）
     */
    public int getComAlarmCommTrbl() {

        return comAlarmCommTrbl;
    }

    /**
     * <p>[概 要] 共有警報（ＥＮＧ）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 共有警報（ＥＮＧ）
     */
    public int getComAlarmEng() {

        return comAlarmEng;
    }

    /**
     * <p>[概 要] 共有警報（停電・他ビル）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 共有警報（停電・他ビル）
     */
    public int getComAlarmPowerfailExistOtherBil() {

        return comAlarmPowerfailExistOtherBil;
    }

    /**
     * <p>[概 要] 共有警報（停電・自ビル）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 共有警報（停電・自ビル）
     */
    public int getComAlarmPowerfailExistThisBil() {

        return comAlarmPowerfailExistThisBil;
    }

    /**
     * <p>[概 要] ビル状態（入局中）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBilStatEnterExist ビル状態（入局中）
     */
    public void setBilStatEnterExist(int newBilStatEnterExist) {

        bilStatEnterExist = newBilStatEnterExist;
    }

    /**
     * <p>[概 要] ビル状態（停電マスク中）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBilStatPowerfailMaskExist ビル状態（停電マスク中）
     */
    public void setBilStatPowerfailMaskExist(int newBilStatPowerfailMaskExist) {

        bilStatPowerfailMaskExist = newBilStatPowerfailMaskExist;
    }

    /**
     * <p>[概 要] ビル状態（特定作業）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBilStatSpecifyWorkExist ビル状態（特定作業）
     */
    public void setBilStatSpecifyWorkExist(int newBilStatSpecifyWorkExist) {

        bilStatSpecifyWorkExist = newBilStatSpecifyWorkExist;
    }

    /**
     * <p>[概 要] 共有警報（Ｂ系・他ビル）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newComAlarmBSeriesInfoOtherBil 共有警報（Ｂ系・他ビル）
     */
    public void setComAlarmBSeriesInfoOtherBil(
        int newComAlarmBSeriesInfoOtherBil) {

        comAlarmBSeriesInfoOtherBil = newComAlarmBSeriesInfoOtherBil;
    }

    /**
     * <p>[概 要] 共有警報（Ｂ系・自ビル）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newComAlarmBSeriesInfoThisBil 共有警報（Ｂ系・自ビル）
     */
    public void setComAlarmBSeriesInfoThisBil(int newComAlarmBSeriesInfoThisBil) {

        comAlarmBSeriesInfoThisBil = newComAlarmBSeriesInfoThisBil;
    }

    /**
     * <p>[概 要] 共有警報（通信異常）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newComAlarmCommTrbl 共有警報（通信異常）
     */
    public void setComAlarmCommTrbl(int newComAlarmCommTrbl) {

        comAlarmCommTrbl = newComAlarmCommTrbl;
    }

    /**
     * <p>[概 要] 共有警報（ＥＮＧ）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newComAlarmEng 共有警報（ＥＮＧ）
     */
    public void setComAlarmEng(int newComAlarmEng) {

        comAlarmEng = newComAlarmEng;
    }

    /**
     * <p>[概 要] 共有警報（停電・他ビル）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newComAlarmPowerfailExistOtherBil 共有警報（停電・他ビル）
     */
    public void setComAlarmPowerfailExistOtherBil(
        int newComAlarmPowerfailExistOtherBil) {

        comAlarmPowerfailExistOtherBil = newComAlarmPowerfailExistOtherBil;
    }

    /**
     * <p>[概 要] 共有警報（停電・自ビル）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newComAlarmPowerfailExistThisBil 共有警報（停電・自ビル）
     */
    public void setComAlarmPowerfailExistThisBil(
        int newComAlarmPowerfailExistThisBil) {

        comAlarmPowerfailExistThisBil = newComAlarmPowerfailExistThisBil;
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

        sb.append("comAlarmCommTrbl = ");
        sb.append(comAlarmCommTrbl);
        sb.append(", comAlarmPowerfailExistThisBil = ");
        sb.append(comAlarmPowerfailExistThisBil);
        sb.append(", comAlarmPowerfailExistOtherBil = ");
        sb.append(comAlarmPowerfailExistOtherBil);
        sb.append(", comAlarmEng = ");
        sb.append(comAlarmEng);
        sb.append(", comAlarmBSeriesInfoThisBil = ");
        sb.append(comAlarmBSeriesInfoThisBil);
        sb.append(", comAlarmBSeriesInfoOtherBil = ");
        sb.append(comAlarmBSeriesInfoOtherBil);
        sb.append(", bilStatEnterExist = ");
        sb.append(bilStatEnterExist);

        sb.append(", bilStatSpecifyWorkExist = ");
        sb.append(bilStatSpecifyWorkExist);
        sb.append(", bilStatPowerfailMaskExist = ");
        sb.append(bilStatPowerfailMaskExist);

        return sb.toString();
    }
}

/*
 * $Log: ComAlarmBilStatInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
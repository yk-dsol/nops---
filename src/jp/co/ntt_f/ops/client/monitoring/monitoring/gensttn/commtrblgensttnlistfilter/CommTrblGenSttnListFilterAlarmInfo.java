package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.commtrblgensttnlistfilter;

import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.AbstractGenSttnListAlarmInfo;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 通信異常発生状況一覧（フィルタ）機能で使用する警報情報を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JDK21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2026/03/30 IV-V1-2-3 変更。</p>
 * <p>Copyright(c) 2005, 2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 * @author 2026/03/30 申 晙燮 IV-V1-2-3 変更
 */
final class CommTrblGenSttnListFilterAlarmInfo extends AbstractGenSttnListAlarmInfo {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CommTrblGenSttnListFilterAlarmInfo.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 地気端子種別 CD です。
     */
    private int tikitansisbtCd = NullValueConstants.INT_NULL;

    /**
     * 警報情報の最新設定値識別CD 1 です。
     */
    private int newestSetteisbtCd1 = NullValueConstants.INT_NULL;

    /**
     * 警報情報の最新時間しきい値 1 設定値です。
     */
    private int newestTm1Value = NullValueConstants.INT_NULL;

    /**
     * 警報情報の最新設定値識別CD 2 設定値です。
     */
    private int newestSetteisbtCd2 = NullValueConstants.INT_NULL;

    /**
     * 警報情報の最新時間しきい値 2 設定値です。
     */
    private int newestTm2Value = NullValueConstants.INT_NULL;

    // IV-V1-2-3 追加開始
    /**
     * ビル情報の簡易RE有無です。
     */
    private boolean bkupREFlag = false;

    /**
     * ビル特異情報フラグです。
     */
    private int billTokuiFlag = NullValueConstants.INT_NULL;

    /**
     * 監視装置特異情報フラグです。
     */
    private int sotiTokuiFlag = NullValueConstants.INT_NULL;

    /**
     * 警報特異情報フラグです。
     */
    private int genTokuiFlag = NullValueConstants.INT_NULL;

    /**
     * 最新通信異常マスク中フラグです。
     */
    private int newestTushincFlg = NullValueConstants.INT_NULL;
    
    // IV-V1-2-3 追加終了

    /**
     * 警報情報の発生計測値情報です。
     */
    private final List genMeasValInfoList = new ArrayList();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    CommTrblGenSttnListFilterAlarmInfo() {
    }

    /**
     * <p>[概 要] 地気端子種別 CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 地気端子種別 CD
     */
    public int getTikitansisbtCd() {
        return this.tikitansisbtCd;
    }

    /**
     * <p>[概 要] 地気端子種別 CD を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTikitansisbtCd 地気端子種別 CD
     */
    public void setTikitansisbtCd(int newTikitansisbtCd) {
        this.tikitansisbtCd = newTikitansisbtCd;
    }

    /**
     * <p>[概 要] 最新設定値識別CD 1 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新設定値識別CD 1
     */
    public int getNewestSetteisbtCd1() {
        return this.newestSetteisbtCd1;
    }

    /**
     * <p>[概 要] 最新設定値識別CD 1 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestSetteisbtCd1 最新設定値識別CD 1
     */
    public void setNewestSetteisbtCd1(int newNewestSetteisbtCd1) {
        this.newestSetteisbtCd1 = newNewestSetteisbtCd1;
    }

    /**
     * <p>[概 要] 最新時間しきい値 1 設定値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新時間しきい値 1 設定値
     */
    public int getNewestTm1Value() {
        return this.newestTm1Value;
    }

    /**
     * <p>[概 要] 最新時間しきい値 1 設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestTm1Value 最新時間しきい値 1 設定値
     */
    public void setNewestTm1Value(int newNewestTm1Value) {
        this.newestTm1Value = newNewestTm1Value;
    }

    /**
     * <p>[概 要] 最新設定値識別CD 2 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新設定値識別CD 2
     */
    public int getNewestSetteisbtCd2() {
        return this.newestSetteisbtCd2;
    }

    /**
     * <p>[概 要] 最新設定値識別CD 2 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestSetteisbtCd2 最新設定値識別CD 2
     */
    public void setNewestSetteisbtCd2(int newNewestSetteisbtCd2) {
        this.newestSetteisbtCd2 = newNewestSetteisbtCd2;
    }

    /**
     * <p>[概 要] 最新時間しきい値 2 設定値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新時間しきい値 2 設定値
     */
    public int getNewestTm2Value() {
        return this.newestTm2Value;
    }

    /**
     * <p>[概 要] 最新時間しきい値 2 設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestTm2Value 最新時間しきい値 2 設定値
     */
    public void setNewestTm2Value(int newNewestTm2Value) {
        this.newestTm2Value = newNewestTm2Value;
    }

    /**
     * <p>[概 要] 警報情報の発生計測値情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生計測値情報
     */
    public List getGenMeasValInfoList() {
        return this.genMeasValInfoList;
    }

    // IV-V1-2-3 追加開始
    /**
     * <p>[概 要] ビル特異情報フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル特異情報フラグ
     */
    public int getBillTokuiFlag() {
        return this.billTokuiFlag;
    }

    /**
     * <p>[概 要] ビル特異情報フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillTokuiFlag ビル特異情報フラグ
     */
    public void setBillTokuiFlag(int newBillTokuiFlag) {
        this.billTokuiFlag = newBillTokuiFlag;
    }

    /**
     * <p>[概 要] 監視装置特異情報フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置特異情報フラグ
     */
    public int  getSotiTokuiFlag() {
        return this.sotiTokuiFlag;
    }

    /**
     * <p>[概 要] 監視装置特異情報フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiTokuiFlag 監視装置特異情報フラグ
     */
    public void setSotiTokuiFlag(int newSotiTokuiFlag) {
        this.sotiTokuiFlag = newSotiTokuiFlag;
    }

    /**
     * <p>[概 要] 警報異情報フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報特異情報フラグ
     */
    public int getGenTokuiFlag() {
        return this.genTokuiFlag;
    }

    /**
     * <p>[概 要] 警報異情報フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenId 警報特異情報フラグ
     */
    public void setGenTokuiFlag(int newGenTokuiFlag) {
        this.genTokuiFlag = newGenTokuiFlag;
    }

    /**
     * <p>[概 要] ビル情報の簡易RE有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易RE有無
     */
    public boolean getBkupREFlag() {
        return this.bkupREFlag;
    }

    /**
     * <p>[概 要] ビル情報の簡易RE有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBkupREFlag 簡易RE有無
     */
    public void setBkupREFlag(boolean newBkupREFlag) {
        this.bkupREFlag = newBkupREFlag;
    }
    
    /**
     * <p>[概 要] 最新通信異常マスク中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新通信異常マスク中フラグ
     */
    public int getNewestTushincFlg() {
        return this.newestTushincFlg;
    }

    /**
     * <p>[概 要] 最新通信異常マスク中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestTushincFlg 最新通信異常マスク中フラグ
     */
    public void setNewestTushincFlg(int newNewestTushincFlg) {
        this.newestTushincFlg = newNewestTushincFlg;
    }
    
    // IV-V1-2-3 追加終了

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());

        // 地気端子種別 CD
        sb.append(", tikitansisbtCd = ");
        sb.append(tikitansisbtCd);

        // 最新設定値識別CD 1
        sb.append(", newestSetteisbtCd1 = ");
        sb.append(newestSetteisbtCd1);

        // 最新時間しきい値 1 設定値
        sb.append(", newestTm1Value = ");
        sb.append(newestTm1Value);

        // 最新設定値識別CD 2
        sb.append(", newestSetteisbtCd2 = ");
        sb.append(newestSetteisbtCd2);

        // 最新時間しきい値 2 設定値
        sb.append(", newestTm2Value = ");
        sb.append(newestTm2Value);

        // 発生計測値情報
        sb.append(", genMeasValInfoList = {");
        sb.append(genMeasValInfoList);
        sb.append("}");

        return sb.toString();
    }
}

/*
 * $Log: CommTrblGenSttnListFilterAlarmInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

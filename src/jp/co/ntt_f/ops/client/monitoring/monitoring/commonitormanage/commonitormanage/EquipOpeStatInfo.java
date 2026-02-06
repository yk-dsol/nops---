package jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage;

import java.util.Date;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 設備運転状態情報を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大畑 康一
 */
public final class EquipOpeStatInfo {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipOpeStatInfo.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * エンジン・蓄電池CDです。
     */
    private String engbatsbtCd;

    /**
     * 装置状態です。
     */
    private int souchiCond = NullValueConstants.INT_NULL;

    /**
     * 運転可能日時です。
     */
    private Date untenDt;

    /**
     * 運転可能初期時間（分）です。
     */
    private int untenImTm = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EquipOpeStatInfo() {
    }

    /**
     * <p>[概 要] 監視装置IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ID
     */
    public String getSotiId() {
        return this.sotiId;
    }

    /**
     * <p>[概 要] 監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ID
     */
    public void setSotiId(String newSotiId) {
        this.sotiId = newSotiId;
    }

    /**
     * <p>[概 要] エンジン・蓄電池CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エンジン・蓄電池CD
     */
    public String getEngbatsbtCd() {
        return this.engbatsbtCd;
    }

    /**
     * <p>[概 要] エンジン・蓄電池CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEngbatsbtCd エンジン・蓄電池CD
     */
    public void setEngbatsbtCd(String newEngbatsbtCd) {
        this.engbatsbtCd = newEngbatsbtCd;
    }

    /**
     * <p>[概 要] 装置状態を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置状態
     */
    public int getSouchiCond() {
        return this.souchiCond;
    }

    /**
     * <p>[概 要] 装置状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSouchiCond 装置状態
     */
    public void setSouchiCond(int newSouchiCond) {
        this.souchiCond = newSouchiCond;
    }

    /**
     * <p>[概 要] 運転可能日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転可能日時
     */
    public Date getUntenDt() {
        return this.untenDt;
    }

    /**
     * <p>[概 要] 運転可能日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUntenDt 運転可能日時
     */
    public void setUntenDt(Date newUntenDt) {
        this.untenDt = newUntenDt;
    }

    /**
     * <p>[概 要] 運転可能初期時間（分）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転可能初期時間（分）
     */
    public int getUntenImTm() {
        return this.untenImTm;
    }

    /**
     * <p>[概 要] 運転可能初期時間（分）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特mにありません。</p>
     * @param newUntenImTm 運転可能初期時間（分）
     */
    public void setUntenImTm(int newUntenImTm) {
        this.untenImTm = newUntenImTm;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        // 監視装置ID
        sb.append("sotiId = ");
        sb.append(sotiId);
        // エンジン・蓄電池CD
        sb.append(", engbatsbtCd = ");
        sb.append(engbatsbtCd);
        // 装置状態
        sb.append(", souchiCond = ");
        sb.append(souchiCond);
        // 運転可能日時
        sb.append(", untenDt = ");
        sb.append(untenDt);
        // 運転可能初期時間（分）
        sb.append(", untenImTm = ");
        sb.append(untenImTm);

        return sb.toString();
    }
}

/*
 * $Log: EquipOpeStatInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
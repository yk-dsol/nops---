package jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.initialloadingaction;

import java.sql.Timestamp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.common.AbstractEquipInfoBO;

/**
 * <p>[概 要] エンジン・蓄電池情報の格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大藪 有理
 * @see AbstractEquipInfoBO
 */
public final class EngStrgbatInfoBO extends AbstractEquipInfoBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EngStrgbatInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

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
    private Timestamp untenDt;

    /**
     * 運転可能初期時間（分）です。
     */
    private int untenImTm = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] エンジン・蓄電池CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エンジン・蓄電池CD
     */
    public String getEngbatsbtCd() {
        return engbatsbtCd;
    }

    /**
     * <p>[概 要] エンジン・蓄電池CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEngbatsbtCd エンジン・蓄電池CD
     */
    public void setEngbatsbtCd(String newEngbatsbtCd) {
        engbatsbtCd = newEngbatsbtCd;
    }

    /**
     * <p>[概 要] 装置状態を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置状態
     */
    public int getSouchiCond() {
        return souchiCond;
    }

    /**
     * <p>[概 要] 装置状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSouchiCond 装置状態
     */
    public void setSouchiCond(int newSouchiCond) {
        souchiCond = newSouchiCond;
    }

    /**
     * <p>[概 要] 運転可能日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転可能日時
     */
    public Timestamp getUntenDt() {
        return untenDt;
    }

    /**
     * <p>[概 要] 運転可能日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUntenDt 運転可能日時
     */
    public void setUntenDt(Timestamp newUntenDt) {
        untenDt = newUntenDt;
    }

    /**
     * <p>[概 要] 運転可能初期時間（分）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転可能初期時間（分）
     */
    public int getUntenImTm() {
        return untenImTm;
    }

    /**
     * <p>[概 要] 運転可能初期時間（分）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUntenImTm 運転可能初期時間（分）
     */
    public void setUntenImTm(int newUntenImTm) {
        untenImTm = newUntenImTm;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append(super.toString());
        sb.append(", engbatsbtCd = ");
        sb.append(engbatsbtCd);
        sb.append(", souchiCond = ");
        sb.append(souchiCond);
        sb.append(", untenDt = ");
        sb.append(untenDt);
        sb.append(", untenImTm = ");
        sb.append(untenImTm);

        return sb.toString();

    }

}

/*
 * $Log: EngStrgbatInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
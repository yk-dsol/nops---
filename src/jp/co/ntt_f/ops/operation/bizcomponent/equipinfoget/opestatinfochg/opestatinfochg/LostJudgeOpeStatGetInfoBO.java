package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.opestatinfochg;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 劣化判定運転状態取得情報格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6 1.6.0, Raspberry 1.3.7</p>
 * <p>[履 歴] 2013/08/13 故障管理ID:0001668 変更</p>
 * <p>Copyright(c) 2005,2013 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 * @author 2013/08/13 水野 陽一 故障管理ID:0001668 変更
 */
public class LostJudgeOpeStatGetInfoBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: LostJudgeOpeStatGetInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * BusinessComponentContextに設定する時のキー名です。
     */
    public static final String PARAM_KEY = "LOSTJUDGEOPESTATGETINFOBO_PARAM_KEY";

    /**
     * 自動劣化判定結果識別です。
     */
    private int autorekkahanteiCd = NullValueConstants.INT_NULL;

    // 故障管理ID:0001668 追加開始
    /**
     * 開始終了ワード待ちステータスです。
     */
     private int rekkaStartEndWordStat = NullValueConstants.INT_NULL;
     // 故障管理ID:0001668 追加終了

    /**
     * 運転状態情報1です。
     */
    private String ope1;

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * 診断計測名称です。
     */
    private String sindanKeisokuNm;

    /**
     * 監視装置履歴IDです。
     */
    private long ksouchiRid = NullValueConstants.LONG_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public LostJudgeOpeStatGetInfoBO() {
    }

    /**
     * <p>[概 要] 自動劣化判定結果識別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自動劣化判定結果識別
     */
    public int getAutorekkahanteiCd() {
        return autorekkahanteiCd;
    }

    /**
     * <p>[概 要] 監視装置履歴IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置履歴ID
     */
    public long getKsouchiRid() {
        return ksouchiRid;
    }

    /**
     * <p>[概 要] 運転状態情報1を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態情報1
     */
    public String getOpe1() {
        return ope1;
    }

    /**
     * <p>[概 要] 診断計測名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 診断計測名称
     */
    public String getSindanKeisokuNm() {
        return sindanKeisokuNm;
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

    // 故障管理ID:0001668 追加開始
    /**
     * <p>[概 要] 開始終了ワード待ちステータスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 開始終了ワード待ちステータス
     */
    public int getRekkaStartEndWordStat() {
        return rekkaStartEndWordStat;
    }
    // 故障管理ID:0001668 追加終了

    /**
     * <p>[概 要] 自動劣化判定結果識別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAutorekkahanteiCd 自動劣化判定結果識別
     */
    public void setAutorekkahanteiCd(int newAutorekkahanteiCd) {
        autorekkahanteiCd = newAutorekkahanteiCd;
    }

    /**
     * <p>[概 要] 監視装置履歴IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKsouchiRid 監視装置履歴ID
     */
    public void setKsouchiRid(long newKsouchiRid) {
        ksouchiRid = newKsouchiRid;
    }

    /**
     * <p>[概 要] 運転状態情報1を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpe1 運転状態情報1
     */
    public void setOpe1(String newOpe1) {
        ope1 = newOpe1;
    }

    /**
     * <p>[概 要] 診断計測名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSindanKeisokuNm 診断計測名称
     */
    public void setSindanKeisokuNm(String newSindanKeisokuNm) {
        sindanKeisokuNm = newSindanKeisokuNm;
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

    // 故障管理ID:0001668 追加開始
    /**
     * <p>[概 要] 開始終了ワード待ちステータスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRekkaStartEndWord 開始終了ワード待ちステータス
     */
    public void setRekkaStartEndWordStat(int newRekkaStartEndWord) {
        rekkaStartEndWordStat = newRekkaStartEndWord;
    }
    // 故障管理ID:0001668 追加終了

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列表現
     */
    public String toString() {
        StringBuffer sb = new StringBuffer("");
        sb.append("autorekkahanteiCd = ");
        sb.append(autorekkahanteiCd);
        sb.append(", ope1 = ");
        sb.append(ope1);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", sindanKeisokuNm = ");
        sb.append(sindanKeisokuNm);
        sb.append(", ksouchiRid = ");
        sb.append(ksouchiRid);
        return sb.toString();
    }
}
/*
 * $Log: LostJudgeOpeStatGetInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

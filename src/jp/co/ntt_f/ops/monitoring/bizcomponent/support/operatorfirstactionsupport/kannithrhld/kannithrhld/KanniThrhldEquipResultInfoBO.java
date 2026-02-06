package jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.kannithrhld.kannithrhld;

import java.math.BigDecimal;
import java.sql.Timestamp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 簡易しきい値監視設備検索の検索結果データビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/12/21 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/21 米谷 幸城 初版
 */
final class KanniThrhldEquipResultInfoBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KanniThrhldEquipResultInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 管理しきい値管理ＩＤです。
     */
    private long kanniShikiiId = NullValueConstants.LONG_NULL;

    /**
     * 簡易しきい値名称です。
     */
    private String kanniShikiiNm = null;

    /**
     * 連絡先です。
     */
    private String renrakuNm = null;

    /**
     * 通知内容です。
     */
    private String tuchiNm = null;

    /**
     * 終了予定日時です。
     */
    private Timestamp endYtiTime = null;

    /**
     * 通知端末種別ＣＤです。
     */
    private int termTuchi = NullValueConstants.INT_NULL;

    /**
     * ビルＩＤです。
     */
    private String billId = null;

    /**
     * 監視装置ＩＤです。
     */
    private String sotiId = null;

    /**
     * 計測内容ＣＤです。
     */
    private int keisokuCd = NullValueConstants.INT_NULL;

    /**
     * 簡易しきい値指定区分です。
     */
    private int kanniKubun = NullValueConstants.INT_NULL;

    /**
     * 簡易しきい値上限値です。
     */
    private BigDecimal kanniUpValue = null;

    /**
     * 簡易しきい値下限値です。
     */
    private BigDecimal kanniDownValue = null;

    /**
     * 上限逸脱開始日時です。
     */
    private Timestamp kanninUpTime = null;

    /**
     * 上限逸脱継続時間です。
     */
    private int kanninUpKeizoku = NullValueConstants.INT_NULL;

    /**
     * 下限逸脱開始日時です。
     */
    private Timestamp kanninDownTime = null;

    /**
     * 下限逸脱継続時間です。
     */
    private int kanninDownKeizoku = NullValueConstants.INT_NULL;

    /**
     * 簡易しきい値逸脱値です。
     */
    private BigDecimal kanniItsudatsuValue = null;

    /**
     * 逸脱判定前フラグです。
     */
    private String itsudatsuJudgeBeforeFlg = null;

    /**
     * 逸脱判定後フラグです。
     */
    private String itsudatsuJudgeAfterFlg = null;

    /**
     * 簡易しきい値ステータスコードです。
     */
    private int kanninStsCd = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] ビルＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルＩＤ
     */
    public String getBillId() {
        return billId;
    }

    /**
     * <p>[概 要] ビルＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルＩＤ
     */
    public void setBillId(String newBillId) {
        this.billId = newBillId;
    }

    /**
     * <p>[概 要] 終了予定日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 終了予定日時
     */
    public Timestamp getEndYtiTime() {
        return endYtiTime;
    }

    /**
     * <p>[概 要] 終了予定日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEndYtiTime 終了予定日時
     */
    public void setEndYtiTime(Timestamp newEndYtiTime) {
        this.endYtiTime = newEndYtiTime;
    }

    /**
     * <p>[概 要] 逸脱判定後フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 逸脱判定後フラグ
     */
    public String getItsudatsuJudgeAfterFlg() {
        return itsudatsuJudgeAfterFlg;
    }

    /**
     * <p>[概 要] 逸脱判定後フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newItsudatsuJudgeAfterFlg 逸脱判定後フラグ
     */
    public void setItsudatsuJudgeAfterFlg(String newItsudatsuJudgeAfterFlg) {
        this.itsudatsuJudgeAfterFlg = newItsudatsuJudgeAfterFlg;
    }

    /**
     * <p>[概 要] 逸脱判定前フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 逸脱判定前フラグ
     */
    public String getItsudatsuJudgeBeforeFlg() {
        return itsudatsuJudgeBeforeFlg;
    }

    /**
     * <p>[概 要] 逸脱判定前フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newItsudatsuJudgeBeforeFlg 逸脱判定前フラグ
     */
    public void setItsudatsuJudgeBeforeFlg(String newItsudatsuJudgeBeforeFlg) {
        this.itsudatsuJudgeBeforeFlg = newItsudatsuJudgeBeforeFlg;
    }

    /**
     * <p>[概 要] 簡易しきい値下限値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易しきい値下限値
     */
    public BigDecimal getKanniDownValue() {
        return kanniDownValue;
    }

    /**
     * <p>[概 要] 簡易しきい値下限値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKanniDownValue 簡易しきい値下限値
     */
    public void setKanniDownValue(BigDecimal newKanniDownValue) {
        this.kanniDownValue = newKanniDownValue;
    }

    /**
     * <p>[概 要] 簡易しきい値逸脱値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易しきい値逸脱値
     */
    public BigDecimal getKanniItsudatsuValue() {
        return kanniItsudatsuValue;
    }

    /**
     * <p>[概 要] 簡易しきい値逸脱値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKanniItsudatsuValue 簡易しきい値逸脱値
     */
    public void setKanniItsudatsuValue(BigDecimal newKanniItsudatsuValue) {
        this.kanniItsudatsuValue = newKanniItsudatsuValue;
    }

    /**
     * <p>[概 要] 監視しきい値指定区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視しきい値指定区分
     */
    public int getKanniKubun() {
        return kanniKubun;
    }

    /**
     * <p>[概 要] 監視しきい値指定区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKanniKubun 監視しきい値指定区分
     */
    public void setKanniKubun(int newKanniKubun) {
        this.kanniKubun = newKanniKubun;
    }

    /**
     * <p>[概 要] 下限逸脱継続時間を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 下限逸脱継続時間
     */
    public int getKanninDownKeizoku() {
        return kanninDownKeizoku;
    }

    /**
     * <p>[概 要] 下限逸脱継続時間を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKanninDownKeizoku 下限逸脱継続時間
     */
    public void setKanninDownKeizoku(int newKanninDownKeizoku) {
        this.kanninDownKeizoku = newKanninDownKeizoku;
    }

    /**
     * <p>[概 要] 下限逸脱開始日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 下限逸脱開始日時
     */
    public Timestamp getKanninDownTime() {
        return kanninDownTime;
    }

    /**
     * <p>[概 要] 下限逸脱開始日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKanninDownTime 下限逸脱開始日時
     */
    public void setKanninDownTime(Timestamp newKanninDownTime) {
        this.kanninDownTime = newKanninDownTime;
    }

    /**
     * <p>[概 要] 簡易しきい値ステータスコードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易しきい値ステータスコード
     */
    public int getKanninStsCd() {
        return kanninStsCd;
    }

    /**
     * <p>[概 要] 簡易しきい値ステータスコードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKanninStsCd 簡易しきい値ステータスコード
     */
    public void setKanninStsCd(int newKanninStsCd) {
        this.kanninStsCd = newKanninStsCd;
    }

    /**
     * <p>[概 要] 上限逸脱継続時間を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 上限逸脱継続時間
     */
    public int getKanninUpKeizoku() {
        return kanninUpKeizoku;
    }

    /**
     * <p>[概 要] 上限逸脱継続時間を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKanninUpKeizoku 上限逸脱継続時間
     */
    public void setKanninUpKeizoku(int newKanninUpKeizoku) {
        this.kanninUpKeizoku = newKanninUpKeizoku;
    }

    /**
     * <p>[概 要] 上限逸脱開始日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 上限逸脱開始日時
     */
    public Timestamp getKanninUpTime() {
        return kanninUpTime;
    }

    /**
     * <p>[概 要] 上限逸脱開始日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKanninUpTime 上限逸脱開始日時
     */
    public void setKanninUpTime(Timestamp newKanninUpTime) {
        this.kanninUpTime = newKanninUpTime;
    }

    /**
     * <p>[概 要] 管理しきい値管理ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 管理しきい値管理ＩＤ
     */
    public long getKanniShikiiId() {
        return kanniShikiiId;
    }

    /**
     * <p>[概 要] 管理しきい値管理ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKanniShikiiId 管理しきい値管理ＩＤ
     */
    public void setKanniShikiiId(long newKanniShikiiId) {
        this.kanniShikiiId = newKanniShikiiId;
    }

    /**
     * <p>[概 要] 簡易しきい値名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易しきい値名称
     */
    public String getKanniShikiiNm() {
        return kanniShikiiNm;
    }

    /**
     * <p>[概 要] 簡易しきい値名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKanniShikiiNm 簡易しきい値名称
     */
    public void setKanniShikiiNm(String newKanniShikiiNm) {
        this.kanniShikiiNm = newKanniShikiiNm;
    }

    /**
     * <p>[概 要] 簡易しきい値上限値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易しきい値上限値
     */
    public BigDecimal getKanniUpValue() {
        return kanniUpValue;
    }

    /**
     * <p>[概 要] 簡易しきい値上限値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKanniUpValue 簡易しきい値上限値
     */
    public void setKanniUpValue(BigDecimal newKanniUpValue) {
        this.kanniUpValue = newKanniUpValue;
    }

    /**
     * <p>[概 要] 計測内容ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測内容ＣＤ
     */
    public int getKeisokuCd() {
        return keisokuCd;
    }

    /**
     * <p>[概 要] 計測内容ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuCd 計測内容ＣＤ
     */
    public void setKeisokuCd(int newKeisokuCd) {
        this.keisokuCd = newKeisokuCd;
    }

    /**
     * <p>[概 要] 連絡先を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡先
     */
    public String getRenrakuNm() {
        return renrakuNm;
    }

    /**
     * <p>[概 要] 連絡先を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenrakuNm 連絡先
     */
    public void setRenrakuNm(String newRenrakuNm) {
        this.renrakuNm = newRenrakuNm;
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
        this.sotiId = newSotiId;
    }

    /**
     * <p>[概 要] 通知端末種別ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知端末種別ＣＤ
     */
    public int getTermTuchi() {
        return termTuchi;
    }

    /**
     * <p>[概 要] 通知端末種別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermTuchi 通知端末種別ＣＤ
     */
    public void setTermTuchi(int newTermTuchi) {
        this.termTuchi = newTermTuchi;
    }

    /**
     * <p>[概 要] 通知内容を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知内容
     */
    public String getTuchiNm() {
        return tuchiNm;
    }

    /**
     * <p>[概 要] 通知内容を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTuchiNm 通知内容
     */
    public void setTuchiNm(String newTuchiNm) {
        this.tuchiNm = newTuchiNm;
    }

    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {

        StringBuffer sb = new StringBuffer("");
        sb.append("kanniShikiiId = [");
        sb.append(kanniShikiiId);
        sb.append("],");
        sb.append("kanniShikiiNm = [");
        sb.append(kanniShikiiNm);
        sb.append("],");
        sb.append("renrakuNm = [");
        sb.append(renrakuNm);
        sb.append("],");
        sb.append("tuchiNm = [");
        sb.append(tuchiNm);
        sb.append("],");
        sb.append("endYtiTime = [");
        sb.append(endYtiTime);
        sb.append("],");
        sb.append("termTuchi = [");
        sb.append(termTuchi);
        sb.append("],");
        sb.append("billId = [");
        sb.append(billId);
        sb.append("],");
        sb.append("sotiId = [");
        sb.append(sotiId);
        sb.append("],");
        sb.append("keisokuCd = [");
        sb.append(keisokuCd);
        sb.append("],");
        sb.append("kanniKubun = [");
        sb.append(kanniKubun);
        sb.append("],");
        sb.append("kanniUpValue = [");
        sb.append(kanniUpValue);
        sb.append("],");
        sb.append("kanniDownValue = [");
        sb.append(kanniDownValue);
        sb.append("],");
        sb.append("kanninUpTime = [");
        sb.append(kanninUpTime);
        sb.append("],");
        sb.append("kanninUpKeizoku = [");
        sb.append(kanninUpKeizoku);
        sb.append("],");
        sb.append("kanninDownTime = [");
        sb.append(kanninDownTime);
        sb.append("],");
        sb.append("kanninDownKeizoku = [");
        sb.append(kanninDownKeizoku);
        sb.append("],");
        sb.append("kanniItsudatsuValue = [");
        sb.append(kanniItsudatsuValue);
        sb.append("],");
        sb.append("itsudatsuJudgeBeforeFlg = [");
        sb.append(itsudatsuJudgeBeforeFlg);
        sb.append("],");
        sb.append("itsudatsuJudgeAfterFlg = [");
        sb.append(itsudatsuJudgeAfterFlg);
        sb.append("],");
        sb.append("kanninStsCd = [");
        sb.append(kanninStsCd);
        sb.append("]");
        return sb.toString();
    }
}

/*
 * $Log: KanniThrhldEquipResultInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

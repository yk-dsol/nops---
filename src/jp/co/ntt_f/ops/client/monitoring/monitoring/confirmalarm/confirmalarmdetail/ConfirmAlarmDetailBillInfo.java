package jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmdetail;

import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] ビル情報とそのビル情報に紐づく警報情報を表現します。</p>
 * <p>[詳 細] 警報キャッシュから取得したビル情報、警報情報を格納します。</p>
 * <p>[備 考] 警報確認詳細機能では１件のビル情報に対して複数件の警報情報を使用します。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2007/02/06 v2_2-18 変更。
 *            2008/01/29 v3_2-365 変更。
 *            2026/02/13 IV-V1-2-3 変更。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 久保 崇
 * @author 2007/02/06 李 可 v2_2-18 変更
 * @author 2008/01/29 方 頴慧 v3_2-365 変更
 * @author 2026/02/13 金 スヒョン IV-V1-2-3 変更
 */
public final class ConfirmAlarmDetailBillInfo {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ConfirmAlarmDetailBillInfo.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 警報キャッシュビル情報のブロック支店名称です。
     */
    private String sitenNm;

    /**
     * 警報キャッシュビル情報の県域支店名称です。
     */
    private String eigyoNm;

    /**
     * 警報キャッシュビル情報のサービスセンタ名称です。
     */
    private String scNm;

    /**
     * 警報キャッシュビル情報のビルランクCDです。
     */
    private int blrankCd = NullValueConstants.INT_NULL;

    /**
     * 警報キャッシュビル情報のビルランク記号です。
     */
    private String billRk;

    /**
     * 警報キャッシュビル情報のビル名称です。
     */
    private String billNm;

    /**
     * 警報キャッシュビル情報のビル読み仮名です。
     */
    private String billKnm;

    /**
     * 警報キャッシュビル情報の監視資産管理会社CDです。
     */
    private int kSisnkaiCd = NullValueConstants.INT_NULL;

    /**
     * 警報キャッシュビル情報の監視資産管理会社名称です。
     */
    private String kSisnkaiNm;

    /**
     * 警報キャッシュビル情報の入局状態です。
     */
    private int enterStat = NullValueConstants.INT_NULL;

    /**
     * 警報キャッシュビル情報の特定作業中フラグです。
     */
    private int tokuteiOnFlg = NullValueConstants.INT_NULL;

    /**
     * 警報キャッシュビル情報のエンジン有無です。
     */
    private int engFlag = NullValueConstants.INT_NULL;
    // v3_2-365 追加開始
    /**
     * 警報キャッシュビル情報のビル特異情報フラグです。
     */
    private int billTokuiFlag = NullValueConstants.INT_NULL;
    // v3_2-365 追加終了
    /**
     * このビル情報に紐付く警報情報です。
     */
    private List alarmInfoList = new ArrayList();
    
    // IV-V1-2-3 追加開始
    /**
     * 警報キャッシュビル情報のＢ系ＭＪ警報（共有）件数です。
     */
    private int mjBComCnt = NullValueConstants.INT_NULL;
    
    /**
     * 警報キャッシュビル情報のＢ系ＭＮ警報（共有）件数です。
     */
    private int mnBComCnt = NullValueConstants.INT_NULL;
    
    /**
     * 警報キャッシュビル情報のＢ系通信異常警報（共有）件数です。
     */
    private int commTrblBComCnt = NullValueConstants.INT_NULL;
    
    /**
     * 警報キャッシュビル情報のＢ系ＭＪ警報件数です。
     */
    private int mjBCnt = NullValueConstants.INT_NULL;
    
    /**
     * 警報キャッシュビル情報のＢ系ＭＮ警報件数です。
     */
    private int mnBCnt = NullValueConstants.INT_NULL;
    
    /**
     * 警報キャッシュビル情報のＢ系通信異常警報件数です。
     */
    private int commTrblBCnt = NullValueConstants.INT_NULL;
    // IV-V1-2-3 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ConfirmAlarmDetailBillInfo() {
    }

    /**
     * <p>[概 要] ビル読み仮名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル読み仮名
     */
    String getBillKnm() {
        return this.billKnm;
    }

    /**
     * <p>[概 要] ビル読み仮名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillKnm ビル読み仮名
     */
    void setBillKnm(String newBillKnm) {
        this.billKnm = newBillKnm;
    }

    /**
     * <p>[概 要] ビル名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル名称
     */
    String getBillNm() {
        return this.billNm;
    }

    /**
     * <p>[概 要] ビル名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillNm ビル名称
     */
    void setBillNm(String newBillNm) {
        this.billNm = newBillNm;
    }

    /**
     * <p>[概 要] ビルランクCDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランクCD
     */
    int getBlrankCd() {
        return this.blrankCd;
    }

    /**
     * <p>[概 要] ビルランクCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBlrankCd ビルランクCD
     */
    void setBlrankCd(int newBlrankCd) {
        this.blrankCd = newBlrankCd;
    }

    /**
     * <p>[概 要] ビルランク記号を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランク記号
     */
    String getBillRk() {
        return this.billRk;
    }

    /**
     * <p>[概 要] ビルランク記号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillRk ビルランク記号
     */
    void setBillRk(String newBillRk) {
        this.billRk = newBillRk;
    }

    /**
     * <p>[概 要] 県域支店名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店名称
     */
    String getEigyoNm() {
        return this.eigyoNm;
    }

    /**
     * <p>[概 要] 県域支店名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoNm 県域支店名称
     */
    void setEigyoNm(String newEigyoNm) {
        this.eigyoNm = newEigyoNm;
    }

    /**
     * <p>[概 要] エンジン有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エンジン有無
     */
    int getEngFlag() {
        return this.engFlag;
    }

    /**
     * <p>[概 要] エンジン有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEngFlag エンジン有無
     */
    void setEngFlag(int newEngFlag) {
        this.engFlag = newEngFlag;
    }

    /**
     * <p>[概 要] 入局状態を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 入局状態
     */
    int getEnterStat() {
        return this.enterStat;
    }

    /**
     * <p>[概 要] 入局状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEnterStat 入局状態
     */
    void setEnterStat(int newEnterStat) {
        this.enterStat = newEnterStat;
    }

    /**
     * <p>[概 要] 監視資産管理会社CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視資産管理会社CD
     */
    int getKSisnkaiCd() {
        return this.kSisnkaiCd;
    }

    /**
     * <p>[概 要] 監視資産管理会社CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiCd 監視資産管理会社CD
     */
    void setKSisnkaiCd(int newSisnkaiCd) {
        this.kSisnkaiCd = newSisnkaiCd;
    }

    /**
     * <p>[概 要] 監視資産管理会社名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視資産管理会社名称
     */
    String getKSisnkaiNm() {
        return this.kSisnkaiNm;
    }

    /**
     * <p>[概 要] 監視資産管理会社名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiNm 監視資産管理会社名称
     */
    void setKSisnkaiNm(String newSisnkaiNm) {
        this.kSisnkaiNm = newSisnkaiNm;
    }

    /**
     * <p>[概 要] サービスセンタ名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタ名称
     */
    String getScNm() {
        return this.scNm;
    }

    /**
     * <p>[概 要] サービスセンタ名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScNm サービスセンタ名称
     */
    void setScNm(String newScNm) {
        this.scNm = newScNm;
    }

    /**
     * <p>[概 要] ブロック支店名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店名称
     */
    String getSitenNm() {
        return sitenNm;
    }

    /**
     * <p>[概 要] ブロック支店名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenNm ブロック支店名称
     */
    void setSitenNm(String newSitenNm) {
        this.sitenNm = newSitenNm;
    }

    /**
     * <p>[概 要] 特定作業中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 特定作業中フラグ
     */
    int getTokuteiOnFlg() {
        return this.tokuteiOnFlg;
    }

    /**
     * <p>[概 要] 特定作業中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTokuteiOnFlg 特定作業中フラグ
     */
    void setTokuteiOnFlg(int newTokuteiOnFlg) {
        this.tokuteiOnFlg = newTokuteiOnFlg;
    }
    // v3_2-365 追加開始
    /**
     * <p>[概 要] ビル特異情報フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル特異情報フラグ
     */
    int getBillTokuiFlg() {
        return this.billTokuiFlag;
    }

    /**
     * <p>[概 要] ビル特異情報フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillTokuiFlag ビル特異情報フラグ
     */
    void setBillTokuiFlg(int newBillTokuiFlag) {
        this.billTokuiFlag = newBillTokuiFlag;
    }
    // v3_2-365 追加終了

    /**
     * <p>[概 要] このビル情報に紐付く警報情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このビル情報に紐付く警報情報
     */
    //v2_2-18 削除行
    //List getAlarmInfoList() {
    public List getAlarmInfoList() {
        return this.alarmInfoList;
    }
    
    // IV-V1-2-3 追加開始
    /**
     * <p>[概 要] Ｂ系ＭＪ警報（共有）件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return Ｂ系ＭＪ警報（共有）件数
     */
    int getMjBComCnt() {
        return this.mjBComCnt;
    }

    /**
     * <p>[概 要] Ｂ系ＭＪ警報（共有）件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMjBComCnt Ｂ系ＭＪ警報（共有）件数
     */
    void setMjBComCnt(int newMjBComCnt) {
        this.mjBComCnt = newMjBComCnt;
    }
    
    /**
     * <p>[概 要] Ｂ系ＭＮ警報（共有）件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return Ｂ系ＭＮ警報（共有）件数
     */
    int getMnBComCnt() {
        return this.mnBComCnt;
    }

    /**
     * <p>[概 要] Ｂ系ＭＮ警報（共有）件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMnBComCnt Ｂ系ＭＮ警報（共有）件数
     */
    void setMnBComCnt(int newMnBComCnt) {
        this.mnBComCnt = newMnBComCnt;
    }
    
    /**
     * <p>[概 要] Ｂ系通信異常警報（共有）件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return Ｂ系通信異常警報（共有）件数
     */
    int getCommTrblBComCnt() {
        return this.commTrblBComCnt;
    }

    /**
     * <p>[概 要] Ｂ系通信異常警報（共有）件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCommTrblComCnt Ｂ系通信異常警報（共有）件数
     */
    void setCommTrblBComCnt(int newCommTrblBComCnt) {
        this.commTrblBComCnt = newCommTrblBComCnt;
    }
    
    /**
     * <p>[概 要] Ｂ系ＭＪ警報件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return Ｂ系ＭＪ警報件数
     */
    int getMjBCnt() {
        return this.mjBCnt;
    }

    /**
     * <p>[概 要] Ｂ系ＭＪ警報件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMjBCnt Ｂ系ＭＪ警報件数
     */
    void setMjBCnt(int newMjBCnt) {
        this.mjBCnt = newMjBCnt;
    }
    
    /**
     * <p>[概 要] Ｂ系ＭＮ警報件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return Ｂ系ＭＮ警報件数
     */
    int getMnBCnt() {
        return this.mnBCnt;
    }

    /**
     * <p>[概 要] Ｂ系ＭＮ警報件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMnBCnt Ｂ系ＭＮ警報件数
     */
    void setMnBCnt(int newMnBCnt) {
        this.mnBCnt = newMnBCnt;
    }
    
    /**
     * <p>[概 要] Ｂ系通信異常警報件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return Ｂ系通信異常警報件数
     */
    int getCommTrblBCnt() {
        return this.commTrblBCnt;
    }

    /**
     * <p>[概 要] Ｂ系通信異常警報件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCommTrblBCnt Ｂ系通信異常警報件数
     */
    void setCommTrblBCnt(int newCommTrblBCnt) {
        this.commTrblBCnt = newCommTrblBCnt;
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

        // ブロック支店名称
        sb.append("sitenNm = ");
        sb.append(sitenNm);
        // 県域支店名称
        sb.append(", eigyoNm = ");
        sb.append(eigyoNm);
        // サービスセンタ名称
        sb.append(", scNm = ");
        sb.append(scNm);
        // ビルランク記号
        sb.append(", billRk = ");
        sb.append(billRk);
        // ビル名称
        sb.append(", billNm = ");
        sb.append(billNm);
        // ビル読み仮名
        sb.append(", billKnm = ");
        sb.append(billKnm);
        // 監視資産管理会社CD
        sb.append(", kSisnkaiCd = ");
        sb.append(kSisnkaiCd);
        // 監視資産管理会社名称
        sb.append(", kSisnkaiNm = ");
        sb.append(kSisnkaiNm);
        // 入局状態
        sb.append(", enterStat = ");
        sb.append(enterStat);
        // 特定作業中フラグ
        sb.append(", tokuteiOnFlg = ");
        sb.append(tokuteiOnFlg);
        // エンジン有無
        sb.append(", engFlag = ");
        sb.append(engFlag);
        // v3_2-365 追加開始
        // ビル特異情報フラグ
        sb.append(", billTokuiFlag = ");
        sb.append(billTokuiFlag);
        // v3_2-365 追加終了
        // 警報情報のリスト
        sb.append(", alarmInfoList = ");
        if (alarmInfoList != null) {
            sb.append("{");
            for (int i = 0; i < alarmInfoList.size(); i++) {
                if (0 < i) {
                    sb.append(", ");
                }
                sb.append("[");
                sb.append(i);
                sb.append("] = {");
                sb.append(alarmInfoList.get(i));
                sb.append("}");
            }
            sb.append("}");
        } else {
            sb.append(alarmInfoList);
        }
        // IV-V1-2-3 追加開始
        // Ｂ系ＭＪ警報（共有）件数
        sb.append(", mjBComCnt = ");
        sb.append(mjBComCnt);
        // Ｂ系ＭＮ警報（共有）件数
        sb.append(", mnBComCnt = ");
        sb.append(mnBComCnt);
        // Ｂ系通信異常警報（共有）件数
        sb.append(", commTrblBComCnt = ");
        sb.append(commTrblBComCnt);
        // Ｂ系ＭＪ警報件数
        sb.append(", mjBCnt = ");
        sb.append(mjBCnt);
        // Ｂ系ＭＮ警報件数
        sb.append(", mnBCnt = ");
        sb.append(mnBCnt);
        // Ｂ系通信異常警報件数
        sb.append(", commTrblBCnt = ");
        sb.append(commTrblBCnt);
        // IV-V1-2-3 追加終了

        return sb.toString();
    }
}

/*
 * $Log: ConfirmAlarmDetailBillInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

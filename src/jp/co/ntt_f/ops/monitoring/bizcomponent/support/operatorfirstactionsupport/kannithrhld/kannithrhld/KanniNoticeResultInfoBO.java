package jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.kannithrhld.kannithrhld;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 簡易しきい値通知情報検索の検索結果データビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/12/22 v3_2-35 新規
 *            2008/04/28 CW32-0499 SIバグ修正。</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/22 米谷 幸城 初版
 * @author 2008/04/28 山田 直樹 CW32-0499 SIバグ修正
 */
final class KanniNoticeResultInfoBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KanniNoticeResultInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ビル名称です。
     */
    private String billNm = null;

    /**
     * ビル読み仮名称です。
     */
    private String billKnm = null;

    /**
     * 設置フロアＣＤです。
     */
    private int floorCd = NullValueConstants.INT_NULL;

    /**
     * 設置フロア名称です。
     */
    private String floorNm = null;

    /**
     * 監視装置ＩＤです。
     */
    private String sotiId = null;

    // CW32-0499 SI追加開始
    /**
     * 計測ＩＤです。
     */
    private String keisokuId = null;
    // CW32-0499 SI追加終了

    /**
     * 機器品名ＣＤです。
     */
    private long kikiCd = NullValueConstants.LONG_NULL;

    /**
     * 監視装置名称（共有）です。
     */
    private String sotNm1 = null;

    /**
     * 監視装置名称（個別）です。
     */
    private String sotNm2 = null;

    /**
     * 号器です。
     */
    private String goki = null;

    /**
     * 資産管理会社ＣＤ（ビル）です。
     */
    private int billSisnkaiCd = NullValueConstants.INT_NULL;

    /**
     * 資産管理会社名称（ビル）です。
     */
    private String billSisnkaiNm = null;

    /**
     * 資産管理会社ＣＤ（装置）です。
     */
    private int sotiSisnkaiCd = NullValueConstants.INT_NULL;

    /**
     * 資産管理会社名称（装置）です。
     */
    private String sotiSisnkaiNm = null;

    /**
     * 資産管理事業所ＣＤです。
     */
    private int sisnjgshCd = NullValueConstants.INT_NULL;

    /**
     * 県域支店ＣＤです。
     */
    private int eigyoCd = NullValueConstants.INT_NULL;

    /**
     * 県域支店名称です。
     */
    private String eigyoNm = null;

    /**
     * サービスセンタＣＤです。
     */
    private int scCd = NullValueConstants.INT_NULL;

    /**
     * サービスセンタ名称です。
     */
    private String scNm = null;

    /**
     * ビルランク記号です。
     */
    private String billRank = null;

    /**
     * <p>[概 要] ビル読み仮名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル読み仮名称
     */
    public String getBillKnm() {
        return billKnm;
    }

    /**
     * <p>[概 要] ビル読み仮名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillKnm ビル読み仮名称
     */
    public void setBillKnm(String newBillKnm) {
        this.billKnm = newBillKnm;
    }

    /**
     * <p>[概 要] ビル名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル名称
     */
    public String getBillNm() {
        return billNm;
    }

    /**
     * <p>[概 要] ビル名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillNm ビル名称
     */
    public void setBillNm(String newBillNm) {
        this.billNm = newBillNm;
    }

    /**
     * <p>[概 要] ビルランク記号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランク記号
     */
    public String getBillRank() {
        return billRank;
    }

    /**
     * <p>[概 要] ビルランク記号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillRank ビルランク記号
     */
    public void setBillRank(String newBillRank) {
        this.billRank = newBillRank;
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤ（ビル）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社ＣＤ（ビル）
     */
    public int getBillSisnkaiCd() {
        return billSisnkaiCd;
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤ（ビル）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillSisnkaiCd 資産管理会社ＣＤ（ビル）
     */
    public void setBillSisnkaiCd(int newBillSisnkaiCd) {
        this.billSisnkaiCd = newBillSisnkaiCd;
    }

    /**
     * <p>[概 要] 資産管理会社名称（ビル）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社名称（ビル）
     */
    public String getBillSisnkaiNm() {
        return billSisnkaiNm;
    }

    /**
     * <p>[概 要] 資産管理会社名称（ビル）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillSisnkaiNm 資産管理会社名称（ビル）
     */
    public void setBillSisnkaiNm(String newBillSisnkaiNm) {
        this.billSisnkaiNm = newBillSisnkaiNm;
    }

    /**
     * <p>[概 要] 県域支店ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店ＣＤ
     */
    public int getEigyoCd() {
        return eigyoCd;
    }

    /**
     * <p>[概 要] 県域支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoCd 県域支店ＣＤ
     */
    public void setEigyoCd(int newEigyoCd) {
        this.eigyoCd = newEigyoCd;
    }

    /**
     * <p>[概 要] 県域支店名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店名称
     */
    public String getEigyoNm() {
        return eigyoNm;
    }

    /**
     * <p>[概 要] 県域支店名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoNm 県域支店名称
     */
    public void setEigyoNm(String newEigyoNm) {
        this.eigyoNm = newEigyoNm;
    }

    /**
     * <p>[概 要] 設置フロアＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロアＣＤ
     */
    public int getFloorCd() {
        return floorCd;
    }

    /**
     * <p>[概 要] 設置フロアＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorCd 設置フロアＣＤ
     */
    public void setFloorCd(int newFloorCd) {
        this.floorCd = newFloorCd;
    }

    /**
     * <p>[概 要] 設置フロア名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロア名称
     */
    public String getFloorNm() {
        return floorNm;
    }

    /**
     * <p>[概 要] 設置フロア名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorNm 設置フロア名称
     */
    public void setFloorNm(String newFloorNm) {
        this.floorNm = newFloorNm;
    }

    /**
     * <p>[概 要] 号器を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 号器
     */
    public String getGoki() {
        return goki;
    }

    /**
     * <p>[概 要] 号器を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGoki 号器
     */
    public void setGoki(String newGoki) {
        this.goki = newGoki;
    }

    /**
     * <p>[概 要] 機器品名ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機器品名ＣＤ
     */
    public long getKikiCd() {
        return kikiCd;
    }

    /**
     * <p>[概 要] 機器品名ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKikiCd 機器品名ＣＤ
     */
    public void setKikiCd(long newKikiCd) {
        this.kikiCd = newKikiCd;
    }

    /**
     * <p>[概 要] サービスセンタＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタＣＤ
     */
    public int getScCd() {
        return scCd;
    }

    /**
     * <p>[概 要] サービスセンタＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScCd サービスセンタＣＤ
     */
    public void setScCd(int newScCd) {
        this.scCd = newScCd;
    }

    /**
     * <p>[概 要] サービスセンタ名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタ名称
     */
    public String getScNm() {
        return scNm;
    }

    /**
     * <p>[概 要] サービスセンタ名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScNm サービスセンタ名称
     */
    public void setScNm(String newScNm) {
        this.scNm = newScNm;
    }

    /**
     * <p>[概 要] 資産管理事業所ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業所ＣＤ
     */
    public int getSisnjgshCd() {
        return sisnjgshCd;
    }

    /**
     * <p>[概 要] 資産管理事業所ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjgshCd 資産管理事業所ＣＤ
     */
    public void setSisnjgshCd(int newSisnjgshCd) {
        this.sisnjgshCd = newSisnjgshCd;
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

    // CW32-0499 SI追加開始
    /**
     * <p>[概 要] 計測ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測ＩＤ
     */
    public String getKeisokuId() {
        return keisokuId;
    }
    /**
     * <p>[概 要] 計測ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuId 計測ＩＤ
     */
    public void setKeisokuId(String newKeisokuId) {
        this.keisokuId = newKeisokuId;
    }
    // CW32-0499 SI追加終了

    /**
     * <p>[概 要] 資産管理会社ＣＤ（装置） を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社ＣＤ（装置）
     */
    public int getSotiSisnkaiCd() {
        return sotiSisnkaiCd;
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤ（装置）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiSisnkaiCd 資産管理会社ＣＤ（装置）
     */
    public void setSotiSisnkaiCd(int newSotiSisnkaiCd) {
        this.sotiSisnkaiCd = newSotiSisnkaiCd;
    }

    /**
     * <p>[概 要] 資産管理会社名称（装置）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社名称（装置）
     */
    public String getSotiSisnkaiNm() {
        return sotiSisnkaiNm;
    }

    /**
     * <p>[概 要] 資産管理会社名称（装置）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiSisnkaiNm 資産管理会社名称（装置）
     */
    public void setSotiSisnkaiNm(String newSotiSisnkaiNm) {
        this.sotiSisnkaiNm = newSotiSisnkaiNm;
    }

    /**
     * <p>[概 要] 監視装置名称（共有） を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置名称（共有）
     */
    public String getSotNm1() {
        return sotNm1;
    }

    /**
     * <p>[概 要] 監視装置名称（共有）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotNm1 監視装置名称（共有）
     */
    public void setSotNm1(String newSotNm1) {
        this.sotNm1 = newSotNm1;
    }

    /**
     * <p>[概 要] 監視装置名称（個別） を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置名称（個別）
     */
    public String getSotNm2() {
        return sotNm2;
    }

    /**
     * <p>[概 要] 監視装置名称（個別）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotNm2 監視装置名称（個別）
     */
    public void setSotNm2(String newSotNm2) {
        this.sotNm2 = newSotNm2;
    }

    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {
        StringBuffer sb = new StringBuffer("");
        sb.append("billNm = [");
        sb.append(billNm);
        sb.append("],");
        sb.append("billKnm = [");
        sb.append(billKnm);
        sb.append("],");
        sb.append("floorCd = [");
        sb.append(floorCd);
        sb.append("],");
        sb.append("floorNm = [");
        sb.append(floorNm);
        sb.append("],");
        sb.append("sotiId = [");
        sb.append(sotiId);
        sb.append("],");
        // CW32-0499 SI追加開始
        sb.append("keisokuId = [");
        sb.append(keisokuId);
        sb.append("],");
        // CW32-0499 SI追加終了
        sb.append("kikiCd = [");
        sb.append(kikiCd);
        sb.append("],");
        sb.append("sotNm1 = [");
        sb.append(sotNm1);
        sb.append("],");
        sb.append("sotNm2 = [");
        sb.append(sotNm2);
        sb.append("],");
        sb.append("goki = [");
        sb.append(goki);
        sb.append("],");
        sb.append("billSisnkaiCd = [");
        sb.append(billSisnkaiCd);
        sb.append("],");
        sb.append("billSisnkaiNm = [");
        sb.append(billSisnkaiNm);
        sb.append("],");
        sb.append("sotiSisnkaiCd = [");
        sb.append(sotiSisnkaiCd);
        sb.append("],");
        sb.append("sotiSisnkaiNm = [");
        sb.append(sotiSisnkaiNm);
        sb.append("],");
        sb.append("sisnjgshCd = [");
        sb.append(sisnjgshCd);
        sb.append("],");
        sb.append("eigyoCd = [");
        sb.append(eigyoCd);
        sb.append("],");
        sb.append("eigyoNm = [");
        sb.append(eigyoNm);
        sb.append("],");
        sb.append("scCd = [");
        sb.append(scCd);
        sb.append("],");
        sb.append("scNm = [");
        sb.append(scNm);
        sb.append("],");
        sb.append("billRank = [");
        sb.append(billRank);
        sb.append("]");

        return sb.toString();
    }
}

/*
 * $Log: KanniNoticeResultInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

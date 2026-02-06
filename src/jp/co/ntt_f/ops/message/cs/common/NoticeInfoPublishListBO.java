package jp.co.ntt_f.ops.message.cs.common;

import java.sql.Timestamp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] アラーム配信電文警報情報を表現します。</p>
 * <p>[詳 細] アラーム配信電文の警報リストです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] </p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 井堀　亮佑
 */
public final class NoticeInfoPublishListBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NoticeInfoPublishListBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * アラーム対象警報管理ＩＤです。
     */
    private long taisyoID = NullValueConstants.LONG_NULL;

    /**
     * 警報ＩＤです。
     */
    private long keihoID = NullValueConstants.LONG_NULL;

    /**
     * 県域支店ＣＤです。
     */
    private int eigyoCD = NullValueConstants.INT_NULL;

    /**
     * 県域支店名称です。
     */
    private String eigyoNM = null;

    /**
     * サービスセンタＣＤです。
     */
    private int scCD = NullValueConstants.INT_NULL;

    /**
     * サービスセンタ名称です。
     */
    private String scNM = null;

    /**
     * ビルＩＤです。
     */
    private String billID = null;

    /**
     * ビル名称です。
     */
    private String billNM = null;

    /**
     * ビル読み仮名です。
     */
    private String billKNM = null;

    /**
     * ビルランク記号です。
     */
    private String billRank = null;

    /**
     * ビル資産管理会社名称です。
     */
    private String billsisanNM = null;

    /**
     * ビル特異情報有無です。
     */
    private int billTokui = NullValueConstants.INT_NULL;

    /**
     * 設置フロアＣＤです。
     */
    private int floorCD = NullValueConstants.INT_NULL;

    /**
     * 設置フロア名称です。
     */
    private String floorNM = null;

    /**
     * 機器品名ＣＤです。
     */
    private long kikiCD = NullValueConstants.LONG_NULL;

    /**
     * 監視装置ＩＤです。
     */
    private String sotiID = null;

    /**
     * 監視装置名称（共有）です。
     */
    private String sotinameCOM = null;

    /**
     * 監視装置名称（個別）です。
     */
    private String sotiName = null;

    /**
     * 号器です。
     */
    private String goKi = null;

    /**
     * 装置資産管理会社名称です。
     */
    private String sotisisanNM = null;

    /**
     * 装置特異情報有無です。
     */
    private int sotiTokui = NullValueConstants.INT_NULL;

    /**
     * 警報種別ＣＤです。
     */
    private int keihousbtCD = NullValueConstants.INT_NULL;

    /**
     * 警報種別名称です。
     */
    private String keihousbtNM = null;

    /**
     * 警報内容ＣＤです。
     */
    private int keihouCD = NullValueConstants.INT_NULL;

    /**
     * 警報内容名称です。
     */
    private String keihouNM = null;

    /**
     * 警報特異情報有無です。
     */
    private int keihoTokui = NullValueConstants.INT_NULL;

    /**
     * 通知日時です。
     */
    private Timestamp noticeTime = null;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public NoticeInfoPublishListBO() {
        super();
    }

    /**
     * <p>[概 要] アラーム対象警報管理ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラーム対象警報管理ＩＤ
     */
    public long getTaisyoID() {
        return taisyoID;
    }

    /**
     * <p>[概 要] アラーム対象警報管理ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaisyoID アラーム対象警報管理ＩＤ
     */
    public void setTaisyoID(long newTaisyoID) {
        taisyoID = newTaisyoID;
    }

    /**
     * <p>[概 要] 警報ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報ＩＤ
     */
    public long getKeihoID() {
        return keihoID;
    }

    /**
     * <p>[概 要] 警報ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoID 警報ＩＤ
     */
    public void setKeihoID(long newKeihoID) {
        keihoID = newKeihoID;
    }

    /**
     * <p>[概 要] 県域支店ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店ＣＤ
     */
    public int getEigyoCD() {
        return eigyoCD;
    }

    /**
     * <p>[概 要] 県域支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoCD 県域支店ＣＤ
     */
    public void setEigyoCD(int newEigyoCD) {
        eigyoCD = newEigyoCD;
    }

    /**
     * <p>[概 要] 県域支店名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店名称
     */
    public String getEigyoNM() {
        return eigyoNM;
    }

    /**
     * <p>[概 要] 県域支店名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoNM 県域支店名称
     */
    public void setEigyoNM(String newEigyoNM) {
        eigyoNM = newEigyoNM;
    }

    /**
     * <p>[概 要] サービスセンタＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタＣＤ
     */
    public int getScCD() {
        return scCD;
    }

    /**
     * <p>[概 要] サービスセンタＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScCD サービスセンタＣＤ
     */
    public void setScCD(int newScCD) {
        scCD = newScCD;
    }

    /**
     * <p>[概 要] サービスセンタ名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタ名称
     */
    public String getScNM() {
        return scNM;
    }

    /**
     * <p>[概 要] サービスセンタ名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScNM サービスセンタ名称
     */
    public void setScNM(String newScNM) {
        scNM = newScNM;
    }

    /**
     * <p>[概 要] ビルＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルＩＤ
     */
    public String getBillID() {
        return billID;
    }

    /**
     * <p>[概 要] ビルＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillID ビルＩＤ
     */
    public void setBillID(String newBillID) {
        billID = newBillID;
    }

    /**
     * <p>[概 要] ビル名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル名称
     */
    public String getBillNM() {
        return billNM;
    }

    /**
     * <p>[概 要] ビル名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillNM ビル名称
     */
    public void setBillNM(String newBillNM) {
        billNM = newBillNM;
    }

    /**
     * <p>[概 要] ビル読み仮名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル読み仮名称
     */
    public String getBillKNM() {
        return billKNM;
    }

    /**
     * <p>[概 要] ビル読み仮名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillKNM ビル読み仮名称
     */
    public void setBillKNM(String newBillKNM) {
        billKNM = newBillKNM;
    }

    /**
     * <p>[概 要] ビルランク記号を取得します。</p>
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
        billRank = newBillRank;
    }

    /**
     * <p>[概 要] ビル資産管理会社名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル資産管理会社名称
     */
    public String getBillsisanNM() {
        return billsisanNM;
    }

    /**
     * <p>[概 要] ビル資産管理会社名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillsisanNM ビル資産管理会社名称
     */
    public void setBillsisanNM(String newBillsisanNM) {
        billsisanNM = newBillsisanNM;
    }

    /**
     * <p>[概 要] ビル特異情報有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル特異情報有無
     */
    public int getBillTokui() {
        return billTokui;
    }

    /**
     * <p>[概 要] ビル特異情報有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillTokui ビル特異情報有無
     */
    public void setBillTokui(int newBillTokui) {
        billTokui = newBillTokui;
    }

    /**
     * <p>[概 要] 設置フロアＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロアＣＤ
     */
    public int getFloorCD() {
        return floorCD;
    }

    /**
     * <p>[概 要] 設置フロアＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorCD 設置フロアＣＤ
     */
    public void setFloorCD(int newFloorCD) {
        floorCD = newFloorCD;
    }

    /**
     * <p>[概 要]  設置フロア名称フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  設置フロア名称
     */
    public String getFloorNM() {
        return floorNM;
    }

    /**
     * <p>[概 要]  設置フロア名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorNM  設置フロア名称
     */
    public void setFloorNM(String newFloorNM) {
        floorNM = newFloorNM;
    }

    /**
     * <p>[概 要] 機器品名ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機器品名ＣＤ
     */
    public long getKikiCD() {
        return kikiCD;
    }

    /**
     * <p>[概 要] 機器品名ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKikiCD 機器品名ＣＤ
     */
    public void setKikiCD(long newKikiCD) {
        kikiCD = newKikiCD;
    }

    /**
     * <p>[概 要] 監視装置ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ＩＤ
     */
    public String getSotiID() {
        return sotiID;
    }

    /**
     * <p>[概 要] 監視装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiID 監視装置ＩＤ
     */
    public void setSotiID(String newSotiID) {
        sotiID = newSotiID;
    }

    /**
     * <p>[概 要] 監視装置名称（共有）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置名称（共有）
     */
    public String getSotinameCOM() {
        return sotinameCOM;
    }

    /**
     * <p>[概 要] 監視装置名称（共有）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotinameCOM 監視装置名称（共有）
     */
    public void setSotinameCOM(String newSotinameCOM) {
        sotinameCOM = newSotinameCOM;
    }

    /**
     * <p>[概 要] 監視装置名称（個別）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置名称（個別）
     */
    public String getSotiName() {
        return sotiName;
    }

    /**
     * <p>[概 要] 監視装置名称（個別）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiName 監視装置名称（個別）
     */
    public void setSotiName(String newSotiName) {
        sotiName = newSotiName;
    }

    /**
     * <p>[概 要] 号器を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 号器
     */
    public String getGoKi() {
        return goKi;
    }

    /**
     * <p>[概 要] 号器を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGoKi 号器
     */
    public void setGoKi(String newGoKi) {
        goKi = newGoKi;
    }

    /**
     * <p>[概 要] 装置資産管理会社名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置資産管理会社名称
     */
    public String getSotisisanNM() {
        return sotisisanNM;
    }

    /**
     * <p>[概 要] 装置資産管理会社名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotisisanNM 装置資産管理会社名称
     */
    public void setSotisisanNM(String newSotisisanNM) {
        sotisisanNM = newSotisisanNM;
    }

    /**
     * <p>[概 要] 装置特異情報有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置特異情報有無
     */
    public int getSotiTokui() {
        return sotiTokui;
    }

    /**
     * <p>[概 要] 装置特異情報有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiTokui 装置特異情報有無
     */
    public void setSotiTokui(int newSotiTokui) {
        sotiTokui = newSotiTokui;
    }

    /**
     * <p>[概 要] 警報種別ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別ＣＤ
     */
    public int getKeihousbtCD() {
        return keihousbtCD;
    }

    /**
     * <p>[概 要] 警報種別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihousbtCD 警報種別ＣＤ
     */
    public void setKeihousbtCD(int newKeihousbtCD) {
        keihousbtCD = newKeihousbtCD;
    }

    /**
     * <p>[概 要] 警報種別名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別名称
     */
    public String getKeihousbtNM() {
        return keihousbtNM;
    }

    /**
     * <p>[概 要] 警報種別名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihousbtNM 警報種別名称
     */
    public void setKeihousbtNM(String newKeihousbtNM) {
        keihousbtNM = newKeihousbtNM;
    }

    /**
     * <p>[概 要] 警報内容ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容ＣＤ
     */
    public int getKeihouCD() {
        return keihouCD;
    }

    /**
     * <p>[概 要] 警報内容CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouCD 警報内容CD
     */
    public void setKeihouCD(int newKeihouCD) {
        keihouCD = newKeihouCD;
    }

    /**
     * <p>[概 要] 警報内容名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容名称
     */
    public String getKeihouNM() {
        return keihouNM;
    }

    /**
     * <p>[概 要] 警報内容名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouNM 警報内容名称
     */
    public void setKeihouNM(String newKeihouNM) {
        keihouNM = newKeihouNM;
    }

    /**
     * <p>[概 要] 警報特異情報有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報特異情報有無
     */
    public int getKeihoTokui() {
        return keihoTokui;
    }

    /**
     * <p>[概 要] 警報特異情報有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoTokui 警報特異情報有無
     */
    public void setKeihoTokui(int newKeihoTokui) {
        keihoTokui = newKeihoTokui;
    }

    /**
     * <p>[概 要] 通知日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知日時
     */
    public Timestamp getNoticeTime() {
        return noticeTime;
    }

    /**
     * <p>[概 要] 通知日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNoticeTime 通知日時
     */
    public void setNoticeTime(Timestamp newNoticeTime) {
        noticeTime = newNoticeTime;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("{taisyoID = ");
        sb.append(taisyoID);
        sb.append(", keihoID = ");
        sb.append(keihoID);
        sb.append(", eigyoCD = ");
        sb.append(eigyoCD);
        sb.append(", eigyoNM = ");
        sb.append(eigyoNM);
        sb.append(", scCD = ");
        sb.append(scCD);
        sb.append(", scNM = ");
        sb.append(scNM);
        sb.append(", billID = ");
        sb.append(billID);
        sb.append(", billNM = ");
        sb.append(billNM);
        sb.append(", billKNM = ");
        sb.append(billKNM);
        sb.append(", billRank = ");
        sb.append(billRank);
        sb.append(", billsisanNM = ");
        sb.append(billsisanNM);
        sb.append(", billTokui = ");
        sb.append(billTokui);
        sb.append(", floorCD = ");
        sb.append(floorCD);
        sb.append(", floorNM = ");
        sb.append(floorNM);
        sb.append(", kikiCD = ");
        sb.append(kikiCD);
        sb.append(", sotiID = ");
        sb.append(sotiID);
        sb.append(", sotinameCOM = ");
        sb.append(sotinameCOM);
        sb.append(", sotiName = ");
        sb.append(sotiName);
        sb.append(", goKi = ");
        sb.append(goKi);
        sb.append(", sotisisanNM = ");
        sb.append(sotisisanNM);
        sb.append(", sotiTokui = ");
        sb.append(sotiTokui);
        sb.append(", keihousbtCD = ");
        sb.append(keihousbtCD);
        sb.append(", keihousbtNM = ");
        sb.append(keihousbtNM);
        sb.append(", keihouCD = ");
        sb.append(keihouCD);
        sb.append(", keihouNM = ");
        sb.append(keihouNM);
        sb.append(", keihoTokui = ");
        sb.append(keihoTokui);
        sb.append(", noticeTime = ");
        sb.append(noticeTime);
        sb.append("}");

        return sb.toString();
    }

}

/*
 * $Log: NoticeInfoPublishListBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

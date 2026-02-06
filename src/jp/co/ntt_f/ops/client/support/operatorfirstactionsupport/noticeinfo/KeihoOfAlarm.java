
package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.noticeinfo;

import java.sql.Timestamp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.common.NoticeInfoPublishListBO;

/**
 * <p>[概 要] アラーム通知画面のアラーム通知警報情報クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[履 歴] 2008/01/10 v3_2-35 新規 </p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/10 方 頴慧  初版
 */

public class KeihoOfAlarm {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KeihoOfAlarm.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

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
     * ビルIDです。
     */
    private String billId = null;

    /**
     * ビル名称です。
     */
    private String billNm = null;

    /**
     * ビル読み仮名称です。
     */
    private String billKNm = null;

    /**
     * ビルランク記号です。
     */
    private String billRk = null;

    /**
     * ビル資産管理会社名称です。
     */
    private String billSisanNM = null;

    /**
     * ビル特異情報有無フラグです。
     */
    private int billTokuiFlg = NullValueConstants.INT_NULL;

    /**
     * 設置フロアCDです。
     */
    private int floorCd = NullValueConstants.INT_NULL;

    /**
     * 設置フロア名称です。
     */
    private String floorNm = null;

    /**
     * 装置ＩＤです。
     */
    private String sotiId = null;

    /**
     * 機器品名ＣＤです。
     */
    private long kikiCD = NullValueConstants.LONG_NULL;

    /**
     * 監視装置名称(共有)です。
     */
    private String sotNm1 = null;

    /**
     * 監視装置名称(個別)です。
     */
    private String sotNm2 = null;

    /**
     * 号器です。
     */
    private String goki = null;

    /**
     * 装置資産管理会社名称です。
     */
    private String sotiSisanNM = null;

    /**
     * 装置特異情報有無フラグです。
     */
    private int sotiTokuiFlg = NullValueConstants.INT_NULL;

    /**
     * アラーム対象警報管理ＩＤです。
     */
    private long taisyoID = NullValueConstants.LONG_NULL;

    /**
     * 警報ＩＤです。
     */
    private long keihoID = NullValueConstants.LONG_NULL;

    /**
     * 警報種別CDです。
     */
    private int keihousbtCd = NullValueConstants.INT_NULL;

    /**
     * 警報種別名称です。
     */
    private String keihousbtNm = null;

    /**
     * 警報内容CDです。
     */
    private int keihouCd = NullValueConstants.INT_NULL;

    /**
     * 警報内容名称です。
     */
    private String keihouNm = null;

    /**
     * 警報特異情報有無フラグです。
     */
    private int keihoTokuiFlg = NullValueConstants.INT_NULL;

    /**
     * 通知日時です。
     */
    private Timestamp noticeTime = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param detailBo 警報リストＢＯ
     */
    public KeihoOfAlarm(NoticeInfoPublishListBO detailBo) {
        // 県域支店CD
        this.eigyoCd =  detailBo.getEigyoCD();
        // 県域支店名称
        this.eigyoNm = detailBo.getEigyoNM();
        // サービスセンタCD
        this.scCd = detailBo.getScCD();
        // サービスセンタ名称
        this.scNm = detailBo.getScNM();
        // ビルID
        this.billId = detailBo.getBillID();
        // ビル名称
        this.billNm = detailBo.getBillNM();
        // ビル読み仮名称
        this.billKNm = detailBo.getBillKNM();
        // ビルランク記号
        this.billRk = detailBo.getBillRank();
        // ビル資産管理会社名称
        this.billSisanNM = detailBo.getBillsisanNM();
        // ビル特異情報有無
        this.billTokuiFlg = detailBo.getBillTokui();
        // 設置フロア名称
        this.floorNm = detailBo.getFloorNM();
        // 装置ＩＤ
        this.sotiId = detailBo.getSotiID();
        // 機器名ＣＤ
        this.kikiCD = detailBo.getKikiCD();
        // 監視装置名称（共有）
        this.sotNm1 = detailBo.getSotinameCOM();
        //  監視装置名称（個別）
        this.sotNm2 = detailBo.getSotiName();
        // 号器
        this.goki = detailBo.getGoKi();
        // 装置資産管理会社
        this.sotiSisanNM = detailBo.getSotisisanNM();
        // 装置特異情報有無
        this.sotiTokuiFlg = detailBo.getSotiTokui();
        // アラーム対象警報管理ＩＤ
        this.taisyoID = detailBo.getTaisyoID();
        // 警報ＩＤ
        this.keihoID = detailBo.getKeihoID();
        // 警報種別ＣＤ
        this.keihousbtCd = detailBo.getKeihousbtCD();
        // 警報種別名称
        this.keihousbtNm = detailBo.getKeihousbtNM();
        // 警報内容CD
        this.keihouCd = detailBo.getKeihouCD();
        // 警報内容名称
        this.keihouNm = detailBo.getKeihouNM();
        // 警報特異情報有無
        this.keihoTokuiFlg = detailBo.getKeihoTokui();
        // 通知日時
        this.noticeTime = detailBo.getNoticeTime();
    }

    /**
     * <p>[概 要] コピーコンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param oldKeiho  コピー元警報情報
     */
    public KeihoOfAlarm(KeihoOfAlarm oldKeiho) {

        // 県域支店CD
        this.eigyoCd =  oldKeiho.getEigyoCd();
        // 県域支店名称
        this.eigyoNm = oldKeiho.getEigyoNm();
        // サービスセンタCD
        this.scCd = oldKeiho.getScCd();
        // サービスセンタ名称
        this.scNm = oldKeiho.getScNm();
        // ビルID
        this.billId = oldKeiho.getBillId();
        // ビル名称
        this.billNm = oldKeiho.getBillNm();
        // ビル読み仮名称
        this.billKNm = oldKeiho.getBillKNm();
        // ビルランク記号
        this.billRk = oldKeiho.getBillRk();
        // ビル資産管理会社名称
        this.billSisanNM = oldKeiho.getBillSisanNM();
        // ビル特異情報有無
        this.billTokuiFlg = oldKeiho.getBillTokuiFlg();
        // 設置フロア名称
        this.floorNm = oldKeiho.getFloorNm();
        // 装置ＩＤ
        this.sotiId = oldKeiho.getSotiId();
        // 機器名ＣＤ
        this.kikiCD = oldKeiho.getKikiCD();
        // 監視装置名称（共有）
        this.sotNm1 = oldKeiho.getSotNm1();
        //  監視装置名称（個別）
        this.sotNm2 = oldKeiho.getSotNm2();
        // 号器
        this.goki = oldKeiho.getGoki();
        // 装置資産管理会社
        this.sotiSisanNM = oldKeiho.getSotiSisanNM();
        // 装置特異情報有無
        this.sotiTokuiFlg = oldKeiho.getSotiTokuiFlg();
        // アラーム対象警報管理ＩＤ
        this.taisyoID = oldKeiho.getTaisyoID();
        // 警報ＩＤ
        this.keihoID = oldKeiho.getKeihoID();
        // 警報種別ＣＤ
        this.keihousbtCd = oldKeiho.getKeihousbtCd();
        // 警報種別名称
        this.keihousbtNm = oldKeiho.getKeihousbtNm();
        // 警報内容CD
        this.keihouCd = oldKeiho.getKeihouCd();
        // 警報内容名称
        this.keihouNm = oldKeiho.getKeihouNm();
        // 警報特異情報有無
        this.keihoTokuiFlg = oldKeiho.getKeihoTokuiFlg();
        // 通知日時
        Timestamp time = new Timestamp(oldKeiho.getNoticeTime().getTime());
        this.noticeTime = time;
    }

    /**
     * <p>[概 要] ビルIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルID
     */

    public String getBillId() {
        return billId;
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
     * <p>[概 要] ビル読み仮名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル読み仮名称
     */

    public String getBillKNm() {
        return billKNm;
    }

    /**
     * <p>[概 要] ビルランク記号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランク記号
     */

    public String getBillRk() {
        return billRk;
    }

    /**
     * <p>[概 要] ビル資産管理会社を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル資産管理会社
     */

    public String getBillSisanNM() {
        return billSisanNM;
    }

    /**
     * <p>[概 要] ビル特異情報有無フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル特異情報有無フラグ
     */

    public boolean isBillTokuiFlg() {
        if (this.billTokuiFlg == 1) {
            return true;
        }
        return false;
    }

    /**
     * <p>[概 要] ビル特異情報有無フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル特異情報有無フラグ
     */

    public int getBillTokuiFlg() {
        return billTokuiFlg;
    }

    /**
     * <p>[概 要] 通知日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知日時
     */

    public Timestamp getNoticeTime() {
        return noticeTime;
    }

    /**
     * <p>[概 要] 県域支店名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店名称
     */

    public int getEigyoCd() {
        return eigyoCd;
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
     * <p>[概 要] 設置フロアＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロアＣＤ
     */
    public int getFloorCd() {
        return floorCd;
    }
    /**
     * <p>[概 要] 県域支店名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店名称
     */

    public String getFloorNm() {
        return floorNm;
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
     * <p>[概 要] アラーム対象警報管理ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラーム対象警報管理ＩＤ
     */

    public long getTaisyoID() {
        return taisyoID;
    }

    /**
     * <p>[概 要] 警報ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報ＩＤ
     */

    public long getKeihoID() {
        return keihoID;
    }

    /**
     * <p>[概 要] 警報特異情報有無フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報特異情報有無フラグ
     */

    public boolean isKeihoTokuiFlg() {
        if (this.keihoTokuiFlg == 1) {
            return true;
        }
        return false;
    }

    /**
     * <p>[概 要] 警報特異情報有無フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報特異情報有無フラグ
     */

    public int getKeihoTokuiFlg() {

        return keihoTokuiFlg;
    }

    /**
     * <p>[概 要] 警報内容CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容CD
     */

    public int getKeihouCd() {
        return keihouCd;
    }
    /**
     * <p>[概 要] 警報内容名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容名称
     */

    public String getKeihouNm() {
        return keihouNm;
    }

    /**
     * <p>[概 要] 警報種別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別CD
     */

    public int getKeihousbtCd() {
        return keihousbtCd;
    }

    /**
     * <p>[概 要] 警報種別名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別名称
     */

    public String getKeihousbtNm() {
        return keihousbtNm;
    }


    /**
     * <p>[概 要] サービスセンタ名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタ名称
     */

    public int getScCd() {
        return scCd;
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
     * <p>[概 要] 装置資産管理会社名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置資産管理会社名称
     */

    public String getSotiSisanNM() {
        return sotiSisanNM;
    }

    /**
     * <p>[概 要] 装置特異情報有無フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置特異情報有無フラグ
     */

    public boolean isSotiTokuiFlg() {

        if (this.sotiTokuiFlg == 1) {
            return true;
        }
        return false;
    }

    /**
     * <p>[概 要] 装置特異情報有無フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置特異情報有無フラグ
     */

    public int getSotiTokuiFlg() {
        return sotiTokuiFlg;
    }

    /**
     * <p>[概 要] 装置ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  装置ＩＤ
     */

    public String getSotiId() {
        return sotiId;
    }

    /**
     * <p>[概 要] 機器品名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機器品名
     */

    public long getKikiCD() {
        return kikiCD;
    }
    /**
     * <p>[概 要] 監視装置名称(共有)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置名称(共有)
     */

    public String getSotNm1() {
        return sotNm1;
    }

    /**
     * <p>[概 要] 監視装置名称(個別)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置名称(個別)
     */

    public String getSotNm2() {
        return sotNm2;
    }
}
/*
 * $Log: KeihoOfAlarm.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
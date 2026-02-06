
package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.noticeinfo;

import java.math.BigDecimal;
import java.sql.Timestamp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.common.KanniThrhldPublishBO;

/**
 * <p>[概 要] アラーム通知画面の簡易しきい値通知情報クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[履 歴] 2008/01/10 v3_2-35 新規</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/10 方 頴慧   初版
 */
public class KnniThrhldOfAlarm {

    /**
     * 県域支店CDです。
     */
    private int eigyoCd = NullValueConstants.INT_NULL;

    /**
     * 県域支店名称です。
     */
    private String eigyoNm = null;

    /**
     * サービスセンタCDです。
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
     * ビル読み仮名です。
     */
    private String billKnm = null;

    /**
     * ビルランク記号です。
     */
    private String billRk = null;

    /**
     * ビル監視資産管理会社名称です。
     */
    private String kSisnkaiNm = null;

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
     * 監視装置ＩＤです。
     */
    private String sotiId = null;

    /**
     * 機器品名ＣＤです。
     */
    private long kikiCd = NullValueConstants.LONG_NULL;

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
    private String sSisnkaiNm = null;

    /**
     * 装置特異情報有無フラグです。
     */
    private int sotiTokuiFlg = NullValueConstants.INT_NULL;;

    /**
     * 入局状態です。
     */
    private int enterState = NullValueConstants.INT_NULL;

    /**
     * RE試験状態です。
     */
    private int reSiken = NullValueConstants.INT_NULL;

    /**
     * 装置試験状態です。
     */
    private int sotiSiken = NullValueConstants.INT_NULL;

    /**
     * 計測内容ＣＤです。
     */
    private int keisokuCd = NullValueConstants.INT_NULL;

    /**
     * 計測内容名称です。
     */
    private String keisokuNm = null;

    /**
     * 極性です。
     */
    private String kyokuseiNm = null;

    /**
     * 計測値です。
     */
    private BigDecimal keisokuValue = null;

    /**
     * 計測単位ＣＤです。
     */
    private int keisokutaniCd = NullValueConstants.INT_NULL;

    /**
     * 計測単位名称です。
     */
    private String keisokutaniNm = null;

    /**
     * 逸脱フラグです。
     */
    private String itsudatuFlg = null;

    /**
     * 終了予定日時です。
     */
    private Timestamp endYoteiTime = null;

    /**
     * 通知端末種別ＣＤです。
     */
    private int termTuchiCd = NullValueConstants.INT_NULL;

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
     * 上限逸脱継続時間です。
     */
    private int upKeizokuValue = NullValueConstants.INT_NULL;

    /**
     * 下限逸脱継続時間です。
     */
    private int downKeizokuValue = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param kanBO  簡易しきい値ＢＯ
     */
    public KnniThrhldOfAlarm(KanniThrhldPublishBO kanBO) {
        // 県域支店CD
        this.eigyoCd = kanBO.getEigyoCd();
        // 県域支店名称
        this.eigyoNm = kanBO.getEigyoNm();
        // サービスセンタCD
        this.scCd = kanBO.getScCd();
        // サービスセンタ名称
        this.scNm = kanBO.getScNm();
        // ビルID
        this.billId = kanBO.getBillId();
        // ビル名称
        this.billNm = kanBO.getBillNm();
        // ビル読み仮名
        this.billKnm = kanBO.getBillKnm();
        // ビルランク記号
        this.billRk = kanBO.getBillRank();
        // ビル資産管理会社名称
        this.kSisnkaiNm = kanBO.getBillSisnkaiNm();
        // ビル特異情報有無
        this.billTokuiFlg = kanBO.getBillTokuiInfoUmu();
        // 設置フロアＣＤ
        this.floorCd = kanBO.getFloorCd();
        // 設置フロア名称
        this.floorNm = kanBO.getFloorNm();
        // 監視装置ＩＤ
        this.sotiId = kanBO.getSotiId();
        // 機器品名ＣＤ
        this.kikiCd = kanBO.getKikiCd();
        // 監視装置名称（共有）
        this.sotNm1 = kanBO.getSotNm1();
        // 監視装置名称（個別）
        this.sotNm2 = kanBO.getSotNm2();
        // 号器
        this.goki = kanBO.getGoki();
        // 装置資産管理会社名称
        this.sSisnkaiNm = kanBO.getSotiSisnkaiNm();
        // 装置特異情報有無
        this.sotiTokuiFlg = kanBO.getSotiTokuiInfoUmu();
        // 入局状態
        this.enterState = kanBO.getEnterSts();
        // ＲＥ試験状態
        this.reSiken = kanBO.getReTestSts();
        // 装置試験状態
        this.sotiSiken = kanBO.getSotiTestSts();
        // 計測内容ＣＤ
        this.keisokuCd = kanBO.getKeisokuCd();
        // 計測内容名称
        this.keisokuNm = kanBO.getKeisokuNm();
        // 極性
        this.kyokuseiNm = kanBO.getKyokusei();
        // 計測値
        if (kanBO.getKeisoku() != null) {
            this.keisokuValue = new BigDecimal(kanBO.getKeisoku().toString());
        }
        // 計測単位名称CD
        this.keisokutaniCd = kanBO.getKeisokutaniCd();
        // 計測単位名称
        this.keisokutaniNm = kanBO.getKeisokutaniNm();
        // 逸脱フラグ
        this.itsudatuFlg = kanBO.getItsudatsuFlg();
        // 終了予定日時
        this.endYoteiTime = kanBO.getEndYtiTime();
        // 通知端末種別
        this.termTuchiCd = kanBO.getTermTuchi();
        // 簡易しきい値指定区分
        this.kanniKubun = kanBO.getKanniKubun();
        // 簡易しきい値上限値
        if (kanBO.getKanniUpValue() != null) {
            this.kanniUpValue = new BigDecimal(kanBO.getKanniUpValue().toString());
        }
        // 簡易しきい値下限値
        if (kanBO.getKanniDownValue() != null) {
            this.kanniDownValue = new BigDecimal(kanBO.getKanniDownValue().toString());
        }
        // 上限逸脱継続時間
        this.upKeizokuValue = kanBO.getKanninUpKeizoku();
        // 下限逸脱継続時間
        this.downKeizokuValue = kanBO.getKanninDownKeizoku();
    }

    /**
     * <p>[概 要] コピーコンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param oldInfo  コピー元簡易しきい値情報
     */
    public KnniThrhldOfAlarm(KnniThrhldOfAlarm oldInfo) {

        // 県域支店CD
        this.eigyoCd = oldInfo.getEigyoCD();
        // 県域支店名称
        this.eigyoNm = oldInfo.getEigyoNm();
        // サービスセンタCD
        this.scCd = oldInfo.getScCD();
        // サービスセンタ名称
        this.scNm = oldInfo.getScNm();
        // ビルID
        this.billId = oldInfo.getBillId();
        // ビル名称
        this.billNm = oldInfo.getBillNm();
        // ビル読み仮名
        this.billKnm = oldInfo.getBillKnm();
        // ビルランク記号
        this.billRk = oldInfo.getBillRk();
        // ビル資産管理会社名称
        this.kSisnkaiNm = oldInfo.getKSisnkaiNm();
        // ビル特異情報有無
        this.billTokuiFlg = oldInfo.getBillTokuiFlg();
        // 設置フロアＣＤ
        this.floorCd = oldInfo.getFloorCD();
        // 設置フロア名称
        this.floorNm = oldInfo.getFloorNm();
        // 監視装置ＩＤ
        this.sotiId = oldInfo.getSotID();
        // 機器品名ＣＤ
        this.kikiCd = oldInfo.getkikiCD();
        // 監視装置名称（共有）
        this.sotNm1 = oldInfo.getSotNm1();
        // 監視装置名称（個別）
        this.sotNm2 = oldInfo.getSotNm2();
        // 号器
        this.goki = oldInfo.getGoki();
        // 装置資産管理会社名称
        this.sSisnkaiNm = oldInfo.getSSisnkaiNm();
        // 装置特異情報有無
        this.sotiTokuiFlg = oldInfo.getSotiTokuiFlg();
        // 入局状態
        this.enterState = oldInfo.getEnterState();
        // ＲＥ試験状態
        this.reSiken = oldInfo.getReTest();
        // 装置試験状態
        this.sotiSiken = oldInfo.getSotiTest();
        // 計測内容ＣＤ
        this.keisokuCd = oldInfo.getKeisokuCD();
        // 計測内容名称
        this.keisokuNm = oldInfo.getKeisokuNm();
        // 極性
        this.kyokuseiNm = oldInfo.getKyokuseiNm();
        // 計測値
        BigDecimal value = null;
        if (oldInfo.getKeisokuValue() != null) {
            value = new BigDecimal(oldInfo.getKeisokuValue().toString());
        }
        this.keisokuValue = value;
        // 計測単位名称CD
        this.keisokutaniCd = oldInfo.getKeisokutaniCD();
        // 計測単位名称
        this.keisokutaniNm = oldInfo.getKeisokutaniNm();
        // 逸脱フラグ
        this.itsudatuFlg = oldInfo.getItsudatuFlg();
        // 終了予定日時
        Timestamp time = new Timestamp(oldInfo.getEndYoteiTime().getTime());
        this.endYoteiTime = time;
        // 通知端末種別
        this.termTuchiCd = oldInfo.getTermTuchiCd();
        // 簡易しきい値指定区分
        this.kanniKubun = oldInfo.getKanniKubun();
        // 簡易しきい値上限値
        BigDecimal upValue = null;
        if (oldInfo.getKanniUpValue() != null) {
            upValue = new BigDecimal(oldInfo.getKanniUpValue().toString());
        }
        this.kanniUpValue = upValue;
        // 簡易しきい値下限値
        BigDecimal downValue = null;
        if (oldInfo.getKanniDownValue() != null) {
            downValue = new BigDecimal(oldInfo.getKanniDownValue().toString());
        }
        this.kanniDownValue = downValue;
        // 上限逸脱継続時間
        this.upKeizokuValue = oldInfo.getUpKeizokuValue();
        // 下限逸脱継続時間
        this.downKeizokuValue = oldInfo.getDownKeizokuValue();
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
     * <p>[概 要] ビルランク記号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランク記号
     */

    public String getBillRk() {
        return billRk;
    }

    /**
     * <p>[概 要] ビル特異情報有無フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル特異情報有無フラグ
     */

    public boolean isBillTokuiFlg() {
        if (billTokuiFlg == 1) {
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
     * <p>[概 要] 県域支店ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店ＣＤ
     */

    public int getEigyoCD() {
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
     * <p>[概 要] 設置フロアＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロアＣＤ
     */

    public int getFloorCD() {
        return floorCd;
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
     * <p>[概 要] 号器を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 号器
     */

    public String getGoki() {
        return goki;
    }

    /**
     * <p>[概 要] サービスセンタＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタＣＤ
     */

    public int getScCD() {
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
     * <p>[概 要] 装置特異情報有無フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置特異情報有無フラグ
     */

    public boolean isSotiTokuiFlg() {
        if (sotiTokuiFlg == 1) {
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
     * <p>[概 要]  監視装置ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  監視装置ＩＤ
     */

    public String getSotID() {
        return sotiId;
    }

    /**
     * <p>[概 要] 機器品名ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  機器品名ＣＤ
     */

    public long getkikiCD() {
        return kikiCd;
    }

    /**
     * <p>[概 要]  監視装置名称(共有)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  監視装置名称(共有)
     */

    public String getSotNm1() {
        return sotNm1;
    }

    /**
     * <p>[概 要] 監視装置名称(個別)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   監視装置名称(個別)
     */

    public String getSotNm2() {
        return sotNm2;
    }

    /**
     * <p>[概 要] ビル読み仮名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   ビル読み仮名
     */

    public String getBillKnm() {
        return billKnm;
    }

    /**
     * <p>[概 要] 入局状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   入局状態
     */

    public int getEnterState() {
        return enterState;
    }

    /**
     * <p>[概 要] 計測内容ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  計測内容ＣＤ
     */

    public int getKeisokuCD() {
        return keisokuCd;
    }

    /**
     * <p>[概 要] 計測内容名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  計測内容名称
     */

    public String getKeisokuNm() {
        return keisokuNm;
    }

    /**
     * <p>[概 要] 計測単位ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  計測単位ＣＤ
     */

    public int getKeisokutaniCD() {
        return keisokutaniCd;
    }
    /**
     * <p>[概 要] 計測単位名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  計測単位名称
     */

    public String getKeisokutaniNm() {
        return keisokutaniNm;
    }

    /**
     * <p>[概 要] 計測値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   計測値
     */

    public BigDecimal getKeisokuValue() {
        return keisokuValue;
    }

    /**
     * <p>[概 要] ビル監視資産管理会社名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   ビル監視資産管理会社名称
     */

    public String getKSisnkaiNm() {
        return kSisnkaiNm;
    }

    /**
     * <p>[概 要] 極性を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   極性
     */

    public String getKyokuseiNm() {
        return kyokuseiNm;
    }

    /**
     * <p>[概 要] RE試験状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   RE試験状態
     */

    public int getReTest() {
        return reSiken;
    }

    /**
     * <p>[概 要] 装置試験状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   装置試験状態
     */

    public int getSotiTest() {
        return sotiSiken;
    }

    /**
     * <p>[概 要] 装置資産管理会社名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   装置資産管理会社名称
     */

    public String getSSisnkaiNm() {
        return sSisnkaiNm;
    }

    /**
     * <p>[概 要] 逸脱フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 逸脱フラグ
     */
    public String getItsudatuFlg() {
        return itsudatuFlg;
    }

    /**
     * <p>[概 要] 終了予定日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 終了予定日時
     */
    public Timestamp getEndYoteiTime() {
        return endYoteiTime;
    }

    /**
     * <p>[概 要] 通知端末種別ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知端末種別ＣＤ
     */
    public int getTermTuchiCd() {
        return termTuchiCd;
    }

    /**
     * <p>[概 要] 簡易しきい値指定区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易しきい値指定区分
     */
    public int getKanniKubun() {
        return kanniKubun;
    }

    /**
     * <p>[概 要] 簡易しきい値上限値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易しきい値上限値
     */
    public  BigDecimal getKanniUpValue() {
        return kanniUpValue;
    }

    /**
     * <p>[概 要] 簡易しきい値下限値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易しきい値下限値
     */
    public  BigDecimal getKanniDownValue() {
        return kanniDownValue;
    }

    /**
     * <p>[概 要] 上限逸脱継続時間を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 上限逸脱継続時間
     */
    public  int getUpKeizokuValue() {
        return upKeizokuValue;
    }

    /**
     * <p>[概 要] 下限逸脱継続時間を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 下限逸脱継続時間
     */
    public  int getDownKeizokuValue() {
        return downKeizokuValue;
    }

}
/*
 * $Log: KnniThrhldOfAlarm.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
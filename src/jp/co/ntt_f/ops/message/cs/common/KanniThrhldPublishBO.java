package jp.co.ntt_f.ops.message.cs.common;

import java.math.BigDecimal;
import java.sql.Timestamp;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 簡易しきい値要求電文クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/12/18 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/18 米谷 幸城 初版
 */
public class KanniThrhldPublishBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KanniThrhldPublishBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 監視SV、配信SV間で使用する簡易しきい値要求電文メッセージIDです。
     */
    public static final String MESSAGE_ID = "CM0002";

    /**
     * 配信SV、端末間で使用する簡易しきい値配信電文メッセージID
     */
    public static final String PUBLISHING_MESSAGE_ID = "AM0002";

    /**
     * 簡易しきい値管理ＩＤ。
     */
    private long kanniShikiiId = NullValueConstants.LONG_NULL;

    /**
     * 簡易しきい値名称。
     */
    private String kanniShikiiNm = null;

    /**
     * 通知日時。
     */
    private Timestamp noticeDate = null;

    /**
     * 連絡先。
     */
    private String renrakuNm = null;

    /**
     * 通知内容。
     */
    private String tuchiNm = null;

    /**
    * 端末グループＩＤ。
    */
    private long termGroupId = NullValueConstants.LONG_NULL;

    /**
     * 県域支店ＣＤ。
     */
    private int eigyoCd = NullValueConstants.INT_NULL;

    /**
     * 県域支店名称。
     */
    private String eigyoNm = null;

    /**
     * サービスセンタＣＤ。
     */
    private int scCd = NullValueConstants.INT_NULL;

    /**
     * サービスセンタ名称。
     */
    private String scNm = null;

    /**
     * ビルＩＤ。
     */
    private String billId = null;

    /**
     * ビル名称。
     */
    private String billNm = null;

    /**
     * ビル読み仮名称。
     */
    private String billKnm = null;

    /**
     * ビルランク記号。
     */
    private String billRank = null;

    /**
     * 資産管理会社ＣＤ（ビル）。
     */
    private int billSisnkaiCd = NullValueConstants.INT_NULL;

    /**
     * 資産管理会社名称（ビル）。
     */
    private String billSisnkaiNm = null;

    /**
     * ビル特異情報有無。
     */
    private int billTokuiInfoUmu = NullValueConstants.INT_NULL;

    /**
     * 入局状態。
     */
    private int enterSts = NullValueConstants.INT_NULL;

    /**
     * 設置フロアＣＤ。
     */
    private int floorCd = NullValueConstants.INT_NULL;

    /**
     * 設置フロア名称。
     */
    private String floorNm = null;

    /**
     * 監視装置ＩＤ。
     */
    private String sotiId = null;

    /**
     * 機器品名ＣＤ。
     */
    private long kikiCd = NullValueConstants.LONG_NULL;

    /**
     * 監視装置名称（共有）。
     */
    private String sotNm1 = null;

    /**
     * 監視装置名称（個別）。
     */
    private String sotNm2 = null;

    /**
     * 号器。
     */
    private String goki = null;

    /**
     * 資産管理会社ＣＤ（装置）。
     */
    private int sotiSisnkaiCd = NullValueConstants.INT_NULL;

    /**
     * 資産管理会社名称（装置）。
     */
    private String sotiSisnkaiNm = null;

    /**
     * 装置特異情報有無。
     */
    private int sotiTokuiInfoUmu = NullValueConstants.INT_NULL;

    /**
     * 資産管理事業所ＣＤ。
     */
    private int sisnjgshCd = NullValueConstants.INT_NULL;

    /**
     * ＲＥ試験状態。
     */
    private int reTestSts = NullValueConstants.INT_NULL;

    /**
     * 装置試験状態。
     */
    private int sotiTestSts = NullValueConstants.INT_NULL;

    /**
     * 計測内容ＣＤ。
     */
    private int keisokuCd = NullValueConstants.INT_NULL;

    /**
     * 計測内容名称。
     */
    private String keisokuNm = null;

    /**
     * 逸脱フラグ。
     */
    private String itsudatsuFlg = null;

    /**
     * 極性。
     */
    private String kyokusei = null;

    /**
     * 計測値。
     */
    private BigDecimal keisoku = null;

    /**
     * 計測単位ＣＤ。
     */
    private int keisokutaniCd = NullValueConstants.INT_NULL;

    /**
     * 計測単位名称。
     */
    private String keisokutaniNm = null;

    /**
     * 終了予定日時。
     */
    private Timestamp endYtiTime = null;

    /**
     * 通知端末種別ＣＤ。
     */
    private int termTuchi = NullValueConstants.INT_NULL;

    /**
     * 簡易しきい値指定区分。
     */
    private int kanniKubun = NullValueConstants.INT_NULL;

    /**
     * 簡易しきい値上限値。
     */
    private BigDecimal kanniUpValue = null;

    /**
     * 簡易しきい値下限値。
     */
    private BigDecimal kanniDownValue = null;

    /**
     * 上限逸脱継続時間。
     */
    private int kanninUpKeizoku = NullValueConstants.INT_NULL;

    /**
     * 下限逸脱継続時間。
     */
    private int kanninDownKeizoku = NullValueConstants.INT_NULL;

    /**
     * 簡易しきい値通知種別。
     */
    private int kanniThrhldNoticeKind = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public KanniThrhldPublishBO() {
        super();
        setMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message  コピーの基になるメッセージ
     */
    public KanniThrhldPublishBO(AbstractCsMessage message) {
        super(message);
    }

    /**
     * <p>[概 要] ビルＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルＩＤ
     */
    public final String getBillId() {
        return billId;
    }

    /**
     * <p>[概 要] ビルＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルＩＤ
     */
    public final void setBillId(String newBillId) {
        this.billId = newBillId;
    }

    /**
     * <p>[概 要] ビル読み仮名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル読み仮名称
     */
    public final String getBillKnm() {
        return billKnm;
    }

    /**
     * <p>[概 要] ビル読み仮名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillKnm ビル読み仮名称
     */
    public final void setBillKnm(String newBillKnm) {
        this.billKnm = newBillKnm;
    }

    /**
     * <p>[概 要] ビル名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル名称
     */
    public final String getBillNm() {
        return billNm;
    }

    /**
     * <p>[概 要] ビル名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillNm ビル名称
     */
    public final void setBillNm(String newBillNm) {
        this.billNm = newBillNm;
    }

    /**
     * <p>[概 要] ビルランク記号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランク記号
     */
    public final String getBillRank() {
        return billRank;
    }

    /**
     * <p>[概 要] ビルランク記号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillRank ビルランク記号
     */
    public final void setBillRank(String newBillRank) {
        this.billRank = newBillRank;
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤ（ビル）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社ＣＤ（ビル）
     */
    public final int getBillSisnkaiCd() {
        return billSisnkaiCd;
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤ（ビル）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillSisnkaiCd 資産管理会社ＣＤ（ビル）
     */
    public final void setBillSisnkaiCd(int newBillSisnkaiCd) {
        this.billSisnkaiCd = newBillSisnkaiCd;
    }

    /**
     * <p>[概 要] 資産管理会社名称（ビル）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社名称（ビル）
     */
    public final String getBillSisnkaiNm() {
        return billSisnkaiNm;
    }

    /**
     * <p>[概 要] 資産管理会社名称（ビル）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillSisnkaiNm 資産管理会社名称（ビル）
     */
    public final void setBillSisnkaiNm(String newBillSisnkaiNm) {
        this.billSisnkaiNm = newBillSisnkaiNm;
    }

    /**
     * <p>[概 要] ビル特異情報有無を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル特異情報有無
     */
    public final int getBillTokuiInfoUmu() {
        return billTokuiInfoUmu;
    }

    /**
     * <p>[概 要] ビル特異情報有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillTokuiInfoUmu ビル特異情報有無
     */
    public final void setBillTokuiInfoUmu(int newBillTokuiInfoUmu) {
        this.billTokuiInfoUmu = newBillTokuiInfoUmu;
    }

    /**
     * <p>[概 要] 県域支店ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店ＣＤ
     */
    public final int getEigyoCd() {
        return eigyoCd;
    }

    /**
     * <p>[概 要] 県域支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoCd 県域支店ＣＤ
     */
    public final void setEigyoCd(int newEigyoCd) {
        this.eigyoCd = newEigyoCd;
    }

    /**
     * <p>[概 要] 県域支店名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店名称
     */
    public final String getEigyoNm() {
        return eigyoNm;
    }

    /**
     * <p>[概 要] 県域支店名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoNm 県域支店名称
     */
    public final void setEigyoNm(String newEigyoNm) {
        this.eigyoNm = newEigyoNm;
    }

    /**
     * <p>[概 要] 終了予定日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 終了予定日時
     */
    public final Timestamp getEndYtiTime() {
        return endYtiTime;
    }

    /**
     * <p>[概 要] 終了予定日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEndYtiTime 終了予定日時
     */
    public final void setEndYtiTime(Timestamp newEndYtiTime) {
        this.endYtiTime = newEndYtiTime;
    }

    /**
     * <p>[概 要] 入局状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 入局状態
     */
    public final int getEnterSts() {
        return enterSts;
    }

    /**
     * <p>[概 要] 入局状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEnterSts 入局状態
     */
    public final void setEnterSts(int newEnterSts) {
        this.enterSts = newEnterSts;
    }

    /**
     * <p>[概 要] 設置フロアＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロアＣＤ
     */
    public final int getFloorCd() {
        return floorCd;
    }

    /**
     * <p>[概 要] 設置フロアＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorCd 設置フロアＣＤ
     */
    public final void setFloorCd(int newFloorCd) {
        this.floorCd = newFloorCd;
    }

    /**
     * <p>[概 要] 設置フロア名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロア名称
     */
    public final String getFloorNm() {
        return floorNm;
    }

    /**
     * <p>[概 要] 設置フロア名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorNm 設置フロア名称
     */
    public final void setFloorNm(String newFloorNm) {
        this.floorNm = newFloorNm;
    }

    /**
     * <p>[概 要] 号器を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 号器
     */
    public final String getGoki() {
        return goki;
    }

    /**
     * <p>[概 要] 号器を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGoki 号器
     */
    public final void setGoki(String newGoki) {
        this.goki = newGoki;
    }

    /**
     * <p>[概 要] 逸脱フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 逸脱フラグ
     */
    public final String getItsudatsuFlg() {
        return itsudatsuFlg;
    }

    /**
     * <p>[概 要] 逸脱フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newItsudatsuFlg 逸脱フラグ
     */
    public final void setItsudatsuFlg(String newItsudatsuFlg) {
        this.itsudatsuFlg = newItsudatsuFlg;
    }

    /**
     * <p>[概 要] 簡易しきい値下限値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易しきい値下限値
     */
    public final BigDecimal getKanniDownValue() {
        return kanniDownValue;
    }

    /**
     * <p>[概 要] 簡易しきい値下限値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKanniDownValue 簡易しきい値下限値
     */
    public final void setKanniDownValue(BigDecimal newKanniDownValue) {
        this.kanniDownValue = newKanniDownValue;
    }

    /**
     * <p>[概 要] 簡易しきい値指定区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易しきい値指定区分
     */
    public final int getKanniKubun() {
        return kanniKubun;
    }

    /**
     * <p>[概 要] 簡易しきい値指定区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKanniKubun 簡易しきい値指定区分
     */
    public final void setKanniKubun(int newKanniKubun) {
        this.kanniKubun = newKanniKubun;
    }

    /**
     * <p>[概 要] 下限逸脱継続時間を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 下限逸脱継続時間
     */
    public final int getKanninDownKeizoku() {
        return kanninDownKeizoku;
    }

    /**
     * <p>[概 要] 下限逸脱継続時間を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKanninDownKeizoku 下限逸脱継続時間
     */
    public final void setKanninDownKeizoku(int newKanninDownKeizoku) {
        this.kanninDownKeizoku = newKanninDownKeizoku;
    }

    /**
     * <p>[概 要] 上限逸脱継続時間を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 上限逸脱継続時間
     */
    public final int getKanninUpKeizoku() {
        return kanninUpKeizoku;
    }

    /**
     * <p>[概 要] 上限逸脱継続時間を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKanninUpKeizoku 上限逸脱継続時間
     */
    public final void setKanninUpKeizoku(int newKanninUpKeizoku) {
        this.kanninUpKeizoku = newKanninUpKeizoku;
    }

    /**
     * <p>[概 要] 簡易しきい値管理ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易しきい値管理ＩＤ
     */
    public final long getKanniShikiiId() {
        return kanniShikiiId;
    }

    /**
     * <p>[概 要] 簡易しきい値管理ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKanniShikiiId 簡易しきい値管理ＩＤ
     */
    public final void setKanniShikiiId(long newKanniShikiiId) {
        this.kanniShikiiId = newKanniShikiiId;
    }

    /**
     * <p>[概 要] 簡易しきい値名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易しきい値名称
     */
    public final String getKanniShikiiNm() {
        return kanniShikiiNm;
    }

    /**
     * <p>[概 要] 簡易しきい値名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKanniShikiiNm 簡易しきい値名称
     */
    public final void setKanniShikiiNm(String newKanniShikiiNm) {
        this.kanniShikiiNm = newKanniShikiiNm;
    }

    /**
     * <p>[概 要] 簡易しきい値通知種別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易しきい値通知種別
     */
    public final int getKanniThrhldNoticeKind() {
        return kanniThrhldNoticeKind;
    }

    /**
     * <p>[概 要] 簡易しきい値通知種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKanniThrhldNoticeKind 簡易しきい値通知種別
     */
    public final void setKanniThrhldNoticeKind(int newKanniThrhldNoticeKind) {
        this.kanniThrhldNoticeKind = newKanniThrhldNoticeKind;
    }

    /**
     * <p>[概 要] 簡易しきい値上限値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易しきい値上限値
     */
    public final BigDecimal getKanniUpValue() {
        return kanniUpValue;
    }

    /**
     * <p>[概 要] 簡易しきい値上限値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKanniUpValue 簡易しきい値上限値
     */
    public final void setKanniUpValue(BigDecimal newKanniUpValue) {
        this.kanniUpValue = newKanniUpValue;
    }

    /**
     * <p>[概 要] 計測値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値
     */
    public final BigDecimal getKeisoku() {
        return keisoku;
    }

    /**
     * <p>[概 要] 計測値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisoku 計測値
     */
    public final void setKeisoku(BigDecimal newKeisoku) {
        this.keisoku = newKeisoku;
    }

    /**
     * <p>[概 要] 計測内容ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測内容ＣＤ
     */
    public final int getKeisokuCd() {
        return keisokuCd;
    }

    /**
     * <p>[概 要] 計測内容ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuCd 計測内容ＣＤ
     */
    public final void setKeisokuCd(int newKeisokuCd) {
        this.keisokuCd = newKeisokuCd;
    }

    /**
     * <p>[概 要] 計測内容名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測内容名称
     */
    public final String getKeisokuNm() {
        return keisokuNm;
    }

    /**
     * <p>[概 要] 計測内容名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuNm 計測内容名称
     */
    public final void setKeisokuNm(String newKeisokuNm) {
        this.keisokuNm = newKeisokuNm;
    }

    /**
     * <p>[概 要] 計測単位ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測単位ＣＤ
     */
    public final int getKeisokutaniCd() {
        return keisokutaniCd;
    }

    /**
     * <p>[概 要] 計測単位ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokutaniCd 計測単位ＣＤ
     */
    public final void setKeisokutaniCd(int newKeisokutaniCd) {
        this.keisokutaniCd = newKeisokutaniCd;
    }

    /**
     * <p>[概 要] 計測単位名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測単位名称
     */
    public final String getKeisokutaniNm() {
        return keisokutaniNm;
    }

    /**
     * <p>[概 要] 計測単位名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokutaniNm 計測単位名称
     */
    public final void setKeisokutaniNm(String newKeisokutaniNm) {
        this.keisokutaniNm = newKeisokutaniNm;
    }

    /**
     * <p>[概 要] 機器品名ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機器品名ＣＤ
     */
    public final long getKikiCd() {
        return kikiCd;
    }

    /**
     * <p>[概 要] 機器品名ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKikiCd 機器品名ＣＤ
     */
    public final void setKikiCd(long newKikiCd) {
        this.kikiCd = newKikiCd;
    }

    /**
     * <p>[概 要] 極性を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 極性
     */
    public final String getKyokusei() {
        return kyokusei;
    }

    /**
     * <p>[概 要] 極性を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKyokusei 極性
     */
    public final void setKyokusei(String newKyokusei) {
        this.kyokusei = newKyokusei;
    }

    /**
     * <p>[概 要] 通知日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知日時
     */
    public final Timestamp getNoticeDate() {
        return noticeDate;
    }

    /**
     * <p>[概 要] 通知日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNoticeDate 通知日時
     */
    public final void setNoticeDate(Timestamp newNoticeDate) {
        this.noticeDate = newNoticeDate;
    }

    /**
     * <p>[概 要] 連絡先を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡先
     */
    public final String getRenrakuNm() {
        return renrakuNm;
    }

    /**
     * <p>[概 要] 連絡先を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenrakuNm 連絡先
     */
    public final void setRenrakuNm(String newRenrakuNm) {
        this.renrakuNm = newRenrakuNm;
    }

    /**
     * <p>[概 要] ＲＥ試験状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＲＥ試験状態
     */
    public final int getReTestSts() {
        return reTestSts;
    }

    /**
     * <p>[概 要] ＲＥ試験状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReTestSts ＲＥ試験状態
     */
    public final void setReTestSts(int newReTestSts) {
        this.reTestSts = newReTestSts;
    }

    /**
     * <p>[概 要] サービスセンタＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタＣＤ
     */
    public final int getScCd() {
        return scCd;
    }

    /**
     * <p>[概 要] サービスセンタＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScCd サービスセンタＣＤ
     */
    public final void setScCd(int newScCd) {
        this.scCd = newScCd;
    }

    /**
     * <p>[概 要] サービスセンタ名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタ名称
     */
    public final String getScNm() {
        return scNm;
    }

    /**
     * <p>[概 要] サービスセンタ名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScNm サービスセンタ名称
     */
    public final void setScNm(String newScNm) {
        this.scNm = newScNm;
    }

    /**
     * <p>[概 要] 資産管理事業所ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業所ＣＤ
     */
    public final int getSisnjgshCd() {
        return sisnjgshCd;
    }

    /**
     * <p>[概 要] 資産管理事業所ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjgshCd 資産管理事業所ＣＤ
     */
    public final void setSisnjgshCd(int newSisnjgshCd) {
        this.sisnjgshCd = newSisnjgshCd;
    }

    /**
     * <p>[概 要] 監視装置ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ＩＤ
     */
    public final String getSotiId() {
        return sotiId;
    }

    /**
     * <p>[概 要] 監視装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ＩＤ
     */
    public final void setSotiId(String newSotiId) {
        this.sotiId = newSotiId;
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤ（装置）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社ＣＤ（装置）
     */
    public final int getSotiSisnkaiCd() {
        return sotiSisnkaiCd;
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤ（装置）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiSisnkaiCd 資産管理会社ＣＤ（装置）
     */
    public final void setSotiSisnkaiCd(int newSotiSisnkaiCd) {
        this.sotiSisnkaiCd = newSotiSisnkaiCd;
    }

    /**
     * <p>[概 要] 資産管理会社名称（装置）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社名称（装置）
     */
    public final String getSotiSisnkaiNm() {
        return sotiSisnkaiNm;
    }

    /**
     * <p>[概 要] 資産管理会社名称（装置）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiSisnkaiNm 資産管理会社名称（装置）
     */
    public final void setSotiSisnkaiNm(String newSotiSisnkaiNm) {
        this.sotiSisnkaiNm = newSotiSisnkaiNm;
    }

    /**
     * <p>[概 要] 装置試験状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置試験状態
     */
    public final int getSotiTestSts() {
        return sotiTestSts;
    }

    /**
     * <p>[概 要] 装置試験状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiTestSts 装置試験状態
     */
    public final void setSotiTestSts(int newSotiTestSts) {
        this.sotiTestSts = newSotiTestSts;
    }

    /**
     * <p>[概 要] 装置特異情報有無を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置特異情報有無
     */
    public final int getSotiTokuiInfoUmu() {
        return sotiTokuiInfoUmu;
    }

    /**
     * <p>[概 要] 装置特異情報有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiTokuiInfoUmu 装置特異情報有無
     */
    public final void setSotiTokuiInfoUmu(int newSotiTokuiInfoUmu) {
        this.sotiTokuiInfoUmu = newSotiTokuiInfoUmu;
    }

    /**
     * <p>[概 要] 監視装置名称（共有）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置名称（共有）
     */
    public final String getSotNm1() {
        return sotNm1;
    }

    /**
     * <p>[概 要] 監視装置名称（共有）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotNm1 監視装置名称（共有）
     */
    public final void setSotNm1(String newSotNm1) {
        this.sotNm1 = newSotNm1;
    }

    /**
     * <p>[概 要] 監視装置名称（個別）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置名称（個別）
     */
    public final String getSotNm2() {
        return sotNm2;
    }

    /**
     * <p>[概 要] 監視装置名称（個別）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotNm2 監視装置名称（個別）
     */
    public final void setSotNm2(String newSotNm2) {
        this.sotNm2 = newSotNm2;
    }

    /**
     * <p>[概 要] 端末グループＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末グループＩＤ
     */
    public final long getTermGroupId() {
        return termGroupId;
    }

    /**
     * <p>[概 要] 端末グループＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermGroupId 端末グループＩＤ
     */
    public final void setTermGroupId(long newTermGroupId) {
        this.termGroupId = newTermGroupId;
    }

    /**
     * <p>[概 要] 通知端末種別ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知端末種別ＣＤ
     */
    public final int getTermTuchi() {
        return termTuchi;
    }

    /**
     * <p>[概 要] 通知端末種別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermTuchi 通知端末種別ＣＤ
     */
    public final void setTermTuchi(int newTermTuchi) {
        this.termTuchi = newTermTuchi;
    }

    /**
     * <p>[概 要] 通知内容を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知内容
     */
    public final String getTuchiNm() {
        return tuchiNm;
    }

    /**
     * <p>[概 要] 通知内容を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTuchiNm 通知内容
     */
    public final void setTuchiNm(String newTuchiNm) {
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

        sb.append(super.toString());
        sb.append(",");
        sb.append("kanniShikiiId = [");
        sb.append(kanniShikiiId);
        sb.append("],");
        sb.append("kanniShikiiNm = [");
        sb.append(kanniShikiiNm);
        sb.append("],");
        sb.append("noticeDate = [");
        sb.append(noticeDate);
        sb.append("],");
        sb.append("renrakuNm = [");
        sb.append(renrakuNm);
        sb.append("],");
        sb.append("tuchiNm = [");
        sb.append(tuchiNm);
        sb.append("],");
        sb.append("termGroupId = [");
        sb.append(termGroupId);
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
        sb.append("billId = [");
        sb.append(billId);
        sb.append("],");
        sb.append("billNm = [");
        sb.append(billNm);
        sb.append("],");
        sb.append("billKnm = [");
        sb.append(billKnm);
        sb.append("],");
        sb.append("billRank = [");
        sb.append(billRank);
        sb.append("],");
        sb.append("billSisnkaiCd = [");
        sb.append(billSisnkaiCd);
        sb.append("],");
        sb.append("billSisnkaiNm = [");
        sb.append(billSisnkaiNm);
        sb.append("],");
        sb.append("billTokuiInfoUmu = [");
        sb.append(billTokuiInfoUmu);
        sb.append("],");
        sb.append("enterSts = [");
        sb.append(enterSts);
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
        sb.append("sotiSisnkaiCd = [");
        sb.append(sotiSisnkaiCd);
        sb.append("],");
        sb.append("sotiSisnkaiNm = [");
        sb.append(sotiSisnkaiNm);
        sb.append("],");
        sb.append("sotiTokuiInfoUmu = [");
        sb.append(sotiTokuiInfoUmu);
        sb.append("],");
        sb.append("sisnjgshCd = [");
        sb.append(sisnjgshCd);
        sb.append("],");
        sb.append("reTestSts = [");
        sb.append(reTestSts);
        sb.append("],");
        sb.append("sotiTestSts = [");
        sb.append(sotiTestSts);
        sb.append("],");
        sb.append("keisokuCd = [");
        sb.append(keisokuCd);
        sb.append("],");
        sb.append("keisokuNm = [");
        sb.append(keisokuNm);
        sb.append("],");
        sb.append("itsudatsuFlg = [");
        sb.append(itsudatsuFlg);
        sb.append("],");
        sb.append("kyokusei = [");
        sb.append(kyokusei);
        sb.append("],");
        sb.append("keisoku = [");
        sb.append(keisoku);
        sb.append("],");
        sb.append("keisokutaniCd = [");
        sb.append(keisokutaniCd);
        sb.append("],");
        sb.append("keisokutaniNm = [");
        sb.append(keisokutaniNm);
        sb.append("],");
        sb.append("endYtiTime = [");
        sb.append(endYtiTime);
        sb.append("],");
        sb.append("termTuchi = [");
        sb.append(termTuchi);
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
        sb.append("kanninUpKeizoku = [");
        sb.append(kanninUpKeizoku);
        sb.append("],");
        sb.append("kanninDownKeizoku = [");
        sb.append(kanninDownKeizoku);
        sb.append("],");
        sb.append("kanniThrhldNoticeKind = [");
        sb.append(kanniThrhldNoticeKind);
        sb.append("]");

        return sb.toString();
    }

    /**
     * <p>[概 要] ビル停電管理電文のディープコピーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル停電管理電文
     */
    public Object clone() {

        KanniThrhldPublishBO kanniThrhldPublish = new KanniThrhldPublishBO(this);

        kanniThrhldPublish.setKanniShikiiId(this.kanniShikiiId);
        kanniThrhldPublish.setKanniShikiiNm(this.kanniShikiiNm);
        kanniThrhldPublish.setNoticeDate(this.noticeDate);
        kanniThrhldPublish.setRenrakuNm(this.renrakuNm);
        kanniThrhldPublish.setTuchiNm(this.tuchiNm);
        kanniThrhldPublish.setTermGroupId(this.termGroupId);
        kanniThrhldPublish.setEigyoCd(this.eigyoCd);
        kanniThrhldPublish.setEigyoNm(this.eigyoNm);
        kanniThrhldPublish.setScCd(this.scCd);
        kanniThrhldPublish.setScNm(this.scNm);
        kanniThrhldPublish.setBillId(this.billId);
        kanniThrhldPublish.setBillNm(this.billNm);
        kanniThrhldPublish.setBillKnm(this.billKnm);
        kanniThrhldPublish.setBillRank(this.billRank);
        kanniThrhldPublish.setBillSisnkaiCd(this.billSisnkaiCd);
        kanniThrhldPublish.setBillSisnkaiNm(this.billSisnkaiNm);
        kanniThrhldPublish.setBillTokuiInfoUmu(this.billTokuiInfoUmu);
        kanniThrhldPublish.setEnterSts(this.enterSts);
        kanniThrhldPublish.setFloorCd(this.floorCd);
        kanniThrhldPublish.setFloorNm(this.floorNm);
        kanniThrhldPublish.setSotiId(this.sotiId);
        kanniThrhldPublish.setKikiCd(this.kikiCd);
        kanniThrhldPublish.setSotNm1(this.sotNm1);
        kanniThrhldPublish.setSotNm2(this.sotNm2);
        kanniThrhldPublish.setGoki(this.goki);
        kanniThrhldPublish.setSotiSisnkaiCd(this.sotiSisnkaiCd);
        kanniThrhldPublish.setSotiSisnkaiNm(this.sotiSisnkaiNm);
        kanniThrhldPublish.setSotiTokuiInfoUmu(this.sotiTokuiInfoUmu);
        kanniThrhldPublish.setSisnjgshCd(this.sisnjgshCd);
        kanniThrhldPublish.setReTestSts(this.reTestSts);
        kanniThrhldPublish.setSotiTestSts(this.sotiTestSts);
        kanniThrhldPublish.setKeisokuCd(this.keisokuCd);
        kanniThrhldPublish.setKeisokuNm(this.keisokuNm);
        kanniThrhldPublish.setItsudatsuFlg(this.itsudatsuFlg);
        kanniThrhldPublish.setKyokusei(this.kyokusei);
        kanniThrhldPublish.setKeisoku(this.keisoku);
        kanniThrhldPublish.setKeisokutaniCd(this.keisokutaniCd);
        kanniThrhldPublish.setKeisokutaniNm(this.keisokutaniNm);
        kanniThrhldPublish.setEndYtiTime(this.endYtiTime);
        kanniThrhldPublish.setTermTuchi(this.termTuchi);
        kanniThrhldPublish.setKanniKubun(this.kanniKubun);
        kanniThrhldPublish.setKanniUpValue(this.kanniUpValue);
        kanniThrhldPublish.setKanniDownValue(this.kanniDownValue);
        kanniThrhldPublish.setKanninUpKeizoku(this.kanninUpKeizoku);
        kanniThrhldPublish.setKanninDownKeizoku(this.kanninDownKeizoku);
        kanniThrhldPublish.setKanniThrhldNoticeKind(this.kanniThrhldNoticeKind);

        return kanniThrhldPublish;
    }
}

/*
 * $Log: KanniThrhldPublishBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

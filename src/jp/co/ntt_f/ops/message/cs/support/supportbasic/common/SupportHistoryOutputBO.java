package jp.co.ntt_f.ops.message.cs.support.supportbasic.common;

import java.sql.Timestamp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 対応履歴BOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 宋 万発
 */
public class SupportHistoryOutputBO
        implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportHistoryOutputBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 処理番号を取得するキーです。
     */
    public static final String SHORI_NO_KEY = "A_SHORI_NO";

    /**
     * 試験項目名称を取得するキーです。
     */
    public static final String SKNKOMOKU_NM_KEY = "A_SKNKOMOKU_NM";

    /**
     * 運転状態情報項目件数を取得するキーです。
     */
    public static final String RUNSTATUS_COUNT_KEY = "RUNSTATUS_COUNT";

    /**
     * 設備Ｉ／Ｆ種別を取得するキーです。
     */
    public static final String SOTI_IF_CD_KEY = "A_SOTI_IF_CD";

    /**
     * エリア支店CDを取得するキーです。
     */
    public static final String SITEN_CD_KEY = "A_SITEN_CD";

    /**
     * 県域支店CDを取得するキーです。
     */
    public static final String EIGYO_CD_KEY = "A_EIGYO_CD";

    /**
     * サービスセンタCDを取得するキーです。
     */
    public static final String SC_CD_KEY = "A_SC_CD";

    /**
     * ビルIDを取得するキーです。
     */
    public static final String BILL_ID_KEY = "A_BILL_ID";

    /**
     * 設備親装置IDを取得するキーです。
     */
    public static final String SOTI_ID_KEY = "A_SOTI_ID";

    /**
     * 設備子装置IDを取得するキーです。
     */
    public static final String KO_SOTI_ID_KEY = "A_KO_SOTI_ID";

    /**
     * 対応履歴IDです。
     */
    private long taiouRid = NullValueConstants.LONG_NULL;

    /**
     * 対応基本IDです。
     */
    private long taiouId = NullValueConstants.LONG_NULL;

    /**
     * 対応日時です。
     */
    private Timestamp taiouMdt;

    /**
     * 対応区分CDです。
     */
    private int taiouKbn = NullValueConstants.INT_NULL;

    /**
     * 対応内容です。
     */
    private String taiouNaiyo;

    /**
     * 連絡手段CDです。
     */
    private int renrakusCd = NullValueConstants.INT_NULL;

    /**
     * 連絡方向です。
     */
    private int renrakuDom = NullValueConstants.INT_NULL;

    /**
     * 連絡結果です。
     */
    private int renrakuKeka = NullValueConstants.INT_NULL;

    /**
     * 発行者ブロック支店CDです。
     */
    private int haSitenCd = NullValueConstants.INT_NULL;

    /**
     * 自社名称です。
     */
    private String jisya;

    /**
     * 自部門名称です。
     */
    private String jibmn;

    /**
     * ユーザIDです。
     */
    private String userId;

    /**
     * 対応者名称です。
     */
    private String taiouNm;

    /**
     * 発行者ユーザ区分CDです。
     */
    private int haUserkbnCd = NullValueConstants.INT_NULL;

    /**
     * 相手先会社名称です。
     */
    private String audiCompNm;

    /**
     * 相手先部門名称です。
     */
    private String audiBumnNm;

    /**
     * 相手先対応者名(混在)です。
     */
    private String audiTaioTaNm;

    /**
     * 相手先連絡番号です。
     */
    private String audiTel;

    /**
     * ブロック支店CDです。
     */
    private int sitenCd = NullValueConstants.INT_NULL;

    /**
     * ブロック支店履歴IDです。
     */
    private long sitenRid = NullValueConstants.LONG_NULL;

    /**
     * 県域支店CDです。
     */
    private int eigyoCd = NullValueConstants.INT_NULL;

    /**
     * 県域支店履歴IDです。
     */
    private long eigyoRid = NullValueConstants.LONG_NULL;

    /**
     * サービスセンタCDです。
     */
    private int scCd = NullValueConstants.INT_NULL;

    /**
     * サービスセンタ履歴IDです。
     */
    private long scRid = NullValueConstants.LONG_NULL;

    /**
     * ビルIDです。
     */
    private String billId;

    /**
     * ビル履歴IDです。
     */
    private long billRid = NullValueConstants.LONG_NULL;

    /**
     * ビル名称(混在)です。
     */
    private String billTaNm;

    /**
     * 設置フロアCDです。
     */
    private int floorCd = NullValueConstants.INT_NULL;

    /**
     * 設置フロア名称(混在)です。
     */
    private String floorTaNm;

    /**
     * 対応装置種別CDです。
     */
    private int taiouSotisbtCd = NullValueConstants.INT_NULL;

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * 監視装置履歴IDです。
     */
    private long ksouchiRid = NullValueConstants.LONG_NULL;

    /**
     * 対応装置名称です。
     */
    private String taiouSotNm;

    /**
     * 監視装置名称(個別)です。
     */
    private String sotNm2;

    /**
     * 号器です。
     */
    private int goki = NullValueConstants.INT_NULL;

    /**
     * 資産管理会社履歴ID(ビル)です。
     */
    private long sisnkaiBkRid = NullValueConstants.LONG_NULL;

    /**
     * 資産管理会社CD(装置･混在)です。
     */
    private int sisnkaiSotaCd = NullValueConstants.INT_NULL;

    /**
     * 資産管理会社履歴ID(装置)です。
     */
    private long sisnkaiSoRid = NullValueConstants.LONG_NULL;

    /**
     * 資産管理会社名称(混在)です。
     */
    private String sisnkaiTaNm;

    /**
     * 資産管理事業所CDです。
     */
    private int sisnjgshCd = NullValueConstants.INT_NULL;

    /**
     * 資産管理事業所履歴IDです。
     */
    private long sisnjgshRid = NullValueConstants.LONG_NULL;

    /**
     * 資産管理事業所名称です。
     */
    private String sisnjgshNm;

    /**
     * ユニット数です。
     */
    private int unitSu = NullValueConstants.INT_NULL;

    /**
     * 発生･復旧フラグです。
     */
    private int heHuFlg = NullValueConstants.INT_NULL;

    /**
     * 警報内容CDです。
     */
    private int keihouCd = NullValueConstants.INT_NULL;

    /**
     * 警報内容名称(混在)です。
     */
    private String keihouTaNm;

    /**
     * 警報種別CDです。
     */
    private int keihousbtCd = NullValueConstants.INT_NULL;

    /**
     * 警報種別名称です。
     */
    private String keihousbtNm;

    /**
     * 警報日時識別です。
     */
    private int keihodtSbt = NullValueConstants.INT_NULL;

    /**
     * 警報識別CDです。
     */
    private int keihoSibtCd = NullValueConstants.INT_NULL;

    /**
     * 警報識別詳細CDです。
     */
    private int keihoSistCd = NullValueConstants.INT_NULL;

    /**
     * 対応分類CDです。
     */
    private int taioubunruiCd = NullValueConstants.INT_NULL;

    /**
     * 対応分類名称です。
     */
    private String taioubunruiNm;

    /**
     * 停電マスクフラグです。
     */
    private int tidenmskFlg = NullValueConstants.INT_NULL;

    /**
     * 停電マスク中フラグです。
     */
    private int tidenmskcFlg = NullValueConstants.INT_NULL;

    /**
     * 警報マスクフラグです。
     */
    private int keihoMskFlg = NullValueConstants.INT_NULL;

    /**
     * 警報マスク中フラグです。
     */
    private int keihoMskcFlg = NullValueConstants.INT_NULL;

    /**
     * B系マスク中フラグです。
     */
    private int bkeiFlg = NullValueConstants.INT_NULL;

    /**
     * 新設中試験モードフラグです。
     */
    private int sinsetuFlg = NullValueConstants.INT_NULL;

    /**
     * RE試験中フラグです。
     */
    private int resikenFlg = NullValueConstants.INT_NULL;

    /**
     * 装置試験中フラグです。
     */
    private int sikenFlg = NullValueConstants.INT_NULL;

    /**
     * 遠隔試験中フラグです。
     */
    private int ensikenFlg = NullValueConstants.INT_NULL;

    /**
     * 通信異常マスク中フラグです。
     */
    private int tushincFlg = NullValueConstants.INT_NULL;

    /**
     * 放電マスク中フラグです。
     */
    private int houdenFlg = NullValueConstants.INT_NULL;

    /**
     * 診断グループ識別です。
     */
    private String shindanG;

    /**
     * 警報計測値グループIDです。
     */
    private long keisokuGid = NullValueConstants.LONG_NULL;

    /**
     * 連絡･情報配信履歴IDです。
     */
    private long renHaisnSId = NullValueConstants.LONG_NULL;

    /**
     * NG要因です。
     */
    private String ngYouin;

    /**
     * 警報共有フラグです。
     */
    private int kyoyuFlg = NullValueConstants.INT_NULL;

    /**
     * 警報共有フラグ名称です。
     */
    private String kyoyuFlgNm;

    /**
     * 対応区分名称です。
     */
    private String taiouKbnNm;

    /**
     * 東西ＯＰＣ識別ＣＤです。
     */
    private int opssbtCd = NullValueConstants.INT_NULL;

    /**
     * ブロック支店名称です。
     */
    private String sitenNm;

    /**
     * 県域支店名称です。
     */
    private String eigyoNm;

    /**
     * サービスセンタ名称です。
     */
    private String scNm;

    /**
     * ビル読み仮名称です。
     */
    private String billKnm;

    /**
     * ビルランクCDです。
     */
    private int blrankCd = NullValueConstants.INT_NULL;

    /**
     * 特定作業中フラグです。
     */
    private int tokuteiOnFlg = NullValueConstants.INT_NULL;

    /**
     * エンジン有無です。
     */
    private int engineFlg = NullValueConstants.INT_NULL;

    /**
     * 資産管理会社ＣＤです（ビル）。
     */
    private int sisnkaiBkCd = NullValueConstants.INT_NULL;

    /**
     * 資産管理会社名称です（ビル）。
     */
    private String sisnkaiBkNm;

    /**
     * ビルランク名称です。
     */
    private String blrankNm;

    /**
     * 連絡手段です。
     */
    private String renrakusNm;

    /**
     * 連絡結果名称です。
     */
    private String renrakuKekaNm;

    /**
     * メール受領確認日時です。
     */
    private Timestamp audiJryoDt;

    /**
     * 関連ファイル数です。
     */
    private int relatedFileCnt = NullValueConstants.INT_NULL;

    /**
     * 設備群ＣＤです。
     */
    private int sotignCd = NullValueConstants.INT_NULL;

    /**
     * 設備群名称です。
     */
    private String sotignNm = null;

    /**
     * 設備種別群ＣＤです。
     */
    private int sotisbtCd = NullValueConstants.INT_NULL;

    /**
     * 設備種別群名称です。
     */
    private String sotisbtNm = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SupportHistoryOutputBO() {
        super();
    }

    /**
     * <p>[概 要] 対応履歴IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応履歴ID
     */
    public long getTaiouRid() {
        return taiouRid;
    }

    /**
     * <p>[概 要] 対応履歴IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouRid 対応履歴ID
     */
    public void setTaiouRid(long newTaiouRid) {
        taiouRid = newTaiouRid;
    }

    /**
     * <p>[概 要] 対応基本IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応基本ID
     */
    public long getTaiouId() {
        return taiouId;
    }

    /**
     * <p>[概 要] 対応基本IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouId 対応基本ID
     */
    public void setTaiouId(long newTaiouId) {
        taiouId = newTaiouId;
    }

    /**
     * <p>[概 要] 対応日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応日時
     */
    public Timestamp getTaiouMdt() {
        return taiouMdt;
    }

    /**
     * <p>[概 要] 対応日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouMdt 対応日時
     */
    public void setTaiouMdt(Timestamp newTaiouMdt) {
        taiouMdt = newTaiouMdt;
    }

    /**
     * <p>[概 要] 対応区分CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応区分CD
     */
    public int getTaiouKbn() {
        return taiouKbn;
    }

    /**
     * <p>[概 要] 対応区分CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouKbn 対応区分CD
     */
    public void setTaiouKbn(int newTaiouKbn) {
        taiouKbn = newTaiouKbn;
    }

    /**
     * <p>[概 要] 対応内容を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応内容
     */
    public String getTaiouNaiyo() {
        return taiouNaiyo;
    }

    /**
     * <p>[概 要] 対応内容を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouNaiyo 対応内容
     */
    public void setTaiouNaiyo(String newTaiouNaiyo) {
        taiouNaiyo = newTaiouNaiyo;
    }

    /**
     * <p>[概 要] 連絡手段CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡手段CD
     */
    public int getRenrakusCd() {
        return renrakusCd;
    }

    /**
     * <p>[概 要] 連絡手段CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenrakusCd 連絡手段CD
     */
    public void setRenrakusCd(int newRenrakusCd) {
        renrakusCd = newRenrakusCd;
    }

    /**
     * <p>[概 要] 連絡方向を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡方向
     */
    public int getRenrakuDom() {
        return renrakuDom;
    }

    /**
     * <p>[概 要] 連絡方向を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenrakuDom 連絡方向
     */
    public void setRenrakuDom(int newRenrakuDom) {
        renrakuDom = newRenrakuDom;
    }

    /**
     * <p>[概 要] 連絡結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡結果
     */
    public int getRenrakuKeka() {
        return renrakuKeka;
    }

    /**
     * <p>[概 要] 連絡結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenrakuKeka 連絡結果
     */
    public void setRenrakuKeka(int newRenrakuKeka) {
        renrakuKeka = newRenrakuKeka;
    }

    /**
     * <p>[概 要] 発行者ブロック支店CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発行者ブロック支店CD
     */
    public int getHaSitenCd() {
        return haSitenCd;
    }

    /**
     * <p>[概 要] 発行者ブロック支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHaSitenCd 発行者ブロック支店CD
     */
    public void setHaSitenCd(int newHaSitenCd) {
        haSitenCd = newHaSitenCd;
    }

    /**
     * <p>[概 要] 自社名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自社名称
     */
    public String getJisya() {
        return jisya;
    }

    /**
     * <p>[概 要] 自社名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newJisya 自社名称
     */
    public void setJisya(String newJisya) {
        jisya = newJisya;
    }

    /**
     * <p>[概 要] 自部門名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自部門名称
     */
    public String getJibmn() {
        return jibmn;
    }

    /**
     * <p>[概 要] 自部門名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newJibmn 自部門名称
     */
    public void setJibmn(String newJibmn) {
        jibmn = newJibmn;
    }

    /**
     * <p>[概 要] ユーザIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザID
     */
    public String getUserId() {
        return userId;
    }

    /**
     * <p>[概 要] ユーザIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public void setUserId(String newUserId) {
        userId = newUserId;
    }

    /**
     * <p>[概 要] 対応者名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応者名称
     */
    public String getTaiouNm() {
        return taiouNm;
    }

    /**
     * <p>[概 要] 対応者名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouNm 対応者名称
     */
    public void setTaiouNm(String newTaiouNm) {
        taiouNm = newTaiouNm;
    }

    /**
     * <p>[概 要] 発行者ユーザ区分CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発行者ユーザ区分CD
     */
    public int getHaUserkbnCd() {
        return haUserkbnCd;
    }

    /**
     * <p>[概 要] 発行者ユーザ区分CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHaUserkbnCd 発行者ユーザ区分CD
     */
    public void setHaUserkbnCd(int newHaUserkbnCd) {
        haUserkbnCd = newHaUserkbnCd;
    }

    /**
     * <p>[概 要] 相手先会社名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 相手先会社名称
     */
    public String getAudiCompNm() {
        return audiCompNm;
    }

    /**
     * <p>[概 要] 相手先会社名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAudiCompNm 相手先会社名称
     */
    public void setAudiCompNm(String newAudiCompNm) {
        audiCompNm = newAudiCompNm;
    }

    /**
     * <p>[概 要] 相手先部門名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 相手先部門名称
     */
    public String getAudiBumnNm() {
        return audiBumnNm;
    }

    /**
     * <p>[概 要] 相手先部門名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAudiBumnNm 相手先部門名称
     */
    public void setAudiBumnNm(String newAudiBumnNm) {
        audiBumnNm = newAudiBumnNm;
    }

    /**
     * <p>[概 要] 相手先対応者名(混在)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 相手先対応者名(混在)
     */
    public String getAudiTaioTaNm() {
        return audiTaioTaNm;
    }

    /**
     * <p>[概 要] 相手先対応者名(混在)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAudiTaioTaNm 相手先対応者名(混在)
     */
    public void setAudiTaioTaNm(String newAudiTaioTaNm) {
        audiTaioTaNm = newAudiTaioTaNm;
    }

    /**
     * <p>[概 要] 相手先連絡番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 相手先連絡番号
     */
    public String getAudiTel() {
        return audiTel;
    }

    /**
     * <p>[概 要] 相手先連絡番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAudiTel 相手先連絡番号
     */
    public void setAudiTel(String newAudiTel) {
        audiTel = newAudiTel;
    }

    /**
     * <p>[概 要] ブロック支店CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店CD
     */
    public int getSitenCd() {
        return sitenCd;
    }

    /**
     * <p>[概 要] ブロック支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenCd ブロック支店CD
     */
    public void setSitenCd(int newSitenCd) {
        sitenCd = newSitenCd;
    }

    /**
     * <p>[概 要] ブロック支店履歴IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店履歴ID
     */
    public long getSitenRid() {
        return sitenRid;
    }

    /**
     * <p>[概 要] ブロック支店履歴IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenRid ブロック支店履歴ID
     */
    public void setSitenRid(long newSitenRid) {
        sitenRid = newSitenRid;
    }

    /**
     * <p>[概 要] 県域支店CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店CD
     */
    public int getEigyoCd() {
        return eigyoCd;
    }

    /**
     * <p>[概 要] 県域支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoCd 県域支店CD
     */
    public void setEigyoCd(int newEigyoCd) {
        eigyoCd = newEigyoCd;
    }

    /**
     * <p>[概 要] 県域支店履歴IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店履歴ID
     */
    public long getEigyoRid() {
        return eigyoRid;
    }

    /**
     * <p>[概 要] 県域支店履歴IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoRid 県域支店履歴ID
     */
    public void setEigyoRid(long newEigyoRid) {
        eigyoRid = newEigyoRid;
    }

    /**
     * <p>[概 要] サービスセンタCDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタCD
     */
    public int getScCd() {
        return scCd;
    }

    /**
     * <p>[概 要] サービスセンタCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScCd サービスセンタCD
     */
    public void setScCd(int newScCd) {
        scCd = newScCd;
    }

    /**
     * <p>[概 要] サービスセンタ履歴IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタ履歴ID
     */
    public long getScRid() {
        return scRid;
    }

    /**
     * <p>[概 要] サービスセンタ履歴IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScRid サービスセンタ履歴ID
     */
    public void setScRid(long newScRid) {
        scRid = newScRid;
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
     * <p>[概 要] ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルID
     */
    public void setBillId(String newBillId) {
        billId = newBillId;
    }

    /**
     * <p>[概 要] ビル履歴IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル履歴ID
     */
    public long getBillRid() {
        return billRid;
    }

    /**
     * <p>[概 要] ビル履歴IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillRid ビル履歴ID
     */
    public void setBillRid(long newBillRid) {
        billRid = newBillRid;
    }

    /**
     * <p>[概 要] ビル名称(混在)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル名称(混在)
     */
    public String getBillTaNm() {
        return billTaNm;
    }

    /**
     * <p>[概 要] ビル名称(混在)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillTaNm ビル名称(混在)
     */
    public void setBillTaNm(String newBillTaNm) {
        billTaNm = newBillTaNm;
    }

    /**
     * <p>[概 要] 設置フロアCDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロアCD
     */
    public int getFloorCd() {
        return floorCd;
    }

    /**
     * <p>[概 要] 設置フロアCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorCd 設置フロアCD
     */
    public void setFloorCd(int newFloorCd) {
        floorCd = newFloorCd;
    }

    /**
     * <p>[概 要] 設置フロア名称(混在)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロア名称(混在)
     */
    public String getFloorTaNm() {
        return floorTaNm;
    }

    /**
     * <p>[概 要] 設置フロア名称(混在)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorTaNm 設置フロア名称(混在)
     */
    public void setFloorTaNm(String newFloorTaNm) {
        floorTaNm = newFloorTaNm;
    }

    /**
     * <p>[概 要] 対応装置種別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応装置種別CD
     */
    public int getTaiouSotisbtCd() {
        return taiouSotisbtCd;
    }

    /**
     * <p>[概 要] 対応装置種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouSotisbtCd 対応装置種別CD
     */
    public void setTaiouSotisbtCd(int newTaiouSotisbtCd) {
        taiouSotisbtCd = newTaiouSotisbtCd;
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

    /**
     * <p>[概 要] 監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ID
     */
    public void setSotiId(String newSotiId) {
        sotiId = newSotiId;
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
     * <p>[概 要] 監視装置履歴IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKsouchiRid 監視装置履歴ID
     */
    public void setKsouchiRid(long newKsouchiRid) {
        ksouchiRid = newKsouchiRid;
    }

    /**
     * <p>[概 要] 対応装置名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応装置名称
     */
    public String getTaiouSotNm() {
        return taiouSotNm;
    }

    /**
     * <p>[概 要] 対応装置名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouSotNm 対応装置名称
     */
    public void setTaiouSotNm(String newTaiouSotNm) {
        taiouSotNm = newTaiouSotNm;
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

    /**
     * <p>[概 要] 監視装置名称(個別)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotNm2 監視装置名称(個別)
     */
    public void setSotNm2(String newSotNm2) {
        sotNm2 = newSotNm2;
    }

    /**
     * <p>[概 要] 号器を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 号器
     */
    public int getGoki() {
        return goki;
    }

    /**
     * <p>[概 要] 号器を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGoki 号器
     */
    public void setGoki(int newGoki) {
        goki = newGoki;
    }

    /**
     * <p>[概 要] 資産管理会社履歴ID(ビル)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社履歴ID(ビル)
     */
    public long getSisnkaiBkRid() {
        return sisnkaiBkRid;
    }

    /**
     * <p>[概 要] 資産管理会社履歴ID(ビル)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiBkRid 資産管理会社履歴ID(ビル)
     */
    public void setSisnkaiBkRid(long newSisnkaiBkRid) {
        sisnkaiBkRid = newSisnkaiBkRid;
    }

    /**
     * <p>[概 要] 資産管理会社CD(装置･混在)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社CD(装置･混在)
     */
    public int getSisnkaiSotaCd() {
        return sisnkaiSotaCd;
    }

    /**
     * <p>[概 要] 資産管理会社CD(装置･混在)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiSotaCd 資産管理会社CD(装置･混在)
     */
    public void setSisnkaiSotaCd(int newSisnkaiSotaCd) {
        sisnkaiSotaCd = newSisnkaiSotaCd;
    }

    /**
     * <p>[概 要] 資産管理会社履歴ID(装置)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社履歴ID(装置)
     */
    public long getSisnkaiSoRid() {
        return sisnkaiSoRid;
    }

    /**
     * <p>[概 要] 資産管理会社履歴ID(装置)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiSoRid 資産管理会社履歴ID(装置)
     */
    public void setSisnkaiSoRid(long newSisnkaiSoRid) {
        sisnkaiSoRid = newSisnkaiSoRid;
    }

    /**
     * <p>[概 要] 資産管理会社名称(混在)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社名称(混在)
     */
    public String getSisnkaiTaNm() {
        return sisnkaiTaNm;
    }

    /**
     * <p>[概 要] 資産管理会社名称(混在)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiTaNm 資産管理会社名称(混在)
     */
    public void setSisnkaiTaNm(String newSisnkaiTaNm) {
        sisnkaiTaNm = newSisnkaiTaNm;
    }

    /**
     * <p>[概 要] 資産管理事業所CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業所CD
     */
    public int getSisnjgshCd() {
        return sisnjgshCd;
    }

    /**
     * <p>[概 要] 資産管理事業所CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjgshCd 資産管理事業所CD
     */
    public void setSisnjgshCd(int newSisnjgshCd) {
        sisnjgshCd = newSisnjgshCd;
    }

    /**
     * <p>[概 要] 資産管理事業所履歴IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業所履歴ID
     */
    public long getSisnjgshRid() {
        return sisnjgshRid;
    }

    /**
     * <p>[概 要] 資産管理事業所履歴IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjgshRid 資産管理事業所履歴ID
     */
    public void setSisnjgshRid(long newSisnjgshRid) {
        sisnjgshRid = newSisnjgshRid;
    }

    /**
     * <p>[概 要] 資産管理事業所名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業所名称
     */
    public String getSisnjgshNm() {
        return sisnjgshNm;
    }

    /**
     * <p>[概 要] 資産管理事業所名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjgshNm 資産管理事業所名称
     */
    public void setSisnjgshNm(String newSisnjgshNm) {
        sisnjgshNm = newSisnjgshNm;
    }

    /**
     * <p>[概 要] ユニット数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユニット数
     */
    public int getUnitSu() {
        return unitSu;
    }

    /**
     * <p>[概 要] ユニット数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUnitSu ユニット数
     */
    public void setUnitSu(int newUnitSu) {
        unitSu = newUnitSu;
    }

    /**
     * <p>[概 要] 発生･復旧フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生･復旧フラグ
     */
    public int getHeHuFlg() {
        return heHuFlg;
    }

    /**
     * <p>[概 要] 発生･復旧フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHeHuFlg 発生･復旧フラグ
     */
    public void setHeHuFlg(int newHeHuFlg) {
        heHuFlg = newHeHuFlg;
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
     * <p>[概 要] 警報内容CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouCd 警報内容CD
     */
    public void setKeihouCd(int newKeihouCd) {
        keihouCd = newKeihouCd;
    }

    /**
     * <p>[概 要] 警報内容名称(混在)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容名称(混在)
     */
    public String getKeihouTaNm() {
        return keihouTaNm;
    }

    /**
     * <p>[概 要] 警報内容名称(混在)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouTaNm 警報内容名称(混在)
     */
    public void setKeihouTaNm(String newKeihouTaNm) {
        keihouTaNm = newKeihouTaNm;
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
     * <p>[概 要] 警報種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihousbtCd 警報種別CD
     */
    public void setKeihousbtCd(int newKeihousbtCd) {
        keihousbtCd = newKeihousbtCd;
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
     * <p>[概 要] 警報種別名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihousbtNm 警報種別名称
     */
    public void setKeihousbtNm(String newKeihousbtNm) {
        keihousbtNm = newKeihousbtNm;
    }

    /**
     * <p>[概 要] 警報日時識別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報日時識別
     */
    public int getKeihodtSbt() {
        return keihodtSbt;
    }

    /**
     * <p>[概 要] 警報日時識別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihodtSbt 警報日時識別
     */
    public void setKeihodtSbt(int newKeihodtSbt) {
        keihodtSbt = newKeihodtSbt;
    }

    /**
     * <p>[概 要] 警報識別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報識別CD
     */
    public int getKeihoSibtCd() {
        return keihoSibtCd;
    }

    /**
     * <p>[概 要] 警報識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSibtCd 警報識別CD
     */
    public void setKeihoSibtCd(int newKeihoSibtCd) {
        keihoSibtCd = newKeihoSibtCd;
    }

    /**
     * <p>[概 要] 警報識別詳細CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報識別詳細CD
     */
    public int getKeihoSistCd() {
        return keihoSistCd;
    }

    /**
     * <p>[概 要] 警報識別詳細CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSistCd 警報識別詳細CD
     */
    public void setKeihoSistCd(int newKeihoSistCd) {
        keihoSistCd = newKeihoSistCd;
    }

    /**
     * <p>[概 要] 対応分類CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類CD
     */
    public int getTaioubunruiCd() {
        return taioubunruiCd;
    }

    /**
     * <p>[概 要] 対応分類CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiCd 対応分類CD
     */
    public void setTaioubunruiCd(int newTaioubunruiCd) {
        taioubunruiCd = newTaioubunruiCd;
    }

    /**
     * <p>[概 要] 対応分類名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類名称
     */
    public String getTaioubunruiNm() {
        return taioubunruiNm;
    }

    /**
     * <p>[概 要] 対応分類名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiNm 対応分類名称
     */
    public void setTaioubunruiNm(String newTaioubunruiNm) {
        taioubunruiNm = newTaioubunruiNm;
    }

    /**
     * <p>[概 要] 停電マスクフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電マスクフラグ
     */
    public int getTidenmskFlg() {
        return tidenmskFlg;
    }

    /**
     * <p>[概 要] 停電マスクフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTidenmskFlg 停電マスクフラグ
     */
    public void setTidenmskFlg(int newTidenmskFlg) {
        tidenmskFlg = newTidenmskFlg;
    }

    /**
     * <p>[概 要] 停電マスク中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電マスク中フラグ
     */
    public int getTidenmskcFlg() {
        return tidenmskcFlg;
    }

    /**
     * <p>[概 要] 停電マスク中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTidenmskcFlg 停電マスク中フラグ
     */
    public void setTidenmskcFlg(int newTidenmskcFlg) {
        tidenmskcFlg = newTidenmskcFlg;
    }

    /**
     * <p>[概 要] 警報マスクフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報マスクフラグ
     */
    public int getKeihoMskFlg() {
        return keihoMskFlg;
    }

    /**
     * <p>[概 要] 警報マスクフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoMskFlg 警報マスクフラグ
     */
    public void setKeihoMskFlg(int newKeihoMskFlg) {
        keihoMskFlg = newKeihoMskFlg;
    }

    /**
     * <p>[概 要] 警報マスク中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報マスク中フラグ
     */
    public int getKeihoMskcFlg() {
        return keihoMskcFlg;
    }

    /**
     * <p>[概 要] 警報マスク中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoMskcFlg 警報マスク中フラグ
     */
    public void setKeihoMskcFlg(int newKeihoMskcFlg) {
        keihoMskcFlg = newKeihoMskcFlg;
    }

    /**
     * <p>[概 要] B系マスク中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return B系マスク中フラグ
     */
    public int getBkeiFlg() {
        return bkeiFlg;
    }

    /**
     * <p>[概 要] B系マスク中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBkeiFlg B系マスク中フラグ
     */
    public void setBkeiFlg(int newBkeiFlg) {
        bkeiFlg = newBkeiFlg;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新設中試験モードフラグ
     */
    public int getSinsetuFlg() {
        return sinsetuFlg;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSinsetuFlg 新設中試験モードフラグ
     */
    public void setSinsetuFlg(int newSinsetuFlg) {
        sinsetuFlg = newSinsetuFlg;
    }

    /**
     * <p>[概 要] RE試験中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return RE試験中フラグ
     */
    public int getResikenFlg() {
        return resikenFlg;
    }

    /**
     * <p>[概 要] RE試験中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResikenFlg RE試験中フラグ
     */
    public void setResikenFlg(int newResikenFlg) {
        resikenFlg = newResikenFlg;
    }

    /**
     * <p>[概 要] 装置試験中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置試験中フラグ
     */
    public int getSikenFlg() {
        return sikenFlg;
    }

    /**
     * <p>[概 要] 装置試験中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSikenFlg 装置試験中フラグ
     */
    public void setSikenFlg(int newSikenFlg) {
        sikenFlg = newSikenFlg;
    }

    /**
     * <p>[概 要] 遠隔試験中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遠隔試験中フラグ
     */
    public int getEnsikenFlg() {
        return ensikenFlg;
    }

    /**
     * <p>[概 要] 遠隔試験中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEnsikenFlg 遠隔試験中フラグ
     */
    public void setEnsikenFlg(int newEnsikenFlg) {
        ensikenFlg = newEnsikenFlg;
    }

    /**
     * <p>[概 要] 通信異常マスク中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通信異常マスク中フラグ
     */
    public int getTushincFlg() {
        return tushincFlg;
    }

    /**
     * <p>[概 要] 通信異常マスク中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTushincFlg 通信異常マスク中フラグ
     */
    public void setTushincFlg(int newTushincFlg) {
        tushincFlg = newTushincFlg;
    }

    /**
     * <p>[概 要] 放電マスク中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 放電マスク中フラグ
     */
    public int getHoudenFlg() {
        return houdenFlg;
    }

    /**
     * <p>[概 要] 放電マスク中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHoudenFlg 放電マスク中フラグ
     */
    public void setHoudenFlg(int newHoudenFlg) {
        houdenFlg = newHoudenFlg;
    }

    /**
     * <p>[概 要] 診断グループ識別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 診断グループ識別
     */
    public String getShindanG() {
        return shindanG;
    }

    /**
     * <p>[概 要] 診断グループ識別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newShindanG 診断グループ識別
     */
    public void setShindanG(String newShindanG) {
        shindanG = newShindanG;
    }

    /**
     * <p>[概 要] 警報計測値グループIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報計測値グループID
     */
    public long getKeisokuGid() {
        return keisokuGid;
    }

    /**
     * <p>[概 要] 警報計測値グループIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuGid 警報計測値グループID
     */
    public void setKeisokuGid(long newKeisokuGid) {
        keisokuGid = newKeisokuGid;
    }

    /**
     * <p>[概 要] 連絡･情報配信履歴IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡･情報配信履歴ID
     */
    public long getRenHaisnSId() {
        return renHaisnSId;
    }

    /**
     * <p>[概 要] 連絡･情報配信履歴IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenHaisnSId 連絡･情報配信履歴ID
     */
    public void setRenHaisnSId(long newRenHaisnSId) {
        renHaisnSId = newRenHaisnSId;
    }

    /**
     * <p>[概 要] NG要因を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return NG要因
     */
    public String getNgYouin() {
        return ngYouin;
    }

    /**
     * <p>[概 要] NG要因を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNgYouin NG要因
     */
    public void setNgYouin(String newNgYouin) {
        ngYouin = newNgYouin;
    }

    /**
     * <p>[概 要] 警報共有フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報共有フラグ
     */
    public int getKyoyuFlg() {
        return kyoyuFlg;
    }

    /**
     * <p>[概 要] 警報共有フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKyoyuFlg 警報共有フラグ
     */
    public void setKyoyuFlg(int newKyoyuFlg) {
        kyoyuFlg = newKyoyuFlg;
    }

    /**
     * <p>[概 要] 警報共有フラグ名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報共有フラグ名称
     */
    public String getKyoyuFlgNm() {
        return kyoyuFlgNm;
    }

    /**
     * <p>[概 要] 警報共有フラグ名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKyoyuFlgNm 警報共有フラグ名称
     */
    public void setKyoyuFlgNm(String newKyoyuFlgNm) {
        kyoyuFlgNm = newKyoyuFlgNm;
    }

    /**
     * <p>[概 要] 対応区分名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応区分名称
     */
    public String getTaiouKbnNm() {
        return taiouKbnNm;
    }

    /**
     * <p>[概 要] 対応区分名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouKbnNm 対応区分名称
     */
    public void setTaiouKbnNm(String newTaiouKbnNm) {
        taiouKbnNm = newTaiouKbnNm;
    }

    /**
     * <p>[概 要] 東西ＯＰＣ識別ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西ＯＰＣ識別ＣＤ
     */
    public int getOpssbtCd() {
        return opssbtCd;
    }


    /**
     * <p>[概 要] 東西ＯＰＣ識別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpssbtCd 東西ＯＰＣ識別ＣＤ
     */
    public void setOpssbtCd(int newOpssbtCd) {
        opssbtCd = newOpssbtCd;
    }

    /**
     * <p>[概 要] ブロック支店名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店名称
     */
    public String getSitenNm() {
        return sitenNm;
    }

    /**
     * <p>[概 要] ブロック支店名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenNm ブロック支店名称
     */
    public void setSitenNm(String newSitenNm) {
        sitenNm = newSitenNm;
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
        eigyoNm = newEigyoNm;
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
        scNm = newScNm;
    }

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
        billKnm = newBillKnm;
    }

    /**
     * <p>[概 要] ビルランクCDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランクCD
     */
    public int getBlrankCd() {
        return blrankCd;
    }

    /**
     * <p>[概 要] ビルランクCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBlrankCd ビルランクCD
     */
    public void setBlrankCd(int newBlrankCd) {
        blrankCd = newBlrankCd;
    }

    /**
     * <p>[概 要] 特定作業中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 特定作業中フラグ
     */
    public int getTokuteiOnFlg() {
        return tokuteiOnFlg;
    }

    /**
     * <p>[概 要] 特定作業中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTokuteiOnFlg 特定作業中フラグ
     */
    public void setTokuteiOnFlg(int newTokuteiOnFlg) {
        tokuteiOnFlg = newTokuteiOnFlg;
    }

    /**
     * <p>[概 要] エンジン有無を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エンジン有無
     */
    public int getEngineFlg() {
        return engineFlg;
    }

    /**
     * <p>[概 要] エンジン有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEngineFlg エンジン有無
     */
    public void setEngineFlg(int newEngineFlg) {
        engineFlg = newEngineFlg;
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤ（ビル）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社ＣＤ（ビル）
     */
    public int getSisnkaiBkCd() {
        return sisnkaiBkCd;
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤ（ビル）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiBkCd 資産管理会社ＣＤ（ビル）
     */
    public void setSisnkaiBkCd(int newSisnkaiBkCd) {
        sisnkaiBkCd = newSisnkaiBkCd;
    }

    /**
     * <p>[概 要] 資産管理会社名称（ビル）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社名称（ビル）
     */
    public String getSisnkaiBkNm() {
        return sisnkaiBkNm;
    }

    /**
     * <p>[概 要] 資産管理会社名称（ビル）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiBkNm 資産管理会社名称（ビル）
     */
    public void setSisnkaiBkNm(String newSisnkaiBkNm) {
        sisnkaiBkNm = newSisnkaiBkNm;
    }

    /**
     * <p>[概 要] ビルランク名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランク名称
     */
    public String getBlrankNm() {
        return blrankNm;
    }

    /**
     * <p>[概 要] ビルランク名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBlrankNm ビルランク名称
     */
    public void setBlrankNm(String newBlrankNm) {
        blrankNm = newBlrankNm;
    }

    /**
     * <p>[概 要] 連絡手段を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡手段
     */
    public String getRenrakusNm() {
        return renrakusNm;
    }

    /**
     * <p>[概 要] 連絡手段を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenrakusNm 連絡手段
     */
    public void setRenrakusNm(String newRenrakusNm) {
        renrakusNm = newRenrakusNm;
    }

    /**
     * <p>[概 要] 連絡結果名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡結果名称
     */
    public String getRenrakuKekaNm() {
        return renrakuKekaNm;
    }

    /**
     * <p>[概 要] 連絡結果名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenrakuKekaNm 連絡結果名称
     */
    public void setRenrakuKekaNm(String newRenrakuKekaNm) {
        renrakuKekaNm = newRenrakuKekaNm;
    }

    /**
     * <p>[概 要] メール受領確認日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メール受領確認日時
     */
    public Timestamp getAudiJryoDt() {
        return audiJryoDt;
    }

    /**
     * <p>[概 要] メール受領確認日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAudiJryoDt メール受領確認日時
     */
    public void setAudiJryoDt(Timestamp newAudiJryoDt) {
        audiJryoDt = newAudiJryoDt;
    }

    /**
     * <p>[概 要] 関連ファイル数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 関連ファイル数
     */
    public int getRelatedFileCnt() {
        return relatedFileCnt;
    }

    /**
     * <p>[概 要] 関連ファイル数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRelatedFileCnt 関連ファイル数
     */
    public void setRelatedFileCnt(int newRelatedFileCnt) {
        relatedFileCnt = newRelatedFileCnt;
    }


    /**
     * <p>[概 要] 設備群ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備群ＣＤ
     */
     public int getSotignCd() {
        return sotignCd;
    }

    /**
     * <p>[概 要] 設備群ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotignCd 設備群ＣＤ
     */
     public void setSotignCd(int newSotignCd) {
        sotignCd = newSotignCd;
    }

   /**
     * <p>[概 要] 設備群名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備群名称
     */
     public String getSotignNm() {
        return sotignNm;
    }

    /**
     * <p>[概 要] 設備群名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotignNm 設備群名称
     */
     public void setSotignNm(String newSotignNm) {
        sotignNm = newSotignNm;
    }

    /**
     * <p>[概 要] 設備種別群ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備種別群ＣＤ
     */
     public int getSotisbtCd() {
        return sotisbtCd;
    }

    /**
     * <p>[概 要] 設備種別群ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotisbtCd 設備種別群ＣＤ
     */
     public void setSotisbtCd(int newSotisbtCd) {
        sotisbtCd = newSotisbtCd;
    }

    /**
     * <p>[概 要] 設備種別群名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備種別群名称
     */
     public String getSotisbtNm() {
        return sotisbtNm;
    }

    /**
     * <p>[概 要] 設備種別群名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotisbtNm 設備種別群名称
     */
     public void setSotisbtNm(String newSotisbtNm) {
        sotisbtNm = newSotisbtNm;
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
        sb.append(", taiouRid = ");
        sb.append(taiouRid);
        sb.append(", taiouId = ");
        sb.append(taiouId);
        sb.append(", taiouMdt = ");
        sb.append(taiouMdt);
        sb.append(", taiouKbn = ");
        sb.append(taiouKbn);
        sb.append(", taiouNaiyo = ");
        sb.append(taiouNaiyo);
        sb.append(", renrakusCd = ");
        sb.append(renrakusCd);
        sb.append(", renrakuDom = ");
        sb.append(renrakuDom);
        sb.append(", renrakuKeka = ");
        sb.append(renrakuKeka);
        sb.append(", haSitenCd = ");
        sb.append(haSitenCd);
        sb.append(", jisya = ");
        sb.append(jisya);
        sb.append(", jibmn = ");
        sb.append(jibmn);
        sb.append(", userId = ");
        sb.append(userId);
        sb.append(", taiouNm = ");
        sb.append(taiouNm);
        sb.append(", haUserkbnCd = ");
        sb.append(haUserkbnCd);
        sb.append(", audiCompNm = ");
        sb.append(audiCompNm);
        sb.append(", audiBumnNm = ");
        sb.append(audiBumnNm);
        sb.append(", audiTaioTaNm = ");
        sb.append(audiTaioTaNm);
        sb.append(", audiTel = ");
        sb.append(audiTel);
        sb.append(", sitenCd = ");
        sb.append(sitenCd);
        sb.append(", sitenRid = ");
        sb.append(sitenRid);
        sb.append(", eigyoCd = ");
        sb.append(eigyoCd);
        sb.append(", eigyoRid = ");
        sb.append(eigyoRid);
        sb.append(", scCd = ");
        sb.append(scCd);
        sb.append(", scRid = ");
        sb.append(scRid);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", billRid = ");
        sb.append(billRid);
        sb.append(", billTaNm = ");
        sb.append(billTaNm);
        sb.append(", floorCd = ");
        sb.append(floorCd);
        sb.append(", floorTaNm = ");
        sb.append(floorTaNm);
        sb.append(", taiouSotisbtCd = ");
        sb.append(taiouSotisbtCd);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", ksouchiRid = ");
        sb.append(ksouchiRid);
        sb.append(", taiouSotNm = ");
        sb.append(taiouSotNm);
        sb.append(", sotNm2 = ");
        sb.append(sotNm2);
        sb.append(", goki = ");
        sb.append(goki);
        sb.append(", sisnkaiBkRid = ");
        sb.append(sisnkaiBkRid);
        sb.append(", sisnkaiSotaCd = ");
        sb.append(sisnkaiSotaCd);
        sb.append(", sisnkaiSoRid = ");
        sb.append(sisnkaiSoRid);
        sb.append(", sisnkaiTaNm = ");
        sb.append(sisnkaiTaNm);
        sb.append(", sisnjgshCd = ");
        sb.append(sisnjgshCd);
        sb.append(", sisnjgshRid = ");
        sb.append(sisnjgshRid);
        sb.append(", sisnjgshNm = ");
        sb.append(sisnjgshNm);
        sb.append(", unitSu = ");
        sb.append(unitSu);
        sb.append(", heHuFlg = ");
        sb.append(heHuFlg);
        sb.append(", keihouCd = ");
        sb.append(keihouCd);
        sb.append(", keihouTaNm = ");
        sb.append(keihouTaNm);
        sb.append(", keihousbtCd = ");
        sb.append(keihousbtCd);
        sb.append(", keihousbtNm = ");
        sb.append(keihousbtNm);
        sb.append(", keihodtSbt = ");
        sb.append(keihodtSbt);
        sb.append(", keihoSibtCd = ");
        sb.append(keihoSibtCd);
        sb.append(", keihoSistCd = ");
        sb.append(keihoSistCd);
        sb.append(", taioubunruiCd = ");
        sb.append(taioubunruiCd);
        sb.append(", taioubunruiNm = ");
        sb.append(taioubunruiNm);
        sb.append(", tidenmskFlg = ");
        sb.append(tidenmskFlg);
        sb.append(", tidenmskcFlg = ");
        sb.append(tidenmskcFlg);
        sb.append(", keihoMskFlg = ");
        sb.append(keihoMskFlg);
        sb.append(", keihoMskcFlg = ");
        sb.append(keihoMskcFlg);
        sb.append(", bkeiFlg = ");
        sb.append(bkeiFlg);
        sb.append(", sinsetuFlg = ");
        sb.append(sinsetuFlg);
        sb.append(", resikenFlg = ");
        sb.append(resikenFlg);
        sb.append(", sikenFlg = ");
        sb.append(sikenFlg);
        sb.append(", ensikenFlg = ");
        sb.append(ensikenFlg);
        sb.append(", tushincFlg = ");
        sb.append(tushincFlg);
        sb.append(", houdenFlg = ");
        sb.append(houdenFlg);
        sb.append(", shindanG = ");
        sb.append(shindanG);
        sb.append(", keisokuGid = ");
        sb.append(keisokuGid);
        sb.append(", renHaisnSId = ");
        sb.append(renHaisnSId);
        sb.append(", ngYouin = ");
        sb.append(ngYouin);
        sb.append(", kyoyuFlg = ");
        sb.append(kyoyuFlg);
        sb.append(", kyoyuFlgNm = ");
        sb.append(kyoyuFlgNm);
        sb.append(", taiouKbnNm = ");
        sb.append(taiouKbnNm);
        sb.append(", opssbtCd = ");
        sb.append(opssbtCd);
        sb.append(", sitenNm = ");
        sb.append(sitenNm);
        sb.append(", eigyoNm = ");
        sb.append(eigyoNm);
        sb.append(", scNm = ");
        sb.append(scNm);
        sb.append(", billKnm = ");
        sb.append(billKnm);
        sb.append(", blrankCd = ");
        sb.append(blrankCd);
        sb.append(", tokuteiOnFlg = ");
        sb.append(tokuteiOnFlg);
        sb.append(", engineFlg = ");
        sb.append(engineFlg);
        sb.append(", sisnkaiBkCd = ");
        sb.append(sisnkaiBkCd);
        sb.append(", sisnkaiBkNm = ");
        sb.append(sisnkaiBkNm);
        sb.append(", sisnkaiSoCd = ");
        sb.append(blrankNm);
        sb.append(", renrakusNm = ");
        sb.append(renrakusNm);
        sb.append(", renrakuKekaNm = ");
        sb.append(renrakuKekaNm);
        sb.append(", audiJryoDt = ");
        sb.append(audiJryoDt);
        sb.append(", relatedFileCnt = ");
        sb.append(relatedFileCnt);
        sb.append(", sotignCd = ");
        sb.append(sotignCd);
        sb.append(", sotignNm = ");
        sb.append(sotignNm);
        sb.append(", sotisbtCd = ");
        sb.append(sotisbtCd);
        sb.append(", sotisbtNm = ");
        sb.append(sotisbtNm);

        return sb.toString();

    }
}

/*
 * $Log: SupportHistoryOutputBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

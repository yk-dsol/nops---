package jp.co.ntt_f.ops.message.cs.support.common;

import java.sql.Timestamp;
import java.util.List;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 対応基本TBL登録･更新,対応履歴登録・更新用BOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/04/03 CWK2-0070SI4 対応。
 *            2006/04/28 CWK2-0140SP  対応。
 *            2006/08/17 CWK2-0097MA  対応。
 *            2007/03/21 CW22-0211SI  対応。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 瀬尾 高史 初版
 * @author 2006/04/03 内海 淳 CWK2-0070SI4 対応
 * @author 2006/04/28 内海 淳 CWK2-0140SP  対応
 * @author 2006/08/17 山口 優 CWK2-0097MA  対応
 * @author 2007/03/21 松島 寿 CW22-0211SI  対応
 */
public class SComSupportBasicEntryBO extends AbstractSupportRequestMsgBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComSupportBasicEntryBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * supportEntryReqBOの機能 ID です。
     */
    public static final String FUNCTION_ID = "対応基本TBL登録･更新,対応履歴登録・更新用BO";

    /**
     * 対応完了会社です。
     */
    public static final String TAIOU_END_KNM = "A_TAIOU_END_KNM";

    /**
     * 対応完了部門です。
     */
    public static final String TAIOU_END_BNM = "A_TAIOU_END_BNM";

    /**
     * 対応完了者です。
     */
    public static final String TAIOU_END_NM = "A_TAIOU_END_NM";

    /**
     * 対応発行会社です。
     */
    public static final String TAIOU_HAKKOU_KNM = "A_TAIOU_HAKKOU_KNM";

    /**
     * 対応発行部署です。
     */
    public static final String TAIOU_HAKKOU_BNM = "A_TAIOU_HAKKOU_BNM";

    /**
     * 対応発行者です。
     */
    public static final String TAIOU_HAKKOU_NM = "A_TAIOU_HAKKOU_NM";

    /**
     * 記事です。
     */
    public static final String KIJI_400 = "A_KIJI_400";

    /**
     * 対応装置種別CDです。
     */
    public static final String TAIOU_SOUTI_SBT = "TAIOU_SOUTI_SBT";

    /**
     * 発生日時です。
     */
    public static final String HATU_DT = "A_HATU_DT";

    /**
     * 復旧日時です。
     */
    public static final String HUKU_DT = "A_HUKU_DT";

    /**
     * 警報内容です。
     */
    public static final String KEIHOU_TA_NM = "A_KEIHOU_TA_NM";

    /**
     * 対応番号です。
     */
    public static final String TAIOU_NO = "A_TAIOU_NO";

    /**
     * 資産管理事業所名称です。
     */
    public static final String SISNJGSH_NM = "A_SISNJGSH_NM";

    /**
     * 資産管理事業所履歴ＩＤです。
     */
    public static final String SISNJGSH_RID = "A_SISNJGSH_RID";

    /**
     * 資産管理事業所CDです。
     */
    public static final String SISNJGSH_CD = "A_SISNJGSH_CD";

    /**
     * 資産管理会社名称です。
     */
    public static final String SISNKAI_NM = "A_SISNKAI_NM";

    /**
     * 資産管理会社履歴ＩＤです。
     */
    public static final String SISNKAI_RID = "A_SISNKAI_RID";

    /**
     * 資産管理会社設備です。
     */
    public static final String SISNKAI_SOTA_CD = "A_SISNKAI_SOTA_CD";

    /**
     * 資産管理会社CDです。
     */
    public static final String SISNKAI_CD = "A_SISNKAI_CD";

    /**
     * 東西ＯＰＣ識別ＣＤです。
     */
    public static final String OPSSBT_CD = "A_OPSSBT_CD";

    /**
     * ブロック支店ＣＤです。
     */
    public static final String SITEN_CD = "A_SITEN_CD";

    /**
     * ブロック支店名称です。
     */
    public static final String SITEN_NM = "A_SITEN_NM";

    /**
     * ブロック支店履歴IDです。
     */
    public static final String SITEN_RID = "A_SITEN_RID";

    /**
     * 現用フラグです。
     */
    public static final String GENYOU_FLG = "A_GENYOU_FLG";

    /**
     * 県域支店名称です。
     */
    public static final String EIGYO_NM = "A_EIGYO_NM";

    /**
     * 県域支店ＣＤです。
     */
    public static final String EIGYO_CD = "A_EIGYO_CD";

    /**
     * 県域支店履歴IDです。
     */
    public static final String EIGYO_RID = "A_EIGYO_RID";

    /**
     * サービスセンタＣＤです。
     */
    public static final String SC_CD = "A_SC_CD";

    /**
     * サービスセンタ名称です。
     */
    public static final String SC_NM = "A_SC_NM";

    /**
     * サービスセンタ履歴IDです。
     */
    public static final String SC_RID = "A_SC_RID";

    /**
     * ビルＩＤです。
     */
    public static final String BILL_ID = "A_BILL_ID";

    /**
     * ビル名称です。
     */
    public static final String BILL_NM = "A_BILL_NM";

    /**
     * ビル履歴IDです。
     */
    public static final String BILL_RID = "A_BILL_RID";

    /**
     * 設置フロア名称です。
     */
    public static final String FLOOR_NM = "A_FLOOR_NM";

    /**
     * 設置フロアCDです。
     */
    public static final String FLOOR_CD = "A_FLOOR_CD";

    /**
     * 設備号器名称です。
     */
    public static final String SETUBI_GOUKI = "SETUBI_GOUKI";

    /**
     * 監視設備共通名称です。
     */
    public static final String SOT_NM1 = "A_SOT_NM1";

    /**
     * 監視設備個人名称です。
     */
    public static final String SOT_NM2 = "A_SOT_NM2";

    /**
     * 号器です。
     */
    public static final String GOKI = "A_GOKI";

    /**
     * 監視装置IDです。
     */
    public static final String SOTI_ID = "A_SOTI_ID";

    /**
     * 監視装置履歴IDです。
     */
    public static final String KSOUCHI_RID = "A_KSOUCHI_RID";

    /**
     * 情報種別名称です。
     */
    public static final String JOHOSBT_NM = "A_JOHOSBT_NM";

    /**
     * 情報種別ＣＤです。
     */
    public static final String JOHOSBT_CD = "A_JOHOSBT_CD";

    /**
     * 情報区分名称です。
     */
    public static final String JOHOKBN_NM = "A_JOHOKBN_NM";

    /**
     * 情報区分ＣＤです。
     */
    public static final String JOHOKBN_CD = "A_JOHOKBN_CD";

    /**
     * 対応優先名称です。
     */
    public static final String TAIOU_YUSEN_NM = "A_TAIOU_YUSEN_NM";

    /**
     * 対応優先ＣＤです。
     */
    public static final String TAIOU_YUSEN_CD = "A_TAIOU_YUSEN_CD";

    /**
     * 対応分類CDです。
     */
    public static final String TAIOUBUNRUI_CD = "A_TAIOUBUNRUI_CD";

    /**
     * 対応分類名称です。
     */
    public static final String TAIOUBUNRUI_NM = "A_TAIOUBUNRUI_NM";

    /**
     * 警報種別名称です。
     */
    public static final String KEIHOUSBT_NM = "A_KEIHOUSBT_NM";

    /**
     * 警報種別CDです。
     */
    public static final String KEIHOUSBT_CD = "A_KEIHOUSBT_CD";

    /**
     * 停電原因名称名称です。
     */
    public static final String TIDEN_GEIN = "A_TIDEN_GEIN";

    /**
     * 停電原因CDです。
     */
    public static final String TIDEN_GEIN_CD = "A_TIDEN_GEIN_CD";

    /**
     * エラー内容(正常) です。
     */
    public static final int ERROR_NAIYO_NORMAL = 0;

    /**
     * エラー内容(必須項目不足) です。
     */
    public static final int ERROR_NAIYO_INDISPENSABLE = 1;

    /**
     * エラー内容(激甚中更新不可) です。
     */
    public static final int ERROR_NAIYO_SVRE = 2;

    /**
     * エラー内容(更新権限なし) です。
     */
    public static final int ERROR_NAIYO_UPD_AUTH_NONE = 3;

    /**
     * エラー内容(排他エラー) です。
     */
    public static final int ERROR_NAIYO_LOCK = 4;

    /**
     * エラー内容(ＤＢエラー) です。
     */
    public static final int ERROR_NAIYO_DB = 7;

    /**
     * エラー内容(システム異常) です。
     */
    public static final int ERROR_NAIYO_SYSTEM = 8;

    /**
     * エラー内容(該当データなし) です。
     */
    public static final int ERROR_NAIYO_DATA_NONE = 9;

    /**
     * 対応登録パターン(対応基本+履歴の登録) です。
     */
    public static final int TOUROKU_PTN_TAIOU = 0;

    /**
     * 対応登録パターン(対応履歴のみ登録) です。
     */
    public static final int TOUROKU_PTN_RIREKI = 1;

    /**
     * 呼び出し元(システム自動発行) です。
     */
    public static final int CALL_ORIGIN_SYSTEM = 1;

    /**
     * 呼び出し元(警報画面、イベント履歴) です。
     */
    public static final int CALL_ORIGIN_EVENT = 2;

    /**
     * 呼び出し元(個別入力) です。
     */
    public static final int CALL_ORIGIN_INDIVIDUAL = 3;

    /**
     * 呼び出し元(履歴画面) です。
     */
    public static final int CALL_ORIGIN_TAIOU_R = 4;

    /**
     * ユーザ(ブロックCD)です。
     */
    private int haSitenCd = NullValueConstants.INT_NULL;

    /**
     * 対応情報要求種別CDです。
     */
    private int reqSbtCd = NullValueConstants.INT_NULL;

    /**
     * 対応基本IDです。
     */
    private long taiouId = NullValueConstants.LONG_NULL;

    /**
     * 対応番号です。
     */
    private SComSupportBasicEntryBO taiouRecordBo = null;

    /**
     * 対応番号です。
     */
    private String taiouNo = null;

    /**
     * 情報区分CDです。
     */
    private int johokbnCd = NullValueConstants.INT_NULL;

    /**
     * 情報種別CDです。
     */
    private int johosbtCd = NullValueConstants.INT_NULL;

    /**
     * 対応優先CDです。
     */
    private int taiouYusenCd = NullValueConstants.INT_NULL;

    /**
     * ブロックCDです。
     */
    private int sitenCd = NullValueConstants.INT_NULL;

    /**
     * 県域CDです。
     */
    private int eigyoCd = NullValueConstants.INT_NULL;

    /**
     * サービスセンタCDです。
     */
    private int scCd = NullValueConstants.INT_NULL;

    /**
     * ビルIDです。
     */
    private String billId = null;

    /**
     * ビル名称です。
     */
    private String billNm = null;

    /**
     * 設置フロアCDです。
     */
    private int floorCd = NullValueConstants.INT_NULL;

    /**
     * 設置フロア名称です。
     */
    private String floorNm = null;

    /**
     * 監視装置IDです。
     */
    private String sotiId = null;

    /**
     * 対応装置名称です。
     */
    private String taiouSotNm = null;

    /**
     * 監視装置名称(個別)です。
     */
    private String sotNm2 = null;

    /**
     * 号器です。
     */
    private int goki = NullValueConstants.INT_NULL;

    /**
     * 警報IDです。
     */
    private long keihoId = NullValueConstants.LONG_NULL;

    /**
     * 警報種別CDです。
     */
    private int keihousbtCd = NullValueConstants.INT_NULL;

    /**
     * 警報内容CDです。
     */
    private int keihouCd = NullValueConstants.INT_NULL;

    /**
     * 警報内容名称です。
     */
    private String keihouNm = null;

    /**
     * 対応分類CDです。
     */
    private int taioubunruiCd = NullValueConstants.INT_NULL;

    /**
     * 資産管理会社CDです。
     */
    private int sisnkaiSoCd = NullValueConstants.INT_NULL;

    /**
     * 資産管理会社名称です。
     */
    private String sisnkaiTaNm = null;

    /**
     * 資産管理事業所CDです。
     */
    private int sisnjgshCd = NullValueConstants.INT_NULL;

    /**
     * 資産管理事業所名称です。
     */
    private String sisnjgshNm = null;

    /**
     * 発生日時です。
     */
    private Timestamp hatuDt = null;

    /**
     * 復旧日時です。
     */
    private Timestamp hukuDt = null;

    /**
     * SC引継ぎフラグです。
     */
    private int scHikitugiFlg = NullValueConstants.INT_NULL;

    /**
     * 停電原因ＣＤです。
     */
    private int tidenGain = NullValueConstants.INT_NULL;

    /**
     * 集計区分です。
     */
    private String syukeiKbn = null;

    /**
     * 記事です。
     */
    private String kiji400 = null;

    /**
     * 再対応フラグです。
     */
    private int taiocyuFlg = NullValueConstants.INT_NULL;

    /**
     * メーカ公開(情報数)です。
     */
    private long makerNum = NullValueConstants.LONG_NULL;

    /**
     * メーカ公開(区分フラグ)です。
     */
    private int[] makerKbnFlg;

    /**
     * メーカ公開(メーカ名CD)です。
     */
    private int[] makerCd;

    /**
     * メーカ公開(メーカ名称)です。
     */
    private String[] makerNm;

    /**
     * FDC(情報数)です。
     */
    private int fdcInfoNum = NullValueConstants.INT_NULL;

    /**
     * FDC(区分フラグ)です。
     */
    private int[] fdcCd;

    /**
     * FDC(FDC番号)です。
     */
    private String[] cardNo;

    /**
     * FDC(SOPHIA故障カードID)です。
     */
    private String[] sophiaCardNo;

    /**
     * FDC(故障カードID)です。
     */
    private long[] fdcId;

    /**
     * 対応発行者(ユーザコード)です。
     */
    private String taiouHakkouUsrCd = null;

    /**
     * 対応発行者(会社名)です。
     */
    private String taiouHakkouKnm = null;

    /**
     * 対応発行者(部署名)です。
     */
    private String taiouHakkouBnm = null;

    /**
     * 対応発行者(担当者名)です。
     */
    private String taiouHakkouNm = null;

    /**
     * 対応完了者(ユーザコード)です。
     */
    private String taiouEndUsrCd = null;

    /**
     * 対応完了者(会社名)です。
     */
    private String taiouEndKnm = null;

    /**
     * 対応完了者(部署名)です。
     */
    private String taiouEndBnm = null;

    /**
     * 対応完了者(担当者名)です。
     */
    private String taiouEndNm = null;

    /**
     * ユーザ区分です。
     */
    private int userKbn = NullValueConstants.INT_NULL;

    /**
     * 警報日時識別です。
     */
    private int keihodtSbt = NullValueConstants.INT_NULL;

    /**
     * ブロック履歴IDです。
     */
    private long sitenRid = NullValueConstants.LONG_NULL;

    /**
     * 県域履歴IDです。
     */
    private long eigyoRid = NullValueConstants.LONG_NULL;

    /**
     * サービスセンタ履歴IDです。
     */
    private long scRid = NullValueConstants.LONG_NULL;

    /**
     * ビル履歴IDです。
     */
    private long billRid = NullValueConstants.LONG_NULL;

    /**
     * ビルランクCDです。
     */
    private int blrankCd = NullValueConstants.INT_NULL;

    /**
     * 監視装置履歴ID です。
     */
    private long ksouchiRid = NullValueConstants.LONG_NULL;

    // CWK2-0097MA 追加開始
    /**
     * 資産管理会社CD(ビル)です。
     */
    private int sisnkaiBiCd = NullValueConstants.INT_NULL;
    // CWK2-0097MA 追加終了

    /**
     * 資産管理会社履歴ID(ビル)です。
     */
    private long sisnkaiBkRid = NullValueConstants.LONG_NULL;

    /**
     * 警報種別名称です。
     */
    private String keihousbtNm = null;

    /**
     * 対応分類名称です。
     */
    private String taioubunruiNm = null;

    /**
     * 資産管理会社履歴ID(装置)です。
     */
    private long sisnkaiSoRid = NullValueConstants.LONG_NULL;

    /**
     * 資産管理事業本部CDです。
     */
    private int sisnjghbCd = NullValueConstants.INT_NULL;

    /**
     * 資産管理事業部CDです。
     */
    private int sisnjgbuCd = NullValueConstants.INT_NULL;

    /**
     * 資産管理事業所履歴IDです。
     */
    private long sisnjgshRid = NullValueConstants.LONG_NULL;

    /**
     * ユニット数です。
     */
    private int unitSu = NullValueConstants.INT_NULL;

    /**
     * 発生・復旧フラグです。
     */
    private int heHuFlg = NullValueConstants.INT_NULL;

    /**
     * 新設中試験モードフラグです。
     */
    private int sinsetuFlg = NullValueConstants.INT_NULL;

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
    private String shindanG = null;

    /**
     * 警報計測値グループIDです。
     */
    private long keihoKeisokutiGrpId = NullValueConstants.LONG_NULL;

    /**
     * 特定作業フラグです。
     */
    private int tokuteiOnFlg = NullValueConstants.INT_NULL;

    /**
     * 発行者ユーザ区分コードです。
     */
    private int haUserKbnCd = NullValueConstants.INT_NULL;

    /**
     * 対応装置種別CDです。
     */
    private int taiouSotiSbtCd = NullValueConstants.INT_NULL;

    /**
     * 共通クラスの呼び出し元です。
     */
    private int callOrigin = NullValueConstants.INT_NULL;

    // 対応履歴登録専用項目 START
    /**
     * 対応履歴IDです。
     */
    private long taiouRId = NullValueConstants.LONG_NULL;

    /**
     * 対応区分ＣＤです。
     */
    private int taiouKbn = NullValueConstants.INT_NULL;

    /**
     * 対応内容です。
     */
    private String taiouNaiyo = null;

    /**
     * 連絡手段CDです。
     */
    private int renrakuSCd = NullValueConstants.INT_NULL;

    /**
     * 連絡方向 です。
     */
    private int renrakuDom = NullValueConstants.INT_NULL;

    /**
     * 連絡結果。
     **/
    private int renrakuKeka = NullValueConstants.INT_NULL;

    /**
     * 相手先会社名称です。
     */
    private String audiCompNm = null;

    /**
     * 相手先部門名称です。
     */
    private String audiBumnNm = null;

    /**
     * 相手先対応者名（混在）です。
     */
    private String audiTaioTaNm = null;

    /**
     * 相手先連絡番号です。
     */
    private String audiTel = null;

    /**
     * 連絡・情報配信履歴ＩＤです。
     */
    private long renHaisnSId = NullValueConstants.LONG_NULL;

    /**
     * ＮＧ要因です。
     */
    private String ngYouin = null;

    /**
     * メール受領確認日時です。
     */
    private Timestamp audiJryoDt;

    /**
     * 登録済み関連ファイル情報数です。
     */
    private int tempFileNum = NullValueConstants.INT_NULL;

    /**
     * 関連ファイル追加・削除情報です。
     * （関連ファイル画面の戻り）
     */
    private List tempFileList = null;

    /**
     * 対応日時です。
     */
    private Timestamp taiouMdt;

    /**
     * 自社名称です。
     */
    private String jisya = null;

    /**
     * 自部門名称です。
     */
    private String jiBmn = null;

    /**
     * 対応者名称です。
     */
    private String taiouNm = null;

    // 対応履歴登録専用項目 END

    // レスポンス返却専用項目 START
    /**
     * エラー内容です。
     */
    private int errorNaiyo = NullValueConstants.INT_NULL;

    /**
     * 対応基本登録パターンです。
     */
    private int tourokuPtn = NullValueConstants.INT_NULL;
    // レスポンス返却専用項目 END

    /**
     * 警報識別ＣＤです。
     */
    private int keihoSibtCd = NullValueConstants.INT_NULL;

    /**
     * 警報識別詳細ＣＤです。
     */
    private int keihoSistCd = NullValueConstants.INT_NULL;

    /**
     * 遠隔制御設定ＩＤです。
     */
    private long remoteControlSetId = NullValueConstants.LONG_NULL;

    /**
     * ＭＡＣＳ空調遠隔制御設定ＩＤです。
     */
    private long airConditioningRemoteControlSetId = NullValueConstants.LONG_NULL;

    /**
     * エラー項目名称です。
     * クライアント画面からの入力チェックでエラーとなった項目を格納します。
     */
    private String errItemNm = null;

    /**
     * 対応状態CDです。
     */
    private int taiouJyoutai = NullValueConstants.INT_NULL;

    /**
     * 共有フラグです。
     */
    private int kyoyuFlg = NullValueConstants.INT_NULL;

    /**
     * 検索種別です。
     */
    private String srchType = null;

    /**
     * 情報種別結果レコード保持リストです。
     */
    private List jyohoSbtResultList = null;

    /**
     * 情報区分結果レコード保持リストです。
     */
    private List jyohoKbnResultList = null;

    /**
     * 対応優先結果レコード保持リストです。
     */
    private List taiouUsenResultList = null;

    /**
     * 警報種別結果レコード保持リストです。
     */
    private List keihouSbtResultList = null;

    /**
     * 対応分類結果レコード保持リストです。
     */
    private List taiouBnriResultList = null;

    /**
     * 資産管理会社結果レコード保持リストです。
     */
    private List sisanKResultList = null;

    /**
     * 資産管理事業所結果レコード保持リストです。
     */
    private List sisanJResultList = null;

    /**
     * ビル情報検索結果レコード保持リストです。
     */
    private List bilResultList = null;

    /**
     * 停電原因情報検索結果レコード保持リストです。
     */
    private List teidenResultList = null;

    /**
     * エリア検索結果レコード保持リストです。
     */
    private List areaResultList = null;

    /**
     * 県域検索結果レコード保持リストです。
     */
    private List preRegResultList = null;

    /**
     * サービスセンタ検索結果レコード保持リストです。
     */
    private List servCntResultList = null;

    /**
     * 設備フロア検索結果レコード保持リストです。
     */
    private List floorCntResultList = null;

    /**
     * 設備情報検索結果レコード保持リストです。
     */
    private List setubiGoukiCntResultList = null;

    /**
     * SQL判断用です。
     */
    private int infoSql = NullValueConstants.INT_NULL;

    /**
     * 対応基本登録変更画面分数です。
     */
    private int frameBun = NullValueConstants.INT_NULL;

    /**
     * 停電原因CDです。
     */
    private int teidenCd = NullValueConstants.INT_NULL;

    /**
     * 停電原因です。
     */
    private String teidenG = null;

    /**
     * 支店名称です。
     */
    private String sitenNm = null;

    /**
     * 県域名称です。
     */
    private String eigyoNm = null;

    /**
     * サービスセンタ名称です。
     */
    private String scNm = null;

    /**
     * 0報連絡状態CDです。
     */
    private int zerohouCd = NullValueConstants.INT_NULL;

    /**
     * 0報・終報連絡必要数です。
     */
    private int zerohouSu = NullValueConstants.INT_NULL;

    /**
     * 0報連絡終了数です。
     */
    private int zerohouE = NullValueConstants.INT_NULL;

    /**
     * 電力会社連絡状態CDです。
     */
    private int renDenCd = NullValueConstants.INT_NULL;

    /**
     * 駆付要請状態CDです。
     */
    private int kaketukeReCd = NullValueConstants.INT_NULL;

    /**
     * 駆付状態CDです。
     */
    private int kaketukeCd = NullValueConstants.INT_NULL;

    /**
     * 修理措置状態CDです。
     */
    private int syuuriCd = NullValueConstants.INT_NULL;

    /**
     * 最終検査状態CDです。
     */
    private int eknsaCd = NullValueConstants.INT_NULL;

    /**
     * 終報連絡状態CDです。
     */
    private int renEndCd = NullValueConstants.INT_NULL;

    /**
     * 終報連絡終了数です。
     */
    private int renEndE = NullValueConstants.INT_NULL;

    //CWK2-0070SI4 追加開始
    /**
     * イベント履歴画面からの遷移判定です。
     */
    private boolean isEventFlg = false;
    //CWK2-0070SI4 追加終了

    // CW22-0211SI 追加開始
    /**
     * ダイアログメッセージ種別です。
     */
    private int dialogMessageKind = NullValueConstants.INT_NULL;
    // CW22-0211SI 追加終了

    //CWK2-0140SP 追加開始
    /**
     * ＯＰＣ表示フラグです。
     */
    private int opcHyoujiFlg = NullValueConstants.INT_NULL;
    //CWK2-0140SP 追加終了

    /**
     * <p>[概 要] サービスセンタ名称取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタ名称
     */
    public String getScNm() {
        return scNm;
    }

    /**
     * <p>[概 要] サービスセンタ名称取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value サービスセンタ名称
     */
    public void setScNm(String value) {
        scNm = value;
    }

    /**
     * <p>[概 要] 支店名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 支店名称
     */
    public void setSitenNm(String value) {
        sitenNm = value;
    }

    /**
     * <p>[概 要] 支店名称取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 支店名称
     */
    public String getSitenNm() {
        return sitenNm;
    }

    /**
     * <p>[概 要] 県域名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 県域名称
     */
    public void setEigyoNm(String value) {
        eigyoNm = value;
    }

    /**
     * <p>[概 要] 県域名称取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域名称
     */
    public String getEigyoNm() {
        return eigyoNm;
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SComSupportBasicEntryBO() {
       setDesisionType(0);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage コピー元のメッセージ
     */
    public SComSupportBasicEntryBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] 共通クラスの呼び出し元を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 共通クラスの呼び出し元
     */
    public void setCallOrigin(int value) {
        callOrigin = value;
    }

    /**
     * <p>[概 要] メール受領確認日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value メール受領確認日時
     */
    public void setAudiJryoDt(Timestamp value) {
        audiJryoDt = value;
    }

    /**
     * <p>[概 要] 登録済み関連ファイル情報数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 登録済み関連ファイル情報数
     */
    public void setTempFileNum(int value) {
        tempFileNum = value;
    }

    /**
     * <p>[概 要] 関連ファイル登録・削除情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 関連ファイル登録・削除情報
     */
    public void setTempFileList(List value) {
        tempFileList = value;
    }

    /**
     * <p>[概 要] 対応日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 対応日時
     */
    public void setTaiouMdt(Timestamp value) {
        taiouMdt = value;
    }

    /**
     * <p>[概 要] 自社名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 自社名称
     */
    public void setJisya(String value) {
        jisya = value;
    }

    /**
     * <p>[概 要] 自部門名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 自部門名称
     */
    public void setJiBmn(String value) {
        jiBmn = value;
    }

    /**
     * <p>[概 要] 対応者名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 対応者名称
     */
    public void setTaiouNm(String value) {
        taiouNm = value;
    }

    /**
     * <p>[概 要] 対応完了者(ユーザコード)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 対応完了者(ユーザコード)
     */
    public void setTaiouEndUsrCd(String value) {
        taiouEndUsrCd = value;
    }

    /**
     * <p>[概 要] 対応発行者(ユーザコード)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 対応発行者(ユーザコード)
     */
    public void setTaiouHakkouUsrCd(String value) {
        taiouHakkouUsrCd = value;
    }

    /**
     * <p>[概 要] 警報識別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 警報識別ＣＤ
     */
    public void setKeihoSibtCd(int value) {
        keihoSibtCd = value;
    }

    /**
     * <p>[概 要] SQL判断を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value SQL判断
     */
    public void setInfoSql(int value) {
        infoSql = value;
    }

    /**
     * <p>[概 要] SQL判断を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return SQL判断
     */
    public int getInfoSql() {
        return infoSql;
    }

    /**
     * <p>[概 要] 警報識別詳細ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 警報識別詳細ＣＤ
     */
    public void setKeihoSistCd(int value) {
        keihoSistCd = value;
    }

    /**
     * <p>[概 要] 遠隔制御設定ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 遠隔制御設定ＩＤ
     */
    public void setRemoteControlSetId(long value) {
        remoteControlSetId = value;
    }

    /**
     * <p>[概 要] ＭＡＣＳ空調遠隔制御設定ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value ＭＡＣＳ空調遠隔制御設定ＩＤ
     */
    public void setAirConditioningRemoteControlSetId(long value) {
        airConditioningRemoteControlSetId = value;
    }

    /**
     * <p>[概 要] エラー項目名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value エラー項目名称
     */
    public void setErrItemNm(String value) {
        errItemNm = value;
    }

    /**
     * <p>[概 要] 共通クラスの呼び出し元を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 共通クラスの呼び出し元
     */
    public int getCallOrigin() {
        return callOrigin;
    }

    /**
     * <p>[概 要] ユーザ(ブロックCD)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value ユーザ(ブロックCD)
     */
    public void setHaSitenCd(int value) {
        haSitenCd = value;
    }

    /**
     * <p>[概 要] 対応情報要求種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 対応情報要求種別CD
     */
    public void setReqSbtCd(int value) {
        reqSbtCd = value;
    }

    /**
     * <p>[概 要] 対応基本IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 対応基本ID
     */
    public void setTaiouId(long value) {
        taiouId = value;
    }

    /**
     * <p>[概 要] 対応番号を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応番号
     */
    public String getTaiouNo() {
        return taiouNo;
    }

    /**
     * <p>[概 要] 対応番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouNo 対応番号
     */
    public void setTaiouNo(String newTaiouNo) {
        taiouNo = newTaiouNo;
    }

    /**
     * <p>[概 要] 情報区分CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 情報区分CD
     */
    public void setJohokbnCd(int value) {
        johokbnCd = value;
    }

    /**
     * <p>[概 要] 情報種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 情報種別CD
     */
    public void setJohosbtCd(int value) {
        johosbtCd = value;
    }

    /**
     * <p>[概 要] 対応優先CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 対応優先CD
     */
    public void setTaiouYusenCd(int value) {
        taiouYusenCd = value;
    }

    /**
     * <p>[概 要] ブロックCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value ブロックCD
     */
    public void setSitenCd(int value) {
        sitenCd = value;
    }

    /**
     * <p>[概 要] 県域CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 県域CD
     */
    public void setEigyoCd(int value) {
        eigyoCd = value;
    }

    /**
     * <p>[概 要] サービスセンタCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value サービスセンタCD
     */
    public void setScCd(int value) {
        scCd = value;
    }

    /**
     * <p>[概 要] ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value ビルID
     */
    public void setBillId(String value) {
        billId = value;
    }

    /**
     * <p>[概 要] ビル名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value ビル名称
     */
    public void setBillNm(String value) {
        billNm = value;
    }

    /**
     * <p>[概 要] 設置フロアCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 設置フロアCD
     */
    public void setFloorCd(int value) {
        floorCd = value;
    }

    /**
     * <p>[概 要] 設置フロア名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 設置フロア名称
     */
    public void setFloorNm(String value) {
        floorNm = value;
    }

    /**
     * <p>[概 要] 監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 監視装置ID
     */
    public void setSotiId(String value) {
        sotiId = value;
    }

    /**
     * <p>[概 要] 対応装置名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 対応装置名称
     */
    public void setTaiouSotNm(String value) {
        taiouSotNm = value;
    }

    /**
     * <p>[概 要] 監視装置名称(個別)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 監視装置名称(個別)
     */
    public void setSotNm2(String value) {
        sotNm2 = value;
    }

    /**
     * <p>[概 要] 号器を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 号器
     */
    public void setGoki(int value) {
        goki = value;
    }

    /**
     * <p>[概 要] 警報IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 警報ID
     */
    public void setKeihoId(long value) {
        keihoId = value;
    }

    /**
     * <p>[概 要] 警報種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 警報種別CD
     */
    public void setKeihousbtCd(int value) {
        keihousbtCd = value;
    }

    /**
     * <p>[概 要] 警報内容CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 警報内容CD
     */
    public void setKeihouCd(int value) {
        keihouCd = value;
    }

    /**
     * <p>[概 要] 警報内容名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 警報内容名称
     */
    public void setKeihouNm(String value) {
        keihouNm = value;
    }

    /**
     * <p>[概 要] 対応分類CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 対応分類CD
     */
    public void setTaioubunruiCd(int value) {
        taioubunruiCd = value;
    }

    /**
     * <p>[概 要] 資産管理会社CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 資産管理会社CD
     */
    public void setSisnkaiSoCd(int value) {
        sisnkaiSoCd = value;
    }

    /**
     * <p>[概 要] 資産管理会社名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 資産管理会社名称
     */
    public void setSisnkaiTaNm(String value) {
        sisnkaiTaNm = value;
    }

    /**
     * <p>[概 要] 資産管理事業所CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 資産管理事業所CD
     */
    public void setSisnjgshCd(int value) {
        sisnjgshCd = value;
    }

    /**
     * <p>[概 要] 資産管理事業所名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 資産管理事業所名称
     */
    public void setSisnjgshNm(String value) {
        sisnjgshNm = value;
    }

    /**
     * <p>[概 要] 発生日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 発生日時
     */
    public void setHatuDt(Timestamp value) {
        hatuDt = value;
    }

    /**
     * <p>[概 要] 復旧日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 復旧日時
     */
    public void setHukuDt(Timestamp value) {
        hukuDt = value;
    }

    /**
     * <p>[概 要] SC引継ぎフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value SC引継ぎフラグ
     */
    public void setScHikitugiFlg(int value) {
        scHikitugiFlg = value;
    }

    /**
     * <p>[概 要] 停電原因ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 停電原因ＣＤ
     */
    public void setTidenGain(int value) {
        tidenGain = value;
    }

    /**
     * <p>[概 要] 集計区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 集計区分
     */
    public void setSyukeiKbn(String value) {
        syukeiKbn = value;
    }

    /**
     * <p>[概 要] 記事を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 記事
     */
    public void setKiji400(String value) {
        kiji400 = value;
    }

    /**
     * <p>[概 要] 再対応フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 再対応フラグ
     */
    public void setTaiocyuFlg(int value) {
        taiocyuFlg = value;
    }

    /**
     * <p>[概 要] メーカ公開(情報数)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value メーカ公開(情報数)
     */
    public void setMakerNum(long value) {
        makerNum = value;
    }

    /**
     * <p>[概 要] メーカ公開(区分フラグ)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value メーカ公開(区分フラグ)
     */
    public void setMakerKbnFlg(int[] value) {
        makerKbnFlg = value;
    }

    /**
     * <p>[概 要] メーカ公開(メーカ名CD)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value メーカ公開(メーカ名CD)
     */
    public void setMakerCd(int[] value) {
        makerCd = value;
    }

    /**
     * <p>[概 要] メーカ公開(メーカ名称)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value メーカ公開(メーカ名称)
     */
    public void setMakerNm(String[] value) {
        makerNm = value;
    }

    /**
     * <p>[概 要] FDC(情報数)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value FDC(情報数)
     */
    public void setFdcInfoNum(int value) {
        fdcInfoNum = value;
    }

    /**
     * <p>[概 要] FDC(区分フラグ)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value FDC(区分フラグ)
     */
    public void setFdcCd(int[] value) {
        fdcCd = value;
    }

    /**
     * <p>[概 要] FDC(FDC番号)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value FDC(FDC番号)
     */
    public void setCardNo(String[] value) {
        cardNo = value;
    }

    /**
     * <p>[概 要] FDC(SOPHIA故障カードID)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value FDC(SOPHIA故障カードID)
     */
    public void setSophiaCardNo(String[] value) {
        sophiaCardNo = value;
    }

    /**
     * <p>[概 要] FDC(故障カードID)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value FDC(故障カードID)
     */
    public void setFdcId(long[] value) {
        fdcId = value;
    }

    /**
     * <p>[概 要] 対応発行者(会社名)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 対応発行者(会社名)
     */
    public void setTaiouHakkouKnm(String value) {
        taiouHakkouKnm = value;
    }

    /**
     * <p>[概 要] 対応発行者(部署名)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 対応発行者(部署名)
     */
    public void setTaiouHakkouBnm(String value) {
        taiouHakkouBnm = value;
    }

    /**
     * <p>[概 要] 対応発行者(担当者名)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 対応発行者(担当者名)
     */
    public void setTaiouHakkouNm(String value) {
        taiouHakkouNm = value;
    }

    /**
     * <p>[概 要] 対応完了者(会社名)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 対応完了者(会社名)
     */
    public void setTaiouEndKnm(String value) {
        taiouEndKnm = value;
    }

    /**
     * <p>[概 要] 対応発行者(部署名)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 対応発行者(部署名)
     */
    public void setTaiouEndBnm(String value) {
        taiouEndBnm = value;
    }

    /**
     * <p>[概 要] 対応発行者(担当者名)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 対応発行者(担当者名)
     */
    public void setTaiouEndNm(String value) {
        taiouEndNm = value;
    }

    /**
     * <p>[概 要] ユーザ区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value ユーザ区分
     */
    public void setUserKbn(int value) {
        userKbn = value;
    }

    /**
     * <p>[概 要] 警報日時識別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 警報日時識別
     */
    public void setKeihodtSbt(int value) {
        keihodtSbt = value;
    }

    /**
     * <p>[概 要] ブロック履歴IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value ブロック履歴ID
     */
    public void setSitenRid(long value) {
        sitenRid = value;
    }

    /**
     * <p>[概 要] 県域履歴IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 県域履歴ID
     */
    public void setEigyoRid(long value) {
        eigyoRid = value;
    }

    /**
     * <p>[概 要] サービスセンタ履歴IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value サービスセンタ履歴ID
     */
    public void setScRid(long value) {
        scRid = value;
    }

    /**
     * <p>[概 要] ビル履歴IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value ビル履歴ID
     */
    public void setBillRid(long value) {
        billRid = value;
    }

    /**
     * <p>[概 要] ビルランクCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value ビルランクCD
     */
    public void setBlrankCd(int value) {
        blrankCd = value;
    }

    /**
     * <p>[概 要] 監視装置履歴ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 監視装置履歴ID
     */
    public void setKsouchiRid(long value) {
        ksouchiRid = value;
    }

    // CWK2-0097MA 追加開始
    /**
     * <p>[概 要] 資産管理会社CD(ビル)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] CWK2-0097MA 対応により追加。</p>
     * @param value 資産管理会社CD(ビル)
     */
    public void setSisnkaiBiCd(int value) {
        sisnkaiBiCd = value;
    }
    // CWK2-0097MA 追加終了

    /**
     * <p>[概 要] 資産管理会社履歴ID(ビル)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 資産管理会社履歴ID(ビル)
     */
    public void setSisnkaiBkRid(long value) {
        sisnkaiBkRid = value;
    }

    /**
     * <p>[概 要] 警報種別名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 警報種別名称
     */
    public void setKeihousbtNm(String value) {
        keihousbtNm = value;
    }

    /**
     * <p>[概 要] 対応分類名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 対応分類名称
     */
    public void setTaioubunruiNm(String value) {
        taioubunruiNm = value;
    }

    /**
     * <p>[概 要] 資産管理会社履歴ID(装置)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 資産管理会社履歴ID(装置)
     */
    public void setSisnkaiSoRid(long value) {
        sisnkaiSoRid = value;
    }

    /**
     * <p>[概 要] 資産管理事業本部CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 資産管理事業本部CD
     */
    public void setSisnjghbCd(int value) {
        sisnjghbCd = value;
    }

    /**
     * <p>[概 要] 資産管理事業部CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 資産管理事業部CD
     */
    public void setSisnjgbuCd(int value) {
        sisnjgbuCd = value;
    }

    /**
     * <p>[概 要] 資産管理事業所履歴IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 資産管理事業所履歴ID
     */
    public void setSisnjgshRid(long value) {
        sisnjgshRid = value;
    }

    /**
     * <p>[概 要] ユニット数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value ユニット数
     */
    public void setUnitSu(int value) {
        unitSu = value;
    }

    /**
     * <p>[概 要] 発生・復旧フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 発生・復旧フラグ
     */
    public void setHeHuFlg(int value) {
        heHuFlg = value;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 新設中試験モードフラグ
     */
    public void setSinsetuFlg(int value) {
        sinsetuFlg = value;
    }

    /**
     * <p>[概 要] 停電マスクフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 停電マスクフラグ
     */
    public void setTidenmskFlg(int value) {
        tidenmskFlg = value;
    }

    /**
     * <p>[概 要] 停電マスク中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 停電マスク中フラグ
     */
    public void setTidenmskcFlg(int value) {
        tidenmskcFlg = value;
    }

    /**
     * <p>[概 要] 警報マスクフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 警報マスクフラグ
     */
    public void setKeihoMskFlg(int value) {
        keihoMskFlg = value;
    }

    /**
     * <p>[概 要] 警報マスク中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 警報マスク中フラグ
     */
    public void setKeihoMskcFlg(int value) {
        keihoMskcFlg = value;
    }

    /**
     * <p>[概 要] B系マスク中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value B系マスク中フラグ
     */
    public void setBkeiFlg(int value) {
        bkeiFlg = value;
    }

    /**
     * <p>[概 要] RE試験中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value RE試験中フラグ
     */
    public void setResikenFlg(int value) {
        resikenFlg = value;
    }

    /**
     * <p>[概 要] 装置試験中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 装置試験中フラグ
     */
    public void setSikenFlg(int value) {
        sikenFlg = value;
    }

    /**
     * <p>[概 要] 遠隔試験中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 遠隔試験中フラグ
     */
    public void setEnsikenFlg(int value) {
        ensikenFlg = value;
    }

    /**
     * <p>[概 要] 通信異常マスク中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 通信異常マスク中フラグ
     */
    public void setTushincFlg(int value) {
        tushincFlg = value;
    }

    /**
     * <p>[概 要] 放電マスク中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 放電マスク中フラグ
     */
    public void setHoudenFlg(int value) {
        houdenFlg = value;
    }

    /**
     * <p>[概 要] 診断グループ識別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 診断グループ識別
     */
    public void setShindanG(String value) {
        shindanG = value;
    }

    /**
     * <p>[概 要] 警報計測値グループIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 警報計測値グループID
     */
    public void setKeihoKeisokutiGrpId(long value) {
        keihoKeisokutiGrpId = value;
    }

    /**
     * <p>[概 要] 特定作業フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 特定作業フラグ
     */
    public void setTokuteiOnFlg(int value) {
        tokuteiOnFlg = value;
    }

    /**
     * <p>[概 要] 発行者ユーザ区分コードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 発行者ユーザ区分コード
     */
    public void setHaUserKbnCd(int value) {
        haUserKbnCd = value;
    }

    /**
     * <p>[概 要] 対応装置種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 対応装置種別CD
     */
    public void setTaiouSotiSbtCd(int value) {
        taiouSotiSbtCd = value;
    }

    /**
     * <p>[概 要] 対応履歴IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 対応履歴ID
     */
    public void setTaiouRId(long value) {
        taiouRId = value;
    }

    /**
     * <p>[概 要] 対応区分ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 対応区分ＣＤ
     */
    public void setTaiouKbn(int value) {
        taiouKbn = value;
    }

    /**
     * <p>[概 要] 対応内容を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 対応内容
     */
    public void setTaiouNaiyo(String value) {
        taiouNaiyo = value;
    }

    /**
     * <p>[概 要] 連絡手段CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 連絡手段CD
     */
    public void setRenrakuSCd(int value) {
        renrakuSCd = value;
    }

    /**
     * <p>[概 要] 連絡方向 A_RENRAKU_DOMを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 連絡方向 A_RENRAKU_DOM
     */
    public void setRenrakuDom(int value) {
        renrakuDom = value;
    }

    /**
     * <p>[概 要] 連絡結果A_RENRAKU_KEKAを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 連絡結果A_RENRAKU_KEKA
     */
    public void setRenrakuKeka(int value) {
        renrakuKeka = value;
    }

    /**
     * <p>[概 要] 相手先会社名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 相手先会社名称
     */
    public void setAudiCompNm(String value) {
        audiCompNm = value;
    }

    /**
     * <p>[概 要] 相手先部門名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 相手先部門名称
     */
    public void setAudiBumnNm(String value) {
        audiBumnNm = value;
    }

    /**
     * <p>[概 要] 相手先対応者名（混在）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 相手先対応者名（混在）
     */
    public void setAudiTaioTaNm(String value) {
        audiTaioTaNm = value;
    }

    /**
     * <p>[概 要] 相手先連絡番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 相手先連絡番号
     */
    public void setAudiTel(String value) {
        audiTel = value;
    }

    /**
     * <p>[概 要] 連絡・情報配信履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 連絡・情報配信履歴ＩＤ
     */
    public void setRenHaisnSId(long value) {
        renHaisnSId = value;
    }

    /**
     * <p>[概 要] ＮＧ要因を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value ＮＧ要因
     */
    public void setNgYouin(String value) {
        ngYouin = value;
    }

    /**
     * <p>[概 要] エラー内容の呼び出し元を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value エラー内容の呼び出し元
     */
    public void setErrorNaiyo(int value) {
        errorNaiyo = value;
    }

    /**
     * <p>[概 要] 対応登録パターンの呼び出し元を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 対応登録パターンの呼び出し元
     */
    public void setTourokuPtn(int value) {
        tourokuPtn = value;
    }

    /**
     * <p>[概 要] ユーザ(ブロック支店CD)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ(ブロック支店CD)
     */
    public int getHaSitenCd() {
        return haSitenCd;
    }

    /**
     * <p>[概 要] 対応情報要求種別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応情報要求種別CD
     */
    public int getReqSbtCd() {
        return reqSbtCd;
    }

    /**
     * <p>[概 要] 対応基本IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応基本ID
     */
    public long getTaiouId() {
        return taiouId;
    }

    /**
     * <p>[概 要] 情報区分CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報区分CD
     */
    public int getJohokbnCd() {
        return johokbnCd;
    }

    /**
     * <p>[概 要] 情報種別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報種別CD
     */
    public int getJohosbtCd() {
        return johosbtCd;
    }

    /**
     * <p>[概 要] 対応優先CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応優先CD
     */
    public int getTaiouYusenCd() {
        return taiouYusenCd;
    }

    /**
     * <p>[概 要] ブロック支店CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店CD
     */
    public int getSitenCd() {
        return sitenCd;
    }

    /**
     * <p>[概 要] 県域支店CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店CD
     */
    public int getEigyoCd() {
        return eigyoCd;
    }

    /**
     * <p>[概 要] サービスセンタCDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタCD
     */
    public int getScCd() {
        return scCd;
    }

    /**
     * <p>[概 要] ビルIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルID
     */
    public String getBillId() {
        return billId;
    }

    /**
     * <p>[概 要] ビル名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル名称
     */
    public String getBillNm() {
        return billNm;
    }

    /**
     * <p>[概 要] 設置フロアCDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロアCD
     */
    public int getFloorCd() {
        return floorCd;
    }

    /**
     * <p>[概 要] 設置フロア名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロア名称
     */
    public String getFloorNm() {
        return floorNm;
    }

    /**
     * <p>[概 要] 監視装置IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ID
     */
    public String getSotiId() {
        return sotiId;
    }

    /**
     * <p>[概 要] 対応装置名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応装置名称
     */
    public String getTaiouSotNm() {
        return taiouSotNm;
    }

    /**
     * <p>[概 要] 監視装置名称(個別)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置名称(個別)
     */
    public String getSotNm2() {
        return sotNm2;
    }

    /**
     * <p>[概 要] 号器を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 号器
     */
    public int getGoki() {
        return goki;
    }

    /**
     * <p>[概 要] 警報IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報ID
     */
    public long getKeihoId() {
        return keihoId;
    }

    /**
     * <p>[概 要] 警報種別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別CD
     */
    public int getKeihousbtCd() {
        return keihousbtCd;
    }

    /**
     * <p>[概 要] 警報内容CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容CD
     */
    public int getKeihouCd() {
        return keihouCd;
    }

    /**
     * <p>[概 要] 警報内容名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容名称
     */
    public String getKeihouNm() {
        return keihouNm;
    }

    /**
     * <p>[概 要] 対応分類CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類CD
     */
    public int getTaioubunruiCd() {
        return taioubunruiCd;
    }

    /**
     * <p>[概 要] 資産管理会社CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社CD
     */
    public int getSisnkaiSoCd() {
        return sisnkaiSoCd;
    }

    /**
     * <p>[概 要] 資産管理会社名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社名称
     */
    public String getSisnkaiTaNm() {
        return sisnkaiTaNm;
    }

    /**
     * <p>[概 要] 資産管理事業所CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業所CD
     */
    public int getSisnjgshCd() {
        return sisnjgshCd;
    }

    /**
     * <p>[概 要] 資産管理事業所名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業所名称
     */
    public String getSisnjgshNm() {
        return sisnjgshNm;
    }

    /**
     * <p>[概 要] 発生日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生日時
     */
    public Timestamp getHatuDt() {
        return hatuDt;
    }

    /**
     * <p>[概 要] 復旧日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 復旧日時
     */
    public Timestamp getHukuDt() {
        return hukuDt;
    }

    /**
     * <p>[概 要] SC引継ぎフラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return SC引継ぎフラグ
     */
    public int getScHikitugiFlg() {
        return scHikitugiFlg;
    }

    /**
     * <p>[概 要] 停電原因ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電原因ＣＤ
     */
    public int getTidenGain() {
        return tidenGain;
    }

    /**
     * <p>[概 要] 集計区分を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 集計区分
     */
    public String getSyukeiKbn() {
        return syukeiKbn;
    }

    /**
     * <p>[概 要] 記事を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 記事
     */
    public String getKiji400() {
        return kiji400;
    }

    /**
     * <p>[概 要] 再対応フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 再対応フラグ
     */
    public int getTaiocyuFlg() {
        return taiocyuFlg;
    }

    /**
     * <p>[概 要] メーカ公開(情報数)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メーカ公開(情報数)
     */
    public long getMakerNum() {
        return makerNum;
    }

    /**
     * <p>[概 要] メーカ公開(区分フラグ)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メーカ公開(区分フラグ)
     */
    public int[] getMakerKbnFlg() {
        return makerKbnFlg;
    }

    /**
     * <p>[概 要] メーカ公開(メーカ名CD)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メーカ公開(メーカ名CD)
     */
    public int[] getMakerCd() {
        return makerCd;
    }

    /**
     * <p>[概 要] メーカ公開(メーカ名称)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メーカ公開(メーカ名称)
     */
    public String[] getMakerNm() {
        return makerNm;
    }

    /**
     * <p>[概 要] FDC(情報数)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return FDC(情報数)
     */
    public int getFdcInfoNum() {
        return fdcInfoNum;
    }

    /**
     * <p>[概 要] FDC(区分フラグ)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return FDC(区分フラグ)
     */
    public int[] getFdcCd() {
        return fdcCd;
    }

    /**
     * <p>[概 要] FDC(FDC番号)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return FDC(FDC番号)
     */
    public String[] getCardNo() {
        return cardNo;
    }

    /**
     * <p>[概 要] FDC(SOPHIA故障カードID)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return FDC(SOPHIA故障カードID)
     */
    public String[] getSophiaCardNo() {
        return sophiaCardNo;
    }

    /**
     * <p>[概 要] FDC(故障カードID)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return FDC(故障カードID)
     */
    public long[] getFdcId() {
        return fdcId;
    }

    /**
     * <p>[概 要] 対応発行者(会社名)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応発行者(会社名)
     */
    public String getTaiouHakkouKnm() {
        return taiouHakkouKnm;
    }
    /**
     * <p>[概 要] 対応発行者(部署名)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応発行者(部署名)
     */
    public String getTaiouHakkouBnm() {
        return taiouHakkouBnm;
    }

    /**
     * <p>[概 要] 対応発行者(担当者名)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応発行者(担当者名)
     */
    public String getTaiouHakkouNm() {
        return taiouHakkouNm;
    }

    /**
     * <p>[概 要] 対応完了者(会社名)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応完了者(会社名)
     */
    public String getTaiouEndKnm() {
        return taiouEndKnm;
    }

    /**
     * <p>[概 要] 対応発行者(部署名)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応発行者(部署名)
     */
    public String getTaiouEndBnm() {
        return taiouEndBnm;
    }

    /**
     * <p>[概 要] 対応発行者(担当者名)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応発行者(担当者名)
     */
    public String getTaiouEndNm() {
        return taiouEndNm;
    }

    /**
     * <p>[概 要] ユーザ区分を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ区分
     */
    public int getUserKbn() {
        return userKbn;
    }

    /**
     * <p>[概 要] 警報日時識別を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  警報日時識別
     */
    public int getKeihodtSbt() {
        return keihodtSbt;
    }

    /**
     * <p>[概 要] ブロック支店履歴IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店履歴ID
     */
    public long getSitenRid() {
        return sitenRid;
    }

    /**
     * <p>[概 要] 県域支店履歴IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店履歴ID
     */
    public long getEigyoRid() {
        return eigyoRid;
    }

    /**
     * <p>[概 要] サービスセンタ履歴IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタ履歴ID
     */
    public long getScRid() {
        return scRid;
    }

    /**
     * <p>[概 要] ビル履歴IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル履歴ID
     */
    public long getBillRid() {
        return billRid;
    }

    /**
     * <p>[概 要] ビルランクCDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランクCD
     */
    public int getBlrankCd() {
        return blrankCd;
    }

    /**
     * <p>[概 要] 監視装置履歴IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置履歴ID
     */
    public long getKsouchiRid() {
        return ksouchiRid;
    }

    // CWK2-0097MA 追加開始
    /**
     * <p>[概 要] 資産管理会社CD(ビル)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] CWK2-0097MA 対応により追加。</p>
     * @return 資産管理会社履歴ID(ビル)
     */
    public int getSisnkaiBiCd() {
        return sisnkaiBiCd;
    }
    // CWK2-0097MA 追加終了

    /**
     * <p>[概 要] 資産管理会社履歴ID(ビル)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社履歴ID(ビル)
     */
    public long getSisnkaiBkRid() {
        return sisnkaiBkRid;
    }

    /**
     * <p>[概 要] 警報種別名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別名称
     */
    public String getKeihousbtNm() {
        return keihousbtNm;
    }

    /**
     * <p>[概 要] 対応分類名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類名称
     */
    public String getTaioubunruiNm() {
        return taioubunruiNm;
    }

    /**
     * <p>[概 要] 資産管理会社履歴ID(装置)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社履歴ID(装置)
     */
    public long getSisnkaiSoRid() {
        return sisnkaiSoRid;
    }

    /**
     * <p>[概 要] 資産管理事業本部CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業本部CD
     */
    public int getSisnjghbCd() {
        return sisnjghbCd;
    }

    /**
     * <p>[概 要] 資産管理事業部CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業部CD
     */
    public int getSisnjgbuCd() {
        return sisnjgbuCd;
    }

    /**
     * <p>[概 要] 資産管理事業所履歴IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業所履歴ID
     */
    public long getSisnjgshRid() {
        return sisnjgshRid;
    }

    /**
     * <p>[概 要] ユニット数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユニット数
     */
    public int getUnitSu() {
        return unitSu;
    }

    /**
     * <p>[概 要] 発生・復旧フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生・復旧フラグ
     */
    public int getHeHuFlg() {
        return heHuFlg;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新設中試験モードフラグ
     */
    public int getSinsetuFlg() {
        return sinsetuFlg;
    }

    /**
     * <p>[概 要] 停電マスクフラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電マスクフラグ
     */
    public int getTidenmskFlg() {
        return tidenmskFlg;
    }

    /**
     * <p>[概 要] 停電マスク中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電マスク中フラグ
     */
    public int getTidenmskcFlg() {
        return tidenmskcFlg;
    }

    /**
     * <p>[概 要] 警報マスクフラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報マスクフラグ
     */
    public int getKeihoMskFlg() {
        return keihoMskFlg;
    }

    /**
     * <p>[概 要] 警報マスク中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報マスク中フラグ
     */
    public int getKeihoMskcFlg() {
        return keihoMskcFlg;
    }

    /**
     * <p>[概 要] B系マスク中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return B系マスク中フラグ
     */
    public int getBkeiFlg() {
        return bkeiFlg;
    }

    /**
     * <p>[概 要] RE試験中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return RE試験中フラグ
     */
    public int getResikenFlg() {
        return resikenFlg;
    }

    /**
     * <p>[概 要] 装置試験中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置試験中フラグ
     */
    public int getSikenFlg() {
        return sikenFlg;
    }

    /**
     * <p>[概 要] 遠隔試験中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遠隔試験中フラグ
     */
    public int getEnsikenFlg() {
        return ensikenFlg;
    }

    /**
     * <p>[概 要] 通信異常マスク中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通信異常マスク中フラグ
     */
    public int getTushincFlg() {
        return tushincFlg;
    }

    /**
     * <p>[概 要] 放電マスク中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 放電マスク中フラグ
     */
    public int getHoudenFlg() {
        return houdenFlg;
    }

    /**
     * <p>[概 要] 診断グループ識別を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 診断グループ識別
     */
    public String getShindanG() {
        return shindanG;
    }

    /**
     * <p>[概 要] 警報計測値グループIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報計測値グループID
     */
    public long getKeihoKeisokutiGrpId() {
        return keihoKeisokutiGrpId;
    }

    /**
     * <p>[概 要] 特定作業フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 特定作業フラグ
     */
    public int getTokuteiOnFlg() {
        return tokuteiOnFlg;
    }

    /**
     * <p>[概 要] 発行者ユーザ区分コードを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発行者ユーザ区分コード
     */
    public int getHaUserKbnCd() {
        return haUserKbnCd;
    }

    /**
     * <p>[概 要] 対応装置種別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応装置種別CD
     */
    public int getTaiouSotiSbtCd() {
        return taiouSotiSbtCd;
    }

    /**
     * <p>[概 要] 対応履歴IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＮＧ要因
     */
    public long getTaiouRId() {
        return taiouRId;
    }

    /**
     * <p>[概 要] 対応区分ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応区分ＣＤ
     */
    public int getTaiouKbn() {
        return taiouKbn;
    }

    /**
     * <p>[概 要] 対応内容を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応内容
     */
    public String getTaiouNaiyo() {
        return taiouNaiyo;
    }

    /**
     * <p>[概 要] 連絡手段CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡手段CD
     */
    public int getRenrakuSCd() {
        return renrakuSCd;
    }

    /**
     * <p>[概 要] 連絡方向 A_RENRAKU_DOMを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡方向 A_RENRAKU_DOM
     */
    public int getRenrakuDom() {
        return renrakuDom;
    }

    /**
     * <p>[概 要] 連絡結果A_RENRAKU_KEKAを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡結果A_RENRAKU_KEKA
     */
    public int getRenrakuKeka() {
        return renrakuKeka;
    }

    /**
     * <p>[概 要] 相手先会社名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 相手先会社名称
     */
    public String getAudiCompNm() {
        return audiCompNm;
    }

    /**
     * <p>[概 要] 相手先部門名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 相手先部門名称
     */
    public String getAudiBumnNm() {
        return audiBumnNm;
    }

    /**
     * <p>[概 要] 相手先対応者名（混在）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 相手先対応者名（混在）
     */
    public String getAudiTaioTaNm() {
        return audiTaioTaNm;
    }

    /**
     * <p>[概 要] 相手先連絡番号を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 相手先連絡番号
     */
    public String getAudiTel() {
        return audiTel;
    }

    /**
     * <p>[概 要] 連絡・情報配信履歴ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡・情報配信履歴ＩＤ
     */
    public long getRenHaisnSId() {
        return renHaisnSId;
    }

    /**
     * <p>[概 要] ＮＧ要因を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＮＧ要因
     */
    public String getNgYouin() {
        return ngYouin;
    }

    /**
     * <p>[概 要] エラー内容を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エラー内容
     */
    public int getErrorNaiyo() {
        return errorNaiyo;
    }

    /**
     * <p>[概 要] 対応登録パターンを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応登録パターン
     */
    public int getTourokuPtn() {
        return tourokuPtn;
    }

    /**
     * <p>[概 要] メール受領確認日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メール受領確認日時
     */
    public Timestamp getAudiJryoDt() {
        return audiJryoDt;
    }
    /**
     * <p>[概 要] 登録済み関連ファイル情報数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 登録済み関連ファイル情報数
     */
    public int getTempFileNum() {
        return tempFileNum;
    }

    /**
     * <p>[概 要] 関連ファイル登録・削除情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 関連ファイル登録・削除情報
     */
    public List getTempFileList() {
        return tempFileList;
    }

    /**
     * <p>[概 要] 対応日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応日時
     */
    public Timestamp getTaiouMdt() {
        return taiouMdt;
    }

    /**
     * <p>[概 要] 自社名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自社名称
     */
    public String getJisya() {
        return jisya;
    }

    /**
     * <p>[概 要] 自部門名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自部門名称
     */
    public String getJiBmn() {
        return jiBmn;
    }

    /**
     * <p>[概 要] 対応者名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応者名称
     */
    public String getTaiouNm() {
        return taiouNm;
    }

    /**
     * <p>[概 要] 対応発行者(ユーザコード)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応発行者(ユーザコード)
     */
    public String getTaiouHakkouUsrCd() {
        return taiouHakkouUsrCd;
    }

    /**
     * <p>[概 要] 対応完了者(ユーザコード)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応完了者(ユーザコード)
     */
    public String getTaiouEndUsrCd() {
        return taiouEndUsrCd;
    }

    /**
     * <p>[概 要] 警報識別ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報識別ＣＤ
     */
    public int getKeihoSibtCd() {
        return keihoSibtCd;
    }

    /**
     * <p>[概 要] 遠隔制御設定ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遠隔制御設定ＩＤ
     */
    public long getRemoteControlSetId() {
        return remoteControlSetId;
    }

    /**
     * <p>[概 要] 警報識別詳細ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報識別詳細ＣＤ
     */
    public int getkeihoSistCd() {
        return keihoSistCd;
    }

    /**
     * <p>[概 要] ＭＡＣＳ空調遠隔制御設定ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＭＡＣＳ空調遠隔制御設定ＩＤ
     */
    public long getAirConditioningRemoteControlSetId() {
        return airConditioningRemoteControlSetId;
    }

    /**
     * <p>[概 要] エラー項目名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エラー項目名称
     */
    public String getErrItemNm() {
        return errItemNm;
    }

    /**
     * <p>[概 要] 対応状態CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouJyoutai 対応状態CD
     */
    public void setTaiouJyoutai(int newTaiouJyoutai) {
        taiouJyoutai = newTaiouJyoutai;
    }

    /**
     * <p>[概 要] 対応状態CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応状態CD
     */
    public int getTaiouJyoutai() {
        return taiouJyoutai;
    }

    /**
     * <p>[概 要] 共有フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKyoyuFlg 共有フラグ
     */
    public void setKyoyuFlg(int newKyoyuFlg) {
        kyoyuFlg = newKyoyuFlg;
    }

    /**
     * <p>[概 要] 共有フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 共有フラグ
     */
    public int getKyoyuFlg() {
        return kyoyuFlg;
    }

    /**
     * <p>[概 要] 停電原因CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKyoyuFlg 停電原因CD
     */
    public void setTeidenCd(int newKyoyuFlg) {
        teidenCd = newKyoyuFlg;
    }

    /**
     * <p>[概 要] 停電原因CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電原因CD
     */
    public int getTeidenCd() {
        return teidenCd;
    }

    /**
     * <p>[概 要] 停電原因を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 検索タイプ
     */
    public String getTeidenG() {
        return teidenG;
    }

    /**
     * <p>[概 要] 停電原因を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTeiden 検索タイプ
     */
    public void setTeidenG(String newTeiden) {
        teidenG = newTeiden;
    }

    /**
     * <p>[概 要] 検索タイプを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 検索タイプ
     */
    public String getSrchType() {
        return srchType;
    }

    /**
     * <p>[概 要] 検索タイプを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSrchType 検索タイプ
     */
    public void setSrchType(String newSrchType) {
        srchType = newSrchType;
    }

    /**
     * <p>[概 要] 情報種別検索結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResult 情報種別検索結果
     */
    public void setJyohoSbtResultList(List newResult) {
        //情報種別結果を保存
        jyohoSbtResultList = newResult;
    }

    /**
     * <p>[概 要] 情報種別検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報種別検索結果
     */
    public List getJyohoSbtResultList() {
        return jyohoSbtResultList;
    }

    /**
     * <p>[概 要] 情報区分検索結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResult 情報区分検索結果
     */
    public void setJyohoKbnResultList(List newResult) {
        //情報区分結果を保存
        jyohoKbnResultList = newResult;
    }

    /**
     * <p>[概 要] 情報区分検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報区分検索結果
     */
    public List getJyohoKbnResultList() {
        return jyohoKbnResultList;
    }

    /**
     * <p>[概 要] 対応優先検索結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResult 対応優先検索結果
     */
    public void setTaiouUsenResultList(List newResult) {
        //対応優先結果を保存
        taiouUsenResultList = newResult;
    }

    /**
     * <p>[概 要] 対応優先検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応優先検索結果
     */
    public List getTaiouUsenResultList() {
        return taiouUsenResultList;
    }

    /**
     * <p>[概 要] 警報種別検索結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResult 警報種別検索結果
     */
    public void setKeihouSbtResultList(List newResult) {
        //警報種別結果を保存
        keihouSbtResultList = newResult;
    }

    /**
     * <p>[概 要] 警報種別検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別検索結果
     */
    public List getKeihouSbtResultList() {
        return keihouSbtResultList;
    }

    /**
     * <p>[概 要] 対応分類検索結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResult 対応分類検索結果
     */
    public void setTaiouBnriResultList(List newResult) {
        //対応優先結果を保存
        taiouBnriResultList = newResult;
    }

    /**
     * <p>[概 要] 対応分類検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類検索結果
     */
    public List getTaiouBnriResultList() {
        return taiouBnriResultList;
    }

    /**
     * <p>[概 要] 資産管理会社検索結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResult 資産管理会社検索結果
     */
    public void setSisanKResultList(List newResult) {
        sisanKResultList = newResult;
    }

    /**
     * <p>[概 要] 資産管理会社検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社検索結果
     */
    public List getSisanKResultList() {
        return sisanKResultList;
    }

    /**
     * <p>[概 要] 資産管理事業所検索結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResult 資産管理事業所検索結果
     */
    public void setSisanJResultList(List newResult) {
        sisanJResultList = newResult;
    }

    /**
     * <p>[概 要] 資産管理事業所検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業所検索結果
     */
    public List getSisanJResultList() {
        return sisanJResultList;
    }

    /**
     * <p>[概 要] エリア検索結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResult エリア情報検索結果
     */
    public void setAreaResultList(List newResult) {
        areaResultList = newResult;
    }

    /**
     * <p>[概 要] エリア情報検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エリア情報検索結果
     */
    public List getAreaResultList() {
        return areaResultList;
    }

    /**
     * <p>[概 要] 県域情報検索結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResult 県域情報検索結果
     */
    public void setPreRegResultList(List newResult) {
        preRegResultList = newResult;
    }

    /**
     * <p>[概 要] 県域情報検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域情報検索結果
     */
    public List getPreRegResultList() {
        return preRegResultList;
    }

    /**
    * <p>[概 要] サービスセンタ情報検索結果を設定します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @param newResult サービスセンタ情報検索結果
    */
   public void setServCntResultList(List newResult) {
       servCntResultList = newResult;
   }

    /**
     * <p>[概 要] サービスセンタ情報検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタ情報検索結果
     */
    public List getServCntResultList() {
        return servCntResultList;
    }

    /**
     * <p>[概 要] 設置フロア検索結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResult 設置フロア検索結果
     */
    public void setFloorCntResultList(List newResult) {
        floorCntResultList = newResult;
    }

     /**
      * <p>[概 要] 設置フロア検索結果を取得します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @return 設置フロア検索結果
      */
     public List getFloorCntResultList() {
         return floorCntResultList;
     }

     /**
      * <p>[概 要] 設備号器名称情報検索結果を設定します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @param newResult 設備号器名称情報検索結果
      */
     public void setSetubiGoukiCntResultList(List newResult) {
         setubiGoukiCntResultList = newResult;
     }

     /**
      * <p>[概 要] 設備号器名称情報検索結果を取得します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @return 設備号器名称情報検索結果
      */
     public List getSetubiGoukiCntResultList() {
         return setubiGoukiCntResultList;
     }

     /**
      * <p>[概 要] ビル情報検索結果を設定します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @param newResult ビル情報検索結果
      */
     public void setBillCntResultList(List newResult) {
         bilResultList = newResult;
     }

     /**
      * <p>[概 要] ビル情報検索結果を取得します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @return ビル情報検索結果
      */
     public List getBillCntResultList() {
         return bilResultList;
     }

     /**
      * <p>[概 要] 停電原因情報検索結果を設定します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @param newResult 停電原因情報検索結果
      */
     public void setTeidenResultList(List newResult) {
         teidenResultList = newResult;
     }

     /**
      * <p>[概 要] 停電原因情報検索結果を取得します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @return 停電原因情報検索結果
      */
     public List getTeidenResultList() {
         return teidenResultList;
     }

     /**
      * <p>[概 要] 対応登録変更画面の分数を設定します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] コンボボックス情報を取得する際の分岐判断に使用します。</p>
      * @param newInt 画面の分数
      */
     public void setFrameChek(int newInt) {
         frameBun = newInt;
     }

     /**
      * <p>[概 要] 対応登録変更画面の分数を取得します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] コンボボックス情報を取得する際の分岐判断に使用します。</p>
      * @return 画面の分数
      */
     public int getFrameChek() {
         return frameBun;
     }

     /**
      * <p>[概 要] 変更前の対応レコードを設定します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @param newBo 対応レコード
      */
     public void setTaiouRecordBo(SComSupportBasicEntryBO newBo) {
         taiouRecordBo = newBo;
     }

     /**
      * <p>[概 要] 変更前の対応レコードを取得します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @return 対応レコード
      */
     public SComSupportBasicEntryBO getTaiouRecordBo() {
         return taiouRecordBo;
     }

     /**
      * <p>[概 要] 0報連絡状態CDを設定します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @param newZerohouCd 0報連絡状態CD
      */
     public void setZerohouCd(int newZerohouCd) {
         zerohouCd = newZerohouCd;
     }

     /**
      * <p>[概 要] 0報連絡状態CDを取得します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @return 0報連絡状態CD
      */
     public int getZerohouCd() {
         return zerohouCd;
     }

     /**
      * <p>[概 要] 0報・終報連絡必要数を設定します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @param newZerohouSu 0報・終報連絡必要数
      */
     public void setZerohouSu(int newZerohouSu) {
         zerohouSu = newZerohouSu;
     }

     /**
      * <p>[概 要] 0報・終報連絡必要数を取得します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @return 0報・終報連絡必要数
      */
     public int getZerohouSu() {
         return zerohouSu;
     }

     /**
      * <p>[概 要] 0報連絡終了数を設定します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @param newZerohouE 0報連絡終了数
      */
     public void setZerohouE(int newZerohouE) {
         zerohouE = newZerohouE;
     }

     /**
      * <p>[概 要] 0報連絡終了数を取得します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @return 0報連絡終了数
      */
     public int getZerohouE() {
         return zerohouE;
     }

     /**
      * <p>[概 要] 電力会社連絡状態CDを設定します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @param newRenDenCd 電力会社連絡状態CD
      */
     public void setRenDenCd(int newRenDenCd) {
         renDenCd = newRenDenCd;
     }

     /**
      * <p>[概 要] 電力会社連絡状態CDを取得します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @return 電力会社連絡状態CD
      */
     public int getRenDenCd() {
         return renDenCd;
     }

     /**
      * <p>[概 要] 駆付要請状態CDを設定します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @param newKaketukeReCd 駆付要請状態CD
      */
     public void setKaketukeReCd(int newKaketukeReCd) {
         kaketukeReCd = newKaketukeReCd;
     }

     /**
      * <p>[概 要] 駆付要請状態CDを取得します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @return 駆付要請状態CD
      */
     public int getKaketukeReCd() {
         return kaketukeReCd;
     }

     /**
      * <p>[概 要] 駆付状態CDを設定します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @param newKaketukeCd 駆付状態CD
      */
     public void setKaketukeCd(int newKaketukeCd) {
         kaketukeCd = newKaketukeCd;
     }

     /**
      * <p>[概 要] 駆付状態CDを取得します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @return 駆付状態CD
      */
     public int getKaketukeCd() {
         return kaketukeCd;
     }

     /**
      * <p>[概 要] 修理措置状態CDを設定します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @param newSyuuriCd 修理措置状態CD
      */
     public void setSyuuriCd(int newSyuuriCd) {
         syuuriCd = newSyuuriCd;
     }

     /**
      * <p>[概 要] 修理措置状態CDを取得します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @return 修理措置状態CD
      */
     public int getSyuuriCd() {
         return syuuriCd;
     }

     /**
      * <p>[概 要] 最終検査状態CDを設定します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @param newEknsaCd 最終検査状態CD
      */
     public void setEknsaCd(int newEknsaCd) {
         eknsaCd = newEknsaCd;
     }

     /**
      * <p>[概 要] 最終検査状態CDを取得します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @return 最終検査状態CD
      */
     public int getEknsaCd() {
         return eknsaCd;
     }

     /**
      * <p>[概 要] 終報連絡状態CDを設定します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @param newRenEndCd 終報連絡状態CD
      */
     public void setRenEndCd(int newRenEndCd) {
         renEndCd = newRenEndCd;
     }

     /**
      * <p>[概 要] 終報連絡状態CDを取得します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @return 終報連絡状態CD
      */
     public int getRenEndCd() {
         return renEndCd;
     }

     /**
      * <p>[概 要] 終報連絡終了数を設定します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @param newRenEndE 終報連絡終了数
      */
     public void setRenEndE(int newRenEndE) {
         renEndE = newRenEndE;
     }

     /**
      * <p>[概 要] 終報連絡終了数を取得します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @return 終報連絡終了数
      */
     public int getRenEndE() {
         return renEndE;
     }

     //CWK2-0070SI4 追加開始
     /**
      * <p>[概 要] イベント履歴画面からの遷移判定を設定します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * <p>[履 歴] 2006/04/03 CWK2-0070SI4 対応により追加。</p>
      * @param newIsEventFlg イベント履歴画面からの遷移判定
      */
     public void setIsEventFlg(boolean newIsEventFlg) {
         isEventFlg = newIsEventFlg;
     }
     //CWK2-0070SI4 追加終了

     //CWK2-0070SI4 追加開始
     /**
      * <p>[概 要] イベント履歴画面からの遷移判定を取得します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * <p>[履 歴] 2006/04/03 CWK2-0070SI4 対応により追加。</p>
      * @return イベント履歴画面からの遷移判定
      */
     public boolean getIsEventFlg() {
         return isEventFlg;
     }
     //CWK2-0070SI4 追加終了

     //CWK2-0140SP 追加開始
     /**
      * <p>[概 要] ＯＰＣ表示フラグを設定します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * <p>[履 歴] 2006/04/28 CWK2-0140SP 対応により追加。</p>
      * @param newOpcHyoujiFlg ＯＰＣ表示フラグ
      */
     public void setOpcHyoujiFlg(int newOpcHyoujiFlg) {
         opcHyoujiFlg = newOpcHyoujiFlg;
     }
     //CWK2-0140SP 追加終了

     //CWK2-0140SP 追加開始
     /**
      * <p>[概 要] ＯＰＣ表示フラグを取得します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * <p>[履 歴] 2006/04/28 CWK2-0140SP 対応により追加。</p>
      * @return ＯＰＣ表示フラグ
      */
     public int getOpcHyoujiFlg() {
         return opcHyoujiFlg;
     }
     //CWK2-0140SP 追加終了

     // CW22-0211 追加開始
     /**
      * <p>[概 要] ダイアログメッセージ種別を設定します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * <p>[履 歴] 2007/03/21 CW22-0211SI 追加。</p>
      * @param newDialogMessageKind ダイアログメッセージ種別
      */
     public void setDialogMessageKind(int newDialogMessageKind) {
         dialogMessageKind = newDialogMessageKind;
     }

     /**
      * <p>[概 要] ダイアログメッセージ種別を取得します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * <p>[履 歴] 2007/03/21 CW22-0211SI 追加。</p>
      * @return ダイアログメッセージ種別
      */
     public int getDialogMessageKind() {
         return dialogMessageKind;
     }
     // CW22-0211SI 追加終了

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());
        sb.append(", haSitenCd = ");
        sb.append(haSitenCd);
        sb.append(", reqSbtCd = ");
        sb.append(reqSbtCd);
        sb.append(", taiouId = ");
        sb.append(taiouId);
        sb.append(", taiouNo = ");
        sb.append(taiouNo);
        sb.append(", johokbnCd = ");
        sb.append(johokbnCd);
        sb.append(", johosbtCd = ");
        sb.append(johosbtCd);
        sb.append(", taiouYusenCd = ");
        sb.append(taiouYusenCd);
        sb.append(", sitenCd = ");
        sb.append(sitenCd);
        sb.append(", eigyoCd = ");
        sb.append(eigyoCd);
        sb.append(", scCd = ");
        sb.append(scCd);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", billNm = ");
        sb.append(billNm);
        sb.append(", floorCd = ");
        sb.append(floorCd);
        sb.append(", floorNm = ");
        sb.append(floorNm);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", taiouSotNm = ");
        sb.append(taiouSotNm);
        sb.append(", sotNm2 = ");
        sb.append(sotNm2);
        sb.append(", goki = ");
        sb.append(goki);
        sb.append(", keihoId = ");
        sb.append(keihoId);
        sb.append(", keihousbtCd = ");
        sb.append(keihousbtCd);
        sb.append(", keihouCd = ");
        sb.append(keihouCd);
        sb.append(", keihouNm = ");
        sb.append(keihouNm);
        sb.append(", taioubunruiCd = ");
        sb.append(taioubunruiCd);
        sb.append(", sisnkaiSoCd = ");
        sb.append(sisnkaiSoCd);
        sb.append(", sisnkaiTaNm = ");
        sb.append(sisnkaiTaNm);
        sb.append(", sisnjgshCd = ");
        sb.append(sisnjgshCd);
        sb.append(", sisnjgshNm = ");
        sb.append(sisnjgshNm);
        sb.append(", hatuDt = ");
        sb.append(hatuDt);
        sb.append(", hukuDt = ");
        sb.append(hukuDt);
        sb.append(", scHikitugiFlg = ");
        sb.append(scHikitugiFlg);
        sb.append(", tidenGain = ");
        sb.append(tidenGain);
        sb.append(", syukeiKbn = ");
        sb.append(syukeiKbn);
        sb.append(", kiji400 = ");
        sb.append(kiji400);
        sb.append(", taiocyuFlg = ");
        sb.append(taiocyuFlg);
        sb.append(", makerNum = ");
        sb.append(makerNum);
        sb.append(", makerKbnFlg = ");
        sb.append(makerKbnFlg);
        sb.append(", makerCd = ");
        sb.append(makerCd);
        sb.append(", makerNm = ");
        sb.append(makerNm);
        sb.append(", fdcInfoNum = ");
        sb.append(fdcInfoNum);
        sb.append(", fdcCd = ");
        sb.append(fdcCd);
        sb.append(", cardNo = ");
        sb.append(cardNo);
        sb.append(", sophiaCardNo = ");
        sb.append(sophiaCardNo);
        sb.append(", fdcId = ");
        sb.append(fdcId);
        sb.append(", taiouHakkouUsrCd = ");
        sb.append(taiouHakkouUsrCd);
        sb.append(", taiouHakkouKnm = ");
        sb.append(taiouHakkouKnm);
        sb.append(", taiouHakkouBnm = ");
        sb.append(taiouHakkouBnm);
        sb.append(", taiouHakkouNm = ");
        sb.append(taiouHakkouNm);
        sb.append(", taiouEndUsrCd = ");
        sb.append(taiouEndUsrCd);
        sb.append(", taiouEndKnm = ");
        sb.append(taiouEndKnm);
        sb.append(", taiouEndBnm = ");
        sb.append(taiouEndBnm);
        sb.append(", taiouEndNm = ");
        sb.append(taiouEndNm);
        sb.append(", userKbn = ");
        sb.append(userKbn);
        sb.append(", keihodtSbt = ");
        sb.append(keihodtSbt);
        sb.append(", sitenRid = ");
        sb.append(sitenRid);
        sb.append(", eigyoRid = ");
        sb.append(eigyoRid);
        sb.append(", scRid = ");
        sb.append(scRid);
        sb.append(", billRid = ");
        sb.append(billRid);
        sb.append(", blrankCd = ");
        sb.append(blrankCd);
        sb.append(", ksouchiRid = ");
        sb.append(ksouchiRid);
        // CWK2-0097MA 追加開始
        sb.append(", sisnkaiBiCd = ");
        sb.append(sisnkaiBiCd);
        // CWK2-0097MA 追加終了
        sb.append(", sisnkaiBkRid = ");
        sb.append(sisnkaiBkRid);
        sb.append(", keihousbtNm = ");
        sb.append(keihousbtNm);
        sb.append(", taioubunruiNm = ");
        sb.append(taioubunruiNm);
        sb.append(", sisnkaiSoRid = ");
        sb.append(sisnkaiSoRid);
        sb.append(", sisnjghbCd = ");
        sb.append(sisnjghbCd);
        sb.append(", sisnjgbuCd = ");
        sb.append(sisnjgbuCd);
        sb.append(", sisnjgshRid = ");
        sb.append(sisnjgshRid);
        sb.append(", unitSu = ");
        sb.append(unitSu);
        sb.append(", heHuFlg = ");
        sb.append(heHuFlg);
        sb.append(", sinsetuFlg = ");
        sb.append(sinsetuFlg);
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
        sb.append(", keihoKeisokutiGrpId = ");
        sb.append(keihoKeisokutiGrpId);
        sb.append(", tokuteiOnFlg = ");
        sb.append(tokuteiOnFlg);
        sb.append(", haUserKbnCd = ");
        sb.append(haUserKbnCd);
        sb.append(", taiouSotiSbtCd = ");
        sb.append(taiouSotiSbtCd);
        sb.append(", callOrigin = ");
        sb.append(callOrigin);
        sb.append(", taiouRId = ");
        sb.append(taiouRId);
        sb.append(", taiouKbn = ");
        sb.append(taiouKbn);
        sb.append(", taiouNaiyo = ");
        sb.append(taiouNaiyo);
        sb.append(", renrakuSCd = ");
        sb.append(renrakuSCd);
        sb.append(", renrakuDom = ");
        sb.append(renrakuDom);
        sb.append(", renrakuKeka = ");
        sb.append(renrakuKeka);
        sb.append(", audiCompNm = ");
        sb.append(audiCompNm);
        sb.append(", audiBumnNm = ");
        sb.append(audiBumnNm);
        sb.append(", audiTaioTaNm = ");
        sb.append(audiTaioTaNm);
        sb.append(", audiTel = ");
        sb.append(audiTel);
        sb.append(", renHaisnSId = ");
        sb.append(renHaisnSId);
        sb.append(", ngYouin = ");
        sb.append(ngYouin);
        sb.append(", audiJryoDt = ");
        sb.append(audiJryoDt);
        sb.append(", tempFileNum = ");
        sb.append(tempFileNum);
        sb.append(", tempFileList = ");
        sb.append(tempFileList);
        sb.append(", taiouMdt = ");
        sb.append(taiouMdt);
        sb.append(", jisya = ");
        sb.append(jisya);
        sb.append(", jiBmn = ");
        sb.append(jiBmn);
        sb.append(", taiouNm = ");
        sb.append(taiouNm);
        sb.append(", errorNaiyo = ");
        sb.append(errorNaiyo);
        sb.append(", tourokuPtn = ");
        sb.append(tourokuPtn);
        sb.append(", keihoSibtCd = ");
        sb.append(keihoSibtCd);
        sb.append(", keihoSistCd = ");
        sb.append(keihoSistCd);
        sb.append(", remoteControlSetId = ");
        sb.append(remoteControlSetId);
        sb.append(", airConditioningRemoteControlSetId = ");
        sb.append(airConditioningRemoteControlSetId);
        sb.append(", errItemNm = ");
        sb.append(errItemNm);
        sb.append(", taiouJyoutai = ");
        sb.append(taiouJyoutai);
        sb.append(", kyoyuFlg = ");
        sb.append(kyoyuFlg);
        sb.append(", zerohouCd = ");
        sb.append(zerohouCd);
        sb.append(", zerohouSu = ");
        sb.append(zerohouSu);
        sb.append(", zerohouE = ");
        sb.append(zerohouE);
        sb.append(", renDenCd = ");
        sb.append(renDenCd);
        sb.append(", kaketukeReCd = ");
        sb.append(kaketukeReCd);
        sb.append(", kaketukeCd = ");
        sb.append(kaketukeCd);
        sb.append(", syuuriCd = ");
        sb.append(syuuriCd);
        sb.append(", eknsaCd = ");
        sb.append(eknsaCd);
        sb.append(", renEndCd = ");
        sb.append(renEndCd);
        sb.append(", renEndE = ");
        sb.append(renEndE);
        //CWK2-0070SI4 追加開始
        sb.append(", isEventFlg = ");
        sb.append(isEventFlg);
        //CWK2-0070SI4 追加終了
        //CWK2-0139SP 追加開始
        sb.append(", opcHyoujiFlg = ");
        sb.append(opcHyoujiFlg);
        //CWK2-0139SP 追加終了
        // CW22-0211SI 追加開始
        sb.append(", dialogMessageKind = ");
        sb.append(dialogMessageKind);
        // CW22-0211SI 追加終了

        return sb.toString();
    }
}

/*
 * $Log: SComSupportBasicEntryBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

package jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorysrch.eventhistorysrch;

import java.sql.Timestamp;
import java.util.List;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] イベント履歴検索設定機能用データBOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/04/05 CWK2-0066SI4 対応。
 *            2006/04/28 CWK2-0040SI4 対応。
 *            2006/06/09 CWK2-0153FC 対応。
 *            2007/01/11 v2_2-33 変更。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 柳 立川 初版
 * @author 2006/04/05 千葉 哲也 CWK2-0066SI4 バグ修正
 * @author 2006/05/10 千葉 哲也 CWK2-0040SI4 診断情報改修
 * @author 2006/06/09 山口 優 CWK2-0153FC 計測値表示バグ対応
 * @author 2007/01/11 松島 寿 v2_2-33 変更
 */
public class EventHistorySrchDataBO implements IBusinessObject {

    /**
     * イベント履歴大区分「警報」を表します。
     */
    public static final int L_CD_KEIHO = 1;

    /**
     * イベント履歴大区分「対応」を表します。
     */
    public static final int L_CD_TAIOU = 2;

    /**
     * イベント履歴大区分「連絡・情報配信」を表します。
     */
    public static final int L_CD_RENRAKU = 3;

    /**
     * イベント履歴大区分「遠隔制御」を表します。
     */
    public static final int L_CD_ENKAKU = 4;

    /**
     * イベント履歴大区分「操作」を表します。
     */
    public static final int L_CD_SOUSA = 5;

    /**
     * イベント履歴大区分「警報試験」を表します。
     */
    public static final int L_CD_KEIHOSIKEN = 6;

    /**
     * 警報に紐付くイベント履歴中区分「故障」を表します。
     */
    public static final int M_CD_TROUBLE = 1;

    /**
     * 警報に紐付くイベント履歴中区分「停電」を表します。
     */
    public static final int M_CD_TEIDEN = 2;

    /**
     * 警報に紐付くイベント履歴中区分「しきい値」を表します。
     */
    public static final int M_CD_SIKI = 3;

    /**
     * 警報に紐付くイベント履歴中区分「通信異常」を表します。
     */
    public static final int M_CD_COMMERR = 4;

    /**
     * 警報に紐付くイベント履歴中区分「診断情報」を表します。
     */
    public static final int M_CD_SINDAN = 5;

    /**
     * 警報に紐付くイベント履歴中区分「試験情報（警報履歴）」を表します。
     */
    public static final int M_CD_TESTRIREKI = 6;

    /**
     * 警報に紐付くイベント履歴中区分「試験情報（警報マスク履歴）」を表します。
     */
    public static final int M_CD_TESTMASK = 7;

    /**
     * 対応に紐付くイベント履歴中区分「対応基本情報」を表します。
     */
    public static final int M_CD_KIHON = 8;

    /**
     * 対応に紐付くイベント履歴中区分「対応履歴情報」を表します。
     */
    public static final int M_CD_RIREKI = 9;

    /**
     * 対応に紐付くイベント履歴中区分「アラーム通知」を表します。
     */
    public static final int M_CD_ALARM = 10;

    /**
     * 遠隔制御に紐付くイベント履歴中区分「一般設備制御」を表します。
     */
    public static final int M_CD_IPPAN = 11;

    /**
     * 遠隔制御に紐付くイベント履歴中区分「MACS整備制御」を表します。
     */
    public static final int M_CD_MACS = 12;

    /**
     * 操作に紐付くイベント履歴中区分「機能起動」を表します。
     */
    public static final int M_CD_KINOU = 13;

    /**
     * 操作に紐付くイベント履歴中区分「データ操作」を表します。
     */
    public static final int M_CD_DATA = 14;

    /**
     * 操作に紐付くイベント履歴中区分「警報確認」を表します。
     */
    public static final int M_CD_KAKUNIN = 15;

    // CWK2-0066SI4 修正開始
    /**
     * ソート区分｢0｣発生警報を表します。
     */
    public static final String S_KBN_HASSEI = "0";

    /**
     * ソート区分｢1｣復旧警報を表します。
     */
    public static final String S_KBN_FUKKYU = "1";

    /**
     * ソート区分｢2｣その他警報を表します。
     */
    public static final String S_KBN_SONOTA = "2";

    /**
     * ソート区分設定用警報ＩＤの規定値を表します。
     */
    public static final long S_KBN_KEIHO_ID = 0000000000000000;

    /**
     * ソート区分設定用対応基本ＩＤの規定値を表します。
     */
    public static final long S_KBN_TAIOU_ID = 0000000000000000;

    // CWK2-0040SI4 修正開始
    /**
     * ソート区分設定用診断グループ識別の規定値を表します。
     */
    public static final String S_KBN_SHINDAN_G = "000000000000";

    /**
     * ソート区分設定用監視装置ＩＤの規定値を表します。
     */
    public static final String S_KBN_SOTI_ID = "00000000000000000000000000000000";

    /**
     * ソート区分設定用子監視装置ＩＤの規定値を表します。
     */
    public static final String S_KBN_KOSOTI_ID = "00000000000000000000000000000000";
    // CWK2-0040SI4 修正終了

    /**
     * ソート区分の分類（警報履歴）を表します。
     */
    public static final int S_KBN_BRN_KEIHOR = 0;

    /**
     * ソート区分の分類（診断情報）を表します。
     */
    public static final int S_KBN_BRN_SINDAN = 1;

    /**
     * ソート区分の分類（警報マスク履歴）を表します。
     */
    public static final int S_KBN_BRN_MASK = 2;

    /**
     * ソート区分の分類（対応基本）を表します。
     */
    public static final int S_KBN_BRN_TAIOU = 3;

    /**
     * ソート区分の分類（対応履歴）を表します。
     */
    public static final int S_KBN_BRN_TAIOUR = 4;

    /**
     * ソート区分の分類（アラーム通知）を表します。
     */
    public static final int S_KBN_BRN_ALARM = 5;

    /**
     * ソート区分の分類（連絡・情報配信）を表します。
     */
    public static final int S_KBN_BRN_RENRAKU = 6;

    /**
     * ソート区分の分類（遠隔制御）を表します。
     */
    public static final int S_KBN_BRN_ENKAKU = 7;

    /**
     * ソート区分の分類（操作履歴）を表します。
     */
    public static final int S_KBN_BRN_SOUSA = 8;

    /**
     * ソート区分の分類（システム警報試験）を表します。
     */
    public static final int S_KBN_BRN_KEIHOSIKEN = 9;

    /**
     * 一覧パターン警報を表します。
     */
    public static final String LIST_PTN_ALARM = "ALARM";

    /**
     * 一覧パターン複合を表します。
     */
    public static final String LIST_PTN_MULTI = "MULTI";
    // CWK2-0066SI4 修正終了

    // v2_2-33 追加開始
    /**
     * 一覧パターン発生・復旧ペアを表します。
     */
    public static final String LIST_PTN_PAIR = "PAIR";
    // v2_2-33 追加終了

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EventHistorySrchDataBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 東西OPC識別CDです。
     */
    private int opsSbtCd = NullValueConstants.INT_NULL;

    /**
     * 対応基本IDです。
     */
    private long taiouId = NullValueConstants.LONG_NULL;

    /**
     * 対応履歴IDです。
     */
    private long taiouRid = NullValueConstants.LONG_NULL;

    /**
     * 連絡･情報配信履歴IDです。
     */
    private long renHaisnSId = NullValueConstants.LONG_NULL;

    /**
     * イベント発生日時です。
     */
    private Timestamp eventDt;

    /**
     * ブロック支店CDです。
     */
    private int sitenCd = NullValueConstants.INT_NULL;

    /**
     * ブロック支店名称です。
     */
    private String sitenNm;

    /**
     * 県域支店CDです。
     */
    private int eigyoCd = NullValueConstants.INT_NULL;

    /**
     * 県域支店名称です。
     */
    private String eigyoNm;

    /**
     * サービスセンタCDです。
     */
    private int scCd = NullValueConstants.INT_NULL;

    /**
     * サービスセンタ名称です。
     */
    private String scNm;

    /**
     * ビルIDです。
     */
    private String billId;

    /**
     * ビルランク名称です。
     */
    private String blrankNm;

    /**
     * ビルランクCDです。
     */
    private int blrankCd = NullValueConstants.INT_NULL;

    /**
     * ビル名称です。
     */
    private String billNm;

    /**
     * ビル読み仮名称です。
     */
    private String billKnm;

    /**
     * エンジン有無です。
     */
    private int engineFlg = NullValueConstants.INT_NULL;

    /**
     * 資産管理会社CD(ビル)です。
     */
    private int sisnkaiBiCd = NullValueConstants.INT_NULL;

    /**
     * ビル資産管理会社です。
     */
    private String sisnkaiNmBil;

    /**
     * 設置フロアCDです。
     */
    private int floorCd = NullValueConstants.INT_NULL;

    /**
     * 設置フロア名称です。
     */
    private String floorNm;

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * 監視装置名称(共有)です。
     */
    private String sotNm1;

    /**
     * 監視装置名称(個別)です。
     */
    private String sotNm2;

    /**
     * 号器です。
     */
    private int goki = NullValueConstants.INT_NULL;

    /**
     * 資産管理会社CD(装置)です。
     */
    private int sisnkaiSoCd = NullValueConstants.INT_NULL;

    /**
     * 設備資産管理会社です。
     */
    private String sisnkaiNmSet;

    /**
     * 資産管理事業所CDです。
     */
    private int sisnjgshCd = NullValueConstants.INT_NULL;

    /**
     * 資産管理事業所名称です。
     */
    private String sisnjgshNm;

    /**
     * ユニット数です。
     */
    private int unitSu = NullValueConstants.INT_NULL;

    /**
     * ユニット数取得日時です。
     */
    private Timestamp unitSyuMdt;

    /**
     * 装置群CDです。
     */
    private int sotignCd = NullValueConstants.INT_NULL;

    /**
     * 装置群名称です。
     */
    private String sotignNm;

    /**
     * 装置種別群CDです。
     */
    private int sotisbtCd = NullValueConstants.INT_NULL;

    /**
     * 装置種別群名称です。
     */
    private String sotisbtNm;

    // CWK2-0153FC 追加開始
    /**
     * 設備Ｉ／Ｆ種別です。
     */
    private int sotiIfCd = NullValueConstants.INT_NULL;
    // CWK2-0153FC 追加終了

    /**
     * 警報種別CDです。
     */
    private int keihousbtCd = NullValueConstants.INT_NULL;

    /**
     * 警報種別名称です。
     */
    private String keihousbtNm;

    /**
     * 警報内容CDです。
     */
    private int keihouCd = NullValueConstants.INT_NULL;

    /**
     * 警報内容名称です。
     */
    private String keihouNm;

    /**
     * 対応分類CDです。
     */
    private int taioubunruiCd = NullValueConstants.INT_NULL;

    /**
     * 対応分類名称です。
     */
    private String taioubunruiNm;

    /**
     * 発生･復旧フラグです。
     */
    private int heHuFlg = NullValueConstants.INT_NULL;

    /**
     * 発生・復旧区分です。
     */
    private String heHuKbn;

    /**
     * 監視端末種別CDです。
     */
    private int ktermSbt = NullValueConstants.INT_NULL;

    /**
     * 監視端末種別名称です。
     */
    private String ktermSbtNm;

    /**
     * IPアドレスです。
     */
    private String ipAddress;

    /**
     * 会社です。
     */
    private String kaisyaNm;

    /**
     * 部署です。
     */
    private String busyoNm;

    /**
     * 担当者です。
     */
    private String tantosyaNm;

    /**
     * イベント内容です。
     */
    private String eventNaiyo;

    /**
     * イベント履歴大区分CDです。
     */
    private int eventLCd = NullValueConstants.INT_NULL;

    /**
     * イベント履歴中区分CDです。
     */
    private int eventMCd = NullValueConstants.INT_NULL;

    /**
     * イベント履歴小区分CDです。
     */
    private int eventSCd = NullValueConstants.INT_NULL;

    /**
     * イベント種別CDです。
     */
    private int eventSbt = NullValueConstants.INT_NULL;

    /**
     * 対応番号です。
     */
    private String taiouNo;

    /**
     * 対応状態名称です。
     */
    private String taiouJyoutaiNm;

    /**
     * SC引継ぎフラグです。
     */
    private int scHikitugiFlg = NullValueConstants.INT_NULL;

    /**
     * 対応優先名称です。
     */
    private String taiouYusenNm;

    /**
     * 情報区分名称です。
     */
    private String johokbnNm;

    /**
     * 情報種別名称です。
     */
    private String johosbtNm;

    /**
     * 発生日時です。
     */
    private Timestamp hatuDt;

    /**
     * 復旧日時です。
     */
    private Timestamp hukuDt;

    /**
     * 0報･終報連絡必要数です。
     */
    private int zerohouSu = NullValueConstants.INT_NULL;

    /**
     * 0報連絡終了数です。
     */
    private int zerohouE = NullValueConstants.INT_NULL;

    /**
     * 0報連絡状態名称です。
     */
    private String zerohouNm;

    /**
     * 電力会社連絡状態名称です。
     */
    private String renDenNm;

    /**
     * 駆付要請状態CDです。
     */
    private int kaketukeReCd = NullValueConstants.INT_NULL;

    /**
     * 駆付要請状態名称です。
     */
    private String kaketukeReNm;

    /**
     * 修理措置状態名称です。
     */
    private String syuuriNm;

    /**
     * 終報連絡終了数です。
     */
    private int renEndE = NullValueConstants.INT_NULL;

    /**
     * 終報連絡状態名称です。
     */
    private String renEndNm;

    /**
     * 最終検査状態名称です。
     */
    private String eknsaNm;

    /**
     * 記事(400)です。
     */
    private String kiji400;

    /**
     * 停電原因です。
     */
    private String tidenGein;

    /**
     * 集計区分です。
     */
    private String syukeiKbn;

    /**
     * 情報公開フラグです。
     */
    private int johosbtFlg = NullValueConstants.INT_NULL;

    /**
     * 故障カード有無フラグです。
     */
    private int tcardUmFlg = NullValueConstants.INT_NULL;

    /**
     * カード番号です。
     */
    private String cardNo;

    /**
     * 対応発行日時です。
     */
    private Timestamp taiouHakkouMdt;

    /**
     * 会社名(対応発行)です。
     */
    private String taiouHakkouKnm;

    /**
     * 部署名(対応発行)です。
     */
    private String taiouHakkouBnm;

    /**
     * 担当者(対応発行)です。
     */
    private String taiouHakkouNm;

    /**
     * 対応完了日時です。
     */
    private Timestamp taiouKanMdt;

    /**
     * 会社名(対応完了)です。
     */
    private String taiouEndKnm;

    /**
     * 部署名(対応完了)です。
     */
    private String taiouEndBnm;

    /**
     * 担当者(対応完了)です。
     */
    private String taiouEndNm;

    /**
     * 対応区分名称です。
     */
    private String taiouKbnNm;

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
     * 連絡方向です。
     */
    private int renrakuDom = NullValueConstants.INT_NULL;

    /**
     * 自社名称です。
     */
    private String jisya;

    /**
     * 自部門名称です。
     */
    private String jibmn;

    /**
     * 対応者名称です。
     */
    private String taiouNm;

    /**
     * 対応内容です。
     */
    private String taiouNaiyo;

    /**
     * 送信手段CDです。
     */
    private int soshinCd = NullValueConstants.INT_NULL;

    /**
     * 相手先連絡番号です。
     */
    private String audiTel;

    /**
     * 連絡結果です。
     */
    private int renrakuKeka = NullValueConstants.INT_NULL;

    /**
     * 連絡結果名称です。
     */
    private String renrakuKekaNm;

    /**
     * 連絡送信ＣＤです。
     */
    private int renrakuSCd = NullValueConstants.INT_NULL;

    /**
     * 連絡送信名称です。
     */
    private String renrakuSNm;

    /**
     * NG要因です。
     */
    private String ngYouin;

    /**
     * NG要因名称です。
     */
    private String ngYouinNm;

    /**
     * メール受領確認日時です。
     */
    private Timestamp audiJryoDt;

    /**
     * 警報計測値グループIDです。
     */
    private long keisokuGid = NullValueConstants.LONG_NULL;

    /**
     * 診断グループ識別です。
     */
    private String shindanG;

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
     * 新設中試験モードフラグです。
     */
    private int sinsetuFlg = NullValueConstants.INT_NULL;

    /**
     * 警報マスクフラグです。
     */
    private int keihoMskFlg = NullValueConstants.INT_NULL;

    /**
     * 警報マスク中フラグです。
     */
    private int keihoMskcFlg = NullValueConstants.INT_NULL;

    /**
     * 停電マスクフラグです。
     */
    private int tidenmskFlg = NullValueConstants.INT_NULL;

    /**
     * 停電マスク中フラグです。
     */
    private int tidenmskcFlg = NullValueConstants.INT_NULL;

    /**
     * 通信異常マスク中フラグです。
     */
    private int tushincFlg = NullValueConstants.INT_NULL;

    /**
     * 放電マスク中フラグです。
     */
    private int houdenFlg = NullValueConstants.INT_NULL;

    /**
     * B系マスク中フラグです。
     */
    private int bkeiFlg = NullValueConstants.INT_NULL;

    /**
     * 連絡･情報配信識別CDです。
     */
    private int renHaisnSbt = NullValueConstants.INT_NULL;

    /**
     * 連絡先(TEL･FAX･メール)です。
     */
    private String renrakuTfm;

    /**
     * 連絡先会社名称です。
     */
    private String renrakuCompNm;

    /**
     * 連絡先部署名称です。
     */
    private String renrakuBumnNm;

    /**
     * 連絡先相手名称です。
     */
    private String renrakuAiteNm;

    /**
     * 対応元会社名称です。
     */
    private String taiouCompNm;

    /**
     * 対応元部署名称です。
     */
    private String taiouBumnNm;

    /**
     * 連絡内容です。
     */
    private String renrakuNaiyo;

    /**
     * 自動/手動区分CDです。
     */
    private int autoKbnCd = NullValueConstants.INT_NULL;

    /**
     * 遠隔制御項目です。
     */
    private String seigyokomoku;

    /**
     * 制御区分です。
     */
    private int contlKbn = NullValueConstants.INT_NULL;

    /**
     * 制御･リレー番号です。
     */
    private int seigyoRelayNo = NullValueConstants.INT_NULL;

    /**
     * メッセージ内容です。
     */
    private String messageNyu;

    /**
     * 設定不可情報CDです。
     */
    private String steHukaCd;

    /**
     * 制御不可情報名称です。
     */
    private String seigyofukainfoNm;

    /**
     * 時計情報です。
     */
    private Timestamp time;

    /**
     * デバイス識別フラグです。
     */
    private int divSbtFlg = NullValueConstants.INT_NULL;

    /**
     * デバイス名称です。
     */
    private String divNm;

    /**
     * ゾーン番号です。
     */
    private String zoneNo;

    /**
     * MACS空調ユニット番号です。
     */
    private String unitNo;

    /**
     * 制御番号です。
     */
    private int seigyoNo = NullValueConstants.INT_NULL;

    /**
     * 吸込み温度設定値(制御実施前)です。
     */
    private String ondoMaeS;

    /**
     * 吹出し温度設定値(制御実施前)です。
     */
    private String ondoMaeH;

    /**
     * 室内温度(制御実施前)です。
     */
    private String situOndoMae;

    /**
     * 運転モードCDです。
     */
    private int untnCd = NullValueConstants.INT_NULL;

    /**
     * 温度設定値です。
     */
    private String ondoSet;

    /**
     * 温度設定値(制御後)です。
     */
    private String ondoSetAfter;

    /**
     * 状態種別フラグです。
     */
    private int jyotaisbtFlg = NullValueConstants.INT_NULL;

    /**
     * 試験要求開始日時です。
     */
    private Timestamp sikenYokyuDt;

    /**
     * 試験終了(タイムアウト)日時です。
     */
    private Timestamp sikenEndDt;

    /**
     * 試験結果(M系)CDです。
     */
    private int sikenkmCd = NullValueConstants.INT_NULL;

    /**
     * 試験結果(B系)CDです。
     */
    private int sikenkbCd = NullValueConstants.INT_NULL;

    /**
     * 発生中警報SMJ(M系)有無フラグです。
     */
    private int keihoSmjmFlg = NullValueConstants.INT_NULL;

    /**
     * 発生中警報MJ(M系)有無フラグです。
     */
    private int keihoMjmFlg = NullValueConstants.INT_NULL;

    /**
     * 発生中警報停電(M系)有無フラグです。
     */
    private int keihoTeimFlg = NullValueConstants.INT_NULL;

    /**
     * 発生中警報MN(M系)有無フラグです。
     */
    private int keihoMnmFlg = NullValueConstants.INT_NULL;

    /**
     * 発生中警報MJ(B系)有無フラグです。
     */
    private int keihoMjbFlg = NullValueConstants.INT_NULL;

    /**
     * 発生中警報MN(B系)有無フラグです。
     */
    private int keihoMnbFlg = NullValueConstants.INT_NULL;

    /**
     * M系･SIRU識別フラグです。
     */
    private int mbFlg = NullValueConstants.INT_NULL;

    /**
     * 対応装置名称です。
     */
    private String taiouSotNm;

    /**
     * 警報日時識別です。
     */
    private int keihodtSbt = NullValueConstants.INT_NULL;

    /**
     * 関連ファイルリストです。
     */
    private List relatedFileList = null;

    /**
     * 診断情報リストです。
     */
    private List sinDanInfoList = null;

    /**
     * 警報確認リストです。
     */
    private List alarmConfirmInfoList = null;

    /**
     * 故障カード番号リストです。
     */
    private List tcardUmList = null;

    /**
     * 計測情報リストです。
     */
    private List measValInfoList = null;

    /**
     * 連絡先区分CDです。
     */
    private int renrakuKbn = NullValueConstants.INT_NULL;

    /**
     * イベント大区分名称です。
     */
    private String eventLNm;

    /**
     * イベント中区分名称です。
     */
    private String eventMNm;

    /**
     * イベント小区分名称です。
     */
    private String eventSNm;

    /**
     * 情報種別CDです。
     */
    private int johosbtCd = NullValueConstants.INT_NULL;

    /**
     * 情報区分CDです。
     */
    private int johokbnCd = NullValueConstants.INT_NULL;

    /**
     * 警報識別CDです。
     */
    private int keihoSibtCd = NullValueConstants.INT_NULL;

    /**
     * 警報識別詳細CDです。
     */
    private int keihoSistCd = NullValueConstants.INT_NULL;

    /**
     * 対応区分CDです。
     */
    private int taiouKbn = NullValueConstants.INT_NULL;

    /**
     * 復旧警報IDです。
     */
    private long recvId = NullValueConstants.LONG_NULL;

    /**
     * 警報IDです。
     */
    private long keihoId = NullValueConstants.LONG_NULL;

    /**
     * 共有フラグです。
     */
    private int kyoyuFlg = NullValueConstants.INT_NULL;

    /**
     * 状態区分CDです。
     */
    private int jyotaiKbnCd = NullValueConstants.INT_NULL;

    /**
     * 確認決定日時です。
     */
    private Timestamp yokukaiMdt;

    /**
     * エラーＣＤです。
     */
    private String errorCd;

    /**
     * 試験状態です。
     */
    private String sknjis;

   /**
     * 試験結果(M系)です。
     */
    private String sikenkm;

    /**
     * 試験結果(B系)です。
     */
    private String sikenkb;

    /**
     * 警報日時識別(発生)です。
     */
    private int keihodtHaSbt = NullValueConstants.INT_NULL;

    /**
     * 警報日時識別(復旧)です。
     */
    private int keihodtFuSbt = NullValueConstants.INT_NULL;

    /**
     * 駆付状態名称です。
     */
    private String kaketukeNm;

    /**
     * 資産管理会社名称(混在)です。
     */
    private String sisnkaiTaNm;

    /**
     * ビル名称(混在)です。
     */
    private String billTaNm;

    /**
     * 警報のパターンです。
     */
    private int alarmPattern = NullValueConstants.INT_NULL;

    // CWK2-0040SI4 修正開始
//    /**
//     * 診断情報１です。
//     */
//    private String sindan1;

    /**
     * 診断情報２です。
     */
    private List sindan2;

    /**
     * エラーコードリストです。
     */
    private List errorCdList;

    /**
     * エラーメッセージリストです。
     */
    private List messageNyuList;
    // CWK2-0040SI4 修正終了

    /**
     * 連絡・情報配信識別名称です。
     */
    private String renHaisnSbtNm;

    /**
     * 送信手段名称です。
     */
    private String soshinNm;

    /**
     * 自動/手動区分名称です。
     */
    private String autoKbnNm;

    /**
     * ブロック支店履歴ＩＤです。
     */
    private long sitenRid = NullValueConstants.LONG_NULL;

    /**
     * 県域支店履歴ＩＤです。
     */
    private long eigyoRid = NullValueConstants.LONG_NULL;

    /**
     * サービスセンタ履歴ＩＤです。
     */
    private long scRid = NullValueConstants.LONG_NULL;

    /**
     * ビル履歴ＩＤです。
     */
    private long billRid = NullValueConstants.LONG_NULL;

    /**
     * 監視装置履歴ＩＤです。
     */
    private long sotiRid = NullValueConstants.LONG_NULL;

    /**
     * 資産管理会社履歴ＩＤ（ビル）です。
     */
    private long sisnkaiBkRid = NullValueConstants.LONG_NULL;

    /**
     * 資産管理会社履歴ＩＤ（装置）です。
     */
    private long sisnkaiSoRid = NullValueConstants.LONG_NULL;

    /**
     * 資産管理事業所履歴ＩＤです。
     */
    private long sisnjgshRid = NullValueConstants.LONG_NULL;

    /**
     * 対応装置種別ＣＤです。
     */
    private int taiouSotiSbtCd = NullValueConstants.INT_NULL;

    /**
     * 警報マスク履歴のフラグです。
     */
    private boolean keihoMskrFlg = false;

    /**
     * 設置フロア名称（混在）です。
     */
    private String floorTaNm;

    // CWK2-0066SI4 修正開始
    /**
     * 出力用のソートキーです。
     */
    private String sortKey;
    // CWK2-0066SI4 修正終了

    // CWK2-0040SI4 修正開始
    /**
     * 子監視装置ＩＤです。
     */
    private String koSotiId;

    /**
     * 子監視装置名称（共有）です。
     */
    private String koSotiNm1;

    /**
     * 子監視装置名称（個別）です。
     */
    private String koSotiNm2;

    /**
     * 子監視装置号器です。
     */
    private int koGoki = NullValueConstants.INT_NULL;

    /**
     * 子装置郡名称です。
     */
    private String koSotignNm;

    /**
     * 子装置種別郡名称です。
     */
    private String koSotisbtNm;
    // CWK2-0040SI4 修正終了

    // v2_2-33 追加開始
    /**
     * 警報ＩＤ（復旧）です。
     */
    private long keihoIdRecv = NullValueConstants.LONG_NULL;

    /**
     * ユニット数（復旧）です。
     */
    private int unitSuRecv = NullValueConstants.INT_NULL;

    /**
     * 発生・復旧フラグ（復旧）です。
     */
    private int heHuFlgRecv = NullValueConstants.INT_NULL;

    /**
     * 新設中試験モードフラグ（復旧）です。
     */
    private int sinsetuFlgRecv = NullValueConstants.INT_NULL;

    /**
     * 停電マスクフラグ（復旧）です。
     */
    private int tidenmskFlgRecv = NullValueConstants.INT_NULL;

    /**
     * 停電マスク中フラグ（復旧）です。
     */
    private int tidenmskcFlgRecv = NullValueConstants.INT_NULL;

    /**
     * 警報マスクフラグ（復旧）です。
     */
    private int keihoMskFlgRecv = NullValueConstants.INT_NULL;

    /**
     * 警報マスク中フラグ（復旧）です。
     */
    private int keihoMskcFlgRecv = NullValueConstants.INT_NULL;

    /**
     * Ｂ系マスク中フラグ（復旧）です。
     */
    private int bkeiFlgRecv = NullValueConstants.INT_NULL;

    /**
     * ＲＥ試験中フラグ（復旧）です。
     */
    private int resikenFlgRecv = NullValueConstants.INT_NULL;

    /**
     * 装置試験中フラグ（復旧）です。
     */
    private int sikenFlgRecv = NullValueConstants.INT_NULL;

    /**
     * 遠隔試験中フラグ（復旧）です。
     */
    private int ensikenFlgRecv = NullValueConstants.INT_NULL;

    /**
     * 通信異常マスク中フラグ（復旧）です。
     */
    private int tushincFlgRecv = NullValueConstants.INT_NULL;

    /**
     * 放電マスク中フラグ（復旧）です。
     */
    private int houdenFlgRecv = NullValueConstants.INT_NULL;

    /**
     * 診断グループ識別（復旧）です。
     */
    private String shindanGRecv = null;

    /**
     * 警報計測値グループＩＤ（復旧）です。
     */
    private long keisokuGidRecv = NullValueConstants.LONG_NULL;
    // v2_2-33 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EventHistorySrchDataBO() {
        super();
    }

    /**
     * <p>[概 要] 東西OPC識別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西OPC識別CD
     */
    public int getOpsSbtCd() {
        return opsSbtCd;
    }

    /**
     * <p>[概 要] 東西OPC識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpsSbtCd 東西OPC識別CD
     */
    public void setOpsSbtCd(int newOpsSbtCd) {
        this.opsSbtCd = newOpsSbtCd;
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
     * <p>[概 要] イベント発生日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return イベント発生日時
     */
    public Timestamp getEventDt() {
        return eventDt;
    }

    /**
     * <p>[概 要] イベント発生日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEventDt イベント発生日時
     */
    public void setEventDt(Timestamp newEventDt) {
        eventDt = newEventDt;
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
        billNm = newBillNm;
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
     * <p>[概 要] 資産管理会社CD(ビル)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社CD(ビル)
     */
    public int getSisnkaiBiCd() {
        return sisnkaiBiCd;
    }

    /**
     * <p>[概 要] 資産管理会社CD(ビル)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiBiCd 資産管理会社CD(ビル)
     */
    public void setSisnkaiBiCd(int newSisnkaiBiCd) {
        sisnkaiBiCd = newSisnkaiBiCd;
    }

    /**
     * <p>[概 要] ビル資産管理会社を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル資産管理会社
     */
    public String getSisnkaiNmBil() {
        return sisnkaiNmBil;
    }

    /**
     * <p>[概 要] ビル資産管理会社を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiNmBil ビル資産管理会社
     */
    public void setSisnkaiNmBil(String newSisnkaiNmBil) {
        sisnkaiNmBil = newSisnkaiNmBil;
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
        floorNm = newFloorNm;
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
     * <p>[概 要] 監視装置名称(共有)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置名称(共有)
     */
    public String getSotNm1() {
        return sotNm1;
    }

    /**
     * <p>[概 要] 監視装置名称(共有)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotNm1 監視装置名称(共有)
     */
    public void setSotNm1(String newSotNm1) {
        sotNm1 = newSotNm1;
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
     * <p>[概 要] 資産管理会社CD(装置)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社CD(装置)
     */
    public int getSisnkaiSoCd() {
        return sisnkaiSoCd;
    }

    /**
     * <p>[概 要] 資産管理会社CD(装置)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiSoCd 資産管理会社CD(装置)
     */
    public void setSisnkaiSoCd(int newSisnkaiSoCd) {
        sisnkaiSoCd = newSisnkaiSoCd;
    }

    /**
     * <p>[概 要] 設備資産管理会社を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備資産管理会社
     */
    public String getSisnkaiNmSet() {
        return sisnkaiNmSet;
    }

    /**
     * <p>[概 要] 設備資産管理会社を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiNmSet 設備資産管理会社
     */
    public void setSisnkaiNmSet(String newSisnkaiNmSet) {
        sisnkaiNmSet = newSisnkaiNmSet;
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
     * <p>[概 要] ユニット数取得日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユニット数取得日時
     */
    public Timestamp getUnitSyuMdt() {
        return unitSyuMdt;
    }

    /**
     * <p>[概 要] ユニット数取得日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUnitSyuMdt ユニット数取得日時
     */
    public void setUnitSyuMdt(Timestamp newUnitSyuMdt) {
        unitSyuMdt = newUnitSyuMdt;
    }

    /**
     * <p>[概 要] 装置群CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置群CD
     */
    public int getSotignCd() {
        return sotignCd;
    }

    /**
     * <p>[概 要] 装置群CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotignCd 装置群CD
     */
    public void setSotignCd(int newSotignCd) {
        sotignCd = newSotignCd;
    }

    /**
     * <p>[概 要] 装置群名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置群名称
     */
    public String getSotignNm() {
        return sotignNm;
    }

    /**
     * <p>[概 要] 装置群名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotignNm 装置群名称
     */
    public void setSotignNm(String newSotignNm) {
        sotignNm = newSotignNm;
    }

    /**
     * <p>[概 要] 装置種別群CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置種別群CD
     */
    public int getSotisbtCd() {
        return sotisbtCd;
    }

    /**
     * <p>[概 要] 装置種別群CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotisbtCd 装置種別群CD
     */
    public void setSotisbtCd(int newSotisbtCd) {
        sotisbtCd = newSotisbtCd;
    }

    /**
     * <p>[概 要] 装置種別群名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置種別群名称
     */
    public String getSotisbtNm() {
        return sotisbtNm;
    }

    /**
     * <p>[概 要] 装置種別群名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotisbtNm 装置種別群名称
     */
    public void setSotisbtNm(String newSotisbtNm) {
        sotisbtNm = newSotisbtNm;
    }

    /**
     * <p>[概 要] 設備Ｉ／Ｆ種別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備Ｉ／Ｆ種別
     */
    public int getSotiIfCd() {
        return sotiIfCd;
    }

    /**
     * <p>[概 要] 設備Ｉ／Ｆ種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiIfCd 設備Ｉ／Ｆ種別
     */
    public void setSotiIfCd(int newSotiIfCd) {
        sotiIfCd = newSotiIfCd;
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
     * <p>[概 要] 警報内容名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容名称
     */
    public String getKeihouNm() {
        return keihouNm;
    }

    /**
     * <p>[概 要] 警報内容名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouNm 警報内容名称
     */
    public void setKeihouNm(String newKeihouNm) {
        keihouNm = newKeihouNm;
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
     * <p>[概 要] 発生・復旧区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生・復旧区分
     */
    public String getHeHuKbn() {
        return heHuKbn;
    }

    /**
     * <p>[概 要] 発生・復旧区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHeHuKbn 発生・復旧区分
     */
    public void setHeHuKbn(String newHeHuKbn) {
        heHuKbn = newHeHuKbn;
    }

    /**
     * <p>[概 要] 監視端末種別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視端末種別CD
     */
    public int getKtermSbt() {
        return ktermSbt;
    }

    /**
     * <p>[概 要] 監視端末種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKtermSbt 監視端末種別CD
     */
    public void setKtermSbt(int newKtermSbt) {
        ktermSbt = newKtermSbt;
    }

    /**
     * <p>[概 要] 監視端末種別名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視端末種別名称
     */
    public String getKtermSbtNm() {
        return ktermSbtNm;
    }

    /**
     * <p>[概 要] 監視端末種別名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKtermSbtNm 監視端末種別名称
     */
    public void setKtermSbtNm(String newKtermSbtNm) {
        ktermSbtNm = newKtermSbtNm;
    }

    /**
     * <p>[概 要] IPアドレスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return IPアドレス
     */
    public String getIpAddress() {
        return ipAddress;
    }

    /**
     * <p>[概 要] IPアドレスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newIpAddress IPアドレス
     */
    public void setIpAddress(String newIpAddress) {
        ipAddress = newIpAddress;
    }

    /**
     * <p>[概 要] 会社を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 会社
     */
    public String getKaisyaNm() {
        return kaisyaNm;
    }

    /**
     * <p>[概 要] 会社を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKaisyaNm 会社
     */
    public void setKaisyaNm(String newKaisyaNm) {
        kaisyaNm = newKaisyaNm;
    }

    /**
     * <p>[概 要] 部署を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 部署
     */
    public String getBusyoNm() {
        return busyoNm;
    }

    /**
     * <p>[概 要] 部署を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBusyoNm 部署
     */
    public void setBusyoNm(String newBusyoNm) {
        busyoNm = newBusyoNm;
    }

    /**
     * <p>[概 要] 担当者を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 担当者
     */
    public String getTantosyaNm() {
        return tantosyaNm;
    }

    /**
     * <p>[概 要] 担当者を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTantosyaNm 担当者
     */
    public void setTantosyaNm(String newTantosyaNm) {
        tantosyaNm = newTantosyaNm;
    }

    /**
     * <p>[概 要] イベント内容を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return イベント内容
     */
    public String getEventNaiyo() {
        return eventNaiyo;
    }

    /**
     * <p>[概 要] イベント内容を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEventNaiyo イベント内容
     */
    public void setEventNaiyo(String newEventNaiyo) {
        eventNaiyo = newEventNaiyo;
    }

    /**
     * <p>[概 要] イベント履歴大区分CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return イベント履歴大区分CD
     */
    public int getEventLCd() {
        return eventLCd;
    }

    /**
     * <p>[概 要] イベント履歴大区分CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEventLCd イベント履歴大区分CD
     */
    public void setEventLCd(int newEventLCd) {
        eventLCd = newEventLCd;
    }

    /**
     * <p>[概 要] イベント履歴中区分CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return イベント履歴中区分CD
     */
    public int getEventMCd() {
        return eventMCd;
    }

    /**
     * <p>[概 要] イベント履歴中区分CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEventMCd イベント履歴中区分CD
     */
    public void setEventMCd(int newEventMCd) {
        eventMCd = newEventMCd;
    }

    /**
     * <p>[概 要] イベント履歴小区分CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return イベント履歴小区分CD
     */
    public int getEventSCd() {
        return eventSCd;
    }

    /**
     * <p>[概 要] イベント履歴小区分CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEventSCd イベント履歴小区分CD
     */
    public void setEventSCd(int newEventSCd) {
        eventSCd = newEventSCd;
    }

    /**
     * <p>[概 要] イベント種別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return イベント種別CD
     */
    public int getEventSbt() {
        return eventSbt;
    }

    /**
     * <p>[概 要] イベント種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEventSbt イベント種別CD
     */
    public void setEventSbt(int newEventSbt) {
        eventSbt = newEventSbt;
    }

    /**
     * <p>[概 要] 対応番号を返します。</p>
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
     * <p>[概 要] 対応状態名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応状態名称
     */
    public String getTaiouJyoutaiNm() {
        return taiouJyoutaiNm;
    }

    /**
     * <p>[概 要] 対応状態名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouJyoutaiNm 対応状態名称
     */
    public void setTaiouJyoutaiNm(String newTaiouJyoutaiNm) {
        taiouJyoutaiNm = newTaiouJyoutaiNm;
    }

    /**
     * <p>[概 要] SC引継ぎフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return SC引継ぎフラグ
     */
    public int getScHikitugiFlg() {
        return scHikitugiFlg;
    }

    /**
     * <p>[概 要] SC引継ぎフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScHikitugiFlg SC引継ぎフラグ
     */
    public void setScHikitugiFlg(int newScHikitugiFlg) {
        scHikitugiFlg = newScHikitugiFlg;
    }

    /**
     * <p>[概 要] 対応優先名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応優先名称
     */
    public String getTaiouYusenNm() {
        return taiouYusenNm;
    }

    /**
     * <p>[概 要] 対応優先名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouYusenNm 対応優先名称
     */
    public void setTaiouYusenNm(String newTaiouYusenNm) {
        taiouYusenNm = newTaiouYusenNm;
    }

    /**
     * <p>[概 要] 情報区分名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報区分名称
     */
    public String getJohokbnNm() {
        return johokbnNm;
    }

    /**
     * <p>[概 要] 情報区分名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newJohokbnNm 情報区分名称
     */
    public void setJohokbnNm(String newJohokbnNm) {
        johokbnNm = newJohokbnNm;
    }

    /**
     * <p>[概 要] 情報種別名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報種別名称
     */
    public String getJohosbtNm() {
        return johosbtNm;
    }

    /**
     * <p>[概 要] 情報種別名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newJohosbtNm 情報種別名称
     */
    public void setJohosbtNm(String newJohosbtNm) {
        johosbtNm = newJohosbtNm;
    }

    /**
     * <p>[概 要] 発生日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生日時
     */
    public Timestamp getHatuDt() {
        return hatuDt;
    }

    /**
     * <p>[概 要] 発生日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHatuDt 発生日時
     */
    public void setHatuDt(Timestamp newHatuDt) {
        hatuDt = newHatuDt;
    }

    /**
     * <p>[概 要] 復旧日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 復旧日時
     */
    public Timestamp getHukuDt() {
        return hukuDt;
    }

    /**
     * <p>[概 要] 復旧日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHukuDt 復旧日時
     */
    public void setHukuDt(Timestamp newHukuDt) {
        hukuDt = newHukuDt;
    }

    /**
     * <p>[概 要] 0報･終報連絡必要数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 0報･終報連絡必要数
     */
    public int getZerohouSu() {
        return zerohouSu;
    }

    /**
     * <p>[概 要] 0報･終報連絡必要数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newZerohouSu 0報･終報連絡必要数
     */
    public void setZerohouSu(int newZerohouSu) {
        zerohouSu = newZerohouSu;
    }

    /**
     * <p>[概 要] 0報連絡終了数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 0報連絡終了数
     */
    public int getZerohouE() {
        return zerohouE;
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
     * <p>[概 要] 0報連絡状態名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 0報連絡状態名称
     */
    public String getZerohouNm() {
        return zerohouNm;
    }

    /**
     * <p>[概 要] 0報連絡状態名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newZerohouNm 0報連絡状態名称
     */
    public void setZerohouNm(String newZerohouNm) {
        zerohouNm = newZerohouNm;
    }

    /**
     * <p>[概 要] 電力会社連絡状態名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電力会社連絡状態名称
     */
    public String getRenDenNm() {
        return renDenNm;
    }

    /**
     * <p>[概 要] 電力会社連絡状態名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenDenNm 電力会社連絡状態名称
     */
    public void setRenDenNm(String newRenDenNm) {
        renDenNm = newRenDenNm;
    }

    /**
     * <p>[概 要] 駆付要請状態CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 駆付要請状態CD
     */
    public int getKaketukeReCd() {
        return kaketukeReCd;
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
     * <p>[概 要] 駆付要請状態名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 駆付要請状態名称
     */
    public String getKaketukeReNm() {
        return kaketukeReNm;
    }

    /**
     * <p>[概 要] 駆付要請状態名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKaketukeReNm 駆付要請状態名称
     */
    public void setKaketukeReNm(String newKaketukeReNm) {
        kaketukeReNm = newKaketukeReNm;
    }

    /**
     * <p>[概 要] 修理措置状態名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 修理措置状態名称
     */
    public String getSyuuriNm() {
        return syuuriNm;
    }

    /**
     * <p>[概 要] 修理措置状態名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSyuuriNm 修理措置状態名称
     */
    public void setSyuuriNm(String newSyuuriNm) {
        syuuriNm = newSyuuriNm;
    }

    /**
     * <p>[概 要] 終報連絡終了数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 終報連絡終了数
     */
    public int getRenEndE() {
        return renEndE;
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
     * <p>[概 要] 終報連絡状態名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 終報連絡状態名称
     */
    public String getRenEndNm() {
        return renEndNm;
    }

    /**
     * <p>[概 要] 終報連絡状態名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenEndNm 終報連絡状態名称
     */
    public void setRenEndNm(String newRenEndNm) {
        renEndNm = newRenEndNm;
    }

    /**
     * <p>[概 要] 最終検査状態名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最終検査状態名称
     */
    public String getEknsaNm() {
        return eknsaNm;
    }

    /**
     * <p>[概 要] 最終検査状態名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEknsaNm 最終検査状態名称
     */
    public void setEknsaNm(String newEknsaNm) {
        eknsaNm = newEknsaNm;
    }

    /**
     * <p>[概 要] 記事(400)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 記事(400)
     */
    public String getKiji400() {
        return kiji400;
    }

    /**
     * <p>[概 要] 記事(400)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKiji400 記事(400)
     */
    public void setKiji400(String newKiji400) {
        kiji400 = newKiji400;
    }

    /**
     * <p>[概 要] 停電原因を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電原因
     */
    public String getTidenGein() {
        return tidenGein;
    }

    /**
     * <p>[概 要] 停電原因を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTidenGein 停電原因
     */
    public void setTidenGein(String newTidenGein) {
        tidenGein = newTidenGein;
    }

    /**
     * <p>[概 要] 集計区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 集計区分
     */
    public String getSyukeiKbn() {
        return syukeiKbn;
    }

    /**
     * <p>[概 要] 集計区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSyukeiKbn 集計区分
     */
    public void setSyukeiKbn(String newSyukeiKbn) {
        syukeiKbn = newSyukeiKbn;
    }

    /**
     * <p>[概 要] 情報公開フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報公開フラグ
     */
    public int getJohosbtFlg() {
        return johosbtFlg;
    }

    /**
     * <p>[概 要] 情報公開フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newJohosbtFlg 情報公開フラグ
     */
    public void setJohosbtFlg(int newJohosbtFlg) {
        johosbtFlg = newJohosbtFlg;
    }

    /**
     * <p>[概 要] 故障カード有無フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 故障カード有無フラグ
     */
    public int getTcardUmFlg() {
        return tcardUmFlg;
    }

    /**
     * <p>[概 要] 故障カード有無フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTcardUmFlg 故障カード有無フラグ
     */
    public void setTcardUmFlg(int newTcardUmFlg) {
        tcardUmFlg = newTcardUmFlg;
    }

    /**
     * <p>[概 要] カード番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return カード番号
     */
    public String getCardNo() {
        return cardNo;
    }

    /**
     * <p>[概 要] カード番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCardNo カード番号
     */
    public void setCardNo(String newCardNo) {
        cardNo = newCardNo;
    }

    /**
     * <p>[概 要] 対応発行日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応発行日時
     */
    public Timestamp getTaiouHakkouMdt() {
        return taiouHakkouMdt;
    }

    /**
     * <p>[概 要] 対応発行日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouHakkouMdt 対応発行日時
     */
    public void setTaiouHakkouMdt(Timestamp newTaiouHakkouMdt) {
        taiouHakkouMdt = newTaiouHakkouMdt;
    }

    /**
     * <p>[概 要] 会社名(対応発行)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 会社名(対応発行)
     */
    public String getTaiouHakkouKnm() {
        return taiouHakkouKnm;
    }

    /**
     * <p>[概 要] 会社名(対応発行)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouHakkouKnm 会社名(対応発行)
     */
    public void setTaiouHakkouKnm(String newTaiouHakkouKnm) {
        taiouHakkouKnm = newTaiouHakkouKnm;
    }

    /**
     * <p>[概 要] 部署名(対応発行)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 部署名(対応発行)
     */
    public String getTaiouHakkouBnm() {
        return taiouHakkouBnm;
    }

    /**
     * <p>[概 要] 部署名(対応発行)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouHakkouBnm 部署名(対応発行)
     */
    public void setTaiouHakkouBnm(String newTaiouHakkouBnm) {
        taiouHakkouBnm = newTaiouHakkouBnm;
    }

    /**
     * <p>[概 要] 担当者(対応発行)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 担当者(対応発行)
     */
    public String getTaiouHakkouNm() {
        return taiouHakkouNm;
    }

    /**
     * <p>[概 要] 担当者(対応発行)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouHakkouNm 担当者(対応発行)
     */
    public void setTaiouHakkouNm(String newTaiouHakkouNm) {
        taiouHakkouNm = newTaiouHakkouNm;
    }

    /**
     * <p>[概 要] 対応完了日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応完了日時
     */
    public Timestamp getTaiouKanMdt() {
        return taiouKanMdt;
    }

    /**
     * <p>[概 要] 対応完了日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouKanMdt 対応完了日時
     */
    public void setTaiouKanMdt(Timestamp newTaiouKanMdt) {
        taiouKanMdt = newTaiouKanMdt;
    }

    /**
     * <p>[概 要] 会社名(対応完了)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 会社名(対応完了)
     */
    public String getTaiouEndKnm() {
        return taiouEndKnm;
    }

    /**
     * <p>[概 要] 会社名(対応完了)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouEndKnm 会社名(対応完了)
     */
    public void setTaiouEndKnm(String newTaiouEndKnm) {
        taiouEndKnm = newTaiouEndKnm;
    }

    /**
     * <p>[概 要] 部署名(対応完了)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 部署名(対応完了)
     */
    public String getTaiouEndBnm() {
        return taiouEndBnm;
    }

    /**
     * <p>[概 要] 部署名(対応完了)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouEndBnm 部署名(対応完了)
     */
    public void setTaiouEndBnm(String newTaiouEndBnm) {
        taiouEndBnm = newTaiouEndBnm;
    }

    /**
     * <p>[概 要] 担当者(対応完了)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 担当者(対応完了)
     */
    public String getTaiouEndNm() {
        return taiouEndNm;
    }

    /**
     * <p>[概 要] 担当者(対応完了)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouEndNm 担当者(対応完了)
     */
    public void setTaiouEndNm(String newTaiouEndNm) {
        taiouEndNm = newTaiouEndNm;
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
     * <p>[概 要] 送信手段CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 送信手段CD
     */
    public int getSoshinCd() {
        return soshinCd;
    }

    /**
     * <p>[概 要] 送信手段CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSoshinCd 送信手段CD
     */
    public void setSoshinCd(int newSoshinCd) {
        soshinCd = newSoshinCd;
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
     * <p>[概 要] 連絡送信ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡送信ＣＤ
     */
    public int getRenrakuSCd() {
        return renrakuSCd;
    }

    /**
     * <p>[概 要] 連絡送信ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenrakuKekaSCd 連絡送信ＣＤ
     */
    public void setRenrakuSCd(int newRenrakuKekaSCd) {
        renrakuSCd = newRenrakuKekaSCd;
    }

    /**
     * <p>[概 要] 連絡送信名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡送信名称
     */
    public String getRenrakuSNm() {
        return renrakuSNm;
    }

    /**
     * <p>[概 要] 連絡送信名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenrakuSNm 連絡送信名称
     */
    public void setRenrakuSNm(String newRenrakuSNm) {
        renrakuSNm = newRenrakuSNm;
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
     * <p>[概 要] ＮＧ要因名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＮＧ要因名称
     */
    public String getNgYouinNm() {
        return ngYouinNm;
    }

    /**
     * <p>[概 要] ＮＧ要因名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNgYouinNm ＮＧ要因名称
     */
    public void setNgYouinNm(String newNgYouinNm) {
        ngYouinNm = newNgYouinNm;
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
     * <p>[概 要] 連絡･情報配信識別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡･情報配信識別CD
     */
    public int getRenHaisnSbt() {
        return renHaisnSbt;
    }

    /**
     * <p>[概 要] 連絡･情報配信識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenHaisnSbt 連絡･情報配信識別CD
     */
    public void setRenHaisnSbt(int newRenHaisnSbt) {
        renHaisnSbt = newRenHaisnSbt;
    }

    /**
     * <p>[概 要] 連絡先(TEL･FAX･メール)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡先(TEL･FAX･メール)
     */
    public String getRenrakuTfm() {
        return renrakuTfm;
    }

    /**
     * <p>[概 要] 連絡先(TEL･FAX･メール)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenrakuTfm 連絡先(TEL･FAX･メール)
     */
    public void setRenrakuTfm(String newRenrakuTfm) {
        renrakuTfm = newRenrakuTfm;
    }

    /**
     * <p>[概 要] 連絡先会社名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡先会社名称
     */
    public String getRenrakuCompNm() {
        return renrakuCompNm;
    }

    /**
     * <p>[概 要] 連絡先会社名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenrakuCompNm 連絡先会社名称
     */
    public void setRenrakuCompNm(String newRenrakuCompNm) {
        renrakuCompNm = newRenrakuCompNm;
    }

    /**
     * <p>[概 要] 連絡先部署名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡先部署名称
     */
    public String getRenrakuBumnNm() {
        return renrakuBumnNm;
    }

    /**
     * <p>[概 要] 連絡先部署名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenrakuBumnNm 連絡先部署名称
     */
    public void setRenrakuBumnNm(String newRenrakuBumnNm) {
        renrakuBumnNm = newRenrakuBumnNm;
    }

    /**
     * <p>[概 要] 連絡先相手名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡先相手名称
     */
    public String getRenrakuAiteNm() {
        return renrakuAiteNm;
    }

    /**
     * <p>[概 要] 連絡先相手名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenrakuAiteNm 連絡先相手名称
     */
    public void setRenrakuAiteNm(String newRenrakuAiteNm) {
        renrakuAiteNm = newRenrakuAiteNm;
    }

    /**
     * <p>[概 要] 対応元会社名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応元会社名称
     */
    public String getTaiouCompNm() {
        return taiouCompNm;
    }

    /**
     * <p>[概 要] 対応元会社名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouCompNm 対応元会社名称
     */
    public void setTaiouCompNm(String newTaiouCompNm) {
        taiouCompNm = newTaiouCompNm;
    }

    /**
     * <p>[概 要] 対応元部署名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応元部署名称
     */
    public String getTaiouBumnNm() {
        return taiouBumnNm;
    }

    /**
     * <p>[概 要] 対応元部署名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouBumnNm 対応元部署名称
     */
    public void setTaiouBumnNm(String newTaiouBumnNm) {
        taiouBumnNm = newTaiouBumnNm;
    }

    /**
     * <p>[概 要] 連絡内容を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡内容
     */
    public String getRenrakuNaiyo() {
        return renrakuNaiyo;
    }

    /**
     * <p>[概 要] 連絡内容を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenrakuNaiyo 連絡内容
     */
    public void setRenrakuNaiyo(String newRenrakuNaiyo) {
        renrakuNaiyo = newRenrakuNaiyo;
    }

    /**
     * <p>[概 要] 自動/手動区分CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自動/手動区分CD
     */
    public int getAutoKbnCd() {
        return autoKbnCd;
    }

    /**
     * <p>[概 要] 自動/手動区分CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAutoKbnCd 自動/手動区分CD
     */
    public void setAutoKbnCd(int newAutoKbnCd) {
        autoKbnCd = newAutoKbnCd;
    }

    /**
     * <p>[概 要] 遠隔制御項目を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遠隔制御項目
     */
    public String getSeigyokomoku() {
        return seigyokomoku;
    }

    /**
     * <p>[概 要] 遠隔制御項目を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSeigyokomoku 遠隔制御項目
     */
    public void setSeigyokomoku(String newSeigyokomoku) {
        seigyokomoku = newSeigyokomoku;
    }

    /**
     * <p>[概 要] 制御区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 制御区分
     */
    public int getContlKbn() {
        return contlKbn;
    }

    /**
     * <p>[概 要] 制御区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newContlKbn 制御区分
     */
    public void setContlKbn(int newContlKbn) {
        contlKbn = newContlKbn;
    }

    /**
     * <p>[概 要] 制御･リレー番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 制御･リレー番号
     */
    public int getSeigyoRelayNo() {
        return seigyoRelayNo;
    }

    /**
     * <p>[概 要] 制御･リレー番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSeigyoRelayNo 制御･リレー番号
     */
    public void setSeigyoRelayNo(int newSeigyoRelayNo) {
        seigyoRelayNo = newSeigyoRelayNo;
    }

    /**
     * <p>[概 要] メッセージ内容を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メッセージ内容
     */
    public String getMessageNyu() {
        return messageNyu;
    }

    /**
     * <p>[概 要] メッセージ内容を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMessageNyu メッセージ内容
     */
    public void setMessageNyu(String newMessageNyu) {
        messageNyu = newMessageNyu;
    }

    /**
     * <p>[概 要] 設定不可情報CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定不可情報CD
     */
    public String getSteHukaCd() {
        return steHukaCd;
    }

    /**
     * <p>[概 要] 設定不可情報CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSteHukaCd 設定不可情報CD
     */
    public void setSteHukaCd(String newSteHukaCd) {
        steHukaCd = newSteHukaCd;
    }

    /**
     * <p>[概 要] 制御不可情報名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 制御不可情報名称
     */
    public String getSeigyofukainfoNm() {
        return seigyofukainfoNm;
    }

    /**
     * <p>[概 要] 制御不可情報名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSeigyofukainfoNm 制御不可情報名称
     */
    public void setSeigyofukainfoNm(String newSeigyofukainfoNm) {
        seigyofukainfoNm = newSeigyofukainfoNm;
    }

    /**
     * <p>[概 要] 時計情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時計情報
     */
    public Timestamp getTime() {
        return time;
    }

    /**
     * <p>[概 要] 時計情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTime 時計情報
     */
    public void setTime(Timestamp newTime) {
        time = newTime;
    }

    /**
     * <p>[概 要] デバイス識別フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return デバイス識別フラグ
     */
    public int getDivSbtFlg() {
        return divSbtFlg;
    }

    /**
     * <p>[概 要] デバイス識別フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDivSbtFlg デバイス識別フラグ
     */
    public void setDivSbtFlg(int newDivSbtFlg) {
        divSbtFlg = newDivSbtFlg;
    }

    /**
     * <p>[概 要] デバイス名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return デバイス名称
     */
    public String getDivNm() {
        return divNm;
    }

    /**
     * <p>[概 要] デバイス名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDivNm デバイス名称
     */
    public void setDivNm(String newDivNm) {
        divNm = newDivNm;
    }

    /**
     * <p>[概 要] ゾーン番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ゾーン番号
     */
    public String getZoneNo() {
        return zoneNo;
    }

    /**
     * <p>[概 要] ゾーン番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newZoneNo ゾーン番号
     */
    public void setZoneNo(String newZoneNo) {
        zoneNo = newZoneNo;
    }

    /**
     * <p>[概 要] MACS空調ユニット番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return MACS空調ユニット番号
     */
    public String getUnitNo() {
        return unitNo;
    }

    /**
     * <p>[概 要] MACS空調ユニット番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUnitNo MACS空調ユニット番号
     */
    public void setUnitNo(String newUnitNo) {
        unitNo = newUnitNo;
    }

    /**
     * <p>[概 要] 制御番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 制御番号
     */
    public int getSeigyoNo() {
        return seigyoNo;
    }

    /**
     * <p>[概 要] 制御番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSeigyoNo 制御番号
     */
    public void setSeigyoNo(int newSeigyoNo) {
        seigyoNo = newSeigyoNo;
    }

    /**
     * <p>[概 要] 吸込み温度設定値(制御実施前)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 吸込み温度設定値(制御実施前)
     */
    public String getOndoMaeS() {
        return ondoMaeS;
    }

    /**
     * <p>[概 要] 吸込み温度設定値(制御実施前)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOndoMaeS 吸込み温度設定値(制御実施前)
     */
    public void setOndoMaeS(String newOndoMaeS) {
        ondoMaeS = newOndoMaeS;
    }

    /**
     * <p>[概 要] 吹出し温度設定値(制御実施前)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 吹出し温度設定値(制御実施前)
     */
    public String getOndoMaeH() {
        return ondoMaeH;
    }

    /**
     * <p>[概 要] 吹出し温度設定値(制御実施前)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOndoMaeH 吹出し温度設定値(制御実施前)
     */
    public void setOndoMaeH(String newOndoMaeH) {
        ondoMaeH = newOndoMaeH;
    }

    /**
     * <p>[概 要] 室内温度(制御実施前)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 室内温度(制御実施前)
     */
    public String getSituOndoMae() {
        return situOndoMae;
    }

    /**
     * <p>[概 要] 室内温度(制御実施前)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSituOndoMae 室内温度(制御実施前)
     */
    public void setSituOndoMae(String newSituOndoMae) {
        situOndoMae = newSituOndoMae;
    }

    /**
     * <p>[概 要] 運転モードCDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転モードCD
     */
    public int getUntnCd() {
        return untnCd;
    }

    /**
     * <p>[概 要] 運転モードCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUntnCd 運転モードCD
     */
    public void setUntnCd(int newUntnCd) {
        untnCd = newUntnCd;
    }

    /**
     * <p>[概 要] 温度設定値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 温度設定値
     */
    public String getOndoSet() {
        return ondoSet;
    }

    /**
     * <p>[概 要] 温度設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOndoSet 温度設定値
     */
    public void setOndoSet(String newOndoSet) {
        ondoSet = newOndoSet;
    }

    /**
     * <p>[概 要] 温度設定値(制御後)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 温度設定値(制御後)
     */
    public String getOndoSetAfter() {
        return ondoSetAfter;
    }

    /**
     * <p>[概 要] 温度設定値(制御後)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOndoSetAfter 温度設定値(制御後)
     */
    public void setOndoSetAfter(String newOndoSetAfter) {
        ondoSetAfter = newOndoSetAfter;
    }

    /**
     * <p>[概 要] 状態種別フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 状態種別フラグ
     */
    public int getJyotaisbtFlg() {
        return jyotaisbtFlg;
    }

    /**
     * <p>[概 要] 状態種別フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newJyotaisbtFlg 状態種別フラグ
     */
    public void setJyotaisbtFlg(int newJyotaisbtFlg) {
        jyotaisbtFlg = newJyotaisbtFlg;
    }

    /**
     * <p>[概 要] 試験要求開始日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 試験要求開始日時
     */
    public Timestamp getSikenYokyuDt() {
        return sikenYokyuDt;
    }

    /**
     * <p>[概 要] 試験要求開始日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSikenYokyuDt 試験要求開始日時
     */
    public void setSikenYokyuDt(Timestamp newSikenYokyuDt) {
        sikenYokyuDt = newSikenYokyuDt;
    }

    /**
     * <p>[概 要] 試験終了(タイムアウト)日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 試験終了(タイムアウト)日時
     */
    public Timestamp getSikenEndDt() {
        return sikenEndDt;
    }

    /**
     * <p>[概 要] 試験終了(タイムアウト)日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSikenEndDt 試験終了(タイムアウト)日時
     */
    public void setSikenEndDt(Timestamp newSikenEndDt) {
        sikenEndDt = newSikenEndDt;
    }

    /**
     * <p>[概 要] 試験結果(M系)CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 試験結果(M系)CD
     */
    public int getSikenkmCd() {
        return sikenkmCd;
    }

    /**
     * <p>[概 要] 試験結果(M系)CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSikenkmCd 試験結果(M系)CD
     */
    public void setSikenkmCd(int newSikenkmCd) {
        sikenkmCd = newSikenkmCd;
    }

    /**
     * <p>[概 要] 試験結果(B系)CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 試験結果(B系)CD
     */
    public int getSikenkbCd() {
        return sikenkbCd;
    }

    /**
     * <p>[概 要] 試験結果(B系)CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSikenkbCd 試験結果(B系)CD
     */
    public void setSikenkbCd(int newSikenkbCd) {
        sikenkbCd = newSikenkbCd;
    }

    /**
     * <p>[概 要] 発生中警報SMJ(M系)有無フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中警報SMJ(M系)有無フラグ
     */
    public int getKeihoSmjmFlg() {
        return keihoSmjmFlg;
    }

    /**
     * <p>[概 要] 発生中警報SMJ(M系)有無フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSmjmFlg 発生中警報SMJ(M系)有無フラグ
     */
    public void setKeihoSmjmFlg(int newKeihoSmjmFlg) {
        keihoSmjmFlg = newKeihoSmjmFlg;
    }

    /**
     * <p>[概 要] 発生中警報MJ(M系)有無フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中警報MJ(M系)有無フラグ
     */
    public int getKeihoMjmFlg() {
        return keihoMjmFlg;
    }

    /**
     * <p>[概 要] 発生中警報MJ(M系)有無フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoMjmFlg 発生中警報MJ(M系)有無フラグ
     */
    public void setKeihoMjmFlg(int newKeihoMjmFlg) {
        keihoMjmFlg = newKeihoMjmFlg;
    }

    /**
     * <p>[概 要] 発生中警報停電(M系)有無フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中警報停電(M系)有無フラグ
     */
    public int getKeihoTeimFlg() {
        return keihoTeimFlg;
    }

    /**
     * <p>[概 要] 発生中警報停電(M系)有無フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoTeimFlg 発生中警報停電(M系)有無フラグ
     */
    public void setKeihoTeimFlg(int newKeihoTeimFlg) {
        keihoTeimFlg = newKeihoTeimFlg;
    }

    /**
     * <p>[概 要] 発生中警報MN(M系)有無フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中警報MN(M系)有無フラグ
     */
    public int getKeihoMnmFlg() {
        return keihoMnmFlg;
    }

    /**
     * <p>[概 要] 発生中警報MN(M系)有無フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoMnmFlg 発生中警報MN(M系)有無フラグ
     */
    public void setKeihoMnmFlg(int newKeihoMnmFlg) {
        keihoMnmFlg = newKeihoMnmFlg;
    }

    /**
     * <p>[概 要] 発生中警報MJ(B系)有無フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中警報MJ(B系)有無フラグ
     */
    public int getKeihoMjbFlg() {
        return keihoMjbFlg;
    }

    /**
     * <p>[概 要] 発生中警報MJ(B系)有無フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoMjbFlg 発生中警報MJ(B系)有無フラグ
     */
    public void setKeihoMjbFlg(int newKeihoMjbFlg) {
        keihoMjbFlg = newKeihoMjbFlg;
    }

    /**
     * <p>[概 要] 発生中警報MN(B系)有無フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中警報MN(B系)有無フラグ
     */
    public int getKeihoMnbFlg() {
        return keihoMnbFlg;
    }

    /**
     * <p>[概 要] 発生中警報MN(B系)有無フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoMnbFlg 発生中警報MN(B系)有無フラグ
     */
    public void setKeihoMnbFlg(int newKeihoMnbFlg) {
        keihoMnbFlg = newKeihoMnbFlg;
    }

    /**
     * <p>[概 要] 警報確認リストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報確認リスト
     */
    public List getAlarmConfirmInfoList() {
        return alarmConfirmInfoList;
    }

    /**
     * <p>[概 要] 警報確認リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmConfirmInfoList 警報確認リスト
     */
    public void setAlarmConfirmInfoList(List newAlarmConfirmInfoList) {
        alarmConfirmInfoList = newAlarmConfirmInfoList;
    }

    /**
     * <p>[概 要] M系･SIRU識別フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return M系･SIRU識別フラグ
     */
    public int getMbFlg() {
        return mbFlg;
    }

    /**
     * <p>[概 要] M系･SIRU識別フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMbFlg M系･SIRU識別フラグ
     */
    public void setMbFlg(int newMbFlg) {
        mbFlg = newMbFlg;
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
     * <p>[概 要] 診断情報リストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 診断情報リスト
     */
    public List getSinDanInfoList() {
        return sinDanInfoList;
    }

    /**
     * <p>[概 要] 診断情報リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSinDanInfoList 診断情報リスト情報検索結果
     */
    public void setSinDanInfoList(List newSinDanInfoList) {
        sinDanInfoList = newSinDanInfoList;
    }

    /**
     * <p>[概 要] 関連ファイルリストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 関連ファイルリスト
     */
    public List getRelatedFileList() {
        return relatedFileList;
    }

    /**
     * <p>[概 要] 関連ファイルリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRelatedFileList 関連ファイルリスト情報検索結果
     */
    public void setRelatedFileList(List newRelatedFileList) {
        relatedFileList = newRelatedFileList;
    }

    /**
     * <p>[概 要] 故障カード番号リストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 故障カード番号リスト
     */
    public List getTcardUmList() {
        return tcardUmList;
    }

    /**
     * <p>[概 要] 故障カード番号リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTcardUmList 故障カード番号リスト情報検索結果
     */
    public void setTcardUmList(List newTcardUmList) {
        tcardUmList = newTcardUmList;
    }

    /**
     * <p>[概 要] 計測情報リストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測情報リスト
     */
    public List getMeasValInfoList() {
        return measValInfoList;
    }

    /**
     * <p>[概 要] 計測情報リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMeasValInfoList 計測情報リスト情報検索結果
     */
    public void setMeasValInfoList(List newMeasValInfoList) {
        measValInfoList = newMeasValInfoList;
    }

    /**
     * <p>[概 要] 連絡先区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡先区分
     */
    public int getRenrakuKbn() {
        return renrakuKbn;
    }

    /**
     * <p>[概 要] 連絡先区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenrakuKbn 連絡先区分
     */
    public void setRenrakuKbn(int newRenrakuKbn) {
        renrakuKbn = newRenrakuKbn;
    }

    /**
     * <p>[概 要] イベント大区分名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return イベント大区分名称
     */
    public String getEventLNm() {
        return eventLNm;
    }

    /**
     * <p>[概 要] イベント大区分名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEventLNm イベント大区分名称
     */
    public void setEventLNm(String newEventLNm) {
        eventLNm = newEventLNm;
    }

    /**
     * <p>[概 要] イベント中区分名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return イベント中区分名称
     */
    public String getEventMNm() {
        return eventMNm;
    }

    /**
     * <p>[概 要] イベント中区分名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEventMNm イベント中区分名称
     */
    public void setEventMNm(String newEventMNm) {
        eventMNm = newEventMNm;
    }

    /**
     * <p>[概 要] イベント小区分名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return イベント小区分名称
     */
    public String getEventSNm() {
        return eventSNm;
    }

    /**
     * <p>[概 要] イベント小区分名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEventSNm イベント小区分名称
     */
    public void setEventSNm(String newEventSNm) {
        eventSNm = newEventSNm;
    }

    /**
     * <p>[概 要] 情報種別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報種別CD
     */
    public int getJohosbtCd() {
        return johosbtCd;
    }

    /**
     * <p>[概 要] 情報種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newJohosbtCd 情報種別CD
     */
    public void setJohosbtCd(int newJohosbtCd) {
        johosbtCd = newJohosbtCd;
    }

    /**
     * <p>[概 要] 情報区分CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報区分CD
     */
    public int getJohokbnCd() {
        return johokbnCd;
    }

    /**
     * <p>[概 要] 情報区分CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newJohokbnCd 情報区分CD
     */
    public void setJohokbnCd(int newJohokbnCd) {
        johokbnCd = newJohokbnCd;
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
     * <p>[概 要] 復旧警報IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 復旧警報ID
     */
    public long getRecvId() {
        return recvId;
    }

    /**
     * <p>[概 要] 復旧警報IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRecvId 復旧警報ID
     */
    public void setRecvId(long newRecvId) {
        recvId = newRecvId;
    }

    /**
     * <p>[概 要] 警報IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報ID
     */
    public long getKeihoId() {
        return keihoId;
    }

    /**
     * <p>[概 要] 警報IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoId 警報ID
     */
    public void setKeihoId(long newKeihoId) {
        keihoId = newKeihoId;
    }

    /**
     * <p>[概 要] 共有フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 共有フラグ
     */
    public int getKyoyuFlg() {
        return kyoyuFlg;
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
     * <p>[概 要] 状態区分CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 状態区分CD
     */
    public int getJyotaiKbnCd() {
        return jyotaiKbnCd;
    }

    /**
     * <p>[概 要] 状態区分CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newJyotaiKbnCd 状態区分CD
     */
    public void setJyotaiKbnCd(int newJyotaiKbnCd) {
        jyotaiKbnCd = newJyotaiKbnCd;
    }

    /**
     * <p>[概 要] 確認決定日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 確認決定日時
     */
    public Timestamp getYokukaiMdt() {
        return yokukaiMdt;
    }

    /**
     * <p>[概 要] 確認決定日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYokukaiMdt 確認決定日時
     */
    public void setYokukaiMdt(Timestamp newYokukaiMdt) {
        yokukaiMdt = newYokukaiMdt;
    }

    /**
     * <p>[概 要] エラーＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エラーＣＤ
     */
    public String getErrorCd() {
        return errorCd;
    }

    /**
     * <p>[概 要] エラーＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newErrorCd エラーＣＤ
     */
    public void setErrorCd(String newErrorCd) {
        errorCd = newErrorCd;
    }

    /**
     * <p>[概 要] 試験結果(B系)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 試験結果(B系)
     */
    public String getSikenkb() {
        return sikenkb;
    }

    /**
     * <p>[概 要] 試験結果(B系)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSikenkb 試験結果(B系)
     */
    public void setSikenkb(String newSikenkb) {
        sikenkb = newSikenkb;
    }

    /**
     * <p>[概 要] 試験結果(M系)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 試験結果(M系)
     */
     public String getSikenkm() {
         return sikenkm;
     }

    /**
     * <p>[概 要] 試験結果(M系)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSikenkm 試験結果(M系)
     */
     public void setSikenkm(String newSikenkm) {
         sikenkm = newSikenkm;
     }

    /**
     * <p>[概 要] 試験状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 試験状態
     */
    public String getSknjis() {
        return sknjis;
    }

    /**
     * <p>[概 要] 試験状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSknjis 試験状態
     */
    public void setSknjis(String newSknjis) {
        sknjis = newSknjis;
    }

    /**
     * <p>[概 要] 警報日時識別(発生)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報日時識別(発生)
     */
    public int getKeihodtHaSbt() {
        return keihodtHaSbt;
    }

    /**
     * <p>[概 要] 警報日時識別(発生)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihodtHaSbt 警報日時識別(発生)
     */
    public void setKeihodtHaSbt(int newKeihodtHaSbt) {
        keihodtHaSbt = newKeihodtHaSbt;
    }

    /**
     * <p>[概 要] 警報日時識別(復旧)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報日時識別(復旧)
     */
    public int getKeihodtFuSbt() {
        return keihodtFuSbt;
    }

    /**
     * <p>[概 要] 警報日時識別(復旧)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihodtFuSbt 警報日時識別(復旧)
     */
    public void setKeihodtFuSbt(int newKeihodtFuSbt) {
        keihodtFuSbt = newKeihodtFuSbt;
    }

    /**
     * <p>[概 要] 駆付状態名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 駆付状態名称
     */
    public String getKaketukeNm() {
        return kaketukeNm;
    }

    /**
     * <p>[概 要] 駆付状態名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKaketukeNm 駆付状態名称
     */
    public void setKaketukeNm(String newKaketukeNm) {
        kaketukeNm = newKaketukeNm;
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
     * <p>[概 要] 警報パターンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報パターン
     */
    public int getAlarmPattern() {
        return alarmPattern;
    }

    /**
     * <p>[概 要] 警報パターンを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmPattern 警報パターン
     */
    public void setAlarmPattern(int newAlarmPattern) {
        alarmPattern = newAlarmPattern;
    }

    // CWK2-0040SI4 修正開始
//    /**
//     * <p>[概 要] 診断情報１を返します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 診断情報１
//     */
//    public String getSindan1() {
//        return sindan1;
//    }
//
//    /**
//     * <p>[概 要] 診断情報１を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newSindan1 診断情報１
//     */
//    public void setSindan1(String newSindan1) {
//        sindan1 = newSindan1;
//    }

    /**
     * <p>[概 要] 診断情報２を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 診断情報２
     */
    public List getSindan2() {
        return sindan2;
    }

    /**
     * <p>[概 要] 診断情報２を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSindan2 診断情報２
     */
    public void setSindan2(List newSindan2) {
        sindan2 = newSindan2;
    }

    /**
     * <p>[概 要] エラーコードリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エラーコードリスト
     */
    public List getErrorCdList() {
        return errorCdList;
    }

    /**
     * <p>[概 要] エラーコードリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newErrorCdList エラーコードリスト
     */
    public void setErrorCdList(List newErrorCdList) {
        errorCdList = newErrorCdList;
    }

    /**
     * <p>[概 要] エラーメッセージリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エラーメッセージリスト
     */
    public List getMessageNyuList() {
        return messageNyuList;
    }

    /**
     * <p>[概 要] エラーメッセージリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMessageNyuList エラーメッセージリスト
     */
    public void setMessageNyuList(List newMessageNyuList) {
        messageNyuList = newMessageNyuList;
    }
    // CWK2-0040SI4 修正終了

    /**
     * <p>[概 要] 連絡･情報配信識別名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡･情報配信識別名称
     */
    public String getRenHaisnSbtNm() {
        return renHaisnSbtNm;
    }

    /**
     * <p>[概 要] 連絡･情報配信識別名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenHaisnSbtNm 連絡･情報配信識別名称
     */
    public void setRenHaisnSbtNm(String newRenHaisnSbtNm) {
        renHaisnSbtNm = newRenHaisnSbtNm;
    }

    /**
     * <p>[概 要] 送信手段名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 送信手段名称
     */
    public String getSoshinNm() {
        return soshinNm;
    }

    /**
     * <p>[概 要] 送信手段名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSoshinNm 送信手段名称
     */
    public void setSoshinNm(String newSoshinNm) {
        soshinNm = newSoshinNm;
    }

    /**
     * <p>[概 要] 自動/手動区分名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自動/手動区分名称
     */
    public String getAutoKbnNm() {
        return autoKbnNm;
    }

    /**
     * <p>[概 要] 自動/手動区分名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAutoKbnNm 自動/手動区分名称
     */
    public void setAutoKbnNm(String newAutoKbnNm) {
        autoKbnNm = newAutoKbnNm;
    }

    /**
     * <p>[概 要] ブロック支店履歴ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店履歴ＩＤ
     */
    public long getSitenRid() {
        return sitenRid;
    }

    /**
     * <p>[概 要] ブロック支店履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenRid ブロック支店履歴ＩＤ
     */
    public void setSitenRid(long newSitenRid) {
        sitenRid = newSitenRid;
    }

    /**
     * <p>[概 要] 県域支店履歴ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店履歴ＩＤ
     */
    public long getEigyoRid() {
        return eigyoRid;
    }

    /**
     * <p>[概 要] 県域支店履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoRid 県域支店履歴ＩＤ
     */
    public void setEigyoRid(long newEigyoRid) {
        eigyoRid = newEigyoRid;
    }

    /**
     * <p>[概 要] サービスセンタ履歴ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタ履歴ＩＤ
     */
    public long getScRid() {
        return scRid;
    }

    /**
     * <p>[概 要] サービスセンタ履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScRid サービスセンタ履歴ＩＤ
     */
    public void setScRid(long newScRid) {
        scRid = newScRid;
    }

    /**
     * <p>[概 要] ビル履歴ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル履歴ＩＤ
     */
    public long getBillRid() {
        return billRid;
    }

    /**
     * <p>[概 要] ビル履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillRid ビル履歴ＩＤ
     */
    public void setBillRid(long newBillRid) {
        billRid = newBillRid;
    }

    /**
     * <p>[概 要] 監視装置履歴ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置履歴ＩＤ
     */
    public long getSotiRid() {
        return sotiRid;
    }

    /**
     * <p>[概 要] 監視装置履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiRid 監視装置履歴ＩＤ
     */
    public void setSotiRid(long newSotiRid) {
        sotiRid = newSotiRid;
    }

    /**
     * <p>[概 要] 資産管理会社履歴ＩＤ（ビル）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社履歴ＩＤ（ビル）
     */
    public long getSisnkaiBkRid() {
        return sisnkaiBkRid;
    }

    /**
     * <p>[概 要] 資産管理会社履歴ＩＤ（ビル）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiBkRid 資産管理会社履歴ＩＤ（ビル）
     */
    public void setSisnkaiBkRid(long newSisnkaiBkRid) {
        sisnkaiBkRid = newSisnkaiBkRid;
    }

    /**
     * <p>[概 要] 資産管理会社履歴ＩＤ（装置）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社履歴ＩＤ（装置）
     */
    public long getSisnkaiSoRid() {
        return sisnkaiSoRid;
    }

    /**
     * <p>[概 要] 資産管理会社履歴ＩＤ（装置）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiSoRid 資産管理会社履歴ＩＤ（装置）
     */
    public void setSisnkaiSoRid(long newSisnkaiSoRid) {
        sisnkaiSoRid = newSisnkaiSoRid;
    }

    /**
     * <p>[概 要] 資産管理事業所履歴ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業所履歴ＩＤ
     */
    public long getSisnjgshRid() {
        return sisnjgshRid;
    }

    /**
     * <p>[概 要] 資産管理事業所履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjgshRid 資産管理事業所履歴ＩＤ
     */
    public void setSisnjgshRid(long newSisnjgshRid) {
        sisnjgshRid = newSisnjgshRid;
    }

    /**
     * <p>[概 要] 対応装置種別ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応装置種別ＣＤ
     */
    public int getTaiouSotiSbtCd() {
        return taiouSotiSbtCd;
    }

    /**
     * <p>[概 要] 対応装置種別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouSotiSbtCd 対応装置種別ＣＤ
     */
    public void setTaiouSotiSbtCd(int newTaiouSotiSbtCd) {
        taiouSotiSbtCd = newTaiouSotiSbtCd;
    }

    /**
     * <p>[概 要] 警報マスク履歴のフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return keihoMskrFlg 警報マスク履歴のフラグ
     */
    public boolean getKeihoMskrFlg() {
        return keihoMskrFlg;
    }

    /**
     * <p>[概 要] 設置フロア名称（混在）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorTaNm 設置フロア名称（混在）
     */
    public void setFloorTaNm(String newFloorTaNm) {
        floorTaNm = newFloorTaNm;
    }

    /**
     * <p>[概 要] 設置フロア名称（混在）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return floorTaNm 設置フロア名称（混在）
     */
    public String getFloorTaNm() {
        return floorTaNm;
    }

    /**
     * <p>[概 要] 警報マスク履歴のフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoMskrFlg 警報マスク履歴のフラグ
     */
    public void setKeihoMskrFlg(boolean newKeihoMskrFlg) {
        keihoMskrFlg = newKeihoMskrFlg;
    }

    /**
     * <p>[概 要] 出力用のソートキーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0066SI4対応により追加。</p>
     * @return 出力用のソートキー
     */
    public String getSortKey() {
        return sortKey;
    }

    /**
     * <p>[概 要] 出力用のソートキーを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0066SI4対応により追加。</p>
     * @param newSortKey 出力用のソートキー
     */
    public void setSortKey(String newSortKey) {
        sortKey = newSortKey;
    }

    // CWK2-0040SI4 修正開始
    /**
     * <p>[概 要] 子監視装置ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0040SI4対応により追加。</p>
     * @return 子監視装置ＩＤ
     */
    public String getKoSotiId() {
        return koSotiId;
    }

    /**
     * <p>[概 要] 子監視装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0040SI4対応により追加。</p>
     * @param newKoSotiId 子監視装置ＩＤ
     */
    public void setKoSotiId(String newKoSotiId) {
        koSotiId = newKoSotiId;
    }

    /**
     * <p>[概 要] 子監視装置名称（共有）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0040SI4対応により追加。</p>
     * @return 子監視装置名称（共有）
     */
    public String getKoSotiNm1() {
        return koSotiNm1;
    }

    /**
     * <p>[概 要] 子監視装置名称（共有）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0040SI4対応により追加。</p>
     * @param newKoSotiNm1 子監視装置名称（共有）
     */
    public void setKoSotiNm1(String newKoSotiNm1) {
        koSotiNm1 = newKoSotiNm1;
    }

    /**
     * <p>[概 要] 子監視装置名称（個別）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0040SI4対応により追加。</p>
     * @return 子監視装置名称（個別）
     */
    public String getKoSotiNm2() {
        return koSotiNm2;
    }

    /**
     * <p>[概 要] 子監視装置名称（個別）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0040SI4対応により追加。</p>
     * @param newKoSotiNm2 子監視装置名称（個別）
     */
    public void setKoSotiNm2(String newKoSotiNm2) {
        koSotiNm2 = newKoSotiNm2;
    }

    /**
     * <p>[概 要] 子監視装置号器を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0040SI4対応により追加。</p>
     * @return 子監視装置号器
     */
    public int getKoGoki() {
        return koGoki;
    }

    /**
     * <p>[概 要] 子監視装置号器を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0040SI4対応により追加。</p>
     * @param newKoGoki 子監視装置号器
     */
    public void setKoGoki(int newKoGoki) {
        koGoki = newKoGoki;
    }

    /**
     * <p>[概 要] 子装置郡名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0040SI4対応により追加。</p>
     * @return 子装置郡名称
     */
    public String getKoSotignNm() {
        return koSotignNm;
    }

    /**
     * <p>[概 要] 子装置郡名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0040SI4対応により追加。</p>
     * @param newKoSotignNm 子装置郡名称
     */
    public void setKoSotignNm(String newKoSotignNm) {
        koSotignNm = newKoSotignNm;
    }

    /**
     * <p>[概 要] 子装置種別郡名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0040SI4対応により追加。</p>
     * @return 子装置種別郡名称
     */
    public String getKoSotisbtNm() {
        return koSotisbtNm;
    }

    /**
     * <p>[概 要] 子装置種別郡名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0040SI4対応により追加。</p>
     * @param newKoSotisbtNm 子装置種別郡名称
     */
    public void setKoSotisbtNm(String newKoSotisbtNm) {
        koSotisbtNm = newKoSotisbtNm;
    }

    // CWK2-0040SI4 修正終了
    
    // v2_2-33 追加開始
    /**
     * <p>[概 要] Ｂ系マスク中フラグ（復旧）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return Ｂ系マスク中フラグ（復旧）
     */
    public int getBkeiFlgRecv() {
        return bkeiFlgRecv;
    }

    /**
     * <p>[概 要] Ｂ系マスク中フラグ（復旧）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBkeiFlgRecv Ｂ系マスク中フラグ（復旧）
     */
    public void setBkeiFlgRecv(int newBkeiFlgRecv) {
        bkeiFlgRecv = newBkeiFlgRecv;
    }

    /**
     * <p>[概 要] 遠隔試験中フラグ（復旧）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遠隔試験中フラグ（復旧）
     */
    public int getEnsikenFlgRecv() {
        return ensikenFlgRecv;
    }

    /**
     * <p>[概 要] 遠隔試験中フラグ（復旧）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEnsikenFlgRecv 遠隔試験中フラグ（復旧）
     */
    public void setEnsikenFlgRecv(int newEnsikenFlgRecv) {
        ensikenFlgRecv = newEnsikenFlgRecv;
    }

    /**
     * <p>[概 要] 発生・復旧フラグ（復旧）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生・復旧フラグ（復旧）
     */
    public int getHeHuFlgRecv() {
        return heHuFlgRecv;
    }

    /**
     * <p>[概 要] 発生・復旧フラグ（復旧）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHeHuFlgRecv 発生・復旧フラグ（復旧）
     */
    public void setHeHuFlgRecv(int newHeHuFlgRecv) {
        heHuFlgRecv = newHeHuFlgRecv;
    }

    /**
     * <p>[概 要] 放電マスク中フラグ（復旧）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 放電マスク中フラグ（復旧）
     */
    public int getHoudenFlgRecv() {
        return houdenFlgRecv;
    }

    /**
     * <p>[概 要] 放電マスク中フラグ（復旧）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHoudenFlgRecv 放電マスク中フラグ（復旧）
     */
    public void setHoudenFlgRecv(int newHoudenFlgRecv) {
        houdenFlgRecv = newHoudenFlgRecv;
    }

    /**
     * <p>[概 要] 警報ＩＤ（復旧）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報ＩＤ（復旧）
     */
    public long getKeihoIdRecv() {
        return keihoIdRecv;
    }

    /**
     * <p>[概 要] 警報ＩＤ（復旧）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoIdRecv 警報ＩＤ（復旧）
     */
    public void setKeihoIdRecv(long newKeihoIdRecv) {
        keihoIdRecv = newKeihoIdRecv;
    }

    /**
     * <p>[概 要] 警報マスク中フラグ（復旧）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報マスク中フラグ（復旧）
     */
    public int getKeihoMskcFlgRecv() {
        return keihoMskcFlgRecv;
    }

    /**
     * <p>[概 要] 警報マスク中フラグ（復旧）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoMskcFlgRecv 警報マスク中フラグ（復旧）
     */
    public void setKeihoMskcFlgRecv(int newKeihoMskcFlgRecv) {
        keihoMskcFlgRecv = newKeihoMskcFlgRecv;
    }

    /**
     * <p>[概 要] 警報マスクフラグ（復旧）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報マスクフラグ（復旧）
     */
    public int getKeihoMskFlgRecv() {
        return keihoMskFlgRecv;
    }

    /**
     * <p>[概 要] 警報マスクフラグ（復旧）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoMskFlgRecv 警報マスクフラグ（復旧）
     */
    public void setKeihoMskFlgRecv(int newKeihoMskFlgRecv) {
        keihoMskFlgRecv = newKeihoMskFlgRecv;
    }

    /**
     * <p>[概 要] 警報計測値グループＩＤ（復旧）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報計測値グループＩＤ（復旧）
     */
    public long getKeisokuGidRecv() {
        return keisokuGidRecv;
    }

    /**
     * <p>[概 要] 警報計測値グループＩＤ（復旧）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuGidRecv 警報計測値グループＩＤ（復旧）
     */
    public void setKeisokuGidRecv(long newKeisokuGidRecv) {
        keisokuGidRecv = newKeisokuGidRecv;
    }

    /**
     * <p>[概 要] ＲＥ試験中フラグ（復旧）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＲＥ試験中フラグ（復旧）
     */
    public int getResikenFlgRecv() {
        return resikenFlgRecv;
    }

    /**
     * <p>[概 要] ＲＥ試験中フラグ（復旧）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResikenFlgRecv ＲＥ試験中フラグ（復旧）
     */
    public void setResikenFlgRecv(int newResikenFlgRecv) {
        resikenFlgRecv = newResikenFlgRecv;
    }

    /**
     * <p>[概 要] 診断グループ識別（復旧）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 診断グループ識別（復旧）
     */
    public String getShindanGRecv() {
        return shindanGRecv;
    }

    /**
     * <p>[概 要] 診断グループ識別（復旧）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newShindanGRecv 診断グループ識別（復旧）
     */
    public void setShindanGRecv(String newShindanGRecv) {
        shindanGRecv = newShindanGRecv;
    }

    /**
     * <p>[概 要] 装置試験中フラグ（復旧）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置試験中フラグ（復旧）
     */
    public int getSikenFlgRecv() {
        return sikenFlgRecv;
    }

    /**
     * <p>[概 要] 装置試験中フラグ（復旧）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSikenFlgRecv 装置試験中フラグ（復旧）
     */
    public void setSikenFlgRecv(int newSikenFlgRecv) {
        sikenFlgRecv = newSikenFlgRecv;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグ（復旧）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新設中試験モードフラグ（復旧）
     */
    public int getSinsetuFlgRecv() {
        return sinsetuFlgRecv;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグ（復旧）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSinsetuFlgRecv 新設中試験モードフラグ（復旧）
     */
    public void setSinsetuFlgRecv(int newSinsetuFlgRecv) {
        sinsetuFlgRecv = newSinsetuFlgRecv;
    }

    /**
     * <p>[概 要] 停電マスク中フラグ（復旧）です。を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電マスク中フラグ（復旧）です。
     */
    public int getTidenmskcFlgRecv() {
        return tidenmskcFlgRecv;
    }

    /**
     * <p>[概 要] 停電マスク中フラグ（復旧）です。を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTidenmskcFlgRecv 停電マスク中フラグ（復旧）です。
     */
    public void setTidenmskcFlgRecv(int newTidenmskcFlgRecv) {
        tidenmskcFlgRecv = newTidenmskcFlgRecv;
    }

    /**
     * <p>[概 要] 停電マスクフラグ（復旧）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電マスクフラグ（復旧）
     */
    public int getTidenmskFlgRecv() {
        return tidenmskFlgRecv;
    }

    /**
     * <p>[概 要] 停電マスクフラグ（復旧）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTidenmskFlgRecv 停電マスクフラグ（復旧）
     */
    public void setTidenmskFlgRecv(int newTidenmskFlgRecv) {
        tidenmskFlgRecv = newTidenmskFlgRecv;
    }

    /**
     * <p>[概 要] 通信異常マスク中フラグ（復旧）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通信異常マスク中フラグ（復旧）
     */
    public int getTushincFlgRecv() {
        return tushincFlgRecv;
    }

    /**
     * <p>[概 要] 通信異常マスク中フラグ（復旧）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTushincFlgRecv 通信異常マスク中フラグ（復旧）
     */
    public void setTushincFlgRecv(int newTushincFlgRecv) {
        tushincFlgRecv = newTushincFlgRecv;
    }

    /**
     * <p>[概 要] ユニット数（復旧）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユニット数（復旧）
     */
    public int getUnitSuRecv() {
        return unitSuRecv;
    }

    /**
     * <p>[概 要] ユニット数（復旧）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUnitSuRecv ユニット数（復旧）
     */
    public void setUnitSuRecv(int newUnitSuRecv) {
        unitSuRecv = newUnitSuRecv;
    }

    // v2_2-33 追加終了

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("eventDt = ");
        sb.append(eventDt);
        sb.append(", sitenCd = ");
        sb.append(sitenCd);
        sb.append(", sitenNm = ");
        sb.append(sitenNm);
        sb.append(", eigyoCd = ");
        sb.append(eigyoCd);
        sb.append(", eigyoNm = ");
        sb.append(eigyoNm);
        sb.append(", scCd = ");
        sb.append(scCd);
        sb.append(", scNm = ");
        sb.append(scNm);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", blrankNm = ");
        sb.append(blrankNm);
        sb.append(", blrankCd = ");
        sb.append(blrankCd);
        sb.append(", billNm = ");
        sb.append(billNm);
        sb.append(", billKnm = ");
        sb.append(billKnm);
        sb.append(", engineFlg = ");
        sb.append(engineFlg);
        sb.append(", sisnkaiBiCd = ");
        sb.append(sisnkaiBiCd);
        sb.append(", sisnkaiNmBil = ");
        sb.append(sisnkaiNmBil);
        sb.append(", floorCd = ");
        sb.append(floorCd);
        sb.append(", floorNm = ");
        sb.append(floorNm);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", sotNm1 = ");
        sb.append(sotNm1);
        sb.append(", sotNm2 = ");
        sb.append(sotNm2);
        sb.append(", goki = ");
        sb.append(goki);
        sb.append(", sisnkaiSoCd = ");
        sb.append(sisnkaiSoCd);
        sb.append(", sisnkaiNmSet = ");
        sb.append(sisnkaiNmSet);
        sb.append(", sisnjgshCd = ");
        sb.append(sisnjgshCd);
        sb.append(", sisnjgshNm = ");
        sb.append(sisnjgshNm);
        sb.append(", unitSu = ");
        sb.append(unitSu);
        sb.append(", sotignCd = ");
        sb.append(sotignCd);
        sb.append(", sotignNm = ");
        sb.append(sotignNm);
        sb.append(", sotisbtCd = ");
        sb.append(sotisbtCd);
        sb.append(", sotisbtNm = ");
        sb.append(sotisbtNm);
        sb.append(", keihousbtCd = ");
        sb.append(keihousbtCd);
        sb.append(", keihousbtNm = ");
        sb.append(keihousbtNm);
        sb.append(", keihouCd = ");
        sb.append(keihouCd);
        sb.append(", keihouNm = ");
        sb.append(keihouNm);
        sb.append(", taioubunruiCd = ");
        sb.append(taioubunruiCd);
        sb.append(", taioubunruiNm = ");
        sb.append(taioubunruiNm);
        sb.append(", heHuFlg = ");
        sb.append(heHuFlg);
        sb.append(", heHuKbn = ");
        sb.append(heHuKbn);
        sb.append(", ktermSbt = ");
        sb.append(ktermSbt);
        sb.append(", ktermSbtNm = ");
        sb.append(ktermSbtNm);
        sb.append(", ipAddress = ");
        sb.append(ipAddress);
        sb.append(", kaisyaNm = ");
        sb.append(kaisyaNm);
        sb.append(", busyoNm = ");
        sb.append(busyoNm);
        sb.append(", tantosyaNm = ");
        sb.append(tantosyaNm);
        sb.append(", eventLCd = ");
        sb.append(eventLCd);
        sb.append(", eventMCd = ");
        sb.append(eventMCd);
        sb.append(", eventSCd = ");
        sb.append(eventSCd);
        sb.append(", eventSbt = ");
        sb.append(eventSbt);
        sb.append(", taiouNo = ");
        sb.append(taiouNo);
        sb.append(", taiouJyoutaiNm = ");
        sb.append(taiouJyoutaiNm);
        sb.append(", scHikitugiFlg = ");
        sb.append(scHikitugiFlg);
        sb.append(", taiouYusenNm = ");
        sb.append(taiouYusenNm);
        sb.append(", johokbnNm = ");
        sb.append(johokbnNm);
        sb.append(", johosbtNm = ");
        sb.append(johosbtNm);
        sb.append(", hatuDt = ");
        sb.append(hatuDt);
        sb.append(", hukuDt = ");
        sb.append(hukuDt);
        sb.append(", zerohouE = ");
        sb.append(zerohouE);
        sb.append(", zerohouNm = ");
        sb.append(zerohouNm);
        sb.append(", renDenNm = ");
        sb.append(renDenNm);
        sb.append(", kaketukeReCd = ");
        sb.append(kaketukeReCd);
        sb.append(", kaketukeReNm = ");
        sb.append(kaketukeReNm);
        sb.append(", syuuriNm = ");
        sb.append(syuuriNm);
        sb.append(", renEndE = ");
        sb.append(renEndE);
        sb.append(", renEndNm = ");
        sb.append(renEndNm);
        sb.append(", eknsaNm = ");
        sb.append(eknsaNm);
        sb.append(", kiji_400 = ");
        sb.append(kiji400);
        sb.append(", tidenGein = ");
        sb.append(tidenGein);
        sb.append(", syukeiKbn = ");
        sb.append(syukeiKbn);
        sb.append(", johosbtFlg = ");
        sb.append(johosbtFlg);
        sb.append(", tcardUmFlg = ");
        sb.append(tcardUmFlg);
        sb.append(", cardNo = ");
        sb.append(cardNo);
        sb.append(", taiouHakkouMdt = ");
        sb.append(taiouHakkouMdt);
        sb.append(", taiouHakkouKnm = ");
        sb.append(taiouHakkouKnm);
        sb.append(", taiouHakkouBnm = ");
        sb.append(taiouHakkouBnm);
        sb.append(", taiouHakkouNm = ");
        sb.append(taiouHakkouNm);
        sb.append(", taiouKanMdt = ");
        sb.append(taiouKanMdt);
        sb.append(", taiouEndKnm = ");
        sb.append(taiouEndKnm);
        sb.append(", taiouEndBnm = ");
        sb.append(taiouEndBnm);
        sb.append(", taiouEndNm = ");
        sb.append(taiouEndNm);
        sb.append(", taiouKbnNm = ");
        sb.append(taiouKbnNm);
        sb.append(", audiCompNm = ");
        sb.append(audiCompNm);
        sb.append(", audiBumnNm = ");
        sb.append(audiBumnNm);
        sb.append(", audiTaioTaNm = ");
        sb.append(audiTaioTaNm);
        sb.append(", renrakuDom = ");
        sb.append(renrakuDom);
        sb.append(", jisya = ");
        sb.append(jisya);
        sb.append(", jibmn = ");
        sb.append(jibmn);
        sb.append(", taiouNaiyo = ");
        sb.append(taiouNaiyo);
        sb.append(", soshinCd = ");
        sb.append(soshinCd);
        sb.append(", audiTel = ");
        sb.append(audiTel);
        sb.append(", keisokuGid = ");
        sb.append(keisokuGid);
        sb.append(", shindanG = ");
        sb.append(shindanG);
        sb.append(", resikenFlg = ");
        sb.append(resikenFlg);
        sb.append(", sikenFlg = ");
        sb.append(sikenFlg);
        sb.append(", ensikenFlg = ");
        sb.append(ensikenFlg);
        sb.append(", sinsetuFlg = ");
        sb.append(sinsetuFlg);
        sb.append(", keihoMskFlg = ");
        sb.append(keihoMskFlg);
        sb.append(", keihoMskcFlg = ");
        sb.append(keihoMskcFlg);
        sb.append(", tidenmskFlg = ");
        sb.append(tidenmskFlg);
        sb.append(", tidenmskcFlg = ");
        sb.append(tidenmskcFlg);
        sb.append(", tushincFlg = ");
        sb.append(tushincFlg);
        sb.append(", houdenFlg = ");
        sb.append(houdenFlg);
        sb.append(", bkeiFlg = ");
        sb.append(bkeiFlg);
        sb.append(", renHaisnSbt = ");
        sb.append(renHaisnSbt);
        sb.append(", renrakuTfm = ");
        sb.append(renrakuTfm);
        sb.append(", renrakuCompNm = ");
        sb.append(renrakuCompNm);
        sb.append(", renrakuBumnNm = ");
        sb.append(renrakuBumnNm);
        sb.append(", renrakuAiteNm = ");
        sb.append(renrakuAiteNm);
        sb.append(", taiouCompNm = ");
        sb.append(taiouCompNm);
        sb.append(", taiouBumnNm = ");
        sb.append(taiouBumnNm);
        sb.append(", renrakuNaiyo = ");
        sb.append(renrakuNaiyo);
        sb.append(", autoKbnCd = ");
        sb.append(autoKbnCd);
        sb.append(", seigyokomoku = ");
        sb.append(seigyokomoku);
        sb.append(", contlKbn = ");
        sb.append(contlKbn);
        sb.append(", seigyoRelayNo = ");
        sb.append(seigyoRelayNo);
        sb.append(", messageNyu = ");
        sb.append(messageNyu);
        sb.append(", seigyofukainfoNm = ");
        sb.append(seigyofukainfoNm);
        sb.append(", divSbtFlg = ");
        sb.append(divSbtFlg);
        sb.append(", zoneNo = ");
        sb.append(zoneNo);
        sb.append(", unitNo = ");
        sb.append(unitNo);
        sb.append(", seigyoNo = ");
        sb.append(seigyoNo);
        sb.append(", ondoMaeS = ");
        sb.append(ondoMaeS);
        sb.append(", ondoMaeH = ");
        sb.append(ondoMaeH);
        sb.append(", situOndoMae = ");
        sb.append(situOndoMae);
        sb.append(", untnCd = ");
        sb.append(untnCd);
        sb.append(", ondoSet = ");
        sb.append(ondoSet);
        sb.append(", ondoSetAfter = ");
        sb.append(ondoSetAfter);
        sb.append(", jyotaisbtFlg = ");
        sb.append(jyotaisbtFlg);
        sb.append(", sikenYokyuDt = ");
        sb.append(sikenYokyuDt);
        sb.append(", sikenEndDt = ");
        sb.append(sikenEndDt);
        sb.append(", sikenkmCd = ");
        sb.append(sikenkmCd);
        sb.append(", sikenkbCd = ");
        sb.append(sikenkbCd);
        sb.append(", keihoSmjmFlg = ");
        sb.append(keihoSmjmFlg);
        sb.append(", keihoMjmFlg = ");
        sb.append(keihoMjmFlg);
        sb.append(", keihoTeimFlg = ");
        sb.append(keihoTeimFlg);
        sb.append(", keihoMnmFlg = ");
        sb.append(keihoMnmFlg);
        sb.append(", keihoMjbFlg = ");
        sb.append(keihoMjbFlg);
        sb.append(", keihoMnbFlg = ");
        sb.append(keihoMnbFlg);
        sb.append(", keihodtHaSbt = ");
        sb.append(keihodtHaSbt);
        sb.append(", keihodtFuSbt = ");
        sb.append(keihodtFuSbt);
        sb.append(", kaketukeNm = ");
        sb.append(kaketukeNm);
        sb.append(", sisnkaiTaNm = ");
        sb.append(sisnkaiTaNm);
        sb.append(", billTaNm = ");
        sb.append(billTaNm);
        sb.append(", alarmPattern = ");
        sb.append(alarmPattern);
        // CWK2-0040SI4 修正開始
//        sb.append(", sindan1 = ");
//        sb.append(sindan1);
        sb.append(", sindan2 = ");
        sb.append(sindan2);
        // CWK2-0040SI4 修正終了
        sb.append(", relatedFileList = ");
        sb.append(relatedFileList);
        sb.append(", renHaisnSbtNm = ");
        sb.append(renHaisnSbtNm);
        sb.append(", soshinNm = ");
        sb.append(soshinNm);
        sb.append(", autoKbnNm = ");
        sb.append(autoKbnNm);
        sb.append(", sitenRid = ");
        sb.append(sitenRid);
        sb.append(", eigyoRid = ");
        sb.append(eigyoRid);
        sb.append(", scRid = ");
        sb.append(scRid);
        sb.append(", billRid = ");
        sb.append(billRid);
        sb.append(", sisnkaiBkRid = ");
        sb.append(sisnkaiBkRid);
        sb.append(", sisnkaiSoRid = ");
        sb.append(sisnkaiSoRid);
        sb.append(", sisnjgshRid = ");
        sb.append(sisnjgshRid);
        sb.append(", taiouSotiSbtCd = ");
        sb.append(taiouSotiSbtCd);
        sb.append(", keihoMskrFlg = ");
        sb.append(keihoMskrFlg);
        // CWK2-0066SI4 修正開始
        sb.append(", sortKey = ");
        sb.append(sortKey);
        // CWK2-0066SI4 修正終了
        // CWK2-0040SI4 修正開始
        sb.append(", floorTaNm = ");
        sb.append(floorTaNm);
        sb.append(", koSotiId = ");
        sb.append(koSotiId);
        sb.append(", koSotiNm1 = ");
        sb.append(koSotiNm1);
        sb.append(", koSotiNm2 = ");
        sb.append(koSotiNm2);
        sb.append(", koGoki = ");
        sb.append(koGoki);
        sb.append(", koSotignNm = ");
        sb.append(koSotignNm);
        sb.append(", koSotisbtNm = ");
        sb.append(koSotisbtNm);
        // CWK2-0040SI4 修正終了
        // v2_2-33 追加開始
        sb.append(", keihoIdRecv = ");
        sb.append(keihoIdRecv);
        sb.append(", unitSuRecv = ");
        sb.append(unitSuRecv);
        sb.append(", heHuFlgRecv = ");
        sb.append(heHuFlgRecv);
        sb.append(", sinsetuFlgRecv = ");
        sb.append(sinsetuFlgRecv);
        sb.append(", tidenmskFlgRecv = ");
        sb.append(tidenmskFlgRecv);
        sb.append(", tidenmskcFlgRecv = ");
        sb.append(tidenmskcFlgRecv);
        sb.append(", keihoMskFlgRecv = ");
        sb.append(keihoMskFlgRecv);
        sb.append(", keihoMskcFlgRecv = ");
        sb.append(keihoMskcFlgRecv);
        sb.append(", bkeiFlgRecv = ");
        sb.append(bkeiFlgRecv);
        sb.append(", resikenFlgRecv = ");
        sb.append(resikenFlgRecv);
        sb.append(", sikenFlgRecv = ");
        sb.append(sikenFlgRecv);
        sb.append(", ensikenFlgRecv = ");
        sb.append(ensikenFlgRecv);
        sb.append(", tushincFlgRecv = ");
        sb.append(tushincFlgRecv);
        sb.append(", houdenFlgRecv = ");
        sb.append(houdenFlgRecv);
        sb.append(", shindanGRecv = ");
        sb.append(shindanGRecv);
        sb.append(", keisokuGidRecv = ");
        sb.append(keisokuGidRecv);
       // v2_2-33 追加終了

        return sb.toString();
    }
}

/*
 * $Log: EventHistorySrchDataBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

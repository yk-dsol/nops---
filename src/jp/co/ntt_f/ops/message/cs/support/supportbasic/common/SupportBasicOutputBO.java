package jp.co.ntt_f.ops.message.cs.support.supportbasic.common;

import java.sql.Timestamp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 対応情報詳細のレスポンスBOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/04/25 CWK2-0141SP 対応。
 *            2006/06/05 CWK2-0160SI4 対応。
 *            2007/01/12 v2_2-32 変更。</p>
 * <p>Copyright(c) 2005,2006,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 宋 万発 初版
 * @author 2006/04/25 内海 淳 CWK2-0141SP 対応
 * @author 2006/06/05 山中 泉 CWK2-0160SI4 対応
 * @author 2007/01/12 田中 正晃 v2_2-32 変更
 */
public class SupportBasicOutputBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportBasicOutputBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 対応基本IDです。
     */
    private long taiouId = NullValueConstants.LONG_NULL;

    /**
     * 対応履歴IDです。
     */
    private long taiouRid = NullValueConstants.LONG_NULL;

    /**
     * 対応番号です。
     */
    private String taiouNo;

    /**
     * 情報種別CDです。
     */
    private int johosbtCd = NullValueConstants.INT_NULL;

    /**
     * 情報区分CDです。
     */
    private int johokbnCd = NullValueConstants.INT_NULL;

    /**
     * 対応状態CDです。
     */
    private int taiouJyoutai = NullValueConstants.INT_NULL;

    /**
     * 対応状態名称です。
     */
    private String taiouJyoutaiNm;

    /**
     * 対応中フラグです。
     */
    private int taiocyuFlg = NullValueConstants.INT_NULL;

    /**
     * 故障カード有無フラグです。
     */
    private int tcardUmFlg = NullValueConstants.INT_NULL;

    /**
     * 故障カード有無フラグ名称です。
     */
    private String tcardUmFlgNm;

    /**
     * 対応優先CDです。
     */
    private int taiouYusenCd = NullValueConstants.INT_NULL;

    /**
     * 対応優先名称です。
     */
    private String taiouYusenNm;

    /**
     * 情報公開フラグです。
     */
    private int johosbtFlg = NullValueConstants.INT_NULL;

    /**
     * 情報公開フラグ名称です。
     */
    private String johosbtFlgNm;

    /**
     * 発行者ブロック支店CDです。
     */
    private int haSitenCd = NullValueConstants.INT_NULL;

    /**
     * 会社名(対応発行)です。
     */
    private String taiouHakkouKnm;

    /**
     * 部署名(対応発行)です。
     */
    private String taiouHakkouBnm;

    /**
     * ユーザIDです。
     */
    private String userId;

    /**
     * 担当者(対応発行)です。
     */
    private String taiouHakkouNm;

    /**
     * 発行者ユーザ区分CDです。
     */
    private int haUserkbnCd = NullValueConstants.INT_NULL;

    /**
     * 対応発行日時です。
     */
    private Timestamp taiouHakkouMdt;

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
     * 対応完了日時です。
     */
    private Timestamp taiouKanMdt;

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
     * 資産管理事業本部CDです。
     */
    private int sisnjghbCd = NullValueConstants.INT_NULL;

    /**
     * 資産管理事業部CDです。
     */
    private int sisnjgbuCd = NullValueConstants.INT_NULL;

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
     * 警報継続中フラグです。
     */
    private int keizokuFlg = NullValueConstants.INT_NULL;

    /**
     * 発生日時です。
     */
    private Timestamp hatuDt;

    /**
     * 警報日時識別(発生)です。
     */
    private int keihodtHaSbt = NullValueConstants.INT_NULL;

    /**
     * 復旧日時です。
     */
    private Timestamp hukuDt;

    /**
     * 警報日時識別(復旧)です。
     */
    private int keihodtFuSbt = NullValueConstants.INT_NULL;

    /**
     * 警報IDです。
     */
    private long keihoId = NullValueConstants.LONG_NULL;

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
     * 特定作業フラグです。
     */
    private int tokuteiFlg = NullValueConstants.INT_NULL;

    /**
     * 停電原因CDです。
     */
    private int tidenGeinCd = NullValueConstants.INT_NULL;

    /**
     * 停電原因です。
     */
    private String tidenGein = null;

    /**
     * 0報連絡状態CDです。
     */
    private int zerohouCd = NullValueConstants.INT_NULL;

    /**
     * 0報･終報連絡必要数です。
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

    /**
     * SC引継ぎフラグです。
     */
    private int scHikitugiFlg = NullValueConstants.INT_NULL;

    /**
     * SC引継ぎフラグ名称です。
     */
    private String scHikitugiFlgNm;

    /**
     * 集計区分です。
     */
    private String syukeiKbn;

    /**
     * 記事(400)です。
     */
    private String kiji400;

    /**
     * 情報区分名称です。
     */
    private String johokbnNm;

    /**
     * 情報種別名称です。
     */
    private String johosbtNm;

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
     * エンジン有無です。
     */
    private int engineFlg = NullValueConstants.INT_NULL;

    /**
     * エンジン有無名称です。
     */
    private String engineFlgNm;

    /**
     * 資産管理会社名称です（ビル）。
     */
    private String sisnkaiNm;

    /**
     * ビルランク名称です。
     */
    private String blrankNm;

    /**
     * 警報共有フラグです。
     */
    private int kyoyuFlg = NullValueConstants.INT_NULL;

    /**
     * 警報共有フラグ名称です。
     */
    private String kyoyuFlgNm;

    /**
     * 設備群ＣＤです。
     */
    private int sotignCd = NullValueConstants.INT_NULL;

    /**
     * 設備群名称です。
     */
    private String sotignNm;

    /**
     * 設備種別群ＣＤです。
     */
    private int sotisbtCd = NullValueConstants.INT_NULL;

    /**
     * 設備種別群名称です。
     */
    private String sotisbtNm;

    /**
     * 資産管理会社ＣＤ（ビル）です。
     */
    private int sisnkaiCd = NullValueConstants.INT_NULL;

    //CWK2-0141SP 追加開始
    /**
     * ＯＰＣ表示フラグです。
     */
    private int opcHyoujiFlg = NullValueConstants.INT_NULL;
    //CWK2-0141SP 追加終了

    // v2_2-32 追加開始
    /**
     * ＯＰＣ表示名称です。
     */
    private String opcHyoujiNm;

    // v2_2-32 追加終了
    // CWK2-0160SI4 追加開始
    /**
     * 機器品名CDです。
     */
    private long kikiCd = NullValueConstants.LONG_NULL;
    // CWK2-0160SI4 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SupportBasicOutputBO() {
        super();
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
     * <p>[概 要] 対応状態CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応状態CD
     */
    public int getTaiouJyoutai() {
        return taiouJyoutai;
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
     * <p>[概 要] 対応中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応中フラグ
     */
    public int getTaiocyuFlg() {
        return taiocyuFlg;
    }

    /**
     * <p>[概 要] 対応中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiocyuFlg 対応中フラグ
     */
    public void setTaiocyuFlg(int newTaiocyuFlg) {
        taiocyuFlg = newTaiocyuFlg;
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
     * <p>[概 要] 故障カード有無フラグ名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 故障カード有無フラグ名称
     */
    public String getTcardUmFlgNm() {
        return tcardUmFlgNm;
    }

    /**
     * <p>[概 要] 故障カード有無フラグ名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTcardUmFlgNm 故障カード有無フラグ名称
     */
    public void setTcardUmFlgNm(String newTcardUmFlgNm) {
        tcardUmFlgNm = newTcardUmFlgNm;
    }

    /**
     * <p>[概 要] 対応優先CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応優先CD
     */
    public int getTaiouYusenCd() {
        return taiouYusenCd;
    }

    /**
     * <p>[概 要] 対応優先CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouYusenCd 対応優先CD
     */
    public void setTaiouYusenCd(int newTaiouYusenCd) {
        taiouYusenCd = newTaiouYusenCd;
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
     * <p>[概 要] 情報公開フラグ名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報公開フラグ名称
     */
    public String getJohosbtFlgNm() {
        return johosbtFlgNm;
    }

    /**
     * <p>[概 要] 情報公開フラグ名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newJohosbtFlgNm 情報公開フラグ名称
     */
    public void setJohosbtFlgNm(String newJohosbtFlgNm) {
        johosbtFlgNm = newJohosbtFlgNm;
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
     * <p>[概 要] 資産管理事業本部CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業本部CD
     */
    public int getSisnjghbCd() {
        return sisnjghbCd;
    }

    /**
     * <p>[概 要] 資産管理事業本部CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjghbCd 資産管理事業本部CD
     */
    public void setSisnjghbCd(int newSisnjghbCd) {
        sisnjghbCd = newSisnjghbCd;
    }

    /**
     * <p>[概 要] 資産管理事業部CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業部CD
     */
    public int getSisnjgbuCd() {
        return sisnjgbuCd;
    }

    /**
     * <p>[概 要] 資産管理事業部CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjgbuCd 資産管理事業部CD
     */
    public void setSisnjgbuCd(int newSisnjgbuCd) {
        sisnjgbuCd = newSisnjgbuCd;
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
     * <p>[概 要] 警報継続中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報継続中フラグ
     */
    public int getKeizokuFlg() {
        return keizokuFlg;
    }

    /**
     * <p>[概 要] 警報継続中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeizokuFlg 警報継続中フラグ
     */
    public void setKeizokuFlg(int newKeizokuFlg) {
        keizokuFlg = newKeizokuFlg;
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
     * <p>[概 要] 特定作業フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 特定作業フラグ
     */
    public int getTokuteiFlg() {
        return tokuteiFlg;
    }

    /**
     * <p>[概 要] 特定作業フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTokuteiFlg 特定作業フラグ
     */
    public void setTokuteiFlg(int newTokuteiFlg) {
        tokuteiFlg = newTokuteiFlg;
    }

    /**
     * <p>[概 要] 停電原因CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電原因CD
     */
    public int getTidenGeinCd() {
        return tidenGeinCd;
    }

    /**
     * <p>[概 要] 停電原因CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTidenGeinCd 停電原因CD
     */
    public void setTidenGeinCd(int newTidenGeinCd) {
        tidenGeinCd = newTidenGeinCd;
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
     * @param newStr 停電原因
     */
    public void setTidenGein(String newStr) {
        tidenGein = newStr;
    }

    /**
     * <p>[概 要] 0報連絡状態CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 0報連絡状態CD
     */
    public int getZerohouCd() {
        return zerohouCd;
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
     * <p>[概 要] 電力会社連絡状態CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電力会社連絡状態CD
     */
    public int getRenDenCd() {
        return renDenCd;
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
     * <p>[概 要] 駆付状態CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 駆付状態CD
     */
    public int getKaketukeCd() {
        return kaketukeCd;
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
     * <p>[概 要] 修理措置状態CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 修理措置状態CD
     */
    public int getSyuuriCd() {
        return syuuriCd;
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
     * <p>[概 要] 最終検査状態CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最終検査状態CD
     */
    public int getEknsaCd() {
        return eknsaCd;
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
     * <p>[概 要] 終報連絡状態CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 終報連絡状態CD
     */
    public int getRenEndCd() {
        return renEndCd;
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
     * <p>[概 要] SC引継ぎフラグ名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return SC引継ぎフラグ名称
     */
    public String getScHikitugiFlgNm() {
        return scHikitugiFlgNm;
    }

    /**
     * <p>[概 要] SC引継ぎフラグ名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScHikitugiFlgNm SC引継ぎフラグ名称
     */
    public void setScHikitugiFlgNm(String newScHikitugiFlgNm) {
        scHikitugiFlgNm = newScHikitugiFlgNm;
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
     * <p>[概 要] エンジン有無名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エンジン有無名称
     */
    public String getEngineFlgNm() {
        return engineFlgNm;
    }

    /**
     * <p>[概 要] エンジン有無名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEngineFlgNm エンジン有無名称
     */
    public void setEngineFlgNm(String newEngineFlgNm) {
        engineFlgNm = newEngineFlgNm;
    }

    /**
     * <p>[概 要] 資産管理会社名称（ビル）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社名称（ビル）
     */
    public String getSisnkaiNm() {
        return sisnkaiNm;
    }

    /**
     * <p>[概 要] 資産管理会社名称（ビル）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiNm 資産管理会社名称（ビル）
     */
    public void setSisnkaiNm(String newSisnkaiNm) {
        sisnkaiNm = newSisnkaiNm;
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
     * <p>[概 要] 設備種別群名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotisbtNm 設備種別群名称
     */
    public void setSotisbtNm(String newSotisbtNm) {
        sotisbtNm = newSotisbtNm;
    }

    /**
     * <p>[概 要] 資産管理会社CD（ビル）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社CD（ビル）
     */
    public int getSisnkaiCd() {
        return sisnkaiCd;
    }

    /**
     * <p>[概 要] 資産管理会社CD（ビル）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiCd 資産管理会社CD（ビル）
     */
    public void setSisnkaiCd(int newSisnkaiCd) {
        sisnkaiCd = newSisnkaiCd;
    }

    //CWK2-0141SP 追加開始
    /**
     * <p>[概 要] ＯＰＣ表示フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0141SP対応により追加。</p>
     * @return ＯＰＣ表示フラグ
     */
    public int getOpcHyoujiFlg() {
        return opcHyoujiFlg;
    }
    //CWK2-0141SP 追加終了

    //CWK2-0141SP 追加開始
    /**
     * <p>[概 要] ＯＰＣ表示フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0141SP対応により追加。</p>
     * @param newOpcHyoujiFlg ＯＰＣ表示フラグ
     */
    public void setOpcHyoujiFlg(int newOpcHyoujiFlg) {
        opcHyoujiFlg = newOpcHyoujiFlg;
    }
    //CWK2-0141SP 追加終了

    /**
     * <p>[概 要] ＯＰＣ表示名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-32 追加。</p>
     * @return ＯＰＣ表示名称
     */
    public String getOpcHyoujiNm() {
        return opcHyoujiNm;
    }

    /**
     * <p>[概 要] ＯＰＣ表示名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-32 追加。</p>
     * @param newOpcHyoujiNm ＯＰＣ表示フラグ
     */
    public void setOpcHyoujiNm(String newOpcHyoujiNm) {
        opcHyoujiNm = newOpcHyoujiNm;
    }

    // CWK2-0160SI4 追加開始
    /**
     * <p>[概 要] 機器品名CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機器品名CD
     */
    public long getKikiCd() {
        return kikiCd;
    }

    /**
     * <p>[概 要] 機器品名CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKikiCd 機器品名CD
     */
    public void setKikiCd(long newKikiCd) {
        kikiCd = newKikiCd;
    }
    // CWK2-0160SI4　追加終了

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());
        sb.append(", taiouId = ").append(taiouId);
        sb.append(", taiouRid = ").append(taiouRid);
        sb.append(", taiouNo = ").append(taiouNo);
        sb.append(", johosbtCd = ").append(johosbtCd);
        sb.append(", johokbnCd = ").append(johokbnCd);
        sb.append(", taiouJyoutai = ").append(taiouJyoutai);
        sb.append(", taiocyuFlg = ").append(taiocyuFlg);
        sb.append(", tcardUmFlg = ");
        sb.append(tcardUmFlg);
        sb.append(", tcardUmFlgNm = ");
        sb.append(tcardUmFlgNm);
        sb.append(", taiouYusenCd = ");
        sb.append(taiouYusenCd);
        sb.append(", johosbtFlg = ");
        sb.append(johosbtFlg);
        sb.append(", johosbtFlgNm = ");
        sb.append(johosbtFlgNm);
        sb.append(", haSitenCd = ");
        sb.append(haSitenCd);
        sb.append(", taiouHakkouKnm = ");
        sb.append(taiouHakkouKnm);
        sb.append(", taiouHakkouBnm = ");
        sb.append(taiouHakkouBnm);
        sb.append(", userId = ");
        sb.append(userId);
        sb.append(", taiouHakkouNm = ");
        sb.append(taiouHakkouNm);
        sb.append(", haUserkbnCd = ");
        sb.append(haUserkbnCd);
        sb.append(", taiouHakkouMdt = ");
        sb.append(taiouHakkouMdt);
        sb.append(", taiouEndKnm = ");
        sb.append(taiouEndKnm);
        sb.append(", taiouEndBnm = ");
        sb.append(taiouEndBnm);
        sb.append(", taiouEndNm = ");
        sb.append(taiouEndNm);
        sb.append(", taiouKanMdt = ");
        sb.append(taiouKanMdt);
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
        sb.append(", sisnjghbCd = ");
        sb.append(sisnjghbCd);
        sb.append(", sisnjgbuCd = ");
        sb.append(sisnjgbuCd);
        sb.append(", sisnjgshCd = ");
        sb.append(sisnjgshCd);
        sb.append(", sisnjgshRid = ");
        sb.append(sisnjgshRid);
        sb.append(", sisnjgshNm = ");
        sb.append(sisnjgshNm);
        sb.append(", unitSu = ");
        sb.append(unitSu);
        sb.append(", keizokuFlg = ");
        sb.append(keizokuFlg);
        sb.append(", hatuDt = ");
        sb.append(hatuDt);
        sb.append(", keihodtHaSbt = ");
        sb.append(keihodtHaSbt);
        sb.append(", hukuDt = ");
        sb.append(hukuDt);
        sb.append(", keihodtFuSbt = ");
        sb.append(keihodtFuSbt);
        sb.append(", keihoId = ");
        sb.append(keihoId);
        sb.append(", keihouCd = ");
        sb.append(keihouCd);
        sb.append(", keihouTaNm = ");
        sb.append(keihouTaNm);
        sb.append(", keihousbtCd = ");
        sb.append(keihousbtCd);
        sb.append(", keihousbtNm = ");
        sb.append(keihousbtNm);
        sb.append(", keihoSibtCd = ");
        sb.append(keihoSibtCd);
        sb.append(", keihoSistCd = ");
        sb.append(keihoSistCd);
        sb.append(", taioubunruiCd = ");
        sb.append(taioubunruiCd);
        sb.append(", taioubunruiNm = ");
        sb.append(taioubunruiNm);
        sb.append(", tokuteiFlg = ");
        sb.append(tokuteiFlg);
        sb.append(", tidenGeinCd = ");
        sb.append(tidenGeinCd);
        sb.append(", tidenGein = ");
        sb.append(tidenGein);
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
        sb.append(", scHikitugiFlg = ");
        sb.append(scHikitugiFlg);
        sb.append(", syukeiKbn = ");
        sb.append(syukeiKbn);
        sb.append(", kiji400 = ");
        sb.append(kiji400);
        sb.append(", kyoyuFlg = ");
        sb.append(kyoyuFlg);
        sb.append(", kyoyuFlgNm = ");
        sb.append(kyoyuFlgNm);
        sb.append(", johokbnNm = ");
        sb.append(johokbnNm);
        sb.append(", johosbtNm = ");
        sb.append(johosbtNm);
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
        sb.append(", engineFlg = ");
        sb.append(engineFlg);
        sb.append(", engineFlgNm = ");
        sb.append(engineFlgNm);
        sb.append(", sisnkaiSoCd = ");
        sb.append(", sotignCd = ");
        sb.append(sotignCd);
        sb.append(", sotisbtCd = ");
        sb.append(sotisbtCd);
        //CWK2-0141SP 追加開始
        sb.append(", opcHyoujiFlg = ");
        sb.append(opcHyoujiFlg);
        //CWK2-0141SP 追加終了
        //CWK2-0160SI4 追加開始
        sb.append(", kikiCd = ");
        sb.append(kikiCd);
        //CWK2-0160SI4 追加終了
        // v2_2-32 追加開始
        sb.append(", opcHyoujiNm = ");
        sb.append(opcHyoujiNm);
        // v2_2-32 追加終了
        return sb.toString();

    }


}

/*
 * $Log: SupportBasicOutputBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

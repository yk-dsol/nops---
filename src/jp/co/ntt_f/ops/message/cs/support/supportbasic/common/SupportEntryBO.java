package jp.co.ntt_f.ops.message.cs.support.supportbasic.common;

import java.sql.Timestamp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 対応基本TBL登録･更新,対応履歴登録・更新用BOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/3/29 CWK2-0122 SI4 対応。
 *            2006/07/25 CWK2-0004MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 俊輝 初版
 * @author 2006/3/29 武正 貴嗣 CWK2-0122 SI4 対応
 * @author 2006/07/25 内海 淳 CWK2-0004MA 対応
 */
public class SupportEntryBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportEntryBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 東西OPC識別CDです。
     */
    private int opcSbtCd = NullValueConstants.INT_NULL;

    /**
     * 対応基本IDです。
     */
    private long taiouId = NullValueConstants.LONG_NULL;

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
     * 対応中フラグです。
     */
    private int taiocyuFlg = NullValueConstants.INT_NULL;

    /**
     * 故障カード有無フラグです。
     */
    private int tcardUmFlg = NullValueConstants.INT_NULL;

    /**
     * 対応優先CDです。
     */
    private int taiouYusenCd = NullValueConstants.INT_NULL;

    /**
     * 情報公開フラグです。
     */
    private int johosbtFlg = NullValueConstants.INT_NULL;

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
     * 県域支店CDです。
     */
    private int eigyoCd = NullValueConstants.INT_NULL;

    /**
     * サービスセンタCDです。
     */
    private int scCd = NullValueConstants.INT_NULL;

    //CWK2-0004MA 追加開始
    /**
     * ブロック支店履歴ＩＤです。
     */
    private long sitenRid = NullValueConstants.LONG_NULL;
    //CWK2-0004MA 追加終了

    //CWK2-0004MA 追加開始
    /**
     * 県域支店履歴ＩＤです。
     */
    private long eigyoRid = NullValueConstants.LONG_NULL;
    //CWK2-0004MA 追加終了

    //CWK2-0004MA 追加開始
    /**
     * サービスセンタ履歴IDです。
     */
    private long scRid = NullValueConstants.LONG_NULL;
    //CWK2-0004MA 追加終了

    /**
     * ビルIDです。
     */
    private String billId;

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
    private int taiouSotiSbtCd = NullValueConstants.INT_NULL;

    /**
     * 監視装置IDです。
     */
    private String sotiId;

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
     * 資産管理会社CD(装置･混在)です。
     */
    private int sisnkaiSotaCd = NullValueConstants.INT_NULL;

    /**
     * 資産管理会社名称(混在)です。
     */
    private String sisnkaiTaNm;

    /**
     * 資産管理事業所CDです。
     */
    private int sisnjgshCd = NullValueConstants.INT_NULL;

    /**
     * 資産管理事業所名称です。
     */
    private String sisnjgshNm;

    /**
     * 発生日時です。
     */
    private Timestamp hatuDt;

    /**
     * 復旧日時です。
     */
    private Timestamp hukuDt;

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
     * 警報識別ＣＤです。
     */
    private int keihoSibtCd = NullValueConstants.INT_NULL;

    /**
     * 警報識別詳細ＣＤです。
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
     * 停電原因CDです。
     */
    private int tidenGeinCd = NullValueConstants.INT_NULL;

    /**
     * SC引継ぎフラグです。
     */
    private int scHikitugiFlg = NullValueConstants.INT_NULL;

    /**
     * 集計区分です。
     */
    private String syukeiKbn;

    /**
     * 記事(400)です。
     */
    private String kiji400;

    /**
     * レコード更新日時です。
     */
    private Timestamp recTimestamp;

    /**
     * レコード更新者です。
     */
    private String recUpdateId;

//////////////////メーカ公開///////////////////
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

//////////////////FDC///////////////////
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

////////対応履歴//////////////////
    /**
     * 対応履歴IDです。
     */
    private long taiouRid = NullValueConstants.LONG_NULL;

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
     * 発生･復旧フラグです。
     */
    private int heHuFlg = NullValueConstants.INT_NULL;

    /**
     * 連絡･情報配信履歴IDです。
     */
    private long renHaisnSId = NullValueConstants.LONG_NULL;

    /**
     * NG要因です。
     */
    private String ngYouin;

    ////////添付ファイル////////////
    /**
     * 関連ファイル情報数です。
     */
    private int tempFileNum = NullValueConstants.INT_NULL;

    /**
     * 関連ファイル追加・削除情報です。
     */
    private String[] tempFileName = null;

    /**
     * 関連ファイル追加・削除フラグです。
     */
    private String[] tempFileFlg = null;

    /**
     * 関連ファイルコンテンツです。
     */
    private byte[][] tempFile = null;

    /**
     * 関連ファイル履歴IDです。
     */
    private long[] tempFileRid = null;

    // CWK2-0122SI4 修正開始
    /**
     * 関連ファイル追加・削除パスです。
     */
    private String[] tempFilePath = null;

    /**
     * 設備監視システムの対応登録・更新フラグです。
     */
    private boolean relatedFileFlg = false;
    // CWK2-0122SI4 修正終了
    // 表示用項目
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
     * 資産管理会社履歴ID(ビル)です。
     */
    private long sisnkaiBkRid = NullValueConstants.LONG_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SupportEntryBO() {
        super();
    }

    /**
     * <p>[概 要] 東西OPC識別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西OPC識別CD
     */
    public int getOpcSbtCd() {
        return opcSbtCd;
    }

    /**
     * <p>[概 要] 東西OPC識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpcSbtCd 東西OPC識別CD
     */
    public void setOpcSbtCd(int newOpcSbtCd) {
        this.opcSbtCd = newOpcSbtCd;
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

    //CWK2-0004MA 追加開始
    /**
     * <p>[概 要] ブロック支店履歴ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店履歴ＩＤ
     */
    public long getSitenRid() {
        return sitenRid;
    }
    //CWK2-0004MA 追加終了

    //CWK2-0004MA 追加開始
    /**
     * <p>[概 要] ブロック支店履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenRid ブロック支店履歴ＩＤ
     */
    public void setSitenRid(long newSitenRid) {
        sitenRid = newSitenRid;
    }
    //CWK2-0004MA 追加終了

    //CWK2-0004MA 追加開始
    /**
     * <p>[概 要] 県域支店履歴ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店履歴ＩＤ
     */
    public long getEigyoRid() {
        return eigyoRid;
    }
    //CWK2-0004MA 追加終了

    //CWK2-0004MA 追加開始
    /**
     * <p>[概 要] 県域支店履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoRid 県域支店履歴ＩＤ
     */
    public void setEigyoRid(long newEigyoRid) {
        eigyoRid = newEigyoRid;
    }
    //CWK2-0004MA 追加終了

    //CWK2-0004MA 追加開始
    /**
     * <p>[概 要] サービスセンタ履歴ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタ履歴ＩＤ
     */
    public long getScRid() {
        return scRid;
    }
    //CWK2-0004MA 追加終了

    //CWK2-0004MA 追加開始
    /**
     * <p>[概 要] サービスセンタ履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScRid サービスセンタ履歴ＩＤ
     */
    public void setScRid(long newScRid) {
        scRid = newScRid;
    }
    //CWK2-0004MA 追加終了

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
     * <p>[概 要] 対応装置種別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応装置種別CD
     */
    public int getTaiouSotiSbtCd() {
        return taiouSotiSbtCd;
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
     * <p>[概 要] 警報識別ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報識別ＣＤ
     */
    public int getKeihoSibtCd() {
        return keihoSibtCd;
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
     * <p>[概 要] 警報識別詳細ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報識別詳細ＣＤ
     */
    public int getKeihoSistCd() {
        return keihoSistCd;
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
     * <p>[概 要] SC引継ぎフラグを取得します。</p>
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
     * @param value SC引継ぎフラグ
     */
    public void setScHikitugiFlg(int value) {
        scHikitugiFlg = value;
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
     * <p>[概 要] レコード更新日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return レコード更新日時
     */
    public Timestamp getRecTimestamp() {
        return recTimestamp;
    }

    /**
     * <p>[概 要] レコード更新日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRecTimestamp レコード更新日時
     */
    public void setRecTimestamp(Timestamp newRecTimestamp) {
        recTimestamp = newRecTimestamp;
    }

    /**
     * <p>[概 要] レコード更新者を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return レコード更新者
     */
    public String getRecUpdateId() {
        return recUpdateId;
    }

    /**
     * <p>[概 要] レコード更新者を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRecUpdateId レコード更新者
     */
    public void setRecUpdateId(String newRecUpdateId) {
        recUpdateId = newRecUpdateId;
    }

    /**
     * <p>[概 要] メーカ公開(情報数)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メーカ公開(情報数)
     */
    public long getMakerNum() {
        return makerNum;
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
     * <p>[概 要] メーカ公開(区分フラグ)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メーカ公開(区分フラグ)
     */
    public int[] getMakerKbnFlg() {
        return makerKbnFlg;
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
     * <p>[概 要] メーカ公開(メーカ名CD)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メーカ公開(メーカ名CD)
     */
    public int[] getMakerCd() {
        return makerCd;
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
     * <p>[概 要] メーカ公開(メーカ名称)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メーカ公開(メーカ名称)
     */
    public String[] getMakerNm() {
        return makerNm;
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
     * <p>[概 要] FDC(情報数)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return FDC(情報数)
     */
    public int getFdcInfoNum() {
        return fdcInfoNum;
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
     * <p>[概 要] FDC(区分フラグ)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return FDC(区分フラグ)
     */
    public int[] getFdcCd() {
        return fdcCd;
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
     * <p>[概 要] FDC(FDC番号)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return FDC(FDC番号)
     */
    public String[] getCardNo() {
        return cardNo;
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
     * <p>[概 要] FDC(SOPHIA故障カードID)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return FDC(SOPHIA故障カードID)
     */
    public String[] getSophiaCardNo() {
        return sophiaCardNo;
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
     * <p>[概 要] FDC(故障カードID)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return FDC(故障カードID)
     */
    public long[] getFdcId() {
        return fdcId;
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

    ////////添付ファイル////////////
    /**
     * <p>[概 要] 関連ファイル情報数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 関連ファイル情報数
     */
    public int getTempFileNum() {
        return tempFileNum;
    }

    /**
     * <p>[概 要] 関連ファイル情報数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTempFileNum 関連ファイル情報数
     */
    public void setTempFileNum(int newTempFileNum) {
        tempFileNum = newTempFileNum;
    }

    /**
     * <p>[概 要] 関連ファイル追加・削除情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 関連ファイル追加・削除情報
     */
    public String[] getTempFileName() {
        return tempFileName;
    }

    /**
     * <p>[概 要] 関連ファイル追加・削除情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTempFileName 関連ファイル追加・削除情報
     */
    public void setTempFileName(String[] newTempFileName) {
        tempFileName = newTempFileName;
    }

    /**
     * <p>[概 要] 関連ファイル追加・削除フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 関連ファイル追加・削除フラグ
     */
    public String[] getTempFileFlg() {
        return tempFileFlg;
    }

    /**
     * <p>[概 要] 関連ファイル追加・削除フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTempFileFlg 関連ファイル追加・削除フラグ
     */
    public void setTempFileFlg(String[] newTempFileFlg) {
        tempFileFlg = newTempFileFlg;
    }

    /**
     * <p>[概 要] 関連ファイルコンテンツを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 関連ファイルコンテンツ
     */
    public byte[][] getTempFile() {
        return tempFile;
    }

    /**
     * <p>[概 要] 関連ファイルコンテンツを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTempFile 関連ファイルコンテンツ
     */
    public void setTempFile(byte[][] newTempFile) {
        tempFile = newTempFile;
    }

    /**
     * <p>[概 要] 関連ファイル履歴IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 関連ファイル履歴ID
     */
    public long[] getTempFileRid() {
        return tempFileRid;
    }

    /**
     * <p>[概 要] 関連ファイル履歴IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTempFileRid 関連ファイル履歴ID
     */
    public void setTempFileRid(long[] newTempFileRid) {
        tempFileRid = newTempFileRid;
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
     * <p>[概 要] 資産管理会社履歴ID(ビル)を取得します。</p>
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

    // CWK2-0122SI4 修正開始
    /**
     * <p>[概 要] 関連ファイル追加・削除パスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 関連ファイル追加・削除パス
     */
    public String[] getTempFilePath() {
        return tempFilePath;
    }

    /**
     * <p>[概 要] 関連ファイル追加・削除パスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTempFilePath 関連ファイル追加・削除パス
     */
    public void setTempFilePath(String[] newTempFilePath) {
        tempFilePath = newTempFilePath;
    }

    /**
     * <p>[概 要] 設備監視システムの対応登録・更新フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備監視システムの対応登録・更新フラグ
     */
    public boolean isRelatedFileFlg() {
        return relatedFileFlg;
    }

    /**
     * <p>[概 要] 設備監視システムの対応登録・更新フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRelatedFileFlg 設備監視システムの対応登録・更新フラグ
     */
    public void setRelatedFileFlg(boolean newRelatedFileFlg) {
        relatedFileFlg = newRelatedFileFlg;
    }
    // CWK2-0122SI4 修正終了

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());
        sb.append(", taiouId = ");
        sb.append(taiouId);
        sb.append(", taiouNo = ");
        sb.append(taiouNo);
        sb.append(", johosbtCd = ");
        sb.append(johosbtCd);
        sb.append(", johokbnCd = ");
        sb.append(johokbnCd);
        sb.append(", taiouJyoutai = ");
        sb.append(taiouJyoutai);
        sb.append(", taiocyuFlg = ");
        sb.append(taiocyuFlg);
        sb.append(", tcardUmFlg = ");
        sb.append(tcardUmFlg);
        sb.append(", taiouYusenCd = ");
        sb.append(taiouYusenCd);
        sb.append(", johosbtFlg = ");
        sb.append(johosbtFlg);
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
        sb.append(", eigyoCd = ");
        sb.append(eigyoCd);
        sb.append(", scCd = ");
        sb.append(scCd);
        //CWK2-0004MA 追加開始
        sb.append(", sitenRid = ");
        sb.append(sitenRid);
        sb.append(", eigyoRid = ");
        sb.append(eigyoRid);
        sb.append(", scRid = ");
        sb.append(scRid);
        //CWK2-0004MA 追加終了
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", billTaNm = ");
        sb.append(billTaNm);
        sb.append(", floorCd = ");
        sb.append(floorCd);
        sb.append(", floorTaNm = ");
        sb.append(floorTaNm);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", taiouSotNm = ");
        sb.append(taiouSotNm);
        sb.append(", sotNm2 = ");
        sb.append(sotNm2);
        sb.append(", goki = ");
        sb.append(goki);
        sb.append(", sisnkaiSotaCd = ");
        sb.append(sisnkaiSotaCd);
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
        sb.append(", tidenGeinCd = ");
        sb.append(tidenGeinCd);
        sb.append(", scHikitugiFlg = ");
        sb.append(scHikitugiFlg);
        sb.append(", syukeiKbn = ");
        sb.append(syukeiKbn);
        sb.append(", kiji400 = ");
        sb.append(kiji400);
        sb.append(", recTimestamp = ");
        sb.append(recTimestamp);
        sb.append(", recUpdateId = ");
        sb.append(recUpdateId);
        sb.append(", taiouRid = ");
        sb.append(taiouRid);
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
        sb.append(", jisya = ");
        sb.append(jisya);
        sb.append(", jibmn = ");
        sb.append(jibmn);
        sb.append(", taiouNm = ");
        sb.append(taiouNm);
        sb.append(", audiCompNm = ");
        sb.append(audiCompNm);
        sb.append(", audiBumnNm = ");
        sb.append(audiBumnNm);
        sb.append(", audiTaioTaNm = ");
        sb.append(audiTaioTaNm);
        sb.append(", audiTel = ");
        sb.append(audiTel);
        sb.append(", heHuFlg = ");
        sb.append(heHuFlg);
        sb.append(", renHaisnSId = ");
        sb.append(renHaisnSId);
        sb.append(", ngYouin = ");
        sb.append(ngYouin);
        sb.append(", ngYousisnkaiBkRidin = ");
        sb.append(sisnkaiBkRid);

        return sb.toString();

    }
}

/*
 * $Log: SupportEntryBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

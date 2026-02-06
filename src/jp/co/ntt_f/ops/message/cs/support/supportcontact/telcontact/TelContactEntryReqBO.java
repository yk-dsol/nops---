package jp.co.ntt_f.ops.message.cs.support.supportcontact.telcontact;

import java.sql.Timestamp;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;

/**
 * <p>[概 要] 電話送信時のリクエストBOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[履 歴] 2005/11/15 CWK2-0050PT 対応。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田尻 秀信
 */
public class TelContactEntryReqBO extends AbstractSupportRequestMsgBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TelContactEntryReqBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージIDです。
     */
    public static final String MESSAGE_ID = "BF2105";

    /**
     * 画面IDです。
     */
    private String gamenId;

    /**
     * 警報IDです。
     */
    private long keihoId = NullValueConstants.LONG_NULL;

    /**
     * ビルIDです。
     */
    private String billId;

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * 対応基本IDです。
     */
    private long taiouId = NullValueConstants.LONG_NULL;

    /**
     * 連絡先IDです。
     */
    private String renrakuId;

    /**
     * 連絡先区分です。
     */
    private int renrakuKbn = NullValueConstants.INT_NULL;

    /**
     * 連絡結果です。
     */
    private int renrakuKekka = NullValueConstants.INT_NULL;

    /**
     * 連絡・情報配信識別CD（０報、情報、終報連絡ラジオボタン押下状態）です。
     */
    private int renHaisnSbt = NullValueConstants.INT_NULL;

    /**
     * 連絡内容です。
     */
    private String renrakuText;

    /**
     * 連絡日時です。
     */
    private Timestamp renrakuDt;

    /**
     * 連絡先会社名称です。
     */
    private String renrakuCompNm;

    /**
     * 連絡先部署名称です。
     */
    private String renrakuBumnNm;

    /**
     * 連絡先担当者名です。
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
     * 対応元担当者名称です。
     */
    private String taioumotoNm;

    /**
     * 実行者会社名称です。
     */
    private String jikkouCompNm;

    /**
     * 実行者部署名称です。
     */
    private String jikkouBumnNm;

    /**
     * 実行者名称です。
     */
    private String jikkouNm;

    /**
     * メーカ名CDです。
     */
    private int makerCd = NullValueConstants.INT_NULL;

    /**
     * メーカ連絡先CDです。
     */
    private int makerrenCd = NullValueConstants.INT_NULL;

    /**
     * 連絡先電話番号です。
     */
    private String telNumber;

    /**
     * ０報連絡優先順位です。
     */
    private int yusenJun = NullValueConstants.INT_NULL;

    /**
     * NG要因です。
     */
    private String ngYouinCd;

    /**
     * ０報・終報連絡必要数です。
     */
    private int zerohouSu = NullValueConstants.INT_NULL;

    /**
     * ０報連絡終了数です。
     */
    private int zerohouE = NullValueConstants.INT_NULL;

    /**
     * 終報連絡終了数です。
     */
    private int renEndE = NullValueConstants.INT_NULL;

    /**
     * 対応状態です。
     */
    private int taiouJyoutai = NullValueConstants.INT_NULL;

    /**
     * 対応画面フラグです。
     */
    private boolean taiouGamenFlg = true;

    /**
     * 端末種別名称です。
     */
    private String termKindName = null;

    /**
     * 連絡・情報配信履歴ＩＤです。
     */
    private long renHaisnSId = NullValueConstants.LONG_NULL;

    /**
     * 発行者ブロック支店CDです。
     */
    private int haSitenCd = NullValueConstants.INT_NULL;

    /**
     * 発行者ユーザ区分CDです。
     */
    private int haUserKbnCd = NullValueConstants.INT_NULL;

    /**
     * ブロック支店ＣＤです。
     */
    private int sitenCd = NullValueConstants.INT_NULL;

    /**
     * 県域支店ＣＤです。
     */
    private int eigyoCd = NullValueConstants.INT_NULL;

    /**
     * サービスセンタＣＤです。
     */
    private int scCd = NullValueConstants.INT_NULL;

    /**
     * 設置フロアＣＤです。
     */
    private int floorCd = NullValueConstants.INT_NULL;

    /**
     * 資産管理会社ＣＤです。
     */
    private int sisnkaiCd = NullValueConstants.INT_NULL;

    /**
     * ビル名称（混在）です。
     */
    private String billTaNm = null;

    /**
     * 設置フロア名称です。
     */
    private String floorNm = null;

    /**
     * 設置フロア名称（混在）です。
     */
    private String floorTaNm = null;

    /**
     * 資産管理会社ＣＤ（装置・混在）です。
     */
    private int sisnkaiSotaCd = NullValueConstants.INT_NULL;

    /**
     * 資産管理会社名称（混在）です。
     */
    private String sisnkaiTaNm = null;

    /**
     * 資産管理事業所ＣＤです。
     */
    private int sisnjgshCd = NullValueConstants.INT_NULL;

    /**
     * 資産管理事業所名称です。
     */
    private String sisnjgshNm = null;

    /**
     * 警報内容名称です。
     */
    private String keihouNm = null;

    /**
     * 警報種別名称です。
     */
    private String keihousbtNm = null;

    /**
     * 対応分類名称です。
     */
    private String taioubunruiNm = null;

    /**
     * 対応装置名称です。
     */
    private String taiouSotNm = null;

    /**
     * 号器です。
     */
    private int goki = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage  コピーの基になるメッセージ
     */
    public TelContactEntryReqBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
        setMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TelContactEntryReqBO() {
        super();
        setMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] 画面IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 画面ID
     */
    public String getGamenId() {
        return gamenId;
    }

    /**
     * <p>[概 要] 画面IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGamenId 画面ID
     */
    public void setGamenId(String newGamenId) {
        gamenId = newGamenId;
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
     * <p>[概 要] 警報IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoId 警報ID
     */
    public void setKeihoId(long newKeihoId) {
        keihoId = newKeihoId;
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
     * <p>[概 要] ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルID
     */
    public void setBillId(String newBillId) {
        billId = newBillId;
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
     * <p>[概 要] 監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ID
     */
    public void setSotiId(String newSotiId) {
        sotiId = newSotiId;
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
     * <p>[概 要] 対応基本IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouId 対応基本ID
     */
    public void setTaiouId(long newTaiouId) {
        taiouId = newTaiouId;
    }

    /**
     * <p>[概 要] 連絡先IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡先ID
     */
    public String getRenrakuId() {
        return renrakuId;
    }

    /**
     * <p>[概 要] 連絡先IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenrakuId 連絡先ID
     */
    public void setRenrakuId(String newRenrakuId) {
        renrakuId = newRenrakuId;
    }

    /**
     * <p>[概 要] 連絡先区分を取得します。</p>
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
     * <p>[概 要] 連絡結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenrakuKekka 連絡結果
     */
    public void setRenrakuKekka(int newRenrakuKekka) {
        renrakuKekka = newRenrakuKekka;
    }

    /**
     * <p>[概 要] 連絡結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡結果
     */
    public int getRenrakuKekka() {
        return renrakuKekka;
    }

    /**
     * <p>[概 要] 連絡・情報配信識別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenHaisnSbt 連絡・情報配信識別ＣＤ
     */
    public void setRenHaisnSbt(int newRenHaisnSbt) {
        renHaisnSbt = newRenHaisnSbt;
    }

    /**
     * <p>[概 要] 連絡・情報配信識別ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡・情報配信識別ＣＤ
     */
    public int getRenHaisnSbt() {
        return renHaisnSbt;
    }

    /**
     * <p>[概 要] 連絡内容を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenrakuText 連絡内容
     */
    public void setRenrakuText(String newRenrakuText) {
        renrakuText = newRenrakuText;
    }

    /**
     * <p>[概 要] 連絡内容を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡内容
     */
    public String getRenrakuText() {
        return renrakuText;
    }

    /**
     * <p>[概 要] 連絡日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡日時
     */
    public Timestamp getRenrakuDt() {
        return renrakuDt;
    }

    /**
     * <p>[概 要] 連絡日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenrakuDt 連絡日時
     */
    public void setRenrakuDt(Timestamp newRenrakuDt) {
        renrakuDt = newRenrakuDt;
    }

    /**
     * <p>[概 要] 連絡先会社名称を取得します。</p>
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
     * <p>[概 要] 連絡先部署名称を取得します。</p>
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
     * <p>[概 要] 連絡先相手名称を取得します。</p>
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
     * <p>[概 要] 対応元会社名称を取得します。</p>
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
     * <p>[概 要] 対応元部署名称を取得します。</p>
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
     * <p>[概 要] 対応元担当者名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応元担当者名称
     */
    public String getTaioumotoNm() {
        return taioumotoNm;
    }

    /**
     * <p>[概 要] 対応元担当者名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioumotoNm 対応元担当者名称
     */
    public void setTaioumotoNm(String newTaioumotoNm) {
        taioumotoNm = newTaioumotoNm;
    }

    /**
     * <p>[概 要] 実行者会社名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行者会社名称
     */
    public String getJikkouCompNm() {
        return jikkouCompNm;
    }

    /**
     * <p>[概 要] 実行者会社名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newJikkouCompNm 実行者会社名称
     */
    public void setJikkouCompNm(String newJikkouCompNm) {
        jikkouCompNm = newJikkouCompNm;
    }

    /**
     * <p>[概 要] 実行者部署名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行者部署名称
     */
    public String getJikkouBumnNm() {
        return jikkouBumnNm;
    }

    /**
     * <p>[概 要] 実行者部署名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newJikkouBumnNm 実行者部署名称
     */
    public void setJikkouBumnNm(String newJikkouBumnNm) {
        jikkouBumnNm = newJikkouBumnNm;
    }

    /**
     * <p>[概 要] 実行者名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行者名称
     */
    public String getJikkouNm() {
        return jikkouNm;
    }

    /**
     * <p>[概 要] 実行者名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newJikkouNm 実行者名称
     */
    public void setJikkouNm(String newJikkouNm) {
        jikkouNm = newJikkouNm;
    }

    /**
     * <p>[概 要] メーカ名CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メーカ名CD
     */
    public int getMakerCd() {
        return makerCd;
    }

    /**
     * <p>[概 要] メーカ名CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMakerCd メーカ名CD
     */
    public void setMakerCd(int newMakerCd) {
        makerCd = newMakerCd;
    }

    /**
     * <p>[概 要] メーカ連絡先CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メーカ連絡先CD
     */
    public int getMakerrenCd() {
        return makerrenCd;
    }

    /**
     * <p>[概 要] メーカ連絡先CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMakerrenCd メーカ連絡先CD
     */
    public void setMakerrenCd(int newMakerrenCd) {
        makerrenCd = newMakerrenCd;
    }

    /**
     * <p>[概 要] 電話番号を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電話番号
     */
    public String getTelNumber() {
        return telNumber;
    }

    /**
     * <p>[概 要] 電話番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTelNumber 電話番号
     */
    public void setTelNumber(String newTelNumber) {
        telNumber = newTelNumber;
    }

    /**
     * <p>[概 要] ０報連絡優先順位を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ０報連絡優先順位
     */
    public int getYusenJun() {
        return yusenJun;
    }

    /**
     * <p>[概 要] ０報連絡優先順位を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYusenJun ０報連絡優先順位
     */
    public void setYusenJun(int newYusenJun) {
        yusenJun = newYusenJun;
    }

    /**
     * <p>[概 要] NG要因を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return NG要因
     */
    public String getNgYouinCd() {
        return ngYouinCd;
    }

    /**
     * <p>[概 要] NG要因を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNgYouinCd NG要因
     */
    public void setNgYouinCd(String newNgYouinCd) {
        ngYouinCd = newNgYouinCd;
    }

    /**
     * <p>[概 要] ０報・終報連絡必要数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ０報・終報連絡必要数
     */
    public int getZerohouSu() {
        return zerohouSu;
    }
    /**
     * <p>[概 要] ０報・終報連絡必要数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newZerohouSu ０報・終報連絡必要数
     */
    public void setZerohouSu(int newZerohouSu) {
        zerohouSu = newZerohouSu;
    }

    /**
     * <p>[概 要] ０報連絡終了数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ０報連絡終了数
     */
    public int getZerohouE() {
        return zerohouE;
    }
    /**
     * <p>[概 要] ０報連絡終了数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newZerohouE ０報連絡終了数
     */
    public void setZerohouE(int newZerohouE) {
        zerohouE = newZerohouE;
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
     * <p>[概 要] 対応状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応状態
     */
    public int getTaiouJyoutai() {
        return taiouJyoutai;
    }

    /**
     * <p>[概 要] 対応状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouJyoutai 対応状態
     */
    public void setTaiouJyoutai(int newTaiouJyoutai) {
        taiouJyoutai = newTaiouJyoutai;
    }

    /**
     * <p>[概 要] 対応画面フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応画面フラグ
     */
    public boolean isTaiouGamenFlg() {
        return taiouGamenFlg;
    }

    /**
     * <p>[概 要] 対応画面フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouGamenFlg 対応画面フラグ
     */
    public void setTaiouGamenFlg(boolean newTaiouGamenFlg) {
        taiouGamenFlg = newTaiouGamenFlg;
    }

    /**
     * <p>[概 要] 端末種別名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末種別名称
     */
    public String getTermKindName() {
        return termKindName;
    }

    /**
     * <p>[概 要] 端末種別名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermKindName 端末種別名称
     */
    public void setTermKindName(String newTermKindName) {
        termKindName = newTermKindName;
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
     * <p>[概 要] 連絡・情報配信履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenHaisnSId 連絡・情報配信履歴ＩＤ
     */
    public void setRenHaisnSId(long newRenHaisnSId) {
        renHaisnSId = newRenHaisnSId;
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
     * <p>[概 要] 発行者ユーザ区分CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発行者ユーザ区分CD
     */
    public int getHaUserKbnCd() {
        return haUserKbnCd;
    }

    /**
     * <p>[概 要] 発行者ユーザ区分CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHaUserKbnCd 発行者ユーザ区分CD
     */
    public void setHaUserKbnCd(int newHaUserKbnCd) {
        haUserKbnCd = newHaUserKbnCd;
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
     * <p>[概 要] 号器を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGoki 号器
     */
    public void setGoki(int newGoki) {
        goki = newGoki;
    }

    /**
     * <p>[概 要] ビル名称（混在）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル名称（混在）
     */
    public String getBillTaNm() {
        return billTaNm;
    }

    /**
     * <p>[概 要] ビル名称（混在）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillTaNm ビル名称（混在）
     */
    public void setBillTaNm(String newBillTaNm) {
        billTaNm = newBillTaNm;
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
     * <p>[概 要] 設置フロア名称（混在）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロア名称（混在）
     */
    public String getFloorTaNm() {
        return floorTaNm;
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
        sisnjgshCd = newSisnjgshCd;
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤ（装置・混在）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社ＣＤ（装置・混在）
     */
    public int getSisnkaiSotaCd() {
        return sisnkaiSotaCd;
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤ（装置・混在）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiSotaCd 資産管理会社ＣＤ（装置・混在）
     */
    public void setSisnkaiSotaCd(int newSisnkaiSotaCd) {
        sisnkaiSotaCd = newSisnkaiSotaCd;
    }

    /**
     * <p>[概 要] 資産管理会社名称（混在）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社名称（混在）
     */
    public String getSisnkaiTaNm() {
        return sisnkaiTaNm;
    }

    /**
     * <p>[概 要] 資産管理会社名称（混在）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiTaNm 資産管理会社名称（混在）
     */
    public void setSisnkaiTaNm(String newSisnkaiTaNm) {
        sisnkaiTaNm = newSisnkaiTaNm;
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
     * <p>[概 要] ブロック支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenCd ブロック支店CD
     */
    public void setSitenCd(int newSitenCd) {
        sitenCd = newSitenCd;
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
     * <p>[概 要] 県域支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoCd 県域支店CD
     */
    public void setEigyoCd(int newEigyoCd) {
        eigyoCd = newEigyoCd;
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
     * <p>[概 要] サービスセンタCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScCd サービスセンタCD
     */
    public void setScCd(int newScCd) {
        scCd = newScCd;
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
     * <p>[概 要] 設置フロアCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorCd 設置フロアCD
     */
    public void setFloorCd(int newFloorCd) {
        floorCd = newFloorCd;
    }

    /**
     * <p>[概 要] 資産管理会社CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社CD
     */
    public int getSisnkaiCd() {
        return sisnkaiCd;
    }

    /**
     * <p>[概 要] 資産管理会社CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiCd 資産管理会社CD
     */
    public void setSisnkaiCd(int newSisnkaiCd) {
        sisnkaiCd = newSisnkaiCd;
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
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());
        sb.append(", gamenId = ");
        sb.append(gamenId);
        sb.append(", keihoId = ");
        sb.append(keihoId);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", taiouId = ");
        sb.append(taiouId);
        sb.append(", renrakuId = ");
        sb.append(renrakuId);
        sb.append(", renrakuKbn = ");
        sb.append(renrakuKbn);
        sb.append(", renrakuKekka = ");
        sb.append(renrakuKekka);
        sb.append(", renHaisnSbt = ");
        sb.append(renHaisnSbt);
        sb.append(", renrakuText = ");
        sb.append(renrakuText);
        sb.append(", renrakuDt = ");
        sb.append(renrakuDt);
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
        sb.append(", taioumotoNm = ");
        sb.append(taioumotoNm);
        sb.append(", jikkouCompNm = ");
        sb.append(jikkouCompNm);
        sb.append(", jikkouBumnNm = ");
        sb.append(jikkouBumnNm);
        sb.append(", jikkouNm = ");
        sb.append(jikkouNm);
        sb.append(", makerCd = ");
        sb.append(makerCd);
        sb.append(", makerrenCd = ");
        sb.append(makerrenCd);
        sb.append(", telNumber = ");
        sb.append(telNumber);
        sb.append(", yusenJun = ");
        sb.append(yusenJun);
        sb.append(", ngYouinCd = ");
        sb.append(ngYouinCd);
        sb.append(", zerohouSu = ");
        sb.append(zerohouSu);
        sb.append(", zerohouE = ");
        sb.append(zerohouE);
        sb.append(", renEndE = ");
        sb.append(renEndE);
        sb.append(", taiouJyoutai = ");
        sb.append(taiouJyoutai);
        sb.append(", zerohouSu = ");
        sb.append(zerohouSu);
        sb.append(", taiouGamenFlg = ");
        sb.append(taiouGamenFlg);
        sb.append(", termKindName = ");
        sb.append(termKindName);
        sb.append(", renHaisnSId = ");
        sb.append(renHaisnSId);
        sb.append(", haSitenCd = ");
        sb.append(haSitenCd);
        sb.append(", haUserKbnCd = ");
        sb.append(haUserKbnCd);
        sb.append(", goki = ");
        sb.append(goki);
        sb.append(", sitenCd = ");
        sb.append(sitenCd);
        sb.append(", eigyoCd = ");
        sb.append(eigyoCd);
        sb.append(", scCd = ");
        sb.append(scCd);
        sb.append(", floorCd = ");
        sb.append(floorCd);
        sb.append(", sisnkaiCd = ");
        sb.append(sisnkaiCd);
        sb.append(", billTaNm = ");
        sb.append(billTaNm);
        sb.append(", floorNm = ");
        sb.append(floorNm);
        sb.append(", floorTaNm = ");
        sb.append(floorTaNm);
        sb.append(", sisnkaiSotaCd = ");
        sb.append(sisnkaiSotaCd);
        sb.append(", sisnkaiTaNm = ");
        sb.append(sisnkaiTaNm);
        sb.append(", sisnjgshCd = ");
        sb.append(sisnjgshCd);
        sb.append(", sisnjgshNm = ");
        sb.append(sisnjgshNm);
        sb.append(", keihouNm = ");
        sb.append(keihouNm);
        sb.append(", keihousbtNm = ");
        sb.append(keihousbtNm);
        sb.append(", taioubunruiNm = ");
        sb.append(taioubunruiNm);
        sb.append(", taiouSotNm = ");
        sb.append(taiouSotNm);

        return sb.toString();
    }
}

/*
 * $Log: TelContactEntryReqBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

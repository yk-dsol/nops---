package jp.co.ntt_f.ops.message.cs.support.supportcontact.faxcontact;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;

/**
 * <p>[概 要] FAX送信のリクエストBOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[履 歴] 2006/5/16 CWK2-0145 SI4 対応。
 * <p>        2012/6/25 II-V1-5-7     変更。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7, WebLogic 10.3.5</p>
 * <p>Copyright(c) 2005,2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田尻 秀信
 * @author 2006/05/16 辻本 雅章 CWK2-0145 SI4
 * @author 2012/06/25 林 範そく II-V1-5-7 変更
 */
public class FaxReqBO extends AbstractSupportRequestMsgBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FaxReqBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージIDです。
     */
    public static final String MESSAGE_ID = "BF2112";

    /**
     * 対応基本ＩＤです。
     */
    public static final String TAIOU_ID = "A_TAIOU_ID";

    /**
     * 警報ＩＤです。
     */
    public static final String KEIHO_ID = "A_KEIHO_ID";

    // II-V1-5-7 削除開始
    ///**
    // * 地図の画面ＩＤです。
    // */
    //public static final String GAMEN_ID_TIZU = "TIZU";
    // II-V1-5-7 削除終了

    /**
     * 画面IDです。
     */
    private String gamenId = null;

    /**
     * 警報IDです。
     */
    private long keihoId = NullValueConstants.LONG_NULL;

    /**
     * ビルIDです。
     */
    private String billId = null;

    /**
     * 監視装置IDです。
     */
    private String sotiId = null;

    /**
     * 対応基本IDです。
     */
    private long taiouId = NullValueConstants.LONG_NULL;

    /**
     * 連絡先IDです。
     */
    private String renrakuId = null;

    /**
     * 連絡先区分です。
     */
    private int renrakuKbn = NullValueConstants.INT_NULL;

    /**
     * 件名です。
     */
    private String kenmei = null;

    /**
     * 記事です。
     */
    private String kiji = null;

    /**
     * 送信者です。
     */
    private String sousinNum = null;

    /**
     * 連絡日時です。
     */
    private Timestamp renrakuDt = null;

    /**
     * 連絡先会社名称です。
     */
    private String renrakuCompNm = null;

    /**
     * 連絡先部署名称です。
     */
    private String renrakuBumnNm = null;

    /**
     * 連絡先相手名称です。
     */
    private String renrakuAiteNm = null;

    /**
     * 対応元会社名称です。
     */
    private String taiouCompNm = null;

    /**
     * 対応元部署名称です。
     */
    private String taiouBumnNm = null;

    /**
     * 対応元担当者名称です。
     */
    private String taioumotoNm = null;

    /**
     * 実行者会社名称です。
     */
    private String jikkouCompNm = null;

    /**
     * 実行者部署名称です。
     */
    private String jikkouBumnNm = null;

    /**
     * 実行者名称です。
     */
    private String jikkouNm = null;

    /**
     * メーカ名CDです。
     */
    private int makerCd = NullValueConstants.INT_NULL;

    /**
     * メーカ連絡先CDです。
     */
    private int makerrenCd = NullValueConstants.INT_NULL;

    /**
     * FAX番号です。
     */
    private String faxNum = null;

    /**
     * 添付ファイル数です。
     */
    private int fileCnt = NullValueConstants.INT_NULL;

    /**
     * 添付ファイル名称です。
     */
    // CWK2-0145 SI4 修正開始
//    private ArrayList filename = new ArrayList();
    private String[] filename = new String[0];
    // CWK2-0145 SI4 修正終了

    /**
     * 添付ファイル実体です。
     */
    // CWK2-0145 SI4 修正開始
//    private HashMap file = new HashMap();
    private byte[][] file = new byte[0][0];
    // CWK2-0145 SI4 修正終了

    /**
     * 添付ファイル長さです。
     */
    // CWK2-0145 SI4 修正開始
//    private int[] fileLen = null;
    private int[] fileLen = new int[0];
    // CWK2-0145 SI4 修正終了

    /**
     * コントロールファイル実体です。
     */
    private byte[] sendFile = null;

    /**
     * 連絡・情報配信履歴ＩＤです。
     */
    private long renHaisnSId = NullValueConstants.LONG_NULL;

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
     * ビル情報のリストです。
     * Map key A_TAIOU_ID 対応基本ＩＤ
     * Map key A_KEIHO_ID 警報ＩＤ
     */
    private List billList = new ArrayList();

    /**
     * 対応画面フラグです。
     */
    private boolean taiouGamenFlg = true;

    /**
     * 端末種別名称です。
     */
    private String termKindName = null;

    /**
     * 発行者ブロック支店CDです。
     */
    private int haSitenCd = NullValueConstants.INT_NULL;

    /**
     * 発行者ユーザ区分CDです。
     */
    private int haUserKbnCd = NullValueConstants.INT_NULL;

    // CWK2-0145 SI4 追加開始
    /**
     * 送信情報です。
     */
    private FaxSendInformation[] faxSendInfo = null;

    /**
     * 連絡結果です。（ＦＡＸ送信の結果を登録する）
     */
    private int renrakuResult = NullValueConstants.INT_NULL;
    // CWK2-0145 SI4 追加終了

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage  コピーの基になるメッセージ
     */
    public FaxReqBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
        setMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public FaxReqBO() {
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
     * <p>[概 要] 件名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 件名
     */
    public String getKenmei() {
        return kenmei;
    }

    /**
     * <p>[概 要] 件名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKenmei 件名
     */
    public void setKenmei(String newKenmei) {
        kenmei = newKenmei;
    }

    /**
     * <p>[概 要] 記事を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 記事
     */
    public String getKiji() {
        return kiji;
    }

    /**
     * <p>[概 要] 記事を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKiji 記事
     */
    public void setKiji(String newKiji) {
        kiji = newKiji;
    }

    /**
     * <p>[概 要] 送信者を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 送信者
     */
    public String getSousinNum() {
        return sousinNum;
    }

    /**
     * <p>[概 要] 送信者を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSousinNum 送信者
     */
    public void setSousinNum(String newSousinNum) {
        sousinNum = newSousinNum;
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
     * <p>[概 要] FAX番号を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return FAX番号
     */
    public String getFaxNum() {
        return faxNum;
    }

    /**
     * <p>[概 要] FAX番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFaxNum FAX番号
     */
    public void setFaxNum(String newFaxNum) {
        faxNum = newFaxNum;
    }

    /**
     * <p>[概 要] 添付ファイル数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 添付ファイル数
     */
    public int getFileCnt() {
        return fileCnt;
    }

    /**
     * <p>[概 要] 添付ファイル数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFileCnt 添付ファイル数
     */
    public void setFileCnt(int newFileCnt) {
        fileCnt = newFileCnt;
    }

    // CWK2-0145 SI4 修正開始
//    /**
//     * <p>[概 要] 添付ファイル名称を取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 添付ファイル名称
//     */
//    public ArrayList getFilename() {
//        return filename;
//    }
//
//    /**
//     * <p>[概 要] 添付ファイル名称を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newFilename 添付ファイル名称
//     */
//    public void setFilename(String newFilename) {
//        filename.add(newFilename);
//    }

    /**
     * <p>[概 要] 添付ファイル名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 添付ファイル名称
     */
    public String[] getFilename() {
        return filename;
    }

    /**
     * <p>[概 要] 添付ファイル名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFilename 添付ファイル名称
     */
    public void setFilename(String[] newFilename) {
        filename = newFilename;
    }
    // CWK2-0145 SI4 修正終了

    // CWK2-0145 SI4 修正開始
//    /**
//     * <p>[概 要] 添付ファイル実体を取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 添付ファイル実体
//     */
//    public HashMap getFile() {
//        return file;
//    }

//    /**
//     * <p>[概 要] 添付ファイル実体を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newFile 添付ファイル実体
//     */
//    public void setFile(HashMap newFile) {
//        file = newFile;
//    }

    /**
     * <p>[概 要] 添付ファイル実体を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 添付ファイル実体
     */
    public byte[][] getFile() {
        return file;
    }

    /**
     * <p>[概 要] 添付ファイル実体を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFile 添付ファイル実体
     */
    public void setFile(byte[][] newFile) {
        file = newFile;
    }

    // CWK2-0145 SI4 修正終了

    /**
     * <p>[概 要] 添付ファイル長さを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 添付ファイル長さ
     */
    public int[] getFileLen() {
        return fileLen;
    }

    /**
     * <p>[概 要] 添付ファイル長さを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param i 添え字
     * @param newFileLen 添付ファイル長さ
     */
    public void setFileLen(int i, int newFileLen) {
        fileLen[i] = newFileLen;
    }

    /**
     * <p>[概 要] 添付ファイル長さを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFileLen 添付ファイル長さ
     */
    public void setFileLen(int[] newFileLen) {
        fileLen = newFileLen;
    }

    /**
     * <p>[概 要] コントロールファイル実体を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return コントロールファイル実体
     */
    public byte[] getSendFile() {
        return sendFile;
    }

    /**
     * <p>[概 要] コントロールファイル実体を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSendFile コントロールファイル実体
     */
    public void setSendFile(byte[] newSendFile) {
        sendFile = newSendFile;
    }

    /**
     * <p>[概 要] ビル情報リストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル情報リスト
     */
    public List getBillList() {
        return billList;
    }

    /**
     * <p>[概 要] ビル情報リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillList ビル情報リスト
     */
    public void setBillList(List newBillList) {
        billList = newBillList;
    }

    /**
     * <p>[概 要] ビル情報リストを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillMap ビル情報のMap
     */
    public void addBillList(Map newBillMap) {
        billList.add(newBillMap);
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

    // CWK2-0145 SI4 追加開始
    /**
     * <p>[概 要] ＦＡＸ送信情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0145 SI4 対応により追加。</p>
     * @return ＦＡＸ送信情報
     */
    public FaxSendInformation[] getFaxSendInfo() {
        return faxSendInfo;
    }

    /**
     * <p>[概 要] ＦＡＸ送信情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0145 SI4 対応により追加。</p>
     * @param faxSendInfoArry ＦＡＸ送信情報
     */
    public void setFaxSendInfo(FaxSendInformation[] faxSendInfoArry) {
        this.faxSendInfo = faxSendInfoArry;
    }

    /**
     * <p>[概 要] 連絡結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0145 SI4 対応により追加。</p>
     * @return 連絡結果
     */
    public int getRenrakuResut() {
        return renrakuResult;
    }

    /**
     * <p>[概 要] 連絡結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0145 SI4 対応により追加。</p>
     * @param arenrakuResult 連絡結果
     */
    public void setRenrakuResut(int arenrakuResult) {
        this.renrakuResult = arenrakuResult;
    }
    // CWK2-0145 SI4 追加終了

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
        sb.append(", kenmei = ");
        sb.append(kenmei);
        sb.append(", kiji = ");
        sb.append(kiji);
        sb.append(", sousinNum = ");
        sb.append(sousinNum);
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
        sb.append(", faxNum = ");
        sb.append(faxNum);
        sb.append(", fileCnt = ");
        sb.append(fileCnt);
        // CWK2-0145 SI4 修正開始
//        sb.append(", filename = ");
//        sb.append(filename);
        sb.append(", filename = {");
        if (filename == null) {
           sb.append(filename);
       } else {
           int len = filename.length;
           for (int i = 0; i < len; i++) {
               if (i > 0) {
                   sb.append(", ");
               }
               sb.append("[");
               sb.append(i);
               sb.append("] = ");
               sb.append((filename[i] != null ? filename[i].toString() : "null"));
           }
       }
       sb.append("}");
        // CWK2-0145 SI4 修正終了
        sb.append(", file = ");
        sb.append(file);
        // CWK2-0145 SI4 修正開始
//        sb.append(", fileLen = ");
//        sb.append(fileLen);
        sb.append(", fileLen = {");
        if (fileLen == null) {
           sb.append(fileLen);
       } else {
           int len = fileLen.length;
           for (int i = 0; i < len; i++) {
               if (i > 0) {
                   sb.append(", ");
               }
               sb.append("[");
               sb.append(i);
               sb.append("] = ");
               sb.append(fileLen[i]);
           }
       }
       sb.append("}");
        // CWK2-0145 SI4 修正終了
        sb.append(", sendFile = ");
        sb.append(sendFile);
        sb.append(", billList = ");
        sb.append(billList);
        sb.append(", renHaisnSId = ");
        sb.append(renHaisnSId);
        sb.append(", taiouGamenFlg = ");
        sb.append(taiouGamenFlg);
        sb.append(", termKindName = ");
        sb.append(termKindName);
        sb.append(", haSitenCd = ");
        sb.append(haSitenCd);
        sb.append(", haUserKbnCd = ");
        sb.append(haUserKbnCd);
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

        // CWK2-0145 SI4 修正開始
        sb.append(", faxSendInfo = {");
        if (faxSendInfo == null) {
           sb.append(faxSendInfo);
       } else {
           int len = faxSendInfo.length;
           for (int i = 0; i < len; i++) {
               if (i > 0) {
                   sb.append(", ");
               }
               sb.append("[");
               sb.append(i);
               sb.append("] = ");
               sb.append((faxSendInfo[i] != null ? faxSendInfo[i].toString() : "null"));
           }
       }
       sb.append("}");
       sb.append(", renrakuResult = ");
       sb.append(renrakuResult);

       // CWK2-0145 SI4 修正終了
       return sb.toString();
    }
}

/*
 * $Log: FaxReqBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

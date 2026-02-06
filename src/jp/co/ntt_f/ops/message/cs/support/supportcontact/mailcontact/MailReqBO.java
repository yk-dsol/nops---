package jp.co.ntt_f.ops.message.cs.support.supportcontact.mailcontact;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;

/**
 * <p>[概 要] メール送信のリクエストBOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7, WebLogic 10.3.5</p>
 * <p>[履 歴] 2006/05/17 CWK2-0145 SI4 対応。</p>
 * <p>        2006/06/28 CWK2-0300 SI4 対応。</p>
 * <p>        2012/06/25 II-V1-5-7     変更。</p>
 * <p>Copyright(c) 2005,2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田尻 秀信
 * @author 2006/05/17 辻本 雅章 CWK2-0145 SI4
 * @author 2006/06/28 森 美也子 CWK2-0300 SI4
 * @author 2012/06/25 林 範そく II-V1-5-7 変更
 */
public class MailReqBO extends AbstractSupportRequestMsgBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MailReqBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージIDです。
     */
    public static final String MESSAGE_ID = "BF2110";

    /**
     * 警報メールURL置換文字列です。
     */
    public static final String ALARM_MAIL_URL = "ALARM_MAIL_URL";

    /**
     * iモードメールのドメイン名です。
     */
    public static final String IMODE_DOMAIN = "@docomo.ne.jp";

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
     * 本文です。
     */
    private String honbun = null;

    /**
     * 送信者です。
     */
    private String sender = null;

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
     * メールアドレスです。
     */
    private String[] mailAddress = null;

    /**
     * メールチェックボックスのON/OFFです。
     */
    private boolean[] sendMailCheck = null;

    /**
     * 受領確認チェックボックスのON/OFFです。
     */
    private boolean jyuryouCheck = false;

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
     * 添付ファイル実態です。
     */
    // CWK2-0145 SI4 修正開始
//    private HashMap file = new HashMap();
    private byte[][] file = new byte[0][0];
    // CWK2-0145 SI4 修正終了

    /**
     * 添付ファイル長さです。
     */
    private int[] fileLen = null;

    /**
     * メール送信のHTML内容です。
     */
    private String htmlText = null;

    /**
     * メール送信（iモード）のHTML内容です。
     */
    private String htmlTextIMode = null;

    /**
     * 送信先メールアドレスです。
     */
    private String toAddress = null;

    /**
     * 送信元メールアドレスです。
     */
    private String fromAddress = null;

    /**
     * 送信元メールアドレス名称です。
     */
    private String fromName = null;

    /**
     * 連絡・情報配信履歴ＩＤです。
     */
    private long renHaisnSId = NullValueConstants.LONG_NULL;

    /**
     * 送信メールアドレスです。
     */
    private String sendMailAddress = null;

    /**
     * ビル情報のリストです。
     * Map key A_TAIOU_ID 対応基本ＩＤ
     * Map key A_KEIHO_ID 警報ＩＤ
     */
    private List billList = new ArrayList();

    /**
     * 本文内容HTMLです。
     */
    private String htmlHonbun = null;

    /**
     * XML変換後HTMLです。
     */
    private String htmlOutput = null;

    /**
     * 本文内容HTMLファイル名です。
     */
    private String htmlHonbunFileName = null;

    /**
     * XML変換後HTMLファイル名です。
     */
    private String htmlOutputFileName = null;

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

    // CWK2-0145 SI4 追加開始
    /**
     * 送信情報です。
     */
    private MailSendInformation[] mailSendInfo = null;

    /**
     * 連絡結果です。（ＦＡＸ送信の結果を登録する）
     */
    private int renrakuResult = NullValueConstants.INT_NULL;

    /**
     * メール送信処理の最初の送信か否かを保持するフラグです。
     * メール送信処理はメールアドレス毎に送信する必要がある。
     * ※但し、メールアドレス毎に送信処理は一度しか行わないので、
     * 　その情報をこのフラグで保持します。
     */
    private boolean firstMailSendFlg = true;

    /**
     * メール送信履歴登録処理の最初の登録か否かを保持するフラグです。
     * メール送信履歴登録処理はメールアドレス毎、ビル毎に登録する必要がある。
     * ビルごとに対応基本情報を各々１つづつ発行する必要があるので、
     * 最初の登録か否かを保持する。
     */
    private boolean firstInsertFlg = true;

    /**
     * HTML名です。
     */
    private String htmlName = null;
    // CWK2-0145 SI4 追加終了

    // CWK2-0300 SI4 追加開始
    /**
     * メール送信（iモード）のテキスト形式HTML内容です。
     */
    private String textFrmHtmlTextIMode = null;
    // CWK2-0300 SI4 追加終了

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage  コピーの基になるメッセージ
     */
    public MailReqBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
        setMessageId(MESSAGE_ID);
        mailAddress = new String[3];
        sendMailCheck = new boolean[3];
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MailReqBO() {
        super();
        setMessageId(MESSAGE_ID);
        mailAddress = new String[3];
        sendMailCheck = new boolean[3];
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
     * <p>[概 要] 本文を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 記事
     */
    public String getHonbun() {
        return honbun;
    }

    /**
     * <p>[概 要] 本文を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHonbun 記事
     */
    public void setHonbun(String newHonbun) {
        honbun = newHonbun;
    }

    /**
     * <p>[概 要] 送信者を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 送信者
     */
    public String getSender() {
        return sender;
    }

    /**
     * <p>[概 要] 送信者を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSender 送信者
     */
    public void setSender(String newSender) {
        sender = newSender;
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
     * <p>[概 要] メールアドレスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メールアドレス
     */
    public String[] getMailAddress() {
        return mailAddress;
    }

    /**
     * <p>[概 要] メールアドレスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param i 添え字
     * @return メールアドレス
     */
    public String getMailAddress(int i) {
        return mailAddress[i];
    }

    /**
     * <p>[概 要] メールアドレスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMailAddress メールアドレス
     */
    public void setMailAddress(String[] newMailAddress) {
        mailAddress = newMailAddress;
    }

    /**
     * <p>[概 要] メールアドレスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param i 添え字
     * @param newMailAddress メールアドレス
     */
    public void setMailAddress(int i, String newMailAddress) {
        mailAddress[i] = newMailAddress;
    }

    /**
     * <p>[概 要] メールアドレスのチェックボックスの状態を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メールアドレスのチェックボックスの状態
     */
    public boolean[] getSendMailCheck() {
        return sendMailCheck;
    }

    /**
     * <p>[概 要] メールアドレスのチェックボックスの状態を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param i 添え字
     * @return メールアドレスのチェックボックスの状態
     */
    public boolean getSendMailCheck(int i) {
        return sendMailCheck[i];
    }

    /**
     * <p>[概 要] メールアドレスのチェックボックスの状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSendMailCheck メールアドレスのチェックボックスの状態
     */
    public void setSendMailCheck(boolean[] newSendMailCheck) {
        this.sendMailCheck = newSendMailCheck;
    }

    /**
     * <p>[概 要] メールアドレスのチェックボックスの状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param i 添え字
     * @param newSendMailCheck メールアドレスのチェックボックスの状態
     */
    public void setSendMailCheck(int i, boolean newSendMailCheck) {
        this.sendMailCheck[i] = newSendMailCheck;
    }

    /**
     * <p>[概 要] 受領確認を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 受領確認
     */
    public boolean getJyuryouCheck() {
        return jyuryouCheck;
    }

    /**
     * <p>[概 要] 受領確認を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newJyuryouCheck 受領確認
     */
    public void setJyuryouCheck(boolean newJyuryouCheck) {
        jyuryouCheck = newJyuryouCheck;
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

    /**
     * <p>[概 要] 添付ファイル名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 添付ファイル名称
     */
    // CWK2-0145 SI4 修正開始
//    public ArrayList getFilename() {
    public String[] getFilename() {
    // CWK2-0145 SI4 修正終了
        return filename;
    }

    /**
     * <p>[概 要] 添付ファイル名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFilename 添付ファイル名称
     */
    // CWK2-0145 SI4 修正開始
//    public void setFilename(String newFilename) {
//        filename.add(newFilename);
    public void setFilename(String[] newFilename) {
        filename = newFilename;
    // CWK2-0145 SI4 修正終了
    }

    /**
     * <p>[概 要] 添付ファイル実態を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 添付ファイル実態
     */
    // CWK2-0145 SI4 修正開始
//    public HashMap getFile() {
    public byte[][] getFile() {
    // CWK2-0145 SI4 修正終了
        return file;
    }

    /**
     * <p>[概 要] 添付ファイル実態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFile 添付ファイル実態
     */
    // CWK2-0145 SI4 修正開始
//    public void setFile(HashMap newFile) {
    public void setFile(byte[][] newFile) {
    // CWK2-0145 SI4 修正終了
        file = newFile;
    }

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
     * <p>[概 要] メール送信のHTML内容を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メール送信のHTML内容
     */
    public String getHtmlText() {
        return htmlText;
    }

    /**
     * <p>[概 要] メール送信のHTML内容を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHtmlText メール送信のHTML内容
     */
    public void setHtmlText(String newHtmlText) {
        htmlText = newHtmlText;
    }

    /**
     * <p>[概 要] メール送信（iモード）のHTML内容を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メール送信（iモード）のHTML内容
     */
    public String getHtmlTextIMode() {
        return htmlTextIMode;
    }

    /**
     * <p>[概 要] メール送信（iモード）のHTML内容を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHtmlTextIMode メール送信（iモード）のHTML内容
     */
    public void setHtmlTextIMode(String newHtmlTextIMode) {
        htmlTextIMode = newHtmlTextIMode;
    }

    /**
     * <p>[概 要] 送信先メールアドレスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 送信先メールアドレス
     */
    public String getToAddress() {
        return toAddress;
    }

    /**
     * <p>[概 要] 送信先メールアドレスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newToAddress 送信先メールアドレス
     */
    public void setToAddress(String newToAddress) {
        toAddress = newToAddress;
    }

    /**
     * <p>[概 要] 送信元メールアドレスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 送信元メールアドレス
     */
    public String getFromAddress() {
        return fromAddress;
    }

    /**
     * <p>[概 要] 送信元メールアドレスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFromAddress 送信元メールアドレス
     */
    public void setFromAddress(String newFromAddress) {
        fromAddress = newFromAddress;
    }

    /**
     * <p>[概 要] 送信元メールアドレス名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 送信元メールアドレス名称
     */
    public String getFromName() {
        return fromName;
    }

    /**
     * <p>[概 要] 送信元メールアドレス名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFromName 送信元メールアドレス名称
     */
    public void setFromName(String newFromName) {
        fromName = newFromName;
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
     * <p>[概 要] 送信メールアドレスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 送信メールアドレス
     */
    public String getSendMailAddress() {
        return sendMailAddress;
    }

    /**
     * <p>[概 要] 送信メールアドレスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSendMailAddress 送信メールアドレス
     */
    public void setSendMailAddress(String newSendMailAddress) {
        sendMailAddress = newSendMailAddress;
    }


    /**
     * <p>[概 要] 本文内容HTMLを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 本文内容HTML
     */
    public String getHtmlHonbun() {
        return htmlHonbun;
    }

    /**
     * <p>[概 要] 本文内容HTMLを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHtmlHonbun 本文内容HTML
     */
    public void setHtmlHonbun(String newHtmlHonbun) {
        htmlHonbun = newHtmlHonbun;
    }

    /**
     * <p>[概 要] XML変換後HTMLを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return XML変換後HTML
     */
    public String getHtmlOutput() {
        return htmlOutput;
    }

    /**
     * <p>[概 要] XML変換後HTMLを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHtmlOutput XML変換後HTML
     */
    public void setHtmlOutput(String newHtmlOutput) {
        htmlOutput = newHtmlOutput;
    }

    /**
     * <p>[概 要] 本文内容HTMLファイル名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 本文内容HTMLファイル名
     */
    public String getHtmlHonbunFileName() {
        return htmlHonbunFileName;
    }

    /**
     * <p>[概 要] 本文内容HTMLファイル名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHtmlHonbunFileName 本文内容HTMLファイル名
     */
    public void setHtmlHonbunFileName(String newHtmlHonbunFileName) {
        htmlHonbunFileName = newHtmlHonbunFileName;
    }

    /**
     * <p>[概 要] XML変換後HTMLファイル名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return XML変換後HTMLファイル名
     */
    public String getHtmlOutputFileName() {
        return htmlOutputFileName;
    }

    /**
     * <p>[概 要] XML変換後HTMLファイル名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHtmlOutputFileName XML変換後HTMLファイル名
     */
    public void setHtmlOutputFileName(String newHtmlOutputFileName) {
        htmlOutputFileName = newHtmlOutputFileName;
    }

    /**
     * <p>[概 要] iモードかどうかを判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return iモードの場合はtrueを返す。
     */
    public boolean isImode() {
        return (sendMailAddress.indexOf(MailReqBO.IMODE_DOMAIN) != -1);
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
     * <p>[概 要] メール送信情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0145 SI4 対応により追加。</p>
     * @return メール送信情報
     */
    public MailSendInformation[] getMailSendInfo() {
        return mailSendInfo;
    }

    /**
     * <p>[概 要] メール送信情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0145 SI4 対応により追加。</p>
     * @param mailSendInfoArry メール送信情報
     */
    public void setMailSendInfo(MailSendInformation[] mailSendInfoArry) {
        this.mailSendInfo = mailSendInfoArry;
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

    /**
     * <p>[概 要] メール送信処理初回フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0145 SI4 対応により追加。</p>
     * @return メール送信処理初回フラグ
     */
    public boolean isFirstSendPros() {
        return firstMailSendFlg;
    }

    /**
     * <p>[概 要] メール送信処理初回フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0145 SI4 対応により追加。</p>
     * @param flg メール送信処理初回フラグ
     */
    public void setFirstSendFlg(boolean flg) {
        this.firstMailSendFlg = flg;
    }

    /**
     * <p>[概 要] メール送信履歴登録処理初回フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0145 SI4 対応により追加。</p>
     * @return メール送信履歴登録処理初回フラグ
     */
    public boolean isFirstInsertPros() {
        return firstInsertFlg;
    }

    /**
     * <p>[概 要] メール送信履歴登録処理初回フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0145 SI4 対応により追加。</p>
     * @param flg メール送信履歴登録処理初回フラグ
     */
    public void setFirstInsertFlg(boolean flg) {
        this.firstInsertFlg = flg;
    }

    /**
     * <p>[概 要] HTML名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0145 SI4 対応により追加。</p>
     * @return HTML名
     */
    public String getHtmlName() {
        return htmlName;
    }

    /**
     * <p>[概 要] HTML名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0145 SI4 対応により追加。</p>
     * @param newHtmlName HTML名
     */
    public void setHtmlName(String newHtmlName) {
        this.htmlName = newHtmlName;
    }
    // CWK2-0145 SI4 追加終了

    /**
     * <p>[概 要] メール送信（iモード）のテキスト形式HTML内容を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0300 SI4 対応により追加。</p>
     * @return メール送信（iモード）のテキスト形式HTML内容
     */
    public String getTextFrmHtmlTextIMode() {
        return textFrmHtmlTextIMode;
    }

    /**
     * <p>[概 要] メール送信（iモード）のテキスト形式HTML内容を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0300 SI4 対応により追加。</p>
     * @param newTextFrmHtmlTextIMode メール送信（iモード）のテキスト形式HTML内容
     */
    public void setTextFrmHtmlTextIMode(String newTextFrmHtmlTextIMode) {
        textFrmHtmlTextIMode = newTextFrmHtmlTextIMode;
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
        sb.append(", kenmei = ");
        sb.append(kenmei);
        sb.append(", honbun = ");
        sb.append(honbun);
        sb.append(", sender = ");
        sb.append(sender);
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
        sb.append(", mailAddress = ");
        sb.append(mailAddress);
        sb.append(", sendMailCheck = ");
        sb.append(sendMailCheck);
        sb.append(", jyuryouCheck = ");
        sb.append(jyuryouCheck);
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
        sb.append(", htmlText = ");
        sb.append(htmlText);
        sb.append(", htmlTextIMode = ");
        sb.append(htmlTextIMode);
        // CWK2-0300 SI4 追加開始
        sb.append(", textFrmHtmlTextIMode = ");
        sb.append(textFrmHtmlTextIMode);
        // CWK2-0300 SI4 追加終了
        sb.append(", toAddress = ");
        sb.append(toAddress);
        sb.append(", fromAddress = ");
        sb.append(fromAddress);
        sb.append(", fromName = ");
        sb.append(fromName);
        sb.append(", renHaisnSId = ");
        sb.append(renHaisnSId);
        sb.append(", billList = ");
        sb.append(billList);
        sb.append(", sendMailAddress = ");
        sb.append(sendMailAddress);
        sb.append(htmlHonbun);
        sb.append(", htmlOutput = ");
        sb.append(htmlOutput);
        sb.append(", htmlHonbunFileName = ");
        sb.append(htmlHonbunFileName);
        sb.append(", htmlOutputFileName = ");
        sb.append(htmlOutputFileName);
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
        sb.append(", mailSendInfo = {");
        if (mailSendInfo == null) {
           sb.append(mailSendInfo);
       } else {
           int len = mailSendInfo.length;
           for (int i = 0; i < len; i++) {
               if (i > 0) {
                   sb.append(", ");
               }
               sb.append("[");
               sb.append(i);
               sb.append("] = ");
               sb.append((mailSendInfo[i] != null ? mailSendInfo[i].toString() : "null"));
           }
       }
       sb.append("}");
       sb.append(", renrakuResult = ");
       sb.append(renrakuResult);
       sb.append(", firstMailSendFlg = ");
       sb.append(firstMailSendFlg);
       sb.append(", firstInsertFlg = ");
       sb.append(firstInsertFlg);
       sb.append(", htmlName = ");
       sb.append(htmlName);

       // CWK2-0145 SI4 修正終了
        return sb.toString();
    }
}

/*
 * $Log: MailReqBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

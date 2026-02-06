package jp.co.ntt_f.ops.client.support.support.supportcontact.mailcontact;

// CWK2-0145 SI4 削除行
//import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] メール送信画面の画面間パラメータです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/05/11 CWK2-0145 SI4 対応。
 *            2007/01/31 v2_2-25 対応。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田尻 秀信
 * @author 2006/05/23 森 美也子 CWK2-0145 SI4 対応。
 * @author 2007/01/31 寺下 真理子 v2_2-25 対応。
 */
public class MailContactCP {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MailContactCP.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 東西OPC識別CDです。
     */
    private int opcSbtCd = NullValueConstants.INT_NULL;

    // CWK2-0145 SI4 削除開始
//    /**
//     * 対応基本IDです。
//     */
//    private long taiouId = NullValueConstants.LONG_NULL;
    // CWK2-0145 SI4 削除終了

    /**
     * 画面IDです。
     */
    private String gamenId = null;

    /**
     * 連絡先IDです。
     */
    private String renrakuId = null;

    /**
     * 連絡先区分です。
     */
    private int renrakuKbn = NullValueConstants.INT_NULL;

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

    // CWK2-0145 SI4 削除開始
//    /**
//     * 号器です。
//     */
//    private int goki = NullValueConstants.INT_NULL;
    // CWK2-0145 SI4 削除終了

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
     * メールアドレスです。
     * 0:会社
     * 1:携帯番号
     * 2:自宅
     */
    private String[] mailAddress = null;

    // CWK2-0145 SI4 削除開始
//    /**
//     * 0報連絡優先順位です。
//     */
//    private int yusenJun = NullValueConstants.INT_NULL;
//
//    /**
//     * 停電発生日時です。
//     */
//    private Timestamp tidenHatuDt;
//
//    /**
//     * 停電復旧日時です。
//     */
//    private Timestamp tidenHukuDt;
//
    // CWK2-0145 SI4 削除終了
    /**
     * 添付ファイル数です。
     */
    private int tempFileCnt = NullValueConstants.INT_NULL;

    /**
     * 添付ファイルです。
     */
    private List tempFile = new ArrayList();

    /**
     * XMLファイル内容（通常メール用）です。
     */
    private String xmlTextMail = null;

    /**
     * XMLファイル内容（iモード用）です。
     */
    private String xmlTextIMode = null;

    /**
     * XSLTファイル名（通常メール用）です。
     */
    private String xslFileMail = null;

    /**
     * XSLTファイル名（iモード用）です。
     */
    private String xslFileIMode = null;

    // CWK2-0145 SI4 削除開始
//    /**
//     * ビル情報リストです。
//     */
//    private List billInfo = new ArrayList();
    // CWK2-0145 SI4 削除終了

    /**
     * メーカ名CDです。
     */
    private int makerCd = NullValueConstants.INT_NULL;

    /**
     * メーカ連絡先CDです。
     */
    private int makerrenCd = NullValueConstants.INT_NULL;

    /**
     * 対応画面フラグです。
     */
    private boolean taiouGamenFlg = false;

    // CWK2-0145 SI4 削除開始
//    /**
//     * ブロック支店ＣＤです。
//     */
//    private int sitenCd = NullValueConstants.INT_NULL;
//
//    /**
//     * 県域支店ＣＤです。
//     */
//    private int eigyoCd = NullValueConstants.INT_NULL;
//
//    /**
//     * サービスセンタＣＤです。
//     */
//    private int scCd = NullValueConstants.INT_NULL;
//
//    /**
//     * 設置フロアＣＤです。
//     */
//    private int floorCd = NullValueConstants.INT_NULL;
//
//    /**
//     * 資産管理会社ＣＤです。
//     */
//    private int sisnkaiCd = NullValueConstants.INT_NULL;
//
//    /**
//     * ビル名称（混在）です。
//     */
//    private String billTaNm = null;
//
//    /**
//     * 設置フロア名称です。
//     */
//    private String floorNm = null;
//
//    /**
//     * 設置フロア名称（混在）です。
//     */
//    private String floorTaNm = null;
//
//    /**
//     * 資産管理会社ＣＤ（装置・混在）です。
//     */
//    private int sisnkaiSotaCd = NullValueConstants.INT_NULL;
//
//    /**
//     * 資産管理会社名称（混在）です。
//     */
//    private String sisnkaiTaNm = null;
//
//    /**
//     * 資産管理事業所ＣＤです。
//     */
//    private int sisnjgshCd = NullValueConstants.INT_NULL;
//
//    /**
//     * 資産管理事業所名称です。
//     */
//    private String sisnjgshNm = null;
//
//    /**
//     * 警報内容名称です。
//     */
//    private String keihouNm = null;
//
//    /**
//     * 警報種別名称です。
//     */
//    private String keihousbtNm = null;
//
//    /**
//     * 対応分類名称です。
//     */
//    private String taioubunruiNm = null;
//
//    /**
//     * 対応装置名称です。
//     */
//    private String taiouSotNm = null;
    // CWK2-0145 SI4 削除終了

    // CWK2-0145 SI4 追加開始
    /**
     * 送信情報です。
     */
    private MailTransmissionInfo[] mailTrnsInfo = null;
    // CWK2-0145 SI4 追加終了

    // v2_2-25 追加開始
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
    // v2_2-25 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MailContactCP() {
        mailAddress = new String[3];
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

    // CWK2-0145 SI4 削除開始
//    /**
//     * <p>[概 要] 対応基本IDを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 対応基本ID
//     */
//    public long getTaiouId() {
//        return taiouId;
//    }
//
//    /**
//     * <p>[概 要] 対応基本IDを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newTaiouId 対応基本ID
//     */
//    public void setTaiouId(long newTaiouId) {
//        taiouId = newTaiouId;
//    }
    // CWK2-0145 SI4 削除終了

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

    // CWK2-0145 SI4 削除開始
//    /**
//     * <p>[概 要] 号器を取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 号器
//     */
//    public int getGoki() {
//        return goki;
//    }
//
//    /**
//     * <p>[概 要] 号器を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newGoki 号器
//     */
//    public void setGoki(int newGoki) {
//        goki = newGoki;
//    }
    // CWK2-0145 SI4 削除終了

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

    // CWK2-0145 SI4 削除開始
//    /**
//     * <p>[概 要] 0報連絡優先順位を取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 0報連絡優先順位
//     */
//    public int getYusenJun() {
//        return yusenJun;
//    }
//
//    /**
//     * <p>[概 要] 0報連絡優先順位を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newYusenJun 0報連絡優先順位
//     */
//    public void setYusenJun(int newYusenJun) {
//        yusenJun = newYusenJun;
//    }
//
//    /**
//     * <p>[概 要] 停電発生日時を取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 停電発生日時
//     */
//    public Timestamp getTidenHatuDt() {
//        return tidenHatuDt;
//    }
//
//    /**
//     * <p>[概 要] 停電発生日時を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newTidenHatuDt 停電発生日時
//     */
//    public void setTidenHatuDt(Timestamp newTidenHatuDt) {
//        tidenHatuDt = newTidenHatuDt;
//    }
//
//    /**
//     * <p>[概 要] 停電復旧日時を取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 停電復旧日時
//     */
//    public Timestamp getTidenHukuDt() {
//        return tidenHukuDt;
//    }
//
//    /**
//     * <p>[概 要] 停電復旧日時を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newTidenHukuDt 停電復旧日時
//     */
//    public void setTidenHukuDt(Timestamp newTidenHukuDt) {
//        tidenHukuDt = newTidenHukuDt;
//    }
    // CWK2-0145 SI4 削除終了

    /**
     * <p>[概 要] 添付ファイル数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 添付ファイル数
     */
    public int getTempFileCnt() {
        return tempFileCnt;
    }

    /**
     * <p>[概 要] 添付ファイル数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTempFileCnt 添付ファイル数
     */
    public void setTempFileCnt(int newTempFileCnt) {
        tempFileCnt = newTempFileCnt;
    }

    /**
     * <p>[概 要] XMLファイル内容（通常メール用）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return XMLファイル内容（通常メール用）
     */
    public String getXmlTextMail() {
        return xmlTextMail;
    }

    /**
     * <p>[概 要] XMLファイル内容（通常メール用）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newXmlTextMail XMLファイル内容（通常メール用）
     */
    public void setXmlTextMail(String newXmlTextMail) {
        xmlTextMail = newXmlTextMail;
    }

    /**
     * <p>[概 要] XMLファイル内容（iモード用）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return XMLファイル内容（iモード用）
     */
    public String getXmlTextIMode() {
        return xmlTextIMode;
    }

    /**
     * <p>[概 要] XMLファイル内容（iモード用）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newXmlTextIMode XMLファイル内容（iモード用）
     */
    public void setXmlTextIMode(String newXmlTextIMode) {
        xmlTextIMode = newXmlTextIMode;
    }

    /**
     * <p>[概 要] XSLTファイル名（通常メール用）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return XSLTファイル名（通常メール用）
     */
    public String getXslFileMail() {
        return xslFileMail;
    }

    /**
     * <p>[概 要] XSLTファイル名（通常メール用）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newXslFileMail XSLTファイル名（通常メール用）
     */
    public void setXslFileMail(String newXslFileMail) {
        xslFileMail = newXslFileMail;
    }

    /**
     * <p>[概 要] XSLTファイル名（iモード用）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return XSLTファイル名（iモード用）
     */
    public String getXslFileIMode() {
        return xslFileIMode;
    }

    /**
     * <p>[概 要] XSLTファイル名（iモード用）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newXslFileIMode XSLTファイル名（iモード用）
     */
    public void setXslFileIMode(String newXslFileIMode) {
        xslFileIMode = newXslFileIMode;
    }

    /**
     * <p>[概 要] 添付ファイルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 添付ファイル
     */
    public List getTempFile() {
        return tempFile;
    }

    /**
     * <p>[概 要] 添付ファイルを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTempFile 添付ファイル
     */
    public void setTempFile(List newTempFile) {
        tempFile = newTempFile;
    }

    // CWK2-0145 SI4 削除開始
//    /**
//     * <p>[概 要] ビル情報を返します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return ビル情報
//     */
//    public List getBillInfo() {
//        return billInfo;
//    }
//
//    /**
//     * <p>[概 要] ビル情報を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newBillInfo ビル情報
//     */
//    public void setBillInfo(List newBillInfo) {
//        billInfo = newBillInfo;
//    }
    // CWK2-0145 SI4 削除終了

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

    // CWK2-0145 SI4 削除開始
//    /**
//     * <p>[概 要] ビル名称（混在）を返します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return ビル名称（混在）
//     */
//    public String getBillTaNm() {
//        return billTaNm;
//    }
//
//    /**
//     * <p>[概 要] ビル名称（混在）を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newBillTaNm ビル名称（混在）
//     */
//    public void setBillTaNm(String newBillTaNm) {
//        billTaNm = newBillTaNm;
//    }
//
//    /**
//     * <p>[概 要] 設置フロア名称を返します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 設置フロア名称
//     */
//    public String getFloorNm() {
//        return floorNm;
//    }
//
//    /**
//     * <p>[概 要] 設置フロア名称を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newFloorNm 設置フロア名称
//     */
//    public void setFloorNm(String newFloorNm) {
//        floorNm = newFloorNm;
//    }
//
//    /**
//     * <p>[概 要] 設置フロア名称（混在）を返します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 設置フロア名称（混在）
//     */
//    public String getFloorTaNm() {
//        return floorTaNm;
//    }
//
//    /**
//     * <p>[概 要] 設置フロア名称（混在）を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newFloorTaNm 設置フロア名称（混在）
//     */
//    public void setFloorTaNm(String newFloorTaNm) {
//        floorTaNm = newFloorTaNm;
//    }
//
//    /**
//     * <p>[概 要] 警報内容名称を返します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 警報内容名称
//     */
//    public String getKeihouNm() {
//        return keihouNm;
//    }
//
//    /**
//     * <p>[概 要] 警報内容名称を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newKeihouNm 警報内容名称
//     */
//    public void setKeihouNm(String newKeihouNm) {
//        keihouNm = newKeihouNm;
//    }
//
//    /**
//     * <p>[概 要] 警報種別名称を返します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 警報種別名称
//     */
//    public String getKeihousbtNm() {
//        return keihousbtNm;
//    }
//
//    /**
//     * <p>[概 要] 警報種別名称を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newKeihousbtNm 警報種別名称
//     */
//    public void setKeihousbtNm(String newKeihousbtNm) {
//        keihousbtNm = newKeihousbtNm;
//    }
//
//    /**
//     * <p>[概 要] 資産管理事業所ＣＤを返します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 資産管理事業所ＣＤ
//     */
//    public int getSisnjgshCd() {
//        return sisnjgshCd;
//    }
//
//    /**
//     * <p>[概 要] 資産管理事業所ＣＤを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newSisnjgshCd 資産管理事業所ＣＤ
//     */
//    public void setSisnjgshCd(int newSisnjgshCd) {
//        sisnjgshCd = newSisnjgshCd;
//    }
//
//    /**
//     * <p>[概 要] 資産管理会社ＣＤ（装置・混在）を返します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 資産管理会社ＣＤ（装置・混在）
//     */
//    public int getSisnkaiSotaCd() {
//        return sisnkaiSotaCd;
//    }
//
//    /**
//     * <p>[概 要] 資産管理会社ＣＤ（装置・混在）を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newSisnkaiSotaCd 資産管理会社ＣＤ（装置・混在）
//     */
//    public void setSisnkaiSotaCd(int newSisnkaiSotaCd) {
//        sisnkaiSotaCd = newSisnkaiSotaCd;
//    }
//
//    /**
//     * <p>[概 要] 資産管理会社名称（混在）を返します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 資産管理会社名称（混在）
//     */
//    public String getSisnkaiTaNm() {
//        return sisnkaiTaNm;
//    }
//
//    /**
//     * <p>[概 要] 資産管理会社名称（混在）を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newSisnkaiTaNm 資産管理会社名称（混在）
//     */
//    public void setSisnkaiTaNm(String newSisnkaiTaNm) {
//        sisnkaiTaNm = newSisnkaiTaNm;
//    }
//
//    /**
//     * <p>[概 要] ブロック支店CDを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return ブロック支店CD
//     */
//    public int getSitenCd() {
//        return sitenCd;
//    }
//
//    /**
//     * <p>[概 要] ブロック支店CDを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newSitenCd ブロック支店CD
//     */
//    public void setSitenCd(int newSitenCd) {
//        sitenCd = newSitenCd;
//    }
//
//    /**
//     * <p>[概 要] 県域支店CDを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 県域支店CD
//     */
//    public int getEigyoCd() {
//        return eigyoCd;
//    }
//
//    /**
//     * <p>[概 要] 県域支店CDを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newEigyoCd 県域支店CD
//     */
//    public void setEigyoCd(int newEigyoCd) {
//        eigyoCd = newEigyoCd;
//    }
//
//    /**
//     * <p>[概 要] サービスセンタCDを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return サービスセンタCD
//     */
//    public int getScCd() {
//        return scCd;
//    }
//
//    /**
//     * <p>[概 要] サービスセンタCDを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newScCd サービスセンタCD
//     */
//    public void setScCd(int newScCd) {
//        scCd = newScCd;
//    }
//
//    /**
//     * <p>[概 要] 設置フロアCDを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 設置フロアCD
//     */
//    public int getFloorCd() {
//        return floorCd;
//    }
//
//    /**
//     * <p>[概 要] 設置フロアCDを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newFloorCd 設置フロアCD
//     */
//    public void setFloorCd(int newFloorCd) {
//        floorCd = newFloorCd;
//    }
//
//    /**
//     * <p>[概 要] 資産管理会社CDを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 資産管理会社CD
//     */
//    public int getSisnkaiCd() {
//        return sisnkaiCd;
//    }
//
//    /**
//     * <p>[概 要] 資産管理会社CDを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newSisnkaiCd 資産管理会社CD
//     */
//    public void setSisnkaiCd(int newSisnkaiCd) {
//        sisnkaiCd = newSisnkaiCd;
//    }
//
//    /**
//     * <p>[概 要] 対応分類名称を返します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 対応分類名称
//     */
//    public String getTaioubunruiNm() {
//        return taioubunruiNm;
//    }
//
//    /**
//     * <p>[概 要] 対応分類名称を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newTaioubunruiNm 対応分類名称
//     */
//    public void setTaioubunruiNm(String newTaioubunruiNm) {
//        taioubunruiNm = newTaioubunruiNm;
//    }
//
//    /**
//     * <p>[概 要] 対応装置名称を返します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 対応装置名称
//     */
//    public String getTaiouSotNm() {
//        return taiouSotNm;
//    }
//
//    /**
//     * <p>[概 要] 対応装置名称を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newTaiouSotNm 対応装置名称
//     */
//    public void setTaiouSotNm(String newTaiouSotNm) {
//        taiouSotNm = newTaiouSotNm;
//    }
//
//    /**
//     * <p>[概 要] 資産管理事業所名称を返します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 資産管理事業所名称
//     */
//    public String getSisnjgshNm() {
//        return sisnjgshNm;
//    }
//
//    /**
//     * <p>[概 要] 資産管理事業所名称を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newSisnjgshNm 資産管理事業所名称
//     */
//    public void setSisnjgshNm(String newSisnjgshNm) {
//        sisnjgshNm = newSisnjgshNm;
//    }
    // CWK2-0145 SI4 削除終了

    // CWK2-0145 SI4 追加開始
    /**
     * <p>[概 要] 送信情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0145 SI4 対応により追加。</p>
     * @return 送信情報
     */
    public MailTransmissionInfo[] getTransmitInfo() {
        return mailTrnsInfo;
    }

    /**
     * <p>[概 要] 送信情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0145 SI4 対応により追加。</p>
     * @param newMailTrnsInfo 送信情報
     */
    public void setTransmitInfo(MailTransmissionInfo[] newMailTrnsInfo) {
        this.mailTrnsInfo = newMailTrnsInfo;
    }
    // CWK2-0145 SI4 追加終了

    //v2_2-25 追加開始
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
    //v2_2-25 追加終了

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());
        sb.append(", opcSbtCd = ");
        sb.append(opcSbtCd);
        // CWK2-0145 SI4 削除開始
//        sb.append(", taiouId = ");
//        sb.append(taiouId);
        // CWK2-0145 SI4 削除終了
        sb.append(", gamenId = ");
        sb.append(gamenId);
        sb.append(", renrakuId = ");
        sb.append(renrakuId);
        sb.append(", renrakuKbn = ");
        sb.append(renrakuKbn);
        sb.append(", keihoId = ");
        sb.append(keihoId);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        // CWK2-0145 SI4 削除開始
//        sb.append(", goki = ");
//        sb.append(goki);
        // CWK2-0145 SI4 削除終了
        sb.append(", renrakuCompNm = ");
        sb.append(renrakuCompNm);
        sb.append(", renrakuBumnNm = ");
        sb.append(renrakuBumnNm);
        sb.append(", renrakuAiteNm = ");
        sb.append(renrakuAiteNm);
        sb.append(", mailAddress = ");
        sb.append(mailAddress);
        sb.append(", xmlTextMail = ");
        sb.append(xmlTextMail);
        sb.append(", xmlTextIMode = ");
        sb.append(xmlTextIMode);
        sb.append(", xslFileMail = ");
        sb.append(xslFileMail);
        sb.append(", xslFileIMode = ");
        sb.append(xslFileIMode);
        // CWK2-0145 SI4 削除開始
//        sb.append(", billInfo = ");
//        sb.append(billInfo);
        // CWK2-0145 SI4 削除終了
        sb.append(", makerCd = ");
        sb.append(makerCd);
        sb.append(", makerrenCd = ");
        sb.append(makerrenCd);
        sb.append(", taiouGamenFlg = ");
        sb.append(taiouGamenFlg);
        sb.append(", tempFileCnt = ");
        sb.append(tempFileCnt);
        sb.append(", tempFile = ");
        sb.append(tempFile);
        //v2_2-25 追加開始
        sb.append(", sitenCd = ");
        sb.append(sitenCd);
        sb.append(", eigyoCd = ");
        sb.append(eigyoCd);
        sb.append(", scCd = ");
        sb.append(scCd);
        //v2_2-25 追加終了 
        
        // CWK2-0145 SI4 削除開始
//        sb.append(", sitenCd = ");
//        sb.append(sitenCd);
//        sb.append(", eigyoCd = ");
//        sb.append(eigyoCd);
//        sb.append(", scCd = ");
//        sb.append(scCd);
//        sb.append(", floorCd = ");
//        sb.append(floorCd);
//        sb.append(", sisnkaiCd = ");
//        sb.append(sisnkaiCd);
//        sb.append(", billTaNm = ");
//        sb.append(billTaNm);
//        sb.append(", floorNm = ");
//        sb.append(floorNm);
//        sb.append(", floorTaNm = ");
//        sb.append(floorTaNm);
//        sb.append(", sisnkaiSotaCd = ");
//        sb.append(sisnkaiSotaCd);
//        sb.append(", sisnkaiTaNm = ");
//        sb.append(sisnkaiTaNm);
//        sb.append(", sisnjgshCd = ");
//        sb.append(sisnjgshCd);
//        sb.append(", sisnjgshNm = ");
//        sb.append(sisnjgshNm);
//        sb.append(", keihouNm = ");
//        sb.append(keihouNm);
//        sb.append(", keihousbtNm = ");
//        sb.append(keihousbtNm);
//        sb.append(", taioubunruiNm = ");
//        sb.append(taioubunruiNm);
//        sb.append(", taiouSotNm = ");
//        sb.append(taiouSotNm);
        // CWK2-0145 SI4 削除終了
        // CWK2-0145 SI4 追加開始
        if (mailTrnsInfo == null) {
            sb.append(", mailTrnsInfo = ");
            sb.append(mailTrnsInfo);
        } else {
            int len = mailTrnsInfo.length;
            for (int i = 0; i < len; i++) {
                if (i == 0) {
                    sb.append(", mailTrnsInfo = {");
                }
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append("[");
                sb.append(i);
                sb.append("]");
                sb.append((mailTrnsInfo[i] != null ? mailTrnsInfo[i].toString() : "null"));
            }
        }
        sb.append("}");
        // CWK2-0145 SI4 追加終了

        return sb.toString();
    }
}

/*
 * $Log: MailContactCP.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

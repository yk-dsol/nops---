package jp.co.ntt_f.ops.client.support.contact.contactlist.contactlist;

import java.util.ArrayList;
import java.util.List;

// CWK2-0051 PT2 追加開始
import jp.co.ntt_f.ops.client.common.transitioncontrol.ITransitionControlData;
import jp.co.ntt_f.ops.client.common.transitioncontrol.NotSupportedException;
// CWK2-0051 PT2 追加終了
import jp.co.ntt_f.ops.client.support.support.supportcontact.common.IContactListCP;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 連絡先一覧画面のの画面間パラメータです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7, WebLogic 10.3.5</p>
 * <p>[履 歴] 2006/06/28 CWK2-0051 PT2 対応。
 *            2006/07/20 CWK2-0276 PT2 対応。
 *            2012/06/25 II-V1-5-7 変更。</p>
 * <p>Copyright(c) 2005,2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 白石 昌照
 * @author 2006/06/28 和泉 龍 CWK2-0051 PT2対応
 * @author 2006/07/20 武正 貴嗣 CWK2-0276 PT2
 * @author 2012/06/25 林 範そく II-V1-5-7 変更
 */
// CWK2-0051 PT2 修正開始
//public class ContactListCP implements IContactListCP {
public class ContactListCP implements IContactListCP ,
        ITransitionControlData {
// CWK2-0051 PT2 修正終了
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ContactListCP.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    // II-V1-5-7 削除開始
    ///**
    // * 地図の画面ＩＤです。
    // */
    //public static final String GAMEN_ID_TIZU = "TIZU";
    // II-V1-5-7 削除終了

    /**
     * 東西OPC識別CDです。
     */
    private int opcSbtCd = NullValueConstants.INT_NULL;

    /**
     * 対応基本IDです。
     */
    private long taiouId = NullValueConstants.LONG_NULL;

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

    /**
     * ビルIDです。
     */
    private String billId = null;

    /**
     * 監視装置IDです。
     */
    private String sotiId = null;

    /**
     * 警報IDです。
     */
    private long keihoId = NullValueConstants.LONG_NULL;

    /**
     * 出力帳票データです。
     */
    private String tyoSyoData = null;

    /**
     * 起動元画面IDです。
     */
    private String gamenId = null;

    /**
     * 添付ファイル数です。
     */
    private int tempFileCnt = NullValueConstants.INT_NULL;

    /**
     * PC画面出力用帳票出力イメージXMLです。
     */
    private String pcImageXml = null;

    /**
     * i-mode出力用帳票出力イメージXMLです。
     */
    private String imImageXml = null;

    /**
     * PC画面出力用XSLTファイル名です。
     */
    private String pcXsltFileNm = null;

    /**
     * i-mode出力用XSLTファイル名です。
     */
    private String imXsltFileNm = null;

    /**
     * 添付ファイルです。
     */
    private List tempFile = new ArrayList();

    /**
     * 号器です。
     */
    private int goki = NullValueConstants.INT_NULL;

    /**
     * 設置フロアCDです。
     */
    private int floorCd = NullValueConstants.INT_NULL;

    /**
     * 連絡先区分です。
     */
    private int renrakuKbn = NullValueConstants.INT_NULL;

    /**
     * 対応画面フラグです。
     */
    private boolean taiouGamenFlg = false;

    // CWK2-0276 PT2 削除開始
//    /**
//     * ０報・終報連絡必要数です。
//     */
//    private int zerohouSu = NullValueConstants.INT_NULL;
    // CWK2-0276 PT2 削除開始

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ContactListCP() {
        super();
    }

    /**
     * ビル名称(混在)です。
     */
    private String billTaNm;

    /**
     * 設置フロア名称(混在)です。
     */
    private String floorTaNm;

    /**
     * 警報内容名称(混在)です。
     */
    private String keihouTaNm;

    /**
     * 警報種別名称です。
     */
    private String keihousbtNm;

    /**
     * 資産管理事業所CDです。
     */
    private int sisnjgshCd = NullValueConstants.INT_NULL;

    /**
     * 資産管理会社ＣＤ（ビル）です。
     */
    private int sisnkaiCd = NullValueConstants.INT_NULL;

    /**
     * 資産管理会社CD(装置･混在)です。
     */
    private int sisnkaiSotaCd = NullValueConstants.INT_NULL;

    /**
     * 資産管理会社名称(混在)です。
     */
    private String sisnkaiTaNm;

    /**
     * 対応分類名称です。
     */
    private String taioubunruiNm;

    /**
     * 対応装置名称です。
     */
    private String taiouSotNm;

    /**
     * <p>[概 要] コピーコンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param paramCp 対象の電文
     */
    public ContactListCP(IContactListCP paramCp) {
        super();
        this.setGamenId(paramCp.getGamenId());
        this.setOpcSbtCd(paramCp.getOpcSbtCd());
        this.setTaiouId(paramCp.getTaiouId());
        this.setSitenCd(paramCp.getSitenCd());
        this.setEigyoCd(paramCp.getEigyoCd());
        this.setScCd(paramCp.getScCd());
        this.setBillId(paramCp.getBillId());
        this.setSotiId(paramCp.getSotiId());
        this.setKeihoId(paramCp.getKeihoId());
        this.setTyoSyoData(paramCp.getTyoSyoData());
        this.setTempFileCnt(paramCp.getTempFileCnt());
        this.setPcImageXml(paramCp.getPcImageXml());
        this.setImImageXml(paramCp.getImImageXml());
        this.setPcXsltFileNm(paramCp.getPcXsltFileNm());
        this.setImXsltFileNm(paramCp.getImXsltFileNm());
        this.setTempFile(paramCp.getTempFile());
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
     * <p>[概 要] 出力帳票データを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 出力帳票データ
     */
    public String getTyoSyoData() {
        return tyoSyoData;
    }

    /**
     * <p>[概 要] 出力帳票データを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTyoSyoData 出力帳票データ
     */
    public void setTyoSyoData(String newTyoSyoData) {
        tyoSyoData = newTyoSyoData;
    }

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
     * <p>[概 要] 添付ファイル数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 添付ファイル数
     */
    public int getTempSuu() {
        return tempFileCnt;
    }

    /**
     * <p>[概 要] 添付ファイル数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTempSuu 添付ファイル数
     */
    public void setTempSuu(int newTempSuu) {
        tempFileCnt = newTempSuu;
    }

    /**
     * <p>[概 要] 起動元画面IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 起動元画面ID
     */
    public String getGamenId() {
        return this.gamenId;
    }

    /**
     * <p>[概 要] 起動元画面IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGamenId 起動元画面ID
     */
    public void setGamenId(String newGamenId) {
        this.gamenId = newGamenId;
    }

    /**
     * <p>[概 要]PC画面出力用帳票出力イメージXMLを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return PC画面出力用帳票出力イメージXML
     */
    public String getPcImageXml() {
        return pcImageXml;
    }

    /**
     * <p>[概 要] PC画面出力用帳票出力イメージXMLを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPcImageXml PC画面出力用帳票出力イメージXML
     */
    public void setPcImageXml(String newPcImageXml) {
        pcImageXml = newPcImageXml;
    }

    /**
     * <p>[概 要] i-mode出力用帳票出力イメージXMLを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return i-mode出力用帳票出力イメージXML
     */
    public String getImImageXml() {
        return imImageXml;
    }

    /**
     * <p>[概 要] i-mode出力用帳票出力イメージXMLを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newImImageXml i-mode出力用帳票出力イメージXML
     */
    public void setImImageXml(String newImImageXml) {
        imImageXml = newImImageXml;
    }

    /**
     * <p>[概 要] PC画面出力用XSLTファイル名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return PC画面出力用XSLTファイル名
     */
    public String getPcXsltFileNm() {
        return pcXsltFileNm;
    }

    /**
     * <p>[概 要] PC画面出力用XSLTファイル名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPcXsltFileNm PC画面出力用XSLTファイル名
     */
    public void setPcXsltFileNm(String newPcXsltFileNm) {
        pcXsltFileNm = newPcXsltFileNm;
    }

    /**
     * <p>[概 要] i-mode出力用XSLTファイル名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return i-mode出力用XSLTファイル名
     */
    public String getImXsltFileNm() {
        return imXsltFileNm;
    }

    /**
     * <p>[概 要] i-mode出力用XSLTファイル名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newImXsltFileNm i-mode出力用XSLTファイル名
     */
    public void setImXsltFileNm(String newImXsltFileNm) {
        imXsltFileNm = newImXsltFileNm;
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

    /**
     * <p>[概 要] 設備フロアCDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備フロアCD
     */
    public int getFloorCd() {
        return floorCd;
    }

    /**
     * <p>[概 要] 設備フロアCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorCd 設備フロアCD
     */
    public void setFloorCd(int newFloorCd) {
        floorCd = newFloorCd;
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

    // CWK2-0276 PT2 削除開始
//    /**
//     * <p>[概 要] ０報・終報連絡必要数を返します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return ０報・終報連絡必要数
//     */
//    public int getZerohouSu() {
//        return zerohouSu;
//    }
//    /**
//     * <p>[概 要] ０報・終報連絡必要数を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newZerohouSu ０報・終報連絡必要数
//     */
//    public void setZerohouSu(int newZerohouSu) {
//        zerohouSu = newZerohouSu;
//    }
    // CWK2-0276 PT2 削除終了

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
     * <p>[概 要] 2重生成判定で使用する対応基本IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0051 PT2対応により追加。</p>
     * @return 対応基本ID
     * @throws NotSupportedException オペレーションをサポートしていない場合
     */
    public long getSupportBasicId() throws NotSupportedException {
        throw new NotSupportedException();
    }

    /**
     * <p>[概 要] 2重生成判定で使用する警報IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0051 PT2対応により追加。</p>
     * @return 警報ID
     * @throws NotSupportedException オペレーションをサポートしていない場合
     */
    public long getAlarmId() throws NotSupportedException {
        throw new NotSupportedException();
    }

    /**
     * <p>[概 要] 2重生成判定で使用するビルIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0051 PT2対応により追加。</p>
     * @return ビルID
     * @throws NotSupportedException オペレーションをサポートしていない場合
     */
    public String getBilId() throws NotSupportedException {
        throw new NotSupportedException();
    }

    /**
     * <p>[概 要] 2重生成判定で使用する明細IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0051 PT2対応により追加。</p>
     * @return 明細ID
     * @throws NotSupportedException オペレーションをサポートしていない場合
     */
    public long getRowId() throws NotSupportedException {
        throw new NotSupportedException();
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
        sb.append(", opcSbtCd = ");
        sb.append(opcSbtCd);
        sb.append(", taiouId = ");
        sb.append(taiouId);
        sb.append(", sitenCd = ");
        sb.append(sitenCd);
        sb.append(", eigyoCd = ");
        sb.append(eigyoCd);
        sb.append(", scCd = ");
        sb.append(scCd);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", floorCd = ");
        sb.append(floorCd);
        sb.append(", goki = ");
        sb.append(goki);
        sb.append(", keihoId = ");
        sb.append(keihoId);
        sb.append(", tyoSyoData = ");
        sb.append(tyoSyoData);
        sb.append(", gamenId = ");
        sb.append(gamenId);
        sb.append(", renrakuKbn = ");
        sb.append(renrakuKbn);
        sb.append(", tempFileCnt = ");
        sb.append(tempFileCnt);
        sb.append(", tempFile = ");
        sb.append(tempFile);
        sb.append(", pcImageXml = ");
        sb.append(pcImageXml);
        sb.append(", imImageXml = ");
        sb.append(imImageXml);
        sb.append(", pcXsltFileNm = ");
        sb.append(pcXsltFileNm);
        sb.append(", imXsltFileNm = ");
        sb.append(imXsltFileNm);
        sb.append(", taiouGamenFlg = ");
        sb.append(taiouGamenFlg);
        // CWK2-0276 PT2 削除開始
//        sb.append(", zerohouSu = ");
//        sb.append(zerohouSu);
        // CWK2-0276 PT2 削除終了
        sb.append(", billTaNm = ");
        sb.append(billTaNm);
        sb.append(", floorTaNm = ");
        sb.append(floorTaNm);
        sb.append(", keihouTaNm = ");
        sb.append(keihouTaNm);
        sb.append(", keihousbtNm = ");
        sb.append(keihousbtNm);
        sb.append(", sisnjgshCd = ");
        sb.append(sisnjgshCd);
        sb.append(", sisnkaiCd = ");
        sb.append(sisnkaiCd);
        sb.append(", sisnkaiSotaCd = ");
        sb.append(sisnkaiSotaCd);
        sb.append(", sisnkaiTaNm = ");
        sb.append(sisnkaiTaNm);
        sb.append(", taioubunruiNm = ");
        sb.append(taioubunruiNm);
        sb.append(", taiouSotNm = ");
        sb.append(taiouSotNm);
        // CWK2-0051 PT2 追加開始
        sb.append(", supportBasicId = NotSupported");
        sb.append(", alarmId = NotSupported");
        sb.append(", bilId = NotSupported");
        sb.append(", rowId = NotSupported");
        // CWK2-0051 PT2 追加終了

        return sb.toString();
    }

}

/*
 * $Log: ContactListCP.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

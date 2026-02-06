package jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupothercoassteng;

import java.util.List;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 他社資産エンジン解除設定画面のCS間メッセージです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 平田 幸士
 * @see AbstractCsMessage
 */
public final class SetupOtherCoAsstEngBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupOtherCoAsstEngBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージIDです。
     */
    public static final String MESSAGE_ID = "AB0018";

    /**
     * プロセスIDです。
     */
    private String processId = null;

    /**
     * DBLINK名です。
     */
    private String dbLinkNm = null;

    /**
     * 画面間パラメータ端末管理IDです。
     */
    private String selectedTermId = null;

    /**
     * エンジン検索行のコレクションです。
     */
    private List engList = null;

    /**
     * 監視解除エンジン行(inData)のコレクションです。
     */
    private List inCnclList = null;

    /**
     * 監視解除エンジン行(outData)のコレクションです。
     */
    private List outCnclList = null;

    /**
     * エリア支店コンボボックス表示用のコレクションです。
     */
    private List areaList = null;

    /**
     * 県域支店コンボボックス表示用のコレクションです。
     */
    private List prefList = null;

    /**
     * サービスセンタコンボボックス表示用のコレクションです。
     */
    private List scList = null;

    /**
     * ビルコンボボックス表示用のコレクションです。
     */
    private List bilList = null;

    /**
     * ブロック支店CDです。
     */
    private int sitenCd = NullValueConstants.INT_NULL;

    /**
     * ブロック支店名称です。
     */
    private String sitenNm = null;

    /**
     * 県域支店CDです。
     */
    private int prefCd = NullValueConstants.INT_NULL;

    /**
     * 県域支店名称です。
     */
    private String prefName = null;

    /**
     * サービスセンタCDです。
     */
    private int scCd = NullValueConstants.INT_NULL;

    /**
     * サービスセンタ名称です。
     */
    private String scNm = null;

    /**
     * ビルIDです。
     */
    private String billId = null;

    /**
     * ビル名称です。
     */
    private String billNm = null;

    /**
     * 共有フラグです。
     */
    private int kyoyuFlg = 0;

    /**
     * 設置フロアCDです。
     */
    private int floorCd = NullValueConstants.INT_NULL;

    /**
     * 設置フロア名称です。
     */
    private String floorNm = null;

    /**
     * 監視装置名称（共有）です。
     */
    private String sotiNameOwnership = null;

    /**
     * 監視装置名称（個別）です。
     */
    private String sotiNameIndividual = null;

    /**
     * 号器です。
     */
    private int goki = NullValueConstants.INT_NULL;

    /**
     * 資産管理会社名称です。
     */
    private String sisnkaiNm = null;

    /**
     * 資産管理会社CDです。
     */
    private int sisnkaiCd;

    /**
     * コンボボックス種別フラグです。
     */
    private int cmbFlg;

    /**
     * ビルランク記号です。
     */
    private String billRank = null;

    /**
     * DBLINKアクセスを制限する為のチェック用の東西OPC識別CDです。
     */
    private int checkOpcSbt = NullValueConstants.INT_NULL;

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * 監視解除状態です。(1:監視解除状態,0:通常)
     */
    private int monitorCanclSts;

    /**
     * 機器品名ＣＤです。
     */
    private long kikiCd = NullValueConstants.LONG_NULL;

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage リクエストメッセージ
     */
    public SetupOtherCoAsstEngBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SetupOtherCoAsstEngBO() {
        super();
        setMessageId(MESSAGE_ID);
    }



    /**
     * <p>[概 要] エンジン検索行を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   エンジン検索行
     */
    public List getEngList() {
        return engList;
    }

    /**
     * <p>[概 要] エンジン検索行を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newEngList エンジン検索行
     */
    public void setEngList(List newEngList) {
        engList = newEngList;
    }

    /**
     * <p>[概 要] 監視解除エンジン行(inData)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   監視解除エンジン行(inData)
     */
    public List getInCnclList() {
        return inCnclList;
    }

    /**
     * <p>[概 要] 監視解除エンジン行(inData)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newInCnclList 監視解除エンジン行(inData)
     */
    public void setInCnclList(List newInCnclList) {
        inCnclList = newInCnclList;
    }

    /**
     * <p>[概 要] 監視解除エンジン行(outData)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return outCnclList 監視解除エンジン行(outData)
     */
    public List getOutCnclList() {
        return outCnclList;
    }

    /**
     * <p>[概 要] 監視解除エンジン行(outData)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newOutCnclList 監視解除エンジン行(outData)
     */
    public void setOutCnclList(List newOutCnclList) {
        outCnclList = newOutCnclList;
    }

    /**
     * <p>[概 要] エリア支店コンボボックス表示用リストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   エリア支店コンボボックス表示用リスト
     */
    public List getAreaList() {
        return areaList;
    }

    /**
     * <p>[概 要] エリア支店コンボボックス表示用リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newAreaList エリア支店コンボボックス表示用リスト
     */
    public void setAreaList(List newAreaList) {
        areaList = newAreaList;
    }

    /**
     * <p>[概 要] 県域支店コンボボックス表示用リストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return prefList 県域支店コンボボックス表示用リスト
     */
    public List getPrefList() {
        return prefList;
    }

    /**
     * <p>[概 要] 県域支店コンボボックス表示用リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newPrefList 県域支店コンボボックス表示用リスト
     */
    public void setPrefList(List newPrefList) {
        prefList = newPrefList;
    }

    /**
     * <p>[概 要] サービスセンタコンボボックス表示用リストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   サービスセンタコンボボックス表示用リスト
     */
    public List getScList() {
        return scList;
    }

    /**
     * <p>[概 要] サービスセンタコンボボックス表示用リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newScList サービスセンタコンボボックス表示用リスト
     */
    public void setScList(List newScList) {
        scList = newScList;
    }

    /**
     * <p>[概 要] ビルコンボボックス表示用リストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   ビルコンボボックス表示用リスト
     */
    public List getBilList() {
        return bilList;
    }

    /**
     * <p>[概 要] ビルコンボボックス表示用リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newBilList ビルコンボボックス表示用リスト
     */
    public void setBilList(List newBilList) {
        bilList = newBilList;
    }

    /**
     * <p>[概 要] プロセスIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   プロセスID
     */
    public String getProcessId() {
        return processId;
    }

    /**
     * <p>[概 要] プロセスIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newProcessId プロセスID
     */
    public void setProcessId(String newProcessId) {
        processId = newProcessId;
    }

    /**
     * <p>[概 要] DBLINK名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   DBLINK名
     */
    public String getDbLinkNm() {
        return dbLinkNm;
    }

    /**
     * <p>[概 要] DBLINK名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newDbLinkNm DBLINK名
     */
    public void setDbLinkNm(String newDbLinkNm) {
        dbLinkNm = newDbLinkNm;
    }

    /**
     * <p>[概 要] 画面間パラメータ端末管理IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   画面間パラメータ端末管理ID
     */
    public String getSelectedTermId() {
        return selectedTermId;
    }

    /**
     * <p>[概 要] 画面間パラメータ端末管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newSelectedTermId 画面間パラメータ端末管理ID
     */
    public void setSelectedTermId(String newSelectedTermId) {
        selectedTermId = newSelectedTermId;
    }

    /**
     * <p>[概 要] ブロック支店CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   ブロック支店CD
     */
    public int getSitenCd() {
        return sitenCd;
    }

    /**
     * <p>[概 要] ブロック支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newSitenCd ブロック支店CD
     */
    public void setSitenCd(int newSitenCd) {
        sitenCd = newSitenCd;
    }

    /**
     * <p>[概 要] ブロック支店名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   ブロック支店名称
     */
    public String getSitenNm() {
        return sitenNm;
    }

    /**
     * <p>[概 要] ブロック支店名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newSitenNm ブロック支店名称
     */
    public void setSitenNm(String newSitenNm) {
        sitenNm = newSitenNm;
    }

    /**
     * <p>[概 要] 県域支店CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   県域支店CD
     */
    public int getPrefCd() {
        return prefCd;
    }

    /**
     * <p>[概 要] 県域支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newPrefCd 県域支店CD
     */
    public void setPrefCd(int newPrefCd) {
        prefCd = newPrefCd;
    }

    /**
     * <p>[概 要] 県域支店名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   県域支店名称
     */
    public String getPrefName() {
        return prefName;
    }

    /**
     * <p>[概 要] 県域支店名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newPrefName 県域支店名称
     */
    public void setPrefName(String newPrefName) {
        prefName = newPrefName;
    }

    /**
     * <p>[概 要] サービスセンタCDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   サービスセンタCD
     */
    public int getScCd() {
        return scCd;
    }

    /**
     * <p>[概 要] サービスセンタCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newScCd サービスセンタCD
     */
    public void setScCd(int newScCd) {
        scCd = newScCd;
    }

    /**
     * <p>[概 要] サービスセンタ名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   サービスセンタ名称
     */
    public String getScNm() {
        return scNm;
    }

    /**
     * <p>[概 要] サービスセンタ名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param     newScNm サービスセンタ名称
     */
    public void setScNm(String newScNm) {
        scNm = newScNm;
    }

    /**
     * <p>[概 要] ビルIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   ビルID
     */
    public String getBillId() {
        return billId;
    }

    /**
     * <p>[概 要] ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newBillId ビルID
     */
    public void setBillId(String newBillId) {
        billId = newBillId;
    }

    /**
     * <p>[概 要] ビル名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   ビル名称
     */
    public String getBillNm() {
        return billNm;
    }

    /**
     * <p>[概 要] ビル名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newBillNm ビル名称
     */
    public void setBillNm(String newBillNm) {
        billNm = newBillNm;
    }

    /**
     * <p>[概 要] 共有フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   共有フラグ
     */
    public int getKyoyuFlg() {
        return kyoyuFlg;
    }

    /**
     * <p>[概 要] 共有フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newKyoyuFlg 共有フラグ
     */
    public void setKyoyuFlg(int newKyoyuFlg) {
        kyoyuFlg = newKyoyuFlg;
    }

    /**
     * <p>[概 要] 設置フロアCDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   設置フロアCD
     */
    public int getFloorCd() {
        return floorCd;
    }

    /**
     * <p>[概 要] 設置フロアCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newFloorCd 設置フロアCD
     */
    public void setFloorCd(int newFloorCd) {
        floorCd = newFloorCd;
    }

    /**
     * <p>[概 要] 設置フロア名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   設置フロア名称
     */
    public String getFloorNm() {
        return floorNm;
    }

    /**
     * <p>[概 要] 設置フロア名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newFloorNm 設置フロア名称
     */
    public void setFloorNm(String newFloorNm) {
        floorNm = newFloorNm;
    }

    /**
     * <p>[概 要] 監視装置名称（共有）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   監視装置名称（共有）
     */
    public String getSotiNameOwnership() {
        return sotiNameOwnership;
    }

    /**
     * <p>[概 要] 監視装置名称（共有）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newSotiNameOwnership 監視装置名称（共有）
     */
    public void setSotiNameOwnership(String newSotiNameOwnership) {
        sotiNameOwnership = newSotiNameOwnership;
    }

    /**
     * <p>[概 要] 監視装置名称（個別）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   監視装置名称（個別）
     */
    public String getSotiNameIndividual() {
        return sotiNameIndividual;
    }

    /**
     * <p>[概 要] 監視装置名称（個別）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newSotiNameIndividual 監視装置名称（個別）
     */
    public void setSotiNameIndividual(String newSotiNameIndividual) {
        sotiNameIndividual = newSotiNameIndividual;
    }

    /**
     * <p>[概 要] 号器を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   号器
     */
    public int getGoki() {
        return goki;
    }

    /**
     * <p>[概 要] 号器を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newGoki 号器
     */
    public void setGoki(int newGoki) {
        goki = newGoki;
    }

    /**
     * <p>[概 要] 資産管理会社名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   資産管理会社名称
     */
    public String getSisnkaiNm() {
        return sisnkaiNm;
    }

    /**
     * <p>[概 要] 資産管理会社名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiNm 資産管理会社名称
     */
    public void setSisnkaiNm(String newSisnkaiNm) {
        sisnkaiNm = newSisnkaiNm;
    }

    /**
     * <p>[概 要] 資産管理会社CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   資産管理会社CD
     */
    public int getSisnkaiCd() {
        return sisnkaiCd;
    }

    /**
     * <p>[概 要] 資産管理会社CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newSisnkaiCd 資産管理会社CD
     */
    public void setSisnkaiCd(int newSisnkaiCd) {
        sisnkaiCd = newSisnkaiCd;
    }

    /**
     * <p>[概 要] コンボボックスフラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   コンボボックスフラグ
     */
    public int getCmbFlg() {
        return cmbFlg;
    }

    /**
     * <p>[概 要] コンボボックスフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newCmbFlg コンボボックスフラグ
     */
    public void setCmbFlg(int newCmbFlg) {
        cmbFlg = newCmbFlg;
    }

    /**
     * <p>[概 要] ビルランク記号を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   ビルランク記号
     */
    public String getBillRank() {
        return billRank;
    }

    /**
     * <p>[概 要] ビルランク記号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newBillRank ビルランク記号
     */
    public void setBillRank(String newBillRank) {
        billRank = newBillRank;
    }

    /**
     * <p>[概 要] 監視装置IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   監視装置ID
     */
    public String getSotiId() {
        return sotiId;
    }

    /**
     * <p>[概 要] 監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newSotiId 監視装置ID
     */
    public void setSotiId(String newSotiId) {
        sotiId = newSotiId;
    }

    /**
     * <p>[概 要] 監視解除状態を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   監視解除状態
     */
    public int getMonitorCanclSts() {
        return monitorCanclSts;
    }

    /**
     * <p>[概 要] 監視解除状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param     newMonitorCanclSts 監視解除状態
     */
    public void setMonitorCanclSts(int newMonitorCanclSts) {
        monitorCanclSts = newMonitorCanclSts;
    }

    /**
     * <p>[概 要] DBLINKアクセスを制限する為のチェック用の東西OPC識別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   東西OPC識別CD
     */
    public int getCheckOpcSbt() {
        return checkOpcSbt;
    }

    /**
     * <p>[概 要] DBLINKアクセスを制限する為のチェック用の東西OPC識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newCheckOpcSbt 東西OPC識別CD
     */
    public void setCheckOpcSbt(int newCheckOpcSbt) {
        checkOpcSbt = newCheckOpcSbt;
    }

    /**
     * <p>[概 要] 機器品名ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   機器品名ＣＤ
     */
    public long getKikiCd() {
        return kikiCd;
    }

    /**
     * <p>[概 要] 機器品名ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newKikiCd 機器品名ＣＤ
     */
    public void setKikiCd(long newKikiCd) {
        kikiCd = newKikiCd;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());
        sb.append(", termId = ");
        sb.append(getTermId());
        sb.append(", processId = ");
        sb.append(processId);
        sb.append(", selectedTermId = ");
        sb.append(selectedTermId);
        sb.append(", sitenCd = ");
        sb.append(sitenCd);
        sb.append(", sitenNm = ");
        sb.append(sitenNm);
        sb.append(", prefCd = ");
        sb.append(prefCd);
        sb.append(", prefName = ");
        sb.append(prefName);
        sb.append(", scCd = ");
        sb.append(scCd);
        sb.append(", scNm = ");
        sb.append(scNm);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", billNm = ");
        sb.append(billNm);
        sb.append(", cmbFlg = ");
        sb.append(cmbFlg);
        sb.append(", sisnkaiCd = ");
        sb.append(sisnkaiCd);
        sb.append(", sisnkaiNm = ");
        sb.append(sisnkaiNm);
        sb.append(", kyoyuFlg = ");
        sb.append(kyoyuFlg);
        sb.append(", floorCd = ");
        sb.append(floorCd);
        sb.append(", floorNm = ");
        sb.append(floorNm);
        sb.append(", sotiNameOwnership = ");
        sb.append(sotiNameOwnership);
        sb.append(", sotiNameIndividual = ");
        sb.append(sotiNameIndividual);
        sb.append(", goki = ");
        sb.append(goki);
        sb.append(", billRank = ");
        sb.append(billRank);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", MonitorCanclSts = ");
        sb.append(monitorCanclSts);
        sb.append(", kikiCd = ");
        sb.append(kikiCd);
        sb.append(", engList = {");
        if (engList != null) {
            for (int i = 0; i < engList.size(); i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append("[");
                sb.append(i);
                sb.append("] = ");
                sb.append("{");
                sb.append(engList.get(i)).toString();
                sb.append("}");
            }
        }
        sb.append("}");
        sb.append(", inCnclList = {");
        if (inCnclList != null) {
            for (int i = 0; i < inCnclList.size(); i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append("[");
                sb.append(i);
                sb.append("] = ");
                sb.append("{");
                sb.append(inCnclList.get(i));
                sb.append("}");
            }
        }
        sb.append("}");
        sb.append(", outCnclList = {");
        if (outCnclList != null) {
            for (int i = 0; i < outCnclList.size(); i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append("[");
                sb.append(i);
                sb.append("] = ");
                sb.append("{");
                sb.append(outCnclList.get(i)).toString();
                sb.append("}");
            }
        }
        sb.append("}");
        sb.append(", areaList = {");
        if (areaList != null) {
            for (int i = 0; i < areaList.size(); i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append("[");
                sb.append(i);
                sb.append("] = ");
                sb.append("{");
                sb.append(areaList.get(i)).toString();
                sb.append("}");
            }
        }
        sb.append("}");
        sb.append(", prefList = {");
        if (prefList != null) {
            for (int i = 0; i < prefList.size(); i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append("[");
                sb.append(i);
                sb.append("] = ");
                sb.append("{");
                sb.append(prefList.get(i)).toString();
                sb.append("}");
            }
        }
        sb.append("}");
        sb.append(", scList = {");
        if (scList != null) {
            for (int i = 0; i < scList.size(); i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append("[");
                sb.append(i);
                sb.append("] = ");
                sb.append("{");
                sb.append(scList.get(i)).toString();
                sb.append("}");
            }
        }
        sb.append("}");
        sb.append(", bilList = {");
        if (bilList != null) {
            for (int i = 0; i < bilList.size(); i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append("[");
                sb.append(i);
                sb.append("] = ");
                sb.append("{");
                sb.append(bilList.get(i)).toString();
                sb.append("}");
            }
        }
        sb.append("}");
        return sb.toString();
    }

}

/*
 * $Log: SetupOtherCoAsstEngBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
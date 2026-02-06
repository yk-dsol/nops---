package jp.co.ntt_f.ops.message.cs.termmanage.setuptarget.setupmonitorareamesrinfocustterm;

import java.util.List;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 監視区域設定(お客様端末)画面のCS間メッセージです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 木下 章子
 */
public final class SetupMonitorAreaMesrInfoCustTermBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupMonitorAreaMesrInfoCustTermBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージIDです。
     */
    public static final String MESSAGE_ID = "AB0021";

    /**
     * 詳細行のコレクションです。
     */
    private List detail = null;

    /**
     * エリアコンボボックスのコレクションです。
     */
    private List areaComboboxDetail = null;

    /**
     * 県域コンボボックスのコレクションです。
     */
    private List eigyoComboboxDetail = null;

    /**
     * サービスセンタコンボボックスのコレクションです。
     */
    private List scComboboxDetail = null;

    /**
     * ビルコンボボックスのコレクションです。
     */
    private List bilComboboxDetail = null;

    /**
     * ビル設定のコレクションです。
     */
    private List bildetail = null;

    /**
     * ビル(個別指定)設定のコレクションです。
     */
    private List bilKodetail = null;

    /**
     * 設備設定のコレクションです。
     */
    private List equipdetail = null;

    /**
     * ブロック支店名称です。
     */
    private String sitenNm = null;

    /**
     * ブロック支店CDです。
     */
    private int sitenCd = NullValueConstants.INT_NULL;

    /**
     * 県域支店名称です。
     */
    private String eigyoNm = null;

    /**
     * 県域支店コードです。
     */
    private int eigyoCd = NullValueConstants.INT_NULL;

    /**
     * プロセスIDです。
     */
    private String processId = null;

    /**
     * サービスセンター名称です。
     */
    private String scNm = null;

    /**
     * サービスセンターコードです。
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
     * ビルランクです。
     */
    private String blRank = null;

    /**
     * 端末管理IDです。
     */
    private String termManageId = null;

    /**
     * 資産管理会社名称です。
     */
    private String sisnkaiNm = null;

    /**
     * 資産管理会社CDです。
     */
    private int sisnkaiCd = NullValueConstants.INT_NULL;

    /**
     * 設定状況CDです。
     */
    private int setteiCd = NullValueConstants.INT_NULL;

    /**
     * 業拡用組織フラグです。
     */
    private int gykFlg = NullValueConstants.INT_NULL;

    /**
     * コンボボックス種別フラグです。
     */
    private int cmbFlg = NullValueConstants.INT_NULL;

    /**
     * 東西識別CDです。
     */
    private int opcKbn = NullValueConstants.INT_NULL;

    /**
     * シーケンス名称です。
     */
    private String seq = null;

    /**
     * DBリンク名称です。
     */
    private String dbLinkNm = null;

    /**
     * DBリンク名称(基本監視区域用)です。
     */
    private String dbLinkNmKihon = null;

    /**
     * DBリンク名称(登録用)です。
     */
    private String dbLinkNmInsert = null;

    /**
     * 対象設定用確認区域設定登録有無フラグです。
     */
    private boolean tsKakuAreaEntryFlg = false;

    /**
     * 新設中設定登録有無フラグです。
     */
    private int sinSetKanFlg = NullValueConstants.INT_NULL;

    /**
     * 全国端末フラグです。
     */
    private boolean allAreasClientFlg = false;

    /**
     * 資産管理会社識別です。
     */
    private int sisnkaiSbt = 0;

    /**
     * 東西センタ参照フラグです。
     */
    private int referEastWestFlag = NullValueConstants.INT_NULL;

    /**
     * 初期ロードフラグです。
     */
    private boolean initLoadFlg = false;

    /**
     * 運用状態フラグです。
     */
    private boolean operationFlg;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SetupMonitorAreaMesrInfoCustTermBO() {
        super();
        setMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    requestMessage リクエストメッセージ
     */
    public SetupMonitorAreaMesrInfoCustTermBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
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
     * <p>[概 要] エリアビル詳細行を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   エリアビル詳細行
     */
    public List getDetail() {
        return detail;
    }

    /**
     * <p>[概 要] エリアビル詳細行を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newDetail 詳細行
     */
    public void setDetail(List newDetail) {
        detail = newDetail;
    }

    /**
     * <p>[概 要] 県域支店CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   県域支店CD
     */
    public int getEigyoCd() {
        return eigyoCd;
    }

    /**
     * <p>[概 要] 県域支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newEigyoCd 県域支店CD
     */
    public void setEigyoCd(int newEigyoCd) {
        eigyoCd = newEigyoCd;
    }

    /**
     * <p>[概 要] 県域支店名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   県域支店名称
     */
    public String getEigyoNm() {
        return eigyoNm;
    }

    /**
     * <p>[概 要] 県域支店名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newEigyoNm 県域支店名称
     */
    public void setEigyoNm(String newEigyoNm) {
        eigyoNm = newEigyoNm;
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
     * @param    newScNm サービスセンタ名称
     */
    public void setScNm(String newScNm) {
        scNm = newScNm;
    }

    /**
     * <p>[概 要] 設定状況CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   設定状況CD
     */
    public int getSetteiCd() {
        return setteiCd;
    }

    /**
     * <p>[概 要] 設定状況CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newSetteiCd 設定状況CD
     */
    public void setSetteiCd(int newSetteiCd) {
        setteiCd = newSetteiCd;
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
     * @param    newSisnkaiNm 資産管理会社名称
     */
    public void setSisnkaiNm(String newSisnkaiNm) {
        sisnkaiNm = newSisnkaiNm;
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
     * <p>[概 要] 端末管理IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   端末管理ID
     */
    public String getTermManageId() {
        return termManageId;
    }

    /**
     * <p>[概 要] 端末管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newTermManageId 端末管理ID
     */
    public void setTermManageId(String newTermManageId) {
        termManageId = newTermManageId;
    }

    /**
     * <p>[概 要] 業拡用組織フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   業拡用組織フラグ
     */
    public int getGykFlg() {
        return gykFlg;
    }

    /**
     * <p>[概 要] 業拡用組織フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newGykFlg 業拡用組織フラグ
     */
    public void setGykFlg(int newGykFlg) {
        gykFlg = newGykFlg;
    }

    /**
     * <p>[概 要] エリアコンボボックスのコレクションを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   エリアコンボボックス詳細行
     */
    public List getAreaComboboxDetail() {
        return areaComboboxDetail;
    }

    /**
     * <p>[概 要] エリアコンボボックスのコレクションを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newAreaComboboxDetail エリアコンボボックスのコレクション
     */
    public void setAreaComboboxDetail(List newAreaComboboxDetail) {
        areaComboboxDetail = newAreaComboboxDetail;
    }

    /**
     * <p>[概 要] ビルコンボボックスのコレクションを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   ビルコンボボックス詳細行
     */
    public List getBilComboboxDetail() {
        return bilComboboxDetail;
    }

    /**
     * <p>[概 要] ビルコンボボックスのコレクションを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newBilComboboxDetail ビルコンボボックスのコレクション
     */
    public void setBilComboboxDetail(List newBilComboboxDetail) {
        bilComboboxDetail = newBilComboboxDetail;
    }

    /**
     * <p>[概 要] 県域コンボボックスのコレクションを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   県域コンボボックス詳細行
     */
    public List getEigyoComboboxDetail() {
        return eigyoComboboxDetail;
    }

    /**
     * <p>[概 要] 県域コンボボックスのコレクションを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newEigyoComboboxDetail 県域コンボボックスのコレクション
     */
    public void setEigyoComboboxDetail(List newEigyoComboboxDetail) {
        eigyoComboboxDetail = newEigyoComboboxDetail;
    }

    /**
     * <p>[概 要] サービスセンタコンボボックスのコレクションを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   サービスセンタコンボボックス詳細行
     */
    public List getScComboboxDetail() {
        return scComboboxDetail;
    }

    /**
     * <p>[概 要] サービスセンタコンボボックスのコレクションを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newScComboboxDetail サービスセンタコンボボックスのコレクション
     */
    public void setScComboboxDetail(List newScComboboxDetail) {
        scComboboxDetail = newScComboboxDetail;
    }

    /**
     * <p>[概 要] ビル設定詳細を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   ビル設定詳細
     */
    public List getBildetail() {
        return bildetail;
    }

    /**
     * <p>[概 要] ビル設定詳細を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newBildetail ビル設定詳細
     */
    public void setBildetail(List newBildetail) {
        bildetail = newBildetail;
    }

    /**
     * <p>[概 要] 設備設定詳細を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   設備設定詳細
     */
    public List getEquipdetail() {
        return equipdetail;
    }

    /**
     * <p>[概 要] 設備設定詳細を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newEquipdetail 設備設定詳細
     */
    public void setEquipdetail(List newEquipdetail) {
        equipdetail = newEquipdetail;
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
     * <p>[概 要] ビルランクを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   ビルランク
     */
    public String getBlRank() {
        return blRank;
    }

    /**
     * <p>[概 要] ビルランクを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newBlRank ビルランク
     */
    public void setBlRank(String newBlRank) {
        blRank = newBlRank;
    }

    /**
     * <p>[概 要] 東西識別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   東西識別CD
     */
    public int getOpcKbn() {
        return opcKbn;
    }

    /**
     * <p>[概 要] 東西識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newOpcKbn 東西識別CD
     */
    public void setOpcKbn(int newOpcKbn) {
        opcKbn = newOpcKbn;
    }

    /**
     * <p>[概 要] DBリンク名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   DBリンク名称
     */
    public String getDbLinkNm() {
        return dbLinkNm;
    }

    /**
     * <p>[概 要] DBリンク名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newDbLinkNm DBリンク名称
     */
    public void setDbLinkNm(String newDbLinkNm) {
        dbLinkNm = newDbLinkNm;
    }

    /**
     * <p>[概 要] 全国端末フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   全国端末フラグ
     */
    public boolean isAllAreasClientFlg() {
        return allAreasClientFlg;
    }

    /**
     * <p>[概 要] 全国端末フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newAllAreasClientFlg 全国端末フラグ
     */
    public void setAllAreasClientFlg(boolean newAllAreasClientFlg) {
        allAreasClientFlg = newAllAreasClientFlg;
    }

    /**
     * <p>[概 要] ビル(個別指定)設定を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   ビル(個別指定)設定詳細
     */
    public List getBilKodetail() {
        return bilKodetail;
    }

    /**
     * <p>[概 要] ビル(個別指定)設定を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newBilKodetail ビル(個別指定)設定
     */
    public void setBilKodetail(List newBilKodetail) {
        bilKodetail = newBilKodetail;
    }

    /**
     * <p>[概 要] 資産管理会社識別を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   資産管理会社識別
     */
    public int getSisnkaiSbt() {
        return sisnkaiSbt;
    }

    /**
     * <p>[概 要] 資産管理会社識別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newSisnkaiSbt 資産管理会社識別
     */
    public void setSisnkaiSbt(int newSisnkaiSbt) {
        sisnkaiSbt = newSisnkaiSbt;
    }

    /**
     * <p>[概 要] 対象設定用確認区域設定登録有無フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   対象設定用確認区域設定登録有無フラグ
     */
    public boolean isTsKakuAreaEntryFlg() {
        return tsKakuAreaEntryFlg;
    }

    /**
     * <p>[概 要] 対象設定用確認区域設定登録有無フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newTsKakuAreaEntryFlg 対象設定用確認区域設定登録有無フラグ
     */
    public void setTsKakuAreaEntryFlg(boolean newTsKakuAreaEntryFlg) {
        tsKakuAreaEntryFlg = newTsKakuAreaEntryFlg;
    }

    /**
     * <p>[概 要] DBリンク名称(基本監視区域用)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   DBリンク名称(基本監視区域用)
     */
    public String getDbLinkNmKihon() {
        return dbLinkNmKihon;
    }

    /**
     * <p>[概 要] DBリンク名称(基本監視区域用)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newDbLinkNmKihon DBリンク名称(基本監視区域用)
     */
    public void setDbLinkNmKihon(String newDbLinkNmKihon) {
        dbLinkNmKihon = newDbLinkNmKihon;
    }

    /**
     * <p>[概 要] 東西センタ参照フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   東西センタ参照フラグ
     */
    public int getReferEastWestFlag() {
        return referEastWestFlag;
    }

    /**
     * <p>[概 要] 東西センタ参照フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newReferEastWestFlag 東西センタ参照フラグ
     */
    public void setReferEastWestFlag(int newReferEastWestFlag) {
        referEastWestFlag = newReferEastWestFlag;
    }

    /**
     * <p>[概 要] 初期ロードフラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   初期ロードフラグ
     */
    public boolean isInitLoadFlg() {
        return initLoadFlg;
    }

    /**
     * <p>[概 要] 初期ロードフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newInitLoadFlg 初期ロードフラグ
     */
    public void setInitLoadFlg(boolean newInitLoadFlg) {
        initLoadFlg = newInitLoadFlg;
    }

    /**
     * <p>[概 要] 登録用DBリンク名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   登録用DBリンク名称
     */
    public String getDbLinkNmInsert() {
        return dbLinkNmInsert;
    }

    /**
     * <p>[概 要] 登録用DBリンク名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newDbLinkNmInsert 登録用DBリンク名称
     */
    public void setDbLinkNmInsert(String newDbLinkNmInsert) {
        dbLinkNmInsert = newDbLinkNmInsert;
    }

    /**
     * <p>[概 要] 運用状態を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   運用状態
     */
    public boolean isSvreOperation() {
        return operationFlg;
    }

    /**
     * <p>[概 要] 運用状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newOperationFlg 運用状態
     */
    public void setOperationFlg(boolean newOperationFlg) {
        operationFlg = newOperationFlg;
    }

    /**
     * <p>[概 要] シーケンスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   シーケンス
     */
    public String getSeq() {
        return seq;
    }

    /**
     * <p>[概 要] シーケンスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newSeq シーケンス
     */
    public void setSeq(String newSeq) {
        seq = newSeq;
    }

    /**
     * <p>[概 要] 新設中設定登録有無フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新設中設定登録有無フラグ
     */
    public int getSinSetKanFlg() {
        return sinSetKanFlg;
    }

    /**
     * <p>[概 要] 新設中設定登録有無フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSinSetKanFlg 新設中設定登録有無フラグ
     */
    public void setSinSetKanFlg(int newSinSetKanFlg) {
        sinSetKanFlg = newSinSetKanFlg;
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
        sb.append(", detail = { ");
        if (detail != null) {
            for (int i = 0; i < detail.size(); i++) {
                if (i > 0) {
                    sb.append(",");
                }
                sb.append("[" + Integer.toString(i) + "] = ");
                sb.append(detail.get(i).toString());
            }
        }
        sb.append("}");
        sb.append(", areaComboboxDetail = { ");
        if (areaComboboxDetail != null) {
            for (int i = 0; i < areaComboboxDetail.size(); i++) {
                if (i > 0) {
                    sb.append(",");
                }
                sb.append("[" + Integer.toString(i) + "] = ");
                sb.append(areaComboboxDetail.get(i).toString());
            }
        }
        sb.append("}");
        sb.append(", eigyoComboboxDetail = { ");
        if (eigyoComboboxDetail != null) {
            for (int i = 0; i < eigyoComboboxDetail.size(); i++) {
                if (i > 0) {
                    sb.append(",");
                }
                sb.append("[" + Integer.toString(i) + "] = ");
                sb.append(eigyoComboboxDetail.get(i).toString());
            }
        }
        sb.append("}");
        sb.append(", scComboboxDetail = { ");
        if (scComboboxDetail != null) {
            for (int i = 0; i < scComboboxDetail.size(); i++) {
                if (i > 0) {
                    sb.append(",");
                }
                sb.append("[" + Integer.toString(i) + "] = ");
                sb.append(scComboboxDetail.get(i).toString());
            }
        }
        sb.append("}");
        sb.append(", bilComboboxDetail = { ");
        if (bilComboboxDetail != null) {
            for (int i = 0; i < bilComboboxDetail.size(); i++) {
                if (i > 0) {
                    sb.append(",");
                }
                sb.append("[" + Integer.toString(i) + "] = ");
                sb.append(bilComboboxDetail.get(i).toString());
            }
        }
        sb.append("}");
        sb.append(", bilKodetail = { ");
        if (bilKodetail != null) {
            for (int i = 0; i < bilKodetail.size(); i++) {
                if (i > 0) {
                    sb.append(",");
                }
                sb.append("[" + Integer.toString(i) + "] = ");
                sb.append(bilKodetail.get(i).toString());
            }
        }
        sb.append("}");
        sb.append(", processId = ");
        sb.append(processId);
        sb.append(", bildetail = ");
        sb.append(bildetail);
        sb.append(", equipdetail = ");
        sb.append(equipdetail);
        sb.append(", sitenNm = ");
        sb.append(sitenNm);
        sb.append(", sitenCd = ");
        sb.append(sitenCd);
        sb.append(", eigyoNm = ");
        sb.append(eigyoNm);
        sb.append(", eigyoCd = ");
        sb.append(eigyoCd);
        sb.append(", scNm = ");
        sb.append(scNm);
        sb.append(", scCd = ");
        sb.append(scCd);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", billNm = ");
        sb.append(billNm);
        sb.append(", blRank = ");
        sb.append(blRank);
        sb.append(", termManageId = ");
        sb.append(termManageId);
        sb.append(", sisnkaiNm = ");
        sb.append(sisnkaiNm);
        sb.append(", sisnkaiCd = ");
        sb.append(sisnkaiCd);
        sb.append(", setteiCd = ");
        sb.append(setteiCd);
        sb.append(", gykFlg = ");
        sb.append(gykFlg);
        sb.append(", cmbFlg = ");
        sb.append(cmbFlg);
        sb.append(", opcKbn = ");
        sb.append(opcKbn);
        sb.append(", seq = ");
        sb.append(seq);
        sb.append(", dbLinkNm = ");
        sb.append(dbLinkNm);
        sb.append(", dbLinkNmKihon = ");
        sb.append(dbLinkNmKihon);
        sb.append(", dbLinkNmInsert = ");
        sb.append(dbLinkNmInsert);
        sb.append(", tsKakuAreaEntryFlg = ");
        sb.append(tsKakuAreaEntryFlg);
        sb.append(", allAreasClientFlg = ");
        sb.append(allAreasClientFlg);
        sb.append(", sisnkaiSbt = ");
        sb.append(sisnkaiSbt);
        sb.append(", referEastWestFlag = ");
        sb.append(referEastWestFlag);
        sb.append(", initLoadFlg = ");
        sb.append(initLoadFlg);
        sb.append(", operationFlg = ");
        sb.append(operationFlg);
        sb.append(", sinSetKanFlg = ");
        sb.append(sinSetKanFlg);

        return sb.toString();
    }
}

/*
 * $Log: SetupMonitorAreaMesrInfoCustTermBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
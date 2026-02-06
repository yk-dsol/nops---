package jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.taiounoticeinfowiz;

import java.util.List;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 対応分類・アラーム作成ウィザード結果BOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/17 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/17 平山 剛士 初版
 */

public class TaiouNoticeInfoWizResBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TaiouNoticeInfoWizResBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";
    /**
     * 正常です。
     */
    public static final int PROCRESULT_OK = 0;
    /**
     * 重複チェックエラーです。
     */
    public static final int PROCRESULT_REPEATCHKERR = 1;
    /**
     * 現用チェックエラーです。
     */
    public static final int PROC_RESULT_GENYOCHKERR = 2;
    /**
     * 削除済(存在なし)エラーです。
     */
    public static final int PROC_RESULT_EXISTERR = 3;
    /**
     * 条件削除済(存在なし)エラーです。
     */
    public static final int PROC_RESULT_EXISTERR_JOKEN = 4;
    /**
     * 異常です。
     */
    public static final int PROCRESULT_ERR = 9;

    /**
     * 起動元種別です。
     */
    private int startUpSbt = NullValueConstants.INT_NULL;
    /**
     * 要求種別です。
     */
    private int reqSbt = NullValueConstants.INT_NULL;
    /**
     * チェック種別です。
     */
    private int chkSbt = NullValueConstants.INT_NULL;
    /**
     * 処理結果です。
     */
    private int procResult = PROCRESULT_ERR;
    /**
     * 結果情報です。
     */
    private TaioubunruiSysalmSetJoEnBO resEnData = null;
    /**
     * 対応分類名称／アラーム名称です。
     */
    private String taioubunruiAlmNm = null;
    /**
     * 対応分類名称（ウィザード条件設定）です。
     */
    private String taioubunruiNmw = null;
    /**
     * 設備資産管理会社名称です。
     */
    private String sisnkaiSotNm = null;
    /**
     * ビル資産管理会社名称です。
     */
    private String sisnkaiBillNm = null;
    /**
     * 県域支店CDです。
     */
    private int eigyoCd = NullValueConstants.INT_NULL;
    /**
     * 県域支店名称です。
     */
    private String eigyoNm = null;
    /**
     * サービスセンタCDです。
     */
    private int scCd = NullValueConstants.INT_NULL;
    /**
     * サービスセンタ名称です。
     */
    private String scNm = null;
    /**
     * ビル名称です。
     */
    private String billNm = null;
    /**
     * ビルIDです。
     */
    private String billId = null;
    /**
     * ビルランク名称です。
     */
    private String blrankNm = null;
    /**
     * 設置フロアCDです。
     */
    private int floorCd = NullValueConstants.INT_NULL;
    /**
     * 設置フロア名称です。
     */
    private String floorNm = null;
    /**
     * 監視装置名称（共有+固有）です。
     */
    private String sotNm = null;
    /**
     * 号器です。
     */
    private int goki = NullValueConstants.INT_NULL;
    /**
     * 現用フラグです。
     */
    private int genyouFlg = NullValueConstants.INT_NULL;
    /**
     * 業拡用組織フラグです。
     */
    private int gykFlg = NullValueConstants.INT_NULL;
    /**
     * 設定警報内容一覧です。
     */
    private List setupKeihouList = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TaiouNoticeInfoWizResBO() {
        super();
        resEnData = new TaioubunruiSysalmSetJoEnBO();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage コピー元のメッセージ
     */
    public TaiouNoticeInfoWizResBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
        resEnData = new TaioubunruiSysalmSetJoEnBO();
        if ((requestMessage != null) && (requestMessage instanceof TaiouNoticeInfoWizReqBO)) {
            TaiouNoticeInfoWizReqBO req = (TaiouNoticeInfoWizReqBO) requestMessage;
            this.startUpSbt = req.getStartUpSbt();    // 起動元種別
            this.reqSbt     = req.getReqSbt();        // 要求種別
            this.chkSbt     = req.getChkSbt();        // チェック種別
        }
    }

    /**
     * <p>[概 要] 起動元種別を返します。</p>
     * <p>[詳 細] 対応分類・アラーム作成ウィザードの起動元識別（処理区分）</p>
     * <p>        要求電文の値を設定</p>
     * <p>[備 考] 1：対応分類（新規）</p>
     * <p>        2：対応分類（変更）</p>
     * <p>        3：アラーム（新規）</p>
     * <p>        4：アラーム（変更）</p>
     * @return 起動元種別
     */
    public int getStartUpSbt() {
        return startUpSbt;
    }
    /**
     * <p>[概 要] 起動元種別を設定します。</p>
     * <p>[詳 細] 対応分類・アラーム作成ウィザードの起動元識別（処理区分）</p>
     * <p>        要求電文の値を設定</p>
     * <p>[備 考] 1：対応分類（新規）</p>
     * <p>        2：対応分類（変更）</p>
     * <p>        3：アラーム（新規）</p>
     * <p>        4：アラーム（変更）</p>
     * @param newStartUpSbt 起動元種別
     */
    public void setStartUpSbt(int newStartUpSbt) {
        this.startUpSbt = newStartUpSbt;
    }
    /**
     * <p>[概 要] 要求種別を返します。</p>
     * <p>[詳 細] 処理の要求種別</p>
     * <p>[備 考] 1：初期表示</p>
     * <p>        2：重複チェック</p>
     * <p>        3：DB更新要求</p>
     * <p>        4：現用チェック</p>
     * @return 要求種別
     */
    public int getReqSbt() {
        return reqSbt;
    }
    /**
     * <p>[概 要] 要求種別を設定します。</p>
     * <p>[詳 細] 処理の要求種別</p>
     * <p>[備 考] 1：初期表示</p>
     * <p>        2：重複チェック</p>
     * <p>        3：DB更新要求</p>
     * <p>        4：現用チェック</p>
     * @param newReqSbt 要求種別
     */
    public void setReqSbt(int newReqSbt) {
        this.reqSbt = newReqSbt;
    }
    /**
     * <p>[概 要] チェック種別を返します。</p>
     * <p>[詳 細] チェックする種別（要求種別が4：現用チェックの場合に有効）</p>
     * <p>[備 考] 1：計測</p>
     * <p>        2：ビル</p>
     * <p>        3：装置</p>
     * <p>        4：警報</p>
     * @return チェック種別
     */
    public int getChkSbt() {
        return chkSbt;
    }
    /**
     * <p>[概 要] チェック種別を設定します。</p>
     * <p>[詳 細] チェックする種別（要求種別が4：現用チェックの場合に有効）</p>
     * <p>[備 考] 1：計測</p>
     * <p>        2：ビル</p>
     * <p>        3：装置</p>
     * <p>        4：警報</p>
     * @param newChkSbt チェック種別
     */
    public void setChkSbt(int newChkSbt) {
        this.chkSbt = newChkSbt;
    }
    /**
     * <p>[概 要] 処理結果を返します。</p>
     * <p>[備 考] 処理結果</p>
     * <p>[備 考] 1：正常</p>
     * <p>        2：重複チェックエラー</p>
     * <p>        3：現用チェックエラー</p>
     * <p>        4：削除済エラー</p>
     * <p>        9：異常</p>
     * @return 処理結果
     */
    public int getProcResult() {
        return procResult;
    }
    /**
     * <p>[概 要] 処理結果を設定します。</p>
     * <p>[備 考] 処理結果</p>
     * <p>[備 考] 1：正常</p>
     * <p>        2：重複チェックエラー</p>
     * <p>        3：現用チェックエラー</p>
     * <p>        4：削除済エラー</p>
     * <p>        9：異常</p>
     * @param newProcResult 処理結果
     */
    public void setProcResult(int newProcResult) {
        this.procResult = newProcResult;
    }
    /**
     * <p>[概 要] 対応分類名称／アラーム名称を返します。</p>
     * <p>[備 考] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @return 対応分類名称／アラーム名称
     */
    public String getTaioubunruiAlmNm() {
        return taioubunruiAlmNm;
    }
    /**
     * <p>[概 要] 対応分類名称／アラーム名称を設定します。</p>
     * <p>[備 考] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @param newTaioubunruiAlmNm 対応分類名称／アラーム名称
     */
    public void setTaioubunruiAlmNm(String newTaioubunruiAlmNm) {
        this.taioubunruiAlmNm = newTaioubunruiAlmNm;
    }
    /**
     * <p>[概 要] 対応分類名称（ウィザード条件設定）を返します。</p>
     * <p>[備 考] サーバから取得、設定した値を設定</p>
     * <p>[備 考] アラーム作成時のみ</p>
     * @return 対応分類名称（ウィザード条件設定）
     */
    public String getTaioubunruiNmw() {
        return taioubunruiNmw;
    }
    /**
     * <p>[概 要] 対応分類名称（ウィザード条件設定）を設定します。</p>
     * <p>[備 考] サーバから取得、設定した値を設定</p>
     * <p>[備 考] アラーム作成時のみ</p>
     * @param newTaioubunruiNmw 対応分類名称（ウィザード条件設定）
     */
    public void setTaioubunruiNmw(String newTaioubunruiNmw) {
        this.taioubunruiNmw = newTaioubunruiNmw;
    }
    /**
     * <p>[概 要] 設備資産管理会社名称を返します。</p>
     * <p>[備 考] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @return 設備資産管理会社名称
     */
    public String getSisnkaiSotNm() {
        return sisnkaiSotNm;
    }
    /**
     * <p>[概 要] 設備資産管理会社名称を設定します。</p>
     * <p>[備 考] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @param newSisnkaiSotNm 設備資産管理会社名称
     */
    public void setSisnkaiSotNm(String newSisnkaiSotNm) {
        this.sisnkaiSotNm = newSisnkaiSotNm;
    }
    /**
     * <p>[概 要] ビル資産管理会社名称を返します。</p>
     * <p>[備 考] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @return ビル資産管理会社名称
     */
    public String getSisnkaiBillNm() {
        return sisnkaiBillNm;
    }
    /**
     * <p>[概 要] ビル資産管理会社名称を設定します。</p>
     * <p>[備 考] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @param newSisnkaiBillNm ビル資産管理会社名称
     */
    public void setSisnkaiBillNm(String newSisnkaiBillNm) {
        this.sisnkaiBillNm = newSisnkaiBillNm;
    }
    /**
     * <p>[概 要] 県域支店CDを返します。</p>
     * <p>[備 考] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @return 県域支店CD
     */
    public int getEigyoCd() {
        return eigyoCd;
    }
    /**
     * <p>[概 要] 県域支店CDを設定します。</p>
     * <p>[備 考] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @param newEigyoCd 県域支店CD
     */
    public void setEigyoCd(int newEigyoCd) {
        this.eigyoCd = newEigyoCd;
    }
    /**
     * <p>[概 要] 県域支店名称を返します。</p>
     * <p>[備 考] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @return 県域支店名称
     */
    public String getEigyoNm() {
        return eigyoNm;
    }
    /**
     * <p>[概 要] 県域支店名称を設定します。</p>
     * <p>[備 考] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @param newEigyoNm 県域支店名称
     */
    public void setEigyoNm(String newEigyoNm) {
        this.eigyoNm = newEigyoNm;
    }
    /**
     * <p>[概 要] サービスセンタCDを返します。</p>
     * <p>[備 考] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @return サービスセンタCD
     */
    public int getScCd() {
        return scCd;
    }
    /**
     * <p>[概 要] サービスセンタCDを設定します。</p>
     * <p>[備 考] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @param newScCd サービスセンタCD
     */
    public void setScCd(int newScCd) {
        this.scCd = newScCd;
    }
    /**
     * <p>[概 要] サービスセンタ名称を返します。</p>
     * <p>[備 考] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @return サービスセンタ名称
     */
    public String getScNm() {
        return scNm;
    }
    /**
     * <p>[概 要] サービスセンタ名称を設定します。</p>
     * <p>[備 考] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @param newScNm サービスセンタ名称
     */
    public void setScNm(String newScNm) {
        this.scNm = newScNm;
    }
    /**
     * <p>[概 要] ビル名称を返します。</p>
     * <p>[詳 細] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @return ビル名称
     */
    public String getBillNm() {
        return billNm;
    }
    /**
     * <p>[概 要] ビル名称を設定します。</p>
     * <p>[備 考] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @param newBillNm ビル名称
     */
    public void setBillNm(String newBillNm) {
        this.billNm = newBillNm;
    }
    /**
     * <p>[概 要] ビルIDを返します。</p>
     * <p>[詳 細] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @return ビルID
     */
    public String getBillId() {
        return billId;
    }
    /**
     * <p>[概 要] ビルIDを設定します。</p>
     * <p>[備 考] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @param newBillId ビルID
     */
    public void setBillId(String newBillId) {
        this.billId = newBillId;
    }
    /**
     * <p>[概 要] ビルランク名称を返します。</p>
     * <p>[備 考] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @return ビルランク名称
     */
    public String getBlrankNm() {
        return blrankNm;
    }
    /**
     * <p>[概 要] ビルランク名称を設定します。</p>
     * <p>[備 考] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @param newBlrankNm ビルランク名称
     */
    public void setBlrankNm(String newBlrankNm) {
        this.blrankNm = newBlrankNm;
    }
    /**
     * <p>[概 要] 設置フロアCDを返します。</p>
     * <p>[詳 細] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @return 設置フロアCD
     */
    public int getFloorCd() {
        return floorCd;
    }
    /**
     * <p>[概 要] 設置フロアCDを設定します。</p>
     * <p>[備 考] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @param newFloorCd 設置フロアCD
     */
    public void setFloorCd(int newFloorCd) {
        this.floorCd = newFloorCd;
    }
    /**
     * <p>[概 要] 設置フロア名称を返します。</p>
     * <p>[詳 細] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @return 設置フロア名称
     */
    public String getFloorNm() {
        return floorNm;
    }
    /**
     * <p>[概 要] 設置フロア名称を設定します。</p>
     * <p>[備 考] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @param newFloorNm 設置フロア名称
     */
    public void setFloorNm(String newFloorNm) {
        this.floorNm = newFloorNm;
    }
    /**
     * <p>[概 要] 監視装置名称（共有+固有）を返します。</p>
     * <p>[詳 細] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 共有名称+半角スペース+個別名称</p>
     * @return 監視装置名称（共有+固有）
     */
    public String getSotNm() {
        return sotNm;
    }
    /**
     * <p>[概 要] 監視装置名称（共有+固有）を設定します。</p>
     * <p>[備 考] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 共有名称+半角スペース+個別名称</p>
     * @param newSotNm 監視装置名称（共有+固有）
     */
    public void setSotNm(String newSotNm) {
        this.sotNm = newSotNm;
    }
    /**
     * <p>[概 要] 号器を返します。</p>
     * <p>[詳 細] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @return 号器
     */
    public int getGoki() {
        return goki;
    }
    /**
     * <p>[概 要] 号器を設定します。</p>
     * <p>[備 考] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @param newGoki 号器
     */
    public void setGoki(int newGoki) {
        this.goki = newGoki;
    }
    /**
     * <p>[概 要] 現用フラグを返します。</p>
     * <p>[詳 細] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @return 現用フラグ
     */
    public int getGenyouFlg() {
        return genyouFlg;
    }
    /**
     * <p>[概 要] 現用フラグを設定します。</p>
     * <p>[備 考] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @param newGenyouFlg 現用フラグ
     */
    public void setGenyouFlg(int newGenyouFlg) {
        this.genyouFlg = newGenyouFlg;
    }
    /**
     * <p>[概 要] 業拡用組織フラグを返します。</p>
     * <p>[詳 細] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @return 業拡用組織フラグ
     */
    public int getGykFlg() {
        return gykFlg;
    }
    /**
     * <p>[概 要] 業拡用組織フラグを設定します。</p>
     * <p>[備 考] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @param newGykFlg 業拡用組織フラグ
     */
    public void setGykFlg(int newGykFlg) {
        this.gykFlg = newGykFlg;
    }
    /**
     * <p>[概 要] 結果情報を返します。</p>
     * <p>[詳 細] 対応分類・アラームEnのBO</p>
     * <p>        結果を取得した値のみ設定</p>
     * <p>[備 考] 対応分類・アラームEnBO参照</p>
     * @return 結果情報
     */
    public TaioubunruiSysalmSetJoEnBO getResEnData() {
    return resEnData;
    }
    /**
     * <p>[概 要] 結果情報を設定します。</p>
     * <p>[詳 細] 対応分類・アラームEnのBO</p>
     * <p>        結果を取得した値のみ設定</p>
     * <p>[備 考] 対応分類・アラームEnBO参照</p>
     * @param newResEnData 結果情報
     */
    public void setResEnData(TaioubunruiSysalmSetJoEnBO newResEnData) {
        this.resEnData = newResEnData;
    }
    /**
     * <p>[概 要] 設定警報内容一覧リストを返します。</p>
     * <p>[詳 細] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @return 設定警報内容一覧リスト
     */
    public List getSetupKeihouList() {
        return setupKeihouList;
    }
    /**
     * <p>[概 要] 設定警報内容一覧リストを設定します。</p>
     * <p>[備 考] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @param newSetupKeihouList 設定警報内容一覧リスト
     */
    public void setSetupKeihouList(List newSetupKeihouList) {
    this.setupKeihouList = newSetupKeihouList;
    }
    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {
        StringBuffer sb = new StringBuffer("");
        sb.append(super.toString());
        sb.append(", ");                                   //
        sb.append("startUpSbt = ");                        //
        sb.append(startUpSbt);                             // 起動元種別
        sb.append(", ");                                   //
        sb.append("reqSbt = ");                            //
        sb.append(reqSbt);                                 // 要求種別
        sb.append(", ");                                   //
        sb.append("chkSbt = ");                            //
        sb.append(chkSbt);                                 // チェック種別
        sb.append(", ");                                   //
        sb.append("procResult = ");                        //
        sb.append(procResult);                             // 処理結果
        sb.append(resEnData.toString());                   // 結果情報
        sb.append(", ");                                   //
        sb.append("taioubunruiAlmNm = ");                  //
        sb.append(taioubunruiAlmNm);                       // 対応分類名称／アラーム名称
        sb.append(", ");                                   //
        sb.append("taioubunruiNmw = ");                    //
        sb.append(taioubunruiNmw);                         // 対応分類名称（ウィザード条件設定）
        sb.append(", ");                                   //
        sb.append("sisnkaiSotNm = ");                      //
        sb.append(sisnkaiSotNm);                           // 設備資産管理会社名称
        sb.append(", ");                                   //
        sb.append("sisnkaiBillNm = ");                     //
        sb.append(sisnkaiBillNm);                          // ビル資産管理会社名称
        sb.append(", ");                                   //
        sb.append("eigyoCd = ");                           //
        sb.append(eigyoCd);                                // 県域支店CD
        sb.append(", ");                                   //
        sb.append("eigyoNm = ");                           //
        sb.append(eigyoNm);                                // 県域支店名称
        sb.append(", ");                                   //
        sb.append("scCd = ");                              //
        sb.append(scCd);                                   // サービスセンタCD
        sb.append(", ");                                   //
        sb.append("scNm = ");                              //
        sb.append(scNm);                                   // サービスセンタ名称
        sb.append(", ");                                   //
        sb.append("billNm = ");                            //
        sb.append(billNm);                                 // ビル名称
        sb.append(", ");                                   //
        sb.append("billId = ");                            //
        sb.append(billId);                                 // ビルID
        sb.append(", ");                                   //
        sb.append("blrankNm = ");                          //
        sb.append(blrankNm);                               // ビルランク名称
        sb.append(", ");                                   //
        sb.append("floorCd = ");                           //
        sb.append(floorCd);                                // 設置フロアCD
        sb.append(", ");                                   //
        sb.append("floorNm = ");                           //
        sb.append(floorNm);                                // 設置フロア名称
        sb.append(", ");                                   //
        sb.append("sotNm = ");                             //
        sb.append(sotNm);                                  // 監視装置名称（共有+固有）
        sb.append(", ");                                   //
        sb.append("goki = ");                              //
        sb.append(goki);                                   // 号器
        sb.append(", ");                                   //
        sb.append("genyouFlg = ");                         //
        sb.append(genyouFlg);                              // 現用フラグ
        sb.append(", ");                                   //
        sb.append("gykFlg = ");                            //
        sb.append(gykFlg);                                 // 業拡用組織フラグ
        return sb.toString();
    }
}

package jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common;

import java.util.List;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] コンボ・一覧リスト取得結果BOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/20 v3_2-35 新規</p>
 * <p>[履 歴] 2008/04/01 CW32-0378SI 修正</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/20 平山 剛士 初版
 * @author 2008/04/01 平山 剛士 CW32-0378SI修正
 */
public class OpeFstActSptComComboListGetResBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeFstActSptComComboListGetResBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 正常です。
     */
    public static final int PROCRESULT_OK = 0;
    /**
     * 異常です。
     */
    public static final int PROCRESULT_ERR = 9;
    /**
     * 個別監視です。
     */
    public static final int KANSI_FLG_KOBETU = 1;
    /**
     * 基本監視です。
     */
    public static final int KANSI_FLG_KIHON = 2;
    // CW32-0378 SI修正開始
    /**
     * ピンポイントです。
     */
    public static final int KANSI_FLG_PINPOINT = 3;
    // CW32-0378 SI修正終了
    /**
     * 要求種別です。
     */
    private int reqSbt = NullValueConstants.INT_NULL;
    /**
     * コンボリスト種別です。
     */
    private int[] comboSbt = null;
    /**
     * 一覧リスト種別です。
     */
    private int[] listSbt = null;
    /**
     * 処理結果です。
     */
    private int procResult = PROCRESULT_ERR;
    /**
     * 個別監視／基本監視区分です。
     */
    private int kansiFlg = NullValueConstants.INT_NULL;
    // CW32-0378 SI修正開始
    /**
     * 監視端末種別CDです。
     */
    private int kansiTermSbtCd = NullValueConstants.INT_NULL;
    // CW32-0378 SI修正終了
    /**
     * 県域コンボリストです。
     */
    private List eigyoComboList = null;
    /**
     * サービスセンタコンボリストです。
     */
    private List scComboList = null;
    /**
     * フロアコンボリストです。
     */
    private List floorComboList = null;
    /**
     * 設備群コンボリストです。
     */
    private List sotignComboList = null;
    /**
     * 設備種別群コンボリストです。
     */
    private List sothisbtComboList = null;
    /**
     * 対応分類コンボリストです。
     */
    private List taioubunruiComboList = null;
    /**
     * 資産管理会社コンボリストです。
     */
    private List sisnkaiComboList = null;
    /**
     * 警報種別コンボリストです。
     */
    private List keihouSbtComboList = null;
    /**
     * ビル一覧リストです。
     */
    private List billList = null;
    /**
     * 設備・号器一覧リストです。
     */
    private List setubiGokiList = null;
    /**
     * 計測内容一覧リストです。
     */
    private List keisokuList = null;
    /**
     * 警報内容一覧リストです。
     */
    private List keihouNaiyoComList = null;
    /**
     * 警報内容一覧リストです。
     */
    private List keihouNaiyoSotiList = null;
    /**
     * 警報内容一覧リストです。
     */
    private List keihouNaiyoBillList = null;
    /**
     * 条件展開一覧リストです。
     */
    private List jokenTenkaiList = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OpeFstActSptComComboListGetResBO() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage コピー元のメッセージ
     */
    public OpeFstActSptComComboListGetResBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
        if ((requestMessage != null) && (requestMessage instanceof OpeFstActSptComComboListGetReqBO)) {
            OpeFstActSptComComboListGetReqBO req = (OpeFstActSptComComboListGetReqBO)requestMessage;
            this.reqSbt   = req.getReqSbt();    // 要求種別
            this.comboSbt = req.getComboSbt();  // コンボ種別
            this.listSbt  = req.getListSbt();   // リスト種別
        }
    }

    /**
     * <p>[概 要] 要求種別を返します。</p>
     * <p>[詳 細] 要求BOの値を設定</p>
     * <p>[備 考] 1：コンボリスト取得</p>
     * <p>        2：一覧リスト取得</p>
     * <p>        3：コンボリストおよび一覧リスト取得</p>
     * @return 要求種別
     */
    public int getReqSbt() {
        return reqSbt;
    }
    /**
     * <p>[概 要] 要求種別を設定します。</p>
     * <p>[詳 細] 要求BOの値を設定</p>
     * <p>[備 考] 1：コンボリスト取得</p>
     * <p>        2：一覧リスト取得</p>
     * <p>        3：コンボリストおよび一覧リスト取得</p>
     * @param newReqSbt 要求種別
     */
    public void setReqSbt(int newReqSbt) {
        this.reqSbt = newReqSbt;
    }
    /**
     * <p>[概 要] コンボリスト種別を返します。</p>
     * <p>[詳 細] 要求BOの値を設定</p>
     * <p>[備 考] 1：県域コンボリスト</p>
     * <p>        2：サービスセンタコンボリスト</p>
     * <p>        3：フロアコンボリスト</p>
     * <p>        4：設備群コンボリスト</p>
     * <p>        5：設備種別群コンボリスト</p>
     * <p>        6：資産管理会社コンボリスト</p>
     * <p>        7：対応分類コンボリスト</p>
     * @return コンボリスト種別
     */
    public int[] getComboSbt() {
        return comboSbt;
    }
    /**
     * <p>[概 要] コンボリスト種別を設定します。</p>
     * <p>[詳 細] 要求BOの値を設定</p>
     * <p>[備 考] 1：県域コンボリスト</p>
     * <p>        2：サービスセンタコンボリスト</p>
     * <p>        3：フロアコンボリスト</p>
     * <p>        4：設備群コンボリスト</p>
     * <p>        5：設備種別群コンボリスト</p>
     * <p>        6：資産管理会社コンボリスト</p>
     * <p>        7：対応分類コンボリスト</p>
     * @param newComboSbt コンボリスト種別
     */
    public void setComboSbt(int[] newComboSbt) {
        this.comboSbt = newComboSbt;
    }
    /**
     * <p>[概 要] 一覧リスト種別を返します。</p>
     * <p>[詳 細] 要求BOの値を設定</p>
     * <p>[備 考] 1：ビル一覧リスト</p>
     * <p>        2：設備・号器一覧リスト</p>
     * <p>        3：計測内容一覧リスト</p>
     * <p>        4：警報（共通）一覧リスト</p>
     * <p>        5：警報（ビル）一覧リスト</p>
     * <p>        6：警報（装置）一覧リスト</p>
     * @return 一覧リスト種別
     */
    public int[] getListSbt() {
        return listSbt;
    }
    /**
     * <p>[概 要] 一覧リスト種別を設定します。</p>
     * <p>[詳 細] 要求BOの値を設定</p>
     * <p>[備 考] 1：ビル一覧リスト</p>
     * <p>        2：設備・号器一覧リスト</p>
     * <p>        3：計測内容一覧リスト</p>
     * <p>        4：警報（共通）一覧リスト</p>
     * <p>        5：警報（ビル）一覧リスト</p>
     * <p>        6：警報（装置）一覧リスト</p>
     * @param newListSbt 一覧リスト種別
     */
    public void setListSbt(int[] newListSbt) {
        this.listSbt = newListSbt;
    }
    /**
     * <p>[概 要] 処理結果を返します。</p>
     * <p>[詳 細] 処理結果</p>
     * <p>[備 考] 0：正常</p>
     * <p>        9：異常</p>
     * @return 処理結果
     */
    public int getProcResult() {
        return procResult;
    }
    /**
     * <p>[概 要] 処理結果を設定します。</p>
     * <p>[詳 細] 処理結果</p>
     * <p>[備 考] 0：正常</p>
     * <p>        9：異常</p>
     * @param newProcResult 処理結果
     */
    public void setProcResult(int newProcResult) {
        this.procResult = newProcResult;
    }
    /**
     * <p>[概 要] 個別監視／基本監視区分を返します。</p>
     * <p>[詳 細] 県域コンボリスト取得時に設定</p>
     * <p>[備 考] 1：個別監視</p>
     * <p>        2：基本監視</p>
     * @return 個別監視／基本監視区分
     */
    public int getKansiFlg() {
        return kansiFlg;
    }
    /**
     * <p>[概 要] 個別監視／基本監視区分を設定します。</p>
     * <p>[詳 細] 県域コンボリスト取得時に設定</p>
     * <p>[備 考] 1：個別監視</p>
     * <p>        2：基本監視</p>
     * @param newKansiFlg 個別監視／基本監視区分
     */
    public void setKansiFlg(int newKansiFlg) {
        this.kansiFlg = newKansiFlg;
    }
    // CW32-0378 SI修正開始
    /**
     * <p>[概 要] 監視端末種別CDを返します。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 特にありません</p>
     * @return 監視端末種別CD
     */
    public int getKansiTermSbtCd() {
        return kansiTermSbtCd;
    }
    /**
     * <p>[概 要] 監視端末種別CDを設定します。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 特にありません</p>
     * @param newKansiTermSbtCd 監視端末種別CD
     */
    public void setKansiTermSbtCd(int newKansiTermSbtCd) {
        this.kansiTermSbtCd = newKansiTermSbtCd;
    }
    // CW32-0378 SI修正終了
    /**
     * <p>[概 要] 県域コンボリストを返します。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 県域支店CDの昇順</p>
     * @return 県域コンボリスト
     */
    public List getEigyoComboList() {
        return eigyoComboList;
    }
    /**
     * <p>[概 要] 県域コンボリストを設定します。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 県域支店CDの昇順</p>
     * @param newEigyoComboList 県域コンボリスト
     */
    public void setEigyoComboList(List newEigyoComboList) {
        this.eigyoComboList = newEigyoComboList;
    }
    /**
     * <p>[概 要] サービスセンタコンボリストを返します。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] サービスセンタCDの昇順</p>
     * @return サービスセンタコンボリスト
     */
    public List getScComboList() {
        return scComboList;
    }
    /**
     * <p>[概 要] サービスセンタコンボリストを設定します。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] サービスセンタCDの昇順</p>
     * @param newScComboList サービスセンタコンボリスト
     */
    public void setScComboList(List newScComboList) {
        this.scComboList = newScComboList;
    }
    /**
     * <p>[概 要] フロアコンボリストを返します。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 設置フロアCDの昇順</p>
     * @return フロアコンボリスト
     */
    public List getFloorComboList() {
        return floorComboList;
    }
    /**
     * <p>[概 要] フロアコンボリストを設定します。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 設置フロアCDの昇順</p>
     * @param newFloorComboList フロアコンボリスト
     */
    public void setFloorComboList(List newFloorComboList) {
        this.floorComboList = newFloorComboList;
    }
    /**
     * <p>[概 要] 設備群コンボリストを返します。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 装置群CDの昇順</p>
     * @return 設備群コンボリスト
     */
    public List getSotignComboList() {
        return sotignComboList;
    }
    /**
     * <p>[概 要] 設備群コンボリストを設定します。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 装置群CDの昇順</p>
     * @param newSotignComboList 設備群コンボリスト
     */
    public void setSotignComboList(List newSotignComboList) {
        this.sotignComboList = newSotignComboList;
    }
    /**
     * <p>[概 要] 設備種別群コンボリストを返します。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 装置種別群CDの昇順</p>
     * @return 設備種別群コンボリスト
     */
    public List getSothisbtComboList() {
        return sothisbtComboList;
    }
    /**
     * <p>[概 要] 設備種別群コンボリストを設定します。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 装置種別群CDの昇順</p>
     * @param newSothisbtComboList 設備種別群コンボリスト
     */
    public void setSothisbtComboList(List newSothisbtComboList) {
        this.sothisbtComboList = newSothisbtComboList;
    }
    /**
     * <p>[概 要] 対応分類コンボリストを返します。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 対応分類CDの昇順</p>
     * @return 対応分類コンボリスト
     */
    public List getTaioubunruiComboList() {
        return taioubunruiComboList;
    }
    /**
     * <p>[概 要] 対応分類コンボリストを設定します。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 対応分類CDの昇順</p>
     * @param newTaioubunruiComboList 対応分類コンボリスト
     */
    public void setTaioubunruiComboList(List newTaioubunruiComboList) {
        this.taioubunruiComboList = newTaioubunruiComboList;
    }
    /**
     * <p>[概 要] 資産管理会社コンボリストを返します。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 資産管理会社CDの昇順</p>
     * @return 資産管理会社コンボリスト
     */
    public List getSisnkaiComboList() {
        return sisnkaiComboList;
    }
    /**
     * <p>[概 要] 資産管理会社コンボリストを設定します。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 資産管理会社CDの昇順</p>
     * @param newSisnkaiComboList 資産管理会社コンボリスト
     */
    public void setSisnkaiComboList(List newSisnkaiComboList) {
        this.sisnkaiComboList = newSisnkaiComboList;
    }
    /**
     * <p>[概 要] 警報種別コンボリストを返します。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 警報種別CDの昇順</p>
     * @return 警報種別コンボリスト
     */
    public List getKeihouSbtComboList() {
        return keihouSbtComboList;
    }
    /**
     * <p>[概 要] 警報種別コンボリストを設定します。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 警報種別CDの昇順</p>
     * @param newKeihouSbtComboList 警報種別コンボリスト
     */
    public void setKeihouSbtComboList(List newKeihouSbtComboList) {
        this.keihouSbtComboList = newKeihouSbtComboList;
    }
    /**
     * <p>[概 要] ビル一覧リストを返します。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 現用かつ読み仮名名称の昇順</p>
     * @return ビル一覧リスト
     */
    public List getBillList() {
        return billList;
    }
    /**
     * <p>[概 要] ビル一覧リストを設定します。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 現用かつ読み仮名名称の昇順</p>
     * @param newBillList ビル一覧リスト
     */
    public void setBillList(List newBillList) {
        this.billList = newBillList;
    }
    /**
     * <p>[概 要] 設備・号器一覧リストを返します。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 機器品名コード、号器の昇順</p>
     * @return 設備・号器一覧リスト
     */
    public List getSetubiGokiList() {
        return setubiGokiList;
    }
    /**
     * <p>[概 要] 設備・号器一覧リストを設定します。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 機器品名コード、号器の昇順</p>
     * @param newSetubiGokiList 設備・号器一覧リスト
     */
    public void setSetubiGokiList(List newSetubiGokiList) {
        this.setubiGokiList = newSetubiGokiList;
    }
    /**
     * <p>[概 要] 計測内容一覧リストを返します。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 機器品名コード、号器の昇順</p>
     * @return 計測内容一覧リスト
     */
    public List getKeisokuList() {
        return keisokuList;
    }
    /**
     * <p>[概 要] 計測内容一覧リストを設定します。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 機器品名コード、号器の昇順</p>
     * @param newKeisokuList 計測内容一覧リスト
     */
    public void setKeisokuList(List newKeisokuList) {
        this.keisokuList = newKeisokuList;
    }
    /**
     * <p>[概 要] 警報内容（共通）一覧リストを返します。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 現用かつビル読み仮名名称の昇順</p>
     * @return 警報内容（共通）一覧リスト
     */
    public List getKeihouNaiyoComList() {
        return keihouNaiyoComList;
    }
    /**
     * <p>[概 要] 警報内容（共通）一覧リストを設定します。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 現用かつビル読み仮名名称の昇順</p>
     * @param newKeihouNaiyoComList 警報内容（共通）一覧リスト
     */
    public void setKeihouNaiyoComList(List newKeihouNaiyoComList) {
        this.keihouNaiyoComList = newKeihouNaiyoComList;
    }
    /**
     * <p>[概 要] 警報内容（装置）一覧リストを返します。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 現用かつビル読み仮名名称の昇順</p>
     * @return 警報内容（装置）一覧リスト
     */
    public List getKeihouNaiyoSotiList() {
        return keihouNaiyoSotiList;
    }
    /**
     * <p>[概 要] 警報内容（装置）一覧リストを設定します。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 現用かつビル読み仮名名称の昇順</p>
     * @param newKeihouNaiyoSotiList 警報内容（装置）一覧リスト
     */
    public void setKeihouNaiyoSotiList(List newKeihouNaiyoSotiList) {
        this.keihouNaiyoSotiList = newKeihouNaiyoSotiList;
    }
    /**
     * <p>[概 要] 警報内容（ビル）一覧リストを返します。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 現用かつビル読み仮名名称の昇順</p>
     * @return 警報内容（ビル）一覧リスト
     */
    public List getKeihouNaiyoBillList() {
        return keihouNaiyoBillList;
    }
    /**
     * <p>[概 要] 警報内容（ビル）一覧リストを設定します。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 現用かつビル読み仮名名称の昇順</p>
     * @param newKeihouNaiyoBillList 警報内容（ビル）一覧リスト
     */
    public void setKeihouNaiyoBillList(List newKeihouNaiyoBillList) {
        this.keihouNaiyoBillList = newKeihouNaiyoBillList;
    }
    /**
     * <p>[概 要] 条件展開一覧リストを返します。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 県域支店CD、サービスセンタCDの昇順</p>
     * @return 条件展開一覧リスト
     */
    public List getJokenTenkaiList() {
        return jokenTenkaiList;
    }
    /**
     * <p>[概 要] 条件展開一覧リストを設定します。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 県域支店CD、サービスセンタCDの昇順</p>
     * @param newJokenTenkaiList 条件展開一覧リスト
     */
    public void setJokenTenkaiList(List newJokenTenkaiList) {
        this.jokenTenkaiList = newJokenTenkaiList;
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
        sb.append("reqSbt = ");                            //
        sb.append(reqSbt);                                 // 要求種別
        sb.append(", ");                                   //
        if (comboSbt != null) {                           // コンボリスト種別NULLチェック
            sb.append("comboSbt.count = ");                //
            sb.append(comboSbt.length);                    // コンボリスト数
            for (int i = 0; i < comboSbt.length; i++) {   // 配列数分、ループ
                sb.append(", ");                           //
                sb.append("comboSbt[");                    //
                sb.append(i);                              // コンボリスト配列
                sb.append("]");                            //
                sb.append(" = ");                          //
                sb.append(comboSbt[i]);                    // コンボリスト配列の種別
            }
        }
        sb.append(", ");                                   //
        if (listSbt != null) {                            // 一覧リスト種別NULLチェック
            sb.append("listSbt.count = ");                 //
            sb.append(listSbt.length);                     // 一覧リスト数
            for (int i = 0; i < listSbt.length; i++) {    // 配列数分、ループ
                sb.append(", ");                           //
                sb.append("listSbt[");                     //
                sb.append(i);                              // 一覧リスト配列
                sb.append("]");                            //
                sb.append(" = ");                          //
                sb.append(listSbt[i]);                     // 一覧リスト配列の種別
            }
        }
        sb.append(", ");                                   //
        sb.append("procResult = ");                        //
        sb.append(procResult);                             // 処理結果
        sb.append(", ");                                   //
        sb.append("kansiFlg = ");                          //
        sb.append(kansiFlg);                               // 個別監視／基本監視区分
        return sb.toString();
    }
}

/*
 * $Log: OpeFstActSptComComboListGetResBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

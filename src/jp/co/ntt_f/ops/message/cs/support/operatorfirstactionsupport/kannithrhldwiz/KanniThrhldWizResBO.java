package jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.kannithrhldwiz;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 簡易しきい値作成ウィザード結果BOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/17 v3_2-35 新規</p>
 * <p>[履 歴] 2008/04/26 CW32-0494SI 修正</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/17 平山 剛士 初版
 * @author 2008/04/26 富永　賢士 CW32-0494SI修正
 */

public class KanniThrhldWizResBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KanniThrhldWizResBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";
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
    private KanniThrhldEnBO resultEnData = null;
    /**
     * 県域支店名称です。
     */
    private String eigyoNm = null;
    /**
     * サービスセンタ名称です。
     */
    private String scNm = null;
    /**
     * ビル名称です。
     */
    private String billNm = null;
    // CW32-0494 SI追加開始
    /**
     * ビルランク名称です。
     */
    private String blrankNm = null;
    // CW32-0494 SI追加開始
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
     * 計測内容名称です。
     */
    private String keisokuNm = null;
    /**
     * 極性です。
     */
    private String kyokuseiNm = null;
    /**
     * 計測単位名称です。
     */
    private String keisokutaniNm = null;
    /**
     * 計測端子種別CDです。
     */
    private int keisokutansisbtCd = NullValueConstants.INT_NULL;
    /**
     * 業拡用組織フラグです。
     */
    private int gykFlg = NullValueConstants.INT_NULL;
    /**
     * 計測IDです。
     */
    private String keisokuId = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public KanniThrhldWizResBO() {
        super();
        resultEnData = new KanniThrhldEnBO();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage コピー元のメッセージ
     */
    public KanniThrhldWizResBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
        if ((requestMessage != null) && (requestMessage instanceof KanniThrhldWizReqBO)) {
            KanniThrhldWizReqBO req = (KanniThrhldWizReqBO) requestMessage;
            this.startUpSbt = req.getStartUpSbt();    // 起動元種別
            this.reqSbt     = req.getReqSbt();        // 要求種別
            this.chkSbt     = req.getChkSbt();        // チェック種別
        }
        resultEnData = new KanniThrhldEnBO();
    }

    /**
     * <p>[概 要] 起動元種別を返します。</p>
     * <p>[詳 細] 簡易しきい値作成ウィザードの起動元識別（処理区分）</p>
     * <p>[備 考] 1：オペレータ初動サポート一覧画面（新規追加）</p>
     * <p>        2：オペレータ初動サポート一覧画面（変更）</p>
     * <p>        3：定間隔計測画面（新規追加）</p>
     * <p>        4：アラーム通知画面（再設定）</p>
     * @return 起動元種別
     */
    public int getStartUpSbt() {
        return startUpSbt;
    }
    /**
     * <p>[概 要] 起動元種別を設定します。</p>
     * <p>[詳 細] 簡易しきい値作成ウィザードの起動元識別（処理区分）</p>
     * <p>[備 考] 1：オペレータ初動サポート一覧画面（新規追加）</p>
     * <p>        2：オペレータ初動サポート一覧画面（変更）</p>
     * <p>        3：定間隔計測画面（新規追加）</p>
     * <p>        4：アラーム通知画面（再設定）</p>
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
     * <p>[備 考] 特にありません</p>
     * @return 処理結果
     */
    public int getProcResult() {
        return procResult;
    }
    /**
     * <p>[概 要] 処理結果を設定します。</p>
     * <p>[備 考] 処理結果</p>
     * <p>[備 考] 特にありません</p>
     * @param newprocResult 処理結果
     */
    public void setProcResult(int newprocResult) {
        this.procResult = newprocResult;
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
    // CW32-0494 SI追加開始
    /**
     * <p>[概 要] ビルランク名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランク名称
     */
    public String getBlrankNm() {
        return blrankNm;
    }
    /**
     * <p>[概 要] ビルランク名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBlrankNm ビルランク名称
     */
    public void setBlrankNm(String newBlrankNm) {
        this.blrankNm = newBlrankNm;
    }
    // CW32-0494 SI追加終了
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
     * <p>[概 要] 号器称を返します。</p>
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
     * <p>[概 要] 計測内容名称を返します。</p>
     * <p>[詳 細] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @return 計測内容名称
     */
    public String getKeisokuNm() {
        return keisokuNm;
    }
    /**
     * <p>[概 要] 計測内容名称を設定します。</p>
     * <p>[備 考] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @param newKeisokuNm 計測内容名称
     */
    public void setKeisokuNm(String newKeisokuNm) {
        this.keisokuNm = newKeisokuNm;
    }
    /**
     * <p>[概 要] 極性を返します。</p>
     * <p>[詳 細] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @return 極性
     */
    public String getKyokuseiNm() {
        return kyokuseiNm;
    }
    /**
     * <p>[概 要] 極性を設定します。</p>
     * <p>[備 考] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @param newKyokuseiNm 極性
     */
    public void setKyokuseiNm(String newKyokuseiNm) {
        this.kyokuseiNm = newKyokuseiNm;
    }
    /**
     * <p>[概 要] 計測単位名称を返します。</p>
     * <p>[詳 細] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @return 計測単位名称
     */
    public String getKeisokutaniNm() {
        return keisokutaniNm;
    }
    /**
     * <p>[概 要] 計測単位名称を設定します。</p>
     * <p>[備 考] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 計測単位種別CDが2の場合”分”</p>
     * @param newKeisokutaniNm 計測単位名称
     */
    public void setKeisokutaniNm(String newKeisokutaniNm) {
        this.keisokutaniNm = newKeisokutaniNm;
    }
    /**
     * <p>[概 要] 結果情報を返します。</p>
     * <p>[詳 細] 簡易しきい値EnのBO</p>
     * <p>        サーバから取得、設定した値を設定</p>
     * <p>[備 考] 簡易しきい値EnBO参照</p>
     * @return 結果情報
     */
    public KanniThrhldEnBO getResultEnData() {
    return resultEnData;
    }
    /**
     * <p>[概 要] 結果情報を設定します。</p>
     * <p>[詳 細] 簡易しきい値EnのBO</p>
     * <p>        サーバから取得、設定した値を設定</p>
     * <p>[備 考] 簡易しきい値EnBO参照</p>
     * @param newResultEnData 結果情報
     */
    public void setResultEnData(KanniThrhldEnBO newResultEnData) {
        this.resultEnData = newResultEnData;
    }
    /**
     * <p>[概 要] 計測端子種別CDを返します。</p>
     * <p>[詳 細] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @return 計測端子種別CD
     */
    public int getKeisokutansisbtCd() {
        return keisokutansisbtCd;
    }
    /**
     * <p>[概 要] 計測端子種別CDを設定します。</p>
     * <p>[備 考] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @param newKeisokutansisbtCd 計測端子種別CD
     */
    public void setKeisokutansisbtCd(int newKeisokutansisbtCd) {
        this.keisokutansisbtCd = newKeisokutansisbtCd;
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
     * <p>[概 要] 計測IDを返します。</p>
     * <p>[詳 細] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @return 計測ID
     */
    public String getKeisokuId() {
        return keisokuId;
    }
    /**
     * <p>[概 要] 計測IDを設定します。</p>
     * <p>[備 考] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @param newKeisokuId 計測ID
     */
    public void setKeisokuId(String newKeisokuId) {
        this.keisokuId = newKeisokuId;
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
        sb.append(resultEnData.toString());                // 結果情報
        sb.append(", ");                                   //
        sb.append("eigyoNm = ");                           //
        sb.append(eigyoNm);                                // 県域支店名称
        sb.append(", ");                                   //
        sb.append("scNm = ");                              //
        sb.append(scNm);                                   // サービスセンタ名称
        sb.append(", ");                                   //
        sb.append("billNm = ");                            //
        sb.append(billNm);                                 // ビル名称
        // CW32-0494 SI追加開始
        sb.append(", ");                                   //
        sb.append("blrankNm = ");                          //
        sb.append(blrankNm);                               // ビルランク名称
        // CW32-0494 SI追加開始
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
        sb.append("keisokuNm = ");                         //
        sb.append(keisokuNm);                              // 計測内容名称
        sb.append(", ");                                   //
        sb.append("kyokuseiNm = ");                        //
        sb.append(kyokuseiNm);                             // 極性
        sb.append(", ");                                   //
        sb.append("keisokutaniNm = ");                     //
        sb.append(keisokutaniNm);                          // 計測単位名称
        sb.append(", ");                                   //
        sb.append("keisokutansisbtCd = ");                 //
        sb.append(keisokutansisbtCd);                      // 計測端子種別CD
        sb.append(", ");                                   //
        sb.append("gykFlg = ");                            //
        sb.append(gykFlg);                                 // 業拡用組織フラグ
        sb.append(", ");                                   //
        sb.append("keisokuId = ");                         //
        sb.append(keisokuId);                              // 計測ID
        return sb.toString();
    }
}

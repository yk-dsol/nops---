package jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist;

import java.util.List;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;


/**
 * <p>[概 要] オペレータ初動サポート一覧の表示情報検索結果です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/21 v3_2-35 新規</p>
 * <p>[履 歴] 2008/04/23 CW32-0491SI 修正</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/21 鄭 宰奉 初版
 * @author 2008/04/23 富永　賢士 CW32-0491SI修正
 */
public class OpeFstActSptListSrchResBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeFstActSptListSrchResBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";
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
     * 要求種別です。
     */
    private int[] reqSbt = null;
    /**
     * 処理結果です。
     */
    private int procResult = PROCRESULT_ERR;
    /**
     * 検索対象ＩＤです。
     */
    private long srchId = NullValueConstants.LONG_NULL;
    /**
     * 対応分類結果リストです。
     */
    private List resultListTaioubunrui = null;
    /**
     * アラーム結果リストです。
     */
    private List resultListSysalm = null;
    /**
     * 簡易しきい値結果リストです。
     */
    private List resultListKanniThrhld = null;
    /**
     * 対応分類条件結果リストです。
     */
    private List resultListTaioubunruiJoken = null;
    /**
     * アラーム条件結果リストです。
     */
    private List resultListSysalmJoken = null;
    /**
     * 簡易しきい値条件詳細結果リストです。
     */
    private List resultListKanniThrhldJoken = null;
    // CW32-0491 SI追加開始
    /**
     * 検索結果の親名称です。（条件一覧検索のみ設定）
     */
    private String resultParentNm = null;
    // CW32-0491 SI追加終了
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OpeFstActSptListSrchResBO() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage コピー元のメッセージ
     */
    public OpeFstActSptListSrchResBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
        if ((requestMessage != null) && (requestMessage instanceof OpeFstActSptListSrchReqBO)) {
            OpeFstActSptListSrchReqBO req = (OpeFstActSptListSrchReqBO) requestMessage;
            this.reqSbt = req.getReqSbt();    // 要求種別
            this.srchId = req.getSrchId();    // 検索対象ＩＤ
        }
    }

    /**
     * <p>[概 要] 処理結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理結果
     */
    public int getProcResult() {
        return procResult;
    }
    /**
     * <p>[概 要] 処理結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newProcResult 処理結果
     */
    public void setProcResult(int newProcResult) {
        this.procResult = newProcResult;
    }
    /**
     * <p>[概 要] 検索対象ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 検索対象ＩＤ
     */
    public long getSrchId() {
        return srchId;
    }
    /**
     * <p>[概 要] 検索対象ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSrchId 検索対象ＩＤ
     */
    public void setSrchId(long newSrchId) {
        this.srchId = newSrchId;
    }
    /**
     * <p>[概 要] 対応分類結果リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 結果リスト
     */
    public List getResultListTaioubunrui() {
        return resultListTaioubunrui;
    }
    /**
     * <p>[概 要] 対応分類結果リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResultList 結果リスト
     */
    public void setResultListTaioubunrui(List newResultList) {
        this.resultListTaioubunrui = newResultList;
    }
    /**
     * <p>[概 要] アラーム結果リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 結果リスト
     */
    public List getResultListSysalm() {
        return resultListSysalm;
    }
    /**
     * <p>[概 要] アラーム結果リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResultList 結果リスト
     */
    public void setResultListSysalm(List newResultList) {
        this.resultListSysalm = newResultList;
    }
    /**
     * <p>[概 要] 簡易しきい値結果リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 結果リスト
     */
    public List getResultListKanniThrhld() {
        return resultListKanniThrhld;
    }
    /**
     * <p>[概 要] 簡易しきい値結果リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResultList 結果リスト
     */
    public void setResultListKanniThrhld(List newResultList) {
        this.resultListKanniThrhld = newResultList;
    }
    /**
     * <p>[概 要] 対応分類条件結果リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 結果リスト
     */
    public List getResultListTaioubunruiJoken() {
        return resultListTaioubunruiJoken;
    }
    /**
     * <p>[概 要] 対応分類条件結果リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResultList 結果リスト
     */
    public void setResultListTaioubunruiJoken(List newResultList) {
        this.resultListTaioubunruiJoken = newResultList;
    }
    /**
     * <p>[概 要] アラーム条件結果リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 結果リスト
     */
    public List getResultListSysalmJoken() {
        return resultListSysalmJoken;
    }
    /**
     * <p>[概 要] アラーム条件結果リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResultList 結果リスト
     */
    public void setResultListSysalmJoken(List newResultList) {
        this.resultListSysalmJoken = newResultList;
    }
    /**
     * <p>[概 要] 簡易しきい値条件結果リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 結果リスト
     */
    public List getResultListKanniThrhldJoken() {
        return resultListKanniThrhldJoken;
    }
    /**
     * <p>[概 要] 簡易しきい値条件結果リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResultList 結果リスト
     */
    public void setResultListKanniThrhldJoken(List newResultList) {
        this.resultListKanniThrhldJoken = newResultList;
    }
    /**
     * <p>[概 要] 要求種別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 要求種別
     */
    public int[] getReqSbt() {
        return reqSbt;
    }
    /**
     * <p>[概 要] 要求種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReqSbt 要求種別
     */
    public void setReqSbt(int[] newReqSbt) {
        this.reqSbt = newReqSbt;
    }
    // CW32-0491 SI追加開始
    /**
     * <p>[概 要] 検索結果の親名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 検索結果の親名称
     */
    public String getResultParentNm() {
        return resultParentNm;
    }
    /**
     * <p>[概 要] 検索結果の親名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResultParentNm 検索結果の親名称
     */
    public void setResultParentNm(String newResultParentNm) {
        this.resultParentNm = newResultParentNm;
    }
    // CW32-0491 SI追加終了

    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {
        StringBuffer sb = new StringBuffer("");
        sb.append(super.toString());
        if (reqSbt != null) {                             // 要求種別NULLチェック
            sb.append("reqSbt.count = ");                  //
            sb.append(reqSbt.length);                      // コンボリスト数
            for (int i = 0; i < reqSbt.length; i++) {     // 配列数分、ループ
                sb.append(", ");                           //
                sb.append("comboSbt[");                    //
                sb.append(i);                              // 要求種別配列
                sb.append("]");                            //
                sb.append(" = ");                          //
                sb.append(reqSbt[i]);                      // 要求種別配列の種別
            }
        }
        sb.append(", ");                                   //
        sb.append("procResult = ");                        //
        sb.append(procResult);                             // 処理結果
        sb.append(", ");                                   //
        sb.append("srchId = ");                            //
        sb.append(srchId);                                 // 検索対象ID
        // CW32-0491 SI追加開始
        sb.append("resultParentNm = ");                    //
        sb.append(resultParentNm);                         // 検索結果の親名称
        // CW32-0491 SI追加終了
        return sb.toString();
    }
}

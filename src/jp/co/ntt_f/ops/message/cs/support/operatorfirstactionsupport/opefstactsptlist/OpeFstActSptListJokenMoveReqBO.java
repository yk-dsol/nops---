package jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist;

import java.util.List;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 条件移動先設定要求のCS間メッセージです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/12/21 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/21 胡　佳平  初版
 */
public class OpeFstActSptListJokenMoveReqBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeFstActSptListJokenMoveReqBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";
    /**
     * 対応分類です。
     */
    public static final int REQSBT_TAIOUBUNRUI = 1;
    /**
     * アラームです。
     */
    public static final int REQSBT_SYSALM = 2;
    /**
     * 選択OPCです。
     */
    private int selectOpcSbtCd = NullValueConstants.INT_NULL;
    /**
     * 要求種別です。
     */
    private int reqSbt = NullValueConstants.INT_NULL;
    /**
     * 処理結果です。
     */
    private int procResult = NullValueConstants.INT_NULL;
    /**
     * 移動元対応分類ＣＤ/アラームＩＤです。
     */
    private long moveFromTaioubunruiCdAlmId = NullValueConstants.LONG_NULL;
    /**
     * 移動元対応分類名称/アラーム名称です。
     */
    private String moveFromTaioubunruiNmAlmNm = null;
    /**
     * 移動先対応分類ＣＤ/アラームＩＤです。
     */
    private long moveToTaioubunruiCdAlmId = NullValueConstants.LONG_NULL;
    /**
     * 移動先対応分類名称/アラーム名称です。
     */
    private String moveToTaioubunruiNmAlmNm = null;
    /**
     * 対応分類条件一覧リストです。
     */
    private List taioubunruiJokenList = null;
    /**
     * アラーム条件一覧リストです。
     */
    private List sysalmJokenList = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OpeFstActSptListJokenMoveReqBO() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage コピー元のメッセージ
     */
    public OpeFstActSptListJokenMoveReqBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] 移動元対応分類ＣＤ/アラームＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 移動元対応分類ＣＤ/アラームＩＤ
     */
    public long getMoveFromTaioubunruiCdAlmId() {
        return moveFromTaioubunruiCdAlmId;
    }
    /**
     * <p>[概 要] 移動元対応分類ＣＤ/アラームＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMoveFromTaioubunruiCdAlmId 移動元対応分類ＣＤ/アラームＩＤ
     */
    public void setMoveFromTaioubunruiCdAlmId(long newMoveFromTaioubunruiCdAlmId) {
        moveFromTaioubunruiCdAlmId = newMoveFromTaioubunruiCdAlmId;
    }
    /**
     * <p>[概 要] 移動元対応分類名称/アラーム名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 移動元対応分類名称/アラーム名称
     */
    public String getMoveFromTaioubunruiNmAlmNm() {
        return moveFromTaioubunruiNmAlmNm;
    }
    /**
     * <p>[概 要] 移動元対応分類名称/アラーム名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMoveFromTaioubunruiNmAlmNm 移動元対応分類名称/アラーム名称
     */
    public void setMoveFromTaioubunruiNmAlmNm(String newMoveFromTaioubunruiNmAlmNm) {
        moveFromTaioubunruiNmAlmNm = newMoveFromTaioubunruiNmAlmNm;
    }
    /**
     * <p>[概 要] 移動先対応分類ＣＤ/アラームＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 移動先対応分類ＣＤ/アラームＩＤ
     */
    public long getMoveToTaioubunruiCdAlmId() {
        return moveToTaioubunruiCdAlmId;
    }
    /**
     * <p>[概 要] 移動先対応分類ＣＤ/アラームＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMoveToTaioubunruiCdAlmId 移動先対応分類ＣＤ/アラームＩＤ
     */
    public void setMoveToTaioubunruiCdAlmId(long newMoveToTaioubunruiCdAlmId) {
        moveToTaioubunruiCdAlmId = newMoveToTaioubunruiCdAlmId;
    }
    /**
     * <p>[概 要] 移動先対応分類名称/アラーム名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 移動先対応分類名称/アラーム名称
     */
    public String getMoveToTaioubunruiNmAlmNm() {
        return moveToTaioubunruiNmAlmNm;
    }
    /**
     * <p>[概 要] 移動先対応分類名称/アラーム名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMoveToTaioubunruiNmAlmNm 移動先対応分類名称/アラーム名称
     */
    public void setMoveToTaioubunruiNmAlmNm(String newMoveToTaioubunruiNmAlmNm) {
        moveToTaioubunruiNmAlmNm = newMoveToTaioubunruiNmAlmNm;
    }
    /**
     * <p>[概 要] 選択ＯＰＣを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 選択ＯＰＣ
     */
    public int getSelectOpcSbtCd() {
        return selectOpcSbtCd;
    }
    /**
     * <p>[概 要] 選択ＯＰＣを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSelectOpcSbtCd 選択ＯＰＣ
     */
    public void setSelectOpcSbtCd(int newSelectOpcSbtCd) {
        selectOpcSbtCd = newSelectOpcSbtCd;
    }
    /**
     * <p>[概 要] 要求種別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] １：対応分類</p>
     * <p>        ２：アラーム</p>
     * @return 要求種別
     */
    public int getReqSbt() {
        return reqSbt;
    }
    /**
     * <p>[概 要] 要求種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] １：対応分類</p>
     * <p>        ２：アラーム</p>
     * @param newReqSbt 要求種別
     */
    public void setReqSbt(int newReqSbt) {
        reqSbt = newReqSbt;
    }
    /**
     * <p>[概 要] 対応分類一覧リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類一覧リスト
     */
    public List getTaioubunruiJokenList() {
        return taioubunruiJokenList;
    }
    /**
     * <p>[概 要] 対応分類一覧リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiList 対応分類一覧リスト
     */
    public void setTaioubunruiJokenList(List newTaioubunruiList) {
        taioubunruiJokenList = newTaioubunruiList;
    }
    /**
     * <p>[概 要] アラーム一覧リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラーム一覧リスト
     */
    public List getSysalmJokenList() {
        return sysalmJokenList;
    }
    /**
     * <p>[概 要] アラーム一覧リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSysalmList アラーム一覧リスト
     */
    public void setSysalmJokenList(List newSysalmList) {
        sysalmJokenList = newSysalmList;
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
        procResult = newProcResult;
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
        sb.append("selectOpcSbtCd = ");                    //
        sb.append(selectOpcSbtCd);                         // 選択OPC
        sb.append(", ");                                   //
        sb.append("reqSbt = ");                            //
        sb.append(reqSbt);                                 // 要求種別
        sb.append(", ");                                   //
        sb.append("procResult = ");                        //
        sb.append(procResult);                             // 処理結果
        sb.append(", ");                                   //
        sb.append("moveFromTaioubunruiCdAlmId = ");        //
        sb.append(moveFromTaioubunruiCdAlmId);             // 移動元対応分類CD/アラームID
        sb.append(", ");                                   //
        sb.append("moveFromTaioubunruiNmAlmNm = ");        //
        sb.append(moveFromTaioubunruiNmAlmNm);             // 移動元対応分類名称/アラーム名称
        sb.append(", ");                                   //
        sb.append("moveToTaioubunruiCdAlmId = ");          //
        sb.append(moveToTaioubunruiCdAlmId);               // 移動先対応分類CD/アラームID
        sb.append(", ");                                   //
        sb.append("moveToTaioubunruiNmAlmNm = ");          //
        sb.append(moveToTaioubunruiNmAlmNm);               // 移動先対応分類名称/アラーム名称
        return sb.toString();
    }
}

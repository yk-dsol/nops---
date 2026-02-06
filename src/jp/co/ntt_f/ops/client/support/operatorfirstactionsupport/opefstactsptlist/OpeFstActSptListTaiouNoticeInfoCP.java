package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.opefstactsptlist;

import java.util.List;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListNoticeInfoListBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListTaioubunruiListBO;

/**
 * <p>[概 要] 対応分類・アラーム作成画面間パラメータです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/17 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/17 胡　佳平 初版
 */
public class OpeFstActSptListTaiouNoticeInfoCP {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeFstActSptListTaiouNoticeInfoCP.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";
    /**
     * 対応分類
     */
    public static final int REQSBT_TAIOUBUNRUI = 1;
    /**
     * アラーム（新規）
     */
    public static final int REQSBT_ARAMU = 2;
    /**
     * １：登録要求
     */
    public static final int PROCSBT_ADD = 1;
    /**
     * ２：変更要求を設定
     */
    public static final int PROCSBT_CHANGE = 2;
    /**
     * 選択OPCです。
     */
    private int selectOpcSbtCd = NullValueConstants.INT_NULL;
    /**
     * 要求種別です。
     */
    private int reqSbt = NullValueConstants.INT_NULL;
    /**
     * 処理種別です。
     */
    private int procSbt = NullValueConstants.INT_NULL;
    /**
     * 対応分類一覧BOです。
     */
    private OpeFstActSptListTaioubunruiListBO taioubunruiListBO = null;
    /**
     * アラーム一覧BOです。
     */
    private OpeFstActSptListNoticeInfoListBO noticeInfoListBO = null;
    /**
     * 対応分類一覧リストです。
     */
    private List taioubunruiList = null;
    /**
     * アラーム一覧リストです。
     */
    private List sysalmList = null;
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

    public OpeFstActSptListTaiouNoticeInfoCP() {
        super();
    }

    /**
     * <p>[概 要] 処理種別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return procSbt 処理種別
     */
    public int getProcSbt() {
        return procSbt;
    }
    /**
     * <p>[概 要] 処理種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newProcSbt 処理種別。
     */
    public void setProcSbt(int newProcSbt) {
        procSbt = newProcSbt;
    }
    /**
     * <p>[概 要] 要求種別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return reqSbt 要求種別。
     */
    public int getReqSbt() {
        return reqSbt;
    }
    /**
     * <p>[概 要] 要求種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReqSbt reqSbt 要求種別。
     */
    public void setReqSbt(int newReqSbt) {
        reqSbt = newReqSbt;
    }
    /**
     * <p>[概 要] 選択OPCを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 選択OPC
     */
    public int getSelectOpcSbtCd() {
        return selectOpcSbtCd;
    }
    /**
     * <p>[概 要] 選択OPCを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSelectOpcSbtCd 選択OPC
     */
    public void setSelectOpcSbtCd(int newSelectOpcSbtCd) {
        this.selectOpcSbtCd = newSelectOpcSbtCd;
    }
    /**
     * <p>[概 要] アラーム一覧リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return sysalmList アラーム一覧リスト
     */
    public List getSysalmList() {
        return sysalmList;
    }
    /**
     * <p>[概 要] アラーム一覧リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSysalmList アラーム一覧リスト
     */
    public void setSysalmList(List newSysalmList) {
        sysalmList = newSysalmList;
    }
    /**
     * <p>[概 要] 対応分類一覧リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return taioubunruiList 対応分類一覧リスト
     */
    public List getTaioubunruiList() {
        return taioubunruiList;
    }
    /**
     * <p>[概 要] 対応分類一覧リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiList 対応分類一覧リスト
     */
    public void setTaioubunruiList(List newTaioubunruiList) {
        taioubunruiList = newTaioubunruiList;
    }

    /**
     * <p>[概 要] アラーム条件一覧リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return sysalmJokenList アラーム条件一覧リスト
     */
    public List getSysalmJokenList() {
        return sysalmJokenList;
    }
    /**
     * <p>[概 要] 対応分類条件一覧リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSysalmJokenList 対応分類条件一覧リスト
     */
    public void setSysalmJokenList(List newSysalmJokenList) {
        sysalmJokenList = newSysalmJokenList;
    }
    /**
     * <p>[概 要] アラーム条件一覧リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return taioubunruiJokenList アラーム条件一覧リスト
     */
    public List getTaioubunruiJokenList() {
        return taioubunruiJokenList;
    }
    /**
     * <p>[概 要] 対応分類条件一覧リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiJokenList 対応分類条件一覧リスト
     */
    public void setTaioubunruiJokenList(List newTaioubunruiJokenList) {
        taioubunruiJokenList = newTaioubunruiJokenList;
    }
    /**
     * <p>[概 要] アラーム一覧BOを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return noticeInfoListBO アラーム一覧BO
     */
    public OpeFstActSptListNoticeInfoListBO getNoticeInfoListBO() {
        return noticeInfoListBO;
    }
    /**
     * <p>[概 要] アラーム一覧BOを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNoticeInfoListBO アラーム一覧BO
     */
    public void setNoticeInfoListBO(
            OpeFstActSptListNoticeInfoListBO newNoticeInfoListBO) {
        noticeInfoListBO = newNoticeInfoListBO;
    }
    /**
     * <p>[概 要] 対応分類一覧BOを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return taioubunruiListBO 対応分類一覧BO
     */
    public OpeFstActSptListTaioubunruiListBO getTaioubunruiListBO() {
        return taioubunruiListBO;
    }
    /**
     * <p>[概 要] 対応分類一覧BOを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiListBO 対応分類一覧BO
     */
    public void setTaioubunruiListBO(
            OpeFstActSptListTaioubunruiListBO newTaioubunruiListBO) {
        taioubunruiListBO = newTaioubunruiListBO;
    }
}

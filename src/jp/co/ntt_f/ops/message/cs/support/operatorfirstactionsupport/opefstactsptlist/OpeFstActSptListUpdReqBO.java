package jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 登録要求のCS間メッセージです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/12/21 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/21 胡　佳平  初版
 */
public class OpeFstActSptListUpdReqBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeFstActSptListUpdReqBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";
    /**
     * 対応分類です。
     */
    public static final int REQSBT_TAIOUBUNRUI = 1;
    /**
     * アラームです。
     */
    public static final int REQSBT_SYSALM = 2;
    /**
     * 登録要求です。
     */
    public static final int PROCSBT_ADD = 1;
    /**
     * 変更要求です。
     */
    public static final int PROCSBT_CHG = 2;

    /**
     * 要求種別です。
     */
    private int reqSbt = NullValueConstants.INT_NULL;
    /**
     * 処理種別です。
     */
    private int procSbt = NullValueConstants.INT_NULL;
    /**
     * 選択ＯＰＣです。
     */
    private int selectOpcSbtCd = NullValueConstants.INT_NULL;
    /**
     * 対応分類一覧データです。
     */
    private OpeFstActSptListTaioubunruiListBO taioubunruiData = null;
    /**
     * アラーム一覧データです。
     */
    private OpeFstActSptListNoticeInfoListBO sysalmData = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OpeFstActSptListUpdReqBO() {
        super();
        taioubunruiData = new OpeFstActSptListTaioubunruiListBO();
        sysalmData = new OpeFstActSptListNoticeInfoListBO();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage コピー元のメッセージ
     */
    public OpeFstActSptListUpdReqBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
        taioubunruiData = new OpeFstActSptListTaioubunruiListBO();
        sysalmData = new OpeFstActSptListNoticeInfoListBO();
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
     * <p>[概 要] 処理種別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] １：登録要求</p>
     * <p>　　　　２：変更要求</p>
     * @return 処理種別
     */
    public int getProcSbt() {
        return procSbt;
    }
    /**
     * <p>[概 要] 処理種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] １：登録要求</p>
     * <p>　　　　２：変更要求</p>
     * @param newProcSbt 処理種別
     */
    public void setProcSbt(int newProcSbt) {
        procSbt = newProcSbt;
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
     * <p>[概 要] 対応分類一覧データを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類一覧データ
     */
    public OpeFstActSptListTaioubunruiListBO getTaioubunruiData() {
        return taioubunruiData;
    }
    /**
     * <p>[概 要] 対応分類一覧データを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiData 対応分類一覧データ
     */
    public void setTaioubunruiData(OpeFstActSptListTaioubunruiListBO newTaioubunruiData) {
        taioubunruiData = newTaioubunruiData;
    }
    /**
     * <p>[概 要] アラーム一覧データを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラーム一覧データ
     */
    public OpeFstActSptListNoticeInfoListBO getSysalmData() {
        return sysalmData;
    }
    /**
     * <p>[概 要] アラーム一覧データを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSysalmData アラームリスト
     */
    public void setSysalmData(OpeFstActSptListNoticeInfoListBO newSysalmData) {
        sysalmData = newSysalmData;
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
        sb.append("procSbt = ");                           //
        sb.append(procSbt);                                // 処理種別
        sb.append(", ");                                   //
        sb.append("selectOpcSbtCd = ");                    //
        sb.append(selectOpcSbtCd);                         // 選択OPC
        if (taioubunruiData != null) {                    // 対応分類一覧データNULLチェック
            sb.append(taioubunruiData.toString());         // 対応分類一覧データ
        }
        if (sysalmData != null) {                         // アラーム一覧データNULLチェック
            sb.append(sysalmData.toString());              // アラーム一覧データ
        }
        return sb.toString();
    }
}

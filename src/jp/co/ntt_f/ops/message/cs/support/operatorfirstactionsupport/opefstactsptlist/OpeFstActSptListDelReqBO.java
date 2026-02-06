package jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist;

import java.util.List;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 削除要求BOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/21 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/21 尹 星晋 初版
 */
public class OpeFstActSptListDelReqBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeFstActSptListDelReqBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";
    /**
     * 対応分類です。
     */
    public static final int REQSBT_TAIOUBUNRUI = 1;
    /**
     * アラームです。
     */
    public static final int REQSBT_SYSALM = 2;
    /**
     * 簡易しきい値です。
     */
    public static final int REQSBT_KANNITHRHLD = 3;
    /**
     * 対応分類条件です。
     */
    public static final int REQSBT_TAIOUBUNRUI_JOKEN = 4;
    /**
     * アラーム条件です。
     */
    public static final int REQSBT_SYSALM_JOKEN = 5;
    /**
     * 簡易しきい値条件詳細です。
     */
    public static final int REQSBT_KANNITHRHLD_JOKEN = 6;
    /**
     * 要求種別です。
     */
    private int reqSbt = NullValueConstants.INT_NULL;
    /**
     * 選択OPCです。
     */
    private int selectOpcSbtCd = NullValueConstants.INT_NULL;
    /**
     * 削除対象対応分類一覧データです。
     */
    private OpeFstActSptListTaioubunruiListBO delDataTaioubunrui = null;
    /**
     * 削除対象アラーム一覧データです。
     */
    private OpeFstActSptListNoticeInfoListBO delDataSysalm = null;
    /**
     * 削除対象簡易しきい値一覧データです。
     */
    private OpeFstActSptListKanniThrhldListBO delDataKanniThrhld = null;
    /**
     * 削除対象対応分類条件一覧リストです。
     */
    private List delListTaioubunruiJoken = null;
    /**
     * 削除対象アラーム条件一覧リストです。
     */
    private List delListSysalmJoken = null;
    /**
     * 削除対象簡易しきい値条件詳細データです。
     */
    private OpeFstActSptListKanniThrhldJokenListBO delDataKanniThrhldJoken = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OpeFstActSptListDelReqBO() {
        super();
        delDataTaioubunrui = new OpeFstActSptListTaioubunruiListBO();
        delDataSysalm = new OpeFstActSptListNoticeInfoListBO ();
        delDataKanniThrhld = new OpeFstActSptListKanniThrhldListBO();
        delDataKanniThrhldJoken = new OpeFstActSptListKanniThrhldJokenListBO();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage コピー元のメッセージ
     */
    public OpeFstActSptListDelReqBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
        delDataTaioubunrui = new OpeFstActSptListTaioubunruiListBO();
        delDataSysalm = new OpeFstActSptListNoticeInfoListBO ();
        delDataKanniThrhld = new OpeFstActSptListKanniThrhldListBO();
        delDataKanniThrhldJoken = new OpeFstActSptListKanniThrhldJokenListBO();
    }

    /**
     * <p>[概 要] 要求種別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 要求種別
     */
    public int getReqSbt() {
        return reqSbt;
    }
    /**
     * <p>[概 要] 要求種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReqSbt 要求種別
     */
    public void setReqSbt(int newReqSbt) {
        this.reqSbt = newReqSbt;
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
     * <p>[概 要] 削除対象対応分類一覧データを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 削除対象データ
     */
    public OpeFstActSptListTaioubunruiListBO getDelDataTaioubunrui() {
        return delDataTaioubunrui;
    }
    /**
     * <p>[概 要] 削除対象対応分類一覧データを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDelData 削除対象データ
     */
    public void setDelDataTaioubunrui(OpeFstActSptListTaioubunruiListBO newDelData) {
        this.delDataTaioubunrui = newDelData;
    }
    /**
     * <p>[概 要] 削除対象アラーム一覧データを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 削除対象データ
     */
    public OpeFstActSptListNoticeInfoListBO getDelDataSysalm() {
        return delDataSysalm;
    }
    /**
     * <p>[概 要] 削除対象アラーム一覧データを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDelData 削除対象データ
     */
    public void setDelDataSysalm(OpeFstActSptListNoticeInfoListBO newDelData) {
        this.delDataSysalm = newDelData;
    }
    /**
     * <p>[概 要] 削除対象簡易しきい値一覧データを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 削除対象データ
     */
    public OpeFstActSptListKanniThrhldListBO getDelDataKanniThrhld() {
        return delDataKanniThrhld;
    }
    /**
     * <p>[概 要] 削除対象簡易しきい値一覧データを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDelData 削除対象データ
     */
    public void setDelDataKanniThrhld(OpeFstActSptListKanniThrhldListBO newDelData) {
        this.delDataKanniThrhld = newDelData;
    }
    /**
     * <p>[概 要] 削除対象対応分類条件一覧リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 削除対象リスト
     */
    public List getDelListTaioubunruiJoken() {
        return delListTaioubunruiJoken;
    }
    /**
     * <p>[概 要] 削除対象対応分類条件一覧リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDelList 削除対象リスト
     */
    public void setDelListTaioubunruiJoken(List newDelList) {
        this.delListTaioubunruiJoken = newDelList;
    }
    /**
     * <p>[概 要] 削除対象アラーム条件一覧リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 削除対象リスト
     */
    public List getDelListSysalmJoken() {
        return delListSysalmJoken;
    }
    /**
     * <p>[概 要] 削除対象アラーム条件一覧リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDelList 削除対象リスト
     */
    public void setDelListSysalmJoken(List newDelList) {
        this.delListSysalmJoken = newDelList;
    }
    /**
     * <p>[概 要] 削除対象簡易しきい値条件詳細一覧データを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 削除対象データ
     */
    public OpeFstActSptListKanniThrhldJokenListBO getDelDataKanniThrhldJoken() {
        return delDataKanniThrhldJoken;
    }
    /**
     * <p>[概 要] 削除対象簡易しきい値条件詳細一覧リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDelData 削除対象データ
     */
    public void setDelDataKanniThrhldJoken(OpeFstActSptListKanniThrhldJokenListBO newDelData) {
        this.delDataKanniThrhldJoken = newDelData;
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
        sb.append("selectOpcSbtCd = ");                    //
        sb.append(selectOpcSbtCd);                         // 選択OPC
        if (delDataTaioubunrui != null) {                 // 削除対象対応分類一覧データNULLチェック
            sb.append(delDataTaioubunrui.toString());      // 削除対象対応分類一覧データ
        }
        if (delDataSysalm != null) {                      // 削除対象アラーム一覧データNULLチェック
            sb.append(delDataSysalm.toString());           // 削除対象アラーム一覧データ
        }
        if (delDataKanniThrhld != null) {                 // 削除対象簡易しきい値一覧データNULLチェック
            sb.append(delDataKanniThrhld.toString());      // 削除対象簡易しきい値一覧データ
        }
        if (delDataKanniThrhldJoken != null) {            // 削除対象簡易しきい値条件詳細データNULLチェック
            sb.append(delDataKanniThrhldJoken.toString()); // 削除対象簡易しきい値条件詳細データ
        }
        return sb.toString();
    }
}

package jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] オペレータ初動サポート一覧の表示情報検索要求です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/21 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/21 鄭 宰奉 初版
 */
public class OpeFstActSptListSrchReqBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeFstActSptListSrchReqBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";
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
    private int[] reqSbt = null;
    /**
     * 選択OPCです。
     */
    private int selectOpcSbtCd = NullValueConstants.INT_NULL;
    /**
     * 検索対象ＩＤです。
     */
    private long srchId = NullValueConstants.LONG_NULL;
    /**
     * 個別監視フラグ（BC-DAO間で使用.CL未使用）
     */
    private int kansiFlg = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OpeFstActSptListSrchReqBO() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage コピー元のメッセージ
     */
    public OpeFstActSptListSrchReqBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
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
     * <p>[概 要] 個別監視フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 個別監視フラグ
     */
    public int getKansiFlg() {
        return kansiFlg;
    }
    /**
     * <p>[概 要] 個別監視フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKansiFlg 個別監視フラグ
     */
    public void setKansiFlg(int newKansiFlg) {
        this.kansiFlg = newKansiFlg;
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
        sb.append("selectOpcSbtCd = ");                    //
        sb.append(selectOpcSbtCd);                         // 選択OPC識別
        sb.append(", ");                                   //
        sb.append("srchId = ");                            //
        sb.append(srchId);                                 // 検索対象ID
        sb.append(", ");                                   //
        sb.append("kansiFlg = ");                          //
        sb.append(kansiFlg);                               // 個別監視フラグ（BC-DAO間で使用.CL未使用）
        return sb.toString();
    }
}

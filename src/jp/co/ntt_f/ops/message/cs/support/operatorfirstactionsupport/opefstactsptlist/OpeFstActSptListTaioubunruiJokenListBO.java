package jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.taiounoticeinfowiz.TaioubunruiSysalmSetJoEnBO;

/**
 * <p>[概 要] 対応分類条件一覧リストです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/21 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/21 鄭 宰奉 初版
 */
public class OpeFstActSptListTaioubunruiJokenListBO extends OpeFstActSptListTaioubunruiNoticeInfoJokenListBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeFstActSptListTaioubunruiJokenListBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";
    /**
     * 対応分類条件IDです。
     */
    private long taioubunruiJokenId = NullValueConstants.LONG_NULL;
    /**
     * 対応分類条件名称です。
     */
    private String taioubunruiJokenNm = null;
    /**
     * 対応分類CDです。
     */
    private int taioubunruiCd = NullValueConstants.INT_NULL;
    /**
     * 結果情報です。ウィザード設定条件のみ設定
     */
    private TaioubunruiSysalmSetJoEnBO resEnData = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OpeFstActSptListTaioubunruiJokenListBO() {
        super();
        resEnData = new TaioubunruiSysalmSetJoEnBO();
    }

    /**
     * <p>[概 要] 対応分類CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類CD
     */
    public int getTaioubunruiCd() {
        return taioubunruiCd;
    }
    /**
     * <p>[概 要] 対応分類CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiCd 対応分類CD
     */
    public void setTaioubunruiCd(int newTaioubunruiCd) {
        this.taioubunruiCd = newTaioubunruiCd;
    }
    /**
     * <p>[概 要] 対応分類条件IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類条件ID
     */
    public long getTaioubunruiJokenId() {
        return taioubunruiJokenId;
    }
    /**
     * <p>[概 要] 対応分類条件IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiJokenId 対応分類条件ID
     */
    public void setTaioubunruiJokenId(long newTaioubunruiJokenId) {
        this.taioubunruiJokenId = newTaioubunruiJokenId;
    }
    /**
     * <p>[概 要] 対応分類条件名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類条件名称
     */
    public String getTaioubunruiJokenNm() {
        return taioubunruiJokenNm;
    }
    /**
     * <p>[概 要] 対応分類条件名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiJokenNm 対応分類条件名称
     */
    public void setTaioubunruiJokenNm(String newTaioubunruiJokenNm) {
        this.taioubunruiJokenNm = newTaioubunruiJokenNm;
    }
    /**
     * <p>[概 要] 結果情報を返します。</p>
     * <p>[詳 細] 対応分類・アラームEnのBO</p>
     * <p>        ウィザード設定条件のみ設定</p>
     * <p>[備 考] 対応分類・アラームEnBO参照</p>
     * @return 結果情報
     */
    public TaioubunruiSysalmSetJoEnBO getResEnData() {
    return resEnData;
    }
    /**
     * <p>[概 要] 結果情報を設定します。</p>
     * <p>[詳 細] 対応分類・アラームEnのBO</p>
     * <p>        ウィザード設定条件のみ設定</p>
     * <p>[備 考] 対応分類・アラームEnBO参照</p>
     * @param newResEnData 結果情報
     */
    public void setResEnData(TaioubunruiSysalmSetJoEnBO newResEnData) {
        this.resEnData = newResEnData;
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
        sb.append("taioubunruiJokenId = ");                //
        sb.append(taioubunruiJokenId);                     // 対応分類条件ID
        sb.append(", ");                                   //
        sb.append("taioubunruiJokenNm = ");                //
        sb.append(taioubunruiJokenNm);                     // 対応分類条件名称
        sb.append(", ");                                   //
        sb.append("taioubunruiCd = ");                     //
        sb.append(taioubunruiCd);                          // 対応分類CD
        return sb.toString();
    }
}

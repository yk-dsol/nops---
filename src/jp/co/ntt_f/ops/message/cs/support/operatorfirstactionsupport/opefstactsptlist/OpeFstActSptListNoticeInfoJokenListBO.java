package jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.taiounoticeinfowiz.TaioubunruiSysalmSetJoEnBO;

/**
 * <p>[概 要] アラーム条件一覧リストBOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/21 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/21 尹 星晋 初版
 */
public class OpeFstActSptListNoticeInfoJokenListBO extends OpeFstActSptListTaioubunruiNoticeInfoJokenListBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeFstActSptListNoticeInfoJokenListBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";
    /**
     * アラーム設定条件IDです。
     */
    private long almSetJoId = NullValueConstants.LONG_NULL;
    /**
     * アラーム設定条件名称です。
     */
    private String almSetJoNm = null;
    /**
     * アラームIDです。
     */
    private long almId = NullValueConstants.LONG_NULL;
    /**
     * 対応分類名称です。
     */
    private String taioubunruiNmDisp = null;
    /**
     * 結果情報です。（ウィザード設定条件のみ設定）
     */
    private TaioubunruiSysalmSetJoEnBO resEnData = null;
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OpeFstActSptListNoticeInfoJokenListBO() {
        super();
        resEnData = new TaioubunruiSysalmSetJoEnBO();
    }

    /**
     * <p>[概 要] アラームIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラームID
     */
    public long getAlmId() {
        return almId;
    }
    /**
     * <p>[概 要] アラームIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlmId アラームID
     */
    public void setAlmId(long newAlmId) {
        this.almId = newAlmId;
    }
    /**
     * <p>[概 要] アラーム設定条件IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラーム設定条件ID
     */
    public long getAlmSetJoId() {
        return almSetJoId;
    }
    /**
     * <p>[概 要] アラーム設定条件IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlmSetJoId アラーム設定条件ID
     */
    public void setAlmSetJoId(long newAlmSetJoId) {
        this.almSetJoId = newAlmSetJoId;
    }
    /**
     * <p>[概 要] アラーム設定条件名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラーム設定条件名称
     */
    public String getAlmSetJoNm() {
        return almSetJoNm;
    }
    /**
     * <p>[概 要] アラーム設定条件名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlmSetJoNm アラーム設定条件名称
     */
    public void setAlmSetJoNm(String newAlmSetJoNm) {
        this.almSetJoNm = newAlmSetJoNm;
    }

    /**
     * <p>[概 要] 対応分類名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類名称
     */
    public String getTaioubunruiNmDisp() {
        return taioubunruiNmDisp;
    }
    /**
     * <p>[概 要] 対応分類名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiNmDisp 対応分類名称
     */
    public void setTaioubunruiNmDisp(String newTaioubunruiNmDisp) {
        this.taioubunruiNmDisp = newTaioubunruiNmDisp;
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
        sb.append(", ");                           //
        sb.append("almSetJoId = ");                //
        sb.append(almSetJoId);                     // アラーム設定条件ID
        sb.append(", ");                           //
        sb.append("almSetJoNm = ");                //
        sb.append(almSetJoNm);                     // アラーム設定条件名称
        sb.append(", ");                           //
        sb.append("almId = ");                     //
        sb.append(almId);                          // アラームID
        sb.append(", ");                           //
        sb.append("taioubunruiNmDisp = ");         //
        sb.append(taioubunruiNmDisp);              // 対応分類名称
        return sb.toString();
    }
}

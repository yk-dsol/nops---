package jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 対応分類一覧リストです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/21 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/21 鄭 宰奉 初版
 */
public class OpeFstActSptListTaioubunruiListBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeFstActSptListTaioubunruiListBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";
    /**
     * 対応分類CDです。
     */
    private int taioubunruiCd = NullValueConstants.INT_NULL;
    /**
     * 対応分類名称です。
     */
    private String taioubunruiNm = null;
    /**
     * 対応分類優先度です。
     */
    private int taioubunruiYusen = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OpeFstActSptListTaioubunruiListBO() {
        super();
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
     * <p>[概 要] 対応分類名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類名称
     */
    public String getTaioubunruiNm() {
        return taioubunruiNm;
    }
    /**
     * <p>[概 要] 対応分類名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiNm 対応分類名称
     */
    public void setTaioubunruiNm(String newTaioubunruiNm) {
        this.taioubunruiNm = newTaioubunruiNm;
    }
    /**
     * <p>[概 要] 対応分類優先度を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類優先度
     */
    public int getTaioubunruiYusen() {
        return taioubunruiYusen;
    }
    /**
     * <p>[概 要] 対応分類優先度を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiYusen 対応分類優先度
     */
    public void setTaioubunruiYusen(int newTaioubunruiYusen) {
        this.taioubunruiYusen = newTaioubunruiYusen;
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
        sb.append("taioubunruiCd = ");                     //
        sb.append(taioubunruiCd);                          // 対応分類CD
        sb.append(", ");                                   //
        sb.append("taioubunruiNm = ");                     //
        sb.append(taioubunruiNm);                          // 対応分類名称
        sb.append(", ");                                   //
        sb.append("taioubunruiYusen = ");                  //
        sb.append(taioubunruiYusen);                       // 対応分類優先度
        return sb.toString();
    }
}

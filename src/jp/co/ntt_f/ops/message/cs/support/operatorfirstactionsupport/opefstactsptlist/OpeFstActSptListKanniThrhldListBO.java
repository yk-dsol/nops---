package jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 簡易しきい値一覧リストです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/21 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/21 鄭 宰奉 初版
 */
public class OpeFstActSptListKanniThrhldListBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeFstActSptListKanniThrhldListBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";
    /**
     * 簡易しきい値管理IDです。
     */
    private long kanniShikiiId = NullValueConstants.LONG_NULL;
    /**
     * 簡易しきい値名称です。
     */
    private String kanniShikiiNm = null;
    /**
     * ビル名称です。
     */
    private String billNmDisp = null;
    /**
     * 監視装置名称です。
     */
    private String sotNmDisp = null;
    /**
     * 簡易しきい値指定区分です。
     */
    private int kanniKubun = NullValueConstants.INT_NULL;
    /**
     * 計測内容上限です。
     */
    private String keisokuUpDisp = null;
    /**
     * 計測内容下限です。
     */
    private String keisokuDownDisp = null;
    /**
     * 簡易しきい値ステータスです。
     */
    private int kanniStsCd = NullValueConstants.INT_NULL;
    /**
     * 簡易しきい値ステータス（表示用）です。
     */
    private String kanniStsCdDisp = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OpeFstActSptListKanniThrhldListBO() {
        super();
    }

    /**
     * <p>[概 要] ビル名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル名称
     */
    public String getBillNmDisp() {
        return billNmDisp;
    }
    /**
     * <p>[概 要] ビル名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillNmDisp ビル名称
     */
    public void setBillNmDisp(String newBillNmDisp) {
        this.billNmDisp = newBillNmDisp;
    }
    /**
     * <p>[概 要] 簡易しきい値指定区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易しきい値指定区分
     */
    public int getKanniKubun() {
        return kanniKubun;
    }
    /**
     * <p>[概 要] 簡易しきい値指定区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKanniKubun 簡易しきい値指定区分
     */
    public void setKanniKubun(int newKanniKubun) {
        this.kanniKubun = newKanniKubun;
    }
    /**
     * <p>[概 要] 簡易しきい値管理IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易しきい値管理ID
     */
    public long getKanniShikiiId() {
        return kanniShikiiId;
    }
    /**
     * <p>[概 要] 簡易しきい値管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKanniShikiiId 簡易しきい値管理ID
     */
    public void setKanniShikiiId(long newKanniShikiiId) {
        this.kanniShikiiId = newKanniShikiiId;
    }
    /**
     * <p>[概 要] 簡易しきい値名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易しきい値名称
     */
    public String getKanniShikiiNm() {
        return kanniShikiiNm;
    }
    /**
     * <p>[概 要] 簡易しきい値名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKanniShikiiNm 簡易しきい値名称
     */
    public void setKanniShikiiNm(String newKanniShikiiNm) {
        this.kanniShikiiNm = newKanniShikiiNm;
    }
    /**
     * <p>[概 要] 簡易しきい値ステータス()を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易しきい値ステータス()
     */
    public int getKanniStsCd() {
        return kanniStsCd;
    }
    /**
     * <p>[概 要] 簡易しきい値ステータス()を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKanniStsCd 簡易しきい値ステータス()
     */
    public void setKanniStsCd(int newKanniStsCd) {
        this.kanniStsCd = newKanniStsCd;
    }
    /**
     * <p>[概 要] 簡易しきい値ステータス（表示用）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易しきい値ステータス
     */
    public String getKanniStsCdDisp() {
        return kanniStsCdDisp;
    }
    /**
     * <p>[概 要] 簡易しきい値ステータス（表示用）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKanniStsCdDisp 簡易しきい値ステータス
     */
    public void setKanniStsCdDisp(String newKanniStsCdDisp) {
        this.kanniStsCdDisp = newKanniStsCdDisp;
    }
    /**
     * <p>[概 要] 計測内容下限を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測内容下限
     */
    public String getKeisokuDownDisp() {
        return keisokuDownDisp;
    }
    /**
     * <p>[概 要] 計測内容下限を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuDownDisp 計測内容下限
     */
    public void setKeisokuDownDisp(String newKeisokuDownDisp) {
        this.keisokuDownDisp = newKeisokuDownDisp;
    }
    /**
     * <p>[概 要] 計測内容上限を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測内容上限
     */
    public String getKeisokuUpDisp() {
        return keisokuUpDisp;
    }
    /**
     * <p>[概 要] 計測内容上限を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuUpDisp 計測内容上限
     */
    public void setKeisokuUpDisp(String newKeisokuUpDisp) {
        this.keisokuUpDisp = newKeisokuUpDisp;
    }
    /**
     * <p>[概 要] 監視装置名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置名称
     */
    public String getSotNmDisp() {
        return sotNmDisp;
    }
    /**
     * <p>[概 要] 監視装置名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotNmDisp 監視装置名称
     */
    public void setSotNmDisp(String newSotNmDisp) {
        this.sotNmDisp = newSotNmDisp;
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
        sb.append("kanniShikiiId = ");                     //
        sb.append(kanniShikiiId);                          // 簡易しきい値管理ID
        sb.append(", ");                                   //
        sb.append("kanniShikiiNm = ");                     //
        sb.append(kanniShikiiNm);                          // 簡易しきい値名称
        sb.append(", ");                                   //
        sb.append("billNmDisp = ");                        //
        sb.append(billNmDisp);                             // ビル名称
        sb.append(", ");                                   //
        sb.append("sotNmDisp = ");                         //
        sb.append(sotNmDisp);                              // 監視装置名称
        sb.append(", ");                                   //
        sb.append("kanniKubun = ");                        //
        sb.append(kanniKubun);                             // 簡易しきい値指定区分
        sb.append(", ");                                   //
        sb.append("keisokuUpDisp = ");                     //
        sb.append(keisokuUpDisp);                          // 計測内容上限
        sb.append(", ");                                   //
        sb.append("keisokuDownDisp = ");                   //
        sb.append(keisokuDownDisp);                        // 計測内容下限
        sb.append(", ");                                   //
        sb.append("kanniStsCd = ");                        //
        sb.append(kanniStsCd);                             // 簡易しきい値ステータス
        sb.append(", ");                                   //
        sb.append("kanniStsCdDisp = ");                    //
        sb.append(kanniStsCdDisp);                         // 簡易しきい値ステータス（表示用）
        return sb.toString();
    }
}

package jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 簡易しきい値条件詳細リストBOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/21 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/21 尹 星晋 初版
 */
public class OpeFstActSptListKanniThrhldJokenListBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeFstActSptListKanniThrhldJokenListBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";
    /**
     * 簡易しきい値管理ＩＤです。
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
     * 連絡先です。
     */
    private String renrakuNm = null;
    /**
     * 通知内容です。
     */
    private String tuchiNm = null;
    /**
     * 終了予定日付です。
     */
    private String endYtiTimeDisp = null;
    /**
     * 有効無効判定結果です。(true:有効 false:無効)
     */
    private boolean setJoYukoFlg = false;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OpeFstActSptListKanniThrhldJokenListBO() {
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
     * @param newKanniKubun ア簡易しきい値指定区分
     */
    public void setKanniKubun(int newKanniKubun) {
        this.kanniKubun = newKanniKubun;
    }
    /**
     * <p>[概 要] 簡易しきい値管理ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易しきい値管理ＩＤ
     */
    public long getKanniShikiiId() {
        return kanniShikiiId;
    }
    /**
     * <p>[概 要] 簡易しきい値管理ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKanniShikiiId 簡易しきい値管理ＩＤ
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
        kanniShikiiNm = newKanniShikiiNm;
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
        keisokuDownDisp = newKeisokuDownDisp;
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
     * <p>[概 要] 連絡先を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡先
     */
    public String getRenrakuNm() {
        return renrakuNm;
    }
    /**
     * <p>[概 要] 連絡先を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenrakuNm 連絡先
     */
    public void setRenrakuNm(String newRenrakuNm) {
        this.renrakuNm = newRenrakuNm;
    }
    /**
     * <p>[概 要] 有効無効判定結果を返します。</p>
     * <p>[詳 細] (true:有効 false:無効)</p>
     * <p>[備 考] 特にありません。</p>
     * @return 有効無効判定結果
     */
    public boolean getSetJoYukoFlg() {
        return setJoYukoFlg;
    }
    /**
     * <p>[概 要] 有効無効判定結果を設定します。</p>
     * <p>[詳 細] (true:有効 false:無効)</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetJoYukoFlg 有効無効判定結果
     */
    public void setSetJoYukoFlg(boolean newSetJoYukoFlg) {
        this.setJoYukoFlg = newSetJoYukoFlg;
    }
    /**
     * <p>[概 要] 終了予定日付を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 終了予定日付
     */
    public String getEndYtiTimeDisp() {
        return endYtiTimeDisp;
    }
    /**
     * <p>[概 要] 終了予定日付を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEndYtiTimeDisp 終了予定日付
     */
    public void setEndYtiTimeDisp(String newEndYtiTimeDisp) {
        this.endYtiTimeDisp = newEndYtiTimeDisp;
    }
    /**
     * <p>[概 要] 通知内容を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知内容
     */
    public String getTuchiNm() {
        return tuchiNm;
    }
    /**
     * <p>[概 要] 通知内容を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTuchiNm 通知内容
     */
    public void setTuchiNm(String newTuchiNm) {
        this.tuchiNm = newTuchiNm;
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
        sb.append("renrakuNm = ");                         //
        sb.append(renrakuNm);                              // 連絡先
        sb.append(", ");                                   //
        sb.append("tuchiNm = ");                           //
        sb.append(tuchiNm);                                // 通知内容
        sb.append(", ");                                   //
        sb.append("endYtiTimeDisp = ");                    //
        sb.append(endYtiTimeDisp);                         // 終了予定日付
        sb.append(", ");                                   //
        sb.append("setJoYukoFlg = ");                      //
        sb.append(setJoYukoFlg);                           // 有効無効判定結果
        return sb.toString();
    }
}

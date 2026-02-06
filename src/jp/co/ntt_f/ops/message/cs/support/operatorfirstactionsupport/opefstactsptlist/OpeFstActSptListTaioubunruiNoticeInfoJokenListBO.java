package jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist;

import java.util.List;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 対応分類・アラーム条件一覧リストです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/21 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/21 鄭 宰奉 初版
 */
public class OpeFstActSptListTaioubunruiNoticeInfoJokenListBO implements IBusinessObject {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeFstActSptListTaioubunruiNoticeInfoJokenListBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";
    /**
     * 設備資産管理会社名称です。
     */
    private String sisnkaiSotNmDisp = null;
    /**
     * ビル資産管理会社名称です。
     */
    private String sisnkaiBillNmDisp = null;
    /**
     * 設備群名称です。
     */
    private String sotignNmDisp = null;
    /**
     * 設備種別群です。
     */
    private String sotisbtNmDisp = null;
    /**
     * ビル名称です。
     */
    private String billNmDisp = null;
    /**
     * 監視装置名称です。
     */
    private String sotNmDisp = null;
    /**
     * アラーム警報リストです。
     */
    private List keihouList = null;
    /**
     * 有効無効判定結果です。(true:有効 false:無効)
     */
    private boolean setJoYukoFlg = false;
    /**
     * 削除結果フラグです。(true:削除 false:削除なし)
     */
    private boolean delFlg = false;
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
     * <p>[概 要] ビル資産管理会社名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル資産管理会社名称
     */
    public String getSisnkaiBillNmDisp() {
        return sisnkaiBillNmDisp;
    }
    /**
     * <p>[概 要] ビル資産管理会社名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiBillNmDisp ビル資産管理会社名称
     */
    public void setSisnkaiBillNmDisp(String newSisnkaiBillNmDisp) {
        sisnkaiBillNmDisp = newSisnkaiBillNmDisp;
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
     * <p>[概 要] アラーム警報リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラーム警報リスト
     */
    public List getKeihouList() {
        return keihouList;
    }
    /**
     * <p>[概 要] アラーム警報リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouList アラーム警報リスト
     */
    public void setKeihouList(List newKeihouList) {
        this.keihouList = newKeihouList;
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
     * <p>[概 要] 削除結果フラグを返します。</p>
     * <p>[詳 細] (true:削除 false:削除なし)</p>
     * <p>[備 考] 特にありません。</p>
     * @return 削除結果フラグ
     */
    public boolean getDelFlg() {
        return delFlg;
    }
    /**
     * <p>[概 要] 削除結果フラグを設定します。</p>
     * <p>[詳 細] (true:削除 false:削除なし)</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDelFlg 削除結果フラグ
     */
    public void setDelFlg(boolean newDelFlg) {
        this.delFlg = newDelFlg;
    }
    /**
     * <p>[概 要] 設備種別群を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備種別群
     */
    public String getSotisbtNmDisp() {
        return sotisbtNmDisp;
    }
    /**
     * <p>[概 要] 設備種別群を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotisbtNmDisp 設備種別群
     */
    public void setSotisbtNmDisp(String newSotisbtNmDisp) {
        this.sotisbtNmDisp = newSotisbtNmDisp;
    }
    /**
     * <p>[概 要] 設備群名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備群名称
     */
    public String getSotignNmDisp() {
        return sotignNmDisp;
    }
    /**
     * <p>[概 要] 設備群名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotignNmDisp 設備群名称
     */
    public void setSotignNmDisp(String newSotignNmDisp) {
        this.sotignNmDisp = newSotignNmDisp;
    }
    /**
     * <p>[概 要] 設備資産管理会社名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備資産管理会社名称
     */
    public String getSisnkaiSotNmDisp() {
        return sisnkaiSotNmDisp;
    }
    /**
     * <p>[概 要] 設備資産管理会社名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiSotNmDisp 設備資産管理会社名称
     */
    public void setSisnkaiSotNmDisp(String newSisnkaiSotNmDisp) {
        this.sisnkaiSotNmDisp = newSisnkaiSotNmDisp;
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
        sb.append("sisnkaiSotNmDisp = ");                  //
        sb.append(sisnkaiSotNmDisp);                       // 設備資産管理会社名称
        sb.append(", ");                                   //
        sb.append("sisnkaiBillNmDisp = ");                 //
        sb.append(sisnkaiBillNmDisp);                      // ビル資産管理会社名称
        sb.append(", ");                                   //
        sb.append("sotignNmDisp = ");                      //
        sb.append(sotignNmDisp);                           // 設備群名称
        sb.append(", ");                                   //
        sb.append("sotisbtNmDisp = ");                     //
        sb.append(sotisbtNmDisp);                          // 設備種別群
        sb.append(", ");                                   //
        sb.append("billNmDisp = ");                        //
        sb.append(billNmDisp);                             // ビル名称
        sb.append(", ");                                   //
        sb.append("sotNmDisp = ");                         //
        sb.append(sotNmDisp);                              // 監視装置名称
        return sb.toString();
    }
}

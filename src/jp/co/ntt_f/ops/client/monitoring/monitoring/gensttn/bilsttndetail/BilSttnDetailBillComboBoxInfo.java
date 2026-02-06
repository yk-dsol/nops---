package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttndetail;

import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.client.monitoring.common.constants.BlRankCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.PaddingCharConstants;

/**
 * <p>[概 要] ビル状況詳細画面で使用するコンボボックス情報を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履歴] 2006/12/25 v2_2-04　新規</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/12/25 田中久夫　初版
 */


public  class BilSttnDetailBillComboBoxInfo {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BilSttnDetailBillComboBoxInfo.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";


    /**
     * 東西ＯＰＣ識別ＣＤです。
     */
    private int eandwOpcDistingCd = NullValueConstants.INT_NULL;

    /**
     * ブロック支店ＣＤです。
     */
    private int blockBranchCd = NullValueConstants.INT_NULL;

    /**
     * 県域支店ＣＤです。
     */
    private int kenikiBranchCd = NullValueConstants.INT_NULL;

    /**
     * サービスセンタＣＤです。
     */
    private int scCd = NullValueConstants.INT_NULL;

    /**
     * ビルＩＤです。
     */
    private String bilId = "";

    /**
     * ビルコンボボックスに表示用ビル名称です。
     */
    private String billComBoxNm = "";

    /**
     * ビル名称です。
     */
    private String billNm = "";

   /**
    * <p>[概 要] 東西ＯＰＣ識別ＣＤを設定します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @param newEandwOpcDistingCd 東西ＯＰＣ識別ＣＤ
    */
   public void setEandwOpcDistingCd(int newEandwOpcDistingCd) {

       this.eandwOpcDistingCd = newEandwOpcDistingCd;
   }

   /**
    * <p>[概 要] ブロック支店ＣＤを設定します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @param newBlockBranchCd ブロック支店ＣＤ
    */
   public void setBlockBranchCd(int newBlockBranchCd) {

       this.blockBranchCd = newBlockBranchCd;
   }

   /**
    * <p>[概 要] 県域支店ＣＤを設定します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @param newKenikiBranchCd　県域支店ＣＤ
    */
   public void setKenikiBranchCd(int newKenikiBranchCd) {

       this.kenikiBranchCd = newKenikiBranchCd;
   }

   /**
    * <p>[概 要] サービスセンタＣＤを設定します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @param newScCd サービスセンタＣＤ
    */
   public void setScCd(int newScCd) {

       this.scCd = newScCd;
   }

   /**
    * <p>[概 要] ビルIDを設定します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @param newBilId ビルID
    */
   public void setBillId(String newBilId) {

       this.bilId = newBilId;
   }


   /**
    * <p>[概 要] ビルIDを取得します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @return bilId ビルID
    */
   public String getBillId() {
        return this.bilId;
   }

   /**
    * <p>[概 要] ビルコンボボックスのビル名称を設定します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @param newBillComBoxNm ビルコンボボックスのビル名称
    */
   public void setBillComBoxNm(String newBillComBoxNm) {

       this.billComBoxNm = newBillComBoxNm;

   }


   /**
    * <p>[概 要] ビルコンボボックス用のビル名称を取得します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @return billComBoxNm ビルコンボボックス用のビル名称
    */
   public String getBillComBoxNm() {
        return this.billComBoxNm;
   }

   /**
    * <p>[概 要] ビルコンボボックスのビル名称（ビルランクを除く）を設定します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @param newBillComBoxNmNoRk ビルコンボボックスのビル名称（ビルランクを除く）
    */
   public void setBillComBoxNmNoRk(String newBillComBoxNmNoRk) {

       this.billNm = newBillComBoxNmNoRk;

   }


   /**
    * <p>[概 要] ビルコンボボックス用のビル名称（ビルランクを除く）を取得します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @return billComBoxNmNoRk ビルコンボボックス用のビル名称（ビルランクを除く）
    */
   public String getBillComBoxNmNoRk() {
        return this.billNm;
   }

   /**
    * <p>[概 要] コードを返します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @return コード
    */
   public String getCode() {
       return bilId;
   }


   /**
    * <p>[概 要] 表示文字列を返します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @return 表示文字列
    */
   public String toString() {
       return billComBoxNm;
   }

}

package jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.supportalarmanalyze;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ビル停電管理ビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/12/27 v2_2-23 対応。
 *            2007/02/05 v2_2-18 対応。</p>
 * <p>Copyright(c) 2006,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 寺下 真理子 初版
 * @author 寺下 真理子 v2_2-18 対応
 */
public class BilPowerfailManageBO implements IBusinessObject {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BilPowerfailManageBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ビルＩＤです。
     */
    private String billId = null;

    //v2_2-18 削除開始
    ///**
    // * 警報ＩＤです。
    // */
    //private long keihoId = NullValueConstants.INT_NULL;
    
    ///**
    // * 検索結果です。
    // */
    //private String kensakukeka = null;
    //v2_2-18 削除終了
    
    //v2_2-18 追加開始
    /**
     * 初回発生警報IDです。
     */
    private long syoTkeihoHatId = NullValueConstants.LONG_NULL;;
    //v2_2-18 追加終了

    /**
     * <p>[概 要] ビルＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルＩＤ
     */
    public String getBillId() {
        return billId;
    }

    /**
     * <p>[概 要] ビルＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルＩＤ
     */
    public void setBillId(String newBillId) {
        billId = newBillId;
    }

    //v2_2-18 削除開始
    ///**
    // * <p>[概 要] 警報ＩＤを取得します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @return 警報ＩＤ
    // */
    //public long getKeihoId() {
    //    return keihoId;
    //}

    ///**
    // * <p>[概 要] 警報ＩＤを設定します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param newKeihoId 警報ＩＤ
    // */
    //public void setKeihoId(long newKeihoId) {
    //    keihoId = newKeihoId;
    //}

    ///**
    // * <p>[概 要] 検索結果を取得します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @return 検索結果
    // */
    //public String getKensakukeka() {
    //    return kensakukeka;
    //}

    ///**
    // * <p>[概 要] 検索結果を設定します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param newKensakukeka 検索結果
    // */
    //public void setKensakukeka(String newKensakukeka) {
    //    this.kensakukeka = newKensakukeka;
    //}
    //v2_2-18 削除終了
    
    //v2_2-18 追加開始
    /**
     * <p>[概 要] 初回発生警報IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 検索結果
     */
    public long getSyoTkeihoHatId() {
        return syoTkeihoHatId;
    }

    /**
     * <p>[概 要] 初回発生警報IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSyoTkeihoHatId 初回発生警報ID
     */
    public void setSyoTkeihoHatId(long newSyoTkeihoHatId) {
        this.syoTkeihoHatId = newSyoTkeihoHatId;
    }
    //v2_2-18 追加終了
}

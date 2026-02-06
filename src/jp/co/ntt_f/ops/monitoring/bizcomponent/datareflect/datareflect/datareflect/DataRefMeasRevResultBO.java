package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.datareflect;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 計測値更新対象のSelect結果を格納するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/12/20 v2_2-28新規</p>
 * <p>[履 歴] 2007/03/02 CW22-0074SI バグ修正</p>
 * <p>[履 歴] 2012/09/28 CWII-1655 SIバグ修正</p>
 * <p>Copyright(c) 2006, 2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 増子 涼介 v2_2-28初版
 * @author 増子 涼介 CW22-0074SI バグ修正
 * @author 2012/09/28 水野 陽一 CWII-1655 SIバグ修正
 */

public final class DataRefMeasRevResultBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    static final String rcsid = "$Id: DataRefMeasRevResultBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * コンテキストから受信電文を取得するKEYです。
     */
    public static final String DATAREFMEASREVRESULT_MESSAGE_KEY = "DATAREFMEASREVRESULT_MESSAGE_KEY";

    /**
     * 警報計測値履歴ＩＤです。
     */
    // CWII-1655 SI 修正行
    // private int keisokuRid = NullValueConstants.INT_NULL;
    private long keisokuRid = NullValueConstants.LONG_NULL;

    /**
     * 警報識別詳細ＣＤです。
     */
    private int keihoSistCd = NullValueConstants.INT_NULL;

    /**
     * 計測内容ＣＤです。
     */
    private int keisokuCd = NullValueConstants.INT_NULL;

    /**
     * 監視装置ＩＤです。
     */
    private String sotiId = null;

    //CW22-0074SI追加開始
    /**
     * ビルＩＤです。
     */
    private String billId = null;
    //CW22-0074SI追加終了

    /**
     * <p>[概 要] 警報計測値履歴ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報計測履歴ＩＤ
     */
    // CWII-1655 SI 修正行
    // public int getKeisokuRid() {
    public long getKeisokuRid() {
        return keisokuRid;
    }

    /**
     * <p>[概 要] 警報計測値履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuRid 警報計測履歴ＩＤ
     */
    // CWII-1655 SI 修正行
    // public void setKeisokuRid(int newKeisokuRid) {
    public void setKeisokuRid(long newKeisokuRid) {
        keisokuRid = newKeisokuRid;
    }

    /**
     * <p>[概 要] 警報識別詳細ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報識別詳細ＣＤ
     */
    public int getKeihoSistCd() {
        return keihoSistCd;
    }

    /**
     * <p>[概 要] 警報識別詳細ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSistCd 警報識別詳細ＣＤ
     */
    public void setKeihoSistCd(int newKeihoSistCd) {
        keihoSistCd = newKeihoSistCd;
    }

    /**
     * <p>[概 要] 計測内容ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測内容ＣＤ
     */
    public int getKeisokuCd() {
        return keisokuCd;
    }

    /**
     * <p>[概 要] 計測内容ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuCd 計測内容ＣＤ
     */
    public void setKeisokuCd(int newKeisokuCd) {
        keisokuCd = newKeisokuCd;
    }

    /**
     * <p>[概 要] 監視装置ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return sotiId 監視装置ＩＤ
     */
    public String getSotiId() {
        return sotiId;
    }

    /**
     * <p>[概 要] 監視装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ＩＤ
     */
    public void setSotiId(String newSotiId) {
        sotiId = newSotiId;
    }

    //CW22-0074SI追加開始
    /**
     * <p>[概 要] ビルＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return billId ビルＩＤ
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
    //CW22-0074SI追加終了

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();

        sb.append("DataRefMeasRevResultBO = [");
        sb.append("A_KEISOKU_RID = ");
        sb.append(keisokuRid);
        sb.append(", A_KEIHO_SIST_CD = ");
        sb.append(keihoSistCd);
        sb.append(", A_KEISOKU_CD = ");
        sb.append(keisokuCd);
        sb.append(", A_SOTI_ID = ");
        sb.append(sotiId);
        //CW22-0074SI追加開始
        sb.append(", A_BILL_ID = ");
        sb.append(billId);
        //CW22-0074SI追加終了
        sb.append("]");

        return sb.toString();
    }
}

/*
 * $Log: DataRefMeasRevResultBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 * Revision 1.3  2007/03/04 06:39:05  r-masuko
 * SI修正(CW22-0074SI)
 *
 * Revision 1.2  2007/01/22 06:57:33  r-masuko
 * CD Complete
 *
 */
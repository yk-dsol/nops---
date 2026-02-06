package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.datareflect;

import java.math.BigDecimal;
import java.util.Date;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 最新のしきい値設定値を更新する条件を格納するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/12/20 v2_2-28新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 増子 涼介 v2_2-28初版
 */

final class DataRefMeasRevUpdateBO implements IBusinessObject {
    /**
     * 履歴情報格納変数です。
     */
    static final String rcsid = "$Id: DataRefMeasRevUpdateBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * コンテキストから受信電文を取得するKEYです。
     */
    public static final String DATAREFMEASREVUPDATE_MESSAGE_KEY = "DATAREFMEASREVUPDATE_MESSAGE_KEY";

    /**
     * しきい値設定値です。
     */
    private BigDecimal sikiValue = new BigDecimal(NullValueConstants.LONG_NULL);

    /**
     * 設定値状態識別ＣＤです。
     */
    private int setteiJyotaisbtCd = NullValueConstants.INT_NULL;

    /**
     * レコード更新日時です。
     */
    private Date recTimestamp;

    /**
     * レコード更新者です。
     */
    private String recUpdateId;

    /**
     * 警報計測値履歴ＩＤです。
     */
    private long keisokuRid = NullValueConstants.LONG_NULL;

    /**
     * しきい値対象フラグです。
     */
    private int taishoFlg = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] しきい値設定値を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return しきい値設定値
     */
    public BigDecimal getSikiValue() {
        return sikiValue;
    }

    /**
     * <p>[概 要] しきい値設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSikiValue しきい値設定値
     */
    public void setSikiValue(BigDecimal newSikiValue) {
        sikiValue = newSikiValue;
    }

    /**
     * <p>[概 要] 設定値状態識別ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定値状態識別ＣＤ
     */
    public int getSetteiJyotaisbtCd() {
        return setteiJyotaisbtCd;
    }

    /**
     * <p>[概 要] 設定値状態識別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetteiJyotaisbtCd 設定値状態識別ＣＤ
     */
    public void setSetteiJyotaisbtCd(int newSetteiJyotaisbtCd) {
        setteiJyotaisbtCd = newSetteiJyotaisbtCd;
    }

    /**
     * <p>[概 要] レコード更新日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return レコード更新日時
     */
    public Date getRecTimestamp() {
        return recTimestamp;
    }

    /**
     * <p>[概 要] レコード更新日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRecTimestamp レコード更新日時
     */
    public void setRecTimestamp(Date newRecTimestamp) {
        recTimestamp = newRecTimestamp;
    }
    
    /**
     * <p>[概 要] レコード更新者を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定値状態識別ＣＤ
     */
    public String getRecUpdateId() {
        return recUpdateId;
    }

    /**
     * <p>[概 要] レコード更新者を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRecUpdateId 設定値状態識別ＣＤ
     */
    public void setRecUpdateId(String newRecUpdateId) {
        recUpdateId = newRecUpdateId;
    }

    /**
     * <p>[概 要] 警報計測値履歴ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報計測値履歴ＩＤ
     */
    public long getKeisokuRid() {
        return keisokuRid;
    }

    /**
     * <p>[概 要] 警報計測値履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuRid 警報計測値履歴ＩＤ
     */
    public void setKeisokuRid(long newKeisokuRid) {
        keisokuRid = newKeisokuRid;
    }

    /**
     * <p>[概 要] しきい値対象フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return しきい値対象フラグ
     */
    public int getTaishoFlg() {
        return taishoFlg;
    }

    /**
     * <p>[概 要] しきい値対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaishoFlg しきい値対象フラグ
     */
    public void setTaishoFlg(int newTaishoFlg) {
        taishoFlg = newTaishoFlg;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();

        sb.append("DataRefMeasRevUpdateBO = [");
        sb.append("A_SIKI_VALUE = ");                  //しきい値設定値
        sb.append(sikiValue);
        sb.append(", A_SETTEI_JYOTAISBT_CD = ");       //設定値状態識別ＣＤ
        sb.append(setteiJyotaisbtCd);
        sb.append(", A_REC_TIMESTAMP = ");             //レコード更新日時
        sb.append(recTimestamp);
        sb.append(", A_REC_UPDATE_ID = ");             //レコード更新者
        sb.append(recUpdateId);
        sb.append(", A_KEISOKU_RID = ");               //警報計測値履歴ＩＤ
        sb.append(keisokuRid);
        sb.append(", taishoFlg = ");                   //しきい値対象フラグ
        sb.append(taishoFlg);
        sb.append("]");

        return sb.toString();
    }
}
/*
 * $Log: DataRefMeasRevUpdateBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 * Revision 1.2  2007/01/22 06:57:33  r-masuko
 * CD Complete
 *
 */
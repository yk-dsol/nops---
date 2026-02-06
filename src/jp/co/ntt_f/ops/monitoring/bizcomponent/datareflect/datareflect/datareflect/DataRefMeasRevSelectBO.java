package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.datareflect;

import java.sql.Timestamp;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 最新のしきい値設定値を検索する条件を格納するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/12/20 v2_2-28新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 増子 涼介 v2_2-28初版
 */

final class DataRefMeasRevSelectBO implements IBusinessObject {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DataRefMeasRevSelectBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * コンテキストから受信電文を取得するKEYです。
     */
    public static final String DATAREFMEASREVSELECT_MESSAGE_KEY = "DATAREFMEASREVSELECT_MESSAGE_KEY";

    /**
     * 情報転送装置ＩＤです。
     */
    private String xferId;

    /**
     * データ作成要求日時です。
     */
    private Timestamp dataSaDt;

    /**
     * <p>[概 要] 情報転送装置ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置ＩＤ
     */
    public String getXferId() {
        return xferId;
    }

    /**
     * <p>[概 要] 情報転送装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newXferId 情報転送装置ＩＤ
     */
    public void setXferId(String newXferId) {
        xferId = newXferId;
    }

    /**
     * <p>[概 要] データ作成要求日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データ作成要求日時
     */
    public Timestamp getDataSaDt() {
        return dataSaDt;
    }

    /**
     * <p>[概 要] データ作成要求日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDataSaDt データ作成要求日時
     */
    public void setDataSaDt(Timestamp newDataSaDt) {
        dataSaDt = newDataSaDt;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();

            sb.append("DataRefMeasRevSelectBO = [");
            sb.append("A_XFER_ID = ");                     //情報転送装置ＩＤ
            sb.append(xferId);
            sb.append(", A_DATA_SA_DT = ");                  //データ作成要求日時
            sb.append(dataSaDt);
            sb.append("]");

        return sb.toString();
    }
}
/*
 * $Log: DataRefMeasRevSelectBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 * Revision 1.2  2007/01/22 06:57:33  r-masuko
 * CD Complete
 *
 */
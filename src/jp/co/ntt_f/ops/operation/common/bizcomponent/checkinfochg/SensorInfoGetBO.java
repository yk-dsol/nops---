package jp.co.ntt_f.ops.operation.common.bizcomponent.checkinfochg;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] センサー情報格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/3/31 CWK2-0063 SI4 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 * @author 2006/3/31 藤本 薫 CWK2-0063 SI4 バグ修正
 */
final class SensorInfoGetBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SensorInfoGetBO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * センサーチャネル番号です。
     */
    private int sensorChNo = NullValueConstants.INT_NULL;

    /**
     * 計測ポイント名称です。
     */
    private String pointNm;

    // CWK2-0063 SI4 削除開始
    // /**
    //  * 監視装置名称(共有）です。
    //  */
    // private String sotNm1;

    // /**
    //  * 監視装置名称(個別）です。
    //  */
    // private String sotNm2;

    // /**
    //  * 号器です。
    //  */
    // private int goki = NullValueConstants.INT_NULL;
    // CWK2-0063 SI4 削除終了

    /**
     * <p>[概 要] 監視装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ID
     */
    public String getSotiId() {
        return sotiId;
    }

    /**
     * <p>[概 要] 監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ID
     */
    public void setSotiId(String newSotiId) {
        sotiId = newSotiId;
    }

    /**
     * <p>[概 要] センサーチャネル番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return センサーチャネル番号
     */
    public int getSensorChNo() {
        return sensorChNo;
    }

    /**
     * <p>[概 要] センサーチャネル番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSensorChNo センサーチャネル番号
     */
    public void setSensorChNo(int newSensorChNo) {
        sensorChNo  = newSensorChNo;
    }

    /**
     * <p>[概 要] 計測ポイント名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測ポイント名称
     */
    public String getPointNm() {
        return pointNm;
    }

    /**
     * <p>[概 要] 計測ポイント名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPointNm 計測ポイント名称
     */
    public void setPointNm(String newPointNm) {
        pointNm = newPointNm;
    }

    /**
     * <p>[概 要] 監視装置名称(共有）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0063 SI4対応により削除。</p>
     * @return 監視装置名称(共有）
     */
    // public String getSotNm1() {
    //     return sotNm1;
    // }

    /**
     * <p>[概 要] 監視装置名称(共有）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0063 SI4対応により削除。</p>
     * @param newSotNm1 監視装置名称(共有）
     */
    // public void setSotNm1(String newSotNm1) {
    //     sotNm1 = newSotNm1;
    // }

    /**
     * <p>[概 要] 監視装置名称(個別）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0063 SI4対応により削除。</p>
     * @return 監視装置名称(個別）
     */
    // public String getSotNm2() {
    //     return sotNm2;
    // }

    /**
     * <p>[概 要] 監視装置名称(個別）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0063 SI4対応により削除。</p>
     * @param newSotNm2 監視装置名称(個別）
     */
    // public void setSotNm2(String newSotNm2) {
    //     sotNm2 = newSotNm2;
    // }

    /**
     * <p>[概 要] 号器を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0063 SI4対応により削除。</p>
     * @return 号器
     */
    // public int getGoki() {
    //     return goki;
    // }

    /**
     * <p>[概 要] 号器を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0063 SI4対応により削除。</p>
     * @param newGoki 号器
     */
    // public void setGoki(int newGoki) {
    //     goki = newGoki;
    // }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("sotiId = ");
        sb.append(sotiId);
        sb.append(", sensorChNo = ");
        sb.append(sensorChNo);
        sb.append(", pointNm = ");
        sb.append(pointNm);
        // CWK2-0063 SI4 削除開始
        // sb.append(", sotNm1 = ");
        // sb.append(sotNm1);
        // sb.append(", sotNm2 = ");
        // sb.append(sotNm2);
        // sb.append(", goki = ");
        // sb.append(goki);
        // CWK2-0063 SI4 削除終了

        return sb.toString();
    }
}

/*
 * $Log: SensorInfoGetBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */

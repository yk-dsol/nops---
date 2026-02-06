package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.sparetermchangerequest;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 予備端末切替要求機能への入力データ格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 戸谷 孝太郎
 * @see IBusinessObject
 */
public final class SpareTermChangeRequestBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SpareTermChangeRequestBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 当オブジェクトを取得するキーです。
     */
    public static final String SPARE_TERM_CHANGE_KEY = "SPARE_TERM_CHANGE_KEY";

    /**
     * 予備端末切替を行う端末の端末管理IDです。
     */
    private String spareChangeTermId;

    /**
     * 予備端末切替を行う端末の端末名称です。
     */
    private String spareChangeTermNm;

    /**
     * 予備端末切替を行う端末のユーザ区分CDです。
     */
    private int spareChangeUserKbnCd = NullValueConstants.INT_NULL;

    /**
     * 予備端末切替を行う端末のIPアドレスです。
     */
    private String spareChangeIpAddress;

    /**
     * 予備端末切替状況CDです。
     */
    private int yobiTermSwId = NullValueConstants.INT_NULL;

    /**
     * 更新者IDです。
     */
    private String recUpdateId;


    /**
     * <p>[概 要] 予備端末切替を行う端末の端末管理IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 予備端末切替を行う端末の端末管理ID
     */
    public String getSpareChangeTermId() {
        return spareChangeTermId;
    }

    /**
     * <p>[概 要] 予備端末切替を行う端末の端末管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSpareChangeTermId 予備端末切替を行う端末の端末管理ID
     */
    public void setSpareChangeTermId(String newSpareChangeTermId) {
        spareChangeTermId = newSpareChangeTermId;
    }

    /**
     * <p>[概 要] 予備端末切替を行う端末の端末名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 予備端末切替を行う端末の端末名称
     */
    public String getSpareChangeTermNm() {
        return spareChangeTermNm;
    }

    /**
     * <p>[概 要] 予備端末切替を行う端末の端末名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSpareChangeTermNm 予備端末切替を行う端末の端末名称
     */
    public void setSpareChangeTermNm(String newSpareChangeTermNm) {
        spareChangeTermNm = newSpareChangeTermNm;
    }

    /**
     * <p>[概 要] 予備端末切替を行う端末のユーザ区分CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 予備端末切替を行う端末のユーザ区分CD
     */
    public int getSpareChangeUserKbnCd() {
        return spareChangeUserKbnCd;
    }

    /**
     * <p>[概 要] 予備端末切替を行う端末のユーザ区分CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSpareChangeUserKbnCd 予備端末切替を行う端末のユーザ区分CD
     */
    public void setSpareChangeUserKbnCd(int newSpareChangeUserKbnCd) {
        spareChangeUserKbnCd = newSpareChangeUserKbnCd;
    }

    /**
     * <p>[概 要] 予備端末切替を行う端末のIPアドレスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 予備端末切替を行う端末のIPアドレス
     */
    public String getSpareChangeIpAddress() {
        return spareChangeIpAddress;
    }

    /**
     * <p>[概 要] 予備端末切替を行う端末のIPアドレスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSpareChangeIpAddress 予備端末切替を行う端末のIPアドレス
     */
    public void setSpareChangeIpAddress(String newSpareChangeIpAddress) {
        spareChangeIpAddress = newSpareChangeIpAddress;
    }

    /**
     * <p>[概 要] 予備端末切替状況CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 予備端末切替状況CD
     */
    public int getYobiTermSwId() {
        return yobiTermSwId;
    }

    /**
     * <p>[概 要] 予備端末切替状況CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYobiTermSwId 予備端末切替状況CD
     */
    public void setYobiTermSwId(int newYobiTermSwId) {
        yobiTermSwId = newYobiTermSwId;
    }

    /**
     * <p>[概 要] 更新者IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 更新者ID
     */
    public String getRecUpdateId() {
        return recUpdateId;
    }

    /**
     * <p>[概 要] 更新者IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRecUpdateId ユーザID
     */
    public void setRecUpdateId(String newRecUpdateId) {
        recUpdateId = newRecUpdateId;
    }


    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("spareChangeTermId = ");
        sb.append(spareChangeTermId);
        sb.append(", spareChangeTermNm = ");
        sb.append(spareChangeTermNm);
        sb.append(", spareChangeUserKbnCd = ");
        sb.append(spareChangeUserKbnCd);
        sb.append(", spareChangeIpAddress = ");
        sb.append(spareChangeIpAddress);
        sb.append(", yobiTermSwId = ");
        sb.append(yobiTermSwId);
        sb.append(", recUpdateId = ");
        sb.append(recUpdateId);

        return sb.toString();
    }
}

/*
 * $Log: SpareTermChangeRequestBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
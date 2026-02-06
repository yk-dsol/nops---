package jp.co.ntt_f.ops.operation.bizcomponent.test.systemalarmtest.systemalarmtest;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] Ｂ系接続有無情報検索結果格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 */
public final class BkupConnectExistInfoSrchRsltBO  implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BkupConnectExistInfoSrchRsltBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * センタ接続装置ＩＤです。
     */
    private String centerDivId = null;

    /**
     * 旧Ｂ系接続有無です。
     */
    private int oblineFlg = NullValueConstants.INT_NULL;

    /**
     * 簡易ＲＥＩＤです。
     */
    private String kannireId = null;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public BkupConnectExistInfoSrchRsltBO() {

    }


    /**
     * <p>[概 要] センタ接続装置ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return センタ接続装置ＩＤ
     */
    public String getCenterDivId() {
        return centerDivId;
    }


    /**
     * <p>[概 要] センタ接続装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCenterDivId センタ接続装置ＩＤ
     */
    public void setCenterDivId(String newCenterDivId) {
        centerDivId = newCenterDivId;
    }


    /**
     * <p>[概 要] 旧Ｂ系接続有無を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 旧Ｂ系接続有無
     */
    public int getOblineFlg() {
        return oblineFlg;
    }


    /**
     * <p>[概 要] 旧Ｂ系接続有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOblineFlg 旧Ｂ系接続有無
     */
    public void setOblineFlg(int newOblineFlg) {

        oblineFlg = newOblineFlg;
    }


    /**
     * <p>[概 要] 簡易ＲＥＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易ＲＥＩＤ
     */
    public String getKannireId() {
        return kannireId;
    }


    /**
     * <p>[概 要] 簡易ＲＥＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKannireId 簡易ＲＥＩＤ
     */
    public void setKannireId(String newKannireId) {
        kannireId = newKannireId;
    }


    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] "name = value, name = value, ..." の書式で全てのパラメータの内容を
     *            書式編集した文字列を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("centerDivId = ");
        sb.append(centerDivId);
        sb.append(", oblineFlg = ");
        sb.append(oblineFlg);
        sb.append(", kannireId = ");
        sb.append(kannireId);

        return sb.toString();
    }
}

/*
 * $Log: BkupConnectExistInfoSrchRsltBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
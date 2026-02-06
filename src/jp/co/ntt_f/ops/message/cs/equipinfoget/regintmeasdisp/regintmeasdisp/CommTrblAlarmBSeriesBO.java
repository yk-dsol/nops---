package jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 通信異常警報（Ｂ系）情報です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public class CommTrblAlarmBSeriesBO implements IEquipInfo, IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CommTrblAlarmBSeriesBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 装置ID（簡易ＲＥＩＤ）です。
     */
    private String divId;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CommTrblAlarmBSeriesBO() {

    }


    /**
     * <p>[概 要] 装置ID（簡易ＲＥＩＤ）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置ID（簡易ＲＥＩＤ）
     */
    public String getDivId() {

        return divId;
    }


    /**
     * <p>[概 要] 装置ID（簡易ＲＥＩＤ）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDivId 装置ID（簡易ＲＥＩＤ）
     */
    public void setDivId(String newDivId) {

        divId = newDivId;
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
        sb.append("divId = ");
        sb.append(divId);

        return sb.toString();

    }

}

/*
 * $Log: CommTrblAlarmBSeriesBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
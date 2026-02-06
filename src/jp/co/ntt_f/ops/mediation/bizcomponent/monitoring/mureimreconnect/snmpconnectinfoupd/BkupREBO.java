package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.mureimreconnect.snmpconnectinfoupd;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 簡易ＲＥ情報ビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 */
final class BkupREBO  implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BkupREBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 簡易ＲＥＩＤです。
     */
    private String kannireId;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public BkupREBO() {
    }

    /**
     * <p>[概 要] 簡易ＲＥＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易ＲＥＩＤ。
     */
    public String getKannireId() {
        return kannireId;
    }
    /**
     * <p>[概 要] 簡易ＲＥＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKannireId 簡易ＲＥＩＤ。
     */
    public void setKannireId(String newKannireId) {
        kannireId = newKannireId;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現。
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("kannireId = [");
        sb.append(kannireId);
        sb.append("]");

        return new String(sb);

    }

}

/*
 * $Log: BkupREBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

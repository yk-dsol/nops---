package jp.co.ntt_f.ops.operation.rmi.remotoctrl;

import jp.co.ntt_f.ops.base.message.rmi.AbstractRmiRequestMessage;


/**
 * <p>[概 要] 温度設定取得開始要求パラメータオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public final class ReqStartTemptSetupValGet extends AbstractRmiRequestMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ReqStartTemptSetupValGet.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * ゾーン番号（全ゾーン）です。
     */
    public static final String ZONENO_ALL = "0";

    /**
     * ゾーン番号（１）です。
     */
    public static final String ZONENO_1 = "1";

    /**
     * ゾーン番号（２）です。
     */
    public static final String ZONENO_2 = "2";

    /**
     * ゾーン番号（３）です。
     */
    public static final String ZONENO_3 = "3";

    /**
     * ゾーン番号（４）です。
     */
    public static final String ZONENO_4 = "4";

    /**
     * ゾーン番号（５）です。
     */
    public static final String ZONENO_5 = "5";

    /**
     * 監視装置ＩＤです。
     */
    private String sotiId;

    /**
     * ゾーン番号です。
     */
    private String zoneNo;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ReqStartTemptSetupValGet() {

    }


    /**
     * <p>[概 要] 監視装置ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ＩＤ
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


    /**
     * <p>[概 要] ゾーン番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ゾーン番号
     */
    public String getZoneNo() {

        return zoneNo;
    }


    /**
     * <p>[概 要] ゾーン番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newZoneNo ゾーン番号
     */
    public void setZoneNo(String newZoneNo) {

        zoneNo = newZoneNo;
    }


    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] "name = value, name = value, ..." の書式で全てのパラメータの内容を
     *            書式編集した文字列を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer(super.toString());
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", zoneNo = ");
        sb.append(zoneNo);
        return new String(sb);
    }
}

/*
 * $Log: ReqStartTemptSetupValGet.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.bkupequipinf.bkupequipinf;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 装置情報検索条件格納クラスです。</p>
 * <p>[詳 細] Ｂ系装置情報の装置情報検索条件を格納するクラスです。</p>
 * <p>[備 考] BC、DAOクラスから呼び出されます。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 */
public class BEInfoSrchSotiIdBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BEInfoSrchSotiIdBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 情報転送装置の番号(0)です。
     */
    public static final int XFER_NUM = 0;

    /**
     * 情報転送装置ユニットの番号(1)です。
     */
    public static final int XFERUNIT_NUM = 1;

    /**
     * ＳＮＭＰ監視装置の番号(2)です。
     */
    public static final int SNMP_NUM = 2;

    /**
     * ユーザIDです。
     */
    private String userId;

    /**
     * 装置IDです。
     */
    private String sotiId;

    /**
     * 装置ID番号です。
     * 0:情報転送装置
     * 1:情報転送装置ユニット
     * 2:SNMP
     */
    private int sotiIdNm;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public BEInfoSrchSotiIdBO() {
    }

    /**
     * <p>[概 要] ユーザIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public void setUserId(String newUserId) {
        userId = newUserId;
    }

    /**
     * <p>[概 要] 装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 装置ID
     */
    public void setSotiId(String newSotiId) {
        sotiId = newSotiId;
    }

    /**
     * <p>[概 要] 装置ID番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiIdNm 装置ID番号
     */
    public void setSotiIdNm(int newSotiIdNm) {
        sotiIdNm = newSotiIdNm;
    }

    /**
     * <p>[概 要] ユーザIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザID
     */
    public String getUserId() {
        return userId;
    }

    /**
     * <p>[概 要] 装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置ID
     */
    public String getSotiId() {
        return sotiId;
    }

    /**
     * <p>[概 要] 装置ID番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置ID番号
     */
    public int getSotiIdNm() {
        return sotiIdNm;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();

        sb.append("userId = ");
        sb.append(userId);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", sotiIdNm = ");
        sb.append(sotiIdNm);

        return sb.toString();
    }

}

/*
 * $Log: BEInfoSrchSotiIdBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
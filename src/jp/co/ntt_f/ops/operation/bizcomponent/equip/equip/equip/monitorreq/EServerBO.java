package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import java.math.BigDecimal;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ビジネスオブジェクトのサーバ管理情報です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坪井 誠
 */
public final class EServerBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EServerBO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * サーバ管理ＩＤです。
     */
    private BigDecimal serverManageId;

    /**
     * <p>[概 要] サーバ管理情報です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EServerBO() {
    }

    /**
     * <p>[概 要] サーバ管理ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サーバ管理ＩＤ
     */
    public BigDecimal getServerManageId() {
        return serverManageId;
    }

    /**
     * <p>[概 要] サーバ管理ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newServerManageId サーバ管理ＩＤ
     */
    public void setServerManageId(BigDecimal newServerManageId) {
        this.serverManageId = newServerManageId;
    }

    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {

        StringBuffer sb = new StringBuffer("");

        sb.append("serverManageId= ");
        sb.append(serverManageId);

        return sb.toString();
    }

}

/*
 * $Log: EServerBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */


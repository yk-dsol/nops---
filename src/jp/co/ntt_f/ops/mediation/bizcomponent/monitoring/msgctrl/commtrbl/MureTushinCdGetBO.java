package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.msgctrl.commtrbl;

import jp.co.ntt_f.ops.base.message.eis.items.common.CenterDivId;
import jp.co.ntt_f.ops.message.eis.common.items.REUANo;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 対象REのMURE通信状態判定CD取得用ビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 野崎 啓史
 */

public class MureTushinCdGetBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MureTushinCdGetBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * RE・UA番号です。
     */
    private REUANo reUaNo = REUANo.NULL;

    /**
     * センタ接続装置IDです。
     */
    private CenterDivId centerDivId = CenterDivId.NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MureTushinCdGetBO() {
        super();

    }

    /**
     * <p>[概 要] センタ接続装置IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return センタ接続装置ID
     */
    public CenterDivId getCenterDivId() {
        return centerDivId;
    }

    /**
     * <p>[概 要] センタ接続装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param centId センタ接続装置ID
     */
    public void setCenterDivId(CenterDivId centId) {
        this.centerDivId = centId;
    }

    /**
     * <p>[概 要] ＲＥＵＡ番号を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＲＥＵＡ番号
     */
    public REUANo getReUaNo() {
        return reUaNo;
    }

    /**
     * <p>[概 要] ＲＥＵＡ番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reUa ＲＥＵＡ番号
     */
    public void setReUaNo(REUANo reUa) {
        this.reUaNo = reUa;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();

        sb.append("MureTushinCdGetBO = [ ")
          .append("centerDivId = ").append(centerDivId)
          .append(", reUaNo = ").append(reUaNo)
          .append(" ]");

        return sb.toString();
    }
}

/*
 * $Log: MureTushinCdGetBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

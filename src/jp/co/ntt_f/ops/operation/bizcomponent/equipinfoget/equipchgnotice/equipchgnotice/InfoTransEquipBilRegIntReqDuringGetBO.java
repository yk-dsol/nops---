package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipchgnotice.equipchgnotice;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 情報転送装置ビル定間隔要求中取得格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 長野 初美
 */
final class InfoTransEquipBilRegIntReqDuringGetBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InfoTransEquipBilRegIntReqDuringGetBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 情報転送装置履歴 ID です。
     */
    private long xferRid = NullValueConstants.LONG_NULL;

    /**
     * 要求種別 CD です。
     */
    private int youkyuSbt = NullValueConstants.INT_NULL;

    /**
     * 件数です。
     */
    private int count = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public InfoTransEquipBilRegIntReqDuringGetBO() {
    }

    /**
     * <p>[概 要] 情報転送装置履歴 ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置履歴 ID
     */
    public long getXferRid() {
        return xferRid;
    }

    /**
     * <p>[概 要] 情報転送装置履歴 ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newXferRid 情報転送装置履歴 ID
     */
    public void setXferRid(long newXferRid) {
        xferRid = newXferRid;
    }

    /**
     * <p>[概 要] 要求種別 CD を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 要求種別 CD
     */
    public int getYoukyuSbt() {
        return youkyuSbt;
    }

    /**
     * <p>[概 要] 要求種別 CD を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYoukyuSbt 要求種別 CD
     */
    public void setYoukyuSbt(int newYoukyuSbt) {
        youkyuSbt = newYoukyuSbt;
    }

    /**
     * <p>[概 要] 件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 件数
     */
    public int getCount() {
        return count;
    }

    /**
     * <p>[概 要] 件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCount 件数
     */
    public void setCount(int newCount) {
        count = newCount;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("xferRid = ");
        sb.append(xferRid);
        sb.append(", youkyuSbt = ");
        sb.append(youkyuSbt);
        sb.append(", count = ");
        sb.append(count);

        return sb.toString();

    }
}

/*
 * $Log: InfoTransEquipBilRegIntReqDuringGetBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

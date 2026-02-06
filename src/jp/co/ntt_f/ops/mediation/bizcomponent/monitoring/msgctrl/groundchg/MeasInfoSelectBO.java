package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.msgctrl.groundchg;

import jp.co.ntt_f.ops.base.message.eis.IEisListItem;
import jp.co.ntt_f.ops.base.message.eis.items.common.CenterDivId;
import jp.co.ntt_f.ops.message.eis.common.items.REUANo;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 計測値情報検索用のビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 */
final class MeasInfoSelectBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MeasInfoSelectBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 計測情報リストです。
     */
    private IEisListItem measInfoList;

    /**
     * センタ接続装置ＩＤです。
     */
    private CenterDivId centerDivId = CenterDivId.NULL;

    /**
     * ＲＥ・ＵＡ番号です。
     */
    private REUANo reuaNo = REUANo.NULL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MeasInfoSelectBO() {
        super();
    }

    /**
     * <p>[概 要] 計測情報リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測情報リスト
     */
    public IEisListItem getMeasInfoList() {
        return measInfoList;
    }

    /**
     * <p>[概 要] センタ接続装置ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return センタ接続装置ＩＤ
     */
    public CenterDivId getCenterDivId() {
        return centerDivId;
    }

    /**
     * <p>[概 要] ＲＥ・ＵＡ番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＲＥ・ＵＡ番号
     */
    public REUANo getReuaNo() {
        return reuaNo;
    }

    /**
     * <p>[概 要] 計測情報リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMeasInfoList 計測情報リスト
     */
    public void setMeasInfoList(IEisListItem newMeasInfoList) {
        this.measInfoList = newMeasInfoList;
    }

    /**
     * <p>[概 要] センタ接続装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCenterDivId センタ接続装置ＩＤ
     */
    public void setCenterDivId(CenterDivId newCenterDivId) {
        this.centerDivId = newCenterDivId;
    }

    /**
     * <p>[概 要] ＲＥ・ＵＡ番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReuaNo ＲＥ・ＵＡ番号
     */
    public void setReuaNo(REUANo newReuaNo) {
        this.reuaNo = newReuaNo;
    }


    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {

        StringBuffer sb = new StringBuffer("");

        sb.append("measInfoList = [");
        sb.append(measInfoList);
        sb.append("],");
        sb.append("centerDivId = [");
        sb.append(centerDivId);
        sb.append("],");
        sb.append("reuaNo = [");
        sb.append(reuaNo);
        sb.append("]");

        return sb.toString();
    }

}

/*
 * $Log: MeasInfoSelectBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */


package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.alarmanalyzeentry;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.eis.node.group.MeasValAlarmInfoBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 計測値履歴地気登録用情報のビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伴 宏瑛
 */
public final class MeasValHistoryGroundEntryBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MeasValHistoryGroundEntryBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 警報計測値グループＩＤです。
     */
    protected long keisokuGid = NullValueConstants.LONG_NULL;

    /**
     * 計測値情報です。
     */
    protected MeasValAlarmInfoBO measValAlarmInfoBO;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MeasValHistoryGroundEntryBO() {
        super();
    }

    /**
     * <p>[概 要] 警報計測値グループＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報計測値グループＩＤ
     */
    public final long getKeisokuGid() {
        return keisokuGid;
    }

    /**
     * <p>[概 要] 警報計測値グループＩＤを設定します。
     * <p>[詳 細] 特にありません。
     * <p>[備 考] 特にありません。
     * @param newKeisokuGid 警報計測値グループＩＤ
     */
    public final void setKeisokuGid(long newKeisokuGid) {
        this.keisokuGid = newKeisokuGid;
    }

    /**
     * <p>[概 要] 計測値情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値情報
     */
    public final MeasValAlarmInfoBO getMeasValAlarmInfoBO() {
        return measValAlarmInfoBO;
    }

    /**
     * <p>[概 要] 計測値情報を設定します。
     * <p>[詳 細] 特にありません。
     * <p>[備 考] 特にありません。
     * @param newMeasValAlarmInfoBO 計測値情報
     */
    public final void setMeasValAlarmInfoBO(MeasValAlarmInfoBO newMeasValAlarmInfoBO) {
        this.measValAlarmInfoBO = newMeasValAlarmInfoBO;
    }

    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("keisokuGid = ");
        sb.append(keisokuGid);
        sb.append(", measValAlarmInfoBO = ");
        sb.append(measValAlarmInfoBO);

        return sb.toString();
    }

}

/*
 * $Log: MeasValHistoryGroundEntryBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

package jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailmonitor.powerfailmonitor;

import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;

/**
 * <p>[概 要] 停電監視消去受取パラメータです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/16 v2_2-18 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/16 浅野 智博 初版
 */
public final class PowerfailMonitorEraseCP implements IPowerfailMonitorEraseCP {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailMonitorEraseCP.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 処理対象画面クラスのインスタンスです。
     */
    private AbstractFrame parentFrame = null;

    /**
     * 処理対象行の警報情報インスタンスです。
     */
    private PowerfailMonitorAlarmInfo alarmInfo = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public PowerfailMonitorEraseCP() {
    }

    /**
     * <p>[概 要] 処理対象画面クラスのインスタンスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理対象画面クラスインスタンス
     */
    public AbstractFrame getParentFrame() {

        return parentFrame;
    }

    /**
     * <p>[概 要] 処理対象画面クラスのインスタンスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFrame 処理対象画面クラスインスタンス
     */
    public void setParentFrame(AbstractFrame newFrame) {

        parentFrame = newFrame;
    }

    /**
     * <p>[概 要] 処理対象行の警報情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmInfo 処理対象行の警報情報
     */
    public void setAlarmInfo(PowerfailMonitorAlarmInfo newAlarmInfo) {

        alarmInfo = newAlarmInfo;
    }

    /**
     * <p>[概 要] 処理対象行の警報情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理対象行の警報情報
     */
    public PowerfailMonitorAlarmInfo getAlarmInfo() {

        return alarmInfo;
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
        sb.append("parentFrame = ");
        sb.append(parentFrame);
        sb.append(", alarmInfo = {");
        sb.append(alarmInfo);
        sb.append("}");
        return sb.toString();
    }
}

/*
 * $Log: PowerfailMonitorEraseCP.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

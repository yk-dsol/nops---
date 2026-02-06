package jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmdetail;

import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;


/**
 * <p>[概 要] 警報確認詳細多発警報マスク設定のパラメータクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 久保 崇
 */
public class ManyAlarmMaskSetCP implements ManyAlarmMaskSetCpIF {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ManyAlarmMaskSetCP.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 処理対象画面クラスのインスタンスです。
     */
    private AbstractFrame parentFrame = null;

    /**
     * 処理対象行の警報情報インスタンスです。
     */
    private ConfirmAlarmDetailAlarmInfo alarmInfo = null;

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
     * <p>[概 要] 処理対象行の警報情報インスタンスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmInfo 処理対象行の警報情報インスタンス
     */
    public void setAlarmInfo(ConfirmAlarmDetailAlarmInfo newAlarmInfo) {
        alarmInfo = newAlarmInfo;
    }

    /**
     * <p>[概 要] 処理対象画面クラスのインスタンスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理対象画面クラスインスタンス
     */
    public ConfirmAlarmDetailAlarmInfo getAlarmInfo() {
        return alarmInfo;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();

        sb.append("parentFrame = {");
        sb.append(parentFrame);
        sb.append("}");
        sb.append(", alarmInfo = {");
        sb.append(alarmInfo);
        sb.append("}");

        return sb.toString();
    }
}


/*
 * $Log: ManyAlarmMaskSetCP.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

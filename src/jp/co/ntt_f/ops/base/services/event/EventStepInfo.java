package jp.co.ntt_f.ops.base.services.event;

import java.util.Map;

/**
 * <p>[概 要] イベントステップの実行情報を格納します。</p>
 * <p>[詳 細] SystemEventManager 設定ファイルの内容を格納するためのヘルパークラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
final class EventStepInfo {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EventStepInfo.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * イベントステップのクラス名です。
     */
    private final String stepClassName;

    /**
     * イベントステップのパラメータマップです。
     */
    private final Map stepParameters;

    /**
     * イベントステップの実行に失敗した場合にイベントフローを終了するかどうかを示します。
     */
    private final boolean exitOnFailure;

    /**
     * イベントステップのクラスです。
     */
    private Class stepClass;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newStepClassName イベントステップのクラス名
     * @param newStepParameters イベントステップのパラメータマップ
     * @param newExitOnFailure イベントステップの実行に失敗した場合にイベントフローを
     *         終了する場合は true、そうでなければ false
     */
    EventStepInfo(String newStepClassName, Map newStepParameters, boolean newExitOnFailure) {

        stepClassName = newStepClassName;
        stepParameters = newStepParameters;
        exitOnFailure = newExitOnFailure;

    }

    /**
     * <p>[概 要] イベントステップのクラス名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return イベントステップのクラス名
     */
    String getStepClassName() {
        return stepClassName;
    }

    /**
     * <p>[概 要] イベントステップのパラメータマップを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return イベントステップのパラメータマップ
     */
    Map getStepParameters() {
        return stepParameters;
    }

    /**
     * <p>[概 要] イベントステップの実行に失敗した場合にイベントフローを終了するか
     *            どうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return イベントフローを終了するなら true、そうでなければ false
     */
    boolean exitOnFailure() {
        return exitOnFailure;
    }

    /**
     * <p>[概 要] イベントステップのクラスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初期処理のオブジェクト
     */
    Class getStepClass() {
        return stepClass;
    }

    /**
     * <p>[概 要] イベントステップのクラスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newStepClass イベントステップのクラス
     */
    void setStepClass(Class newStepClass) {
        stepClass = newStepClass;
    }

    /**
     * <p>[概 要] このオブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("stepClassName = ");
        sb.append(stepClassName);
        sb.append(", stepParameters = ");

        if (stepParameters == null) {
            sb.append("null");
        } else {
            sb.append(stepParameters.toString());
        }

        sb.append(", exitOnFailure = ");
        sb.append(exitOnFailure);
        sb.append(", stepClass = ");

        if (stepClass == null) {
            sb.append("null");
        } else {
            sb.append(stepClass.getName());
        }

        return new String(sb);

    }

}

/*
 * $Log: EventStepInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

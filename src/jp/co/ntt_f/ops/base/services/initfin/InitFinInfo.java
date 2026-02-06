package jp.co.ntt_f.ops.base.services.initfin;

import java.util.Hashtable;

import jp.co.nttcom.raspberry.services.control.IRaspberryInitializer;
import jp.co.nttcom.raspberry.services.control.IRaspberryFinalizer;

/**
 * <p>[概 要] InitFinManager に与えられたパラメータを格納します。</p>
 * <p>[詳 細] InitFinManager 設定ファイルの内容を格納するための
 *            ヘルパークラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
final class InitFinInfo {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InitFinInfo.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 初期処理のクラス名です。
     */
    private final String initClassName;

    /**
     * 終了処理のクラス名です。
     */
    private final String finClassName;

    /**
     * 初期処理に与えるパラメータを格納したマップです。
     */
    private final Hashtable initParams;

    /**
     * 終了処理に与えるパラメータを格納したマップです。
     */
    private final Hashtable finParams;

    /**
     * 初期処理のオブジェクトです。
     */
    private IRaspberryInitializer initializer;

    /**
     * 終了処理のオブジェクトです。
     */
    private IRaspberryFinalizer finalizer;

    /**
     * 初期処理が実行されたかどうかを示します。
     */
    private boolean executedInitializer;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newInitClassName 初期処理のクラス名
     * @param newInitParams    初期処理に与えるパラメータを格納したマップ
     * @param newFinClassName  終了処理のクラス名
     * @param newFinParams     終了処理に与えるパラメータを格納したマップ
     */
    InitFinInfo(
        String newInitClassName,
        Hashtable newInitParams,
        String newFinClassName,
        Hashtable newFinParams
    ) {

        initClassName = newInitClassName;
        initParams = newInitParams;
        finClassName = newFinClassName;
        finParams = newFinParams;

    }

    /**
     * <p>[概 要] 初期処理のクラス名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初期処理のクラス名
     */
    String getInitializerClassName() {
        return initClassName;
    }

    /**
     * <p>[概 要] 初期処理に与えるパラメータを格納したマップを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返されるマップは読み取り専用です。</p>
     * @return 初期処理に与えるパラメータを格納したマップ
     */
    Hashtable getInitializerParameters() {
        return initParams;
    }

    /**
     * <p>[概 要] 終了処理のクラス名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 終了処理のクラス名
     */
    String getFinalizerClassName() {
        return finClassName;
    }

    /**
     * <p>[概 要] 終了処理に与えるパラメータを格納したマップを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返されるマップは読み取り専用です。</p>
     * @return 終了処理に与えるパラメータを格納したマップ
     */
    Hashtable getFinalizerParameters() {
        return finParams;
    }

    /**
     * <p>[概 要] 初期処理のオブジェクトを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初期処理のオブジェクト
     */
    IRaspberryInitializer getInitializer() {
        return initializer;
    }

    /**
     * <p>[概 要] 終了処理のオブジェクトを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 終了処理のオブジェクト
     */
    IRaspberryFinalizer getFinalizer() {
        return finalizer;
    }

    /**
     * <p>[概 要] このオブジェクトの初期処理に関する情報の有無を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初期処理に関する情報があれば true, なければ false
     */
    boolean containsInitializer() {
        return (initClassName != null);
    }

    /**
     * <p>[概 要] このオブジェクトの終了処理に関する情報の有無を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 終了処理に関する情報があれば true, なければ false
     */
    boolean containsFinalizer() {
        return (finClassName != null);
    }

    /**
     * <p>[概 要] 初期処理が実行されているどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初期処理が実行されていれば true、そうでなければ false
     */
    boolean wasInitializerExecuted() {
        return executedInitializer;
    }

    /**
     * <p>[概 要] 初期処理のオブジェクトを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newInitializer 初期処理のオブジェクト
     */
    void setInitializer(IRaspberryInitializer newInitializer) {
        initializer = newInitializer;
    }

    /**
     * <p>[概 要] 終了処理のオブジェクトを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFinalizer 終了処理のオブジェクト
     */
    void setFinalizer(IRaspberryFinalizer newFinalizer) {
        finalizer = newFinalizer;
    }

    /**
     * <p>[概 要] 初期処理が実行されたことを記録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    void markInitializerExecution() {
        executedInitializer = true;
    }

    /**
     * <p>[概 要] 初期処理の実行状態をクリアします。</p>
     * <p>[詳 細] 終了処理が実行されたときに呼び出されます。</p>
     * <p>[備 考] 特にありません。</p>
     */
    void resetInitializerExecution() {
        executedInitializer = false;
    }

    /**
     * <p>[概 要] このオブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("initClassName = ");
        sb.append(initClassName);
        sb.append(", initParams = ");

        if (initParams == null) {
            sb.append("null");
        } else {
            sb.append(initParams.toString());
        }

        sb.append(", finClassName = ");
        sb.append(finClassName);
        sb.append(", finParams = ");

        if (finParams == null) {
            sb.append("null");
        } else {
            sb.append(finParams.toString());
        }

        sb.append(", executedInitializer = ");
        sb.append(executedInitializer);

        return new String(sb);

    }

}

/*
 * $Log: InitFinInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

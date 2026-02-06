package jp.co.ntt_f.ops.client.support.general.menuindicator.menuindicator;

import java.util.Timer;

/**
 * <p>[概 要] 電文通信状態を定義します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/07/12 CWK2-0135PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 葛西 孝史
 * @author 2006/07/12 西村 正英 CWK2-0135PT2 対応
 */
public final class TelegramSendStatus {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TelegramSendStatus.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    // CWK2-0135PT2 追加開始
    /**
     * ランプ・ブザーの制御処理を管理するためのプライベートロックです。
     */
    private static final Object patliteControlLock = new Object();
    // CWK2-0135PT2 追加終了

    /**
     * 保持する送信中フラグです。true：送信中、false：送信中でない
     */
    private boolean flg = false;

    /**
     * 現在のタイマーです。
     */
    private static Timer internalBuzzerTimer = null;

    /**
     * 停止命令です。
     */
    private static String[] stopMessage = null;

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static TelegramSendStatus status;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private TelegramSendStatus() {
    }

    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    public static synchronized TelegramSendStatus getInstance() {
        if (status == null) {
            status = new TelegramSendStatus();
        }
        return status;
    }

    /**
     * <p>[概 要] 送信中フラグを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param v true：送信中、false：送信中でない
     */
    public  synchronized void setFlg(boolean v) {
        flg = v;
    }

    /**
     * <p>[概 要] 送信中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return true：送信中、false：送信中でない
     */
    public synchronized boolean getFlg() {
        return flg;
    }

    /**
     * <p>[概 要] 停止命令を設定します。</p>
     * <p>[詳 細] 新しく停止命令が発行された場合、現在の命令とマージすることで、優先する命令を保存します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMessage 新たに発行されたメッセージ
     */
    public static void setStopMessage(String[] newMessage) {
        if (stopMessage != null) {
            // 保持エリアがクリアされていない場合

            // 作業用一時電文保持変数
            StringBuffer tmpValue = new StringBuffer();

            // 現在保持されている電文と新たに渡された電文を一文字ずつ比較する
            for (int i = 0; i < stopMessage[0].length(); i++) {
                tmpValue.append(newMessage[0].charAt(i) == '1' || stopMessage[0].charAt(i) == '1'
                    ? "1" : "0");
            }

            // ワークエリアを更新
            stopMessage = new String[]{tmpValue.toString()};

        } else {
            // 保持エリアがクリアされていたならば、新しい電文で上書き
            stopMessage = newMessage;
        }
    }

    /**
     * <p>[概 要] 停止命令をクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public static void clearStopMessage() {
        stopMessage = null;
    }

    /**
     * <p>[概 要] 停止命令を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停止命令
     */
    public static String[] getStopMessage() {
        return stopMessage;
    }

    /**
     * <p>[概 要] 現在のタイマーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 現在のタイマー
     */
    public static synchronized Timer getTimer() {

        if (internalBuzzerTimer == null) {
            internalBuzzerTimer = new Timer();
        } else {
            internalBuzzerTimer.cancel();
            internalBuzzerTimer = null;
            internalBuzzerTimer = new Timer();
        }
        return internalBuzzerTimer;
    }

    /**
     * <p>[概 要] ランプ・ブザーの制御処理を管理するためのプライベートロックを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0135PT2 対応により追加。</p>
     * @return ランプ・ブザーの制御処理を管理するためのプライベートロック
     */
    static Object getPatliteControlLock() {

        return patliteControlLock;
    }
}

/*
 * $Log: TelegramSendStatus.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

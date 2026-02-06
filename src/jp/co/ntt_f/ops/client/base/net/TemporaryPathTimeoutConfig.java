package jp.co.ntt_f.ops.client.base.net;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import jp.co.nttcom.parts.string.ComwarePrimitiveCheckException;
import jp.co.nttcom.parts.string.PrimitiveChecker;
import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;

/**
 * <p>[概 要] 非常駐パスの電文送受信タイムアウト時間をキャッシュします。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 電文送受信タイムアウト時間の省略値は CommunicationClient の初期処理
 *            パラメータで指定された非常駐パス接続時のレスポンスタイムアウト時間です。
 *            このため、このクラスを初期化する時点ですでに CommunicationClient が
 *            初期化されていなければなりません。</p>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] CWK2-0072PT2 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/05/29 重井 真 初版
 */
final class TemporaryPathTimeoutConfig {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TemporaryPathTimeoutConfig.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static final TemporaryPathTimeoutConfig instance = new TemporaryPathTimeoutConfig();

    /**
     * プライベートロックです。
     */
    private final Object lock = new Object();

    /**
     * 初期化されているかどうかを示します。
     */
    private boolean initialized = false;

    /**
     * 電文 ID とタイムアウト時間のマップです。
     */
    private Map timeoutMap = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private TemporaryPathTimeoutConfig() {
    }

    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    static TemporaryPathTimeoutConfig getInstance() {
        return instance;
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 初期処理パラメータの内容を検証し、問題がなければ内部にキャッシュします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param args 初期処理パラメータを格納したマップ
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    void initialize(Map args) throws ComwareAppInitFinException {

        synchronized (lock) {
            // すでに初期処理が実行されている場合はエラーとする
            if (initialized) {
                throw new ComwareAppInitFinException("already initialized");
            }
        }

        // 初期処理パラメータを検証する
        validateInitParams(args);

        // 電文送受信タイムアウト時間を String から Integer に変換する
        Map newTimeoutMap = new HashMap();
        Iterator it = args.keySet().iterator();

        while (it.hasNext()) {
            String key = (String)it.next();
            newTimeoutMap.put(key, Integer.valueOf((String)args.get(key)));
        }

        synchronized (lock) {
            // 処理結果をメインメモリへ反映する
            timeoutMap = newTimeoutMap;
            initialized = true;
        }

    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] 現在キャッシュしている電文送受信タイムアウト時間をクリアします。</p>
     * <p>[備 考] 特にありません。</p>
     * @throws ComwareAppInitFinException 終了処理に失敗した場合
     */
    void terminate() throws ComwareAppInitFinException {

        synchronized (lock) {
            // まだ初期処理が実行されていない場合はエラーとする
            if (!initialized) {
                throw new ComwareAppInitFinException("already terminated");
            }

            // 内部状態をクリアする
            timeoutMap.clear();
            timeoutMap = null;
            initialized = false;
        }

    }

    /**
     * <p>[概 要] 電文 ID に対応する電文送受信タイムアウト時間を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 電文 ID に対応する電文送受信タイムアウト時間を取得できない場合は
     *            非常駐パス接続時のレスポンスタイムアウト時間を返します。</p>
     * @param messageId 電文 ID
     * @return 電文送受信タイムアウト時間
     */
    int get(String messageId) {

        int timeout = CommunicationClient.getInstance().getTemporaryPathTimeout();

        synchronized (lock) {
            if (initialized) {
                Integer value = (Integer)timeoutMap.get(messageId);

                if (value != null) {
                    timeout = value.intValue();
                }
            }
        }

        return timeout;

    }

    /**
     * <p>[概 要] 初期処理パラメータを検証します。</p>
     * <p>[詳 細] 検証内容については以下のとおりです。</p>
     * <ul>
     * <li>最大無通信間隔</li>
     * <ol type="1">
     * <li>数値であること</li>
     * <li>数値の範囲が1 ～ 2^31 であること</li>
     * </ol>
     * </ul>
     * <p>[備 考] 特にありません。</p>
     * @param args 初期処理パラメータを格納したマップ
     * @throws ComwareAppInitFinException 不正な初期処理パラメータを検出した場合
     */
    private void validateInitParams(Map args) throws ComwareAppInitFinException {

        String messageId = null;

        try {
            Iterator it = args.keySet().iterator();

            while (it.hasNext()) {
                messageId = (String)it.next();
                String timeout = (String)args.get(messageId);
                PrimitiveChecker.checkInteger(timeout, 1, Integer.MAX_VALUE);
            }
        } catch (ComwarePrimitiveCheckException checkEx) {
            throw new ComwareAppInitFinException(
                checkEx, "(" + messageId + ") : " + checkEx.getMessage());
        }

    }

}

/*
 * $Log: TemporaryPathTimeoutConfig.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

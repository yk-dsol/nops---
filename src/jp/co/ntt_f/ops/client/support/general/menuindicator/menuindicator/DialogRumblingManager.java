package jp.co.ntt_f.ops.client.support.general.menuindicator.menuindicator;

import java.util.Map;
import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;

/**
 * <p>[概 要] ダイアログ鳴動処理を管理します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 内部にキャッシュされているメッセージ ID と指定されたメッセージ ID を比較し、
 *            ダイアログ鳴動処理の起動可否結果を返します。</p>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] CWK2-0252PT2 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/08/04 西村 正英 初版
 */
final class DialogRumblingManager {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DialogRumblingManager.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static final DialogRumblingManager instance = new DialogRumblingManager();

    /**
     * プライベートロックです。
     */
    private final Object lock = new Object();

    /**
     * メッセージ ID のマップです。
     */
    private Map messageIdMap = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private DialogRumblingManager() {
    }

    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    static DialogRumblingManager getInstance() {
        return instance;
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 初期処理パラメータの内容を内部にキャッシュします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param args 初期処理パラメータを格納したマップ
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    void initialize(Map args) throws ComwareAppInitFinException {

        synchronized (lock) {
            // メインメモリへ反映
            messageIdMap = args;
        }

    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] 現在キャッシュしているメッセージ ID をクリアします。</p>
     * <p>[備 考] 特にありません。</p>
     * @throws ComwareAppInitFinException 終了処理に失敗した場合
     */
    void terminate() throws ComwareAppInitFinException {

        synchronized (lock) {
            // 内部状態をクリア
            messageIdMap.clear();
            messageIdMap = null;
        }

    }

    /**
     * <p>[概 要] メッセージ ID に対応する鳴動処理の起動可否を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージ ID
     * @return ダイアログ鳴動処理を起動する場合は true、そうでなければ false
     */
    boolean isRumbling(String messageId) {

        synchronized (lock) {
            if (messageIdMap != null && messageIdMap.containsKey(messageId)) {

                return true;
            }
        }

        return false;

    }

}

/*
 * $Log: DialogRumblingManager.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
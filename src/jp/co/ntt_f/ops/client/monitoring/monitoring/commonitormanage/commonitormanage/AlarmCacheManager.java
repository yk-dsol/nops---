package jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage;

import java.util.Collection;
import EDU.oswego.cs.dl.util.concurrent.ReadWriteLock;
import EDU.oswego.cs.dl.util.concurrent.Sync;
import EDU.oswego.cs.dl.util.concurrent.WriterPreferenceReadWriteLock;

/**
 * <p>[概 要] 警報キャッシュマネージャです。</p>
 * <p>[詳 細] 各監視画面から警報キャッシュへアクセスする際の排他制御を行います。
 *            なお、排他制御の実装には Read-Write Lock パターンを適用します。</p>
 * <p>[備 考] Read-Write Lock パターンを実現するために util.concurrent の
 *            WriterPreferenceReadWriteLock を使用します。
 *            このロックは Writer 優先となるため、サーバから大量の警報を受信した
 *            場合は Reader が長時間ブロックされる可能性があります。
 *            (Reader スレッドの生存性低下については対処しません)
 *            これを回避したい場合は、Reader スレッドの生存性を向上させる仕組みを
 *            実装した独自のロックを実装する必要がある点に注意して下さい。</p>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, util.concurrent 1.3.4</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class AlarmCacheManager {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmCacheManager.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static final AlarmCacheManager instance = new AlarmCacheManager();

    /**
     * 警報キャッシュの読み取り、および書き込みのロックを提供するオブジェクトです。
     */
    private final ReadWriteLock rwLock = new WriterPreferenceReadWriteLock();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private AlarmCacheManager() {
    }

    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    public static AlarmCacheManager getInstance() {
        return instance;
    }

    /**
     * <p>[概 要] 警報キャッシュの参照処理を実行します。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>警報キャッシュの読み取りロックを獲得します。読み取りロックを獲得するまで
     *     このメソッドはブロックされます。</li>
     * <li>指定された警報キャッシュの参照処理を実行し、警報キャッシュの参照処理が
     *     返したコレクションをそのまま返します。</li>
     * <li>警報キャッシュの読み取りロックを解放します。これは警報キャッシュの参照処理の
     *     成否に関係なく行われます。</li>
     * </ol>
     * <p>[備 考] 特にありません。</p>
     * @param reader 警報キャッシュの参照処理をカプセル化したオブジェクト
     * @param readHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @return 警報キャッシュから読み取った情報を格納したコレクション
     * @throws AlarmCacheException 警報キャッシュの読み取りに失敗した場合
     */
    public Collection readCache(AbstractAlarmCacheReader reader, Object readHelper) throws AlarmCacheException {

        if (reader == null) {
            throw new AlarmCacheException("Null reader");
        }

        Sync readLock = rwLock.readLock();

        try {
            // 警報キャッシュの読み取りロックを獲得する
            readLock.acquire();

            // reader に対して警報キャッシュの読み取りロックを獲得したことを通知する。
            // この通知によって AbstractAlarmCacheReader に実装された警報キャッシュ
            // 参照用のヘルパーメソッドが正常に動作するようになる
            reader.setReadLockAcquired(true);
        } catch (InterruptedException irEx) {
            throw new AlarmCacheException(irEx.getMessage(), irEx);
        }

        Collection collection = null;

        try {
            // 警報キャッシュの参照処理を実行する
            collection = reader.readCache(readHelper);
        } catch (Exception ex) {
            throw new AlarmCacheException(ex.getMessage(), ex);
        } finally {
            // 警報キャッシュの読み取りロックを解放する
            readLock.release();

            // reader に対して警報キャッシュの読み取りロックを解放したことを通知する。
            // この通知によって AbstractAlarmCacheReader に実装された警報キャッシュ
            // 参照用のヘルパーメソッドが全て例外をスローするようになる
            reader.setReadLockAcquired(false);
        }

        return collection;

    }

    /**
     * <p>[概 要] 警報キャッシュの更新処理を実行します。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>書き込みロックを獲得します。書き込みロックを獲得するまでこのメソッドは
     *     ブロックされます。</li>
     * <li>指定された警報キャッシュの更新処理を実行します。</li>
     * <li>書き込みロックを解放します。これは警報キャッシュの更新処理の成否に
     *     関係なく行われます。</li>
     * </ol>
     * <p>[備 考] 特にありません。</p>
     * @param writer 警報キャッシュの更新処理をカプセル化したオブジェクト
     * @param writeHelper 警報キャッシュを更新する際に使用するヘルパーオブジェクト
     * @throws AlarmCacheException 警報キャッシュの書き込みに失敗した場合
     */
    public void writeCache(AbstractAlarmCacheWriter writer, Object writeHelper) throws AlarmCacheException {

        if (writer == null) {
            throw new AlarmCacheException("Null writer");
        }

        Sync writeLock = rwLock.writeLock();

        try {
            // 警報キャッシュの書き込みロックを獲得する
            writeLock.acquire();

            // writer に対して警報キャッシュの読み取り／書き込み双方のロックを
            // 獲得したことを通知する。（書き込みロックの獲得は読み込みロックの
            // 獲得を兼ねているものとする）
            // この通知によって AbstractAlarmCacheWriter に実装された警報キャッシュ
            // 参照／更新用のヘルパーメソッドが正常に動作するようになる
            writer.setReadLockAcquired(true);
            writer.setWriteLockAcquired(true);
        } catch (InterruptedException irEx) {
            throw new AlarmCacheException(irEx.getMessage(), irEx);
        }

        try {
            // 警報キャッシュの更新処理を実行する
            writer.writeCache(writeHelper);
        } catch (Exception ex) {
            throw new AlarmCacheException(ex.getMessage(), ex);
        } finally {
            // 警報キャッシュの書き込みロックを解放する
            writeLock.release();

            // writer に対して警報キャッシュの読み取り／書き込み双方のロックを
            // 解放したことを通知する。（書き込みロックの解放は読み込みロックの
            // 解放を兼ねているものとする）
            // この通知によって AbstractAlarmCacheWriter に実装された警報キャッシュ
            // 参照／更新用のヘルパーメソッドが全て例外をスローするようになる
            writer.setReadLockAcquired(false);
            writer.setWriteLockAcquired(false);
        }

    }

}

/*
 * $Log: AlarmCacheManager.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

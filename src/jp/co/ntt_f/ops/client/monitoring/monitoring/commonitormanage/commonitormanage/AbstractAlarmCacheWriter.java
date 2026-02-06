package jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage;

import java.util.Collection;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 警報キャッシュの更新処理をカプセル化するためのクラスです。</p>
 * <p>[詳 細] (以下を参照)
 * <ol type="1">
 * <li>各監視画面において警報キャッシュに蓄積されている警報を更新したい場合は、
 *     まず、このクラスを継承した具象クラスにて、警報キャッシュをどのように
 *     更新するかの具体的な処理をカプセル化しなければなりません。</li>
 * <li>その後、各監視画面において実際に警報キャッシュを更新する時点で、上記で
 *     カプセル化した処理の実行を警報キャッシュマネージャに依頼します。</li>
 * <li>警報キャッシュマネージャでは依頼を受けた時点で警報キャッシュの
 *     書き込みロックを獲得し、カプセル化された処理を実行します。</li>
 * </ol>
 * <p>[備 考] (以下を参照)</p>
 * <ol type="1">
 * <li>このクラスでは具象クラスが警報キャッシュを参照、および更新するための
 *     ヘルパーメソッドを提供します。カプセル化された処理から警報キャッシュを
 *     直接参照、または更新することはできないため、警報キャッシュを参照、または
 *     更新する場合は必ずヘルパーメソッドを使用する必要がある点に注意して下さい。</li>
 * <li>このクラスでは具象クラスが警報キャッシュを更新する際に使用するヘルパー
 *     オブジェクト (更新内容などを格納するオブジェクト) の実装については
 *     一切関知しません。ヘルパーオブジェクトの実装については各監視画面の
 *     責任となる点に注意して下さい。</li>
 * </ol>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public abstract class AbstractAlarmCacheWriter extends AbstractAlarmCacheReader {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractAlarmCacheWriter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 警報キャッシュの書き込みロックが獲得されているかどうかを示します。
     */
    private boolean writeLockAcquired;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected AbstractAlarmCacheWriter() {
    }

    /**
     * <p>[概 要] 警報キャッシュの参照処理を実行します。</p>
     * <p>[詳 細] このメソッドはサポートされません。このメソッドが呼び出された場合は
     *            直ちに UnsupportedOperationException がスローされます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param readHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @return 警報キャッシュから読み取った情報を格納したコレクション
     * @throws UnsupportedOperationException このメソッドを呼び出した場合
     */
    public final Collection readCache(Object readHelper) {
        throw new UnsupportedOperationException();
    }

    /**
     * <p>[概 要] 警報キャッシュの更新処理を実行します。</p>
     * <p>[詳 細] ヘルパーオブジェクトに格納された情報から警報キャッシュに蓄積された
     *            警報の内容を更新します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param writeHelper 警報キャッシュを更新する際に使用するヘルパーオブジェクト
     * @throws AlarmCacheException 警報キャッシュの書き込みに失敗した場合
     */
    public abstract void writeCache(Object writeHelper) throws AlarmCacheException;

    /**
     * <p>[概 要] ビル ID をキーに警報キャッシュの全てのビル情報を格納するマップにビル情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billId   ビル ID
     * @param billInfo ビル情報
     * @return 指定されたビル ID に関連した以前のビル情報(ただし、以前のビル情報がなければ null)
     * @throws IllegalStateException 警報キャッシュの書き込みロックを獲得せずに
     *         このメソッドを呼び出した場合
     */
    protected final BillInfo putBillInfo(String billId, BillInfo billInfo) {

        // 警報キャッシュの書き込みロックが獲得されていることを確認する
        checkWriteLock();

        // 警報キャッシュのインスタンスを取得する
        AlarmCache cache = AlarmCache.getInstance();

        return cache.putBillInfo(billId, billInfo);
    }

    /**
     * <p>[概 要] ビル ID をキーに警報キャッシュの全てのビル情報を格納するマップからビル情報を削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billId   ビル ID
     * @return 指定されたビル ID に関連した以前のビル情報(ただし、以前のビル情報がなければ null)
     * @throws IllegalStateException 警報キャッシュの書き込みロックを獲得せずに
     *         このメソッドを呼び出した場合
     */
    protected final BillInfo removeBillInfo(String billId) {

        // 警報キャッシュの書き込みロックが獲得されていることを確認する
        checkWriteLock();

        // 警報キャッシュのインスタンスを取得する
        AlarmCache cache = AlarmCache.getInstance();

        return cache.removeBillInfo(billId);
    }

    /**
     * <p>[概 要] 多発警報マスク情報を多発警報マスク情報リストに設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmMaskInfo 多発警報マスク設定情報
     * @throws IllegalStateException 警報キャッシュの書き込みロックを獲得せずに
     *         このメソッドを呼び出した場合
     */
    protected final void putManyAlarmMaskInfoList(ManyAlarmMaskInfo newAlarmMaskInfo) {

        // 警報キャッシュの書き込みロックが獲得されていることを確認する
        checkWriteLock();

        // 警報キャッシュのインスタンスを取得する
        AlarmCache cache = AlarmCache.getInstance();

        cache.putManyAlarmMaskInfoList(newAlarmMaskInfo);
    }

    /**
     * <p>[概 要] 多発警報マスク情報を多発警報マスク情報のリストから削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billId ビルID
     * @param genSaveAlarmId 発生保持警報ID
     */
    protected final void removeManyAlarmMaskInfoList(String billId, long genSaveAlarmId) {

        // 警報キャッシュの書き込みロックが獲得されていることを確認する
        checkWriteLock();

        // 警報キャッシュのインスタンスを取得する
        AlarmCache cache = AlarmCache.getInstance();

        cache.removeManyAlarmMaskInfoList(billId, genSaveAlarmId);
    }

    /**
     * <p>[概 要] ブロック支店CDをキーに東西OPC識別CDを格納するマップ東西OPC識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sitenCd ブロック支店CD
     * @param opcSbtCd 東西OPC識別CD
     * @return 指定したブロック支店CDに関連した以前の東西OPC識別CD(ただし、以前のOPC識別CDがなければ intの論理null値)
     */
    protected final int putOpcInfoMap(int sitenCd, int opcSbtCd) {

        // 警報キャッシュの書き込みロックが獲得されていることを確認する
        checkWriteLock();

        // 警報キャッシュのインスタンスを取得する
        AlarmCache cache = AlarmCache.getInstance();

        Integer integer = cache.putOpcInfoMap(sitenCd, opcSbtCd);
        if (integer == null) {
            return NullValueConstants.INT_NULL;
        }
        return integer.intValue();
    }

    /**
     * <p>[概 要] 警報キャッシュの書き込みロックが獲得されているかどうかを確認します。</p>
     * <p>[詳 細] 警報キャッシュの書き込みロックが獲得されているかどうかを確認し、
     *            獲得されていない場合は IllegalStateException をスローします。</p>
     * <p>[備 考] このクラスに実装される警報キャッシュ更新用のヘルパーメソッドは、
     *            処理開始時点で必ずこのメソッドを実行しなければならない点に
     *            注意して下さい。</p>
     * @throws IllegalStateException 警報キャッシュの書き込みロックが獲得されていない場合
     */
    protected final void checkWriteLock() {

        if (!writeLockAcquired) {
            throw new IllegalStateException("Write-Lock had not been acquired");
        }

    }

    /**
     * <p>[概 要] 警報キャッシュの書き込みロックが獲得されているかどうかを設定します。</p>
     * <p>[詳 細] 警報キャッシュマネージャにて、警報キャッシュの書き込みロックを
     *            獲得、または解放した際に、警報キャッシュマネージャによって
     *            このメソッドが実行されます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param b 警報キャッシュの書き込みロックを獲得した場合は true、解放した場合は false
     */
    final void setWriteLockAcquired(boolean b) {
        writeLockAcquired = b;
    }

}

/*
 * $Log: AbstractAlarmCacheWriter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

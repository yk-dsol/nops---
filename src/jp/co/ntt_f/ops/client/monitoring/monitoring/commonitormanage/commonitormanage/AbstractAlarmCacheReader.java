package jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage;

import java.util.Collection;
import java.util.List;
import java.util.Map;


/**
 * <p>[概 要] 警報キャッシュの参照処理をカプセル化するためのクラスです。</p>
 * <p>[詳 細] (以下を参照)
 * <ol type="1">
 * <li>各監視画面において警報キャッシュに蓄積されている警報を参照したい場合は、
 *     まず、このクラスを継承した具象クラスにて、警報キャッシュをどのように
 *     参照するかの具体的な処理をカプセル化しなければなりません。</li>
 * <li>その後、各監視画面において実際に警報キャッシュを参照する時点で、上記で
 *     カプセル化した処理の実行を警報キャッシュマネージャに依頼します。</li>
 * <li>警報キャッシュマネージャでは依頼を受けた時点で警報キャッシュの読み取り
 *     ロックを獲得し、カプセル化された処理を実行します。</li>
 * </ol>
 * <p>[備 考] (以下を参照)</p>
 * <ol type="1">
 * <li>このクラスでは具象クラスが警報キャッシュを参照するためのヘルパーメソッドを
 *     提供します。カプセル化された処理から警報キャッシュを直接参照することは
 *     できないため、警報キャッシュを参照する場合は必ずヘルパーメソッドを使用する
 *     必要がある点に注意して下さい。</li>
 * <li>このクラスでは具象クラスが警報キャッシュを参照する際に使用するヘルパー
 *     オブジェクト (検索条件などを格納するオブジェクト) の実装については
 *     一切関知しません。ヘルパーオブジェクトの実装については各監視画面の
 *     責任となる点に注意して下さい。</li>
 * </ol>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/31 v2_2-18 変更</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 * @author 2007/01/31 金 鍾煥 v2_2-18 変更
 */
public abstract class AbstractAlarmCacheReader {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractAlarmCacheReader.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 警報キャッシュの読み取りロックが獲得されているかどうかを示します。
     */
    private boolean readLockAcquired;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected AbstractAlarmCacheReader() {
    }

    /**
     * <p>[概 要] 警報キャッシュの参照処理を実行します。</p>
     * <p>[詳 細] 警報キャッシュから各監視画面で必要となるデータを取得し、取得した
     *            データを任意のコレクションに格納して返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param readHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @return 警報キャッシュから読み取った情報を格納したコレクション
     */
    public abstract Collection readCache(Object readHelper);

    /**
     * <p>[概 要] 警報キャッシュから全てのビル情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 全てのビル情報を格納したリスト
     * @throws IllegalStateException 警報キャッシュの読み取りロックを獲得せずに
     *         このメソッドを呼び出した場合
     */
    protected final List getBillInfoList() {

        // 警報キャッシュの読み取りロックが獲得されていることを確認する
        checkReadLock();

        // 警報キャッシュのインスタンスを取得する
        AlarmCache cache = AlarmCache.getInstance();

        return cache.getBillInfoList();

    }

    /**
     * <p>[概 要] 警報キャッシュから指定されたビル ID に関連するビル情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billId ビル ID
     * @return ビル情報
     * @throws IllegalStateException 警報キャッシュの読み取りロックを獲得せずに
     *         このメソッドを呼び出した場合
     */
    protected final BillInfo getBillInfo(String billId) {

        // 警報キャッシュの読み取りロックが獲得されていることを確認する
        checkReadLock();

        // 警報キャッシュのインスタンスを取得する
        AlarmCache cache = AlarmCache.getInstance();

        return cache.getBillInfo(billId);
    }

    /**
     * <p>[概 要] 警報キャッシュから警報・端子種別設定情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報・端子種別設定情報
     * @throws IllegalStateException 警報キャッシュの読み取りロックを獲得せずに
     *         このメソッドを呼び出した場合
     */
    protected final AlarmTermKindInfo getAlarmTermKindInfo() {

        // 警報キャッシュの読み取りロックが獲得されていることを確認する
        checkReadLock();

        // 警報キャッシュのインスタンスを取得する
        AlarmCache cache = AlarmCache.getInstance();

        return cache.getAlarmTermKindInfo();

    }

    /**
     * <p>[概 要] 警報キャッシュから全ての多発警報マスク情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 全ての多発警報マスク情報を格納したリスト
     * @throws IllegalStateException 警報キャッシュの読み取りロックを獲得せずに
     *         このメソッドを呼び出した場合
     */
    protected final List getManyAlarmMaskInfoList() {

        // 警報キャッシュの読み取りロックが獲得されていることを確認する
        checkReadLock();

        // 警報キャッシュのインスタンスを取得する
        AlarmCache cache = AlarmCache.getInstance();

        return cache.getManyAlarmMaskInfoList();

    }

    /**
     * <p>[概 要] 警報キャッシュから指定されたビルIDに関連する多発警報マスク情報リストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billId ビル ID
     * @return 多発警報マスク情報を格納したリスト
     * @throws IllegalStateException 警報キャッシュの読み取りロックを獲得せずに
     *         このメソッドを呼び出した場合
     */
    protected final List getManyAlarmMaskInfoList(String billId) {

        // 警報キャッシュの読み取りロックが獲得されていることを確認する
        checkReadLock();

        // 警報キャッシュのインスタンスを取得する
        AlarmCache cache = AlarmCache.getInstance();

        return cache.getManyAlarmMaskInfoList(billId);

    }

    /**
     * <p>[概 要] ビル ID、発生保持警報ID に該当する多発警報マスク情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billId ビル ID
     * @param genSaveAlarmId 発生保持警報ID
     * @return 多発警報マスク情報
     */
    protected final ManyAlarmMaskInfo getManyAlarmMaskInfo(String billId, long genSaveAlarmId) {

        // 警報キャッシュの読み取りロックが獲得されていることを確認する
        checkReadLock();

        // 警報キャッシュのインスタンスを取得する
        AlarmCache cache = AlarmCache.getInstance();

        return cache.getManyAlarmMaskInfo(billId, genSaveAlarmId);
    }

    /**
     * <p>[概 要] ブロック支店CDに対する東西OPC識別CDを格納したマップを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西OPC識別CD情報
     */
    protected final Map getOpcInfoMap() {
        // 警報キャッシュの読み取りロックが獲得されていることを確認する
        checkReadLock();

        // 警報キャッシュのインスタンスを取得する
        AlarmCache cache = AlarmCache.getInstance();

        return cache.getOpcInfoMap();
    }

    /**
     * <p>[概 要] 警報キャッシュの読み取りロックが獲得されているかどうかを確認します。</p>
     * <p>[詳 細] 警報キャッシュの読み取りロックが獲得されているかどうかを確認し、
     *            獲得されていない場合は IllegalStateException をスローします。</p>
     * <p>[備 考] このクラスに実装される警報キャッシュ参照用のヘルパーメソッドは、
     *            処理開始時点で必ずこのメソッドを実行しなければならない点に
     *            注意して下さい。</p>
     * @throws IllegalStateException 警報キャッシュの読み取りロックが獲得されていない場合
     */
    protected final void checkReadLock() {

        if (!readLockAcquired) {
            throw new IllegalStateException("Read-Lock had not been acquired");
        }

    }

    /**
     * <p>[概 要] 警報キャッシュの読み取りロックが獲得されているかどうかを設定します。</p>
     * <p>[詳 細] 警報キャッシュマネージャにて、警報キャッシュの読み取りロックを
     *            獲得、または解放した際に、警報キャッシュマネージャによって
     *            このメソッドが実行されます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param b 警報キャッシュの読み取りロックを獲得した場合は true、解放した場合は false
     */
    final void setReadLockAcquired(boolean b) {
        readLockAcquired = b;
    }

    /**
     * <p>[概 要] 警報キャッシュから端末共通情報を取得して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/31 v2_2-18 追加</p>
     * @return 端末共通情報
     */
    protected final TerminalCommonInfo getTerminalCommonInfo() {

        // 警報キャッシュの読み取りロックが獲得されていることを確認する
        checkReadLock();

        // 警報キャッシュのインスタンスを取得する
        AlarmCache cache = AlarmCache.getInstance();

        return cache.getTerminalCommonInfo();
    }
}

/*
 * $Log: AbstractAlarmCacheReader.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing;

import java.util.LinkedList;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.ntt_f.ops.publishing.common.services.station.ThreadPoolManager;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.publishing.common.services.station.AlarmPublisherLockManager;

/**
 * <p>[概 要] 端末配信処理コンポーネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 同期を完全に保つため、必ず各処理の開始時にロックを取得し、</p>
 * <p>        終了時にロックを開放してください。</p>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 戸谷 孝太郎
 * @see AbstractPublishingBC
 */
public final class AlarmPublisherBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmPublisherBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(AlarmPublisherBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "端末配信処理";

    /**
     * 呼び出し元機能IDです。
     */
    public static final String REQUEST_FUNCTION_ID = "REQUEST_FUNCTION_ID";

    /**
     * 配信先振分機能の呼び出し元機能IDです。
     */
    public static final String ALARM_DISPATCHER = "1";

    /**
     * 端末配信機能の呼び出し元機能IDです。
     */
    public static final String ALARM_PUBLISHER = "2";

    /**
     * ロック制御クラスです。
     */
    private AlarmPublisherLockManager lockManager = new AlarmPublisherLockManager();

    /**
     * 警報電文リストです。
     */
    private LinkedList publishAlarmList = new LinkedList();

    /**
    * <p>[概 要] コンストラクタです。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @param context 共有オブジェクト格納オブジェクト
    */
    public AlarmPublisherBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 本オブジェクトのロックを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
    * @throws InterruptedException 割り込み例外が発生した場合
     */
    public void acquire() throws InterruptedException {
        lockManager.acquire();
    }

    /**
     * <p>[概 要] 本オブジェクトのロックを開放します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void release() {
        lockManager.release();
    }

    /**
    * <p>[概 要] 端末配信処理を実行します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @param context 共有オブジェクト格納オブジェクト
    * @throws BusinessComponentException 業務ロジック実行に失敗した場合
    * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
    */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 開始<<<<<<<<");
        }

        // 呼び出し元機能IDを取得
        String processId = (String)context.get(REQUEST_FUNCTION_ID);

        if (MHH.isDebug()) {
            MHH.debug("呼び出し元機能CD = " + processId);
        }

        // 配信先振分コンポーネントから起動された場合
        if (processId.equals(ALARM_DISPATCHER)) {
            receiveMessage(context);

        // 端末配信機能（端末種別単位）から起動された場合
        } else if (processId.equals(ALARM_PUBLISHER)) {
            nextAlarmPublish();
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 終了>>>>>>>>");
        }
    }

    /**
     * <p>[概 要] 配信先振分機能から起動された場合の警報配信処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    public void receiveMessage(BusinessComponentContext context)
            throws BusinessComponentException {

        // 配信警報リストに警報電文を追加
        publishAlarmList.addLast(context);

        if (MHH.isDebug()) {
            MHH.debug("蓄積警報電文数 = " + publishAlarmList.size());
        }

        // 警報配信中で無い場合
        if (publishAlarmList.size() == 1) {
            // 警報を配信
            publish();
        }
    }

    /**
     * <p>[概 要] 端末配信処理に保持された警報電文を配信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    public void nextAlarmPublish()
            throws BusinessComponentException {

        // 警報電文リストより、配信が完了した警報を削除
        publishAlarmList.removeFirst();

        if (MHH.isDebug()) {
            MHH.debug("蓄積警報電文数 = " + publishAlarmList.size());
        }

        // 未配信警報リストに警報がある場合
        if (publishAlarmList.size() > 0) {
            // 警報を配信
            publish();
        }
    }

    /**
     * <p>[概 要] 端末配信スレッドトランザクションに警報の配信を要求します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void publish()
            throws BusinessComponentException {

        // 端末配信スレッドを作成して、スレッドプールに設定
        AlarmPublisherThreadBT threadBT =
                new AlarmPublisherThreadBT((BusinessComponentContext)publishAlarmList.getFirst());
        ThreadPoolManager poolManager = ThreadPoolManager.getInstance();

        try {
            poolManager.putPublishingThread(threadBT);

        } catch (EscapeBusinessComponentException escEx) {
            nextAlarmPublish();
        }
    }

    /**
     * <p>[概 要] 排他機能を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public AlarmPublisherLockManager getLockManager() {
        return lockManager;
    }

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }
}

/*
 * $Log: AlarmPublisherBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

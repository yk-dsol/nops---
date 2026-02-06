package jp.co.ntt_f.ops.mediation.base.services.timer;

import java.util.Map;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.mediation.base.services.eis.mure.MureUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.parts.string.ComwarePrimitiveCheckException;

/**
 * <p>[概 要] ヘルスチェック応答タイマです。</p>
 * <p>[詳 細] ヘルスチェック応答タイマタスクのみをスケジュールするタイマです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class HchkReplyTimer extends AbstractMureTimer {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: HchkReplyTimer.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * このタイマの実行機能名です。
     */
    private static final String FUNCTION_NAME = "ヘルスチェック応答タイマ管理機能";

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static final HchkReplyTimer instance = new HchkReplyTimer();

    /**
     * デバッグログ出力用の Logger です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(HchkReplyTimer.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private HchkReplyTimer() {
    }

    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * @return このクラスのインスタンス
     */
    public static HchkReplyTimer getInstance() {
        return instance;
    }

    /**
     * <p>[概 要] ヘルスチェック応答タイマタスクをスケジュールします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] スケジュールされるタイマタスクの実行時間は現在時刻から
     *            設定ファイルに記述された遅延時間だけ遅延した後の時間です。</p>
     * @param ipAddress MURE/IMRE の IP アドレス
     * @return スケジュールしたヘルスチェック応答タイマタスク
     */
    public HchkReplyTimerTask schedule(String ipAddress) {

        // ヘルスチェック応答タイマタスクを生成する
        HchkReplyTimerTask newTask = new HchkReplyTimerTask(FUNCTION_NAME, ipAddress);

        // ヘルスチェック応答タイマタスクをスケジュールする
        scheduleTask(newTask);

        if (MHH.isDebug()) {
            MHH.debug(MureUtil.editTraceLog(
                MureUtil.REP001, new Object[] {ipAddress, newTask}));
        }

        return newTask;

    }

    /**
     * <p>[概 要] このクラス固有の設定値の妥当性を検証します。</p>
     * <p>[詳 細] このクラス固有の設定値は存在しないので何もしません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param configMap 設定値を格納したマップ
     * @throws ComwarePrimitiveCheckException 不正な設定値を検出した場合
     */
    protected void validateParticularParameters(Map configMap)
        throws ComwarePrimitiveCheckException
    {
    }

    /**
     * <p>[概 要] このクラス固有の設定値を格納したバリューオブジェクトを生成します。</p>
     * <p>[詳 細] このクラス固有の設定値は存在しないのでバリューオブジェクトも
     *            存在しません。このメソッドは常に null を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param configMap 設定値を格納したマップ
     * @return 常に null
     */
    protected IParticularParameters createParticularParameters(Map configMap) {
        return null;
    }

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    protected String getFunctionName() {
        return FUNCTION_NAME;
    }

}

/*
 * $Log: HchkReplyTimer.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

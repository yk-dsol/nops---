package jp.co.ntt_f.ops.publishing.common.services.station;

import java.util.Hashtable;

import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
//CWK2-0049FC2 削除開始
//import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
//CWK2-0049FC2 削除終了
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.concurrent.ThreadChannel;
import jp.co.nttcom.parts.concurrent.ThreadWork;
import jp.co.nttcom.parts.exception.ComwareIllegalArgumentException;
import jp.co.nttcom.parts.exception.ComwareParameterNullException;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;

/**
 * <p>[概 要] スレッドプーリングクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/8/7 CWK2-0049FC2 対応。</p>
 * <p>[履 歴] 2011/7/15 システム正常性監視強化 変更</p>
 * <p>Copyright(c) 2005,2011 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大藪 有理
 * @author 2006/8/7 上間 祐芳 CWK2-0049FC2 メッセージ種別修正
 * @author 2011/7/15 東川佳弘 システム正常性監視強化 変更
 */
public final class ThreadPoolManager {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ThreadPoolManager.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "スレッドプール管理処理";

    /**
     * 最大実行配信スレッド数をパラメータマップから取得するためのキーです。
     */
    public static final String MAX_PUBLISHER_POOLING = "MAX_PUBLISHER_POOLING";

    /**
     * 最大実行初期ロードスレッド数をパラメータマップから取得するためのキーです。
     */
    public static final String FIRST_PRIORITY_MAX_LOADER_POOLING = "FIRST_PRIORITY_MAX_LOADER_POOLING";

    /**
     * 第二優先初期ロードスレッド数をパラメータマップから取得するためのキーです。
     */
    public static final String SECOND_PRIORITY_MAX_LOADER_POOLING = "SECOND_PRIORITY_MAX_LOADER_POOLING";

    /**
     * 第三優先初期ロードスレッド数をパラメータマップから取得するためのキーです。
     */
    public static final String THIRD_PRIORITY_MAX_LOADER_POOLING = "THIRD_PRIORITY_MAX_LOADER_POOLING";

    /**
     * 最低優先初期ロードスレッド数をパラメータマップから取得するためのキーです。
     */
    public static final String LOWEST_PRIORITY_MAX_LOADER_POOLING = "LOWEST_PRIORITY_MAX_LOADER_POOLING";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(ThreadPoolManager.class);

    /**
     * 自身の唯一のインスタンスです。
     */
    private static final ThreadPoolManager instance = new ThreadPoolManager();

    /**
     * 配信処理用スレッドプールです。
     */
    private ThreadChannel publisherPool;

    /**
     * 初期ロード用スレッドプールです。
     */
    private ThreadChannel loaderPool;

    /**
     * 配信処理用スレッドプールの最大数です。
     */
    private int publisherNum;

    /**
     * 最優先初期ロードスレッドプール数です。初期ロード用スレッドプールの最大値でもあります。
     */
    private int firstLoaderNum;

    /**
     * 第二優先初期ロードスレッド数です。
     */
    private int secondLoaderNum;

    /**
     * 第三優先初期ロードスレッド数です。
     */
    private int thirdLoaderNum;

    /**
     * 最低優先初期ロードスレッド数です。
     */
    private int lowestLoaderNum;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private ThreadPoolManager() {
    }

    /**
     * <p>[概 要] インスタンスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return スレッドプーリングクラスインスタンス
     */
    public static ThreadPoolManager getInstance() {
        return instance;
    }

    /**
     * <p>[機 能] スレッドプールの初期処理を行います。</p>
     * <p>[説 明] 配信処理のプールを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param args 初期処理に与えられるパラメータを格納した Hashtable
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    public void initialize(Hashtable args) throws ComwareAppInitFinException {

        publisherNum = Integer.parseInt((String)args.get(MAX_PUBLISHER_POOLING));
        firstLoaderNum = Integer.parseInt((String)args.get(FIRST_PRIORITY_MAX_LOADER_POOLING));
        secondLoaderNum = Integer.parseInt((String)args.get(SECOND_PRIORITY_MAX_LOADER_POOLING));
        thirdLoaderNum = Integer.parseInt((String)args.get(THIRD_PRIORITY_MAX_LOADER_POOLING));
        lowestLoaderNum = Integer.parseInt((String)args.get(LOWEST_PRIORITY_MAX_LOADER_POOLING));

        try {
            publisherPool = new ThreadChannel(publisherNum);
            publisherPool.execute();
            if (MHH.isDebug()) {
                MHH.debug("端末配信スレッドプールを最大スレッド数" + publisherNum + "で起動しました。");
            }

            loaderPool = new ThreadChannel(firstLoaderNum);
            loaderPool.execute();
            if (MHH.isDebug()) {
                MHH.debug("初期ロードスレッドプールを最大スレッド数" + firstLoaderNum + "で起動しました。");
            }

        } catch (ComwareIllegalArgumentException e) {
            throw new ComwareAppInitFinException(e);
        }

    }

    /**
     * <p>[機 能] スレッドプールの終了処理を行います。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void terminate() {

        publisherPool.shutdownNow();
        if (MHH.isDebug()) {
            MHH.debug("端末配信スレッドプールを終了しました。");
        }

        loaderPool.shutdownNow();
        if (MHH.isDebug()) {
            MHH.debug("初期ロードスレッドプールを終了しました。");
        }

    }

    /**
     * <p>[概 要] 配信処理をキューに登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param work 配信処理
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    public void putPublishingThread(ThreadWork work) throws EscapeBusinessComponentException {
        try {
            publisherPool.put(work);
        // workがnullの場合
        } catch (ComwareParameterNullException e) {
            //CWK2-0049FC2 修正開始
//            writeErrorLog("LB02004", e);
            if (MHH.isDebug()) {
                MHH.debug("配信処理をキューに登録失敗");
            }
            writeFatalErrorLog("LB02004", e);
            //CWK2-0049FC2 修正終了
            throw new EscapeBusinessComponentException();
        // スレッドプール終了処理による割り込みが発生した場合
        } catch (InterruptedException e) {
        }

    }

    /**
     * <p>[概 要] 初期ロード処理をキューに登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param work 初期ロード処理
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    public void putLoaderThread(ThreadWork work) throws EscapeBusinessComponentException {
        try {
            loaderPool.put(work);
        // workがnullの場合
        } catch (ComwareParameterNullException e) {
            //CWK2-0049FC2 修正開始
//            writeErrorLog("LB02004", e);
            if (MHH.isDebug()) {
                MHH.debug("初期ロード処理をキューに登録失敗");
            }
            writeFatalErrorLog("LB02004", e);
            //CWK2-0049FC2 修正終了
            throw new EscapeBusinessComponentException();
        // スレッドプール終了処理による割り込みが発生した場合
        } catch (InterruptedException e) {
        }

    }

    /**
     * <p>[概 要] 最優先初期ロードスレッドプール数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最優先初期ロードスレッドプール数
     */
    public int getFirstLoaderNum() {
        return firstLoaderNum;
    }

    /**
     * <p>[概 要] 第二優先初期ロードスレッドプール数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 第二優先初期ロードスレッドプール数
     */
    public int getSecondLoaderNum() {
        return secondLoaderNum;
    }

    /**
     * <p>[概 要] 第三優先初期ロードスレッドプール数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 第三優先初期ロードスレッドプール数
     */
    public int getThirdLoaderNum() {
        return thirdLoaderNum;
    }

    /**
     * <p>[概 要] 最低優先初期ロードスレッドプール数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最低優先初期ロードスレッドプール数
     */
    public int getLowestLoaderNum() {
        return lowestLoaderNum;
    }

    /**
     * <p>[概 要] 致命的エラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージID
     * @param e 処理対象となる例外
     */
    //CWK2-0047FC2 修正開始
//    public void writeErrorLog(String messageId, Throwable e) {
    public void writeFatalErrorLog(String messageId, Throwable e) {
    //CWK2-0047FC2 修正終了
        //CWK2-0047FC2 修正開始
//        ErrorLogHelper logHelper = new ErrorLogHelper();
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        //CWK2-0047FC2 修正終了
        logHelper.setExecutorName(getFunctionName());
        logHelper.setMessageId(messageId);
        logHelper.setException(e);
        logHelper.writeLog();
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

    /**
     * <p>[概 要] 配信処理用スレッドプールにおける「キューに登録されている仕事の数」を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] ThreadChannel#getPoolSize() の委譲メソッドです。</p>
     * <p>[履 歴] 2011/7/15 システム正常性監視強化 追加</p>
     * @return キューに登録されている仕事の数
     * @see jp.co.nttcom.parts.concurrent.ThreadChannel#getPoolSize()
     */
    public int getPublisherPoolSize() {
        return publisherPool.getPoolSize();
    }

}

/*
 * $Log: ThreadPoolManager.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
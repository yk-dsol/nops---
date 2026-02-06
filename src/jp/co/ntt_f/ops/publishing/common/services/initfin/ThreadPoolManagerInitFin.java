package jp.co.ntt_f.ops.publishing.common.services.initfin;

import java.util.Hashtable;

import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.InputChecker;
import jp.co.ntt_f.ops.publishing.common.services.station.ThreadPoolManager;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;
import jp.co.nttcom.raspberry.services.control.IRaspberryInitializer;
import jp.co.nttcom.raspberry.services.control.IRaspberryFinalizer;

/**
 * <p>[概 要] スレッドプールの初期処理、終了処理を行うクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大藪 有理
 */
public final class ThreadPoolManagerInitFin implements IRaspberryInitializer, IRaspberryFinalizer {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ThreadPoolManagerInitFin.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "スレッドプール初期終了処理";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(ThreadPoolManagerInitFin.class);

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param args 初期処理に与えられるパラメータを格納した Hashtable
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    public void initialize(Hashtable args) throws ComwareAppInitFinException {

        if (MHH.isDebug()) {
            MHH.debug("スレッドプール初期処理開始");
        }

        validateInitParams(args);

        ThreadPoolManager poolManager = ThreadPoolManager.getInstance();
        poolManager.initialize(args);

        if (MHH.isDebug()) {
            MHH.debug("スレッドプール初期処理終了");
        }

    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param args 終了処理に与えられるパラメータを格納した Hashtable
     * @throws ComwareAppInitFinException 終了処理に失敗した場合
     */
    public void terminate(Hashtable args) throws ComwareAppInitFinException {

        if (MHH.isDebug()) {
            MHH.debug("スレッドプール終了処理開始");
        }

        ThreadPoolManager poolManager = ThreadPoolManager.getInstance();
        poolManager.terminate();

        if (MHH.isDebug()) {
            MHH.debug("スレッドプール終了処理終了");
        }

    }

    /**
     * <p>[概 要] 初期処理に与えられたパラメータを検証します。</p>
     * <p>[詳 細] パラメータについてはクラス説明を参照して下さい。</p>
     * <p>[備 考] 特にありません。</p>
     * @param args 初期処理に与えられるパラメータを格納した Hashtable
     * @throws ComwareAppInitFinException 不正なパラメータを検出した場合
     */
    private void validateInitParams(Hashtable args) throws ComwareAppInitFinException {

        String param = (String)args.get(ThreadPoolManager.MAX_PUBLISHER_POOLING);

        if (MHH.isDebug()) {
            MHH.debug("端末配信機能最大スレッド数：" + param);
        }

        if (!InputChecker.necessityCheck(param)) {
            writeFatalErrorLog("LB02001", new String[]{ThreadPoolManager.MAX_PUBLISHER_POOLING});
            throw new ComwareAppInitFinException(getFunctionName() + " is failed");
        }
        if (!InputChecker.numericCheck(param)) {
            writeFatalErrorLog("LB02002", new String[]{ThreadPoolManager.MAX_PUBLISHER_POOLING});
            throw new ComwareAppInitFinException(getFunctionName() + " is failed");
        }
        if (Integer.parseInt(param) <= 0) {
            writeFatalErrorLog("LB02002", new String[]{ThreadPoolManager.MAX_PUBLISHER_POOLING});
            throw new ComwareAppInitFinException(getFunctionName() + " is failed");
        }

        param = (String)args.get(ThreadPoolManager.FIRST_PRIORITY_MAX_LOADER_POOLING);

        if (MHH.isDebug()) {
            MHH.debug("初期ロード実行機能最優先スレッド数：" + param);
        }

        if (!InputChecker.necessityCheck(param)) {
            writeFatalErrorLog("LB02001", new String[]{ThreadPoolManager.FIRST_PRIORITY_MAX_LOADER_POOLING});
            throw new ComwareAppInitFinException(getFunctionName() + " is failed");
        }
        if (!InputChecker.numericCheck(param)) {
            writeFatalErrorLog("LB02002", new String[]{ThreadPoolManager.FIRST_PRIORITY_MAX_LOADER_POOLING});
            throw new ComwareAppInitFinException(getFunctionName() + " is failed");
        }
        if (Integer.parseInt(param) <= 0) {
            writeFatalErrorLog("LB02002", new String[]{ThreadPoolManager.FIRST_PRIORITY_MAX_LOADER_POOLING});
            throw new ComwareAppInitFinException(getFunctionName() + " is failed");
        }
        int firstCnt = Integer.parseInt(param);

        param = (String)args.get(ThreadPoolManager.SECOND_PRIORITY_MAX_LOADER_POOLING);

        if (MHH.isDebug()) {
            MHH.debug("初期ロード実行機能第二優先スレッド数：" + param);
        }

        if (!InputChecker.necessityCheck(param)) {
            writeFatalErrorLog("LB02001", new String[]{ThreadPoolManager.SECOND_PRIORITY_MAX_LOADER_POOLING});
            throw new ComwareAppInitFinException(getFunctionName() + " is failed");
        }
        if (!InputChecker.numericCheck(param)) {
            writeFatalErrorLog("LB02002", new String[]{ThreadPoolManager.SECOND_PRIORITY_MAX_LOADER_POOLING});
            throw new ComwareAppInitFinException(getFunctionName() + " is failed");
        }
        if (Integer.parseInt(param) <= 0) {
            writeFatalErrorLog("LB02002", new String[]{ThreadPoolManager.SECOND_PRIORITY_MAX_LOADER_POOLING});
            throw new ComwareAppInitFinException(getFunctionName() + " is failed");
        }
        int secondCnt = Integer.parseInt(param);

        param = (String)args.get(ThreadPoolManager.THIRD_PRIORITY_MAX_LOADER_POOLING);

        if (MHH.isDebug()) {
            MHH.debug("初期ロード実行機能第三優先スレッド数：" + param);
        }

        if (!InputChecker.necessityCheck(param)) {
            writeFatalErrorLog("LB02001", new String[]{ThreadPoolManager.THIRD_PRIORITY_MAX_LOADER_POOLING});
            throw new ComwareAppInitFinException(getFunctionName() + " is failed");
        }
        if (!InputChecker.numericCheck(param)) {
            writeFatalErrorLog("LB02002", new String[]{ThreadPoolManager.THIRD_PRIORITY_MAX_LOADER_POOLING});
            throw new ComwareAppInitFinException(getFunctionName() + " is failed");
        }
        if (Integer.parseInt(param) <= 0) {
            writeFatalErrorLog("LB02002", new String[]{ThreadPoolManager.THIRD_PRIORITY_MAX_LOADER_POOLING});
            throw new ComwareAppInitFinException(getFunctionName() + " is failed");
        }
        int thirdCnt = Integer.parseInt(param);

        param = (String)args.get(ThreadPoolManager.LOWEST_PRIORITY_MAX_LOADER_POOLING);

        if (MHH.isDebug()) {
            MHH.debug("初期ロード実行機能最低優先スレッド数：" + param);
        }

        if (!InputChecker.necessityCheck(param)) {
            writeFatalErrorLog("LB02001", new String[]{ThreadPoolManager.LOWEST_PRIORITY_MAX_LOADER_POOLING});
            throw new ComwareAppInitFinException(getFunctionName() + " is failed");
        }
        if (!InputChecker.numericCheck(param)) {
            writeFatalErrorLog("LB02002", new String[]{ThreadPoolManager.LOWEST_PRIORITY_MAX_LOADER_POOLING});
            throw new ComwareAppInitFinException(getFunctionName() + " is failed");
        }
        if (Integer.parseInt(param) <= 0) {
            writeFatalErrorLog("LB02002", new String[]{ThreadPoolManager.LOWEST_PRIORITY_MAX_LOADER_POOLING});
            throw new ComwareAppInitFinException(getFunctionName() + " is failed");
        }
        int lowestCnt = Integer.parseInt(param);

        if (!(lowestCnt <= thirdCnt && thirdCnt <= secondCnt && secondCnt <= firstCnt)) {
            writeFatalErrorLog("LB02005", null);
            throw new ComwareAppInitFinException(getFunctionName() + " is failed");
        }
    }

    /**
     * <p>[概 要] システム異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージID
     * @param messageValues メッセージのプレースホルダに埋め込む値の配列
     */
    private void writeFatalErrorLog(String messageId, String[] messageValues) {
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(getFunctionName());
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(messageValues);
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

}

/*
 * $Log: ThreadPoolManagerInitFin.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
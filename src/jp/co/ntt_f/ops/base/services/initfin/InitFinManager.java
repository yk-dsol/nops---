package jp.co.ntt_f.ops.base.services.initfin;

import java.util.List;

import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;
import jp.co.nttcom.raspberry.services.control.IRaspberryFinalizer;
import jp.co.nttcom.raspberry.services.control.IRaspberryInitializer;

import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;

/**
 * <p>[概 要] 初期処理、および終了処理の実行を管理します。</p>
 * <p>[詳 細] 設定ファイルの内容に従って初期処理、および終了処理を実行します。
 *            実行順序については、初期処理は設定ファイルの init-fin 要素の
 *            定義順とし、終了処理はその逆とします。</p>
 * <p>[備 考] 初期処理、および終了処理は繰り返し実行できますが、基本的にこのクラスは
 *            初期処理が Java VM の起動時、終了処理が Java VM の終了時にのみ実行される
 *            ことを想定して実装されている点に注意して下さい。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] CWK2-0187PT2 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 * @author 2006/06/19 重井 真 CWK2-0187PT2 バグ対応
 * @see jp.co.ntt_f.ops.base.services.initfin.InitFinConfigLoader
 * @see jp.co.ntt_f.ops.base.services.initfin.InitFinConfigHandler
 */
public final class InitFinManager {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InitFinManager.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static final InitFinManager instance = new InitFinManager();

    /**
     * 設定ファイルの解析結果を格納するリストです。
     */
    private List initFinInfoList;

    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    public static InitFinManager getInstance() {
        return instance;
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 外部からのインスタンス化を禁止します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private InitFinManager() {
    }

    /**
     * <p>[概 要] 初期処理、終了処理の実行準備を行います。</p>
     * <p>[詳 細] 設定ファイルの読み込みと解析を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param configLoader 設定ファイルの読み込みと解析を行うオブジェクト
     * @throws ComwareAppInitFinException 設定ファイルの読み込み、または解析に失敗した場合
     */
    public void setUp(InitFinConfigLoader configLoader)
        throws ComwareAppInitFinException
    {

        List list = configLoader.loadConfig();

        String className = null;
        Object initializer = null;
        Object finalizer = null;

        try {
            int size = list.size();

            for (int i = 0; i < size; i++) {
                InitFinInfo info = (InitFinInfo)list.get(i);

                initializer = null;
                finalizer = null;

                if (info.containsInitializer()) {
                    className = info.getInitializerClassName();
                    initializer = createObject(className);
                }

                if (info.containsFinalizer()) {
                    className = info.getFinalizerClassName();
                    finalizer = createObject(className);
                }

                info.setInitializer((IRaspberryInitializer)initializer);
                info.setFinalizer((IRaspberryFinalizer)finalizer);
            }
        } catch (ClassCastException ccEx) {
            throw new ComwareAppInitFinException(ccEx, "Make sure implements "
                + "IRaspberryInitializer/IRaspberryFinalizer in " + className);
        }

        initFinInfoList = list;

    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 設定ファイルの init-fin 要素の定義順で初期処理を実行します。</p>
     * <p>[備 考] setUp メソッドによる実行準備が行われていない場合は例外をスローします。</p>
     * @throws ComwareAppInitFinException 実行準備が行われていない、初期処理が実行
     *         できない、初期処理の実行に失敗したのいずれかの場合
     */
    public void runInitializer() throws ComwareAppInitFinException {

        if (initFinInfoList == null) {
            throw new ComwareAppInitFinException(
                "Make sure this.setUp already invoked");
        }

        int size = initFinInfoList.size();

        for (int i = 0; i < size; i++) {
            InitFinInfo info = (InitFinInfo)initFinInfoList.get(i);

            if (info.containsInitializer()) {
                IRaspberryInitializer initializer = info.getInitializer();
                initializer.initialize(info.getInitializerParameters());
                //CWK2-0187PT2 削除行
                //info.markInitializerExecution();
            }

            //CWK2-0187PT2 追加行
            info.markInitializerExecution();
        }

    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>設定ファイルの init-fin 要素の定義順の逆で終了処理を実行します。</li>
     * <li>終了処理は初期処理の実行結果に基づいて実行されます。
     *     一連の初期処理を実行する過程で例外がスローされ、初期処理の実行が
     *     中止されている場合は、正常終了した初期処理に対応する終了処理だけが
     *     実行されるよう調整します。</li>
     * </ol>
     * <p>[備 考] (以下を参照)</p>
     * <ol type="1">
     * <li>setUp メソッドによる実行準備が行われていない場合は例外をスローします。</li>
     * <li>終了処理が例外をスローしてもシステム異常ログを出力して処理を継続します。</li>
     * </ol>
     * @throws ComwareAppInitFinException 実行準備が行われていない場合
     */
    public void runFinalizer() throws ComwareAppInitFinException {

        if (initFinInfoList == null) {
            throw new ComwareAppInitFinException(
                "Make sure this.setUp already invoked");
        }

        for (int i = initFinInfoList.size() - 1; i >= 0; i--) {
            InitFinInfo info = (InitFinInfo)initFinInfoList.get(i);

            if (info.containsFinalizer()) {
                //CWK2-0187PT2 修正行
                //if (info.containsInitializer() && !info.wasInitializerExecuted()) {
                if (!info.wasInitializerExecuted()) {
                    continue;
                }

                IRaspberryFinalizer finalizer = info.getFinalizer();

                try {
                    finalizer.terminate(info.getFinalizerParameters());
                } catch (ComwareAppInitFinException finEx) {
                    FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                    logHelper.setExecutorName(
                        AdhocConfigMap.get(AdhocConfigMapKeys.BASE_FUNCTION_NAME));
                    logHelper.setUserId(
                            AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
                    logHelper.setMessageId("LZ00104");
                    logHelper.setException(finEx);
                    logHelper.writeLog();
                }

                info.resetInitializerExecution();
            }
        }

    }

    /**
     * <p>[概 要] 指定されたクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param className クラス名
     * @return 生成したインスタンス
     * @throws ComwareAppInitFinException インスタンスの生成に失敗した場合
     */
    private Object createObject(String className) throws ComwareAppInitFinException {

        Class clazz = null;
        Object obj = null;

        try {
            clazz = Class.forName(className);
            obj = clazz.newInstance();
        } catch (ClassNotFoundException cnfEx) {
            throw new ComwareAppInitFinException(
                cnfEx, "No such class (" + className + ")");
        } catch (InstantiationException insEx) {
            throw new ComwareAppInitFinException(
                insEx, "Could not instantiate " + className);
        } catch (IllegalAccessException iaEx) {
            throw new ComwareAppInitFinException(
                iaEx, "Could not instantiate " + className);
        }

        return obj;

    }

}

/*
 * $Log: InitFinManager.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

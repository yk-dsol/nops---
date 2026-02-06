package jp.co.ntt_f.ops.base.bizcomponent;

import java.net.MalformedURLException;
import java.rmi.NotBoundException;
import java.rmi.Remote;
import java.rmi.RemoteException;
//CWK2-0039SP 追加行
import java.util.Iterator;

import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderIpAddress;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.services.eis.CommonEisManager;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;
import jp.co.nttcom.raspberry.integration.systemconnection.outbound.simple.ISimpleEisConnection;

//CWK2-0039SP 追加開始
import jp.co.ntt_f.ops.base.util.log.ILogTraceKeyGetter;
import jp.co.ntt_f.ops.base.util.log.LogTraceKeyHolder;
//CWK2-0039SP 追加終了

/**
 * <p>[概 要] コンポーネントの抽象クラスです。</p>
 * <p>[詳 細] Templete Methodパターンを使用しておりフロー制御を行い<br>
 *            以下の順に処理を実行します。<br>
 *            １．初期処理    【実装任意】<br>
 *            ２．入力チェック【実装任意】<br>
 *            ３．業務ロジック【実装必須】<br>
 *            ４．例外時処理  【実装任意】<br>
 *            ５．終了処理    【実装任意】<br>
 *            サブクラスは業務ロジックは実装必須でその他は任意になっています。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] CWK2-0039SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 友彦
 * @author 2006/04/11 重井 真 CWK2-0039SP ログ改善
 */
public abstract class AbstractBusinessComponent implements IBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractBusinessComponent.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 共有オブジェクト格納オブジェクトです。
     */
    private BusinessComponentContext businessComponentContext = null;

    //CWK2-0039SP 追加開始
    /**
     * ログトレースキーです。
     */
    private String logTraceKey = null;
    //CWK2-0039SP 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AbstractBusinessComponent() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public AbstractBusinessComponent(BusinessComponentContext context) {
        this.businessComponentContext = context;
    }

    /**
     * <p>[概 要] コンポーネントを実行します。</p>
     * <p>[詳 細] コンポーネントの処理を制御します。</p>
     * <p>[備 考] 基本はシナリオノードで使用します。</p>
     * @throws BusinessComponentException コンポーネントの実行に失敗した場合
     * @throws EscapeBusinessComponentException コンポーネントの実行に失敗した場合
     */
    public final void action()
        throws BusinessComponentException, EscapeBusinessComponentException {

        try {
            //CWK2-0039SP 追加行
            cacheLogTraceKey();

            // 初期処理
            init(businessComponentContext);

            // 入力チェック
            validate(businessComponentContext);

            // 処理実行
            doMain(businessComponentContext);

        } catch (BusinessComponentException e) {

            // 例外受取時処理
            doCatch(businessComponentContext, e);

            throw e;

        } catch (EscapeBusinessComponentException e) {

            // 例外受取時処理
            doCatch(businessComponentContext, e);

            throw e;

        } catch (Exception e) {

            // 例外受取時処理
            doCatch(businessComponentContext, e);

            throw new BusinessComponentException(e.getMessage(), e);

        } finally {
            // 終了処理
            fin(businessComponentContext);
        }

    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必要に応じて実装して下さい。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {
        //
    }

    /**
     * <p>[概 要] 入力チェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必要に応じて実装して下さい。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 入力チェック実行に失敗した場合
     * @throws EscapeBusinessComponentException 入力チェック実行に失敗した場合
     */
    protected void validate(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {
        // 入力チェックがあれば・・・
    }

    /**
     * <p>[概 要] 業務ロジックを実行します。</p>
     * <p>[詳 細] １メソッドになっている為、処理が複雑であれば、サブクラスにて<br>
     *            メソッドの細分化を行って下さい。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected abstract void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException;

    /**
     * <p>[概 要] 例外発生時の処理を実行します。</p>
     * <p>[詳 細] 例外発生時の処理を行います。</p>
     * <p>[備 考] 必要に応じて実装して下さい。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param e Exceptionから派生した例外
     * @throws BusinessComponentException 例外発生時処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 例外発生時処理の実行に失敗した場合
     */
    protected void doCatch(BusinessComponentContext context, Exception e)
        throws BusinessComponentException, EscapeBusinessComponentException {
    }

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必要に応じて実装して下さい。<br>
     *            例外出力を行う場合は、原因が特定できるログ出力を行って下さい。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {
        // 資源解放・・・・
    }

    /**
     * <p>[概 要] ビジネスコンポーネントコンテキストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビジネスコンポーネントコンテキスト
     */
    public BusinessComponentContext getBusinessComponentContext() {
        return this.businessComponentContext;
    }

    /**
     * <p>[概 要] ビジネスコンポーネントコンテキストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context ビジネスコンポーネントコンテキスト
     */
    public void setBusinessComponentContext(BusinessComponentContext context) {
        this.businessComponentContext = context;
    }

    /**
     * <p>[概 要] ログトレースキーを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0039SP 対応により追加。</p>
     * @return ログトレースキー
     */
    public final String getLogTraceKey() {
        return logTraceKey;
    }

    /**
     * <p>[概 要] ログトレースキーを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0039SP 対応により追加。</p>
     * @param newLogTraceKey ログトレースキー
     */
    protected final void setLogTraceKey(String newLogTraceKey) {
        logTraceKey = newLogTraceKey;
    }

    /**
     * <p>[概 要] 一時パスでのEISメッセージ送信。</p>
     * <p>[詳 細] 送信電文に総電文長と送信元IPアドレスの設定。
     *            クライントIDは各ノードでオーバライドした抽象コンポーネント
     *            で設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ipAddress 送信先IPアドレス
     * @param message Eisメッセージ
     * @throws ComwareEisConnectionException メッセージ送信に失敗した場合
     */
    protected void sendMessage(String ipAddress, AbstractNodeMessage message)
        throws ComwareEisConnectionException
    {

        //CWK2-0039SP 追加開始
        // 送信元IPアドレス
        message.setSenderIpAddress(
            new SenderIpAddress(AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS)));
        // ログトレースキー
        message.setLogTraceKey(logTraceKey);
        // 総電文長
        message.refreshMessageLength();
        //CWK2-0039SP 追加終了

        if (AdhocConfigMap.isNodeOffline()) {
            MessageHandlingHelper logger
                = MessageHandlerUtil.getMessageHandlingHelper(this.getClass());
            logger.debug("invoked sendMessage. message = [" + message.toString() + "]");
            return;
        }

        //CWK2-0039SP 削除開始
        // 送信元IPアドレス
        //message.setSenderIpAddress(
        //    new SenderIpAddress(AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS)));
        // 総電文長
        //message.refreshMessageLength();
        //CWK2-0039SP 削除終了

        CommonEisManager em = CommonEisManager.getInstance();

        // 設定ファイルに設定するコネクションファクトリ名はIPアドレスとする。
        String cfName = ipAddress;
        ISimpleEisConnection simpleConn = null;

        // 発呼コネクション取得に失敗した場合はリトライする
        for (int i = 1; i <= 2; i++) {
            try {
                simpleConn = em.getOutboundConnection(cfName);
                break;
            } catch (ComwareEisConnectionException connEx) {
                if (i == 2) {
                    throw connEx;
                }
            }
        }

        try {
            // メッセージ送信
            simpleConn.send(message);
        } finally {
            simpleConn.disconnect();
        }

    }

    /**
     * <p>[概 要] RmiでSophia側のクラスのインスタンスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bindName リモートオブジェクトのバインド名
     * @return リモートオブジェクト
     * @throws BusinessComponentException リモートオブジェクトの取得に失敗した場合
     */
    protected Remote getRemoteObject(String bindName) throws BusinessComponentException {

        String host = AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS);
        String port = AdhocConfigMap.get(AdhocConfigMapKeys.SOPHIA_RMI_PORT);

        System.setSecurityManager(new java.rmi.RMISecurityManager());

        StringBuffer buffer = new StringBuffer();
        buffer.append("rmi://").
            append(host).append(":").append(port).append("/").append(bindName);

        Remote obj = null;
        try {
            obj = java.rmi.Naming.lookup(buffer.toString());
        } catch (MalformedURLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (RemoteException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (NotBoundException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        return obj;

    }

    /**
     * <p>[概 要] ログトレースキーをキャッシュします。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>コンテキストにログトレースキーが設定されている場合はコンテキストから
     *     取得したログトレースキーをそのままキャッシュします。</li>
     * <li>コンテキストにログトレースキーが設定されていない場合は
     *     現在コンテキストに設定されている値を順次参照し、最初に発見した
     *     ILogTraceKeyGetter オブジェクトからログトレースキーを取得して
     *     キャッシュします。</li>
     * <li>上記のいずれにおいてもログトレースキーを取得できない場合は
     *     何もキャッシュしません。</li>
     * </ol>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0039SP 対応により追加。</p>
     */
    protected void cacheLogTraceKey() {

        String currentLogTraceKey = (String)businessComponentContext.get(LOG_TRACE_KEY);

        if (currentLogTraceKey == null) {
            // スレッドに関連付けてキャッシュしているログトレースキーをいったんクリアする
            LogTraceKeyHolder.set(null);

            Iterator it = businessComponentContext.values().iterator();
            String newLogTraceKey = null;

            // コンテキストに設定されている ILogTraceKeyGetter オブジェクトから
            // ログトレースキーを取得する
            while (it.hasNext() && (newLogTraceKey == null)) {
                Object o = it.next();

                if (o instanceof ILogTraceKeyGetter) {
                    newLogTraceKey = ((ILogTraceKeyGetter)o).getLogTraceKey();
                }
            }

            if (newLogTraceKey != null) {
                // コンテキストにログトレースキーを設定する。
                // これによってビジネスコンポーネントからビジネスコンポーネントを
                // 実行した場合にはコンテキストに設定されているログトレースキーを
                // そのままキャッシュするようにする
                businessComponentContext.put(LOG_TRACE_KEY, newLogTraceKey);

                // ログトレースキーをスレッドに関連付けてキャッシュする。
                // これによってビジネスコンポーネントへの参照を持たないクラスでも
                // 現在のログトレースキーを取得できるようにする。
                //（主にタイムアウト電文向けの措置）
                // なお、この分岐でログトレースキー
                LogTraceKeyHolder.set(newLogTraceKey);

                // 取得したログトレースキーを内部にキャッシュする
                logTraceKey = newLogTraceKey;
            }
        } else {
            // コンテキストにログトレースキーが設定されている場合はその内容を
            // そのままキャッシュする。なお、コンテキストにログトレースキーを
            // 設定する時点ですでにスレッドに関連付けてログトレースキーを
            // キャッシュしているので、ログトレースキーをスレッドに関連付けて
            // キャッシュすることはしない
            logTraceKey = currentLogTraceKey;
        }

    }

}

/*
 * $Log: AbstractBusinessComponent.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

package jp.co.ntt_f.ops.base.services.initfin;

import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map.Entry;

import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;
import jp.co.nttcom.raspberry.services.control.IRaspberryFinalizer;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.services.event.bizcomponent.common.GekijinFlgGetBT;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.LogUtil;
import jp.co.ntt_f.ops.base.util.log.ServerExecutionLogHelper;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 終了処理でビジネスコンポーネントを実行するためのヘルパークラスです。</p>
 * <p>[詳 細] (以下を参照)</p>
 * <ol type="1">
 * <li>指定されたビジネスコンポーネントのインスタンスを生成します。</li>
 * <li>コンテキストを生成し、初期設定を行います。</li>
 * <li>コンテキストを指定してビジネスコンポーネントを実行します。</li>
 * </ol>
 * <p><b>パラメータ</b></p>
 * <table border="1">
 *     <tr>
 *         <th>パラメータ名</th>
 *         <th>必須／任意</th>
 *         <th>パラメータ内容</th>
 *     <tr>
 *         <td>TARGET_CLASS</td>
 *         <td width="10%" align="center">必須</td>
 *         <td>実行するビジネスコンポーネントのクラス名です。</td>
 *     </tr>
 *     <tr>
 *         <td><i>optional parameter(s)</i></td>
 *         <td width="10%" align="center">任意</td>
 *         <td>ビジネスコンポーネントに与えたい任意のパラメータです。
 *             このキーと値のマッピングはそのままコンテキストにコピーされます。
 *             個数に関しての制限は特にありません。
 *         </td>
 *     </tr>
 * </table>
 * <p><b>コンテキストについて</b></p>
 * <p>以下の値についてはこのクラスで自動的にコンテキストへ設定します。</p>
 * <table border="1">
 *     <tr>
 *         <th>キー</th>
 *         <th>値</th>
 *     <tr>
 *         <td>IBusinessComponent.OPC_SBT_CD_KEY</td>
 *         <td>自 OPC の東西 OPC 識別 CD です。
 *             ただし、コンテキストにはプリミティブを設定できないので
 *             java.lang.Integer でラップして設定します。
 *         </td>
 *     </tr>
 *     <tr>
 *         <td>IBusinessComponent.HOST_ADDRESS_KEY</td>
 *         <td>自ホストの IP アドレスです。</td>
 *     </tr>
 *     <tr>
 *         <td>IBusinessComponent.SERVER_SBT_KEY</td>
 *         <td>自ホストのサーバ種別です。</td>
 *     </tr>
 *     <tr>
 *         <td>IBusinessComponent.GEKIJIN_FLG_KEY</td>
 *         <td>東西 OPC 状態テーブルから取得した激甚状態です。
 *             ただし、コンテキストにはプリミティブを設定できないので
 *             java.lang.Integer でラップして設定します。
 *         </td>
 *     </tr>
 * </table>
 * <p><b>例外処理について</b></p>
 * <ol type="1">
 * <li>ビジネスコンポーネントが例外をスローした場合、このクラスでシステム異常ログを
 *     出力します。これは通常の業務処理でビジネスコンポーネントが例外をスローした場合の
 *     システム異常ログと同じ内容を出力するためです。</li>
 * <li>上記でシステム異常ログを出力した場合であっても InitFinManager へ例外をスロー
 *     するため、二重にシステム異常ログが出力されますが特にこれを回避しない点に
 *     注意して下さい。</li>
 * </ol>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスを安全に並行して使用するためには
 *            外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] CWK2-0187PT2 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/06/20 重井 真 初版
 */
public final class BCInvocationFinalizer implements IRaspberryFinalizer {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BCInvocationFinalizer.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "終了処理";

    /**
     * パラメータマップからクラス名を取得するためのキーです。
     */
    private static final String TARGET_CLASS = "TARGET_CLASS";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public BCInvocationFinalizer() {
    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] パラメータに指定されたビジネスコンポーネントを実行します。</p>
     * <p>[備 考] 詳細はクラス説明を参照して下さい。</p>
     * @param args 終了処理に与えられたパラメータを格納した Hashtable
     * @throws ComwareAppInitFinException 終了処理の実行に失敗した場合
     */
    public void terminate(Hashtable args) throws ComwareAppInitFinException {

        // InitFinManager によって自動設定される CONFIG_PATH は不要なので削除する
        args.remove(CONFIG_PATH_KEY);

        // クラス名も取得してしまえば不要となるので remove メソッドで値を取得する
        String className = (String)args.remove(TARGET_CLASS);

        if ((className == null) || (className.length() == 0)) {
            throw new ComwareAppInitFinException(TARGET_CLASS + " is not omissible");
        }

        IBusinessComponent bc = createBusinessComponent(className);

        BusinessComponentContext context = createBusinessComponentContext(args);

        bc.setBusinessComponentContext(context);

        executeBusinessComponent(bc);

    }

    /**
     * <p>[概 要] 指定されたビジネスコンポーネントのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param className ビジネスコンポーネントのクラス名
     * @return 生成したインスタンス
     * @throws ComwareAppInitFinException インスタンスの生成に失敗した場合
     */
    private IBusinessComponent createBusinessComponent(String className)
        throws ComwareAppInitFinException
    {

        IBusinessComponent bc = null;

        try {
            Class clazz = Class.forName(className);
            bc = (IBusinessComponent)clazz.newInstance();
        } catch (ClassNotFoundException notFoundEx) {
            throw new ComwareAppInitFinException(
                notFoundEx, "No such class (" + className + ")");
        } catch (ClassCastException castEx) {
            throw new ComwareAppInitFinException(
                castEx, className + " must implement " + IBusinessComponent.class.getName());
        } catch (Exception ex) {
            throw new ComwareAppInitFinException(
                ex, "Could not instantiate " + className);
        }

        return bc;

    }

    /**
     * <p>[概 要] ビジネスコンポーネントのコンテキストを生成します。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>以下の値をコンテキストに設定します。</li>
     * <ul>
     * <li>自 OPC の東西 OPC 識別 CD</li>
     * <li>自ホストの IP アドレス</li>
     * <li>自ホストの サーバ種別</li>
     * <li>東西 OPC 状態テーブルの激甚状態</li>
     * </ul>
     * <li>終了処理に与えられたパラメータを全てコンテキストに設定します。</li>
     * </ol>
     * <p>[備 考] 特にありません。</p>
     * @param args 終了処理に与えられたパラメータを格納した Hashtable
     * @return 生成したコンテキスト
     * @throws ComwareAppInitFinException 激甚状態の取得に失敗した場合
     */
    private BusinessComponentContext createBusinessComponentContext(Hashtable args)
        throws ComwareAppInitFinException
    {

        BusinessComponentContext context = new BusinessComponentContext();

        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        Integer opcSbtCd = new Integer(dscProxy.getPrimaryOpcSbtCd());

        String hostAddress = AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS);
        String serverSbt = AdhocConfigMap.get(AdhocConfigMapKeys.SERVER_SBT);

        Integer gekijinFlg = getGekijinFlg();

        context.put(IBusinessComponent.OPC_SBT_CD_KEY, opcSbtCd);
        context.put(IBusinessComponent.HOST_ADDRESS_KEY, hostAddress);
        context.put(IBusinessComponent.SERVER_SBT_KEY, serverSbt);
        context.put(IBusinessComponent.GEKIJIN_FLG_KEY, gekijinFlg);

        Iterator it = args.entrySet().iterator();

        while (it.hasNext()) {
            Entry entry = (Entry)it.next();
            context.put((String)entry.getKey(), entry.getValue());
        }

        return context;

    }

    /**
     * <p>[概 要] 激甚状態を取得します。</p>
     * <p>[詳 細] 激甚状態取得処理を実行し、処理結果として得られた激甚状態を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 激甚状態
     * @throws ComwareAppInitFinException 激甚状態の取得に失敗した場合
     */
    private Integer getGekijinFlg() throws ComwareAppInitFinException {

        BusinessComponentContext context = new BusinessComponentContext();
        IBusinessComponent bc = new GekijinFlgGetBT(context);

        try {
            // 激甚状態取得処理を実行する
            bc.action();
        } catch (EscapeBusinessComponentException escEx) {
            throw new ComwareAppInitFinException("Could not get the 'GekijinFlg'");
        } catch (BusinessComponentException bizEx) {
            throw new ComwareAppInitFinException(bizEx, bizEx.getMessage());
        }

        Integer gekijinFlg = (Integer)context.get(IBusinessComponent.GEKIJIN_FLG_KEY);

        // コンテキストに出力された激甚状態が null 値ならエラーとする
        if (gekijinFlg.intValue() == NullValueConstants.INT_NULL) {
            throw new ComwareAppInitFinException("Could not get the 'GekijinFlg'");
        }

        return gekijinFlg;

    }

    /**
     * <p>[概 要] ビジネスコンポーネントを実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bc ビジネスコンポーネント
     * @throws ComwareAppInitFinException ビジネスコンポーネントの実行に失敗した場合
     */
    private void executeBusinessComponent(IBusinessComponent bc)
        throws ComwareAppInitFinException
    {

        String executorName = bc.getFunctionName();
        String userId = AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID);

        ServerExecutionLogHelper execLogHelper = new ServerExecutionLogHelper();

        execLogHelper.setRequesterName(FUNCTION_NAME);
        execLogHelper.setRequestOrResponse(true);
        execLogHelper.setExecutorName(executorName);
        execLogHelper.setUserId(userId);
        execLogHelper.setMessageTrace(bc.getBusinessComponentContext().toString());

        execLogHelper.writeLog();

        try {
            bc.action();
        } catch (EscapeBusinessComponentException escEx) {
            throw new ComwareAppInitFinException(
                "Business component threw EscapeBusinessComponentException");
        } catch (BusinessComponentException bizEx) {
            FatalErrorLogHelper logHelper
                = LogUtil.createFatalErrorLogHelper(executorName, userId, bizEx);
            logHelper.writeLog();
            throw new ComwareAppInitFinException(
                "Business component threw BusinessComponentException");
        } catch (Exception ex) {
            throw new ComwareAppInitFinException(
                ex, "Business component was aborted");
        }

    }

}

/*
 * $Log: BCInvocationFinalizer.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

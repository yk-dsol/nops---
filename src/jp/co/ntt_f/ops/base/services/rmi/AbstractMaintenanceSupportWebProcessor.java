package jp.co.ntt_f.ops.base.services.rmi;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.rmi.AbstractRmiRequestMessage;
import jp.co.ntt_f.ops.base.message.rmi.AbstractRmiResponseMessage;
import jp.co.ntt_f.ops.base.message.rmi.IRmiMessage;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.LogUtil;
import jp.co.ntt_f.ops.base.util.log.ServerExecutionLogHelper;

/**
 * <p>[概 要] 保守支援 Web からの要求を処理するオブジェクトの骨格実装です。</p>
 * <p>[詳 細] 保守支援 Web からの要求を受けた際に実行する処理の実装を提供します。
 *            詳細については以下のとおりとします。</p>
 * <ol type="1">
 * <li>機能実行ログ（依頼）を出力します。</li>
 * <li>ビジネスコンポーネントのコンテキストを生成します。</li>
 * <li>コンテキストに要求電文をバインドします。</li>
 * <li>コンテキストに応答電文をバインドします。</li>
 * <li>ビジネストランザクションにコンテキストを設定します。</li>
 * <li>ビジネストランザクションを実行します。</li>
 * <li>ビジネストランザクションで予期しない例外が発生した場合はシステム異常ログを
 *     出力します。さらに応答電文にあらかじめ定義されたエラー電文編集メソッドを
 *     実行します。</li>
 * <li>機能実行ログ（応答）を出力します。</li>
 * </ol>
 * <p>[備 考] このクラスのサブクラスはリモートオブジェクトとして実装されますが、
 *            WebLogic Server にバインドされるリモートオブジェクトは
 *            java.rmi.server.UnicastRemoteObject による拡張が不要なため
 *            継承ツリーから除外している点に注意して下さい。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic Server 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public abstract class AbstractMaintenanceSupportWebProcessor {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractMaintenanceSupportWebProcessor.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AbstractMaintenanceSupportWebProcessor() {
    }

    /**
     * <p>[概 要] 保守支援 Web からの要求を受けた際に実行する処理です。</p>
     * <p>[詳 細] クラス説明を参照して下さい。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMsg 要求電文
     * @param resMsg 応答電文
     * @param bt ビジネストランザクション
     */
    protected void doMain(
        AbstractRmiRequestMessage reqMsg,
        AbstractRmiResponseMessage resMsg,
        AbstractBusinessTransactionComponent bt
    ) {

        String functionName = bt.getFunctionName();

        // 機能実行ログ（依頼）
        ServerExecutionLogHelper execLogHelper = new ServerExecutionLogHelper();
        execLogHelper.setRequestOrResponse(true);
        execLogHelper.setUserId(reqMsg.getUserId());
        execLogHelper.setRequesterName(reqMsg.getFrameId());
        execLogHelper.setExecutorName(functionName);
        execLogHelper.setMessageTrace(reqMsg.toString());
        execLogHelper.writeLog();

        BusinessComponentContext context = new BusinessComponentContext();
        context.put(IRmiMessage.REQUEST_MESSAGE_KEY, reqMsg);
        context.put(IRmiMessage.RESPONSE_MESSAGE_KEY, resMsg);

        bt.setBusinessComponentContext(context);

        try {
            bt.action();
        } catch (EscapeBusinessComponentException escEx) {
            // 何もしない
        } catch (BusinessComponentException bizEx) {
            // システム異常ログ出力
            FatalErrorLogHelper logHelper = LogUtil.createFatalErrorLogHelper(
                    functionName, reqMsg.getUserId(), bizEx);
            logHelper.writeLog();
            // 応答電文がシステム異常発生を示すよう編集する
            resMsg.editAsFatalErrorMessage();
        }

        // 機能実行ログ（応答）
        execLogHelper.setRequestOrResponse(false);
        execLogHelper.setMessageTrace(resMsg.toString());
        execLogHelper.writeLog();

    }

}

/*
 * $Log: AbstractMaintenanceSupportWebProcessor.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

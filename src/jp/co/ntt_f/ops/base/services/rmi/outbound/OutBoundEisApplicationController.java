package jp.co.ntt_f.ops.base.services.rmi.outbound;

import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.services.eis.outbound.OutBoundEisApplicationManager;
import jp.co.ntt_f.ops.base.services.eis.outbound.OutBoundEisApplicationParameters;
import jp.co.ntt_f.ops.base.services.eis.outbound.OutBoundManagerException;
import jp.co.ntt_f.ops.base.util.log.ServerExecutionLogHelper;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;

/**
 * <p>[概 要] Rmi要求による発呼EISアプリケーション再構築の実装を提供します。</p>
 * <p>[詳 細] 処理の詳細については以下のとおりとします。</p>
 * <ol type="1">
 * <li>機能実行ログ（依頼）を出力します。</li>
 * <li>一時パスでのEis発呼の初期処理終了処理マネージャに処理を委譲します。</li>
 * <li>機能実行ログ（応答）を出力します。</li>
 * </ol>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7,</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 友彦
 */
public class OutBoundEisApplicationController {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OutBoundEisApplicationController.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名(処理名)です。
     */
    private static final String FUNCTION_NAME = "発呼EISアプリケーション再構築機能";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OutBoundEisApplicationController() {
    }

    /**
     * <p>[概 要] 発呼EISアプリケーション再構築の要求を受けた際に実行する処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMsg 要求電文
     * @param resMsg 応答電文
     */
    public void doMain(
            ReqInitializeBO reqMsg,
            ResInitializeBO resMsg
    ) {

        // 機能実行ログ（依頼）
        ServerExecutionLogHelper execLogHelper = new ServerExecutionLogHelper();
        execLogHelper.setRequestOrResponse(true);
        execLogHelper.setUserId(AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
        execLogHelper.setRequesterName(reqMsg.getSenderFunctionName());
        execLogHelper.setExecutorName(FUNCTION_NAME);
        execLogHelper.setMessageTrace(reqMsg.toString());
        execLogHelper.writeLog();

        OutBoundEisApplicationManager outBoundManager = OutBoundEisApplicationManager.getInstance();

        OutBoundEisApplicationParameters params = new OutBoundEisApplicationParameters();
        params.setServerSbt(reqMsg.getServerSbt());
        params.setEisApplicationPrefix(reqMsg.getEisApplicationPrefix());
        params.setConnectionFactoryPrefix(reqMsg.getConnectionFactoryPrefix());
        try {
            outBoundManager.initialize(params);
            resMsg.setStatus(ProcessResultConstants.NORMAL);
        } catch (OutBoundManagerException e) {
            resMsg.setStatus(ProcessResultConstants.ERROR);
        }

        // 機能実行ログ（応答）
        execLogHelper.setRequestOrResponse(false);
        execLogHelper.setMessageTrace(resMsg.toString());
        execLogHelper.writeLog();

    }


}

/*
 * $Log: OutBoundEisApplicationController.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

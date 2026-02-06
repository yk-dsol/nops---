package jp.co.ntt_f.ops.base.services.rmi.thread;

import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.log.ServerExecutionLogHelper;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.publishing.common.services.station.InitialLoadingManager;
import jp.co.ntt_f.ops.publishing.common.services.station.ThreadPoolManager;

/**
 * <p>[概 要] 配信サーバスレッド監視要求を受けた際に実行する処理の実装を提供します。</p>
 * <p>[詳 細] 処理の詳細については以下のとおりとします。</p>
 * <ol type="1">
 * <li>機能実行ログ（依頼）を出力します。</li>
 * <li>配信サーバスレッド情報を取得し、応答に設定します。</li>
 * <li>機能実行ログ（応答）を出力します。</li>
 * </ol>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic Server 8.1J</p>
 * <p>[履 歴] 2011/7/15 システム正常性監視強化 新規</p>
 * <p>Copyright(c) 2011 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2011/7/15 東川佳弘 初版
 */
public class PublishingThreadManager {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PublishingThreadManager.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名(処理名)です。
     */
    private static final String FUNCTION_NAME = "配信サーバスレッド監視機能（サーバ）";

    /**
     * 実行機能名(処理名)です。
     */
    private static final String REQUESTER_NAME = "配信サーバスレッド監視機能（クライアント）";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public PublishingThreadManager() {
    }

    /**
     * <p>[概 要] 配信サーバスレッド監視の要求を受けた際に実行する処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMsg 要求電文
     * @param resMsg 応答電文
     */
    public void doMain(
            ReqThreadBO reqMsg,
            ResThreadBO resMsg
    ) {

        // 機能実行ログ（依頼）
        ServerExecutionLogHelper execLogHelper = new ServerExecutionLogHelper();
        execLogHelper.setRequestOrResponse(true);
        execLogHelper.setUserId(AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
        execLogHelper.setRequesterName(REQUESTER_NAME);
        execLogHelper.setExecutorName(FUNCTION_NAME);
        execLogHelper.setMessageTrace(reqMsg.toString());
        execLogHelper.writeLog();

        // 配信処理用スレッドプールにおけるキューに登録されている仕事の数
        int publisherWorkCount = ThreadPoolManager.getInstance().getPublisherPoolSize();
        // 初期ロード実行スレッドに関する情報
        String initialLoaderThreadInfo = InitialLoadingManager.getInstance().getThreadInfo();

        // 結果を応答に設定
        resMsg.setStatus(ProcessResultConstants.NORMAL);
        List info = new ArrayList();
        info.add("publisherWorkCount=" + publisherWorkCount);
        info.add(initialLoaderThreadInfo);
        resMsg.setInfo(info);

        // 機能実行ログ（応答）
        execLogHelper.setRequestOrResponse(false);
        execLogHelper.setMessageTrace(resMsg.toString());
        execLogHelper.writeLog();

    }

}

/*
 * $Log: PublishingThreadManager.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

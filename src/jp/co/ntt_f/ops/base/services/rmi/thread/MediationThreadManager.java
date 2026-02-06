package jp.co.ntt_f.ops.base.services.rmi.thread;

import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.services.timer.TimerService;
import jp.co.ntt_f.ops.base.util.log.ServerExecutionLogHelper;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.snmp.base.SnmpDisposerProxy;
import jp.co.ntt_f.ops.snmp.base.SnmpManagerProxy;

/**
 * <p>[概 要] 通信サーバスレッド監視要求を受けた際に実行する処理の実装を提供します。</p>
 * <p>[詳 細] 処理の詳細については以下のとおりとします。</p>
 * <ol type="1">
 * <li>機能実行ログ（依頼）を出力します。</li>
 * <li>通信サーバスレッド情報を取得し、応答に設定します。</li>
 * <li>機能実行ログ（応答）を出力します。</li>
 * </ol>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2011/7/15 システム正常性監視強化 新規</p>
 * <p>Copyright(c) 2011 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2011/7/15 東川佳弘 初版
 */
public class MediationThreadManager {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MediationThreadManager.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名(処理名)です。
     */
    private static final String FUNCTION_NAME = "通信サーバスレッド監視機能（サーバ）";

    /**
     * 実行機能名(処理名)です。
     */
    private static final String REQUESTER_NAME = "通信サーバスレッド監視機能（クライアント）";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MediationThreadManager() {
    }

    /**
     * <p>[概 要] 通信サーバスレッド監視の要求を受けた際に実行する処理です。</p>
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

        // タイマー管理機能のスレッドプールにおけるキューに登録されている仕事の数
        int timerWorkCount = TimerService.getInstance().getSchedulerTaskPoolSize();
        // 着呼スレッドプール（SNMP/SIRUとの電文送受信）におけるキューに登録されている仕事の数
        int snmpManagerWorkCount = SnmpManagerProxy.getInstace().getPoolSize();
        // 着呼スレッドプール（SNMP/SIRUの集計情報）におけるキューに登録されている仕事の数
        int snmpDisposerWorkCount = SnmpDisposerProxy.getInstace().getPoolSize();

        // 結果を応答に設定
        resMsg.setStatus(ProcessResultConstants.NORMAL);
        List info = new ArrayList();
        info.add("timerWorkCount=" + timerWorkCount);
        info.add("snmpManagerWorkCount=" + snmpManagerWorkCount);
        info.add("snmpDisposerWorkCount=" + snmpDisposerWorkCount);
        resMsg.setInfo(info);

        // 機能実行ログ（応答）
        execLogHelper.setRequestOrResponse(false);
        execLogHelper.setMessageTrace(resMsg.toString());
        execLogHelper.writeLog();

    }

}

/*
 * $Log: MediationThreadManager.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

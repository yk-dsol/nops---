package jp.co.ntt_f.ops.base.services.rmi.client.stationedpath;
import java.util.HashMap;

import jp.co.ntt_f.ops.base.services.rmi.client.util.Log4JLogger;
import jp.co.ntt_f.ops.base.services.rmi.client.util.RmiClientUtil;
import jp.co.ntt_f.ops.mediation.base.services.rmi.stationedpath.IStationedPathManagerRMI;
import jp.co.ntt_f.ops.mediation.base.services.rmi.stationedpath.ReqStationedPathSuspendDownstreamBO;
import jp.co.ntt_f.ops.mediation.base.services.rmi.stationedpath.ResStationedPathSuspendDownstreamBO;

/**
 * <p>[概 要] 常駐パスの電文受信の中断のRMIのクライアントの骨格実装です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 友彦
 */
public abstract class AbstractStationedPathSuspendDownstreamRmiClient {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractStationedPathSuspendDownstreamRmiClient.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * このクラスのLoggerです。
     */
    private final Log4JLogger logger = new Log4JLogger(getClazz());

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected AbstractStationedPathSuspendDownstreamRmiClient() {
    }

    /**
     * <p>[概 要] 常駐パス電文受信の中断のリモートオブジェクトの実行。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param args コマンドライン引数を格納した配列
     */
    public final void doMain(String[] args) {

        logger.info(getFunctionName() + "開始");

        try {
            HashMap argMap = RmiClientUtil.getOptionValue(args);

            String ip = (String) argMap.get(RmiClientUtil.IP_KEY);
            String port = (String) argMap.get(RmiClientUtil.PORT_KEY);
            IStationedPathManagerRMI obj = getServerRmiObject(ip, port);

            ReqStationedPathSuspendDownstreamBO req = new ReqStationedPathSuspendDownstreamBO();
            ResStationedPathSuspendDownstreamBO res = obj.suspendDownstream(req);
            logger.info(getFunctionName() + "応答ステータス" + RmiClientUtil.getStatusExpression(res.getStatus()));
        } catch (Exception e) {
            logger.fatal("システム異常", e);
        }

        logger.info(getFunctionName() + "終了");
    }

    /**
     * <p>[概 要] 常駐パスの電文受信の中断再開RMIオブジェクトを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ip IPアドレス
     * @param port ポート番号
     * @return 常駐パス中断再開RMIオブジェクト
     * @throws Exception 例外
     */
    protected abstract IStationedPathManagerRMI getServerRmiObject(String ip, String port)
                                            throws Exception;
    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    protected abstract String getFunctionName();

    /**
     * <p>[概 要] 本クラスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return クラス
     */
    protected abstract Class getClazz();
}

/*
 * $Log: AbstractStationedPathSuspendDownstreamRmiClient.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */


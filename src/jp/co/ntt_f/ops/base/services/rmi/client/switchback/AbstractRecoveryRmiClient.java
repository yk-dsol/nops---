package jp.co.ntt_f.ops.base.services.rmi.client.switchback;

import java.util.HashMap;

import jp.co.ntt_f.ops.base.services.rmi.client.util.Log4JLogger;
import jp.co.ntt_f.ops.base.services.rmi.client.util.RmiClientUtil;
import jp.co.ntt_f.ops.base.services.rmi.switchback.IRecoveryManagerRMI;
import jp.co.ntt_f.ops.base.services.rmi.switchback.ReqRecoveryBO;
import jp.co.ntt_f.ops.base.services.rmi.switchback.ResRecoveryBO;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;

/**
 * <p>[概 要] サーバ復旧機能の RMI クライアントの骨格実装です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] CWK2-0241PT2 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/06/23 重井 真 初版
 */
public abstract class AbstractRecoveryRmiClient {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractRecoveryRmiClient.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * このクラスのLoggerです。
     */
    private final Log4JLogger logger = new Log4JLogger(getClazz());

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected AbstractRecoveryRmiClient() {
    }

    /**
     * <p>[概 要] サーバに対してサーバ復旧処理の実行を要求します。</p>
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

            IRecoveryManagerRMI obj = getServerRmiObject(ip, port);

            ReqRecoveryBO req = new ReqRecoveryBO();

            ResRecoveryBO res = obj.recover(req);

            if (res.getStatus().equals(ProcessResultConstants.ERROR)) {
                logger.warn(getFunctionName() + "応答ステータス" + RmiClientUtil.getStatusExpression(res.getStatus()));
            } else {
                logger.info(getFunctionName() + "応答ステータス" + RmiClientUtil.getStatusExpression(res.getStatus()));
            }
        } catch (Exception e) {
            logger.fatal("システム異常", e);
        }

        logger.info(getFunctionName() + "終了");

    }

    /**
     * <p>[概 要] サーバ復旧機能のリモートオブジェクトを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ip IPアドレス
     * @param port ポート番号
     * @return サーバ復旧機能のリモートオブジェクト
     * @throws Exception リモートオブジェクトの取得に失敗した場合
     */
    protected abstract IRecoveryManagerRMI getServerRmiObject(String ip, String port)
        throws Exception;

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    protected abstract String getFunctionName();

    /**
     * <p>[概 要] サブクラスの Class オブジェクトを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サブクラスの Class オブジェクト
     */
    protected abstract Class getClazz();

}

/*
 * $Log: AbstractRecoveryRmiClient.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

package jp.co.ntt_f.ops.mediation.base.services.timer;

import jp.co.ntt_f.ops.mediation.base.services.eis.mure.MureCommonInfo;
import jp.co.ntt_f.ops.mediation.base.services.eis.mure.MureUtil;
import jp.co.ntt_f.ops.message.eis.mure.HchkReqBO;

//CWK2-0066FC2 追加開始
import jp.co.nttcom.raspberry.integration.systemconnection.inbound.IInboundConnectionPathInfo;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
//CWK2-0066FC2 追加終了

/**
 * <p>[概 要] MURE/IMRE ヘルスチェックで実行されるタイマタスクの骨格実装です。</p>
 * <p>[詳 細] ヘルスチェック要求電文送信処理などの共通処理を提供します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] CWK2-0066FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 * @author 2006/08/03 重井 真 CWK2-0066FC2 メッセージ種別変更
 */
public abstract class AbstractHchkTimerTask extends AbstractMureTimerTask {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractHchkTimerTask.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRequesterName このタスクをスケジュールした機能の実行機能名
     * @param newExecutorName このタスクの実行機能名
     * @param newIpAddress MURE/IMRE の IP アドレス
     */
    protected AbstractHchkTimerTask(
        String newRequesterName,
        String newExecutorName,
        String newIpAddress
    ) {
        super(newRequesterName, newExecutorName, newIpAddress);
    }

    /**
     * <p>[概 要] MURE/IMRE にヘルスチェック要求電文を送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] ヘルスチェック要求電文の送信に失敗した場合は、ヘルスチェックを
     *            終了することを示すシステム異常ログを出力します。</p>
     * @param mureInfo MURE/IMRE 共通情報
     * @return 電文を送信できた場合は true、そうでなければ false
     */
    protected final boolean sendHealthCheckRequestMessage(MureCommonInfo mureInfo) {

        // ヘルスチェック要求電文を送信する
        if (!MureUtil.sendMessage(getExecutorName(), mureInfo, new HchkReqBO())) {
            //CWK2-0066FC2 修正開始
            // ヘルスチェック要求電文の送信に失敗したということはすでに
            // MURE/IMRE との着呼コネクションが切断されたということである。
            // この場合、これ以上ヘルスチェックを実行する必要がないため
            // ヘルスチェックを終了することを示す情報ログを出力する
            //writeFatalErrorLog("LJ01024", new Object[] {mureInfo.getPathInfo()}, null);
            IInboundConnectionPathInfo pathInfo = mureInfo.getPathInfo();
            String msgValue = null;

            if (pathInfo == null) {
                // 接続パス情報が null のためにヘルスチェック要求電文を
                // 送信できなかった場合でも最低限 IP アドレスはログに出力する
                msgValue = "接続先：IPアドレス = /" + mureInfo.getIpAddress();
            } else {
                msgValue = pathInfo.toString();
            }

            InformationLogHelper logHelper = new InformationLogHelper();
            logHelper.setExecutorName(getExecutorName());
            logHelper.setMessageId("LJ01024");
            logHelper.setMessageValues(new Object[] {msgValue});
            logHelper.writeLog();
            //CWK2-0066FC2 修正終了
            return false;
        }

        return true;

    }

}

/*
 * $Log: AbstractHchkTimerTask.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

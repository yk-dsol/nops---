package jp.co.ntt_f.ops.mediation.base.services.eis.mure;

import java.net.InetAddress;

import jp.co.nttcom.raspberry.integration.systemconnection.AbstractConnectionEventRelator;
import jp.co.nttcom.raspberry.integration.systemconnection.IConnectionEventInfo;
import jp.co.nttcom.raspberry.integration.systemconnection.IConnectionPathInfo;

/**
 * <p>[概 要] MURE/IMRE との着呼コネクションで発生するコネクションイベントの
 *            実行順序を制御します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/01/10 CWK2-0091PT 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class MureConnectionEventRelator extends AbstractConnectionEventRelator {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MureConnectionEventRelator.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MureConnectionEventRelator() {
    }

    /**
     * <p>[概 要] MURE/IMRE との着呼コネクションで発生するコネクションイベントの
     *            実行順序を判定します。</p>
     * <p>[詳 細] 同じ IP アドレスを持つコネクションイベントが全て一つのスレッドで
     *            実行されるように順序制御を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param targetConnectionEventInfo 順序付け対象のコネクションイベント
     * @param executingConnectionEventInfo 実行中スレッドのコネクションイベント
     * @return 順序付け対象のコネクションイベントを実行中スレッドで実行する場合は true、
     *         そうでなければ false
     */
    public boolean relate(
        IConnectionEventInfo targetConnectionEventInfo,
        IConnectionEventInfo executingConnectionEventInfo
    ) {

        // 順序付け対象のコネクションイベントの IP アドレスを取得する
        IConnectionPathInfo targetPathInfo = targetConnectionEventInfo.getConnectionPathInfo();
        InetAddress targetIpAddress = targetPathInfo.getIpAddress();

        // 実行中スレッドのコネクションイベントの IP アドレスを取得する
        IConnectionPathInfo executingPathInfo = executingConnectionEventInfo.getConnectionPathInfo();
        InetAddress executingIpAddress = executingPathInfo.getIpAddress();

        // 同じ IP アドレスであれば同じスレッドへ順序付ける
        return targetIpAddress.equals(executingIpAddress);

    }

}

/*
 * $Log: MureConnectionEventRelator.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

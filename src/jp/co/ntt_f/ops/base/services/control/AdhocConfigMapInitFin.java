package jp.co.ntt_f.ops.base.services.control;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;

import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;
import jp.co.nttcom.raspberry.services.control.IRaspberryInitializer;
import jp.co.nttcom.raspberry.services.control.IRaspberryFinalizer;

import jp.co.ntt_f.ops.base.util.misc.StringUtil;

/**
 * <p>[概 要] AdhocConfigMap の初期処理、および終了処理を定義します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class AdhocConfigMapInitFin
    implements IRaspberryInitializer, IRaspberryFinalizer
{

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AdhocConfigMapInitFin.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AdhocConfigMapInitFin() {
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>AdhocConfigMap の初期処理を実行します。</li>
     * <li>AdhocConfigMap の初期処理パラメータとなる設定値を格納したマップは、
     *     引数の Hashtable から生成します。</li>
     * <li>引数の Hashtable にホスト情報が設定されていない場合は、自ホストの
     *     IP アドレスとホスト名を自動的にマップへ追加します。</li>
     * </ol>
     * <p>[備 考] 特にありません。</p>
     * @param args 初期処理に必要なパラメータを格納した Hashtable
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    public void initialize(Hashtable args) throws ComwareAppInitFinException {

        Map newArgs = new HashMap(args);

        String hostAddress = StringUtil.toEmptyString(
            (String)newArgs.get(AdhocConfigMapKeys.HOST_ADDRESS));
        String hostName = StringUtil.toEmptyString(
            (String)newArgs.get(AdhocConfigMapKeys.HOST_NAME));

        int hostAddressLength = hostAddress.length();
        int hostNameLength = hostName.length();

        if ((hostAddressLength > 0) && (hostNameLength > 0)) {
            // ホスト情報が指定されている場合はそのまま AdhocConfigMap の
            // 初期処理を実行する
            AdhocConfigMap.initialize(newArgs);
        } else if ((hostAddressLength == 0) && (hostNameLength == 0)) {
            // ホスト情報が指定されていない場合は、ホスト情報を追加してから
            // AdhocConfigMap の初期処理を実行する
            try {
                InetAddress localhost = InetAddress.getLocalHost();
                newArgs.put(AdhocConfigMapKeys.HOST_ADDRESS, localhost.getHostAddress());
                newArgs.put(AdhocConfigMapKeys.HOST_NAME, localhost.getHostName());
            } catch (UnknownHostException uhEx) {
                throw new ComwareAppInitFinException(
                    uhEx, "Could not get the localhost address");
            }

            AdhocConfigMap.initialize(newArgs);
        } else {
            // ホスト情報の指定に誤りがある場合は例外をスローする
            throw new ComwareAppInitFinException("Host information was mismatched");
        }

    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] 何もしません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param args 終了処理に必要なパラメータを格納した Hashtable
     * @throws ComwareAppInitFinException 終了処理に失敗した場合
     */
    public void terminate(Hashtable args) throws ComwareAppInitFinException {
    }

}

/*
 * $Log: AdhocConfigMapInitFin.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

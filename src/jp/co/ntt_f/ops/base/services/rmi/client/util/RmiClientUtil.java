package jp.co.ntt_f.ops.base.services.rmi.client.util;

import java.util.HashMap;
import java.util.Hashtable;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;

import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;

/**
 * <p>[概 要] RMIクライアントのサポートクラスです。</p>
 * <p>[詳 細] Java-COM Bridgeを用い、COMコンポーネントにアクセスします。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2,</p>
 * <p>[履 歴] 2011/7/15 システム正常性監視強化 変更</p>
 * <p>Copyright(c) 2005,2011 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 友彦
 * @author 2011/7/15 東川佳弘 システム正常性監視強化 変更
 */
public final class RmiClientUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RmiClientUtil.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * context factoryです。
     */
    private static final String JNDI_FACTORY = "weblogic.jndi.WLInitialContextFactory";

    /**
     * 実行引数のMAPにIPアドレスを格納するキーです。
     */
    public static final String IP_KEY = "IP_KEY";

    /**
     * 実行引数のMAPにポートを格納するキーです。
     */
    public static final String PORT_KEY = "PORT_KEY";

    /**
     * 実行引数のMAPにグループリーダフラグを格納するキーです。
     */
    public static final String LEADER_KEY = "LEADER_KEY";

    /**
     * 実行引数のMAPに切戻対象となるサーバのIPアドレスを格納するキーです。
     */
    public static final String TARGET_KEY = "TARGET_KEY";

    /**
     * 実行引数のMAPに「中断」から「切戻し電文を強制送信」するまでの待ち時間を格納するキーです。
     */
    public static final String WAITING_TIME_KEY = "WAITING_TIME_KEY";

    /**
     * 実行引数のMAPにサーバ種別を格納するキーです。
     */
    public static final String SERVER_SBT = "SERVER_SBT_KEY";

    /**
     * 実行引数のMAPにEISアプリケーション名の接頭辞を格納するキーです。
     */
    public static final String EIS_APPLICATION_PREFIX = "EIS_APPLICATION_PREFIX_KEY";

    /**
     * 実行引数のMAPにコネクションファクトリ名の接頭辞を格納するキーです。
     */
    public static final String CONNECTION_FACTORY_PREFIX = "CONNECTION_FACTORY_PREFIX";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 外部からインスタンスを生成することはできません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private RmiClientUtil() {
    }

    /**
     * <p>[概 要] 指定URLよりInitialContextを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param url プロバイダURL
     * @return InitialContext
     * @throws NamingException Context の操作でスローされる例外
     */
    public static InitialContext getInitialContext(String url)
                                               throws NamingException    {
        Hashtable env = new Hashtable();
        env.put(Context.INITIAL_CONTEXT_FACTORY, JNDI_FACTORY);
        env.put(Context.PROVIDER_URL, url);
        return new InitialContext(env);
    }

    /**
     * <p>[概 要] コマンドライン引数をMAPに格納して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param as コマンドライン引数を格納した配列
     * @return コマンドライン引数を格納したMap
     */
    public static HashMap getOptionValue(String[] as) {
        boolean keyFlag = true;
        HashMap argMap = new HashMap();
        for (int i = 0; i < as.length; i++) {
            if (keyFlag) {
                if (as[i].equals("-ip")) {
                    if (as[i + 1] != null) {
                        argMap.put(IP_KEY, as[i + 1]);
                    }  else {
                        throw new IllegalArgumentException();
                    }
                    keyFlag = false;
                    continue;
                } else if (as[i].equals("-port")) {
                    if (as[i + 1] != null) {
                        argMap.put(PORT_KEY, as[i + 1]);
                    } else {
                        throw new IllegalArgumentException();
                    }
                    keyFlag = false;
                    continue;
                } else if (as[i].equals("-target")) {
                    if (as[i + 1] != null) {
                        argMap.put(TARGET_KEY, as[i + 1]);
                    } else {
                        throw new IllegalArgumentException();
                    }
                    keyFlag = false;
                    continue;
                } else if (as[i].equals("-leader")) {
                    argMap.put(LEADER_KEY, null);
                    continue;
                } else {
                    throw new IllegalArgumentException();
                }
            } else {
                keyFlag = true;
            }
        }
        if (!argMap.containsKey(RmiClientUtil.IP_KEY)) {
            throw new IllegalArgumentException();
        }
        if (!argMap.containsKey(RmiClientUtil.PORT_KEY)) {
            throw new IllegalArgumentException();
        }
        return argMap;
    }

    /**
     * <p>[概 要] コマンドライン引数をMAPに格納して返します。
     *           発呼の動的ファイル生成機能用。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param as コマンドライン引数を格納した配列
     * @return コマンドライン引数を格納したMap
     */
    public static HashMap getOptionValueOutbound(String[] as) {
        boolean keyFlag = true;
        HashMap argMap = new HashMap();
        for (int i = 0; i < as.length; i++) {
            if (keyFlag) {
                if (as[i].equals("-ip")) {
                    if (as[i + 1] != null) {
                        argMap.put(IP_KEY, as[i + 1]);
                    }  else {
                        throw new IllegalArgumentException();
                    }
                    keyFlag = false;
                    continue;
                } else if (as[i].equals("-port")) {
                    if (as[i + 1] != null) {
                        argMap.put(PORT_KEY, as[i + 1]);
                    } else {
                        throw new IllegalArgumentException();
                    }
                    keyFlag = false;
                    continue;
                } else if (as[i].equals("-serverSbt")) {
                    if (as[i + 1] != null) {
                        argMap.put(SERVER_SBT, as[i + 1]);
                    } else {
                        throw new IllegalArgumentException();
                    }
                    keyFlag = false;
                    continue;
                } else if (as[i].equals("-eisApplicationPrefix")) {
                    if (as[i + 1] != null) {
                        argMap.put(EIS_APPLICATION_PREFIX, as[i + 1]);
                    } else {
                        throw new IllegalArgumentException();
                    }
                    keyFlag = false;
                    continue;
                } else if (as[i].equals("-connectionFactoryPrefix")) {
                    if (as[i + 1] != null) {
                        argMap.put(CONNECTION_FACTORY_PREFIX, as[i + 1]);
                    } else {
                        throw new IllegalArgumentException();
                    }
                    keyFlag = false;
                    continue;
                } else {
                    throw new IllegalArgumentException();
                }
            } else {
                keyFlag = true;
            }
        }
        if (!argMap.containsKey(RmiClientUtil.IP_KEY)) {
            throw new IllegalArgumentException();
        }
        if (!argMap.containsKey(RmiClientUtil.PORT_KEY)) {
            throw new IllegalArgumentException();
        }
        if (!argMap.containsKey(RmiClientUtil.EIS_APPLICATION_PREFIX)) {
            throw new IllegalArgumentException();
        }
        if (!argMap.containsKey(RmiClientUtil.CONNECTION_FACTORY_PREFIX)) {
            throw new IllegalArgumentException();
        }
        return argMap;
    }

    /**
     * <p>[概 要] コマンドライン引数をMAPに格納して返します。
     *           スレッド監視機能用。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2011/7/15 システム正常性監視強化 追加</p>
     * @param as コマンドライン引数を格納した配列
     * @return コマンドライン引数を格納したMap
     */
    public static HashMap getOptionValueThread(String[] as) {
        boolean keyFlag = true;
        HashMap argMap = new HashMap();
        for (int i = 0; i < as.length; i++) {
            if (keyFlag) {
                if (as[i].equals("-ip")) {
                    if (as[i + 1] != null) {
                        argMap.put(IP_KEY, as[i + 1]);
                    }  else {
                        throw new IllegalArgumentException();
                    }
                    keyFlag = false;
                    continue;
                } else if (as[i].equals("-port")) {
                    if (as[i + 1] != null) {
                        argMap.put(PORT_KEY, as[i + 1]);
                    } else {
                        throw new IllegalArgumentException();
                    }
                    keyFlag = false;
                    continue;
                } else if (as[i].equals("-serverSbt")) {
                    if (as[i + 1] != null) {
                        argMap.put(SERVER_SBT, as[i + 1]);
                    } else {
                        throw new IllegalArgumentException();
                    }
                    keyFlag = false;
                    continue;
                } else {
                    throw new IllegalArgumentException();
                }
            } else {
                keyFlag = true;
            }
        }
        if (!argMap.containsKey(RmiClientUtil.IP_KEY)) {
            throw new IllegalArgumentException();
        }
        if (!argMap.containsKey(RmiClientUtil.PORT_KEY)) {
            throw new IllegalArgumentException();
        }
        if (!argMap.containsKey(RmiClientUtil.SERVER_SBT)) {
            throw new IllegalArgumentException();
        }
        return argMap;
    }

    /**
     * <p>[概 要] 応答ステータスの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param status 応答ステータス
     * @return 応答ステータスの文字列表現
     */
    public static String getStatusExpression(String status) {
        String statusExpression = null;
        if (status.equals(ProcessResultConstants.NORMAL)) {
            statusExpression = status + ":正常";
        } else if (status.equals(ProcessResultConstants.REFUSE)) {
            statusExpression = status + ":拒否";
        } else if (status.equals(ProcessResultConstants.ERROR)) {
            statusExpression = status + ":異常";
        }

        return statusExpression;
    }

}


/*
 * $Log: RmiClientUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
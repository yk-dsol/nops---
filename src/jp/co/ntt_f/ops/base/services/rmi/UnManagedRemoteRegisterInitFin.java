package jp.co.ntt_f.ops.base.services.rmi;

import java.rmi.Naming;
import java.rmi.RMISecurityManager;
import java.rmi.Remote;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Set;

import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;
import jp.co.nttcom.raspberry.services.control.IRaspberryFinalizer;
import jp.co.nttcom.raspberry.services.control.IRaspberryInitializer;


/**
 * <p>[概 要] RMI の初期処理/終了処理。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 友彦
 */
public final class UnManagedRemoteRegisterInitFin
                implements IRaspberryInitializer,  IRaspberryFinalizer {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UnManagedRemoteRegisterInitFin.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * RMI Registry のポートをパラメータマップから取得するためのキーです。
     */
    private static final String RMI_REGISTRY_PORT = "RMI_REGISTRY_PORT";

    /**
     * メッセージ出力。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(UnManagedRemoteRegisterInitFin.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public UnManagedRemoteRegisterInitFin() {
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 引数の Hashtable のリモートオブジェクトを登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param arg0 初期処理に必要なパラメータを格納した Hashtable
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    public void initialize(Hashtable arg0) throws ComwareAppInitFinException {

        if (MHH.isDebug()) {
            MHH.debug("RmiInitFin initialize() start");
        }

        int registryPort;

        //get rmi_registry_port
        if (!arg0.containsKey(RMI_REGISTRY_PORT)) {
            registryPort = Registry.REGISTRY_PORT;
        } else {
            registryPort = Integer.parseInt((String) arg0.get(RMI_REGISTRY_PORT));
        }

        //start local regstry
        try {
            LocateRegistry.createRegistry(registryPort);
        } catch (RemoteException e1) {
            throw new ComwareAppInitFinException(e1, e1.getMessage());
        }

         System.setSecurityManager(new RMISecurityManager());

        if (System.getSecurityManager() == null) {
             System.setSecurityManager(new RMISecurityManager());
        }

        try {
            //get param
            Set set = arg0.keySet();
            Iterator iter = set.iterator();
            while (iter.hasNext()) {
                String key = (String) iter.next();
                //Raspberry reserved key
                if (key.equals("CONFIG_PATH")) {
                    continue;
                }
                //rmi_registry_port
                if (key.equals(RMI_REGISTRY_PORT)) {
                    continue;
                }
                String objClassName = (String) arg0.get(key);
                Class cl = Class.forName(objClassName);
                StringBuffer bindName = new StringBuffer();
                bindName.append("rmi://").append(AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS));
                bindName.append(":").append(registryPort).append("/").append(key);

                Naming.bind(bindName.toString(), (Remote) cl.newInstance());

                if (MHH.isDebug()) {
                    MHH.debug("Created and registered " + key);
                }
            }
        } catch (Exception e) {
          throw new ComwareAppInitFinException(e, e.getMessage());
        }
        if (MHH.isDebug()) {
            MHH.debug("RmiInitFin initialize() end");
        }
    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] 引数の Hashtable のリモートオブジェクトを破棄します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param arg0 終了処理に必要なパラメータを格納した Hashtable
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    public void terminate(Hashtable arg0) throws ComwareAppInitFinException {

        if (MHH.isDebug()) {
            MHH.debug("RmiInitFin terminate() start");
        }

        int registryPort;

        //get rmi_registry_port
        if (!arg0.containsKey(RMI_REGISTRY_PORT)) {
            registryPort = Registry.REGISTRY_PORT;
        } else {
            registryPort = Integer.parseInt((String) arg0.get(RMI_REGISTRY_PORT));
        }

        try {
            //param取得
            Set set = arg0.keySet();
            Iterator iter = set.iterator();
            while (iter.hasNext()) {
                String key = (String) iter.next();
                //Raspberry reserved key
                if (key.equals("CONFIG_PATH")) {
                    continue;
                }
                //rmi_registry_port
                if (key.equals(RMI_REGISTRY_PORT)) {
                    continue;
                }
                StringBuffer bindName = new StringBuffer();
                bindName.append("rmi://").append(AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS));
                bindName.append(":").append(registryPort).append("/").append(key);
                Naming.unbind(bindName.toString());
                MHH.debug("Unbinded " + key);
            }
        } catch (Exception e) {
          throw new ComwareAppInitFinException(e, e.getMessage());
        }

        if (MHH.isDebug()) {
            MHH.debug("RmiInitFin terminate() end");
        }
    }
}

/*
 * $Log: UnManagedRemoteRegisterInitFin.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */


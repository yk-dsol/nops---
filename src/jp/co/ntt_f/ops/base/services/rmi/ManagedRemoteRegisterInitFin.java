package jp.co.ntt_f.ops.base.services.rmi;

import java.util.Hashtable;
import java.util.Iterator;
import java.util.Set;

import javax.naming.Context;
import javax.naming.InitialContext;
//III-V1-4 対応 追加開始
import javax.naming.NamingException;
//III-V1-4 対応 追加終了

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;
import jp.co.nttcom.raspberry.services.control.IRaspberryFinalizer;
import jp.co.nttcom.raspberry.services.control.IRaspberryInitializer;

/**
 * <p>[概 要] WebLogic RMI の初期処理/終了処理。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2017/06/15 III-V1-4 対応。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 上田 友彦
 * @author 2017/06/15 小池 弘幸 III-V1-4 変更
 */
public final class ManagedRemoteRegisterInitFin
                implements IRaspberryInitializer, IRaspberryFinalizer {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ManagedRemoteRegisterInitFin.java,v 1.2 2017/06/20 04:33:12 h-koike Exp $";

    /**
     * メッセージ出力。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(ManagedRemoteRegisterInitFin.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ManagedRemoteRegisterInitFin() {
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 引数の Hashtable のリモートオブジェクトを登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/15 III-V1-4 変更</p>
     * @param arg0 初期処理に必要なパラメータを格納した Hashtable
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    public void initialize(Hashtable arg0) throws ComwareAppInitFinException {

        MHH.debug("RmiInitFin initialize() start");
        //III-V1-4 対応 追加開始
        Context ctx = null;
        //III-V1-4 対応 追加終了

        try {
            //III-V1-4 対応 変更開始
            //Context ctx = new InitialContext();
            ctx = new InitialContext();
            //III-V1-4 対応 変更終了
            //param取得
            Set set = arg0.keySet();
            Iterator iter = set.iterator();
            while (iter.hasNext()) {
                String key = (String) iter.next();
                //Raspberry reserved key
                if (key.equals("CONFIG_PATH")) {
                    continue;
                }
                String objClassName = (String) arg0.get(key);
                Class cl = Class.forName(objClassName);
                ctx.rebind(key, cl.newInstance());
                MHH.debug("Created and registered " + key);
            }
        } catch (Exception e) {
          throw new ComwareAppInitFinException(e, e.getMessage());
        //III-V1-4 対応 追加開始
        } finally {
            if(ctx != null) {
                try {
                    ctx.close();
                } catch (NamingException e) {
                }
            }
        //III-V1-4 対応 追加終了
        }

        MHH.debug("RmiInitFin initialize() end");
    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] 引数の Hashtable のリモートオブジェクトを破棄します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/15 III-V1-4 変更</p>
     * @param arg0 終了処理に必要なパラメータを格納した Hashtable
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    public void terminate(Hashtable arg0) throws ComwareAppInitFinException {

        MHH.debug("RmiInitFin terminate() start");

        //III-V1-4 対応 追加開始
        Context ctx = null;
        //III-V1-4 対応 追加終了
        try {
            //III-V1-4 対応 変更開始
            //Context ctx = new InitialContext();
            ctx = new InitialContext();
            //III-V1-4 対応 変更終了
            //param取得
            Set set = arg0.keySet();
            Iterator iter = set.iterator();
            while (iter.hasNext()) {
                String key = (String) iter.next();
                //Raspberry reserved key
                if (key.equals("CONFIG_PATH")) {
                    continue;
                }
                ctx.unbind(key);
                MHH.debug("Unbinded " + key);
            }
        } catch (Exception e) {
          throw new ComwareAppInitFinException(e, e.getMessage());
        //III-V1-4 対応 追加開始
        }finally {
            if(ctx != null) {
                try {
                    ctx.close();
                } catch (NamingException e) {
                }
            }
        //III-V1-4 対応 追加終了
        }
        MHH.debug("RmiInitFin terminate() end");
    }

}

/*
 * $Log: ManagedRemoteRegisterInitFin.java,v $
 * Revision 1.2  2017/06/20 04:33:12  h-koike
 * III-V1-4 APポーティング：コーディング完了
 *
 */

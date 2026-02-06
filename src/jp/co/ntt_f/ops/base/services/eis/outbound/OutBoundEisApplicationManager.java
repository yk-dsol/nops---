package jp.co.ntt_f.ops.base.services.eis.outbound;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.services.eis.CommonEisManager;
import jp.co.ntt_f.ops.base.services.eis.outbound.bizcomponent.DestinationAddressGetBT;
import jp.co.ntt_f.ops.base.services.eis.outbound.bizcomponent.DestinationAddressInfoBO;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.db.IDataSourceController;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;

/**
 * <p>[概 要] Eis発呼の初期処理終了処理を管理します。</p>
 * <p>[詳 細] 発呼の初期化されているIPアドレスを保有します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 友彦
 * @author 2006/02/16 重井 真 CWK2-0089 SI3 バグ修正
 */
public final class OutBoundEisApplicationManager {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OutBoundEisApplicationManager.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログ出力用の MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(OutBoundEisApplicationManager.class);

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static final OutBoundEisApplicationManager instance
        = new OutBoundEisApplicationManager();

    /**
     * 発呼先サーバ単位での 発呼先IPアドレスのリスト を保有するマップです。
     */
    private Map outBoundMap = new HashMap();

    /**
     * プライベートロックです。
     */
    private final Object lock = new Object();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private OutBoundEisApplicationManager() {
    }

    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * @return このクラスのインスタンス
     */
    public static OutBoundEisApplicationManager getInstance() {
        return instance;
    }

    /**
     * <p>[概 要] Eis発呼の初期処理を管理します。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>指定サーバ種別のIPアドレスを取得します。</li>
     * <li>取得したIPアドレスの発呼の設定ファイルがなければ取得します。</li>
     * <li>取得したIPアドレスの発呼の初期処理がなされてなければ初期化します。</li>
     * <li>取得したIPアドレスにないの発呼の初期処理がなされているものを終了します。</li>
     * <li>発呼の初期化されているIPアドレスを保持します。/li>
     * </ol>
     * <p>[備 考] 特にありません。</p>
     * @param params パラメータ
     * @throws OutBoundManagerException 例外が発生した場合
     */
    public void initialize(OutBoundEisApplicationParameters params) throws OutBoundManagerException {

        IDataSourceController dsc = DataSourceControllerProxy.getInstance();
        int opcSbtCd = dsc.getPrimaryOpcSbtCd();

        // サーバ管理テーブルから発呼先サーバのIPアドレスをすべて取得
        BusinessComponentContext context = new BusinessComponentContext();
        DestinationAddressInfoBO bo = new DestinationAddressInfoBO();
        bo.setOpcSbtCd(opcSbtCd);
        bo.setServerSbt(params.getServerSbt());
        context.put(DestinationAddressInfoBO.MAPPING_KEY, bo);
        DestinationAddressGetBT bt = new DestinationAddressGetBT(context);
        try {
            bt.action();
        } catch (BusinessComponentException e) {
            throw new OutBoundManagerException(e.getMessage(), e);
        } catch (EscapeBusinessComponentException e) {
            throw new OutBoundManagerException(e.getMessage(), e);
        }

        synchronized (lock) {
            // 既に初期化されているEisアプリケーションのIPリスト
            List oldIpList = null;
            if (outBoundMap.containsKey(params.getEisApplicationPrefix())) {
                oldIpList = (List) outBoundMap.get(params.getEisApplicationPrefix());
            }
            // サーバ管理テーブルから取得したIPリスト
            List newIpList = bo.getIpList();

            CommonEisManager em = CommonEisManager.getInstance();

            // サーバ管理テーブルから取得したIPリスト内で、
            // 既に初期化されているEisアプリケーションのIPリストにないものを
            // 設定ファイルがないものは作成して初期化
            Iterator newIpListIt = newIpList.iterator();
            String newIpAdddress;
            //CWK2-0089 SI3 修正開始
            //while (newIpListIt.hasNext()) {
            //    newIpAdddress = (String) newIpListIt.next();
            //    if (oldIpList == null || !oldIpList.contains(newIpAdddress)) {
            //        OutBoundConfigCreater.createConfig(newIpAdddress
            //                                        , params.getEisApplicationPrefix()
            //                                        , params.getConnectionFactoryPrefix());
            //        try {
            //            em.initialize(
            //                    OutBoundEisApplicationUtil.getEisApplicationName(newIpAdddress
            //                                            , params.getEisApplicationPrefix())
            //                    , params.getConnectionFactoryPrefix() + ".xml");
            //        } catch (ComwareAppInitFinException e) {
            //            throw new OutBoundManagerException(e.getMessage(), e);
            //        }
            //    }
            //}
            try {
                while (newIpListIt.hasNext()) {
                    newIpAdddress = (String) newIpListIt.next();
                    if (oldIpList == null || !oldIpList.contains(newIpAdddress)) {
                        OutBoundConfigCreater.createConfig(newIpAdddress
                                                        , params.getEisApplicationPrefix()
                                                        , params.getConnectionFactoryPrefix());
                        em.initialize(
                                OutBoundEisApplicationUtil.getEisApplicationName(newIpAdddress
                                                        , params.getEisApplicationPrefix())
                                , params.getConnectionFactoryPrefix() + ".xml");
                    }
                }
            } catch (ComwareAppInitFinException e) {
                throw new OutBoundManagerException(e.getMessage(), e);
            }
            //CWK2-0089 SI3 修正終了

            // 既に初期化されているEisアプリケーションのIPリスト内で、
            // サーバ管理テーブルから取得したIPリストにないものを終了
            if (oldIpList != null) {
                Iterator oldIpListIt = oldIpList.iterator();
                String oldIpAdddress;
                //CWK2-0089 SI3 修正開始
                //while (oldIpListIt.hasNext()) {
                //    oldIpAdddress = (String) oldIpListIt.next();
                //    if (!newIpList.contains(oldIpAdddress)) {
                //        try {
                //            em.terminate(OutBoundEisApplicationUtil.getEisApplicationName(oldIpAdddress
                //                        , params.getEisApplicationPrefix()));
                //        } catch (ComwareAppInitFinException e) {
                //            throw new OutBoundManagerException(e.getMessage(), e);
                //        }
                //    }
                //}
                try {
                    while (oldIpListIt.hasNext()) {
                        oldIpAdddress = (String) oldIpListIt.next();
                        if (!newIpList.contains(oldIpAdddress)) {
                            em.terminate(OutBoundEisApplicationUtil.getEisApplicationName(oldIpAdddress
                                        , params.getEisApplicationPrefix()));
                        }
                    }
                } catch (ComwareAppInitFinException e) {
                    throw new OutBoundManagerException(e.getMessage(), e);
                }
                //CWK2-0089 SI3 修正終了
            }
            // Mapに保持
            outBoundMap.put(params.getEisApplicationPrefix(), newIpList);
        }
    }

    /**
     * <p>[概 要] Eis発呼の終了処理を管理します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param params パラメータ
     * @throws OutBoundManagerException 例外が発生した場合
     */
    public void terminate(OutBoundEisApplicationParameters params) throws OutBoundManagerException {

        CommonEisManager em = CommonEisManager.getInstance();

        synchronized (lock) {
            // 初期化されているEisアプリケーションのIPリスト
            List ipList = null;
            if (outBoundMap.containsKey(params.getEisApplicationPrefix())) {
                ipList = (List) outBoundMap.get(params.getEisApplicationPrefix());
            }
            Iterator ipListIt = ipList.iterator();
            String ipAdddress;
            while (ipListIt.hasNext()) {
                ipAdddress = (String) ipListIt.next();
                try {
                    em.terminate(OutBoundEisApplicationUtil.getEisApplicationName(ipAdddress
                                                                   , params.getEisApplicationPrefix()));
                } catch (ComwareAppInitFinException e) {
                    throw new OutBoundManagerException(e.getMessage(), e);
                } finally {
                    ipListIt.remove();
                }
            }
        }
    }

}

/*
 * $Log: OutBoundEisApplicationManager.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

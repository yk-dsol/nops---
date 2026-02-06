package jp.co.ntt_f.ops.client.monitoring.control.commonitormanage;

import java.util.Hashtable;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.CommonOpcInfoMap;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.MonitorInfoManage;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.OpcSbtDivGet;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;
import jp.co.nttcom.raspberry.services.control.IRaspberryFinalizer;
import jp.co.nttcom.raspberry.services.control.IRaspberryInitializer;

/**
 * <p>[概 要] 監視情報管理ディスパッチャー初期処理及び終了処理を定義します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大崎 康彦
 */
public final class MonitorInfoManageCsMessageDispatcherInitFin
    implements IRaspberryInitializer, IRaspberryFinalizer {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitorInfoManageCsMessageDispatcherInitFin.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(MonitorInfoManageCsMessageDispatcherInitFin.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MonitorInfoManageCsMessageDispatcherInitFin() {

    }


    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 引数の Hashtable を監視情報管理ディスパッチャーに引き継ぎます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param args 初期処理に必要なパラメータを格納した Hashtable
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    public void initialize(Hashtable args) throws ComwareAppInitFinException {

        if (MHH.isDebug()) {
            MHH.debug("監視情報管理ディスパッチャー処理開始");
        }
        // ディスパッチャー初期処理を実行
        MonitorInfoManageCsMessageDispatcher.getInstance().initialize(args);
        // サーバから東西OPC識別CD取得し、警報キャッシュに格納
        OpcSbtDivGet.getOpcInfo();
        // 警報キャッシュより東西OPC識別情報を取得し、共通東西OPC識別情報に設定
        CommonOpcInfoMap.getInstance().readOpcInfo();
        // 監視情報管理のインスタンス生成
        MonitorInfoManage monitorInfo = new MonitorInfoManage();
        // 監視情報管理ディスパッチャーにCS間メッセージのリスナーを登録
        MonitorInfoManageCsMessageDispatcher.getInstance().addCsMessageListener(monitorInfo);

    }


    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] 何もしません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param args 終了処理に必要なパラメータを格納した Hashtable
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    public void terminate(Hashtable args) throws ComwareAppInitFinException {
    }

}


/*
 * $Log: MonitorInfoManageCsMessageDispatcherInitFin.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
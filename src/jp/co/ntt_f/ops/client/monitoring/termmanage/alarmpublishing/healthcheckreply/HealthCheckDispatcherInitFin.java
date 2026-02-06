package jp.co.ntt_f.ops.client.monitoring.termmanage.alarmpublishing.healthcheckreply;

import java.util.Hashtable;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;
import jp.co.nttcom.raspberry.services.control.IRaspberryInitializer;
import jp.co.nttcom.raspberry.services.control.IRaspberryFinalizer;

/**
 * <p>[概 要] ヘルスチェックディスパッチャー初期処理及び終了処理を定義します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大藪 有理
 */
public final class HealthCheckDispatcherInitFin implements IRaspberryInitializer, IRaspberryFinalizer {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: HealthCheckDispatcherInitFin.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public HealthCheckDispatcherInitFin() {
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 引数の Hashtable をヘルスチェックディスパッチャーに引き継ぎます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param args 初期処理に必要なパラメータを格納した Hashtable
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    public void initialize(Hashtable args) throws ComwareAppInitFinException {

        MessageHandlerUtil.getMessageHandlingHelper(HealthCheckDispatcherInitFin.class).debug("ヘルスチェックディスパッチャー処理開始");

        // ヘルスチェックディスパッチャーを取得
        HealthCheckDispatcher dispatcher = HealthCheckDispatcher.getInstance();
        // ヘルスチェックディスパッチャー初期処理を実行
        dispatcher.initialize(args);
        // ヘルスチェックディスパッチャーにヘルスチェック要求電文のリスナーを登録
        dispatcher.addCsMessageListener(new HealthCheckReplyListener());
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
 * $Log: HealthCheckDispatcherInitFin.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
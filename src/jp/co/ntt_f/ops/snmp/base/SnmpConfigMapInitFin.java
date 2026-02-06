package jp.co.ntt_f.ops.snmp.base;

import java.util.Hashtable;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;
import jp.co.nttcom.raspberry.services.control.IRaspberryFinalizer;
import jp.co.nttcom.raspberry.services.control.IRaspberryInitializer;

/**
 * <p>[概 要] SnmpConfigMap の初期処理、および終了処理を定義します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, Parts 6.3, Westhawk's SNMP stack 4.13</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 友彦
 */
public class SnmpConfigMapInitFin implements IRaspberryInitializer, IRaspberryFinalizer {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SnmpConfigMapInitFin.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ出力です。
     */
    private static final MessageHandlingHelper MHH =
            MessageHandlerUtil.getMessageHandlingHelper(SnmpConfigMapInitFin.class);

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 引数の Hashtable に SnmpConfigMap にその Hashtable を引き継ぎます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param args 初期処理に必要なパラメータを格納した Hashtable
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    public void initialize(Hashtable args) throws ComwareAppInitFinException {

        MHH.debug("SnmpConfigMap initialize() start");

        Hashtable newArgs = new Hashtable(args);
        SnmpConfigMap.initialize(newArgs);

        MHH.debug("SnmpConfigMap initialize() end");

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
 * $Log: SnmpConfigMapInitFin.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

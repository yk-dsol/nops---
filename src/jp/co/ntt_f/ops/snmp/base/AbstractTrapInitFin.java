package jp.co.ntt_f.ops.snmp.base;

import java.util.Hashtable;

import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;
import jp.co.nttcom.raspberry.services.control.IRaspberryFinalizer;
import jp.co.nttcom.raspberry.services.control.IRaspberryInitializer;

/**
 * <p>[概 要] Trap処理クラスのスーパークラスです。</p>
 * <p>[詳 細] Trap処理に関連した初期処理、および終了処理を定義します。</p>
 * <p>[備 考] サブクラスでTrap受信時の処理を実装します。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, Parts 6.3, Westhawk's SNMP stack 4.13</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
public abstract class AbstractTrapInitFin implements IRaspberryInitializer,
                                                         IRaspberryFinalizer,
                                                         ITrap {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractTrapInitFin.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * Trap受信クラスです。
     */
    private final TrapReceiver receiver = new TrapReceiver();

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param args 初期処理に必要なパラメータを格納した Hashtable
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    public void initialize(Hashtable args) throws ComwareAppInitFinException {

        // Trap受信クラスの初期処理を実行
        receiver.initialize(this);
    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param args 終了処理に必要なパラメータを格納した Hashtable
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    public void terminate(Hashtable args) throws ComwareAppInitFinException {

        // Trap受信クラスの終了処理を実行
        receiver.terminate();
    }

}

/*
 * $Log: AbstractTrapInitFin.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

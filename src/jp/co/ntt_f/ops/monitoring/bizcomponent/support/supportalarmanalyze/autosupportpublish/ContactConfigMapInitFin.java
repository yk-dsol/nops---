package jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.autosupportpublish;

import java.util.Hashtable;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;
import jp.co.nttcom.raspberry.services.control.IRaspberryFinalizer;
import jp.co.nttcom.raspberry.services.control.IRaspberryInitializer;

/**
 * <p>[概 要] ContactConfigMap の初期処理、および終了処理を定義します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 葛西 孝史
 */
public final class ContactConfigMapInitFin
                        implements IRaspberryInitializer,  IRaspberryFinalizer {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ContactConfigMapInitFin.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ出力。
     */
    private static final MessageHandlingHelper MHH =
                new MessageHandlingHelper(ContactConfigMapInitFin.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ContactConfigMapInitFin() {
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 引数の Hashtable をContactConfigMap にそ引き継ぎます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param arg0 初期処理に必要なパラメータを格納した Hashtable
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    public void initialize(Hashtable arg0) throws ComwareAppInitFinException {

        if (MHH.isDebug()) {
            MHH.debug("ContactConfigMapInitFin initialize() start");
        }

        Hashtable newArgs = new Hashtable(arg0);
        ContactConfigMap.initialize(newArgs);

        if (MHH.isDebug()) {
            MHH.debug("ContactConfigMapInitFin initialize() end");
        }
    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] 何もしません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param arg0 終了処理に必要なパラメータを格納した Hashtable
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    public void terminate(Hashtable arg0) throws ComwareAppInitFinException {
    }

}

/*
 * $Log: ContactConfigMapInitFin.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

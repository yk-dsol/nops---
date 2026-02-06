package jp.co.ntt_f.ops.monitoring.base.services.publisher;

import java.util.Hashtable;

import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;
import jp.co.nttcom.raspberry.services.control.IRaspberryFinalizer;
import jp.co.nttcom.raspberry.services.control.IRaspberryInitializer;

/**
 * <p>[概 要] MessagePublisher の初期処理・終了処理を定義します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class MessagePublisherInitFin
    implements IRaspberryInitializer, IRaspberryFinalizer
{

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MessagePublisherInitFin.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MessagePublisherInitFin() {
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] MessagePublisher#initialize へ処理を委譲します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param args 初期処理パラメータを格納した Hashtable
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    public void initialize(Hashtable args) throws ComwareAppInitFinException {

        MessagePublisher msgPublisher = MessagePublisher.getInstance();
        msgPublisher.initialize();

    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] MessagePublisher#terminate へ処理を委譲します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param args 終了処理パラメータを格納した Hashtable
     * @throws ComwareAppInitFinException 終了処理に失敗した場合
     */
    public void terminate(Hashtable args)  throws ComwareAppInitFinException {

        MessagePublisher msgPublisher = MessagePublisher.getInstance();
        msgPublisher.terminate();

    }

}

/*
 * $Log: MessagePublisherInitFin.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

package jp.co.ntt_f.ops.client.operation.common.endreqaccept;

import java.util.Hashtable;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;
import jp.co.nttcom.raspberry.services.control.IRaspberryInitializer;
import jp.co.nttcom.raspberry.services.control.IRaspberryFinalizer;


/**
 * <p>[概 要] 終了要求送信処理の初期処理及び終了処理を定義します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public final class EndReqSenderInitFin implements IRaspberryInitializer, IRaspberryFinalizer {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EndReqSenderInitFin.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(EndReqSenderInitFin.class);

    /**
     * 初期処理名称名称です。
     */
    private static final String INITIALIZE_NAME = "終了要求送信初期処理";

    /**
     * 終了処理名称です。
     */
    private static final String TERMINATE_NAME = "終了要求送信終了処理";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EndReqSenderInitFin() {
    }


    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param args 初期処理に必要なパラメータを格納した Hashtable
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    public void initialize(Hashtable args) throws ComwareAppInitFinException {

        if (MHH.isDebug()) {
            MHH.debug(INITIALIZE_NAME + "(Start)");
        }

        try {
            EndReqSender.getInstance().executeEndReqSend();
        } catch (ComwareAppInitFinException e) {
            // 終了要求管理でエラーが発生しても何もしない
            if (MHH.isDebug()) {
                MHH.debug("ComwareAppInitFinExceptionが発生しましたが処理を続行します。");
            }
        }

        if (MHH.isDebug()) {
            MHH.debug(INITIALIZE_NAME + "(End)");
        }
    }


    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param args 終了処理に必要なパラメータを格納した Hashtable
     * @throws ComwareAppInitFinException 終了処理に失敗した場合
     */
    public void terminate(Hashtable args) throws ComwareAppInitFinException {

        if (MHH.isDebug()) {
            MHH.debug(TERMINATE_NAME + "(Start) ");
        }

        EndReqSender.getInstance().executeEndReqSend();

        if (MHH.isDebug()) {
            MHH.debug(TERMINATE_NAME + "(End) ");
        }
    }
}

/*
 * $Log: EndReqSenderInitFin.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
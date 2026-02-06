package jp.co.ntt_f.ops.client.monitoring.termmanage.alarmpublishing.publishingconnect;

import java.util.Hashtable;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;
import jp.co.nttcom.raspberry.services.control.IRaspberryInitializer;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;

/**
 * <p>[概 要] 配信接続要求機能です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 戸谷 孝太郎
 */
public final class PublishingConnectInitializer implements IRaspberryInitializer {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = "$Id: PublishingConnectInitializer.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(PublishingConnectInitializer.class);

    /**
     * 機能名称です。
     */
    private static final String FUNCTION_NAME = "配信接続要求機能";

    /**
     * <p>[概 要] コンストラクタ。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public PublishingConnectInitializer() {
    }

    /**
     * <p>[概 要] 配信接続機能を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param args 初期処理に必要なパラメータ
     * @throws ComwareAppInitFinException 初期処理に失敗した場合の例外
     */
    public void initialize(Hashtable args) throws ComwareAppInitFinException {

        if (MHH.isDebug()) {
            MHH.debug("Start " + this.getClass().getName());
        }

        PublishingConnect.getInstance().sendPublishConnect();

        if (MHH.isDebug()) {
            MHH.debug("End " + this.getClass().getName());
        }
    }
}

/*
 * $Log: PublishingConnectInitializer.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

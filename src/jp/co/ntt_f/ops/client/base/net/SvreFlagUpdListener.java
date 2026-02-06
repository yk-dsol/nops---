package jp.co.ntt_f.ops.client.base.net;

import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.control.ICsMessageListener;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.severedestruction.SvreFlagUpdBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 激甚フラグ更新要求電文のリスナーです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西村 正英
 */
public class SvreFlagUpdListener implements ICsMessageListener {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SvreFlagUpdListener.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SvreFlagUpdListener.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SvreFlagUpdListener() {
    }

    /**
     * <p>[概 要] サーバからのメッセージ受信通知を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message サーバから受信したメッセージ
     */
    public void csMessageArrived(ICsMessage message) {

        // メッセージIDを判定
        if (message.getMessageId().equals(SvreFlagUpdBO.MESSAGE_ID)) {

            // デバック出力の場合
            if (MHH.isDebug()) {

                MHH.debug("激甚フラグ更新要求電文が届きました");
            }

            // 激甚フラグ更新要求電文に設定
            SvreFlagUpdBO requestMessage = (SvreFlagUpdBO) message;
            // 東西OPC識別CDを取得
            int opcSbtCd = requestMessage.getOpcSbtCd();
            // 激甚フラグを取得
            int gekijinFlg = requestMessage.getGekijinFlg();

            // 端末共通情報を取得
            ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();

            // 東西OPC識別CDを判定
            if (opcSbtCd == OpsSbtCdConstants.EAST) {

                // 東OPC激甚フラグを設定
                clientInfo.setEastOpcSvreFlag(gekijinFlg);

                // 全国監視端末の場合
                if (clientInfo.isCommunicationAllAreasClient()) {

                    switch (gekijinFlg) {
                    // 激甚フラグが｢激甚運用中｣の場合
                    case GekijinFlgConstants.SEVERE_OPERATION:

                        // 西OPC激甚フラグを初期値｢INT_NULL｣に設定
                        clientInfo.setWestOpcSvreFlag(NullValueConstants.INT_NULL);
                        break;
                    // 激甚フラグが｢切替・引取中｣の場合
                    case GekijinFlgConstants.CHANGE_RECEIPT:

                        // 西OPC激甚フラグを｢切替・引渡中｣に設定
                        clientInfo.setWestOpcSvreFlag(GekijinFlgConstants.CHANGE_DELIVERY);
                        break;
                    // 激甚フラグが｢切戻し・引渡中｣の場合
                    case GekijinFlgConstants.RETURN_DELIVERY:

                        // 常駐パスの再接続を行うスレッドを開始(西OPC)
                        CommunicationClient.getInstance().startOpcPathReconnector(OpsSbtCdConstants.WEST);
                        break;
                    default:

                        break;
                    }
                }
            } else {

                // 西OPC激甚フラグを設定
                clientInfo.setWestOpcSvreFlag(gekijinFlg);

                // 全国監視端末の場合
                if (clientInfo.isCommunicationAllAreasClient()) {

                    switch (gekijinFlg) {
                    // 激甚フラグが｢激甚運用中｣の場合
                    case GekijinFlgConstants.SEVERE_OPERATION:

                        // 東OPC激甚フラグを初期値｢INT_NULL｣に設定
                        clientInfo.setEastOpcSvreFlag(NullValueConstants.INT_NULL);
                        break;
                    // 激甚フラグが｢切替・引取中｣の場合
                    case GekijinFlgConstants.CHANGE_RECEIPT:

                        // 東OPC激甚フラグを｢切替・引渡中｣に設定
                        clientInfo.setEastOpcSvreFlag(GekijinFlgConstants.CHANGE_DELIVERY);
                        break;
                    // 激甚フラグが｢切戻し・引渡中｣の場合
                    case GekijinFlgConstants.RETURN_DELIVERY:

                        // 常駐パスの再接続を行うスレッドを開始(東OPC)
                        CommunicationClient.getInstance().startOpcPathReconnector(OpsSbtCdConstants.EAST);
                        break;
                    default:

                        break;
                    }
                }
            }
        }
    }
}

/*
 * $Log: SvreFlagUpdListener.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
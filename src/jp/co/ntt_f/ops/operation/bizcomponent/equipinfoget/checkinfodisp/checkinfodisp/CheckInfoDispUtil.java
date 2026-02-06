package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.checkinfodisp.checkinfodisp;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.message.cs.equipinfoget.checkinfodisp.checkinfodisp.CheckInfoGetRsltMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 診断情報表示機能のユーティリティクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/22 v2_2-22 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/22 野崎 啓史 初版
 */
final class CheckInfoDispUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CheckInfoDispUtil.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(CheckInfoDispUtil.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private CheckInfoDispUtil() {
    }

    /**
     * <p>[概 要] 該当データ無しの場合の処理結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param responseBO 返却パラメータ
     * @param messageId メッセージID
     */
    static void setNoData(CheckInfoGetRsltMsgBO responseBO, String messageId) {

        if (MHH.isDebug()) {
            MHH.debug("[処理結果]該当データ無し メッセージID : " + messageId);
        }
        responseBO.setProcessResult(CheckInfoGetRsltMsgBO.NO_DATA);
        responseBO.setDialogMessageId(messageId);
        responseBO.setDialogMessage(MessageHandlerUtil.getMessage(messageId));
    }

}

/*
 * $Log: CheckInfoDispUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
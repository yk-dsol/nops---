package jp.co.ntt_f.ops.client.support.common;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.support.support.alarm.systemalarmsetup.SystemAlarmSetupCL;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 監視区域情報を取得するクラスへ渡すパラメータを設定するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 千葉 哲也
 */
public class SComMonitoringAreaParamSetter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComMonitoringAreaParamSetter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(SystemAlarmSetupCL.class);

    /**
     * 激甚区分が「東激甚運用中」であることを示します。
     */
    private static final String SEVERE_KBN_EAST = "1";

    /**
     * 激甚区分が「西激甚運用中」であることを示します。
     */
    private static final String SEVERE_KBN_WEST = "2";

    /**
     * 激甚区分が「通常運用中」であることを示します。
     */
    private static final String SEVERE_KBN_USUALLY = "0";

    /**
     * <p>[概 要] 激甚状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通常運用中 or 激甚運用中
     */
    public static int getGekijinFlg() {
        // 激甚状態をセットします。
        int gekijinFlg = NullValueConstants.INT_NULL;
        // 激甚区分の取得
        String svreKbn = ClientCommonInfo.getInstance().getSvreKbn();
        if (svreKbn.equals(SEVERE_KBN_USUALLY)) {
            // 通常運用中
            gekijinFlg = GekijinFlgConstants.USUALLY_OPERATION;

        } else if (svreKbn.equals(SEVERE_KBN_EAST) || svreKbn.equals(SEVERE_KBN_WEST)) {
            // 激甚運用中
            gekijinFlg = GekijinFlgConstants.SEVERE_OPERATION;
        }
        return gekijinFlg;
    }
}

/*
 * $Log: SComMonitoringAreaParamSetter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */


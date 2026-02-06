package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.commtrblmanage.commtrblmanage;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.message.eis.node.MsgAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.common.AbstractAlarmInfoGroup;
import jp.co.ntt_f.ops.message.eis.node.common.util.GetMsgInstance;
import jp.co.ntt_f.ops.message.eis.node.group.AlarmInfoList;
import jp.co.ntt_f.ops.message.eis.node.items.MsgKind;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] ＵＮＩＴ通信異常処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 貞祥
 */
final class UNITCommTrblBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UNITCommTrblBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＵＮＩＴ通信異常処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(UNITCommTrblBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public UNITCommTrblBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        // 警報情報電文の取得
        MsgAlarmInfoBO msgAlarmInfoBO = (MsgAlarmInfoBO)context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        // 警報一覧を取得
        AlarmInfoList alarmInfoList = msgAlarmInfoBO.getAlarmInfoList();

        // 警報情報を取得
        AbstractAlarmInfoGroup alarmInfoGroup = (AbstractAlarmInfoGroup)alarmInfoList.get(0);

        // 電文種別を取得
        MsgKind msgKind = alarmInfoGroup.getMsgKind();

        IBusinessComponent bc;
        // 電文種別がＵＮＩＴ通信異常の場合
        if (GetMsgInstance.isUNITCommAlarmInfo(msgKind)) {

            // 警報識別詳細ＣＤがＳＬＵ通信異常の場合
            if (alarmInfoGroup.getKeihoSistCd().getValue() == KeihoSistCdConstants.SLU_COMM_ERROR) {

                // ＳＬＵ通信異常処理を呼び出す
                bc = new SLUCommTrblBC(context);
                bc.action();

            // 警報識別詳細ＣＤがＭＬＵ通信異常の場合
            } else if (alarmInfoGroup.getKeihoSistCd().getValue() == KeihoSistCdConstants.MLU_COMM_ERROR) {

                // ＭＬＵ通信異常処理を呼び出す
                bc = new MLUCommTrblBC(context);
                bc.action();

            // 警報識別詳細ＣＤがＦＵ通信異常の場合
            } else if (alarmInfoGroup.getKeihoSistCd().getValue() == KeihoSistCdConstants.FU_COMM_ERROR) {

                // ＦＵ通信異常処理を呼び出す
                bc = new FUCommTrblBC(context);
                bc.action();

            // 不正な電文種別の場合は電文の妥当性エラー
            } else {
                writeMsgValidLog();
                throw new EscapeBusinessComponentException();
            }

        } else {
            // 不正な電文種別の場合は電文の妥当性エラー
            writeMsgValidLog();
            throw new EscapeBusinessComponentException();
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "終了");
        }
    }

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }
}

/*
 * $Log: UNITCommTrblBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

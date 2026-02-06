package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.commtrblmanage.commtrblmanage;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.eis.node.MsgAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.common.AbstractAlarmInfoGroup;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 装置通信異常処理（地気）クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 貞祥
 */
public final class EquipCommTrblBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipCommTrblBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "装置通信異常処理（地気）";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(EquipCommTrblBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public EquipCommTrblBC(BusinessComponentContext context) {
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

        IBusinessComponent bc;

        // 警報情報電文の取得します。
        AbstractEditAlarmInfoGroup editAlarmInfoGroup
            = (AbstractEditAlarmInfoGroup)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_GROUP_KEY);

        // 警報情報（地気）電文の取得します。
        AbstractAlarmInfoGroup alarmInfoGroup = editAlarmInfoGroup.getAlarmInfoGroup();

        // 共通通信異常管理情報取得処理を呼び出す
        bc = new CommonCommTrblGetStatChgBC(context);
        bc.action();
        // 通信異常管理情報取得
        CommTrblAlarmGetBO commTrblAlarmGetBO
            = (CommTrblAlarmGetBO)context.get(CommTrblAlarmGetBO.COMM_TRBL_ALARM_MSG_KEY);

        // 共通電文編集処理を呼び出す
        bc = new CommonMsgEditBC(context);
        bc.action();

        // 受信した電文の発生・復旧フラグが発生の場合
        if (alarmInfoGroup.getHeHuFlg().isGen()) {
            // 対象地気の通信異常警報が通信異常マスク中の場合
            if (commTrblAlarmGetBO.getHeHuFlg() == HeHuFlgConstants.RESTORATION) {

                // 共通通信異常管理情報更新処理（発生）を呼び出す
                bc = new CommonCommTrblUpdGenBC(context);
                bc.action();

                // 共通状態変化電文作成処理（単一）の作成
                bc = new CommonStatChgMagSinglBC(context);
                bc.action();

            // 対象地気の通信異常警報が復旧済みの場合
            } else if (commTrblAlarmGetBO.getHeHuFlg() == NullValueConstants.INT_NULL) {
                // 共通通信異常管理情報登録処理を呼び出す
                bc = new CommonCommTrblEntryBC(context);
                bc.action();

                // サーバ間通信機能送信処理（監視・対通信）
                bc = new ServerCommFuncSendCommBC(context);
                bc.action();
            }

        // 受信した電文の発生復旧フラグが復旧または、なしの場合
        } else if (alarmInfoGroup.getHeHuFlg().isRest() || alarmInfoGroup.getHeHuFlg().isNull()) {
            // テーブルの発生復旧フラグが発生中の場合
            if (commTrblAlarmGetBO.getHeHuFlg() == HeHuFlgConstants.GENERATING) {

                // 警報情報電文の取得
                MsgAlarmInfoBO msgAlarmInfoBO = (MsgAlarmInfoBO)context.get(IEisMessage.RECEIVED_MESSAGE_KEY);
                if (msgAlarmInfoBO.getMsgKind().isGroundChg()) {
                    // 装置通信異常 診断情報要求通知処理を呼び出す
                    bc = new EquipCheckInfoReqNoticeBC(context);
                    bc.action();
                }

                // 共通通信異常管理情報更新処理（復旧）を呼び出す
                bc = new CommonCommTrblUpdRestBC(context);
                bc.action();

                // タイマ再設定処理
                bc = new TimerResetupBC(context);
                bc.action();

            }
        // それ以外の場合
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
 * $Log: EquipCommTrblBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

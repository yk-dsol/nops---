package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.commtrblmanage.commtrblmanage;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.eis.node.common.AbstractAlarmInfoGroup;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 業務規制処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 津崎 真一
 */
public class RgltProcBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RgltProcBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "業務規制処理";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public RgltProcBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(RgltProcBC.class);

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

        // 警報情報電文の取得します。
        AbstractAlarmInfoGroup alarmInfoGroup = editAlarmInfoGroup.getAlarmInfoGroup();

        // 共通通信異常管理情報取得処理を呼び出す
        bc = new CommonCommTrblGetBC(context);
        bc.action();
        // 通信異常管理情報取得
        CommTrblAlarmGetBO commTrblAlarmGetBO
            = (CommTrblAlarmGetBO)context.get(CommTrblAlarmGetBO.COMM_TRBL_ALARM_MSG_KEY);

        // 業務規制用電文編集処理を呼び出す
        bc = new RgltMsgEditBC(context);
        bc.action();

        // 受信した電文の発生・復旧フラグが発生の場合
        if (alarmInfoGroup.getHeHuFlg().isGen()) {
            // テーブルの発生復旧フラグが復旧済みの場合
            if (commTrblAlarmGetBO.getHeHuFlg() == NullValueConstants.INT_NULL) {
                // 共通通信異常管理情報登録処理を呼び出す
                bc = new CommonCommTrblEntryBC(context);
                bc.action();
            }
        // 受信した電文の発生復旧フラグが復旧の場合
        } else if (alarmInfoGroup.getHeHuFlg().isRest()) {
            // テーブルの発生復旧フラグが発生中の場合
            if (commTrblAlarmGetBO.getHeHuFlg() == HeHuFlgConstants.GENERATING) {
                // 共通通信異常管理情報削除処理を呼び出す
                bc = new CommonCommTrblDeleteBC(context);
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
 * $Log: RgltProcBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.commtrblmanage.commtrblmanage;

import java.sql.SQLException;
import java.sql.Timestamp;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.eis.node.common.AbstractAlarmInfoGroup;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 計測しきい値逸脱初期情報電文処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 貞祥
 */
public final class MeasThrhldInitInfoMsgBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MeasThrhldInitInfoMsgBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "計測しきい値逸脱初期情報電文処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(MeasThrhldInitInfoMsgBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MeasThrhldInitInfoMsgBC(BusinessComponentContext context) {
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

        // 警報情報（計測）電文の取得します。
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
            // 対象計測の通信異常警報が通信異常マスク中の場合
            if (commTrblAlarmGetBO.getHeHuFlg() == HeHuFlgConstants.RESTORATION) {

                // 共通通信異常管理情報更新処理（発生）を呼び出す
                bc = new CommonCommTrblUpdGenBC(context);
                bc.action();

                // 共通状態変化電文作成処理（単一）の作成
                bc = new CommonStatChgMagSinglBC(context);
                bc.action();

                // 対象計測の通信異常警報が復旧済みの場合
            } else if (commTrblAlarmGetBO.getHeHuFlg() == NullValueConstants.INT_NULL) {
                // 共通通信異常管理情報登録処理を呼び出す
                bc = new CommonCommTrblEntryBC(context);
                bc.action();

                // サーバ間通信機能送信処理（監視・対通信）
                bc = new ServerCommFuncSendCommBC(context);
                bc.action();
            }
        // 受信した電文の発生・復旧フラグがなしの場合
        } else if (alarmInfoGroup.getHeHuFlg().isNull()) {
            // テーブルの発生復旧フラグが発生中の場合
            if (commTrblAlarmGetBO.getHeHuFlg() == HeHuFlgConstants.GENERATING) {
                // 共通通信異常管理情報更新処理（復旧）を呼び出す
                bc = new CommonCommTrblUpdRestBC(context);
                bc.action();

                // タイマ再設定処理
                bc = new TimerResetupBC(context);
                bc.action();

            // テーブルの発生復旧フラグが通信異常マスク中でマスク終了日時がＮＵＬＬの場合
            } else if (commTrblAlarmGetBO.getHeHuFlg() == HeHuFlgConstants.RESTORATION
                    && commTrblAlarmGetBO.getMskEndDt() == null) {

                // 通信異常管理情報を更新しタイマの再設定を行う
                commTrblManageUpd(context, commTrblAlarmGetBO.getKeihoId(), editAlarmInfoGroup.getTourokuMdt());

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

    /**
     * <p>[概 要] 通信異常管理情報を更新しタイマの再設定を行う。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @param keihoId 警報ＩＤ
     * @param tourokuMdt 時計情報（登録日時）
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    public void commTrblManageUpd(BusinessComponentContext context, long keihoId, Timestamp tourokuMdt)
        throws BusinessComponentException, EscapeBusinessComponentException {

        IBusinessComponent bc;
        // コネクションの取得を行います。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
        // BO作成
        ReCommStatJudgeBO reCommStatJudgeBO = new ReCommStatJudgeBO();
        // DBの作成
        ReCommStatJudgeUpdDAO reCommStatJudgeUpdDAO = new ReCommStatJudgeUpdDAO(null);
        // データセット
        reCommStatJudgeBO.setMskEndDt(tourokuMdt);
        reCommStatJudgeBO.setKeihoId(keihoId);

        try {
            // 更新処理
            int count = 0;
            count = reCommStatJudgeUpdDAO.update(conn, reCommStatJudgeBO);
            if (MHH.isDebug()) {
                MHH.debug(count + "件更新しました。");
            }
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        // タイマ再設定処理
        bc = new TimerResetupBC(context);
        bc.action();
    }
}

/*
 * $Log: MeasThrhldInitInfoMsgBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

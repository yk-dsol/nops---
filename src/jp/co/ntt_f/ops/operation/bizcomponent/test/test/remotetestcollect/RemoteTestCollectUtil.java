package jp.co.ntt_f.ops.operation.bizcomponent.test.test.remotetestcollect;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.services.timer.AbstractSchedulerTask;
import jp.co.ntt_f.ops.base.services.timer.BusinessComponentRunner;
import jp.co.ntt_f.ops.base.services.timer.DelayScheduleIterator;
import jp.co.ntt_f.ops.base.services.timer.IScheduleIterator;
import jp.co.ntt_f.ops.base.services.timer.ITimeSpan;
import jp.co.ntt_f.ops.base.services.timer.SimpleTimeSpan;
import jp.co.ntt_f.ops.base.services.timer.TimerService;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.common.util.db.OpcStateManager;
import jp.co.ntt_f.ops.message.eis.common.items.ChNo;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.AbstractEquipStatManageBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.EquipStatManageDistrbBC;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.RemoteTestManageIdDeleteReplyBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.RemoteTestManageIdDeleteReqBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 定時隔計測採取機能のユーティリティクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
final class RemoteTestCollectUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemoteTestCollectUtil.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デフォルトの遠隔試験タイムアウト時間です。
     */
    private static final int DEFAULT_TIMEOUT = 10;

    /**
     * 汎用コードマスタ「遠隔試験タイムアウト時間コード」のコード値です。
     */
    private static final String CODE_VALUE = "0";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(RemoteTestCollectUtil.class);


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private RemoteTestCollectUtil() {
    }

    /**
     * <p>[概 要] タイマ管理機能へタスクとスケジュール情報を登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param bc 起動するビジネスコンポーネント(ビジネストランザクション)
     * @param timeoutBO 遠隔試験タイムアウト通知電文
     * @param span 時間間隔
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public static void schedule(DBConnection conn, IBusinessComponent bc,
                                   RemoteTestTimeoutNoticeBO timeoutBO, ITimeSpan span) throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("遠隔試験タイムアウト通知電文：" + timeoutBO);
        }

        // タスク生成
        AbstractSchedulerTask task = new BusinessComponentRunner(bc, timeoutBO);

        // 永続化可能として設定
        task.setPersistable(true);

        // 現在の時間から一定の間隔を置き、一度だけ実行
        IScheduleIterator iterator = new DelayScheduleIterator(span);

        if (MHH.isDebug()) {
            MHH.debug("タスク実行時間の反復子：" + iterator);
        }

        TimerService timer = TimerService.getInstance();

        // タイマ管理機能にタスクを登録
        timer.schedule(timeoutBO.getOpcSbtCd(), task, iterator, conn);

    }

    /**
     * <p>[概 要] 設備状態管理機能へ遠隔試験管理ID削除を依頼します。</p>
     * <p>[詳 細] 設備状態管理機能へ遠隔試験管理ID削除要求電文を送信し、遠隔試験管理ID
     *            削除応答電文を受信します。</p>
     * <p>[備 考] 指定された遠隔試験管理ID削除要求電文の要求種別CDと処理種別CD
     *            以外の項目は呼び出し側で設定済みとします。</p>
     * @param context コンテキスト
     * @param reqBO 遠隔試験管理ID削除要求電文
     * @return 遠隔試験管理ID削除応答電文
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    public static RemoteTestManageIdDeleteReplyBO requestManageIdDelete
                  (BusinessComponentContext context, RemoteTestManageIdDeleteReqBO reqBO)
                  throws BusinessComponentException, EscapeBusinessComponentException {

        reqBO.setYoukyuSbt(YoukyuSbtConstants.REMOTE_TEST);
        reqBO.setProcSbt(AbstractEquipStatManageBO.PROCSBT_DELETE);

        if (MHH.isDebug()) {
            MHH.debug("遠隔試験管理ID削除要求電文：" + reqBO);
        }
        context.put(RemoteTestManageIdDeleteReqBO.PARAM_KEY, reqBO);

        // 設備状態管理振分処理実行
        EquipStatManageDistrbBC bc = new EquipStatManageDistrbBC(context);
        bc.action();
        RemoteTestManageIdDeleteReplyBO resBO = (RemoteTestManageIdDeleteReplyBO)
                                                 context.get(RemoteTestManageIdDeleteReplyBO.PARAM_KEY);
        if (MHH.isDebug()) {
            MHH.debug("遠隔試験管理ID削除応答電文：" + resBO);
        }

        return resBO;

    }

    /**
     * <p>[概 要] DBの型の値から電文項目のチャネル番号を生成します。</p>
     * <p>[詳 細] 指定された値がint型の論理的NULL値であれば値が空のチャネル番号を生成します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value DBの型のチャネル番号の値
     * @return 生成したチャネル番号
     */
    public static ChNo newChNo(int value) {

        ChNo chNo;

        if (value == NullValueConstants.INT_NULL) {
            chNo = new ChNo();
        } else {
            chNo = new ChNo(value);
        }

        return chNo;
    }

    /**
     * <p>[概 要] レコード更新者を返します。</p>
     * <p>[詳 細] 指定された個人ユーザIDがnullの場合は機能IDを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param personalUserId 個人ユーザID
     * @return レコード更新者
     */
    public static String getRecUpdateId(String personalUserId) {

        return (personalUserId == null ? RemoteTestCollectConstants.FUNCTION_ID : personalUserId);
    }

    /**
     * <p>[概 要] 激甚切替／切戻中かどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param opcSbtCd 東西OPC識別CD
     * @return 激甚状態が「切り替え・引き渡し中」または「切り戻し・引き取り中」の場合はtrue、
     *          それ以外の場合はfalse
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public static boolean isChangeGekijin(DBConnection conn, int opcSbtCd) throws SQLException {

        // 激甚状態を取得
        int gekijinFlg = OpcStateManager.getGekijinFlg(conn, opcSbtCd);
        if (MHH.isDebug()) {
            MHH.debug("激甚状態：" + gekijinFlg);
        }

        return (gekijinFlg == GekijinFlgConstants.CHANGE_DELIVERY
              || gekijinFlg == GekijinFlgConstants.RETURN_RECEIPT);

    }

    /**
     * <p>[概 要] 遠隔試験収集実行タイムアウト通知を依頼します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param opcSbtCd 東西OPC識別CD
     * @param userId ユーザID
     * @param ensknId 遠隔試験管理ID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public static void reqRemoteTestCollectActTimeout(DBConnection conn, int opcSbtCd,
                                            String userId, long ensknId) throws SQLException {

        // 汎用コードマスタから遠隔試験タイムアウト時間を取得
        int timeoutMinutes = MultipurpCodeManager.getTimerProperty
                            (conn, MultipurpCodeManager.REMOTETEST_TIMEOUT_TIME,
                             CODE_VALUE, MultipurpCodeManager.CODE_PROP1, DEFAULT_TIMEOUT);

        // 遠隔試験タイムアウト通知電文作成
        RemoteTestTimeoutNoticeBO timeoutBO = new RemoteTestTimeoutNoticeBO();
        timeoutBO.setOpcSbtCd(opcSbtCd);
        timeoutBO.setUserId(userId);
        timeoutBO.setEnsknId(ensknId);
        timeoutBO.setActionInterval(timeoutMinutes);

        // タイマ管理機能へ設定
        RemoteTestCollectUtil.schedule(conn, new RemoteTestActConfirmBT(), timeoutBO,
                                       new SimpleTimeSpan(0, 0, timeoutMinutes, 0));

    }

}

/*
 * $Log: RemoteTestCollectUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

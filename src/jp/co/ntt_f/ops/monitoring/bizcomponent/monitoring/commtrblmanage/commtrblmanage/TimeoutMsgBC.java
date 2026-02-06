package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.commtrblmanage.commtrblmanage;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
// v3_1-43 追加行
import java.util.ArrayList;
// v3_1-43 追加行
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.eis.items.common.OpcSbtCd;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.message.timer.ITimeoutMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.common.constants.MessageKindConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ReTushinCdConstants;
import jp.co.ntt_f.ops.common.constants.TikiTansiSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.TushinCFlgConstants;
// v3_1-43 追加行
import jp.co.ntt_f.ops.common.constants.MbFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.eis.node.SnmpCommTrblNoticeBO;
import jp.co.ntt_f.ops.message.eis.node.common.AbstractAlarmInfoGroup;
import jp.co.ntt_f.ops.message.eis.node.group.GroundAlarmInfoBO;
// v3_1-43 追加行
import jp.co.ntt_f.ops.message.eis.node.group.BkupREAlarmInfoBO;
// v3_1-43 削除行
//import jp.co.ntt_f.ops.message.eis.node.group.MURECommAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.group.RECommAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.group.UNITCommAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.items.BillId;
// CWK2-0128 MA 追加行
import jp.co.ntt_f.ops.message.eis.node.items.KeihoMskFlg;
import jp.co.ntt_f.ops.message.eis.node.items.KeihoSistCd;
import jp.co.ntt_f.ops.message.eis.node.items.MsgKind;
import jp.co.ntt_f.ops.message.eis.node.items.SotiId;
// CWK2-0128 MA 追加行
import jp.co.ntt_f.ops.message.eis.node.items.TidenMskFlg;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.alarmanalyzenotice.CommTrblMaskTimeoutBC;
// v3_1-43 追加行
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.BkupRETrblStatChgInfoGetDAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.BkupUnitTrblStatChgInfoGetDAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.BkupEquipTrblStatChgInfoGetDAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.BkupSNMPTrblStatChgInfoGetDAO;
// v3_1-43 追加行
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmpublishing.changemonitoralarm.ChangeMonitorAlarmBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.TimerResetupFlgConstants;
import jp.co.ntt_f.ops.monitoring.common.message.AlarmStatChgBO;
import jp.co.ntt_f.ops.monitoring.common.message.EditMsgAlarmInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.TimeoutInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.TimerSetupInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.ntt_f.ops.monitoring.common.message.group.AlarmStatChgGroup;
import jp.co.ntt_f.ops.monitoring.common.message.group.EditAlarmInfoList;
import jp.co.ntt_f.ops.monitoring.common.message.group.EditBkupREAlarmInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.group.EditMURECommAlarmInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.group.EditRECommAlarmInfoBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] タイムアウト電文処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] 2006/08/31 CWK2-0128 MA 対応。</p>
 * <p>[履 歴] 2007/05/10 CW22-7023SI 修正</p>
 * <p>[履 歴] 2008/01/21 v3_1-43 対応</p>
 * <p>Copyright(c) 2005, 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 貞祥
 * @author 2006/08/31 鈴木 加奈 CWK2-0128 MA 故障対応
 * @author 2007/05/10 大久保 彰 CW22-7023SI 修正
 * @author 2008/01/21 阿部 雄太 v3_1-43 対応
 */
public final class TimeoutMsgBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TimeoutMsgBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "タイムアウト電文処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(TimeoutMsgBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TimeoutMsgBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public TimeoutMsgBC(BusinessComponentContext context) {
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

        // コネクションの取得を行います。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // コンテキストからタイムアウト電文を取得します。
        TimeoutInfoBO timeoutInfoBO
            = (TimeoutInfoBO)context.get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);

        // 編集用警報情報電文設定
        EditMsgAlarmInfoBO editMsgAlarmInfoBO = new EditMsgAlarmInfoBO();
        // 編集用警報情報電文リスト設定
        EditAlarmInfoList editAlarmInfoList = editMsgAlarmInfoBO.getEditAlarmInfoList();

        // タイムアウト電文より東西ＯＰＣ識別ＣＤを編集用警報情報電文にコピー
        editMsgAlarmInfoBO.setOpcSbtCd(timeoutInfoBO.getOpcSbtCd());

        // 作成した編集用警報情報電文をコンテキストに設定
        context.put(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY, editMsgAlarmInfoBO);

        IBusinessComponent bc;

        // 状態変化通知電文の作成
        AlarmStatChgBO alarmStatChgBO = new AlarmStatChgBO();
        AlarmStatChgGroup alarmStatChgGroup = new AlarmStatChgGroup();
        // 状態変化電文を編集（ヘッダー項目）
        alarmStatChgBO.setOpcSbtCd(timeoutInfoBO.getOpcSbtCd());             // 東西ＯＰＣ識別ＣＤ
        alarmStatChgBO.setMessageKind(MessageKindConstants.STATUS_CHG);         // 電文種別

        // ＳＮＭＰ通信異常通知電文を作成
        SnmpCommTrblNoticeBO snmpCommTrblNoticeBO = new SnmpCommTrblNoticeBO();
        // ＳＮＭＰ通信異常通知電文を編集（ヘッダー項目）
        snmpCommTrblNoticeBO.setOpcSbtCd(new OpcSbtCd(timeoutInfoBO.getOpcSbtCd()));
        snmpCommTrblNoticeBO.setSenderFunctionId(
                new SenderFunctionId(FunctionConstants.COMM_TRBL_MANAGE_ID));
        snmpCommTrblNoticeBO.setSenderFunctionName(
                new SenderFunctionName(FunctionConstants.COMM_TRBL_MANAGE_NM));

        // CW22-7023SI 追加 開始
        // 装置Enより削除された通信異常管理EnのSNMP情報削除処理
        if (MHH.isDebug()) {
            MHH.debug("通信異常管理EnのSNMP情報削除処理　開始");
        }
        deleteSNMPCommTrblManageInfo(timeoutInfoBO, conn);
        if (MHH.isDebug()) {
            MHH.debug("通信異常管理EnのSNMP情報削除処理　終了");
        }
        // CW22-7023SI 追加 終了

        // システム日時取得
        SimpleDateFormat format = new SimpleDateFormat("yyyyMMddHHmmss");
        format.setLenient(false);
        Date date = format.parse(format.format(new Date()), new ParsePosition(0));
        Timestamp ts = new Timestamp(date.getTime());

        // タイムアウト情報取得処理（タイムアウト日時が現在以前のもの）
        List it = getTimeoutMsgGetBO(timeoutInfoBO, conn, ts);
        if (MHH.isDebug()) {
            MHH.debug("タイムアウト情報 " + it.toString());
        }

        TimeoutMsgGetBO timeoutMsgGetBO = new TimeoutMsgGetBO();

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "タイムアウト情報件数 [" + it.size() + "]");
        }

        Iterator itr = it.iterator();
        // 取得した情報件数分 処理を繰返します。
        while (itr.hasNext()) {
            // タイムアウト情報
            timeoutMsgGetBO = (TimeoutMsgGetBO)itr.next();
            // 警報識別詳細ＣＤがＲＥ通信異常で地気端子種別ＣＤが一般の場合
            if (timeoutMsgGetBO.getKeihoSistCd() == KeihoSistCdConstants.RE_COMM_ERROR
                    && timeoutMsgGetBO.getTikitansiSbtCd() == TikiTansiSbtCdConstants.GENERAL) {
                // 該当ＲＥのＲＥ通信状態判定ＣＤの取得
                if (getReTushinCd(context, timeoutMsgGetBO.getSotiId(), timeoutMsgGetBO.getKeihouId())) {
                    // 通信異常管理情報を削除
                    itr.remove();
                }
            }
        }

        // 通信異常管理情報を削除
        timeoutMsgGetBO.setBillId(timeoutInfoBO.getBillId());
        timeoutMsgGetBO.setEditTime(ts);
        deleteCommTrblManageInfo(timeoutMsgGetBO, conn);

        // タイマ再設定処理
        timerResetup(context, timeoutInfoBO.getBillId(), editMsgAlarmInfoBO.getOpcSbtCd());

        // 取得したデータが存在しない場合（マスク中に発生が起きた場合）
        if (it.size() <= 0) {
            if (MHH.isDebug()) {
                MHH.debug("取得したデータが存在しないので処理を行いません。");
            }
        } else {
            // 取得した情報件数分 処理を繰返します。
            for (int i = 0; i < it.size(); i++) {

                // タイムアウト情報
                timeoutMsgGetBO = (TimeoutMsgGetBO)it.get(i);

                // 編集用警報情報を取得
                AbstractEditAlarmInfoGroup editAlarmInfoGroup =
                    getEditAlarmInfoGroup(context, timeoutMsgGetBO, conn, timeoutMsgGetBO.getMskEndDt());

                // 編集用警報情報を編集用警報情報電文に設定
                editAlarmInfoList.add(editAlarmInfoGroup);

                // 状態変化電文を編集（明細項目）
                alarmStatChgGroup = getAlarmStatChgGroup(timeoutMsgGetBO, timeoutInfoBO);
                // 状態変化通知情報を状態変化通知情報電文に設定
                alarmStatChgBO.getAlarmStatChgList().add(alarmStatChgGroup);

                // v3_1-43追加
                // Ｂ系異常状態変化処理。
                bkupTrblStatChg(alarmStatChgBO, timeoutMsgGetBO, conn);
                // v3_1-43追加終了

                context.put(MonitoringMsgKeyConstants.EDIT_ALARM_GROUP_KEY, editAlarmInfoGroup);

                // サーバ間通信機能送信処理（監視・対通信）
                bc = new ServerCommFuncSendCommBC(context);
                bc.action();

            }

            // 作成した状態変化通知情報電文をコンテキストに設定
            if (alarmStatChgBO.getAlarmStatChgList().size() > 0) {
                // コンテキストに設定
                context.put(MonitoringMsgKeyConstants.STAT_CHG_MSG_KEY, alarmStatChgBO);

                // 監視SV警報変換機能を呼び出す
                bc = new ChangeMonitorAlarmBC(context);
                bc.action();

                // サーバ間通信機能送信処理（監視・対配信）を呼び出す
                bc = new ServerCommFuncSendPublishBC(context);
                bc.action();
            }

            // 警報分析通知機能の実行
            bc = new CommTrblMaskTimeoutBC(context);
            bc.action();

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

    // CW22-7023SI 追加 開始
    /**
     * <p>[概 要] 装置Enより削除済のSNMP情報を
     *　　　　　　通信異常管理Enより削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param timeoutInfoBO タイムアウト電文送信情報
     * @param conn コネクション
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    public void deleteSNMPCommTrblManageInfo(
            TimeoutInfoBO timeoutInfoBO,
            DBConnection conn)
        throws BusinessComponentException {

        // DBの作成
        TimeoutSNMPDeleteDAO timeoutSNMPDeleteDAO = new TimeoutSNMPDeleteDAO(null);

        if (MHH.isDebug()) {
            MHH.debug("timeoutInfoBO：" + timeoutInfoBO);
        }

        // 削除処理
        try {
            timeoutSNMPDeleteDAO.delete(conn, timeoutInfoBO);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }
    // CW22-7023SI 追加 終了

    /**
     * <p>[概 要] タイムアウト情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param timeoutInfoBO タイムアウト電文送信情報
     * @param conn コネクション
     * @param editTime 編集用日時
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @return タイムアウト情報
     */
    public List getTimeoutMsgGetBO(
            TimeoutInfoBO timeoutInfoBO,
            DBConnection conn,
            Timestamp editTime)
        throws BusinessComponentException {

        // BO作成
        TimeoutMsgGetBO timeoutMsgGetBO = new TimeoutMsgGetBO();
        // DBの作成
        TimeoutMsgGetDAO timeoutMsgGetDAO = new TimeoutMsgGetDAO(null);
        // データセット
        timeoutMsgGetBO.setBillId(timeoutInfoBO.getBillId());
        timeoutMsgGetBO.setEditTime(editTime);

        List it = null;
        //検索処理
        try {
            it = (List)timeoutMsgGetDAO.select(conn, timeoutMsgGetBO);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        return it;
    }

    /**
     * <p>[概 要] 通信異常管理情報を削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param timeoutMsgGetBO タイムアウト情報
     * @param conn コネクション
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    public void deleteCommTrblManageInfo(
            TimeoutMsgGetBO timeoutMsgGetBO,
            DBConnection conn)
        throws BusinessComponentException {

        // DBの作成
        ETushinMngDeleteDAO eTushinMngDeleteDAO = new ETushinMngDeleteDAO(null);

        // 削除処理
        try {
            eTushinMngDeleteDAO.delete(conn, timeoutMsgGetBO);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 資産管理会社（情報転送装置）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param timeoutMsgGetBO タイムアウト情報
     * @param conn コネクション
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @return タイムアウト情報
     */
    public int getSisnkaiCdTrans(TimeoutMsgGetBO timeoutMsgGetBO, DBConnection conn)
        throws BusinessComponentException {

        // BO作成
        AsstManageCOGetBO asstManageCOGetBO = new AsstManageCOGetBO();
        // DBの作成
        AsstManageCOGetTransDAO asstManageCOGetTransDAO = new AsstManageCOGetTransDAO(null);
        // データセット
        asstManageCOGetBO.setSotiId(timeoutMsgGetBO.getSotiId());

        int sisnkaiCd = NullValueConstants.INT_NULL;
        //検索処理
        try {
            Iterator it = asstManageCOGetTransDAO.select(conn, asstManageCOGetBO).iterator();
            if (it.hasNext()) {
                // タイムアウト情報
                AsstManageCOGetBO row = (AsstManageCOGetBO)it.next();
                sisnkaiCd = row.getSisnkaiCd();
            }
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        return sisnkaiCd;
    }

    /**
     * <p>[概 要] 資産管理会社（情報転送装置ユニット）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param timeoutMsgGetBO タイムアウト情報
     * @param conn コネクション
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @return タイムアウト情報
     */
    public int getSisnkaiCdUnit(TimeoutMsgGetBO timeoutMsgGetBO, DBConnection conn)
        throws BusinessComponentException {

        // BO作成
        AsstManageCOGetBO asstManageCOGetBO = new AsstManageCOGetBO();
        // DBの作成
        AsstManageCOGetUnitDAO asstManageCOGetUnitDAO = new AsstManageCOGetUnitDAO(null);
        // データセット
        asstManageCOGetBO.setSotiId(timeoutMsgGetBO.getSotiId());

        int sisnkaiCd = NullValueConstants.INT_NULL;
        //検索処理
        try {
            Iterator it = asstManageCOGetUnitDAO.select(conn, asstManageCOGetBO).iterator();
            if (it.hasNext()) {
                // タイムアウト情報
                AsstManageCOGetBO row = (AsstManageCOGetBO)it.next();
                sisnkaiCd = row.getSisnkaiCd();
            }
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        return sisnkaiCd;
    }

    /**
     * <p>[概 要] タイマ再設定処理。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @param billId ビルＩＤ
     * @param opcSbtCd 東西ＯＰＣ識別ＣＤ
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    public void timerResetup(BusinessComponentContext context, String billId, int opcSbtCd)
        throws BusinessComponentException, EscapeBusinessComponentException {

        try {
            // コネクションの取得を行います。
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            TimerSetupInfoBO timerSetupInfoBO
            = (TimerSetupInfoBO)context.get(MonitoringMsgKeyConstants.MONITOR_TIMER_SETUP_KEY);

            timerSetupInfoBO.setStartBC(new TimeoutMsgBT());
            timerSetupInfoBO.setFuncId(FunctionConstants.COMM_TRBL_MANAGE_ID);
            timerSetupInfoBO.setBillId(billId);
            timerSetupInfoBO.setOpcSbtCd(opcSbtCd);

            // BOの作成
            NextActSetupTimeBO nextActSetupTimeBO = new NextActSetupTimeBO();
            // DBの作成
            NextActSetupTimeGetDAO nextActSetupTimeGetDAO = new NextActSetupTimeGetDAO(null);
            // 次回実行設定日時検索条件を格納します。
            nextActSetupTimeBO.setBillId(billId);
            // マスク終了日時取得
            List nextActSetupTimeLst = (List)nextActSetupTimeGetDAO.select(conn, nextActSetupTimeBO);

            if (nextActSetupTimeLst.size() > 0) {
                // 取得した次回実行設定日時を格納します。
                NextActSetupTimeBO rowNextActSetup = (NextActSetupTimeBO)nextActSetupTimeLst.get(0);

                timerSetupInfoBO.setTimeoutDt(rowNextActSetup.getMskEndDt());
                // タイム再設定フラグを設定（更新）
                timerSetupInfoBO.setTimerResetupFlg(TimerResetupFlgConstants.UPDATE_NORMAL);

            } else {
                // タイム再設定フラグを設定（削除）
                timerSetupInfoBO.setTimerResetupFlg(TimerResetupFlgConstants.DELETE_NORMAL);
            }
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 資産管理会社（監視装置）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param timeoutMsgGetBO タイムアウト情報
     * @param conn コネクション
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @return タイムアウト情報
     */
    public int getSisnkaiCdMonitor(TimeoutMsgGetBO timeoutMsgGetBO, DBConnection conn)
        throws BusinessComponentException {

        // BO作成
        AsstManageCOGetBO asstManageCOGetBO = new AsstManageCOGetBO();
        // DBの作成
        AsstManageCOGetMonitorDAO asstManageCOGetMonitorDAO = new AsstManageCOGetMonitorDAO(null);
        // データセット
        asstManageCOGetBO.setSotiId(timeoutMsgGetBO.getSotiId());

        int sisnkaiCd = NullValueConstants.INT_NULL;
        //検索処理
        try {
            Iterator it = asstManageCOGetMonitorDAO.select(conn, asstManageCOGetBO).iterator();
            if (it.hasNext()) {
                // タイムアウト情報
                AsstManageCOGetBO row = (AsstManageCOGetBO)it.next();
                sisnkaiCd = row.getSisnkaiCd();
            }
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        return sisnkaiCd;
    }
    /**
     * <p>[概 要] 編集用警報情報電文を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @param timeoutMsgGetBO タイムアウト情報
     * @param conn ＤＢコネクション
     * @param mskEndDt マスク終了日時
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @return 編集用警報情報電文
     */
     public AbstractEditAlarmInfoGroup getEditAlarmInfoGroup(BusinessComponentContext context,
             TimeoutMsgGetBO timeoutMsgGetBO,
             DBConnection conn,
             Timestamp mskEndDt)
     throws BusinessComponentException, EscapeBusinessComponentException {

         // コンテキストからタイムアウト電文を取得します。
         TimeoutInfoBO timeoutInfoBO
             = (TimeoutInfoBO)context.get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);

         AbstractEditAlarmInfoGroup editAlarmInfoGroup;
         AbstractAlarmInfoGroup alarmInfoGroup;

         // 警報識別詳細ＣＤがＲＥ通信異常で地気端子種別ＣＤが一般の場合
         if (timeoutMsgGetBO.getKeihoSistCd() == KeihoSistCdConstants.RE_COMM_ERROR
                 && timeoutMsgGetBO.getTikitansiSbtCd() == TikiTansiSbtCdConstants.GENERAL) {

             // 資産管理会社ＣＤ設定（情報転送装置）
             timeoutMsgGetBO.setSisnkaiCd(getSisnkaiCdTrans(timeoutMsgGetBO, conn));

             // 警報情報（ＲＥ通信異常）の設定
             editAlarmInfoGroup = new EditRECommAlarmInfoBO();
             alarmInfoGroup = new RECommAlarmInfoBO();
             alarmInfoGroup.setMsgKind(MsgKind.RE_COMM_END_NOTICE_KIND);   // 電文種別

         // 警報識別詳細ＣＤがＳ／Ｌ－Ｕ、Ｍ／Ｌ－Ｕ、ＦＵで地気端子種別ＣＤが一般の場合
         } else if ((timeoutMsgGetBO.getKeihoSistCd() == KeihoSistCdConstants.SLU_COMM_ERROR
                     && timeoutMsgGetBO.getTikitansiSbtCd() == TikiTansiSbtCdConstants.GENERAL)
                 || (timeoutMsgGetBO.getKeihoSistCd() == KeihoSistCdConstants.MLU_COMM_ERROR
                     && timeoutMsgGetBO.getTikitansiSbtCd() == TikiTansiSbtCdConstants.GENERAL)
                 || (timeoutMsgGetBO.getKeihoSistCd() == KeihoSistCdConstants.FU_COMM_ERROR
                     && timeoutMsgGetBO.getTikitansiSbtCd() == TikiTansiSbtCdConstants.GENERAL)) {

             // 資産管理会社ＣＤ設定（情報転送装置ユニット）
             timeoutMsgGetBO.setSisnkaiCd(getSisnkaiCdUnit(timeoutMsgGetBO, conn));

             // 警報情報（ユニット）の設定
             editAlarmInfoGroup = new EditRECommAlarmInfoBO();
             alarmInfoGroup = new UNITCommAlarmInfoBO();
             alarmInfoGroup.setMsgKind(MsgKind.UNIT_COMM_END_NOTICE_KIND);   // 電文種別

         // 警報識別詳細ＣＤがＭ／Ｌ－Ｕで地気端子種別ＣＤがＲＥ－Ｕ異常の場合
         } else if (timeoutMsgGetBO.getKeihoSistCd() == KeihoSistCdConstants.MLU_COMM_ERROR
                     && timeoutMsgGetBO.getTikitansiSbtCd() == TikiTansiSbtCdConstants.REU_ERROR) {

             // 資産管理会社ＣＤ設定（監視装置）
             timeoutMsgGetBO.setSisnkaiCd(getSisnkaiCdMonitor(timeoutMsgGetBO, conn));

             // 警報情報（地気）の設定
             editAlarmInfoGroup = new EditRECommAlarmInfoBO();
             alarmInfoGroup = new GroundAlarmInfoBO();
             alarmInfoGroup.setMsgKind(MsgKind.EQUIP_COMM_END_NOTICE_KIND);   // 電文種別

         // 警報識別詳細ＣＤが装置通信異常、ＳＮＭＰ装置通信異常で地気端子種別ＣＤが一般の場合
         } else if ((timeoutMsgGetBO.getKeihoSistCd() == KeihoSistCdConstants.SOTI_COMM_ERROR
                     && timeoutMsgGetBO.getTikitansiSbtCd() == TikiTansiSbtCdConstants.GENERAL)
                 || (timeoutMsgGetBO.getKeihoSistCd() == KeihoSistCdConstants.SNMP_COMM_ERROR
                     && timeoutMsgGetBO.getTikitansiSbtCd() == TikiTansiSbtCdConstants.GENERAL)) {

             // 資産管理会社ＣＤ設定（監視装置）
             timeoutMsgGetBO.setSisnkaiCd(getSisnkaiCdMonitor(timeoutMsgGetBO, conn));

             // 警報情報（地気）の設定
             editAlarmInfoGroup = new EditRECommAlarmInfoBO();
             alarmInfoGroup = new GroundAlarmInfoBO();
             alarmInfoGroup.setMsgKind(MsgKind.EQUIP_COMM_END_NOTICE_KIND);   // 電文種別

         } else {
             return editAlarmInfoGroup = null;
         }

         // 警報情報の設定
         alarmInfoGroup.setKeihoSistCd(new KeihoSistCd((byte)timeoutMsgGetBO.getKeihoSistCd()));     // 警報識別詳細ＣＤ
         alarmInfoGroup.setBillId(new BillId(timeoutInfoBO.getBillId()));                            // ビルＩＤ
         alarmInfoGroup.setSotiId(new SotiId(timeoutMsgGetBO.getSotiId()));                          // 監視装置ＩＤ
         // CWK2-0128 MA 追加開始
         alarmInfoGroup.setTidenMskFlg(new TidenMskFlg((byte)timeoutMsgGetBO.getTidenmskFlg()));   // 停電マスクフラグ
         alarmInfoGroup.setKeihoMskFlg(new KeihoMskFlg((byte)timeoutMsgGetBO.getKeihoMskFlg()));   // 警報マスクフラグ
         // CWK2-0128 MA 追加終了
         editAlarmInfoGroup.setAlarmInfoGroup(alarmInfoGroup);

         editAlarmInfoGroup.setKeihoId(timeoutMsgGetBO.getKeihorRecvId());                           // 警報ＩＤ
         editAlarmInfoGroup.setHAKeihoId(timeoutMsgGetBO.getKeihouId());                             // 発生中警報ＩＤ
         editAlarmInfoGroup.setHanteiHeHuFlg(HeHuFlgConstants.RESTORATION);                          // 判定後発生・復旧フラグ
         editAlarmInfoGroup.setTourokuMdt(mskEndDt);                                                       // 登録日時
         editAlarmInfoGroup.setRecUpdateId(FunctionConstants.COMM_TRBL_MANAGE_ID);                   // レコード更新者

         // 警報情報を編集用警報情報に設定
         editAlarmInfoGroup.setAlarmInfoGroup(alarmInfoGroup);

         if (MHH.isDebug()) {
             MHH.debug("警報情報 " + editAlarmInfoGroup);
             MHH.debug("タイムアウト電文（資産管理会社ＣＤ取得後） " + timeoutMsgGetBO);
         }

         return editAlarmInfoGroup;
    }

    /**
     * <p>[概 要] 状態変化通知電文を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param timeoutMsgGetBO タイムアウトテーブル情報
     * @param timeoutInfoBO タイムアウト電文送信情報
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @return 状態変化通知電文
     */
    public AlarmStatChgGroup getAlarmStatChgGroup(
            TimeoutMsgGetBO timeoutMsgGetBO,
            TimeoutInfoBO timeoutInfoBO)
        throws BusinessComponentException {

        // 状態変化通知電文の作成
        AlarmStatChgGroup alarmStatChgGroup = new AlarmStatChgGroup();

        // 明細項目
        alarmStatChgGroup.setSitenCd(timeoutMsgGetBO.getSitenCd());                     //ブロック支店ＣＤ
        alarmStatChgGroup.setEigyoCd(timeoutMsgGetBO.getEigyoCd());                     //県域支店ＣＤ
        alarmStatChgGroup.setScCd(timeoutMsgGetBO.getScCd());                           //サービスセンタＣＤ
        alarmStatChgGroup.setBillId(timeoutInfoBO.getBillId());                         //ビルＩＤ
        alarmStatChgGroup.setGenId(timeoutMsgGetBO.getKeihouId());                      //発生警報ＩＤ
        alarmStatChgGroup.setRecvId(timeoutMsgGetBO.getKeihorRecvId());                 //復旧警報ＩＤ
        alarmStatChgGroup.setHeHuFlg(HeHuFlgConstants.RESTORATION);                     //発生・復旧フラグ
        alarmStatChgGroup.setSotiId(timeoutMsgGetBO.getSotiId());                       //監視装置ＩＤ
        alarmStatChgGroup.setSSisnkaiCd(timeoutMsgGetBO.getSisnkaiCd());                //監視設備資産管理会社ＣＤ
        alarmStatChgGroup.setResikenFlg(NullValueConstants.INT_NULL);                   //ＲＥ試験中フラグ
        alarmStatChgGroup.setSikenFlg(NullValueConstants.INT_NULL);                     //装置試験中フラグ
        alarmStatChgGroup.setSinsetuFlg(timeoutMsgGetBO.getSinsetuFlg());               //新設中試験モードフラグ
        alarmStatChgGroup.setKeihoMskcFlg(NullValueConstants.INT_NULL);                 //警報マスク中フラグ
        alarmStatChgGroup.setKeihoMskSetupFlg(NullValueConstants.INT_NULL);             //警報マスク設定フラグ
        alarmStatChgGroup.setTidenmskcFlg(NullValueConstants.INT_NULL);                 //停電マスク中フラグ
        alarmStatChgGroup.setHoudenFlg(NullValueConstants.INT_NULL);                    //放電マスク中フラグ
        alarmStatChgGroup.setEnsikenFlg(NullValueConstants.INT_NULL);                   //遠隔試験中フラグ
        alarmStatChgGroup.setMTroublecFlg(NullValueConstants.INT_NULL);                 //Ｍ系異常中フラグ
        alarmStatChgGroup.setTushincFlg(TushinCFlgConstants.NORMAL);                    //通信異常マスク中フラグ
        alarmStatChgGroup.setShindanG(null);                                           //診断グループ識別
        alarmStatChgGroup.setYokukaiSbtCd(NullValueConstants.INT_NULL);                 //抑止解除種別ＣＤ
        alarmStatChgGroup.setYokukaiMdt(null);                                         //確認決定日時
        alarmStatChgGroup.setKeihoSibtCd(timeoutMsgGetBO.getKeihoSibtCd());             //警報識別ＣＤ
        alarmStatChgGroup.setKeihoSistCd(timeoutMsgGetBO.getKeihoSistCd());             //警報識別詳細ＣＤ
        alarmStatChgGroup.setKeihousbtCd(timeoutMsgGetBO.getKeihouSbtCd());             //警報種別ＣＤ
        alarmStatChgGroup.setKeihouCd(timeoutMsgGetBO.getKeihouCd());                   //警報内容ＣＤ
        alarmStatChgGroup.setTikitansisbtCd(timeoutMsgGetBO.getTikitansiSbtCd());       //地気端子種別ＣＤ

        return alarmStatChgGroup;
    }

    /**
     * <p>[概 要] 該当ＲＥ通信状態判定ＣＤ取得処理。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @param xferId 情報転送装置ＩＤ
     * @param keihoId 警報ＩＤ
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @return TRUE:取得できた場合 FALSE:取得できない場合
     */
    public boolean getReTushinCd(BusinessComponentContext context, String xferId, long keihoId)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("ＲＥ通信状態判定ＣＤ取得処理開始");
        }

        boolean returnCD = false;

        // コネクションの取得を行います。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // BO作成
        ReCommStatJudgeBO reCommStatJudgeBO = new ReCommStatJudgeBO();
        // DBの作成
        ReCommStatJudgeGetDAO reCommStatJudgeGetDAO = new ReCommStatJudgeGetDAO(null);
        // データセット
        reCommStatJudgeBO.setXferId(xferId);

        try {
            // ＲＥ通信状態判定ＣＤ取得
            List reCommStatJudgeLst = (List)reCommStatJudgeGetDAO.select(conn, reCommStatJudgeBO);

            if (reCommStatJudgeLst.size() > 0) {

                ReCommStatJudgeBO reCommStatJudge = (ReCommStatJudgeBO)reCommStatJudgeLst.get(0);

                if (MHH.isDebug()) {
                    MHH.debug("情報転送装置ＩＤ：" + xferId + ",ＲＥ通信異常判定ＣＤ：" + reCommStatJudge.getReTushinCd());
                }

                // ＲＥ通信異常判定ＣＤ＝未接続、ＲＥ通信異常判定ＣＤ＝ＭＵＲＥ接続、
                // ＲＥ通信異常判定ＣＤ＝要求中の場合
                if (reCommStatJudge.getReTushinCd() == ReTushinCdConstants.DISCONNECT
                        || reCommStatJudge.getReTushinCd() == ReTushinCdConstants.MURE_CONNECT
                        || reCommStatJudge.getReTushinCd() == ReTushinCdConstants.REQUEST) {

                    // 通信異常管理テーブルの更新
                    // DBの作成
                    ReCommStatJudgeUpdDAO reCommStatJudgeUpdDAO = new ReCommStatJudgeUpdDAO(null);
                    // データセット
                    reCommStatJudgeBO.setMskEndDt(null);
                    reCommStatJudgeBO.setKeihoId(keihoId);

                    // 更新処理
                    int count = 0;
                    count = reCommStatJudgeUpdDAO.update(conn, reCommStatJudgeBO);
                    if (MHH.isDebug()) {
                        MHH.debug(count + "件更新しました。");
                    }
                    returnCD = true;
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("情報転送装置状態管理テーブルにデータが存在しません。情報転送装置ＩＤ：" + xferId);
                }
            }
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug("ＲＥ通信状態判定ＣＤ取得処理終了");
        }

        return returnCD;
    }

    /**
     * <p>[概 要] Ｂ系異常状態変化処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 2008/01/21 v3_1-43 追加</p>
     * @param alarmStatChgBO 状態変化通知電文
     * @param timeoutMsgGetBO タイムアウト情報
     * @param conn ＤＢコネクション
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    public void bkupTrblStatChg(AlarmStatChgBO alarmStatChgBO,
                                 TimeoutMsgGetBO timeoutMsgGetBO,
                                 DBConnection conn)
                 throws BusinessComponentException, EscapeBusinessComponentException {

        // 検索処理を実行するＤＡＯオブジェクトです。
        AbstractSelectDAO dao = null;

        // 状態変化対象の警報情報を格納します。
        List resultList = new ArrayList();

        // ＤＡＯ引渡しパラメータ
        EditMURECommAlarmInfoBO daoparam = new EditMURECommAlarmInfoBO();

        //ＤＡＯのヒット件数が１件以上の場合、状態変化電文を新規生成する。
        //alarmStatChgGroupbkupへ移送する。
        // 警報識別詳細ＣＤがＲＥ通信異常の場合
        if (timeoutMsgGetBO.getKeihoSistCd() == KeihoSistCdConstants.RE_COMM_ERROR
            && timeoutMsgGetBO.getTikitansiSbtCd() == TikiTansiSbtCdConstants.GENERAL) {

            if (MHH.isDebug()) {
                MHH.debug("処理対象警報: ＲＥ通信異常");
            }

            // ＲＥ配下のM系異常状態変化対象警報検索（Ｂ系監視中）
            dao = new BkupRETrblStatChgInfoGetDAO();

            // バインド変数を設定する
            BkupREAlarmInfoBO abc = new BkupREAlarmInfoBO();
            abc.setSotiId(new SotiId(timeoutMsgGetBO.getSotiId()));
            abc.setKeihoSistCd(new KeihoSistCd((byte) timeoutMsgGetBO.getKeihoSistCd()));
            daoparam.setAlarmInfoGroup(abc);

            // ＲＥ配下のＭ系異常状態変化対象Ｂ系警報を取得する
            resultList = getUdgenTargetInfo(dao, daoparam, conn);

        // 警報識別詳細ＣＤがＳ／Ｌ－Ｕ、Ｍ／Ｌ－Ｕ、ＦＵ通信異常で地気端子種別ＣＤが一般の場合
        } else if ((timeoutMsgGetBO.getKeihoSistCd() == KeihoSistCdConstants.SLU_COMM_ERROR
                    && timeoutMsgGetBO.getTikitansiSbtCd() == TikiTansiSbtCdConstants.GENERAL)
                || (timeoutMsgGetBO.getKeihoSistCd() == KeihoSistCdConstants.MLU_COMM_ERROR
                    && timeoutMsgGetBO.getTikitansiSbtCd() == TikiTansiSbtCdConstants.GENERAL)
                || (timeoutMsgGetBO.getKeihoSistCd() == KeihoSistCdConstants.FU_COMM_ERROR
                    && timeoutMsgGetBO.getTikitansiSbtCd() == TikiTansiSbtCdConstants.GENERAL)) {

            if (MHH.isDebug()) {
                MHH.debug("処理対象警報: Ｓ／Ｌ－Ｕ、Ｍ／Ｌ－Ｕ、ＦＵ通信異常");
            }

            // ユニット配下のＭ系異常状態変化対象警報検索(B系監視中)
            dao = new BkupUnitTrblStatChgInfoGetDAO();

            // バインド変数を設定する
            BkupREAlarmInfoBO abc = new BkupREAlarmInfoBO();
            abc.setSotiId(new SotiId(timeoutMsgGetBO.getSotiId()));
            abc.setKeihoSistCd(new KeihoSistCd((byte) timeoutMsgGetBO.getKeihoSistCd()));
            daoparam.setAlarmInfoGroup(abc);

            // ユニット通信異常時のＭ系異常状態変化対象Ｂ系警報を取得する
            resultList = getUdgenTargetInfo(dao, daoparam, conn);

            // 警報識別詳細ＣＤが装置通信異常で地気端子種別ＣＤが一般の場合または、Ｍ／Ｌ－Ｕ通信異常で地気端子種別ＣＤがＲＥ－Ｕ異常の場合
        } else if ((timeoutMsgGetBO.getKeihoSistCd() == KeihoSistCdConstants.SOTI_COMM_ERROR
                    && timeoutMsgGetBO.getTikitansiSbtCd() == TikiTansiSbtCdConstants.GENERAL)
                || (timeoutMsgGetBO.getKeihoSistCd() == KeihoSistCdConstants.MLU_COMM_ERROR
                    && timeoutMsgGetBO.getTikitansiSbtCd() == TikiTansiSbtCdConstants.REU_ERROR)) {

            if (MHH.isDebug()) {
                MHH.debug("処理対象警報: 装置通信異常、Ｍ／Ｌ－Ｕ通信異常");
            }

            // 監視装置のM系異常状態変化対象B系警報検索(SNMP除く)
            dao = new BkupEquipTrblStatChgInfoGetDAO();

            // バインド変数を設定する
            BkupREAlarmInfoBO abc = new BkupREAlarmInfoBO();
            abc.setSotiId(new SotiId(timeoutMsgGetBO.getSotiId()));
            abc.setKeihoSistCd(new KeihoSistCd((byte) timeoutMsgGetBO.getKeihoSistCd()));
            daoparam.setAlarmInfoGroup(abc);

            // 監視装置のＭ系異常状態変化対象Ｂ系警報を取得する（ＳＮＭＰ除く）
            resultList = getUdgenTargetInfo(dao, daoparam, conn);

            // 警報識別詳細ＣＤがＳＮＭＰ装置通信異常で地気端子種別ＣＤが一般の場合
        } else if (timeoutMsgGetBO.getKeihoSistCd() == KeihoSistCdConstants.SNMP_COMM_ERROR
                    && timeoutMsgGetBO.getTikitansiSbtCd() == TikiTansiSbtCdConstants.GENERAL) {

            if (MHH.isDebug()) {
                MHH.debug("処理対象警報: ＳＮＭＰ装置通信異");
            }
            // 監視装置のM系異常状態変化対象B系警報検索
            dao = new BkupSNMPTrblStatChgInfoGetDAO();

            // バインド変数を設定する
            BkupREAlarmInfoBO abc = new BkupREAlarmInfoBO();
            abc.setSotiId(new SotiId(timeoutMsgGetBO.getSotiId()));
            abc.setKeihoSistCd(new KeihoSistCd((byte) timeoutMsgGetBO.getKeihoSistCd()));
            daoparam.setAlarmInfoGroup(abc);

            // 監視装置のＭ系異常状態変化対象Ｂ系警報を取得する
            resultList = getUdgenTargetInfo(dao, daoparam, conn);

        }

        if (resultList.size() > 0) {

            // ＤＢ検索の結果件数分、繰り返す。
            for (int targetIdx = 0; targetIdx < resultList.size(); targetIdx++) {

                AlarmStatChgGroup alarmStatChgGroup = new AlarmStatChgGroup();

                AlarmStatChgGroup dbresult = (AlarmStatChgGroup)resultList.get(targetIdx);

                // 明細項目
                alarmStatChgGroup.setSitenCd(dbresult.getSitenCd());                  // 発生中警報・ブロック支店ＣＤ
                alarmStatChgGroup.setEigyoCd(dbresult.getEigyoCd());                  // 発生中警報・県域支店ＣＤ
                alarmStatChgGroup.setScCd(dbresult.getScCd());                        // 発生中警報・サービスセンタＣＤ
                alarmStatChgGroup.setBillId(dbresult.getBillId());                    // 発生中警報・ビルＩＤ
                alarmStatChgGroup.setGenId(dbresult.getGenId());                      // 発生中警報（Ｂ系）・警報ＩＤ
                alarmStatChgGroup.setRecvId(NullValueConstants.INT_NULL);             // 復旧警報ＩＤ ＮＵＬＬ
                alarmStatChgGroup.setHeHuFlg(HeHuFlgConstants.GENERATING);            // 発生・復旧フラグ 固定で発生
                alarmStatChgGroup.setSotiId(dbresult.getSotiId());                    // 発生中警報・監視装置ＩＤ
                alarmStatChgGroup.setSSisnkaiCd(dbresult.getSSisnkaiCd());            // 簡易ＲＥ・資産管理会社ＣＤ
                alarmStatChgGroup.setResikenFlg(NullValueConstants.INT_NULL);         // ＲＥ試験中フラグ Ｎｕｌｌ
                alarmStatChgGroup.setSikenFlg(NullValueConstants.INT_NULL);           // 装置試験中フラグ Ｎｕｌｌ
                alarmStatChgGroup.setSinsetuFlg(dbresult.getSinsetuFlg());            // 発生中警報・新設中試験モードフラグ
                alarmStatChgGroup.setKeihoMskcFlg(NullValueConstants.INT_NULL);       // 警報マスク中フラグ Ｎｕｌｌ
                alarmStatChgGroup.setTidenmskcFlg(NullValueConstants.INT_NULL);       // 停電マスク中フラグ Ｎｕｌｌ
                alarmStatChgGroup.setHoudenFlg(NullValueConstants.INT_NULL);          // 放電マスク中フラグ Ｎｕｌｌ
                alarmStatChgGroup.setEnsikenFlg(NullValueConstants.INT_NULL);         // 遠隔試験中フラグ Ｎｕｌｌ
                alarmStatChgGroup.setMTroublecFlg(TushinCFlgConstants.NORMAL);        // Ｍ系異常中フラグ固定 ０：Ｍ系通信異常なし
                alarmStatChgGroup.setTushincFlg(NullValueConstants.INT_NULL);         // 通信異常マスク中フラグ Ｎｕｌｌ
                alarmStatChgGroup.setShindanG(null);                                  // 診断グループ識別 Ｎｕｌｌ
                alarmStatChgGroup.setYokukaiSbtCd(NullValueConstants.INT_NULL);       // 抑止解除種別ＣＤＮｕｌｌ
                alarmStatChgGroup.setYokukaiMdt(null);                                // 確認決定日時 Ｎｕｌｌ
                alarmStatChgGroup.setKeihoSibtCd(dbresult.getKeihoSibtCd());          // 発生中警報・警報識別ＣＤ
                alarmStatChgGroup.setKeihoSistCd(dbresult.getKeihoSistCd());          // 発生中警報・警報識別詳細ＣＤ
                alarmStatChgGroup.setKeihousbtCd(dbresult.getKeihousbtCd());          // 発生中警報・警報種別ＣＤ
                alarmStatChgGroup.setKeihouCd(dbresult.getKeihouCd());                // 発生中警報・警報内容ＣＤ
                alarmStatChgGroup.setTikitansisbtCd(dbresult.getTikitansisbtCd());    // 発生中警報・地気端子種別ＣＤ
                alarmStatChgGroup.setMbFlg(MbFlgConstants.BKUPRE);                    // M系、簡易RE識別フラグ

                // 状態変化通知情報を状態変化通知情報電文に設定
                alarmStatChgBO.getAlarmStatChgList().add(alarmStatChgGroup);
            }

        }

    }

    /**
     * <p>[概 要] 発生中の状態変化対象警報を検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 2008/01/21 v3_1-43 追加</p>
     * @param dao 検索処理を実行するDAOオブジェクト
     * @param newDaoparam 処理対象の警報情報
     * @param conn コネクション情報
     * @return 検索結果(状態変化グループのリスト)
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private ArrayList getUdgenTargetInfo(
             AbstractSelectDAO dao,
             EditMURECommAlarmInfoBO newDaoparam,
             DBConnection conn)
        throws BusinessComponentException {

        // 検索結果を格納します。
        ArrayList targetList = null;

        try {
            targetList = (ArrayList)dao.select(conn, newDaoparam);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        if (targetList.isEmpty()) {

            if (MHH.isDebug()) {
                MHH.debug("発生中の状態変化対象警報はありません。");
            }
        }

        return targetList;
    }

}

/*
 * $Log: TimeoutMsgBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
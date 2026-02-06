package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.confirmalarm.confirmalarmdetail;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.message.eis.items.common.OpcSbtCd;
import jp.co.ntt_f.ops.base.message.eis.items.node.BusyoNm;
import jp.co.ntt_f.ops.base.message.eis.items.node.CompanyNm;
import jp.co.ntt_f.ops.base.message.eis.items.node.EisUserId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.message.eis.items.node.UserName;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.OrderByClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.util.db.OperatingSiteStateManager;
import jp.co.ntt_f.ops.message.cs.monitoring.confirmalarm.confirmalarmdetail.ConfirmAlarmBO;
import jp.co.ntt_f.ops.message.cs.monitoring.confirmalarm.confirmalarmdetail.ConfirmAlarmDetailBO;
import jp.co.ntt_f.ops.message.eis.node.ConfirmAlarmMonitoringSVNoticeBO;
import jp.co.ntt_f.ops.message.eis.node.group.ConfirmAlarmDetailGroup;
import jp.co.ntt_f.ops.message.eis.node.group.ConfirmAlarmDetailGroupList;
import jp.co.ntt_f.ops.message.eis.node.items.BillId;
import jp.co.ntt_f.ops.message.eis.node.items.HeHuFlg;
import jp.co.ntt_f.ops.message.eis.node.items.KakuninDate;
import jp.co.ntt_f.ops.message.eis.node.items.KeihoCnt;
import jp.co.ntt_f.ops.message.eis.node.items.KeihoId;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouSbtNm;
import jp.co.ntt_f.ops.message.eis.node.items.MsgKind;
import jp.co.ntt_f.ops.message.eis.node.items.SotiId;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/**
 * <p>[概 要] 警報消込通知の監視ＳＶ送信処理実行コンポーネントです。</p>
 * <p>[詳 細] 警報消込通知の監視ＳＶ送信処理実行を担うクラスです。</p>
 * <p>[備 考] WJシステムの警報確認（消込）要求受信処理トランザクションクラスから呼び出されます。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>Copyright(c) 2021 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 陳 ろ
 */
final class ConfirmAlarmMonitoringSVSendBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(ConfirmAlarmMonitoringSVSendBC.class);

    /**
     * 実行機能名。
     */
    private static final String FUNCTION_NAME = "警報消込通知の監視SV送信処理";

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "ConfirmAlarmMonitoringSVSendBC";

    /**
     * 送信先サーバ種別コードです。
     */
    private static final String SERVER_SBT_CD = "2";

    /**
     * サーバ状態フラグ（正常）です。
     */
    private static final int SVR_JOTAI_FLG = 0;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public ConfirmAlarmMonitoringSVSendBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("[Start] " + this.getClass().getName());
        }

        // 警報確認（消込）要求
        ConfirmAlarmBO confirmAlarmBO =
                (ConfirmAlarmBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // コネクションの取得
        DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

        String ipAddress = null;
        // 警報消込通知の作成
        ConfirmAlarmMonitoringSVNoticeBO monitoringSVNoticeBO =
                new ConfirmAlarmMonitoringSVNoticeBO();

        try {
            // 送信用監視サーバIPアドレスを取得する
            ipAddress = getIpAddress(confirmAlarmBO.getUserId(), conn);
            if (ipAddress == null) {
                throw new EscapeBusinessComponentException();
            }

            // 電文共通ヘッダの設定
            monitoringSVNoticeBO.setOpcSbtCd(new OpcSbtCd(confirmAlarmBO.getOpcSbtCd())); // 東西ＯＰＣ識別ＣＤ
            monitoringSVNoticeBO.setEisUserId(new EisUserId(confirmAlarmBO.getUserId())); // ユーザーＩＤ
            monitoringSVNoticeBO
                    .setPersonalUserId(new EisUserId(confirmAlarmBO.getPersonalUserId())); // 個人ユーザーＩＤ
            monitoringSVNoticeBO.setPersonalUserName(
                    new UserName(confirmAlarmBO.getPersonalUserName())); // 個人氏名
            monitoringSVNoticeBO
                    .setCompanyNm(new CompanyNm(confirmAlarmBO.getCompanyNm())); // 会社
            monitoringSVNoticeBO.setBusyoNm(new BusyoNm(confirmAlarmBO.getBusyoNm())); // 部署
            monitoringSVNoticeBO.setSenderFunctionId(
                    new SenderFunctionId(confirmAlarmBO.getSenderFunctionId())); // 送信元機能ＩＤ
            monitoringSVNoticeBO.setSenderFunctionName(
                    new SenderFunctionName(confirmAlarmBO.getSenderFunctionName())); // 送信元機能名

            // 電文種別の設定
            monitoringSVNoticeBO.setMsgKind(MsgKind.CONFIRM_ALARM_NOTICE_KIND);
            // ビルIDの設定
            monitoringSVNoticeBO.setBillId(new BillId(confirmAlarmBO.getBuildID()));
            // 確認決定日時の設定
            monitoringSVNoticeBO
                    .setKakuninDate(new KakuninDate(confirmAlarmBO.getSysDate()));
            // 警報数の設定
            monitoringSVNoticeBO
                    .setKeihoCnt(new KeihoCnt(confirmAlarmBO.getEventList().size()));

            // 繰り返し部の設定
            ConfirmAlarmDetailGroupList groupList = new ConfirmAlarmDetailGroupList();
            List tempList = confirmAlarmBO.getDetailList();
            for (int i = 0; i < tempList.size(); i++) {
                ConfirmAlarmDetailBO bo = (ConfirmAlarmDetailBO) tempList.get(i);
                ConfirmAlarmDetailGroup group = new ConfirmAlarmDetailGroup();
                // 警報ID
                group.setAlarmId(new KeihoId(bo.getAlarmID()));
                // 発生警報ID（警報キャッシュ更新時に使用）
                group.setGenId(new KeihoId(bo.getGenId()));
                // 発生/復旧フラグ
                group.setHeHuFlg(new HeHuFlg((byte) bo.getGenRestFlg()));
                // 警報種別名称
                group.setKeihouSbtNm(new KeihouSbtNm(bo.getAlarmKindNM()));
                // 監視装置名称
                group.setSotiId(new SotiId(bo.getSotiId()));
                groupList.add(group);
            }
            monitoringSVNoticeBO.setGroupList(groupList);

            // 警報消込通知電文を監視SVに送信
            sendMessage(ipAddress, monitoringSVNoticeBO);

            if (MHH.isDebug()) {
                MHH.debug("ipAddress : [" + ipAddress + "], message : ["
                        + monitoringSVNoticeBO.toString() + "]");
            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (ComwareEisConnectionException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug("[End]   " + this.getClass().getName());
        }
    }

    /**
     * <p>[概 要] 監視サーバのIPアドレスを取得します。</p>
     * <p>[詳 細] サーバ状態が正常の監視サーバのIPアドレスを返します。</p>
     * <p>[備 考] 監視サーバのIPアドレスを取得できなかった場合はnullを返しログを出力します。</p>
     * @param userId ユーザーＩＤ
     * @param conn 共有オブジェクト格納オブジェクト
     * @return 監視サーバのIPアドレス
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private String getIpAddress(String userId, DBConnection conn) throws SQLException {
        int opcSbtCd = NullValueConstants.INT_NULL;
        // サーバ管理検索のため、自サーバの東西OPC識別CDを取得
        opcSbtCd = OperatingSiteStateManager.getSiteSbtCd(conn);

        // IPアドレス
        String ipAddress = null;
        // 監視サーバのIPアドレス取得
        SelectClause selClause = new SelectClause();
        selClause.setDistinct(true);
        selClause.column("A_IP_ADDRESS");

        WhereClause where = new WhereClause();
        where.intColumn("A_OPSSBT_CD").equal(opcSbtCd);
        where.stringColumn("A_SERVER_SBT").equal(SERVER_SBT_CD);
        where.intColumn("A_SVR_JOTAI_FLG").equal(SVR_JOTAI_FLG);

        OrderByClause order = new OrderByClause();
        order.column("A_IP_ADDRESS").asc();

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createSelHintComment(PG_NAME));
        Iterator it = SimpleSQLExecuter.select(conn, "E_SERVER", selClause, where, order, hint)
                .iterator();
        List ipList = new ArrayList();
        while (it.hasNext()) {
            ipList.add(((HashMap) it.next()).get("A_IP_ADDRESS"));
        }
        if (ipList.size() == 0) {
            // メッセージの設定
            String[] messageValue =
                    new String[] {"監視サーバIPアドレス取得情報(サーバ管理)", "東西OPC識別CD＝" + opcSbtCd};
            // ログの設定
            ErrorLogHelper logHelper = new ErrorLogHelper();
            logHelper.setUserId(userId);
            logHelper.setExecutorName(getFunctionName());
            logHelper.setMessageId("LZ00108");
            logHelper.setMessageValues(messageValue);
            logHelper.writeLog();
        } else {
            ipAddress = (String) ipList.get(0);
        }

        return ipAddress;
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
 * $Log$
 */

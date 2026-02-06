package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.commtrblmanage.commtrblmanage;

import java.sql.SQLException;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.eis.node.common.AbstractAlarmInfoGroup;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 共通通信異常管理情報取得処理（状態変化なし）クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 貞祥
 */
public final class CommonCommTrblGetBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CommonCommTrblGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "共通通信異常管理情報取得処理（状態変化なし）";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(CommonCommTrblGetBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public CommonCommTrblGetBC(BusinessComponentContext context) {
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

        // コネクションの取得
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // 警報情報電文の取得します。
        AbstractEditAlarmInfoGroup editAlarmInfoGroup
            = (AbstractEditAlarmInfoGroup)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_GROUP_KEY);

        // 警報情報電文の取得します。
        AbstractAlarmInfoGroup alarmInfoGroup = editAlarmInfoGroup.getAlarmInfoGroup();

        // BO作成
        CommTrblAlarmGetBO commTrblAlarmGetBO = new CommTrblAlarmGetBO();
        // DBの作成
        CommTrblAlarmGetDAO commTrblAlarmGetDAO = new CommTrblAlarmGetDAO(null);
        // データセット
        commTrblAlarmGetBO.setSotiId(alarmInfoGroup.getSotiId().getValue());
        commTrblAlarmGetBO.setKeihouCd(alarmInfoGroup.getKeihouCd().getValue());
        commTrblAlarmGetBO.setKeihouSbtCd(alarmInfoGroup.getKeihouSbtCd().getValue());
        commTrblAlarmGetBO.setKeihoSibtCd(alarmInfoGroup.getKeihoSibtCd().getValue());
        commTrblAlarmGetBO.setKeihoSistCd(alarmInfoGroup.getKeihoSistCd().getValue());

        CommTrblAlarmGetBO row = null;
        //検索処理
        try {
            Iterator it = commTrblAlarmGetDAO.select(conn, commTrblAlarmGetBO).iterator();
            if (it.hasNext()) {

                row = (CommTrblAlarmGetBO)it.next();
            }
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
        if (row == null) {
            row = new CommTrblAlarmGetBO();
            row.setHeHuFlg(NullValueConstants.INT_NULL);
        }
        // コンテキストに設定
        context.put(CommTrblAlarmGetBO.COMM_TRBL_ALARM_MSG_KEY, row);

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
 * $Log: CommonCommTrblGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

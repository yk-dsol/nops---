package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.datareflect;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.message.eis.node.common.AbstractAlarmInfoGroup;
import jp.co.ntt_f.ops.monitoring.bizcomponent.base.AbstractMonitoringBusinessComponent;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 業務規制状態更新機能ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 野藤 香織
 */
public class RegulationStateUpdateBC extends AbstractMonitoringBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegulationStateUpdateBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(RegulationStateUpdateBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "業務規制状態更新処理";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public RegulationStateUpdateBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context) throws
            BusinessComponentException, EscapeBusinessComponentException {
        if (MHH.isDebug()) {
            MHH.debug("▲" + FUNCTION_NAME + " 開始▲");
        }

        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
        DataSakuseiBO dbo = new DataSakuseiBO();

        try {
            // 編集用警報情報を取得
            AbstractEditAlarmInfoGroup editAlarmInfoGroup =
                (AbstractEditAlarmInfoGroup)context.get(
                        MonitoringMsgKeyConstants.EDIT_ALARM_GROUP_KEY);

            // 警報情報を取得
            AbstractAlarmInfoGroup alarmInfoGroup
                = editAlarmInfoGroup.getAlarmInfoGroup();

            // 業務規制電文かどうか判別します。
            if (alarmInfoGroup.getMsgKind().isRegulation()) {
                // 発生・復旧フラグが「発生」の場合
                if (HeHuFlgConstants.GENERATING == editAlarmInfoGroup.getHanteiHeHuFlg()) {
                    // 情報転送措置ＩＤを電文に格納します。
                    dbo.setDataSatblId(alarmInfoGroup.getXferId().getValue());
                    // 業務規制状態を更新します。
                    updateRegulationState(conn, dbo);
                }
            }
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] テーブル作成要求管理テーブルの更新処理をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param  conn   データコネクション
     * @param  newDbo データ作成要求電文
     * @throws SQLException データベースアクセスエラーの場合
     */
    private void updateRegulationState(DBConnection conn, DataSakuseiBO newDbo)
            throws SQLException {

        RegulationStateUpdateDAO updateDao =
            new RegulationStateUpdateDAO(null);
        // 更新
        updateDao.update(conn, newDbo, true);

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
 * $Log: RegulationStateUpdateBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

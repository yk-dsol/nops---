package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.synchroctrl.synchroctrl;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GyoKiseiStsConstants;
import jp.co.ntt_f.ops.monitoring.bizcomponent.base.AbstractMonitoringBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 業務規制状態を判定するビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中村 哲也
 */
public class RegulationStateJudgeBC extends AbstractMonitoringBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegulationStateJudgeBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(RegulationStateJudgeBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "業務規制状態チェック処理";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public RegulationStateJudgeBC(BusinessComponentContext context) {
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

        // データ作成電文を受取ります。
        RegulationStateJudgeBO judgeBo
            = (RegulationStateJudgeBO)context.get(RegulationStateJudgeBO.PARAM_KEY);
        if (MHH.isDebug()) {
            MHH.debug("|" + FUNCTION_NAME + "|受信電文 >>>" + judgeBo.toString());
        }

        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        try {
            // 業務規制状態より電文破棄対象の判定をします。
            context.put(RegulationStateJudgeBO.PARAM_KEY,
                    judgeRegulationState(conn, judgeBo));
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 業務規制状態より電文破棄対象の判定をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param  conn   データコネクション
     * @param  newJudgeBo 業務規制状態判定電文
     * @return 電文破棄対象フラグ
     * @throws SQLException データベースアクセスエラーの場合
     */
    private RegulationStateJudgeBO judgeRegulationState(DBConnection conn, RegulationStateJudgeBO newJudgeBo)
            throws SQLException {

        RegulationStateJudgeDAO judgeDao =
            new RegulationStateJudgeDAO(null);
        // 検索
        List list = (List)judgeDao.select(conn, newJudgeBo);

        RegulationStateJudgeBO judgeBo = new RegulationStateJudgeBO();
        if (list == null || list.size() == 0) {
            // 電文破棄対象外です。
            judgeBo.setAnnulment(false);
        } else {
            RegulationStateJudgeBO regulationStateJudgeBO =
                (RegulationStateJudgeBO)list.get(0);
            if (regulationStateJudgeBO.getGyoKiseiSts() == GyoKiseiStsConstants.FLAG_ON) {
                // 業務規制状態が「業務規制中」の場合、電文破棄対象です。
                judgeBo.setAnnulment(true);
            } else {
                // 業務規制状態が「業務規制中」以外の場合、電文破棄対象外です。
                judgeBo.setAnnulment(false);
            }
        }
        return judgeBo;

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
 * $Log: RegulationStateJudgeBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

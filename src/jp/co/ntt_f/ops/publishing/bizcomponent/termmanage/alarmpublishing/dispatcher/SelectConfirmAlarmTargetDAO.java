package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.dispatcher;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.message.cs.monitoring.confirmalarm.confirmalarmdetail.ConfirmAlarmNoticeBO;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalBO;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.KansiFlagConstants;
import jp.co.ntt_f.ops.common.constants.ServerSbtConstants;
import jp.co.ntt_f.ops.common.constants.TermPosCdConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;

/**
 * <p>[概 要] 個別配信先エンティティより警報消込配信対象端末を検索します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *             使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>Copyright(c) 2021 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 陳 ろ
 * @see AbstractSelectDAO
 */
public final class SelectConfirmAlarmTargetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報消込配信対象端末検索処理";

    /**
     * 警報配信先用ヒント句です。
     */
    private static final String HINT =
            DBUtil.createSelHint("", "SelectConfirmAlarmTargetDAO");

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SelectConfirmAlarmTargetDAO() {
        super(FUNCTION_NAME, null);
    }

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(SelectConfirmAlarmTargetDAO.class);

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        StringBuffer sb = new StringBuffer();

        sb.append("SELECT ");
        sb.append(HINT + " ");
        sb.append("K.A_TERM_ID, ");
        sb.append("T.A_USERKBN_CD, ");
        sb.append("T.A_KTERM_SBT, ");
        sb.append("T.A_KANSI_FLG ");

        sb.append("FROM ");
        sb.append("E_SERVER S, ");
        sb.append("E_DELY_TERM D, ");
        sb.append("E_TERM T, ");
        sb.append("E_HAISINSAKI K, ");
        sb.append("E_KIKIBILL B ");

        sb.append("WHERE ");
        sb.append("S.A_IP_ADDRESS = ? AND ");
        // 配信サーバ
        sb.append("S.A_SERVER_SBT = ? AND ");
        sb.append("S.A_SERVERM_ID = D.A_SERVERM_ID AND ");
        sb.append("D.A_TERM_ID = T.A_TERM_ID AND ");
        // 個別監視
        sb.append("T.A_KANSI_FLG = ? AND ");
        // 監視中
        sb.append("T.A_TERM_POS_CD = ? AND ");
        // 監視端末
        sb.append("( T.A_USERKBN_CD = ? OR ");
        // 統制措置端末
        sb.append("T.A_USERKBN_CD = ? ) AND ");
        sb.append("T.A_TERM_ID = K.A_TERM_ID AND ");
        sb.append("T.A_USERKBN_CD = K.A_USERKBN_CD AND ");
        sb.append("B.A_SC_CD = K.A_SC_CD AND ");
        sb.append("B.A_EIGYO_CD = K.A_EIGYO_CD AND ");
        sb.append("B.A_SITEN_CD = K.A_SITEN_CD AND ");
        sb.append("B.A_BILL_ID = ? AND ");
        // 現用
        sb.append("B.A_GENYOU_FLG = ?");

        return sb.toString();
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param ibo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject ibo)
            throws SQLException {

        ConfirmAlarmNoticeBO bo = (ConfirmAlarmNoticeBO) ibo;

        int index = 1;

        ps.setString(index++, AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS));
        ps.setString(index++, ServerSbtConstants.PUBLISHING);
        ps.setInt(index++, KansiFlagConstants.INDIVIDUAL);
        ps.setInt(index++, TermPosCdConstants.INDIVIDUAL);
        ps.setInt(index++, UserDivCdConstants.MONITORING_TERMINAL_USER);
        ps.setInt(index++, UserDivCdConstants.REGULATION_TERMINAL_USER);
        ps.setString(index++, bo.getBillId());
        ps.setInt(index++, GenyouFlgConstants.FLAG_ON);

        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        List list = new ArrayList();

        while (rs.next()) {
            TerminalBO bo = new TerminalBO();
            bo.setTermId(rs.getString("A_TERM_ID"));
            bo.setTermSbt(rs.getInt("A_USERKBN_CD"));
            bo.setKtermSbt(rs.getInt("A_KTERM_SBT"));
            bo.setKansiFlg(rs.getInt("A_KANSI_FLG"));
            list.add(bo);

            if (MHH.isDebug()) {
                MHH.debug("termId: " + rs.getString("A_TERM_ID") + ", termSbt: "
                        + rs.getInt("A_USERKBN_CD") + ", kTermSbt: "
                        + rs.getInt("A_KTERM_SBT") + ", kansiFlg: "
                        + rs.getInt("A_KANSI_FLG"));
            }
        }

        return list;
    }
}

/*
 * $Log$
 */

package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingaction;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.SinsetuFlgConstants;
import jp.co.ntt_f.ops.common.constants.MbFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.cs.common.CommonAlarmDetailBO;
import jp.co.ntt_f.ops.publishing.common.services.bizobject.PublisherParameterBO;

/**
 * <p>[概 要] 自OPCの共有警報を検索します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2005/12/13 CWK2-0290PT 対応。
 *            2011/06/27 故障管理ID:0001205 対応。</p>
 * <p>Copyright(c) 2005,2011 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 戸谷 孝太郎
 * @author 2011/06/27 方 頴慧 故障管理ID:0001205 対応
 * @see AbstractSelectDAO
 */
public final class SelectKeihoKanrenPrimeDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectKeihoKanrenPrimeDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "自OPC共有警報検索処理";

    // 故障管理ID:0001205 修正開始
    /**
     * ヒント句です。
     */
    //private static final String HINT = DBUtil.createSelHint("", "SelectKeihoKanrenPrimeDAO");
    private static final String HINT = DBUtil.createSelHint("INDEX(SOTI_ALL E_SOTI_N1", "SelectKeihoKanrenPrimeDAO");

    /**
     * ヒント句です。
     */
    private static final String HINT1 = DBUtil.createSelHint("INDEX(SISNKAI E_SISNKAI_N2) "
            + "INDEX(KANREN E_KEIHO_KANREN_N3) INDEX(SOTI E_SOTI_N1)", "SelectKeihoKanrenPrimeDAO");

    /**
     * ヒント句です。
     */
    private static final String HINT2 = DBUtil.createSelHint("INDEX(SISNKAI E_SISNKAI_N2) "
            + "INDEX(KANREN E_KEIHO_KANREN_N3) INDEX(CENTER E_CENTER_DIV_N1)", "SelectKeihoKanrenPrimeDAO");

    /**
     * ヒント句です。
     */
    private static final String HINT3 = DBUtil.createSelHint("INDEX(SISNKAI E_SISNKAI_N2) "
            + "INDEX(KANREN E_KEIHO_KANREN_N3) INDEX(XFER E_XFER_N2)", "SelectKeihoKanrenPrimeDAO");

    /**
     * ヒント句です。
     */
    private static final String HINT4 = DBUtil.createSelHint("INDEX(SISNKAI E_SISNKAI_N2) "
            + "INDEX(KANREN E_KEIHO_KANREN_N3) INDEX(UNIT E_XFERUNIT_N1)", "SelectKeihoKanrenPrimeDAO");

    /**
     * ヒント句です。
     */
    private static final String HINT5 = DBUtil.createSelHint("INDEX(SISNKAI E_SISNKAI_N2) "
            + "INDEX(KANREN E_KEIHO_KANREN_N3) INDEX(KEIHO E_KEIHO_P)"
            + "INDEX(RE E_KANNIRE_N1)", "SelectKeihoKanrenPrimeDAO");
    // 故障管理ID:0001205 修正終了
    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(SelectKeihoKanrenPrimeDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
     public SelectKeihoKanrenPrimeDAO(String newUserId) {
         super(FUNCTION_NAME, null);
     }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ibo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject ibo) {

        PublisherParameterBO bo = (PublisherParameterBO)ibo;

        StringBuffer sb = new StringBuffer();

        sb.append("SELECT ");
        sb.append(HINT + " ");
        sb.append("KANREN_ALL.A_KEIHO_ID, ");
        sb.append("KANREN_ALL.A_SOTI_ID, ");
        sb.append("KANREN_ALL.A_SISNKAI_CD, ");
        sb.append("KANREN_ALL.A_KEIHOUSBT_CD, ");
        sb.append("KANREN_ALL.A_TIKITANSISBT_CD, ");
        sb.append("KANREN_ALL.A_KEIHO_SIBT_CD, ");
        sb.append("KANREN_ALL.A_KEIHO_SIST_CD, ");
        sb.append("KANREN_ALL.A_MB_FLG, ");
        sb.append("KANREN_ALL.A_TIDENMSK_FLG, ");
        sb.append("KANREN_ALL.A_KEIHO_MSK_FLG, ");
        sb.append("KANREN_ALL.A_GYK_FLG, ");
        sb.append("NVL(SOTI_ALL.A_SINSETU_FLG, " + SinsetuFlgConstants.FLAG_OFF + ") A_SINSETU_FLG ");

        sb.append("FROM ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_SOTI SOTI_ALL, ");

        sb.append("(");

        sb.append("SELECT ");
        // 故障管理ID:0001205 追加行
        sb.append(HINT1 + " ");
        sb.append("KANREN.A_KEIHO_ID, ");
        sb.append("KANREN.A_SOTI_ID, ");
        sb.append("SOTI.A_SISNKAI_CD, ");
        sb.append("KANREN.A_KEIHOUSBT_CD, ");
        sb.append("KANREN.A_TIKITANSISBT_CD, ");
        sb.append("KANREN.A_KEIHO_SIBT_CD, ");
        sb.append("KANREN.A_KEIHO_SIST_CD, ");
        sb.append("KANREN.A_MB_FLG, ");
        sb.append("KANREN.A_TIDENMSK_FLG, ");
        sb.append("KANREN.A_KEIHO_MSK_FLG, ");
        sb.append("SISNKAI.A_GYK_FLG ");

        sb.append("FROM ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_KEIHO_KANREN KANREN, ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_SOTI SOTI, ");
        sb.append("E_SISNKAI SISNKAI ");

        sb.append("WHERE ");
        sb.append("KANREN.A_BILL_ID = ? AND ");
        sb.append("KANREN.A_SOTI_ID = SOTI.A_SOTI_ID AND ");
        sb.append("SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON +  " AND ");
        sb.append("KANREN.A_MB_FLG = " + MbFlgConstants.M + " AND ");
        sb.append("SOTI.A_SISNKAI_CD = SISNKAI.A_SISNKAI_CD AND ");
        sb.append("SISNKAI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON +  " AND ");

        sb.append("(");
        sb.append("KANREN.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.MONITOR_MAX + " OR ");
        sb.append("KANREN.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.MONITOR_MIN + " OR ");
        sb.append("KANREN.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.MAINTENANCE_MAX + " OR ");
        sb.append("KANREN.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.MAINTENANCE_MIN + " OR ");
        sb.append("KANREN.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.TIME_THRHID1 + " OR ");
        sb.append("KANREN.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.TIME_THRHID2 + " OR ");
        sb.append("KANREN.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.SOTI_COMM_ERROR + " OR ");
        sb.append("KANREN.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.SNMP_COMM_ERROR + " OR ");
        sb.append("(");
        sb.append("KANREN.A_KEIHOUSBT_CD <> " + KeihouSbtCdConstants.RE_TESTING + " AND ");
        sb.append("KANREN.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.NON_SETUP);
        sb.append(") OR ");
        sb.append("(");
        sb.append("KANREN.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.CHANGE_GROUND + " AND ");
        sb.append("KANREN.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.MLU_COMM_ERROR);
        sb.append(")");
        sb.append(") ");

        sb.append("UNION ");

        sb.append("SELECT ");
        // 故障管理ID:0001205 追加行
        sb.append(HINT2 + " ");
        sb.append("KANREN.A_KEIHO_ID, ");
        sb.append("KANREN.A_SOTI_ID, ");
        sb.append("CENTER.A_SISNKAI_CD, ");
        sb.append("KANREN.A_KEIHOUSBT_CD, ");
        sb.append("KANREN.A_TIKITANSISBT_CD, ");
        sb.append("KANREN.A_KEIHO_SIBT_CD, ");
        sb.append("KANREN.A_KEIHO_SIST_CD, ");
        sb.append("KANREN.A_MB_FLG, ");
        sb.append("KANREN.A_TIDENMSK_FLG, ");
        sb.append("KANREN.A_KEIHO_MSK_FLG, ");
        sb.append("SISNKAI.A_GYK_FLG ");

        sb.append("FROM ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_KEIHO_KANREN KANREN, ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_CENTER_DIV CENTER, ");
        sb.append("E_SISNKAI SISNKAI ");

        sb.append("WHERE ");
        sb.append("KANREN.A_BILL_ID = ? AND ");
        sb.append("KANREN.A_SOTI_ID = CENTER.A_CENTER_DIV_ID AND ");
        sb.append("CENTER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON +  " AND ");
        sb.append("KANREN.A_MB_FLG = " + MbFlgConstants.M + " AND ");
        sb.append("CENTER.A_SISNKAI_CD = SISNKAI.A_SISNKAI_CD AND ");
        sb.append("SISNKAI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON +  " AND ");

        sb.append("(");
        sb.append("KANREN.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.BASE_ERROR + " OR ");
        sb.append("KANREN.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.MURE_COMM_ERROR);
        sb.append(") ");

        sb.append("UNION ");

        sb.append("SELECT ");
        // 故障管理ID:0001205 追加行
        sb.append(HINT3 + " ");
        sb.append("KANREN.A_KEIHO_ID, ");
        sb.append("KANREN.A_SOTI_ID, ");
        sb.append("XFER.A_SISNKAI_CD, ");
        sb.append("KANREN.A_KEIHOUSBT_CD, ");
        sb.append("KANREN.A_TIKITANSISBT_CD, ");
        sb.append("KANREN.A_KEIHO_SIBT_CD, ");
        sb.append("KANREN.A_KEIHO_SIST_CD, ");
        sb.append("KANREN.A_MB_FLG, ");
        sb.append("KANREN.A_TIDENMSK_FLG, ");
        sb.append("KANREN.A_KEIHO_MSK_FLG, ");
        sb.append("SISNKAI.A_GYK_FLG ");

        sb.append("FROM ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_KEIHO_KANREN KANREN, ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_XFER XFER, ");
        sb.append("E_SISNKAI SISNKAI ");

        sb.append("WHERE ");
        sb.append("KANREN.A_BILL_ID = ? AND ");
        sb.append("KANREN.A_SOTI_ID = XFER.A_XFER_ID AND ");
        sb.append("XFER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON +  " AND ");
        sb.append("KANREN.A_MB_FLG = " + MbFlgConstants.M + " AND ");
        sb.append("XFER.A_SISNKAI_CD = SISNKAI.A_SISNKAI_CD AND ");
        sb.append("SISNKAI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON +  " AND ");

        sb.append("(");
        sb.append("KANREN.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.RE_COMM_ERROR + " OR ");
        sb.append("KANREN.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.BIZ_RGLT + " OR ");
        sb.append("(");
        sb.append("KANREN.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.RE_TESTING + " AND ");
        sb.append("KANREN.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.NON_SETUP);
        sb.append(")");
        sb.append(") ");

        sb.append("UNION ");

        sb.append("SELECT ");
        // 故障管理ID:0001205 追加行
        sb.append(HINT4 + " ");
        sb.append("KANREN.A_KEIHO_ID, ");
        sb.append("KANREN.A_SOTI_ID, ");
        sb.append("UNIT.A_SISNKAI_CD, ");
        sb.append("KANREN.A_KEIHOUSBT_CD, ");
        sb.append("KANREN.A_TIKITANSISBT_CD, ");
        sb.append("KANREN.A_KEIHO_SIBT_CD, ");
        sb.append("KANREN.A_KEIHO_SIST_CD, ");
        sb.append("KANREN.A_MB_FLG, ");
        sb.append("KANREN.A_TIDENMSK_FLG, ");
        sb.append("KANREN.A_KEIHO_MSK_FLG, ");
        sb.append("SISNKAI.A_GYK_FLG ");

        sb.append("FROM ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_KEIHO_KANREN KANREN, ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_XFERUNIT UNIT, ");
        sb.append("E_SISNKAI SISNKAI ");

        sb.append("WHERE ");
        sb.append("KANREN.A_BILL_ID = ? AND ");
        sb.append("KANREN.A_SOTI_ID = UNIT.A_XFERUNIT_ID AND ");
        sb.append("UNIT.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON +  " AND ");
        sb.append("KANREN.A_MB_FLG = " + MbFlgConstants.M + " AND ");
        sb.append("UNIT.A_SISNKAI_CD = SISNKAI.A_SISNKAI_CD AND ");
        sb.append("SISNKAI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON +  " AND ");

        sb.append("(");
        sb.append("KANREN.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.SLU_COMM_ERROR + " OR ");
        sb.append("KANREN.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.FU_COMM_ERROR + " OR ");
        sb.append("(");
        sb.append("KANREN.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.COMM_TROUBLE + " AND ");
        sb.append("KANREN.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.MLU_COMM_ERROR);
        sb.append(")");
        sb.append(") ");

        sb.append("UNION ");

        sb.append("SELECT ");
        // 故障管理ID:0001205 追加行
        sb.append(HINT5 + " ");
        sb.append("KANREN.A_KEIHO_ID, ");
        sb.append("KANREN.A_SOTI_ID, ");
        sb.append("RE.A_SISNKAI_CD, ");
        sb.append("KANREN.A_KEIHOUSBT_CD, ");
        sb.append("KANREN.A_TIKITANSISBT_CD, ");
        sb.append("KANREN.A_KEIHO_SIBT_CD, ");
        sb.append("KANREN.A_KEIHO_SIST_CD, ");
        sb.append("KANREN.A_MB_FLG, ");
        sb.append("KANREN.A_TIDENMSK_FLG, ");
        sb.append("KANREN.A_KEIHO_MSK_FLG, ");
        sb.append("SISNKAI.A_GYK_FLG ");

        sb.append("FROM ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_KEIHO_KANREN KANREN, ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_KANNIRE RE, ");
        // 故障管理ID:0001205 追加開始
        sb.append(bo.getUseSchemaName());
        sb.append("E_KEIHO KEIHO, ");
        // 故障管理ID:0001205 追加終了
        sb.append("E_SISNKAI SISNKAI ");

        sb.append("WHERE ");
        sb.append("KANREN.A_BILL_ID = ? AND ");
        sb.append("KANREN.A_SOTI_ID = RE.A_KANNIRE_ID AND ");
        sb.append("RE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON +  " AND ");
        sb.append("KANREN.A_MB_FLG = " + MbFlgConstants.BKUPRE + " AND ");
        sb.append("RE.A_SISNKAI_CD = SISNKAI.A_SISNKAI_CD AND ");
        // 故障管理ID:0001205 修正開始
        //sb.append("SISNKAI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sb.append("SISNKAI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        sb.append("KANREN.A_KEIHO_ID = KEIHO.A_KEIHO_ID ");
        // 故障管理ID:0001205 修正終了
        sb.append(") KANREN_ALL ");

        sb.append("WHERE ");
        sb.append("KANREN_ALL.A_SOTI_ID  = SOTI_ALL.A_SOTI_ID(+) AND ");
        sb.append("SOTI_ALL.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);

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
    protected PreparedStatement setParameter(PreparedStatement ps,
            IBusinessObject ibo) throws SQLException {

        PublisherParameterBO param = (PublisherParameterBO)ibo;

        int index = 1;

        ps.setString(index++, param.getBillId());
        ps.setString(index++, param.getBillId());
        ps.setString(index++, param.getBillId());
        ps.setString(index++, param.getBillId());
        ps.setString(index++, param.getBillId());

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

            CommonAlarmDetailBO row = new CommonAlarmDetailBO();

            row.setKeihoId(rs.getLong("A_KEIHO_ID"));
            row.setSotiId(rs.getString("A_SOTI_ID"));
            row.setSSisnkaiCd(rs.getInt("A_SISNKAI_CD"));
            row.setKeihousbtCd(rs.getInt("A_KEIHOUSBT_CD"));
            row.setTikitansisbtCd(rs.getInt("A_TIKITANSISBT_CD"));
            row.setKeihoSibtCd(rs.getInt("A_KEIHO_SIBT_CD"));
            row.setKeihoSistCd(rs.getInt("A_KEIHO_SIST_CD"));
            row.setMbFlg(rs.getInt("A_MB_FLG"));
            row.setTidenmskFlg(rs.getInt("A_TIDENMSK_FLG"));
            row.setKeihoMskFlg(rs.getInt("A_KEIHO_MSK_FLG"));
            row.setGykFlg(rs.getInt("A_GYK_FLG"));
            row.setSinsetuFlg(rs.getInt("A_SINSETU_FLG"));

            if (MHH.isDebug()) {
                MHH.debug(row.toString());
            }

            list.add(row);
        }

        return list;
    }
}

/*
 * $Log: SelectKeihoKanrenPrimeDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
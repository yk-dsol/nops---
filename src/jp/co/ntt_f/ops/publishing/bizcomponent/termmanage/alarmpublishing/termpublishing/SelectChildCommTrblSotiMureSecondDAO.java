package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.SetteiCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.publishing.common.services.bizobject.PublisherParameterBO;

/**
 * <p>[概 要] ＭＵＲＥ配下の設備有無を検索します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 戸谷 孝太郎
 * @see AbstractSelectDAO
 */
public final class SelectChildCommTrblSotiMureSecondDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectChildCommTrblSotiMureSecondDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "他OPC共有警報配信ＭＵＲＥ配下設備有無検索処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "SelectChildCommTrblSotiMureSecondDAO");

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SelectChildCommTrblSotiMureSecondDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
     public SelectChildCommTrblSotiMureSecondDAO(String newFunctionName, String newUserId) {
         super(newFunctionName, newUserId);
     }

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
        sb.append("    COUNT(SET_SISN.A_OK_KAN_SET_SISN_ID) COUNT ");

        sb.append("FROM ");
        sb.append("    E_OK_KAN_SET_SISN SET_SISN, ");

        sb.append("    ( ");
        sb.append("        SELECT ");
        sb.append("            NULL XFER_A_SISNKAI_CD, ");
        sb.append("            NULL XFER_A_BILL_ID, ");
        sb.append("            UNIT.A_SISNKAI_CD UNIT_A_SISNKAI_CD, ");
        sb.append("            UNIT.A_BILL_ID UNIT_A_BILL_ID, ");
        sb.append("            SOTI.A_SISNKAI_CD SOTI_A_SISNKAI_CD ");

        sb.append("        FROM ");
        sb.append("            V_XFER XFER, ");
        sb.append("            V_XFERUNIT UNIT, ");
        sb.append("            V_SOTI SOTI ");

        sb.append("        WHERE ");
        sb.append("            ? = XFER.A_CENTER_DIV_ID AND ");
        sb.append("            XFER.A_XFER_ID = UNIT.A_XFER_ID AND ");
        sb.append("            UNIT.A_XFERUNIT_ID = SOTI.A_XFERUNIT_ID(+) AND ");
        sb.append("            SOTI.A_BILL_ID(+) = ? AND ");

        sb.append("            XFER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        sb.append("            UNIT.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        sb.append("            SOTI.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON + " ");


        sb.append("        UNION ALL ");


        sb.append("        SELECT ");
        sb.append("            XFER.A_SISNKAI_CD XFER_A_SISNKAI_CD, ");
        sb.append("            XFER.A_BILL_ID XFER_A_BILL_ID, ");
        sb.append("            NULL UNIT_A_SISNKAI_CD, ");
        sb.append("            NULL UNIT_A_BILL_ID, ");
        sb.append("            SOTI.A_SISNKAI_CD SOTI_A_SISNKAI_CD ");

        sb.append("        FROM ");
        sb.append("            V_XFER XFER, ");
        sb.append("            V_SOTI SOTI ");

        sb.append("        WHERE ");
        sb.append("            ? = XFER.A_CENTER_DIV_ID AND ");
        sb.append("            XFER.A_XFER_ID = SOTI.A_XFER_ID(+) AND ");
        sb.append("            SOTI.A_BILL_ID(+) = ? AND ");

        sb.append("            XFER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        sb.append("            SOTI.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON + " ");

        sb.append("    ) SET_SISN_KO ");


        sb.append("WHERE ");
        sb.append("    SET_SISN.A_TERM_ID = ? AND ");
        sb.append("    ( ");
        sb.append("        ( ");
        sb.append("            SET_SISN_KO.XFER_A_BILL_ID = ? AND ");
        sb.append("            ( ");
        sb.append("                SET_SISN.A_SISNKAI_CD = SET_SISN_KO.XFER_A_SISNKAI_CD OR ");
        sb.append("                SET_SISN.A_SETTEI_CD = " + SetteiCdConstants.ALL + " ");
        sb.append("            ) ");
        sb.append("        ) OR ");
        sb.append("        ( ");
        sb.append("            SET_SISN_KO.UNIT_A_BILL_ID = ? AND ");
        sb.append("            ( ");
        sb.append("                SET_SISN.A_SISNKAI_CD = SET_SISN_KO.UNIT_A_SISNKAI_CD OR ");
        sb.append("                SET_SISN.A_SETTEI_CD = " + SetteiCdConstants.ALL + " ");
        sb.append("            ) ");
        sb.append("        ) OR ");
        sb.append("        ( ");
        sb.append("            SET_SISN_KO.SOTI_A_SISNKAI_CD IS NOT NULL AND ");
        sb.append("            ( ");
        sb.append("                SET_SISN.A_SISNKAI_CD = SET_SISN_KO.SOTI_A_SISNKAI_CD OR ");
        sb.append("                SET_SISN.A_SETTEI_CD = " + SetteiCdConstants.ALL + " ");
        sb.append("            ) ");
        sb.append("        ) ");
        sb.append("    ) ");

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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject ibo) throws SQLException {

        PublisherParameterBO param = (PublisherParameterBO)ibo;

        int index = 1;

        ps.setString(index++, param.getSotiId());
        ps.setString(index++, param.getBillId());
        ps.setString(index++, param.getSotiId());
        ps.setString(index++, param.getBillId());
        ps.setString(index++, param.getTermId());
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
            list.add(new Integer(rs.getInt("COUNT")));

            if (MHH.isDebug()) {
                MHH.debug("COUNT = " + rs.getInt("COUNT"));
            }
        }

        return list;
    }

}

/*
 * $Log: SelectChildCommTrblSotiMureSecondDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
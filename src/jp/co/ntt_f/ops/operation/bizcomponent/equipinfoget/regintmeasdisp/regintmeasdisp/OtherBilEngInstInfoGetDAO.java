package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdisp;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.MoktkiKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.TidenEngSbtConstants;
import jp.co.ntt_f.ops.common.constants.TikiTansiSbtCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.IReceptEquipInfoGetBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.OtherBilEngInstInfoGetRsltBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 他ビルＥＮＧ設置情報取得（お客様端末）永続化データアクセスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public class OtherBilEngInstInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OtherBilEngInstInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "他ビルＥＮＧ設置情報取得（お客様端末）";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("",
                    "OtherBilldingEngInstInfoGetDAO");

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(OtherBilEngInstInfoGetDAO.class);


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public OtherBilEngInstInfoGetDAO(String newUserId) {

        super(FUNCTION_NAME, newUserId);

    }


    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        IReceptEquipInfoGetBO paramBO = (IReceptEquipInfoGetBO) bo;
        StringBuffer sb = new StringBuffer();
        sb.append("SELECT ");
        sb.append(HINT);
        sb.append(" DISTINCT");
        sb.append(" C.A_SOTI_ID");
        sb.append(" FROM");
        sb.append(" E_CHIKI B");
        sb.append(", E_SOTI C");
        sb.append(", E_BILL_TREE D");
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件の場合
            sb.append(", E_OK_KAN_SET_SISN E");
        }
        sb.append(" WHERE");
        sb.append(" B.A_TIKITANSISBT_CD IN (");
        sb.append(TikiTansiSbtCdConstants.ENGINE_OPERATION);
        sb.append(", ");
        sb.append(TikiTansiSbtCdConstants.ENGINE_TROUBLE);
        sb.append(") ");

        sb.append(" AND C.A_BILL_ID = D.A_BILL_OYA_ID");
        sb.append(" AND C.A_SOTI_ID = B.A_SOTI_ID");

        sb.append(" AND D.A_BILL_KO_ID = ?");
        sb.append(" AND D.A_BILL_OYA_ID != ?");
        sb.append(" AND D.A_MOKTKI_KBN = ");
        sb.append(MoktkiKbnCdConstants.ENGINE);

        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件の場合
            sb.append(" AND ((E.A_TERM_ID = ?");
            sb.append(" AND E.A_SISNKAI_CD = C.A_SISNKAI_CD)");


            sb.append(" OR");

            sb.append(" ((");
            sb.append(" EXISTS");
            sb.append("(");
            sb.append(" SELECT 1");
            sb.append(" FROM E_TAS_SIS F");
            sb.append(" WHERE");
            sb.append(" F.A_TERM_ID = ?");
            sb.append(" AND F.A_TIDEN_ENG_SBT = " + TidenEngSbtConstants.ENGINE);
            sb.append(" AND F.A_SISNKAI_CD = C.A_SISNKAI_CD");
            sb.append(" ))");
            sb.append(" AND");
            sb.append(" (");
            sb.append(" NOT EXISTS");
            sb.append("(");
            sb.append(" SELECT 1");
            sb.append(" FROM E_TAS_SISENG_KAI G");
            sb.append(" WHERE");
            sb.append(" G.A_TERM_ID = ?");
            sb.append(" AND G.A_BILL_ID = C.A_BILL_ID");
            sb.append(" AND G.A_SOTI_ID = C.A_SOTI_ID");
            sb.append("))))");

        }

        return sb.toString();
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

        ArrayList list = new ArrayList();

        if (rs != null) {
            OtherBilEngInstInfoGetRsltBO record = new OtherBilEngInstInfoGetRsltBO();
            while (rs.next()) {
                // 監視装置ＩＤ
                record.setSotiId(rs.getString("A_SOTI_ID"));
                list.add(record);
            }
        }
        return list;
    }


    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] static フィールド SQL の "?" を bo から設定します。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo)
                    throws SQLException {
        IReceptEquipInfoGetBO paramBO = (IReceptEquipInfoGetBO) bo;
        int index = 1;
        ps.setString(index++, paramBO.getBillId()); // ビルID
        ps.setString(index++, paramBO.getBillId()); // ビルID
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件の場合
            ps.setString(index++, paramBO.getTermId()); // 端末管理ID
            ps.setString(index++, paramBO.getTermId()); // 端末管理ID
            ps.setString(index++, paramBO.getTermId()); // 端末管理ID
        }
        return ps;
    }
}

/*
 * $Log: OtherBilEngInstInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
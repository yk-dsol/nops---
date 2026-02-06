package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdisp;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.TikiTansiSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.IEngStrgbatInfoGetBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.StrgbatNmInfoBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 蓄電池名称情報取得永続化データアクセスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/17 CWK2-0154PT 対応。
 * <p>        2005/11/30 CWK2-0242PT 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public class StrgbatNameInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: StrgbatNameInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "蓄電池名称情報取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint(
            "ORDERED USE_NL(S,B) INDEX(S E_SOTI_N2) INDEX(B E_BATT_NM_U1)", "StrgbatNameInfoGetDAO");

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(StrgbatNameInfoGetDAO.class);


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public StrgbatNameInfoGetDAO(String newUserId) {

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

        // エンジン・蓄電池情報取得実行パラメータ
        IEngStrgbatInfoGetBO paramBO = (IEngStrgbatInfoGetBO) bo;

        StringBuffer sql = new StringBuffer();
        sql.append("SELECT");
        sql.append(HINT);
        sql.append(" B.A_SOTI_ID");
        sql.append(", B.A_BATT_NM");
        sql.append(", B.A_BATT_GOKI");
        sql.append(" FROM");
        sql.append(" E_SOTI S");
        sql.append(", E_BATT_NM B");

        sql.append(" WHERE");
        sql.append(" S.A_BILL_ID = ?");
        if (paramBO.getDivId() != null && paramBO.getDivId().length > 0) {
            // 監視装置IDが設定されている場合
            sql.append(" AND S.A_SOTI_ID IN (");
            for (int i = 0; i < paramBO.getDivId().length; i++) {
                if (i > 0) {
                    sql.append(", ");
                }
                sql.append("?");
            }
            sql.append(")");
        }
        sql.append(" AND S.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND B.A_SOTI_ID = S.A_SOTI_ID");
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合

            sql.append(" AND EXISTS(");
            sql.append(" SELECT 1 FROM E_KANSI_TIKISBT KT");
            sql.append(" WHERE KT.A_TERM_ID = ?");
            sql.append(" AND KT.A_USERKBN_CD = " + UserDivCdConstants.CUSTOMER_USER);
            sql.append(" AND KT.A_TIKITANSISBT_CD = " + TikiTansiSbtCdConstants.BATTERY_DISCHARGE);
            sql.append(")");
        }
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合

            sql.append(" AND EXISTS(");
            sql.append(" SELECT 1 FROM E_OK_KAN_SET_SISN CK");
            sql.append(" WHERE CK.A_TERM_ID = ?");
            sql.append(" AND CK.A_SISNKAI_CD = S.A_SISNKAI_CD");
            sql.append(")");
        }
        sql.append(" ORDER BY A_SOTI_ID, A_BATT_NM, A_BATT_GOKI");

        return sql.toString();
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo) throws SQLException {

        IEngStrgbatInfoGetBO paramBO = (IEngStrgbatInfoGetBO) bo;

        int index = 1;

        // パターン 1
        ps.setString(index++, paramBO.getBillId());
        if (paramBO.getDivId() != null && paramBO.getDivId().length > 0) {
            // 監視装置IDが設定されている場合
            for (int i = 0; i < paramBO.getDivId().length; i++) {
                ps.setString(index++, paramBO.getDivId()[i]);
            }
        }
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            ps.setString(index++, paramBO.getTermId());
        }
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            ps.setString(index++, paramBO.getTermId());
        }

        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 返す java.util.List の各エレメントは警報情報
     *            (StrgbatNmInfoBO) のみ設定されています。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        ArrayList list = new ArrayList();
        ResultSetWrap rsw = new ResultSetWrap(rs);

        while (rsw.next()) {

            // 蓄電池名称情報
            StrgbatNmInfoBO strgbatNmInfoBO = new StrgbatNmInfoBO();
            // 監視装置ＩＤ
            strgbatNmInfoBO.setSotiId(rsw.getString("A_SOTI_ID"));
            // 蓄電池名称
            strgbatNmInfoBO.setBattNm(rsw.getString("A_BATT_NM"));
            // 蓄電池号器
            strgbatNmInfoBO.setBattGoki(rsw.getIntNull("A_BATT_GOKI"));

            list.add(strgbatNmInfoBO);
        }

        return list;
    }

}

/*
 * $Log: StrgbatNameInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
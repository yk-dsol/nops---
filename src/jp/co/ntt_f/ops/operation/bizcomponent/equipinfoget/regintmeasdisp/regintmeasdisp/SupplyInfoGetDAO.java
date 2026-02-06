package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdisp;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.IReceptEquipInfoGetBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.SupplyInfoGetRsltBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 供給先情報取得永続化データアクセスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/17 CWK2-0140PT 対応。
 * <p>        2005/11/30 CWK2-0243PT 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public class SupplyInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupplyInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "供給先情報取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint(
            "USE_NL(S,SS,SK,K) INDEX(SS E_SOTI_SETUBI_N3) INDEX(SK E_SOTI_KYOKYU_N2)", "SupplyInfoGetDAO");

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(SupplyInfoGetDAO.class);


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザＩＤ
     */
    public SupplyInfoGetDAO(String newUserId) {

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

        StringBuffer sql = new StringBuffer();

        sql.append("SELECT");
        sql.append(HINT);
        sql.append(" DISTINCT");
        sql.append(" S.A_SOTI_ID");
        sql.append(", SK.A_KYOKYU_CD");
        sql.append(", NVL(K.A_KYOKYU_NM, '？？？？？？？？？？') A_KYOKYU_NM");
        sql.append(" FROM");
        sql.append(" E_SOTI S");
        sql.append(", E_SOTI_SETUBI SS");
        sql.append(", E_SOTI_KYOKYU SK");
        sql.append(", E_KYOKYU K");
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
        sql.append(" AND SS.A_SOTI_ID = S.A_SOTI_ID");
        sql.append(" AND SK.A_HONKIKI_ID = SS.A_HONKIKI_ID");
        sql.append(" AND K.A_KYOKYU_CD(+) = SK.A_KYOKYU_CD");
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" AND EXISTS");
            sql.append(" (SELECT 1 FROM E_OK_KAN_SET_SISN CK");
            sql.append(" WHERE CK.A_TERM_ID = ?");
            sql.append(" AND CK.A_SISNKAI_CD = S.A_SISNKAI_CD)");
        }
        sql.append(" ORDER BY ");
        sql.append(" S.A_SOTI_ID");
        sql.append(", SK.A_KYOKYU_CD");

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
    protected PreparedStatement setParameter(PreparedStatement ps,
                    IBusinessObject bo) throws SQLException {

        IReceptEquipInfoGetBO paramBO = (IReceptEquipInfoGetBO) bo;
        int index = 1;

        ps.setString(index++, paramBO.getBillId());
        if (paramBO.getDivId() != null && paramBO.getDivId().length > 0) {
            // 監視装置IDが設定されている場合
            for (int i = 0; i < paramBO.getDivId().length; i++) {
                ps.setString(index++, paramBO.getDivId()[i]);
            }
        }
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            ps.setString(index++, paramBO.getTermId());
        }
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

        ArrayList list = new ArrayList();
        if (rs != null) {

            ResultSetWrap rsw = new ResultSetWrap(rs);

            while (rsw.next()) {

                SupplyInfoGetRsltBO rec = new SupplyInfoGetRsltBO();

                // 装置ＩＤを設定
                rec.setSotiId(rsw.getString("A_SOTI_ID"));
                // 供給先ＣＤを設定
                rec.setKyokyuCd(rsw.getIntNull("A_KYOKYU_CD"));
                // 供給先名称を設定
                rec.setKyokyuNm(rsw.getString("A_KYOKYU_NM"));

                list.add(rec);
            }
        }
        return list;
    }
}


/*
 * $Log: SupplyInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
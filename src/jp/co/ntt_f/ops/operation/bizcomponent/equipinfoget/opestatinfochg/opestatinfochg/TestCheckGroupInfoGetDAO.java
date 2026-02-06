package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.opestatinfochg;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.UsKbnConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 試験･診断グループ情報取得クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 */
public class TestCheckGroupInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TestCheckGroupInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "試験･診断グループ情報取得";

    /**
     * メッセージハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(TestCheckGroupInfoGetDAO.class);

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("",
                    "TestCheckGroupInfoGetDAO");

    /**
     * 検索用のSQL文です。
     */
    private static final String SELECT_SQL = "SELECT "
                    + HINT
                    + " SIKEN.A_REKKA_FLG, SIKEN.A_UNIT_SYUTK_FLG, SINDAN.A_UNITGETMETHOD_CD "
                    + "FROM E_SOTI SOTI, E_SIKENKOMOKU SIKEN, E_SINDANGROUP SINDAN "
                    + "WHERE SOTI.A_SOTI_ID = ? "
                    + "AND SOTI.A_GENYOU_FLG = ? "
                    + "AND SIKEN.A_SIKENGRP_CD = SOTI.A_SIKENGRP_CD "
                    + "AND SIKEN.A_US_KBN = ? "
                    + "AND SIKEN.A_SHORI_NO = ? "
                    + "AND SINDAN.A_SINDANGRP_CD = SOTI.A_SINDANGRP_CD ";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public TestCheckGroupInfoGetDAO(String newUserId) {
        super(FUNCTION_NAME, newUserId);
    }

    /**
     * <p>[概 要] 試験･診断グループ情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo 検索条件オブジェクト
     * @return 検索結果
     */
    public String createSql(IBusinessObject bo) {
        return SELECT_SQL;
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps PreparedStatementオブジェクト
     * @param bo ビジネスオブジェクト
     * @return PreparedStatementオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo)
                    throws SQLException {
        int index = 0;
        TestCheckGroupInfoGetBO paramBo = (TestCheckGroupInfoGetBO) bo;
        ps.setString(++index, paramBo.getSotiId());
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON);
        ps.setInt(++index, UsKbnConstants.STATE_INFO);
        ps.setString(++index, paramBo.getShoriNo());
        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs ResultSetオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {
        List list = new ArrayList();
        while (rs.next()) {
            TestCheckGroupInfoGetBO row = new TestCheckGroupInfoGetBO();
            row.setRekkaFlg(rs.getInt("A_REKKA_FLG"));
            row.setUnitSyutkFlg(rs.getInt("A_UNIT_SYUTK_FLG"));
            row.setUnitgetmethodCd(rs.getInt("A_UNITGETMETHOD_CD"));
            list.add(row);
        }
        return list;
    }
}
/*
 * $Log: TestCheckGroupInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.opestatinfochg;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import jp.co.ntt_f.ops.common.constants.KizokuFlgConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.UsKbnConstants;
import jp.co.ntt_f.ops.common.constants.UnitSuSyutkFlgConstants;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ユニット数更新対象監視装置レコード排他クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2012/01/10 故障管理ID:0001380 対応。</p>
 * <p>Copyright(c) 2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2012/01/10 故障管理ID:0001380 対応 渋谷 克則
 */
final class OpeStatSotiSelectDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatSotiSelectDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "ユニット数更新対象監視装置レコード排他";

    /**
     * ＲＯＷＮＵＭ定数定義です。
     */
    public static final int ROWNUM_NO = 1;

    /**
     * 親装置番号定数定義です。
     */
    public static final String OYASOUCHI_NO = "00";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("INDEX(SOTIA E_SOTI_N1)", "OpeStatSotiSelectDAO");

    /**
     * ヒント句です。
     */
    private static final String HINT1
                            = DBUtil.createSelHint(
                              "INDEX(SOTIB E_SOTI_N1) INDEX(SIKEN E_SIKENKOMOKU_P)"
                            , "OpeStatSotiSelectDAO");

    /**
     * ヒント句です。
     */
    private static final String HINT2
                            = DBUtil.createSelHint("INDEX(OPEA E_OPE_N2)", "OpeStatSotiSelectDAO");

    /**
     * ヒント句です。
     */
    private static final String HINT3
                            = DBUtil.createSelHint("INDEX(OPEB E_OPE_P)", "OpeStatSotiSelectDAO");

    /**
     * ヒント句です。
     */
    private static final String HINT4
                            = DBUtil.createSelHint("INDEX(OPE E_OPE_N2)", "OpeStatSotiSelectDAO");

    /**
     * ヒント句です。
     */
    private static final String HINT5
                            = DBUtil.createSelHint(
                              "INDEX(SOTIB E_SOTI_N1) INDEX(TREE E_SOUCI_TREE_U1) INDEX(SIKEN E_SIKENKOMOKU_P)"
                            , "OpeStatSotiSelectDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(OpeStatSotiSelectDAO.class);

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * SQLです。
     */
    private static final String SQL = "SELECT "
                    + HINT
                    + " SOTIA.A_SOTI_ID"
                    + " FROM"
                    + " E_SOTI SOTIA,"
                    + " (SELECT"
                    + HINT1
                    + " SOTIB.A_SOTI_ID"
                    + " FROM"
                    + " E_SOTI SOTIB,"
                    + " E_SIKENKOMOKU SIKEN,"
                    + " (SELECT"
                    + HINT2
                    + " OPEA.A_SOUCHI_NO,OPEA.A_SOTI_ID,OPEA.A_SHORI_NO"
                    + " FROM"
                    + " E_OPE OPEA"
                    + " WHERE"
                    + " OPEA.A_UNTNG_ID = ?"
                    + " AND"
                    + " OPEA.A_OPE1 IS NOT NULL"
                    + " AND"
                    + " NOT EXISTS"
                    + " (SELECT"
                    + HINT3
                    + " 1"
                    + " FROM"
                    + " E_OPE OPEB"
                    + " WHERE"
                    + " OPEA.A_UNTN_ID = OPEB.A_UNTN_ID"
                    + " AND"
                    + " OPEB.A_UNTNG_ID = ?"
                    + " AND"
                    + " OPEB.A_TIME <="
                    + " (SELECT"
                    + " OPEC.A_TIME"
                    + " FROM"
                    + " (SELECT"
                    + HINT4
                    + " ROWNUM,OPE.A_TIME"
                    + " FROM"
                    + " E_OPE OPE"
                    + " WHERE"
                    + " OPE.A_UNTNG_ID = ?"
                    + " AND"
                    + " OPE.A_TIME < ?"
                    + " AND"
                    + " OPE.A_KIZOKU_FLG = ?"
                    + " ORDER BY OPE.A_REC_TIMESTAMP DESC"
                    + " ) OPEC"
                    + " WHERE"
                    + " ROWNUM = ?"
                    + " ))) OPEZ"
                    + " WHERE"
                    + " OPEZ.A_SOUCHI_NO = ?"
                    + " AND"
                    + " OPEZ.A_SOTI_ID = SOTIB.A_SOTI_ID"
                    + " AND"
                    + " SOTIB.A_GENYOU_FLG = ?"
                    + " AND"
                    + " SOTIB.A_SIKENGRP_CD = SIKEN.A_SIKENGRP_CD"
                    + " AND"
                    + " SIKEN.A_US_KBN = ?"
                    + " AND"
                    + " SIKEN.A_SHORI_NO = OPEZ.A_SHORI_NO"
                    + " AND"
                    + " SIKEN.A_UNIT_SYUTK_FLG = ?"
                    + " UNION"
                    + " SELECT"
                    + HINT5
                    + " SOTIB.A_SOTI_ID"
                    + " FROM"
                    + " E_SOTI SOTIB,"
                    + " E_SOUCI_TREE TREE,"
                    + " E_SIKENKOMOKU SIKEN,"
                    + " (SELECT"
                    + HINT2
                    + " OPEA.A_SOUCHI_NO,OPEA.A_SOTI_ID,OPEA.A_SHORI_NO"
                    + " FROM"
                    + " E_OPE OPEA"
                    + " WHERE"
                    + " OPEA.A_UNTNG_ID = ?"
                    + " AND"
                    + " OPEA.A_OPE1 IS NOT NULL"
                    + " AND"
                    + " NOT EXISTS"
                    + " (SELECT"
                    + HINT3
                    + " 1"
                    + " FROM"
                    + " E_OPE OPEB"
                    + " WHERE"
                    + " OPEA.A_UNTN_ID = OPEB.A_UNTN_ID"
                    + " AND"
                    + " OPEB.A_UNTNG_ID = ?"
                    + " AND"
                    + " OPEB.A_TIME <="
                    + " (SELECT"
                    + " OPEC.A_TIME"
                    + " FROM"
                    + " (SELECT"
                    + HINT4
                    + " ROWNUM,OPE.A_TIME"
                    + " FROM"
                    + " E_OPE OPE"
                    + " WHERE"
                    + " OPE.A_UNTNG_ID = ?"
                    + " AND"
                    + " OPE.A_TIME < ?"
                    + " AND"
                    + " OPE.A_KIZOKU_FLG = ?"
                    + " ORDER BY OPE.A_REC_TIMESTAMP DESC"
                    + " ) OPEC"
                    + " WHERE"
                    + " ROWNUM = ?"
                    + " ))) OPEZ"
                    + " WHERE"
                    + " OPEZ.A_SOUCHI_NO <> ?"
                    + " AND"
                    + " OPEZ.A_SOTI_ID = TREE.A_SOTI_ID"
                    + " AND"
                    + " OPEZ.A_SOUCHI_NO = TREE.A_SOUCHI_NO"
                    + " AND"
                    + " TREE.A_KO_SOTI_ID = SOTIB.A_SOTI_ID"
                    + " AND"
                    + " SOTIB.A_GENYOU_FLG = ?"
                    + " AND"
                    + " SOTIB.A_SIKENGRP_CD = SIKEN.A_SIKENGRP_CD"
                    + " AND"
                    + " SIKEN.A_US_KBN = ?"
                    + " AND"
                    + " SIKEN.A_SHORI_NO = OPEZ.A_SHORI_NO"
                    + " AND"
                    + " SIKEN.A_UNIT_SYUTK_FLG = ?"
                    + " ) SOTIC"
                    + " WHERE"
                    + " SOTIA.A_SOTI_ID = SOTIC.A_SOTI_ID"
                    + " AND"
                    + " SOTIA.A_GENYOU_FLG = ?"
                    + " FOR UPDATE OF SOTIA.A_SOTI_ID";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public OpeStatSotiSelectDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        // SQL
        StringBuffer sql = new StringBuffer(SQL);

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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo)
                    throws SQLException {

        OpeStatLockBO paramBo = (OpeStatLockBO) bo;

        int index = 0;
        ps.setLong(++index, paramBo.getUntngId());
        ps.setLong(++index, paramBo.getUntngId());
        ps.setLong(++index, paramBo.getUntngId());
        ps.setTimestamp(++index, paramBo.getTime());
        ps.setInt(++index, KizokuFlgConstants.FLAG_OFF);
        ps.setInt(++index, ROWNUM_NO);
        ps.setString(++index, OYASOUCHI_NO);
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON);
        ps.setInt(++index, UsKbnConstants.STATE_INFO);
        ps.setInt(++index, UnitSuSyutkFlgConstants.FLAG_ON);
        ps.setLong(++index, paramBo.getUntngId());
        ps.setLong(++index, paramBo.getUntngId());
        ps.setLong(++index, paramBo.getUntngId());
        ps.setTimestamp(++index, paramBo.getTime());
        ps.setInt(++index, KizokuFlgConstants.FLAG_OFF);
        ps.setInt(++index, ROWNUM_NO);
        ps.setString(++index, OYASOUCHI_NO);
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON);
        ps.setInt(++index, UsKbnConstants.STATE_INFO);
        ps.setInt(++index, UnitSuSyutkFlgConstants.FLAG_ON);
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON);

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
        return null;
    }
}

/*
 * $Log: OpeStatSotiSelectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.mediationnodetrbl.mediationnodetrbl;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.SotiIfCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.ntt_f.ops.mediation.common.constants.FunctionConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ＳＮＭＰ装置・通信サーバ管理登録処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伴 宏瑛
 */
final class SnmpMedEntryDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SnmpMedEntryDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＳＮＭＰ装置・通信サーバ管理登録処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "SnmpMedEntryDAO");

    /**
     * 登録用の SQL 文です。
     */
    private static final String INSERT_SQL =

        "insert " + HINT
            + " into E_SNMP_MED "       // ＳＮＭＰ装置・通信サーバ管理Ｅ
            + "(A_SNMP_MED_ID,"
            + " A_SOTI_ID,"
            + " A_SERVERM_ID,"
            + " A_REC_TIMESTAMP,"
            + " A_REC_UPDATE_ID)"
        + " select"
            + " A_SNMP_MED_ID_SEQ.nextval,"
            + " A_SOTI_ID,"
            + " ?,"
            + " sysdate,"
            + " '" + FunctionConstants.TRBL_SUPPORT_ID + "'"
        + " from E_SOTI"
        + " where A_SOTI_IF_CD = " + SotiIfCdConstants.SNMP
          + " and A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public SnmpMedEntryDAO(String newUserId) {
        super (FUNCTION_NAME, newUserId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        return INSERT_SQL;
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
    protected PreparedStatement setParameter(
                PreparedStatement ps, IBusinessObject bo) throws SQLException {

        ServerInfoBO serverInfoBO = (ServerInfoBO)bo;

        ps.setLong(1, serverInfoBO.getServermId());

        return ps;
    }

}

/*
 * $Log: SnmpMedEntryDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

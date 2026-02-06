package jp.co.ntt_f.ops.snmp.bizcomponent.mline.monitoring.msgctrl.snmpinfocollect;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ＳＮＭＰ日報情報一時記録更新クラスです。</p>
 * <p>[詳 細] 検索キー(監視装置ＩＤ:sotiId ＯＩＤ：oid)です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 兼子 英明
 */
public class SNMPDayReptInfoUpdDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SNMPDayReptInfoUpdDAO.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＳＮＭＰ日報情報一時記録更新";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createUpdHint("", "SNMPDayReptInfoUpdDAO");

    /**
     * 更新用の SQL 文です。
     */
    private static final String UPDATE_SQL =

        "UPDATE " + HINT
        + " E_SNMP_NIPPO SET "
        + "   A_MAX = ?, A_MAX_HM = ?, A_MIN = ?, A_MIN_HM = ?, A_REC_TIMESTAMP = SYSDATE, A_REC_UPDATE_ID = ? "
        + " WHERE A_SOTI_ID = ? and "
        + "       A_OID = ?";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public SNMPDayReptInfoUpdDAO(String newUserId) {

        super (FUNCTION_NAME, newUserId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        return UPDATE_SQL;
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter
                    (PreparedStatement ps, IBusinessObject bo) throws SQLException {

        SNMPDayReptInfoBO selectBO = (SNMPDayReptInfoBO)bo;

        ps.setBigDecimal(1, selectBO.getMax());
        ps.setString(2, selectBO.getMaxHm());
        ps.setBigDecimal(3, selectBO.getMin());
        ps.setString(4, selectBO.getMinHm());
        ps.setString(5, selectBO.getRecUpdateId());
        ps.setString(6, selectBO.getSotiId());
        ps.setString(7, selectBO.getOid());

        return ps;
    }


}

/*
 * $Log: SNMPDayReptInfoUpdDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

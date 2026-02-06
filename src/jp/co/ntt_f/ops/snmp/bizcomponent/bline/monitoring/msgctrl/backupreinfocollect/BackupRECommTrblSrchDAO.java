package jp.co.ntt_f.ops.snmp.bizcomponent.bline.monitoring.msgctrl.backupreinfocollect;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 簡易ＲＥ通信異常検索クラスです。</p>
 * <p>[詳 細] 検索キー(簡易ＲＥＩＤ:KannireId)です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 兼子 英明
 */
public class BackupRECommTrblSrchDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BackupRECommTrblSrchDAO.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "簡易ＲＥ通信異常検索";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "BackupRECommTrblSrchDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
        " SELECT " + HINT
        + "     E_TUSHIN.A_TUSHIN_CD,"
        + "     E_TUSHIN.A_TUSHIN_NM,"
        + "     E_TUSHIN.A_KEIHOUSBT_CD,"
        + "     E_TUSHIN.A_KEIHO_SIBT_CD,"
        + "     E_TUSHIN.A_KEIHO_SIST_CD,"
        + "     E_KEIHOUSBT.A_KEIHOUSBT_NM"
        + " FROM"
        + "     E_TUSHIN INNER JOIN E_KEIHOUSBT ON"
        + "      (E_KEIHOUSBT.A_KEIHOUSBT_CD = E_TUSHIN.A_KEIHOUSBT_CD)"
        + " WHERE"
        + "     E_TUSHIN.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.BKUPRE_COMM_ERROR;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public BackupRECommTrblSrchDAO(String newUserId) {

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
        return SELECT_SQL;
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
        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {
        ArrayList lst = new ArrayList();
        ResultSetWrap rsW =  new ResultSetWrap(rs);

        while (rsW.next()) {
            BackupRECommTrblSrchBO row = new BackupRECommTrblSrchBO();

            row.setTushinCd(rsW.getInt("A_TUSHIN_CD")); // 通信異常CD
            row.setTushinNm(rsW.getString("A_TUSHIN_NM")); // 通信異常名称
            row.setKeihousbtCd(rsW.getShort("A_KEIHOUSBT_CD")); // 警報種別CD
            row.setKeihoSibtCd(rsW.getByte("A_KEIHO_SIBT_CD")); // 警報識別CD
            row.setKeihoSistCd(rsW.getByte("A_KEIHO_SIST_CD")); // 警報識別詳細CD
            row.setKeihousbtNm(rsW.getString("A_KEIHOUSBT_NM")); // 警報種別名称
            lst.add(row);
        }

        return lst;
    }
}

/*
 * $Log: BackupRECommTrblSrchDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

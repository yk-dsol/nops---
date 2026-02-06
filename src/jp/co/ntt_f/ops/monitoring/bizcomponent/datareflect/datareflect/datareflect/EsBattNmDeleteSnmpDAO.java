package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.datareflect;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.common.util.db.AbstractDeleteDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 蓄電池名称差分テーブルの差分削除機能です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 瓦葺 圭介
 */
public class EsBattNmDeleteSnmpDAO extends AbstractDeleteDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsBattNmDeleteSnmpDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "蓄電池名称差分テーブルの差分削除機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createDelHint("", "EsBattNmDeleteSnmpDAO");

    /**
     * 削除用の SQL 文です。
     */
    private static final String DELETE_SQL =
        "DELETE "
        + HINT + " "
        + "ES_BATT_NM_KS "
        + "WHERE "
        + "A_DATA_SAKUSEI_ID = ? ";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public EsBattNmDeleteSnmpDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] SQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     * @see jp.co.ntt_f.ops.common.util.db.AbstractDeleteDAO
     *         #createSql(jp.co.nttcom.raspberry.common.connection.IBusinessObject)
     */
    protected String createSql(IBusinessObject bo) {
        return DELETE_SQL;
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps PreparedStatementオブジェクト
     * @param bo ビジネスオブジェクト
     * @return PreparedStatementオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @see jp.co.ntt_f.ops.common.util.db.AbstractDeleteDAO
     *         #setParameter(java.sql.PreparedStatement, jp.co.nttcom.raspberry.common.connection.IBusinessObject)
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo) throws SQLException {

        DataSakuseiBO reqBo = (DataSakuseiBO)bo;
        int index = 0;
        ps.setLong(++index, reqBo.getDataSakuseiId()); // データ作成要求管理ＩＤ

        return ps;
    }
}

/*
 * $Log: EsBattNmDeleteSnmpDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
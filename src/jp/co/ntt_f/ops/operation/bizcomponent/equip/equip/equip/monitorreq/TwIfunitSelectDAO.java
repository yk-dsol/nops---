package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaDAO;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] Ｉ／Ｆ変換ユニットデータＷＫ検索機能クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/02/15 CWK2-0292 対応。
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 瓦葺 圭介
 */
public class TwIfunitSelectDAO extends AbstractSchemaDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TwIfunitSelectDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "Ｉ／Ｆ変換ユニットデータＷＫ検索機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "TwIfunitSelectDAO");

    /**
     * 検索用の SQL 文です。
     */
    private String selectSQL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param userId ユーザID
     */
    public TwIfunitSelectDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);
        StringBuffer bf = new StringBuffer();
        bf.append("SELECT ");
        bf.append   (HINT + " ");
        bf.append   ("C_REC_ID ");
        bf.append("FROM ");
        bf.append   ("TW_IFUNIT ");
        bf.append("WHERE ");
        bf.append("C_RE_ID = HEXTORAW(?) ");
        bf.append("AND ");
        bf.append("C_DATA_SAKUSEI_ID = ? ");
        selectSQL = bf.toString();
    }

    /**
     * <p>[概 要] 検索処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public Collection select(DBConnection conn, IBusinessObject bo)throws SQLException {

        PreparedStatement ps = null;
        ResultSet rs = null;
        ArrayList list = new ArrayList();
        int index = 0;
        DataSakuseiBO reqBo = (DataSakuseiBO)bo;

        try {

            ps = conn.prepareStatement(selectSQL);
            ps.setString(++index, reqBo.getDataSatblId());
            ps.setLong(++index, reqBo.getDataSakuseiId());
            rs = ps.executeQuery();

            while (rs.next()) {
                EsXferunitBO row = new EsXferunitBO(reqBo);
                row.setXferunitId(rs.getString("C_REC_ID"));
                list.add(row);
            }

        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
            if (ps != null) {
                try {
                    ps.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
        }
        return list;
    }
}

/*
 * $Log: TwIfunitSelectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
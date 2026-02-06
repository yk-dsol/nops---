package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfodisp.opestatinfodisp;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp.OpeStatInfo;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 運転状態情報取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/3/30 CWK2-0222 SI3 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 * @author 2006/3/30 梅崎 聡 CWK2-0222 SI3 SQL改善
 */
public class OpeStatInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "運転状態情報取得";

    /**
     * ヒント句です。
     */
    // CWK2-0222 SI3 修正開始
//  private static final String HINT = DBUtil.createSelHint("",
//                  "OpeStatInfoGetDAO");
    private static final String HINT = DBUtil.createSelHint(
                    "INDEX(A E_OPE_N2)",
                    "OpeStatInfoGetDAO");
    // CWK2-0222 SI3 修正終了

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(OpeStatInfoGetDAO.class);

    /**
     * SQLです。
     */
    private static final String SQL = "SELECT "
        + HINT
        + " A.A_UNTN_ID"
        + " ,DECODE(A.A_OPE1 , NULL , ' ' , SUBSTRB(A.A_OPE1 , 1 , 1))"
        + " ,A.A_OPE2"
        + " FROM E_OPE A";



    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public OpeStatInfoGetDAO(String newUserId) {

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

        StringBuffer sb = new StringBuffer(SQL);
        sb.append(" WHERE A.A_UNTNG_ID = ?");
        sb.append(" AND A.A_TIME <= ?");

        sb.append("ORDER BY A.A_UNTN_ID");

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
            OpeStatInfo rec;
            int columnIndex;
            while (rs.next()) {

                columnIndex = 1;

                rec = new OpeStatInfo();
                // 運転状態ＩＤを設定
                rec.setUntnId(rs.getString(columnIndex));
                columnIndex++;
                // 形式（運転状態情報１）を設定
                rec.setType(rs.getString(columnIndex));
                columnIndex++;
                // 運転状態情報２を設定
                rec.setOpe2(rs.getString(columnIndex));
                columnIndex++;

                list.add(rec);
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
    protected PreparedStatement setParameter(PreparedStatement ps,
                    IBusinessObject bo) throws SQLException {

        OpeStatSrchReqBO paramBO = (OpeStatSrchReqBO) bo;
        int index = 0;
        // 運転状態グループＩＤを設定
        ps.setLong(++index, paramBO.getUntngId());
        // 時計情報を設定
        ps.setTimestamp(++index, paramBO.getTime());
        return ps;
    }
}

/*
 * $Log: OpeStatInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
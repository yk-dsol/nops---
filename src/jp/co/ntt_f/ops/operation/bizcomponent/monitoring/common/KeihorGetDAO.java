package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.common;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 警報履歴取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] CWK2-0010 MA 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/07/28 原口 雅則 初版
 */
public class KeihorGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KeihorGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報履歴取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "KeihorGetDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
        "SELECT "
        + HINT
        + " A.A_SITEN_CD"
        + ", A.A_EIGYO_CD"
        + ", A.A_SC_CD"
        + ", A.A_BILL_ID"
        + ", A.A_FLOOR_CD"
        + ", A.A_FLOOR_NM"
        + ", A.A_SOTI_ID"
        + ", C.A_SOT_NM1"
        + ", C.A_SOT_NM2"
        + ", C.A_GOKI"
        + ", B.A_SISNKAI_CD AS A_SISNKAI_BL_CD"
        + ", A.A_SISNKAI_SO_CD"
        + ", A.A_SISNJGSH_CD"
        + ", A.A_KEIHOU_NM"
        + ", A.A_KEIHOUSBT_NM"
        + ", A.A_TAIOUBUNRUI_NM"
        + " FROM"
        + " E_KEIHOR A"
        + ", E_KIKIBILL B"
        + ", E_SOTI C"
        + " WHERE A.A_KEIHO_ID = ?"
        + " AND A.A_BILL_RID = B.A_BILL_RID(+)"
        + " AND A.A_KSOUCHI_RID = C.A_KSOUCHI_RID(+)";


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public KeihorGetDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        return SELECT_SQL;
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

        KeihorGetBO paramBO = (KeihorGetBO) bo;
        int index = 0;

        ps.setLong(++index, paramBO.getKeihoId());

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

        ArrayList lst = new ArrayList();
        while (rs.next()) {

            ResultSetWrap wrap = new ResultSetWrap(rs);
            KeihorGetBO record = new KeihorGetBO();

            // ブロック支店CD
            record.setSitenCd(rs.getInt("A_SITEN_CD"));
            // 県域支店CD
            record.setEigyoCd(rs.getInt("A_EIGYO_CD"));
            // サービスセンタCD
            record.setScCd(rs.getInt("A_SC_CD"));
            // ビルID
            record.setBillId(rs.getString("A_BILL_ID"));
            // 設置フロアCD
            record.setFloorCd(wrap.getIntNull("A_FLOOR_CD"));
            // 設置フロア名称
            record.setFloorNm(rs.getString("A_FLOOR_NM"));
            // 監視装置ID
            record.setSotiId(rs.getString("A_SOTI_ID"));
            // 監視装置名称（共有）
            record.setSotNm1(rs.getString("A_SOT_NM1"));
            // 監視装置名称（個別）
            record.setSotNm2(rs.getString("A_SOT_NM2"));
            // 号器
            record.setGoki(wrap.getIntNull("A_GOKI"));
            // 資産管理会社CD（ビル）
            record.setSisnkaiBlCd(wrap.getIntNull("A_SISNKAI_BL_CD"));
            // 資産管理会社CD（装置）
            record.setSisnkaiSoCd(wrap.getIntNull("A_SISNKAI_SO_CD"));
            // 資産管理事業所CD
            record.setSisnjgshCd(wrap.getIntNull("A_SISNJGSH_CD"));
            // 警報内容名称
            record.setKeihouNm(rs.getString("A_KEIHOU_NM"));
            // 警報種別名称
            record.setKeihousbtNm(rs.getString("A_KEIHOUSBT_NM"));
            // 対応分類名称
            record.setTaioubunruiNm(rs.getString("A_TAIOUBUNRUI_NM"));

            lst.add(record);
        }
        return lst;
    }
}

/*
 * $Log: KeihorGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

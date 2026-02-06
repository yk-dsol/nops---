package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.opestatinfochg;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 自動劣化判定運転状態最新取得クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/10 v2_2-51 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉 初版
 * @author 2007/01/10 野崎 啓史 v2_2-51 変更
 */
public class AutoLostJudgeOpeStatNewstGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = "$Id: AutoLostJudgeOpeStatNewstGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(AutoLostJudgeOpeStatNewstGetDAO.class);

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "自動劣化判定運転状態最新取得";

    /**
     * ヒント句です。
     */
    //v2_2-51 変更開始
    //private static final String HINT = DBUtil.createSelHint("", "AutoLostJudgeOpeStatNewstGetDAO");
    private static final String HINT = DBUtil.createSelHint("INDEX(E_AUTO_OPE E_AUTO_OPE_N1) "
            , "AutoLostJudgeOpeStatNewstGetDAO");
    //v2_2-51 変更終了

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL = "SELECT "
                    + HINT
                    //v2_2-51 追加開始
                    + " A_FLOOR_CD,"
                    + " A_FLOOR_NM,"
                    + " A_KSOUCHI_RID,"
                    + " A_SIKEN_LAST_MDT,"
                    + " A_BSKN_ST,"
                    + " A_SINDAN_KEISOKU_NM,"
                    + " A_YORYO, "
                    //v2_2-51 追加終了
                    + " A_SIKEN_NEXT_MDT"
                    + " FROM E_AUTO_OPE"
                    + " WHERE A_SOTI_ID = ?"
                    + " AND A_REC_TIMESTAMP ="
                    //v2_2-51 変更開始
                    //+ " (SELECT MAX(A_REC_TIMESTAMP) FROM E_AUTO_OPE WHERE A_SOTI_ID = ?)";
                    + " (SELECT /*+ INDEX(E_AUTO_OPE E_AUTO_OPE_N1)  */"
                    + " MAX(A_REC_TIMESTAMP) FROM E_AUTO_OPE WHERE A_SOTI_ID = ?)";
                    //v2_2-51 変更終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public AutoLostJudgeOpeStatNewstGetDAO(String newUserId) {
        super(FUNCTION_NAME, newUserId);
    }

    /**
     * <p>[概 要] 子装置ID取得を取得します。</p>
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
        // 自動劣化判定運転状態最新取得情報格納クラスを取得
        AutoLostJudgeOpeStatNewstGetBO paramBo = (AutoLostJudgeOpeStatNewstGetBO) bo;
        int index = 0;
        // SQLのパラメータ
        ps.setString(++index, paramBo.getSotiId());
        ps.setString(++index, paramBo.getSotiId());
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
        //v2_2-51 追加行
        ResultSetWrap rsw = new ResultSetWrap(rs);
        while (rs.next()) {
            AutoLostJudgeOpeStatNewstGetBO row = new AutoLostJudgeOpeStatNewstGetBO();

            //v2_2-51 追加開始
            row.setFloorCd(rsw.getShortNull("A_FLOOR_CD"));
            row.setFloorNm(rs.getString("A_FLOOR_NM"));
            row.setKsouchiRid(rsw.getLong("A_KSOUCHI_RID"));
            row.setSikenLastMdt(rs.getTimestamp("A_SIKEN_LAST_MDT"));
            row.setBsknSt(rsw.getIntNull("A_BSKN_ST"));
            row.setSindanKeisokuNm(rs.getString("A_SINDAN_KEISOKU_NM"));
            row.setYoryo(rs.getString("A_YORYO"));
            //v2_2-51 追加終了
            row.setSikenNextMdt(rs.getTimestamp("A_SIKEN_NEXT_MDT"));

            list.add(row);
        }
        return list;
    }
}
/*
 * $Log: AutoLostJudgeOpeStatNewstGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

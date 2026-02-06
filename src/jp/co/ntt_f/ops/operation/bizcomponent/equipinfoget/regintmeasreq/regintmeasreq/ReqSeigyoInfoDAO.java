package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasreq.regintmeasreq;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.mdb.equipinfoget.regintmeasreq.regintmeasreq.EndReqBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 要求管理情報の取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/03/16 CWK2-0012 SI4 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 平田  幸士
 * @author 2006/03/16 前田 淳子 CWK2-0012 SI4 バグ修正
 */
public class ReqSeigyoInfoDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ReqSeigyoInfoDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "要求管理情報の取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("",
                    "ReqSeigyoInfoDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(ReqSeigyoInfoDAO.class);

    /**
     * SQLです。
     */
    private static final String SQL = "SELECT "
                    + HINT
                    + " A_YOUKYUK_ID"
                    + ", A_YOUKYU_SBT"
                    + ", A_GAMEN_ID"
                    + ", A_TEIKAN_KID"
                    + ", A_UNTNG_ID"
                    + ", A_ENKSE_ID"
                    + ", A_ONDG_ID"
                    + " FROM E_REQUEST"
                    + " WHERE"
                    + " A_TERM_ID = ?"
                    // CWK2-0012 SI4 修正開始
                    //+ " AND A_YOUKYU_SBT IN (?, ?)"
                    + " AND A_YOUKYU_SBT = ?"
                    // CWK2-0012 SI4 修正終了
                    + " AND A_SOTI_ID = ?"
                    + " UNION"
                    + " SELECT "
                    + " A_YOUKYUK_ID"
                    + ", A_YOUKYU_SBT"
                    + ", A_GAMEN_ID"
                    + ", A_TEIKAN_KID"
                    + ", A_UNTNG_ID"
                    + ", A_ENKSE_ID"
                    + ", A_ONDG_ID"
                    + " FROM"
                    + " E_REQUEST"
                    + " WHERE"
                    + " A_TERM_ID = ?"
                    // CWK2-0012 SI4 修正開始
                    //+ " AND A_YOUKYU_SBT = ?"
                    + " AND A_YOUKYU_SBT IN (?, ?)"
                    // CWK2-0012 SI4 修正終了
                    + " AND A_YOKYUP_ID = "
                    + " (SELECT"
                    + " A_YOUKYUK_ID"
                    + " FROM E_REQUEST"
                    + " WHERE"
                    + " A_TERM_ID = ?"
                    + " AND A_YOUKYU_SBT = ?"
                    + " AND A_SOTI_ID = ?)";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public ReqSeigyoInfoDAO(String userId) {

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

        return SQL;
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

        EndReqBO paramBO = (EndReqBO) bo;
        int index = 0;

        ps.setString(++index, paramBO.getTermId());             // 端末管理ID
        // CWK2-0012 SI4 削除行
        //ps.setInt(++index, YoukyuSbtConstants.OPE_STATE_INFO_COLLECT);  // 要求種別CD
        ps.setInt(++index, YoukyuSbtConstants.REMOTE_CONTROL);          // 要求種別CD
        ps.setString(++index, paramBO.getSotiId());             // 監視装置ID
        ps.setString(++index, paramBO.getTermId());             // 端末管理ID
        // CWK2-0012 SI4 追加行
        ps.setInt(++index, YoukyuSbtConstants.OPE_STATE_INFO_COLLECT);  // 要求種別CD
        ps.setInt(++index, YoukyuSbtConstants.REG_INT_MEASUREMENT);  // 要求種別CD
        ps.setString(++index, paramBO.getTermId());             // 端末管理ID
        ps.setInt(++index, YoukyuSbtConstants.REMOTE_CONTROL);          // 要求種別CD
        ps.setString(++index, paramBO.getSotiId());             // 監視装置ID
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

        if (rs != null) {
            ResultSetWrap rsWrap = new ResultSetWrap(rs);

            while (rsWrap.next()) {
                HashMap map = new HashMap();
                map.put("A_YOUKYUK_ID", rs.getObject("A_YOUKYUK_ID"));
                map.put("A_YOUKYU_SBT", rs.getObject("A_YOUKYU_SBT"));
                map.put("A_GAMEN_ID", rs.getObject("A_GAMEN_ID"));
                map.put("A_TEIKAN_KID", rs.getObject("A_TEIKAN_KID"));
                map.put("A_UNTNG_ID", rs.getObject("A_UNTNG_ID"));
                map.put("A_ENKSE_ID", rs.getObject("A_ENKSE_ID"));
                map.put("A_ONDG_ID", rs.getObject("A_ONDG_ID"));
                lst.add(map);
            }
        }
        return lst;
    }
}

/*
 * $Log: ReqSeigyoInfoDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

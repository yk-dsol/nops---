package jp.co.ntt_f.ops.operation.bizcomponent.support.supportbasic.coresssharesrch;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.coresssharesrch.CoressShareSrchReqBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 対応先検索の非監視設備情報取得処理用データアクセスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/06/01 CWK2-0297 SI4</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/06/01 森 美也子 CWK2-0297 SI4
 */
public final class CoressShareSrchSetubiInfoGetDAO extends AbstractSelectDAO  {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CoressShareSrchSetubiInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "対応先検索の非監視設備情報取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "CoressShareSrchSetubiInfoGetDAO");

    /**
     * SQL文用半角空白です。
     */
    private static final String LC_SPACE = " ";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public CoressShareSrchSetubiInfoGetDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        // SQLの作成
        StringBuffer sql = new StringBuffer();

        sql.append("SELECT ");
        sql.append("DISTINCT * FROM ( ");
        sql.append(ptnSelCenterDiv(bo));
        sql.append("UNION ");
        sql.append(ptnSelXfer(bo));
        sql.append("UNION ");
        sql.append(ptnSelXferunit(bo));
        sql.append("UNION ");
        sql.append(ptnSelkanniRe(bo));
        sql.append(")");

        return sql.toString();
    }

    /**
     * <p>[概 要] センタ接続装置の設備IDを取得するSQLを作成します。</p>
     * <p>[詳 細] 設置フロアCDまで設定されている場合と、監視装置まで設定されている場合で<br>
     *            SQL文の検索条件を動的に分けます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    protected String ptnSelCenterDiv(IBusinessObject bo) {

        // 引継ぎ検索条件
        CoressShareSrchReqBO ibo = (CoressShareSrchReqBO) bo;

        // SQLの作成
        StringBuffer sql = new StringBuffer();

        sql.append("SELECT ");
        sql.append("A_SETUBI_ID ");
        sql.append("FROM ");
        sql.append("E_CENTER_DIV ");
        sql.append("WHERE ");
        if (ibo.getSotiId() != null) {
            sql.append("A_CENTER_DIV_ID = ? ");
        } else if (ibo.getFloorCd() != NullValueConstants.INT_NULL) {
            sql.append("A_BILL_ID = ? ");
            sql.append("AND A_FLOOR_CD = ? ");
        }
        sql.append("AND A_GENYOU_FLG = ");
        sql.append(GenyouFlgConstants.FLAG_ON);
        sql.append(LC_SPACE);

        return sql.toString();
    }

    /**
     * <p>[概 要] 情報転送装置の設備IDを取得するSQLを作成します。</p>
     * <p>[詳 細] 設置フロアCDまで設定されている場合と、監視装置まで設定されている場合で<br>
     *            SQL文の検索条件を動的に分けます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    protected String ptnSelXfer(IBusinessObject bo) {

        // 引継ぎ検索条件
        CoressShareSrchReqBO ibo = (CoressShareSrchReqBO) bo;

        // SQLの作成
        StringBuffer sql = new StringBuffer();

        sql.append("SELECT ");
        sql.append("A_SETUBI_ID ");
        sql.append("FROM ");
        sql.append("E_XFER ");
        sql.append("WHERE ");
        if (ibo.getSotiId() != null) {
            sql.append("A_XFER_ID = ? ");
        } else if (ibo.getFloorCd() != NullValueConstants.INT_NULL) {
            sql.append("A_BILL_ID = ? ");
            sql.append("AND A_FLOOR_CD = ? ");
        }
        sql.append("AND A_GENYOU_FLG = ");
        sql.append(GenyouFlgConstants.FLAG_ON);
        sql.append(LC_SPACE);

        return sql.toString();
    }

    /**
     * <p>[概 要] 情報転送装置ユニットの設備IDを取得するSQLを作成します。</p>
     * <p>[詳 細] 設置フロアCDまで設定されている場合と、監視装置まで設定されている場合で<br>
     *            SQL文の検索条件を動的に分けます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    protected String ptnSelXferunit(IBusinessObject bo) {

        // 引継ぎ検索条件
        CoressShareSrchReqBO ibo = (CoressShareSrchReqBO) bo;

        // SQLの作成
        StringBuffer sql = new StringBuffer();

        sql.append("SELECT ");
        sql.append("A_SETUBI_ID ");
        sql.append("FROM ");
        sql.append("E_XFERUNIT ");
        sql.append("WHERE ");
        if (ibo.getSotiId() != null) {
            sql.append("A_XFERUNIT_ID = ? ");
        } else if (ibo.getFloorCd() != NullValueConstants.INT_NULL) {
            sql.append("A_BILL_ID = ? ");
            sql.append("AND A_FLOOR_CD = ? ");
        }
        sql.append("AND A_GENYOU_FLG = ");
        sql.append(GenyouFlgConstants.FLAG_ON);
        sql.append(LC_SPACE);

        return sql.toString();
    }

    /**
     * <p>[概 要] 簡易REの設備IDを取得するSQLを作成します。</p>
     * <p>[詳 細] 設置フロアCDまで設定されている場合と、監視装置まで設定されている場合で<br>
     *            SQL文の検索条件を動的に分けます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    protected String ptnSelkanniRe(IBusinessObject bo) {

        // 引継ぎ検索条件
        CoressShareSrchReqBO ibo = (CoressShareSrchReqBO) bo;

        // SQLの作成
        StringBuffer sql = new StringBuffer();

        sql.append("SELECT ");
        sql.append("A_SETUBI_ID ");
        sql.append("FROM ");
        sql.append("E_KANNIRE ");
        sql.append("WHERE ");
        if (ibo.getSotiId() != null) {
            sql.append("A_KANNIRE_ID = ? ");
        } else if (ibo.getFloorCd() != NullValueConstants.INT_NULL) {
            sql.append("A_BILL_ID = ? ");
            sql.append("AND A_FLOOR_CD = ? ");
        }
        sql.append("AND A_GENYOU_FLG = ");
        sql.append(GenyouFlgConstants.FLAG_ON);
        sql.append(LC_SPACE);

        return sql.toString();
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

        // 引継ぎ検索条件
        CoressShareSrchReqBO ibo = (CoressShareSrchReqBO) bo;

        // バインド用カウンタ
        int index = 0;

        if (ibo.getSotiId() != null) {
            // センタ接続装置用
            ps.setString(++index, ibo.getSotiId());
            // 情報転送装置用
            ps.setString(++index, ibo.getSotiId());
            // 情報転送装置ユニット用
            ps.setString(++index, ibo.getSotiId());
            // 簡易RE用
            ps.setString(++index, ibo.getSotiId());
        } else if (ibo.getFloorCd() != NullValueConstants.INT_NULL) {
            // センタ接続装置用
            ps.setString(++index, ibo.getBillId());
            ps.setInt(++index, ibo.getFloorCd());
            // 情報転送装置用
            ps.setString(++index, ibo.getBillId());
            ps.setInt(++index, ibo.getFloorCd());
            // 情報転送装置ユニット用
            ps.setString(++index, ibo.getBillId());
            ps.setInt(++index, ibo.getFloorCd());
            // 簡易RE用
            ps.setString(++index, ibo.getBillId());
            ps.setInt(++index, ibo.getFloorCd());
        }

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

        ResultSetWrap rsw = new ResultSetWrap(rs);

        // 戻り値の格納
        List resLst = new ArrayList();

        while (rsw.next()) {
            String setsubiId = rsw.getString(CoressShareSrchReqBO.SETUBI_ID);
            resLst.add(setsubiId);
        }

        return resLst;
    }
}

/*
 * $Log: CoressShareSrchSetubiInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

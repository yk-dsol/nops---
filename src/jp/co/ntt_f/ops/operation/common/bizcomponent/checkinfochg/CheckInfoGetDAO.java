package jp.co.ntt_f.ops.operation.common.bizcomponent.checkinfochg;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 診断情報取得永続化クラスです。</p>
 * <p>[詳 細] 診断情報を取得するSQLを発行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
final class CheckInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CheckInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(CheckInfoGetDAO.class);

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "診断情報取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "CheckInfoGetDAO");

    /**
     * SQLです。
     */
    private static final String SQL =
                    "SELECT "
                    + HINT
                    +   " SI.A_SINDAN_ID"      // 診断ID
                    +   ", SI.A_SINDAN1"       // 診断情報１
                    +   ", SI.A_SOTI_ID"       // 監視装置ID
                    +   ", SI.A_KO_SOTI_ID"    // 子監視装置ＩＤ
                    +   ", SI.A_SOUCHI_NO"     // 装置番号
                    +   ", SO.A_SINDANGRP_CD"  // 診断設備グループCD
                    +   ", SO.A_SOTIKBN_CD"    // 装置区分CD
                    + " FROM"
                    +   " E_SINDAN SI"         // 診断
                    +   ", E_SOTI SO"          // 監視装置
                    + " WHERE"
                    +   " SI.A_SHINDAN_G = ?"
                    +   " AND"
                    +   " SI.A_SOTI_ID = ?"
                    +   " AND"
                    +   " SI.A_SOTI_ID = SO.A_SOTI_ID"
                    +   " AND"
                    +   " SO.A_GENYOU_FLG = ?"
                    + " ORDER BY SI.A_SINDAN_ID";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public CheckInfoGetDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] SQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    protected String createSql(IBusinessObject bo) {
        return SQL;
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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo) throws SQLException {

        // 診断情報取得格納オブジェクトを取得
        CheckInfoGetBO checkInfoBO = (CheckInfoGetBO)bo;

        int i = 1;
        ps.setString(i++, checkInfoBO.getShindanG());
        ps.setString(i++, checkInfoBO.getSotiId());
        ps.setInt(i++, checkInfoBO.getGenyouFlg());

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
        while (rs.next()) {
            CheckInfoGetBO row = new CheckInfoGetBO();
            row.setSindanId(rs.getLong("A_SINDAN_ID"));
            row.setSindan1(rs.getString("A_SINDAN1"));
            row.setSotiId(rs.getString("A_SOTI_ID"));
            row.setKoSotiId(rs.getString("A_KO_SOTI_ID"));
            row.setSouchiNo(rs.getString("A_SOUCHI_NO"));
            row.setSindangrpCd(rs.getInt("A_SINDANGRP_CD"));
            row.setSotikbnCd(rs.getInt("A_SOTIKBN_CD"));
            list.add(row);
        }

        return list;
    }

}

/*
 * $Log: CheckInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */

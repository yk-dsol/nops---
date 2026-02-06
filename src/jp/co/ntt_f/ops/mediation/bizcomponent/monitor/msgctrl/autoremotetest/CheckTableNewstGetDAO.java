package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.autoremotetest;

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
 * <p>[概 要] 単一診断テーブル最新取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/4/4 CWK2-0004 SI4 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 * @author 2006/4/4 藤本 薫 CWK2-0004 SI4 バグ修正
 */
public class CheckTableNewstGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CheckTableNewstGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "単一診断テーブル最新取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("",
                    "CheckTableNewstGetDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(CheckTableNewstGetDAO.class);

    /**
     * SQLです。
     */
    private static final String SQL =
        "SELECT "
        + HINT
        + " A_SINDAN_SYU_MDT"               // 診断情報取得日時
        + ", A_SHINDAN_G"                   // 診断グループ識別
        + ", A_SIKIBETU_FLG"                // 識別フラグ
        + ", A_KIZOKU_FLG"                  // 継続フラグ
        + ", A_ERROR_CD"                    // エラーCD
        + ", A_SINDAN_ID"                   // 診断ID
        + " FROM"
        + " E_SINDAN"
        + " WHERE"
        + " A_SINDAN_ID ="
        +   " (SELECT MAX(A_SINDAN_ID)"
        +   " FROM E_SINDAN S1"
        +   " WHERE A_REC_TIMESTAMP ="
        +     " (SELECT MAX(A_REC_TIMESTAMP)"
        +     " FROM E_SINDAN"
        +     " WHERE A_SOTI_ID = S1.A_SOTI_ID"
        // CWK2-0004 SI4 追加行
        +     " AND A_SIKIBETU_FLG = S1.A_SIKIBETU_FLG"
        +     " AND A_TIME = S1.A_TIME"
        +     ")"
        +   " AND A_SOTI_ID = ?"
        // CWK2-0004 SI4 追加行
        +   " AND A_SIKIBETU_FLG = ?"
        +   " AND A_TIME BETWEEN ? AND ?"
        +   ")";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public CheckTableNewstGetDAO(String userId) {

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

        CheckTableNewstGetBO paramBO = (CheckTableNewstGetBO) bo;

        int i = 1;
        ps.setString(i++, paramBO.getSotiId());           // 監視装置ID
        // CWK2-0004 SI4 追加行
        ps.setInt(i++, paramBO.getSikibetuFlg());         // 識別フラグ
        ps.setTimestamp(i++, paramBO.getMinTime());       // 時計情報(最小)
        ps.setTimestamp(i++, paramBO.getMaxTime());       // 時計情報(最大)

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
            CheckTableNewstGetBO record = new CheckTableNewstGetBO();
            record.setSindanSyuMdt(rs.getTimestamp("A_SINDAN_SYU_MDT"));
            record.setShindanG(rs.getString("A_SHINDAN_G"));
            record.setSikibetuFlg(rs.getInt("A_SIKIBETU_FLG"));
            record.setKizokuFlg(rs.getInt("A_KIZOKU_FLG"));
            record.setErrorCd(rs.getString("A_ERROR_CD"));
            record.setSindanId(rs.getLong("A_SINDAN_ID"));

            lst.add(record);
        }
        return lst;
    }
}

/*
 * $Log: CheckTableNewstGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

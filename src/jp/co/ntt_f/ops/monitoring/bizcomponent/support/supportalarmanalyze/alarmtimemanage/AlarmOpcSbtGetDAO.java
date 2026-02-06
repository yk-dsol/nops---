package jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.alarmtimemanage;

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
 * <p>[概 要] アラームに関連付けされた、対応基本の東西ＯＰＣ区分を取得します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 検索条件となるリクエストBOはAlarmTimeoutBOである必要があります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩
 */
public class AlarmOpcSbtGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmOpcSbtGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "対応基本東西区分取得DAO";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("",
            "AlarmOpcSbtGetDAO");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public AlarmOpcSbtGetDAO(String userId) {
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
        return   " SELECT "
                + HINT
                + " SITEN.A_OPSSBT_CD AS OPSSBT"
                + " FROM E_ALM ALM, E_TAIOU TAIOU , E_SITEN SITEN"
                + " WHERE ALM.A_ALMS_ID = ? "
                + " AND TAIOU.A_TAIOU_ID = ALM.A_TAIOU_ID"
                + " AND TAIOU.A_SITEN_RID = SITEN.A_SITEN_RID ";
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
    protected PreparedStatement setParameter (PreparedStatement ps, IBusinessObject bo)
            throws SQLException {
        AlarmTimeoutBO originalBo = (AlarmTimeoutBO)bo;
        ps.setLong(1, Long.parseLong(originalBo.getAlmsId()));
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
        // ラッパーオブジェクトを作成
        ResultSetWrap rsWrap = new ResultSetWrap(rs);
        // 検索結果格納リスト
        List result = new ArrayList();
        // 検索結果を取得
        if (rs != null && rsWrap.next()) {
            result.add(new Integer(rsWrap.getIntNull("OPSSBT")));
        }
        return result;
    }
}

/*
 * $Log: AlarmOpcSbtGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

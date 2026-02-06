package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.checkinfocollect;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 警報履歴更新処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/06/20 CWK2-0223 PT2 対応により追加。</p>
 * <p>[履 歴] 2007/06/14 故障管理ID:0000371 対応。</p>
 * <p>Copyright(c) 2006,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 野崎 啓史
 * @author 2007/06/14 原口 雅則 故障管理ID:0000371 対応
 */
final class CheckInfoCollectKeihorUpdDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CheckInfoCollectKeihorUpdDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "A1856";

    /**
     * SELECT文のヒント句です。
     */
    private static final String HINT_SEL =
        DBUtil.createSelHint("INDEX(E_KEIHOR E_KEIHOR_N8)", "CheckInfoCollectKeihorUpdDAO");

    /**
     * UPDATE文のヒント句です。
     */
    private static final String HINT_UPD =
        DBUtil.createUpdHint("INDEX(E_KEIHOR E_KEIHOR_N8)", "CheckInfoCollectKeihorUpdDAO");

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "警報履歴更新処理";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public CheckInfoCollectKeihorUpdDAO(String newUserId) {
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
        StringBuffer sql = new StringBuffer();
        sql.append("UPDATE ");
        sql.append (HINT_UPD);
        sql.append(" E_KEIHOR");
        sql.append(" SET ");
        sql.append(" A_SHINDAN_G = ?");
        sql.append(", A_REC_TIMESTAMP = SYSDATE");
        sql.append(", A_REC_UPDATE_ID = '").append(FUNCTION_ID).append("'");
        sql.append(createWhereSql());

        return sql.toString();
    }

    /**
     * <p>[概 要] 実行するテーブルロック用のSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createLockSql(IBusinessObject bo) {
        StringBuffer sql = new StringBuffer();
        sql.append("SELECT ");
        sql.append (HINT_SEL);
        sql.append(" A_KEIHO_ID");
        sql.append(" FROM E_KEIHOR");
        sql.append(createWhereSql());
        sql.append(" FOR UPDATE NOWAIT");

        return sql.toString();
    }

    /**
     * <p>[概 要] SQLのWHERE句を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return WHERE句
     */
    private String createWhereSql() {
        StringBuffer sb = new StringBuffer();
        sb.append (" WHERE ");
        sb.append     ("A_SOTI_ID = ?");
        sb.append     (" AND ");
        sb.append     ("A_HE_HU_FLG = ").append(HeHuFlgConstants.GENERATING);
        sb.append     (" AND ");
        sb.append     ("A_KEIHO_SIBT_CD = ").append(KeihoSibtCdConstants.CHANGE_GROUND);
        sb.append     (" AND ");
        sb.append     ("A_SHINDAN_G IS NULL");
        sb.append     (" AND ");
        sb.append     ("A_KEIHOUSBT_CD <= ").append(KeihouSbtCdConstants.ST);
        sb.append     (" AND ");
        sb.append     ("A_KEIHOUSBT_CD <> ").append(KeihouSbtCdConstants.COMM_TROUBLE);
        sb.append     (" AND ");
        sb.append     ("A_KHAFU_DT >= TO_DATE(?, 'YYYY-MM-DD HH24:MI:SS')");
        // 故障管理ID:0000371 追加開始
        sb.append     (" AND ");
        sb.append     ("A_KHAFU_DT <= TO_DATE(?, 'YYYY-MM-DD HH24:MI:SS')");
        // 故障管理ID:0000371 追加終了
        return sb.toString();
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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo) throws SQLException {

        CheckInfoCollectKeihorUpdBO parBO = (CheckInfoCollectKeihorUpdBO) bo;

        int index = 0;

        ps.setString(++index, parBO.getSindanG());
        ps.setString(++index, parBO.getSotiId());
        ps.setString(++index, parBO.getKeihotime());
        // 故障管理ID:0000371 追加開始
        ps.setString(++index, parBO.getDiHasseiMdt());
        // 故障管理ID:0000371 追加終了
        return ps;
    }

    /**
     * <p>[概 要] テーブルロック用のSQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setLockParameter(PreparedStatement ps, IBusinessObject bo) throws SQLException {

        CheckInfoCollectKeihorUpdBO parBO = (CheckInfoCollectKeihorUpdBO) bo;

        int index = 0;

        ps.setString(++index, parBO.getSotiId());
        ps.setString(++index, parBO.getKeihotime());
        // 故障管理ID:0000371 追加開始
        ps.setString(++index, parBO.getDiHasseiMdt());
        // 故障管理ID:0000371 追加終了
        return ps;
    }
}

/*
 * $Log: CheckInfoCollectKeihorUpdDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

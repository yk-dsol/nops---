package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.wattmeterextr.wattmeterextr;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 電力量情報記録登録クラスです。</p>
 * <p>[詳 細] 電力量情報記録を登録するSQLを発行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西野 淳子
 */
public class WattmeterInfoRecEntryDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = "$Id: WattmeterInfoRecEntryDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 電力量情報記録登録処理の実行処理名です。
     */
    private static final String FUNCTION_NAME = "電力量情報記録登録処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "WattmeterInfoRecEntryDAO");

    /**
     * SQLです。
     */
    private static final String SQL = "INSERT "
                + HINT
                + " INTO"
                + " E_DERYOKU"
                + " ("
                + " A_DENRYOKUKI_ID"         // 電力量情報記録ID
                + " ,A_DENRYOKU_SAKUIN_ID"   // 電力量情報索引ID
                + " ,A_DEN_KEI_MDT"          // 計測日時
                + " ,A_KEISOKU_ERR_CD"       // 計測値エラーコード
                + " ,A_REC_TIMESTAMP"        // レコード更新日時
                + " ,A_REC_UPDATE_ID"        // レコード更新者
                + ") VALUES ("
                +   " ?, ?,"
                +  "TO_DATE(CONCAT(TO_CHAR(SYSDATE,'YYYYMMDD'), ?), 'YYYYMMDDHH24MISS'),"
                +  "  ?, SYSDATE, ?)";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public WattmeterInfoRecEntryDAO(String newUserId) {

        super(FUNCTION_NAME, newUserId);

    }


    /**
     * <p>[概 要] 電力量情報索引情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo 検索条件オブジェクト
     * @return 検索結果
     */
    public String createSql(IBusinessObject bo) {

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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo)
                    throws SQLException {

        WattmeterInfoRecEntryBO entryBO = (WattmeterInfoRecEntryBO) bo;
        int index = 0;
        ps.setLong(++index, entryBO.getDenryokukiId());     // 電力量情報記録ID
        ps.setLong(++index, entryBO.getDenryokuSakuinId()); // 電力量情報索引ID
        ps.setString(++index, entryBO.getDenKeiMdt());      // 計測日時
        ps.setInt(++index, entryBO.getKeisokuErrCd());      // 計測値エラーコード
        ps.setString(++index, entryBO.getRecUpdateId());    // レコード更新者
        return ps;
    }

}
/*
 * $Log: WattmeterInfoRecEntryDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
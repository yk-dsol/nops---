package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.fixedgetinforeflect;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.CSyukeiKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.EngBatSbtCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 設備運転状態（蓄電池）運転可能初期時間（新）検索クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/07/28 CWK2-0271PT2 対応。
 *            2006/12/21 CWK2-0029S後 対応。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/07/28 広瀬 直之 初版
 * @author 2006/12/21 広瀬 直之 CWK2-0029S後
 */
public final class EUntenTmUntenImTmNewSelectDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EUntenTmUntenImTmNewSelectDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "運転可能初期時間（新）検索処理";

    /**
     * ヒント句です。
     */
    private static final String HINT =
        DBUtil.createSelHint("", "EUntenTmUntenImTmNewSelectDAO");

    /**
     * SQL文です。
     */
    private static final String SQL =
        "SELECT "
        + HINT + " "
        +     "DECODE(KK.C_SYUKEI_KBN_CD, "
        +         CSyukeiKbnCdConstants.BAT_48V + ", '" + EngBatSbtCdConstants.BAT_48V + "', '"
        +         EngBatSbtCdConstants.BAT_OTHER + "') A_ENGBATSBT_CD, "
        +     "MIN(DECODE(HJ.C_HAN_HOJI_TM, "
        +         "NULL, HJ.C_NORMAL_HOJI_TM, "
        +         "HJ.C_HAN_HOJI_TM)) A_UNTEN_IM_TM "
        + "FROM "
        +     "TW_KSK_SETTEI KK, "
        +     "TW_HOJI_KANRI HJ "
        + "WHERE "
        +     "KK.C_SOTI_ID = HEXTORAW(?) "
        +     "AND "
        // CWK2-0029S後 修正開始
        //+     "KK.C_REC_ID = HJ.C_KSKREC_ID(+) "
        +     "KK.C_REC_ID = HJ.C_KSKREC_ID "
        // CWK2-0029S後 修正終了
        + "GROUP BY "
        +     "DECODE(KK.C_SYUKEI_KBN_CD, "
        +         CSyukeiKbnCdConstants.BAT_48V + ", '" + EngBatSbtCdConstants.BAT_48V + "', '"
        +         EngBatSbtCdConstants.BAT_OTHER + "') "
        + "ORDER BY "
        +     "A_ENGBATSBT_CD DESC ";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public EUntenTmUntenImTmNewSelectDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        return SQL;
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
            ResultSetWrap rsw = new ResultSetWrap(rs);
            while (rs.next()) {
                EUntenTmBO row = new EUntenTmBO();
                row.setEngbatsbtCd(rsw.getString("A_ENGBATSBT_CD"));
                row.setUntenImTm(rsw.getIntNull("A_UNTEN_IM_TM"));

                list.add(row);
            }
        }
        return list;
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
        EUntenTmBO row = (EUntenTmBO) bo;
        int index = 0;
        ps.setString(++index, row.getSotiId());
        return ps;
    }
}

/*
 * $Log: EUntenTmUntenImTmNewSelectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */

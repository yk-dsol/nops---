package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.fixedgetinforeflect;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 設備運転状態追加クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/07/28 CWK2-0271PT2 対応。
 * </p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/07/28 広瀬直之 初版
 */
public final class EUntenTmInsertDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EUntenTmInsertDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "設備運転状態追加処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "EUntenTmInsertDAO");

    /**
     * SQL文です。
     */
    private static final String SQL =
        "INSERT "
            + HINT + " "
            + "INTO "
            + "E_UNTEN_TM ("
            +     "A_SOTI_ID, "
            +     "A_BILL_ID, "
            +     "A_ENGBATSBT_CD, "
            +     "A_SOUCHI_COND, "
            +     "A_UNTEN_DT, "
            +     "A_UNTEN_IM_TM, "
            +     "A_REC_TIMESTAMP, "
            +     "A_REC_UPDATE_ID "
            + ") VALUES ( "
            +     "?, "
            +     "?, "
            +     "?, "
            +     "?, "
            +     "?, "
            +     "?, "
            +     "SYSDATE, "
            +     "? "
            + ")";
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public EUntenTmInsertDAO(String userId) {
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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo)
            throws SQLException {
        EUntenTmBO paramBo = (EUntenTmBO) bo;
        PreparedStatementWrap psw = new PreparedStatementWrap(ps);
        int index = 0;
        psw.setString(++index, paramBo.getSotiId());
        psw.setString(++index, paramBo.getBillId());
        psw.setString(++index, paramBo.getEngbatsbtCd());
        psw.setInt(++index, paramBo.getSouchiCond());
        psw.setTimestamp(++index, paramBo.getUntenDt());
        psw.setIntNull(++index, paramBo.getUntenImTm());
        psw.setString(++index, paramBo.getRecUpdateId());
        return ps;
    }
}

/*
 * $Log: EUntenTmInsertDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */

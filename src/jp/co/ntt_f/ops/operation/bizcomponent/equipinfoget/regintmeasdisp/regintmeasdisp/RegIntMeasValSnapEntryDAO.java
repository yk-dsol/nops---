package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdisp;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.KeisokuErrCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 定間隔計測値スナップ登録永続化データアクセスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public class RegIntMeasValSnapEntryDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasValSnapEntryDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "定間隔計測値スナップ登録";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "RegIntMeasValSnapEntryDAO");

    /**
     * SQLです。
     */
    private static final String SQL = "INSERT "
                    + HINT
                    + " INTO E_TEIKAN_VAL_SNAP"
                    + " ("
                    + " A_TEIKAN_SNAP_ID"
                    + ", A_TEIKAN_ID"
                    + ", A_TEIKAN_KID"
                    + ", A_BILL_ID"
                    + ", A_BILL_NM"
                    + ", A_FLOOR_CD"
                    + ", A_FLOOR_NM"
                    + ", A_SOTI_ID"
                    + ", A_SOT_NM1"
                    + ", A_SOT_NM2"
                    + ", A_GOKI"
                    + ", A_SOTIGN_CD"
                    + ", A_SOTIGN_NM"
                    + ", A_SISNKAI_CD"
                    + ", A_SISNKAI_NM"
                    + ", A_SISNJGSH_CD"
                    + ", A_SISNJGSH_NM"
                    + ", A_KEISOKU_CD"
                    + ", A_KEISOKU_NM"
                    + ", A_KEISOKUTANSISBT_CD"
                    + ", A_KEISOKUTANI_CD"
                    + ", A_KEISOKUTANI_NM"
                    + ", A_KYOKUSEI"
                    + ", A_TIME"
                    + ", A_KEISOKU"
                    + ", A_KEISOKU_ERR_CD"
                    + ", A_REC_TIMESTAMP"
                    + ", A_REC_UPDATE_ID"
                    + ")"
                    + " SELECT"
                    + " ?"
                    + ", TE.A_TEIKAN_ID"
                    + ", TE.A_TEIKAN_KID"
                    + ", TE.A_BILL_ID"
                    + ", TE.A_BILL_NM"
                    + ", TE.A_FLOOR_CD"
                    + ", TE.A_FLOOR_NM"
                    + ", TE.A_SOTI_ID"
                    + ", TE.A_SOT_NM1"
                    + ", TE.A_SOT_NM2"
                    + ", TE.A_GOKI"
                    + ", TE.A_SOTIGN_CD"
                    + ", TE.A_SOTIGN_NM"
                    + ", TE.A_SISNKAI_CD"
                    + ", TE.A_SISNKAI_NM"
                    + ", TE.A_SISNJGSH_CD"
                    + ", TE.A_SISNJGSH_NM"
                    + ", TE.A_KEISOKU_CD"
                    + ", TE.A_KEISOKU_NM"
                    + ", TE.A_KEISOKUTANSISBT_CD"
                    + ", TE.A_KEISOKUTANI_CD"
                    + ", TE.A_KEISOKUTANI_NM"
                    + ", TE.A_KYOKUSEI"
                    + ", TE.A_TIME"
                    + ", TE.A_KEISOKU"
                    + ", TE.A_KEISOKU_ERR_CD"
                    + ", SYSDATE"
                    + ", ?"
                    + " FROM"
                    + " E_TEIKAN TE"
                    + " WHERE"
                    + " TE.A_BILL_ID = ?"
                    + " AND"
                    + " TE.A_KEISOKU_ERR_CD != ?";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public RegIntMeasValSnapEntryDAO(String userId) {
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
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo)
                    throws SQLException {

        SnapEntryReqBO paramBo = (SnapEntryReqBO) bo;
        int index = 0;
        ps.setLong(++index, paramBo.getTeikanSnapId());
        ps.setString(++index, paramBo.getKojinUserId());
        ps.setString(++index, paramBo.getBillId());
        ps.setInt(++index, KeisokuErrCdConstants.NO_MEASUREMENT_TERMINAL);
        return ps;
    }
}
/*
 * $Log: RegIntMeasValSnapEntryDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

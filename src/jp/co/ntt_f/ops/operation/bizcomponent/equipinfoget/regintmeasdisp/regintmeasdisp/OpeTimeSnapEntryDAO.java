package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdisp;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.SouchiCondConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 運転時間スナップ登録永続化データアクセスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public class OpeTimeSnapEntryDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeTimeSnapEntryDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "運転時間スナップ登録";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "OpeTimeSnapEntryDAO");

    /**
     * SQLです。
     */
    private static final String SQL = "INSERT "
                    + HINT
                    + " INTO E_UNTEN_TM_SNAP"
                    + " ("
                    + "A_SNAP_GID"
                    + ", A_SOTI_ID"
                    + ", A_ENGBATSBT_CD"
                    + ", A_BILL_ID"
                    + ", A_SOUCHI_COND"
                    + ", A_UNTEN_TM"
                    + ", A_UNTEN_IM_TM"
                    + ", A_REC_TIMESTAMP"
                    + ", A_REC_UPDATE_ID"
                    + ")"
                    + " SELECT"
                    + " ?"
                    + ", UN.A_SOTI_ID"
                    + ", UN.A_ENGBATSBT_CD"
                    + ", UN.A_BILL_ID"
                    + ", UN.A_SOUCHI_COND"
                    + ", DECODE(UN.A_SOUCHI_COND,"
                    + " ?, UN.A_UNTEN_IM_TM,"
                    + " ?, CASE WHEN (0 < (UN.A_UNTEN_DT - SYSDATE))"
                    + " THEN TRUNC((UN.A_UNTEN_DT - SYSDATE) * 60 * 24)"
                    + " ELSE 0 END,"
                    + " ?, NULL)"
                    + ", UN.A_UNTEN_IM_TM"
                    + ", SYSDATE"
                    + ", ?"
                    + " FROM"
                    + " E_UNTEN_TM UN"
                    + " WHERE"
                    + " UN.A_BILL_ID = ?";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public OpeTimeSnapEntryDAO(String userId) {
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
        ps.setLong(++index, paramBo.getSnapGid());
        ps.setInt(++index, SouchiCondConstants.STOP);
        ps.setInt(++index, SouchiCondConstants.RUNNING);
        ps.setInt(++index, SouchiCondConstants.RUNNING_UNKNOWN);
        ps.setString(++index, paramBo.getKojinUserId());
        ps.setString(++index, paramBo.getBillId());
        return ps;
    }
}
/*
 * $Log: OpeTimeSnapEntryDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
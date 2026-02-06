package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.powerfaillatestinfoentry;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 発生中警報スナップ登録処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 */
final class KeihoSnapEntryDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KeihoSnapEntryDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "発生中警報スナップ登録処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "KeihoSnapEntryDAO");

    /**
     * 登録用の SQL 文です。
     */
    private static final String INSERT_SQL =

        " insert " + HINT
        + " into"
        + " E_KEIHO_SNAP("
        + "     A_SNAP_GID,"
        + "     A_KEIHO_ID,"
        + "     A_KHATU_DT,"
        + "     A_BILL_ID,"
        + "     A_BLRANK_CD,"
        + "     A_FLOOR_CD,"
        + "     A_FLOOR_NM,"
        + "     A_XFER_ID,"
        + "     A_SOTI_ID,"
        + "     A_KEIHOU_CD,"
        + "     A_KEIHOU_NM,"
        + "     A_KEIHOUSBT_CD,"
        + "     A_KEIHOUSBT_NM,"
        + "     A_TIKITANSISBT_CD,"
        + "     A_KEIHODT_SBT,"
        + "     A_KEIHO_SIBT_CD,"
        + "     A_KEIHO_SIST_CD,"
        + "     A_TAIOUBUNRUI_CD,"
        + "     A_TAIOUBUNRUI_NM,"
        + "     A_MB_FLG,"
        + "     A_TIDENMSK_FLG,"
        + "     A_TIDENMSKC_FLG,"
        + "     A_KEIHO_MSK_FLG,"
        + "     A_KEIHO_MSKC_FLG,"
        + "     A_SINSETU_FLG,"
        + "     A_ENSIKEN_FLG,"
        + "     A_TUSHINC_FLG,"
        + "     A_HOUDEN_FLG,"
        + "     A_KYOYU_FLG,"
        + "     A_SHINDAN_G,"
        + "     A_KEISOKU_GID,"
        + "     A_REC_TIMESTAMP,"
        + "     A_REC_UPDATE_ID"
        + " )"
        + " select"
        + "     ?,"              // スナップグループ管理ＩＤ
        + "     A_KEIHO_ID,"
        + "     A_KHATU_DT,"
        + "     A_BILL_ID,"
        + "     A_BLRANK_CD,"
        + "     A_FLOOR_CD,"
        + "     A_FLOOR_NM,"
        + "     A_XFER_ID,"
        + "     A_SOTI_ID,"
        + "     A_KEIHOU_CD,"
        + "     A_KEIHOU_NM,"
        + "     A_KEIHOUSBT_CD,"
        + "     A_KEIHOUSBT_NM,"
        + "     A_TIKITANSISBT_CD,"
        + "     A_KEIHODT_SBT,"
        + "     A_KEIHO_SIBT_CD,"
        + "     A_KEIHO_SIST_CD,"
        + "     A_TAIOUBUNRUI_CD,"
        + "     A_TAIOUBUNRUI_NM,"
        + "     A_MB_FLG,"
        + "     A_TIDENMSK_FLG,"
        + "     A_TIDENMSKC_FLG,"
        + "     A_KEIHO_MSK_FLG,"
        + "     A_KEIHO_MSKC_FLG,"
        + "     A_SINSETU_FLG,"
        + "     A_ENSIKEN_FLG,"
        + "     A_TUSHINC_FLG,"
        + "     A_HOUDEN_FLG,"
        + "     A_KYOYU_FLG,"
        + "     A_SHINDAN_G,"
        + "     A_KEISOKU_GID,"
        + "     sysdate,"
        + "     ?"
        + " from"
        + "     E_KEIHO"
        + " where"
        + "     E_KEIHO.A_BILL_ID = ?";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public KeihoSnapEntryDAO(String newUserId) {
        super (FUNCTION_NAME, newUserId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        return INSERT_SQL;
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
    protected PreparedStatement setParameter(
                PreparedStatement ps, IBusinessObject bo) throws SQLException {

        PreparedStatementWrap psw = new PreparedStatementWrap(ps);

        SnapGEntryBO entryBO
            = (SnapGEntryBO)bo;
        psw.setLong(1, entryBO.getSnapGid());
        psw.setString(2, FunctionConstants.POWERFAIL_LATEST_INFO_ENTRY_ID);
        psw.setString(3, entryBO.getBillId());

        return ps;
    }

}

/*
 * $Log: KeihoSnapEntryDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

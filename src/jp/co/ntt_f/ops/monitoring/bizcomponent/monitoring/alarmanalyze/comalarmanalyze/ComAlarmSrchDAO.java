package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.comalarmanalyze;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 共有警報の検索クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 */
final class ComAlarmSrchDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ComAlarmSrchDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "共有警報検索処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "ComAlarmSrchDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(ComAlarmSrchDAO.class);

    /**
     * SQLです。
     */
    private static final String SQL = "SELECT "
                    + HINT
                    + "         KEIHO.A_KEIHO_ID,"
                    + "         KEIHO.A_BILL_ID,"
                    + "         KEIHO.A_SOTI_ID,"
                    + "         KEIHO.A_KEIHOUSBT_CD,"
                    + "         KEIHO.A_TIKITANSISBT_CD,"
                    + "         KEIHO.A_MB_FLG,"
                    + "         KEIHO.A_TIDENMSK_FLG,"
                    + "         KEIHO.A_KEIHO_MSK_FLG,"
                    + "         KEIHO.A_KEIHO_SIBT_CD,"
                    + "         KEIHO.A_KEIHO_SIST_CD,"

                    + "         XFER.A_SISNKAI_CD XFER_SISNKAI_CD,"
                    + "         UNIT.A_SISNKAI_CD UNIT_SISNKAI_CD,"

                    + "         BILL.A_SITEN_CD,"
                    + "         BILL.A_EIGYO_CD,"
                    + "         BILL.A_SC_CD"

                    + "    FROM E_KEIHO_KANREN KEIHO,"
                    + "         E_XFER XFER,"
                    + "         E_XFERUNIT UNIT,"
                    + "         E_KIKIBILL BILL"

                    + "   WHERE KEIHO.A_KEIHO_ID = ?"
                    + "     AND XFER.A_XFER_ID (+) = KEIHO.A_SOTI_ID"
                    + "     AND XFER.A_GENYOU_FLG (+) = " + GenyouFlgConstants.FLAG_ON
                    + "     AND UNIT.A_XFERUNIT_ID (+) = KEIHO.A_SOTI_ID"
                    + "     AND UNIT.A_GENYOU_FLG (+) = " + GenyouFlgConstants.FLAG_ON
                    + "     AND BILL.A_BILL_ID (+) = KEIHO.A_BILL_ID"
                    + "     AND BILL.A_GENYOU_FLG (+) = " + GenyouFlgConstants.FLAG_ON;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public ComAlarmSrchDAO(String userId) {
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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo)
                    throws SQLException {
        ComAlarmSrchBO paramBo = (ComAlarmSrchBO) bo;
        int index = 0;
        ps.setLong(++index, paramBo.getKeihoId());       //警報ID

        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {
        ArrayList list = new ArrayList();
        if (rs != null) {
            while (rs.next()) {
                ComAlarmSrchBO row = new ComAlarmSrchBO();
                ResultSetWrap wrap = new ResultSetWrap(rs);

                //警報ID
                row.setKeihoId(rs.getLong("A_KEIHO_ID"));
                //ビルID
                row.setBillId(rs.getString("A_BILL_ID"));
                //監視装置ID
                row.setSotiId(rs.getString("A_SOTI_ID"));
                //警報種別CD
                row.setKeihousbtCd(rs.getInt("A_KEIHOUSBT_CD"));
                //地気端子種別CD
                row.setTikitansisbtCd(rs.getInt("A_TIKITANSISBT_CD"));
                //M系・簡易RE識別フラグ
                row.setMbFlg(rs.getInt("A_MB_FLG"));
                //停電マスクフラグ
                row.setTidenmskFlg(rs.getInt("A_TIDENMSK_FLG"));
                //警報マスクフラグ
                row.setKeihoMskFlg(rs.getInt("A_KEIHO_MSK_FLG"));
                //警報識別CD
                row.setKeihoSibtCd(rs.getInt("A_KEIHO_SIBT_CD"));
                //警報識別詳細CD
                row.setKeihoSistCd(rs.getInt("A_KEIHO_SIST_CD"));

                //ブロック支店CD
                row.setSitenCd(wrap.getIntNull("A_SITEN_CD"));
                //県域支店CD
                row.setEigyoCd(wrap.getIntNull("A_EIGYO_CD"));
                //サービスセンタCD
                row.setScCd(wrap.getIntNull("A_SC_CD"));

                //資産管理会社CD（情報転送装置）
                row.setXferSisnkaiCd(rs.getInt("XFER_SISNKAI_CD"));
                //資産管理会社CD（情報転送装置ユニット）
                row.setUnitSisnkaiCd(rs.getInt("UNIT_SISNKAI_CD"));

                list.add(row);
            }
        }
        return list;
    }
}

/*
 * $Log: ComAlarmSrchDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
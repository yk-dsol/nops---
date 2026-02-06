package jp.co.ntt_f.ops.operation.bizcomponent.test.systemalarmtest.systemalarmtest;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.MbFlgConstants;
import jp.co.ntt_f.ops.common.constants.TidenMskcFlgConstants;
import jp.co.ntt_f.ops.common.constants.HoudenFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 発生中警報件数取得永続化データアクセスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 */
public class UdgenTrblNumGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UdgenTrblNumGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "発生中警報件数取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("",
                    "UdgenTrblNumGetDAO");

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(UdgenTrblNumGetDAO.class);

    /**
     * SQLです。
     */
    private static final String SQL = "SELECT "
        + HINT
        + " A_MB_FLG"
        + " ,A_KEIHOUSBT_CD"
        + " ,COUNT(A_KEIHO_ID) AS KEIHO_ID_NUM"
        + " FROM E_KEIHO";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public UdgenTrblNumGetDAO(String newUserId) {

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

        SystemAlarmTestActSrchReqBO paramBO = (SystemAlarmTestActSrchReqBO)bo;
        StringBuffer sb = new StringBuffer(SQL);
        sb.append(" WHERE ((A_XFER_ID = ?");
        sb.append(" OR A_SOTI_ID = ?)");
        sb.append(" AND A_TIDENMSKC_FLG != ");
        sb.append(TidenMskcFlgConstants.BEFORE_JUDGE);
        sb.append(" AND A_HOUDEN_FLG != ");
        sb.append(HoudenFlgConstants.BEFORE_JUDGE);
        sb.append(" AND ((A_KEIHOUSBT_CD IN (");
        sb.append(KeihouSbtCdConstants.SMJ);
        sb.append(", ");
        sb.append(KeihouSbtCdConstants.MJ);
        sb.append(", ");
        sb.append(KeihouSbtCdConstants.POWER_FAILURE);
        sb.append(", ");
        sb.append(KeihouSbtCdConstants.MN);
        sb.append("))");
        sb.append(" OR (A_KEIHOUSBT_CD = ");
        sb.append(KeihouSbtCdConstants.COMM_TROUBLE);
        sb.append(" AND A_KEIHO_SIST_CD IN (");
        sb.append(KeihoSistCdConstants.SLU_COMM_ERROR);
        sb.append(", ");
        sb.append(KeihoSistCdConstants.MLU_COMM_ERROR);
        sb.append(", ");
        sb.append(KeihoSistCdConstants.FU_COMM_ERROR);
        sb.append(", ");
        sb.append(KeihoSistCdConstants.SOTI_COMM_ERROR);
        sb.append(")");
        sb.append("))");
        sb.append(" AND A_MB_FLG = ");
        sb.append(MbFlgConstants.M);
        if (paramBO.getKannireId() != null) {
            sb.append(") OR (A_SOTI_ID = ?");
            sb.append(" AND A_KEIHOUSBT_CD IN (");
            sb.append(KeihouSbtCdConstants.MJ);
            sb.append(", ");
            sb.append(KeihouSbtCdConstants.MN);
            sb.append(")");
            sb.append(" AND A_MB_FLG = ");
            sb.append(MbFlgConstants.BKUPRE);
        }
        sb.append(")");
        sb.append(" GROUP BY A_MB_FLG, A_KEIHOUSBT_CD");
        sb.append(" ORDER BY A_MB_FLG, A_KEIHOUSBT_CD");

        return sb.toString();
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
            ResultSetWrap resultSetWrap = new ResultSetWrap(rs);

            while (rs.next()) {

                UdgenTrblNumSrchRsltBO rec = new UdgenTrblNumSrchRsltBO();

                // Ｍ系・簡易ＲＥ識別フラグを設定
                rec.setMbFlg(resultSetWrap.getIntNull("A_MB_FLG"));

                // 警報種別ＣＤを設定
                rec.setKeihousbtCd(resultSetWrap.getIntNull("A_KEIHOUSBT_CD"));

                // 件数（警報ＩＤ）を設定
                rec.setKeihoIdNum(resultSetWrap.getIntNull("KEIHO_ID_NUM"));

                list.add(rec);
            }
        }
        return list;
    }


    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] static フィールド SQL の "?" を bo から設定します。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps,
                    IBusinessObject bo) throws SQLException {

        SystemAlarmTestActSrchReqBO paramBO = (SystemAlarmTestActSrchReqBO) bo;
        int index = 0;
        // 情報転送装置ＩＤを設定
        ps.setString(++index, paramBO.getXferId());
        // 情報転送装置ＩＤを設定
        ps.setString(++index, paramBO.getXferId());
        if (paramBO.getKannireId() != null) {
            // 簡易ＲＥＩＤを設定
            ps.setString(++index, paramBO.getKannireId());
        }
        return ps;
    }
}

/*
 * $Log: UdgenTrblNumGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
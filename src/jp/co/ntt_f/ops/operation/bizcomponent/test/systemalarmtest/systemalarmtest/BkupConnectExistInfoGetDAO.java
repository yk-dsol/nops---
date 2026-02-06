package jp.co.ntt_f.ops.operation.bizcomponent.test.systemalarmtest.systemalarmtest;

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
 * <p>[概 要] Ｂ系接続有無情報取得永続化データアクセスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 */
public class BkupConnectExistInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BkupConnectExistInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "Ｂ系接続有無情報取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("",
                    "BkupConnectExistInfoGetDAO");

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(BkupConnectExistInfoGetDAO.class);

    /**
     * SQLです。
     */
    private static final String SQL = "SELECT "
        + HINT
        + " A.A_CENTER_DIV_ID"
        + " ,A.A_OBLINE_FLG"
        + " ,B.A_KANNIRE_ID"
        + " FROM E_XFER A"
        + " ,E_KANNI_SYUU B";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public BkupConnectExistInfoGetDAO(String newUserId) {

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

        StringBuffer sb = new StringBuffer(SQL);
        sb.append(" WHERE A.A_XFER_ID = ?");
        sb.append(" AND A.A_GENYOU_FLG = ");
        sb.append(GenyouFlgConstants.FLAG_ON);
        sb.append(" AND B.A_XFER_ID(+) = A.A_XFER_ID");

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

                BkupConnectExistInfoSrchRsltBO rec = new BkupConnectExistInfoSrchRsltBO();

                // センタ接続装置ＩＤを設定
                rec.setCenterDivId(resultSetWrap.getString("A_CENTER_DIV_ID"));

                // 旧Ｂ系接続有無を設定
                rec.setOblineFlg(resultSetWrap.getIntNull("A_OBLINE_FLG"));

                // 簡易ＲＥＩＤを設定
                rec.setKannireId(resultSetWrap.getString("A_KANNIRE_ID"));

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
        return ps;
    }
}

/*
 * $Log: BkupConnectExistInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
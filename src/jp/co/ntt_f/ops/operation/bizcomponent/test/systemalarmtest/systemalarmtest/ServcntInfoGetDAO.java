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
import jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest.ServcntInfoBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] サービスセンタ情報取得永続化データアクセスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 */
public class ServcntInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ServcntInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "サービスセンタ情報取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("",
                    "ServcntInfoGetDAO");

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(ServcntInfoGetDAO.class);

    /**
     * SQLです。
     */
    private static final String SQL = "SELECT "
        + HINT
        + " A.A_SITEN_CD"
        + " ,A.A_SITEN_RID"
        + " ,A.A_SITEN_NM"
        + " ,B.A_EIGYO_CD"
        + " ,B.A_EIGYO_RID"
        + " ,B.A_EIGYO_NM"
        + " ,C.A_SC_CD"
        + " ,C.A_SC_RID"
        + " ,C.A_SC_NM"
        + " FROM E_SITEN A"
        + " ,E_EIGYO B"
        + " ,E_SC C";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public ServcntInfoGetDAO(String newUserId) {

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
        sb.append(" WHERE C.A_SC_CD = ?");
        sb.append(" AND C.A_GENYOU_FLG = ");
        sb.append(GenyouFlgConstants.FLAG_ON);
        sb.append(" AND A.A_SITEN_CD = C.A_SITEN_CD");
        sb.append(" AND A.A_GENYOU_FLG = ");
        sb.append(GenyouFlgConstants.FLAG_ON);
        sb.append(" AND B.A_EIGYO_CD = C.A_EIGYO_CD");
        sb.append(" AND B.A_GENYOU_FLG = ");
        sb.append(GenyouFlgConstants.FLAG_ON);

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

                ServcntInfoBO rec = new ServcntInfoBO();

                // ブロック支店ＣＤを設定
                rec.setSitenCd(resultSetWrap.getIntNull("A_SITEN_CD"));

                // ブロック支店履歴ＩＤを設定
                rec.setSitenRid(resultSetWrap.getLongNull("A_SITEN_RID"));

                // ブロック支店名称を設定
                rec.setSitenNm(resultSetWrap.getString("A_SITEN_NM"));

                // 県域支店ＣＤを設定
                rec.setEigyoCd(resultSetWrap.getIntNull("A_EIGYO_CD"));

                // 県域支店履歴ＩＤを設定
                rec.setEigyoRid(resultSetWrap.getLongNull("A_EIGYO_RID"));

                // 県域支店名称を設定
                rec.setEigyoNm(resultSetWrap.getString("A_EIGYO_NM"));

                // サービスセンタＣＤを設定
                rec.setScCd(resultSetWrap.getIntNull("A_SC_CD"));

                // サービスセンタ履歴ＩＤを設定
                rec.setScRid(resultSetWrap.getLongNull("A_SC_RID"));

                // サービスセンタ名称を設定
                rec.setScNm(resultSetWrap.getString("A_SC_NM"));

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

        ServcntInfoSrchReqBO paramBO = (ServcntInfoSrchReqBO) bo;
        int index = 0;
        // サービスセンタＣＤを設定
        ps.setInt(++index, paramBO.getScCd());
        return ps;
    }
}

/*
 * $Log: ServcntInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
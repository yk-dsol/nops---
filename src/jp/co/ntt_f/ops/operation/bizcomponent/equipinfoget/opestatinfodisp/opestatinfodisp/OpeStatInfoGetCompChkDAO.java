package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfodisp.opestatinfodisp;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.KizokuFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 運転状態情報取得完了チェック永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 */
public class OpeStatInfoGetCompChkDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatInfoGetCompChkDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "運転状態情報取得完了チェック";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("",
                    "OpeStatInfoGetCompChkDAO");

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(OpeStatInfoGetCompChkDAO.class);

    /**
     * SQLです。
     */
    private static final String SQL = "SELECT "
                    + HINT
                    + " A.A_TIME"
                    + " ,A.A_ERROR_CD"
                    + " ,DECODE(B.A_MESSAGE_NYU , NULL , '？' , B.A_MESSAGE_NYU)"
                    + " FROM E_OPE A"
                    + " ,E_ERROR B";



    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public OpeStatInfoGetCompChkDAO(String newUserId) {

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
        sb.append(" WHERE A.A_UNTNG_ID = ?");
        sb.append(" AND A.A_TIME = (");
        sb.append(" SELECT MAX(C.A_TIME)");
        sb.append(" FROM E_OPE C");
        sb.append(" WHERE C.A_UNTNG_ID = ?");
        sb.append(" )");
        sb.append(" AND A.A_KIZOKU_FLG = ");
        sb.append(KizokuFlgConstants.FLAG_OFF);
        sb.append(" AND B.A_ERROR_CD(+) = A.A_ERROR_CD");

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
            OpeStatInfoGetCompChkRsltBO rec;
            int columnIndex;
            while (rs.next()) {

                columnIndex = 1;

                rec = new OpeStatInfoGetCompChkRsltBO();
                // 時計情報を設定
                rec.setTime(rs.getTimestamp(columnIndex));
                columnIndex++;
                // エラーＣＤを設定
                rec.setErrorCd(rs.getString(columnIndex));
                columnIndex++;
                // メッセージ内容を設定
                rec.setMessageNyu(rs.getString(columnIndex));
                columnIndex++;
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

        OpeStatSrchReqBO paramBO = (OpeStatSrchReqBO) bo;
        int index = 0;
        // 運転状態グループＩＤを設定
        ps.setLong(++index, paramBO.getUntngId());
        // 運転状態グループＩＤを設定
        ps.setLong(++index, paramBO.getUntngId());
        return ps;
    }
}

/*
 * $Log: OpeStatInfoGetCompChkDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
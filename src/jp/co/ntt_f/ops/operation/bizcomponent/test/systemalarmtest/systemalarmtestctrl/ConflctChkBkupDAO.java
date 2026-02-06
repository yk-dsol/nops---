package jp.co.ntt_f.ops.operation.bizcomponent.test.systemalarmtest.systemalarmtestctrl;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// CWK2-0260SI4 削除開始
// import jp.co.ntt_f.ops.common.constants.JyotaiSbtFlgConstants;
// CWK2-0260SI4 削除終了
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] システム警報試験競合チェック（B系）永続化クラスです。</p>
 * <p>[詳 細] #select() は、レコード件数を返すだけなので必ずList#size() = 1 に
 *            なり、エレメントは Integer です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/5/26 CWK2-0260 SI4 対応。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕 初版
 * @author 2006/5/26 野崎 啓史 CWK2-0260 SI4 バグ修正
 */
public class ConflctChkBkupDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ConflctChkBkupDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "システム警報試験競合チェック（B系）";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "ConflctChkBkupDAO");

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(ConflctChkBkupDAO.class);


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public ConflctChkBkupDAO(String newUserId) {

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

        StringBuffer sql = new StringBuffer();
        sql.append("SELECT");
        sql.append(HINT);
        sql.append(" COUNT(SYS.A_SYTSK_ID)");
        sql.append(" FROM");
        sql.append(" E_SYS_SIKEN SYS");
        sql.append(" WHERE SYS.A_XFER_ID IN (");
        sql.append(" SELECT K.A_XFER_ID FROM E_KANNI_SYUU K WHERE K.A_KANNIRE_ID = ?)");
        // CWK2-0260SI4 削除開始
        // sql.append(" AND SYS.A_JYOTAISBT_FLG = ?");
        // CWK2-0260SI4 削除終了
        sql.append(" AND SYS.A_SIKEN_YOKYU_DT <= SYSDATE");
        sql.append(" AND SYS.A_SIKEN_END_DT > SYSDATE");

        return sql.toString();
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

        ConflctChkBkupBO paramBO = (ConflctChkBkupBO) bo;
        int index = 0;
        // 簡易REIDを設定
        ps.setString(++index, paramBO.getKannireId());
        // 状態種別フラグ（要求中）を設定
        // CWK2-0260SI4 削除開始
        // ps.setInt(++index, JyotaiSbtFlgConstants.MID);
        // CWK2-0260SI4 削除終了

        return ps;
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
            int columnIndex;
            while (rs.next()) {

                columnIndex = 1;
                // 件数を取得
                int num = rs.getInt(columnIndex);

                list.add(new Integer(num));
            }
        }
        return list;
    }
}

/*
 * $Log: ConflctChkBkupDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
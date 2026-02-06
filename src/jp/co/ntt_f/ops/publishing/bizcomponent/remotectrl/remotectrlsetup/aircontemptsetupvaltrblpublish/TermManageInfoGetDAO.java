package jp.co.ntt_f.ops.publishing.bizcomponent.remotectrl.remotectrlsetup.aircontemptsetupvaltrblpublish;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.KTermSbtConstants;
import jp.co.ntt_f.ops.common.constants.ServerSbtConstants;
import jp.co.ntt_f.ops.common.constants.TermPosCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 端末管理情報の取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/15 CWK2-0234 SI4 対応。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 梅崎 聡
 */
public class TermManageInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TermManageInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "端末管理情報の取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("",
                    "TermManageInfoGetDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(TermManageInfoGetDAO.class);

    /**
     * SQLです。
     */
    private static final String SQL = "SELECT "
        + HINT
        + " B.A_TERM_ID TERM_ID"                // 端末管理ID
        + ", C.A_IP_ADDRESS IP_ADDRESS"         // IPアドレス
        + " FROM"
        + " E_TERM A"                           // 端末管理
        + ", E_DELY_TERM B"                     // 配信サーバ・接続端末管理
        + ", E_SERVER C"                        // サーバ管理
        + " WHERE"
        + " A.A_KTERM_SBT = ?"                  // 監視端末種別CD
        + " AND"
        + " A.A_TERM_POS_CD = ?"                // 端末状態CD
        + " AND"
        + " B.A_TERM_ID = A.A_TERM_ID"          // 端末管理ID
        + " AND"
        + " C.A_SERVERM_ID = B.A_SERVERM_ID"    // サーバ管理ID
        + " AND"
        + " C.A_SERVER_SBT = ?";                // サーバ種別


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public TermManageInfoGetDAO(String userId) {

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
    protected PreparedStatement setParameter(PreparedStatement ps,
                    IBusinessObject bo) throws SQLException {

        int index = 0;

        ps.setInt(++index, KTermSbtConstants.SPARE);            // 監視端末種別CD：予備端末
        ps.setInt(++index, TermPosCdConstants.INDIVIDUAL);      // 端末状態CD：監視中
        ps.setString(++index, ServerSbtConstants.PUBLISHING);   // サーバ種別：配信サーバ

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

        ArrayList lst = new ArrayList();
        while (rs.next()) {
            MonitorTermInfoGetBO record = new MonitorTermInfoGetBO();
            record.setTermId(rs.getString("TERM_ID"));
            record.setIpAddress(rs.getString("IP_ADDRESS"));
            lst.add(record);
        }
        return lst;
    }
}

/*
 * $Log: TermManageInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

package jp.co.ntt_f.ops.operation.bizcomponent.test.autoremotetest.autoremotetestcollect;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.SknJisCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 自動遠隔試験スケジュール ID 取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/10 CWK2-0088 MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 長野 初美
 * @author 2006/08/10 野崎 啓史 CWK2-0088 MA 対応
 */
final class AutoRemoteTestScdulIdGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AutoRemoteTestScdulIdGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("",
                    "AutoRemoteTestScdulIdGetDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(AutoRemoteTestScdulIdGetDAO.class);

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "自動遠隔試験スケジュール ID 取得";

    /**
     * SQL です。
     */
    private static final String SQL = "SELECT "
                    + HINT
                    + " A.A_AUTO_REM_ID "          // 自動遠隔試験スケジュール ID
                    + " FROM"
                    + " E_SOTI S"                  // 監視装置
                    + ", E_AUTO_REMSIKEN A"         // 自動遠隔試験スケジュール
                    + " WHERE"
                    + " S.A_XFER_ID = ?"           // 情報転送装置 ID が合致
                    + " AND"
                    + " S.A_SERIAL_CH_NO = ?"      // シリアルチャネル番号が合致
                    + " AND"
                    + " S.A_GENYOU_FLG = ?"        // 現用フラグ 「現用」
                    + " AND"
                    // 自動遠隔試験スケジュールと監視装置を結合
                    + " S.A_SOTI_ID = A.A_SOTI_ID"
                    + " AND"
                    + " A.A_SKNJIS_CD IN (?, ?)"         // 試験状態 CD
                    // CWK2-0088MA 修正開始
                    //+ " AND"
                    //+ " A.A_KIDO_MDT >= SYSDATE - 1/24";    // 起動日時
                    + "";
                    // CWK2-0088MA 修正終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザ ID
     */
    public AutoRemoteTestScdulIdGetDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行する SQL を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL 実行する SQL
     */
    protected String createSql(IBusinessObject bo) {
        return SQL;
    }

    /**
     * <p>[概 要] SQL のパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
      */
    protected PreparedStatement setParameter(PreparedStatement ps,
                    IBusinessObject bo) throws SQLException {

        AutoRemoteTestScdulIdGetBO paramBO = (AutoRemoteTestScdulIdGetBO) bo;

        int i = 1;
        ps.setString(i++, paramBO.getXferId());
        ps.setInt(i++, paramBO.getSerialChNo());
        ps.setInt(i++, paramBO.getGenyouFlg());
        ps.setInt(i++, SknJisCdConstants.TEST_ON);
        ps.setInt(i++, SknJisCdConstants.CHECK_ON);

        return ps;
    }

    /**
     * <p>[概 要] SQL 実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        List lst = new ArrayList();
        // 検索結果は1レコードのみ
        if (rs.next()) {
            AutoRemoteTestScdulIdGetBO record = new AutoRemoteTestScdulIdGetBO();
            record.setAutoRemId(rs.getString("A_AUTO_REM_ID"));
            lst.add(record);
        }
        return lst;
    }
}

/*
 * $Log: AutoRemoteTestScdulIdGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

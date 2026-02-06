package jp.co.ntt_f.ops.operation.bizcomponent.test.autoremotetest.autoremotetestcollect;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] センタ接続装置ＩＤ取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 長野 初美
 */
final class CenterConnectEquipIdGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CenterConnectEquipIdGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("",
                    "CenterConnectEquipIdGetDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(CenterConnectEquipIdGetDAO.class);

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "センタ接続装置 ID 取得";

    /**
     * SQL です。
     */
    private static final String SQL = "SELECT "
                    + HINT
                    + " S.A_SERIAL_CH_NO "          // シリアルチャネル番号
                    + ", X.A_XFER_ID"               // 情報転送装置 ID
                    + ", X.A_XFERUA_NO"             // 情報転送装置 UA
                    + ", X.A_CENTER_DIV_ID"         // センタ接続装置 ID
                    + " FROM"
                    + " E_SOTI S"                   // 監視装置
                    + ", E_XFER X"                  // 情報転送装置
                    + " WHERE"
                    + " S.A_SOTI_ID = ?"            // 監視装置 ID が合致
                    + " AND"
                    + " S.A_GENYOU_FLG = ?"         // 現用フラグ 「現用」
                    + " AND"
                    + " S.A_SERIAL_CH_NO IS NOT NULL" // シリアルチャネル番号が NULL 以外
                    + " AND"
                    // 情報転送装置と監視装置を結合
                    + " X.A_XFER_ID = S.A_XFER_ID"
                    + " AND"
                    + " X.A_GENYOU_FLG = ?";        // 現用フラグ 「現用」

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public CenterConnectEquipIdGetDAO(String userId) {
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

        CenterConnectEquipIdGetBO paramBO = (CenterConnectEquipIdGetBO) bo;

        ps.setString(1, paramBO.getSotiId());
        ps.setInt(2, paramBO.getGenyouFlg());
        ps.setInt(3, paramBO.getGenyouFlg());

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
            ResultSetWrap wrap = new ResultSetWrap(rs);
            CenterConnectEquipIdGetBO record = new CenterConnectEquipIdGetBO();
            record.setSerialChNo(wrap.getIntNull("A_SERIAL_CH_NO"));
            record.setXferId(rs.getString("A_XFER_ID"));
            record.setXferuaNo(rs.getInt("A_XFERUA_NO"));
            record.setCenterDivId(rs.getString("A_CENTER_DIV_ID"));
            lst.add(record);
        }
        return lst;
    }
}

/*
 * $Log: CenterConnectEquipIdGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

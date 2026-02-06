package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.mureimreconnect.mureimreconnect;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.message.eis.items.common.CenterDivId;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.MureTushinCdConstants;
import jp.co.ntt_f.ops.common.constants.ReTushinCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.mediation.common.constants.FunctionConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] MUREの接続を、情報転送装置状態管理Eに反映します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 */
final class MUREConnectReflectDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MUREConnectReflectDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "MURE接続状態反映クラス";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createUpdHint("", "MUREConnectReflectDAO");

    /**
     * 更新用のSQL文です。
     */
    private StringBuffer updateSQL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MUREConnectReflectDAO() {
        super(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public MUREConnectReflectDAO(String newUserId) {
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

        // 現用フラグの定数です。
        final int genyou = GenyouFlgConstants.FLAG_ON;  // "現用データ"
        // MURE通信状態判定CDの定数です。
        final int mureMureConnect = MureTushinCdConstants.MURE_CONNECT;  // "MURE接続"
        // RE通信状態判定CDの定数です。
        final int reMureConnect = ReTushinCdConstants.MURE_CONNECT;      // "MURE接続"
        // 機能IDの定数です。
        final String functionId = FunctionConstants.MURE_CONNECT_ID;  // "MURE/IMRE接続機能"

        updateSQL = new StringBuffer();
        updateSQL.append("UPDATE ").append(HINT).append(" E_XFER_POS");
        updateSQL.append(  " SET A_MURE_TUSHIN_CD = ").append(mureMureConnect);  // MURE通信状態判定CD
        updateSQL.append(     ", A_RE_TUSHIN_CD   = ").append(reMureConnect);    // RE通信状態判定CD
        updateSQL.append(     ", A_REC_TIMESTAMP  = SYSDATE");                   // レコード更新日時
        updateSQL.append(     ", A_REC_UPDATE_ID  = '").append(functionId).append("'");  // レコード更新者
        updateSQL.append(" WHERE A_XFER_ID IN");
        updateSQL.append(      " ( SELECT A_XFER_ID FROM E_XFER");
        updateSQL.append(         " WHERE A_CENTER_DIV_ID = ?");      // 1 センタ接続装置ID
        updateSQL.append(           " AND A_GENYOU_FLG    = ").append(genyou);
        updateSQL.append(      " )");


        return updateSQL.toString();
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
    protected PreparedStatement setParameter(
            PreparedStatement ps,
            IBusinessObject bo
    ) throws SQLException {

        // 受け取るのはセンタ接続装置IDです。
        CenterDivId param = (CenterDivId)bo;
        PreparedStatementWrap psWrap = new PreparedStatementWrap(ps);

        psWrap.setString(1, param.getValue());

        return ps;
    }

}

/*
 * $Log: MUREConnectReflectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

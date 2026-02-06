package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.mediationnodetrbl.mediationnodetrbl;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.PathFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.mediation.common.constants.FunctionConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] MUREの切断を、センタ接続装置・通信サーバ管理Eに反映します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <P>[履 歴] 2006/06/20 CWK2-0187 PT2 対応により追加。
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 津崎 真一
 */
public class MUREDiscnctCentTusinUpdDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MUREDiscnctCentTusinUpdDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "MURE切断状態センタ接続装置・通信サーバ管理E反映クラス";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createUpdHint("", "MUREDiscnctCentTusinUpdDAO");

    /**
     * 更新用のSQL文です。
     */
    private StringBuffer updateSQL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MUREDiscnctCentTusinUpdDAO() {
        super(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public MUREDiscnctCentTusinUpdDAO(String newUserId) {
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

        // 機能IDの定数です。
        final String functionId = FunctionConstants.TRBL_SUPPORT_ID;  // "通信サーバ障害対応機能"
        // パス状態フラグの定数です。
        final int connectFlg = PathFlgConstants.CONNECT;              //　"接続中"
        // パス状態フラグの定数です。
        final int disconnectFlg = PathFlgConstants.DISCONNECT;              //　"切断中"

        updateSQL = new StringBuffer();
        updateSQL.append("UPDATE ").append(HINT).append(" E_CENT_TUSIN");
        updateSQL.append("   SET A_PATH_FLG = ").append(disconnectFlg);          // パス状態フラグ
        updateSQL.append("     , A_REC_TIMESTAMP  = SYSDATE");                   // レコード更新日時
        updateSQL.append("     , A_REC_UPDATE_ID  = '").append(functionId).append("'");  // レコード更新者
        updateSQL.append(" WHERE A_IP_ADDRESS = ?");      // 1 通信サーバのIPアドレス
        updateSQL.append("   AND A_PATH_FLG   = ").append(connectFlg);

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

        MediationServerSwitchBO updateBO = (MediationServerSwitchBO)bo;
        PreparedStatementWrap psWrap = new PreparedStatementWrap(ps);

        psWrap.setString(1, updateBO.getFromIpAddress());     // 通信サーバのIPアドレス

        return ps;
    }
}

/*
 * $Log: MUREDiscnctCentTusinUpdDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.xferpos;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.MureTushinCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ReTushinCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] パラメータで指定された情報にしたがい、情報転送装置状態管理Eを更新します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 */
public final class XferPosUpdateDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: XferPosUpdateDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "情報転送装置状態更新クラス";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createUpdHint("", "XferPosUpdateDAO");

    /**
     * 更新用のSQL文です。
     */
    private StringBuffer updateSQL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public XferPosUpdateDAO() {
        super(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public XferPosUpdateDAO(String newUserId) {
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
        final int mureDisconnect = MureTushinCdConstants.DISCONNECT;  // "未接続"
        final int mureRegulation = MureTushinCdConstants.REGULATION;  // "規制中"
        // RE通信状態判定CDの定数です。
        final int reDisconnect = ReTushinCdConstants.DISCONNECT;      // "未接続"
        final int reRequestWait = ReTushinCdConstants.WAIT_FOR_REQUEST;   // "要求待ち"

        // パラメータBOから情報転送装置UAを取得します。
        int xferuaNo = ((XferPosUpdateInfoBO)bo).getXferuaNo();
        // パラメータBOからRE通信状態判定CDを取得します。
        int reTushinCd = ((XferPosUpdateInfoBO)bo).getReTushinCd();
        // パラメータBOからMURE通信状態条件を取得します。
        int mureCondition = ((XferPosUpdateInfoBO)bo).getMureTushinCondition();

        updateSQL = new StringBuffer();
        updateSQL.append("UPDATE ").append(HINT).append(" E_XFER_POS");
        updateSQL.append(" SET A_MURE_TUSHIN_CD = ?,");         // 1  MURE通信状態判定CD
        if (reTushinCd != NullValueConstants.INT_NULL) {
            updateSQL.append("    A_RE_TUSHIN_CD   = ?,");      // (2)RE通信状態判定CD
        }
        updateSQL.append("    A_REC_TIMESTAMP  = SYSDATE,");    // 3  レコード更新日時
        updateSQL.append("    A_REC_UPDATE_ID  = ?");           // 4  レコード更新者
        updateSQL.append(" WHERE A_XFER_ID IN");
        updateSQL.append("    ( SELECT A_XFER_ID FROM E_XFER");
        updateSQL.append("      WHERE A_CENTER_DIV_ID = ?");    // 5  センタ接続装置ID

        // 情報転送装置UAが指定されている場合、条件に加えます。
        if (xferuaNo != NullValueConstants.INT_NULL) {
            updateSQL.append("      AND A_XFERUA_NO     = ?");  // (6) 情報転送装置UA
        }
        updateSQL.append("      AND A_GENYOU_FLG    = ").append(genyou);
        updateSQL.append("      )");

        if (mureCondition == mureRegulation) {
            // MURE通信状態条件が『規制』で設定されている場合
            updateSQL.append(" AND A_MURE_TUSHIN_CD = ").append(mureRegulation);
            updateSQL.append(" AND A_RE_TUSHIN_CD   = ").append(reRequestWait);
        } else if (mureCondition != NullValueConstants.INT_NULL) {
            // MURE通信状態条件が『規制』以外で設定されている場合
            updateSQL.append(" AND A_MURE_TUSHIN_CD = ").append(mureCondition);
        } else {
            // MURE通信状態条件が設定されていない場合
            updateSQL.append(" AND A_MURE_TUSHIN_CD != ").append(mureDisconnect);
            updateSQL.append(" AND A_RE_TUSHIN_CD   != ").append(reDisconnect);
         }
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

        int i = 0;

        // 受け取るのは情報転送装置状態更新情報です。
        XferPosUpdateInfoBO param = (XferPosUpdateInfoBO)bo;
        PreparedStatementWrap psWrap = new PreparedStatementWrap(ps);

        psWrap.setIntNull(++i, param.getMureTushinCd());           // 1 MURE通信状態判定CD
        if (param.getReTushinCd() != NullValueConstants.INT_NULL) {
            psWrap.setIntNull(++i, param.getReTushinCd());         // 2 RE通信状態判定CD
        }
        psWrap.setString(++i, param.getFunctionId());              // 3 レコード更新者(=機能ID)
        psWrap.setString(++i, param.getCenterDivId());             // 4 センタ接続装置ID

        // 情報転送装置UAが指定されている場合、パラメータに追加します。
        int xferuaNo = ((XferPosUpdateInfoBO)bo).getXferuaNo();
        if (xferuaNo != NullValueConstants.INT_NULL) {
            psWrap.setIntNull(++i, param.getXferuaNo());           // (5) 情報転送装置UA
        }


        return ps;
    }

}

/*
 * $Log: XferPosUpdateDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

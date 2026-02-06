package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.regintmeasinfo;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeisokuErrCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 定間隔計測値異常更新永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/3/1 CWK2-0117 SI3 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 長野 初美
 * @author 2006/3/1 藤本 薫 CWK2-0117 SI3 SQL改善
 */
final class RegIntMeasValTrblUpdDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasValTrblUpdDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * SELECT のヒント句です。
     */
    // CWK2-0117 SI3 修正開始
    // private static final String HINT_LOCK = DBUtil.createSelHint("",
    //                "RegIntMeasValTrblUpdDAO");
    private static final String HINT_LOCK = DBUtil.createSelHint
        ("INDEX(T E_TEIKAN_N3) USE_NL(T S)", "RegIntMeasValTrblUpdDAO");
    // CWK2-0117 SI3 修正終了

    /**
     * UPDATE のヒント句です。
     */
    private static final String HINT = DBUtil.createUpdHint("",
                    "RegIntMeasValTrblUpdDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(RegIntMeasValTrblUpdDAO.class);

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "定間隔計測値異常更新";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザ ID
     */
    public RegIntMeasValTrblUpdDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行するテーブルロック用の SQL を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行する SQL
     */
    protected String createLockSql(IBusinessObject bo) {

        StringBuffer sql = new StringBuffer();
        sql.append("SELECT ");
        sql.append(HINT_LOCK);
        sql.append(" T.A_TEIKAN_ID");
        sql.append("  FROM");
        sql.append(" E_TEIKAN T");                      // 定間隔計測値
        sql.append(createWhereSql(bo));
        sql.append(" FOR UPDATE NOWAIT");

        return sql.toString();
    }

    /**
     * <p>[概 要] テーブルロック用の SQL のパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setLockParameter
                    (PreparedStatement ps, IBusinessObject bo) throws SQLException {

        setConditionParameter(ps, bo, 1);

        return ps;
    }

    /**
     * <p>[概 要] 実行する SQL を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行する SQL
     */
    protected String createSql(IBusinessObject bo) {

        StringBuffer sql = new StringBuffer();
        sql.append("UPDATE ");
        sql.append(HINT);
        sql.append(" E_TEIKAN T");                      // 定間隔計測値
        sql.append(" SET");
        sql.append(" T.A_KEISOKU_ERR_CD = ?");          // 計測値エラーコード「通信異常」
        sql.append(", T.A_REC_UPDATE_ID = ?");          // レコード更新者を設定
        sql.append(", T.A_REC_TIMESTAMP = SYSDATE");    // レコード更新日時を設定
        sql.append(createWhereSql(bo));

        return sql.toString();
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

        RegIntMeasValTrblUpdBO paramBO = (RegIntMeasValTrblUpdBO) bo;

        int paramNum = 1;

        ps.setInt(paramNum++, paramBO.getKeisokuErrCd());
        ps.setString(paramNum++, paramBO.getRecUpdateId());
        setConditionParameter(ps, bo, paramNum);

        return ps;
    }

    /**
     * <p>[概 要] WHERE 句の SQL を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行する SQL
     */
    protected String createWhereSql(IBusinessObject bo) {

        // 情報転送装置数を取得
        int regCnt = ((RegIntMeasValTrblUpdBO)bo).getXferId().size();

        StringBuffer sql = new StringBuffer();
        sql.append(" WHERE");
        sql.append(" T.A_SOTI_ID IN ");
        sql.append(" (");
        // CWK2-0117 SI3 修正行
        // sql.append(" SELECT");
        sql.append(" SELECT /*+ INDEX(S E_SOTI_N14) */");
        sql.append(" S.A_SOTI_ID");
        sql.append(" FROM");
        sql.append(" E_SOTI S");                        // 監視装置
        sql.append(" WHERE");
        for (int i = 1; i <= regCnt; i++) {
            sql.append(" S.A_XFER_ID = ?");             // 情報転送装置 ID が一致
            sql.append(" AND");
            sql.append(" S.A_GENYOU_FLG = ");           // 現用フラグ 「現用」
            sql.append(GenyouFlgConstants.FLAG_ON);
            if (i < regCnt) {
                sql.append(" OR");
            }
        }
        sql.append(" )");
        sql.append(" AND T.A_KEISOKU_ERR_CD IN (");
        sql.append(KeisokuErrCdConstants.NORMAL);        // 計測値エラーCDが"1"（正常）
        sql.append(", ");
        sql.append(KeisokuErrCdConstants.INITIAL_VALUE); // 計測値エラーCDが"0"（未取得）
        sql.append(")");

        return sql.toString();
    }

   /**
     * <p>[概 要] SQLのWHERE句のパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps PreparedStatementオブジェクト
     * @param bo ビジネスオブジェクト
     * @param paramNum パラメータのインデックス
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void setConditionParameter(PreparedStatement ps, IBusinessObject bo,
                                               int paramNum) throws SQLException {

        RegIntMeasValTrblUpdBO paramBO = (RegIntMeasValTrblUpdBO) bo;

        // 情報転送装置数を取得
        int regCnt = paramBO.getXferId().size();

        String xferId;
        for (int i = 0; i < regCnt; i++) {
            xferId = (String) paramBO.getXferId().get(i);
            ps.setString(paramNum++, xferId);
        }
    }
}

/*
 * $Log: RegIntMeasValTrblUpdDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

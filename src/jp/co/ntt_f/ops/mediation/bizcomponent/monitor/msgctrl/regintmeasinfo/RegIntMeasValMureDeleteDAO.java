package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.regintmeasinfo;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.KeisokuErrCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractDeleteDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 定間隔計測値ＭＵＲＥ削除永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/12/27 CWK2-0413PT 対応。
 *            2006/7/21 CWK2-0026 PT3 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 長野 初美
 * @author 2006/7/21 野崎 啓史 CWK2-0026 PT3 故障対応
 */
final class RegIntMeasValMureDeleteDAO extends AbstractDeleteDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasValMureDeleteDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createDelHint
            // CWK2-0026PT3 修正開始
            // ("INDEX(T E_TEIKAN_N1)", "RegIntMeasValMureDeleteDAO");
            ("", "RegIntMeasValMureDeleteDAO");
            // CWK2-0026PT3 修正終了

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(RegIntMeasValMureDeleteDAO.class);

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "定間隔計測値 MURE 削除";

    /**
     * SQL です。
     */
    private static final String SQL = "DELETE "
                    + HINT
                    + " FROM"
                    + " E_TEIKAN T"               // 定間隔計測値
                    + " WHERE"
                    // CWK2-0026PT3 削除開始
                    // + " ("
                    // + " T.A_KEISOKU_ERR_CD NOT IN(?, ?)"   // 計測値エラーコード
                    // + " )"
                    // + " AND"
                    // CWK2-0026PT3 削除終了
                    // 定間隔計測管理 ID が一致
                    + " T.A_TEIKAN_KID IN "
                    + " ("
                    + " SELECT"
                    // CWK2-0026PT3 修正開始
                    // + " /*+ USE_NL(X R) INDEX(X E_XFER_N1) INDEX(R E_REQUEST_N2) */"
                    + " /*+ ORDERED USE_NL(R) INDEX(X E_XFER_N4) INDEX(R E_REQUEST_N2) */"
                    // CWK2-0026PT3 修正終了
                    + " DISTINCT R.A_TEIKAN_KID"
                    + " FROM"
                    + " E_XFER X"                  // 情報転送装置
                    + ", E_REQUEST R"              // 要求管理
                    + " WHERE"
                    + " X.A_CENTER_DIV_ID = ?"     // センタ接続装置 ID が一致
                    + " AND"
                    + " X.A_GENYOU_FLG = ?"        // 現用フラグ 「現用」
                    + " AND"
                    // 要求管理と情報転送装置を結合
                    + " R.A_XFER_ID = X.A_XFER_ID"
                    + " AND"
                    + " R.A_YOUKYU_SBT = ?"        // 要求種別 CD 「定間隔計測」
                    // CWK2-0026PT3 追加開始
                    + " )"
                    + " AND"
                    + " ("
                    + " T.A_KEISOKU_ERR_CD = ?"
                    + " OR"
                    + " T.A_KEISOKU_ERR_CD = ?"
                    + " OR"
                    + " T.A_KEISOKU_ERR_CD = ?"
                    + " OR"
                    + " T.A_KEISOKU_ERR_CD = ?"
                    + " OR"
                    + " T.A_KEISOKU_ERR_CD = ?"
                    // CWK2-0026PT3 追加終了
                    + " )";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザ ID
     */
    public RegIntMeasValMureDeleteDAO(String userId) {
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

        RegIntMeasValMureDeleteBO paramBO = (RegIntMeasValMureDeleteBO) bo;

        int index = 1;
        // CWK2-0026PT3 削除開始
        // ps.setInt(index++, KeisokuErrCdConstants.COMMUNICATION_TROUBLE);
        // ps.setInt(index++, KeisokuErrCdConstants.NO_MEASUREMENT_TERMINAL);
        // CWK2-0026PT3 削除終了
        ps.setString(index++, paramBO.getCenterDivId());
        ps.setInt(index++, paramBO.getGenyouFlg());
        ps.setInt(index++, paramBO.getYoukyuSbt());
        // CWK2-0026PT3 追加開始
        ps.setInt(index++, KeisokuErrCdConstants.INITIAL_VALUE);
        ps.setInt(index++, KeisokuErrCdConstants.NORMAL);
        ps.setInt(index++, KeisokuErrCdConstants.MEASUREMENT_BAD);
        ps.setInt(index++, KeisokuErrCdConstants.MEASUREMENT_VALUE_TROUBLE);
        ps.setInt(index++, KeisokuErrCdConstants.REGULATION_DURING);
        // CWK2-0026PT3 追加終了

        return ps;
    }
}

/*
 * $Log: RegIntMeasValMureDeleteDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

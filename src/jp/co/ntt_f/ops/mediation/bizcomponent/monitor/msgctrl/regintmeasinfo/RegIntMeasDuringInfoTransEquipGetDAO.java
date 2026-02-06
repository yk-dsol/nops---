package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.regintmeasinfo;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 定間隔計測中情報転送装置情報取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/12/27 CWK2-0412PT 対応。
 *            2006/4/18 CWK2-0023 SP 対応。
 *            2006/7/17 CWK2-0147 PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 長野 初美
 * @author 2006/4/18 野崎 啓史 CWK2-0023 SP 機能改善
 * @author 2006/7/17 野崎 啓史 CWK2-0147 PT2 故障対応
 */
final class RegIntMeasDuringInfoTransEquipGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasDuringInfoTransEquipGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint
            ("USE_NL(X R) INDEX(X E_XFER_N1) INDEX(R E_REQUEST_N2)", "RegIntMeasDuringInfoTransEquipGetDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(RegIntMeasDuringInfoTransEquipGetDAO.class);

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "定間隔計測中情報転送装置情報取得";

    /**
     * SQL です。
     */
    private static final String SQL = "SELECT "
                    + HINT
                    + " DISTINCT"
                    + " X.A_XFER_ID"                // 情報転送装置 ID
                    + ", R.A_YOUKYU_ID"             // 要求 ID
                    + ", X.A_XFERUA_NO"             // 情報転送装置 UA
                    + " FROM"
                    + " E_XFER X"                   // 情報転送装置
                    + ", E_REQUEST R"               // 要求管理
                    + " WHERE"
                    + " X.A_CENTER_DIV_ID = ?"      // センタ接続装置 ID が合致
                    + " AND"
                    + " X.A_GENYOU_FLG = ?"         // 現用フラグ 「現用」
                    + " AND"
                    // 要求管理と情報転送装置を結合
                    + " R.A_XFER_ID = X.A_XFER_ID"
                    + " AND"
                    + " R.A_YOUKYU_SBT = ?"         // 要求種別 CD 「定間隔計測」
                    // CWK2-0023 SP 追加開始
                    + " AND"
                    + " R.A_TEIKAN_KID IS NOT NULL"
                    // CWK2-0023 SP 追加終了
                    // CWK2-0147PT2 修正開始
                    // // 情報転送装置ＩＤでソート
                    // + " ORDER BY R.A_YOUKYU_ID, X.A_XFERUA_NO";
                    + " ORDER BY X.A_XFER_ID, R.A_YOUKYU_ID";
                    // CWK2-0147PT2 修正終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザ ID
     */
    public RegIntMeasDuringInfoTransEquipGetDAO(String userId) {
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

        RegIntMeasDuringInfoTransEquipGetBO paramBO = (RegIntMeasDuringInfoTransEquipGetBO) bo;

        ps.setString(1, paramBO.getCenterDivId());
        ps.setInt(2, paramBO.getGenyouFlg());
        ps.setInt(3, paramBO.getYoukyuSbt());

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
        while (rs.next()) {
            RegIntMeasDuringInfoTransEquipGetBO record = new RegIntMeasDuringInfoTransEquipGetBO();
            record.setYoukyuId(rs.getLong("A_YOUKYU_ID"));
            record.setXferId(rs.getString("A_XFER_ID"));
            record.setXferuaNo(rs.getInt("A_XFERUA_NO"));
            lst.add(record);
        }
        return lst;
    }
}

/*
 * $Log: RegIntMeasDuringInfoTransEquipGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

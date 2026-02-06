package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.regintmeasinfo;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 定間隔計測要求取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/12/01 CWK2-0220PT 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 長野 初美
 */
final class RegIntMeasReqGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasReqGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("USE_NL(X R)", "RegIntMeasReqGetDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(RegIntMeasReqGetDAO.class);

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "定間隔計測要求取得";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザ ID
     */
    public RegIntMeasReqGetDAO(String userId) {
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

        // 情報転送装置数を取得
        int reqCnt = ((RegIntMeasReqGetBO)bo).getXferId().size();

        // 要求 ID を取得
        long youkyuId = ((RegIntMeasReqGetBO)bo).getYoukyuId();

        // SQL の作成
        StringBuffer sql = new StringBuffer();
        sql.append("SELECT ");
        sql.append(HINT);
        sql.append(" DISTINCT");
        sql.append(" X.A_XFER_ID");                   // 情報転送装置ID
        sql.append(", X.A_XFERUA_NO");                // 情報転送装置UA
        sql.append(", R.A_YOUKYU_ID");                // 要求 ID
        sql.append(" FROM");
        sql.append(" E_XFER X");                    // 情報転送装置
        sql.append(", E_REQUEST R");                // 要求管理
        sql.append(" WHERE");
        sql.append(" R.A_XFER_ID IN ( ?");          // 情報転送装置 ID
        for (int i = 2; i <= reqCnt; i++) {
            sql.append(" , ?");
        }
        sql.append(" )");
        sql.append(" AND");
        sql.append(" R.A_YOUKYU_SBT = ?");          // 要求種別 CD 「定間隔計測」
        sql.append(" AND");
        sql.append(" R.A_YOUKYU_ID");               // 要求 ID 「設定値あり」
        if (youkyuId == NullValueConstants.LONG_NULL) {
            sql.append(" IS NOT NULL");
        } else {
            sql.append(" <> ?");
        }
        sql.append(" AND");
        sql.append(" X.A_GENYOU_FLG = ?");           // 現用フラグ 「現用」
        sql.append(" AND");
        // 要求管理と情報転送装置を結合
        sql.append(" R.A_XFER_ID = X.A_XFER_ID");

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

        RegIntMeasReqGetBO paramBO = (RegIntMeasReqGetBO) bo;

        // パラメータを設定
        String xferId;
        int paramNum = 1;
        for (int i = 0; i < paramBO.getXferId().size(); i++) {
            xferId = (String) paramBO.getXferId().get(i);
            ps.setString(paramNum++, xferId);
        }
        ps.setInt(paramNum++, paramBO.getYoukyuSbt());

        // 要求 ID を取得
        long youkyuId = paramBO.getYoukyuId();
        if (youkyuId != NullValueConstants.LONG_NULL) {
            ps.setLong(paramNum++, youkyuId);
        }

        ps.setInt(paramNum++, paramBO.getGenyouFlg());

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
            RegIntMeasReqGetBO record = new RegIntMeasReqGetBO();
            record.setResultXferId(rs.getString("A_XFER_ID"));
            record.setXferuaNo(rs.getInt("A_XFERUA_NO"));
            record.setYoukyuId(rs.getLong("A_YOUKYU_ID"));

            lst.add(record);
        }
        return lst;
    }
}


/*
 * $Log: RegIntMeasReqGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

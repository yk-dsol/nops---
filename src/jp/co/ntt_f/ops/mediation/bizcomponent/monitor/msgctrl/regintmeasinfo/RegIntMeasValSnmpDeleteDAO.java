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
 * <p>[概 要] 定間隔計測値ＳＮＭＰ削除永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/3/30 CWK2-0183 SI3 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 長野 初美
 * @author 2006/3/30 野崎 啓史 CWK2-0183 SI3 SQL改善
 */
final class RegIntMeasValSnmpDeleteDAO extends AbstractDeleteDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasValSnmpDeleteDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヒント句です。
     */
    // CWK2-0183 SI3 修正開始
//    private static final String HINT = DBUtil.createDelHint("",
//                    "RegIntMeasValSnmpDeleteDAO");
    private static final String HINT = DBUtil.createDelHint("USE_NL(T R) INDEX(T E_TEIKAN_N1)",
                    "RegIntMeasValSnmpDeleteDAO");
    // CWK2-0183 SI3 修正終了

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(RegIntMeasValSnmpDeleteDAO.class);

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "定間隔計測値 SNMP 削除";


    /**
     * SQL です。
     */
    private static final String SQL = "DELETE "
                    + HINT
                    + " FROM"
                    + " E_TEIKAN T"               // 定間隔計測値
                    + " WHERE"
                    + " ("
                    + " T.A_KEISOKU_ERR_CD NOT IN(?, ?)"  // 計測値エラーコード
                    + " )"
                    + " AND"
                    // 定間隔計測管理 ID が一致
                    + " T.A_TEIKAN_KID IN "
                    + " ("
                    + " SELECT"
                    // CWK2-0183 SI3 追加開始
                    + " /*+ INDEX(R E_REQUEST_N6) */"
                    // CWK2-0183 SI3 追加終了
                    + " R.A_TEIKAN_KID"
                    + " FROM"
                    + " E_REQUEST R"              // 要求管理
                    + " WHERE"
                    + " R.A_SOTI_ID = ?"          // 監視装置 ID が一致
                    + " AND"
                    + " R.A_YOUKYU_SBT = ?"       // 要求種別 CD 「定間隔計測」
                    + " )";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザ ID
     */
    public RegIntMeasValSnmpDeleteDAO(String userId) {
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

        RegIntMeasValSnmpDeleteBO paramBO = (RegIntMeasValSnmpDeleteBO) bo;

        int index = 1;
        ps.setInt(index++, KeisokuErrCdConstants.COMMUNICATION_TROUBLE);
        ps.setInt(index++, KeisokuErrCdConstants.NO_MEASUREMENT_TERMINAL);
        ps.setString(index++, paramBO.getSotiId());
        ps.setInt(index++, paramBO.getYoukyuSbt());

        return ps;
    }
}

/*
 * $Log: RegIntMeasValSnmpDeleteDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

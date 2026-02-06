package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.opestatinfoget;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 運転状態通信異常時登録クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 */
class OpeStatCommTrblTimeEntryDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatCommTrblTimeEntryDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "運転状態通信異常時登録";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "OpeStatCommTrblTimeEntryDAO");

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(OpeStatCommTrblTimeEntryDAO.class);

    /**
     * SQL(INSERT句)です。
     */
    private static final String SQL_INSERT = "INSERT "
                    + HINT
                    + " INTO E_OPE"
                    + " ("
                    + " A_UNTN_ID"
                    + ", A_TIME"
                    + ", A_SOT_NM1"
                    + ", A_SOT_NM2"
                    + ", A_OPE_SOKU_MDT"
                    + ", A_BILL_ID"
                    + ", A_BILL_NM"
                    + ", A_RE_UA_NO"
                    + ", A_KEKKA"
                    + ", A_ERROR_CD"
                    + ", A_SHORI_NO"
                    + ", A_KIZOKU_FLG"
                    + ", A_UNTNG_ID"
                    + ", A_SOTI_ID"
                    + ", A_REC_TIMESTAMP"
                    + ", A_REC_UPDATE_ID"
                    + ")";

    /**
     * SQL(VALUES句)です。
     */
    private static final String SQL_VAL = " SELECT"
                    + " A_UNTN_ID_SEQ.NEXTVAL"
                    + ", SYSDATE"
                    + ", SOTI.A_SOT_NM1"
                    + ", SOTI.A_SOT_NM2"
                    + ", SYSDATE"
                    + ", SOTI.A_BILL_ID"
                    + ", BILL.A_BILL_NM"
                    + ", ?"
                    + ", ?"
                    + ", ?"
                    + ", UNTN.A_SHORI_NO"
                    + ", ?"
                    + ", UNTN.A_UNTNG_ID"
                    + ", SOTI.A_SOTI_ID"
                    + ", SYSDATE"
                    + ", ?";

    /**
     * SQL(MURE通信異常通知電文用WHERE句)です。
     * センタ接続装置ＩＤに設定がある場合に実行されます。
     */
    private static final String SQL_WHERE_MURE_CENTER = " FROM"
                    + " E_XFER XFER, E_SOTI SOTI, E_KIKIBILL BILL, E_UNTENGROUP UNTN"
                    + " WHERE"
                    + " XFER.A_CENTER_DIV_ID = ?"
                    + " AND XFER.A_GENYOU_FLG = ?"
                    + " AND SOTI.A_XFER_ID = XFER.A_XFER_ID"
                    + " AND SOTI.A_GENYOU_FLG = ?"
                    + " AND BILL.A_BILL_ID = SOTI.A_BILL_ID"
                    + " AND BILL.A_GENYOU_FLG = ?"
                    + " AND UNTN.A_SOTI_ID = SOTI.A_SOTI_ID";

    /**
     * SQL(MURE通信異常通知電文用WHERE句)です。
     * 情報転送装置ＩＤに設定がある場合に実行されます。
     */
    private static final String SQL_WHERE_MURE_XFER = " FROM"
                    + " E_XFER XFER, E_SOTI SOTI, E_KIKIBILL BILL, E_UNTENGROUP UNTN"
                    + " WHERE"
                    + " XFER.A_XFER_ID = ?"
                    + " AND XFER.A_GENYOU_FLG = ?"
                    + " AND SOTI.A_XFER_ID = XFER.A_XFER_ID"
                    + " AND SOTI.A_GENYOU_FLG = ?"
                    + " AND BILL.A_BILL_ID = SOTI.A_BILL_ID"
                    + " AND BILL.A_GENYOU_FLG = ?"
                    + " AND UNTN.A_SOTI_ID = SOTI.A_SOTI_ID";

    /**
     * SQL(MURE通信異常通知電文用WHERE句)です。
     * 情報転送装置ユニットＩＤに設定がある場合に実行されます。
     */
    private static final String SQL_WHERE_MURE_UNIT = " FROM"
                    + " E_SOTI SOTI, E_KIKIBILL BILL, E_UNTENGROUP UNTN"
                    + " WHERE"
                    + " SOTI.A_XFERUNIT_ID = ?"
                    + " AND SOTI.A_GENYOU_FLG = ?"
                    + " AND BILL.A_BILL_ID = SOTI.A_BILL_ID"
                    + " AND BILL.A_GENYOU_FLG = ?"
                    + " AND UNTN.A_SOTI_ID = SOTI.A_SOTI_ID";

    /**
     * SQL(MURE通信異常通知電文用WHERE句)です。
     * 監視装置ＩＤに設定がある場合に実行されます。
     */
    private static final String SQL_WHERE_MURE_SOTI = " FROM"
                    + " E_SOTI SOTI, E_KIKIBILL BILL, E_UNTENGROUP UNTN"
                    + " WHERE"
                    + " SOTI.A_SOTI_ID = ?"
                    + " AND SOTI.A_GENYOU_FLG = ?"
                    + " AND BILL.A_BILL_ID = SOTI.A_BILL_ID"
                    + " AND BILL.A_GENYOU_FLG = ?"
                    + " AND UNTN.A_SOTI_ID = SOTI.A_SOTI_ID";

    /**
     * SQL(SNMP通信異常通知電文用WHERE句)です。
     */
    private static final String SQL_WHERE_SNMP = " FROM"
                    + " E_SOTI SOTI, E_KIKIBILL BILL, E_UNTENGROUP UNTN"
                    + " WHERE"
                    + " SOTI.A_SOTI_ID = ?"
                    + " AND SOTI.A_GENYOU_FLG = ?"
                    + " AND BILL.A_BILL_ID (+) = SOTI.A_BILL_ID"
                    + " AND BILL.A_GENYOU_FLG (+) = ?"
                    + " AND UNTN.A_SOTI_ID = SOTI.A_SOTI_ID";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public OpeStatCommTrblTimeEntryDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        OpeStatCommTrblTimeEntryBO paramBo = (OpeStatCommTrblTimeEntryBO) bo;
        String sql = null;

        // ＳＮＭＰ通信異常通知の場合
        if (paramBo.getSnmpFlg()) {
            sql = SQL_INSERT + SQL_VAL + SQL_WHERE_SNMP;

        // ＭＵＲＥ通信異常通知の場合（センタ接続装置IDに設定がある場合）
        } else if (paramBo.getCenterDivId() != null) {
            sql = SQL_INSERT + SQL_VAL + SQL_WHERE_MURE_CENTER;

        // ＭＵＲＥ通信異常通知の場合（情報転送装置IDに設定がある場合）
        } else if (paramBo.getXferId() != null) {
            sql = SQL_INSERT + SQL_VAL + SQL_WHERE_MURE_XFER;

        // ＭＵＲＥ通信異常通知の場合（情報転送装置ユニットIDに設定がある場合）
        } else if (paramBo.getXferunitId() != null) {
            sql = SQL_INSERT + SQL_VAL + SQL_WHERE_MURE_UNIT;

        // ＭＵＲＥ通信異常通知の場合（監視装置IDに設定がある場合）
        } else if (paramBo.getSotiId() != null) {
            sql = SQL_INSERT + SQL_VAL + SQL_WHERE_MURE_SOTI;
        }

        return sql;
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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo)
                    throws SQLException {
        OpeStatCommTrblTimeEntryBO paramBo = (OpeStatCommTrblTimeEntryBO) bo;
        PreparedStatementWrap wrap = new PreparedStatementWrap(ps);
        int index = 0;
        // 登録部分
        ps.setInt(++index, paramBo.getReUaNo());
        ps.setString(++index, paramBo.getKekka());
        ps.setString(++index, paramBo.getErrorCd());
        wrap.setIntNull(++index, paramBo.getKizokuFlg());
        ps.setString(++index, paramBo.getRecUpdateId());

        // 検索条件設定
        // ＳＮＭＰ通信異常通知の場合
        if (paramBo.getSnmpFlg()) {
            ps.setString(++index, paramBo.getSotiId());
            ps.setInt(++index, paramBo.getGenyouFlg());
            ps.setInt(++index, paramBo.getGenyouFlg());

        // ＭＵＲＥ通信異常通知の場合（センタ接続装置IDに設定がある場合）
        } else if (paramBo.getCenterDivId() != null) {
            ps.setString(++index, paramBo.getCenterDivId());
            ps.setInt(++index, paramBo.getGenyouFlg());
            ps.setInt(++index, paramBo.getGenyouFlg());
            ps.setInt(++index, paramBo.getGenyouFlg());

        // ＭＵＲＥ通信異常通知の場合（情報転送装置IDに設定がある場合）
        } else if (paramBo.getXferId() != null) {
            ps.setString(++index, paramBo.getXferId());
            ps.setInt(++index, paramBo.getGenyouFlg());
            ps.setInt(++index, paramBo.getGenyouFlg());
            ps.setInt(++index, paramBo.getGenyouFlg());

        // ＭＵＲＥ通信異常通知の場合（情報転送装置ユニットIDに設定がある場合）
        } else if (paramBo.getXferunitId() != null) {
            ps.setString(++index, paramBo.getXferunitId());
            ps.setInt(++index, paramBo.getGenyouFlg());
            ps.setInt(++index, paramBo.getGenyouFlg());

        // ＭＵＲＥ通信異常通知の場合（監視装置IDに設定がある場合）
        } else if (paramBo.getSotiId() != null) {
            ps.setString(++index, paramBo.getSotiId());
            ps.setInt(++index, paramBo.getGenyouFlg());
            ps.setInt(++index, paramBo.getGenyouFlg());
        }

        return ps;
    }
}
/*
 * $Log: OpeStatCommTrblTimeEntryDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
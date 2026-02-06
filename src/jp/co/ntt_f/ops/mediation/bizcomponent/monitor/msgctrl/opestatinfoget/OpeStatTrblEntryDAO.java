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
 * <p>[概 要] 運転状態異常時登録クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 */
final class OpeStatTrblEntryDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatTrblEntryDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "運転状態異常時登録";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "OpeStatTrblEntryDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(OpeStatTrblEntryDAO.class);

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * SQLです。
     */
    private static final String SQL = "INSERT "
                    + HINT
                    + " INTO E_OPE"
                    + " ("
                    + " A_UNTN_ID"
                    + ", A_SOTI_ID"
                    + ", A_TIME"
                    + ", A_SOT_NM1"
                    + ", A_SOT_NM2"
                    + ", A_OPE_SOKU_MDT"
                    + ", A_BILL_ID"
                    + ", A_BILL_NM"
                    + ", A_RE_UA_NO"
                    + ", A_KEKKA"
                    + ", A_ERROR_CD"
                    + ", A_SERIAL_CH_NO"
                    + ", A_SHORI_NO"
                    + ", A_TEXT_NO"
                    + ", A_KIZOKU_FLG"
                    + ", A_UNTNG_ID"
                    + ", A_REC_TIMESTAMP"
                    + ", A_REC_UPDATE_ID"
                    + ")"
                    + " SELECT"
                    + " ?"
                    + ", ?"
                    + ", SYSDATE"
                    + ", SOTI.A_SOT_NM1"
                    + ", SOTI.A_SOT_NM2"
                    + ", SYSDATE"
                    + ", SOTI.A_BILL_ID"
                    + ", BILL.A_BILL_NM"
                    + ", ?"
                    + ", ?"
                    + ", ?"
                    + ", SOTI.A_SERIAL_CH_NO"
                    + ", ?"
                    + ", ?"
                    + ", ?"
                    + ", ?"
                    + ", SYSDATE"
                    + ", ?"
                    + " FROM"
                    + " E_SOTI SOTI, E_KIKIBILL BILL"
                    + " WHERE"
                    + " SOTI.A_SOTI_ID = ?"
                    + " AND"
                    + " SOTI.A_GENYOU_FLG = ?"
                    + " AND"
                    + " BILL.A_BILL_ID = SOTI.A_BILL_ID"
                    + " AND"
                    + " BILL.A_GENYOU_FLG = ?";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public OpeStatTrblEntryDAO(String userId) {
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
        return SQL;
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
        OpeStatTrblEntryBO paramBo = (OpeStatTrblEntryBO) bo;
        PreparedStatementWrap wrap = new PreparedStatementWrap(ps);
        int index = 0;
        ps.setLong(++index, paramBo.getUntnId());
        ps.setString(++index, paramBo.getSotiId());
        ps.setInt(++index, paramBo.getReUaNo());
        ps.setString(++index, paramBo.getKekka());
        ps.setString(++index, paramBo.getErrorCd());
        ps.setString(++index, paramBo.getShoriNo());
        ps.setInt(++index, paramBo.getTextNo());
        wrap.setIntNull(++index, paramBo.getKizokuFlg());
        ps.setLong(++index, paramBo.getUntngId());
        ps.setString(++index, paramBo.getRecUpdateId());
        ps.setString(++index, paramBo.getSotiId());
        ps.setInt(++index, paramBo.getGenyouFlg());
        ps.setInt(++index, paramBo.getGenyouFlg());
        return ps;
    }
}
/*
 * $Log: OpeStatTrblEntryDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

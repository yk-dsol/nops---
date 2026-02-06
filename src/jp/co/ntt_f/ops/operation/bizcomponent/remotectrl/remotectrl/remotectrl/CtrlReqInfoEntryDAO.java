package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrl.remotectrl;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 制御依頼情報の登録永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 */
class CtrlReqInfoEntryDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CtrlReqInfoEntryDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "CtrlReqInfoEntryDAO");

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "制御依頼情報の登録";

    /**
     * シリアルチャネル番号のダミー値です。(NULLの場合に置き換えて登録します)
     */
    private static final int SERIAL_CH_NO_DUMMY = 0;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public CtrlReqInfoEntryDAO(String userId) {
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
        StringBuffer sb = new StringBuffer();

        CtrlReqInfoEntryBO paramBO = (CtrlReqInfoEntryBO) bo;

        sb.append("INSERT " + HINT + " INTO E_SEIGYO_REQ ");
        sb.append("(");
        sb.append("A_SEIGYO_GID"); // (NOT NULL)
        sb.append(", A_SEIGYO_MDT"); // (NOT NULL)
        sb.append(", A_CONTL_KBN"); // (NOT NULL)
        sb.append(", A_ENKSE_ID"); // (NOT NULL)
        sb.append(", A_MACS_SEIGYOS_ID"); //
        sb.append(", A_YOUKYUK_ID"); // (NOT NULL)
        sb.append(", A_WEB_SIKIBETU"); // (NOT NULL)
        sb.append(", A_SOTI_ID"); // (NOT NULL)
        sb.append(", A_RE_UA_NO"); // (NOT NULL)
        sb.append(", A_SERIAL_CH_NO"); // (NOT NULL)
        sb.append(", A_ZONE_NO");
        sb.append(", A_UNIT_NO");
        sb.append(", A_ONDO_SET");
        sb.append(", A_SHORI_NO");
        sb.append(", A_TEXT_NO");
        sb.append(", A_UKETUKE");
        sb.append(", A_IRAI_STS_CD"); // (NOT NULL)
        sb.append(", A_REC_TIMESTAMP"); // (NOT NULL)
        sb.append(", A_REC_UPDATE_ID"); // (NOT NULL)
        sb.append(") VALUES (");
        if (paramBO.getSeigyoGid() != NullValueConstants.LONG_NULL) {
            sb.append("?"); // A_SEIGYO_GID (NOT NULL)
        } else {
            sb.append("(SELECT (MAX(A_SEIGYO_GID) + 1) FROM E_SEIGYO_REQ)"); // A_SEIGYO_GID (NOT NULL)
        }
        sb.append(", ?"); // A_SEIGYO_MDT (NOT NULL)
        sb.append(", ?"); // A_CONTL_KBN (NOT NULL)
        sb.append(", ?"); // A_ENKSE_ID (NOT NULL)
        sb.append(", ?"); // A_MACS_SEIGYOS_ID
        sb.append(", ?"); // A_YOUKYUK_ID (NOT NULL)
        sb.append(", ?"); // A_WEB_SIKIBETU (NOT NULL)
        sb.append(", ?"); // A_SOTI_ID (NOT NULL)
        sb.append(", ?"); // A_RE_UA_NO (NOT NULL)
        sb.append(", ?"); // A_SERIAL_CH_NO (NOT NULL)
        sb.append(", ?"); // A_ZONE_NO
        sb.append(", ?"); // A_UNIT_NO
        sb.append(", ?"); // A_ONDO_SET
        sb.append(", ?"); // A_SHORI_NO
        sb.append(", ?"); // A_TEXT_NO
        sb.append(", ?"); // A_UKETUKE
        sb.append(", ?"); // A_IRAI_STS_CD (NOT NULL)
        sb.append(", SYSDATE"); // A_REC_TIMESTAMP (NOT NULL)
        sb.append(", ?"); // A_REC_UPDATE_ID (NOT NULL)
        sb.append(")");
        return sb.toString();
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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo) throws SQLException {

        CtrlReqInfoEntryBO paramBO = (CtrlReqInfoEntryBO) bo;
        PreparedStatementWrap psw = new PreparedStatementWrap(ps);

        int index = 0;
        if (paramBO.getSeigyoGid() != NullValueConstants.LONG_NULL) {
            psw.setLong(++index, paramBO.getSeigyoGid()); // 制御依頼グループID (NOT NULL)
        }
        psw.setString(++index, paramBO.getSeigyoMdt()); // 制御依頼日時 (NOT NULL)
        psw.setInt(++index, paramBO.getContlKbn()); // 制御区分 (NOT NULL)
        psw.setLong(++index, paramBO.getEnkseId()); // 遠隔制御設定ID (NOT NULL)
        psw.setLongNull(++index, paramBO.getMacsSeigyosId()); // MACS空調遠隔制御設定ID
        psw.setLong(++index, paramBO.getYoukyukId()); // 要求管理ID (NOT NULL)
        psw.setString(++index, paramBO.getWebSikibetu()); // 保守支援WEB識別 (NOT NULL)
        psw.setString(++index, paramBO.getSotiId()); // 監視装置ID (NOT NULL)
        psw.setInt(++index, paramBO.getReUaNo()); // RE･UA番号 (NOT NULL)
        if (paramBO.getSerialChNo() != NullValueConstants.INT_NULL) {
            psw.setInt(++index, paramBO.getSerialChNo()); // シリアルチャネル番号 (NOT NULL)
        } else {
            psw.setInt(++index, SERIAL_CH_NO_DUMMY);      // シリアルチャネル番号 (NOT NULL)
        }
        psw.setString(++index, paramBO.getZoneNo()); // ゾーン番号
        psw.setString(++index, paramBO.getUnitNo()); // MACS空調ユニット番号
        psw.setString(++index, paramBO.getOndoSet()); // 温度設定値
        psw.setString(++index, paramBO.getShoriNo()); // 処理番号
        psw.setIntNull(++index, paramBO.getTextNo()); // テキスト管理番号
        psw.setString(++index, paramBO.getUketuke()); // 受付結果
        psw.setInt(++index, paramBO.getIraiStsCd()); // 依頼状態CD (NOT NULL)
        psw.setString(++index, paramBO.getRecUpdateId()); // レコード更新者 (NOT NULL)
        return ps;
    }
}

/*
 * $Log: CtrlReqInfoEntryDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
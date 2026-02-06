package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.systemalarmtest;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.JyotaiSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.SikenKBCdConstants;
import jp.co.ntt_f.ops.common.constants.SikenKMCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] システム警報試管理エラー CD 更新永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/02/02 CWK2-0034 SI3 対応。
 *            2006/5/24 CWK2-0131 SI4 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 長野 初美
 * @author 2006/5/24 野崎 啓史 CWK2-0131 SI4 バグ修正
 */
final class SystemAlarmTestManageMureCommTrblUpdDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SystemAlarmTestManageMureCommTrblUpdDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * SELECT のヒント句1です。
     */
    private static final String HINT_LOCK1 = DBUtil.createSelHint("",
    "SystemAlarmTestManageMureCommTrblUpdDAO");

    /**
     * SELECT のヒント句2です。
     */
    private static final String HINT_LOCK2 = DBUtil.createSelHint
        ("INDEX_SS(S E_SYS_SIKEN_N1)", "SystemAlarmTestManageMureCommTrblUpdDAO");

    /**
     * UPDATE のヒント句です。
     */
    private static final String HINT = DBUtil.createUpdHint("",
    "SystemAlarmTestManageMureCommTrblUpdDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(SystemAlarmTestManageMureCommTrblUpdDAO.class);

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "システム警報試験管理MURE通信異常更新";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザ ID
     */
    public SystemAlarmTestManageMureCommTrblUpdDAO(String userId) {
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

        SystemAlarmTestManageMureCommTrblUpdBO paramBO = (SystemAlarmTestManageMureCommTrblUpdBO)bo;

        StringBuffer sql = new StringBuffer();
        sql.append("SELECT ");
        if (paramBO.getSytskId() != NullValueConstants.LONG_NULL) {
            sql.append(HINT_LOCK1);
        } else {
            sql.append(HINT_LOCK2);
        }
        sql.append(" A_SYTSK_ID");
        sql.append(" FROM");
        sql.append(" E_SYS_SIKEN S");            // システム警報試験管理
        sql.append(getWhere((SystemAlarmTestManageMureCommTrblUpdBO)bo));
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
     * @return SQL 実行する SQL
     */
    protected String createSql(IBusinessObject bo) {

        StringBuffer sql = new StringBuffer();
        sql.append("UPDATE ");
        sql.append(HINT);
        sql.append(" E_SYS_SIKEN S");             // システム警報試験管理
        sql.append(" SET");
        sql.append(" S.A_SIKEN_END_DT =");        // 試験終了(タイムアウト)日時
        sql.append(" CASE");
        // CWK2-0131SI4 修正開始
        // sql.append(" WHEN S.A_SIKENKB_CD IN (?, ?, ?)");
        sql.append(" WHEN (S.A_SIKENKB_CD = ? AND (S.A_SIKEN_YOKYU_DT + ? / 86400 > SYSDATE))");
        sql.append(" THEN S.A_SIKEN_YOKYU_DT + ? / 86400");
        sql.append(" WHEN S.A_SIKENKB_CD IN (?, ?, ?, ?)");
        // CWK2-0131SI4 修正終了
        sql.append(" THEN SYSDATE");
        sql.append(" ELSE S.A_SIKEN_END_DT");
        sql.append(" END");
        sql.append(", S.A_SIKENKM_CD = ?");       // 試験結果(M系)CD
        sql.append(", S.A_JYOTAISBT_FLG = ?");    // 状態種別フラグ
        sql.append(", S.A_ERROR_CD = ?");         // エラー CD
        sql.append(", S.A_REC_UPDATE_ID = ?");    // レコード更新者を設定
        sql.append(", S.A_REC_TIMESTAMP = SYSDATE"); // レコード更新日時を設定
        sql.append(getWhere((SystemAlarmTestManageMureCommTrblUpdBO)bo));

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

        SystemAlarmTestManageMureCommTrblUpdBO paramBO = (SystemAlarmTestManageMureCommTrblUpdBO) bo;

        int paramNum = 1;
        // CWK2-0131SI4 追加開始
        ps.setInt(paramNum++, SikenKBCdConstants.OLD_BSYSTEM);
        ps.setInt(paramNum++, paramBO.getWaitTime());
        ps.setInt(paramNum++, paramBO.getWaitTime());
        ps.setInt(paramNum++, SikenKBCdConstants.OLD_BSYSTEM);
        // CWK2-0131SI4 追加終了
        ps.setInt(paramNum++, SikenKBCdConstants.NOMAL);
        ps.setInt(paramNum++, SikenKBCdConstants.ORDER);
        ps.setInt(paramNum++, SikenKBCdConstants.COMM_TROUBLE);
        ps.setInt(paramNum++, SikenKMCdConstants.COMM_TROUBLE);
        ps.setInt(paramNum++, JyotaiSbtFlgConstants.FIN);
        ps.setString(paramNum++, paramBO.getErrorCd());
        ps.setString(paramNum++, paramBO.getRecUpdateId());
        setConditionParameter(ps, bo, paramNum);

        return ps;
    }

    /**
     * <p>[概 要] SQL の WHERE 句のパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps PreparedStatementオブジェクト
     * @param bo ビジネスオブジェクト
     * @param paramNum パラメータのインデックス
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void setConditionParameter(PreparedStatement ps, IBusinessObject bo,
                                               int paramNum) throws SQLException {

        SystemAlarmTestManageMureCommTrblUpdBO paramBO =
                        (SystemAlarmTestManageMureCommTrblUpdBO)bo;

        if (paramBO.getSytskId() != NullValueConstants.LONG_NULL) {
            ps.setLong(paramNum++, paramBO.getSytskId());
        } else if (paramBO.getCenterDivId() != null) {
            ps.setString(paramNum++, paramBO.getCenterDivId());
            ps.setInt(paramNum++, paramBO.getGenyouFlg());
        } else if (paramBO.getXferId() != null) {
            ps.setString(paramNum++, paramBO.getXferId());
            ps.setInt(paramNum++, paramBO.getGenyouFlg());
        }

        ps.setInt(paramNum++, paramBO.getJyotaisbtFlg());
    }

    /**
     * <p>[概 要] Where句を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param paramBO システム警報試管理エラーCD更新条件
     * @return Where句
     */
    private String getWhere(SystemAlarmTestManageMureCommTrblUpdBO paramBO) {

        StringBuffer where = new StringBuffer();
        where.append(" WHERE");
        if (paramBO.getSytskId() != NullValueConstants.LONG_NULL) {
            where.append(" S.A_SYTSK_ID = ?");
        } else {
            where.append(" S.A_XFER_ID IN");
            where.append(" (");
            where.append(" SELECT /*+ INDEX(X E_XFER_N1) */");
            where.append(" X.A_XFER_ID");
            where.append(" FROM");
            where.append(" E_XFER X");                  // 情報転送装置
            where.append(" WHERE");
            if (paramBO.getCenterDivId() != null) {
                where.append(" X.A_CENTER_DIV_ID = ?");     // センタ接続装置 ID が一致
            } else if (paramBO.getXferId() != null) {
                where.append(" X.A_XFER_ID = ?");
            }
            where.append(" AND");
            where.append(" X.A_GENYOU_FLG = ?");        // 現用フラグ 「現用」
            where.append(" )");
        }
        where.append(" AND");
        where.append(" S.A_JYOTAISBT_FLG = ?");    // 状態種別フラグ 「要求中」

        return where.toString();
    }
}

/*
 * $Log: SystemAlarmTestManageMureCommTrblUpdDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

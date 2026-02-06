package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.systemalarmtest;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.JyotaiSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.SikenKBCdConstants;
import jp.co.ntt_f.ops.common.constants.SikenKMCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] システム警報試験管理異常更新永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/5/24 CWK2-0131 SI4 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2006/5/24 野崎 啓史 CWK2-0131 SI4 バグ修正
 */
public class SystemAlarmTestManageTrblUpdDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SystemAlarmTestManageTrblUpdDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）
     */
    private static final String FUNCTION_NAME = "システム警報試験管理異常更新";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
        .getMessageHandlingHelper(SystemAlarmTestManageTrblUpdDAO.class);

    /**
     * SELECT のヒント句です。
     */
    private static final String HINT_LOCK = DBUtil.createSelHint("",
        "SystemAlarmTestManageTrblUpdDAO");

    /**
     * UPDATE のヒント句です。
     */
    private static final String HINT = DBUtil.createUpdHint("",
        "SystemAlarmTestManageTrblUpdDAO");

    /**
     * WHERE 句です。
     */
    private static final String WHERE =
                     " WHERE S.A_SYTSK_ID = ?";  // システム警報試験管理ＩＤ

    /**
    * テーブルロック用の SQL です。
    */
   private static final String LOCK_SQL = "SELECT "
                   + HINT_LOCK
                   + " A_SYTSK_ID"
                   + " FROM"
                   + " E_SYS_SIKEN S"            // システム警報試験管理
                   + WHERE
                   + " FOR UPDATE NOWAIT";


   /**
    * SQL です。
    */
   private static final String SQL = "UPDATE "
                   + HINT
                   + " E_SYS_SIKEN S"             // システム警報試験管理
                   + " SET"
                   + " S.A_SIKEN_END_DT ="        // 試験終了(タイムアウト)日時
                   + " CASE"
                   // CWK2-0131SI4 修正開始
                   // + " WHEN S.A_SIKENKB_CD IN (?, ?, ?)" // 試験結果（Ｂ系）ＣＤ
                   + " WHEN (S.A_SIKENKB_CD = ? AND (S.A_SIKEN_YOKYU_DT + ? / 86400 > SYSDATE))"
                   + " THEN S.A_SIKEN_YOKYU_DT + ? / 86400"
                   + " WHEN S.A_SIKENKB_CD IN (?, ?, ?, ?)" // 試験結果ＣＤ
                   // CWK2-0131SI4 修正終了
                   + " THEN SYSDATE"
                   + " ELSE S.A_SIKEN_END_DT"
                   + " END"
                   + ", S.A_SIKENKM_CD = ?"          // 試験結果(M系)CD
                   + ", S.A_JYOTAISBT_FLG = ?"       // 状態種別フラグ
                   + ", S.A_ERROR_CD = ?"            // エラー CD
                   + ", S.A_REC_TIMESTAMP = SYSDATE" // レコード更新日時
                   + ", S.A_REC_UPDATE_ID = ?"       // レコード更新者
                   + WHERE;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public SystemAlarmTestManageTrblUpdDAO(String userId) {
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
        return LOCK_SQL;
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
    protected PreparedStatement setLockParameter(PreparedStatement ps,
        IBusinessObject bo) throws SQLException {

        setConditionParameter(ps, bo, 1);
        return ps;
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

        SystemAlarmTestManageTrblUpdBO paramBO = (SystemAlarmTestManageTrblUpdBO) bo;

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
        SystemAlarmTestManageTrblUpdBO paramBO =
                        (SystemAlarmTestManageTrblUpdBO)bo;
        ps.setLong(paramNum++, paramBO.getSytskId());
    }
}

/*
 * $Log: SystemAlarmTestManageTrblUpdDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
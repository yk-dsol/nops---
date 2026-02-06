package jp.co.ntt_f.ops.common.util.db;

import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.IChangeableStmtCachePolicy;
import jp.co.ntt_f.ops.base.util.db.IGetWKSchemaName;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.constants.DataCreateConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * <p>[概 要] WK差分スキーマ名を取得し、登録機能をオーバーライトする<br>
 *           抽象データアクセスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] このクラスを使用してSQLを実行した場合、
 *            PreparedStatement オブジェクトは文キャッシュにキャッシュされません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2017/06/14 III-V1-5-1 新規。</p>
 * <p>Copyright(c) 2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 陳 ろ 初版
 */
public abstract class AbstractWKDisableStatementCacheInsertDAO
        extends AbstractDisableStatementCacheInsertDAO implements IGetWKSchemaName {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(AbstractGetWKSchemaNameDAO.class);

    /**
     * ログに出力する実行機能名です。
     */
    private String functionName;

    /**
     * ログに出力するユーザIDです。
     */
    private String userId;
    
    /**
     * WK差分スキーマ名です。
     */
    protected String wkSchemaNm = "scott";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
    public AbstractWKDisableStatementCacheInsertDAO(String newFunctionName,
            String newUserId) {
        super(newFunctionName, newUserId);
        functionName = newFunctionName;
        userId = newUserId;
    }

    /**
     * <p>[概 要] 登録処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクション
     * @param bo   ビジネスオブジェクト
     * @return 登録件数
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public int insert(DBConnection conn, IBusinessObject bo) throws SQLException {

        PreparedStatement ps = null;
        int count = 0;

        // WK差分スキーマ名を取得する
        getWKSchemaName(conn);

        String sql = createSql(bo);

        try {
            ps = conn.prepareStatement(sql);

            setParameter(ps, bo);

            count = ps.executeUpdate();

        } finally {
            if (ps != null) {
                if (ps instanceof IChangeableStmtCachePolicy) {
                    ((IChangeableStmtCachePolicy)ps).disableStatementCaching();
                }

                try {
                    ps.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
        }
        return count;
    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e 警告ログの出力原因となった例外
     */
    protected void writeWarningLog(Exception e) {
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(RELEASE_ERROR);
        logHelper.setException(e);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] スキーマ名取得処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     */
    public void getWKSchemaName(DBConnection conn) {
        String schemaName = conn.getSchema();
        if ((DataCreateConstants.KANSHI_EAST_SCHEMA_NM).equals(schemaName)) {
            wkSchemaNm = AdhocConfigMap.get("DATA_SAKUSEI_WKSCHEMA_EAST");
        } else if ((DataCreateConstants.KANSHI_WEST_SCHEMA_NM).equals(schemaName)) {
            wkSchemaNm = AdhocConfigMap.get("DATA_SAKUSEI_WKSCHEMA_WEST");
        } else {
            if (MHH.isDebug()) {
                MHH.debug("■想定外！スキーマ名の取得失敗■schemaName = " + schemaName);
            }
        }
        if (MHH.isDebug()) {
            MHH.debug("◇WK・差分テーブルのスキーマ名◇WK_SCHEMA_NM = " + wkSchemaNm);
        }
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected abstract String createSql(IBusinessObject bo);

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected abstract PreparedStatement setParameter
                        (PreparedStatement ps, IBusinessObject bo) throws SQLException;

}

/*
 * $Log$
 */

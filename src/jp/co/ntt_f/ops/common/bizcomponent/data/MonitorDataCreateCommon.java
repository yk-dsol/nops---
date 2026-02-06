package jp.co.ntt_f.ops.common.bizcomponent.data;

import java.io.File;
import java.sql.SQLException;
import java.util.ArrayList;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
//CWK2-0158 SP 追加行
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
//CWK2-0158 SP 削除行
//import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.nttcom.parts.io.FileUtils;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 監視依頼要求の共通クラスです。</p>
 * <p>[詳 細] 共通機能定義。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] 2006/5/30 CWK2-0158 SP 対応。</p>
 * <p>Copyright(c) 2005, 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 * @author 2006/05/30 鈴木 加奈 CWK2-0158 SP 機能改善
 */
public final class MonitorDataCreateCommon {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitorDataCreateCommon.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(MonitorDataCreateCommon.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視依頼要求共通機能";

    /**
     * SYSTEM異常ログのメッセージ ID です。
     */
    private static final String SYSTEM_ERROR = "LZ00104";

    /**
     * データ反映処理状態３：データ更新中です。
     */
    public static final int STATUS_3 = 3;

    /**
     * データ反映処理状態８：正常終了です。
     */
    public static final int STATUS_8 = 8;

    /**
     * データ反映処理状態９：異常終了です。
     */
    public static final int STATUS_9 = 9;

    /**
     * ビルの電文名です。
     */
    public static final String BIL_MESSAGE_KEY = "BIL_MESSAGE_KEY";

    /**
     * REの電文名です。
     */
    public static final String RE_MESSAGE_KEY = "RE_MESSAGE_KEY";

    /**
     * SNMPの電文名です。
     */
    public static final String SNMP_MESSAGE_KEY = "SNMP_MESSAGE_KEY";

    /**
     * データ作成識別ＣＤの電文キーです。
     */
    public static final String DATADISTINGCD_TYPE = "DATADISTINGCD_TYPE";

    /**
     * レコード更新者（データ反映）です。
     */
    public static final String DATA_REFRECT = "A2501";

    /**
     * <p>[概 要] データ作成要求管理テーブルのデータ反映処理状態を更新します。(データ作成)</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param dbo データ作成要求管理テーブルのデータ
     * @param status データ反映処理状態の更新値
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public static void statusUpdate(BusinessComponentContext context, DataSakuseiBO dbo, int status)
        throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        if (MHH.isDebug()) {
            MHH.debug("****** Start MonitorDataCreateCommon.statusUpdate ******");
        }

        DBConnection conn = null;

        conn = (DBConnection) context.get(IBusinessComponent.DB_CONNECTION_KEY);

        dbo.setSenderFunctionId(EquipConstants.REC_UPDATE_ID);

        DataSakuseiSaStsUpdateDAO dataSakuseiStsUpdDao =
                new DataSakuseiSaStsUpdateDAO(context, dbo.getUserId(), status);

        // 検索（LOCK）
        ArrayList list = dataSakuseiStsUpdDao.select(conn, dbo);
        int count = 0;

        if (!list.isEmpty()) {
            // 更新処理
            count = dataSakuseiStsUpdDao.update(conn, dbo);
        }
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("＠＠＠データ作成要求管理テーブルのデータ反映処理状態更新OK: " + status);
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("＊＊＊データ作成要求管理テーブルのデータ反映処理状態更新なし");
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("****** End MonitorDataCreateCommon.statusUpdate ******");
        }

    }

    /**
     * <p>[概 要] データ作成要求管理テーブルのデータ反映処理状態を更新します。(データ反映)</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param dbo データ作成要求管理テーブルのデータ
     * @param status データ反映処理状態の更新値
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public static void statusUpdateForDataRefrect
        (BusinessComponentContext context, DataSakuseiBO dbo, int status)
        throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        if (MHH.isDebug()) {
            MHH.debug("****** Start MonitorDataCreateCommon.statusUpdateForDataRefrect ******");
        }

        DBConnection conn = null;

        conn = (DBConnection) context.get(IBusinessComponent.DB_CONNECTION_KEY);

        dbo.setSenderFunctionId(DATA_REFRECT);

        DataSakuseiSaStsUpdateDAO dataSakuseiStsUpdDao =
                new DataSakuseiSaStsUpdateDAO(context, dbo.getUserId(), status);

        // 検索（LOCK）
        ArrayList list = dataSakuseiStsUpdDao.select(conn, dbo);
        int count = 0;

        if (!list.isEmpty()) {
            // 更新処理
            count = dataSakuseiStsUpdDao.update(conn, dbo);
        }
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("＠＠＠データ作成要求管理テーブルのデータ反映処理状態更新OK: " + status);
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("＊＊＊データ作成要求管理テーブルのデータ反映処理状態更新なし");
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("****** End MonitorDataCreateCommon.statusUpdateForDataRefrect ******");
        }

    }

    /**
     * <p>[概 要] ワークテーブルのデータを削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param dbo データ作成要求管理テーブルのデータ
     * @param tableName テーブルの名前
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    public void deleteWkTable(BusinessComponentContext context, DataSakuseiBO dbo, String tableName)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("****** Start MonitorDataCreateCommon.deleteWkTable ******");
        }

        DBConnection conn = null;

        conn = (DBConnection) context.get(IBusinessComponent.DB_CONNECTION_KEY);

        try {
            WkTableDeleteDAO wkTableDelDao = new WkTableDeleteDAO(context, dbo.getUserId(), tableName);

            // 削除処理
            int count = wkTableDelDao.delete(conn, dbo);

            if (MHH.isDebug()) {
                MHH.debug("＠ワークテーブル" + tableName + "のデータを削除しました 件数: " + count);
            }
        } catch (Exception e) {
            // CWK2-0158 SP 修正行
//            writeWarningLog(dbo.getDataYoukyuId(), e);
            writeFatalLog(dbo.getDataYoukyuId(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug("****** End MonitorDataCreateCommon.deleteWkTable ******");
        }

    }

    /**
     * <p>[概 要] ＣＳＶファイルを削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userID 作成要求者ＩＤ
     * @param csvPath ＣＳＶファイルのPATH
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    public void deleteCSV(String userID, String csvPath)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("****** Start MonitorDataCreateCommon.deleteCSV ******");
        }

        try {
            if (!(csvPath == null)) {
                FileUtils.deleteRecursive(new File(csvPath));
            }
        } catch (Exception e) {
            // CWK2-0158 SP 修正行
//            writeWarningLog(userID, e);
            writeFatalLog(userID, e);
        }

        if (MHH.isDebug()) {
            MHH.debug("****** End MonitorDataCreateCommon.deleteCSV ******");
        }

    }

    /**
     * <p>[概 要] 差分テーブルのデータを削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param dbo データ作成要求管理テーブルのデータ
     * @param tableName テーブルの名前
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    public void deleteEsTable(BusinessComponentContext context, DataSakuseiBO dbo, String tableName)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("****** Start MonitorDataCreateCommon.deleteEsTable ******");
        }

        DBConnection conn = null;

        conn = (DBConnection) context.get(IBusinessComponent.DB_CONNECTION_KEY);

        try {
            EsTableDeleteDAO esTableDelDao = new EsTableDeleteDAO(context, dbo.getUserId(), tableName);

            // 削除処理
            int count = esTableDelDao.delete(conn, dbo);

            if (MHH.isDebug()) {
                MHH.debug("＠差分テーブル" + tableName + "のデータを削除しました 件数: " + count);
            }
        } catch (Exception e) {
            // CWK2-0158 SP 修正行
//            writeWarningLog(dbo.getDataYoukyuId(), e);
            writeFatalLog(dbo.getDataYoukyuId(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug("****** End MonitorDataCreateCommon.deleteEsTable ******");
        }

    }

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0158 SP修正により削除。</p>
     * @param userId ユーザーＩＤ
     * @param e 警告ログの出力原因となった例外
     */
//    private void writeWarningLog(String userId, Exception e) {
//        WarningLogHelper logHelper = new WarningLogHelper();
//        logHelper.setExecutorName(FUNCTION_NAME);
//        logHelper.setUserId(userId);
//        logHelper.setMessageId(SYSTEM_ERROR);
//        logHelper.setException(e);
//        logHelper.writeLog();
//    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0158 SP修正により追加。</p>
     * @param userId ユーザーＩＤ
     * @param e 警告ログの出力原因となった例外
     */
    private void writeFatalLog(String userId, Exception e) {
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(userId);
        logHelper.setMessageId(SYSTEM_ERROR);
        logHelper.setException(e);
        logHelper.writeLog();
    }
}

/*
 * $Log: MonitorDataCreateCommon.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */


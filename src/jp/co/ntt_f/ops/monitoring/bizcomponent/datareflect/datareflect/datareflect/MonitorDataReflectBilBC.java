package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.datareflect;

import java.sql.SQLException;
import java.util.ArrayList;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.base.AbstractMonitoringBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] ビルの差分更新のビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/29 v2_2-18 変更</p>
 *            2007/03/18 CW22-0170SIバグ修正</p>
 * <p>Copyright(c) 2005, 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 * @author 2007/01/29 増子 涼介 v2_2-18変更
 * @author 2007/03/19 増子 涼介 CW22-0170SIバグ修正
 */
public final class MonitorDataReflectBilBC extends AbstractMonitoringBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitorDataReflectBilBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(MonitorDataReflectBilBC.class);

    /**
     * 処理開始時のメッセージ ID です。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 処理終了時のメッセージ ID です。
     */
    private static final String INFO_END = "LZ00107";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ビル差分更新処理";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MonitorDataReflectBilBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("＿▲" + FUNCTION_NAME + " 開始▲＿");
        }

        DataSakuseiBO dbo = null;
        dbo = (DataSakuseiBO)context.get(DataSakuseiBO.DATASAKUSEI_MESSAGE_KEY);

        DBConnection conn = null;
        try {
            conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // ビルテーブルを差分更新します
            consinEKikibill(conn, dbo);

            // ビル状態管理テーブルを差分更新します
            consinEBlpos(conn, dbo);

            // 簡易ＲＥテーブルを差分更新します
            consinEKannire(conn, dbo);

            // 簡易ＲＥ収容情報テーブルを差分更新します
            consinEKanniSyuu(conn, dbo);

            // ビル階層テーブルを差分更新します
            consinEBillTree(conn, dbo);

            // ビル・フロア対応テーブルを差分更新します
            consinEBlfloorTaio(conn, dbo);

            //v2_2-18追加行
            //データ作成フラグが更新前の場合に、ビル停電管理Enの削除対象ビルのレコードをビル単位で削除します。
            //但し、ビルテーブル差分更新の際に、データ作成フラグが更新前になります
            consinEBilTeidenMngDel(conn, dbo);

            if (MHH.isDebug()) {
                MHH.debug("＿▼" + FUNCTION_NAME + " 終了▼＿");
            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] ビルテーブルを差分更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void consinEKikibill(DBConnection conn, DataSakuseiBO dbo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        EKikibillUpdateBilDAO updateDao =
                new EKikibillUpdateBilDAO(getBusinessComponentContext(), dbo.getUserId());

        // 検索（LOCK）
        ArrayList list = updateDao.select(conn, dbo);
        int count = 0;

        if (!list.isEmpty()) {
            // 履歴
            count = updateDao.update(conn, dbo);
        }
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("＠＠＠ビルを履歴するOK : (" + count + "件)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("＊＊＊ビルを履歴なし");
            }
        }

        // 追加
        EKikibillInsertBilDAO insertDao =
                new EKikibillInsertBilDAO(getBusinessComponentContext(), dbo.getUserId());
        count = insertDao.insert(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("＠＠＠ビルを追加するOK : (" + count + "件)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("＊＊＊ビルを追加なし");
            }
        }

    }

    /**
     * <p>[概 要] ビル状態管理テーブルを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void consinEBlpos(DBConnection conn, DataSakuseiBO dbo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        EBlposInsertBilDAO insertDao =
                new EBlposInsertBilDAO(getBusinessComponentContext(), dbo.getUserId());

        int count = insertDao.insert(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("＠＠＠ビル状態管理を追加するOK : (" + count + "件)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("＊＊＊ビル状態管理を追加なし");
            }
        }

        // 削除
        EBlposDeleteBilDAO deleteDao =
                new EBlposDeleteBilDAO(getBusinessComponentContext(), dbo.getUserId());

        count = deleteDao.delete(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("＠＠＠ビル状態管理を削除するOK : (" + count + "件)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("＊＊＊ビル状態管理を削除なし");
            }
        }

    }

    /**
     * <p>[概 要] 簡易ＲＥテーブルを差分更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void consinEKannire(DBConnection conn, DataSakuseiBO dbo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        EKannireUpdateBilDAO updateDao =
                new EKannireUpdateBilDAO(getBusinessComponentContext(), dbo.getUserId());

        // 検索（LOCK）
        ArrayList list = updateDao.select(conn, dbo);
        int count = 0;

        if (!list.isEmpty()) {
        // 履歴
            count = updateDao.update(conn, dbo);
        }
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("＠＠＠簡易ＲＥを履歴するOK : (" + count + "件)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("＊＊＊簡易ＲＥを履歴なし");
            }
        }

        // 追加
        EKannireInsertBilDAO insertDao =
                new EKannireInsertBilDAO(getBusinessComponentContext(), dbo.getUserId());
        count = insertDao.insert(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("＠＠＠簡易ＲＥを追加するOK : (" + count + "件)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("＊＊＊簡易ＲＥを追加なし");
            }
        }

        // 簡易ＲＥ・通信サーバ管理の追加
        EBlineMedInsertBilDAO blineMedInsertDao =
                new EBlineMedInsertBilDAO(getBusinessComponentContext(), dbo.getUserId());

        count = blineMedInsertDao.insert(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("＠＠＠簡易ＲＥ・通信サーバ管理を追加するOK : (" + count + "件)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("＊＊＊簡易ＲＥ・通信サーバ管理を追加なし");
            }
        }

        // 削除
        EBlineMedDeleteBilDAO deleteDao =
                new EBlineMedDeleteBilDAO(getBusinessComponentContext(), dbo.getUserId());

        count = deleteDao.delete(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("＠＠＠簡易ＲＥ・通信サーバ管理を削除するOK : (" + count + "件)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("＊＊＊簡易ＲＥ・通信サーバ管理を削除なし");
            }
        }
    }

    /**
     * <p>[概 要] 簡易ＲＥ収容情報テーブルを差分更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void consinEKanniSyuu(DBConnection conn, DataSakuseiBO dbo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        // 削除
        EKanniSyuuDeleteBilDAO deleteDao =
                new EKanniSyuuDeleteBilDAO(getBusinessComponentContext(), dbo.getUserId());

        int count = deleteDao.delete(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("＠＠＠簡易ＲＥ収容情報を削除するOK : (" + count + "件)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("＊＊＊簡易ＲＥ収容情報を削除なし");
            }
        }

        // 追加
        EKanniSyuuInsertBilDAO insertDao =
                new EKanniSyuuInsertBilDAO(getBusinessComponentContext(), dbo.getUserId());

        count = insertDao.insert(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("＠＠＠簡易ＲＥ収容情報を追加するOK : (" + count + "件)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("＊＊＊簡易ＲＥ収容情報を追加なし");
            }
        }
    }

    /**
     * <p>[概 要] ビル階層テーブルを差分更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void consinEBillTree(DBConnection conn, DataSakuseiBO dbo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        // 削除
        EBillTreeDeleteBilDAO deleteDao =
                new EBillTreeDeleteBilDAO(getBusinessComponentContext(), dbo.getUserId());

        int count = deleteDao.delete(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("＠＠＠ビル階層を削除するOK : (" + count + "件)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("＊＊＊ビル階層を削除なし");
            }
        }

        // 追加
        EBillTreeInsertBilDAO insertDao =
                new EBillTreeInsertBilDAO(getBusinessComponentContext(), dbo.getUserId());

        count = insertDao.insert(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("＠＠＠ビル階層を追加するOK : (" + count + "件)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("＊＊＊ビル階層を追加なし");
            }
        }

    }

    /**
     * <p>[概 要] ビル・フロア対応テーブルを差分更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void consinEBlfloorTaio(DBConnection conn, DataSakuseiBO dbo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        // 削除
        EBlfloorTaioDeleteBilDAO deleteDao =
                new EBlfloorTaioDeleteBilDAO(getBusinessComponentContext(), dbo.getUserId());

        int count = deleteDao.delete(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("＠＠＠ビル・フロア対応を削除するOK : (" + count + "件)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("＊＊＊ビル・フロア対応を削除なし");
            }
        }

        // 追加
        EBlfloorTaioInsertBilDAO insertDao =
                new EBlfloorTaioInsertBilDAO(getBusinessComponentContext(), dbo.getUserId());

        count = insertDao.insert(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("＠＠＠ビル・フロア対応を追加するOK : (" + count + "件)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("＊＊＊ビル・フロア対応を追加なし");
            }
        }
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 開始ログ、サーバ実行ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(null);
        infoLogHelper.setMessageId(INFO_START);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 終了ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(null);
        infoLogHelper.setMessageId(INFO_END);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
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
     * <p>[概 要] ビルの対象レコードを削除します。</p>
     * <p>[詳 細] ビル停電管理Enに削除対象ビルのレコードが存在した場合、
     *            全てのレコードをビル単位で削除します。。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-18追加</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public void consinEBilTeidenMngDel(DBConnection conn, DataSakuseiBO dbo)
        throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        if (MHH.isDebug()) {
        MHH.debug("▲ビル対象レコード削除 開始▲");
        }

        try {
            BilTeidenMngDeleteDAO deleteDao = new BilTeidenMngDeleteDAO();

            //CW22-0170SI変更開始
            ////ビル停電管理Enのレコードをビル単位で削除
            //deleteDao.delete(conn, dbo);

            //ビル停電管理Enのレコードをビル単位で削除
            int count = deleteDao.delete(conn, dbo);
            if (count > 0) {
                if (MHH.isDebug()) {
                    MHH.debug("＠＠＠ビルの対象レコードを削除するOK : (" + count + "件)");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("＊＊＊ビルの対象レコードを削除なし");
                }
            }
            //CW22-0170SI変更終了

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }
}

/*
 * $Log: MonitorDataReflectBilBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
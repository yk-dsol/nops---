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
 * <p>[概 要] REの差分更新のビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class MonitorDataReflectReBC extends AbstractMonitoringBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitorDataReflectReBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(MonitorDataReflectReBC.class);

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
    private static final String FUNCTION_NAME = "RE差分更新処理";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MonitorDataReflectReBC(BusinessComponentContext context) {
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

            // 情報転送装置の差分更新
            consinEXfer(conn, dbo);
            // 情報転送装置状態管理の差分更新
            consinEXferPos(conn, dbo);
            // センタ接続装置の差分更新
            consinECenterdiv(conn, dbo);
            // 情報転送装置ユニットの差分更新
            consinEXferunit(conn, dbo);
            // 監視装置の差分更新
            consinESoti(conn, dbo);
            // 監視装置状態管理の差分更新
            consinESotiPosMng(conn, dbo);
            // 装置階層情報管理の差分更新
            consinESouciTree(conn, dbo);
            // 地気の差分更新
            consinEChiki(conn, dbo);
            // 計測の差分更新
            consinEKeiSoku(conn, dbo);
            // リレー制御の差分更新
            consinERelay(conn, dbo);
            // シリアル制御の差分更新
            consinESerial(conn, dbo);
            // センサー情報の差分更新
            consinESensor(conn, dbo);
            // マクロ警報の差分更新
            consinEMacroKeiho(conn, dbo);
            // マクロ警報条件の差分更新
            consinEMacroKeihj(conn, dbo);
            // 簡易RE収容情報の差分更新
            consinEKannSyuu(conn, dbo);
            // ビル･フロア対応の差分更新
            consinEBlfloorTaio(conn, dbo);

            // 設備運転状態の差分更新
            mergeEUntenTm(conn, dbo);
            // 蓄電池名称の差分更新
            mergeEBattNm(conn, dbo);

            if (MHH.isDebug()) {
                MHH.debug("＿▼" + FUNCTION_NAME + " 終了▼＿");
            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 情報転送装置の差分更新をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void consinEXfer(DBConnection conn, DataSakuseiBO dbo) throws SQLException {

        EXferUpdateReDAO updateDao = new EXferUpdateReDAO(getBusinessComponentContext(), dbo.getUserId());

        // 検索（LOCK）
        ArrayList list = updateDao.select(conn, dbo);
        int count = 0;

        if (!list.isEmpty()) {
            // 履歴
            count = updateDao.update(conn, dbo);
        }

        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("<<<<RE>>>>OK : 情報転送装置を履歴する(" + count + "件)(Interface)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("<<<<RE>>>>Nothing :情報転送装置を履歴する(Interface)");
            }
        }

        // 追加
        EXferInsertReDAO insertDao = new EXferInsertReDAO(getBusinessComponentContext(), dbo.getUserId());
        count = insertDao.insert(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("<<<<RE>>>>OK : 情報転送装置を追加する(" + count + "件)(Interface)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("<<<<RE>>>>Nothing :情報転送装置を追加する(Interface)");
            }
        }

    }

    /**
     * <p>[概 要] 情報転送装置状態管理の差分更新をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void consinEXferPos(DBConnection conn, DataSakuseiBO dbo) throws SQLException {

        // 追加
        EXferPosInsertReDAO insertDao = new EXferPosInsertReDAO(getBusinessComponentContext(), dbo.getUserId());
        int count = insertDao.insert(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("<<<<RE>>>>OK : 情報転送装置状態管理を追加する(" + count + "件)(Interface)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("<<<<RE>>>>Nothing :情報転送装置状態管理を追加する(Interface)");
            }
        }

        // 削除
        EXferPosDeleteReDAO deleteDao = new EXferPosDeleteReDAO(getBusinessComponentContext(), dbo.getUserId());
        count = deleteDao.delete(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("<<<<RE>>>>OK : 情報転送装置状態管理を削除する(" + count + "件)(Interface)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("<<<<RE>>>>Nothing :情報転送装置状態管理を削除する(Interface)");
            }
        }

    }

    /**
     * <p>[概 要] 情報転送装置ユニットの差分更新をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void consinEXferunit(DBConnection conn, DataSakuseiBO dbo) throws SQLException {

        EXferunitUpdateReDAO updateDao = new EXferunitUpdateReDAO(getBusinessComponentContext(), dbo.getUserId());

        // 検索（LOCK）
        ArrayList list = updateDao.select(conn, dbo);
        int count = 0;

        if (!list.isEmpty()) {
            // 履歴
            count = updateDao.update(conn, dbo);
        }

        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("<<<<RE>>>>OK : 情報転送装置ユニットを履歴する(" + count + "件)(Interface)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("<<<<RE>>>>Nothing :情報転送装置ユニットを履歴する(Interface)");
            }
        }

        // 追加
        EXferunitInsertReDAO insertDao = new EXferunitInsertReDAO(getBusinessComponentContext(), dbo.getUserId());
        count = insertDao.insert(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("<<<<RE>>>>OK : 情報転送装置ユニットを追加する(" + count + "件)(Interface)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("<<<<RE>>>>Nothing :情報転送装置ユニットを追加する(Interface)");
            }
        }

    }

    /**
     * <p>[概 要] センタ接続装置の差分更新をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    public void consinECenterdiv(DBConnection conn, DataSakuseiBO dbo) throws BusinessComponentException {

        try {

            ECenterDivUpdateReDAO updateDao = new ECenterDivUpdateReDAO(getBusinessComponentContext(), dbo.getUserId());

            // 検索（LOCK）
            ArrayList list = updateDao.select(conn, dbo);
            int count = 0;

            if (!list.isEmpty()) {
                // 履歴
                count = updateDao.update(conn, dbo);
            }
            if (count > 0) {
                if (MHH.isDebug()) {
                    MHH.debug("<<<<RE>>>>OK : センタ接続装置を履歴する(" + count + "件)(Interface)");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("<<<<RE>>>>Nothing :センタ接続装置を履歴する(Interface)");
                }
            }

            // 追加
            ECenterDivInsertReDAO insertDao = new ECenterDivInsertReDAO(getBusinessComponentContext(), dbo.getUserId());
            count = insertDao.insert(conn, dbo);
            if (count > 0) {
                if (MHH.isDebug()) {
                    MHH.debug("<<<<RE>>>>OK : センタ接続装置を追加する(" + count + "件)(Interface)");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("<<<<RE>>>>Nothing :センタ接続装置を追加する(Interface)");
                }
            }

            // センタ接続装置・通信サーバ管理削除処理
            ECenterTusinDeleteReDAO deleteDao =
                    new ECenterTusinDeleteReDAO(getBusinessComponentContext(), dbo.getUserId());
            count = deleteDao.delete(conn, dbo);
            if (count > 0) {
                if (MHH.isDebug()) {
                    MHH.debug("<<<<RE>>>>OK :センタ接続装置・通信サーバ管理を削除する(" + count + "件)(Interface)");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("<<<<RE>>>>Nothing :センタ接続装置・通信サーバ管理を削除する(Interface)");
                }
            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 監視装置の差分更新をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void consinESoti(DBConnection conn, DataSakuseiBO dbo) throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("<<<<RE>>>>   Start5 <<<<RE>>>>");
        }

        ESotiUpdateReDAO updateDao = new ESotiUpdateReDAO(getBusinessComponentContext(), dbo.getUserId());

        // 検索（LOCK）
        ArrayList list = updateDao.select(conn, dbo);
        int count = 0;

        if (!list.isEmpty()) {
            // 履歴
            count = updateDao.update(conn, dbo);
        }
        if (MHH.isDebug()) {
            MHH.debug("<<<<RE>>>>   Start6 <<<<RE>>>>");
        }
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("<<<<RE>>>>OK : 監視装置を履歴する(" + count + "件)(Interface)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("<<<<RE>>>>Nothing :監視装置を履歴する(Interface)");
            }
        }

        // 追加
        ESotiInsertReDAO insertDao = new ESotiInsertReDAO(getBusinessComponentContext(), dbo.getUserId());
        count = insertDao.insert(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("<<<<RE>>>>OK : 監視装置を追加する(" + count + "件)(Interface)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("<<<<RE>>>>Nothing :監視装置を追加する(Interface)");
            }
        }

    }

    /**
     * <p>[概 要] 監視装置状態管理の差分更新をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void consinESotiPosMng(DBConnection conn, DataSakuseiBO dbo) throws SQLException {

        // 追加
        ESotiPosMngInsertReDAO insertDao = new ESotiPosMngInsertReDAO(getBusinessComponentContext(), dbo.getUserId());
        int count = insertDao.insert(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("<<<<RE>>>>OK : 監視装置状態管理を追加する(" + count + "件)(Interface)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("<<<<RE>>>>Nothing :監視装置状態管理を追加する(Interface)");
            }
        }

        // 削除
        ESotiPosMngDeleteReDAO deleteDao = new ESotiPosMngDeleteReDAO(getBusinessComponentContext(), dbo.getUserId());
        count = deleteDao.delete(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("<<<<RE>>>>OK : 監視装置状態管理を削除する(" + count + "件)(Interface)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("<<<<RE>>>>Nothing :監視装置状態管理を削除する(Interface)");
            }
        }
    }

    /**
     * <p>[概 要] 計測テーブルの差分更新をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void consinEKeiSoku(DBConnection conn, DataSakuseiBO dbo) throws SQLException {

        // 削除
        EKeiSokuDeleteReDAO deleteDao = new EKeiSokuDeleteReDAO(getBusinessComponentContext(), dbo.getUserId());
        int count = deleteDao.delete(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("<<<<RE>>>>OK : 計測を削除する(" + count + "件)(Interface)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("<<<<RE>>>>Nothing :計測を削除する(Interface)");
            }
        }

        // 追加
        EKeiSokuInsertReDAO insertDao = new EKeiSokuInsertReDAO(getBusinessComponentContext(), dbo.getUserId());
        count = insertDao.insert(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("<<<<RE>>>>OK : 計測を追加する(" + count + "件)(Interface)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("<<<<RE>>>>Nothing :計測を追加する(Interface)");
            }
        }

    }

    /**
     * <p>[概 要] 地気テーブルの差分更新をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void consinEChiki(DBConnection conn, DataSakuseiBO dbo) throws SQLException {

        // 削除
        EChikiDeleteReDAO deleteDao = new EChikiDeleteReDAO(getBusinessComponentContext(), dbo.getUserId());
        int count = deleteDao.delete(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("<<<<RE>>>>OK : 地気を削除する(" + count + "件)(Interface)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("<<<<RE>>>>Nothing :地気を削除する(Interface)");
            }
        }

        // 追加
        EChikiInsertReDAO insertDao = new EChikiInsertReDAO(getBusinessComponentContext(), dbo.getUserId());
        count = insertDao.insert(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("<<<<RE>>>>OK : 地気を追加する(" + count + "件)(Interface)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("<<<<RE>>>>Nothing :地気を追加する(Interface)");
            }
        }

    }

    /**
     * <p>[概 要] 装置階層情報管理テーブルの差分更新をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void consinESouciTree(DBConnection conn, DataSakuseiBO dbo) throws SQLException {

        // 削除
        ESouciTreeDeleteReDAO deleteDao = new ESouciTreeDeleteReDAO(getBusinessComponentContext(), dbo.getUserId());
        int count = deleteDao.delete(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("<<<<RE>>>>OK : 装置階層情報管理を削除する(" + count + "件)(Interface)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("<<<<RE>>>>Nothing :装置階層情報管理を削除する(Interface)");
            }
        }

        // 追加
        ESouciTreeInsertReDAO insertDao = new ESouciTreeInsertReDAO(getBusinessComponentContext(), dbo.getUserId());
        count = insertDao.insert(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("<<<<RE>>>>OK : 装置階層情報管理を追加する(" + count + "件)(Interface)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("<<<<RE>>>>Nothing :装置階層情報管理を追加する(Interface)");
            }
        }

    }

    /**
     * <p>[概 要] リレー制御テーブルの差分更新をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void consinERelay(DBConnection conn, DataSakuseiBO dbo) throws SQLException {

        // 削除
        ERelayDeleteReDAO deleteDao = new ERelayDeleteReDAO(getBusinessComponentContext(), dbo.getUserId());
        int count = deleteDao.delete(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("<<<<RE>>>>OK : リレー制御を削除する(" + count + "件)(Interface)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("<<<<RE>>>>Nothing :リレー制御を削除する(Interface)");
            }
        }

        // 追加
        ERelayInsertReDAO insertDao = new ERelayInsertReDAO(getBusinessComponentContext(), dbo.getUserId());
        count = insertDao.insert(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("<<<<RE>>>>OK : リレー制御を追加する(" + count + "件)(Interface)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("<<<<RE>>>>Nothing :リレー制御を追加する(Interface)");
            }
        }

    }

    /**
     * <p>[概 要] シリアル制御テーブルの差分更新をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void consinESerial(DBConnection conn, DataSakuseiBO dbo) throws SQLException {

        // 削除
        ESerialDeleteReDAO deleteDao = new ESerialDeleteReDAO(getBusinessComponentContext(), dbo.getUserId());
        int count = deleteDao.delete(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("<<<<RE>>>>OK : シリアル制御を削除する(" + count + "件)(Interface)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("<<<<RE>>>>Nothing :シリアル制御を削除する(Interface)");
            }
        }

        // 追加
        ESerialInsertReDAO insertDao = new ESerialInsertReDAO(getBusinessComponentContext(), dbo.getUserId());
        count = insertDao.insert(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("<<<<RE>>>>OK : シリアル制御を追加する(" + count + "件)(Interface)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("<<<<RE>>>>Nothing :シリアル制御を追加する(Interface)");
            }
        }

    }

    /**
     * <p>[概 要] センサー情報テーブルの差分更新をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void consinESensor(DBConnection conn, DataSakuseiBO dbo) throws SQLException {

        // 削除
        ESensorDeleteReDAO deleteDao = new ESensorDeleteReDAO(getBusinessComponentContext(), dbo.getUserId());
        int count = deleteDao.delete(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("<<<<RE>>>>OK : センサー情報を削除する(" + count + "件)(Interface)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("<<<<RE>>>>Nothing :センサー情報を削除する(Interface)");
            }
        }

        // 追加
        ESensorInsertReDAO insertDao = new ESensorInsertReDAO(getBusinessComponentContext(), dbo.getUserId());
        count = insertDao.insert(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("<<<<RE>>>>OK : センサー情報を追加する(" + count + "件)(Interface)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("<<<<RE>>>>Nothing :センサー情報を追加する(Interface)");
            }
        }

    }

    /**
     * <p>[概 要] マクロ警報テーブルの差分更新をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void consinEMacroKeiho(DBConnection conn, DataSakuseiBO dbo) throws SQLException {

        // 削除
        EMacroKeihoDeleteReDAO deleteDao = new EMacroKeihoDeleteReDAO(getBusinessComponentContext(), dbo.getUserId());
        int count = deleteDao.delete(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("<<<<RE>>>>OK : マクロ警報を削除する(" + count + "件)(Interface)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("<<<<RE>>>>Nothing :マクロ警報を削除する(Interface)");
            }
        }

        // 追加
        EMacroKeihoInsertReDAO insertDao = new EMacroKeihoInsertReDAO(getBusinessComponentContext(), dbo.getUserId());
        count = insertDao.insert(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("<<<<RE>>>>OK : マクロ警報を追加する(" + count + "件)(Interface)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("<<<<RE>>>>Nothing :マクロ警報を追加する(Interface)");
            }
        }

    }

    /**
     * <p>[概 要] マクロ警報条件テーブルの差分更新をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void consinEMacroKeihj(DBConnection conn, DataSakuseiBO dbo) throws SQLException {

        // 削除
        EMacroKeihjDeleteReDAO deleteDao = new EMacroKeihjDeleteReDAO(getBusinessComponentContext(), dbo.getUserId());
        int count = deleteDao.delete(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("<<<<RE>>>>OK : マクロ警報条件を削除する(" + count + "件)(Interface)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("<<<<RE>>>>Nothing :マクロ警報条件を削除する(Interface)");
            }
        }

        // 追加
        EMacroKeihjInsertReDAO insertDao = new EMacroKeihjInsertReDAO(getBusinessComponentContext(), dbo.getUserId());
        count = insertDao.insert(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("<<<<RE>>>>OK : マクロ警報条件を追加する(" + count + "件)(Interface)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("<<<<RE>>>>Nothing :マクロ警報条件を追加する(Interface)");
            }
        }

    }

    /**
     * <p>[概 要] ビル･フロア対応テーブルの差分更新をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void consinEBlfloorTaio(DBConnection conn, DataSakuseiBO dbo) throws SQLException {

        // 削除
        EBlfloorTaioDeleteReDAO deleteDao = new EBlfloorTaioDeleteReDAO(getBusinessComponentContext(), dbo.getUserId());
        int count = deleteDao.delete(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("<<<<RE>>>>OK : ビル･フロア対応を削除する(" + count + "件)(Interface)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("<<<<RE>>>>Nothing :ビル･フロア対応を削除する(Interface)");
            }
        }

        // 追加
        EBlfloorTaioInsertReDAO insertDao = new EBlfloorTaioInsertReDAO(getBusinessComponentContext(), dbo.getUserId());
        count = insertDao.insert(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("<<<<RE>>>>OK : ビル･フロア対応を追加する(" + count + "件)(Interface)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("<<<<RE>>>>Nothing :ビル･フロア対応を追加する(Interface)");
            }
        }

    }

    /**
     * <p>[概 要] 簡易RE収容情報の差分更新をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void consinEKannSyuu(DBConnection conn, DataSakuseiBO dbo) throws SQLException {

        // 削除
        EKanniSyuuDeleteReDAO deleteDao = new EKanniSyuuDeleteReDAO(getBusinessComponentContext(), dbo.getUserId());
        int count = deleteDao.delete(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("<<<<RE>>>>OK : 簡易RE収容情報を削除する(" + count + "件)(Interface)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("<<<<RE>>>>Nothing :簡易RE収容情報を削除する(Interface)");
            }
        }

        // 追加
        EKanniSyuuInsertReDAO insertDao = new EKanniSyuuInsertReDAO(getBusinessComponentContext(), dbo.getUserId());
        count = insertDao.insert(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("<<<<RE>>>>OK : 簡易RE収容情報を追加する(" + count + "件)(Interface)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("<<<<RE>>>>Nothing :簡易RE収容情報を追加する(Interface)");
            }
        }


    }

    /**
     * <p>[概 要] 設備運転状態テーブルの差分更新をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void mergeEUntenTm(DBConnection conn, DataSakuseiBO dbo) throws SQLException {

        EUntenTmUpdateReDAO mergeDao = new EUntenTmUpdateReDAO(getBusinessComponentContext(), dbo.getUserId());
        EUntenTmDeleteReDAO deleteDao = new EUntenTmDeleteReDAO(dbo.getUserId());
        EUntenTmDeletionOfSotiDeleteDAO deleteOfSotiDeleteDao = new EUntenTmDeletionOfSotiDeleteDAO(dbo.getUserId());

        // マージ
        int count = mergeDao.update(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("＠＠＠設備運転状態にマージOK : (" + count + "件)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("＊＊＊設備運転状態にマージなし");
            }
        }

        // 設備運転状態テーブル差分未存在データ削除処理
        count = deleteDao.delete(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("＠＠＠差分未存在のデータを設備運転状態より削除OK : (" + count + "件)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("＊＊＊差分未存在のデータを設備運転状態より削除なし");
            }
        }

        // 設備運転状態テーブル削除済装置データ削除処理
        count = deleteOfSotiDeleteDao.delete(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("＠＠＠削除済装置のデータを設備運転状態より削除OK : (" + count + "件)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("＊＊＊削除済装置のデータを設備運転状態より削除なし");
            }
        }

        // 差分の設備運転状態テーブル削除処理
        EsUntenTmDeleteReDAO esDeleteDao = new EsUntenTmDeleteReDAO(dbo.getUserId());
        count = esDeleteDao.delete(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("＠＠＠差分の設備運転状態に削除OK : (" + count + "件)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("＊＊＊差分の設備運転状態に削除なし");
            }
        }
    }

    /**
     * <p>[概 要] 蓄電池名称テーブルの差分更新をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void mergeEBattNm(DBConnection conn, DataSakuseiBO dbo) throws SQLException {

        EBattNmDeleteReDAO deleteDao = new EBattNmDeleteReDAO(getBusinessComponentContext(), dbo.getUserId());

        // 蓄電池名称テーブル削除処理
        int count = deleteDao.delete(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("＠＠＠蓄電池名称の削除OK : (" + count + "件)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("＊＊＊蓄電池名称の削除なし");
            }
        }

        EBattNmUpdateReDAO mergeDao = new EBattNmUpdateReDAO(getBusinessComponentContext(), dbo.getUserId());

        // マージ
        count = mergeDao.update(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("＠＠＠蓄電池名称にマージOK : (" + count + "件)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("＊＊＊蓄電池名称にマージなし");
            }
        }

        // 差分の蓄電池名称テーブル削除処理
        EsBattNmDeleteReDAO esDeleteDao = new EsBattNmDeleteReDAO(dbo.getUserId());
        count = esDeleteDao.delete(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("＠＠＠差分の蓄電池名称に削除OK : (" + count + "件)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("＊＊＊差分の蓄電池名称に削除なし");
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
}

/*
 * $Log: MonitorDataReflectReBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

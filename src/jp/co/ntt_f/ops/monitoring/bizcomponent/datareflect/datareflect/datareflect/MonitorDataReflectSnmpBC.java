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
 * <p>[概 要] SNMPの差分更新のビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class MonitorDataReflectSnmpBC extends AbstractMonitoringBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitorDataReflectSnmpBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(MonitorDataReflectSnmpBC.class);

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
    private static final String FUNCTION_NAME = "SNMP差分更新処理";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MonitorDataReflectSnmpBC(BusinessComponentContext context) {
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

            // 監視装置テーブルを差分更新します
            consinESoti(conn, dbo);

            // 監視装置状態管理テーブルを差分更新します
            consitESotiPosMng(conn, dbo);

            // ＳＮＭＰ装置・通信サーバ管理テーブルを差分更新します
            consinESnmpMed(conn, dbo);

            // ＳＮＭＰ装置運転状態テーブルを差分更新します
            consinESnmpOpe(conn, dbo);

            // 地気テーブルを差分更新します
            consinEChiki(conn, dbo);

            // 計測テーブルを差分更新します
            consinEKeiSoku(conn, dbo);

            // マクロ警報テーブルを差分更新します
            consinEMacroKeiho(conn, dbo);

            // マクロ警報条件テーブルを差分更新します
            consinEMacroKeihj(conn, dbo);

            // 簡易ＲＥ収容情報テーブルを差分更新します
            consinEKanniSyuu(conn, dbo);

            // ビル・フロア対応テーブルを差分更新します
            consinEBlfloorTaio(conn, dbo);

            // 設備運転状態を差分更新します
            mergeEUntenTm(conn, dbo);

            // 蓄電池名称を差分更新します
            mergeEBattNm(conn, dbo);

            if (MHH.isDebug()) {
                MHH.debug("＿▼" + FUNCTION_NAME + " 終了▼＿");
            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 監視装置を差分更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void consinESoti(DBConnection conn, DataSakuseiBO dbo) throws SQLException {

        ESotiUpdateSnmpDAO updateDao = new ESotiUpdateSnmpDAO(getBusinessComponentContext(), dbo.getUserId());

        // 検索（LOCK）
        ArrayList list = updateDao.select(conn, dbo);
        int count = 0;

        if (!list.isEmpty()) {
            // 履歴
            count = updateDao.update(conn, dbo);
        }

        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("<<<<SNMP>>>>OK : 監視装置を履歴する(" + count + "件)(Interface)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("<<<<SNMP>>>>Faild :監視装置を履歴する(Interface)");
            }
        }

        // 追加
        ESotiInsertSnmpDAO insertDao = new ESotiInsertSnmpDAO(getBusinessComponentContext(), dbo.getUserId());
        count = insertDao.insert(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("<<<<SNMP>>>>OK : 監視装置を追加する(" + count + "件)(Interface)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("<<<<SNMP>>>>Faild :監視装置を追加する(Interface)");
            }
        }
    }

    /**
     * <p>[概 要] 監視装置状態管理を差分更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void consitESotiPosMng(DBConnection conn, DataSakuseiBO dbo) throws SQLException {

        // 追加
        ESotiPosMngInsertSnmpDAO insertDao =
                new ESotiPosMngInsertSnmpDAO(getBusinessComponentContext(), dbo.getUserId());
        int count = insertDao.insert(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("<<<<SNMP>>>>OK : 監視装置状態管理を追加する(" + count + "件)(Interface)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("<<<<SNMP>>>>Faild :監視装置状態管理を追加する(Interface)");
            }
        }

        // 削除
        ESotiPosMngDeleteSnmpDAO deleteDao =
                new ESotiPosMngDeleteSnmpDAO(getBusinessComponentContext(), dbo.getUserId());
        count = deleteDao.delete(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("<<<<SNMP>>>>OK : 監視装置状態管理を削除する(" + count + "件)(Interface)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("<<<<SNMP>>>>Faild :監視装置状態管理を削除する(Interface)");
            }
        }
    }

    /**
     * <p>[概 要] ＳＮＭＰ装置・通信サーバ管理を差分更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void consinESnmpMed(DBConnection conn, DataSakuseiBO dbo) throws SQLException {

        // 追加
        ESnmpMedInsertSnmpDAO insertDao = new ESnmpMedInsertSnmpDAO(getBusinessComponentContext(), dbo.getUserId());
        int count = insertDao.insert(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("<<<<SNMP>>>>OK : ＳＮＭＰ装置・通信サーバ管理を追加する(" + count + "件)(Interface)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("<<<<SNMP>>>>Faild :ＳＮＭＰ装置・通信サーバ管理を追加する(Interface)");
            }
        }

        // 削除
        ESnmpMedDeleteSnmpDAO deleteDao =
                new ESnmpMedDeleteSnmpDAO(getBusinessComponentContext(), dbo.getUserId());

        count = deleteDao.delete(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("＠＠＠ＳＮＭＰ装置・通信サーバ管理を削除するOK : (" + count + "件)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("＊＊＊ＳＮＭＰ装置・通信サーバ管理を削除なし");
            }
        }
    }

    /**
     * <p>[概 要] ＳＮＭＰ装置運転状態を差分更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void consinESnmpOpe(DBConnection conn, DataSakuseiBO dbo) throws SQLException {

        // 削除
        ESnmpOpeDeleteSnmpDAO deleteDao = new ESnmpOpeDeleteSnmpDAO(getBusinessComponentContext(), dbo.getUserId());
        int count = deleteDao.delete(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("<<<<SNMP>>>>OK : ＳＮＭＰ装置運転状態を削除する(" + count + "件)(Interface)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("<<<<SNMP>>>>Faild :ＳＮＭＰ装置運転状態を削除する(Interface)");
            }
        }

        // 追加
        ESnmpOpeInsertSnmpDAO insertDao = new ESnmpOpeInsertSnmpDAO(getBusinessComponentContext(), dbo.getUserId());
        count = insertDao.insert(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("<<<<SNMP>>>>OK : ＳＮＭＰ装置運転状態を追加する(" + count + "件)(Interface)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("<<<<SNMP>>>>Faild :ＳＮＭＰ装置運転状態を追加する(Interface)");
            }
        }
    }

    /**
     * <p>[概 要] 地気テーブルを差分更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void consinEChiki(DBConnection conn, DataSakuseiBO dbo) throws SQLException {

        // 削除
        EChikiDeleteSnmpDAO deleteDao = new EChikiDeleteSnmpDAO(getBusinessComponentContext(), dbo.getUserId());
        int count = deleteDao.delete(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("<<<<SNMP>>>>OK : 地気を削除する(" + count + "件)(Interface)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("<<<<SNMP>>>>Faild :地気を削除する(Interface)");
            }
        }

        // 追加
        EChikiInsertSnmpDAO insertDao = new EChikiInsertSnmpDAO(getBusinessComponentContext(), dbo.getUserId());
        count = insertDao.insert(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("<<<<SNMP>>>>OK : 地気を追加する(" + count + "件)(Interface)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("<<<<SNMP>>>>Faild :地気を追加する(Interface)");
            }
        }
    }

    /**
     * <p>[概 要] 計測テーブルを差分更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void consinEKeiSoku(DBConnection conn, DataSakuseiBO dbo) throws SQLException {

        // 削除
        EKeiSokuDeleteSnmpDAO deleteDao = new EKeiSokuDeleteSnmpDAO(getBusinessComponentContext(), dbo.getUserId());
        int count = deleteDao.delete(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("<<<<SNMP>>>>OK : 計測を削除する(" + count + "件)(Interface)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("<<<<SNMP>>>>Faild :計測を削除する(Interface)");
            }
        }

        // 追加
        EKeiSokuInsertSnmpDAO insertDao = new EKeiSokuInsertSnmpDAO(getBusinessComponentContext(), dbo.getUserId());
        count = insertDao.insert(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("<<<<SNMP>>>>OK : 計測を追加する(" + count + "件)(Interface)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("<<<<SNMP>>>>Faild :計測を追加する(Interface)");
            }
        }
    }

    /**
     * <p>[概 要] マクロ警報を差分更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void consinEMacroKeiho(DBConnection conn, DataSakuseiBO dbo) throws SQLException {

        // 削除
        EMacroKeihoDeleteSnmpDAO deleteDao =
                new EMacroKeihoDeleteSnmpDAO(getBusinessComponentContext(), dbo.getUserId());
        int count = deleteDao.delete(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("<<<<SNMP>>>>OK : マクロ警報を削除する(" + count + "件)(Interface)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("<<<<SNMP>>>>Faild :マクロ警報を削除する(Interface)");
            }
        }

        // 追加
        EMacroKeihoInsertSnmpDAO insertDao =
                new EMacroKeihoInsertSnmpDAO(getBusinessComponentContext(), dbo.getUserId());
        count = insertDao.insert(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("<<<<SNMP>>>>OK : マクロ警報を追加する(" + count + "件)(Interface)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("<<<<SNMP>>>>Faild :マクロ警報を追加する(Interface)");
            }
        }
    }

    /**
     * <p>[概 要] マクロ警報条件を差分更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void consinEMacroKeihj(DBConnection conn, DataSakuseiBO dbo) throws SQLException {

        // 削除
        EMacroKeihjDeleteSnmpDAO deleteDao =
                new EMacroKeihjDeleteSnmpDAO(getBusinessComponentContext(), dbo.getUserId());
        int count = deleteDao.delete(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("<<<<SNMP>>>>OK : マクロ警報条件を削除する(" + count + "件)(Interface)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("<<<<SNMP>>>>Faild :マクロ警報条件を削除する(Interface)");
            }
        }

        // 追加
        EMacroKeihjInsertSnmpDAO insertDao =
                new EMacroKeihjInsertSnmpDAO(getBusinessComponentContext(), dbo.getUserId());
        count = insertDao.insert(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("<<<<SNMP>>>>OK : マクロ警報条件を追加する(" + count + "件)(Interface)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("<<<<SNMP>>>>Faild :マクロ警報条件を追加する(Interface)");
            }
        }
    }

    /**
     * <p>[概 要] 簡易ＲＥ収容情報テーブルを差分更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void consinEKanniSyuu(DBConnection conn, DataSakuseiBO dbo) throws SQLException {

        // 削除
        EKanniSyuuDeleteSnmpDAO deleteDao = new EKanniSyuuDeleteSnmpDAO(getBusinessComponentContext(), dbo.getUserId());
        int count = deleteDao.delete(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("<<<<SNMP>>>>OK : 簡易ＲＥ収容情報を削除する(" + count + "件)(Interface)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("<<<<SNMP>>>>Faild :簡易ＲＥ収容情報を削除する(Interface)");
            }
        }

        // 追加
        EKanniSyuuInsertSnmpDAO insertDao = new EKanniSyuuInsertSnmpDAO(getBusinessComponentContext(), dbo.getUserId());
        count = insertDao.insert(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("<<<<SNMP>>>>OK : 簡易ＲＥ収容情報を追加する(" + count + "件)(Interface)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("<<<<SNMP>>>>Faild :簡易ＲＥ収容情報を追加する(Interface)");
            }
        }
    }

    /**
     * <p>[概 要] ビル・フロア対応テーブルを差分更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void consinEBlfloorTaio(DBConnection conn, DataSakuseiBO dbo) throws SQLException {

        // 削除
        EBlfloorTaioDeleteSnmpDAO deleteDao =
                new EBlfloorTaioDeleteSnmpDAO(getBusinessComponentContext(), dbo.getUserId());
        int count = deleteDao.delete(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("<<<<SNMP>>>>OK : ビル・フロア対応を削除する(" + count + "件)(Interface)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("<<<<SNMP>>>>Faild :ビル・フロア対応を削除する(Interface)");
            }
        }

        // 追加
        EBlfloorTaioInsertSnmpDAO insertDao =
                new EBlfloorTaioInsertSnmpDAO(getBusinessComponentContext(), dbo.getUserId());
        count = insertDao.insert(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("<<<<SNMP>>>>OK : ビル・フロア対応を追加する(" + count + "件)(Interface)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("<<<<SNMP>>>>Faild :ビル・フロア対応を追加する(Interface)");
            }
        }
    }

    /**
     * <p>[概 要] 設備運転状態テーブルを差分更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void mergeEUntenTm(DBConnection conn, DataSakuseiBO dbo) throws SQLException {

        EUntenTmUpdateSnmpDAO mergeDao = new EUntenTmUpdateSnmpDAO(getBusinessComponentContext(), dbo.getUserId());
        EUntenTmDeleteSnmpDAO deleteDao = new EUntenTmDeleteSnmpDAO(dbo.getUserId());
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
        EsUntenTmDeleteSnmpDAO esDeleteDao = new EsUntenTmDeleteSnmpDAO(dbo.getUserId());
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
     * <p>[概 要] 蓄電池名称テーブルを差分更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void mergeEBattNm(DBConnection conn, DataSakuseiBO dbo) throws SQLException {

        EBattNmDeleteSnmpDAO deleteDao = new EBattNmDeleteSnmpDAO(getBusinessComponentContext(), dbo.getUserId());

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

        EBattNmUpdateSnmpDAO mergeDao = new EBattNmUpdateSnmpDAO(getBusinessComponentContext(), dbo.getUserId());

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
        EsBattNmDeleteSnmpDAO esDeleteDao = new EsBattNmDeleteSnmpDAO(dbo.getUserId());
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
 * $Log: MonitorDataReflectSnmpBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

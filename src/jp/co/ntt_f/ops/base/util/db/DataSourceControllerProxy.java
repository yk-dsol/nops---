package jp.co.ntt_f.ops.base.util.db;

import java.lang.reflect.Method;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;

// III-V1-5-1 追加行
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.common.constants.ServiceStateConstants;
import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;

/**
 * <p>[概 要] データソースをコントロールするプロキシクラスです。</p>
 * <p>[詳 細] 業務側がコネクションを取得する場合に使用します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8</p>
 * <p>[履 歴] 2017/06/21 III-V1-5-1 変更</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.9 $</p>
 * @author 広瀬 直之
 * @author 2017/06/21 田頭 翼 III-V1-5-1 変更
 */
public final class DataSourceControllerProxy implements IDataSourceController {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DataSourceControllerProxy.java,v 1.9 2017/06/28 04:11:38 t.tagashira Exp $";

    /**
     * パラメータ情報のキー(クラス名)です。
     */
    private static final String CLASSNAME = "CLASSNAME";

    /**
     * メソッド名です。
     */
    private static final String METHODNAME = "getInstance";

    /**
     * DataSourceControllerProxy クラス変数です。
     */
    private static DataSourceControllerProxy instance = new DataSourceControllerProxy();

    /**
     * パラメータ情報格納変数です。
     */
    private Map paramInfo;

    /**
     * データソースコントローラ格納変数です。
     */
    private IDataSourceController dsController;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private DataSourceControllerProxy() {
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] DataSourceControllerProxyInitFin から呼び出だされます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param args 初期処理に必要なパラメータを格納した Hashtable
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    public void initialize(Hashtable args) throws ComwareAppInitFinException {
        paramInfo = new HashMap(args);
        Class cls = null;
        dsController = null;
        Method method = null;
        try {
            cls = Class.forName((String)paramInfo.get(CLASSNAME));
            method = cls.getMethod(METHODNAME, null);
            dsController = (IDataSourceController)method.invoke(null, null);
        } catch (Exception e) {
            throw new ComwareAppInitFinException(e, e.getMessage());
        }
    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] DataSourceControllerProxyInitFin から呼び出だされます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param args 終了処理に必要なパラメータを格納した Hashtable
     * @throws ComwareAppInitFinException 終了処理に失敗した場合
     */
    public void terminate(Hashtable args) throws ComwareAppInitFinException {
    }

    /**
     * <p>[概 要] セカンダリデータソースの初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    public void startSecondary() throws ComwareAppInitFinException {
        dsController.startSecondary();
    }

    /**
     * <p>[概 要] セカンダリデータソースの終了処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @throws ComwareAppInitFinException 終了処理に失敗した場合
     */
    public void endSecondary() throws ComwareAppInitFinException {
        dsController.endSecondary();
    }

    /**
     * <p>[概 要] コネクションを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] コネクションを取得できない場合は、
     *            InitFin.xml で指定された RETRYCOUNT - 1 分再試行しますが、
     *            それでもなお取得できない場合は null を返します。</p>
     * @param opcSbtCd 東西 OPC 識別 CD
     * @return DBConnection オブジェクト
     * @throws SQLException データベースアクセスエラーの場合
     */
    public DBConnection getDBConnection(int opcSbtCd) throws SQLException {
        return dsController.getDBConnection(opcSbtCd);
    }

    /**
     * <p>[概 要] プライマリのコネクションを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return DBConnection オブジェクト
     * @throws SQLException データベースアクセスエラーの場合
     */
    public DBConnection getPrimaryDBConnection() throws SQLException {
        return dsController.getPrimaryDBConnection();
    }

    /**
     * <p>[概 要] セカンダリのコネクションを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return DBConnection オブジェクト
     * @throws SQLException データベースアクセスエラーの場合
     */
    public DBConnection getSecondaryDBConnection() throws SQLException {
        return dsController.getSecondaryDBConnection();
    }

    /**
     * <p>[概 要] プライマリ東西 OPC 識別 CD を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西 OPC 識別 CD
     */
    public int getPrimaryOpcSbtCd() {
        return dsController.getPrimaryOpcSbtCd();
    }

    /**
     * <p>[概 要] セカンダリ東西 OPC 識別 CD を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西 OPC 識別 CD
     */
    public int getSecondaryOpcSbtCd() {
        return dsController.getSecondaryOpcSbtCd();
    }

    // III-V1-5-1 削除開始
    ///**
    // * <p>[概 要] 東西のDBLink名 を取得します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @return 東西のDBLink名
    // */
    //public String getEastAndWestDbLinkName() {
    //    return dsController.getEastAndWestDbLinkName();
    //}
    // III-V1-5-1 削除終了

    /**
     * <p>[概 要] プライマリスキーマ名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return プライマリスキーマ名
     */
    public String getPrimarySchema() {
        return dsController.getPrimarySchema();
    }

    /**
     * <p>[概 要] セカンダリスキーマ名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return セカンダリスキーマ名
     */
    public String getSecondarySchema() {
        return dsController.getSecondarySchema();
    }

    /**
     * <p>[概 要] DataSourceControllerProxy オブジェクトを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return DataSourceControllerProxy オブジェクト
     */
    public static DataSourceControllerProxy getInstance() {
        return instance;
    }

    // III-V1-5-1 追加開始
    /**
     * <p>[概 要] 東側スキーマに接続するためのDBLink名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東のDBLink名
     */
    public String getEastDbLinkName() {
        return dsController.getEastDbLinkName();
    }

    /**
     * <p>[概 要] 西側スキーマに接続するためのDBLink名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 西のDBLink名
     */
    public String getWestDbLinkName() {
        return dsController.getWestDbLinkName();
    }

    /**
     * <p>[概 要] 東西OPC識別CDに対応するDBLink名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param opcSbtCd 東西 OPC 識別 CD
     * @return 東側スキーマまたは西側スキーマに接続するためのDBLink名
     * @throws EscapeBusinessComponentException 東西OPC識別コードが1又は2以外
     * @throws IllegalStateException まだ初期処理が実行されていない場合
     */
    public String getDbLinkName(int opcSbtCd) throws EscapeBusinessComponentException {
        return dsController.getDbLinkName(opcSbtCd);
    }
    // III-V1-5-1 追加終了
}

/*
 * $Log: DataSourceControllerProxy.java,v $
 * Revision 1.9  2017/06/28 04:11:38  t.tagashira
 * 製造レビュー＿コメント票（様式）V4 - DBLinkを2つにする対応.xls No2の対応
 *
 */

package jp.co.ntt_f.ops.switchsiteclient.base.util.db;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;

import java.lang.reflect.Method;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;

/**
 * <p>[概 要] データソースをコントロールするプロキシクラスです。</p>
 * <p>[詳 細] 業務側がコネクションを取得する場合に使用します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2017/05/11 III-V1-5-1 新規</p>
 * <p>Copyright(c) 2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 2017/05/11 土屋 裕児 初版
 */
public final class DataSourceControllerProxy implements IDataSourceController {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DataSourceControllerProxy.java,v 1.2 2017/06/14 04:42:09 y-tuchiya Exp $";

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
     * <p>[履 歴] 2017/05/11 III-V1-5-1 新規</p>
     */
    private DataSourceControllerProxy() {
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] DataSourceControllerProxyInitFin から呼び出だされます。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/05/11 III-V1-5-1 新規</p>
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
     * <p>[履 歴] 2017/05/11 III-V1-5-1 新規</p>
     * @param args 終了処理に必要なパラメータを格納した Hashtable
     * @throws ComwareAppInitFinException 終了処理に失敗した場合
     */
    public void terminate(Hashtable args) throws ComwareAppInitFinException {
    }

    /**
     * <p>[概 要] 現用サイトのコネクションを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/05/11 III-V1-5-1 新規</p>
     * @return DBConnection オブジェクト
     * @throws SQLException データベースアクセスエラーの場合
     */
    public DBConnection getGenyouDBConnection() throws SQLException {
        return dsController.getGenyouDBConnection();
    }

    /**
     * <p>[概 要] 予備サイトのコネクションを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/05/11 III-V1-5-1 新規</p>
     * @return DBConnection オブジェクト
     * @throws SQLException データベースアクセスエラーの場合
     */
    public DBConnection getYobiDBConnection() throws SQLException {
        return dsController.getYobiDBConnection();
    }
    
    /**
     * <p>[概 要] DataSourceControllerProxy オブジェクトを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/05/11 III-V1-5-1 新規</p>
     * @return DataSourceControllerProxy オブジェクト
     */
    public static DataSourceControllerProxy getInstance() {
        return instance;
    }

    /**
     * <p>[概 要] 現用データソースからコネクション取得可能であるか調べる。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/05/11 III-V1-5-1 新規</p>
     * @return コネクション取得が可能の場合は true、そうでない場合は false
     */
    public boolean canGenyouDataSource() {
        return dsController.canGenyouDataSource();
    }

    /**
     * <p>[概 要] 予備データソースからコネクション取得可能であるか調べる。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/05/11 III-V1-5-1 新規</p>
     * @return コネクション取得が可能の場合は true、そうでない場合は false
     */
    public boolean canYobiDataSource() {
        return dsController.canYobiDataSource();
    }
}

/*
 * $Log: DataSourceControllerProxy.java,v $
 * Revision 1.2  2017/06/14 04:42:09  y-tuchiya
 * III-V1-5-1 サイト切替切戻機能 コメント反映(ログ、ダイアログは除く)
 *
 */

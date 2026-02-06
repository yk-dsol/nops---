package jp.co.ntt_f.ops.switchsiteclient.base.util.db;

import jp.co.ntt_f.ops.base.util.db.DBConnection;

import java.sql.SQLException;

/**
 * <p>[概 要] データアクセスオブジェクトインターフェイスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2017/05/11 III-V1-5-1 新規</p>
 * <p>Copyright(c) 2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 2017/05/11 土屋 裕児 初版
 */
public interface IDataSourceController {

    /**
     * 履歴情報格納変数です。
     */
    static final String rcsid = "$Id: IDataSourceController.java,v 1.2 2017/06/14 04:42:09 y-tuchiya Exp $";
    
    /**
     * <p>[概 要] 現用サイトのコネクションを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/05/11 III-V1-5-1 新規</p>
     * @return DBConnection オブジェクト
     * @throws SQLException データベースアクセスエラーの場合
     */
    DBConnection getGenyouDBConnection() throws SQLException;

    /**
     * <p>[概 要] 予備サイトのコネクションを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/05/11 III-V1-5-1 新規</p>
     * @return DBConnection オブジェクト
     * @throws SQLException データベースアクセスエラーの場合
     */
    DBConnection getYobiDBConnection() throws SQLException;
    
    /**
     * <p>[概 要] 現用サイトのDBコネクションの取得可否を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/05/11 III-V1-5-1 新規</p>
     * @return boolean DBコネクションの取得可否 true:取得可, false:取得不可
     */
    public boolean canGenyouDataSource();
    
    /**
     * <p>[概 要] 予備サイトのDBコネクションの取得可否を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/05/11 III-V1-5-1 新規</p>
     * @return boolean DBコネクションの取得可否 true:取得可, false:取得不可
     */
    public boolean canYobiDataSource();

    
}

/*
 * $Log: IDataSourceController.java,v $
 * Revision 1.2  2017/06/14 04:42:09  y-tuchiya
 * III-V1-5-1 サイト切替切戻機能 コメント反映(ログ、ダイアログは除く)
 *
 */

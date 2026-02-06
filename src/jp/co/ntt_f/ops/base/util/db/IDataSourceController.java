package jp.co.ntt_f.ops.base.util.db;

import java.sql.SQLException;

//III-V1-5-1 追加行
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;

/**
 * <p>[概 要] データアクセスオブジェクトインターフェイスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2017/06/21 III-V1-5-1 変更</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.7 $</p>
 * @author 広瀬 直之
 * @author 2017/06/21 田頭 翼 III-V1-5-1 変更
 */
public interface IDataSourceController {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IDataSourceController.java,v 1.7 2017/06/28 04:56:45 t.tagashira Exp $";

    /**
     * <p>[概 要] コネクションを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param opcSbtCd 東西 OPC 識別 CD
     * @return DBConnection オブジェクト
     * @throws SQLException データベースアクセスエラーの場合
     */
    DBConnection getDBConnection(int opcSbtCd) throws SQLException;

    /**
     * <p>[概 要] プライマリのコネクションを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return DBConnection オブジェクト
     * @throws SQLException データベースアクセスエラーの場合
     */
    DBConnection getPrimaryDBConnection() throws SQLException;

    /**
     * <p>[概 要] セカンダリのコネクションを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return DBConnection オブジェクト
     * @throws SQLException データベースアクセスエラーの場合
     */
    DBConnection getSecondaryDBConnection() throws SQLException;

    /**
     * <p>[概 要] プライマリ東西 OPC 識別 CD を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西 OPC 識別 CD
     */
    int getPrimaryOpcSbtCd();

    /**
     * <p>[概 要] セカンダリ東西 OPC 識別 CD を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西 OPC 識別 CD
     */
    int getSecondaryOpcSbtCd();

    /**
     * <p>[概 要] 東西のDBLink名 を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西のDBLink名
     */
    // III-V1-5-1 削除行
    //String getEastAndWestDbLinkName();

    // III-V1-5-1 追加開始
    /**
     * <p>[概 要] 東側スキーマに接続するためのDBLink名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東のDBLink名
     */
    String getEastDbLinkName();

    /**
     * <p>[概 要] 西側スキーマに接続するためのDBLink名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 西のDBLink名
     */
    String getWestDbLinkName();

    /**
     * <p>[概 要] 東西OPC識別CDに対応するDBLink名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param opcSbtCd 東西 OPC 識別 CD
     * @return 東側スキーマまたは西側スキーマに接続するためのDBLink名
     * @throws EscapeBusinessComponentException 東西OPC識別コードが1又は2以外
     */
    public String getDbLinkName(int opcSbtCd) throws EscapeBusinessComponentException;
    // III-V1-5-1 追加終了

    /**
     * <p>[概 要] プライマリスキーマ名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return プライマリスキーマ名
     */
    String getPrimarySchema();

    /**
     * <p>[概 要] セカンダリスキーマ名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return セカンダリスキーマ名
     */
    String getSecondarySchema();

    /**
     * <p>[概 要] セカンダリデータソースの初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    void startSecondary() throws ComwareAppInitFinException;

    /**
     * <p>[概 要] セカンダリデータソースの終了処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @throws ComwareAppInitFinException 終了処理に失敗した場合
     */
    void endSecondary() throws ComwareAppInitFinException;

}

/*
 * $Log: IDataSourceController.java,v $
 * Revision 1.7  2017/06/28 04:56:45  t.tagashira
 * 製造レビュー＿コメント票（様式）V4 - DBLinkを2つにする対応.xls No24の対応
 *
 */

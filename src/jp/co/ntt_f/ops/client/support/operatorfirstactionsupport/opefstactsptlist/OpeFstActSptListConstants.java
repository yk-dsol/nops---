package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.opefstactsptlist;

/**
 * <p>[概 要] オペレータ初動サポート一覧画面用定数定義クラスです</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] </p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2008/02/15 v3_2-35 新規</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/02/15 胡 佳平 初版
 */
public class OpeFstActSptListConstants {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeFstActSptListConstants.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";
    /**
     *  TreeViewで対応分類一覧_メニューの編集「削除」、コンテキストメニューの削除を選択された場合のメッセージＩＤです。
     */
    public static final String TREE_SAKUJO_TAIOU_MSGID = "CM01001";
    /**
     *  TreeViewでアラーム一覧_メニューの編集「削除」、コンテキストメニューの削除を選択された場合のメッセージＩＤです。
     */
    public static final String TREE_SAKUJO_ALARM_MSGID = "CM01002";
    /**
     *  TreeViewで簡易しきい値一覧_メニューの編集「削除」、コンテキストメニューの削除を選択された場合のメッセージＩＤです。
     */
    public static final String TREE_SAKUJO_KANNI_MSGID = "CM01003";
    /**
     * スプレッドシートで対応分類一覧_メニューの編集「削除」、コンテキストメニューの削除を選択された場合のメッセージＩＤです。
     */
    public static final String SHEET_SAKUJO_TAIOU_MSGID = "CM01001";
    /**
     *  スプレッドシートでアラーム一覧_メニューの編集「削除」、コンテキストメニューの削除を選択された場合のメッセージＩＤです。
     */
    public static final String SHEET_SAKUJO_ALARM_MSGID = "CM01002";
    /**
     *  スプレッドシートで簡易しきい値一覧_メニューの編集「削除」、コンテキストメニューの削除を選択された場合のメッセージＩＤです。
     */
    public static final String SHEET_SAKUJO_KANNI_MSGID = "CM01003";
    /**
     * スプレッドシートで対応分類条件一覧_メニューの編集「削除」、コンテキストメニューの削除を選択された場合のメッセージＩＤです。
     */
    public static final String SHEET_JOUKEN_SAKUJO_TAIOU_MSGID = "CM01004";
    /**
     *  スプレッドシートでアラーム条件一覧_メニューの編集「削除」、コンテキストメニューの削除を選択された場合のメッセージＩＤです。
     */
    public static final String SHEET_JOUKEN_SAKUJO_ALARM_MSGID = "CM01005";
    /**
     *  スプレッドシートで簡易しきい値条件一覧_メニューの編集「削除」、コンテキストメニューの削除を選択された場合のメッセージＩＤです。
     */
    public static final String SHEET_JOUKEN_SAKUJO_KANNI_MSGID = "CM01003";

    /**
     *  TreeViewでメニューの編集「削除」、コンテキストメニューの削除を選択された場合の状態です。
     */
    public static final int DIALOG_TREE_SAKUJO = 1;
    /**
     *  スプレッドシートでメニューの編集「削除」、コンテキストメニューの削除を選択された場合の状態です。
     */
    public static final int DIALOG_SHEET_SAKUJO = 2;
    /**
     * 変更前に戻るの場合
     */
    public static final int DIALOG_LIST_RETURN = 10;
    /**
     * 検索削除済みエラーの場合
     */
    public static final int DIALOG_LIST_SRCH_RES_EXISTERR = 11;
    /**
     * 削除済みエラーの場合
     */
    public static final int DIALOG_LIST_DEL_RES_EXISTERR = 12;
    /**
     * 何もしない
     */
    public static final int DIALOG_DO_NOTHING = 0;
    /**
     * 画面閉じる
     */
    public static final int DIALOG_GAME_CLOSE = 99;
    /**
     * treeのルートノード選択の場合
     */
    public static final int STEP_ROOT = 0;
    /**
     * 対応分類テーブル表示の場合
     */
    public static final int STEP_TAIOUBUNRUI = 1;
    /**
     * 対応分類条件テーブル表示の場合
     */
    public static final int STEP_TAIOUBUNRUICOND = 2;
    /**
     * アラームテーブル表示の場合
     */
    public static final int STEP_NOTICEINFO = 3;
    /**
     * アラーム条件テーブル表示の場合
     */
    public static final int STEP_NOTICEINFOCOND = 4;
    /**
     * 簡易しきい値テーブル表示の場合
     */
    public static final int STEP_KANNITHRHLD = 5;
    /**
     * 簡易しきい値テーブル表示の場合
     */
    public static final int STEP_KANNITHRHLDCOND = 6;
    /**
     * 普通検索処理
     */
    public static final int SRCH_NORMAL = 0;
    /**
     * 最新に更新処理
     */
    public static final int SRCH_RENEW = 1;
    /**
     * 選択OPC更新処理
     */
    public static final int SRCH_OPC = 2;
    /**
     * 初期検索処理
     */
    public static final int SRCH_INIT = 3;
    /**
     * ツリー選択の場合
     */
    public static final int SELECT_TREE = 1;
    /**
     * テーブル選択の場合
     */
    public static final int SELECT_TABLE = 2;
}

/*
 * $Log: OpeFstActSptListConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */


package jp.co.ntt_f.ops.switchsiteclient.base.util;

/**
 * <p>[概 要] サイト切替切戻処理のパラメータ取得用のインターフェース。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2017/06/02 III-V1-5-1 新規。
 *            2021/07/14 III-V2-3 変更。</p>
 * <p>Copyright(c) 2017,2021 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 2017/06/02 土屋 裕児
 * @author 2021/07/14 鈴木 蒼也 III-V2-3 変更
 */
public interface ISwitchSiteParam {
    
    /**
     * 履歴情報格納変数です。
     */
    static final String rcsid = "$Id: ISwitchSiteParam.java,v 1.3 2017/07/24 07:54:01 y-tuchiya Exp $";
    
    /**
     * ホスト名を取得するためのキー。
     */
    public static final String HOST = "_HOST";

    /**
     * IPアドレスを取得するためのキー。
     */
    public static final String IP_ADDRESS = "_IP_ADDRESS";
    
    /**
     * ポート番号を取得するためのキー。
     */
    public static final String PORT = "_PORT";
    
    /**
     * ユーザを取得するためのキー。
     */
    public static final String USER = "_USER";
    
    /**
     * パスワードを取得するためのキー。
     */
    public static final String PASSWORD = "_PASSWORD";
    
    /**
     * コマンド実行、実行結果確リトライ時の待ち間隔(ミリ秒)を取得するためのキー。
     */
    public static final String RETRY_INTERVAL = "RETRY_INTERVAL";

    /**
     * コマンド実行、実行結果確リトライ回数を取得するためのキー。
     */
    public static final String RETRY_COUNT = "RETRY_COUNT";
    
    /**
     * コマンド実行結果の終了確認用の文字列を取得するためのキー。
     */
    public static final String PROMPT = "_PROMPT";
    
    // III-V2-3 追加開始
    /**
     * CEルータ閉塞～解放までのスリープ時間を取得するためのキー。
     */
    public static final String SLEEP_COUNT = "SLEEP_COUNT";
    // III-V2-3 追加終了
    
}

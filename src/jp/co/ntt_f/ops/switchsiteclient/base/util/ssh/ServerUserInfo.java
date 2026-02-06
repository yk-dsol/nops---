package jp.co.ntt_f.ops.switchsiteclient.base.util.ssh;

/**
 * <p>[概 要] パスワードの格納用クラス。</p>
 * <p>[詳 細] 特にありません。<br>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2017/06/01 III-V1-5-1 新規。</p>
 * <p>Copyright(c) 2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 2017/06/01 土屋 裕児 初版
 */
public class ServerUserInfo {
    
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ServerUserInfo.java,v 1.3 2017/07/24 07:54:01 y-tuchiya Exp $";
    
    /**
     * 接続先サーバのホスト名またはIPアドレス。
     */
    private String host;
    
    /**
     * 接続先サーバのポート番号。
     */
    private int port;
    
    /**
     * アカウント名。
     */
    private String user;
    
    /**
     * パスワード。
     */
    private String password;
    
    /**
     * コマンド実行、実行結果取得時の結果確認回数。
     * maxRretryCount × retryIntervalがコマンド実行、実行結果確認の最大待ち時間となる。
     */
    private int maxRetryCount = 0;
    
    /**
     * コマンド実行、実行結果取得時の結果確認間隔。
     * maxRretryCount × retryIntervalがコマンド実行、実行結果確認の最大待ち時間となる。
     */
    private long retryInterval = 0;

    /**
     * <p>[概 要] 接続先サーバのホスト名またはIPアドレスを返す。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/01 III-V1-5-1 新規</p>
     * @return host 接続先サーバのホスト名またはIPアドレス
     */
    public String getHost() {
        return host;
    }

    /**
     * <p>[概 要] 接続先サーバのホスト名またはIPアドレスを設定する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/01 III-V1-5-1 新規</p>
     * @param host 接続先サーバのホスト名またはIPアドレス
     */
    public void setHost(String host) {
        this.host = host;
    }

    /**
     * <p>[概 要] 接続先サーバのポート番号を返す。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/01 III-V1-5-1 新規</p>
     * @return port 接続先サーバのポート番号
     */
    public int getPort() {
        return port;
    }

    /**
     * <p>[概 要] 接続先サーバのポート番号を設定する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/01 III-V1-5-1 新規</p>
     * @param port 接続先サーバのポート番号
     */
    public void setPort(int port) {
        this.port = port;
    }

    /**
     * <p>[概 要] アカウント名を返す。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/01 III-V1-5-1 新規</p>
     * @return user アカウント名
     */
    public String getUser() {
        return user;
    }

    /**
     * <p>[概 要] アカウント名を設定する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/01 III-V1-5-1 新規</p>
     * @param user アカウント名
     */
    public void setUser(String user) {
        this.user = user;
    }

    /**
     * <p>[概 要] パスワードを返す。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/01 III-V1-5-1 新規</p>
     * @return password パスワード
     */
    public String getPassword() {
        return password;
    }

    /**
     * <p>[概 要] パスワードを設定する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/01 III-V1-5-1 新規</p>
     * @param password パスワード
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * <p>[概 要] コマンド実行、実行結果取得時の結果確認回数を返す。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/01 III-V1-5-1 新規</p>
     * @return maxRetryCount コマンド実行、実行結果取得時の結果確認回数
     */
    public int getMaxRetryCount() {
        return maxRetryCount;
    }

    /**
     * <p>[概 要] コマンド実行、実行結果取得時の結果確認回数を設定する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/01 III-V1-5-1 新規</p>
     * @param maxRetryCount コマンド実行、実行結果取得時の結果確認回数
     */
    public void setMaxRetryCount(int maxRetryCount) {
        this.maxRetryCount = maxRetryCount;
    }

    /**
     * <p>[概 要] コマンド実行、実行結果取得時の結果確認間隔を返す。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/01 III-V1-5-1 新規</p>
     * @return retryInterval コマンド実行、実行結果取得時の結果確認間隔
     */
    public long getRetryInterval() {
        return retryInterval;
    }

    /**
     * <p>[概 要] コマンド実行、実行結果取得時の結果確認間隔を設定する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/01 III-V1-5-1 新規</p>
     * @param retryInterval コマンド実行、実行結果取得時の結果確認間隔
     */
    public void setRetryInterval(long retryInterval) {
        this.retryInterval = retryInterval;
    }
    
    /**
     * <p>[概 要] ServerUserInfoの格納パラメータを返す。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/01 III-V1-5-1 新規</p>
     * @return String Dtoのパラメータ文字列
     */
    public String toString() {
        
        StringBuffer strBuf = new StringBuffer();
        
        strBuf.append("host = ").append(this.host);
        strBuf.append(", port = ").append(this.port);
        strBuf.append(", user = ").append(this.user);
        strBuf.append(", maxRetryCount = ").append(this.maxRetryCount);
        strBuf.append(", retryInterval = ").append(this.retryInterval);
        
        return strBuf.toString();
        
    }
    
}

/*
 * $Log: ServerUserInfo.java,v $
 * Revision 1.3  2017/07/24 07:54:01  y-tuchiya
 * SSH(JSch⇒Ganymed)への変更対応
 *
 * Revision 1.2  2017/06/14 04:42:11  y-tuchiya
 * III-V1-5-1 サイト切替切戻機能 コメント反映(ログ、ダイアログは除く)
 *
 */
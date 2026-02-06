package jp.co.ntt_f.ops.switchsiteclient.base.util.ssh;

import ch.ethz.ssh2.Connection;
import ch.ethz.ssh2.Session;
import ch.ethz.ssh2.StreamGobbler;

import jp.co.ntt_f.ops.switchsiteclient.base.log.LogHelperWrapper;
import jp.co.ntt_f.ops.switchsiteclient.support.general.switchsite.SwitchSiteCL;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PushbackInputStream;
import java.util.List;

/**
 * <p>[概 要] SSH接続によるコマンド実行用クラスです。</p>
 * <p>[詳 細] インスタンス時のパラメータでサーバに接続し、<br>
 *           コマンドの事項結果をリスト(改行コードで分割した文字列)で返す<br>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2017/07/22 III-V1-5-1 新規</p>
 * <p>Copyright(c) 2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.4 $</p>
 * @author 2017/07/22 土屋 裕児 初版
 */
public class Ganymed_SSH2_Controller {
    
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: Ganymed_SSH2_Controller.java,v 1.4 2017/07/25 00:28:58 y-tuchiya Exp $";
    
    /**
     * 改行コード(CR)。
     */
    final private static char CR = '\r';
    
    /**
     * 改行コード(LF)。
     */
    final private static char LF = '\n';
    
    /**
     * SSH接続時の情報Dto。
     */
    ServerUserInfo userInfo;
    
    /**
     * 接続先サーバのホスト名またはIPアドレス。
     */
    private String host;
    
    /**
     * 接続先サーバのポート番号。
     */
    private int port = 0;
    
    /**
     * アカウント名。
     */
    private String user;
    
    /**
     * ログインの際にパスワード等を格納したユーザー情報。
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
     * コマンドの区切り文字リスト(コマンドの実行終了を判断するための文字列リスト)。
     */
    private List prompt;
    
    /**
     * SSHコネクション。
     */
    private Connection conn;

    /**
     * SSHセッション。
     */
    Session sess;
    
    /**
     * コマンドの送信用アウトプットストリーム。
     */
    OutputStream out;
    
    /**
     * コマンドの実行結果取得用インプットストリーム。
     */
    InputStream in;
    
    /**
     * コマンドの実行結果(ERROR)取得用インプットストリーム。
     */
    InputStream err;
    
    /**
     * コマンドの実行結果取得用インプットストリーム。
     */
    PushbackInputStream pbis;
    
    /**
     * コマンドの実行結果(ERROR)取得用インプットストリーム。
     */
    PushbackInputStream errPbis;
    
    /**
     * ログ出力用インスタンス
     */
    protected final LogHelperWrapper logHelper = new LogHelperWrapper();
    
    /**
     * <p>[概 要] コンストラクタ。</p>
     * <p>[詳 細] SSHのアクセス情報を取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/07/22 III-V1-5-1 新規</p>
     * @param userInfo SSH接続時の情報Dto
     * @param prompt コマンドの区切り文字リスト(コマンドの実行終了を判断するための文字列リスト)
     */
    public Ganymed_SSH2_Controller(ServerUserInfo userInfo, List prompt) {
        this.userInfo = userInfo;
        this.prompt = prompt;
    }
    
    /**
     * <p>[概 要] SSHの接続処理。</p>
     * <p>[詳 細] コンストラクタの引数からパラメータを取り出し、対象サーバにSSH接続を行う。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/07/22 III-V1-5-1 新規</p>
     * @return boolean 接続処理の結果 true:成功, false:失敗
     */
    public boolean getConnect() {

        try {
            
            // パラメータ取得
            setParam();
            
            // SSH接続を行い接続できない場合は、ログ出力(スローした例外を出力)して処理を失敗とする。
            conn = new Connection(host);
            conn.connect();
            if (!conn.authenticateWithPassword(user, password)) {
                throw new IllegalArgumentException("Authentification failed : " + userInfo.toString());
            }

            // SSHのセッションを確立して、コマンド送信、実行結果取得、実行失敗時の結果取得用のストリームを取得する。
            sess = conn.openSession();
            try {

                sess.requestDumbPTY();
                sess.startShell();

                out = sess.getStdin();
                in = sess.getStdout();
                err = sess.getStderr();

                pbis = new PushbackInputStream(new StreamGobbler(in));
                errPbis = new PushbackInputStream(new StreamGobbler(err));

                // 接続(ログイン)した際に出力されたメッセージを読み飛ばす。
                readTillPrompt(pbis);

            } catch (Exception e) {
                logHelper.writeErrorLog(SwitchSiteCL.functionName, "LY00019", new String[] {userInfo.toString()}, e);
                return false;
            }
        } catch (IllegalArgumentException e) {
            logHelper.writeErrorLog(SwitchSiteCL.functionName, "LY00020", e);
            return false;
        } catch (Exception e) {
            logHelper.writeErrorLog(SwitchSiteCL.functionName, "LY00019", new String[] {userInfo.toString()}, e);
            return false;
        }
        
        return true;
    }
    
    /**
     * <p>[概 要] パラメータ設定。</p>
     * <p>[詳 細] パラメータの設及びチェック処理を行う。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/07/22 III-V1-5-1 新規</p>
     */
    private void setParam() {
        
        host = userInfo.getHost();
        port = userInfo.getPort();
        user = userInfo.getUser();
        password = userInfo.getPassword();
        maxRetryCount = userInfo.getMaxRetryCount();
        retryInterval = userInfo.getRetryInterval();

        checkParam();
    }
    
    /**
     * <p>[概 要] パラメータ確認。</p>
     * <p>[詳 細] パラメータ(接続情報)に問題ある場合は例外をスロー。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/07/22 III-V1-5-1 新規</p>
     */
    private void checkParam() {

        if (host == null || port == 0 || user == null || userInfo == null || password == null) {
            throw new IllegalArgumentException("parameter error : " + userInfo.toString());
        }
    }
    
    /**
     * <p>[概 要] コマンド実行処理。</p>
     * <p>[詳 細] コマンドを実行して、実行結果(ERROR含む)を返す。</p>
     * <p>[備 考] 実行結果が取得できない場合、例外の発生時にはnullを返す。</p>
     * <p>[履 歴] 2017/07/22 III-V1-5-1 新規</p>
     * @param cmd コマンド
     * @return result コマンド実行結果文字列
     */
    public String doShellCommand(String cmd) {
        
        String result = null;
        
        try {
            
            // コマンドを実行して実行結果を取得する。
            writeCmd(out, pbis, cmd);
            result = readTillPrompt(pbis);
            
            // 例外を除き実行結果が取得できなかった場合、エラーの実行結果を取得する。
            if (result != null && result.equals("")) {
                result = readTillPrompt(errPbis);
            }
            
        } catch (IOException e) {
            logHelper.writeErrorLog(SwitchSiteCL.functionName, "LY00021", e);
        } finally {
            logHelper.writeInformationLog(SwitchSiteCL.functionName, "LY00024", new String[] {userInfo.toString(), cmd, result});
        }
        
        return result;
        
    }
    
    /**
     * <p>[概 要] コマンド実行処理。</p>
     * <p>[詳 細] コマンドを実行して実行したコマンドがサーバ側に入力されるのを確認する。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/07/22 III-V1-5-1 新規</p>
     * @param out コマンドの送信用アウトプットストリーム。
     * @param in コマンドの送信結果確認用アウトプットストリーム。
     * @param cmd コマンド
     * @throws IOException IOException
     */
    private void writeCmd(final OutputStream out, final PushbackInputStream in, final String cmd) throws IOException {
        
        // コマンド実行
        out.write(cmd.getBytes());
        out.write(LF);
        
        // コマンドの入力結果確認(コマンドがサーバ側に届くのを確認するまで待つ※タイムアウトもあり)
        skipTillEndOfCommand(in);
    }
    
    /**
     * <p>[概 要] コマンド送信結果確認処理。</p>
     * <p>[詳 細] 実行したコマンドがサーバ側に入力されるのを確認する。</p>
     * <p>[備 考] タイムアウトあり。</p>
     * <p>[履 歴] 2017/07/22 III-V1-5-1 新規</p>
     * @param in コマンドの送信結果確認用アウトプットストリーム。
     * @throws IOException IOException
     */
    private void skipTillEndOfCommand(final PushbackInputStream in) throws IOException {
        
        boolean eol = false;
        int retryCount = 0;
        
        // コマンド入力が終了するまで処理を待機する。
        // ※出力されたコマンドを1文字ずつ読み込んで、改行コードが確認されるか、タイムアウトが発生するまで処理を繰り返す。
        while (true) {
            
            // 出力されたコマンドを1文字ずつ読み込んで、改行コードか判定
            while (in.available() > 0) {
                final char ch = (char) in.read();
                switch (ch) {
                    case CR:
                    case LF:
                        eol = true;
                        break;
                    default:
                        if (eol) {
                            in.unread(ch);
                            return;
                        }
                }
            }

            retryCount++;
            
            // タイムアウト(最大リトライ回数オーバー)の確認。
            // タイムアウトが発生した場合、ログ出力して処理を終了する。
            if (maxRetryCount < retryCount) {
                logHelper.writeErrorLog(SwitchSiteCL.functionName, "LY00032", new String[] {userInfo.toString()});
                return;
            }
            
            try {
                Thread.sleep(retryInterval);
            } catch (Exception e) {
                logHelper.writeWarningLog(SwitchSiteCL.functionName, "LY00022", e);
            }
        }
    }
    
    /**
     * <p>[概 要] コマンド実行結果取得処理。</p>
     * <p>[詳 細] コマンドの実行結果をインプットストリームから取得する。</p>
     * <p>[備 考] タイムアウトあり。</p>
     * <p>[履 歴] 2017/07/22 III-V1-5-1 新規</p>
     * @param in コマンドの実行結果取得用アウトプットストリーム。
     * @return String コマンド実行結果文字列 ※例外の場合はnull
     */
    private String readTillPrompt(final InputStream in) {
        
        try {
            
            int retryCount = 0;
            StringBuffer strbuff = new StringBuffer("");
            byte[] tmp = new byte[1024];
            
            // コマンド実行結果を取得するまで、処理を待機する。
            // 実行結果の終了文字列(promptのリスト内の文字列)が実行結果内に含まれるか、タイムアウトが発生するまで処理を繰り返す。
            while (true) {
    
                while (in.available() > 0) {
                    int i = in.read(tmp, 0, 1024);
                    if (i < 0) {
                        break;
                    }
                    strbuff.append(new String(tmp, 0, i));
                }
    
                if (strbuff.length() > 0) {
                    for (int i = 0; i < prompt.size(); i++) {
                        if (strbuff.toString().contains((String) prompt.get(i))) {
                            return strbuff.toString();
                        }
                    }
                }
                
                retryCount++;

                // タイムアウト(最大リトライ回数オーバー)の確認。
                // タイムアウトが発生した場合、ログ出力してタイムアウト時点までの実行結果を返す。
                if (maxRetryCount < retryCount) {
                    logHelper.writeErrorLog(SwitchSiteCL.functionName, "LY00033", new String[] {userInfo.toString()});
                    return strbuff.toString();
                }
                
                try {
                    Thread.sleep(retryInterval);
                } catch (Exception e) {
                    logHelper.writeWarningLog(SwitchSiteCL.functionName, "LY00022", e);
                }
            }
            
        } catch (Exception e) {
            logHelper.writeWarningLog(SwitchSiteCL.functionName, "LY00022", e);
        }
        
        return null;
    }
    
    /**
     * <p>[概 要] リソースの解放処理。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実行してください。 </p>
     * <p>[履 歴] 2017/07/22 III-V1-5-1 新規</p>
     */
    public void close() {
        
        if(pbis != null) {
            try {
                pbis.close();
            } catch (IOException e) {
                logHelper.writeWarningLog(SwitchSiteCL.functionName, "LY00023", new String[] {userInfo.toString()}, e);
            }
        }
        
        if(errPbis != null) {
            try {
                errPbis.close();
            } catch (IOException e) {
                logHelper.writeWarningLog(SwitchSiteCL.functionName, "LY00023", new String[] {userInfo.toString()}, e);
            }
        }
        
        if(out != null) {
            try {
                out.close();
            } catch (IOException e) {
                logHelper.writeWarningLog(SwitchSiteCL.functionName, "LY00023", new String[] {userInfo.toString()}, e);
            }
        }
        if(in != null) {
            try {
                in.close();
            } catch (IOException e) {
                logHelper.writeWarningLog(SwitchSiteCL.functionName, "LY00023", new String[] {userInfo.toString()}, e);
            }
        }
        if(err != null) {
            try {
                err.close();
            } catch (IOException e) {
                logHelper.writeWarningLog(SwitchSiteCL.functionName, "LY00023", new String[] {userInfo.toString()}, e);
            }
        }
        if(sess != null) {
            try {
                sess.close();
            } catch (Exception e) {
                logHelper.writeWarningLog(SwitchSiteCL.functionName, "LY00023", new String[] {userInfo.toString()}, e);
            }
        }
        if(conn != null) {
            try {
                conn.close();
            } catch (Exception e) {
                logHelper.writeWarningLog(SwitchSiteCL.functionName, "LY00023", new String[] {userInfo.toString()}, e);
            }
        }
    }
}


package jp.co.ntt_f.ops.switchsiteclient.support.general.switchsite;

import jp.co.ntt_f.ops.switchsiteclient.base.util.ISwitchSiteParam;
import jp.co.ntt_f.ops.switchsiteclient.base.util.ssh.Ganymed_SSH2_Controller;
import jp.co.ntt_f.ops.switchsiteclient.base.util.ssh.ServerUserInfo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/**
 * <p>[概 要] サイト切替切戻処理のSSH実行用の抽象クラスです。</p>
 * <p>[詳 細] サイト切替切戻の各処理のテンプレート処理を行う。<br>
 *            スーパクラスのdoMainメソッド実行時に以下の順に処理を実行します。<br>
 *            １．接続先判定処理      【実装必須】<br>
 *            ２．業務ロジック               【実装必須】<br>
 *            サブクラスにおいて接続先判定処理、業務ロジックは実装必須になっています。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2017/06/02 III-V1-5-1 新規。</p>
 * <p>Copyright(c) 2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.4 $</p>
 * @author 2017/06/02 土屋 裕児
 */
abstract public class AbstractSwitchSiteSSHComponent extends AbstractSwitchSiteComponent implements ISwitchSiteParam {
    
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractSwitchSiteSSHComponent.java,v 1.4 2017/07/24 07:54:01 y-tuchiya Exp $";
    
    /**
     * 現用サイトまたは予備サイトのパラメータを取得するためのキー格納用変数。
     */
    protected String serverSite = null;
    
    /**
     * 閉塞または開放のコマンドを取得するためのキー格納用変数。
     */
    protected String commandType = null;
    
    /**
     * 閉塞または開放のコマンド結果を取得するためのキー格納用変数。
     */
    protected String resultType = null;
    
    /**
     * Ganymedのオブジェクト。
     */
    Ganymed_SSH2_Controller gyanymedSSH;

    /**
     * <p>[概 要] コンストラクタ。</p>
     * <p>[詳 細] インスタンスのパラメータ(サイト切替切戻の処理(CD))をスーパークラスに引き継ぐ。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @param processingCD サイト切替切戻の処理(CD)
     */
    public AbstractSwitchSiteSSHComponent(int processingCD) {
        super(processingCD);
    }
    
    /**
     * <p>[概 要] SSH接続およびコマンド実行処理を呼び出す。</p>
     * <p>[詳 細] 接続サイト、実行コマンド・結果をパラメータから取得するキーを判定し、<br>
     *           コマンドの実行処理(抽象メソッド)を呼び出す。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     */
    protected void doMain() {
        
        // 接続サイト、実行コマンド・結果をパラメータから取得するキーを判定。
        selectSiteAndCommand();
        if (serverSite == null || commandType == null || resultType ==null) {
            throw new IllegalArgumentException("parameter error : " + "serverSite = " + serverSite
                    + ", commandType = " + commandType + ", resultType = " + resultType);
        }
        
        // 業務ロジック。
        doComannds();
    }
    
    /**
     * <p>[概 要] 接続サイト、実行コマンド・結果をパラメータから取得するキーを判定する。</p>
     * <p>[詳 細] サブクラスにて実装。</p>
     * <p>[備 考] ※serverSite, commandType, resultTypeの値をサブクラスにて必ず設定してください。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     */
    abstract protected void selectSiteAndCommand();
    
    /**
     * <p>[概 要] 処理を実行する。</p>
     * <p>[詳 細] サブクラスにて実装。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     */
    abstract protected void doComannds();
    
    /**
     * <p>[概 要] 引数のパラメータをもとにコネクションを取得して処理結果を返す。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 取得に失敗した場合、falseを返す。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @param param サーバの接続パラメータ
     * @return boolean コネクションの取得結果 true:成功、false:失敗
     */
    protected boolean doSSHConnect(HashMap param) {
        
        // SSH接続するためのパラメータの取得
        ServerUserInfo userInfo = new ServerUserInfo();
        userInfo.setHost((String) param.get(IP_ADDRESS));
        userInfo.setPort(Integer.valueOf((String) param.get(PORT)).intValue());
        userInfo.setUser((String) param.get(USER));
        userInfo.setPassword((String) param.get(PASSWORD));
        
        // タイムアウト時間、(リトライ間隔、及び回数)を設定する。
        userInfo.setRetryInterval(Long.valueOf((String) param.get(RETRY_INTERVAL)).longValue());
        userInfo.setMaxRetryCount(Integer.valueOf((String) param.get(RETRY_COUNT)).intValue());
        
        // コマンドの実行結果の終了文字列をパイプで分割して複数に分ける。
        List promptList = Arrays.asList(((String) param.get(PROMPT)).split("\\|"));
        
        // パラメータをもとにコネクションの取得
        gyanymedSSH = new Ganymed_SSH2_Controller(userInfo, promptList);
        return gyanymedSSH.getConnect();
    }
    
    /**
     * <p>[概 要] コマンドを実行して、処理結果を返す。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 処理が失敗した場合、nullを返す。<br>
     *           複数のコマンドを実行する場合、一つでもコマンドが失敗したら処理を終了する。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @param commands コマンド文字列(複数コマンド)
     * @param strCheckResultParam コマンド実行結果の確認用文字列
     * @return result 実行結果 true:コマンド成功, false:コマンド失敗
     */
    protected boolean doSSHCommand(String commands, String strCheckResultParam) {
        
        boolean result = false;
        
        try {
        
            // 実行するコマンド、コマンド実行結果の確認用文字列をパイプによって複数に分割する。
            String strCommandResult = null;
            List commandList = Arrays.asList(commands.split("\\|"));
            List strCheckResultParamList = Arrays.asList(strCheckResultParam.split("\\|"));
            
            for (int i = 0; i < commandList.size(); i++) {
            
                // コネクションの取得に成功した場合、コマンドを実行し、実行結果の文字列を取得をする。
                strCommandResult = gyanymedSSH.doShellCommand((String) commandList.get(i));
                
                // コマンドの実行結果の文字列がnull以外(実行結果が取得できた)の場合、コマンドの実行結果判定を行う。
                // 実行結果が取得できなければ、処理失敗。
                if (strCommandResult != null) {
                    
                    // コマンド実行結果確認。
                    // コマンドの実行結果判定用の文字列リストがnull,もしくは対象コマンドに対する文字列が存在しない(空文字も同様)場合は無条件で処理成功とする。
                    if (strCheckResultParamList != null && i < strCheckResultParamList.size() && !((String) strCheckResultParamList.get(i)).equals("")) {
                        result = checkCommandResult(Arrays.asList(strCommandResult.split("\n")), (String) strCheckResultParamList.get(i));
                    } else {
                        result = true;
                    }
                }
                
                // １コマンドでも失敗した場合は、後続のコマンドを実行せずに中断する。
                if (!result) {
                    break;
                }
            }
        
        } catch (Exception e) {
            logHelper.writeErrorLog(SwitchSiteCL.functionName, "LY00022", e);
        } finally {
            gyanymedSSH.close();
        }
        
        return result;
    }
    
    /**
     * <p>[概 要] コマンドの実行結果を確認する。</p>
     * <p>[詳 細] 確認用の文字列がコマンド実行結果にすべて含まれていた場合、成功とする。</p>
     * <p>[備 考] 複数の文字列の確認をする場合、実行結果の判定用文字列を
     *           実行結果の別の行に含まれていても良い場合は"|"で区切る。<br>
     *           1行の中にすべて含まれていなければならない場合は","で区切る。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @param commandResult コマンドの実行結果
     * @param strCheckResultParam 実行結果の確認用文字列
     * @return boolean コマンド実行結果の判定結果
     */
    private boolean checkCommandResult(List commandResult, String strCheckResultParam) {
        
        boolean checkResultFlg = false;
        
        // 実行結果の判定用文字列を取得して行単位での確認用に複数条件に分ける
        List checkResultParamList = Arrays.asList(strCheckResultParam.split(":"));
        
        // コマンド全体の結果格納用リスト
        List allCheckResult = new ArrayList();
        
        // 行単位での実行確認文字列文処理を繰り返す
        for (int resultParamCount = 0; resultParamCount < checkResultParamList.size(); resultParamCount++) {
            
            // 1行内での複数条件確認用に実行結果の判定用文字列を分ける
            List rowResultParam = Arrays.asList(String.valueOf(checkResultParamList.get(resultParamCount)).split(","));
            
            // 実行結果を1行ずつ判定する
            for (int resultRowCount = 0; resultRowCount < commandResult.size(); resultRowCount++) {
                
                // 1行内での結果格納用リスト
                List rowCheckResult = new ArrayList();
                
                // 1行内で含まれてなければならない条件を1つずつ判定する
                for (int i = 0; i < rowResultParam.size(); i++) {
                    
                    // 実行結果1行に判定用文字列が一致していた場合、1行当たりの結果格納用リストに"true"を追加する。
                    String resultRow = (String) commandResult.get(resultRowCount);
                    if (resultRow.indexOf((String) rowResultParam.get(i)) != -1) {
                        rowCheckResult.add("true");
                    } else {
                        break;
                    }
                    
                }
                
                // 1行に一致すべき文字列の数と、1行当たりの結果格納用リストのサイズが同じ場合、
                // 実行結果1行の中に、1行の中で一致すべき判定用文字列がすべて含まれているため、
                // 全体の結果格納用リストに"true"を追加する。
                if (rowResultParam.size() == rowCheckResult.size()) {
                    allCheckResult.add("true");
                }
            }
        }
        
        // 行単位での確認用文字列数とコマンド全体の結果格納用リストのサイズを比較して、
        // サイズが同じ場合、確認すべき文字列がすべて含まれている為、判定結果をtrueに更新する。
        if (checkResultParamList.size() == allCheckResult.size()) {
            checkResultFlg = true;
        }
        
        // 判定文字列がすべて含まれていた場合成功
        return checkResultFlg;
    }
}

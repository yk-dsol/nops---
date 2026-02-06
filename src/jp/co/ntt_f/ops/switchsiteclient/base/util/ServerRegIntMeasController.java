package jp.co.ntt_f.ops.switchsiteclient.base.util;

import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Hashtable;

/**
 * <p>[概 要] 簡易しきい値定間隔計測開始処理パラメータ取得クラス。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2017/06/02 III-V1-5-1 新規。</p>
 * <p>Copyright(c) 2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 2017/06/02 土屋 裕児
 */
public class ServerRegIntMeasController extends AbstractEditSwitchSiteParam {
    
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ServerRegIntMeasController.java,v 1.3 2017/06/29 09:00:38 y-tuchiya Exp $";
    
    /**
     * このクラスの唯一のインスタンスです。
     */
    private static ServerRegIntMeasController instance = new ServerRegIntMeasController();
    
    /**
     * 現用サイトの業務サーバのパラメータを取得するためのキー。
     */
    public static final String EAST_OPC_OPERATION = "EAST_OPC_OPERATION";
    
    /**
     * 予備サイトの業務サーバのパラメータを取得するためのキー。
     */
    public static final String WEST_OPC_OPERATION = "WEST_OPC_OPERATION";
    
    /**
     * 業務サーバで実行するオブジェクト名を取得するためのキー。
     */
    public static final String OBJECT = "_OBJECT";
    
    /**
     * 片サイトの業務サーバの数を取得するキー。
     */
    public static final String COUNT = "_COUNT";
    
    /**
     * パラメータを取得するためのリスト。
     */
    private static final ArrayList paramNameList = new ArrayList() {
        {
            add(HOST);
            add(PORT);
            add(OBJECT);
        }
    };
    
    /**
     * 簡易しきい値定間隔計測開始処理で使用するパラメータに合わせるため、
     * パラメータをマップに詰め替える際の名前変換用マップ。
     */
    static final HashMap paramNameMap = new HashMap() {
        {
            put(HOST, "host");
            put(PORT, "port");
            put(OBJECT, "object");
        }
    };
    
    /**
     * 業務サーバの通信結果の確認間隔のパラメータを取得するためのキー。
     */
    public static final String OPERATION_INTERVAL = "OPERATION_INTERVAL";
    
    /**
     * 業務サーバの通信結果の確認回数のパラメータを取得するためのキー。
     */
    public static final String OPERATION_RESULT_CHECK_RETRY_COUNT = "OPERATION_RESULT_CHECK_RETRY_COUNT";
    
    /**
     * 現用サイトの業務サーバの数。
     */
    private static int eastServerCount = 0;
    
    /**
     * 予備サイトの業務サーバの数。
     */
    private static int westServerCount = 0;
    
    /**
     * 現用サイトの業務サーバの数。
     */
    private static long interval = 0;
    
    /**
     * 予備サイトの業務サーバの数。
     */
    private static int retryCount = 0;

    /**
     * <p>[概 要] コンストラクタ。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     */
    public ServerRegIntMeasController() {
    }
    
    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @return このクラスのインスタンス
     */
    public static ServerRegIntMeasController getInstance() {
        return instance;
    }
    
    /**
     * <p>[概 要] 業務サーバのパラメータを取得します。</p>
     * <p>[詳 細] 現用、予備のパラメータを取得します。</p>
     * <p>[備 考] 特にありません。</p>.
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @param args 初期処理に必要なパラメータを格納したマップ
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    protected void editParam(Hashtable args) throws ComwareAppInitFinException {
        
        // 業務サーバのRMI実行結果の取得に関するパラメータを取得します。
        setRetryParam(args);
        
        // 現用、予備サイトの業務サーバの数を取得する。
        editServerCount(args);
        
        // 現用サイトの業務サーバのパラメータを編集する。
        editServerParam(args, EAST_OPC_OPERATION, eastServerCount);
        
        // 予備サイトの業務サーバのパラメータを編集する。
        editServerParam(args, WEST_OPC_OPERATION, westServerCount);
    }
    
    /**
     * <p>[概 要] 業務サーバの実行結果確認の確認回数と確認間隔を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @param args 初期処理に必要なパラメータを格納したマップ
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    private void setRetryParam(Hashtable args) throws ComwareAppInitFinException {
        

        String strInterval = null;
        String strRetryCount = null;
        
        try {
            
            strInterval = (String) args.get(OPERATION_INTERVAL);
            strRetryCount = (String) args.get(OPERATION_RESULT_CHECK_RETRY_COUNT);
        
            // 現用サイトのVIPの数(現用機、予備機)を取得
            interval = Integer.valueOf(strInterval).longValue();
            
            // 予備サイトのVIPの数(現用機、予備機)を取得
            retryCount = Integer.valueOf(strRetryCount).intValue();
            
        } catch (Exception e) {
            throw new ComwareAppInitFinException(e,
                    "OparationServer parameter error : Interval = " + strInterval + ", RetryCount = " + strRetryCount);
        }
    }
    
    /**
     * <p>[概 要] 業務サーバの数を取得します。</p>
     * <p>[詳 細] 現用、予備のパラメータを取得します。</p>
     * <p>[備 考] 特にありません。</p>.
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @param args 初期処理に必要なパラメータを格納したマップ
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    private void editServerCount(Hashtable args) throws ComwareAppInitFinException {
        
        String strEastServerCount = null;
        String strWestServerCount = null;
        
        try {
            
            strEastServerCount = (String) args.get(EAST_OPC_OPERATION + COUNT);
            strWestServerCount = (String) args.get(WEST_OPC_OPERATION + COUNT);
        
            // 現用サイトのVIPの数(現用機、予備機)を取得
            eastServerCount = Integer.valueOf(strEastServerCount).intValue();
            
            // 予備サイトのVIPの数(現用機、予備機)を取得
            westServerCount = Integer.valueOf(strWestServerCount).intValue();
            
        } catch (Exception e) {
            throw new ComwareAppInitFinException(e,
                    "OparationServer parameter error : eastServerCount = " + strEastServerCount + ", westServerCount = " + strWestServerCount);
        }
    }
    
    /**
     * <p>[概 要] 業務サーバのパラメータを取得する。</p>
     * <p>[詳 細] パラメータのパラメータの検証(空文字チェック)を行い、<br>
     *           業務サーバ単位でパラメータを取り出せるように編集する。</p>
     * <p>[備 考] 特にありません</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @param args 初期処理に必要なパラメータを格納したマップ
     * @param paramBaseName 業務サーバのパラメータを取得するためのキー
     * @param serverCount 業務サーバの数を取得
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    private void editServerParam(Hashtable args, String paramBaseName, int serverCount) throws ComwareAppInitFinException {
        
        // 全業務サーバのパラメータを取得するため、繰り返し処理でパラメータを取得する。
        for (int intServerCount = 1; intServerCount <= serverCount; intServerCount++) {

            // パラメータを取得するためのキーを生成
            String paramServerName = paramBaseName + String.valueOf(intServerCount);

            // パラメータを検証する
            checkParameters(args, paramServerName);

            // 業務サーバの切替用パラメータをCEルータ単位のキーで格納する。
            putServerParam(args, paramServerName);
        }
    }
    
    /**
     * <p>[概 要] パラメータを検証する。</p>
     * <p>[詳 細] 業務サーバのパラメータの検証(空文字チェック)を行う。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @param args 初期処理に必要なパラメータを格納したマップ
     * @param paramServerName パラメータを取得するためのキー
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    private void checkParameters(Hashtable args, String paramServerName)  throws ComwareAppInitFinException {
        for (int i = 0; i < paramNameList.size(); i++) {
            String paramName = paramServerName + paramNameList.get(i);
            checkString(paramName, (String) args.get(paramName), true);
        }
    }
    
    /**
     * <p>[概 要] 業務サーバのパラメータを編集します。</p>
     * <p>[詳 細] 業務サーバ単位でパラメータを取り出せるようにマップに格納する。</p>
     * <p>[備 考] 激甚処理を呼ぶためにパラメータ名を置換する。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @param args 初期処理に必要なパラメータを格納したマップ
     * @param paramRoleName 現用機または、予備機のパラメータを取得するためのキー
     */
    private void putServerParam(Hashtable args, String paramRoleName) {
        
        HashMap serverParamMap = new HashMap();
        
        // 業務サーバ一台辺りのパラメータ全てをマップに詰める
        for (int i = 0; i < paramNameList.size(); i++) {
            String paramName = paramRoleName + paramNameList.get(i);
            serverParamMap.put(paramNameMap.get(paramNameList.get(i)), args.get(paramName));
        }
        
        // 業務サーバ1台を特定できるキーで上記で作成したマップをさらに詰める
        paramMap.put(paramRoleName, serverParamMap);
    }
    
    /**
     * <p>[概 要] 現用サイトの業務サーバの数を返す。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @return eastServerCount 現用サイトの業務サーバの数
     */
    public static int getEastServerCount() {
        return eastServerCount;
    }
    
    /**
     * <p>[概 要] 予備サイトの業務サーバの数を返す。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @return westServerCount 予備サイトの業務サーバの数
     */
    public static int getWestServerCount() {
        return westServerCount;
    }
    
    /**
     * <p>[概 要] 業務サーバのRMI実行結果の確認間隔を取得。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @return westServerCount 予備サイトの業務サーバの数
     */
    public static long getInterval() {
        return interval;
    }
    
    /**
     * <p>[概 要] 予備サイトのRMI実行結果の確認回数を取得。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @return westServerCount 予備サイトの業務サーバの数
     */
    public static int getRetryCount() {
        return retryCount;
    }
}

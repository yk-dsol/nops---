package jp.co.ntt_f.ops.switchsiteclient.base.util.ssh.vip;

import jp.co.ntt_f.ops.switchsiteclient.base.util.AbstractEditSwitchSiteParam;
import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Hashtable;

/**
 * <p>[概 要] VIPパラメータ取得クラス。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2017/06/02 III-V1-5-1 新規。
 *            2021/08/30 III-V2-3 変更。</p>
 * <p>Copyright(c) 2017,2021 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.4 $</p>
 * @author 2017/06/02 土屋 裕児
 * @author 2021/08/30 鈴木 蒼也
 */
public final class VIPController extends AbstractEditSwitchSiteParam {
    
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: VIPController.java,v 1.4 2021/09/06 04:23:45 soya.suzuki Exp $";
    
    /**
     * このクラスの唯一のインスタンスです。
     */
    private static VIPController instance = new VIPController();
    
    /**
     * 現用サイトのVIPの更新用のパラメータを取得するためのキー。
     */
    public static final String EAST_OPC_LOAD_BALANCER = "EAST_OPC_LOAD_BALANCER";
    
    /**
     * 予備サイトのVIPの更新用のパラメータを取得するためのキー。
     */
    public static final String WEST_OPC_LOAD_BALANCER = "WEST_OPC_LOAD_BALANCER";
    
    /**
     * VIPの実行するファームネームを取得するためのキー。
     */
    public static final String FARM_NAME = "_FARM_NAME";
    
    /**
     * VIPの開放用コマンドを取得するためのキー。
     */
    public static final String OPEN_COMMAND = "_OPEN_COMMAND";
    
    /**
     * VIPの開放用のコマンドの実行結果(確認用)を取得するためのキー。
     */
    public static final String OPEN_RESULT = "_OPEN_RESULT";
    
    /**
     * VIPの閉塞用コマンドを取得するためのキー。
     */
    public static final String CLOSE_COMMAND = "_CLOSE_COMMAND";
    
    /**
     * VIPの閉塞用のコマンドの実行結果(確認用)を取得するためのキー。
     */
    public static final String CLOSE_RESULT = "_CLOSE_RESULT";
    
    // III-V2-3 追加開始
    /**
     * VIPの閉塞コマンドに使用するVIPのIPアドレスを取得するためのキー。
     */
    public static final String VIP_IP_ADDRESS = "_VIP_IP_ADDRESS";
    // III-V2-3 追加終了
    
    /**
     * 片サイトのVIPの数を取得するキー。
     */
    public static final String ROLE_COUNT = "_ROLE_COUNT";
    
    /**
     * パラメータを取得するためのリスト。
     */
    private static final ArrayList paramNameList = new ArrayList() {
        {
            add(IP_ADDRESS);
            add(PORT);
            add(USER);
            add(PASSWORD);
            add(PROMPT);
            add(FARM_NAME);
            add(OPEN_COMMAND);
            add(OPEN_RESULT);
            add(CLOSE_COMMAND);
            add(CLOSE_RESULT);
            // III-V2-3 追加行
            add(VIP_IP_ADDRESS);
            
        }
    };
    
    /**
     * 現用サイトのVIPの数。
     */
    private static int eastRoleCount = 0;
    
    /**
     * 予備サイトのVIPの数。
     */
    private static int westRoleCount = 0;
    
    /**
     * リトライ間隔(ミリ秒)。
     */
    String strInterval;
    
    /**
     * リトライ回数。
     */
    String strRetryCount;
    
    /**
     * <p>[概 要] コンストラクタ。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     */
    public VIPController() {
    }
    
    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @return このクラスのインスタンス
     */
    public static VIPController getInstance() {
        return instance;
    }
    
    /**
     * <p>[概 要] VIPのパラメータを取得します。</p>
     * <p>[詳 細] 現用、予備のパラメータを取得します。</p>
     * <p>[備 考] 特にありません。</p>.
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @param args 初期処理に必要なパラメータを格納したマップ
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    protected void editParam(Hashtable args) throws ComwareAppInitFinException {
        
        // 現用、予備サイトのVIPの数(現用機、予備機)を取得する。
        editRoleCount(args);
        
        // コマンド実行時の設定を編集する。
        editCommandConfig(args);
        
        // 現用サイトのVIPのパラメータを編集する。
        editVIPParam(args, EAST_OPC_LOAD_BALANCER, eastRoleCount);
        
        // 予備サイトのVIPのパラメータを編集する。
        editVIPParam(args, WEST_OPC_LOAD_BALANCER, westRoleCount);
    }
    
    /**
     * <p>[概 要] VIPの数を取得します。</p>
     * <p>[詳 細] 現用、予備のパラメータを取得します。</p>
     * <p>[備 考] 特にありません。</p>.
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @param args 初期処理に必要なパラメータを格納したマップ
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    private void editRoleCount(Hashtable args) throws ComwareAppInitFinException {
        
        String strEastRoleCount = null;
        String strWestRoleCount = null;
        
        try {
            
            strEastRoleCount = (String) args.get(EAST_OPC_LOAD_BALANCER + ROLE_COUNT);
            strWestRoleCount = (String) args.get(WEST_OPC_LOAD_BALANCER + ROLE_COUNT);
        
            // 現用サイトのVIPの数(現用機、予備機)を取得
            eastRoleCount = Integer.valueOf(strEastRoleCount).intValue();
            
            // 予備サイトのVIPの数(現用機、予備機)を取得
            westRoleCount = Integer.valueOf(strWestRoleCount).intValue();
            
        } catch (Exception e) {
            throw new ComwareAppInitFinException(e,
                    "VIP parameter error : eastRoleCount = " + strEastRoleCount + ", westRoleCount = " + strWestRoleCount);
        }
    }
    
    /**
     * <p>[概 要] コマンド実行時の設定を取得します。</p>
     * <p>[詳 細] コマンド実行、結果取得時のリトライ間隔、回数と実行結果の終了確認文字列を取得します。</p>
     * <p>[備 考] 特にありません。</p>.
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @param args 初期処理に必要なパラメータを格納したマップ
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    private void editCommandConfig(Hashtable args) throws ComwareAppInitFinException {
        
        try {
            
            // リトライ間隔、回数を取得
            strInterval = (String) args.get(RETRY_INTERVAL);
            strRetryCount = (String) args.get(RETRY_COUNT);
        
            // リトライ間隔、回数を数値への変換チェック
            Long.valueOf(strInterval).longValue();
            Integer.valueOf(strRetryCount).intValue();
            
        } catch (Exception e) {
            throw new ComwareAppInitFinException(e,
                    "VIP parameter error : interval = " + strInterval + ", retryCount = " + strRetryCount);
        }
    }
    
    /**
     * <p>[概 要] VIPのパラメータを取得する。</p>
     * <p>[詳 細] パラメータのパラメータの検証(空文字チェック)を行い、<br>
     *           VIP単位でパラメータを取り出せるように編集する。</p>
     * <p>[備 考] 現用機、予備機を番号で切り分けている為、<br>
     *           繰り返し処理によりすべてのVIPのパラメータを取得する。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @param args 初期処理に必要なパラメータを格納したマップ
     * @param paramBaseName 現用サイト、または予備サイトのCEルータのパラメータを取得するためのキー
     * @param roleCount VIPの数(現用機、予備機)を取得
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    private void editVIPParam(Hashtable args, String paramBaseName, int roleCount) throws ComwareAppInitFinException {
        
        // 現用機、予備機の両方のパラメータを取得するため、繰り返し処理でパラメータを取得する。
        for (int intVIPRole = 1; intVIPRole <= roleCount; intVIPRole++) {

            String paramRoleName = paramBaseName + String.valueOf(intVIPRole);

            // パラメータを検証する
            checkParameters(args, paramRoleName);

            // VIPの切替用パラメータをVIP単位のキーで格納する。
            putVIPRouterParam(args, paramRoleName);
        }
    }
    
    /**
     * <p>[概 要] パラメータを検証する。</p>
     * <p>[詳 細] VIPのパラメータの検証(空文字チェック)を行う。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @param args 初期処理に必要なパラメータを格納したマップ
     * @param paramRoleName 現用機または、予備機のパラメータを取得するためのキー
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    private void checkParameters(Hashtable args, String paramRoleName)  throws ComwareAppInitFinException {
        for (int i = 0; i < paramNameList.size(); i++) {
            String paramName = paramRoleName + paramNameList.get(i);
            checkString(paramName, (String) args.get(paramName), true);
        }
    }
    
    /**
     * <p>[概 要] VIPのパラメータを取得します。</p>
     * <p>[詳 細] VIP単位でパラメータを取り出せるようにマップに格納する。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @param args 初期処理に必要なパラメータを格納したマップ
     * @param paramRoleName 現用機または、予備機のパラメータを取得するためのキー
     */
    private void putVIPRouterParam(Hashtable args, String paramRoleName) {
        
        HashMap vipParamMap = new HashMap();
        
        // VIP一台辺りのパラメータ全てをマップに詰める
        for (int i = 0; i < paramNameList.size(); i++) {
            String paramName = paramRoleName + paramNameList.get(i);
            vipParamMap.put(paramNameList.get(i), args.get(paramName));
        }
        
        // リトライ間隔と回数をVIP一台毎のパラメータに設定する。
        vipParamMap.put(RETRY_INTERVAL, this.strInterval);
        vipParamMap.put(RETRY_COUNT, this.strRetryCount);
                
        // VIP1台を特定できるキーで上記で作成したマップをさらに詰める
        paramMap.put(paramRoleName, vipParamMap);
    }

    /**
     * <p>[概 要] 現用サイトのVIPの数を返す。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @return eastRoleCount 現用サイトのVIPの数
     */
    public static int getEastRoleCount() {
        return eastRoleCount;
    }

    /**
     * <p>[概 要] 予備サイトのVIPの数を返す。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @return westRoleCount 予備サイトのVIPの数
     */
    public static int getWestRoleCount() {
        return westRoleCount;
    }
}

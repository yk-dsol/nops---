package jp.co.ntt_f.ops.switchsiteclient.base.util.ssh.ce;

import jp.co.ntt_f.ops.switchsiteclient.base.util.AbstractEditSwitchSiteParam;
import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Hashtable;

/**
 * <p>[概 要] CEルータパラメータ取得クラス。</p>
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
public final class CERouterController extends AbstractEditSwitchSiteParam {
    
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CERouterController.java,v 1.3 2017/07/24 07:54:02 y-tuchiya Exp $";
    
    /**
     * このクラスの唯一のインスタンスです。
     */
    private static CERouterController instance = new CERouterController();
    
    /**
     * 現用サイトのCEルータのパラメータを取得するためのキー。
     */
    public static final String EAST_OPC_CE_ROUTER = "EAST_OPC_CE_ROUTER";
    
    /**
     * 予備サイトのCEルータのパラメータを取得するためのキー。
     */
    public static final String WEST_OPC_CE_ROUTER = "WEST_OPC_CE_ROUTER";
    
    /**
     * CEルータの開放用のコマンドを取得するためのキー。
     */
    public static final String OPEN_COMMAND = "_OPEN_COMMAND";
    
    /**
     * CEルータの開放用のコマンドの実行結果(確認用)を取得するためのキー。
     */
    public static final String OPEN_RESULT = "_OPEN_RESULT";
    
    /**
     * CEルータの閉塞用のコマンドを取得するためのキー。
     */
    public static final String CLOSE_COMMAND = "_CLOSE_COMMAND";
    
    /**
     * CEルータの閉塞用のコマンドの実行結果(確認用)を取得するためのキー。
     */
    public static final String CLOSE_RESULT = "_CLOSE_RESULT";
    
    /**
     * 片サイトのCEルータの種類数(ArcStar、Xephionなど)を取得するキー。
     */
    public static final String TYPE_COUNT = "_TYPE_COUNT";
    
    /**
     * 片サイトのCEルータの数(現用機、予備機)を取得するキー。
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
            add(OPEN_COMMAND);
            add(OPEN_RESULT);
            add(CLOSE_COMMAND);
            add(CLOSE_RESULT);
        }
    };
    
    /**
     * 現用サイトのCEルータの種類数。
     */
    private static int eastTypeCount = 0;
    
    /**
     * 予備サイトのCEルータの種類数。
     */
    private static int westTypeCount = 0;
    
    /**
     * 現用サイトのCEルータの数(現用機、予備機)。
     */
    private static int eastRoleCount = 0;
    
    /**
     * 予備サイトのCEルータの数(現用機、予備機)。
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
    
    // III-V2-3 追加開始
    /**
     * スリープ時間。
     */
    private static long sleepCount = 0;
    // III-V2-3 追加終了
    
    /**
     * <p>[概 要] コンストラクタ。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     */
    public CERouterController() {
    }
    
    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @return このクラスのインスタンス
     */
    public static CERouterController getInstance() {
        return instance;
    }

    /**
     * <p>[概 要] CEルータのパラメータを取得します。</p>
     * <p>[詳 細] 現用、予備のパラメータを取得します。</p>
     * <p>[備 考] 特にありません。</p>.
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規
     *            2021/07/14 III-V2-3 変更</p>
     * @param args 初期処理に必要なパラメータを格納したマップ
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    protected void editParam(Hashtable args) throws ComwareAppInitFinException {
        
        // 現用、予備サイトのCEルータの数を取得する。
        editTypeAndRoleCount(args);
        
        // コマンド実行時の設定を編集する。
        editCommandConfig(args);
        
        // III-V2-3 追加行
        // CEルータ閉塞～解放までのスリープ値を取得する。
        editSleepCount(args);
        
        // 現用サイトのCEルータのパラメータを編集する。
        editCERouterParam(args, EAST_OPC_CE_ROUTER, eastTypeCount, eastRoleCount);
        
        // 予備サイトのCEルータのパラメータを編集する。
        editCERouterParam(args, WEST_OPC_CE_ROUTER, westTypeCount, westRoleCount);
    }
    
    /**
     * <p>[概 要] CEルータの種類数(ArcStar、Xephionなど)、数(現用機、予備機)を取得します。</p>
     * <p>[詳 細] 現用、予備のパラメータを取得します。</p>
     * <p>[備 考] 特にありません。</p>.
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @param args 初期処理に必要なパラメータを格納したマップ
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    private void editTypeAndRoleCount(Hashtable args) throws ComwareAppInitFinException {
        
        String strEastTypeCount = null;
        String strWestTypeCount = null;
        String strEastRoleCount = null;
        String strWestRoleCount = null;
        
        try {
            
            strEastTypeCount = (String) args.get(EAST_OPC_CE_ROUTER + TYPE_COUNT);
            strWestTypeCount = (String) args.get(EAST_OPC_CE_ROUTER + TYPE_COUNT);
            strEastRoleCount = (String) args.get(EAST_OPC_CE_ROUTER + ROLE_COUNT);
            strWestRoleCount = (String) args.get(WEST_OPC_CE_ROUTER + ROLE_COUNT);
            
            // 現用、予備サイトのCEルータの種類数を取得
            eastTypeCount = Integer.valueOf(strEastTypeCount).intValue();
            westTypeCount = Integer.valueOf(strWestTypeCount).intValue();
        
            // 現用、予備サイトのCEルータの数(現用機、予備機)を取得
            eastRoleCount = Integer.valueOf(strEastRoleCount).intValue();
            westRoleCount = Integer.valueOf(strWestRoleCount).intValue();
            
        } catch (Exception e) {
            throw new ComwareAppInitFinException(e,
                    "CE Router parameter error : " + "eastTypeCount = " + strEastTypeCount + ", westTypeCount = " + strWestTypeCount
                    + ", eastRoleCount = " + strEastRoleCount + ", westRoleCount = " + strWestRoleCount);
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
                    "CE Router parameter error : interval = " + strInterval + ", retryCount = " + strRetryCount);
        }
    }
    
    // III-V2-3 追加開始
    /**
     * <p>[概 要] CEルータ閉塞～解放までのスリープ値を取得します。</p>
     * <p>[詳 細] CEルータ閉塞～解放までのスリープ値を取得し、
     *            long型で保持します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2021/07/14 III-V2-3 新規</p>
     * @param args 初期処理に必要なパラメータを格納したマップ
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    private void editSleepCount(Hashtable args) throws ComwareAppInitFinException {
        
        try {
            
            // スリープ値を取得
            String str = (String) args.get(SLEEP_COUNT);
            
            // スリープ値を数値へ変換
            sleepCount = Long.valueOf(str).longValue();
            
        } catch (Exception e) {
            throw new ComwareAppInitFinException(e,
                      "CE Router parameter error : sleepCount = " + args.get(SLEEP_COUNT).toString());
        }
    }
    // III-V2-3 追加終了
    
    /**
     * <p>[概 要] CEルータのパラメータを取得する。</p>
     * <p>[詳 細] CEルータのパラメータの検証(空文字チェック)を行い、<br>
     *           CEルータ単位でパラメータを取り出せるように編集する。</p>
     * <p>[備 考] ArcStar、Xephion、現用機、予備機を番号で切り分けている為、<br>
     *           繰り返し処理によりすべてのCEルータのパラメータを取得する。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @param args 初期処理に必要なパラメータを格納したマップ
     * @param paramBaseName 現用サイト、または予備サイトのCEルータのパラメータを取得するためのキー
     * @param typeCount CEルータの種類数
     * @param roleCount CEルータの数(現用機、予備機)
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    private void editCERouterParam(Hashtable args, String paramBaseName, int typeCount, int roleCount) throws ComwareAppInitFinException {
        
        // ArcStar、Xephionの両方のパラメータを取得するため、繰り返し処理でパラメータを取得する。
        for (int intRouterType = 1; intRouterType <= typeCount; intRouterType++) {
            
            // 現用機、予備機の両方のパラメータを取得するため、繰り返し処理でパラメータを取得する。
            for (int intRouterRole = 1; intRouterRole <= roleCount; intRouterRole++) {
                
                // ArcStar、Xephionまたはパラメータを取得するためのキーを生成
                String paramAssoetName = paramBaseName + String.valueOf(intRouterType);
                
                // パラメータを検証する
                checkParameters(args, paramAssoetName, intRouterRole);
                
                // CEルータの切替用パラメータをCEルータ単位のキーで格納する。
                putCERouterParam(args, paramAssoetName, intRouterRole);
            }
        }
    }
    
    /**
     * <p>[概 要] パラメータを検証する。</p>
     * <p>[詳 細] CEルータのパラメータの検証(空文字チェック)を行う。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @param args 初期処理に必要なパラメータを格納したマップ
     * @param paramAssoetName ArcStarまたは、Xephionのパラメータを取得するためのキー
     * @param intRouterRole 現用機または、予備機のパラメータを取得するためのキー
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    private void checkParameters(Hashtable args, String paramAssoetName, int intRouterRole)  throws ComwareAppInitFinException {
        for (int i = 0; i < paramNameList.size(); i++) {
            String paramName = paramAssoetName + paramNameList.get(i) + String.valueOf(intRouterRole);
            checkString(paramName, (String) args.get(paramName), true);
        }
    }
    
    /**
     * <p>[概 要] CEルータのパラメータを編集します。</p>
     * <p>[詳 細] CEルータ単位でパラメータを取り出せるようにマップに格納する。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @param args 初期処理に必要なパラメータを格納したマップ
     * @param paramAssoetName ArcStarまたはXephionのパラメータを取得するためのキー
     * @param intRouterRole 現用機または、予備機のパラメータを取得するためのキー
     */
    private void putCERouterParam(Hashtable args, String paramAssoetName, int intRouterRole) {
        
        HashMap routerParamMap = new HashMap();
        
        // CEルータ一台辺りのパラメータ全てをマップに詰める
        for (int i = 0; i < paramNameList.size(); i++) {
            String paramName = paramAssoetName + paramNameList.get(i) + String.valueOf(intRouterRole);
            routerParamMap.put(paramNameList.get(i), args.get(paramName));
        }
        
        // リトライ間隔と回数をCEルータ一台毎のパラメータに設定する。
        routerParamMap.put(RETRY_INTERVAL, this.strInterval);
        routerParamMap.put(RETRY_COUNT, this.strRetryCount);
        
        // CEルータ1台を特定できるキーで上記で作成したマップをさらに詰める
        paramMap.put(paramAssoetName + String.valueOf(intRouterRole), routerParamMap);
    }
    
    /**
     * <p>[概 要] 現用サイトのCEルータの種類数を返す。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @return eastTypeCount 現用サイトのVIPの数
     */
    public static int getEastTypeCount() {
        return eastTypeCount;
    }

    /**
     * <p>[概 要] 予備サイトのCEルータの種類数を返す。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @return westTypeCount 予備サイトのVIPの数
     */
    public static int getWestTypeCount() {
        return westTypeCount;
    }
    
    /**
     * <p>[概 要] 現用サイトのCEルータの数を返す。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @return eastRoleCount 現用サイトのVIPの数
     */
    public static int getEastRoleCount() {
        return eastRoleCount;
    }

    /**
     * <p>[概 要] 予備サイトのCEルータの数を返す。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @return westRoleCount 予備サイトのVIPの数
     */
    public static int getWestRoleCount() {
        return westRoleCount;
    }
    
    /**
     * <p>[概 要] スリープ時間を返す。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2021/07/14 III-V2-3 新規</p>
     * @return sleepCount スリープ時間
     */
    public static long getSleepCount() {
        return sleepCount;
    }
}

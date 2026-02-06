package jp.co.ntt_f.ops.switchsiteclient.support.general.switchsite;

import static java.lang.Thread.sleep;

import jp.co.ntt_f.ops.switchsiteclient.base.util.ssh.ce.CERouterController;

import java.util.HashMap;

/**
 * <p>[概 要] CEルータの閉塞または開放処理を行います。</p>
 * <p>[詳 細] 1つの処理で、一台でも処理が失敗すれば、処理単位で失敗として判定します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2017/06/02 III-V1-5-1 新規。
 *            2021/07/14 III-V2-3 変更。</p>
 * <p>Copyright(c) 2017,2021 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.5 $</p>
 * @author 2017/06/02 土屋 裕児
 * @author 2021/07/14 鈴木 蒼也 III-V2-3 変更
 */
public class SwitchCE extends AbstractSwitchSiteSSHComponent {
    
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SwitchCE.java,v 1.5 2017/07/24 08:31:19 y-tuchiya Exp $";
    
    /**
     * CEルータの閉塞または開放処理の実行結果判定用フラグ
     * ※デフォルトはtrue:成功
     */
    private boolean isProcessSuccess = true;
    
    /**
     * コマンドを実行するCEルータの種類数(ArcStar、Xephionなど)
     */
    private int typeCount = 0;
    
    /**
     * コマンドを実行するCEルータの数(現用機、予備機)
     */
    private int roleCount = 0;
    
    /**
     * <p>[概 要] コンストラクタ。</p>
     * <p>[詳 細] インスタンスのパラメータ(サイト切替切戻の処理(CD))をスーパークラスに引き継ぐ。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @param processingCD サイト切替切戻の処理(CD)
     */
    public SwitchCE(int processingCD) {
        super(processingCD);
    }
    
    /**
     * <p>[概 要] 適切なパラメータ取得用のキーを取得する。</p>
     * <p>[詳 細] 現用または予備サイトに開放または、閉塞のコマンドを実行すれば良いかの判定を行う。</p>
     * <p>[備 考] ※serverSite, commandType, resultTypeの値をサブクラスにて必ず設定してください。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     */
    protected void selectSiteAndCommand() {
        
        // サイト切替切戻の処理(CD)判定
        if (SwitchSiteCL.OPERATION_CE_CLOSE == processingCD) {
            // サイト切替切戻の処理(CD)が運用中サイトのＣＥルータ更新（閉塞）処理の場合
            // 閉塞用のコマンドと実行結果確認用のパラメータ取得キーを取得する。
            commandType = CERouterController.CLOSE_COMMAND;
            resultType = CERouterController.CLOSE_RESULT;
            
            // 運用中サイトフラグをもとにコマンドを実行する側のパラメータ取得キーを取得する。
            if (switchSiteCL.getResultOperatingSiteFlg() == SwitchSiteCL.GENYOU_OPERATING) {
                setEastParam();
            } else {
                setWestParam();
            }
        }
        else if (SwitchSiteCL.OPPOSITE_CE_OPEN == processingCD) {
            // サイト切替切戻の処理(CD)が対向サイトの運用中サイトフラグ更新処理の場合
            // 開放用のコマンドと実行結果確認用のパラメータ取得キーを取得する。
            commandType = CERouterController.OPEN_COMMAND;
            resultType = CERouterController.OPEN_RESULT;
            
            // 運用中サイトフラグをもとにコマンドを実行する側のパラメータ取得キーを取得する。
            if (switchSiteCL.getResultOperatingSiteFlg() == SwitchSiteCL.GENYOU_OPERATING) {
                setWestParam();
            } else {
                setEastParam();
            }
        }
    }
    
    /**
     * <p>[概 要] 現用サイトのパラメータを設定する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     */
    private void setEastParam() {
        serverSite = CERouterController.EAST_OPC_CE_ROUTER;
        typeCount = CERouterController.getEastTypeCount();
        roleCount = CERouterController.getEastRoleCount();
    }
    
    /**
     * <p>[概 要] 予備サイトのパラメータを設定する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     */
    private void setWestParam() {
        serverSite = CERouterController.WEST_OPC_CE_ROUTER;
        typeCount = CERouterController.getWestTypeCount();
        roleCount = CERouterController.getWestRoleCount();
    }
    
    /**
     * <p>[概 要] CEルータの閉塞または開放処理を行う。</p>
     * <p>[詳 細] 現用または予備どちらか片サイトの全CEルータにコマンドを実行する。</p>
     * <p>[備 考] 1台でも失敗した場合は処理単位で失敗とする。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規
     *            2021/07/14 III-V2-3 変更</p>
     */
    protected void doComannds() {
        
        // III-V2-3 追加行
        // CEの閉塞に成功した台数をカウントする変数
        int successCnt = 0;
        
        HashMap ceRouterParam = CERouterController.getParamMap();
        
        // ArcStar、Xephionの両方のにコマンドを実行するため、、繰り返して実行する。
        for (int intRouterType = 1; intRouterType <= typeCount; intRouterType++) {
            
            // 現用機、予備機の両方のにコマンドを実行するため、、繰り返して実行する。
            for (int intRouterRole = 1; intRouterRole <= roleCount; intRouterRole++) {
                
                // CEルータ単位のパラメータを取得する。
                String routerKey = serverSite + String.valueOf(intRouterType) + String.valueOf(intRouterRole);
                HashMap routerParam = (HashMap) ceRouterParam.get(routerKey);
                
                try {
                    
                    // 実行するコマンド文字列を取得する。
                    String command = (String) routerParam.get(commandType);
                    
                    // SSHのコネクションの取得を行う。
                    // 取得できない場合、運用中サイトのＣＥルータ更新（閉塞）処理なら完了
                    // その他は異常終了とする。
                    // ※失敗したCEルータのIPアドレスをダイアログ表示するため、保存する。
                    if(!doSSHConnect(routerParam)) {
                        if (processingCD == SwitchSiteCL.OPERATION_CE_CLOSE) {
                            isProcessSuccess = true;
                        } else {
                            switchSiteCL.setErrorIpList(processingCD, (String) routerParam.get(IP_ADDRESS));
                            isProcessSuccess = false;
                        }
                        continue;
                    }
                    
                    // コマンド実行を実行してコマンドの結果を判定、一時結果を更新して次の処理へ
                    // ※失敗したCEルータのIPアドレスをダイアログ表示するため、保存する。
                    if (!doSSHCommand(command, (String) routerParam.get(resultType))) {
                        switchSiteCL.setErrorIpList(processingCD, (String) routerParam.get(IP_ADDRESS));
                        isProcessSuccess = false;
                        continue;
                    }
                    // III-V2-3 追加行
                    // CEの閉塞に成功した台数をカウントアップ
                    successCnt ++;
                    
                } catch (Exception e) {
                    switchSiteCL.setErrorIpList(processingCD, (String) routerParam.get(IP_ADDRESS));
                    logHelper.writeErrorLog(SwitchSiteCL.functionName, "LY00016", new String[] {(String) switchSiteCL.getSwitchProcessingItemList().get(processingCD - 1)}, e);
                    isProcessSuccess = false;
                }
                
            }
        }
        
        // III-V2-3 追加開始
        // 本処理が閉塞処理か否か、CEの閉塞に成功した台数が1台以上存在するかを判定
        if(processingCD == SwitchSiteCL.OPERATION_CE_CLOSE && successCnt > 0) {
            try {
                sleep(CERouterController.getSleepCount());
            }catch (Exception e) {
                logHelper.writeErrorLog(SwitchSiteCL.functionName, "LZ00104", null ,e);
            }
        }
        // III-V2-3 追加終了
    }
    
    /**
     * <p>[概 要] CEルータの閉塞または開放処理の結果を最終結果に代入。</p>
     * <p>[詳 細] 処理の実行結果としてbooleanを返す。</p>
     * <p>[備 考] treu:成功, false:失敗。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @return isProcessSuccess 
     */
    protected boolean checkResult() {
        return isProcessSuccess;
    }
}

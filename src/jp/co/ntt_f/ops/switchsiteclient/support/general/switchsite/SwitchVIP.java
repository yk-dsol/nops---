package jp.co.ntt_f.ops.switchsiteclient.support.general.switchsite;

import jp.co.ntt_f.ops.switchsiteclient.base.util.ssh.vip.VIPController;

import java.text.MessageFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/**
 * <p>[概 要] VIPの閉塞または開放処理を行います。</p>
 * <p>[詳 細] 1つの処理で、一台でも処理が失敗すれば、処理単位で失敗として判定します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2017/06/02 III-V1-5-1 新規。
 *            2021/08/30 III-V2-3 変更。</p>
 * <p>Copyright(c) 2017,2021 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.5 $</p>
 * @author 2017/06/02 土屋 裕児
 * @author 2021/08/30 鈴木 蒼也
 */
public class SwitchVIP extends AbstractSwitchSiteSSHComponent {
    
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SwitchVIP.java,v 1.5 2021/09/06 04:24:25 soya.suzuki Exp $";
    
    /**
     * VIPの閉塞または開放処理の実行結果判定用フラグ
     * ※デフォルトはtrue:成功
     */
    private boolean isProcessSuccess = true;
    
    /**
     * コマンドを実行するVIPの数(現用機、予備機)
     */
    private int roleCount = 0;
    
    /**
     * <p>[概 要] コンストラクタ。</p>
     * <p>[詳 細] インスタンスのパラメータ(サイト切替切戻の処理(CD))をスーパークラスに引き継ぐ。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @param processingCD サイト切替切戻の処理(CD)
     */
    public SwitchVIP(int processingCD) {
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
        if (SwitchSiteCL.OPERATION_VIP_CLOSE == processingCD) {
            
            // サイト切替切戻の処理(CD)が運用中サイトの運用中サイトのＶＩＰ更新（閉塞）処理の場合
            // 閉塞用のコマンドと実行結果確認用のパラメータ取得キーを取得する。
            commandType = VIPController.CLOSE_COMMAND;
            resultType = VIPController.CLOSE_RESULT;
            
            // 運用中サイトフラグをもとにコマンドを実行する側のパラメータ取得キー及び、コマンドを実行するVIPの数を取得する。
            if (switchSiteCL.getResultOperatingSiteFlg() == SwitchSiteCL.GENYOU_OPERATING) {
                serverSite = VIPController.EAST_OPC_LOAD_BALANCER;
                roleCount  = VIPController.getEastRoleCount();
            } else {
                serverSite = VIPController.WEST_OPC_LOAD_BALANCER;
                roleCount  = VIPController.getWestRoleCount();
            }
        } else if (SwitchSiteCL.OPPOSITE_VIP_OPEN == processingCD) {
            // サイト切替切戻の処理(CD)が対向サイトのＶＩＰ更新（開放）処理の場合
            // 開放用のコマンドと実行結果確認用のパラメータ取得キーを取得する。
            commandType = VIPController.OPEN_COMMAND;
            resultType = VIPController.OPEN_RESULT;
            
            // 運用中サイトフラグをもとにコマンドを実行する側のパラメータ取得キーを取得する。
            if (switchSiteCL.getResultOperatingSiteFlg() == SwitchSiteCL.GENYOU_OPERATING) {
                serverSite = VIPController.WEST_OPC_LOAD_BALANCER;
                roleCount  = VIPController.getWestRoleCount();
            } else {
                serverSite = VIPController.EAST_OPC_LOAD_BALANCER;
                roleCount  = VIPController.getEastRoleCount();
            }
        }
    }
    
    /**
     * <p>[概 要] VIPの閉塞または開放処理を行う。</p>
     * <p>[詳 細] 現用または予備どちらか片サイトの全VIPにコマンドを実行する。<br>
     *           また、ファーム名分コマンドを実行する。</p>
     * <p>[備 考] 1台でも失敗した場合は処理単位で失敗とする。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     */
    protected void doComannds() {
        
        HashMap vipAllParam = VIPController.getParamMap();
        
        // 現用機、予備機の両方のにコマンドを実行するため、、繰り返して実行する。
        for (int intVIPRole = 1; intVIPRole <= roleCount; intVIPRole++) {
            
            // VIPルータ単位のパラメータを取得する。
            String vipParamKey = serverSite + String.valueOf(intVIPRole);
            HashMap vipParam = (HashMap) vipAllParam.get(vipParamKey);
            
            // ファーム名を取得して、数分コマンドを実行する。
            String strFarmName = (String) vipParam.get(VIPController.FARM_NAME);
            List farmNameList = Arrays.asList(strFarmName.split(","));
            
            // III-V2-3 追加開始
            // VIPのIPアドレス一覧を取得する
            String strVipIpAddress = (String) vipParam.get(VIPController.VIP_IP_ADDRESS);
            List vipIpAddressList = Arrays.asList(strVipIpAddress.split(","));
            // III-V2-3 追加終了
            
            for (int farmNameCount = 0; farmNameCount < farmNameList.size(); farmNameCount++) {
                
                // ベースとなるコマンドにファーム名を追加して、実行するコマンドを作成
                String baseCommand = (String) vipParam.get(commandType);
                // III-V2-3 修正開始
                //String[] farmName = new String[] {(String) farmNameList.get(farmNameCount)};
                String[] formatArgments = new String[] {};
                
                // 本処理が閉塞処理か解放処理かを判定
                if(SwitchSiteCL.OPERATION_VIP_CLOSE == processingCD) {
                    
                    // 閉塞の場合はVIP名とVIPのIPアドレスを引数に設定する。
                    formatArgments = new String[] {(String) farmNameList.get(farmNameCount), (String)vipIpAddressList.get(farmNameCount)};
                    
                }else if(SwitchSiteCL.OPPOSITE_VIP_OPEN == processingCD) {
                    
                    // 解放の場合はVIP名を引数に設定する。
                    formatArgments = new String[] {(String) farmNameList.get(farmNameCount)};
                    
                }
                //String command = MessageFormat.format(baseCommand, farmName);
                String command = MessageFormat.format(baseCommand, formatArgments);
                // III-V2-3 修正終了
                
                // コマンド実行
                doCommand(vipParam, command);
                
            }
        }
    }
    
    /**
     * <p>[概 要] VIPの閉塞または開放処理を行う。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 1台でも失敗した場合は処理単位で失敗とする。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @param vipParam VIPのパラメータ
     * @param command 実施コマンド
     */
    private void doCommand (HashMap vipParam, String command) {
        
        try {
            // SSHのコネクションの取得を行う。
            // 取得できない場合、運用中サイトのＶＩＰ更新（閉塞）処理なら完了
            // その他は異常終了とする。
            // ※失敗したVIPのIPアドレスをダイアログ表示するため、保存する。
            if(!doSSHConnect(vipParam)) {
                if (processingCD == SwitchSiteCL.OPERATION_VIP_CLOSE) {
                    isProcessSuccess = true;
                } else {
                    switchSiteCL.setErrorIpList(processingCD, (String) vipParam.get(IP_ADDRESS));
                    isProcessSuccess = false;
                }
                return;
            }

            // コマンド実行を実行してコマンドの結果を判定、一時結果を更新して次の処理へ
            // ※失敗したVIPのIPアドレスをダイアログ表示するため、保存する。
            if (!doSSHCommand(command, (String) vipParam.get(resultType))) {
                switchSiteCL.setErrorIpList(processingCD, (String) vipParam.get(IP_ADDRESS));
                isProcessSuccess = false;
                return;
            }
        
        } catch (Exception e) {
            switchSiteCL.setErrorIpList(processingCD, (String) vipParam.get(IP_ADDRESS));
            logHelper.writeErrorLog(SwitchSiteCL.functionName, "LY00016", new String[] {(String) switchSiteCL.getSwitchProcessingItemList().get(processingCD - 1)}, e);
            isProcessSuccess = false;
        }
    }

    /**
     * <p>[概 要] VIPの閉塞または開放処理の結果を最終結果に代入。</p>
     * <p>[詳 細] 処理の実行結果としてbooleanを返す。</p>
     * <p>[備 考] treu:成功, false:失敗。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @return isProcessSuccess 処理の実行結果
     */
    protected boolean checkResult() {
        return isProcessSuccess;
    } 
}

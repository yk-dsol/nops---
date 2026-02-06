package jp.co.ntt_f.ops.switchsiteclient.support.general.switchsite;

import jp.co.ntt_f.ops.switchsiteclient.base.ServerAccess.GekijinConstants;
import jp.co.ntt_f.ops.switchsiteclient.base.ServerAccess.ServerAccess;
import jp.co.ntt_f.ops.switchsiteclient.base.util.ServerRegIntMeasController;

import java.util.HashMap;
import java.util.Vector;

/**
 * <p>[概 要] 対向サイトの簡易しきい値定間隔計測開始処理呼び出しを実行します。</p>
 * <p>[詳 細] 1つの処理で、一台でも処理が失敗すれば、処理単位で失敗として判定します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2017/06/02 III-V1-5-1 新規。</p>
 * <p>Copyright(c) 2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.10 $</p>
 * @author 2017/06/02 土屋 裕児
 */
public class CallSvreRegIntMeas extends AbstractSwitchSiteComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CallSvreRegIntMeas.java,v 1.10 2017/10/06 08:12:40 t.tagashira Exp $";
    
    /**
     * 対向サイトの簡易しきい値定間隔計測開始処理の実行結果判定用フラグ
     * ※デフォルトはtrue:成功
     */
    private boolean isProcessSuccess = true;
    
    /**
     * 業務サーバの数
     */
    private int opsServerCount = 0;
    
    /**
     * 現用サイト、または予備サイトのパラメータを取得するためのキー
     */
    protected String serverSite = null;
    
    /**
     * 業務サーバ処理用インスタンスです。
     */
    private SwitchOprationServerAccess operationSv = null;
    
    /**
     * サーバスレッド格納用ベクターです。
     */
    private Vector svThreadVec = new Vector();
    
    /**
     * RMI実行結果確認間隔。
     */
    private long interval = 0;
    
    /**
     * RMI実行結果確認回数。
     */
    private int retryCount = 0;
    
    /**
     * <p>[概 要] コンストラクタ。</p>
     * <p>[詳 細] インスタンスのパラメータ(サイト切替切戻の処理(CD))をスーパークラスに引き継ぐ。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @param processingCD サイト切替切戻の処理(CD)
     */
    public CallSvreRegIntMeas(int processingCD) {
        super(processingCD);
    }
    
    /**
     * <p>[概 要] 対向サイトの簡易しきい値定間隔計測開始処理を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 1台でも失敗した場合は処理単位で失敗とする。<br>
     *           RMIの事項結果の確認回数を超えた場合、失敗として処理終了</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     */
    protected void doMain() {
        
        // パラメータを取得用キーを取得
        selectSiteAndCommand();
        
        // バグじゃないので消さないで。
        // 対向サイトの業務サーバ数分処理を繰り返し実行する。
        HashMap opsServerParam = ServerRegIntMeasController.getParamMap();
        for (int serverCount = 1; serverCount <= opsServerCount; serverCount++) {
            oprationServerAccess(serverCount, opsServerParam);
        }

        /*
         * Thread処理状況確認
         * 全サーバThreadが終了するまで待ち合わせる
         */
        int timeOutCnt = 0;
        while (svThreadVec.size() > 0) {
            
            // 業務サーバのRMIの呼び出し処理(スレッド)の状況確認
            oprationServerAccessResult();
            
            // 取得できない場合は次の確認まで処理を待つ。
            // 確認回数の上限が来たら処理失敗として終了。
            try {
                Thread.sleep(interval);
            } catch (Exception e) {
                logHelper.writeErrorLog(SwitchSiteCL.functionName, "LY00029", e);
            }
            
            // 繰り返しがリトライ回数以上の場合、処理終了
            if (retryCount <= timeOutCnt) {
                isProcessSuccess = false;
                logHelper.writeErrorLog(SwitchSiteCL.functionName, "LY00030");
                break;
            }
            
            timeOutCnt++;
        }
    }
    
    /**
     * <p>[概 要] 業務サーバのRMI呼び出しを行う。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] ※serverSite, serverCountの値を必ず設定してください。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @param serverCount サーバ台数
     * @param opsServerParam 業務サーバパラメータ
     */
    private void oprationServerAccess(int serverCount, HashMap opsServerParam) {
        
        try {
        
            // 業務サーバ1台分のパラメータを取得する。
            String serverDataKey = serverSite + String.valueOf(serverCount);
            HashMap svDataMap = (HashMap) opsServerParam.get(serverDataKey);
            
            // 業務サーバへのRMI呼び出しスレッド実行
            operationSv = new SwitchOprationServerAccess(svDataMap, GekijinConstants.GEKIJIN_FLG_GEKIJIN_OPERATION, ServerAccess.FUNCTION_TYPE_CHANGE);
            operationSv.start();
    
            // スレッドをサーバスレッド格納用ベクターに登録
            svThreadVec.add(operationSv);
            
        } catch (Exception e) {
            isProcessSuccess = false;
            logHelper.writeErrorLog(SwitchSiteCL.functionName, "LY00028", e);
        }
        
    }
    
    /**
     * <p>[概 要] 業務サーバのRMI呼び出し結果取得。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     */
    private void oprationServerAccessResult() {
        
        try {
            for (int cnt = 0; cnt < svThreadVec.size(); cnt++) {
                
                ServerAccess svThread = (ServerAccess) svThreadVec.get(cnt);
                if (svThread.serverType == GekijinConstants.SERVER_TYPE_OPERATION) {
                    // サーバタイプが業務サーバの時
                    
                    // サーバ処理状況を取得
                    operationSv = (SwitchOprationServerAccess) svThread;
                    int svStatus = operationSv.getStatus();

                    if (svStatus == ServerAccess.SERVER_CALL_OK) {
                        // サーバ処理成功時
                        // サーバスレッド格納用ベクターから除去
                        svThreadVec.remove(cnt);

                    } else if (svStatus == ServerAccess.SERVER_CALL_NG) {
                        // サーバ処理失敗時
                        // サーバスレッド格納用ベクターから除去
                        svThreadVec.remove(cnt);
                        isProcessSuccess = false;

                    }
                    
                } 
            }
        } catch (Exception e) {
            logHelper.writeErrorLog(SwitchSiteCL.functionName, "LY00029", e);
        }
    }
    
    /**
     * <p>[概 要] 適切なパラメータ取得用のキーを取得する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] ※serverSite, serverCountの値を必ず設定してください。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     */
    protected void selectSiteAndCommand() {
        
        interval = ServerRegIntMeasController.getInterval();
        retryCount = ServerRegIntMeasController.getRetryCount();
        
        // 運用中サイトフラグをもとに対向サイトのパラメータ取得用のキーを取得する。
        if (switchSiteCL.getResultOperatingSiteFlg() == SwitchSiteCL.GENYOU_OPERATING) {
            serverSite = ServerRegIntMeasController.WEST_OPC_OPERATION;
            opsServerCount = ServerRegIntMeasController.getWestServerCount();
        } else {
            serverSite = ServerRegIntMeasController.EAST_OPC_OPERATION;
            opsServerCount = ServerRegIntMeasController.getEastServerCount();
        }
    }

    /**
     * <p>[概 要] 簡易しきい値定間隔計測開始処理の結果を最終結果に代入。</p>
     * <p>[詳 細] 処理の実行結果としてbooleanを返す。</p>
     * <p>[備 考] treu:成功, false:失敗。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @return isProcessSuccess 
     */
    protected boolean checkResult() {
        return isProcessSuccess;
    }
}

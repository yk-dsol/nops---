package jp.co.ntt_f.ops.switchsiteclient.support.general.switchsite;

import jp.co.ntt_f.ops.client.monitoring.monitoring.common.EventHistoryEntryThread;
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorymanage.eventhistorymanage.MoniterinigEventHistoryBO;
import jp.co.ntt_f.ops.switchsiteclient.base.log.DBLogHelper;
import jp.co.ntt_f.ops.switchsiteclient.base.log.LogHelperWrapper;

import java.util.HashMap;
import java.util.Map;

/**
 * <p>[概 要] サイト切替切戻のメイン処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2017/06/02 III-V1-5-1 新規。</p>
 * <p>Copyright(c) 2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.4 $</p>
 * @author 2017/06/02 土屋 裕児
 */
public class SwitchSiteMain extends Thread{
    
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SwitchSiteMain.java,v 1.4 2017/07/28 08:24:57 y-tuchiya Exp $";
    
    /**
     * サイト切替切戻処理の結果一覧。
     */
    private Map switchSiteResultMap = new HashMap();
    
    /**
     * サイト切替切戻画面のオブジェクト。
     */
    private SwitchSiteCL switchSiteCL = SwitchSiteCL.getInstance();
    
    /**
     * ログ出力用インスタンス
     */
    protected final LogHelperWrapper logHelper = new LogHelperWrapper();
    
    /**
     * DBログ出力用インスタンス
     */
    protected final DBLogHelper dbLogHelper = new DBLogHelper(switchSiteCL);
    
    /**
     * <p>[概 要] コンストラクタ。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     */
    public SwitchSiteMain() {
    }
    
    /**
     * <p>[概 要] サイト切替切戻の処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 全ての処理が終了した時点で閉じるボタンを活性化します。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     */
    public void run() {
        
        // サイト切替切戻処理の開始ログ出力
        logHelper.writeInformationLog(SwitchSiteCL.functionName, "LZ00106", new String[] {SwitchSiteCL.functionName});
        dbLogHelper.insertInformationDBLog(SwitchSiteCL.functionName, "LZ00106", new String[] {SwitchSiteCL.functionName});
        
        try {
            
            // サイト切替切戻の処理実行
            doMain();
            
        } catch (Exception e) {
            logHelper.writeFatalErrorLog(SwitchSiteCL.functionName, "CZ00102", e);
        } finally {
            
            // 実行結果確認
            checkSwitchSiteResult();
            
            // 全処理が終了した場合、必ず閉じるボタンを活性化する。
            switchSiteCL.getCloseButton().setEnabled(true);
        }
        
        // サイト切替切戻処理の終了ログ出力
        logHelper.writeInformationLog(SwitchSiteCL.functionName, "LZ00107", new String[] {SwitchSiteCL.functionName});
        dbLogHelper.insertInformationDBLog(SwitchSiteCL.functionName, "LZ00107", new String[] {SwitchSiteCL.functionName});
    }
    
    /**
     * <p>[概 要] サイト切替切戻の各処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     */
    private void doMain() {
        
        // 運用中サイトのＶＩＰ更新（閉塞）処理実行
        switchSiteResultMap.put(Integer.valueOf(SwitchSiteCL.OPERATION_VIP_CLOSE),
                new SwitchVIP(SwitchSiteCL.OPERATION_VIP_CLOSE).action());

        // 運用中サイトの運用中サイトフラグ更新処理実行
        switchSiteResultMap.put(Integer.valueOf(SwitchSiteCL.OPERATION_FLG_CHANGE),
                new SwitchOperatingSiteFlg(SwitchSiteCL.OPERATION_FLG_CHANGE).action());
        
        // 運用中サイトのＣＥルータ更新（閉塞）処理実行
        switchSiteResultMap.put(Integer.valueOf(SwitchSiteCL.OPERATION_CE_CLOSE),
                new SwitchCE(SwitchSiteCL.OPERATION_CE_CLOSE).action());
        
        // 対向サイトのＣＥルータ更新（開放）処理実行
        switchSiteResultMap.put(Integer.valueOf(SwitchSiteCL.OPPOSITE_CE_OPEN),
                new SwitchCE(SwitchSiteCL.OPPOSITE_CE_OPEN).action());
        
        // 対向サイトの運用中サイトフラグ更新処理実行
        switchSiteResultMap.put(Integer.valueOf(SwitchSiteCL.OPPOSITE_FLG_CHANGE),
                new SwitchOperatingSiteFlg(SwitchSiteCL.OPPOSITE_FLG_CHANGE).action());
        
        // 対向サイトのＶＩＰ更新（開放）処理実行
        switchSiteResultMap.put(Integer.valueOf(SwitchSiteCL.OPPOSITE_VIP_OPEN),
                new SwitchVIP(SwitchSiteCL.OPPOSITE_VIP_OPEN).action());
        
        // 簡易しきい値定間隔計測処理実行    
        switchSiteResultMap.put(Integer.valueOf(SwitchSiteCL.OPPOSITE_THRESHHOLD_START),
                new CallSvreRegIntMeas(SwitchSiteCL.OPPOSITE_THRESHHOLD_START).action());
        
    }
    
    /**
     * <p>[概 要] サイト切替切戻の処理結果を確認します。</p>
     * <p>[詳 細] 確認結果に対応したテキストメッセージの表示とダイアログ表示を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     */
    private void checkSwitchSiteResult() {
        
        // 全ての処理の結果を確認する。
        if (!checkResult(switchSiteResultMap)) {
            
            // 実行状況テキストボックスを異常終了のメッセージに変更に変更して、サイト切替切戻一部処理異常終了ダイアログする。
            switchSiteCL.getExcutionStatusLabel().setText("<html>&nbsp;" + SwitchSiteCL.functionName
                    + "が完了しました。<br>&nbsp;監視端末のログインを開始してください。<br>&nbsp;一部処理にエラーが発生しているため、システム管理者に連絡してください。");
            switchSiteCL.switchErrorDialog();
            
            // 1つでも処理が失敗していた場合、ダイアログを表示する。
        } else {
            
            // 実行状況テキストボックスを正常終了のメッセージに変更して、サイト切替切戻正常終了ダイアログを表示する。
            switchSiteCL.getExcutionStatusLabel().setText("<html>&nbsp;" + SwitchSiteCL.functionName
                    + "が完了しました。<br>&nbsp;監視端末のログインを開始してください。");
            switchSiteCL.switchSuccessDialog();
        }
    }
    
    /**
     * <p>[概 要] サイト切替切戻の処理結果を確認します。</p>
     * <p>[詳 細] 各処理の結果を判定して、失敗した処理があった場合、<br>
     *           サイト切替切戻一部処理異常終了ダイアログ用のメッセージを作成します。<br>
     *           全ての処理が正常終了の場合、操作履歴にイベント履歴を登録する。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @param switchSiteResultMap サイト切替切戻の処理結果
     * @return boolean true:全ての処理が成功, false:1つでも処理失敗
     */
    private boolean checkResult(Map switchSiteResultMap) {
        
        boolean result = true;
        
        for (int i = 1; i <= switchSiteResultMap.size(); i++) {
            
            // 実行結果が取得できない場合、処理結果を失敗にしてエラーメッセージ追加
            // ※本来は起こりえない
            if (switchSiteResultMap.get(Integer.valueOf(i)) == null) {
                result = false;
                switchSiteCL.createErraeDialogMessage(i);
            } 
            
            // 実行結果が失敗の場合、処理結果を失敗にしてエラーメッセージ追加
            String strResult = (String) switchSiteResultMap.get(Integer.valueOf(i));
            if (!Boolean.valueOf(strResult).booleanValue()) {
                result = false;
                switchSiteCL.createErraeDialogMessage(i);
            }
        }
        
        // 全ての処理が正常終了の場合、イベント履歴登録を行う。
        if (result) {
            
            // 対向サイト側が運用中を示す、運用中サイトフラグを取得する。
            int osflg = switchSiteCL.beforeOperatingSiteFlg == SwitchSiteCL.GENYOU_OPERATING
                            ? SwitchSiteCL.YOBI_OPERATING : SwitchSiteCL.GENYOU_OPERATING;
            
            // 操作履歴へのレコード登録呼び出し。
            for (int opcCD = 1; opcCD <= 2; opcCD++) {
                new EventHistoryEntryThread(setEventHistoryBO(opcCD), osflg).start();
            }
        }
        
        return result;
    }
    
    /**
     * <p>[概 要] イベント履歴登録を行うための値を登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param opcCD OPC識別CD
     * @return requestMessage イベント履歴登録パラメータ
     */
    private MoniterinigEventHistoryBO setEventHistoryBO(int opcCD) {

        MoniterinigEventHistoryBO requestMessage = new MoniterinigEventHistoryBO();
        
        // 送信元機能名を設定
        requestMessage.setSenderFunctionName(SwitchSiteCL.functionName);
        // 電文ＩＤを設定
        if(switchSiteCL.getResultOperatingSiteFlg() == SwitchSiteCL.GENYOU_OPERATING) {
            // サイト切替の電文ＩＤを設定
            requestMessage.setMessageId("IB0001");
        }else if(switchSiteCL.getResultOperatingSiteFlg() == SwitchSiteCL.YOBI_OPERATING) {
            // サイト切戻の電文ＩＤを設定
            requestMessage.setMessageId("IB0002");
        }
        // 送信元機能IDを設定
        requestMessage.setSenderFunctionId(SwitchSiteCL.FUNCTION_ID);
        // 東西ＯＰＣ識別ＣＤを設定
        requestMessage.setOpcSbtCd(opcCD);
        // イベント内容を設定
        requestMessage.setEventNaiyo(SwitchSiteCL.functionName + "完了");
        // 項番IDを設定
        requestMessage.setItemNumId(MoniterinigEventHistoryBO.ITEMNUMID_OTHER);

        return requestMessage;
    }
}

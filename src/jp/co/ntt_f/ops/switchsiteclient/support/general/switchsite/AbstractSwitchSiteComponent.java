package jp.co.ntt_f.ops.switchsiteclient.support.general.switchsite;

import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
import jp.co.ntt_f.ops.switchsiteclient.base.log.DBLogHelper;
import jp.co.ntt_f.ops.switchsiteclient.base.log.LogHelperWrapper;

/**
 * <p>[概 要] サイト切替切戻処理の抽象クラスです。</p>
 * <p>[詳 細] サイト切替切戻の各処理のテンプレート処理を行う。<br>
 *            actionメソッド実行時に以下の順に処理を実行します。<br>
 *            １．初期処理                  サイト切替画面の対象処理を実行中に変更<br>
 *            ２．業務ロジック               【実装必須】<br>
 *            ３．実行結果確認処理  【実装必須】<br>
 *            ４．終了処理                  実行結果をもとに対象処理の画面描画を変更<br>
 *            サブクラスにおいて業務ロジックは実装必須になっています。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2017/06/01 III-V1-5-1 新規。</p>
 * <p>Copyright(c) 2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 2017/06/01 土屋 裕児
 */
abstract class AbstractSwitchSiteComponent {
    
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractSwitchSiteComponent.java,v 1.3 2017/06/29 09:00:38 y-tuchiya Exp $";
    
    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "AbstractSwitchSiteComponent";
    
    /**
     * 端末共通情報を取得です。
     */
    private ClientCommonInfo comInfo = ClientCommonInfo.getInstance();
    
    /**
     * サイト切替切戻画面のオブジェクト。
     */
    protected SwitchSiteCL switchSiteCL = SwitchSiteCL.getInstance();
    
    /**
     * サイト切替切戻処理を識別するためのCD。
     * ※SwitchSiteCL.javaのサイト切替切戻の処理(CD)に定数で管理。
     */
    protected int processingCD = 0;
    
    /**
     * 処理の実行結果判定用のフラグ。
     * ※サブクラスにて処理成功時に更新してください。
     */
    protected boolean isSuccess = false;
    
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
     * <p>[詳 細] インスタンスのパラメータ(サイト切替切戻の処理(CD))を取得する。</p>
     * <p>[備 考] サブクラスにて処理成功時にisSuccessを更新してください。。</p>
     * <p>[履 歴] 2017/06/01 III-V1-5-1 新規</p>
     * @param processingCD サイト切替切戻の処理(CD)
     */
    AbstractSwitchSiteComponent(int processingCD) {
        this.processingCD = processingCD;
    }
    
    /**
     * <p>[概 要] テンプレートの処理を実行する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] サイト切替切戻の各処理で継承します。</p>
     * <p>[履 歴] 2017/06/01 III-V1-5-1 新規</p>
     * @return Boolean 処理実行結果
     */
    public final String action() {
        
        String functionName = SwitchSiteCL.functionName;
        String[] processName = new String[] {(String) switchSiteCL.getSwitchProcessingItemList().get(processingCD - 1)};
        
        // 処理の開始ログを出力する。
        logHelper.writeInformationLog(functionName, "LZ00106", processName);

        try {

            // 初期処理
            init();

            // 処理実行
            doMain();
            
            // 実行結果確認処理
            isSuccess = checkResult();
            
        } catch (Exception e) {
            logHelper.writeErrorLog(functionName, "LY00016", processName, e);
        } finally {
            // 終了処理
            fin();
        }
        
        // 処理の実行結果をログ出力する。
        if (isSuccess) {
            logHelper.writeInformationLog(functionName, "LY00017", processName);
        } else {
            logHelper.writeErrorLog(functionName, "LY00018", processName);
            
            // CEルータ,VIPの処理の場合、失敗した機器のIPアドレスをログに登録する。
            if (SwitchSiteCL.OPERATION_CE_CLOSE == processingCD
                    || SwitchSiteCL.OPPOSITE_CE_OPEN == processingCD
                    || SwitchSiteCL.OPERATION_VIP_CLOSE == processingCD
                    || SwitchSiteCL.OPPOSITE_VIP_OPEN == processingCD) {
                dbLogHelper
                        .insertErrorDBLog(functionName, "LY00025",
                                new String[] {(String) switchSiteCL
                                        .getSwitchProcessingItemList().get(processingCD - 1),
                                        switchSiteCL.createErrorIpMessage(processingCD)});
            } else {
                dbLogHelper.insertErrorDBLog(functionName, "LY00018", processName);
            }
        }
        
        // 処理の終了ログを出力する。
        logHelper.writeInformationLog(functionName, "LZ00107",  processName);
        
        return String.valueOf(isSuccess);

    }
    
    /**
     * <p>[概 要] 【初期処理】 サイト切替切戻画面の表示切替(実行中)。</p>
     * <p>[詳 細] 各処理の処理状態を実行中に変更します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/01 III-V1-5-1 新規</p>
     */
    private void init() {
        
        // サイト切替切戻画面のテーブルオブジェクト取得と処理項目、処理状態の変更(実行中)
        switchSiteCL = SwitchSiteCL.getInstance();
        BaseTable table = switchSiteCL.getProcessingStateTable();
        switchSiteCL.changeTableRow((BaseTableRow) table.getTableRow(processingCD), SwitchSiteCL.RUNNING);
        
        // 再描画
        table.revalidate();
        table.repaint();
    }
    
    /**
     * <p>[概 要] 【処理実行】 業務処理のメソッド。</p>
     * <p>[詳 細] サブクラスにて実装。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/01 III-V1-5-1 新規</p>
     */
    abstract protected void doMain();
    
    /**
     * <p>[概 要] 【実行結果確認処理】 実行結果の確認メソッド。</p>
     * <p>[詳 細] サブクラスにて実装。</p>
     * <p>[備 考] treu:成功, false:失敗。</p>
     * <p>[履 歴] 2017/06/01 III-V1-5-1 新規</p>
     * @return boolean 処理の実行結果
     */
    abstract protected boolean checkResult();
    
    /**
     * <p>[概 要] 【終了処理】 サイト切替切戻画面の表示切替(完了 or 異常終了)。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/6/01 III-V1-5-1 追加</p>
     */
    private void fin() {
        
        // サイト切替切戻画面のテーブルオブジェクト取得
        BaseTable table = switchSiteCL.getProcessingStateTable();
        
        // 処理の実行結果に対応する処理項目、処理状態の変更(完了 or 異常終了)
        if (isSuccess) {
            switchSiteCL.changeTableRow((BaseTableRow) table.getTableRow(processingCD), SwitchSiteCL.SUCCESS);
        } else {
            switchSiteCL.changeTableRow((BaseTableRow) table.getTableRow(processingCD), SwitchSiteCL.ERROR);
        }
        
        // 再描画
        table.revalidate();
        table.repaint();
    }

}

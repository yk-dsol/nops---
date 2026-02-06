package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
// CWK2-0037 FC2 追加行
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.monitoring.bizcomponent.base.AbstractMonitoringBusinessComponent;

/**
 * <p>[概 要] 監視サーバに配備される監視業務のビジネスコンポーネントの骨格実装です。</p>
 * <p>[詳 細] jp.co.ntt_f.ops.monitoring.bizcomponent.base.AbstractMonitoringBusinessComponent を拡張し、
 *            いくつかのヘルパーメソッドを追加しています。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/07 CWK2-0037 FC2 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伴 宏瑛
 * @author 2006/08/07 鈴木 加奈 CWK2-0037 FC2 故障対応
 */
public abstract class AbstractMonitorMonitoringBC
    extends AbstractMonitoringBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractMonitorMonitoringBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected AbstractMonitorMonitoringBC() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    protected AbstractMonitorMonitoringBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 電文の妥当性チェックエラー時のログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected final void writeMsgValidLog() {
        writeErrorLog("LZ00105", null);
    }

    /**
     * <p>[概 要] データが取得できなかった場合のログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageValues メッセージのプレースホルダに設定する文字列
     */
    protected final void writeNoDataLog(String[] messageValues) {
        writeWarningLog("LZ00108", messageValues);
    }

    /**
     * <p>[概 要] 警報情報が取得できなかった場合のログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected final void writeNoAlarmInfoLog() {
        String[] messageValues = new String[]{getFunctionName()};
        // CWK2-0037 FC2 修正行
        //writeWarningLog("LA00010", messageValues);
        writeInfoLog("LA00010", messageValues);
    }

    /**
     * <p>[概 要] 処理異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージ ID
     * @param messageValues メッセージのプレースホルダに設定する文字列
     */
    protected final void writeErrorLog(
        String messageId,
        String[] messageValues
    ) {
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(getFunctionName());
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(messageValues);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージ ID
     * @param messageValues メッセージのプレースホルダに設定する文字列
     */
    protected final void writeWarningLog(
        String messageId,
        String[] messageValues
    ) {
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(getFunctionName());
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(messageValues);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 情報ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0037 FC2 対応により追加。</p>
     * @param messageId メッセージ ID
     * @param messageValues メッセージのプレースホルダに設定する文字列
     */
    protected final void writeInfoLog(
        String messageId,
        String[] messageValues
    ) {
        InformationLogHelper logHelper = new InformationLogHelper();
        logHelper.setExecutorName(getFunctionName());
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(messageValues);
        logHelper.writeLog();
    }

}

/*
 * $Log: AbstractMonitorMonitoringBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

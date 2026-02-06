package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
// CWK2-0037 FC2 追加行
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;

/**
 * <p>[概 要] 通信サーバに配備される監視業務のビジネスコンポーネントの骨格実装です。</p>
 * <p>[詳 細] jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent を拡張し、
 *            いくつかのヘルパーメソッドを追加しています。</p>
 * <p>[備 考] (以下を参照)</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/07 CWK2-0037 FC2 対応。
 *            2006/08/07 CWK2-0038 FC2 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 * @author 2006/08/07 鈴木 加奈 CWK2-0037 FC2 故障対応
 * @author 2006/08/07 鈴木 加奈 CWK2-0038 FC2 故障対応
 */
public abstract class AbstractMonitorMediationBC
    extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractMonitorMediationBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected AbstractMonitorMediationBC() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    protected AbstractMonitorMediationBC(BusinessComponentContext context) {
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
        //writeErrorLog("LA00010", messageValues);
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
     * <p>[履 歴] CWK2-0037 FC2、CWK2-0038 FC2 対応により追加。</p>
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
 * $Log: AbstractMonitorMediationBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

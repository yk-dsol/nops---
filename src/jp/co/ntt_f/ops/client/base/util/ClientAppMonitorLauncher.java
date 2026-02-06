package jp.co.ntt_f.ops.client.base.util;

import java.io.File;
import java.io.IOException;
import java.util.Hashtable;

import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;
import jp.co.nttcom.raspberry.services.control.IRaspberryInitializer;

import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;

/**
 * <p>[概 要] 端末 AP 監視ツールのランチャーです。</p>
 * <p>[詳 細] 端末 AP 監視ツールを起動するための部品です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2007/03/19 故障管理ID:0000200 対応により追加。
 *            2017/06/15 III-V1-4 対応。</p>
 * <p>Copyright(c) 2007,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 2007/03/19 重井 真 初版
 * @author 2017/06/15 小池 弘幸 変更
 */
public final class ClientAppMonitorLauncher implements IRaspberryInitializer {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ClientAppMonitorLauncher.java,v 1.2 2017/06/20 04:33:10 h-koike Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ClientAppMonitorLauncher() {
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 端末 AP 監視ツールを起動します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/15 III-V1-4 変更</p>
     * @param args 初期処理に必要なパラメータを格納した Hashtable
     * @throws ComwareAppInitFinException 端末 AP 監視ツールを起動できない場合
     */
    public void initialize(Hashtable args) throws ComwareAppInitFinException {

        // コンソールログファイルのパス名を取得する
        String consoleLog = getConsoleLogFileName();
        //III-V1-4 対応 追加開始
        Process process = null;
        //III-V1-4 対応 追加終了

        // 端末 AP 監視ツールのパス名を編集する
        StringBuffer sb = new StringBuffer();
        sb.append('"');
        sb.append(System.getProperty("raspberry.home"));
        sb.append(File.separatorChar);
        sb.append(AdhocConfigMap.get(AdhocConfigMapKeys.APP_NAME));
        sb.append(File.separatorChar);
        sb.append("monitor");
        sb.append(File.separatorChar);
        sb.append("ClientAppMonitor.exe");
        sb.append('"');
        
        try {
            String[] cmdArray = new String[2];
            cmdArray[0] = sb.toString();
            cmdArray[1] = "\"" + consoleLog + "\"";

            // 端末 AP 監視ツールを起動する
            //III-V1-4 対応 変更開始
            //Runtime.getRuntime().exec(cmdArray);
            process = Runtime.getRuntime().exec(cmdArray);
            //III-V1-4 対応 変更終了
        } catch (IOException ioEx) {
            throw new ComwareAppInitFinException(ioEx, ioEx.getMessage());
        //III-V1-4 対応 追加開始
        } finally {
            try {
                if(process != null){
                    if(process.getErrorStream() != null){
                        process.getErrorStream().close();
                    }
                    if(process.getInputStream() != null){
                        process.getInputStream().close();
                    }
                    if(process.getOutputStream() != null){
                        process.getOutputStream().close();
                    }
                }
            } catch(IOException ioEx) {
                throw new ComwareAppInitFinException(ioEx, ioEx.getMessage());
            }
        //III-V1-4 対応 追加終了
        }

    }

    /**
     * <p>[概 要] コンソールログファイルのパス名を返します。</p>
     * <p>[詳 細] システムプロパティ ops.consolelog に指定されたパス名を
     *            正規化して得られたパス名を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return コンソールログファイルのパス名
     * @throws ComwareAppInitFinException システムプロパティ ops.consolelog を取得できない、
     *                                     またはパス名を正規化できない場合
     */
    private String getConsoleLogFileName() throws ComwareAppInitFinException {

        String consoleLog = System.getProperty("ops.consolelog");

        if ((consoleLog == null) || (consoleLog.length() == 0)) {
            throw new ComwareAppInitFinException("Could not get a property \"ops.consolelog\"");
        }

        File file = new File(consoleLog);

        if (!file.canRead()) {
            throw new ComwareAppInitFinException("Can't read " + consoleLog);
        }

        try {
            consoleLog = file.getCanonicalPath();
        } catch (IOException ioEx) {
            throw new ComwareAppInitFinException(ioEx, ioEx.getMessage());
        }

        return consoleLog;

    }

}

/*
 * $Log: ClientAppMonitorLauncher.java,v $
 * Revision 1.2  2017/06/20 04:33:10  h-koike
 * III-V1-4 APポーティング：コーディング完了
 *
 */

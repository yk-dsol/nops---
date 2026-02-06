package jp.co.ntt_f.ops.client.monitoring.monitoring.accominfodetail.tracert;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.constants.ClientCommonPathConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] トレースルートの引数情報を取得します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/02/15 CWK2-0089 SI3 対応。
 *            2006/05/29 CWK2-0157 SP  対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 * @author 2006/02/15 橋本 浩一 CWK2-0089 SI3 バグ修正
 * @author 2006/05/29 原口 雅則 CWK2-0157 SP  バグ修正
 */
public final class TraceRouteDispAttribute {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TraceRouteDispAttribute.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 機能名に通信状況確認の画面名を設定します。
     */
    private static final String EXECUTOR_NAME = "通信状況確認";

    // CWK2-0157 SP 削除開始
    ///**
    // * システムエラーの場合に出力する異常ログのメッセージＩＤです。
    // */
    //private static final String SYSTEM_ERROR_LOG = "LZ00104";
    // CWK2-0157 SP 削除終了

    // CWK2-0157 SP 追加開始
    /**
     * パラメータ設定値エラーの場合に出力する警告ログのメッセージＩＤです。
     */
    private static final String PARAMETER_ERROR_LOG = "LA00034";
    // CWK2-0157 SP 追加終了

    /**
     * 属性情報格納ディレクトリ名です。
     */
    private static final String TRACEROUTE_PROPS_DIR = "apconfig";

    /**
     * 属性情報プロパティーファイル名です。
     */
    private static final String TRACEROUTE_PROPS_NAME = "TraceRoute.properties";

    /**
     * 属性情報よりトレースルートオプションを取得する為のキーです。
     */
    private static final String[] ATTR_TRACEROUTE_KEY = {"TraceRoute.key1", "TraceRoute.key2"};

    /**
     * 属性情報よりトレースルートオプションの値を取得する為のキーです。
     */
    private static final String[] ATTR_TRACEROUTE_ORDER = {"TraceRoute.value1", "TraceRoute.value2"};

    /**
     * トレースルートオプションです。
     */
    private static final String[] TRACEROUTE_KEY = {"-h", "-w"};

    /**
     * トレースルートオプションの最大値です。
     */
    private static final int[] TRACEROUTE_MAX_VALUES = {30, 5000};

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static TraceRouteDispAttribute thisInstance = new TraceRouteDispAttribute();

    /**
     * 属性情報のプロパティーファイルです。
     */
    private Properties props;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 外部からのインスタンス化を禁止します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private TraceRouteDispAttribute() {
    }

    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    public static TraceRouteDispAttribute getInstance() {
        thisInstance.loadProps();
        return thisInstance;
    }

    /**
     * <p>[概 要] トレースルートの引数情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return トレースルートの引数情報
     */
    public String getAttribute() {

        int value = NullValueConstants.INT_NULL;
        String options = "";
        // トレースルートのプロパティーファイルがある場合
        if (props != null) {
            StringBuffer sbOptions = new StringBuffer(" ");
            // ソートキー、並べ替え順を全て取得します。
            for (int i = 0; i < ATTR_TRACEROUTE_KEY.length; i++) {
                String key = StringUtil.toEmptyString(props.getProperty(ATTR_TRACEROUTE_KEY[i]));
                String val = StringUtil.toEmptyString(props.getProperty(ATTR_TRACEROUTE_ORDER[i]));

                // トレースルートオプションの値を数値変換する
                try {
                    value = Integer.parseInt(val);
                } catch (Exception nfex) {
                    // 変換できない場合は値を設定しない
                    // 警告ログを出力する
                    writeWarningLog(nfex);
                }

                // トレースルートオプションの値の最大値取得処理
                int defaultMaxValues = 0;
                for (int j = 0; j < TRACEROUTE_KEY.length; j++) {
                    if (TRACEROUTE_KEY[j].equals(key)) {
                        // トレースルートオプションの値の最大値取得
                        defaultMaxValues = TRACEROUTE_MAX_VALUES[j];
                        break;
                    }
                }
                // トレースルートオプションの値の最大値チェック
                if (defaultMaxValues < value || value < 1) {
                    // トレースルートオプションの値の最大値を超えていた場合
                    // 値が0以下の数値の場合
                    // デフォルト値になるようにオプションを空文字にする
                    key = "";
                    // 警告ログを出力する
                    writeWarningLog(new Exception("value Parameter Error"));
                }
                if (!"".equals(key)) {
                    // トレースルートオプションが空文字でない場合にオプション付加を行う
                    sbOptions.append(key).append(" ").append(value).append(" ");
                }
            }
            options = sbOptions.toString();
        }
        return options;
    }

    /**
     * <p>[概 要] 属性情報のプロパティーファイルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void loadProps() {
        if (props == null) {
            // プロパティオブジェクトを生成
            props = new Properties();
            // クライアント設定ディレクトリのパスを取得
            String configPath = ClientCommonPathConstants.OPS_ROOT_PATH
                                + ClientUtil.FILE_SEPARATOR
                                + TRACEROUTE_PROPS_DIR
                                + ClientUtil.FILE_SEPARATOR;
            // CWK2-0089 SI3 修正開始
            // try {
            //     // 入力ストリームを生成
            //     FileInputStream inputStream = new FileInputStream(configPath + TRACEROUTE_PROPS_NAME);
            //     // プロパティファイルの読込み
            //     props.load(inputStream);
            //     // 入力ストリームを閉じる
            //     inputStream.close();
            // } catch (Exception e) {
            //     props = null;
            // }
            FileInputStream inputStream = null;
            try {
                // 入力ストリームを生成
                inputStream = new FileInputStream(configPath + TRACEROUTE_PROPS_NAME);
                // プロパティファイルの読込み
                props.load(inputStream);
            } catch (Exception e) {
                props = null;
            } finally {
                try {
                    if (inputStream != null) {
                        // 入力ストリームを閉じる
                        inputStream.close();
                    }
                } catch (IOException e) {
                    // IOException例外はcatchするが、処理は継続させる
                    // ここでは何も処理は行なわない
                }
            }
            // CWK2-0089 SI3 修正終了
        }
    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e 警告ログの出力原因となった例外
     */
    private void writeWarningLog(Exception e) {
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(EXECUTOR_NAME);
        // CWK2-0157 SP 修正開始
        //logHelper.setMessageId(SYSTEM_ERROR_LOG);
        logHelper.setMessageId(PARAMETER_ERROR_LOG);
        // CWK2-0157 SP 修正終了
        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
        // CWK2-0157 SP 削除行
        //logHelper.setException(e);
        logHelper.writeLog();
    }

}

/*
 * $Log: TraceRouteDispAttribute.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

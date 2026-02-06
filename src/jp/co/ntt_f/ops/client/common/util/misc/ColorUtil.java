package jp.co.ntt_f.ops.client.common.util.misc;

import java.awt.Color;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import jp.co.nttcom.parts.io.ComwareConfigAccessException;
import jp.co.nttcom.parts.io.ConfigInformation;
import jp.co.nttcom.parts.io.ConfigManager;

import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;

/**
 * <p>[概 要] 色情報に関するユーティリティメソッドのコレクションです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスは static メソッドのみ提供しますが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/15 v2_2-52 追加</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/15 重井 真 初版
 */
public final class ColorUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ColorUtil.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 色情報設定ファイルの格納ディレクトリです。
     */
    private static final String COLOR_CONFIG_DIR = "color";

    /**
     * HTML カラーコードの正規表現です。
     */
    private static final Pattern PATTERN_HTML_COLOR = Pattern.compile("^#\\p{XDigit}{6}?$");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private ColorUtil() {
    }

    /**
     * <p>[概 要] 色情報を格納したマップを生成します。</p>
     * <p>[詳 細] 色情報のデフォルト値と色情報設定ファイルに定義された
     *            色情報をマージし、結果を新しいマップに格納して返します。</p>
     * <p>[備 考] (以下を参照)</p>
     * <ol type="1">
     * <li>デフォルト色情報の設定形式については、キーを色情報定義クラスの
     *     public フィールド名、値をその public フィールドに設定する色情報
     *     (java.awt.Color クラスのインスタンス) とします。</li>
     * <li>デフォルト色情報には色情報定義クラスの全 public フィールド名が
     *     格納されていなければなりません。
     *     なお、キーが欠落していてもこのメソッドで例外はスローされませんが、
     *     そのキーに対応する public フィールドを参照している箇所で何らかの
     *     例外がスローされることになります。</li>
     * <li>返されるマップは読み取り専用となります。</li>
     * </ol>
     * @param typeEn 色情報名 (英名)
     * @param typeJa 色情報名 (和名)
     * @param defaultColors デフォルト色情報 (を格納したマップ)
     * @return 色情報を格納したマップ
     */
    public static Map createColorConfigMap(
        String typeEn,
        String typeJa,
        Map defaultColors
    ) {

        Map colors = null;

        // 色情報設定ファイルのフルパスを編集する
        String fileName = getColorConfigFileName(typeEn);

        try {
            // 色情報設定ファイルを読み込む
            ConfigInformation config = ConfigManager.loadConfig(fileName);

            Map map = new HashMap();
            Set entries = defaultColors.entrySet();
            Iterator it = entries.iterator();

            // デフォルト色情報と色情報設定ファイルの定義内容をマージする
            while (it.hasNext()) {
                Entry entry = (Entry)it.next();
                String fieldName = (String)entry.getKey();
                String htmlColorCode = config.getParameter(fieldName);

                if (htmlColorCode == null) {
                    // public フィールド名に該当する色情報が未定義の場合は
                    // 警告ログを出力し、色情報についてはデフォルト値を
                    // 使用するよう設定する
                    writeWarningLog(typeJa, "LJ06002", new String[] {fieldName}, null);
                    map.put(fieldName, entry.getValue());
                } else {
                    Matcher matcher = PATTERN_HTML_COLOR.matcher(htmlColorCode);

                    if (matcher.matches()) {
                        // 色情報設定ファイルの色情報がHTMLカラーコード形式の場合は
                        // そのHTMLカラーコードを使用する
                        map.put(fieldName, createColor(htmlColorCode));
                    } else {
                        // 色情報設定ファイルの色情報がHTMLカラーコード形式でない場合は
                        // 警告ログを出力し、色情報についてはデフォルト値を使用するよう
                        // 設定する
                        writeWarningLog(typeJa, "LJ06003", new String[] {fieldName}, null);
                        map.put(fieldName, entry.getValue());
                    }
                }
            }

            // このメソッドが返すマップは読み取り専用とする
            colors = Collections.unmodifiableMap(map);
        } catch (ComwareConfigAccessException configEx) {
            // ファイルアクセスエラーが発生した場合は警告ログを出力し、
            // 全ての色情報についてデフォルト値を使用するよう設定する
            writeWarningLog(typeJa, "LJ06001", new String[] {typeJa, typeJa}, configEx);
            colors = defaultColors;
        }

        return colors;

    }

    /**
     * <p>[概 要] 色情報設定ファイルのフルパスを編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param typeEn 色情報名 (英名)
     * @reutrn 色情報設定ファイルのフルパス
     */
    private static String getColorConfigFileName(String typeEn) {

        StringBuffer sb = new StringBuffer();
        sb.append(System.getProperty("raspberry.home"));
        sb.append(ClientUtil.FILE_SEPARATOR);
        sb.append(AdhocConfigMap.get(AdhocConfigMapKeys.APP_NAME));
        sb.append(ClientUtil.FILE_SEPARATOR);
        sb.append(COLOR_CONFIG_DIR);
        sb.append(ClientUtil.FILE_SEPARATOR);
        sb.append(typeEn);
        sb.append(".xml");

        return sb.toString();

    }

    /**
     * <p>[概 要] HTML カラーコードから java.awt.Color のインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param htmlColorCode HTML カラーコード
     * @return java.awt.Color のインスタンス
     */
    private static Color createColor(String htmlColorCode) {

        int r = Integer.parseInt(htmlColorCode.substring(1, 3), 16);
        int g = Integer.parseInt(htmlColorCode.substring(3, 5), 16);
        int b = Integer.parseInt(htmlColorCode.substring(5), 16);

        return new Color(r, g, b);

    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param typeJa 色情報名 (和名)
     * @param messageId メッセージ ID
     * @param messageValues メッセージのプレースホルダに設定する値の配列
     * @param t 警告ログの出力原因となった例外
     */
    private static void writeWarningLog(
        String typeJa,
        String messageId,
        String[] messageValues,
        Throwable t
    ) {

        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(typeJa + "色情報取得処理");
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(messageValues);
        logHelper.setException(t);
        logHelper.writeLog();

    }

}

/*
 * $Log: ColorUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

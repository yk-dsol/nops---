package jp.co.ntt_f.ops.base.util.log;

import java.util.HashMap;
import java.util.Map;

import jp.co.nttcom.parts.io.MessageHandler;

//CWK2-0039SP 追加開始
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.Set;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
//CWK2-0039SP 追加終了

/**
 * <p>[概 要] システム異常ログを出力するためのヘルパークラスです。</p>
 * <p>[詳 細] オブジェクトのフィールドに設定された内容からシステム異常ログを
 *            出力します。このクラスの利用者は以下のフィールドに値を設定後、
 *            writeLog メソッドを実行して下さい。</p>
 * <ul>
 * <li>実行機能名</li>
 * <li>ユーザ ID</li>
 * <li>メッセージ ID</li>
 * <li>メッセージのプレースホルダに埋め込む値（任意）</li>
 * <li>システム異常ログの出力原因となった例外</li>
 * </ul>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.3.1, Raspberry 1.3.7</p>
 * <p>[履 歴] CWK2-0039SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 * @author 2006/04/14 重井 真 CWK2-0039SP ログ改善
 */
public class FatalErrorLogHelper extends ErrorLogHelper {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FatalErrorLogHelper.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ログメッセージと端末メッセージのマップです。
     */
    private static final Map CONVERSION_MAP;

    static {
        CONVERSION_MAP = new HashMap();
        CONVERSION_MAP.put("LZ00101", "CZ00101");
        CONVERSION_MAP.put("LZ00104", "CZ00102");
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public FatalErrorLogHelper() {
        super();
        logLevel = MessageHandler.FATAL;
        logType = LogType.FATAL_ERROR;
    }

    /**
     * <p>[概 要] 端末メッセージのメッセージ ID を返します。</p>
     * <p>[詳 細] システム異常ログに出力したログメッセージに対応する端末メッセージの
     *            メッセージ ID を返します。</p>
     * <p>[備 考] (以下を参照)</p>
     * <ol type="1">
     * <li>このメソッドは、端末とのインターフェースが必要となる業務プログラムの
     *     プロセッサでのみ使用する特別なメソッドです。</li>
     * <li>ログメッセージと端末メッセージの関連付けは、このクラスの静的変数に
     *     記述します。これは関連付けそのものはシステム導入以降変更されることが
     *     ないためです。</li>
     * <li>対応するメッセージが存在しない場合は null を返します。</li>
     * </ol>
     * @return ログメッセージに対応する端末メッセージのメッセージ ID
     */
    public String getDialogMessageId() {
        return (String)CONVERSION_MAP.get(messageId);
    }

    /**
     * <p>[概 要] 端末メッセージを返します。</p>
     * <p>[詳 細] システム異常ログに出力したログメッセージに対応する端末メッセージを
     *            返します。</p>
     * <p>[備 考] (以下を参照)</p>
     * <ol type="1">
     * <li>このメソッドは、端末とのインターフェースが必要となる業務プログラムの
     *     プロセッサでのみ使用する特別なメソッドです。</li>
     * <li>ログメッセージと端末メッセージの関連付けは、このクラスの静的変数に
     *     記述します。これは関連付けそのものはシステム導入以降変更されることが
     *     ないためです。</li>
     * <li>メッセージに定義するプレースホルダの個数は、関連付けられたメッセージ同士で
     *     一致しなければなりません。そうでない場合、動作は保証されません。</li>
     * <li>対応するメッセージが存在しない場合は null を返します。</li>
     * </ol>
     * @return ログメッセージに対応する端末メッセージ
     */
    public String getDialogMessage() {

        if (MH == null) {
            return null;
        }

        String dialogMsgId = getDialogMessageId();

        if (dialogMsgId == null) {
            return null;
        }

        return MH.format(dialogMsgId, messageValues);

    }

    /**
     * <p>[概 要] ログメッセージを返します。</p>
     * <p>[詳 細] オブジェクトのフィールドに設定されている内容から
     *            ログメッセージを編集し、編集した結果を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0039SP 対応により追加。</p>
     * @return ログメッセージ
     */
    protected String toLogMessage() {

        String message = super.toLogMessage();

        if (exception == null) {
            return message;
        }

        // exception フィールドに設定されている例外の型が BusinessComponent
        // Exception ならコンテキストを取得する。
        // ただし、BusinessComponentException を静的に参照すると JDK1.3 で
        // コンパイルエラーが発生するため (BusinessComponentException では
        // 例外連鎖機能を使用しているがこの機能は JDK1.4 以降で使用可能)、
        // リフレクションを用いて動的に取得する
        BusinessComponentContext context = null;

        try {
            // コンテキストは BusinessComponentException が提供する
            // getBusinessComponentContext メソッドにて取得する
            Class clazz = exception.getClass();
            Method method = clazz.getDeclaredMethod("getBusinessComponentContext", null);
            method.setAccessible(true);
            context = (BusinessComponentContext)method.invoke(exception, null);
        } catch (Exception ex) {
            // リフレクションに失敗した場合は例外の型が BusinessComponentException
            // 以外の型であるとみなして何もせずに処理を終了する
            return message;
        }

        // BusinessComponentException にコンテキストが設定されていない場合は
        // 何もせずに処理を終了する
        if (context == null) {
            return message;
        }

        Set keys = context.keySet();

        // コンテキストが空の場合は何もせずに処理を終了する
        if (keys.isEmpty()) {
            return message;
        }

        // コンテキストを空でない場合はログメッセージの最後に
        // コンテキストのダンプ (文字列表現) を追加する
        String lineSeparator = System.getProperty("line.separator");
        StringBuffer sb = new StringBuffer(BUFFER_SIZE);
        sb.append(message);
        sb.append("========== ビジネスコンポーネントコンテキスト ==========");
        sb.append(lineSeparator);

        for (Iterator it = keys.iterator(); it.hasNext();) {
            String key = (String)it.next();
            //sb.append("Key = {");
            sb.append(key);
            sb.append(" = {");
            //sb.append("} Value = {");
            sb.append(context.get(key));
            sb.append('}');
            sb.append(lineSeparator);
        }

        return new String(sb);

    }

}

/*
 * $Log: FatalErrorLogHelper.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

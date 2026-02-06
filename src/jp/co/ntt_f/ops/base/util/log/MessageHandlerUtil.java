package jp.co.ntt_f.ops.base.util.log;

import jp.co.nttcom.parts.io.MessageHandler;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;

/**
 * <p>[概 要] MessageHandler を扱うためのユーティリティメソッドコレクションです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] このクラスの実装は AdhocConfigMap と MessageHandler に
 *            依存しています。このため、このクラスが最初に参照される
 *            時点で上記クラスの初期処理が正常終了している必要がある
 *            点に注意して下さい。</p>
 * <p>[同 期] スレッドセーフ - このクラスは static メソッドのみ提供しますが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class MessageHandlerUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MessageHandlerUtil.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private MessageHandlerUtil() {
    }

    /**
     * <p>[概 要] MessageHandlingHelper のインスタンスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] ドメイン名は jp.co.ntt_f.base.services.control.AdhocConfigMap から
     *            取得するため、このメソッドが呼び出されるまでに AdhocConfigMap を
     *            初期化しておく必要がある点に注意して下さい。</p>
     * @param clazz このメソッドを呼び出すオブジェクトのクラス
     * @return MessageHandlingHelper のインスタンス
     */
    public static MessageHandlingHelper getMessageHandlingHelper(Class clazz) {
        return new MessageHandlingHelper(
            AdhocConfigMap.get(AdhocConfigMapKeys.MESSAGE_TEMPLATE), clazz);
    }

    /**
     * <p>[概 要] メッセージファイルから指定されたメッセージ ID に該当するメッセージを
     *            取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] メッセージ ID に該当するメッセージが存在しない場合はその旨を示す
     *            メッセージを返します。</p>
     * @param messageId メッセージID
     * @return メッセージ
     */
    public static String getMessage(String messageId) {
        return getMessage(messageId, null);
    }

    /**
     * <p>[概 要] メッセージファイルから指定されたメッセージ ID に該当するメッセージを
     *            取得します。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>メッセージファイルから指定されたメッセージ ID に該当するメッセージを
     *     取得します。</li>
     * <li>取得したメッセージ内のプレースホルダを指定されたパラメータの内容に
     *     置換します。</li>
     * <li>置換した結果をメッセージとして返します。</li>
     * </ol>
     * <p>[備 考] メッセージ ID に該当するメッセージが存在しない場合はその旨を示す
     *            メッセージを返します。</p>
     * @param messageId メッセージ ID
     * @param args パラメータ
     * @return メッセージ
     */
    public static String getMessage(String messageId, Object[] args) {

        MessageHandler mh = MessageHandler.getInstance(
            AdhocConfigMap.get(AdhocConfigMapKeys.MESSAGE_TEMPLATE));

        String message = mh.format(messageId, args);

        if (message == null) {
            message = "No such message. Message ID = [" + messageId + "]";
        }

        return message;

    }

}

/*
 * $Log: MessageHandlerUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

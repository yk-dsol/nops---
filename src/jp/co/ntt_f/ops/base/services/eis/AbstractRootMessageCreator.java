package jp.co.ntt_f.ops.base.services.eis;

import jp.co.nttcom.raspberry.common.connection.IMessage;
import jp.co.nttcom.raspberry.integration.systemconnection.IConnectionPathInfo;
import jp.co.nttcom.raspberry.integration.systemconnection.messagedefinition.AbstractMessageCreator;
import jp.co.nttcom.raspberry.integration.systemconnection.messagedefinition.ComwareMessageDefinitionException;
import jp.co.nttcom.raspberry.integration.systemconnection.messagedefinition.IMessageCreator;

import jp.co.ntt_f.ops.base.message.eis.conversion.IByteArrayDecoder;
import jp.co.ntt_f.ops.base.message.eis.conversion.JIS0201Decoder;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.log.DecodeErrorLogHelper;

/**
 * <p>[概 要] ルートとなる電文オブジェクト生成クラスの骨格実装です。</p>
 * <p>[詳 細] (以下を参照)</p>
 * <ol type="1">
 * <li>ルートとは Raspberry フレームワークのサーバ・EIS 間通信機能によって起動される
 *     電文オブジェクト生成クラスであることを示しています。
 *     このクラスのサブクラスが、Raspberry フレームワークのサーバ・EIS 間通信機能が
 *     受信した電文を最初に処理するクラスとなります。</li>
 * <li>受信した電文のバイトシーケンスからメッセージ ID を取得します。
 *     メッセージ ID のオフセットとレングスはサブクラスで決定します。</li>
 * <li>キャッシュから上記で取得したメッセージ ID に関連付けられている電文オブジェクト
 *     生成クラスを取得します。</li>
 * <li>上記で取得した電文オブジェクト生成クラスを用いて新しい電文オブジェクトを
 *     生成します。</li>
 * </ol>
 * <p>[備 考] 電文オブジェクト生成クラスは MessageCreatorCache にてキャッシュされて
 *            いますが、このクラスを MessageCreatorCache にキャッシュしないで下さい。
 *            これは MessageCreatorCache にこのクラスをキャッシュすると無限ループが
 *            発生し、システムが正常に動作しなくなるためです。</p>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public abstract class AbstractRootMessageCreator extends AbstractMessageCreator {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractRootMessageCreator.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected AbstractRootMessageCreator() {
    }

    /**
     * <p>[概 要] 電文のバイトシーケンスから新しい電文オブジェクトのインスタンスを
     *            生成します。</p>
     * <p>[詳 細] クラス説明を参照して下さい。</p>
     * <p>[備 考] 例外をスローすると Raspberry フレームワークによってパスが切断されて
     *            しまうので、内部で異常を検知しても、例外はスローせずにログ出力のみ
     *            行って null を返すよう実装しています。</p>
     * @param byteMessage 電文のバイトシーケンス
     * @param pathInfo 接続パス情報
     * @return 新しい電文オブジェクトのインスタンス
     * @throws ComwareMessageDefinitionException 電文の内容が異常である場合
     */
    public IMessage createMessage(byte[] byteMessage, IConnectionPathInfo pathInfo)
        throws ComwareMessageDefinitionException
    {

        if ((byteMessage == null) || (byteMessage.length == 0)) {
            return null;
        }

        String messageId = identifyMessage(byteMessage);

        if (messageId == null) {
            Exception e = new ComwareMessageDefinitionException(
                "Could not identify specified message");
            writeErrorLog(byteMessage, e);
            return null;
        }

        MessageCreatorCache cache = MessageCreatorCache.getInstance();
        IMessageCreator creator = cache.get(messageId);

        if (creator == null) {
            Exception e = new ComwareMessageDefinitionException(
                "MessageCreator had not been cached : Message ID = [" + messageId + "]");
            writeErrorLog(byteMessage, e);
            return null;
        }

        IMessage message = null;

        try {
            message = creator.createMessage(byteMessage, pathInfo);
        } catch (ComwareMessageDefinitionException msgEx) {
            writeErrorLog(byteMessage, msgEx);
        }

        return message;

    }

    /**
     * <p>[概 要] 電文のバイトシーケンスから電文 ID を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param byteMessage 電文のバイトシーケンス
     * @return 電文 ID
     * @throws ComwareMessageDefinitionException 電文の内容が異常である場合
     */
    protected final String identifyMessage(byte[] byteMessage)
        throws ComwareMessageDefinitionException
    {

        int offset = getMessageIdOffset();
        int length = getMessageIdLength();
        String messageId = null;

        if (byteMessage.length >= offset + length) {
            byte[] messageIdBytes = new byte[length];
            System.arraycopy(byteMessage, offset, messageIdBytes, 0, length);

            IByteArrayDecoder decoder = new JIS0201Decoder();
            messageId = decoder.decode(messageIdBytes);
        }

        return messageId;

    }

    /**
     * <p>[概 要] 電文 ID のオフセットを返します。</p>
     * <p>[詳 細] サブクラスはこのメソッドをオーバーライドして、電文 ID の
     *            オフセットを返すよう実装して下さい。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電文 ID のオフセット
     */
    protected abstract int getMessageIdOffset();

    /**
     * <p>[概 要] 電文 ID のバイト数を返します。</p>
     * <p>[詳 細] サブクラスはこのメソッドをオーバーライドして、電文 ID の
     *            バイト数を返すよう実装して下さい。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電文 ID のバイト数
     */
    protected abstract int getMessageIdLength();

    /**
     * <p>[概 要] 電文オブジェクト生成時のエラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param byteMessage 電文のバイトシーケンス
     * @param ex 発生した例外
     */
    private void writeErrorLog(byte[] byteMessage, Exception ex) {

        DecodeErrorLogHelper logHelper = new DecodeErrorLogHelper();
        logHelper.setExecutorName(
            AdhocConfigMap.get(AdhocConfigMapKeys.BASE_FUNCTION_NAME));
        logHelper.setUserId(
            AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
        logHelper.setMessageId("LZ00105");
        logHelper.setException(ex);
        logHelper.setByteMessage(byteMessage);
        logHelper.writeLog();

    }

}

/*
 * $Log: AbstractRootMessageCreator.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

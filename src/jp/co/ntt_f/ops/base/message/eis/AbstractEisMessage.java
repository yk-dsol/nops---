package jp.co.ntt_f.ops.base.message.eis;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import jp.co.nttcom.raspberry.common.connection.IMessage;
import jp.co.nttcom.raspberry.integration.systemconnection.IConnectionPathInfo;
import jp.co.nttcom.raspberry.integration.systemconnection.messagedefinition.ComwareMessageDefinitionException;

import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.log.EncodeErrorLogHelper;

/**
 * <p>[概 要] 電文を表現するクラスの骨格実装です。</p>
 * <p>[詳 細] (以下を参照)</p>
 * <ol type="1">
 * <li>Raspberry フレームワークの サーバ・EIS 間通信機能で送受信される電文は、
 *     基本的にこのクラスのサブクラスとなります。</li>
 * <li>電文オブジェクトは電文項目オブジェクトの集約として表現されます。
 *     サブクラスは自分が表現する電文に定義されている電文項目をインスタンス
 *     フィールドに定義しなければなりません。</li>
 * <li>このクラスでは、バイト配列の内容から新しい電文オブジェクトのインスタンスを
 *     生成する機能と、電文オブジェクトの内容から新しいバイト配列を生成する機能に
 *     ついての骨格実装を提供します。これらの実装は Raspberry フレームワークから
 *     利用されるため、Raspberry フレームワークのインターフェースに従った形式で
 *     実装されます。</li>
 * <li>サブクラスにおける電文項目以外のフィールドの定義については特に禁止はしませんが、
 *     そのフィールドの内容を送受信したい場合には、上記の機能をサブクラスが独自に
 *     実装する必要があります。これは、オブジェクト直列化においてデフォルトの直列化と
 *     カスタマイズされた直列化の 2 つの直列化が可能である点に相似しています。</li>
 * </ol>
 * <p><b>フォーマット情報について</b></p>
 * <ol type="1">
 * <li>このクラスではある電文がどのような電文項目を集約しているのかに関する情報を
 *     フォーマット情報と定義しています。</li>
 * <li>フォーマット情報はサブクラスによって定義される電文項目オブジェクトの配列です。
 *     配列にはサブクラスによって定義される全ての電文項目オブジェクトへの参照が設定
 *     されていなければなりません。</li>
 * </ol>
 * <p>[備 考] このクラスが提供する骨格実装は必要最低限のものです。
 *            特殊な電文を表現したい場合は、サブクラスでこのクラスのメソッドを
 *            オーバーライドし、独自の実装を行って下さい。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public abstract class AbstractEisMessage implements IEisMessage, IValidatable {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractEisMessage.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * オブジェクトの文字列表現を編集する StringBuffer のサイズです。
     */
    private static final int BUFFER_SIZE = 1024;

    /**
     * メッセージ配達するかどうかをあらわします。
     */
    private boolean delivered;

    /**
     * 接続パス情報です。着呼で受信する電文の場合のみ設定されます。
     */
    private IConnectionPathInfo pathInfo;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] this(<code>null</code>) へ処理を委譲します。</p>
     */
    public AbstractEisMessage() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] メッセージ配達するかどうかを示す isDelivered は常に false を
     *            返すように設定されます。</p>
     * @param newPathInfo 接続パス情報
     */
    public AbstractEisMessage(IConnectionPathInfo newPathInfo) {
        pathInfo = newPathInfo;
    }

    /**
     * <p>[概 要] メッセージ配達するかどうかをあらわします。</p>
     * <p>[詳 細] メッセージ配達するかどうかをあらわします。true の場合は受信
     *            あるいは送受信要求したオブジェクトにメッセージが通知されます。
     *            false の場合はリスナへメッセージが通知されます。</p>
     * <p>[備 考] このメソッドの詳細については Raspberry フレームワークの
     *            サーバ・EIS 間通信機能のドキュメントを参照して下さい。</p>
     * @return メッセージ配達するべきかどうか
     */
    public final boolean isDelivered() {
        return delivered;
    }

    /**
     * <p>[概 要] 接続パス情報を返します。</p>
     * <p>[詳 細] このオブジェクトが保持している接続パス情報を返します。
     *            接続パス情報を保持していなければ null が返ります。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 接続パス情報
     */
    public final IConnectionPathInfo getConnectionPathInfo() {
        return pathInfo;
    }

    /**
     * <p>[概 要] メッセージ配達するかどうかを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 引数のブール値の意味については isDelivered のメソッド説明、
     *            および Raspberry フレームワークの サーバ・EIS 間通信機能の
     *            ドキュメントを参照して下さい。</p>
     * @param newDelivered メッセージ配達するべきかどうか
     */
    public final void setDelivered(boolean newDelivered) {
        delivered = newDelivered;
    }

    /**
     * <p>[概 要] 電文オブジェクトの内容をバイト配列へ変換します。</p>
     * <p>[詳 細] 電文オブジェクトのフォーマット情報に従って、サブクラスに定義されている
     *            現在のフィールドの内容から新しいバイト配列を生成します。</p>
     * <p>[備 考] (以下を参照)</p>
     * <ol type="1">
     * <li>バイト配列への変換に失敗した場合は要素数ゼロのバイト配列を返します。</li>
     * <li>このメソッドの実装は必要最低限のものであるため、サブクラスの設計によっては、
     *     このメソッドをオーバーライドする必要があります。
     *     その場合は、以下のルールを遵守するようにして下さい。</li>
     * </ol><br>
     * <ul>
     * <li>電文項目オブジェクトの内容をバイト配列へ変換する際に例外が発生した場合は、
     *     例外のスタックトレースと電文オブジェクトのダンプを出力して下さい。
     *     また、戻り値は要素数ゼロのバイト配列として下さい。</li>
     * </ul>
     * @return 変換結果のバイト配列
     */
    public byte[] getByteMessage() {

        try {
            ByteArrayOutputStream out = new ByteArrayOutputStream();

            IEisMessageItem[] format = getFormat();
            int length = format.length;

            for (int i = 0; i < length; i++) {
                format[i].writeItem(out);
            }

            return out.toByteArray();
        } catch (Exception ex) {
            EncodeErrorLogHelper logHelper = new EncodeErrorLogHelper();
            logHelper.setExecutorName(
                AdhocConfigMap.get(AdhocConfigMapKeys.BASE_FUNCTION_NAME));
            logHelper.setUserId(
                AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
            logHelper.setMessageId("LZ00104");
            logHelper.setException(ex);

            // メッセージのトレースは取得できなければあきらめる
            try {
                logHelper.setMessageTrace(toString());
            } catch (Exception traceEx) {
                // 何もしない
            }

            logHelper.writeLog();

            return new byte[0];
        }

    }

    /**
     * <p>[概 要] バイト配列の内容から電文オブジェクトのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] createMessage(<code>byteMessage, null</code>) へ処理を委譲します。</p>
     * @param byteMessage 電文の内容が設定されたバイト配列
     * @return バイト配列に対応する新しい電文オブジェクトのインスタンス
     * @throws ComwareMessageDefinitionException 電文の内容が異常である場合
     */
    public final IMessage createMessage(byte[] byteMessage)
        throws ComwareMessageDefinitionException
    {
        return createMessage(byteMessage, null);
    }

    /**
     * <p>[概 要] バイト配列の内容から電文オブジェクトのインスタンスを生成します。</p>
     * <p>[詳 細] 電文オブジェクトのフォーマット情報に従って、バイト配列の内容から
     *            新しい電文オブジェクトのインスタンスを生成します。</p>
     * <p>[備 考] このメソッドの実装は必要最低限のものであるため、サブクラスの設計に
     *            よっては、このメソッドをオーバーライドする必要があります。
     *            その場合は、以下のルールを遵守するようにして下さい。</p>
     * <ol type="1">
     * <li>このメソッドが実行されるオブジェクトのインスタンスを返してはなりません。</li>
     * <li>このメソッドが実行されるオブジェクトの状態を変更してはなりません。</li>
     * <li>電文項目オブジェクトの生成中に例外が発生した場合は、例外のスタックトレースと
     *     電文の内容が設定されたバイト配列のダンプを出力して下さい。</li>
     * </ol>
     * @param byteMessage 電文の内容が設定されたバイト配列
     * @param newPathInfo 接続パス情報
     * @return バイト配列と接続パス情報に対応する新しい電文オブジェクトのインスタンス
     * @throws ComwareMessageDefinitionException 電文の内容が異常である場合
     */
    public IMessage createMessage(byte[] byteMessage, IConnectionPathInfo newPathInfo)
        throws ComwareMessageDefinitionException
    {

        AbstractEisMessage message = null;
        ByteArrayInputStream in = null;

        try {
            message = newInstance(newPathInfo);

            IEisMessageItem[] format = message.getFormat();
            int length = format.length;

            in = new ByteArrayInputStream(byteMessage);
            IEisMessageItem[] items = new IEisMessageItem[length];
            int i = 0;

            for (; i < length; i++) {
                if (in.available() == 0) {
                    if (message.isAllowableFormat(items)) {
                        break;
                    } else {
                        throw new IllegalArgumentException("Byte message is too short");
                    }
                }

                items[i] = format[i].createItem(in);
            }

            if (i < length) {
                System.arraycopy(format, i, items, i, length - i);
            }

            message.updateItemReferences(items);
        } catch (Exception ex) {
            throw new ComwareMessageDefinitionException(
                ex, "Could not create an eis message");
        }

        // この時点で入力ストリームから読込可能なバイトがある場合は電文長が
        // 想定より長いことになる。これは不正な電文を受信したとみなす。
        if (in.available() > 0) {
            throw new ComwareMessageDefinitionException("Byte message is too long");
        }

        return message;

    }

    /**
     * <p>[概 要] 総電文長を算出して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 総電文長
     */
    public int calculateMessageLength() {
        byte[] byteMessage = getByteMessage();
        return byteMessage.length;
    }

    /**
     * <p>[概 要] この電文オブジェクトの妥当性を検証します。</p>
     * <p>[詳 細] フォーマット情報に基づいて、検証可能な全ての電文項目に対する
     *            妥当性の検証を行い、その結果を返します。</p>
     * <p>[備 考] 全ての電文項目が検証不可能な場合は true を返します。</p>
     * @return 正しい電文なら true、そうでなければ false
     */
    public boolean isValid() {

        IEisMessageItem[] items = getFormat();
        int length = items.length;

        for (int i = 0; i < length; i++) {
            if (items[i] instanceof IValidatable) {
                if (!((IValidatable)items[i]).isValid()) {
                    return false;
                }
            }
        }

        return true;

    }

    /**
     * <p>[概 要] サブクラスの新しいインスタンスを返します。</p>
     * <p>[詳 細] サブクラスのファクトリメソッドです。サブクラスはこのメソッドを
     *            オーバーライドして、サブクラスの新しいインスタンスを返すよう
     *            実装しなければなりません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPathInfo 接続パス情報
     * @return サブクラスの新しいインスタンス
     */
    protected abstract AbstractEisMessage newInstance(IConnectionPathInfo newPathInfo);

    /**
     * <p>[概 要] サブクラスによって定義される電文オブジェクトのフォーマット情報を
     *            取得します。</p>
     * <p>[詳 細] クラス説明を参照して下さい。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サブクラスによって定義される電文オブジェクトのフォーマット情報
     */
    protected abstract IEisMessageItem[] getFormat();

    /**
     * <p>[概 要] フォーマット情報に従って生成された電文項目オブジェクトの参照を
     *            更新します。</p>
     * <p>[詳 細] サブクラスはこのメソッドをオーバーライドして、サブクラスの
     *            フィールドに設定されている電文項目オブジェクトへの参照を、
     *            新しく生成された電文項目オブジェクトへの参照に更新するよう
     *            実装しなければなりません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param items 新しく生成された電文項目オブジェクトの配列
     */
    protected abstract void updateItemReferences(IEisMessageItem[] items);

    /**
     * <p>[概 要] バイトメッセージの形式が許容できるかどうかを返します。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>バイトメッセージが想定より短いことが原因で、電文項目オブジェクトの生成を
     *     完了できない場合に、createMessage メソッドによって実行されます。</li>
     * <li>サブクラスはこのメソッドをオーバーライドし、引数に指定された電文項目
     *     オブジェクトの内容を参照して、バイトメッセージが短くても構わないか
     *     どうかを判定し、その判定結果を返すよう実装して下さい。</li>
     * <li>このメソッドが true を返す場合、createMessage メソッドは生成できなかった
     *     電文項目オブジェクトの参照を全てフォーマット情報から設定します。</li>
     * <li>このメソッドが false を返す場合、createMessage メソッドは例外をスローし、
     *     処理を異常終了します。</li>
     * </ol>
     * <p>[備 考] (以下を参照)</p>
     * <ol type="1">
     * <li>デフォルトの実装は常に false を返します。</li>
     * <li>電文項目オブジェクト内部で、バイト配列のサイズチェックエラーが発生した
     *     場合は、このメソッドは実行されません。</li>
     * <li>引数の電文項目オブジェクトの配列については、要素数はフォーマット情報と
     *     同じですが、全ての要素に電文項目オブジェクトへの参照が設定されている
     *     とは限りません。常に null チェックが必要となる点に注意して下さい。</li>
     * </ol>
     * @param items 新しく生成された電文項目オブジェクトの配列
     * @return バイトメッセージの形式が許容できるなら true、そうでなければ false
     */
    protected boolean isAllowableFormat(IEisMessageItem[] items) {
        return false;
    }

}

/*
 * $Log: AbstractEisMessage.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

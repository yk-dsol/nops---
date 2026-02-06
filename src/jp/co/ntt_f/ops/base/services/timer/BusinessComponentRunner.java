package jp.co.ntt_f.ops.base.services.timer;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.timer.ITimeoutMessage;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.LogUtil;
import jp.co.ntt_f.ops.base.util.log.ServerExecutionLogHelper;

/**
 * <p>[概 要] ドメイン共通として提供するビジネスコンポーネント起動タスクです。</p>
 * <p>[詳 細] (以下を参照)</p>
 * <ol type="1">
 * <li>タスク実行時間に指定されたビジネスコンポーネントを起動するタスクです。</li>
 * <li>このクラスの利用者は起動するビジネスコンポーネントとタイムアウト電文を
 *     コンストラクタで指定しなければなりません。</li>
 * <li>タイムアウト電文はビジネスコンポーネントが受け取るパラメータを格納した
 *     オブジェクトを指しています。</li>
 * <li>このクラスではビジネスコンポーネントが使用するコンテキストにタイムアウト電文を
 *     マッピングした後に、ビジネスコンポーネントを起動します。
 *     ビジネスコンポーネントはコンテキストからタイムアウト電文を取得して業務処理を
 *     実行して下さい。</li>
 * <li>機能実行ログはこのクラスで出力するため、ビジネスコンポーネントは機能実行ログを
 *     出力しないようにして下さい。</li>
 * </ol>
 * <p>[備 考] (以下を参照)</p>
 * <ol type="1">
 * <li>このクラスはデフォルトで永続化不可能なタスクとなります。
 *     業務処理の仕様上、このタスクを永続化可能なタスクとしたい場合は、スケジュール
 *     する前に setPersistable(true) を実行して下さい。</li>
 * <li>起動するビジネスコンポーネントについては常に新しいインスタンスを生成しますが、
 *     タイムアウト電文についてはコンストラクタに指定されたものを使用し続けます。
 *     このため、このタスクを繰り返し実行するタスクとし、さらにビジネスコンポーネントで
 *     タイムアウト電文の内容を変更する実装が行われていると、ビジネスコンポーネントが
 *     予期しない動作をする可能性があります。タイムアウト電文を変更可能にする場合は
 *     この点に注意して下さい。</li>
 * </ol>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class BusinessComponentRunner
    extends AbstractSchedulerTask
    implements Serializable
{

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BusinessComponentRunner.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * このオブジェクトのストリーム一意識別子です。
     */
    private static final long serialVersionUID = 7033467715138518559L;

    /**
     * 機能名です。
     */
    private static final String FUNCTION_NAME = TimerService.FUNCTION_NAME;

    /**
     * システム異常発生を示すメッセージのメッセージ ID です。
     */
    private static final String SYSTEM_ERROR = "LZ00104";

    /**
     * オブジェクト直列化の際に使用するダミー文字列です。
     */
    private static final String DUMMY_STRING = "@null@";

    /**
     * 起動するビジネスコンポーネントです。
     */
    private Class bcClass;

    /**
     * タイムアウト電文です。
     */
    private ITimeoutMessage message;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bc 起動するビジネスコンポーネント
     * @param newMessage タイムアウト電文
     * @throws IllegalArgumentException 引数が null の場合
     */
    public BusinessComponentRunner(IBusinessComponent bc, ITimeoutMessage newMessage) {

        if (bc == null) {
            throw new IllegalArgumentException("Null business component");
        }

        if (newMessage == null) {
            throw new IllegalArgumentException("Null timeout message");
        }

        bcClass = bc.getClass();
        message = newMessage;

    }

    /**
     * <p>[概 要] このタスクによって実行されるアクションです。</p>
     * <p>[詳 細] コンストラクタで指定されたビジネスコンポーネントを起動します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void run() {

        IBusinessComponent bc = null;

        // この時点でインスタンスフィールド bcClass が null であったり
        // インスタンス化で失敗することはありえない点に注意
        // (あくまでコンパイラ向けのコードである)
        try {
            bc = (IBusinessComponent)bcClass.newInstance();
        } catch (NullPointerException nullEx) {
            throw new Error("Null business component");
        } catch (Exception ex) {
            throw new Error("Could not instantiate " + bcClass.getName());
        }

        String executorName = null;
        String userId = null;

        try {
            message.setCurrentTaskId(this.taskId);

            executorName = bc.getFunctionName();
            userId = message.getUserId();

            ServerExecutionLogHelper logHelper = new ServerExecutionLogHelper();
            logHelper.setRequesterName(FUNCTION_NAME);
            logHelper.setRequestOrResponse(true);
            logHelper.setExecutorName(executorName);
            logHelper.setUserId(userId);
            logHelper.setMessageTrace(message.toString());
            logHelper.writeLog();

            BusinessComponentContext context = new BusinessComponentContext();
            context.put(ITimeoutMessage.TIMEOUT_MESSAGE_KEY, message);

            bc.setBusinessComponentContext(context);

            bc.action();
        } catch (EscapeBusinessComponentException escEx) {
            // 何もする必要がない
        } catch (BusinessComponentException bizEx) {
            FatalErrorLogHelper logHelper
                = LogUtil.createFatalErrorLogHelper(executorName, userId, bizEx);
            logHelper.writeLog();
        } catch (Exception ex) {
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setMessageId(SYSTEM_ERROR);
            logHelper.setExecutorName(executorName);
            logHelper.setUserId(userId);
            logHelper.setException(ex);
            logHelper.writeLog();
        }

    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append(super.toString());
        sb.append(", bcClass = ");
        sb.append(bcClass.getName());
        sb.append(", message = {");
        sb.append(message);
        sb.append("}");

        return new String(sb);

    }

    /**
     * <p>[概 要] 直列化されたオブジェクトの内容を復元します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param in 入力ストリーム
     * @throws IOException 入力に関連する例外が発生した場合
     * @throws ClassNotFoundException 直列化されたオブジェクトのクラスが見つからなかった場合
     */
    private void readObject(ObjectInputStream in)
        throws IOException, ClassNotFoundException
    {

        in.defaultReadObject();

        persistable = in.readBoolean();
        state = in.readInt();
        taskId = dummyStringToNull(in.readUTF());

    }

    /**
     * <p>[概 要] オブジェクトの内容を直列化します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param out 出力ストリーム
     * @serialData ビジネスコンポーネントの Class オブジェクト、およびタイムアウト電文、
     *             さらにスーパークラスの永続性フラグ、およびタスクの状態
     * @throws IOException 出力に関連する例外が発生した場合
     */
    private void writeObject(ObjectOutputStream out) throws IOException {

        out.defaultWriteObject();

        out.writeBoolean(persistable);
        out.writeInt(state);
        out.writeUTF(nullToDummyString(taskId));

    }

    /**
     * <p>[概 要] String オブジェクトがダミー文字列と等しければ null を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] String フィールドの内容を復元する際に実行します。</p>
     * @param s String オブジェクト
     * @return s がダミー文字列と等しければ null、そうでなければ s
     */
    private String dummyStringToNull(String s) {
        return DUMMY_STRING.equals(s) ? null : s;
    }

    /**
     * <p>[概 要] String オブジェクトが null ならダミー文字列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] String フィールドの内容を直列化する際に実行します。</p>
     * @param s String オブジェクト
     * @return s が null ならダミー文字列、そうでなければ s
     */
    private String nullToDummyString(String s) {
        return (s == null) ? DUMMY_STRING : s;
    }

}

/*
 * $Log: BusinessComponentRunner.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

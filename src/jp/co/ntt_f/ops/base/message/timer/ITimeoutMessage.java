package jp.co.ntt_f.ops.base.message.timer;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

//CWK2-0039SP 追加開始
import jp.co.ntt_f.ops.base.util.log.ILogTraceKeyGetter;
import jp.co.ntt_f.ops.base.util.log.ILogTraceKeySetter;
//CWK2-0039SP 追加終了

/**
 * <p>[概 要] タイムアウト電文を記述するためのインターフェースです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] CWK2-0039SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 * @author 2006/03/28 重井 真 CWK2-0039SP ログ改善
 */
//CWK2-0039SP 修正行
//public interface ITimeoutMessage extends IBusinessObject {
public interface ITimeoutMessage extends IBusinessObject, ILogTraceKeyGetter, ILogTraceKeySetter {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: ITimeoutMessage.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * このインターフェースを実装したオブジェクトを「タイムアウト電文」として
     * ビジネスコンポーネントのコンテキストにマッピングする際のキーです。
     */
    String TIMEOUT_MESSAGE_KEY = "TIMEOUT_MESSAGE";

    /**
     * <p>[概 要] 東西 OPC 識別コードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西 OPC 識別コード
     */
    int getOpcSbtCd();

    /**
     * <p>[概 要] ユーザ ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ ID
     */
    String getUserId();

    /**
     * <p>[概 要] このタイムアウト電文を処理するタスクのタスク ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] このメソッドが有効な値を返すかどうかはタスクの実装に依存する点に
     *            注意して下さい。</p>
     * @return タスク ID
     */
    String getCurrentTaskId();

    /**
     * <p>[概 要] このタイムアウト電文を処理するタスクのタスク ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCurrentTaskId タスク ID
     */
    void setCurrentTaskId(String newCurrentTaskId);

}

/*
 * $Log: ITimeoutMessage.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

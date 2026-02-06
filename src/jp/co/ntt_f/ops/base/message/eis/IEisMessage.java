package jp.co.ntt_f.ops.base.message.eis;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.nttcom.raspberry.common.connection.IDeliverable;
import jp.co.nttcom.raspberry.common.connection.IMessage;
import jp.co.nttcom.raspberry.integration.systemconnection.IConnectionPathInfo;
import jp.co.nttcom.raspberry.integration.systemconnection.messagedefinition.IMessageCreator;

//CWK2-0039SP 追加開始
import jp.co.ntt_f.ops.base.util.log.ILogTraceKeyGetter;
import jp.co.ntt_f.ops.base.util.log.ILogTraceKeySetter;
//CWK2-0039SP 追加終了

/**
 * <p>[概 要] 電文を記述するためのインターフェースです。</p>
 * <p>[詳 細] サーバ・EIS 間通信機能で使用される電文を記述するためのインターフェースです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] CWK2-0039SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 * @author 2006/03/22 重井 真 CWK2-0039SP ログ改善
 */
public interface IEisMessage
//CWK2-0039SP 修正行
//    extends IMessage, IDeliverable, IMessageCreator, IBusinessObject
    extends IMessage, IDeliverable, IMessageCreator, IBusinessObject, ILogTraceKeyGetter, ILogTraceKeySetter
{

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IEisMessage.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * このインターフェースを実装したオブジェクトを「サーバが受信した電文」として
     * ビジネスコンポーネントのコンテキストにマッピングする際のキーです。
     */
    String RECEIVED_MESSAGE_KEY = "EIS_RECEIVED_MESSAGE";

    /**
     * <p>[概 要] 接続パス情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 接続パス情報
     */
    IConnectionPathInfo getConnectionPathInfo();

    /**
     * <p>[概 要] ユーザ ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ ID
     */
    String getUserId();

    /**
     * <p>[概 要] 総電文長を再計算し、結果を電文に反映します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    void refreshMessageLength();

    /**
     * <p>[概 要] オブジェクトの簡略化された文字列表現を返します。</p>
     * <p>[詳 細] 機能実行ログに出力する電文トレース内容を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0039SP 対応により追加。</p>
     * @return このオブジェクトの簡略化された文字列表現
     */
    String toSimplifiedString();

}

/*
 * $Log: IEisMessage.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

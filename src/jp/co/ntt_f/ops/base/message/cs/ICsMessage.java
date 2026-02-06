package jp.co.ntt_f.ops.base.message.cs;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.nttcom.raspberry.common.connection.IMessage;

//CWK2-0039SP 追加開始
import jp.co.ntt_f.ops.base.util.log.ILogTraceKeyGetter;
import jp.co.ntt_f.ops.base.util.log.ILogTraceKeySetter;
//CWK2-0039SP 追加終了

/**
 * <p>[概 要] 電文インターフェイスです。</p>
 * <p>[詳 細] IMessage, IBusinessObject, ILogTraceKeyHolder を継承してます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] CWK2-0039SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 友彦
 * @author 2006/03/22 重井 真 CWK2-0039SP ログ改善
 */
//CWK2-0039SP 修正行
//public interface ICsMessage extends IMessage, IBusinessObject {
public interface ICsMessage extends IMessage, IBusinessObject, ILogTraceKeyGetter, ILogTraceKeySetter {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: ICsMessage.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * リクエストデータから受信電文を取得するKEYです。
     */
    String REQUEST_MESSAGE_KEY = "CS_REQUEST_MESSAGE";

    /**
     * レスポンスデータから受信電文を取得するKEYです。
     */
    String RESPONSE_MESSAGE_KEY = "CS_RESPONSE_MESSAGE";

    /**
     * <p>[概 要] 東西 OPC 識別 CD を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西 OPC 識別 CD
     */
    int getOpcSbtCd();

    /**
     * <p>[概 要] 処理結果が正常でtrueを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理結果
     */
    boolean isProcessResultNormal();

    /**
     * <p>[概 要] 処理結果が異常でtrueを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理結果
     */
    boolean isProcessResultError();

}

/*
 * $Log: ICsMessage.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
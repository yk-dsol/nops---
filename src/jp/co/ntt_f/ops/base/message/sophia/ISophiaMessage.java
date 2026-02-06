package jp.co.ntt_f.ops.base.message.sophia;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] Sophia電文インターフェイスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.3.1, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 友彦
 */

public interface ISophiaMessage extends IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: ISophiaMessage.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * コンテキストから要求電文を取得するためのキーです。
     */
    String REQUEST_MESSAGE_KEY = "SOPFIA_REQUEST_MESSAGE";

    /**
     * コンテキストから応答電文を取得するためのキーです。
     */
    String RESPONSE_MESSAGE_KEY = "SOPFIA_RESPONSE_MESSAGE";

}

/*
 * $Log: ISophiaMessage.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
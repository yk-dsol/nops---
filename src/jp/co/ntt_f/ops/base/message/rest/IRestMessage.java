package jp.co.ntt_f.ops.base.message.rest;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] REST電文インターフェイスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>Copyright(c) 2021 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 陳 ろ
 */

public interface IRestMessage extends IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id$";

    /**
     * コンテキストから要求電文を取得するためのキーです。
     */
    String REQUEST_MESSAGE_KEY = "REST_REQUEST_MESSAGE";

    /**
     * コンテキストから応答電文を取得するためのキーです。
     */
    String RESPONSE_MESSAGE_KEY= "REST_RESPONSE_MESSAGE";

}

/*
 * $Log$
 */
package jp.co.ntt_f.ops.operation.rest.common;

import javax.ws.rs.core.Response;

/**
 * <p>[概 要] リソースの抽象クラスです。</p>
 * <p>[詳 細] リソースの抽象クラスで、HTTP通信メソッドを定義します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, WebLogic 12.2.1</p>
 * <p>Copyright(c) 2021 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * 
 * @author 陳 ろ
 */
public abstract class AbstractResource {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AbstractResource() {
    }

    /**
     * <p>[概 要] HTTP通信POSTメソッドを定義します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param inJsonString リクエスト(Json)
     * @return レスポンス
     */
    public abstract Response doPost(String inJsonString);
}

/*
 * $Log$
 */
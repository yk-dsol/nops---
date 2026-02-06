package jp.co.ntt_f.ops.message.cs.common;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;

/**
 * <p>[概 要] 東西OPC識別CD検索応答電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2017/11/30 III-V1-5-11 新規</p>
 * <p>Copyright(c) 2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 2017/11/30 陳 ろ 初版
 */
public class SsoBrowserGetOpcSbtCdReplyMsgBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * 正常です。
     */
    public static final int NORMAL = 0;

    /**
     * エラーコード(DBアクセス異常)です。
     */
    public static final int DB_ERROR_CD = 90001;

    /**
     * エラーコード(業務サーバアクセス異常)です。
     */
    public static final int SERVER_ERROR_CD = 90002;

    /**
     * エラーコード(東西OPC識別CD取得異常)です。
     */
    public static final int OPC_ERROR_CD = 90003;

    /**
     * エラーコード(システム異常)です。
     */
    public static final int SYS_ERROR_CD = 99999;

    /**
     * エラーコードです。
     */
    private int errorCode;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRequestMessage 東西OPC識別CD検索要求電文
     */
    public SsoBrowserGetOpcSbtCdReplyMsgBO(SsoBrowserGetOpcSbtCdReqMsgBO newRequestMessage) {
        super(newRequestMessage);
    }

    /**
     * <p>[概 要] エラーコードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エラーコード
     */
    public int getErrorCode() {

        return errorCode;
    }

    /**
     * <p>[概 要] エラーコードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param errorCode エラーコード
     */
    public void setErrorCode(int errorCode) {

        this.errorCode = errorCode;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer(super.toString());
        sb.append(", errorCode = ");
        sb.append(errorCode);
        return sb.toString();
    }
}

/*
 * $Log$
 */
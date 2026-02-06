package jp.co.ntt_f.ops.message.cs.support.common;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] OPC表示区分変更機能BOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/04/24 内海 淳 初版
 */
public class SupportOpcChangeBO extends AbstractSupportRequestMsgBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportOpcChangeBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * リクエストデータから受信電文を取得するKEYです。
     */
    public static final String REQUEST_MESSAGE_KEY = "SUPPORTOPCCHANGE_REQUEST_MESSAGE";

    /**
     * レスポンスデータから受信電文を取得するKEYです。
     */
    public static final String RESPONSE_MESSAGE_KEY = "SUPPORTOPCCHANGE_RESPONSE_MESSAGE";

    /**
     * 正常終了を示すステータスです。
     */
    public static final int STATUS_OK = 0;

    /**
     * 異常終了(更新不能)を示すステータスです。
     */
    public static final int STATUS_NG = 9;

    /**
     * 対応基本情報東西OPC識別コードです。
     */
    private int taiouOpcSbtCd = NullValueConstants.INT_NULL;

    /**
     * 対応基本IDです。
     */
    private long taiouId = NullValueConstants.LONG_NULL;

    /**
     * 対応基本番号です。
     */
    private String taiouNo = null;

    /**
     * OPC表示区分です。
     */
    private int opsDispKbn = NullValueConstants.INT_NULL;

    /**
     * ユーザIDです。
     */
    private String taiouUserId = null;

    /**
     * ステータスです。
     */
    private int status = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SupportOpcChangeBO() {
        super();
    }

    /**
     * <p>[概 要] 対応基本情報東西OPC識別コードを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応基本情報東西OPC識別コード
     */
    public int getTaiouOpcSbtCd() {
        return taiouOpcSbtCd;
    }

    /**
     * <p>[概 要] 対応基本情報東西OPC識別コードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouOpcSbtCd 対応基本情報東西OPC識別コード
     */
    public void setTaiouOpcSbtCd(int newTaiouOpcSbtCd) {
        taiouOpcSbtCd = newTaiouOpcSbtCd;
    }

    /**
     * <p>[概 要] 対応基本IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応基本ID
     */
    public long getTaiouId() {
        return taiouId;
    }

    /**
     * <p>[概 要] 対応基本IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouId 対応基本ID
     */
    public void setTaiouId(long newTaiouId) {
        taiouId = newTaiouId;
    }

    /**
     * <p>[概 要] 対応基本番号を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応基本番号
     */
    public String getTaiouNo() {
        return taiouNo;
    }

    /**
     * <p>[概 要] 対応基本番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouNo 対応基本番号
     */
    public void setTaiouNo(String newTaiouNo) {
        taiouNo = newTaiouNo;
    }

    /**
     * <p>[概 要] OPC表示区分を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return OPC表示区分
     */
    public int getOpsDispKbn() {
        return opsDispKbn;
    }

    /**
     * <p>[概 要] OPC表示区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpsDispKbn OPC表示区分
     */
    public void setOpsDispKbn(int newOpsDispKbn) {
        opsDispKbn = newOpsDispKbn;
    }

    /**
     * <p>[概 要] ユーザIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザID
     */
    public String getTaiouUserId() {
        return taiouUserId;
    }

    /**
     * <p>[概 要] ユーザIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouUserId ユーザID
     */
    public void setTaiouUserId(String newTaiouUserId) {
        taiouUserId = newTaiouUserId;
    }

    /**
     * <p>[概 要] ステータスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ステータス
     */
    public int getStatus() {
        return status;
    }

    /**
     * <p>[概 要] ステータスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newStatus ステータス
     */
    public void setStatus(int newStatus) {
        status = newStatus;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());
        sb.append(", taiouOpcSbtCd = ");
        sb.append(taiouOpcSbtCd);
        sb.append(", taiouId = ");
        sb.append(taiouId);
        sb.append(", taiouNo = ");
        sb.append(taiouNo);
        sb.append(", opsDispKbn = ");
        sb.append(opsDispKbn);
        sb.append(", taiouUserId = ");
        sb.append(taiouUserId);
        sb.append(", status = ");
        sb.append(status);

        return sb.toString();

    }
}

/*
 * $Log: SupportOpcChangeBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

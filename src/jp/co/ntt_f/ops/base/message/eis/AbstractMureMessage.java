package jp.co.ntt_f.ops.base.message.eis;

import java.io.ByteArrayOutputStream;

import jp.co.nttcom.raspberry.integration.systemconnection.IConnectionPathInfo;

import jp.co.ntt_f.ops.base.message.eis.items.common.CenterDivId;
import jp.co.ntt_f.ops.base.message.eis.items.common.MessageLength;
import jp.co.ntt_f.ops.base.message.eis.items.common.OpcSbtCd;
import jp.co.ntt_f.ops.base.message.eis.items.mure.BusinessId;
import jp.co.ntt_f.ops.base.message.eis.items.mure.ForwardingType;
import jp.co.ntt_f.ops.base.message.eis.items.mure.IndividualPartLength;
import jp.co.ntt_f.ops.base.message.eis.items.mure.MureCommonHeader;
import jp.co.ntt_f.ops.base.message.eis.items.mure.ReId;

/**
 * <p>[概 要] MURE/IMRE との通信で使用する電文を表現するクラスの骨格実装です。</p>
 * <p>[詳 細] このクラスでは、電文共通部 (電文ヘッダ) の定義と、いくつかのヘルパー
 *            メソッドの実装を行っています。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[履 歴] CWK2-0039SP 対応</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 * @author 2006/03/29 重井 真 CWK2-0039SP ログ改善
 */
public abstract class AbstractMureMessage extends AbstractEisMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractMureMessage.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ユーザ ID です。
     */
    private static final String USER_ID = null;

    /**
     * MURE/IMRE の IP アドレスです。
     */
    protected String ipAddress;

    /**
     * センタ接続装置 ID です。
     */
    protected CenterDivId centerDivId = CenterDivId.NULL;

    /**
     * 東西 OPC 識別コードです。
     */
    protected OpcSbtCd opcSbtCd = OpcSbtCd.NULL;

    //CWK2-0039SP 追加開始
    /**
     * ログトレースキーです。
     */
    protected String logTraceKey = null;
    //CWK2-0039SP 追加終了

    /**
     * 電文共通部 (電文ヘッダ) です。
     */
    protected MureCommonHeader commonHeader = new MureCommonHeader();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] this(<code>null</code>) へ処理を委譲します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AbstractMureMessage() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 接続パス情報を指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param pathInfo 接続パス情報
     */
    public AbstractMureMessage(IConnectionPathInfo pathInfo) {

        super(pathInfo);

        if (pathInfo != null) {
            ipAddress = pathInfo.getIpAddress().getHostAddress();
        }

    }

    /**
     * <p>[概 要] クライアント ID を返します。</p>
     * <p>[詳 細] 常に ReceiptClientId.MURE を返します。</p>
     * <p>[備 考] Raspberry フレームワークが着呼で受信した電文をリスナへ振り分ける際に
     *            使用するクライアント ID を返します。
     *            詳細については Raspberry フレームワークの EIS・サーバ間通信機能の
     *            ドキュメントを参照して下さい。</p>
     * @return クライアント ID
     */
    public String getClientId() {
        return ReceiptClientId.MURE;
    }

    /**
     * <p>[概 要] メッセージ ID を返します。</p>
     * <p>[詳 細] 電文共通部の業務識別子を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メッセージ ID
     */
    public String getMessageId() {
        return commonHeader.getBusinessId().getValue();
    }

    /**
     * <p>[概 要] ユーザ ID を返します。</p>
     * <p>[詳 細] MURE/IMRE にはユーザ ID が存在しないので固定値を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ ID
     */
    public String getUserId() {
        return USER_ID;
    }

    /**
     * <p>[概 要] MURE/IMRE の IP アドレスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return MURE/IMRE の IP アドレス
     */
    public String getIpAddress() {
        return ipAddress;
    }

    /**
     * <p>[概 要] センタ接続装置 ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return センタ接続装置 ID
     */
    public final CenterDivId getCenterDivId() {
        return centerDivId;
    }

    /**
     * <p>[概 要] 東西 OPC 識別コードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西 OPC 識別コード
     */
    public final OpcSbtCd getOpcSbtCd() {
        return opcSbtCd;
    }

    /**
     * <p>[概 要] 電文共通部 (電文ヘッダ) を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電文共通部 (電文ヘッダ)
     */
    public final MureCommonHeader getCommonHeader() {
        return commonHeader;
    }

    /**
     * <p>[概 要] 総電文長を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 総電文長
     */
    public final MessageLength getMessageLength() {
        return commonHeader.getMessageLength();
    }

    /**
     * <p>[概 要] 個別部電文長を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 個別部電文長
     */
    public final IndividualPartLength getIndividualPartLength() {
        return commonHeader.getIndividualPartLength();
    }

    /**
     * <p>[概 要] 業務識別子を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 業務識別子
     */
    public final BusinessId getBusinessId() {
        return commonHeader.getBusinessId();
    }

    /**
     * <p>[概 要] RE・ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return RE・ID
     */
    public final ReId getReId() {
        return commonHeader.getReId();
    }

    /**
     * <p>[概 要] 転送区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 転送区分
     */
    public final ForwardingType getForwardingType() {
        return commonHeader.getForwardingType();
    }

    /**
     * <p>[概 要] センタ接続装置 ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCenterDivId センタ接続装置 ID
     */
    public final void setCenterDivId(CenterDivId newCenterDivId) {
        centerDivId = newCenterDivId;
    }

    /**
     * <p>[概 要] 東西 OPC 識別コードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpcSbtCd 東西 OPC 識別コード
     */
    public final void setOpcSbtCd(OpcSbtCd newOpcSbtCd) {
        opcSbtCd = newOpcSbtCd;
    }

    /**
     * <p>[概 要] 電文共通部 (電文ヘッダ) を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCommonHeader 電文共通部 (電文ヘッダ)
     */
    public final void setCommonHeader(MureCommonHeader newCommonHeader) {
        commonHeader = newCommonHeader;
    }

    /**
     * <p>[概 要] 総電文長を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMessageLength 総電文長
     */
    public final void setMessageLength(MessageLength newMessageLength) {
        commonHeader.setMessageLength(newMessageLength);
    }

    /**
     * <p>[概 要] 個別部電文長を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newIndividualPartLength 個別部電文長
     */
    public final void setIndividualPartLength(
        IndividualPartLength newIndividualPartLength)
    {
        commonHeader.setIndividualPartLength(newIndividualPartLength);
    }

    /**
     * <p>[概 要] 業務識別子を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBusinessId 業務識別子
     */
    public final void setBusinessId(BusinessId newBusinessId) {
        commonHeader.setBusinessId(newBusinessId);
    }

    /**
     * <p>[概 要] RE・ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReId RE・ID
     */
    public final void setReId(ReId newReId) {
        commonHeader.setReId(newReId);
    }

    /**
     * <p>[概 要] 転送区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newForwardingType 転送区分
     */
    public final void setForwardingType(ForwardingType newForwardingType) {
        commonHeader.setForwardingType(newForwardingType);
    }

    /**
     * <p>[概 要] 個別部電文長を算出して返します。</p>
     * <p>[詳 細] (総電文長－電文共通部の長さ)を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 個別部電文長
     */
    public short calculateIndividualPartLength() {

        byte[] byteMessage = getByteMessage();

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        commonHeader.writeItem(out);

        return (short)(byteMessage.length - out.size());

    }

    /**
     * <p>[概 要] 総電文長を再計算し、結果を電文に反映します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void refreshMessageLength() {
        setMessageLength(new MessageLength(calculateMessageLength()));
    }

    /**
     * <p>[概 要] 個別部電文長を再計算し、結果を電文に反映します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void refreshIndividualPartLength() {
        setIndividualPartLength(
            new IndividualPartLength(calculateIndividualPartLength()));
    }

    /**
     * <p>[概 要] ログトレースキーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0039SP 対応により追加。</p>
     * @return ログトレースキー
     */
    public final String getLogTraceKey() {
        return logTraceKey;
    }

    /**
     * <p>[概 要] ログトレースキーを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0039SP 対応により追加。</p>
     * @param newLogTraceKey ログトレースキー
     */
    public final void setLogTraceKey(String newLogTraceKey) {
        logTraceKey = newLogTraceKey;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        //CWK2-0039SP 修正開始
        //StringBuffer sb = new StringBuffer();

        //sb.append("commonHeader = ");
        //sb.append(commonHeader);

        //return new String(sb);
        return toSimplifiedString();
        //CWK2-0039SP 修正終了

    }

    /**
     * <p>[概 要] オブジェクトの簡略化された文字列表現を返します。</p>
     * <p>[詳 細] 共通フィールドの文字列表現を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0039SP 対応により追加。</p>
     * @return このオブジェクトの簡略化された文字列表現
     */
    public final String toSimplifiedString() {

        StringBuffer sb = new StringBuffer();

        sb.append("logTraceKey = ");
        sb.append(logTraceKey);
        sb.append(", commonHeader = ");
        sb.append(commonHeader);

        return new String(sb);

    }

}

/*
 * $Log: AbstractMureMessage.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

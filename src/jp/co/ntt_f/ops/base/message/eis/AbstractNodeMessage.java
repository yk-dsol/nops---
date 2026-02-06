package jp.co.ntt_f.ops.base.message.eis;

import jp.co.nttcom.raspberry.integration.systemconnection.IConnectionPathInfo;

import jp.co.ntt_f.ops.base.message.eis.items.common.MessageLength;
import jp.co.ntt_f.ops.base.message.eis.items.common.OpcSbtCd;
import jp.co.ntt_f.ops.base.message.eis.items.node.BusyoNm;
import jp.co.ntt_f.ops.base.message.eis.items.node.CompanyNm;
import jp.co.ntt_f.ops.base.message.eis.items.node.EisClientId;
import jp.co.ntt_f.ops.base.message.eis.items.node.EisMessageId;
import jp.co.ntt_f.ops.base.message.eis.items.node.EisUserId;
import jp.co.ntt_f.ops.base.message.eis.items.node.NodeCommonHeader;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderIpAddress;
import jp.co.ntt_f.ops.base.message.eis.items.node.TermId;
import jp.co.ntt_f.ops.base.message.eis.items.node.UserKbnCd;
import jp.co.ntt_f.ops.base.message.eis.items.node.UserName;

//CWK2-0039SP 追加行
import jp.co.ntt_f.ops.base.message.eis.items.node.LogTraceKey;

/**
 * <p>[概 要] ノード間通信で使用する電文を表現するクラスの骨格実装です。</p>
 * <p>[詳 細] このクラスでは、電文共通ヘッダ部の定義と、いくつかのヘルパー
 *            メソッドの実装を行っています。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] CWK2-0039SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 * @author 2006/03/24 重井 真 CWK2-0039SP ログ改善
 */
public abstract class AbstractNodeMessage extends AbstractEisMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractNodeMessage.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 電文共通ヘッダ部です。
     */
    protected NodeCommonHeader commonHeader = new NodeCommonHeader();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] this(<code>null</code>) へ処理を委譲します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AbstractNodeMessage() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 接続パス情報を指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param pathInfo 接続パス情報
     */
    public AbstractNodeMessage(IConnectionPathInfo pathInfo) {
        super(pathInfo);
    }

    /**
     * <p>[概 要] クライアント ID を返します。</p>
     * <p>[詳 細] 電文共通ヘッダ部のクライアント ID を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return クライアント ID
     */
    public String getClientId() {
        return commonHeader.getEisClientId().getValue();
    }

    /**
     * <p>[概 要] メッセージ ID を返します。</p>
     * <p>[詳 細] 電文共通ヘッダ部のメッセージ ID を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メッセージ ID
     */
    public String getMessageId() {
        return commonHeader.getEisMessageId().getValue();
    }

    /**
     * <p>[概 要] ユーザ ID を返します。</p>
     * <p>[詳 細] 電文共通ヘッダ部のユーザ ID を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ ID
     */
    public String getUserId() {
        return commonHeader.getEisUserId().getValue();
    }

    /**
     * <p>[概 要] 電文共通ヘッダ部を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電文共通ヘッダ部
     */
    public final NodeCommonHeader getCommonHeader() {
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
     * <p>[概 要] クライアント ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] このメソッドが返すのは電文共通ヘッダ部に設定されているクライアント
     *            ID を表現する電文項目オブジェクトです。</p>
     * @return クライアント ID
     */
    public final EisClientId getEisClientId() {
        return commonHeader.getEisClientId();
    }

    /**
     * <p>[概 要] メッセージ ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] このメソッドが返すのは電文共通ヘッダ部に設定されているメッセージ
     *            ID を表現する電文項目オブジェクトです。</p>
     * @return メッセージ ID
     */
    public final EisMessageId getEisMessageId() {
        return commonHeader.getEisMessageId();
    }

    /**
     * <p>[概 要] 東西 OPC 識別コードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西 OPC 識別コード
     */
    public final OpcSbtCd getOpcSbtCd() {
        return commonHeader.getOpcSbtCd();
    }

    /**
     * <p>[概 要] ユーザ ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] このメソッドが返すのは電文共通ヘッダ部に設定されているユーザ ID
     *            を表現する電文項目オブジェクトです。</p>
     * @return ユーザ ID
     */
    public final EisUserId getEisUserId() {
        return commonHeader.getEisUserId();
    }

    /**
     * <p>[概 要] 個人ユーザ ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 個人ユーザ ID
     */
    public EisUserId getPersonalUserId() {
        return commonHeader.getPersonalUserId();
    }

    /**
     * <p>[概 要] 個人氏名 (漢字) を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 個人氏名 (漢字)
     */
    public UserName getPersonalUserName() {
        return commonHeader.getPersonalUserName();
    }

    /**
     * <p>[概 要] 会社を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 会社
     */
    public CompanyNm getCompanyNm() {
        return commonHeader.getCompanyNm();
    }

    /**
     * <p>[概 要] 部署を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 部署
     */
    public BusyoNm getBusyoNm() {
        return commonHeader.getBusyoNm();
    }

    /**
     * <p>[概 要] 端末管理 ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末管理 ID
     */
    public final TermId getTermId() {
        return commonHeader.getTermId();
    }

    /**
     * <p>[概 要] ユーザ区分コードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ区分コード
     */
    public final UserKbnCd getUserKbnCd() {
        return commonHeader.getUserKbnCd();
    }

    /**
     * <p>[概 要] 送信元機能 ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 送信元機能 ID
     */
    public final SenderFunctionId getSenderFunctionId() {
        return commonHeader.getSenderFunctionId();
    }

    /**
     * <p>[概 要] 送信元機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 送信元機能名
     */
    public final SenderFunctionName getSenderFunctionName() {
        return commonHeader.getSenderFunctionName();
    }

    /**
     * <p>[概 要] 送信元 IP アドレスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 送信元 IP アドレス
     */
    public final SenderIpAddress getSenderIpAddress() {
        return commonHeader.getSenderIpAddress();
    }

    /**
     * <p>[概 要] 電文共通ヘッダ部を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCommonHeader 電文共通ヘッダ部
     */
    public final void setCommonHeader(NodeCommonHeader newCommonHeader) {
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
     * <p>[概 要] クライアント ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] このメソッドで設定するのは電文共通ヘッダ部に定義されている
     *            クライアント ID です。</p>
     * @param newEisClientId クライアント ID
     */
    public final void setEisClientId(EisClientId newEisClientId) {
        commonHeader.setEisClientId(newEisClientId);
    }

    /**
     * <p>[概 要] メッセージ ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] このメソッドで設定するのは電文共通ヘッダ部に定義されている
     *            メッセージ ID です。</p>
     * @param newEisMessageId メッセージ ID
     */
    public final void setEisMessageId(EisMessageId newEisMessageId) {
        commonHeader.setEisMessageId(newEisMessageId);
    }

    /**
     * <p>[概 要] 東西 OPC 識別コードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpcSbtCd 東西 OPC 識別コード
     */
    public final void setOpcSbtCd(OpcSbtCd newOpcSbtCd)
    {
        commonHeader.setOpcSbtCd(newOpcSbtCd);
    }

    /**
     * <p>[概 要] ユーザ ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEisUserId ユーザ ID
     */
    public final void setEisUserId(EisUserId newEisUserId) {
        commonHeader.setEisUserId(newEisUserId);
    }

    /**
     * <p>[概 要] 個人ユーザ ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPersonalUserId 個人ユーザ ID
     */
    public void setPersonalUserId(EisUserId newPersonalUserId) {
        commonHeader.setPersonalUserId(newPersonalUserId);
    }

    /**
     * <p>[概 要] 個人氏名 (漢字) を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPersonalUserName 個人氏名 (漢字)
     */
    public void setPersonalUserName(UserName newPersonalUserName) {
        commonHeader.setPersonalUserName(newPersonalUserName);
    }

    /**
     * <p>[概 要] 会社を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCompanyNm 会社
     */
    public void setCompanyNm(CompanyNm newCompanyNm) {
        commonHeader.setCompanyNm(newCompanyNm);
    }

    /**
     * <p>[概 要] 部署を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBusyoNm 部署
     */
    public void setBusyoNm(BusyoNm newBusyoNm) {
        commonHeader.setBusyoNm(newBusyoNm);
    }

    /**
     * <p>[概 要] 端末管理 ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermId 端末管理 ID
     */
    public final void setTermId(TermId newTermId) {
        commonHeader.setTermId(newTermId);
    }

    /**
     * <p>[概 要] ユーザ区分コードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserKbnCd ユーザ区分コード
     */
    public final void setUserKbnCd(UserKbnCd newUserKbnCd) {
        commonHeader.setUserKbnCd(newUserKbnCd);
    }

    /**
     * <p>[概 要] 送信元機能 ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSenderFunctionId 送信元機能 ID
     */
    public final void setSenderFunctionId(SenderFunctionId newSenderFunctionId) {
        commonHeader.setSenderFunctionId(newSenderFunctionId);
    }

    /**
     * <p>[概 要] 送信元機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSenderFunctionName 送信元機能名
     */
    public final void setSenderFunctionName(SenderFunctionName newSenderFunctionName) {
        commonHeader.setSenderFunctionName(newSenderFunctionName);
    }

    /**
     * <p>[概 要] 送信元 IP アドレスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSenderIpAddress 送信元 IP アドレス
     */
    public final void setSenderIpAddress(SenderIpAddress newSenderIpAddress) {
        commonHeader.setSenderIpAddress(newSenderIpAddress);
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
     * <p>[概 要] ログトレースキーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0039SP 対応により追加。</p>
     * @return ログトレースキー
     */
    public final String getLogTraceKey() {
        return commonHeader.getLogTraceKey().getValue();
    }

    /**
     * <p>[概 要] ログトレースキーを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0039SP 対応により追加。</p>
     * @param newLogTraceKey ログトレースキー
     */
    public final void setLogTraceKey(String newLogTraceKey) {
        commonHeader.setLogTraceKey(new LogTraceKey(newLogTraceKey));
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("commonHeader = ");
        sb.append(commonHeader);

        return new String(sb);

    }

    /**
     * <p>[概 要] オブジェクトの簡略化された文字列表現を返します。</p>
     * <p>[詳 細] 電文共通ヘッダ部の簡略化された文字列表現を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0039SP 対応により追加。</p>
     * @return このオブジェクトの簡略化された文字列表現
     */
    public final String toSimplifiedString() {
        return commonHeader.toSimplifiedString();
    }

}

/*
 * $Log: AbstractNodeMessage.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

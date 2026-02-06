package jp.co.ntt_f.ops.base.message.eis.items.node;

import jp.co.ntt_f.ops.base.message.eis.IEisMessageItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractCompositeItem;
import jp.co.ntt_f.ops.base.message.eis.items.common.MessageLength;
import jp.co.ntt_f.ops.base.message.eis.items.common.OpcSbtCd;

/**
 * <p>[概 要] ノード間通信電文の電文共通ヘッダ部を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] CWK2-0039SP 対応。<br>
 *            CWK2-0150SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 * @author 2006/03/22 重井 真 CWK2-0039SP ログ改善
 * @author 2006/05/10 重井 真 CWK2-0150SP バグ対応
 */
public class NodeCommonHeader extends AbstractCompositeItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NodeCommonHeader.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 総電文長です。
     */
    private MessageLength messageLength = MessageLength.NULL;

    /**
     * クライアント ID です。
     */
    private EisClientId eisClientId = EisClientId.NULL;

    /**
     * メッセージ ID です。
     */
    private EisMessageId eisMessageId = EisMessageId.NULL;

    /**
     * 東西 OPC 識別コードです。
     */
    private OpcSbtCd opcSbtCd = OpcSbtCd.NULL;

    /**
     * ユーザ ID です。
     */
    private EisUserId eisUserId = EisUserId.NULL;

    /**
     * 個人ユーザ ID です。
     */
    private EisUserId personalUserId = EisUserId.NULL;

    /**
     * 個人氏名 (漢字) です。
     */
    private UserName personalUserName = UserName.NULL;

    /**
     * 会社です。
     */
    private CompanyNm companyNm = CompanyNm.NULL;

    /**
     * 部署です。
     */
    private BusyoNm busyoNm = BusyoNm.NULL;

    /**
     * 端末管理 ID です。
     */
    private TermId termId = TermId.NULL;

    /**
     * ユーザ区分コードです。
     */
    private UserKbnCd userKbnCd = UserKbnCd.NULL;

    /**
     * 送信元機能 ID です。
     */
    private SenderFunctionId senderFunctionId = SenderFunctionId.NULL;

    /**
     * 送信元機能名です。
     */
    private SenderFunctionName senderFunctionName = SenderFunctionName.NULL;

    /**
     * 送信元 IP アドレスです。
     */
    private SenderIpAddress senderIpAddress = SenderIpAddress.NULL;

    //CWK2-0039SP 追加開始
    /**
     * ログトレースキーです。
     */
    private LogTraceKey logTraceKey = LogTraceKey.NULL;
    //CWK2-0039SP 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public NodeCommonHeader() {
    }

    /**
     * <p>[概 要] 総電文長を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 総電文長
     */
    public MessageLength getMessageLength() {
        return messageLength;
    }

    /**
     * <p>[概 要] クライアント ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return クライアント ID
     */
    public EisClientId getEisClientId() {
        return eisClientId;
    }

    /**
     * <p>[概 要] メッセージ ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メッセージ ID
     */
    public EisMessageId getEisMessageId() {
        return eisMessageId;
    }

    /**
     * <p>[概 要] 東西 OPC 識別コードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西 OPC 識別コード
     */
    public OpcSbtCd getOpcSbtCd() {
        return opcSbtCd;
    }

    /**
     * <p>[概 要] ユーザ ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ ID
     */
    public EisUserId getEisUserId() {
        return eisUserId;
    }

    /**
     * <p>[概 要] 個人ユーザ ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 個人ユーザ ID
     */
    public EisUserId getPersonalUserId() {
        return personalUserId;
    }

    /**
     * <p>[概 要] 個人氏名 (漢字) を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 個人氏名 (漢字)
     */
    public UserName getPersonalUserName() {
        return personalUserName;
    }

    /**
     * <p>[概 要] 会社を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 会社
     */
    public CompanyNm getCompanyNm() {
        return companyNm;
    }

    /**
     * <p>[概 要] 部署を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 部署
     */
    public BusyoNm getBusyoNm() {
        return busyoNm;
    }

    /**
     * <p>[概 要] 端末管理 ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末管理 ID
     */
    public TermId getTermId() {
        return termId;
    }

    /**
     * <p>[概 要] ユーザ区分コードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ区分コード
     */
    public UserKbnCd getUserKbnCd() {
        return userKbnCd;
    }

    /**
     * <p>[概 要] 送信元機能 ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 送信元機能 ID
     */
    public SenderFunctionId getSenderFunctionId() {
        return senderFunctionId;
    }

    /**
     * <p>[概 要] 送信元機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 送信元機能名
     */
    public SenderFunctionName getSenderFunctionName() {
        return senderFunctionName;
    }

    /**
     * <p>[概 要] 送信元 IP アドレスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 送信元 IP アドレス
     */
    public SenderIpAddress getSenderIpAddress() {
        return senderIpAddress;
    }

    /**
     * <p>[概 要] ログトレースキーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0039SP 対応により追加。</p>
     * @return ログトレースキー
     */
    public LogTraceKey getLogTraceKey() {
        return logTraceKey;
    }

    /**
     * <p>[概 要] 総電文長を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMessageLength 総電文長
     */
    public void setMessageLength(MessageLength newMessageLength) {
        messageLength = newMessageLength;
    }

    /**
     * <p>[概 要] クライアント ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEisClientId クライアント ID
     */
    public void setEisClientId(EisClientId newEisClientId) {
        eisClientId = newEisClientId;
    }

    /**
     * <p>[概 要] メッセージ ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEisMessageId メッセージ ID
     */
    public void setEisMessageId(EisMessageId newEisMessageId) {
        eisMessageId = newEisMessageId;
    }

    /**
     * <p>[概 要] 東西 OPC 識別コードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpcSbtCd 東西 OPC 識別コード
     */
    public void setOpcSbtCd(OpcSbtCd newOpcSbtCd) {
        opcSbtCd = newOpcSbtCd;
    }

    /**
     * <p>[概 要] ユーザ ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEisUserId ユーザ ID
     */
    public void setEisUserId(EisUserId newEisUserId) {
        eisUserId = newEisUserId;
    }

    /**
     * <p>[概 要] 個人ユーザ ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPersonalUserId 個人ユーザ ID
     */
    public void setPersonalUserId(EisUserId newPersonalUserId) {
        personalUserId = newPersonalUserId;
    }

    /**
     * <p>[概 要] 個人氏名 (漢字) を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPersonalUserName 個人氏名 (漢字)
     */
    public void setPersonalUserName(UserName newPersonalUserName) {
        personalUserName = newPersonalUserName;
    }

    /**
     * <p>[概 要] 会社を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCompanyNm 会社
     */
    public void setCompanyNm(CompanyNm newCompanyNm) {
        companyNm = newCompanyNm;
    }

    /**
     * <p>[概 要] 部署を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBusyoNm 部署
     */
    public void setBusyoNm(BusyoNm newBusyoNm) {
        busyoNm = newBusyoNm;
    }

    /**
     * <p>[概 要] 端末管理 ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermId 端末管理 ID
     */
    public void setTermId(TermId newTermId) {
        termId = newTermId;
    }

    /**
     * <p>[概 要] ユーザ区分コードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserKbnCd ユーザ区分コード
     */
    public void setUserKbnCd(UserKbnCd newUserKbnCd) {
        userKbnCd = newUserKbnCd;
    }

    /**
     * <p>[概 要] 送信元機能 ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSenderFunctionId 送信元機能 ID
     */
    public void setSenderFunctionId(SenderFunctionId newSenderFunctionId) {
        senderFunctionId = newSenderFunctionId;
    }

    /**
     * <p>[概 要] 送信元機能名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSenderFunctionName 送信元機能名
     */
    public void setSenderFunctionName(SenderFunctionName newSenderFunctionName) {
        senderFunctionName = newSenderFunctionName;
    }

    /**
     * <p>[概 要] 送信元 IP アドレスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSenderIpAddress 送信元 IP アドレス
     */
    public void setSenderIpAddress(SenderIpAddress newSenderIpAddress) {
        senderIpAddress = newSenderIpAddress;
    }

    /**
     * <p>[概 要] ログトレースキーを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0039SP 対応により追加。</p>
     * @param newLogTraceKey ログトレースキー
     */
    public void setLogTraceKey(LogTraceKey newLogTraceKey) {
        logTraceKey = newLogTraceKey;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("{");
        //CWK2-0039SP 修正開始
        //sb.append("messageLength = ");
        //sb.append(messageLength.toString());
        //sb.append(", eisClientId = ");
        //sb.append(eisClientId.toString());
        //sb.append(", eisMessageId = ");
        //sb.append(eisMessageId.toString());
        //sb.append(", opcSbtCd = ");
        //sb.append(opcSbtCd.toString());
        //sb.append(", eisUserId = ");
        //sb.append(eisUserId.toString());
        //sb.append(", personalUserId = ");
        //sb.append(personalUserId.toString());
        //sb.append(", personalUserName = ");
        //sb.append(personalUserName.toString());
        //sb.append(", companyNm = ");
        //sb.append(companyNm.toString());
        //sb.append(", busyoNm = ");
        //sb.append(busyoNm.toString());
        //sb.append(", termId = ");
        //sb.append(termId.toString());
        //sb.append(", userKbnCd = ");
        //sb.append(userKbnCd.toString());
        //sb.append(", senderFunctionId = ");
        //sb.append(senderFunctionId.toString());
        //sb.append(", senderFunctionName = ");
        //sb.append(senderFunctionName.toString());
        //sb.append(", senderIpAddress = ");
        //sb.append(senderIpAddress.toString());
        sb.append(toSimplifiedString());
        sb.append(", personalUserName = ");
        sb.append(personalUserName);
        sb.append(", companyNm = ");
        sb.append(companyNm);
        sb.append(", busyoNm = ");
        sb.append(busyoNm);
        sb.append(", senderFunctionName = ");
        sb.append(senderFunctionName);
        //CWK2-0150SP 削除開始
        //sb.append(", senderIpAddress = ");
        //sb.append(senderIpAddress);
        //CWK2-0150SP 削除終了
        //CWK2-0039SP 修正終了
        sb.append("}");

        return new String(sb);

    }

    /**
     * <p>[概 要] オブジェクトの簡略化された文字列表現を返します。</p>
     * <p>[詳 細] 総電文長、および各和名を除いた文字列表現を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0039SP 対応により追加。</p>
     * @return このオブジェクトの簡略化された文字列表現
     */
    public final String toSimplifiedString() {

        StringBuffer sb = new StringBuffer();

        sb.append("logTraceKey = ");
        sb.append(logTraceKey);
        sb.append(", messageLength = ");
        sb.append(messageLength);
        sb.append(", eisClientId = ");
        sb.append(eisClientId);
        sb.append(", eisMessageId = ");
        sb.append(eisMessageId);
        sb.append(", opcSbtCd = ");
        sb.append(opcSbtCd);
        sb.append(", eisUserId = ");
        sb.append(eisUserId);
        sb.append(", personalUserId = ");
        sb.append(personalUserId);
        sb.append(", termId = ");
        sb.append(termId);
        sb.append(", userKbnCd = ");
        sb.append(userKbnCd);
        sb.append(", senderFunctionId = ");
        sb.append(senderFunctionId);
        //CWK2-0150SP 追加開始
        sb.append(", senderIpAddress = ");
        sb.append(senderIpAddress);
        //CWK2-0150SP 追加終了

        return new String(sb);

    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractCompositeItem newInstance() {
        return new NodeCommonHeader();
    }

    /**
     * <p>[概 要] この電文項目オブジェクトのフォーマット情報を生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return この電文項目オブジェクトのフォーマット情報
     */
    protected IEisMessageItem[] getFormat() {
        return new IEisMessageItem[] {
            messageLength,
            eisClientId,
            eisMessageId,
            opcSbtCd,
            eisUserId,
            personalUserId,
            personalUserName,
            companyNm,
            busyoNm,
            termId,
            userKbnCd,
            senderFunctionId,
            senderFunctionName,
            //CWK2-0039SP 修正開始
            //senderIpAddress
            senderIpAddress,
            logTraceKey
            //CWK2-0039SP 修正終了
        };
    }

    /**
     * <p>[概 要] フォーマット情報に従って生成された電文項目オブジェクトの参照を
     *            更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param items 新しく生成された電文項目オブジェクトの配列
     */
    protected void updateItemReferences(IEisMessageItem[] items) {

        messageLength = (MessageLength)items[0];
        eisClientId = (EisClientId)items[1];
        eisMessageId = (EisMessageId)items[2];
        opcSbtCd = (OpcSbtCd)items[3];
        eisUserId = (EisUserId)items[4];
        personalUserId = (EisUserId)items[5];
        personalUserName = (UserName)items[6];
        companyNm = (CompanyNm)items[7];
        busyoNm = (BusyoNm)items[8];
        termId = (TermId)items[9];
        userKbnCd = (UserKbnCd)items[10];
        senderFunctionId = (SenderFunctionId)items[11];
        senderFunctionName = (SenderFunctionName)items[12];
        senderIpAddress = (SenderIpAddress)items[13];
        //CWK2-0039SP 追加行
        logTraceKey = (LogTraceKey)items[14];

    }

}

/*
 * $Log: NodeCommonHeader.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

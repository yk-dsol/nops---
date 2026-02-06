package jp.co.ntt_f.ops.base.message.eis.items.mure;

import jp.co.ntt_f.ops.base.message.eis.IEisMessageItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractCompositeItem;
import jp.co.ntt_f.ops.base.message.eis.items.ReservedItem;
import jp.co.ntt_f.ops.base.message.eis.items.common.MessageLength;

/**
 * <p>[概 要] MURE/IMRE インターフェースにおける電文共通部を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class MureCommonHeader extends AbstractCompositeItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MureCommonHeader.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 総電文長です。
     */
    private MessageLength messageLength = MessageLength.NULL;

    /**
     * 個別部電文長です。
     */
    private IndividualPartLength individualPartLength = IndividualPartLength.NULL;

    /**
     * 予備です。
     */
    private ReservedItem reservedItem1 = ReservedItem.RESERVED_ITEM_4;

    /**
     * 業務識別子です。
     */
    private BusinessId businessId = BusinessId.NULL;

    /**
     * RE・ID です。
     */
    private ReId reId = ReId.NULL;

    /**
     * 予備です。
     */
    private ReservedItem reservedItem2 = ReservedItem.RESERVED_ITEM_2;

    /**
     * 転送区分です。
     */
    private ForwardingType forwardingType = ForwardingType.SINGLE;

    /**
     * 予備です。
     */
    private ReservedItem reservedItem3 = ReservedItem.RESERVED_ITEM_1;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MureCommonHeader() {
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
     * <p>[概 要] 個別部電文長を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 個別部電文長
     */
    public IndividualPartLength getIndividualPartLength() {
        return individualPartLength;
    }

    /**
     * <p>[概 要] 業務識別子を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 業務識別子
     */
    public BusinessId getBusinessId() {
        return businessId;
    }

    /**
     * <p>[概 要] RE・ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return RE・ID
     */
    public ReId getReId() {
        return reId;
    }

    /**
     * <p>[概 要] 転送区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 転送区分
     */
    public ForwardingType getForwardingType() {
        return forwardingType;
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
     * <p>[概 要] 個別部電文長を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newIndividualPartLength 個別部電文長
     */
    public void setIndividualPartLength(IndividualPartLength newIndividualPartLength) {
        individualPartLength = newIndividualPartLength;
    }

    /**
     * <p>[概 要] 業務識別子を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBusinessId 業務識別子
     */
    public void setBusinessId(BusinessId newBusinessId) {
        businessId = newBusinessId;
    }

    /**
     * <p>[概 要] RE・ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReId RE・ID
     */
    public void setReId(ReId newReId) {
        reId = newReId;
    }

    /**
     * <p>[概 要] 転送区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newForwardingType 転送区分
     */
    public void setForwardingType(ForwardingType newForwardingType) {
        forwardingType = newForwardingType;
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
        sb.append("messageLength = ");
        sb.append(messageLength.toString());
        sb.append(", individualPartLength = ");
        sb.append(individualPartLength.toString());
        sb.append(", businessId = ");
        sb.append(businessId.toString());
        sb.append(", reId = ");
        sb.append(reId.toString());
        sb.append(", forwardingType = ");
        sb.append(forwardingType.toString());
        sb.append("}");

        return new String(sb);

    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractCompositeItem newInstance() {
        return new MureCommonHeader();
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
            individualPartLength,
            reservedItem1,
            businessId,
            reId,
            reservedItem2,
            forwardingType,
            reservedItem3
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
        individualPartLength = (IndividualPartLength)items[1];
        reservedItem1 = (ReservedItem)items[2];
        businessId = (BusinessId)items[3];
        reId = (ReId)items[4];
        reservedItem2 = (ReservedItem)items[5];
        forwardingType = (ForwardingType)items[6];
        reservedItem3 = (ReservedItem)items[7];

    }

}

/*
 * $Log: MureCommonHeader.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

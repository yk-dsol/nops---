package jp.co.ntt_f.ops.message.eis.node;

import jp.co.ntt_f.ops.base.message.eis.AbstractEisMessage;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessageItem;
import jp.co.ntt_f.ops.base.message.eis.items.node.EisMessageId;
import jp.co.ntt_f.ops.base.message.eis.items.node.NodeCommonHeader;
import jp.co.ntt_f.ops.message.eis.node.group.ConfirmAlarmDetailGroupList;
import jp.co.ntt_f.ops.message.eis.node.items.BillId;
import jp.co.ntt_f.ops.message.eis.node.items.KakuninDate;
import jp.co.ntt_f.ops.message.eis.node.items.KeihoCnt;
import jp.co.ntt_f.ops.message.eis.node.items.MsgKind;
import jp.co.nttcom.raspberry.integration.systemconnection.IConnectionPathInfo;
import jp.co.nttcom.raspberry.integration.systemconnection.messagedefinition.MessageFormatInfo;

/**
 * <p>[概 要] 監視SV送信用警報消込通知電文を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 業務SV、監視SV間で使用される電文です。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *             使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>Copyright(c) 2021 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 陳 ろ
 */
public final class ConfirmAlarmMonitoringSVNoticeBO extends AbstractNodeMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * この電文のメッセージ ID です。
     */
    public static final EisMessageId MESSAGE_ID = new EisMessageId("HA0905");

    /**
     * 電文種別です。
     */
    private MsgKind msgKind = MsgKind.NULL;

    /**
     * 警報確認詳細のビルIDです。
     */
    private BillId billId = BillId.NULL;

    /**
     * 確認決定日時です。
     */
    private KakuninDate kakuninDate = KakuninDate.NULL;

    /**
     * 警報数です。
     */
    private KeihoCnt keihoCnt = KeihoCnt.NULL;

    /**
     * 繰り返し部のリストです。
     */
    private ConfirmAlarmDetailGroupList groupList = new ConfirmAlarmDetailGroupList();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] this(<code>null</code>) へ処理を委譲します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ConfirmAlarmMonitoringSVNoticeBO() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 接続パス情報を指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param pathInfo 接続パス情報
     */
    public ConfirmAlarmMonitoringSVNoticeBO(IConnectionPathInfo pathInfo) {
        super(pathInfo);
        setEisMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] 電文種別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電文種別
     */
    public MsgKind getMsgKind() {
        return msgKind;
    }

    /**
     * <p>[概 要] 電文種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMsgKind 電文種別
     */
    public void setMsgKind(MsgKind newMsgKind) {
        msgKind = newMsgKind;
    }

    /**
     * <p>[概 要] ビルＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルＩＤ
     */
    public BillId getBillId() {
        return billId;
    }

    /**
     * <p>[概 要] ビルＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルＩＤ
     */
    public void setBillId(BillId newBillId) {
        billId = newBillId;
    }

    /**
     * <p>[概 要] 確認決定日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 確認決定日時
     */
    public KakuninDate getKakuninDate() {
        return kakuninDate;
    }

    /**
     * <p>[概 要] 確認決定日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKakuninDate 確認決定日時
     */
    public void setKakuninDate(KakuninDate newKakuninDate) {
        kakuninDate = newKakuninDate;
    }

    /**
     * <p>[概 要] 警報数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報数
     */
    public KeihoCnt getKeihoCnt() {
        return keihoCnt;
    }

    /**
     * <p>[概 要] 警報数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoCnt 警報数
     */
    public void setKeihoCnt(KeihoCnt newKeihoCnt) {
        keihoCnt = newKeihoCnt;
    }

    /**
     * <p>[概 要] 繰り返し部のリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 繰り返し部のリスト
     */
    public ConfirmAlarmDetailGroupList getGroupList() {
        return groupList;
    }

    /**
     * <p>[概 要] 繰り返し部のリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGroupList 繰り返し部のリスト
     */
    public void setGroupList(ConfirmAlarmDetailGroupList newGroupList) {
        groupList = newGroupList;
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param pathInfo 接続パス情報
     * @return このクラスのインスタンス
     */
    protected AbstractEisMessage newInstance(IConnectionPathInfo pathInfo) {
        return new ConfirmAlarmMonitoringSVNoticeBO(pathInfo);
    }

    /**
     * <p>[概 要] この電文オブジェクトのフォーマット情報を生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return この電文オブジェクトのフォーマット情報
     */
    protected IEisMessageItem[] getFormat() {

        return new IEisMessageItem[] {commonHeader, msgKind, billId, kakuninDate,
                keihoCnt, groupList};

    }

    /**
     * <p>[概 要] フォーマット情報に従って生成された電文項目オブジェクトの参照を
     * 更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param items 新しく生成された電文項目オブジェクトの配列
     */
    protected void updateItemReferences(IEisMessageItem[] items) {

        commonHeader = (NodeCommonHeader) items[0];
        msgKind = (MsgKind) items[1];
        billId = (BillId) items[2];
        kakuninDate = (KakuninDate) items[3];
        keihoCnt = (KeihoCnt) items[4];
        groupList = (ConfirmAlarmDetailGroupList) items[5];

    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append(super.toString());
        sb.append(", msgKind = ");
        sb.append(msgKind);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", kakuninDate = ");
        sb.append(kakuninDate);
        sb.append(", keihoCnt = ");
        sb.append(keihoCnt);
        sb.append(", groupList = ");
        sb.append(groupList);

        return sb.toString();

    }

    /**
     * <p>[概 要] 継承された抽象メソッドを実装します。</p>
     * <p>[詳 細] ポーティングにより追加した抽象メソッドであり、
     * このメソッドを使用している箇所はありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param paramMessageFormatInfo 未使用
     */
    public void setMessageFormatInfo(MessageFormatInfo paramMessageFormatInfo) {
        // 抽象メソッドを実装するのみとし、
        // メソッド内への処理の実装はしない。
    }
}

/*
 * $Log$
 */

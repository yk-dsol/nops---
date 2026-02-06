package jp.co.ntt_f.ops.message.cs.monitoring.confirmalarm.confirmalarmdetail;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.common.IAlarmDetailBO;
import jp.co.ntt_f.ops.message.cs.common.IBilInfoBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>[概 要] 配信SV端末送信用警報消込通知電文を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 監視SV、配信SV間及び配信SV、端末間で使用される電文です。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>Copyright(c) 2021 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 陳 ろ
 */
public final class ConfirmAlarmNoticeBO extends AbstractCsMessage implements IBilInfoBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * 配信SV、端末間で使用する警報電文メッセージIDです。
     */
    public static final String MESSAGE_ID = "AB0044";

    /**
     * 監視SV、配信SV間で使用する警報電文メッセージIDです。
     */
    public static final String MONITORING_MESSAGE_ID = "CB0003";

    /**
     * 電文種別です。
     */
    private int messageKind = NullValueConstants.INT_NULL;

    /**
     * ビルIDです。
     */
    private String billId;

    /**
     * 確認決定日時です。
     */
    private String kakuninDate;

    /**
     * 警報数です。
     */
    private int keihoCnt;

    /**
     * 警報格納リストです。
     */
    private List detailList = new ArrayList();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ConfirmAlarmNoticeBO() {
        setMessageId(MONITORING_MESSAGE_ID);
    }

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message  コピーの基になるメッセージ
     */
    public ConfirmAlarmNoticeBO(AbstractCsMessage message) {
        super(message);
    }

    /**
     * <p>[概 要] 電文種別を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電文種別
     */
    public int getMessageKind() {
        return messageKind;
    }

    /**
     * <p>[概 要] 電文種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMessageKind 電文種別
     */
    public void setMessageKind(int newMessageKind) {
        messageKind = newMessageKind;
    }

    /**
     * <p>[概 要] ビルIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルID
     */
    public String getBillId() {
        return billId;
    }

    /**
     * <p>[概 要] ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルID
     */
    public void setBillId(String newBillId) {
        billId = newBillId;
    }

    /**
     * <p>[概 要] 確認決定日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 確認決定日時
     */
    public String getKakuninDate() {
        return kakuninDate;
    }

    /**
     * <p>[概 要] 確認決定日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKakuninDate 確認決定日時
     */
    public void setKakuninDate(String newKakuninDate) {
        kakuninDate = newKakuninDate;
    }

    /**
     * <p>[概 要] 警報数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報数
     */
    public int getKeihoCnt() {
        return keihoCnt;
    }

    /**
     * <p>[概 要] 警報数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoCnt 警報数
     */
    public void setKeihoCnt(int newKeihoCnt) {
        keihoCnt = newKeihoCnt;
    }

    /**
     * <p>[概 要] 警報格納リストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報格納リスト
     */
    public List getDetailList() {
        return detailList;
    }

    /**
     * <p>[概 要] 警報格納リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDetailList 警報格納リスト
     */
    public void setDetailList(List newDetailList) {
        detailList = newDetailList;
    }

    /**
     * <p>[概 要] 警報格納リストに警報情報を追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo 警報情報
     */
    public void addDetailList(IBusinessObject bo) {
        detailList.add(bo);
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
        sb.append(", messageKind = ");
        sb.append(messageKind);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", kakuninDate = ");
        sb.append(kakuninDate);
        sb.append(", keihoCnt = ");
        sb.append(keihoCnt);
        sb.append(", detailList = {");
        int size = (detailList != null ? detailList.size() : 0);
        for (int i = 0; i < size; i++) {
            if (0 < i) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append("{");
            sb.append(detailList.get(i).toString());
            sb.append("}");
        }
        sb.append("}");

        return sb.toString();

    }

    /**
     * <p>[概 要] 警報電文のディープコピーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報電文
     */
    public Object clone() {

        ConfirmAlarmNoticeBO bo = new ConfirmAlarmNoticeBO(this);

        bo.setMessageKind(this.messageKind);
        bo.setBillId(this.billId);
        bo.setKakuninDate(this.kakuninDate);
        bo.setKeihoCnt(this.keihoCnt);
        int len = this.detailList.size();
        for (int i = 0; i < len; i++) {
            bo.addDetailList((IBusinessObject)
                    ((IAlarmDetailBO)this.detailList.get(i)).clone());
        }

        return (bo);
    }
}

/*
 * $Log$
 */
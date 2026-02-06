package jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.equipstatcompare;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;


/**
 * <p>[概 要] 初期情報取得要求電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 */
public class EquipStatCompareInitInfoGetReqMsgBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipStatCompareInitInfoGetReqMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * この電文の電文 ID です。
     */
    public static final String MESSAGE_ID = "BC0301";

    /**
     * ビルIDです。
     */
    private String billId;

    /**
     * スナップグループ管理ID1です。
     */
    private long snapGid1 = NullValueConstants.LONG_NULL;

    /**
     * スナップ種別1です。
     */
    private String snapSbt1;

    /**
     * 記録日時1です。
     */
    private String kirokuMdt1;

    /**
     * スナップグループ管理ID2です。
     */
    private long snapGid2 = NullValueConstants.LONG_NULL;

    /**
     * スナップ種別2です。
     */
    private String snapSbt2;

    /**
     * 記録日時2です。
     */
    private String kirokuMdt2;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EquipStatCompareInitInfoGetReqMsgBO() {
        super();
        setMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] ビルIDを返します。</p>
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
     * <p>[概 要] スナップグループ管理ID1を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return スナップグループ管理ID1
     */
    public long getSnapGid1() {
        return snapGid1;
    }

    /**
     * <p>[概 要] スナップグループ管理ID1を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSnapGid1 スナップグループ管理ID1
     */
    public void setSnapGid1(long newSnapGid1) {
        snapGid1 = newSnapGid1;
    }

    /**
     * <p>[概 要] スナップ種別1を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return スナップ種別1
     */
    public String getSnapSbt1() {
        return snapSbt1;
    }

    /**
     * <p>[概 要] スナップ種別1を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSnapSbt1 スナップ種別1
     */
    public void setSnapSbt1(String newSnapSbt1) {
        snapSbt1 = newSnapSbt1;
    }

    /**
     * <p>[概 要] 記録日時1を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 記録日時1
     */
    public String getKirokuMdt1() {
        return kirokuMdt1;
    }

    /**
     * <p>[概 要] 記録日時1を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKirokuMdt1 記録日時1
     */
    public void setKirokuMdt1(String newKirokuMdt1) {
        kirokuMdt1 = newKirokuMdt1;
    }

    /**
     * <p>[概 要] スナップグループ管理ID2を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return スナップグループ管理ID2
     */
    public long getSnapGid2() {
        return snapGid2;
    }

    /**
     * <p>[概 要] スナップグループ管理ID2を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSnapGid2 スナップグループ管理ID2
     */
    public void setSnapGid2(long newSnapGid2) {
        snapGid2 = newSnapGid2;
    }

    /**
     * <p>[概 要] スナップ種別2を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return スナップ種別2
     */
    public String getSnapSbt2() {
        return snapSbt2;
    }

    /**
     * <p>[概 要] スナップ種別2を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSnapSbt2 スナップ種別2
     */
    public void setSnapSbt2(String newSnapSbt2) {
        snapSbt2 = newSnapSbt2;
    }

    /**
     * <p>[概 要] 記録日時2を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 記録日時2
     */
    public String getKirokuMdt2() {
        return kirokuMdt2;
    }

    /**
     * <p>[概 要] 記録日時2を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKirokuMdt2 記録日時2
     */
    public void setKirokuMdt2(String newKirokuMdt2) {
        kirokuMdt2 = newKirokuMdt2;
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
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", snapGid1 = ");
        sb.append(snapGid1);
        sb.append(", snapSbt1 = ");
        sb.append(snapSbt1);
        sb.append(", kirokuMdt1 = ");
        sb.append(kirokuMdt1);
        sb.append(", snapGid2 = ");
        sb.append(snapGid2);
        sb.append(", snapSbt2 = ");
        sb.append(snapSbt2);
        sb.append(", kirokuMdt2 = ");
        sb.append(kirokuMdt2);

        return sb.toString();
    }
}

/*
 * $Log: EquipStatCompareInitInfoGetReqMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

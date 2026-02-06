package jp.co.ntt_f.ops.publishing.bizcomponent.support.operatorfirstactionsupport.NoticeInfoKanniPublish;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 配信先決定処理のＤＢアクセス時に使用する入力パラメータを格納するＢＯクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2008/01/11 v3_2-35 新規</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/11 宮澤 宇寛 初版
 */
public final class PublishingDecideInputBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PublishingDecideInputBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ビルIDです。
     */
    private String billId = null;

    /**
     * 端末グループIDです。
     */
    private long termGroupId = NullValueConstants.LONG_NULL;

    /**
     * 警報区分です。
     */
    private int keihouKbn = NullValueConstants.INT_NULL;

    /**
     * 東西OPC識別CDです。
     */
    private int opcSbtCd = NullValueConstants.INT_NULL;

    /**
     * 監視端末種別ＣＤです。
     */
    private int ktermSbt = NullValueConstants.INT_NULL;

    /**
     * 送信元ＩＰアドレスです。
     */
    private String senderIpAddress = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public PublishingDecideInputBO() {
        super();
    }

    /**
     * <p>[概 要] ビルIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return billId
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
     * <p>[概 要] 端末グループIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return termGroupId
     */
    public long getTermGroupId() {
        return termGroupId;
    }

    /**
     * <p>[概 要] 端末グループIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newtermGroupId 端末グループID
     */
    public void setTermGroupId(long newtermGroupId) {
        termGroupId = newtermGroupId;
    }

    /**
     * <p>[概 要] 警報区分CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return keihouKbn
     */
    public int getKeihouKbn() {
        return keihouKbn;
    }

    /**
     * <p>[概 要] 警報区分CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouKbn 警報区分CD
     */
    public void setKeihouKbn(int newKeihouKbn) {
        keihouKbn = newKeihouKbn;
    }

    /**
     * <p>[概 要] 東西OPC識別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return opcSbtCd
     */
    public int getOpcSbtCd() {
        return opcSbtCd;
    }

    /**
     * <p>[概 要] 東西OPC識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpcSbtCd 東西OPC識別CD
     */
    public void setOpcSbtCd(int newOpcSbtCd) {
        opcSbtCd = newOpcSbtCd;
    }

    /**
     * <p>[概 要] 監視端末種別ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ktermSbt
     */
    public int getKtermSbt() {
        return ktermSbt;
    }

    /**
     * <p>[概 要] 監視端末種別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKtermSbt 監視端末種別ＣＤ
     */
    public void setKtermSbt(int newKtermSbt) {
        ktermSbt = newKtermSbt;
    }

    /**
     * <p>[概 要] 送信元ＩＰアドレスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return senderIpAddress
     */
    public String getSenderIpAddress() {
        return senderIpAddress;
    }

    /**
     * <p>[概 要] 送信元ＩＰアドレスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSenderIpAddress 監視端末種別ＣＤ
     */
    public void setSenderIpAddress(String newSenderIpAddress) {
        senderIpAddress = newSenderIpAddress;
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
        sb.append(", termGroupId = ");
        sb.append(termGroupId);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", keihouKbn = ");
        sb.append(keihouKbn);
        sb.append(", opcSbtCd = ");
        sb.append(opcSbtCd);
        sb.append(", ktermSbt = ");
        sb.append(ktermSbt);
        sb.append(", senderIpAddress = ");
        sb.append(senderIpAddress);

        return sb.toString();

    }
}

/*
 * $Log: PublishingDecideInputBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

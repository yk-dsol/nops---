package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.sql.Timestamp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 待ちタイマ中警報管理Eに登録する警報の情報です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 */
final class WaitingTimerInfoBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: WaitingTimerInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 発生警報IDです。
     */
    private long genId = NullValueConstants.LONG_NULL;

    /**
     * ビルIDです。
     */
    private String billId = null;

    /**
     * 待ちタイムアウト日時です。
     */
    private Timestamp matiTimeoutDt = null;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public WaitingTimerInfoBO() {
    }


    /**
     * <p>[概 要] 発生警報IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生警報ID
     */
    public long getGenId() {
        return genId;
    }

    /**
     * <p>[概 要] 発生警報IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenId 発生警報ID
     */
    public void setGenId(long newGenId) {
        this.genId = newGenId;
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
        this.billId = newBillId;
    }

    /**
     * <p>[概 要] 待ちタイムアウト日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 待ちタイムアウト日時
     */
    public Timestamp getMatiTimeoutDt() {
        return matiTimeoutDt;
    }

    /**
     * <p>[概 要] 待ちタイムアウト日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMatiTimeoutDt 待ちタイムアウト日時
     */
    public void setMatiTimeoutDt(Timestamp newMatiTimeoutDt) {
        this.matiTimeoutDt = newMatiTimeoutDt;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("WaitingTimerInfoBO = [");
        sb.append("genId = ");
        sb.append(genId);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", matiTimeoutDt = ");
        sb.append(matiTimeoutDt);
        sb.append("]");

        return new String(sb);
    }

}

/*
 * $Log: WaitingTimerInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

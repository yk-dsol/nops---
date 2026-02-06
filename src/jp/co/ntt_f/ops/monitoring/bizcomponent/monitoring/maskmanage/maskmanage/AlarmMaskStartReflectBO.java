package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.sql.Timestamp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 警報マスクの開始時に監視装置の状態を更新するための情報です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 */
final class AlarmMaskStartReflectBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmMaskStartReflectBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ビルIDです。
     */
    private String billId = null;

    /**
     * 判定基準となるシステム日時です。
     */
    private Timestamp timeoutSysDt = null;

    /**
     * 警報マスク状態フラグです。
     */
    private int keihoMskPosFlg = NullValueConstants.INT_NULL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AlarmMaskStartReflectBO() {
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
     * <p>[概 要] 判定基準となるシステム日時を返します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return システム日時
     */
    public Timestamp getTimeoutSysDt() {
        return timeoutSysDt;
    }

    /**
     * <p>[概 要] 判定基準となるシステム日時を設定します。</P>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTimeoutSysDt システム日時
     */
    public void setTimeoutSysDt(Timestamp newTimeoutSysDt) {
        this.timeoutSysDt = newTimeoutSysDt;
    }

    /**
     * <p>[概 要] 警報マスク状態フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報マスク状態フラグ
     */
    public int getKeihoMskPosFlg() {
        return keihoMskPosFlg;
    }

    /**
     * <p>[概 要] 警報マスク状態フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoMskPosFlg 警報マスク状態フラグ
     */
    public void setKeihoMskPosFlg(int newKeihoMskPosFlg) {
        this.keihoMskPosFlg = newKeihoMskPosFlg;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("AlarmMaskStartReflectBO = [");
        sb.append("billId = ");
        sb.append(billId);
        sb.append(", timeoutSysDt = ");
        sb.append(timeoutSysDt);
        sb.append(", keihoMskPosFlg = ");
        sb.append(keihoMskPosFlg);
        sb.append("]");

        return new String(sb);
    }

}

/*
 * $Log: AlarmMaskStartReflectBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

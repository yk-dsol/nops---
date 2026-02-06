package jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage;

import java.util.Date;

/**
 * <p>[概 要] 警報確認詳細画面の起動順を決定するための情報を保持するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/15 CWK2-0045 PT 対応。 </p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 */
final class ConfirmAlarmDispAlarmInfo {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ConfirmAlarmDispAlarmInfo.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * ビル情報です。
     */
    private BillInfo billInfo;

    /**
     * 警報発生日時です。
     */
    private Date alarmGenDt;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    ConfirmAlarmDispAlarmInfo() {
    }

    /**
     * <p>[概 要] ビル情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル情報
     */
    public BillInfo getBillInfo() {
        return billInfo;
    }

    /**
     * <p>[概 要] ビル情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillInfo ビル情報のビルID
     */
    public void setBillInfo(BillInfo newBillInfo) {
        billInfo = newBillInfo;
    }

    /**
     * <p>[概 要] 警報発生日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報発生日時
     */
    public Date getAlarmGenDt() {
        return alarmGenDt;
    }

    /**
     * <p>[概 要] 警報発生日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmGenDt 警報発生日時
     */
    public void setAlarmGenDt(Date newAlarmGenDt) {
        alarmGenDt = newAlarmGenDt;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        // ビルＩＤ
        sb.append("billInfo = ");
        sb.append(billInfo);
        // 警報発生日時
        sb.append(", alarmGenDt = ");
        sb.append(alarmGenDt);

        return sb.toString();
    }
}

/*
 * $Log: ConfirmAlarmDispAlarmInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
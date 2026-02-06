package jp.co.ntt_f.ops.measurement.rmi.equipinfoget;

import jp.co.ntt_f.ops.base.message.rmi.AbstractRmiRequestMessage;

/**
 * <p>[概 要] 定時計測採取スケジュール登録要求パラメータオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
public final class ReqEntryScdul extends AbstractRmiRequestMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ReqEntryScdul.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ビル ID です。
     */
    private String billId;

    /**
     * スケジュール開始日時です。
     */
    private String scheStrtMdt;

    /**
     * スケジュール終了日時です。
     */
    private String scheEndMdt;

    /**
     * スケジュール実行間隔です。
     */
    private String scheExe;

    /**
     * 記事です。
     */
    private String kiji;

    /**
     * 要求設備数です。
     */
    private String reqEquipNum;

    /**
     * 監視装置 ID です。
     */
    private String[] sotiId;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ReqEntryScdul() {
    }

    /**
     * <p>[概 要] ビル ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル ID
     */
    public String getBillId() {
        return billId;
    }

    /**
     * <p>[概 要] スケジュール開始日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return スケジュール開始日時
     */
    public String getScheStrtMdt() {
        return scheStrtMdt;
    }

    /**
     * <p>[概 要] スケジュール終了日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return スケジュール終了日時
     */
    public String getScheEndMdt() {
        return scheEndMdt;
    }

    /**
     * <p>[概 要] スケジュール実行間隔を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return スケジュール実行間隔
     */
    public String getScheExe() {
        return scheExe;
    }

    /**
     * <p>[概 要] 記事を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 記事
     */
    public String getKiji() {
        return kiji;
    }

    /**
     * <p>[概 要] 要求設備数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 要求設備数
     */
    public String getReqEquipNum() {
        return reqEquipNum;
    }

    /**
     * <p>[概 要] 監視装置 ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置 ID
     */
    public String[] getSotiId() {
        return sotiId;
    }

    /**
     * <p>[概 要] ビル ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビル ID
     */
    public void setBillId(String newBillId) {
        billId = newBillId;
    }

    /**
     * <p>[概 要] スケジュール開始日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScheStrtMdt スケジュール開始日時
     */
    public void setScheStrtMdt(String newScheStrtMdt) {
        scheStrtMdt = newScheStrtMdt;
    }

    /**
     * <p>[概 要] スケジュール終了日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScheEndMdt スケジュール終了日時
     */
    public void setScheEndMdt(String newScheEndMdt) {
        scheEndMdt = newScheEndMdt;
    }

    /**
     * <p>[概 要] スケジュール実行間隔を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScheExe スケジュール実行間隔
     */
    public void setScheExe(String newScheExe) {
        scheExe = newScheExe;
    }

    /**
     * <p>[概 要] 記事を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKiji 記事
     */
    public void setKiji(String newKiji) {
        kiji = newKiji;
    }

    /**
     * <p>[概 要] 要求設備数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReqEquipNum 要求設備数
     */
    public void setReqEquipNum(String newReqEquipNum) {
        reqEquipNum = newReqEquipNum;
    }

    /**
     * <p>[概 要] 監視装置 ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置 ID
     */
    public void setSotiId(String[] newSotiId) {
        sotiId = newSotiId;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] "name = value, name = value, ..." の書式で全てのパラメータの内容を
     *            書式編集した文字列を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append(super.toString());
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", scheStrtMdt = ");
        sb.append(scheStrtMdt);
        sb.append(", scheEndMdt = ");
        sb.append(scheEndMdt);
        sb.append(", scheExe = ");
        sb.append(scheExe);
        sb.append(", kiji = ");
        sb.append(kiji);
        sb.append(", reqEquipNum = ");
        sb.append(reqEquipNum);

        sb.append(", sotiId = ");
        if (sotiId != null) {
            int length = sotiId.length;
            sb.append("{");
            for (int i = 0; i < length; i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append("[");
                sb.append(i);
                sb.append("] = ");
                sb.append(sotiId[i]);
            }
            sb.append("}");
        } else {
            sb.append(sotiId);
        }
        return new String(sb);

    }

}

/*
 * $Log: ReqEntryScdul.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

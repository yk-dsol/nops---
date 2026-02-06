package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.fixtimemeasextr.fixtimemeasextr;

import java.sql.Timestamp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] スケジュール重複チェック情報格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
final class ScdulDuplicateCheckBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ScdulDuplicateCheckBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ビルIDです。
     */
    private String billId;

    /**
     * スケジュール開始日時です。
     */
    private Timestamp scheStrtMdt;

    /**
     * スケジュール終了日時です。
     */
    private Timestamp scheEndMdt;

    /**
     * 定時計測スケジュールIDです。
     */
    private long teijiScheId = NullValueConstants.LONG_NULL;

    /**
     * 状態フラグです。
     */
    private int status = NullValueConstants.INT_NULL;

    /**
     * スケジュール重複件数です。
     */
    private int duplicateCnt = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ScdulDuplicateCheckBO() {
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
     * <p>[概 要] 定時計測スケジュールIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定時計測スケジュールID
     */
    public long getTeijiScheId() {
        return teijiScheId;
    }

    /**
     * <p>[概 要] 定時計測スケジュールIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTeijiScheId 定時計測スケジュールID
     */
    public void setTeijiScheId(long newTeijiScheId) {
        teijiScheId = newTeijiScheId;
    }

    /**
     * <p>[概 要] スケジュール開始日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return スケジュール開始日時
     */
    public Timestamp getScheStrtMdt() {
        return scheStrtMdt;
    }

    /**
     * <p>[概 要] スケジュール開始日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScheStrtMdt スケジュール開始日時
     */
    public void setScheStrtMdt(Timestamp newScheStrtMdt) {
        scheStrtMdt = newScheStrtMdt;
    }

    /**
     * <p>[概 要] スケジュール終了日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return スケジュール終了日時
     */
    public Timestamp getScheEndMdt() {
        return scheEndMdt;
    }

    /**
     * <p>[概 要] スケジュール終了日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScheEndMdt スケジュール終了日時
     */
    public void setScheEndMdt(Timestamp newScheEndMdt) {
        scheEndMdt = newScheEndMdt;
    }

    /**
     * <p>[概 要] 状態フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 状態フラグ
     */
    public int getStatus() {
        return status;
    }

    /**
     * <p>[概 要] 状態フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newStatus 状態フラグ
     */
    public void setStatus(int newStatus) {
        status = newStatus;
    }

    /**
     * <p>[概 要] スケジュール重複件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return スケジュール重複件数
     */
    public int getDuplicateCnt() {
        return duplicateCnt;
    }

    /**
     * <p>[概 要] スケジュール重複件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDuplicateCnt スケジュール重複件数
     */
    public void setDuplicateCnt(int newDuplicateCnt) {
        duplicateCnt = newDuplicateCnt;
    }

    /**
     * <p>[概 要] 文字列表現を返します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("billId = ");
        sb.append(billId);
        sb.append(", teijiScheId = ");
        sb.append(teijiScheId);
        sb.append(", scheStrtMdt = ");
        sb.append(scheStrtMdt);
        sb.append(", scheEndMdt = ");
        sb.append(scheEndMdt);
        sb.append(", status = ");
        sb.append(status);
        sb.append(", duplicateCnt = ");
        sb.append(duplicateCnt);

        return sb.toString();
    }
}

/*
 * $Log: ScdulDuplicateCheckBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

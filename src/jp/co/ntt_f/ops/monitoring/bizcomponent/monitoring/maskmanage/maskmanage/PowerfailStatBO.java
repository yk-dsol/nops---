package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.sql.Timestamp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ビル状態管理Eを更新する停電状態です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 */
final class PowerfailStatBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailStatBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ビルIDです。
     */
    private String billId = null;

    /**
     * 停電待ち判定フラグです。
     */
    private int tidenmachiFlg = NullValueConstants.INT_NULL;

    /**
     * 停電マスク状態フラグです。
     */
    private int tidenmskPosFlg = NullValueConstants.INT_NULL;

    /**
     * タイマ設定日時です。
     */
    private Timestamp timerDt = null;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public PowerfailStatBO() {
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
     * <p>[概 要] 停電待ち判定フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電待ち判定フラグ
     */
    public int getTidenmachiFlg() {
        return tidenmachiFlg;
    }

    /**
     * <p>[概 要] 停電待ち判定フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTidenmachiFlg 停電待ち判定フラグ
     */
    public void setTidenmachiFlg(int newTidenmachiFlg) {
        tidenmachiFlg = newTidenmachiFlg;
    }

    /**
     * <p>[概 要] 停電マスク状態フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電マスク状態フラグ
     */
    public int getTidenmskPosFlg() {
        return tidenmskPosFlg;
    }

    /**
     * <p>[概 要] 停電マスク状態フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTidenmskPosFlg 停電マスク状態フラグ
     */
    public void setTidenmskPosFlg(int newTidenmskPosFlg) {
        tidenmskPosFlg = newTidenmskPosFlg;
    }

    /**
     * <p>[概 要] タイマ設定日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return タイマ設定日時
     */
    public Timestamp getTimerDt() {
        return timerDt;
    }

    /**
     * <p>[概 要] タイマ設定日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTimerDt タイマ設定日時
     */
    public void setTimerDt(Timestamp newTimerDt) {
        timerDt = newTimerDt;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("PowerfailStatBO = [");
        sb.append("billId = ");
        sb.append(billId);
        sb.append(", tidenmachiFlg = ");
        sb.append(tidenmachiFlg);
        sb.append(", tidenmskPosFlg = ");
        sb.append(tidenmskPosFlg);
        sb.append(", timerDt = ");
        sb.append(timerDt);
        sb.append("]");

        return new String(sb);
    }

}

/*
 * $Log: PowerfailStatBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

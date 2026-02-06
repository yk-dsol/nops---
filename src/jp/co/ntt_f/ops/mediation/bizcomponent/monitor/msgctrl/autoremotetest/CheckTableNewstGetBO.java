package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.autoremotetest;

import java.sql.Timestamp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 単一診断テーブル最新取得格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 */
public final class CheckTableNewstGetBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CheckTableNewstGetBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * 時計情報(最小)です。
     */
    private Timestamp minTime;

    /**
     * 時計情報(最大)です。
     */
    private Timestamp maxTime;

    /**
     * 診断グループ識別です。
     */
    private String shindanG;

    /**
     * 識別フラグです。
     */
    private int sikibetuFlg = NullValueConstants.INT_NULL;

    /**
     * 診断情報取得日時です。
     */
    private Timestamp sindanSyuMdt;

    /**
     * 継続フラグです。
     */
    private int kizokuFlg = NullValueConstants.INT_NULL;

    /**
     * エラーCDです。
     */
    private String errorCd;

    /**
     * 診断IDです。
     */
    private long sindanId = NullValueConstants.LONG_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CheckTableNewstGetBO() {

    }

    /**
     * <p>[概 要] 監視装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ID
     */
    public String getSotiId() {
        return sotiId;
    }

    /**
     * <p>[概 要] 監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ID
     */
    public void setSotiId(String newSotiId) {
        sotiId = newSotiId;
    }


    /**
     * <p>[概 要] 時計情報(最大)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時計情報(最大)
     */
    public Timestamp getMaxTime() {
        return maxTime;
    }

    /**
     * <p>[概 要] 時計情報(最大)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMaxTime 時計情報(最大)
     */
    public void setMaxTime(Timestamp newMaxTime) {
        maxTime = newMaxTime;
    }

    /**
     * <p>[概 要] 時計情報(最小)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時計情報(最小)
     */
    public Timestamp getMinTime() {
        return minTime;
    }

    /**
     * <p>[概 要] 時計情報(最小)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMinTime 時計情報(最小)
     */
    public void setMinTime(Timestamp newMinTime) {
        minTime = newMinTime;
    }

    /**
     * <p>[概 要] 診断グループ識別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 診断グループ識別
     */
    public String getShindanG() {
        return shindanG;
    }

    /**
     * <p>[概 要] 診断グループ識別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newShindanG 診断グループ識別
     */
    public void setShindanG(String newShindanG) {
        shindanG = newShindanG;
    }

    /**
     * <p>[概 要] 識別フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 識別フラグ
     */
    public int getSikibetuFlg() {
        return sikibetuFlg;
    }

    /**
     * <p>[概 要] 識別フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSikibetuFlg 識別フラグ
     */
    public void setSikibetuFlg(int newSikibetuFlg) {
        sikibetuFlg = newSikibetuFlg;
    }

    /**
     * <p>[概 要] 診断情報取得日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 診断情報取得日時
     */
    public Timestamp getSindanSyuMdt() {
        return sindanSyuMdt;
    }

    /**
     * <p>[概 要] 診断情報取得日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSindanSyuMdt 診断情報取得日時
     */
    public void setSindanSyuMdt(Timestamp newSindanSyuMdt) {
        sindanSyuMdt = newSindanSyuMdt;
    }

    /**
     * <p>[概 要] 継続フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 継続フラグ
     */
    public int getKizokuFlg() {
        return kizokuFlg;
    }

    /**
     * <p>[概 要] 継続フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKizokuFlg 継続フラグ
     */
    public void setKizokuFlg(int newKizokuFlg) {
        kizokuFlg = newKizokuFlg;
    }

    /**
     * <p>[概 要] エラーCDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エラーCD
     */
    public String getErrorCd() {
        return errorCd;
    }

    /**
     * <p>[概 要] エラーCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newErrorCd エラーCD
     */
    public void setErrorCd(String newErrorCd) {
        errorCd = newErrorCd;
    }

    /**
     * <p>[概 要] 診断IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 診断ID
     */
    public long getSindanId() {
        return sindanId;
    }

    /**
     * <p>[概 要] 診断IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSindanId 診断ID
     */
    public void setSindanId(long newSindanId) {
        sindanId = newSindanId;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("sotiId = ");
        sb.append(sotiId);
        sb.append(", maxTime = ");
        sb.append(maxTime);
        sb.append(", minTime = ");
        sb.append(minTime);
        sb.append(", sindanSyuMdt = ");
        sb.append(sindanSyuMdt);
        sb.append(", shindanG = ");
        sb.append(shindanG);
        sb.append(", sikibetuFlg = ");
        sb.append(sikibetuFlg);
        sb.append(", kizokuFlg = ");
        sb.append(kizokuFlg);
        sb.append(", errorCd = ");
        sb.append(errorCd);
        sb.append(", sindanId = ");
        sb.append(sindanId);

        return sb.toString();
    }
}

/*
 * $Log: CheckTableNewstGetBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

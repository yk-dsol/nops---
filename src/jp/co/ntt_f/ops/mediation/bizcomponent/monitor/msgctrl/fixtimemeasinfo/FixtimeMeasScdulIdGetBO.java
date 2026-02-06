package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.fixtimemeasinfo;

import java.sql.Timestamp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 定時計測値通信異常取得格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 廣瀬 直之
 */
final class FixtimeMeasScdulIdGetBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FixtimeMeasScdulIdGetBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * センタ接続装置IDです。
     */
    private String centerDivId;

    /**
     * 現用フラグです。
     */
    private int genyouFlg = NullValueConstants.INT_NULL;

    /**
     * 要求状態フラグです。
     */
    private int yokyuPosFlg = NullValueConstants.INT_NULL;

    /**
     * 定時計測スケジュールIDです。
     */
    private long teijiScheId = NullValueConstants.LONG_NULL;

    /**
     * スケジュール開始日時です。
     */
    private Timestamp scheStrtMdt;

    /**
     * スケジュール実行間隔です。
     */
    private int scheExe = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public FixtimeMeasScdulIdGetBO() {
        super();
    }

    /**
     * <p>[概 要] センタ接続装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return センタ接続装置ID
     */
    public String getCenterDivId() {
        return centerDivId;
    }

    /**
     * <p>[概 要] センタ接続装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCenterDivId センタ接続装置ID
     */
    public void setCenterDivId(String newCenterDivId) {
        centerDivId = newCenterDivId;
    }

    /**
     * <p>[概 要] 現用フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 現用フラグ
     */
    public int getGenyouFlg() {
        return genyouFlg;
    }

    /**
     * <p>[概 要] 現用フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenyouFlg 現用フラグ
     */
    public void setGenyouFlg(int newGenyouFlg) {
        genyouFlg = newGenyouFlg;
    }

    /**
     * <p>[概 要] 要求状態フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 要求状態フラグ
     */
    public int getYokyuPosFlg() {
        return yokyuPosFlg;
    }

    /**
     * <p>[概 要] 要求状態フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYokyuPosFlg 要求状態フラグ
     */
    public void setYokyuPosFlg(int newYokyuPosFlg) {
        yokyuPosFlg = newYokyuPosFlg;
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
     * <p>[概 要] スケジュール実行間隔を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return スケジュール実行間隔
     */
    public int getScheExe() {
        return scheExe;
    }

    /**
     * <p>[概 要] スケジュール実行間隔を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScheExe スケジュール実行間隔
     */
    public void setScheExe(int newScheExe) {
        scheExe = newScheExe;
    }


    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("centerDivId = ");
        sb.append(centerDivId);
        sb.append(", genyouFlg = ");
        sb.append(genyouFlg);
        sb.append(", yokyuPosFlg = ");
        sb.append(yokyuPosFlg);
        sb.append(", teijiScheId = ");
        sb.append(teijiScheId);
        sb.append(", scheStrtMdt = ");
        sb.append(scheStrtMdt);
        sb.append(", scheExe = ");
        sb.append(scheExe);

        return sb.toString();

    }
}

/*
 * $Log: FixtimeMeasScdulIdGetBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

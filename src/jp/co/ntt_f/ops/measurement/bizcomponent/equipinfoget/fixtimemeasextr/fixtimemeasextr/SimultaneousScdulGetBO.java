package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.fixtimemeasextr.fixtimemeasextr;

import java.sql.Timestamp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 同時実行スケジュール情報格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/4/6 CWK2-0010 SP 対応により追加。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 野崎 啓史
 */

final class SimultaneousScdulGetBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SimultaneousScdulGetBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * スケジュール開始日時です。
     */
    private Timestamp scheStrtMdt;

    /**
     * スケジュール終了日時です。
     */
    private Timestamp scheEndMdt;

    /**
     * 激甚フラグです。
     */
    private int gekijinFlg = NullValueConstants.INT_NULL;

    /**
     * 開始/終了日時です。
     */
    private Timestamp strtEndMdt;

    /**
     * 開始/終了区分です。
     */
    private int strtEndKbn = NullValueConstants.INT_NULL;

    /**
     * 定時計測スケジュールIDです。
     */
    private String teijiScheId;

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
     * <p>[概 要] 激甚フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 激甚フラグ
     */
    public int getGekijinFlg() {
        return gekijinFlg;
    }

    /**
     * <p>[概 要] 激甚フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGekijinFlg 激甚フラグ
     */
    public void setGekijinFlg(int newGekijinFlg) {
        gekijinFlg = newGekijinFlg;
    }

    /**
     * <p>[概 要] 開始/終了日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 開始/終了日時
     */
    public Timestamp getStrtEndMdt() {
        return strtEndMdt;
    }

    /**
     * <p>[概 要] 開始/終了日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newStrtEndMdt 開始/終了日時
     */
    public void setStrtEndMdt(Timestamp newStrtEndMdt) {
        strtEndMdt = newStrtEndMdt;
    }

    /**
     * <p>[概 要] 開始/終了区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 開始/終了区分
     */
    public int getStrtEndKbn() {
        return strtEndKbn;
    }

    /**
     * <p>[概 要] 開始/終了区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newStrtEndKbn 開始/終了区分
     */
    public void setStrtEndKbn(int newStrtEndKbn) {
        strtEndKbn = newStrtEndKbn;
    }

    /**
     * <p>[概 要] 定時計測スケジュールIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定時計測スケジュールID
     */
    public String getTeijiScheId() {
        return teijiScheId;
    }

    /**
     * <p>[概 要] 定時計測スケジュールIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTeijiScheId 定時計測スケジュールID
     */
    public void setTeijiScheId(String newTeijiScheId) {
        teijiScheId = newTeijiScheId;
    }

    /**
     * <p>[概 要] 文字列表現を返します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("scheStrtMdt = ");
        sb.append(scheStrtMdt);
        sb.append(", scheEndMdt = ");
        sb.append(scheEndMdt);
        sb.append(", gekijinFlg = ");
        sb.append(gekijinFlg);
        sb.append(", strtEndMdt = ");
        sb.append(strtEndMdt);
        sb.append(", strtEndKbn = ");
        sb.append(strtEndKbn);
        sb.append(", teijiScheId");
        sb.append(teijiScheId);

        return sb.toString();
    }
}

/*
 * $Log: SimultaneousScdulGetBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

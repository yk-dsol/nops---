package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.powerfailgensttnlistfilter;

import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.AbstractGenSttnListAlarmInfo;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 停電発生状況一覧（フィルタ）機能で使用する警報情報を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 */
final class PowerfailGenSttnListFilterAlarmInfo extends AbstractGenSttnListAlarmInfo {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailGenSttnListFilterAlarmInfo.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 地気端子種別 CD です。
     */
    private int tikitansisbtCd = NullValueConstants.INT_NULL;

    /**
     * 警報情報の最新設定値識別CD 1 です。
     */
    private int newestSetteisbtCd1 = NullValueConstants.INT_NULL;

    /**
     * 警報情報の最新時間しきい値 1 設定値です。
     */
    private int newestTm1Value = NullValueConstants.INT_NULL;

    /**
     * 警報情報の最新設定値識別CD 2 設定値です。
     */
    private int newestSetteisbtCd2 = NullValueConstants.INT_NULL;

    /**
     * 警報情報の最新時間しきい値 2 設定値です。
     */
    private int newestTm2Value = NullValueConstants.INT_NULL;

    /**
     * 警報情報の発生計測値情報です。
     */
    private final List genMeasValInfoList = new ArrayList();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    PowerfailGenSttnListFilterAlarmInfo() {
    }

    /**
     * <p>[概 要] 地気端子種別 CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 地気端子種別 CD
     */
    public int getTikitansisbtCd() {
        return this.tikitansisbtCd;
    }

    /**
     * <p>[概 要] 地気端子種別 CD を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTikitansisbtCd 地気端子種別 CD
     */
    public void setTikitansisbtCd(int newTikitansisbtCd) {
        this.tikitansisbtCd = newTikitansisbtCd;
    }

    /**
     * <p>[概 要] 最新設定値識別CD 1 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新設定値識別CD 1
     */
    public int getNewestSetteisbtCd1() {
        return this.newestSetteisbtCd1;
    }

    /**
     * <p>[概 要] 最新設定値識別CD 1 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestSetteisbtCd1 最新設定値識別CD 1
     */
    public void setNewestSetteisbtCd1(int newNewestSetteisbtCd1) {
        this.newestSetteisbtCd1 = newNewestSetteisbtCd1;
    }

    /**
     * <p>[概 要] 最新時間しきい値 1 設定値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新時間しきい値 1 設定値
     */
    public int getNewestTm1Value() {
        return this.newestTm1Value;
    }

    /**
     * <p>[概 要] 最新時間しきい値 1 設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestTm1Value 最新時間しきい値 1 設定値
     */
    public void setNewestTm1Value(int newNewestTm1Value) {
        this.newestTm1Value = newNewestTm1Value;
    }

    /**
     * <p>[概 要] 最新設定値識別CD 2 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新設定値識別CD 2
     */
    public int getNewestSetteisbtCd2() {
        return this.newestSetteisbtCd2;
    }

    /**
     * <p>[概 要] 最新設定値識別CD 2 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestSetteisbtCd2 最新設定値識別CD 2
     */
    public void setNewestSetteisbtCd2(int newNewestSetteisbtCd2) {
        this.newestSetteisbtCd2 = newNewestSetteisbtCd2;
    }

    /**
     * <p>[概 要] 最新時間しきい値 2 設定値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新時間しきい値 2 設定値
     */
    public int getNewestTm2Value() {
        return this.newestTm2Value;
    }

    /**
     * <p>[概 要] 最新時間しきい値 2 設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestTm2Value 最新時間しきい値 2 設定値
     */
    public void setNewestTm2Value(int newNewestTm2Value) {
        this.newestTm2Value = newNewestTm2Value;
    }

    /**
     * <p>[概 要] 警報情報の発生計測値情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生計測値情報
     */
    public List getGenMeasValInfoList() {
        return this.genMeasValInfoList;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append(super.toString());
        // 地気端子種別 CD
        sb.append(", tikitansisbtCd = ");
        sb.append(tikitansisbtCd);
        // 最新設定値識別CD 1
        sb.append(", newestSetteisbtCd1 = ");
        sb.append(newestSetteisbtCd1);
        // 最新時間しきい値 1 設定値
        sb.append(", newestTm1Value = ");
        sb.append(newestTm1Value);
        // 最新設定値識別CD 2
        sb.append(", newestSetteisbtCd2 = ");
        sb.append(newestSetteisbtCd2);
        // 最新時間しきい値 2 設定値
        sb.append(", newestTm2Value = ");
        sb.append(newestTm2Value);
        // 発生計測値情報
        sb.append(", genMeasValInfoList = {");
        int size = genMeasValInfoList.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append("{");
            sb.append(genMeasValInfoList.get(i)).toString();
            sb.append("}");
        }
        sb.append("}");

        return sb.toString();
    }
}

/*
 * $Log: PowerfailGenSttnListFilterAlarmInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

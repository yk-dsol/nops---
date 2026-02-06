package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common;

import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] ビル状態と設備状態の最新状態を保持するための警報情報を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 梶村 健太
 */
public final class GenSttnListNewestAlarmInfo extends AbstractGenSttnListAlarmInfo {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GenSttnListNewestAlarmInfo.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * ビル情報の簡易RE有無です。
     */
    private boolean bkupREFlag = false;

    /**
     * 警報情報の発生計測値情報です。
     */
    private final List genMeasValInfoList = new ArrayList();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public GenSttnListNewestAlarmInfo() {
    }

    /**
     * <p>[概 要] ビル情報の簡易RE有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易RE有無
     */
    public boolean getBkupREFlag() {
        return this.bkupREFlag;
    }

    /**
     * <p>[概 要] ビル情報の簡易RE有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBkupREFlag 簡易RE有無
     */
    public void setBkupREFlag(boolean newBkupREFlag) {
        this.bkupREFlag = newBkupREFlag;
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
     * <p>[概 要] 最新設定値識別CD1を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新時間しきい値1設定値
     */
    public int getNewestSetteisbtCd1() {
        return NullValueConstants.INT_NULL;
    }

    /**
     * <p>[概 要] 最新時間しきい値1設定値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新時間しきい値1設定値
     */
    public int getNewestTm1Value() {
        return NullValueConstants.INT_NULL;
    }

    /**
     * <p>[概 要] 最新設定値識別CD2を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新時間しきい値1設定値
     */
    public int getNewestSetteisbtCd2() {
        return NullValueConstants.INT_NULL;
    }

    /**
     * <p>[概 要] 最新時間しきい値2設定値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新時間しきい値2設定値
     */
    public int getNewestTm2Value() {
        return NullValueConstants.INT_NULL;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        // 親クラスの項目をappend
        sb.append(super.toString());
        // 簡易RE有無
        sb.append(", bkupREFlag = ");
        sb.append(bkupREFlag);
        // 発生計測値情報
        sb.append(", genMeasValInfoList = {");
        sb.append(genMeasValInfoList);
        sb.append("}");
        // 最新時間しきい値1設定値
        sb.append("newestTm1Value = ");
        sb.append(this.getNewestTm1Value());
        // 最新時間しきい値2設定値
        sb.append("newestTm2Value = ");
        sb.append(this.getNewestTm2Value());

        return sb.toString();
    }
}

/*
 * $Log: GenSttnListNewestAlarmInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
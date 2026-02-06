package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.util.ArrayList;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] タイマ設定値のワークエリアを表現します。</p>
 * <p>[詳 細] マスク管理機能内において使用します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
final class TimerValWorkAreaBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TimerValWorkAreaBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 放電待ちタイマ値です。
     */
    private int houdenmatiTimerVal = NullValueConstants.INT_NULL;

    /**
     * 停電待ちタイマ値です。
     */
    private int tidenmatiTimerVal = NullValueConstants.INT_NULL;

    /**
     * 停電マスクタイマ値です。
     */
    private int tidenMskTimerVal = NullValueConstants.INT_NULL;

    /**
     * 復電マスクタイマ値です。
     */
    private int hudenMskTimerVal = NullValueConstants.INT_NULL;

    /**
     * タイマ設定値ワークグループのリストです。
     */
    private ArrayList timerValList = new ArrayList();


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TimerValWorkAreaBO() {
    }


    /**
     * <p>[概 要] 放電待ちタイマ値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 放電待ちタイマ値
     */
    public int getHoudenmatiTimerVal() {
        return houdenmatiTimerVal;
    }

    /**
     * <p>[概 要] 放電待ちタイマ値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHoudenmatiTimerVal 放電待ちタイマ値
     */
    public void setHoudenmatiTimerVal(int newHoudenmatiTimerVal) {
        houdenmatiTimerVal = newHoudenmatiTimerVal;
    }

    /**
     * <p>[概 要] 停電待ちタイマ値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電待ちタイマ値
     */
    public int getTidenmatiTimerVal() {
        return tidenmatiTimerVal;
    }

    /**
     * <p>[概 要] 停電待ちタイマ値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTidenmatiTimerVal 停電待ちタイマ値
     */
    public void setTidenmatiTimerVal(int newTidenmatiTimerVal) {
        tidenmatiTimerVal = newTidenmatiTimerVal;
    }

    /**
     * <p>[概 要] 停電マスクタイマ値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電マスクタイマ値
     */
    public int getTidenMskTimerVal() {
        return tidenMskTimerVal;
    }

    /**
     * <p>[概 要] 停電マスクタイマ値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTidenMskTimerVal 停電マスクタイマ値
     */
    public void setTidenMskTimerVal(int newTidenMskTimerVal) {
        tidenMskTimerVal = newTidenMskTimerVal;
    }

    /**
     * <p>[概 要] 復電マスクタイマ値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 復電マスクタイマ値
     */
    public int getHudenMskTimerVal() {
        return hudenMskTimerVal;
    }

    /**
     * <p>[概 要] 復電マスクタイマ値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHudenMskTimerVal 復電マスクタイマ値
     */
    public void setHudenMskTimerVal(int newHudenMskTimerVal) {
        hudenMskTimerVal = newHudenMskTimerVal;
    }

    /**
     * <p>[概 要] タイマ設定値ワークグループリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return タイマ設定値ワークグループリスト
     */
    public ArrayList getTimerValList() {
        return timerValList;
    }

    /**
     * <p>[概 要] タイマ設定値ワークグループリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTimerValList タイマ設定値ワークグループリスト
     */
    public void setTimerValList(ArrayList newTimerValList) {
        timerValList = newTimerValList;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("TimerValWorkAreaBO = { ");
        sb.append("houdenmatiTimerVal = ");
        sb.append(houdenmatiTimerVal);
        sb.append(", tidenmatiTimerVal = ");
        sb.append(tidenmatiTimerVal);
        sb.append(", tidenMskTimerVal = ");
        sb.append(tidenMskTimerVal);
        sb.append(", hudenMskTimerVal = ");
        sb.append(hudenMskTimerVal);
        sb.append(", ");
        if (timerValList.size() == 0) {
            sb.append("timerValList = null");
        }
        for (int i = 0; i < timerValList.size(); i++) {
            sb.append("timerValList[" + i + "]");
            sb.append(timerValList.get(i));
            if (!(i == timerValList.size() - 1)) {
                sb.append(", ");
            }
        }
        sb.append("}");

        return new String(sb);
    }

}

/*
 * $Log: TimerValWorkAreaBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

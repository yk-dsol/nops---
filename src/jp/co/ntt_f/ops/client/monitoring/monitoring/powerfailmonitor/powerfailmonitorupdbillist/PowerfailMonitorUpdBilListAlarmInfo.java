package jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailmonitor.powerfailmonitorupdbillist;

// CW22-0126SI 追加開始
import java.util.ArrayList;
import java.util.List;
// CW22-0126SI 追加終了

import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 停電監視更新ビル一覧機能で使用する警報情報を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/16 v2_2-18 新規</p>
 * <p>[履 歴] 2007/03/07 CW22-0126 SI 修正</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/16 原口 雅則 初版
 * @author 2007/03/07 浅野 智博 CW22-0126 SI バグ修正
 */
final class PowerfailMonitorUpdBilListAlarmInfo {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailMonitorUpdBilListAlarmInfo.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 監視装置ＩＤです。
     */
    private String sotiId = null;

    /**
     * 初回発生警報ＩＤです。
     */
    private long firstGenId = NullValueConstants.LONG_NULL;

    /**
     * 初回発生確認フラグです。
     */
    private int firstGenFlg = NullValueConstants.INT_NULL;

    /**
     * 初回復旧警報ＩＤです。
     */
    private long firstRestId = NullValueConstants.LONG_NULL;

    /**
     * 初回復旧確認フラグです。
     */
    private int firstRestFlg = NullValueConstants.INT_NULL;

    /**
     * 最新発生警報ＩＤです。
     */
    private long latestGenId = NullValueConstants.LONG_NULL;

    /**
     * 最新発生警報ＩＤです。
     */
    private int latestGenFlg = NullValueConstants.INT_NULL;

    /**
     * 最新復旧警報ＩＤです。
     */
    private long latestRestId = NullValueConstants.LONG_NULL;

    /**
     * 最新復旧警報ＩＤです。
     */
    private int latestRestFlg = NullValueConstants.INT_NULL;

    // CW22-0126SI 追加開始
    /**
     * 未確認停電警報情報のリストです。
     */
    private List unconfirmAlarmInfoList = new ArrayList();
    // CW22-0126SI 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    PowerfailMonitorUpdBilListAlarmInfo() {
    }

    /**
     * <p>[概 要] 監視装置ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ＩＤ
     */
    public String getSotiId() {
        return sotiId;
    }

    /**
     * <p>[概 要] 監視装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ＩＤ
     */
    public void setSotiId(String newSotiId) {
        sotiId = newSotiId;
    }

    /**
     * <p>[概 要] 初回発生警報ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初回発生警報ＩＤ
     */
    public long getFirstGenId() {
        return firstGenId;
    }

    /**
     * <p>[概 要] 初回発生警報ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFirstGenId 初回発生警報ＩＤ
     */
    public void setFirstGenId(long newFirstGenId) {
        firstGenId = newFirstGenId;
    }

    /**
     * <p>[概 要] 初回発生確認フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初回発生確認フラグ
     */
    public int getFirstGenFlg() {
        return firstGenFlg;
    }

    /**
     * <p>[概 要] 初回発生確認フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFirstGenFlg 初回発生確認フラグ
     */
    public void setFirstGenFlg(int newFirstGenFlg) {
        firstGenFlg = newFirstGenFlg;
    }

    /**
     * <p>[概 要] 初回復旧警報ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初回復旧警報ＩＤ
     */
    public long getFirstRestId() {
        return firstRestId;
    }

    /**
     * <p>[概 要] 初回復旧警報ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFirstRestId 初回復旧警報ＩＤ
     */
    public void setFirstRestId(long newFirstRestId) {
        firstRestId = newFirstRestId;
    }

    /**
     * <p>[概 要] 初回復旧確認フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初回復旧確認フラグ
     */
    public int getFirstRestFlg() {
        return firstRestFlg;
    }

    /**
     * <p>[概 要] 初回復旧確認フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFirstRestFlg 初回復旧確認フラグ
     */
    public void setFirstRestFlg(int newFirstRestFlg) {
        firstRestFlg = newFirstRestFlg;
    }

    /**
     * <p>[概 要] 最新発生警報ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新発生警報ＩＤ
     */
    public long getLatestGenId() {
        return latestGenId;
    }

    /**
     * <p>[概 要] 最新発生警報ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newLatestGenId 最新発生警報ＩＤ
     */
    public void setLatestGenId(long newLatestGenId) {
        latestGenId = newLatestGenId;
    }

    /**
     * <p>[概 要] 最新発生警報ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新発生警報ＩＤ
     */
    public int getLatestGenFlg() {
        return latestGenFlg;
    }

    /**
     * <p>[概 要] 最新発生警報ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newLatestGenFlg 最新発生警報ＩＤ
     */
    public void setLatestGenFlg(int newLatestGenFlg) {
        latestGenFlg = newLatestGenFlg;
    }

    /**
     * <p>[概 要] 最新復旧警報ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新復旧警報ＩＤ
     */
    public long getLatestRestId() {
        return latestRestId;
    }

    /**
     * <p>[概 要] 最新復旧警報ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newLatestRestId 最新復旧警報ＩＤ
     */
    public void setLatestRestId(long newLatestRestId) {
        latestRestId = newLatestRestId;
    }

    /**
     * <p>[概 要] 最新復旧警報ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新復旧警報ＩＤ
     */
    public int getLatestRestFlg() {
        return latestRestFlg;
    }

    /**
     * <p>[概 要] 最新復旧警報ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newLatestRestFlg 最新復旧警報ＩＤ
     */
    public void setLatestRestFlg(int newLatestRestFlg) {
        latestRestFlg = newLatestRestFlg;
    }

    /**
     * <p>[概 要] 未確認停電警報情報のリストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/03/07 CW22-0126 SI 対応により追加。</p>
     * @return 未確認停電警報情報のリスト
     */
    public List getUnconfirmAlarmInfoList() {
        return unconfirmAlarmInfoList;
    }

    /**
     * <p>[概 要] 未確認停電警報情報のリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[履 歴] 2007/03/07 CW22-0126 SI 対応により追加。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUnconfirmAlarmInfoList 未確認停電警報情報のリスト
     */
    public void setUnconfirmAlarmInfoList(List newUnconfirmAlarmInfoList) {
        unconfirmAlarmInfoList = newUnconfirmAlarmInfoList;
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

        // 監視装置ＩＤ
        sb.append("sotiId = ");
        sb.append(sotiId);
        // 初回発生警報ＩＤ
        sb.append(", firstGenId = ");
        sb.append(firstGenId);
        // 初回発生確認フラグ
        sb.append(", firstGenFlg = ");
        sb.append(firstGenFlg);
        // 初回復旧警報ＩＤ
        sb.append(", firstRestId = ");
        sb.append(firstRestId);
        // 初回復旧確認フラグ
        sb.append(", firstRestFlg = ");
        sb.append(firstRestFlg);
        // 最新発生警報ＩＤ
        sb.append(", latestGenId = ");
        sb.append(latestGenId);
        // 最新発生確認フラグ
        sb.append(", latestGenFlg = ");
        sb.append(latestGenFlg);
        // 最新復旧警報ＩＤ
        sb.append(", latestRestId = ");
        sb.append(latestRestId);
        // 最新復旧確認フラグ
        sb.append(", latestRestFlg = ");
        sb.append(latestRestFlg);

        // CW22-0126SI 追加開始
        // 未確認停電警報情報
        sb.append(", unconfirmAlarmInfoList = {");
        for (int i = 0; i < unconfirmAlarmInfoList.size(); i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = {");
            sb.append(unconfirmAlarmInfoList.get(i).toString());
            sb.append("}");
        }
        sb.append("}");
        // CW22-0126SI 追加終了

        return sb.toString();
    }
}

/*
 * $Log: PowerfailMonitorUpdBilListAlarmInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

package jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailmonitor.common;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 未確認停電警報情報です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/03/07 CW22-0126 SI 対応により追加。</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/03/07 浅野 智博 初版
 */
public final class PowerfailUnconfirmAlarmInfo {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailUnconfirmAlarmInfo.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 発生警報ＩＤです。
     */
    private long genId = NullValueConstants.LONG_NULL;

    /**
     * 確認済みフラグ(発生)です。
     */
    private int genConfirmedFlg = NullValueConstants.INT_NULL;

    /**
     * 復旧警報ＩＤです。
     */
    private long restId = NullValueConstants.LONG_NULL;

    /**
     * 確認済みフラグ(復旧)です。
     */
    private int restConfirmedFlg = NullValueConstants.INT_NULL;

    /**
     * 発生・復旧識別フラグです。
     */
    private int genRestDisting = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public PowerfailUnconfirmAlarmInfo() {
    }

    /**
     * <p>[概 要] 発生警報ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生警報ＩＤ
     */
    public long getGenId() {
        return genId;
    }

    /**
     * <p>[概 要] 発生警報ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenId 発生警報ＩＤ
     */
    public void setGenId(long newGenId) {
        genId = newGenId;
    }

    /**
     * <p>[概 要] 確認済みフラグ(発生)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 確認済みフラグ(発生)
     */
    public int getGenConfirmedFlg() {
        return genConfirmedFlg;
    }

    /**
     * <p>[概 要] 確認済みフラグ(発生)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenConfirmedFlg 確認済みフラグ(発生)
     */
    public void setGenConfirmedFlg(int newGenConfirmedFlg) {
        genConfirmedFlg = newGenConfirmedFlg;
    }

    /**
     * <p>[概 要] 復旧警報ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 復旧警報ＩＤ
     */
    public long getRestId() {
        return restId;
    }

    /**
     * <p>[概 要] 復旧警報ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRestId 復旧警報ＩＤ
     */
    public void setRestId(long newRestId) {
        restId = newRestId;
    }

    /**
     * <p>[概 要] 確認済みフラグ(復旧)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 確認済みフラグ(復旧)
     */
    public int getRestConfirmedFlg() {
        return restConfirmedFlg;
    }

    /**
     * <p>[概 要] 確認済みフラグ(復旧)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRestConfirmedFlg 確認済みフラグ(復旧)
     */
    public void setRestConfirmedFlg(int newRestConfirmedFlg) {
        restConfirmedFlg = newRestConfirmedFlg;
    }

    /**
     * <p>[概 要] 発生・復旧識別フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生・復旧識別フラグ
     */
    public int getGenRestDisting() {
        return genRestDisting;
    }

    /**
     * <p>[概 要] 発生・復旧識別フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenRestDisting 発生・復旧識別フラグ
     */
    public void setGenRestDisting(int newGenRestDisting) {
        genRestDisting = newGenRestDisting;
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

        // 発生警報ＩＤ
        sb.append("genId = ");
        sb.append(genId);
        // 確認済みフラグ(発生)
        sb.append(", genConfirmedFlg = ");
        sb.append(genConfirmedFlg);
        // 復旧警報ＩＤ
        sb.append(", restId = ");
        sb.append(restId);
        // 確認済みフラグ(復旧)
        sb.append(", restConfirmedFlg = ");
        sb.append(restConfirmedFlg);
        // 発生・復旧識別フラグ
        sb.append(", genRestDisting = ");
        sb.append(genRestDisting);

        return sb.toString();
    }
}

/*
 * $Log: PowerfailUnconfirmAlarmInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

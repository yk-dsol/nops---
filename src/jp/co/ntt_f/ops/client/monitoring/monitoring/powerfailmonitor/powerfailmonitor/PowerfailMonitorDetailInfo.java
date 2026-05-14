package jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailmonitor.powerfailmonitor;

import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 資産管理会社ＣＤに対する詳細情報表示用マップの共通化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2026/02/09 IV-V1-2-3 新規</p>
 * <p>Copyright(c) 2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * @author 2026/03/23 石井 大樹 IV-V1-2-3 初版
 */
public class PowerfailMonitorDetailInfo {

    /**
     * 時間計算エラーテキストです。
     */
    public static final String TEXT_CALC_ERR = "未設定";
    
    /**
     * 運転時間が0分以下のテキストです。
     */
    public static final String TEXT_OPE_ZERO = "0:00 H";
    
    /**
     * 分表示の文字列長です。
     */
    private static final int LEN_MINUTE_DISP = 2;
    
    /**
     * 監視設備資産管理会社名称です。
     */
    private String sSisnkaiNm = null;
    
    /**
     * 最短保持時間(-48V)です。
     */
    private int minHoldingTime48 = NullValueConstants.INT_NULL;
    
    /**
     * 最短保持時間(その他)です。
     */
    private int minHoldingTimeOth = NullValueConstants.INT_NULL;
    
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public PowerfailMonitorDetailInfo() {
    }
    
    /**
     * <p>[概 要] 監視設備資産管理会社名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視設備資産管理会社名称
     */
    public String getSSisnkaiNm() {
        return sSisnkaiNm;
    }
    
    /**
     * <p>[概 要] 監視設備資産管理会社名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSSisnkaiNm 監視設備資産管理会社名称
     */
    public void setSSisnkaiNm(String newSSisnkaiNm) {
        this.sSisnkaiNm = newSSisnkaiNm;
    }
    
    /**
     * <p>[概 要] 最短保持時間(-48V)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最短保持時間(-48V)
     */
    public int getMinHoldingTime48() {
        return this.minHoldingTime48;
    }

    /**
     * <p>[概 要] 最短保持時間(-48V)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param minHoldingTime48 最短保持時間(-48V)
     */
    public void setMinHoldingTime48(int minHoldingTime48) {
        this.minHoldingTime48 = minHoldingTime48;
    }
    
    /**
     * <p>[概 要] 最短保持時間(その他)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最短保持時間(その他)
     */
    public int getMinHoldingTimeOth() {
        return this.minHoldingTimeOth;
    }

    /**
     * <p>[概 要] 最短保持時間(その他)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param minHoldingTimeOth 最短保持時間(その他)
     */
    public void setMinHoldingTimeOth(int minHoldingTimeOth) {
        this.minHoldingTimeOth = minHoldingTimeOth;
    }
    
    /**
     * <p>[概 要] 取得した時間（分）を「hh:mm H」の型へ変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param untenImTm 運転可能残時間
     * @return hh:mm H型の運転可能残時間
     */
    public String chgHhMmTime (int untenImTm) {

        // 運転可能時間がnullの場合
        if (untenImTm == NullValueConstants.INT_NULL) {

            // 「未設定」テキストを返す
            return TEXT_CALC_ERR;
        // 運転可能時間が0分以下の場合
        } else if (untenImTm <= 0) {

            // 「0:00 H」テキストを返す
            return TEXT_OPE_ZERO;
        }
        try {

            // 分を時間で割る
            int intHour = untenImTm / 60;
            int intMinute = untenImTm % 60;

            // 「hh:mm H」の型を初期化
            StringBuffer hhmmH = new StringBuffer();
            // 文字変換
            hhmmH.append(intHour);
            hhmmH.append(":");
            hhmmH.append(StringUtil.leftPadding(String.valueOf(intMinute), "0", LEN_MINUTE_DISP));
            hhmmH.append(" H");

            return hhmmH.toString();
        } catch (Exception e) {

            // 「未設定」テキストを返す
            return TEXT_CALC_ERR;
        }
    }
    
    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        // 監視設備資産管理会社名称
        sb.append("sSisnkaiNm = ");
        sb.append(sSisnkaiNm);
        // 最短保持時間(-48V)
        sb.append(", minHoldingTime48 = ");
        sb.append(minHoldingTime48);
        // 最短保持時間(その他)
        sb.append(", minHoldingTimeOth = ");
        sb.append(minHoldingTimeOth);

        return sb.toString();
    }
}

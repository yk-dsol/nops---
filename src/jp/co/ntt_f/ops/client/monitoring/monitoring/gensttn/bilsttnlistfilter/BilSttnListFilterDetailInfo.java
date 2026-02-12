package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttnlistfilter;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 資産管理会社ＣＤに対する詳細情報表示用マップの共通化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE21</p>
 * <p>Copyright(c) 2026 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 金 スヒョン
 */
public class BilSttnListFilterDetailInfo {
    
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";
    
    /**
     * 最新監視設備資産管理会社名称です。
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
     * <p>[概 要] 監視設備資産管理会社名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新監視設備資産管理会社名称
     */
    public String getSSisnkaiNm() {
        return sSisnkaiNm;
    }
    
    /**
     * <p>[概 要] 監視設備資産管理会社名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSSisnkaiNm 最新監視設備資産管理会社名称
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
    
    public BilSttnListFilterDetailInfo(String sSisnkaiNm, int minHoldingTime48, int minHoldingTimeOth) {
        this.sSisnkaiNm = sSisnkaiNm;
        this.minHoldingTime48 = minHoldingTime48;
        this.minHoldingTimeOth = minHoldingTimeOth;
    }
    
}

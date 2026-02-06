package jp.co.ntt_f.ops.message.cs.common;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 設備情報抽象クラスです。</p>
 * <p>[詳 細] 各設備情報クラスの親クラスとなります。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大藪 有理
 * @see IEquipInfoBO
 */
public abstract class AbstractEquipInfoBO implements IEquipInfoBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractEquipInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 装置IDです。
     */
    protected String sotiId;

    /**
     * 資産管理会社CDです。
     */
    protected int sSisnkaiCd = NullValueConstants.INT_NULL;

    /**
     * 新設中試験モードフラグです。
     */
    protected int sinsetuFlg = NullValueConstants.INT_NULL;

    /**
     * 業拡用組織フラグです。
     */
    protected int gykFlg = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] 監視装置IDを取得します。</p>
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
     * <p>[概 要] 資産管理会社CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社CD
     */
    public int getSSisnkaiCd() {
        return sSisnkaiCd;
    }

    /**
     * <p>[概 要] 資産管理会社CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSSisnkaiCd 資産管理会社CD
     */
    public void setSSisnkaiCd(int newSSisnkaiCd) {
        sSisnkaiCd = newSSisnkaiCd;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新設中試験モードフラグ
     */
    public int getSinsetuFlg() {
        return sinsetuFlg;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSinsetuFlg 新設中試験モードフラグ
     */
    public void setSinsetuFlg(int newSinsetuFlg) {
        sinsetuFlg = newSinsetuFlg;
    }

    /**
     * <p>[概 要] 業拡用組織フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 業拡用組織フラグ
     */
    public int getGykFlg() {
        return gykFlg;
    }

    /**
     * <p>[概 要] 業拡用組織フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGykFlg 業拡用組織フラグ
     */
    public void setGykFlg(int newGykFlg) {
        gykFlg = newGykFlg;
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
        sb.append(", sSisnkaiCd = ");
        sb.append(sSisnkaiCd);
        sb.append(", sinsetuFlg = ");
        sb.append(sinsetuFlg);
        sb.append(", gykFlg = ");
        sb.append(gykFlg);

        return sb.toString();

    }

}

/*
 * $Log: AbstractEquipInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
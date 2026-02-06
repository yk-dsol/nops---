package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipchgnotice.equipchgnotice;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] センタ接続装置追加依頼電文クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 長野 初美
 */
final class CenterConnectEquipAddBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CenterConnectEquipAddBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * BusinessComponentContextに設定する時のキー名です。
     */
    public static final String PARAM_KEY = "CENTERCONNECTEQUIPADDBO_PARAM_KEY";

    /**
     * 「追加」を表す更新フラグです。
     */
    public static final int UPDFLG_ADD = 1;

    /**
     * 「更新」を表す更新フラグです。
     */
    public static final int UPDFLG_UPD = 2;

    /**
     * 「削除」を表す更新フラグです。
     */
    public static final int UPDFLG_DEL = 9;

    /**
     * 履歴 ID です。
     */
    private long rirekilId = NullValueConstants.LONG_NULL;

    /**
     * 設備 I/F 種別です。
     */
    private int sotiIfCd = NullValueConstants.INT_NULL;

    /**
     * 更新フラグです。
     */
    private int updateFlg = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CenterConnectEquipAddBO() {
    }

    /**
     * <p>[概 要] 履歴 ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 履歴 ID
     */
    public long getRirekilId() {
        return rirekilId;
    }

    /**
     * <p>[概 要] 履歴 ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRirekilId 履歴 ID
     */
    public void setRirekilId(long newRirekilId) {
        rirekilId = newRirekilId;
    }

    /**
     * <p>[概 要] 設備 I/F 種別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備 I/F 種別
     */
    public int getSotiIfCd() {
        return sotiIfCd;
    }

    /**
     * <p>[概 要] 設備 I/F 種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiIfCd 設備 I/F 種別
     */
    public void setSotiIfCd(int newSotiIfCd) {
        sotiIfCd = newSotiIfCd;
    }

    /**
     * <p>[概 要] 更新フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 更新フラグ
     */
    public int getUpdateFlg() {
        return updateFlg;
    }

    /**
     * <p>[概 要] 更新フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUpdateFlg 更新フラグ
     */
    public void setUpdateFlg(int newUpdateFlg) {
        updateFlg = newUpdateFlg;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("rirekilId = ");
        sb.append(rirekilId);
        sb.append(", sotiIfCd = ");
        sb.append(sotiIfCd);
        sb.append(", updateFlg = ");
        sb.append(updateFlg);

        return sb.toString();

    }
}

/*
 * $Log: CenterConnectEquipAddBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

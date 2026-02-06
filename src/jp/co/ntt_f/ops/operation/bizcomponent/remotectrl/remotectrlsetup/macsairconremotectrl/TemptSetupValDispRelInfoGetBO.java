package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 温度設定値表示関係情報の取得格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 */
public final class TemptSetupValDispRelInfoGetBO
        implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TemptSetupValDispRelInfoGetBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    //--------------------------------------------------------------------------
    /**
     * 吸･吹フラグです。
     */
    private int suHuFlg = NullValueConstants.INT_NULL;

    /**
     * 下限値です。
     */
    private String lowlim;

    /**
     * 上限値です。
     */
    private String higlim;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TemptSetupValDispRelInfoGetBO() {
        super();
    }

    /**
     * <p>[概 要] 監視装置IDを返します。</p>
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
     * <p>[概 要] 吸･吹フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 吸･吹フラグ
     */
    public int getSuHuFlg() {
        return suHuFlg;
    }

    /**
     * <p>[概 要] 吸･吹フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSuHuFlg 吸･吹フラグ
     */
    public void setSuHuFlg(int newSuHuFlg) {
        suHuFlg = newSuHuFlg;
    }

    /**
     * <p>[概 要] 下限値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 下限値
     */
    public String getLowlim() {
        return lowlim;
    }

    /**
     * <p>[概 要] 下限値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newLowlim 下限値
     */
    public void setLowlim(String newLowlim) {
        lowlim = newLowlim;
    }

    /**
     * <p>[概 要] 上限値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 上限値
     */
    public String getHiglim() {
        return higlim;
    }

    /**
     * <p>[概 要] 上限値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHiglim 上限値
     */
    public void setHiglim(String newHiglim) {
        higlim = newHiglim;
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
        sb.append(", suHuFlg = ");
        sb.append(suHuFlg);
        sb.append(", lowlim = ");
        sb.append(lowlim);
        sb.append(", higlim = ");
        sb.append(higlim);

        return sb.toString();

    }
}
/*
 * $Log: TemptSetupValDispRelInfoGetBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

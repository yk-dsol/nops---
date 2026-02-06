package jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 変更要求温度設定値情報クラスです。</p>
 * <p>[詳 細] 変更要求温度設定値情報の繰り返し部です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public class ChgReqTemptSetupValInfoGroup implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ChgReqTemptSetupValInfoGroup.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 温度設定値変更フラグ(不要(0))です。
     */
    public static final int ONDOSETFLG_OFF = 0;

    /**
     * 温度設定値変更フラグ(要(1))です。
     */
    public static final int ONDOSETFLG_ON = 1;

    /**
     * 運転モードCDです。
     */
    private int untnCd = NullValueConstants.INT_NULL;

    /**
     * ゾーン番号です。
     */
    private String zoneNo;

    /**
     * ユニット番号です。
     */
    private String unitNo;

    /**
     * 吸込温度設定値です。
     */
    private String ondoSetS;

    /**
     * 吹出温度設定値です。
     */
    private String ondoSetH;

    /**
     * 温度設定値変更フラグです。
     */
    private int ondoSetChgFlg = NullValueConstants.INT_NULL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ChgReqTemptSetupValInfoGroup() {

        super();
    }


    /**
     * <p>[概 要] 運転モードCDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転モードCD
     */
    public int getUntnCd() {

        return untnCd;
    }


    /**
     * <p>[概 要] 運転モードCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUntnCd 運転モードCD
     */
    public void setUntnCd(int newUntnCd) {

        untnCd = newUntnCd;
    }


    /**
     * <p>[概 要] ゾーン番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ゾーン番号
     */
    public String getZoneNo() {

        return zoneNo;
    }


    /**
     * <p>[概 要] ゾーン番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newZoneNo ゾーン番号
     */
    public void setZoneNo(String newZoneNo) {

        zoneNo = newZoneNo;
    }


    /**
     * <p>[概 要] ユニット番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユニット番号
     */
    public String getUnitNo() {

        return unitNo;
    }


    /**
     * <p>[概 要] ユニット番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUnitNo ユニット番号
     */
    public void setUnitNo(String newUnitNo) {

        unitNo = newUnitNo;
    }


    /**
     * <p>[概 要] 吸込温度設定値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 吸込温度設定値
     */
    public String getOndoSetS() {

        return ondoSetS;
    }


    /**
     * <p>[概 要] 吸込温度設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOndoSetS 吸込温度設定値
     */
    public void setOndoSetS(String newOndoSetS) {

        ondoSetS = newOndoSetS;
    }


    /**
     * <p>[概 要] 吹出温度設定値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 吹出温度設定値
     */
    public String getOndoSetH() {

        return ondoSetH;
    }


    /**
     * <p>[概 要] 吹出温度設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOndoSetH 吹出温度設定値
     */
    public void setOndoSetH(String newOndoSetH) {

        ondoSetH = newOndoSetH;
    }


    /**
     * <p>[概 要] 温度設定値変更フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 温度設定値変更フラグ
     */
    public int getOndoSetChgFlg() {

        return ondoSetChgFlg;
    }


    /**
     * <p>[概 要] 温度設定値変更フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOndoSetChgFlg 温度設定値変更フラグ
     */
    public void setOndoSetChgFlg(int newOndoSetChgFlg) {

        ondoSetChgFlg = newOndoSetChgFlg;
    }


    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param index 配列添字
     * @return 文字列
     */
    public String toString(int index) {

        StringBuffer sb = new StringBuffer();

        sb.append("untnCd[" + index + "] = ");
        sb.append(untnCd);
        sb.append("zoneNo[" + index + "] = ");
        sb.append(zoneNo);
        sb.append("unitNo[" + index + "] = ");
        sb.append(unitNo);
        sb.append("ondoSetS[" + index + "] = ");
        sb.append(ondoSetS);
        sb.append("ondoSetH[" + index + "] = ");
        sb.append(ondoSetH);
        sb.append("ondoSetChgFlg[" + index + "] = ");
        sb.append(ondoSetChgFlg);

        return sb.toString();

    }
}
/*
 * $Log: ChgReqTemptSetupValInfoGroup.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

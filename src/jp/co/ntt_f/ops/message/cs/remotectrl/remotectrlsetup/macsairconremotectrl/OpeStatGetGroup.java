package jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 運転状態情報クラスです。</p>
 * <p>[詳 細] 運転状態情報の繰り返し部です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 */
public class OpeStatGetGroup implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatGetGroup.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * L型装置識別フラグ(無)です。
     */
    public static final int LTYPESOTIFLG_OFF = 0;

    /**
     * L型装置識別フラグ(有)です。
     */
    public static final int LTYPESOTIFLG_ON = 1;

    /**
     * ユニットです。
     */
    private String unit;

    /**
     * ゾーン番号です。
     */
    private String zoneNo;

    /**
     * ユニット番号です。
     */
    private String unitNo;

    /**
     * 運転状態です。
     */
    private String untenJyotai;

    /**
     * 運転状態項目CDです。
     */
    private String untenJyotaiKomokuCd;

    /**
     * L型装置識別フラグです。
     */
    private int lTypeSotiFlg = NullValueConstants.INT_NULL;

    /**
     * 運転状態メッセージIDです。
     */
    private String opeMessageId = null;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OpeStatGetGroup() {

        super();
    }


    /**
     * <p>[概 要] ユニットを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユニット
     */
    public String getUnit() {

        return unit;
    }


    /**
     * <p>[概 要] ユニットを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUnit ユニット
     */
    public void setUnit(String newUnit) {

        unit = newUnit;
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
     * <p>[概 要] 運転状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態
     */
    public String getUntenJyotai() {

        return untenJyotai;
    }


    /**
     * <p>[概 要] 運転状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUntenJyotai 運転状態
     */
    public void setUntenJyotai(String newUntenJyotai) {

        untenJyotai = newUntenJyotai;
    }


    /**
     * <p>[概 要] 運転状態項目CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態項目CD
     */
    public String getUntenJyotaiKomokuCd() {

        return untenJyotaiKomokuCd;
    }


    /**
     * <p>[概 要] 運転状態項目CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUntenJyotaiKomokuCd 運転状態項目CD
     */
    public void setUntenJyotaiKomokuCd(String newUntenJyotaiKomokuCd) {

        untenJyotaiKomokuCd = newUntenJyotaiKomokuCd;
    }


    /**
     * <p>[概 要] L型装置識別フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return L型装置識別フラグ
     */
    public int getLTypeSotiFlg() {

        return lTypeSotiFlg;
    }


    /**
     * <p>[概 要] L型装置識別フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTypeSotiFlg L型装置識別フラグ
     */
    public void setLTypeSotiFlg(int newTypeSotiFlg) {

        lTypeSotiFlg = newTypeSotiFlg;
    }


    /**
     * <p>[概 要] 運転状態メッセージIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpeMessageId 運転状態メッセージID
     */
    public void setOpeMessageId(String newOpeMessageId) {

        opeMessageId = newOpeMessageId;
    }


    /**
     * <p>[概 要] 運転状態メッセージIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態メッセージID
     */
    public String getOpeMessageId() {

        return opeMessageId;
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

        sb.append("unit[" + index + "] = ");
        sb.append(unit);
        sb.append(", zoneNo[" + index + "] = ");
        sb.append(zoneNo);
        sb.append(", unitNo[" + index + "] = ");
        sb.append(unitNo);
        sb.append(", untenJyotai[" + index + "] = ");
        sb.append(untenJyotai);
        sb.append("untenJyotaiKomokuCd[" + index + "] = ");
        sb.append(untenJyotaiKomokuCd);
        sb.append(", lTypeSotiFlg[" + index + "] = ");
        sb.append(lTypeSotiFlg);
        sb.append(", opeMessageId[" + index + "] = ");
        sb.append(opeMessageId);

        return sb.toString();

    }
}
/*
 * $Log: OpeStatGetGroup.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

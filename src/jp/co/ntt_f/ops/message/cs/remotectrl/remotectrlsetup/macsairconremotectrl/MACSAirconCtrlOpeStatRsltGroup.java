package jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] ＭＡＣＳ空調制御結果情報クラスです。</p>
 * <p>[詳 細] ＭＡＣＳ空調制御結果情報の繰り返し部です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>[履 歴] 2006/09/14 CWK2-0174 PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 * @author 2006/09/14 瀧宮 善正 CWK2-0174 PT2 故障対応
 */
public class MACSAirconCtrlOpeStatRsltGroup implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MACSAirconCtrlOpeStatRsltGroup.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ゾーン番号です。
     */
    private String zoneNo;

    /**
     * ユニット番号です。
     */
    private String unitNo;

    /**
     * 結果です。
     */
    private String kekka;

    // CWK2-0174PT2 削除開始
//    /**
//     * MACS空調制御エラー内容です。
//     */
//    private String macsSeigyoErrorNaiyo;
    // CWK2-0174PT2 削除終了

    // CWK2-0174PT2 追加開始
    /**
     * 制御要求状態有無フラグです。
     */
    private boolean ctlrReqStatFlg = false;
    // CWK2-0174PT2 追加終了


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MACSAirconCtrlOpeStatRsltGroup() {

        super();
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
     * <p>[概 要] 結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 結果
     */
    public String getKekka() {

        return kekka;
    }


    /**
     * <p>[概 要] 結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKekka 結果
     */
    public void setKekka(String newKekka) {

        kekka = newKekka;
    }


    /**
     * <p>[概 要] 制御要求状態フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0174PT2対応により追加。</p>
     * @return ctlrReqStatFlg 制御要求状態フラグ
     */
    public boolean getCtrlReqStatFlg() {
        return ctlrReqStatFlg;
    }


    /**
     * <p>[概 要] 制御要求状態フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0174PT2対応により追加。</p>
     * @param newCtlrReqStatFlg 制御要求状態フラグ
     */
    public void setCtrlReqStatFlg(boolean newCtlrReqStatFlg) {
        ctlrReqStatFlg = newCtlrReqStatFlg;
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

        sb.append("zoneNo[" + index + "] = ");
        sb.append(zoneNo);
        sb.append(", unitNo[" + index + "] = ");
        sb.append(unitNo);
        sb.append(", kekka[" + index + "] = ");
        sb.append(kekka);
        // CWK2-0174PT2 追加開始
        sb.append(", ctlrReqStatFlg[" + index + "] = ");
        sb.append(ctlrReqStatFlg);
        // CWK2-0174PT2 追加終了

        return sb.toString();

    }
}
/*
 * $Log: MACSAirconCtrlOpeStatRsltGroup.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

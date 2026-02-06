package jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 装置情報です。</p>
 * <p>[詳 細] 設定されている装置情報区分の装置情報を表します。
 * <ul>
 * <li>センタ接続装置 EQUIP_INFO_DIV_CENTER_CONNECT<li>
 * <li>情報転送装置 EQUIP_INFO_DIV_TRANS<li>
 * <li>情報転送ユニット EQUIP_INFO_DIV_TRANS_UNIT<li>
 * <li>監視装置 EQUIP_INFO_DIV_MONITOR<li>
 * <li>簡易ＲＥ EQUIP_INFO_DIV_BKUP_RE<li>
 * </ul></p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public class EquipInfoBO implements IEquipInfo, IBilInfo, IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 装置IDです。
     * <p>装置 ID は、ＤＢアクセスより下記の項目が設定されます。
     * <ul>
     * <li>エンティティ「センタ接続装置」カラム「センタ接続装置ＩＤ」<li>
     * <li>エンティティ「情報転送装置」カラム「情報転送装置ＩＤ」<li>
     * <li>エンティティ「情報転送装置ユニット」カラム「情報転送装置ユニットＩＤ」<li>
     * <li>エンティティ「監視装置」カラム「監視装置ＩＤ」<li>
     * <li>エンティティ「簡易ＲＥ」カラム「簡易ＲＥＩＤ」<li>
     * </ul>
     * </p>
     */
    private String divId;

    /**
     * 装置名称(共有)です。
     * <p>装置名称(共有)は、ＤＢアクセスより下記の項目が設定されます。
     * <ul>
     * <li>エンティティ「センタ接続装置」カラム「センタ接続装置名称（共有）」<li>
     * <li>エンティティ「情報転送装置」カラム「情報転送装置名称（共有）」<li>
     * <li>エンティティ「情報転送装置ユニット」カラム「情報転送装置ユニット名称（共有）」<li>
     * <li>エンティティ「監視装置」カラム「監視装置名称（共有）」<li>
     * <li>エンティティ「簡易ＲＥ」カラム「簡易ＲＥ名称（共有）」<li>
     * </ul>
     * </p>
     */
    private String divNm1;

    /**
     * 装置名称(個別)です。
     * <p>[詳 細] 装置名称(個別)は、ＤＢアクセスより下記の項目が設定されます。
     * <ul>
     * <li>エンティティ「センタ接続装置」カラム「センタ接続装置名称（個別）」<li>
     * <li>エンティティ「情報転送装置」カラム「情報転送装置名称（個別）」<li>
     * <li>エンティティ「情報転送装置ユニット」カラム「情報転送装置ユニット名称（個別）」<li>
     * <li>エンティティ「監視装置」カラム「監視装置名称（個別）」<li>
     * <li>エンティティ「簡易ＲＥ」カラム「簡易ＲＥ名称（個別）」<li>
     * </ul>
     * </p>
     */
    private String divNm2;

    /**
     * ビル区分です。
     */
    private int billDiv = NullValueConstants.INT_NULL;

    /**
     * ビルIDです。
     */
    private String billId;

    /**
     * ビル名称です。
     */
    private String billNm;

    /**
     * ビル読み仮名です。
     */
    private String billKnm;

    /**
     * ビルランクCDです。
     */
    private int blrankCd = NullValueConstants.INT_NULL;

    /**
     * ブロック支店CDです。
     */
    private int sitenCd = NullValueConstants.INT_NULL;

    /**
     * 県域支店CDです。
     */
    private int eigyoCd = NullValueConstants.INT_NULL;

    /**
     * サービスセンタCDです。
     */
    private int scCd = NullValueConstants.INT_NULL;

    /**
     * 設置フロアCDです。
     */
    private int floorCd = NullValueConstants.INT_NULL;

    /**
     * 設置フロア名称です。
     */
    private String floorNm;

    /**
     * 機器品名CDです。
     */
    private long kikiCd = NullValueConstants.LONG_NULL;

    /**
     * 号器です。
     */
    private int goki = NullValueConstants.INT_NULL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EquipInfoBO() {

    }


    /**
     * <p>[概 要] ビル区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル区分
     */
    public int getBillDiv() {

        return billDiv;
    }


    /**
     * <p>[概 要] ビル区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillDiv ビル区分
     */
    public void setBillDiv(int newBillDiv) {

        billDiv = newBillDiv;
    }


    /**
     * <p>[概 要] ビルIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルID
     */
    public String getBillId() {

        return billId;
    }


    /**
     * <p>[概 要] ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルID
     */
    public void setBillId(String newBillId) {

        billId = newBillId;
    }


    /**
     * <p>[概 要] ビル名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル名称
     */
    public String getBillNm() {

        return billNm;
    }


    /**
     * <p>[概 要] ビル名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillNm ビル名称
     */
    public void setBillNm(String newBillNm) {

        billNm = newBillNm;
    }


    /**
     * <p>[概 要] ビル読み仮名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル読み仮名
     */
    public String getBillKnm() {

        return billKnm;
    }


    /**
     * <p>[概 要] ビル読み仮名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillKnm ビル読み仮名
     */
    public void setBillKnm(String newBillKnm) {

        billKnm = newBillKnm;
    }


    /**
     * <p>[概 要] ビルランクCDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランクCD
     */
    public int getBlrankCd() {

        return blrankCd;
    }


    /**
     * <p>[概 要] ビルランクCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBlrankCd ビルランクCD
     */
    public void setBlrankCd(int newBlrankCd) {

        blrankCd = newBlrankCd;
    }


    /**
     * <p>[概 要] ブロック支店CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店CD
     */
    public int getSitenCd() {

        return sitenCd;
    }


    /**
     * <p>[概 要] ブロック支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenCd ブロック支店CD
     */
    public void setSitenCd(int newSitenCd) {

        sitenCd = newSitenCd;
    }


    /**
     * <p>[概 要] 県域支店CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店CD
     */
    public int getEigyoCd() {

        return eigyoCd;
    }


    /**
     * <p>[概 要] 県域支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoCd 県域支店CD
     */
    public void setEigyoCd(int newEigyoCd) {

        eigyoCd = newEigyoCd;
    }


    /**
     * <p>[概 要] サービスセンタCDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタCD
     */
    public int getScCd() {

        return scCd;
    }


    /**
     * <p>[概 要] サービスセンタCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScCd サービスセンタCD
     */
    public void setScCd(int newScCd) {

        scCd = newScCd;
    }


    /**
     * <p>[概 要] 装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置ID
     */
    public String getDivId() {

        return divId;
    }


    /**
     * <p>[概 要] 装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDivId 装置ID
     */
    public void setDivId(String newDivId) {

        divId = newDivId;
    }


    /**
     * <p>[概 要] 設置フロアCDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロアCD
     */
    public int getFloorCd() {

        return floorCd;
    }


    /**
     * <p>[概 要] 設置フロアCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorCd 設置フロアCD
     */
    public void setFloorCd(int newFloorCd) {

        floorCd = newFloorCd;
    }


    /**
     * <p>[概 要] 設置フロア名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロア名称
     */
    public String getFloorNm() {

        return floorNm;
    }


    /**
     * <p>[概 要] 設置フロア名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorNm 設置フロア名称
     */
    public void setFloorNm(String newFloorNm) {

        floorNm = newFloorNm;
    }


    /**
     * <p>[概 要] 機器品名CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機器品名CD
     */
    public long getKikiCd() {

        return kikiCd;
    }


    /**
     * <p>[概 要] 機器品名CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKikiCd 機器品名CD
     */
    public void setKikiCd(long newKikiCd) {

        kikiCd = newKikiCd;
    }


    /**
     * <p>[概 要] 装置名称(共有)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置名称(共有)
     */
    public String getDivNm1() {

        return divNm1;
    }


    /**
     * <p>[概 要] 装置名称(共有)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDivNm1 装置名称(共有)
     */
    public void setDivNm1(String newDivNm1) {

        divNm1 = newDivNm1;
    }


    /**
     * <p>[概 要] 装置名称(個別)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置名称(個別)
     */
    public String getDivNm2() {

        return divNm2;
    }


    /**
     * <p>[概 要] 装置名称(個別)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDivNm2 装置名称(個別)
     */
    public void setDivNm2(String newDivNm2) {

        divNm2 = newDivNm2;
    }


    /**
     * <p>[概 要] 号器を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 号器
     */
    public int getGoki() {

        return goki;
    }


    /**
     * <p>[概 要] 号器を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGoki 号器
     */
    public void setGoki(int newGoki) {

        goki = newGoki;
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

        sb.append("billDiv = ");
        sb.append(billDiv);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", billNm = ");
        sb.append(billNm);
        sb.append(", billKnm = ");
        sb.append(billKnm);
        sb.append(", blrankCd = ");
        sb.append(blrankCd);
        sb.append(", sitenCd = ");
        sb.append(sitenCd);
        sb.append(", eigyoCd = ");
        sb.append(eigyoCd);
        sb.append(", scCd = ");
        sb.append(scCd);
        sb.append(", divId = ");
        sb.append(divId);
        sb.append(", floorCd = ");
        sb.append(floorCd);
        sb.append(", floorNm = ");
        sb.append(floorNm);
        sb.append(", kikiCd = ");
        sb.append(kikiCd);
        sb.append(", divNm1 = ");
        sb.append(divNm1);
        sb.append(", divNm2 = ");
        sb.append(divNm2);
        sb.append(", goki = ");
        sb.append(goki);

        return sb.toString();

    }
}

/*
 * $Log: EquipInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
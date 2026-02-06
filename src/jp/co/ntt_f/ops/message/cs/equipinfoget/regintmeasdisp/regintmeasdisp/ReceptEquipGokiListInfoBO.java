package jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 収容装置・号器リスト情報です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/2/24 伊藤正顕 CWK2-0089 SI3対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2006/2/24 伊藤正顕 CWK2-0089 SI3 JTEST改善
 */
public class ReceptEquipGokiListInfoBO implements IBilInfo, IBusinessObject, Comparable {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ReceptEquipGokiListInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 「全収容単位」を表す収容種別です。
     */
    public static final int RECEPT_KIND_ALL = 0;

    /**
     * 「センタ接続装置(全て)」を表す収容種別です。
     */
    public static final int RECEPT_KIND_CENTER_ALL = 11;

    /**
     * 「センタ接続装置直収」を表す収容種別です。
     */
    public static final int RECEPT_KIND_CENTER_CHOKU = 12;

    /**
     * 「情報転送装置(RE)」を表す収容種別です。
     */
    public static final int RECEPT_KIND_INFO_RE = 20;

    /**
     * 「情報転送装置(仮想RE)」を表す収容種別です。
     */
    public static final int RECEPT_KIND_INFO_VIRTUAL_RE = 30;

    /**
     * 「全SNMP設備」を表す収容種別です。
     */
    public static final int RECEPT_KIND_SNMP = 40;

    /**
     * 「簡易RE」を表す収容種別です。
     */
    public static final int RECEPT_KIND_SIMPLE_RE = 50;

    /**
     * 「B系収容なし」を表す収容種別です。
     */
    public static final int RECEPT_KIND_NO_BSERIES = 60;

    /**
     * 「他ビル(区切り)」を表す収容種別です。
     */
    public static final int RECEPT_KIND_OTHER_BILL = 10;

    /**
     * 収容種別です。
     */
    private int receptKind = NullValueConstants.INT_NULL;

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
     * ビル読み仮名称です。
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
     * 装置IDです。
     */
    private String divId;

    /**
     * 収容装置・号器です。
     */
    private String receptEquipGoki;

    /**
     * 設置フロアCDです。
     */
    private int floorCd = NullValueConstants.INT_NULL;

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
    public ReceptEquipGokiListInfoBO() {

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
     * <p>[概 要] 収容装置・号器を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 収容装置・号器
     */
    public String getReceptEquipGoki() {

        return receptEquipGoki;
    }


    /**
     * <p>[概 要] 収容装置・号器を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReceptEquipGoki 収容装置・号器
     */
    public void setReceptEquipGoki(String newReceptEquipGoki) {

        receptEquipGoki = newReceptEquipGoki;
    }


    /**
     * <p>[概 要] 収容種別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 収容種別
     */
    public int getReceptKind() {

        return receptKind;
    }


    /**
     * <p>[概 要] 収容種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReceptKind 収容種別
     */
    public void setReceptKind(int newReceptKind) {

        receptKind = newReceptKind;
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
     * <p>[概 要] ビル読み仮名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル読み仮名称
     */
    public String getBillKnm() {

        return billKnm;
    }


    /**
     * <p>[概 要] ビル読み仮名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillKnm ビル読み仮名称
     */
    public void setBillKnm(String newBillKnm) {

        billKnm = newBillKnm;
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
     * <p>[概 要] このオブジェクトと指定されたオブジェクトの順序を比較します。</p>
     * <p>[詳 細] オブジェクトの内容により、比較順が下記のように異なります。</p>
     * <li>M系の場合
     * <ol>
     * <li>設定元装置情報がセンタ接続装置情報の場合 － 設置フロアCD > 機器品名CD > 号器 > 装置ID > 収容種別</li>
     * <li>1.以外でビル区分が自ビルの場合 － 収容種別 > 設置フロアCD > 機器品名CD > 号器</li>
     * <li>1.以外でビル区分が他ビルの場合 － ビル読み仮名 > 収容種別 > 設置フロアCD > 機器品名CD > 号器</li>
     * </ol>
     * </li>
     * <li>B系の場合
     * <ol>
     * <li>自ビルの場合 － 設置フロアCD > 機器品名CD > 号器</li>
     * <li>他ビルの場合 － ビル読み仮名 > 収容種別 > 設置フロアCD > 機器品名CD > 号器</li>
     * </ol>
     * </li>
     * <p>[備 考] 比較するオブジェクト同士の比較順は一致している必要があります。</p>
     * @param o 比較対象のオブジェクト
     * @return このオブジェクトが指定されたオブジェクトより小さい場合は負の整数、
     *          等しい場合はゼロ、大きい場合は正の整数
     */
    public int compareTo(Object o) {

        ReceptEquipGokiListInfoBO equipGoki = (ReceptEquipGokiListInfoBO)o;

        // 収容種別を判定
        if (receptKind == ReceptEquipGokiListInfoBO.RECEPT_KIND_CENTER_ALL
         || receptKind == ReceptEquipGokiListInfoBO.RECEPT_KIND_CENTER_CHOKU) {
            // 設定元装置情報がセンタ接続装置情報の場合
            // 設置フロアCDを比較
            int ret = new Integer(floorCd).compareTo(new Integer(equipGoki.getFloorCd()));
            if (ret != 0) {
                // 等しくない場合
                return ret;
            }
            // 機器品名CDを比較
            ret = new Long(kikiCd).compareTo(new Long(equipGoki.getKikiCd()));
            if (ret != 0) {
                // 等しくない場合
                return ret;
            }
            // 号器を比較
            ret = new Integer(goki).compareTo(new Integer(equipGoki.getGoki()));
            if (ret != 0) {
                // 等しくない場合
                return ret;
            }
            // 装置IDを比較
            ret = divId.compareTo(equipGoki.getDivId());
            if (ret != 0) {
                // 等しくない場合
                return ret;
            }
            // 収容種別を比較
            ret = new Integer(receptKind).compareTo(new Integer(equipGoki.getReceptKind()));
            if (ret != 0) {
                // 等しくない場合
                return ret;
            }

        } else {
            // ビル区分を取得
            if (billDiv == IBilInfo.BILL_DIV_THIS) {
                // 自ビルの場合
                // 収容種別を比較
                int ret = new Integer(receptKind).compareTo(new Integer(equipGoki.getReceptKind()));
                if (ret != 0) {
                    // 等しくない場合
                    return ret;
                }
                // 設置フロアCDを比較
                ret = new Integer(floorCd).compareTo(new Integer(equipGoki.getFloorCd()));
                if (ret != 0) {
                    // 等しくない場合
                    return ret;
                }
                // 機器品名CDを比較
                ret = new Long(kikiCd).compareTo(new Long(equipGoki.getKikiCd()));
                if (ret != 0) {
                    // 等しくない場合
                    return ret;
                }
                // 号器を比較
                ret = new Integer(goki).compareTo(new Integer(equipGoki.getGoki()));
                if (ret != 0) {
                    // 等しくない場合
                    return ret;
                }

            } else if (billDiv == IBilInfo.BILL_DIV_OTHER) {
                // 他ビルの場合
                // ビル読み仮名を比較
                int ret = billKnm.compareTo(equipGoki.getBillKnm());
                if (ret != 0) {
                    // 等しくない場合
                    return ret;
                }
                // 収容種別を比較
                ret = new Integer(receptKind).compareTo(new Integer(equipGoki.getReceptKind()));
                if (ret != 0) {
                    // 等しくない場合
                    return ret;
                }
                // 設置フロアCDを比較
                ret = new Integer(floorCd).compareTo(new Integer(equipGoki.getFloorCd()));
                if (ret != 0) {
                    // 等しくない場合
                    return ret;
                }
                // 機器品名CDを比較
                ret = new Long(kikiCd).compareTo(new Long(equipGoki.getKikiCd()));
                if (ret != 0) {
                    // 等しくない場合
                    return ret;
                }
                // 号器を比較
                ret = new Integer(goki).compareTo(new Integer(equipGoki.getGoki()));
                if (ret != 0) {
                    // 等しくない場合
                    return ret;
                }
            }
        }

        return 0;

    }

    /**
     * <p>[概 要] このオブジェクトと他のオブジェクトが等しいかどうかを示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param obj 比較対象の参照オブジェクト
     * @return 引数に指定されたオブジェクトとこのオブジェクトが等しい場合は true、そうでない場合は false
     */
    public boolean equals(Object obj) {

        ReceptEquipGokiListInfoBO equipGoki = (ReceptEquipGokiListInfoBO) obj;
        //CWK2-0089 SI3 修正開始
        //if (equipGoki != null) {
        if (equipGoki.getClass() != null) {
            if (receptKind != equipGoki.getReceptKind()) {
                return false;
            }

            if (!billId.equals(equipGoki.getBillId())) {
                return false;
            }

            if (!divId.equals(equipGoki.getDivId())) {
                return false;
            }

            return true;
        }

        return false;
    }


    /**
     * <p>[概 要] オブジェクトのハッシュコード値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトのハッシュコード値
     */
    public int hashCode() {

        int result = 17;
        result = 37 * result + receptKind;
        result = 37 * result + billId.hashCode();
        result = 37 * result + divId.hashCode();

        return result;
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
        sb.append("receptKind = ");
        sb.append(receptKind);
        sb.append(", billDiv = ");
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
        sb.append(", receptEquipGoki = ");
        sb.append(receptEquipGoki);
        sb.append(", floorCd = ");
        sb.append(floorCd);
        sb.append(", kikiCd = ");
        sb.append(kikiCd);
        sb.append(", goki = ");
        sb.append(goki);
        return sb.toString();
    }
}

/*
 * $Log: ReceptEquipGokiListInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
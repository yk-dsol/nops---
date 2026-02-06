package jp.co.ntt_f.ops.client.support.support.troublecard.troublecardlist;

import jp.co.ntt_f.ops.client.support.support.supportbasic.common.SupportBasicTroubleRelatedCP;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 故障カード一覧の画面間パラメータです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩
 */
public class TroubleCardListCP {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TroubleCardListCP.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 起動モード １：発行修正モードです。
     */
    public static final int FDC_KIDO_FLG_UPD = 1;

    /**
     * 起動モード ２：関連付けモードです。
     */
    public static final int FDC_KIDO_FLG_RELATION = 2;

    /**
     * 東西OPC識別CDです。
     */
    private int opcSbtCd = NullValueConstants.INT_NULL;

    /**
     * 対応情報登録画面への返却用ＣＰです。
     */
    private SupportBasicTroubleRelatedCP returnCallBackCP = null;

    /**
     * 対応基本IDです。
     */
    private long taiouId = NullValueConstants.LONG_NULL;

    /**
     * 対応基本番号です。
     */
    private String taiouNo;

    /**
     * ブロック支店CDです。
     */
    private int sitenCd = NullValueConstants.INT_NULL;

    /**
     * エリアです。
     */
    private String area;

    /**
     * 県域支店CDです。
     */
    private int eigyoCd = NullValueConstants.INT_NULL;

    /**
     * 県域です。
     */
    private String keniki;

    /**
     * サービスセンタCDです。
     */
    private int scCd = NullValueConstants.INT_NULL;

    /**
     * サービスセンタです。
     */
    private String sc;

    /**
     * ビルIDです。
     */
    private String billId;

    /**
     * ビルです。
     */
    private String bill;

    /**
     * フロアCDです。
     */
    private int floorCd = NullValueConstants.INT_NULL;

    /**
     * フロア名称です。
     */
    private String floor;

    /**
     * 監視設備IDです。
     */
    private String kanshiSetubiId;

    /**
     * 設備です。
     */
    private String setubi;

    /**
     * 号器です。
     */
    private int goki = NullValueConstants.INT_NULL;

    /**
     * 対応装置種別CDです。
     */
    private int taiouSotiSbtCd = NullValueConstants.INT_NULL;

    /**
     * 故障カード起動モードフラグです。
     */
    private int fdcKidoFlg = NullValueConstants.INT_NULL;

    /**
     * 情報種別CDです。
     */
    private int johosbtCd = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] 東西OPC識別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西OPC識別CD
     */
    public int getOpcSbtCd() {
        return opcSbtCd;
    }

    /**
     * <p>[概 要] 東西OPC識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpcSbtCd 東西OPC識別CD
     */
    public void setOpcSbtCd(int newOpcSbtCd) {
        this.opcSbtCd = newOpcSbtCd;
    }

    /**
     * <p>[概 要] ブロック支店CDを取得します。</p>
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
     * <p>[概 要] エリアを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エリア
     */
    public String getArea() {
        return area;
    }

    /**
     * <p>[概 要] エリアを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newArea エリア
     */
    public void setArea(String newArea) {
        area = newArea;
    }

    /**
     * <p>[概 要] 県域支店CDを取得します。</p>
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
     * <p>[概 要] 県域を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域
     */
    public String getKeniki() {
        return keniki;
    }

    /**
     * <p>[概 要] 県域を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeniki 県域
     */
    public void setKeniki(String newKeniki) {
        keniki = newKeniki;
    }

    /**
     * <p>[概 要] サービスセンタCDを取得します。</p>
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
     * <p>[概 要] サービスセンタを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタ
     */
    public String getSc() {
        return sc;
    }

    /**
     * <p>[概 要] サービスセンタを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSc サービスセンタ
     */
    public void setSc(String newSc) {
        sc = newSc;
    }

    /**
     * <p>[概 要] ビルIDを取得します。</p>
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
     * <p>[概 要] ビルを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル
     */
    public String getBill() {
        return bill;
    }

    /**
     * <p>[概 要] ビルを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBill ビル
     */
    public void setBill(String newBill) {
        bill = newBill;
    }

    /**
     * <p>[概 要] フロアCDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フロアCD
     */
    public int getFloorCd() {
        return floorCd;
    }

    /**
     * <p>[概 要] フロアCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorCd フロアCD
     */
    public void setFloorCd(int newFloorCd) {
        floorCd = newFloorCd;
    }

    /**
     * <p>[概 要] フロア名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フロア名称
     */
    public String getFloor() {
        return floor;
    }

    /**
     * <p>[概 要] フロア名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloor フロア名称
     */
    public void setFloor(String newFloor) {
        floor = newFloor;
    }

    /**
     * <p>[概 要] 監視設備IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視設備ID
     */
    public String getKanshiSetubiId() {
        return kanshiSetubiId;
    }

    /**
     * <p>[概 要] 監視設備IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKanshiSetubiId 監視設備ID
     */
    public void setKanshiSetubiId(String newKanshiSetubiId) {
        kanshiSetubiId = newKanshiSetubiId;
    }

    /**
     * <p>[概 要] 設備を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備
     */
    public String getSetubi() {
        return setubi;
    }

    /**
     * <p>[概 要] 設備を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetubi 設備
     */
    public void setSetubi(String newSetubi) {
        setubi = newSetubi;
    }

    /**
     * <p>[概 要] 号器を取得します。</p>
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
     * <p>[概 要] 対応基本IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応基本ID
     */
    public long getTaiouId() {
        return taiouId;
    }

    /**
     * <p>[概 要] 対応基本IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouId 対応基本ID
     */
    public void setTaiouId(long newTaiouId) {
        taiouId = newTaiouId;
    }

    /**
     * <p>[概 要] 対応基本番号を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応基本番号
     */
    public String getTaiouNo() {
        return taiouNo;
    }

    /**
     * <p>[概 要] 対応基本番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouNo 対応基本番号
     */
    public void setTaiouNo(String newTaiouNo) {
        taiouNo = newTaiouNo;
    }

    /**
     * <p>[概 要] 対応装置種別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応装置種別CD
     */
    public int getTaiouSotiSbtCd() {
        return taiouSotiSbtCd;
    }

    /**
     * <p>[概 要] 対応装置種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouSotiSbtCd 対応装置種別CD
     */
    public void setTaiouSotiSbtCd(int newTaiouSotiSbtCd) {
        taiouSotiSbtCd = newTaiouSotiSbtCd;
    }
    /**
     * <p>[概 要] 故障カード起動フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 故障カード起動フラグ
     */
    public int getFdcKidoFlg() {
        return fdcKidoFlg;
    }
    /**
     * <p>[概 要] 故障カード起動フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFdcKidoFlg 故障カード起動フラグ
     */
    public void setFdcKidoFlg(int newFdcKidoFlg) {
        fdcKidoFlg = newFdcKidoFlg;
    }

    /**
     * <p>[概 要] 情報種別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報種別CD
     */
    public int getJohosbtCd() {
        return johosbtCd;
    }

    /**
     * <p>[概 要] 情報種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newJohosbtCd 情報種別CD
     */
    public void setJohosbtCd(int newJohosbtCd) {
        johosbtCd = newJohosbtCd;
    }

    /**
     * <p>[概 要] 故障カード一覧からの戻りパラメータを取得します。</p>
     * <p>[詳 細] 故障カード一覧から対応情報登録へ返却したＣＰが、再度故障カード一覧画面への遷移パラメータとして設定された場合、<br>
     * このメソッドを用いて取得してください。</p>
     * <p>[備 考] 特にありません。</p>
     * @return returnCallBackCP
     */
    public SupportBasicTroubleRelatedCP getReturnCallBackCP() {
        return returnCallBackCP;
    }

    /**
     * <p>[概 要] 故障カード一覧からの戻りパラメータを設定します。</p>
     * <p>[詳 細] 故障カード一覧から対応情報登録へ返却したＣＰを、再度故障カード一覧画面への遷移パラメータとして設定する場合、<br>
     * このメソッドを用いて設定してください。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReturnCallBackCP 故障カード一覧から返却されたＣＰ
     */
    public void setReturnCallBackCP(SupportBasicTroubleRelatedCP newReturnCallBackCP) {
        returnCallBackCP = newReturnCallBackCP;
    }

    /**
     * <p>[概 要] このオブジェクトのString表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトのString表現
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append("sitenCd = " + sitenCd + ",");
        sb.append("area = " + area + ",");
        sb.append("eigyoCd = " + eigyoCd + ",");
        sb.append("keniki = " + keniki + ",");
        sb.append("scCd = " + scCd + ",");
        sb.append("sc = " + sc + ",");
        sb.append("billId = " + billId + ",");
        sb.append("bill = " + bill + ",");
        sb.append("floorCd = " + floorCd + ",");
        sb.append("floor = " + floor + ",");
        sb.append("kanshiSetubiId = " + kanshiSetubiId + ",");
        sb.append("setubi = " + setubi + ",");
        sb.append("goki = " + goki + ",");
        sb.append("taiouId = " + taiouId + ",");
        sb.append("taiouNo = " + taiouNo + ",");
        sb.append("taiouSotiSbtCd = " + taiouSotiSbtCd + ",");
        sb.append("fdcKidoFlg = " + fdcKidoFlg + ",");
        sb.append("johosbtCd = " + johosbtCd + ",");
        return sb.toString();
    }
}

/*
 * $Log: TroubleCardListCP.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

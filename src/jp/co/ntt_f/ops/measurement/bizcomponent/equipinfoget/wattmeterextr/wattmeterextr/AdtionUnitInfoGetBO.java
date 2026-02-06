package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.wattmeterextr.wattmeterextr;

import java.math.BigDecimal;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.SotiKbnCdConstants;

/**
 * <p>[概 要] 電力積算ユニット情報取得格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西野 淳子
 */
public class AdtionUnitInfoGetBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AdtionUnitInfoGetBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 現用フラグです。
     */
    private int genyoFlg = GenyouFlgConstants.FLAG_ON;

    /**
     * 装置区分コードです。
     */
    private int sotikbnCd = SotiKbnCdConstants.ADDITION_UNIT;

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * 監視装置履歴IDです。
     */
    private long ksouchiRid;

    /**
     * サービスセンタCDです。
     */
    private int scCd;

    /**
     * 県域支店CDです。
     */
    private int eigyoCd;

    /**
     * ブロック支店です。
     */
    private int sitenCd;

    /**
     * ビルIDです。
     */
    private String billId;

    /**
     * 設置フロアCDです。
     */
    private int floorCd;

    /**
     * 資産管理会社CDです。
     */
    private int sisnkaiCd;

    /**
     * 資産管理事業所CDです。
     */
    private int sisnjgshCd;

    /**
     * ブロック支店履歴IDです。
     */
    private long sitenRid;

    /**
     * ビル履歴IDです。
     */
    private long billRid;

    /**
     * 県域支店履歴IDです。
     */
    private long eigyoRid;

    /**
     * サービスセンタ履歴IDです。
     */
    private long scRid;

    /**
     * 資産管理会社履歴IDです。
     */
    private long sisnkaiRid;

    /**
     * 資産管理事業所履歴IDです。
     */
    private long sisnjgshRid;

    /**
     * センタ接続装置IDです。
     */
    private String centerdivId;

    /**
     * 情報転送装置IDです。
     */
    private String xfeRid;

    /**
     * 情報転送装置UAです。
     */
    private int xferuaNo;

    /**
     * 設置フロア名称です。
     */
    private String floorNm;

    /**
     * シリアルチャネル番号です。
     */
    private int serialchNo;

    /**
     * センサーチャネル番号です。
     */
    private int sensorChNo = NullValueConstants.INT_NULL;

    /**
     * 計測ポイント名称です。
     */
    private String pointNm;

    /**
     * 計測分類です。
     */
    private String keisokuBunrui;

    /**
     * 倍率です。
     */
    private BigDecimal bairitu;

    /**
     * 計測単位CDです。
     */
    private int keisokutaniCd = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] 現用フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 現用フラグ
     */
    public int getGenyoFlg() {

        return genyoFlg;
    }
    /**
     * <p>[概 要] 装置区分コードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置区分コード
     */
    public int getSotikbnCd() {

        return sotikbnCd;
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
     * <p>[概 要] ビル履歴IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル履歴ID
     */
    public long getBillRid() {

        return billRid;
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
     * <p>[概 要] 県域支店履歴コードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店履歴コード
     */
    public long getEigyoRid() {

        return eigyoRid;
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
     * <p>[概 要] 設置フロア名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロア名称
     */
    public String getFloorNm() {

        return floorNm;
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
     * <p>[概 要] サービスセンタ履歴IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタ履歴ID
     */
    public long getScRid() {

        return scRid;
    }


    /**
     * <p>[概 要] 資産管理事業所CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業所CD
     */
    public int getSisnjgshCd() {

        return sisnjgshCd;
    }


    /**
     * <p>[概 要] 資産管理事業所履歴IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業所履歴ID
     */
    public long getSisnjgshRid() {

        return sisnjgshRid;
    }


    /**
     * <p>[概 要] 資産管理会社CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社CD
     */
    public int getSisnkaiCd() {

        return sisnkaiCd;
    }


    /**
     * <p>[概 要] 資産管理会社履歴IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社履歴ID
     */
    public long getSisnkaiRid() {

        return sisnkaiRid;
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
     * <p>[概 要] ブロック支店履歴IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店履歴ID
     */
    public long getSitenRid() {

        return sitenRid;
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
     * <p>[概 要] 監視装置履歴IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置履歴ID
     */
    public long getKsouchiRid() {

        return ksouchiRid;
    }

    /**
     * <p>[概 要] センタ接続装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return センタ接続装置ID
     */
    public String getCenterdivId() {

        return centerdivId;
    }

    /**
     * <p>[概 要] 情報転送装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置ID
     */
    public String getXfeRid() {

        return xfeRid;
    }


    /**
     * <p>[概 要] 情報転送装置UAを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置UA
     */
    public int getXferuaNo() {

        return xferuaNo;
    }


    /**
     * <p>[概 要] シリアルチャネル番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return シリアルチャネル番号
     */
    public int getSerialchNo() {

        return serialchNo;
    }

    /**
     * <p>[概 要] センサーチャネル番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return センサーチャネル番号
     */
    public int getSensorChNo() {
        return sensorChNo;
    }

    /**
     * <p>[概 要] 計測ポイント名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測ポイント名称
     */
    public String getPointNm() {
        return pointNm;
    }

    /**
     * <p>[概 要] 計測分類を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測分類
     */
    public String getKeisokuBunrui() {
        return keisokuBunrui;
    }

    /**
     * <p>[概 要] 倍率を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 倍率
     */
    public BigDecimal getBairitu() {
        return bairitu;
    }

    /**
     * <p>[概 要] 計測単位CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測単位CD
     */
    public int getKeisokutaniCd() {
        return keisokutaniCd;
    }

    /**
     * <p>[概 要] ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルID
     */
    public void setBillId(String newBillId) {

        this.billId = newBillId;
    }


    /**
     * <p>[概 要] ビル履歴IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillRid ビル履歴ID
     */
    public void setBillRid(long newBillRid) {

        this.billRid = newBillRid;
    }


    /**
     * <p>[概 要] 県域支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoCd 県域支店CD
     */
    public void setEigyoCd(int newEigyoCd) {

        this.eigyoCd = newEigyoCd;
    }


    /**
     * <p>[概 要] 県域支店履歴IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoRid 県域支店履歴ID
     */
    public void setEigyoRid(long newEigyoRid) {

        this.eigyoRid = newEigyoRid;
    }


    /**
     * <p>[概 要] 設置フロアCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorCd 設置フロアCD
     */
    public void setFloorCd(int newFloorCd) {

        this.floorCd = newFloorCd;
    }


    /**
     * <p>[概 要] 設置フロア名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorNm 設置フロア名称
     */
    public void setFloorNm(String newFloorNm) {

        this.floorNm = newFloorNm;
    }


    /**
     * <p>[概 要] サービスセンタCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScCd サービスセンタCD
     */
    public void setScCd(int newScCd) {

        this.scCd = newScCd;
    }


    /**
     * <p>[概 要] サービスセンタ履歴IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScRid サービスセンタ履歴ID
     */
    public void setScRid(long newScRid) {

        this.scRid = newScRid;
    }


    /**
     * <p>[概 要] 資産管理事業所CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjgshCd 資産管理事業所CD
     */
    public void setSisnjgshCd(int newSisnjgshCd) {

        this.sisnjgshCd = newSisnjgshCd;
    }


    /**
     * <p>[概 要] 資産管理事業所履歴IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjgshRid 資産管理事業所履歴ID
     */
    public void setSisnjgshRid(long newSisnjgshRid) {

        this.sisnjgshRid = newSisnjgshRid;
    }


    /**
     * <p>[概 要] 資産管理会社CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiCd 資産管理会社CD
     */
    public void setSisnkaiCd(int newSisnkaiCd) {

        this.sisnkaiCd = newSisnkaiCd;
    }


    /**
     * <p>[概 要] 資産管理会社履歴IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiRid 資産管理会社履歴ID
     */
    public void setSisnkaiRid(long newSisnkaiRid) {

        this.sisnkaiRid = newSisnkaiRid;
    }


    /**
     * <p>[概 要] ブロック支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenCd ブロック支店CD
     */
    public void setSitenCd(int newSitenCd) {

        this.sitenCd = newSitenCd;
    }


    /**
     * <p>[概 要] ブロック支店履歴IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenRid ブロック支店履歴ID
     */
    public void setSitenRid(long newSitenRid) {

        this.sitenRid = newSitenRid;
    }


    /**
     * <p>[概 要] 監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ID
     */
    public void setSotiId(String newSotiId) {

        this.sotiId = newSotiId;
    }


    /**
     * <p>[概 要] 監視装置履歴IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKsouchiRid 監視装置履歴ID
     */
    public void setKsouchiRid(long newKsouchiRid) {

        this.ksouchiRid = newKsouchiRid;
    }

    /**
     * <p>[概 要] センタ接続装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCenterdivId センタ接続装置ID
     */
    public void setCenterdivId(String newCenterdivId) {

        this.centerdivId = newCenterdivId;
    }

    /**
     * <p>[概 要] 情報転送装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newXfeRid 情報転送装置ID
     */
    public void setXfeRid(String newXfeRid) {

        this.xfeRid = newXfeRid;
    }


    /**
     * <p>[概 要] 情報転送装置UAを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newXferuaNo 情報転送装置UA
     */
    public void setXferuaNo(int newXferuaNo) {

        this.xferuaNo = newXferuaNo;
    }

    /**
     * <p>[概 要] 現用フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenyoFlg 現用フラグ
     */
    public void setGenyoFlg(int newGenyoFlg) {

        this.genyoFlg = newGenyoFlg;
    }

    /**
     * <p>[概 要] 装置区分コードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotikbnCd 装置区分コード
     */
    public void setSotikbnCd(int newSotikbnCd) {

        this.sotikbnCd = newSotikbnCd;
    }


    /**
     * <p>[概 要] シリアルチャネル番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSerialchNo シリアルチャネル番号
     */
    public void setSerialchNo(int newSerialchNo) {

        this.serialchNo = newSerialchNo;
    }

    /**
     * <p>[概 要] センサーチャネル番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSensorChNo センサーチャネル番号
     */
    public void setSensorChNo(int newSensorChNo) {
        sensorChNo = newSensorChNo;
    }

    /**
     * <p>[概 要] 計測ポイント名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPointNm 計測ポイント名称
     */
    public void setPointNm(String newPointNm) {
        pointNm = newPointNm;
    }

    /**
     * <p>[概 要] 計測分類を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuBunrui 計測分類
     */
    public void setKeisokuBunrui(String newKeisokuBunrui) {
        keisokuBunrui = newKeisokuBunrui;
    }

    /**
     * <p>[概 要] 倍率を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBairitu 倍率
     */
    public void setBairitu(BigDecimal newBairitu) {
        bairitu = newBairitu;
    }

    /**
     * <p>[概 要] 計測単位CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokutaniCd 計測単位CD
     */
    public void setKeisokutaniCd(int newKeisokutaniCd) {
        keisokutaniCd = newKeisokutaniCd;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(",souchiRid  = ");
        sb.append(ksouchiRid);
        sb.append(",scCd  = ");
        sb.append(scCd);
        sb.append(",eigyoCd  = ");
        sb.append(eigyoCd);
        sb.append(",sitenCd  = ");
        sb.append(sitenCd);
        sb.append(",billId  = ");
        sb.append(billId);
        sb.append(",floorCd  = ");
        sb.append(floorCd);
        sb.append(",sisnkaiCd  = ");
        sb.append(sisnkaiCd);
        sb.append(",sisnjgshCd  = ");
        sb.append(sisnjgshCd);
        sb.append(",centerdivId  = ");
        sb.append(centerdivId);
        sb.append(",sitenRid  = ");
        sb.append(sitenRid);
        sb.append(",billRid  = ");
        sb.append(billRid);
        sb.append(",eigyoRid  = ");
        sb.append(eigyoRid);
        sb.append(",scRid  = ");
        sb.append(scRid);
        sb.append(",sisnkaiRid  = ");
        sb.append(sisnkaiRid);
        sb.append(",sisnjgshRid  = ");
        sb.append(sisnjgshRid);
        sb.append(",xfeRid  = ");
        sb.append(xfeRid);
        sb.append(",xferuaNo  = ");
        sb.append(xferuaNo);
        sb.append(",serialchNo  = ");
        sb.append(serialchNo);
        sb.append(",floorNm  = ");
        sb.append(floorNm);

        sb.append(",sensorChNo  = ");
        sb.append(sensorChNo);
        sb.append(",pointNm  = ");
        sb.append(pointNm);
        sb.append(",keisokuBunrui  = ");
        sb.append(keisokuBunrui);
        sb.append(",bairitu  = ");
        sb.append(bairitu);
        sb.append(",keisokutaniCd  = ");
        sb.append(keisokutaniCd);
        return sb.toString();
    }
}
/*
 * $Log: AdtionUnitInfoGetBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.dayreptinfoextr.monthrepttotal;

import java.math.BigDecimal;
import java.sql.Timestamp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 日報情報記録取得格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田中 謙司
 */
public class DayReptInfoRecGetBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DayReptInfoRecGetBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * コンテキストにＢＯを設定する時のキー名称です。
     */
    public static final String PARAM_KEY = "DAYREPTINFORECGETBO_KEY";

    /**
     * コンテキストにビルＩＤリストを設定する時のキー名称です。
     */
    public static final String BILL_ID_KEY = "DAYREPTINFORECGETBO_BILL_ID_KEY";

    /**
     * ビルIDです。
     */
    private String billId;

    /**
     * 日報･月報記録索引IDです。
     */
    private long nippoSakuinId = NullValueConstants.LONG_NULL;

    /**
     * 計測日（FROM条件）です。
     */
    private Timestamp keisokuDtFrom;

    /**
     * 計測日（TO条件）です。
     */
    private Timestamp keisokuDtTo;

    /**
     * 計測日です。
     */
    private Timestamp keisokuDt;

    /**
     * 計測値-0です。
     */
    private BigDecimal keisoku00;

    /**
     * 計測値エラーコード-0です。
     */
    private int keisokuErrCd00 = NullValueConstants.INT_NULL;

    /**
     * 新設中試験モードフラグ-0です。
     */
    private int sinsetuFlg00 = NullValueConstants.INT_NULL;

    /**
     * 計測値-1です。
     */
    private BigDecimal keisoku01;

    /**
     * 計測値エラーコード-1です。
     */
    private int keisokuErrCd01 = NullValueConstants.INT_NULL;

    /**
     * 新設中試験モードフラグ-1です。
     */
    private int sinsetuFlg01 = NullValueConstants.INT_NULL;

    /**
     * 計測値-2です。
     */
    private BigDecimal keisoku02;

    /**
     * 計測値エラーコード-2です。
     */
    private int keisokuErr2Cd02 = NullValueConstants.INT_NULL;

    /**
     * 新設中試験モードフラグ-2です。
     */
    private int sinsetuFlg02 = NullValueConstants.INT_NULL;

    /**
     * 計測値-3です。
     */
    private BigDecimal keisoku03;

    /**
     * 計測値エラーコード-3です。
     */
    private int keisokuErrCd03 = NullValueConstants.INT_NULL;

    /**
     * 新設中試験モードフラグ-3です。
     */
    private int sinsetuFlg03 = NullValueConstants.INT_NULL;

    /**
     * 計測値-4です。
     */
    private BigDecimal keisoku04;

    /**
     * 計測値エラーコード-4です。
     */
    private int keisokuErrCd04 = NullValueConstants.INT_NULL;

    /**
     * 新設中試験モードフラグ-4です。
     */
    private int sinsetuFlg04 = NullValueConstants.INT_NULL;

    /**
     * 計測値-5です。
     */
    private BigDecimal keisoku05;

    /**
     * 計測値エラーコード-5です。
     */
    private int keisokuErrCd05 = NullValueConstants.INT_NULL;

    /**
     * 新設中試験モードフラグ-5です。
     */
    private int sinsetuFlg05 = NullValueConstants.INT_NULL;

    /**
     * 計測値-6です。
     */
    private BigDecimal keisoku06;

    /**
     * 計測値エラーコード-6です。
     */
    private int keisokuErrCd06 = NullValueConstants.INT_NULL;

    /**
     * 新設中試験モードフラグ-6です。
     */
    private int sinsetuFlg06 = NullValueConstants.INT_NULL;

    /**
     * 計測値-7です。
     */
    private BigDecimal keisoku07;

    /**
     * 計測値エラーコード-7です。
     */
    private int keisokuErrCd07 = NullValueConstants.INT_NULL;

    /**
     * 新設中試験モードフラグ-7です。
     */
    private int sinsetuFlg07 = NullValueConstants.INT_NULL;

    /**
     * 計測値-8です。
     */
    private BigDecimal keisoku08;

    /**
     * 計測値エラーコード-8です。
     */
    private int keisokuErrCd08 = NullValueConstants.INT_NULL;

    /**
     * 新設中試験モードフラグ-8です。
     */
    private int sinsetuFlg08 = NullValueConstants.INT_NULL;

    /**
     * 計測値-9です。
     */
    private BigDecimal keisoku09;

    /**
     * 計測値エラーコード-9です。
     */
    private int keisokuErrCd09 = NullValueConstants.INT_NULL;

    /**
     * 新設中試験モードフラグ-9です。
     */
    private int sinsetuFlg09 = NullValueConstants.INT_NULL;

    /**
     * 計測値-10です。
     */
    private BigDecimal keisoku10;

    /**
     * 計測値エラーコード-10です。
     */
    private int keisokuErrCd10 = NullValueConstants.INT_NULL;

    /**
     * 新設中試験モードフラグ-10です。
     */
    private int sinsetuFlg10 = NullValueConstants.INT_NULL;

    /**
     * 計測値-11です。
     */
    private BigDecimal keisoku11;

    /**
     * 計測値エラーコード-11です。
     */
    private int keisokuErrCd11 = NullValueConstants.INT_NULL;

    /**
     * 新設中試験モードフラグ-11です。
     */
    private int sinsetuFlg11 = NullValueConstants.INT_NULL;

    /**
     * 計測値-12です。
     */
    private BigDecimal keisoku12;

    /**
     * 計測値エラーコード-12です。
     */
    private int keisokuErrCd12 = NullValueConstants.INT_NULL;

    /**
     * 新設中試験モードフラグ-12です。
     */
    private int sinsetuFlg12 = NullValueConstants.INT_NULL;

    /**
     * 計測値-13です。
     */
    private BigDecimal keisoku13;

    /**
     * 計測値エラーコード-13です。
     */
    private int keisokuErrCd13 = NullValueConstants.INT_NULL;

    /**
     * 新設中試験モードフラグ-13です。
     */
    private int sinsetuFlg13 = NullValueConstants.INT_NULL;

    /**
     * 計測値-14です。
     */
    private BigDecimal keisoku14;

    /**
     * 計測値エラーコード-14です。
     */
    private int keisokuErrCd14 = NullValueConstants.INT_NULL;

    /**
     * 新設中試験モードフラグ-14です。
     */
    private int sinsetuFlg14 = NullValueConstants.INT_NULL;

    /**
     * 計測値-15です。
     */
    private BigDecimal keisoku15;

    /**
     * 計測値エラーコード-15です。
     */
    private int keisokuErrCd15 = NullValueConstants.INT_NULL;

    /**
     * 新設中試験モードフラグ-15です。
     */
    private int sinsetuFlg15 = NullValueConstants.INT_NULL;

    /**
     * 計測値-16です。
     */
    private BigDecimal keisoku16;

    /**
     * 計測値エラーコード-16です。
     */
    private int keisokuErrCd16 = NullValueConstants.INT_NULL;

    /**
     * 新設中試験モードフラグ-16です。
     */
    private int sinsetuFlg16 = NullValueConstants.INT_NULL;

    /**
     * 計測値-17です。
     */
    private BigDecimal keisoku17;

    /**
     * 計測値エラーコード-17です。
     */
    private int keisokuErrCd17 = NullValueConstants.INT_NULL;

    /**
     * 新設中試験モードフラグ-17です。
     */
    private int sinsetuFlg17 = NullValueConstants.INT_NULL;

    /**
     * 計測値-18です。
     */
    private BigDecimal keisoku18;

    /**
     * 計測値エラーコード-18です。
     */
    private int keisokuErrCd18 = NullValueConstants.INT_NULL;

    /**
     * 新設中試験モードフラグ-18です。
     */
    private int sinsetuFlg18 = NullValueConstants.INT_NULL;

    /**
     * 計測値-19です。
     */
    private BigDecimal keisoku19;

    /**
     * 計測値エラーコード-19です。
     */
    private int keisokuErrCd19 = NullValueConstants.INT_NULL;

    /**
     * 新設中試験モードフラグ-19です。
     */
    private int sinsetuFlg19 = NullValueConstants.INT_NULL;

    /**
     * 計測値-20です。
     */
    private BigDecimal keisoku20;

    /**
     * 計測値エラーコード-20です。
     */
    private int keisokuErrCd20 = NullValueConstants.INT_NULL;

    /**
     * 新設中試験モードフラグ-20です。
     */
    private int sinsetuFlg20 = NullValueConstants.INT_NULL;

    /**
     * 計測値-21です。
     */
    private BigDecimal keisoku21;

    /**
     * 計測値エラーコード-21です。
     */
    private int keisokuErrCd21 = NullValueConstants.INT_NULL;

    /**
     * 新設中試験モードフラグ-21です。
     */
    private int sinsetuFlg21 = NullValueConstants.INT_NULL;

    /**
     * 計測値-22です。
     */
    private BigDecimal keisoku22;

    /**
     * 計測値エラーコード-22です。
     */
    private int keisokuErrCd22 = NullValueConstants.INT_NULL;

    /**
     * 新設中試験モードフラグ-22です。
     */
    private int sinsetuFlg22 = NullValueConstants.INT_NULL;

    /**
     * 計測値-23です。
     */
    private BigDecimal keisoku23;

    /**
     * 計測値エラーコード-23です。
     */
    private int keisokuErrCd23 = NullValueConstants.INT_NULL;

    /**
     * 新設中試験モードフラグ-23です。
     */
    private int sinsetuFlg23 = NullValueConstants.INT_NULL;

    /**
     * 最小値状態CDです。
     */
    private int minYukoFlg = NullValueConstants.INT_NULL;

    /**
     * 最小値です。
     */
    private BigDecimal min;

    /**
     * 最小値時分です。
     */
    private String minHm;

    /**
     * 最大値状態CDです。
     */
    private int maxYukoFlg = NullValueConstants.INT_NULL;

    /**
     * 最大値です。
     */
    private BigDecimal max;

    /**
     * 最大値時分です。
     */
    private String maxHm;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public DayReptInfoRecGetBO() {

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
     * <p>[概 要] 日報･月報記録索引IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 日報･月報記録索引ID
     */
    public long getNippoSakuinId() {
        return nippoSakuinId;
    }

    /**
     * <p>[概 要] 日報･月報記録索引IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNippoSakuinId 日報･月報記録索引ID
     */
    public void setNippoSakuinId(long newNippoSakuinId) {
        nippoSakuinId = newNippoSakuinId;
    }

    /**
     * <p>[概 要] 計測日（FROM条件）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測日（FROM条件）
     */
    public Timestamp getKeisokuDtFrom() {
        return keisokuDtFrom;
    }

    /**
     * <p>[概 要] 計測日（FROM条件）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuDtFrom 計測日（FROM条件）
     */
    public void setKeisokuDtFrom(Timestamp newKeisokuDtFrom) {
        keisokuDtFrom = newKeisokuDtFrom;
    }

    /**
     * <p>[概 要] 計測日（TO条件）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測日（TO条件）
     */
    public Timestamp getKeisokuDtTo() {
        return keisokuDtTo;
    }

    /**
     * <p>[概 要] 計測日（TO条件）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuDtTo 計測日（To条件）
     */
    public void setKeisokuDtTo(Timestamp newKeisokuDtTo) {
        keisokuDtTo = newKeisokuDtTo;
    }

    /**
     * <p>[概 要] 計測日を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測日
     */
    public Timestamp getKeisokuDt() {
        return keisokuDt;
    }

    /**
     * <p>[概 要] 計測日を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuDt 計測日
     */
    public void setKeisokuDt(Timestamp newKeisokuDt) {
        keisokuDt = newKeisokuDt;
    }

    /**
     * <p>[概 要] 計測値-0を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値-0
     */
    public BigDecimal getKeisoku00() {
        return keisoku00;
    }

    /**
     * <p>[概 要] 計測値-0を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisoku00 計測値-0
     */
    public void setKeisoku00(BigDecimal newKeisoku00) {
        keisoku00 = newKeisoku00;
    }

    /**
     * <p>[概 要] 計測値エラーコード-0を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値エラーコード-0
     */
    public int getKeisokuErrCd00() {
        return keisokuErrCd00;
    }

    /**
     * <p>[概 要] 計測値エラーコード-0を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuErrCd00 計測値エラーコード-0
     */
    public void setKeisokuErrCd00(int newKeisokuErrCd00) {
        keisokuErrCd00 = newKeisokuErrCd00;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグ-0を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新設中試験モードフラグ-0
     */
    public int getSinsetuFlg00() {
        return sinsetuFlg00;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグ-0を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSinsetuFlg00 新設中試験モードフラグ-0
     */
    public void setSinsetuFlg00(int newSinsetuFlg00) {
        sinsetuFlg00 = newSinsetuFlg00;
    }

    /**
     * <p>[概 要] 計測値-1を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値-1
     */
    public BigDecimal getKeisoku01() {
        return keisoku01;
    }

    /**
     * <p>[概 要] 計測値-1を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisoku01 計測値-1
     */
    public void setKeisoku01(BigDecimal newKeisoku01) {
        keisoku01 = newKeisoku01;
    }

    /**
     * <p>[概 要] 計測値エラーコード-1を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値エラーコード-1
     */
    public int getKeisokuErrCd01() {
        return keisokuErrCd01;
    }

    /**
     * <p>[概 要] 計測値エラーコード-1を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuErrCd01 計測値エラーコード-1
     */
    public void setKeisokuErrCd01(int newKeisokuErrCd01) {
        keisokuErrCd01 = newKeisokuErrCd01;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグ-1を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新設中試験モードフラグ-1
     */
    public int getSinsetuFlg01() {
        return sinsetuFlg01;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグ-1を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSinsetuFlg01 新設中試験モードフラグ-1
     */
    public void setSinsetuFlg01(int newSinsetuFlg01) {
        sinsetuFlg01 = newSinsetuFlg01;
    }

    /**
     * <p>[概 要] 計測値-2を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値-2
     */
    public BigDecimal getKeisoku02() {
        return keisoku02;
    }

    /**
     * <p>[概 要] 計測値-2を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisoku02 計測値-2
     */
    public void setKeisoku02(BigDecimal newKeisoku02) {
        keisoku02 = newKeisoku02;
    }

    /**
     * <p>[概 要] 計測値エラーコード-2を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値エラーコード-2
     */
    public int getKeisokuErr2Cd02() {
        return keisokuErr2Cd02;
    }

    /**
     * <p>[概 要] 計測値エラーコード-2を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuErr2Cd02 計測値エラーコード-2
     */
    public void setKeisokuErr2Cd02(int newKeisokuErr2Cd02) {
        keisokuErr2Cd02 = newKeisokuErr2Cd02;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグ-2を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新設中試験モードフラグ-2
     */
    public int getSinsetuFlg02() {
        return sinsetuFlg02;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグ-2を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSinsetuFlg02 新設中試験モードフラグ-2
     */
    public void setSinsetuFlg02(int newSinsetuFlg02) {
        sinsetuFlg02 = newSinsetuFlg02;
    }

    /**
     * <p>[概 要] 計測値-3を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値-3
     */
    public BigDecimal getKeisoku03() {
        return keisoku03;
    }

    /**
     * <p>[概 要] 計測値-3を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisoku03 計測値-3
     */
    public void setKeisoku03(BigDecimal newKeisoku03) {
        keisoku03 = newKeisoku03;
    }

    /**
     * <p>[概 要] 計測値エラーコード-3を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値エラーコード-3
     */
    public int getKeisokuErrCd03() {
        return keisokuErrCd03;
    }

    /**
     * <p>[概 要] 計測値エラーコード-3を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuErrCd03 計測値エラーコード-3
     */
    public void setKeisokuErrCd03(int newKeisokuErrCd03) {
        keisokuErrCd03 = newKeisokuErrCd03;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグ-3を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新設中試験モードフラグ-3
     */
    public int getSinsetuFlg03() {
        return sinsetuFlg03;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグ-3を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSinsetuFlg03 新設中試験モードフラグ-3
     */
    public void setSinsetuFlg03(int newSinsetuFlg03) {
        sinsetuFlg03 = newSinsetuFlg03;
    }

    /**
     * <p>[概 要] 計測値-4を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値-4
     */
    public BigDecimal getKeisoku04() {
        return keisoku04;
    }

    /**
     * <p>[概 要] 計測値-4を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisoku04 計測値-4
     */
    public void setKeisoku04(BigDecimal newKeisoku04) {
        keisoku04 = newKeisoku04;
    }

    /**
     * <p>[概 要] 計測値エラーコード-4を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値エラーコード-4
     */
    public int getKeisokuErrCd04() {
        return keisokuErrCd04;
    }

    /**
     * <p>[概 要] 計測値エラーコード-4を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuErrCd04 計測値エラーコード-4
     */
    public void setKeisokuErrCd04(int newKeisokuErrCd04) {
        keisokuErrCd04 = newKeisokuErrCd04;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグ-4を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新設中試験モードフラグ-4
     */
    public int getSinsetuFlg04() {
        return sinsetuFlg04;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグ-4を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSinsetuFlg04 新設中試験モードフラグ-4
     */
    public void setSinsetuFlg04(int newSinsetuFlg04) {
        sinsetuFlg04 = newSinsetuFlg04;
    }

    /**
     * <p>[概 要] 計測値-5を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値-5
     */
    public BigDecimal getKeisoku05() {
        return keisoku05;
    }

    /**
     * <p>[概 要] 計測値-5を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisoku05 計測値-5
     */
    public void setKeisoku05(BigDecimal newKeisoku05) {
        keisoku05 = newKeisoku05;
    }

    /**
     * <p>[概 要] 計測値エラーコード-5を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値エラーコード-5
     */
    public int getKeisokuErrCd05() {
        return keisokuErrCd05;
    }

    /**
     * <p>[概 要] 計測値エラーコード-5を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuErrCd05 計測値エラーコード-5
     */
    public void setKeisokuErrCd05(int newKeisokuErrCd05) {
        keisokuErrCd05 = newKeisokuErrCd05;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグ-5を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新設中試験モードフラグ-5
     */
    public int getSinsetuFlg05() {
        return sinsetuFlg05;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグ-5を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSinsetuFlg05 新設中試験モードフラグ-5
     */
    public void setSinsetuFlg05(int newSinsetuFlg05) {
        sinsetuFlg05 = newSinsetuFlg05;
    }

    /**
     * <p>[概 要] 計測値-6を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値-6
     */
    public BigDecimal getKeisoku06() {
        return keisoku06;
    }

    /**
     * <p>[概 要] 計測値-6を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisoku06 計測値-6
     */
    public void setKeisoku06(BigDecimal newKeisoku06) {
        keisoku06 = newKeisoku06;
    }

    /**
     * <p>[概 要] 計測値エラーコード-6を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値エラーコード-6
     */
    public int getKeisokuErrCd06() {
        return keisokuErrCd06;
    }

    /**
     * <p>[概 要] 計測値エラーコード-6を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuErrCd06 計測値エラーコード-6
     */
    public void setKeisokuErrCd06(int newKeisokuErrCd06) {
        keisokuErrCd06 = newKeisokuErrCd06;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグ-6を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新設中試験モードフラグ-6
     */
    public int getSinsetuFlg06() {
        return sinsetuFlg06;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグ-6を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSinsetuFlg06 新設中試験モードフラグ-6
     */
    public void setSinsetuFlg06(int newSinsetuFlg06) {
        sinsetuFlg06 = newSinsetuFlg06;
    }

    /**
     * <p>[概 要] 計測値-7を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値-7
     */
    public BigDecimal getKeisoku07() {
        return keisoku07;
    }

    /**
     * <p>[概 要] 計測値-7を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisoku07 計測値-7
     */
    public void setKeisoku07(BigDecimal newKeisoku07) {
        keisoku07 = newKeisoku07;
    }

    /**
     * <p>[概 要] 計測値エラーコード-7を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値エラーコード-7
     */
    public int getKeisokuErrCd07() {
        return keisokuErrCd07;
    }

    /**
     * <p>[概 要] 計測値エラーコード-7を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuErrCd07 計測値エラーコード-7
     */
    public void setKeisokuErrCd07(int newKeisokuErrCd07) {
        keisokuErrCd07 = newKeisokuErrCd07;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグ-7を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新設中試験モードフラグ-7
     */
    public int getSinsetuFlg07() {
        return sinsetuFlg07;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグ-7を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSinsetuFlg07 新設中試験モードフラグ-7
     */
    public void setSinsetuFlg07(int newSinsetuFlg07) {
        sinsetuFlg07 = newSinsetuFlg07;
    }

    /**
     * <p>[概 要] 計測値-8を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値-8
     */
    public BigDecimal getKeisoku08() {
        return keisoku08;
    }

    /**
     * <p>[概 要] 計測値-8を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisoku08 計測値-8
     */
    public void setKeisoku08(BigDecimal newKeisoku08) {
        keisoku08 = newKeisoku08;
    }

    /**
     * <p>[概 要] 計測値エラーコード-8を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値エラーコード-8
     */
    public int getKeisokuErrCd08() {
        return keisokuErrCd08;
    }

    /**
     * <p>[概 要] 計測値エラーコード-8を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuErrCd08 計測値エラーコード-8
     */
    public void setKeisokuErrCd08(int newKeisokuErrCd08) {
        keisokuErrCd08 = newKeisokuErrCd08;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグ-8を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新設中試験モードフラグ-8
     */
    public int getSinsetuFlg08() {
        return sinsetuFlg08;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグ-8を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSinsetuFlg08 新設中試験モードフラグ-8
     */
    public void setSinsetuFlg08(int newSinsetuFlg08) {
        sinsetuFlg08 = newSinsetuFlg08;
    }

    /**
     * <p>[概 要] 計測値-9を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値-9
     */
    public BigDecimal getKeisoku09() {
        return keisoku09;
    }

    /**
     * <p>[概 要] 計測値-9を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisoku09 計測値-9
     */
    public void setKeisoku09(BigDecimal newKeisoku09) {
        keisoku09 = newKeisoku09;
    }

    /**
     * <p>[概 要] 計測値エラーコード-9を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値エラーコード-9
     */
    public int getKeisokuErrCd09() {
        return keisokuErrCd09;
    }

    /**
     * <p>[概 要] 計測値エラーコード-9を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuErrCd09 計測値エラーコード-9
     */
    public void setKeisokuErrCd09(int newKeisokuErrCd09) {
        keisokuErrCd09 = newKeisokuErrCd09;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグ-9を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新設中試験モードフラグ-9
     */
    public int getSinsetuFlg09() {
        return sinsetuFlg09;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグ-9を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSinsetuFlg09 新設中試験モードフラグ-9
     */
    public void setSinsetuFlg09(int newSinsetuFlg09) {
        sinsetuFlg09 = newSinsetuFlg09;
    }

    /**
     * <p>[概 要] 計測値-10を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値-10
     */
    public BigDecimal getKeisoku10() {
        return keisoku10;
    }

    /**
     * <p>[概 要] 計測値-10を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisoku10 計測値-10
     */
    public void setKeisoku10(BigDecimal newKeisoku10) {
        keisoku10 = newKeisoku10;
    }

    /**
     * <p>[概 要] 計測値エラーコード-10を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値エラーコード-10
     */
    public int getKeisokuErrCd10() {
        return keisokuErrCd10;
    }

    /**
     * <p>[概 要] 計測値エラーコード-10を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuErrCd10 計測値エラーコード-10
     */
    public void setKeisokuErrCd10(int newKeisokuErrCd10) {
        keisokuErrCd10 = newKeisokuErrCd10;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグ-10を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新設中試験モードフラグ-10
     */
    public int getSinsetuFlg10() {
        return sinsetuFlg10;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグ-10を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSinsetuFlg10 新設中試験モードフラグ-10
     */
    public void setSinsetuFlg10(int newSinsetuFlg10) {
        sinsetuFlg10 = newSinsetuFlg10;
    }

    /**
     * <p>[概 要] 計測値-11を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値-11
     */
    public BigDecimal getKeisoku11() {
        return keisoku11;
    }

    /**
     * <p>[概 要] 計測値-11を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisoku11 計測値-11
     */
    public void setKeisoku11(BigDecimal newKeisoku11) {
        keisoku11 = newKeisoku11;
    }

    /**
     * <p>[概 要] 計測値エラーコード-11を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値エラーコード-11
     */
    public int getKeisokuErrCd11() {
        return keisokuErrCd11;
    }

    /**
     * <p>[概 要] 計測値エラーコード-11を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuErrCd11 計測値エラーコード-11
     */
    public void setKeisokuErrCd11(int newKeisokuErrCd11) {
        keisokuErrCd11 = newKeisokuErrCd11;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグ-11を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新設中試験モードフラグ-11
     */
    public int getSinsetuFlg11() {
        return sinsetuFlg11;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグ-11を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSinsetuFlg11 新設中試験モードフラグ-11
     */
    public void setSinsetuFlg11(int newSinsetuFlg11) {
        sinsetuFlg11 = newSinsetuFlg11;
    }

    /**
     * <p>[概 要] 計測値-12を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値-12
     */
    public BigDecimal getKeisoku12() {
        return keisoku12;
    }

    /**
     * <p>[概 要] 計測値-12を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisoku12 計測値-12
     */
    public void setKeisoku12(BigDecimal newKeisoku12) {
        keisoku12 = newKeisoku12;
    }

    /**
     * <p>[概 要] 計測値エラーコード-12を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値エラーコード-12
     */
    public int getKeisokuErrCd12() {
        return keisokuErrCd12;
    }

    /**
     * <p>[概 要] 計測値エラーコード-12を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuErrCd12 計測値エラーコード-12
     */
    public void setKeisokuErrCd12(int newKeisokuErrCd12) {
        keisokuErrCd12 = newKeisokuErrCd12;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグ-12を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新設中試験モードフラグ-12
     */
    public int getSinsetuFlg12() {
        return sinsetuFlg12;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグ-12を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSinsetuFlg12 新設中試験モードフラグ-12
     */
    public void setSinsetuFlg12(int newSinsetuFlg12) {
        sinsetuFlg12 = newSinsetuFlg12;
    }

    /**
     * <p>[概 要] 計測値-13を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値-13
     */
    public BigDecimal getKeisoku13() {
        return keisoku13;
    }

    /**
     * <p>[概 要] 計測値-13を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisoku13 計測値-13
     */
    public void setKeisoku13(BigDecimal newKeisoku13) {
        keisoku13 = newKeisoku13;
    }

    /**
     * <p>[概 要] 計測値エラーコード-13を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値エラーコード-13
     */
    public int getKeisokuErrCd13() {
        return keisokuErrCd13;
    }

    /**
     * <p>[概 要] 計測値エラーコード-13を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuErrCd13 計測値エラーコード-13
     */
    public void setKeisokuErrCd13(int newKeisokuErrCd13) {
        keisokuErrCd13 = newKeisokuErrCd13;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグ-13を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新設中試験モードフラグ-13
     */
    public int getSinsetuFlg13() {
        return sinsetuFlg13;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグ-13を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSinsetuFlg13 新設中試験モードフラグ-13
     */
    public void setSinsetuFlg13(int newSinsetuFlg13) {
        sinsetuFlg13 = newSinsetuFlg13;
    }

    /**
     * <p>[概 要] 計測値-14を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値-14
     */
    public BigDecimal getKeisoku14() {
        return keisoku14;
    }

    /**
     * <p>[概 要] 計測値-14を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisoku14 計測値-14
     */
    public void setKeisoku14(BigDecimal newKeisoku14) {
        keisoku14 = newKeisoku14;
    }

    /**
     * <p>[概 要] 計測値エラーコード-14を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値エラーコード-14
     */
    public int getKeisokuErrCd14() {
        return keisokuErrCd14;
    }

    /**
     * <p>[概 要] 計測値エラーコード-14を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuErrCd14 計測値エラーコード-14
     */
    public void setKeisokuErrCd14(int newKeisokuErrCd14) {
        keisokuErrCd14 = newKeisokuErrCd14;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグ-14を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新設中試験モードフラグ-14
     */
    public int getSinsetuFlg14() {
        return sinsetuFlg14;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグ-14を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSinsetuFlg14 新設中試験モードフラグ-14
     */
    public void setSinsetuFlg14(int newSinsetuFlg14) {
        sinsetuFlg14 = newSinsetuFlg14;
    }

    /**
     * <p>[概 要] 計測値-15を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値-15
     */
    public BigDecimal getKeisoku15() {
        return keisoku15;
    }

    /**
     * <p>[概 要] 計測値-15を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisoku15 計測値-15
     */
    public void setKeisoku15(BigDecimal newKeisoku15) {
        keisoku15 = newKeisoku15;
    }

    /**
     * <p>[概 要] 計測値エラーコード-15を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値エラーコード-15
     */
    public int getKeisokuErrCd15() {
        return keisokuErrCd15;
    }

    /**
     * <p>[概 要] 計測値エラーコード-15を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuErrCd15 計測値エラーコード-15
     */
    public void setKeisokuErrCd15(int newKeisokuErrCd15) {
        keisokuErrCd15 = newKeisokuErrCd15;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグ-15を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新設中試験モードフラグ-15
     */
    public int getSinsetuFlg15() {
        return sinsetuFlg15;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグ-15を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSinsetuFlg15 新設中試験モードフラグ-15
     */
    public void setSinsetuFlg15(int newSinsetuFlg15) {
        sinsetuFlg15 = newSinsetuFlg15;
    }

    /**
     * <p>[概 要] 計測値-16を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値-16
     */
    public BigDecimal getKeisoku16() {
        return keisoku16;
    }

    /**
     * <p>[概 要] 計測値-16を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisoku16 計測値-16
     */
    public void setKeisoku16(BigDecimal newKeisoku16) {
        keisoku16 = newKeisoku16;
    }

    /**
     * <p>[概 要] 計測値エラーコード-16を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値エラーコード-16
     */
    public int getKeisokuErrCd16() {
        return keisokuErrCd16;
    }

    /**
     * <p>[概 要] 計測値エラーコード-16を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuErrCd16 計測値エラーコード-16
     */
    public void setKeisokuErrCd16(int newKeisokuErrCd16) {
        keisokuErrCd16 = newKeisokuErrCd16;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグ-16を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新設中試験モードフラグ-16
     */
    public int getSinsetuFlg16() {
        return sinsetuFlg16;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグ-16を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSinsetuFlg16 新設中試験モードフラグ-16
     */
    public void setSinsetuFlg16(int newSinsetuFlg16) {
        sinsetuFlg16 = newSinsetuFlg16;
    }

    /**
     * <p>[概 要] 計測値-17を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値-17
     */
    public BigDecimal getKeisoku17() {
        return keisoku17;
    }

    /**
     * <p>[概 要] 計測値-17を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisoku17 計測値-17
     */
    public void setKeisoku17(BigDecimal newKeisoku17) {
        keisoku17 = newKeisoku17;
    }

    /**
     * <p>[概 要] 計測値エラーコード-17を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値エラーコード-17
     */
    public int getKeisokuErrCd17() {
        return keisokuErrCd17;
    }

    /**
     * <p>[概 要] 計測値エラーコード-17を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuErrCd17 計測値エラーコード-17
     */
    public void setKeisokuErrCd17(int newKeisokuErrCd17) {
        keisokuErrCd17 = newKeisokuErrCd17;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグ-17を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新設中試験モードフラグ-17
     */
    public int getSinsetuFlg17() {
        return sinsetuFlg17;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグ-17を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSinsetuFlg17 新設中試験モードフラグ-17
     */
    public void setSinsetuFlg17(int newSinsetuFlg17) {
        sinsetuFlg17 = newSinsetuFlg17;
    }

    /**
     * <p>[概 要] 計測値-18を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値-18
     */
    public BigDecimal getKeisoku18() {
        return keisoku18;
    }

    /**
     * <p>[概 要] 計測値-18を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisoku18 計測値-18
     */
    public void setKeisoku18(BigDecimal newKeisoku18) {
        keisoku18 = newKeisoku18;
    }

    /**
     * <p>[概 要] 計測値エラーコード-18を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値エラーコード-18
     */
    public int getKeisokuErrCd18() {
        return keisokuErrCd18;
    }

    /**
     * <p>[概 要] 計測値エラーコード-18を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuErrCd18 計測値エラーコード-18
     */
    public void setKeisokuErrCd18(int newKeisokuErrCd18) {
        keisokuErrCd18 = newKeisokuErrCd18;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグ-18を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新設中試験モードフラグ-18
     */
    public int getSinsetuFlg18() {
        return sinsetuFlg18;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグ-18を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSinsetuFlg18 新設中試験モードフラグ-18
     */
    public void setSinsetuFlg18(int newSinsetuFlg18) {
        sinsetuFlg18 = newSinsetuFlg18;
    }

    /**
     * <p>[概 要] 計測値-19を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値-19
     */
    public BigDecimal getKeisoku19() {
        return keisoku19;
    }

    /**
     * <p>[概 要] 計測値-19を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisoku19 計測値-19
     */
    public void setKeisoku19(BigDecimal newKeisoku19) {
        keisoku19 = newKeisoku19;
    }

    /**
     * <p>[概 要] 計測値エラーコード-19を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値エラーコード-19
     */
    public int getKeisokuErrCd19() {
        return keisokuErrCd19;
    }

    /**
     * <p>[概 要] 計測値エラーコード-19を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuErrCd19 計測値エラーコード-19
     */
    public void setKeisokuErrCd19(int newKeisokuErrCd19) {
        keisokuErrCd19 = newKeisokuErrCd19;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグ-19を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新設中試験モードフラグ-19
     */
    public int getSinsetuFlg19() {
        return sinsetuFlg19;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグ-19を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSinsetuFlg19 新設中試験モードフラグ-19
     */
    public void setSinsetuFlg19(int newSinsetuFlg19) {
        sinsetuFlg19 = newSinsetuFlg19;
    }

    /**
     * <p>[概 要] 計測値-20を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値-20
     */
    public BigDecimal getKeisoku20() {
        return keisoku20;
    }

    /**
     * <p>[概 要] 計測値-20を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisoku20 計測値-20
     */
    public void setKeisoku20(BigDecimal newKeisoku20) {
        keisoku20 = newKeisoku20;
    }

    /**
     * <p>[概 要] 計測値エラーコード-20を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値エラーコード-20
     */
    public int getKeisokuErrCd20() {
        return keisokuErrCd20;
    }

    /**
     * <p>[概 要] 計測値エラーコード-20を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuErrCd20 計測値エラーコード-20
     */
    public void setKeisokuErrCd20(int newKeisokuErrCd20) {
        keisokuErrCd20 = newKeisokuErrCd20;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグ-20を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新設中試験モードフラグ-20
     */
    public int getSinsetuFlg20() {
        return sinsetuFlg20;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグ-20を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSinsetuFlg20 新設中試験モードフラグ-20
     */
    public void setSinsetuFlg20(int newSinsetuFlg20) {
        sinsetuFlg20 = newSinsetuFlg20;
    }

    /**
     * <p>[概 要] 計測値-21を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値-21
     */
    public BigDecimal getKeisoku21() {
        return keisoku21;
    }

    /**
     * <p>[概 要] 計測値-21を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisoku21 計測値-21
     */
    public void setKeisoku21(BigDecimal newKeisoku21) {
        keisoku21 = newKeisoku21;
    }

    /**
     * <p>[概 要] 計測値エラーコード-21を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値エラーコード-21
     */
    public int getKeisokuErrCd21() {
        return keisokuErrCd21;
    }

    /**
     * <p>[概 要] 計測値エラーコード-21を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuErrCd21 計測値エラーコード-21
     */
    public void setKeisokuErrCd21(int newKeisokuErrCd21) {
        keisokuErrCd21 = newKeisokuErrCd21;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグ-21を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新設中試験モードフラグ-21
     */
    public int getSinsetuFlg21() {
        return sinsetuFlg21;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグ-21を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSinsetuFlg21 新設中試験モードフラグ-21
     */
    public void setSinsetuFlg21(int newSinsetuFlg21) {
        sinsetuFlg21 = newSinsetuFlg21;
    }

    /**
     * <p>[概 要] 計測値-22を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値-22
     */
    public BigDecimal getKeisoku22() {
        return keisoku22;
    }

    /**
     * <p>[概 要] 計測値-22を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisoku22 計測値-22
     */
    public void setKeisoku22(BigDecimal newKeisoku22) {
        keisoku22 = newKeisoku22;
    }

    /**
     * <p>[概 要] 計測値エラーコード-22を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値エラーコード-22
     */
    public int getKeisokuErrCd22() {
        return keisokuErrCd22;
    }

    /**
     * <p>[概 要] 計測値エラーコード-22を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuErrCd22 計測値エラーコード-22
     */
    public void setKeisokuErrCd22(int newKeisokuErrCd22) {
        keisokuErrCd22 = newKeisokuErrCd22;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグ-22を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新設中試験モードフラグ-22
     */
    public int getSinsetuFlg22() {
        return sinsetuFlg22;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグ-22を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSinsetuFlg22 新設中試験モードフラグ-22
     */
    public void setSinsetuFlg22(int newSinsetuFlg22) {
        sinsetuFlg22 = newSinsetuFlg22;
    }

    /**
     * <p>[概 要] 計測値-23を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値-23
     */
    public BigDecimal getKeisoku23() {
        return keisoku23;
    }

    /**
     * <p>[概 要] 計測値-23を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisoku23 計測値-23
     */
    public void setKeisoku23(BigDecimal newKeisoku23) {
        keisoku23 = newKeisoku23;
    }

    /**
     * <p>[概 要] 計測値エラーコード-23を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値エラーコード-23
     */
    public int getKeisokuErrCd23() {
        return keisokuErrCd23;
    }

    /**
     * <p>[概 要] 計測値エラーコード-23を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuErrCd23 計測値エラーコード-23
     */
    public void setKeisokuErrCd23(int newKeisokuErrCd23) {
        keisokuErrCd23 = newKeisokuErrCd23;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグ-23を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新設中試験モードフラグ-23
     */
    public int getSinsetuFlg23() {
        return sinsetuFlg23;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグ-23を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSinsetuFlg23 新設中試験モードフラグ-23
     */
    public void setSinsetuFlg23(int newSinsetuFlg23) {
        sinsetuFlg23 = newSinsetuFlg23;
    }

    /**
     * <p>[概 要] 最小値状態CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最小値状態CD
     */
    public int getMinYukoFlg() {
        return minYukoFlg;
    }

    /**
     * <p>[概 要] 最小値状態CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMinYukoFlg 最小値状態CD
     */
    public void setMinYukoFlg(int newMinYukoFlg) {
        minYukoFlg = newMinYukoFlg;
    }

    /**
     * <p>[概 要] 最小値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最小値
     */
    public BigDecimal getMin() {
        return min;
    }

    /**
     * <p>[概 要] 最小値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMin 最小値
     */
    public void setMin(BigDecimal newMin) {
        min = newMin;
    }

    /**
     * <p>[概 要] 最小値時分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最小値時分
     */
    public String getMinHm() {
        return minHm;
    }

    /**
     * <p>[概 要] 最小値時分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMinHm 最小値時分
     */
    public void setMinHm(String newMinHm) {
        minHm = newMinHm;
    }

    /**
     * <p>[概 要] 最大値状態CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最大値状態CD
     */
    public int getMaxYukoFlg() {
        return maxYukoFlg;
    }

    /**
     * <p>[概 要] 最大値状態CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMaxYukoFlg 最大値状態CD
     */
    public void setMaxYukoFlg(int newMaxYukoFlg) {
        maxYukoFlg = newMaxYukoFlg;
    }

    /**
     * <p>[概 要] 最大値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最大値
     */
    public BigDecimal getMax() {
        return max;
    }

    /**
     * <p>[概 要] 最大値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMax 最大値
     */
    public void setMax(BigDecimal newMax) {
        max = newMax;
    }

    /**
     * <p>[概 要] 最大値時分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最大値時分
     */
    public String getMaxHm() {
        return maxHm;
    }

    /**
     * <p>[概 要] 最大値時分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMaxHm 最大値時分
     */
    public void setMaxHm(String newMaxHm) {
        maxHm = newMaxHm;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append("billId = ");
        sb.append(billId);
        sb.append(", keisokuDtFrom = ");
        sb.append(keisokuDtFrom);
        sb.append(", nippoSakuinId = ");
        sb.append(nippoSakuinId);
        sb.append(", keisokuDt = ");
        sb.append(keisokuDt);
        sb.append(", keisoku00 = ");
        sb.append(keisoku00);
        sb.append(", keisokuErrCd00 = ");
        sb.append(keisokuErrCd00);
        sb.append(", sinsetuFlg00 = ");
        sb.append(sinsetuFlg00);
        sb.append(", keisoku01 = ");
        sb.append(keisoku01);
        sb.append(", keisokuErrCd01 = ");
        sb.append(keisokuErrCd01);
        sb.append(", sinsetuFlg01 = ");
        sb.append(sinsetuFlg01);
        sb.append(", keisoku02 = ");
        sb.append(keisoku02);
        sb.append(", keisokuErrCd02 = ");
        sb.append(keisokuErr2Cd02);
        sb.append(", sinsetuFlg02 = ");
        sb.append(sinsetuFlg02);
        sb.append(", keisoku03 = ");
        sb.append(keisoku03);
        sb.append(", keisokuErrCd03 = ");
        sb.append(keisokuErrCd03);
        sb.append(", sinsetuFlg03 = ");
        sb.append(sinsetuFlg03);
        sb.append(", keisoku04 = ");
        sb.append(keisoku04);
        sb.append(", keisokuErrCd04 = ");
        sb.append(keisokuErrCd04);
        sb.append(", sinsetuFlg04 = ");
        sb.append(sinsetuFlg04);
        sb.append(", keisoku05 = ");
        sb.append(keisoku05);
        sb.append(", keisokuErrCd05 = ");
        sb.append(keisokuErrCd05);
        sb.append(", sinsetuFlg05 = ");
        sb.append(sinsetuFlg05);
        sb.append(", keisoku06 = ");
        sb.append(keisoku06);
        sb.append(", keisokuErrCd06 = ");
        sb.append(keisokuErrCd06);
        sb.append(", sinsetuFlg06 = ");
        sb.append(sinsetuFlg06);
        sb.append(", keisoku07 = ");
        sb.append(keisoku07);
        sb.append(", keisokuErrCd07 = ");
        sb.append(keisokuErrCd07);
        sb.append(", sinsetuFlg07 = ");
        sb.append(sinsetuFlg07);
        sb.append(", keisoku08 = ");
        sb.append(keisoku08);
        sb.append(", keisokuErrCd08 = ");
        sb.append(keisokuErrCd08);
        sb.append(", sinsetuFlg08 = ");
        sb.append(sinsetuFlg08);
        sb.append(", keisoku09 = ");
        sb.append(keisoku09);
        sb.append(", keisokuErrCd09 = ");
        sb.append(keisokuErrCd09);
        sb.append(", sinsetuFlg09 = ");
        sb.append(sinsetuFlg09);
        sb.append(", keisoku10 = ");
        sb.append(keisoku10);
        sb.append(", keisokuErrCd10 = ");
        sb.append(keisokuErrCd10);
        sb.append(", sinsetuFlg10 = ");
        sb.append(sinsetuFlg10);
        sb.append(", keisoku11 = ");
        sb.append(keisoku11);
        sb.append(", keisokuErrCd11 = ");
        sb.append(keisokuErrCd11);
        sb.append(", sinsetuFlg11 = ");
        sb.append(sinsetuFlg11);
        sb.append(", keisoku12 = ");
        sb.append(keisoku12);
        sb.append(", keisokuErrCd12 = ");
        sb.append(keisokuErrCd12);
        sb.append(", sinsetuFlg12 = ");
        sb.append(sinsetuFlg12);
        sb.append(", keisoku13 = ");
        sb.append(keisoku13);
        sb.append(", keisokuErrCd13 = ");
        sb.append(keisokuErrCd13);
        sb.append(", sinsetuFlg13 = ");
        sb.append(sinsetuFlg13);
        sb.append(", keisoku14 = ");
        sb.append(keisoku14);
        sb.append(", keisokuErrCd14 = ");
        sb.append(keisokuErrCd14);
        sb.append(", sinsetuFlg14 = ");
        sb.append(sinsetuFlg14);
        sb.append(", keisoku15 = ");
        sb.append(keisoku15);
        sb.append(", keisokuErrCd15 = ");
        sb.append(keisokuErrCd15);
        sb.append(", sinsetuFlg15 = ");
        sb.append(sinsetuFlg15);
        sb.append(", keisoku16 = ");
        sb.append(keisoku16);
        sb.append(", keisokuErrCd16 = ");
        sb.append(keisokuErrCd16);
        sb.append(", sinsetuFlg16 = ");
        sb.append(sinsetuFlg16);
        sb.append(", keisoku17 = ");
        sb.append(keisoku17);
        sb.append(", keisokuErrCd17 = ");
        sb.append(keisokuErrCd17);
        sb.append(", sinsetuFlg17 = ");
        sb.append(sinsetuFlg17);
        sb.append(", keisoku18 = ");
        sb.append(keisoku18);
        sb.append(", keisokuErrCd18 = ");
        sb.append(keisokuErrCd18);
        sb.append(", sinsetuFlg18 = ");
        sb.append(sinsetuFlg18);
        sb.append(", keisoku19 = ");
        sb.append(keisoku19);
        sb.append(", keisokuErrCd19 = ");
        sb.append(keisokuErrCd19);
        sb.append(", sinsetuFlg19 = ");
        sb.append(sinsetuFlg19);
        sb.append(", keisoku20 = ");
        sb.append(keisoku20);
        sb.append(", keisokuErrCd20 = ");
        sb.append(keisokuErrCd20);
        sb.append(", sinsetuFlg20 = ");
        sb.append(sinsetuFlg20);
        sb.append(", keisoku21 = ");
        sb.append(keisoku21);
        sb.append(", keisokuErrCd21 = ");
        sb.append(keisokuErrCd21);
        sb.append(", sinsetuFlg21 = ");
        sb.append(sinsetuFlg21);
        sb.append(", keisoku22 = ");
        sb.append(keisoku22);
        sb.append(", keisokuErrCd22 = ");
        sb.append(keisokuErrCd22);
        sb.append(", sinsetuFlg22 = ");
        sb.append(sinsetuFlg22);
        sb.append(", keisoku23 = ");
        sb.append(keisoku23);
        sb.append(", keisokuErrCd23 = ");
        sb.append(keisokuErrCd23);
        sb.append(", sinsetuFlg23 = ");
        sb.append(sinsetuFlg23);
        sb.append(", minYukoFlg = ");
        sb.append(minYukoFlg);
        sb.append(", min = ");
        sb.append(min);
        sb.append(", minHm = ");
        sb.append(minHm);
        sb.append(", maxYukoFlg = ");
        sb.append(maxYukoFlg);
        sb.append(", max = ");
        sb.append(max);
        sb.append(", maxHm = ");
        sb.append(maxHm);
        return sb.toString();
    }
}

/*
 * $Log: DayReptInfoRecGetBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

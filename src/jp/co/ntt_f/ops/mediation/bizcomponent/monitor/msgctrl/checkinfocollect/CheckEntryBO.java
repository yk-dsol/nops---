package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.checkinfocollect;

import java.sql.Timestamp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 診断登録格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田中 謙司
 */
class CheckEntryBO implements IBusinessObject {


    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CheckEntryBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 診断IDです。
     */
    private long sindanId = NullValueConstants.LONG_NULL;

    /**
     * ブロック支店CDです。
     */
    private int sitenCd = NullValueConstants.INT_NULL;

    /**
     * ブロック支店履歴IDです。
     */
    private long sitenRid = NullValueConstants.LONG_NULL;

    /**
     * 県域支店CDです。
     */
    private int eigyoCd = NullValueConstants.INT_NULL;

    /**
     * 県域支店履歴IDです。
     */
    private long eigyoRid = NullValueConstants.LONG_NULL;

    /**
     * サービスセンタCDです。
     */
    private int scCd = NullValueConstants.INT_NULL;

    /**
     * サービスセンタ履歴IDです。
     */
    private long scRid = NullValueConstants.LONG_NULL;

    /**
     * ビルIDです。
     */
    private String billId;

    /**
     * ビル履歴IDです。
     */
    private long billRid = NullValueConstants.LONG_NULL;

    /**
     * 設置フロアCDです。
     */
    private int floorCd = NullValueConstants.INT_NULL;

    /**
     * 設置フロア名称です。
     */
    private String floorNm;

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * 監視装置履歴IDです。
     */
    private long ksouchiRid = NullValueConstants.LONG_NULL;

    /**
     * 資産管理会社履歴ID(ビル)です。
     */
    private long sisnkaiBkRid = NullValueConstants.LONG_NULL;

    /**
     * 資産管理会社履歴ID(装置)です。
     */
    private long sisnkaiSoRid = NullValueConstants.LONG_NULL;

    /**
     * 資産管理事業所履歴IDです。
     */
    private long sisnjgshRid = NullValueConstants.LONG_NULL;

    /**
     * 診断情報取得日時です。
     */
    private Timestamp sindanSyuMdt;

    /**
     * 遠隔試験管理IDです。
     */
    private long ensknId = NullValueConstants.LONG_NULL;

    /**
     * RE･UA番号です。
     */
    private int reUaNo = NullValueConstants.INT_NULL;

    /**
     * シリアルチャネル番号です。
     */
    private int serialChNo = NullValueConstants.INT_NULL;

    /**
     * 予備です。
     */
    private String yobi;

    /**
     * 時計情報です。
     */
    private Timestamp time;

    /**
     * 処理番号です。
     */
    private String shoriNo;

    /**
     * テキスト管理番号です。
     */
    private int textNo = NullValueConstants.INT_NULL;

    /**
     * 継続フラグです。
     */
    private int kizokuFlg = NullValueConstants.INT_NULL;

    /**
     * 識別フラグです。
     */
    private int sikibetuFlg = NullValueConstants.INT_NULL;

    /**
     * 診断情報1です。
     */
    private String sindan1;

    /**
     * 診断情報2です。
     */
    private String sindan2;

    /**
     * 診断グループ識別です。
     */
    private String shindanG;

    /**
     * 装置番号です。
     */
    private String souchiNo;

    /**
     * 結果です。
     */
    private String kekka;

    /**
     * エラーCDです。
     */
    private String errorCd;

    /**
     * 子監視装置IDです。
     */
    private String koSotiId = null;

    /**
     * 子監視装置履歴IDです。
     */
    private long koSotiRid = NullValueConstants.LONG_NULL;

    /**
     * レコード更新日時です。
     */
    private Timestamp recTimestamp;

    /**
     * レコード更新者です。
     */
    private String recUpdateId;

    /**
     * 処理区分です。
     */
    private int shoriKbn = NullValueConstants.INT_NULL;

    /**
     * SQL（WHERE句異常更新用）です。
     */
    public static final int SQL_NGUPD = 1;

    /**
     * SQL（WHERE句正常更新用）です。
     */
    public static final int SQL_OKUPD = 2;

    /**
     * SQL（WHERE句MURE異常更新用）です。
     */
    public static final int SQL_MURENGUPD = 3;

    /**
     * SQL（NG電文用）です。
     */
    public static final int SQL_NG = 4;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CheckEntryBO() {

    }

    /**
     * <p>[概 要] 診断IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 診断ID
     */
    public long getSindanId() {
        return sindanId;
    }

    /**
     * <p>[概 要] 診断IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSindanId 診断ID
     */
    public void setSindanId(long newSindanId) {
        sindanId = newSindanId;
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
     * <p>[概 要] ブロック支店履歴IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店履歴ID
     */
    public long getSitenRid() {
        return sitenRid;
    }

    /**
     * <p>[概 要] ブロック支店履歴IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenRid ブロック支店履歴ID
     */
    public void setSitenRid(long newSitenRid) {
        sitenRid = newSitenRid;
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
     * <p>[概 要] 県域支店履歴IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店履歴ID
     */
    public long getEigyoRid() {
        return eigyoRid;
    }

    /**
     * <p>[概 要] 県域支店履歴IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoRid 県域支店履歴ID
     */
    public void setEigyoRid(long newEigyoRid) {
        eigyoRid = newEigyoRid;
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
     * <p>[概 要] サービスセンタ履歴IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタ履歴ID
     */
    public long getScRid() {
        return scRid;
    }

    /**
     * <p>[概 要] サービスセンタ履歴IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScRid サービスセンタ履歴ID
     */
    public void setScRid(long newScRid) {
        scRid = newScRid;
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
     * <p>[概 要] ビル履歴IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル履歴ID
     */
    public long getBillRid() {
        return billRid;
    }

    /**
     * <p>[概 要] ビル履歴IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillRid ビル履歴ID
     */
    public void setBillRid(long newBillRid) {
        billRid = newBillRid;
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
     * <p>[概 要] 監視装置履歴IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置履歴ID
     */
    public long getKsouchiRid() {
        return ksouchiRid;
    }

    /**
     * <p>[概 要] 監視装置履歴IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKsouchiRid 監視装置履歴ID
     */
    public void setKsouchiRid(long newKsouchiRid) {
        ksouchiRid = newKsouchiRid;
    }

    /**
     * <p>[概 要] 資産管理会社履歴ID(ビル)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社履歴ID(ビル)
     */
    public long getSisnkaiBkRid() {
        return sisnkaiBkRid;
    }

    /**
     * <p>[概 要] 資産管理会社履歴ID(ビル)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiBkRid 資産管理会社履歴ID(ビル)
     */
    public void setSisnkaiBkRid(long newSisnkaiBkRid) {
        sisnkaiBkRid = newSisnkaiBkRid;
    }

    /**
     * <p>[概 要] 資産管理会社履歴ID(装置)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社履歴ID(装置)
     */
    public long getSisnkaiSoRid() {
        return sisnkaiSoRid;
    }

    /**
     * <p>[概 要] 資産管理会社履歴ID(装置)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiSoRid 資産管理会社履歴ID(装置)
     */
    public void setSisnkaiSoRid(long newSisnkaiSoRid) {
        sisnkaiSoRid = newSisnkaiSoRid;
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
     * <p>[概 要] 資産管理事業所履歴IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjgshRid 資産管理事業所履歴ID
     */
    public void setSisnjgshRid(long newSisnjgshRid) {
        sisnjgshRid = newSisnjgshRid;
    }

    /**
     * <p>[概 要] 診断情報取得日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 診断情報取得日時
     */
    public Timestamp getSindanSyuMdt() {
        return sindanSyuMdt;
    }

    /**
     * <p>[概 要] 診断情報取得日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSindanSyuMdt 診断情報取得日時
     */
    public void setSindanSyuMdt(Timestamp newSindanSyuMdt) {
        sindanSyuMdt = newSindanSyuMdt;
    }

    /**
     * <p>[概 要] 遠隔試験管理IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遠隔試験管理ID
     */
    public long getEnsknId() {
        return ensknId;
    }

    /**
     * <p>[概 要] 遠隔試験管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEnsknId 遠隔試験管理ID
     */
    public void setEnsknId(long newEnsknId) {
        ensknId = newEnsknId;
    }

    /**
     * <p>[概 要] RE･UA番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return RE･UA番号
     */
    public int getReUaNo() {
        return reUaNo;
    }

    /**
     * <p>[概 要] RE･UA番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReUaNo RE･UA番号
     */
    public void setReUaNo(int newReUaNo) {
        reUaNo = newReUaNo;
    }

    /**
     * <p>[概 要] シリアルチャネル番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return シリアルチャネル番号
     */
    public int getSerialChNo() {
        return serialChNo;
    }

    /**
     * <p>[概 要] シリアルチャネル番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSerialChNo シリアルチャネル番号
     */
    public void setSerialChNo(int newSerialChNo) {
        serialChNo = newSerialChNo;
    }

    /**
     * <p>[概 要] 予備を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 予備
     */
    public String getYobi() {
        return yobi;
    }

    /**
     * <p>[概 要] 予備を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYobi 予備
     */
    public void setYobi(String newYobi) {
        yobi = newYobi;
    }

    /**
     * <p>[概 要] 時計情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時計情報
     */
    public Timestamp getTime() {
        return time;
    }

    /**
     * <p>[概 要] 時計情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTime 時計情報
     */
    public void setTime(Timestamp newTime) {
        time = newTime;
    }

    /**
     * <p>[概 要] 処理番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理番号
     */
    public String getShoriNo() {
        return shoriNo;
    }

    /**
     * <p>[概 要] 処理番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newShoriNo 処理番号
     */
    public void setShoriNo(String newShoriNo) {
        shoriNo = newShoriNo;
    }

    /**
     * <p>[概 要] テキスト管理番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テキスト管理番号
     */
    public int getTextNo() {
        return textNo;
    }

    /**
     * <p>[概 要] テキスト管理番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTextNo テキスト管理番号
     */
    public void setTextNo(int newTextNo) {
        textNo = newTextNo;
    }

    /**
     * <p>[概 要] 継続フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 継続フラグ
     */
    public int getKizokuFlg() {
        return kizokuFlg;
    }

    /**
     * <p>[概 要] 継続フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKizokuFlg 継続フラグ
     */
    public void setKizokuFlg(int newKizokuFlg) {
        kizokuFlg = newKizokuFlg;
    }

    /**
     * <p>[概 要] 識別フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 識別フラグ
     */
    public int getSikibetuFlg() {
        return sikibetuFlg;
    }

    /**
     * <p>[概 要] 識別フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSikibetuFlg 識別フラグ
     */
    public void setSikibetuFlg(int newSikibetuFlg) {
        sikibetuFlg = newSikibetuFlg;
    }

    /**
     * <p>[概 要] 診断情報1を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 診断情報1
     */
    public String getSindan1() {
        return sindan1;
    }

    /**
     * <p>[概 要] 診断情報1を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSindan1 診断情報1
     */
    public void setSindan1(String newSindan1) {
        sindan1 = newSindan1;
    }

    /**
     * <p>[概 要] 診断情報2を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 診断情報2
     */
    public String getSindan2() {
        return sindan2;
    }

    /**
     * <p>[概 要] 診断情報2を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSindan2 診断情報2
     */
    public void setSindan2(String newSindan2) {
        sindan2 = newSindan2;
    }

    /**
     * <p>[概 要] 診断グループ識別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 診断グループ識別
     */
    public String getShindanG() {
        return shindanG;
    }

    /**
     * <p>[概 要] 診断グループ識別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newShindanG 診断グループ識別
     */
    public void setShindanG(String newShindanG) {
        shindanG = newShindanG;
    }

    /**
     * <p>[概 要] 装置番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置番号
     */
    public String getSouchiNo() {
        return souchiNo;
    }

    /**
     * <p>[概 要] 装置番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSouchiNo 装置番号
     */
    public void setSouchiNo(String newSouchiNo) {
        souchiNo = newSouchiNo;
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
     * <p>[概 要] エラーCDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エラーCD
     */
    public String getErrorCd() {
        return errorCd;
    }

    /**
     * <p>[概 要] エラーCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newErrorCd エラーCD
     */
    public void setErrorCd(String newErrorCd) {
        errorCd = newErrorCd;
    }

    /**
     * <p>[概 要] 子監視装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 子監視装置ID
     */
    public String getKoSotiId() {
        return koSotiId;
    }

    /**
     * <p>[概 要] 子監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKoSotiId 子監視装置ID
     */
    public void setKoSotiId(String newKoSotiId) {
        koSotiId = newKoSotiId;
    }

    /**
     * <p>[概 要] 子監視装置履歴IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 子監視装置履歴ID
     */
    public long getKoSotiRid() {
        return koSotiRid;
    }

    /**
     * <p>[概 要] 子監視装置履歴IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKoSotiRid 子監視装置履歴ID
     */
    public void setKoSotiRid(long newKoSotiRid) {
        koSotiRid = newKoSotiRid;
    }

    /**
     * <p>[概 要] レコード更新日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return レコード更新日時
     */
    public Timestamp getRecTimestamp() {
        return recTimestamp;
    }

    /**
     * <p>[概 要] レコード更新日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRecTimestamp レコード更新日時
     */
    public void setRecTimestamp(Timestamp newRecTimestamp) {
        recTimestamp = newRecTimestamp;
    }

    /**
     * <p>[概 要] レコード更新者を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return レコード更新者
     */
    public String getRecUpdateId() {
        return recUpdateId;
    }

    /**
     * <p>[概 要] レコード更新者を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRecUpdateId レコード更新者
     */
    public void setRecUpdateId(String newRecUpdateId) {
        recUpdateId = newRecUpdateId;
    }

    /**
     * <p>[概 要] 処理区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理区分
     */
    public int getShoriKbn() {
        return shoriKbn;
    }

    /**
     * <p>[概 要] 処理区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newShoriKbn 処理区分
     */
    public void setShoriKbn(int newShoriKbn) {
        shoriKbn = newShoriKbn;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("shoriKbn = ");
        sb.append(shoriKbn);
        sb.append("sindanId = ");
        sb.append(sindanId);
        sb.append(", sitenCd = ");
        sb.append(sitenCd);
        sb.append(", sitenRid = ");
        sb.append(sitenRid);
        sb.append(", eigyoCd = ");
        sb.append(eigyoCd);
        sb.append(", eigyoRid = ");
        sb.append(eigyoRid);
        sb.append(", scCd = ");
        sb.append(scCd);
        sb.append(", scRid = ");
        sb.append(scRid);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", billRid = ");
        sb.append(billRid);
        sb.append(", floorCd = ");
        sb.append(floorCd);
        sb.append(", floorNm = ");
        sb.append(floorNm);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", ksouchiRid = ");
        sb.append(ksouchiRid);
        sb.append(", sisnkaiBkRid = ");
        sb.append(sisnkaiBkRid);
        sb.append(", sisnkaiSoRid = ");
        sb.append(sisnkaiSoRid);
        sb.append(", sisnjgshRid = ");
        sb.append(sisnjgshRid);
        sb.append(", sindanSyuMdt = ");
        sb.append(sindanSyuMdt);
        sb.append(", ensknId = ");
        sb.append(ensknId);
        sb.append(", reUaNo = ");
        sb.append(reUaNo);
        sb.append(", serialChNo = ");
        sb.append(serialChNo);
        sb.append(", yobi = ");
        sb.append(yobi);
        sb.append(", time = ");
        sb.append(time);
        sb.append(", shoriNo = ");
        sb.append(shoriNo);
        sb.append(", textNo = ");
        sb.append(textNo);
        sb.append(", kizokuFlg = ");
        sb.append(kizokuFlg);
        sb.append(", sikibetuFlg = ");
        sb.append(sikibetuFlg);
        sb.append(", sindan1 = ");
        sb.append(sindan1);
        sb.append(", sindan2 = ");
        sb.append(sindan2);
        sb.append(", shindanG = ");
        sb.append(shindanG);
        sb.append(", souchiNo = ");
        sb.append(souchiNo);
        sb.append(", kekka = ");
        sb.append(kekka);
        sb.append(", errorCd = ");
        sb.append(errorCd);
        sb.append(", koSotiId = ");
        sb.append(koSotiId);
        sb.append(", koSotiRid = ");
        sb.append(koSotiRid);
        sb.append(", recTimestamp = ");
        sb.append(recTimestamp);
        sb.append(", recUpdateId = ");
        sb.append(recUpdateId);

        return sb.toString();

    }
}

/*
 * $Log: CheckEntryBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

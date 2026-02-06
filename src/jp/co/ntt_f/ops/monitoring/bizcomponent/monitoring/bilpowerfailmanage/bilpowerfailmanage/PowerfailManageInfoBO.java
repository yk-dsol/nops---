package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.bilpowerfailmanage.bilpowerfailmanage;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import java.sql.Timestamp;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ビル停電管理En情報用です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] Insert、UpDate、Selectにて共通的に使用します</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/1/18 v2_2-18 新規
 * <p>[履 歴] 2007/2/28 CW22-0052SI 修正</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/1/18　大久保彰  初版
 * @author 2007/2/28 大久保彰 CW22-0052SI 修正
**/
public final class PowerfailManageInfoBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailManageInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ビルID です。
     */
    private String billId = null;

    /**
     * 監視装置ID です。
     */
    private String sotiId = null;

    /**
     * 初回発生警報ID です。
     */
    private long syoTKeihoHatId = NullValueConstants.LONG_NULL;

    /**
     * 初回発生日時 です。
     */
    private Timestamp syoTKeihoHatDt = null;

    /**
     * 初回発生日時識別 です。
     */
    private int syoTKeihoHatDtSbt = NullValueConstants.INT_NULL;

    /**
     * 初回発生確認日時 です。
     */
    private Timestamp syoTKeihoHatKakuDt = null;

    /**
     * 初回復旧警報ID です。
     */
    private long syoTKeihoFukId = NullValueConstants.LONG_NULL;

    /**
     * 初回復旧確認日時 です。
     */
    private Timestamp syoTKeihoFukKakuDt = null;

    /**
     * 停電回数 です。
     */
    private int tidenNum = NullValueConstants.INT_NULL;

    /**
     * 最新発生警報ID です。
     */
    private long saiTKeihoHatId = NullValueConstants.LONG_NULL;

    /**
     * 最新発生日時 です。
     */
    private Timestamp saiTKeihoHatDt = null;

    /**
     * 最新発生日時識別 です。
     */
    private int saiTKeihoHatDTSbt = NullValueConstants.INT_NULL;

    /**
     * 最新発生確認日時 です。
     */
    private Timestamp saiTKeihoHatKakuDt = null;

    /**
     * 最新復旧警報ID です。
     */
    private long saiTKeihoFukId = NullValueConstants.LONG_NULL;

    /**
     * 最新復旧日時 です。
     */
    private Timestamp saiTKeihoFukDt = null;

    /**
     * 最新復旧日時識別 です。
     */
    private int saiTKeihoFukDtSbt = NullValueConstants.INT_NULL;

    /**
     * 最新復旧確認日時 です。
     */
    private Timestamp saiTKeihoFukKakuDt = null;

    /**
     * 累積経過秒 です。
     */
    private int totalSec = NullValueConstants.INT_NULL;

    /**
     * 累積日時識別 です。
     */
    private int totalDtSbt = NullValueConstants.INT_NULL;

    /**
     * レコード更新者です。
     */
    private String recUpdateId = null;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public PowerfailManageInfoBO() {
    }

    /**
     * <p>[概 要] ビルID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルID
     */
    public String getBillId() {
        return billId;
    }

    /**
     * <p>[概 要] ビルID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルID
     */
    public void setBillId(String newBillId) {
        billId = newBillId;
    }

    /**
     * <p>[概 要] 監視装置ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ID
     */
    public String getSotiId() {
        return sotiId;
    }

    /**
     * <p>[概 要] 監視装置ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ID
     */
    public void setSotiId(String newSotiId) {
        sotiId = newSotiId;
    }

    /**
     * <p>[概 要] 初回発生警報ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初回発生警報ID
     */
    public long getSyoTKeihoHatId() {
        return syoTKeihoHatId;
    }

    /**
     * <p>[概 要] 初回発生警報ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSyoTKeihoHatId 初回発生警報ID
     */
    public void setSyoTKeihoHatId(long newSyoTKeihoHatId) {
        syoTKeihoHatId = newSyoTKeihoHatId;
    }

    /**
     * <p>[概 要] 初回発生日時 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初回発生日時
     */
    public Timestamp getSyoTKeihoHatDt() {
        return syoTKeihoHatDt;
    }

    /**
     * <p>[概 要] 初回発生日時 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSaiTKeihoHatDt 初回発生日時
     */
    public void setSyoTKeihoHatDt(Timestamp newSaiTKeihoHatDt) {
        syoTKeihoHatDt = newSaiTKeihoHatDt;
    }

    /**
     * <p>[概 要] 初回発生確認識別 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初回発生確認識別
     */
    public int getSyoTKeihoHatDtSbt() {
        return syoTKeihoHatDtSbt;
    }

    /**
     * <p>[概 要] 初回発生確認識別 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSyoTKeihoHatDtSbt 初回発生確認識別
     */
    public void setSyoTKeihoHatDtSbt(int newSyoTKeihoHatDtSbt) {
        syoTKeihoHatDtSbt = newSyoTKeihoHatDtSbt;
    }

    /**
     * <p>[概 要] 初回発生確認日時 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初回発生確認日時
     */
    public Timestamp getSyoTKeihoHatKakuDt() {
        return syoTKeihoHatKakuDt;
    }

    /**
     * <p>[概 要] 初回発生確認日時 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSaiTKeihoHatKakuDt 初回発生確認日時
     */
    public void setSyoTKeihoHatKakuDt(Timestamp newSaiTKeihoHatKakuDt) {
        syoTKeihoHatKakuDt = newSaiTKeihoHatKakuDt;
    }

    /**
     * <p>[概 要] 初回復旧警報ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初回復旧警報ID
     */
    public long getSyoTKeihoFukId() {
        return syoTKeihoFukId;
    }

    /**
     * <p>[概 要] 初回復旧警報ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSyoTKeihoFukId 初回復旧警報ID
     */
    public void setSyoTKeihoFukId(long newSyoTKeihoFukId) {
        syoTKeihoFukId = newSyoTKeihoFukId;
    }

    /**
     * <p>[概 要] 初回復旧警報確認日時 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初回復旧警報確認日時
     */
    public Timestamp getSyoTKeihoFukKakuDt() {
        return syoTKeihoFukKakuDt;
    }

    /**
     * <p>[概 要] 初回復旧警報確認日時 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSyoTKeihoFukKakuDt 初回復旧警報確認日時
     */
    public void setSyoTKeihoFukKakuDt(Timestamp newSyoTKeihoFukKakuDt) {
        syoTKeihoFukKakuDt = newSyoTKeihoFukKakuDt;
    }

    /**
     * <p>[概 要] 停電回数 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電回数
     */
    public int getTidenNum() {
        return tidenNum;
    }

    /**
     * <p>[概 要] 停電回数 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTidenNum 停電回数
     */
    public void setTidenNum(int newTidenNum) {
        tidenNum = newTidenNum;
    }

    /**
     * <p>[概 要] 最新発生警報ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新発生警報ID
     */
    public long getSaiTKeihoHatId() {
        return saiTKeihoHatId;
    }

    /**
     * <p>[概 要] 最新発生警報ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSaiTKeihoHatId 最新発生警報ID
     */
    public void setSaiTKeihoHatId(long newSaiTKeihoHatId) {
        saiTKeihoHatId = newSaiTKeihoHatId;
    }

    /**
     * <p>[概 要] 最新発生日時 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新発生警報日時
     */
    public Timestamp getSaiTKeihoHatDt() {
        return saiTKeihoHatDt;
    }

    /**
     * <p>[概 要] 最新発生日時 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSaiTKeihoHatDt 最新発生日時
     */
    public void setSaiTKeihoHatDt(Timestamp newSaiTKeihoHatDt) {
        saiTKeihoHatDt = newSaiTKeihoHatDt;
    }

    /**
     * <p>[概 要] 最新発生日時識別 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新発生日時識別
     */
    public int getSaiTKeihoHatDtSbt() {
        return saiTKeihoHatDTSbt;
    }

    /**
     * <p>[概 要] 最新発生日時識別 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSaiTKeihoHatDTSbt 最新発生日時識別
     */
    public void setSaiTKeihoHatDTSbt(int newSaiTKeihoHatDTSbt) {
        saiTKeihoHatDTSbt = newSaiTKeihoHatDTSbt;
    }

    /**
     * <p>[概 要] 最新発生確認日時 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新発生確認日時
     */
    public Timestamp getSaiTKeihoHatKakuDt() {
        return saiTKeihoHatKakuDt;
    }

    /**
     * <p>[概 要] 最新発生確認日時 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSaiTKeihoHatKakuDt 最新発生確認日時
     */
    public void setSaiTKeihoHatKakuDt(Timestamp newSaiTKeihoHatKakuDt) {
        saiTKeihoHatKakuDt = newSaiTKeihoHatKakuDt;
    }

    /**
     * <p>[概 要] 最新復旧警報ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新復旧警報ID
     */
    public long getSaiTKeihoFukId() {
        return saiTKeihoFukId;
    }

    /**
     * <p>[概 要] 最新復旧警報ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSaiTKeihoFukId 最新復旧警報ID
     */
    public void setSaiTKeihoFukId(long newSaiTKeihoFukId) {
        saiTKeihoFukId = newSaiTKeihoFukId;
    }

    /**
     * <p>[概 要] 最新復旧日時 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新復旧日時
     */
    public Timestamp getSaiTKeihoFukDt() {
        return saiTKeihoFukDt;
    }

    /**
     * <p>[概 要] 最新復旧日時 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSaiTKeihoFukDt 最新復旧日時
     */
    public void setSaiTKeihoFukDt(Timestamp newSaiTKeihoFukDt) {
        saiTKeihoFukDt = newSaiTKeihoFukDt;
    }

    /**
     * <p>[概 要] 最新復旧識別 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新復旧識別
     */
    public int getSaiTKeihoFukDtSbt() {
        return saiTKeihoFukDtSbt;
    }

    /**
     * <p>[概 要] 最新復旧識別 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSaiTKeihoFukDtSbt 最新復旧識別
     */
    public void setSaiTKeihoFukDtSbt(int newSaiTKeihoFukDtSbt) {
        saiTKeihoFukDtSbt = newSaiTKeihoFukDtSbt;
    }

    /**
     * <p>[概 要] 最新復旧確認日時 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新復旧確認日時
     */
    public Timestamp getSaiTKeihoFukKakuDt() {
        return saiTKeihoFukKakuDt;
    }

    /**
     * <p>[概 要] 最新復旧確認日時 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSaiTKeihoFukKakuDt 最新復旧確認日時
     */
    public void setSaiTKeihoFukKakuDt(Timestamp newSaiTKeihoFukKakuDt) {
        saiTKeihoFukKakuDt = newSaiTKeihoFukKakuDt;
    }

    /**
     * <p>[概 要] 累積経過秒 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 累積経過秒
     */
    public int getTotalSec() {
        return totalSec;
    }

    /**
     * <p>[概 要] 累積経過秒 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTotalSec 累積経過秒
     */
    public void setTotalSec(int newTotalSec) {
        totalSec = newTotalSec;
    }

    /**
     * <p>[概 要] 累積日時識別 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTotalDtSbt 累積日時識別
     */
    public void setTotalDtSbt(int newTotalDtSbt) {
        totalDtSbt = newTotalDtSbt;
    }

    /**
     * <p>[概 要] 累積日時識別 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 累積日時識別
     */
    public int getTotalDtSbt() {
        return totalDtSbt;
    }

    /**
     * <p>[概 要] レコード更新者を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return レコード更新者
     */
    public String getgetRecUpdateId() {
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
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("{");
        // CW22-0052SI 変更 開始
        //sb.append("saiTKeihoHatId = ");
        //sb.append(saiTKeihoHatId);
        //sb.append(", saiTKeihoHatDT = ");
        //sb.append(saiTKeihoHatDt);
        //sb.append(", saiTKeihoHatDT = ");
        //sb.append(saiTKeihoHatDt);
        //sb.append("saiTKeihoHatKakuDt = ");
        //sb.append(saiTKeihoHatKakuDt);
        sb.append("syoTKeihoHatId = ");
        sb.append(syoTKeihoHatId);
        sb.append(", syoTKeihoHatDT = ");
        sb.append(syoTKeihoHatDt);
        sb.append(", syoTKeihoHatDtSbt = ");
        sb.append(syoTKeihoHatDtSbt);
        sb.append(", syoTKeihoHatKakuDt = ");
        sb.append(syoTKeihoHatKakuDt);
        // CW22-0052SI 変更 終了
        sb.append(", syoTKeihoFukId = ");
        sb.append(syoTKeihoFukId);
        sb.append(", syoTKeihoFukKakuDt = ");
        sb.append(syoTKeihoFukKakuDt);
        sb.append(", tidenNum = ");
        sb.append(tidenNum);
        sb.append(", saiTKeihoHatId = ");
        sb.append(saiTKeihoHatId);
        sb.append(", saiTKeihoHatDt = ");
        sb.append(saiTKeihoHatDt);
        sb.append(", saiTKeihoHatDTSbt = ");
        sb.append(saiTKeihoHatDTSbt);
        sb.append(", saiTKeihoHatKakuDt = ");
        sb.append(saiTKeihoHatKakuDt);
        sb.append(", saiTKeihoFukId = ");
        sb.append(saiTKeihoFukId);
        sb.append(", saiTKeihoFukDt = ");
        sb.append(saiTKeihoFukDt);
        sb.append(", saiTKeihoFukDtSbt = ");
        sb.append(saiTKeihoFukDtSbt);
        sb.append(", saiTKeihoFukKakuDt = ");
        sb.append(saiTKeihoFukKakuDt);
        sb.append(", totalSec = ");
        sb.append(totalSec);
        sb.append(", totalDtSbt = ");
        sb.append(totalDtSbt);
        sb.append(", recUpdateId = ");
        sb.append(recUpdateId);
        sb.append("}");

        return sb.toString();

    }
}

/*
 * $Log: PowerfailManageInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 * Revision 1.4  2007/03/06 08:48:05  a-ookubo
 * SI修正（CW22-0052SI）
 *
 * Revision 1.2  2007/02/26 05:47:12  a-ookubo
 * UT Complete(停電)
 *
 * Revision 1.1  2007/02/24 08:01:47  a-ookubo
 * UT　Complete(停電)
 *
 */

package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.equipstat;

import java.sql.Timestamp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 設備運転状態更新処理用のビジネスオブジェクトです。</p>
 * <p>[詳 細] 設備運転状態テーブルを更新する際の情報を保持します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 */
final class EquipStatOpeTimeUpdateBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipStatOpeTimeUpdateBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 地気端子種別CDです。
     */
    private int tikitansiSbtCd = NullValueConstants.INT_NULL;

    /**
     * 発生・復旧フラグ(判定後)です。
     */
    private int heHuFlg = NullValueConstants.INT_NULL;

    /**
     * 監視装置IDです。
     */
    private String sotiId = null;

    /**
     * 装置状態です。
     */
    private int souchiCond = NullValueConstants.INT_NULL;

    /**
     * 登録日時(=時計情報)です。
     */
    private Timestamp tourokuMdt = null;

    /**
     * 警報日時識別です。
     */
    private int keihodtSbt = NullValueConstants.INT_NULL;

    /**
     * レコード更新方法です。
     */
    private String updOpeCd = null;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EquipStatOpeTimeUpdateBO() {
        super();
    }


    /**
     * <p>[概 要] 登録日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return tourokuMdt 登録日時
     */
    public Timestamp getTourokuMdt() {
        return tourokuMdt;
    }

    /**
     * <p>[概 要] 発生・復旧フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return heHuFlg 発生・復旧フラグ
     */
    public int getHeHuFlg() {
        return heHuFlg;
    }

    /**
     * <p>[概 要] 警報日時識別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return keihodtSbt 発生・復旧フラグ
     */
    public int getKeihodtSbt() {
        return keihodtSbt;
    }

    /**
     * <p>[概 要] 監視装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return sotiId 監視装置ID
     */
    public String getSotiId() {
        return sotiId;
    }

    /**
     * <p>[概 要] 装置状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return souchiCond 装置状態
     */
    public int getSouchiCond() {
        return souchiCond;
    }

    /**
     * <p>[概 要] 地気端子種別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return tikitansiSbtCd 地気端子種別CD
     */
    public int getTikitansiSbtCd() {
        return tikitansiSbtCd;
    }

    /**
     * <p>[概 要] レコード更新方法を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return レコード更新方法
     */
    public String getUpdOpeCd() {
        return updOpeCd;
    }

    /**
     * <p>[概 要] 登録日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTourokuMdt 登録日時
     */
    public void setTourokuMdt(Timestamp newTourokuMdt) {
        this.tourokuMdt = newTourokuMdt;
    }

    /**
     * <p>[概 要] 発生・復旧フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHeHuFlg 発生・復旧フラグ
     */
    public void setHeHuFlg(int newHeHuFlg) {
        this.heHuFlg = newHeHuFlg;
    }

    /**
     * <p>[概 要] 警報日時識別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihodtSbt 警報日時識別
     */
    public void setKeihodtSbt(int newKeihodtSbt) {
        this.keihodtSbt = newKeihodtSbt;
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
     * <p>[概 要] 装置状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSouchiCond 装置状態
     */
    public void setSouchiCond(int newSouchiCond) {
        this.souchiCond = newSouchiCond;
    }

    /**
     * <p>[概 要] 地気端子種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTikitansiSbtCd 地気端子種別CD
     */
    public void setTikitansiSbtCd(int newTikitansiSbtCd) {
        this.tikitansiSbtCd = newTikitansiSbtCd;
    }

    /**
     * <p>[概 要] レコード更新方法を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUpdOpeCd レコード更新方法
     */
    public void setUpdOpeCd(String newUpdOpeCd) {
        this.updOpeCd = newUpdOpeCd;
    }

    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {

        StringBuffer sb = new StringBuffer("");

        sb.append("EquipStatOpeTimeUpdateBO = [");
        sb.append("tikitansiSbtCd = ");    // 地気端子種別CD
        sb.append(tikitansiSbtCd);
        sb.append(", heHuFlg = ");         // 発生・復旧フラグ
        sb.append(heHuFlg);
        sb.append(", sotiId = ");          // 監視装置ID
        sb.append(sotiId);
        sb.append(", souchiCond = ");      // 装置状態
        sb.append(souchiCond);
        sb.append(", tourokuMdt = ");      // 登録日時
        sb.append(tourokuMdt);
        sb.append(", keihodtSbt = ");      // 警報日時識別
        sb.append(keihodtSbt);
        sb.append(", updOpeCd = ");        // レコード更新方法
        sb.append(updOpeCd);
        sb.append("]");

        return sb.toString();
    }
}

/*
 * $Log: EquipStatOpeTimeUpdateBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

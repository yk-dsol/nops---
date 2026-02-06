package jp.co.ntt_f.ops.monitoring.common.message.common;

import java.sql.Timestamp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.eis.node.common.AbstractAlarmInfoGroup;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 電文項目を集約した電文項目を表現するクラスの監視業務部分の実装です。</p>
 * <p>[詳 細] 警報情報を扱うすべての集約した電文項目オブジェクトに継承されます。
 *            このクラスでは、個別の警報情報の定義を行っています。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伴 宏瑛
 */
public abstract class AbstractEditAlarmInfoGroup implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractEditAlarmInfoGroup.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 警報情報です。
     */
    protected AbstractAlarmInfoGroup alarmInfoGroup;

    /**
     * 警報ＩＤです。
     */
    protected long keihoId = NullValueConstants.LONG_NULL;

    /**
     * 発生中警報ＩＤです。
     */
    protected long hAKeihoId = NullValueConstants.LONG_NULL;

    /**
     * 判定後発生・復旧フラグです。
     */
    protected int hanteiHeHuFlg = NullValueConstants.INT_NULL;

    /**
     * 登録日時です。
     */
    protected Timestamp tourokuMdt;

    /**
     * 停電待ちフラグです。
     */
    protected int tidenmatiFlg = NullValueConstants.INT_NULL;

    /**
     * 停電マスク中フラグです。
     */
    protected int tidenMskcFlg = NullValueConstants.INT_NULL;

    /**
     * 警報マスク中フラグです。
     */
    protected int keihoMskcFlg = NullValueConstants.INT_NULL;

    /**
     * Ｂ系マスク中フラグです。
     */
    protected int bkeiFlg = NullValueConstants.INT_NULL;

    /**
     * ＲＥ試験中フラグです。
     */
    protected int reSikenFlg = NullValueConstants.INT_NULL;

    /**
     * 装置試験中フラグです。
     */
    protected int sikenFlg = NullValueConstants.INT_NULL;

    /**
     * 遠隔試験中フラグです。
     */
    protected int enSikenFlg = NullValueConstants.INT_NULL;

    /**
     * 通信異常マスク中フラグです。
     */
    protected int tushincFlg = NullValueConstants.INT_NULL;

    /**
     * 放電待ちフラグです。
     */
    protected int houdenmatiFlg = NullValueConstants.INT_NULL;

    /**
     * 放電マスク中フラグです。
     */
    protected int houdenFlg = NullValueConstants.INT_NULL;

    /**
     * 対応中フラグです。
     */
    protected int taiocyuFlg = NullValueConstants.INT_NULL;

    /**
     * 抑止解除種別ＣＤです。
     */
    protected int yokukaiSbtCd = NullValueConstants.INT_NULL;

    /**
     * 確認決定日時です。
     */
    protected Timestamp yokukaiMdt;

    /**
     * 共有フラグです。
     */
    protected int kyoyuFlg = NullValueConstants.INT_NULL;

    /**
     * 配信対象区分です。
     */
    protected int mikakuFlg = NullValueConstants.INT_NULL;

    /**
     * 警報計測値グループＩＤです。
     */
    protected long keisokuGid = NullValueConstants.LONG_NULL;

    /**
     * 対応基本ＩＤです。
     */
    protected long taiouId = NullValueConstants.LONG_NULL;

    /**
     * 編集済み警報内容名称です。
     */
    protected String editKeihouNm;

    /**
     * Ｍ系異常中フラグです。
     */
    private int mTroublecFlg = NullValueConstants.INT_NULL;

    /**
     * レコード更新者です。
     */
    protected String recUpdateId;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected AbstractEditAlarmInfoGroup() {
    }

    /**
     * <p>[概 要] 共通警報情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 共通警報情報
     */
    public final AbstractAlarmInfoGroup getAlarmInfoGroup() {
        return alarmInfoGroup;
    }

    /**
     * <p>[概 要] 共通警報情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmInfoGroup 共通警報情報
     */
    public final void setAlarmInfoGroup(AbstractAlarmInfoGroup newAlarmInfoGroup) {
        this.alarmInfoGroup = newAlarmInfoGroup;
    }

    /**
     * <p>[概 要] 警報ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報ＩＤ
     */
    public final long getKeihoId() {
        return keihoId;
    }

    /**
     * <p>[概 要] 警報ＩＤを設定します。
     * <p>[詳 細] 特にありません。
     * <p>[備 考] 特にありません。
     * @param newKeihoId 警報ＩＤ
     */
    public final void setKeihoId(long newKeihoId) {
        this.keihoId = newKeihoId;
    }

    /**
     * <p>[概 要] 発生中警報ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中警報ＩＤ
     */
    public final long getHAKeihoId() {
        return hAKeihoId;
    }

    /**
     * <p>[概 要] 発生中警報ＩＤを設定します。
     * <p>[詳 細] 特にありません。
     * <p>[備 考] 特にありません。
     * @param newHAKeihoId 発生中警報ＩＤ
     */
    public final void setHAKeihoId(long newHAKeihoId) {
        this.hAKeihoId = newHAKeihoId;
    }

    /**
     * <p>[概 要] 判定後発生・復旧フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 判定後発生・復旧フラグ
     */
    public final int getHanteiHeHuFlg() {
        return hanteiHeHuFlg;
    }

    /**
     * <p>[概 要] 判定後発生・復旧フラグを設定します。
     * <p>[詳 細] 特にありません。
     * <p>[備 考] 特にありません。
     * @param newHanteiHeHuFlg 判定後発生・復旧フラグ
     */
    public final void setHanteiHeHuFlg(int newHanteiHeHuFlg) {
        this.hanteiHeHuFlg = newHanteiHeHuFlg;
    }

    /**
     * <p>[概 要] 登録日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 登録日時
     */
    public final Timestamp getTourokuMdt() {
        return tourokuMdt;
    }

    /**
     * <p>[概 要] 登録日時を設定します。
     * <p>[詳 細] 特にありません。
     * <p>[備 考] 特にありません。
     * @param newTourokuMdt 登録日時
     */
    public final void setTourokuMdt(Timestamp newTourokuMdt) {
        this.tourokuMdt = newTourokuMdt;
    }

    /**
     * <p>[概 要] 停電待ちフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電待ちフラグ
     */
    public final int getTidenmatiFlg() {
        return tidenmatiFlg;
    }

    /**
     * <p>[概 要] 停電待ちフラグを設定します。
     * <p>[詳 細] 特にありません。
     * <p>[備 考] 特にありません。
     * @param newTidenmatiFlg 停電待ちフラグ
     */
    public final void setTidenmatiFlg(int newTidenmatiFlg) {
        this.tidenmatiFlg = newTidenmatiFlg;
    }

    /**
     * <p>[概 要] 停電マスク中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電マスク中フラグ
     */
    public final int getTidenMskcFlg() {
        return tidenMskcFlg;
    }

    /**
     * <p>[概 要] 停電マスク中フラグを設定します。
     * <p>[詳 細] 特にありません。
     * <p>[備 考] 特にありません。
     * @param newTidenMskcFlg 停電マスク中フラグ
     */
    public final void setTidenMskcFlg(int newTidenMskcFlg) {
        this.tidenMskcFlg = newTidenMskcFlg;
    }

    /**
     * <p>[概 要] 警報マスク中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報マスク中フラグ
     */
    public final int getKeihoMskcFlg() {
        return keihoMskcFlg;
    }

    /**
     * <p>[概 要] 警報マスク中フラグを設定します。
     * <p>[詳 細] 特にありません。
     * <p>[備 考] 特にありません。
     * @param newKeihoMskcFlg 警報マスク中フラグ
     */
    public final void setKeihoMskcFlg(int newKeihoMskcFlg) {
        this.keihoMskcFlg = newKeihoMskcFlg;
    }

    /**
     * <p>[概 要] Ｂ系マスク中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return Ｂ系マスク中フラグ
     */
    public final int getBkeiFlg() {
        return bkeiFlg;
    }

    /**
     * <p>[概 要] Ｂ系マスク中フラグを設定します。
     * <p>[詳 細] 特にありません。
     * <p>[備 考] 特にありません。
     * @param newBkeiFlg Ｂ系マスク中フラグ
     */
    public final void setBkeiFlg(int newBkeiFlg) {
        this.bkeiFlg = newBkeiFlg;
    }

    /**
     * <p>[概 要] ＲＥ試験中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＲＥ試験中フラグ
     */
    public final int getReSikenFlg() {
        return reSikenFlg;
    }

    /**
     * <p>[概 要] ＲＥ試験中フラグを設定します。
     * <p>[詳 細] 特にありません。
     * <p>[備 考] 特にありません。
     * @param newReSikenFlg ＲＥ試験中フラグ
     */
    public final void setReSikenFlg(int newReSikenFlg) {
        this.reSikenFlg = newReSikenFlg;
    }

    /**
     * <p>[概 要] 装置試験中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置試験中フラグ
     */
    public final int getSikenFlg() {
        return sikenFlg;
    }

    /**
     * <p>[概 要] 装置試験中フラグを設定します。
     * <p>[詳 細] 特にありません。
     * <p>[備 考] 特にありません。
     * @param newSikenFlg 装置試験中フラグ
     */
    public final void setSikenFlg(int newSikenFlg) {
        this.sikenFlg = newSikenFlg;
    }

    /**
     * <p>[概 要] 遠隔試験中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遠隔試験中フラグ
     */
    public final int getEnSikenFlg() {
        return enSikenFlg;
    }

    /**
     * <p>[概 要] 遠隔試験中フラグを設定します。
     * <p>[詳 細] 特にありません。
     * <p>[備 考] 特にありません。
     * @param newEnSikenFlg 遠隔試験中フラグ
     */
    public final void setEnSikenFlg(int newEnSikenFlg) {
        this.enSikenFlg = newEnSikenFlg;
    }

    /**
     * <p>[概 要] 通信異常マスク中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通信異常マスク中フラグ
     */
    public final int getTushincFlg() {
        return tushincFlg;
    }

    /**
     * <p>[概 要] 通信異常マスク中フラグを設定します。
     * <p>[詳 細] 特にありません。
     * <p>[備 考] 特にありません。
     * @param newTushincFlg 通信異常マスク中フラグ
     */
    public final void setTushincFlg(int newTushincFlg) {
        this.tushincFlg = newTushincFlg;
    }

    /**
     * <p>[概 要] 放電待ちフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 放電待ちフラグ
     */
    public final int getHoudenmatiFlg() {
        return houdenmatiFlg;
    }

    /**
     * <p>[概 要] 放電待ちフラグを設定します。
     * <p>[詳 細] 特にありません。
     * <p>[備 考] 特にありません。
     * @param newHoudenmatiFlg 放電待ちフラグ
     */
    public final void setHoudenmatiFlg(int newHoudenmatiFlg) {
        this.houdenmatiFlg = newHoudenmatiFlg;
    }

    /**
     * <p>[概 要] 放電マスク中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 放電マスク中フラグ
     */
    public final int getHoudenFlg() {
        return houdenFlg;
    }

    /**
     * <p>[概 要] 放電マスク中フラグを設定します。
     * <p>[詳 細] 特にありません。
     * <p>[備 考] 特にありません。
     * @param newHoudenFlg 放電マスク中フラグ
     */
    public final void setHoudenFlg(int newHoudenFlg) {
        this.houdenFlg = newHoudenFlg;
    }

    /**
     * <p>[概 要] 対応中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応中フラグ
     */
    public final int getTaiocyuFlg() {
        return taiocyuFlg;
    }

    /**
     * <p>[概 要] 対応中フラグを設定します。
     * <p>[詳 細] 特にありません。
     * <p>[備 考] 特にありません。
     * @param newTaiocyuFlg 対応中フラグ
     */
    public final void setTaiocyuFlg(int newTaiocyuFlg) {
        this.taiocyuFlg = newTaiocyuFlg;
    }

    /**
     * <p>[概 要] 抑止解除種別ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 抑止解除種別ＣＤ
     */
    public final int getYokukaiSbtCd() {
        return yokukaiSbtCd;
    }

    /**
     * <p>[概 要] 抑止解除種別ＣＤを設定します。
     * <p>[詳 細] 特にありません。
     * <p>[備 考] 特にありません。
     * @param newYokukaiSbtCd 抑止解除種別ＣＤ
     */
    public final void setYokukaiSbtCd(int newYokukaiSbtCd) {
        this.yokukaiSbtCd = newYokukaiSbtCd;
    }

    /**
     * <p>[概 要] 確認決定日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 確認決定日時
     */
    public final Timestamp getYokukaiMdt() {
        return yokukaiMdt;
    }

    /**
     * <p>[概 要] 確認決定日時を設定します。
     * <p>[詳 細] 特にありません。
     * <p>[備 考] 特にありません。
     * @param newYokukaiMdt 確認決定日時
     */
    public final void setYokukaiMdt(Timestamp newYokukaiMdt) {
        this.yokukaiMdt = newYokukaiMdt;
    }

    /**
     * <p>[概 要] 共有フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 共有フラグ
     */
    public final int getKyoyuFlg() {
        return kyoyuFlg;
    }

    /**
     * <p>[概 要] 共有フラグを設定します。
     * <p>[詳 細] 特にありません。
     * <p>[備 考] 特にありません。
     * @param newKyoyuFlg 共有フラグ
     */
    public final void setKyoyuFlg(int newKyoyuFlg) {
        this.kyoyuFlg = newKyoyuFlg;
    }

    /**
     * <p>[概 要] 配信対象区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 配信対象区分
     */
    public final int getMikakuFlg() {
        return mikakuFlg;
    }

    /**
     * <p>[概 要] 配信対象区分を設定します。
     * <p>[詳 細] 特にありません。
     * <p>[備 考] 特にありません。
     * @param newMikakuFlg 配信対象区分
     */
    public final void setMikakuFlg(int newMikakuFlg) {
        this.mikakuFlg = newMikakuFlg;
    }

    /**
     * <p>[概 要] 警報計測値グループＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報計測値グループＩＤ
     */
    public final long getKeisokuGid() {
        return keisokuGid;
    }

    /**
     * <p>[概 要] 警報計測値グループＩＤを設定します。
     * <p>[詳 細] 特にありません。
     * <p>[備 考] 特にありません。
     * @param newKeisokuGid 警報計測値グループＩＤ
     */
    public final void setKeisokuGid(long newKeisokuGid) {
        this.keisokuGid = newKeisokuGid;
    }

    /**
     * <p>[概 要] 対応基本ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応基本ＩＤ
     */
    public final long getTaiouId() {
        return taiouId;
    }

    /**
     * <p>[概 要] 対応基本ＩＤを設定します。
     * <p>[詳 細] 特にありません。
     * <p>[備 考] 特にありません。
     * @param newTaiouId 対応基本ＩＤ
     */
    public final void setTaiouId(long newTaiouId) {
        this.taiouId = newTaiouId;
    }

    /**
     * <p>[概 要] 編集済み警報内容名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 編集済み警報内容名称
     */
    public final String getEditKeihouNm() {
        return editKeihouNm;
    }

    /**
     * <p>[概 要] 編集済み警報内容名称を設定します。
     * <p>[詳 細] 特にありません。
     * <p>[備 考] 特にありません。
     * @param newEditKeihouNm 編集済み警報内容名称
     */
    public final void setEditKeihouNm(String newEditKeihouNm) {
        this.editKeihouNm = newEditKeihouNm;
    }

    /**
     * <p>[概 要] Ｍ系異常中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return Ｍ系異常中フラグ
     */
    public int getMTroublecFlg() {
        return mTroublecFlg;
    }

    /**
     * <p>[概 要] Ｍ系異常中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMTroublecFlg Ｍ系異常中フラグ
     */
    public void setMTroublecFlg(int newMTroublecFlg) {
        mTroublecFlg = newMTroublecFlg;
    }

    /**
     * <p>[概 要] レコード更新者を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return レコード更新者
     */
    public final String getRecUpdateId() {
        return recUpdateId;
    }

    /**
     * <p>[概 要] レコード更新者を設定します。
     * <p>[詳 細] 特にありません。
     * <p>[備 考] 特にありません。
     * @param newRecUpdateId レコード更新者
     */
    public final void setRecUpdateId(String newRecUpdateId) {
        this.recUpdateId = newRecUpdateId;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("{");

        sb.append("alarmInfoGroup = ");
        sb.append(alarmInfoGroup);
        sb.append(", keihoId = ");
        sb.append(keihoId);
        sb.append(", hAKeihoId = ");
        sb.append(hAKeihoId);
        sb.append(", hanteiHeHuFlg = ");
        sb.append(hanteiHeHuFlg);
        sb.append(", tourokuMdt = ");
        sb.append(tourokuMdt);
        sb.append(", tidenmatiFlg = ");
        sb.append(tidenmatiFlg);
        sb.append(", tidenMskcFlg = ");
        sb.append(tidenMskcFlg);
        sb.append(", keihoMskcFlg = ");
        sb.append(keihoMskcFlg);
        sb.append(", bkeiFlg = ");
        sb.append(bkeiFlg);
        sb.append(", reSikenFlg = ");
        sb.append(reSikenFlg);
        sb.append(", sikenFlg = ");
        sb.append(sikenFlg);
        sb.append(", enSikenFlg = ");
        sb.append(enSikenFlg);
        sb.append(", tushincFlg = ");
        sb.append(tushincFlg);
        sb.append(", houdenmatiFlg = ");
        sb.append(houdenmatiFlg);
        sb.append(", houdenFlg = ");
        sb.append(houdenFlg);
        sb.append(", taiocyuFlg = ");
        sb.append(taiocyuFlg);
        sb.append(", yokukaiSbtCd = ");
        sb.append(yokukaiSbtCd);
        sb.append(", yokukaiMdt = ");
        sb.append(yokukaiMdt);
        sb.append(", kyoyuFlg = ");
        sb.append(kyoyuFlg);
        sb.append(", mikakuFlg = ");
        sb.append(mikakuFlg);
        sb.append(", keisokuGid = ");
        sb.append(keisokuGid);
        sb.append(", taiouId = ");
        sb.append(taiouId);
        sb.append(", editKeihouNm = ");
        sb.append(editKeihouNm);
        sb.append(", mTroublecFlg = ");
        sb.append(mTroublecFlg);
        sb.append(", recUpdateId = ");
        sb.append(recUpdateId);

        sb.append("}");

        return sb.toString();
    }

}

/*
 * $Log: AbstractEditAlarmInfoGroup.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

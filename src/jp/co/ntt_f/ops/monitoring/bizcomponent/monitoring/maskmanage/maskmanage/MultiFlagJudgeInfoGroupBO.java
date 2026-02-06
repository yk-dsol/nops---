package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.sql.Timestamp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 複合フラグ判定情報グループを表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
final class MultiFlagJudgeInfoGroupBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MultiFlagJudgeInfoGroupBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 警報ＩＤです。
     */
    private long keihoId = NullValueConstants.LONG_NULL;

    /**
     * 遠隔試験マスク中フラグです。
     */
    private int ensikenFlg = NullValueConstants.INT_NULL;

    /**
     * 放電マスク中フラグです。
     */
    private int houdenFlg = NullValueConstants.INT_NULL;

    /**
     * 停電マスク中フラグです。
     */
    private int tidenMskcFlg = NullValueConstants.INT_NULL;

    /**
     * 警報マスク中フラグです。
     */
    private int keihoMskcFlg = NullValueConstants.INT_NULL;

    /**
     * 判定前の放電マスク中フラグです。
     */
    private int beforeHoudenFlg = NullValueConstants.INT_NULL;

    /**
     * 判定前の停電マスク中フラグです。
     */
    private int beforeTidenMskcFlg = NullValueConstants.INT_NULL;

    /**
     * 抑止解除種別ＣＤです。
     */
    private int yokukaiSbtCd = NullValueConstants.INT_NULL;

    /**
     * 確認決定日時です。
     */
    private Timestamp yokukaiMdt = null;

    /**
     * 配信対象区分です。
     */
    private int mikakuFlg = NullValueConstants.INT_NULL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MultiFlagJudgeInfoGroupBO() {
    }


    /**
     * <p>[概 要] 警報ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報ＩＤ
     */
    public long getKeihoId() {
        return keihoId;
    }

    /**
     * <p>[概 要] 警報ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoId 警報ＩＤ
     */
    public void setKeihoId(long newKeihoId) {
        keihoId = newKeihoId;
    }

    /**
     * <p>[概 要] 遠隔試験マスク中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遠隔試験マスク中フラグ
     */
    public int getEnsikenFlg() {
        return ensikenFlg;
    }

    /**
     * <p>[概 要] 遠隔試験マスク中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEnsikenFlg 遠隔試験マスク中フラグ
     */
    public void setEnsikenFlg(int newEnsikenFlg) {
        ensikenFlg = newEnsikenFlg;
    }

    /**
     * <p>[概 要] 放電マスク中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 放電マスク中フラグ
     */
    public int getHoudenFlg() {
        return houdenFlg;
    }

    /**
     * <p>[概 要] 放電マスク中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHoudenFlg 放電マスク中フラグ
     */
    public void setHoudenFlg(int newHoudenFlg) {
        houdenFlg = newHoudenFlg;
    }

    /**
     * <p>[概 要] 停電マスク中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 放電マスク中フラグ
     */
    public int getTidenMskcFlg() {
        return tidenMskcFlg;
    }

    /**
     * <p>[概 要] 停電マスク中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTidenMskcFlg 放電マスク中フラグ
     */
    public void setTidenMskcFlg(int newTidenMskcFlg) {
        tidenMskcFlg = newTidenMskcFlg;
    }

    /**
     * <p>[概 要] 警報マスク中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報マスク中フラグ
     */
    public int getKeihoMskcFlg() {
        return keihoMskcFlg;
    }

   /**
     * <p>[概 要] 警報マスク中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoMskcFlg 警報マスク中フラグ
     */
    public void setKeihoMskcFlg(int newKeihoMskcFlg) {
        keihoMskcFlg = newKeihoMskcFlg;
    }

    /**
     * <p>[概 要] 判定前の放電マスク中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 判定前放電マスク中フラグ
     */
    public int getBeforeHoudenFlg() {
        return beforeHoudenFlg;
    }

    /**
     * <p>[概 要] 判定前の放電マスク中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBeforeHoudenFlg 判定前放電マスク中フラグ
     */
    public void setBeforeHoudenFlg(int newBeforeHoudenFlg) {
        beforeHoudenFlg = newBeforeHoudenFlg;
    }

    /**
     * <p>[概 要] 判定前の停電マスク中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 判定前停電マスク中フラグ
     */
    public int getBeforeTidenMskcFlg() {
        return beforeTidenMskcFlg;
    }

    /**
     * <p>[概 要] 判定前の停電マスク中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBeforeTidenMskcFlg 判定前停電マスク中フラグ
     */
    public void setBeforeTidenMskcFlg(int newBeforeTidenMskcFlg) {
        beforeTidenMskcFlg = newBeforeTidenMskcFlg;
    }

    /**
     * <p>[概 要] 抑止解除種別ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 抑止解除種別ＣＤ
     */
    public int getYokukaiSbtCd() {
        return yokukaiSbtCd;
    }

    /**
     * <p>[概 要] 抑止解除種別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYokukaiSbtCd 抑止解除種別ＣＤ
     */
    public void setYokukaiSbtCd(int newYokukaiSbtCd) {
        yokukaiSbtCd = newYokukaiSbtCd;
    }

    /**
     * <p>[概 要] 確認決定日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 確認決定日時
     */
    public Timestamp getYokukaiMdt() {
        return yokukaiMdt;
    }

    /**
     * <p>[概 要] 確認決定日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYokukaiMdt 確認決定日時
     */
    public void setYokukaiMdt(Timestamp newYokukaiMdt) {
        yokukaiMdt = newYokukaiMdt;
    }

    /**
     * <p>[概 要] 配信対象区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 配信対象区分
     */
    public int getMikakuFlg() {
        return mikakuFlg;
    }

    /**
     * <p>[概 要] 配信対象区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMikakuFlg 配信対象区分
     */
    public void setMikakuFlg(int newMikakuFlg) {
        mikakuFlg = newMikakuFlg;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("MultiFlagJudgeInfoGroupBO = {");
        sb.append("keihoId = ");
        sb.append(keihoId);
        sb.append(", ensikenFlg = ");
        sb.append(ensikenFlg);
        sb.append(", houdenFlg = ");
        sb.append(houdenFlg);
        sb.append(", tidenMskcFlg = ");
        sb.append(tidenMskcFlg);
        sb.append(", keihoMskcFlg = ");
        sb.append(keihoMskcFlg);
        sb.append(", beforeHoudenFlg = ");
        sb.append(beforeHoudenFlg);
        sb.append(", beforeTidenMskcFlg = ");
        sb.append(beforeTidenMskcFlg);
        sb.append(", yokukaiSbtCd = ");
        sb.append(yokukaiSbtCd);
        sb.append(", yokukaiMdt = ");
        sb.append(yokukaiMdt);
        sb.append(", mikakuFlg = ");
        sb.append(mikakuFlg);
        sb.append("}");

        return new String(sb);
    }

}

/*
 * $Log: MultiFlagJudgeInfoGroupBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

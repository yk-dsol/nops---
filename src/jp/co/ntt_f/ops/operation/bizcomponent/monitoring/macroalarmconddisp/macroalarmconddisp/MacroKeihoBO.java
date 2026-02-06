package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.macroalarmconddisp.macroalarmconddisp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 警報種別、警報内容、対応分類検索条件格納クラスです。</p>
 * <p>[詳 細] 警報種別、警報内容、対応分類検索条件格納に利用します。</p>
 * <p>[備 考] BC、DAOクラスから呼び出されます。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/07/21 CWK2-0003 MA(CWK2-0058 PT3) 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 * @author 2006/07/21 梶村 健太 CWK2-0003 MA(CWK2-0058 PT3) バグ修正
 */
public class MacroKeihoBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MacroKeihoBO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * ユーザＩＤです。
     */
    private String userId;

    /**
     * 警報内容ＣＤです。
     */
    private int keihouCD = NullValueConstants.INT_NULL;

    /**
     * 警報内容名称です。
     */
    private String keihouNM = null;

    /**
     * 警報種別ＣＤです。
     */
    private int keihouSbtCD = NullValueConstants.INT_NULL;

    /**
     * 警報種別名称です。
     */
    private String keihouSbtNM = null;

    /**
     * 地気ＩＤです。
     */
    private String chikiId = null;

    /**
     * 対応分類ＣＤです。
     */
    private int taioubunruiCD = NullValueConstants.INT_NULL;

    /**
     * 対応分類名称です。
     */
    private String taioubunruiNM = null;

    // CWK2-0003 MA(CWK2-0058 PT3) 追加開始
    /**
     * 時間しきい値１対応分類ＣＤです。
     */
    private int tm1TaioubunruiCD = NullValueConstants.INT_NULL;

    /**
     * 時間しきい値２対応分類ＣＤです。
     */
    private int tm2TaioubunruiCD = NullValueConstants.INT_NULL;

    /**
     * 監視上限しきい値対応分類ＣＤです。
     */
    private int knUpTaioubunruiCD = NullValueConstants.INT_NULL;

    /**
     * 監視下限しきい値対応分類ＣＤです。
     */
    private int knDnTaioubunruiCD = NullValueConstants.INT_NULL;

    /**
     * 保全上限しきい値対応分類ＣＤです。
     */
    private int hzUpTaioubunruiCD = NullValueConstants.INT_NULL;

    /**
     * 保全下限しきい値対応分類ＣＤです。
     */
    private int hzDnTaioubunruiCD = NullValueConstants.INT_NULL;
    // CWK2-0003 MA(CWK2-0058 PT3) 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MacroKeihoBO() {
    }

    /**
     * <p>[概 要] ユーザＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザＩＤ
     */
    public void setUserId(String newUserId) {
        userId = newUserId;
    }

    /**
     * <p>[概 要] ユーザＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザＩＤ
     */
    public String getUserId() {
        return userId;
    }

    /**
     * <p>[概 要] 警報内容ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouCD 警報内容ＣＤ
     */
    public void setKeihouCD(int newKeihouCD) {
        keihouCD = newKeihouCD;
    }
    /**
     * <p>[概 要] 警報内容ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容ＣＤ
     */
    public int getKeihouCD() {
        return keihouCD;
    }

    /**
     * <p>[概 要] 警報内容名称設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouNM 警報内容名称
     */
    public void setKeihouNM(String newKeihouNM) {
        keihouNM = newKeihouNM;
    }

    /**
     * <p>[概 要] 警報内容名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容名称
     */
    public String getKeihouNM() {
        return keihouNM;
    }

    /**
     * <p>[概 要] 警報種別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouSbtCD 警報種別ＣＤ
     */
    public void setKeihouSbtCD(int newKeihouSbtCD) {
        keihouSbtCD = newKeihouSbtCD;
    }
    /**
     * <p>[概 要] 警報種別ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別ＣＤ
     */
    public int getKeihouSbtCD() {
        return keihouSbtCD;
    }

    /**
     * <p>[概 要] 警報種別名称設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouSbtNM 警報種別名称
     */
    public void setKeihouSbtNM(String newKeihouSbtNM) {
        keihouSbtNM = newKeihouSbtNM;
    }

    /**
     * <p>[概 要] 警報種別名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別名称
     */
    public String getKeihouSbtNM() {
        return keihouSbtNM;
    }

    /**
     * <p>[概 要] 地気ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newChikiId 地気ＩＤ
     */
    public void setChikiId(String newChikiId) {
        chikiId = newChikiId;
    }

    /**
     * <p>[概 要] 地気ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 地気ＩＤ
     */
    public String getChikiId() {
        return chikiId;
    }

    /**
     * <p>[概 要] 対応分類ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiCD 対応分類ＣＤ
     */
    public void setTaioubunruiCD(int newTaioubunruiCD) {
        taioubunruiCD = newTaioubunruiCD;
    }

    /**
     * <p>[概 要] 対応分類ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類ＣＤ
     */
    public int getTaioubunruiCD() {
        return taioubunruiCD;
    }

    /**
     * <p>[概 要] 対応分類名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiNM 対応分類名称
     */
    public void setTaioubunruiNM(String newTaioubunruiNM) {
        taioubunruiNM = newTaioubunruiNM;
    }

    /**
     * <p>[概 要] 対応分類名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類名称
     */
    public String getTaioubunruiNM() {
        return taioubunruiNM;
    }

    /**
     * <p>[概 要] 時間しきい値１対応分類ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0003 MA(CWK2-0058 PT3) 対応により追加。</p>
     * @param newTm1TaioubunruiCD 時間しきい値１対応分類ＣＤ
     */
    public void setTm1TaioubunruiCD(int newTm1TaioubunruiCD) {
        tm1TaioubunruiCD = newTm1TaioubunruiCD;
    }

    /**
     * <p>[概 要] 時間しきい値１対応分類ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0003 MA(CWK2-0058 PT3) 対応により追加。</p>
     * @return 時間しきい値１対応分類ＣＤ
     */
    public int getTm1TaioubunruiCD() {
        return tm1TaioubunruiCD;
    }

    /**
     * <p>[概 要] 時間しきい値２対応分類ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0003 MA(CWK2-0058 PT3) 対応により追加。</p>
     * @param newTm2TaioubunruiCD 時間しきい値２対応分類ＣＤ
     */
    public void setTm2TaioubunruiCD(int newTm2TaioubunruiCD) {
        tm2TaioubunruiCD = newTm2TaioubunruiCD;
    }

    /**
     * <p>[概 要] 時間しきい値２対応分類ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0003 MA(CWK2-0058 PT3) 対応により追加。</p>
     * @return 時間しきい値２対応分類ＣＤ
     */
    public int getTm2TaioubunruiCD() {
        return tm2TaioubunruiCD;
    }

    /**
     * <p>[概 要] 監視上限しきい値対応分類ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0003 MA(CWK2-0058 PT3) 対応により追加。</p>
     * @param newKnUpTaioubunruiCD 監視上限しきい値対応分類ＣＤ
     */
    public void setKnUpTaioubunruiCD(int newKnUpTaioubunruiCD) {
        knUpTaioubunruiCD = newKnUpTaioubunruiCD;
    }

    /**
     * <p>[概 要] 監視上限しきい値対応分類ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0003 MA(CWK2-0058 PT3) 対応により追加。</p>
     * @return 監視上限しきい値対応分類ＣＤ
     */
    public int getKnUpTaioubunruiCD() {
        return knUpTaioubunruiCD;
    }

    /**
     * <p>[概 要] 監視下限しきい値対応分類ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0003 MA(CWK2-0058 PT3) 対応により追加。</p>
     * @param newKnDnTaioubunruiCD 監視下限しきい値対応分類ＣＤ
     */
    public void setKnDnTaioubunruiCD(int newKnDnTaioubunruiCD) {
        knDnTaioubunruiCD = newKnDnTaioubunruiCD;
    }

    /**
     * <p>[概 要] 監視下限しきい値対応分類ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0003 MA(CWK2-0058 PT3) 対応により追加。</p>
     * @return 監視下限しきい値対応分類ＣＤ
     */
    public int getKnDnTaioubunruiCD() {
        return knDnTaioubunruiCD;
    }

    /**
     * <p>[概 要] 保全上限しきい値対応分類ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0003 MA(CWK2-0058 PT3) 対応により追加。</p>
     * @param newHzUpTaioubunruiCD 保全上限しきい値対応分類ＣＤ
     */
    public void setHzUpTaioubunruiCD(int newHzUpTaioubunruiCD) {
        hzUpTaioubunruiCD = newHzUpTaioubunruiCD;
    }

    /**
     * <p>[概 要] 保全上限しきい値対応分類ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0003 MA(CWK2-0058 PT3) 対応により追加。</p>
     * @return 保全上限しきい値対応分類ＣＤ
     */
    public int getHzUpTaioubunruiCD() {
        return hzUpTaioubunruiCD;
    }

    /**
     * <p>[概 要] 保全下限しきい値対応分類ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0003 MA(CWK2-0058 PT3) 対応により追加。</p>
     * @param newHzDnTaioubunruiCD 保全下限しきい値対応分類ＣＤ
     */
    public void setHzDnTaioubunruiCD(int newHzDnTaioubunruiCD) {
        hzDnTaioubunruiCD = newHzDnTaioubunruiCD;
    }

    /**
     * <p>[概 要] 保全下限しきい値対応分類ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0003 MA(CWK2-0058 PT3) 対応により追加。</p>
     * @return 保全下限しきい値対応分類ＣＤ
     */
    public int getHzDnTaioubunruiCD() {
        return hzDnTaioubunruiCD;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();

        sb.append("userId = ");
        sb.append(userId);
        sb.append(", keihouCD = ");
        sb.append(keihouCD);
        sb.append(", keihouNM = ");
        sb.append(keihouNM);
        sb.append(", keihouSbtCD = ");
        sb.append(keihouSbtCD);
        sb.append(", keihouSbtNM = ");
        sb.append(keihouSbtNM);
        sb.append(", chikiId = ");
        sb.append(chikiId);
        sb.append(", taioubunruiCD = ");
        sb.append(taioubunruiCD);
        sb.append(", taioubunruiNM = ");
        sb.append(taioubunruiNM);
        // CWK2-0003 MA(CWK2-0058 PT3) 追加開始
        sb.append(", tm1TaioubunruiCD = ");
        sb.append(tm1TaioubunruiCD);
        sb.append(", tm2TaioubunruiCD = ");
        sb.append(tm2TaioubunruiCD);
        sb.append(", knUpTaioubunruiCD = ");
        sb.append(knUpTaioubunruiCD);
        sb.append(", knDnTaioubunruiCD = ");
        sb.append(knDnTaioubunruiCD);
        sb.append(", hzUpTaioubunruiCD = ");
        sb.append(hzUpTaioubunruiCD);
        sb.append(", hzDnTaioubunruiCD = ");
        sb.append(hzDnTaioubunruiCD);
        // CWK2-0003 MA(CWK2-0058 PT3) 追加終了

        return sb.toString();
    }

}

/*
 * $Log: MacroKeihoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */

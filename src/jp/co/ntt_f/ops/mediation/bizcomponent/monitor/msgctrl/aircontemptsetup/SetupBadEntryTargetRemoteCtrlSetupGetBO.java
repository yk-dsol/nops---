package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.aircontemptsetup;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 設定不可登録対象遠隔制御設定の取得格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 */
public final class SetupBadEntryTargetRemoteCtrlSetupGetBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupBadEntryTargetRemoteCtrlSetupGetBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * センタ接続装置IDです。
     */
    private String centerDivId;

    /**
     * 情報転送装置UAです。
     */
    private int xferuaNo = NullValueConstants.INT_NULL;

    /**
     * シリアルチャネル番号です。
     */
    private int serialChNo = NullValueConstants.INT_NULL;

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * MACS空調遠隔制御設定IDです。
     */
    private long macsSeigyosId;

    /**
     * 遠隔制御設定IDです。
     */
    private long enkseId = NullValueConstants.LONG_NULL;

    /**
     * 遠隔制御項目です。
     */
    private String seigyokomoku;

    /**
     * 室内温度(制御実施前)です。
     */
    private String situOndoMae;

    /**
     * 吸込み温度設定値(制御実施前)です。
     */
    private String ondoMaeS;

    /**
     * 吹出し温度設定値(制御実施前)です。
     */
    private String ondoMaeH;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SetupBadEntryTargetRemoteCtrlSetupGetBO() {

    }

    /**
     * <p>[概 要] センタ接続装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return センタ接続装置ID
     */
    public String getCenterDivId() {
        return centerDivId;
    }

    /**
     * <p>[概 要] センタ接続装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCenterDivId センタ接続装置ID
     */
    public void setCenterDivId(String newCenterDivId) {
        centerDivId = newCenterDivId;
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
     * <p>[概 要] 情報転送装置UAを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newXferuaNo 情報転送装置UA
     */
    public void setXferuaNo(int newXferuaNo) {
        xferuaNo = newXferuaNo;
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
     * <p>[概 要] MACS遠隔制御設定IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return MACS遠隔制御設定ID
     */
    public long getMacsSeigyosId() {
        return macsSeigyosId;
    }

    /**
     * <p>[概 要] MACS遠隔制御設定IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMacsSeigyosId MACS遠隔制御設定ID
     */
    public void setMacsSeigyosId(long newMacsSeigyosId) {
        macsSeigyosId = newMacsSeigyosId;
    }

    /**
     * <p>[概 要] 遠隔制御設定IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遠隔制御設定ID
     */
    public long getEnkseId() {
        return enkseId;
    }

    /**
     * <p>[概 要] 遠隔制御設定IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEnkseId 遠隔制御設定ID
     */
    public void setEnkseId(long newEnkseId) {
        enkseId = newEnkseId;
    }

    /**
     * <p>[概 要] 遠隔制御項目を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遠隔制御項目
     */
    public String getSeigyokomoku() {
        return seigyokomoku;
    }

    /**
     * <p>[概 要] 遠隔制御項目を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSeigyokomoku 遠隔制御項目
     */
    public void setSeigyokomoku(String newSeigyokomoku) {
        seigyokomoku = newSeigyokomoku;
    }

    /**
     * <p>[概 要] 室内温度(制御実施前)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 室内温度(制御実施前)
     */
    public String getSituOndoMae() {
        return situOndoMae;
    }

    /**
     * <p>[概 要] 室内温度(制御実施前)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSituOndoMae 室内温度(制御実施前)
     */
    public void setSituOndoMae(String newSituOndoMae) {
        situOndoMae = newSituOndoMae;
    }

    /**
     * <p>[概 要] 吸込み温度設定値(制御実施前)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 吸込み温度設定値(制御実施前)
     */
    public String getOndoMaeS() {
        return ondoMaeS;
    }

    /**
     * <p>[概 要] 吸込み温度設定値(制御実施前)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOndoMaeS 吸込み温度設定値(制御実施前)
     */
    public void setOndoMaeS(String newOndoMaeS) {
        ondoMaeS = newOndoMaeS;
    }

    /**
     * <p>[概 要] 吹出し温度設定値(制御実施前)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 吹出し温度設定値(制御実施前)
     */
    public String getOndoMaeH() {
        return ondoMaeH;
    }

    /**
     * <p>[概 要] 吹出し温度設定値(制御実施前)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOndoMaeH 吹出し温度設定値(制御実施前)
     */
    public void setOndoMaeH(String newOndoMaeH) {
        ondoMaeH = newOndoMaeH;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("centerDivId = ");
        sb.append(centerDivId);
        sb.append(", xferuaNo = ");
        sb.append(xferuaNo);
        sb.append(", serialChNo = ");
        sb.append(serialChNo);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", macsSeigyosId = ");
        sb.append(macsSeigyosId);
        sb.append(", enkseId = ");
        sb.append(enkseId);
        sb.append(", seigyokomoku = ");
        sb.append(seigyokomoku);
        sb.append(", situOndoMae = ");
        sb.append(situOndoMae);
        sb.append(", ondoMaeS = ");
        sb.append(ondoMaeS);
        sb.append(", ondoMaeH = ");
        sb.append(ondoMaeH);

        return sb.toString();

    }
}

/*
 * $Log: SetupBadEntryTargetRemoteCtrlSetupGetBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

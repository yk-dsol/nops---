package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttnlistfilter;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] ビル状況一覧（フィルタ）のフィルタ項目オブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/29 CWK2-0120 MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 服部 真一
 * @author 2006/08/29 原口 雅則 CWK2-0120 MA 対応
 */
public final class BilSttnListFilterObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BilSttnListFilterObject.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 選択されたエリアコンボボックスアイテムのコードです。
     */
    private int selectedSitenCd = NullValueConstants.INT_NULL;

    /**
     * 選択された県域コンボボックスアイテムのコードです。
     */
    private int selectedEigyoCd = NullValueConstants.INT_NULL;

    /**
     * 選択されたサービスセンタコンボボックスアイテムのコードです。
     */
    private int selectedScCd = NullValueConstants.INT_NULL;

    /**
     * 選択されたビルコンボボックスアイテムのコードです。
     */
    private String selectedBillId;

    /**
     * 選択された資産管理会社（ビル）コンボボックスアイテムのコードです。
     */
    private int selectedBillSisnkaiCd = NullValueConstants.INT_NULL;

    /**
     * ＳＭＪ(Ｍ系)チェックボックスの選択状態です。
     */
    private boolean smjMn;

    /**
     * ＭＪ(Ｍ系)チェックボックスの選択状態です。
     */
    private boolean mjMn;

    /**
     * ＭＮ(Ｍ系)チェックボックスの選択状態です。
     */
    private boolean mnMn;

    /**
     * 通信異常(Ｍ系)チェックボックスの選択状態です。
     */
    private boolean commTrblMn;

    /**
     * 停電(Ｍ系)チェックボックスの選択状態です。
     */
    private boolean powerfailMn;

    /**
     * ＳＭＪ(Ｂ系)チェックボックスの選択状態です。
     */
    private boolean smjB;

    /**
     * ＭＪ(Ｂ系)チェックボックスの選択状態です。
     */
    private boolean mjB;

    /**
     * ＭＮ(Ｂ系)チェックボックスの選択状態です。
     */
    private boolean mnB;

    /**
     * 通信異常(Ｂ系)チェックボックスの選択状態です。
     */
    private boolean commTrblB;

    /**
     * 停電(Ｂ系)チェックボックスの選択状態です。
     */
    private boolean powerfailB;

    /**
     * 入局無しチェックボックスの選択状態です。
     */
    private boolean enterStat;

    /**
     * マスク無しチェックボックスの選択状態です。
     */
    private boolean msk;

    /**
     * ＥＮＧ運転チェックボックスの選択状態です。
     */
    private boolean engOpe;

    /**
     * ＥＮＧ故障チェックボックスの選択状態です。
     */
    private boolean engTrbl;

    /**
     * 充電中チェックボックスの選択状態です。
     */
    private boolean powerCharge;

    /**
     * 放電中チェックボックスの選択状態です。
     */
    private boolean powerDischarge;

    /**
     * 初期状態を示すフラグです。
     */
    private boolean isInitFlg;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public BilSttnListFilterObject() {
    }

    /**
     * <p>[概 要] エリアコンボボックスアイテムのコードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エリアコンボボックスアイテムのコード
     */
    public int getSelectedSitenCd() {
        return selectedSitenCd;
    }

    /**
     * <p>[概 要] エリアコンボボックスアイテムのコードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSelectedSitenCd エリアコンボボックスアイテムのコード
     */
    public void setSelectedSitenCd(int newSelectedSitenCd) {
        selectedSitenCd = newSelectedSitenCd;
    }

    /**
     * <p>[概 要] 県域コンボボックスアイテムのコードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域コンボボックスアイテムのコード
     */
    public int getSelectedEigyoCd() {
        return selectedEigyoCd;
    }

    /**
     * <p>[概 要] 県域コンボボックスアイテムのコードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSelectedEigyoCd 県域コンボボックスアイテムのコード
     */
    public void setSelectedEigyoCd(int newSelectedEigyoCd) {
        selectedEigyoCd = newSelectedEigyoCd;
    }

    /**
     * <p>[概 要] サービスセンタコンボボックスアイテムのコードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタコンボボックスアイテムのコード
     */
    public int getSelectedScCd() {
        return selectedScCd;
    }

    /**
     * <p>[概 要] サービスセンタコンボボックスアイテムのコードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSelectedScCd サービスセンタコンボボックスアイテムのコード
     */
    public void setSelectedScCd(int newSelectedScCd) {
        selectedScCd = newSelectedScCd;
    }

    /**
     * <p>[概 要] ビルコンボボックスアイテムのコードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルコンボボックスアイテムのコード
     */
    public String getSelectedBillId() {
        return selectedBillId;
    }

    /**
     * <p>[概 要] ビルコンボボックスアイテムのコードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSelectedBillId ビルコンボボックスアイテムのコード
     */
    public void setSelectedBillId(String newSelectedBillId) {
        selectedBillId = newSelectedBillId;
    }

    /**
     * <p>[概 要] 資産管理会社（ビル）コンボボックスアイテムのコードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社（ビル）コンボボックスアイテムのコード
     */
    public int getSelectedBillSisnkaiCd() {
        return selectedBillSisnkaiCd;
    }

    /**
     * <p>[概 要] 資産管理会社（ビル）コンボボックスアイテムのコードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSelectedBillSisnkaiCd 資産管理会社（ビル）コンボボックスアイテムのコード
     */
    public void setSelectedBillSisnkaiCd(int newSelectedBillSisnkaiCd) {
        selectedBillSisnkaiCd = newSelectedBillSisnkaiCd;
    }

    /**
     * <p>[概 要] ＳＭＪ(Ｍ系)チェックボックスの選択状態を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＳＭＪ(Ｍ系)チェックボックスの選択状態
     */
    public boolean isSmjMn() {
        return smjMn;
    }

    /**
     * <p>[概 要] ＳＭＪ(Ｍ系)チェックボックスの選択状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSmjMn ＳＭＪ(Ｍ系)チェックボックスの選択状態
     */
    public void setSmjMn(boolean newSmjMn) {
        smjMn = newSmjMn;
    }

    /**
     * <p>[概 要] ＭＪ(Ｍ系)チェックボックスの選択状態を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＭＪ(Ｍ系)チェックボックスの選択状態
     */
    public boolean isMjMn() {
        return mjMn;
    }

    /**
     * <p>[概 要] ＭＪ(Ｍ系)チェックボックスの選択状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMjMn ＭＪ(Ｍ系)チェックボックスの選択状態
     */
    public void setMjMn(boolean newMjMn) {
        mjMn = newMjMn;
    }

    /**
     * <p>[概 要] ＭＮ(Ｍ系)チェックボックスの選択状態を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＭＮ(Ｍ系)チェックボックスの選択状態
     */
    public boolean isMnMn() {
        return mnMn;
    }

    /**
     * <p>[概 要] ＭＮ(Ｍ系)チェックボックスの選択状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMnMn ＭＮ(Ｍ系)チェックボックスの選択状態
     */
    public void setMnMn(boolean newMnMn) {
        mnMn = newMnMn;
    }

    /**
     * <p>[概 要] 通信異常(Ｍ系)チェックボックスの選択状態を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通信異常(Ｍ系)チェックボックスの選択状態
     */
    public boolean isCommTrblMn() {
        return commTrblMn;
    }

    /**
     * <p>[概 要] 通信異常(Ｍ系)チェックボックスの選択状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCommTrblMn 通信異常(Ｍ系)チェックボックスの選択状態
     */
    public void setCommTrblMn(boolean newCommTrblMn) {
        commTrblMn = newCommTrblMn;
    }

    /**
     * <p>[概 要] 停電(Ｍ系)チェックボックスの選択状態を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電(Ｍ系)チェックボックスの選択状態
     */
    public boolean isPowerfailMn() {
        return powerfailMn;
    }

    /**
     * <p>[概 要] 停電(Ｍ系)チェックボックスの選択状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPowerfailMn 停電(Ｍ系)チェックボックスの選択状態
     */
    public void setPowerfailMn(boolean newPowerfailMn) {
        powerfailMn = newPowerfailMn;
    }

    /**
     * <p>[概 要] ＳＭＪ(Ｂ系)チェックボックスの選択状態を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＳＭＪ(Ｂ系)チェックボックスの選択状態
     */
    public boolean isSmjB() {
        return smjB;
    }

    /**
     * <p>[概 要] ＳＭＪ(Ｂ系)チェックボックスの選択状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSmjB ＳＭＪ(Ｂ系)チェックボックスの選択状態
     */
    public void setSmjB(boolean newSmjB) {
        smjB = newSmjB;
    }

    /**
     * <p>[概 要] ＭＪ(Ｂ系)チェックボックスの選択状態を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＭＪ(Ｂ系)チェックボックスの選択状態
     */
    public boolean isMjB() {
        return mjB;
    }

    /**
     * <p>[概 要] ＭＪ(Ｂ系)チェックボックスの選択状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMjB ＭＪ(Ｂ系)チェックボックスの選択状態
     */
    public void setMjB(boolean newMjB) {
        mjB = newMjB;
    }

    /**
     * <p>[概 要] ＭＮ(Ｂ系)チェックボックスの選択状態を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＭＮ(Ｂ系)チェックボックスの選択状態
     */
    public boolean isMnB() {
        return mnB;
    }

    /**
     * <p>[概 要] ＭＮ(Ｂ系)チェックボックスの選択状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMnB ＭＮ(Ｂ系)チェックボックスの選択状態
     */
    public void setMnB(boolean newMnB) {
        mnB = newMnB;
    }

    /**
     * <p>[概 要] 通信異常(Ｂ系)チェックボックスの選択状態を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通信異常(Ｂ系)チェックボックスの選択状態
     */
    public boolean isCommTrblB() {
        return commTrblB;
    }

    /**
     * <p>[概 要] 通信異常(Ｂ系)チェックボックスの選択状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCommTrblB 通信異常(Ｂ系)チェックボックスの選択状態
     */
    public void setCommTrblB(boolean newCommTrblB) {
        commTrblB = newCommTrblB;
    }

    /**
     * <p>[概 要] 停電(Ｂ系)チェックボックスの選択状態を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電(Ｂ系)チェックボックスの選択状態
     */
    public boolean isPowerfailB() {
        return powerfailB;
    }

    /**
     * <p>[概 要] 停電(Ｂ系)チェックボックスの選択状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPowerfailB 停電(Ｂ系)チェックボックスの選択状態
     */
    public void setPowerfailB(boolean newPowerfailB) {
        powerfailB = newPowerfailB;
    }

    /**
     * <p>[概 要] 入局無しチェックボックスの選択状態を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 入局無しチェックボックスの選択状態
     */
    public boolean isEnterStat() {
        return enterStat;
    }

    /**
     * <p>[概 要] 入局無しチェックボックスの選択状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEnterStat 入局無しチェックボックスの選択状態
     */
    public void setEnterStat(boolean newEnterStat) {
        enterStat = newEnterStat;
    }

    /**
     * <p>[概 要] マスク無しチェックボックスの選択状態を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return マスク無しチェックボックスの選択状態
     */
    public boolean isMsk() {
        return msk;
    }

    /**
     * <p>[概 要] マスク無しチェックボックスの選択状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMsk マスク無しチェックボックスの選択状態
     */
    public void setMsk(boolean newMsk) {
        msk = newMsk;
    }

    /**
     * <p>[概 要] ＥＮＧ運転チェックボックスの選択状態を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＥＮＧ運転チェックボックスの選択状態
     */
    public boolean isEngOpe() {
        return engOpe;
    }

    /**
     * <p>[概 要] ＥＮＧ運転チェックボックスの選択状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEngOpe ＥＮＧ運転チェックボックスの選択状態
     */
    public void setEngOpe(boolean newEngOpe) {
        engOpe = newEngOpe;
    }

    /**
     * <p>[概 要] ＥＮＧ故障チェックボックスの選択状態を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＥＮＧ故障チェックボックスの選択状態
     */
    public boolean isEngTrbl() {
        return engTrbl;
    }

    /**
     * <p>[概 要] ＥＮＧ故障チェックボックスの選択状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEngTrbl ＥＮＧ故障チェックボックスの選択状態
     */
    public void setEngTrbl(boolean newEngTrbl) {
        engTrbl = newEngTrbl;
    }

    /**
     * <p>[概 要] 充電中チェックボックスの選択状態を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 充電中チェックボックスの選択状態
     */
    public boolean isPowerCharge() {
        return powerCharge;
    }

    /**
     * <p>[概 要] 充電中チェックボックスの選択状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPowerCharge 充電中チェックボックスの選択状態
     */
    public void setPowerCharge(boolean newPowerCharge) {
        powerCharge = newPowerCharge;
    }

    /**
     * <p>[概 要] 放電中チェックボックスの選択状態を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 放電中チェックボックスの選択状態
     */
    public boolean isPowerDischarge() {
        return powerDischarge;
    }

    /**
     * <p>[概 要] 放電中チェックボックスの選択状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPowerDischarge 放電中チェックボックスの選択状態
     */
    public void setPowerDischarge(boolean newPowerDischarge) {
        powerDischarge = newPowerDischarge;
    }

    /**
     * <p>[概 要] 初期表示フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初期表示フラグ
     */
    public boolean isInitFlg() {
        return isInitFlg;
    }

    /**
     * <p>[概 要] 初期表示フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newIsInitFlg 初期表示フラグ
     */
    public void setInitFlg(boolean newIsInitFlg) {
        isInitFlg = newIsInitFlg;
    }

    /**
     * <p>[概 要] 指定された警報情報がフィルタ条件に含まれているかどうかの判定を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarmInfo 指定された警報情報
     * @return フィルタ対象なら true, フィルタ対象外なら false
     */
    public boolean isFilterTableRow(BilSttnListFilterAlarmInfo alarmInfo) {

        boolean isFilter = false;
        do {

            // エリア
            if (getSelectedSitenCd() != NullValueConstants.INT_NULL
                    && getSelectedSitenCd() != alarmInfo.getSitenCd()) {
                isFilter = true;
                break;
            }
            // 県域
            if (getSelectedEigyoCd() != NullValueConstants.INT_NULL
                    && getSelectedEigyoCd() != alarmInfo.getEigyoCd()) {
                isFilter = true;
                break;
            }
            // サービスセンタ
            if (getSelectedScCd() != NullValueConstants.INT_NULL
                    && getSelectedScCd() != alarmInfo.getScCd()) {
                isFilter = true;
                break;
            }
            // ビル
            if (getSelectedBillId() != null
                    && !getSelectedBillId().equals(alarmInfo.getBillId())) {
                isFilter = true;
                break;
            }
            // 資産管理会社（ビル）
            if (getSelectedBillSisnkaiCd() != NullValueConstants.INT_NULL
                    && getSelectedBillSisnkaiCd() != alarmInfo.getKSisnkaiCd()) {
                isFilter = true;
                break;
            }

            // チェックボックス
            // 警報種別（Ｍ系）
            if (isCheckKeihouSbtMn(alarmInfo)) {
                isFilter = true;
                break;
            }
            // チェックボックス
            // 警報種別（Ｂ系）
            if (isCheckKeihouSbtB(alarmInfo)) {
                isFilter = true;
                break;
            }
            // チェックボックス
            // ビル状態
            if (isCheckBilStat(alarmInfo)) {
                isFilter = true;
                break;
            }
        } while (false);

        return isFilter;
    }

    /**
     * <p>[概 要] このフィルタ項目と指定された項目が異なっているかどうかの比較を行い結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param filterObject フィルタ項目
     * @return フィルタ条件が異なっていれば false 同じであれば true
     */
    public boolean isChanged(BilSttnListFilterObject filterObject) {

        if (filterObject == null) {
            return false;
        }

        // エリアコンボボックスアイテム
        if (this.getSelectedSitenCd() != filterObject.getSelectedSitenCd()) {
            return false;
        }
        // 県域コンボボックスアイテム
        if (this.getSelectedEigyoCd() != filterObject.getSelectedEigyoCd()) {
            return false;
        }
        // サービスセンタコンボボックスアイテム
        if (this.getSelectedScCd() != filterObject.getSelectedScCd()) {
            return false;
        }
        // ビルコンボボックスアイテム
        if (isChanged(this.getSelectedBillId(), filterObject.getSelectedBillId())) {
            return false;
        }
        // 資産管理会社（ビル）コンボボックスアイテム
        if (this.getSelectedBillSisnkaiCd() != filterObject.getSelectedBillSisnkaiCd()) {
            return false;
        }

        //ＳＭＪ（Ｍ系）チェックボックスの選択状態
        if (this.isSmjMn() != filterObject.isSmjMn()) {
            return false;
        }
        // ＭＪ（Ｍ系）チェックボックスの選択状態
        if (this.isMjMn() != filterObject.isMjMn()) {
            return false;
        }
        // ＭＮ（Ｍ系）チェックボックスの選択状態
        if (this.isMnMn() != filterObject.isMnMn()) {
            return false;
        }
        // 通信異常（Ｍ系）チェックボックスの選択状態
        if (this.isCommTrblMn() != filterObject.isCommTrblMn()) {
            return false;
        }
        // 停電（Ｍ系）チェックボックスの選択状態
        if (this.isPowerfailMn() != filterObject.isPowerfailMn()) {
            return false;
        }

        //ＳＭＪ（Ｂ系）チェックボックスの選択状態
        if (this.isSmjB() != filterObject.isSmjB()) {
            return false;
        }
        // ＭＪ（Ｂ系）チェックボックスの選択状態
        if (this.isMjB() != filterObject.isMjB()) {
            return false;
        }
        // ＭＮ（Ｂ系）チェックボックスの選択状態
        if (this.isMnB() != filterObject.isMnB()) {
            return false;
        }
        // 通信異常（Ｂ系）チェックボックスの選択状態
        if (this.isCommTrblB() != filterObject.isCommTrblB()) {
            return false;
        }
        // 停電（Ｂ系）チェックボックスの選択状態
        if (this.isPowerfailB() != filterObject.isPowerfailB()) {
            return false;
        }

        // 入局無しチェックボックスの選択状態
        if (this.isEnterStat() != filterObject.isEnterStat()) {
            return false;
        }
        // マスク無しチェックボックスの選択状態
        if (this.isMsk() != filterObject.isMsk()) {
            return false;
        }
        // ENG運転チェックボックスの選択状態
        if (this.isEngOpe() != filterObject.isEngOpe()) {
            return false;
        }
        // ENG故障チェックボックスの選択状態
        if (this.isEngTrbl() != filterObject.isEngTrbl()) {
            return false;
        }
        // 充電中チェックボックスの選択状態
        if (this.isPowerCharge() != filterObject.isPowerCharge()) {
            return false;
        }
        // 放電中チェックボックスの選択状態
        if (this.isPowerDischarge() != filterObject.isPowerDischarge()) {
            return false;
        }

        return true;
    }

    /**
     * <p>[概 要] 警報種別（Ｍ系）がフィルタ対象かどうかのチェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarmInfo 指定された警報情報
     * @return フィルタ対象なら true フィルタ対象外なら false
     */
    private boolean isCheckKeihouSbtMn(BilSttnListFilterAlarmInfo alarmInfo) {

        boolean isFilter = false;

        do {
            // 未選択の場合は対象外
            if (!isSmjMn()
                    && !isMjMn()
                    && !isMnMn()
                    && !isCommTrblMn()
                    && !isPowerfailMn()) {
                break;
            }
            // SMJ(M系)
            if (isSmjMn()) {
                // SMJ(M系)が1件以上の場合
                if (alarmInfo.getSmjMnCnt() > 0) {
                    break;
                }
            }
            // MJ(M系)
            if (isMjMn()) {
                // MJ(M系)が1件以上の場合
                if (alarmInfo.getMjMnCnt() > 0) {
                    break;
                }
            }
            // MN(M系)
            if (isMnMn()) {
                // MN(M系)が1件以上の場合
                if (alarmInfo.getMnMnCnt() > 0) {
                    break;
                }
            }
            // 通信異常(M系)
            if (isCommTrblMn()) {
                // CWK2-0120 MA 修正開始
                // 通信異常(M系)が1件以上の場合 または
                // 通信異常(共有)が1件以上の場合
                //if (alarmInfo.getCommTrblMnCnt() > 0) {
                if (alarmInfo.getCommTrblMnCnt() > 0
                        || alarmInfo.getCommTrblComCnt() > 0) {
                // CWK2-0120 MA 修正終了
                    break;
                }
            }
            // 停電(M系)
            if (isPowerfailMn()) {
                // CWK2-0120 MA 修正開始
                // 停電(M系)が1件以上の場合 または
                // 停電(共有)が1件以上の場合
                //if (alarmInfo.getPowerFailMnCnt() > 0) {
                if (alarmInfo.getPowerFailMnCnt() > 0
                        || alarmInfo.getPowerFailComCnt() > 0) {
                // CWK2-0120 MA 修正終了
                    break;
                }
            }
            isFilter = true;
        } while (false);

        return isFilter;
    }

    /**
     * <p>[概 要] 警報種別（Ｂ系）がフィルタ対象かどうかのチェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarmInfo 指定された警報情報
     * @return フィルタ対象なら true フィルタ対象外なら false
     */
    private boolean isCheckKeihouSbtB(BilSttnListFilterAlarmInfo alarmInfo) {

        boolean isFilter = false;

        do {
            // 未選択の場合は対象外
            if (!isSmjB()
                    && !isMjB()
                    && !isMnB()
                    && !isCommTrblB()
                    && !isPowerfailB()) {
                break;
            }
            // SMJ(B系)
            if (isSmjB()) {
                // SMJ(B系)が1件以上の場合
                if (alarmInfo.getSmjBCnt() > 0) {
                    break;
                }
            }
            // MJ(B系)
            if (isMjB()) {
                // CWK2-0120 MA 修正開始
                // MJ(B系)が1件以上の場合 または
                // MJ(B系)(共有)が1件以上の場合
                //if (alarmInfo.getMjBCnt() > 0) {
                if (alarmInfo.getMjBCnt() > 0
                        || alarmInfo.getMjBComCnt() > 0) {
                // CWK2-0120 MA 修正終了
                    break;
                }
            }
            // MN(B系)
            if (isMnB()) {
                // CWK2-0120 MA 修正開始
                // MN(B系)が1件以上の場合 または
                // MN(B系)(共有)が1件以上の場合
                //if (alarmInfo.getMnBCnt() > 0) {
                if (alarmInfo.getMnBCnt() > 0
                        || alarmInfo.getMnBComCnt() > 0) {
                // CWK2-0120 MA 修正終了
                    break;
                }
            }
            // 通信異常(B系)
            if (isCommTrblB()) {
                // CWK2-0120 MA 修正開始
                // 通信異常(B系)が1件以上の場合 または
                // 通信異常(B系)(共有)が1件以上の場合
                //if (alarmInfo.getCommTrblBCnt() > 0) {
                if (alarmInfo.getCommTrblBCnt() > 0
                        || alarmInfo.getCommTrblBComCnt() > 0) {
                // CWK2-0120 MA 修正終了
                    break;
                }
            }
            // 停電(B系)
            if (isPowerfailB()) {
                // 停電(B系)が1件以上の場合
                if (alarmInfo.getPowerFailBCnt() > 0) {
                    break;
                }
            }
            isFilter = true;
        } while (false);

        return isFilter;
    }

    /**
     * <p>[概 要] ビル状態がフィルタ対象かどうかのチェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarmInfo 指定された警報情報
     * @return フィルタ対象なら true フィルタ対象外なら false
     */
    private boolean isCheckBilStat(BilSttnListFilterAlarmInfo alarmInfo) {

        boolean isFilter = false;

        do {

            // 未選択の場合は対象外
            if (!isEnterStat()
                    && !isMsk()
                    && !isEngOpe()
                    && !isEngTrbl()
                    && !isPowerCharge()
                    && !isPowerDischarge()) {
                break;
            }
            // 入局無し
            if (isEnterStat()) {
                // 入局状態が0件以下の場合
                if (alarmInfo.getEnterStat() <= 0) {
                    break;
                }
            }
            // マスク無し
            if (isMsk()) {
                // 警報マスク設定フラグが0件以下の場合
                if (alarmInfo.getKeihoMskSetupFlg() <= 0) {
                    break;
                }
            }
            // ＥＮＧ運転
            if (isEngOpe()) {
                // CWK2-0120 MA 修正開始
                // ＥＮＧ運転件数が0件以上の場合 または
                // ＥＮＧ運転(共有)件数が0件以上の場合
                //if (alarmInfo.getEngOpeCnt() > 0) {
                if (alarmInfo.getEngOpeCnt() > 0
                        || alarmInfo.getEngOpeComCnt() > 0) {
                // CWK2-0120 MA 修正終了
                    break;
                }
            }
            // ＥＮＧ故障
            if (isEngTrbl()) {
                // CWK2-0120 MA 修正開始
                // ＥＮＧ故障件数が0件以上の場合 または
                // ＥＮＧ故障(共有)件数が0件以上の場合
                //if (alarmInfo.getEngTrblCnt() > 0) {
                if (alarmInfo.getEngTrblCnt() > 0
                        || alarmInfo.getEngTrblComCnt() > 0) {
                // CWK2-0120 MA 修正終了
                    break;
                }
            }
            // 充電中
            if (isPowerCharge()) {
                // 充電中件数が0件以上の場合
                if (alarmInfo.getAccumuChgCnt() > 0) {
                    break;
                }
            }
            // 放電中
            if (isPowerDischarge()) {
                // 放電中件数が0件以上の場合
                if (alarmInfo.getAccumuDischgCnt() > 0) {
                    break;
                }
            }
            isFilter = true;
        } while (false);

        return isFilter;
    }

    /**
     * <p>[概 要] ２つの文字列の code1 と code2 が異なるかどうかの比較を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param code1 String
     * @param code2 String
     * @return 異なっていれば true 一致すれば false
     */
    private static boolean isChanged(String code1, String code2) {

        if (code1 == null && code2 == null) {
            return false;
        }
        if (code1 == null || code2 == null) {
            return true;
        }
        return !code1.equals(code2);
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        // エリア
        sb.append("selectedSitenCd = ");
        sb.append(selectedSitenCd);

        // 県域支店
        sb.append(", selectedEigyoCd = ");
        sb.append(selectedEigyoCd);

        // サービスセンタ
        sb.append(", selectedScCd = ");
        sb.append(selectedScCd);

        // ビル
        sb.append(", selectedBillId = ");
        sb.append(selectedBillId);

        // 資産管理会社（ビル）
        sb.append(", selectedBillSisnkaiCd = ");
        sb.append(selectedBillSisnkaiCd);

        // SMJ(M系)
        sb.append(", smjMn = ");
        sb.append(smjMn);

        // MJ(M系)
        sb.append(", mjMn = ");
        sb.append(mjMn);

        // MN(M系)
        sb.append(", mnMn = ");
        sb.append(mnMn);

        // 通信異常(M系)
        sb.append(", commTrblMn = ");
        sb.append(commTrblMn);

        // 停電(M系)
        sb.append(", powerfailMn = ");
        sb.append(powerfailMn);

        // SMJ(B系)
        sb.append(", smjB = ");
        sb.append(smjB);

        // MJ(B系)
        sb.append(", mjB = ");
        sb.append(mjB);

        // MN(B系)
        sb.append(", mnB = ");
        sb.append(mnB);

        // 通信異常(B系)
        sb.append(", commTrblB = ");
        sb.append(commTrblB);

        // 停電(B系)
        sb.append(", powerfailB = ");
        sb.append(powerfailB);

        // 入局無し
        sb.append(", enterStat = ");
        sb.append(enterStat);

        // マスク無し
        sb.append(", msk = ");
        sb.append(msk);

        // ENG運転
        sb.append(", engOpe = ");
        sb.append(engOpe);

        // ENG故障
        sb.append(", engTrbl = ");
        sb.append(engTrbl);

        // 充電中
        sb.append(", powerCharge = ");
        sb.append(powerCharge);

        // 放電中
        sb.append(", powerDischarge = ");
        sb.append(powerDischarge);

        return sb.toString();
    }
}

/*
 * $Log: BilSttnListFilterObject.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common;

import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.SikenFlgConstants;
import jp.co.ntt_f.ops.common.constants.SinsetuFlgConstants;
import jp.co.ntt_f.ops.common.constants.TikiTansiSbtCdConstants;


/**
 * <p>[概 要] 発生状況一覧用のフィルタ項目オブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 */
public final class GenSttnListFilterObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GenSttnListFilterObject.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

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
     * 選択された資産管理会社（設備）コンボボックスアイテムのコードです。
     */
    private int selectedEquipSisnkaiCd = NullValueConstants.INT_NULL;

    /**
     * ＳＭＪチェックボックスの選択状態です。
     */
    private boolean smj;

    /**
     * ＭＪチェックボックスの選択状態です。
     */
    private boolean mj;

    /**
     * ＭＮチェックボックスの選択状態です。
     */
    private boolean mn;

    /**
     * 通信異常チェックボックスの選択状態です。
     */
    private boolean commTrbl;

    /**
     * 停電チェックボックスの選択状態です。
     */
    private boolean powerfail;

    /**
     * ENG故障チェックボックスの選択状態です。
     */
    private boolean engTrbl;

    /**
     * 放電チェックボックスの選択状態です。
     */
    private boolean discharge;

    /**
     * 試験チェックボックスの選択状態です。
     */
    private boolean test;

    /**
     * 新設チェックボックスの選択状態です。
     */
    private boolean newT;

    /**
     * 診断チェックボックスの選択状態です。
     */
    private boolean check;

    /**
     * 初期状態を示すフラグです。
     */
    private boolean initFlg;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public GenSttnListFilterObject() {

    }

    /**
     * <p>[概 要] ブロック支店ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店ＣＤ
     */
    public int getSelectedSitenCd() {
        return selectedSitenCd;
    }

    /**
     * <p>[概 要] ブロック支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSelectedSitenCd ブロック支店ＣＤ
     */
    public void setSelectedSitenCd(int newSelectedSitenCd) {
        selectedSitenCd = newSelectedSitenCd;
    }

    /**
     * <p>[概 要] 県域支店ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店ＣＤ
     */
    public int getSelectedEigyoCd() {
        return selectedEigyoCd;
    }

    /**
     * <p>[概 要] 県域支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSelectedEigyoCd 県域支店ＣＤ
     */
    public void setSelectedEigyoCd(int newSelectedEigyoCd) {
        selectedEigyoCd = newSelectedEigyoCd;
    }

    /**
     * <p>[概 要] サービスセンタＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタＣＤ
     */
    public int getSelectedScCd() {
        return selectedScCd;
    }

    /**
     * <p>[概 要] サービスセンタＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSelectedScCd サービスセンタＣＤ
     */
    public void setSelectedScCd(int newSelectedScCd) {
        selectedScCd = newSelectedScCd;
    }

    /**
     * <p>[概 要] ビルＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルＩＤ
     */
    public String getSelectedBillId() {
        return selectedBillId;
    }

    /**
     * <p>[概 要] ビルＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSelectedBillId ビルＩＤ
     */
    public void setSelectedBillId(String newSelectedBillId) {
        selectedBillId = newSelectedBillId;
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤ（ビル）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社ＣＤ（ビル）
     */
    public int getSelectedBillSisnkaiCd() {
        return selectedBillSisnkaiCd;
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤ（ビル）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSelectedBillSisnkaiCd 資産管理会社ＣＤ（ビル）
     */
    public void setSelectedBillSisnkaiCd(int newSelectedBillSisnkaiCd) {
        selectedBillSisnkaiCd = newSelectedBillSisnkaiCd;
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤ（設備）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社ＣＤ（設備）
     */
    public int getSelectedEquipSisnkaiCd() {
        return selectedEquipSisnkaiCd;
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤ（設備）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSelectedEquipSisnkaiCd 資産管理会社ＣＤ（設備）
     */
    public void setSelectedEquipSisnkaiCd(int newSelectedEquipSisnkaiCd) {
        selectedEquipSisnkaiCd = newSelectedEquipSisnkaiCd;
    }

    /**
     * <p>[概 要] ＳＭＪチェックボックスの選択状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＳＭＪチェックボックスの選択状態
     */
    public boolean isSmj() {

        return smj;
    }

    /**
     * <p>[概 要] ＳＭＪチェックボックスの選択状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSmj ＳＭＪチェックボックスの選択状態
     */
    public void setSmj(boolean newSmj) {

        smj = newSmj;
    }

    /**
     * <p>[概 要] ＭＪチェックボックスの選択状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＭＪチェックボックスの選択状態
     */
    public boolean isMj() {

        return mj;
    }

    /**
     * <p>[概 要] ＭＪチェックボックスの選択状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMj ＭＪチェックボックスの選択状態
     */
    public void setMj(boolean newMj) {

        mj = newMj;
    }

    /**
     * <p>[概 要] ＭＮチェックボックスの選択状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＭＮチェックボックスの選択状態
     */
    public boolean isMn() {

        return mn;
    }

    /**
     * <p>[概 要] ＭＮチェックボックスの選択状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMn ＭＮチェックボックスの選択状態
     */
    public void setMn(boolean newMn) {

        mn = newMn;
    }

    /**
     * <p>[概 要] 通信異常チェックボックスの選択状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通信異常チェックボックスの選択状態
     */
    public boolean isCommTrbl() {

        return commTrbl;
    }

    /**
     * <p>[概 要] 通信異常チェックボックスの選択状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCommTrbl 通信異常チェックボックスの選択状態
     */
    public void setCommTrbl(boolean newCommTrbl) {

        commTrbl = newCommTrbl;
    }

    /**
     * <p>[概 要] 停電チェックボックスの選択状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電チェックボックスの選択状態
     */
    public boolean isPowerfail() {

        return powerfail;
    }

    /**
     * <p>[概 要] 停電チェックボックスの選択状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPowerfail 停電チェックボックスの選択状態
     */
    public void setPowerfail(boolean newPowerfail) {

        powerfail = newPowerfail;
    }

    /**
     * <p>[概 要] ENG故障チェックボックスの選択状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ENG故障チェックボックスの選択状態
     */
    public boolean isEngTrbl() {
        return engTrbl;
    }

    /**
     * <p>[概 要] ENG故障チェックボックスの選択状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEngTrbl ENG故障チェックボックスの選択状態
     */
    public void setEngTrbl(boolean newEngTrbl) {
        engTrbl = newEngTrbl;
    }

    /**
     * <p>[概 要] 放電チェックボックスの選択状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 放電チェックボックスの選択状態
     */
    public boolean isDischarge() {
        return discharge;
    }

    /**
     * <p>[概 要] 放電チェックボックスの選択状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDischarge 放電チェックボックスの選択状態
     */
    public void setDischarge(boolean newDischarge) {
        discharge = newDischarge;
    }

    /**
     * <p>[概 要] 試験チェックボックスの選択状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 試験中チェックボックスの選択状態
     */
    public boolean isTest() {

        return test;
    }

    /**
     * <p>[概 要] 試験チェックボックスの選択状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTest 試験中チェックボックスの選択状態
     */
    public void setTest(boolean newTest) {

        test = newTest;
    }

    /**
     * <p>[概 要] 新設チェックボックスの選択状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新設チェックボックスの選択状態
     */
    public boolean isNewT() {

        return newT;
    }

    /**
     * <p>[概 要] 新設チェックボックスの選択状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewT 新設チェックボックスの選択状態
     */
    public void setNewT(boolean newNewT) {

        newT = newNewT;
    }

    /**
     * <p>[概 要] 診断チェックボックスの選択状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 診断チェックボックスの選択状態
     */
    public boolean isCheck() {
        return check;
    }

    /**
     * <p>[概 要] 診断チェックボックスの選択状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCheck 診断チェックボックスの選択状態
     */
    public void setCheck(boolean newCheck) {
        check = newCheck;
    }

    /**
     * <p>[概 要] 初期表示フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初期表示フラグ
     */
    public boolean isInitFlg() {
        return initFlg;
    }

    /**
     * <p>[概 要] 初期表示フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newInitFlg 初期表示フラグ
     */
    public void setInitFlg(boolean newInitFlg) {
        initFlg = newInitFlg;
    }

    /**
     * <p>[概 要] 指定された警報情報がフィルタ条件に含まれているかどうかの判定を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarmInfo 指定された警報情報
     * @param tikitansisbtCd 地気端子種別 CD
     * @return フィルタ対象なら true, フィルタ対象外なら false
     */
    public boolean isFilterTableRow(AbstractGenSttnListAlarmInfo alarmInfo, int tikitansisbtCd) {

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
            // 資産管理会社（設備）
            if (getSelectedEquipSisnkaiCd() != NullValueConstants.INT_NULL
                    && getSelectedEquipSisnkaiCd() != alarmInfo.getSSisnkaiCd()) {
                isFilter = true;
                break;
            }

            // チェックボックス
            // 警報種別
            if (isCheckKeihouSbt(alarmInfo, tikitansisbtCd)) {
                isFilter = true;
                break;
            }
            // 設備状態
            if (isCheckEquipStat(alarmInfo)) {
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
    public boolean isChanged(GenSttnListFilterObject filterObject) {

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
        // 資産管理会社（設備）コンボボックスアイテム
        if (this.getSelectedEquipSisnkaiCd() != filterObject.getSelectedEquipSisnkaiCd()) {
            return false;
        }

        //ＳＭＪチェックボックスの選択状態
        if (this.isSmj() != filterObject.isSmj()) {
            return false;
        }
        // ＭＪチェックボックスの選択状態
        if (this.isSmj() != filterObject.isSmj()) {
            return false;
        }
        // ＭＮチェックボックスの選択状態
        if (this.isMn() != filterObject.isMn()) {
            return false;
        }
        // 通信異常チェックボックスの選択状態
        if (this.isCommTrbl() != filterObject.isCommTrbl()) {
            return false;
        }
        // 停電チェックボックスの選択状態
        if (this.isPowerfail() != filterObject.isPowerfail()) {
            return false;
        }
        // ENG故障チェックボックスの選択状態
        if (this.isEngTrbl() != filterObject.isEngTrbl()) {
            return false;
        }
        // 放電チェックボックスの選択状態
        if (this.isDischarge() != filterObject.isDischarge()) {
            return false;
        }

        // 試験チェックボックスの選択状態
        if (this.isTest() != filterObject.isTest()) {
            return false;
        }
        // 新設チェックボックスの選択状態
        if (this.isNewT() != filterObject.isNewT()) {
            return false;
        }
        // 診断チェックボックスの選択状態
        if (this.isCheck() != filterObject.isCheck()) {
            return false;
        }

        return true;
    }

    /**
     * <p>[概 要] 警報種別がフィルタ対象かどうかのチェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarmInfo 指定された警報情報
     * @param tikitansisbtCd 地気端子種別 CD
     * @return フィルタ対象なら true フィルタ対象外なら false
     */
    private boolean isCheckKeihouSbt(AbstractGenSttnListAlarmInfo alarmInfo, int tikitansisbtCd) {

        boolean isFilter = false;

        do {
            // 未選択の場合は対象外
            if (!isSmj()
                    && !isMj()
                    && !isMn()
                    && !isCommTrbl()
                    && !isPowerfail()
                    && !isEngTrbl()
                    && !isDischarge()) {
                break;
            }
            // SMJ
            if (isSmj()) {
                // 警報種別CDが「SMJ」
                if (alarmInfo.getKeihousbtCd() == KeihouSbtCdConstants.SMJ) {
                    break;
                }
            }
            // MJ
            if (isMj()) {
                // 警報種別CDが「MJ」
                if (alarmInfo.getKeihousbtCd() == KeihouSbtCdConstants.MJ) {
                    break;
                }
            }
            // MN
            if (isMn()) {
                // 警報種別CDが「MN」
                if (alarmInfo.getKeihousbtCd() == KeihouSbtCdConstants.MN) {
                    break;
                }
            }
            // 通信異常
            if (isCommTrbl()) {
                // 警報種別CDが「通信異常」
                if (alarmInfo.getKeihousbtCd() == KeihouSbtCdConstants.COMM_TROUBLE) {
                    break;
                }
            }
            // 停電
            if (isPowerfail()) {
                // 警報種別CDが「停電」
                if (alarmInfo.getKeihousbtCd() == KeihouSbtCdConstants.POWER_FAILURE) {
                    break;
                }
            }
            // ENG故障
            if (isEngTrbl()) {
                // 地気端子種別CDが「ENG故障」
                if (tikitansisbtCd == TikiTansiSbtCdConstants.ENGINE_TROUBLE) {
                    break;
                }
            }
            // 放電
            if (isDischarge()) {
                // 地気端子種別CDが「蓄電池放電」だった場合
                if (tikitansisbtCd == TikiTansiSbtCdConstants.BATTERY_DISCHARGE) {
                    break;
                }
            }
            isFilter = true;
        } while (false);

        return isFilter;
    }

    /**
     * <p>[概 要] 設備状態がフィルタ対象かどうかのチェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarmInfo 指定された警報情報
     * @return フィルタ対象なら true フィルタ対象外なら false
     */
    private boolean isCheckEquipStat(AbstractGenSttnListAlarmInfo alarmInfo) {

        boolean isFilter = false;

        do {

            // 未選択の場合は対象外
            if (!isTest()
                    && !isNewT()
                    && !isCheck()) {
                break;
            }
            // 試験
            if (isTest()) {
                // 試験中フラグが「試験中」だった場合
                if (alarmInfo.getNewestSikenFlg() == SikenFlgConstants.FLAG_ON) {
                    break;
                }
            }
            // 新設
            if (isNewT()) {
                // 新設中試験モードフラグが「新設中」だった場合
                if (alarmInfo.getNewestSinsetuFlg() == SinsetuFlgConstants.FLAG_ON) {
                    break;
                }
            }
            // 診断
            if (isCheck()) {
                // 診断グループ識別がnullでなかった場合
                if (alarmInfo.getGenShindanG() != null) {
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

        // ブロック支店 CD
        sb.append("selectedSitenCd = ");
        sb.append(selectedSitenCd);

        // 営業支店 CD
        sb.append(", selectedEigyoCd = ");
        sb.append(selectedEigyoCd);

        // サービスセンタ CD
        sb.append(", selectedScCd = ");
        sb.append(selectedScCd);

        // ビル ID
        sb.append(", selectedBillId = ");
        sb.append(selectedBillId);

        // 資産管理会社 CD（ビル）
        sb.append(", selectedBillSisnkaiCd = ");
        sb.append(selectedBillSisnkaiCd);

        // 資産管理会社 CD（設備）
        sb.append(", selectedEquipSisnkaiCd = ");
        sb.append(selectedEquipSisnkaiCd);

        // SMJ
        sb.append(", smj = ");
        sb.append(smj);

        // MJ
        sb.append(", mj = ");
        sb.append(mj);

        // MN
        sb.append(", mn = ");
        sb.append(mn);

        // 通信異常
        sb.append(", commTrbl = ");
        sb.append(commTrbl);

        // ENG故障
        sb.append(", engTrbl = ");
        sb.append(engTrbl);

        // 停電
        sb.append(", powerfail = ");
        sb.append(powerfail);

        // 試験
        sb.append(", test = ");
        sb.append(test);

        // 新設
        sb.append(", newT = ");
        sb.append(newT);

        // 診断
        sb.append(", check = ");
        sb.append(check);

        // 初期表示フラグ
        sb.append(", initFlg = ");
        sb.append(initFlg);

        return sb.toString();
    }
}

/*
 * $Log: GenSttnListFilterObject.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
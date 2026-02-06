package jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.regintmeasdisp;

import java.util.HashSet;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.DispEquipInfoBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.EquipInfoBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.IBilInfo;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.ReceptEquipGokiListInfoBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.ReceptEquipInfoBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.SupplyInfoGetRsltBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.SystemNumInfoBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 定間隔計測表示画面のフィルタ項目オジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, JClass 6.3</p>
 * <p>[履 歴] 2007/02/07 CWK2-0057S後 バグ修正</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2007/02/07 重井 真 CWK2-0057S後 バグ修正
 */
public final class FilterObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FilterObject.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
        .getMessageHandlingHelper(FilterObject.class);

    /**
     * 製造段階のデバッグログを出力するフラグです。
     */
    static final boolean debug = false;

    /**
     * 群・設備・号器指定ラジオボタン選択状態を表します。
     */
    static final int OPTION_GUN_EQUIP_GOKI = 0;

    /**
     * 蓄電池・エンジン指定ラジオボタン選択状態を表します。
     */
    static final int OPTION_STRGBAT_ENG = 1;

    /**
     * 収容装置指定ラジオボタン選択状態を表します。
     */
    static final int OPTION_RECEPT_EQUIP = 2;

    /**
     * 選択されたフロアコンボボックスアイテムのコードです。
     */
    private int selectedFloorCd = NullValueConstants.INT_NULL;

    /**
     * 選択されたシステム番号コンボボックスアイテムのコードです。
     */
    private String selectedSystemNum;

    /**
     * 選択された供給先コンボボックスアイテムのコードです。
     */
    private int selectedSupplyCd = NullValueConstants.INT_NULL;

    /**
     * 選択された資産管理会社コンボボックスアイテムのコードです。
     */
    private int selectedSisnkaiCd = NullValueConstants.INT_NULL;

    /**
     * 設備フィルタオプションです。
     * 0:OPTION_GUN_EQUIP_GOKI 群・設備・号器指定ラジオボタンの選択状態
     * 1:OPTION_STRGBAT_ENG 蓄電池・エンジン指定ラジオボタンの選択状態
     * 2:OPTION_RECEPT_EQUIP 収容装置指定ラジオボタンの選択状態
     */
    private int equipFilterOption;

    /**
     * 選択された設備群コンボボックスアイテムです。
     */
    private int selectedSotignCd = NullValueConstants.INT_NULL;

    /**
     * 選択された設備・号器コンボボックスアイテム「装置ＩＤ」です。
     */
    private String selectedEquipGokiDivId;

    /**
     * 蓄電池供給設備チェックボックスの選択状態です。
     */
    private boolean strgbatSupplyEquip;

    /**
     * エンジン設備チェックボックスの選択状態です。
     */
    private boolean engEquip;

    /**
     * Ｍ系・簡易ＲＥ識別フラグ「Ｍ系ラジオボタン選択状態」を表します。
     */
    static final int OPTION_M = 0;

    /**
     * Ｍ系・簡易ＲＥ識別フラグ「Ｂ系ラジオボタン選択状態」を表します。
     */
    static final int OPTION_B = 1;

    /**
     * Ｍ系・簡易ＲＥ識別フラグです。
     */
    private int mREFlag;

    /**
     * 警報チェックボックスの選択状態です。
     */
    private boolean alarm;

    /**
     * 警報種別チェックボックスの選択状態です。
     */
    private boolean alarmKind;

    /**
     * 警報マスク中チェックボックスの選択状態です。
     */
    private boolean alarmMask;

    /**
     * 設備状態指定チェックボックスの選択状態です。
     */
    private boolean equipStat;

    /**
     * 計測値チェックボックスの選択状態です。
     */
    private boolean measValue;

    /**
     * 新設中チェックボックスの選択状態です。
     */
    private boolean newT;

    /**
     * ビル区分です。
     */
    private int bilDiv = 0;

    /**
     * 選択された収容装置・号器コンボボックスアイテム「収容ビルＩＤ」です。
     */
    private String receptBillId;

    /**
     * 選択された収容装置・号器コンボボックスアイテム「収容監視装置ＩＤ」です。
     */
    private String receptDivId;

    /**
     * 選択された収容装置・号器コンボボックスアイテム「収容種別」です。
     * ００：全収容単位
     * １１：センタ接続装置（全て）
     * １２：センタ接続装置直収
     * ２０：情報転送装置（ＲＥ）
     * ３０：情報転送装置（仮想ＲＥ）
     * ４０：全ＳＮＭＰ設備
     * ５０：簡易ＲＥ
     * ６０：Ｂ系収容なし
     */
    private int receptKind = NullValueConstants.INT_NULL;

    /**
     * ＳＭＪチェックボックスの選択状態です。
     */
    private boolean smj;

    /**
     * ＭＪチェックボックスの選択状態です。
     */
    private boolean mj;

    /**
     * 通信異常チェックボックスの選択状態です。
     */
    private boolean commTrbl;

    /**
     * 停電チェックボックスの選択状態です。
     */
    private boolean powerfail;

    /**
     * ＭＮチェックボックスの選択状態です。
     */
    private boolean mn;

    /**
     * ＳＴチェックボックスの選択状態です。
     */
    private boolean st;

    /**
     * ＵＳチェックボックスの選択状態です。
     */
    private boolean us;

    /**
     * ＤＩチェックボックスの選択状態です。
     */
    private boolean di;

    /**
     * 蓄電池名称チェックボックスの選択状態です。
     */
    private boolean strgbatNm;

    /**
     * 試験中チェックボックスの選択状態です。
     */
    private boolean test;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    FilterObject() {

    }

    /**
     * <p>[概 要] 設備フィルタオプションを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備フィルタオプション
     */
    public int getEquipFilterOption() {

        return equipFilterOption;
    }

    /**
     * <p>[概 要] Ｍ系・簡易ＲＥ識別フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return Ｍ系・簡易ＲＥ識別フラグ
     */
    public int getMREFlag() {

        return mREFlag;
    }

    /**
     * <p>[概 要] 選択された収容装置・号器コンボボックスアイテム「収容ビルＩＤ」を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 選択された収容装置・号器コンボボックスアイテム「収容ビルＩＤ」
     */
    public String getReceptBillId() {

        return receptBillId;
    }

    /**
     * <p>[概 要] 選択された収容装置・号器コンボボックスアイテム「収容監視装置ＩＤ」を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 選択された収容装置・号器コンボボックスアイテム「収容監視装置ＩＤ」
     */
    public String getReceptDivId() {

        return receptDivId;
    }

    /**
     * <p>[概 要] 選択された収容装置・号器コンボボックスアイテム「収容種別」を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 選択された収容装置・号器コンボボックスアイテム「収容種別」
     */
    public int getReceptKind() {

        return receptKind;
    }

    /**
     * <p>[概 要] 選択された設備・号器コンボボックスアイテムの監視装置ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 選択された設備・号器コンボボックスアイテムの監視装置ＩＤ
     */
    public String getSelectedEquipGokiDivId() {

        return selectedEquipGokiDivId;
    }

    /**
     * <p>[概 要] 選択されたフロアコンボボックスアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 選択されたフロアコンボボックスアイテム
     */
    public int getSelectedFloorCd() {

        return selectedFloorCd;
    }

    /**
     * <p>[概 要] 選択された資産管理会社コンボボックスアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 選択された資産管理会社コンボボックスアイテム
     */
    public int getSelectedSisnkaiCd() {

        return selectedSisnkaiCd;
    }

    /**
     * <p>[概 要] 選択された設備群コンボボックスアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 選択された設備群コンボボックスアイテム
     */
    public int getSelectedSotignCd() {

        return selectedSotignCd;
    }

    /**
     * <p>[概 要] 選択された供給先コンボボックスアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 選択された供給先コンボボックスアイテム
     */
    public int getSelectedSupplyCd() {

        return selectedSupplyCd;
    }

    /**
     * <p>[概 要] 選択されたシステム番号コンボボックスアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 選択されたシステム番号コンボボックスアイテム
     */
    public String getSelectedSystemNum() {

        return selectedSystemNum;
    }

    /**
     * <p>[概 要] 警報種別チェックボックスの選択状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別チェックボックスの選択状態
     */
    public boolean isAlarm() {

        return alarm;
    }

    /**
     * <p>[概 要] 警報種別チェックボックスの選択状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別チェックボックスの選択状態
     */
    public boolean isAlarmKind() {

        return alarmKind;
    }

    /**
     * <p>[概 要] 警報マスク中チェックボックスの選択状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報マスク中チェックボックスの選択状態
     */
    public boolean isAlarmMask() {

        return alarmMask;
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
     * <p>[概 要] ＤＩチェックボックスの選択状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＤＩチェックボックスの選択状態
     */
    public boolean isDi() {

        return di;
    }

    /**
     * <p>[概 要] エンジン設備チェックボックスの選択状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エンジン設備チェックボックスの選択状態
     */
    public boolean isEngEquip() {

        return engEquip;
    }

    /**
     * <p>[概 要] 設備状態指定チェックボックスの選択状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備状態指定チェックボックスの選択状態
     */
    public boolean isEquipStat() {

        return equipStat;
    }

    /**
     * <p>[概 要] 計測値チェックボックスの選択状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値チェックボックスの選択状態
     */
    public boolean isMeasValue() {

        return measValue;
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
     * <p>[概 要] ＭＮチェックボックスの選択状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＭＮチェックボックスの選択状態
     */
    public boolean isMn() {

        return mn;
    }

    /**
     * <p>[概 要] 新設中チェックボックスの選択状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新設中チェックボックスの選択状態
     */
    public boolean isNewT() {

        return newT;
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
     * <p>[概 要] ＳＭＪチェックボックスの選択状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＳＭＪチェックボックスの選択状態
     */
    public boolean isSmj() {

        return smj;
    }

    /**
     * <p>[概 要] ＳＴチェックボックスの選択状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＳＴチェックボックスの選択状態
     */
    public boolean isSt() {

        return st;
    }

    /**
     * <p>[概 要] 蓄電池名称チェックボックスの選択状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 蓄電池名称チェックボックスの選択状態
     */
    public boolean isStrgbatNm() {

        return strgbatNm;
    }

    /**
     * <p>[概 要] 蓄電池供給設備チェックボックスの選択状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 蓄電池供給設備チェックボックスの選択状態
     */
    public boolean isStrgbatSupplyEquip() {

        return strgbatSupplyEquip;
    }

    /**
     * <p>[概 要] 試験中チェックボックスの選択状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 試験中チェックボックスの選択状態
     */
    public boolean isTest() {

        return test;
    }

    /**
     * <p>[概 要] ＵＳチェックボックスの選択状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＵＳチェックボックスの選択状態
     */
    public boolean isUs() {

        return us;
    }

    /**
     * <p>[概 要] 警報チェックボックスの選択状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarm 警報チェックボックスの選択状態
     */
    public void setAlarm(boolean newAlarm) {

        alarm = newAlarm;
    }

    /**
     * <p>[概 要] 警報種別チェックボックスの選択状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmKind 警報種別チェックボックスの選択状態
     */
    public void setAlarmKind(boolean newAlarmKind) {

        alarmKind = newAlarmKind;
    }

    /**
     * <p>[概 要] 警報マスク中チェックボックスの選択状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmMask 警報マスク中チェックボックスの選択状態
     */
    public void setAlarmMask(boolean newAlarmMask) {

        alarmMask = newAlarmMask;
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
     * <p>[概 要] ＤＩチェックボックスの選択状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDi ＤＩチェックボックスの選択状態
     */
    public void setDi(boolean newDi) {

        di = newDi;
    }

    /**
     * <p>[概 要] エンジン設備チェックボックスの選択状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEngEquip エンジン設備チェックボックスの選択状態
     */
    public void setEngEquip(boolean newEngEquip) {

        engEquip = newEngEquip;
    }

    /**
     * <p>[概 要] 設備フィルタオプションを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEquipFilterOption 設備フィルタオプション
     */
    public void setEquipFilterOption(int newEquipFilterOption) {

        equipFilterOption = newEquipFilterOption;
    }

    /**
     * <p>[概 要] エンジン設備チェックボックスの選択状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEquipStat エンジン設備チェックボックスの選択状態
     */
    public void setEquipStat(boolean newEquipStat) {

        equipStat = newEquipStat;
    }

    /**
     * <p>[概 要] 計測値チェックボックスの選択状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMeasValue 計測値チェックボックスの選択状態
     */
    public void setMeasValue(boolean newMeasValue) {

        measValue = newMeasValue;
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
     * <p>[概 要] ＭＮチェックボックスの選択状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMn ＭＮチェックボックスの選択状態
     */
    public void setMn(boolean newMn) {

        mn = newMn;
    }

    /**
     * <p>[概 要] Ｍ系・簡易ＲＥ識別フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFlag Ｍ系・簡易ＲＥ識別フラグ
     */
    public void setMREFlag(int newFlag) {

        mREFlag = newFlag;
    }

    /**
     * <p>[概 要] 新設中チェックボックスの選択状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewT 新設中チェックボックスの選択状態
     */
    public void setNewT(boolean newNewT) {

        newT = newNewT;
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
     * <p>[概 要] 選択された収容装置・号器コンボボックスアイテムの「収容ビルＩＤ」を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param currentBillId 現在画面表示しているビルID
     * @param newReceptBillId 選択された収容装置・号器コンボボックスアイテム「収容ビルＩＤ」
     */
    public void setReceptBillId(String currentBillId, String newReceptBillId) {

        receptBillId = newReceptBillId;
        if (receptBillId == null || currentBillId.equals(newReceptBillId)) {
            // 自ビル
            bilDiv = IBilInfo.BILL_DIV_THIS;
        } else {
            // 他ビル
            bilDiv = IBilInfo.BILL_DIV_OTHER;
        }
    }

    /**
     * <p>[概 要] 選択された収容装置・号器コンボボックスアイテム「収容監視装置ＩＤ」を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReceptDivId 選択された収容装置・号器コンボボックスアイテム「収容監視装置ＩＤ」
     */
    public void setReceptDivId(String newReceptDivId) {

        receptDivId = newReceptDivId;
    }

    /**
     * <p>[概 要] 選択された収容装置・号器コンボボックスアイテム「収容種別」を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReceptKind 選択された収容装置・号器コンボボックスアイテム「収容種別」
     */
    public void setReceptKind(int newReceptKind) {

        receptKind = newReceptKind;
    }

    /**
     * <p>[概 要] 選択された設備・号器コンボボックスアイテムを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSelectedEquipGokiDivId 選択された設備・号器コンボボックスアイテム
     */
    public void setSelectedEquipGokiDivId(String newSelectedEquipGokiDivId) {

        selectedEquipGokiDivId = newSelectedEquipGokiDivId;
    }

    /**
     * <p>[概 要] 選択されたフロアコンボボックスアイテムを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSelectedFloorCd 選択されたフロアコンボボックスアイテム
     */
    public void setSelectedFloorCd(int newSelectedFloorCd) {

        selectedFloorCd = newSelectedFloorCd;
    }

    /**
     * <p>[概 要] 選択された資産管理会社コンボボックスアイテムを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSelectedSisnkaiCd 選択された資産管理会社コンボボックスアイテム
     */
    public void setSelectedSisnkaiCd(int newSelectedSisnkaiCd) {

        selectedSisnkaiCd = newSelectedSisnkaiCd;
    }

    /**
     * <p>[概 要] 選択された設備群コンボボックスアイテムを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSelectedSotignCd 選択された設備群コンボボックスアイテム
     */
    public void setSelectedSotignCd(int newSelectedSotignCd) {

        selectedSotignCd = newSelectedSotignCd;
    }

    /**
     * <p>[概 要] 選択された供給先コンボボックスアイテムを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSelectedSupplyCd 選択された供給先コンボボックスアイテム
     */
    public void setSelectedSupplyCd(int newSelectedSupplyCd) {

        selectedSupplyCd = newSelectedSupplyCd;
    }

    /**
     * <p>[概 要] 選択されたシステム番号コンボボックスアイテムを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSelectedSystemNum 選択されたシステム番号コンボボックスアイテム
     */
    public void setSelectedSystemNum(String newSelectedSystemNum) {

        selectedSystemNum = newSelectedSystemNum;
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
     * <p>[概 要] ＳＴチェックボックスの選択状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSt ＳＴチェックボックスの選択状態
     */
    public void setSt(boolean newSt) {

        st = newSt;
    }

    /**
     * <p>[概 要] 蓄電池名称チェックボックスの選択状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newStrgbatNm 蓄電池名称チェックボックスの選択状態
     */
    public void setStrgbatNm(boolean newStrgbatNm) {

        strgbatNm = newStrgbatNm;
    }

    /**
     * <p>[概 要] 蓄電池供給設備チェックボックスの選択状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newStrgbatSupplyEquip 蓄電池供給設備チェックボックスの選択状態
     */
    public void setStrgbatSupplyEquip(boolean newStrgbatSupplyEquip) {

        strgbatSupplyEquip = newStrgbatSupplyEquip;
    }

    /**
     * <p>[概 要] 試験中チェックボックスの選択状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTest 試験中チェックボックスの選択状態
     */
    public void setTest(boolean newTest) {

        test = newTest;
    }

    /**
     * <p>[概 要] ＵＳチェックボックスの選択状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUs ＵＳチェックボックスの選択状態
     */
    public void setUs(boolean newUs) {

        us = newUs;
    }

    /**
     * <p>[概 要] 指定された装置IDがフィルタ条件に含まれているかどうかの判定を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param tableRow 指定された装置ID
     * @param centerDivId センタ接続装置ID
     * @param reDivId 簡易REID
     * @param systemNumInfoBO システム番号
     * @param supplyInfoGetRsltBO 供給先情報
     */
    void setFilterTableRow(RegIntMeasDispTableRow tableRow, String centerDivId,
        HashSet reDivId, SystemNumInfoBO[] systemNumInfoBO,
        SupplyInfoGetRsltBO[] supplyInfoGetRsltBO) {

        if (debug) {
            MHH.debug("フィルタ条件");
        }

        //CWK2-0057S後 追加開始
        // フィルタした時点で印刷用に蓄積しておいた非表示行のリストは
        // 不要となるのでクリアしておく
        tableRow.clearButtonHiddenRowList();
        //CWK2-0057S後 追加終了

        ReceptEquipInfoBO receptEquipInfo = tableRow.getReceptEquipInfoBO();
        DispEquipInfoBO dispEquipInfo = receptEquipInfo.getDispEquipInfoBO();
        String divId = dispEquipInfo.getDivId();
        // フロア
        if (getSelectedFloorCd() != NullValueConstants.INT_NULL
            && getSelectedFloorCd() != dispEquipInfo.getFloorCd()) {
            // 行を非表示に設定
            tableRow.setRowGroupHide(true);
            if (debug) {
                MHH.debug("フロア条件に一致しません[" + divId + "]");
            }
            return;
        }
        // システム番号
        if (this.getSelectedSystemNum() != null) {
            int length = 0;
            if (systemNumInfoBO != null) {
                length = systemNumInfoBO.length;
            }
            boolean foundFlag = false;
            for (int i = 0; i < length; i++) {
                if (this.getSelectedSystemNum().equals(
                    systemNumInfoBO[i].getSystemNo())
                    && systemNumInfoBO[i].getDivId().equals(divId)) {
                    foundFlag = true;
                    break;
                }
            }
            if (!foundFlag) {
                // 行を非表示に設定
                tableRow.setRowGroupHide(true);
                if (debug) {
                    MHH.debug("システム番号条件に一致しません[" + divId + "]");
                }

                return;
            }
        }
        // 供給先
        if (this.getSelectedSupplyCd() != NullValueConstants.INT_NULL) {
            int length = 0;
            if (supplyInfoGetRsltBO != null) {
                length = supplyInfoGetRsltBO.length;
            }
            boolean foundFlag = false;
            for (int i = 0; i < length; i++) {
                if (this.getSelectedSupplyCd() == supplyInfoGetRsltBO[i]
                    .getKyokyuCd()
                    && supplyInfoGetRsltBO[i].getSotiId().equals(divId)) {
                    foundFlag = true;
                    break;
                }
            }
            if (!foundFlag) {
                // 行を非表示に設定
                tableRow.setRowGroupHide(true);
                if (debug) {
                    MHH.debug("供給先条件に一致しません[" + divId + "]");
                }

                return;
            }
        }

        // 資産管理会社
        if (getSelectedSisnkaiCd() != NullValueConstants.INT_NULL
            && getSelectedSisnkaiCd() != dispEquipInfo.getSisnkaiCd()) {
            // 行を非表示に設定
            tableRow.setRowGroupHide(true);
            if (debug) {
                MHH.debug("資産管理会社条件に一致しません[" + getSelectedSisnkaiCd() + "]["
                    + dispEquipInfo.getSisnkaiCd() + "]");
            }
            return;
        }
        // オプション指定
        switch (this.getEquipFilterOption()) {
        case FilterObject.OPTION_GUN_EQUIP_GOKI:
            // 設備群コンボボックスアイテム
            if (getSelectedSotignCd() != NullValueConstants.INT_NULL
                && getSelectedSotignCd() != dispEquipInfo.getSotignCd()) {
                // 行を非表示に設定
                tableRow.setRowGroupHide(true);
                if (debug && MHH.isDebug()) {
                    MHH.debug("設備群条件に一致しません[" + getSelectedSotignCd() + "]["
                        + dispEquipInfo.getSotignCd() + "]");
                }
                return;
            }
            // 設備・号器コンボボックスアイテム
            if (getSelectedEquipGokiDivId() != null
                && !getSelectedEquipGokiDivId().equals(divId)) {
                // 行を非表示に設定
                tableRow.setRowGroupHide(true);
                if (debug && MHH.isDebug()) {
                    MHH.debug("設備・号器コンボボックス条件に一致しません" + "["
                        + getSelectedEquipGokiDivId() + "][" + divId + "]");
                }

                return;
            }
            break;
        case FilterObject.OPTION_STRGBAT_ENG:

            if (!this.isStrgbatSupplyEquip() && !this.isEngEquip()) {

                if ((tableRow.getFilterAttribute() & RegIntMeasDispTableRow.FILTER_STRGBAT_SUPPLY_EQUIP) != 0
                    || (tableRow.getFilterAttribute() & RegIntMeasDispTableRow.FILTER_ENG_EQUIP) != 0) {
                    // 行を非表示に設定
                    tableRow.setRowGroupHide(true);
                    if (debug) {
                        MHH.debug("蓄電池・エンジン指定の条件にヒットしませんでした1");
                    }
                    return;
                }
            } else {
                boolean foundFlag = false;
                // 蓄電池供給設備チェックボックスの選択状態
                if (this.isStrgbatSupplyEquip()) {
                    if ((tableRow.getFilterAttribute() & RegIntMeasDispTableRow.FILTER_STRGBAT_SUPPLY_EQUIP) != 0) {
                        foundFlag = true;
                    }
                }

                // エンジン設備チェックボックスの選択状態
                if (this.isEngEquip()) {
                    if ((tableRow.getFilterAttribute() & RegIntMeasDispTableRow.FILTER_ENG_EQUIP) != 0) {
                        foundFlag = true;
                    }
                }
                if (!foundFlag) {
                    // 行を非表示に設定
                    tableRow.setRowGroupHide(true);
                    if (debug) {
                        MHH.debug("蓄電池・エンジン指定の条件にヒットしませんでした2");
                    }
                    return;
                }
            }
            break;
        case FilterObject.OPTION_RECEPT_EQUIP:

            int classType = receptEquipInfo.getClassType();
            switch (receptKind) {
            case NullValueConstants.INT_NULL:
            case ReceptEquipGokiListInfoBO.RECEPT_KIND_ALL:
                // 全収容単位 0 の場合
                if (this.getMREFlag() == OPTION_B) {
                    // 簡易ＲＥ情報を取得
                    EquipInfoBO rkupREInfoBO = receptEquipInfo
                        .getBkupREInfoBO();
                    if ((rkupREInfoBO == null || rkupREInfoBO.getDivId() == null)) {
                        // 簡易ＲＥ情報が存在しない場合

                        // 行を非表示に設定
                        tableRow.setRowGroupHide(true);
                        if (debug) {
                            MHH.debug("全収容単位の条件にヒットしませんでした");
                        }
                        return;
                    }
                }
                // M系の場合はそのまま表示させるため条件無し
                break;
            case ReceptEquipGokiListInfoBO.RECEPT_KIND_CENTER_ALL:
                // センタ接続装置(全て) 11 の場合

                switch (classType) {
                case 0:
                    // 簡易ＲＥ情報を取得
                    EquipInfoBO bkupREInfoBO = receptEquipInfo
                        .getBkupREInfoBO();
                    if (bkupREInfoBO == null
                        || !reDivId.contains(bkupREInfoBO.getDivId())) {
                        // 簡易REIDが異なる場合

                        // 行を非表示に設定
                        tableRow.setRowGroupHide(true);
                        if (debug) {
                            MHH.debug("センタ接続装置(全て)の条件にヒットしませんでした");
                        }
                        return;
                    }
                    break;
                default:
                    // センタ接続装置情報を取得
                    EquipInfoBO centerConnectEquipInfoBO = receptEquipInfo
                        .getCenterConnectEquipInfoBO();
                    if (centerConnectEquipInfoBO == null
                        || !getReceptDivId().equals(
                            centerConnectEquipInfoBO.getDivId())) {
                        // センタ接続装置がない場合 or センタ接続装置IDが異なる場合
                        // 行を非表示に設定
                        tableRow.setRowGroupHide(true);
                        if (debug) {
                            MHH.debug("センタ接続装置(全て)の条件にヒットしませんでした");
                        }
                        return;
                    }
                    break;
                }
                break;
            case ReceptEquipGokiListInfoBO.RECEPT_KIND_CENTER_CHOKU:
                // センタ接続装置直収 12 の場合
                switch (classType) {
                case ReceptEquipInfoBO.CLASS_TYPE_1:
                case ReceptEquipInfoBO.CLASS_TYPE_2:
                case ReceptEquipInfoBO.CLASS_TYPE_3:
                case ReceptEquipInfoBO.CLASS_TYPE_4:
                    // センタ接続装置情報を取得
                    EquipInfoBO centerConnectEquipInfoBO = receptEquipInfo
                        .getCenterConnectEquipInfoBO();
                    if (centerConnectEquipInfoBO == null
                        || !getReceptDivId().equals(
                            centerConnectEquipInfoBO.getDivId())) {
                        // センタ接続装置がない場合 or センタ接続装置IDが異なる場合
                        // 行を非表示に設定
                        tableRow.setRowGroupHide(true);
                        if (debug) {
                            MHH.debug("センタ接続装置(全て)の条件にヒットしませんでした");
                        }
                        return;
                    }
                    break;
                default:
                    // 行を非表示に設定
                    tableRow.setRowGroupHide(true);
                    if (debug) {
                        MHH.debug("センタ接続装置(全て)の条件にヒットしませんでした");
                    }
                    return;
                }
                break;
            case ReceptEquipGokiListInfoBO.RECEPT_KIND_INFO_RE:
                // 情報転送装置(RE) 20 の場合
                switch (classType) {
                case 0:
                    // 簡易ＲＥ情報を取得
                    EquipInfoBO bkupREInfoBO = receptEquipInfo
                        .getBkupREInfoBO();
                    if (bkupREInfoBO == null
                        || !reDivId.contains(bkupREInfoBO.getDivId())) {
                        // 簡易REIDが異なる場合

                        // 行を非表示に設定
                        tableRow.setRowGroupHide(true);
                        if (debug) {
                            MHH.debug("情報転送装置(RE)の条件にヒットしませんでした");
                        }
                        return;
                    }
                    break;
                case ReceptEquipInfoBO.CLASS_TYPE_1:
                    // センタ接続装置情報を取得
                    EquipInfoBO centerConnectEquipInfoBO = receptEquipInfo
                        .getCenterConnectEquipInfoBO();
                    if (centerConnectEquipInfoBO == null
                        || centerDivId == null
                        || !centerDivId.equals(centerConnectEquipInfoBO
                            .getDivId())) {
                        // センタ接続装置がない場合 or センタ接続装置IDが異なる場合
                        // 行を非表示に設定
                        tableRow.setRowGroupHide(true);
                        if (debug) {
                            MHH.debug("情報転送装置(RE)の条件にヒットしませんでした");
                        }
                        return;
                    }
                    break;
                case ReceptEquipInfoBO.CLASS_TYPE_2:
                case ReceptEquipInfoBO.CLASS_TYPE_3:
                case ReceptEquipInfoBO.CLASS_TYPE_4:
                case ReceptEquipInfoBO.CLASS_TYPE_5:
                case ReceptEquipInfoBO.CLASS_TYPE_6:
                case ReceptEquipInfoBO.CLASS_TYPE_7:
                case ReceptEquipInfoBO.CLASS_TYPE_8:
                case ReceptEquipInfoBO.CLASS_TYPE_12:
                case ReceptEquipInfoBO.CLASS_TYPE_13:
                case ReceptEquipInfoBO.CLASS_TYPE_14:
                case ReceptEquipInfoBO.CLASS_TYPE_15:
                    // 情報転送装置情報を取得
                    EquipInfoBO infoTransEquipInfoBO = receptEquipInfo
                        .getInfoTransEquipInfoBO();

                    if (infoTransEquipInfoBO == null
                        || !getReceptDivId().equals(
                            infoTransEquipInfoBO.getDivId())) {
                        // 情報転送装置がない場合 or 情報転送装置IDが異なる場合
                        // 行を非表示に設定
                        tableRow.setRowGroupHide(true);
                        if (debug) {
                            MHH.debug("情報転送装置(RE)の条件にヒットしませんでした");
                        }
                        return;
                    }
                    break;
                default:
                    // 行を非表示に設定
                    tableRow.setRowGroupHide(true);
                    if (debug) {
                        MHH.debug("情報転送装置(RE)の条件にヒットしませんでした");
                    }
                    return;
                }
                break;
            case ReceptEquipGokiListInfoBO.RECEPT_KIND_INFO_VIRTUAL_RE:
                // 情報転送装置(仮想RE) 30 の場合
                switch (classType) {
                case 0:
                    // 簡易ＲＥ情報を取得
                    EquipInfoBO bkupREInfoBO = receptEquipInfo
                        .getBkupREInfoBO();
                    if (bkupREInfoBO == null
                        || !reDivId.contains(bkupREInfoBO.getDivId())) {
                        // 簡易REIDが異なる場合

                        // 行を非表示に設定
                        tableRow.setRowGroupHide(true);
                        if (debug) {
                            MHH.debug("情報転送装置(仮想RE)の条件にヒットしませんでした");
                        }
                        return;
                    }
                    break;
                case ReceptEquipInfoBO.CLASS_TYPE_1:
                    // センタ接続装置情報を取得
                    EquipInfoBO centerConnectEquipInfoBO = receptEquipInfo
                        .getCenterConnectEquipInfoBO();
                    if (centerConnectEquipInfoBO == null
                        || centerDivId == null
                        || !centerDivId.equals(centerConnectEquipInfoBO
                            .getDivId())) {
                        // センタ接続装置がない場合 or センタ接続装置IDが異なる場合
                        // 行を非表示に設定
                        tableRow.setRowGroupHide(true);
                        if (debug) {
                            MHH.debug("情報転送装置(仮想RE)の条件にヒットしませんでした");
                        }
                        return;
                    }
                    break;
                case ReceptEquipInfoBO.CLASS_TYPE_9:
                case ReceptEquipInfoBO.CLASS_TYPE_10:
                case ReceptEquipInfoBO.CLASS_TYPE_11:
                case ReceptEquipInfoBO.CLASS_TYPE_16:
                case ReceptEquipInfoBO.CLASS_TYPE_17:
                case ReceptEquipInfoBO.CLASS_TYPE_18:
                    // 情報転送装置情報を取得
                    EquipInfoBO infoTransEquipInfoBO = receptEquipInfo
                        .getInfoTransEquipInfoBO();

                    if (infoTransEquipInfoBO == null
                        || !getReceptDivId().equals(
                            infoTransEquipInfoBO.getDivId())) {
                        // 情報転送装置がない場合 or 情報転送装置IDが異なる場合
                        // 行を非表示に設定
                        tableRow.setRowGroupHide(true);
                        if (debug) {
                            MHH.debug("情報転送装置(仮想RE)の条件にヒットしませんでした");
                        }
                        return;
                    }
                    break;
                default:
                    // 行を非表示に設定
                    tableRow.setRowGroupHide(true);
                    if (debug) {
                        MHH.debug("情報転送装置(仮想RE)の条件にヒットしませんでした");
                    }
                    return;
                }
                break;
            case ReceptEquipGokiListInfoBO.RECEPT_KIND_SNMP:
                switch (classType) {
                case ReceptEquipInfoBO.CLASS_TYPE_22:
                    break;
                default:
                    // 行を非表示に設定
                    tableRow.setRowGroupHide(true);
                    if (debug) {
                        MHH.debug("情報転送装置(仮想RE)の条件にヒットしませんでした");
                    }
                    return;
                }
                break;
            case ReceptEquipGokiListInfoBO.RECEPT_KIND_SIMPLE_RE:
                // 簡易RE 50 の場合

                // 簡易ＲＥ情報を取得
                EquipInfoBO rkupREInfoBO = receptEquipInfo.getBkupREInfoBO();
                if (rkupREInfoBO == null
                    || !getReceptDivId().equals(rkupREInfoBO.getDivId())) {
                    // 装置IDが異なる場合

                    // 行を非表示に設定
                    tableRow.setRowGroupHide(true);
                    if (debug) {
                        MHH.debug("簡易REの条件にヒットしませんでした");
                    }
                    return;
                }
                break;
            case ReceptEquipGokiListInfoBO.RECEPT_KIND_NO_BSERIES:
                // B系収容なし 60 の場合

                if (!tableRow.isNoBSeries()) {
                    // B系収容なし以外の場合

                    // 行を非表示に設定
                    tableRow.setRowGroupHide(true);
                    if (debug) {
                        MHH.debug("B系収容なしの条件にヒットしませんでした");
                    }
                    return;
                }
                break;
            default:
                break;
            }
            break;
        default:
            throw new IllegalStateException();
        }

        boolean showFlag = false;
        if (isEquipStat()) {
            if (!isAlarmMask() && !isTest() && !isNewT()) {

                if (((tableRow.getFilterAttribute() & RegIntMeasDispTableRow.FILTER_EQUIP_STAT_MASK) == 0)
                    && ((tableRow.getFilterAttribute() & RegIntMeasDispTableRow.FILTER_EQUIP_STAT_TEST) == 0)
                    && ((tableRow.getFilterAttribute() & RegIntMeasDispTableRow.FILTER_EQUIP_STAT_NEW) == 0)) {
                    showFlag = true;
                }
            } else {
                // 設備状態
                if (!showFlag && isAlarmMask()) {
                    // 警報マスク中
                    if ((tableRow.getFilterAttribute() & RegIntMeasDispTableRow.FILTER_EQUIP_STAT_MASK) != 0) {
                        showFlag = true;
                    }
                }
                if (!showFlag && isTest()) {
                    // 試験中
                    if ((tableRow.getFilterAttribute() & RegIntMeasDispTableRow.FILTER_EQUIP_STAT_TEST) != 0) {
                        showFlag = true;
                    }
                }
                if (!showFlag && isNewT()) {
                    // 新設中
                    if ((tableRow.getFilterAttribute() & RegIntMeasDispTableRow.FILTER_EQUIP_STAT_NEW) != 0) {
                        showFlag = true;
                    }
                }
            }
        } else {
            showFlag = true;
        }
        if (!showFlag) {
            // 行を非表示に設定
            tableRow.setRowGroupHide(true);
            if (debug) {
                MHH.debug("設備状態の条件にヒットしませんでした");
            }
            return;
        }

        showFlag = false;
        if (isAlarmKind()) {
            if (!isSmj() && !isMj() && !isCommTrbl() && !isPowerfail()
                && !isMn() && !isSt() && !isUs() && !isDi()) {

                if (((tableRow.getFilterAttribute() & RegIntMeasDispTableRow.FILTER_ALARM_OTHERS) != 0)) {
                    showFlag = true;
                }

            } else {
                // 警報種別
                if (!showFlag && isSmj()) {
                    // smj
                    if ((tableRow.getFilterAttribute() & RegIntMeasDispTableRow.FILTER_ALARM_SMJ) != 0) {
                        showFlag = true;
                    }
                }
                if (!showFlag && isMj()) {
                    // mj
                    if ((tableRow.getFilterAttribute() & RegIntMeasDispTableRow.FILTER_ALARM_MJ) != 0) {
                        showFlag = true;
                    }
                }
                if (!showFlag && isCommTrbl()) {
                    // 通信異常
                    if ((tableRow.getFilterAttribute() & RegIntMeasDispTableRow.FILTER_ALARM_COMM_TRBL) != 0) {
                        showFlag = true;
                    }
                }
                if (!showFlag && isPowerfail()) {
                    // 停電
                    if ((tableRow.getFilterAttribute() & RegIntMeasDispTableRow.FILTER_ALARM_POWERFAIL) != 0) {
                        showFlag = true;
                    }
                }

                if (!showFlag && isMn()) {
                    // mn
                    if ((tableRow.getFilterAttribute() & RegIntMeasDispTableRow.FILTER_ALARM_MN) != 0) {
                        showFlag = true;
                    }
                }
                if (!showFlag && isSt()) {
                    // st
                    if ((tableRow.getFilterAttribute() & RegIntMeasDispTableRow.FILTER_ALARM_ST) != 0) {
                        showFlag = true;
                    }
                }
                if (!showFlag && isUs()) {
                    // us
                    if ((tableRow.getFilterAttribute() & RegIntMeasDispTableRow.FILTER_ALARM_US) != 0) {
                        showFlag = true;
                    }
                }
                if (!showFlag && isDi()) {
                    // di
                    if ((tableRow.getFilterAttribute() & RegIntMeasDispTableRow.FILTER_ALARM_DI) != 0) {
                        showFlag = true;
                    }
                }
            }
        } else {
            showFlag = true;
        }
        if (!showFlag) {
            // 行を非表示に設定
            tableRow.setRowGroupHide(true);
            if (debug) {
                MHH.debug("警報種別の条件にヒットしませんでした");
            }
            return;
        }
        if (debug) {
            MHH.debug("行を表示");
        }
        tableRow.filter(isAlarm(), isMeasValue(), isStrgbatNm());
        // 行を表示に設定
        tableRow.setRowGroupHide(false);
        return;
    }

    /**
     * <p>[概 要] このフィルタ項目と指定された項目が異なっているかどうかの比較を行い結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param filterObject フィルタ項目
     * @return フィルタ条件が異なっていれば false 同じであれば true
     */
    boolean isChanged(FilterObject filterObject) {

        if (filterObject == null) {
            return true;
        }
        // フロアコンボボックスアイテム
        if (this.getSelectedFloorCd() != filterObject.getSelectedFloorCd()) {
            return true;
        }
        // システム番号コンボボックスアイテム
        if (this.getSelectedSystemNum() != filterObject.getSelectedSystemNum()) {
            return true;
        }
        // 供給先コンボボックスアイテム
        if (this.getSelectedSupplyCd() != filterObject.getSelectedSupplyCd()) {
            return true;
        }
        // 資産管理会社コンボボックスアイテム
        if (this.getSelectedSisnkaiCd() != filterObject.getSelectedSisnkaiCd()) {
            return true;
        }

        // 群・設備・号器指定ラジオボタンの選択状態
        if (this.getEquipFilterOption() != filterObject.getEquipFilterOption()) {
            return true;
        }
        // オプション指定
        switch (this.getEquipFilterOption()) {
        case FilterObject.OPTION_GUN_EQUIP_GOKI:
            // 設備群コンボボックスアイテム
            if (this.getSelectedSotignCd() != filterObject
                .getSelectedSotignCd()) {
                return true;
            }
            // 設備・号器コンボボックスアイテム
            if (isChanged(this.getSelectedEquipGokiDivId(), filterObject
                .getSelectedEquipGokiDivId())) {
                return true;
            }
            break;
        case FilterObject.OPTION_STRGBAT_ENG:

            // 蓄電池供給設備チェックボックスの選択状態
            if (this.isStrgbatSupplyEquip() != filterObject
                .isStrgbatSupplyEquip()) {
                return true;
            }

            // エンジン設備チェックボックスの選択状態
            if (this.isEngEquip() != filterObject.isEngEquip()) {
                return true;
            }
            break;
        case FilterObject.OPTION_RECEPT_EQUIP:

            if (this.getMREFlag() != filterObject.getMREFlag()) {
                return true;
            }
            if (this.getReceptKind() != filterObject.getReceptKind()) {
                return true;
            }
            // 設備・号器コンボボックスアイテム
            if (isChanged(this.getReceptBillId(), filterObject
                .getReceptBillId())) {
                return true;
            }
            // 設備・号器コンボボックスアイテム
            if (isChanged(this.getReceptDivId(), filterObject.getReceptDivId())) {
                return true;
            }
            break;
        default:
            throw new IllegalStateException();
        }

        // 設備状態指定チェックボックスの選択状態
        if (this.isEquipStat() != filterObject.isEquipStat()) {
            return true;
        }
        // 警報マスク中チェックボックスの選択状態
        if (this.isAlarmMask() != filterObject.isAlarmMask()) {
            return true;
        }
        // 試験中チェックボックスの選択状態
        if (this.isTest() != filterObject.isTest()) {
            return true;
        }
        // 新設中チェックボックスの選択状態
        if (this.isNewT() != filterObject.isNewT()) {
            return true;
        }

        // 警報種別チェックボックスの選択状態
        if (this.isAlarmKind() != filterObject.isAlarmKind()) {
            return true;
        }
        //ＳＭＪチェックボックスの選択状態
        if (this.isSmj() != filterObject.isSmj()) {
            return true;
        }
        // ＭＪチェックボックスの選択状態
        if (this.isSmj() != filterObject.isSmj()) {
            return true;
        }

        // 通信異常チェックボックスの選択状態
        if (this.isCommTrbl() != filterObject.isCommTrbl()) {
            return true;
        }

        // 停電チェックボックスの選択状態
        if (this.isPowerfail() != filterObject.isPowerfail()) {
            return true;
        }
        // ＭＮチェックボックスの選択状態
        if (this.isMn() != filterObject.isMn()) {
            return true;
        }
        // ＳＴチェックボックスの選択状態
        if (this.isSt() != filterObject.isSt()) {
            return true;
        }
        // ＵＳチェックボックスの選択状態
        if (this.isUs() != filterObject.isUs()) {
            return true;
        }
        // ＤＩチェックボックスの選択状態
        if (this.isDi() != filterObject.isDi()) {
            return true;
        }

        // 警報チェックボックスの選択状態
        if (this.isAlarm() != filterObject.isAlarm()) {
            return true;
        }
        // 計測値チェックボックスの選択状態
        if (this.isMeasValue() != filterObject.isMeasValue()) {
            return true;
        }
        // 蓄電池名称チェックボックスの選択状態
        if (this.isStrgbatNm() != filterObject.isStrgbatNm()) {
            return true;
        }
        return false;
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
}

/*
 * $Log: FilterObject.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
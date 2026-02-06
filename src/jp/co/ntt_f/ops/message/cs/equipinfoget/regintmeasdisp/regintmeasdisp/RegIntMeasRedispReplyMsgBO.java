package jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp;
//CWK2-0075SP 追加開始
import java.sql.Timestamp;
//CWK2-0075SP 追加終了

/**
 * <p>[概 要] 定間隔計測再表示応答電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/25 伊藤正顕 CWK2-0075SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2006/04/25 伊藤正顕 CWK2-0075SP 故障改修
 */
public class RegIntMeasRedispReplyMsgBO extends
    AbstractRegIntMeasDispReplyMsgBO implements IReceptEquipInfoGetRsltBO,
    IComAlarmBilStatGetRsltBO, IEquipInfoGetRsltBO, IAlarmInfoGetRsltBO,
    //CWK2-0075SP 修正開始
    //IMeasInfoGetRsltBO, IEngStrgbatInfoGetRsltBO {
    IMeasInfoGetRsltBO, IEngStrgbatInfoGetRsltBO, IEquipChangeRsltBO {
    //CWK2-0075SP 修正終了

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasRedispReplyMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 資産管理会社条件要否です。
     */
    private boolean neededSisnkai;

    /**
     * 設置ビル情報です。
     */
    private InstBilInfoBO instBilInfoBO;

    /**
     * 収容設備情報（Ｍ系）の一覧情報です。
     */
    private ReceptEquipInfoBO[] receptEquipInfoMSeriesGetRsltBO;

    /**
     * 収容設備情報（Ｂ系）の一覧情報です。
     */
    private ReceptEquipInfoBO[] receptEquipInfoBSeriesGetRsltBO;

    /**
     * 収容設備情報（Ｂ系収容なし）の一覧情報です。
     */
    private ReceptEquipInfoBO[] receptEquipInfoNoBSeriesGetRsltBO;

    /**
     * 供給先情報です。
     */
    private SupplyInfoGetRsltBO[] supplyInfoBO;

    /**
     * フロアリスト情報です。
     */
    private ListInfoBO[] floorListInfoBO;

    /**
     * 供給先リスト情報です。
     */
    private ListInfoBO[] supplyListInfoBO;

    /**
     * 資産管理会社リスト情報です。
     */
    private ListInfoBO[] asstManageCOListInfoBO;

    /**
     * 設備群リスト情報です。
     */
    private ListInfoBO[] equipGroupListInfoBO;

    /**
     * 収容装置・号器リスト情報（Ｍ系）です。
     */
    private ReceptEquipGokiListInfoBO[] receptEquipGokiListInfoMSeriesBO;

    /**
     * 収容装置・号器リスト情報（Ｂ系）です。
     */
    private ReceptEquipGokiListInfoBO[] receptEquipGokiListInfoBSeriesBO;

    /**
     * 共有警報（通信異常）です。
     */
    private int comAlarmCommTrbl;

    /**
     * 共有警報（停電・自ビル）です。
     */
    private int comAlarmPowerfailExistThisBil;

    /**
     * 共有警報（停電・他ビル）です。
     */
    private int comAlarmPowerfailExistOtherBil;

    /**
     * 共有警報（ＥＮＧ）です。
     */
    private int comAlarmEng;

    /**
     * 共有警報（Ｂ系・自ビル）です。
     */
    private int comAlarmBSeriesInfoThisBil;

    /**
     * 共有警報（Ｂ系・他ビル）です。
     */
    private int comAlarmBSeriesInfoOtherBil;

    /**
     * ビル状態（入局中）です。
     */
    private int bilStatEnterExist;

    /**
     * ビル状態（特定作業）です。
     */
    private int bilStatSpecifyWorkExist;

    /**
     * ビル状態（停電マスク中）です。
     */
    private int bilStatPowerfailMaskExist;

    /**
     * 通信異常警報（Ｍ系）情報です。
     */
    private CommTrblAlarmMSeriesBO[] commTrblAlarmMSeriesBO;

    /**
     * 通信異常警報（Ｂ系）情報です。
     */
    private CommTrblAlarmBSeriesBO[] commTrblAlarmBSeriesBO;

    /**
     * ＲＥ試験中情報です。
     */
    private ReTestBO[] reTestBO;

    /**
     * 設備状態情報です。
     */
    private EquipStatInfoBO[] equipStatInfoBO;

    //CWK2-0075SP 追加開始
    /**
     * 設備詳細情報です。
     */
    private EquipDetailInfoBO[] equipDetailInfoBO;
    //CWK2-0075SP 追加終了

    /**
     * 警報情報です。
     */
    private AlarmInfoBO[] alarmInfoBO;

    /**
     * 計測情報です。
     */
    private MeasInfoBO[] measInfoBO;

    /**
     * エンジン・蓄電池情報です。
     */
    private EngStrgbatInfoBO[] engStrgbatInfoBO;

    /**
     * 蓄電池名称情報です。
     */
    private StrgbatNmInfoBO[] strgbatNmInfoBO;

    //CWK2-0075SP 追加開始
    /**
     * データ作成日時です。
     */
    private Timestamp dataCreateDate = null;

    /**
     * レコード更新日時です。
     */
    private Timestamp recordUpdateDate = null;

    /**
     * ユニット取得日時です。
     */
    private Timestamp unitGetDate = null;

    /**
     * 設備変更有無フラグフラグです。
     */
    private boolean equipChangeFlg = false;
    //CWK2-0075SP 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRequestMessage 定間隔計測再表示要求電文
     */
    RegIntMeasRedispReplyMsgBO(RegIntMeasRedispReqMsgBO newRequestMessage) {

        super(newRequestMessage);
    }

    /**
     * <p>[概 要] ビル状態（入局中）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル状態（入局中）
     */
    public final int getBilStatEnterExist() {

        return bilStatEnterExist;
    }

    /**
     * <p>[概 要] ビル状態（停電マスク中）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル状態（停電マスク中）
     */
    public final int getBilStatPowerfailMaskExist() {

        return bilStatPowerfailMaskExist;
    }

    /**
     * <p>[概 要] ビル状態（特定作業）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル状態（特定作業）
     */
    public final int getBilStatSpecifyWorkExist() {

        return bilStatSpecifyWorkExist;
    }

    /**
     * <p>[概 要] 共有警報（Ｂ系・他ビル）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 共有警報（Ｂ系・他ビル）
     */
    public final int getComAlarmBSeriesInfoOtherBil() {

        return comAlarmBSeriesInfoOtherBil;
    }

    /**
     * <p>[概 要] 共有警報（Ｂ系・自ビル）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 共有警報（Ｂ系・自ビル）
     */
    public final int getComAlarmBSeriesInfoThisBil() {

        return comAlarmBSeriesInfoThisBil;
    }

    /**
     * <p>[概 要] 共有警報（通信異常）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 共有警報（通信異常）
     */
    public final int getComAlarmCommTrbl() {

        return comAlarmCommTrbl;
    }

    /**
     * <p>[概 要] 共有警報（ＥＮＧ）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 共有警報（ＥＮＧ）
     */
    public final int getComAlarmEng() {

        return comAlarmEng;
    }

    /**
     * <p>[概 要] 共有警報（停電・自ビル）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 共有警報（停電・自ビル）
     */
    public final int getComAlarmPowerfailExistOtherBil() {

        return comAlarmPowerfailExistOtherBil;
    }

    /**
     * <p>[概 要] 共有警報（停電・自ビル）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 共有警報（停電・自ビル）
     */
    public final int getComAlarmPowerfailExistThisBil() {

        return comAlarmPowerfailExistThisBil;
    }

    /**
     * <p>[概 要] 通信異常警報（Ｂ系）情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通信異常警報（Ｂ系）情報
     */
    public final CommTrblAlarmBSeriesBO[] getCommTrblAlarmBSeriesBO() {

        return commTrblAlarmBSeriesBO;
    }

    /**
     * <p>[概 要] 通信異常警報（Ｍ系）情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通信異常警報（Ｍ系）情報
     */
    public final CommTrblAlarmMSeriesBO[] getCommTrblAlarmMSeriesBO() {

        return commTrblAlarmMSeriesBO;
    }

    /**
     * <p>[概 要] ＲＥ試験中情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＲＥ試験中情報
     */
    public final ReTestBO[] getReTestBO() {

        return reTestBO;
    }

    /**
     * <p>[概 要] ビル状態（入局中）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBilStatEnterExist ビル状態（入局中）
     */
    public final void setBilStatEnterExist(int newBilStatEnterExist) {

        bilStatEnterExist = newBilStatEnterExist;
    }

    /**
     * <p>[概 要] ビル状態（停電マスク中）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBilStatPowerfailMaskExist ビル状態（停電マスク中）
     */
    public final void setBilStatPowerfailMaskExist(
        int newBilStatPowerfailMaskExist) {

        bilStatPowerfailMaskExist = newBilStatPowerfailMaskExist;
    }

    /**
     * <p>[概 要] ビル状態（特定作業）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBilStatSpecifyWorkExist ビル状態（特定作業）
     */
    public final void setBilStatSpecifyWorkExist(int newBilStatSpecifyWorkExist) {

        bilStatSpecifyWorkExist = newBilStatSpecifyWorkExist;
    }

    /**
     * <p>[概 要] 共有警報（Ｂ系・他ビル）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newComAlarmBSeriesInfoOtherBil 共有警報（Ｂ系・他ビル）
     */
    public final void setComAlarmBSeriesInfoOtherBil(
        int newComAlarmBSeriesInfoOtherBil) {

        comAlarmBSeriesInfoOtherBil = newComAlarmBSeriesInfoOtherBil;
    }

    /**
     * <p>[概 要] 共有警報（Ｂ系・自ビル）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newComAlarmBSeriesInfoThisBil 共有警報（Ｂ系・自ビル）
     */
    public final void setComAlarmBSeriesInfoThisBil(
        int newComAlarmBSeriesInfoThisBil) {

        comAlarmBSeriesInfoThisBil = newComAlarmBSeriesInfoThisBil;
    }

    /**
     * <p>[概 要] 共有警報（通信異常）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newComAlarmCommTrbl 共有警報（通信異常）
     */
    public final void setComAlarmCommTrbl(int newComAlarmCommTrbl) {

        comAlarmCommTrbl = newComAlarmCommTrbl;
    }

    /**
     * <p>[概 要] 共有警報（ＥＮＧ）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newComAlarmEng 共有警報（ＥＮＧ）
     */
    public final void setComAlarmEng(int newComAlarmEng) {

        comAlarmEng = newComAlarmEng;
    }

    /**
     * <p>[概 要] 共有警報（停電・自ビル）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newComAlarmPowerfailExistOtherBil 共有警報（停電・自ビル）
     */
    public final void setComAlarmPowerfailExistOtherBil(
        int newComAlarmPowerfailExistOtherBil) {

        comAlarmPowerfailExistOtherBil = newComAlarmPowerfailExistOtherBil;
    }

    /**
     * <p>[概 要] 共有警報（停電・自ビル）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newComAlarmPowerfailExistThisBil 共有警報（停電・自ビル）
     */
    public final void setComAlarmPowerfailExistThisBil(
        int newComAlarmPowerfailExistThisBil) {

        comAlarmPowerfailExistThisBil = newComAlarmPowerfailExistThisBil;
    }

    /**
     * <p>[概 要] 通信異常警報（Ｂ系）情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCommTrblAlarmBSeriesBO 通信異常警報（Ｂ系）情報
     */
    public final void setCommTrblAlarmBSeriesBO(
        CommTrblAlarmBSeriesBO[] newCommTrblAlarmBSeriesBO) {

        commTrblAlarmBSeriesBO = newCommTrblAlarmBSeriesBO;
    }

    /**
     * <p>[概 要] 通信異常警報（Ｍ系）情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCommTrblAlarmMSeriesBO 通信異常警報（Ｍ系）情報
     */
    public final void setCommTrblAlarmMSeriesBO(
        CommTrblAlarmMSeriesBO[] newCommTrblAlarmMSeriesBO) {

        commTrblAlarmMSeriesBO = newCommTrblAlarmMSeriesBO;
    }

    /**
     * <p>[概 要] ＲＥ試験中情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReTestBO ＲＥ試験中情報
     */
    public final void setReTestBO(ReTestBO[] newReTestBO) {

        reTestBO = newReTestBO;
    }

    /**
     * <p>[概 要] 警報情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報情報
     */
    public final AlarmInfoBO[] getAlarmInfoBO() {

        return alarmInfoBO;
    }

    /**
     * <p>[概 要] 資産管理会社リスト情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社リスト情報
     */
    public final ListInfoBO[] getAsstManageCOListInfoBO() {

        return asstManageCOListInfoBO;
    }

    /**
     * <p>[概 要] エンジン・蓄電池情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エンジン・蓄電池情報
     */
    public final EngStrgbatInfoBO[] getEngStrgbatInfoBO() {

        return engStrgbatInfoBO;
    }

    /**
     * <p>[概 要] 設備群リスト情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備群リスト情報
     */
    public final ListInfoBO[] getEquipGroupListInfoBO() {

        return equipGroupListInfoBO;
    }

    /**
     * <p>[概 要] 設備状態情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備状態情報
     */
    public final EquipStatInfoBO[] getEquipStatInfoBO() {

        return equipStatInfoBO;
    }

    /**
     * <p>[概 要] 設備詳細情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0075SP対応により追加。</p>
     * @return 設備詳細情報
     */
    public final EquipDetailInfoBO[] getEquipDetailInfoBO() {

        return equipDetailInfoBO;
    }

    /**
     * <p>[概 要] フロアリスト情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フロアリスト情報
     */
    public final ListInfoBO[] getFloorListInfoBO() {

        return floorListInfoBO;
    }

    /**
     * <p>[概 要] 設置ビル情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置ビル情報
     */
    public final InstBilInfoBO getInstBilInfoBO() {

        return instBilInfoBO;
    }

    /**
     * <p>[概 要] 計測情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測情報
     */
    public final MeasInfoBO[] getMeasInfoBO() {

        return measInfoBO;
    }

    /**
     * <p>[概 要] 収容装置・号器リスト情報（Ｂ系）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 収容装置・号器リスト情報（Ｂ系）
     */
    public final ReceptEquipGokiListInfoBO[] getReceptEquipGokiListInfoBSeriesBO() {

        return receptEquipGokiListInfoBSeriesBO;
    }

    /**
     * <p>[概 要] 収容装置・号器リスト情報（Ｍ系）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 収容装置・号器リスト情報（Ｍ系）
     */
    public final ReceptEquipGokiListInfoBO[] getReceptEquipGokiListInfoMSeriesBO() {

        return receptEquipGokiListInfoMSeriesBO;
    }

    /**
     * <p>[概 要] 収容設備情報（Ｂ系）の一覧情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 収容設備情報（Ｂ系）の一覧情報
     */
    public final ReceptEquipInfoBO[] getReceptEquipInfoBSeriesGetRsltBO() {

        return receptEquipInfoBSeriesGetRsltBO;
    }

    /**
     * <p>[概 要] 収容設備情報（Ｍ系）の一覧情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 収容設備情報（Ｍ系）の一覧情報
     */
    public final ReceptEquipInfoBO[] getReceptEquipInfoMSeriesGetRsltBO() {

        return receptEquipInfoMSeriesGetRsltBO;
    }

    /**
     * <p>[概 要] 収容設備情報（Ｂ系収容なし）の一覧情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 収容設備情報（Ｂ系収容なし）の一覧情報
     */
    public final ReceptEquipInfoBO[] getReceptEquipInfoNoBSeriesGetRsltBO() {

        return receptEquipInfoNoBSeriesGetRsltBO;
    }

    /**
     * <p>[概 要] 蓄電池名称情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 蓄電池名称情報
     */
    public final StrgbatNmInfoBO[] getStrgbatNmInfoBO() {

        return strgbatNmInfoBO;
    }

    /**
     * <p>[概 要] 供給先情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 供給先情報
     */
    public final SupplyInfoGetRsltBO[] getSupplyInfoBO() {

        return supplyInfoBO;
    }

    /**
     * <p>[概 要] 供給先リスト情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 供給先リスト情報
     */
    public final ListInfoBO[] getSupplyListInfoBO() {

        return supplyListInfoBO;
    }

    /**
     * <p>[概 要] 資産管理会社条件要否を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社条件要否
     */
    public final boolean isNeededSisnkai() {

        return neededSisnkai;
    }

    /**
     * <p>[概 要] データ作成日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0075SP対応により追加。</p>
     * @return データ作成日時
     */
    public Timestamp getDataCreateDate() {

        return dataCreateDate;
    }

    /**
     * <p>[概 要] レコード更新日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0075SP対応により追加。</p>
     * @return レコード更新日時
     */
    public Timestamp getRecordUpdateDate() {

        return recordUpdateDate;
    }

    /**
     * <p>[概 要] ユニット取得日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0075SP対応により追加。</p>
     * @return ユニット取得日時
     */
    public Timestamp getUnitGetDate() {

        return unitGetDate;
    }

    /**
     * <p>[概 要] 設備変更有無フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0075SP対応により追加。</p>
     * @return 設備変更有無フラグ
     */
    public boolean isEquipChangeFlg() {

        return equipChangeFlg;
    }

    /**
     * <p>[概 要] 警報情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmInfoBO 警報情報
     */
    public final void setAlarmInfoBO(AlarmInfoBO[] newAlarmInfoBO) {

        alarmInfoBO = newAlarmInfoBO;
    }

    /**
     * <p>[概 要] 資産管理会社リスト情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAsstManageCOListInfoBO 資産管理会社リスト情報
     */
    public final void setAsstManageCOListInfoBO(
        ListInfoBO[] newAsstManageCOListInfoBO) {

        asstManageCOListInfoBO = newAsstManageCOListInfoBO;
    }

    /**
     * <p>[概 要] エンジン・蓄電池情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEngStrgbatInfoBO エンジン・蓄電池情報
     */
    public final void setEngStrgbatInfoBO(EngStrgbatInfoBO[] newEngStrgbatInfoBO) {

        engStrgbatInfoBO = newEngStrgbatInfoBO;
    }

    /**
     * <p>[概 要] 設備群リスト情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEquipGroupListInfoBO 設備群リスト情報
     */
    public final void setEquipGroupListInfoBO(
        ListInfoBO[] newEquipGroupListInfoBO) {

        equipGroupListInfoBO = newEquipGroupListInfoBO;
    }

    /**
     * <p>[概 要] 設備状態情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEquipStatInfoBO 設備状態情報
     */
    public final void setEquipStatInfoBO(EquipStatInfoBO[] newEquipStatInfoBO) {

        equipStatInfoBO = newEquipStatInfoBO;
    }

    /**
     * <p>[概 要] 設備詳細情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0075SP対応により追加。</p>
     * @param newEquipDetailInfoBO 設備詳細情報
     */
    public final void setEquipDetailInfoBO(EquipDetailInfoBO[] newEquipDetailInfoBO) {

        equipDetailInfoBO = newEquipDetailInfoBO;
    }

    /**
     * <p>[概 要] フロアリスト情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorListInfoBO フロアリスト情報
     */
    public final void setFloorListInfoBO(ListInfoBO[] newFloorListInfoBO) {

        floorListInfoBO = newFloorListInfoBO;
    }

    /**
     * <p>[概 要] 設置ビル情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newInstBilInfoBO 設置ビル情報
     */
    public final void setInstBilInfoBO(InstBilInfoBO newInstBilInfoBO) {

        instBilInfoBO = newInstBilInfoBO;
    }

    /**
     * <p>[概 要] 計測情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMeasInfoBO 計測情報
     */
    public final void setMeasInfoBO(MeasInfoBO[] newMeasInfoBO) {

        measInfoBO = newMeasInfoBO;
    }

    /**
     * <p>[概 要] 資産管理会社条件要否を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNeededSisnkai 資産管理会社条件要否
     */
    public final void setNeededSisnkai(boolean newNeededSisnkai) {

        neededSisnkai = newNeededSisnkai;
    }

    /**
     * <p>[概 要] 収容装置・号器リスト情報（Ｂ系）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReceptEquipGokiListInfoBSeriesBO 収容装置・号器リスト情報（Ｂ系）
     */
    public final void setReceptEquipGokiListInfoBSeriesBO(
        ReceptEquipGokiListInfoBO[] newReceptEquipGokiListInfoBSeriesBO) {

        receptEquipGokiListInfoBSeriesBO = newReceptEquipGokiListInfoBSeriesBO;
    }

    /**
     * <p>[概 要] 収容装置・号器リスト情報（Ｍ系）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReceptEquipGokiListInfoMSeriesBO 収容装置・号器リスト情報（Ｍ系）
     */
    public final void setReceptEquipGokiListInfoMSeriesBO(
        ReceptEquipGokiListInfoBO[] newReceptEquipGokiListInfoMSeriesBO) {

        receptEquipGokiListInfoMSeriesBO = newReceptEquipGokiListInfoMSeriesBO;
    }

    /**
     * <p>[概 要] 収容設備情報（Ｂ系）の一覧情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReceptEquipInfoBSeriesGetRsltBO 収容設備情報（Ｂ系）の一覧情報
     */
    public final void setReceptEquipInfoBSeriesGetRsltBO(
        ReceptEquipInfoBO[] newReceptEquipInfoBSeriesGetRsltBO) {

        receptEquipInfoBSeriesGetRsltBO = newReceptEquipInfoBSeriesGetRsltBO;
    }

    /**
     * <p>[概 要] 収容設備情報（Ｍ系）の一覧情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReceptEquipInfoMSeriesGetRsltBO 収容設備情報（Ｍ系）の一覧情報
     */
    public final void setReceptEquipInfoMSeriesGetRsltBO(
        ReceptEquipInfoBO[] newReceptEquipInfoMSeriesGetRsltBO) {

        receptEquipInfoMSeriesGetRsltBO = newReceptEquipInfoMSeriesGetRsltBO;
    }

    /**
     * <p>[概 要] 収容設備情報（Ｂ系収容なし）の一覧情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReceptEquipInfoNoBSeriesGetRsltBO 収容設備情報（Ｂ系収容なし）の一覧情報
     */
    public final void setReceptEquipInfoNoBSeriesGetRsltBO(
        ReceptEquipInfoBO[] newReceptEquipInfoNoBSeriesGetRsltBO) {

        receptEquipInfoNoBSeriesGetRsltBO = newReceptEquipInfoNoBSeriesGetRsltBO;
    }

    /**
     * <p>[概 要] 蓄電池名称情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newStrgbatNmInfoBO 蓄電池名称情報
     */
    public final void setStrgbatNmInfoBO(StrgbatNmInfoBO[] newStrgbatNmInfoBO) {

        strgbatNmInfoBO = newStrgbatNmInfoBO;
    }

    /**
     * <p>[概 要] 供給先情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSupplyInfoBO 供給先情報
     */
    public final void setSupplyInfoBO(SupplyInfoGetRsltBO[] newSupplyInfoBO) {

        supplyInfoBO = newSupplyInfoBO;
    }

    /**
     * <p>[概 要] 供給先リスト情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSupplyListInfoBO 供給先リスト情報
     */
    public final void setSupplyListInfoBO(ListInfoBO[] newSupplyListInfoBO) {

        supplyListInfoBO = newSupplyListInfoBO;
    }

    /**
     * <p>[概 要] データ作成日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0075SP対応により追加。</p>
     * @param newDataCreateDate データ作成日時
     */
    public void setDataCreateDate(Timestamp newDataCreateDate) {

        dataCreateDate = newDataCreateDate;
    }

    /**
     * <p>[概 要] レコード更新日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0075SP対応により追加。</p>
     * @param newRecordUpdateDate レコード更新日時
     */
    public void setRecordUpdateDate(Timestamp newRecordUpdateDate) {

        recordUpdateDate = newRecordUpdateDate;
    }

    /**
     * <p>[概 要] ユニット取得日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0075SP対応により追加。</p>
     * @param newUnitGetDate ユニット取得日時
     */
    public void setUnitGetDate(Timestamp newUnitGetDate) {

        unitGetDate = newUnitGetDate;
    }

    /**
     * <p>[概 要] 設備変更有無フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0075SP対応により追加。</p>
     * @param newEquipChangeFlg 設備変更有無フラグ
     */
    public void setEquipChangeFlg(boolean newEquipChangeFlg) {

        equipChangeFlg = newEquipChangeFlg;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] "name = value, name = value, ..." の書式で全てのパラメータの内容を
     *            書式編集した文字列を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());

        sb.append(", neededSisnkai = ");
        sb.append(neededSisnkai);
        sb.append(", instBilInfoBO = ");
        sb.append(instBilInfoBO);
        sb.append(arrayToString("receptEquipInfoMSeriesGetRsltBO",
            receptEquipInfoMSeriesGetRsltBO));
        sb.append(arrayToString("receptEquipInfoBSeriesGetRsltBO",
            receptEquipInfoBSeriesGetRsltBO));
        sb.append(arrayToString("receptEquipInfoNoBSeriesGetRsltBO",
            receptEquipInfoNoBSeriesGetRsltBO));
        sb.append(arrayToString("supplyInfoBO", supplyInfoBO));
        sb.append(arrayToString("floorListInfoBO", floorListInfoBO));
        sb.append(arrayToString("supplyListInfoBO", supplyListInfoBO));
        sb.append(arrayToString("asstManageCOListInfoBO",
            asstManageCOListInfoBO));
        sb.append(arrayToString("equipGroupListInfoBO", equipGroupListInfoBO));

        sb.append(arrayToString("receptEquipGokiListInfoMSeriesBO",
            receptEquipGokiListInfoMSeriesBO));
        sb.append(arrayToString("receptEquipGokiListInfoBSeriesBO",
            receptEquipGokiListInfoBSeriesBO));
        sb.append(", comAlarmCommTrbl = ");
        sb.append(comAlarmCommTrbl);
        sb.append(", comAlarmPowerfailExistThisBil = ");
        sb.append(comAlarmPowerfailExistThisBil);
        sb.append(", comAlarmPowerfailExistOtherBil = ");
        sb.append(comAlarmPowerfailExistOtherBil);
        sb.append(", comAlarmEng = ");
        sb.append(comAlarmEng);
        sb.append(", comAlarmBSeriesInfoThisBil = ");
        sb.append(comAlarmBSeriesInfoThisBil);
        sb.append(", comAlarmBSeriesInfoOtherBil = ");
        sb.append(comAlarmBSeriesInfoOtherBil);
        sb.append(", bilStatEnterExist = ");
        sb.append(bilStatEnterExist);

        sb.append(", bilStatSpecifyWorkExist = ");
        sb.append(bilStatSpecifyWorkExist);
        sb.append(", bilStatPowerfailMaskExist = ");
        sb.append(bilStatPowerfailMaskExist);

        sb.append(arrayToString("commTrblAlarmMSeriesBO",
            commTrblAlarmMSeriesBO));

        sb.append(arrayToString("commTrblAlarmBSeriesBO",
            commTrblAlarmBSeriesBO));

        sb.append(arrayToString("reTestBO", reTestBO));

        sb.append(arrayToString("equipStatInfoBO", equipStatInfoBO));
        //CWK2-0075SP 追加開始
        sb.append(arrayToString("equipDetailInfoBO", equipDetailInfoBO));
        //CWK2-0075SP 追加終了
        sb.append(arrayToString("measInfoBO", measInfoBO));
        sb.append(arrayToString("alarmInfoBO", alarmInfoBO));
        sb.append(arrayToString("engStrgbatInfoBO", engStrgbatInfoBO));
        sb.append(arrayToString("strgbatNmInfoBO", strgbatNmInfoBO));
        //CWK2-0075SP 追加開始
        sb.append(", dataCreateDate = ");
        sb.append(dataCreateDate);
        sb.append(", recordUpdateDate = ");
        sb.append(recordUpdateDate);
        sb.append(", unitGetDate = ");
        sb.append(unitGetDate);
        sb.append(", equipChangeFlg = ");
        sb.append(equipChangeFlg);
        //CWK2-0075SP 追加終了

        return sb.toString();
    }

    /**
     * <p>[概 要] フィールド値の配列で length が 0 のフィールド値のインスタンスに null を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void setNull() {

        if (receptEquipInfoMSeriesGetRsltBO != null
            && receptEquipInfoMSeriesGetRsltBO.length == 0) {
            receptEquipInfoMSeriesGetRsltBO = null;
        }
        if (receptEquipInfoBSeriesGetRsltBO != null
            && receptEquipInfoBSeriesGetRsltBO.length == 0) {
            receptEquipInfoBSeriesGetRsltBO = null;
        }
        if (receptEquipInfoNoBSeriesGetRsltBO != null
            && receptEquipInfoNoBSeriesGetRsltBO.length == 0) {
            receptEquipInfoNoBSeriesGetRsltBO = null;
        }
        if (supplyInfoBO != null && supplyInfoBO.length == 0) {
            supplyInfoBO = null;
        }
        if (floorListInfoBO != null && floorListInfoBO.length == 0) {
            floorListInfoBO = null;
        }
        if (supplyListInfoBO != null && supplyListInfoBO.length == 0) {
            supplyListInfoBO = null;
        }

        if (asstManageCOListInfoBO != null
            && asstManageCOListInfoBO.length == 0) {
            asstManageCOListInfoBO = null;
        }
        if (equipGroupListInfoBO != null && equipGroupListInfoBO.length == 0) {
            equipGroupListInfoBO = null;
        }
        if (receptEquipGokiListInfoMSeriesBO != null
            && receptEquipGokiListInfoMSeriesBO.length == 0) {
            receptEquipGokiListInfoMSeriesBO = null;
        }
        if (receptEquipGokiListInfoBSeriesBO != null
            && receptEquipGokiListInfoBSeriesBO.length == 0) {
            receptEquipGokiListInfoBSeriesBO = null;
        }

        if (commTrblAlarmMSeriesBO != null
            && commTrblAlarmMSeriesBO.length == 0) {
            commTrblAlarmMSeriesBO = null;
        }
        if (commTrblAlarmBSeriesBO != null
            && commTrblAlarmBSeriesBO.length == 0) {
            commTrblAlarmBSeriesBO = null;
        }
        if (reTestBO != null && reTestBO.length == 0) {
            reTestBO = null;
        }
        if (equipStatInfoBO != null && equipStatInfoBO.length == 0) {
            equipStatInfoBO = null;
        }
        //CWK2-0075SP 追加開始
        if (equipDetailInfoBO != null && equipDetailInfoBO.length == 0) {
            equipDetailInfoBO = null;
        }
        //CWK2-0075SP 追加終了
        if (measInfoBO != null && measInfoBO.length == 0) {
            measInfoBO = null;
        }
        if (alarmInfoBO != null && alarmInfoBO.length == 0) {
            alarmInfoBO = null;
        }
        if (engStrgbatInfoBO != null && engStrgbatInfoBO.length == 0) {
            engStrgbatInfoBO = null;
        }
        if (strgbatNmInfoBO != null && strgbatNmInfoBO.length == 0) {
            strgbatNmInfoBO = null;
        }
    }
}

/*
 * $Log: RegIntMeasRedispReplyMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
package jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl;

// CWK2-0151 SP 追加開始
import java.sql.Timestamp;
// CWK2-0151 SP 追加終了

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;


/**
 * <p>[概 要] 一般設備実行ボタン押下応答電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>[履 歴] 2006/04/11 CWK2-0012SP 対応。
              2006/05/26 CWK2-0151 SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 * @author 2006/04/11 伊藤正顕 CWK2-0012 SP 故障改修
 * @author 2006/05/26 梅崎 聡 CWK2-0151 SP 故障対応
 */
public class GeneralEquipActButtonPushReplyMsgBO extends AbstractCsMessage implements IReplyRemoteCtrlStartParamBO,
                IReplyGeneralEquipRemoteCtrlParamBO, IReplyRegIntMeasResultGetParamBO, IReplyAlarmHistoryGetParamBO,
                IReplyScrInitInfoGetParamBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GeneralEquipActButtonPushReplyMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 要求管理IDです。
     */
    private long youkyukId = NullValueConstants.LONG_NULL;

    /**
     * 遠隔制御設定IDです。
     */
    private long enkseId = NullValueConstants.LONG_NULL;

    /**
     * 手元試験中フラグです。
     */
    private int sikenFlg = 0;

    /**
     * 強制フラグです。
     */
    private int compulActFlg = 0;

    /**
     * 定間隔計測結果取得有無フラグです。
     */
    private int regIntMeasResultFlg = 0;

    /**
     * 発生中警報取得有無フラグです。
     */
    private int genDuringAlarmFlg = 0;

    /**
     * 通信異常発生有無フラグです。
     */
    private int commErrorFlg = 0;

    /**
     * 蓄電池情報取得有無フラグです。
     */
    private int batteryInfoFlg = 0;

    /**
     * エンジン情報取得有無フラグです。
     */
    private int engineInfoFlg = 0;

    /**
     * ビル警報表示件数です。
     */
    private int billAlarmDispCount = 0;

    /**
     * ビル警報表示情報です。
     */
    private BillAlarmDispInfo[] billAlarmDispInfo = null;

    /**
     * 定間隔計測取得タイマ間隔です。
     */
    private int regIntMeasGetTimeInt = 0;

    /**
     * 警報履歴取得タイマ間隔です。
     */
    private int alarmHistoryGetTimeInt = 0;

    /**
     * ビル表示１です。
     */
    private int billDisp1 = 0;

    /**
     * ビル表示２です。
     */
    private int billDisp2 = 0;

    /**
     * 遠隔制御項目情報です。
     */
    private SeigyoKomokuInfo[] seigyoKomokuInfo = null;

    /**
     * 運転状態情報項目です。
     */
    private OpeStatInfoKomoku[] opeStatInfoKomoku = null;

    /**
     * 設備資産管理事業所です。
     */
    private String sisnJgshNm = null;

    /**
     * 発生中警報情報です。
     */
    private GenDuringAlarmInfo[] genDuringAlarmInfo = null;

    /**
     * 定間隔計測値情報です。
     */
    private RegIntMeasResultInfo[] regIntMeasResultInfo = null;

    /**
     * エンジン・蓄電池運転時間情報です。
     */
    private EngStrgbatUntenTmInfo[] engStrgbatUntenTmInfo = null;

    /**
     * 蓄電池名称情報です。
     */
    private StrgbatNmInfo[] strgbatNmInfo = null;

    /**
     * ビル・設備関連情報です。
     */
    private BillEquipRelInfo billEquipRelInfo = null;

    // CWK2-0151 SP 削除開始
//  /**
//   * 一般設備制御結果です。
//   */
//  private String ctrlRslt = null;
//
//  /**
//   * 一般設備制御エラー内容です。
//   */
//  private String ctrlErrorNaiyo = null;
    // CWK2-0151 SP 削除終了

    // CWK2-0151 SP 追加開始
    /**
     * 一般設備遠隔制御結果情報です。
     */
    private GeneralEquipRemoteCtrlRsltGroup[] generalEquipRemoteCtrlRsltGroup = null;

    /**
     * 前回取得日時です。
     */
    private Timestamp beforeGetTime;
    // CWK2-0151 SP 追加終了

    //CWK2-0012SP 追加開始
    /**
     * 要求制限有無フラグです。
     */
    private boolean requestLimitFlg = false;

    /**
     * 要求制限エラー内容です。
     */
    private String requestLimitErrorNaiyo = null;
    //CWK2-0012SP 追加終了

    /**
     * <ps>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public GeneralEquipActButtonPushReplyMsgBO() {

        super();
    }


    /**
     * <ps>[概 要] コピーコンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 要求電文
     */
    public GeneralEquipActButtonPushReplyMsgBO(AbstractCsMessage requestMessage) {

        super(requestMessage);
    }


    /**
     * <p>[概 要] 要求管理IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 要求管理ID
     */
    public long getYoukyukId() {

        return youkyukId;
    }


    /**
     * <p>[概 要] 要求管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYoukyukId 要求管理ID
     */
    public void setYoukyukId(long newYoukyukId) {

        youkyukId = newYoukyukId;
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
     * <p>[概 要] 手元試験中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 手元試験中フラグ
     */
    public int getSikenFlg() {

        return sikenFlg;
    }


    /**
     * <p>[概 要] 手元試験中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSikenFlg 手元試験中フラグ
     */
    public void setSikenFlg(int newSikenFlg) {

        sikenFlg = newSikenFlg;
    }


    /**
     * <p>[概 要] 強制フラグします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 強制フラグ
     */
    public int getCompulActFlg() {

        return compulActFlg;
    }


    /**
     * <p>[概 要] 強制フラグします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCompulActFlg 強制フラグ
     */
    public void setCompulActFlg(int newCompulActFlg) {

        compulActFlg = newCompulActFlg;

    }


    /**
     * <p>[概 要] 蓄電池情報取得有無フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 蓄電池情報取得有無フラグ
     */
    public int getBatteryInfoFlg() {

        return batteryInfoFlg;
    }


    /**
     * <p>[概 要] 蓄電池情報取得有無フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBatteryInfoFlg 蓄電池情報取得有無フラグ
     */
    public void setBatteryInfoFlg(int newBatteryInfoFlg) {

        batteryInfoFlg = newBatteryInfoFlg;
    }


    /**
     * <p>[概 要] 通信異常発生有無フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通信異常発生有無フラグ
     */
    public int getCommErrorFlg() {

        return commErrorFlg;
    }


    /**
     * <p>[概 要] 通信異常発生有無フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCommErrorFlg 通信異常発生有無フラグ
     */
    public void setCommErrorFlg(int newCommErrorFlg) {

        commErrorFlg = newCommErrorFlg;
    }


    /**
     * <p>[概 要] エンジン情報取得有無フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エンジン情報取得有無フラグ
     */
    public int getEngineInfoFlg() {

        return engineInfoFlg;
    }


    /**
     * <p>[概 要] エンジン情報取得有無フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEngineInfoFlg エンジン情報取得有無フラグ
     */
    public void setEngineInfoFlg(int newEngineInfoFlg) {

        engineInfoFlg = newEngineInfoFlg;
    }


    /**
     * <p>[概 要] 発生中警報取得有無フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中警報取得有無フラグ
     */
    public int getGenDuringAlarmFlg() {

        return genDuringAlarmFlg;
    }


    /**
     * <p>[概 要] 発生中警報取得有無フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenDuringAlarmFlg 発生中警報取得有無フラグ
     */
    public void setGenDuringAlarmFlg(int newGenDuringAlarmFlg) {

        genDuringAlarmFlg = newGenDuringAlarmFlg;
    }


    /**
     * <p>[概 要] 定間隔計測結果取得有無フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定間隔計測結果取得有無フラグ
     */
    public int getRegIntMeasResultFlg() {

        return regIntMeasResultFlg;
    }


    /**
     * <p>[概 要] 定間隔計測結果取得有無フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRegIntMeasResultFlg 定間隔計測結果取得有無フラグ
     */
    public void setRegIntMeasResultFlg(int newRegIntMeasResultFlg) {

        regIntMeasResultFlg = newRegIntMeasResultFlg;
    }


    /**
     * <p>[概 要] ビル警報表示件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル警報表示件数
     */
    public int getBillAlarmDispCount() {

        return billAlarmDispCount;
    }


    /**
     * <p>[概 要] ビル警報表示件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillAlarmDispCount ビル警報表示件数
     */
    public void setBillAlarmDispCount(int newBillAlarmDispCount) {

        billAlarmDispCount = newBillAlarmDispCount;
    }


    /**
     * <p>[概 要] ビル警報表示情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル警報表示情報
     */
    public BillAlarmDispInfo[] getBillAlarmDispInfo() {

        return billAlarmDispInfo;
    }


    /**
     * <p>[概 要] ビル警報表示情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillAlarmDispInfo ビル警報表示情報
     */
    public void setBillAlarmDispInfo(BillAlarmDispInfo[] newBillAlarmDispInfo) {

        billAlarmDispInfo = newBillAlarmDispInfo;
    }


    /**
     * <p>[概 要] 定間隔計測取得タイマ間隔を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定間隔計測取得タイマ間隔
     */
    public int getRegIntMeasGetTimeInt() {

        return regIntMeasGetTimeInt;
    }


    /**
     * <p>[概 要] 定間隔計測取得タイマ間隔を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRegIntMeasGetTimeInt 定間隔計測取得タイマ間隔
     */
    public void setRegIntMeasGetTimeInt(int newRegIntMeasGetTimeInt) {

        regIntMeasGetTimeInt = newRegIntMeasGetTimeInt;
    }


    /**
     * <p>[概 要] 警報履歴取得タイマ間隔を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報履歴取得タイマ間隔
     */
    public int getAlarmHistoryGetTimeInt() {

        return alarmHistoryGetTimeInt;
    }


    /**
     * <p>[概 要] 警報履歴取得タイマ間隔を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmHistoryGetTimeInt 警報履歴取得タイマ間隔
     */
    public void setAlarmHistoryGetTimeInt(int newAlarmHistoryGetTimeInt) {

        alarmHistoryGetTimeInt = newAlarmHistoryGetTimeInt;
    }


    /**
     * <p>[概 要] ビル表示１を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル表示１
     */
    public int getBillDisp1() {

        return billDisp1;
    }


    /**
     * <p>[概 要] ビル表示１を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillDisp1 ビル表示１
     */
    public void setBillDisp1(int newBillDisp1) {

        billDisp1 = newBillDisp1;
    }


    /**
     * <p>[概 要] ビル表示２を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル表示２
     */
    public int getBillDisp2() {

        return billDisp2;
    }


    /**
     * <p>[概 要] ビル表示２を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillDisp2 ビル表示２
     */
    public void setBillDisp2(int newBillDisp2) {

        billDisp2 = newBillDisp2;
    }


    /**
     * <p>[概 要] 遠隔制御項目情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遠隔制御項目情報
     */
    public SeigyoKomokuInfo[] getSeigyoKomokuInfo() {

        return seigyoKomokuInfo;
    }


    /**
     * <p>[概 要] 遠隔制御項目情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSeigyoKomokuInfo 遠隔制御項目情報
     */
    public void setSeigyoKomokuInfo(SeigyoKomokuInfo[] newSeigyoKomokuInfo) {

        seigyoKomokuInfo = newSeigyoKomokuInfo;
    }


    /**
     * <p>[概 要] 運転状態情報項目を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態情報項目
     */
    public OpeStatInfoKomoku[] getOpeStatInfoKomoku() {

        return opeStatInfoKomoku;
    }


    /**
     * <p>[概 要] 運転状態情報項目を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpeStatInfoKomoku 運転状態情報項目
     */
    public void setOpeStatInfoKomoku(OpeStatInfoKomoku[] newOpeStatInfoKomoku) {

        opeStatInfoKomoku = newOpeStatInfoKomoku;
    }


    /**
     * <p>[概 要] 設備資産管理事業所を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備資産管理事業所
     */
    public String getSisnJgshNm() {

        return sisnJgshNm;
    }


    /**
     * <p>[概 要] 設備資産管理事業所を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnJgshNm 設備資産管理事業所
     */
    public void setSisnJgshNm(String newSisnJgshNm) {

        sisnJgshNm = newSisnJgshNm;
    }


    /**
     * <p>[概 要] 発生中警報情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中警報情報
     */
    public GenDuringAlarmInfo[] getGenDuringAlarmInfo() {

        return genDuringAlarmInfo;
    }


    /**
     * <p>[概 要] 発生中警報情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenDuringAlarmInfo  発生中警報情報
     */
    public void setGenDuringAlarmInfo(GenDuringAlarmInfo[] newGenDuringAlarmInfo) {

        genDuringAlarmInfo = newGenDuringAlarmInfo;
    }


    /**
     * <p>[概 要] エンジン・蓄電池運転時間情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エンジン・蓄電池運転時間情報
     */
    public EngStrgbatUntenTmInfo[] getEngStrgbatUntenTmInfo() {

        return engStrgbatUntenTmInfo;
    }


    /**
     * <p>[概 要] エンジン・蓄電池運転時間情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEngStrgbatUntenTmInfo  エンジン・蓄電池運転時間情報
     */
    public void setEngStrgbatUntenTmInfo(EngStrgbatUntenTmInfo[] newEngStrgbatUntenTmInfo) {

        engStrgbatUntenTmInfo = newEngStrgbatUntenTmInfo;
    }


    /**
     * <p>[概 要] 蓄電池名称情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 蓄電池名称情報
     */
    public StrgbatNmInfo[] getStrgbatNmInfo() {

        return strgbatNmInfo;
    }


    /**
     * <p>[概 要] 蓄電池名称情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newStrgbatNmInfo  蓄電池名称情報
     */
    public void setStrgbatNmInfo(StrgbatNmInfo[] newStrgbatNmInfo) {

        strgbatNmInfo = newStrgbatNmInfo;

    }


    /**
     * <p>[概 要] 定間隔計測値情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定間隔計測値情報
     */
    public RegIntMeasResultInfo[] getRegIntMeasResultInfo() {

        return regIntMeasResultInfo;
    }


    /**
     * <p>[概 要] 定間隔計測値情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRegIntMeasResultInfo 定間隔計測値情報
     */
    public void setRegIntMeasResultInfo(RegIntMeasResultInfo[] newRegIntMeasResultInfo) {

        regIntMeasResultInfo = newRegIntMeasResultInfo;
    }


    /**
     * <p>[概 要] ビル・設備関連情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル・設備関連情報
     */
    public BillEquipRelInfo getBillEquipRelInfo() {

        return billEquipRelInfo;
    }


    /**
     * <p>[概 要] ビル・設備関連情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillEquipRelInfo ビル・設備関連情報
     */
    public void setBillEquipRelInfo(BillEquipRelInfo newBillEquipRelInfo) {

        billEquipRelInfo = newBillEquipRelInfo;

    }


    // CWK2-0151 SP 削除開始
//  /**
//   * <p>[概 要] 一般設備制御結果を返します。</p>
//   * <p>[詳 細] 特にありません。</p>
//   * <p>[備 考] 特にありません。</p>
//   * @return 一般設備制御結果
//   */
//  public String getCtrlRslt() {
//
//      return ctrlRslt;
//  }
//
//
//  /**
//   * <p>[概 要] 一般設備制御結果を設定します。</p>
//   * <p>[詳 細] 特にありません。</p>
//   * <p>[備 考] 特にありません。</p>
//   * @param newCtrlRslt 一般設備制御結果
//   */
//  public void setCtrlRslt(String newCtrlRslt) {
//
//      ctrlRslt = newCtrlRslt;
//  }
//
//
//  /**
//   * <p>[概 要] 一般設備制御エラー内容を返します。</p>
//   * <p>[詳 細] 特にありません。</p>
//   * <p>[備 考] 特にありません。</p>
//   * @return 一般設備制御エラー内容
//   */
//  public String getCtrlErrorNaiyo() {
//
//      return ctrlErrorNaiyo;
//  }
//
//
//  /**
//   * <p>[概 要] 一般設備制御エラー内容を設定します。</p>
//   * <p>[詳 細] 特にありません。</p>
//   * <p>[備 考] 特にありません。</p>
//   * @param newCtrlErrorNaiyo 一般設備制御エラー内容
//   */
//  public void setCtrlErrorNaiyo(String newCtrlErrorNaiyo) {
//
//      ctrlErrorNaiyo = newCtrlErrorNaiyo;
//  }
    // CWK2-0151 SP 削除終了


    /**
     * <p>[概 要] 一般設備遠隔制御結果情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0151SP対応により追加。</p>
     * @return 一般設備遠隔制御結果情報
     */
    public GeneralEquipRemoteCtrlRsltGroup[] getGeneralEquipRemoteCtrlRsltGroup() {

        return generalEquipRemoteCtrlRsltGroup;
    }


    /**
     * <p>[概 要] 一般設備遠隔制御結果情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0151SP対応により追加。</p>
     * @param newGeneralEquipRemoteCtrlRsltGroup  一般設備遠隔制御結果情報
     */
    public void setGeneralEquipRemoteCtrlRsltGroup(
            GeneralEquipRemoteCtrlRsltGroup[] newGeneralEquipRemoteCtrlRsltGroup) {

        generalEquipRemoteCtrlRsltGroup = newGeneralEquipRemoteCtrlRsltGroup;
    }


    /**
     * <p>[概 要] 前回取得日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0151SP対応により追加。</p>
     * @return 前回取得日時
     */
    public Timestamp getBeforeGetTime() {

        return beforeGetTime;
    }


    /**
     * <p>[概 要] 前回取得日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0151SP対応により追加。</p>
     * @param newBeforeGetTime 前回取得日時
     */
    public void setBeforeGetTime(Timestamp newBeforeGetTime) {

        beforeGetTime = newBeforeGetTime;
    }


    /**
     * <p>[概 要] 要求制限有無フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0012SP対応により追加。</p>
     * @return 要求制限有無フラグ
     */
    public boolean getRequestLimitFlg() {

        return requestLimitFlg;
    }


    /**
     * <p>[概 要] 要求制限有無フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0012SP対応により追加。</p>
     * @param newRequestLimitFlg 要求制限有無フラグ
     */
    public void setRequestLimitFlg(boolean newRequestLimitFlg) {

        requestLimitFlg = newRequestLimitFlg;
    }


    /**
     * <p>[概 要] 要求制限エラー内容を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0012SP対応により追加。</p>
     * @return 要求制限エラー内容
     */
    public String getRequestLimitErrorNaiyo() {

        return requestLimitErrorNaiyo;
    }


    /**
     * <p>[概 要] 要求制限エラー内容を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0012SP対応により追加。</p>
     * @param newRequestLimitErrorNaiyo 要求制限エラー内容
     */
    public void setRequestLimitErrorNaiyo(String newRequestLimitErrorNaiyo) {

        requestLimitErrorNaiyo = newRequestLimitErrorNaiyo;
    }


    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());
        sb.append(", youkyukId = ");
        sb.append(youkyukId);
        sb.append(", enkseId = ");
        sb.append(enkseId);
        sb.append(", sikenFlg = ");
        sb.append(sikenFlg);
        sb.append(", compulActFlg = ");
        sb.append(compulActFlg);
        sb.append(", regIntMeasResultFlg = ");
        sb.append(regIntMeasResultFlg);
        sb.append(", genDuringAlarmFlg = ");
        sb.append(genDuringAlarmFlg);
        sb.append(", commErrorFlg = ");
        sb.append(commErrorFlg);
        sb.append(", batteryInfoFlg = ");
        sb.append(batteryInfoFlg);
        sb.append(", engineInfoFlg = ");
        sb.append(engineInfoFlg);
        sb.append(", billAlarmDispCount = ");
        sb.append(billAlarmDispCount);
        sb.append(", regIntMeasGetTimeInt = ");
        sb.append(regIntMeasGetTimeInt);
        sb.append(", alarmHistoryGetTimeInt = ");
        sb.append(alarmHistoryGetTimeInt);
        sb.append(", billDisp1 = ");
        sb.append(billDisp1);
        sb.append(", billDisp2 = ");
        sb.append(billDisp2);
        sb.append(", sisnJgshNm = ");
        sb.append(sisnJgshNm);
        if (billAlarmDispInfo != null) {
            sb.append(", {billAlarmDispInfo[0] = {");
            sb.append(billAlarmDispInfo[0].toString(0));
            sb.append("}");
            for (int i = 1; i < billAlarmDispInfo.length; i++) {
                sb.append(", billAlarmDispInfo[" + i + "] = {");
                sb.append(billAlarmDispInfo[i].toString(i));
                sb.append("}");
            }
            sb.append("}");
        } else {
            sb.append(", billAlarmDispInfo = ");
            sb.append(billAlarmDispInfo);
        }
        if (seigyoKomokuInfo != null) {
            sb.append(", {seigyoKomokuInfo[0] = {");
            sb.append(seigyoKomokuInfo[0].toString(0));
            sb.append("}");
            for (int i = 1; i < seigyoKomokuInfo.length; i++) {
                sb.append(", seigyoKomokuInfo[" + i + "] = {");
                sb.append(seigyoKomokuInfo[i].toString(i));
                sb.append("}");
            }
            sb.append("}");
        } else {
            sb.append(", seigyoKomokuInfo = ");
            sb.append(seigyoKomokuInfo);
        }
        if (opeStatInfoKomoku != null) {
            sb.append(", {opeStatInfoKomoku[0] = {");
            sb.append(opeStatInfoKomoku[0].toString(0));
            sb.append("}");
            for (int i = 1; i < opeStatInfoKomoku.length; i++) {
                sb.append(", opeStatInfoKomoku[" + i + "] = {");
                sb.append(opeStatInfoKomoku[i].toString(i));
                sb.append("}");
            }
            sb.append("}");
        } else {
            sb.append(", opeStatInfoKomoku = ");
            sb.append(opeStatInfoKomoku);
        }
        if (genDuringAlarmInfo != null) {
            sb.append(", {genDuringAlarmInfo[0] = {");
            sb.append(genDuringAlarmInfo[0].toString(0));
            sb.append("}");
            for (int i = 1; i < genDuringAlarmInfo.length; i++) {
                sb.append(", genDuringAlarmInfo[" + i + "] = {");
                sb.append(genDuringAlarmInfo[i].toString(i));
                sb.append("}");
            }
            sb.append("}");
        } else {
            sb.append(", genDuringAlarmInfo = ");
            sb.append(genDuringAlarmInfo);
        }
        if (regIntMeasResultInfo != null) {
            sb.append(", {regIntMeasResultInfo[0] = {");
            sb.append(regIntMeasResultInfo[0].toString(0));
            sb.append("}");
            for (int i = 1; i < regIntMeasResultInfo.length; i++) {
                sb.append(", regIntMeasResultInfo[" + i + "] = {");
                sb.append(regIntMeasResultInfo[i].toString(i));
                sb.append("}");
            }
            sb.append("}");
        } else {
            sb.append(", regIntMeasResultInfo = ");
            sb.append(regIntMeasResultInfo);
        }
        if (engStrgbatUntenTmInfo != null) {
            sb.append(", {engStrgbatUntenTmInfo[0] = {");
            sb.append(engStrgbatUntenTmInfo[0].toString(0));
            sb.append("}");
            for (int i = 1; i < engStrgbatUntenTmInfo.length; i++) {
                sb.append(", engStrgbatUntenTmInfo[" + i + "] = {");
                sb.append(engStrgbatUntenTmInfo[i].toString(i));
                sb.append("}");
            }
            sb.append("}");
        } else {
            sb.append(", engStrgbatUntenTmInfo = ");
            sb.append(engStrgbatUntenTmInfo);
        }
        if (strgbatNmInfo != null) {
            sb.append(", {strgbatNmInfo[0] = {");
            sb.append(strgbatNmInfo[0].toString(0));
            sb.append("}");
            for (int i = 1; i < strgbatNmInfo.length; i++) {
                sb.append(", strgbatNmInfo[" + i + "] = {");
                sb.append(strgbatNmInfo[i].toString(i));
                sb.append("}");
            }
            sb.append("}");
        } else {
            sb.append(", strgbatNmInfo = ");
            sb.append(strgbatNmInfo);
        }
        if (billEquipRelInfo != null) {
            sb.append(", {billEquipRelInfo[0] = {");
            sb.append(billEquipRelInfo.toString(0));
            sb.append("}");
            sb.append("}");
        } else {
            sb.append(", billEquipRelInfo = ");
            sb.append(billEquipRelInfo);
        }
        // CWK2-0151 SP 削除開始
//      sb.append(", ctrlRslt = ");
//      sb.append(ctrlRslt);
//      sb.append(", ctrlErrorNaiyo = ");
//      sb.append(ctrlErrorNaiyo);
        // CWK2-0151 SP 削除終了
        // CWK2-0151 SP 追加開始
        if (generalEquipRemoteCtrlRsltGroup != null) {
            sb.append(", {generalEquipRemoteCtrlRsltGroup[0] = {");
            sb.append(generalEquipRemoteCtrlRsltGroup[0].toString(0));
            sb.append("}");
            for (int i = 1; i < generalEquipRemoteCtrlRsltGroup.length; i++) {
                sb.append(", generalEquipRemoteCtrlRsltGroup[" + i + "] = {");
                sb.append(generalEquipRemoteCtrlRsltGroup[i].toString(i));
                sb.append("}");
            }
            sb.append("}");
        } else {
            sb.append(", generalEquipRemoteCtrlRsltGroup = ");
            sb.append(generalEquipRemoteCtrlRsltGroup);
        }
        sb.append(", beforeGetTime = ");
        sb.append(beforeGetTime);
        // CWK2-0151 SP 追加終了
        //CWK2-0012SP 修正開始
        sb.append(", requestLimitFlg = ");
        sb.append(requestLimitFlg);
        sb.append(", requestLimitErrorNaiyo = ");
        sb.append(requestLimitErrorNaiyo);
        //CWK2-0012SP 修正終了
        return sb.toString();
    }

}

/*
 * $Log: GeneralEquipActButtonPushReplyMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
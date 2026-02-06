package jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage;

import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.BillDeleteFlgConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.ConfirmAlmUpdFlgConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.UdgenAlarmFlgConstants;
//CW22-0154SI 追加開始
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.BillMonitoringTargetFlgConstants;
//CW22-0154SI 追加終了
// CW22-0126SI 追加開始
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.ConfirmedFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
// CW22-0126SI 追加終了
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.UdgenScrDispFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] ビル情報を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/17 v2_2-18 変更</p>
 * <p>[履 歴] 2007/03/23 CW22-0154SI バグ修正</p>
 * <p>[履 歴] 2007/03/27 CW22-0149SI バグ修正
 *            2007/11//02 v3_1-23 変更
 *            2007/12/12 v3_2-365 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大畑 康一
 * @author 2007/01/17 金 鍾煥 v2_2-18 変更
 * @author 2007/03/01 金 鍾煥 CW22-0126SIバグ修正
 * @author 2007/03/23 鄭 林琳 CW22-0154SIバグ修正
 * @author 2007/03/27 鄭 林琳 CW22-0149SIバグ修正
 * @author 2007/11/02 方 頴慧 v3_1-23 変更
 * @author 2007/12/12 方 頴慧 v3_2-365 変更
 **/
public final class BillInfo {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BillInfo.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(BillInfo.class);

    /**
     * ビルIDです。
     */
    private String billId;

    /**
     * ブロック支店CDです。
     */
    private int sitenCd = NullValueConstants.INT_NULL;

    /**
     * ブロック支店名称です。
     */
    private String sitenNm;

    /**
     * 県域支店CDです。
     */
    private int eigyoCd = NullValueConstants.INT_NULL;

    /**
     * 県域支店名称です。
     */
    private String eigyoNm;

    /**
     * サービスセンタCDです。
     */
    private int scCd = NullValueConstants.INT_NULL;

    /**
     * サービスセンタ名称です。
     */
    private String scNm;

    /**
     * ビルランクCDです。
     */
    private int blrankCd = NullValueConstants.INT_NULL;

    /**
     * ビルランク記号です。
     */
    private String billRk;

    /**
     * ビル名称です。
     */
    private String billNm;

    /**
     * ビル読み仮名です。
     */
    private String billKnm;

    /**
     * 監視資産管理会社CDです。
     */
    private int kSisnkaiCd = NullValueConstants.INT_NULL;

    /**
     * 監視資産管理会社名称です。
     */
    private String kSisnkaiNm;

    /**
     * 入局状態です。(件数を表すので0で初期化しておく)
     */
    private int enterStat = 0;

    /**
     * 特定作業中フラグです。
     */
    private int tokuteiOnFlg = NullValueConstants.INT_NULL;

    /**
     * エンジン有無です。
     */
    private int engFlag = NullValueConstants.INT_NULL;

    /**
     * 簡易RE有無です。
     */
    private boolean bkupREFlag = false;

    /**
     * 警報マスク設定フラグです。
     */
    private int keihoMskSetupFlg = 0;

    /**
     * ビル削除中フラグです。
     */
    private int billDeleteFlg = 0;

    /**
     * 未確認警報情報です。
     */
    private final UnconfirmedArmInfo unconfirmedArmInfo = new UnconfirmedArmInfo();

    /**
     * 発生中警報情報です。
     */
    private final UdgenAlarmInfo udgenAlarmInfo = new UdgenAlarmInfo();

    /**
     * このビル情報に紐付く警報情報です。
     */
    private final List alarmInfoList = new ArrayList();

    /**
     * このビル情報に紐付く設備運転状態情報です。
     */
    private final List equipOpeStatInfoList = new ArrayList();

    //v2_2-18追加開始
    /**
     * このビル情報に紐付くビル停電管理情報です。
     */
    private final List powerfailInfoList = new ArrayList();

    /**
     * 受電形態です。
     */
    private int receivedType = NullValueConstants.INT_NULL;

    /**
     * 受電形態名称です。
     */
    private String receivedTypeNm = null;

    /**
     * 業拡装置有無フラグです。
     */
    private int gyokakuFlg = NullValueConstants.INT_NULL;
    //v2_2-18追加終了

    //CW22-0154SI追加開始
    /**
     * 監視対象ビルフラグです。
     */
    private int billMonitoringTargetFlg = BillMonitoringTargetFlgConstants.ON;
    //CW22-0154SI追加終了
    //v3_1-23 追加開始
    /**
     * 確認警報更新フラグです。
     */
    private int confirmUpdFlg = ConfirmAlmUpdFlgConstants.INIT_FLG;

    /**
     * 対応分類付与警報数です。(件数を表すので0で初期化しておく)
     */
    private int taiouKindCnt = 0;
    //v3_1-23 追加終了
    //v3_2-365 追加開始
    /**
     * ビル特異情報有無フラグです。
     */
    private int biltokuinfoFlg = NullValueConstants.INT_NULL;    
    //v3_2-365 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public BillInfo() {
    }

    /**
     * <p>[概 要] ビルIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルID
     */
    public String getBillId() {
        return this.billId;
    }

    /**
     * <p>[概 要] ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルID
     */
    public void setBillId(String newBillId) {
        this.billId = newBillId;
    }

    /**
     * <p>[概 要] ビル読み仮名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル読み仮名
     */
    public String getBillKnm() {
        return this.billKnm;
    }

    /**
     * <p>[概 要] ビル読み仮名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillKnm ビル読み仮名
     */
    public void setBillKnm(String newBillKnm) {
        this.billKnm = newBillKnm;
    }

    /**
     * <p>[概 要] ビル名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル名称
     */
    public String getBillNm() {
        return this.billNm;
    }

    /**
     * <p>[概 要] ビル名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillNm ビル名称
     */
    public void setBillNm(String newBillNm) {
        this.billNm = newBillNm;
    }

    /**
     * <p>[概 要] ビルランク記号を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランク記号
     */
    public String getBillRk() {
        return this.billRk;
    }

    /**
     * <p>[概 要] ビルランク記号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillRk ビルランク記号
     */
    public void setBillRk(String newBillRk) {
        this.billRk = newBillRk;
    }

    /**
     * <p>[概 要] 簡易RE有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易RE有無
     */
    public boolean getBkupREFlag() {
        return this.bkupREFlag;
    }

    /**
     * <p>[概 要] 簡易RE有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBkupREFlag 簡易RE有無
     */
    public void setBkupREFlag(boolean newBkupREFlag) {
        this.bkupREFlag = newBkupREFlag;
    }

    /**
     * <p>[概 要] ビルランクCDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランクCD
     */
    public int getBlrankCd() {
        return this.blrankCd;
    }

    /**
     * <p>[概 要] ビルランクCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBlrankCd ビルランクCD
     */
    public void setBlrankCd(int newBlrankCd) {
        this.blrankCd = newBlrankCd;
    }

    /**
     * <p>[概 要] 県域支店CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店CD
     */
    public int getEigyoCd() {
        return this.eigyoCd;
    }

    /**
     * <p>[概 要] 県域支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoCd 県域支店CD
     */
    public void setEigyoCd(int newEigyoCd) {
        this.eigyoCd = newEigyoCd;
    }

    /**
     * <p>[概 要] 県域支店名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店名称
     */
    public String getEigyoNm() {
        return this.eigyoNm;
    }

    /**
     * <p>[概 要] 県域支店名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoNm 県域支店名称
     */
    public void setEigyoNm(String newEigyoNm) {
        this.eigyoNm = newEigyoNm;
    }

    /**
     * <p>[概 要] エンジン有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エンジン有無
     */
    public int getEngFlag() {
        return this.engFlag;
    }

    /**
     * <p>[概 要] エンジン有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEngFlag エンジン有無
     */
    public void setEngFlag(int newEngFlag) {
        this.engFlag = newEngFlag;
    }

    /**
     * <p>[概 要] 入局状態を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 入局状態
     */
    public int getEnterStat() {
        return this.enterStat;
    }

    /**
     * <p>[概 要] 入局状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEnterStat 入局状態
     */
    public void setEnterStat(int newEnterStat) {
        this.enterStat = newEnterStat;
    }

    /**
     * <p>[概 要] 警報マスク設定フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報マスク設定フラグ
     */
    public int getKeihoMskSetupFlg() {
        return this.keihoMskSetupFlg;
    }

    /**
     * <p>[概 要] 警報マスク設定フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoMskSetupFlg 警報マスク設定フラグ
     */
    public void setKeihoMskSetupFlg(int newKeihoMskSetupFlg) {
        this.keihoMskSetupFlg = newKeihoMskSetupFlg;
    }

    /**
     * <p>[概 要] 監視資産管理会社CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視資産管理会社CD
     */
    public int getKSisnkaiCd() {
        return this.kSisnkaiCd;
    }

    /**
     * <p>[概 要] 監視資産管理会社CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiCd 監視資産管理会社CD
     */
    public void setKSisnkaiCd(int newSisnkaiCd) {
        this.kSisnkaiCd = newSisnkaiCd;
    }

    /**
     * <p>[概 要] 監視資産管理会社名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視資産管理会社名称
     */
    public String getKSisnkaiNm() {
        return this.kSisnkaiNm;
    }

    /**
     * <p>[概 要] 監視資産管理会社名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiNm 監視資産管理会社名称
     */
    public void setKSisnkaiNm(String newSisnkaiNm) {
        this.kSisnkaiNm = newSisnkaiNm;
    }

    /**
     * <p>[概 要] サービスセンタCDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタCD
     */
    public int getScCd() {
        return this.scCd;
    }

    /**
     * <p>[概 要] サービスセンタCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScCd サービスセンタCD
     */
    public void setScCd(int newScCd) {
        this.scCd = newScCd;
    }

    /**
     * <p>[概 要] サービスセンタ名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタ名称
     */
    public String getScNm() {
        return this.scNm;
    }

    /**
     * <p>[概 要] サービスセンタ名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScNm サービスセンタ名称
     */
    public void setScNm(String newScNm) {
        this.scNm = newScNm;
    }

    /**
     * <p>[概 要] ブロック支店CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店CD
     */
    public int getSitenCd() {
        return this.sitenCd;
    }

    /**
     * <p>[概 要] ブロック支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenCd ブロック支店CD
     */
    public void setSitenCd(int newSitenCd) {
        this.sitenCd = newSitenCd;
    }

    /**
     * <p>[概 要] ブロック支店名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店名称
     */
    public String getSitenNm() {
        return this.sitenNm;
    }

    /**
     * <p>[概 要] ブロック支店名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenNm ブロック支店名称
     */
    public void setSitenNm(String newSitenNm) {
        this.sitenNm = newSitenNm;
    }

    /**
     * <p>[概 要] 特定作業中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 特定作業中フラグ
     */
    public int getTokuteiOnFlg() {
        return this.tokuteiOnFlg;
    }

    /**
     * <p>[概 要] 特定作業中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTokuteiOnFlg 特定作業中フラグ
     */
    public void setTokuteiOnFlg(int newTokuteiOnFlg) {
        this.tokuteiOnFlg = newTokuteiOnFlg;
    }

    /**
     * <p>[概 要] ビル削除中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル削除中フラグ
     */
    public int getBillDeleteFlg() {
        return this.billDeleteFlg;
    }

    /**
     * <p>[概 要] ビル削除中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillDeleteFlg ビル削除中フラグ
     */
    public void setBillDeleteFlg(int newBillDeleteFlg) {
        this.billDeleteFlg = newBillDeleteFlg;
    }
    
    /**
     * <p>[概 要] 確認警報更新フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/09/21 v3_1-23 追加</p>
     * @return 確認警報更新フラグ
     */
    public int getConfirmUpdFlg() {
        return confirmUpdFlg;
    }

    /**
     * <p>[概 要] 確認警報更新フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/09/21 v3_1-23 追加</p>
     * @param newconfirmUpdFlg 確認警報更新フラグ
     */
    public void setConfirmUpdFlg(int newconfirmUpdFlg) {
        this.confirmUpdFlg = newconfirmUpdFlg;
    }
    
    /**
     * <p>[概 要] 対応分類付与警報数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/09/28 v3_1-23 追加</p>
     * @return 対応分類付与警報数
     */
    public int getTaiouKindCnt() {
        return this.taiouKindCnt;
    }

    /**
     * <p>[概 要] 対応分類付与警報数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/09/28 v3_1-23 追加</p>
     * @param newTaiouCnt 対応分類付与警報数
     */
    public void setTaiouKindCnt(int newTaiouCnt) {
        this.taiouKindCnt = newTaiouCnt;
    }

    /**
     * <p>[概 要] ビル特異情報有無フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/12/12 v3_2-365 追加</p>
     * @return ビル特異情報有無フラグ
     */
    public int getBilTokuInfoFlg() {
        return this.biltokuinfoFlg;
    }

    /**
     * <p>[概 要] ビル特異情報有無フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/12/12 v3_2-365 追加</p>
     * @param newBiltokuinfoFlg ビル特異情報有無フラグ
     */
    public void setBilTokuInfoFlg(int newBiltokuinfoFlg) {
        this.biltokuinfoFlg = newBiltokuinfoFlg;
    }

    /**
     * <p>[概 要] 未確認警報情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 未確認警報情報
     */
    public UnconfirmedArmInfo getUnconfirmedArmInfo() {
        return this.unconfirmedArmInfo;
    }

    /**
     * <p>[概 要] 発生中警報情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中警報情報
     */
    public UdgenAlarmInfo getUdgenAlarmInfo() {
        return this.udgenAlarmInfo;
    }

    /**
     * <p>[概 要] このビル情報に紐付く警報情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このビル情報に紐付く警報情報
     */
    public List getAlarmInfoList() {
        return this.alarmInfoList;
    }

    /**
     * <p>[概 要] このビル情報に紐付く設備運転状態情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このビル情報に紐付く設備運転状態情報
     */
    public List getEquipOpeStatInfoList() {
        return this.equipOpeStatInfoList;
    }

    /**
     * <p>[概 要] 発生警報IDをキーに警報情報リストから警報情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenId 発生警報ID
     * @return 警報情報オブジェクト、存在しなかった場合はnull
     */
    public AlarmInfo findAlarmInfoAt(long newGenId) {
        AlarmInfo alarmInfo = null;

        // 警報情報リストから発生警報IDで検索
        int alarmInfoListCount = alarmInfoList.size();
        for (int i = 0; i < alarmInfoListCount; i++) {
            if (newGenId == ((AlarmInfo) alarmInfoList.get(i)).getGenId()) {
                // 発生警報IDが等価の場合

                alarmInfo = (AlarmInfo) alarmInfoList.get(i);
                // 見つかるのは必ず1つだけなので、ループ終了
                break;
            }
        }
        return alarmInfo;
    }

    /**
     * <p>[概 要] 指定された抽出条件に一致する警報情報リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param finder 警報情報リストの抽出条件を記述したオブジェクト
     * @return 抽出条件に一致する警報情報リスト
     */
    public List findAlarmInfoList(IAlarmInfoFinder finder) {

        // 抽出条件に一致する警報情報リストの格納領域を生成
        List bufferAlarmInfoList = new ArrayList();

        int alarmInfoListCount = alarmInfoList.size();
        for (int i = 0; i < alarmInfoListCount; i++) {
            AlarmInfo alarmInfo = (AlarmInfo) alarmInfoList.get(i);
            if (finder.isTargetAlarmInfo(alarmInfo)) {
                bufferAlarmInfoList.add(alarmInfo);
            }
        }
        return bufferAlarmInfoList;
    }

    /**
     * <p>[概 要] 引数の警報情報オブジェクトをこのビルの警報情報リストから削除（物理、又は論理）します。</p>
     * <p>[詳 細] ビルのビル削除中フラグの状態で、警報情報の論理削除・物理削除の判断を行ないます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarmInfo 警報情報オブジェクト
     */
    public void removeJudgeAlarmInfoAt(AlarmInfo alarmInfo) {
        if (MHH.isDebug()) {
            MHH.debug("警報削除処理【警報削除中フラグ：" + this.getBillDeleteFlg() + "】");
        }
        if (this.getBillDeleteFlg() == BillDeleteFlgConstants.DELETE_NONE) {
            // ビル情報・ビル削除中フラグが"ビル削除中でない"の場合

            if (MHH.isDebug()) {
                MHH.debug("警報情報物理削除【発生警報ＩＤ：" + alarmInfo.getGenId() + "】");
            }
            // 警報情報から物理削除する
            this.removeAlarmInfoAt(alarmInfo);
        } else if (this.getBillDeleteFlg() == BillDeleteFlgConstants.DELETE_YES) {
            // ビル情報・ビル削除中フラグが"ビル削除中"の場合

            if (MHH.isDebug()) {
                MHH.debug("報情報論理削除【発生警報ＩＤ：" + alarmInfo.getGenId() + "】");
            }
            // 警報情報から論理削除する
            this.removeLogicAlarmInfoAt(alarmInfo);
        }
    }

    /**
     * <p>[概 要] 引数の警報情報オブジェクトをこのビルの警報情報リストから物理削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarmInfo 警報情報オブジェクト
     * @return リストが指定された要素を保持していた場合はtrue
     */
    public boolean removeAlarmInfoAt(AlarmInfo alarmInfo) {
        return alarmInfoList.remove(alarmInfo);
    }

    /**
     * <p>[概 要] 引数の警報情報オブジェクトをこのビルの警報情報リストから論理削除します。</p>
     * <p>[詳 細] 引数の警報の発生中画面表示フラグに"削除対象警報"を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarmInfo 警報情報オブジェクト
     */
    public void removeLogicAlarmInfoAt(AlarmInfo alarmInfo) {
        // 発生中画面表示フラグが"表示する"場合
        if (alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_YES) {
            // 発生中警報情報減算処理呼び出し
            udgenAlarmInfo.decrementThis(alarmInfo.getMbFlg(), alarmInfo.getKeihousbtCd());
        }
        // 発生中画面表示フラグに"削除対象警報"を設定
        alarmInfo.setUdgenScrDispFlg(UdgenScrDispFlgConstants.DELETE_ALARM);
        //CW22-0149SI 改修開始
        //発生中フラグに0(初期値)を設定する。
        alarmInfo.setUdgenAlarmFlg(UdgenAlarmFlgConstants.INIT_INFO);
        //CW22-0149SI 改修終了
    }

    /**
     * <p>[概 要] このビルの警報情報リストから全警報情報を論理削除します。</p>
     * <p>[詳 細] 全警報の発生中画面表示フラグに"削除対象警報"を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void removeLogicAlarmInfoList() {

        // リストの論理削除処理の為、要素の最大数から0になるまでループで処理
        for (int i = alarmInfoList.size() - 1; i >= 0; i--) {
            AlarmInfo alarmInfo = (AlarmInfo) alarmInfoList.get(i);
            this.removeLogicAlarmInfoAt(alarmInfo);
        }
    }

    /**
     * <p>[概 要] 引数の設備運転状態情報オブジェクトをこのビルの設備運転状態情報リストから削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param equipOpeStatInfo 設備運転状態情報オブジェクト
     * @return リストが指定された要素を保持していた場合はtrue
     */
    public boolean removeEquipOpeStatInfoAt(EquipOpeStatInfo equipOpeStatInfo) {
        return equipOpeStatInfoList.remove(equipOpeStatInfo);
    }

    /**
     * <p>[概 要] このビルの設備運転状態情報リストから全設備運転状態情報を削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void removeEquipOpeStatInfoList() {

        // リストの削除処理の為、要素の最大数から0になるまでループで処理
        for (int i = equipOpeStatInfoList.size() - 1; i >= 0; i--) {
            EquipOpeStatInfo equipOpeStatInfo = (EquipOpeStatInfo) equipOpeStatInfoList.get(i);
            this.removeEquipOpeStatInfoAt(equipOpeStatInfo);
        }
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        // ビルID
        sb.append("billId = ");
        sb.append(billId);
        // ブロック支店CD
        sb.append(", sitenCd = ");
        sb.append(sitenCd);
        // ブロック支店名称
        sb.append(", sitenNm = ");
        sb.append(sitenNm);
        // 県域支店CD
        sb.append(", eigyoCd = ");
        sb.append(eigyoCd);
        // 県域支店名称
        sb.append(", eigyoNm = ");
        sb.append(eigyoNm);
        // サービスセンタCD
        sb.append(", scCd = ");
        sb.append(scCd);
        // サービスセンタ名称
        sb.append(", scNm = ");
        sb.append(scNm);
        // ビルランクCD
        sb.append(", blrankCd = ");
        sb.append(blrankCd);
        // ビルランク記号
        sb.append(", billRk = ");
        sb.append(billRk);
        // ビル名称
        sb.append(", billNm = ");
        sb.append(billNm);
        // ビル読み仮名
        sb.append(", billKnm = ");
        sb.append(billKnm);
        // 監視資産管理会社CD
        sb.append(", kSisnkaiCd = ");
        sb.append(kSisnkaiCd);
        // 監視資産管理会社名称
        sb.append(", kSisnkaiNm = ");
        sb.append(kSisnkaiNm);
        // 入局状態
        sb.append(", enterStat = ");
        sb.append(enterStat);
        // 特定作業中フラグ
        sb.append(", tokuteiOnFlg = ");
        sb.append(tokuteiOnFlg);
        // エンジン有無
        sb.append(", engFlag = ");
        sb.append(engFlag);
        // 簡易RE有無
        sb.append(", bkupREFlag = ");
        sb.append(bkupREFlag);
        // 警報マスク設定フラグ
        sb.append(", keihoMskSetupFlg = ");
        sb.append(keihoMskSetupFlg);
        // ビル削除中フラグ
        sb.append(", billDeleteFlg = ");
        sb.append(billDeleteFlg);
        //v3_1-23 追加開始
        // 確認警報更新フラグ
        sb.append(", confirmUpdFlg = ");
        sb.append(confirmUpdFlg);
        // 対応分類付与警報数
        sb.append(", taiouKindCnt = ");
        sb.append(taiouKindCnt);
        //v3_1-23 追加終了
        //v3_2-365 追加開始
        // ビル特異情報有無フラグ
        sb.append(", biltokuinfoFlg = ");
        sb.append(biltokuinfoFlg);
        //v3_2-365 追加終了

        // v2_2-18 追加開始
        // 受電形態
        sb.append(", receivedType = ");
        sb.append(receivedType);
        // 受電形態名称
        sb.append(", receivedTypeNm = ");
        sb.append(receivedTypeNm);
        // 業拡装置有無フラグ
        sb.append(", gyokakuFlg = ");
        sb.append(gyokakuFlg);
        // v2_2-18 追加終了

        // CW22-0154SI追加開始
        // 監視対象ビルフラグ
        sb.append(", billMonitoringTargetFlg = ");
        sb.append(billMonitoringTargetFlg);
        // CW22-0154SI追加終了

        // 未確認警報情報
        sb.append(", unconfirmedArmInfo = {");
        sb.append(unconfirmedArmInfo);
        // 発生中警報情報
        sb.append("}, udgenAlarmInfo = {");
        sb.append(udgenAlarmInfo);
        // このビル情報に紐付く警報情報
        sb.append("}, alarmInfoList = {");
        for (int i = 0; i < alarmInfoList.size(); i++) {
            if (0 < i) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append("{");
            sb.append(alarmInfoList.get(i).toString());
            sb.append("}");
        }
        // このビル情報に紐付く設備運転状態情報
        sb.append("}, equipOpeStatInfoList = {");
        for (int i = 0; i < equipOpeStatInfoList.size(); i++) {
            if (0 < i) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append("{");
            sb.append(equipOpeStatInfoList.get(i).toString());
            sb.append("}");
        }
        // v2_2-18 追加開始
        // ビル停電管理情報
        sb.append("}, powerfailInfoList = {");
        for (int i = 0; i < powerfailInfoList.size(); i++) {
            if (0 < i) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append("{");
            sb.append(powerfailInfoList.get(i).toString());
            sb.append("}");
        }
        // v2_2-18 追加終了
        sb.append("}");

        return sb.toString();
    }

    /**
     * <p>[概 要] このビル情報に紐付くビル停電管理情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/17 v2_2-18 追加</p>
     * @return このビル情報に紐付くビル停電管理情報
     */
    public List getPowerfailInfoList() {
        return powerfailInfoList;
    }

    /**
     * <p>[概 要] 監視装置IDをキーにビル停電管理情報リストからビル停電情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/17 v2_2-18 追加</p>
     * @param newKansiId 監視装置ID
     * @return ビル停電管理情報オブジェクト、存在しなかった場合はnull
     */
    public PowerfailInfo findPowerfailInfoAt(String newKansiId) {
        PowerfailInfo powerfailInfo = null;

        // 警報情報リストから発生警報IDで検索
        int powerfailInfoListCount = powerfailInfoList.size();
        for (int i = 0; i < powerfailInfoListCount; i++) {
            if (newKansiId.equals(((PowerfailInfo) powerfailInfoList.get(i)).getKansiId())) {
                // 発生警報IDが等価の場合

                powerfailInfo = (PowerfailInfo) powerfailInfoList.get(i);
                // 見つかるのは必ず1つだけなので、ループ終了
                break;
            }
        }
        return powerfailInfo;
    }

    /**
     * <p>[概 要] 引数のビル停電管理情報オブジェクトをこのビルのビル停電管理情報リストから物理削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/17 v2_2-18 追加</p>
     * @param powerfailInfo ビル停電管理情報オブジェクト
     * @return リストが指定された要素を保持していた場合はtrue
     */
    public boolean removePowerfailInfoAt(PowerfailInfo powerfailInfo) {
        return powerfailInfoList.remove(powerfailInfo);
    }

    /**
     * <p>[概 要] 受電形態を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/17 v2_2-18 追加</p>
     * @return 受電形態
     */
    public int getReceivedType() {
        return receivedType;
    }

    /**
     * <p>[概 要] 受電形態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/17 v2_2-18 追加</p>
     * @param newReceivedType 受電形態
     */
    public void setReceivedType(int newReceivedType) {
        this.receivedType = newReceivedType;
    }

    /**
     * <p>[概 要] 受電形態名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/17 v2_2-18 追加</p>
     * @return 受電形態名称
     */
    public String getReceivedTypeNm() {
        return receivedTypeNm;
    }

    /**
     * <p>[概 要] 受電形態名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/17 v2_2-18 追加</p>
     * @param newReceivedTypeNm 受電形態名称
     */
    public void setReceivedTypeNm(String newReceivedTypeNm) {
        receivedTypeNm =  newReceivedTypeNm;
    }

    /**
     * <p>[概 要] 業拡装置有無フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/17 v2_2-18 追加</p>
     * @return 業拡装置有無フラグ
     */
    public int getGyokakuFlg() {
        return gyokakuFlg;
    }

    /**
     * <p>[概 要] 業拡装置有無フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/17 v2_2-18 追加</p>
     * @param newGyokakuFlg 業拡装置有無フラグ
     */
    public void setGyokakuFlg(int newGyokakuFlg) {
        this.gyokakuFlg = newGyokakuFlg;
    }

    /**
     * <p>[概 要] 監視対象ビルフラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/03/23 CW22-0154SI 追加</p>
     * @return 監視対象ビルフラグ
     */
    public int getBillMonitoringTargetFlg() {
        return billMonitoringTargetFlg;
    }

    /**
     * <p>[概 要] 監視対象ビルフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/03/23 CW22-0154SI 追加</p>
     * @param newbillMonitoringTargetFlg 監視対象ビルフラグ
     */
    public void setBillMonitoringTargetFlg(int newbillMonitoringTargetFlg) {
        this.billMonitoringTargetFlg = newbillMonitoringTargetFlg;
    }

    /**
     * <p>[概 要] 監視装置IDをキーにビル停電管理情報リストから</p>
     * <p>        未確認警報情報の警報情報リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/03/01 CW22-0126SI対応より追加</p>
     * @param newKansiId 監視装置ID
     * @return ビル停電管理情報オブジェクト、存在しなかった場合はnull
     */
    public List findUnConfirmedAlarmInfoListAt(String newKansiId) {
        List lstAlarmInfo = new ArrayList();
        int alarmInfoListCount = alarmInfoList.size();
        for (int i = 0; i < alarmInfoListCount; i++) {
            AlarmInfo alarmInfo = (AlarmInfo) alarmInfoList.get(i);
            // 監視装置ＩＤ＝引数.監視装置ＩＤ
            // 警報種別ＣＤ＝停電
            // （確認済みフラグ（発生）＝未確認
            // or 確認済みフラグ（復旧）＝未確認）
            if (alarmInfo.getSotiId().equals(newKansiId)
                    && alarmInfo.getKeihousbtCd() == KeihouSbtCdConstants.POWER_FAILURE
                    && (alarmInfo.getGenConfirmedFlg() == ConfirmedFlgConstants.UNCONFIRMED
                        || alarmInfo.getRestConfirmedFlg() == ConfirmedFlgConstants.UNCONFIRMED)
                    ) {
                lstAlarmInfo.add(alarmInfo);
            }
        }
        return lstAlarmInfo;
    }
}

/*
 * $Log: BillInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
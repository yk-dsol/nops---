package jp.co.ntt_f.ops.monitoring.common.message.group;

import java.sql.Timestamp;
// v3_1-43 追加行
import jp.co.ntt_f.ops.common.constants.MbFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 警報状態変化のグループを表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 通信SV、監視SV間で使用できません。
 *            個別の setter メソッドを定義しています。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/16 CWK2-0144PT2 対応。
 * <p>[履 歴] 2008/02/14 v3_2-365 変更。
 * <p>Copyright(c) 2005,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伴 宏瑛
 * @author 2006/08/16 広瀬 直之 CWK2-0144PT2 対応
 * @author 2008/02/14 阿部 雄太 v3_1-43 変更
 */
public final class AlarmStatChgGroup implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmStatChgGroup.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ブロック支店CDです。
     */
    private int sitenCd = NullValueConstants.INT_NULL;

    /**
     * 県域支店CDです。
     */
    private int eigyoCd = NullValueConstants.INT_NULL;

    /**
     * サービスセンタCDです。
     */
    private int scCd = NullValueConstants.INT_NULL;

    /**
     * ビルIDです。
     */
    private String billId;

    /**
     * 発生警報IDです。
     */
    private long genId = NullValueConstants.LONG_NULL;

    /**
     * 復旧警報IDです。
     */
    private long recvId = NullValueConstants.LONG_NULL;

    /**
     * 発生・復旧フラグです。
     */
    private int heHuFlg = NullValueConstants.INT_NULL;

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * 監視設備資産管理会社CDです。
     */
    private int sSisnkaiCd = NullValueConstants.INT_NULL;

    /**
     * RE試験中フラグです。
     */
    private int resikenFlg = NullValueConstants.INT_NULL;

    /**
     * 装置試験中フラグです。
     */
    private int sikenFlg = NullValueConstants.INT_NULL;

    /**
     * 新設中試験モードフラグです。
     */
    private int sinsetuFlg = NullValueConstants.INT_NULL;

    /**
     * 警報マスク中フラグです。
     */
    private int keihoMskcFlg = NullValueConstants.INT_NULL;

    /**
     * 警報マスク設定フラグです。
     */
    private int keihoMskSetupFlg = NullValueConstants.INT_NULL;

    /**
     * 停電マスク中フラグです。
     */
    private int tidenmskcFlg = NullValueConstants.INT_NULL;

    /**
     * 放電マスク中フラグです。
     */
    private int houdenFlg = NullValueConstants.INT_NULL;

    /**
     * 遠隔試験中フラグです。
     */
    private int ensikenFlg = NullValueConstants.INT_NULL;

    /**
     * M系異常中フラグです。
     */
    private int mTroublecFlg = NullValueConstants.INT_NULL;

    /**
     * 通信異常マスク中フラグです。
     */
    private int tushincFlg = NullValueConstants.INT_NULL;

    /**
     * 診断グループ識別です。
     */
    private String shindanG;

    /**
     * 抑止解除種別CDです。
     */
    private int yokukaiSbtCd = NullValueConstants.INT_NULL;

    /**
     * 確認決定日時です。
     */
    private Timestamp yokukaiMdt;

    /**
     * 警報識別CDです。
     */
    private int keihoSibtCd = NullValueConstants.INT_NULL;

    /**
     * 警報識別詳細CDです。
     */
    private int keihoSistCd = NullValueConstants.INT_NULL;

    /**
     * 警報種別CDです。
     */
    private int keihousbtCd = NullValueConstants.INT_NULL;

    /**
     * 警報内容CDです。
     */
    private int keihouCd = NullValueConstants.INT_NULL;

    /**
     * 地気端子種別CDです。
     */
    private int tikitansisbtCd = NullValueConstants.INT_NULL;

    // CWK2-0144PT2 追加開始
    /**
     * 診断情報採取状態フラグです。
     */
    private int shindanStateFlg = NullValueConstants.INT_NULL;
    // CWK2-0144PT2 追加終了

    // v3_1-43 追加開始
    /**
     * M系、簡易RE識別フラグです。
     */
    private int MbFlg = MbFlgConstants.M;
    // v3_1-43 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AlarmStatChgGroup() {
        super();
    }

    /**
     * <p>[概 要] ブロック支店CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店CD
     */
    public int getSitenCd() {
        return sitenCd;
    }

    /**
     * <p>[概 要] ブロック支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenCd ブロック支店CD
     */
    public void setSitenCd(int newSitenCd) {
        sitenCd = newSitenCd;
    }

    /**
     * <p>[概 要] 県域支店CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店CD
     */
    public int getEigyoCd() {
        return eigyoCd;
    }

    /**
     * <p>[概 要] 県域支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoCd 県域支店CD
     */
    public void setEigyoCd(int newEigyoCd) {
        eigyoCd = newEigyoCd;
    }

    /**
     * <p>[概 要] サービスセンタCDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタCD
     */
    public int getScCd() {
        return scCd;
    }

    /**
     * <p>[概 要] サービスセンタCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScCd サービスセンタCD
     */
    public void setScCd(int newScCd) {
        scCd = newScCd;
    }

    /**
     * <p>[概 要] ビルIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルID
     */
    public String getBillId() {
        return billId;
    }

    /**
     * <p>[概 要] ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルID
     */
    public void setBillId(String newBillId) {
        billId = newBillId;
    }

    /**
     * <p>[概 要] 発生警報IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生警報ID
     */
    public long getGenId() {
        return genId;
    }

    /**
     * <p>[概 要] 発生警報IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenId 発生警報ID
     */
    public void setGenId(long newGenId) {
        genId = newGenId;
    }

    /**
     * <p>[概 要] 復旧警報IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 復旧警報ID
     */
    public long getRecvId() {
        return recvId;
    }

    /**
     * <p>[概 要] 復旧警報IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRecvId 復旧警報ID
     */
    public void setRecvId(long newRecvId) {
        recvId = newRecvId;
    }

    /**
     * <p>[概 要] 発生・復旧フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生・復旧フラグ
     */
    public int getHeHuFlg() {
        return heHuFlg;
    }

    /**
     * <p>[概 要] 発生・復旧フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHeHuFlg 発生・復旧フラグ
     */
    public void setHeHuFlg(int newHeHuFlg) {
        heHuFlg = newHeHuFlg;
    }

    /**
     * <p>[概 要] 監視装置IDを取得します。</p>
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
     * <p>[概 要] 監視設備資産管理会社CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視設備資産管理会社CD
     */
    public int getSSisnkaiCd() {
        return sSisnkaiCd;
    }

    /**
     * <p>[概 要] 監視設備資産管理会社CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSSisnkaiCd 監視設備資産管理会社CD
     */
    public void setSSisnkaiCd(int newSSisnkaiCd) {
        sSisnkaiCd = newSSisnkaiCd;
    }

    /**
     * <p>[概 要] RE試験中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return RE試験中フラグ
     */
    public int getResikenFlg() {
        return resikenFlg;
    }

    /**
     * <p>[概 要] RE試験中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResikenFlg RE試験中フラグ
     */
    public void setResikenFlg(int newResikenFlg) {
        resikenFlg = newResikenFlg;
    }

    /**
     * <p>[概 要] 装置試験中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置試験中フラグ
     */
    public int getSikenFlg() {
        return sikenFlg;
    }

    /**
     * <p>[概 要] 装置試験中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSikenFlg 装置試験中フラグ
     */
    public void setSikenFlg(int newSikenFlg) {
        sikenFlg = newSikenFlg;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新設中試験モードフラグ
     */
    public int getSinsetuFlg() {
        return sinsetuFlg;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSinsetuFlg 新設中試験モードフラグ
     */
    public void setSinsetuFlg(int newSinsetuFlg) {
        sinsetuFlg = newSinsetuFlg;
    }

    /**
     * <p>[概 要] 警報マスク中フラグを取得します。</p>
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
     * <p>[概 要] 警報マスク設定フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報マスク設定フラグ
     */
    public int getKeihoMskSetupFlg() {
        return keihoMskSetupFlg;
    }

    /**
     * <p>[概 要] 警報マスク設定フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoMskSetupFlg 警報マスク設定フラグ
     */
    public void setKeihoMskSetupFlg(int newKeihoMskSetupFlg) {
        keihoMskSetupFlg = newKeihoMskSetupFlg;
    }

    /**
     * <p>[概 要] 停電マスク中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電マスク中フラグ
     */
    public int getTidenmskcFlg() {
        return tidenmskcFlg;
    }

    /**
     * <p>[概 要] 停電マスク中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTidenmskcFlg 停電マスク中フラグ
     */
    public void setTidenmskcFlg(int newTidenmskcFlg) {
        tidenmskcFlg = newTidenmskcFlg;
    }

    /**
     * <p>[概 要] 放電マスク中フラグを取得します。</p>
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
     * @param newHhoudenFlg 放電マスク中フラグ
     */
    public void setHoudenFlg(int newHhoudenFlg) {
        houdenFlg = newHhoudenFlg;
    }

    /**
     * <p>[概 要] 遠隔試験中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遠隔試験中フラグ
     */
    public int getEnsikenFlg() {
        return ensikenFlg;
    }

    /**
     * <p>[概 要] 遠隔試験中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEnsikenFlg 遠隔試験中フラグ
     */
    public void setEnsikenFlg(int newEnsikenFlg) {
        ensikenFlg = newEnsikenFlg;
    }

    /**
     * <p>[概 要] M系異常中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return M系異常中フラグ
     */
    public int getMTroublecFlg() {
        return mTroublecFlg;
    }

    /**
     * <p>[概 要] M系異常中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMTroublecFlg M系異常中フラグ
     */
    public void setMTroublecFlg(int newMTroublecFlg) {
        mTroublecFlg = newMTroublecFlg;
    }

    /**
     * <p>[概 要] 通信異常マスク中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通信異常マスク中フラグ
     */
    public int getTushincFlg() {
        return tushincFlg;
    }

    /**
     * <p>[概 要] 通信異常マスク中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTushincFlg 通信異常マスク中フラグ
     */
    public void setTushincFlg(int newTushincFlg) {
        tushincFlg = newTushincFlg;
    }

    /**
     * <p>[概 要] 診断グループ識別を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 診断グループ識別
     */
    public String getShindanG() {
        return shindanG;
    }

    /**
     * <p>[概 要] 診断グループ識別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newShindanG 診断グループ識別
     */
    public void setShindanG(String newShindanG) {
        shindanG = newShindanG;
    }

    /**
     * <p>[概 要] 抑止解除種別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 抑止解除種別CD
     */
    public int getYokukaiSbtCd() {
        return yokukaiSbtCd;
    }

    /**
     * <p>[概 要] 抑止解除種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYokukaiSbtCd 抑止解除種別CD
     */
    public void setYokukaiSbtCd(int newYokukaiSbtCd) {
        yokukaiSbtCd = newYokukaiSbtCd;
    }

    /**
     * <p>[概 要] 確認決定日時を取得します。</p>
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
     * <p>[概 要] 警報識別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報識別CD
     */
    public int getKeihoSibtCd() {
        return keihoSibtCd;
    }

    /**
     * <p>[概 要] 警報識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSibtCd 警報識別CD
     */
    public void setKeihoSibtCd(int newKeihoSibtCd) {
        keihoSibtCd = newKeihoSibtCd;
    }

    /**
     * <p>[概 要] 警報識別詳細CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報識別詳細CD
     */
    public int getKeihoSistCd() {
        return keihoSistCd;
    }

    /**
     * <p>[概 要] 警報識別詳細CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSistCd 警報識別詳細CD
     */
    public void setKeihoSistCd(int newKeihoSistCd) {
        keihoSistCd = newKeihoSistCd;
    }

    /**
     * <p>[概 要] 警報種別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別CD
     */
    public int getKeihousbtCd() {
        return keihousbtCd;
    }

    /**
     * <p>[概 要] 警報種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihousbtCd 警報種別CD
     */
    public void setKeihousbtCd(int newKeihousbtCd) {
        keihousbtCd = newKeihousbtCd;
    }

    /**
     * <p>[概 要] 警報内容CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容CD
     */
    public int getKeihouCd() {
        return keihouCd;
    }

    /**
     * <p>[概 要] 警報内容CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouCd 警報内容CD
     */
    public void setKeihouCd(int newKeihouCd) {
        keihouCd = newKeihouCd;
    }

    /**
     * <p>[概 要] 地気端子種別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 地気端子種別CD
     */
    public int getTikitansisbtCd() {
        return tikitansisbtCd;
    }

    /**
     * <p>[概 要] 地気端子種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTikitansisbtCd 地気端子種別CD
     */
    public void setTikitansisbtCd(int newTikitansisbtCd) {
        tikitansisbtCd = newTikitansisbtCd;
    }

    // CWK2-0144PT2 追加開始
    /**
     * <p>[概 要] 診断情報採取状態フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 診断情報採取状態フラグ
     */
    public int getShindanStateFlg() {
        return this.shindanStateFlg;
    }

    /**
     * <p>[概 要] 診断情報採取状態フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newShindanStateFlg 診断情報採取状態フラグ
     */
    public void setShindanStateFlg(int newShindanStateFlg) {
        this.shindanStateFlg = newShindanStateFlg;
    }
    // CWK2-0144PT2 追加終了

    /**
     * <p>[概 要] M系、簡易RE識別フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] v3_1-43追加</p>
     * @return M系、簡易RE識別フラグ
     */
    public int getMbFlg() {
        return MbFlg;
    }

    /**
     * <p>[概 要] M系、簡易RE識別フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] v3_1-43追加</p>
     * @param newMbFlg 警報内容CD
     */
    public void setMbFlg(int newMbFlg) {
        MbFlg = newMbFlg;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("{sitenCd = ");
        sb.append(sitenCd);
        sb.append(", eigyoCd = ");
        sb.append(eigyoCd);
        sb.append(", scCd = ");
        sb.append(scCd);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", genId = ");
        sb.append(genId);
        sb.append(", recvId = ");
        sb.append(recvId);
        sb.append(", heHuFlg = ");
        sb.append(heHuFlg);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", sSisnkaiCd = ");
        sb.append(sSisnkaiCd);
        sb.append(", resikenFlg = ");
        sb.append(resikenFlg);
        sb.append(", sikenFlg = ");
        sb.append(sikenFlg);
        sb.append(", sinsetuFlg = ");
        sb.append(sinsetuFlg);
        sb.append(", keihoMskcFlg = ");
        sb.append(keihoMskcFlg);
        sb.append(", keihoMskSetupFlg = ");
        sb.append(keihoMskSetupFlg);
        sb.append(", tidenmskcFlg = ");
        sb.append(tidenmskcFlg);
        sb.append(", houdenFlg = ");
        sb.append(houdenFlg);
        sb.append(", ensikenFlg = ");
        sb.append(ensikenFlg);
        sb.append(", mTroublecFlg = ");
        sb.append(mTroublecFlg);
        sb.append(", tushincFlg = ");
        sb.append(tushincFlg);
        sb.append(", shindanG = ");
        sb.append(shindanG);
        sb.append(", yokukaiSbtCd = ");
        sb.append(yokukaiSbtCd);
        sb.append(", yokukaiMdt = ");
        sb.append(yokukaiMdt);
        sb.append(", keihoSibtCd = ");
        sb.append(keihoSibtCd);
        sb.append(", keihoSistCd = ");
        sb.append(keihoSistCd);
        sb.append(", keihousbtCd = ");
        sb.append(keihousbtCd);
        sb.append(", keihouCd = ");
        sb.append(keihouCd);
        sb.append(", tikitansisbtCd = ");
        sb.append(tikitansisbtCd);
        // CWK2-0144PT2 追加開始
        sb.append(", shindanStateFlg = ");
        sb.append(shindanStateFlg);
        // CWK2-0144PT2 追加終了
        // v3_1-43 追加開始
        sb.append(", MbFlg = ");
        sb.append(MbFlg);
        // v3_1-43 追加終了
        sb.append("}");

        return sb.toString();
    }

}

/*
 * $Log: AlarmStatChgGroup.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

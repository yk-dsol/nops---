package jp.co.ntt_f.ops.common.bizcomponent.alarm;

import java.sql.Time;
import java.sql.Timestamp;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] システムアラーム管理機能ビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 邊 煕福
 */
public class SComSystemAlarmListBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComSystemAlarmListBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 対応基本IDです。
     */
    private String taiouId = null;

    /**
     * 警報種別CDです。
     */
    private String keihousbtCd = null;

    /**
     * ブロック支店CDです。
     */
    private String sitenCd = null;

    /**
     * 県域支店CDです。
     */
    private String eigyoCd = null;

    /**
     * サービスセンタCDです。
     */
    private String scCd = null;

    /**
     * ビルIDです。
     */
    private String billId = null;

    /**
     * 資産管理会社です。
     */
    private String sisnkaiCd = null;

    /**
     * 有効期間開始日時です。
     */
    private Time yukoFromMdt = null;

    /**
     * 有効期間終了日時です。
     */
    private Time yukoEndMdt = null;

    /**
     * アラーム名称です。
     */
    private String almNm = null;

    /**
     * アラーム起動設定フラグです。
     */
    private String almKidoFlg = null;

    /**
     * 対応分類CDです。
     */
    private String taioubunruiCd = null;

    /**
     * 進捗状況区分CD(起動)です。
     */
    private String sincyokuSCd = null;

    /**
     * 開始･完了フラグ(起動)です。
     */
    private String stEdSFlg = null;

    /**
     * 進捗状況区分CD(解除)です。
     */
    private String sincyokuECd = null;

    /**
     * 開始･完了フラグ(解除)です。
     */
    private String stEdEFlg = null;

    /**
     * 通知間隔です。
     */
    private String tuchiIntval = null;

    /**
     * 通知時間です。
     */
    private Time tuchiMtm = null;

    /**
     * 繰返し有効フラグです。
     */
    private String orikaeFlg = null;

    /**
     * 通知端末です。
     */
    private String termTuchi = null;

    /**
     * 通知内容です。
     */
    private String tuchiNm = null;

    /**
     * アラーム種別です。
     */
    private String almSbt = null;

    /**
     * 監視装置ＩＤです。
     */
    private String sotiId = null;

    /**
     * システムアラーム設定IDです。
     */
    private String sysAlmRid = null;

    /**
     * 装置群CDです。
     */
    private String sotignCd = null;

    /**
     * 装置種別群CDです。
     */
    private String sotisbtCd = null;

    /**
     * 警報内容CDです。
     */
    private String keihouCd = null;

    /**
     * 警報識別CDです。
     */
    private String keihoSibtCd = null;

    /**
     * 警報識別詳細CDです。
     */
    private String keihoSistCd = null;

    /**
     * 無効化フラグです。
     */
    private String mukoFlg = null;

    /**
     * 計測内容ＣＤです。
     */
    private String keisokuCd = null;

    /**
     * 発生日時です。
     */
    private Timestamp hatuDt = null;

    /**
     * <p>[概 要] 対応基本IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応基本ID
     */
    public String getTaiouId() {
        return taiouId;
    }

    /**
     * <p>[概 要] 対応基本IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouId 対応基本ID
     */
    public void setTaiouId(String newTaiouId) {
        taiouId = newTaiouId;
    }

    /**
     * <p>[概 要] 警報種別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別CD
     */
    public String getKeihousbtCd() {
        return keihousbtCd;
    }

    /**
     * <p>[概 要] 警報種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihousbtCd 警報種別CD
     */
    public void setKeihousbtCd(String newKeihousbtCd) {
        keihousbtCd = newKeihousbtCd;
    }

    /**
     * <p>[概 要] ブロック支店CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店CD
     */
    public String getSitenCd() {
        return sitenCd;
    }

    /**
     * <p>[概 要] ブロック支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenCd ブロック支店CD
     */
    public void setSitenCd(String newSitenCd) {
        sitenCd = newSitenCd;
    }

    /**
     * <p>[概 要] 県域支店CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店CD
     */
    public String getEigyoCd() {
        return eigyoCd;
    }

    /**
     * <p>[概 要] 県域支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoCd 県域支店CD
     */
    public void setEigyoCd(String newEigyoCd) {
        eigyoCd = newEigyoCd;
    }

    /**
     * <p>[概 要] サービスセンタCDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタCD
     */
    public String getScCd() {
        return scCd;
    }

    /**
     * <p>[概 要] サービスセンタCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScCd サービスセンタCD
     */
    public void setScCd(String newScCd) {
        scCd = newScCd;
    }

    /**
     * <p>[概 要] ビルIDを返します。</p>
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
     * <p>[概 要] 資産管理会社を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社
     */
    public String getSisnkaiCd() {
        return sisnkaiCd;
    }

    /**
     * <p>[概 要] 資産管理会社を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiCd 資産管理会社
     */
    public void setSisnkaiCd(String newSisnkaiCd) {
        sisnkaiCd = newSisnkaiCd;
    }

    /**
     * <p>[概 要] 有効期間開始日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 有効期間開始日時
     */
    public Time getYukoFromMdt() {
        return yukoFromMdt;
    }

    /**
     * <p>[概 要] 有効期間開始日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYukoFromMdt 有効期間開始日時
     */
    public void setYukoFromMdt(Time newYukoFromMdt) {
        yukoFromMdt = newYukoFromMdt;
    }

    /**
     * <p>[概 要] 有効期間終了日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 有効期間終了日時
     */
    public Time getYukoEndMdt() {
        return yukoEndMdt;
    }

    /**
     * <p>[概 要] 有効期間終了日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYukoEndMdt 有効期間終了日時
     */
    public void setYukoEndMdt(Time newYukoEndMdt) {
        yukoEndMdt = newYukoEndMdt;
    }

    /**
     * <p>[概 要] アラーム名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラーム名称
     */
    public String getAlmNm() {
        return almNm;
    }

    /**
     * <p>[概 要] アラーム名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlmNm アラーム名称
     */
    public void setAlmNm(String newAlmNm) {
        almNm = newAlmNm;
    }

    /**
     * <p>[概 要] アラーム起動設定フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラーム起動設定フラグ
     */
    public String getAlmKidoFlg() {
        return almKidoFlg;
    }

    /**
     * <p>[概 要] アラーム起動設定フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlmKidoFlg アラーム起動設定フラグ
     */
    public void setAlmKidoFlg(String newAlmKidoFlg) {
        almKidoFlg = newAlmKidoFlg;
    }

    /**
     * <p>[概 要] 対応分類CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類CD
     */
    public String getTaioubunruiCd() {
        return taioubunruiCd;
    }

    /**
     * <p>[概 要] 対応分類CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiCd 対応分類CD
     */
    public void setTaioubunruiCd(String newTaioubunruiCd) {
        taioubunruiCd = newTaioubunruiCd;
    }

    /**
     * <p>[概 要] 進捗状況区分CD(起動)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 進捗状況区分CD(起動)
     */
    public String getSincyokuSCd() {
        return sincyokuSCd;
    }

    /**
     * <p>[概 要] 進捗状況区分CD(起動)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSincyokuSCd 進捗状況区分CD(起動)
     */
    public void setSincyokuSCd(String newSincyokuSCd) {
        sincyokuSCd = newSincyokuSCd;
    }

    /**
     * <p>[概 要] 開始･完了フラグ(起動)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 開始･完了フラグ(起動)
     */
    public String getStEdSFlg() {
        return stEdSFlg;
    }

    /**
     * <p>[概 要] 開始･完了フラグ(起動)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newStEdSFlg 開始･完了フラグ(起動)
     */
    public void setStEdSFlg(String newStEdSFlg) {
        stEdSFlg = newStEdSFlg;
    }

    /**
     * <p>[概 要] 進捗状況区分CD(解除)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 進捗状況区分CD(解除)
     */
    public String getSincyokuECd() {
        return sincyokuECd;
    }

    /**
     * <p>[概 要] 進捗状況区分CD(解除)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSincyokuECd 進捗状況区分CD(解除)
     */
    public void setSincyokuECd(String newSincyokuECd) {
        sincyokuECd = newSincyokuECd;
    }

    /**
     * <p>[概 要] 開始･完了フラグ(解除)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 開始･完了フラグ(解除)
     */
    public String getStEdEFlg() {
        return stEdEFlg;
    }

    /**
     * <p>[概 要] 開始･完了フラグ(解除)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newStEdEFlg 開始･完了フラグ(解除)
     */
    public void setStEdEFlg(String newStEdEFlg) {
        stEdEFlg = newStEdEFlg;
    }

    /**
     * <p>[概 要] 通知間隔を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知間隔
     */
    public String getTuchiIntval() {
        return tuchiIntval;
    }

    /**
     * <p>[概 要] 通知間隔を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTuchiIntval 通知間隔
     */
    public void setTuchiIntval(String newTuchiIntval) {
        tuchiIntval = newTuchiIntval;
    }

    /**
     * <p>[概 要] 通知時間を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知時間
     */
    public Time getTuchiMtm() {
        return tuchiMtm;
    }

    /**
     * <p>[概 要] 通知時間を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTuchiMtm 通知時間
     */
    public void setTuchiMtm(Time newTuchiMtm) {
        tuchiMtm = newTuchiMtm;
    }

    /**
     * <p>[概 要] 繰返し有効フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 繰返し有効フラグ
     */
    public String getOrikaeFlg() {
        return orikaeFlg;
    }

    /**
     * <p>[概 要] 繰返し有効フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOrikaeFlg 繰返し有効フラグ
     */
    public void setOrikaeFlg(String newOrikaeFlg) {
        orikaeFlg = newOrikaeFlg;
    }

    /**
     * <p>[概 要] 通知端末を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知端末
     */
    public String getTermTuchi() {
        return termTuchi;
    }

    /**
     * <p>[概 要] 通知端末を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermTuchi 通知端末
     */
    public void setTermTuchi(String newTermTuchi) {
        termTuchi = newTermTuchi;
    }

    /**
     * <p>[概 要] 通知内容を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知内容
     */
    public String getTuchiNm() {
        return tuchiNm;
    }

    /**
     * <p>[概 要] 通知内容を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTuchiNm 通知内容
     */
    public void setTuchiNm(String newTuchiNm) {
        tuchiNm = newTuchiNm;
    }

    /**
     * <p>[概 要] アラーム種別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラーム種別
     */
    public String getAlmSbt() {
        return almSbt;
    }

    /**
     * <p>[概 要] アラーム種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlmSbt アラーム種別
     */
    public void setAlmSbt(String newAlmSbt) {
        almSbt = newAlmSbt;
    }

    /**
     * <p>[概 要] 監視装置ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ＩＤ
     */
    public String getSotiId() {
        return sotiId;
    }

    /**
     * <p>[概 要] 監視装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ＩＤ
     */
    public void setSotiId(String newSotiId) {
        sotiId = newSotiId;
    }

    /**
     * <p>[概 要] システムアラーム設定IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSysAlmRid システムアラーム設定ID
     */
    public void setSysAlmRid(String newSysAlmRid) {
        sysAlmRid = newSysAlmRid;
    }

    /**
     * <p>[概 要] 装置群CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置群CD
     */
    public String getSotignCd() {
        return sotignCd;
    }

    /**
     * <p>[概 要] 装置群CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotignCd 装置群CD
     */
    public void setSotignCd(String newSotignCd) {
        sotignCd = newSotignCd;
    }

    /**
     * <p>[概 要] 装置種別群CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置種別群CD
     */
    public String getSotisbtCd() {
        return sotisbtCd;
    }

    /**
     * <p>[概 要] 装置種別群CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotisbtCd 装置種別群CD
     */
    public void setSotisbtCd(String newSotisbtCd) {
        sotisbtCd = newSotisbtCd;
    }

    /**
     * <p>[概 要] 警報内容CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容CD
     */
    public String getKeihouCd() {
        return keihouCd;
    }

    /**
     * <p>[概 要] 警報内容CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouCd 警報内容CD
     */
    public void setKeihouCd(String newKeihouCd) {
        keihouCd = newKeihouCd;
    }

    /**
     * <p>[概 要] 警報識別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報識別CD
     */
    public String getKeihoSibtCd() {
        return keihoSibtCd;
    }

    /**
     * <p>[概 要] 警報識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSibtCd 警報識別CD
     */
    public void setKeihoSibtCd(String newKeihoSibtCd) {
        keihoSibtCd = newKeihoSibtCd;
    }

    /**
     * <p>[概 要] 警報識別詳細CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報識別詳細CD
     */
    public String getKeihoSistCd() {
        return keihoSistCd;
    }

    /**
     * <p>[概 要] 警報識別詳細CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSistCd 警報識別詳細CD
     */
    public void setKeihoSistCd(String newKeihoSistCd) {
        keihoSistCd = newKeihoSistCd;
    }

    /**
     * <p>[概 要] 無効化フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 無効化フラグ
     */
    public String getMukoFlg() {
        return mukoFlg;
    }

    /**
     * <p>[概 要] 無効化フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMukoFlg 無効化フラグ
     */
    public void setMukoFlg(String newMukoFlg) {
        mukoFlg = newMukoFlg;
    }

    /**
     * <p>[概 要] 計測内容ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return keisokuCd 計測内容ＣＤ
     */
    public String getKeisokuCd() {
        return keisokuCd;
    }

    /**
     * <p>[概 要] 計測内容ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuCd 計測内容ＣＤ
     */
    public void setKeisokuCd(String newKeisokuCd) {
        keisokuCd = newKeisokuCd;
    }

    /**
     * <p>[概 要] システムアラーム設定IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return システムアラーム設定ID
     */
    public String getSysAlmRid() {
        return sysAlmRid;
    }

    /**
     * <p>[概 要] 発生日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生日時
     */
    public Timestamp getHatuDt() {
        return hatuDt;
    }
    /**
     * <p>[概 要] 発生日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHatuDt 発生日時
     */
    public void setHatuDt(Timestamp newHatuDt) {
        hatuDt = newHatuDt;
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
        sb.append(", taiouId = ");
        sb.append(taiouId);
        sb.append(", keihousbtCd = ");
        sb.append(keihousbtCd);
        sb.append(", sitenCd = ");
        sb.append(sitenCd);
        sb.append(", eigyoCd = ");
        sb.append(eigyoCd);
        sb.append(", scCd = ");
        sb.append(scCd);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", sisnkaiCd = ");
        sb.append(sisnkaiCd);
        sb.append(", yukoFromMdt = ");
        sb.append(yukoFromMdt);
        sb.append(", yukoEndMdt = ");
        sb.append(yukoEndMdt);
        sb.append(", almNm = ");
        sb.append(almNm);
        sb.append(", almKidoFlg = ");
        sb.append(almKidoFlg);
        sb.append(", taioubunruiCd = ");
        sb.append(taioubunruiCd);
        sb.append(", sincyokuSCd = ");
        sb.append(sincyokuSCd);
        sb.append(", stEdSFlg = ");
        sb.append(stEdSFlg);
        sb.append(", sincyokuECd = ");
        sb.append(sincyokuECd);
        sb.append(", stEdEFlg = ");
        sb.append(stEdEFlg);
        sb.append(", tuchiIntval = ");
        sb.append(tuchiIntval);
        sb.append(", tuchiMtm = ");
        sb.append(tuchiMtm);
        sb.append(", orikaeFlg = ");
        sb.append(orikaeFlg);
        sb.append(", termTuchi = ");
        sb.append(termTuchi);
        sb.append(", tuchiNm = ");
        sb.append(tuchiNm);
        sb.append(", almSbt = ");
        sb.append(almSbt);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", sysAlmRid = ");
        sb.append(sysAlmRid);
        sb.append(", sotignCd = ");
        sb.append(sotignCd);
        sb.append(", sotisbtCd = ");
        sb.append(sotisbtCd);
        sb.append(", sisnkaiCd = ");
        sb.append(sisnkaiCd);
        sb.append(", keihouCd = ");
        sb.append(keihouCd);
        sb.append(", keihousbtCd = ");
        sb.append(keihousbtCd);
        sb.append(", keihoSibtCd = ");
        sb.append(keihoSibtCd);
        sb.append(", keihoSistCd = ");
        sb.append(keihoSistCd);
        sb.append(", mukoFlg = ");
        sb.append(mukoFlg);
        sb.append(", yukoFromMdt = ");
        sb.append(yukoFromMdt);
        sb.append(", yukoEndMdt = ");
        sb.append(yukoEndMdt);
        sb.append(", hatuDt = ");
        sb.append(hatuDt);

        return sb.toString();

    }

}

/*
 * $Log: SComSystemAlarmListBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

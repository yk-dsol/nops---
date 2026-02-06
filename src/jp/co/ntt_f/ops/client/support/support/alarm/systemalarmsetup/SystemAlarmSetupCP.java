package jp.co.ntt_f.ops.client.support.support.alarm.systemalarmsetup;

import java.sql.Timestamp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] システムアラーム設定画面の画面間パラメータです。</p>
 * <p>[詳 細] 画面間の遷移パラメータ受け渡しを実装する場合に使用します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 俊輝
 */
public class SystemAlarmSetupCP {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SystemAlarmSetupCP.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 東西OPC判別フラグです。
     */
    private int weOpcFlg = NullValueConstants.INT_NULL;

    /**
     * システムアラーム設定IDです。
     */
    private long sysAlmRid = NullValueConstants.LONG_NULL;

    /**
     * アラーム名称です。
     */
    private String almNm;

    /**
     * アラーム起動設定フラグです。
     */
    private int almKidoFlg = NullValueConstants.INT_NULL;

    /**
     * 進捗状況区分CD(起動)です。
     */
    private int sincyokuSCd = NullValueConstants.INT_NULL;

    /**
     * 開始･完了フラグ(起動)です。
     */
    private int stEdSFlg = NullValueConstants.INT_NULL;

    /**
     * 進捗状況区分CD(解除)です。
     */
    private int sincyokuECd = NullValueConstants.INT_NULL;

    /**
     * 開始･完了フラグ(解除)です。
     */
    private int stEdEFlg = NullValueConstants.INT_NULL;

    /**
     * 通知間隔です。
     */
    private String tuchiIntval;

    /**
     * 繰り返し有効フラグです。
     */
    private int orikaeFlg = NullValueConstants.INT_NULL;

    /**
     * 通知端末種別CDです。
     */
    private int termTuchi = NullValueConstants.INT_NULL;

    /**
     * 通知内容です。
     */
    private String tuchiNm;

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
     * 設置フロアCDです。
     */
    private int floorCd = NullValueConstants.INT_NULL;

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * 装置群CDです。
     */
    private int sotignCd = NullValueConstants.INT_NULL;

    /**
     * 装置種別群CDです。
     */
    private int sotisbtCd = NullValueConstants.INT_NULL;

    /**
     * 資産管理会社CDです。
     */
    private int sisnkaiCd = NullValueConstants.INT_NULL;

    /**
     * 警報内容CDです。
     */
    private int keihouCd = NullValueConstants.INT_NULL;

    /**
     * 警報種別CDです。
     */
    private int keihousbtCd = NullValueConstants.INT_NULL;

    /**
     * 警報識別CDです。
     */
    private int keihoSibtCd = NullValueConstants.INT_NULL;

    /**
     * 警報識別詳細CDです。
     */
    private int keihoSistCd = NullValueConstants.INT_NULL;

    /**
     * 無効化フラグです。
     */
    private int mukoFlg = NullValueConstants.INT_NULL;

    /**
     * 有効期間開始日時です。
     */
    private Timestamp yukoFromMdt;

    /**
     * 有効期間終了日時です。
     */
    private Timestamp yukoEndMdt;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SystemAlarmSetupCP() {
        super();
    }

    /**
     * <p>[概 要] 東西OPC判別フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西OPC判別フラグ
     */
    public int getWeOpcFlg() {
        return weOpcFlg;
    }

    /**
     * <p>[概 要] 東西OPC判別フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newWeOpcFlg 東西OPC判別フラグ
     */
    public void setWeOpcFlg(int newWeOpcFlg) {
        weOpcFlg = newWeOpcFlg;
    }

    /**
     * <p>[概 要] システムアラーム設定IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return システムアラーム設定ID
     */
    public long getSysAlmRid() {
        return sysAlmRid;
    }

    /**
     * <p>[概 要] システムアラーム設定IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSysAlmRid システムアラーム設定ID
     */
    public void setSysAlmRid(long newSysAlmRid) {
        sysAlmRid = newSysAlmRid;
    }

    /**
     * <p>[概 要] アラーム名称を取得します。</p>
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
     * <p>[概 要] アラーム起動設定フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラーム起動設定フラグ
     */
    public int getAlmKidoFlg() {
        return almKidoFlg;
    }

    /**
     * <p>[概 要] アラーム起動設定フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlmKidoFlg アラーム起動設定フラグ
     */
    public void setAlmKidoFlg(int newAlmKidoFlg) {
        almKidoFlg = newAlmKidoFlg;
    }

    /**
     * <p>[概 要] 進捗状況区分CD(起動)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 進捗状況区分CD(起動)
     */
    public int getSincyokuSCd() {
        return sincyokuSCd;
    }

    /**
     * <p>[概 要] 進捗状況区分CD(起動)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSincyokuSCd 進捗状況区分CD(起動)
     */
    public void setSincyokuSCd(int newSincyokuSCd) {
        sincyokuSCd = newSincyokuSCd;
    }

    /**
     * <p>[概 要] 開始･完了フラグ(起動)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 開始･完了フラグ(起動)
     */
    public int getStEdSFlg() {
        return stEdSFlg;
    }

    /**
     * <p>[概 要] 開始･完了フラグ(起動)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newStEdSFlg 開始･完了フラグ(起動)
     */
    public void setStEdSFlg(int newStEdSFlg) {
        stEdSFlg = newStEdSFlg;
    }

    /**
     * <p>[概 要] 進捗状況区分CD(解除)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 進捗状況区分CD(解除)
     */
    public int getSincyokuECd() {
        return sincyokuECd;
    }

    /**
     * <p>[概 要] 進捗状況区分CD(解除)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSincyokuECd 進捗状況区分CD(解除)
     */
    public void setSincyokuECd(int newSincyokuECd) {
        sincyokuECd = newSincyokuECd;
    }

    /**
     * <p>[概 要] 開始･完了フラグ(解除)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 開始･完了フラグ(解除)
     */
    public int getStEdEFlg() {
        return stEdEFlg;
    }

    /**
     * <p>[概 要] 開始･完了フラグ(解除)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newStEdEFlg 開始･完了フラグ(解除)
     */
    public void setStEdEFlg(int newStEdEFlg) {
        stEdEFlg = newStEdEFlg;
    }

    /**
     * <p>[概 要] 通知間隔を取得します。</p>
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
     * <p>[概 要] 繰り返し有効フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 繰り返し有効フラグ
     */
    public int getOrikaeFlg() {
        return orikaeFlg;
    }

    /**
     * <p>[概 要] 繰り返し有効フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOrikaeFlg 繰り返し有効フラグ
     */
    public void setOrikaeFlg(int newOrikaeFlg) {
        orikaeFlg = newOrikaeFlg;
    }

    /**
     * <p>[概 要] 通知端末種別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知端末種別CD
     */
    public int getTermTuchi() {
        return termTuchi;
    }

    /**
     * <p>[概 要] 通知端末種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermTuchi 通知端末種別CD
     */
    public void setTermTuchi(int newTermTuchi) {
        termTuchi = newTermTuchi;
    }

    /**
     * <p>[概 要] 通知内容を取得します。</p>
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
     * <p>[概 要] 設置フロアCDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロアCD
     */
    public int getFloorCd() {
        return floorCd;
    }

    /**
     * <p>[概 要] 設置フロアCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorCd 設置フロアCD
     */
    public void setFloorCd(int newFloorCd) {
        floorCd = newFloorCd;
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
     * <p>[概 要] 装置群CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置群CD
     */
    public int getSotignCd() {
        return sotignCd;
    }

    /**
     * <p>[概 要] 装置群CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotignCd 装置群CD
     */
    public void setSotignCd(int newSotignCd) {
        sotignCd = newSotignCd;
    }

    /**
     * <p>[概 要] 装置種別群CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置種別群CD
     */
    public int getSotisbtCd() {
        return sotisbtCd;
    }

    /**
     * <p>[概 要] 装置種別群CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotisbtCd 装置種別群CD
     */
    public void setSotisbtCd(int newSotisbtCd) {
        sotisbtCd = newSotisbtCd;
    }

    /**
     * <p>[概 要] 資産管理会社CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社CD
     */
    public int getSisnkaiCd() {
        return sisnkaiCd;
    }

    /**
     * <p>[概 要] 資産管理会社CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiCd 資産管理会社CD
     */
    public void setSisnkaiCd(int newSisnkaiCd) {
        sisnkaiCd = newSisnkaiCd;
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
     * <p>[概 要] 無効化フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 無効化フラグ
     */
    public int getMukoFlg() {
        return mukoFlg;
    }

    /**
     * <p>[概 要] 無効化フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMukoFlg 無効化フラグ
     */
    public void setMukoFlg(int newMukoFlg) {
        mukoFlg = newMukoFlg;
    }

    /**
     * <p>[概 要] 有効期間開始日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 有効期間開始日時
     */
    public Timestamp getYukoFromMdt() {
        return yukoFromMdt;
    }

    /**
     * <p>[概 要] 有効期間開始日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYukoFromMdt 有効期間開始日時
     */
    public void setYukoFromMdt(Timestamp newYukoFromMdt) {
        yukoFromMdt = newYukoFromMdt;
    }

    /**
     * <p>[概 要] 有効期間終了日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 有効期間終了日時
     */
    public Timestamp getYukoEndMdt() {
        return yukoEndMdt;
    }

    /**
     * <p>[概 要] 有効期間終了日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYukoEndMdt 有効期間終了日時
     */
    public void setYukoEndMdt(Timestamp newYukoEndMdt) {
        yukoEndMdt = newYukoEndMdt;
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
        sb.append(", sysAlmRid = ");
        sb.append(sysAlmRid);
        sb.append(", almNm = ");
        sb.append(almNm);
        sb.append(", almKidoFlg = ");
        sb.append(almKidoFlg);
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
        sb.append(", orikaeFlg = ");
        sb.append(orikaeFlg);
        sb.append(", termTuchi = ");
        sb.append(termTuchi);
        sb.append(", tuchiNm = ");
        sb.append(tuchiNm);
        sb.append(", sitenCd = ");
        sb.append(sitenCd);
        sb.append(", eigyoCd = ");
        sb.append(eigyoCd);
        sb.append(", scCd = ");
        sb.append(scCd);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", sotiId = ");
        sb.append(sotiId);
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

        return sb.toString();
    }
}

/*
 * $Log: SystemAlarmSetupCP.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

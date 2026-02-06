package jp.co.ntt_f.ops.message.cs.support.supportbasic.common;

import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.support.common.SComSupportStatusChgAndDelBO;

/**
 * <p>[概 要] 対応情報検索・一覧用レスポンスBOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/5/15  CWK2-0105 SP, CWK2-0107 SP, CWK2-0108 SP 対応。
 *            2007/03/21 CW22-0211SI</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 俊輝
 * @author 2006/5/15 山中 泉 CWK2-0105 SP, CWK2-0107 SP, CWK2-0108 SP 対応
 * @author 2007/03/21 松島 寿 CW22-0211SI 対応
 */
public class SupportInfoResBO extends SComSupportStatusChgAndDelBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportInfoResBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * APエラー：対応基本情報がありません。
     */
    public static final String RESULT_NO_TAIOU_DATA = "AE01";

    /**
     * APエラー：タイマー情報がありません。
     */
    public static final String RESULT_NO_TIMER_DATA = "AE02";

    /**
     * 個別監視フラグです。
     */
    private int kansiFlg = NullValueConstants.INT_NULL;

    /**
     * コンボボックスデータです。
     */
    private SupportInfoListComboBO comboData = null;

    /**
     * 検索結果閾値です。
     */
    private int maxSelCount = NullValueConstants.INT_NULL;

    /**
     * タイマー値です。
     */
    private long timerVal = NullValueConstants.LONG_NULL;

    /**
     * 更新／削除件数です。
     */
    private int updelCount = NullValueConstants.INT_NULL;

    /**
     * 対応基本検索結果データです。
     */
    private List basicResultList = null;

    /**
     * 故障カード（マップ）です。
     */
    private Map kosyoMap;

    /**
     * メーカ公開（マップ）です。
     */
    private Map makerKoukaiMap;

    /**
     * 対応履歴（マップ）です。
     */
    private Map taiouRirekiMap;

    /**
     * 計測値（マップ）です。
     */
    private Map keisokuMap;

    /**
     * 運転情報（マップ）です。
     */
    private Map runStatusMap;

    // CWK2-0105 SP, CWK2-0107 SP, CWK2-0108 SP 追加開始
    /**
     * 画面表示制限件数です。
     */
    private int limitCount = NullValueConstants.INT_NULL;

    /**
     * 情報一覧の件数です。
     */
    private int infoListCount = NullValueConstants.INT_NULL;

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
    // CWK2-0105 SP, CWK2-0107 SP, CWK2-0108 SP 追加終了

    // CW22-0211SI 追加開始
    /**
     * ダイアログメッセージ種別です。
     */
    private int dialogMessageKind = NullValueConstants.INT_NULL;
    // CW22-0211SI 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SupportInfoResBO() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage コピー元のメッセージ
     */
    public SupportInfoResBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] 個別監視フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 個別監視フラグ
     */
    public int getKansiFlg() {
        return kansiFlg;
    }

    /**
     * <p>[概 要] 個別監視フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKansiFlg 個別監視フラグ
     */
    public void setKansiFlg(int newKansiFlg) {
        kansiFlg = newKansiFlg;
    }

    /**
     * <p>[概 要] コンボボックスデータを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return コンボボックスデータ
     */
    public SupportInfoListComboBO getComboData() {
        return comboData;
    }

    /**
     * <p>[概 要] コンボボックスデータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newComboData コンボボックスデータ
     */
    public void setComboData(SupportInfoListComboBO newComboData) {
        comboData = newComboData;
    }

    /**
     * <p>[概 要] 検索件数閾値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 検索件数閾値
     */
    public int getMaxSelCount() {
        return maxSelCount;
    }

    /**
     * <p>[概 要] 検索件数閾値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMaxSelCount 検索件数閾値
     */
    public void setMaxSelCount(int newMaxSelCount) {
        maxSelCount = newMaxSelCount;
    }

    /**
     * <p>[概 要] タイマー値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return タイマー値
     */
    public long getTimerVal() {
        return timerVal;
    }

    /**
     * <p>[概 要] タイマー値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTimerVal タイマー値
     */
    public void setTimerVal(long newTimerVal) {
        timerVal = newTimerVal;
    }

    /**
     * <p>[概 要] 更新／削除件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return updelCount を戻します。
     */
    public int getUpdelCount() {
        return updelCount;
    }

    /**
     * <p>[概 要] 更新／削除件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUpdelCount updelCount を設定。
     */
    public void setUpdelCount(int newUpdelCount) {
        updelCount = newUpdelCount;
    }

    /**
     * <p>[概 要] 対応基本検索結果BOを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応基本検索結果BO
     */
    public List getBasicResultList() {
        return basicResultList;
    }

    /**
     * <p>[概 要] 対応基本検索結果BOを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBasicResultList 対応基本検索結果BO
     */
    public void setBasicResultList(List newBasicResultList) {
        basicResultList = newBasicResultList;
    }

    /**
     * <p>[概 要] 故障カード（マップ）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 故障カード（マップ）
     */
    public Map getKosyoMap() {
        return kosyoMap;
    }

    /**
     * <p>[概 要] 故障カード（マップ）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKosyoMap 故障カード（マップ）
     */
    public void setKosyoMap(Map newKosyoMap) {
        kosyoMap = newKosyoMap;
    }

    /**
     * <p>[概 要] メーカ公開（マップ）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メーカ公開（マップ）
     */
    public Map getMakerKoukaiMap() {
        return makerKoukaiMap;
    }

    /**
     * <p>[概 要] メーカ公開（マップ）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMakerKoukaiMap メーカ公開（マップ）
     */
    public void setMakerKoukaiMap(Map newMakerKoukaiMap) {
        makerKoukaiMap = newMakerKoukaiMap;
    }

    /**
     * <p>[概 要] 対応履歴（マップ）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応履歴（マップ）
     */
    public Map getTaiouRirekiMap() {
        return taiouRirekiMap;
    }

    /**
     * <p>[概 要] 対応履歴（マップ）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouRirekiMap 対応履歴（マップ）
     */
    public void setTaiouRirekiMap(Map newTaiouRirekiMap) {
        taiouRirekiMap = newTaiouRirekiMap;
    }

    /**
     * <p>[概 要] 計測値（マップ）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値（マップ）
     */
    public Map getKeisokuMap() {
        return keisokuMap;
    }

    /**
     * <p>[概 要] 計測値（マップ）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuMap 計測値（マップ）
     */
    public void setKeisokuMap(Map newKeisokuMap) {
        keisokuMap = newKeisokuMap;
    }

    /**
     * <p>[概 要] 運転状態情報（マップ）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態情報（マップ）
     */
     public Map getRunStatusMap() {
        return runStatusMap;
    }

    /**
     * <p>[概 要] 運転状態情報（マップ）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRunStatusMap 運転状態情報（マップ）
     */
     public void setRunStatusMap(Map newRunStatusMap) {
         runStatusMap = newRunStatusMap;
    }

     // CWK2-0105 SP, CWK2-0107 SP, CWK2-0108 SP 追加開始
    /**
     * <p>[概 要] 画面表示制限件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 画面表示制限件数
     */
    public int getLimitCount() {
        return limitCount;
    }

    /**
     * <p>[概 要] 画面表示制限件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newLimitCount 画面表示制限件数
     */
    public void setLimitCount(int newLimitCount) {
        limitCount = newLimitCount;
    }

    /**
     * <p>[概 要] 情報一覧の件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報一覧の件数
     */
    public int getInfoListCount() {
        return infoListCount;
    }

    /**
     * <p>[概 要] 情報一覧の件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newInfoListCount 情報一覧の件数
     */
    public void setInfoListCount(int newInfoListCount) {
        infoListCount = newInfoListCount;
    }

    /**
     * <p>[概 要] 県域支店CDを返します。</p>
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
     * <p>[概 要] サービスセンタCDを返します。</p>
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
     * <p>[概 要] ブロック支店CDを返します。</p>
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
    // CWK2-0105 SP, CWK2-0107 SP, CWK2-0108 SP 追加終了

    // CW22-0211SI 追加開始
    /**
     * <p>[概 要] ダイアログメッセージ種別を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/03/21 CW22-0211SI 追加。</p>
     * @return ダイアログメッセージ種別
     */
    public int getDialogMessageKind() {
        return dialogMessageKind;
    }

    /**
     * <p>[概 要] ダイアログメッセージ種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/03/21 CW22-0211SI 追加。</p>
     * @param newDialogMessageKind ダイアログメッセージ種別
     */
    public void setDialogMessageKind(int newDialogMessageKind) {
        dialogMessageKind = newDialogMessageKind;
    }
    // CW22-0211SI 追加終了

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());

//      CWK2-0105 SP, CWK2-0107 SP, CWK2-0108 SP 追加開始
        sb.append(", limitCount = " + limitCount);
        sb.append(", infoListCount = " + infoListCount);
        sb.append(", eigyoCd = " + eigyoCd);
        sb.append(", scCd = " + scCd);
        sb.append(", sitenCd = " + sitenCd);
//      CWK2-0105 SP, CWK2-0107 SP, CWK2-0108 SP 追加終了
        // CW22-0211SI 追加開始
        sb.append(", dialogMessageKind = ");
        sb.append(dialogMessageKind);
        // CW22-0211SI 追加終了
        return sb.toString();
    }
}

/*
 * $Log: SupportInfoResBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

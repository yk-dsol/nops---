package jp.co.ntt_f.ops.common.bizcomponent.supportbasic;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 対応基本進捗情報更新のリクエストBOです。</p>
 * <p>[詳 細] 検索条件を保持します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/05/17 内海 淳 初版
 */
public class SComSupportProgressChangeBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComSupportProgressChangeBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * リクエストデータから受信電文を取得するKEYです。
     */
    public static final String REQUEST_MESSAGE_KEY = "SUPPORTPROGRESSCHANGE_REQUEST_MESSAGE";

    /**
     * レスポンスデータから受信電文を取得するKEYです。
     */
    public static final String RESPONSE_MESSAGE_KEY = "SUPPORTPROGRESSCHANGE_RESPONSE_MESSAGE";

    /**
     * 対応基本ＩＤです。
     */
    private long taiouId = NullValueConstants.LONG_NULL;

    /**
     * 対応状態ＣＤです。
     */
    private int taiouJyoutai = NullValueConstants.INT_NULL;

    /**
     * 対応中フラグです。
     */
    private int taiocyuFlg = NullValueConstants.INT_NULL;

    /**
     * ０報連絡状態ＣＤです。
     */
    private int zerohouCd = NullValueConstants.INT_NULL;

    /**
     * ０報終報連絡必要数です。
     */
    private int zerohouSu = NullValueConstants.INT_NULL;

    /**
     * ０報連絡終了数です。
     */
    private int zerohouE = NullValueConstants.INT_NULL;

    /**
     * 電力会社連絡状態ＣＤです。
     */
    private int renDenCd = NullValueConstants.INT_NULL;

    /**
     * 駆付要請状態ＣＤです。
     */
    private int kaketukeReCd = NullValueConstants.INT_NULL;

    /**
     * 駆付状態ＣＤです。
     */
    private int kaketukeCd = NullValueConstants.INT_NULL;

    /**
     * 修理措置状態ＣＤです。
     */
    private int syuuriCd = NullValueConstants.INT_NULL;

    /**
     * 最終検査状態ＣＤです。
     */
    private int eknsaCd = NullValueConstants.INT_NULL;

    /**
     * 終報連絡状態ＣＤです。
     */
    private int renEndCd = NullValueConstants.INT_NULL;

    /**
     * 終報連絡終了数です。
     */
    private int renEndE = NullValueConstants.INT_NULL;

    /**
     * ＯＰＣ表示フラグです。
     */
    private int opcHyoujiFlg = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SComSupportProgressChangeBO() {
        super();
    }

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage  コピーの基になるメッセージ
     */
    public SComSupportProgressChangeBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] 対応基本ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応基本ＩＤ
     */
    public long getTaiouId() {
        return taiouId;
    }

    /**
     * <p>[概 要] 対応基本ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouId 対応基本ＩＤ
     */
    public void setTaiouId(long newTaiouId) {
        taiouId = newTaiouId;
    }

    /**
     * <p>[概 要] 対応状態ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応状態ＣＤ
     */
    public int getTaiouJyoutai() {
        return taiouJyoutai;
    }

    /**
     * <p>[概 要] 対応状態ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouJyoutai 対応状態ＣＤ
     */
    public void setTaiouJyoutai(int newTaiouJyoutai) {
        taiouJyoutai = newTaiouJyoutai;
    }

    /**
     * <p>[概 要] 対応中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応中フラグ
     */
    public int getTaiocyuFlg() {
        return taiocyuFlg;
    }

    /**
     * <p>[概 要] 対応中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiocyuFlg 対応中フラグ
     */
    public void setTaiocyuFlg(int newTaiocyuFlg) {
        taiocyuFlg = newTaiocyuFlg;
    }

    /**
     * <p>[概 要] ０報連絡状態ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ０報連絡状態ＣＤ
     */
    public int getZerohouCd() {
        return zerohouCd;
    }

    /**
     * <p>[概 要] ０報連絡状態ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newZerohouCd ０報連絡状態ＣＤ
     */
    public void setZerohouCd(int newZerohouCd) {
        zerohouCd = newZerohouCd;
    }

    /**
     * <p>[概 要] ０報終報連絡必要数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ０報終報連絡必要数
     */
    public int getZerohouSu() {
        return zerohouSu;
    }

    /**
     * <p>[概 要] ０報終報連絡必要数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newZerohouSu ０報終報連絡必要数
     */
    public void setZerohouSu(int newZerohouSu) {
        zerohouSu = newZerohouSu;
    }

    /**
     * <p>[概 要] ０報連絡終了数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ０報連絡終了数
     */
    public int getZerohouE() {
        return zerohouE;
    }

    /**
     * <p>[概 要] ０報連絡終了数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newZerohouE ０報連絡終了数
     */
    public void setZerohouE(int newZerohouE) {
        zerohouE = newZerohouE;
    }

    /**
     * <p>[概 要] 電力会社連絡状態ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電力会社連絡状態ＣＤ
     */
    public int getRenDenCd() {
        return renDenCd;
    }

    /**
     * <p>[概 要] 電力会社連絡状態ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenDenCd 電力会社連絡状態ＣＤ
     */
    public void setRenDenCd(int newRenDenCd) {
        renDenCd = newRenDenCd;
    }

    /**
     * <p>[概 要] 駆付要請状態ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 駆付要請状態ＣＤ
     */
    public int getKaketukeReCd() {
        return kaketukeReCd;
    }

    /**
     * <p>[概 要] 駆付要請状態ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKaketukeReCd 駆付要請状態ＣＤ
     */
    public void setKaketukeReCd(int newKaketukeReCd) {
        kaketukeReCd = newKaketukeReCd;
    }

    /**
     * <p>[概 要] 駆付状態ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 駆付状態ＣＤ
     */
    public int getKaketukeCd() {
        return kaketukeCd;
    }

    /**
     * <p>[概 要] 駆付状態ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKaketukeCd 駆付状態ＣＤ
     */
    public void setKaketukeCd(int newKaketukeCd) {
        kaketukeCd = newKaketukeCd;
    }

    /**
     * <p>[概 要] 修理措置状態ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 修理措置状態ＣＤ
     */
    public int getSyuuriCd() {
        return syuuriCd;
    }

    /**
     * <p>[概 要] 修理措置状態ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSyuuriCd 修理措置状態ＣＤ
     */
    public void setSyuuriCd(int newSyuuriCd) {
        syuuriCd = newSyuuriCd;
    }

    /**
     * <p>[概 要] 最終検査状態ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最終検査状態ＣＤ
     */
    public int getEknsaCd() {
        return eknsaCd;
    }

    /**
     * <p>[概 要] 最終検査状態ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEknsaCd 最終検査状態ＣＤ
     */
    public void setEknsaCd(int newEknsaCd) {
        eknsaCd = newEknsaCd;
    }

    /**
     * <p>[概 要] 終報連絡状態ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 終報連絡状態ＣＤ
     */
    public int getRenEndCd() {
        return renEndCd;
    }

    /**
     * <p>[概 要] 終報連絡状態ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenEndCd 終報連絡状態ＣＤ
     */
    public void setRenEndCd(int newRenEndCd) {
        renEndCd = newRenEndCd;
    }

    /**
     * <p>[概 要] 終報連絡終了数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 終報連絡終了数
     */
    public int getRenEndE() {
        return renEndE;
    }

    /**
     * <p>[概 要] 終報連絡終了数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenEndE 終報連絡終了数
     */
    public void setRenEndE(int newRenEndE) {
        renEndE = newRenEndE;
    }

    /**
     * <p>[概 要] ＯＰＣ表示フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＯＰＣ表示フラグ
     */
    public int getOpcHyoujiFlg() {
        return opcHyoujiFlg;
    }

    /**
     * <p>[概 要] ＯＰＣ表示フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpcHyoujiFlg ＯＰＣ表示フラグ
     */
    public void setOpcHyoujiFlg(int newOpcHyoujiFlg) {
        opcHyoujiFlg = newOpcHyoujiFlg;
    }
}

/*
 * $Log: SComSupportProgressChangeBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

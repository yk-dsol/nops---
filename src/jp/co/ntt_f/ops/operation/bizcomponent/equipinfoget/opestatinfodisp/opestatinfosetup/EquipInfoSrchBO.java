package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfodisp.opestatinfosetup;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfosetup.EquipInfoRsltMsgBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 設備情報検索条件格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
final class EquipInfoSrchBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipInfoSrchBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * イベント判別フラグ(ビル設備情報取得)です。
     */
    static final int EVENTFGL_BILLINFOGET = 1;

    /**
     * イベント判別フラグ(バーコード設備情報取得)です。
     */
    static final int EVENTFGL_BARCODEINFOGET = 2;

    /**
     * 資産管理会社条件(不要)です。
     */
    static final int ASSETSMANAGECO_CONDFLG_OFF = 0;

    /**
     * 資産管理会社条件(要)です。
     */
    static final int ASSETSMANAGECO_CONDFLG_ON = 1;

    /**
     * イベント判別フラグです。
     */
    private int eventFlg = 0;

    /**
     * ビルＩＤです。
     */
    private String billId = null;

    /**
     * 監視装置ＩＤ件数です。
     */
    private int sotiIdCnt = 0;

    /**
     * 監視装置ＩＤです。
     */
    private String[] sotiId = null;

    /**
     * ユーザ区分コードです。
     */
    private int userKbnCd = 0;

    /**
     * 端末管理ＩＤです。
     */
    private String termId = null;

    /**
     * ブロック支店ＣＤです。
     */
    private int[] sitenCd = null;

    /**
     * 県域支店ＣＤです。
     */
    private int[] eigyoCd = null;

    /**
     * サービスセンタＣＤです。
     */
    private int[] scCd = null;

    /**
     * 結果電文です。
     */
    private EquipInfoRsltMsgBO rsltMsgBO = null;

    /**
     * ユーザーIDです。
     */
    private String userId = null;

    /**
     * 現用フラグです。
     */
    private int genyouFlg = NullValueConstants.INT_NULL;

    /**
     * 資産管理会社条件です。
     */
    private int assetsManageCoCond = 0;

    /**
     * 設定状況CDです。
     */
    private int setteiCd = 0;

    /**
     * 運転・試験区分です。
     */
    private int usKbn = 0;

    /**
     * 設備Ｉ／Ｆ種別です。
     */
    private int sotiIfCd = NullValueConstants.INT_NULL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EquipInfoSrchBO() {

    }


    /**
     * <p>[概 要] イベント判別フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEventFlg イベント判別フラグ(1:ビル検索、2:バーコード検索)
     */
    public void setEventFlg(int newEventFlg) {

        this.eventFlg = newEventFlg;
    }


    /**
     * <p>[概 要] ビルＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルＩＤ
     */
    public void setBillId(String newBillId) {

        this.billId = newBillId;
    }


    /**
     * <p>[概 要] 監視装置ＩＤ件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiIdCnt 監視装置ＩＤ件数
     */
    public void setSotiIdCnt(int newSotiIdCnt) {

        this.sotiIdCnt = newSotiIdCnt;
    }


    /**
     * <p>[概 要] 監視装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ＩＤ
     */
    public void setSotiId(String[] newSotiId) {

        this.sotiId = newSotiId;
    }


    /**
     * <p>[概 要] ユーザ区分コードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserKbnCd ユーザ区分コード
     */
    public void setUserKbnCd(int newUserKbnCd) {

        this.userKbnCd = newUserKbnCd;
    }


    /**
     * <p>[概 要] 端末管理ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermId 端末管理ＩＤ
     */
    public void setTermId(String newTermId) {

        this.termId = newTermId;
    }


    /**
     * <p>[概 要] ブロック支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenCd ブロック支店ＣＤ
     */
    public void setSitenCd(int[] newSitenCd) {

        this.sitenCd = newSitenCd;
    }


    /**
     * <p>[概 要] 県域支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoCd 県域支店ＣＤ
     */
    public void setEigyoCd(int[] newEigyoCd) {

        this.eigyoCd = newEigyoCd;
    }


    /**
     * <p>[概 要] サービスセンタＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScCd サービスセンタＣＤ
     */
    public void setScCd(int[] newScCd) {

        this.scCd = newScCd;
    }


    /**
     * <p>[概 要] 結果電文を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRsltMsgBO 結果電文
     */
    public void setRsltMsgBO(EquipInfoRsltMsgBO newRsltMsgBO) {

        this.rsltMsgBO = newRsltMsgBO;
    }


    /**
     * <p>[概 要] ユーザーＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザーＩＤ
     */
    public void setUserId(String newUserId) {

        this.userId = newUserId;
    }


    /**
     * <p>[概 要] 現用フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenyouFlg 現用フラグ
     */
    public void setGenyouFlg(int newGenyouFlg) {

        genyouFlg = newGenyouFlg;
    }


    /**
     * <p>[概 要] 資産管理会社条件を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAssetsManageCoCond 資産管理会社条件
     */
    public void setAssetsManageCoCond(int newAssetsManageCoCond) {

        assetsManageCoCond = newAssetsManageCoCond;
    }


    /**
     * <p>[概 要] 設定状況ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetteiCd 設定状況ＣＤ
     */
    public void setSetteiCd(int newSetteiCd) {

        setteiCd = newSetteiCd;
    }


    /**
     * <p>[概 要] 運転・試験区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUsKbn 運転・試験区分
     */
    public void setUsKbn(int newUsKbn) {

        usKbn = newUsKbn;
    }


    /**
     * <p>[概 要] イベント判別フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return イベント判別フラグ(1:ビル検索、2:バーコード検索)
     */
    public int getEventFlg() {

        return eventFlg;
    }


    /**
     * <p>[概 要] ビルＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルＩＤ
     */
    public String getBillId() {

        return billId;
    }


    /**
     * <p>[概 要] 監視装置ＩＤ件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ＩＤ件数
     */
    public int getSotiIdCnt() {

        return sotiIdCnt;
    }


    /**
     * <p>[概 要] 監視装置ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ＩＤ
     */
    public String[] getSotiId() {

        return sotiId;
    }


    /**
     * <p>[概 要] ユーザ区分コードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ区分コード
     */
    public int getUserKbnCd() {

        return userKbnCd;
    }


    /**
     * <p>[概 要] 端末管理ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末管理ＩＤ
     */
    public String getTermId() {

        return termId;
    }


    /**
     * <p>[概 要] ブロック支店ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店ＣＤ
     */
    public int[] getSitenCd() {

        return sitenCd;
    }


    /**
     * <p>[概 要] 県域支店ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店ＣＤ
     */
    public int[] getEigyoCd() {

        return eigyoCd;
    }


    /**
     * <p>[概 要] サービスセンタＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタＣＤ
     */
    public int[] getScCd() {

        return scCd;
    }


    /**
     * <p>[概 要] 結果電文を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 結果電文
     */
    public EquipInfoRsltMsgBO getRsltMsgBO() {

        return rsltMsgBO;
    }


    /**
     * <p>[概 要] ユーザーＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザーＩＤ
     */
    public String getUserId() {

        return userId;
    }


    /**
     * <p>[概 要] 現用フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 現用フラグ
     */
    public int getGenyouFlg() {

        return genyouFlg;
    }


    /**
     * <p>[概 要] 資産管理会社条件を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社条件
     */
    public int getAssetsManageCoCond() {

        return assetsManageCoCond;
    }


    /**
     * <p>[概 要] 設定状況ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定状況ＣＤ
     */
    public int getSetteiCd() {

        return setteiCd;
    }


    /**
     * <p>[概 要] 運転・試験区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転・試験区分
     */
    public int getUsKbn() {

        return usKbn;
    }


    /**
     * <p>[概 要] 設備Ｉ／Ｆ種別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備Ｉ／Ｆ種別
     */
    public int getSotiIfCd() {

        return sotiIfCd;
    }


    /**
     * <p>[概 要] 設備Ｉ／Ｆ種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiIfCd 設備Ｉ／Ｆ種別
     */
    public void setSotiIfCd(int newSotiIfCd) {

        sotiIfCd = newSotiIfCd;
    }
}

/*
 * $Log: EquipInfoSrchBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */


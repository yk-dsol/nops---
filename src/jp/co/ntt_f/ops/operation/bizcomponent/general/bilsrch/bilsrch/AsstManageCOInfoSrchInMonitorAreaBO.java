package jp.co.ntt_f.ops.operation.bizcomponent.general.bilsrch.bilsrch;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 資産管理会社情報（基本・個別）取得用BOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public class AsstManageCOInfoSrchInMonitorAreaBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AsstManageCOInfoSrchInMonitorAreaBO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 端末管理IDです。
     */
    private String termId = null;

    /**
     * ユーザ区分コードです。
     */
    private int userKbnCd = NullValueConstants.INT_NULL;

    /**
     * 業拡判断フラグです。
     */
    private int gyokakuFlg = NullValueConstants.INT_NULL;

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
     * 資産管理会社CDです。
     */
    private int sisnkaiCd = NullValueConstants.INT_NULL;

    /**
     * 検索パターンです。
     */
    private int srchPattern = NullValueConstants.INT_NULL;

    /**
     * 履歴対象フラグです。
     */
    private boolean historyTargetFlg = false;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AsstManageCOInfoSrchInMonitorAreaBO() {

    }


    /**
     * <P>[概 要] 端末管理IDを取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 端末管理ID
     */
    public String getTermId() {
        return termId;
    }


    /**
     * <P>[概 要] 端末管理IDを設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newTermId 端末管理ID
     */
    public void setTermId(String newTermId) {
        termId = newTermId;
    }


    /**
     * <P>[概 要] ユーザ区分コードを取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return ユーザ区分コード
     */
    public int getUserKbnCd() {
        return userKbnCd;
    }


    /**
     * <P>[概 要] ユーザ区分コードを設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newUserKbnCd ユーザ区分コード
     */
    public void setUserKbnCd(int newUserKbnCd) {
        userKbnCd = newUserKbnCd;
    }


    /**
     * <P>[概 要] 業拡判断フラグを取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 業拡判断フラグ
     */
    public int getGyokakuFlg() {
        return gyokakuFlg;
    }


    /**
     * <P>[概 要] 業拡判断フラグを設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newGyokakuFlg 業拡判断フラグ
     */
    public void setGyokakuFlg(int newGyokakuFlg) {
        gyokakuFlg = newGyokakuFlg;
    }


    /**
     * <P>[概 要] ブロック支店CDを取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return ブロック支店CD
     */
    public int getSitenCd() {
        return sitenCd;
    }


    /**
     * <P>[概 要] ブロック支店CDを設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newSitenCd ブロック支店CD
     */
    public void setSitenCd(int newSitenCd) {
        sitenCd = newSitenCd;
    }


    /**
     * <P>[概 要] 県域支店CDを取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 県域支店CD
     */
    public int getEigyoCd() {
        return eigyoCd;
    }


    /**
     * <P>[概 要] 県域支店CDを設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newEigyoCd 県域支店CD
     */
    public void setEigyoCd(int newEigyoCd) {
        eigyoCd = newEigyoCd;
    }


    /**
     * <P>[概 要] サービスセンタCDを取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return サービスセンタCD
     */
    public int getScCd() {
        return scCd;
    }


    /**
     * <P>[概 要] サービスセンタCDを設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newScCd サービスセンタCD
     */
    public void setScCd(int newScCd) {
        scCd = newScCd;
    }


    /**
     * <p>[概 要] 検索パターンを返却します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 検索パターン
     */
    public int getSrchPattern() {
        return srchPattern;
    }


    /**
     * <p>[概 要] 検索パターンを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSrchPattern 検索パターン
     */
    public void setSrchPattern(int newSrchPattern) {
        srchPattern = newSrchPattern;
    }


    /**
     * <p>[概 要] 履歴対象フラグを返却します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 履歴対象フラグ
     */
    public boolean isHistoryTargetFlg() {
        return historyTargetFlg;
    }


    /**
     * <p>[概 要] 履歴対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHistoryTargetFlg 履歴対象フラグ
     */
    public void setHistoryTargetFlg(boolean newHistoryTargetFlg) {
        historyTargetFlg = newHistoryTargetFlg;
    }


    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("termId = ");
        sb.append(termId);
        sb.append(", userKbnCd = ");
        sb.append(userKbnCd);
        sb.append(", gyokakuFlg = ");
        sb.append(gyokakuFlg);
        sb.append(", sitenCd = ");
        sb.append(sitenCd);
        sb.append(", eigyoCd = ");
        sb.append(eigyoCd);
        sb.append(", scCd = ");
        sb.append(scCd);
        sb.append(", srchPattern = ");
        sb.append(srchPattern);
        sb.append(", historyTargetFlg = ");
        sb.append(historyTargetFlg);

        return sb.toString();
    }
}

/*
 * $Log: AsstManageCOInfoSrchInMonitorAreaBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */

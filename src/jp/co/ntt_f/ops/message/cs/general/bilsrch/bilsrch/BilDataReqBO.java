package jp.co.ntt_f.ops.message.cs.general.bilsrch.bilsrch;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;

/**
 * <P>[概 要] ビル検索用リクエストBOです。</P>
 * <P>[詳 細] 特にありません。</P>
 * <P>[備 考] 特にありません。</P>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 俊輝
 */
public class BilDataReqBO extends AbstractSupportRequestMsgBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BilDataReqBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 基本監視（監視・統制端末）です。
     */
    public static final int PATTERN_BASIC_MONITORING_REGULATION = 1;

    /**
     * 基本監視（監視・統制端末）（全国）です。
     */
    public static final int PATTERN_BASIC_MONITORING_REGULATION_ALL = 2;

    /**
     * 基本監視（災対・情報・お客様監視）です。
     */
    public static final int PATTERN_BASIC_RESCUE_INFO_CUSTOMER_MONITORING = 3;

    /**
     * 基本監視（災対・情報・お客様監視）（全国）です。
     */
    public static final int PATTERN_BASIC_RESCUE_INFO_CUSTOMER_MONITORING_ALL = 4;

    /**
     * 個別監視（監視・統制端末）です。
     */
    public static final int PATTERN_INDIVIDUAL_MONITORING_REGULATION = 5;

    /**
     * 個別監視（監視・統制端末）（全国）です。
     */
    public static final int PATTERN_INDIVIDUAL_MONITORING_REGULATION_ALL = 6;

    /**
     * 個別監視（災対・情報・お客様監視）です。
     */
    public static final int PATTERN_INDIVIDUAL_RESCUE_INFO_CUSTOMER_MONITORING = 7;

    /**
     * 個別監視（お客様）です。
     */
    public static final int PATTERN_INDIVIDUAL_CUSTOMER = 8;

    /**
     * 業拡判断フラグ（業拡SCを含む）です。
     */
    public static final int GYOKAKU_MODE_OFF = 0;

    /**
     * 業拡判断フラグ（業拡SCを含まない）です。
     */
    public static final int GYOKAKU_MODE_ON = 1;

    /**
     * 東西OPC判別フラグ（全国）です。
     */
    public static final int WEOPC_FLG_ALL = 0;

    /**
     * 東西OPC判別フラグ（東）です。
     */
    public static final int WEOPC_FLG_EAST = 1;

    /**
     * 東西OPC判別フラグ（西）です。
     */
    public static final int WEOPC_FLG_WEST = 2;

    /**
     * 東西OPC判別フラグ（個別）です。
     */
    public static final int WEOPC_FLG_INDIVIDUAL = 3;

    /**
     * 東西OPC判別フラグ（基本）です。
     */
    public static final int WEOPC_FLG_BASIC = 4;

    /**
     * ブロック支店存在フラグ(存在しない)です。
     */
    public static final int SITEN_FLG_NO = 0;

    /**
     * ブロック支店存在フラグ(存在する)です。
     */
    public static final int SITEN_FLG_EXIST = 1;

    /**
     * 東西OPC判別フラグです。
     */
    private int weOpcFlg = NullValueConstants.INT_NULL;

    /**
     * 東西OPC識別CDです。
     */
    private int opsSbtCd = NullValueConstants.INT_NULL;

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
     * ビル名称です。
     */
    private String billNm = null;

    /**
     * 検索種別です。
     */
    private String srchType = null;

    /**
     * 激甚状態です。
     */
    private int gekijinFlg = NullValueConstants.INT_NULL;

    /**
     * 全国フラグです。
     */
    private boolean allOpcFlg = false;

    /**
     * ブロック支店存在フラグです。
     */
    private int sitenFlg = NullValueConstants.INT_NULL;

    /**
     * 検索パターンです。
     */
    private int srchPattern = NullValueConstants.INT_NULL;

    /**
     * 履歴対象フラグです。
     */
    private boolean historyTargetFlg = false;


    /**
     * <P>[概 要] コンストラクタです。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     */
    public BilDataReqBO() {
        super();
    }

    /**
     * <P>[概 要] コピーコンストラクタです。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param requestMessage 対象の電文
     */
    public BilDataReqBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <P>[概 要] 東西OPC判別フラグを取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 東西OPC判別フラグ
     */
    public int getWeOpcFlg() {
        return weOpcFlg;
    }

    /**
     * <P>[概 要] 東西OPC判別フラグを設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newWeOpcFlg 東西OPC判別フラグ
     */
    public void setWeOpcFlg(int newWeOpcFlg) {
        weOpcFlg = newWeOpcFlg;
    }

    /**
     * <P>[概 要] 東西OPC判別フラグを取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 東西OPC判別フラグ
     */
    public int getOpsSbtCd() {
        return opsSbtCd;
    }

    /**
     * <P>[概 要] 東西OPC判別フラグを設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newOpsSbtCd 東西OPC判別フラグ
     */
    public void setOpsSbtCd(int newOpsSbtCd) {
        opsSbtCd = newOpsSbtCd;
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
     * <P>[概 要] 資産管理会社CDを取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 資産管理会社CD
     */
    public int getSisnkaiCd() {
        return sisnkaiCd;
    }

    /**
     * <P>[概 要] 資産管理会社CDを設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newSisnkaiCd 資産管理会社CD
     */
    public void setSisnkaiCd(int newSisnkaiCd) {
        sisnkaiCd = newSisnkaiCd;
    }

    /**
     * <P>[概 要] ビル名称を取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return ビル名称
     */
    public String getBillNm() {
        return billNm;
    }

    /**
     * <P>[概 要] ビル名称を設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newBillNm ビル名称
     */
    public void setBillNm(String newBillNm) {
        billNm = newBillNm;
    }

    /**
     * <P>[概 要] 検索タイプを取得します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 検索タイプ
     */
    public String getSrchType() {
        return srchType;
    }

    /**
     * <P>[概 要] 検索タイプを設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newSrchType 検索タイプ
     */
    public void setSrchType(String newSrchType) {
        srchType = newSrchType;
    }

    /**
     * <p>[概 要] 激甚状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 激甚状態
     */
    public int getGekijinFlg() {
        return gekijinFlg;
    }

    /**
     * <p>[概 要] 激甚状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGekijinFlg 激甚状態
     */
    public void setGekijinFlg(int newGekijinFlg) {
        gekijinFlg = newGekijinFlg;
    }

    /**
     * <p>[概 要] ブロック支店存在フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店存在フラグ
     */
    public int getSitenFlg() {
        return sitenFlg;
    }

    /**
     * <p>[概 要] ブロック支店存在フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenFlg ブロック支店存在フラグ
     */
    public void setSitenFlg(int newSitenFlg) {
        sitenFlg = newSitenFlg;
    }

    /**
     * <p>[概 要] 全国フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 全国フラグ
     */
    public boolean isAllOpcFlg() {
        return allOpcFlg;
    }

    /**
     * <p>[概 要] 全国フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAllOpcFlg 全国フラグ
     */
    public void setAllOpcFlg(boolean newAllOpcFlg) {
        allOpcFlg = newAllOpcFlg;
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
     * <P>[概 要] 本オブジェクトの文字列表現を返却します。</P>
     * <P>[詳 細] クラス内に設定されている情報をダンプします。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());
        sb.append(", weOpcFlg = ");
        sb.append(weOpcFlg);
        sb.append(", gyokakuFlg = ");
        sb.append(gyokakuFlg);
        sb.append(", sitenCd = ");
        sb.append(sitenCd);
        sb.append(", eigyoCd = ");
        sb.append(eigyoCd);
        sb.append(", scCd = ");
        sb.append(scCd);
        sb.append(", sisnkaiCd = ");
        sb.append(sisnkaiCd);
        sb.append(", billNm = ");
        sb.append(billNm);
        sb.append(", srchType = ");
        sb.append(srchType);
        sb.append(", gekijinFlg = ");
        sb.append(gekijinFlg);
        sb.append(", sitenFlg = ");
        sb.append(sitenFlg);
        sb.append(", allOpcFlg = ");
        sb.append(allOpcFlg);
        sb.append(", srchPattern = ");
        sb.append(srchPattern);
        sb.append(", historyTargetFlg = ");
        sb.append(historyTargetFlg);

        return sb.toString();
    }
}

/*
 * $Log: BilDataReqBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

package jp.co.ntt_f.ops.message.cs.support.supportcontact.common;

import java.util.Map;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 対応系連絡先一覧画面の対応系連絡画面のヘッダ取得するビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 白石 昌照
 */
public class SComContactHeaderGetResBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComContactHeaderGetResBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * コンテキスト呼び出し時の定数Keyです。
     */
    public static final String HEADER_INFO = "HeaderInfo";

    /**
     * 対応番号です。
     */
    public static final String TAIOU_ID = "TAIOU_ID";

    /**
     * 対応番号です。
     */
    public static final String TAIOU_NO = "TAIOU_NO";

    /**
     * 号器です。
     */
    public static final String GOKI = "GOKI";

    /**
     * 監視装置履歴ＩＤです。
     */
    public static final String KSOUCHI_RID = "KSOUCHI_RID";

    /**
     * ビル履歴IDです。
     */
    public static final String A_BILL_RID = "A_BILL_RID";

    /**
     * ビル名称です。
     */
    public static final String BILL_TA_NM = "BILL_TA_NM";

    /**
     * ビルIDです。
     */
    public static final String BILL_ID = "BILL_ID";

    /**
     * 設置フロア名称です。
     */
    public static final String A_FLOOR_NM = "A_FLOOR_NM";

    /**
     * 設置フロア名称(混在)です。
     */
    public static final String FLOOR_TA_NM = "FLOOR_TA_NM";

    /**
     * 設置フロアCDです。
     */
    public static final String FLOOR_CD = "A_FLOOR_CD";

    /**
     * 設置フロアCDです。
     */
    public static final String A_FLOOR_CD = "A_FLOOR_CD";

    /**
     * 装置名称（共有）です。
     */
    public static final String TAIOU_SOT_NM = "TAIOU_SOT_NM";

    /**
     * 装置名称（個別）です。
     */
    public static final String SOT_NM2 = "SOT_NM2";

    /**
     * 資産管理事業所名称です。
     */
    public static final String SISNJGSH_NM = "SISNJGSH_NM";

    /**
     * エリア名称です。
     */
    public static final String SITEN_NM = "SITEN_NM";

    /**
     * エリアCDです。
     */
    public static final String SITEN_CD = "SITEN_CD";

    /**
     * ブロック支店履歴IDです。
     */
    public static final String A_SITEN_RID = "A_SITEN_RID";

    /**
     * 県域支店履歴IDです。
     */
    public static final String A_EIGYO_RID = "A_EIGYO_RID";

    /**
     * 県域名称です。
     */
    public static final String EIGYO_NM = "EIGYO_NM";

    /**
     * 県域CDです。
     */
    public static final String EIGYO_CD = "EIGYO_CD";

    /**
     * サービスセンタ履歴IDです。
     */
    public static final String A_SC_RID = "A_SC_RID";

    /**
     * サービスセンタ名称です。
     */
    public static final String SC_NM = "SC_NM";

    /**
     * サービスセンタCDです。
     */
    public static final String SC_CD = "SC_CD";

    /**
     * 資産管理会社履歴ID（ビル）です。
     */
    public static final String A_SISNKAI_BK_RID = "A_SISNKAI_BK_RID";

    /**
     * 資産管理会社CD（ビル）です。
     */
    public static final String A_SISNKAI_CD = "A_SISNKAI_CD";

    /**
     * 資産管理会社（ビル）名称です。
     */
    public static final String SISNKAI_NM = "SISNKAI_NM";

    /**
     * 資産管理会社（設備）ＩＤです。
     */
    public static final String SISNKAI_SO_RID = "SISNKAI_SO_RID";

    /**
     * 資産管理会社（設備）ＩＤです。
     */
    public static final String A_SISNKAI_SO_RID = "A_SISNKAI_SO_RID";

    /**
     * タイマーです。
     */
    public static final String TIMER = "TIMER";

    /**
     * 資産管理会社（設備）名称です。
     */
    public static final String SISNKAI_SO_NM = "SISNKAI_SO_NM";

    /**
     * ビル読み仮名です。
     */
    public static final String BILL_KNM = "BILL_KNM";

    /**
     * 終報連絡状態ＣＤです。
     */
    public static final String REN_END_CD = "A_REN_END_CD";

    /**
     * 終報連絡状態名です。
     */
    public static final String REN_END_NM = "A_REN_END_NM";

    /**
     * 対応装置種別ＣＤです。
     */
    public static final String TAIOU_SOTISBT_CD = "A_TAIOU_SOTISBT_CD";

    /**
     * 資産管理事業所CDです。
     */
    public static final String SISNJGSH_CD = "A_SISNJGSH_CD";

    /**
     * 資産管理事業所履歴IDです。
     */
    public static final String A_SISNJGSH_RID = "A_SISNJGSH_RID";

    /**
     * 資産管理事業所CDです。
     */
    public static final String A_SISNJGSH_CD = "A_SISNJGSH_CD";

    /**
     * 資産管理会社CDです。
     */
    public static final String SISNKAI_CD = "A_SISNKAI_SO_CD";

    /**
     * 資産管理会社CDです。
     */
    public static final String A_SISNKAI_SO_CD = "A_SISNKAI_SO_CD";

    /**
     * 資産管理会社CDです。
     */
    public static final String A_SISNKAI_SOTA_CD = "A_SISNKAI_SOTA_CD";

    /**
     * 監視装置履歴IDです。
     */
    public static final String A_KSOUCHI_RID = "A_KSOUCHI_RID";

    /**
     * 監視装置IDです。
     */
    public static final String SOTI_ID = "A_SOTI_ID";

    /**
     * 監視装置IDです。
     */
    public static final String A_SOTI_ID = "A_SOTI_ID";

    /**
     * ヘッダ情報です。
     */
    private Map headerInfo = null;

    /**
     * 対応基本IDです。
     */
    private String taiouId = null;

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
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * 警報IDです。
     */
    private long keihoId = NullValueConstants.LONG_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SComContactHeaderGetResBO() {
        super();
    }

    /**
     * <p>[概 要] コピーコンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 対象の電文
     */
    public SComContactHeaderGetResBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] 対応基本IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応基本ID
     */
    public Map getHeader() {
        return headerInfo;
    }

    /**
     * <p>[概 要] 対応基本IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHeaderInfo 対応基本ID
     */
    public void setHeader(Map newHeaderInfo) {
        headerInfo = newHeaderInfo;
    }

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
     * <p>[概 要] 監視装置IDを返します。</p>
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
     * <p>[概 要] 警報IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報ID
     */
    public long getKeihoId() {
        return keihoId;
    }

    /**
     * <p>[概 要] 警報IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoId 警報ID
     */
    public void setKeihoId(long newKeihoId) {
        keihoId = newKeihoId;
    }

}

/*
 * $Log: SComContactHeaderGetResBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

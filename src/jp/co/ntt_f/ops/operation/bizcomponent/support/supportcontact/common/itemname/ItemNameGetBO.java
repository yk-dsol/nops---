package jp.co.ntt_f.ops.operation.bizcomponent.support.supportcontact.common.itemname;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 連絡先ヘッダ情報名称検索結果保持ＢＯです。</p>
 * <p>[詳 細] 検索条件を保持します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 崇夫
 */
public class ItemNameGetBO implements IBusinessObject{

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ItemNameGetBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 検索結果取得キーです。
     */
    public static final String C_SEARCH_RESULT_KEY = "ITEM_GET_BO_SEARCH_RESULT";

    /**
     * ビル名称です。
     */
    public static final String SQL_BILL_NM = "BILL_TA_NM";

    /**
     * ブロック支店名称です。
     */
    public static final String SQL_SITEN_NM = "SITEN_NM";

    /**
     * 県域支店名称です。
     */
    public static final String SQL_EIGYO_NM = "EIGYO_NM";

    /**
     * サービスセンター支店名称です。
     */
    public static final String SQL_SC_NM = "SC_NM";

    /**
     * 資産管理会社名称です。
     */
    public static final String SQL_SISNKAI_NM = "SISNKAI_NM";

    /**
     * ビルランク名称です。
     */
    public static final String SQL_BLRANK_NM = "BLRANK_NM";

    /**
     * ビルランクCDです。
     */
    public static final String SQL_BLRANK_CD = "BLRANK_CD";

    /**
     * ビル読み仮名称です。
     */
    public static final String SQL_BILL_KNM = "BILL_KNM";

    /**
     * ブロック支店履歴IDです。
     */
    public static final String SQL_SITEN_RID = "A_SITEN_RID";

    /**
     * 県域支店CDです。
     */
    public static final String SQL_EIGYO_RID = "A_EIGYO_RID";

    /**
     * サービスセンタ履歴IDです。
     */
    public static final String SQL_SC_RID = "A_SC_RID";

    /**
     * ビル履歴IDです。
     */
    public static final String SQL_BILL_RID = "A_BILL_RID";


    /**
     * 監視装置履歴IDです。
     */
    public static final String SQL_KSOUCHI_RID = "A_KSOUCHI_RID";

    /**
     * フロアCDです。
     */
    public static final String SQL_FLOOR_CD = "A_FLOOR_CD";

    /**
     * フロア名称です。
     */
    public static final String SQL_FLOOR_NM = "A_FLOOR_NM";

    /**
     * 資産管理会社履歴ID（ビル）です。
     */
    public static final String SQL_SISNKAI_BK_RID = "A_SISNKAI_BK_RID";


    /**
     * 資産管理会社CD（ビル）です。
     */
    public static final String SQL_SISNKAI_CD = "A_SISNKAI_CD";

    /**
     * 資産管理会社履歴ID（装置）です。
     */
    public static final String SQL_SISNKAI_SO_RID = "A_SISNKAI_SO_RID";

    /**
     * 資産管理会社CD（装置）です。
     */
    public static final String SQL_SISNKAI_SO_CD = "A_SISNKAI_SO_CD";

    /**
     * 資産管理事業所履歴IDです。
     */
    public static final String SQL_SISNJGSH_RID = "A_SISNJGSH_RID";

    /**
     * 資産管理事業所CDです。
     */
    public static final String SQL_SISNJGSH_CD = "A_SISNJGSH_CD";


    /**
     * ビルＩＤです。SQL_BILL_KNM
     */
    private String BillId = null;

    /**
     * ブロック支店ＣＤです。
     */
    private short SitenCd = NullValueConstants.SHORT_NULL;

    /**
     * 県域支店ＣＤです。
     */
    private short EigyoCd = NullValueConstants.SHORT_NULL;

    /**
     * サービスセンター支店ＣＤです。
     */
    private short SCCd = NullValueConstants.SHORT_NULL;

    /**
     * 監視装置ＩＤです。
     */
    private String SotiId = null;


    /**
     * <p>[概 要] ビルＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルＩＤ
     */
    public final String getBillId() {
        return BillId;
    }

    /**
     * <p>[概 要] ビルＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルＩＤ
     */
    public final void setBillId(String newBillId) {
        BillId = newBillId;
    }

    /**
     * <p>[概 要] 県域支店ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店ＣＤ
     */
    public final short getEigyoCd() {
        return EigyoCd;
    }

    /**
     * <p>[概 要] 県域支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoCd 県域支店ＣＤ
     */
    public final void setEigyoCd(short newEigyoCd) {
        EigyoCd = newEigyoCd;
    }

    /**
     * <p>[概 要] サービスセンター支店ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンター支店ＣＤ
     */
    public final short getSCCd() {
        return SCCd;
    }

    /**
     * <p>[概 要] サービスセンター支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSCCd サービスセンター支店ＣＤ
     */
    public final void setSCCd(short newSCCd) {
        SCCd = newSCCd;
    }

    /**
     * <p>[概 要] ブロック支店ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店ＣＤ
     */
    public final short getSitenCd() {
        return SitenCd;
    }

    /**
     * <p>[概 要] ブロック支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenCd ブロック支店ＣＤ
     */
    public final void setSitenCd(short newSitenCd) {
        SitenCd = newSitenCd;
    }

    /**
     * <p>[概 要] 監視装置ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルＩＤ
     */
    public final String getSotiId() {
        return SotiId;
    }

    /**
     * <p>[概 要] 監視装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId ビルＩＤ
     */
    public final void setSotiId(String newSotiId) {
        SotiId = newSotiId;
    }

}

/*
 * $Log: ItemNameGetBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
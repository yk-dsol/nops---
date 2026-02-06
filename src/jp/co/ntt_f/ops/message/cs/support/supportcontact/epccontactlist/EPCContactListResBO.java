package jp.co.ntt_f.ops.message.cs.support.supportcontact.epccontactlist;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;

/**
 * <p>[概 要] 電力会社連絡先情報取得用レスポンスBOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/03/31 CWK2-0343PT 対応。
 *            2007/02/09 v2_2-18 変更。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 俊輝 初版
 * @author 2006/03/31 内海 淳 CWK2-0343PT 対応
 * @author 2007/02/09 田中 正晃 v2_2-18 変更
 */
public class EPCContactListResBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EPCContactListResBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * APエラー：データありません。
     */
    public static final String RESULT_NO_TIMER_DATA = "AE01";

    /**
     * APエラー：データありません。
     */
    public static final String RESULT_NO_HEADER_DATA = "AE02";

    /**
     * APエラー：データありません。
     */
    public static final String RESULT_NO_LIST_DATA = "AE03";

    /**
     * 取得件数です。
     */
    private int resultCount;

    /**
     * 検索結果レコード保持リストです。
     */
    private List result = new ArrayList();

    /**
     * ヘッダ情報です。
     */
    private Map headerInfo = null;

    /**
     * ビル情報です。
     */
    private Map billInfo = null;

    /**
     * 対応基本ＩＤです。
     */
    public static final String TAIOU_ID = "A_TAIOU_ID";

    /**
     * 警報ＩＤです。
     */
    public static final String KEIHO_ID = "A_KEIHO_ID";

    /**
     * 連絡先ＩＤです。
     */
    public static final String RENRAKU_KEY = "C_RENRAKU_KEY";

    /**
     * ビルＩＤです。
     */
    public static final String BILL_ID = "C_BILL_ID";

    /**
     * ビル名称です。
     */
    public static final String BILL_NM = "A_BILL_NM";

    /**
     * ビル読み仮名称です。
     */
    public static final String BILL_KNM = "A_BILL_KNM";

    /**
     * ビルランクＣＤです。
     */
    public static final String BLRANK_CD = "A_BLRANK_CD";

    /**
     * ビルランク名称です。
     */
    public static final String BLRANK_NM = "A_BLRANK_NM";

    /**
     * 地域支店ＣＤです。
     */
    public static final String SITEN_CD = "A_SITEN_CD";

    /**
     * 県域支店ＣＤです。
     */
    public static final String EIGYO_CD = "A_EIGYO_CD";

    /**
     * 県域支店名称です。
     */
    public static final String EIGYO_NM = "A_EIGYO_NM";

    /**
     * サービスセンタＣＤです。
     */
    public static final String SC_CD = "A_SC_CD";

    /**
     * サービスセンタ名称です。
     */
    public static final String SC_NM = "A_SC_NM";

    /**
     * 発生・復旧フラグです。
     */
    public static final String HE_HU_FLG = "A_HE_HU_FLG";

    //CWK2-0343PT 削除開始
    ///**
    // * 警報日時識別です。
    // */
    //public static final String KEIHODT_SBT = "A_KEIHODT_SBT";
    //CWK2-0343PT 削除終了

    /**
     * 停電発生日時です。
     */
    public static final String HATU_DT = "A_HATU_DT";

    /**
     * 停電復旧日時です。
     */
    public static final String HUKU_DT = "A_HUKU_DT";

    /**
     * 連絡先(会社名)です。
     */
    public static final String RENRAKU_COMP_NM = "A_RENRAKU_COMP_NM";

    /**
     * 連絡先(部署)です。
     */
    public static final String RENRAKU_BUMN_NM = "A_RENRAKU_BUMN_NM";

    /**
     * 連絡相手名です。
     */
    public static final String RENRAKU_AITE_NM = "A_RENRAKU_AITE_NM";

    /**
     * 連絡結果です。
     */
    public static final String RENRAKU_KEKA = "A_RENRAKU_KEKA";

    /**
     * 連絡結果名称です。
     */
    public static final String RENRAKU_KEKA_NM = "A_RENRAKU_KEKA_NM";

    /**
     * 連絡日時です。
     */
    public static final String RENRAKU_DT = "A_RENRAKU_DT";

    /**
     * 連絡内容です。
     */
    public static final String RENRAKU_NAIYO = "A_RENRAKU_NAIYO";

    /**
     * 情報配信（配信日時）です。
     */
    public static final String SOUSIN_DT = "A_SOUSIN_DT";

    /**
     * 情報配信（配信手段）です。
     */
    public static final String SOSHIN_CD = "A_SOSHIN_CD";

    /**
     * 情報配信（配信手段）名称です。
     */
    public static final String SOSHIN_NM = "A_SOSHIN_Nm";

    /**
     * 情報配信（配信結果）です。
     */
    public static final String HAISNKEKA_CD = "A_HAISNKEKA_CD";

    /**
     * 連絡元(会社名)です。
     */
    public static final String TAIOU_COMP_NM = "A_TAIOU_COMP_NM";

    /**
     * 連絡元(部署)です。
     */
    public static final String TAIOU_BUMN_NM = "A_TAIOU_BUMN_NM";

    /**
     * 連絡元(担当者)です。
     */
    public static final String TAIOUMOTO_NM = "A_TAIOUMOTO_NM";

    /**
     * NG要因です。
     */
    public static final String NG_YOUIN = "A_NG_YOUIN";

    /**
     * NG要因名称です。
     */
    public static final String NG_YOUIN_NM = "A_NG_YOUIN_NM";

    /**
     * 連絡・情報配信識別CDです。
     */
    public static final String REN_HAISN_SBT = "A_REN_HAISN_SBT";

    /**
     * 自動／手動区分ＣＤです。
     */
    public static final String AUTO_KBN_CD = "A_AUTO_KBN_CD";

    /**
     * 自動／手動区分名称です。
     */
    public static final String AUTO_KBN_NM = "A_AUTO_KBN_NM";

    /**
     * 情報連絡状況です。
     */
    public static final String RENRAKU = "RENRAKU";

    /**
     * 情報配信状況です。
     */
    public static final String HAISHIN = "HAISHIN";

    /**
     * 会社コードです。
     */
    public static final String KAISYA_CD = "C_KAISYA_CD";

    /**
     * 連絡先(会社名)です。
     */
    public static final String KAISYA_NM = "C_KAISYA_NM";

    /**
     * 連絡先(部署)です。
     */
    public static final String RENRAKU_NM = "C_RENRAKU_NM";

    /**
     * 連絡先(相手名称)です。
     */
    public static final String TANTO_NM = "C_TANTO_NM";

    /**
     * 記事です。
     */
    public static final String KIJI = "C_KIJI";

    /**
     * 電話番号(会社昼間)です。
     */
    public static final String TEL1 = "C_TEL1";

    /**
     * 電話番号(会社夜間)です。
     */
    public static final String TEL2 = "C_TEL2";

    /**
     * 携帯電話です。
     */
    public static final String TEL3 = "C_TEL3";

    /**
     * 自宅電話です。
     */
    public static final String TEL4 = "C_TANTO_TEL";

    /**
     * ＦＡＸ番号です。
     */
    public static final String FAX = "C_FAX";

    /**
     * メールアドレスです。
     */
    public static final String MAIL1 = "C_MAIL1";

    /**
     * 変電所１です。
     */
    public static final String HENDEN_NM1 = "C_HENDEN_NM1";

    /**
     * 幹線１です。
     */
    public static final String KANSEN1 = "C_KANSEN1";

    /**
     * 引込柱番号１です。
     */
    public static final String HIKIKOMI_NO1 = "C_HIKIKOMI_NO1";

    /**
     * お客様番号１です。
     */
    public static final String CUSTOMER_NO1 = "C_CUSTOMER_NO1";

    /**
     * 電力契約種別１です。
     */
    public static final String DKYKSBT_CD1 = "C_DKYKSBT_CD1";

    /**
     * 電力契約種別名称１です。
     */
    public static final String DKYKSBT_NM1 = "C_DKYKSBT_NM1";

    /**
     * 契約電力１です。
     */
    public static final String KEIDENRYOKU1 = "C_KEIDENRYOKU1";

    /**
     * 引込電圧１です。
     */
    public static final String HIKIDENATU1 = "C_HIKIDENATU1";

    /**
     * 変電所２です。
     */
    public static final String HENDEN_NM2 = "C_HENDEN_NM2";

    /**
     * 幹線２です。
     */
    public static final String KANSEN2 = "C_KANSEN2";

    /**
     * 引込柱番号２です。
     */
    public static final String HIKIKOMI_NO2 = "C_HIKIKOMI_NO2";

    /**
     * お客様番号２です。
     */
    public static final String CUSTOMER_NO2 = "C_CUSTOMER_NO2";

    /**
     * 電力契約種別２です。
     */
    public static final String DKYKSBT_CD2 = "C_DKYKSBT_CD2";

    /**
     * 電力契約種別名称２です。
     */
    public static final String DKYKSBT_NM2 = "C_DKYKSBT_NM2";

    /**
     * 契約電力２です。
     */
    public static final String KEIDENRYOKU2 = "C_KEIDENRYOKU2";

    /**
     * 引込電圧２です。
     */
    public static final String HIKIDENATU2 = "C_HIKIDENATU2";

    /**
     * 停電原因です。
     */
    public static final String TIDEN_GEIN = "A_TIDEN_GEIN";

    /**
     * 停電原因CDです。
     */
    public static final String TIDEN_GEIN_CD = "A_TIDEN_GEIN_CD";

    /**
     * ブロック支店履歴ＩＤです。
     */
    public static final String SITEN_RID = "A_SITEN_RID";

    /**
     * 県域支店履歴ＩＤです。
     */
    public static final String EIGYO_RID = "A_EIGYO_RID";

    /**
     * 監視装置ＩＤです。
     */
    public static final String SOTI_ID = "A_SOTI_ID";

    /**
     * 警報識別詳細ＣＤです。
     */
    public static final String KEIHO_SIST_CD = "A_KEIHO_SIST_CD";

    /**
     * 警報種別ＣＤです。
     */
    public static final String KEIHOUSBT_CD = "A_KEIHOUSBT_CD";

    /**
     * 実行者名称
     */
    public static final String JIKKOU_NM = "A_JIKKOU_NM";

    /**
     * 連絡・情報配信履歴ＩＤ
     */
    public static final String REN_HAISN_S_ID = "A_REN_HAISN_S_ID";

    /**
     * 連絡先表示管理ＩＤ
     */
    public static final String REN_HAISN_ID = "A_REN_HAISN_ID";

    /**
     * 警報継続中フラグ
     */
    public static final String KEIZOKU_FLG = "A_KEIZOKU_FLG";

    /**
     * 電力会社連絡状態ＣＤ
     */
    public static final String REN_DEN_CD = "A_REN_DEN_CD";

    //CWK2-0343PT 追加開始
    /**
     * 警報日時識別（発生）です。
     */
    public static final String KEIHODT_HA_SBT = "A_KEIHODT_HA_SBT";
    //CWK2-0343PT 追加終了

    //CWK2-0343PT 追加開始
    /**
     * 警報日時識別（復旧）です。
     */
    public static final String KEIHODT_FU_SBT = "A_KEIHODT_FU_SBT";
    //CWK2-0343PT 追加終了

    // v2_2-18 追加開始
    /**
     * 最新発生日時です。
     */
    public static final String SAI_HAT_DAT = "A_SAI_TKEIHO_HAT_DT";

    /**
     * 最新発生日時識別です。
     */
    public static final String SAI_HAT_DAT_SBT = "A_SAI_TKEIHO_HAT_DT_SBT";

    /**
     * 最新復旧日時です。
     */
    public static final String SAI_FUK_DAT = "A_SAI_TKEIHO_FUK_DT";

    /**
     * 最新復旧日時識別です。
     */
    public static final String SAI_FUK_DAT_SBT = "A_SAI_TKEIHO_FUK_DT_SBT";
    // v2_2-18 追加終了
    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage コピーの基になるメッセージ
     */
    public EPCContactListResBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] 処理結果が異常でtrueを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理結果
     */
    public boolean isProcessResultError() {
        if (!getProcessResult().equals(ProcessResultConstants.NORMAL)) {
            return true;
        }
        return false;
    }

    /**
     * <p>[概 要] 検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 検索結果
     */
    public List getResult() {
        return result;
    }

    /**
     * <p>[概 要] 検索結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResult 検索結果
     */
    public void setResult(List newResult) {
        // 検索結果を保存
        result = newResult;

        // 取得件数を更新
        resultCount = result.size();
    }

    /**
     * <p>[概 要] 取得件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return resultCount 取得件数
     */
    public int getResultCount() {
        return resultCount;
    }

    /**
     * <p>[概 要] ヘッダ情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ヘッダ情報
     */
    public Map getHeaderInfo() {
        return headerInfo;
    }

    /**
     * <p>[概 要] ヘッダ情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHeaderInfo ビル情報
     */
    public void setHeader(Map newHeaderInfo) {
        headerInfo = newHeaderInfo;
    }

    /**
     * <p>[概 要] ビル情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル情報
     */
    public Map getBillInfo() {
        return billInfo;
    }

    /**
     * <p>[概 要] ビル情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillInfo ヘッダ情報
     */
    public void setBillInfo(Map newBillInfo) {
        billInfo = newBillInfo;
    }
}

/*
 * $Log: EPCContactListResBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

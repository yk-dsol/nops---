package jp.co.ntt_f.ops.message.cs.support.supportcontact.makercontactlist;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;

/**
 * <p>[概 要] メーカ連絡先情報取得用レスポンスBOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 俊輝
 */
public class MakerContactListResBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MakerContactListResBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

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
     * 対応基本ＩＤです。
     */
    public static final String TAIOU_ID = "A_TAIOU_ID";

    /**
     * 連絡先ＩＤです。
     */
    public static final String RENRAKU_KEY = "C_RENRAKU_KEY";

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
     * 連絡・情報配信識別CDです。
     */
    public static final String REN_HAISN_SBT = "A_REN_HAISN_SBT";

    /**
     * 自動／手動区分ＣＤです。
     */
    public static final String AUTO_KBN_CD = "A_AUTO_KBN_CD";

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
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage コピーの基になるメッセージ
     */
    public MakerContactListResBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] 処理結果が異常でtrueを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理結果
     */
    public boolean isProcessResultError() {
        if (!ProcessResultConstants.NORMAL.equals(getProcessResult())) {
            return true;
        }
        return false;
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
     * <p>[概 要] 検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 検索結果
     */
    public List getResult() {
        return result;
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
     * @param newHeaderInfo ヘッダ情報
     */
    public void setHeader(Map newHeaderInfo) {
        headerInfo = newHeaderInfo;
    }
}

/*
 * $Log: MakerContactListResBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

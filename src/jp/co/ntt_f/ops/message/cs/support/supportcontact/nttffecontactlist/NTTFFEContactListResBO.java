package jp.co.ntt_f.ops.message.cs.support.supportcontact.nttffecontactlist;

import java.util.ArrayList;
import java.util.Map;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;

/**
 * <p>[概 要] お客様連絡先一覧(設備)情報取得用レスポンスBOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 白石 昌照
 */
public class NTTFFEContactListResBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NTTFFEContactListResBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 取得件数です。
     */
    private int resultCount;

    /**
     * 検索結果レコード保持リストです。
     */
    ArrayList result = new ArrayList();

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
    public static final String KAISYA_NM = "C_KAISYA_NM";

    /**
     * 連絡先(部署)です。
     */
    public static final String RENRAKU_NM = "C_RENRAKU_NM";

    /**
     * 連絡先(担当者)です。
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
     * 電話番号(携帯)です。
     */
    public static final String TEL3 = "C_TEL3";

    /**
     * 電話番号(自宅)です。
     */
    public static final String TANTO_TEL = "C_TANTO_TEL";

    /**
     * ＦＡＸ番号です。
     */
    public static final String FAX = "C_FAX";

    /**
     * メールアドレス1です。
     */
    public static final String MAIL1 = "C_MAIL1";

    /**
     * メールアドレス2です。
     */
    public static final String MAIL2 = "C_MAIL2";

    /**
     * メールアドレス3です。
     */
    public static final String MAIL3 = "C_MAIL3";

    /**
     * 記事です。
     */
    public static final String KIJI = "C_KIJI";

    /**
     * 駆付け要請者優先順位です。
     */
    public static final String KAKETUKE_PRIORITY = "KAKETUKE";

    /**
     * その他優先順位です。
     */
    public static final String SONOTA_PRIORITY = "SONOTA";

    /**
     * 連絡結果です。
     */
    public static final String RENRAKU_KEKA = "A_RENRAKU_KEKA";

    /**
     * 連絡日時です。
     */
    public static final String RENRAKU_DT = "A_RENRAKU_DT";

    /**
     * 連絡相手名です。
     */
    public static final String RENRAKU_AITE_NM = "A_RENRAKU_AITE_NM";

    /**
     * 連絡内容です。
     */
    public static final String RENRAKU_NAIYO = "A_RENRAKU_NAIYO";

    /**
     * 相手先受領確認日時です。
     */
    public static final String AUDI_JRYO_DT = "A_AUDI_JRYO_DT";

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
     * NG要因です。
     */
    public static final String NG_YOUIN = "A_NG_YOUIN";

    /**
     * 自動／手動区分ＣＤです。
     */
    public static final String AUTO_KBN_CD = "A_AUTO_KBN_CD";

    /**
     * 連絡区分です。
     */
    public static final String RENRAKU_KBN = "RENRAKU_KBN";

    /**
     * 結果セット組織の位置です。
     */
    private int resultConst = 0;

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage  コピーの基になるメッセージ
     */
    public NTTFFEContactListResBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] 検索結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResult 検索結果
     */
    public void setResult(ArrayList newResult) {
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
    public ArrayList getResult() {
        return result;
    }

    /**
     * <p>[概 要] resultCountを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return resultCount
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

    /**
     * <p>[概 要] 結果セット位置を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 結果セット位置
     */
    public int getResultConst() {
        return resultConst;
    }

    /**
     * <p>[概 要] 結果セット位置を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResultConst 結果セット位置
     */
    public void setResultConst(int newResultConst) {
        this.resultConst = newResultConst;
    }
}

/*
 * $Log: NTTFFEContactListResBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

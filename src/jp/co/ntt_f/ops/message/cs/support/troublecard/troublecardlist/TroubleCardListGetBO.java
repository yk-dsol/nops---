package jp.co.ntt_f.ops.message.cs.support.troublecard.troublecardlist;

import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;

/**
 * <p>[概 要] 故障カード一覧情報取得ビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/06/20 CWK2-0165PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩 初版
 * @author 2006/06/20 内海 淳 CWK2-0165PT2 対応
 */
public class TroubleCardListGetBO extends AbstractSupportRequestMsgBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TroubleCardListGetBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージIDです。
     */
    public static final String MESSAGE_ID = "BF3100";

    /**
     * 対応基本IDです。
     */
    private long taiouId = NullValueConstants.LONG_NULL;

    /**
     * 監視設備IDです。
     */
    private String kansiSetubiId;

    /**
     * 対応装置種別CDです。
     */
    private int taiouSotisbtCd = NullValueConstants.INT_NULL;

    /**
     * 県域支店CDです。
     */
    private int eigyoCd = NullValueConstants.INT_NULL;

    /**
     * 検索結果レコード保持リストです。
     */
    private List result = new ArrayList();

    /**
     * 取得レコード件数です。
     */
    private int recordCount;

    /**
     * 関連済みフラグを取得するキーです。
     */
    public static final String RELATED_FLG_KEY = "RELATED_FLG";

    /**
     * 作成状況ページを取得するキーです。
     */
    public static final String CARD_END_KEY = "CARD_END_KEY";

    /**
     * SOPHIA故障カードID(レコードID)を取得するキーです。
     */
    public static final String SOPHIA_CARD_NO_KEY = "SOPHIA_CARD_NO";

    /**
     * 県域支店コードを設定するキーです。
     */
    public static final String EIGYO_CD_KEY = "EIGYO_CD";

    /**
     * カード番号を設定するキーです。
     */
    public static final String CARD_NO_KEY = "CARD_NO";
    
    /**
     * 本体フロア名称を設定するキーです。
     */
    public static final String HONTAI_FLOOR_NM_KEY = "HONTAI_FLOOR_NM";

    /**
     * 故障発生日時を設定するキーです。
     */
    public static final String HASEI_DT_KEY = "HASEI_DT";

    /**
     * 地気内容1を設定するキーです。
     */
    public static final String TIKI1_KEY = "TIKI1";

    /**
     * 地気内容2を設定するキーです。
     */
    public static final String TIKI2_KEY = "TIKI2";

    /**
     * 警報種別1を設定するキーです。
     */
    public static final String KEIHO1_KEY = "KEIHO1";

    /**
     * 警報種別2を設定するキーです。
     */
    public static final String KEIHO2_KEY = "KEIHO2";

    /**
     * 警報発生日時1を設定するキーです。
     */
    public static final String KEIHO_DT1_KEY = "KEIHO_DT1";

    /**
     * 警報発生日時2を設定するキーです。
     */
    public static final String KEIHO_DT2_KEY = "KEIHO_DT2";

    /**
     * 作成年月日を設定するキーです。
     */
    public static final String MAKE_YMD_KEY = "MAKE_YMD";

    /**
     * 発行者を設定するキーです。
     */
    public static final String HAKKOSYA_KEY = "HAKKOSYA";

    /**
     * 作成者を設定するキーです。
     */
    public static final String AUTHER_KEY = "AUTHER";

    /**
     * 故障状況内容を設定するキーです。
     */
    public static final String JYOKYO_KIJI_KEY = "JYOKYO_KIJI";

    /**
     * 本体装置名称を設定するキーです。
     */
    public static final String HONTAI_NM_KEY = "HONTAI_NM";

    /**
     * 号機を設定するキーです。
     */
    public static final String GOKI_KEY = "GOKI";

    /**
     * 内訳本体名称を設定するキーです。
     */
    public static final String UTIWAKE_NM_KEY = "UTIWAKE_NM";

    /**
     * ユニット番号を設定するキーです。
     */
    public static final String UTIWAKE_UNIT_NO_KEY = "UTIWAKE_UNIT_NO";

    /**
     * 付属構成品名称を設定するキーです。
     */
    public static final String KOUSEI_NM_KEY = "KOUSEI_NM";

    /**
     * ユニット番号を設定するキーです。
     */
    public static final String KOUSEI_UNIT_NO_KEY = "KOUSEI_UNIT_NO";

    /**
     * 発見別CDを設定するキーです。
     */
    public static final String HAKEN_CD_KEY = "HAKEN_CD";

    /**
     * 対応番号を設定するキーです。
     */
    public static final String TAIOU_NO_KEY = "TAIOU_NO";

    //CWK2-0165PT2 追加開始
    /**
     * 本体装置IDを設定するキーです。
     */
    public static final String HONTAI_ID_KEY = "HONTAI_ID";
    //CWK2-0165PT2 追加終了

    //CWK2-0165PT2 追加開始
    /**
     * 内訳本体IDを設定するキーです。
     */
    public static final String UTIWAKE_ID_KEY = "UTIWAKE_ID";
    //CWK2-0165PT2 追加終了

    //CWK2-0165PT2 追加開始
    /**
     * 構成品IDを設定するキーです。
     */
    public static final String KOSEI_ID_KEY = "KOSEI_ID";
    //CWK2-0165PT2 追加終了

    /**
     * 関連付け済み故障カードIDを保持するリストです。
     */
    private List relatedFdcList = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TroubleCardListGetBO() {
        super();
        setMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage  コピーの基になるメッセージ
     */
    public TroubleCardListGetBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
        setMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] 対応基本IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応基本ID
     */
    public long getTaiouId() {
        return taiouId;
    }

    /**
     * <p>[概 要] 対応基本IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouId 対応基本ID
     */
    public void setTaiouId(long newTaiouId) {
        taiouId = newTaiouId;
    }

    /**
     * <p>[概 要] 監視設備IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視設備ID
     */
    public String getKansiSetubiId() {
        return kansiSetubiId;
    }

    /**
     * <p>[概 要] 監視設備IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKansiSetubiId 監視設備ID
     */
    public void setKansiSetubiId(String newKansiSetubiId) {
        kansiSetubiId = newKansiSetubiId;
    }

    /**
     * <p>[概 要] 対応装置種別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応装置種別CD
     */
    public int getTaiouSotisbtCd() {
        return taiouSotisbtCd;
    }

    /**
     * <p>[概 要] 対応装置種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouSotisbtCd 対応装置種別CD
     */
    public void setTaiouSotisbtCd(int newTaiouSotisbtCd) {
        taiouSotisbtCd = newTaiouSotisbtCd;
    }

    /**
     * <p>[概 要] 県域支店CDを取得します。</p>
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
     * <p>[概 要] 検索結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResult 検索結果
     */
    public void setResult(List newResult) {
        // 検索結果を保存
        result = newResult;

        // 取得件数を更新
        recordCount = result.size();
    }

    /**
     * <p>[概 要] 取得レコード件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 取得レコード件数
     */
    public int getRecordCount() {
        return recordCount;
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
     * <p>[概 要] 関連付け済み故障カード情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 関連付け済み故障カードID
     */
    public List getRelatedFdcList() {
        return relatedFdcList;
    }

    /**
     * <p>[概 要] 関連付け済み故障カード情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRelatedFdcList 関連済み故障カードリスト
     */
    public void setRelatedFdcList(List newRelatedFdcList) {
        relatedFdcList = newRelatedFdcList;
    }
}

/*
 * $Log: TroubleCardListGetBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

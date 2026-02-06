package jp.co.ntt_f.ops.message.cs.support.troublecard.troublecardpublish;

import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;

/**
 * <p>[概 要] 関連設備FDC発行（設備選択）の要求／応答ビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩
 */
public class RelatedEquipListReqBO extends AbstractSupportRequestMsgBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RelatedEquipListReqBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージIDです。
     */
    public static final String MESSAGE_ID = "BF3101";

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
     * 本体装置IDを取得するキーです。
     */
    public static final String HONTAI_SOTI_ID_KEY = "HONTAI_SOTI_ID";

    /**
     * 本体設備名称を取得するキーです。
     */
    public static final String HONTAI_SOTI_NM_KEY = "HONTAI_SETUBI_NM";

    /**
     * 本体設備(号器)を取得するキーです。
     */
    public static final String HONTAI_SOTI_GOKI_KEY = "HONTAI_SETUBI_GOKI";

    /**
     * 本体機器品名コードを取得するキーです。
     */
    public static final String HONTAI_KIKI_CD_KEY = "HONTAI_KIKI_CD";

    /**
     * 本体フロアコードを取得するキーです。
     */
    public static final String HONTAI_FLOOR_CD_KEY = "HONTAI_FLOOR_CD";
    
    /**
     * 本体フロア名称を設定するキーです。
     */
    public static final String HONTAI_FLOOR_NM_KEY = "HONTAI_FLOOR_NM";

    /**
     * 内訳本体IDを取得するキーです。
     */
    public static final String UTI_HONTAI_ID_KEY = "UTI_HONTAI_ID";

    /**
     * 内訳本体名称を取得するキーです。
     */
    public static final String UTI_HONTAI_NM_KEY = "UTI_HONTAI_NM";

    /**
     * ユニット(内訳)を取得するキーです。
     */
    public static final String UTI_HONTAI_UNIT_KEY = "UTI_HONTAI_UNIT";

    /**
     * 内訳本体機器品名コードを取得するキーです。
     */
    public static final String UTI_HINTAI_KIKI_CD_KEY = "UTI_HONTAI_KIKI_CD";

    /**
     * 構成品情報IDを取得するキーです。
     */
    public static final String KOUSEIHIN_INFO_ID_KEY = "KOUSEIHIN_INFO_ID";

    /**
     * 構成品名称を取得するキーです。
     */
    public static final String KOUSEIHIN_NM_KEY = "KOUSEIHIN_NM";

    /**
     * ユニット(構成品)を取得するキーです。
     */
    public static final String KOUSEIHIN_UNIT_KEY = "KOUSEIHIN_UNIT";

    /**
     * 構成品機器品名コードを取得するキーです。
     */
    public static final String KOUSEIHIN_KIKI_CD_KEY = "KOUSEIHIN_KIKI_CD";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RelatedEquipListReqBO() {
        super();
        setMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] コピーコンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 対象の電文
     */
    public RelatedEquipListReqBO(AbstractCsMessage requestMessage) {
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
}

/*
 * $Log: RelatedEquipListReqBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

package jp.co.ntt_f.ops.message.cs.support.makeropen.makeropensetuplist;

import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;

/**
 * <p>[概 要] メーカ公開設定一覧情報取得BOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩
 */
public class MakerOpenSetupListBO extends AbstractSupportRequestMsgBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MakerOpenSetupListBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージIDです。
     */
    public static final String MESSAGE_ID = "BF5100";

    /**
     * 対応基本ＩＤです。
     */
    private long taiouId = NullValueConstants.LONG_NULL;

    /**
     * 取得件数です。
     */
    private int recordCount;

    /**
     * 検索結果レコード保持リストです。
     */
    private List result = new ArrayList();

    /**
     * 県域支店CDです。
     */
    private int eigyoCd;

    /**
     * フロアCD です。
     */
    private String floorCd;

    /**
     * 監視設備IDです。
     */
    private String kansiSetubiId;

    /**
     * 対応装置種別CDです。
     */
    private Integer taiouSotisbtCd;

    /**
     * 公開対象メーカレコード数です。
     */
    private String publishTargetCount;

    /**
     * メーカCDを取得するキーです。
     */
    public static final String MAKER_CD_KEY = "MAKER_CD";

    /**
     * メーカ名称を取得するキーです。
     */
    public static final String MAKER_NM_KEY = "MAKER_NM";

    /**
     * よみがなです。
     */
    public static final String KANA_KEY = "MAKER_KANA";

    /**
     * 公開状態を取得するキーです。
     */
    public static final String PUBLISH_STATE_KEY = "PUBLISH_STATE";

    /**
     * 公開済みメーカを保持するリストです。
     */
    private List puslishMakerList = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MakerOpenSetupListBO() {
        super();
        setMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage コピーの基になるメッセージ
     */
    public MakerOpenSetupListBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
        setMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] 対応装置種別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応装置種別CD
     */
    public Integer getTaiouSotisbtCd() {
        return taiouSotisbtCd;
    }

    /**
     * <p>[概 要] 対応装置種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouSotisbtCd 対応装置種別CD
     */
    public void setTaiouSotisbtCd(Integer newTaiouSotisbtCd) {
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
     * <p>[概 要] 公開対象メーカレコード数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 公開対象メーカレコード数
     */
    public String getPublishTargetCount() {
        return publishTargetCount;
    }

    /**
     * <p>[概 要] 公開対象メーカレコード数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPublishTargetCount 公開対象メーカレコード数
     */
    public void setPublishTargetCount(String newPublishTargetCount) {
        publishTargetCount = newPublishTargetCount;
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
     * <p>[概 要] 対応基本ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応基本ＩＤ
     */
    public long getTaiouId() {
        return taiouId;
    }

    /**
     * <p>[概 要] 対応基本ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouId 対応基本ＩＤ
     */
    public void setTaiouId(long newTaiouId) {
        taiouId = newTaiouId;
    }

    /**
     * <p>[概 要] 公開済みメーカを保持するリストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 関連付け済み故障カードID
     */
    public List getPuslishMakerList() {
        return puslishMakerList;
    }

    /**
     * <p>[概 要] 公開済みメーカを保持するリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPuslishMakerList 公開済みメーカリスト
     */
    public void setPuslishMakerList(List newPuslishMakerList) {
        puslishMakerList = newPuslishMakerList;
    }
}

/*
 * $Log: MakerOpenSetupListBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

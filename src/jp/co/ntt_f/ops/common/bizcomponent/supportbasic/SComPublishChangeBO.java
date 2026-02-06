package jp.co.ntt_f.ops.common.bizcomponent.supportbasic;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;

/**
 * <p>[概 要] 対応基本テーブルの情報公開種別を更新用BOです。</p>
 * <p>[詳 細] 検索条件を保持します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩
 */
public class SComPublishChangeBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComPublishChangeBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 対応基本IDです。
     */
    private long taiouId;

    /**
     * 実行後の情報公開CDを表します。
     */
    private int johoSbtFlg;

    /**
     * 処理区分です。
     */
    private int processDiv;

    /**
     * メーカ公開から呼ばれた場合
     */
    public static final int PROCESS_MAKER_OPEN = 0;

    /**
     * ＦＤＣから呼ばれた場合
     */
    public static final int PROCESS_FDC = 1;

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage  コピーの基になるメッセージ
     */
    public SComPublishChangeBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SComPublishChangeBO() {
        super();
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
     * <p>[概 要] 情報公開CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報公開CD
     */
    public int getJohoSbtFlg() {
        return johoSbtFlg;
    }

    /**
     * <p>[概 要] 情報公開CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newJohoSbtFlg 情報公開CD
     */
    public void setJohoSbtFlg(int newJohoSbtFlg) {
        johoSbtFlg = newJohoSbtFlg;
    }

    /**
     * <p>[概 要] 処理区分を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理区分
     */
    public int getProcessDiv() {
        return processDiv;
    }

    /**
     * <p>[概 要] 処理区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newProcessDiv 処理区分
     */
    public void setProcessDiv(int newProcessDiv) {
        processDiv = newProcessDiv;
    }
}

/*
 * $Log: SComPublishChangeBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

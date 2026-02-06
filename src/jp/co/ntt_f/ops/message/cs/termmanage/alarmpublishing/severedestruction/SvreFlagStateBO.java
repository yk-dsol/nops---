package jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.severedestruction;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] クライアント・サーバ間の激甚フラグ要求・応答で使用する電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2017/05/25 III-V1-5-1 変更</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 大藪 有理
 * @author 2017/05/25 田頭 翼 III-V1-5-1 変更
 * @see AbstractCsMessage
 */
public final class SvreFlagStateBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SvreFlagStateBO.java,v 1.3 2017/06/26 00:20:59 t.tagashira Exp $";

    /**
     * 激甚フラグ状態要求・応答の電文IDです。
     */
    public static final String MESSAGE_ID = "AB0023";

    /**
     * 激甚フラグです。
     */
    private int gekijinFlg = NullValueConstants.INT_NULL;

    // III-V1-5-1 追加開始
    /**
     * 運用サイトフラグです。
     */
    private int operatingSiteFlg = NullValueConstants.INT_NULL;
    // III-V1-5-1 追加終了
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SvreFlagStateBO() {
        super();
        setMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage  コピーの基になるメッセージ
     */
    public SvreFlagStateBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] 激甚フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 激甚フラグ
     */
    public int getGekijinFlg() {
        return gekijinFlg;
    }

    /**
     * <p>[概 要] 激甚フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGekijinFlg 激甚フラグ
     */
    public void setGekijinFlg(int newGekijinFlg) {
        gekijinFlg = newGekijinFlg;
    }

    /**
     * <p>[概 要] このオブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return オブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append(super.toString());
        sb.append(", gekijinFlg = ");
        sb.append(gekijinFlg);

        return new String(sb);

    }
    // III-V1-5-1 追加開始
    /**
     * <p>[概 要] 運用サイトフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運用サイトフラグ
     */
    public int getOperatingSiteFlg() {
        return operatingSiteFlg;
    }

    /**
     * <p>[概 要] 運用サイトを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOperatingSiteFlg 運用サイトフラグ
     */
    public void setOperatingSiteFlg(int newOperatingSiteFlg) {
        operatingSiteFlg = newOperatingSiteFlg;
    }
    // III-V1-5-1 追加終了
}

/*
 * $Log: SvreFlagStateBO.java,v $
 * Revision 1.3  2017/06/26 00:20:59  t.tagashira
 * 製造レビュー＿コメント票（様式）V4 - 端末接続処理関連（サーバ側）.xls No65の対応
 *
 */
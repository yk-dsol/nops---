package jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 簡易しきい値削除要求電文データクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2008/01/21 v3_2-35 新規</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/21 米谷 幸城 初版
 */
public final class KanniThrhldDelReqBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KanniThrhldDelReqBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 業務SV、端末間で使用する簡易しきい値削除要求電文メッセージIDです。
     */
    public static final String MESSAGE_ID = "BM0802";

    /**
     * 簡易しきい値管理ＩＤです。
     */
    private long kanniShikiiId = NullValueConstants.LONG_NULL;

    /**
     * 画面ＩＤです。
     */
    private String scrId = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public KanniThrhldDelReqBO() {
        super();
        setMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage  コピーの基になるメッセージ
     */
    public KanniThrhldDelReqBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] 簡易しきい値管理ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易しきい値管理ＩＤ
     */
    public long getKanniShikiiId() {
        return kanniShikiiId;
    }

    /**
     * <p>[概 要] 簡易しきい値管理ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKanniShikiiId 簡易しきい値管理ＩＤ
     */
    public void setKanniShikiiId(long newKanniShikiiId) {
        this.kanniShikiiId = newKanniShikiiId;
    }

    /**
     * <p>[概 要] 画面ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 画面ＩＤ
     */
    public String getScrId() {
        return scrId;
    }

    /**
     * <p>[概 要] 画面ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScrId 画面ＩＤ
     */
    public void setScrId(String newScrId) {
        this.scrId = newScrId;
    }

    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {

        StringBuffer sb = new StringBuffer("");
        sb.append(super.toString());
        sb.append(",");
        sb.append("kanniShikiiId = [");
        sb.append(kanniShikiiId);
        sb.append("],");
        sb.append("scrId = [");
        sb.append(scrId);
        sb.append("]");
        return sb.toString();
    }

    /**
     * <p>[概 要] 簡易しきい値削除要求電文のディープコピーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易しきい値削除要求電文
     */
    public Object clone() {

        KanniThrhldDelReqBO kanniThrhldDel = new KanniThrhldDelReqBO(this);
        kanniThrhldDel.setKanniShikiiId(this.kanniShikiiId);
        kanniThrhldDel.setScrId(this.scrId);

        return kanniThrhldDel;
    }
}

/*
 * $Log: KanniThrhldDelReqBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

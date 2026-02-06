package jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.initialloadingaction;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
// CWK2-0047SP 追加行
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 初期ロード開始通知電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/04/06 CWK2-0047SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大藪 有理
 * @author 2006/4/6 西田 淳 CWK2-0047SP 性能改善
 * @see AbstractCsMessage
 */
public final class InitialLoadingStartBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InitialLoadingStartBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 初期ロード開始通知電文の電文IDです。
     */
    public static final String MESSAGE_ID = "AB0029";

// CWK2-0047SP 追加開始
    /**
     * 個別監視フラグです。
     */
    private int kansiFlg = NullValueConstants.INT_NULL;
// CWK2-0047SP 追加終了


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public InitialLoadingStartBO() {
        super();
        setMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] 個別監視フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0047SP対応により追加。</p>
     * @return 個別監視フラグ
     */
    public int getKansiFlg() {
        return kansiFlg;
    }

    /**
     * <p>[概 要] 個別監視フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0047SP対応により追加。</p>
     * @param newKansiFlg 個別監視フラグ
     */
    public void setKansiFlg(int newKansiFlg) {
        kansiFlg = newKansiFlg;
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
// CWK2-0047SP 追加開始
        sb.append(", kansiFlg = ");
        sb.append(kansiFlg);
// CWK2-0047SP 追加終了

        return new String(sb);

    }

}

/*
 * $Log: InitialLoadingStartBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

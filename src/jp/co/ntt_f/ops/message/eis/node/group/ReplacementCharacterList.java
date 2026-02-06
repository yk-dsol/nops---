package jp.co.ntt_f.ops.message.eis.node.group;

import jp.co.ntt_f.ops.base.message.eis.IEisMessageItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractListItem;
import jp.co.ntt_f.ops.base.message.eis.items.ShortListSize;
import jp.co.ntt_f.ops.message.eis.node.items.ReplacementCharacter;

/**
 * <p>[概 要] メッセージリストを表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 笹本 雅也
 * @see AbstractListItem
 */
public final class ReplacementCharacterList extends AbstractListItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ReplacementCharacterList.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 繰返し数最大設定数です。
     */
    private static final short MAX_SIZE = (short)10;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ReplacementCharacterList() {
        super(new ShortListSize(MAX_SIZE));
    }

    /**
     * <p>[概 要] このクラスの新しいインスタンスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスの新しいインスタンス
     */
    protected AbstractListItem newInstance() {
        return new ReplacementCharacterList();
    }

    /**
     * <p>[概 要] リスト内の要素を表現する電文項目オブジェクトの
     *            ファクトリオブジェクトを返します。</p>
     * <p>[詳 細] EisListBoxの Null オブジェクトを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return リスト内の要素を表現する電文項目オブジェクトのファクトリオブジェクト
     */
    protected IEisMessageItem getListElementItemFactory() {
        return ReplacementCharacter.NULL;
    }

}

/*
 * $Log: ReplacementCharacterList.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
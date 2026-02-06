package jp.co.ntt_f.ops.message.eis.mure.group;

import jp.co.ntt_f.ops.base.message.eis.IEisMessageItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractListItem;
import jp.co.ntt_f.ops.base.message.eis.items.ShortListSize;
import jp.co.ntt_f.ops.message.eis.mure.items.GroundInfo;

/**
 * <p>[概 要] 地気情報のリストを表現する電文項目です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 */
public final class GroundInfoList extends AbstractListItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GroundInfoList.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 地気情報数の最大値です。
     */
    public static final short MAX_SIZE = (short)1152;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public GroundInfoList() {
        super(new ShortListSize(MAX_SIZE));
    }

    /**
     * <p>[概 要] このクラスの新しいインスタンスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスの新しいインスタンス
     */
    protected AbstractListItem newInstance() {
        return new GroundInfoList();
    }

    /**
     * <p>[概 要] リスト内の要素を表現する電文項目オブジェクトの
     *            ファクトリオブジェクトを返します。</p>
     * <p>[詳 細] GroundInfo の Null オブジェクトを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return リスト内の要素を表現する電文項目オブジェクトのファクトリオブジェクト
     */
    protected IEisMessageItem getListElementItemFactory() {
        return GroundInfo.NULL;
    }

}

/*
 * $Log: GroundInfoList.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

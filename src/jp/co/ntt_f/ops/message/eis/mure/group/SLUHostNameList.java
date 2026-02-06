package jp.co.ntt_f.ops.message.eis.mure.group;

import jp.co.ntt_f.ops.base.message.eis.IEisMessageItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractListItem;
import jp.co.ntt_f.ops.base.message.eis.items.ShortListSize;
// v4-01追加開始
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
//v4-01追加終了
import jp.co.ntt_f.ops.message.eis.mure.items.SLUHostName;

/**
 * <p>[概 要] Ｓ／ＬＵホスト名のリストを表現する電文項目です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2010/12/07 v4-01 変更。</p>
 * <p>Copyright(c) 2005,2010 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 * @author 2010/12/07 方 頴慧  v4-01 変更
 */
public final class SLUHostNameList extends AbstractListItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SLUHostNameList.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * Ｓ／ＬＵホスト数の最大値です。
     */
    // v4-01 変更行
    //public static final short MAX_SIZE = (short)30;
    public static final short MAX_SIZE =
        Short.parseShort(AdhocConfigMap.get(AdhocConfigMapKeys.SLU_HOSTNMLST_MAX));

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SLUHostNameList() {
        super(new ShortListSize(MAX_SIZE));
    }

    /**
     * <p>[概 要] このクラスの新しいインスタンスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスの新しいインスタンス
     */
    protected AbstractListItem newInstance() {
        return new SLUHostNameList();
    }

    /**
     * <p>[概 要] リスト内の要素を表現する電文項目オブジェクトの
     *            ファクトリオブジェクトを返します。</p>
     * <p>[詳 細] SLUHostName の Null オブジェクトを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return リスト内の要素を表現する電文項目オブジェクトのファクトリオブジェクト
     */
    protected IEisMessageItem getListElementItemFactory() {
        return SLUHostName.NULL;
    }

}

/*
 * $Log: SLUHostNameList.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

package jp.co.ntt_f.ops.message.eis.node.common;

import java.util.Arrays;
import java.util.Comparator;

import jp.co.ntt_f.ops.base.message.eis.IEisListItem;
import jp.co.ntt_f.ops.base.message.eis.IEisListSizeItem;
import jp.co.ntt_f.ops.base.message.eis.IEisMessageItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractListItem;

/**
 * <p>[概 要] 警報情報用のリストを表現する電文項目です。</p>
 * <p>[詳 細] 警報情報用として使用するリストの抽象クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 */
public abstract class AbstractAlarmInfoList extends AbstractListItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractAlarmInfoList.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected AbstractAlarmInfoList() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param listSize 繰り返し数を表現する電文項目オブジェクト
     */
    protected AbstractAlarmInfoList(IEisListSizeItem listSize) {
        super(listSize);
    }


    /**
     * <p>[概 要] 指定されたコンパレータが示す順序に従って、指定されたリストをソートします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param list ソートされるリスト
     * @param comparator リストの順序を決定するコンパレータ
     */
    public final void sort(IEisListItem list, Comparator comparator) {

        int listSize = list.size();
        Object[] aobj = new Object[listSize];

        for (int i = 0; i < aobj.length; i++) {
            aobj[i] = list.get(i);
        }
        Arrays.sort(aobj, comparator);
        Object temp;

        for (int i = 0; i < aobj.length; i++) {
            temp = list.set(i, (IEisMessageItem)aobj[i]);
        }

    }
}


/*
 * $Log: AbstractAlarmInfoList.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

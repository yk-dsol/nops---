package jp.co.ntt_f.ops.message.eis.node.group;

import java.io.ByteArrayInputStream;

import jp.co.ntt_f.ops.base.message.eis.IEisListSizeItem;
import jp.co.ntt_f.ops.base.message.eis.IEisMessageItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractListItem;
import jp.co.ntt_f.ops.base.message.eis.items.ShortListSize;
import jp.co.ntt_f.ops.message.eis.node.common.AbstractAlarmInfoList;
import jp.co.ntt_f.ops.message.eis.node.common.util.GetMsgInstance;
import jp.co.ntt_f.ops.message.eis.node.items.MsgKind;

/**
 * <p>[概 要] 警報情報のリストを表現する電文項目です。</p>
 * <p>[詳 細] AlarminfoListに格納される要素は、必ず先頭２バイトの領域に、
 *            電文種別項目オブジェクトを持たなくてはいけません。<br>
 *            また、AbstractAlarmInfoGroupを継承したサブクラスでなければなりません。
 * </p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 */
public final class AlarmInfoList extends AbstractAlarmInfoList {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmInfoList.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 警報情報数の最大値です。
     */
    public static final short MAX_SIZE = Short.MAX_VALUE;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AlarmInfoList() {
        this(new ShortListSize(MAX_SIZE));
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 繰り返し数を表現する電文項目オブジェクトを指定してインスタンスを
     *            初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param listSize 繰り返し数を表現する電文項目オブジェクト
     * @throws IllegalArgumentException listSize が null の場合
     */
    public AlarmInfoList(IEisListSizeItem listSize) {
        super(listSize);
    }


    /**
     * <p>[概 要] このクラスの新しいインスタンスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスの新しいインスタンス
     */
    protected AbstractListItem newInstance() {
        return new AlarmInfoList();
    }

    /**
     * <p>[概 要] 当クラスでは、使用しません。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return null
     */
    protected IEisMessageItem getListElementItemFactory() {
        return null;
    }

    /**
     * <p>[概 要] 入力ストリームの内容からサブクラスのインスタンスを生成します。</p>
     * <p>[詳 細] (以下を参照)
     * <ol type="1">
     * <li>リスト内の要素の先頭2バイトで格納されてる電文種別によってサブクラスを選択し
     *     新しいインスタンスを生成します。</li>
     * <li>サブクラスの新しいインスタンス上で、リスト内の要素数を表現する電文項目
     *     オブジェクトの新しいインスタンスを生成します。
     *     インスタンスの生成は電文項目オブジェクトの createItem メソッドによって
     *     行われるため、生成されたインスタンスには入力ストリームから読み込んだ
     *     リスト内の要素数が設定されています。</li>
     * <li>上記で取得したリスト内の要素数について、リスト内の要素を表現する電文項目
     *     オブジェクトの新しいインスタンスを繰り返し生成します。
     *     インスタンスの生成は電文項目オブジェクトの createItem メソッドによって
     *     行われるため、生成されたインスタンスには入力ストリームから読み込んだ
     *     リスト内の要素の内部状態が設定されています。</li>
     * <li>サブクラスの新しいインスタンス上のインスタンスフィールドに設定されている
     *     オブジェクトへの参照を、このメソッドで生成したオブジェクトへの参照に
     *     更新します。</li>
     * </ol>
     * <p>[備 考] サブクラスでは以下のメソッドをオーバーライドして適切な処理を
     *            実装する必要があります。詳細についてはクラス説明、および
     *            以下のメソッドのメソッド説明を参照して下さい。</p>
     * <ol type="1">
     * <li>newInstance</li>
     * <li>getListElementItemFactory</li>
     * </ol>
     * @param in 入力ストリーム
     * @return サブクラスの新しいインスタンス
     * @throws IndexOutOfBoundsException リストの要素数が負の値、または最大値を超えている場合
     */
    public IEisMessageItem createItem(ByteArrayInputStream in) {

        // リストサイズ（情報数）取得
        ShortListSize listSize = new ShortListSize();
        IEisListSizeItem newListSize = (IEisListSizeItem)listSize.createItem(in);

        int size = newListSize.getSize();
        int maxSize = newListSize.getMaxSize();

        if ((size < 0) || (size > maxSize)) {
            throw new IndexOutOfBoundsException(
                "Invalid size : " + String.valueOf(size));
        }

        AbstractListItem newItem = newInstance();

        for (int i = 0; i < size; i++) {

            in.mark(2);
            // 電文種別を取得し電文によってFactoryオブジェクトを取得する。
            MsgKind msgKind = (MsgKind)MsgKind.NULL.createItem(in);
            in.reset();

            // 電文種別より、該当するオブジェクトを取得する。
            IEisMessageItem elementItemFactory = GetMsgInstance.getInstance(msgKind);

            // FactoryオブジェクトのcreateItemメソットの実行
            newItem.add(elementItemFactory.createItem(in));
        }

        return newItem;

    }

}

/*
 * $Log: AlarmInfoList.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

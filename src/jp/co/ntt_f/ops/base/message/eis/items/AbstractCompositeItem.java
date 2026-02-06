package jp.co.ntt_f.ops.base.message.eis.items;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import jp.co.ntt_f.ops.base.message.eis.IEisMessageItem;
import jp.co.ntt_f.ops.base.message.eis.IValidatable;

/**
 * <p>[概 要] 電文項目を集約した電文項目を表現するクラスの骨格実装です。</p>
 * <p>[詳 細] (以下を参照)</p>
 * <ol type="1">
 * <li>共通情報のような任意の電文項目を集約した電文項目を表現するクラスの
 *     骨格実装です。</li>
 * <li>電文項目の値については集約している個々の電文項目に保持されるため、
 *     このクラスでは内部状態の保持は特に行いません。</li>
 * <li>このクラスでは入力ストリームの内容からのインスタンスの生成と、
 *     出力ストリームへのインスタンスの内容の出力についての骨格実装を
 *     提供します。</li>
 * </ol>
 * <p><b>フォーマット情報について</b></p>
 * <ol type="1">
 * <li>このクラスではある電文項目がどのような電文項目を集約しているのかに
 *     関する情報をフォーマット情報と定義しています。</li>
 * <li>フォーマット情報はサブクラスが定義する電文項目オブジェクトの配列です。
 *     配列にはサブクラスに含まれる全ての電文項目オブジェクトへの参照が設定
 *     されていなければなりません。</li>
 * </ol>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public abstract class AbstractCompositeItem implements IEisMessageItem, IValidatable {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractCompositeItem.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected AbstractCompositeItem() {
    }

    /**
     * <p>[概 要] 入力ストリームの内容からサブクラスのインスタンスを生成します。</p>
     * <p>[詳 細] (以下を参照)
     * <ol type="1">
     * <li>サブクラスの新しいインスタンスを生成します。</li>
     * <li>上記で生成したインスタンスからフォーマット情報を取得します。</li>
     * <li>フォーマット情報に定義された個々の電文項目オブジェクト全てについて
     *     createItem メソッドを実行します。これによって個々の電文項目オブジェクトの
     *     新しいインスタンスが生成されます。</li>
     * <li>上記で生成した個々の電文項目オブジェクトのインスタンスを指定して
     *     updateItemReferences メソッドを実行します。</li>
     * </ol>
     * <p>[備 考] サブクラスでは以下のメソッドをオーバーライドして適切な処理を
     *            実装する必要があります。詳細についてはクラス説明、および
     *            以下のメソッドのメソッド説明を参照して下さい。</p>
     * <ol type="1">
     * <li>newInstance</li>
     * <li>getFormat</li>
     * <li>updateItemReferences</li>
     * </ol>
     * @param in 入力ストリーム
     * @return サブクラスの新しいインスタンス
     */
    public IEisMessageItem createItem(ByteArrayInputStream in) {

        AbstractCompositeItem item = newInstance();

        IEisMessageItem[] format = item.getFormat();

        int size = format.length;
        IEisMessageItem[] items = new IEisMessageItem[size];

        for (int i = 0; i < size; i++) {
            items[i] = format[i].createItem(in);
        }

        item.updateItemReferences(items);

        return item;

    }

    /**
     * <p>[概 要] 出力ストリームへ電文項目の内容を出力します。</p>
     * <p>[詳 細] この電文項目オブジェクトのフォーマット情報に従って、
     *            個々の電文項目オブジェクトの内容を出力ストリームへ出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param out 出力ストリーム
     */
    public void writeItem(ByteArrayOutputStream out) {

        IEisMessageItem[] format = getFormat();

        for (int i = 0; i < format.length; i++) {
            format[i].writeItem(out);
        }

    }

    /**
     * <p>[概 要] この電文項目オブジェクトの妥当性を検証します。</p>
     * <p>[詳 細] フォーマット情報に基づいて、検証可能な全ての電文項目に対する
     *            妥当性の検証を行い、その結果を返します。</p>
     * <p>[備 考] 全ての電文項目が検証不可能な場合は true を返します。</p>
     * @return 正しい電文項目なら true、そうでなければ false
     */
    public boolean isValid() {

        IEisMessageItem[] items = getFormat();
        int length = items.length;

        for (int i = 0; i < length; i++) {
            if (items[i] instanceof IValidatable) {
                if (!((IValidatable)items[i]).isValid()) {
                    return false;
                }
            }
        }

        return true;

    }

    /**
     * <p>[概 要] サブクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 入力ストリームの内容からインスタンスを生成する際に実行されます。
     *            サブクラスはこのメソッドをオーバーライドして自分自身の新しい
     *            インスタンスを返さなければなりません。</p>
     * <p>[備 考] サブクラスは特に意味がない限り this 参照を返さないよう
     *            実装して下さい。</p>
     * @return サブクラスのインスタンス
     */
    protected abstract AbstractCompositeItem newInstance();

    /**
     * <p>[概 要] この電文項目オブジェクトのフォーマット情報を生成します。</p>
     * <p>[詳 細] クラス説明を参照して下さい。</p>
     * <p>[備 考] 特にありません。</p>
     * @return この電文項目オブジェクトのフォーマット情報
     */
    protected abstract IEisMessageItem[] getFormat();

    /**
     * <p>[概 要] フォーマット情報に従って生成された電文項目オブジェクトの参照を
     *            更新します。</p>
     * <p>[詳 細] サブクラスはこのメソッドをオーバーライドして、サブクラスの
     *            フィールドに設定されている電文項目オブジェクトへの参照を、
     *            新しく生成された電文項目オブジェクトへの参照に更新するよう
     *            実装しなければなりません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param items 新しく生成された電文項目オブジェクトの配列
     */
    protected abstract void updateItemReferences(IEisMessageItem[] items);

}

/*
 * $Log: AbstractCompositeItem.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

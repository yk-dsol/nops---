package jp.co.ntt_f.ops.base.message.eis;

/**
 * <p>[概 要] リスト内の要素数を表現する電文項目を記述するためのインターフェースです。</p>
 * <p>[詳 細] サーバ・EIS 間通信機能で使用される電文内の電文項目のうち、リスト内の
 *            要素数を表現する電文項目を記述するためのインターフェースです。</p>
 * <p>[備 考] (以下を参照)</p>
 * <ol type="1">
 * <li>このインターフェースは IEisMessageItem を拡張し、リスト内の要素数を表現する上で
 *     必要となるいくつかのメソッドを追加しています。</li>
 * <li>実際にこのインターフェースを実装する電文項目は、電文内の繰り返し項目に対応する
 *     繰り返し数となります。</li>
 * </ol>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public interface IEisListSizeItem extends IEisMessageItem {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IEisListSizeItem.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] リスト内の要素数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return リスト内の要素数のサイズ
     */
    int getSize();

    /**
     * <p>[概 要] リスト内の要素数の最大値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return リスト内の要素数の最大値
     */
    int getMaxSize();

    /**
     * <p>[概 要] リスト内の要素数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSize リスト内の要素数
     */
    void setSize(int newSize);

}

/*
 * $Log: IEisListSizeItem.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

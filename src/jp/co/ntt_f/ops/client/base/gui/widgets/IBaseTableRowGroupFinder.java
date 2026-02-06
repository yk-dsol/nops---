package jp.co.ntt_f.ops.client.base.gui.widgets;

/**
 * <p>[概 要] 行グループの抽出条件を記述するためのインターフェースです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public interface IBaseTableRowGroupFinder {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IBaseTableRowGroupFinder.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] 行グループが抽出条件に一致するかどうかを返します。</p>
     * <p>[詳 細] 指定された行グループがこのメソッドに実装された抽出条件に
     *            一致するかどうかを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowGroup 行グループ
     * @return 抽出条件に一致する場合は true、そうでなければ false
     */
    boolean isTargetRowGroup(IBaseTableRowGroup rowGroup);

}

/*
 * $Log: IBaseTableRowGroupFinder.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

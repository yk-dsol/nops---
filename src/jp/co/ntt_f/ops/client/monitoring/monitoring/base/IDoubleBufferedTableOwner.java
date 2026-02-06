package jp.co.ntt_f.ops.client.monitoring.monitoring.base;

import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;

/**
 * <p>[概 要] ダブルバッファリングされたテーブルの所有者であることを宣言するための
 *            インターフェースです。</p>
 * <p>[詳 細] このインターフェースは画面 (Frame) の新たな性質となる (画面に追加される)
 *            インターフェースであり、ダブルバッファリングされたテーブルを所有する画面が
 *            提供すべきヘルパーメソッドを定義しています。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西村 正英
 */
public interface IDoubleBufferedTableOwner {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IDoubleBufferedTableOwner.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] 現在画面に表示されているテーブルを返します。</p>
     * <p>[詳 細] ダブルバッファリングされたテーブルのうち、このメソッドが呼び出された
     *            時点で画面に表示されているテーブルを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 現在画面に表示されているテーブル
     */
    BaseTable getVisibleTable();

}

/*
 * $Log: IDoubleBufferedTableOwner.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
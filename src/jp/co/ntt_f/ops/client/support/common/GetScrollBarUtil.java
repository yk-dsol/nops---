package jp.co.ntt_f.ops.client.support.common;

import javax.swing.JScrollBar;

import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;

/**
 * <p>[概 要] 汎用テーブルよりスクロールバー位置の取得と設定を行います。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 崇夫
 */
public class GetScrollBarUtil {

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public GetScrollBarUtil() {
    }


    /**
     * <p>[概 要] 引数１のテーブルの横スクロールバーの位置が同じくなる
     * 　　　　　 引数２のテーブルを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param destTable 横スクロールバーの位置取得元テーブル
     * @param srcTable 横スクロールバーの位置設定先テーブル
     * @return 横スクロールバーの位置を設定したテーブル
     */
    public static BaseTable getScrollBarAsEqualsPosition(BaseTable destTable, BaseTable srcTable) {

        JScrollBar dstSB = destTable.getHorizSB();
        JScrollBar srcSB = srcTable.getHorizSB();
        // スクロールバーの位置情報を取得し、設定する
        srcSB.setValue(dstSB.getValue());
        // スクロールバーをテーブルに設定する
        srcTable.setHorizSB(srcSB);

        return srcTable;
    }
}

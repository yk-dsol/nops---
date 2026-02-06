package jp.co.ntt_f.ops.client.base.gui.widgets.basejtable;


import javax.swing.border.Border;

/**
 * <p>[概 要] 汎用JTableで利用するボーダ一覧です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] 2007/12/21 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/21　方 頴慧 初版
 */
public class JTableCellBorderFactory {

    /**
     * 履歴情報格納変数です。
     */
   private static final String rcsid  = "$Id: JTableCellBorderFactory.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 　テーブルのディフォトボーダー
     */
    public static final Border CellDefault = new JTableCellDefalutBorder();

    /**
     * 　テーブルの右ボーダー
     */
    public static final Border CellRightNoneBorder = new JTableCellRightNoneBorder();

    /**
     * 　テーブルのヘッダーボーダー
     */
    public static final Border HeaderDefault = new JTableHeaderDefalutBorder();

    /**
     * 　テーブルのヘッダー左ボーダー
     */
    public static final Border HeaderLeftNone = new JTableHeaderLeftNoneBorder();

    /**
     * 　テーブルのヘッダー右ボーダー
     */
    public static final Border HeaderRightNone = new JTableHeaderRightNoneBorder();



}
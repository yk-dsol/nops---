package jp.co.ntt_f.ops.client.base.gui.widgets;

import java.awt.Font;
import javax.swing.UIManager;
import com.klg.jclass.table.CellStyleModel;
import com.klg.jclass.table.JCCellStyle;

/**
 * <p>[概 要] 汎用テーブルセルスタイルです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考]
 * <pre>    super.font = new Font("Dialog", 0, 12);</pre>
 * を
 * <pre>    super.font = (Font) UIManager.get("Table.font"); </pre>
 * の値に設定しています。
 * セルスタイルに UI の概念がなかったので UIManager より Font を取得するよう拡張したクラスです。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, JClass 6.3</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @see jp.co.ntt_f.ops.client.base.control.ClientUIInitFin
 */
public class BaseCellStyle extends JCCellStyle {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BaseCellStyle.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public BaseCellStyle() {

        super();
        init();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param cellStyleModel セルスタイルモデル
     */
    protected BaseCellStyle(CellStyleModel cellStyleModel) {

        super(cellStyleModel);
        init();
    }

    /**
     * <p>[概 要] 初期設定を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void init() {

        super.font = (Font) UIManager.get("Table.font");
        super.setBackground(null);
        super.setForeground(null);
        super.setEditable(false);
        super.setCellBorder(null);
    }
}

/*
 * $Log: BaseCellStyle.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
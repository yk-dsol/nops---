package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common;

import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBoxItem;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 発生状況一覧用（フィルタ）画面ドロップダウンリスト（コンボボックス）の項目（アイテム）です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 */
public final class GenSttnListFilterComboBoxItem extends BaseComboBoxItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GenSttnListFilterComboBoxItem.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * コードです。
     */
    private int intCode = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param view 名称
     * @param newIntCode コード
     */
    public GenSttnListFilterComboBoxItem(String view, int newIntCode) {

        super(view);
        intCode = newIntCode;
    }

    /**
     * <p>[概 要] コードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return コード
     */
    public int getIntCode() {

        return intCode;
    }
}

/*
 * $Log: GenSttnListFilterComboBoxItem.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
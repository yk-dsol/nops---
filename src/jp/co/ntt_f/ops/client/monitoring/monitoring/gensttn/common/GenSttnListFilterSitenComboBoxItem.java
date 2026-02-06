package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common;

import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBoxItem;
import jp.co.ntt_f.ops.message.cs.monitoring.gensttn.gensttnlist.SitenListBO;


/**
 * <p>[概 要] 発生状況一覧用（フィルタ）画面ドロップダウンリスト（コンボボックス）の項目（アイテム）です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 */
final class GenSttnListFilterSitenComboBoxItem extends BaseComboBoxItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GenSttnListFilterSitenComboBoxItem.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * ブロック支店リスト情報です。
     */
    private SitenListBO sitenListBO;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenListBO ブロック支店リスト情報
     */
    public GenSttnListFilterSitenComboBoxItem(SitenListBO newSitenListBO) {

        super("");
        this.sitenListBO = newSitenListBO;
        if (this.sitenListBO != null) {
            super.view = sitenListBO.getSitenNm();
        }
    }


    /**
     * <p>[概 要] ブロック支店リスト情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店リスト情報
     */
    public SitenListBO getSitenListBO() {

        return sitenListBO;
    }
}

/*
 * $Log: GenSttnListFilterSitenComboBoxItem.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
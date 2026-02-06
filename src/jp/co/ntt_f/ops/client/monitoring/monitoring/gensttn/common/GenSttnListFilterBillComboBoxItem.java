package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common;

import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBoxItem;
import jp.co.ntt_f.ops.message.cs.monitoring.gensttn.gensttnlist.BilListBO;
import jp.co.ntt_f.ops.message.cs.monitoring.gensttn.gensttnlist.ServcntListBO;


/**
 * <p>[概 要] 発生状況一覧用（フィルタ）画面ドロップダウンリスト（コンボボックス）の項目（アイテム）です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 */
public final class GenSttnListFilterBillComboBoxItem extends BaseComboBoxItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GenSttnListFilterBillComboBoxItem.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * ビルリスト情報です。
     */
    private BilListBO bilListBO;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBilListBO ビルリスト情報
     */
    public GenSttnListFilterBillComboBoxItem(BilListBO newBilListBO) {

        super("");
        this.bilListBO = newBilListBO;
        if (this.bilListBO != null) {
            super.view = bilListBO.getBillNm();
        }
    }


    /**
     * <p>[概 要] ビルリスト情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルリスト情報
     */
    public BilListBO getBilListBO() {

        return bilListBO;
    }

    /**
     * <p>[概 要] フィルタリング機能で判定して結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param obj フィルタ
     * @return フィルタ判定結果
     */
    protected boolean isAgreement(Object obj) {

        if (obj == null) {
            return false;
        }

        if (bilListBO == null) {
            return true;
        }

        ServcntListBO selection = (ServcntListBO) obj;

        // ブロック支店CDが一致しないものは非表示
        if (selection.getSitenCd() != bilListBO.getSitenCd()) {
            return false;
        }
        // 県域支店CDが一致しないものは非表示
        if (selection.getEigyoCd() != bilListBO.getEigyoCd()) {
            return false;
        }
        // サービスセンタCDが一致しないものは非表示
        if (selection.getScCd() != bilListBO.getScCd()) {
            return false;
        }
        return true;
    }
}

/*
 * $Log: GenSttnListFilterBillComboBoxItem.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
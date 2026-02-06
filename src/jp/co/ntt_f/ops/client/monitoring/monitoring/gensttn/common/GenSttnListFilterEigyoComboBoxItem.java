package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common;

import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBoxItem;
import jp.co.ntt_f.ops.message.cs.monitoring.gensttn.gensttnlist.PreregiListBO;


/**
 * <p>[概 要] 発生状況一覧用（フィルタ）画面ドロップダウンリスト（コンボボックス）の項目（アイテム）です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 */
public final class GenSttnListFilterEigyoComboBoxItem extends BaseComboBoxItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GenSttnListFilterEigyoComboBoxItem.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 県域リスト情報です。
     */
    private PreregiListBO preregiListBO;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPreregiListBO 県域リスト情報
     */
    public GenSttnListFilterEigyoComboBoxItem(PreregiListBO newPreregiListBO) {

        super("");
        this.preregiListBO = newPreregiListBO;
        if (this.preregiListBO != null) {
            super.view = preregiListBO.getEigyoNm();
        }
    }


    /**
     * <p>[概 要] 収容装置・号器リスト情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 収容装置・号器リスト情報
     */
    public PreregiListBO getPreregiListBO() {

        return preregiListBO;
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

        if (preregiListBO == null) {
            return true;
        }

        String str = (String) obj;
        int selection = Integer.parseInt(str);

        // ブロック支店CDが一致しないものは非表示
        if (selection != preregiListBO.getSitenCd()) {
            return false;
        }
        return true;
    }
}

/*
 * $Log: GenSttnListFilterEigyoComboBoxItem.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
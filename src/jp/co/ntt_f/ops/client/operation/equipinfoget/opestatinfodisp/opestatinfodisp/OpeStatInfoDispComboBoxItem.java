package jp.co.ntt_f.ops.client.operation.equipinfoget.opestatinfodisp.opestatinfodisp;

import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBoxItem;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp.OpeStatInfoItem;


/**
 * <p>[概 要] 運転状態情報表示画面の運転状態情報項目コンボボックスのアイテムです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, JClass 6.3</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 */
public final class OpeStatInfoDispComboBoxItem extends BaseComboBoxItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatInfoDispComboBoxItem.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 運転状態情報項目です。
     */
    private OpeStatInfoItem opeStatInfoItem;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpeStatInfoItem 運転状態情報項目
     */
    public OpeStatInfoDispComboBoxItem(OpeStatInfoItem newOpeStatInfoItem) {

        super(null);

        super.view = createOpeStatInfoItemText(newOpeStatInfoItem);

        this.opeStatInfoItem = newOpeStatInfoItem;
    }


    /**
     * <p>[概 要] 運転状態情報項目を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態情報項目
     */
    public OpeStatInfoItem getOpeStatInfoItem() {

        return opeStatInfoItem;
    }


    /**
     * <p>[概 要] 運転状態情報項目コンボボックスに表示させるテキストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpeStatInfoItem 運転状態情報項目
     * @return 運転状態情報項目コンボボックスに表示させるテキスト
     */
    private static String createOpeStatInfoItemText(
                        OpeStatInfoItem newOpeStatInfoItem) {

        return newOpeStatInfoItem.getSknkomokuNm();
    }


    /**
     * <p>[概 要] この運転状態情報項目コンボボックスのアイテムの処理番号と
     *            引数の処理番号が等しいかどうかを判定します。</p>
     * <p>[詳 細] この判定で等しい場合は true、そうでない場合は false を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param shoriNo 処理番号
     * @return 等しい場合は true
     */
    public boolean equalOpeStatInfoItemStat(String shoriNo) {

        if (opeStatInfoItem.getShoriNo() == null && shoriNo == null) {
            return true;
        }
        if (opeStatInfoItem.getShoriNo() == null || shoriNo == null) {
            return false;
        }
        if (opeStatInfoItem.getShoriNo().equals(shoriNo)) {
            return true;
        }

        return false;
    }
}

/*
 * $Log: OpeStatInfoDispComboBoxItem.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
package jp.co.ntt_f.ops.client.monitoring.monitoring.base;

import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableDataModel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRowGroup;

/**
 * <p>[概 要] 監視業務で使用する行グループの骨格実装です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 武藤 達彦
 */
public abstract class AbstractMonitoringRowGroup extends BaseTableRowGroup {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractMonitoringRowGroup.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newColumnSize 列サイズ
     */
    protected AbstractMonitoringRowGroup(int newColumnSize) {
        super(newColumnSize);
    }

    /**
     * <p>[概 要] この行グループが所属している汎用テーブルデータモデルを返します。</p>
     * <p>[詳 細] null のみ返します。使用しないで下さい。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 汎用テーブルデータモデル
     * @deprecated このメソッドは使用出来ません
     */
    public BaseTableDataModel getBaseTableDataModel() {

        return null;
    }

    /**
     * <p>[概 要] 汎用テーブルデータモデルを設定します。</p>
     * <p>[詳 細] 何も設定しません。使用しないで下さい。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBaseTableDataModel 汎用テーブルデータモデル
     * @deprecated このメソッドは使用出来ません
     */
    public void setBaseTableDataModel(BaseTableDataModel newBaseTableDataModel) {
    }
}

/*
 * $Log: AbstractMonitoringRowGroup.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

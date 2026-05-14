package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.jtable;


//IV-V1-2-1 変更行
//import jp.co.ntt_f.ops.client.monitoring.monitoring.base.AbstractMonitoringRowGroup;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.jtable.AbstractMonitoringRowGroup;
//IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.AbstractGenSttnListAlarmInfo;
/**
 * <p>[概 要] 発生状況一覧機能で使用する行グループの骨格実装です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JDK21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2026/02/20 IV-V1-2-1 変更。</p>
 * <p>Copyright(c) 2005, 2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 武藤 達彦
 * @author 2026/02/20 申 晙燮 IV-V1-2-1 変更
 */
public abstract class AbstractGenSttnListRowGroup extends AbstractMonitoringRowGroup {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractGenSttnListRowGroup.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * この行グループのフィルタ状態フラグ。
     * 初期値はfalse(表示状態)です。
     * true : フィルタ状態、false : フィルタ解除状態
     */
    private boolean rowGroupFilterFlg = false;

    /**
     * 発生計測値情報表示フラグ。
     * 初期値はtrue(表示状態)です。
     * true : 表示状態、false : 非表示状態
     */
    private boolean genMeasValInfoFlg = true;

    /**
     * ビルセルの表示・非表示フラグです。
     * 初期値はtrue(表示状態)です。
     * true : 表示状態、false : 非表示状態
     */
    private boolean cellBillFlag = true;

    /**
     * 設備セルの表示・非表示フラグです。
     * 初期値はtrue(表示状態)です。
     * true : 表示状態、false : 非表示状態
     */
    private boolean cellEquipFlag = true;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newColumnSize 列サイズ
     */
    protected AbstractGenSttnListRowGroup(int newColumnSize) {
        super(newColumnSize);
    }

    /**
     * <p>[概 要] この行グループに紐付く警報情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報情報
     */
    public abstract AbstractGenSttnListAlarmInfo getAlarmInfo();

    /**
     * <p>[概 要] 行グループフィルタ状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 行グループフィルタ状態
     */
    public boolean getRowGroupFilterFlg() {
        return this.rowGroupFilterFlg;
    }

    /**
     * <p>[概 要] 行グループフィルタ状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRowGroupFilterFlg 行グループフィルタ状態
     */
    public void setRowGroupFilterFlg(boolean newRowGroupFilterFlg) {
        this.rowGroupFilterFlg = newRowGroupFilterFlg;
    }

    /**
     * <p>[概 要] 発生計測値情報表示フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生計測値情報表示フラグ
     */
    public boolean getGenMeasValInfoFlg() {
        return this.genMeasValInfoFlg;
    }

    /**
     * <p>[概 要] 発生計測値情報表示フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenMeasValInfoFlg 発生計測値情報表示フラグ
     */
    public void setGenMeasValInfoFlg(boolean newGenMeasValInfoFlg) {
        this.genMeasValInfoFlg = newGenMeasValInfoFlg;
    }

    /**
     * <p>[概 要] ビルセルの表示・非表示フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルセルの表示・非表示フラグ
     */
    public boolean getCellBillFlag() {
        return this.cellBillFlag;
    }

    /**
     * <p>[概 要] ビルセルの表示・非表示フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCellBillFlag cellBillFlag ビルセルの表示・非表示フラグ
     */
    public void setCellBillFlag(boolean newCellBillFlag) {
        this.cellBillFlag = newCellBillFlag;
    }

    /**
     * <p>[概 要] 設備セルの表示・非表示フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備セルの表示・非表示フラグ
     */
    public boolean getCellEquipFlag() {
        return this.cellEquipFlag;
    }

    /**
     * <p>[概 要] 設備セルの表示・非表示フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCellEquipFlag 設備セルの表示・非表示フラグ
     */
    public void setCellEquipFlag(boolean newCellEquipFlag) {
        this.cellEquipFlag = newCellEquipFlag;
    }
}

/*
 * $Log: AbstractGenSttnListRowGroup.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
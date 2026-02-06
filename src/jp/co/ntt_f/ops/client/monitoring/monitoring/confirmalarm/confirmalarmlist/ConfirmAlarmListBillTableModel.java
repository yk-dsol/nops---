package jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmlist;


import javax.swing.table.AbstractTableModel;
import java.util.List;
import java.util.ArrayList;

/**
 * <p>[概 要] 未確認ビルリストデータモデルです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/12/25 v2_2-02 新規。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/12/25 方頴慧 初版
 */

public class ConfirmAlarmListBillTableModel extends AbstractTableModel{
    
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ConfirmAlarmListBillTableModel.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";
    
    /**
     * 未確認ビルリストです。
     */    
    private List unconfirmBillList;
    
    /**
     * カラムヘッダです。
     */
    private String[] columnNames;
        
    /**
     * <p>[概 要] 未確認ビル処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newColumnNames カラム名称
     * @param i カラムヘッダの行目
     */

    ConfirmAlarmListBillTableModel(String[] newColumnNames,int i){
        
        columnNames = newColumnNames;
        unconfirmBillList = new ArrayList();

    }
    /**
     * <p>[概 要] 未確認ビル処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param i 返回行目
     * @return  該行目未確認ビルリスト返回
     */
    
    public Object getAlarmInfo(int i){
    	return unconfirmBillList.get(i);
    }
    /**
     * <p>[概 要] 未確認ビル数を返回。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  未確認ビル数を返回
     */
   
    public int getRowCount(){
        return unconfirmBillList.size();
    }
    /**
     * <p>[概 要] 未確認ビルカラム数を返回。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return　1
     * 
     */

    public int getColumnCount() {
        return 1;
    }
    
    /**
     * <p>[概 要] カラム名称を返回。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param i カラム名称行目
     * @return カラム名称
     * 
     */
    public String getColumnName(int i){
        return columnNames[i];
    }
    /**
     * <p>[概 要] 未確認ビルカラム名称を返回。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param row
     * @param col
     * @return 未確認ビルカラム名称
     * 
     */

    public Object getValueAt( int row, int col ) {
        return unconfirmBillList.get(row);
    }

    /**
     * <p>[概 要] ビル追加。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param obj 追加オブジェクト
     * 
     */

    public void addRow(Object obj){
        unconfirmBillList.add(obj);
    }
    
    /**
     * <p>[概 要]  List化(並び替えなどで必要)。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 未確認ビルリスト
     * 
     */
    
    public List getList(){
        
        return unconfirmBillList;
    }
    
    /**
     * <p>[概 要] ビルList初期化。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newList
     */
    
    public void initList(List newList){
        
        unconfirmBillList.clear();
        if (newList != null) {
        	unconfirmBillList.addAll(newList);
        }
    }
   

}

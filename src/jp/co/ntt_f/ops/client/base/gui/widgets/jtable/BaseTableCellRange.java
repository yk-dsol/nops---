package jp.co.ntt_f.ops.client.base.gui.widgets.jtable;

public class BaseTableCellRange {
    
    public int start_row;
    public int start_column;
    public int end_row;
    public int end_column;
    
    
    public BaseTableCellRange(int startX, int startY, int endX, int endY) {
        
        start_row = startX;
        start_column = startY;
        end_row = endX;
        end_column = endY;
    }
    
}

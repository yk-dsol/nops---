package jp.co.ntt_f.ops.client.monitoring.monitoring.base;

import jp.co.ntt_f.ops.client.base.gui.AbstractDialog;

/**
 * <p>[概 要] 監視業務で使用するダイアログの骨格実装です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/12/20 v2_2-02 変更。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2006/12/20 方 頴慧 v2_2-02 変更
 */
public abstract class AbstractMonitoringDialog extends AbstractDialog {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractMonitoringDialog.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame このダイアログを表示する画面
     */
    protected AbstractMonitoringDialog(
        AbstractAsyncFrame newParentFrame) {

        super(newParentFrame);
    }
    //v2_2-02追加開始    
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-02追加</p>
     * @param newParentDialog このダイアログを表示する画面
     */
    protected AbstractMonitoringDialog(
        AbstractAsyncDialog newParentDialog) {

        super(newParentDialog);
    }
    //v2_2-02追加終了  

    /**
     * <p>[概 要] ダイアログを表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public final void showDialog() {

        // ダイアログを表示
        show();
    }

    /**
     * <p>[概 要] ダイアログを表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-02変更</p>
     */
    public final void show() {
        
        //v2_2-02変更開始 
        //((AbstractAsyncFrame) getParentFrame()).addDialog(this);
        if (getParentFrame() != null) {
            
            ((AbstractAsyncFrame) getParentFrame()).addDialog(this);
        } else {
            
            ((AbstractAsyncDialog) getParentDialog()).addDialog(this);
        }
        
        //v2_2-02変更終了      
        super.show();
    }


    /**
     * <p>[概 要] ダイアログを破棄します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public final void closeDialog() {

        this.dispose();
    }

    /**
     * <p>[概 要] ダイアログを破棄します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-02変更</p>
     */
    public final void dispose() {
        //v2_2-02変更開始        
        //((AbstractAsyncFrame) getParentFrame()).removeDialog(this);
        if (getParentFrame() !=null) {
            
            ((AbstractAsyncFrame) getParentFrame()).removeDialog(this);
            
        } else {
            
            ((AbstractAsyncDialog) getParentDialog()).removeDialog(this);
        }
        //v2_2-02変更終了         
        super.dispose();
    }
}

/*
 * $Log: AbstractMonitoringDialog.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
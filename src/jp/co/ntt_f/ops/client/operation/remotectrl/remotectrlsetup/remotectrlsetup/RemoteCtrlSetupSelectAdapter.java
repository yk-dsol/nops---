package jp.co.ntt_f.ops.client.operation.remotectrl.remotectrlsetup.remotectrlsetup;

//IV-V1-2-1 削除開始
//import com.klg.jclass.table.JCSelectAdapter;
//import com.klg.jclass.table.JCSelectEvent;
//IV-V1-2-1 削除終了
//IV-V1-2-1 追加開始
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
//IV-V1-2-1 追加終了

/**
 * <p>[概 要] 遠隔制御設定画面のテーブル選択状態が変更されたとこと通知されるクラスです。</p>
 * <p>[詳 細] 選択状態の変更によって遠隔制御設定画面の実行ボタン活性化の制御を行います。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
 * <p>[履 歴] 2026/03/09 IV-V1-2-1 変更</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2026/03/09 竹村 昇丸 IV-V1-2-1 変更。
 */
//IV-V1-2-1 修正行
//final class RemoteCtrlSetupSelectAdapter extends JCSelectAdapter {
final class RemoteCtrlSetupSelectAdapter implements ListSelectionListener{
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemoteCtrlSetupSelectAdapter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 遠隔制御設定画面です。
     */
    private RemoteCtrlSetupCL remoteCtrlSetupCL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRemoteCtrlSetupCL 遠隔制御設定画面
     */
    public RemoteCtrlSetupSelectAdapter(RemoteCtrlSetupCL newRemoteCtrlSetupCL) {

        remoteCtrlSetupCL = newRemoteCtrlSetupCL;
    }

    //IV-V1-2-1 追加開始
    @Override
    public void valueChanged(ListSelectionEvent e) {
        if (!e.getValueIsAdjusting()) {
            select();
        }
    }
    //IV-V1-2-1 追加終了

    /**
     * <p>[概 要] 選択状態の変更処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event テーブル選択イベント
     */
    //IV-V1-2-1 修正行
    //public void select(JCSelectEvent event) {
    public void select() {

        remoteCtrlSetupCL.setEnabledButtonExecution(true);
    }
}

/*
 * $Log: RemoteCtrlSetupSelectAdapter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
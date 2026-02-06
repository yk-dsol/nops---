package jp.co.ntt_f.ops.client.operation.remotectrl.remotectrlsetup.remotectrlsetup;

import com.klg.jclass.table.JCSelectAdapter;
import com.klg.jclass.table.JCSelectEvent;


/**
 * <p>[概 要] 遠隔制御設定画面のテーブル選択状態が変更されたとこと通知されるクラスです。</p>
 * <p>[詳 細] 選択状態の変更によって遠隔制御設定画面の実行ボタン活性化の制御を行います。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, JClass 6.3</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
final class RemoteCtrlSetupSelectAdapter extends JCSelectAdapter {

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


    /**
     * <p>[概 要] 選択状態の変更処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event テーブル選択イベント
     */
    public void select(JCSelectEvent event) {

        remoteCtrlSetupCL.setEnabledButtonExecution(true);
    }
}

/*
 * $Log: RemoteCtrlSetupSelectAdapter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
package jp.co.ntt_f.ops.client.operation.remotectrl.remotectrlsetup.remotectrlsetup;

import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBoxItem;


/**
 * <p>[概 要] 遠隔制御設定画面ドロップダウンリスト（コンボボックス）の項目（アイテム）です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, JClass 6.3</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
final class RemoteCtrlSetupComboBoxItem extends BaseComboBoxItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemoteCtrlSetupComboBoxItem.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * コード値です。
     */
    private int iCode;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param view 名称
     * @param code コード値
     */
    public RemoteCtrlSetupComboBoxItem(String view, int code) {

        super(view);
        this.iCode = code;
    }


    /**
     * <p>[概 要] コード値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return コード値
     */
    public int getICode() {

        return iCode;
    }
}


/*
 * $Log: RemoteCtrlSetupComboBoxItem.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
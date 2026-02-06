package jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.regintmeasdisp;

import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBoxItem;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.ReceptEquipGokiListInfoBO;


/**
 * <p>[概 要] 定間隔計測表示画面ドロップダウンリスト（コンボボックス）の項目（アイテム）です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, JClass 6.3</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
final class EquipComboBoxItem extends BaseComboBoxItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipComboBoxItem.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 収容装置・号器リスト情報です。
     */
    private ReceptEquipGokiListInfoBO equipGokiListInfoBO;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEquipGokiListInfoBO 収容装置・号器リスト情報
     */
    public EquipComboBoxItem(
        ReceptEquipGokiListInfoBO newEquipGokiListInfoBO) {

        super("");
        this.equipGokiListInfoBO = newEquipGokiListInfoBO;
        if (this.equipGokiListInfoBO != null) {
            super.view = equipGokiListInfoBO.getReceptEquipGoki();
        }
    }


    /**
     * <p>[概 要] 収容装置・号器リスト情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 収容装置・号器リスト情報
     */
    public ReceptEquipGokiListInfoBO getEquipGokiListInfoBO() {

        return equipGokiListInfoBO;
    }
}

/*
 * $Log: EquipComboBoxItem.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
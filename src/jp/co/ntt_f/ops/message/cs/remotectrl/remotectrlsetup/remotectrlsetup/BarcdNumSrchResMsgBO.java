package jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.remotectrlsetup;


/**
 * <p>[概 要] バーコード番号検索応答電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] バーコード番号検索要求の応答電文クラスです。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public final class BarcdNumSrchResMsgBO extends
                AbstractRemoteCtrlSetupResponseMsgBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BarcdNumSrchResMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ビル情報です。
     */
    private BillInfoBO billInfoBO;

    /**
     * 対象設備情報件数です。
     */
    private int equipInfoNum;

    /**
     * 対象設備情報です。
     */
    private EquipInfoBO[] equipInfoBO;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRequestMessage バーコード番号検索要求電文
     */
    BarcdNumSrchResMsgBO(AbstractRemoteCtrlSetupRequestMsgBO newRequestMessage) {

        super(newRequestMessage);
    }


    /**
     * <p>[概 要] ビル情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル情報
     */
    public BillInfoBO getBillInfoBO() {

        return billInfoBO;
    }


    /**
     * <p>[概 要] 対象設備情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対象設備情報
     */
    public EquipInfoBO[] getEquipInfoBO() {

        return equipInfoBO;
    }


    /**
     * <p>[概 要] 対象設備情報件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対象設備情報件数
     */
    public int getEquipInfoNum() {

        return equipInfoNum;
    }


    /**
     * <p>[概 要] ビル情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillInfoBO ビル情報
     */
    public void setBillInfoBO(BillInfoBO newBillInfoBO) {

        billInfoBO = newBillInfoBO;
    }


    /**
     * <p>[概 要] 対象設備情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEquipInfoBO 対象設備情報
     */
    public void setEquipInfoBO(EquipInfoBO[] newEquipInfoBO) {

        equipInfoBO = newEquipInfoBO;
    }


    /**
     * <p>[概 要] 対象設備情報件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEquipInfoNum 対象設備情報件数
     */
    public void setEquipInfoNum(int newEquipInfoNum) {

        equipInfoNum = newEquipInfoNum;
    }


    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] "name = value, name = value, ..." の書式で全てのパラメータの内容を
     *            書式編集した文字列を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());

        // ビル情報
        sb.append(", billInfoBO = {");
        sb.append(billInfoBO);
        sb.append("}");
        // 対象設備情報件数
        sb.append(", equipInfoNum = ");
        sb.append(equipInfoNum);

        // 対象設備情報
        sb.append(arrayToString("equipInfoBO;", equipInfoBO));

        return sb.toString();
    }
}

/*
 * $Log: BarcdNumSrchResMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
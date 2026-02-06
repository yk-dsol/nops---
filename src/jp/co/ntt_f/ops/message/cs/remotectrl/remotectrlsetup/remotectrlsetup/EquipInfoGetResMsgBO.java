package jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.remotectrlsetup;

/**
 * <p>[概 要] 設備情報取得応答電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public final class EquipInfoGetResMsgBO extends
                AbstractRemoteCtrlSetupResponseMsgBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipInfoGetResMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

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
     * ドロップダウンリスト装置群件数です。
     */
    private int sotignListNum;

    /**
     * 装置群リスト情報です。
     */
    private ListInfoBO[] sotignList;

    /**
     * ドロップダウンリスト設置フロア件数です。
     */
    private int floorListNum;

    /**
     * 設置フロアリスト情報です。
     */
    private ListInfoBO[] floorList;

    /**
     * ドロップダウンリスト設備資産管理会社件数です。
     */
    private int sisnkaiListNum;

    /**
     * 設備資産管理会社リスト情報です。
     */
    private ListInfoBO[] sisnkaiList;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 設備情報取得要求電文
     */
    EquipInfoGetResMsgBO(AbstractRemoteCtrlSetupRequestMsgBO requestMessage) {

        super(requestMessage);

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
     * <p>[概 要] ビル情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillInfoBO ビル情報
     */
    public void setBillInfoBO(BillInfoBO newBillInfoBO) {

        billInfoBO = newBillInfoBO;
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
     * <p>[概 要] 設置フロアリスト情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロアリスト情報
     */
    public ListInfoBO[] getFloorList() {

        return floorList;
    }


    /**
     * <p>[概 要] ドロップダウンリスト設置フロア件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ドロップダウンリスト設置フロア件数
     */
    public int getFloorListNum() {

        return floorListNum;
    }


    /**
     * <p>[概 要] 設備資産管理会社リスト情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備資産管理会社リスト情報
     */
    public ListInfoBO[] getSisnkaiList() {

        return sisnkaiList;
    }


    /**
     * <p>[概 要] ドロップダウンリスト設備資産管理会社件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ドロップダウンリスト設備資産管理会社件数
     */
    public int getSisnkaiListNum() {

        return sisnkaiListNum;
    }


    /**
     * <p>[概 要] 装置群リスト情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置群リスト情報
     */
    public ListInfoBO[] getSotignList() {

        return sotignList;
    }


    /**
     * <p>[概 要] ドロップダウンリスト装置群件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ドロップダウンリスト装置群件数
     */
    public int getSotignListNum() {

        return sotignListNum;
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
     * <p>[概 要] 設置フロアリスト情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorList 設置フロアリスト情報
     */
    public void setFloorList(ListInfoBO[] newFloorList) {

        floorList = newFloorList;
    }


    /**
     * <p>[概 要] ドロップダウンリスト設置フロア件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorListNum ドロップダウンリスト設置フロア件数
     */
    public void setFloorListNum(int newFloorListNum) {

        floorListNum = newFloorListNum;
    }


    /**
     * <p>[概 要] 設備資産管理会社リスト情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiList 設備資産管理会社リスト情報
     */
    public void setSisnkaiList(ListInfoBO[] newSisnkaiList) {

        sisnkaiList = newSisnkaiList;
    }


    /**
     * <p>[概 要] ドロップダウンリスト設備資産管理会社件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiListNum ドロップダウンリスト設備資産管理会社件数
     */
    public void setSisnkaiListNum(int newSisnkaiListNum) {

        sisnkaiListNum = newSisnkaiListNum;
    }


    /**
     * <p>[概 要] 装置群リスト情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotignList 装置群リスト情報
     */
    public void setSotignList(ListInfoBO[] newSotignList) {

        sotignList = newSotignList;
    }


    /**
     * <p>[概 要] ドロップダウンリスト装置群件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotignListNum ドロップダウンリスト装置群件数
     */
    public void setSotignListNum(int newSotignListNum) {

        sotignListNum = newSotignListNum;
    }


    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] "name = value, name = value, ..." の書式で全てのパラメータの内容を
     *            書式編集した文字列を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer(super.toString());
        // 項目ダンプ

        // ビル情報
        sb.append(", billInfoBO = {");
        sb.append(billInfoBO);
        sb.append("}");

        // 対象設備情報
        sb.append(", equipInfoNum = ");
        sb.append(equipInfoNum);

        // 対象設備情報
        sb.append(arrayToString("equipInfoBO", equipInfoBO));

        sb.append(", sotignListNum = ");
        sb.append(sotignListNum);
        sb.append(arrayToString("sotignList", sotignList));

        sb.append(", floorListNum = ");
        sb.append(floorListNum);
        sb.append(arrayToString("floorList", floorList));

        sb.append(", sisnkaiListNum = ");
        sb.append(sisnkaiListNum);
        sb.append(arrayToString("sisnkaiList", sisnkaiList));

        return sb.toString();
    }
}

/*
 * $Log: EquipInfoGetResMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
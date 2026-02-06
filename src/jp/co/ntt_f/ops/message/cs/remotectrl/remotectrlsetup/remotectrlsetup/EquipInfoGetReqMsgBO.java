package jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.remotectrlsetup;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;


/**
 * <p>[概 要] 設備情報取得要求電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public final class EquipInfoGetReqMsgBO extends
                AbstractRemoteCtrlSetupRequestMsgBO implements IBilInfoGetBO,
                ITargetEquipInfoGetBO, IEquipGroupListGetBO,
                IInstFloorListGetBO, IEquipAsstManageCOListGetBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipInfoGetReqMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ビルＩＤです。
     */
    private String billId;

    /**
     * ブロック支店ＣＤです。
     */
    private int sitenCd= NullValueConstants.INT_NULL;

    /**
     * 県域支店ＣＤです。
     */
    private int eigyoCd= NullValueConstants.INT_NULL;

    /**
     * サービスセンタＣＤです。
     */
    private int[] scCd;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     */
    public EquipInfoGetReqMsgBO() {

    }


    /**
     * <p>[概 要] ビルＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルＩＤ
     */
    public String getBillId() {

        return billId;
    }


    /**
     * <p>[概 要] 県域支店ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店ＣＤ
     */
    public int getEigyoCd() {

        return eigyoCd;
    }


    /**
     * <p>[概 要] 設置フロアＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロアＣＤ
     */
    public int getFloorCd() {

        return NullValueConstants.INT_NULL;
    }


    /**
     * <p>[概 要] 設備状態取得応答電文のインスタンスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備状態取得応答電文
     */
    public AbstractRemoteCtrlSetupResponseMsgBO getResponseMessage() {

        return new EquipInfoGetResMsgBO(this);
    }


    /**
     * <p>[概 要] サービスセンタＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタＣＤ
     */
    public int[] getScCd() {

        return scCd;
    }


    /**
     * <p>[概 要] 資産管理会社ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社ＣＤ
     */
    public int getSisnkaiCd() {

        return NullValueConstants.INT_NULL;
    }


    /**
     * <p>[概 要] ブロック支店ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店ＣＤ
     */
    public int getSitenCd() {

        return sitenCd;
    }


    /**
     * <p>[概 要] 装置群ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置群ＣＤ
     */
    public int getSotignCd() {

        return NullValueConstants.INT_NULL;
    }



    /**
     * <p>[概 要] ビルＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルＩＤ
     */
    public void setBillId(String newBillId) {

        this.billId = newBillId;
    }


    /**
     * <p>[概 要] 県域支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoCd 県域支店ＣＤ
     */
    public void setEigyoCd(int newEigyoCd) {

        this.eigyoCd = newEigyoCd;
    }




    /**
     * <p>[概 要] サービスセンタＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScCd サービスセンタＣＤ
     */
    public void setScCd(int[] newScCd) {

        this.scCd = newScCd;
    }


    /**
     * <p>[概 要] ブロック支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenCd ブロック支店ＣＤ
     */
    public void setSitenCd(int newSitenCd) {

        this.sitenCd = newSitenCd;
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
        // ビルＩＤ
        sb.append(", billId = ");
        sb.append(billId);
        // ブロック支店ＣＤ
        sb.append(", sitenCd = ");
        sb.append(sitenCd);
        // 県域支店ＣＤ
        sb.append(", eigyoCd = ");
        sb.append(eigyoCd);
        // サービスセンタＣＤ
        sb.append(arrayToString("scCd", scCd));

        return sb.toString();
    }

}

/*
 * $Log: EquipInfoGetReqMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
package jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.remotectrlsetup;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 設備資産管理会社リストの取得処理実行パラメータです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public interface IEquipAsstManageCOListGetBO extends IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
      String rcsid = "$Id: IEquipAsstManageCOListGetBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";



    /**
     * <p>[概 要] ビルＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルＩＤ
     */
    public String getBillId();




    /**
     * <p>[概 要] 設置フロアＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロアＣＤ
     */
    public int getFloorCd() ;



    /**
     * <p>[概 要] 資産管理会社ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社ＣＤ
     */
    public int getSisnkaiCd();



    /**
     * <p>[概 要] 装置群ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置群ＣＤ
     */
    public int getSotignCd() ;

}


/*
 * $Log: IEquipAsstManageCOListGetBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
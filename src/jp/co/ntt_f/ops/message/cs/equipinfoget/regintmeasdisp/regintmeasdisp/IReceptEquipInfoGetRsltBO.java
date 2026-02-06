package jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 収容設備一覧取得処理、バーコード番号検索処理結果を表現するインターフェースです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public interface IReceptEquipInfoGetRsltBO extends IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IReceptEquipInfoGetRsltBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 「ビルなし」を表す処理結果です。
     */
    String PROCESS_RESULT_NO_BILL = "0001";

    /**
     * 「設備なし」を表す処理結果です。
     */
    String PROCESS_RESULT_NO_EQUIP = "0002";


    /**
     * <p>[概 要] 資産管理会社リスト情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAsstManageCOListInfoBO 資産管理会社リスト情報
     */
    void setAsstManageCOListInfoBO(ListInfoBO[] newAsstManageCOListInfoBO);


    /**
     * <p>[概 要] 設置ビル情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param instBilInfoBO 設置ビル情報
     */
    void setInstBilInfoBO(InstBilInfoBO instBilInfoBO);


    /**
     * <p>[概 要] 設備群リスト情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEquipGroupListInfoBO 設備群リスト情報
     */
    void setEquipGroupListInfoBO(ListInfoBO[] newEquipGroupListInfoBO);


    /**
     * <p>[概 要] フロアリスト情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorListInfoBO フロアリスト情報
     */
    void setFloorListInfoBO(ListInfoBO[] newFloorListInfoBO);


    /**
     * <p>[概 要] 資産管理会社条件要否を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNeededSisnkai 資産管理会社条件要否
     */
    void setNeededSisnkai(boolean newNeededSisnkai);


//    /**
//     * <p>[概 要] 設備・号器リスト情報を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newEquipGokiListInfoBO 設備・号器リスト情報
//     */
//    void setEquipGokiListInfoBO(
//        ReceptEquipGokiListInfoBO[] newEquipGokiListInfoBO);


    /**
     * <p>[概 要] 収容装置・号器リスト情報（Ｂ系）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReceptEquipGokiListInfoBSeriesBO 収容装置・号器リスト情報（Ｂ系）
     */
    void setReceptEquipGokiListInfoBSeriesBO(
        ReceptEquipGokiListInfoBO[] newReceptEquipGokiListInfoBSeriesBO);


    /**
     * <p>[概 要] 収容装置・号器リスト情報（Ｍ系）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReceptEquipGokiListInfoMSeriesBO 収容装置・号器リスト情報（Ｍ系）
     */
    void setReceptEquipGokiListInfoMSeriesBO(
        ReceptEquipGokiListInfoBO[] newReceptEquipGokiListInfoMSeriesBO);


    /**
     * <p>[概 要] 収容設備情報（Ｂ系）の一覧情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReceptEquipInfoBSeriesGetRsltBO 収容設備情報（Ｂ系）の一覧情報
     */
    void setReceptEquipInfoBSeriesGetRsltBO(
        ReceptEquipInfoBO[] newReceptEquipInfoBSeriesGetRsltBO);


    /**
     * <p>[概 要] 収容設備情報（Ｍ系）の一覧情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReceptEquipInfoMSeriesGetRsltBO 収容設備情報（Ｍ系）の一覧情報
     */
    void setReceptEquipInfoMSeriesGetRsltBO(
        ReceptEquipInfoBO[] newReceptEquipInfoMSeriesGetRsltBO);


    /**
     * <p>[概 要] 収容設備情報（Ｂ系収容なし）の一覧情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReceptEquipInfoNoBSeriesGetRsltBO 収容設備情報（Ｂ系収容なし）の一覧情報
     */
    void setReceptEquipInfoNoBSeriesGetRsltBO(
        ReceptEquipInfoBO[] newReceptEquipInfoNoBSeriesGetRsltBO);


    /**
     * <p>[概 要] 供給先情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSupplyInfoBO 供給先情報
     */
    void setSupplyInfoBO(SupplyInfoGetRsltBO[] newSupplyInfoBO);


    /**
     * <p>[概 要] 供給先リスト情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSupplyListInfoBO 供給先リスト情報
     */
    void setSupplyListInfoBO(ListInfoBO[] newSupplyListInfoBO);
}

/*
 * $Log: IReceptEquipInfoGetRsltBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
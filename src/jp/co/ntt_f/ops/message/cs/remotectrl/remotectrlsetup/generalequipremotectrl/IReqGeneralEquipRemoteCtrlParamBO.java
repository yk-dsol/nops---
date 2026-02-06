package jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 一般設備遠隔制御要求パラメータです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public interface IReqGeneralEquipRemoteCtrlParamBO extends IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IReqGeneralEquipRemoteCtrlParamBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 強制フラグ（通常実行）です。
     */
    int COMPULACTFLAG_NORMAL = 0;

    /**
     * 強制フラグ（強制実行）です。
     */
    int COMPULACTFLAG_COMPUL = 1;


    /**
     * <p>[概 要] 要求管理IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 要求管理ID
     */
    long getYoukyukId();


    /**
     * <p>[概 要] 要求管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYoukyukId 要求管理ID
     */
    void setYoukyukId(long newYoukyukId);


    /**
     * <p>[概 要] 監視装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ID
     */
    String getSotiId();


    /**
     * <p>[概 要] 監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ID
     */
    void setSotiId(String newSotiId);


    /**
     * <p>[概 要] 制御区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 制御区分
     */
    int getContlKbn();


    /**
     * <p>[概 要] 制御区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newContlKbn 制御区分
     */
    void setContlKbn(int newContlKbn);


    /**
     * <p>[概 要] 制御･リレー番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 制御･リレー番号
     */
    int getSeigyoRelayNo();


    /**
     * <p>[概 要] 制御･リレー番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSeigyoRelayNo 制御･リレー番号
     */
    void setSeigyoRelayNo(int newSeigyoRelayNo);


    /**
     * <p>[概 要] 遠隔制御項目を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遠隔制御項目
     */
    String getSeigyoKomoku();


    /**
     * <p>[概 要] 遠隔制御項目を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSeigyoKomoku 遠隔制御項目
     */
    void setSeigyoKomoku(String newSeigyoKomoku);


    /**
     * <p>[概 要] 強制フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 強制フラグ
     */
    int getCompulActFlg();


    /**
     * <p>[概 要] 強制フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCompulActFlg 強制フラグ
     */
    void setCompulActFlg(int newCompulActFlg);

}

/*
 * $Log: IReqGeneralEquipRemoteCtrlParamBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */


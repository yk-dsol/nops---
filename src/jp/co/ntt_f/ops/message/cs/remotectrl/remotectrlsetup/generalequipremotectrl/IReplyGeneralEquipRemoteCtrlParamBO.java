package jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 一般設備遠隔制御応答パラメータです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public interface IReplyGeneralEquipRemoteCtrlParamBO extends IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IReplyGeneralEquipRemoteCtrlParamBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 強制フラグ（通常実行）です。
     */
    int COMPULACTFLAG_NORMAL = 0;

    /**
     * 強制フラグ（強制実行）です。
     */
    int COMPULACTFLAG_COMPUL = 1;


    /**
     * <p>[概 要] 遠隔制御設定ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遠隔制御設定ＩＤ
     */
    long getEnkseId();


    /**
     * <p>[概 要] 遠隔制御設定ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEnkseId 遠隔制御設定ＩＤ
     */
    void setEnkseId(long newEnkseId);


    /**
     * <p>[概 要] 手元試験中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 手元試験中フラグ
     */
    int getSikenFlg();


    /**
     * <p>[概 要] 手元試験中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSikenFlg 手元試験中フラグ
     */
    void setSikenFlg(int newSikenFlg);


    /**
     * <p>[概 要] 強制フラグします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 強制フラグ
     */
    int getCompulActFlg();


    /**
     * <p>[概 要] 強制フラグします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCompulActFlg 強制フラグ
     */
    void setCompulActFlg(int newCompulActFlg);

}

/*
 * $Log: IReplyGeneralEquipRemoteCtrlParamBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */


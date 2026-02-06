package jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 遠隔制御終了応答パラメータです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public interface IReplyRemoteCtrlEndParamBO extends IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IReplyRemoteCtrlEndParamBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 閉じる確認フラグ（ＯＦＦ）です。
     */
    int CLOSEFLG_OFF = 0;

    /**
     * 閉じる確認フラグ（ＯＮ）です。
     */
    int CLOSEFLG_ON = 1;


    /**
     * <p>[概 要] 閉じる確認フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 閉じる確認フラグ
     */
    int getCloseFlg();


    /**
     * <p>[概 要] 閉じる確認フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCloseFlg 閉じる確認フラグ
     */
    void setCloseFlg(int newCloseFlg);


    /**
     * <p>[概 要] 制御依頼グループＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 制御依頼グループＩＤ
     */
    long getSeigyoGid();


    /**
     * <p>[概 要] 制御依頼グループＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSeigyoGid 制御依頼グループＩＤ
     */
    void setSeigyoGid(long newSeigyoGid);
}

/*
 * $Log: IReplyRemoteCtrlEndParamBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */


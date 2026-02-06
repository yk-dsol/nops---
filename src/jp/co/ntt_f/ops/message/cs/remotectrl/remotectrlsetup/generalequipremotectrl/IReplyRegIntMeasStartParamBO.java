package jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 定間隔計測開始応答パラメータです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>[履 歴] CWK2-0012SP対応により追加。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 * @author 2006/04/11 伊藤正顕 CWK2-0012 SP 故障改修
 */
public interface IReplyRegIntMeasStartParamBO extends IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IReplyRegIntMeasStartParamBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 計測端子有無フラグ（無）です。
     */
    int KEISOKUTANSI_FLG_OFF = 0;

    /**
     * 計測端子有無フラグ（有）です。
     */
    int KEISOKUTANSI_FLG_ON = 1;


    /**
     * <p>[概 要] 定間隔計測管理ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定間隔計測管理ＩＤ
     */
    long getTeikankId();


    /**
     * <p>[概 要] 定間隔計測管理ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTeikankId 定間隔計測管理ＩＤ
     */
    void setTeikankId(long newTeikankId);


    /**
     * <p>[概 要] 計測端子有無フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測端子有無フラグ
     */
    int getKeisokuTansiFlg();


    /**
     * <p>[概 要] 計測端子有無フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuTansiFlg 計測端子有無フラグ
     */
    void setKeisokuTansiFlg(int newKeisokuTansiFlg);


    /**
     * <p>[概 要] 要求制限有無フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0012SP対応により追加。</p>
     * @return 要求制限有無フラグ
     */
    boolean getRequestLimitFlg();


    /**
     * <p>[概 要] 要求制限有無フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0012SP対応により追加。</p>
     * @param newRequestLimitFlg 要求制限有無フラグ
     */
    void setRequestLimitFlg(boolean newRequestLimitFlg);


    /**
     * <p>[概 要] 要求制限エラー内容を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0012SP対応により追加。</p>
     * @return 要求制限エラー内容
     */
    String getRequestLimitErrorNaiyo();


    /**
     * <p>[概 要] 要求制限エラー内容を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0012SP対応により追加。</p>
     * @param newRequestLimitErrorNaiyo 要求制限エラー内容
     */
    void setRequestLimitErrorNaiyo(String newRequestLimitErrorNaiyo);

}

/*
 * $Log: IReplyRegIntMeasStartParamBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */


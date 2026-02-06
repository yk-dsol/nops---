package jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 定間隔計測終了要求パラメータです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public interface IReqRegIntMeasEndParamBO extends IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IReqRegIntMeasEndParamBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 計測端子有無フラグ（無）です。
     */
    int KEISOKUTANSI_FLG_OFF = 0;

    /**
     * 計測端子有無フラグ（有）です。
     */
    int KEISOKUTANSI_FLG_ON = 1;


    /**
     * <p>[概 要] 定間隔計測管理IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定間隔計測管理ID
     */
    long getTeikankId();


    /**
     * <p>[概 要] 定間隔計測管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTeikankId 定間隔計測管理ID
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
}

/*
 * $Log: IReqRegIntMeasEndParamBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */


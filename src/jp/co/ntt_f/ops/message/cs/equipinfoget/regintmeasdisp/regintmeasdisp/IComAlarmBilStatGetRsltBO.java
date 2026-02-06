package jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 共有情報・ビル状態取得結果を表現するインターフェースです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public interface IComAlarmBilStatGetRsltBO extends IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IComAlarmBilStatGetRsltBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 「なし」を表します。
     */
    public static final int FLG_OFF = 0;

    /**
     * 「有り」を表します。
     */
    public static final int FLG_ON = 1;

    /**
     * 「有り(運転)」を表す共有警報(ENG)です。
     */
    public static final int COM_ALARM_ENG_OPERATION = 1;

    /**
     * 「有り(故障)」を表す共有警報(ENG)です。
     */
    public static final int COM_ALARM_ENG_TROUBLE = 2;


    /**
     * <p>[概 要] ビル状態（入局中）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBilStatEnterExist ビル状態（入局中）
     */
    void setBilStatEnterExist(int newBilStatEnterExist);


    /**
     * <p>[概 要] ビル状態（停電マスク中）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBilStatPowerfailMaskExist ビル状態（停電マスク中）
     */
    void setBilStatPowerfailMaskExist(int newBilStatPowerfailMaskExist);


    /**
     * <p>[概 要] ビル状態（特定作業）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBilStatSpecifyWorkExist ビル状態（特定作業）
     */
    void setBilStatSpecifyWorkExist(int newBilStatSpecifyWorkExist);


    /**
     * <p>[概 要] 共有警報（Ｂ系・他ビル）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newComAlarmBSeriesInfoOtherBil 共有警報（Ｂ系・他ビル）
     */
    void setComAlarmBSeriesInfoOtherBil(int newComAlarmBSeriesInfoOtherBil);


    /**
     * <p>[概 要] 共有警報（Ｂ系・自ビル）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newComAlarmBSeriesInfoThisBil 共有警報（Ｂ系・自ビル）
     */
    void setComAlarmBSeriesInfoThisBil(int newComAlarmBSeriesInfoThisBil);


    /**
     * <p>[概 要] 共有警報（通信異常）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newComAlarmCommTrbl 共有警報（通信異常）
     */
    void setComAlarmCommTrbl(int newComAlarmCommTrbl);


    /**
     * <p>[概 要] 共有警報（ＥＮＧ）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newComAlarmEng 共有警報（ＥＮＧ）
     */
    void setComAlarmEng(int newComAlarmEng);


    /**
     * <p>[概 要] 共有警報（停電・他ビル）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newComAlarmPowerfailExistOtherBil 共有警報（停電・他ビル）
     */
    void setComAlarmPowerfailExistOtherBil(int newComAlarmPowerfailExistOtherBil);


    /**
     * <p>[概 要] 共有警報（停電・自ビル）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newComAlarmPowerfailExistThisBil 共有警報（停電・自ビル）
     */
    void setComAlarmPowerfailExistThisBil(int newComAlarmPowerfailExistThisBil);


    /**
     * <p>[概 要] 通信異常警報（Ｂ系）情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCommTrblAlarmBSeriesBO 通信異常警報（Ｂ系）情報
     */
    void setCommTrblAlarmBSeriesBO(
                    CommTrblAlarmBSeriesBO[] newCommTrblAlarmBSeriesBO);


    /**
     * <p>[概 要] 通信異常警報（Ｍ系）情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCommTrblAlarmMSeriesBO 通信異常警報（Ｍ系）情報
     */
    void setCommTrblAlarmMSeriesBO(
                    CommTrblAlarmMSeriesBO[] newCommTrblAlarmMSeriesBO);


    /**
     * <p>[概 要] ＲＥ試験中情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReTestBO ＲＥ試験中情報
     */
    void setReTestBO(ReTestBO[] newReTestBO);
}

/*
 * $Log: IComAlarmBilStatGetRsltBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
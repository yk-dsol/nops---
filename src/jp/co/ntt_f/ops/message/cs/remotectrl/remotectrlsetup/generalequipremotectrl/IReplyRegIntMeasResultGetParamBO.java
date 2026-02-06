package jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 定間隔計測結果取得応答パラメータです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>[履 歴] CWK2-0012SP対応により追加。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 * @author 2006/04/11 伊藤正顕 CWK2-0012 SP 故障改修
 */
public interface IReplyRegIntMeasResultGetParamBO extends IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IReplyRegIntMeasResultGetParamBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 有無フラグ（無）です。
     */
    int FLG_OFF = 0;

    /**
     * 有無フラグ（有）です。
     */
    int FLG_ON = 1;


    /**
     * <p>[概 要] 蓄電池情報取得有無フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 蓄電池情報取得有無フラグ
     */
    int getBatteryInfoFlg();


    /**
     * <p>[概 要] 蓄電池情報取得有無フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBatteryInfoFlg 蓄電池情報取得有無フラグ
     */
    void setBatteryInfoFlg(int newBatteryInfoFlg);


    /**
     * <p>[概 要] 通信異常発生有無フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通信異常発生有無フラグ
     */
    int getCommErrorFlg();


    /**
     * <p>[概 要] 通信異常発生有無フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCommErrorFlg 通信異常発生有無フラグ
     */
    void setCommErrorFlg(int newCommErrorFlg);


    /**
     * <p>[概 要] エンジン情報取得有無フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エンジン情報取得有無フラグ
     */
    int getEngineInfoFlg();


    /**
     * <p>[概 要] エンジン情報取得有無フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEngineInfoFlg エンジン情報取得有無フラグ
     */
    void setEngineInfoFlg(int newEngineInfoFlg);


    /**
     * <p>[概 要] 発生中警報取得有無フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中警報取得有無フラグ
     */
    int getGenDuringAlarmFlg();


    /**
     * <p>[概 要] 発生中警報取得有無フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenDuringAlarmFlg 発生中警報取得有無フラグ
     */
    void setGenDuringAlarmFlg(int newGenDuringAlarmFlg);


    /**
     * <p>[概 要] 定間隔計測結果取得有無フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定間隔計測結果取得有無フラグ
     */
    int getRegIntMeasResultFlg();


    /**
     * <p>[概 要] 定間隔計測結果取得有無フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRegIntMeasResultFlg 定間隔計測結果取得有無フラグ
     */
    void setRegIntMeasResultFlg(int newRegIntMeasResultFlg);


    /**
     * <p>[概 要] 定間隔計測値情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定間隔計測値情報
     */
    RegIntMeasResultInfo[] getRegIntMeasResultInfo();


    /**
     * <p>[概 要] 定間隔計測値情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRegIntMeasResultInfo  定間隔計測値情報
     */
    void setRegIntMeasResultInfo(RegIntMeasResultInfo[] newRegIntMeasResultInfo);


    /**
     * <p>[概 要] 発生中警報情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中警報情報
     */
    GenDuringAlarmInfo[] getGenDuringAlarmInfo();


    /**
     * <p>[概 要] 発生中警報情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenDuringAlarmInfo  発生中警報情報
     */
    void setGenDuringAlarmInfo(GenDuringAlarmInfo[] newGenDuringAlarmInfo);


    /**
     * <p>[概 要] エンジン・蓄電池運転時間情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エンジン・蓄電池運転時間情報
     */
    EngStrgbatUntenTmInfo[] getEngStrgbatUntenTmInfo();


    /**
     * <p>[概 要] エンジン・蓄電池運転時間情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEngStrgbatUntenTmInfo  エンジン・蓄電池運転時間情報
     */
    void setEngStrgbatUntenTmInfo(EngStrgbatUntenTmInfo[] newEngStrgbatUntenTmInfo);


    /**
     * <p>[概 要] 蓄電池名称情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 蓄電池名称情報
     */
    StrgbatNmInfo[] getStrgbatNmInfo();


    /**
     * <p>[概 要] 蓄電池名称情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newStrgbatNmInfo  蓄電池名称情報
     */
    void setStrgbatNmInfo(StrgbatNmInfo[] newStrgbatNmInfo);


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
 * $Log: IReplyRegIntMeasResultGetParamBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */


package jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl;

// CWK2-0151 SP 追加開始
import java.sql.Timestamp;
// CWK2-0151 SP 追加終了

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 画面初期情報取得応答パラメータです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>[履 歴] 2006/05/26 CWK2-0151 SP 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 * @author 2006/05/26 梅崎 聡 CWK2-0151 SP 故障対応
 */
public interface IReplyScrInitInfoGetParamBO extends IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IReplyScrInitInfoGetParamBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";


    /**
     * <p>[概 要] 警報履歴取得タイマ間隔を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報履歴取得タイマ間隔
     */
    int getAlarmHistoryGetTimeInt();


    /**
     * <p>[概 要] 警報履歴取得タイマ間隔を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmHistoryGetTimeInt 警報履歴取得タイマ間隔
     */
    void setAlarmHistoryGetTimeInt(int newAlarmHistoryGetTimeInt);


    /**
     * <p>[概 要] ビル表示１を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル表示１
     */
    int getBillDisp1();


    /**
     * <p>[概 要] ビル表示１を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillDisp1 ビル表示１
     */
    void setBillDisp1(int newBillDisp1);


    /**
     * <p>[概 要] ビル表示２を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル表示２
     */
    int getBillDisp2();


    /**
     * <p>[概 要] ビル表示２を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillDisp2 ビル表示２
     */
    void setBillDisp2(int newBillDisp2);


    /**
     * <p>[概 要] 定間隔計測取得タイマ間隔を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定間隔計測取得タイマ間隔
     */
    int getRegIntMeasGetTimeInt();


    /**
     * <p>[概 要] 定間隔計測取得タイマ間隔を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRegIntMeasGetTimeInt 定間隔計測取得タイマ間隔
     */
    void setRegIntMeasGetTimeInt(int newRegIntMeasGetTimeInt);


    /**
     * <p>[概 要] 遠隔制御項目情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遠隔制御項目情報
     */
    SeigyoKomokuInfo[] getSeigyoKomokuInfo();


    /**
     * <p>[概 要] 遠隔制御項目情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSeigyoKomokuInfo 遠隔制御項目情報
     */
    void setSeigyoKomokuInfo(SeigyoKomokuInfo[] newSeigyoKomokuInfo);


    /**
     * <p>[概 要] 運転状態情報項目を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態情報項目
     */
    OpeStatInfoKomoku[] getOpeStatInfoKomoku();


    /**
     * <p>[概 要] 運転状態情報項目を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpeStatInfoKomoku 運転状態情報項目
     */
    void setOpeStatInfoKomoku(OpeStatInfoKomoku[] newOpeStatInfoKomoku);


    /**
     * <p>[概 要] 設備資産管理事業所を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備資産管理事業所
     */
    String getSisnJgshNm();


    /**
     * <p>[概 要] 設備資産管理事業所を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnJgshNm 設備資産管理事業所
     */
    void setSisnJgshNm(String newSisnJgshNm);


    /**
     * <p>[概 要] ビル・設備関連情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル・設備関連情報
     */
    BillEquipRelInfo getBillEquipRelInfo();


    /**
     * <p>[概 要] ビル・設備関連情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillEquipRelInfo ビル・設備関連情報
     */
    void setBillEquipRelInfo(BillEquipRelInfo newBillEquipRelInfo);


    // CWK2-0151 SP 削除開始
//  /**
//   * <p>[概 要] 一般設備制御結果を返します。</p>
//   * <p>[詳 細] 特にありません。</p>
//   * <p>[備 考] 特にありません。</p>
//   * @return 一般設備制御結果
//   */
//  String getCtrlRslt();
//
//
//  /**
//   * <p>[概 要] 一般設備制御結果を設定します。</p>
//   * <p>[詳 細] 特にありません。</p>
//   * <p>[備 考] 特にありません。</p>
//   * @param newCtrlRslt 一般設備制御結果
//   */
//  void setCtrlRslt(String newCtrlRslt);
//
//
//  /**
//   * <p>[概 要] 一般設備制御エラー内容を返します。</p>
//   * <p>[詳 細] 特にありません。</p>
//   * <p>[備 考] 特にありません。</p>
//   * @return 一般設備制御エラー内容
//   */
//  String getCtrlErrorNaiyo();
//
//
//  /**
//   * <p>[概 要] 一般設備制御エラー内容を設定します。</p>
//   * <p>[詳 細] 特にありません。</p>
//   * <p>[備 考] 特にありません。</p>
//   * @param newCtrlErrorNaiyo 一般設備制御エラー内容
//   */
//  void setCtrlErrorNaiyo(String newCtrlErrorNaiyo);
    // CWK2-0151 SP 削除終了


    /**
     * <p>[概 要] 一般設備遠隔制御結果情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0151SP対応により追加。</p>
     * @return 一般設備遠隔制御結果情報
     */
    GeneralEquipRemoteCtrlRsltGroup[] getGeneralEquipRemoteCtrlRsltGroup();


    /**
     * <p>[概 要] 一般設備遠隔制御結果情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0151SP対応により追加。</p>
     * @param newGeneralEquipRemoteCtrlRsltGroup 一般設備遠隔制御結果情報
     */
    void setGeneralEquipRemoteCtrlRsltGroup(GeneralEquipRemoteCtrlRsltGroup[] newGeneralEquipRemoteCtrlRsltGroup);


    /**
     * <p>[概 要] 前回取得日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0151SP対応により追加。</p>
     * @return 前回取得日時
     */
    Timestamp getBeforeGetTime();


    /**
     * <p>[概 要] 前回取得日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0151SP対応により追加。</p>
     * @param newBeforeGetTime 前回取得日時
     */
    void setBeforeGetTime(Timestamp newBeforeGetTime);
}

/*
 * $Log: IReplyScrInitInfoGetParamBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */


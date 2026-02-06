package jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 運転状態取得情報です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public interface IOpeStatGetInfo extends IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IOpeStatGetInfo.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 運転状態取得結果(正常(0))です。
     */
    int UNTNKEKKA_NORMAL = 0;

    /**
     * 運転状態取得結果(異常(0))です。
     */
    int UNTNKEKKA_ERROR = 1;

    /**
     * 運転状態項目取得結果(無(0))です。
     */
    int OPESTATKOMOKU_KEKKA_NASHI = 0;

    /**
     * 運転状態項目取得結果(有(1))です。
     */
    int OPESTATKOMOKU_KEKKA_ARI = 1;


    /**
     * <p>[概 要] 運転状態取得結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態取得結果
     */
    int getUntnKekka();


    /**
     * <p>[概 要] 運転状態取得結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUntnKekka 運転状態取得結果
     */
    void setUntnKekka(int newUntnKekka);


    /**
     * <p>[概 要] 運転状態取得状況を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態取得状況
     */
    String getUntnJyokyo();


    /**
     * <p>[概 要] 運転状態取得状況を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUntnJyokyo 運転状態取得状況
     */
    void setUntnJyokyo(String newUntnJyokyo);


    /**
     * <p>[概 要] 運転状態情報繰り返し数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態情報繰り返し数
     */
    int getOpeStatGetGroupNum();


    /**
     * <p>[概 要] 運転状態情報繰り返し数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpeStatGetGroupNum 運転状態情報繰り返し数
     */
    void setOpeStatGetGroupNum(int newOpeStatGetGroupNum);


    /**
     * <p>[概 要] 運転状態情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態情報
     */
    OpeStatGetGroup[] getOpeStatGetGroup();


    /**
     * <p>[概 要] 運転状態情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpeStatGetGroup 運転状態情報
     */
    void setOpeStatGetGroup(OpeStatGetGroup[] newOpeStatGetGroup);


    /**
     * <p>[概 要] 運転状態項目取得結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態項目取得結果
     */
    int getOpeStatKomokuKekka();


    /**
     * <p>[概 要] 運転状態項目取得結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpeStatKomokuKekka 運転状態項目取得結果
     */
    void setOpeStatKomokuKekka(int newOpeStatKomokuKekka);


    /**
     * <p>[概 要] 試験項目名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 試験項目名称
     */
    public String getSknkomokuNm();


    /**
     * <p>[概 要] 試験項目名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSknkomokuNm 試験項目名称
     */
    public void setSknkomokuNm(String newSknkomokuNm);


    /**
     * <p>[概 要] 処理番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理番号
     */
    public String getShoriNo();


    /**
     * <p>[概 要] 処理番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newShoriNo 処理番号
     */
    public void setShoriNo(String newShoriNo);
}

/*
 * $Log: IOpeStatGetInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */


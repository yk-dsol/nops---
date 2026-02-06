package jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl;

import java.sql.Timestamp;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 温度設定値取得情報です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public interface ITemptSetupValGetInfo extends IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: ITemptSetupValGetInfo.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 空調温度設定取得結果(無(0))です。
     */
    int ONDOKEKKA_FLGOFF = 0;

    /**
     * 空調温度設定取得結果(有(1))です。
     */
    int ONDOKEKKA_FLGON = 1;


    /**
     * <p>[概 要] 空調温度設定取得結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 空調温度設定取得結果
     */
    int getOndoKekka();


    /**
     * <p>[概 要] 空調温度設定取得結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOndoKekka 空調温度設定取得結果
     */
    void setOndoKekka(int newOndoKekka);


    /**
     * <p>[概 要] 採取時刻を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 採取時刻
     */
    Timestamp getTime();


    /**
     * <p>[概 要] 採取時刻を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTime 採取時刻
     */
    void setTime(Timestamp newTime);


    /**
     * <p>[概 要] 代表点温度情報件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 代表点温度情報件数
     */
    int getDaihyoOndoGroupNum();


    /**
     * <p>[概 要] 代表点温度情報件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDaihyoOndoGroupNum 代表点温度情報件数
     */
    void setDaihyoOndoGroupNum(int newDaihyoOndoGroupNum);


    /**
     * <p>[概 要] 代表点温度情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 代表点温度情報
     */
    DaihyoOndoGroup[] getDaihyoOndoGroup();


    /**
     * <p>[概 要] 代表点温度情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDaihyoOndoGroup 代表点温度情報
     */
    void setDaihyoOndoGroup(DaihyoOndoGroup[] newDaihyoOndoGroup);


    /**
     * <p>[概 要] ユニット設定値情報件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユニット設定値情報件数
     */
    int getUnitSetupStatGroupNum();


    /**
     * <p>[概 要] ユニット設定値情報件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUnitSetupStatGroupNum ユニット設定値情報件数
     */
    void setUnitSetupStatGroupNum(int newUnitSetupStatGroupNum);


    /**
     * <p>[概 要] ユニット設定値情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユニット設定値情報
     */
    UnitSetupStatGroup[] getUnitSetupStatGroup();


    /**
     * <p>[概 要] ユニット設定値情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUnitSetupStatGroup ユニット設定値情報
     */
    void setUnitSetupStatGroup(UnitSetupStatGroup[] newUnitSetupStatGroup);
}

/*
 * $Log: ITemptSetupValGetInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */


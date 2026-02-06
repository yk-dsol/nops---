package jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 警報履歴取得応答パラメータです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public interface IReplyAlarmHistoryGetParamBO extends IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IReplyAlarmHistoryGetParamBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";


    /**
     * <p>[概 要] ビル警報表示件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル警報表示件数
     */
    int getBillAlarmDispCount();


    /**
     * <p>[概 要] ビル警報表示件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillAlarmDispCount ビル警報表示件数
     */
    void setBillAlarmDispCount(int newBillAlarmDispCount);


    /**
     * <p>[概 要] ビル警報表示情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル警報表示情報
     */
    BillAlarmDispInfo[] getBillAlarmDispInfo();


    /**
     * <p>[概 要] ビル警報表示情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillAlarmDispInfo ビル警報表示情報
     */
    void setBillAlarmDispInfo(BillAlarmDispInfo[] newBillAlarmDispInfo);

}

/*
 * $Log: IReplyAlarmHistoryGetParamBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */


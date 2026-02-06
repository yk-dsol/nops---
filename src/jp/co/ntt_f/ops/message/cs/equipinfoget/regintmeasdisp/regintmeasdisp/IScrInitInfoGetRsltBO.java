package jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 画面初期情報取得処理結果を表現するインターフェースです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public interface IScrInitInfoGetRsltBO extends IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IScrInitInfoGetRsltBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] 設備状態リスト情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEquipStatListInfoBO 設備状態リスト情報
     */
    void setEquipStatListInfoBO(ListInfoBO[] newEquipStatListInfoBO);


    /**
     * <p>[概 要] 監視収容状態リスト情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMonitorReceptStatListInfoBO 監視収容状態リスト情報
     */
    void setMonitorReceptStatListInfoBO(
                    ListInfoBO[] newMonitorReceptStatListInfoBO);


    /**
     * <p>[概 要] ビルランクリスト情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBlrankListInfoBO ビルランクリスト情報
     */
    void setBlrankListInfoBO(ListInfoBO[] newBlrankListInfoBO);


    /**
     * <p>[概 要] 定間隔計測取得間隔（秒単位）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRegIntMeasInterval 定間隔計測取得間隔（秒単位）
     */
    void setRegIntMeasInterval(long newRegIntMeasInterval);

}

/*
 * $Log: IScrInitInfoGetRsltBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
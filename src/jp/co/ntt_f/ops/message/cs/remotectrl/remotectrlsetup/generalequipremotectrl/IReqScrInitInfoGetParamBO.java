package jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl;

// CWK2-0151 SP 追加開始
import java.sql.Timestamp;
// CWK2-0151 SP 追加終了

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 画面初期情報取得要求パラメータです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>[履 歴] 2006/05/26 CWK2-0151 SP 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 * @author 2006/05/26 梅崎 聡 CWK2-0151 SP 故障対応
 */
public interface IReqScrInitInfoGetParamBO extends IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IReqScrInitInfoGetParamBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 定間隔計測取得(遠隔制御)の汎用コードマスタ取得コード値です。
     */
    String REGINTMEASGET_REMOTECTRL_TIMERINT_CODEPROP = "12";

    /**
     * 警報履歴取得の汎用コードマスタ取得コード値です。
     */
    String ALARM_HISTORY_TIMERINT_CODEPROP = "30";


    /**
     * <p>[概 要] 要求管理ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 要求管理ＩＤ
     */
    long getYoukyukId();


    /**
     * <p>[概 要] 要求管理ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYoukyukId 要求管理ＩＤ
     */
    void setYoukyukId(long newYoukyukId);


    /**
     * <p>[概 要] 監視装置ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ＩＤ
     */
    String getSotiId();


    /**
     * <p>[概 要] 監視装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ＩＤ
     */
    void setSotiId(String newSotiId);


    /**
     * <p>[概 要] 起動元区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 起動元区分
     */
    int getStartKbn();


    /**
     * <p>[概 要] 起動元区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newStartKbn 起動元区分
     */
    void setStartKbn(int newStartKbn);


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
 * $Log: IReqScrInitInfoGetParamBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */


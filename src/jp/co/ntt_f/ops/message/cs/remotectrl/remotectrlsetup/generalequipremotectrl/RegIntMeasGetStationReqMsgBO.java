package jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl;

// CWK2-0151 SP 追加開始
import java.sql.Timestamp;
// CWK2-0151 SP 追加終了

import jp.co.ntt_f.ops.common.constants.NullValueConstants;


/**
 * <p>[概 要] 定間隔計測取得常駐要求電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>[履 歴] CWK2-0012SP対応により追加。
              2006/05/26 CWK2-0151 SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 * @author 2006/04/11 伊藤正顕 CWK2-0012 SP 故障改修
 * @author 2006/05/26 梅崎 聡 CWK2-0151 SP 故障対応
 */
public class RegIntMeasGetStationReqMsgBO extends AbstractGeneralEquipRemoteCtrlReqMsgBO
                implements IReqRegIntMeasStartParamBO, IReqRegIntMeasResultGetParamBO,
                IReqScrInitInfoGetParamBO, IReplyRegIntMeasStartParamBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasGetStationReqMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 監視装置IDです。
     */
    private String sotiId = null;

    /**
     * 定間隔計測IDです。
     */
    private long teikankId = NullValueConstants.LONG_NULL;

    /**
     * 要求管理IDです。
     */
    private long youkyukId = NullValueConstants.LONG_NULL;

    /**
     * 起動元区分です。
     */
    private int startKbn = NullValueConstants.INT_NULL;

    /**
     * 計測端子有無フラグです。
     */
    private int keisokuTansiFlg = 0;

    //CWK2-0012SP 追加開始
    /**
     * 要求制限有無フラグです。
     */
    private boolean requestLimitFlg = false;

    /**
     * 要求制限エラー内容です。
     */
    private String requestLimitErrorNaiyo = null;
    //CWK2-0012SP 追加終了

    // CWK2-0151 SP 追加開始
    /**
     * 前回取得日時です。
     */
    private Timestamp beforeGetTime;
    // CWK2-0151 SP 追加終了


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RegIntMeasGetStationReqMsgBO() {

        super();
    }


    /**
     * <p>[概 要] 監視装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ID
     */
    public String getSotiId() {

        return sotiId;
    }


    /**
     * <p>[概 要] 監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ID
     */
    public void setSotiId(String newSotiId) {

        sotiId = newSotiId;
    }


    /**
     * <p>[概 要] 定間隔計測管理IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定間隔計測管理ID
     */
    public long getTeikankId() {

        return teikankId;
    }


    /**
     * <p>[概 要] 定間隔計測管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTeikankId 定間隔計測管理ID
     */
    public void setTeikankId(long newTeikankId) {

        teikankId = newTeikankId;

    }


    /**
     * <p>[概 要] 要求管理IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 要求管理ID
     */
    public long getYoukyukId() {

        return youkyukId;
    }


    /**
     * <p>[概 要] 要求管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYoukyukId 要求管理ID
     */
    public void setYoukyukId(long newYoukyukId) {

        youkyukId = newYoukyukId;
    }


    /**
     * <p>[概 要] 起動元区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 起動元区分
     */
    public int getStartKbn() {

        return startKbn;
    }


    /**
     * <p>[概 要] 起動元区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newStartKbn 起動元区分
     */
    public void setStartKbn(int newStartKbn) {

        startKbn = newStartKbn;
    }


    /**
     * <p>[概 要] 計測端子有無フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測端子有無フラグ
     */
    public int getKeisokuTansiFlg() {

        return keisokuTansiFlg;
    }


    /**
     * <p>[概 要] 計測端子有無フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuTansiFlg 計測端子有無フラグ
     */
    public void setKeisokuTansiFlg(int newKeisokuTansiFlg) {

        keisokuTansiFlg = newKeisokuTansiFlg;
    }


    /**
     * <p>[概 要] 要求制限有無フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0012SP対応により追加。</p>
     * @return 要求制限有無フラグ
     */
    public boolean getRequestLimitFlg() {

        return requestLimitFlg;
    }


    /**
     * <p>[概 要] 要求制限有無フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0012SP対応により追加。</p>
     * @param newRequestLimitFlg 要求制限有無フラグ
     */
    public void setRequestLimitFlg(boolean newRequestLimitFlg) {

        requestLimitFlg = newRequestLimitFlg;
    }


    /**
     * <p>[概 要] 要求制限エラー内容を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0012SP対応により追加。</p>
     * @return 要求制限エラー内容
     */
    public String getRequestLimitErrorNaiyo() {

        return requestLimitErrorNaiyo;
    }


    /**
     * <p>[概 要] 要求制限エラー内容を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0012SP対応により追加。</p>
     * @param newRequestLimitErrorNaiyo 要求制限エラー内容
     */
    public void setRequestLimitErrorNaiyo(String newRequestLimitErrorNaiyo) {

        requestLimitErrorNaiyo = newRequestLimitErrorNaiyo;
    }


    /**
     * <p>[概 要] 前回取得日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0151SP対応により追加。</p>
     * @return 前回取得日時
     */
    public Timestamp getBeforeGetTime() {

        return beforeGetTime;
    }


    /**
     * <p>[概 要] 前回取得日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0151SP対応により追加。</p>
     * @param newBeforeGetTime 前回取得日時
     */
    public void setBeforeGetTime(Timestamp newBeforeGetTime) {

        beforeGetTime = newBeforeGetTime;
    }


    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", teikankId = ");
        sb.append(teikankId);
        sb.append(", youkyukId = ");
        sb.append(youkyukId);
        sb.append(", startKbn = ");
        sb.append(startKbn);
        sb.append(", keisokuTansiFlg = ");
        sb.append(keisokuTansiFlg);
        //CWK2-0012SP 追加開始
        sb.append(", requestLimitFlg = ");
        sb.append(requestLimitFlg);
        sb.append(", requestLimitErrorNaiyo = ");
        sb.append(requestLimitErrorNaiyo);
        //CWK2-0012SP 追加終了
        // CWK2-0151 SP 追加開始
        sb.append(", beforeGetTime = ");
        sb.append(beforeGetTime);
        // CWK2-0151 SP 追加終了
        return sb.toString();
    }
}

/*
 * $Log: RegIntMeasGetStationReqMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
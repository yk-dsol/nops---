package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.generalequipremotectrl;

// CWK2-0151 SP 追加開始
import java.sql.Timestamp;
// CWK2-0151 SP 追加終了

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 一般設備遠隔制御結果の取得格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>[履 歴] 2006/05/26 CWK2-0151 SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 * @author 2006/05/26 梅崎 聡 CWK2-0151 SP 故障対応
 */
public final class GeneralEquipRemoteCtrlResultGetBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GeneralEquipRemoteCtrlResultGetBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 要求管理ＩＤです。
     */
    private long youkyukId = NullValueConstants.LONG_NULL;

    // CWK2-0151 SP 追加開始
    /**
     * 前回取得日時です。
     */
    private Timestamp beforeGetTime;

    //--------------------------------------------------------------------------
    /**
     * 一般設備遠隔制御結果IDです。
     */
    private long ipanRemcontlId = NullValueConstants.LONG_NULL;

    /**
     * 時計情報です。
     */
    private Timestamp time;

    /**
     * エラーCDです。
     */
    private String errorCd = null;

    /**
     * 制御不可情報CDです。
     */
    private String seigyofukainfoCd = null;

    /**
     * 制御不可情報名称です。
     */
    private String seigyofukainfoNm = null;

    /**
     * メッセージ内容です。
     */
    private String messageNyu = null;
    // CWK2-0151 SP 追加終了


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public GeneralEquipRemoteCtrlResultGetBO() {

    }


    /**
     * <p>[概 要] 要求管理ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYoukyukId 要求管理ＩＤ
     */
    public void setYoukyukId(long newYoukyukId) {

        youkyukId = newYoukyukId;
    }


    /**
     * <p>[概 要] 要求管理ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 要求管理ＩＤ
     */
    public long getYoukyukId() {

        return youkyukId;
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
     * <p>[概 要] 一般設備遠隔制御結果IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0151SP対応により追加。</p>
     * @return 一般設備遠隔制御結果ID
     */
    public long getIpanRemcontlId() {

        return ipanRemcontlId;
    }


    /**
     * <p>[概 要] 一般設備遠隔制御結果IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0151SP対応により追加。</p>
     * @param newIpanRemcontlId 一般設備遠隔制御結果ID
     */
    public void setIpanRemcontlId(long newIpanRemcontlId) {

        ipanRemcontlId = newIpanRemcontlId;
    }


    /**
     * <p>[概 要] 時計情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0151SP対応により追加。</p>
     * @return 時計情報
     */
    public Timestamp getTime() {

        return time;
    }


    /**
     * <p>[概 要] 時計情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0151SP対応により追加。</p>
     * @param newTime 時計情報
     */
    public void setTime(Timestamp newTime) {

        time = newTime;
    }


    /**
     * <p>[概 要] エラーCDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0151SP対応により追加。</p>
     * @return エラーCD
     */
    public String getErrorCd() {

        return errorCd;
    }


    /**
     * <p>[概 要] エラーCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0151SP対応により追加。</p>
     * @param newErrorCd エラーCD
     */
    public void setErrorCd(String newErrorCd) {

        errorCd = newErrorCd;
    }


    /**
     * <p>[概 要] 制御不可情報CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0151SP対応により追加。</p>
     * @return 制御不可情報CD
     */
    public String getSeigyofukainfoCd() {

        return seigyofukainfoCd;
    }


    /**
     * <p>[概 要] 制御不可情報CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0151SP対応により追加。</p>
     * @param newSeigyofukainfoCd 制御不可情報CD
     */
    public void setSeigyofukainfoCd(String newSeigyofukainfoCd) {

        seigyofukainfoCd = newSeigyofukainfoCd;
    }


    /**
     * <p>[概 要] 制御不可情報名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0151SP対応により追加。</p>
     * @return 制御不可情報名称
     */
    public String getSeigyofukainfoNm() {

        return seigyofukainfoNm;
    }


    /**
     * <p>[概 要] 制御不可情報名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0151SP対応により追加。</p>
     * @param newSeigyofukainfoNm 制御不可情報名称
     */
    public void setSeigyofukainfoNm(String newSeigyofukainfoNm) {

        seigyofukainfoNm = newSeigyofukainfoNm;
    }


    /**
     * <p>[概 要] メッセージ内容を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0151SP対応により追加。</p>
     * @return メッセージ内容
     */
    public String getMessageNyu() {

        return messageNyu;
    }


    /**
     * <p>[概 要] メッセージ内容を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0151SP対応により追加。</p>
     * @param newMessageNyu メッセージ内容
     */
    public void setMessageNyu(String newMessageNyu) {

        messageNyu = newMessageNyu;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("youkyukId = ");
        sb.append(youkyukId);
        sb.append(", beforeGetTime = ");
        sb.append(beforeGetTime);
        sb.append(", ipanRemcontlId = ");
        sb.append(ipanRemcontlId);
        sb.append(", time = ");
        sb.append(time);
        sb.append(", errorCd = ");
        sb.append(errorCd);
        sb.append(", seigyofukainfoCd = ");
        sb.append(seigyofukainfoCd);
        sb.append(", seigyofukainfoNm = ");
        sb.append(seigyofukainfoNm);
        sb.append(", messageNyu = ");
        sb.append(messageNyu);

        return sb.toString();
    }
}

/*
 * $Log: GeneralEquipRemoteCtrlResultGetBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */


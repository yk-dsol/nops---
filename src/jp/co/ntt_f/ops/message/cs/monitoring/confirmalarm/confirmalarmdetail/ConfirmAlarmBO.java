package jp.co.ntt_f.ops.message.cs.monitoring.confirmalarm.confirmalarmdetail;

import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;


/**
 * <p>[概 要] 警報確認の要求電文クラスです。</p>
 * <p>[詳 細] 警報確認の要求のためのＣＳ電文クラスです。</p>
 * <p>[備 考] 警報確認の要求がこのクラスを通じてサーバ側へ渡されます。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大畑 康一
 */
public class ConfirmAlarmBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ConfirmAlarmBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 電文IDです。
     */
    public static final String CONFIRM_MESSAGE_ID = "BA02001";

    /**
     * 一時格納用警報IDです。
     */
    private long tempAlarmID = NullValueConstants.LONG_NULL;

    /**
     * 警報確認詳細のSYSDATE(「はい」ボタン押下日時)です。
     */
    private String sysDate;

    /**
     * 警報確認詳細格納リストです。
     */
    private List detailList = new ArrayList();

    /**
     * イベント履歴格納リストです。
     */
    private List eventList = new ArrayList();

    /**
     * 警報確認詳細のビルIDです。
     */
    private String buildID;


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ConfirmAlarmBO() {
        super();
    }

    /**
     * <p>[概 要] 一時格納用警報IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] tempAlarmID : 警報IDを一時格納するために使用。</p>
     * @param newTempAlarmID 一時格納用警報ID
     */
    public void setTempAlarmID(long newTempAlarmID) {
        tempAlarmID = newTempAlarmID;
    }

    /**
     * <p>[概 要] 一時格納用警報IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] tempAlarmID : 警報IDを一時格納するために使用。</p>
     * @return 一時格納用警報ID
     */
    public long getTempAlarmID() {
        return tempAlarmID;
    }

    /**
     * <p>[概 要] SYSDATE(「はい」ボタン押下日時)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSysDate SYSDATE(「はい」ボタン押下日時)
     */
    public void setSysDate(String newSysDate) {
        sysDate = newSysDate;
    }

    /**
     * <p>[概 要] SYSDATE(「はい」ボタン押下日時)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return SYSDATE(「はい」ボタン押下日時)
     */
    public String getSysDate() {
        return sysDate;
    }

    /**
     * <p>[概 要] 警報確認詳細リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDetailList 警報確認詳細リスト
     */
    public void setDetailList(List newDetailList) {
        detailList = newDetailList;
    }

    /**
     * <p>[概 要] 警報確認詳細リストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報確認詳細リスト
     */
    public List getDetailList() {
        return detailList;
    }

    /**
     * <p>[概 要] イベント履歴リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEventList イベント履歴リスト
     */
    public void setEventList(List newEventList) {
        eventList = newEventList;
    }

    /**
     * <p>[概 要] イベント履歴リストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return イベント履歴リスト
     */
    public List getEventList() {
        return eventList;
    }

    /**
     * <p>[概 要] ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBuildID ビルID
     */
    public void setBuildID(String newBuildID) {
        buildID = newBuildID;
    }

    /**
     * <p>[概 要] ビルIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルID
     */
    public String getBuildID() {
        return buildID;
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

        sb.append(", tempAlarmID = ");
        sb.append(tempAlarmID);
        sb.append(", sysDate = ");
        sb.append(sysDate);

        sb.append(", detailList = {");
        int size = (detailList != null ? detailList.size() : 0);
        for (int i = 0; i < size; i++) {
            if (0 < i) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append("{");
            sb.append(detailList.get(i).toString());
            sb.append("}");
        }
        sb.append("}");
        sb.append(", eventList = {");
        int eListSize = (eventList != null ? eventList.size() : 0);
        for (int i = 0; i < eListSize; i++) {
            if (0 < i) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append("{");
            sb.append(eventList.get(i).toString());
            sb.append("}");
        }
        sb.append("}");

        sb.append(", buildID = ");
        sb.append(buildID);

        return sb.toString();
    }
}

/*
 * $Log: ConfirmAlarmBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
package jp.co.ntt_f.ops.message.cs.monitoring.powerfailmonitor.powerfailerase;

import java.util.List;
import java.util.ArrayList;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;

/**
 * <p>[概 要] 停電消去要求電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/22 v2_2-18 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/22 松宮 亜希 初版
 */
public class PowerfailEraseReqMsgBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailEraseReqMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * この電文の電文ＩＤです。
     */
    public static final String MESSAGE_ID = "BA21002";

    /**
     * 停電消去詳細情報です。
     */
    private List powerfailEraseDetailList = new ArrayList();

    /**
     * イベント履歴登録情報です。
     */
    private List eventHistoryEntryList = new ArrayList();

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public PowerfailEraseReqMsgBO() {
        super();
        setMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] 停電消去詳細情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電消去詳細情報
     */
    public List getPowerfailEraseDetailList() {
        return powerfailEraseDetailList;
    }

    /**
     * <p>[概 要] 停電消去詳細情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPowerfailConfirmDetailList 停電消去詳細情報
     */
    public void setPowerfailEraseDetailList(List newPowerfailConfirmDetailList) {
        powerfailEraseDetailList = newPowerfailConfirmDetailList;
    }

    /**
     * <p>[概 要] イベント履歴登録情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return イベント履歴登録情報
     */
    public List getEventHistoryEntryList() {
        return eventHistoryEntryList;
    }

    /**
     * <p>[概 要] イベント履歴登録情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEventHistoryEntryList イベント履歴登録情報
     */
    public void setEventHistoryEntryList(List newEventHistoryEntryList) {
        eventHistoryEntryList = newEventHistoryEntryList;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] "name = value, name = value, ..." の書式で全てのパラメータの内容を
     *            書式編集した文字列を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();

        sb.append(super.toString());

        // 停電消去詳細情報
        sb.append(", powerfailEraseDetailList = {");
        int count = powerfailEraseDetailList.size();
        for (int i = 0; i < count; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append("[" + i + "] = ");
            sb.append("{");
            sb.append(powerfailEraseDetailList.get(i).toString());
            sb.append("}");
        }
        sb.append("}");

        // イベント履歴登録情報
        sb.append(", eventHistoryEntryList = {");
        count = eventHistoryEntryList.size();
        for (int i = 0; i < count; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append("[" + i + "] = ");
            sb.append("{");
            sb.append(eventHistoryEntryList.get(i).toString());
            sb.append("}");
        }

        return sb.toString();
    }

}

/*
 * $Log: PowerfailEraseReqMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

package jp.co.ntt_f.ops.message.cs.monitoring.powerfailmonitor.powerfailconfirm;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;

/**
 * <p>[概 要] 停電確認要求電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/16 v2_2-18 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/16 松宮 亜希 初版
 */
public class PowerfailConfirmReqMsgBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailConfirmReqMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * この電文の電文ＩＤです。
     */
    public static final String MESSAGE_ID = "BA21003";

    /**
     * システム日付です。
     */
    private Timestamp sysdate = null;

    /**
     * 停電確認情報です。
     */
    private List powerfailConfirmList = new ArrayList();

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public PowerfailConfirmReqMsgBO() {
        super();
        setMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] システム日付を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return システム日付
     */
    public Timestamp getSysdate() {
        return sysdate;
    }

    /**
     * <p>[概 要] システム日付を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSysdate システム日付
     */
    public void setSysdate(Timestamp newSysdate) {
        sysdate = newSysdate;
    }

    /**
     * <p>[概 要] 停電確認情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電確認情報
     */
    public List getPowerfailConfirmList() {
        return powerfailConfirmList;
    }

    /**
     * <p>[概 要] 停電確認情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPowerfailConfirmList 停電確認情報
     */
    public void setPowerfailConfirmList(List newPowerfailConfirmList) {
        powerfailConfirmList = newPowerfailConfirmList;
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

        // システム日付
        sb.append(", sysdate = ");
        sb.append(sysdate);
        // 停電確認情報
        sb.append(", powerfailConfirmList = {");
        int count = powerfailConfirmList.size();
        for (int i = 0; i < count; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append("[" + i + "] = ");
            sb.append("{");
            sb.append(powerfailConfirmList.get(i).toString());
            sb.append("}");
        }
        sb.append("}");

        return sb.toString();
    }

}

/*
 * $Log: PowerfailConfirmReqMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

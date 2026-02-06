package jp.co.ntt_f.ops.operation.mdb.equipinfoget.regintmeasreq.regintmeasreq;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 定間隔計測開始要求電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
public class RegIntMeasStartReqBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasStartReqBO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 定間隔計測開始要求のJMS QUEUE の JNDI名です。
     */
    public static final String QUEUE = "jms/RegIntMeasStartReqAcceptMDBQueue";

    /**
     * 電文IDです。
     */
    public static final String MESSAGE_ID = "LC1001";

    /**
     * ビルIDです。
     */
    private String billId;

    /**
     * 対象情報転送装置数です。
     */
    private int groupNum = NullValueConstants.INT_NULL;

    /**
     * 繰り返し部のリストです。
     */
    private RegIntMeasStartReqGroup[] groupList;

    /**
     * コンストラクタです。
     */
    public RegIntMeasStartReqBO() {
        super();
        setMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 対象の電文
     */
    public RegIntMeasStartReqBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
        setMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] ビルIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルID
     */
    public String getBillId() {
        return billId;
    }

    /**
     * <p>[概 要] ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルID
     */
    public void setBillId(String newBillId) {
        billId = newBillId;
    }

    /**
     * <p>[概 要] 対象情報転送装置数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対象情報転送装置数
     */
    public int getGroupNum() {
        return groupNum;
    }

    /**
     * <p>[概 要] 繰り返し部のリストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 繰り返し部のリスト
     */
    public RegIntMeasStartReqGroup[] getGroupList() {
        return groupList;
    }

    /**
     * <p>[概 要] 繰り返し部のリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGroupList 繰り返し部
     */
    public void setGroupList(RegIntMeasStartReqGroup[] newGroupList) {
        groupList = newGroupList;
        groupNum = newGroupList.length;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append(super.toString());
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", groupNum = ");
        sb.append(groupNum);
        sb.append(", groupList = ");
        if (groupList != null) {
            sb.append("{");
            for (int i = 0; i < groupList.length; i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append("[");
                sb.append(i);
                sb.append("] = ");
                sb.append(groupList[i]);
            }
            sb.append("}");
        } else {
            sb.append(groupList);
        }

        return sb.toString();
    }

}

/*
 * $Log: RegIntMeasStartReqBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
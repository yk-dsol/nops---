package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdispoutsdconnect;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;

/**
 * <p>[概 要] 定間隔計測表示開始要求電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福島 徹
 */
public final class RegIntMeasDispStartReqMsgBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasDispStartReqMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * BusinessComponentContextに設定する時のキー名です。
     */
    public static final String PARAM_KEY = "REGINTMEASDISPSTARTREQMSGBO_PARAM_KEY";

    /**
     * ビルIDです。
     */
    private String billId;

    /**
     * 対象情報転送装置数です。
     */
    private int groupNum = 0;

    /**
     * 繰り返し部です。
     */
    private RegIntMeasDispStartReqMsgGroup[] group;


    /**
     * コンストラクタです。
     */
    public RegIntMeasDispStartReqMsgBO() {
        super();
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 対象の電文
     */
    public RegIntMeasDispStartReqMsgBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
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
     * <p>[概 要] 対象情報転送装置数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対象情報転送装置数
     */
    public int getGroupNum() {
        return groupNum;
    }


    /**
     * <p>[概 要] 繰り返し部を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 繰り返し部
     */
    public RegIntMeasDispStartReqMsgGroup[] getGroupList() {
        return group;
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
     * <p>[概 要] 繰り返し部を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGroup 繰り返し部
     */
    public void setGroupList(RegIntMeasDispStartReqMsgGroup[] newGroup) {
        group = newGroup;
        groupNum = newGroup.length;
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
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", groupNum = ");
        sb.append(groupNum);
        sb.append(", group = ");
        if (group != null) {
            sb.append("{");
            for (int i = 0; i < group.length; i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append("[");
                sb.append(String.valueOf(i));
                sb.append("] = ");
                sb.append(group[i].toString());
            }
            sb.append("}");
        } else {
            sb.append(group);
        }

        return sb.toString();
    }

}

/*
 * $Log: RegIntMeasDispStartReqMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
package jp.co.ntt_f.ops.mediation.common.bizcomponent.measinfogetchg;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 計測情報取得変換応答電文クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.3.1</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 長野 初美
 */
public class MeasInfoGetChgReplyBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MeasInfoGetChgReplyBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * BusinessComponentContextに設定する時のキー名です。
     */
    public static final String PARAM_KEY = "MEASINFOGETCHGREPLYBO_PARAM_KEY";

    /**
     * 繰り返しのリストです。
     */
    private MeasInfoGetChgReplyGroupList groupList
                                    = new MeasInfoGetChgReplyGroupList();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MeasInfoGetChgReplyBO() {
    }

    /**
     * <p>[概 要] 繰り返しのリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 繰り返しのリスト
     */
    public MeasInfoGetChgReplyGroupList getGroupList() {
        return groupList;
    }

    /**
     * <p>[概 要] 繰り返しのリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGroupList 繰り返しのリスト
     */
    public void setGroupList(MeasInfoGetChgReplyGroupList newGroupList) {
        groupList = newGroupList;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("groupList = ");
        if (!groupList.isEmpty()) {
            sb.append("{");
            for (int i = 0, size = groupList.size(); i < size; i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append("[");
                sb.append(i);
                sb.append("] = ");
                sb.append(groupList.get(i));
            }
            sb.append("}");
        } else {
            sb.append(groupList);
        }

        return sb.toString();

    }
}

/*
 * $Log: MeasInfoGetChgReplyBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

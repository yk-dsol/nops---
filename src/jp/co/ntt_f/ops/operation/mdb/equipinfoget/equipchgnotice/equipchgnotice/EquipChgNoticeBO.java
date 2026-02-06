package jp.co.ntt_f.ops.operation.mdb.equipinfoget.equipchgnotice.equipchgnotice;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 設備変更通知電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 長野 初美
 */
public class EquipChgNoticeBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipChgNoticeBO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 設備変更通知のJMS QUEUE の JNDI名です。
     */
    public static final String QUEUE = "jms/EquipChgNoticeMDBQueue";

    /**
     * 電文 ID です。
     */
    public static final String MESSAGE_ID = "LC1012";

    /**
     * 「開始」を表す開始・終了識別です。
     */
    public static final int START = 1;

    /**
     * 「終了」を表す開始・終了識別です。
     */
    public static final int END = 2;

    /**
     * 開始・終了識別
     */
    private int startEndSbt = NullValueConstants.INT_NULL;

    /**
     * 監視依頼 ID です。
     */
    private long kansiIraiId = NullValueConstants.LONG_NULL;

    /**
     * 繰り返し数です。
     */
    private int groupNum = 0;

    /**
     * 繰り返し部のリストです。
     */
    private EquipChgNoticeGroup[] groupList;

    /**
     * コンストラクタです。
     */
    public EquipChgNoticeBO() {
        super();
        setMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 対象の電文
     */
    public EquipChgNoticeBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] 開始・終了識別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 開始・終了識別
     */
    public int getStartEndSbt() {
        return startEndSbt;
    }

    /**
     * <p>[概 要] 開始・終了識別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newStartEndSbt 開始・終了識別
     */
    public void setStartEndSbt(int newStartEndSbt) {
        startEndSbt = newStartEndSbt;
    }

    /**
     * <p>[概 要] 監視依頼 ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視依頼 ID
     */
    public long getKansiIraiId() {
        return kansiIraiId;
    }

    /**
     * <p>[概 要] 監視依頼 ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKansiIraiId 監視依頼 ID
     */
    public void setKansiIraiId(long newKansiIraiId) {
        kansiIraiId = newKansiIraiId;
    }

    /**
     * <p>[概 要] 繰り返し数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 繰り返し数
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
    public EquipChgNoticeGroup[] getGroupList() {
        return groupList;
    }

    /**
     * <p>[概 要] 繰り返し部のリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGroupList 繰り返し部
     */
    public void setGroupList(EquipChgNoticeGroup[] newGroupList) {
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
        sb.append(", startEndSbt = ");
        sb.append(startEndSbt);
        sb.append(", kansiIraiId = ");
        sb.append(kansiIraiId);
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
 * $Log: EquipChgNoticeBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
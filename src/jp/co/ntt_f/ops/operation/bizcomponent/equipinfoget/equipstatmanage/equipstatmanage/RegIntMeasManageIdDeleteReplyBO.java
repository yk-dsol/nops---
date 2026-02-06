package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;

/**
 * <p>[概 要] 定間隔計測管理ID削除応答電文クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 */
public class RegIntMeasManageIdDeleteReplyBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasManageIdDeleteReplyBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * BusinessComponentContextに設定する時のキー名です。
     */
    public static final String PARAM_KEY = "REGINTMEASMANAGEIDDELETEREPLYBO_PARAM_KEY";

    /**
     * 正常(=0)を表す処理結果です。
     */
    public static final int PROCRESULT_NORMAL = 0;

    /**
     * 他に要求中(=1)を表す処理結果です。
     */
    public static final int PROCRESULT_DEMANDING = 1;

    /**
     * 定間隔計測ID不正(=9)を表す処理結果です。
     */
    public static final int PROCRESULT_INCORRECT = 9;

    /**
     * 対象情報転送装置数です。
     */
    private int groupNum = 0;

    /**
     * 繰り返し部です。
     */
    private RegIntMeasManageIdDeleteReplyGroup[] group;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RegIntMeasManageIdDeleteReplyBO() {
        super();
    }

    /**
     * <p>[概 要] コピーコンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 対象の電文
     */
    public RegIntMeasManageIdDeleteReplyBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] 対象情報転送装置数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対象情報転送装置数
     */
    public int getGroupNum() {
        return groupNum;
    }

    /**
     * <p>[概 要] 繰り返し部を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 繰り返し部
     */
    public RegIntMeasManageIdDeleteReplyGroup[] getGroupList() {
        return group;
    }

    /**
     * <p>[概 要] 繰り返し部を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGroup 繰り返し部
     */
    public void setGroup(RegIntMeasManageIdDeleteReplyGroup[] newGroup) {
        this.group = newGroup;
        this.groupNum = group.length;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append(super.toString());
        sb.append(", groupNum = ");
        sb.append(groupNum);
        if (group != null) {
            for (int i = 0; i < group.length; i++) {
                sb.append(", ");
                sb.append(group[i].toString());
            }
        } else {
            sb.append(", group = null");
        }

        return sb.toString();
    }

}

/*
 * $Log: RegIntMeasManageIdDeleteReplyBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
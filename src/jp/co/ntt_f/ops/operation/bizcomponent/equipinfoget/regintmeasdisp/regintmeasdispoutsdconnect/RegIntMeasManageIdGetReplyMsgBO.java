package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdispoutsdconnect;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;


/**
 * <p>[概 要] 定間隔計測管理ＩＤ取得応答電文ＢＯクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/18 伊藤正顕 CWK2-0023SP対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福島 徹
 * @author 2006/04/18 伊藤正顕 CWK2-0023SP 故障改修
 */
public class RegIntMeasManageIdGetReplyMsgBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasManageIdGetReplyMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * BusinessComponentContextに設定する時のキー名です。
     */
    public static final String PARAM_KEY = "REGINTMEASMANAGEIDGETREPLYMSGBO_PARAM_KEY";

    /**
     * 正常(=0)を表すステータスです。
     */
    public static final int STATUS_NORMAL = 0;

    /**
     * 異常(=1)を表すステータスです。
     */
    public static final int STATUS_ERROR = 1;

    /**
     * 正常(=0)を表すエラー内容です。
     */
    public static final int PROCRESULT_NORMAL = 0;

    /**
     * 既に要求中(=1)を表すエラー内容です。
     */
    public static final int PROCRESULT_DEMANDING = 1;

    /**
     * 対象情報転送装置なし(=9)を表すエラー内容です。
     */
    public static final int PROCRESULT_NODATA = 9;

    //CWK2-0023SP 追加開始
    /**
     * 表示数上限エラー(=10)を表すエラー内容です。
     */
    public static final int PROCRESULT_DISPLAY_LIMIT = 10;

    /**
     * 要求数上限エラー(=11)を表すエラー内容です。
     */
    public static final int PROCRESULT_REQUEST_LIMIT = 11;
    //CWK2-0023SP 追加終了

    /**
     * ステータスです。
     */
    private int status = NullValueConstants.INT_NULL;

    /**
     * エラー内容です。
     */
    private int errorNaiyo = NullValueConstants.INT_NULL;

    /**
     * 対象情報転送装置数です。
     */
    private int groupNum = 0;

    /**
     * 繰り返し部です。
     */
    private RegIntMeasManageIdGetReplyMsgGroup[] group;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RegIntMeasManageIdGetReplyMsgBO() {

        super();
    }


    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 要求電文
     */
    public RegIntMeasManageIdGetReplyMsgBO(AbstractCsMessage requestMessage) {

        super(requestMessage);
    }


    /**
     * <p>[概 要] ステータス を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ステータス
     */
    public int getStatus() {

        return status;
    }


    /**
     * <p>[概 要] エラー内容 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エラー内容
     */
    public int getErrorNaiyo() {

        return errorNaiyo;
    }


    /**
     * <p>[概 要] ステータス を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newStatus ステータス
     */
    public void setStatus(int newStatus) {

        this.status = newStatus;
    }


    /**
     * <p>[概 要] エラー内容 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newErrorNaiyo エラー内容
     */
    public void setErrorNaiyo(int newErrorNaiyo) {

        this.errorNaiyo = newErrorNaiyo;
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
    public RegIntMeasManageIdGetReplyMsgGroup[] getGroupList() {
        return group;
    }

    /**
     * <p>[概 要] 繰り返し部を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGroup 繰り返し部
     */
    public void setGroupList(RegIntMeasManageIdGetReplyMsgGroup[] newGroup) {
        this.group = newGroup;
        this.groupNum = group.length;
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
        sb.append(", status = ");
        sb.append(status);
        sb.append(", errorNaiyo = ");
        sb.append(errorNaiyo);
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
 * $Log: RegIntMeasManageIdGetReplyMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
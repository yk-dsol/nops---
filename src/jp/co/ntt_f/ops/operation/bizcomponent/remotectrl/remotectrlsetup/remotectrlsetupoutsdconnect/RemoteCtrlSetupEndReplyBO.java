package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.remotectrlsetupoutsdconnect;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;


/**
 * <p>[概 要] 遠隔制御設定終了応答電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public class RemoteCtrlSetupEndReplyBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemoteCtrlSetupEndReplyBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * BusinessComponentContextに設定する時のキー名です。
     */
    public static final String PARAM_KEY = "REMOTECTRLSETUPENDREPLYBO_PARAM_KEY";

    /**
     * ステータス（正常）です。
     */
    public static final String STATUS_NORMAL = "0";

    /**
     * ステータス（異常）です。
     */
    public static final String STATUS_ERROR = "1";

    /**
     * ステータスです。
     */
    private String status = null;

    /**
     * エラー内容です。
     */
    private int errorNaiyo = NullValueConstants.INT_NULL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RemoteCtrlSetupEndReplyBO() {

        super();
    }


    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 要求電文
     */
    public RemoteCtrlSetupEndReplyBO(AbstractCsMessage requestMessage) {

        super(requestMessage);
    }


    /**
     * <p>[概 要] ステータス を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ステータス
     */
    public String getStatus() {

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
    public void setStatus(String newStatus) {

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
        return sb.toString();
    }

}

/*
 * $Log: RemoteCtrlSetupEndReplyBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.remotectrlsetupoutsdconnect;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;


/**
 * <p>[概 要] 遠隔制御設定開始応答電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public class RemoteCtrlSetupStartReplyBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemoteCtrlSetupStartReplyBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * BusinessComponentContextに設定する時のキー名です。
     */
    public static final String PARAM_KEY = "REMOTECTRLSETUPSTARTREPLYBO_PARAM_KEY";

    /**
     * ステータス（正常）です。
     */
    public static final String STATUS_NORMAL = "0";

    /**
     * ステータス（異常）です。
     */
    public static final String STATUS_ERROR = "1";

    /**
     * 遠隔制御設定ＩＤです。
     */
    private long enkseId = NullValueConstants.LONG_NULL;

    /**
     * ステータスです。
     */
    private String status = null;

    /**
     * 状態区分です。
     */
    private int statusKbn = NullValueConstants.INT_NULL;

    /**
     * 要求管理ＩＤです。
     */
    private long youkyukId = NullValueConstants.LONG_NULL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RemoteCtrlSetupStartReplyBO() {

        super();
    }


    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 要求電文
     */
    public RemoteCtrlSetupStartReplyBO(AbstractCsMessage requestMessage) {

        super(requestMessage);
    }


    /**
     * <p>[概 要] 遠隔制御設定ＩＤ を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遠隔制御設定ＩＤ
     */
    public long getEnkseId() {

        return enkseId;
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
     * <p>[概 要] 状態区分 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 状態区分
     */
    public int getStatusKbn() {

        return statusKbn;
    }


    /**
     * <p>[概 要] 要求管理ＩＤ を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 要求管理ＩＤ
     */
    public long getYoukyukId() {

        return youkyukId;
    }


    /**
     * <p>[概 要] 遠隔制御設定ＩＤ を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEnkseId 遠隔制御設定ＩＤ
     */
    public void setEnkseId(long newEnkseId) {

        this.enkseId = newEnkseId;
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
     * <p>[概 要] 状態区分 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newStatusKbn 状態区分
     */
    public void setStatusKbn(int newStatusKbn) {

        this.statusKbn = newStatusKbn;
    }


    /**
     * <p>[概 要] 要求管理ＩＤ を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYoukyukId 要求管理ＩＤ
     */
    public void setYoukyukId(long newYoukyukId) {

        this.youkyukId = newYoukyukId;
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
        sb.append(", enkseId = ");
        sb.append(enkseId);
        sb.append(", status = ");
        sb.append(status);
        sb.append(", statusKbn = ");
        sb.append(statusKbn);
        sb.append(", youkyukId = ");
        sb.append(youkyukId);
        return sb.toString();
    }

}

/*
 * $Log: RemoteCtrlSetupStartReplyBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
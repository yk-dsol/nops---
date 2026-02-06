package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.remotectrlsetupoutsdconnect;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;


/**
 * <p>[概 要] 遠隔制御設定終了要求電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public class RemoteCtrlSetupEndReqBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemoteCtrlSetupEndReqBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * BusinessComponentContextに設定する時のキー名です。
     */
    public static final String PARAM_KEY = "REMOTECTRLSETUPENDREQBO_PARAM_KEY";

    /**
     * 起動元区分（画面終了処理）です。
     */
    public static final int STARTKBN_SCR_END = 1;

    /**
     * 起動元区分（保守支援Web起動受付処理）です。
     */
    public static final int STARTKBN_HWEB_ACCEPT = 2;

    /**
     * 再処理フラグ（１回目）です。
     */
    public static final int REPROC_FLG_FIRST = 1;

    /**
     * 再処理フラグ（２回目）です。
     */
    public static final int REPROC_FLG_SECOND = 2;

    /**
     * 遠隔制御設定ＩＤ です。
     */
    private long enkseId = NullValueConstants.LONG_NULL;

    /**
     * 画面ＩＤ です。
     */
    private String gamenId = null;

    /**
     * セッションＩＤ です。
     */
    private String sessionId = null;

    /**
     * 起動元区分 です。
     */
    private int bootKbn = NullValueConstants.INT_NULL;

    /**
     * 保守Web識別フラグ です。
     */
    private int hWebFlg = NullValueConstants.INT_NULL;

    /**
     * 再処理フラグ です。
     */
    private int reProcFlg = NullValueConstants.INT_NULL;


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RemoteCtrlSetupEndReqBO() {

        super();
    }


    /**
     * <p>[概 要] コピーコンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 要求電文
     */
    public RemoteCtrlSetupEndReqBO(AbstractCsMessage requestMessage) {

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
     * <p>[概 要] 画面ＩＤ を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 画面ＩＤ
     */
    public String getGamenId() {

        return gamenId;
    }


    /**
     * <p>[概 要] セッションＩＤ を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return セッションＩＤ
     */
    public String getSessionId() {

        return sessionId;
    }


    /**
     * <p>[概 要] 起動元区分 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 起動元区分
     */
    public int getBootKbn() {

        return bootKbn;
    }


    /**
     * <p>[概 要] 保守Web識別フラグ を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保守Web識別フラグ
     */
    public int getHWebFlg() {

        return hWebFlg;
    }


    /**
     * <p>[概 要] 再処理フラグ を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 再処理フラグ
     */
    public int getReProcFlg() {

        return reProcFlg;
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
     * <p>[概 要] 画面ＩＤ を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGamenId 画面ＩＤ
     */
    public void setGamenId(String newGamenId) {

        this.gamenId = newGamenId;
    }


    /**
     * <p>[概 要] セッションＩＤ を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSessionId セッションＩＤ
     */
    public void setSessionId(String newSessionId) {

        this.sessionId = newSessionId;
    }


    /**
     * <p>[概 要] 起動元区分 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBootKbn 起動元区分
     */
    public void setBootKbn(int newBootKbn) {

        this.bootKbn = newBootKbn;
    }


    /**
     * <p>[概 要] 保守Web識別フラグ を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHWebFlg 保守Web識別フラグ
     */
    public void setHWebFlg(int newHWebFlg) {

        this.hWebFlg = newHWebFlg;
    }


    /**
     * <p>[概 要] 再処理フラグ を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReProcFlg 再処理フラグ
     */
    public void setReProcFlg(int newReProcFlg) {

        this.reProcFlg = newReProcFlg;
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
        sb.append(", gamenId = ");
        sb.append(gamenId);
        sb.append(", sessionId = ");
        sb.append(sessionId);
        sb.append(", bootKbn = ");
        sb.append(bootKbn);
        sb.append(", hWebFlg = ");
        sb.append(hWebFlg);
        sb.append(", reProcFlg = ");
        sb.append(reProcFlg);
        return sb.toString();
    }
}

/*
 * $Log: RemoteCtrlSetupEndReqBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
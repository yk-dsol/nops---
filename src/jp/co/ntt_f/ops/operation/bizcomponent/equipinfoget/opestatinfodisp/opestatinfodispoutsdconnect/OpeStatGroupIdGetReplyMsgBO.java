package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfodisp.opestatinfodispoutsdconnect;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;


/**
 * <p>[概 要] 運転状態グループＩＤ取得応答電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/10 伊藤 正顕 CWK2-0009 SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 * @author 2006/04/10 伊藤 正顕 CWK2-0009 SP 故障対応
 */
public final class OpeStatGroupIdGetReplyMsgBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatGroupIdGetReplyMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * BusinessComponentContextに設定する時のキー名です。
     */
    public static final String PARAM_KEY = "OPESTATGROUPIDGETREPLYMSGBO_PARAM_KEY";

    /**
     * 正常時の処理結果です。
     */
    public static final int SHORIKEKKA_NORMAL = 0;

    /**
     * 既に要求中の処理結果です。
     */
    public static final int SHORIKEKKA_YOKYU = 1;

    /**
     * DI 発生中の処理結果です。
     */
    public static final int SHORIKEKKA_DI = 2;

    /**
     * 手動遠隔試験中の処理結果です。
     */
    public static final int SHORIKEKKA_HAND_REMOTE_TEST = 3;

    /**
     * 手元試験中の処理結果です。
     */
    public static final int SHORIKEKKA_HAND_TEST = 4;

    /**
     * 自動遠隔試験中の処理結果です。
     */
    public static final int SHORIKEKKA_AUTO_REMOTE_TEST = 5;

    /**
     * 対象監視装置なしの処理結果です。
     */
    public static final int SHORIKEKKA_NO_TARGET = 9;

    //CWK2-0009SP 追加開始
    /**
     * 表示数上限エラー(=10)を表す処理結果です。
     */
    public static final int DISPLAY_LIMIT_ERROR = 10;

    /**
     * 要求数上限エラー(=11)を表す処理結果です。
     */
    public static final int REQUEST_LIMIT_ERROR = 11;
    //CWK2-0009SP 追加終了

    /**
     * 処理結果です。
     */
    private int shoriKekka = NullValueConstants.INT_NULL;

    /**
     * 運転状態グループＩＤです。
     */
    private long untngId = NullValueConstants.LONG_NULL;

    /**
     * 要求管理ＩＤです。
     */
    private long youkyukId = NullValueConstants.LONG_NULL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OpeStatGroupIdGetReplyMsgBO() {

        super();
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRequestMessage 運転状態グループＩＤ取得要求電文
     */
    public OpeStatGroupIdGetReplyMsgBO(AbstractCsMessage newRequestMessage) {

        super(newRequestMessage);
    }


    /**
     * <p>[概 要] 処理結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理結果
     */
    public int getShoriKekka() {

        return shoriKekka;
    }


    /**
     * <p>[概 要] 処理結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newShoriKekka 処理結果
     */
    public void setShoriKekka(int newShoriKekka) {

        shoriKekka = newShoriKekka;
    }


    /**
     * <p>[概 要] 運転状態グループＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態グループＩＤ
     */
    public long getUntngId() {

        return untngId;
    }


    /**
     * <p>[概 要] 運転状態グループＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUntngId 運転状態グループＩＤ
     */
    public void setUntngId(long newUntngId) {

        untngId = newUntngId;
    }


    /**
     * <p>[概 要] 要求管理ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 要求管理ＩＤ
     */
    public long getYoukyukId() {

        return youkyukId;
    }


    /**
     * <p>[概 要] 要求管理ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYoukyukId 要求管理ＩＤ
     */
    public void setYoukyukId(long newYoukyukId) {

        youkyukId = newYoukyukId;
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
        sb.append(", shoriKekka = ");
        sb.append(shoriKekka);
        sb.append(", untngId = ");
        sb.append(untngId);
        sb.append(", youkyukId = ");
        sb.append(youkyukId);

        return sb.toString();
    }

}

/*
 * $Log: OpeStatGroupIdGetReplyMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
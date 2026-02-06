package jp.co.ntt_f.ops.mediation.common.bizcomponent.retry;

/**
 * <p>[概 要] リトライ機能の定数定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
public final class RetryConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RetryConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 処理開始時のメッセージIDです。
     */
    static final String MSG_ID_START = "LZ00106";

    /**
     * 処理終了時のメッセージIDです。
     */
    static final String MSG_ID_END = "LZ00107";

    /**
     * 診断情報収集リトライタイマ値の業務コード値です。
     */
    public static final String OPRT_CD_CHECK = "565";

    /**
     * 自動遠隔試験要求リトライタイマ値の業務コード値です。
     */
    public static final String OPRT_CD_AUTO_REMOTE_REQ = "585";

    /**
     * 自動遠隔試験診断採取リトライタイマ値の業務コード値です。
     */
    public static final String OPRT_CD_AUTO_REMOTE_CHECK = "586";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private RetryConstants() {
    }

}

/*
 * $Log: RetryConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
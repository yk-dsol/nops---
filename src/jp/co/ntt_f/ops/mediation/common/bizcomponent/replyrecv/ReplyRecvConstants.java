package jp.co.ntt_f.ops.mediation.common.bizcomponent.replyrecv;

/**
 * <p>[概 要] 応答受信機能の定数定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
public final class ReplyRecvConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ReplyRecvConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 処理開始時のメッセージIDです。
     */
    static final String MSG_ID_START = "LZ00106";

    /**
     * 処理終了時のメッセージIDです。
     */
    static final String MSG_ID_END = "LZ00107";

    /**
     * 定時計測開始応答タイムアウトの業務コード値です。
     */
    public static final String OPRT_CD_FIXTIME = "520";

    /**
     * 電力量計測応答タイムアウトの業務コード値です。
     */
    public static final String OPRT_CD_WATTMETER = "540";

    /**
     * 運転状態情報タイムアウトの業務コード値です。
     */
    public static final String OPRT_CD_OPE = "550";

    /**
     * 診断情報収集タイムアウトの業務コード値です。
     */
    public static final String OPRT_CD_CHECK = "560";

    /**
     * 遠隔試験開始応答タイムアウトの業務コード値です。
     */
    public static final String OPRT_CD_REMOTE_START_REPLY = "570";

    /**
     * 遠隔試験DT発生タイムアウトの業務コード値です。
     */
    public static final String OPRT_CD_REMOTE_DT_GEN = "571";

    /**
     * 遠隔試験DT復旧タイムアウトの業務コード値です。
     */
    public static final String OPRT_CD_REMOTE_DT_REST = "572";

    /**
     * 遠隔試験終了応答タイムアウトの業務コード値です。
     */
    public static final String OPRT_CD_REMOTE_END_REPLY = "573";

    /**
     * 自動遠隔試験応答タイムアウトの業務コード値です。
     */
    public static final String OPRT_CD_AUTO_REMOTE_REPLY = "580";

    /**
     * 自動遠隔試験診断採取タイムアウトの業務コード値です。
     */
    public static final String OPRT_CD_AUTO_REMOTE_CHECK = "581";

    /**
     * システム警報試験タイムアウトの業務コード値です。
     */
    public static final String OPRT_CD_SYSTEM_ALARM = "590";

    /**
     * リレー制御タイムアウトの業務コード値です。
     */
    public static final String OPRT_CD_RELAY_CTRL = "600";

    /**
     * シリアル制御タイムアウトの業務コード値です。
     */
    public static final String OPRT_CD_SERIAL_CTRL = "610";

    /**
     * 空調温度設定取得タイムアウトの業務コード値です。
     */
    public static final String OPRT_CD_AIRCON_TEMPT_GET = "620";

    /**
     * 空調温度設定変更タイムアウトの業務コード値です。
     */
    public static final String OPRT_CD_AIRCON_TEMPT_CHG = "621";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private ReplyRecvConstants() {
    }

}

/*
 * $Log: ReplyRecvConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
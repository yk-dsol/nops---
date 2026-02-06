package jp.co.ntt_f.ops.monitoring.common.constants;

/**
 * <p>[概 要] 監視サーバで設定するBusinessComponentContext用の
 *            キーの定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伴 宏瑛
 */
public final class MonitoringMsgKeyConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitoringMsgKeyConstants.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 監視サーバ内の各機能間において引き回す、編集用警報情報電文のキーです。
     */
    public static final String EDIT_ALARM_MSG_KEY = "EDIT_ALARM_MSG_KEY";

    /**
     * 監視サーバ内の各機能間において引き回す、編集用警報情報(グループ)のキーです。
     */
    public static final String EDIT_ALARM_GROUP_KEY = "EDIT_ALARM_GROUP_KEY";

    /**
     * 警報状態変化電文を機能間で受け渡すためのキーです。
     */
    public static final String STAT_CHG_MSG_KEY = "STAT_CHG_MSG_KEY";

    /**
     * 監視タイマ管理機能へタイマの設定を依頼するときの、監視タイマ設定情報のキーです。
     */
    public static final String MONITOR_TIMER_SETUP_KEY = "MONITOR_TIMER_SETUP_KEY";

    /**
     * 共有警報通知電文を機能間で受け渡すためのキーです。
     */
    public static final String COM_ALARM_NOTICE_KEY = "COM_ALARM_NOTICE_KEY";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] インスタンス生成不可です。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private MonitoringMsgKeyConstants() {
    }

}

/*
 * $Log: MonitoringMsgKeyConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

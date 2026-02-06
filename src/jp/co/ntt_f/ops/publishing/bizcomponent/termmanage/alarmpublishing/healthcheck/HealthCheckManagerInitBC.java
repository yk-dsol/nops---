package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.healthcheck;

import java.sql.SQLException;


import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.UserInfoUtil;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.publishingconnect.PublishingConnectReqBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;

/**
 * <p>[概 要] ヘルスチェック管理初期処理コンポーネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE6 1.6.0, Raspberry 1.3.7, WebLogic 10.3.5, Oracle JDBC Driver 11.2.0.2.0</p>
 * <p>[履 歴] 2006/02/15 CWK2-0089SI3 対応。
 *            2006/04/26 CWK2-0092SI4 対応。</p>
 * <p>        2012/09/13 故障管理ID:0001433 対応。</p>
 * <p>Copyright(c) 2005,2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 笹本 雅也
 * @author 2006/2/15 大藪 有理 CWK2-0089SI3 リソース改善
 * @author 2006/4/26 西田 淳 CWK2-0092SI4 バグ対応
 * @author 2012/09/13 舘洞 道雄 故障管理ID:0001433 故障対応
 * @see AbstractPublishingBC
 */
public final class HealthCheckManagerInitBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: HealthCheckManagerInitBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ヘルスチェック管理初期処理";

    /**
     * 汎用コードマスタの汎用コードIDです。
     */
    public static final String MULTCODEID = MultipurpCodeManager.PUBLISH_TERM_HEALTH_CHECK;

    /**
     * 汎用コードマスタのコード値(ヘルスチェック無通信監視)です。
     */
    public static final String CODEPROP = "1";

    /**
     * 汎用コードマスタのコード値(ヘルスチェック端末故障監視)です。
     */
    public static final String CODEPROP2 = "2";

    // 故障管理ID:0001433 追加開始
    /**
     * 汎用コードマスタの汎用コードID(端末異常監視タイマ加算値)です。
     */
    public static final String MULTCODEID_1025 = MultipurpCodeManager.PUBLISH_TERM_HEALTH_CHECK_ADD;

    /**
     * 汎用コードマスタのコード値(端末異常監視タイマ加算値)です。
     */
    public static final String CODEPROP_1 = "1";

    /**
     * コンテキストに設定する為のキー値です。
     */
    public static final String INDIVIDUAL_INACTIVITY_TIMEOUT = "IndividualInactivityTimeout";
    // 故障管理ID:0001433 追加終了

    /**
     * コンテキストに設定する為のキー値です。
     */
    public static final String HEALTHCHAECK_TERM_ID = "HealthCheckTermId";

    /**
     * タイマー値が取得できなかった場合のデフォルト値です。
     */
    //CWK2-0089SI3 修正開始
    //public static final long DEFAULTTIME = 10;
    public static final int DEFAULTTIME = 10;
    //CWK2-0089SI3 修正終了

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(HealthCheckManagerInitBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public HealthCheckManagerInitBC() {
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 親クラスのコンストラクタを実行します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public HealthCheckManagerInitBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 配信SVの初期処理を行います。</p>
     * <p>[詳 細] スレッドプール、サーバ・EIS間通信、C/S間通信の初期処理を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException コンポーネント実行例外
     */
    protected void doMain(BusinessComponentContext context) throws BusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(getFunctionName() + "ヘルスチェック管理初期処理開始");
        }

        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        HealthCheckManager healthCheckManager = HealthCheckManager.getInstance();

        try {
            //CWK2-0089SI3 修正開始
            //healthCheckManager.setHealthCkeckTime((MultipurpCodeManager.getTimerProperty(
            //        conn, MULTCODEID, CODEPROP, "A_CODE_PROP1", (int)DEFAULTTIME)) * 1000);
            //healthCheckManager.setTrableTermTime((MultipurpCodeManager.getTimerProperty(
            //        conn, MULTCODEID, CODEPROP2, "A_CODE_PROP1", (int)DEFAULTTIME)) * 1000);
            healthCheckManager.setHealthCkeckTime((MultipurpCodeManager.getTimerProperty(
                    conn, MULTCODEID, CODEPROP, "A_CODE_PROP1", DEFAULTTIME)) * 1000);
            healthCheckManager.setTrableTermTime((MultipurpCodeManager.getTimerProperty(
                    conn, MULTCODEID, CODEPROP2, "A_CODE_PROP1", DEFAULTTIME)) * 1000);
            //CWK2-0089SI3 修正終了
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

// CWK2-0092SI4 追加行
        healthCheckManager.removeHealthCheckClient((String)context.get(HEALTHCHAECK_TERM_ID));

        // 故障管理ID:0001433 追加開始
        // コンテキストからダイアログメッセージIDを取り出す
        String textIndividualInactivityTimeout = (String)context.get(INDIVIDUAL_INACTIVITY_TIMEOUT);

        // 個別端末異常監視時間マップに登録
        if (textIndividualInactivityTimeout != null && !"".equals(textIndividualInactivityTimeout)) {
            try {
                String clientId = (String)context.get(HEALTHCHAECK_TERM_ID);

                //汎用コードマスタから端末異常監視タイマ加算値を取得する
                int addTime = MultipurpCodeManager.getTimerProperty(
                        conn, MULTCODEID_1025, CODEPROP_1, "A_CODE_PROP1", DEFAULTTIME);

                //個別無通信監視時間＋端末異常監視タイマ加算値を、ミリ秒に変換して個別端末異常監視時間に設定する
                long individualTrableTermTime = (addTime + Long.parseLong(textIndividualInactivityTimeout)) * 1000;

                //個別端末異常監視時間を、端末管理IDをキーにして個別端末異常監視時間マップに登録する
                healthCheckManager.addIndividualTrableTermTime(clientId, new Long(individualTrableTermTime));

            } catch (SQLException e) {
                throw new BusinessComponentException(e.getMessage(), e);
            }
        }
        // 故障管理ID:0001433 追加終了

        healthCheckManager.addHealthCheckClient((String)context.get(HEALTHCHAECK_TERM_ID));

        healthCheckManager.startHealthCheck((String)context.get(HEALTHCHAECK_TERM_ID));

        if (MHH.isDebug()) {
            MHH.debug(getFunctionName() + "ヘルスチェック管理初期処理終了");
        }

    }

    /**
     * <p>[概 要] システム異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージID
     * @param messageValues メッセージのプレースホルダに埋め込む値の配列
     * @param e 出力する例外
     */
    public void writeFatalErrorLog(String messageId, String[] messageValues, Throwable e) {
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(getFunctionName());
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(messageValues);
        logHelper.setException(e);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }

}

/*
 * $Log: HealthCheckManagerInitBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] タイマ設定値を取得するビジネスコンポーネントです。</p>
 * <p>[詳 細] マスク管理機能において、汎用コードテーブルより取得した各タイマ値を
 *            タイマ値ワークエリアに設定します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
final class TimerSetupValGetBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TimerSetupValGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "タイマ設定値取得処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(TimerSetupValGetBC.class);

    /**
     * 放電待ちタイマ値のデフォルト値です。
     */
    private static final int HOUDENMATI_DEFAULT = 20;

    /**
     * 停電待ちタイマ値のデフォルト値です。
     */
    private static final int TIDENMATI_DEFAULT = 20;

    /**
     * 停電マスクタイマ値のデフォルト値です。
     */
    private static final int TIDENMSK_DEFAULT = 300;

    /**
     * 復電マスクタイマ値のデフォルト値です。
     */
    private static final int HUDENMSK_DEFAULT = 300;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newContext 共有オブジェクト格納オブジェクト
     */
    public TimerSetupValGetBC(BusinessComponentContext newContext) {
        super(newContext);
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

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newContext 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext newContext)
        throws BusinessComponentException, EscapeBusinessComponentException {

        try {

            // コネクションの取得
            DBConnection conn = (DBConnection)newContext.get(DB_CONNECTION_KEY);

            // コンテキストからワークエリアを取得します。
            MaskManageWorkAreaBO workArea
                = (MaskManageWorkAreaBO) newContext.get(MaskManageWorkAreaBO.MESSAGE_KEY);
            // ワークエリアからタイマ値ワークを取得します。
            TimerValWorkAreaBO timerWork = workArea.getTimerVal();

            // 汎用コードマスタ管理クラスを利用して、マスタからタイムアウト設定値を取得します。
            // 放電待ちタイマ値
            timerWork.setHoudenmatiTimerVal(MultipurpCodeManager.getTimerProperty(
                    conn,
                    MultipurpCodeManager.DISCHARGE_MASK_TIMER,
                    "01",
                    MultipurpCodeManager.CODE_PROP1,
                    HOUDENMATI_DEFAULT));
            // 停電待ちタイマ値
            timerWork.setTidenmatiTimerVal(MultipurpCodeManager.getTimerProperty(
                    conn,
                    MultipurpCodeManager.POWERFAIL_MASK_TIMER,
                    "01",
                    MultipurpCodeManager.CODE_PROP1,
                    TIDENMATI_DEFAULT));
            // 停電マスクタイマ値
            timerWork.setTidenMskTimerVal(MultipurpCodeManager.getTimerProperty(
                    conn,
                    MultipurpCodeManager.POWERFAIL_MASK_TIMER,
                    "02",
                    MultipurpCodeManager.CODE_PROP1,
                    TIDENMSK_DEFAULT));
            // 復電マスクタイマ値
            timerWork.setHudenMskTimerVal(MultipurpCodeManager.getTimerProperty(
                    conn,
                    MultipurpCodeManager.POWERFAIL_MASK_TIMER,
                    "03",
                    MultipurpCodeManager.CODE_PROP1,
                    HUDENMSK_DEFAULT));

            if (MHH.isDebug()) {
                MHH.debug(timerWork.toString());
            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage());
        }
    }

}

/*
 * $Log: TimerSetupValGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

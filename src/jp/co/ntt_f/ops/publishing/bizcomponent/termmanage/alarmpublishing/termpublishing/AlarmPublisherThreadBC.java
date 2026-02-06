package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.LogUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.message.cs.common.AlarmBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalBO;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.common.constants.KansiFlagConstants;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.common.constants.MessageKindConstants;

/**
 * <p>[概 要] 端末配信スレッド処理クラスです。</p>
 * <p>[詳 細] 配信の必要有無を確認し、警報を配信します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 戸谷 孝太郎
 * @see AbstractPublishingBC
 */
public final class AlarmPublisherThreadBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmPublisherThreadBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(AlarmPublisherThreadBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "端末配信スレッド処理";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public AlarmPublisherThreadBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] ユーザ区分CDに対応する端末配信処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 開始<<<<<<<<");
        }

        // 電文を解析
        TerminalBO termInfo = (TerminalBO)context.get(TerminalBO.TERM_INFO);
        AlarmBO alarm = (AlarmBO)context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

        // 端末配信機能を取得
        IBusinessComponent bc = null;

        if (alarm.getMessageKind() == MessageKindConstants.ALARM) {
            // 端末配信処理コンポーネント取得処理
            bc = getAlarmPublisherComponent(termInfo.getTermSbt(), termInfo.getKansiFlg());

        } else if (alarm.getMessageKind() == MessageKindConstants.STATUS_CHG
                || alarm.getMessageKind() == MessageKindConstants.ALARM_MASK) {
            // 状態変化電文配信コンポーネント取得処理
            bc = getStatChgPublisherComponent(termInfo.getTermSbt(), termInfo.getKansiFlg());

        } else {
            // 共有警報配信処理コンポーネント取得処理
            bc = getCommonPublisherComponent(termInfo.getTermSbt(), termInfo.getKansiFlg());
        }

        if (MHH.isDebug()) {
            MHH.debug("<<<<" + bc.getFunctionName() + ">>>>");
        }

        // 配信処理
        bc.action();

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 終了>>>>>>>>");
        }
    }

    /**
     * <p>[概 要] ユーザ区分CDに対応した端末配信処理コンポーネントを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param termSbt ユーザ区分CD
     * @param kansiFlg 個別監視フラグ
     * @return 端末配信コンポーネント
     */
    private IBusinessComponent getAlarmPublisherComponent(int termSbt, int kansiFlg) {

        IBusinessComponent bc = null;

        // 監視端末の場合
        if (termSbt == UserDivCdConstants.MONITORING_TERMINAL_USER) {
            if (kansiFlg == KansiFlagConstants.INDIVIDUAL) {
                bc = new AlarmPublisherMonitorIndividualBC(getBusinessComponentContext());

            } else {
                bc = new AlarmPublisherMonitorBaseBC(getBusinessComponentContext());
            }

        // 統制端末の場合
        } else if (termSbt == UserDivCdConstants.REGULATION_TERMINAL_USER) {
            if (kansiFlg == KansiFlagConstants.INDIVIDUAL) {
                // 個別監視端末と仕様が同じ為、コンポーネントを使用
                bc = new AlarmPublisherMonitorIndividualBC(getBusinessComponentContext());

            } else {
                bc = new AlarmPublisherCtrlBaseBC(getBusinessComponentContext());
            }

        // 災対、情報表示、お客様監視端末の場合
        } else if ((termSbt == UserDivCdConstants.RESCUE_TERMINAL_USER)
                || (termSbt == UserDivCdConstants.INFO_TERMINAL_USER)
                || (termSbt == UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER)) {
            if (kansiFlg == KansiFlagConstants.INDIVIDUAL) {
                bc = new AlarmPublisherCountryIndividualBC(getBusinessComponentContext());

            } else {
                bc = new AlarmPublisherCountryBaseBC(getBusinessComponentContext());
            }

        // お客様端末の場合
        } else {
            bc = new AlarmPublisherCustomerBC(getBusinessComponentContext());
        }

        return bc;
    }

    /**
     * <p>[概 要] ユーザ区分CDに対応した状態変化電文配信処理コンポーネントを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param termSbt ユーザ区分CD
     * @param kansiFlg 個別監視フラグ
     * @return 状態変化電文配信コンポーネント
     */
    private IBusinessComponent getStatChgPublisherComponent(int termSbt, int kansiFlg) {

        IBusinessComponent bc = null;

        // 監視端末、もしくは統制端末の場合
        if (termSbt == UserDivCdConstants.MONITORING_TERMINAL_USER
                || termSbt == UserDivCdConstants.REGULATION_TERMINAL_USER) {
            bc = new StatChgPublisherMonitorBC(getBusinessComponentContext());

        // 災対、情報表示、お客様監視端末の場合
        } else if ((termSbt == UserDivCdConstants.RESCUE_TERMINAL_USER)
                || (termSbt == UserDivCdConstants.INFO_TERMINAL_USER)
                || (termSbt == UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER)) {
            if (kansiFlg == KansiFlagConstants.INDIVIDUAL) {
                bc = new StatChgPublisherCountryIndividualBC(getBusinessComponentContext());

            } else {
                bc = new StatChgPublisherCountryBaseBC(getBusinessComponentContext());
            }

        // お客様端末の場合
        } else {
            bc = new StatChgPublisherCustomerBC(getBusinessComponentContext());
        }

        return bc;
    }

    /**
     * <p>[概 要] ユーザ区分CDに対応した共有警報配信処理コンポーネントを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param termSbt ユーザ区分CD
     * @param kansiFlg 個別監視フラグ
     * @return 共有警報配信コンポーネント
     */
    private IBusinessComponent getCommonPublisherComponent(int termSbt, int kansiFlg) {

        IBusinessComponent bc = null;

        // 監視端末、もしくは統制端末の場合
        if (termSbt == UserDivCdConstants.MONITORING_TERMINAL_USER
                || termSbt == UserDivCdConstants.REGULATION_TERMINAL_USER) {
            if (kansiFlg == KansiFlagConstants.INDIVIDUAL) {
                bc = new CommonPublisherMonitorIndividualBC(getBusinessComponentContext());

            } else {
                bc = new CommonPublisherMonitorBaseBC(getBusinessComponentContext());
            }

        // 災対、情報表示、お客様監視端末の場合
        } else if (termSbt == UserDivCdConstants.RESCUE_TERMINAL_USER
                || termSbt == UserDivCdConstants.INFO_TERMINAL_USER
                || termSbt == UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER) {
            if (kansiFlg == KansiFlagConstants.INDIVIDUAL) {
                bc = new CommonPublisherCountryIndividualBC(getBusinessComponentContext());

            } else {
                bc = new CommonPublisherCountryBaseBC(getBusinessComponentContext());
            }

        // お客様端末の場合
        } else {
            bc = new CommonPublisherCustomerBC(getBusinessComponentContext());
        }

        return bc;
    }

    /**
     * <p>[概 要] 予期できないシステム異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bc ビジネスコンポーネント
     * @param e 例外
     */
    private void writeFatalLog(IBusinessComponent bc, Exception e) {

        FatalErrorLogHelper logHelper = LogUtil.createFatalErrorLogHelper(
                bc.getFunctionName(),
                null,
                new BusinessComponentException(e.getMessage(), e)
                );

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
 * $Log: AlarmPublisherThreadBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

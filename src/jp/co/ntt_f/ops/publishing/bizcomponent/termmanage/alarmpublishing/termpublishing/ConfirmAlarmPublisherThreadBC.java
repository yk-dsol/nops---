package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.message.cs.monitoring.confirmalarm.confirmalarmdetail.ConfirmAlarmNoticeBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalBO;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.common.constants.KansiFlagConstants;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;

/**
 * <p>[概 要] 警報消込端末配信スレッド処理クラスです。</p>
 * <p>[詳 細] 配信の必要有無を確認し、警報を配信します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *             使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>Copyright(c) 2021 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * 
 * @author 陳 ろ
 * @see AbstractPublishingBC
 */
public final class ConfirmAlarmPublisherThreadBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(ConfirmAlarmPublisherThreadBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報消込端末配信スレッド処理";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public ConfirmAlarmPublisherThreadBC(BusinessComponentContext componentContext) {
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
        TerminalBO termInfo = (TerminalBO) context.get(TerminalBO.TERM_INFO);

        // 端末配信処理コンポーネント取得処理
        IBusinessComponent bc =
                getAlarmPublisherComponent(termInfo.getTermSbt(), termInfo.getKansiFlg());

        if (bc == null) {
            if (MHH.isDebug()) {
                MHH.debug(FUNCTION_NAME + " 警報消込通知対象端末ではありません。ユーザ区分CD："
                        + termInfo.getTermSbt() + "、個別監視フラグ：" + termInfo.getKansiFlg());
            }
            return;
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

        // 監視端末、統制端末の個別監視の場合
        if ((termSbt == UserDivCdConstants.MONITORING_TERMINAL_USER
                || termSbt == UserDivCdConstants.REGULATION_TERMINAL_USER)
                && kansiFlg == KansiFlagConstants.INDIVIDUAL) {
            bc = new ConfirmAlarmTermPublishingBC(getBusinessComponentContext());
        }

        return bc;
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
 * $Log$
 */

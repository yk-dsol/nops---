package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.setuptermcompose;

import java.sql.SQLException;
import java.util.Iterator;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.KansipCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setuptermcompose.SetupTermComposeBO;

import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.ntt_f.ops.publishing.common.services.util.DRChangeExclusCtrlUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 端末削除可否チェック処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 木下 章子
 */
public final class SetupTermComposeChkDelBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupTermComposeChkDelBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SETUP_TERM_COMPOSE_CHK_DEL_BC";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SetupTermComposeChkDelBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SetupTermComposeChkDelBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @see jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessComponent
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // 電文返信用BOの作成
        SetupTermComposeBO termComposeBo = new SetupTermComposeBO();
        try {
            // コネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
            AbstractCsMessage req = (AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
            termComposeBo = (SetupTermComposeBO)req;

            if (req != null) {
                termComposeBo.setUserId(req.getUserId());
            }
            // 激甚切替画面からの処理との排他制御をおこなうため、監視パターンＣＤが運用中かを確認します。
            // 運用中の場合は、EscapeBusinessComponentException がスローされます。
            DRChangeExclusCtrlUtil.checkUnyoKansipCd(
                    context,
                    termComposeBo,
                    termComposeBo.getMonitorPatternCd(),
                    DRChangeExclusCtrlUtil.UNYO_KANSIP_DELETE_ERR_MSG_ID);

            //他パターンで監視警報区分が設定されているかどうかをチェックする
            SelectSetupTermComposePtnInfoDAO existGroupName = new SelectSetupTermComposePtnInfoDAO(
                    req.getPersonalUserId());
            Iterator it = existGroupName.select(conn, termComposeBo).iterator();
            SetupTermComposeBO bo = new SetupTermComposeBO();
            if (it.hasNext()) {
                //監視パターンCD、名称のセット
                bo = (SetupTermComposeBO)it.next();

                //監視パターンCDが0の場合
                if (bo.getMonitorPatternCd().equals(KansipCdConstants.USINGPATTERN)) {
                    bo.setMonitorPatternCd("運用中");
                }

                String[] msg = {bo.getMonitorPatternCd(), bo.getMonitorPatternName()};

                //他パターンで故障、停電、通信異常のいずれかが設定されていた場合エラー
                termComposeBo.setDialogMessageId("CB05002");
                termComposeBo.setDialogMessage(MessageHandlerUtil.getMessage("CB05002", msg));
                termComposeBo.setProcessResult(ProcessResultConstants.ERROR);
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, termComposeBo);
                throw new EscapeBusinessComponentException();
            }
            //端末グループ情報のセット
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, termComposeBo);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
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
 * $Log: SetupTermComposeChkDelBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;

/**
 * <p>[概 要] 設備状態管理振分処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 各要求依頼の要求種別CDにより、定間隔計測要求管理処理、
 *            運転状態取得要求管理処理、遠隔制御要求管理処理、
 *            遠隔試験要求管理処理、自動遠隔試験要求管理処理の各処理に振分けます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 */
public final class EquipStatManageDistrbBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipStatManageDistrbBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "設備状態管理振分処理";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public EquipStatManageDistrbBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 開始ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context) throws BusinessComponentException,
                    EscapeBusinessComponentException {

        AbstractCsMessage req = (AbstractCsMessage) context.get(AbstractEquipStatManageBO.PARAM_KEY);
        // 開始ログ
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(EquipStatManageLogUtil.INFO_START);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] 設備状態管理振分処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 定間隔計測終了要求受付処理に失敗した場合
     * @throws EscapeBusinessComponentException 定間隔計測終了要求受付処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context) throws BusinessComponentException,
                    EscapeBusinessComponentException {

        AbstractEquipStatManageBO req = (AbstractEquipStatManageBO) context
                        .get(AbstractEquipStatManageBO.PARAM_KEY);

        if (req.getYoukyuSbt() == YoukyuSbtConstants.REG_INT_MEASUREMENT) {
            // 定間隔計測
            RegIntMeasReqManageBC bc = new RegIntMeasReqManageBC(context);
            bc.action();

        } else if (req.getYoukyuSbt() == YoukyuSbtConstants.OPE_STATE_INFO_COLLECT) {
            // 運転状態情報収集
            OpeStatGetReqManageBC bc = new OpeStatGetReqManageBC(context);
            bc.action();

        } else if (req.getYoukyuSbt() == YoukyuSbtConstants.REMOTE_CONTROL) {
            // 遠隔制御
            RemoteCtrlReqManageBC bc = new RemoteCtrlReqManageBC(context);
            bc.action();

        } else if (req.getYoukyuSbt() == YoukyuSbtConstants.REMOTE_TEST) {
            // 遠隔試験
            RemoteTestReqManageBC bc = new RemoteTestReqManageBC(context);
            bc.action();

        } else if (req.getYoukyuSbt() == YoukyuSbtConstants.AUTOMATIC_REMOTE_TEST) {
            // 自動遠隔試験
            AutoRemoteTestReqManageBC bc = new AutoRemoteTestReqManageBC(context);
            bc.action();

        }
    }

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 終了ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context) throws BusinessComponentException,
                    EscapeBusinessComponentException {

        AbstractCsMessage req = (AbstractCsMessage) context.get(AbstractEquipStatManageBO.PARAM_KEY);
        // 終了ログ
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(EquipStatManageLogUtil.INFO_END);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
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
 * $Log: EquipStatManageDistrbBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

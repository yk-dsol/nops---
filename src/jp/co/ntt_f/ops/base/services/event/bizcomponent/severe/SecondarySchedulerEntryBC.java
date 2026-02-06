package jp.co.ntt_f.ops.base.services.event.bizcomponent.severe;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.services.rmi.severe.SevereDestructionContextConstants;
import jp.co.ntt_f.ops.base.services.timer.TimerService;
import jp.co.ntt_f.ops.base.services.timer.TimerServiceException;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;

/**
 * <p>[概 要] セカンダリスケジューラ追加処理のビジネスコンポーネントです。</p>
 * <p>[詳 細] コンテキストの設定内容に基づいて、タイマ管理機能に対してセカンダリ
 *            スケジューラの追加を要求します。
 *            このビジネスコンポーネントが依存するコンテキストの設定内容については
 *            以下を参照して下さい。</p>
 * <b>このビジネスコンポーネントが依存するコンテキストの設定内容</b>
 * <table border="1" width="95%">
 *     <tr>
 *         <th width="40%">キー</th>
 *         <th width="15%">値の型</th>
 *         <th>値の説明</th>
 *     </tr>
 *     <tr>
 *         <td>IBusinessComponent.HOST_ADDRESS_KEY</td>
 *         <td>String</td>
 *         <td>被災サーバの IP アドレス</td>
 *     </tr>
 *     <tr>
 *         <td>IBusinessComponent.HOST_NAME_KEY</td>
 *         <td>String</td>
 *         <td>被災サーバのホスト名</td>
 *     </tr>
 * </table>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class SecondarySchedulerEntryBC extends AbstractBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SecondarySchedulerEntryBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "セカンダリスケジューラ追加処理";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SecondarySchedulerEntryBC() {
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public SecondarySchedulerEntryBC(BusinessComponentContext context) {
        super(context);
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
     * <p>[概 要] セカンダリスケジューラ追加処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中止する場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException
    {

        String ipAddress = (String)context.get(HOST_ADDRESS_KEY);
        String hostName = (String)context.get(HOST_NAME_KEY);

        TimerService timer = TimerService.getInstance();

        try {
            if (!timer.addSecondaryScheduler(ipAddress, hostName)) {
                // すでにスケジューラが追加されているか、タイマ管理機能が
                // 利用可能でない場合は、スケジューラの追加が拒否される。
                // この場合は処理異常ログを出力して例外をスローする
                ErrorLogHelper logHelper = new ErrorLogHelper();
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setUserId(
                    (String)context.get(SevereDestructionContextConstants.USER_ID_KEY));
                logHelper.setMessageId("LJ04004");
                logHelper.setMessageValues(new String[] {hostName});
                logHelper.writeLog();

                throw new EscapeBusinessComponentException();
            }
        } catch (TimerServiceException timerEx) {
            throw new BusinessComponentException(timerEx.getMessage(), timerEx);
        }

    }

}

/*
 * $Log: SecondarySchedulerEntryBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

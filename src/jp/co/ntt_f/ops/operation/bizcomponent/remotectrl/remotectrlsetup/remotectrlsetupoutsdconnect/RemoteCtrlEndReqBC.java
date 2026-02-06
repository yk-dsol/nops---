package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.remotectrlsetupoutsdconnect;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.EquipStatManageDistrbBC;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.RemoteCtrlSetupIdDeleteReplyBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.RemoteCtrlSetupIdDeleteReqBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 遠隔制御設定終了要求処理コンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public class RemoteCtrlEndReqBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemoteCtrlEndReqBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "遠隔制御設定終了要求処理";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "D0103";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(RemoteCtrlEndReqBC.class);


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public RemoteCtrlEndReqBC(BusinessComponentContext context) {

        super(context);
    }


    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        // 遠隔制御終了要求電文の取得
        RemoteCtrlSetupEndReqBO remoteCtrlSetupEndReqBO =
            (RemoteCtrlSetupEndReqBO) context.get(RemoteCtrlSetupEndReqBO.PARAM_KEY);

        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("***** 遠隔制御設定終了要求電文 *****");
            MHH.debug(remoteCtrlSetupEndReqBO.toString());
        }

        long enkseId = remoteCtrlSetupEndReqBO.getEnkseId(); // 遠隔制御設定ＩＤ
        String gamenId = remoteCtrlSetupEndReqBO.getGamenId(); // 画面ＩＤ

        // 遠隔制御設定ＩＤ削除要求電文の生成
        RemoteCtrlSetupIdDeleteReqBO remoteCtrlSetupIdDeleteReqBO = new RemoteCtrlSetupIdDeleteReqBO(
                        remoteCtrlSetupEndReqBO);
        remoteCtrlSetupIdDeleteReqBO.setYoukyuSbt(YoukyuSbtConstants.REMOTE_CONTROL); // 遠隔制御
        remoteCtrlSetupIdDeleteReqBO.setProcSbt(RemoteCtrlSetupIdDeleteReqBO.PROCSBT_DELETE); // 削除
        remoteCtrlSetupIdDeleteReqBO.setGamenId(gamenId); // 画面ＩＤ
        remoteCtrlSetupIdDeleteReqBO.setEnkseId(enkseId); // 遠隔制御設定ＩＤ
        remoteCtrlSetupIdDeleteReqBO.setSenderFunctionId(FUNCTION_ID); // 送信元機能ＩＤ
        remoteCtrlSetupIdDeleteReqBO.setSenderFunctionName(FUNCTION_NAME); // 送信元機能名
        context.put(RemoteCtrlSetupIdDeleteReqBO.PARAM_KEY, remoteCtrlSetupIdDeleteReqBO);

        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("***** 遠隔制御設定ＩＤ削除要求電文 *****");
            MHH.debug(remoteCtrlSetupIdDeleteReqBO.toString());
        }

        // 設備状態管理機能 設備状態管理振分処理へ
        EquipStatManageDistrbBC equipStatManageDistrbBC = new EquipStatManageDistrbBC(
                        context);
        equipStatManageDistrbBC.action();

        // 遠隔制御設定ＩＤ削除応答電文の取得
        RemoteCtrlSetupIdDeleteReplyBO remoteCtrlSetupIdDeleteReplyBO =
            (RemoteCtrlSetupIdDeleteReplyBO) context.get(RemoteCtrlSetupIdDeleteReplyBO.PARAM_KEY);

        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("***** 遠隔制御設定ＩＤ削除応答電文 *****");
            MHH.debug(remoteCtrlSetupIdDeleteReplyBO.toString());
        }

        // 遠隔制御終了要求応答の生成
        RemoteCtrlSetupEndReplyBO remoteCtrlSetupEndReplyBO = new RemoteCtrlSetupEndReplyBO(
                        remoteCtrlSetupEndReqBO);
        remoteCtrlSetupEndReplyBO.setSenderFunctionId(FUNCTION_ID); // 送信元機能ＩＤ
        remoteCtrlSetupEndReplyBO.setSenderFunctionName(FUNCTION_NAME); // 送信元機能名
        int procResult = remoteCtrlSetupIdDeleteReplyBO.getProcResult();
        if (procResult == RemoteCtrlSetupIdDeleteReplyBO.PROCRESULT_NORMAL) {
            // 処理結果が正常の場合
            remoteCtrlSetupEndReplyBO.setStatus(RemoteCtrlSetupEndReplyBO.STATUS_NORMAL); // 正常
        } else if (procResult == RemoteCtrlSetupIdDeleteReplyBO.PROCRESULT_INCORRECT) {
            // 処理結果が異常の場合
            remoteCtrlSetupEndReplyBO.setStatus(RemoteCtrlSetupEndReplyBO.STATUS_ERROR); // 異常
            remoteCtrlSetupEndReplyBO.setErrorNaiyo(procResult); // 遠隔制御設定ＩＤ不正
        }

        // コンポーネントコンテキストへ遠隔制御終了応答電文をセット
        context.put(RemoteCtrlSetupEndReplyBO.PARAM_KEY, remoteCtrlSetupEndReplyBO);

        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("***** 遠隔制御設定終了応答電文 *****");
            MHH.debug(remoteCtrlSetupEndReplyBO.toString());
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
 * $Log: RemoteCtrlEndReqBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

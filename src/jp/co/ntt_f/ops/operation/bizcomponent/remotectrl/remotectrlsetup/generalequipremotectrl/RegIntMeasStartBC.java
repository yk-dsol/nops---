package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.generalequipremotectrl;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
//CWK2-0012SP 追加開始
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.AbstractGeneralEquipRemoteCtrlReqMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.IReqScrInitInfoGetParamBO;
//CWK2-0012SP 追加終了
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.IReplyRegIntMeasStartParamBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdispoutsdconnect.RegIntMeasDispStartReqMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdispoutsdconnect.RegIntMeasStartReqBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 定間隔計測開始処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] CWK2-0012SP対応により追加。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 * @author 2006/04/11 伊藤正顕 CWK2-0012 SP 故障改修
 */
public final class RegIntMeasStartBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasStartBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "定間隔計測開始処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(RegIntMeasStartBC.class);


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public RegIntMeasStartBC(BusinessComponentContext context) {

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

        //CWK2-0012SP 修正開始
//      // 定間隔計測開始応答パラメータの取得
//        IReplyRegIntMeasStartParamBO replyRegIntMeasStartParam =
//            (IReplyRegIntMeasStartParamBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

        // 応答電文より定間隔計測開始応答パラメータを取得
        IReplyRegIntMeasStartParamBO replyParam =
            (IReplyRegIntMeasStartParamBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
        boolean requestLimitFlg = replyParam.getRequestLimitFlg();

        // 画面初期情報取得要求パラメータの取得より、起動元区分を取得
        IReqScrInitInfoGetParamBO reqScrInitInfoGetParam =
            (IReqScrInitInfoGetParamBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        int startKbn = reqScrInitInfoGetParam.getStartKbn();

        int keisokuTansiFlg = NullValueConstants.INT_NULL;
        if (startKbn != AbstractGeneralEquipRemoteCtrlReqMsgBO.STARTKBN_SCRINITDISP) {
            // 画面初期表示処理以外の場合
            // クライアントからの要求電文として定間隔計測開始応答パラメータを取得
            IReplyRegIntMeasStartParamBO replyRegIntMeasStartParam =
                (IReplyRegIntMeasStartParamBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
            keisokuTansiFlg = replyRegIntMeasStartParam.getKeisokuTansiFlg();
            if (keisokuTansiFlg == IReplyRegIntMeasStartParamBO.KEISOKUTANSI_FLG_ON) {
                // 計測端子フラグONの場合
                keisokuTansiFlg = IReplyRegIntMeasStartParamBO.KEISOKUTANSI_FLG_OFF;
            } else {
                // 計測端子フラグOFFの場合
                keisokuTansiFlg = replyParam.getKeisokuTansiFlg();
            }
        } else {
            keisokuTansiFlg = replyParam.getKeisokuTansiFlg();
        }
        //CWK2-0012SP 修正終了

        //CWK2-0012SP 修正開始
        //if (keisokuTansiFlg == IReplyRegIntMeasStartParamBO.KEISOKUTANSI_FLG_ON) {
        if (!requestLimitFlg && keisokuTansiFlg == IReplyRegIntMeasStartParamBO.KEISOKUTANSI_FLG_ON) {
            // 「要求制限有無フラグ＝無」かつ「計測端子フラグ＝有」の場合
        //CWK2-0012SP 修正終了
            // ログ出力
            if (MHH.isDebug()) {
                MHH.debug("***** " + FUNCTION_NAME + "(START) ***** [" + replyParam.toString() + "]");
            }

            // 計測端子有無フラグ（有）の場合
            // 定間隔計測表示開始要求電文の取得
            RegIntMeasDispStartReqMsgBO regIntMeasDispStartReqMsgBO =
                (RegIntMeasDispStartReqMsgBO) context.get(RegIntMeasDispStartReqMsgBO.PARAM_KEY);
            regIntMeasDispStartReqMsgBO.setSenderFunctionName(FUNCTION_NAME); // 送信元機能名(共通)
            context.put(RegIntMeasDispStartReqMsgBO.PARAM_KEY,
                            regIntMeasDispStartReqMsgBO);

            if (MHH.isDebug()) {
                MHH.debug("***** 定間隔計測表示開始要求電文 ***** [" + regIntMeasDispStartReqMsgBO.toString() + "]");
                MHH.debug(regIntMeasDispStartReqMsgBO.toString());
            }

            // 定間隔計測表示(外部接続)機能 定間隔計測開始要求処理実行
            RegIntMeasStartReqBC regIntMeasStartReqBC = new RegIntMeasStartReqBC(context);
            regIntMeasStartReqBC.action();

            // ログ出力
            if (MHH.isDebug()) {
                MHH.debug("***** " + FUNCTION_NAME + "(END) *****");
            }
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
 * $Log: RegIntMeasStartBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfodisp.opestatinfodispoutsdconnect;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.EquipStatManageDistrbBC;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.OpeStatGroupIdExpenReplyBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.OpeStatGroupIdExpenReqBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 運転状態グループID取得要求処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/03/16 CWK2-0077 SI4 対応。
 *            2006/04/10 伊藤 正顕 CWK2-0009 SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 * @author 2006/3/16 山中 泉 CWK2-0077 SI4 バグ修正
 * @author 2006/04/10 伊藤 正顕 CWK2-0009 SP 故障対応
 */
public class OpeStatGroupIdGetReqBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatGroupIdGetReqBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "運転状態グループID取得要求処理";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "C0903";

    /**
     * 対象監視装置無しのダイアログメッセージＩＤです。
     */
    private static final String TARGET_SOTI_NODATE = "CC05001";

    /**
     * 排他要求中のダイアログメッセージＩＤです。
     */
    private static final String EXCLUSIVE_REQUEST = "CC05003";

    //CWK2-0009SP 追加開始
    /**
     * 同時実行要求数オーバーのダイアログメッセージＩＤです。
     */
    private static final String REQUEST_OVER = "CC05006";
    //CWK2-0009SP 追加終了

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(OpeStatGroupIdGetReqBC.class);


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public OpeStatGroupIdGetReqBC(BusinessComponentContext context) {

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

        // 運転状態グループID取得要求電文の取得
        OpeStatGroupIdGetReqMsgBO opeStatGroupIdGetReqMsgBO =
            (OpeStatGroupIdGetReqMsgBO) context.get(OpeStatGroupIdGetReqMsgBO.PARAM_KEY);
        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("***** 運転状態グループID取得要求電文 *****");
            MHH.debug(opeStatGroupIdGetReqMsgBO.toString());
        }

        // 運転状態グループID払出要求電文の編集
        OpeStatGroupIdExpenReqBO opeStatGroupIdExpenReqBO = new OpeStatGroupIdExpenReqBO(
                        opeStatGroupIdGetReqMsgBO);
        opeStatGroupIdExpenReqBO.setSenderFunctionId(FUNCTION_ID);
        opeStatGroupIdExpenReqBO.setSenderFunctionName(FUNCTION_NAME);
        opeStatGroupIdExpenReqBO.setYoukyuSbt(YoukyuSbtConstants.OPE_STATE_INFO_COLLECT);
        opeStatGroupIdExpenReqBO.setProcSbt(OpeStatGroupIdExpenReqBO.PROCSBT_ENTRY);
        opeStatGroupIdExpenReqBO.setSessionId(opeStatGroupIdGetReqMsgBO.getSessionId());
        opeStatGroupIdExpenReqBO.setGamenId(opeStatGroupIdGetReqMsgBO.getGamenId());
        opeStatGroupIdExpenReqBO.setHwebFlg(opeStatGroupIdGetReqMsgBO.getHwebFlg());
        opeStatGroupIdExpenReqBO.setShoriNo(opeStatGroupIdGetReqMsgBO.getShoriNo());
        opeStatGroupIdExpenReqBO.setSotiId(opeStatGroupIdGetReqMsgBO.getSotiId());
        opeStatGroupIdExpenReqBO.setYokyupId(opeStatGroupIdGetReqMsgBO.getEnkseYoukyukId());
        // CWK2-0077 SI4 修正行
        opeStatGroupIdExpenReqBO.setLockFlg(true);
        //CWK2-0009SP 行追加
        opeStatGroupIdExpenReqBO.setLimitCheckFlg(opeStatGroupIdGetReqMsgBO.isLimitCheckFlg());

        context.put(OpeStatGroupIdExpenReqBO.PARAM_KEY, opeStatGroupIdExpenReqBO);

        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("***** 運転状態グループID払出要求電文 *****");
            MHH.debug(opeStatGroupIdExpenReqBO.toString());
        }
        // 設備状態管理機能 設備状態管理振分処理の実行
        EquipStatManageDistrbBC equipStatManageDistrbBC = new EquipStatManageDistrbBC(
                        context);
        equipStatManageDistrbBC.action();

        // 運転状態グループID払出応答電文の取得
        OpeStatGroupIdExpenReplyBO opeStatGroupIdExpenReplyBO =
            (OpeStatGroupIdExpenReplyBO) context.get(OpeStatGroupIdExpenReplyBO.PARAM_KEY);
        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("***** 運転状態グループID払出応答電文 *****");
            MHH.debug(opeStatGroupIdExpenReplyBO.toString());
        }
        int procResult = opeStatGroupIdExpenReplyBO.getProcResult();

        // 運転状態グループID取得応答電文の編集
        OpeStatGroupIdGetReplyMsgBO opeStatGroupIdGetReplyMsgBO = new OpeStatGroupIdGetReplyMsgBO(
                        opeStatGroupIdGetReqMsgBO);
        opeStatGroupIdGetReplyMsgBO.setSenderFunctionId(FUNCTION_ID);
        opeStatGroupIdGetReplyMsgBO.setSenderFunctionName(FUNCTION_NAME);

        if (procResult == OpeStatGroupIdExpenReplyBO.PROCRESULT_NORMAL
                        || procResult == OpeStatGroupIdExpenReplyBO.PROCRESULT_DEMANDING) {
            // 処理結果(運転状態グループID払出応答電文)が正常 or 既に要求中
            opeStatGroupIdGetReplyMsgBO.setProcessResult(ProcessResultConstants.NORMAL);
            opeStatGroupIdGetReplyMsgBO.setShoriKekka(procResult);
            opeStatGroupIdGetReplyMsgBO.setUntngId(opeStatGroupIdExpenReplyBO.getUntngId());
            opeStatGroupIdGetReplyMsgBO.setYoukyukId(opeStatGroupIdExpenReplyBO.getYoukyukId());
            // コンポーネントコンテキストへ運転状態グループID取得応答電文をセット
            context.put(OpeStatGroupIdGetReplyMsgBO.PARAM_KEY, opeStatGroupIdGetReplyMsgBO);

        } else if (procResult == OpeStatGroupIdExpenReplyBO.PROCRESULT_INCORRECT) {
            // 処理結果(運転状態グループID払出応答電文)が対象監視装置無し
            opeStatGroupIdGetReplyMsgBO.setProcessResult(ProcessResultConstants.ERROR);
            opeStatGroupIdGetReplyMsgBO.setShoriKekka(procResult);
            opeStatGroupIdGetReplyMsgBO.setDialogMessageId(TARGET_SOTI_NODATE);
            opeStatGroupIdGetReplyMsgBO.setDialogMessage(MessageHandlerUtil.getMessage(TARGET_SOTI_NODATE));
            // コンポーネントコンテキストへ運転状態グループID取得応答電文をセット
            context.put(OpeStatGroupIdGetReplyMsgBO.PARAM_KEY, opeStatGroupIdGetReplyMsgBO);
            throw new EscapeBusinessComponentException();

        //CWK2-0009SP 追加開始
        } else if (procResult == OpeStatGroupIdExpenReplyBO.DISPLAY_LIMIT_ERROR
                || procResult == OpeStatGroupIdExpenReplyBO.REQUEST_LIMIT_ERROR) {
            // 処理結果(運転状態グループID払出応答電文)が
            opeStatGroupIdGetReplyMsgBO.setProcessResult(ProcessResultConstants.ERROR);
            opeStatGroupIdGetReplyMsgBO.setShoriKekka(procResult);
            opeStatGroupIdGetReplyMsgBO.setDialogMessageId(REQUEST_OVER);
            opeStatGroupIdGetReplyMsgBO.setDialogMessage(MessageHandlerUtil.getMessage(REQUEST_OVER));
            // コンポーネントコンテキストへ運転状態グループID取得応答電文をセット
            context.put(OpeStatGroupIdGetReplyMsgBO.PARAM_KEY, opeStatGroupIdGetReplyMsgBO);
            throw new EscapeBusinessComponentException();
        //CWK2-0009SP 追加終了

        } else {
            // 処理結果(運転状態グループID払出応答電文)が上記以外
            opeStatGroupIdGetReplyMsgBO.setProcessResult(ProcessResultConstants.ERROR);
            opeStatGroupIdGetReplyMsgBO.setShoriKekka(procResult);
            opeStatGroupIdGetReplyMsgBO.setDialogMessageId(EXCLUSIVE_REQUEST);
            opeStatGroupIdGetReplyMsgBO.setDialogMessage(MessageHandlerUtil.getMessage(EXCLUSIVE_REQUEST));
            // コンポーネントコンテキストへ運転状態グループID取得応答電文をセット
            context.put(OpeStatGroupIdGetReplyMsgBO.PARAM_KEY, opeStatGroupIdGetReplyMsgBO);
            throw new EscapeBusinessComponentException();

        }

        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("***** 運転状態グループID取得応答電文 *****");
            MHH.debug(opeStatGroupIdGetReplyMsgBO.toString());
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
 * $Log: OpeStatGroupIdGetReqBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.generalequipremotectrl;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.HWebFlgConstants;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.AbstractGeneralEquipRemoteCtrlReqMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.IReqRegIntMeasEndParamBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdispoutsdconnect.RegIntMeasDispEndReqMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdispoutsdconnect.RegIntMeasEndReqBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 定間隔計測終了処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public final class RegIntMeasEndBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasEndBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "定間隔計測終了処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(RegIntMeasEndBC.class);


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public RegIntMeasEndBC(BusinessComponentContext context) {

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

        // クライアント要求電文（共通ヘッダ）の取得
        AbstractGeneralEquipRemoteCtrlReqMsgBO commonHeader =
            (AbstractGeneralEquipRemoteCtrlReqMsgBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // 画面ＩＤ
        String gamenId = commonHeader.getGamenId();

        // 定間隔計測終了要求パラメータの取得
        IReqRegIntMeasEndParamBO reqParam = (IReqRegIntMeasEndParamBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        int keisokuTansiFlg = reqParam.getKeisokuTansiFlg();

        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("***** " + FUNCTION_NAME + "(START) ***** [" + commonHeader.toString() + "]");
        }

        if (keisokuTansiFlg == IReqRegIntMeasEndParamBO.KEISOKUTANSI_FLG_ON) {
            // 定間隔計測表示終了要求電文を生成
            RegIntMeasDispEndReqMsgBO regIntMeasDispEndReqMsgBO = new RegIntMeasDispEndReqMsgBO(
                            commonHeader);
            regIntMeasDispEndReqMsgBO.setHwebFlg(HWebFlgConstants.FLAG_OFF); // 保守Web識別フラグ
            regIntMeasDispEndReqMsgBO.setGamenId(gamenId); // 画面ＩＤ

            // コンポーネントコンテキストに定間隔計測表示(外部接続)機能宛て要求電文をセット
            context.put(RegIntMeasDispEndReqMsgBO.PARAM_KEY, regIntMeasDispEndReqMsgBO);

            // ログ出力
            if (MHH.isDebug()) {
                MHH.debug("***** 定間隔計測終了要求電文 ***** [" + regIntMeasDispEndReqMsgBO.toString() + "]");
            }

            // 定間隔計測表示(外部接続)機能 定間隔計測終了要求処理実行
            RegIntMeasEndReqBC regIntMeasEndReqBC = new RegIntMeasEndReqBC(
                            context);
            regIntMeasEndReqBC.action();
        }
        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("***** " + FUNCTION_NAME + "(END) *****");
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
 * $Log: RegIntMeasEndBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

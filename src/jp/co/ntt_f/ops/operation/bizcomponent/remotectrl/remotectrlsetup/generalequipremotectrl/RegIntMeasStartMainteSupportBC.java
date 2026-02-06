package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.generalequipremotectrl;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdispoutsdconnect.RegIntMeasDispStartReqMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdispoutsdconnect.RegIntMeasStartReqBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 定間隔計測開始（保守支援Webシステム）処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public final class RegIntMeasStartMainteSupportBC extends
                AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasStartMainteSupportBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "定間隔計測開始（保守支援Webシステム）処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(RegIntMeasStartMainteSupportBC.class);


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public RegIntMeasStartMainteSupportBC(BusinessComponentContext context) {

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

        // 定間隔計測管理ID取得要求 ～ 定間隔計測開始 へのパラメータBOをセット
        RegIntMeasStartMainteSupportBO regIntMeasStartBO =
            (RegIntMeasStartMainteSupportBO) context.get(RegIntMeasStartMainteSupportBO.PARAM_KEY);
        int keisokuTansiFlg = regIntMeasStartBO.getKeisokuTansiFlg();

        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("***** " + FUNCTION_NAME + "(START) ***** [" + regIntMeasStartBO.toString() + "]");
        }

        if (keisokuTansiFlg == RegIntMeasStartMainteSupportBO.KEISOKUTANSI_FLG_ON) {
            // 計測端子有無フラグ（有）の場合

            // 定間隔計測表示開始要求電文の取得
            RegIntMeasDispStartReqMsgBO regIntMeasDispStartReqMsgBO =
                (RegIntMeasDispStartReqMsgBO) context.get(RegIntMeasDispStartReqMsgBO.PARAM_KEY);
            regIntMeasDispStartReqMsgBO.setSenderFunctionName(FUNCTION_NAME); // 送信元機能名(共通)
            context.put(RegIntMeasDispStartReqMsgBO.PARAM_KEY, regIntMeasDispStartReqMsgBO);

            // 定間隔計測表示(外部接続)機能 定間隔計測開始要求処理実行
            RegIntMeasStartReqBC regIntMeasStartReqBC = new RegIntMeasStartReqBC(context);
            regIntMeasStartReqBC.action();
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
 * $Log: RegIntMeasStartMainteSupportBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

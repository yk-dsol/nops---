package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdisp;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdispoutsdconnect.RegIntMeasDispStartReqMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdispoutsdconnect.RegIntMeasDispStartReqMsgGroup;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdispoutsdconnect.RegIntMeasStartReqBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 定間隔計測開始処理ビジネスコンポネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public class RegIntMeasStartBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasStartBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(RegIntMeasStartBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "定間隔計測開始処理ビジネスコンポネント";

    /**
     * 定間隔計測開始処理実行パラメータのバインドキーです。
     * <code>RegIntMeasStartBC</code> を実行する際は
     * <code>BusinessComponentContext</code> に
     * このバインドキーで必ず設定する必要があります。
     */
    static final String REQUEST_BO_KEY = "RegIntMeasStartBC";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext ビジネスコンポネントコンテキスト
     */
    public RegIntMeasStartBC(BusinessComponentContext componentContext) {

        super(componentContext);
    }


    /**
     * <p>[概 要] 定間隔計測開始処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException,
                    EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        // 定間隔計測開始処理実行パラメータ
        RegIntMeasManageStartBO requestBO = (RegIntMeasManageStartBO)context.get(REQUEST_BO_KEY);

        // 定間隔計測管理ID取得処理結果を取得
        RegIntMeasManageIDGetRsltBO idResBO = (RegIntMeasManageIDGetRsltBO)
                                                  context.get(RegIntMeasManageIDGetBC.RESPONSE_BO_KEY);

        // 定間隔計測表示開始要求電文
        RegIntMeasDispStartReqMsgBO startReqBO = new RegIntMeasDispStartReqMsgBO(requestBO);
        startReqBO.setBillId(requestBO.getBillId());
        // 繰り返し部
        RegIntMeasDispStartReqMsgGroup[] groupList = new RegIntMeasDispStartReqMsgGroup[idResBO.getNum()];
        for (int i = 0; i < idResBO.getNum(); i++) {
            groupList[i] = new RegIntMeasDispStartReqMsgGroup();
            groupList[i].setStatKind(idResBO.getIdGetRslt()[i]);
            groupList[i].setTeikanKid(idResBO.getTeikanKid()[i]);
            groupList[i].setXferId(idResBO.getXferId()[i]);
            groupList[i].setSotiId(idResBO.getSotiId()[i]);
        }
        startReqBO.setGroupList(groupList);

        if (MHH.isDebug()) {
            MHH.debug("定間隔計測表示開始要求電文：" + startReqBO);
        }
        context.put(RegIntMeasDispStartReqMsgBO.PARAM_KEY, startReqBO);

        // 定間隔計測開始要求処理実行
        IBusinessComponent bc = new RegIntMeasStartReqBC(context);
        bc.action();

        // 応答電文取得
        AbstractCsMessage responseBO = (AbstractCsMessage)context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
        responseBO.setProcessResult(ProcessResultConstants.NORMAL);

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "終了");
        }
    }


    /**
     * <p>[概 要] 機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機能名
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
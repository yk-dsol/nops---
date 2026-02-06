package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.checkinfodisp.checkinfodisp;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.eventhistory.EventHistoryManageBO;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.util.db.EventHistoryUtil;
import jp.co.ntt_f.ops.message.cs.equipinfoget.checkinfodisp.checkinfodisp.CheckInfoGetReqMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.checkinfodisp.checkinfodisp.CheckInfoGetRsltMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.checkinfodisp.checkinfodisp.EventHistoryInfoBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 診断情報送信処理ビジネスコンポネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/09/06 CWK2-0131 MA 対応</p>
 * <p>[履 歴] 2007/01/22 v2_2-22 変更</p>
 * <p>[履 歴] 2007/02/09 CW22-5003 SI 修正</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2006/09/06 野崎 啓史 CWK2-0131 MA 故障対応
 * @author 2007/01/22 野崎 啓史 v2_2-22 変更
 * @author 2007/02/09 野崎 啓史 CW22-5003 SI 設計変更
 */
public class CheckInfoSendBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CheckInfoSendBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(CheckInfoSendBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "診断情報送信処理";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext ビジネスコンポネントコンテキスト
     */
    public CheckInfoSendBC(BusinessComponentContext componentContext) {

        super(componentContext);
    }


    /**
     * <p>[概 要] 診断情報送信処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {


        if (MHH.isDebug()) {
            MHH.debug("診断情報送信処理を開始します。");
        }

        //CW22-5003SI 追加開始
        // 診断情報取得応答電文取得
        CheckInfoGetRsltMsgBO responseBO = (CheckInfoGetRsltMsgBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
        if (!ProcessResultConstants.NORMAL.equals(responseBO.getProcessResult())) {

            if (MHH.isDebug()) {
                MHH.debug("処理結果が正常でないため、診断情報送信処理を終了します。");
            }
            return;
        }
        //CW22-5003SI 追加終了

        // 診断情報取得要求電文取得
        CheckInfoGetReqMsgBO requestBO = (CheckInfoGetReqMsgBO) context
                        .get(ICsMessage.REQUEST_MESSAGE_KEY);

        // 操作履歴登録電文編集
        EventHistoryManageBO sendBo = new EventHistoryManageBO(requestBO);
        sendBo.setItemNumId(EventHistoryManageBO.ITEMNUMID_SELECT);
        sendBo.setUserkbnNm(requestBO.getUserkbnNm());

        // 操作履歴登録用情報
        EventHistoryInfoBO eventBo = requestBO.getEventHistoryInfoBo();

        //ブロック支店CD
        sendBo.setSitenCd(eventBo.getSitenCd());
        //県域支店CD
        sendBo.setEigyoCd(eventBo.getEigyoCd());
        //サービスセンタCD
        sendBo.setScCd(eventBo.getScCd());
        //ビルID
        sendBo.setBillId(eventBo.getBillId());
        //ビル名称（混在）
        sendBo.setBillTaNm(eventBo.getBillNm());
        //設置フロアCD
        sendBo.setFloorCd(eventBo.getFloorCd());
        //設置フロア名称
        sendBo.setFloorNm(eventBo.getFloorNm());
        //監視装置ID
        sendBo.setSotiId(eventBo.getSotiId());
        //資産管理会社CD（ビル）
        sendBo.setSisnkaiBiCd(eventBo.getSisnkaiBiCd());
        //資産管理会社CD（装置・混在）
        sendBo.setSisnkaiSotaCd(eventBo.getSisnkaiCd());
        //資産管理会社名称（混在）
        sendBo.setSisnkaiTaNm(eventBo.getSisnkaiNm());
        //資産管理事業所CD
        sendBo.setSisnjgshCd(eventBo.getSisnjgshCd());

        if (MHH.isDebug()) {
            MHH.debug("操作履歴登録パラメータ：" + sendBo.toString());
        }

        // イベント履歴管理機能に電文を送信
        EventHistoryUtil.addEventHistory(sendBo);

        if (MHH.isDebug()) {
            MHH.debug("診断情報送信処理を終了します。");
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
 * $Log: CheckInfoSendBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
package jp.co.ntt_f.ops.operation.bizcomponent.eventhistory.eventhistorymanage.eventhistorymanage;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.common.bizcomponent.eventhistory.EventHistoryManageBO;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.util.db.EventHistoryUtil;
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorymanage.eventhistorymanage.MoniterinigEventHistoryBO;

/**
 * <p>[概 要] 監視業務のイベント履歴管理を行うビジネストランザクションです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7</p>
 * <P>[履 歴] 2005/09/10 H0201-0002 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩
 */
public class MonitoringEventHistoryManageBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitoringEventHistoryManageBT.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名を格納し、返却します。
     */
    private static final String FUNCTION_NAME = "監視業務イベント履歴管理ビジネストランザクション";

    /**
     * 開始ログのメッセージ ID です。
     */
    private static final String START_MESSAGE = "LZ00106";

    /**
     * 終了ログのメッセージ ID です。
     */
    private static final String END_MESSAGE = "LZ00107";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MonitoringEventHistoryManageBT(BusinessComponentContext context) {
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

        // 開始ログを出力します。
        writeLog(context, START_MESSAGE, new String[]{FUNCTION_NAME});

        try {
            // リクエストオブジェクトを取得
            MoniterinigEventHistoryBO csMessage
                = (MoniterinigEventHistoryBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
            EventHistoryManageBO req
                = new EventHistoryManageBO(csMessage);

            // MoniterinigEventHistoryBOの値をEventHistoryManageBOに入れ替える
            req.setBillId(csMessage.getBillId());
            req.setBillRid(csMessage.getBillRid());
            req.setBillTaNm(csMessage.getBillTaNm());
            req.setDblinkNm(csMessage.getDblinkNm());
            req.setEigyoCd(csMessage.getEigyoCd());
            req.setEigyoRid(csMessage.getEigyoRid());
            req.setEventContentsValues(csMessage.getEventContentsValues());
            req.setEventNaiyo(csMessage.getEventNaiyo());
            req.setEventSbt(csMessage.getEventSbt());
            req.setFloorCd(csMessage.getFloorCd());
            req.setFloorNm(csMessage.getFloorNm());
            req.setFloorTaNm(csMessage.getFloorTaNm());
            req.setItemNumId(csMessage.getItemNumId());
            req.setKeihouNm(csMessage.getKeihouNm());
            req.setKeihousbtNm(csMessage.getKeihousbtNm());
            req.setKsouchiRid(csMessage.getKsouchiRid());
            req.setScCd(csMessage.getScCd());
            req.setScRid(csMessage.getScRid());
            req.setSisnjgshCd(csMessage.getSisnjgshCd());
            req.setSisnjgshRid(csMessage.getSisnjgshRid());
            req.setSisnkaiBiCd(csMessage.getSisnkaiBiCd());
            req.setSisnkaiBkRid(csMessage.getSisnkaiBkRid());
            req.setSisnkaiSoRid(csMessage.getSisnkaiSoRid());
            req.setSisnkaiSotaCd(csMessage.getSisnkaiSotaCd());
            req.setSisnkaiTaNm(csMessage.getSisnkaiTaNm());
            req.setSitenCd(csMessage.getSitenCd());
            req.setSitenRid(csMessage.getSitenRid());
            req.setSotiId(csMessage.getSotiId());
            req.setTaioubunruiNm(csMessage.getTaioubunruiNm());
            req.setTaiouSotNm(csMessage.getTaiouSotNm());
            req.setUserkbnNm(csMessage.getUserkbnNm());

            // イベント履歴登録ユーティリティクラスを呼び出す。
            EventHistoryUtil.addEventHistory(req);

            /*
             * イベント履歴登録ユーティリティクラスはレスポンスを返さないので、レスポンスBOは存在しません。
             * しかし、RESPONSE_MESSAGE_KEYで取得されるオブジェクトがnullだとComunicationClientで
             * 例外が発生してしまうため、対策としてリクエストBOをそのままレスポンスBOとして設定します。
             * 下位モジュールにて例外が発生しない限り処理結果は「正常」が設定されます。
             */
            csMessage.setProcessResult(ProcessResultConstants.NORMAL);
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, csMessage);

            // 終了ログを出力する
            writeLog(context, END_MESSAGE, new String[]{FUNCTION_NAME});

        } catch (Exception e) {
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

    /**
     * <p>[概 要] 情報ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param msgId ログ出力メッセージID
     * @param msgValues メッセージ編集パラメータ
     */
    public void writeLog(BusinessComponentContext context, String msgId, Object[] msgValues) {
        AbstractCsMessage req =
            (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        InformationLogHelper logHelper = new InformationLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(msgId);
        logHelper.setMessageValues(msgValues);
        logHelper.writeLog();
    }
}

/*
 * $Log: MonitoringEventHistoryManageBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */

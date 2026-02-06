package jp.co.ntt_f.ops.operation.bizcomponent.support.supportcontact.makercontactlist;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.AbstractLogHelper;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.RenHaisnSbtConstants;
import jp.co.ntt_f.ops.common.constants.SupportRenrakuKbnCdConstants;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.common.SComContactHeaderGetResBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.makercontactlist.MakerContactListReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.makercontactlist.MakerContactListResBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.sophia.operation.rmi.support.MakerContactListSophiaResBO;
import jp.co.nttcom.parts.io.MessageHandler;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] メーカ連絡先情報（新OPS側）取得の業務ロジッククラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/02 CWK2-0220SI4 対応。
 *            2006/09/11 CWK2-0092FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 俊輝
 * @author 2006/05/02 森 美也子 CWK2-0220SI4 対応
 * @author 2006/09/11 山口 優   CWK2-0092FC2 対応
 */
public class NopsMakerInfoGetBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NopsMakerInfoGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名を格納し、返却します。
     */
    private static final String FUNCTION_NAME = "メーカ連絡先情報(新OPS側)取得業務ロジック";

    /**
     * 検索結果がゼロ件だった場合のメッセージIDです。
     */
    private static final String SEARCH_RESULT_ZERO = "CZ00013";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "NopsMakerInfoGetBC";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(NopsMakerInfoGetBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext リクエストオブジェクト
     */
    public NopsMakerInfoGetBC(BusinessComponentContext componentContext) {
        super(componentContext);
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

        // 電文リクエストオブジェクト取得します。
        MakerContactListReqBO req = (MakerContactListReqBO) context
                .get(ICsMessage.REQUEST_MESSAGE_KEY);

        // 電文結果オブジェクト取得します。
        MakerContactListResBO res = new MakerContactListResBO(req);

        try {
            // データコネクションを取得します。
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // Sophia側からのレスポンスオブジェクトを取得します。
            MakerContactListResBO sres = (MakerContactListResBO) context
                    .get(MakerContactListSophiaResBO.SOPHIA_RES_BO);

            // Sophia側結果セットを結果保持リストに格納します。
            List lst = sres.getResult();

            // ヘッダ情報を格納したBOを取り出します。
            SComContactHeaderGetResBO headInfoBO = (SComContactHeaderGetResBO) context
                    .get(SComContactHeaderGetResBO.HEADER_INFO);

            // 対応基本IDを取得します。
            String strTaiouID = headInfoBO.getTaiouId();

            // 詳細情報を格納するためのリストです。
            ArrayList resltList = new ArrayList();

            // 対応基本IDがない場合、sophia側の情報だけをセットします。
            // CWK2-0220 SI4 修正開始（コメントアウトはずす）
            if (strTaiouID == null || strTaiouID.length() == 0) {
                resltList = new ArrayList(lst);

            // 対応基本IDがあれば、新OPS側の情報を取得します。
            } else {
            // CWK2-0220 SI4 修正終了（コメントアウトはずす）
                for (int i = 0; i < lst.size(); i++) {
                    Map record = null;
                    // Sophiaデータを取り出します。
                    record = (HashMap) lst.get(i);
                    MakerContactListReqBO nreq = new MakerContactListReqBO(req);
                    // メーカ連絡先KEY
                    nreq.setRenrakuId(Integer.parseInt(
                            (String.valueOf(record.get(MakerContactListSophiaResBO.RENRAKU_KEY)))));
                    // メーカ名CD
                    nreq.setMakerCd(Integer.parseInt(
                            (String.valueOf(record.get(MakerContactListSophiaResBO.KAISYA_CD)))));
                    // 対応ID
                    if (strTaiouID == null || strTaiouID.equals("")) {
                        nreq.setTaiouId(NullValueConstants.LONG_NULL);
                    } else {
                        nreq.setTaiouId(Long.parseLong(strTaiouID));
                    }
                    // 連絡先区分（６：メーカ）
                    nreq.setRenrakuKbn(SupportRenrakuKbnCdConstants.MAKER);

                    // DAOを作成
                    NopsMakerInfoGetDAO dao = new NopsMakerInfoGetDAO();

                    // DAOを実行
                    Collection result = dao.select(conn, nreq);
                    List rlst = new ArrayList(result);

                    // 電文レスポンスに結果を格納します。
                    if (rlst != null && rlst.size() > 0) {
                        for (int j = 0; j < rlst.size(); j++) {
                            Map wkMap = (HashMap) rlst.get(j);
                            int renHai = ((Integer) wkMap
                                    .get(MakerContactListResBO.REN_HAISN_SBT)).intValue();
                            if (renHai == RenHaisnSbtConstants.MAKERREN) {
                                record.put(MakerContactListResBO.RENRAKU, wkMap);
                            } else if (renHai == RenHaisnSbtConstants.INFO_PUBLISH) {
                                record.put(MakerContactListResBO.HAISHIN, wkMap);
                            }
                        }
                    }
                    // 連絡・情報配信データを結果リストにセットします。
                    resltList.add(record);
                }
            // CWK2-0220 SI4 修正開始（コメントアウトはずす）
            }
            // CWK2-0220 SI4 修正終了（コメントアウトはずす）

            // ヘッダ情報を取り出します。
            res.setHeader(headInfoBO.getHeader());

            // 詳細情報をセットします。
            res.setResult(resltList);
            res.setProcessResult(ProcessResultConstants.NORMAL);

        } catch (Exception e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } finally {
            context.put(ICsMessage.REQUEST_MESSAGE_KEY, req);
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
        }
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context) throws BusinessComponentException,
            EscapeBusinessComponentException {
        if (MHH.isDebug()) {
            MHH.debug("Start [" + CLASS_NAME + "] " + FUNCTION_NAME);
            MHH.debug("req:" + context.get(ICsMessage.REQUEST_MESSAGE_KEY));
        }
    }

    // CWK2-0092FC2 削除開始
//    /**
//     * <p>[概 要] 例外発生時の処理を実行します。</p>
//     * <p>[詳 細] 例外発生時の処理を行います。</p>
//     * <p>[備 考] CWK2-0092FC2 対応により削除。</p>
//     * @param context 共有オブジェクト格納オブジェクト
//     * @param e Exceptionから派生した例外
//     * @throws BusinessComponentException 例外発生時処理の実行に失敗した場合
//     * @throws EscapeBusinessComponentException 例外発生時処理の実行に失敗した場合
//     */
//    protected void doCatch(BusinessComponentContext context, Exception e) throws BusinessComponentException,
//            EscapeBusinessComponentException {
//        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
//        ErrorLogHelper logHelper = new ErrorLogHelper();
//        logHelper.setExecutorName(FUNCTION_NAME);
//        logHelper.setUserId(req.getUserId());
//        logHelper.setException(e);
//        logHelper.writeLog();
//    }
    // CWK2-0092FC2 削除終了

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context) throws BusinessComponentException,
            EscapeBusinessComponentException {

    }

    /**
     * <p>[概 要] ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param logLevel ログレベル
     * @param msgId ログ出力メッセージID
     * @param msgValues ログ出力編集パラメータ
     */
    private void writeLog(BusinessComponentContext context, int logLevel, String msgId, Object[] msgValues) {
        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        AbstractLogHelper logHelper = null;
        if (logLevel == MessageHandler.FATAL) {
            logHelper = new FatalErrorLogHelper();
        } else if (logLevel == MessageHandler.ERROR) {
            logHelper = new ErrorLogHelper();
        } else if (logLevel == MessageHandler.WARNING) {
            logHelper = new WarningLogHelper();
        } else if (logLevel == MessageHandler.INFO) {
            logHelper = new InformationLogHelper();
        } else {
            return;
        }
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(msgId);
        if (msgValues != null) {
            logHelper.setMessageValues(msgValues);
        }
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param logLevel ログレベル
     * @param msgId ログ出力メッセージID
     */
    private void writeLog(BusinessComponentContext context, int logLevel, String msgId) {
        writeLog(context, logLevel, msgId, null);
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
 * $Log: NopsMakerInfoGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
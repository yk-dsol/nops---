package jp.co.ntt_f.ops.operation.bizcomponent.support.supportbasic.supportinfolist;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
// CWK2-0092FC2 削除行
//import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
// CWK2-0092FC2 削除行
//import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComSupportStatusChgAndDelBC;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.SupportInfoReqSbtCdConstants;
import jp.co.ntt_f.ops.message.cs.support.common.SComSupportStatusChgAndDelBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportInfoReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportInfoResBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 対応一覧更新の業務ロジッククラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/19 CWK2-0105SP  対応。
 *            2006/09/11 CWK2-0092FC2 対応。
 *            2007/03/21 CW22-0211SI  対応。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 宋 万発 初版
 * @author 2006/05/19 内海 淳 CWK2-0105SP  対応
 * @author 2006/09/11 山口 優 CWK2-0092FC2 対応
 * @author 2007/03/21 松島 寿 CW22-0211SI  対応
 */
public class SupportInfoListProcBC
        extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportInfoListProcBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "対応一覧更新業務ロジック";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "SupportInfoListProcBC";

    /**
     * DB更新競合の場合のメッセージIDです。
     */
    private static final String ERROR_ID_LOCK = "CZ00120";

    /**
     * 既に削除されていた場合のメッセージIDです。
     */
    private static final String ERROR_ID_DEL = "CZ00121";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SupportInfoListProcBC.class);

    /**
     * ヒント句です。
     */
    private static final String HINT_DEL = DBUtil.createDelHint("",
            "SupportInfoListProcBC");

    /**
     * ヒント句です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHint("",
            "SupportInfoListProcBC");

    /**
     * ヒント句です。
     */
    private static final String HINT_SEL = DBUtil.createSelHint("",
            "SupportInfoListProcBC");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SupportInfoListProcBC(BusinessComponentContext context) {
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
    protected void doMain(BusinessComponentContext context) throws BusinessComponentException,
            EscapeBusinessComponentException {

        // 電文からリクエストBOを取得します
        SupportInfoReqBO req = (SupportInfoReqBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        // レスポンスBO生成します
        SupportInfoResBO res = new SupportInfoResBO(req);
        int reSearchFlag = 0;

        try {
            // コネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            int count = 0; //更新結果件数
            int reqSbtCd = req.getReqSbtCd();
            long[] taiouIdList = req.getTaiouIdList();

            if (GekijinFlgConstants.CHANGE_DELIVERY != req.getSrvGekijinFlg()) {
                if (taiouIdList != null && taiouIdList.length > 0) {

                    count = taiouIdList.length;

                    // 電文からリクエストBOを取得します
                    SComSupportStatusChgAndDelBO reqBO = new SComSupportStatusChgAndDelBO(req);

                    if (reqSbtCd == SupportInfoReqBO.REQ_SBT_TAIOU_KIJI) {
                        reqBO.setReqSbtCd(0);
                    } else if (reqSbtCd == SupportInfoReqBO.REQ_SBT_TAIOU_END) {
                        reqBO.setReqSbtCd(SupportInfoReqSbtCdConstants.FIN);
                    } else if (reqSbtCd == SupportInfoReqBO.REQ_SBT_TAIOU_REDO) {
                        reqBO.setReqSbtCd(SupportInfoReqSbtCdConstants.RESET);
                    } else if (reqSbtCd == SupportInfoReqBO.REQ_SBT_TAIOU_DEL) {
                        reqBO.setReqSbtCd(SupportInfoReqSbtCdConstants.DELETE);
                    }

                    context.put(ICsMessage.REQUEST_MESSAGE_KEY, reqBO);

                    // 呼出共通ビジネスコンポーネント
                    IBusinessComponent bc = new SComSupportStatusChgAndDelBC(context);

                    // 共通ビジネスコンポーネント呼出
                    SComSupportStatusChgAndDelBO resBO = null;
                    try {
                        bc.action();
                        // 結果格納BO
                        resBO = (SComSupportStatusChgAndDelBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
                        // 結果情報コピー
                        res.setProcessResult(resBO.getProcessResult());
                        res.setDialogMessageId(resBO.getDialogMessageId());
                        res.setDialogMessage(resBO.getDialogMessage());
                        res.setOkList(resBO.getOkList());
                        res.setNgList(resBO.getNgList());
                        reSearchFlag = 1;
                    } catch (EscapeBusinessComponentException e) {
                        // 結果格納BO
                        resBO = (SComSupportStatusChgAndDelBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
                        if (resBO != null) {
                            String errCd = resBO.getProcessResult();
                            if (errCd.equals(SComSupportStatusChgAndDelBO.ERROR_NO_DATA_UPDATED)
                                || errCd.equals(SComSupportStatusChgAndDelBO.ERROR_NO_DATA_DELETED)
                                || (resBO.getOkList() != null && !resBO.getOkList().isEmpty())
                                || (resBO.getNgList() != null && !resBO.getNgList().isEmpty())) {
                                reSearchFlag = 2;
                            }
                            // 結果情報コピー
                            res.setProcessResult(resBO.getProcessResult());
                            res.setDialogMessageId(resBO.getDialogMessageId());
                            res.setDialogMessage(resBO.getDialogMessage());
                            // CW22-0211SI 追加行
                            res.setDialogMessageKind(resBO.getDialogMessageKind());
                            res.setOkList(resBO.getOkList());
                            res.setNgList(resBO.getNgList());
                            throw e;
                        }
                    }
                } else {
                    reSearchFlag = 1;
                }
            } else {
                reSearchFlag = 1;
            }

            // 結果正常
            res.setUpdelCount(count);
            res.setProcessResult(ProcessResultConstants.NORMAL);

        } catch (EscapeBusinessComponentException e) {
            throw e;
        } catch (BusinessComponentException e) {
            throw e;
        } catch (Exception e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } finally {

            //CWK2-0105SP 追加開始
            req.setSearchMode(SupportInfoReqBO.SEARCH_COUNT_BASIC);
            //CWK2-0105SP 追加終了

            context.put(ICsMessage.REQUEST_MESSAGE_KEY, req);
            if (reSearchFlag > 0) {
                try {
                    // 対応情報一覧検索処理実行
                    IBusinessComponent bc = new SupportInfoListInitBC(context);
                    bc.action();
                    SupportInfoResBO resBO = res;
                    res = (SupportInfoResBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
                    res.setOkList(resBO.getOkList());
                    res.setNgList(resBO.getNgList());
                    if (reSearchFlag == 2) {
                        res.setDialogMessageId(resBO.getDialogMessageId());
                        res.setDialogMessage(resBO.getDialogMessage());
                    }
                    //CWK2-0105SP 追加開始
                    //if (MHH.isDebug()) {
                    //    MHH.debug("取得レスポンス" + res.getBasicResultList().size());
                    //}
                    //CWK2-0105SP 削除終了
                    context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
                } catch (EscapeBusinessComponentException e) {
                    SupportInfoResBO resBO = res;
                    res = (SupportInfoResBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
                    res.setOkList(resBO.getOkList());
                    res.setNgList(resBO.getNgList());
                    if (reSearchFlag == 2) {
                        res.setDialogMessageId(resBO.getDialogMessageId());
                        res.setDialogMessage(resBO.getDialogMessage());
                    }
                    context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
                    throw e;
                } catch (Exception e) {
                    throw new BusinessComponentException(e.getMessage(), e);
                }
            }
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
        if (MHH.isDebug()) {
            MHH.debug("res:" + context.get(ICsMessage.RESPONSE_MESSAGE_KEY));
            MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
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
 * $Log: SupportInfoListProcBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
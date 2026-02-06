package jp.co.ntt_f.ops.operation.bizcomponent.general.bilsrch.bilsrch;

import java.util.List;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.general.bilsrch.bilsrch.BilDataReqBO;
import jp.co.ntt_f.ops.message.cs.general.bilsrch.bilsrch.BilDataResBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] ビル情報検索処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/04 CWK2-0004FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 俊輝
 * @author 2006/08/04 伊藤正顕 CWK2-0004FC2 故障改修
 */
public class BilSrchBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BilSrchBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 検索結果がゼロ件だった場合のメッセージIDです。
     */
    //CWK2-0004FC2 修正開始
    //private static final String SEARCH_RESULT_ZERO = "CZ00106";
    private static final String SEARCH_RESULT_ZERO = "CZ00013";
    //CWK2-0004FC2 修正終了
    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ビル情報検索処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(BilSrchBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public BilSrchBC(BusinessComponentContext context) {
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


        // リクエストBO
        BilDataReqBO req = null;
        // レスポンスBO
        BilDataResBO res = null;

        try {
            //コネクションの取得をします。
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
            //電文からリクエストBOを取得
            req = (BilDataReqBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
            res = new BilDataResBO(req);

            res.setSrchType(req.getSrchType());
            res.setSitenCd(req.getSitenCd());
            res.setEigyoCd(req.getEigyoCd());
            res.setScCd(req.getScCd());
            res.setSisnkaiCd(req.getSisnkaiCd());
            res.setBillNm(req.getBillNm());
            res.setSrchPattern(req.getSrchPattern());

            // 東西OPC判別フラグ
            int weOpcFlg = req.getWeOpcFlg();

            ISelectDataAccessObject dao = null;
            List result = null;
            if (weOpcFlg == BilDataReqBO.WEOPC_FLG_INDIVIDUAL
                || weOpcFlg == BilDataReqBO.WEOPC_FLG_BASIC) {
                // ビル情報検索（基本・個別）処理を呼び出します。
                dao = new BilInfoSrchInMonitorAreaDAO(req.getUserId());
                result = (List) dao.select(conn, req);

            } else {
                // ビル情報検索（東西全国）処理を呼び出します。
                dao = new BillDataDAO(req.getUserId());
                result = (List) dao.select(conn, req);
            }

            if (result.size() <= 0) {

                //エラー電文
                res.setDialogMessageId(SEARCH_RESULT_ZERO);
                res.setDialogMessage(MessageHandlerUtil.getMessage(SEARCH_RESULT_ZERO));
                res.setProcessResult(BilDataResBO.RESULT_NO_BILL_DATA);

                //エラー電文セット(コンポーネントコンテキスト)
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
                throw new EscapeBusinessComponentException();
            }
            res.setBilResultList(result);

            // 検索結果正常
            res.setProcessResult(ProcessResultConstants.NORMAL);
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
        } catch (EscapeBusinessComponentException e) {
            throw e;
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
    protected void init(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {
        if (MHH.isDebug()) {
            MHH.debug(getFunctionName() + " ###### 処理開始 #####");
            MHH.debug("req:" + context.get(ICsMessage.REQUEST_MESSAGE_KEY));
        }
    }

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {
        if (MHH.isDebug()) {
            MHH.debug("res:" + context.get(ICsMessage.RESPONSE_MESSAGE_KEY));
            MHH.debug(getFunctionName() + " ###### 処理終了 #####");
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
 * $Log: BilSrchBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */

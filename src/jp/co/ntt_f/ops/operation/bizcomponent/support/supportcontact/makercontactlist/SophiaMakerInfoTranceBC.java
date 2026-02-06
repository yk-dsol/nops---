package jp.co.ntt_f.ops.operation.bizcomponent.support.supportcontact.makercontactlist;

import java.rmi.RemoteException;
import java.sql.SQLException;
import java.util.ArrayList;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.message.sophia.AbstractSophiaResponseMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.contact.SComContactListGetNopsMakerDAO;
import jp.co.ntt_f.ops.common.bizcomponent.contact.SComContactListGetNopsMakerReqBO;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.makercontactlist.MakerContactListReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.makercontactlist.MakerContactListResBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.sophia.operation.rmi.support.IMakerContactListRMI;
import jp.co.ntt_f.ops.sophia.operation.rmi.support.MakerContactListSophiaReqBO;
import jp.co.ntt_f.ops.sophia.operation.rmi.support.MakerContactListSophiaResBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] メーカ連絡先一覧情報（SOPHIA側）取得のビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 俊輝
 */
public class SophiaMakerInfoTranceBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SophiaMakerInfoTranceBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名を格納し、返却します。
     */
    private static final String FUNCTION_NAME = "メーカ連絡先一覧情報(SOPHIA側)取得BC";

    /**
     * システムエラー時のメッセージIDです。
     */
    private static final String SYSTEM_ERROR = "CZ00102";


    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(SophiaMakerInfoTranceBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext リクエストオブジェクト
     */
    public SophiaMakerInfoTranceBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] RMIの機能を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context リクエストオブジェクト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        // CS間リクエストメッセージ
        MakerContactListReqBO req = (MakerContactListReqBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // CS間レスポンスメッセージ (共通ヘッダをリクエストからコピー)
        MakerContactListResBO res = new MakerContactListResBO(req);

        // SOPHIAへのリクエストメッセージ
        MakerContactListSophiaReqBO sreq = new MakerContactListSophiaReqBO();

        // リモートオブジェクトのメソッドの実行結果
        AbstractSophiaResponseMessage result;

        // CS間リクエストをSOPHIAへのリクエストへ設定します。
        sreq.setKansiSoutiID(req.getSotiId());
        sreq.setOpcSbtCd(req.getOpcSbtCd());
        sreq.setUserId(req.getUserId());

        //実行区分を取得
        int execKbn = req.getExecKbn();

        // 装置情報を取得します。
        try {
            //コネクションを取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            ArrayList lst = new ArrayList();

            //NOPSメーカ情報リクエストBO作成
            SComContactListGetNopsMakerReqBO makerReqBo = new SComContactListGetNopsMakerReqBO();

            makerReqBo.setSitenCd(req.getSitenCd());
            makerReqBo.setBillId(req.getBillId());
            makerReqBo.setEigyoCd(req.getEigyoCd());
            makerReqBo.setScCd(req.getScCd());
            makerReqBo.setSetubiId(req.getSotiId());

            //DAOを作成
            SComContactListGetNopsMakerDAO dao = new SComContactListGetNopsMakerDAO();
            //DAOを実行
            lst = (ArrayList)dao.select(conn, makerReqBo);
            // 対応装置種別コードリストが0件の場合はシステムエラーにします。
            if (lst.size() == 0) {
                // エラー電文
                res.setDialogMessageId(SYSTEM_ERROR);
                res.setDialogMessage(MessageHandlerUtil.getMessage(SYSTEM_ERROR));
                res.setProcessResult(ProcessResultConstants.ERROR);
                // エラー電文セット(コンポーネントコンテキスト)
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
                throw new EscapeBusinessComponentException();
            }
            //検索結果をBOに格納
            sreq.setSotiIdList(lst);

        } catch (SQLException e) {
            res.setProcessResult(ProcessResultConstants.ERROR);
            //エラー電文セット(コンポーネントコンテキスト)
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
            throw new BusinessComponentException(e.getMessage(), e);
        }

        // SOPHIAからのレスポンス
        MakerContactListSophiaResBO sres = new MakerContactListSophiaResBO();

        try {
            // リモートオブジェクトの取得
            IMakerContactListRMI obj = (IMakerContactListRMI) getRemoteObject(IMakerContactListRMI.BIND_NAME);
            result = obj.getData(sreq, sres);
        } catch (RemoteException e2) {
            throw new BusinessComponentException(e2.getMessage(), e2);
        }
        // SOPHIA側情報の取得
        sres = (MakerContactListSophiaResBO) result;

        //エラーメッセージが設定されていなければ、リモート側は正常終了
        if (sres.getDialogMessageId() == null && sres.getDialogMessage() == null) {
            // 検索結果の存在に関わらず、正常
            res.setProcessResult(ProcessResultConstants.NORMAL);
            res.setResult(sres.getResult());
            context.put(MakerContactListSophiaResBO.SOPHIA_RES_BO, res);
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);

        } else {
            // リモート側でエラーの場合
            // エラー電文
            res.setDialogMessageId(sres.getDialogMessageId());
            res.setDialogMessage(sres.getDialogMessage());
            res.setProcessResult(ProcessResultConstants.ERROR);
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
            throw new EscapeBusinessComponentException();
        }
    }

    /**
     * <p>[概 要] 実行機能名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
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
     * <p>[概 要] 入力チェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 入力チェック実行に失敗した場合
     * @throws EscapeBusinessComponentException 入力チェック実行に失敗した場合
     */
    protected void validate(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {
        if (MHH.isDebug()) {
            MHH.debug(getFunctionName() + " ###### 入力チェック #####");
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
}

/*
 * $Log: SophiaMakerInfoTranceBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfodisp.opestatinfodisp;

import java.sql.SQLException;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp.InitInfoGetReplyMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 初期情報取得処理ビジネスコンポネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 */
public class InitInfoGetBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InitInfoGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(InitInfoGetBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "初期情報取得処理ビジネスコンポネント";

    /**
     * 運転状態情報の取得間隔が該当データなしの場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_CC05004 = "CC05004";

    /**
     * 運転状態取得のコード値です。
     */
    private static final String CODE_VALUE = "21";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext ビジネスコンポネントコンテキスト
     */
    public InitInfoGetBC(BusinessComponentContext componentContext) {

        super(componentContext);
    }


    /**
     * <p>[概 要] 初期情報取得処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException,
                    EscapeBusinessComponentException {

        try {
            MHH.debug("初期情報取得処理ビジネスコンポネント開始");

            // 初期情報取得応答電文取得
            InitInfoGetReplyMsgBO responseBO = (InitInfoGetReplyMsgBO) context
                            .get(ICsMessage.RESPONSE_MESSAGE_KEY);

            // ＤＢコネクションの取得
            DBConnection conn = (DBConnection) context
                            .get(DB_CONNECTION_KEY);

            // 汎用コードマスタから運転状態情報の取得間隔を取得
            String opeStatGetInterval = MultipurpCodeManager.getMultipurpCode(conn,
                    MultipurpCodeManager.CONTROL_FUNC_GET_INTERVAL,
                    CODE_VALUE,
                    MultipurpCodeManager.CODE_PROP1);

            if (MHH.isDebug()) {
                MHH.debug("運転状態情報取得間隔取得 結果 [" + opeStatGetInterval + "]");
            }

            if (opeStatGetInterval == null) {
                // 運転状態情報の取得間隔取得結果が該当データなしの場合

                // 警告情報を結果電文へ格納
                responseBO.setDialogMessageId(MESSAGE_ID_CC05004);
                responseBO.setDialogMessage(MessageHandlerUtil
                                .getMessage(MESSAGE_ID_CC05004));
                responseBO.setProcessResult(ProcessResultConstants.ERROR);
                // 結果電文をコンポーネントコンテキストに格納
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, responseBO);
                // 失敗
                throw new EscapeBusinessComponentException();
            }


            int opeStatGetIntervalInt;
            try {
                opeStatGetIntervalInt = Integer.parseInt(opeStatGetInterval);
            } catch (NumberFormatException e) {
                // 警告情報を結果電文へ格納
                responseBO.setDialogMessageId(MESSAGE_ID_CC05004);
                responseBO.setDialogMessage(MessageHandlerUtil
                                .getMessage(MESSAGE_ID_CC05004));
                responseBO.setProcessResult(ProcessResultConstants.ERROR);
                // 結果電文をコンポーネントコンテキストに格納
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, responseBO);
                // 失敗
                throw new EscapeBusinessComponentException();
            }

            // 運転状態取得間隔を設定
            responseBO.setOpeStatGetInterval(opeStatGetIntervalInt);

        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException("SQLException", e);
        }

        MHH.debug("初期情報取得処理ビジネスコンポネント終了");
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
 * $Log: InitInfoGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
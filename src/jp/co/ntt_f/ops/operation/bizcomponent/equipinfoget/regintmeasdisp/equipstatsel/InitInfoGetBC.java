package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.equipstatsel;

import java.sql.SQLException;
import java.util.Collection;
import java.util.Iterator;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.equipstatsel.InitInfoGetReqMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.equipstatsel.InitInfoGetRsltMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 初期情報取得処理ビジネスコンポネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] J2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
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
     * スナップグループ管理の取得処理結果が該当データなしの場合
     */
    private static final String MESSAGE_ID_CZ00106 = "CZ00106";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "初期情報取得処理ビジネスコンポネント";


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
     * @param componentContext 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext componentContext)
                    throws BusinessComponentException,
                    EscapeBusinessComponentException {

        try {
            MHH.debug("初期情報取得処理開始");

            // 初期情報取得要求電文取得
            InitInfoGetReqMsgBO requestBO = (InitInfoGetReqMsgBO) componentContext
                            .get(ICsMessage.REQUEST_MESSAGE_KEY);

            // 初期情報取得結果電文取得
            InitInfoGetRsltMsgBO responseBO = (InitInfoGetRsltMsgBO) componentContext
                            .get(ICsMessage.RESPONSE_MESSAGE_KEY);

            // ＤＢコネクションの取得
            DBConnection conn = (DBConnection) componentContext
                            .get(DB_CONNECTION_KEY);

            // select データアクセスオブジェクト
            ISelectDataAccessObject selectDAO = null;

            // select 結果のコレクション
            Collection result = null;

            Iterator recode = null;

            // データアクセスオブジェクトの作成
            selectDAO = new SnapGroupManageGetDAO(requestBO.getUserId());

            // パラメータの作成
            SnapGroupManageSrchBO paramBO = new SnapGroupManageSrchBO();
            paramBO.setBillId(requestBO.getBillId());
            paramBO.setUserId(requestBO.getUserId());

            if (MHH.isDebug()) {
                MHH.debug("スナップグループ管理の取得実行パラメータ [" + paramBO.toString() + "]");
            }

            MHH.debug("スナップグループ管理の取得 開始");

            // スナップグループ管理の取得実行
            result = selectDAO.select(conn, paramBO);

            MHH.debug("スナップグループ管理の取得 終了");

            if (MHH.isDebug()) {
                MHH.debug("スナップグループ管理の取得結果 [" + result.toString() + "]");
            }

            if (result != null && 0 < result.size()) {

                int size = result.size();

                if (MHH.isDebug()) {
                    MHH.debug("スナップグループ管理の取得 件数[" + size + "]");
                }

                recode = result.iterator();

                SnapGroupManageSrchRsltBO rec;

                // スナップグループ管理ＩＤ
                long[] snapGId = new long[size];
                // スナップ種別
                String[] snapSbt = new String[size];
                // コード名称
                String[] codePropNm = new String[size];
                // 組織アカウント名称
                String[] strNm = new String[size];
                // ユーザ名称
                String[] userNm = new String[size];
                // 記録日時
                String[] kirokuMdt = new String[size];
                // 削除対象フラグ
                int[] delTaishoFlg = new int[size];

                for (int i = 0; i < size; i++) {

                    rec = (SnapGroupManageSrchRsltBO) recode.next();

                    // スナップグループ管理ＩＤ
                    snapGId[i] = rec.getSnapGId();
                    // スナップ種別
                    snapSbt[i] = rec.getSnapSbt();
                    // コード名称
                    codePropNm[i] = rec.getCodePropNm();
                    // 組織アカウント名称
                    strNm[i] = rec.getStrNm();
                    // ユーザ名称
                    userNm[i] = rec.getUserNm();
                    // 記録日時
                    kirokuMdt[i] = rec.getKirokuMdt();
                    // 削除対象フラグ
                    delTaishoFlg[i] = rec.getDelTaishoFlg();
                }

                // 件数
                responseBO.setSetubiStateCount(size);
                // スナップグループ管理ＩＤ
                responseBO.setSetubiStateSnapGId(snapGId);
                // スナップ種別
                responseBO.setSetubiStateSnapSbt(snapSbt);
                // スナップ種別名称
                responseBO.setSetubiStateSnapSbtNm(codePropNm);
                // 保護区分
                responseBO.setSetubiStateHogoKbn(delTaishoFlg);
                // 記録日時
                responseBO.setSetubiStateKirokuMdt(kirokuMdt);
                // 組織アカウント名称
                responseBO.setSetubiStateStrNm(strNm);
                // ユーザ名称
                responseBO.setSetubiStateUserNm(userNm);

            } else {
                // スナップグループ管理の取得が０件のとき

                // 警告情報を結果電文へ格納
                responseBO.setDialogMessageId(MESSAGE_ID_CZ00106);
                responseBO.setDialogMessage(MessageHandlerUtil
                                .getMessage(MESSAGE_ID_CZ00106));
                responseBO.setProcessResult(ProcessResultConstants.ERROR);
                // 結果電文をコンポーネントコンテキストに格納
                componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY,
                                responseBO);
                // 失敗
                throw new EscapeBusinessComponentException();
            }

            // 結果情報を結果電文へ格納
            responseBO.setProcessResult(ProcessResultConstants.NORMAL);
            // 結果電文をコンポーネントコンテキストに格納
            componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY,
                            responseBO);

        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException("SQLException", e);
        }

        MHH.debug("初期情報取得処理終了");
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
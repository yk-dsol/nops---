package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.remotectrlsetup;

import java.sql.SQLException;
import java.util.Collection;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.remotectrlsetup.BarcdNumSrchReqMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.remotectrlsetup.BarcdNumSrchResMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.remotectrlsetup.BillInfoBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.remotectrlsetup.EquipInfoBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] バーコード番号検索処理ビジネスコンポネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/06/08 CWK2-0122 PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2006/06/08 梅崎 聡 CWK2-0122 PT2 故障対応
 */
public class BarcdNumSrchProcBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BarcdNumSrchProcBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "バーコード番号検索処理ビジネスコンポネント";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(BarcdNumSrchProcBC.class);

    /**
     * 監視対象装置チェック、ビル情報なしの場合のメッセージＩＤです。
     */
    // CWK2-0122 PT2 修正開始
//  private static final String MESSAGE_ID_CD02006 = "CD02006";
    private static final String MESSAGE_ID_CD02002 = "CD02002";
    // CWK2-0122 PT2 修正終了

    /**
     * 設備情報なしの場合のメッセージＩＤです。
     */
    // CWK2-0122 PT2 修正開始
//  private static final String MESSAGE_ID_CD02002 = "CD02002";
    private static final String MESSAGE_ID_CD02006 = "CD02006";
    // CWK2-0122 PT2 修正終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext コンポネントコンテキスト
     */
    public BarcdNumSrchProcBC(BusinessComponentContext componentContext) {

        super(componentContext);
    }

    /**
     * <p>[概 要] バーコード番号検索処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }
        // 要求電文を取得
        BarcdNumSrchReqMsgBO requestBO = (BarcdNumSrchReqMsgBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        // 応答電文を取得
        BarcdNumSrchResMsgBO responseBO = (BarcdNumSrchResMsgBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

        try {
            // ＤＢコネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // 監視対象装置取得
            MonitorTargetEquipGetDAO monitorTargetEquipGetDAO = new MonitorTargetEquipGetDAO(
                requestBO.getUserId());
            Collection resultSotiID = monitorTargetEquipGetDAO.select(conn,
                requestBO);
            int sizeSotiID = resultSotiID.size();
            if (sizeSotiID == 0) {

                // 警告情報を結果電文へ格納
                // CWK2-0122 PT2 修正開始
//              responseBO.setDialogMessageId(MESSAGE_ID_CD02006);
//              responseBO.setDialogMessage(MessageHandlerUtil.getMessage(MESSAGE_ID_CD02006));
                responseBO.setDialogMessageId(MESSAGE_ID_CD02002);
                responseBO.setDialogMessage(MessageHandlerUtil.getMessage(MESSAGE_ID_CD02002));
                // CWK2-0122 PT2 修正終了
                responseBO.setProcessResult(ProcessResultConstants.ERROR);
                // 結果電文をコンポーネントコンテキストに格納
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, responseBO);
                // 失敗
                throw new EscapeBusinessComponentException();
            }
            Object objSotiId = resultSotiID.toArray();
            String[] sotiId = new String[sizeSotiID];
            System.arraycopy(objSotiId, 0, sotiId, 0, sizeSotiID);
            requestBO.setSotiId(sotiId);

            // ビル情報取得（バーコード番号）
            BarcdBilInfoGetDAO barcdBilInfoGetDAO = new BarcdBilInfoGetDAO(
                requestBO.getUserId());
            Collection resultBillInfo = barcdBilInfoGetDAO.select(conn,
                requestBO);
            int sizeBillInfo = resultBillInfo.size();
            if (sizeBillInfo == 0) {

                // 警告情報を結果電文へ格納
                // CWK2-0122 PT2 修正開始
//              responseBO.setDialogMessageId(MESSAGE_ID_CD02006);
//              responseBO.setDialogMessage(MessageHandlerUtil.getMessage(MESSAGE_ID_CD02006));
                responseBO.setDialogMessageId(MESSAGE_ID_CD02002);
                responseBO.setDialogMessage(MessageHandlerUtil.getMessage(MESSAGE_ID_CD02002));
                // CWK2-0122 PT2 修正終了
                responseBO.setProcessResult(ProcessResultConstants.ERROR);
                // 結果電文をコンポーネントコンテキストに格納
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, responseBO);
                // 失敗
                throw new EscapeBusinessComponentException();
            }
            BillInfoBO billInfo = (BillInfoBO) resultBillInfo.toArray()[0];
            responseBO.setBillInfoBO(billInfo);

            BarcdEquipInfoGetDAO barcdEquipInfoGetDAO = new BarcdEquipInfoGetDAO(
                requestBO.getUserId());

            Collection resultEquipInfo = barcdEquipInfoGetDAO.select(conn,
                requestBO);

            int sizeEquipInfo = resultEquipInfo.size();

            if (sizeEquipInfo == 0) {

                // 警告情報を結果電文へ格納
                // CWK2-0122 PT2 修正開始
//              responseBO.setDialogMessageId(MESSAGE_ID_CD02002);
//              responseBO.setDialogMessage(MessageHandlerUtil.getMessage(MESSAGE_ID_CD02002));
                responseBO.setDialogMessageId(MESSAGE_ID_CD02006);
                responseBO.setDialogMessage(MessageHandlerUtil.getMessage(MESSAGE_ID_CD02006));
                // CWK2-0122 PT2 修正終了
                responseBO.setProcessResult(ProcessResultConstants.ERROR);
                // 結果電文をコンポーネントコンテキストに格納
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, responseBO);
                // 失敗
                throw new EscapeBusinessComponentException();
            }
            Object objEquipInfo = resultEquipInfo.toArray();
            EquipInfoBO[] equipInfo = new EquipInfoBO[sizeEquipInfo];
            System.arraycopy(objEquipInfo, 0, equipInfo, 0, sizeEquipInfo);
            responseBO.setEquipInfoNum(sizeEquipInfo);
            responseBO.setEquipInfoBO(equipInfo);

        } catch (SQLException e) {

            // SQL例外発生 ビジネストランザクションへ throw
            throw new BusinessComponentException("", e);
        }

        // コンテキストに応答電文を設定
        context.put(ICsMessage.RESPONSE_MESSAGE_KEY, responseBO);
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
 * $Log: BarcdNumSrchProcBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
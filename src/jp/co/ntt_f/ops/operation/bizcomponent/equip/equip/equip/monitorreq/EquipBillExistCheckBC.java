package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.common.bizcomponent.data.MonitorDataCreateBilMdbMessageBO;
import jp.co.ntt_f.ops.common.bizcomponent.data.MonitorDataCreateCommon;
import jp.co.ntt_f.ops.common.bizcomponent.data.MonitorDataCreateReMdbMessageBO;
import jp.co.ntt_f.ops.common.bizcomponent.data.MonitorDataCreateSnmpMdbMessageBO;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] データ作成対象設備のビルの存在チェックを行うビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/03/17 CWK2-0015SP 対応により追加。
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 加奈
 */
public class EquipBillExistCheckBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipBillExistCheckBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(MonitorDataImportReBC.class);

    /**
     * エラー発生時のメッセージID です。
     */
    private static final String ERROR_NOT_EXIST = "LA00033";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "対象設備ビル存在チェック機能";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public EquipBillExistCheckBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("＿▲" + FUNCTION_NAME + " 開始▲＿");
        }

        DataSakuseiBO dbo = null;
        AbstractCsMessage req = null;
        String dataDistingCd = (String)context.get(MonitorDataCreateCommon.DATADISTINGCD_TYPE);
        if (dataDistingCd.equals(MonitorDataCreateCommon.BIL_MESSAGE_KEY)) {
            // ビルの場合
            req = (MonitorDataCreateBilMdbMessageBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
            dbo = ((MonitorDataCreateBilMdbMessageBO)req).getDataSakuseiBO();

        } else if (dataDistingCd.equals(MonitorDataCreateCommon.RE_MESSAGE_KEY)) {
            // ＲＥの場合
            req = (MonitorDataCreateReMdbMessageBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
            dbo = ((MonitorDataCreateReMdbMessageBO)req).getDataSakuseiBO();

        } else if (dataDistingCd.equals(MonitorDataCreateCommon.SNMP_MESSAGE_KEY)) {
            // ＳＮＭＰの場合
            req = (MonitorDataCreateSnmpMdbMessageBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
            dbo = ((MonitorDataCreateSnmpMdbMessageBO)req).getDataSakuseiBO();

        }

        DBConnection conn = null;
        try {
            conn = (DBConnection)context.get(DB_CONNECTION_KEY);
            // 対象設備のビルＩＤの取得
            EquipBillExistGetDAO selectDao =
                new EquipBillExistGetDAO(getBusinessComponentContext(), dbo.getDataYoukyuId());
            List billList = (List)selectDao.select(conn, dbo);
            if (MHH.isDebug()) {
                MHH.debug("対象設備ビルＩＤ取得件数 = [" + billList.size() + "]");
            }

            EquipBillExistCheckDAO checkDao = null;
            for (int i = 0; i < billList.size(); i++) {

                // パラメータの設定
                EquipBillExistCheckBO billBo = (EquipBillExistCheckBO)billList.get(i);
                billBo.setDataSakuseiId(dbo.getDataSakuseiId());

                // ビル存在チェック
                checkDao = new EquipBillExistCheckDAO(getBusinessComponentContext(), dbo.getDataYoukyuId());
                List existList = (List)checkDao.select(conn, billBo);
                if (MHH.isDebug()) {
                    MHH.debug("ビルＩＤ = [" + billBo.getBillId() + "]");
                    MHH.debug("ビル存在チェック = [" + existList.size() + "]");
                }

                if (existList.isEmpty()) {
                    // ビルテーブルに存在しないビルＩＤが存在した場合
                    String[] messageParam = new String[] {billBo.getBillId()};
                    writeErrorLogMsg(ERROR_NOT_EXIST, dbo.getUserId(), messageParam);
                    dbo.setErrorNaiyo(MessageHandlerUtil.getMessage(ERROR_NOT_EXIST, messageParam));

                    throw new EscapeBusinessComponentException();
                }
            }
            if (MHH.isDebug()) {
                MHH.debug("＿▼" + FUNCTION_NAME + " 終了▼＿");
            }

        } catch (EscapeBusinessComponentException e) {
            req.setProcessResult(ProcessResultConstants.ERROR);
            throw e;

        } catch (SQLException e) {
            req.setProcessResult(ProcessResultConstants.ERROR);
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] エラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージID
     * @param userId ユーザID
     * @param values メッセージのプレースホルダに埋め込む値の配列
     */
    private static void writeErrorLogMsg(String messageId, String userId, String[] values) {
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(userId);
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(values);
        logHelper.writeLog();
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
 * $Log: EquipBillExistCheckBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */

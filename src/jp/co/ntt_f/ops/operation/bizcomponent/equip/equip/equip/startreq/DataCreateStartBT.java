package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.startreq;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.soap.AbstractSoapRequestMessage;
import jp.co.ntt_f.ops.base.message.soap.ISoapMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaBO;
import jp.co.ntt_f.ops.common.bizcomponent.data.SchemaManager;
import jp.co.ntt_f.ops.operation.soap.equip.DataCreateStartRequestBO;
import jp.co.ntt_f.ops.operation.soap.equip.DataCreateStartResponseBO;
import jp.co.ntt_f.ops.operation.soap.equip.DataCreateStartResponseDetailBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
/**
 * <p>[概 要] データ作成開始要求処理トランザクションコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2017/06/23 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 松村 康右
 * @author 2017/06/23 陳 ろ III-V1-5-1 変更
 */
public final class DataCreateStartBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DataCreateStartBT.java,v 1.3 2017/06/23 11:20:27 chin Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH =
            MessageHandlerUtil.getMessageHandlingHelper(DataCreateStartBT.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "データ作成開始要求処理機能";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージ ID です。
     */
    private static final String CONNECTION_TIMEOUT_ERROR = "LZ00112";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public DataCreateStartBT(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/23 III-V1-5-1 変更。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("▲" + FUNCTION_NAME + " 開始▲");
        }

        DataCreateStartRequestBO req =
                (DataCreateStartRequestBO) context.get(ISoapMessage.REQUEST_MESSAGE_KEY);

        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        DBConnection conn = null;
        try {
            // スキーマ名の取得（状態検索用）
            // III-V1-5-1 変更行
            //AbstractSchemaBO schemaBo = SchemaManager.getInstance().getSchemaBO(dscProxy.getPrimaryOpcSbtCd());
            AbstractSchemaBO schemaBo = SchemaManager.getInstance().getSchemaBO(Integer.parseInt(req.getOpcSbtCd()));
            context.put(AbstractSchemaBO.PARAM_KEY, schemaBo);

            // 状態検索
            IBusinessComponent cbc = new DataCreateCheckBC(context);
            cbc.action();

            DataCreateStartResponseBO res = (DataCreateStartResponseBO) context.get(ISoapMessage.RESPONSE_MESSAGE_KEY);

            if (MHH.isDebug()) {
                MHH.debug("◇処理結果(状態検索)◇ステータス = " + res.getReturnCd());
            }

            if (res.getReturnCd().equals(DataCreateRequestCommon.STATUS_0)) {

                // スキーマ名の取得（データ作成要求管理作成用）
                schemaBo = SchemaManager.getInstance().getSchemaBO(Integer.parseInt(req.getOpcSbtCd()));
                context.put(AbstractSchemaBO.PARAM_KEY, schemaBo);

                // データ作成要求管理作成
                conn = dscProxy.getDBConnection(Integer.parseInt(req.getOpcSbtCd()));
                if (conn == null) {
                    writeFatalLog(context);
                    throw new EscapeBusinessComponentException();
                }
                context.put(DB_CONNECTION_KEY, conn);
                IBusinessComponent mbc = new DataCreateRequestManageBC(context);
                mbc.action();

                if (MHH.isDebug()) {
                    MHH.debug("◇処理結果(データ作成要求管理作成)◇ステータス = " + res.getReturnCd());
                }

                conn.commit();
            }


            if (MHH.isDebug()) {
                MHH.debug("Response.ステータス: " + res.getReturnCd());
                MHH.debug("Response.要求ＩＤ: " + res.getRequestId());
                MHH.debug("RepeatCount: " + res.getRepeatCount());
                if (res.getDetailBO() != null) {
                    if (res.getDetailBO().length == 0) {
                        MHH.debug("DetailBO: length = 0");
                    }
                    for (int i = 0; i < res.getDetailBO().length; i++) {
                        DataCreateStartResponseDetailBO bo = res.getDetailBO()[i];
                        MHH.debug("DetailBO[" + i + "]");
                        MHH.debug("    DataDistingCd : " + bo.getDataDistingCd());
                        MHH.debug("    DataTargetId  : " + bo.getDataTargetId());
                        MHH.debug("    TargetIdState : " + bo.getTargetIdState());
                    }
                } else {
                    MHH.debug("DetailBO is null");
                }
            }
            if (MHH.isDebug()) {
                MHH.debug("▼" + FUNCTION_NAME + " 終了▼");
            }

        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (BusinessComponentException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            throw e;
        } catch (EscapeBusinessComponentException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new EscapeBusinessComponentException();
                }
            }
            throw e;
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    writeWarningLog(context, e);
                }
            }
       }
    }

    /**
     * <p>[概 要] 異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    private void writeFatalLog(BusinessComponentContext context) {
        AbstractSoapRequestMessage req = (AbstractSoapRequestMessage) context.get(ISoapMessage.REQUEST_MESSAGE_KEY);
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(CONNECTION_TIMEOUT_ERROR);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param e 警告ログの出力原因となった例外
     */
    private void writeWarningLog(BusinessComponentContext context, Exception e) {
        AbstractSoapRequestMessage req = (AbstractSoapRequestMessage) context.get(ISoapMessage.REQUEST_MESSAGE_KEY);
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(RELEASE_ERROR);
        logHelper.setException(e);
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
 * $Log: DataCreateStartBT.java,v $
 * Revision 1.3  2017/06/23 11:20:27  chin
 * III-V1-5-1 変更 コーディング完了
 *
 */

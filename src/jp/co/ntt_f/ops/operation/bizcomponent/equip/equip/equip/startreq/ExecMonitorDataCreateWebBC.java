package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.startreq;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.soap.ISoapMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaBO;
import jp.co.ntt_f.ops.common.bizcomponent.data.SchemaManager;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq.MonitorDataCreateBC;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq.MonitorDataCreateCheckBC;
import jp.co.ntt_f.ops.operation.soap.equip.MonitorDataCreateRequestBO;
import jp.co.ntt_f.ops.operation.soap.equip.MonitorDataCreateResponseBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 監視依頼要求呼び出すクラスです 。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 松村 康右
 */
public final class ExecMonitorDataCreateWebBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ExecMonitorDataCreateWebBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視依頼要求機能";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH =
            MessageHandlerUtil.getMessageHandlingHelper(ExecMonitorDataCreateWebBC.class);

    /**
     * <p>[概 要] 監視依頼要求のWebServiceを呼びます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param req 依頼電文
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    public void execMonitorReqStart(DBConnection conn, MonitorDataCreateRequestBO req)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("＿▲" + FUNCTION_NAME + " 開始▲＿");
        }

        // 要求電文
        BusinessComponentContext ctx = new BusinessComponentContext();
        ctx.put(ISoapMessage.REQUEST_MESSAGE_KEY, req);
        ctx.put(IBusinessComponent.DB_CONNECTION_KEY, conn);

        // 応答電文
        MonitorDataCreateResponseBO res = new MonitorDataCreateResponseBO();
        ctx.put(ISoapMessage.RESPONSE_MESSAGE_KEY, res);

        // スキーマ名の取得
        AbstractSchemaBO schemaBo = SchemaManager.getInstance().getSchemaBO(Integer.parseInt(req.getOpcSbtCd()));
        ctx.put(AbstractSchemaBO.PARAM_KEY, schemaBo);

        // 設備管理から要求された[依頼要求] を受け付ける (SORP)
        MonitorDataCreateCheckBC cbc = new MonitorDataCreateCheckBC(ctx);
        cbc.action();

        // 結果
        MonitorDataCreateResponseBO resultRes =
                (MonitorDataCreateResponseBO) ctx.get(ISoapMessage.RESPONSE_MESSAGE_KEY);

        if (MHH.isDebug()) {
            MHH.debug("◇処理結果(監視依頼要求状態検索)◇ステータス = " + res.getReturnCd());
        }

        if (resultRes.getReturnCd().equals(MonitorDataCreateResponseBO.STATUS_0)) {

            // 監視依頼要求応答送信機能
            IBusinessComponent rbc = new MonitorDataCreateBC(ctx);
            rbc.action();

            if (MHH.isDebug()) {
                MHH.debug("◇処理結果(監視依頼要求状態検索)◇ステータス = " + resultRes.getReturnCd());
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("＿▼" + FUNCTION_NAME + " 終了▼＿");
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
 * $Log: ExecMonitorDataCreateWebBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */

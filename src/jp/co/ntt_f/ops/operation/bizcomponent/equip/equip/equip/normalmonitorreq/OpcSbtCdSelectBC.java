package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.normalmonitorreq;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.soap.ISoapMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

import java.sql.SQLException;
import java.util.Collection;

/**
 * <p>[概 要] 東西OPC識別コード取得ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2017/06/19 III-V1-5-1 新規。</p>
 * <p>Copyright(c) 2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 陳 ろ 初版
 */
public final class OpcSbtCdSelectBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH =
            MessageHandlerUtil.getMessageHandlingHelper(GekijinSelectBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "東西OPC識別コード取得機能(通常監視用)";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public OpcSbtCdSelectBC(BusinessComponentContext context) {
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
        EwOpcBO req = (EwOpcBO) context.get(ISoapMessage.REQUEST_MESSAGE_KEY);

        DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

        EwOpcBO rtn = null;
        try {
            DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();

            // 装置を検索(東)
            EwOpcBO sotiBo = new EwOpcBO();
            sotiBo.setOpcSbtCd(dscProxy.getPrimaryOpcSbtCd());
            sotiBo.setSotiId(req.getSotiId());

            SotiSelectDAO sotiDAO = new SotiSelectDAO(null);
            Collection col = sotiDAO.select(conn, sotiBo);

            // データが存在したかどうか
            if (col.size() > 0) {
                if (MHH.isDebug()) {
                    MHH.debug("東スキーマにデータが存在");
                }

                rtn = new EwOpcBO();
                rtn.setOpcSbtCd(dscProxy.getPrimaryOpcSbtCd());
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("東スキーマにデータ無し");
                }

                // 装置を再検索(西)
                EwOpcBO reSotiBo = new EwOpcBO();
                reSotiBo.setOpcSbtCd(dscProxy.getSecondaryOpcSbtCd());
                reSotiBo.setSotiId(req.getSotiId());

                Collection reCol = sotiDAO.select(conn, reSotiBo);
                if (reCol.size() > 0) {
                    if (MHH.isDebug()) {
                        MHH.debug("西スキーマにデータが存在");
                    }

                    rtn = new EwOpcBO();
                    rtn.setOpcSbtCd(dscProxy.getSecondaryOpcSbtCd());
                } else {
                    if (MHH.isDebug()) {
                        MHH.debug("西スキーマにもデータ無し");
                    }
                    rtn = new EwOpcBO();
                    rtn.setSotiNoRecord(true);
                }
            }

            context.put(ISoapMessage.RESPONSE_MESSAGE_KEY, rtn);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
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
 * $Log$
 */

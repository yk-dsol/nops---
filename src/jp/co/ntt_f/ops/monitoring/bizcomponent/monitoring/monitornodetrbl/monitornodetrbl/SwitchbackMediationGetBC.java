package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.monitornodetrbl.monitornodetrbl;

import java.sql.SQLException;
import java.util.ArrayList;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 監視SV切戻/復旧イベントにおける、引継対象となる通信サーバを取得します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 */
final class SwitchbackMediationGetBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SwitchbackMediationGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SwitchbackMediationGetBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "切戻通信サーバ取得処理";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SwitchbackMediationGetBC(BusinessComponentContext context) {
        super(context);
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

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 開始");
        }


        // コンテキストからDB接続を取り出します。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // コンテキストから切戻(復旧)監視サーバの情報を取り出します。
        TrblNodeInfoBO trblNode
            = (TrblNodeInfoBO)context.get(TrblNodeInfoBO.NODE_BO_KEY);
        if (MHH.isDebug()) {
            MHH.debug("切戻(復旧)監視サーバ情報: " + trblNode.toString());
        }


        try {
            // 切戻対象となる通信サーバのIPアドレスを取得します。
            AbstractSelectDAO dao = new SwitchbackMediationGetDAO();
            ArrayList mediationList = (ArrayList)dao.select(conn, trblNode);

            if (MHH.isDebug()) {
                StringBuffer debugMsg = new StringBuffer();
                debugMsg.append("切戻(復旧)通信SV:");
                for (int i = 0; i < mediationList.size(); i++) {
                    debugMsg.append(" [");
                    debugMsg.append(((TrblNodeInfoBO)mediationList.get(i)).getIpAddress());
                    debugMsg.append("]");
                }
                MHH.debug(debugMsg.toString());
            }


            // 取得した通信サーバのリストを、コンテキストにマッピングして返します。
            context.put(TrblNodeInfoBO.NODE_BO_LIST_KEY, mediationList);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }


        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 終了");
        }
    }

}

/*
 * $Log: SwitchbackMediationGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

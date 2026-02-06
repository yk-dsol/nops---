package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.synchroctrl.synchroctrl;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.common.constants.TrblSupportDivConstants;

/**
 * <p>[概 要] 監視サーバ障害対応処理同期制御処理クラスです。</p>
 * <p>[詳 細] 監視サーバ障害対応処理において、同期制御を行います。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 津崎 真一
 */
public final class TrblSupportSynchroCtrlBC extends
        AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TrblSupportSynchroCtrlBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視サーバ障害対応処理同期制御処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(TrblSupportSynchroCtrlBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public TrblSupportSynchroCtrlBC(BusinessComponentContext context) {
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

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 開始");
        }
        
        // コネクションの取得
        DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

        // コンテキストから対象通信サーバのリストを取り出します。
        TrblSupportSynchroCtrlBO trblSupportSynchroCtrlBO 
            = (TrblSupportSynchroCtrlBO) context.get(TrblSupportSynchroCtrlBO.TRBL_SUPPORT_BO_KEY);

        if (MHH.isDebug()) {
            MHH.debug("監視サーバ障害対応処理同期制御処理が受信した電文: " + trblSupportSynchroCtrlBO);
        }
        
        // 障害対応区分によって使用するDAOを変更します。
        if (trblSupportSynchroCtrlBO.getTrblSupportCD() == TrblSupportDivConstants.TRANSFER){
            //引継時
            TrblSupportSynchroCtrlTransferDAO trblSupportSynchroCtrlTransferDAO 
                = new TrblSupportSynchroCtrlTransferDAO(null);
            try {
                trblSupportSynchroCtrlTransferDAO.select(conn, trblSupportSynchroCtrlBO);
            } catch (SQLException e) {
                throw new BusinessComponentException(e.getMessage(), e);
            }
        }else{
            //復旧・切戻時
            TrblSupportSynchroCtrlRestDAO trblSupportSynchroCtrlRestDAO = new TrblSupportSynchroCtrlRestDAO(null);
            try {
                trblSupportSynchroCtrlRestDAO.select(conn, trblSupportSynchroCtrlBO);
            } catch (SQLException e) {
                throw new BusinessComponentException(e.getMessage(), e);
            }
        }
        
        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 終了");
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
 * $Log: TrblSupportSynchroCtrlBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

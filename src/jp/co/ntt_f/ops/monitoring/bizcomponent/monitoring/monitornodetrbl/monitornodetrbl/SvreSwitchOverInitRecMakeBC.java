package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.monitornodetrbl.monitornodetrbl;

import java.sql.SQLException;
import java.util.Collection;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.items.common.OpcSbtCd;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 激甚切替時初期レコード作成処理クラスです。</p>
 * <p>[詳 細] 激甚切替時に、ビル状態管理テーブル、情報転送装置状態管理テーブル、
 *            監視装置状態管理テーブルの初期レコードを作成します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伴 宏瑛
 */
public class SvreSwitchOverInitRecMakeBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SvreSwitchOverInitRecMakeBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "激甚切替切戻処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SvreSwitchOverInitRecMakeBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SvreSwitchOverInitRecMakeBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newContext 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext newContext)
        throws BusinessComponentException, EscapeBusinessComponentException {

        try {

            // コネクションの取得
            DBConnection conn = (DBConnection)newContext.get(DB_CONNECTION_KEY);

            int insCnt;

            // サーバ情報取得ＤＡＯの作成
            FirstMonitoringServerGetDAO firstMonitoringServerGetDAO = new FirstMonitoringServerGetDAO();
            // サーバ管理Ｅを検索する際の東西ＯＰＣ識別ＣＤは、プライマリ側である事に注意
            DataSourceControllerProxy proxy = DataSourceControllerProxy.getInstance();
            OpcSbtCd opcSbtCd = new OpcSbtCd(proxy.getPrimaryOpcSbtCd());

            // 監視サーバ情報の取得
            Collection colSvr = firstMonitoringServerGetDAO.select(conn, opcSbtCd);
            Iterator iterSvr = colSvr.iterator();
            if (!iterSvr.hasNext()) {
                // 監視サーバ情報の取得に失敗しました。
                ErrorLogHelper logHelper = new ErrorLogHelper();
                logHelper.setExecutorName(getFunctionName());
                logHelper.setMessageId("LA00029");
                logHelper.writeLog();
                return;
            }
            String strIPAddress = (String)iterSvr.next();

            // 取得した監視サーバ情報が自サーバの情報でない場合
            if (!AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS).equals(strIPAddress)) {
                if (MHH.isDebug()) {
                    MHH.debug("自監視サーバは激甚切替処理の担当ではありません。担当サーバ:" + strIPAddress);
                }
                return;
            }

            // ビル状態管理の初期レコード作成
            BlposEntryDAO blposEntryDAO = new BlposEntryDAO(null);
            insCnt = blposEntryDAO.insert(conn, null);

            if (MHH.isDebug()) {
                MHH.debug("ビル状態管理の初期レコード作成件数:" + insCnt);
            }

            // 情報転送装置状態管理の初期レコード作成
            XferPosEntryDAO xferPosEntryDAO = new XferPosEntryDAO(null);
            insCnt = xferPosEntryDAO.insert(conn, null);

            if (MHH.isDebug()) {
                MHH.debug("情報転送装置状態管理の初期レコード作成件数:" + insCnt);
            }

            // 監視装置状態管理の初期レコード作成
            SotiPosMngEntryDAO sotiPosMngEntryDAO = new SotiPosMngEntryDAO(null);
            insCnt = sotiPosMngEntryDAO.insert(conn, null);

            if (MHH.isDebug()) {
                MHH.debug("監視装置状態管理の初期レコード作成件数:" + insCnt);
            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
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
 * $Log: SvreSwitchOverInitRecMakeBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

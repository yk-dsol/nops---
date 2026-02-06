package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.mediationnodetrbl.mediationnodetrbl;

import java.sql.SQLException;
import java.util.Collection;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ConctFlgConstants;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.AbstractMonitorMediationBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 激甚切替時初期レコード作成処理クラスです。</p>
 * <p>[詳 細] 激甚切替時に、ＳＮＭＰ装置・通信サーバ管理テーブル、
 *            簡易ＲＥ・通信サーバ管理テーブルの初期レコードを作成します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伴 宏瑛
 */
public class SvreSwitchOverInitRecMakeBC extends AbstractMonitorMediationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SvreSwitchOverInitRecMakeBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "激甚切替時初期レコード作成処理";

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
            FirstMediationServerGetDAO firstMediationServerGetDAO = new FirstMediationServerGetDAO();
            FirstMediationServerGetBO firstMediationServerGetBO = new FirstMediationServerGetBO();
            // サーバ管理Ｅを検索する際の東西ＯＰＣ識別ＣＤは、プライマリ側である事に注意
            DataSourceControllerProxy proxy = DataSourceControllerProxy.getInstance();
            firstMediationServerGetBO.setOpcSbtCd(proxy.getPrimaryOpcSbtCd());

            // Ｍ系通信サーバ情報の取得
            firstMediationServerGetBO.setConctFlg(ConctFlgConstants.MURE_SNMP);
            Collection colMSvr = firstMediationServerGetDAO.select(conn, firstMediationServerGetBO);
            Iterator iterMSvr = colMSvr.iterator();
            if (!iterMSvr.hasNext()) {
                // Ｍ系通信サーバ情報の取得に失敗しました。
                ErrorLogHelper logHelper = new ErrorLogHelper();
                logHelper.setExecutorName(getFunctionName());
                logHelper.setMessageId("LA00027");
                logHelper.writeLog();
                return;
            }
            ServerInfoBO serverInfoBoMSvr = (ServerInfoBO)iterMSvr.next();

            // 取得したＭ系通信サーバ情報が自サーバの情報でない場合
            if (!AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS).equals(serverInfoBoMSvr.getIpAddress())) {
                if (MHH.isDebug()) {
                    MHH.debug("自通信サーバは激甚切替処理の担当ではありません。担当サーバ:" + serverInfoBoMSvr.getIpAddress());
                }
                return;
            }

            // ＳＮＭＰ装置・通信サーバ管理の初期レコード作成
            SnmpMedEntryDAO snmpMedEntryDAO = new SnmpMedEntryDAO(null);
            insCnt = snmpMedEntryDAO.insert(conn, serverInfoBoMSvr);

            if (MHH.isDebug()) {
                MHH.debug("ＳＮＭＰ装置・通信サーバ管理の初期レコード作成件数:" + insCnt);
            }

            // Ｂ系通信サーバ情報の取得
            firstMediationServerGetBO.setConctFlg(ConctFlgConstants.BKUP_RE);
            Collection colBSvr = firstMediationServerGetDAO.select(conn, firstMediationServerGetBO);
            Iterator iterBSvr = colBSvr.iterator();
            if (!iterBSvr.hasNext()) {
                // Ｂ系通信サーバ情報の取得に失敗しました。
                ErrorLogHelper logHelper = new ErrorLogHelper();
                logHelper.setExecutorName(getFunctionName());
                logHelper.setMessageId("LA00028");
                logHelper.writeLog();
                return;
            }
            ServerInfoBO serverInfoBoBSvr = (ServerInfoBO)iterBSvr.next();

            // 簡易ＲＥ・通信サーバ管理の初期レコード作成
            BlineMedEntryDAO blineMedEntryDAO = new BlineMedEntryDAO(null);
            insCnt = blineMedEntryDAO.insert(conn, serverInfoBoBSvr);

            if (MHH.isDebug()) {
                MHH.debug("簡易ＲＥ・通信サーバ管理の初期レコード作成件数:" + insCnt);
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

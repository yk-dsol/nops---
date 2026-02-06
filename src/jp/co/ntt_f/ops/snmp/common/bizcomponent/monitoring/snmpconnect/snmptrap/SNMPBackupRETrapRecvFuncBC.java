
package jp.co.ntt_f.ops.snmp.common.bizcomponent.monitoring.snmpconnect.snmptrap;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.AbstractMonitorMediationBC;
import jp.co.ntt_f.ops.snmp.base.InfoResponseBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
/**
 * <p>[概 要] ＳＮＭＰ・簡易ＲＥＴｒａｐ受信機能クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/07 CWK2-0035 FC2 対応。</p>
 * <p>Copyright(c) 2005, 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 兼子 英明
 * @author 2006/08/07 鈴木 加奈 CWK2-0035 FC2 故障対応
 */
public class SNMPBackupRETrapRecvFuncBC extends AbstractMonitorMediationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SNMPBackupRETrapRecvFuncBC.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＳＮＭＰ・簡易ＲＥＴｒａｐ受信機能";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SNMPBackupRETrapRecvFuncBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public SNMPBackupRETrapRecvFuncBC(BusinessComponentContext context) {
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
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {


        if (MHH.isDebug()) {
            MHH.debug("Start " + this.getClass().getName());
        }

        try {
            // コネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // Ｔｒａｐ情報のBO作成
            InfoResponseBO response
            = (InfoResponseBO)context.get(SNMPTrapMessage.RESPONSE_MESSAGE_KEY);

            // 簡易ＲＥ情報検索
            BackupREEquipInfoSrchBO backupREEquipInfoSrchBO = new BackupREEquipInfoSrchBO();
            backupREEquipInfoSrchBO.setIpAddress(response.getIpAddress());
            BackupREEquipInfoSrchDAO backupREEquipInfoSrchDAO = new BackupREEquipInfoSrchDAO(null);
            List lst = (List)backupREEquipInfoSrchDAO.select(conn, backupREEquipInfoSrchBO);

            if (lst.size() < 1) {
                // 該当データなしの場合
                // ＳＮＭＰ情報検索
                SNMPEquipInfoSrchBO snmpEquipInfoSrchBO = new SNMPEquipInfoSrchBO();
                snmpEquipInfoSrchBO.setIpAddress(response.getIpAddress());
                SNMPEquipInfoSrchDAO snmpEquipInfoSrchDAO = new SNMPEquipInfoSrchDAO(null);
                lst = (List)snmpEquipInfoSrchDAO.select(conn, snmpEquipInfoSrchBO);

                if (lst.size() < 1) {
                    // 該当データなしの場合
                    // ログ出力
                    String[] messageValue = new String[]{response.getIpAddress()};
                    // CWK2-0035 FC2 修正行
                    //writeErrorLog("LA00005", messageValue);
                    writeWarningLog("LA00005", messageValue);
                } else {
                    // 該当データありの場合
                    SNMPEquipInfoSrchBO rowSNMPEquipInfoSrchBO = (SNMPEquipInfoSrchBO)lst.get(0);
                    context.put(SNMPTrapMessage.SNMPEQUIPINFO_MESSAGE_KEY, rowSNMPEquipInfoSrchBO);
                    IBusinessComponent bc = new SNMPEquipConnectReqInfoSendBC(context);
                    bc.action();
                }
            } else {
                // 該当データありの場合
                BackupREEquipInfoSrchBO rowBackupREEquipInfoSrchBO = (BackupREEquipInfoSrchBO)lst.get(0);
                context.put(SNMPTrapMessage.BACKUPREEQUIPINFO_MESSAGE_KEY, rowBackupREEquipInfoSrchBO);
                IBusinessComponent bc = new SNMPEquipTrapInfoSendBC(context);
                bc.action();
            }

        } catch (SQLException e) {
             throw new BusinessComponentException(e.getMessage(), e);
        }


        if (MHH.isDebug()) {
            MHH.debug("End   " + this.getClass().getName());
        }

    }

}

/*
 * $Log: SNMPBackupRETrapRecvFuncBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

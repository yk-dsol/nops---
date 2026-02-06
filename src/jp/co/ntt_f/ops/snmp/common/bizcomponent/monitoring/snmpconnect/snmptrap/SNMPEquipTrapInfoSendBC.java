package jp.co.ntt_f.ops.snmp.common.bizcomponent.monitoring.snmpconnect.snmptrap;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// CWK2-0006 PT3 追加行
import jp.co.ntt_f.ops.common.constants.ConctFlgConstants;
import jp.co.ntt_f.ops.common.constants.OIDSbtConstants;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.AbstractMonitorMediationBC;
import jp.co.ntt_f.ops.mediation.common.constants.FunctionConstants;
import jp.co.ntt_f.ops.snmp.base.InfoResponseBO;
import jp.co.ntt_f.ops.snmp.base.InfoResponseDetailBO;
import jp.co.ntt_f.ops.snmp.bizcomponent.bline.monitoring.msgctrl.backupreinfocollect.BackupREInfoCollectMessage;
import jp.co.ntt_f.ops.snmp.bizcomponent.bline.monitoring.msgctrl.backupreinfocollect.SNMPEquipTrapInfoAcceptProcBC;
import jp.co.ntt_f.ops.snmp.bizcomponent.bline.monitoring.msgctrl.backupreinfocollect.CommonMemoryHolder;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] ＳＮＭＰ装置Ｔｒａｐ情報送信処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/07/31 CWK2-0006 PT3 対応。<br>
 *            2006/08/07 CWK2-0035 FC2 対応。<br>
 *            2017/09/25 CWIII-0127 SIバグ修正。</p>
 * <p>Copyright(c) 2005, 2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 兼子 英明
 * @author 2006/07/31 鈴木 加奈 CWK2-0006 PT3 故障対応
 * @author 2006/08/07 鈴木 加奈 CWK2-0035 FC2 故障対応
 * @author 2017/09/25 陳 ろ CWIII-0127 SIバグ修正
 */
public class SNMPEquipTrapInfoSendBC extends AbstractMonitorMediationBC {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SNMPEquipTrapInfoSendBC.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＳＮＭＰ装置Ｔｒａｐ情報送信処理";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SNMPEquipTrapInfoSendBC.class);

    /**
     * タスク ID を採番するための順序疑似列名です。
     */
    private static final String SEQ_NAME = "A_KANNIRE_TUSIN_ID_SEQ";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public SNMPEquipTrapInfoSendBC(BusinessComponentContext context) {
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
     * <p>[履 歴] 2017/09/25 CWIII-0127 SIバグ修正。</p>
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
            // 簡易ＲＥ情報のBO作成
            BackupREEquipInfoSrchBO rowBackupREEquipInfoSrchBO
            = (BackupREEquipInfoSrchBO)context.get(SNMPTrapMessage.BACKUPREEQUIPINFO_MESSAGE_KEY);
            // サーバ情報のBO作成
            CommServerInfoBO rowCommServerInfoBO
            = (CommServerInfoBO)context.get(SNMPTrapMessage.COMMSERVERINFO_MESSAGE_KEY);
            // 東西ＯＰＣ識別取得
            Integer opcSbtCd = (Integer)context.get(IBusinessComponent.OPC_SBT_CD_KEY);
            // 当該通信サーバＩＰアドレス取得
            String hostIpAddress = (String)context.get(IBusinessComponent.HOST_ADDRESS_KEY);

            // CWK2-0006 PT3 追加開始
            // Ｔｒａｐ情報の妥当性チェック
            // サーバ情報検索で取得した接続装置識別がＭＵＲＥ／ＳＮＭＰの場合
            if (ConctFlgConstants.MURE_SNMP.equals(rowCommServerInfoBO.getConctFlg())) {
                // ログ出力
                String[] messageValue = new String[]{response.getIpAddress()};
                // CWK2-0035 FC2 修正行
                //writeErrorLog("LA00005", messageValue);
                writeWarningLog("LA00005", messageValue);
                return;
            }
            // CWK2-0006 PT3 追加終了

            // 簡易ＲＥ収容情報取得処理
            BackupREColectInfoSrchBO backupREColectInfoSrchBO = new BackupREColectInfoSrchBO();
            backupREColectInfoSrchBO.setKannireId(rowBackupREEquipInfoSrchBO.getKannireId());
            BackupREColectInfoSrchDAO backupREColectInfoSrchDAO = new BackupREColectInfoSrchDAO(null);
            List lst = (List)backupREColectInfoSrchDAO.select(conn, backupREColectInfoSrchBO);

            if (lst.size() < 1) {
                // 該当データなしの場合
                // 簡易ＲＥ・通信サーバ管理登録
                // タスク ID を採番する
                long taskId
                    = OracleSequenceGenerator.nextLongValue(conn, SEQ_NAME);
                BackupRECommServerManageBO backupRECommServerManageBO = new BackupRECommServerManageBO();
                backupRECommServerManageBO.setkannireTusinId(taskId);
                backupRECommServerManageBO.setKannireId(rowBackupREEquipInfoSrchBO.getKannireId());
                backupRECommServerManageBO.setServermId(rowCommServerInfoBO.getServermId());
                backupRECommServerManageBO.setRecUpdateId(FunctionConstants.SNMP_TRAP_ID);

                BackupRECommServerManageEntryDAO backupRECommServerManageEntryDAO =
                    new BackupRECommServerManageEntryDAO(null);
                backupRECommServerManageEntryDAO.insert(conn, backupRECommServerManageBO);
            } else {
                // 該当データありの場合
                BackupREColectInfoSrchBO rowBackupREColectInfoSrchBO = (BackupREColectInfoSrchBO)lst.get(0);
                if (!rowBackupREColectInfoSrchBO.getIpAddress().equals(hostIpAddress)) {
                    // 簡易ＲＥ・通信サーバ管理更新
                    BackupRECommServerManageBO backupRECommServerManageBO = new BackupRECommServerManageBO();
                    backupRECommServerManageBO.setKannireId(rowBackupREEquipInfoSrchBO.getKannireId());
                    backupRECommServerManageBO.setServermId(rowCommServerInfoBO.getServermId());
                    backupRECommServerManageBO.setRecUpdateId(FunctionConstants.SNMP_TRAP_ID);
                    BackupRECommServerManageUpdDAO backupRECommServerManageUpdDAO =
                        new BackupRECommServerManageUpdDAO(null);
                    backupRECommServerManageUpdDAO.update(conn, backupRECommServerManageBO);

                    // 共有メモリより対象装置を削除します。
                    CommonMemoryHolder comMem = CommonMemoryHolder.getInstance(context);
                    // CWIII-0127 SI 修正行
                    //comMem.removeKannireId(backupRECommServerManageBO.getKannireId());
                    comMem.removeKannireId(backupRECommServerManageBO.getKannireId(),
                            opcSbtCd);
                }
                // 簡易ＲＥ処理監視サーバ判定
                // 簡易ＲＥ処理監視サーバ検索
                BackupREProcMonitorServerSrchBO backupREProcMonitorServerSrchBO = new BackupREProcMonitorServerSrchBO();
                backupREProcMonitorServerSrchBO.setKannireId(rowBackupREEquipInfoSrchBO.getKannireId());
                BackupREProcMonitorServerSrchDAO backupREProcMonitorServerSrchDAO =
                    new BackupREProcMonitorServerSrchDAO(null);
                lst = (List)backupREProcMonitorServerSrchDAO.select(conn, backupREProcMonitorServerSrchBO);
                if (lst.size() > 0) {
                    // 簡易ＲＥ処理監視サーバ検索処理より取得数分繰り返す。
                    for (int i = 0; i < lst.size(); i++) {
                        BackupREProcMonitorServerSrchBO item = (BackupREProcMonitorServerSrchBO)lst.get(i);
                        if (item.getSetuzokuId() == rowCommServerInfoBO.getSetuzokuId()) {
                            // ログ出力
                            String[] messageValue = new String[]{hostIpAddress
                            , response.getIpAddress()};
                            writeWarningLog("LA00007", messageValue);
                            break;
                        }
                    }
                }
            }

            // ＳＮＭＰ装置Ｔｒａｐ受信電文編集
            InfoResponseBO res = new InfoResponseBO();
            InfoResponseDetailBO resd = null;

            res.setSotiId(rowBackupREEquipInfoSrchBO.getKannireId());
            res.setOpcSbtCd(opcSbtCd.intValue());
            res.setIpAddress(response.getIpAddress());
            res.setLastGetTime(response.getLastGetTime());
            res.setStackException(response.getStackException());
            // 詳細
            List detail = response.getDetail();
            InfoResponseDetailBO rowdetail = (InfoResponseDetailBO)detail.get(0);
            resd = new InfoResponseDetailBO();
            resd.setOidType(OIDSbtConstants.ALARM);
            resd.setOid(rowdetail.getOid());
            resd.setPduType(rowdetail.getPduType());
            resd.setEnterprize(rowdetail.getEnterprize());
            resd.setGenericTrapType(rowdetail.getGenericTrapType());
            resd.setSpecificTrapType(rowdetail.getSpecificTrapType());
            resd.setTimeStamp(rowdetail.getTimeStamp());
            resd.setSnmpErrorStatus(rowdetail.getSnmpErrorStatus());
            resd.setOidValue(rowdetail.getOidValue());
            res.setDetail(resd);

            if (MHH.isDebug()) {
                MHH.debug("InfoResponseBO res >>> " + res.toString());
            }

            // ＳＮＭＰ装置Ｔｒａｐ情報受付処理
            context.put(BackupREInfoCollectMessage.RESPONSE_MESSAGE_KEY, res);
            IBusinessComponent bc = new SNMPEquipTrapInfoAcceptProcBC(context);
            bc.action();


        } catch (SQLException e) {
             throw new BusinessComponentException(e.getMessage(), e);
        }


        if (MHH.isDebug()) {
            MHH.debug("End   " + this.getClass().getName());
        }

    }

}

/*
 * $Log: SNMPEquipTrapInfoSendBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

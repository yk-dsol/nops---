
package jp.co.ntt_f.ops.snmp.common.bizcomponent.monitoring.snmpconnect.snmptrap;

import java.sql.SQLException;
// CWK2-0006 PT3 追加行
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
// III-V1-5-8 追加行
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// III-V1-5-8 削除行
//import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.AbstractMonitorMediationBC;
import jp.co.ntt_f.ops.snmp.base.InfoResponseBO;
// CWK2-0006 PT3 追加開始
import jp.co.ntt_f.ops.snmp.base.InfoResponseDetailBO;
import jp.co.ntt_f.ops.snmp.common.constants.SNMPErrStatConstants;
// CWK2-0006 PT3 追加終了
// III-V1-5-8 削除開始
//import jp.co.ntt_f.ops.snmp.common.svrestat.SvreStatGetBO;
//import jp.co.ntt_f.ops.snmp.common.svrestat.SvreStatGetDAO;
// III-V1-5-8 削除終了
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] ＳＮＭＰ装置Ｔｒａｐ受信機能クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/07/31 CWK2-0006 PT3 対応。<br>
 *            2006/08/07 CWK2-0035 FC2 対応<br>
 *            2017/06/30 III-V1-5-8 変更。</p>
 * <p>Copyright(c) 2005, 2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 兼子 英明
 * @author 2006/07/31 鈴木 加奈 CWK2-0006 PT3 故障対応
 * @author 2006/08/07 鈴木 加奈 CWK2-0035 FC2 故障対応
 * @author 2017/06/30 陳 ろ III-V1-5-8 変更
 */
public class SNMPEquipTrapRecvFuncBC extends AbstractMonitorMediationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SNMPEquipTrapRecvFuncBC.java,v 1.2 2017/07/04 08:12:48 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＳＮＭＰ装置Ｔｒａｐ受信機能";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SNMPEquipTrapRecvFuncBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public SNMPEquipTrapRecvFuncBC(BusinessComponentContext context) {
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
     * <p>[履 歴] 2017/06/30 III-V1-5-8 変更。</p>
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
            // III-V1-5-8 変更開始
            //DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
            DBConnection eastConn = (DBConnection)context.get(EAST_DB_CONNECTION_KEY);
            DBConnection westConn = (DBConnection)context.get(WEST_DB_CONNECTION_KEY);
            // III-V1-5-8 変更終了

            // Ｔｒａｐ情報のBO作成
            InfoResponseBO response
            = (InfoResponseBO)context.get(SNMPTrapMessage.RESPONSE_MESSAGE_KEY);

            // CWK2-0006 PT3 追加開始
            ArrayList list = response.getDetail();
            InfoResponseDetailBO rowDetail = null;
            for (int i = 0; i < list.size(); i++) {
                rowDetail = (InfoResponseDetailBO)list.get(i);
                // Ｔｒａｐ情報・処理結果がコミュニティ名異常、その他異常の場合
                if (SNMPErrStatConstants.EXCERR.equals(rowDetail.getSnmpErrorStatus())) {
                    // ログ出力
                    String[] messageValue = new String[]{response.getStackException().getMessage(),
                                                          response.getIpAddress(),
                                                          rowDetail.getOid()};
                    writeWarningLog("LA00008", messageValue);
                    return;
                }
            }
            // CWK2-0006 PT3 追加終了

            // III-V1-5-8 削除行
            //// 東西ＯＰＣ識別取得
            //Integer opcSbtCd = (Integer)context.get(IBusinessComponent.OPC_SBT_CD_KEY);

            // 当該通信サーバＩＰアドレス取得
            String hostIpAddress = (String)context.get(IBusinessComponent.HOST_ADDRESS_KEY);

            // III-V1-5-8 削除開始
            //// 激甚状態取得処理
            //SvreStatGetBO svreStatGetBO = new SvreStatGetBO();
            //svreStatGetBO.setOpssbtCd(opcSbtCd.intValue());
            //SvreStatGetDAO svreStatGetDAO = new SvreStatGetDAO(null);
            //List lst = (List)svreStatGetDAO.select(conn, svreStatGetBO);

            //if (lst.size() < 1) {
                //// エラー処理
                //String[] messageValue = new String[]{
                              //"東西ＯＰＣ状態"
                            //, "東西ＯＰＣ識別コード = " + svreStatGetBO.getOpssbtCd()};
                //writeNoDataLog(messageValue);
                //return;
            //}

            //// 激甚状態
            //SvreStatGetBO rowGekijinFlg = (SvreStatGetBO)lst.get(0);
            //if (rowGekijinFlg.getGekijinFlg() != GekijinFlgConstants.USUALLY_OPERATION
                 //&& rowGekijinFlg.getGekijinFlg() != GekijinFlgConstants.SEVERE_OPERATION
                 //&& rowGekijinFlg.getGekijinFlg() != GekijinFlgConstants.CHANGE_RECEIPT
                 //&& rowGekijinFlg.getGekijinFlg() != GekijinFlgConstants.RETURN_DELIVERY) {
                //return;
            //}
            // III-V1-5-8 削除終了

            // III-V1-5-8 追加開始
            DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
            List lst = new ArrayList();
            // III-V1-5-8 追加終了
            // 通信サーバ情報検索
            CommServerInfoBO commServerInfoBO = new CommServerInfoBO();
            commServerInfoBO.setIpAddress(hostIpAddress);
            CommServerInfoDAO commServerInfoDAO = new CommServerInfoDAO(null);
            // III-V1-5-8 変更行
            //lst = (List)commServerInfoDAO.select(conn, commServerInfoBO);
            lst = (List)commServerInfoDAO.select(eastConn, commServerInfoBO);

            if (lst.size() < 1) {
                // エラー処理
                String[] messageValue = new String[]{
                        " 通信サーバ情報検索（サーバ管理ＩＤ，接続先サーバ管理ＩＤ）"
                        , "ＩＰアドレス = " + commServerInfoBO.getIpAddress()};
                writeNoDataLog(messageValue);
                return;
            }
            // コンテキストにセット
            CommServerInfoBO rowCommServerInfoBO = (CommServerInfoBO)lst.get(0);
            context.put(SNMPTrapMessage.COMMSERVERINFO_MESSAGE_KEY, rowCommServerInfoBO);

            // 東スキーマの簡易ＲＥ情報検索
            BackupREEquipInfoSrchBO backupREEquipInfoSrchBO = new BackupREEquipInfoSrchBO();
            backupREEquipInfoSrchBO.setIpAddress(response.getIpAddress());
            BackupREEquipInfoSrchDAO backupREEquipInfoSrchDAO = new BackupREEquipInfoSrchDAO(null);
            // III-V1-5-8 変更行
            //lst = (List)backupREEquipInfoSrchDAO.select(conn, backupREEquipInfoSrchBO);
            lst = (List)backupREEquipInfoSrchDAO.select(eastConn, backupREEquipInfoSrchBO);

            // III-V1-5-8 追加開始
            if (lst.size() < 1) {
                // 東スキーマの簡易ＲＥに該当データなしの場合
                // 西スキーマの簡易ＲＥ情報検索
                backupREEquipInfoSrchBO = new BackupREEquipInfoSrchBO();
                backupREEquipInfoSrchBO.setIpAddress(response.getIpAddress());
                backupREEquipInfoSrchDAO = new BackupREEquipInfoSrchDAO(null);
                lst = (List)backupREEquipInfoSrchDAO.select(westConn, backupREEquipInfoSrchBO);
            // III-V1-5-8 追加終了
                if (lst.size() < 1) {
                    // 東西両方の簡易ＲＥに該当データなしの場合
                    // 東スキーマのＳＮＭＰ情報検索
                    SNMPEquipInfoSrchBO snmpEquipInfoSrchBO = new SNMPEquipInfoSrchBO();
                    snmpEquipInfoSrchBO.setIpAddress(response.getIpAddress());
                    SNMPEquipInfoSrchDAO snmpEquipInfoSrchDAO = new SNMPEquipInfoSrchDAO(null);
                    // III-V1-5-8 変更行
                    //lst = (List)snmpEquipInfoSrchDAO.select(conn, snmpEquipInfoSrchBO);
                    lst = (List)snmpEquipInfoSrchDAO.select(eastConn, snmpEquipInfoSrchBO);

                    // III-V1-5-8 追加開始
                    if (lst.size() < 1) {
                        // 東スキーマのＳＮＭＰ情報に該当データなしの場合
                        // 西スキーマのＳＮＭＰ情報検索
                        snmpEquipInfoSrchBO = new SNMPEquipInfoSrchBO();
                        snmpEquipInfoSrchBO.setIpAddress(response.getIpAddress());
                        snmpEquipInfoSrchDAO = new SNMPEquipInfoSrchDAO(null);
                        lst = (List)snmpEquipInfoSrchDAO.select(westConn, snmpEquipInfoSrchBO);
                    // III-V1-5-8 追加終了
                        if (lst.size() < 1) {
                            // 東西両方の簡易ＲＥ、東西両方のＳＮＭＰ情報に該当データなしの場合
                            // III-V1-5-8 削除行
                            //if (rowGekijinFlg.getGekijinFlg() != GekijinFlgConstants.SEVERE_OPERATION) {
                                //// 通常運用中の場合
                            // ログ出力
                            String[] messageValue = new String[]{response.getIpAddress()};
                            // CWK2-0035 FC2 修正行
                            //writeErrorLog("LA00005", messageValue);
                            writeWarningLog("LA00005", messageValue);
                            // III-V1-5-8 削除開始
                            //} else {
                                //// 激甚運用中の場合
                                //Integer gekijinFlg = new Integer(GekijinFlgConstants.SEVERE_OPERATION);
                                //context.put(IBusinessComponent.GEKIJIN_FLG_KEY, gekijinFlg);
                            //}
                            // III-V1-5-8 削除終了
                        } else {
                            // 西スキーマのSNMP情報に該当データありの場合
                            SNMPEquipInfoSrchBO rowSNMPEquipInfoSrchBO = (SNMPEquipInfoSrchBO)lst.get(0);
                            context.put(SNMPTrapMessage.SNMPEQUIPINFO_MESSAGE_KEY, rowSNMPEquipInfoSrchBO);
                            // III-V1-5-8 追加開始
                            context.put(IBusinessComponent.OPC_SBT_CD_KEY, new Integer(dscProxy.getSecondaryOpcSbtCd()));
                            context.put(IBusinessComponent.DB_CONNECTION_KEY, westConn);
                            // III-V1-5-8 追加終了
                            IBusinessComponent bc = new SNMPEquipConnectReqInfoSendBC(context);
                            bc.action();
                        }
                    // III-V1-5-8 追加開始
                    } else {
                        // 東スキーマのSNMP情報に該当データありの場合
                        SNMPEquipInfoSrchBO rowSNMPEquipInfoSrchBO = (SNMPEquipInfoSrchBO)lst.get(0);
                        context.put(SNMPTrapMessage.SNMPEQUIPINFO_MESSAGE_KEY, rowSNMPEquipInfoSrchBO);
                        context.put(IBusinessComponent.OPC_SBT_CD_KEY, new Integer(dscProxy.getPrimaryOpcSbtCd()));
                        context.put(IBusinessComponent.DB_CONNECTION_KEY, eastConn);
                        IBusinessComponent bc = new SNMPEquipConnectReqInfoSendBC(context);
                        bc.action();
                    }
                    // III-V1-5-8 追加終了
                } else {
                    // 西スキーマの簡易REに該当データありの場合
                    BackupREEquipInfoSrchBO rowBackupREEquipInfoSrchBO = (BackupREEquipInfoSrchBO)lst.get(0);
                    context.put(SNMPTrapMessage.BACKUPREEQUIPINFO_MESSAGE_KEY, rowBackupREEquipInfoSrchBO);
                    // III-V1-5-8 追加開始
                    context.put(IBusinessComponent.OPC_SBT_CD_KEY, new Integer(dscProxy.getSecondaryOpcSbtCd()));
                    context.put(IBusinessComponent.DB_CONNECTION_KEY, westConn);
                    // III-V1-5-8 追加終了
                    IBusinessComponent bc = new SNMPEquipTrapInfoSendBC(context);
                    bc.action();
                }
            // III-V1-5-8 追加開始
            } else {
                // 東スキーマの簡易ＲＥに該当データありの場合
                BackupREEquipInfoSrchBO rowBackupREEquipInfoSrchBO = (BackupREEquipInfoSrchBO)lst.get(0);
                context.put(SNMPTrapMessage.BACKUPREEQUIPINFO_MESSAGE_KEY, rowBackupREEquipInfoSrchBO);
                context.put(IBusinessComponent.OPC_SBT_CD_KEY, new Integer(dscProxy.getPrimaryOpcSbtCd()));
                context.put(IBusinessComponent.DB_CONNECTION_KEY, eastConn);
                IBusinessComponent bc = new SNMPEquipTrapInfoSendBC(context);
                bc.action();
            }
            // III-V1-5-8 追加終了

        } catch (SQLException e) {
             throw new BusinessComponentException(e.getMessage(), e);
        }


        if (MHH.isDebug()) {
            MHH.debug("End   " + this.getClass().getName());
        }

    }

}

/*
 * $Log: SNMPEquipTrapRecvFuncBC.java,v $
 * Revision 1.2  2017/07/04 08:12:48  chin
 * III-V1-5-8 変更 コーディング完了
 *
 */

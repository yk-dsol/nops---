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
import jp.co.ntt_f.ops.common.constants.MIBSbtConstants;
import jp.co.ntt_f.ops.common.constants.OIDSbtConstants;
import jp.co.ntt_f.ops.common.constants.PduTypeConstants;
// III-V1-5-8 追加行
import jp.co.ntt_f.ops.mediation.bizcomponent.base.msgrcpt.SnmpMessageReceiptBT;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.AbstractMonitorMediationBC;
import jp.co.ntt_f.ops.mediation.common.constants.FunctionConstants;
import jp.co.ntt_f.ops.snmp.base.InfoRequestBO;
import jp.co.ntt_f.ops.snmp.base.InfoRequestDetailBO;
import jp.co.ntt_f.ops.snmp.base.InfoResponseBO;
import jp.co.ntt_f.ops.snmp.base.InfoResponseDetailBO;
// III-V1-5-8 削除開始
//import jp.co.ntt_f.ops.snmp.base.SnmpException;
//import jp.co.ntt_f.ops.snmp.base.SnmpManager;
//import jp.co.ntt_f.ops.snmp.base.SnmpManagerProxy;
// III-V1-5-8 削除終了
import jp.co.ntt_f.ops.snmp.bizcomponent.mline.monitoring.msgctrl.snmpinfocollect.CommonMemoryHolder;
// III-V1-5-8 削除行
//import jp.co.ntt_f.ops.snmp.bizcomponent.mline.monitoring.msgctrl.snmpinfocollect.SNMPDisposer;
// III-V1-5-8 追加行
import jp.co.ntt_f.ops.snmp.bizcomponent.mline.monitoring.msgctrl.snmpinfocollect.SNMPInfoCollectMessage;
import jp.co.ntt_f.ops.snmp.common.constants.SNMPErrStatConstants;
import jp.co.ntt_f.ops.snmp.common.constants.SNMPSendInfoConstants;
import jp.co.ntt_f.ops.snmp.common.objectinfo.ObjectInfoGetBO;
import jp.co.ntt_f.ops.snmp.common.objectinfo.ObjectInfoGetDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] ＳＮＭＰ装置接続要求情報送信処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/07/31 CWK2-0006 PT3 対応。<br>
 *            2006/08/07 CWK2-0035 FC2 対応。<br>
 *            2017/06/30 III-V1-5-8 変更。<br>
 *            2017/09/25 CWIII-0127 SIバグ修正。</p>
 * <p>Copyright(c) 2005, 2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 兼子 英明
 * @author 2006/07/31 鈴木 加奈 CWK2-0006 PT3 故障対応
 * @author 2006/08/07 鈴木 加奈 CWK2-0035 FC2 故障対応
 * @author 2017/06/30 陳 ろ III-V1-5-8 変更
 * @author 2017/09/25 陳 ろ CWIII-0127 SIバグ修正
 */
public class SNMPEquipConnectReqInfoSendBC extends AbstractMonitorMediationBC {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SNMPEquipConnectReqInfoSendBC.java,v 1.3 2017/07/10 07:34:12 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＳＮＭＰ装置接続要求情報送信処理";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SNMPEquipConnectReqInfoSendBC.class);

    /**
     * タスク ID を採番するための順序疑似列名です。
     */
    private static final String SEQ_NAME = "A_SNMP_MED_ID_SEQ";

    // III-V1-5-8 追加行
    /**
     * 電文IDです。
     */
    private static final String MESSAGE_ID = "NA0001";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public SNMPEquipConnectReqInfoSendBC(BusinessComponentContext context) {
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
     * <p>[履 歴] 2017/06/30 III-V1-5-8 変更。<br>
     *            2017/09/25 CWIII-0127 SIバグ修正。</p>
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
            // ＳＮＭＰ情報のBO作成
            SNMPEquipInfoSrchBO rowSNMPEquipInfoSrchBO
            = (SNMPEquipInfoSrchBO)context.get(SNMPTrapMessage.SNMPEQUIPINFO_MESSAGE_KEY);
            // サーバ情報のBO作成
            CommServerInfoBO rowCommServerInfoBO
            = (CommServerInfoBO)context.get(SNMPTrapMessage.COMMSERVERINFO_MESSAGE_KEY);
            // 東西ＯＰＣ識別取得
            Integer opcSbtCd = (Integer)context.get(IBusinessComponent.OPC_SBT_CD_KEY);
            // 当該通信サーバＩＰアドレス取得
            String hostIpAddress = (String)context.get(IBusinessComponent.HOST_ADDRESS_KEY);

            // CWK2-0006 PT3 追加開始
            // Ｔｒａｐ情報の妥当性チェック
            // サーバ情報検索で取得した接続装置識別が簡易ＲＥの場合
            if (ConctFlgConstants.BKUP_RE.equals(rowCommServerInfoBO.getConctFlg())) {
                // ログ出力
                String[] messageValue = new String[]{response.getIpAddress()};
                // CWK2-0035 FC2 修正行
                //writeErrorLog("LA00005", messageValue);
                writeWarningLog("LA00005", messageValue);
                return;
            }
            // CWK2-0006 PT3 追加終了

            // ＳＮＭＰ収容情報取得処理
            SNMPColectInfoSrchBO snmpColectInfoSrchBO = new SNMPColectInfoSrchBO();
            snmpColectInfoSrchBO.setSotiId(rowSNMPEquipInfoSrchBO.getSotiId());
            SNMPColectInfoSrchDAO snmpColectInfoSrchDAO = new SNMPColectInfoSrchDAO(null);
            List lst = (List)snmpColectInfoSrchDAO.select(conn, snmpColectInfoSrchBO);

            if (lst.size() < 1) {
                // 該当データなしの場合
                // ＳＮＭＰ装置・通信サーバ管理登録
                // タスク ID を採番する
                long taskId
                    = OracleSequenceGenerator.nextLongValue(conn, SEQ_NAME);
                SNMPEquipCommServerManageBO snmpEquipCommServerManageBO = new SNMPEquipCommServerManageBO();
                snmpEquipCommServerManageBO.setSnmpMedId(taskId);
                snmpEquipCommServerManageBO.setSotiId(rowSNMPEquipInfoSrchBO.getSotiId());
                snmpEquipCommServerManageBO.setServermId(rowCommServerInfoBO.getServermId());
                snmpEquipCommServerManageBO.setRecUpdateId(FunctionConstants.SNMP_TRAP_ID);
                SNMPEquipCommServerManageEntryDAO snmpEquipCommServerManageEntryDAO =
                    new SNMPEquipCommServerManageEntryDAO(null);
                snmpEquipCommServerManageEntryDAO.insert(conn, snmpEquipCommServerManageBO);
            } else {
                // 該当データありの場合
                SNMPColectInfoSrchBO rowSNMPColectInfoSrchBO = (SNMPColectInfoSrchBO)lst.get(0);
                if (rowSNMPColectInfoSrchBO.getServermId() != rowCommServerInfoBO.getServermId()) {
                    // ＳＮＭＰ装置・通信サーバ管理更新
                    SNMPEquipCommServerManageBO snmpEquipCommServerManageBO = new SNMPEquipCommServerManageBO();
                    snmpEquipCommServerManageBO.setSotiId(rowSNMPEquipInfoSrchBO.getSotiId());
                    snmpEquipCommServerManageBO.setServermId(rowCommServerInfoBO.getServermId());
                    snmpEquipCommServerManageBO.setRecUpdateId(FunctionConstants.SNMP_TRAP_ID);
                    SNMPEquipCommServerManageUpdDAO snmpEquipCommServerManageUpdDAO =
                        new SNMPEquipCommServerManageUpdDAO(null);
                    snmpEquipCommServerManageUpdDAO.update(conn, snmpEquipCommServerManageBO);

                    // 共有メモリより対象装置を削除します。
                    CommonMemoryHolder comMem = CommonMemoryHolder.getInstance(context);
                    // CWIII-0127 SI 修正行
                    //comMem.removeSotiId(snmpEquipCommServerManageBO.getSotiId());
                    comMem.removeSotiId(snmpEquipCommServerManageBO.getSotiId(),
                            opcSbtCd);
                }
                // ＳＮＭＰ管理対象装置処理監視サーバ判定
                // ＳＮＭＰ管理対象装置処理監視サーバ検索
                SNMPManageTargetEquipProcMonitorServerSrchBO snmpManageTargetEquipProcMonitorServerSrchBO
                    = new SNMPManageTargetEquipProcMonitorServerSrchBO();
                snmpManageTargetEquipProcMonitorServerSrchBO.setBillId(rowSNMPEquipInfoSrchBO.getBillId());
                SNMPManageTargetEquipProcMonitorServerSrchDAO snmpManageTargetEquipProcMonitorServerSrchDAO =
                    new SNMPManageTargetEquipProcMonitorServerSrchDAO(null);
                lst = (List)snmpManageTargetEquipProcMonitorServerSrchDAO
                            .select(conn, snmpManageTargetEquipProcMonitorServerSrchBO);
                if (lst.size() > 0) {
                    // 簡易ＲＥ処理監視サーバ検索処理より取得数分繰り返す。
                    for (int i = 0; i < lst.size(); i++) {
                        SNMPManageTargetEquipProcMonitorServerSrchBO item
                            = (SNMPManageTargetEquipProcMonitorServerSrchBO)lst.get(i);
                        if (item.getSetuzokuId() != rowCommServerInfoBO.getSetuzokuId()) {
                            // ログ出力
                            String[] messageValue = new String[]{hostIpAddress
                                    , response.getIpAddress()};
                            writeWarningLog("LA00006", messageValue);
                            break;
                        }
                    }
                }
            }

            // ＳＮＭＰ装置Ｔｒａｐ受信電文編集
            InfoRequestBO rq = new InfoRequestBO();

            List detail = response.getDetail();
            InfoResponseDetailBO rowdetail = (InfoResponseDetailBO)detail.get(0);
            if (rowdetail.getSnmpErrorStatus() != null) {
                // 処理結果がnull以外の場合
                // エラーログ編集
                String messageValue = null;
                if (rowdetail.getSnmpErrorStatus().equals(SNMPErrStatConstants.PDUSIZE)) {
                    messageValue = "PDUサイズが制限を越えた";
                } else if (rowdetail.getSnmpErrorStatus().equals(SNMPErrStatConstants.OBJ)) {
                    messageValue = "要求されたオブジェクトが存在しない";
                } else if (rowdetail.getSnmpErrorStatus().equals(SNMPErrStatConstants.NOCONST)) {
                    messageValue = "未定義";
                } else if (rowdetail.getSnmpErrorStatus().equals(SNMPErrStatConstants.NOCONSTERR)) {
                    messageValue = "定義されていないエラー";
                } else if (rowdetail.getSnmpErrorStatus().equals(SNMPErrStatConstants.VERERR)) {
                    messageValue = "バージョン異常";
                } else if (rowdetail.getSnmpErrorStatus().equals(SNMPErrStatConstants.EXCERR)) {
                    messageValue = response.getStackException().getMessage();
                }
                writeWarningLog("LA00008", new String[]{messageValue, response.getIpAddress(), rowdetail.getOid()});
                return;
            }

            rq.setSotiId(rowSNMPEquipInfoSrchBO.getSotiId());
            rq.setOpcSbtCd(opcSbtCd.intValue());
            rq.setIpAddress(response.getIpAddress());
            rq.setCommunity(SNMPSendInfoConstants.COMMUNITY);
            // III-V1-5-8 追加行
            rq.setMessageId(MESSAGE_ID);

            // 警報情報のオブジェクト情報取得処理
            ObjectInfoGetBO objectInfoGetBO = new ObjectInfoGetBO();
            objectInfoGetBO.setSotiId(rowSNMPEquipInfoSrchBO.getSotiId());
            ObjectInfoGetDAO objectInfoGetDAO = new ObjectInfoGetDAO(null);
            List lstOID = (List)objectInfoGetDAO.select(conn, objectInfoGetBO);

            if (lstOID.size() < 1) {
                // エラー処理
                String[] messageValue = new String[]{
                              "警報情報のオブジェクト情報取得 （地気、計測、ＳＮＭＰ装置運転状態）"
                            , "監視装置ＩＤ = " + objectInfoGetBO.getSotiId()};
                writeNoDataLog(messageValue);
                return;
            }

            for (int j = 0; j < lstOID.size(); j++) {
                ObjectInfoGetBO itemOID = (ObjectInfoGetBO)lstOID.get(j);

                // 詳細
                InfoRequestDetailBO rqd = new InfoRequestDetailBO();

                // ＳＮＭＰ装置接続要求詳細情報 の設定
                rqd.setSnmpId(itemOID.getOid());
                rqd.setOid(itemOID.getOid());
                rqd.setOidType(itemOID.getOidType());
                if (itemOID.getMibType() == MIBSbtConstants.GETREQUEST) {
                    rqd.setPduType(PduTypeConstants.GETREQUEST);
                } else {
                    rqd.setPduType(PduTypeConstants.GETNEXTREQUEST);
                }
                rq.setDetail(rqd);
            }

            // Ｔｒａｐ情報
            InfoResponseBO res = new InfoResponseBO();
            InfoResponseDetailBO resd = null;

            res.setSotiId(rowSNMPEquipInfoSrchBO.getSotiId());
            res.setOpcSbtCd(opcSbtCd.intValue());
            res.setIpAddress(response.getIpAddress());
            res.setLastGetTime(response.getLastGetTime());
            res.setStackException(response.getStackException());
            // 詳細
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

            rq.setTrapResponse(res);

            if (MHH.isDebug()) {
                MHH.debug("InfoRequestBO rq >>> " + rq.toString());
            }

            // III-V1-5-8 変更開始
            //// ＳＮＭＰ装置接続要求電文を送信
            //SnmpManagerProxy mnProxy = SnmpManagerProxy.getInstace();
            //SnmpManager manager = new SnmpManager(new SNMPDisposer(), rq);
            //mnProxy.setWork(manager);
            // ＳＮＭＰ装置接続要求電文を受信電文管理機能へ送信
            context.put(SNMPInfoCollectMessage.REQUEST_MESSAGE_KEY, rq);
            IBusinessComponent bc = new SnmpMessageReceiptBT(context);
            bc.action();
            // III-V1-5-8 変更終了

        } catch (SQLException e) {
             throw new BusinessComponentException(e.getMessage(), e);
        // III-V1-5-8 削除開始
        //} catch (SnmpException e) {
            //throw new BusinessComponentException(e.getMessage(), e);
        // III-V1-5-8 削除終了
        }


        if (MHH.isDebug()) {
            MHH.debug("End   " + this.getClass().getName());
        }
    }

}

/*
 * $Log: SNMPEquipConnectReqInfoSendBC.java,v $
 * Revision 1.3  2017/07/10 07:34:12  chin
 * III-V1-5-8 変更 CDレビュー反映（SNMPの電文処理を新規クラスで処理するより、呼び出しクラスを変更）
 *
 */

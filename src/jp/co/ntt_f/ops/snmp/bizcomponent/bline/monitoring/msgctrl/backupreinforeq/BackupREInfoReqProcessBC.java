package jp.co.ntt_f.ops.snmp.bizcomponent.bline.monitoring.msgctrl.backupreinforeq;

import java.sql.SQLException;
import java.util.List;
import java.util.Set;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
//CWK2-0006 PT3 削除行
//import jp.co.ntt_f.ops.base.message.timer.ITimeoutMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// CWIII-0127 SI 削除行
//import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.OIDSbtConstants;
import jp.co.ntt_f.ops.common.constants.PduTypeConstants;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.AbstractMonitorMediationBC;
import jp.co.ntt_f.ops.snmp.base.InfoRequestBO;
import jp.co.ntt_f.ops.snmp.base.InfoRequestDetailBO;
import jp.co.ntt_f.ops.snmp.base.SnmpException;
import jp.co.ntt_f.ops.snmp.base.SnmpManager;
import jp.co.ntt_f.ops.snmp.base.SnmpManagerProxy;
import jp.co.ntt_f.ops.snmp.bizcomponent.bline.monitoring.msgctrl.backupreinfocollect.BackupREDisposer;
import jp.co.ntt_f.ops.snmp.bizcomponent.bline.monitoring.msgctrl.backupreinfocollect.CommonMemoryHolder;
// CWK2-0005 SP 追加行
import jp.co.ntt_f.ops.snmp.bizcomponent.bline.monitoring.msgctrl.backupreinfocollect.CommonMemorySotiInfo;
import jp.co.ntt_f.ops.snmp.common.backupreobjectinfo.BackupREObjectInfoGetBO;
import jp.co.ntt_f.ops.snmp.common.backupreobjectinfo.BackupREObjectInfoGetDAO;
import jp.co.ntt_f.ops.snmp.common.constants.SNMPSendInfoConstants;
// CWIII-0127 SI 削除開始
//import jp.co.ntt_f.ops.snmp.common.svrestat.SvreStatGetBO;
//import jp.co.ntt_f.ops.snmp.common.svrestat.SvreStatGetDAO;
// CWIII-0127 SI 削除終了
import jp.co.nttcom.parts.io.MessageHandlingHelper;
/**
 * <p>[概 要] 簡易ＲＥ情報要求機能処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2005/11/04 CWK2-0064 対応。<br>
 *            2005/11/04 CWK2-0066 対応。<br>
 *            2006/04/11 CWK2-0005 SP 対応。<br>
 *            2006/08/04 CWK2-0006 PT3 対応。<br>
 *            2017/09/25 CWIII-0127 SIバグ修正。</p>
 * <p>Copyright(c) 2005, 2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 兼子 英明
 * @author 2006/04/11 伴 宏瑛 CWK2-0005 SP バグ修正
 * @author 2006/08/04 鈴木 加奈 CWK2-0006 PT3 バグ修正
 * @author 2017/09/25 陳 ろ CWIII-0127 SIバグ修正
 */
public final class BackupREInfoReqProcessBC extends AbstractMonitorMediationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BackupREInfoReqProcessBC.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "簡易ＲＥ情報要求機能処理";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(BackupREInfoReqProcessBC.class);


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public BackupREInfoReqProcessBC(BusinessComponentContext context) {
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
        throws BusinessComponentException, EscapeBusinessComponentException
    {


        if (MHH.isDebug()) {
            MHH.debug("Start " + this.getClass().getName());
        }

        try {
            // コネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // BOの作成
            // CWK2-0006 PT3 削除行
//            BackupREInfoReqTimeoutBO message
//            = (BackupREInfoReqTimeoutBO)context.get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);

            // 東西ＯＰＣ識別取得
            // CWK2-0006 PT3 修正行
            //int opcSbtCd = message.getOpcSbtCd();
            int opcSbtCd = ((Integer)context.get(OPC_SBT_CD_KEY)).intValue();

            // 当該通信サーバＩＰアドレス取得
            String hostIpAddress = (String)context.get(IBusinessComponent.HOST_ADDRESS_KEY);

            // CWIII-0127 SI 削除開始
            //// 激甚状態取得処理
            //SvreStatGetBO svreStatGetBO = new SvreStatGetBO();
            //svreStatGetBO.setOpssbtCd(opcSbtCd);
            //SvreStatGetDAO svreStatGetDAO = new SvreStatGetDAO(null);
            //List lst = (List)svreStatGetDAO.select(conn, svreStatGetBO);

            //if (lst.size() < 1) {
                //// エラー処理
                //String[] messageValue = new String[]{
                              //"東西ＯＰＣ状態"
                            //, "東西ＯＰＣ識別コード = " + svreStatGetBO.getOpssbtCd()};
               // writeNoDataLog(messageValue);
                //return;
            //}

            //// 激甚状態
            //SvreStatGetBO rowGekijinFlg = (SvreStatGetBO)lst.get(0);
            //context.put(GEKIJIN_FLG_KEY, new Integer(rowGekijinFlg.getGekijinFlg()));
            //if (rowGekijinFlg.getGekijinFlg() != GekijinFlgConstants.USUALLY_OPERATION
                 //&& rowGekijinFlg.getGekijinFlg() != GekijinFlgConstants.SEVERE_OPERATION
                 //&& rowGekijinFlg.getGekijinFlg() != GekijinFlgConstants.CHANGE_RECEIPT
                 //&& rowGekijinFlg.getGekijinFlg() != GekijinFlgConstants.RETURN_DELIVERY) {
                //return;
            //}
            // CWIII-0127 SI 削除終了

            // 簡易ＲＥ対象装置検索処理
            BackupRETargetEquipSrchBO backupRETargetEquipSrchBO = new BackupRETargetEquipSrchBO();
            backupRETargetEquipSrchBO.setIpAddress(hostIpAddress);
            BackupRETargetEquipSrchDAO backupRETargetEquipSrchDAO = new BackupRETargetEquipSrchDAO(null);
            // CWIII-0127 SI 修正行
            //lst = (List)backupRETargetEquipSrchDAO.select(conn, backupRETargetEquipSrchBO);
            List lst = (List)backupRETargetEquipSrchDAO.select(conn, backupRETargetEquipSrchBO);

            if (lst.size() < 1) {
                // 無しの場合は終了
                return;
            }

            // 簡易ＲＥオブジェクト情報取得処理
            BackupREObjectInfoGetBO backupREObjectInfoGetBO = new BackupREObjectInfoGetBO();
            BackupREObjectInfoGetDAO backupREObjectInfoGetDAO = new BackupREObjectInfoGetDAO(null);
            List lstOID = (List)backupREObjectInfoGetDAO.select(conn, backupREObjectInfoGetBO);
            if (lstOID.size() < 1) {
                // エラー処理
                String[] messageValue = new String[]{
                              "オブジェクト情報検索 （ＯＩＤ）", "全レコード"};
                writeNoDataLog(messageValue);
                return;
            }

            CommonMemoryHolder comMem = CommonMemoryHolder.getInstance(context);
            // CWIII-0127 SI 修正行
            //Set kannireIdSet = comMem.getKannireIdSet();
            Set kannireIdSet = comMem.getKannireIdSet(new Integer(opcSbtCd));

            // 簡易ＲＥ対象装置検索処理より受信した監視装置数分繰り返す。
            for (int i = 0; i < lst.size(); i++) {
                // CWK2-0005 SP 削除開始
                ////Requestオブジェクト作成
                //InfoRequestBO rq = new InfoRequestBO();
                // CWK2-0005 SP 削除終了

                BackupRETargetEquipSrchBO item = (BackupRETargetEquipSrchBO)lst.get(i);

                // HashSetから対象の簡易REIDを削除します。
                kannireIdSet.remove(item.getKannireId());

                // CWK2-0005 SP 追加開始
                // 要求中フラグを確認し、trueなら当装置の処理をスキップ
                // CWIII-0127 SI 修正行
                //CommonMemorySotiInfo sotiinfo = comMem.get(item.getKannireId());
                CommonMemorySotiInfo sotiinfo =
                        comMem.get(item.getKannireId(), new Integer(opcSbtCd));
                if (MHH.isDebug()) {
                    MHH.debug("SIRU要求時共有:" + sotiinfo);
                }
                if (sotiinfo == null) {
                    sotiinfo = new CommonMemorySotiInfo();
                    // CWIII-0127 SI 修正行
                    //comMem.put(item.getKannireId(), sotiinfo);
                    comMem.put(item.getKannireId(), new Integer(opcSbtCd), sotiinfo);
                } else if (sotiinfo.getReqFlg()) {
                    if (MHH.isDebug()) {
                        MHH.debug("既に要求中のため、Getをスキップしました。KannireId=" + item.getKannireId());
                    }
                    continue;
                }

                // 要求中フラグをtrueに設定
                sotiinfo.setReqFlg(true);

                //Requestオブジェクト作成
                InfoRequestBO rq = new InfoRequestBO();
                // CWK2-0005 SP 追加終了

                // 簡易ＲＥ接続要求情報 の設定
                rq.setSotiId(item.getKannireId());
                rq.setOpcSbtCd(((Integer)context.get(OPC_SBT_CD_KEY)).intValue());
                rq.setIpAddress(item.getIpAddress());
                rq.setCommunity(SNMPSendInfoConstants.SIRU_COMMUNITY);

                for (int j = 0; j < lstOID.size(); j++) {
                    BackupREObjectInfoGetBO itemOID = (BackupREObjectInfoGetBO)lstOID.get(j);

                    // 詳細
                    InfoRequestDetailBO rqd = new InfoRequestDetailBO();

                    // 簡易ＲＥ接続要求詳細情報 の設定
                    rqd.setOid(itemOID.getOid());
                    rqd.setOidType(OIDSbtConstants.ALARM);
                    rqd.setPduType(PduTypeConstants.GETREQUEST);
                    rq.setDetail(rqd);
                }

                if (MHH.isDebug()) {
                    MHH.debug("InfoRequestBO rq >>> " + rq.toString());
                }

                // 簡易ＲＥ接続要求電文を送信
                SnmpManagerProxy mnProxy = SnmpManagerProxy.getInstace();
                SnmpManager manager = new SnmpManager(new BackupREDisposer(), rq);
                mnProxy.setWork(manager);

            }

            // CWIII-0127 SI 修正開始
            // 激甚状態が通常運用中の場合
            //if (rowGekijinFlg.getGekijinFlg() != GekijinFlgConstants.SEVERE_OPERATION) {
                //// DBに存在しない簡易REIDを共有メモリより削除します。
                //comMem.removeKannireId(kannireIdSet);
            //}
            // DBに存在しない簡易REIDを共有メモリより削除します。
            comMem.removeKannireId(kannireIdSet, new Integer(opcSbtCd));
            // CWIII-0127 SI 修正終了

        } catch (SQLException e) {
             throw new BusinessComponentException(e.getMessage(), e);
        } catch (SnmpException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug("End   " + this.getClass().getName());
        }

    }

}

/*
 * $Log: BackupREInfoReqProcessBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

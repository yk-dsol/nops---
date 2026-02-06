package jp.co.ntt_f.ops.snmp.bizcomponent.mline.monitoring.msgctrl.snmpinforeq;

import java.sql.SQLException;
// III-V1-5-8 追加行
import java.util.ArrayList;
// CWK2-0038 PT2 追加開始
import java.util.HashMap;
import java.util.Iterator;
// CWK2-0038 PT2 追加終了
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
// III-V1-5-8 削除行
//import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.MIBSbtConstants;
import jp.co.ntt_f.ops.common.constants.PduTypeConstants;
// CWK2-0038 PT2 追加行
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
// III-V1-5-8 追加行
import jp.co.ntt_f.ops.mediation.bizcomponent.base.msgrcpt.SnmpMessageReceiptBT;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.AbstractMonitorMediationBC;
import jp.co.ntt_f.ops.snmp.base.InfoRequestBO;
import jp.co.ntt_f.ops.snmp.base.InfoRequestDetailBO;
// III-V1-5-8 削除開始
//import jp.co.ntt_f.ops.snmp.base.SnmpException;
//import jp.co.ntt_f.ops.snmp.base.SnmpManager;
//import jp.co.ntt_f.ops.snmp.base.SnmpManagerProxy;
// III-V1-5-8 削除終了
import jp.co.ntt_f.ops.snmp.bizcomponent.mline.monitoring.msgctrl.snmpinfocollect.CommonMemoryHolder;
// CWK2-0005 SP 追加行
import jp.co.ntt_f.ops.snmp.bizcomponent.mline.monitoring.msgctrl.snmpinfocollect.CommonMemorySotiInfo;
// III-V1-5-8 削除行
//import jp.co.ntt_f.ops.snmp.bizcomponent.mline.monitoring.msgctrl.snmpinfocollect.SNMPDisposer;
// III-V1-5-8 追加行
import jp.co.ntt_f.ops.snmp.bizcomponent.mline.monitoring.msgctrl.snmpinfocollect.SNMPInfoCollectMessage;
import jp.co.ntt_f.ops.snmp.common.constants.SNMPSendInfoConstants;
import jp.co.ntt_f.ops.snmp.common.objectinfo.ObjectInfoGetBO;
import jp.co.ntt_f.ops.snmp.common.objectinfo.ObjectInfoGetDAO;
// III-V1-5-8 削除開始
//import jp.co.ntt_f.ops.snmp.common.svrestat.SvreStatGetBO;
//import jp.co.ntt_f.ops.snmp.common.svrestat.SvreStatGetDAO;
// III-V1-5-8 削除終了
import jp.co.nttcom.parts.io.MessageHandlingHelper;
/**
 * <p>[概 要] ＳＮＭＰ情報要求機能処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2005/11/04 CWK2-0064 対応。<br>
 *            2005/11/04 CWK2-0066 対応。<br>
 *            2006/04/11 CWK2-0005 SP 対応。<br>
 *            2006/07/19 CWK2-0038 PT2 対応。<br>
 *            2006/08/04 CWK2-0006 PT3 対応。<br>
 *            2017/06/30 III-V1-5-8 変更。<br>
 *            2017/09/25 CWIII-0127 SIバグ修正。<br>
 *            2017/09/25 CWIII-0113 SIバグ修正。<br>
 *            2018/10/31 CWIII-1078 バグ修正。</p>
 * <p>Copyright(c) 2005, 2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 兼子 英明
 * @author 2006/04/11 伴 宏瑛 CWK2-0005 SP バグ修正
 * @author 2006/07/19 津崎 真一 CWK2-0038 PT2 バグ修正
 * @author 2006/08/04 鈴木 加奈 CWK2-0006 PT3 バグ修正
 * @author 2017/06/30 陳 ろ III-V1-5-8 変更
 * @author 2017/09/25 陳 ろ CWIII-0127 SIバグ修正
 * @author 2017/09/25 陳 ろ CWIII-0113 SIバグ修正
 * @author 2018/10/31 陳 ろ CWIII-1078 バグ修正
 */
public final class SNMPinfoReqProcessBC extends AbstractMonitorMediationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SNMPinfoReqProcessBC.java,v 1.3 2017/07/10 07:34:00 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＳＮＭＰ情報要求機能処理";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SNMPinfoReqProcessBC.class);


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public SNMPinfoReqProcessBC(BusinessComponentContext context) {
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

// CWK2-0038 PT2 追加開始
    /**
     * 汎用コードマスタ検索用のコード値です。
     */
    private static final String CODE_PROP = "02";

    /**
     * ＳＮＭＰ全体取得ポーリング間隔のデフォルト値です。
     */
    private static final String SNMP_COUNT = "2";
// CWK2-0038 PT2 追加終了

    // III-V1-5-8 追加行
    /**
     * 電文IDです。
     */
    private static final String MESSAGE_ID = "NA0001";

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/30 III-V1-5-8 変更。<br>
     *            2017/09/25 CWIII-0127 SIバグ修正。<br>
     *            2017/09/25 CWIII-0113 SIバグ修正。<br>
     *            2018/10/31 CWIII-1078 バグ修正。</p>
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
//            SNMPInfoReqTimeoutBO message
//            = (SNMPInfoReqTimeoutBO)context.get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);

            // III-V1-5-8 削除開始
            //// 東西ＯＰＣ識別取得
            //// CWK2-0006 PT3 修正行
            ////int opcSbtCd = message.getOpcSbtCd();
            //int opcSbtCd = ((Integer)context.get(OPC_SBT_CD_KEY)).intValue();
            // III-V1-5-8 削除終了

            // 当該通信サーバＩＰアドレス取得
            String hostIpAddress = (String)context.get(IBusinessComponent.HOST_ADDRESS_KEY);

            // III-V1-5-8 削除開始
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
                //writeNoDataLog(messageValue);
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
            // III-V1-5-8 削除終了

// CWK2-0038 PT2 追加開始
            //汎用コードマスタよりＳＮＭＰ全体取得ポーリング間隔を取得する
            Iterator multiIt =
                MultipurpCodeManager.getMultipurpCodeIt(conn, MultipurpCodeManager.SNMP_POLLING_INTERVAL, CODE_PROP);

            String snmpCount = null;
            if (multiIt != null) {
                if (multiIt.hasNext()) {
                    HashMap data = (HashMap) multiIt.next();
                    snmpCount = (String)data.get(MultipurpCodeManager.CODE_PROP1);
                }
            }

            // 取得できない場合はデフォルト値を設定
            if (snmpCount == null) {
                snmpCount = SNMP_COUNT;
            }

            // 共有メモリよりＳＮＭＰ全体取得ポーリング間隔を取得する。
            String memCount = null;
            CommonMemoryHolder comMem = CommonMemoryHolder.getInstance(context);
            // CWIII-0113 SI 修正開始
            //memCount = comMem.getPCnt();
            Integer opcSbtCd = (Integer) context.get(OPC_SBT_CD_KEY);
            memCount = comMem.get(opcSbtCd);
            // CWIII-0113 SI 修正終了

            if (MHH.isDebug()) {
                MHH.debug("汎用コードマスタより取得したＳＮＭＰ全体取得ポーリング間隔 " + snmpCount);
                MHH.debug("共有メモリより取得したＳＮＭＰ全体取得ポーリング間隔 " + memCount);
            }

            // 検索対象フラグ
            int flg = 0;
            if (memCount == null) {
                // 共有メモリのＳＮＭＰ全体取得ポーリング間隔がNULLならば全件検索する
                // 共有メモリのＳＮＭＰ全体取得ポーリング間隔をカウントアップ
                flg = 0;
                // CWIII-0113 SI 修正行
                //comMem.setPCnt("1");
                comMem.put(opcSbtCd, "1");
            } else if (memCount.equals(snmpCount)) {
                // 汎用コードマスタと共有メモリのＳＮＭＰ全体取得ポーリング間隔が同じなら全件検索する
                // 共有メモリのＳＮＭＰ全体取得ポーリング間隔を"1"クリア
                flg = 0;
                // CWIII-0113 SI 修正行
                //comMem.setPCnt("1");
                comMem.put(opcSbtCd, "1");
            } else {
                // 汎用コードマスタとＳＮＭＰ全体取得ポーリング間隔が異なるなら定時計測要求中のみ検索する
                // 共有メモリのＳＮＭＰ全体取得ポーリング間隔をカウントアップ
                flg = 1;
                // CWIII-0113 SI 修正行
                //comMem.setPCnt(String.valueOf((Integer.parseInt(memCount) + 1)));
                comMem.put(opcSbtCd, String.valueOf((Integer.parseInt(memCount) + 1)));
            }

            if (MHH.isDebug()) {
                // CWIII-0113 SI 修正行
                //MHH.debug("判定後共有メモリＳＮＭＰ全体取得ポーリング間隔 " + comMem.getPCnt());
                MHH.debug("判定後共有メモリＳＮＭＰ全体取得ポーリング間隔 " + comMem.get(opcSbtCd));
            }
// CWK2-0038 PT2 追加終了

            // ＳＮＭＰ管理対象装置検索処理
            SNMPManageTargetEquipSrchBO snmpManageTargetEquipSrchBO = new SNMPManageTargetEquipSrchBO();
            snmpManageTargetEquipSrchBO.setIpAddress(hostIpAddress);

// CWK2-0038 PT2 修正開始
            //SNMPManageTargetEquipSrchDAO snmpManageTargetEquipSrchDAO = new SNMPManageTargetEquipSrchDAO(null);
            //lst = (List)snmpManageTargetEquipSrchDAO.select(conn, snmpManageTargetEquipSrchBO);
            //CommonMemoryHolder comMem = CommonMemoryHolder.getInstance(context);

            // III-V1-5-8 追加行
            List lst = new ArrayList();
            // flgが0ならば全件検索
            if (flg == 0) {
                // ＳＮＭＰ管理対象装置検索処理
                SNMPManageTargetEquipSrchDAO snmpManageTargetEquipSrchDAO = new SNMPManageTargetEquipSrchDAO(null);
                lst = (List)snmpManageTargetEquipSrchDAO.select(conn, snmpManageTargetEquipSrchBO);
            } else {
                // ＳＮＭＰ管理対象装置(定期取得要求中装置のみ)検索
                SNMPRegIntReqDuringEquipDAO snmpRegIntReqDuringEquipDAO = new SNMPRegIntReqDuringEquipDAO(null);
                lst = (List)snmpRegIntReqDuringEquipDAO.select(conn, snmpManageTargetEquipSrchBO);
            }

            comMem = CommonMemoryHolder.getInstance(context);
// CWK2-0038 PT2 修正終了
            // CWIII-0127 SI 修正行
            //Set sotiIdSet = comMem.getSotiIdSet();
            Set sotiIdSet = comMem.getSotiIdSet(opcSbtCd);

            if (lst.size() < 1) {
                // 無しの場合は終了
                return;
            }
            // ＳＮＭＰ管理対象装置検索処理より受信した監視装置数分繰り返す。
            for (int i = 0; i < lst.size(); i++) {
                // CWK2-0005 SP 削除開始
                ////Requestオブジェクト作成
                //InfoRequestBO rq = new InfoRequestBO();
                // CWK2-0005 SP 削除終了

                SNMPManageTargetEquipSrchBO item = (SNMPManageTargetEquipSrchBO)lst.get(i);

                // HashSetから対象の監視装置IDを削除します。
                sotiIdSet.remove(item.getSotiId());

                // CWK2-0005 SP 追加開始
                // 要求中フラグを確認し、trueなら当装置の処理をスキップ
                // CWIII-0127 SI 修正行
                //CommonMemorySotiInfo sotiinfo = comMem.get(item.getSotiId());
                CommonMemorySotiInfo sotiinfo = comMem.get(item.getSotiId(), opcSbtCd);
                if (MHH.isDebug()) {
                    MHH.debug("SNMP要求時共有:" + sotiinfo);
                }
                if (sotiinfo == null) {
                    sotiinfo = new CommonMemorySotiInfo();
                    // CWIII-0127 SI 修正行
                    //comMem.put(item.getSotiId(), sotiinfo);
                    comMem.put(item.getSotiId(), opcSbtCd, sotiinfo);
                } else if (sotiinfo.getReqFlg()) {
                    if (MHH.isDebug()) {
                        MHH.debug("既に要求中のため、Getをスキップしました。SotiId=" + item.getSotiId());
                    }
                    continue;
                }
                // CWK2-0005 SP 追加終了

                // CWK2-0005 SP 削除開始
                //// ＳＮＭＰ装置接続要求情報 の設定
                //rq.setSotiId(item.getSotiId());
                //rq.setOpcSbtCd(((Integer)context.get(OPC_SBT_CD_KEY)).intValue());
                //rq.setIpAddress(item.getIpAddress());
                //rq.setCommunity(SNMPSendInfoConstants.COMMUNITY);
                // CWK2-0005 SP 削除終了

                // 警報情報のオブジェクト情報取得処理
                ObjectInfoGetBO objectInfoGetBO = new ObjectInfoGetBO();
                objectInfoGetBO.setSotiId(item.getSotiId());
                ObjectInfoGetDAO objectInfoGetDAO = new ObjectInfoGetDAO(null);
                List lstOID = (List)objectInfoGetDAO.select(conn, objectInfoGetBO);

                if (lstOID.size() < 1) {
                    // エラー処理
                    String[] messageValue = new String[]{
                                  "オブジェクト情報検索 （地気、計測、ＳＮＭＰ装置運転状態）"
                                , "監視装置ＩＤ = " + objectInfoGetBO.getSotiId()};
                    writeNoDataLog(messageValue);
                    continue;
                }

                // CWK2-0005 SP 追加開始
                // 要求中フラグにtrueを設定
                sotiinfo.setReqFlg(true);

                //Requestオブジェクト作成
                InfoRequestBO rq = new InfoRequestBO();

                // ＳＮＭＰ装置接続要求情報 の設定
                rq.setSotiId(item.getSotiId());
                rq.setOpcSbtCd(((Integer)context.get(OPC_SBT_CD_KEY)).intValue());
                rq.setIpAddress(item.getIpAddress());
                rq.setCommunity(SNMPSendInfoConstants.COMMUNITY);
                // CWK2-0005 SP 追加終了
                // III-V1-5-8 追加行
                rq.setMessageId(MESSAGE_ID);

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

                if (MHH.isDebug()) {
                    MHH.debug("InfoRequestBO rq >>> " + rq.toString());
                }

                // III-V1-5-8 変更開始
                //// ＳＮＭＰ装置接続要求電文を送信
                //SnmpManagerProxy mnProxy = SnmpManagerProxy.getInstace();
                //SnmpManager manager = new SnmpManager(new SNMPDisposer(), rq);
                //mnProxy.setWork(manager);
                // ＳＮＭＰ情報要求機能からＳＮＭＰ装置接続要求電文を受信電文管理機能へ送信
                // CWIII-1078 修正開始
                //context.put(SNMPInfoCollectMessage.REQUEST_MESSAGE_KEY, rq);
                //IBusinessComponent bc = new SnmpMessageReceiptBT(context);
                BusinessComponentContext rqContext = new BusinessComponentContext();
                rqContext.put(SNMPInfoCollectMessage.REQUEST_MESSAGE_KEY, rq);
                IBusinessComponent bc = new SnmpMessageReceiptBT(rqContext);
                // CWIII-1078 修正終了
                bc.action();
                // III-V1-5-8 変更終了
            }

            // III-V1-5-8 削除行
            //// 激甚状態が通常運用中の場合
            //if (rowGekijinFlg.getGekijinFlg() != GekijinFlgConstants.SEVERE_OPERATION) {
            // DBに存在しない監視装置IDを共有メモリより削除します。
            // CWIII-0127 SI 修正行
            //comMem.removeSotiId(sotiIdSet);
            comMem.removeSotiId(sotiIdSet, opcSbtCd);
            // III-V1-5-8 削除行
            //}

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
 * $Log: SNMPinfoReqProcessBC.java,v $
 * Revision 1.3  2017/07/10 07:34:00  chin
 * III-V1-5-8 変更 CDレビュー反映（SNMPの電文処理を新規クラスで処理するより、呼び出しクラスを変更）
 *
 */

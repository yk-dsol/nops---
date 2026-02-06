
package jp.co.ntt_f.ops.snmp.bizcomponent.bline.monitoring.msgctrl.backupreinfocollect;

import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.eis.items.common.OpcSbtCd;
import jp.co.ntt_f.ops.base.message.eis.items.node.EisMessageId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
// CWK2-0005 SP 追加行
import jp.co.ntt_f.ops.common.constants.PduTypeConstants;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.AbstractMonitorMediationBC;
import jp.co.ntt_f.ops.mediation.common.constants.FunctionConstants;
import jp.co.ntt_f.ops.mediation.common.constants.MessageIdConstants;
import jp.co.ntt_f.ops.mediation.common.constants.SendMessageKeyConstants;
import jp.co.ntt_f.ops.message.eis.common.items.ClockInfo;
import jp.co.ntt_f.ops.message.eis.node.MsgAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.group.AlarmInfoList;
import jp.co.ntt_f.ops.message.eis.node.group.BkupREAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.items.AutoDevFlg;
import jp.co.ntt_f.ops.message.eis.node.items.AutoTaioFlg;
import jp.co.ntt_f.ops.message.eis.node.items.BillId;
import jp.co.ntt_f.ops.message.eis.node.items.BillRid;
import jp.co.ntt_f.ops.message.eis.node.items.BlrankCd;
import jp.co.ntt_f.ops.message.eis.node.items.EigyoCd;
import jp.co.ntt_f.ops.message.eis.node.items.EigyoRid;
import jp.co.ntt_f.ops.message.eis.node.items.FloorCd;
import jp.co.ntt_f.ops.message.eis.node.items.FloorNm;
import jp.co.ntt_f.ops.message.eis.node.items.HeHuFlg;
import jp.co.ntt_f.ops.message.eis.node.items.KeihoMskFlg;
import jp.co.ntt_f.ops.message.eis.node.items.KeihoSibtCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeihoSistCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeihodtSbt;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouNm;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouSbtCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouSbtNm;
import jp.co.ntt_f.ops.message.eis.node.items.KsouchiRid;
import jp.co.ntt_f.ops.message.eis.node.items.MbFlg;
import jp.co.ntt_f.ops.message.eis.node.items.MsgKind;
import jp.co.ntt_f.ops.message.eis.node.items.ScCd;
import jp.co.ntt_f.ops.message.eis.node.items.ScRid;
import jp.co.ntt_f.ops.message.eis.node.items.SinsetuFlg;
import jp.co.ntt_f.ops.message.eis.node.items.SisnjgbuCd;
import jp.co.ntt_f.ops.message.eis.node.items.SisnjghbCd;
import jp.co.ntt_f.ops.message.eis.node.items.SisnjgshCd;
import jp.co.ntt_f.ops.message.eis.node.items.SisnjgshRid;
import jp.co.ntt_f.ops.message.eis.node.items.SisnkaiCd;
import jp.co.ntt_f.ops.message.eis.node.items.SisnkaiRid;
import jp.co.ntt_f.ops.message.eis.node.items.SitenCd;
import jp.co.ntt_f.ops.message.eis.node.items.SitenRid;
import jp.co.ntt_f.ops.message.eis.node.items.SotiId;
//v3_2-16,35 追加開始
import jp.co.ntt_f.ops.message.eis.node.items.TaioubunruiCd;
import jp.co.ntt_f.ops.message.eis.node.items.TaioubunruiNm;
//v3_2-16,35 追加終了
import jp.co.ntt_f.ops.message.eis.node.items.TidenMskFlg;
import jp.co.ntt_f.ops.message.eis.node.items.TikitansiSbtCd;
import jp.co.ntt_f.ops.snmp.base.InfoResponseBO;
import jp.co.ntt_f.ops.snmp.base.InfoResponseDetailBO;
import jp.co.ntt_f.ops.snmp.common.bizcomponent.snmpsend.BackupREMonitoringSendBC;
import jp.co.ntt_f.ops.snmp.common.constants.SNMPErrStatConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
/**
 * <p>[概 要] 簡易ＲＥ装置接続応答受付処理クラスです。</p>
 * <p>[詳 細] ＳＮＭＰ装置接続機能よりオブジェクト情報を受信する。
 *            生成した警報を監視サーバ・簡易ＲＥ警報分析機能に送信する。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/04/11 CWK2-0005 SP 対応。<br>
 *            2007/02/06 CWK2-0055S後 対応。<br>
 *            2008/01/10 v3_2-16 変更。<br>
 *            2017/09/25 CWIII-0127 SIバグ修正。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 兼子 英明
 * @author 2006/04/11 伴 宏瑛 CWK2-0005 SP バグ修正
 * @author 2007/02/06 中村 哲也 CWK2-0055S後 対応
 * @author 2008/01/10 李 哲換 v3_2-16 変更
 * @author 2017/09/25 陳 ろ CWIII-0127 SIバグ修正
 */
public class BackupREEquipConnectReplyAcceptBC extends AbstractMonitorMediationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BackupREEquipConnectReplyAcceptBC.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "簡易ＲＥ装置接続応答受付処理";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(BackupREEquipConnectReplyAcceptBC.class);

    /**
     * 共有メモリの通信正常を表します。
     */
    // CWK2-0055S後 修正開始
    // public static final int COMM_NOMAL = 0;
    public static final String COMM_NOMAL = "0";
    // CWK2-0055S後 修正終了

    /**
     * 共有メモリの通信異常を表します。
     */
    // CWK2-0055S後 修正開始
    // public static final int COMM_ERROR = 1;
    public static final String COMM_ERROR = "1";
    // CWK2-0055S後 修正終了

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public BackupREEquipConnectReplyAcceptBC(BusinessComponentContext context) {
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
     * <p>[概 要] 簡易ＲＥ装置接続応答受付処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/09/25 CWIII-0127 SIバグ修正。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        try {
            // コネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // 簡易ＲＥ接続応答情報のBO作成
            InfoResponseBO response
            = (InfoResponseBO)context.get(BackupREInfoCollectMessage.RESPONSE_MESSAGE_KEY);

            // 共有メモリより発生中警報情報を取得
            CommonMemoryHolder comMem = CommonMemoryHolder.getInstance(context);

            AlarmInfoList alarmInfoList = new AlarmInfoList();

            // CWK2-0005 SP 追加開始
            // Ｔｒａｐではない場合、要求中フラグをfalseに設定
            if (!((InfoResponseDetailBO)response.getDetail().get(0))
                    .getPduType().equals(PduTypeConstants.TRAP)) {
                // CWIII-0127 SI 修正行
                //CommonMemorySotiInfo comSotiInfo = comMem.get(response.getSotiId());
                CommonMemorySotiInfo comSotiInfo = comMem.get(response.getSotiId(),
                        new Integer(response.getOpcSbtCd()));
                if (MHH.isDebug()) {
                    MHH.debug("SIRU応答時共有:" + comSotiInfo);
                }
                comSotiInfo.setReqFlg(false);
            }
            // CWK2-0005 SP 追加終了

            // 装置情報取得
            EquipInfoGetBO equipInfoGetBO = new EquipInfoGetBO();
            equipInfoGetBO.setKannireId(response.getSotiId());
            EquipInfoGetDAO equipInfoGetDAO = new EquipInfoGetDAO(null);
            List lstSOTI = (List)equipInfoGetDAO.select(conn, equipInfoGetBO);

            if (lstSOTI.size() < 1) {
                // エラー処理
                String[] messageValue = new String[]{" 装置情報取得"
                        , "簡易ＲＥＩＤ = " + equipInfoGetBO.getKannireId()};
                writeNoDataLog(messageValue);
                return;
            }
            EquipInfoGetBO itemSOTI = (EquipInfoGetBO)lstSOTI.get(0);

            List detail = response.getDetail();
            // 簡易ＲＥ装置接続応答情報・取得件数分、処理を繰り返す。
            for (int i = 0; i < detail.size(); i++) {
                InfoResponseDetailBO rowdetail = (InfoResponseDetailBO)detail.get(i);
                if (rowdetail.getSnmpErrorStatus().equals(SNMPErrStatConstants.NOMAL)) {
                    // 簡易ＲＥ地気検索
                    BackupREGroundSrchBO backupREGroundSrchBO = new BackupREGroundSrchBO();
                    backupREGroundSrchBO.setOid(rowdetail.getOid());
                    BackupREGroundSrchDAO alarmContentsGetDAO = new BackupREGroundSrchDAO(null);
                    List lst = (List)alarmContentsGetDAO.select(conn, backupREGroundSrchBO);
                    BackupREGroundSrchBO item = (BackupREGroundSrchBO)lst.get(0);

                    if (lst.size() < 1) {
                        // エラー処理
                        String[] messageValue = new String[]{" 簡易ＲＥ地気検索"
                                , "ＯＩＤ = " + backupREGroundSrchBO.getOid()};
                        writeNoDataLog(messageValue);
                        return;
                    }
                    // 状態変化判定処理
                    StatChgJudgeProcBO statChgJudgeProcBO = new StatChgJudgeProcBO();
                    statChgJudgeProcBO.setPduType("");
                    statChgJudgeProcBO.setKannireId(response.getSotiId());
                    statChgJudgeProcBO.setOid(rowdetail.getOid());
                    statChgJudgeProcBO.setOidvalue(rowdetail.getOidValue());
                    statChgJudgeProcBO.setOidDt(response.getLastGetTime());
                    context.put(StatChgJudgeProcBO.BINDING_KEY, statChgJudgeProcBO);
                    IBusinessComponent bc = new StatChgJudgeProcBC(context);
                    bc.action();
                    List lstStatChg = (List)context.get(StatChgJudgeProcBO.BINDING_KEY);
                    for (int j = 0; j < lstStatChg.size(); j++) {
                        StatChgJudgeProcBO itemStatChg = (StatChgJudgeProcBO)lstStatChg.get(j);
                        if (itemStatChg.getHaFuKbn() != NullValueConstants.INT_NULL) {
                            alarmInfoList.add(setAlarmInfo(item, itemStatChg.getHaFuKbn(), itemSOTI, null));
                        }
                    }

                } else if (!rowdetail.getSnmpErrorStatus().equals(SNMPErrStatConstants.ERROR)) {
                    // 処理結果が"0","7"以外の場合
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
                    break;
                }
            }

            // 通信異常復旧電文送信（復旧）
            // ＳＮＭＰ装置接続応答情報・取得件数分、処理を繰り返す。
            for (int k = 0; k < detail.size(); k++) {
                InfoResponseDetailBO rowdetail = (InfoResponseDetailBO)detail.get(k);
                // CWIII-0127 SI 修正行
                //CommonMemorySotiInfo comSotiInfo =
                    //comMem.get(response.getSotiId());
                CommonMemorySotiInfo comSotiInfo = comMem.get(response.getSotiId(),
                        new Integer(response.getOpcSbtCd()));
                // CWK2-0055S後 修正開始
                // if ((rowdetail.getSnmpErrorStatus() == null
                //         || !rowdetail.getSnmpErrorStatus().equals(SNMPErrStatConstants.ERROR))
                //             && (comSotiInfo == null || comSotiInfo.getCommFlg() == COMM_ERROR)) {
                if ((rowdetail.getSnmpErrorStatus() == null
                        || !rowdetail.getSnmpErrorStatus().equals(SNMPErrStatConstants.ERROR))
                            && (!COMM_NOMAL.equals(comSotiInfo.getCommFlg()))) {
                    if (MHH.isDebug()) {
                        MHH.debug("★通信処理結果：" + comSotiInfo.getCommFlg());
                        if (comSotiInfo.getCommFlg() == null) {
                            MHH.debug("★初期起動なので、復旧電文送信処理開始");
                        }
                    }
                // CWK2-0055S後 修正終了
                    // 簡易ＲＥ通信異常検索
                    BackupRECommTrblSrchBO backupRECommTrblSrchBO = new BackupRECommTrblSrchBO();
                    BackupRECommTrblSrchDAO backupRECommTrblSrchDAO = new BackupRECommTrblSrchDAO(null);
                    List lst = (List)backupRECommTrblSrchDAO.select(conn, backupRECommTrblSrchBO);
                    BackupRECommTrblSrchBO item = (BackupRECommTrblSrchBO)lst.get(0);

                    AlarmInfoList alarmInfoCommTrablList = new AlarmInfoList();
                    //ＳＮＭＰ通信異常を編集する。
                    alarmInfoCommTrablList.add(setAlarmInfo(null, HeHuFlgConstants.RESTORATION, itemSOTI, item));

                    //共有メモリの通信正常に更新
                    if (comSotiInfo == null) {
                        comSotiInfo = new CommonMemorySotiInfo();
                    }
                    comSotiInfo.setCommFlg(COMM_NOMAL);
                    // CWIII-0127 SI 修正行
                    //comMem.put(response.getSotiId(), comSotiInfo);
                    comMem.put(response.getSotiId(), new Integer(response.getOpcSbtCd()),
                            comSotiInfo);

                    // 警報電文生成
                    MsgAlarmInfoBO msgAlarmInfo = new MsgAlarmInfoBO();

                    msgAlarmInfo.setMsgKind(MsgKind.BKUPRE_GROUND_CHG_KIND);      // 電文種別
                    SimpleDateFormat sdf    = new SimpleDateFormat("yyyyMMddHHmmss");
                    msgAlarmInfo.setClockInfo(new ClockInfo(sdf.format(response.getLastGetTime())));  // 時計情報
                    // 電文共通ヘッダの設定
                    msgAlarmInfo.setEisMessageId(new EisMessageId(MessageIdConstants.BKUP_RE));                     // 電文ＩＤ
                    msgAlarmInfo.setOpcSbtCd(new OpcSbtCd(response.getOpcSbtCd()));                           // 東西ＯＰＣ識別ＣＤ
                    msgAlarmInfo.setSenderFunctionName(new SenderFunctionName(FunctionConstants.BKUP_COLLECT_NM)); // 送信元機能名
                    msgAlarmInfo.setSenderFunctionId(new SenderFunctionId(FunctionConstants.BKUP_COLLECT_ID)); // 送信元機能ID

                    if (alarmInfoList != null) {
                        msgAlarmInfo.setAlarmInfoList(alarmInfoCommTrablList); // 警報情報リスト
                    }
                    // 電文送信を行う。
                    context.put(SendMessageKeyConstants.SEND_MSG_KEY, msgAlarmInfo);
                    IBusinessComponent snmpMonitoringSendBC = new BackupREMonitoringSendBC(context);
                    snmpMonitoringSendBC.action();
                    break;
                }
            }

            // 状態変化発生電文送信
            if (alarmInfoList.size() > 0) {
                // 警報電文生成
                MsgAlarmInfoBO msgAlarmInfo = new MsgAlarmInfoBO();

                msgAlarmInfo.setMsgKind(MsgKind.BKUPRE_GROUND_CHG_KIND);      // 電文種別
                SimpleDateFormat sdf    = new SimpleDateFormat("yyyyMMddHHmmss");
                msgAlarmInfo.setClockInfo(new ClockInfo(sdf.format(response.getLastGetTime())));  // 時計情報
                // 電文共通ヘッダの設定
                msgAlarmInfo.setEisMessageId(new EisMessageId(MessageIdConstants.BKUP_RE));                     // 電文ＩＤ
                msgAlarmInfo.setOpcSbtCd(new OpcSbtCd(response.getOpcSbtCd()));                           // 東西ＯＰＣ識別ＣＤ
                msgAlarmInfo.setSenderFunctionName(new SenderFunctionName(FunctionConstants.BKUP_COLLECT_NM)); // 送信元機能名
                msgAlarmInfo.setSenderFunctionId(new SenderFunctionId(FunctionConstants.BKUP_COLLECT_ID)); // 送信元機能ID

                if (alarmInfoList != null) {
                    msgAlarmInfo.setAlarmInfoList(alarmInfoList); // 警報情報リスト
                }

                // 電文送信依頼を行う。
                context.put(SendMessageKeyConstants.SEND_MSG_KEY, msgAlarmInfo);
                IBusinessComponent snmpMonitoringSendBC = new BackupREMonitoringSendBC(context);
                snmpMonitoringSendBC.action();
            }

            // 通信異常復旧電文送信（発生）
            // ＳＮＭＰ装置接続応答情報・取得件数分、処理を繰り返す。
            for (int k = 0; k < detail.size(); k++) {
                InfoResponseDetailBO rowdetail = (InfoResponseDetailBO)detail.get(k);
                // CWIII-0127 SI 修正行
                //CommonMemorySotiInfo comSotiInfo =
                    //comMem.get(response.getSotiId());
                CommonMemorySotiInfo comSotiInfo = comMem.get(response.getSotiId(),
                        new Integer(response.getOpcSbtCd()));
                // CWK2-0055S後 修正開始
                // if (rowdetail.getSnmpErrorStatus() != null
                //         && rowdetail.getSnmpErrorStatus().equals(SNMPErrStatConstants.ERROR)
                //             && (comSotiInfo == null || comSotiInfo.getCommFlg() == COMM_NOMAL)) {
                if (rowdetail.getSnmpErrorStatus() != null
                        && rowdetail.getSnmpErrorStatus().equals(SNMPErrStatConstants.ERROR)
                            && (!COMM_ERROR.equals(comSotiInfo.getCommFlg()))) {
                // CWK2-0055S後 修正終了
                    // 共有メモリの通信異常に更新
                    if (comSotiInfo == null) {
                        comSotiInfo = new CommonMemorySotiInfo();
                    }
                    comSotiInfo.setCommFlg(COMM_ERROR);
                    // CWIII-0127 SI 修正行
                    //comMem.put(response.getSotiId(), comSotiInfo);
                    comMem.put(response.getSotiId(), new Integer(response.getOpcSbtCd()),
                            comSotiInfo);

                    // 簡易ＲＥ通信異常検索
                    BackupRECommTrblSrchBO backupRECommTrblSrchBO = new BackupRECommTrblSrchBO();
                    BackupRECommTrblSrchDAO backupRECommTrblSrchDAO = new BackupRECommTrblSrchDAO(null);
                    List lst = (List)backupRECommTrblSrchDAO.select(conn, backupRECommTrblSrchBO);
                    BackupRECommTrblSrchBO item = (BackupRECommTrblSrchBO)lst.get(0);

                    AlarmInfoList alarmInfoCommTrablList = new AlarmInfoList();
                    //ＳＮＭＰ通信異常を編集する。
                    alarmInfoCommTrablList.add(setAlarmInfo(null, HeHuFlgConstants.GENERATING, itemSOTI, item));

                    // 警報電文生成
                    MsgAlarmInfoBO msgAlarmInfo = new MsgAlarmInfoBO();

                    msgAlarmInfo.setMsgKind(MsgKind.BKUPRE_GROUND_CHG_KIND);      // 電文種別
                    SimpleDateFormat sdf    = new SimpleDateFormat("yyyyMMddHHmmss");
                    msgAlarmInfo.setClockInfo(new ClockInfo(sdf.format(response.getLastGetTime())));  // 時計情報
                    // 電文共通ヘッダの設定
                    msgAlarmInfo.setEisMessageId(new EisMessageId(MessageIdConstants.BKUP_RE));                     // 電文ＩＤ
                    msgAlarmInfo.setOpcSbtCd(new OpcSbtCd(response.getOpcSbtCd()));                           // 東西ＯＰＣ識別ＣＤ
                    msgAlarmInfo.setSenderFunctionName(new SenderFunctionName(FunctionConstants.BKUP_COLLECT_NM)); // 送信元機能名
                    msgAlarmInfo.setSenderFunctionId(new SenderFunctionId(FunctionConstants.BKUP_COLLECT_ID)); // 送信元機能ID

                    if (alarmInfoList != null) {
                        msgAlarmInfo.setAlarmInfoList(alarmInfoCommTrablList); // 警報情報リスト
                    }
                    // 電文送信を行う。
                    context.put(SendMessageKeyConstants.SEND_MSG_KEY, msgAlarmInfo);
                    IBusinessComponent snmpMonitoringSendBC = new BackupREMonitoringSendBC(context);
                    snmpMonitoringSendBC.action();
                    break;
                }
            }
        } catch (SQLException e) {
             throw new BusinessComponentException(e.getMessage(), e);
        }

    }

    /**
     * <p>[概 要] 簡易ＲＥ地気電文を返します。</p>
     * <p>[詳 細] 警報内容取得情報、装置情報取得情報を基に簡易ＲＥ地気電文を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param groundBo              簡易ＲＥ地気取得情報
     * @param heHuFlg               発生・復旧フラグ
     * @param equipBo               装置情報取得情報
     * @param commTrblBo            簡易ＲＥ通信異常情報
     * @return 簡易ＲＥ地気電文
     */
    private BkupREAlarmInfoBO setAlarmInfo(
                        BackupREGroundSrchBO groundBo,
                        int heHuFlg,
                        EquipInfoGetBO equipBo,
                        BackupRECommTrblSrchBO commTrblBo) {
        BkupREAlarmInfoBO alarmBo = new BkupREAlarmInfoBO();

        // 検索情報より警報電文に設定
        if (groundBo != null) {
            // 発生・復旧フラグ
            alarmBo.setHeHuFlg(new HeHuFlg((byte)heHuFlg));
            // 電文種別
            alarmBo.setMsgKind(MsgKind.BKUPRE_GROUND_CHG_KIND);
            // 警報内容ＣＤ
            alarmBo.setKeihouCd(new KeihouCd(groundBo.getKannireCkiCd()));
            // 警報内容名称
            alarmBo.setKeihouNm(new KeihouNm(groundBo.getKeihouNm()));
            // 警報種別ＣＤ
            alarmBo.setKeihouSbtCd(new KeihouSbtCd(groundBo.getKeihousbtCd()));
            // 警報種別名称
            alarmBo.setKeihouSbtNm(new KeihouSbtNm(groundBo.getKeihousbtNm()));
            // 警報識別ＣＤ
            alarmBo.setKeihoSibtCd(KeihoSibtCd.GROUND);
            // 警報日時識別
            alarmBo.setKeihodtSbt(KeihodtSbt.CHG);
            // 警報識別詳細ＣＤ
            alarmBo.setKeihoSistCd(KeihoSistCd.NON_SETUP);
            // 地気端子種別ＣＤ
            alarmBo.setTikitansiSbtCd(TikitansiSbtCd.GENERAL);
            // 停電マスクフラグ
            alarmBo.setTidenMskFlg(TidenMskFlg.NONTARGET);
            // 警報マスクフラグ
            alarmBo.setKeihoMskFlg(KeihoMskFlg.NONTARGET);
        } else {
            // 発生・復旧フラグ
            alarmBo.setHeHuFlg(new HeHuFlg((byte)heHuFlg));
            // 電文種別
            alarmBo.setMsgKind(MsgKind.BKUPRE_GROUND_CHG_KIND);
            // 警報内容ＣＤ
            alarmBo.setKeihouCd(new KeihouCd(commTrblBo.getTushinCd()));
            // 警報内容名称
            alarmBo.setKeihouNm(new KeihouNm(commTrblBo.getTushinNm()));
            // 警報種別ＣＤ
            alarmBo.setKeihouSbtCd(new KeihouSbtCd(commTrblBo.getKeihousbtCd()));
            // 警報種別名称
            alarmBo.setKeihouSbtNm(new KeihouSbtNm(commTrblBo.getKeihousbtNm()));
            // 警報識別ＣＤ
            alarmBo.setKeihoSibtCd(new KeihoSibtCd(commTrblBo.getKeihoSibtCd()));
            // 警報日時識別
            alarmBo.setKeihodtSbt(KeihodtSbt.CHG);
            // 警報識別詳細ＣＤ
            alarmBo.setKeihoSistCd(new KeihoSistCd(commTrblBo.getKeihoSistCd()));
            // 地気端子種別ＣＤ
            alarmBo.setTikitansiSbtCd(TikitansiSbtCd.GENERAL);
            // 停電マスクフラグ
            alarmBo.setTidenMskFlg(TidenMskFlg.NONTARGET);
            // 警報マスクフラグ
            alarmBo.setKeihoMskFlg(KeihoMskFlg.NONTARGET);
            // 自動配信対象フラグ
            alarmBo.setAutoDevFlg(AutoDevFlg.NONTARGET);
            //v3_2-16 削除行
            // 自動対応管理フラグ
            //alarmBo.setAutoTaioFlg(AutoTaioFlg.NON_CORRESPOND);
        }

        //v3_2-16 追加開始
        // 対応分類ＣＤ
        alarmBo.setTaioubunruiCd(TaioubunruiCd.NULL);
        // 対応分類名称
        alarmBo.setTaioubunruiNm(TaioubunruiNm.NULL);
        // 自動対応管理フラグ
        alarmBo.setAutoTaioFlg(AutoTaioFlg.NON_CORRESPOND);
        //v3_2-16 追加終了

        //Ｍ系・簡易ＲＥ識別フラグ
        alarmBo.setMbFlg(MbFlg.BKUPRE);


        // 監視装置情報設定
        // ビルＩＤ
        alarmBo.setBillId(new BillId(equipBo.getBillId()));
        // ビル履歴ＩＤ
        alarmBo.setBillRid(new BillRid(equipBo.getBillRid()));
        // ビルランクＣＤ
        alarmBo.setBlrankCd(new BlrankCd(equipBo.getBlrankCd()));
        // 資産管理会社履歴ＩＤ（ビル）
        alarmBo.setSisnkaiBkRid(new SisnkaiRid(equipBo.getSisnkaiBRid()));
        // ブロック支店ＣＤ
        alarmBo.setSitenCd(new SitenCd(equipBo.getSitenCd()));
        // ブロック支店履歴ＩＤ
        alarmBo.setSitenRid(new SitenRid(equipBo.getSitenRid()));
        // 監視装置ＩＤ
        alarmBo.setSotiId(new SotiId(equipBo.getKannireId()));
        // 監視装置履歴ＩＤ
        alarmBo.setKsouchiRid(new KsouchiRid(equipBo.getKannireRid()));
        // 県域支店ＣＤ
        alarmBo.setEigyoCd(new EigyoCd(equipBo.getEigyoCd()));
        // 県域支店履歴ＩＤ
        alarmBo.setEigyoRid(new EigyoRid(equipBo.getEigyoRid()));
        // サービスセンタＣＤ
        alarmBo.setScCd(new ScCd(equipBo.getScCd()));
        // サービスセンタ履歴ＩＤ
        alarmBo.setScRid(new ScRid(equipBo.getScRid()));
        // 設置フロアＣＤ
        alarmBo.setFloorCd(new FloorCd(equipBo.getFloorCd()));
        // 設置フロア名称
        alarmBo.setFloorNm(new FloorNm(equipBo.getFloorNm()));
        // 資産管理会社ＣＤ（装置）
        alarmBo.setSisnkaiSoCd(new SisnkaiCd(equipBo.getSisnkaiCd()));
        // 資産管理会社履歴ＩＤ（装置）
        alarmBo.setSisnkaiSoRid(new SisnkaiRid(equipBo.getSisnkaiARid()));
        // 資産管理事業本部ＣＤ
        alarmBo.setSisnjghbCd(new SisnjghbCd(equipBo.getSisnjghbCd()));
        // 資産管理事業部ＣＤ
        alarmBo.setSisnjgbuCd(new SisnjgbuCd(equipBo.getSisnjgbuCd()));
        // 資産管理事業所ＣＤ
        alarmBo.setSisnjgshCd(new SisnjgshCd(equipBo.getSisnjgshCd()));
        // 資産管理事業所履歴ＩＤ
        alarmBo.setSisnjgshRid(new SisnjgshRid(equipBo.getSisnjgshRid()));
        // 新設中試験モードフラグ
        alarmBo.setSinsetuFlg(SinsetuFlg.NOT_EXIST);

        if (MHH.isDebug()) {
            MHH.debug("alarmBo 警報電文 " + alarmBo.toString());
        }

        return alarmBo;
    }

}

/*
 * $Log: BackupREEquipConnectReplyAcceptBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

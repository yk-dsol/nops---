package jp.co.ntt_f.ops.snmp.bizcomponent.mline.monitoring.msgctrl.snmpinfocollect;

import java.math.BigDecimal;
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
//v3_2-16,35 追加開始
import jp.co.ntt_f.ops.common.bizcomponent.supportautoissue.SupportAutoIssueSelectDAO;
import jp.co.ntt_f.ops.common.bizcomponent.supportautoissue.SupportAutoIssueSelectInputBO;
import jp.co.ntt_f.ops.common.bizcomponent.supportclassification.SupportInfoMonitorSelectDAO;
import jp.co.ntt_f.ops.common.bizcomponent.supportclassification.SupportInfoSelectInputBO;
import jp.co.ntt_f.ops.common.bizcomponent.supportclassification.SupportInfoSelectResultBO;
//v3_2-16,35 追加終了
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoMskFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
// CWK2-0020 SI4 削除行
//import jp.co.ntt_f.ops.common.constants.KeisokuTansiSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.KyokuseiConstants;
import jp.co.ntt_f.ops.common.constants.MIBSbtConstants;
// CWK2-0052 PT3 追加行
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OIDSbtConstants;
import jp.co.ntt_f.ops.common.constants.PduTypeConstants;
import jp.co.ntt_f.ops.common.constants.TidenMskFlgConstants;
import jp.co.ntt_f.ops.common.constants.TikiTansiSbtCdConstants;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.AbstractMonitorMediationBC;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.util.CompareMeasValAlarmInfo;
import jp.co.ntt_f.ops.mediation.common.constants.FunctionConstants;
import jp.co.ntt_f.ops.mediation.common.constants.MessageIdConstants;
import jp.co.ntt_f.ops.mediation.common.constants.SendMessageKeyConstants;
import jp.co.ntt_f.ops.message.eis.common.items.ClockInfo;
import jp.co.ntt_f.ops.message.eis.node.MsgAlarmInfoBO;
// CWIII-1033 追加行
import jp.co.ntt_f.ops.message.eis.node.common.AbstractAlarmInfoGroup;
import jp.co.ntt_f.ops.message.eis.node.group.AlarmInfoList;
import jp.co.ntt_f.ops.message.eis.node.group.GroundAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.group.MeasAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.group.MeasValAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.group.MeasValAlarmInfoList;
import jp.co.ntt_f.ops.message.eis.node.items.AutoDevFlg;
import jp.co.ntt_f.ops.message.eis.node.items.AutoTaioFlg;
import jp.co.ntt_f.ops.message.eis.node.items.BillId;
import jp.co.ntt_f.ops.message.eis.node.items.BillRid;
import jp.co.ntt_f.ops.message.eis.node.items.BlrankCd;
import jp.co.ntt_f.ops.message.eis.node.items.ChikiId;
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
import jp.co.ntt_f.ops.message.eis.node.items.Keisoku;
import jp.co.ntt_f.ops.message.eis.node.items.KeisokuCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeisokuErrCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeisokuId;
import jp.co.ntt_f.ops.message.eis.node.items.KeisokuNm;
import jp.co.ntt_f.ops.message.eis.node.items.KeisokutaniCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeisokutaniNm;
import jp.co.ntt_f.ops.message.eis.node.items.KeisokutansisbtCd;
import jp.co.ntt_f.ops.message.eis.node.items.KsouchiRid;
import jp.co.ntt_f.ops.message.eis.node.items.Kyokusei;
import jp.co.ntt_f.ops.message.eis.node.items.MacroFlg;
import jp.co.ntt_f.ops.message.eis.node.items.MbFlg;
import jp.co.ntt_f.ops.message.eis.node.items.MsgKind;
import jp.co.ntt_f.ops.message.eis.node.items.ScCd;
import jp.co.ntt_f.ops.message.eis.node.items.ScRid;
import jp.co.ntt_f.ops.message.eis.node.items.SetteiJyotaisbtCd;
import jp.co.ntt_f.ops.message.eis.node.items.SetteisbtCd;
import jp.co.ntt_f.ops.message.eis.node.items.SikiValue;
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
import jp.co.ntt_f.ops.message.eis.node.items.TaioubunruiCd;
import jp.co.ntt_f.ops.message.eis.node.items.TaioubunruiNm;
import jp.co.ntt_f.ops.message.eis.node.items.TidenMskFlg;
import jp.co.ntt_f.ops.message.eis.node.items.TikitansiSbtCd;
import jp.co.ntt_f.ops.message.eis.node.items.TmValue;
import jp.co.ntt_f.ops.message.eis.node.items.UnitSu;
import jp.co.ntt_f.ops.snmp.base.InfoResponseBO;
import jp.co.ntt_f.ops.snmp.base.InfoResponseDetailBO;
import jp.co.ntt_f.ops.snmp.common.bizcomponent.snmpsend.SNMPMonitoringSendBC;
import jp.co.ntt_f.ops.snmp.common.constants.SNMPErrStatConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
/**
 * <p>[概 要] 警報情報送信処理クラスです。</p>
 * <p>[詳 細] ＯＩＤを警報内容に変換し、発生／復旧チェックを行う。
 *            状態変化があった内容を警報分析機能に送信します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/03/30 CWK2-0020 SI4 対応。<br>
 *            2006/04/11 CWK2-0005 SP 対応。<br>
 *            2006/04/11 CWK2-0085 SI4 対応。<br>
 *            2006/05/10 CWK2-0191 SI4 対応。<br>
 *            2006/07/28 CWK2-0052 PT3 対応。<br>
 *            2007/02/06 CWK2-0055S後 対応。<br>
 *            2008/01/11 v3_2-16,35 変更。<br>
 *            2017/07/04 III-V1-5-8 変更。<br>
 *            2017/09/25 CWIII-0127 SIバグ修正。<br>
 *            2018/09/19 CWIII-1033 バグ修正。</p>
 * <p>Copyright(c) 2005, 2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.7 $</p>
 * @author 兼子 英明
 * @author 2006/03/30 伴 宏瑛 CWK2-0020 SI4 バグ修正
 * @author 2006/04/11 伴 宏瑛 CWK2-0005 SP バグ修正
 * @author 2006/04/11 伴 宏瑛 CWK2-0085 SI4 バグ修正
 * @author 2006/05/10 伴 宏瑛 CWK2-0191 SI4 バグ修正
 * @author 2006/07/28 鈴木 加奈 CWK2-0052 PT3 バグ修正
 * @author 2007/02/06 中村 哲也 CWK2-0055S後 対応
 * @author 2008/01/11 李 哲換 v3_2-16,35 変更
 * @author 2017/07/04 陳 ろ III-V1-5-8 変更
 * @author 2017/09/25 陳 ろ CWIII-0127 SIバグ修正
 * @author 2018/09/19 陳 ろ CWIII-1033 バグ修正
 */
public class AlarmInfoSendBC extends AbstractMonitorMediationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmInfoSendBC.java,v 1.7 2017/07/20 09:31:37 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報情報送信処理";

    /**
     * 時間しきい値の対象を表すフラグです。
     */
    private static final int TM_FLG_TAISHO = 1;

    /**
     * しきい値逸脱対象を表すフラグです。
     */
    private static final short DVAT_FLG_TAISHO = 1;

    /**
     * Genericに定義されていないTrapType
     */
    private static final String TRAP_TYPE_EMTERPRISE_SPECIFIC = "6";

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

    // CWK2-0020 SI4 削除開始
    ///**
    // * "-"文字列です。
    // */
    //private static final String STR_MINUS = "-";
    // CWK2-0020 SI4 削除終了

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(AlarmInfoSendBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public AlarmInfoSendBC(BusinessComponentContext context) {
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
     * <p>[概 要] 警報情報送信処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/07/04 III-V1-5-8 変更。<br>
     *            2017/09/25 CWIII-0127 SIバグ修正。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        try {
            if (MHH.isDebug()) {
                MHH.debug("|" + FUNCTION_NAME + "| 処理開始");
            }

            // コネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // ＳＮＭＰ装置接続応答情報のBO作成
            InfoResponseBO response
            = (InfoResponseBO)context.get(SNMPInfoCollectMessage.RESPONSE_MESSAGE_KEY);
            if (MHH.isDebug()) {
                MHH.debug("|" + FUNCTION_NAME + "| 受信電文 >>>" + response.toString());
            }

            CommonMemoryHolder comMem = CommonMemoryHolder.getInstance(context);
            // 警報内容取得
            AlarmContentsGetBO alarmContentsGetBO = new AlarmContentsGetBO();
            alarmContentsGetBO.setSotiId(response.getSotiId());
            AlarmContentsGetDAO alarmContentsGetDAO = new AlarmContentsGetDAO(null);
            List lst = (List)alarmContentsGetDAO.select(conn, alarmContentsGetBO);

            if (lst.size() < 1) {
                // エラー処理
                String[] messageValue = new String[]{" 警報内容取得"
                        , "監視装置ＩＤ = " + alarmContentsGetBO.getSotiId()};
                writeNoDataLog(messageValue);
                return;
            }

            // III-V1-5-8 追加行
            // 電文を送信するかどうかを判定する処理の実行のため、
            // 警報内容を別のリストに退避する。
            List list = lst;
            // 計測情報取得
            MeasInfoGetBO measInfoGetBO = new MeasInfoGetBO();
            measInfoGetBO.setSotiId(response.getSotiId());
            MeasInfoGetDAO measInfoGetDAO = new MeasInfoGetDAO(null);
            List measlst = (List)measInfoGetDAO.select(conn, measInfoGetBO);
            context.put(MeasInfoGetBO.MEAS_LIST_MSG_KEY, measlst);

            // 装置情報取得
            EquipInfoGetBO equipInfoGetBO = new EquipInfoGetBO();
            equipInfoGetBO.setSotiId(response.getSotiId());
            EquipInfoGetDAO equipInfoGetDAO = new EquipInfoGetDAO(null);
            List lstSOTI = (List)equipInfoGetDAO.select(conn, equipInfoGetBO);

            if (lstSOTI.size() < 1) {
                // エラー処理
                String[] messageValue = new String[]{" 装置情報取得"
                        , "監視装置ＩＤ = " + equipInfoGetBO.getSotiId()};
                writeNoDataLog(messageValue);
                return;
            }
            EquipInfoGetBO itemSOTI = (EquipInfoGetBO)lstSOTI.get(0);
            context.put(EquipInfoGetBO.MESSAGE_KEY, itemSOTI);

            AlarmInfoList alarmInfoList = new AlarmInfoList();
            MeasValAlarmInfoList measValAlarmInfoList = new MeasValAlarmInfoList();

            List detail = response.getDetail();
            InfoResponseDetailBO rowdetail = (InfoResponseDetailBO)detail.get(0);
            if (MHH.isDebug()) {
                MHH.debug("|" + FUNCTION_NAME + "           | 受信・1件目 >>>" + rowdetail.toString());
            }

            // 警報情報電文（Ｔｒａｐ）の編集
            if (rowdetail.getPduType().equals(PduTypeConstants.TRAP)) {
                boolean trapFlg = false;  // Ｔｒａｐ情報設定フラグ

                for (int i = 0; i < lst.size(); i++) {
                    AlarmContentsGetBO item = (AlarmContentsGetBO)lst.get(i);
                    if (MHH.isDebug()) {
                        MHH.debug("|" + FUNCTION_NAME + "           | Ｔｒａｐ編集 取得警報内容 >>>" + item.toString());
                    }

                    if ((item.getOid().equals(rowdetail.getEnterprize()))
                        && (item.getMibType() == MIBSbtConstants.TRAP)) {
                        if (rowdetail.getGenericTrapType().equals(TRAP_TYPE_EMTERPRISE_SPECIFIC)) {
                            if (!item.getHasseiId().equals(rowdetail.getSpecificTrapType())) {
                                continue;
                            }
                        } else {
                            if (!item.getHasseiId().equals(rowdetail.getGenericTrapType())) {
                                continue;
                            }
                        }
                        //v3_2-16,35 修正開始
                        //alarmInfoList.add(setAlarmInfo(item, MsgKind.SNMP_TRAP_KIND,
                        //        new HeHuFlg(), itemSOTI, 0, null));
                        alarmInfoList.add(setAlarmInfo(item, MsgKind.SNMP_TRAP_KIND,
                                new HeHuFlg(), itemSOTI, 0, null, conn));
                        //v3_2-16,35 修正終了
                        trapFlg = true;  // Ｔｒａｐ情報設定フラグを設定済みにします。
                        break;
                    }
                }

                if (!trapFlg) {

                    // Ｔｒａｐ情報が地気テーブルに存在しない場合は、エラーログを出力する。
                    writeWarningLog("LA00023", new String[]{response.getIpAddress(), rowdetail.getEnterprize()});
                }
            // CWK2-0005 SP 追加開始
            } else {

                // Ｔｒａｐではない場合、要求中フラグをfalseに設定
                // CWIII-0127 SI 修正行
                //CommonMemorySotiInfo comSotiInfo = comMem.get(response.getSotiId());
                CommonMemorySotiInfo comSotiInfo = comMem.get(response.getSotiId(),
                        new Integer(response.getOpcSbtCd()));
                if (MHH.isDebug()) {
                    MHH.debug("SNMP応答時共有:" + comSotiInfo);
                }
                comSotiInfo.setReqFlg(false);

            // CWK2-0005 SP 追加終了
            }

            // CWK2-0191 SI4 追加開始
            // 最後のResponseDetailに通信異常が含まれているかを確認
            rowdetail = (InfoResponseDetailBO)detail.get(detail.size() - 1);
            boolean blnCommTrbl = rowdetail.getSnmpErrorStatus().equals(SNMPErrStatConstants.ERROR);
            if (MHH.isDebug()) {
                if (blnCommTrbl) {
                    MHH.debug("SNMP装置通信異常有り[" + response.getSotiId() + "]");
                } else {
                    MHH.debug("SNMP装置通信異常なし[" + response.getSotiId() + "]");
                }
            }
            // CWK2-0191 SI4 追加終了

            // ＳＮＭＰ装置接続応答情報・取得件数分、処理を繰り返す。
            String tempSnmpID = null;
            for (int k = 0; k < detail.size(); k++) {
                rowdetail = (InfoResponseDetailBO)detail.get(k);
                if (MHH.isDebug()) {
                    MHH.debug("|" + FUNCTION_NAME + " [地気変化]| 受信・処理データR1 >>>" + rowdetail.toString());
                }

                if (tempSnmpID != null && tempSnmpID.equals(rowdetail.getSnmpId())) {
                    continue;
                } else {
                    tempSnmpID = rowdetail.getSnmpId();
                }
                // Ｔｒａｐは対象外,ＯＩＤ種別が警報のデータのみ対象
                if (rowdetail.getPduType().equals(PduTypeConstants.TRAP)
                        || !rowdetail.getOidType().equals(OIDSbtConstants.ALARM)) {
                    continue;
                }
                if ((rowdetail.getSnmpErrorStatus().equals(SNMPErrStatConstants.NOMAL))
                    || (rowdetail.getPduType().equals(PduTypeConstants.GETNEXTREQUEST)
                        && rowdetail.getSnmpErrorStatus().equals(SNMPErrStatConstants.OBJ)
                        && rowdetail.getOidValue() == null)) {
                    // 正常の場合
                    for (int i = 0; i < lst.size(); i++) {
                        AlarmContentsGetBO item = (AlarmContentsGetBO)lst.get(i);
                        if (MHH.isDebug()) {
                            MHH.debug("|" + FUNCTION_NAME + " [地気変化]| ＤＢ・警報内容データR >>>" + item.toString());
                        }

                        // 発生／復旧が０の場合は除外
                        if (item.getHaFuKbn() == HeHuFlgConstants.RESTORATION) {
                            continue;
                        }
                        escape:
                        if (item.getOid().equals(tempSnmpID)) {
                            // 共有メモリから状態を取得
                            CommonMemoryInfo commeminfo  =
                                comMem.get(item.getSotiId(), String.valueOf(item.getKeihouCd()));
                            if (MHH.isDebug()) {
                                if (commeminfo != null) {
                                    MHH.debug("|" + FUNCTION_NAME + " [地気変化]| 取得 共有メモリ >>>" + commeminfo.toString());
                                } else {
                                    MHH.debug("|" + FUNCTION_NAME + " [地気変化]| 取得 共有メモリ >>> 未取得");
                                }
                            }

                            for (int j = 0; j < detail.size(); j++) {
                                rowdetail = (InfoResponseDetailBO)detail.get(j);

                                // Ｔｒａｐは対象外,ＯＩＤ種別が警報のデータのみ対象
                                if ((rowdetail.getPduType().equals(PduTypeConstants.TRAP))
                                    || (!rowdetail.getOidType().equals(OIDSbtConstants.ALARM))) {
                                    continue;
                                }

                                if (MHH.isDebug()) {
                                    MHH.debug("|" + FUNCTION_NAME + " [地気変化]| 受信・処理データR2 >>>" + rowdetail.toString());
                                }

                                // 警報生成
                                if (item.getOid().equals(rowdetail.getSnmpId())
                                        && item.getHasseiId().equals(rowdetail.getOidValue())) {
                                    // 発生
                                    if ((commeminfo == null
                                        || commeminfo.getHefuFlg() == HeHuFlgConstants.RESTORATION)) {
                                        //v3_2-16,35 修正開始
                                        //alarmInfoList.add(setAlarmInfo(item, MsgKind.SNMP_GROUND_CHG_KIND,
                                        //    HeHuFlg.GEN, itemSOTI, 0 , null));
                                        alarmInfoList.add(setAlarmInfo(item, MsgKind.SNMP_GROUND_CHG_KIND,
                                                HeHuFlg.GEN, itemSOTI, 0 , null, conn));
                                        //v3_2-16,35 修正終了
                                        // 時間しきい値１
                                        if (item.getTm1Flg() == TM_FLG_TAISHO) {
                                            //v3_2-16,35 修正開始
                                            //alarmInfoList.add(setAlarmInfo(item, MsgKind.SNMP_GROUND_CHG_KIND,
                                            //    HeHuFlg.GEN, itemSOTI, KeihoSistCdConstants.TIME_THRHID1, null));
                                            alarmInfoList.add(setAlarmInfo(item, MsgKind.SNMP_GROUND_CHG_KIND,
                                                    HeHuFlg.GEN, itemSOTI, KeihoSistCdConstants.TIME_THRHID1, null,
                                                    conn));
                                            //v3_2-16,35 修正終了
                                        }
                                        // 時間しきい値２
                                        if (item.getTm2Flg() == TM_FLG_TAISHO) {
                                            //v3_2-16,35 修正開始
                                            //alarmInfoList.add(setAlarmInfo(item, MsgKind.SNMP_GROUND_CHG_KIND,
                                            //    HeHuFlg.GEN, itemSOTI, KeihoSistCdConstants.TIME_THRHID2, null));
                                            alarmInfoList.add(setAlarmInfo(item, MsgKind.SNMP_GROUND_CHG_KIND,
                                                    HeHuFlg.GEN, itemSOTI, KeihoSistCdConstants.TIME_THRHID2, null,
                                                    conn));
                                            //v3_2-16,35 修正終了
                                        }
                                        // 共有メモリの更新
                                        if (commeminfo == null) {
                                            commeminfo = new CommonMemoryInfo();
                                        }
                                        commeminfo.setHefuFlg(HeHuFlgConstants.GENERATING);
                                        comMem.put(item.getSotiId(),
                                                        String.valueOf(item.getKeihouCd()), commeminfo);
                                        break escape;
                                    }
                                    break escape;
                                }
                            }
                            // CWK2-0191 SI4 修正開始
                            //// 今回復旧
                            //if ((commeminfo == null)
                            //    || (commeminfo != null && commeminfo.getHefuFlg() == HeHuFlgConstants.GENERATING)) {
                            // 今回復旧
                            //    ただし、通信異常が発生していないか、
                            //    MibTypeがGETNEXTREQUESTでない場合のみ、処理を行う。
                            if ((commeminfo == null || commeminfo.getHefuFlg() == HeHuFlgConstants.GENERATING)
                                    && (!blnCommTrbl || item.getMibType() != MIBSbtConstants.GETNEXTREQUEST)) {
                            // CWK2-0191 SI4 修正終了
                                // 復旧
                                //v3_2-16,35 修正開始
                                //alarmInfoList.add(setAlarmInfo(item, MsgKind.SNMP_GROUND_CHG_KIND,
                                //               HeHuFlg.REST, itemSOTI, 0, null));
                                alarmInfoList.add(setAlarmInfo(item, MsgKind.SNMP_GROUND_CHG_KIND,
                                        HeHuFlg.REST, itemSOTI, 0, null, conn));
                                //v3_2-16,35 修正終了
                                // 時間しきい値１
                                if (item.getTm1Flg() == TM_FLG_TAISHO) {
                                    //v3_2-16,35 修正開始
                                    //alarmInfoList.add(setAlarmInfo(item, MsgKind.SNMP_GROUND_CHG_KIND,
                                    //        HeHuFlg.REST, itemSOTI, KeihoSistCdConstants.TIME_THRHID1, null));
                                    alarmInfoList.add(setAlarmInfo(item, MsgKind.SNMP_GROUND_CHG_KIND,
                                            HeHuFlg.REST, itemSOTI, KeihoSistCdConstants.TIME_THRHID1, null, conn));
                                    //v3_2-16,35 修正終了
                                }
                                // 時間しきい値２
                                if (item.getTm2Flg() == TM_FLG_TAISHO) {
                                    //v3_2-16,35 修正開始
                                    //alarmInfoList.add(setAlarmInfo(item, MsgKind.SNMP_GROUND_CHG_KIND,
                                    //        HeHuFlg.REST, itemSOTI, KeihoSistCdConstants.TIME_THRHID2, null));
                                    alarmInfoList.add(setAlarmInfo(item, MsgKind.SNMP_GROUND_CHG_KIND,
                                            HeHuFlg.REST, itemSOTI, KeihoSistCdConstants.TIME_THRHID2, null, conn));
                                    //v3_2-16,35 修正終了
                                }
                                // 共有メモリの更新
                                if (commeminfo == null) {
                                    commeminfo = new CommonMemoryInfo();
                                }

                                commeminfo.setHefuFlg(HeHuFlgConstants.RESTORATION);
                                comMem.put(item.getSotiId(), String.valueOf(item.getKeihouCd()), commeminfo);
                            }
                        }
                    }
                } else if (rowdetail.getSnmpErrorStatus().equals(SNMPErrStatConstants.ERROR)) {
                     //通信異常の場合
                    // CWIII-0127 SI 修正行
                    //CommonMemorySotiInfo comSotiInfo = comMem.get(response.getSotiId());
                    CommonMemorySotiInfo comSotiInfo = comMem.get(response.getSotiId(),
                            new Integer(response.getOpcSbtCd()));
                    // CWK2-0055S後 修正開始
                    // if (comSotiInfo == null || comSotiInfo.getCommFlg() == COMM_NOMAL) {
                    if (!COMM_ERROR.equals(comSotiInfo.getCommFlg())) {
                    // CWK2-0055S後 修正終了
                        break;
                    }
                } else {
                    // 正常、通信異常以外の場合
                    break;
                }
            }

            // 通信異常の場合
            if (rowdetail.getSnmpErrorStatus().equals(SNMPErrStatConstants.ERROR)) {
                // CWIII-0127 SI 修正行
                //CommonMemorySotiInfo comSotiInfo =
                    //comMem.get(response.getSotiId());
                CommonMemorySotiInfo comSotiInfo = comMem.get(response.getSotiId(),
                        new Integer(response.getOpcSbtCd()));
                if (MHH.isDebug()) {
                    if (comSotiInfo != null) {
                        MHH.debug("|" + FUNCTION_NAME + " [通信異常]| 取得 共有メモリ >>>" + comSotiInfo.toString());
                    } else {
                        MHH.debug("|" + FUNCTION_NAME + " [通信異常]| 取得 共有メモリ >>> 未取得");
                    }
                }
                // CWK2-0055S後 修正開始
                // if (comSotiInfo == null || comSotiInfo.getCommFlg() == COMM_NOMAL) {
                if (!COMM_ERROR.equals(comSotiInfo.getCommFlg())) {
                // CWK2-0055S後 修正終了
                    // 通信異常検索
                    CommTrblSrchBO commTrblSrchBO = new CommTrblSrchBO();
                    CommTrblSrchDAO commTrblSrchDAO = new CommTrblSrchDAO(null);
                    lst = (List)commTrblSrchDAO.select(conn, commTrblSrchBO);
                    CommTrblSrchBO item = (CommTrblSrchBO)lst.get(0);

                    //ＳＮＭＰ通信異常を編集する。
                    //v3_2-16,35 修正開始
                    //alarmInfoList.add(setAlarmInfo(null, MsgKind.SNMP_GROUND_CHG_KIND,
                    //        HeHuFlg.GEN, itemSOTI, 0, item));
                    alarmInfoList.add(setAlarmInfo(null, MsgKind.SNMP_GROUND_CHG_KIND,
                            HeHuFlg.GEN, itemSOTI, 0, item, conn));
                    //v3_2-16,35 修正終了
                }
            } else if ((rowdetail.getSnmpErrorStatus().equals(SNMPErrStatConstants.NOMAL))
                       || (rowdetail.getSnmpErrorStatus().equals(SNMPErrStatConstants.OBJ))) {

                // ＳＮＭＰ装置接続応答情報・取得件数分、処理を繰り返す。
                for (int k = 0; k < detail.size(); k++) {
                    rowdetail = (InfoResponseDetailBO)detail.get(k);
                    if (MHH.isDebug()) {
                        MHH.debug("|" + FUNCTION_NAME + "           | 受信・処理データ >>>" + rowdetail.toString());
                    }
                    String tempOid = rowdetail.getOid();
                    // Ｔｒａｐは対象外.ＯＩＤ種別が計測値のデータのみ対象
                    if (rowdetail.getPduType().equals(PduTypeConstants.TRAP)
                            || !rowdetail.getOidType().equals(OIDSbtConstants.MEASUREMENT)) {
                        continue;
                    }
                    if ((rowdetail.getSnmpErrorStatus().equals(SNMPErrStatConstants.NOMAL))
                        || (rowdetail.getSnmpErrorStatus().equals(SNMPErrStatConstants.OBJ))) {
                        // 正常の場合
                        for (int i = 0; i < measlst.size(); i++) {
                            MeasInfoGetBO item = (MeasInfoGetBO)measlst.get(i);
                            if (MHH.isDebug()) {
                                MHH.debug("|" + FUNCTION_NAME + " [計測情報]| ＤＢ・計測データ >>>" + item.toString());
                            }
                            if (item.getOid().equals(tempOid)) {
                                // 計測値情報の生成
                                // 警報情報（計測値）に設定する
                                MeasValAlarmInfoBO measValAlarmInfoBO = new MeasValAlarmInfoBO();
                                // 計測内容ＣＤ
                                measValAlarmInfoBO.setKeisokuCd(new KeisokuCd(item.getKeisokuCd()));
                                // 計測内容名称
                                measValAlarmInfoBO.setKeisokuNm(new KeisokuNm(item.getKeisokuNm()));
                                // 計測端子種別ＣＤ
                                measValAlarmInfoBO.setKeisokutansisbtCd(
                                                   new KeisokutansisbtCd(item.getKeisokutansisbtCd()));
                                // 計測単位ＣＤ
                                measValAlarmInfoBO.setKeisokutaniCd(
                                                   new KeisokutaniCd(item.getKeisokutaniCd()));
                                // 計測単位名称
                                measValAlarmInfoBO.setKeisokutaniNm(new KeisokutaniNm(item.getKeisokutaniNm()));

                                Keisoku keisokuChi = Keisoku.MEAS_IMPOSSIBLE_VAL;
                                BigDecimal bKeisoku = new BigDecimal(Keisoku.MEAS_IMPOSSIBLE_VAL.toString());
                                KeisokuErrCd keisokuErr = KeisokuErrCd.MEAS_IMPOSSIBLE;
                                CalcMeasValJudge calcMeacVal;
                                if (rowdetail.getSnmpErrorStatus().equals(SNMPErrStatConstants.NOMAL)) {
                                    calcMeacVal = new CalcMeasValJudge(rowdetail.getOidValue(),
                                                                       item.getKyokusei(),
                                                                       item.getBairitu(),
                                                                       item.getKeisokutansisbtCd());
                                    // 極性
                                    measValAlarmInfoBO.setKyokusei(calcMeacVal.getKyokuseiVal());
                                    // CWK2-0020 SI4 修正開始
                                    //// 計測値
                                    //String setKeisoku = "";
                                    //if (item.getKeisokutansisbtCd()  == KeisokuTansiSbtCdConstants.GENERAL) {
                                    //    if (calcMeacVal.getKeisoku().indexOf(STR_MINUS) < 0) {
                                    //        setKeisoku = calcMeacVal.getKeisoku();
                                    //    } else {
                                    //        if (Double.parseDouble(rowdetail.getOidValue()) < 0
                                    //                && item.getKyokusei().equals(KyokuseiConstants.PLUS)) {
                                    //            setKeisoku = calcMeacVal.getKeisoku();
                                    //        } else {
                                    //            setKeisoku = calcMeacVal.getKeisoku().substring(1);
                                    //        }
                                    //    }
                                    //} else {
                                    //    setKeisoku = calcMeacVal.getKeisoku();
                                    //}
                                    //
                                    //measValAlarmInfoBO.setKeisoku(new Keisoku(setKeisoku));
                                    //keisokuChi = measValAlarmInfoBO.getKeisoku();
                                    //bKeisoku = new BigDecimal(setKeisoku);
                                    //// 計測値エラーコード(計測値異常)
                                    //measValAlarmInfoBO.setKeisokuErrCd(calcMeacVal.getKeisokuErrCd());
                                    //keisokuErr = measValAlarmInfoBO.getKeisokuErrCd();
                                    // 計測値
                                    keisokuChi = new Keisoku(calcMeacVal.getKeisoku());
                                    measValAlarmInfoBO.setKeisoku(keisokuChi);
                                    bKeisoku = new BigDecimal(calcMeacVal.getKeisoku());
                                    // 計測値エラーコード(計測値異常)
                                    keisokuErr = calcMeacVal.getKeisokuErrCd();
                                    measValAlarmInfoBO.setKeisokuErrCd(keisokuErr);
                                    // CWK2-0020 SI4 修正終了
                                } else {
                                    // 極性
                                    measValAlarmInfoBO.setKyokusei(Kyokusei.PLUS);
                                    // 計測値
                                    measValAlarmInfoBO.setKeisoku(new Keisoku(""));
                                    // 計測値エラーコード(計測値異常)
                                    measValAlarmInfoBO.setKeisokuErrCd(KeisokuErrCd.MEAS_IMPOSSIBLE);
                                }

                                // 設定値識別
                                measValAlarmInfoBO.setSetteisbtCd(SetteisbtCd.NON_VAL);
                                // 監視装置ＩＤ（計測 ）
                                measValAlarmInfoBO.setSotiIdKeisoku(new SotiId(itemSOTI.getSotiId()));

                                measValAlarmInfoList.add(measValAlarmInfoBO);
                                if (MHH.isDebug()) {
                                    MHH.debug("|" + FUNCTION_NAME
                                              + " [計測情報]| 送信・計測値情報 >>>" + measValAlarmInfoBO.toString());
                                }

                                if (rowdetail.getSnmpErrorStatus().equals(SNMPErrStatConstants.OBJ)) {
                                    // オブジェクト存在エラーの場合、次のデータ処理に移ります。
                                    break;
                                }

                                // 共有メモリから状態を取得
                                CommonMemoryInfo commeminfo  =
                                    comMem.get(item.getSotiId(), String.valueOf(item.getKeisokuCd()));
                                if (MHH.isDebug()) {
                                    if (commeminfo != null) {
                                        MHH.debug("|" + FUNCTION_NAME
                                                  + " [計測情報]| 取得 共有メモリ >>>" + commeminfo.toString());
                                    } else {
                                        MHH.debug("|" + FUNCTION_NAME
                                                  + " [計測情報]| 取得 共有メモリ >>> 未取得");
                                    }
                                }
                                if (commeminfo == null) {
                                    commeminfo = new CommonMemoryInfo();
                                    commeminfo.setHefuFlg(HeHuFlgConstants.RESTORATION);
                                    // CWK2-0052 PT3 削除開始
                                    //commeminfo.setHzDnhefuFlg(HeHuFlgConstants.RESTORATION);
                                    //commeminfo.setHzUphefuFlg(HeHuFlgConstants.RESTORATION);
                                    //commeminfo.setKnDnhefuFlg(HeHuFlgConstants.RESTORATION);
                                    //commeminfo.setKnUphefuFlg(HeHuFlgConstants.RESTORATION);
                                    commeminfo.setHzDnhefuFlg(NullValueConstants.INT_NULL);
                                    commeminfo.setHzUphefuFlg(NullValueConstants.INT_NULL);
                                    commeminfo.setKnDnhefuFlg(NullValueConstants.INT_NULL);
                                    commeminfo.setKnUphefuFlg(NullValueConstants.INT_NULL);
                                    // CWK2-0052 PT3 削除終了
                                }

                                // 計測しきい値逸脱警報作成
                                if (keisokuErr == KeisokuErrCd.NORMAL) {
                                    if (item.getKnUpFlg() == DVAT_FLG_TAISHO) {
                                        // CWK2-0052 PT3 修正開始
                                        //if (item.getKnUpValue().doubleValue() <= bKeisoku.doubleValue()
                                        //    && commeminfo.getKnUphefuFlg() == HeHuFlgConstants.RESTORATION) {
                                        if (item.getKnUpValue().doubleValue() <= bKeisoku.doubleValue()
                                                && commeminfo.getKnUphefuFlg() != HeHuFlgConstants.GENERATING) {
                                        // CWK2-0052 PT3 修正終了
                                            // 発生
                                            //v3_2-16,35 修正開始
                                            //alarmInfoList.add(setMeasAlarmInfo(HeHuFlg.GEN, item, itemSOTI,
                                            //keisokuChi,
                                            //                           keisokuErr, KeihoSistCdConstants.MONITOR_MAX));
                                            alarmInfoList.add(setMeasAlarmInfo(HeHuFlg.GEN, item, itemSOTI, keisokuChi,
                                                    keisokuErr, KeihoSistCdConstants.MONITOR_MAX, conn));
                                            //v3_2-16,35 修正終了
                                            // 共有メモリ更新
                                            commeminfo.setKnUphefuFlg(HeHuFlgConstants.GENERATING);

                                        // CWK2-0052 PT3 修正開始
                                        //} else if (item.getKnUpValue().doubleValue() > bKeisoku.doubleValue()
                                        //            && commeminfo.getKnUphefuFlg() == HeHuFlgConstants.GENERATING) {
                                        } else if (item.getKnUpValue().doubleValue() > bKeisoku.doubleValue()
                                                    && commeminfo.getKnUphefuFlg() != HeHuFlgConstants.RESTORATION) {
                                        // CWK2-0052 PT3 修正開始
                                            // 復旧
                                            //v3_2-16,35 修正開始
                                            //alarmInfoList.add(setMeasAlarmInfo(HeHuFlg.REST, item, itemSOTI,
                                            //keisokuChi,
                                            //                           keisokuErr, KeihoSistCdConstants.MONITOR_MAX));
                                            alarmInfoList.add(setMeasAlarmInfo(HeHuFlg.REST, item, itemSOTI, keisokuChi,
                                                    keisokuErr, KeihoSistCdConstants.MONITOR_MAX, conn));
                                            //v3_2-16,35 修正終了
                                            // 共有メモリ更新
                                            commeminfo.setKnUphefuFlg(HeHuFlgConstants.RESTORATION);
                                        }
                                    // CWK2-0052 PT3 修正開始
                                    //}
                                    } else {
                                        // 監視上限しきい値対象外の場合、復旧を設定
                                        commeminfo.setKnUphefuFlg(HeHuFlgConstants.RESTORATION);
                                    }
                                    // CWK2-0052 PT3 修正終了
                                    if (item.getKnDnFlg() == DVAT_FLG_TAISHO) {
                                        // CWK2-0052 PT3 修正開始
                                        //if (item.getKnDnValue().doubleValue() >= bKeisoku.doubleValue()
                                        //    && commeminfo.getKnDnhefuFlg() == HeHuFlgConstants.RESTORATION) {
                                        if (item.getKnDnValue().doubleValue() >= bKeisoku.doubleValue()
                                                && commeminfo.getKnDnhefuFlg() != HeHuFlgConstants.GENERATING) {
                                        // CWK2-0052 PT3 修正終了
                                            // 発生
                                            //v3_2-16,35 修正開始
                                            //alarmInfoList.add(setMeasAlarmInfo(HeHuFlg.GEN, item, itemSOTI,
                                            //keisokuChi,
                                            //                           keisokuErr, KeihoSistCdConstants.MONITOR_MIN));
                                            alarmInfoList.add(setMeasAlarmInfo(HeHuFlg.GEN, item, itemSOTI, keisokuChi,
                                                    keisokuErr, KeihoSistCdConstants.MONITOR_MIN, conn));
                                            //v3_2-16,35 修正終了
                                            // 共有メモリ更新
                                            commeminfo.setKnDnhefuFlg(HeHuFlgConstants.GENERATING);
                                        // CWK2-0052 PT3 修正開始
                                        //} else if (item.getKnDnValue().doubleValue() < bKeisoku.doubleValue()
                                        //            && commeminfo.getKnDnhefuFlg() == HeHuFlgConstants.GENERATING) {
                                        } else if (item.getKnDnValue().doubleValue() < bKeisoku.doubleValue()
                                                && commeminfo.getKnDnhefuFlg() != HeHuFlgConstants.RESTORATION) {
                                        // CWK2-0052 PT3 修正終了
                                            // 復旧
                                            //v3_2-16,35 修正開始
                                            //alarmInfoList.add(setMeasAlarmInfo(HeHuFlg.REST, item, itemSOTI,
                                            //keisokuChi,
                                            //                           keisokuErr, KeihoSistCdConstants.MONITOR_MIN));
                                            alarmInfoList.add(setMeasAlarmInfo(HeHuFlg.REST, item, itemSOTI, keisokuChi,
                                                    keisokuErr, KeihoSistCdConstants.MONITOR_MIN, conn));
                                            //v3_2-16,35 修正終了
                                            // 共有メモリ更新
                                            commeminfo.setKnDnhefuFlg(HeHuFlgConstants.RESTORATION);
                                        }
                                    // CWK2-0052 PT3 修正開始
                                    //}
                                    } else {
                                        // 監視下限しきい値対象外の場合、復旧を設定
                                        commeminfo.setKnDnhefuFlg(HeHuFlgConstants.RESTORATION);
                                    }
                                    // CWK2-0052 PT3 修正終了
                                    if (item.getHzUpFlg() == DVAT_FLG_TAISHO) {
                                        // CWK2-0052 PT3 修正開始
                                        //if (item.getHzUpValue().doubleValue() <= bKeisoku.doubleValue()
                                        //    && commeminfo.getHzUphefuFlg() == HeHuFlgConstants.RESTORATION) {
                                        if (item.getHzUpValue().doubleValue() <= bKeisoku.doubleValue()
                                                && commeminfo.getHzUphefuFlg() != HeHuFlgConstants.GENERATING) {
                                        // CWK2-0052 PT3 修正終了
                                            // 発生
                                            //v3_2-16,35 修正開始
                                            //alarmInfoList.add(setMeasAlarmInfo(HeHuFlg.GEN, item, itemSOTI,
                                            //keisokuChi,
                                            //                       keisokuErr, KeihoSistCdConstants.MAINTENANCE_MAX));
                                            alarmInfoList.add(setMeasAlarmInfo(HeHuFlg.GEN, item, itemSOTI, keisokuChi,
                                                    keisokuErr, KeihoSistCdConstants.MAINTENANCE_MAX, conn));
                                            //v3_2-16,35 修正終了
                                            // 共有メモリ更新
                                            commeminfo.setHzUphefuFlg(HeHuFlgConstants.GENERATING);
                                        // CWK2-0052 PT3 修正開始
                                        //} else if (item.getHzUpValue().doubleValue() > bKeisoku.doubleValue()
                                        //            && commeminfo.getHzUphefuFlg() == HeHuFlgConstants.GENERATING) {
                                        } else if (item.getHzUpValue().doubleValue() > bKeisoku.doubleValue()
                                                && commeminfo.getHzUphefuFlg() != HeHuFlgConstants.RESTORATION) {
                                        // CWK2-0052 PT3 修正終了
                                            // 復旧
                                            //v3_2-16,35 修正開始
                                            //alarmInfoList.add(setMeasAlarmInfo(HeHuFlg.REST, item, itemSOTI,
                                            //keisokuChi,
                                            //                       keisokuErr, KeihoSistCdConstants.MAINTENANCE_MAX));
                                            alarmInfoList.add(setMeasAlarmInfo(HeHuFlg.REST, item, itemSOTI, keisokuChi,
                                                    keisokuErr, KeihoSistCdConstants.MAINTENANCE_MAX, conn));
                                            //v3_2-16,35 修正終了
                                            // 共有メモリ更新
                                            commeminfo.setHzUphefuFlg(HeHuFlgConstants.RESTORATION);
                                        }
                                    // CWK2-0052 PT3 修正開始
                                    //}
                                    } else {
                                        // 保全上限しきい値対象外の場合、復旧を設定
                                        commeminfo.setHzUphefuFlg(HeHuFlgConstants.RESTORATION);
                                    }
                                    // CWK2-0052 PT3 修正終了
                                    if (item.getHzDnFlg() == DVAT_FLG_TAISHO) {
                                        // CWK2-0052 PT3 修正開始
                                        //if (item.getHzDnValue().doubleValue() >= bKeisoku.doubleValue()
                                        //    && commeminfo.getHzDnhefuFlg() == HeHuFlgConstants.RESTORATION) {
                                        if (item.getHzDnValue().doubleValue() >= bKeisoku.doubleValue()
                                                && commeminfo.getHzDnhefuFlg() != HeHuFlgConstants.GENERATING) {
                                        // CWK2-0052 PT3 修正終了
                                            // 発生
                                            //v3_2-16,35 修正開始
                                            //alarmInfoList.add(setMeasAlarmInfo(HeHuFlg.GEN, item, itemSOTI,
                                            //keisokuChi,
                                            //                       keisokuErr, KeihoSistCdConstants.MAINTENANCE_MIN));
                                            alarmInfoList.add(setMeasAlarmInfo(HeHuFlg.GEN, item, itemSOTI, keisokuChi,
                                                    keisokuErr, KeihoSistCdConstants.MAINTENANCE_MIN, conn));
                                            //v3_2-16,35 修正終了
                                            // 共有メモリ更新
                                            commeminfo.setHzDnhefuFlg(HeHuFlgConstants.GENERATING);
                                        // CWK2-0052 PT3 修正開始
                                        //} else if (item.getHzDnValue().doubleValue() < bKeisoku.doubleValue()
                                        //            && commeminfo.getHzDnhefuFlg() == HeHuFlgConstants.GENERATING) {
                                        } else if (item.getHzDnValue().doubleValue() < bKeisoku.doubleValue()
                                                && commeminfo.getHzDnhefuFlg() != HeHuFlgConstants.RESTORATION) {
                                        // CWK2-0052 PT3 修正開始
                                            // 復旧
                                            //v3_2-16,35 修正開始
                                            //alarmInfoList.add(setMeasAlarmInfo(HeHuFlg.REST, item, itemSOTI,
                                            //keisokuChi,
                                            //                       keisokuErr, KeihoSistCdConstants.MAINTENANCE_MIN));
                                            alarmInfoList.add(setMeasAlarmInfo(HeHuFlg.REST, item, itemSOTI, keisokuChi,
                                                    keisokuErr, KeihoSistCdConstants.MAINTENANCE_MIN, conn));
                                            //v3_2-16,35 修正終了
                                            // 共有メモリ更新
                                            commeminfo.setHzDnhefuFlg(HeHuFlgConstants.RESTORATION);
                                        }
                                    // CWK2-0052 PT3 修正開始
                                    //}
                                    } else {
                                        // 保全下限しきい値対象外の場合、復旧を設定
                                        commeminfo.setHzDnhefuFlg(HeHuFlgConstants.RESTORATION);
                                    }
                                    if (MHH.isDebug()) {
                                        MHH.debug("|" + FUNCTION_NAME
                                                + " [計測情報]| 共有メモリ設定 >>>" + commeminfo.toString());
                                    }
                                    // CWK2-0052 PT3 修正終了
                                    // 共有メモリ更新
                                    comMem.put(item.getSotiId(), String.valueOf(item.getKeisokuCd()), commeminfo);
                                    break;
                                }
                            }
                        }
                    } else if (rowdetail.getSnmpErrorStatus().equals(SNMPErrStatConstants.ERROR)) {

                        //通信異常の場合
                        // CWIII-0127 SI 修正行
                        //CommonMemorySotiInfo comSotiInfo =
                            //comMem.get(response.getSotiId());
                        CommonMemorySotiInfo comSotiInfo =
                                comMem.get(response.getSotiId(),
                                        new Integer(response.getOpcSbtCd()));
                        if (MHH.isDebug()) {
                            if (comSotiInfo != null) {
                                MHH.debug("|" + FUNCTION_NAME + " [通信異常]| 取得 共有メモリ >>>" + comSotiInfo.toString());
                            } else {
                                MHH.debug("|" + FUNCTION_NAME + " [通信異常]| 取得 共有メモリ >>> 未取得");
                            }
                        }
                        // CWK2-0055S後 修正開始
                        // if (comSotiInfo == null || comSotiInfo.getCommFlg() == COMM_NOMAL) {
                        if (!COMM_ERROR.equals(comSotiInfo.getCommFlg())) {
                        // CWK2-0055S後 修正終了
                            // 通信異常検索
                            CommTrblSrchBO commTrblSrchBO = new CommTrblSrchBO();
                            CommTrblSrchDAO commTrblSrchDAO = new CommTrblSrchDAO(null);
                            lst = (List)commTrblSrchDAO.select(conn, commTrblSrchBO);

                            //ＳＮＭＰ通信異常を編集する。
                            //v3_2-16,35 修正開始
                            //alarmInfoList.add(setAlarmInfo(null, MsgKind.SNMP_GROUND_CHG_KIND,
                            //           HeHuFlg.GEN, itemSOTI, 0, commTrblSrchBO));
                            alarmInfoList.add(setAlarmInfo(null, MsgKind.SNMP_GROUND_CHG_KIND,
                                    HeHuFlg.GEN, itemSOTI, 0, commTrblSrchBO, conn));
                            //v3_2-16,35 修正終了
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }

            if (!rowdetail.getSnmpErrorStatus().equals(SNMPErrStatConstants.NOMAL)
                 && !rowdetail.getSnmpErrorStatus().equals(SNMPErrStatConstants.ERROR)) {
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
            }

            // 通信異常復旧電文送信
            // ＳＮＭＰ装置接続応答情報・取得件数分、処理を繰り返す。
            for (int k = 0; k < detail.size(); k++) {
                rowdetail = (InfoResponseDetailBO)detail.get(k);
                // CWIII-0127 SI 修正行
                //CommonMemorySotiInfo comSotiInfo =
                    //comMem.get(response.getSotiId());
                CommonMemorySotiInfo comSotiInfo = comMem.get(response.getSotiId(),
                        new Integer(response.getOpcSbtCd()));

                if (MHH.isDebug()) {
                    MHH.debug("|" + FUNCTION_NAME + " [通信復旧]| 処理データ >>>" + rowdetail.toString());
                    if (comSotiInfo != null) {
                        MHH.debug("|" + FUNCTION_NAME + " [通信復旧]| 取得 共有メモリ >>>" + comSotiInfo.toString());
                    } else {
                        MHH.debug("|" + FUNCTION_NAME + " [通信復旧]| 取得 共有メモリ >>> 未取得");
                    }
                }
                // CWK2-0055S後 追加開始
                if (comSotiInfo == null) {
                    comSotiInfo = new CommonMemorySotiInfo();
                }
                // CWK2-0055S後 追加終了
                // CWK2-0055S後 修正開始
                // if (rowdetail.getSnmpErrorStatus() != null
                //         && rowdetail.getSnmpErrorStatus().equals(SNMPErrStatConstants.ERROR)
                //             && (comSotiInfo == null || comSotiInfo.getCommFlg() == COMM_NOMAL)) {
                if (rowdetail.getSnmpErrorStatus() != null
                        && rowdetail.getSnmpErrorStatus().equals(SNMPErrStatConstants.ERROR)
                            && (!COMM_ERROR.equals(comSotiInfo.getCommFlg()))) {
                // CWK2-0055S後 修正終了
                    if (MHH.isDebug()) {
                        MHH.debug("|" + FUNCTION_NAME + " [通信復旧]| 共有メモリを通信異常に更新");
                    }

                    // 共有メモリの通信異常に更新
                    // CWK2-0055S後 削除開始
                    // if (comSotiInfo == null) {
                    //     comSotiInfo = new CommonMemorySotiInfo();
                    // }
                    // CWK2-0055S後 削除終了
                    comSotiInfo.setCommFlg(COMM_ERROR);
                    // CWIII-0127 SI 修正行
                    //comMem.put(response.getSotiId(), comSotiInfo);
                    comMem.put(response.getSotiId(), new Integer(response.getOpcSbtCd()),
                            comSotiInfo);
                    break;
                }

                // CWK2-0055S後 修正開始
                // if ((rowdetail.getSnmpErrorStatus() == null
                //         || rowdetail.getSnmpErrorStatus().equals(SNMPErrStatConstants.NOMAL)
                //         || rowdetail.getSnmpErrorStatus().equals(SNMPErrStatConstants.OBJ))
                //             && (comSotiInfo == null || comSotiInfo.getCommFlg() == COMM_ERROR)) {
                if ((rowdetail.getSnmpErrorStatus() == null
                        || rowdetail.getSnmpErrorStatus().equals(SNMPErrStatConstants.NOMAL)
                        || rowdetail.getSnmpErrorStatus().equals(SNMPErrStatConstants.OBJ))
                            && (!COMM_NOMAL.equals(comSotiInfo.getCommFlg()))) {
                    if (MHH.isDebug()) {
                        MHH.debug("★通信処理結果：" + comSotiInfo.getCommFlg());
                        if (comSotiInfo.getCommFlg() == null) {
                            MHH.debug("★初期起動なので、復旧電文送信処理開始");
                        }
                    }
                // CWK2-0055S後 修正終了
                    if (MHH.isDebug()) {
                        MHH.debug("|" + FUNCTION_NAME + " [通信復旧]| 通信異常 復旧電文送信処理");
                    }
                    // 通信異常検索
                    CommTrblSrchBO commTrblSrchBO = new CommTrblSrchBO();
                    CommTrblSrchDAO commTrblSrchDAO = new CommTrblSrchDAO(null);
                    lst = (List)commTrblSrchDAO.select(conn, commTrblSrchBO);
                    CommTrblSrchBO item = (CommTrblSrchBO)lst.get(0);

                    AlarmInfoList alarmInfoCommTrablList = new AlarmInfoList();
                    //ＳＮＭＰ通信異常を編集する。
                    //v3_2-16,35 修正開始
                    //alarmInfoCommTrablList.add(setAlarmInfo(null, MsgKind.SNMP_GROUND_CHG_KIND,
                    //           HeHuFlg.REST, itemSOTI, 0, item));
                    alarmInfoCommTrablList.add(setAlarmInfo(null, MsgKind.SNMP_GROUND_CHG_KIND,
                            HeHuFlg.REST, itemSOTI, 0, item, conn));
                    //v3_2-16,35 修正終了

                    // CWK2-0055S後 削除開始
                    // if (comSotiInfo == null) {
                    //     comSotiInfo = new CommonMemorySotiInfo();
                    // }
                    // CWK2-0055S後 削除終了
                    comSotiInfo.setCommFlg(COMM_NOMAL);
                    // CWIII-0127 SI 修正行
                    //comMem.put(response.getSotiId(), comSotiInfo);
                    comMem.put(response.getSotiId(), new Integer(response.getOpcSbtCd()),
                            comSotiInfo);

                    // 警報電文生成
                    MsgAlarmInfoBO msgAlarmInfo = new MsgAlarmInfoBO();

                    msgAlarmInfo.setMsgKind(MsgKind.SNMP_GROUND_CHG_KIND);      // 電文種別
                    SimpleDateFormat sdf    = new SimpleDateFormat("yyyyMMddHHmmss");
                    msgAlarmInfo.setClockInfo(new ClockInfo(sdf.format(response.getLastGetTime())));  // 時計情報

                    // 電文共通ヘッダの設定
                    msgAlarmInfo.setEisMessageId(new EisMessageId(MessageIdConstants.GROUND));
                    msgAlarmInfo.setOpcSbtCd(new OpcSbtCd(response.getOpcSbtCd()));
                    msgAlarmInfo.setSenderFunctionName(new SenderFunctionName(FunctionConstants.SNMP_COLLECT_NM));
                    msgAlarmInfo.setSenderFunctionId(new SenderFunctionId(FunctionConstants.SNMP_COLLECT_ID));

                    if (alarmInfoCommTrablList != null) {
                        msgAlarmInfo.setAlarmInfoList(alarmInfoCommTrablList); // 警報情報リスト
                    }
                    // 電文送信を行う。
                    if (MHH.isDebug()) {
                        MHH.debug("|" + FUNCTION_NAME + "           | 送信電文 >>>" + msgAlarmInfo.toString());
                    }
                    context.put(SendMessageKeyConstants.SEND_MSG_KEY, msgAlarmInfo);
                    IBusinessComponent snmpMonitoringSendBC = new SNMPMonitoringSendBC(context);
                    snmpMonitoringSendBC.action();
                    break;
                }
            }

            // III-V1-5-8 追加行
            if(isSendMessage(alarmInfoList, list, detail, comMem)) {
                // 計測値情報を設定する。
    
                //警報情報(計測値)リストのソート
                if (measValAlarmInfoList != null && measValAlarmInfoList.size() >= 0) {
                    CompareMeasValAlarmInfo compareMeas = new CompareMeasValAlarmInfo();
                    measValAlarmInfoList.sort(measValAlarmInfoList, compareMeas);
                }
                // 警報電文生成
                MsgAlarmInfoBO msgAlarmInfo = new MsgAlarmInfoBO();
    
                msgAlarmInfo.setMsgKind(MsgKind.SNMP_GROUND_CHG_KIND);      // 電文種別
                SimpleDateFormat sdf    = new SimpleDateFormat("yyyyMMddHHmmss");
                msgAlarmInfo.setClockInfo(new ClockInfo(sdf.format(response.getLastGetTime())));  // 時計情報
                // 電文共通ヘッダの設定
                msgAlarmInfo.setEisMessageId(new EisMessageId(MessageIdConstants.GROUND));                     // 電文ＩＤ
                msgAlarmInfo.setOpcSbtCd(new OpcSbtCd(response.getOpcSbtCd()));                                // 東西ＯＰＣ識別ＣＤ
                msgAlarmInfo.setSenderFunctionName(new SenderFunctionName(FunctionConstants.SNMP_COLLECT_NM)); // 送信元機能名
                msgAlarmInfo.setSenderFunctionId(new SenderFunctionId(FunctionConstants.SNMP_COLLECT_ID));     // 送信元機能ID
    
                if (alarmInfoList != null) {
                    msgAlarmInfo.setAlarmInfoList(alarmInfoList); // 警報情報リスト
                }
                if (measValAlarmInfoList != null) {
                    msgAlarmInfo.setMeasValAlarmInfoList(measValAlarmInfoList);  // 警報情報(計測値)リスト
                }
    
                if (alarmInfoList != null && alarmInfoList.size() > 0) {
                    if (MHH.isDebug()) {
                        MHH.debug("|" + FUNCTION_NAME + "           | 送信電文 >>>" + msgAlarmInfo.toString());
                    }
    
                    // 電文送信依頼を行う。
                    context.put(SendMessageKeyConstants.SEND_MSG_KEY, msgAlarmInfo);
                    IBusinessComponent snmpMonitoringSendBC = new SNMPMonitoringSendBC(context);
                    snmpMonitoringSendBC.action();
                }
            //III-V1-5-8 追加開始
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("|" + FUNCTION_NAME
                            + "| Ｔｒａｐ警報以外の警報がないため、電文送信せず、処理終了。");
                }
                return;
            }
            // III-V1-5-8 追加終了

            if (MHH.isDebug()) {
                MHH.debug("|" + FUNCTION_NAME + "| 処理終了");
            }

        } catch (SQLException e) {
             throw new BusinessComponentException(e.getMessage(), e);
        }

    }

    /**
     * <p>[概 要] 警報情報（地気）を返します。</p>
     * <p>[詳 細] 警報内容取得情報、装置情報取得情報を基に警報情報（地気）を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2008/01/11 李 哲換 v3_2-16,35 変更。</p>
     * @param groundBo              警報内容取得情報
     * @param msgKind               電文種別
     * @param heHuFlg               発生・復旧フラグ
     * @param equipBo               装置情報取得情報
     * @param keihoSistCd           警報識別ＣＤ
     * @param commTrblBo            通信異常情報
     * @param conn コネクション
     * @return 警報情報（地気）
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    //private GroundAlarmInfoBO setAlarmInfo(
    //                    AlarmContentsGetBO groundBo,
    //                    MsgKind msgKind,
    //                    HeHuFlg heHuFlg,
    //                    EquipInfoGetBO equipBo,
    //                    int keihoSistCd,
    //                    CommTrblSrchBO commTrblBo) {
    private GroundAlarmInfoBO setAlarmInfo(
            AlarmContentsGetBO groundBo,
            MsgKind msgKind,
            HeHuFlg heHuFlg,
            EquipInfoGetBO equipBo,
            int keihoSistCd,
            CommTrblSrchBO commTrblBo,
            DBConnection conn
    ) throws BusinessComponentException {
        GroundAlarmInfoBO alarmBo = new GroundAlarmInfoBO();

        // 検索情報より警報電文に設定
        // 電文種別
        alarmBo.setMsgKind(msgKind);
        // 警報情報設定
        if (commTrblBo != null) {
            // 警報内容ＣＤ
            alarmBo.setKeihouCd(new KeihouCd(commTrblBo.getTushinCd()));
            // 警報内容名称
            alarmBo.setKeihouNm(new KeihouNm(commTrblBo.getTushinNm()));
            // 警報種別ＣＤ
            alarmBo.setKeihouSbtCd(new KeihouSbtCd(commTrblBo.getKeihousbtCd()));
            // 警報種別名称
            alarmBo.setKeihouSbtNm(new KeihouSbtNm(commTrblBo.getKeihousbtNm()));
        } else {
            // 警報内容ＣＤ
            alarmBo.setKeihouCd(new KeihouCd(groundBo.getKeihouCd()));
            // 警報内容名称
            alarmBo.setKeihouNm(new KeihouNm(groundBo.getKeihouNm()));
            // 警報種別ＣＤ
            alarmBo.setKeihouSbtCd(new KeihouSbtCd(groundBo.getKeihousbtCd()));
            // 警報種別名称
            alarmBo.setKeihouSbtNm(new KeihouSbtNm(groundBo.getKeihousbtNmA()));
        }

        // Ｔｒａｐ情報設定
        if (msgKind == MsgKind.SNMP_TRAP_KIND && commTrblBo == null) {

            if (MHH.isDebug()) {
                MHH.debug("|" + FUNCTION_NAME + "           |[setAlarmInfo] Ｔｒａｐ情報編集");
            }

            // 該当データあり
            // 地気ＩＤ
            alarmBo.setChikiId(new ChikiId(groundBo.getChikiId()));
            // 地気端子種別ＣＤ
            alarmBo.setTikitansiSbtCd(new TikitansiSbtCd((short)TikiTansiSbtCdConstants.GENERAL));
            //v3_2-35 修正開始
            // 対応分類ＣＤ
            //alarmBo.setTaioubunruiCd(new TaioubunruiCd(groundBo.getTaioubunruiCd()));
            alarmBo.setTaioubunruiCd(TaioubunruiCd.NULL);
            // 対応分類名称
            //alarmBo.setTaioubunruiNm(new TaioubunruiNm(groundBo.getTaioubunruiNmA()));
            alarmBo.setTaioubunruiNm(TaioubunruiNm.NULL);
            //v3_2-35 修正終了
            // 停電マスクフラグ
            alarmBo.setTidenMskFlg(new TidenMskFlg((byte)TidenMskFlgConstants.FLG_NOT_TARGET));
            // 警報マスクフラグ
            alarmBo.setKeihoMskFlg(new KeihoMskFlg((byte)KeihoMskFlgConstants.OUT));
            // 自動配信対象フラグ
            alarmBo.setAutoDevFlg(AutoDevFlg.NONTARGET);
            // 自動対応管理フラグ
            alarmBo.setAutoTaioFlg(AutoTaioFlg.NON_CORRESPOND);
            // マクロ警報対象フラグ
            alarmBo.setMacroFlg(MacroFlg.NON_TARGET);
            // 警報日時識別
            alarmBo.setKeihodtSbt(KeihodtSbt.CHG);
            // 警報識別ＣＤ
            alarmBo.setKeihoSibtCd(KeihoSibtCd.GROUND);
            // 警報識別詳細ＣＤ
            alarmBo.setKeihoSistCd(KeihoSistCd.NON_SETUP);

        } else if (msgKind == MsgKind.SNMP_GROUND_CHG_KIND && commTrblBo == null && keihoSistCd == 0) {
            if (MHH.isDebug()) {
                MHH.debug("|" + FUNCTION_NAME + "           |[setAlarmInfo] 地気変化編集");
            }

            // 発生・復旧フラグ
            alarmBo.setHeHuFlg(heHuFlg);
            // 地気ＩＤ
            alarmBo.setChikiId(new ChikiId(groundBo.getChikiId()));
            // 警報種別ＣＤ
            alarmBo.setKeihouSbtCd(new KeihouSbtCd(groundBo.getKeihousbtCd()));
            // 警報種別名称
            alarmBo.setKeihouSbtNm(new KeihouSbtNm(groundBo.getKeihousbtNmA()));
            // 地気端子種別ＣＤ
            alarmBo.setTikitansiSbtCd(new TikitansiSbtCd(groundBo.getTikitansisbtCd()));
            //v3_2-35 削除開始
            // 対応分類ＣＤ
            //alarmBo.setTaioubunruiCd(new TaioubunruiCd(groundBo.getTaioubunruiCd()));
            // 対応分類名称
            //alarmBo.setTaioubunruiNm(new TaioubunruiNm(groundBo.getTaioubunruiNmA()));
            //v3_2-35 削除終了
            // 停電マスクフラグ
            alarmBo.setTidenMskFlg(new TidenMskFlg(groundBo.getTidenmskFlg()));
            // 警報マスクフラグ
            alarmBo.setKeihoMskFlg(new KeihoMskFlg(groundBo.getKeihoMskFlg()));
            // 自動配信対象フラグ
            alarmBo.setAutoDevFlg(new AutoDevFlg(groundBo.getAutoDelivFlg()));
            //v3_2-16 削除行
            // 自動対応管理フラグ
            //alarmBo.setAutoTaioFlg(new AutoTaioFlg(groundBo.getAutoTaioFlg()));
            // マクロ警報対象フラグ
            alarmBo.setMacroFlg(new MacroFlg(groundBo.getMacroFlg()));
            // 警報日時識別
            alarmBo.setKeihodtSbt(KeihodtSbt.CHG);
            // 警報識別ＣＤ
            alarmBo.setKeihoSibtCd(KeihoSibtCd.GROUND);
            // 警報識別詳細ＣＤ
            alarmBo.setKeihoSistCd(KeihoSistCd.NON_SETUP);

            // 時間しきい値情報設定
        } else if (msgKind == MsgKind.SNMP_GROUND_CHG_KIND && commTrblBo == null) {
            // 発生・復旧フラグ
            alarmBo.setHeHuFlg(heHuFlg);
            // 地気ＩＤ
            alarmBo.setChikiId(new ChikiId(groundBo.getChikiId()));
            // 地気端子種別ＣＤ
            alarmBo.setTikitansiSbtCd(new TikitansiSbtCd(groundBo.getTikitansisbtCd()));
            // CWK2-0085 SI4 削除開始
            //// 停電マスクフラグ
            //alarmBo.setTidenMskFlg(new TidenMskFlg(groundBo.getTidenmskFlg()));
            //// 警報マスクフラグ
            //alarmBo.setKeihoMskFlg(new KeihoMskFlg(groundBo.getKeihoMskFlg()));
            //// 自動配信対象フラグ
            //alarmBo.setAutoDevFlg(new AutoDevFlg(groundBo.getAutoDelivFlg()));
            //// 自動対応管理フラグ
            //alarmBo.setAutoTaioFlg(new AutoTaioFlg(groundBo.getAutoTaioFlg()));
            //// マクロ警報対象フラグ
            //alarmBo.setMacroFlg(new MacroFlg(groundBo.getMacroFlg()));
            // CWK2-0085 SI4 削除終了
            // 警報日時識別
            alarmBo.setKeihodtSbt(KeihodtSbt.CHG);
            // 警報識別ＣＤ
            alarmBo.setKeihoSibtCd(KeihoSibtCd.TIME_THRHLD);
            if (keihoSistCd == KeihoSistCdConstants.TIME_THRHID1) {
                if (MHH.isDebug()) {
                    MHH.debug("|" + FUNCTION_NAME + "           |[setAlarmInfo] 時間しきい値１編集");
                }

                // 警報種別ＣＤ
                alarmBo.setKeihouSbtCd(new KeihouSbtCd(groundBo.getTm1KhsbtCd()));
                // 警報種別名称
                alarmBo.setKeihouSbtNm(new KeihouSbtNm(groundBo.getKeihousbtNmB()));
                //v3_2-35 削除開始
                // 対応分類ＣＤ
                //alarmBo.setTaioubunruiCd(new TaioubunruiCd(groundBo.getTm1ThbriCd()));
                // 対応分類名称
                //alarmBo.setTaioubunruiNm(new TaioubunruiNm(groundBo.getTaioubunruiNmB()));
                //v3_2-35 削除終了
                // 警報識別詳細ＣＤ
                alarmBo.setKeihoSistCd(KeihoSistCd.TIME_THRHLD_1);
                // 時間しきい値設定値１
                alarmBo.setTmValue1(new TmValue(groundBo.getTm1Value()));

                // 時間しきい値設定値２
                if (groundBo.getTm2Flg() == TM_FLG_TAISHO) {
                    alarmBo.setTmValue2(new TmValue(groundBo.getTm2Value()));
                }
                // CWK2-0085 SI4 追加開始
                // 停電マスクフラグ
                alarmBo.setTidenMskFlg(new TidenMskFlg(groundBo.getTm1TmaskFlg()));
                // 警報マスクフラグ
                alarmBo.setKeihoMskFlg(new KeihoMskFlg(groundBo.getTm1MaskFlg()));
                // 自動配信対象フラグ
                alarmBo.setAutoDevFlg(new AutoDevFlg(groundBo.getTm1DelivFlg()));
                //v3_2-16 削除行
                // 自動対応管理フラグ
                //alarmBo.setAutoTaioFlg(new AutoTaioFlg(groundBo.getTm1TaioFlg()));
                // マクロ警報対象フラグ
                alarmBo.setMacroFlg(new MacroFlg(groundBo.getTm1MacroFlg()));
                // CWK2-0085 SI4 追加終了
            } else if (keihoSistCd == KeihoSistCdConstants.TIME_THRHID2) {
                if (MHH.isDebug()) {
                    MHH.debug("|" + FUNCTION_NAME + "           |[setAlarmInfo] 時間しきい値２編集");
                }

                // 警報種別ＣＤ
                alarmBo.setKeihouSbtCd(new KeihouSbtCd(groundBo.getTm2KhsbtCd()));
                // 警報種別名称
                alarmBo.setKeihouSbtNm(new KeihouSbtNm(groundBo.getKeihousbtNmC()));
                //v3_2-35 削除開始
                // 対応分類ＣＤ
                //alarmBo.setTaioubunruiCd(new TaioubunruiCd(groundBo.getTm2ThbriCd()));
                // 対応分類名称
                //alarmBo.setTaioubunruiNm(new TaioubunruiNm(groundBo.getTaioubunruiNmC()));
                //v3_2-35 削除終了
                // 警報識別詳細ＣＤ
                alarmBo.setKeihoSistCd(KeihoSistCd.TIME_THRHLD_2);
                // 時間しきい値設定値１
                if (groundBo.getTm1Flg() == TM_FLG_TAISHO) {
                    alarmBo.setTmValue1(new TmValue(groundBo.getTm1Value()));
                }
                // 時間しきい値設定値２
                alarmBo.setTmValue2(new TmValue(groundBo.getTm2Value()));
                // CWK2-0085 SI4 追加開始
                // 停電マスクフラグ
                alarmBo.setTidenMskFlg(new TidenMskFlg(groundBo.getTm2TmaskFlg()));
                // 警報マスクフラグ
                alarmBo.setKeihoMskFlg(new KeihoMskFlg(groundBo.getTm2MaskFlg()));
                // 自動配信対象フラグ
                alarmBo.setAutoDevFlg(new AutoDevFlg(groundBo.getTm2DelivFlg()));
                //v3_2-16 削除行
                // 自動対応管理フラグ
                //alarmBo.setAutoTaioFlg(new AutoTaioFlg(groundBo.getTm2TaioFlg()));
                // マクロ警報対象フラグ
                alarmBo.setMacroFlg(new MacroFlg(groundBo.getTm2MacroFlg()));
                // CWK2-0085 SI4 追加終了
            }

            // ＳＮＭＰ通信異常
        } else if (commTrblBo != null) {
            if (MHH.isDebug()) {
                MHH.debug("|" + FUNCTION_NAME + "           |[setAlarmInfo] ＳＮＭＰ通信異常編集");
            }

            // 発生・復旧フラグ
            alarmBo.setHeHuFlg(heHuFlg);
            // 通信異常ＣＤ
            alarmBo.setKeihouCd(new KeihouCd(commTrblBo.getTushinCd()));
            // 通信異常名称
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
            alarmBo.setTidenMskFlg(new TidenMskFlg(commTrblBo.getTidenmskFlg()));
            // 警報マスクフラグ
            alarmBo.setKeihoMskFlg(new KeihoMskFlg(commTrblBo.getKeihoMskFlg()));
            // 自動配信対象フラグ
            alarmBo.setAutoDevFlg(AutoDevFlg.NONTARGET);
            //v3_2-16 削除行
            // 自動対応管理フラグ
            //alarmBo.setAutoTaioFlg(AutoTaioFlg.NON_CORRESPOND);
            // マクロ警報対象フラグ
            alarmBo.setMacroFlg(MacroFlg.NON_TARGET);
        }
        //Ｍ系・簡易ＲＥ識別フラグ
        alarmBo.setMbFlg(MbFlg.MKEI);


        // 監視装置情報設定
        // ビルＩＤ
        alarmBo.setBillId(new BillId(equipBo.getBillId()));
        // ビル履歴ＩＤ
        alarmBo.setBillRid(new BillRid(equipBo.getBillRid()));
        // ビルランクＣＤ
        alarmBo.setBlrankCd(new BlrankCd(equipBo.getBlrankCd()));
        // 資産管理会社履歴ＩＤ（ビル）
        alarmBo.setSisnkaiBkRid(new SisnkaiRid(equipBo.getSisnkaiRidB()));
        // ブロック支店ＣＤ
        alarmBo.setSitenCd(new SitenCd(equipBo.getSitenCd()));
        // ブロック支店履歴ＩＤ
        alarmBo.setSitenRid(new SitenRid(equipBo.getSitenRid()));
        // 監視装置ＩＤ
        alarmBo.setSotiId(new SotiId(equipBo.getSotiId()));
        // 監視装置履歴ＩＤ
        alarmBo.setKsouchiRid(new KsouchiRid(equipBo.getKsouchiRid()));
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
        alarmBo.setSisnkaiSoRid(new SisnkaiRid(equipBo.getSisnkaiRidA()));
        // 資産管理事業本部ＣＤ
        alarmBo.setSisnjghbCd(new SisnjghbCd(equipBo.getSisnjghbCd()));
        // 資産管理事業部ＣＤ
        alarmBo.setSisnjgbuCd(new SisnjgbuCd(equipBo.getSisnjgbuCd()));
        // 資産管理事業所ＣＤ
        alarmBo.setSisnjgshCd(new SisnjgshCd(equipBo.getSisnjgshCd()));
        // 資産管理事業所履歴ＩＤ
        alarmBo.setSisnjgshRid(new SisnjgshRid(equipBo.getSisnjgshRid()));
        // 新設中試験モードフラグ
        alarmBo.setSinsetuFlg(new SinsetuFlg(equipBo.getSinsetuFlg()));
        // ユニット数
        alarmBo.setUnitSu(new UnitSu(equipBo.getUnitSu()));

        // v3_2-16 追加開始
        // Ｔｒａｐ以外の場合、[v3_2-16]、[v3_2-35]より編集する
        if (!(msgKind.isSnmpTrap() && commTrblBo == null)) {

            //自動対応管理フラグを設定する。
            if (heHuFlg.isRest() || (alarmBo.getKeihouSbtCd().isUS()
                    && !alarmBo.getKeihoSistCd().isPreserveMaxThrhld()
                    && !alarmBo.getKeihoSistCd().isPreserveMinThrhld())) {
                //  自動対応管理フラグ０（自動発行対象外）を設定
                alarmBo.setAutoTaioFlg(AutoTaioFlg.NON_CORRESPOND);
            } else {

                // 対応自動発行条件要否検索のパラメータ用BO
                SupportAutoIssueSelectInputBO supportAutoIssueSelectInputBO = new SupportAutoIssueSelectInputBO();

                //警報種別CD
                supportAutoIssueSelectInputBO.setKeihousbtCdw(alarmBo.getKeihouSbtCd().getValue());
                //警報識別CD
                supportAutoIssueSelectInputBO.setKeihoSibtCdw(alarmBo.getKeihoSibtCd().getValue());
                //警報識別詳細CD
                supportAutoIssueSelectInputBO.setKeihoSistCdw(alarmBo.getKeihoSistCd().getValue());

                // 対応自動発行条件要否検索処理
                SupportAutoIssueSelectDAO supportAutoIssueSelectDAO = new SupportAutoIssueSelectDAO(null);

                List dbSupportAutoIssueSelectList;

                try {
                    // 対応自動発行条件要否検索クラスの実行
                    dbSupportAutoIssueSelectList = (List)supportAutoIssueSelectDAO
                        .select(conn, supportAutoIssueSelectInputBO);
                } catch (SQLException e) {
                    throw new BusinessComponentException(e.getMessage(), e);
                }

                if (((Integer)dbSupportAutoIssueSelectList.get(0)).intValue() > 0) {
                    // 自動対応管理フラグ１（自動発行対象）を設定
                    alarmBo.setAutoTaioFlg(AutoTaioFlg.AUTO_CORRESPOND);
                } else {
                    // 自動対応管理フラグ０（自動発行対象外）を設定
                    alarmBo.setAutoTaioFlg(AutoTaioFlg.NON_CORRESPOND);
                }
            }

            // v3_2-16 追加終了

            // v3_2-35 追加開始
            /*
             * 対応分類ＣＤ、対応分類名称を取得し、警報電文に設定する。（v3_2-35）
             */
            // 対応分類情報検索のパラメータ用BO
            SupportInfoSelectInputBO supportInfoSelectInputBO = new SupportInfoSelectInputBO();
            //監視装置ID
            supportInfoSelectInputBO.setSotiId(equipBo.getSotiId());
            //資産管理会社CD(ビル)
            supportInfoSelectInputBO.setSisnkaiBillCd(equipBo.getSisnkaiBillCd());
            //資産管理会社CD(装置)
            supportInfoSelectInputBO.setSisnkaiSotCdw(equipBo.getSisnkaiCd());
            //ビルID
            supportInfoSelectInputBO.setBillIdw(equipBo.getBillId());
            //警報種別CD
            supportInfoSelectInputBO.setKeihousbtCdw(alarmBo.getKeihouSbtCd().getValue());
            //警報内容CD
            supportInfoSelectInputBO.setKeihouCdw(alarmBo.getKeihouCd().getValue());
            //警報識別CD
            supportInfoSelectInputBO.setKeihoSibtCdw(alarmBo.getKeihoSibtCd().getValue());
            //警報識別詳細CD
            supportInfoSelectInputBO.setKeihoSistCdw(alarmBo.getKeihoSistCd().getValue());

            // 対応分類情報検索処理
            SupportInfoMonitorSelectDAO supportInfoMonitorSelectDAO = new SupportInfoMonitorSelectDAO(null);

            List dbSupportInfoMonitorSelectList;

            try {
                // 対応分類情報検索クラスの実行
                dbSupportInfoMonitorSelectList = (List) supportInfoMonitorSelectDAO
                         .select(conn, supportInfoSelectInputBO);
            } catch (SQLException e) {
                throw new BusinessComponentException(e.getMessage(), e);
            }

             SupportInfoSelectResultBO supportInfoSelectResultBO = (SupportInfoSelectResultBO)
                  dbSupportInfoMonitorSelectList.get(0);

            //対応分類ＣＤ
             alarmBo.setTaioubunruiCd(new TaioubunruiCd(supportInfoSelectResultBO.getTaioubunruiCd()));
            //対応分類名称
             alarmBo.setTaioubunruiNm(new TaioubunruiNm(supportInfoSelectResultBO.getTaioubunruiNm()));

        }
        // v3_2-35 追加終了

        if (MHH.isDebug()) {
            MHH.debug("|" + FUNCTION_NAME + "           |[setAlarmInfo] 送信・警報電文 >>> " + alarmBo.toString());
        }

        return alarmBo;
    }

    /**
     * <p>[概 要] 警報情報（ＳＮＭＰ計測しきい値逸脱）を返します。</p>
     * <p>[詳 細] 計測情報、装置情報を基に警報情報（ＳＮＭＰ計測しきい値逸脱）を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2008/01/11 李 哲換 v3_2-16,35 変更。</p>
     * @param heHuFlg         発生・復旧フラグ
     * @param measBo          計測情報
     * @param equipBo         装置情報
     * @param keisokuChi      計測値
     * @param keisokuErr      計測値エラーＣＤ
     * @param keihoSistCd     警報識別詳細
     * @param conn コネクション
     * @return 警報情報（ＳＮＭＰ計測しきい値逸脱）
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    //private MeasAlarmInfoBO setMeasAlarmInfo(
    //                             HeHuFlg heHuFlg,
    //                             MeasInfoGetBO measBo,
    //                             EquipInfoGetBO equipBo,
    //                             Keisoku keisokuChi,
    //                             KeisokuErrCd keisokuErr,
    //                             int keihoSistCd) {
    private MeasAlarmInfoBO setMeasAlarmInfo(
            HeHuFlg heHuFlg,
            MeasInfoGetBO measBo,
            EquipInfoGetBO equipBo,
            Keisoku keisokuChi,
            KeisokuErrCd keisokuErr,
            int keihoSistCd,
            DBConnection conn
    ) throws BusinessComponentException {

        MeasAlarmInfoBO measAlarmInfoBO = new MeasAlarmInfoBO();
        // 計測編集情報
        measAlarmInfoBO.setMsgKind(MsgKind.SNMP_MEAS_CHG_KIND);                            // 電文種別
        measAlarmInfoBO.setHeHuFlg(heHuFlg);                                               // 発生復旧フラグ
        measAlarmInfoBO.setKeisokuId(new KeisokuId(measBo.getKeisokuId()));                // 計測ＩＤ
        measAlarmInfoBO.setKeihouCd(new KeihouCd(measBo.getKeisokuCd()));     // 警報内容ＣＤ（計測内容ＣＤ）
        measAlarmInfoBO.setKeihoSibtCd(KeihoSibtCd.MEAS_THRHLD);                           // 警報識別ＣＤ
        measAlarmInfoBO.setKeihodtSbt(KeihodtSbt.CHG);                                     // 警報日時識別ＣＤ
        measAlarmInfoBO.setTikitansiSbtCd(TikitansiSbtCd.GENERAL);                         // 地気端子種別ＣＤ
        if (keihoSistCd == KeihoSistCdConstants.MONITOR_MAX) {
            measAlarmInfoBO.setKeihouNm(new KeihouNm(measBo.getKeisokuNm()));               // 警報内容名称（計測内容名称）
            measAlarmInfoBO.setKeihouSbtCd(new KeihouSbtCd(measBo.getKnUpKhsbtCd()));       // 警報種別ＣＤ
            measAlarmInfoBO.setKeihouSbtNm(new KeihouSbtNm(measBo.getKeihousbtNmA()));                   // 警報種別名称
            measAlarmInfoBO.setKeihoSistCd(KeihoSistCd.MONITOR_MAX_THRHLD);                              // 警報識別詳細ＣＤ
            //v3_2-35 削除開始
            //measAlarmInfoBO.setTaioubunruiCd(new TaioubunruiCd(measBo.getKnUpThbriCd()));    // 対応分類ＣＤ
            //measAlarmInfoBO.setTaioubunruiNm(new TaioubunruiNm(measBo.getTaioubunruiNmA()));             // 対応分類名称
            //v3_2-35 削除終了
            measAlarmInfoBO.setTidenMskFlg(new TidenMskFlg(measBo.getKnUpTmaskFlg()));       // 停電マスクフラグ
            measAlarmInfoBO.setKeihoMskFlg(new KeihoMskFlg(measBo.getKnUpMaskFlg()));        // 警報マスクフラグ
            measAlarmInfoBO.setAutoDevFlg(new AutoDevFlg(measBo.getKnUpDelivFlg()));         // 自動配信対象フラグ
            //v3_2-16 削除行
            //measAlarmInfoBO.setAutoTaioFlg(new AutoTaioFlg(measBo.getKnUpTaioFlg()));        // 自動対応配信フラグ
            measAlarmInfoBO.setMacroFlg(new MacroFlg(measBo.getKnUpMacroFlg()));             // マクロ警報対象フラグ
            measAlarmInfoBO.setSikiValue(new SikiValue(String.valueOf(measBo.getKnUpValue())));          // しきい値設定値
            measAlarmInfoBO.setSetteisbtCd(SetteisbtCd.SETUP_VAL_MAX);                                   // 設定値識別ＣＤ
        } else if (keihoSistCd == KeihoSistCdConstants.MONITOR_MIN) {
            measAlarmInfoBO.setKeihouNm(new KeihouNm(measBo.getKeisokuNm()));               // 警報内容名称（計測内容名称）
            measAlarmInfoBO.setKeihouSbtCd(new KeihouSbtCd(measBo.getKnDnKhsbtCd()));       // 警報種別ＣＤ
            measAlarmInfoBO.setKeihouSbtNm(new KeihouSbtNm(measBo.getKeihousbtNmC()));                   // 警報種別名称
            measAlarmInfoBO.setKeihoSistCd(KeihoSistCd.MONITOR_MIN_THRHLD);                              // 警報識別詳細ＣＤ
            //v3_2-35 削除開始
            //measAlarmInfoBO.setTaioubunruiCd(new TaioubunruiCd(measBo.getKnDnThbriCd()));    // 対応分類ＣＤ
            //measAlarmInfoBO.setTaioubunruiNm(new TaioubunruiNm(measBo.getTaioubunruiNmC()));             // 対応分類名称
            //v3_2-35 削除終了
            measAlarmInfoBO.setTidenMskFlg(new TidenMskFlg(measBo.getKnDnTmaskFlg()));       // 停電マスクフラグ
            measAlarmInfoBO.setKeihoMskFlg(new KeihoMskFlg(measBo.getKnDnMaskFlg()));        // 警報マスクフラグ
            measAlarmInfoBO.setAutoDevFlg(new AutoDevFlg(measBo.getKnDnDelivFlg()));         // 自動配信対象フラグ
            //v3_2-16 削除行
            //measAlarmInfoBO.setAutoTaioFlg(new AutoTaioFlg(measBo.getKnDnTaioFlg()));        // 自動対応配信フラグ
            measAlarmInfoBO.setMacroFlg(new MacroFlg(measBo.getKnDnMacroFlg()));             // マクロ警報対象フラグ
            measAlarmInfoBO.setSikiValue(new SikiValue(String.valueOf(measBo.getKnDnValue())));          // しきい値設定値
            measAlarmInfoBO.setSetteisbtCd(SetteisbtCd.SETUP_VAL_MIN);                                   // 設定値識別ＣＤ
        } else if (keihoSistCd == KeihoSistCdConstants.MAINTENANCE_MAX) {
            measAlarmInfoBO.setKeihouNm(new KeihouNm(measBo.getKeisokuNm()));               // 警報内容名称（計測内容名称）
            measAlarmInfoBO.setKeihouSbtCd(new KeihouSbtCd(measBo.getHzUpKhsbtCd()));       // 警報種別ＣＤ
            measAlarmInfoBO.setKeihouSbtNm(new KeihouSbtNm(measBo.getKeihousbtNmB()));                   // 警報種別名称
            measAlarmInfoBO.setKeihoSistCd(KeihoSistCd.PRESERVE_MAX_THRHLD);                              // 警報識別詳細ＣＤ
            //v3_2-35 削除開始
            //measAlarmInfoBO.setTaioubunruiCd(new TaioubunruiCd(measBo.getHzUpThbriCd()));    // 対応分類ＣＤ
            //measAlarmInfoBO.setTaioubunruiNm(new TaioubunruiNm(measBo.getTaioubunruiNmB()));             // 対応分類名称
            //v3_2-35 削除終了
            measAlarmInfoBO.setTidenMskFlg(new TidenMskFlg(measBo.getHzUpTmaskFlg()));       // 停電マスクフラグ
            measAlarmInfoBO.setKeihoMskFlg(new KeihoMskFlg(measBo.getHzUpMaskFlg()));        // 警報マスクフラグ
            measAlarmInfoBO.setAutoDevFlg(new AutoDevFlg(measBo.getHzUpDelivFlg()));         // 自動配信対象フラグ
            //v3_2-16 削除行
            //measAlarmInfoBO.setAutoTaioFlg(new AutoTaioFlg(measBo.getHzUpTaioFlg()));        // 自動対応配信フラグ
            measAlarmInfoBO.setMacroFlg(new MacroFlg(measBo.getHzUpMacroFlg()));             // マクロ警報対象フラグ
            measAlarmInfoBO.setSikiValue(new SikiValue(String.valueOf(measBo.getHzUpValue())));          // しきい値設定値
            measAlarmInfoBO.setSetteisbtCd(SetteisbtCd.SETUP_VAL_MAX);                                   // 設定値識別ＣＤ
        } else if (keihoSistCd == KeihoSistCdConstants.MAINTENANCE_MIN) {
            measAlarmInfoBO.setKeihouNm(new KeihouNm(measBo.getKeisokuNm()));               // 警報内容名称（計測内容名称）
            measAlarmInfoBO.setKeihouSbtCd(new KeihouSbtCd(measBo.getHzDnKhsbtCd()));       // 警報種別ＣＤ
            measAlarmInfoBO.setKeihouSbtNm(new KeihouSbtNm(measBo.getKeihousbtNmD()));                   // 警報種別名称
            measAlarmInfoBO.setKeihoSistCd(KeihoSistCd.PRESERVE_MIN_THRHLD);                              // 警報識別詳細ＣＤ
            //v3_2-35 削除開始
            //measAlarmInfoBO.setTaioubunruiCd(new TaioubunruiCd(measBo.getHzDnThbriCd()));    // 対応分類ＣＤ
            //measAlarmInfoBO.setTaioubunruiNm(new TaioubunruiNm(measBo.getTaioubunruiNmD()));             // 対応分類名称
            //v3_2-16 削除行
            measAlarmInfoBO.setTidenMskFlg(new TidenMskFlg(measBo.getHzDnTmaskFlg()));       // 停電マスクフラグ
            measAlarmInfoBO.setKeihoMskFlg(new KeihoMskFlg(measBo.getHzDnMaskFlg()));        // 警報マスクフラグ
            measAlarmInfoBO.setAutoDevFlg(new AutoDevFlg(measBo.getHzDnDelivFlg()));         // 自動配信対象フラグ
            //v3_2-16 削除行
            //measAlarmInfoBO.setAutoTaioFlg(new AutoTaioFlg(measBo.getHzDnTaioFlg()));        // 自動対応配信フラグ
            measAlarmInfoBO.setMacroFlg(new MacroFlg(measBo.getHzDnMacroFlg()));             // マクロ警報対象フラグ
            measAlarmInfoBO.setSikiValue(new SikiValue(String.valueOf(measBo.getHzDnValue())));          // しきい値設定値
            measAlarmInfoBO.setSetteisbtCd(SetteisbtCd.SETUP_VAL_MIN);                                   // 設定値識別ＣＤ
        }
        measAlarmInfoBO.setMbFlg(MbFlg.MKEI);                                                     // Ｍ系・簡易ＲＥ識別フラグ

        measAlarmInfoBO.setBillId(new BillId(equipBo.getBillId()));                              // ビルＩＤ
        measAlarmInfoBO.setBillRid(new BillRid(equipBo.getBillRid()));                   // ビル履歴ＩＤ
        measAlarmInfoBO.setBlrankCd(new BlrankCd(equipBo.getBlrankCd()));                // ビルランクＣＤ
        measAlarmInfoBO.setSisnkaiBkRid(new SisnkaiRid(equipBo.getSisnkaiRidB()));       // 資産管理会社履歴ＩＤ（ビル）
        measAlarmInfoBO.setSitenCd(new SitenCd(equipBo.getSitenCd()));                   // ブロック支店ＣＤ
        measAlarmInfoBO.setSitenRid(new SitenRid(equipBo.getSitenRid()));                // ブロック支店履歴ＩＤ
        measAlarmInfoBO.setSotiId(new SotiId(equipBo.getSotiId()));                      // 監視装置ＩＤ
        measAlarmInfoBO.setKsouchiRid(new KsouchiRid(equipBo.getKsouchiRid()));          // 監視装置履歴ＩＤ
        measAlarmInfoBO.setEigyoCd(new EigyoCd(equipBo.getEigyoCd()));                   // 県域支店ＣＤ
        measAlarmInfoBO.setEigyoRid(new EigyoRid(equipBo.getEigyoRid()));                // 県域支店履歴ＩＤ
        measAlarmInfoBO.setScCd(new ScCd(equipBo.getScCd()));                            // サービスセンタＣＤ
        measAlarmInfoBO.setScRid(new ScRid(equipBo.getScRid()));                         // サービスセンタ履歴ＩＤ
        measAlarmInfoBO.setFloorCd(new FloorCd(equipBo.getFloorCd()));                   // 設置フロアＣＤ
        measAlarmInfoBO.setFloorNm(new FloorNm(equipBo.getFloorNm()));                   // フロア名称
        measAlarmInfoBO.setSisnkaiSoCd(new SisnkaiCd(equipBo.getSisnkaiCd()));           // 資産管理会社ＣＤ（監視装置）
        measAlarmInfoBO.setSisnkaiSoRid(new SisnkaiRid(equipBo.getSisnkaiRidA()));       // 資産管理会社履歴ＩＤ（監視装置）
        measAlarmInfoBO.setSisnjghbCd(new SisnjghbCd(equipBo.getSisnjghbCd()));          // 資産管理事業本部ＣＤ（監視装置）
        measAlarmInfoBO.setSisnjgbuCd(new SisnjgbuCd(equipBo.getSisnjgbuCd()));          // 資産管理事業部ＣＤ（監視装置）
        measAlarmInfoBO.setSisnjgshCd(new SisnjgshCd(equipBo.getSisnjgshCd()));          // 資産管理事業所ＣＤ（監視装置）
        measAlarmInfoBO.setSisnjgshRid(new SisnjgshRid(equipBo.getSisnjgshRid()));       // 資産管理事業所履歴ＩＤ（監視装置）
        measAlarmInfoBO.setSinsetuFlg(new SinsetuFlg(equipBo.getSinsetuFlg()));          // 新設中フラグ
        measAlarmInfoBO.setUnitSu(new UnitSu(equipBo.getUnitSu()));                      // ユニット数

        measAlarmInfoBO.setKeisokutansisbtCd(
                 new KeisokutansisbtCd(measBo.getKeisokutansisbtCd()));              // 計測端子種別ＣＤ
        measAlarmInfoBO.setKeisokutaniCd(new KeisokutaniCd(measBo.getKeisokutaniCd()));   // 計測単位ＣＤ
        measAlarmInfoBO.setKeisokutaniNm(new KeisokutaniNm(measBo.getKeisokutaniNm()));          // 計測単位名称

        if (measBo.getKyokusei().equals(KyokuseiConstants.MINUS)) {
            measAlarmInfoBO.setKyokusei(Kyokusei.MINUS);
        } else {
            measAlarmInfoBO.setKyokusei(Kyokusei.PLUS);
        }
        measAlarmInfoBO.setKeisoku(keisokuChi);                                                  // 計測値
        measAlarmInfoBO.setKeisokuErrCd(keisokuErr);                                             // 計測値エラーコード
        measAlarmInfoBO.setSetteiJyotaisbtCd(SetteiJyotaisbtCd.NOMAL);                           // 設定値状態識別ＣＤ

        // v3_2-16 追加開始
            //自動対応管理フラグを設定する。
            if (heHuFlg.isRest() || (measAlarmInfoBO.getKeihouSbtCd().isUS()
                    && !measAlarmInfoBO.getKeihoSistCd().isPreserveMaxThrhld()
                    && !measAlarmInfoBO.getKeihoSistCd().isPreserveMinThrhld())) {
                //  自動対応管理フラグ０（自動発行対象外）を設定
                measAlarmInfoBO.setAutoTaioFlg(AutoTaioFlg.NON_CORRESPOND);
            } else {

                // 対応自動発行条件要否検索のパラメータ用BO
                SupportAutoIssueSelectInputBO supportAutoIssueSelectInputBO = new SupportAutoIssueSelectInputBO();

                //警報種別CD
                supportAutoIssueSelectInputBO.setKeihousbtCdw(measAlarmInfoBO.getKeihouSbtCd().getValue());
                //警報識別CD
                supportAutoIssueSelectInputBO.setKeihoSibtCdw(measAlarmInfoBO.getKeihoSibtCd().getValue());
                //警報識別詳細CD
                supportAutoIssueSelectInputBO.setKeihoSistCdw(measAlarmInfoBO.getKeihoSistCd().getValue());

                // 対応自動発行条件要否検索処理
                SupportAutoIssueSelectDAO supportAutoIssueSelectDAO = new SupportAutoIssueSelectDAO(null);

                List dbSupportAutoIssueSelectList;

                try {
                    // 対応自動発行条件要否検索クラスの実行
                    dbSupportAutoIssueSelectList = (List)supportAutoIssueSelectDAO
                        .select(conn, supportAutoIssueSelectInputBO);
                } catch (SQLException e) {
                    throw new BusinessComponentException(e.getMessage(), e);
                }

                if (((Integer)dbSupportAutoIssueSelectList.get(0)).intValue() > 0) {
                    // 自動対応管理フラグ１（自動発行対象）を設定
                    measAlarmInfoBO.setAutoTaioFlg(AutoTaioFlg.AUTO_CORRESPOND);
                } else {
                    // 自動対応管理フラグ０（自動発行対象外）を設定
                    measAlarmInfoBO.setAutoTaioFlg(AutoTaioFlg.NON_CORRESPOND);
                }
            }

            // v3_2-16 追加終了

            // v3_2-35 追加開始
            /*
             * 対応分類ＣＤ、対応分類名称を取得し、警報電文に設定する。（v3_2-35）
             */
            // 対応分類情報検索のパラメータ用BO
            SupportInfoSelectInputBO supportInfoSelectInputBO = new SupportInfoSelectInputBO();
            //監視装置ID
            supportInfoSelectInputBO.setSotiId(equipBo.getSotiId());
            //資産管理会社CD(ビル)
            supportInfoSelectInputBO.setSisnkaiBillCd(equipBo.getSisnkaiBillCd());
            //資産管理会社CD(装置)
            supportInfoSelectInputBO.setSisnkaiSotCdw(equipBo.getSisnkaiCd());
            //ビルID
            supportInfoSelectInputBO.setBillIdw(equipBo.getBillId());
            //警報種別CD
            supportInfoSelectInputBO.setKeihousbtCdw(measAlarmInfoBO.getKeihouSbtCd().getValue());
            //警報内容CD
            supportInfoSelectInputBO.setKeihouCdw(measAlarmInfoBO.getKeihouCd().getValue());
            //警報識別CD
            supportInfoSelectInputBO.setKeihoSibtCdw(measAlarmInfoBO.getKeihoSibtCd().getValue());
            //警報識別詳細CD
            supportInfoSelectInputBO.setKeihoSistCdw(measAlarmInfoBO.getKeihoSistCd().getValue());

            // 対応分類情報検索処理
            SupportInfoMonitorSelectDAO supportInfoMonitorSelectDAO = new SupportInfoMonitorSelectDAO(null);

            List dbSupportInfoMonitorSelectList;

            try {
                // 対応分類情報検索クラスの実行
                dbSupportInfoMonitorSelectList = (List) supportInfoMonitorSelectDAO
                         .select(conn, supportInfoSelectInputBO);
            } catch (SQLException e) {
                throw new BusinessComponentException(e.getMessage(), e);
            }

             SupportInfoSelectResultBO supportInfoSelectResultBO = (SupportInfoSelectResultBO)
                  dbSupportInfoMonitorSelectList.get(0);

            //対応分類ＣＤ
             measAlarmInfoBO.setTaioubunruiCd(new TaioubunruiCd(supportInfoSelectResultBO.getTaioubunruiCd()));
            //対応分類名称
             measAlarmInfoBO.setTaioubunruiNm(new TaioubunruiNm(supportInfoSelectResultBO.getTaioubunruiNm()));

        // v3_2-35 追加終了

        if (MHH.isDebug()) {
            MHH.debug("|" + FUNCTION_NAME + "           |[setMeasAlarmInfo] 送信・計測逸脱 >>> " + measAlarmInfoBO.toString());
        }

        return measAlarmInfoBO;
    }

    /**
     * <p>[概 要] 電文を送信するかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/07/10 III-V1-5-8 新規<br>
     *           2018/09/19 CWIII-1033 バグ修正</p>
     * @param alarmInfoList 送信用警報情報リスト
     * @param list 装置ごとの警報内容リスト
     * @param detail OIDごとの情報のリスト
     * @param comMem 共有メモリ
     * @return true:送信する,false:送信しない
     */
    private boolean isSendMessage(AlarmInfoList alarmInfoList, List list, List detail, CommonMemoryHolder comMem) {
        // 警報情報リストにTrap警報のみ設定され、かつ
        // 共有メモリに発生・復旧フラグが[発生]の警報が一つでもあった場合
        // 電文送信しない
        if (alarmInfoList.size() == 1) {
            // CWIII-1033 修正開始
            //GroundAlarmInfoBO groundAlarmInfo =
                    //(GroundAlarmInfoBO) alarmInfoList.get(0);
            //if (groundAlarmInfo.getMsgKind() == MsgKind.SNMP_TRAP_KIND) {
            AbstractAlarmInfoGroup alarmInfoGroup =
                    (AbstractAlarmInfoGroup) alarmInfoList.get(0);
            if (alarmInfoGroup.getMsgKind() == MsgKind.SNMP_TRAP_KIND) {
            // CWIII-1033 修正終了
                for (int i = 0; i < list.size(); i++) {
                    AlarmContentsGetBO item = (AlarmContentsGetBO) list.get(i);
                    for (int j = 0; j < detail.size(); j++) {
                        InfoResponseDetailBO rowdetail = (InfoResponseDetailBO) detail.get(j);
                        if (item.getOid().equals(rowdetail.getSnmpId())) {
                            // 共有メモリから状態を取得
                            CommonMemoryInfo commeminfo = comMem.get(item.getSotiId(),
                                    String.valueOf(item.getKeihouCd()));
                            if (commeminfo != null && commeminfo
                                    .getHefuFlg() == HeHuFlgConstants.GENERATING) {
                                return false;
                            }
                        }
                    }
                }
            }
        }
        return true;
    }
}

/*
 * $Log: AlarmInfoSendBC.java,v $
 * Revision 1.7  2017/07/20 09:31:37  chin
 * III-V1-5-8 変更 UTバグNo016改修（InfoResponseDetailBOにキャストする時の不具合）
 *
 */


package jp.co.ntt_f.ops.snmp.bizcomponent.mline.monitoring.msgctrl.snmpinfocollect;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.eis.items.common.OpcSbtCd;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.OIDSbtConstants;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.AbstractMonitorMediationBC;
import jp.co.ntt_f.ops.mediation.common.constants.FunctionConstants;
import jp.co.ntt_f.ops.mediation.common.constants.SendMessageKeyConstants;
import jp.co.ntt_f.ops.message.eis.common.items.ClockInfo;
import jp.co.ntt_f.ops.message.eis.common.items.DetectTime;
import jp.co.ntt_f.ops.message.eis.common.items.ErrCd;
import jp.co.ntt_f.ops.message.eis.common.items.ProcResult;
import jp.co.ntt_f.ops.message.eis.node.DayReptInfoExtrMsgBO;
import jp.co.ntt_f.ops.message.eis.node.group.DayReptInfoExtrMsgGroup;
import jp.co.ntt_f.ops.message.eis.node.group.DayReptInfoExtrMsgGroupList;
import jp.co.ntt_f.ops.message.eis.node.group.MaxMinKeisokuGroup;
import jp.co.ntt_f.ops.message.eis.node.group.MaxMinKeisokuGroupList;
import jp.co.ntt_f.ops.message.eis.node.items.Keisoku;
import jp.co.ntt_f.ops.message.eis.node.items.KeisokuErrCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeisokuNo;
import jp.co.ntt_f.ops.message.eis.node.items.Oid;
import jp.co.ntt_f.ops.message.eis.node.items.SotiId;
import jp.co.ntt_f.ops.snmp.base.InfoResponseBO;
import jp.co.ntt_f.ops.snmp.base.InfoResponseDetailBO;
import jp.co.ntt_f.ops.snmp.common.bizcomponent.snmpsend.SNMPMeasurementSendBC;
import jp.co.ntt_f.ops.snmp.common.constants.SNMPErrStatConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
/**
 * <p>[概 要] 日報情報送信処理クラスです。</p>
 * <p>[詳 細] 日報計測情報送信タイミングか否かを判定し、計測情報収集サーバ
 *            ・日報計測情報採取機能に計測値情報を送信します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/04/28 CWK2-0122 FC 対応。<br>
 *            2017/09/25 CWIII-0127 SIバグ修正。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 兼子 英明
 * @author 2006/04/28 鈴木 加奈 CWK2-0122 FC バグ修正
 * @author 2017/09/25 陳 ろ CWIII-0127 SIバグ修正
 */
public class DayReptInfoSendBC extends AbstractMonitorMediationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DayReptInfoSendBC.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "日報情報送信処理";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(DayReptInfoSendBC.class);

    /**
     * タスク ID を採番するための順序疑似列名です。
     */
    private static final String SEQ_NAME = "A_SNMP_NIPPOTMP_ID_SEQ";

    /**
     * 日報情報採取電文・計測端子番号の固定値です。
     */
    private static final short KEISOKU_NO = 0;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public DayReptInfoSendBC(BusinessComponentContext context) {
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

        try {
            Map keisokuErrMap = new HashMap();
            Map keisokuMap = new HashMap();

            // コネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // ＳＮＭＰ装置接続応答情報のBO作成
            InfoResponseBO response = (InfoResponseBO)context.get(SNMPInfoCollectMessage.RESPONSE_MESSAGE_KEY);
            List detail = response.getDetail();
            // 計測情報のListの取得
            List measlist = (List)context.get(MeasInfoGetBO.MEAS_LIST_MSG_KEY);

            // 日報計測情報電文の作成
            DayReptInfoExtrMsgGroupList dayReptInfoExtrMsgGroupList = new DayReptInfoExtrMsgGroupList();

            // ＳＮＭＰ装置接続応答情報・取得件数分、処理を繰り返す。
            for (int k = 0; k < detail.size(); k++) {
                InfoResponseDetailBO rowdetail = (InfoResponseDetailBO)detail.get(k);
                // ＯＩＤ種別が計測値のデータのみ対象
                if (!rowdetail.getOidType().equals(OIDSbtConstants.MEASUREMENT)) {
                    continue;
                }
                DayReptInfoExtrMsgGroup dayReptInfoExtrMsgGroup = new DayReptInfoExtrMsgGroup();
                for (int j = 0; j < measlist.size(); j++) {
                    MeasInfoGetBO item = (MeasInfoGetBO)measlist.get(j);
                    if (item.getOid().equals(rowdetail.getOid())) {
                        if (rowdetail.getSnmpErrorStatus().equals(SNMPErrStatConstants.NOMAL)) {
                            // 正常の場合
                            CalcMeasValJudge calcMeacVal = new CalcMeasValJudge(rowdetail.getOidValue(),
                                                                                item.getKyokusei(),
                                                                                item.getBairitu(),
                                                                                item.getKeisokutansisbtCd());

                            // 計測値
                            // CWK2-0122 FC 修正行
//                            dayReptInfoExtrMsgGroup.setKeisoku(new Keisoku(calcMeacVal.getKeisoku2()));
                            dayReptInfoExtrMsgGroup.setKeisoku(new Keisoku(calcMeacVal.getKeisoku()));
                            // 計測値エラーコード(計測値異常)
                            dayReptInfoExtrMsgGroup.setKeisokuErrCd(calcMeacVal.getKeisokuErrCd());

                            // ＯＩＤをキー項目にして、計測値と計測値エラーコードをメモリに格納します
                            keisokuMap.put(rowdetail.getOid(), dayReptInfoExtrMsgGroup.getKeisoku());
                            keisokuErrMap.put(rowdetail.getOid(), dayReptInfoExtrMsgGroup.getKeisokuErrCd());
                        } else if (rowdetail.getSnmpErrorStatus().equals(SNMPErrStatConstants.ERROR)) {
                            // 通信エラーの場合
                            // 計測値エラーコード
                            dayReptInfoExtrMsgGroup.setKeisokuErrCd(KeisokuErrCd.COMM_TRBL);
                            // 計測値
                            dayReptInfoExtrMsgGroup.setKeisoku(new Keisoku(""));
                        } else {
                            // 正常か通信エラーの以外場合
                            // 計測値エラーコード
                            dayReptInfoExtrMsgGroup.setKeisokuErrCd(KeisokuErrCd.MEAS_IMPOSSIBLE);
                            // 計測値
                            dayReptInfoExtrMsgGroup.setKeisoku(new Keisoku(""));
                        }
                        // ＯＩＤ
                        dayReptInfoExtrMsgGroup.setOid(new Oid(rowdetail.getOid()));
                        // 計測端子番号
                        dayReptInfoExtrMsgGroup.setKeisokuNo(new KeisokuNo(KEISOKU_NO));
                        // 監視装置ＩＤ
                        dayReptInfoExtrMsgGroup.setSotiId(new SotiId(response.getSotiId()));

                        dayReptInfoExtrMsgGroupList.add(dayReptInfoExtrMsgGroup);
                    }
                }
            }
            if (dayReptInfoExtrMsgGroupList.size() < 1) {
                // 処理を終了する。
                return;
            }

            // ＳＮＭＰ日報情報一時記録の取得
            SNMPDayReptInfoBO snmpDayReptInfoBO = new SNMPDayReptInfoBO();
            snmpDayReptInfoBO.setSotiId(response.getSotiId());
            SNMPDayReptInfoSrchDAO snmpDayReptInfoSrchDAO = new SNMPDayReptInfoSrchDAO(null);
            List lst = (List)snmpDayReptInfoSrchDAO.select(conn, snmpDayReptInfoBO);
            SimpleDateFormat sdf = new SimpleDateFormat("HHmm");

            MaxMinKeisokuGroupList maxMinKeisokuGroupList = new MaxMinKeisokuGroupList();

            if ((lst == null) || (lst.size() < 1)) {
                // 本日初回取得時
                // 更新日時が本日日付以外のデータを削除する。
                SNMPDayReptInfoDeleteDAO snmpDayReptInfoDeleteDAO = new SNMPDayReptInfoDeleteDAO(null);
                snmpDayReptInfoDeleteDAO.delete(conn, snmpDayReptInfoBO);
                // 今回取得の値を登録する。
                // ＳＮＭＰ装置接続応答情報・取得件数分、処理を繰り返す。
                for (int k = 0; k < detail.size(); k++) {
                    InfoResponseDetailBO rowdetail = (InfoResponseDetailBO)detail.get(k);
                    // ＯＩＤ種別が計測値のデータのみ対象
                    if (!rowdetail.getOidType().equals(OIDSbtConstants.MEASUREMENT)) {
                        continue;
                    }
                    for (int j = 0; j < measlist.size(); j++) {
                        MeasInfoGetBO item = (MeasInfoGetBO)measlist.get(j);
                        if (item.getOid().equals(rowdetail.getOid())) {
                            if (rowdetail.getSnmpErrorStatus().equals(SNMPErrStatConstants.NOMAL)) {
                                if (!keisokuErrMap.get(rowdetail.getOid()).equals(KeisokuErrCd.MEAS_VAL_TRBL)) {
                                    snmpDayReptInfoBO.setSnmpNippotmpId(
                                            OracleSequenceGenerator.nextLongValue(conn, SEQ_NAME));
                                    snmpDayReptInfoBO.setSotiId(response.getSotiId());
                                    snmpDayReptInfoBO.setOid(rowdetail.getOid());
                                    snmpDayReptInfoBO.setMax(
                                            new BigDecimal(keisokuMap.get(rowdetail.getOid()).toString()));
                                    snmpDayReptInfoBO.setMin(
                                            new BigDecimal(keisokuMap.get(rowdetail.getOid()).toString()));
                                    snmpDayReptInfoBO.setMaxHm(sdf.format(response.getLastGetTime()));
                                    snmpDayReptInfoBO.setMinHm(sdf.format(response.getLastGetTime()));
                                    snmpDayReptInfoBO.setRecUpdateId(FunctionConstants.SNMP_COLLECT_ID);
                                    SNMPDayReptInfoEntryDAO snmpDayReptInfoEntryDAO = new SNMPDayReptInfoEntryDAO(null);
                                    snmpDayReptInfoEntryDAO.insert(conn, snmpDayReptInfoBO);
                                    // 日報計測情報採取電文編集
                                    MaxMinKeisokuGroup maxMinKeisokuGroup = new MaxMinKeisokuGroup();
                                    maxMinKeisokuGroup.setMaxKeisokuErrCd(KeisokuErrCd.NORMAL);
                                    maxMinKeisokuGroup.setMinKeisokuErrCd(KeisokuErrCd.NORMAL);
                                    maxMinKeisokuGroup.setMax(
                                            new Keisoku(keisokuMap.get(rowdetail.getOid()).toString()));
                                    maxMinKeisokuGroup.setMin(
                                            new Keisoku(keisokuMap.get(rowdetail.getOid()).toString()));
                                    maxMinKeisokuGroup.setMaxHm(new DetectTime(snmpDayReptInfoBO.getMaxHm()));
                                    maxMinKeisokuGroup.setMinHm(new DetectTime(snmpDayReptInfoBO.getMinHm()));
                                    maxMinKeisokuGroupList.add(maxMinKeisokuGroup);
                                } else {
                                    // 日報計測情報採取電文編集
                                    MaxMinKeisokuGroup maxMinKeisokuGroup = new MaxMinKeisokuGroup();
                                    maxMinKeisokuGroup.setMaxKeisokuErrCd(KeisokuErrCd.NON_GET);
                                    maxMinKeisokuGroup.setMinKeisokuErrCd(KeisokuErrCd.NON_GET);
                                    maxMinKeisokuGroupList.add(maxMinKeisokuGroup);
                                }

                                break;
                            } else if (rowdetail.getSnmpErrorStatus().equals(SNMPErrStatConstants.ERROR)) {
                                // 日報計測情報採取電文編集
                                MaxMinKeisokuGroup maxMinKeisokuGroup = new MaxMinKeisokuGroup();
                                maxMinKeisokuGroup.setMaxKeisokuErrCd(KeisokuErrCd.NON_GET);
                                maxMinKeisokuGroup.setMinKeisokuErrCd(KeisokuErrCd.NON_GET);
                                maxMinKeisokuGroupList.add(maxMinKeisokuGroup);

                                break;
                            } else {
                                // 日報計測情報採取電文編集
                                MaxMinKeisokuGroup maxMinKeisokuGroup = new MaxMinKeisokuGroup();
                                maxMinKeisokuGroup.setMaxKeisokuErrCd(KeisokuErrCd.NON_GET);
                                maxMinKeisokuGroup.setMinKeisokuErrCd(KeisokuErrCd.NON_GET);
                                maxMinKeisokuGroupList.add(maxMinKeisokuGroup);

                                break;
                            }
                        }
                    }
                }
            } else {
                // 本日２回目以降
                // ＳＮＭＰ装置接続応答情報・取得件数分、処理を繰り返す。
                escape2:
                for (int k = 0; k < detail.size(); k++) {
                    InfoResponseDetailBO rowdetail = (InfoResponseDetailBO)detail.get(k);
                    // ＯＩＤ種別が計測値のデータのみ対象
                    if (!rowdetail.getOidType().equals(OIDSbtConstants.MEASUREMENT)) {
                        continue;
                    }
                    for (int i = 0; i < lst.size(); i++) {
                        SNMPDayReptInfoBO item = (SNMPDayReptInfoBO)lst.get(i);
                        if (item.getOid().equals(rowdetail.getOid())) {
                            if (rowdetail.getSnmpErrorStatus().equals(SNMPErrStatConstants.NOMAL)) {
                                if (!keisokuErrMap.get(rowdetail.getOid()).equals(KeisokuErrCd.MEAS_VAL_TRBL)) {
                                    // 計測値エラーコードが計測値異常で無い場合、最大値・最小値を比較し更新する。
                                    if ((new BigDecimal(keisokuMap.get(rowdetail.getOid()).toString()).doubleValue())
                                            < item.getMin().doubleValue()) {
                                        item.setMin(new BigDecimal(keisokuMap.get(rowdetail.getOid()).toString()));
                                        item.setMinHm(sdf.format(response.getLastGetTime()));
                                        item.setRecUpdateId(FunctionConstants.SNMP_COLLECT_ID);
                                        SNMPDayReptInfoUpdDAO snmpDayReptInfoUpdDAO = new SNMPDayReptInfoUpdDAO(null);
                                        snmpDayReptInfoUpdDAO.update(conn, item);

                                        // 日報計測情報採取電文編集
                                        MaxMinKeisokuGroup maxMinKeisokuGroup = new MaxMinKeisokuGroup();
                                        maxMinKeisokuGroup.setMaxKeisokuErrCd(KeisokuErrCd.NORMAL);
                                        maxMinKeisokuGroup.setMinKeisokuErrCd(KeisokuErrCd.NORMAL);
                                        maxMinKeisokuGroup.setMax(new Keisoku(item.getMax().toString()));
                                        maxMinKeisokuGroup.setMin(
                                                new Keisoku(keisokuMap.get(rowdetail.getOid()).toString()));
                                        maxMinKeisokuGroup.setMaxHm(new DetectTime(item.getMaxHm()));
                                        maxMinKeisokuGroup.setMinHm(
                                                new DetectTime(sdf.format(response.getLastGetTime())));
                                        maxMinKeisokuGroupList.add(maxMinKeisokuGroup);
                                    } else if ((new BigDecimal(keisokuMap.get(
                                                                rowdetail.getOid()).toString()).doubleValue())
                                                    > item.getMax().doubleValue()) {
                                        item.setMax(new BigDecimal(keisokuMap.get(rowdetail.getOid()).toString()));
                                        item.setMaxHm(sdf.format(response.getLastGetTime()));
                                        item.setRecUpdateId(FunctionConstants.SNMP_COLLECT_ID);
                                        SNMPDayReptInfoUpdDAO snmpDayReptInfoUpdDAO = new SNMPDayReptInfoUpdDAO(null);
                                        snmpDayReptInfoUpdDAO.update(conn, item);

                                        // 日報計測情報採取電文編集
                                        MaxMinKeisokuGroup maxMinKeisokuGroup = new MaxMinKeisokuGroup();
                                        maxMinKeisokuGroup.setMaxKeisokuErrCd(KeisokuErrCd.NORMAL);
                                        maxMinKeisokuGroup.setMinKeisokuErrCd(KeisokuErrCd.NORMAL);
                                        maxMinKeisokuGroup.setMax(
                                                new Keisoku(keisokuMap.get(rowdetail.getOid()).toString()));
                                        maxMinKeisokuGroup.setMin(new Keisoku(item.getMin().toString()));
                                        maxMinKeisokuGroup.setMaxHm(
                                                new DetectTime(sdf.format(response.getLastGetTime())));
                                        maxMinKeisokuGroup.setMinHm(new DetectTime(item.getMinHm()));
                                        maxMinKeisokuGroupList.add(maxMinKeisokuGroup);
                                    } else {
                                        // 日報計測情報採取電文編集
                                        MaxMinKeisokuGroup maxMinKeisokuGroup = new MaxMinKeisokuGroup();
                                        maxMinKeisokuGroup.setMaxKeisokuErrCd(KeisokuErrCd.NORMAL);
                                        maxMinKeisokuGroup.setMinKeisokuErrCd(KeisokuErrCd.NORMAL);
                                        maxMinKeisokuGroup.setMax(new Keisoku(item.getMax().toString()));
                                        maxMinKeisokuGroup.setMin(new Keisoku(item.getMin().toString()));
                                        maxMinKeisokuGroup.setMaxHm(new DetectTime(item.getMaxHm()));
                                        maxMinKeisokuGroup.setMinHm(new DetectTime(item.getMinHm()));
                                        maxMinKeisokuGroupList.add(maxMinKeisokuGroup);
                                    }
                                    continue escape2;
                                } else {
                                    // 日報計測情報採取電文編集
                                    MaxMinKeisokuGroup maxMinKeisokuGroup = new MaxMinKeisokuGroup();
                                    maxMinKeisokuGroup.setMaxKeisokuErrCd(KeisokuErrCd.NON_GET);
                                    maxMinKeisokuGroup.setMinKeisokuErrCd(KeisokuErrCd.NON_GET);
                                    maxMinKeisokuGroup.setMax(new Keisoku(item.getMax().toString()));
                                    maxMinKeisokuGroup.setMin(new Keisoku(item.getMin().toString()));
                                    maxMinKeisokuGroup.setMaxHm(new DetectTime(item.getMaxHm()));
                                    maxMinKeisokuGroup.setMinHm(new DetectTime(item.getMinHm()));
                                    maxMinKeisokuGroupList.add(maxMinKeisokuGroup);
                                    continue escape2;
                                }
                            } else if (rowdetail.getSnmpErrorStatus().equals(SNMPErrStatConstants.ERROR)) {
                                // 日報計測情報採取電文編集
                                MaxMinKeisokuGroup maxMinKeisokuGroup = new MaxMinKeisokuGroup();
                                maxMinKeisokuGroup.setMaxKeisokuErrCd(KeisokuErrCd.NON_GET);
                                maxMinKeisokuGroup.setMinKeisokuErrCd(KeisokuErrCd.NON_GET);
                                maxMinKeisokuGroup.setMax(new Keisoku(item.getMax().toString()));
                                maxMinKeisokuGroup.setMin(new Keisoku(item.getMin().toString()));
                                maxMinKeisokuGroup.setMaxHm(new DetectTime(item.getMaxHm()));
                                maxMinKeisokuGroup.setMinHm(new DetectTime(item.getMinHm()));
                                maxMinKeisokuGroupList.add(maxMinKeisokuGroup);
                                continue escape2;
                            } else {
                                // その他のエラー
                                // 日報計測情報採取電文編集
                                MaxMinKeisokuGroup maxMinKeisokuGroup = new MaxMinKeisokuGroup();
                                maxMinKeisokuGroup.setMaxKeisokuErrCd(KeisokuErrCd.NON_GET);
                                maxMinKeisokuGroup.setMinKeisokuErrCd(KeisokuErrCd.NON_GET);
                                maxMinKeisokuGroup.setMax(new Keisoku(item.getMax().toString()));
                                maxMinKeisokuGroup.setMin(new Keisoku(item.getMin().toString()));
                                maxMinKeisokuGroup.setMaxHm(new DetectTime(item.getMaxHm()));
                                maxMinKeisokuGroup.setMinHm(new DetectTime(item.getMinHm()));
                                maxMinKeisokuGroupList.add(maxMinKeisokuGroup);
                                continue escape2;
                            }
                        }
                    }
                    // ＳＮＭＰ日報情報一時記録に該当ＯＩＤなし
                    for (int j = 0; j < measlist.size(); j++) {
                        MeasInfoGetBO item = (MeasInfoGetBO)measlist.get(j);
                        if (item.getOid().equals(rowdetail.getOid())) {
                            if (rowdetail.getSnmpErrorStatus().equals(SNMPErrStatConstants.NOMAL)) {
                                if (!keisokuErrMap.get(rowdetail.getOid()).equals(KeisokuErrCd.MEAS_VAL_TRBL)) {
                                    snmpDayReptInfoBO.setSnmpNippotmpId(
                                            OracleSequenceGenerator.nextLongValue(conn, SEQ_NAME));
                                    snmpDayReptInfoBO.setSotiId(response.getSotiId());
                                    snmpDayReptInfoBO.setOid(rowdetail.getOid());
                                    snmpDayReptInfoBO.setMax(
                                            new BigDecimal(keisokuMap.get(rowdetail.getOid()).toString()));
                                    snmpDayReptInfoBO.setMin(
                                            new BigDecimal(keisokuMap.get(rowdetail.getOid()).toString()));
                                    snmpDayReptInfoBO.setMaxHm(sdf.format(response.getLastGetTime()));
                                    snmpDayReptInfoBO.setMinHm(sdf.format(response.getLastGetTime()));
                                    snmpDayReptInfoBO.setRecUpdateId(FunctionConstants.SNMP_COLLECT_ID);
                                    SNMPDayReptInfoEntryDAO snmpDayReptInfoEntryDAO = new SNMPDayReptInfoEntryDAO(null);
                                    snmpDayReptInfoEntryDAO.insert(conn, snmpDayReptInfoBO);
                                    // 日報計測情報採取電文編集
                                    MaxMinKeisokuGroup maxMinKeisokuGroup = new MaxMinKeisokuGroup();
                                    maxMinKeisokuGroup.setMaxKeisokuErrCd(KeisokuErrCd.NORMAL);
                                    maxMinKeisokuGroup.setMinKeisokuErrCd(KeisokuErrCd.NORMAL);
                                    maxMinKeisokuGroup.setMax(
                                            new Keisoku(keisokuMap.get(rowdetail.getOid()).toString()));
                                    maxMinKeisokuGroup.setMin(
                                            new Keisoku(keisokuMap.get(rowdetail.getOid()).toString()));
                                    maxMinKeisokuGroup.setMaxHm(new DetectTime(snmpDayReptInfoBO.getMaxHm()));
                                    maxMinKeisokuGroup.setMinHm(new DetectTime(snmpDayReptInfoBO.getMinHm()));
                                    maxMinKeisokuGroupList.add(maxMinKeisokuGroup);
                                } else {
                                    // 日報計測情報採取電文編集
                                    MaxMinKeisokuGroup maxMinKeisokuGroup = new MaxMinKeisokuGroup();
                                    maxMinKeisokuGroup.setMaxKeisokuErrCd(KeisokuErrCd.NON_GET);
                                    maxMinKeisokuGroup.setMinKeisokuErrCd(KeisokuErrCd.NON_GET);
                                    maxMinKeisokuGroupList.add(maxMinKeisokuGroup);
                                }
                            } else if (rowdetail.getSnmpErrorStatus().equals(SNMPErrStatConstants.ERROR)) {
                                // 通信異常時の日報計測情報採取電文編集
                                MaxMinKeisokuGroup maxMinKeisokuGroup = new MaxMinKeisokuGroup();
                                maxMinKeisokuGroup.setMaxKeisokuErrCd(KeisokuErrCd.NON_GET);
                                maxMinKeisokuGroup.setMinKeisokuErrCd(KeisokuErrCd.NON_GET);
                                maxMinKeisokuGroupList.add(maxMinKeisokuGroup);
                            } else {
                                // 正常又は通信異常以外の日報計測情報採取電文編集
                                MaxMinKeisokuGroup maxMinKeisokuGroup = new MaxMinKeisokuGroup();
                                maxMinKeisokuGroup.setMaxKeisokuErrCd(KeisokuErrCd.NON_GET);
                                maxMinKeisokuGroup.setMinKeisokuErrCd(KeisokuErrCd.NON_GET);
                                maxMinKeisokuGroupList.add(maxMinKeisokuGroup);
                            }
                        }
                    }
                }
            }
            // 日報情報送信タイミングか否かの判定を行います。
            CommonMemoryHolder comMem = CommonMemoryHolder.getInstance(context);
            // CWIII-0127 SI 修正行
            //CommonMemorySotiInfo comSotiInfo = comMem.get(response.getSotiId());
            CommonMemorySotiInfo comSotiInfo =
                    comMem.get(response.getSotiId(), new Integer(response.getOpcSbtCd()));
            sdf.applyPattern("yyyyMMddHH");
            if (comSotiInfo != null && comSotiInfo.getDayReptDate() != null
                    && sdf.format(response.getLastGetTime()).equals(sdf.format(comSotiInfo.getDayReptDate()))) {
                // 処理を終了する。
                return;
            } else {
                // 共有メモリの送信日時を更新する。
                if (comSotiInfo == null) {
                    comSotiInfo = new CommonMemorySotiInfo();
                }
                comSotiInfo.setDayReptDate(response.getLastGetTime());
                // CWIII-0127 SI 修正行
                //comMem.put(response.getSotiId(), comSotiInfo);
                comMem.put(response.getSotiId(), new Integer(response.getOpcSbtCd()),
                        comSotiInfo);
            }

            // 日報計測情報採取電文生成
            DayReptInfoExtrMsgBO dayReptInfoExtrMsgBO = new DayReptInfoExtrMsgBO();

            // 東西ＯＰＣ識別ＣＤ
            dayReptInfoExtrMsgBO.setOpcSbtCd(new OpcSbtCd(response.getOpcSbtCd()));
            // 送信元機能ＩＤ
            dayReptInfoExtrMsgBO.setSenderFunctionId(new SenderFunctionId(FunctionConstants.SNMP_COLLECT_ID));
            // 送信元機能名
            dayReptInfoExtrMsgBO.setSenderFunctionName(new SenderFunctionName(FunctionConstants.SNMP_COLLECT_NM));

            // 時計情報
            sdf.applyPattern("yyyyMMddHH");
            dayReptInfoExtrMsgBO.setTeikokuValClockInfo(new ClockInfo(sdf.format(response.getLastGetTime()) + "0000"));
            // 処理結果
            dayReptInfoExtrMsgBO.setProcResult(ProcResult.NORMAL);
            // エラーコード
            dayReptInfoExtrMsgBO.setErrCd(ErrCd.NORMAL);
            // 時計情報（最大最小）
            sdf.applyPattern("yyyyMMdd");
            dayReptInfoExtrMsgBO.setMaxMinValClockInfo(new ClockInfo(sdf.format(response.getLastGetTime()) + "000000"));

            if (dayReptInfoExtrMsgGroupList != null) {
                // 日報情報採取電文繰り返し部のリスト
                dayReptInfoExtrMsgBO.setGroupList(dayReptInfoExtrMsgGroupList);
            }
            if (maxMinKeisokuGroupList != null) {
                // 最大最小値計測情報グループのリスト
                dayReptInfoExtrMsgBO.setMaxMinKeisokuGroupList(maxMinKeisokuGroupList);
            }

            // 電文送信依頼を行う。
            if (MHH.isDebug()) {
                MHH.debug("|" + FUNCTION_NAME + "| 送信電文 >>>" + dayReptInfoExtrMsgBO.toString());
            }
            context.put(SendMessageKeyConstants.SEND_MSG_KEY, dayReptInfoExtrMsgBO);
            IBusinessComponent snmpMeasurementSendBC = new SNMPMeasurementSendBC(context);
            snmpMeasurementSendBC.action();

        } catch (SQLException e) {
             throw new BusinessComponentException(e.getMessage(), e);
        }

    }

}

/*
 * $Log: DayReptInfoSendBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

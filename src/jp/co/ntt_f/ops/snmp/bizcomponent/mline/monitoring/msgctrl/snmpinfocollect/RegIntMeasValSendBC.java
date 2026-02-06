
package jp.co.ntt_f.ops.snmp.bizcomponent.mline.monitoring.msgctrl.snmpinfocollect;

import java.text.SimpleDateFormat;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.eis.items.common.OpcSbtCd;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.OIDSbtConstants;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.AbstractMonitorMediationBC;
import jp.co.ntt_f.ops.mediation.common.constants.FunctionConstants;
import jp.co.ntt_f.ops.mediation.common.constants.SendMessageKeyConstants;
import jp.co.ntt_f.ops.message.eis.common.items.ClockInfo;
import jp.co.ntt_f.ops.message.eis.common.items.ErrCd;
import jp.co.ntt_f.ops.message.eis.common.items.MeasInterval;
import jp.co.ntt_f.ops.message.eis.node.SnmpRegIntMeasExtrInfoBO;
import jp.co.ntt_f.ops.message.eis.node.group.SnmpRegIntMeasExtrInfoGroup;
import jp.co.ntt_f.ops.message.eis.node.group.SnmpRegIntMeasExtrInfoGroupList;
import jp.co.ntt_f.ops.message.eis.node.items.BillId;
import jp.co.ntt_f.ops.message.eis.node.items.Keisoku;
import jp.co.ntt_f.ops.message.eis.node.items.KeisokuCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeisokuErrCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeisokutaniCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeisokutansisbtCd;
import jp.co.ntt_f.ops.message.eis.node.items.Kyokusei;
import jp.co.ntt_f.ops.message.eis.node.items.Oid;
import jp.co.ntt_f.ops.message.eis.node.items.SotiId;
import jp.co.ntt_f.ops.snmp.base.InfoResponseBO;
import jp.co.ntt_f.ops.snmp.base.InfoResponseDetailBO;
import jp.co.ntt_f.ops.snmp.common.bizcomponent.snmpsend.SNMPMeasurementSendBC;
import jp.co.ntt_f.ops.snmp.common.constants.SNMPErrStatConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 定間隔計測値送信処理クラスです。</p>
 * <p>[詳 細] 定間隔計測要求中の場合、計測値情報を計測情報収集サーバ・定間隔計測採取機能に送信します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/28 CWK2-0122 FC 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 兼子 英明
 * @author 2006/04/28 鈴木 加奈 CWK2-0122 FC バグ修正
 */
public class RegIntMeasValSendBC extends AbstractMonitorMediationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasValSendBC.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "定間隔計測値送信処理";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(RegIntMeasValSendBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public RegIntMeasValSendBC(BusinessComponentContext context) {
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
            MHH.debug("|" + FUNCTION_NAME + "| 処理開始");
        }

        // ＳＮＭＰ装置接続応答情報のBO作成
        InfoResponseBO response
        = (InfoResponseBO)context.get(SNMPInfoCollectMessage.RESPONSE_MESSAGE_KEY);
        // 計測情報のListの取得
        List measlist = (List)context.get(MeasInfoGetBO.MEAS_LIST_MSG_KEY);
        // 装置情報の取得
        EquipInfoGetBO equipinfo = (EquipInfoGetBO)context.get(EquipInfoGetBO.MESSAGE_KEY);

        List detail = response.getDetail();
        // ＳＮＭＰ定間隔計測採取情報電文の編集
        SnmpRegIntMeasExtrInfoGroupList snmpRegIntMeasExtrInfoGroupList = new SnmpRegIntMeasExtrInfoGroupList();

        // ＳＮＭＰ装置接続応答情報・取得件数分、処理を繰り返す。
        for (int i = 0; i < detail.size(); i++) {
            InfoResponseDetailBO rowdetail = (InfoResponseDetailBO)detail.get(i);
            // ＯＩＤ種別が計測値のデータのみ対象
            if (!rowdetail.getOidType().equals(OIDSbtConstants.MEASUREMENT)) {
                continue;
            }
            SnmpRegIntMeasExtrInfoGroup snmpRegIntMeasExtrInfoGroup = new SnmpRegIntMeasExtrInfoGroup();
            for (int j = 0; j < measlist.size(); j++) {
                MeasInfoGetBO item = (MeasInfoGetBO)measlist.get(j);
                if (item.getOid().equals(rowdetail.getOid())) {
                    // 監視装置ＩＤ
                    snmpRegIntMeasExtrInfoGroup.setSotiId(new SotiId(response.getSotiId()));
                    // 計測内容ＣＤ
                    snmpRegIntMeasExtrInfoGroup.setKeisokuCd(new KeisokuCd(item.getKeisokuCd()));
                    // 計測単位ＣＤ
                    snmpRegIntMeasExtrInfoGroup.setKeisokutaniCd(
                            new KeisokutaniCd(item.getKeisokutaniCd()));
                    // 計測端子種別ＣＤ
                    snmpRegIntMeasExtrInfoGroup.setKeisokutansisbtCd(
                            new KeisokutansisbtCd(item.getKeisokutansisbtCd()));
                    if (rowdetail.getSnmpErrorStatus().equals(SNMPErrStatConstants.NOMAL)) {
                        // 正常の場合
                        CalcMeasValJudge calcMeacVal = new CalcMeasValJudge(rowdetail.getOidValue(),
                                                                            item.getKyokusei(),
                                                                            item.getBairitu(),
                                                                            item.getKeisokutansisbtCd());

                        // 極性
                        snmpRegIntMeasExtrInfoGroup.setKyokusei(new Kyokusei(item.getKyokusei()));
                        // 計測値
                        // CWK2-0122 FC 修正行
//                        snmpRegIntMeasExtrInfoGroup.setKeisoku(new Keisoku(calcMeacVal.getKeisoku2()));
                        snmpRegIntMeasExtrInfoGroup.setKeisoku(new Keisoku(calcMeacVal.getKeisoku()));
                        // 計測値エラーコード(計測値異常)
                        snmpRegIntMeasExtrInfoGroup.setKeisokuErrCd(calcMeacVal.getKeisokuErrCd());
                    } else if (rowdetail.getSnmpErrorStatus().equals(SNMPErrStatConstants.ERROR)) {
                        // 通信エ異常の場合
                        // 計測値エラーコード
                        snmpRegIntMeasExtrInfoGroup.setKeisokuErrCd(KeisokuErrCd.COMM_TRBL);
                        // 計測値
                        snmpRegIntMeasExtrInfoGroup.setKeisoku(new Keisoku(""));
                    } else {
                        // 正常又は通信異常以外の場合
                        // 計測値エラーコード
                        snmpRegIntMeasExtrInfoGroup.setKeisokuErrCd(KeisokuErrCd.MEAS_IMPOSSIBLE);
                        // 計測値
                        snmpRegIntMeasExtrInfoGroup.setKeisoku(new Keisoku(""));
                    }
                    // ＯＩＤ
                    snmpRegIntMeasExtrInfoGroup.setOid(new Oid(item.getOid()));

                    snmpRegIntMeasExtrInfoGroupList.add(snmpRegIntMeasExtrInfoGroup);
                }
            }
        }
        if (snmpRegIntMeasExtrInfoGroupList.size() < 1) {
            // 処理を終了する。
            return;
        }
        // ＳＮＭＰ定間隔計測採取情報電文の生成
        SnmpRegIntMeasExtrInfoBO snmpRegIntMeasExtrInfoBO = new SnmpRegIntMeasExtrInfoBO();

        // ビルＩＤ
        snmpRegIntMeasExtrInfoBO.setBillId(new BillId(equipinfo.getBillId()));
        // 時計情報
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
        snmpRegIntMeasExtrInfoBO.setClockInfo(new ClockInfo(sdf.format(response.getLastGetTime())));
        // エラーコード
        snmpRegIntMeasExtrInfoBO.setErrCd(ErrCd.NORMAL);
        // 計測間隔
        snmpRegIntMeasExtrInfoBO.setMeasInterval(new MeasInterval(Short.valueOf("30").shortValue()));

        // 東西ＯＰＣ識別ＣＤ
        snmpRegIntMeasExtrInfoBO.setOpcSbtCd(new OpcSbtCd(response.getOpcSbtCd()));
        // 送信元機能ＩＤ
        snmpRegIntMeasExtrInfoBO.setSenderFunctionId(new SenderFunctionId(FunctionConstants.SNMP_COLLECT_ID));
        // 送信元機能名
        snmpRegIntMeasExtrInfoBO.setSenderFunctionName(new SenderFunctionName(FunctionConstants.SNMP_COLLECT_NM));

        if (snmpRegIntMeasExtrInfoGroupList != null) {
            // ＳＮＭＰ定間隔計測採取情報電文繰り返し部のリスト
            snmpRegIntMeasExtrInfoBO.setGroupList(snmpRegIntMeasExtrInfoGroupList);
        }

        // 電文送信依頼を行う。
        if (MHH.isDebug()) {
            MHH.debug("|" + FUNCTION_NAME + "| 送信電文 >>>" + snmpRegIntMeasExtrInfoBO.toString());
        }
        context.put(SendMessageKeyConstants.SEND_MSG_KEY, snmpRegIntMeasExtrInfoBO);
        IBusinessComponent snmpMeasurementSendBC = new SNMPMeasurementSendBC(context);
        snmpMeasurementSendBC.action();

        if (MHH.isDebug()) {
            MHH.debug("|" + FUNCTION_NAME + "| 処理終了");
        }

    }

}

/*
 * $Log: RegIntMeasValSendBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

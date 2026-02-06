package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.msgctrl.commtrbl;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.items.common.CenterDivId;
import jp.co.ntt_f.ops.base.message.eis.items.node.EisMessageId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
// 故障管理ID:0001923 追加開始
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
// 故障管理ID:0001923 追加終了
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// CWK2-0187 PT2 追加行
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.TushinCdConstants;
// CWK2-0187 PT2 追加行
//v3_2-16,35 追加開始
import jp.co.ntt_f.ops.common.bizcomponent.supportautoissue.SupportAutoIssueSelectDAO;
import jp.co.ntt_f.ops.common.bizcomponent.supportautoissue.SupportAutoIssueSelectInputBO;
import jp.co.ntt_f.ops.common.bizcomponent.supportclassification.SupportInfoCenterSelectDAO;
import jp.co.ntt_f.ops.common.bizcomponent.supportclassification.SupportInfoSelectInputBO;
import jp.co.ntt_f.ops.common.bizcomponent.supportclassification.SupportInfoSelectResultBO;
//v3_2-16,35 追加終了
import jp.co.ntt_f.ops.common.constants.TusinFlgConstants;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.AbstractMonitorMediationBC;
import jp.co.ntt_f.ops.mediation.common.constants.FunctionConstants;
import jp.co.ntt_f.ops.mediation.common.constants.MessageIdConstants;
import jp.co.ntt_f.ops.message.eis.node.MsgAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.group.AlarmInfoList;
import jp.co.ntt_f.ops.message.eis.node.group.MURECommAlarmInfoBO;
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
import jp.co.ntt_f.ops.message.eis.node.items.KeihodtSbt;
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
import jp.co.ntt_f.ops.message.eis.node.items.TaioubunruiCd;
import jp.co.ntt_f.ops.message.eis.node.items.TaioubunruiNm;
import jp.co.ntt_f.ops.message.eis.node.items.TikitansiSbtCd;
// CWK2-0187 PT2 追加行
import jp.co.ntt_f.ops.message.eis.node.items.TusinSvOperationFlg;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] ＭＵＲＥ通信異常警報電文生成クラスです。</p>
 * <p>[詳 細] ＭＵＲＥ接続機能により呼び出されます。
 *            センタ接続装置ＩＤ、通信異常ＣＤをキーとして、
 *            ＭＵＲＥ情報、通信異常情報を取得します。
 *            取得した情報をＭＵＲＥ通信異常警報電文に設定します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
 * <P>[履 歴] 2006/06/19 CWK2-0187 PT2 対応。
 *            2008/01/09 v3_2-16,35 変更
 *            2013/07/16 故障管理ID:0001923 対応。</p>
 * <p>Copyright(c) 2005, 2013 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 * @author 2006/06/19 鈴木 加奈 CWK2-0187 PT2 故障対応
 * @author 2008/01/09 李 哲換 v3_2-16,35 変更
 * @author 2013/07/16 林 範そく 故障管理ID:0001923 故障対応
 */
public final class MUREConnectTrblBC extends AbstractMonitorMediationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MUREConnectTrblBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * MURE通信異常電文をコンテキストにマッピングする際のキーです。
     */
    public static final String MURE_COMM_TRBL_MSG_KEY = "MURE_COMM_TRBL_MSG_KEY";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＭＵＲＥ接続異常編集処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(MUREConnectTrblBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MUREConnectTrblBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newContext 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext newContext)
        throws BusinessComponentException, EscapeBusinessComponentException {

        //コネクションの取得
        DBConnection conn = (DBConnection)newContext.get(DB_CONNECTION_KEY);

        try {

            //ＭＵＲＥ通信異常電文から情報取得
            MUREConnectTrblBO mureCommTrbl
                = (MUREConnectTrblBO) newContext.get(MUREConnectTrblBO.MESSAGE_KEY);

            //ＭＵＲＥ情報検索キー設定
            MUREInfoSelectBO mureInfo = new MUREInfoSelectBO();
            mureInfo.setCenterDivId(mureCommTrbl.getCenterDivId().getValue());
            //ＭＵＲＥ情報検索処理
            MUREInfoSelectDAO mureDAO = new MUREInfoSelectDAO();
            List mureList = (List) mureDAO.select(conn, mureInfo);
            //ＭＵＲＥ情報が取得できなかった場合はログを出力して処理終了
            if (mureList.isEmpty()) {
                String [] messageValues =
                {"センタ接続装置（ビル、ブロック支店、県域支店、サービスセンタ、"
                        + "資産管理会社、資産管理事業所、設置フロア、対応分類）"
                        , "センタ接続装置ＩＤ = " + mureInfo.getCenterDivId()};
                writeNoDataLog(messageValues);
                return;
            }

            //通信異常情報検索キー設定
            TushinSelectBO tushinInfo = new TushinSelectBO();
            tushinInfo.setTushinCd(TushinCdConstants.MURE_COMM_TRBL);
            //通信異常情報検索処理
            TushinSelectDAO tushinDAO = new TushinSelectDAO();
            List commList = (List) tushinDAO.select(conn, tushinInfo);
            //通信異常情報が取得できなかった場合はログを出力して処理終了
            if (commList.isEmpty()) {
                String [] messageValues =
                {"通信異常（警報種別）", "通信異常ＣＤ = " + tushinInfo.getTushinCd()};
                writeNoDataLog(messageValues);
                return;
            }

            MURECommAlarmInfoBO mureCommTrblAlarm = new MURECommAlarmInfoBO();

            //ＭＵＲＥ情報取得
            mureInfo = (MUREInfoSelectBO) mureList.get(0);

            //ＭＵＲＥ通信異常電文にＭＵＲＥ情報設定
            mureCommTrblAlarm.setTikitansiSbtCd(TikitansiSbtCd.GENERAL);
            // v3_2-35 削除開始
            //mureCommTrblAlarm.setTaioubunruiCd(new TaioubunruiCd(mureInfo.getTaioubunruiCd()));
            //mureCommTrblAlarm.setTaioubunruiNm(new TaioubunruiNm(mureInfo.getTaioubunruiNm()));
            // v3_2-35 削除終了
            mureCommTrblAlarm.setCenterDivId(new CenterDivId(mureInfo.getCenterDivId()));
            mureCommTrblAlarm.setBillId(new BillId(mureInfo.getBillId()));
            mureCommTrblAlarm.setBillRid(new BillRid(mureInfo.getBillRid()));
            mureCommTrblAlarm.setBlrankCd(new BlrankCd(mureInfo.getBlrankCd()));
            mureCommTrblAlarm.setSisnkaiBkRid(new SisnkaiRid(mureInfo.getSisnkaiBkRid()));
            mureCommTrblAlarm.setSotiId(new SotiId(mureInfo.getSotiId()));
            mureCommTrblAlarm.setKsouchiRid(new KsouchiRid(mureInfo.getKsouchiRid()));
            mureCommTrblAlarm.setSitenCd(new SitenCd(mureInfo.getSitenCd()));
            mureCommTrblAlarm.setSitenRid(new SitenRid(mureInfo.getSitenRid()));
            mureCommTrblAlarm.setEigyoCd(new EigyoCd(mureInfo.getEigyoCd()));
            mureCommTrblAlarm.setEigyoRid(new EigyoRid(mureInfo.getEigyoRid()));
            mureCommTrblAlarm.setScCd(new ScCd(mureInfo.getScCd()));
            mureCommTrblAlarm.setScRid(new ScRid(mureInfo.getScRid()));
            mureCommTrblAlarm.setFloorCd(new FloorCd(mureInfo.getFloorCd()));
            mureCommTrblAlarm.setFloorNm(new FloorNm(mureInfo.getFloorNm()));
            mureCommTrblAlarm.setSisnkaiSoCd(new SisnkaiCd(mureInfo.getSisnkaiSoCd()));
            mureCommTrblAlarm.setSisnkaiSoRid(new SisnkaiRid(mureInfo.getSisnkaiSoRid()));
            mureCommTrblAlarm.setSisnjghbCd(new SisnjghbCd(mureInfo.getSisnjghbCd()));
            mureCommTrblAlarm.setSisnjgbuCd(new SisnjgbuCd(mureInfo.getSisnjgbuCd()));
            mureCommTrblAlarm.setSisnjgshCd(new SisnjgshCd(mureInfo.getSisnjgshCd()));
            mureCommTrblAlarm.setSisnjgshRid(new SisnjgshRid(mureInfo.getSisnjgshRid()));
            // CWK2-0187 PT2 追加開始
            // 通信サーバ操作フラグの設定
            String ipAdress = mureInfo.getIpAdress();
            int tusinFlg = NullValueConstants.INT_NULL;
            if (ipAdress.equals(mureInfo.getPrimIpAdress())) {
                // 接続中通信サーバがプライマリ通信サーバの場合
                tusinFlg = mureInfo.getPrimTusinFlg();

            } else {
                tusinFlg = mureInfo.getScndTusinFlg();

            }

            if (tusinFlg == TusinFlgConstants.MONITORING
                    || tusinFlg == TusinFlgConstants.MONITOR_WAIT) {
                // 通信サーバ状態フラグが監視中、又は監視待機の場合
                mureCommTrblAlarm.setTusinSvOperationFlg(TusinSvOperationFlg.NOMAL);

            } else {
                // 故障管理ID:0001923 変更開始
                String fromIpAddress = (String) newContext.get(HOST_ADDRESS_KEY);
                String toIpAddress = AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS);
                if ((tusinFlg == TusinFlgConstants.CLOSE)
                        && (!fromIpAddress.equals(toIpAddress))) {
                    //  サーバ間ヘルスチェック異常時の場合
                    mureCommTrblAlarm.setTusinSvOperationFlg(TusinSvOperationFlg.NOMAL);
                } else {
                    mureCommTrblAlarm.setTusinSvOperationFlg(TusinSvOperationFlg.OPERATION);
                }
                // 故障管理ID:0001923 変更終了

            }
            // CWK2-0187 PT2 追加終了

            //通信異常情報取得
            TushinInfoBO commTrblAlarm = (TushinInfoBO) commList.get(0);

            //ＭＵＲＥ通信異常電文に通信異常情報を設定
            mureCommTrblAlarm.setKeihouCd(commTrblAlarm.getKeihouCd());
            mureCommTrblAlarm.setKeihouNm(commTrblAlarm.getKeihouNm());
            mureCommTrblAlarm.setKeihouSbtCd(commTrblAlarm.getKeihouSbtCd());
            mureCommTrblAlarm.setKeihouSbtNm(commTrblAlarm.getKeihouSbtNm());
            mureCommTrblAlarm.setKeihoSibtCd(commTrblAlarm.getKeihoSibtCd());
            mureCommTrblAlarm.setKeihoSistCd(commTrblAlarm.getKeihoSistCd());
            mureCommTrblAlarm.setTidenMskFlg(commTrblAlarm.getTidenMskFlg());
            mureCommTrblAlarm.setKeihoMskFlg(commTrblAlarm.getKeihoMskFlg());

            //ＭＵＲＥ通信異常電文から取得した情報の設定
            mureCommTrblAlarm.setMsgKind(MsgKind.MURE_COMM_KIND); //電文種別
            if (mureCommTrbl.getCommStatus().isAbnormal()) {      //発生・復旧フラグ
                mureCommTrblAlarm.setHeHuFlg(HeHuFlg.GEN);
            } else if (mureCommTrbl.getCommStatus().isNormal()) {
                mureCommTrblAlarm.setHeHuFlg(HeHuFlg.REST);
            }
            mureCommTrblAlarm.setKeihodtSbt(KeihodtSbt.CHG);               //警報日時識別
            mureCommTrblAlarm.setMbFlg(MbFlg.MKEI);                        //Ｍ系・簡易ＲＥ識別フラグ
            mureCommTrblAlarm.setProcResult(mureCommTrbl.getProcResult()); //処理結果
            mureCommTrblAlarm.setErrCd(mureCommTrbl.getErrCode());         //エラーコード
            mureCommTrblAlarm.setSinsetuFlg(SinsetuFlg.NOT_EXIST);         //新設中試験モードフラグ
            mureCommTrblAlarm.setAutoDevFlg(AutoDevFlg.NONTARGET);         //自動配信対象フラグ
            // v3_2-16 削除行
            //mureCommTrblAlarm.setAutoTaioFlg(AutoTaioFlg.NON_CORRESPOND);  //自動対応管理フラグ

            // v3_2-16 追加開始
            //自動対応管理フラグを取得し、警報電文に設定する。

            if (mureCommTrblAlarm.getHeHuFlg().isRest()) {
                // 自動対応管理フラグ０（自動発行対象外）を設定
                mureCommTrblAlarm.setAutoTaioFlg(AutoTaioFlg.NON_CORRESPOND);
            } else {

                // 対応自動発行条件要否検索のパラメータ用BO
                SupportAutoIssueSelectInputBO supportAutoIssueSelectInputBO = new SupportAutoIssueSelectInputBO();

                //警報種別CD
                supportAutoIssueSelectInputBO.setKeihousbtCdw(commTrblAlarm.getKeihouSbtCd().getValue());
                //警報識別CD
                supportAutoIssueSelectInputBO.setKeihoSibtCdw(commTrblAlarm.getKeihoSibtCd().getValue());
                //警報識別詳細CD
                supportAutoIssueSelectInputBO.setKeihoSistCdw(commTrblAlarm.getKeihoSistCd().getValue());

                // 対応自動発行条件要否検索処理
                SupportAutoIssueSelectDAO supportAutoIssueSelectDAO = new SupportAutoIssueSelectDAO(null);

                List dbSupportAutoIssueSelectList;

                // 対応自動発行条件要否検索クラスの実行
                dbSupportAutoIssueSelectList = (List)supportAutoIssueSelectDAO
                    .select(conn, supportAutoIssueSelectInputBO);

                if (((Integer)dbSupportAutoIssueSelectList.get(0)).intValue() > 0) {
                    // 自動対応管理フラグ１（自動発行対象）を設定
                    mureCommTrblAlarm.setAutoTaioFlg(AutoTaioFlg.AUTO_CORRESPOND);
                } else {
                    // 自動対応管理フラグ０（自動発行対象外）を設定
                    mureCommTrblAlarm.setAutoTaioFlg(AutoTaioFlg.NON_CORRESPOND);
                }
            }

            // v3_2-16 追加終了

            // v3_2-35 追加開始
            /*
             * 対応分類ＣＤ、対応分類名称を取得し、警報電文に設定する。
             */
            // 対応分類情報検索のパラメータ用BO
            SupportInfoSelectInputBO supportInfoSelectInputBO = new SupportInfoSelectInputBO();
            //センタ接続装置ＩＤ
            supportInfoSelectInputBO.setCenterDivId(mureInfo.getSotiId());
            //監視装置ID
            supportInfoSelectInputBO.setSotiId(mureInfo.getSotiId());
            //資産管理会社CD(ビル)
            supportInfoSelectInputBO.setSisnkaiBillCd(mureInfo.getSisnkaiBillCd());
            //資産管理会社CD(装置)
            supportInfoSelectInputBO.setSisnkaiSotCdw(mureInfo.getSisnkaiSoCd());
            //ビルID
            supportInfoSelectInputBO.setBillIdw(mureInfo.getBillId());
            //警報種別CD
            supportInfoSelectInputBO.setKeihousbtCdw(commTrblAlarm.getKeihouSbtCd().getValue());
            //警報内容CD
            supportInfoSelectInputBO.setKeihouCdw(commTrblAlarm.getKeihouCd().getValue());
            //警報識別CD
            supportInfoSelectInputBO.setKeihoSibtCdw(commTrblAlarm.getKeihoSibtCd().getValue());
            //警報識別詳細CD
            supportInfoSelectInputBO.setKeihoSistCdw(commTrblAlarm.getKeihoSistCd().getValue());

            // 対応分類情報検索処理
            SupportInfoCenterSelectDAO supportInfoCenterSelectDAO = new SupportInfoCenterSelectDAO(null);

            List dbSupportInfoCenterSelectList;

            // 対応分類情報検索クラスの実行
            dbSupportInfoCenterSelectList = (List)supportInfoCenterSelectDAO.select(conn, supportInfoSelectInputBO);

            SupportInfoSelectResultBO supportInfoSelectResultBO = (SupportInfoSelectResultBO)
                dbSupportInfoCenterSelectList.get(0);

            //対応分類ＣＤ
            mureCommTrblAlarm.setTaioubunruiCd(new TaioubunruiCd(supportInfoSelectResultBO.getTaioubunruiCd()));
            //対応分類名称
            mureCommTrblAlarm.setTaioubunruiNm(new TaioubunruiNm(supportInfoSelectResultBO.getTaioubunruiNm()));

            // v3_2-35 追加終了

            //ＭＵＲＥ通信異常警報を警報情報リストに設定
            AlarmInfoList alarmInfoList = new AlarmInfoList();
            alarmInfoList.add(mureCommTrblAlarm);

            //警報電文設定
            MsgAlarmInfoBO msgAlarmInfo = new MsgAlarmInfoBO();
            msgAlarmInfo.setMsgKind(MsgKind.MURE_COMM_KIND);        //電文種別
            msgAlarmInfo.setClockInfo(mureCommTrbl.getClockInfo()); //時計情報
            msgAlarmInfo.setAlarmInfoList(alarmInfoList);           //警報情報リスト

            //電文共通ヘッダ設定
            msgAlarmInfo.setEisMessageId(new EisMessageId(MessageIdConstants.MURE_COMM)); //電文ＩＤ
            msgAlarmInfo.setOpcSbtCd(mureCommTrbl.getOpcSbtCd());                         //東西ＯＰＣ識別ＣＤ
            msgAlarmInfo.setSenderFunctionName(new SenderFunctionName(FunctionConstants.COMM_TRBL_NM));    //送信元機能名
            msgAlarmInfo.setSenderFunctionId(new SenderFunctionId(FunctionConstants.COMM_TRBL_ID));

            //コンテキストに設定
            newContext.put(MURE_COMM_TRBL_MSG_KEY, msgAlarmInfo);

            if (MHH.isDebug()) {
                MHH.debug(msgAlarmInfo.toString());
            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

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

}

/*
 * $Log: MUREConnectTrblBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
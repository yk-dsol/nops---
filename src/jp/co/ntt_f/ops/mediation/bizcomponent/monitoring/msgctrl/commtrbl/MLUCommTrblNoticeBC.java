package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.msgctrl.commtrbl;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.message.eis.IValidatable;
import jp.co.ntt_f.ops.base.message.eis.items.common.CenterDivId;
import jp.co.ntt_f.ops.base.message.eis.items.node.EisMessageId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
// CWK2-0040 FC2 削除行
//import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.bizcomponent.data.RgltStateConstants;
//v3_2-16,35 追加開始
import jp.co.ntt_f.ops.common.bizcomponent.supportautoissue.SupportAutoIssueSelectDAO;
import jp.co.ntt_f.ops.common.bizcomponent.supportautoissue.SupportAutoIssueSelectInputBO;
import jp.co.ntt_f.ops.common.bizcomponent.supportclassification.SupportInfoSelectInputBO;
import jp.co.ntt_f.ops.common.bizcomponent.supportclassification.SupportInfoSelectResultBO;
import jp.co.ntt_f.ops.common.bizcomponent.supportclassification.SupportInfoUnitSelectDAO;
//v3_2-16,35 追加終了
import jp.co.ntt_f.ops.common.constants.RgltStateProcessDivConstants;
import jp.co.ntt_f.ops.common.constants.TushinCdConstants;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.AbstractMonitorMediationBC;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.util.RgltStateCheckBC;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.util.RgltStateCheckBO;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.monitorcomm.MsgSendReqBC;
import jp.co.ntt_f.ops.mediation.common.constants.FunctionConstants;
import jp.co.ntt_f.ops.mediation.common.constants.MessageIdConstants;
import jp.co.ntt_f.ops.mediation.common.constants.SendMessageKeyConstants;
import jp.co.ntt_f.ops.message.eis.mure.MLUCommTrblNoticeBO;
import jp.co.ntt_f.ops.message.eis.node.MsgAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.group.AlarmInfoList;
import jp.co.ntt_f.ops.message.eis.node.group.UNITCommAlarmInfoBO;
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
import jp.co.ntt_f.ops.message.eis.node.items.XferId;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] Ｍ／Ｌ－Ｕ通信異常警報電文生成クラスです。</p>
 * <p>[詳 細] Ｍ／Ｌ－Ｕホスト名、センタ接続装置ＩＤ、通信異常ＣＤをキーとして、
 *            情報転送装置ユニット情報、通信異常情報を取得します。
 *            取得した情報をユニット通信異常警報電文に設定します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/08 CWK2-0040 FC2 対応。</p>
 * <p>        2006/09/06 CWK2-0151 MA 対応。</p>
 * <p>        2008/01/09 v3_2-16,35 変更</p>
 * <p>Copyright(c) 2005, 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 * @author 2006/08/08 鈴木 加奈 CWK2-0040 FC2 故障対応
 * @author 2006/09/06 津崎 真一 CWK2-0151 MA 故障対応
 * @author 2008/01/09 李 哲換 v3_2-16,35 変更
 */
public final class MLUCommTrblNoticeBC extends AbstractMonitorMediationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MLUCommTrblNoticeBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ユニット通信異常をコンテキストにマッピングする際のキーです。
     */
    public static final String MLU_COMM_TRBL = "MLU_COMM_TRBL";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "Ｍ／Ｌ－Ｕ通信異常通知編集処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(MLUCommTrblNoticeBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MLUCommTrblNoticeBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 入力チェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newContext 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 入力チェック実行に失敗した場合
     * @throws EscapeBusinessComponentException 入力チェック実行に失敗した場合
     */
    protected void validate(BusinessComponentContext newContext)
        throws BusinessComponentException, EscapeBusinessComponentException {

        IValidatable receivedMessage =
            (IValidatable) newContext.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        // 不正電文の場合は処理異常ログを出力し処理終了
        if (!receivedMessage.isValid()) {
            writeMsgValidLog();
            throw new EscapeBusinessComponentException();
        }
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
        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 開始");
        }

        try {

            // コネクションの取得
            DBConnection conn = (DBConnection)newContext.get(DB_CONNECTION_KEY);

            // ＭＬＵ通信異常電文のコンテキストを取得
            MLUCommTrblNoticeBO mluNotice =
                (MLUCommTrblNoticeBO) newContext.get(IEisMessage.RECEIVED_MESSAGE_KEY);

            // ホスト名なしの場合、情報ログを出力し処理終了
            if (mluNotice.getMLUHostName().getValue().trim().length() == 0) {
                // CWK2-0040 FC2 修正行
                //InformationLogHelper logHelper = new InformationLogHelper();
                WarningLogHelper logHelper = new WarningLogHelper();
                logHelper.setExecutorName(FunctionConstants.COMM_TRBL_ID);
                logHelper.setUserId(null);
                logHelper.setMessageId("LA00017");
                String [] messageValues = {FunctionConstants.COMM_TRBL_NM};
                logHelper.setMessageValues(messageValues);
                logHelper.writeLog();
                throw new EscapeBusinessComponentException();
            }

            // 2. REが「業務規制中」となっている場合、受信電文を破棄する。
            // 2.1 業務規制状態チェック処理を呼び出す。
            // 業務規制状態チェック処理入力パラメータ編集
            RgltStateCheckBO rgltBo = new RgltStateCheckBO();
            rgltBo.setProcessDiv(RgltStateProcessDivConstants.UNIT);                 // 処理区分：ユニット
            rgltBo.setCenterDivId(mluNotice.getCenterDivId().getValue());            // センタ接続装置ID
            rgltBo.setTushinHostNm(mluNotice.getMLUHostName().getValue().trim());    // ホスト名称
            newContext.put(RgltStateCheckBO.RGLTSTATE_MESSAGE_KEY, rgltBo);
            new RgltStateCheckBC(newContext).action();
            rgltBo = (RgltStateCheckBO)newContext.get(RgltStateCheckBO.RGLTSTATE_MESSAGE_KEY);
            // 2.2 チェック結果が「電文破棄対象」の場合、処理を終了する。
            if (rgltBo.getRgltState() == RgltStateConstants.REGULATION) {
                if (MHH.isDebug()) {
                    MHH.debug("業務規制中の為、電文を破棄して処理を終了します");
                }
                return;
            }

            // ユニット情報検索キー設定
            UNITInfoSelectBO unitInfo = new UNITInfoSelectBO();
            unitInfo.setHostNm(mluNotice.getMLUHostName().getValue());
            unitInfo.setCenterDivId(mluNotice.getCenterDivId().getValue());

            // ユニット情報検索処理
            UNITChgInfoSelectDAO unitDAO = new UNITChgInfoSelectDAO();
            List unitList = (List) unitDAO.select(conn, unitInfo);

            // ユニット情報が取得できなかった場合はログを出力して処理終了
            if (unitList.isEmpty()) {
// CWK2-0151 MA 削除開始
                //String [] messageValues =
                //{"情報転送装置ユニット（ビル、ブロック支店、県域支店、サービスセンタ、"
                //        + "資産管理会社、資産管理事業所、設置フロア、対応分類）"
                //        , "センタ接続装置ＩＤ = " + unitInfo.getCenterDivId()
                //        + "、ホスト名 = " + unitInfo.getHostNm()};
                //writeNoDataLog(messageValues);
// CWK2-0151 MA 削除終了
                throw new EscapeBusinessComponentException();
            }

            UNITCommAlarmInfoBO unitCommTrblAlarm = new UNITCommAlarmInfoBO();

            // ユニット情報取得
            unitInfo = (UNITInfoSelectBO) unitList.get(0);

            // ユニット通信異常電文にユニット情報設定
            unitCommTrblAlarm.setTikitansiSbtCd(TikitansiSbtCd.GENERAL);
            // v3_2-35 削除開始
            //unitCommTrblAlarm.setTaioubunruiCd(new TaioubunruiCd(unitInfo.getTaioubunruiCd()));
            //unitCommTrblAlarm.setTaioubunruiNm(new TaioubunruiNm(unitInfo.getTaioubunruiNm()));
            // v3_2-35 削除終了
            unitCommTrblAlarm.setCenterDivId(new CenterDivId(unitInfo.getCenterDivId()));
            unitCommTrblAlarm.setXferId(new XferId(unitInfo.getXferId()));
            unitCommTrblAlarm.setBillId(new BillId(unitInfo.getBillId()));
            unitCommTrblAlarm.setBillRid(new BillRid(unitInfo.getBillRid()));
            unitCommTrblAlarm.setBlrankCd(new BlrankCd(unitInfo.getBlrankCd()));
            unitCommTrblAlarm.setSisnkaiBkRid(new SisnkaiRid(unitInfo.getSisnkaiBkRid()));
            unitCommTrblAlarm.setSotiId(new SotiId(unitInfo.getSotiId()));
            unitCommTrblAlarm.setKsouchiRid(new KsouchiRid(unitInfo.getKsouchiRid()));
            unitCommTrblAlarm.setSitenCd(new SitenCd(unitInfo.getSitenCd()));
            unitCommTrblAlarm.setSitenRid(new SitenRid(unitInfo.getSitenRid()));
            unitCommTrblAlarm.setEigyoCd(new EigyoCd(unitInfo.getEigyoCd()));
            unitCommTrblAlarm.setEigyoRid(new EigyoRid(unitInfo.getEigyoRid()));
            unitCommTrblAlarm.setScCd(new ScCd(unitInfo.getScCd()));
            unitCommTrblAlarm.setScRid(new ScRid(unitInfo.getScRid()));
            unitCommTrblAlarm.setFloorCd(new FloorCd(unitInfo.getFloorCd()));
            unitCommTrblAlarm.setFloorNm(new FloorNm(unitInfo.getFloorNm()));
            unitCommTrblAlarm.setSisnkaiSoCd(new SisnkaiCd(unitInfo.getSisnkaiSoCd()));
            unitCommTrblAlarm.setSisnkaiSoRid(new SisnkaiRid(unitInfo.getSisnkaiSoRid()));
            unitCommTrblAlarm.setSisnjghbCd(new SisnjghbCd(unitInfo.getSisnjghbCd()));
            unitCommTrblAlarm.setSisnjgbuCd(new SisnjgbuCd(unitInfo.getSisnjgbuCd()));
            unitCommTrblAlarm.setSisnjgshCd(new SisnjgshCd(unitInfo.getSisnjgshCd()));
            unitCommTrblAlarm.setSisnjgshRid(new SisnjgshRid(unitInfo.getSisnjgshRid()));

            // 通信異常情報検索キー設定
            TushinSelectBO commInfo = new TushinSelectBO();
            commInfo.setTushinCd(TushinCdConstants.MLU_COMM_TRBL);

            // 通信異常情報検索処理
            TushinSelectDAO tushinDAO = new TushinSelectDAO();
            List commList = (List) tushinDAO.select(conn, commInfo);

            // 通信異常情報が取得できなかった場合はログを出力して処理終了
            if (commList.isEmpty()) {
                String [] messageValues =
                {"通信異常（警報種別）", "通信異常ＣＤ = " + commInfo.getTushinCd()};
                writeNoDataLog(messageValues);
                throw new EscapeBusinessComponentException();
            }

            // 通信異常情報取得
            TushinInfoBO commTrblAlarm = (TushinInfoBO) commList.get(0);

            // ユニット通信異常電文に設定
            unitCommTrblAlarm.setKeihouCd(commTrblAlarm.getKeihouCd());
            unitCommTrblAlarm.setKeihouNm(commTrblAlarm.getKeihouNm());
            unitCommTrblAlarm.setKeihouSbtCd(commTrblAlarm.getKeihouSbtCd());
            unitCommTrblAlarm.setKeihouSbtNm(commTrblAlarm.getKeihouSbtNm());
            unitCommTrblAlarm.setKeihoSibtCd(commTrblAlarm.getKeihoSibtCd());
            unitCommTrblAlarm.setKeihoSistCd(commTrblAlarm.getKeihoSistCd());
            unitCommTrblAlarm.setTidenMskFlg(commTrblAlarm.getTidenMskFlg());
            unitCommTrblAlarm.setKeihoMskFlg(commTrblAlarm.getKeihoMskFlg());

            // 各設定項目設定
            unitCommTrblAlarm.setMsgKind(MsgKind.UNIT_COMM_KIND); // 電文種別
            if (mluNotice.getCommStatus().isAbnormal()) {         // 発生・復旧フラグ
                unitCommTrblAlarm.setHeHuFlg(HeHuFlg.GEN);
            } else if (mluNotice.getCommStatus().isNormal()) {
                unitCommTrblAlarm.setHeHuFlg(HeHuFlg.REST);
            }
            unitCommTrblAlarm.setKeihodtSbt(KeihodtSbt.CHG);            // 警報日時識別
            unitCommTrblAlarm.setMbFlg(MbFlg.MKEI);                     // Ｍ系・簡易ＲＥ識別フラグ
            unitCommTrblAlarm.setProcResult(mluNotice.getProcResult()); // 処理結果
            unitCommTrblAlarm.setErrCd(mluNotice.getErrCode());         // エラーコード
            unitCommTrblAlarm.setSinsetuFlg(SinsetuFlg.NOT_EXIST);      // 新設中試験モードフラグ
            unitCommTrblAlarm.setAutoDevFlg(AutoDevFlg.NONTARGET);      // 自動配信対象フラグ
            //v3_2-35 削除行
            //unitCommTrblAlarm.setAutoTaioFlg(AutoTaioFlg.NON_CORRESPOND); // 自動対応管理フラグ

            // v3_2-16 追加開始
            //自動対応管理フラグを取得し、警報電文に設定する。

            if (unitCommTrblAlarm.getHeHuFlg().isRest()) {
                // 自動対応管理フラグ０（自動発行対象外）を設定
                unitCommTrblAlarm.setAutoTaioFlg(AutoTaioFlg.NON_CORRESPOND);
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
                    unitCommTrblAlarm.setAutoTaioFlg(AutoTaioFlg.AUTO_CORRESPOND);
                } else {
                    // 自動対応管理フラグ０（自動発行対象外）を設定
                    unitCommTrblAlarm.setAutoTaioFlg(AutoTaioFlg.NON_CORRESPOND);
                }
            }

            // v3_2-16 追加終了

            // v3_2-35 追加開始
            /*
             * 対応分類ＣＤ、対応分類名称を取得し、警報電文に設定する。
             */
            // 対応分類情報検索のパラメータ用BO
            SupportInfoSelectInputBO supportInfoSelectInputBO = new SupportInfoSelectInputBO();
            //情報転送装置ユニットＩＤ
            supportInfoSelectInputBO.setXferUnitId(unitInfo.getSotiId());
            //監視装置ID
            supportInfoSelectInputBO.setSotiId(unitInfo.getSotiId());
            //資産管理会社CD(ビル)
            supportInfoSelectInputBO.setSisnkaiBillCd(unitInfo.getSisnkaiBillCd());
            //資産管理会社CD(装置)
            supportInfoSelectInputBO.setSisnkaiSotCdw(unitInfo.getSisnkaiSoCd());
            //ビルID
            supportInfoSelectInputBO.setBillIdw(unitInfo.getBillId());
            //警報種別CD
            supportInfoSelectInputBO.setKeihousbtCdw(commTrblAlarm.getKeihouSbtCd().getValue());
            //警報内容CD
            supportInfoSelectInputBO.setKeihouCdw(commTrblAlarm.getKeihouCd().getValue());
            //警報識別CD
            supportInfoSelectInputBO.setKeihoSibtCdw(commTrblAlarm.getKeihoSibtCd().getValue());
            //警報識別詳細CD
            supportInfoSelectInputBO.setKeihoSistCdw(commTrblAlarm.getKeihoSistCd().getValue());

            // 対応分類情報検索処理
            SupportInfoUnitSelectDAO supportInfoUnitSelectDAO = new SupportInfoUnitSelectDAO(null);

            List dbSupportInfoCenterSelectList;

            // 対応分類情報検索クラスの実行
            dbSupportInfoCenterSelectList = (List) supportInfoUnitSelectDAO
                 .select(conn, supportInfoSelectInputBO);

            SupportInfoSelectResultBO supportInfoSelectResultBO = (SupportInfoSelectResultBO)
                dbSupportInfoCenterSelectList.get(0);

            //対応分類ＣＤ
            unitCommTrblAlarm.setTaioubunruiCd(new TaioubunruiCd(supportInfoSelectResultBO.getTaioubunruiCd()));
            //対応分類名称
            unitCommTrblAlarm.setTaioubunruiNm(new TaioubunruiNm(supportInfoSelectResultBO.getTaioubunruiNm()));

            // v3_2-35 追加終了
            // 警報情報リストに設定
            AlarmInfoList alarmInfoList = new AlarmInfoList();
            alarmInfoList.add(unitCommTrblAlarm);

            // 警報情報電文設定
            MsgAlarmInfoBO msgAlarmInfo = new MsgAlarmInfoBO();
            msgAlarmInfo.setMsgKind(MsgKind.UNIT_COMM_KIND);     // 電文種別
            msgAlarmInfo.setClockInfo(mluNotice.getClockInfo()); // 時計情報
            msgAlarmInfo.setAlarmInfoList(alarmInfoList);        // 警報情報リスト

            // 電文共通ヘッダ設定
            msgAlarmInfo.setEisMessageId(new EisMessageId(MessageIdConstants.UNIT_COMM)); // 電文ＩＤ
            msgAlarmInfo.setOpcSbtCd(mluNotice.getOpcSbtCd());                            // 東西ＯＰＣ識別ＣＤ
            msgAlarmInfo.setSenderFunctionName(new SenderFunctionName(FunctionConstants.COMM_TRBL_NM));    // 送信元機能名
            msgAlarmInfo.setSenderFunctionId(new SenderFunctionId(FunctionConstants.COMM_TRBL_ID));

            // コンテキストに設定、電文送信依頼を行う
            newContext.put(SendMessageKeyConstants.SEND_MSG_KEY, msgAlarmInfo);
            IBusinessComponent bc = new MsgSendReqBC(newContext);
            bc.action();

            if (MHH.isDebug()) {
                MHH.debug(msgAlarmInfo.toString());
            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 終了");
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
 * $Log: MLUCommTrblNoticeBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

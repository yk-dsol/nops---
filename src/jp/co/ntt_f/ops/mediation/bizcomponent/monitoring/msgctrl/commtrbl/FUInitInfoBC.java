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
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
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
import jp.co.ntt_f.ops.common.constants.XferUnitSbtConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.AbstractMonitorMediationBC;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.util.RgltStateCheckBC;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.util.RgltStateCheckBO;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.monitorcomm.MsgSendReqBC;
import jp.co.ntt_f.ops.mediation.common.constants.FunctionConstants;
import jp.co.ntt_f.ops.mediation.common.constants.MessageIdConstants;
import jp.co.ntt_f.ops.mediation.common.constants.SendMessageKeyConstants;
import jp.co.ntt_f.ops.message.eis.common.items.REUANo;
import jp.co.ntt_f.ops.message.eis.mure.FUInitInfoBO;
import jp.co.ntt_f.ops.message.eis.mure.InitInfoReqBO;
import jp.co.ntt_f.ops.message.eis.mure.UnitInitInfoReqBO;
import jp.co.ntt_f.ops.message.eis.mure.group.FUHostNameList;
import jp.co.ntt_f.ops.message.eis.mure.group.REUANoList;
import jp.co.ntt_f.ops.message.eis.mure.items.FUHostName;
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
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;

/**
 * <p>[概 要] ＦＵ初期情報警報電文生成クラスです。</p>
 * <p>[詳 細] センタ接続装置ＩＤ、情報転送装置ユニット種別、通信異常ＣＤをキーとして、
 *            情報転送装置ユニット情報、通信異常情報を取得します。
 *            取得した情報をユニット通信異常警報電文に設定します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <P>[履 歴] 2006/09/06 CWK2-0151 MA 対応。
 *            2007/01/19 CWK2-0045S後 対応。
 *            2008/01/09 v3_2-16,35 変更</p>
 * <p>Copyright(c) 2005, 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 * @author 2006/09/06 津崎 真一 CWK2-0151 MA 故障対応
 * @author 2007/01/19 中村 哲也 CWK2-0045S後 対応(解析ログ出力)
 * @author 2008/01/09 李 哲換 v3_2-16,35 変更
 */
public final class FUInitInfoBC extends AbstractMonitorMediationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FUInitInfoBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ユニット通信異常をコンテキストにマッピングする際のキーです。
     */
    public static final String FU_INIT_INFO = "FU_INIT_INFO";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＦＵ初期情報編集処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(FUInitInfoBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public FUInitInfoBC(BusinessComponentContext context) {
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

            // ＦＵ初期情報電文から情報取得
            FUInitInfoBO fuInit = (FUInitInfoBO) newContext.get(IEisMessage.RECEIVED_MESSAGE_KEY);

            // CWK2-0045S後 追加開始
            writeXferPosInfoList(conn, fuInit.getCenterDivId().toString(), "FUInitInfoBC", fuInit.getUserId());
            // CWK2-0045S後 追加終了

            // ＮＧ応答電文受信時はログを出力し処理終了
            if (fuInit.getProcResult().isAbnormal()) {
                if (MHH.isDebug()) {
                    MHH.debug("ＮＧ応答電文を受信しました(エラーコード：" + fuInit.getErrCode().getValue() + ")");
                    MHH.debug(FunctionConstants.COMM_TRBL_NM + "を終了します。");
                }
                // RE初期情報要求電文を送信します。
                requestREInitInfo(newContext);

                throw new EscapeBusinessComponentException();
            }

            // 発生復旧フラグ判定のためＦＵホスト名リストをコピー
            FUHostNameList fuNmList = new FUHostNameList();
            for (int n = 0; n < fuInit.getFUHostNameList().size(); n++) {
                fuNmList.add(fuInit.getFUHostNameList().get(n));
            }

            // 通信異常情報検索キー設定
            TushinSelectBO commInfoSelect = new TushinSelectBO();
            commInfoSelect.setTushinCd(TushinCdConstants.FU_COMM_TRBL);
            // 通信異常情報検索処理
            TushinSelectDAO tushinDAO = new TushinSelectDAO();
            List commList = (List) tushinDAO.select(conn, commInfoSelect);
            // 通信異常情報が取得できなかった場合はログを出力して処理終了
            if (commList.isEmpty()) {
                String [] messageValues =
                {"通信異常（警報種別）", "通信異常ＣＤ = " + commInfoSelect.getTushinCd()};
                writeNoDataLog(messageValues);

                // RE初期情報要求電文を送信します。
                requestREInitInfo(newContext);

                throw new EscapeBusinessComponentException();
            }
            // 通信異常情報取得
            TushinInfoBO commTrblAlarm = (TushinInfoBO) commList.get(0);

            // ユニット情報検索キー（センタ接続装置ＩＤ、情報転送装置ユニット種別）設定
            UNITInfoSelectBO unitInfo = new UNITInfoSelectBO();
            unitInfo.setCenterDivId(fuInit.getCenterDivId().getValue());
            unitInfo.setXferUnitSbt(XferUnitSbtConstants.SBT_FU);
            // ユニット情報検索処理
            UNITInitInfoSelectDAO unitDAO = new UNITInitInfoSelectDAO();
            List unitList = (List) unitDAO.select(conn, unitInfo);
            // ユニット情報が取得できなかった場合はログを出力して処理終了
            if (unitList.isEmpty()) {
// CWK2-0151MA 削除開始
                //String [] messageValues =
                //{"情報転送装置ユニット（ビル、ブロック支店、県域支店、サービスセンタ、"
                //        + "資産管理会社、資産管理事業所、設置フロア、対応分類）"
                //        , "センタ接続装置ＩＤ = " + unitInfo.getCenterDivId()};
                //writeNoDataLog(messageValues);
// CWK2-0151MA 削除終了

                // RE初期情報要求電文を送信します。
                requestREInitInfo(newContext);

                throw new EscapeBusinessComponentException();
            }

            // ユニット通信異常情報を格納するリスト
            AlarmInfoList alarmInfoList = new AlarmInfoList();

            // ユニット通信異常警報電文作成（取得したユニット情報数分）
            for (int i = 0; i < unitList.size(); i++) {

                UNITCommAlarmInfoBO unitCommTrblAlarm = new UNITCommAlarmInfoBO();

                // ユニット情報取得
                unitInfo = (UNITInfoSelectBO) unitList.get(i);

                // 発生・復旧フラグは初期情報電文のリストにある
                // ユニットについては発生、それ以外はNULL(設定しない)。
                // 同時に、マッチしたものは初期情報電文のリストから削除。（注）
                for (int j = 0; j < fuNmList.size(); j++) {
                    FUHostName hostName = (FUHostName) fuNmList.get(j);
                    if (unitInfo.getHostNm().equals(hostName.getValue().trim())) {
                        unitCommTrblAlarm.setHeHuFlg(HeHuFlg.GEN);
                        fuNmList.remove(j);
                        break;
                    }
                }

                // 4.1.1 業務規制状態チェック処理を呼び出す。
                // 業務規制状態チェック処理入力パラメータ編集
                RgltStateCheckBO rgltBo = new RgltStateCheckBO();
                rgltBo.setProcessDiv(RgltStateProcessDivConstants.UNIT);           // 処理区分：ユニット
                rgltBo.setCenterDivId(fuInit.getCenterDivId().toString());      // センタ接続装置ID
                rgltBo.setTushinHostNm(unitInfo.getHostNm());     // ホスト名称
                newContext.put(RgltStateCheckBO.RGLTSTATE_MESSAGE_KEY, rgltBo);
                new RgltStateCheckBC(newContext).action();
                rgltBo = (RgltStateCheckBO)newContext.get(RgltStateCheckBO.RGLTSTATE_MESSAGE_KEY);
                // 4.1.2 チェック結果が「電文破棄対象」の場合、次を処理する。
                if (rgltBo.getRgltState() == RgltStateConstants.REGULATION) {
                    if (MHH.isDebug()) {
                        MHH.debug("業務規制中 ホスト名称：" + unitInfo.getHostNm());
                    }
                    continue;
                }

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

                // ユニット通信異常電文に通信異常情報設定
                unitCommTrblAlarm.setKeihouCd(commTrblAlarm.getKeihouCd());
                unitCommTrblAlarm.setKeihouNm(commTrblAlarm.getKeihouNm());
                unitCommTrblAlarm.setKeihouSbtCd(commTrblAlarm.getKeihouSbtCd());
                unitCommTrblAlarm.setKeihouSbtNm(commTrblAlarm.getKeihouSbtNm());
                unitCommTrblAlarm.setKeihoSibtCd(commTrblAlarm.getKeihoSibtCd());
                unitCommTrblAlarm.setKeihoSistCd(commTrblAlarm.getKeihoSistCd());
                unitCommTrblAlarm.setTidenMskFlg(commTrblAlarm.getTidenMskFlg());
                unitCommTrblAlarm.setKeihoMskFlg(commTrblAlarm.getKeihoMskFlg());

                // ＦＵ初期情報電文から設定する項目を設定
                unitCommTrblAlarm.setMsgKind(MsgKind.UNIT_COMM_KIND);    // 電文種別

                unitCommTrblAlarm.setKeihodtSbt(KeihodtSbt.INIT);        // 警報日時識別
                unitCommTrblAlarm.setMbFlg(MbFlg.MKEI);                  // Ｍ系・簡易ＲＥ識別フラグ
                unitCommTrblAlarm.setProcResult(fuInit.getProcResult()); // 処理結果
                unitCommTrblAlarm.setErrCd(fuInit.getErrCode());         // エラーコード
                unitCommTrblAlarm.setSinsetuFlg(SinsetuFlg.NOT_EXIST);   // 新設中試験モードフラグ
                unitCommTrblAlarm.setAutoDevFlg(AutoDevFlg.NONTARGET);   // 自動配信対象フラグ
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
                alarmInfoList.add(unitCommTrblAlarm);
            }
            // v3_2-16,35 追加終了

            // （注）初期電文のホスト名リストにあるものでＤＢにないものは処理異常ログを出力
            if (fuNmList.size() != 0) {
                for (int k = 0; k < fuNmList.size(); k++) {
                    String [] messageValues =
                    {"情報転送装置ユニット", "ホスト名 = " + fuNmList.get(k)};
                    writeNoDataLog(messageValues);
                }
            }

            // 5. 警報情報電文が全て破棄されている場合は通知しない
            if (alarmInfoList.size() == 0) {
                if (MHH.isDebug()) {
                    MHH.debug("警報情報電文が全て破棄されています");
                }
            } else {

                // 警報情報電文設定
                MsgAlarmInfoBO msgAlarmInfo = new MsgAlarmInfoBO();
                msgAlarmInfo.setMsgKind(MsgKind.UNIT_COMM_KIND);  // 電文種別
                msgAlarmInfo.setClockInfo(fuInit.getClockInfo()); // 時計情報
                msgAlarmInfo.setAlarmInfoList(alarmInfoList);     // 警報情報リスト

                // 電文共通ヘッダ設定
                msgAlarmInfo.setEisMessageId(new EisMessageId(MessageIdConstants.UNIT_COMM)); // 電文ＩＤ
                msgAlarmInfo.setOpcSbtCd(fuInit.getOpcSbtCd());                               // 東西ＯＰＣ識別ＣＤ
                msgAlarmInfo.setSenderFunctionName(new SenderFunctionName(FunctionConstants.COMM_TRBL_NM));    // 送信元機能名
                msgAlarmInfo.setSenderFunctionId(new SenderFunctionId(FunctionConstants.COMM_TRBL_ID));

                // コンテキストに設定、電文送信依頼を行う
                newContext.put(SendMessageKeyConstants.SEND_MSG_KEY, msgAlarmInfo);
                IBusinessComponent bc = new MsgSendReqBC(newContext);
                bc.action();

                if (MHH.isDebug()) {
                    MHH.debug(msgAlarmInfo.toString());
                }
            }

            // RE初期情報要求電文を送信します。
            requestREInitInfo(newContext);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (ComwareEisConnectionException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 終了");
        }
    }

    /**
     * <p>[概 要] RE初期情報要求を送信します。</p>
     * <p>[詳 細] 対象MUREの、DBに登録されているすべてのREに対して送信します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws SQLException DBアクセスエラーが発生した場合
     * @throws ComwareEisConnectionException 初期情報要求電文の送信に失敗した場合
     */
    private void requestREInitInfo(BusinessComponentContext context)
        throws SQLException, ComwareEisConnectionException {

        // FU初期情報電文からセンタ接続装置IDを取り出します。
        FUInitInfoBO msg = (FUInitInfoBO)context.get(IEisMessage.RECEIVED_MESSAGE_KEY);
        CenterDivId centerDivId = msg.getCenterDivId();
        // コンテキストからDB接続を取り出します。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // 6.情報転送装置状態管理テーブル更新の為排他制御実行
        if (MHH.isDebug()) {
            MHH.debug("■情報転送装置状態管理TBL 排他制御");
        }
        CentTusinSelectDAO ctSelDao = new CentTusinSelectDAO();
        ctSelDao.select(conn, centerDivId);

        // DBから対象MURE配下のMURE通信状態判定CDが要求中のRE情報を取得します。
        AbstractSelectDAO dao = new XferuaNoGetDAO();
        List ret = (List)dao.select(conn, centerDivId);
        if (!ret.isEmpty()) {
            // 初期情報要求電文に設定します。
            REUANoList reuaNoList = new REUANoList();
            for (int i = 0; i < ret.size(); i++) {
                reuaNoList.add((REUANo)ret.get(i));
            }
            InitInfoReqBO req = new InitInfoReqBO();
            req.setREUANoList(reuaNoList);
           // MUREに送信します。
            if (MHH.isDebug()) {
                MHH.debug("InitInfoReqBO >>> " +  req);
            }
            sendToMureDirectly(msg.getIpAddress(), req);
            // 情報転送装置状態テーブル更新（要求中）
            XferPosMUREConnectedUpdateDAO conUpDao = new XferPosMUREConnectedUpdateDAO();
            int j = conUpDao.update(conn, centerDivId);
            if (MHH.isDebug()) {
                MHH.debug("更新件数：" + j + "件");
            }
        }

        // 該当するMURE配下でMURE接続状態判定CDが要求待ちが存在する場合
        dao = new MUREConnReqXferSelectDAO();
        int i = ((Integer)((List)dao.select(conn, centerDivId)).get(0)).intValue();
        if (i > 0) {
            // ユニット初期情報要求電文の編集（個別部が無いため共通項目のみ編集）
            UnitInitInfoReqBO unitReqBo = new UnitInitInfoReqBO();
            // MURE・IMREに送信する
            if (MHH.isDebug()) {
                MHH.debug("unitInitInfoReqBO >>> " +  unitReqBo);
            }
            sendToMureDirectly(msg.getIpAddress(), unitReqBo);
            // 情報転送装置状態テーブル更新（要求待ち）
            XferPosMURERequestUpdateDAO reqUpDao = new XferPosMURERequestUpdateDAO();
            int j = reqUpDao.update(conn, centerDivId);
            if (MHH.isDebug()) {
                MHH.debug("更新件数：" + j + "件");
            }
        }

        // ＦＵが存在しない時の"EscapeBusinessComponentException"発生の場合でも、
        // このメソッド内で更新した内容は有効にしたいのでcommitします。
        conn.commit();
    }

    // CWK2-0045S後 追加開始
    /**
     * <p>[概 要] 情報転送装置状態管理を検索して、結果をログ出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクション
     * @param centerDivId センタ接続装置ID
     * @param pgname プログラム名
     * @param userId ユーザーID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void writeXferPosInfoList(DBConnection conn, String centerDivId, String pgname, String userId)
        throws SQLException {
        String sXferId = "";
        String sMureTusinCd = "";
        String sReTusinCd = "";
        String sRecTimeStamp = "";
        String sRecUpdateId = "";

        StringBuffer buffer = null;
        jp.co.ntt_f.ops.base.util.db.SelectClause select = null;
        jp.co.ntt_f.ops.base.util.db.WhereClause where = null;
        jp.co.ntt_f.ops.base.util.db.HintClause hint = null;
        jp.co.ntt_f.ops.base.util.db.OrderByClause order = null;
        java.util.List result = null;
        java.util.Map map = null;
        try {
            hint = new jp.co.ntt_f.ops.base.util.db.HintClause();
            hint.setComment(jp.co.ntt_f.ops.base.util.db.DBUtil.createSelHintComment(pgname));

            // 情報転送装置よりセンタ接続装置に紐づく情報転装置IDを取得する
            select = new jp.co.ntt_f.ops.base.util.db.SelectClause();
            select.column("A_XFER_ID");
            where = new jp.co.ntt_f.ops.base.util.db.WhereClause();
            where.stringColumn("A_CENTER_DIV_ID").equal(centerDivId);
            where.intColumn("A_GENYOU_FLG").equal(1);
            result = (java.util.List)jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter.select(
                    conn, "E_XFER", select, where, hint);

            if (result.size() <= 0) {
                // 情報転送装置が取得できなかった場合、処理を抜ける
                return;
            }

            map = null;
            String[] arrayIn = new String[result.size()];
            for (int i = 0; i < result.size(); i++) {
                map = (java.util.Map)result.get(i);
                arrayIn[i] = (String)map.get("A_XFER_ID");
            }

            select = null;
            where = null;
            hint = null;
            result = null;
            // E_XFERに存在する情報転送装置数
            int xferAriCnt = arrayIn.length;

            // 情報転送装置状態管理よりセンタ接続装置に紐づく情報を取得する
            select = new jp.co.ntt_f.ops.base.util.db.SelectClause();
            select.column("A_XFER_ID");
            select.column("A_MURE_TUSHIN_CD");
            select.column("A_RE_TUSHIN_CD");
            select.column("A_REC_TIMESTAMP");
            select.column("A_REC_UPDATE_ID");
            where = new jp.co.ntt_f.ops.base.util.db.WhereClause();
            where.stringColumn("A_XFER_ID").in(arrayIn);
            hint = new jp.co.ntt_f.ops.base.util.db.HintClause();
            hint.setComment(jp.co.ntt_f.ops.base.util.db.DBUtil.createSelHintComment(pgname));
            order = new jp.co.ntt_f.ops.base.util.db.OrderByClause();
            order.column("A_MURE_TUSHIN_CD");
            order.column("A_RE_TUSHIN_CD");
            order.desc();

            result = (java.util.List)jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter.select(
                    conn, "E_XFER_POS", select, where, order, hint);

            // E_XFERに存在する情報転送装置 - E_XFER_POSに存在する情報転送装置数
            int xferNasiCnt = xferAriCnt - result.size();

            // E_XFERにあって、E_XFER_POSに存在しないXFER_IDを取得
            map = null;
            String[] arrayNot = new String[xferNasiCnt];
            int ari = 0;
            int index = 0;
            for (int l = 0; l < arrayIn.length; l++) {
                ari = 0;
                for (int c = 0; c < result.size(); c++) {
                    map = (java.util.Map)result.get(c);
                    sXferId = (String)map.get("A_XFER_ID");
                    if (sXferId.equals(arrayIn[l])) {
                        ari = 1;
                    }
                }
                if (ari == 0) {
                    arrayNot[index] = arrayIn[l];
                    index++;
                }
            }

            map = null;
            // 情報転送装置管理に存在する情報転送装置について出力
            for (int i = 0; i < result.size(); i++) {
                map = (java.util.Map)result.get(i);
                sXferId = (String)map.get("A_XFER_ID");
                sMureTusinCd = ((java.math.BigDecimal)map.get("A_MURE_TUSHIN_CD")).toString();
                sReTusinCd = ((java.math.BigDecimal)map.get("A_RE_TUSHIN_CD")).toString();
                sRecTimeStamp = ((java.util.Date)map.get("A_REC_TIMESTAMP")).toString();
                sRecUpdateId = (String)map.get("A_REC_UPDATE_ID");

                buffer = new StringBuffer();
                buffer.append("CWK2-0045S後 解析ログ：");
                buffer.append("情報転送装置ID：");
                buffer.append(sXferId);
                buffer.append(" | ");
                buffer.append("MURE通信状態判定CD: ");
                buffer.append(sMureTusinCd);
                buffer.append(" | ");
                buffer.append("RE通信状態判定CD: ");
                buffer.append(sReTusinCd);
                buffer.append(" | ");
                buffer.append("レコード更新日時: ");
                buffer.append(sRecTimeStamp);
                buffer.append(" | ");
                buffer.append("レコード更新者: ");
                buffer.append(sRecUpdateId);

                writeInfoLog("LA00037", userId, buffer.toString());

            }

            sXferId = "";
            sMureTusinCd = "-";
            sReTusinCd = "-";
            sRecTimeStamp = "-";
            sRecUpdateId = "-";

            // 情報転送装置管理に存在しない情報転送装置について出力
            for (int i = 0; i < xferNasiCnt; i++) {
                sXferId = arrayNot[i];

                buffer = new StringBuffer();
                buffer.append("CWK2-0045S後 解析ログ：");
                buffer.append("情報転送装置ID：");
                buffer.append(sXferId);
                buffer.append(" | ");
                buffer.append("MURE通信状態判定CD: ");
                buffer.append(sMureTusinCd);
                buffer.append(" | ");
                buffer.append("RE通信状態判定CD: ");
                buffer.append(sReTusinCd);
                buffer.append(" | ");
                buffer.append("レコード更新日時: ");
                buffer.append(sRecTimeStamp);
                buffer.append(" | ");
                buffer.append("レコード更新者: ");
                buffer.append(sRecUpdateId);

                writeInfoLog("LA00037", userId, buffer.toString());

            }

        } catch (SQLException e) {
            if (MHH.isDebug()) {
                MHH.debug("■■■解析ログ出力時、DBエラー発生！！■■■");
                MHH.debug("エラー内容 : " + e.toString());
            }
        } catch (Exception e) {
            if (MHH.isDebug()) {
                MHH.debug("■■■解析ログ出力時、エラー発生！！■■■");
                MHH.debug("エラー内容 : " + e.toString());
            }
        }
    }

    /**
     * <p>[概 要] インフォメーションログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージID
     * @param userId    ユーザーID
     * @param message   メッセージ内容
     */
    private void writeInfoLog(String messageId, String userId, String message) {
        jp.co.ntt_f.ops.base.util.log.InformationLogHelper infoLogHelper =
        new jp.co.ntt_f.ops.base.util.log.InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(userId);
        infoLogHelper.setMessageId(messageId);
        infoLogHelper.setMessageValues(new Object[] {message});
        infoLogHelper.writeLog();

    }
    // CWK2-0045S後 追加終了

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
 * $Log: FUInitInfoBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.msgctrl.commtrbl;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.eis.IEisListItem;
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
import jp.co.ntt_f.ops.common.bizcomponent.supportclassification.SupportInfoTransSelectDAO;
//v3_2-16,35 追加終了
import jp.co.ntt_f.ops.common.constants.MureTushinCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ReTushinCdConstants;
import jp.co.ntt_f.ops.common.constants.RgltStateProcessDivConstants;
import jp.co.ntt_f.ops.common.constants.TushinCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.AbstractMonitorMediationBC;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.util.RgltStateCheckBC;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.util.RgltStateCheckBO;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.xferpos.XferPosUpdateDAO;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.xferpos.XferPosUpdateInfoBO;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.monitorcomm.MsgSendReqBC;
import jp.co.ntt_f.ops.mediation.common.constants.FunctionConstants;
import jp.co.ntt_f.ops.mediation.common.constants.MessageIdConstants;
import jp.co.ntt_f.ops.mediation.common.constants.SendMessageKeyConstants;
import jp.co.ntt_f.ops.message.eis.common.items.REUANo;
import jp.co.ntt_f.ops.message.eis.mure.InitInfoReqBO;
import jp.co.ntt_f.ops.message.eis.mure.RECommTrblNoticeBO;
import jp.co.ntt_f.ops.message.eis.mure.group.MatchREGroup;
import jp.co.ntt_f.ops.message.eis.mure.group.REUANoList;
import jp.co.ntt_f.ops.message.eis.node.MsgAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.group.AlarmInfoList;
import jp.co.ntt_f.ops.message.eis.node.group.RECommAlarmInfoBO;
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
 * <p>[概 要] ＲＥ通信異常警報電文生成クラスです。</p>
 * <p>[詳 細] センタ接続装置ＩＤ、ＲＥ・ＵＡ番号、通信異常ＣＤをキーとして、
 *            情報転送装置情報、通信異常情報を取得します。
 *            取得した情報をＲＥ通信異常警報電文に設定します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <P>[履 歴] 2008/01/09 v3_2-16,35 変更</p>
 * <p>Copyright(c) 2005,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 * @author 2008/01/09 李 哲換 v3_2-16,35 変更
 */
public final class RECommTrblNoticeBC extends AbstractMonitorMediationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RECommTrblNoticeBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ＲＥ通信異常をコンテキストにマッピングする際のキーです。
     */
    public static final String RE_COMM_TRBL = "RE_COMM_TRBL";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＲＥ通信異常通知編集処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(RECommTrblNoticeBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public RECommTrblNoticeBC(BusinessComponentContext context) {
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

        int mtCd = 0;    // MURE通信状態判定CD

        try {

            // コネクションの取得
            DBConnection conn = (DBConnection)newContext.get(DB_CONNECTION_KEY);

            // RE通信異常通知電文の取得
            RECommTrblNoticeBO reNotice = (RECommTrblNoticeBO) newContext.get(IEisMessage.RECEIVED_MESSAGE_KEY);

            // 2.REがデータ作成中の為「業務規制中」となっている場合、そのREを対象外とする。
            // 2.1 RE通信異常通知電文・該当RE数文以下の処理を繰り返す。
            ArrayList tarREList = new ArrayList();    // 処理対象RE情報リスト
            IEisListItem mtREList = reNotice.getMatchREList();
            for (int i = 0; i < mtREList.size(); i++) {
                MatchREGroup mtREGroup = (MatchREGroup)mtREList.get(i);
                // 2.1.1 業務規制状態チェック処理を呼び出す
                // 業務規制状態チェック処理パラメータ編集
                RgltStateCheckBO rgltBo = new RgltStateCheckBO();
                rgltBo.setProcessDiv(RgltStateProcessDivConstants.RE);
                rgltBo.setCenterDivId(reNotice.getCenterDivId().getValue());
                rgltBo.setXferuaNo(mtREGroup.getReUaNo().getValue());
                rgltBo.setTushinHostNm(null);
                newContext.put(RgltStateCheckBO.RGLTSTATE_MESSAGE_KEY, rgltBo);
                new RgltStateCheckBC(newContext).action();
                rgltBo = (RgltStateCheckBO)newContext.get(RgltStateCheckBO.RGLTSTATE_MESSAGE_KEY);
                // 2.1.2 チェック結果が「規制中」以外の場合、処理対象RE情報に編集する。
                if (rgltBo.getRgltState() != RgltStateConstants.REGULATION) {
                    // 処理対象RE情報に編集する
                    MatchREGroup tarBo = new MatchREGroup();
                    tarBo.setReUaNo(mtREGroup.getReUaNo());
                    tarBo.setCommStatus(mtREGroup.getCommStatus());
                    tarREList.add(tarBo);
                }
            }
            // 2.2 全REが「業務規制中」の場合、処理を終了する。
            if (tarREList.size() == 0) {
                if (MHH.isDebug()) {
                    MHH.debug("全REが業務規制中の為、処理終了");
                }
                return;
            }

            // 電文からセンタ接続装置IDを取り出します。
            String centerDivId = reNotice.getCenterDivId().getValue();

            // 通信異常情報検索キー設定
            TushinSelectBO commInfoSelect = new TushinSelectBO();
            commInfoSelect.setTushinCd(TushinCdConstants.RE_COMM_TRBL);

            TushinSelectDAO tushinDAO = new TushinSelectDAO();
            // 通信異常情報検索処理
            List commList = (List) tushinDAO.select(conn, commInfoSelect);

            // 通信異常情報が取得できなかった場合はログを出力して処理終了
            if (commList.isEmpty()) {
                String [] messageValues = {"通信異常（警報種別）", "通信異常ＣＤ = " + commInfoSelect.getTushinCd()};
                writeNoDataLog(messageValues);

                // 電文中の対象となるREについて、情報転送装置状態管理Eを更新します。
                for (int i = 0; i < tarREList.size(); i++) {
                    MatchREGroup re = (MatchREGroup)tarREList.get(i);
                    updateXferPos(centerDivId, re, mtCd, conn);
                }

                // トランザクションをcommitさせるため、例外は投げません。
                return;
            }


            // 通信異常情報取得
            TushinInfoBO commTrblAlarm = (TushinInfoBO) commList.get(0);

            AlarmInfoList commTrblList = new AlarmInfoList();

            // ＲＥ情報検索キー①（センタ接続装置ＩＤ）設定
            REInfoSelectBO reInfo = new REInfoSelectBO();
            reInfo.setCenterDivId(centerDivId);

            REUANoList reuaNoList = new REUANoList();

            for (int i = 0; i < tarREList.size(); i++) {

                MatchREGroup reGroup = new MatchREGroup();
                reGroup = (MatchREGroup)tarREList.get(i);
                // ＲＥ情報検索キー②（ＲＥ・ＵＡ番号）設定
                reInfo.setReuaNo(reGroup.getReUaNo().getValue());

                // ＲＥ情報検索処理
                REInfoSelectDAO reDAO = new REInfoSelectDAO();
                List reList = (List) reDAO.select(conn, reInfo);

                // ＲＥ情報が取得できなかった場合はログを出力し、ＲＥ通信異常警報は作成しない。
                if (reList.isEmpty()) {
                    String [] messageValues =
                    {"情報転送装置（ビル、ブロック支店、県域支店、サービスセンタ、資産管理会社、資産管理事業所、設置フロア、対応分類）"
                            , "センタ接続装置ＩＤ = " + reInfo.getCenterDivId() + "、ＲＥ・ＵＡ番号 = " + reInfo.getReuaNo()};
                    writeNoDataLog(messageValues);

                    // 4.3 処理対象REのMURE通信状態判定CDを取得する
                    MureTushinCdGetDAO mtcSelDao = new MureTushinCdGetDAO();
                    MureTushinCdGetBO mtcBo = new MureTushinCdGetBO();
                    mtcBo.setCenterDivId(new CenterDivId(reInfo.getCenterDivId()));
                    mtcBo.setReUaNo(new REUANo(reInfo.getReuaNo()));
                    mtCd = ((Integer)((List)mtcSelDao.select(conn, mtcBo)).get(0)).intValue();

                } else {

                    // 4.2 情報転送装置状態管理テーブル更新の為の排他制御を行う
                    CentTusinSelectDAO ctSelDao = new CentTusinSelectDAO();
                    ctSelDao.select(conn, new CenterDivId(reInfo.getCenterDivId()));

                    // 4.3 処理対象REのMURE通信状態判定CDを取得する
                    MureTushinCdGetDAO mtcSelDao = new MureTushinCdGetDAO();
                    MureTushinCdGetBO mtcBo = new MureTushinCdGetBO();
                    mtcBo.setCenterDivId(new CenterDivId(reInfo.getCenterDivId()));
                    mtcBo.setReUaNo(new REUANo(reInfo.getReuaNo()));
                    mtCd = ((Integer)((List)mtcSelDao.select(conn, mtcBo)).get(0)).intValue();

                    RECommAlarmInfoBO reCommTrblAlarm = new RECommAlarmInfoBO();

                    // 4.4 MURE通信状態判定CDが「要求中」または「要求待ち」以外の場合
                    if (mtCd != MureTushinCdConstants.REQUEST && mtCd != MureTushinCdConstants.WAIT_FOR_REQUEST) {
                        // ＲＥ情報取得、ＲＥ通信異常警報電文に設定
                        reInfo = (REInfoSelectBO) reList.get(0);

                        // ＲＥ通信異常電文にＲＥ情報設定
                        reCommTrblAlarm.setTikitansiSbtCd(TikitansiSbtCd.GENERAL);
                        // v3_2-35 削除開始
                        //reCommTrblAlarm.setTaioubunruiCd(new TaioubunruiCd(reInfo.getTaioubunruiCd()));
                        //reCommTrblAlarm.setTaioubunruiNm(new TaioubunruiNm(reInfo.getTaioubunruiNm()));
                        // v3_2-35 削除終了
                        reCommTrblAlarm.setCenterDivId(new CenterDivId(reInfo.getCenterDivId()));
                        reCommTrblAlarm.setXferId(new XferId(reInfo.getXferId()));
                        reCommTrblAlarm.setBillId(new BillId(reInfo.getBillId()));
                        reCommTrblAlarm.setBillRid(new BillRid(reInfo.getBillRid()));
                        reCommTrblAlarm.setBlrankCd(new BlrankCd(reInfo.getBlrankCd()));
                        reCommTrblAlarm.setSisnkaiBkRid(new SisnkaiRid(reInfo.getSisnkaiBkRid()));
                        reCommTrblAlarm.setSotiId(new SotiId(reInfo.getSotiId()));
                        reCommTrblAlarm.setKsouchiRid(new KsouchiRid(reInfo.getKsouchiRid()));
                        reCommTrblAlarm.setSitenCd(new SitenCd(reInfo.getSitenCd()));
                        reCommTrblAlarm.setSitenRid(new SitenRid(reInfo.getSitenRid()));
                        reCommTrblAlarm.setEigyoCd(new EigyoCd(reInfo.getEigyoCd()));
                        reCommTrblAlarm.setEigyoRid(new EigyoRid(reInfo.getEigyoRid()));
                        reCommTrblAlarm.setScCd(new ScCd(reInfo.getScCd()));
                        reCommTrblAlarm.setScRid(new ScRid(reInfo.getScRid()));
                        reCommTrblAlarm.setFloorCd(new FloorCd(reInfo.getFloorCd()));
                        reCommTrblAlarm.setFloorNm(new FloorNm(reInfo.getFloorNm()));
                        reCommTrblAlarm.setSisnkaiSoCd(new SisnkaiCd(reInfo.getSisnkaiSoCd()));
                        reCommTrblAlarm.setSisnkaiSoRid(new SisnkaiRid(reInfo.getSisnkaiSoRid()));
                        reCommTrblAlarm.setSisnjghbCd(new SisnjghbCd(reInfo.getSisnjghbCd()));
                        reCommTrblAlarm.setSisnjgbuCd(new SisnjgbuCd(reInfo.getSisnjgbuCd()));
                        reCommTrblAlarm.setSisnjgshCd(new SisnjgshCd(reInfo.getSisnjgshCd()));
                        reCommTrblAlarm.setSisnjgshRid(new SisnjgshRid(reInfo.getSisnjgshRid()));

                        // ＲＥ通信異常電文に設定
                        reCommTrblAlarm.setKeihouCd(commTrblAlarm.getKeihouCd());
                        reCommTrblAlarm.setKeihouNm(commTrblAlarm.getKeihouNm());
                        reCommTrblAlarm.setKeihouSbtCd(commTrblAlarm.getKeihouSbtCd());
                        reCommTrblAlarm.setKeihouSbtNm(commTrblAlarm.getKeihouSbtNm());
                        reCommTrblAlarm.setKeihoSibtCd(commTrblAlarm.getKeihoSibtCd());
                        reCommTrblAlarm.setKeihoSistCd(commTrblAlarm.getKeihoSistCd());
                        reCommTrblAlarm.setTidenMskFlg(commTrblAlarm.getTidenMskFlg());
                        reCommTrblAlarm.setKeihoMskFlg(commTrblAlarm.getKeihoMskFlg());

                        // 電文取得項目設定、規定値設定
                        reCommTrblAlarm.setMsgKind(MsgKind.RE_COMM_KIND); // 電文種別
                        // 発生・復旧フラグは通信状態により判定（通信異常発生：発生、通信異常復旧：復旧）。
                        if (reGroup.getCommStatus().isAbnormal()) {
                            reCommTrblAlarm.setHeHuFlg(HeHuFlg.GEN);
                        } else if (reGroup.getCommStatus().isNormal()) {
                            reCommTrblAlarm.setHeHuFlg(HeHuFlg.REST);
                        }

                        reCommTrblAlarm.setKeihodtSbt(KeihodtSbt.CHG);           // 警報日時識別
                        reCommTrblAlarm.setMbFlg(MbFlg.MKEI);                    // Ｍ系・簡易ＲＥ識別フラグ
                        reCommTrblAlarm.setProcResult(reNotice.getProcResult()); // 処理結果
                        reCommTrblAlarm.setErrCd(reNotice.getErrCode());         // エラーコード
                        reCommTrblAlarm.setSinsetuFlg(SinsetuFlg.NOT_EXIST);     // 新設中試験モードフラグ
                        reCommTrblAlarm.setAutoDevFlg(AutoDevFlg.NONTARGET);     // 自動配信対象フラグ
                        // v3_2-16 削除行
                        //reCommTrblAlarm.setAutoTaioFlg(AutoTaioFlg.NON_CORRESPOND); // 自動対応管理フラグ

                        // v3_2-16 追加開始
                        //自動対応管理フラグを取得し、警報電文に設定する。

                        if (reCommTrblAlarm.getHeHuFlg().isRest()) {
                            // 自動対応管理フラグ０（自動発行対象外）を設定
                            reCommTrblAlarm.setAutoTaioFlg(AutoTaioFlg.NON_CORRESPOND);
                        } else {

                            // 対応自動発行条件要否検索のパラメータ用BO
                            SupportAutoIssueSelectInputBO supportAutoIssueSelectInputBO =
                                new SupportAutoIssueSelectInputBO();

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
                                reCommTrblAlarm.setAutoTaioFlg(AutoTaioFlg.AUTO_CORRESPOND);
                            } else {
                                // 自動対応管理フラグ０（自動発行対象外）を設定
                                reCommTrblAlarm.setAutoTaioFlg(AutoTaioFlg.NON_CORRESPOND);
                            }
                        }

                        // v3_2-16 追加終了

                        // v3_2-35 追加開始
                        /*
                         * 対応分類ＣＤ、対応分類名称を取得し、警報電文に設定する。
                         */
                        // 対応分類情報検索のパラメータ用BO
                        SupportInfoSelectInputBO supportInfoSelectInputBO = new SupportInfoSelectInputBO();
                        //情報転送装置ID
                        supportInfoSelectInputBO.setXferId(reInfo.getSotiId());
                        //監視装置ID
                        supportInfoSelectInputBO.setSotiId(reInfo.getSotiId());
                        //資産管理会社CD(ビル)
                        supportInfoSelectInputBO.setSisnkaiBillCd(reInfo.getSisnkaiBillCd());
                        //資産管理会社CD(装置)
                        supportInfoSelectInputBO.setSisnkaiSotCdw(reInfo.getSisnkaiSoCd());
                        //ビルID
                        supportInfoSelectInputBO.setBillIdw(reInfo.getBillId());
                        //警報種別CD
                        supportInfoSelectInputBO.setKeihousbtCdw(commTrblAlarm.getKeihouSbtCd().getValue());
                        //警報内容CD
                        supportInfoSelectInputBO.setKeihouCdw(commTrblAlarm.getKeihouCd().getValue());
                        //警報識別CD
                        supportInfoSelectInputBO.setKeihoSibtCdw(commTrblAlarm.getKeihoSibtCd().getValue());
                        //警報識別詳細CD
                        supportInfoSelectInputBO.setKeihoSistCdw(commTrblAlarm.getKeihoSistCd().getValue());

                        // 対応分類情報検索処理
                        SupportInfoTransSelectDAO supportInfoTransSelectDAO = new SupportInfoTransSelectDAO(null);

                        List dbSupportInfoCenterSelectList;

                        // 対応分類情報検索クラスの実行
                        dbSupportInfoCenterSelectList = (List) supportInfoTransSelectDAO
                              .select(conn, supportInfoSelectInputBO);

                        SupportInfoSelectResultBO supportInfoSelectResultBO = (SupportInfoSelectResultBO)
                            dbSupportInfoCenterSelectList.get(0);

                        //対応分類ＣＤ
                        reCommTrblAlarm.setTaioubunruiCd(new TaioubunruiCd(
                                supportInfoSelectResultBO.getTaioubunruiCd()));
                        //対応分類名称
                        reCommTrblAlarm.setTaioubunruiNm(new TaioubunruiNm(
                                supportInfoSelectResultBO.getTaioubunruiNm()));

                        // v3_2-35 追加終了
                        commTrblList.add(reCommTrblAlarm);
                    }
                }

                // 4.5 MURE通信状態判定CDが「要求中」「要求待ち」「規制中」以外の場合
                // 4.5.1 通信状態が「通信異常復旧」の場合、初期情報要求電文に追加。
                if (mtCd != MureTushinCdConstants.REQUEST
                        && mtCd != MureTushinCdConstants.WAIT_FOR_REQUEST
                        && mtCd != MureTushinCdConstants.REGULATION
                        && reGroup.getCommStatus().isNormal()) {
                    reuaNoList.add(reGroup.getReUaNo());
                }

                // 情報転送装置状態管理Eを更新します。(RE情報取得の成否に関わらず)
                updateXferPos(centerDivId, reGroup, mtCd, conn);
            }

            // 警報情報電文に設定
            MsgAlarmInfoBO msgAlarmInfo = new MsgAlarmInfoBO();
            msgAlarmInfo.setMsgKind(MsgKind.RE_COMM_KIND);      // 電文種別
            msgAlarmInfo.setClockInfo(reNotice.getClockInfo()); // 時計情報
            msgAlarmInfo.setAlarmInfoList(commTrblList);        // 警報情報リスト

            // 電文共通ヘッダ設定
            msgAlarmInfo.setEisMessageId(new EisMessageId(MessageIdConstants.RE_COMM)); // 電文ＩＤ
            msgAlarmInfo.setOpcSbtCd(reNotice.getOpcSbtCd());                           // 東西ＯＰＣ識別ＣＤ
            msgAlarmInfo.setSenderFunctionName(new SenderFunctionName(FunctionConstants.COMM_TRBL_NM));  // 送信元機能名
            msgAlarmInfo.setSenderFunctionId(new SenderFunctionId(FunctionConstants.COMM_TRBL_ID));

            // コンテキストに設定、電文送信依頼を行う
            newContext.put(SendMessageKeyConstants.SEND_MSG_KEY, msgAlarmInfo);
            IBusinessComponent bc = new MsgSendReqBC(newContext);
            bc.action();

            // 通信異常復旧のＲＥ・ＵＡについて初期情報要求電文をＭＵＲＥに送信します。
            if (reuaNoList.size() != 0) {
                // 初期情報要求電文を設定
                InitInfoReqBO initInfoReq = new InitInfoReqBO();
                initInfoReq.setREUANoList(reuaNoList);

                // 初期情報要求電文をＭＵＲＥに送信
                sendToMureIndirectly(reNotice.getCenterDivId().getValue(), initInfoReq);
            }

            if (MHH.isDebug()) {
                MHH.debug(msgAlarmInfo.toString());
            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (ComwareEisConnectionException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] RE通信異常状態をもとに、情報転送装置状態管理Enを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param centerDivId センタ接続装置ID
     * @param re 該当REグループ
     * @param mtCd MURE通信状態判定CD
     * @param conn DB接続
     * @throws SQLException DBアクセスエラーが発生した場合
     */
    private void updateXferPos(
            String centerDivId,
            MatchREGroup re,
            int mtCd,
            DBConnection conn) throws SQLException {

        // MURE/REの通信状態を判定します。
        int mureTushinCd = NullValueConstants.INT_NULL;
        int reTushinCd = NullValueConstants.INT_NULL;

        // "通信異常発生"の場合:
        if (re.getCommStatus().isAbnormal()) {
            mureTushinCd = MureTushinCdConstants.COMM_TROUBLE;  // MURE: "通信異常"
            reTushinCd = ReTushinCdConstants.COMM_TROUBLE;      //   RE: "通信異常"

        // "通信異常復旧"かつ通信状態判定CDが「要求中」「要求待ち」「規制中」以外の場合:
        } else if (re.getCommStatus().isNormal()
                && mtCd != MureTushinCdConstants.REQUEST
                && mtCd != MureTushinCdConstants.WAIT_FOR_REQUEST
                && mtCd != MureTushinCdConstants.REGULATION) {
            mureTushinCd = MureTushinCdConstants.CONNECTED;     // MURE: "接続済み"
            reTushinCd = ReTushinCdConstants.REQUEST;           //   RE: "要求中"
        // それ以外の場合はありえません。
        } else {
            if (MHH.isDebug()) {
                MHH.debug("情報転送装置状態管理Eの更新を行ないません。");
            }
            return;
        }

        // パラメータBOを設定します。
        XferPosUpdateInfoBO param = new XferPosUpdateInfoBO();
        param.setMureTushinCd(mureTushinCd);           // MURE通信状態判定CD
        param.setReTushinCd(reTushinCd);               // RE通信状態判定CD
        param.setCenterDivId(centerDivId);             // センタ接続装置ID
        param.setXferuaNo(re.getReUaNo().getValue());  // 情報転送装置UA
        param.setFunctionId(FunctionConstants.COMM_TRBL_ID);  // 機能ID

        // 情報転送装置状態管理Eを更新します。
        AbstractUpdateDAO dao = new XferPosUpdateDAO();
        int cnt = dao.update(conn, param);

        MHH.debug("情報転送装置状態管理E(RE通信異常): " + cnt + "件更新しました。");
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
 * $Log: RECommTrblNoticeBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
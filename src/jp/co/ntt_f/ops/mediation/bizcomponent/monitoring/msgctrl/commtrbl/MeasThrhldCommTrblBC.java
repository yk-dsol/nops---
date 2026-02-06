package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.msgctrl.commtrbl;

import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.message.eis.items.common.CenterDivId;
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
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoDtSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.MureTushinCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ReTushinCdConstants;
import jp.co.ntt_f.ops.common.constants.RgltStateProcessDivConstants;
import jp.co.ntt_f.ops.common.constants.TushinCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.mediation.base.services.eis.mure.MureInitialLoadingManager;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.AbstractMonitorMediationBC;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.util.RgltStateCheckBC;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.util.RgltStateCheckBO;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.xferpos.XferPosUpdateDAO;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.xferpos.XferPosUpdateInfoBO;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.msgctrl.bizrglt.RgltAlarmEditBC;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.msgctrl.bizrglt.RgltREInfoBO;
import jp.co.ntt_f.ops.mediation.common.constants.FunctionConstants;
import jp.co.ntt_f.ops.message.eis.common.items.ClockInfo;
import jp.co.ntt_f.ops.message.eis.common.items.ErrCd;
import jp.co.ntt_f.ops.message.eis.common.items.ProcResult;
import jp.co.ntt_f.ops.message.eis.common.items.REUANo;
import jp.co.ntt_f.ops.message.eis.mure.MeasThrhldDvatInitInfoBO;
import jp.co.ntt_f.ops.message.eis.mure.items.CommStatus;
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

/**
 * <p>[概 要] 計測しきい値逸脱初期情報警報電文作成クラスです。</p>
 * <p>[詳 細] 計測しきい値逸脱情報機能により呼び出され、以下の処理を行います。</p>
 * <ol type="1">
 * <li>電文のエラーコードを判定し、ＲＥ通信異常警報電文を作成します。</li>
 * <li>電文のエラーコードを判定し、業務規制機能へ、業務規制警報電文を作成を依頼します。</li>
 * <li>該当するＲＥの情報転送装置状態テーブルを更新します。</li>
 * <li>情報転送装置状態を判定し、ＭＵＲＥ接続異常編集処理にＭＵＲＥ警報復旧電文の作成を依頼します。</li>
 * </ol>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/15 CWK2-0004 SP 対応。
 *            2006/05/20 CWK2-0187 PT2 対応。
 *            2008/01/09 v3_2-16,35 変更。
 *            2012/04/02 II-V1-5-3 変更</p>
 * <p>Copyright(c) 2005, 2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 * @author 2006/05/15 伴 宏瑛 CWK2-0004 SP バグ修正
 * @author 2006/06/20 鈴木 加奈 CWK2-0187 PT2 故障対応
 * @author 2008/01/09 李 哲換 v3_2-16,35 変更
 * @author 2012/04/02 京谷 和浩 II-V1-5-3 変更
 */
public final class MeasThrhldCommTrblBC extends AbstractMonitorMediationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MeasThrhldCommTrblBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 計測しきい値逸脱初期情報をコンテキストにマッピングする際のキーです。
     */
    public static final String MEAS_THRHLD_COMM_TRBL = "MEAS_THRHLD_COMM_TRBL";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "計測しきい値ＲＥ通信異常編集処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(MeasThrhldCommTrblBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MeasThrhldCommTrblBC(BusinessComponentContext context) {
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

        // コネクションの取得
        DBConnection conn = (DBConnection)newContext.get(DB_CONNECTION_KEY);

        try {

            // 計測しきい値逸脱初期情報電文から情報取得
            MeasThrhldDvatInitInfoBO measThrhldInfo =
                (MeasThrhldDvatInitInfoBO) newContext.get(IEisMessage.RECEIVED_MESSAGE_KEY);

            CenterDivId centerDivId = measThrhldInfo.getCenterDivId();  // センタ接続装置ＩＤ
            REUANo reuaNo = measThrhldInfo.getREUANo();                 // ＲＥＵＡ番号
            ErrCd errCd = measThrhldInfo.getErrCode();                  // エラーコード
            ProcResult procResult = measThrhldInfo.getProcResult();     // 処理結果

            // 2. REが「業務規制中」となっている場合、受信電文を破棄する。
            // 2.1 業務規制状態チェック処理を呼び出す。
            // 業務規制状態チェック処理入力パラメータ編集
            RgltStateCheckBO rgltBo = new RgltStateCheckBO();
            rgltBo.setProcessDiv(RgltStateProcessDivConstants.RE);    // RE
            rgltBo.setCenterDivId(centerDivId.getValue());            // センタ接続装置ID
            rgltBo.setXferuaNo(reuaNo.getValue());                    // RE・UA番号
            newContext.put(RgltStateCheckBO.RGLTSTATE_MESSAGE_KEY, rgltBo);
            new RgltStateCheckBC(newContext).action();
            rgltBo = (RgltStateCheckBO)newContext.get(RgltStateCheckBO.RGLTSTATE_MESSAGE_KEY);
            // 2.2 チェック結果が「電文破棄対象」の場合、処理を終了する。
            if (rgltBo.getRgltState() == RgltStateConstants.REGULATION) {
                if (MHH.isDebug()) {
                    MHH.debug("業務規制中の為、電文を破棄して処理を終了する");
                }
                return;
            }

            // ＲＥ通信異常情報の取得（復旧）
            if (errCd.isNormal()) {

                getRECommAlarmInfo(
                        HeHuFlg.NULL, centerDivId, reuaNo, errCd, procResult, newContext);

            // ＲＥ通信異常情報の取得（発生）
            } else if (errCd.isNoSuchRe() || errCd.isReCommunicationError()) {

                getRECommAlarmInfo(
                        HeHuFlg.GEN, centerDivId, reuaNo, errCd, procResult, newContext);
            }

            // 業務規制情報の取得（復旧）
            if (errCd.isNormal()) {

                getRgltAlarmInfoList(
                        HeHuFlgConstants.RESTORATION, centerDivId, reuaNo, errCd, procResult, newContext);

            // 業務規制情報の取得（発生）
            } else if (errCd.isOperationWasRegulated()) {

                getRgltAlarmInfoList(
                        HeHuFlgConstants.GENERATING, centerDivId, reuaNo, errCd, procResult, newContext);

            }

            // 5.情報転送装置状態管理テーブル更新の為排他制御実行
            CentTusinSelectDAO ctSelDao = new CentTusinSelectDAO();
            ctSelDao.select(conn, centerDivId);

            // 情報転送装置状態管理Eを更新し、MURE通信異常復旧の判定を行います。
            judgeMURERest(measThrhldInfo, newContext);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

    }

    /**
     * <p>[概 要] 業務規制警報情報リストの取得を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param heHuFlg 発生復旧フラグ
     * @param centerDivId センタ接続装置ＩＤ
     * @param reuaNo ＲＥＵＡ番号
     * @param errCd エラーコード
     * @param procResult 処理結果
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException DBアクセスエラーが発生した場合
     */
    private void getRgltAlarmInfoList(
            int heHuFlg,
            CenterDivId centerDivId,
            REUANo reuaNo,
            ErrCd errCd,
            ProcResult procResult,
            BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        RgltREInfoBO rgltREInfoBO = new RgltREInfoBO();

        rgltREInfoBO.setCenterDivId(centerDivId.getValue());                // センタ接続装置ＩＤ
        rgltREInfoBO.setHehuFlg(heHuFlg);                                   // 発生復旧フラグ
        rgltREInfoBO.setXferuaNoArray(new short[]{reuaNo.getValue()});     // ＲＥＵＡ番号
        rgltREInfoBO.setKeihodtSbt(KeihoDtSbtFlgConstants.INIT_INFO);       // 警報日時識別ＣＤ

        context.put(RgltREInfoBO.RGLT_RE_KEY, rgltREInfoBO);

        // 業務規制警報編集処理を実行します。
        IBusinessComponent bc = new RgltAlarmEditBC(context);
        bc.action();

        // 業務規制警報情報リストがコンテキストに設定されて返ってきます。
        //  -> コンテキストに乗せたまま呼び出し元まで渡します。

    }

    /**
     * <p>[概 要] ＲＥ通信異常情報の取得を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param heHuFlg 発生復旧フラグ
     * @param centerDivId センタ接続装置ＩＤ
     * @param reuaNo ＲＥＵＡ番号
     * @param errCd エラーコード
     * @param procResult 処理結果
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException DBアクセスエラーが発生した場合
     */
    private void getRECommAlarmInfo(
            HeHuFlg heHuFlg,
            CenterDivId centerDivId,
            REUANo reuaNo,
            ErrCd errCd,
            ProcResult procResult,
            BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        // コネクションの取得
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        try {

            // ＲＥ情報検索キー①（センタ接続装置ＩＤ）設定
            REInfoSelectBO reInfoSelect = new REInfoSelectBO();
            reInfoSelect.setCenterDivId(centerDivId.getValue());
            // ＲＥ情報検索キー②（ＲＥ・ＵＡ番号）設定
            reInfoSelect.setReuaNo(reuaNo.getValue());
            // ＲＥ情報検索処理
            REInfoSelectDAO reDAO = new REInfoSelectDAO();
            List reList = (List) reDAO.select(conn, reInfoSelect);
            // ＲＥ情報が取得できなかった場合はログを出力して処理終了
            if (reList.isEmpty()) {
                String [] messageValues =
                {"情報転送装置（ビル、ブロック支店、県域支店、サービスセンタ、"
                        + "資産管理会社、資産管理事業所、設置フロア、対応分類）"
                        , "センタ接続装置ＩＤ = " + reInfoSelect.getCenterDivId()
                        + "、ＲＥ・ＵＡ番号 = " + reInfoSelect.getReuaNo()};
                writeNoDataLog(messageValues);

                return;
            }

            RECommAlarmInfoBO reCommTrblAlarm = new RECommAlarmInfoBO();

            // ＲＥ情報取得、ＲＥ通信異常警報電文に設定
            reInfoSelect = (REInfoSelectBO) reList.get(0);

            // ＲＥ通信異常電文にＲＥ情報設定
            reCommTrblAlarm.setTikitansiSbtCd(TikitansiSbtCd.GENERAL);
            // v3_2-35 削除開始
            //reCommTrblAlarm.setTaioubunruiCd(new TaioubunruiCd(reInfoSelect.getTaioubunruiCd()));
            //reCommTrblAlarm.setTaioubunruiNm(new TaioubunruiNm(reInfoSelect.getTaioubunruiNm()));
            // v3_2-35 削除終了
            reCommTrblAlarm.setCenterDivId(new CenterDivId(reInfoSelect.getCenterDivId()));
            reCommTrblAlarm.setXferId(new XferId(reInfoSelect.getXferId()));
            reCommTrblAlarm.setBillId(new BillId(reInfoSelect.getBillId()));
            reCommTrblAlarm.setBillRid(new BillRid(reInfoSelect.getBillRid()));
            reCommTrblAlarm.setBlrankCd(new BlrankCd(reInfoSelect.getBlrankCd()));
            reCommTrblAlarm.setSisnkaiBkRid(new SisnkaiRid(reInfoSelect.getSisnkaiBkRid()));
            reCommTrblAlarm.setSotiId(new SotiId(reInfoSelect.getSotiId()));
            reCommTrblAlarm.setKsouchiRid(new KsouchiRid(reInfoSelect.getKsouchiRid()));
            reCommTrblAlarm.setSitenCd(new SitenCd(reInfoSelect.getSitenCd()));
            reCommTrblAlarm.setSitenRid(new SitenRid(reInfoSelect.getSitenRid()));
            reCommTrblAlarm.setEigyoCd(new EigyoCd(reInfoSelect.getEigyoCd()));
            reCommTrblAlarm.setEigyoRid(new EigyoRid(reInfoSelect.getEigyoRid()));
            reCommTrblAlarm.setScCd(new ScCd(reInfoSelect.getScCd()));
            reCommTrblAlarm.setScRid(new ScRid(reInfoSelect.getScRid()));
            reCommTrblAlarm.setFloorCd(new FloorCd(reInfoSelect.getFloorCd()));
            reCommTrblAlarm.setFloorNm(new FloorNm(reInfoSelect.getFloorNm()));
            reCommTrblAlarm.setSisnkaiSoCd(new SisnkaiCd(reInfoSelect.getSisnkaiSoCd()));
            reCommTrblAlarm.setSisnkaiSoRid(new SisnkaiRid(reInfoSelect.getSisnkaiSoRid()));
            reCommTrblAlarm.setSisnjghbCd(new SisnjghbCd(reInfoSelect.getSisnjghbCd()));
            reCommTrblAlarm.setSisnjgbuCd(new SisnjgbuCd(reInfoSelect.getSisnjgbuCd()));
            reCommTrblAlarm.setSisnjgshCd(new SisnjgshCd(reInfoSelect.getSisnjgshCd()));
            reCommTrblAlarm.setSisnjgshRid(new SisnjgshRid(reInfoSelect.getSisnjgshRid()));

            // 通信異常情報検索キー設定
            TushinSelectBO commInfoSelect = new TushinSelectBO();
            commInfoSelect.setTushinCd(TushinCdConstants.RE_COMM_TRBL);
            // 通信異常情報検索処理
            TushinSelectDAO tushinDAO = new TushinSelectDAO();
            List commList = (List) tushinDAO.select(conn, commInfoSelect);
            // 通信異常情報が取得できなかった場合はログを出力して処理終了
            if (commList.isEmpty()) {
                String [] messageValues =
                {"通信異常（警報種別）", "通信異常ＣＤ = " + commInfoSelect.getTushinCd()};
                writeNoDataLog(messageValues);

                return;
            }


            // 通信異常情報取得
            TushinInfoBO commTrblAlarm = (TushinInfoBO) commList.get(0);

            // ＲＥ通信異常電文に通信異常情報設定
            reCommTrblAlarm.setKeihouCd(commTrblAlarm.getKeihouCd());
            reCommTrblAlarm.setKeihouNm(commTrblAlarm.getKeihouNm());
            reCommTrblAlarm.setKeihouSbtCd(commTrblAlarm.getKeihouSbtCd());
            reCommTrblAlarm.setKeihouSbtNm(commTrblAlarm.getKeihouSbtNm());
            reCommTrblAlarm.setKeihoSibtCd(commTrblAlarm.getKeihoSibtCd());
            reCommTrblAlarm.setKeihoSistCd(commTrblAlarm.getKeihoSistCd());
            reCommTrblAlarm.setTidenMskFlg(commTrblAlarm.getTidenMskFlg());
            reCommTrblAlarm.setKeihoMskFlg(commTrblAlarm.getKeihoMskFlg());

            // ＲＥ通信異常電文から設定する項目、規定値設定項目を設定
            reCommTrblAlarm.setMsgKind(MsgKind.RE_COMM_KIND);              // 電文種別

            reCommTrblAlarm.setHeHuFlg(heHuFlg);                           // 発生・復旧フラグ

            reCommTrblAlarm.setKeihodtSbt(KeihodtSbt.INIT);                // 警報日時識別
            reCommTrblAlarm.setMbFlg(MbFlg.MKEI);                          // Ｍ系・簡易ＲＥ識別フラグ
            reCommTrblAlarm.setProcResult(procResult);                     // 処理結果
            reCommTrblAlarm.setErrCd(errCd);                               // エラーコード
            reCommTrblAlarm.setSinsetuFlg(SinsetuFlg.NOT_EXIST);           // 新設中試験モードフラグ
            reCommTrblAlarm.setAutoDevFlg(AutoDevFlg.NONTARGET);           // 自動配信対象フラグ
            // v3_2-16 削除行
            //reCommTrblAlarm.setAutoTaioFlg(AutoTaioFlg.NON_CORRESPOND);    // 自動対応管理フラグ

            // v3_2-16 追加開始
            //自動対応管理フラグを取得し、警報電文に設定する。

            if (reCommTrblAlarm.getHeHuFlg().isRest()) {
                // 自動対応管理フラグ０（自動発行対象外）を設定
                reCommTrblAlarm.setAutoTaioFlg(AutoTaioFlg.NON_CORRESPOND);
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
            //情報転送装置ＩＤ
            supportInfoSelectInputBO.setXferId(reInfoSelect.getSotiId());
            //監視装置ID
            supportInfoSelectInputBO.setSotiId(reInfoSelect.getSotiId());
            //資産管理会社CD(ビル)
            supportInfoSelectInputBO.setSisnkaiBillCd(reInfoSelect.getSisnkaiBillCd());
            //資産管理会社CD(装置)
            supportInfoSelectInputBO.setSisnkaiSotCdw(reInfoSelect.getSisnkaiSoCd());
            //ビルID
            supportInfoSelectInputBO.setBillIdw(reInfoSelect.getBillId());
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
            dbSupportInfoCenterSelectList = (List)supportInfoTransSelectDAO.select(conn, supportInfoSelectInputBO);

            SupportInfoSelectResultBO supportInfoSelectResultBO = (SupportInfoSelectResultBO)
                dbSupportInfoCenterSelectList.get(0);

            //対応分類ＣＤ
            reCommTrblAlarm.setTaioubunruiCd(new TaioubunruiCd(supportInfoSelectResultBO.getTaioubunruiCd()));
            //対応分類名称
            reCommTrblAlarm.setTaioubunruiNm(new TaioubunruiNm(supportInfoSelectResultBO.getTaioubunruiNm()));

            // v3_2-35 追加終了
            // コンテキストに設定
            //  -> コンテキストに乗せたまま呼び出し元まで渡します。
            context.put(MEAS_THRHLD_COMM_TRBL, reCommTrblAlarm);

            if (MHH.isDebug()) {
                MHH.debug(reCommTrblAlarm.toString());
            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

    }

    /**
     * <p>[概 要] 情報転送装置状態管理Eを更新し、MURE通信異常復旧の判定を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param measMsg 計測しきい値逸脱初期情報電文
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException DBアクセスエラーが発生した場合
     */
    private void judgeMURERest(
            MeasThrhldDvatInitInfoBO measMsg,
            BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        // 検索用のDAOです。
        AbstractSelectDAO getDAO;
        // 検索結果の一時格納用です。
        List ret;

        // DB接続を取り出します。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // このREの、*更新前の* MURE通信状態判定CDを取得しておきます。
        getDAO = new MureTushinCdGetDAO();
        MureTushinCdGetBO mtcBo = new MureTushinCdGetBO();
        mtcBo.setCenterDivId(measMsg.getCenterDivId());
        mtcBo.setReUaNo(measMsg.getREUANo());
        ret = (List)getDAO.select(conn, mtcBo);
        int beforeMureTushinCd = ((Integer)ret.get(0)).intValue();
        // II-V1-5-3 追加開始
        int beforeReTushinCd = ((Integer)ret.get(1)).intValue();
        // II-V1-5-3 追加終了


        // 電文のエラーコードから、更新する通信状態を判定します。
        ErrCd errCd = measMsg.getErrCode();

        int mureTushinCd = NullValueConstants.INT_NULL;   // MURE通信状態判定CD
        int reTushinCd = NullValueConstants.INT_NULL;     // RE通信状態判定CD

        if (errCd.isNormal()) {
            // "異常なし"の場合:
            mureTushinCd = MureTushinCdConstants.CONNECTED;  // "接続済"
            reTushinCd = ReTushinCdConstants.CONNECTED;      // "接続済"
        } else if (errCd.isNoSuchRe()) {
            // "該当REなし"の場合:
            mureTushinCd = MureTushinCdConstants.NOT_INSTALLED;  // "未設置"
            reTushinCd = ReTushinCdConstants.NOT_INSTALLED;      // "未設置"
        } else if (errCd.isReCommunicationError()) {
            // "RE通信異常"の場合:
            mureTushinCd = MureTushinCdConstants.COMM_TROUBLE;  // "通信異常"
            reTushinCd = ReTushinCdConstants.COMM_TROUBLE;      // "通信異常"
        } else if (errCd.isOperationWasRegulated()) {
            // "業務規制中"の場合:
            mureTushinCd = MureTushinCdConstants.REGULATION;  // "規制中"
            reTushinCd = ReTushinCdConstants.REGULATION;      // "規制中"
        }
        // 上記以外はありえません。


        // 更新用のパラメータBOを設定します。
        XferPosUpdateInfoBO param = new XferPosUpdateInfoBO();
        param.setMureTushinCd(mureTushinCd);           // MURE通信状態判定CD
        param.setReTushinCd(reTushinCd);               // RE通信状態判定CD
        param.setCenterDivId(measMsg.getCenterDivId().getValue());  // センタ接続装置ID
        param.setXferuaNo(measMsg.getREUANo().getValue());          // 情報転送装置UA
        param.setFunctionId(FunctionConstants.COMM_TRBL_ID);        // 機能ID("通信異常機能")

        // 判定された値で情報転送装置状態管理Eを更新します。
        AbstractUpdateDAO updDAO = new XferPosUpdateDAO();
        int updCnt = updDAO.update(conn, param);

        MHH.debug("情報転送装置状態管理E(計測初期): " + updCnt + "件更新しました。");


        // CWK2-0004 SP 削除開始
        //// 更新前のMURE通信状態判定CDが"接続済み"だった場合のみ
        //// MURE立ち上げシーケンス中と判断して、MURE復旧の判定を行います。
        //if (beforeMureTushinCd != MureTushinCdConstants.CONNECTED) {
        //    MHH.debug("MURE立ち上げシーケンスではありません。");
        //    return;
        //}
        // CWK2-0004 SP 削除終了

        // 情報転送装置状態管理Eから、初期情報取得が完了していないREの件数を取得します。
        getDAO = new DuringReqInitREGetDAO();
        ret = (List)getDAO.select(conn, measMsg);
        int reqCnt = ((Integer)ret.get(0)).intValue();

        // まだのREが存在する場合: 処理なし
        if (reqCnt > 0) {
            MHH.debug("計測初期情報取得は未完了: MURE通信異常はまだ復旧しません。");
            return;
        }

        // CWK2-0004 SP 追加開始
        // 初期情報要求の完了をMURE/IMRE初期情報取得要求管理機能に通知
        if (MHH.isDebug()) {
            MHH.debug("ユニット初期情報要求終了通知 >>> " + measMsg.getIpAddress());
        }
        MureInitialLoadingManager.getInstance().endInitialLoading(measMsg.getIpAddress());

        // 更新前のMURE通信状態判定CDが"接続済み"だった場合のみ
        // MURE立ち上げシーケンス中と判断して、MURE復旧の判定を行います。
        // II-V1-5-3 変更開始
        // if (beforeMureTushinCd != MureTushinCdConstants.CONNECTED) {
        if (beforeMureTushinCd != MureTushinCdConstants.CONNECTED
            || beforeReTushinCd != ReTushinCdConstants.REQUEST) {
        // II-V1-5-3 変更終了
            MHH.debug("MURE立ち上げシーケンスではありません。");
            return;
        }
        // CWK2-0004 SP 追加終了

        // 配下のすべてのREが初期情報取得完了: MURE通信異常復旧電文を生成します。
        MUREConnectTrblBO mureMsg = new MUREConnectTrblBO();

        mureMsg.setCenterDivId(measMsg.getCenterDivId());   // センタ接続装置ID
        mureMsg.setOpcSbtCd(measMsg.getOpcSbtCd());         // 東西OPC識別CD

        SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMddHHmmss");
        mureMsg.setClockInfo(new ClockInfo(formatter.format(new Date())));   // 時計情報
        mureMsg.setCommStatus(CommStatus.NORMAL);     // 通信状態 = "通信異常復旧"
        mureMsg.setProcResult(ProcResult.NORMAL);     // 処理結果 = "正常"
        mureMsg.setErrCode(ErrCd.NORMAL);             // エラーコード = "異常なし"

        if (MHH.isDebug()) {
            MHH.debug("MURE通信異常復旧電文(編集前): " + mureMsg.toString());
        }


        // MURE接続異常編集処理に残りの項目の編集処理を委譲します。
        context.put(MUREConnectTrblBO.MESSAGE_KEY, mureMsg);

        IBusinessComponent bc = new MUREConnectTrblBC(context);
        bc.action();

        // CWK2-0187 PT2 追加開始
        // センタ接続装置・通信サーバ管理テーブルの通信サーバ状態フラグを監視中に更新します。
        CentTusinFlgMonitorUpdateDAO monitorUpdDao = new CentTusinFlgMonitorUpdateDAO();
        int tusinUpdCnt = monitorUpdDao.update(conn, measMsg.getCenterDivId());
        if (MHH.isDebug()) {
            MHH.debug("センタ接続装置・通信サーバ管理En：" + tusinUpdCnt + "件更新しました。");
        }
        // CWK2-0187 PT2 追加終了
        // MURE通信異常復旧電文がコンテキストに設定されて返ってきます。
        //  -> コンテキストに乗せたまま呼び出し元まで渡します。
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
 * $Log: MeasThrhldCommTrblBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

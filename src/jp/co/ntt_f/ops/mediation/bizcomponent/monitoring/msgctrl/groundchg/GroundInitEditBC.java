package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.msgctrl.groundchg;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.Iterator;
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
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.RgltStateProcessDivConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.AbstractMonitorMediationBC;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.keihousbt.KeihouSbtSelectBO;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.keihousbt.KeihouSbtSelectDAO;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.util.CompareGroundAlarmInfo;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.util.CompareMeasValAlarmInfo;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.util.RgltStateCheckBC;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.util.RgltStateCheckBO;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.monitorcomm.MsgSendReqBC;
import jp.co.ntt_f.ops.mediation.common.constants.FunctionConstants;
import jp.co.ntt_f.ops.mediation.common.constants.MessageIdConstants;
import jp.co.ntt_f.ops.mediation.common.constants.SendMessageKeyConstants;
import jp.co.ntt_f.ops.message.eis.common.items.ErrCd;
import jp.co.ntt_f.ops.message.eis.common.items.ProcResult;
import jp.co.ntt_f.ops.message.eis.mure.GroundInitInfoBO;
import jp.co.ntt_f.ops.message.eis.mure.items.GroundInfo;
import jp.co.ntt_f.ops.message.eis.node.MsgAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.group.AlarmInfoList;
import jp.co.ntt_f.ops.message.eis.node.group.GroundAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.group.MeasValAlarmInfoList;
import jp.co.ntt_f.ops.message.eis.node.items.HeHuFlg;
import jp.co.ntt_f.ops.message.eis.node.items.KeihodtSbt;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouNm;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouSbtCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouSbtNm;
import jp.co.ntt_f.ops.message.eis.node.items.MsgKind;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
//v3_2_16,35 追加開始
import jp.co.ntt_f.ops.common.bizcomponent.supportautoissue.SupportAutoIssueSelectDAO;
import jp.co.ntt_f.ops.common.bizcomponent.supportautoissue.SupportAutoIssueSelectInputBO;
import jp.co.ntt_f.ops.common.bizcomponent.supportclassification.SupportInfoMonitorSelectDAO;
import jp.co.ntt_f.ops.common.bizcomponent.supportclassification.SupportInfoSelectInputBO;
import jp.co.ntt_f.ops.common.bizcomponent.supportclassification.SupportInfoSelectResultBO;
import jp.co.ntt_f.ops.message.eis.node.items.TaioubunruiCd;
import jp.co.ntt_f.ops.message.eis.node.items.TaioubunruiNm;
import jp.co.ntt_f.ops.message.eis.node.items.AutoTaioFlg;
//v3_2_16,35 追加終了

/**
 * <p>[概 要] 地気初期情報編集処理クラスです。</p>
 * <p>[詳 細] ＭＵＲＥ／ＩＭＲＥから地気初期電文を受信し、名称やコードに変換後、
 *            警報分析機能へ送信します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] 2008/01/11 v3_2-16,35 変更。</p>
 * <p>Copyright(c) 2005,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 * @author 2008/01/11 李 哲換 v3_2-16,35 変更
 */
final class GroundInitEditBC extends AbstractMonitorMediationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GroundInitEditBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(GroundInitEditBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "地気初期情報編集処理";

    /**
     * ＲＥ試験中の地気端子番号です。
     */
    private static final short RE_TESTING_TERM_NO = 6;

    /**
     * 時間しきい値対象を表すフラグです。
     */
    private static final int TM_FLG_TAISHO = 1;

    /**
     * 汎用コードマスタ検索用のコード値です。
     */
    private static final String CODE_PROP = "1";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public GroundInitEditBC(BusinessComponentContext context) {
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
     * <p>[概 要] 入力チェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必要に応じて実装して下さい。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 入力チェック実行に失敗した場合
     * @throws EscapeBusinessComponentException 入力チェック実行に失敗した場合
     */
    protected void validate(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {
        // BOの作成
        IValidatable receivedMessage = (IValidatable)context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        // 電文の妥当性チェックを行う。
        if (!receivedMessage.isValid()) {
            writeMsgValidLog();
            throw new EscapeBusinessComponentException();
        }
    }


    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {
        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        // コネクションの取得
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // BOの作成
        GroundInitInfoBO receivedMessage = (GroundInitInfoBO)context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        // ＮＧ応答電文受信時はログを出力し処理終了
        if (receivedMessage.getProcResult().isAbnormal()) {
            if (MHH.isDebug()) {
                MHH.debug("ＮＧ応答電文を受信しました(エラーコード：" + receivedMessage.getErrCode().getValue() + ")");
                MHH.debug(FunctionConstants.GROUND_CHG_NM + "を終了します。");
            }
            throw new EscapeBusinessComponentException();
        }

        RgltStateCheckBO rgltBo = new RgltStateCheckBO();
        rgltBo.setProcessDiv(RgltStateProcessDivConstants.RE);                 // 処理区分にREをセットする。
        rgltBo.setCenterDivId(receivedMessage.getCenterDivId().getValue());    // センタ接続装置IDに地気初期情報電文.センタ接続装置IDをセットする。
        rgltBo.setXferuaNo(receivedMessage.getREUANo().getValue());            // REUA番号に地気初期情報電文.RE/UA番号をセットする。
        context.put(RgltStateCheckBO.RGLTSTATE_MESSAGE_KEY, rgltBo);
        new RgltStateCheckBC(context).action();
        rgltBo = (RgltStateCheckBO)context.get(RgltStateCheckBO.RGLTSTATE_MESSAGE_KEY);
        // 2.2 チェック処理が「電文破棄対象」の場合、処理を終了する。
        if (rgltBo.getRgltState() == RgltStateConstants.REGULATION) {
            if (MHH.isDebug()) {
                MHH.debug("業務規制中の為、電文を破棄して処理を終了します");
            }
            return;
        }

        // 警報電文生成
        MsgAlarmInfoBO msgAlarmInfo = new MsgAlarmInfoBO();

        // 電文共通ヘッダの設定
        msgAlarmInfo.setEisMessageId(new EisMessageId(MessageIdConstants.GROUND));                   // 電文ＩＤ
        msgAlarmInfo.setOpcSbtCd(receivedMessage.getOpcSbtCd());                                      // 東西ＯＰＣ識別ＣＤ
        msgAlarmInfo.setSenderFunctionName(new SenderFunctionName(FunctionConstants.GROUND_CHG_NM));  // 送信元機能名
        msgAlarmInfo.setSenderFunctionId(new SenderFunctionId(FunctionConstants.GROUND_CHG_ID));      // 送信元機能ID

        msgAlarmInfo.setMsgKind(MsgKind.GROUND_INIT_KIND);          // 電文種別
        msgAlarmInfo.setClockInfo(receivedMessage.getClockInfo());  // 時計情報

        IEisListItem alarmInfoList = msgAlarmInfo.getAlarmInfoList();

        // 地気受信情報
        GroundRecvInfoBO groundRecvBO = new GroundRecvInfoBO();

        groundRecvBO.setCenterDivId(receivedMessage.getCenterDivId());      // センタ接続装置ＩＤ
        groundRecvBO.setReuaNo(receivedMessage.getREUANo());                // ＲＥＵＡ番号

        // 地気情報検索処理
        GroundSelectDAO groundSelectDAO = new GroundSelectDAO(null);

        List dbGroundList;
        try {
            MHH.debug("groundSelectDAO 起動：");
            // 地気テーブルより取得した地気情報リスト
            dbGroundList = (List)groundSelectDAO.select(conn, groundRecvBO);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        IEisListItem recvGroundList = receivedMessage.getGroundInfoList();

        int recvGroundListPos = 0;          // 電文の地気情報リストの位置を表す
        int dbGroundListPos = 0;            // ＤＢの地気情報リストの位置を表す

        GroundInfo groundInfo = GroundInfo.NULL; // 地気情報
        GroundInfo reGroundInfo = GroundInfo.NULL; // 地気情報（ＲＥ試験中）

        short recvGroundTerminalNo = 0;       // 電文の地気端子番号
        short chikiTerminalNo = 0;            // ＤＢの地気端子番号
        short maxChikiTerminalNo = 0;         // ＤＢの最大地気端子番号

        // 地気作業情報
        GroundWorkInfoBO groundWorkInfoBO = new GroundWorkInfoBO();

        // ＤＢの地気端子番号取得
        if (!dbGroundList.isEmpty()) {
            groundWorkInfoBO = (GroundWorkInfoBO)dbGroundList.get(dbGroundList.size() - 1);
            maxChikiTerminalNo = groundWorkInfoBO.getChikiTermNo();
            groundWorkInfoBO = (GroundWorkInfoBO)dbGroundList.get(dbGroundListPos);
            chikiTerminalNo = groundWorkInfoBO.getChikiTermNo();
        }
        // 電文の地気端子番号取得
        if (recvGroundList.size() > 0) {
            groundInfo = (GroundInfo)recvGroundList.get(recvGroundListPos);
            recvGroundTerminalNo = groundInfo.getGroundTerminalNo();
        }

        for (short i = 1; i <= maxChikiTerminalNo; i++) {

            // ＲＥ試験中の場合
            if (i == RE_TESTING_TERM_NO) {

                // 電文有の場合
                if (i == recvGroundTerminalNo) {

                    reGroundInfo = groundInfo;
                      // 次の電文の地気情報を取得
                    if (++recvGroundListPos < recvGroundList.size()) {

                        groundInfo = (GroundInfo)recvGroundList.get(recvGroundListPos);
                        recvGroundTerminalNo = groundInfo.getGroundTerminalNo();
                    }
                }

            // ＲＥ試験中以外の場合
            } else {

                // 電文有、ＤＢ有の場合
                if (i == recvGroundTerminalNo && i == chikiTerminalNo) {

                    // 警報情報リストへ警報情報（地気）を追加する
                    //v3_2-16,35 修正行
                    //setGroundAlarmInfo(alarmInfoList, groundInfo, receivedMessage, groundWorkInfoBO);
                    setGroundAlarmInfo(alarmInfoList, groundInfo, receivedMessage, groundWorkInfoBO, conn);

                    // 次のＤＢの地気作業情報取得
                    if (++dbGroundListPos < dbGroundList.size()) {

                        groundWorkInfoBO = (GroundWorkInfoBO)dbGroundList.get(dbGroundListPos);
                        chikiTerminalNo = groundWorkInfoBO.getChikiTermNo();
                    }

                    // 次の電文の地気情報を取得
                    if (++recvGroundListPos < recvGroundList.size()) {

                        groundInfo = (GroundInfo)recvGroundList.get(recvGroundListPos);
                        recvGroundTerminalNo = groundInfo.getGroundTerminalNo();
                    }

                // ＤＢのみ有の場合
                } else if (i == chikiTerminalNo) {

                    // 警報情報リストへ警報情報（地気）を追加する
                    //v3_2-16,35 修正行
                    //setGroundAlarmInfo(alarmInfoList, GroundInfo.NULL, receivedMessage, groundWorkInfoBO);
                    setGroundAlarmInfo(alarmInfoList, GroundInfo.NULL, receivedMessage, groundWorkInfoBO, conn);
                    // 次のＤＢの地気作業情報取得
                    if (++dbGroundListPos < dbGroundList.size()) {

                        groundWorkInfoBO = (GroundWorkInfoBO)dbGroundList.get(dbGroundListPos);
                        chikiTerminalNo = groundWorkInfoBO.getChikiTermNo();
                    }

                // 電文にのみ有
                } else if (i == recvGroundTerminalNo) {
                     // ログ出力
                    String[] messageValue = new String[]{
                                  "地気情報（地気,警報種別,警報内容,対応分類,監視装置,ブロック支店,"
                                + "県域支店,サービスセンタ,ビル,資産管理会社,資産管理事業所,設置フロア）"
                                , "地気端子番号 = " + recvGroundTerminalNo + ",センタ接続装置ＩＤ = " + groundRecvBO.getCenterDivId()
                                + ",ＲＥＵＡ番号 = " + groundRecvBO.getReuaNo()};
                    writeNoDataLog(messageValue);

                    // 次の電文の地気情報を取得
                    if (++recvGroundListPos < recvGroundList.size()) {

                        groundInfo = (GroundInfo)recvGroundList.get(recvGroundListPos);
                        recvGroundTerminalNo = groundInfo.getGroundTerminalNo();
                    }
                }

            }

        }

        // ＤＢに存在せず電文に存在する場合
        for (; recvGroundListPos < recvGroundList.size(); recvGroundListPos++) {

            groundInfo = (GroundInfo)recvGroundList.get(recvGroundListPos);
            recvGroundTerminalNo = groundInfo.getGroundTerminalNo();

            // ＲＥ試験中の場合
            if (recvGroundTerminalNo == RE_TESTING_TERM_NO) {

                reGroundInfo = groundInfo;
            } else {
                // ログ出力
                String[] messageValue = new String[]{
                              "地気情報（地気,警報種別,警報内容,対応分類,監視装置,ブロック支店,"
                            + "県域支店,サービスセンタ,ビル,資産管理会社,資産管理事業所,設置フロア）"
                            , "地気端子番号 = " + recvGroundTerminalNo + ",センタ接続装置ＩＤ = " + groundRecvBO.getCenterDivId()
                            + ",ＲＥＵＡ番号 = " + groundRecvBO.getReuaNo()};
                writeNoDataLog(messageValue);
            }
        }

        // 最後にＲＥ試験中の設定を行う。
        // ＲＥ試験中地気作業情報
        GroundWorkInfoBO reWorkInfoBO = new GroundWorkInfoBO();
        reWorkInfoBO.setChikiTermNo(RE_TESTING_TERM_NO);

        // ＲＥ試験中情報取得
        GroundAlarmInfoBO groundAlarmInfoBO = getReSikenInfo(conn, groundRecvBO);
        reWorkInfoBO.setGroundAlarmInfoBO(groundAlarmInfoBO);

        // ＲＥ試験中の警報情報（地気）生成
        //v3_2-16,35 修正行
        //setGroundAlarmInfo(alarmInfoList, reGroundInfo, receivedMessage, reWorkInfoBO);
        setGroundAlarmInfo(alarmInfoList, reGroundInfo, receivedMessage, reWorkInfoBO, conn);

        // 警報情報リストのソート
        if (alarmInfoList != null && 0 < alarmInfoList.size()) {
            CompareGroundAlarmInfo compareGround = new CompareGroundAlarmInfo();
            ((AlarmInfoList)alarmInfoList).sort(alarmInfoList, compareGround);
        } else {
            writeNoAlarmInfoLog();
            throw new EscapeBusinessComponentException();
        }

        context.put(SendMessageKeyConstants.SEND_MSG_KEY, msgAlarmInfo);

        MeasInfoSelectBO measInfoSelectBO = new MeasInfoSelectBO();
        measInfoSelectBO.setCenterDivId(receivedMessage.getCenterDivId());      // センタ接続装置ＩＤ
        measInfoSelectBO.setReuaNo(receivedMessage.getREUANo());                // ＲＥＵＡ番号
        measInfoSelectBO.setMeasInfoList(receivedMessage.getMeasInfoList());    // 計測値情報リスト

        context.put(MeasInfoEditBC.MEAS_INFO_MSG_KEY, measInfoSelectBO);
        IBusinessComponent measInfoEditBC = new MeasInfoEditBC(context);
        measInfoEditBC.action();

        MeasValAlarmInfoList measValAlarmInfoList =
            msgAlarmInfo.getMeasValAlarmInfoList();

        // 警報情報(計測値)リストのソート
        if (measValAlarmInfoList != null && 0 < measValAlarmInfoList.size()) {
            CompareMeasValAlarmInfo compareMeas = new CompareMeasValAlarmInfo();
            measValAlarmInfoList.sort(measValAlarmInfoList, compareMeas);

        }

        // 電文送信依頼を行う。
        IBusinessComponent msgSendReqBC = new MsgSendReqBC(context);
        msgSendReqBC.action();

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 終了");
        }
    }

    /**
     * <p>[概 要] 警報情報リストに警報情報（地気）を追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2008/01/11　v3_2-16,35 追加</p>
     * @param alarmInfoList 警報情報リスト
     * @param groundInfo 地気情報
     * @param receivedMessage 地気初期情報
     * @param groundWorkInfoBO 地気作業情報
     * @param conn コネクション
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    //private void setGroundAlarmInfo(
    //        IEisListItem alarmInfoList,
    //        GroundInfo groundInfo,
    //        GroundInitInfoBO receivedMessage,
    //        GroundWorkInfoBO groundWorkInfoBO
    //) {
    private void setGroundAlarmInfo(
            IEisListItem alarmInfoList,
            GroundInfo groundInfo,
            GroundInitInfoBO receivedMessage,
            GroundWorkInfoBO groundWorkInfoBO,
            DBConnection conn
    ) throws BusinessComponentException {
        GroundAlarmInfoBO groundAlarmInfoBO = groundWorkInfoBO.getGroundAlarmInfoBO();

        // 警報情報（地気）がＮＵＬＬの場合は、処理をしない
        if (groundAlarmInfoBO == null) {
            return;
        }

        ProcResult procResult = receivedMessage.getProcResult();            // 処理結果
        ErrCd errCd = receivedMessage.getErrCode();                         // エラーコード別
        CenterDivId centerDivId = receivedMessage.getCenterDivId();         // センタ接続装置ＩＤ

        HeHuFlg heHuFlg = HeHuFlg.NULL;
        // 発生・復旧フラグ
        if (groundInfo.isOccurrence()) {

            heHuFlg = HeHuFlg.GEN;     // 発生
        }


        groundAlarmInfoBO.setMsgKind(MsgKind.GROUND_INIT_KIND);             // 電文種別
        groundAlarmInfoBO.setProcResult(procResult);                        // 処理結果
        groundAlarmInfoBO.setErrCd(errCd);                                  // エラーコード別
        groundAlarmInfoBO.setCenterDivId(centerDivId);                      // センタ接続装置ＩＤ

        groundAlarmInfoBO.setHeHuFlg(heHuFlg);                              // 発生復旧フラグ

        groundAlarmInfoBO.setKeihodtSbt(KeihodtSbt.INIT);                   // 警報日時識別

        // v3_2-16 追加開始
        if (groundWorkInfoBO.getChikiTermNo() != RE_TESTING_TERM_NO) {

            //自動対応管理フラグを設定する。（v3_2-16）

            if (heHuFlg.isRest() || groundAlarmInfoBO.getKeihouSbtCd().isUS()) {
                //  自動対応管理フラグ０（自動発行対象外）を設定
                groundAlarmInfoBO.setAutoTaioFlg(AutoTaioFlg.NON_CORRESPOND);
            } else {

                // 対応自動発行条件要否検索のパラメータ用BO
                SupportAutoIssueSelectInputBO supportAutoIssueSelectInputBO = new SupportAutoIssueSelectInputBO();

                //警報種別CD
                supportAutoIssueSelectInputBO.setKeihousbtCdw(groundAlarmInfoBO.getKeihouSbtCd().getValue());
                //警報識別CD
                supportAutoIssueSelectInputBO.setKeihoSibtCdw(groundAlarmInfoBO.getKeihoSibtCd().getValue());
                //警報識別詳細CD
                supportAutoIssueSelectInputBO.setKeihoSistCdw(groundAlarmInfoBO.getKeihoSistCd().getValue());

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
                    groundAlarmInfoBO.setAutoTaioFlg(AutoTaioFlg.AUTO_CORRESPOND);
                } else {
                    // 自動対応管理フラグ０（自動発行対象外）を設定
                    groundAlarmInfoBO.setAutoTaioFlg(AutoTaioFlg.NON_CORRESPOND);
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
            supportInfoSelectInputBO.setSotiId(groundAlarmInfoBO.getSotiId().getValue());
            //資産管理会社CD(ビル)
            supportInfoSelectInputBO.setSisnkaiBillCd(groundWorkInfoBO.getSisnkaiBillCd());
            //資産管理会社CD(装置)
            supportInfoSelectInputBO.setSisnkaiSotCdw(groundAlarmInfoBO.getSisnkaiSoCd().getValue());
            //ビルID
            supportInfoSelectInputBO.setBillIdw(groundAlarmInfoBO.getBillId().getValue());
            //警報種別CD
            supportInfoSelectInputBO.setKeihousbtCdw(groundAlarmInfoBO.getKeihouSbtCd().getValue());
            //警報内容CD
            supportInfoSelectInputBO.setKeihouCdw(groundAlarmInfoBO.getKeihouCd().getValue());
            //警報識別CD
            supportInfoSelectInputBO.setKeihoSibtCdw(groundAlarmInfoBO.getKeihoSibtCd().getValue());
            //警報識別詳細CD
            supportInfoSelectInputBO.setKeihoSistCdw(groundAlarmInfoBO.getKeihoSistCd().getValue());

            // 対応分類情報検索処理
            SupportInfoMonitorSelectDAO supportInfoMonitorSelectDAO = new SupportInfoMonitorSelectDAO(null);

            List dbSupportInfoMonitorSelectList;

            try {
                // 対応分類情報検索クラスの実行
                dbSupportInfoMonitorSelectList = (List)supportInfoMonitorSelectDAO.select(conn,
                        supportInfoSelectInputBO);
            } catch (SQLException e) {
                throw new BusinessComponentException(e.getMessage(), e);
            }

             SupportInfoSelectResultBO supportInfoSelectResultBO = (SupportInfoSelectResultBO)
                  dbSupportInfoMonitorSelectList.get(0);

            //対応分類ＣＤ
             groundAlarmInfoBO.setTaioubunruiCd(new TaioubunruiCd(supportInfoSelectResultBO.getTaioubunruiCd()));
            //対応分類名称
             groundAlarmInfoBO.setTaioubunruiNm(new TaioubunruiNm(supportInfoSelectResultBO.getTaioubunruiNm()));

        }
        // v3_2-35 追加終了

        // リストに追加
        alarmInfoList.add(groundAlarmInfoBO);

        if (groundWorkInfoBO.getTm1Flg() == TM_FLG_TAISHO) {

            GroundAlarmInfoBO tm1GroundAlarmInfoBO = groundWorkInfoBO.getTm1GroundAlarmInfoBO();

            if (tm1GroundAlarmInfoBO == null) {
                // ログ出力
                String[] messageValue = new String[]{
                        "時間しきい値１情報（地気,警報種別,対応分類）"
                      , "地気ＩＤ = " + groundAlarmInfoBO.getChikiId()};
                writeNoDataLog(messageValue);

            } else {
                tm1GroundAlarmInfoBO.setMsgKind(MsgKind.GROUND_INIT_KIND);             // 電文種別
                tm1GroundAlarmInfoBO.setProcResult(procResult);                        // 処理結果
                tm1GroundAlarmInfoBO.setErrCd(errCd);                                  // エラーコード別
                tm1GroundAlarmInfoBO.setCenterDivId(centerDivId);                      // センタ接続装置ＩＤ

                tm1GroundAlarmInfoBO.setHeHuFlg(heHuFlg);                              // 発生復旧フラグ

                tm1GroundAlarmInfoBO.setKeihodtSbt(KeihodtSbt.INIT);                   // 警報日時識別

                // リストに追加
                alarmInfoList.add(tm1GroundAlarmInfoBO);
            }
        }

        if (groundWorkInfoBO.getTm2Flg() == TM_FLG_TAISHO) {

            GroundAlarmInfoBO tm2GroundAlarmInfoBO = groundWorkInfoBO.getTm2GroundAlarmInfoBO();

            if (tm2GroundAlarmInfoBO == null) {
                // ログ出力
                String[] messageValue = new String[]{
                        "時間しきい値２情報（地気,警報種別,対応分類）"
                      , "地気ＩＤ = " + groundAlarmInfoBO.getChikiId()};
                writeNoDataLog(messageValue);

            } else {
                tm2GroundAlarmInfoBO.setMsgKind(MsgKind.GROUND_INIT_KIND);             // 電文種別
                tm2GroundAlarmInfoBO.setProcResult(procResult);                        // 処理結果
                tm2GroundAlarmInfoBO.setErrCd(errCd);                                  // エラーコード別
                tm2GroundAlarmInfoBO.setCenterDivId(centerDivId);                      // センタ接続装置ＩＤ

                tm2GroundAlarmInfoBO.setHeHuFlg(heHuFlg);                              // 発生復旧フラグ

                tm2GroundAlarmInfoBO.setKeihodtSbt(KeihodtSbt.INIT);                   // 警報日時識別

                // リストに追加
                alarmInfoList.add(tm2GroundAlarmInfoBO);
            }
        }

    }

    /**
     * <p>[概 要] ＲＥ試験中情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクション
     * @param groundRecvBO 地気受信情報
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @return ＲＥ試験中情報
     */
    private GroundAlarmInfoBO getReSikenInfo (
            DBConnection conn,
            GroundRecvInfoBO groundRecvBO
    )throws BusinessComponentException, EscapeBusinessComponentException {

        List lstREinfo;
        try {
            // ＲＥ試験中情報検索処理
            MHH.debug("groundRESelectDAO 起動：");

            GroundRESelectDAO groundRESelectDAO = new GroundRESelectDAO(null);
            lstREinfo = (List) groundRESelectDAO.select(conn, groundRecvBO);


            if (lstREinfo.isEmpty()) {
                // エラー処理
                String[] messageValue = new String[]{
                                "ＲＥ試験中情報（情報転送装置,対応分類,ブロック支店,県域支店,サービスセンタ,"
                                + "ビル,資産管理会社,資産管理事業所,設置フロア）"
                                , "センタ接続装置ＩＤ = " + groundRecvBO.getCenterDivId()
                                + "ＲＥＵＡ番号 = " + groundRecvBO.getReuaNo()};
                writeNoDataLog(messageValue);
                return null;
            }

            GroundAlarmInfoBO groundAlarmInfoBO = (GroundAlarmInfoBO) lstREinfo.get(0);

            if (MHH.isDebug()) {
                MHH.debug("groundAlarmInfoBO groundAlarmInfoBO(ＲＥ情報) >>> "
                          + groundAlarmInfoBO.toString());
            }

            // ＲＥ試験中 警報種別名称取得
            KeihouSbtSelectBO keihousbtSelectBO = new KeihouSbtSelectBO();
            keihousbtSelectBO.setKeihousbtCd((short) KeihouSbtCdConstants.RE_TESTING);

            // 警報種別名称取得
            List lstKeihousbt;

            MHH.debug("KeihousbtSelectDAO 起動：");
            KeihouSbtSelectDAO keihousbtSelectDAO = new KeihouSbtSelectDAO(null);
            lstKeihousbt = (List) keihousbtSelectDAO.select(conn, keihousbtSelectBO);

            if (lstKeihousbt.isEmpty()) {
                // ログ出力
                String[] messageValue = new String[]
                    {"警報種別", "警報種別ＣＤ = " + keihousbtSelectBO.getKeihousbtCd()};
                writeNoDataLog(messageValue);
                return null;
            }

            KeihouSbtSelectBO keihouSbtSelectBO = (KeihouSbtSelectBO) lstKeihousbt.get(0);

            if (MHH.isDebug()) {
                MHH.debug("KeihouSbtSelectBO keihouSbtSelectBO >>> "
                          + keihouSbtSelectBO.toString());
            }
            groundAlarmInfoBO.setKeihouSbtCd(new KeihouSbtCd(
                            keihouSbtSelectBO.getKeihousbtCd()));
            groundAlarmInfoBO.setKeihouSbtNm(new KeihouSbtNm(
                            keihouSbtSelectBO.getKeihousbtNm()));

            // 汎用コードマスタからRE試験・警報内容名称を取得する
            Iterator multiIt =
                MultipurpCodeManager.getMultipurpCodeIt(conn, MultipurpCodeManager.KEIHOU_CD, CODE_PROP);

            KeihouCd keihouCd = KeihouCd.NULL;
            KeihouNm keihouNm = KeihouNm.NULL;

            if (multiIt.hasNext()) {

                HashMap data = (HashMap) multiIt.next();
                keihouCd = new KeihouCd(Integer.parseInt((String) data.get(MultipurpCodeManager.CODE_PROP1)));
                keihouNm = new KeihouNm((String) data.get(MultipurpCodeManager.CODE_PROP2));
            }
            groundAlarmInfoBO.setKeihouCd(keihouCd);
            groundAlarmInfoBO.setKeihouNm(keihouNm);

            return groundAlarmInfoBO;
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

}

/*
 * $Log: GroundInitEditBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

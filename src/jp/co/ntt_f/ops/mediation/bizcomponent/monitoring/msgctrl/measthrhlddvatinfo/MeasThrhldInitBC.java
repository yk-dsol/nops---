package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.msgctrl.measthrhlddvatinfo;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.eis.IEisListItem;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.message.eis.IValidatable;
import jp.co.ntt_f.ops.base.message.eis.items.node.EisMessageId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.RgltStateConstants;
//v3_2_16,35 追加開始
import jp.co.ntt_f.ops.common.bizcomponent.supportautoissue.SupportAutoIssueSelectInputBO;
import jp.co.ntt_f.ops.common.bizcomponent.supportautoissue.SupportAutoIssueSelectDAO;
import jp.co.ntt_f.ops.common.bizcomponent.supportclassification.SupportInfoMonitorSelectDAO;
import jp.co.ntt_f.ops.common.bizcomponent.supportclassification.SupportInfoSelectInputBO;
import jp.co.ntt_f.ops.common.bizcomponent.supportclassification.SupportInfoSelectResultBO;
//v3_2_16,35 追加終了
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.KyokuseiConstants;
import jp.co.ntt_f.ops.common.constants.RgltStateProcessDivConstants;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.AbstractMonitorMediationBC;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.util.CalcMeasVal;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.util.RgltStateCheckBC;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.util.RgltStateCheckBO;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.monitorcomm.MsgSendReqBC;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.msgctrl.bizrglt.RgltAlarmEditBC;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.msgctrl.commtrbl.MUREConnectTrblBC;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.msgctrl.commtrbl.MeasThrhldCommTrblBC;
import jp.co.ntt_f.ops.mediation.common.constants.FunctionConstants;
import jp.co.ntt_f.ops.mediation.common.constants.MessageIdConstants;
import jp.co.ntt_f.ops.mediation.common.constants.SendMessageKeyConstants;
import jp.co.ntt_f.ops.message.eis.mure.MeasThrhldDvatInitInfoBO;
import jp.co.ntt_f.ops.message.eis.mure.group.DvatInfoGroup;
import jp.co.ntt_f.ops.message.eis.mure.items.MaxMinValueStat;
import jp.co.ntt_f.ops.message.eis.node.MsgAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.group.MeasAlarmInfoBO;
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
import jp.co.ntt_f.ops.message.eis.node.items.KeihoMskFlg;
import jp.co.ntt_f.ops.message.eis.node.items.KeihoSibtCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeihoSistCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeihodtSbt;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouNm;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouSbtCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouSbtNm;
// CWK2-0175 SI4 追加開始
import jp.co.ntt_f.ops.message.eis.node.items.Keisoku;
import jp.co.ntt_f.ops.message.eis.node.items.KeisokuErrCd;
//CWK2-0175 SI4 追加終了
import jp.co.ntt_f.ops.message.eis.node.items.KeisokuId;
import jp.co.ntt_f.ops.message.eis.node.items.KeisokutaniCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeisokutaniNm;
import jp.co.ntt_f.ops.message.eis.node.items.KeisokutansisbtCd;
import jp.co.ntt_f.ops.message.eis.node.items.KsouchiRid;
import jp.co.ntt_f.ops.message.eis.node.items.Kyokusei;
import jp.co.ntt_f.ops.message.eis.node.items.MacroFlg;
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
import jp.co.ntt_f.ops.message.eis.node.items.UnitSu;
import jp.co.ntt_f.ops.message.eis.node.items.XferId;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 計測しきい値初期情報編集処理クラスです。</p>
 * <p>[詳 細] ＭＵＲＥ／ＩＭＲＥから計測しきい値初期電文を受信し、名称やコードに変換後、
 *            警報分析機能へ送信します。<br>
 *            通信異常機能へ、ＲＥ通信異常警報、業務規制警報、ＭＵＲＥ通信異常復旧警報の作成を依頼します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] 2006/04/25 CWK2-0175 SI4 対応。</p>
 * <p>[履 歴] 2007/12/12 v3_2-16,35 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 * @author 2006/4/25 鈴木 加奈 CWK2-0175 SI4 バグ修正
 * @author 2007/12/12 李 哲換 v3_2-16,35 変更
 */
final class MeasThrhldInitBC extends AbstractMonitorMediationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MeasThrhldInitBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(MeasThrhldInitBC.class);

    /**
     * しきい値逸脱対象を表すフラグです。
     */
    private static final short DVAT_FLG_TAISHO = 1;

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "計測しきい値初期情報編集処理";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MeasThrhldInitBC(BusinessComponentContext context) {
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

        // コネクションの取得
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // 警報電文生成
        MsgAlarmInfoBO msgAlarmInfo = new MsgAlarmInfoBO();

        // ノード間用の警報リスト
        IEisListItem alarmInfoList = msgAlarmInfo.getAlarmInfoList();


        // BOの作成
        MeasThrhldDvatInitInfoBO receivedMessage =
            (MeasThrhldDvatInitInfoBO)context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        if (MHH.isDebug()) {
            MHH.debug("■業務規制状態チェック処理パラメータ編集");
        }
        RgltStateCheckBO rgltBo = new RgltStateCheckBO();
        rgltBo.setProcessDiv(RgltStateProcessDivConstants.RE);                 // 処理区分にREをセットする。
        rgltBo.setCenterDivId(receivedMessage.getCenterDivId().getValue());    // 計測しきい値逸脱初期情報電文.センタ接続装置IDをセットする。
        rgltBo.setXferuaNo(receivedMessage.getREUANo().getValue());            // REUA番号に計測しきい値逸脱初期情報電文.RE/UA番号をセットする。
        context.put(RgltStateCheckBO.RGLTSTATE_MESSAGE_KEY, rgltBo);
        if (MHH.isDebug()) {
            MHH.debug("□業務規制状態チェック条件BO：" + rgltBo.toString());
            MHH.debug("■業務規制状態チェック処理呼び出し");
        }
        new RgltStateCheckBC(context).action();
        rgltBo = (RgltStateCheckBO)context.get(RgltStateCheckBO.RGLTSTATE_MESSAGE_KEY);
        if (MHH.isDebug()) {
            MHH.debug("□業務規制状態チェック結果BO：" + rgltBo.toString());
        }
        // 2.2 チェック処理が「電文破棄対象」の場合、処理を終了する。
        if (rgltBo.getRgltState() == RgltStateConstants.REGULATION) {
            if (MHH.isDebug()) {
                MHH.debug("×破棄対象電文の為、" + FunctionConstants.GROUND_CHG_NM + "を終了します。");
            }
            throw new EscapeBusinessComponentException();
        }

        // 電文共通ヘッダの設定
        msgAlarmInfo.setEisMessageId(new EisMessageId(MessageIdConstants.MEAS_THRHLD));                 // 電文ＩＤ
        msgAlarmInfo.setOpcSbtCd(receivedMessage.getOpcSbtCd());                                        // 東西ＯＰＣ識別ＣＤ
        msgAlarmInfo.setSenderFunctionName(new SenderFunctionName(FunctionConstants.MEAS_THRHLD_NM));   // 送信元機能名
        msgAlarmInfo.setSenderFunctionId(new SenderFunctionId(FunctionConstants.MEAS_THRHLD_ID));       // 送信元機能ID

        msgAlarmInfo.setMsgKind(MsgKind.MEAS_INIT_KIND);                                                // 電文種別
        msgAlarmInfo.setClockInfo(receivedMessage.getClockInfo());                                      // 時計情報

        // ＲＥ通信異常をチェックし、警報情報（ＲＥ）を取得する。
        IBusinessComponent measThrhldCommTrblBC = new MeasThrhldCommTrblBC(context);
        measThrhldCommTrblBC.action();

        // ＲＥ通信異常情報を取得する。
        if (context.get(MeasThrhldCommTrblBC.MEAS_THRHLD_COMM_TRBL) != null) {

            // 警報情報リストに追加する。
            alarmInfoList.add((RECommAlarmInfoBO)context.get(MeasThrhldCommTrblBC.MEAS_THRHLD_COMM_TRBL));
            if (MHH.isDebug()) {
                MHH.debug("ＲＥ通信異常情報を警報情報リストに追加しました。");
            }
        }

        // 業務規制情報を取得する。
        if (context.get(RgltAlarmEditBC.RGLT_ALARM_LIST_KEY) != null) {
            // 警報情報リストに追加する。
            IEisListItem rgltList = (IEisListItem)context.get(RgltAlarmEditBC.RGLT_ALARM_LIST_KEY);
            // １件のみ
            alarmInfoList.add(rgltList.get(0));

            if (MHH.isDebug()) {
                MHH.debug("業務規制情報を警報情報リストに追加しました。");
            }
        }

        // ＮＧ応答電文受信時はログを出力し処理終了
        if (receivedMessage.getProcResult().isAbnormal()) {

            if (MHH.isDebug()) {
                MHH.debug("ＮＧ応答電文を受信しました(エラーコード：" + receivedMessage.getErrCode().getValue() + ")");
            }

            // 警報電文を送信依頼します。
            requestAlarmInfoMsg(msgAlarmInfo, context);

            // MURE通信異常復旧電文を送信依頼します。*REの後で*
            requestMURECommTrblMsg(context);

            return;
        }

        // 計測受信情報
        MeasRecvInfoBO measRecvBO = new MeasRecvInfoBO();

        measRecvBO.setCenterDivId(receivedMessage.getCenterDivId());      // センタ接続装置ＩＤ
        measRecvBO.setReuaNo(receivedMessage.getREUANo());                // ＲＥＵＡ番号

        // データ反映処理状態判定処理
        DataSaStsJudgeSelectDAO dataSaStsJudgeSelectDAO = new DataSaStsJudgeSelectDAO(null);

        List dataSaStsJudgeList;
        try {

            MHH.debug("dataSaStsJudgeSelectDAO 起動：");
            // データ反映処理状態判定検索クラスの実行
            dataSaStsJudgeList = (List)dataSaStsJudgeSelectDAO.select(conn, measRecvBO);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        // 設定値状態識別ＣＤの値を決定する。
        SetteiJyotaisbtCd setteiJyotaisbtCd;

        if (((Integer)dataSaStsJudgeList.get(0)).intValue() == 0) {
            setteiJyotaisbtCd = SetteiJyotaisbtCd.NOMAL;
        } else {
            setteiJyotaisbtCd = SetteiJyotaisbtCd.DATA_MAKE_DURING;
        }

        // 計測情報検索処理
        MeasInfoSelectDAO measInfoSelectDAO = new MeasInfoSelectDAO(null);

        List dbMeasInfoList;

        try {
            MHH.debug("measInfoSelectDAO 起動：");
            // 計測情報検索クラスの実行
            dbMeasInfoList = (List)measInfoSelectDAO.select(conn, measRecvBO);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        IEisListItem recvDvatInfoList = receivedMessage.getDvatInfoList();

        int recvDvatInfoListPos = 0;            // 電文の計測情報リストの位置を表す
        int dbMeasInfoListPos = 0;              // ＤＢの計測情報リストの位置を表す

        short recvMeasTerminalNo = 0;           // 電文の計測端子番号
        short keisokuNo = 0;                    // ＤＢの計測端子番号
        short maxKeisokuNo = 0;                 // ＤＢの最大計測端子番号

        // 計測作業情報
        MeasWorkInfoBO measWorkInfoBO = new MeasWorkInfoBO();

        // ＤＢの計測端子番号取得
        if (!dbMeasInfoList.isEmpty()) {
            measWorkInfoBO = (MeasWorkInfoBO)dbMeasInfoList.get(dbMeasInfoList.size() - 1);
            maxKeisokuNo = measWorkInfoBO.getKeisokuNo();
            measWorkInfoBO = (MeasWorkInfoBO)dbMeasInfoList.get(dbMeasInfoListPos);
            keisokuNo = measWorkInfoBO.getKeisokuNo();
        }

        DvatInfoGroup dvatInfoGroup = new DvatInfoGroup(); // 逸脱情報

        // 電文の計測端子番号取得
        if (recvDvatInfoList.size() > 0) {
            dvatInfoGroup = (DvatInfoGroup)recvDvatInfoList.get(recvDvatInfoListPos);
            recvMeasTerminalNo = dvatInfoGroup.getMeasTermNo().getValue();
        }

        for (short i = 1; i <= maxKeisokuNo; i++) {

            // 電文有、ＤＢ有の場合
            if (i == recvMeasTerminalNo && i == keisokuNo) {
                // 警報情報リストへ警報情報（計測）を追加する
              // v3_2-35 修正行
              //setMeasAlarmInfo(alarmInfoList, dvatInfoGroup, receivedMessage, measWorkInfoBO, setteiJyotaisbtCd);
                setMeasAlarmInfo(alarmInfoList, dvatInfoGroup, receivedMessage,
                     measWorkInfoBO, setteiJyotaisbtCd, conn);

                // 次のＤＢの計測作業情報取得
                if (++dbMeasInfoListPos < dbMeasInfoList.size()) {

                    measWorkInfoBO = (MeasWorkInfoBO)dbMeasInfoList.get(dbMeasInfoListPos);
                    keisokuNo = measWorkInfoBO.getKeisokuNo();
                }

                // 次の電文の計測情報を取得
                if (++recvDvatInfoListPos < recvDvatInfoList.size()) {

                    dvatInfoGroup = (DvatInfoGroup)recvDvatInfoList.get(recvDvatInfoListPos);
                    recvMeasTerminalNo = dvatInfoGroup.getMeasTermNo().getValue();
                }

            // ＤＢのみ有の場合
            } else if (i == keisokuNo) {

                // 警報情報リストへ警報情報（計測）を追加する
                setMeasAlarmInfo(
                // v3_2-35 修正行
                //alarmInfoList, new DvatInfoGroup(), receivedMessage, measWorkInfoBO, setteiJyotaisbtCd);
                alarmInfoList, new DvatInfoGroup(), receivedMessage, measWorkInfoBO, setteiJyotaisbtCd, conn);

                // 次のＤＢの計測作業情報取得
                if (++dbMeasInfoListPos < dbMeasInfoList.size()) {

                    measWorkInfoBO = (MeasWorkInfoBO)dbMeasInfoList.get(dbMeasInfoListPos);
                    keisokuNo = measWorkInfoBO.getKeisokuNo();
                }

            // 電文にのみ有
            } else if (i == recvMeasTerminalNo) {
                 // ログ出力
                String[] messageValue = new String[]{
                              "計測情報（計測,警報種別,警報内容,対応分類,監視装置,ブロック支店,"
                            + "県域支店,サービスセンタ,ビル,資産管理会社,資産管理事業所,設置フロア）"
                            , "計測端子番号 = " + recvMeasTerminalNo
                            + ",センタ接続装置ＩＤ = " + measRecvBO.getCenterDivId()
                            + ",ＲＥＵＡ番号 = " + measRecvBO.getReuaNo()};
                writeNoDataLog(messageValue);

                // 次の電文の計測情報を取得
                if (++recvDvatInfoListPos < recvDvatInfoList.size()) {

                    dvatInfoGroup = (DvatInfoGroup)recvDvatInfoList.get(recvDvatInfoListPos);
                    recvMeasTerminalNo = dvatInfoGroup.getMeasTermNo().getValue();
                }
            }
        }


        // ＤＢに存在せず電文に存在する場合
        for (; recvDvatInfoListPos < recvDvatInfoList.size(); recvDvatInfoListPos++) {

            dvatInfoGroup = (DvatInfoGroup)recvDvatInfoList.get(recvDvatInfoListPos);
            recvMeasTerminalNo = dvatInfoGroup.getMeasTermNo().getValue();

            // ログ出力
            String[] messageValue = new String[]{
                          "計測情報情報（地気,警報種別,警報内容,対応分類,監視装置,ブロック支店,"
                        + "県域支店,サービスセンタ,ビル,資産管理会社,資産管理事業所,設置フロア）"
                        , "計測端子番号 = " + recvMeasTerminalNo
                        + ",センタ接続装置ＩＤ = " + measRecvBO.getCenterDivId()
                        + ",ＲＥＵＡ番号 = " + measRecvBO.getReuaNo()};
            writeNoDataLog(messageValue);
        }
        // CWK2-0175 SI4 追加開始
        if (MHH.isDebug()) {
            MHH.debug(msgAlarmInfo.toString());
        }
        // CWK2-0175 SI4 追加終了

        // 警報電文を送信依頼します。
        requestAlarmInfoMsg(msgAlarmInfo, context);

        // MURE通信異常復旧電文を送信依頼します。
        requestMURECommTrblMsg(context);
    }

    /**
     * <p>[概 要] 警報情報リストに警報情報（計測）を追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/12/13 李 哲換 v3_2_35 対応。</p>
     * @param alarmInfoList 警報情報リスト
     * @param dvatInfoGroup 逸脱情報
     * @param receivedMessage 計測しきい値逸脱初期情報
     * @param measWorkInfoBO 計測作業情報
     * @param setteiJyotaisbtCd 設定値状態識別ＣＤ
     * @param conn コネクション
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     */
    //private void setMeasAlarmInfo(
    //        IEisListItem alarmInfoList,
    //        DvatInfoGroup dvatInfoGroup,
    //        MeasThrhldDvatInitInfoBO receivedMessage,
    //        MeasWorkInfoBO measWorkInfoBO,
    //        SetteiJyotaisbtCd setteiJyotaisbtCd
    //) {
    private void setMeasAlarmInfo(
            IEisListItem alarmInfoList,
            DvatInfoGroup dvatInfoGroup,
            MeasThrhldDvatInitInfoBO receivedMessage,
            MeasWorkInfoBO measWorkInfoBO,
            SetteiJyotaisbtCd setteiJyotaisbtCd,
            DBConnection conn
    ) throws BusinessComponentException {
        // 計測共通情報
        MeasCommonInfoSelectBO measCommonInfo = measWorkInfoBO.getMeasCommonInfoBO();

        // CWK2-0175 SI4 修正開始
//        // 計測値の設定
//        CalcMeasVal calcMeasVal = new CalcMeasVal(
//                                        dvatInfoGroup.getMeasInfo(),
//                                        measCommonInfo.getKeisokutansisbtCd(),
//                                        measCommonInfo.getBairitu(),
//                                        measCommonInfo.getHosei(),
//                                        measCommonInfo.getKyokusei()
//                                        );
        CalcMeasVal calcMeasVal = null;
        // 逸脱情報が存在する場合
        if (!dvatInfoGroup.getMeasInfo().isNull()) {
            // 計測値の設定
            calcMeasVal = new CalcMeasVal(
                                dvatInfoGroup.getMeasInfo(),
                                measCommonInfo.getKeisokutansisbtCd(),
                                measCommonInfo.getBairitu(),
                                measCommonInfo.getHosei(),
                                measCommonInfo.getKyokusei()
                                );
        }
        // CWK2-0175 SI4 修正終了

        MaxMinValueStat maxMinValueStat = dvatInfoGroup.getMaxMinValueStat();

        // ▼▼▼▼▼ 監視上限逸脱情報を警報情報（計測）に設定 ▼▼▼▼▼
        HeHuFlg knUpHeHuFlg;

        if (maxMinValueStat.isMax1DvatOccur()) {
            knUpHeHuFlg = HeHuFlg.GEN;
        } else {
            knUpHeHuFlg = HeHuFlg.NULL;
        }
        if (measCommonInfo.getKnUpFlg() == DVAT_FLG_TAISHO) {

            ThrhldInfoSelectBO knUpThrhldInfoBO = measWorkInfoBO.getKnUpThrhldInfoBO();

            if (knUpThrhldInfoBO == null) {
                // ログ出力
                String[] messageValue = new String[]{
                        "監視上限しきい値情報（計測,警報種別,対応分類）"
                      , "計測ＩＤ = " + measCommonInfo.getKeisokuId()
                };
                writeNoDataLog(messageValue);

                // 警報種別ＣＤが不正の場合
            } else if (!checkKeihousbtCd(knUpThrhldInfoBO)) {
                // ログ出力
                String[] messageValue = new String[]{
                        "計測しきい値（監視上限）"
                      , "警報種別ＣＤ = " + knUpThrhldInfoBO.getKeihousbtCd()
                      , "計測"
                      , "計測ＩＤ = " + measCommonInfo.getKeisokuId()};
                writeWarningLog("LZ00109", messageValue);

            } else {

                // 警報情報（計測）の取得
                MeasAlarmInfoBO measAlarmInfoBO =
                  // v3_2-35 修正開始
                                        //getMeasAlarmInfoBO(knUpThrhldInfoBO,
                                        //                    measCommonInfo,
                                        //                    receivedMessage,
                                        //                    calcMeasVal,
                                        //                    setteiJyotaisbtCd,
                                        //                    knUpHeHuFlg,
                                        //                    KeihoSistCd.MONITOR_MAX_THRHLD,
                                        //                    SetteisbtCd.SETUP_VAL_MAX);
                    getMeasAlarmInfoBO(knUpThrhldInfoBO,
                            measCommonInfo,
                            receivedMessage,
                            calcMeasVal,
                            setteiJyotaisbtCd,
                            knUpHeHuFlg,
                            KeihoSistCd.MONITOR_MAX_THRHLD,
                            SetteisbtCd.SETUP_VAL_MAX,
                            conn);
                // v3_2-35 修正終了
                alarmInfoList.add(measAlarmInfoBO);
            }
        } else if (!knUpHeHuFlg.isNull()) {
            // ログ出力
            String[] messageValue = new String[]{"計測ＩＤ = " + measCommonInfo.getKeisokuId()};
            writeWarningLog("LA00001", messageValue);
        }
        // △△△△△ 監視上限逸脱情報を警報情報（計測）に設定 △△△△△
        // ▼▼▼▼▼ 保全上限逸脱情報を警報情報（計測）に設定 ▼▼▼▼▼
        HeHuFlg hzUpHeHuFlg;

        if (maxMinValueStat.isMax2DvatOccur()) {
            hzUpHeHuFlg = HeHuFlg.GEN;
        } else {
            hzUpHeHuFlg = HeHuFlg.NULL;
        }
        if (measCommonInfo.getHzUpFlg() == DVAT_FLG_TAISHO) {

            ThrhldInfoSelectBO hzUpThrhldInfoBO = measWorkInfoBO.getHzUpThrhldInfoBO();

            if (hzUpThrhldInfoBO == null) {
                // ログ出力
                String[] messageValue = new String[]{
                        "保全上限しきい値情報（計測,警報種別,対応分類）"
                      , "計測ＩＤ = " + measCommonInfo.getKeisokuId()
                };
                writeNoDataLog(messageValue);

                // 警報種別ＣＤが不正の場合
            } else if (!checkKeihousbtCd(hzUpThrhldInfoBO)) {
                // ログ出力
                String[] messageValue = new String[]{
                        "計測しきい値（保全上限）"
                      , "警報種別ＣＤ = " + hzUpThrhldInfoBO.getKeihousbtCd()
                      , "計測"
                      , "計測ＩＤ = " + measCommonInfo.getKeisokuId()};
                writeWarningLog("LZ00109", messageValue);

            } else {

                // 警報情報（計測）の取得
                MeasAlarmInfoBO measAlarmInfoBO =
                    // v3_2-35 修正開始
                                        //getMeasAlarmInfoBO(hzUpThrhldInfoBO,
                                        //                    measCommonInfo,
                                        //                    receivedMessage,
                                        //                    calcMeasVal,
                                        //                    setteiJyotaisbtCd,
                                        //                    hzUpHeHuFlg,
                                        //                    KeihoSistCd.PRESERVE_MAX_THRHLD,
                                        //                    SetteisbtCd.SETUP_VAL_MAX);
                    getMeasAlarmInfoBO(hzUpThrhldInfoBO,
                            measCommonInfo,
                            receivedMessage,
                            calcMeasVal,
                            setteiJyotaisbtCd,
                            hzUpHeHuFlg,
                            KeihoSistCd.PRESERVE_MAX_THRHLD,
                            SetteisbtCd.SETUP_VAL_MAX,
                            conn);
                // v3_2-35 修正終了
                alarmInfoList.add(measAlarmInfoBO);

            }
        } else if (!hzUpHeHuFlg.isNull()) {
            // ログ出力
            String[] messageValue = new String[]{"計測ＩＤ = " + measCommonInfo.getKeisokuId()};
            writeWarningLog("LA00003", messageValue);
        }
        // △△△△△ 保全上限逸脱情報を警報情報（計測）に設定 △△△△△
        // ▼▼▼▼▼ 保全下限逸脱情報を警報情報（計測）に設定 ▼▼▼▼▼
        HeHuFlg hzDnHeHuFlg;

        if (maxMinValueStat.isMin2DvatOccur()) {
            hzDnHeHuFlg = HeHuFlg.GEN;
        } else {
            hzDnHeHuFlg = HeHuFlg.NULL;
        }
        if (measCommonInfo.getHzDnFlg() == DVAT_FLG_TAISHO) {

            ThrhldInfoSelectBO hzDnThrhldInfoBO = measWorkInfoBO.getHzDnThrhldInfoBO();

            if (hzDnThrhldInfoBO == null) {
                // ログ出力
                String[] messageValue = new String[]{
                        "保全下限しきい値情報（計測,警報種別,対応分類）"
                      , "計測ＩＤ = " + measCommonInfo.getKeisokuId()
                };
                writeNoDataLog(messageValue);

                // 警報種別ＣＤが不正の場合
            } else if (!checkKeihousbtCd(hzDnThrhldInfoBO)) {
                // ログ出力
                String[] messageValue = new String[]{
                        "計測しきい値（保全下限）"
                      , "警報種別ＣＤ = " + hzDnThrhldInfoBO.getKeihousbtCd()
                      , "計測"
                      , "計測ＩＤ = " + measCommonInfo.getKeisokuId()};
                writeWarningLog("LZ00109", messageValue);

            } else {

                // 警報情報（計測）の取得
                MeasAlarmInfoBO measAlarmInfoBO =
                    // v3_2-35 修正開始
                                        //getMeasAlarmInfoBO(hzDnThrhldInfoBO,
                                        //                    measCommonInfo,
                                        //                    receivedMessage,
                                        //                    calcMeasVal,
                                        //                    setteiJyotaisbtCd,
                                        //                    hzDnHeHuFlg,
                                        //                    KeihoSistCd.PRESERVE_MIN_THRHLD,
                                        //                    SetteisbtCd.SETUP_VAL_MIN);
                    getMeasAlarmInfoBO(hzDnThrhldInfoBO,
                            measCommonInfo,
                            receivedMessage,
                            calcMeasVal,
                            setteiJyotaisbtCd,
                            hzDnHeHuFlg,
                            KeihoSistCd.PRESERVE_MIN_THRHLD,
                            SetteisbtCd.SETUP_VAL_MIN,
                            conn);
                // v3_2-35 修正終了
                alarmInfoList.add(measAlarmInfoBO);
            }

        } else if (!hzDnHeHuFlg.isNull()) {
            // ログ出力
            String[] messageValue = new String[]{"計測ＩＤ = " + measCommonInfo.getKeisokuId()};
            writeWarningLog("LA00004", messageValue);
        }
        // △△△△△ 保全下限逸脱情報を警報情報（計測）に設定 △△△△△
        // ▼▼▼▼▼ 監視下限逸脱情報を警報情報（計測）に設定 ▼▼▼▼▼
        HeHuFlg knDnHeHuFlg;

        if (maxMinValueStat.isMin1DvatOccur()) {
            knDnHeHuFlg = HeHuFlg.GEN;
        } else {
            knDnHeHuFlg = HeHuFlg.NULL;
        }
        if (measCommonInfo.getKnDnFlg() == DVAT_FLG_TAISHO) {

            ThrhldInfoSelectBO knDnThrhldInfoBO = measWorkInfoBO.getKnDnThrhldInfoBO();

            if (knDnThrhldInfoBO == null) {
                // ログ出力
                String[] messageValue = new String[]{
                        "監視下限しきい値情報（計測,警報種別,対応分類）"
                      , "計測ＩＤ = " + measCommonInfo.getKeisokuId()
                };
                writeNoDataLog(messageValue);

                // 警報種別ＣＤが不正の場合
            } else if (!checkKeihousbtCd(knDnThrhldInfoBO)) {
                // ログ出力
                String[] messageValue = new String[]{
                        "計測しきい値（監視下限）"
                      , "警報種別ＣＤ = " + knDnThrhldInfoBO.getKeihousbtCd()
                      , "計測"
                      , "計測ＩＤ = " + measCommonInfo.getKeisokuId()};
                writeWarningLog("LZ00109", messageValue);

            } else {

                // 警報情報（計測）の取得
                MeasAlarmInfoBO measAlarmInfoBO =
                    // v3_2-35 修正開始
                                        //getMeasAlarmInfoBO(knDnThrhldInfoBO,
                                        //                    measCommonInfo,
                                        //                    receivedMessage,
                                        //                    calcMeasVal,
                                        //                    setteiJyotaisbtCd,
                                        //                    knDnHeHuFlg,
                                        //                    KeihoSistCd.MONITOR_MIN_THRHLD,
                                        //                    SetteisbtCd.SETUP_VAL_MIN);
                    getMeasAlarmInfoBO(knDnThrhldInfoBO,
                            measCommonInfo,
                            receivedMessage,
                            calcMeasVal,
                            setteiJyotaisbtCd,
                            knDnHeHuFlg,
                            KeihoSistCd.MONITOR_MIN_THRHLD,
                            SetteisbtCd.SETUP_VAL_MIN,
                            conn);
                //v3_2-35 修正終了
                alarmInfoList.add(measAlarmInfoBO);
            }
        } else if (!knDnHeHuFlg.isNull()) {
            // ログ出力
            String[] messageValue = new String[]{"計測ＩＤ = " + measCommonInfo.getKeisokuId()};
            writeWarningLog("LA00002", messageValue);
        }
        // △△△△△ 監視下限逸脱情報を警報情報（計測）に設定 △△△△△
    }

    /**
     * <p>[概 要] 警報情報（計測）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/12/13 李 哲換 v3_2-35 対応。</p>
     * @param thrhldInfoBO 逸脱情報
     * @param measCommonInfo 計測共通情報
     * @param receivedMessage 計測しきい値逸脱初期電文
     * @param calcMeasVal 計測値計算クラス
     * @param setteiJyotaisbtCd 設定値状態識別ＣＤ
     * @param heHuFlg 発生・復旧フラグ
     * @param keihoSistCd 警報識別詳細ＣＤ
     * @param setteisbtCd 設定値識別ＣＤ
     * @param conn コネクション
     * @return 警報情報（計測）
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     */
    //private MeasAlarmInfoBO getMeasAlarmInfoBO (
    //        ThrhldInfoSelectBO thrhldInfoBO,
    //        MeasCommonInfoSelectBO measCommonInfo,
    //        MeasThrhldDvatInitInfoBO receivedMessage,
    //        CalcMeasVal calcMeasVal,
    //        SetteiJyotaisbtCd setteiJyotaisbtCd,
    //        HeHuFlg heHuFlg,
    //        KeihoSistCd keihoSistCd,
    //        SetteisbtCd setteisbtCd
    //        ) {
    private MeasAlarmInfoBO getMeasAlarmInfoBO (
            ThrhldInfoSelectBO thrhldInfoBO,
            MeasCommonInfoSelectBO measCommonInfo,
            MeasThrhldDvatInitInfoBO receivedMessage,
            CalcMeasVal calcMeasVal,
            SetteiJyotaisbtCd setteiJyotaisbtCd,
            HeHuFlg heHuFlg,
            KeihoSistCd keihoSistCd,
            SetteisbtCd setteisbtCd,
            DBConnection conn
            )throws BusinessComponentException {

        // 警報情報（計測）
        MeasAlarmInfoBO measAlarmInfoBO = new MeasAlarmInfoBO();

        // 計算結果
        // CWK2-0175 SI4 修正開始
//        measAlarmInfoBO.setKeisoku(calcMeasVal.getKeisoku());                               // 計測値
//        measAlarmInfoBO.setKeisokuErrCd(calcMeasVal.getKeisokuErrCd());                     // 計測値エラーコード
        if (calcMeasVal == null) {
            measAlarmInfoBO.setKeisoku(Keisoku.MEAS_IMPOSSIBLE_VAL);                        // 計測値
            measAlarmInfoBO.setKeisokuErrCd(KeisokuErrCd.MEAS_IMPOSSIBLE);                  // 計測値エラーコード
        } else {
            measAlarmInfoBO.setKeisoku(calcMeasVal.getKeisoku());                           // 計測値
            measAlarmInfoBO.setKeisokuErrCd(calcMeasVal.getKeisokuErrCd());                 // 計測値エラーコード
        }
        // CWK2-0175 SI4 修正開始

        // 受信電文
        measAlarmInfoBO.setProcResult(receivedMessage.getProcResult());                     // 処理結果
        measAlarmInfoBO.setErrCd(receivedMessage.getErrCode());                             // エラーコード別
        measAlarmInfoBO.setCenterDivId(receivedMessage.getCenterDivId());                   // センタ接続装置ＩＤ

        // 固定値
        measAlarmInfoBO.setMsgKind(MsgKind.MEAS_INIT_KIND);                                 // 電文種別
        measAlarmInfoBO.setKeihodtSbt(KeihodtSbt.INIT);                                     // 警報日時識別
        measAlarmInfoBO.setKeihoSibtCd(KeihoSibtCd.MEAS_THRHLD);                            // 警報識別ＣＤ
        measAlarmInfoBO.setTikitansiSbtCd(TikitansiSbtCd.GENERAL);                          // 地気端子種別ＣＤ

        // パラメータ
        measAlarmInfoBO.setKeihoSistCd(keihoSistCd);                                        // 警報識別詳細ＣＤ
        measAlarmInfoBO.setSetteisbtCd(setteisbtCd);                                        // 設定値識別ＣＤ
        measAlarmInfoBO.setSetteiJyotaisbtCd(setteiJyotaisbtCd);                            // 設定値状態識別ＣＤ
        measAlarmInfoBO.setHeHuFlg(heHuFlg);                                                // 発生復旧フラグ

        // 計測共通情報
        measAlarmInfoBO.setKeisokuId(new KeisokuId(measCommonInfo.getKeisokuId()));         // 計測ＩＤ
        measAlarmInfoBO.setXferId(new XferId(measCommonInfo.getXferId()));                  // 情報転送装置ＩＤ
        measAlarmInfoBO.setSotiId(new SotiId(measCommonInfo.getSotiId()));                  // 監視装置ＩＤ
        measAlarmInfoBO.setKeihouCd(new KeihouCd(measCommonInfo.getKeisokuCd()));           // 警報内容ＣＤ（計測内容ＣＤ）
        measAlarmInfoBO.setKeihouNm(new KeihouNm(measCommonInfo.getKeisokuNm()));           // 警報内容名称（計測内容名称）
        measAlarmInfoBO.setKsouchiRid(new KsouchiRid(measCommonInfo.getKsouchiRid()));      // 監視装置履歴ＩＤ
        measAlarmInfoBO.setSitenCd(new SitenCd(measCommonInfo.getSitenCd()));               // ブロック支店ＣＤ
        measAlarmInfoBO.setEigyoCd(new EigyoCd(measCommonInfo.getEigyoCd()));               // 県域支店ＣＤ
        measAlarmInfoBO.setScCd(new ScCd(measCommonInfo.getScCd()));                        // サービスセンタＣＤ
        measAlarmInfoBO.setBillId(new BillId(measCommonInfo.getBillId()));                  // ビルＩＤ
        measAlarmInfoBO.setFloorCd(new FloorCd(measCommonInfo.getFloorCd()));               // 設置フロアＣＤ
        measAlarmInfoBO.setSisnkaiSoCd(new SisnkaiCd(measCommonInfo.getSisnkaiSoCd()));     // 資産管理会社ＣＤ（監視装置）
        measAlarmInfoBO.setSisnjghbCd(new SisnjghbCd(measCommonInfo.getSisnjghbCd()));      // 資産管理事業本部ＣＤ（監視装置）
        measAlarmInfoBO.setSisnjgbuCd(new SisnjgbuCd(measCommonInfo.getSisnjgbuCd()));      // 資産管理事業部ＣＤ（監視装置）
        measAlarmInfoBO.setSisnjgshCd(new SisnjgshCd(measCommonInfo.getSisnjgshCd()));      // 資産管理事業所ＣＤ（監視装置）
        measAlarmInfoBO.setUnitSu(new UnitSu(measCommonInfo.getUnitSu()));                  // ユニット数
        measAlarmInfoBO.setSinsetuFlg(new SinsetuFlg(measCommonInfo.getSinsetuFlg()));      // 新設中フラグ
        measAlarmInfoBO.setBillRid(new BillRid(measCommonInfo.getBillRid()));               // ビル履歴ＩＤ
        measAlarmInfoBO.setBlrankCd(new BlrankCd(measCommonInfo.getBlrankCd()));            // ビルランクＣＤ
        measAlarmInfoBO.setSisnkaiBkRid(new SisnkaiRid(measCommonInfo.getSisnkaiBkRid()));  // 資産管理会社履歴ＩＤ（ビル）
        measAlarmInfoBO.setSitenRid(new SitenRid(measCommonInfo.getSitenRid()));            // ブロック支店履歴ＩＤ
        measAlarmInfoBO.setEigyoRid(new EigyoRid(measCommonInfo.getEigyoRid()));            // 県域支店履歴ＩＤ
        measAlarmInfoBO.setScRid(new ScRid(measCommonInfo.getScRid()));                     // サービスセンタ履歴ＩＤ
        measAlarmInfoBO.setFloorNm(new FloorNm(measCommonInfo.getFloorNm()));               // フロア名称
        measAlarmInfoBO.setSisnkaiSoRid(new SisnkaiRid(measCommonInfo.getSisnkaiSoRid()));  // 資産管理会社履歴ＩＤ（監視装置）
        measAlarmInfoBO.setSisnjgshRid(new SisnjgshRid(measCommonInfo.getSisnjgshRid()));   // 資産管理事業所履歴ＩＤ（監視装置）

        measAlarmInfoBO.setKeisokutansisbtCd(new KeisokutansisbtCd(measCommonInfo.getKeisokutansisbtCd())); // 計測端子種別ＣＤ
        measAlarmInfoBO.setKeisokutaniCd(new KeisokutaniCd(measCommonInfo.getKeisokutaniCd()));             // 計測単位ＣＤ
        measAlarmInfoBO.setKeisokutaniNm(new KeisokutaniNm(measCommonInfo.getKeisokutaniNm()));             // 計測単位名称
        // 極性
        if (measCommonInfo.getKyokusei().equals(KyokuseiConstants.PLUS)) {
            measAlarmInfoBO.setKyokusei(Kyokusei.PLUS);
        } else if (measCommonInfo.getKyokusei().equals(KyokuseiConstants.MINUS)) {
            measAlarmInfoBO.setKyokusei(Kyokusei.MINUS);
        }

        // 計測逸脱情報
        measAlarmInfoBO.setSikiValue(new SikiValue(thrhldInfoBO.getSikiValue()));                // しきい値設定値
        measAlarmInfoBO.setKeihouSbtCd(new KeihouSbtCd(thrhldInfoBO.getKeihousbtCd()));          // 警報種別ＣＤ
        // v3_2-35 削除行
        //measAlarmInfoBO.setTaioubunruiCd(new TaioubunruiCd(thrhldInfoBO.getTaioubunruiCd()));    // 対応分類ＣＤ
        measAlarmInfoBO.setTidenMskFlg(new TidenMskFlg(thrhldInfoBO.getTidenMskFlg()));          // 停電マスクフラグ
        measAlarmInfoBO.setKeihoMskFlg(new KeihoMskFlg(thrhldInfoBO.getKeihoMskFlg()));          // 警報マスクフラグ
        measAlarmInfoBO.setAutoDevFlg(new AutoDevFlg(thrhldInfoBO.getAutoDelivFlg()));           // 自動配信対象フラグ
        // v3_2-16 削除行
        //measAlarmInfoBO.setAutoTaioFlg(new AutoTaioFlg(thrhldInfoBO.getAutoTaioFlg()));          // 自動対応配信フラグ
        measAlarmInfoBO.setMacroFlg(new MacroFlg(thrhldInfoBO.getMacroFlg()));                   // マクロ警報対象フラグ
        measAlarmInfoBO.setKeihouSbtNm(new KeihouSbtNm(thrhldInfoBO.getKeihousbtNm()));          // 警報種別名称
        // v3_2-35 削除行
        //measAlarmInfoBO.setTaioubunruiNm(new TaioubunruiNm(thrhldInfoBO.getTaioubunruiNm()));    // 対応分類名称

        // v3_2-16 追加開始
        //９．２．６　自動対応管理フラグを設定する。（v3_2-16）

        if (heHuFlg.isRest() || (measAlarmInfoBO.getKeihouSbtCd().isUS()
                && !keihoSistCd.isPreserveMaxThrhld()
                && !keihoSistCd.isPreserveMinThrhld())) {
            // 自動対応管理フラグ０（自動発行対象外）を設定
            measAlarmInfoBO.setAutoTaioFlg(AutoTaioFlg.NON_CORRESPOND);
        } else {

            // 対応自動発行条件要否検索のパラメータ用BO
            SupportAutoIssueSelectInputBO supportAutoIssueSelectInputBO = new SupportAutoIssueSelectInputBO();

            //警報種別CD
            supportAutoIssueSelectInputBO.setKeihousbtCdw(thrhldInfoBO.getKeihousbtCd());
            //警報識別CD
            supportAutoIssueSelectInputBO.setKeihoSibtCdw(KeihoSibtCd.MEAS_THRHLD.getValue());
            //警報識別詳細CD
            supportAutoIssueSelectInputBO.setKeihoSistCdw(keihoSistCd.getValue());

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
         * ９．２．７　警報電文情報設定値、および上記「９．１」にて取得した計測情報のビル・資産管理会社ＣＤを条件に
         * 対応分類ＣＤ、対応分類名称を取得し、警報電文に設定する。（v3_2-35）
         */
        // 対応分類情報検索のパラメータ用BO
        SupportInfoSelectInputBO supportInfoSelectInputBO = new SupportInfoSelectInputBO();
        //監視装置ID
        supportInfoSelectInputBO.setSotiId(measCommonInfo.getSotiId());
        //資産管理会社CD(ビル)
        supportInfoSelectInputBO.setSisnkaiBillCd(measCommonInfo.getSisnkaiBillCd());
        //資産管理会社CD(装置)
        supportInfoSelectInputBO.setSisnkaiSotCdw(measCommonInfo.getSisnkaiSoCd());
        //ビルID
        supportInfoSelectInputBO.setBillIdw(measCommonInfo.getBillId());
        //警報種別CD
        supportInfoSelectInputBO.setKeihousbtCdw(thrhldInfoBO.getKeihousbtCd());
        //警報内容CD
        supportInfoSelectInputBO.setKeihouCdw(measCommonInfo.getKeisokuCd());
        //警報識別CD
        supportInfoSelectInputBO.setKeihoSibtCdw(KeihoSibtCd.MEAS_THRHLD.getValue());
        //警報識別詳細CD
        supportInfoSelectInputBO.setKeihoSistCdw(keihoSistCd.getValue());

        // 対応分類情報検索処理
        SupportInfoMonitorSelectDAO supportInfoMonitorSelectDAO = new SupportInfoMonitorSelectDAO(null);

        List dbSupportInfoMonitorSelectList;

        try {
            // 対応分類情報検索クラスの実行
            dbSupportInfoMonitorSelectList = (List)supportInfoMonitorSelectDAO.select(conn, supportInfoSelectInputBO);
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

        return measAlarmInfoBO;
    }

    /**
     * <p>[概 要] MURE通信異常復旧電文の送信依頼を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void requestMURECommTrblMsg(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // コンテキストから依頼対象電文を取り出します。
        MsgAlarmInfoBO msg
            = (MsgAlarmInfoBO)context.get(MUREConnectTrblBC.MURE_COMM_TRBL_MSG_KEY);

        // 電文がセットされていない場合は処理しません。
        if (msg != null) {

            MHH.debug("MURE通信異常復旧電文を送信依頼します。");

            // 電文送信依頼処理を実行します。
            context.put(SendMessageKeyConstants.SEND_MSG_KEY, msg);
            IBusinessComponent bc = new MsgSendReqBC(context);
            bc.action();
        }
    }

    /**
     * <p>[概 要] 警報電文の送信依頼を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param msg 警報電文
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void requestAlarmInfoMsg(MsgAlarmInfoBO msg, BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // コンテキストから依頼対象電文を取り出します。
        IEisListItem alarmInfoList = msg.getAlarmInfoList();

        // 警報情報が取得できなかった場合、処理を終了する。
        if (alarmInfoList == null || alarmInfoList.size() <= 0) {

            // ログを出力する。
            writeNoAlarmInfoLog();
        } else {

            MHH.debug("警報電文を送信依頼します。");

            // 電文送信依頼処理を実行します。
            context.put(SendMessageKeyConstants.SEND_MSG_KEY, msg);
            IBusinessComponent bc = new MsgSendReqBC(context);
            bc.action();
        }
    }

    /**
     * <p>[概 要] 警報種別ＣＤの妥当性をチェックします。</p>
     * <p>[詳 細] ＳＭＪ、ＭＪ、ＭＮ、ＳＴ、ＵＳの場合、true、そうでない場合、falseを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param thrhldInfoBO 逸脱情報
     * @return 警報種別ＣＤ
     */
    private boolean checkKeihousbtCd(ThrhldInfoSelectBO thrhldInfoBO) {

        int keihousbtCd = thrhldInfoBO.getKeihousbtCd();

        return keihousbtCd == KeihouSbtCdConstants.SMJ
            || keihousbtCd == KeihouSbtCdConstants.MJ
            || keihousbtCd == KeihouSbtCdConstants.MN
            || keihousbtCd == KeihouSbtCdConstants.ST
            || keihousbtCd == KeihouSbtCdConstants.US;

    }


}

/*
 * $Log: MeasThrhldInitBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

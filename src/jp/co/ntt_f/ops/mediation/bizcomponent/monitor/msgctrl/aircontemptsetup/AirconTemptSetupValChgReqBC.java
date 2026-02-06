package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.aircontemptsetup;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.message.eis.items.mure.BusinessId;
import jp.co.ntt_f.ops.base.message.eis.items.mure.ReId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.InsertClause;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.db.OrderByClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.constants.IraiStsCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.replyrecv.ReplyRecvConstants;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.replyrecv.ReplyRecvTimeoutNoticeBO;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.replyrecv.ReplyRecvTimerReqBC;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.util.MessageSendBO;
import jp.co.ntt_f.ops.message.eis.common.items.ChNo;
import jp.co.ntt_f.ops.message.eis.common.items.ErrCd;
import jp.co.ntt_f.ops.message.eis.common.items.OndoSet;
import jp.co.ntt_f.ops.message.eis.common.items.ProcResult;
import jp.co.ntt_f.ops.message.eis.common.items.REUANo;
import jp.co.ntt_f.ops.message.eis.mure.AirconTemptSetupValChgMsgBO;
import jp.co.ntt_f.ops.message.eis.mure.group.AirconTemptSetupValChgMsgGroup;
import jp.co.ntt_f.ops.message.eis.mure.group.AirconTemptSetupValChgMsgGroupList;
import jp.co.ntt_f.ops.message.eis.node.AirconTemptSetupValChgReplyMsgBO;
import jp.co.ntt_f.ops.message.eis.node.AirconTemptSetupValChgReqMsgBO;
import jp.co.ntt_f.ops.message.eis.node.group.AirconTemptSetupValChgReqMsgGroup;
import jp.co.ntt_f.ops.message.eis.node.items.SeigyoGid;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;


/**
 * <p>[概 要] 空調温度設定値変更依頼処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 空調温度設定値変更依頼処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/09/15 CWK2-0098FC2,CWK2-0121FC2 対応。</p>
 * <p>[履 歴] 2012/04/02 II-V1-5-3 変更</p>
 * <p>Copyright(c) 2005,2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則 初版
 * @author 2006/09/15 内海 淳 CWK2-0098FC2,CWK2-0121FC2 対応
 * @author 2012/04/02 京谷 和浩 II-V1-5-3 変更
 */
final class AirconTemptSetupValChgReqBC extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AirconTemptSetupValChgReqBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）：空調温度設定値変更依頼処理
     */
    private static final String FUNCTION_NAME = "空調温度設定値変更依頼処理";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
    .getMessageHandlingHelper(AirconTemptSetupValChgReqBC.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "AirconTemptSetupValChgReqBC";

    /**
     * ヒント句 (INSERT) です。
     */
    private static final String HINT_INS = DBUtil.createInsHintComment(PG_NAME);

    /**
     * ヒント句 (UPDATE) です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHintComment(PG_NAME);

    /**
     * ヒント句（検索）です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment(PG_NAME);

    /**
     * 温度設定値の初期値です。
     */
    private static final String ONDO_INIT = "   ";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AirconTemptSetupValChgReqBC() {

        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public AirconTemptSetupValChgReqBC(BusinessComponentContext componentContext) {

        super(componentContext);
    }


    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 開始ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
    throws BusinessComponentException, EscapeBusinessComponentException {

        AbstractNodeMessage req = (AbstractNodeMessage) context
        .get(IEisMessage.RECEIVED_MESSAGE_KEY);

        // 開始ログ
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(AirconTemptSetupConstants.INFO_START);
        infoLogHelper.setMessageValues(new Object[]{FUNCTION_NAME});
        infoLogHelper.writeLog();

    }


    /**
     * <p>[概 要] 空調温度設定値変更依頼処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 空調温度設定値変更依頼処理に失敗した場合
     * @throws EscapeBusinessComponentException 空調温度設定値変更依頼処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
    throws BusinessComponentException, EscapeBusinessComponentException {

        // 空調温度設定値変更要求電文
        AirconTemptSetupValChgReqMsgBO recvBO = (AirconTemptSetupValChgReqMsgBO) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);

        DBConnection conn = null;

        List retUnitInfo = null;
        List macsResult = null;

        try {

            // ＤＢコネクションの取得
            conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // ゾーン・ユニット情報取得用オブジェクトの生成
            ZoneUnitGetBO zoneBO = new ZoneUnitGetBO();

            // 要求管理から温度情報グループIDの取得
            zoneBO.setYoukyukId(recvBO.getYoukyukId().getValue());
            Iterator it = selectOndgId(conn, zoneBO);

            if (it.hasNext()) {
                // 温度情報グループIDが存在する場合

                // 温度グループIDを基にゾーン・ユニット情報を取得
                HashMap map = (HashMap)it.next();
                zoneBO.setOndgId(((BigDecimal)map.get("A_ONDG_ID")).longValue());
                zoneBO.setZoneNo(recvBO.getZoneNo().getValue());
                ZoneUnitGetDAO zoneDAO = new ZoneUnitGetDAO(recvBO.getUserId());
                retUnitInfo = (List) zoneDAO.select(conn, zoneBO);

                // II-V1-5-3 追加開始
                // 検索結果が該当データなしの場合
                if (retUnitInfo.size() == 0) {
                    InformationLogHelper infoLogHelper = new InformationLogHelper();
                    infoLogHelper.setExecutorName(FUNCTION_NAME);
                    infoLogHelper.setUserId(recvBO.getUserId());
                    infoLogHelper.setMessageId("LA03001");
                    infoLogHelper.setMessageValues(
                                            new Object[] {
                                                    String.valueOf(zoneBO.getYoukyukId()),
                                                    String.valueOf(zoneBO.getOndgId()),
                                                    zoneBO.getZoneNo()});
                    infoLogHelper.writeLog();
                    // EscapeBusinessComponentExceptionにより、処理を終了する
                    throw new EscapeBusinessComponentException();
                }
                // II-V1-5-3 追加終了

                // 空調温度設定値変更依頼電文作成
                AirconTemptSetupValChgMsgBO sendMureBO = new AirconTemptSetupValChgMsgBO();

                // 空調温度設定値変更依頼電文の編集
                editSendMsg(conn, recvBO, retUnitInfo, sendMureBO);

                // MURE/IMREへ電文送信
                sendToMureIndirectly(recvBO.getCenterDivId().getValue(), sendMureBO);

                // 制御依頼情報を取得
                macsResult = selectMACSAirconRemoteCtrlResult(conn, recvBO, null);
                MACSAirconRemoteCtrlResultGetBO resultBO = (MACSAirconRemoteCtrlResultGetBO)macsResult.get(0);

                // 送信正常
                // 応答受信タイムアウト通知電文作成
                ReplyRecvTimeoutNoticeBO timeoutBO = new ReplyRecvTimeoutNoticeBO();
                timeoutBO.setUserId(recvBO.getUserId());
                timeoutBO.setOpcSbtCd(recvBO.getOpcSbtCd().getValue());
                timeoutBO.setOprtCd(ReplyRecvConstants.OPRT_CD_AIRCON_TEMPT_CHG);
                timeoutBO.setCenterDivId(recvBO.getCenterDivId().getValue());
                timeoutBO.setXferuaNo(recvBO.getXferuaNo().getValue());
                timeoutBO.setSerialChNo(recvBO.getSerialChNo().getValue());
                timeoutBO.setSeigyoGid(resultBO.getSeigyoGid());
                timeoutBO.setSeigyoMdt(resultBO.getSeigyoMdt());
                timeoutBO.setTimerReqTime(new Timestamp(System.currentTimeMillis()));
                timeoutBO.setTimeoutBC(new AirconTemptSetupReplyRetryTimeoutBC());
                context.put(ReplyRecvTimeoutNoticeBO.PARAM_KEY, timeoutBO);

                // 応答受信タイマ依頼処理
                IBusinessComponent bc = new ReplyRecvTimerReqBC(context);
                bc.action();

            } else {
                // 温度情報グループIDが存在しない場合(途中で終了処理が行われた場合を想定)

                // 制御依頼情報の取得
                macsResult = selectMACSAirconRemoteCtrlResult(conn, recvBO, null);
                MACSAirconRemoteCtrlResultGetBO resultBO = (MACSAirconRemoteCtrlResultGetBO)macsResult.get(0);
                long seigyoGid = resultBO.getSeigyoGid();

                // 取得情報を制御依頼情報から削除（完了）する
                AirconTemptSetupUtil.updateCtrlReqInfoComp(conn, seigyoGid, null, null);

                // 応答電文を編集する
                AirconTemptSetupValChgReplyMsgBO msgBO = new AirconTemptSetupValChgReplyMsgBO();

                msgBO.setProcResult(ProcResult.NORMAL);
                msgBO.setErrCd(ErrCd.NORMAL);
                msgBO.setSeigyoGid(new SeigyoGid(seigyoGid));
                msgBO.setOpcSbtCd(recvBO.getOpcSbtCd());

                // 送信元機能 ID、送信元機能名には定数化した電文項目オブジェクトを設定します。
                msgBO.setSenderFunctionId(new SenderFunctionId(AirconTemptSetupConstants.FUNCTION_ID));
                msgBO.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));

                if (MHH.isDebug()) {
                    MHH.debug("空調温度設定値変更応答電文：" + msgBO.toString());
                }

                // 業務サーバ返信処理用電文の編集
                MessageSendBO sendBO = new MessageSendBO();
                sendBO.setUserId(recvBO.getUserId());
                sendBO.setMessage(msgBO);

                // 業務サーバ返信処理用電文をコンテキストに設定する。
                context.put(MessageSendBO.PARAM_KEY, sendBO);
            }

        } catch (ComwareEisConnectionException connEx) {
            //CWK2-0098FC2 修正開始
            //writeFatalErrorLog(recvBO.getUserId(),
            //                AirconTemptSetupConstants.ERR_COMMUNICATION,
            //                new String[] {"通信サーバ～ＭＵＲＥ"},
            //                connEx);
            writeWarningLog(recvBO.getUserId(),
                            AirconTemptSetupConstants.ERR_COMMUNICATION,
                            new String[] {"通信サーバ～ＭＵＲＥ"},
                            connEx);
            //CWK2-0098FC2 修正終了

            try {

                long macsSeigyokId = NullValueConstants.LONG_NULL;
                long seigyoGid = NullValueConstants.LONG_NULL;
                String seigyoMdt = null;
                String zoneNo = null;
                MACSAirconRemoteCtrlResultGetBO resultBO = null;

                // 以下、繰り返し数分処理を行う
                for (int i = 0; i < recvBO.getGroupList().size(); i++) {

                    AirconTemptSetupValChgReqMsgGroup unitInfoData =
                        (AirconTemptSetupValChgReqMsgGroup)recvBO.getGroupList().get(i);

                    // 制御依頼情報の取得
                    macsResult = selectMACSAirconRemoteCtrlResult(conn, recvBO,
                            unitInfoData.getUnitNo().getValue());

                    resultBO = (MACSAirconRemoteCtrlResultGetBO)macsResult.get(0);
                    macsSeigyokId = resultBO.getMacsSeigyokId();
                    zoneNo = recvBO.getZoneNo().getValue();

                    // MACS空調遠隔制御結果が取得できた場合
                    if (macsSeigyokId != NullValueConstants.LONG_NULL) {

                        // MACS空調遠隔制御結果の更新をする。
                        updateMacsRemcontl(conn, resultBO);

                    // MACS空調遠隔制御結果が取得できない場合
                    } else {

                        // MACS空調遠隔制御結果の登録をする。
                        insertMacsRemcontl(conn, resultBO);
                    }

                    seigyoGid = resultBO.getSeigyoGid();
                    seigyoMdt = resultBO.getSeigyoMdt();

                    // 取得情報を制御依頼情報から削除（完了）する
                    AirconTemptSetupUtil.updateCtrlReqInfoComp(conn, seigyoGid, seigyoMdt, zoneNo);

                }

                // 応答電文を編集する
                AirconTemptSetupValChgReplyMsgBO msgBO = new AirconTemptSetupValChgReplyMsgBO();

                msgBO.setProcResult(ProcResult.NORMAL);
                msgBO.setErrCd(ErrCd.NORMAL);
                msgBO.setSeigyoGid(new SeigyoGid(seigyoGid));
                msgBO.setOpcSbtCd(recvBO.getOpcSbtCd());

                // 送信元機能 ID、送信元機能名には定数化した電文項目オブジェクトを設定します。
                msgBO.setSenderFunctionId(new SenderFunctionId(AirconTemptSetupConstants.FUNCTION_ID));
                msgBO.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));

                if (MHH.isDebug()) {
                    MHH.debug("空調温度設定値変更応答電文：" + msgBO.toString());
                }

                // 業務サーバ返信処理用電文の編集
                MessageSendBO sendBO = new MessageSendBO();
                sendBO.setUserId(recvBO.getUserId());
                sendBO.setMessage(msgBO);

                // 業務サーバ返信処理用電文をコンテキストに設定する。
                context.put(MessageSendBO.PARAM_KEY, sendBO);

            } catch (SQLException e) {

                // データベース異常
                throw new BusinessComponentException(e.getMessage(), e);
            }

            // Exception は throw しない。
        } catch (SQLException e) {

            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }


    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 終了ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
    throws BusinessComponentException, EscapeBusinessComponentException {

        AbstractNodeMessage req = (AbstractNodeMessage) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);

        // 終了ログ
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(AirconTemptSetupConstants.INFO_END);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }


    /**
     * <p>[概 要] 空調温度設定値変更依頼電文の編集を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO 空調温度設定値取得要求電文
     * @param retUnitInfo ゾーン・ユニット情報
     * @param sendBO 空調温度設定値取得依頼電文
     * @throws SQLException 汎用コードマスタの取得に失敗した場合
     * @throws EscapeBusinessComponentException 汎用コードマスタの取得に失敗した場合
     */
    private void editSendMsg(
            DBConnection conn,
            AirconTemptSetupValChgReqMsgBO recvBO,
            List retUnitInfo,
            AirconTemptSetupValChgMsgBO sendBO)
    throws SQLException, EscapeBusinessComponentException {

        BusinessId businessId = null;
        ReId reId = null;

        // 汎用コードマスタより装置区分の判定情報を取得する
        String codeProp1 = MultipurpCodeManager.getMultipurpCode(conn,
                                MultipurpCodeManager.MACS_EQUIPMENT_JUDGE_KBN,
                                String.valueOf(recvBO.getSotiKbnCd().getValue()),
                                MultipurpCodeManager.CODE_PROP1);

        // コード属性１が「ＭＡＣＳⅢ」の場合
        if (AirconTemptSetupConstants.MACS3.equals(codeProp1)) {

            businessId = new BusinessId(AirconTemptSetupConstants.CHGREQ_BUSINESS_ID_MACS3);
            reId = new ReId(AirconTemptSetupConstants.CHGREQ_RE_ID_MACS3);

        // コード属性１が「ＭＡＣＳⅣ」の場合
        } else if (AirconTemptSetupConstants.MACS4.equals(codeProp1)) {

            businessId = new BusinessId(AirconTemptSetupConstants.CHGREQ_BUSINESS_ID_MACS4);
            reId = new ReId(AirconTemptSetupConstants.CHGREQ_RE_ID_MACS4);

        // 上記以外
        } else {

            // エラーログ出力
            String table = "E_MULTIPURP_CODE";
            StringBuffer key = new StringBuffer();
            key.append("A_MULTCODE_ID = ");
            key.append(MultipurpCodeManager.MACS_EQUIPMENT_JUDGE_KBN);
            key.append(", A_CODE_PROP =");
            key.append(recvBO.getSotiKbnCd().getValue());
            AirconTemptSetupLogUtil.writeErrorLogMsg(FUNCTION_NAME, recvBO.getUserId(),
                        AirconTemptSetupConstants.ERR_NOTFOUND, new Object[] {table, key.toString()});
            throw new EscapeBusinessComponentException();
        }

        sendBO.setBusinessId(businessId);
        sendBO.setReId(reId);

        // RE・UA 番号
        sendBO.setReUaNo(new REUANo(recvBO.getXferuaNo().getValue()));
        // チャネル番号
        sendBO.setChNo(new ChNo((recvBO.getSerialChNo().getValue())));
        // 処理番号
        sendBO.setShoriNo(recvBO.getShoriNo());
        // ゾーン番号
        sendBO.setZoneNo(recvBO.getZoneNo());
        // 受付結果
        sendBO.setUketuke(recvBO.getUketuke());

        // 繰り返し部のリスト作成(初期化)
        AirconTemptSetupValChgMsgGroup sendGroup = null;
        AirconTemptSetupValChgMsgGroupList sendList = new AirconTemptSetupValChgMsgGroupList();
        int maxUnitNo = Integer.parseInt(
                ((ZoneUnitGetBO)retUnitInfo.get(retUnitInfo.size() - 1)).getUnitNo());
        if (sendBO.getGroupList() != null) {
            sendList = sendBO.getGroupList();
        }
        for (int i = 0; i < maxUnitNo; i++) {
            sendGroup = new AirconTemptSetupValChgMsgGroup();
            OndoSet ondoSet = new OndoSet(ONDO_INIT);
            sendGroup.setOndoSet(ondoSet);
            sendList.add(sendGroup);
        }

        // 繰り返し部のリスト編集
        for (int i = 0; i < recvBO.getGroupList().size(); i++) {
            AirconTemptSetupValChgReqMsgGroup reqMsgGrp =
                (AirconTemptSetupValChgReqMsgGroup)recvBO.getGroupList().get(i);
            sendGroup = new AirconTemptSetupValChgMsgGroup();
            sendGroup.setOndoSet(reqMsgGrp.getOndoSet());
            int unitNo = Integer.parseInt(reqMsgGrp.getUnitNo().getValue());
            sendList.set(unitNo - 1, sendGroup);
        }
        sendBO.setGroupList(sendList);
    }


    /**
     * <p>[概 要] MACS空調遠隔制御結果の取得を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO 空調温度設定値変更要求電文
     * @param unitNo ユニット番号
     * @return MACS空調遠隔制御結果
     * @throws EscapeBusinessComponentException MACS空調遠隔制御結果の取得に失敗した場合
     * @throws SQLException MACS空調遠隔制御結果の取得に失敗した場合
     */
    private List selectMACSAirconRemoteCtrlResult(
            DBConnection conn,
            AirconTemptSetupValChgReqMsgBO recvBO,
            String unitNo)
    throws EscapeBusinessComponentException,
           SQLException {

        // 制御依頼情報を取得する
        MACSAirconRemoteCtrlResultGetBO resultBO = new MACSAirconRemoteCtrlResultGetBO();

        // センタ接続装置ID
        String centerDivId = recvBO.getCenterDivId().getValue();

        // RE・UA 番号
        int reUaNo = recvBO.getXferuaNo().getValue();

        // シリアルチャネル番号
        int serialChNo = recvBO.getSerialChNo().getValue();

        // ゾーン番号
        String zoneNo = recvBO.getZoneNo().getValue();

        resultBO.setCenterDivId(centerDivId);
        resultBO.setReUaNo(reUaNo);
        resultBO.setSerialChNo(serialChNo);
        resultBO.setZoneNo(zoneNo);
        if (unitNo != null) {
            resultBO.setUnitNo(StringUtil.leftPadding(unitNo, "0", 2));
        }

        MACSAirconRemoteCtrlResultGetDAO resultDAO =
                    new MACSAirconRemoteCtrlResultGetDAO(recvBO.getUserId());

        List resultList = (List) resultDAO.select(conn, resultBO);

        if (resultList.isEmpty()) {
            // エラーログ出力
            String table = "E_SEIGYO_REQ, E_MACS_REMCONTL_S, E_MACS_REMCONTL_K";
            StringBuffer key = new StringBuffer();
            key.append("A_RE_UA_NO = ");
            key.append(reUaNo);
            key.append(", A_SERIAL_CH_NO =");
            key.append(serialChNo);
            key.append(", A_ZONE_NO =");
            key.append(zoneNo);
            if (unitNo != null) {
                key.append(", A_UNIT_NO =");
                key.append(unitNo);
            }
            key.append(", A_IRAI_STS_CD =");
            key.append(IraiStsCdConstants.REQUEST);
            //CWK2-0121FC2 修正開始
            //AirconTemptSetupLogUtil.writeErrorLogMsg(FUNCTION_NAME, recvBO.getUserId(),
            //        AirconTemptSetupConstants.ERR_NOTFOUND, new Object[] {table, key.toString()});
            AirconTemptSetupLogUtil.writeWarningLogMsg(FUNCTION_NAME, recvBO.getUserId(),
                    AirconTemptSetupConstants.ERR_NOTFOUND, new Object[] {table, key.toString()});
            //CWK2-0121FC2 修正終了
            throw new EscapeBusinessComponentException();
        }
        return resultList;
    }


    /**
     * <p>[概 要] MACS空調遠隔制御結果の更新を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param targetBO MACS空調遠隔制御情報
     * @return 更新件数
     * @throws SQLException MACS空調遠隔制御結果の更新に失敗した場合
     */
    private int updateMacsRemcontl(
            DBConnection conn,
            MACSAirconRemoteCtrlResultGetBO targetBO)
    throws SQLException {

        // MACS空調遠隔制御結果を更新する
        UpdateClause update = new UpdateClause();
        WhereClause where = new WhereClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_UPD);

        update.timestampColumn("A_TIME").setSysdate();
        update.stringColumn("A_ERROR_CD").setValue(ErrorCdConstants.MURE_COMM_ERROR);
        update.stringColumn("A_ONDO_SET").setValue(targetBO.getOndoSet());
        update.stringColumn("A_STE_HUKA_CD").setNull();
        update.stringColumn("A_SEIGYOFUKAINFO_CD").setNull();
        update.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        update.stringColumn("A_REC_UPDATE_ID").setValue(AirconTemptSetupConstants.FUNCTION_ID);

        where.longColumn("A_MACS_SEIGYOK_ID").equal(targetBO.getMacsSeigyokId());

        return SimpleSQLExecuter.update(conn, "E_MACS_REMCONTL_K", update, where, hint, true);
    }


    /**
     * <p>[概 要] MACS空調遠隔制御結果の登録を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param targetBO MACS空調遠隔制御情報
     * @return 登録件数
     * @throws SQLException MACS空調遠隔制御結果の登録に失敗した場合
     */
    private int insertMacsRemcontl(
            DBConnection conn,
            MACSAirconRemoteCtrlResultGetBO targetBO)
    throws SQLException {

        // MACS空調遠隔制御結果を登録する
        InsertClause insert = new InsertClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_INS);

        // MACS空調遠隔制御結果ID
        long macsSeigyokId = OracleSequenceGenerator.nextLongValue(conn, "A_MACS_SEIGYOK_ID_SEQ");

        insert.longColumn("A_MACS_SEIGYOK_ID").setValue(macsSeigyokId);
        insert.longColumn("A_MACS_SEIGYOS_ID").setValue(targetBO.getMacsSeigyosId());
        insert.timestampColumn("A_TIME").setSysdate();
        insert.stringColumn("A_ERROR_CD").setValue(ErrorCdConstants.MURE_COMM_ERROR);
        insert.stringColumn("A_ONDO_SET").setValue(targetBO.getOndoSet());
        insert.stringColumn("A_STE_HUKA_CD").setNull();
        insert.stringColumn("A_SEIGYOFUKAINFO_CD").setNull();
        insert.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        insert.stringColumn("A_REC_UPDATE_ID").setValue(AirconTemptSetupConstants.FUNCTION_ID);

        return SimpleSQLExecuter.insert(conn, "E_MACS_REMCONTL_K", insert, hint);
    }


    /**
     * <p>[概 要] 温度情報グループIDの取得を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param zoneBo ZoneUnitGetBOオブジェクト
     * @return Iteratorオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private Iterator selectOndgId(DBConnection conn, ZoneUnitGetBO zoneBo) throws SQLException {

        SelectClause select = new SelectClause();
        WhereClause where = new WhereClause();
        OrderByClause order = new OrderByClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_SEL);

        select.column("A_ONDG_ID");
        where.longColumn("A_YOUKYUK_ID").equal(zoneBo.getYoukyukId());
        where.intColumn("A_YOUKYU_SBT").equal(YoukyuSbtConstants.REMOTE_CONTROL);
        where.longColumn("A_ONDG_ID").isNotNull();

        Collection requestRet = SimpleSQLExecuter.select(conn, "E_REQUEST", select, where, order, hint);
        return requestRet.iterator();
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
 * $Log: AirconTemptSetupValChgReqBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

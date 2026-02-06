package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.fixtimemeasinfo;

import java.sql.SQLException;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.JyotaiSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.StatusFlgConstants;
import jp.co.ntt_f.ops.common.constants.YokyuPosFlgConstants;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.util.AbstractSendToMesurement;
import jp.co.ntt_f.ops.message.eis.node.FixtimeMeasExtrStartAgainReqBO;
import jp.co.ntt_f.ops.message.eis.node.MureCommTrblNoticeBO;
import jp.co.ntt_f.ops.message.eis.node.SnmpCommTrblNoticeBO;
import jp.co.ntt_f.ops.message.eis.node.items.ScheExe;
import jp.co.ntt_f.ops.message.eis.node.items.ScheStrtMdt;
import jp.co.ntt_f.ops.message.eis.node.items.TeijiScheId;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;

/**
 * <p>[概 要] 定時計測情報MURE通信異常回復処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 定時計測情報MURE通信異常回復処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/01/11 CWK2-0415 PT 対応。
 *            2006/04/26 CWK2-0247 PT 対応。
 *            2006/09/13 CWK2-0101 FC2 対応。
 *            2006/09/29 CWK2-0036 PT3 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 * @author 2006/04/26 藤本 薫 CWK2-0247 PT バグ修正
 * @author 2006/09/13 山口 優 CWK2-0101 FC2 ログ改善
 * @author 2006/09/29 野崎 啓史 CWK2-0036 PT3 故障対応
 */
public final class FixtimeMeasInfoCommTrblRecovBC extends AbstractSendToMesurement {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FixtimeMeasInfoCommTrblRecovBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "定時計測情報MURE通信異常回復処理";

    /**
     * 各処理の開始時に出力するログのメッセージIDです。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 各処理の終了時に出力するログのメッセージIDです。
     */
    private static final String INFO_END = "LZ00107";

    /**
     * 通信異常（接続異常）のメッセージＩＤです。
     */
    private static final String ERR_COMMUNICATION = "LZ00102";

    // CWK2-0247PT 追加開始
    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
          = MessageHandlerUtil.getMessageHandlingHelper(FixtimeMeasInfoCommTrblRecovBC.class);
    // CWK2-0247PT 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public FixtimeMeasInfoCommTrblRecovBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public FixtimeMeasInfoCommTrblRecovBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 開始ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context) throws BusinessComponentException,
                    EscapeBusinessComponentException {

        AbstractNodeMessage req = (AbstractNodeMessage) context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(INFO_START);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();

    }

    /**
     * <p>[概 要] 定時計測情報MURE通信異常回復処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 定時計測情報MURE通信異常回復処理に失敗した場合
     * @throws EscapeBusinessComponentException 定時計測情報MURE通信異常回復処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context) throws BusinessComponentException,
                    EscapeBusinessComponentException {

        IEisMessage eisMessage = (IEisMessage) context.get(IEisMessage.RECEIVED_MESSAGE_KEY);
        String messageId = eisMessage.getMessageId();

        try {
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            if (messageId.equals(MureCommTrblNoticeBO.MESSAGE_ID.getValue())) {

                // MURE装置を処理
                executeMure(conn, context);

            } else if (messageId.equals(SnmpCommTrblNoticeBO.MESSAGE_ID.getValue())) {

                // SNMP装置を処理
                executeSnmp(conn, context);

            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (ComwareEisConnectionException e) {
            // CWK2-0101FC2 修正行
//            writeFatalErrorLog(eisMessage.getUserId(), ERR_COMMUNICATION, new String[] {"通信サーバ～計測情報収集サーバ"}, e);
            writeErrorLog(eisMessage.getUserId(), ERR_COMMUNICATION, new String[] {"通信サーバ～計測情報収集サーバ"}, e);
            throw new EscapeBusinessComponentException();
        }
    }

    /**
     * <p>[概 要] MURE装置に対する処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param context 共有オブジェクト格納オブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @throws ComwareEisConnectionException サーバ・EIS間通信でエラーが発生した場合
     */
    private void executeMure(DBConnection conn, BusinessComponentContext context) throws SQLException,
                    ComwareEisConnectionException {

        // MURE通信異常通知電文取得
        MureCommTrblNoticeBO recvBo = (MureCommTrblNoticeBO) context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        String recUpdateId = recvBo.getPersonalUserId().getValue();
        if (recUpdateId == null) {
            recUpdateId = FixtimeMeasInfoConstants.FUNCTION_ID;
        }

        // 定時計測スケジュールID取得
        FixtimeMeasScdulIdGetBO scidBo = new FixtimeMeasScdulIdGetBO();
        FixtimeMeasScdulIdGetDAO scidDao = new FixtimeMeasScdulIdGetDAO(recvBo.getUserId());
        scidBo.setCenterDivId(recvBo.getCenterDivId().getValue());
        scidBo.setGenyouFlg(GenyouFlgConstants.FLAG_ON);
        scidBo.setYokyuPosFlg(YokyuPosFlgConstants.ADD);
        Collection ret = scidDao.select(conn, scidBo);
        if (ret.size() > 0) {
            Iterator it = ret.iterator();
            while (it.hasNext()) {
                FixtimeMeasScdulIdGetBO row = (FixtimeMeasScdulIdGetBO) it.next();
                // CWK2-0247PT 追加開始
                // 定時計測要求管理取得
                int jyotaisbtFlg = NullValueConstants.INT_NULL;
                FixtimeMeasReqManageGetBO paramBO = new FixtimeMeasReqManageGetBO();
                paramBO.setTeijiScheId(row.getTeijiScheId());
                paramBO.setCenterDivId(recvBo.getCenterDivId().getValue());
                List list = (List)new FixtimeMeasReqManageGetDAO(recvBo.getUserId()).select(conn, paramBO);
                if (!list.isEmpty()) {
                    jyotaisbtFlg = ((FixtimeMeasReqManageGetBO)list.get(0)).getJyotaisbtFlg();
                }
                if (MHH.isDebug()) {
                    MHH.debug("状態種別フラグ：" + jyotaisbtFlg);
                }
                if (jyotaisbtFlg == JyotaiSbtFlgConstants.FIN || jyotaisbtFlg == NullValueConstants.INT_NULL) {
                    // 状態種別フラグが「完了」、または取得できなかった場合
                // CWK2-0247PT 追加終了

                    // CWK2-0036PT3 追加開始
                    if (jyotaisbtFlg == NullValueConstants.INT_NULL) {
                        // 定時計測要求管理IDをシーケンスから取得
                        long teijiReqId = OracleSequenceGenerator.nextLongValue(conn, "A_TEIJI_REQ_ID_SEQ");

                        // 定時計測要求ID をシーケンスから取得
                        long teijiYoukyuId = OracleSequenceGenerator.nextLongValue(conn, "A_TEIJI_YOUKYU_ID_SEQ");

                        // 定時計測要求管理登録
                        FixtimeMeasReqContRegiBO ftmBo = new FixtimeMeasReqContRegiBO();
                        FixtimeMeasReqContRegiDAO ftmDao = new FixtimeMeasReqContRegiDAO(recvBo.getUserId());
                        ftmBo.setTeijiReqId(teijiReqId);
                        ftmBo.setTeijiScheId(row.getTeijiScheId());
                        ftmBo.setTeijiYoukyuId(teijiYoukyuId);
                        ftmBo.setJyotaisbtFlg(JyotaiSbtFlgConstants.FIN);
                        ftmBo.setCenterDivId(recvBo.getCenterDivId().getValue());
                        ftmBo.setRecUpdateId(recUpdateId);
                        ftmDao.insert(conn, ftmBo);
                    }
                    // CWK2-0036PT3 追加終了

                    // 定時計測採取開始再要求電文
                    FixtimeMeasExtrStartAgainReqBO sendBo = new FixtimeMeasExtrStartAgainReqBO();
                    sendBo.setTeijiScheId(new TeijiScheId(row.getTeijiScheId()));
                    sendBo.setScheStrtMdt(new ScheStrtMdt(row.getScheStrtMdt().getTime()));
                    sendBo.setScheExe(new ScheExe(row.getScheExe()));
                    sendBo.setOpcSbtCd(recvBo.getOpcSbtCd());
                    sendBo.setSenderFunctionId(new SenderFunctionId(FixtimeMeasInfoConstants.FUNCTION_ID));
                    sendBo.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));

                    // 定時計測採取機能へ送信
                    sendToMeasurementServerIndirectly(recvBo.getCenterDivId().getValue(), sendBo);
                // CWK2-0247PT 追加行
                }
            }
        } else {
            // 定時計測スケジュール更新
            FixtimeMeasScdulRecovMureUpdBO srUpdBo = new FixtimeMeasScdulRecovMureUpdBO();
            FixtimeMeasScdulRecovMureUpdDAO srUpdDao = new FixtimeMeasScdulRecovMureUpdDAO(recvBo.getUserId());
            srUpdBo.setCenterDivId(recvBo.getCenterDivId().getValue());
            srUpdBo.setGenyouFlg(GenyouFlgConstants.FLAG_ON);
            srUpdBo.setYokyuPosFlg(YokyuPosFlgConstants.ADD);
            srUpdBo.setStatus(StatusFlgConstants.FIN);
            srUpdBo.setRecUpdateId(recUpdateId);
            // ※ロック不要
            srUpdDao.update(conn, srUpdBo);
        }
    }

    /**
     * <p>[概 要] SNMP装置に対する処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param context 共有オブジェクト格納オブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void executeSnmp(DBConnection conn, BusinessComponentContext context) throws SQLException {

        // SNMP通信異常通知電文取得
        SnmpCommTrblNoticeBO recvBo = (SnmpCommTrblNoticeBO) context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        String recUpdateId = recvBo.getPersonalUserId().getValue();
        if (recUpdateId == null) {
            recUpdateId = FixtimeMeasInfoConstants.FUNCTION_ID;
        }
        // 定時計測スケジュール更新
        FixtimeMeasScdulRecovSnmpUpdBO srUpdBo = new FixtimeMeasScdulRecovSnmpUpdBO();
        FixtimeMeasScdulRecovSnmpUpdDAO srUpdDao = new FixtimeMeasScdulRecovSnmpUpdDAO(recvBo.getUserId());
        srUpdBo.setSotiId(recvBo.getSotiId().getValue());
        srUpdBo.setYokyuPosFlg(YokyuPosFlgConstants.ADD);
        srUpdBo.setStatus(StatusFlgConstants.FIN);
        srUpdBo.setRecUpdateId(recUpdateId);
        srUpdDao.update(conn, srUpdBo, true);

    }

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 終了ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context) throws BusinessComponentException,
                    EscapeBusinessComponentException {

        AbstractNodeMessage req = (AbstractNodeMessage) context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(INFO_END);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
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
 * $Log: FixtimeMeasInfoCommTrblRecovBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

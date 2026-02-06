package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.fixtimemeasinfo;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.JyotaiSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeisokuErrCdConstants;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.replyrecv.ReplyRecvConstants;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.replyrecv.ReplyRecvTimeoutNoticeBO;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.replyrecv.ReplyRecvTimerReqBC;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.util.AbstractSendToMesurement;
import jp.co.ntt_f.ops.message.eis.common.items.MeasInterval;
import jp.co.ntt_f.ops.message.eis.common.items.REUANo;
import jp.co.ntt_f.ops.message.eis.common.items.YoukyuId;
import jp.co.ntt_f.ops.message.eis.mure.FixtimeMeasStartReqBO;
import jp.co.ntt_f.ops.message.eis.mure.group.REUANoList;
import jp.co.ntt_f.ops.message.eis.node.FixtimeMeasExtrChgReqBO;
import jp.co.ntt_f.ops.message.eis.node.FixtimeMeasExtrStartReqBO;
import jp.co.ntt_f.ops.message.eis.node.group.FixtimeMeasExtrChgReqGroup;
import jp.co.ntt_f.ops.message.eis.node.group.FixtimeMeasExtrChgReqGroupList;
import jp.co.ntt_f.ops.message.eis.node.group.FixtimeMeasExtrStartReqGroup;
import jp.co.ntt_f.ops.message.eis.node.group.FixtimeMeasExtrStartReqGroupList;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;

/**
 * <p>[概 要] 定時計測情報開始要求受付処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 定時計測情報開始要求受付処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/03/08 CWK2-0305 PT 対応。
 *            2006/04/26 CWK2-0247 PT 対応。
 *            2006/06/07 CWK2-0295 SI4 対応。
 *            2006/09/13 CWK2-0101 FC2 対応。
 *            2006/09/29 CWK2-0036 PT3 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 廣瀬 直之
 * @author 2006/03/08 藤本 薫 CWK2-0305 PT バグ修正
 * @author 2006/04/26 藤本 薫 CWK2-0247 PT バグ修正
 * @author 2006/06/07 野崎 啓史 CWK2-0295 SI4 バグ修正
 * @author 2006/09/13 山口 優 CWK2-0101 FC2 ログ改善
 * @author 2006/09/29 野崎 啓史 CWK2-0036 PT3 故障対応
 */
public final class FixtimeMeasInfoReqAcceptBC extends AbstractSendToMesurement {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FixtimeMeasInfoReqAcceptBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "定時計測情報開始要求受付処理";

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

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "FixtimeMeasInfoReqAcceptBC";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment(PG_NAME);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public FixtimeMeasInfoReqAcceptBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public FixtimeMeasInfoReqAcceptBC(BusinessComponentContext context) {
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
     * <p>[概 要] 定時計測情報開始要求受付処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 定時計測情報開始要求受付処理に失敗した場合
     * @throws EscapeBusinessComponentException 定時計測情報開始要求受付処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context) throws BusinessComponentException,
                    EscapeBusinessComponentException {

        AbstractNodeMessage nodeBo = (AbstractNodeMessage) context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        if (nodeBo instanceof FixtimeMeasExtrStartReqBO) {
            doMainStart(context);
        } else {
            doMainChg(context);
        }
    }

    /**
     * <p>[概 要] 定時計測情報開始要求受付処理(定時計測採集開始要求)を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 定時計測情報開始要求受付処理に失敗した場合
     * @throws EscapeBusinessComponentException 定時計測情報開始要求受付処理に失敗した場合
     */
    protected void doMainStart(BusinessComponentContext context) throws BusinessComponentException,
                    EscapeBusinessComponentException {

        // 定時計測採取開始要求電文
        FixtimeMeasExtrStartReqBO recvBo = (FixtimeMeasExtrStartReqBO) context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        // 定時計測開始要求電文
        FixtimeMeasStartReqBO sendBo = new FixtimeMeasStartReqBO();

        try {

            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // 定時計測要求管理IDをシーケンスから取得
            long teijiReqId = OracleSequenceGenerator.nextLongValue(conn, "A_TEIJI_REQ_ID_SEQ");

            // 定時計測要求ID をシーケンスから取得
            long teijiYoukyuId = OracleSequenceGenerator.nextLongValue(conn, "A_TEIJI_YOUKYU_ID_SEQ");

            String recUpdateId = recvBo.getPersonalUserId().getValue();
            if (recUpdateId == null) {
                recUpdateId = FixtimeMeasInfoConstants.FUNCTION_ID;
            }

            // 定時計測要求管理登録
            FixtimeMeasReqContRegiBO ftmBo = new FixtimeMeasReqContRegiBO();
            FixtimeMeasReqContRegiDAO ftmDao = new FixtimeMeasReqContRegiDAO(recvBo.getUserId());
            ftmBo.setTeijiReqId(teijiReqId);
            ftmBo.setTeijiScheId(recvBo.getTeijiScheId().getValue());
            ftmBo.setTeijiYoukyuId(teijiYoukyuId);
            ftmBo.setJyotaisbtFlg(JyotaiSbtFlgConstants.MID);
            // CWK2-0305PT 追加行
            ftmBo.setCenterDivId(recvBo.getCenterDivId().getValue());
            ftmBo.setRecUpdateId(recUpdateId);
            ftmDao.insert(conn, ftmBo);

            // 定時計測開始要求電文編集
            FixtimeMeasExtrStartReqGroupList recvList = recvBo.getGroupList();
            REUANoList reUaNoList = new REUANoList();
            ArrayList xferIdList = new ArrayList();
            for (int i = 0; i < recvList.size(); i++) {
                short xferuaNo = ((FixtimeMeasExtrStartReqGroup) recvList.get(i)).getXferuaNo().getValue();
                reUaNoList.add(new REUANo(xferuaNo));

                xferIdList.add(((FixtimeMeasExtrStartReqGroup) recvList.get(i)).getXferId().getValue());
            }
            sendBo.setYoukyuId(new YoukyuId(teijiYoukyuId));
            sendBo.setMeasInterval(new MeasInterval(recvBo.getMeasInterval().getValue()));
            sendBo.setReUaNoList(reUaNoList);

            try {

                String centerDivId = recvBo.getCenterDivId().getValue();
                // MURE/IMREに電文を送信
                sendToMureIndirectly(centerDivId, sendBo);

                // 送信正常
                // 応答受信タイムアウト通知電文作成
                ReplyRecvTimeoutNoticeBO timeoutBO = new ReplyRecvTimeoutNoticeBO();
                timeoutBO.setUserId(recvBo.getUserId());
                timeoutBO.setOpcSbtCd(recvBo.getOpcSbtCd().getValue());
                timeoutBO.setOprtCd(ReplyRecvConstants.OPRT_CD_FIXTIME);
                timeoutBO.setCenterDivId(recvBo.getCenterDivId().getValue());
                timeoutBO.setTeijiScheId(recvBo.getTeijiScheId().getValue());
                timeoutBO.setTimerReqTime(new Timestamp(System.currentTimeMillis()));
                timeoutBO.setPersonalUserId(recvBo.getPersonalUserId().getValue());
                timeoutBO.setTimeoutBC(new FixtimeMeasInfoReplyTimeoutBC());
                context.put(ReplyRecvTimeoutNoticeBO.PARAM_KEY, timeoutBO);

                // 応答受信タイマ依頼処理
                new ReplyRecvTimerReqBC(context).action();

            } catch (ComwareEisConnectionException e) {
                // 送信異常
                // CWK2-0101FC2 修正行
//                writeFatalErrorLog(recvBo.getUserId(), ERR_COMMUNICATION, new String[] {"通信サーバ～ＭＵＲＥ"}, e);
                writeWarningLog(recvBo.getUserId(), ERR_COMMUNICATION, new String[] {"通信サーバ～ＭＵＲＥ"}, e);

                // CWK2-0247PT 追加開始
                updateFixtimeMeasReqManage(conn, recvBo.getTeijiScheId().getValue(),
                                recvBo.getCenterDivId().getValue(), recUpdateId);
                // CWK2-0247PT 追加終了

                FixtimeMeasTrblUpdBO trblBo = new FixtimeMeasTrblUpdBO();
                FixtimeMeasTrblUpdDAO trblDao = new FixtimeMeasTrblUpdDAO(recvBo.getUserId());
                trblBo.setXferId(xferIdList);
                trblBo.setGenyouFlg(GenyouFlgConstants.FLAG_ON);
                trblBo.setKeisokuErrCds(new int[]{KeisokuErrCdConstants.INITIAL_VALUE, KeisokuErrCdConstants.NORMAL});
                trblBo.setKeisokuErrCd(KeisokuErrCdConstants.COMMUNICATION_TROUBLE);
                trblBo.setRecUpdateId(recUpdateId);
                trblDao.update(conn, trblBo, true);
            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 定時計測要求管理テーブルを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0247PT対応により追加。</p>
     * @param conn DBコネクション
     * @param teijiScheId 定時計測スケジュールID
     * @param centerDivId センタ接続装置ID
     * @param recUpdateId レコード更新者
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void updateFixtimeMeasReqManage(DBConnection conn, long teijiScheId,
                                String centerDivId, String recUpdateId) throws SQLException {

        UpdateClause updClause = new UpdateClause();
        updClause.intColumn("A_JYOTAISBT_FLG").setValue(JyotaiSbtFlgConstants.FIN);
        updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        updClause.stringColumn("A_REC_UPDATE_ID").setValue(recUpdateId);
        WhereClause where = new WhereClause();
        where.longColumn("A_TEIJI_SCHE_ID").equal(teijiScheId);
        where.stringColumn("A_CENTER_DIV_ID").equal(centerDivId);
        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createUpdHintComment(PG_NAME));

        // ロックする
        SimpleSQLExecuter.updateWait(conn, "E_TEIIJ_REQ", updClause, where, hint);
    }

    /**
     * <p>[概 要] 定時計測要求管理テーブルの状態種別フラグを要求中に更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0036PT3対応により追加。</p>
     * @param conn DBコネクション
     * @param teijiScheId 定時計測スケジュールID
     * @param centerDivId センタ接続装置ID
     * @param recUpdateId レコード更新者
     * @return 更新件数
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private int updateFixtimeMeasReqManageMID(DBConnection conn, long teijiScheId,
                                String centerDivId, String recUpdateId) throws SQLException {

        UpdateClause updClause = new UpdateClause();
        updClause.intColumn("A_JYOTAISBT_FLG").setValue(JyotaiSbtFlgConstants.MID);
        updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        updClause.stringColumn("A_REC_UPDATE_ID").setValue(recUpdateId);
        WhereClause where = new WhereClause();
        where.longColumn("A_TEIJI_SCHE_ID").equal(teijiScheId);
        where.stringColumn("A_CENTER_DIV_ID").equal(centerDivId);
        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createUpdHintComment(PG_NAME));

        // ロックする
        return SimpleSQLExecuter.updateWait(conn, "E_TEIIJ_REQ", updClause, where, hint);
    }

    /**
     * <p>[概 要] 定時計測情報開始要求受付処理(定時計測採集変更要求)を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 定時計測情報開始要求受付処理に失敗した場合
     * @throws EscapeBusinessComponentException 定時計測情報開始要求受付処理に失敗した場合
     */
    protected void doMainChg(BusinessComponentContext context) throws BusinessComponentException,
                    EscapeBusinessComponentException {

        // 定時計測採取変更要求電文
        FixtimeMeasExtrChgReqBO recvBo = (FixtimeMeasExtrChgReqBO) context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        // 定時計測開始要求電文
        FixtimeMeasStartReqBO sendBo = new FixtimeMeasStartReqBO();

        try {

            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // CWK2-0036PT3 削除開始
            //// 定時計測要求管理IDをシーケンスから取得
            //long teijiReqId = OracleSequenceGenerator.nextLongValue(conn, "A_TEIJI_REQ_ID_SEQ");
            // CWK2-0036PT3 削除終了

            String recUpdateId = recvBo.getPersonalUserId().getValue();
            if (recUpdateId == null) {
                recUpdateId = FixtimeMeasInfoConstants.FUNCTION_ID;
            }

            // CWK2-0036PT3 修正開始
            //// 定時計測要求管理登録
            //FixtimeMeasReqContRegiBO ftmBo = new FixtimeMeasReqContRegiBO();
            //FixtimeMeasReqContRegiDAO ftmDao = new FixtimeMeasReqContRegiDAO(recvBo.getUserId());
            //ftmBo.setTeijiReqId(teijiReqId);
            //ftmBo.setTeijiScheId(recvBo.getTeijiScheId().getValue());
            //ftmBo.setTeijiYoukyuId(recvBo.getTeijiYoukyuId().getValue());
            //ftmBo.setJyotaisbtFlg(JyotaiSbtFlgConstants.MID);
            //// CWK2-0305PT 追加行
            //ftmBo.setCenterDivId(recvBo.getCenterDivId().getValue());
            //ftmBo.setRecUpdateId(recUpdateId);
            //ftmDao.insert(conn, ftmBo);

            // 定時計測要求管理更新
            updateFixtimeMeasReqManageMID(conn, recvBo.getTeijiScheId().getValue(),
                    recvBo.getCenterDivId().getValue(), recUpdateId);
            // CWK2-0036PT3 修正終了

            // 定時計測開始要求電文編集
            FixtimeMeasExtrChgReqGroupList recvList = recvBo.getGroupList();
            REUANoList reUaNoList = new REUANoList();
            ArrayList xferIdList = new ArrayList();
            for (int i = 0; i < recvList.size(); i++) {
                short xferuaNo = ((FixtimeMeasExtrChgReqGroup) recvList.get(i)).getXferuaNo().getValue();
                reUaNoList.add(new REUANo(xferuaNo));

                xferIdList.add(((FixtimeMeasExtrChgReqGroup) recvList.get(i)).getXferId().getValue());
            }
            sendBo.setYoukyuId(new YoukyuId(recvBo.getTeijiYoukyuId().getValue()));
            sendBo.setMeasInterval(new MeasInterval(recvBo.getMeasInterval().getValue()));
            sendBo.setReUaNoList(reUaNoList);

            try {

                String centerDivId = recvBo.getCenterDivId().getValue();
                sendToMureIndirectly(centerDivId, sendBo);

            } catch (ComwareEisConnectionException e) {

                // 送信異常
                // CWK2-0101FC2 修正行
//                writeFatalErrorLog(recvBo.getUserId(), ERR_COMMUNICATION, new String[] {"通信サーバ～ＭＵＲＥ"}, e);
                writeWarningLog(recvBo.getUserId(), ERR_COMMUNICATION, new String[] {"通信サーバ～ＭＵＲＥ"}, e);

                // CWK2-0295SI4 追加開始
                updateFixtimeMeasReqManage(conn, recvBo.getTeijiScheId().getValue(),
                                recvBo.getCenterDivId().getValue(), recUpdateId);
                // CWK2-0295SI4 追加終了

                FixtimeMeasTrblUpdBO trblBo = new FixtimeMeasTrblUpdBO();
                FixtimeMeasTrblUpdDAO trblDao = new FixtimeMeasTrblUpdDAO(recvBo.getUserId());
                trblBo.setXferId(xferIdList);
                trblBo.setGenyouFlg(GenyouFlgConstants.FLAG_ON);
                // CWK2-0247PT,0295SI4 追加開始
                trblBo.setKeisokuErrCds(new int[]{KeisokuErrCdConstants.INITIAL_VALUE, KeisokuErrCdConstants.NORMAL});
                // CWK2-0247PT,0295SI4 追加終了
                trblBo.setKeisokuErrCd(KeisokuErrCdConstants.COMMUNICATION_TROUBLE);
                trblBo.setRecUpdateId(recUpdateId);
                trblDao.update(conn, trblBo, true);

            }
        } catch (SQLException e) {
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
    protected void fin(BusinessComponentContext context) throws BusinessComponentException,
                    EscapeBusinessComponentException {

        AbstractNodeMessage req = (AbstractNodeMessage) context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        // 終了ログ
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
 * $Log: FixtimeMeasInfoReqAcceptBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

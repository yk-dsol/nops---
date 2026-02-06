package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.serialctrl;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.InsertClause;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ContlKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.constants.SotiIfCdConstants;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.util.MessageSendBO;
import jp.co.ntt_f.ops.message.eis.common.items.ClockInfo;
import jp.co.ntt_f.ops.message.eis.common.items.ErrCd;
import jp.co.ntt_f.ops.message.eis.common.items.ProcResult;
import jp.co.ntt_f.ops.message.eis.common.items.SeigyoRelayNo;
import jp.co.ntt_f.ops.message.eis.node.MureCommTrblNoticeBO;
import jp.co.ntt_f.ops.message.eis.node.SerialCtrlReplyInfoMsgBO;
import jp.co.ntt_f.ops.message.eis.node.SnmpCommTrblNoticeBO;
import jp.co.ntt_f.ops.message.eis.node.items.HeHuFlg;
import jp.co.ntt_f.ops.message.eis.node.items.SeigyoGid;
import jp.co.ntt_f.ops.message.eis.node.items.SerialChNo;
import jp.co.ntt_f.ops.message.eis.node.items.XferuaNo;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] ＭＵＲＥ通信異常処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] ＭＵＲＥ通信異常処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 */
public final class SerialCtrlMURECommTrblBC extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SerialCtrlMURECommTrblBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）：ＭＵＲＥ通信異常処理
     */
    private static final String FUNCTION_NAME = "ＭＵＲＥ通信異常処理";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
    .getMessageHandlingHelper(SerialCtrlMURECommTrblBC.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "MURECommTrblBC";

    /**
     * ヒント句 (INSERT) です。
     */
    private static final String HINT_INS = DBUtil.createInsHintComment(PG_NAME);

    /**
     * ヒント句 (DELETE) です。
     */
    private static final String HINT_DEL = DBUtil.createDelHintComment(PG_NAME);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SerialCtrlMURECommTrblBC() {

        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public SerialCtrlMURECommTrblBC(BusinessComponentContext componentContext) {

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
        infoLogHelper.setMessageId(SerialCtrlConstants.INFO_START);
        infoLogHelper.setMessageValues(new Object[]{FUNCTION_NAME});
        infoLogHelper.writeLog();

    }

    /**
     * <p>[概 要] ＭＵＲＥ通信異常処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException ＭＵＲＥ通信異常処理に失敗した場合
     * @throws EscapeBusinessComponentException ＭＵＲＥ通信異常処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
    throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        // ＭＵＲＥ通信異常通知電文
        MureCommTrblNoticeBO recvBO = (MureCommTrblNoticeBO) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);
        if (MHH.isDebug()) {
            MHH.debug("ＭＵＲＥ通信異常通知電文：" + recvBO.toString());
        }

        try {

            if ((recvBO.getMessageId()).equals((SnmpCommTrblNoticeBO.MESSAGE_ID).getValue())) {
                // SNMP通信異常のときは何もしない。
                if (MHH.isDebug()) {
                    MHH.debug(FUNCTION_NAME + "終了");
                }
                return;
            } else if ((recvBO.getMessageId()).equals((MureCommTrblNoticeBO.MESSAGE_ID).getValue())) {
                // ＭＵＲＥ通信異常通知電文のときは "発生・復旧フラグ" を取得する。
                HeHuFlg heHuFlg = (recvBO).getHeHuFlg();
                if (heHuFlg.isRest()) {
                    // 復旧のときは何もしない。
                    if (MHH.isDebug()) {
                        MHH.debug(FUNCTION_NAME + "終了");
                    }
                    return;
                }
            }

            // ＤＢコネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // 受信結果から更新対象情報を特定する
            List targetInfo = selectCommTrblSetupTargetInfo(conn, recvBO);

            int sotiIfCd;
            CommTrblSetupTargetInfoGetBO targetBO = null;

            // 取得した更新対象分処理をする。
            // 更新対象情報がデータなしの場合、処理を終了する。
            for (int i = 0; i < targetInfo.size(); i++) {

                targetBO = (CommTrblSetupTargetInfoGetBO)targetInfo.get(i);

                // 監視装置・設備I/F種別が "SNMP装置" の場合、処理を終了する。
                sotiIfCd = targetBO.getSotiIfCd();
                if (sotiIfCd == SotiIfCdConstants.SNMP) {
                    continue;
                }

                // 制御区分 = "シリアル一般"の場合
                if (targetBO.getContlKbn() == ContlKbnCdConstants.SERIAL) {

                    // 一般設備遠隔制御結果に「通信異常」を格納する。
                    insertGeneralEquipRemoteCtrlResultCommTrbl(conn, recvBO, targetBO.getEnkseId());

                } else if (targetBO.getContlKbn() == ContlKbnCdConstants.SERIAL_MACS) {

                    // MACS空調遠隔制御結果に「通信異常」を格納する。
                    insertMACSAirconRemoteCtrlResultCommTrbl(conn, recvBO, targetBO.getMacsSeigyosId());
                }
                // 取得情報を制御依頼情報から削除（完了）する
                SerialCtrlUtil.updateCtrlReqInfoComp(conn, targetBO.getSeigyoMdt(), targetBO.getSeigyoGid());
            }

            if (targetBO != null) {
                // 応答電文を編集する
                SerialCtrlReplyInfoMsgBO msgBO = new SerialCtrlReplyInfoMsgBO();

                msgBO.setXferuaNo(new XferuaNo((short)targetBO.getReUaNo()));
                msgBO.setClockInfo(ClockInfo.NULL);
                msgBO.setProcResult(ProcResult.NORMAL);
                msgBO.setErrCd(ErrCd.NORMAL);
                msgBO.setSerialChNo(new SerialChNo((short)targetBO.getSerialChNo()));
                msgBO.setSeigyoRelayNo(new SeigyoRelayNo(Integer.parseInt(targetBO.getShoriNo(), 16)));
                msgBO.setSeigyoGid(new SeigyoGid(targetBO.getSeigyoGid()));
                msgBO.setOpcSbtCd(recvBO.getOpcSbtCd());

                // 送信元機能 ID、送信元機能名には定数化した電文項目オブジェクトを設定します。
                msgBO.setSenderFunctionId(new SenderFunctionId(SerialCtrlConstants.FUNCTION_ID));
                msgBO.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));

                if (MHH.isDebug()) {
                    MHH.debug("シリアル制御応答情報電文：" + msgBO.toString());
                }

                // 業務サーバ返信処理用電文の編集
                MessageSendBO sendBO = new MessageSendBO();
                sendBO.setUserId(recvBO.getUserId());
                sendBO.setMessage(msgBO);

                // 業務サーバ返信処理用電文をコンテキストに設定する。
                context.put(MessageSendBO.PARAM_KEY, sendBO);
            }

        } catch (SQLException e) {
            // データベース異常
            // ※ログは基盤で出力
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "終了");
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
        infoLogHelper.setMessageId(SerialCtrlConstants.INFO_END);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }


    /**
     * <p>[概 要] 通信異常設定対象の特定を行います。</p>
     * <p>[詳 細] センタ接続装置IDから制御依頼を検索し装置を特定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO ＭＵＲＥ通信異常通知電文
     * @return 通信異常設定対象
     * @throws SQLException 通信異常設定対象の取得に失敗した場合
     */
    private List selectCommTrblSetupTargetInfo(
            DBConnection conn,
            MureCommTrblNoticeBO recvBO)
    throws SQLException {

        // センタ接続装置ＩＤから制御依頼を検索し装置を特定する。
        CommTrblSetupTargetInfoGetBO targetInfoBO = new CommTrblSetupTargetInfoGetBO();

        String centerDivId = recvBO.getCenterDivId().getValue();    // センタ接続装置IDを取得

        targetInfoBO.setCenterDivId(centerDivId);

        CommTrblSetupTargetInfoGetDAO targetInfoDAO =
                    new CommTrblSetupTargetInfoGetDAO(recvBO.getUserId());

        return (List) targetInfoDAO.select(conn, targetInfoBO);
    }


    /**
     * <p>[概 要] 一般設備遠隔制御結果に通信異常を登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO ＭＵＲＥ通信異常通知電文
     * @param enkseId 遠隔制御設定ID
     * @return 登録件数
     * @throws SQLException 一般設備遠隔制御結果の登録に失敗した場合
     */
    private int insertGeneralEquipRemoteCtrlResultCommTrbl(
            DBConnection conn,
            MureCommTrblNoticeBO recvBO,
            long enkseId)
    throws SQLException {

        // 一般設備遠隔制御結果を登録する
        InsertClause insert = new InsertClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_INS);

        // 一般設備遠隔制御結果ID
        long ipanRemcontlId = OracleSequenceGenerator.nextLongValue(conn, "A_IPAN_REMCONTL_ID_SEQ");

        insert.longColumn("A_IPAN_REMCONTL_ID").setValue(ipanRemcontlId);
        insert.timestampColumn("A_TIME").setSysdate();
        insert.stringColumn("A_ERROR_CD").setValue(ErrorCdConstants.MURE_COMM_ERROR);
        insert.stringColumn("A_SEIGYOFUKAINFO_CD").setNull();
        insert.longColumn("A_ENKSE_ID").setValue(enkseId);
        insert.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        insert.stringColumn("A_REC_UPDATE_ID").setValue(SerialCtrlConstants.FUNCTION_ID);

        return SimpleSQLExecuter.insert(conn, "E_IPAN_REMCONTL_K", insert, hint);
    }


    /**
     * <p>[概 要] MACS空調遠隔制御結果に通信異常を登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO ＭＵＲＥ通信異常通知電文
     * @param macsSeigyosId MACS空調遠隔制御設定ID
     * @return 登録件数
     * @throws SQLException MACS空調遠隔制御結果の登録に失敗した場合
     */
    private int insertMACSAirconRemoteCtrlResultCommTrbl(
            DBConnection conn,
            MureCommTrblNoticeBO recvBO,
            long macsSeigyosId)
    throws SQLException {

        // MACS空調遠隔制御結果を登録する
        InsertClause insert = new InsertClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_INS);

        // MACS空調遠隔制御結果ID
        long macsSeigyokId = OracleSequenceGenerator.nextLongValue(conn, "A_MACS_SEIGYOK_ID_SEQ");

        insert.longColumn("A_MACS_SEIGYOK_ID").setValue(macsSeigyokId);
        insert.longColumn("A_MACS_SEIGYOS_ID").setValue(macsSeigyosId);
        insert.timestampColumn("A_TIME").setSysdate();
        insert.stringColumn("A_ERROR_CD").setValue(ErrorCdConstants.MURE_COMM_ERROR);
        insert.stringColumn("A_ONDO_SET").setNull();
        insert.stringColumn("A_STE_HUKA_CD").setNull();
        insert.stringColumn("A_SEIGYOFUKAINFO_CD").setNull();
        insert.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        insert.stringColumn("A_REC_UPDATE_ID").setValue(SerialCtrlConstants.FUNCTION_ID);

        return SimpleSQLExecuter.insert(conn, "E_MACS_REMCONTL_K", insert, hint);
    }


    /**
     * <p>[概 要] 制御依頼情報の削除を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO ＭＵＲＥ通信異常通知電文
     * @param targetInfo 通信異常設定対象
     * @return 削除件数
     * @throws SQLException 制御依頼の削除に失敗した場合
     */
    private int deleteCtrlReqInfo(
            DBConnection conn,
            MureCommTrblNoticeBO recvBO,
            CommTrblSetupTargetInfoGetBO targetInfo)
    throws SQLException {

        // 制御依頼情報を削除する
        WhereClause where = new WhereClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_DEL);

        // 制御依頼日時
        String seigyoMdt = targetInfo.getSeigyoMdt();
        // 制御依頼グループID
        long seigyoGid = targetInfo.getSeigyoGid();

        where.stringColumn("A_SEIGYO_MDT").equal(seigyoMdt);
        where.longColumn("A_SEIGYO_GID").equal(seigyoGid);

        return SimpleSQLExecuter.delete(conn, "E_SEIGYO_REQ", where, hint);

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
 * $Log: SerialCtrlMURECommTrblBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

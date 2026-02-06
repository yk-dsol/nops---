package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.serialctrl;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.AbstractMureMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.message.eis.IValidatable;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.InsertClause;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;
import jp.co.ntt_f.ops.message.eis.mure.SerialCtrlUnableMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] シリアル制御不可処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] シリアル制御不可処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6 1.6.0, Raspberry 1.3.7</p>
 * <p>[履 歴] 2013/01/23 故障管理ID:0001740 対応。</p>
 * <p>Copyright(c) 2005,2013 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 * @author 2013/01/23 望月 祐希 故障管理ID:0001740 故障対応
 */
final class SerialCtrlUnableBC extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SerialCtrlUnableBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）：シリアル制御不可処理
     */
    private static final String FUNCTION_NAME = "シリアル制御不可処理";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
    .getMessageHandlingHelper(SerialCtrlUnableBC.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "SerialCtrlUnableBC";

    /**
     * ヒント句 (INSERT) です。
     */
    private static final String HINT_INS = DBUtil.createInsHintComment(PG_NAME);

    /**
     * ヒント句 (UPDATE) です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHintComment(PG_NAME);

    // 故障管理ID:0001740 追加開始
    /**
     * ＭＡＣＳ装置判定区分（ＭＡＣＳⅣ空調設備）です。
     */
    private static final String MACS_EQUIPMENT_JUDGE_KBN_4 = "4";
    // 故障管理ID:0001740 追加終了

    /**
     * MACS空調遠隔制御設定IDです。
     */
    private long macsSeigyosId = NullValueConstants.LONG_NULL;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SerialCtrlUnableBC() {

        this(null);
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public SerialCtrlUnableBC(BusinessComponentContext componentContext) {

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

        AbstractMureMessage req = (AbstractMureMessage) context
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
     * <p>[概 要] 入力チェックを行います。</p>
     * <p>[詳 細] シリアル制御不可電文の項目チェックを行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 入力チェック実行に失敗した場合
     * @throws EscapeBusinessComponentException 入力チェック実行に失敗した場合
     */
    protected void validate(BusinessComponentContext context)
    throws BusinessComponentException, EscapeBusinessComponentException {

        IValidatable receivedMessage = (IValidatable) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);

        if (!receivedMessage.isValid()) {
            // 不正電文の場合は処理異常ログを出力し処理終了
            writeErrorLogMsg(FUNCTION_NAME, ((SerialCtrlUnableMsgBO) receivedMessage).getUserId(),
                    SerialCtrlConstants.ERR_ABNORMAL_MSG_RECEIPT, null);
            throw new EscapeBusinessComponentException();
        }
    }


    /**
     * <p>[概 要] シリアル制御不可処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException シリアル制御不可処理に失敗した場合
     * @throws EscapeBusinessComponentException シリアル制御不可処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
    throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        // シリアル制御不可電文取得
        SerialCtrlUnableMsgBO recvBO = (SerialCtrlUnableMsgBO) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);
        if (MHH.isDebug()) {
            MHH.debug("シリアル制御不可電文：" + recvBO.toString());
        }

        try {

            // ＤＢコネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // シリアル制御不可更新情報の取得
            List unableInfo = selectSerialCtrlUnableUpdInfo(conn, recvBO);

            String cd =
                Integer.toString(((SerialCtrlUnableUpdInfoGetBO)unableInfo.get(0)).getSotikbnCd());

            // 装置区分の判定情報を取得する
            String sotiKbn = MultipurpCodeManager.getMultipurpCode(conn,
                                MultipurpCodeManager.MACS_EQUIPMENT_JUDGE_KBN,
                                cd,
                                MultipurpCodeManager.CODE_PROP1);

            // 故障管理ID:0001740 変更開始
            //// シリアル一般の場合
            //if (sotiKbn == null) {
            // ＭＡＣＳⅣ空調設備以外の場合
            if (!MACS_EQUIPMENT_JUDGE_KBN_4.equals(sotiKbn)) {
            // 故障管理ID:0001740 変更終了

                // 一般設備遠隔制御結果を登録する
                insertGeneralEquipRemoteCtrlResult(conn, recvBO, unableInfo);

            } else {

                // MACS空調遠隔制御設定を登録するために必要なデータを取得する
                List setupInfo = selectMacsAirconRemoteCtrlSetupInfo(conn, recvBO, unableInfo);

                // MACS空調遠隔制御設定を登録する
                insertMACSAirconRemoteCtrlSetup(conn, recvBO, setupInfo);

                // MACS空調遠隔制御結果を登録する
                insertMACSAirconRemoteCtrlResult(conn, recvBO);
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

        AbstractMureMessage req = (AbstractMureMessage) context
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
     * <p>[概 要] シリアル制御不可更新情報の特定を行います。</p>
     * <p>[詳 細] センタ接続装置IDとRE・UA番号から制御依頼を検索し装置を特定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO シリアル制御不可電文
     * @return シリアル制御結果更新対象
     * @throws SQLException シリアル制御不可更新情報の取得に失敗した場合
     * @throws EscapeBusinessComponentException シリアル制御不可更新情報の取得に失敗した場合
     */
    private List selectSerialCtrlUnableUpdInfo(
            DBConnection conn,
            SerialCtrlUnableMsgBO recvBO)
    throws SQLException, EscapeBusinessComponentException {

        // センタ接続装置IDとRE・UA 番号から制御依頼を検索し装置を特定する。
        SerialCtrlUnableUpdInfoGetBO unableInfoBO = new SerialCtrlUnableUpdInfoGetBO();

        String centerDivId = recvBO.getCenterDivId().getValue();                // センタ接続装置ID
        int reUaNo = recvBO.getReUaNo().getValue();                             // RE・UA 番号
        int serialChNo = recvBO.getChNo().toDBValue();                          // シリアルチャネル番号
        int seigyoNo = Integer.parseInt(recvBO.getSeigyoRelayNo().getValue());  // 制御番号

        unableInfoBO.setCenterDivId(centerDivId);
        unableInfoBO.setXferuaNo(reUaNo);
        unableInfoBO.setSerialChNo(serialChNo);
        unableInfoBO.setSeigyoNo(seigyoNo);

        SerialCtrlUnableUpdInfoGetDAO unableInfoDAO =
                    new SerialCtrlUnableUpdInfoGetDAO(recvBO.getUserId());

        List ret = (List) unableInfoDAO.select(conn, unableInfoBO);

        // 該当データなしの場合
        if (ret.isEmpty()) {

            // エラーログ出力
            String table = "E_XFER, E_SOTI, E_REMCONTL";
            StringBuffer key = new StringBuffer();
            key.append("A_CENTER_DIV_ID = ");
            key.append(centerDivId);
            key.append(", A_XFERUA_NO = ");
            key.append(reUaNo);
            key.append(", A_SERIAL_CH_NO =");
            key.append(serialChNo);
            key.append(", A_GENYOU_FLG = ");
            key.append(GenyouFlgConstants.FLAG_ON);
            writeErrorLogMsg(FUNCTION_NAME, recvBO.getUserId(), SerialCtrlConstants.ERR_NOTFOUND,
                        new Object[] {table, key.toString()});
            throw new EscapeBusinessComponentException();
        }

        return ret;
    }


    /**
     * <p>[概 要] 一般設備遠隔制御結果の登録を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO シリアル制御不可電文
     * @param unableInfo シリアル制御要求情報電文
     * @return 登録件数
     * @throws SQLException 一般設備遠隔制御結果の登録に失敗した場合
     */
    private int insertGeneralEquipRemoteCtrlResult(
            DBConnection conn,
            SerialCtrlUnableMsgBO recvBO,
            List unableInfo)
    throws SQLException {

        SerialCtrlUnableUpdInfoGetBO unableInfoBO = (SerialCtrlUnableUpdInfoGetBO)unableInfo.get(0);

        // 一般設備遠隔制御結果を登録する
        InsertClause insert = new InsertClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_INS);

        // 一般設備遠隔制御結果ID
        long ipanRemcontlId = OracleSequenceGenerator.nextLongValue(conn, "A_IPAN_REMCONTL_ID_SEQ");
        // 遠隔制御設定ID
        long enkseId = unableInfoBO.getEnkseId();
        // 時計情報
        Timestamp clockInfo = recvBO.getClockInfo().toDBValue();
        // エラーCD
        String errCd = ErrorCdConstants.SERIAL_CONTROL_IMPOSSIBLE;
        // 制御不可情報
        String seigyoFukaInfo = recvBO.getSeigyoFukaInfo().getValue();

        insert.longColumn("A_IPAN_REMCONTL_ID").setValue(ipanRemcontlId);
        insert.timestampColumn("A_TIME").setValue(clockInfo);
        insert.stringColumn("A_ERROR_CD").setValue(errCd);
        insert.stringColumn("A_SEIGYOFUKAINFO_CD").setValue(seigyoFukaInfo);
        insert.longColumn("A_ENKSE_ID").setValue(enkseId);
        insert.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        insert.stringColumn("A_REC_UPDATE_ID").setValue(SerialCtrlConstants.FUNCTION_ID);

        return SimpleSQLExecuter.insert(conn, "E_IPAN_REMCONTL_K", insert, hint);
    }


    /**
     * <p>[概 要] MACS空調遠隔制御設定情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO シリアル制御不可電文
     * @param unableInfo シリアル制御不可情報
     * @return MACS空調遠隔制御設定
     * @throws SQLException MACS空調遠隔制御設定情報の取得に失敗した場合
     * @throws EscapeBusinessComponentException MACS空調遠隔制御設定情報の取得に失敗した場合
     */
    private List selectMacsAirconRemoteCtrlSetupInfo(
            DBConnection conn,
            SerialCtrlUnableMsgBO recvBO,
            List unableInfo)
    throws SQLException, EscapeBusinessComponentException {

        SerialCtrlUnableUpdInfoGetBO unableInfoBO = (SerialCtrlUnableUpdInfoGetBO)unableInfo.get(0);
        SerialCtrlUnableUpdInfoGetBO unableInfoGetBO = new SerialCtrlUnableUpdInfoGetBO();

        int seigyoNo = Integer.parseInt(recvBO.getSeigyoRelayNo().getValue());   // 制御番号

        unableInfoGetBO.setSotiId(unableInfoBO.getSotiId());
        unableInfoGetBO.setSeigyoNo(seigyoNo);

        MACSAirconRemoteCtrlSetupInfoGetDAO macsInfoGetDAO =
                    new MACSAirconRemoteCtrlSetupInfoGetDAO(recvBO.getUserId());

        List ret = (List) macsInfoGetDAO.select(conn, unableInfoGetBO);

        // 該当データなしの場合
        if (ret.isEmpty()) {

            // エラーログ出力
            String table = "E_REMCONTL, E_MACS_REMCONTL_S";
            StringBuffer key = new StringBuffer();
            key.append("A_SOTI_ID = ");
            key.append(unableInfoBO.getSotiId());
            key.append(", A_SEIGYO_NO =");
            key.append(seigyoNo);
            writeErrorLogMsg(FUNCTION_NAME, recvBO.getUserId(), SerialCtrlConstants.ERR_NOTFOUND,
                        new Object[] {table, key.toString()});
            throw new EscapeBusinessComponentException();
        }

        return ret;
    }


    /**
     * <p>[概 要] MACS空調遠隔制御設定の登録を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO シリアル制御不可電文
     * @param setupInfo MACS空調遠隔制御設定情報
     * @return 登録件数
     * @throws SQLException MACS空調遠隔制御設定の登録に失敗した場合
     */
    private int insertMACSAirconRemoteCtrlSetup(
            DBConnection conn,
            SerialCtrlUnableMsgBO recvBO,
            List setupInfo)
    throws SQLException {

        SerialCtrlUnableUpdInfoGetBO unableInfoBO = (SerialCtrlUnableUpdInfoGetBO)setupInfo.get(0);

        // MACS空調遠隔制御設定を登録する
        InsertClause insert = new InsertClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_INS);

        // MACS空調遠隔制御設定ID
        macsSeigyosId = OracleSequenceGenerator.nextLongValue(conn, "A_MACS_SEIGYOS_ID_SEQ");
        // ゾーン番号
        String zoneNo = unableInfoBO.getZoneNo();
        // MACS空調ユニット番号
        String unitNo = unableInfoBO.getUnitNo();
        // 制御番号
        int seigyoNo = Integer.parseInt(recvBO.getSeigyoRelayNo().getValue());
        // 遠隔制御設定ID
        long enkseId = unableInfoBO.getEnkseId();
        // 遠隔制御項目
        Iterator it =
            MultipurpCodeManager.getMultipurpCodeIt(conn, MultipurpCodeManager.REMOTE_CTRL_ITEM);
        HashMap data = null;
        String code = null;
        int startRange = 0;
        int endRange = 0;
        String itemNm = null;

        if (it != null) {
            while (it.hasNext()) {
                data = (HashMap)it.next();
                code = (String)data.get(MultipurpCodeManager.CODE_PROP);
                // コード値が「運転」「停止」「リセット」の場合だけ範囲チェック
                if (!code.equals(SerialCtrlConstants.OPERATION)
                 && !code.equals(SerialCtrlConstants.STOP)
                 && !code.equals(SerialCtrlConstants.RESET)) {
                    continue;
                }
                startRange = Integer.parseInt((String)data.get(MultipurpCodeManager.CODE_PROP1));
                endRange = Integer.parseInt((String)data.get(MultipurpCodeManager.CODE_PROP2));
                if (Integer.parseInt(recvBO.getSeigyoRelayNo().getValue()) >= startRange
                 && Integer.parseInt(recvBO.getSeigyoRelayNo().getValue()) <= endRange) {
                    itemNm = (String)data.get(MultipurpCodeManager.CODE_PROP_NM);
                    break;
                }
            }
        }

        insert.longColumn("A_MACS_SEIGYOS_ID").setValue(macsSeigyosId);
        insert.longColumn("A_ENKSE_ID").setValue(enkseId);
        insert.stringColumn("A_ZONE_NO").setValue(zoneNo);
        insert.stringColumn("A_UNIT_NO").setValue(unitNo);
        if (it != null) {
            insert.stringColumn("A_SEIGYOKOMOKU").setValue(itemNm);
        } else {
            insert.stringColumn("A_SEIGYOKOMOKU").setNull();
        }
        insert.intColumn("A_SEIGYO_NO").setValue(seigyoNo);
        insert.stringColumn("A_ONDO_SET").setNull();
        insert.intColumn("A_UNTN_CD").setNull();
        insert.stringColumn("A_SITU_ONDO_MAE").setNull();
        insert.stringColumn("A_ONDO_MAE_S").setNull();
        insert.stringColumn("A_ONDO_MAE_H").setNull();
        insert.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        insert.stringColumn("A_REC_UPDATE_ID").setValue(SerialCtrlConstants.FUNCTION_ID);

        return SimpleSQLExecuter.insert(conn, "E_MACS_REMCONTL_S", insert, hint);
    }


    /**
     * <p>[概 要] MACS空調遠隔制御結果の登録を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO シリアル制御不可電文
     * @return 登録件数
     * @throws SQLException MACS空調遠隔制御結果の登録に失敗した場合
     */
    private int insertMACSAirconRemoteCtrlResult(
            DBConnection conn,
            SerialCtrlUnableMsgBO recvBO)
    throws SQLException {

        // MACS空調遠隔制御結果を登録する
        InsertClause insert = new InsertClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_INS);

        // MACS空調遠隔制御結果ID
        long macsSeigyokId = OracleSequenceGenerator.nextLongValue(conn, "A_MACS_SEIGYOK_ID_SEQ");
        // 時計情報
        Timestamp clockInfo = recvBO.getClockInfo().toDBValue();
        // エラーCD
        String errCd = ErrorCdConstants.SERIAL_CONTROL_IMPOSSIBLE;
        // 制御不可情報CD
        String seigyoFukaInfoCd = recvBO.getSeigyoFukaInfo().getValue();

        insert.longColumn("A_MACS_SEIGYOK_ID").setValue(macsSeigyokId);
        insert.timestampColumn("A_TIME").setValue(clockInfo);
        insert.stringColumn("A_ERROR_CD").setValue(errCd);
        insert.stringColumn("A_ONDO_SET").setNull();
        insert.stringColumn("A_STE_HUKA_CD").setNull();
        insert.stringColumn("A_SEIGYOFUKAINFO_CD").setValue(seigyoFukaInfoCd);
        insert.longColumn("A_MACS_SEIGYOS_ID").setValue(macsSeigyosId);
        insert.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        insert.stringColumn("A_REC_UPDATE_ID").setValue(SerialCtrlConstants.FUNCTION_ID);

        return SimpleSQLExecuter.insert(conn, "E_MACS_REMCONTL_K", insert, hint);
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
     * <p>[概 要] エラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     * @param msgCode メッセージコード
     * @param msgValue メッセージ
     */
    private static void writeErrorLogMsg(
            String functionName,
            String userId,
            String msgCode,
            Object[] msgValue) {

        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(msgCode);
        logHelper.setMessageValues(msgValue);
        logHelper.writeLog();
    }
}

/*
 * $Log: SerialCtrlUnableBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

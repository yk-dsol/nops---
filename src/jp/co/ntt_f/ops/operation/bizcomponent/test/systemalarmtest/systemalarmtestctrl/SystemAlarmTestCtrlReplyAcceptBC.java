package jp.co.ntt_f.ops.operation.bizcomponent.test.systemalarmtest.systemalarmtestctrl;

import java.sql.SQLException;
//CWK2-0131SI4 追加開始
import java.sql.Timestamp;
//CWK2-0131SI4 追加終了
import java.util.ArrayList;
//CWK2-0131SI4 追加開始
import java.util.HashMap;
//CWK2-0131SI4 追加終了
import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.AbstractEisMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
//CWK2-0131SI4 追加開始
import jp.co.ntt_f.ops.base.util.db.SelectClause;
//CWK2-0131SI4 追加終了
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.JyotaiSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.SikenKBCdConstants;
//CWK2-0131SI4 追加開始
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
//CWK2-0131SI4 追加開始
import jp.co.ntt_f.ops.message.eis.node.SystemAlarmTestReplyInfoBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] システム警報試験制御応答受付処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/24 伊藤正顕 CWK2-0131SI4 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田中 謙司
 * @author 2006/05/24 伊藤正顕 CWK2-0131SI4 故障改修
 */
public class SystemAlarmTestCtrlReplyAcceptBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SystemAlarmTestCtrlReplyAcceptBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "システム警報試験制御応答受付処理";

    /**
     * 機能ＩＤです。
     */
    private static final String FUNCTION_ID = "E0102";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(SystemAlarmTestCtrlReplyAcceptBC.class);

    /**
     * 処理開始時のメッセージ ID です。
     */
    private static final String MSG_INFO_START = "LZ00106";

    /**
     * 処理終了時のメッセージ ID です。
     */
    private static final String MSG_INFO_END = "LZ00107";

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "SystemAlarmTestCtrlReplyAcceptBC";

    /**
     * ヒント句 (UPDATE) です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHintComment(PG_NAME);

    //CWK2-0131SI4 追加開始
    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment(PG_NAME);

    /**
     * タイムアウト（旧Ｂ系結果確認待ち）のデフォルト秒を示します。
     */
    private static final int OLDBRESULT_DEFAULT_TIMEOUT = 15;

    /**
     * ミリ秒を示します。
     */
    private static final long MILISECOND = 1000L;

    /**
     * 旧Ｂ系結果確認待ち時間取得のコード値を示します。
     */
    private static final String OLDBRESULT_TIMEGET_CODE_PROP = "53";
    //CWK2-0131SI4 追加終了

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public SystemAlarmTestCtrlReplyAcceptBC(BusinessComponentContext componentContext) {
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
        SystemAlarmTestReplyInfoBO req = (SystemAlarmTestReplyInfoBO) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);
        // 開始ログ
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(MSG_INFO_START);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] システム警報試験制御応答受付処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException システム警報試験制御応答受付処理に失敗した場合
     * @throws EscapeBusinessComponentException システム警報試験制御応答受付処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {
        // システム警報試験応答電文
        SystemAlarmTestReplyInfoBO recvBO = (SystemAlarmTestReplyInfoBO) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);
        try {
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // システム警報試験管理更新
            // 更新前情報取得＆ロック
            SystemAlarmTestCtrlInfoGetDAO selectDAO = new SystemAlarmTestCtrlInfoGetDAO(recvBO.getUserId());
            ArrayList resultData = (ArrayList)selectDAO.select(conn, recvBO);

            if (resultData.size() > 0) {

                // 検索結果を取得
                // システム警報試験管理ＩＤ
                long sytskId = Long.parseLong((String)resultData.get(0));
                // 試験結果（Ｂ系）ＣＤ
                int sikenKBCd = Integer.parseInt((String)resultData.get(1));

                if (MHH.isDebug()) {
                    MHH.debug("システム警報試験管理ID：" + sytskId + "、試験結果（Ｂ系）ＣＤ：" + sikenKBCd);
                }

                // 情報転送装置情報取得
                InfoTransEquipInfoGetBO condBO = new InfoTransEquipInfoGetBO();
                condBO.setXferId(recvBO.getXferId().getValue());
                condBO.setGenyouFlg(GenyouFlgConstants.FLAG_ON);
                InfoTransEquipInfoGetDAO getDAO = new InfoTransEquipInfoGetDAO(recvBO.getUserId());
                Iterator it = getDAO.select(conn, condBO).iterator();

                WhereClause where = new WhereClause();
                UpdateClause updateClause = new UpdateClause();
                HintClause hintClauseUpd = new HintClause();
                hintClauseUpd.setComment(HINT_UPD);
                // 更新値
                if (it.hasNext()) {
                    // 情報転送装置情報が取得できた場合
                    InfoTransEquipInfoGetBO infoBO = (InfoTransEquipInfoGetBO)it.next();
                    if (MHH.isDebug()) {
                        MHH.debug("情報転送装置情報：" + infoBO);
                    }
                    // ブロック支店履歴ID
                    if (infoBO.getSitenRid() != NullValueConstants.LONG_NULL) {
                        updateClause.longColumn("A_SITEN_RID").setValue(infoBO.getSitenRid());
                    }
                    // 県域支店履歴ID
                    if (infoBO.getEigyoRid() != NullValueConstants.LONG_NULL) {
                        updateClause.longColumn("A_EIGYO_RID").setValue(infoBO.getEigyoRid());
                    }
                    // サービスセンタ履歴ID
                    if (infoBO.getScRid() != NullValueConstants.LONG_NULL) {
                        updateClause.longColumn("A_SC_RID").setValue(infoBO.getScRid());
                    }
                    // ビル履歴ID
                    if (infoBO.getBillRid() != NullValueConstants.LONG_NULL) {
                        updateClause.longColumn("A_BILL_RID").setValue(infoBO.getBillRid());
                    }
                    // 情報転送装置履歴ID
                    updateClause.longColumn("A_XFER_RID").setValue(infoBO.getXferRid());
                    // 資産管理会社履歴ID(ビル)
                    if (infoBO.getSisnkaiBkRid() != NullValueConstants.LONG_NULL) {
                        updateClause.longColumn("A_SISNKAI_BK_RID").setValue(infoBO.getSisnkaiBkRid());
                    }
                    // 資産管理会社履歴ID(装置)
                    if (infoBO.getSisnkaiSoRid() != NullValueConstants.LONG_NULL) {
                        updateClause.longColumn("A_SISNKAI_SO_RID").setValue(infoBO.getSisnkaiSoRid());
                    }
                    // 資産管理事業所履歴ID
                    if (infoBO.getSisnjgshRid() != NullValueConstants.LONG_NULL) {
                        updateClause.longColumn("A_SISNJGSH_RID").setValue(infoBO.getSisnjgshRid());
                    }
                    // 設置フロア名称
                    if (infoBO.getFloorNm() != null) {
                        updateClause.stringColumn("A_FLOOR_NM").setValue(infoBO.getFloorNm());
                    }
                }

                updateClause.timestampColumn("A_TIME").setValue(recvBO.getClockInfo().toDBValue());
                if (sikenKBCd == SikenKBCdConstants.NOMAL
                    || sikenKBCd == SikenKBCdConstants.ORDER
                    || sikenKBCd == SikenKBCdConstants.COMM_TROUBLE) {
                    updateClause.timestampColumn("A_SIKEN_END_DT").setSysdate();
                //CWK2-0131SI4 追加開始
                } else if (sikenKBCd == SikenKBCdConstants.OLD_BSYSTEM) {
                    // 試験結果(B系)CDが「旧Ｂ系接続」の場合

                    long timeout = MultipurpCodeManager.getTimerProperty(conn,
                            MultipurpCodeManager.CONTROL_FUNC_GET_INTERVAL,
                            OLDBRESULT_TIMEGET_CODE_PROP,
                            MultipurpCodeManager.CODE_PROP1,
                            OLDBRESULT_DEFAULT_TIMEOUT);

                    long time1 = this.getSikenYokyuuDt(conn, sytskId) + (timeout * MILISECOND);
                    long time2 = System.currentTimeMillis();

                    if (time1 > time2) {
                        updateClause.timestampColumn("A_SIKEN_END_DT").setValue(new Timestamp(time1));
                    } else {
                        updateClause.timestampColumn("A_SIKEN_END_DT").setSysdate();
                    }
                }
                //CWK2-0131SI4 追加終了

                updateClause.intColumn("A_SIKENKM_CD").setValue(recvBO.getSikenKMCd().getValue());
                updateClause.stringColumn("A_ERROR_CD").setValue(recvBO.getErrCd().toDBValue());
                updateClause.intColumn("A_JYOTAISBT_FLG").setValue(JyotaiSbtFlgConstants.FIN);
                updateClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
                updateClause.stringColumn("A_REC_UPDATE_ID").setValue
                    (getRecUpdateId(recvBO.getPersonalUserId().getValue()));
                // 更新条件
                where.longColumn("A_SYTSK_ID").equal(sytskId);
                // 処理実行（ロックなし）
                SimpleSQLExecuter.update(conn, "E_SYS_SIKEN", updateClause, where,
                                hintClauseUpd, false);
            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 試験要求開始日時を取得して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param sytskId システム警報試験管理ID
     * @return 試験要求開始日時
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private long getSikenYokyuuDt(DBConnection conn, long sytskId) throws SQLException  {

        SelectClause selClause = new SelectClause();
        selClause.column("A_SIKEN_YOKYU_DT");
        WhereClause where = new WhereClause();
        where.longColumn("A_SYTSK_ID").equal(sytskId);
        HintClause hint = new HintClause();
        hint.setComment(HINT_SEL);

        // 処理実行
        Iterator it = SimpleSQLExecuter.select(conn, "E_SYS_SIKEN", selClause, where, hint).iterator();

        HashMap data = null;
        Timestamp sikenYokyuuDt = null;
        // 試験要求開始日時の取得
        if (it.hasNext()) {
            data = (HashMap) it.next();
            sikenYokyuuDt = (Timestamp)data.get("A_SIKEN_YOKYU_DT");
        }

        return sikenYokyuuDt.getTime();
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
        AbstractEisMessage req = (AbstractEisMessage) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);
        // 終了ログ
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(MSG_INFO_END);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] レコード更新者を返します。</p>
     * <p>[詳 細] 指定された個人ユーザIDがnullの場合は機能IDを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param personalUserId 個人ユーザID
     * @return レコード更新者
     */
    private String getRecUpdateId(String personalUserId) {

        return (personalUserId == null ? FUNCTION_ID : personalUserId);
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
 * $Log: SystemAlarmTestCtrlReplyAcceptBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

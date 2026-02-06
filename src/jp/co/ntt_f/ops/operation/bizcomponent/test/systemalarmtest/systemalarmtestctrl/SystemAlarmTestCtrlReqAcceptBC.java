package jp.co.ntt_f.ops.operation.bizcomponent.test.systemalarmtest.systemalarmtestctrl;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Collection;
import java.util.Iterator;
//CWK2-0260SI4 追加開始
import java.util.List;
//CWK2-0260SI4 追加終了

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.message.eis.items.common.CenterDivId;
import jp.co.ntt_f.ops.base.message.eis.items.common.OpcSbtCd;
import jp.co.ntt_f.ops.base.message.eis.items.node.BusyoNm;
import jp.co.ntt_f.ops.base.message.eis.items.node.CompanyNm;
import jp.co.ntt_f.ops.base.message.eis.items.node.EisUserId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.message.eis.items.node.TermId;
import jp.co.ntt_f.ops.base.message.eis.items.node.UserKbnCd;
import jp.co.ntt_f.ops.base.message.eis.items.node.UserName;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.InsertClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
// CWK2-0115,0132FC2 修正開始
//import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
//import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
// CWK2-0115,0132FC2 修正終了
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.JyotaiSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.SikenKBCdConstants;
import jp.co.ntt_f.ops.common.constants.SikenKMCdConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.common.util.db.MediationServerResolver;
//CWK2-0131SI4 追加開始
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
//CWK2-0131SI4 追加終了
import jp.co.ntt_f.ops.message.eis.node.SystemAlarmTestReqBO;
import jp.co.ntt_f.ops.message.eis.node.items.SytskId;
import jp.co.ntt_f.ops.message.eis.node.items.XferId;
import jp.co.ntt_f.ops.message.eis.node.items.XferuaNo;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.mdb.test.systemalarmtest.systemalarmtestctrl.SystemAlarmTestReqInfoBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;


/**
 * <p>[概 要] システム警報試験制御要求受付処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] システム警報試験制御要求受付処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/03/20 CWK2-0084 SI4 対応。
 *            2006/05/17 CWK2-0260 SI4 対応。
 *            2006/05/23 CWK2-0131 SI4 対応。
 *            2006/05/26 CWK2-0260 SI4 対応。
 *            2006/05/26 CWK2-0115 FC2, CWK2-0132 FC2 対応。
 *            2006/10/03 CWK2-0150 FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田中 謙司
 * @author 2006/03/20 山中 泉 CWK2-0084 SI4 バグ修正
 * @author 2006/05/17 伊藤 正顕 CWK2-0260 SI4 故障改修
 * @author 2006/05/23 伊藤 正顕 CWK2-0131 SI4 故障改修
 * @author 2006/05/26 野崎 啓史 CWK2-0260 SI4 バグ修正
 * @author 2006/09/20 野崎 啓史 CWK2-0115 FC2, CWK2-0132 FC2 故障対応
 * @author 2006/10/03 野崎 啓史 CWK2-0150 FC2 故障対応
 */
public final class SystemAlarmTestCtrlReqAcceptBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SystemAlarmTestCtrlReqAcceptBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "システム警報試験制御要求受付処理";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "E0102";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(SystemAlarmTestCtrlReqAcceptBC.class);

    /**
     * 処理開始時のメッセージ ID です。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 処理終了時のメッセージ ID です。
     */
    private static final String INFO_END = "LZ00107";

    /**
     * DB検索結果なしのメッセージIDです。
     */
    private static final String DB_ERR = "LZ00108";

    /**
     * 通信異常発生時のメッセージ ID です。
     */
    private static final String ERR_COMMUNICATION = "LZ00102";

    // CWK2-0150FC2 追加開始
    /**
     * 通信サーバのIPアドレスが取得できなかった場合のメッセージ ID です。
     */
    private static final String NO_MEDIATIONSERVERIP = "LZ00122";
    // CWK2-0150FC2 追加終了

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "SystemAlarmTestCtrlReqAcceptBC";

    /**
     * ヒント句 (INSERT) です。
     */
    private static final String HINT_INS = DBUtil.createInsHintComment(PG_NAME);

    /**
     * ヒント句 (UPDATE) です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHintComment(PG_NAME);

    // CWK2-0084 SI4 追加開始
    /**
     * ヒント句（SELECT）です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment(PG_NAME);
    // CWK2-0084 SI4 追加終了

    //CWK2-0131SI4 修正開始
//    /**
//     * タイムアウトの秒を示します。
//     */
//    private static final long TIMEOUT = 15L;

    /**
     * タイムアウト（試験結果待ち）のデフォルト秒を示します。
     */
    private static final int TESTRESULT_DEFAULT_TIMEOUT = 70;

    /**
     * タイムアウト（旧Ｂ系結果確認待ち）のデフォルト秒を示します。
     */
    private static final int OLDBRESULT_DEFAULT_TIMEOUT = 15;
    //CWK2-0131SI4 修正終了

    /**
     * ミリ秒を示します。
     */
    private static final long MILISECOND = 1000L;

    //CWK2-0131SI4 追加開始
    /**
     * 試験結果待ち時間取得のコード値を示します。
     */
    private static final String TESTRESULT_TIMEGET_CODE_PROP = "52";

    /**
     * 旧Ｂ系結果確認待ち時間取得のコード値を示します。
     */
    private static final String OLDBRESULT_TIMEGET_CODE_PROP = "53";
    //CWK2-0131SI4 追加開始

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SystemAlarmTestCtrlReqAcceptBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 開始ログ、サーバ実行ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {
        AbstractCsMessage req = (AbstractCsMessage) context
                        .get(ICsMessage.REQUEST_MESSAGE_KEY);
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(INFO_START);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] システム警報試験制御要求受付処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 入力チェック実行に失敗した場合
     * @throws EscapeBusinessComponentException 入力チェック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        // システム警報試験制御要求受付処理を受信します。
        SystemAlarmTestReqInfoBO recvBO = (SystemAlarmTestReqInfoBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        if (MHH.isDebug()) {
            MHH.debug("システム警報試験制御要求受付処理：" + recvBO.toString());
        }

        try {

            // ＤＢコネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // 簡易REIDと情報転送装置UAを取得します
            BkupRECollectInfoGetBO selectBO = new BkupRECollectInfoGetBO();
            BkupRECollectInfoGetDAO selectDAO = new BkupRECollectInfoGetDAO(recvBO.getUserId());
            selectBO.setXferId(recvBO.getXferId());     // 情報転送装置IDの設定
            selectBO.setGenyouFlg(GenyouFlgConstants.FLAG_ON);  // 現用フラグ
            Collection get = selectDAO.select(conn, selectBO);
            Iterator itget = get.iterator();
            BkupRECollectInfoGetBO getBO = new BkupRECollectInfoGetBO();
            if (!itget.hasNext()) {
                // 簡易REIDが取得できなかった場合はエラーログを出力
                writeDBErrorLog(recvBO, "E_XFER, E_KANNI_SYUU", "A_XFER_ID = "
                                + recvBO.getXferId()
                                + ", A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
                // 処理を終了する。
                return;
            }
            if (itget.hasNext()) {
                // 簡易REIDと情報転送装置UAが取得可の場合

                getBO = (BkupRECollectInfoGetBO) itget.next();

                if (MHH.isDebug()) {
                    MHH.debug("簡易REIDと情報転送装置UAの検索 = " + getBO.toString());
                }

                // CWK2-0084 SI4 追加開始
                // 汎用コードマスタ排他取得
                SystemAlarmTestMultipurpCodeExclusGetBO paramBo = new SystemAlarmTestMultipurpCodeExclusGetBO();
                paramBo.setOpcSbtCd(recvBO.getOpcSbtCd());
                paramBo.setYoukyuSbt(YoukyuSbtConstants.SYSTEM_TEST_REQUEST);
                new SystemAlarmTestMultipurpCodeExclusGetDAO(recvBO.getUserId()).select(conn, paramBo);

                //CWK2-0260SI4 追加開始
                int check = 0;
                if ((getBO.getKannireId()).equals(" ")) {
                    // 簡易REIDが設定されていない場合

                    // システム警報試験競合チェック（M系）
                    WhereClause where = new WhereClause();
                    HintClause hint = new HintClause();
                    hint.setComment(HINT_SEL);
                    where.stringColumn("A_XFER_ID").equal(recvBO.getXferId());
                    // CWK2-0260SI4 削除開始
                    // where.intColumn("A_JYOTAISBT_FLG").equal(JyotaiSbtFlgConstants.MID);
                    // CWK2-0260SI4 削除終了
                    where.timestampColumn("A_SIKEN_YOKYU_DT").lessThanEqualSysdate();
                    where.timestampColumn("A_SIKEN_END_DT").greaterThanSysdate();
                    // 要求中チェック結果
                    //CWK2-0260SI4 行削除
                    //int check = 0;
                    check = SimpleSQLExecuter.selectCount(conn, "E_SYS_SIKEN", where, hint);

                    // 要求中チェック結果・件数＞０件の場合
                    if (check > 0) {
                        // システム警報試験管理テーブル登録
                        insertSysSiken(conn, recvBO, getBO, check);
                        // 処理終了
                        return;
                    }
                    // CWK2-0084 SI4 追加終了
                } else {
                    // 簡易REIDが設定されている場合

                    // システム警報試験競合チェック（B系）
                    ConflctChkBkupBO conflctChkBkupBO = new ConflctChkBkupBO();
                    ConflctChkBkupDAO conflctChkBkupDAO = new ConflctChkBkupDAO(recvBO.getUserId());
                    conflctChkBkupBO.setKannireId(getBO.getKannireId());    // 簡易REID
                    List list = (List) conflctChkBkupDAO.select(conn, conflctChkBkupBO);
                    check = ((Integer)list.get(0)).intValue();

                    // 要求中チェック結果・件数＞０件の場合
                    if (check > 0) {
                        // システム警報試験管理テーブル登録
                        insertSysSiken(conn, recvBO, getBO, check);
                        // 処理終了
                        return;
                    }
                }
                //CWK2-0260SI4 追加終了

                // CWK2-0084 SI4 削除開始
                // // システム警報試験管理IDをシーケンスから取得
                // long sytskId = OracleSequenceGenerator.nextLongValue(conn, "A_SYTSK_ID_SEQ");
                // CWK2-0084 SI4 削除開始

                // システム警報試験管理テーブル登録
                // CWK2-0084 SI4 修正行
                // insertSysSiken(conn, recvBO, getBO, sytskId);
                insertSysSiken(conn, recvBO, getBO, check);

                // システム警報試験電文の編集
                SystemAlarmTestReqBO sendBO = new SystemAlarmTestReqBO();

                // センタ接続装置ID
                sendBO.setCenterDivId(new CenterDivId(recvBO.getCenterDivId()));

                // 情報転送装置ID
                sendBO.setXferId(new XferId(recvBO.getXferId()));

                // 情報転送装置UA
                sendBO.setXferuaNo(new XferuaNo((short)getBO.getXferuaNo()));

                // システム警報試験管理ID
                // CWK2-0084 SI4 修正行
                // sendBO.setSytskId(new SytskId(sytskId));
                sendBO.setSytskId(new SytskId(recvBO.getSytskId()));

                // 共通ヘッダ
                sendBO.setOpcSbtCd(new OpcSbtCd(recvBO.getOpcSbtCd()));
                sendBO.setEisUserId(new EisUserId(recvBO.getUserId()));
                sendBO.setPersonalUserId(new EisUserId(recvBO.getPersonalUserId()));
                sendBO.setPersonalUserName(new UserName(recvBO.getPersonalUserName()));
                sendBO.setCompanyNm(new CompanyNm(recvBO.getCompanyNm()));
                sendBO.setBusyoNm(new BusyoNm(recvBO.getBusyoNm()));
                sendBO.setTermId(new TermId(recvBO.getTermId()));
                sendBO.setUserKbnCd(new UserKbnCd(recvBO.getUserKbnCd()));
                // 送信元機能 ID
                sendBO.setSenderFunctionId(new SenderFunctionId(FUNCTION_ID));
                // 送信元機能名
                sendBO.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));

                // 通信サーバのＩＰアドレスを取得
                String ipAdress = MediationServerResolver.resolveByCenterDivId(conn, recvBO.getCenterDivId());

                // CWK2-0150FC2 追加開始
                if (ipAdress == null) {

                    if (MHH.isDebug()) {
                        MHH.debug("通信SVのIPアドレスが取得できなかったためシステム警報試験制御要求電文を送信しません");
                    }
                    updateSysSiken(conn, recvBO, recvBO.getSytskId(), recvBO.getSikenkbCd());
                    writeWarnLogNoMediationServerIp(FUNCTION_NAME, recvBO.getUserId(), recvBO.getCenterDivId());
                } else {
                // CWK2-0150FC2 追加終了

                try {

                    // 通信サーバへ電文を送信
                    sendMessage(ipAdress, sendBO);
                    if (MHH.isDebug()) {
                        MHH.debug("システム警報試験制御要求電文(送信)[" + sendBO.toString() + "]");
                        MHH.debug("IPアドレス = " + ipAdress);
                    }
                } catch (ComwareEisConnectionException e) {

                    // 送信異常の場合、システム警報試験管理異常更新
                    // CWK2-0084 SI4 修正行
                    // updateSysSiken(conn, recvBO, sytskId, recvBO.getSikenkbCd());
                    updateSysSiken(conn, recvBO, recvBO.getSytskId(), recvBO.getSikenkbCd());

                    // 致命的エラーログ出力
                    writeFatalLogComm(FUNCTION_NAME, recvBO.getUserId(), e);
                }

                // CWK2-0150FC2 追加行
                }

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
        AbstractCsMessage req = (AbstractCsMessage) context
                        .get(ICsMessage.REQUEST_MESSAGE_KEY);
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

    /**
     * <p>[概 要] システム警報試験管理テーブルに登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param recvBO システム警報試験要求情報
     * @param getBO 簡易REID情報転送装置UA取得結果
     * @param check 要求中チェック結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    // CWK2-0084 SI4 修正開始
    // private void insertSysSiken(DBConnection conn,
    //                 SystemAlarmTestReqInfoBO recvBO,
    //                 BkupRECollectInfoGetBO getBO,
    //                 long sytskId) throws SQLException {
    private void insertSysSiken(DBConnection conn,
            SystemAlarmTestReqInfoBO recvBO,
            BkupRECollectInfoGetBO getBO, int check) throws SQLException {
    // CWK2-0084 SI4 修正終了

        InsertClause insClause = new InsertClause();
        // CWK2-0084 SI4 修正行
        // insClause.longColumn("A_SYTSK_ID").setValue(sytskId);
        insClause.longColumn("A_SYTSK_ID").setValue(recvBO.getSytskId());
        insClause.intColumn("A_SITEN_CD").setValue(recvBO.getSitenCd());
        insClause.longColumn("A_SITEN_RID").setValue(recvBO.getSitenRid());
        insClause.intColumn("A_EIGYO_CD").setValue(recvBO.getEigyoCd());
        insClause.longColumn("A_EIGYO_RID").setValue(recvBO.getEigyoRid());
        insClause.intColumn("A_SC_CD").setValue(recvBO.getScCd());
        insClause.longColumn("A_SC_RID").setValue(recvBO.getScRid());
        insClause.stringColumn("A_BILL_ID").setValue(recvBO.getBillId());
        insClause.longColumn("A_BILL_RID").setValue(recvBO.getBillRid());
        insClause.stringColumn("A_CENTER_DIV_ID").setValue(recvBO.getCenterDivId());
        insClause.stringColumn("A_XFER_ID").setValue(recvBO.getXferId());
        insClause.longColumn("A_XFER_RID").setValue(recvBO.getXferRid());
        insClause.stringColumn("A_KANNIRE_ID").setValue(getBO.getKannireId());
        insClause.intColumn("A_FLOOR_CD").setValue(recvBO.getFloorCd());
        insClause.stringColumn("A_FLOOR_NM").setValue(recvBO.getFloorNm());
        insClause.intColumn("A_SISNKAI_BI_CD").setValue(recvBO.getSisnkaiBiCd());
        insClause.longColumn("A_SISNKAI_BK_RID").setValue(recvBO.getSisnkaiBkRid());
        insClause.intColumn("A_SISNKAI_SO_CD").setValue(recvBO.getSisnkaiSoCd());
        insClause.longColumn("A_SISNKAI_SO_RID").setValue(recvBO.getSisnkaiSoRid());
        insClause.longColumn("A_SISNJGSH_CD").setValue(recvBO.getSisnjgshCd());
        insClause.longColumn("A_SISNJGSH_RID").setValue(recvBO.getSisnjgshRid());
        insClause.timestampColumn("A_SIKEN_YOKYU_DT").setValue(recvBO.getSikenYokyuDt());
        insClause.timestampColumn("A_TIME").setSysdate();
        // CWK2-0084 SI4 修正開始
//        insClause.intColumn("A_JYOTAISBT_FLG").setValue(JyotaiSbtFlgConstants.MID);
        if (check > 0) {
            insClause.intColumn("A_JYOTAISBT_FLG").setValue(JyotaiSbtFlgConstants.FIN);
        } else {
            insClause.intColumn("A_JYOTAISBT_FLG").setValue(JyotaiSbtFlgConstants.MID);
        }
        // CWK2-0084 SI4 修正終了

        //CWK2-0260SI4 修正開始
//        insClause.intColumn("A_SIKENKM_CD").setValue(SikenKMCdConstants.MJ_MN);
//        insClause.intColumn("A_SIKENKB_CD").setValue(recvBO.getSikenkbCd());
        insClause.intColumn("A_SIKENKM_CD").setValue(SikenKMCdConstants.INIT_VALUE);
        if (check > 0) {
            insClause.intColumn("A_SIKENKB_CD").setValue(SikenKBCdConstants.INIT_VALUE);
        } else {
            insClause.intColumn("A_SIKENKB_CD").setValue(recvBO.getSikenkbCd());
        }
        //CWK2-0260SI4 修正終了

        // CWK2-0084 SI4 修正開始
//        insClause.stringColumn("A_ERROR_CD").setNull();
//        insClause.timestampColumn("A_SIKEN_END_DT")
//        .setValue(new Timestamp((recvBO.getSikenYokyuDt().getTime()) + (TIMEOUT * MILISECOND)));
        if (check > 0) {
            // 要求中チェック結果・件数＞０件の場合
            insClause.stringColumn("A_ERROR_CD").setValue(ErrorCdConstants.OTHER_TERM_ACT);
            insClause.timestampColumn("A_SIKEN_END_DT")
                .setValue(new Timestamp(recvBO.getSikenYokyuDt().getTime()));
        } else {
            insClause.stringColumn("A_ERROR_CD").setNull();
            //CWK2-0131SI4 修正開始
//            insClause.timestampColumn("A_SIKEN_END_DT")
//                .setValue(new Timestamp((recvBO.getSikenYokyuDt().getTime()) + (TIMEOUT * MILISECOND)));
            long timeout = MultipurpCodeManager.getTimerProperty(conn,
                    MultipurpCodeManager.CONTROL_FUNC_GET_INTERVAL,
                    TESTRESULT_TIMEGET_CODE_PROP,
                    MultipurpCodeManager.CODE_PROP1,
                    TESTRESULT_DEFAULT_TIMEOUT);

            insClause.timestampColumn("A_SIKEN_END_DT")
                .setValue(new Timestamp((recvBO.getSikenYokyuDt().getTime()) + (timeout * MILISECOND)));
            //CWK2-0131SI4 修正終了
        }
        // CWK2-0084 SI4 修正終了
        insClause.intColumn("A_KEIHO_SMJM_FLG").setValue(recvBO.getKeihoSmjm());
        insClause.intColumn("A_KEIHO_MJM_FLG").setValue(recvBO.getKeihoMjm());
        insClause.intColumn("A_KEIHO_TEIM_FLG").setValue(recvBO.getKeihoTeim());
        insClause.intColumn("A_KEIHO_MNM_FLG").setValue(recvBO.getKeihoMnm());
        insClause.intColumn("A_KEIHO_MJB_FLG").setValue(recvBO.getKeihoMjb());
        insClause.intColumn("A_KEIHO_MNB_FLG").setValue(recvBO.getKeihoMnb());
        insClause.stringColumn("A_JISSI_KAI_NM").setValue(recvBO.getCompanyNm());
        insClause.stringColumn("A_JISSI_BUMN_NM").setValue(recvBO.getBusyoNm());
        insClause.stringColumn("A_JISSI_NM").setValue(recvBO.getPersonalUserName());
        insClause.stringColumn("A_USERKBN_NM").setValue(recvBO.getUserkbnNm());
        insClause.stringColumn("A_IP_ADDRESS").setValue(recvBO.getSenderIpAddress());
        insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        insClause.stringColumn("A_REC_UPDATE_ID").setValue(recvBO.getPersonalUserId());
        // ヒント句
        HintClause hint = new HintClause();
        hint.setComment(HINT_INS);
        // SQL発行
        SimpleSQLExecuter.insert(conn, "E_SYS_SIKEN", insClause, hint);
    }

    /**
     * <p>[概 要] システム警報試験管理テーブルを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param recvBO システム警報試験要求情報
     * @param sytskId システム警報試験管理ID
     * @param sikenkbCd 試験結果(B系)CD
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void updateSysSiken(DBConnection conn,
                    SystemAlarmTestReqInfoBO recvBO,
                    long sytskId, int sikenkbCd) throws SQLException {

        UpdateClause update = new UpdateClause();
        WhereClause where = new WhereClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_UPD);
        if (sikenkbCd == SikenKBCdConstants.NOMAL || sikenkbCd == SikenKBCdConstants.ORDER
          || sikenkbCd == SikenKBCdConstants.COMM_TROUBLE) {
            // 試験結果(B系)CDが「正常」「検出順序異常」「通信異常」の場合
            update.timestampColumn("A_SIKEN_END_DT").setSysdate();

        //CWK2-0131SI4 追加開始
        } else if (sikenkbCd == SikenKBCdConstants.OLD_BSYSTEM) {
            // 試験結果(B系)CDが「旧Ｂ系接続」の場合

            long timeout = MultipurpCodeManager.getTimerProperty(conn,
                    MultipurpCodeManager.CONTROL_FUNC_GET_INTERVAL,
                    OLDBRESULT_TIMEGET_CODE_PROP,
                    MultipurpCodeManager.CODE_PROP1,
                    OLDBRESULT_DEFAULT_TIMEOUT);

            long time1 = (recvBO.getSikenYokyuDt().getTime()) + (timeout * MILISECOND);
            long time2 = System.currentTimeMillis();

            if (time1 > time2) {
                update.timestampColumn("A_SIKEN_END_DT").setValue(new Timestamp(time1));
            } else {
                update.timestampColumn("A_SIKEN_END_DT").setSysdate();
            }
        }
        //CWK2-0131SI4 追加終了

        update.stringColumn("A_ERROR_CD").setValue(ErrorCdConstants.SERVER_RES_NONE);
        update.intColumn("A_JYOTAISBT_FLG").setValue(JyotaiSbtFlgConstants.FIN);
        update.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        update.stringColumn("A_REC_UPDATE_ID").setValue(recvBO.getPersonalUserId());
        where.longColumn("A_SYTSK_ID").equal(sytskId);
        SimpleSQLExecuter.update(conn, "E_SYS_SIKEN", update, where, hint, true);
    }

    /**
     * <p>[概 要] DB検索結果がない場合のエラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param recvBo システム警報試験要求情報
     * @param table テーブル名
     * @param key 検索キー
     */
    private static void writeDBErrorLog(SystemAlarmTestReqInfoBO recvBo, String table, String key) {
        // CWK2-0132FC2 修正行
        //ErrorLogHelper logHelper = new ErrorLogHelper();
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(recvBo.getPersonalUserId());
        logHelper.setMessageId(DB_ERR);
        logHelper.setMessageValues(new Object[] {table, key});
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 通信エラー時の致命的エラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     * @param e 致命的エラーログの出力原因となった例外
     */
    private static void writeFatalLogComm(String functionName, String userId,
                                                    ComwareEisConnectionException e) {

        // CWK2-0115FC2 修正行
        //FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(ERR_COMMUNICATION);
        logHelper.setMessageValues(new Object[]{"業務サーバ～通信サーバ"});
        logHelper.setException(e);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 通信SVのIPが取得できなかった（null）場合の警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/10/03 CWK2-0150 FC2 対応により追加。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     * @param centDivId センタ接続装置ID
     */
    private static void writeWarnLogNoMediationServerIp(String functionName, String userId, String centDivId) {

        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(NO_MEDIATIONSERVERIP);
        logHelper.setMessageValues(new Object[]{centDivId});
        logHelper.writeLog();
    }
}

/*
 * $Log: SystemAlarmTestCtrlReqAcceptBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

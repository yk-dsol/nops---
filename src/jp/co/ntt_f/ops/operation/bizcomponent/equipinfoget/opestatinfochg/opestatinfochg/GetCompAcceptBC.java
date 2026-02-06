package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.opestatinfochg;

import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.jms.JMSException;
import javax.naming.NamingException;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.TransformerException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.services.timer.AbstractSchedulerTask;
import jp.co.ntt_f.ops.base.services.timer.BusinessComponentRunner;
import jp.co.ntt_f.ops.base.services.timer.DelayScheduleIterator;
import jp.co.ntt_f.ops.base.services.timer.IScheduleIterator;
import jp.co.ntt_f.ops.base.services.timer.ITimeSpan;
import jp.co.ntt_f.ops.base.services.timer.SimpleTimeSpan;
import jp.co.ntt_f.ops.base.services.timer.TimerService;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.InsertClause;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
// v3_1-437 削除行
//import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.base.util.misc.XMLUtil;
import jp.co.ntt_f.ops.common.constants.ColorCdConstants;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.constants.GamenIdConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.JmsConnectionFactoryConstants;
import jp.co.ntt_f.ops.common.constants.JyotaiSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.KizokuFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.RekkaFlgConstants;
import jp.co.ntt_f.ops.common.constants.SotiIfCdConstants;
import jp.co.ntt_f.ops.common.constants.SotiKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.SyuFlgConstants;
import jp.co.ntt_f.ops.common.constants.TikiTansiSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.UnitGetMethodCdConstants;
import jp.co.ntt_f.ops.common.constants.UnitGetTypeCdConstants;
import jp.co.ntt_f.ops.common.constants.UnitSuSyutkFlgConstants;
import jp.co.ntt_f.ops.common.constants.UnitSyutkFlgConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.common.util.db.SimpleSQLExecuterUtil;
import jp.co.ntt_f.ops.message.eis.node.OpeStatEndInfoBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.common.FunctionIdConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.common.OpeChgUtil;
import jp.co.ntt_f.ops.operation.common.util.misc.XmlChgUtil;
import jp.co.ntt_f.ops.operation.mdb.equipinfoget.opestatinfochg.battmeasinfoget.BattMeasInfoGetCompBO;
import jp.co.ntt_f.ops.operation.mdb.equipinfoget.opestatinfochg.losttestinfoget.LostTestInfoGetCompBO;
import jp.co.ntt_f.ops.operation.mdb.equipinfoget.opestatinfochg.unittotal.UnitTotalCompBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

import org.w3c.dom.Attr;
import org.w3c.dom.Document;
import org.w3c.dom.Element;


/**
 * <p>[概 要] 取得完了受付処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 取得完了受付処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6 1.6.0, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/12/20 CWK2-0380 PT 対応</p>
 * <p>[履 歴] 2006/01/13 CWK2-0293 PT 対応</p>
 * <p>[履 歴] 2006/02/17 CWK2-0387 SI2 対応</p>
 * <p>[履 歴] 2006/03/31 CWK2-0063 SI4 対応</p>
 * <p>[履 歴] 2006/04/14 CWK2-0284 PT 対応</p>
 * <p>[履 歴] 2006/05/11 CWK2-0115 FC 対応</p>
 * <p>[履 歴] 2006/05/26 CWK2-0033 PT2 対応</p>
 * <p>[履 歴] 2006/06/07 CWK2-0011 PT2 対応</p>
 * <p>[履 歴] 2006/07/18 CWK2-0025 PT3 対応</p>
 * <p>[履 歴] 2006/09/07 CWK2-0153 MA 対応</p>
 * <p>[履 歴] 2006/09/14 CWK2-0146 MA 対応</p>
 * <p>[履 歴] 2006/09/22 CWK2-0172 MA 対応</p>
 * <p>[履 歴] 2007/01/12 v2_2-51 変更</p>
 * <p>[履 歴] 2007/02/26 CW22-0043 SI 修正</p>
 * <p>[履 歴] 2007/11/16 v3_1-52, v3_1-473 変更</p>
 * <p>[履 歴] 2008/01/25 CW31-0043 SI 修正</p>
 * <p>[履 歴] 2008/02/18 故障管理ID:0000442 対応</p>
 * <p>[履 歴] 2012/01/10 故障管理ID:0001380 対応</p>
 * <p>[履 歴] 2013/08/13 故障管理ID:0001668 対応</p>
 * <p>Copyright(c) 2005,2013 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 * @author 2006/02/17 山中 泉 CWK2-0387 SI2 バグ修正
 * @author 2006/03/31 藤本 薫 CWK2-0063 SI4 バグ修正
 * @author 2006/04/14 藤本 薫 CWK2-0284 PT バグ修正
 * @author 2006/05/11 野崎 啓史 CWK2-0115 FC 故障対応
 * @author 2006/05/26 伊藤 正顕 CWK2-0033 PT2 故障改修
 * @author 2006/06/07 野崎 啓史 CWK2-0011 PT2 故障対応
 * @author 2006/07/18 野崎 啓史 CWK2-0025 PT3 故障対応
 * @author 2006/09/07 野崎 啓史 CWK2-0153 MA 故障対応
 * @author 2006/09/14 野崎 啓史 CWK2-0146 MA 故障対応
 * @author 2006/09/22 野崎 啓史 CWK2-0172 MA 故障対応
 * @author 2007/01/12 野崎 啓史 v2_2-51 変更
 * @author 2007/02/26 野崎 啓史 CW22-0043 SI 修正
 * @author 2007/11/16 野崎 啓史 v3_1-52, v3_1-437 変更
 * @author 2008/01/25 野崎 啓史 CW31-0043 SI 修正
 * @author 2008/02/18 原口 雅則 故障管理ID:0000442 故障対応
 * @author 2012/01/10 渋谷 克則 故障管理ID:0001380 故障対応
 * @author 2013/08/13 水野 陽一 故障管理ID:0001668 故障対応
 */
public class GetCompAcceptBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GetCompAcceptBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行処理名です。
     */
    private static final String FUNCTION_NAME = "取得完了受付処理";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "C0501";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(GetCompAcceptBC.class);

    /**
     * プログラム名です。
     */
    private static final String PGNAME = "GetCompAcceptBC";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment(PGNAME);

    /**
     * ヒント句 (UPDATE) です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHintComment(PGNAME);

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
    private static final String ERR_DB = "LZ00108";

    /**
     * 全角スペースです。
     */
    private static final String SPACE_ZEN = "　";

    /**
     * 半角スペースです。
     */
    private static final String SPACE_HAN = " ";

    /**
     * 「？」全角3文字です。
     */
    private static final String QUESTION_ZEN_3 = "？？？";

    /**
     * 「？」全角15文字です。
     */
    private static final String QUESTION_ZEN_15 = "？？？？？？？？？？？？？？？";

    /**
     * コード値(運転状態スケジュール実行間隔コード)です。
     */
    private static final String CODE_PROP = "0";

    // v3_1-437 削除開始
    ///**
    // * ユニット集計からの要求を表します。
    // */
    //private static final int UNIT_FLG = 1;

    ///**
    // * 劣化試験情報取得からの要求を表します。
    // */
    //private static final int LOST_FLG = 2;

    ///**
    // * ユニット集計の画面IDです。
    // */
    //private static final String UNIT_GAMEN = "C050200000000";

    ///**
    // * 劣化試験情報取得の画面IDです。
    // */
    //private static final String LOST_GAMEN = "C050300000000";
    // v3_1-437 削除終了

    /**
     * 運転状態スケジュール実行間隔コード：実行間隔のデフォルト値です。
     */
    private static final int DEFAULT_EXEC_INTERVAL = 60;

    // 故障管理ID:0001668 追加開始
    /**
     * 開始終了ワード待ちステータスの「初期状態」のステータスです。
     */
    private static final int INIT = 0;

    /**
     * 開始終了ワード待ちステータスの「開始ワード①待ち」のステータスです。
     */
    private static final int WAITING_START_WORD_1 = 1;

    /**
     * 開始終了ワード待ちステータスの「開始ワード②待ち」のステータスです。
     */
    private static final int WAITING_START_WORD_2 = 2;

    /**
     * 開始終了ワード待ちステータスの「終了ワード待ち」のステータスです。
     */
    private static final int WAITING_END_WORD = 3;

    /**
     * 開始終了ワード待ちステータスの「終了ワード後」のステータスです。
     */
    private static final int ENDED = 4;

    /**
     * 開始終了ワード待ちステータスです。
     */
    private int rekkaStartEndWordStat = INIT;

    /**
     * 汎用コードマスタの開始ワード①を保持する変数です。
     */
    private int startWord1InfoNum = NullValueConstants.INT_NULL;

    /**
     * 汎用コードマスタの開始ワード②を保持する変数です。
     */
    private int startWord2InfoNum = NullValueConstants.INT_NULL;

    /**
     * 汎用コードマスタの終了ワードを保持する変数です。
     */
    private int endWordInfoNum = NullValueConstants.INT_NULL;

    // 故障管理ID:0001668 追加終了

    // v3_1-437 追加開始
    /**
     * 蓄電池計測情報リストです。
     */
    private ArrayList battList = new ArrayList();
    // v3_1-437 追加終了

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public GetCompAcceptBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public GetCompAcceptBC(BusinessComponentContext context) {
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
    protected void init(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {
        AbstractNodeMessage req = (AbstractNodeMessage) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(INFO_START);
        infoLogHelper.setMessageValues(new Object[]
            {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] 取得完了受付処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 取得完了受付処理に失敗した場合
     * @throws EscapeBusinessComponentException 取得完了受付処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {
        // 運転状態終了情報電文取得
        OpeStatEndInfoBO recvBo = (OpeStatEndInfoBO) context.get(IEisMessage.RECEIVED_MESSAGE_KEY);
        try {
            // DBコネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // v3_1-437 追加開始
            // 東西OPC種別CDです
            int opc = recvBo.getOpcSbtCd().getValue();
            // 運転状態グループID
            long untngId = recvBo.getUntngId().getValue();
            // IPアドレス
            String ipAddress = recvBo.getSenderIpAddress().toString();
            // 監視装置ID
            String sotiId = null;
            // ゾーン番号
            String zone = null;
            // v3_1-437 追加終了
            // 故障管理ID:0001668追加行
            // 前レコードの監視装置ID
            String zenSotiId = "";

            // 運転状態IDがnullの場合
            if (recvBo.getUntnId().getValue() == NullValueConstants.LONG_NULL) {
                // v3_1-437 変更開始
                //// ユニット集計又は劣化試験要求の場合、異常系の処理を行う
                //int checkFlg = checkUnitLost(conn, recvBo.getUntngId().getValue());
                //if (checkFlg != 0) {
                //    // ユニット集計の場合
                //    if (checkFlg == UNIT_FLG) {
                //        // ユニット集計完了編集
                //        UnitTotalCompBO unitTotalCompBo = new UnitTotalCompBO();
                //        unitTotalCompBo.setOpcSbtCd(recvBo.getOpcSbtCd().getValue());
                //        unitTotalCompBo.setSenderFunctionId(FUNCTION_ID);
                //        unitTotalCompBo.setSenderFunctionName(FUNCTION_NAME);
                //        unitTotalCompBo.setUntngId(recvBo.getUntngId().getValue());
                //        // ユニット集計完了受付処理へユニット集計完了を送信
                //        sendJmsQueueMessage(JmsConnectionFactoryConstants.JMS_CONNECTION_FACTORY,
                //                            UnitTotalCompBO.QUEUE, unitTotalCompBo);
                //        // 処理を終了
                //        return;
                //    }
                //    // 劣化試験情報取得の場合
                //    if (checkFlg == LOST_FLG) {
                //        // 劣化試験情報取得完了編集
                //        LostTestInfoGetCompBO lostBo = new LostTestInfoGetCompBO();
                //        lostBo.setOpcSbtCd(recvBo.getOpcSbtCd().getValue());
                //        lostBo.setSenderFunctionId(FUNCTION_ID);
                //        lostBo.setSenderFunctionName(FUNCTION_NAME);
                //        lostBo.setUntngId(recvBo.getUntngId().getValue());
                //        // 劣化試験情報取得完了受付処理へ劣化試験情報取得完了電文を送信
                //        sendJmsQueueMessage(JmsConnectionFactoryConstants.JMS_CONNECTION_FACTORY,
                //                        LostTestInfoGetCompBO.QUEUE, lostBo);
                //        // 処理を終了
                //        return;
                //    }
                String reqFunction = OpeChgUtil.getReqGamenId(conn, untngId);
                if (reqFunction != null) {
                    // ユニット集計、劣化試験情報取得、蓄電池計測情報取得からの要求の場合
                    sendGetCompMessage(opc, untngId, reqFunction, null, ErrorCdConstants.ABNORMAL, ipAddress);
                // v3_1-437 変更終了
                } else {
                    // ユニット集計、劣化試験情報取得、蓄電池計測情報取得からの要求以外の場合
                    // 汎用コードマスタより運転状態スケジュール実行間隔時間（秒）を取得
                    int actInterval = MultipurpCodeManager.getTimerProperty(conn,
                                    MultipurpCodeManager.OPERAION_SCHEDULE_INTERVAL,
                                    CODE_PROP, MultipurpCodeManager.CODE_PROP1, DEFAULT_EXEC_INTERVAL);
                    // 次回起動対象のスケジュールを取得
                    // 運転状態グループID取得
                    Iterator opeStatGroupIdIt = opeStatGroupIdGet(conn, recvBo);
                    if (!opeStatGroupIdIt.hasNext()) {
                        // 処理を終了する。
                        return;
                    }
                    // 運転状態グループID取得結果
                    OpeStatGroupIdGetBO groupIdGetRow = (OpeStatGroupIdGetBO) opeStatGroupIdIt.next();

                    // タイマ開始要求編集
                    String taskId = tiemrStartReq(conn, recvBo, groupIdGetRow, actInterval);
                    // 取得したタスクIDを運転状態グループへ設定
                    untengroupUpd2(conn, groupIdGetRow, taskId);
                }
                return;
            }

            // 故障管理ID:0001380 追加開始
            // ユニット数更新対象監視装置レコード排他
            lockUnitupdateSoti(conn, recvBo.getUntngId().getValue(), recvBo.getClockInfo().toDBValue());
            // 運転状態レコード排他
            lockOpeStat(conn, recvBo.getUntngId().getValue());
            // 故障管理ID:0001380 追加終了
            // 運転状態削除
            deleteOpeStat(conn, recvBo.getUntngId().getValue(), recvBo.getClockInfo().toDBValue());

            // 運転状態IDより運転状態情報を検索する
            boolean check = ope1Check(conn, recvBo.getUntnId().getValue());

            // 運転状態情報が取得できない場合は500ミリ秒スリープ
            if (!check) {

                if (MHH.isDebug()) {
                    MHH.debug("1回目のスリープ");
                }
                Thread.sleep(500);

                for (int count = 2; count < 5; count++) {

                    // 運転状態IDより運転状態情報1を検索する
                    check = ope1Check(conn, recvBo.getUntnId().getValue());

                    if (check) {
                        //運転状態情報が取得できたので処理を抜ける
                        break;
                    }

                    if (count == 4) {
                        // v3_1-437 変更開始
                        //int checkFlg = checkUnitLost(conn, recvBo.getUntngId().getValue());
                        //// ユニット集計の場合
                        //if (checkFlg == UNIT_FLG) {
                        //    // ユニット集計完了編集
                        //    UnitTotalCompBO unitTotalCompBo = new UnitTotalCompBO();
                        //    unitTotalCompBo.setOpcSbtCd(recvBo.getOpcSbtCd().getValue());
                        //    unitTotalCompBo.setSenderFunctionId(FUNCTION_ID);
                        //    unitTotalCompBo.setSenderFunctionName(FUNCTION_NAME);
                        //    unitTotalCompBo.setUntngId(recvBo.getUntngId().getValue());
                        //    // ユニット集計完了受付処理へユニット集計完了を送信
                        //    sendJmsQueueMessage(JmsConnectionFactoryConstants.JMS_CONNECTION_FACTORY,
                        //                        UnitTotalCompBO.QUEUE, unitTotalCompBo);
                        //// 劣化試験情報取得の場合
                        //} else if (checkFlg == LOST_FLG) {
                        //    // 劣化試験情報取得完了編集
                        //    LostTestInfoGetCompBO lostBo = new LostTestInfoGetCompBO();
                        //    lostBo.setOpcSbtCd(recvBo.getOpcSbtCd().getValue());
                        //    lostBo.setSenderFunctionId(FUNCTION_ID);
                        //    lostBo.setSenderFunctionName(FUNCTION_NAME);
                        //    lostBo.setUntngId(recvBo.getUntngId().getValue());
                        //    // 劣化試験情報取得完了受付処理へ劣化試験情報取得完了電文を送信
                        //    sendJmsQueueMessage(JmsConnectionFactoryConstants.JMS_CONNECTION_FACTORY,
                        //                    LostTestInfoGetCompBO.QUEUE, lostBo);
                        //}
                        String reqFunction = OpeChgUtil.getReqGamenId(conn, untngId);
                        if (reqFunction != null) {
                            sendGetCompMessage(opc, untngId, reqFunction, null, ErrorCdConstants.ABNORMAL, ipAddress);
                        }
                        // v3_1-437 変更終了

                        // ４回目も取得できなかったので、処理を終了する。
                        // 処理を終了する。
                        return;
                    }

                    if (MHH.isDebug()) {
                        MHH.debug(count + "回目のスリープ");
                    }
                    Thread.sleep(500);
                }
            }

            // 運転状態情報1取得
            OpeStatInfo1GetBO paramBo = new OpeStatInfo1GetBO();
            paramBo.setUntngId(recvBo.getUntngId().getValue());
            // v3_1-437 変更開始
            //OpeStatInfo1GetDAO dao = new OpeStatInfo1GetDAO(recvBo.getUserId());
            //Collection result = null;
            //result = dao.select(conn, paramBo);
            //Iterator it = result.iterator();
            Iterator it = new OpeStatInfo1GetDAO(recvBo.getUserId()).select(conn, paramBo).iterator();
            // v3_1-437 変更終了
            if (!it.hasNext()) {
                // 対象データがない場合は処理終了
                if (MHH.isDebug()) {
                    MHH.debug("運転状態情報1取得対象データなし");
                }
                return;
            }
            int unitSyutkFlg = NullValueConstants.INT_NULL; // ユニット取得対象判定フラグ
            int rekkaFlg = NullValueConstants.INT_NULL; // 劣化判定フラグ
            int sotiIfCd = NullValueConstants.INT_NULL; // 設備I/F種別
            String errorCd = null; // エラーCD

            UnitNumGetBC unitBc = new UnitNumGetBC(context); //ユニット数取得処理
            LostJudgeOpeStatGetBC lostBc = new LostJudgeOpeStatGetBC(context); //劣化判定運転状態取得処理

            // v3_1-437 追加開始
            // 要求元がユニット集計、劣化判定取得、蓄電池計測情報取得の場合、画面IDを取得します
            String reqGamenId = OpeChgUtil.getReqGamenId(conn, untngId);
            if (MHH.isDebug()) {
                MHH.debug("要求元機能画面ID: " + reqGamenId);
            }
            // v3_1-437 追加終了

            while (it.hasNext()) {
                // 運転状態情報1取得結果
                OpeStatInfo1GetBO row = (OpeStatInfo1GetBO) it.next();

                if (MHH.isDebug()) {
                    MHH.debug("運転状態情報１取得結果：" + row.toString());
                }

                // 子装置（装置番号が未設定･00以外）の場合
                if (row.getSouchiNo() != null && !(row.getSouchiNo().equals("00"))) {

                    // 子装置ID取得
                    ChildEquipIdGetBO childBo = new ChildEquipIdGetBO();
                    childBo.setSotiId(row.getSotiId());
                    childBo.setSouchiNo(row.getSouchiNo());
                    ChildEquipIdGetDAO childDao = new ChildEquipIdGetDAO(recvBo.getUserId());
                    Iterator childIt = childDao.select(conn, childBo).iterator();
                    if (childIt.hasNext()) {
                        // 子装置ID取得結果
                        ChildEquipIdGetBO childRow = (ChildEquipIdGetBO) childIt.next();
                        row.setSotiId(childRow.getSotiId());
                        row.setSotNm1(childRow.getSotNm1());
                        row.setSotNm2(childRow.getSotNm2());
                        row.setGoki(childRow.getGoki());
                        row.setKsouchiRid(childRow.getKsouchiRid());
                    } else {
                        // 子装置情報が取得できなかった場合
                        row.setSotiId(null);
                        row.setSotNm1(QUESTION_ZEN_15);
                        row.setSotNm2(null);
                        row.setGoki(0);
                        row.setKsouchiRid(0);
                    }

                    if (MHH.isDebug()) {
                        MHH.debug("子装置ID取得結果：" + row.toString());
                    }
                }
                // v3_1-437 追加開始
                // 監視装置IDと処理番号（ゾーン番号）
                // 変更された場合は上書き 最終レコードの情報を保持する
                sotiId = row.getSotiId();
                zone = row.getShoriNo();
                // v3_1-437 追加終了

                // エラーCDを取得
                errorCd = row.getErrorCd();
                // 運転状態情報１に設定が有る場合
                if (row.getOpe1() != null) {

                    sotiIfCd = row.getSotiIfCd(); // 設備I/F種別
                    // 試験･診断グループ情報取得
                    TestCheckGroupInfoGetBO testCheckRow = testCheckGroupInfoGet(conn, row);
                    unitSyutkFlg = testCheckRow.getUnitSyutkFlg();
                    // v3_1-52 変更開始
                    //if (rekkaFlg != RekkaFlgConstants.FLAG_ON
                    //        && (row.getSouchiNo() == null || "00".equals(row.getSouchiNo()))) {
                    //    // 親装置の劣化判定フラグを設定
                    //    rekkaFlg = testCheckRow.getRekkaFlg();
                    //}
                    if (rekkaFlg == NullValueConstants.INT_NULL
                            && (row.getSouchiNo() == null || "00".equals(row.getSouchiNo()))) {
                        // CW31-0043 SI 修正開始
                        //if (testCheckRow.getRekkaFlg() == RekkaFlgConstants.FLAG_OFF
                        //        || OpeChgUtil.isRekkaTesting(conn, sotiId, row.getTime(),
                        //                FUNCTION_NAME, recvBo.getUserId())) {
                        //    // 親装置の劣化判定フラグがOFFまたは劣化判定試験中の場合は劣化判定編集を行わない
                        //    rekkaFlg = RekkaFlgConstants.FLAG_OFF;
                        //    lostBc = null;
                        //} else {
                        //    // 親装置の劣化判定フラグがON
                        //    rekkaFlg = RekkaFlgConstants.FLAG_ON;
                        //}
                        // 親装置の劣化判定フラグを設定
                        rekkaFlg = testCheckRow.getRekkaFlg();
                        if (rekkaFlg == RekkaFlgConstants.FLAG_ON
                                && OpeChgUtil.isRekkaTesting(conn, sotiId, row.getTime(),
                                        FUNCTION_NAME, recvBo.getUserId())) {
                            // 劣化判定試験警報が発生していた場合は劣化判定編集を行わない
                            lostBc = null;
                        }
                        // CW31-0043 SI 修正終了
                    }
                    // v3_1-52 変更終了

                    // 故障管理ID:0001668 追加開始
                    // 前レコードの監視装置IDと現レコードの監視装置IDが異なる場合
                    if (zenSotiId != null && !sotiId.equals(zenSotiId)) {
                        if (MHH.isDebug()) {
                            MHH.debug("前レコードの監視装置ID = [" + zenSotiId + "], "
                                    + "現レコードの監視装置ID = [" + sotiId + "]");
                        }

                        // 開始終了ワード待ちステータスを「初期状態」で初期化する。
                        rekkaStartEndWordStat = INIT;
                        // 蓄電池放電回路試験用開始・終了ワードを初期化する
                        startWord1InfoNum = NullValueConstants.INT_NULL;
                        startWord2InfoNum = NullValueConstants.INT_NULL;
                        endWordInfoNum = NullValueConstants.INT_NULL;

                        // 試験項目En・劣化判定フラグが対象の場合
                        if (rekkaFlg == RekkaFlgConstants.FLAG_ON) {
                            int sindanGrpCd = row.getSindangrpCd();
                            Iterator sindanGrpCdIt = null;

                            // 汎用コードマスタから診断設備グループCDを条件に蓄電池放電回路試験用開始・終了ワードを取得する。
                            sindanGrpCdIt = MultipurpCodeManager.getMultipurpCodeIt(conn,
                                    MultipurpCodeManager.BATT_START_END_WORD, String.valueOf(sindanGrpCd));

                            // 蓄電池放電回路試験判定対象の診断設備グループCDの場合
                            if (sindanGrpCdIt != null) {
                                // 開始終了ワード待ちステータスを「開始ワード①待ち」に更新する。
                                rekkaStartEndWordStat = WAITING_START_WORD_1;

                                Map multCodeRekkaStartEndWord = (HashMap)sindanGrpCdIt.next();
                                // 汎用コードマスタから取得した情報番号(開始ワード①)
                                startWord1InfoNum = Integer.parseInt(
                                        (String) multCodeRekkaStartEndWord.get(MultipurpCodeManager.CODE_PROP1));
                                // 汎用コードマスタから取得した情報番号(開始ワード②)
                                startWord2InfoNum = Integer.parseInt(
                                        (String) multCodeRekkaStartEndWord.get(MultipurpCodeManager.CODE_PROP2));
                                // 汎用コードマスタから取得した情報番号(終了ワード)
                                endWordInfoNum = Integer.parseInt(
                                        (String) multCodeRekkaStartEndWord.get(MultipurpCodeManager.CODE_PROP3));

                                if (MHH.isDebug()) {
                                    MHH.debug("診断設備グループCD = [" + sindanGrpCd + "], "
                                            + "コード属性１【開始ワード①】 = [" + startWord1InfoNum + "], "
                                            + "コード属性２【開始ワード②】 = [" + startWord2InfoNum + "], "
                                            + "コード属性３【終了ワード】 = [" + endWordInfoNum + "]");
                                }
                            }
                        }
                        // 前レコードの監視装置IDに今回の監視装置IDを入れる
                        zenSotiId = sotiId;
                    }
                    // 故障管理ID:0001668 追加終了

                    // 運転状態情報１を形式ごとにリストにして取得
                    List list = XmlChgUtil.getFormatList(row.getOpe1(), FUNCTION_NAME, recvBo.getUserId());
                    // ドキュメント生成
                    Document doc = XMLUtil.createDocument();
                    Element root = doc.createElement("OperationInf");
                    for (int i = 0; i < list.size(); i++) {
                        String ope1 = list.get(i).toString();
                        // 運転状態情報編集
                        root = formatXML(context, conn, ope1, row, testCheckRow, doc,
                                         root, unitBc, lostBc);
                    }
                    //ドキュメントにルート追加
                    doc.appendChild(root);
                    // 文字列として出力
                    String ope2 = XMLUtil.toString(doc);
                    // 運転状態更新
                    opeStatUpd(conn, row, ope2);
                }
            }
            // v3_1-437 追加開始
            if (GamenIdConstants.BATT_GAMEN.equals(reqGamenId)) {
                MHH.debug(battList.toString());
                BatteryInfoGetBC battBc = new BatteryInfoGetBC(context);
                for (int i = 0; i < battList.size(); i++) {
                    context.put(BatteryInfoGetBO.PARAM_KEY, battList.get(i));
                    battBc.action();
                }
            }
            // v3_1-437 追加終了
            // v3_1-437 削除開始
            //// ユニット、劣化試験チェック
            //int checkFlg = checkUnitLost(conn, recvBo.getUntngId().getValue());
            // v3_1-437 削除終了

            // 運転状態スケジュール更新･要求管理更新
            // 運転状態・エラーCDが"正常"の場合
            if (errorCd.equals(ErrorCdConstants.NORMAL)) {
                // 運転状態更新
                opeUpd(conn, recvBo);
            }

            // 運転状態グループ更新
            untengroupUpd1(conn, recvBo);
            // 要求管理更新
            requestUpd(conn, recvBo);

            // 故障管理ID:0000442 追加開始
            // 定時起動の要求の存在チェック
            boolean isExistsFlg = checkExistsRequest(conn, recvBo.getSotiId().getValue());
            if (MHH.isDebug()) {
                MHH.debug("定時起動要求 = " + isExistsFlg);
                MHH.debug("エラーCD = " + errorCd);
            }
            // 故障管理ID:0000442 追加終了

            // 故障管理ID:0000442 修正開始
            //// 設備I/F種別がSNMP装置以外
            //// 且つ エラーCDが"該当装置なし","該当REなし","装置無応答"でない場合
            // 設備I/F種別がSNMP装置以外
            // 且つ 定時起動の要求有り
            // または エラーCDが"該当装置なし","該当REなし","装置無応答"でない場合
            //if (sotiIfCd != SotiIfCdConstants.SNMP
            //        && !errorCd.equals(ErrorCdConstants.SOTI_NONE)
            //        && !errorCd.equals(ErrorCdConstants.RE_NONE)
            //        && !errorCd.equals(ErrorCdConstants.SOTI_RES_NONE)) {
            if ((sotiIfCd != SotiIfCdConstants.SNMP)
                && (isExistsFlg
                    || (!errorCd.equals(ErrorCdConstants.SOTI_NONE)
                     && !errorCd.equals(ErrorCdConstants.RE_NONE)
                     && !errorCd.equals(ErrorCdConstants.SOTI_RES_NONE)))) {

                if (MHH.isDebug()) {
                    MHH.debug("スケジューリング開始");
                }
            // 故障管理ID:0000442 修正終了

                // 汎用コードマスタより運転状態スケジュール実行間隔時間（秒）を取得
                int actInterval = MultipurpCodeManager.getTimerProperty(conn,
                                MultipurpCodeManager.OPERAION_SCHEDULE_INTERVAL,
                                CODE_PROP, MultipurpCodeManager.CODE_PROP1, DEFAULT_EXEC_INTERVAL);
                // 次回起動対象のスケジュールを取得
                // 運転状態グループID取得
                Iterator opeStatGroupIdIt = opeStatGroupIdGet(conn, recvBo);
                if (!opeStatGroupIdIt.hasNext()) {
                    // 処理を終了する。
                    return;
                }
                // 運転状態グループID取得結果
                OpeStatGroupIdGetBO groupIdGetRow = (OpeStatGroupIdGetBO) opeStatGroupIdIt.next();

                // タイマ開始要求編集
                String taskId = tiemrStartReq(conn, recvBo, groupIdGetRow, actInterval);
                // 取得したタスクIDを運転状態グループへ設定
                untengroupUpd2(conn, groupIdGetRow, taskId);
            }

            // v3_1-437 変更開始
            //// ユニット集計又は劣化試験情報取得からの要求で
            //// 且つ 運転状態・エラーCD="要求数オーバー","業務規制中","シリアルRE規制中"の場合
            //if (checkFlg != 0
            //    && (errorCd.equals(ErrorCdConstants.REQ_OVER)
            //        || errorCd.equals(ErrorCdConstants.BIZ_RGLT)
            //        || errorCd.equals(ErrorCdConstants.SERIAL_RE_RGLT))) {
            //    // 処理を終了する。
            //    return;
            //}
            //// ユニット集計又は劣化試験情報取得からの要求で
            //// 且つ 運転状態・エラーCD＝"異常"の場合
            //if (checkFlg != 0 && !errorCd.equals(ErrorCdConstants.NORMAL)) {
            //    // ユニット集計の場合
            //    if (checkFlg == UNIT_FLG) {
            //        // ユニット集計完了編集
            //        UnitTotalCompBO unitTotalCompBo = new UnitTotalCompBO();
            //        unitTotalCompBo.setOpcSbtCd(recvBo.getOpcSbtCd().getValue());
            //        unitTotalCompBo.setSenderFunctionId(FUNCTION_ID);
            //        unitTotalCompBo.setSenderFunctionName(FUNCTION_NAME);
            //        unitTotalCompBo.setUntngId(recvBo.getUntngId().getValue());
            //        // ユニット集計完了受付処理へユニット集計完了を送信
            //        sendJmsQueueMessage(JmsConnectionFactoryConstants.JMS_CONNECTION_FACTORY,
            //                            UnitTotalCompBO.QUEUE, unitTotalCompBo);
            //        // 処理を終了
            //        return;
            //    }
            //    // 劣化試験情報取得の場合
            //    if (checkFlg == LOST_FLG) {
            //        // 劣化試験情報取得完了編集
            //        LostTestInfoGetCompBO lostBo = new LostTestInfoGetCompBO();
            //        lostBo.setOpcSbtCd(recvBo.getOpcSbtCd().getValue());
            //        lostBo.setSenderFunctionId(FUNCTION_ID);
            //        lostBo.setSenderFunctionName(FUNCTION_NAME);
            //        lostBo.setUntngId(recvBo.getUntngId().getValue());
            //        // 劣化試験情報取得完了受付処理へ劣化試験情報取得完了電文を送信
            //        sendJmsQueueMessage(JmsConnectionFactoryConstants.JMS_CONNECTION_FACTORY,
            //                        LostTestInfoGetCompBO.QUEUE, lostBo);
            //        // 処理を終了
            //        return;
            //    }
            //}
            if (reqGamenId != null && !errorCd.equals(ErrorCdConstants.NORMAL)) {
                // ユニット集計、劣化試験情報取得、蓄電池計測情報取得からの要求 且つ 運転状態・エラーCD＝異常
                if (MHH.isDebug()) {
                    MHH.debug("運転状態・エラーCD = " + errorCd);
                }
                // 運転状態・エラーCD="要求数オーバー","業務規制中","シリアルRE規制中"以外は完了電文送信
                if (!(errorCd.equals(ErrorCdConstants.REQ_OVER)
                        || errorCd.equals(ErrorCdConstants.BIZ_RGLT)
                        || errorCd.equals(ErrorCdConstants.SERIAL_RE_RGLT))) {
                    sendGetCompMessage(opc, untngId, reqGamenId, null, ErrorCdConstants.ABNORMAL, ipAddress);
                }
                return;
            }
            // v3_1-437 変更終了

            // ユニット取得対象判定フラグが"対象"の場合
            if (unitSyutkFlg == UnitSyutkFlgConstants.FLAG_ON) {
                // ユニット数取得処理からユニット数を取得
                UnitNumBO unitNumBO = (UnitNumBO) context.get(UnitNumBO.PARAM_KEY);
                // ユニット数取得電文が返らない場合は処理を飛ばす
                if (unitNumBO != null) {

                    int unitSu = unitNumBO.getUnitSu();
                    if (unitSu != getUnitSu(conn, recvBo.getSotiId().getValue())) {
                        // 対象監視装置のユニット数と異なる場合
                        // 監視装置編集
                        sotiEdit(conn, recvBo, unitSu);
                    }
                }
                // v3_1-437 変更開始
                //// ユニット集計完了編集
                //UnitTotalCompBO unitTotalCompBo = new UnitTotalCompBO();
                //unitTotalCompBo.setOpcSbtCd(recvBo.getOpcSbtCd().getValue());
                //unitTotalCompBo.setSenderFunctionId(FUNCTION_ID);
                //unitTotalCompBo.setSenderFunctionName(FUNCTION_NAME);
                //unitTotalCompBo.setUntngId(recvBo.getUntngId().getValue());
                //// ユニット集計完了受付処理へユニット収益完了電文を送信
                //sendJmsQueueMessage(JmsConnectionFactoryConstants.JMS_CONNECTION_FACTORY,
                //                    UnitTotalCompBO.QUEUE, unitTotalCompBo);
                sendGetCompMessage(opc, untngId, GamenIdConstants.UNIT_GAMEN, null, null, ipAddress);
                // v3_1-437 変更終了

            }

            // 劣化判定フラグが"対象"の場合
            if (rekkaFlg == RekkaFlgConstants.FLAG_ON) {

                // 劣化判定運転状態取得処理から自動劣化判定運転状態登録情報を取得
                AutoLostEntryInfoBO lostEntryBo = (AutoLostEntryInfoBO) context.get(AutoLostEntryInfoBO.PARAM_KEY);
                // 自動劣化判定運転状態登録情報がNULLの場合は処理を飛ばす
                if (lostEntryBo != null) {
                    // 自動劣化判定運転状態登録
                    autoLostJudgeOpeStatEntry(conn, lostEntryBo);
                }

                // v3_1-437 変更開始
                //// 劣化試験情報取得完了編集
                //LostTestInfoGetCompBO lostBo = new LostTestInfoGetCompBO();
                //lostBo.setOpcSbtCd(recvBo.getOpcSbtCd().getValue());
                //lostBo.setSenderFunctionId(FUNCTION_ID);
                //lostBo.setSenderFunctionName(FUNCTION_NAME);
                //lostBo.setUntngId(recvBo.getUntngId().getValue());
                //// 劣化試験情報取得完了受付処理へ劣化試験情報取得完了電文を送信
                //sendJmsQueueMessage(JmsConnectionFactoryConstants.JMS_CONNECTION_FACTORY,
                //                    LostTestInfoGetCompBO.QUEUE, lostBo);
                sendGetCompMessage(opc, untngId, GamenIdConstants.LOST_GAMEN, null, null, ipAddress);
                // v3_1-437 変更終了
            }

            // v3_1-437 追加開始
            // 蓄電池計測情報取得からの要求の場合
            if (GamenIdConstants.BATT_GAMEN.equals(reqGamenId)) {

                // 蓄電池放電チェックを行う
                if (OpeChgUtil.isKeihoGenerating(conn, sotiId, TikiTansiSbtCdConstants.VOLT_STOP,
                        null, FUNCTION_NAME, recvBo.getUserId())) {
                    errorCd = ErrorCdConstants.ABNORMAL;
                } else {
                    // 蓄電池計測情報登録処理
                    HashMap battIdxEntMap = (HashMap)context.get(BattInfoIdxEntryBO.MAP_KEY);
                    batteryInfoEntry(conn, battIdxEntMap);
                    if (OpeChgUtil.ZONE24.equals(zone)) {
                        // 受信した蓄電池計測情報が24ゾーン目の場合、取得状態を収集完了に更新
                        updateBattInfoIdx(conn, sotiId);
                    }
                }
                // 蓄電池計測情報取得完了送信
                sendGetCompMessage(opc, untngId, reqGamenId, zone, errorCd, ipAddress);
            }
            // v3_1-437 追加終了

            // 処理終了
            return;

        } catch (SQLException e) {
            // データベースアクセスエラー
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (ParserConfigurationException e) {
            // DocumentBuilderを生成できない場合
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (TransformerException e) {
            // 変換処理に失敗した場合
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (NamingException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (JMSException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (InterruptedException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 蓄電池計測情報登録処理です。 </p>
     * <p>[詳 細] 編集した蓄電池計測情報登録情報を、蓄電池計測情報索引および蓄電池計測情報記録に登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/22 v3_1-473 追加。</p>
     * @param conn DBコネクション
     * @param battIdxEntMap 蓄電池計測情報取得処理結果
     * @throws SQLException DBアクセスエラー
     */
    private void batteryInfoEntry(DBConnection conn, HashMap battIdxEntMap) throws SQLException {

        Iterator battIdxEntIt = battIdxEntMap.values().iterator();
        BattInfoIdxEntryBO battIdxEntBO = null;
        BattInfoEntryBO battEntBO = null;
        long battInfoIdxId = NullValueConstants.LONG_NULL;
        while (battIdxEntIt.hasNext()) {
            // CH番号でのループ（CH番号:NULLも有り）と同義
            battIdxEntBO = (BattInfoIdxEntryBO)battIdxEntIt.next();
            HashMap battInfoMap = (HashMap)battIdxEntBO.getBattInfoMap();
            if (battIdxEntBO.getEigyoCd() == NullValueConstants.INT_NULL) {
                continue;
            }
            // 蓄電池計測情報索引登録
            battInfoIdxId = insertBattInfoIdx(conn, battIdxEntBO);

            Iterator battEntIt = battInfoMap.values().iterator();
            while (battEntIt.hasNext()) {
                // セル番号でのループと同義
                battEntBO = (BattInfoEntryBO)battEntIt.next();
                // 蓄電池計測情報記録登録
                insertBattInfo(conn, battEntBO, battInfoIdxId);
            }
        }

    }

    /**
     * <p>[概 要] 蓄電池計測情報索引を登録します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/22 v3_1-473 追加。</p>
     * @param conn DBコネクション
     * @param entBO 蓄電池計測情報索引登録情報
     * @return 蓄電池計測情報索引ID
     * @throws SQLException DBアクセスエラー
     */
    private long insertBattInfoIdx(DBConnection conn, BattInfoIdxEntryBO entBO) throws SQLException {

        // 蓄電池計測情報索引ID
        long battInfoIdxId = OracleSequenceGenerator.nextLongValue(conn, "A_BATT_INFO_IDX_ID_SEQ");

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createInsHintComment(PGNAME));
        InsertClause insert = new InsertClause();
        insert.longColumn("A_BATT_INFO_IDX_ID").setValue(battInfoIdxId);
        insert.longColumn("A_EIGYO_CD").setValue(entBO.getEigyoCd());
        insert.stringColumn("A_SOTI_ID").setValue(entBO.getSotiId());
        insert.intColumn("A_ZONE").setValue(entBO.getZone());
        insert.intColumn("A_CH_NO").setValue(entBO.getChNo());
        insert.timestampColumn("A_SYU_MDT").setValue(entBO.getSyuMdt());
        insert.intColumn("A_SYU_KEKKA").setValue(entBO.getSyuKekka());
        insert.intColumn("A_SYU_FLG").setValue(SyuFlgConstants.MID);
        if (entBO.getSouBattVlt() != NullValueConstants.LONG_NULL) {
            insert.bigDecimalColumn("A_SOU_BATT_VLT").setValue(new BigDecimal(entBO.getSouBattVlt()));
        }
        insert.stringColumn("A_SOU_BATT_VLT_TNI").setValue(entBO.getSouBattVltTni());
        insert.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        insert.stringColumn("A_REC_UPDATE_ID").setValue(FunctionIdConstants.OPESTAT_CHG_ID);
        SimpleSQLExecuter.insert(conn, "E_BATT_INFO_IDX", insert, hint);
        return battInfoIdxId;
    }

    /**
     * <p>[概 要] 蓄電池計測情報記録を登録します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/22 v3_1-473 追加。</p>
     * @param conn DBコネクション
     * @param entBO 蓄電池計測情報記録登録情報
     * @param battInfoIdxId 蓄電池計測情報索引ID
     * @throws SQLException DBアクセスエラー
     */
    private void insertBattInfo(DBConnection conn, BattInfoEntryBO entBO, long battInfoIdxId) throws SQLException {

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createInsHintComment(PGNAME));
        InsertClause insert = new InsertClause();
        insert.longColumn("A_BATT_INFO_ID").setValue(OracleSequenceGenerator.nextLongValue(conn, "A_BATT_INFO_ID_SEQ"));
        insert.longColumn("A_BATT_INFO_IDX_ID").setValue(battInfoIdxId);
        if (entBO.getCell() != NullValueConstants.INT_NULL) {
            insert.intColumn("A_CELL").setValue(entBO.getCell());
        }
        if (entBO.getBattVlt() != NullValueConstants.LONG_NULL) {
            insert.bigDecimalColumn("A_BATT_VLT").setValue(new BigDecimal(entBO.getBattVlt()));
        }
        insert.stringColumn("A_BATT_VLT_TNI").setValue(entBO.getBattVltTni());
        insert.intColumn("A_NG_FLG").setValue(entBO.getNgFlg());
        insert.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        insert.stringColumn("A_REC_UPDATE_ID").setValue(FunctionIdConstants.OPESTAT_CHG_ID);
        SimpleSQLExecuter.insert(conn, "E_BATT_INFO", insert, hint);
    }

    /**
     * <p>[概 要] 蓄電池計測情報索引完了更新です。 </p>
     * <p>[詳 細] 対象監視装置の収集状態フラグを収集完了に更新します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param sotiId 監視装置ID
     * @return 更新件数
     * @throws SQLException DBアクセスエラー
     */
    private int updateBattInfoIdx(DBConnection conn, String sotiId) throws SQLException {

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createUpdHintComment(PGNAME));
        hint.setAccessPath("INDEX(E_BATT_INFO_IDX E_BATT_INFO_IDX_U1)");
        WhereClause where = new WhereClause();
        where.stringColumn("A_SOTI_ID").equal(sotiId);
        where.intColumn("A_SYU_FLG").equal(SyuFlgConstants.MID);
        UpdateClause update = new UpdateClause();
        update.intColumn("A_SYU_FLG").setValue(SyuFlgConstants.FIN);
        update.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        update.stringColumn("A_REC_UPDATE_ID").setValue(FunctionIdConstants.OPESTAT_CHG_ID);
        return SimpleSQLExecuter.updateWait(conn, "E_BATT_INFO_IDX", update, where, hint);
    }

    /**
     * <p>[概 要] 取得完了電文を各機能に送信します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/19 v3_1-473 追加。</p>
     * @param opc 東西OPC識別
     * @param untngId 運転状態グループID
     * @param reqFunction 要求機能名
     * @param shoriNo 処理番号
     * @param errorCd エラーコード
     * @param ipAddress IPアドレス
     * @throws NamingException JMS リソースのルックアップに失敗した場合
     * @throws JMSException JMS で何らかの例外が発生した場合
     */
    private void sendGetCompMessage(int opc, long untngId, String reqFunction,
            String shoriNo, String errorCd, String ipAddress) throws NamingException, JMSException {

        AbstractCsMessage sendBO = null;
        String queueName = null;
        if (GamenIdConstants.UNIT_GAMEN.equals(reqFunction)) {
            UnitTotalCompBO unitTotalBO = new UnitTotalCompBO();
            unitTotalBO.setUntngId(untngId);
            sendBO = unitTotalBO;
            queueName = UnitTotalCompBO.QUEUE;
        } else if (GamenIdConstants.LOST_GAMEN.equals(reqFunction)) {
            LostTestInfoGetCompBO lostTestBO = new LostTestInfoGetCompBO();
            lostTestBO.setUntngId(untngId);
            sendBO = lostTestBO;
            queueName = LostTestInfoGetCompBO.QUEUE;
        } else if (GamenIdConstants.BATT_GAMEN.equals(reqFunction)) {
            BattMeasInfoGetCompBO battMeasBO = new BattMeasInfoGetCompBO();
            battMeasBO.setUntngId(untngId);
            battMeasBO.setShoriNo(shoriNo);
            battMeasBO.setErrorCd(errorCd);
            sendBO = battMeasBO;
            queueName = BattMeasInfoGetCompBO.QUEUE;
        }
        sendBO.setOpcSbtCd(opc);
        sendBO.setSenderFunctionId(FunctionIdConstants.OPESTAT_CHG_ID);
        sendBO.setSenderFunctionName(FUNCTION_NAME);
        sendBO.setSenderIpAddress(ipAddress);
        sendJmsQueueMessage(JmsConnectionFactoryConstants.JMS_CONNECTION_FACTORY, queueName, sendBO);
    }

    // 故障管理ID:0001380 追加開始
    /**
     * <p>[概 要] ユニット数更新対象の監視装置レコードを排他する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param untngId 運転状態グループID
     * @param clockInfo 時計情報
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void lockUnitupdateSoti(DBConnection conn, long untngId, Timestamp clockInfo) throws SQLException {

        OpeStatSotiSelectDAO dao = new OpeStatSotiSelectDAO(FUNCTION_NAME);
        OpeStatLockBO param = new OpeStatLockBO();
        param.setTime(clockInfo);
        param.setUntngId(untngId);
        dao.select(conn, param);

    }

    /**
     * <p>[概 要] 運転状態レコードの排他する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param untngId 運転状態グループID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void lockOpeStat(DBConnection conn, long untngId) throws SQLException {

        OpeStatOpeSelectDAO dao = new OpeStatOpeSelectDAO(FUNCTION_NAME);
        OpeStatLockBO param = new OpeStatLockBO();
        param.setUntngId(untngId);
        dao.select(conn, param);

    }

    // 故障管理ID:0001380 追加終了

    /**
     * <p>[概 要] 運転状態の削除を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param untngId 運転状態グループID
     * @param clockInfo 時計情報
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void deleteOpeStat(DBConnection conn, long untngId, Timestamp clockInfo) throws SQLException {

        OpeStatDeleteDAO dao = new OpeStatDeleteDAO(FUNCTION_NAME);
        OpeStatDeleteBO param = new OpeStatDeleteBO();
        param.setTime(clockInfo);
        param.setUntngId(untngId);
        dao.delete(conn, param);

    }

    /**
     * <p>[概 要] 運転状態情報１をXMLに変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param conn DBコネクション
     * @param ope1 運転状態情報1
     * @param row 運転状態情報1取得
     * @param testCheckRow 試験･診断グループ情報取得
     * @param doc ドキュメント
     * @param root ルート
     * @param unitBc ユニット数取得処理
     * @param lostBc 劣化判定運転状態取得処理
     * @return XML変換結果,診断計測名称(形式５のみ)
     * @throws ParserConfigurationException DocumentBuilderを生成できない場合
     * @throws TransformerException 変換処理に失敗した場合
     * @throws SQLException DBエラー
     * @throws EscapeBusinessComponentException 変換処理に失敗した場合
     * @throws BusinessComponentException 変換処理に失敗した場合
     */
    private Element formatXML(BusinessComponentContext context, DBConnection conn,
                    String ope1, OpeStatInfo1GetBO row, TestCheckGroupInfoGetBO testCheckRow,
                    Document doc, Element root, UnitNumGetBC unitBc, LostJudgeOpeStatGetBC lostBc)
                    throws ParserConfigurationException, TransformerException,
                    SQLException, BusinessComponentException,
                    EscapeBusinessComponentException {

        // 運転状態情報の形式を取得
        int formatType = Integer.parseInt(ope1.substring(0, 1));
        if (formatType == 1) {
            // 運転状態情報1（形式１）の編集
            formatOpeInfo1(doc, root, ope1, row);

            // v3_1-437 追加開始
            BatteryInfoGetBO battBO = new BatteryInfoGetBO();
            battBO.setSyuMdt(ope1.substring(1));
            battBO.setOpe1(ope1);
            battList.add(battBO);
            // v3_1-437 追加終了
        } else {
            // Form要素生成
            Element elementForm = doc.createElement("Form");
            // NO属性
            Attr attrNo = doc.createAttribute("No");
            attrNo.setValue(String.valueOf(formatType));
            elementForm.setAttributeNode(attrNo);
            // 運転情報の形式ごとに編集処理を行う
            switch (formatType) {
                case 2:
                    // 運転状態情報1（形式２）の編集
                    formatOpeInfo2(context, doc, elementForm, conn, ope1, row, 0,
                                    testCheckRow, unitBc);
                    break;
                case 3:
                    // 運転状態情報1（形式３）の編集
                    formatOpeInfo3(context, doc, elementForm, conn, ope1, row, 0,
                                    testCheckRow, unitBc, lostBc);
                    break;
                case 4:
                    // 運転状態情報1（形式４）の編集
                    formatOpeInfo4(doc, elementForm, ope1);
                    break;
                case 5:
                    // 運転状態情報1（形式５）の編集
                    formatOpeInfo5(context, doc, elementForm, conn, ope1, row, 0,
                                    testCheckRow, lostBc);
                    break;
                case 6:
                    // 運転状態情報1（形式６）の編集
                    formatOpeInfo6(context, doc, elementForm, conn, ope1, row,
                                    testCheckRow, unitBc, lostBc);
                    break;
                default:
            // 起こりえないので処理をしない
            }
            // ルートにForm追加
            root.appendChild(elementForm);
        }
        return root;
    }

    /**
     * <p>[概 要] 運転状態情報1（形式１）を編集します。</p>
     * <p>[詳 細] 時計情報を編集します。</p>
     * <p>[備 考] 処理aを行います。</p>
     * @param doc ドキュメント
     * @param root OperationInf要素
     * @param ope1 運転情報1
     * @param row 運転状態情報1取得
     */
    private void formatOpeInfo1(Document doc, Element root, String ope1,
                    OpeStatInfo1GetBO row) {
        if (MHH.isDebug()) {
            MHH.debug("運転状態情報1（形式1）：" + ope1);
        }
        // Form1要素生成
        Element elementForm1 = doc.createElement("Form");
        // NO属性
        Attr attrNo = doc.createAttribute("No");
        final String formNo = "1";
        attrNo.setValue(formNo);
        elementForm1.setAttributeNode(attrNo);
        // Detail開始桁位置
        final int detailPosition1 = 1;
        // 監視装置名称取得（右側に桁数分半角埋め）
        StringBuffer detailVal1 = new StringBuffer();
        detailVal1.append(StringUtil.rightPadding(row.getSotNm1(), SPACE_HAN, 30));
        // 半角スペースを埋める
        detailVal1.append(SPACE_HAN);
        // 号器の左側を半角スペース埋めをしてセット
        detailVal1.append(StringUtil.leftPadding((new Integer(row.getGoki())).toString(),
                        SPACE_HAN, 4));
        // Detail要素を追加
        Ope1XmlUtil.appendChildElement(doc, elementForm1, "Detail",
                        detailVal1.toString(), detailPosition1, ColorCdConstants.BLACK);
        // Time開始桁位置
        final int timePosition = 31;
        // 運転状態採取日時を取得
        String date = ope1.substring(1);
        StringBuffer timeVal = new StringBuffer();
        timeVal.append("運転状態採取日時");
        timeVal.append(SPACE_ZEN);
        timeVal.append(Ope1XmlUtil.formatDate(date));
        // Time要素を追加
        Ope1XmlUtil.appendChildElement(doc, elementForm1, "Time", timeVal.toString(),
                        timePosition, ColorCdConstants.BLACK);
        // ルートにForm1追加
        root.appendChild(elementForm1);
        // Form2要素生成
        Element elementForm2 = doc.createElement("Form");
        // NO属性
        Attr attrNo2 = doc.createAttribute("No");
        final String formNo2 = "1";
        attrNo2.setValue(formNo2);
        elementForm2.setAttributeNode(attrNo2);
        // Detail開始桁位置
        final int detailPosition2 = 1;
        // 監視装置名称(個別)取得
        StringBuffer detailVal2 = new StringBuffer();
        if (row.getSotNm2() == null) {
            // 設定が無い場合は"‐"(全角ハイフン)を設定
            detailVal2.append("‐");
        } else {
            detailVal2.append(row.getSotNm2());
        }
        // Detail要素を追加
        Ope1XmlUtil.appendChildElement(doc, elementForm2, "Detail",
                        detailVal2.toString(), detailPosition2, ColorCdConstants.BLACK);

        // 故障管理ID:0001668 追加行
        // 開始終了ワード待ちステータスの更新を行う
        updEndedForWaitingStartWord2();

        // ルートにForm2追加
        root.appendChild(elementForm2);
    }

    /**
     * <p>[概 要] 運転状態情報1（形式２）を編集します。</p>
     * <p>[詳 細] 情報番号を編集します。</p>
     * <p>[備 考] 処理b,c,dを行います。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param doc ドキュメント
     * @param elementForm Form要素
     * @param conn DBコネクション
     * @param ope1 運転情報1
     * @param row 運転状態情報1取得
     * @param format6Position 表示カラム位置(形式6の時のみ)
     * @param testCheckRow 試験･診断グループ情報取得結果
     * @param unitBc ユニット数取得処理
     * @throws SQLException データベースアクセスエラー
     * @throws EscapeBusinessComponentException 編集処理に失敗した場合
     * @throws BusinessComponentException 編集処理に失敗した場合
     */
    private void formatOpeInfo2(BusinessComponentContext context, Document doc,
                    Element elementForm, DBConnection conn, String ope1,
                    OpeStatInfo1GetBO row, int format6Position,
                    TestCheckGroupInfoGetBO testCheckRow, UnitNumGetBC unitBc) throws SQLException,
                    BusinessComponentException, EscapeBusinessComponentException {
        if (MHH.isDebug()) {
            MHH.debug("運転状態情報1（形式2）：" + ope1);
        }
        // 情報番号
        int infoNum = Integer.parseInt(ope1.substring(1));

        HashMap data = null;
        // 診断内容名称に初期値として全角？15文字を入れる
        String sindanNaiyoNm = QUESTION_ZEN_15;
        // 表示色に初期値として15(黒)を入れる
        int colorCd = ColorCdConstants.BLACK;
        // 桁位置に初期値として1を入れる
        int keta = 1;
        // ユニット数取得対象フラグに初期値として0(非対象)を入れる
        int unitsuSyutkFlg = UnitSuSyutkFlgConstants.FLAG_OFF;

        // 情報番号の判定
        if (1 <= infoNum && infoNum <= 49) {
            // 情報番号が1～49の場合
            if (MHH.isDebug()) {
                MHH.debug("処理bを実行");
            }
            // 診断内容情報取得
            Iterator it = sindanNaiyoGet(conn, infoNum, 0);     // 診断設備グループCDは0で検索
            if (it.hasNext()) {
                data = (HashMap) it.next();
                sindanNaiyoNm = data.get("A_SINDAN_NAIYO_NM").toString();
                colorCd = ((BigDecimal) data.get("A_COLOR_CD")).intValue();
                keta = ((BigDecimal) data.get("A_KETA")).intValue();
                unitsuSyutkFlg = ((BigDecimal) data.get("A_UNITSU_SYUTK_FLG")).intValue();
            }
            // 形式6の場合は桁位置に表示カラム位置を入れる
            if (format6Position != 0) {
                keta = format6Position;

                // 空白埋めするならここ！！！
                sindanNaiyoNm = StringUtil.rtrim(sindanNaiyoNm);
            }
            // Detail要素を追加
            Ope1XmlUtil.appendChildElement(doc, elementForm, "Detail", sindanNaiyoNm,
                            keta, colorCd);
        } else {
            // 診断内容情報取得
            Iterator it = sindanNaiyoGet(conn, infoNum, row.getSindangrpCd());
            if (it.hasNext()) {
                data = (HashMap) it.next();
                sindanNaiyoNm = data.get("A_SINDAN_NAIYO_NM").toString();
                colorCd = ((BigDecimal) data.get("A_COLOR_CD")).intValue();
                keta = ((BigDecimal) data.get("A_KETA")).intValue();
                unitsuSyutkFlg = ((BigDecimal) data.get("A_UNITSU_SYUTK_FLG")).intValue();
            }
            if (101 <= infoNum && infoNum <= 196) {
                // 情報番号が101～196且つ装置区分が"6"(温度監視ユニット)の場合
                if (row.getSotikbnCd() == SotiKbnCdConstants.TEMPT_UNIT) {
                    if (MHH.isDebug()) {
                        MHH.debug("処理cを実行");
                    }
                    // センサー情報取得(測定ポイント名称を取得)
                    String pointNm = sensorInfoGet(conn, row.getSotiId(), (infoNum - 100), row.getSouchiNo());
                    StringBuffer detailVal = new StringBuffer();
                    detailVal.append(sindanNaiyoNm);
                    detailVal.append(SPACE_ZEN);
                    detailVal.append(pointNm);
                    // 形式6の場合は桁位置に表示カラム位置を入れる
                    if (format6Position != 0) {
                        keta = format6Position;

                        // 空白埋めするならここ！！！
                        sindanNaiyoNm = StringUtil.rtrim(sindanNaiyoNm);
                    }
                    // Detail要素を追加
                    Ope1XmlUtil.appendChildElement(doc, elementForm, "Detail", detailVal
                                    .toString(), keta, colorCd);
                } else {
                    // 情報番号が101～196且つ装置区分が"6"(温度監視ユニット)以外
                    if (MHH.isDebug()) {
                        MHH.debug("処理dを実行");
                    }
                    // 形式6の場合は桁位置に表示カラム位置を入れる
                    if (format6Position != 0) {
                        keta = format6Position;

                        // 空白埋めする
                        sindanNaiyoNm = StringUtil.rtrim(sindanNaiyoNm);
                    }
                    // Detail要素を追加
                    Ope1XmlUtil.appendChildElement(doc, elementForm, "Detail", sindanNaiyoNm,
                                    keta, colorCd);
                }
            } else {
                // 情報番号が1～49以外且つ101～196以外の場合
                if (MHH.isDebug()) {
                    MHH.debug("処理dを実行");
                }
                // 形式6の場合は桁位置に表示カラム位置を入れる
                if (format6Position != 0) {
                    keta = format6Position;

                    // 空白埋めする
                    sindanNaiyoNm = StringUtil.rtrim(sindanNaiyoNm);
                }
                // Detail要素を追加
                Ope1XmlUtil.appendChildElement(doc, elementForm, "Detail", sindanNaiyoNm,
                                keta, colorCd);
            }
         }
        // ユニット取得対象判定フラグが"対象"の場合
        if (testCheckRow.getUnitSyutkFlg() == UnitSyutkFlgConstants.FLAG_ON) {
            // ユニット数取得情報電文編集
            UnitNumGetInfoBO unitBo = new UnitNumGetInfoBO();
            unitBo.setSotikbnCd(row.getSotikbnCd());
            unitBo.setOpe1(ope1);
            unitBo.setUnitgetmethodCd(testCheckRow.getUnitgetmethodCd());
            unitBo.setUnitSyutkFlg(unitsuSyutkFlg);
            unitBo.setUnitgettypeCd(UnitGetTypeCdConstants.NONE);
            unitBo.setSotiId(row.getSotiId());
            unitBo.setSindanNaiyoNm(sindanNaiyoNm);
            // ユニット数取得処理を行う
            context.put(UnitNumGetInfoBO.PARAM_KEY, unitBo);
            unitBc.action();
        }

        // 故障管理ID:0001668 追加行
        // 開始終了ワード待ちステータスの更新を行う
        updStartEndWordStat(infoNum);

        // v3_1-437 追加開始
        BatteryInfoGetBO battBO = new BatteryInfoGetBO();
        battBO.setEigyoCd(row.getEigyoCd());
        battBO.setSotiId(row.getSotiId());
        battBO.setOpe1(ope1);
        battBO.setShoriNo(row.getShoriNo());
        battBO.setSindanKeisokuTani(null);
        battBO.setSindanNaiyoCd(infoNum);
        battList.add(battBO);
        // v3_1-437 追加終了
    }

    /**
     * <p>[概 要] 運転状態情報1（形式３）を編集します。</p>
     * <p>[詳 細] 計測データを編集します。</p>
     * <p>[備 考] 処理eを実行します。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param doc ドキュメント
     * @param elementForm Form要素
     * @param conn DBコネクション
     * @param ope1 運転情報1
     * @param row 運転状態情報1取得
     * @param format6Position 表示カラム位置(形式6の時のみ)
     * @param testCheckRow 試験･診断グループ情報取得結果
     * @param unitBc ユニット数取得処理
     * @param lostBc 劣化判定運転状態取得処理
     * @throws SQLException データベースアクセスエラー
     * @throws EscapeBusinessComponentException 編集処理に失敗した場合
     * @throws BusinessComponentException 編集処理に失敗した場合
     */
    private void formatOpeInfo3(BusinessComponentContext context, Document doc,
                    Element elementForm, DBConnection conn, String ope1,
                    OpeStatInfo1GetBO row, int format6Position,
                    TestCheckGroupInfoGetBO testCheckRow,
                    UnitNumGetBC unitBc, LostJudgeOpeStatGetBC lostBc) throws SQLException,
                    BusinessComponentException, EscapeBusinessComponentException {
        if (MHH.isDebug()) {
            MHH.debug("運転状態情報1（形式３）：" + ope1);
        }
        // 診断計測情報取得
        Iterator it = sindanKeisokuInfoGet(conn, ope1, row.getSindangrpCd());
        HashMap data = null;
        // 診断計測名称に初期値として全角？15文字を入れる
        String sindanKeisokuNm = QUESTION_ZEN_15;
        // 診断計測単位に初期値として全角？3文字を入れる
        String sindanKeisokuTani = QUESTION_ZEN_3;
        // 桁位置に初期値として1を入れる
        int keta = 1;
        // ユニット取得形式CDに初期値として0を入れる
        int unitgettypeCd = 0;
        // 自動劣化判定結果識別
        int autorekkahanteiCd = 0;
        if (it.hasNext()) {
            data = (HashMap) it.next();
            sindanKeisokuNm = data.get("A_SINDAN_KEISOKU_NM").toString();
            sindanKeisokuTani = data.get("A_SINDAN_KEISOKU_TANI").toString();
            keta = ((BigDecimal) data.get("A_KETA")).intValue();
            unitgettypeCd = ((BigDecimal) data.get("A_UNITGETTYPE_CD")).intValue();
            autorekkahanteiCd = ((BigDecimal) data.get("A_AUTOREKKAHANTEI_CD"))
                            .intValue();
        }
        // Detail内容編集
        StringBuffer detailVal = new StringBuffer();
        // 診断計測名称が15桁未満の場合後ろに全角スペースを設定
        detailVal.append(StringUtil.rightPadding(sindanKeisokuNm, SPACE_HAN, 30));
        detailVal.append(SPACE_ZEN);
        detailVal.append(ope1.substring(4, 10));
        detailVal.append(SPACE_ZEN);
        detailVal.append(sindanKeisokuTani);
        // 形式6の場合は桁位置に表示カラム位置を入れる
        if (format6Position != 0) {
            keta = format6Position;
        }
        // Detail要素を追加
        Ope1XmlUtil.appendChildElement(doc, elementForm, "Detail", detailVal.toString(),
                        keta, ColorCdConstants.BLACK);
        if (Integer.parseInt(ope1.substring(1, 2)) == 1) {
            // 計測データの異常サインが"1"(異常)の時のみUnusual要素を追加
            // Unusual要素の開始位置としてDetail要素内容の桁数(バイト数)をプラス
            int unusualPosition = keta + XmlChgUtil.lengthByte(detailVal.toString());
            StringBuffer unusualVal = new StringBuffer();
            unusualVal.append(SPACE_ZEN);
            unusualVal.append("［異常値］");
            // Unusual要素を追加
            Ope1XmlUtil.appendChildElement(doc, elementForm, "Unusual", unusualVal
                            .toString(), unusualPosition, ColorCdConstants.RED);
        }
        // ユニット取得対象判定フラグが"対象"の場合
        if (testCheckRow.getUnitSyutkFlg() == UnitSyutkFlgConstants.FLAG_ON) {
            // ユニット数取得情報電文編集
            UnitNumGetInfoBO unitBo = new UnitNumGetInfoBO();
            unitBo.setSotikbnCd(row.getSotikbnCd());
            unitBo.setOpe1(ope1);
            unitBo.setUnitgetmethodCd(testCheckRow.getUnitgetmethodCd());
            unitBo.setUnitSyutkFlg(UnitSuSyutkFlgConstants.FLAG_OFF);
            unitBo.setUnitgettypeCd(unitgettypeCd);
            unitBo.setSotiId(row.getSotiId());
            unitBo.setSindanNaiyoNm(sindanKeisokuNm);
            // ユニット数取得処理を行う
            context.put(UnitNumGetInfoBO.PARAM_KEY, unitBo);
            unitBc.action();
        }

        // 故障管理ID:0001668 追加行
        // 開始終了ワード待ちステータスの更新を行う
        updEndedForWaitingStartWord2();

        // 劣化判定フラグが"対象"の場合
        // v3_1-52 変更行
        //if (testCheckRow.getRekkaFlg() == RekkaFlgConstants.FLAG_ON) {
        if (lostBc != null && testCheckRow.getRekkaFlg() == RekkaFlgConstants.FLAG_ON) {
            // 劣化判定運転状態取得情報電文編集
            LostJudgeOpeStatGetInfoBO lostBo = new LostJudgeOpeStatGetInfoBO();
            lostBo.setAutorekkahanteiCd(autorekkahanteiCd);
            lostBo.setOpe1(ope1);
            lostBo.setSotiId(row.getSotiId());
            lostBo.setKsouchiRid(row.getKsouchiRid());
            lostBo.setSindanKeisokuNm(sindanKeisokuNm);
            // 故障管理ID:0001668 追加行
            lostBo.setRekkaStartEndWordStat(rekkaStartEndWordStat);
            context.put(LostJudgeOpeStatGetInfoBO.PARAM_KEY, lostBo);
            lostBc.action();
        }

        // v3_1-437 追加開始
        BatteryInfoGetBO battBO = new BatteryInfoGetBO();
        battBO.setEigyoCd(row.getEigyoCd());
        battBO.setSotiId(row.getSotiId());
        battBO.setOpe1(ope1);
        battBO.setShoriNo(row.getShoriNo());
        battBO.setSindanKeisokuTani(sindanKeisokuTani);
        battList.add(battBO);
        // v3_1-437 追加終了
    }

    /**
     * <p>[概 要] 運転状態情報1（形式４）を編集します。</p>
     * <p>[詳 細] 計測データを編集します。</p>
     * <p>[備 考] 処理fを実行します。</p>
     * @param doc ドキュメント
     * @param elementForm Form要素
     * @param ope1 運転情報1
     * @throws SQLException データベースアクセスエラー
     */
    private void formatOpeInfo4(Document doc, Element elementForm, String ope1) throws SQLException {
        if (MHH.isDebug()) {
            MHH.debug("運転状態情報1（形式４）：" + ope1);
        }
        // Detail開始桁位置
        final int detailPosition1 = 1;
        // 運転状態情報１から文字データを取得
        final String data = ope1.substring(3);
        // Detail要素を追加
        Ope1XmlUtil.appendChildElement(doc, elementForm, "Detail", data, detailPosition1,
                        ColorCdConstants.BLACK);

        // 故障管理ID:0001668 追加行
        // 開始終了ワード待ちステータスの更新を行う
        updEndedForWaitingStartWord2();
    }

    /**
     * <p>[概 要] 運転状態情報1（形式５）を編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param doc ドキュメント
     * @param elementForm Form要素
     * @param conn DBコネクション
     * @param ope1 運転状態情報1
     * @param row 運転状態情報1取得
     * @param format6Position 表示カラム位置(形式6の時のみ)
     * @param testCheckRow 試験･診断グループ情報取得結果
     * @param lostBc 劣化判定運転状態取得処理
     * @throws SQLException DBエラー
     * @throws EscapeBusinessComponentException 編集処理に失敗した場合
     * @throws BusinessComponentException 編集処理に失敗した場合
     */
    private void formatOpeInfo5(BusinessComponentContext context, Document doc,
                    Element elementForm, DBConnection conn, String ope1,
                    OpeStatInfo1GetBO row, int format6Position,
                    TestCheckGroupInfoGetBO testCheckRow, LostJudgeOpeStatGetBC lostBc) throws SQLException,
                    BusinessComponentException, EscapeBusinessComponentException {
        if (MHH.isDebug()) {
            MHH.debug("運転状態情報1（形式５）：" + ope1);
        }
        // 診断計測情報取得
        Iterator it = sindanKeisokuInfoGet(conn, ope1, row.getSindangrpCd());
        HashMap data = null;
        // 診断計測名称に初期値として全角？15文字を入れる
        String sindanKeisokuNm = QUESTION_ZEN_15;
        // 診断計測単位に初期値として全角？3文字を入れる
        String sindanKeisokuTani = QUESTION_ZEN_3;
        // 桁位置に初期値として1を入れる
        int keta = 1;
        // 自動劣化判定結果識別
        int autorekkahanteiCd = 0;
        if (it.hasNext()) {
            data = (HashMap) it.next();
            sindanKeisokuNm = data.get("A_SINDAN_KEISOKU_NM").toString();
            sindanKeisokuTani = data.get("A_SINDAN_KEISOKU_TANI").toString();
            keta = ((BigDecimal) data.get("A_KETA")).intValue();
            autorekkahanteiCd = ((BigDecimal) data.get("A_AUTOREKKAHANTEI_CD"))
                            .intValue();
        }
        // Detail内容編集
        StringBuffer detailVal = new StringBuffer();
        // 診断計測名称が15桁未満の場合後ろに全角スペースを設定
        detailVal.append(StringUtil.rightPadding(sindanKeisokuNm, SPACE_HAN, 30));
        detailVal.append(SPACE_ZEN);
        detailVal.append(ope1.substring(4, 10));
        detailVal.append(SPACE_ZEN);
        detailVal.append(sindanKeisokuTani);
        // 形式6の場合は桁位置に表示カラム位置を入れる
        if (format6Position != 0) {
            keta = format6Position;
        }
        // Detail要素を追加
        Ope1XmlUtil.appendChildElement(doc, elementForm, "Detail", detailVal.toString(),
                        keta, ColorCdConstants.BLACK);
        // Unusual内容編集
        StringBuffer unusualVal = new StringBuffer(SPACE_ZEN + "［異常値］");
        if (Integer.parseInt(ope1.substring(1, 2)) == 1) {
            // 計測データの異常サインが"1"(異常)の時のみUnusual要素を追加
            // Unusual要素の開始位置としてDetail要素内容の桁数(バイト数)をプラス
            int unusualPosition = keta + XmlChgUtil.lengthByte(detailVal.toString());
            // Unusual要素を追加
            Ope1XmlUtil.appendChildElement(doc, elementForm, "Unusual", unusualVal
                            .toString(), unusualPosition, ColorCdConstants.RED);
        }
        // Time内容編集
        StringBuffer timeVal = new StringBuffer();
        timeVal.append(SPACE_ZEN);
        timeVal.append(Ope1XmlUtil.formatDate(ope1.substring(10)));
        // Time要素の開始位置としてDetail要素と異常値の桁数(バイト数)をプラス
        int timePosition = keta
                        + XmlChgUtil.lengthByte(detailVal.toString())
                        + XmlChgUtil.lengthByte(unusualVal.toString());
        // Time要素を追加
        Ope1XmlUtil.appendChildElement(doc, elementForm, "Time", timeVal.toString(),
                        timePosition, ColorCdConstants.BLACK);

        // 故障管理ID:0001668 追加行
        // 開始終了ワード待ちステータスの更新を行う
        updEndedForWaitingStartWord2();

        // 劣化判定フラグが"対象"の場合
        // v3_1-52 変更行
        //if (testCheckRow.getRekkaFlg() == RekkaFlgConstants.FLAG_ON) {
        if (lostBc != null && testCheckRow.getRekkaFlg() == RekkaFlgConstants.FLAG_ON) {
            // 劣化判定運転状態取得情報電文編集
            LostJudgeOpeStatGetInfoBO lostBo = new LostJudgeOpeStatGetInfoBO();
            lostBo.setAutorekkahanteiCd(autorekkahanteiCd);
            lostBo.setOpe1(ope1);
            lostBo.setSotiId(row.getSotiId());
            lostBo.setKsouchiRid(row.getKsouchiRid());
            lostBo.setSindanKeisokuNm(sindanKeisokuNm);
            // 故障管理ID:0001668 追加行
            lostBo.setRekkaStartEndWordStat(rekkaStartEndWordStat);
            context.put(LostJudgeOpeStatGetInfoBO.PARAM_KEY, lostBo);
            lostBc.action();
        }

        // v3_1-437 追加開始
        BatteryInfoGetBO battBO = new BatteryInfoGetBO();
        battBO.setEigyoCd(row.getEigyoCd());
        battBO.setSotiId(row.getSotiId());
        battBO.setOpe1(ope1);
        battBO.setShoriNo(row.getShoriNo());
        battBO.setSindanKeisokuTani(sindanKeisokuTani);
        battList.add(battBO);
        // v3_1-437 追加終了
    }

    /**
     * <p>[概 要] 運転状態情報1（形式６）を編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param doc ドキュメント
     * @param elementForm Form要素
     * @param conn DBコネクション
     * @param ope1 運転状態情報1
     * @param row 運転状態情報1取得
     * @param testCheckRow 試験･診断グループ情報取得結果
     * @param unitBc ユニット数取得処理
     * @param lostBc 劣化判定運転状態取得処理
     * @throws SQLException DBエラー
     * @throws EscapeBusinessComponentException 編集処理に失敗した場合
     * @throws BusinessComponentException 編集処理に失敗した場合
     */
    private void formatOpeInfo6(BusinessComponentContext context, Document doc,
                    Element elementForm, DBConnection conn, String ope1,
                    OpeStatInfo1GetBO row, TestCheckGroupInfoGetBO testCheckRow,
                    UnitNumGetBC unitBc, LostJudgeOpeStatGetBC lostBc)
                    throws SQLException, BusinessComponentException,
                    EscapeBusinessComponentException {
        try {
            if (MHH.isDebug()) {
                MHH.debug("運転状態情報1（形式６）：" + ope1);
            }
            int ope1Length = Integer.parseInt(ope1.substring(1, 3));
            int counter = 3;
            while ((ope1Length - counter) > 0) {
                // 表示カラム位置を取得
                int position = Integer.parseInt(ope1.substring(counter, (counter + 2)));
                // 形式を取得
                int formatType = Integer.parseInt(ope1.substring((counter + 2),
                                (counter + 3)));
                switch (formatType) {
                    case 2:
                        //運転状態情報1の形式６から形式２だけ取り出す
                        String ope1Format2 = new String(ope1.getBytes("MS932"),
                                        (counter + 2), 4, "MS932");
                        // 運転状態情報1（形式２）の編集
                        formatOpeInfo2(context, doc, elementForm, conn, ope1Format2, row,
                                        position, testCheckRow, unitBc);
                        counter = counter + 6;
                        break;
                    case 3:
                        // 運転状態情報1の形式６から形式３だけ取り出す
                        String ope1Format3 = new String(ope1.getBytes("MS932"),
                                        (counter + 2), 10, "MS932");
                        // 運転状態情報1（形式３）の編集
                        formatOpeInfo3(context, doc, elementForm, conn, ope1Format3, row,
                                        position, testCheckRow, unitBc, lostBc);
                        counter = counter + 12;
                        break;
                    case 5:
                        // 運転状態情報1の形式６から形式５だけ取り出す
                        String ope1Format5 = new String(ope1.getBytes("MS932"),
                                        (counter + 2), 20, "MS932");
                        // 診断情報形式5の編集
                        formatOpeInfo5(context, doc, elementForm, conn, ope1Format5, row,
                                        position, testCheckRow, lostBc);
                        counter = counter + 22;
                        break;
                    default:
                // 起こりえないので処理をしない
                }
            }
        } catch (UnsupportedEncodingException e) {
            // 起こらない
        }
    }



    /**
     * <p>[概 要] 運転状態情報１を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param untnId 運転状態ID
     * @return 運転状態情報１取得結果
     * @throws SQLException SQL発行時にエラーが発生した場合
     */
    private static boolean ope1Check(DBConnection conn, long untnId) throws SQLException {

        WhereClause where = new WhereClause();
        SelectClause selClause = new SelectClause();
        HintClause hintClauseSel = new HintClause();
        hintClauseSel.setComment(HINT_SEL);

        // 項目
        selClause.column("A_OPE1");                    //運転状態情報１
        // 検索条件
        where.longColumn("A_UNTN_ID").equal(untnId);   //運転状態ID

        // 処理実行
        Iterator it = SimpleSQLExecuter.select(conn, "E_OPE", selClause, where, hintClauseSel).iterator();

        if (!it.hasNext()) {

            return false;
        }

        // 運転状態情報１が取得できた場合はtrue
        return true;
    }

    /**
     * <p>[概 要] 診断内容情報取得処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param infoNum 情報番号
     * @param sindangrpCd 診断設備グループCD
     * @return Collection 診断内容情報取得
     * @throws SQLException SQL発行時にエラーが発生した場合
     */
    public static Iterator sindanNaiyoGet(DBConnection conn, int infoNum,
                    int sindangrpCd) throws SQLException {
        WhereClause where = new WhereClause();
        SelectClause selClause = new SelectClause();
        HintClause hintClauseSel = new HintClause();
        hintClauseSel.setComment(HINT_SEL);
        // 項目
        selClause.column("A_SINDAN_NAIYO_NM");
        selClause.column("A_COLOR_CD");
        selClause.column("A_KETA");
        selClause.column("A_UNITSU_SYUTK_FLG");
        // 検索条件
        where.intColumn("A_SINDAN_NAIYO_CD").equal(infoNum);
        where.intColumn("A_SINDANGRP_CD").equal(sindangrpCd);
        // 処理実行
        Iterator it = SimpleSQLExecuter.select(conn, "E_SINDAN_NAIYO", selClause, where,
                        hintClauseSel).iterator();
        return it;
    }

    /**
     * <p>[概 要] センサー情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param sotiId 監視装置ID
     * @param sensorChNo センサーチャネル番号
     * @param souchiNo 装置番号
     * @return 計測ポイント名称
     * @throws SQLException SQL発行時にエラーが発生した場合
     */
    private static String sensorInfoGet(DBConnection conn, String sotiId, int sensorChNo, String souchiNo)
                    throws SQLException {

        WhereClause where = new WhereClause();
        SelectClause selClause = new SelectClause();
        HintClause hintClauseSel = new HintClause();
        hintClauseSel.setComment(HINT_SEL);
        // 子装置IDに初期値として全角"?"15文字をセット
        String koSotiId = QUESTION_ZEN_15;
        boolean koSotiFlg = false;

        // 子装置の場合（装置番号がnull又は00以外)は装置階層情報管理より子装置IDを取得
        if (!(souchiNo == null) && !(souchiNo.equals("00"))) {

            koSotiFlg = true;
            if (MHH.isDebug()) {
                MHH.debug("子装置です。センサー情報は子装置IDで検索します。");
            }

            // 子装置ID取得
            // 項目
            selClause.column("A_KO_SOTI_ID");                  //子装置ID
            // 検索条件
            where.stringColumn("A_SOTI_ID").equal(sotiId);     //監視装置ID
            where.stringColumn("A_SOUCHI_NO").equal(souchiNo); //装置番号
            // 処理実行
            Iterator koSotiIt = SimpleSQLExecuter.select(conn, "E_SOUCI_TREE", selClause, where,
                            hintClauseSel).iterator();
            HashMap koSotiData = null;
            if (koSotiIt.hasNext()) {
                koSotiData = (HashMap) koSotiIt.next();
                koSotiId = koSotiData.get("A_KO_SOTI_ID").toString();
            }
        }

        // センサー情報取得
        where.clear();
        selClause.clear();
        hintClauseSel.clear();
        hintClauseSel.setAccessPath("INDEX(E_SENSOR E_SENSOR_U1)");
        hintClauseSel.setComment(DBUtil.createSelHintComment(PGNAME));

        // 項目
        selClause.column("A_POINT_NM");                      //計測ポイント名称
        // 検索条件
        // 子装置の場合は子装置IDより計測ポイント名称を取得する
        if (koSotiFlg) {
            where.stringColumn("A_SOTI_ID").equal(koSotiId); //子監視装置ID
        } else {
            where.stringColumn("A_SOTI_ID").equal(sotiId);   //監視装置ID
        }
        where.intColumn("A_SENSOR_CH_NO").equal(sensorChNo); //センサーチャネル番号
        // 処理実行
        Iterator it = SimpleSQLExecuter.select(conn, "E_SENSOR", selClause, where,
                        hintClauseSel).iterator();
        HashMap data = null;
        // 計測ポイント名称に初期値として全角"?"15文字をセット
        String pointNm = QUESTION_ZEN_15;
        if (it.hasNext()) {
            data = (HashMap) it.next();
            pointNm = data.get("A_POINT_NM").toString();
        }
        return pointNm;
    }

    /**
     * <p>[概 要] 診断計測情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param ope1 運転状態情報１
     * @param sindangrpCd 診断設備グループCD
     * @return 診断計測情報
     * @throws SQLException SQL発行時にエラーが発生した場合
     */
    private static Iterator sindanKeisokuInfoGet(DBConnection conn, String ope1,
                    int sindangrpCd) throws SQLException {
        WhereClause where = new WhereClause();
        SelectClause selClause = new SelectClause();
        HintClause hintClauseSel = new HintClause();
        hintClauseSel.setAccessPath("INDEX(E_SINDAN_KEISOKU E_SINDAN_KEISOKU_P)");
        hintClauseSel.setComment(DBUtil.createSelHintComment(PGNAME));
        // 項目
        selClause.column("A_SINDAN_KEISOKU_NM");
        selClause.column("A_SINDAN_KEISOKU_TANI");
        selClause.column("A_KETA");
        selClause.column("A_UNITGETTYPE_CD");
        selClause.column("A_AUTOREKKAHANTEI_CD");
        // 検索条件
        where.intColumn("A_SINDAN_KEISOKU_CD").equal(
                        Integer.parseInt(ope1.substring(2, 4)));
        where.intColumn("A_SINDANGRP_CD").equal(sindangrpCd);
        // 処理実行
        Iterator it = SimpleSQLExecuter.select(conn, "E_SINDAN_KEISOKU", selClause,
                        where, hintClauseSel).iterator();
        return it;
    }

    /**
     * <p>[概 要] 運転状態更新を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param row 運転状態情報１取得
     * @param ope2 運転状態情報2
     * @throws SQLException SQL発行時にエラーが発生した場合
     */
    private static void opeStatUpd(DBConnection conn, OpeStatInfo1GetBO row, String ope2)
                    throws SQLException {
        // 運転状態更新
        WhereClause where = new WhereClause();
        UpdateClause updateClause = new UpdateClause();
        HintClause hintClauseUpd = new HintClause();
        hintClauseUpd.setAccessPath("INDEX(E_OPE E_OPE_P)");
        hintClauseUpd.setComment(DBUtil.createUpdHintComment(PGNAME));
        // 更新値
        updateClause.stringColumn("A_OPE2").setValue(ope2);
        updateClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        updateClause.stringColumn("A_REC_UPDATE_ID").setValue(FUNCTION_ID);
        // 更新条件
        where.longColumn("A_UNTN_ID").equal(row.getUntnId());
        // 処理実行(NOWAITしない)
        SimpleSQLExecuter.updateWait(conn, "E_OPE", updateClause, where, hintClauseUpd);
    }

    /**
     * <p>[概 要] 試験･診断グループ情報取得を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param row 運転状態情報１取得結果
     * @return 試験･診断グループ情報取得結果
     * @throws SQLException DBエラー
     */
    private static TestCheckGroupInfoGetBO testCheckGroupInfoGet(DBConnection conn,
                    OpeStatInfo1GetBO row) throws SQLException {
        // 試験･診断グループ情報取得
        TestCheckGroupInfoGetBO paramBo = new TestCheckGroupInfoGetBO();
        paramBo.setSotiId(row.getSotiId());
        paramBo.setShoriNo(row.getShoriNo());
        TestCheckGroupInfoGetDAO dao = new TestCheckGroupInfoGetDAO(null);
        Collection result = null;
        result = dao.select(conn, paramBo);
        Iterator it = result.iterator();
        if (it.hasNext()) {
            TestCheckGroupInfoGetBO testCheckRow = (TestCheckGroupInfoGetBO) it.next();
            return testCheckRow;
        } else {
            // 結果が取得できなかった場合は各値に初期値を入れる
            TestCheckGroupInfoGetBO testCheckRow = new TestCheckGroupInfoGetBO();
            testCheckRow.setRekkaFlg(RekkaFlgConstants.FLAG_OFF);
            testCheckRow.setUnitSyutkFlg(UnitSyutkFlgConstants.FLAG_OFF);
            testCheckRow.setUnitgetmethodCd(UnitGetMethodCdConstants.OUT_OF);
            return testCheckRow;
        }
    }

    /**
     * <p>[概 要] 要求管理テーブルを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param recvBo 運転状態終了情報電文
     * @throws SQLException DBエラー
     */
    private static void requestUpd(DBConnection conn, OpeStatEndInfoBO recvBo)
                    throws SQLException {
        // 要求管理テーブル更新
        WhereClause where = new WhereClause();
        UpdateClause updateClause = new UpdateClause();
        HintClause hintClauseUpd = new HintClause();
        hintClauseUpd.setComment(HINT_UPD);
        // 更新値
        updateClause.intColumn("A_JYOTAISBT_FLG").setValue(JyotaiSbtFlgConstants.FIN);
        updateClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        updateClause.stringColumn("A_REC_UPDATE_ID").setValue(FUNCTION_ID);
        // 更新条件
        where.intColumn("A_YOUKYU_SBT").equal(YoukyuSbtConstants.OPE_STATE_INFO_COLLECT);
        where.longColumn("A_UNTNG_ID").equal(recvBo.getUntngId().getValue());
        // 処理実行
        SimpleSQLExecuter.updateWait(conn, "E_REQUEST", updateClause, where, hintClauseUpd);
    }

    /**
     * <p>[概 要] 運転状態テーブルを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param recvBo 運転状態終了情報電文
     * @throws SQLException DBエラー
     */
    private static void opeUpd(DBConnection conn, OpeStatEndInfoBO recvBo)
                    throws SQLException {
        // 要求管理テーブル更新
        WhereClause where = new WhereClause();
        UpdateClause updateClause = new UpdateClause();
        HintClause hintClauseUpd = new HintClause();
        hintClauseUpd.setComment(HINT_UPD);
        // 更新値
        updateClause.intColumn("A_KIZOKU_FLG").setValue(KizokuFlgConstants.FLAG_OFF);
        updateClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        updateClause.stringColumn("A_REC_UPDATE_ID").setValue(FUNCTION_ID);
        // 更新条件
        where.longColumn("A_UNTN_ID").equal(recvBo.getUntnId().getValue());
        // 処理実行
        SimpleSQLExecuter.update(conn, "E_OPE", updateClause, where, hintClauseUpd, true);
    }

    /**
     * <p>[概 要] 運転状態グループIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param recvBo 運転状態終了情報電文
     * @return 運転状態グループID取得結果
     * @throws SQLException DBエラー
     */
    private static Iterator opeStatGroupIdGet(DBConnection conn, OpeStatEndInfoBO recvBo)
                    throws SQLException {
        // 試験･診断グループ情報取得
        OpeStatGroupIdGetBO paramBo = new OpeStatGroupIdGetBO();
        paramBo.setSotiId(recvBo.getSotiId().getValue());
        OpeStatGroupIdGetDAO dao = new OpeStatGroupIdGetDAO(recvBo.getUserId());
        Collection result = null;
        result = dao.select(conn, paramBo);
        Iterator it = result.iterator();
        return it;
    }

    /**
     * <p>[概 要] タイマ開始要求を編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param recvBo 運転状態終了情報電文
     * @param groupIdGetRow 運転状態グループID取得結果
     * @param actInterval 運転状態スケジュール実行間隔時間(秒)
     * @return タスクID
     * @throws SQLException DBエラー
     */
    private String tiemrStartReq(DBConnection conn, OpeStatEndInfoBO recvBo,
                    OpeStatGroupIdGetBO groupIdGetRow, int actInterval)
                    throws SQLException {
        // 運転状態取得の定間隔スケジュール
        ITimeSpan span = new SimpleTimeSpan(0, 0, 0, actInterval);
        // タイマ開始要求のスケジューラ
        IScheduleIterator scheduler = new DelayScheduleIterator(span);
        TimerStartReqBO timerBo = new TimerStartReqBO();
        timerBo.setOpcSbtCd(recvBo.getOpcSbtCd().getValue());
        timerBo.setUntngId(groupIdGetRow.getUntngId());
        timerBo.setSotiId(groupIdGetRow.getSotiId());
        AbstractSchedulerTask schedulerTask = new BusinessComponentRunner(
                        new GetReqAcceptBT(), timerBo);
        //タスクを永続化
        schedulerTask.setPersistable(true);
        // タイマ管理機能へタスクを登録
        TimerService timer = TimerService.getInstance();
        String taskId = null;
        taskId = timer.schedule(recvBo.getOpcSbtCd().getValue(), schedulerTask,
                        scheduler, conn);
        if (MHH.isDebug()) {
            MHH.debug("タスクID：" + taskId);
        }
        return taskId;
    }

    /**
     * <p>[概 要] 運転状態グループを更新します。</p>
     * <p>[詳 細] 採取日時を更新します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param recvBo 運転状態終了情報電文
     * @throws SQLException DBエラー
     */
    private static void untengroupUpd1(DBConnection conn, OpeStatEndInfoBO recvBo)
                    throws SQLException {
        // 運転状態更新
        WhereClause where = new WhereClause();
        UpdateClause updateClause = new UpdateClause();
        HintClause hintClauseUpd = new HintClause();
        hintClauseUpd.setComment(HINT_UPD);
        // 更新値
        updateClause.timestampColumn("A_SAISYU_MDT").setValue(
                        recvBo.getClockInfo().toDBValue());
        updateClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        updateClause.stringColumn("A_REC_UPDATE_ID").setValue(FUNCTION_ID);
        // 更新条件
        where.longColumn("A_UNTNG_ID").equal(recvBo.getUntngId().getValue());
        // 処理実行
        SimpleSQLExecuter.update(conn, "E_UNTENGROUP", updateClause, where,
                        hintClauseUpd, true);
    }

    /**
     * <p>[概 要] 運転状態グループを更新します。</p>
     * <p>[詳 細] スケジュール管理タスクIDを更新します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param groupIdGetRow 運転状態グループID取得結果
     * @param taskId タスクID
     * @throws SQLException DBエラー
     */
    private static void untengroupUpd2(DBConnection conn,
                    OpeStatGroupIdGetBO groupIdGetRow, String taskId) throws SQLException {
        // 運転状態更新
        WhereClause where = new WhereClause();
        UpdateClause updateClause = new UpdateClause();
        HintClause hintClauseUpd = new HintClause();
        hintClauseUpd.setComment(HINT_UPD);
        // 更新値
        updateClause.stringColumn("A_SCHE_TASK_ID").setValue(taskId);
        updateClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        updateClause.stringColumn("A_REC_UPDATE_ID").setValue(FUNCTION_ID);
        // 更新条件
        where.longColumn("A_UNTNG_ID").equal(groupIdGetRow.getUntngId());
        // 処理実行
        SimpleSQLExecuter.update(conn, "E_UNTENGROUP", updateClause, where,
                        hintClauseUpd, true);
    }

    /**
     * <p>[概 要] 対象監視装置のユニット数を取得して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param sotiId 監視装置ID
     * @return ユニット数。取得できなかった場合はint型の論理的NULL値
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private int getUnitSu(DBConnection conn, String sotiId) throws SQLException {

        SelectClause selClause = new SelectClause();
        selClause.column("A_UNIT_SU");
        WhereClause where = new WhereClause();
        where.stringColumn("A_SOTI_ID").equal(sotiId);
        where.intColumn("A_GENYOU_FLG").equal(GenyouFlgConstants.FLAG_ON);
        HintClause hint = new HintClause();
        hint.setComment(HINT_SEL);
        Iterator it = SimpleSQLExecuter.select(conn, "E_SOTI", selClause, where, hint).iterator();
        int unitSu = NullValueConstants.INT_NULL;
        if (it.hasNext()) {
            Map record = (HashMap)it.next();
            unitSu = SimpleSQLExecuterUtil.getIntNull(record.get("A_UNIT_SU"));
        }
        return unitSu;
    }

    /**
     * <p>[概 要] 監視装置編集処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param recvBo 運転状態終了情報電文
     * @param unitSu ユニット数
     * @throws SQLException DBエラー
     */
    private static void sotiEdit(DBConnection conn, OpeStatEndInfoBO recvBo, int unitSu)
                    throws SQLException {
        // 運転状態更新
        WhereClause where = new WhereClause();
        UpdateClause updateClause = new UpdateClause();
        HintClause hintClauseUpd = new HintClause();
        hintClauseUpd.setAccessPath("INDEX(E_SOTI E_SOTI_N1)");
        hintClauseUpd.setComment(HINT_UPD);
        // 更新値
        if (unitSu >= 1000) {
            // 1000以上の場合は3桁に丸める
            unitSu = 999;
        }
        updateClause.intColumn("A_UNIT_SU").setValue(unitSu);
        // 現在日時を'yyyyMMdd'でセット
        Calendar cal = Calendar.getInstance();
        cal.clear(Calendar.HOUR_OF_DAY);
        cal.clear(Calendar.HOUR);
        cal.clear(Calendar.MINUTE);
        cal.clear(Calendar.SECOND);
        cal.clear(Calendar.MILLISECOND);
        updateClause.timestampColumn("A_UNIT_SYU_MDT").setSysdate();
        updateClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        updateClause.stringColumn("A_REC_UPDATE_ID").setValue(FUNCTION_ID);
        // 更新条件
        where.stringColumn("A_SOTI_ID").equal(recvBo.getSotiId().getValue());
        where.intColumn("A_GENYOU_FLG").equal(GenyouFlgConstants.FLAG_ON);
        // 処理実行
        SimpleSQLExecuter.update(conn, "E_SOTI", updateClause, where, hintClauseUpd, true);
    }

    // v3_1-437 削除開始
    ///**
    // * <p>[概 要] 自動劣化判定運転状態の最新を取得します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param conn DBコネクション
    // * @param recvBo 運転状態終了情報電文
    // * @return 最新自動劣化判定運転状態
    // * @throws SQLException データベースアクセスエラーが発生した場合
    // */
    //private AutoLostJudgeOpeStatNewstGetBO getSikenNextMdt(DBConnection conn, OpeStatEndInfoBO recvBo)
    //        throws SQLException {

    //    // 自動劣化判定運転状態最新取得
    //    AutoLostJudgeOpeStatNewstGetBO paramBo = new AutoLostJudgeOpeStatNewstGetBO();
    //    // 検索条件
    //    paramBo.setSotiId(recvBo.getSotiId().getValue());

    //    AutoLostJudgeOpeStatNewstGetDAO dao = new AutoLostJudgeOpeStatNewstGetDAO(recvBo.getUserId());
    //    Iterator it = dao.select(conn, paramBo).iterator();
    //    AutoLostJudgeOpeStatNewstGetBO resBo = null;
    //    if (it.hasNext()) {
    //        resBo = (AutoLostJudgeOpeStatNewstGetBO)it.next();
    //    }
    //    return resBo;
    //}
    // v3_1-437 削除終了

    /**
     * <p>[概 要] 自動劣化判定運転状態登録処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/12 v2_2-51 変更。</p>
     * @param conn DBコネクション
     * @param lostEntryBo 自動劣化登録情報
     * @throws SQLException DBエラー
     */
    private static void autoLostJudgeOpeStatEntry(DBConnection conn,
                    AutoLostEntryInfoBO lostEntryBo)
                    throws SQLException {
        String sotiId = lostEntryBo.getSotiId();

        AutoLostJudgeOpeStatEntryBO paramBo = new AutoLostJudgeOpeStatEntryBO();
        paramBo.setSotiId(sotiId);

        AutoLostJudgeOpeStatNewstGetBO newstBo = new AutoLostJudgeOpeStatNewstGetBO();
        newstBo.setSotiId(sotiId);

        // 自動劣化判定運転状態最新取得
        AutoLostJudgeOpeStatNewstGetDAO newstDao = new AutoLostJudgeOpeStatNewstGetDAO(null);
        Iterator newstIt = newstDao.select(conn, newstBo).iterator();

        // 自動劣化判定運転状態登録項目取得
        AutoLostJudgeOpeStatGetDAO getDao = new AutoLostJudgeOpeStatGetDAO(null);
        Iterator getIt = getDao.select(conn, paramBo).iterator();
        if (getIt.hasNext()) {
            paramBo = (AutoLostJudgeOpeStatEntryBO)getIt.next();
        } else {
            if (MHH.isDebug()) {
                MHH.debug("登録項目が取得できない為、自動劣化判定運転状態の登録を行いません。");
            }
            return;
        }

        if (newstIt.hasNext()) {
            newstBo = (AutoLostJudgeOpeStatNewstGetBO)newstIt.next();
            if (newstBo.getFloorCd() == paramBo.getFloorCd()
                    && isStringEquals(newstBo.getFloorNm(), paramBo.getFloorNm())
                    && newstBo.getKsouchiRid() == paramBo.getKsouchiRid()
                    && isTimestampEquals(newstBo.getSikenLastMdt(), lostEntryBo.getSikenLastMdt())
                    && newstBo.getBsknSt() == lostEntryBo.getBsknSt()
                    && isStringEquals(newstBo.getSindanKeisokuNm(), lostEntryBo.getSindanKeisokuNm())
                    && isStringEquals(newstBo.getYoryo(), lostEntryBo.getYoryo())
                    && isTimestampEquals(newstBo.getSikenNextMdt(), lostEntryBo.getSikenNextMdt())
                    ) {
                if (MHH.isDebug()) {
                    MHH.debug("最新情報と今回抽出した項目が同じ為、自動劣化判定運転状態の登録を行いません。");
                }
                return;
            }
        }
        // 登録内容
        paramBo.setSikenLastMdt(lostEntryBo.getSikenLastMdt());
        paramBo.setBsknSt(lostEntryBo.getBsknSt());
        paramBo.setSindanKeisokuNm(lostEntryBo.getSindanKeisokuNm());
        paramBo.setYoryo(lostEntryBo.getYoryo());
        paramBo.setSikenNextMdt(lostEntryBo.getSikenNextMdt());
        paramBo.setRecUpdateId(FUNCTION_ID);
        AutoLostJudgeOpeStatEntryDAO dao = new AutoLostJudgeOpeStatEntryDAO(null);
        dao.insert(conn, paramBo);
    }


    // v3_1-437 削除開始
    ///**
    // * <p>[概 要] ユニット集計又は劣化試験情報取得からの要求であるかのチェックをします。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param conn データベースコネクション
    // * @param untngId 運転状態グループID
    // * @return チェックフラグ
    // * @throws SQLException データベースアクセスエラー
    // */
    //private int checkUnitLost(DBConnection conn, long untngId) throws SQLException {

    //    // チェックフラグ
    //    int checkFlg = 0;

    //    // ユニット集計のチェック
    //    WhereClause where = new WhereClause();
    //    where.longColumn("A_UNTNG_ID").equal(untngId);
    //    where.intColumn("A_YOUKYU_SBT").equal(YoukyuSbtConstants.OPE_STATE_INFO_COLLECT);
    //    where.stringColumn("A_GAMEN_ID").equal(UNIT_GAMEN);
    //    HintClause hint = new HintClause();
    //    hint.setComment(HINT_SEL);
    //    int count = 0;
    //    count = SimpleSQLExecuter.selectCount(conn, "E_REQUEST", where, hint);
    //    if (count != 0) {
    //        checkFlg = UNIT_FLG;
    //    }

    //    // 劣化試験情報取得のチェック
    //    where.clear();
    //    where.longColumn("A_UNTNG_ID").equal(untngId);
    //    where.intColumn("A_YOUKYU_SBT").equal(YoukyuSbtConstants.OPE_STATE_INFO_COLLECT);
    //    where.stringColumn("A_GAMEN_ID").equal(LOST_GAMEN);
    //    count = 0;
    //    count = SimpleSQLExecuter.selectCount(conn, "E_REQUEST", where, hint);
    //    if (count != 0) {
    //        checkFlg = LOST_FLG;
    //    }

    //    return checkFlg;
    //}
    // v3_1-437 削除終了

    /**
     * <p>[概 要] Stringをトリミングし、比較します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/16 v2_2-51 追加</p>
     * @param str1 比較対象文字列１
     * @param str2 比較対象文字列２
     * @return 同一であればtrue
     */
    private static boolean isStringEquals(String str1, String str2) {
        if ((str1 == null && str2 == null)
                || (str1 != null && str2 != null && str1.trim().equals(str2.trim()))) {
            return true;
        }
        return false;
    }

    /**
     * <p>[概 要] Timestampを比較します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/16 v2_2-51 追加</p>
     * @param time1 比較対象時間１
     * @param time2 比較対象時間２
     * @return 同一であればtrue
     */
    private static boolean isTimestampEquals(Timestamp time1, Timestamp time2) {
        if ((time1 == null && time2 == null)
                || (time1 != null && time2 != null && time1.equals(time2))) {
            return true;
        }
        return false;
    }

    /**
     * <p>[概 要] 定時起動からの運転状態情報収集要求が存在するかどうかのチェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2008/02/18 故障管理ID:0000442 対応により追加。</p>
     * @param conn DBConnection
     * @param sotiId 監視装置ID
     * @return 要求が存在する場合 true 要求が存在しない場合 false
     * @throws SQLException データベースのアクセスエラー
     */
    private boolean checkExistsRequest(DBConnection conn, String sotiId) throws SQLException {

        String[] gamenId = {
                GamenIdConstants.UNIT_GAMEN,
                GamenIdConstants.LOST_GAMEN,
                GamenIdConstants.BATT_GAMEN
        };

        WhereClause where = new WhereClause();
        where.intColumn("A_YOUKYU_SBT").equal(YoukyuSbtConstants.OPE_STATE_INFO_COLLECT);
        where.stringColumn("A_SOTI_ID").equal(sotiId);
        where.stringColumn("A_GAMEN_ID").in(gamenId);

        HintClause hint = new HintClause();
        hint.setComment(HINT_SEL);
        hint.setAccessPath("INDEX(E_REQUEST E_REQUEST_N6)");

        int count = SimpleSQLExecuter.selectCount(conn, "E_REQUEST", where, hint);

        if (MHH.isDebug()) {
            MHH.debug("取得件数 = " + count);
        }
        return (count > 0);
    }

    // v3_1-437 削除開始
    ///**
    // * <p>[概 要] DB検索結果がない場合のエラーログを出力します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param recvBo 運転状態情報要求
    // * @param table テーブル名
    // * @param key 検索キー
    // */
    //private static void writeDBErrorLog(OpeStatEndInfoBO recvBo, String table, String key) {
    //    ErrorLogHelper logHelper = new ErrorLogHelper();
    //    logHelper.setExecutorName(FUNCTION_NAME);
    //    logHelper.setUserId(recvBo.getUserId());
    //    logHelper.setMessageId(ERR_DB);
    //    logHelper.setMessageValues(new Object[]
    //        {table, key});
    //    logHelper.writeLog();
    //}
    // v3_1-437 削除終了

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
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(INFO_END);
        infoLogHelper.setMessageValues(new Object[]
            {FUNCTION_NAME});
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

    // 故障管理ID:0001668追加開始
    /**
     * <p>[概 要] 自動劣化判定運転状態への登録対象外とするため、
     *            開始終了ワード待ちステータスの更新を行います。</p>
     * <p>[詳 細] 開始ワード①、開始ワード②が連続していない場合、
     *            自動劣化判定運転状態への登録対象外とするため、
     *            開始終了ワード待ちステータスを終了ワード後に
     *            更新する。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void updEndedForWaitingStartWord2() {

        // 開始終了ワード待ちステータスが「開始ワード②待ち」の場合
        if (rekkaStartEndWordStat == WAITING_START_WORD_2) {
            // 開始終了ワード待ちステータスを「終了ワード後」に更新する。
            rekkaStartEndWordStat = ENDED;
            if (MHH.isDebug()) {
                MHH.debug("開始ワード②（形式２）でないため、開始終了ワード待ちステータスを["
                        + rekkaStartEndWordStat + "]に更新。");
            }
        }
    }

    /**
     * <p>[概 要] 自動劣化判定運転状態への登録対象かの判断を行うため、
     *            開始終了ワード待ちステータスの更新を行います。</p>
     * <p>[詳 細] 自動劣化判定運転状態への登録対象かの判断を行うため、
     *            開始終了ワード待ちステータスと情報番号をもとに
     *            開始終了ワード待ちステータスの更新を行う。</p>
     * <p>[備 考] 特にありません。</p>
     * @param infoNum 情報番号
     */
    private void updStartEndWordStat(int infoNum) {

        if (MHH.isDebug()) {
            MHH.debug("更新前 開始終了ワード待ちステータス = [" + rekkaStartEndWordStat + "], "
                    + "情報番号 = [" + infoNum + "]");
        }

        // 開始終了ワード待ちステータスが初期状態の場合
        // 開始終了ワード待ちステータスの更新は行わない。
        // (上記の場合、汎用コードマスタから開始終了ワードは取得していない)
        if (rekkaStartEndWordStat == INIT) {
            return;
        }

        // 開始終了ワード待ちステータスが開始ワード①待ち、または終了ワード後の場合
        if (rekkaStartEndWordStat == WAITING_START_WORD_1 || rekkaStartEndWordStat == ENDED) {

            // 運転状態情報１．情報番号が開始ワード①であった場合
            if (infoNum == startWord1InfoNum) {
                // 開始終了ワード待ちステータスを開始ワード②待ちに更新する。
                rekkaStartEndWordStat = WAITING_START_WORD_2;
            }

        // 開始終了ワード待ちステータスが開始ワード②待ちの場合
        } else if (rekkaStartEndWordStat == WAITING_START_WORD_2) {

            // 運転状態情報１．情報番号が開始ワード②であった場合
            if (infoNum == startWord2InfoNum) {
                // 開始終了ワード待ちステータスを終了ワード待ちに更新する。
                rekkaStartEndWordStat = WAITING_END_WORD;

            // 運転状態情報１．情報番号が開始ワード②でなかった場合
            // かつ、運転状態情報１．情報番号が開始ワード①でなかった場合
            } else if (infoNum != startWord1InfoNum) {

                // 開始終了ワード待ちステータスを終了ワード後に更新する。
                rekkaStartEndWordStat = ENDED;
            }

        // 開始終了ワード待ちステータスが終了ワード待ちの場合
        } else if (rekkaStartEndWordStat == WAITING_END_WORD) {

            // 運転状態情報１．情報番号が終了ワードであった場合
            if (infoNum == endWordInfoNum) {
                // 開始終了ワード待ちステータスを終了ワード後に更新する。
                rekkaStartEndWordStat = ENDED;
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("更新後 開始終了ワード待ちステータス = [" + rekkaStartEndWordStat + "]");
        }
    }

    // 故障管理ID:0001668追加終了
}
/*
 * $Log: GetCompAcceptBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
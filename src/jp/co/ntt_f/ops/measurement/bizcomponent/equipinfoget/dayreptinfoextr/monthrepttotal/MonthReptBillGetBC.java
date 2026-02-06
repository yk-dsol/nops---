package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.dayreptinfoextr.monthrepttotal;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.timer.AbstractTimeoutMessage;
import jp.co.ntt_f.ops.base.message.timer.ITimeoutMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.common.util.db.OpcStateManager;
import jp.co.ntt_f.ops.measurement.bizcomponent.base.AbstractMeasurementBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 月報集計用ビルＩＤリスト取得クラスです。</p>
 * <p>[詳 細] 月報集計処理用ビルＩＤリストを取得します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 平田 幸士
 */
public class MonthReptBillGetBC extends AbstractMeasurementBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonthReptBillGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行処理名です。
     */
    private static final String FUNCTION_NAME = "月報集計用ビルＩＤリスト取得";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "C0102";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(MonthReptBillGetBC.class);

    /**
     * 処理開始時のメッセージ ID です。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 処理終了時のメッセージ ID です。
     */
    private static final String INFO_END = "LZ00107";

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "MonthReptBillGetBC";

    /**
     * ２４時間を示します。
     */
    private static final long HOUR = 24L;

    /**
     * ６０分を示します。
     */
    private static final long MINUTE = 60L;

    /**
     * ６０秒を示します。
     */
    private static final long SECOND = 60L;

    /**
     * ミリ秒を示します。
     */
    private static final long MILISECOND = 1000L;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MonthReptBillGetBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MonthReptBillGetBC(BusinessComponentContext context) {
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
        AbstractTimeoutMessage req = (AbstractTimeoutMessage) context
                        .get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(INFO_START);
        infoLogHelper.setMessageValues(new Object[]{FUNCTION_NAME});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] 月報集計用ビルＩＤリスト取得を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 処理に失敗した場合
     * @throws EscapeBusinessComponentException 処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context) throws BusinessComponentException,
                    EscapeBusinessComponentException {
        // 要求電文受信
        MonthReptTotalStartReqBO reqBo = (MonthReptTotalStartReqBO) context
                        .get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);
        try {

            // DBコネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);
            // 激甚状態を取得
            int gekijin = OpcStateManager.getGekijinFlg(conn, reqBo.getOpcSbtCd());
            if (MHH.isDebug()) {
                MHH.debug("激甚状態 [" + gekijin + "]");
            }
            // 激甚状態が「切り替え・引渡し中」もしくは、「切り戻し・引き取り中」の場合
            if ((gekijin == GekijinFlgConstants.CHANGE_DELIVERY)
                            || (gekijin == GekijinFlgConstants.CHANGE_RECEIPT)) {
                // 処理を終了する（再スケジュールしない）
                return;
            }

            // 汎用コードマスタ検索（月報集計用の日報情報対象日数を取得）
            Iterator itsindantime;
            String fromday = null;
            itsindantime = MultipurpCodeManager.getMultipurpCodeIt(conn,
                            MultipurpCodeManager.DAYREPORT_DAYS);
            if (itsindantime != null) {
                HashMap data = (HashMap) itsindantime.next();
                fromday = ((String) data.get(MultipurpCodeManager.CODE_PROP1));
            } else {
                // 該当データ無しの場合、エラーログを出力して終了処理
                // エラーログ出力
                String table = "E_MULTIPURP_CODE";
                String key = "A_MULTCODE_ID = "
                            + MultipurpCodeManager.DAYREPORT_DAYS;
             MonthReptTotalUtil.writeErrorLogMsg(FUNCTION_NAME, reqBo.getUserId(), table, key);
                return;
            }

            // 月報集計用ビルＩＤを取得
            DayReptInfoRecGetBO nippoBO = new DayReptInfoRecGetBO();
            DayReptInfoBillGetDAO billGetDAO = new DayReptInfoBillGetDAO(reqBo.getUserId());
            // 計測日（FROM）の設定（現在日－日報情報対象日数で、時分秒は０を設定）
            GregorianCalendar current = new GregorianCalendar();
            GregorianCalendar timestp = (GregorianCalendar) current.clone();
            Timestamp keisokuDtFrom = new Timestamp((timestp.getTimeInMillis())
                            - (Long.parseLong(fromday) * HOUR * MINUTE * SECOND * MILISECOND));
            keisokuDtFrom = MonthReptTotalUtil.convertKeisokuDtForSel(keisokuDtFrom);
            if (MHH.isDebug()) {
                MHH.debug("計測日（FROM）" + keisokuDtFrom.toString());
            }
            nippoBO.setKeisokuDtFrom(keisokuDtFrom);
            // 計測日（TO）の設定（システム日付の時分秒は０を設定）
            Timestamp keisokuDtTo = MonthReptTotalUtil.convertKeisokuDtForSel(new Timestamp(
                            (timestp.getTimeInMillis())));
            nippoBO.setKeisokuDtTo(keisokuDtTo);
            ArrayList result = (ArrayList)billGetDAO.select(conn, nippoBO);

            // 月報集計用データリストをコンテキストに設定する。
            context.put(DayReptInfoRecGetBO.PARAM_KEY, nippoBO);
            context.put(DayReptInfoRecGetBO.BILL_ID_KEY, result);

        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (ParseException e) {
            // 変数型変換異常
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
        AbstractTimeoutMessage req = (AbstractTimeoutMessage) context
                        .get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(INFO_END);
        infoLogHelper.setMessageValues(new Object[]{FUNCTION_NAME});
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
 * $Log: MonthReptBillGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
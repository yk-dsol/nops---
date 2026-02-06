package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdisp;

import java.sql.SQLException;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.OrderByClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.IScrInitInfoGetRsltBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.ListInfoBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 画面初期情報取得処理ビジネスコンポネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public class ScrInitInfoGetBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ScrInitInfoGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(ScrInitInfoGetBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "画面初期情報取得処理ビジネスコンポネント";


    /**
     * 画面初期情報取得処理実行パラメータのバインドキーです。
     * <code>ScrInitInfoGetBC</code> を実行する際は
     * <code>BusinessComponentContext</code> に
     * このバインドキーで必ず設定する必要があります。
     */
    static final String REQUEST_BO_KEY = "ScrInitInfoGetBO";

    /**
     * 画面初期情報取得処理結果のバインドキーです。
     * <code>ScrInitInfoGetBC</code> を実行した後 <code>BusinessComponentContext</code>
     * からこのバインドキーで取得してください。
     */
    static final String RESPONSE_BO_KEY = "ScrInitInfoGetRsltBO";

    /**
     * 初期情報取得処理で検索結果が該当データなしの場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_CC01006 = "CC01006";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext ビジネスコンポネントコンテキスト
     */
    public ScrInitInfoGetBC(BusinessComponentContext componentContext) {

        super(componentContext);
    }


    /**
     * <p>[概 要] 画面初期情報取得処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException,
                    EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }
        try {

            // 画面初期情報取得処理結果を取得
            IScrInitInfoGetRsltBO rsltBO = (IScrInitInfoGetRsltBO) context
                            .get(RESPONSE_BO_KEY);

            // ＤＢコネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            MHH.debug("定間隔計測取得間隔（時間）取得開始");

            // 汎用コードマスタから定間隔計測取得間隔（時間「秒単位」）を取得
            String intervalSecond = MultipurpCodeManager.getMultipurpCode(conn,
                            MultipurpCodeManager.CONTROL_FUNC_GET_INTERVAL,
                            "11", MultipurpCodeManager.CODE_PROP1);

            MHH.debug("定間隔計測取得間隔（時間）取得終了");

            if (MHH.isDebug()) {
                MHH.debug("定間隔計測取得間隔（時間「秒単位」）[" + intervalSecond + "]");
            }

            long intervalSec = NullValueConstants.LONG_NULL;
            if (intervalSecond != null) {
                // 該当データありの場合
                try {
                    intervalSec = Long.parseLong(intervalSecond);
                } catch (NumberFormatException e) {
                    // 数値への変換失敗
                }
            }

            if (intervalSec == NullValueConstants.LONG_NULL) {
                // 定間隔計測取得間隔取得失敗
                // 画面初期情報取得処理ビジネストランザクションで処理結果取得
                AbstractCsMessage responseBO = (AbstractCsMessage) rsltBO;
                // 警告情報を結果電文へ格納
                responseBO.setDialogMessageId(MESSAGE_ID_CC01006);
                responseBO.setDialogMessage(MessageHandlerUtil.getMessage(MESSAGE_ID_CC01006));
                responseBO.setProcessResult(ProcessResultConstants.ERROR);
                if (MHH.isDebug()) {
                    MHH.debug("画面初期情報取得処理結果：" + responseBO.toString());
                }
                // 結果電文をコンポーネントコンテキストに格納
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, responseBO);
                // 失敗
                throw new EscapeBusinessComponentException();
            }

            // 定間隔計測取得間隔（秒単位）を設定
            rsltBO.setRegIntMeasInterval(intervalSec);

            // 汎用コードマスタから定時計測起動調整時間を取得

            // ビルランクリスト情報を設定
            rsltBO.setBlrankListInfoBO(getListInfo(conn,
                            MultipurpCodeManager.BILL_RANK));
            // 監視収容状態リスト情報を設定
            rsltBO.setMonitorReceptStatListInfoBO(getListInfo(conn,
                            MultipurpCodeManager.MONITOR_HOLD_STATUS));
            // 設備状態リスト情報を設定
            rsltBO.setEquipStatListInfoBO(getListInfo(conn,
                            MultipurpCodeManager.REGINT_EQUIPMENT_STATUS));

            // 処理結果
            ((AbstractCsMessage)rsltBO).setProcessResult(ProcessResultConstants.NORMAL);

            if (MHH.isDebug()) {
                MHH.debug("画面初期情報取得処理結果：" + rsltBO.toString());
            }

        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
        }
        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "終了");
        }
    }


    /**
     * <p>[概 要] リスト情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>MultipurpCodeManager.BILL_RANK
     * @param conn DBConnection
     * @param multcodeId A_MULTCODE_ID
     * @return ビルランクリスト情報
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private ListInfoBO[] getListInfo(DBConnection conn, String multcodeId)
                    throws SQLException {

        MHH.debug("リスト情報取得開始");

        HintClause hintClauseSel = new HintClause();
        SelectClause selClause = new SelectClause();

        // 取得列
        selClause.column("A_CODE_PROP");
        selClause.column("A_CODE_PROP_NM");

        // 検索条件
        WhereClause where = new WhereClause();
        where.stringColumn("A_MULTCODE_ID").equal(multcodeId);
        where.timestampColumn("A_YUKO_FROM_DT").lessThanEqualSysdate();
        where.timestampColumn("A_YUKO_END_DT").greaterThanSysdate();

        // ソート順
        OrderByClause ordClause = new OrderByClause();
        ordClause.column("A_HYOUJI_NO").asc();

        // 実行
        Collection rec = SimpleSQLExecuter.select(conn, "E_MULTIPURP_CODE",
                        selClause, where, ordClause, hintClauseSel);

        ListInfoBO[] bo = null;
        if (rec != null) {
            int size = rec.size();
            bo = new ListInfoBO[size];
            Iterator iterator = rec.iterator();
            for (int i = 0; iterator.hasNext(); i++) {
                HashMap map = (HashMap) iterator.next();
                bo[i] = new ListInfoBO();
                try {
                    int code = Integer
                                    .parseInt((String) map.get("A_CODE_PROP"));
                    bo[i].setCd(code);
                } catch (NumberFormatException e) {
                }

                String name = (String) map.get("A_CODE_PROP_NM");
                bo[i].setNm(name);
            }
        }

        MHH.debug("リスト情報終了");

        return bo;
    }


    /**
     * <p>[概 要] 機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機能名
     */
    public String getFunctionName() {

        return FUNCTION_NAME;
    }
}

/*
 * $Log: ScrInitInfoGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
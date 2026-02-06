package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.dispmonitorsttnmonitorterm;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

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
//CWK2-0176MA 削除行
//import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.dispmonitorsttnmonitorterm.DispMonitorSttnMonitorTermBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 監視状況表示画面 初期表示情報取得ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] CWK2-0176MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 八木橋 学
 * @author 2006/09/26 重井 真 CWK2-0176MA 故障対応
 * @see AbstractPublishingBC
 */
public final class DispMonitorSttnMonitorTermInitBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DispMonitorSttnMonitorTermInitBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(DispMonitorSttnMonitorTermInitBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "DISP_MONITOR_STTN_MONITOR_TERM_INIT_BC";

    /**
     * プログラム名です。
     */
    private static final String PGNAME = "DispMonitorSttnMonitorTermInitBC";

    /**
     * 初期情報取得に失敗した場合に出力する画面用のメッセージIDです。
     */
    private static final String GET_INIT_INFO_ERROR = "CB01001";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public DispMonitorSttnMonitorTermInitBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("Start:" + FUNCTION_NAME);
        }
        try {
            // コネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
            AbstractCsMessage req = (AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
            // 電文返信用BOの作成
            DispMonitorSttnMonitorTermBO dispTermMonitorBo = new DispMonitorSttnMonitorTermBO();
            dispTermMonitorBo = (DispMonitorSttnMonitorTermBO)req;

            if (req != null) {
                dispTermMonitorBo.setUserId(req.getPersonalUserId());
            }

            //SimpleSQLExecuterの準備
            SelectClause selClause  = new SelectClause();
            WhereClause whereClause = new WhereClause();
            HintClause hintClause   = new HintClause();
            OrderByClause ordClause = new OrderByClause();

            /*
             * SELECT : パターン名称と修正フラグの取得
             */
            //初期化
            selClause.clear();
            whereClause.clear();
            ordClause.clear();
            hintClause.clear();
            //更新する値を設定
            selClause.column("A_KANSIP_NM");
            selClause.column("A_KANSIP_HENKO_FLG");
            //ヒント句を設定
            hintClause.setComment(PGNAME);
            //条件を設定
            whereClause.stringColumn("A_KANSIP_CD").equal("0");
            //検索処理実行
            Iterator it = SimpleSQLExecuter.select(
                    conn, "E_KANSI_PTN", selClause, whereClause, ordClause, hintClause).iterator();
            HashMap data = (HashMap)it.next();
            dispTermMonitorBo.setPattern((String)data.get("A_KANSIP_NM"));
            dispTermMonitorBo.setRevFlg(((BigDecimal)(data.get("A_KANSIP_HENKO_FLG"))).toString());

            /*
             * SELECT : テーブルデータの取得
             */
            // 画面テーブル初期表示情報取得処理
            SelectDispMonitorSttnMonitorTermInitInfoDAO termMonitorDao
                = new SelectDispMonitorSttnMonitorTermInitInfoDAO(req.getPersonalUserId(), dispTermMonitorBo);

            //画面テーブル初期表示情報のセット
            dispTermMonitorBo.setDetail((List)termMonitorDao.select(conn, dispTermMonitorBo));
            if (MHH.isDebug()) {
                MHH.debug("検索取得データ");
                    MHH.debug(dispTermMonitorBo.getDetail().toString());
            }
            //端末構成が１件も取得できない場合、エラー
            if (dispTermMonitorBo.getDetail().isEmpty()) {
                //エラー電文
                dispTermMonitorBo.setDialogMessageId(GET_INIT_INFO_ERROR);
                dispTermMonitorBo.setDialogMessage(MessageHandlerUtil.getMessage(GET_INIT_INFO_ERROR));
                dispTermMonitorBo.setProcessResult(ProcessResultConstants.ERROR);
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, dispTermMonitorBo);
                //CWK2-0176MA 削除行
                //writeFatalLog(dispTermMonitorBo);
                throw new EscapeBusinessComponentException();
            }

            //端末グループ情報のセット
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, dispTermMonitorBo);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug("End:" + FUNCTION_NAME);
        }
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
     * <p>[概 要] 異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0176MA 対応により削除。</p>
     * @param bo 共有オブジェクト格納オブジェクト
     */
//    private void writeFatalLog(DispMonitorSttnMonitorTermBO bo) {
//        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
//        logHelper.setExecutorName(FUNCTION_NAME);
//        logHelper.setUserId(bo.getPersonalUserId());
//        logHelper.setMessageId(bo.getDialogMessageId());
//        logHelper.writeLog();
//    }
}

/*
 * $Log: DispMonitorSttnMonitorTermInitBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
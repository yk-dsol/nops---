package jp.co.ntt_f.ops.operation.bizcomponent.support.common.supportopcchange;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.support.common.SupportOpcChangeBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] OPC表示区分変更機能BCです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/04/24 内海 淳 初版
 */
public class SupportOpcChangeBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportOpcChangeBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "OPC表示区分変更機能";

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "SupportOpcChangeBC";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createInsHintComment(PG_NAME);

    /**
     * ヒント句 (UPDATE) です。
     */
    private static final String HINT_UPD = DBUtil.createInsHintComment(PG_NAME);

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SupportOpcChangeBC.class);

    /**
     * DB更新競合の場合のメッセージIDです。
     */
    private static final String ERROR_ID_LOCK = "CZ00120";

    /**
     * DBエラーの場合のメッセージIDです。
     */
    private static final String ERROR_ID_DB = "CZ00101";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SupportOpcChangeBC() {
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SupportOpcChangeBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] OPC表示区分変更処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 設備監視側装置判定処理に失敗した場合
     * @throws EscapeBusinessComponentException 設備監視側装置判定処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        // リクエストBOを取得します
        SupportOpcChangeBO reqBo = (SupportOpcChangeBO)context.get(SupportOpcChangeBO.REQUEST_MESSAGE_KEY);

        try {
            if (MHH.isDebug()) {
                MHH.debug("■OPC表示区分変更機能 START");
            }

            // コネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // 存在チェック
            reqBo.setTaiouNo(doTaiouChk(conn, reqBo));

            if (reqBo.getTaiouNo() != null) {
                // 更新処理
                int iReturn = doTaiouUpd(conn, reqBo);
                if (iReturn == 0) {
                    if (MHH.isDebug()) {
                        MHH.debug("□更新対象無し");
                    }
                    if (MHH.isDebug()) {
                        MHH.debug("■OPC表示区分変更機能 END");
                    }
                    return;
                }
            }

            // ステータス設定
            reqBo.setStatus(SupportOpcChangeBO.STATUS_OK);

            if (MHH.isDebug()) {
                MHH.debug("■OPC表示区分変更機能 END");
            }
        } catch (SQLException e) {
            if (e.getErrorCode() == 54) {
                reqBo.setProcessResult(ProcessResultConstants.ERROR);
                reqBo.setDialogMessageId(ERROR_ID_LOCK);
                reqBo.setDialogMessage(MessageHandlerUtil.getMessage(ERROR_ID_LOCK));
            } else {
                reqBo.setProcessResult(ProcessResultConstants.ERROR);
                reqBo.setDialogMessageId(ERROR_ID_DB);
                reqBo.setDialogMessage(MessageHandlerUtil.getMessage(ERROR_ID_DB, new String[]{"" + e.getErrorCode()}));
            }
            // ステータス設定
            reqBo.setStatus(SupportOpcChangeBO.STATUS_NG);
            // データベースアクセスエラー
            throw new BusinessComponentException(e.getMessage(), e);
        } finally {
            context.put(SupportOpcChangeBO.RESPONSE_MESSAGE_KEY, reqBo);
        }
    }

    /**
     * <p>[概 要] 対応基本情報の存在チェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応番号
     * @param conn コネクション
     * @param reqBo リクエストBO
     * @throws SQLException SQL例外
     */
    private String doTaiouChk(DBConnection conn, SupportOpcChangeBO reqBo)
            throws SQLException {

        // BO
        if (MHH.isDebug()) {
            MHH.debug("#####対応基本取得処理(SQL実行) START");
        }

        SelectClause selClause = new SelectClause();
        WhereClause where = new WhereClause();
        HashMap data = null; //取得データ
        HintClause hintClauseSel = new HintClause();
        hintClauseSel.setComment(HINT_SEL);

        selClause.clear();
        where.clear();
        // 項目
        selClause.setDistinct(true);

        selClause.column("A_TAIOU_NO");

        // 検索条件
        where.longColumn("A_TAIOU_ID").equal(reqBo.getTaiouId());

        // 処理実行
        Iterator it = SimpleSQLExecuter.select(conn, "E_TAIOU", selClause, where
                , hintClauseSel).iterator();
        if (it.hasNext()) {
            data = (HashMap)it.next();

            if (data.get("A_TAIOU_NO") != null) {
                return data.get("A_TAIOU_NO").toString();
            }
        }
        return null;
    }

    /**
     * <p>[概 要] 対応基本情報の更新処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 更新結果
     * @param conn コネクション
     * @param reqBo リクエストBO
     * @throws SQLException SQL例外
     */
    private int doTaiouUpd(DBConnection conn, SupportOpcChangeBO reqBo)
            throws SQLException {

        // SQL生成部品
        UpdateClause updClause = new UpdateClause();
        WhereClause updWhere = new WhereClause();
        HintClause hint = new HintClause();

        // ヒント句
        hint.setComment(HINT_UPD);
        // 更新項目
        updClause.intColumn("A_OPC_HYOUJI_FLG").setValue(reqBo.getOpsDispKbn());
        updClause.timestampColumn("A_REC_TIMESTAMP").setValue(new Timestamp(new Date().getTime()));
        if (reqBo.getTaiouUserId() != null) {
            updClause.stringColumn("A_REC_UPDATE_ID").setValue(reqBo.getTaiouUserId());
        }

        // 更新条件
        updWhere.longColumn("A_TAIOU_ID").equal(reqBo.getTaiouId());

        // 処理実行
        return SimpleSQLExecuter.update(conn, "E_TAIOU", updClause, updWhere, hint, true);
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
 * $Log: SupportOpcChangeBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

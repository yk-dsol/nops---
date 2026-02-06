package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdisp;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.InsertClause;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.db.OrderByClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.DelTaishoFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OracleErrCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.SnapSbtConstants;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.EquipStatTmpRecReplyMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.EquipStatTmpRecReqMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 設備状態一時記録処理ビジネスコンポネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public class EquipStatTmpRecBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipStatTmpRecBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(EquipStatTmpRecBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "設備状態一時記録処理ビジネスコンポネント";

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "EquipStatTmpRecBC";

    /**
     * 一時記録スナップ情報更新中の場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_CC01004 = "CC01004";

    /**
     * 正常終了の場合のメッセージIDです。
     */
    private static final String MESSAGE_ID_CZ00015 = "CZ00015";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext ビジネスコンポネントコンテキスト
     */
    public EquipStatTmpRecBC(BusinessComponentContext componentContext) {

        super(componentContext);
    }


    /**
     * <p>[概 要] 設備状態一時記録処理を実行します。</p>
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

            // 設備状態一時記録要求電文を取得
            EquipStatTmpRecReqMsgBO requestBO = (EquipStatTmpRecReqMsgBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

            // 設備状態一時記録応答電文を取得
            EquipStatTmpRecReplyMsgBO responseBO
                                = (EquipStatTmpRecReplyMsgBO)context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

            // DBコネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // スナップグループ管理登録
            long snapGid = insertSnapG(conn, requestBO);

            // 定間隔計測スナップ登録
            long teikanSnapId = insertTeikanSnap(conn, requestBO, snapGid);

            // 定間隔計測値スナップ登録
            SnapEntryReqBO snapEntryBO = new SnapEntryReqBO();
            snapEntryBO.setBillId(requestBO.getBillId());
            snapEntryBO.setSnapGid(snapGid);
            snapEntryBO.setTeikanSnapId(teikanSnapId);
            snapEntryBO.setKojinUserId(requestBO.getPersonalUserId());
            RegIntMeasValSnapEntryDAO regIntEntryDAO = new RegIntMeasValSnapEntryDAO(requestBO.getUserId());
            regIntEntryDAO.insert(conn, snapEntryBO);

            // 発生中警報スナップ登録
            UdgenAlarmSnapEntryDAO udgenEntryDAO = new UdgenAlarmSnapEntryDAO(requestBO.getUserId());
            udgenEntryDAO.insert(conn, snapEntryBO);

            // 運転時間スナップ登録
            OpeTimeSnapEntryDAO opeTimeEntryDAO = new OpeTimeSnapEntryDAO(requestBO.getUserId());
            opeTimeEntryDAO.insert(conn, snapEntryBO);

            // 一時記録情報取得
            List tmpRecList = getTmpRecInfo(requestBO, conn);
            if (tmpRecList.size() <= 4) {
                // 検索結果が4件以下の場合

                // 返却パラメータ設定
                responseBO.setProcessResult(ProcessResultConstants.NORMAL);
                responseBO.setDialogMessageId(MESSAGE_ID_CZ00015);
                responseBO.setDialogMessage
                    (MessageHandlerUtil.getMessage(MESSAGE_ID_CZ00015, new Object[]{"設備状態一時記録"}));

                // 処理終了(コミット)
                return;
            }

            // 削除対象スナップグループ管理IDを取得
            long delSnapGid = NullValueConstants.LONG_NULL;
            for (Iterator it = tmpRecList.iterator(); it.hasNext();) {
                Map tmpRec = (HashMap)it.next();
                long tmpSnapGid = ((BigDecimal)tmpRec.get("A_SNAP_GID")).longValue();
                if (snapGid != tmpSnapGid
                  && DelTaishoFlgConstants.FLAG_ON == ((BigDecimal)tmpRec.get("A_DEL_TAISHO_FLG")).intValue()) {
                    // 当処理で登録した以外のレコードで、且つ記録日時が当処理で登録した
                    // レコードの中で最古、且つ削除対象フラグが"対象"であるレコード
                    delSnapGid = tmpSnapGid;
                    break;
                }
            }

            // スナップグループ管理排他検索
            SnapGroupManageExclusSrchBO condBO = new SnapGroupManageExclusSrchBO();
            condBO.setSnapGid(delSnapGid);
            // 排他中かどうかのフラグ
            boolean isExclusion = false;
            List result = new ArrayList();
            try {

                SnapGroupManageExclusSrchDAO srchDAO = new SnapGroupManageExclusSrchDAO(requestBO.getUserId());
                result = (List)srchDAO.select(conn, condBO);

            } catch (SQLException e) {
                // データベース異常
                if (e.getErrorCode() == OracleErrCdConstants.ORA_00054) {
                    // 排他中の場合
                    isExclusion = true;
                } else {
                    throw new BusinessComponentException(e.getMessage(), e);
                }
            }

            if (result.size() == 0 || isExclusion) {
                // 該当データなし、または排他中の場合
                responseBO.setProcessResult(ProcessResultConstants.ERROR);
                responseBO.setDialogMessageId(MESSAGE_ID_CC01004);
                responseBO.setDialogMessage(MessageHandlerUtil.getMessage(MESSAGE_ID_CC01004));

                // 処理終了(ロールバック)
                throw new EscapeBusinessComponentException();
            }

            // 運転時間スナップ削除
            WhereClause where = new WhereClause();
            where.longColumn("A_SNAP_GID").equal(delSnapGid);
            HintClause hint = new HintClause();
            hint.setComment(DBUtil.createDelHintComment(PG_NAME));
            SimpleSQLExecuter.delete(conn, "E_UNTEN_TM_SNAP", where, hint);

            // 発生中警報スナップ削除
            SimpleSQLExecuter.delete(conn, "E_KEIHO_SNAP", where, hint);

            // 定間隔計測値スナップ削除
            deleteTeikanValSnap(conn, delSnapGid);

            // 定間隔計測スナップ削除
            SimpleSQLExecuter.delete(conn, "E_TEIKAN_SNAP", where, hint);

            // スナップグループ管理削除
            SimpleSQLExecuter.delete(conn, "E_SNAP_G", where, hint);

            // 返却パラメータ設定
            responseBO.setProcessResult(ProcessResultConstants.NORMAL);
            responseBO.setDialogMessageId(MESSAGE_ID_CZ00015);
            responseBO.setDialogMessage
                (MessageHandlerUtil.getMessage(MESSAGE_ID_CZ00015, new Object[]{"設備状態一時記録"}));

        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "終了");
        }
    }



    /**
     * <p>[概 要] スナップグループ管理に登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param requestBO 設備状態一時記録要求電文
     * @return スナップグループ管理ID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private long insertSnapG(DBConnection conn, EquipStatTmpRecReqMsgBO requestBO) throws SQLException {

        InsertClause insClause = new InsertClause();

        // スナップグループ管理IDをシーケンスから取得
        long snapGid = OracleSequenceGenerator.nextLongValue(conn, "A_SNAP_GID_SEQ");

        insClause.longColumn("A_SNAP_GID").setValue(snapGid);
        insClause.stringColumn("A_BILL_ID").setValue(requestBO.getBillId());
        insClause.stringColumn("A_SNAP_SBT").setValue(SnapSbtConstants.TEMP);
        insClause.stringColumn("A_STR_ID").setValue(requestBO.getUserId());
        insClause.stringColumn("A_STR_NM").setValue(requestBO.getStrNm());
        insClause.stringColumn("A_USER_NM").setValue(requestBO.getPersonalUserName());
        insClause.stringColumn("A_TERM_ID").setValue(requestBO.getTermId());
        insClause.timestampColumn("A_KIROKU_MDT").setSysdate();
        insClause.intColumn("A_DEL_TAISHO_FLG").setValue(DelTaishoFlgConstants.FLAG_ON);
        insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        insClause.stringColumn("A_REC_UPDATE_ID").setValue(requestBO.getPersonalUserId());

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createInsHintComment(PG_NAME));

        SimpleSQLExecuter.insert(conn, "E_SNAP_G", insClause, hint);

        return snapGid;

    }


    /**
     * <p>[概 要] 定間隔計測スナップに登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 記録日時の昇順でソートします。</p>
     * @param conn DBコネクション
     * @param requestBO 設備状態一時記録要求電文
     * @param snapGid スナップグループ管理ID
     * @return s定間隔計測スナップID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private long insertTeikanSnap(DBConnection conn, EquipStatTmpRecReqMsgBO requestBO, long snapGid)
                                                                                throws SQLException {

        InsertClause insClause = new InsertClause();

        // 定間隔計測スナップIDをシーケンスから取得
        long teikanSnapId = OracleSequenceGenerator.nextLongValue(conn, "A_TEIKAN_SNAP_ID_SEQ");

        insClause.longColumn("A_TEIKAN_SNAP_ID").setValue(teikanSnapId);
        insClause.longColumn("A_SNAP_GID").setValue(snapGid);
        insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        insClause.stringColumn("A_REC_UPDATE_ID").setValue(requestBO.getPersonalUserId());

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createInsHintComment(PG_NAME));

        SimpleSQLExecuter.insert(conn, "E_TEIKAN_SNAP", insClause, hint);

        return teikanSnapId;

    }


    /**
     * <p>[概 要] 一時記録情報の検索結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param requestBO 設備状態一時記録要求電文
     * @return 一時記録情報
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private List getTmpRecInfo(EquipStatTmpRecReqMsgBO requestBO, DBConnection conn) throws SQLException {

        SelectClause selClause = new SelectClause();
        selClause.column("A_SNAP_GID");
        selClause.column("A_KIROKU_MDT");
        selClause.column("A_DEL_TAISHO_FLG");

        WhereClause where = new WhereClause();
        where.stringColumn("A_BILL_ID").equal(requestBO.getBillId());
        where.stringColumn("A_SNAP_SBT").equal(SnapSbtConstants.TEMP);
        where.stringColumn("A_STR_ID").equal(requestBO.getUserId());

        OrderByClause orderBy = new OrderByClause();
        orderBy.column("A_KIROKU_MDT").asc();

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createSelHintComment(PG_NAME));

        return (List)SimpleSQLExecuter.select(conn, "E_SNAP_G", selClause, where, orderBy, hint);

    }


    /**
     * <p>[概 要] 定間隔計測値スナップを削除します。</p>
     * <p>[詳 細] 削除対象定間隔計測スナップIDは定間隔計測スナップテーブルから取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param delSnapGid 削除対象スナップグループ管理ID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void deleteTeikanValSnap(DBConnection conn, long delSnapGid) throws SQLException {

        // 削除対象定間隔計測スナップID取得
        SelectClause selClause = new SelectClause();
        selClause.column("A_TEIKAN_SNAP_ID");
        WhereClause where = new WhereClause();
        where.longColumn("A_SNAP_GID").equal(delSnapGid);
        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createSelHintComment(PG_NAME));
        List teikanSnapList = (List)SimpleSQLExecuter.select(conn, "E_TEIKAN_SNAP", selClause, where, hint);

        hint.clear();
        hint.setComment(DBUtil.createDelHintComment(PG_NAME));
        for (Iterator it = teikanSnapList.iterator(); it.hasNext();) {
            long delTeikanSnapId = ((BigDecimal)((HashMap)it.next()).get("A_TEIKAN_SNAP_ID")).longValue();
            // 定間隔計測値スナップ削除
            where.clear();
            where.longColumn("A_TEIKAN_SNAP_ID").equal(delTeikanSnapId);
            SimpleSQLExecuter.delete(conn, "E_TEIKAN_VAL_SNAP", where, hint);

        }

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
 * $Log: EquipStatTmpRecBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
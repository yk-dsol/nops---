package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.remotectrlsetupoutsdconnect;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.LogUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
// CWK2-0079 PT2 追加開始
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrloutsdconnect.TemptInfoGroupLockBO;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrloutsdconnect.TemptInfoGroupLockDAO;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrloutsdconnect.TemptInfoLockBO;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrloutsdconnect.TemptInfoLockDAO;
// CWK2-0079 PT2 追加終了
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 遠隔制御関係削除処理コンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/06/21 CWK2-0079 PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 平田 幸士
 * @author 2006/06/21 梅崎 聡 CWK2-0079 PT2 故障対応
 */
public class RemoteCtrlRelationDeleteBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemoteCtrlRelationDeleteBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "遠隔制御関係削除処理";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "D0103";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH
                = MessageHandlerUtil.getMessageHandlingHelper(RemoteCtrlRelationDeleteBC.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "RemoteCtrlRelationDeleteBC";

    /**
     * ヒント句 (DELETE) です。
     */
    private static final String HINT_DEL = DBUtil.createDelHintComment(PG_NAME);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public RemoteCtrlRelationDeleteBC(BusinessComponentContext context) {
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

        // 遠隔制御関係削除要求電文の取得
        RemoteCtrlRelationDeleteBO deleteBO =
            (RemoteCtrlRelationDeleteBO) context.get(RemoteCtrlRelationDeleteBO.PARAM_KEY);

        // ＤＢコネクションの取得
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("***** 遠隔制御関係削除要求電文 *****");
            MHH.debug(deleteBO.toString());
        }

        long ondgId = deleteBO.getOndgId();
        if (ondgId != NullValueConstants.LONG_NULL) {
            // 該当する温度情報と温度情報Ｇレコードを削除します
            deleteOndRec(conn, deleteBO);
        }

        long youkyukId = deleteBO.getYoukyukId();
        if (youkyukId != NullValueConstants.LONG_NULL) {
            // 該当する制御依頼レコードを削除します
            deleteSeigyoReq(conn, deleteBO);
        }
    }

    /**
     * <p>[概 要] 温度情報と温度情報Ｇレコードを削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param deleteBO 遠隔制御関係削除要求電文
     */
    private void deleteOndRec(DBConnection conn, RemoteCtrlRelationDeleteBO deleteBO) {

        try {
            // CWK2-0079 PT2 追加開始
            // 温度情報グループレコードロック
            TemptInfoGroupLockBO temptInfoGroupLockBO = new TemptInfoGroupLockBO();
            temptInfoGroupLockBO.setOndgId(deleteBO.getOndgId());
            TemptInfoGroupLockDAO temptInfoGroupLockDAO = new TemptInfoGroupLockDAO(deleteBO.getUserId());
            temptInfoGroupLockDAO.select(conn, temptInfoGroupLockBO);

            // 温度情報レコードロック
            TemptInfoLockBO temptInfoLockBO = new TemptInfoLockBO();
            temptInfoLockBO.setOndgId(deleteBO.getOndgId());
            TemptInfoLockDAO temptInfoLockDAO = new TemptInfoLockDAO(deleteBO.getUserId());
            temptInfoLockDAO.select(conn, temptInfoLockBO);
            // CWK2-0079 PT2 追加終了

            // 温度情報レコードを削除する
            WhereClause where = new WhereClause();
            HintClause hint = new HintClause();
            hint.setComment(HINT_DEL);
            where.longColumn("A_ONDG_ID").equal(deleteBO.getOndgId());
            SimpleSQLExecuter.delete(conn, "E_ONDO", where, hint);

            // 温度情報Ｇレコードを削除する
            where = new WhereClause();
            hint = new HintClause();
            hint.setComment(HINT_DEL);
            where.longColumn("A_ONDG_ID").equal(deleteBO.getOndgId());
            SimpleSQLExecuter.delete(conn, "E_ONDOGROUP", where, hint);

        } catch (SQLException e) {
            // データベース異常
            FatalErrorLogHelper logHelper = LogUtil.createFatalErrorLogHelper
                                (FUNCTION_NAME, deleteBO.getUserId(),
                                    new BusinessComponentException(e.getMessage(), e));
            logHelper.writeLog();
        }
    }

    /**
     * <p>[概 要] 制御依頼レコードを削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param deleteBO 遠隔制御関係削除要求電文
     */
    private void deleteSeigyoReq(DBConnection conn, RemoteCtrlRelationDeleteBO deleteBO) {

        try {
            // 制御依頼レコードを削除する
            WhereClause where = new WhereClause();
            HintClause hint = new HintClause();
            hint.setComment(HINT_DEL);
            where.longColumn("A_YOUKYUK_ID").equal(deleteBO.getYoukyukId());
            SimpleSQLExecuter.delete(conn, "E_SEIGYO_REQ", where, hint);

        } catch (SQLException e) {
            // データベース異常
            FatalErrorLogHelper logHelper = LogUtil.createFatalErrorLogHelper
                                (FUNCTION_NAME, deleteBO.getUserId(),
                                    new BusinessComponentException(e.getMessage(), e));
            logHelper.writeLog();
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
}

/*
 * $Log: RemoteCtrlRelationDeleteBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.entrycustterm;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.entrycustterm.EntryCustTermBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;

/**
 * <p>[概 要] お客様端末削除処理ビジネスコンポーネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2017/06/27 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.5 $</p>
 * @author 服部 真一
 * @author 2017/06/27 田頭 翼 III-V1-5-1 変更
 */
public final class EntryCustTermDelBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EntryCustTermDelBC.java,v 1.5 2017/06/27 01:09:42 t.tagashira Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ENTRY_CUST_TERM_DEL_BC";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(EntryCustTermDelBC.class);

    /**
     * ヒント句(DELETE)です。
     */
    private String hintComment = DBUtil.createDelHintComment("EntryCustTermDelBC");

    /**
     * 端末状態ＣＤ格納リストです。
     */
    private List termPosCdList = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newContext 共有オブジェクト格納オブジェクト
     */
    public EntryCustTermDelBC(BusinessComponentContext newContext) {
        super(newContext);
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
        try {
            if (MHH.isDebug()) {
                MHH.debug("ENTRY_CUST_TERM_DEL_BC お客様端末削除処理 :");
            }
            // コネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
            AbstractCsMessage reqAbstractCsMessage = (AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
            EntryCustTermBO custBo = new EntryCustTermBO();
            custBo = (EntryCustTermBO)reqAbstractCsMessage;
            if (reqAbstractCsMessage != null) {
                custBo.setUserId(reqAbstractCsMessage.getUserId());
            }
            // お客様端末登録処理
            HintClause hintClause = new HintClause();
            WhereClause whereClause = new WhereClause();
            // III-V1-5-1 修正開始
            // DBLINK名の設定
            //DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
            // DBLINK名
            //String dbLinkNm = dscProxy.getEastAndWestDbLinkName();
            String dbLinkNm = conn.getDbLinkName();
            // III-V1-5-1 修正終了
            // 端末管理（端末状態）情報取得
            SelectEntryCustTermStateInfoDAO getCustTermStatDao =
                new SelectEntryCustTermStateInfoDAO(reqAbstractCsMessage.getPersonalUserId());
            termPosCdList = new ArrayList();
            termPosCdList = (List)getCustTermStatDao.select(conn, custBo);
            // 端末状態が監視中で監視中確認ダイアログ未確認の場合、確認ダイアログを生成
            if (!termPosCdList.isEmpty() && custBo.getTermStatFlg() == 0) {
                custBo.setDialogMessageId("CB11003");
                return;
            } else {
                custBo.setTermStatFlg(0);
                custBo.setDialogMessageId("");
            }
            // 接続センタの削除
            whereClause.clear();
            hintClause.clear();
            hintClause.setComment(hintComment);
            // 条件を設定
            whereClause.stringColumn("A_TERM_ID").equal(custBo.getTermManageId());
            // お客様用個別区域Enからの削除
            SimpleSQLExecuter.delete(conn, "E_OK_KOAREA", whereClause, hintClause);
            // お客様用個別区域スナップEnからの削除
            SimpleSQLExecuter.delete(conn, "E_OK_KOAREA_SNAP", whereClause, hintClause);
            // お客様用監視区域設定Enからの削除
            SimpleSQLExecuter.delete(conn, "E_OK_KAN_AREA", whereClause, hintClause);
            // お客様用ビル資産管理会社Enからの削除
            SimpleSQLExecuter.delete(conn, "E_OK_BILL_SISN", whereClause, hintClause);
            // お客様用監視設備資産管理会社Enからの削除
            SimpleSQLExecuter.delete(conn, "E_OK_KAN_SET_SISN", whereClause, hintClause);
            // 他社資産設定Enからの削除Enからの削除
            SimpleSQLExecuter.delete(conn, "E_TAS_SIS", whereClause, hintClause);
            // 他社資産エンジン設定解除Enからの削除
            SimpleSQLExecuter.delete(conn, "E_TAS_SISENG_KAI", whereClause, hintClause);
            // 他社資産エンジン設定解除スナップEnからの削除
            SimpleSQLExecuter.delete(conn, "E_TAS_SISENG_KAI_SNAP", whereClause, hintClause);
            whereClause.clear();
            // ユーザ区分ＣＤ
            whereClause.intColumn("A_USERKBN_CD").equal(UserDivCdConstants.CUSTOMER_USER);
            // 端末管理ＩＤ
            whereClause.stringColumn("A_TERM_ID").equal(custBo.getTermManageId());
            // 端末管理Enからの削除
            SimpleSQLExecuter.delete(conn, "E_TERM", whereClause, hintClause);
            // 監視端子種別Enからの削除
            SimpleSQLExecuter.delete(conn, "E_KANSI_TIKISBT", whereClause, hintClause);
            // 監視警報種別Enからの削除
            SimpleSQLExecuter.delete(conn, "E_KANSI_KEIHOSBT", whereClause, hintClause);
            // ユーザEnからの削除
            SimpleSQLExecuter.delete(conn, "E_USER", whereClause, hintClause);
            // 対向センタの削除
            if (!custBo.isOperationFlg()) {

                //DBLINKフラグを立てる
                dblinkFlg = new Boolean(true);

                whereClause.clear();
                hintClause.clear();
                hintClause.setComment(hintComment);
                // 条件を設定
                whereClause.stringColumn("A_TERM_ID").equal(custBo.getTermManageId());
                SimpleSQLExecuter.delete(conn, "E_OK_KOAREA@" + dbLinkNm, whereClause, hintClause);
                SimpleSQLExecuter.delete(conn, "E_OK_KOAREA_SNAP@" + dbLinkNm, whereClause, hintClause);
                SimpleSQLExecuter.delete(conn, "E_OK_KAN_AREA@" + dbLinkNm, whereClause, hintClause);
                SimpleSQLExecuter.delete(conn, "E_OK_BILL_SISN@" + dbLinkNm, whereClause, hintClause);
                SimpleSQLExecuter.delete(conn, "E_OK_KAN_SET_SISN@" + dbLinkNm, whereClause, hintClause);
                SimpleSQLExecuter.delete(conn, "E_TAS_SIS@" + dbLinkNm, whereClause, hintClause);
                SimpleSQLExecuter.delete(conn, "E_TAS_SISENG_KAI@" + dbLinkNm, whereClause, hintClause);
                SimpleSQLExecuter.delete(conn, "E_TAS_SISENG_KAI_SNAP@" + dbLinkNm, whereClause, hintClause);
                // 条件を設定
                whereClause.clear();
                whereClause.intColumn("A_USERKBN_CD").equal(UserDivCdConstants.CUSTOMER_USER);
                whereClause.stringColumn("A_TERM_ID").equal(custBo.getTermManageId());
                SimpleSQLExecuter.delete(conn, "E_TERM@" + dbLinkNm, whereClause, hintClause);
                SimpleSQLExecuter.delete(conn, "E_KANSI_TIKISBT@" + dbLinkNm, whereClause, hintClause);
                SimpleSQLExecuter.delete(conn, "E_KANSI_KEIHOSBT@" + dbLinkNm, whereClause, hintClause);
                SimpleSQLExecuter.delete(conn, "E_USER@" + dbLinkNm, whereClause, hintClause);
            }
            //返信用電文のセット
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, custBo);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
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
 * $Log: EntryCustTermDelBC.java,v $
 * Revision 1.5  2017/06/27 01:09:42  t.tagashira
 * DBLink名取得方法の変更
 *
 */

package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.entrycustterm;

import java.sql.SQLException;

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
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.entrycustterm.EntryCustTermBO;

/**
 * <p>[概 要] お客様端末名更新処理ビジネスコンポーネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2017/06/05 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.7 $</p>
 * @author 服部 真一
 * @author 2017/06/27 田頭 翼 III-V1-5-1 変更
 */
public final class EntryCustTermUpdNmBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EntryCustTermUpdNmBC.java,v 1.7 2017/06/28 01:24:14 t.tagashira Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ENTRY_CUST_TERM_UPD_NM_BC";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(EntryCustTermUpdNmBC.class);

    /**
     * ヒント句(UPDATE)です。
     */
    private String hintComment = DBUtil.createUpdHintComment("EntryCustTermUpdNmBC");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newContext 共有オブジェクト格納オブジェクト
     */
    public EntryCustTermUpdNmBC(BusinessComponentContext newContext) {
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
                MHH.debug("ENTRY_CUST_TERM_UPDNM BC お客様端末名更新処理:");
            }
            UpdateClause updClause = new UpdateClause();
            HintClause hintClause = new HintClause();
            WhereClause whereClause = new WhereClause();
            // コネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
            AbstractCsMessage req = (AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
            // 電文返信用BOの作成
            EntryCustTermBO custBo = new EntryCustTermBO();
            custBo = (EntryCustTermBO)req;

            if (req != null) {
                custBo.setUserId(req.getUserId());
            }
            // III-V1-5-1 修正開始
            // DBLINK名の設定
            //DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
            // DBLINK名
            //String dbLinkNm = dscProxy.getEastAndWestDbLinkName();
            String dbLinkNm = conn.getDbLinkName();
            // 監視端末名更新
            whereClause.clear();
            updClause.clear();
            hintClause.clear();
            hintClause.setComment(hintComment);
            updClause.stringColumn("A_TERM_NM").setValue(custBo.getTermName());
            updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
            updClause.stringColumn("A_REC_UPDATE_ID").setValue(custBo.getPersonalUserId());
            // 条件を設定
            whereClause.intColumn("A_USERKBN_CD").equal(UserDivCdConstants.CUSTOMER_USER);
            whereClause.stringColumn("A_TERM_ID").equal(custBo.getTermManageId());
            // 接続センタの更新
            // UPDATE
            SimpleSQLExecuter.update(conn, "E_TERM", updClause, whereClause, hintClause, true);
            // III-V1-5-1 削除開始
            //// 対向センタの更新
            //if (!custBo.isOperationFlg()) {
            // III-V1-5-1 削除終了

            //DBLINKフラグを立てる
            dblinkFlg = new Boolean(true);

            SimpleSQLExecuter.update(conn, "E_TERM@" + dbLinkNm, updClause, whereClause, hintClause, true);
            // III-V1-5-1 削除行
            //}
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
 * $Log: EntryCustTermUpdNmBC.java,v $
 * Revision 1.7  2017/06/28 01:24:14  t.tagashira
 * 製造レビュー＿コメント票（様式）V4 - DBLinkを2つにする対応.xls No10の対応
 *
 */

package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.entrycustterm;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.InsertClause;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.common.constants.TermPosCdConstants;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.ntt_f.ops.publishing.common.services.util.PublishingUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.entrycustterm.EntryCustTermBO;

/**
 * <p>[概 要] お客様端末登録処理ビジネスコンポーネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2017/06/23 III-V1-5-1 変更</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.6 $</p>
 * @author 服部 真一
 * @author 2017/06/23 田頭 翼 III-V1-5-1 変更
 */
public final class EntryCustTermEntBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EntryCustTermEntBC.java,v 1.6 2017/06/26 00:30:13 t.tagashira Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ENTRY_CUST_TERM_ENT_BC";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(EntryCustTermEntBC.class);

    /**
     * ヒント句(INSERT)です。
     */
    private String hintInsComment = DBUtil.createInsHintComment("EntryCustTermEntBC");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newContext 共有オブジェクト格納オブジェクト
     */
    public EntryCustTermEntBC(BusinessComponentContext newContext) {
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
                MHH.debug("ENTRY_CUST_TERM_BC お客様端末登録処理 :");
            }
            // コネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
            AbstractCsMessage reqAbstractCsMessage = (AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
            EntryCustTermBO custBo = new EntryCustTermBO();
            custBo = (EntryCustTermBO)reqAbstractCsMessage;
            if (reqAbstractCsMessage != null) {
                custBo.setUserId(reqAbstractCsMessage.getUserId());
            }
            // 監視端末登録処理
            InsertClause insClause = new InsertClause();
            HintClause hintClauseIns = new HintClause();
            // DBLINK名の設定
            DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
            // DBLINK名
            // III-V1-5-1 修正行
            //String dbLinkNm = dscProxy.getEastAndWestDbLinkName();
            String dbLinkNm = conn.getDbLinkName();
            insClause.clear();
            hintClauseIns.clear();
            hintClauseIns.setComment(hintInsComment);
            // 登録するカラムをセット
            // 端末管理識別ＩＤ
            insClause.longColumn("A_TERM_SBT_ID")
                .setValue(OracleSequenceGenerator.nextLongValue(conn, "A_TERM_SBT_ID_SEQ"));
            // 端末管理ＩＤ
            insClause.stringColumn("A_TERM_ID")
                .setValue(PublishingUtil.getZeroFillIpaddress(custBo.getTermManageId()));
            // 端末名称
            insClause.stringColumn("A_TERM_NM").setValue(custBo.getTermName());
            // ユーザー区分ＣＤ
            insClause.intColumn("A_USERKBN_CD").setValue(UserDivCdConstants.CUSTOMER_USER);
            // 監視端末種別ＣＤ
            insClause.intColumn("A_KTERM_SBT").setValue(0);
            // ＩＰアドレス
            insClause.stringColumn("A_IP_ADDRESS").setValue(custBo.getIpAddress());
            // 予備端末管理ＩＤ
            insClause.stringColumn("A_YOBI_TERM_ID").setValue(" ");
            // 個別監視フラグ
            insClause.intColumn("A_KANSI_FLG").setValue(1);
            // 端末状態フラグ
            insClause.intColumn("A_TERM_POS_CD").setValue(TermPosCdConstants.SUSPENSION);
            // ユーザーＩＤ
            insClause.stringColumn("A_USER_ID").setValue(null);
            // レコード更新日時
            insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
            // レコード更新者
            insClause.stringColumn("A_REC_UPDATE_ID").setValue(reqAbstractCsMessage.getPersonalUserId());
            // 接続センタの登録
            // INSERT
            SimpleSQLExecuter.insert(conn, "E_TERM", insClause, hintClauseIns);

            // 対向センタの登録
            // III-V1-5-1 削除行
            //if (!custBo.isOperationFlg()) {

            //DBLINKフラグを立てる
            dblinkFlg = new Boolean(true);

            insClause.clear();
            hintClauseIns.clear();
            hintClauseIns.setComment(hintInsComment);
            // 連番の取得
            SelectEntryCustTermSeqDAO getCustSeqDAO =
                new SelectEntryCustTermSeqDAO(reqAbstractCsMessage.getPersonalUserId());
            List custSeqList = (List)getCustSeqDAO.select(conn, custBo);
            insClause.longColumn("A_TERM_SBT_ID").setValue(Long.parseLong(custSeqList.get(0).toString()));
            insClause.stringColumn("A_TERM_ID")
                .setValue(PublishingUtil.getZeroFillIpaddress(custBo.getTermManageId()));
            insClause.stringColumn("A_TERM_NM").setValue(custBo.getTermName());
            insClause.intColumn("A_USERKBN_CD").setValue(UserDivCdConstants.CUSTOMER_USER);
            insClause.intColumn("A_KTERM_SBT").setValue(0);
            insClause.stringColumn("A_IP_ADDRESS").setValue(custBo.getIpAddress());
            insClause.stringColumn("A_YOBI_TERM_ID").setValue(" ");
            insClause.intColumn("A_KANSI_FLG").setValue(1);
            insClause.intColumn("A_TERM_POS_CD").setValue(TermPosCdConstants.SUSPENSION);
            insClause.stringColumn("A_USER_ID").setValue(null);
            insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
            insClause.stringColumn("A_REC_UPDATE_ID").setValue(reqAbstractCsMessage.getPersonalUserId());
            // INSERT
            SimpleSQLExecuter.insert(conn, "E_TERM@" + dbLinkNm, insClause, hintClauseIns);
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
 * $Log: EntryCustTermEntBC.java,v $
 * Revision 1.6  2017/06/26 00:30:13  t.tagashira
 * 製造レビュー＿コメント票（様式）V4 - 端末接続処理関連（サーバ側）.xls No68-69の対応
 *
 */

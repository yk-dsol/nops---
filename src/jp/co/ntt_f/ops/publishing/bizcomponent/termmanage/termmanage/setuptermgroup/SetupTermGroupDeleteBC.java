package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.setuptermgroup;

import java.sql.SQLException;
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setuptermgroup.SetupTermGroupBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.ntt_f.ops.publishing.common.services.util.DRChangeExclusCtrlUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 端末グループレコード削除ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 木下 章子
 */
public final class SetupTermGroupDeleteBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupTermGroupDeleteBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SetupTermGroupDeleteBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SETUP_TERM_GROUP_DELETE_BC";

    /**
     * パターンが設定されている場合のメッセージ ID です。
     */
    private static final String C_PATTERN_SET_ERROR = "CZ00106";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SetupTermGroupDeleteBC(BusinessComponentContext context) {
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


        //返信用BOを作成
        SetupTermGroupBO termGrpBo = new SetupTermGroupBO();
        try {
            // コネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
            AbstractCsMessage req = (AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
            termGrpBo = (SetupTermGroupBO)req;

            if (req != null) {
                termGrpBo.setUserId(req.getUserId());
            }

            // 激甚切替画面からの処理との排他制御をおこなうため、監視パターンＣＤが運用中かを確認します。
            // 運用中の場合は、EscapeBusinessComponentException がスローされます。
            DRChangeExclusCtrlUtil.checkUnyoKansipCd(
                    context,
                    termGrpBo,
                    termGrpBo.getKansipCd(),
                    DRChangeExclusCtrlUtil.UNYO_KANSIP_DELETE_ERR_MSG_ID);

            if (MHH.isDebug()) {
                MHH.debug("監視区域が設定されているかどうか検索する");
            }

            // 監視区域が設定されているかどうか検索する
            SelectSetupTermGroupMonitorAreaDAO selectMonitorAreaDao =
                new SelectSetupTermGroupMonitorAreaDAO(req.getPersonalUserId());
            Iterator it = selectMonitorAreaDao.select(conn, termGrpBo).iterator();
            //監視パターンコードが設定されている場合、端末グループ削除エラー。
            if (it.hasNext()) {

                //埋め込みメッセージに監視パターン名称セット
                SetupTermGroupBO row = (SetupTermGroupBO)it.next();
                String[] msg = {row.getKansipNm()};
                if (MHH.isDebug()) {
                    MHH.debug("監視区域が設定されていた場合、エラー電文を生成" + msg);
                }
                //監視区域が設定されていた場合、エラー電文を生成
                termGrpBo.setDialogMessageId("CB04002");
                termGrpBo.setDialogMessage(MessageHandlerUtil.getMessage("CB04002", msg));
                termGrpBo.setProcessResult(ProcessResultConstants.ERROR);
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, termGrpBo);
                throw new EscapeBusinessComponentException();
            } else {
                // 監視警報区分の削除
                WhereClause where = new WhereClause();
                HintClause hintClauseUpd = new HintClause();
                where.clear();
                hintClauseUpd.clear();
                hintClauseUpd.setComment(DBUtil.createUpdHintComment(this.getClass().getName()));

                //端末グループID
                where.longColumn("A_TERM_GID").equal(termGrpBo.getTermGid());

                try {
                    SimpleSQLExecuter.delete(conn, "E_KNS_KEI_KBN", where, hintClauseUpd);
                } catch (SQLException e) {
                    throw new BusinessComponentException(e.getMessage(), e);
                }

                /* 監視パターン管理の削除 */
                where.clear();
                hintClauseUpd.clear();
                hintClauseUpd.setComment(DBUtil.createUpdHintComment(this.getClass().getName()));

                //端末グループID
                where.longColumn("A_TERM_GID").equal(termGrpBo.getTermGid());

                try {
                    SimpleSQLExecuter.delete(conn, "E_KANSI_PTN_M", where, hintClauseUpd);
                } catch (SQLException e) {
                    throw new BusinessComponentException(e.getMessage(), e);
                }
                /* 端末グループ削除 */
                where.clear();
                hintClauseUpd.clear();
                hintClauseUpd.setComment(DBUtil.createUpdHintComment(this.getClass().getName()));

                //条件(端末グループID)
                where.longColumn("A_TERM_GID").equal(termGrpBo.getTermGid());

                try {
                    SimpleSQLExecuter.delete(conn, "E_TERM_GRP", where, hintClauseUpd);
                } catch (SQLException e) {
                    throw new BusinessComponentException(e.getMessage(), e);
                }

                // 再表示情報取得処理
                SelectSetupTermGroupDAO termGroupDao = new SelectSetupTermGroupDAO(req.getPersonalUserId());
                termGrpBo.setDetail((List)termGroupDao.select(conn, termGrpBo));

                //監視パターン名称、監視パターンCDのクリア
                termGrpBo.setKansipCd(null);
                termGrpBo.setKansipNm(null);
            }
            //端末グループ情報のセット
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, termGrpBo);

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
 * $Log: SetupTermGroupDeleteBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

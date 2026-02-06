package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.setupmonitorpattern;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupmonitorpattern.SetupMonitorPatternBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.ntt_f.ops.publishing.common.services.util.DRChangeExclusCtrlUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 監視パターン削除ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 木下 章子
 */
public final class SetupMonitorPatternDelBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupMonitorPatternDelBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SETUP_MONITOR_PATTERN_DEL_BC";

    /**
     * ヒント句です。
     */
    private String hintComment = DBUtil.createUpdHintComment(this.getClass().getName());

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SetupMonitorPatternDelBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SetupMonitorPatternDelBC(BusinessComponentContext context) {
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

        try {
            // コネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
            AbstractCsMessage req = (AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
            // 電文返信用BOの作成
            SetupMonitorPatternBO resMessage = new SetupMonitorPatternBO();
            resMessage = (SetupMonitorPatternBO)req;

            if (MHH.isDebug()) {
                MHH.debug("パターン削除処理：ＢＣ" + resMessage.toString());
            }

            if (req != null) {
                resMessage.setUserId(req.getUserId());
            }

            // 激甚切替画面からの処理との排他制御をおこなうため、監視パターンＣＤが運用中かを確認します。
            // 運用中の場合は、EscapeBusinessComponentException がスローされます。
            DRChangeExclusCtrlUtil.checkUnyoKansipCd(
                    context,
                    resMessage,
                    resMessage.getKansipCd(),
                    DRChangeExclusCtrlUtil.UNYO_KANSIP_DELETE_ERR_MSG_ID);

            HintClause hintClause = new HintClause();
            WhereClause where = new WhereClause();
            UpdateClause updClause = new UpdateClause();
            //
            where.clear();
            hintClause.clear();
            hintClause.setComment(hintComment);

            //監視区域の削除
            where.clear();
            hintClause.clear();
            hintClause.setComment(hintComment);

            //条件(監視パターンCD)
            where.stringColumn("A_KANSIP_CD").equal(resMessage.getKansipCd());

            //DELETE
            SimpleSQLExecuter.delete(conn, "E_KANSI_AREA", where, hintClause);

            //監視警報区分の削除
            where.clear();
            hintClause.clear();
            hintClause.setComment(hintComment);

            //条件(監視パターンCD)
            where.stringColumn("A_KANSIP_CD").equal(resMessage.getKansipCd());

            //DELETE
            SimpleSQLExecuter.delete(conn, "E_KNS_KEI_KBN", where, hintClause);

            //監視パターン管理の削除
            where.clear();
            hintClause.clear();
            hintClause.setComment(hintComment);

            //条件(監視パターンCD)
            where.stringColumn("A_KANSIP_CD").equal(resMessage.getKansipCd());

            //DELETE
            SimpleSQLExecuter.delete(conn, "E_KANSI_PTN_M", where, hintClause);

            where.clear();
            updClause.clear();
            hintClause.clear();
            hintClause.setComment(hintComment);
            updClause.stringColumn("A_KANSIP_NM").setValue(" ");   //監視パターン名称
            updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
            updClause.stringColumn("A_REC_UPDATE_ID").setValue(req.getPersonalUserId());
            where.stringColumn("A_KANSIP_CD").equal(resMessage.getKansipCd());       //監視パターンCD(コンボボックス情報)

            //UPDATE
            SimpleSQLExecuter.update(conn, "E_KANSI_PTN", updClause, where, hintClause, true);

            if (MHH.isDebug()) {
                MHH.debug("パターン削除：応答電文" + resMessage.toString());
            }

            //返信用電文のセット
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resMessage);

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
 * $Log: SetupMonitorPatternDelBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

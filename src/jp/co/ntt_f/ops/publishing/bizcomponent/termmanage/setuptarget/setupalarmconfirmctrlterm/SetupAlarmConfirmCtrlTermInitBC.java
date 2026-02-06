package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.setuptarget.setupalarmconfirmctrlterm;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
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
import jp.co.ntt_f.ops.base.util.db.OrderByClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.message.cs.termmanage.setuptarget.setupalarmconfirmctrlterm.SetupAlarmConfirmCtrlTermBO;

/**
 * <p>[概 要] 警報確認設定（統制）初期表示情報取得ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 服部 真一
 */
public final class SetupAlarmConfirmCtrlTermInitBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupAlarmConfirmCtrlTermInitBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SETUP_ALARM_CONFILM_CTRL_TERM_INIT_BC";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SetupAlarmConfirmCtrlTermInitBC.class);

    /**
     * ヒント句です。
     */
    private String hintComment = DBUtil.createUpdHintComment(this.getClass().getName());

    /**
     * ヒントカラムです。
     */
    HintClause hintClause = new HintClause();

    /**
     * 条件カラムです。
     */
    WhereClause where = new WhereClause();

    /**
     * セレクトカラムです。
     */
    SelectClause selClause = new SelectClause();

    /**
     * ORDER BYカラムです。
     */
    OrderByClause ordClause = new OrderByClause();

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newContext 共有オブジェクト格納オブジェクト
     */
    public SetupAlarmConfirmCtrlTermInitBC(BusinessComponentContext newContext) {
        super(newContext);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException       SQLエラー
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {
        // コネクションの取得
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
        AbstractCsMessage req = (AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // 電文返信用BOの作成
        SetupAlarmConfirmCtrlTermBO alarmBo = new SetupAlarmConfirmCtrlTermBO();
        alarmBo = (SetupAlarmConfirmCtrlTermBO)req;
        if (MHH.isDebug()) {
            MHH.debug("SETUP_ALARM_CONFILM_CTRL_TERM_INIT_BC 警報確認設定（統制）初期表示情報取得:");
        }
        if (req != null) {
            alarmBo.setUserId(req.getUserId());
        }
        // 個別監視フラグの取得
        List entryInfo = selectMonitorEntity(alarmBo, conn, "E_TERM", 0);
        if (!entryInfo.isEmpty()) {
            // 電文に個別監視フラグのセット
            alarmBo.setKansiFlag(new Integer(Integer.parseInt(entryInfo.get(0).toString())));
        } else {
            // エラー電文を生成
            alarmBo.setDialogMessageId("CB15001");
            alarmBo.setDialogMessage(MessageHandlerUtil.getMessage("CB15001"));
            alarmBo.setProcessResult(ProcessResultConstants.ERROR);
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, alarmBo);
            throw new EscapeBusinessComponentException();
        }
        // 監視警報種別の取得
        entryInfo = selectMonitorEntity(alarmBo, conn, "E_KANSI_KEIHOSBT", 1);
        if (!entryInfo.isEmpty()) {
            // 電文に監視警報種別のセット
            alarmBo.setKeihousbtDetail(entryInfo);
        }
        // 端子種別の取得
        entryInfo = selectMonitorEntity(alarmBo, conn, "E_KANSI_TIKISBT", 2);
        if (!entryInfo.isEmpty()) {
            // 電文に端子種別のセット
            alarmBo.setTikitansisbtDetail(entryInfo);
        }
        // 警報確認設定情報をコンテキストにPUT
        context.put(ICsMessage.RESPONSE_MESSAGE_KEY, alarmBo);
    }

    /**
     * <p>[概 要] 監視警報種別,監視端子種別エンティティの取得を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    bo     ビジネスオブジェクト
     * @param    conn   コネクション
     * @param    entity エンティティ名
     * @param    sbt    エンティティ種別
     * @return   警報種別ＣＤ,地気端子種別ＣＤリスト
     * @throws   BusinessComponentException SQLエラー
     */
    private List selectMonitorEntity(SetupAlarmConfirmCtrlTermBO bo, DBConnection conn, String entity, int sbt)
                throws BusinessComponentException {

        List entryInfo = new ArrayList();
        HashMap data = null;

        selClause.clear();
        where.clear();
        hintClause.clear();
        ordClause.clear();
        hintClause.setComment(hintComment);
        // 項目
        if (sbt == 0) {
            // 個別監視フラグ
            selClause.column("A_KANSI_FLG");
        } else if (sbt == 1) {
            // 警報種別ＣＤ
            selClause.column("A_KEIHOUSBT_CD");
        } else if (sbt == 2) {
            // 地気端子種別ＣＤ
            selClause.column("A_TIKITANSISBT_CD");
        }
        // 検索条件
        where.stringColumn("A_TERM_ID").equal(bo.getTermId());
        where.intColumn("A_USERKBN_CD").equal(UserDivCdConstants.REGULATION_TERMINAL_USER);

        try {
            // 処理実行
            Iterator it
               = SimpleSQLExecuter.select(conn, entity, selClause, where, ordClause, hintClause).iterator();
            while (it.hasNext()) {
                data = (HashMap)it.next();
                if (sbt == 0) {
                    // 個別監視フラグ
                    entryInfo.add(data.get("A_KANSI_FLG").toString());
                } else if (sbt == 1) {
                    // 警報種別ＣＤ
                    entryInfo.add(data.get("A_KEIHOUSBT_CD").toString());
                } else if (sbt == 2) {
                    // 地気端子種別ＣＤ
                    entryInfo.add(data.get("A_TIKITANSISBT_CD").toString());
                }
            }
            return entryInfo;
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
 * $Log: SetupAlarmConfirmCtrlTermInitBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing;

import jp.co.nttcom.parts.io.MessageHandlingHelper;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalBO;
import jp.co.ntt_f.ops.message.cs.monitoring.confirmalarm.confirmalarmdetail.ConfirmAlarmNoticeBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingCommunicationBC;

/**
 * <p>[概 要] 警報消込通知端末配信機能です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>Copyright(c) 2021 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 陳 ろ
 * @see AbstractPublishingCommunicationBC
 */
public final class ConfirmAlarmTermPublishingBC
        extends AbstractPublishingCommunicationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(ConfirmAlarmTermPublishingBC.class);

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment("ConfirmAlarmTermPublishingBC");

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報消込通知端末配信機能";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public ConfirmAlarmTermPublishingBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 警報消込通知端末配信機能クラスを実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 開始<<<<<<<<");
        }

        // 端末管理を取得
        TerminalBO termInfo = (TerminalBO) context.get(TerminalBO.TERM_INFO);
        // 警報消込通知電文を取得
        ConfirmAlarmNoticeBO alarm =
                (ConfirmAlarmNoticeBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
        // 警報消込通知電文内のビルIDを取得
        String billId = alarm.getBillId();
        // DBコネクションを取得
        DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

        // 警報消込通知電文の配信有無を判断
        if (checkKoArea(termInfo, billId, conn)) {
            // 電文IDを変更
            alarm.setMessageId(ConfirmAlarmNoticeBO.MESSAGE_ID);

            if (MHH.isDebug()) {
                MHH.debug("警報消込通知電文[" + termInfo.getTermId() + "] = " + alarm.toString());
            }

            // 警報消込通知電文を端末へ配信を行う
            sendSpecificTerminal(termInfo.getTermId(), alarm);
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 終了>>>>>>>>");
        }
    }

    /**
     * <p>[概 要] 警報消込通知電文の配信有無を判断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param termInfo 端末管理
     * @param billId ビルID
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @return 配信有無 true:配信する false:配信しない(破棄)
     */
    private boolean checkKoArea(TerminalBO termInfo, String billId, DBConnection conn)
            throws BusinessComponentException {
        // 端末管理ID
        String termId = termInfo.getTermId();
        int count = 0;

        // 各Clauseの生成
        WhereClause where = new WhereClause();
        HintClause hintClause = new HintClause();

        // ヒント句設定
        hintClause.setComment(HINT_SEL);

        // 検索条件
        where.stringColumn("A_TERM_ID").equal(termId);  // 端末管理ID
        where.stringColumn("A_BILL_ID").equal(billId);  // ビルID

        // 処理実行
        try {
            count = SimpleSQLExecuter.selectCount(conn, "E_KTERM_KOAREA", where, hintClause);
            if (MHH.isDebug()) {
                MHH.debug("E_KTERM_KOAREA COUNT=" + count);
            }
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (count == 0) {
            if (MHH.isDebug()) {
                MHH.debug("[破棄][監視端末用個別区域チェック] "
                        + "termId = " + termId
                        + ", billId = " + billId);
            }
            return false;
        }

        return true;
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
 * $Log$
 */

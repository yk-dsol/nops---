package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.setuptarget.setupalarmconfirmctrlterm;

import java.math.BigDecimal;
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
import jp.co.ntt_f.ops.base.util.db.InsertClause;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.db.OrderByClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.InitLoadKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.setuptarget.setupalarmconfirmctrlterm.SetupAlarmConfirmCtrlTermBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 警報確認設定（統制）登録処理ビジネスコンポーネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/09/08 CWK2-0165MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 服部 真一
 * @author 2006/09/08 上間 祐芳 CWK2-0165MA E_TERMのロックを「FOR UPDATE NOWAIT」から「FOR UPDATE」へ変更
 */
public final class SetupAlarmConfirmCtrlTermTkeBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupAlarmConfirmCtrlTermTkeBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SETUP_ALARM_CONFILM_CTRL_TERM_TKE_BC";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SetupAlarmConfirmCtrlTermTkeBC.class);

    /**
     * ヒント句(UPDATE)です。
     */
    private String hintComment = DBUtil.createUpdHintComment(this.getClass().getName());

    /**
     * ヒント句(SELECT)です。
     */
    private String hintCommentSel = DBUtil.createSelHintComment(this.getClass().getName());

    /**
     * ヒントカラムです。
     */
    HintClause hintClause = new HintClause();

    /**
     * 条件カラムです。
     */
    WhereClause whereClause = new WhereClause();

    /**
     * INSERTカラムです。
     */
    InsertClause insClause = new InsertClause();

    /**
     * SELECTカラムです。
     */
    SelectClause selClause = new SelectClause();

    /**
     * ORDER BYカラムです。
     */
    OrderByClause ordClause = new OrderByClause();

    /**
     * UPDATEカラムです。
     */
    UpdateClause updClause = new UpdateClause();

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newContext 共有オブジェクト格納オブジェクト
     */
    public SetupAlarmConfirmCtrlTermTkeBC(BusinessComponentContext newContext) {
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
        // コネクションの取得
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
        AbstractCsMessage req = (AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // 電文返信用BOの作成
        SetupAlarmConfirmCtrlTermBO alarmBo = new SetupAlarmConfirmCtrlTermBO();
        alarmBo = (SetupAlarmConfirmCtrlTermBO)req;
        if (MHH.isDebug()) {
            MHH.debug("SETUP_ALARM_CONFILM_CTRL_TERM_TKE_BC 警報確認設定（統制）登録処理:");
        }

        // 差分をチェックし全初期ロードフラグを更新します。
        if (differenceCheckKeihosbt(alarmBo, conn)              // 監視警報種別情報の差分チェック
                || differenceCheckTikisbt(alarmBo, conn)) {     // 監視端子種別情報の差分チェック

            updateInitLoadFlg(conn, alarmBo.getPersonalUserId(), alarmBo);

        }

        // 監視警報種別の登録,削除処理
        List keihousbtDetail = alarmBo.getKeihousbtDetail();
        entSetupAlarmConfilmCtrlTerm(alarmBo, conn, "E_KANSI_KEIHOSBT", keihousbtDetail);

        // 監視端子種別の登録,削除処理
        List tikitansisbtDetail = alarmBo.getTikitansisbtDetail();
        entSetupAlarmConfilmCtrlTerm(alarmBo, conn, "E_KANSI_TIKISBT", tikitansisbtDetail);

        // 警報確認設定情報をコンテキストにPUT
        context.put(ICsMessage.RESPONSE_MESSAGE_KEY, alarmBo);
    }

    /**
     * <p>[概 要] 監視警報種別Ｅｎ、監視端子種別Ｅｎへの登録または削除処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    alarmBo ビジネスオブジェクト
     * @param    conn コネクション
     * @param    entity エンティティ名
     * @param    detail 登録用リスト
     * @throws   BusinessComponentException       SQLエラー
     * @throws   EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void entSetupAlarmConfilmCtrlTerm(SetupAlarmConfirmCtrlTermBO alarmBo,
                                                DBConnection conn,
                                                String entity,
                                                List detail)
        throws BusinessComponentException, EscapeBusinessComponentException {
        try {
            int count = 0;
            whereClause.clear();
            // 条件を設定
            whereClause.stringColumn("A_TERM_ID").equal(alarmBo.getTermId());
            whereClause.intColumn("A_USERKBN_CD").equal(UserDivCdConstants.REGULATION_TERMINAL_USER);
            if (entity.equals("E_KANSI_KEIHOSBT")) {
                // 監視警報種別からの削除
                count = SimpleSQLExecuter.delete(conn, "E_KANSI_KEIHOSBT", whereClause, hintClause);

                if (MHH.isDebug()) {
                    MHH.debug("監視警報種別から、" + count + "件、削除しました。");
                }

            } else if (entity.equals("E_KANSI_TIKISBT")) {
                // 監視端子種別からの削除
                count = SimpleSQLExecuter.delete(conn, "E_KANSI_TIKISBT", whereClause, hintClause);

                if (MHH.isDebug()) {
                    MHH.debug("監視端子種別から、" + count + "件、削除しました。");
                }

            }

            // 監視警報種別の登録処理
            if (detail != null) {
                for (int detailLoop = 0; detailLoop < detail.size(); detailLoop++) {
                    insClause.clear();
                    hintClause.clear();
                    hintClause.setComment(hintComment);
                    // 監視警報種別の場合
                    if (entity.equals("E_KANSI_KEIHOSBT")) {
                        // 監視警報種別ＩＤ
                        insClause.longColumn("A_KANSI_KEIHOSBT_ID")
                        .setValue(OracleSequenceGenerator.nextLongValue(conn, "A_KANSI_KEIHOSBT_ID_SEQ"));
                        // 警報種別ＣＤ
                        SetupAlarmConfirmCtrlTermBO bo =
                            (SetupAlarmConfirmCtrlTermBO)detail.get(detailLoop);
                        insClause.intColumn("A_KEIHOUSBT_CD").setValue(bo.getKeihousbtCd());
                    // 監視警報種別の場合
                    } else if (entity.equals("E_KANSI_TIKISBT")) {
                        // 監視端子種別ＩＤ
                        insClause.longColumn("A_KANSI_TIKISBT_ID")
                        .setValue(OracleSequenceGenerator.nextLongValue(conn, "A_KANSI_TIKISBT_ID_SEQ"));
                        // 地気端子種別ＣＤ
                        SetupAlarmConfirmCtrlTermBO bo =
                            (SetupAlarmConfirmCtrlTermBO)alarmBo.getTikitansisbtDetail().get(detailLoop);
                        insClause.intColumn("A_TIKITANSISBT_CD").setValue(bo.getTikitansisbtCd());
                    }
                    // 端末管理ＩＤ
                    insClause.stringColumn("A_TERM_ID").setValue(alarmBo.getTermId());
                    // ユーザ区分ＣＤ（12）
                    insClause.intColumn("A_USERKBN_CD").setValue(UserDivCdConstants.REGULATION_TERMINAL_USER);
                    // 更新日時
                    insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
                    // 更新者
                    insClause.stringColumn("A_REC_UPDATE_ID").setValue(alarmBo.getPersonalUserId());
                    //INSERT
                    count = SimpleSQLExecuter.insert(conn, entity, insClause, hintClause);

                    if (MHH.isDebug()) {
                        MHH.debug("監視警報種別の登録処理:" + count + "件、登録しました。");
                    }

                }
            }
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 画面情報とＤＢの監視警報種別情報との差分を判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    bo     ビジネスオブジェクト
     * @param    conn   コネクション
     * @return   判定結果 差分があれば true、なければ false
     * @throws   BusinessComponentException SQLエラー
     */
    private boolean differenceCheckKeihosbt(SetupAlarmConfirmCtrlTermBO bo, DBConnection conn)
                throws BusinessComponentException {

        // ＤＢ情報取得
        List entryInfo = selectKeihosbt(bo, conn);
        HashMap data;
        // 画面情報取得
        List clientInfo = bo.getKeihousbtDetail();
        SetupAlarmConfirmCtrlTermBO inpData;

        if (clientInfo.size() != entryInfo.size()) {
            // 差異があればフラグを真にする
            if (MHH.isDebug()) {
                MHH.debug("監視警報種別で差異（件数）を発見");
            }
            return true;
        }
        Iterator it = entryInfo.iterator();
        int cursor = 0;

        while (it.hasNext()) {
            data = (HashMap)it.next();
            inpData = (SetupAlarmConfirmCtrlTermBO)clientInfo.get(cursor++);

            // 警報種別ＣＤ
            int keihousbtCd = ((BigDecimal)data.get("A_KEIHOUSBT_CD")).intValue();
            if (keihousbtCd != inpData.getKeihousbtCd()) {
                // 差異があればフラグを真にする
                if (MHH.isDebug()) {
                    MHH.debug("監視警報種別で差異（警報種別ＣＤ）を発見");
                }
                return true;
            }

        }
        return false;
    }

    /**
     * <p>[概 要] 監視警報種別エンティティより、監視警報種別情報の取得を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    bo     ビジネスオブジェクト
     * @param    conn   コネクション
     * @return   監視警報種別情報リスト
     * @throws   BusinessComponentException SQLエラー
     */
    private List selectKeihosbt(SetupAlarmConfirmCtrlTermBO bo, DBConnection conn)
                throws BusinessComponentException {

        List entryInfo = new ArrayList();

        selClause.clear();
        whereClause.clear();
        hintClause.clear();
        ordClause.clear();
        hintClause.setComment(hintCommentSel);

        // 項目
        selClause.column("A_KEIHOUSBT_CD");                           //警報種別ＣＤ
        // 検索条件
        whereClause.stringColumn("A_TERM_ID").equal(bo.getTermId());                              //端末管理ID(電文共通ヘッダ)
        whereClause.intColumn("A_USERKBN_CD").equal(UserDivCdConstants.REGULATION_TERMINAL_USER); //統制措置者
        // オーダ
        ordClause.column("A_KEIHOUSBT_CD");                          //警報種別ＣＤ

        try {
            // 処理実行
            entryInfo =
                (List)SimpleSQLExecuter.select(conn, "E_KANSI_KEIHOSBT", selClause, whereClause, ordClause, hintClause);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
        return entryInfo;
    }

    /**
     * <p>[概 要] 画面情報とＤＢの監視端子種別情報との差分を判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    bo     ビジネスオブジェクト
     * @param    conn   コネクション
     * @return   判定結果 差分があれば true、なければ false
     * @throws   BusinessComponentException SQLエラー
     */
    private boolean differenceCheckTikisbt(SetupAlarmConfirmCtrlTermBO bo, DBConnection conn)
                throws BusinessComponentException {

        // ＤＢ情報取得
        List entryInfo = selectTikisbt(bo, conn);
        HashMap data;
        // 画面情報取得
        List clientInfo = bo.getTikitansisbtDetail();
        SetupAlarmConfirmCtrlTermBO inpData;

        if (clientInfo.size() != entryInfo.size()) {
            // 差異があればフラグを真にする
            if (MHH.isDebug()) {
                MHH.debug("監視端子種別情報で差異（件数）を発見");
            }
            return true;
        }
        Iterator it = entryInfo.iterator();
        int cursor = 0;

        while (it.hasNext()) {
            data = (HashMap)it.next();
            inpData = (SetupAlarmConfirmCtrlTermBO)clientInfo.get(cursor++);

            // 地気端子種別ＣＤ
            int tikitannsisbtCd = ((BigDecimal)data.get("A_TIKITANSISBT_CD")).intValue();
            if (tikitannsisbtCd != inpData.getTikitansisbtCd()) {
                // 差異があればフラグを真にする
                if (MHH.isDebug()) {
                    MHH.debug("監視端子種別情報で差異（地気端子種別ＣＤ）を発見");
                }
                return true;
            }

        }
        return false;
    }

    /**
     * <p>[概 要] 監視端子種別エンティティより、監視端子種別情報の取得を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    bo     ビジネスオブジェクト
     * @param    conn   コネクション
     * @return   監視端子種別情報リスト
     * @throws   BusinessComponentException SQLエラー
     */
    private List selectTikisbt(SetupAlarmConfirmCtrlTermBO bo, DBConnection conn)
                throws BusinessComponentException {

        List entryInfo = new ArrayList();

        selClause.clear();
        whereClause.clear();
        hintClause.clear();
        ordClause.clear();
        hintClause.setComment(hintCommentSel);

        // 項目
        selClause.column("A_TIKITANSISBT_CD");                          //地気端子種別ＣＤ
        // 検索条件
        whereClause.stringColumn("A_TERM_ID").equal(bo.getTermId());                              //端末管理ID(電文共通ヘッダ)
        whereClause.intColumn("A_USERKBN_CD").equal(UserDivCdConstants.REGULATION_TERMINAL_USER); //統制措置者
        // オーダ
        ordClause.column("A_TIKITANSISBT_CD");                          //地気端子種別ＣＤ

        try {
            // 処理実行
            entryInfo =
                (List)SimpleSQLExecuter.select(conn, "E_KANSI_TIKISBT", selClause, whereClause, ordClause, hintClause);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
        return entryInfo;
    }

    /**
     * <p>[概 要] 端末管理En・初期ロードフラグを更新する処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    conn   コネクション
     * @param    userId ユーザーID
     * @param    bo     ビジネスオブジェクト
     * @throws   BusinessComponentException SQLエラー
     */
    private void updateInitLoadFlg(DBConnection conn,
                                     String userId,
                                     SetupAlarmConfirmCtrlTermBO bo)
                                                  throws BusinessComponentException {
        whereClause.clear();
        updClause.clear();
        hintClause.clear();

        hintClause.setComment(DBUtil.createUpdHintComment(this.getClass().getName()));
        updClause.intColumn("A_INIT_LOAD_KBN_CD").setValue(InitLoadKbnCdConstants.ALL); //初期ロード区分CD(2:全初期ロード)
        updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        updClause.stringColumn("A_REC_UPDATE_ID").setValue(userId);
        whereClause.stringColumn("A_TERM_ID").equal(bo.getTermId());                                //端末管理ID
        whereClause.intColumn("A_USERKBN_CD").equal(UserDivCdConstants.REGULATION_TERMINAL_USER);   //ユーザ区分CD

        try {
            //UPDATE(端末管理)
            // CWK2-0165MA 修正開始
//            SimpleSQLExecuter.update(conn, "E_TERM", updClause, whereClause, hintClause, true);
            SimpleSQLExecuter.updateWait(conn, "E_TERM", updClause, whereClause, hintClause);
            // CWK2-0165MA 修正終了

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
 * $Log: SetupAlarmConfirmCtrlTermTkeBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
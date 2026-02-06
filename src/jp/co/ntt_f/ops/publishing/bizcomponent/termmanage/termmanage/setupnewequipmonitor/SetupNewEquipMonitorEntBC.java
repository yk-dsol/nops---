package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.setupnewequipmonitor;

import java.sql.SQLException;
//v2_2-20削除行
//import java.util.Collection;
//import java.util.Iterator;
//v2_2-20削除終了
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
import jp.co.ntt_f.ops.base.util.db.InsertClause;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
//v2_2-20削除行
//import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
//v2_2-20削除開始
//import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalBO;
//import jp.co.ntt_f.ops.common.constants.InitLoadKbnCdConstants;
//import jp.co.ntt_f.ops.common.constants.SetteiCdAllValConstants;
//v2_2-20削除終了
import jp.co.ntt_f.ops.common.constants.SetteiCdConstants;
//CWK2-0048SI4 修正開始
//import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
//CWK2-0048SI4 修正終了
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupnewequipmonitor.SetupNewEquipMonitorBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.ntt_f.ops.publishing.common.bizcomponent.updatepublishinginfo.ChatteringCancelCommonBC;
//v2_2-20削除開始
//import jp.co.ntt_f.ops.publishing.common.services.db.UpdateInitLoadKbnMonitorTermDAO;
//import jp.co.ntt_f.ops.publishing.common.services.util.PublishingUtil;
//v2_2-20削除終了
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 新設中設備監視設定登録処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2006/04/10 CWK2-0048 SI4 対応。 <br>
 *            2007/01/15 v2_2-20 変更 。<br>
 *            2017/06/05 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.5 $</p>
 * @author 後藤 正樹
 * @author 2006/04/10 上間 祐芳 CWK2-0048 SI4 多発警報マスクが解除されないバグの対応
 * @author 2007/01/15 小西仁志 v2_2-20変更
 * @author 2017/06/23 田頭 翼 III-V1-5-1 変更
 */
public final class SetupNewEquipMonitorEntBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupNewEquipMonitorEntBC.java,v 1.5 2017/06/27 02:03:36 t.tagashira Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SETUP_MONITOR_EQUIP_MONITOR_ENT_BC";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SetupNewEquipMonitorEntBC.class);

    /**
     * 対象設定用新設中設備監視設定シーケンス名です。
     */
    private static final String TS_SIN_SET_KAN_ID_SEQ = "A_TS_SIN_SET_KAN_ID_SEQ";

    /**
     * ヒント句 (DELETE,INSERT) です。
     */
    private String hintComment = DBUtil.createUpdHintComment(this.getClass().getName());

    /**
     * ヒント句 (SELECT) です。
     */
    //v2_2-20削除行
    //private String hintCommentSel = DBUtil.createSelHintComment(this.getClass().getName());

    /**
     * DBLINK名です。
     */
    // III-V1-5-1 修正行
    //private final String dblinkName;
    private String dblinkName;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SetupNewEquipMonitorEntBC(BusinessComponentContext context) {
        super(context);
        // III-V1-5-1 削除開始
        //DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        //dblinkName = dscProxy.getEastAndWestDbLinkName();
        // III-V1-5-1 削除終了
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
                MHH.debug("Start:" + FUNCTION_NAME);
            }

            //コネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
            //リクエストメッセージを取得
            AbstractCsMessage req = (AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

            // III-V1-5-1 追加行
            dblinkName = conn.getDbLinkName();
            
            //BOを作成
            SetupNewEquipMonitorBO resMessage = new SetupNewEquipMonitorBO();
            resMessage = (SetupNewEquipMonitorBO)req;

            //遷移元判定フラグを取得
            int calledProcessId = resMessage.getCalledProcessId();

            // 監視状況表示画面から遷移した場合
            if (calledProcessId == SetupNewEquipMonitorBO.STTN_MONITOR_TERM) {

                if (MHH.isDebug()) {
                    MHH.debug("From:監視状況表示画面 登録処理");
                }

                //v2_2-20削除開始
                // 更新前の全表示の有無を検索する。
                // 有＝true、無＝false
                //boolean isAll = isSetteiCdAll(conn);

                //if (MHH.isDebug()) {
                //    MHH.debug("更新前の全表示の有=" + isAll
                //            + " 画面のラジオボタン(全表示=" + SetteiCdConstants.ALL + ")="  + resMessage.getSetteiCdRadio());
                //}

                // 全設定 -> 個別設定の場合 または、 個別設定 -> 全設定の場合
                //if ((isAll && resMessage.getSetteiCdRadio() != SetteiCdConstants.ALL)
                //        || (!isAll && resMessage.getSetteiCdRadio() == SetteiCdConstants.ALL)) {

                    // 全初期ロード対象端末取得
                    //SelectSetupNewEquipMonitorInitLoadTermDAO initLoadTermDAO =
                    //    new SelectSetupNewEquipMonitorInitLoadTermDAO(resMessage.getPersonalUserId());

                    //Collection col = initLoadTermDAO.select(conn, resMessage);
                    //Iterator itr = col.iterator();

                    //if (MHH.isDebug()) {
                    //    MHH.debug("全初期ロード対象端末（新設有）=" + col.toString());
                    //}
                    // 監視端末、統制措置者端末ユーザ用 初期ロードフラグ更新処理
                    //UpdateInitLoadKbnMonitorTermDAO updateDao =
                    //    new UpdateInitLoadKbnMonitorTermDAO(FUNCTION_NAME, resMessage.getPersonalUserId());

                    // 該当する端末の初期ロード区分を全初期ロードに更新します。
                    //while (itr.hasNext()) {

                    //    TerminalBO param = new TerminalBO();
                    //    param.setRecUpdateId(resMessage.getPersonalUserId());  //個人ＩＤ
                    //    param.setTermId((String)itr.next());        // 端末管理ＩＤ

                        //UPDATE(端末管理)
                    //    updateDao.update(conn, param, true);
                    //}
                //}
                //v2_2-20削除終了

                //データの削除
                deleteSinsetuDataSttn(conn, resMessage);
                //データの登録
                insertSinsetuDataSttn(conn, resMessage);
                //コンテキストの設定
                // CWK2-0048SI4 修正開始
                //context.put(ChatteringCancelCommonBC.USERKBN_KEY,
                //        new Integer(UserDivCdConstants.MONITORING_TERMINAL_USER));
                context.put(ChatteringCancelCommonBC.CHATTERING_CANCEL_KIND_KEY,
                        new Integer(ChatteringCancelCommonBC.CHATTERING_CANCEL_KTERM_NEW_EQUIP));
                // CWK2-0048SI4 修正終了


            // 監視区域表示（災対・情報表示・お客様監視）画面から遷移した場合
            } else if (calledProcessId == SetupNewEquipMonitorBO.AREA_MESR_INFO_CUST_TERM) {

                if (MHH.isDebug()) {
                    MHH.debug("From:監視区域表示 登録処理");
                }

                //v2_2-20削除開始
                // 更新前の全表示の有無を検索する。
                // 有＝true、無＝false
                //boolean isAll = isSetteiCdAllMesr(conn, resMessage.getTermId(), resMessage.getUserKbnCd());

                //if (MHH.isDebug()) {
                //    MHH.debug("更新前の全表示の有=" + isAll
                //            + " 画面のラジオボタン(全表示=" + SetteiCdConstants.ALL + ")="  + resMessage.getSetteiCdRadio());
                //}

                // 全設定 -> 個別設定の場合 または、 個別設定 -> 全設定の場合
                //if ((isAll && resMessage.getSetteiCdRadio() != SetteiCdConstants.ALL)
                //        || (!isAll && resMessage.getSetteiCdRadio() == SetteiCdConstants.ALL)) {

                    //if (MHH.isDebug()) {
                    //    MHH.debug("全初期ロード対象端末（災対） "
                    //            + "端末管理ＩＤ[" + resMessage.getTermId() + "]
                    //              ,ユーザ区分ＣＤ[" + resMessage.getUserKbnCd() + "]");
                    //}
                    // 該当する端末の初期ロード区分を全初期ロードに更新します。
                    //updateInitLoadKbn(conn, resMessage.getTermId(), resMessage
                    //        .getPersonalUserId(), resMessage.getUserKbnCd());
                //}
                //v2_2-20削除終了

                //データの削除
                deleteSinsetuDataMesr(conn, resMessage);
                //データの登録
                insertSinsetuDataMesr(conn, resMessage);
                //コンテキストの設定
                // CWK2-0048SI4 修正開始
                //context.put(ChatteringCancelCommonBC.USERKBN_KEY,
                //        new Integer(UserDivCdConstants.RESCUE_TERMINAL_USER));
                context.put(ChatteringCancelCommonBC.CHATTERING_CANCEL_KIND_KEY,
                        new Integer(ChatteringCancelCommonBC.CHATTERING_CANCEL_TSTERM));
                // CWK2-0048SI4 修正終了

            }

            //コンテキストに結果をセット
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resMessage);

            if (MHH.isDebug()) {
                MHH.debug("End  :" + FUNCTION_NAME);
            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 該当する全国端末ユーザの初期ロード区分を更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-20 削除</p>
     * @param conn データベースコネクション
     * @param termId 端末ＩＤ
     * @param userId ユーザＩＤ
     * @param userKbnCd ユーザ区分ＣＤ
     * @throws SQLException データベースアクセスエラー
     */
    //private void updateInitLoadKbn(DBConnection conn,
    //        String termId, String userId, int userKbnCd) throws SQLException {

        //HintClause   hintClause   = new HintClause();
        //WhereClause  whereClause  = new WhereClause();
        //UpdateClause updateClause = new UpdateClause();

        //whereClause.clear();
        //updateClause.clear();
        //hintClause.clear();
        //hintClause.setComment(hintComment);

        //if (MHH.isDebug()) {
        //    MHH.debug("端末管理ＩＤ（" + termId + "）ユーザ区分（" + userKbnCd + "）を全初期ロードに設定します。");
        //}

        //updateClause.intColumn("A_INIT_LOAD_KBN_CD").setValue(InitLoadKbnCdConstants.ALL); //初期ロード区分CD(2:全初期ロード)
        //updateClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        //updateClause.stringColumn("A_REC_UPDATE_ID").setValue(userId);

        //whereClause.stringColumn("A_TERM_ID").equal(termId);      //端末管理ID
        //whereClause.intColumn("A_USERKBN_CD").equal(userKbnCd);   // ユーザ区分

        //UPDATE(端末管理)
        //SimpleSQLExecuter.update(conn, "E_TERM", updateClause, whereClause, hintClause, true);

        //自センタが通常運用中の場合、対向センタも更新
        //if (!PublishingUtil.isSvreOpretion()) {

            //UPDATE(端末管理)
            //SimpleSQLExecuter.update(conn, "E_TERM@" + dblinkName, updateClause, whereClause, hintClause, true);
        //}
    //}

    /**
     * <p>[概 要] 新設中設備監視設定テーブルを検索し、設定状況CDが全表示のデータが
     *            存在すれば true 、そうでなければ false を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-20 削除</p>
     * @param conn データベースコネクション
     * @return 全表示の場合 true 、そうでなければ false
     * @throws SQLException データベースアクセスエラー
     */
    //private boolean isSetteiCdAll(DBConnection conn) throws SQLException {

        //HintClause   hintClause   = new HintClause();
        //WhereClause  whereClause  = new WhereClause();

        //初期化
        //whereClause.clear();
        //hintClause.clear();
        //hintClause.setComment(hintCommentSel);

        //whereClause.intColumn("A_SITEN_CD").equal(SetteiCdAllValConstants.ALL_VAL);
        //whereClause.intColumn("A_EIGYO_CD").equal(SetteiCdAllValConstants.ALL_VAL);
        //whereClause.intColumn("A_SC_CD").equal(SetteiCdAllValConstants.ALL_VAL);
        //whereClause.stringColumn("A_BILL_ID").equal("" + SetteiCdAllValConstants.ALL_VAL);
        //whereClause.stringColumn("A_SOTI_ID").equal("" + SetteiCdAllValConstants.ALL_VAL);
        //whereClause.intColumn("A_SETTEI_CD").equal(SetteiCdConstants.ALL);

        // 設定状況CDが全表示のデータをカウントします。
        //v2_2-20変更行
        //int cnt = SimpleSQLExecuter.selectCount(conn, "E_SINSETU_KANSI", whereClause, hintClause);
        //int cnt = SimpleSQLExecuter.selectCount(conn, "E_SINSETU_KANSIS22", whereClause, hintClause);

        //return cnt > 0;
    //}

    /**
     * <p>[概 要] 対象設定用新設中設備監視設定テーブルを検索し、設定状況CDが全表示のデータが
     *            存在すれば true 、そうでなければ false を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-20 削除</p>
     * @param conn データベースコネクション
     * @param termId 端末管理ＩＤ
     * @param userKbnCd ユーザ区分ＣＤ
     * @return 全表示の場合 true 、そうでなければ false
     * @throws SQLException データベースアクセスエラー
     */
    //private boolean isSetteiCdAllMesr(DBConnection conn, String termId, int userKbnCd) throws SQLException {

        //HintClause   hintClause   = new HintClause();
        //WhereClause  whereClause  = new WhereClause();

        //初期化
        //whereClause.clear();
        //hintClause.clear();
        //hintClause.setComment(hintCommentSel);

        //whereClause.stringColumn("A_TERM_ID").equal(termId);
        //whereClause.intColumn("A_USERKBN_CD").equal(userKbnCd);
        //whereClause.intColumn("A_SITEN_CD").equal(SetteiCdAllValConstants.ALL_VAL);
        //whereClause.intColumn("A_EIGYO_CD").equal(SetteiCdAllValConstants.ALL_VAL);
        //whereClause.intColumn("A_SC_CD").equal(SetteiCdAllValConstants.ALL_VAL);
        //whereClause.stringColumn("A_BILL_ID").equal("" + SetteiCdAllValConstants.ALL_VAL);
        //whereClause.stringColumn("A_SOTI_ID").equal("" + SetteiCdAllValConstants.ALL_VAL);
        //whereClause.intColumn("A_SETTEI_CD").equal(SetteiCdConstants.ALL);

        // 設定状況CDが全表示のデータをカウントします。
        //v2_2-20変更行
        //int cnt = SimpleSQLExecuter.selectCount(conn, "E_TS_SIN_SET_KAN", whereClause, hintClause);
        //int cnt = SimpleSQLExecuter.selectCount(conn, "E_TS_SIN_SET_KANS22", whereClause, hintClause);

        //return cnt > 0;
    //}

    /**
     * <p>[概 要] 新設中設備監視設定Enからすべての情報を削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データベースコネクション
     * @param bo ビジネスオブジェクト
     * @throws SQLException データベースアクセスエラー
     */
    private void deleteSinsetuDataSttn(DBConnection conn, SetupNewEquipMonitorBO bo) throws SQLException {

        int count = 0;
        HintClause   hintClause   = new HintClause();
        WhereClause  whereClause  = new WhereClause();

        /*
         * DELETE : 設定設備一覧に表示されているデータを消去します。
         */
        //初期化
        whereClause.clear();
        hintClause.clear();
        hintClause.setComment(hintComment);

        //DELETE
        //v2_2-20変更行
        //count = SimpleSQLExecuter.delete(conn, "E_SINSETU_KANSI", whereClause, hintClause);
        count = SimpleSQLExecuter.delete(conn, "E_SINSETU_KANSIS22", whereClause, hintClause);

        if (MHH.isDebug()) {
            MHH.debug("新設中設備監視設定En削除件数" + count);
        }
    }

    /**
     * <p>[概 要] 指定した端末管理IDに紐づく情報を対象設定用新設中設備監視設定Enから削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データベースコネクション
     * @param bo ビジネスオブジェクト
     * @throws SQLException データベースアクセスエラー
     */
    private void deleteSinsetuDataMesr(DBConnection conn, SetupNewEquipMonitorBO bo) throws SQLException {

        int count = 0;
        WhereClause  whereClause  = new WhereClause();
        HintClause   hintClause   = new HintClause();

        /*
         * DELETE : 設定設備一覧に表示されているデータを消去します。
         */
        //初期化
        whereClause.clear();
        hintClause.clear();
        hintClause.setComment(hintComment);
        whereClause.stringColumn("A_TERM_ID").equal(bo.getTermId());
        whereClause.intColumn("A_USERKBN_CD").equal(bo.getUserKbnCd());

        // 通常時の場合
        if (!bo.getOperationFlg()) {
            //DBLINKフラグを立てる
            dblinkFlg = new Boolean(true);
            //DELETE
            //v2_2-20変更行
            //count = SimpleSQLExecuter.delete(conn, "E_TS_SIN_SET_KAN", whereClause, hintClause);
            count = SimpleSQLExecuter.delete(conn, "E_TS_SIN_SET_KANS22", whereClause, hintClause);
            //DELETE
            //v2_2-20変更行
            //count = SimpleSQLExecuter.delete(conn, "E_TS_SIN_SET_KAN@" + dblinkName, whereClause, hintClause);
            count = SimpleSQLExecuter.delete(conn, "E_TS_SIN_SET_KANS22@" + dblinkName, whereClause, hintClause);

            //東西の激甚フラグが共に1(激甚時)の場合
        } else {

            //DELETE
            //v2_2-20変更行
            //count = SimpleSQLExecuter.delete(conn, "E_TS_SIN_SET_KAN", whereClause, hintClause);
            count = SimpleSQLExecuter.delete(conn, "E_TS_SIN_SET_KANS22", whereClause, hintClause);
        }

        if (MHH.isDebug()) {
            MHH.debug("対象設定用新設中設備監視設定En削除件数" + count);
        }
    }

    /**
     * <p>[概 要] 設定設備一覧テーブルに表示されている情報を新設中設備監視設定Enに登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データベースコネクション
     * @param bo ビジネスオブジェクト
     * @throws SQLException データベースアクセスエラー
     */
    private void insertSinsetuDataSttn(DBConnection conn, SetupNewEquipMonitorBO bo) throws SQLException {

        /*
         * INSERT : 新設中設備監視設定Enにテーブルの情報を登録する。
         */
        int insCnt = 0;
        InsertClause insClause  = new InsertClause();
        HintClause   hintClause   = new HintClause();

        // 個別設定の場合
        if (bo.getSetteiCdRadio() == SetteiCdConstants.INDIVIDUAL) {
            if (MHH.isDebug()) {
                MHH.debug("新設中設備監視設定En登録:個別設定");
            }

            for (int i = 0; i < bo.getSetUpTableDetail().size(); i++) {

                //登録する行を１件取得
                SetupNewEquipMonitorBO row = (SetupNewEquipMonitorBO)bo.getSetUpTableDetail().get(i);

                insClause.clear();
                hintClause.clear();
                hintClause.setComment(DBUtil.createUpdHintComment(this.getClass().getName()));

                //登録するカラムをセット
                insClause.longColumn("A_KOJI_KANSI_ID").
                   setValue(OracleSequenceGenerator.nextLongValue(conn, "A_KOJI_KANSI_ID_SEQ"));
                insClause.intColumn("A_SITEN_CD").setValue(row.getBlockCd());
                insClause.intColumn("A_EIGYO_CD").setValue(row.getPrefCd());
                insClause.intColumn("A_SC_CD").setValue(row.getScCd());
                insClause.stringColumn("A_BILL_ID").setValue(row.getBillId());
                insClause.stringColumn("A_SOTI_ID").setValue(row.getSotiId());
                insClause.intColumn("A_SETTEI_CD").setValue(bo.getSetteiCdRadio());
                insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
                insClause.stringColumn("A_REC_UPDATE_ID").setValue(bo.getPersonalUserId());

                //INSERT
                //v2_2-20変更行
                //insCnt += SimpleSQLExecuter.insert(conn, "E_SINSETU_KANSI", insClause, hintClause);
                insCnt += SimpleSQLExecuter.insert(conn, "E_SINSETU_KANSIS22", insClause, hintClause);
            }
        // 全設定の場合
        }
        //v2_2-20削除開始
        //else if (bo.getSetteiCdRadio() == SetteiCdConstants.ALL) {
            //if (MHH.isDebug()) {
            //    MHH.debug("新設中設備監視設定En登録:全設定");
            //}
            //insClause.clear();
            //hintClause.clear();
            //hintClause.setComment(DBUtil.createUpdHintComment(this.getClass().getName()));

            //登録するカラムをセット
            //insClause.longColumn("A_KOJI_KANSI_ID").
            //   setValue(OracleSequenceGenerator.nextLongValue(conn, "A_KOJI_KANSI_ID_SEQ"));
            //insClause.intColumn("A_SITEN_CD").setValue(SetteiCdAllValConstants.ALL_VAL);
            //insClause.intColumn("A_EIGYO_CD").setValue(SetteiCdAllValConstants.ALL_VAL);
            //insClause.intColumn("A_SC_CD").setValue(SetteiCdAllValConstants.ALL_VAL);
            //insClause.stringColumn("A_BILL_ID").setValue("" + SetteiCdAllValConstants.ALL_VAL);
            //insClause.stringColumn("A_SOTI_ID").setValue("" + SetteiCdAllValConstants.ALL_VAL);
            //insClause.intColumn("A_SETTEI_CD").setValue(bo.getSetteiCdRadio());
            //insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
            //insClause.stringColumn("A_REC_UPDATE_ID").setValue(bo.getPersonalUserId());

            //INSERT
            //insCnt += SimpleSQLExecuter.insert(conn, "E_SINSETU_KANSI", insClause, hintClause);
        //}
        //v2_2-20削除終了

        if (MHH.isDebug()) {
            MHH.debug("新設中設備監視設定En登録件数" + insCnt);
        }

    }

    /**
     * <p>[概 要] 設定設備一覧テーブルに表示されている情報を対象設定用新設中設備監視設定Enに登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データベースコネクション
     * @param bo ビジネスオブジェクト
     * @throws SQLException データベースアクセスエラー
     */
    private void insertSinsetuDataMesr(DBConnection conn, SetupNewEquipMonitorBO bo) throws SQLException {

        /*
         * INSERT : 対象設定用新設中設備監視設定Enにテーブルの情報を登録する。
         */
        int insCnt = 0;
        InsertClause insClause  = new InsertClause();
        HintClause   hintClause   = new HintClause();

        if (MHH.isDebug()) {
            MHH.debug("災対端末での登録処理");
            MHH.debug("設定状況CD: " + bo.getSetteiCdRadio());
        }

        // 個別設定の場合
        if (bo.getSetteiCdRadio() == SetteiCdConstants.INDIVIDUAL) {
            if (MHH.isDebug()) {
                MHH.debug("対象設定用新設中設備監視設定En登録:個別設定");
            }

            for (int i = 0; i < bo.getSetUpTableDetail().size(); i++) {

                //登録する行を１件取得
                SetupNewEquipMonitorBO row = (SetupNewEquipMonitorBO)bo.getSetUpTableDetail().get(i);

                insClause.clear();
                hintClause.clear();
                hintClause.setComment(DBUtil.createUpdHintComment(this.getClass().getName()));

                //自サイト側のシーケンスを取得
                SelectSetupNewEquipMonitorSeqDAO seqNormalDao
                    = new SelectSetupNewEquipMonitorSeqDAO(bo.getPersonalUserId(), TS_SIN_SET_KAN_ID_SEQ, true);
                List seqNormalList = (List)seqNormalDao.select(conn, bo);

                //登録するカラムをセット
                insClause.longColumn("A_TS_SIN_SET_KAN_ID").setValue(Long.parseLong(seqNormalList.get(0).toString()));
                insClause.stringColumn("A_TERM_ID").setValue(bo.getTermId());
                insClause.intColumn("A_USERKBN_CD").setValue(bo.getUserKbnCd());
                insClause.intColumn("A_SITEN_CD").setValue(row.getBlockCd());
                insClause.intColumn("A_EIGYO_CD").setValue(row.getPrefCd());
                insClause.intColumn("A_SC_CD").setValue(row.getScCd());
                insClause.stringColumn("A_BILL_ID").setValue(row.getBillId());
                insClause.stringColumn("A_SOTI_ID").setValue(row.getSotiId());
                insClause.intColumn("A_SETTEI_CD").setValue(bo.getSetteiCdRadio());
                insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
                insClause.stringColumn("A_REC_UPDATE_ID").setValue(bo.getPersonalUserId());

                //INSERT
                //v2_2-20変更行
                //insCnt += SimpleSQLExecuter.insert(conn, "E_TS_SIN_SET_KAN", insClause, hintClause);
                insCnt += SimpleSQLExecuter.insert(conn, "E_TS_SIN_SET_KANS22", insClause, hintClause);

                //通常時の場合
                if (!bo.getOperationFlg()) {
                    //DBLINKフラグを立てる
                    dblinkFlg = new Boolean(true);

                    //対抗サイト側のシーケンスを取得
                    SelectSetupNewEquipMonitorSeqDAO seqSvreDao
                        = new SelectSetupNewEquipMonitorSeqDAO(bo.getPersonalUserId(), TS_SIN_SET_KAN_ID_SEQ, false);
                    List seqSvreList = (List)seqSvreDao.select(conn, bo);

                    insClause.clear();

                    //登録するカラムをセット
                    insClause.longColumn("A_TS_SIN_SET_KAN_ID").
                        setValue(Long.parseLong(seqSvreList.get(0).toString()));
                    insClause.stringColumn("A_TERM_ID").setValue(bo.getTermId());
                    insClause.intColumn("A_USERKBN_CD").setValue(bo.getUserKbnCd());
                    insClause.intColumn("A_SITEN_CD").setValue(row.getBlockCd());
                    insClause.intColumn("A_EIGYO_CD").setValue(row.getPrefCd());
                    insClause.intColumn("A_SC_CD").setValue(row.getScCd());
                    insClause.stringColumn("A_BILL_ID").setValue(row.getBillId());
                    insClause.stringColumn("A_SOTI_ID").setValue(row.getSotiId());
                    insClause.intColumn("A_SETTEI_CD").setValue(bo.getSetteiCdRadio());
                    insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
                    insClause.stringColumn("A_REC_UPDATE_ID").setValue(bo.getPersonalUserId());

                    //INSERT
                    //v2_2-20変更行
                    //insCnt += SimpleSQLExecuter.insert(conn, "E_TS_SIN_SET_KAN@" + dblinkName, insClause, hintClause);
                    insCnt += SimpleSQLExecuter.insert(
                            conn, "E_TS_SIN_SET_KANS22@" + dblinkName, insClause, hintClause);
               }
            }
        // 全設定の場合
        }
        //v2_2-20削除開始
        //else if (bo.getSetteiCdRadio() == SetteiCdConstants.ALL) {
            //if (MHH.isDebug()) {
            //    MHH.debug("対象設定用新設中設備監視設定En登録:全設定");
            //}

            //insClause.clear();
            //hintClause.clear();
            //hintClause.setComment(DBUtil.createUpdHintComment(this.getClass().getName()));

            //自サイト側のシーケンスを取得
            //SelectSetupNewEquipMonitorSeqDAO seqNormalDao
            //    = new SelectSetupNewEquipMonitorSeqDAO(bo.getPersonalUserId(), TS_SIN_SET_KAN_ID_SEQ, true);
            //List seqNormalList = (List)seqNormalDao.select(conn, bo);

            //登録するカラムをセット
            //insClause.longColumn("A_TS_SIN_SET_KAN_ID").setValue(Long.parseLong(seqNormalList.get(0).toString()));
            //insClause.stringColumn("A_TERM_ID").setValue(bo.getTermId());
            //insClause.intColumn("A_USERKBN_CD").setValue(bo.getUserKbnCd());
            //insClause.intColumn("A_SITEN_CD").setValue(SetteiCdAllValConstants.ALL_VAL);
            //insClause.intColumn("A_EIGYO_CD").setValue(SetteiCdAllValConstants.ALL_VAL);
            //insClause.intColumn("A_SC_CD").setValue(SetteiCdAllValConstants.ALL_VAL);
            //insClause.stringColumn("A_BILL_ID").setValue("" + SetteiCdAllValConstants.ALL_VAL);
            //insClause.stringColumn("A_SOTI_ID").setValue("" + SetteiCdAllValConstants.ALL_VAL);
            //insClause.intColumn("A_SETTEI_CD").setValue(bo.getSetteiCdRadio());
            //insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
            //insClause.stringColumn("A_REC_UPDATE_ID").setValue(bo.getPersonalUserId());

            //INSERT
            //insCnt += SimpleSQLExecuter.insert(conn, "E_TS_SIN_SET_KAN", insClause, hintClause);

            //通常時の場合
            //if (!bo.getOperationFlg()) {
                //DBLINKフラグを立てる
                //dblinkFlg = new Boolean(true);

                //対抗サイト側のシーケンスを取得
                //SelectSetupNewEquipMonitorSeqDAO seqSvreDao
                //    = new SelectSetupNewEquipMonitorSeqDAO(bo.getPersonalUserId(), TS_SIN_SET_KAN_ID_SEQ, false);
                //List seqSvreList = (List)seqSvreDao.select(conn, bo);

                //insClause.clear();
                //登録するカラムをセット
                //insClause.longColumn("A_TS_SIN_SET_KAN_ID").setValue(Long.parseLong(seqSvreList.get(0).toString()));
                //insClause.stringColumn("A_TERM_ID").setValue(bo.getTermId());
                //insClause.intColumn("A_USERKBN_CD").setValue(bo.getUserKbnCd());
                //insClause.intColumn("A_SITEN_CD").setValue(SetteiCdAllValConstants.ALL_VAL);
                //insClause.intColumn("A_EIGYO_CD").setValue(SetteiCdAllValConstants.ALL_VAL);
                //insClause.intColumn("A_SC_CD").setValue(SetteiCdAllValConstants.ALL_VAL);
                //insClause.stringColumn("A_BILL_ID").setValue("" + SetteiCdAllValConstants.ALL_VAL);
                //insClause.stringColumn("A_SOTI_ID").setValue("" + SetteiCdAllValConstants.ALL_VAL);
                //insClause.intColumn("A_SETTEI_CD").setValue(bo.getSetteiCdRadio());
                //insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
                //insClause.stringColumn("A_REC_UPDATE_ID").setValue(bo.getPersonalUserId());

                //INSERT
                //insCnt += SimpleSQLExecuter.insert(conn, "E_TS_SIN_SET_KAN@" + dblinkName, insClause, hintClause);
            //}
        //}
        //v2_2-20削除終了

        if (MHH.isDebug()) {
            MHH.debug("対象設定用新設中設備監視設定En登録件数" + insCnt);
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

    /**
     * <p>[概 要] 異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo 共有オブジェクト格納オブジェクト
     */
    private void writeFatalLog(SetupNewEquipMonitorBO bo) {
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(bo.getPersonalUserId());
        logHelper.setMessageId(bo.getDialogMessageId());
        logHelper.writeLog();
    }
}

/*
 * $Log: SetupNewEquipMonitorEntBC.java,v $
 * Revision 1.5  2017/06/27 02:03:36  t.tagashira
 * DBLink名取得方法の変更
 *
 */

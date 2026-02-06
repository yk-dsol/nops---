package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.setuptarget.setupmonitorareamesrinfocustterm;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
// CWIII-0051SI 削除行
//import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.InsertClause;
import jp.co.ntt_f.ops.base.util.db.OrderByClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.InitLoadKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.KansiFlagConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.SetteiCdConstants;
import jp.co.ntt_f.ops.common.constants.TermPosCdConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.setuptarget.setupmonitorareamesrinfocustterm.SetupMonitorAreaMesrInfoCustTermBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 監視区域設定(災対・情報表示・お客様監視)登録ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2006/02/17 CWK2-0089 SI3 対応。<br>
 *            2006/12/25 v2_2-20 変更。<br>
 *            2017/05/02 III-V1-5-1 変更。<br>
 *            2017/09/22 CWIII-0051SI 修正</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.7 $</p>
 * @author 木下 章子
 * @author 2006/02/17 瀧宮 善正 CWK2-0089 SI3 リソ－ス改善
 * @author 2006/12/25 小西 仁志 v2_2-20変更
 * @author 2017/05/02 飯島 健一 III-V1-5-1 変更
 * @author 2017/09/22 田頭 翼 CWIII-0051SI 修正
 */
public final class SetupMonitorAreaMesrInfoCustTermEntBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupMonitorAreaMesrInfoCustTermEntBC.java,v 1.7 2017/06/27 10:29:39 t.tagashira Exp $";

    /**
     * 実行機能名です。
     */
    // III-V1-5-1 修正行
    //private static final String FUNCTION_NAME = "SETUP_MONITOR_AREA_MUSR_INFO_CUST_TERM_ENT_BC";
    private static final String FUNCTION_NAME = "監視区域設定(災対・情報表示・お客様監視)登録機能";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SetupMonitorAreaMesrInfoCustTermEntBC.class);

    /**
     * UPDATEカラムです。
     */
    UpdateClause updClause = new UpdateClause();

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
     * INSERTカラムです。
     */
    InsertClause insClause = new InsertClause();

    /**
     * ORDER BYカラムです。
     */
    OrderByClause ordClause = new OrderByClause();

    /**
     * プログラム名です。
     */
    private static final String PGNAME = "SetupMonitorAreaMesrInfoCustTermEntBC";

    /**
     * ヒント句 (INSERT) です。
     */
    private static final String HINT_INS = DBUtil.createInsHintComment(PGNAME);

    /**
     * ヒント句 (UPDATE) です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHintComment(PGNAME);

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment(PGNAME);

    /**
     * ヒント句 (DELETE) です。
     */
    private static final String HINT_DEL = DBUtil.createDelHintComment(PGNAME);

    /**
     * DBLINK 無を表す定数です。
     */
    private static final int DBLINK_OFF = 0;

    /**
     * DBLINK 有を表す定数です。
     */
    private static final int DBLINK_ON = 1;

    /**
     * DBリンク名称です。
     */
    private String dbLinkNm = null;


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SetupMonitorAreaMesrInfoCustTermEntBC(BusinessComponentContext context) {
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

        // 変数初期化
        int count = 0;

        // コネクションの取得
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
        AbstractCsMessage req = (AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // 電文返信用BOの作成
        SetupMonitorAreaMesrInfoCustTermBO resMessage = new SetupMonitorAreaMesrInfoCustTermBO();
        resMessage = (SetupMonitorAreaMesrInfoCustTermBO)req;

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + resMessage.toString());
        }

        if (req != null) {
            resMessage.setUserId(req.getUserId());
        }

        // CWIII-0051SI 修正開始
        //DBリンク名称を取得
        //DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        // III-V1-5-1 修正行
        //dbLinkNm = dscProxy.getEastAndWestDbLinkName();
        //dbLinkNm = dscProxy.getWestDbLinkName();
        dbLinkNm = conn.getDbLinkName();
        // CWIII-0051SI 修正終了

        // エリアビル設定、ビル(個別指定)設定が1件も登録されていない場合
        if (resMessage.getDetail().isEmpty()
                && resMessage.getBilKodetail().isEmpty()) {

            // 端末管理を更新する(初期ロード区分)
            updateInitLoadFlg(conn, req.getPersonalUserId(), resMessage);

            // 監視区域設定関連のエンティティを削除
            deleteEntity(resMessage, conn, "E_TS_KAN_AREA");        //対象設定用監視区域設定
            deleteEntity(resMessage, conn, "E_TS_KAN_SISN");        //対象設定用監視資産管理会社
            deleteEntity(resMessage, conn, "E_TS_KAN_BILL");        //対象設定用監視ビル設定
            deleteEntity(resMessage, conn, "E_TS_KAN_SET_SISN");    //対象設定用監視設備資産管理会社

            // 警報確認設定関連のエンティティを削除
            // 画面に変更があり、かつ警報確認設定が登録されていた場合
            if (resMessage.isTsKakuAreaEntryFlg()) {
                deleteEntity(resMessage, conn, "E_TS_KAKU_AREA");       //対象設定用確認区域設定
                deleteEntity(resMessage, conn, "E_TS_KAKU_SISN");       //対象設定用確認資産管理会社
                deleteEntity(resMessage, conn, "E_TS_KAKU_BILL");       //対象設定用確認ビル設定
                deleteEntity(resMessage, conn, "E_TS_KAKU_SET_SISN");   //対象設定用確認設備資産管理会社
                deleteEntity(resMessage, conn, "E_KANSI_KEIHOSBT");     //監視警報種別
                deleteEntity(resMessage, conn, "E_KANSI_TIKISBT");      //監視端子種別
                deleteEntity(resMessage, conn, "E_TS_KAAREA");          //対象設定用個別確認区域
            }

            // 画面に変更があり、かつ新設中設備監視設定が登録されていた場合
            if (resMessage.getSinSetKanFlg() != NullValueConstants.INT_NULL) {
                // 対象設定用新設中設備監視設定を削除
                //v2_2-20変更行
                //deleteEntity(resMessage, conn, "E_TS_SIN_SET_KAN");
                deleteEntity(resMessage, conn, "E_TS_SIN_SET_KANS22");
            }

            // 個別監視フラグを更新(基本監視に戻す,端末状態を非監視中に戻す)
            updateKansiFlg(conn, req.getPersonalUserId()
                    , resMessage, KansiFlagConstants.BASIC, TermPosCdConstants.BASIC,  "E_TERM");


            // III-V1-5-1 削除開始
            ////通常時
            //if (!resMessage.isSvreOperation()) {
            // III-V1-5-1 削除終了
            dblinkFlg = new Boolean(true);
            // 監視区域設定関連のエンティティを削除
            deleteEntity(resMessage, conn, "E_TS_KAN_AREA" + "@" + dbLinkNm);        //対象設定用監視区域設定
            deleteEntity(resMessage, conn, "E_TS_KAN_SISN" + "@" + dbLinkNm);        //対象設定用監視資産管理会社
            deleteEntity(resMessage, conn, "E_TS_KAN_BILL" + "@" + dbLinkNm);        //対象設定用監視ビル設定
            deleteEntity(resMessage, conn, "E_TS_KAN_SET_SISN" + "@" + dbLinkNm);    //対象設定用監視設備資産管理会社

            // 警報確認設定関連のエンティティを削除
            // 画面に変更があり、かつ警報確認設定が登録されていた場合
            if (resMessage.isTsKakuAreaEntryFlg()) {
                deleteEntity(resMessage, conn, "E_TS_KAKU_AREA" + "@" + dbLinkNm);       //対象設定用確認区域設定
                deleteEntity(resMessage, conn, "E_TS_KAKU_SISN" + "@" + dbLinkNm);       //対象設定用確認資産管理会社
                deleteEntity(resMessage, conn, "E_TS_KAKU_BILL" + "@" + dbLinkNm);       //対象設定用確認ビル設定
                deleteEntity(resMessage, conn, "E_TS_KAKU_SET_SISN" + "@" + dbLinkNm);   //対象設定用確認設備資産管理会社
                deleteEntity(resMessage, conn, "E_KANSI_KEIHOSBT" + "@" + dbLinkNm);     //監視警報種別
                deleteEntity(resMessage, conn, "E_KANSI_TIKISBT" + "@" + dbLinkNm);      //監視端子種別
                deleteEntity(resMessage, conn, "E_TS_KAAREA" + "@" + dbLinkNm);          //対象設定用個別確認区域
            }

            // 画面に変更があり、かつ新設中設備監視設定が登録されていた場合
            if (resMessage.getSinSetKanFlg() != NullValueConstants.INT_NULL) {
                // 対象設定用新設中設備監視設定を削除
                //v2_2-20変更行
                //deleteEntity(resMessage, conn, "E_TS_SIN_SET_KAN" + "@" + dbLinkNm);
                deleteEntity(resMessage, conn, "E_TS_SIN_SET_KANS22" + "@" + dbLinkNm);
            }

            // 個別監視フラグを更新(基本監視に戻す)
            updateKansiFlg(conn, req.getPersonalUserId()
                    , resMessage, KansiFlagConstants.BASIC, TermPosCdConstants.BASIC, "E_TERM" + "@" + dbLinkNm);
            // III-V1-5-1 削除行
            //}

        } else {

            // 初期ロード区分フラグがOnの場合
            if (resMessage.isInitLoadFlg()) {
                // 端末管理を更新する(初期ロード区分)
                updateInitLoadFlg(conn, req.getPersonalUserId(), resMessage);
            }

            // 画面に変更があり、かつ警報確認設定が登録されていた場合
            if (resMessage.isTsKakuAreaEntryFlg()) {

                deleteEntity(resMessage, conn, "E_TS_KAKU_AREA");       //対象設定用確認区域設定
                deleteEntity(resMessage, conn, "E_TS_KAKU_SISN");       //対象設定用確認資産管理会社
                deleteEntity(resMessage, conn, "E_TS_KAKU_BILL");       //対象設定用確認ビル設定
                deleteEntity(resMessage, conn, "E_TS_KAKU_SET_SISN");   //対象設定用確認設備資産管理会社
                deleteEntity(resMessage, conn, "E_KANSI_KEIHOSBT");     //監視警報種別
                deleteEntity(resMessage, conn, "E_KANSI_TIKISBT");      //監視端子種別
                deleteEntity(resMessage, conn, "E_TS_KAAREA");          //対象設定用個別確認区域
            }

            // 画面に変更があり、かつ新設中設備監視設定が個別で登録されていた場合
            if (resMessage.getSinSetKanFlg() == SetteiCdConstants.INDIVIDUAL) {
                // 対象設定用新設中設備監視設定を削除
                //v2_2-20変更行
                //deleteEntity(resMessage, conn, "E_TS_SIN_SET_KAN");
                deleteEntity(resMessage, conn, "E_TS_SIN_SET_KANS22");
            }

            // III-V1-5-1 削除開始
            ////東西どちらも通常運用中の場合、対向センタのDBも削除する
            //if (!resMessage.isSvreOperation()) {
            // III-V1-5-1 削除終了

            // 画面に変更があり、かつ警報確認設定が登録されていた場合
            if (resMessage.isTsKakuAreaEntryFlg()) {
                dblinkFlg = new Boolean(true);

                // 警報確認設定関連のエンティティを削除
                    deleteEntity(resMessage, conn, "E_TS_KAKU_AREA" + "@" + dbLinkNm);       //対象設定用確認区域設定
                    deleteEntity(resMessage, conn, "E_TS_KAKU_SISN" + "@" + dbLinkNm);       //対象設定用確認資産管理会社
                    deleteEntity(resMessage, conn, "E_TS_KAKU_BILL" + "@" + dbLinkNm);       //対象設定用確認ビル設定
                    deleteEntity(resMessage, conn, "E_TS_KAKU_SET_SISN" + "@" + dbLinkNm);   //対象設定用確認設備資産管理会社
                    deleteEntity(resMessage, conn, "E_KANSI_KEIHOSBT" + "@" + dbLinkNm);     //監視警報種別
                    deleteEntity(resMessage, conn, "E_KANSI_TIKISBT" + "@" + dbLinkNm);      //監視端子種別
                    deleteEntity(resMessage, conn, "E_TS_KAAREA" + "@" + dbLinkNm);          //対象設定用個別確認区域
            }

            // 画面に変更があり、かつ新設中設備監視設定が個別で登録されていた場合
            if (resMessage.getSinSetKanFlg() == SetteiCdConstants.INDIVIDUAL) {
                dblinkFlg = new Boolean(true);

                // 対象設定用新設中設備監視設定を削除
                //v2_2-20変更行
                //deleteEntity(resMessage, conn, "E_TS_SIN_SET_KAN" + "@" + dbLinkNm);
                deleteEntity(resMessage, conn, "E_TS_SIN_SET_KANS22" + "@" + dbLinkNm);
            }
            // III-V1-5-1 削除行
            //}


            // 対象設定用監視区域設定を削除する
            deleteEntity(resMessage, conn, "E_TS_KAN_AREA");
            // 対象設定用監視区域設定を登録する
            insertTsKanArea(resMessage, conn, req.getPersonalUserId(), "E_TS_KAN_AREA", DBLINK_OFF);

            // 対象設定用監視資産管理会社を削除する
            deleteEntity(resMessage, conn, "E_TS_KAN_SISN");
            // 対象設定用監視資産管理会社を登録する
            insertTsKanSisn(resMessage, conn, req.getPersonalUserId(), "E_TS_KAN_SISN", DBLINK_OFF);

            // 対象設定用監視ビル設定を削除する
            deleteEntity(resMessage, conn, "E_TS_KAN_BILL");
            // 対象設定用監視ビル設定を登録する
            insertTsKanBill(resMessage, conn, req.getPersonalUserId(), "E_TS_KAN_BILL", DBLINK_OFF);

            // 対象設定用監視設備資産管理会社を削除する
            deleteEntity(resMessage, conn, "E_TS_KAN_SET_SISN");
            // 対象設定用監視設備資産管理会社を登録する
            insertTsKanSetSisn(resMessage, conn, req.getPersonalUserId(), "E_TS_KAN_SET_SISN", DBLINK_OFF);

            count = 0; //件数初期化
            // 対象設定用監視区域設定の登録件数を取得
            count = selectTsAreaOrBilCount(resMessage, conn, "E_TS_KAN_AREA");
            // 対象設定用監視ビル設定の登録件数を取得
            count = count + selectTsAreaOrBilCount(resMessage, conn, "E_TS_KAN_BILL");

            if (count > 0) {
                // 個別監視フラグを更新(1:個別)
                updateKansiFlg(conn, req.getPersonalUserId(), resMessage
                        , KansiFlagConstants.INDIVIDUAL, TermPosCdConstants.INDIVIDUAL, "E_TERM");
            } else {
                // 個別監視フラグを更新
                updateKansiFlg(conn, req.getPersonalUserId()
                        , resMessage, KansiFlagConstants.BASIC, TermPosCdConstants.BASIC, "E_TERM");

                // 対象設定用新設中設備監視設定を削除
                //v2_2-20変更行
                //deleteEntity(resMessage, conn, "E_TS_SIN_SET_KAN");
                deleteEntity(resMessage, conn, "E_TS_SIN_SET_KANS22");

            }

            // III-V1-5-1 削除開始
            ////東西どちらも通常運用中の場合、対向センタのDBも登録処理を行う
            //if (!resMessage.isSvreOperation()) {
            // III-V1-5-1 削除終了
            dblinkFlg = new Boolean(true);
            // 対象設定用監視区域設定を削除する
            deleteEntity(resMessage, conn, "E_TS_KAN_AREA"
                    + "@" + dbLinkNm);

            // 対象設定用監視区域設定を登録する
            insertTsKanArea(resMessage, conn, req.getPersonalUserId(), "E_TS_KAN_AREA"
                    + "@" + dbLinkNm , DBLINK_ON);

            // 対象設定用監視資産管理会社を削除する
            deleteEntity(resMessage, conn, "E_TS_KAN_SISN"
                    + "@" + dbLinkNm);
            // 対象設定用監視資産管理会社を登録する
            insertTsKanSisn(resMessage, conn, req.getPersonalUserId(), "E_TS_KAN_SISN"
                    + "@" + dbLinkNm, DBLINK_ON);

            // 対象設定用監視ビル設定を削除する
            deleteEntity(resMessage, conn, "E_TS_KAN_BILL"
                    + "@" + dbLinkNm);
            // 対象設定用監視ビル設定を登録する
            insertTsKanBill(resMessage, conn, req.getPersonalUserId(), "E_TS_KAN_BILL"
                    + "@" + dbLinkNm, DBLINK_ON);

            // 対象設定用監視設備資産管理会社を削除する
            deleteEntity(resMessage, conn, "E_TS_KAN_SET_SISN"
                    + "@" + dbLinkNm);
            // 対象設定用監視設備資産管理会社を登録する
            insertTsKanSetSisn(resMessage, conn, req.getPersonalUserId(), "E_TS_KAN_SET_SISN"
                    + "@" + dbLinkNm, DBLINK_ON);

            count = 0; // 件数初期化
            // 対象設定用監視区域設定の登録件数を取得
            count = selectTsAreaOrBilCount(resMessage, conn, "E_TS_KAN_AREA");
            // 対象設定用監視ビル設定の登録件数を取得
            count = count + selectTsAreaOrBilCount(resMessage, conn, "E_TS_KAN_BILL");

            if (count > 0) {
                // 個別監視フラグを更新(1:個別)
                updateKansiFlg(conn, req.getPersonalUserId()
                        , resMessage, KansiFlagConstants.INDIVIDUAL
                        , TermPosCdConstants.INDIVIDUAL, "E_TERM@" + dbLinkNm);
            } else {
                // 個別監視フラグを更新
                updateKansiFlg(conn, req.getPersonalUserId()
                        , resMessage, KansiFlagConstants.BASIC, TermPosCdConstants.BASIC, "E_TERM@" + dbLinkNm);
                // 対象設定用新設中設備監視設定を削除
                //v2_2-20変更行
                //deleteEntity(resMessage, conn, "E_TS_SIN_SET_KAN" + "@" + dbLinkNm);
                deleteEntity(resMessage, conn, "E_TS_SIN_SET_KANS22" + "@" + dbLinkNm);
                }
            // III-V1-5-1 削除行
            //}
        }

        // 返信用電文のセット
        context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resMessage);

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
     * <p>[概 要] エンティティに対して削除処理を行います。</p>
     * <p>[詳 細] 端末管理ID、ユーザ区分CDの条件で削除する場合、このメソッドを使用します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo     ビジネスオブジェクト
     * @param conn   コネクション
     * @param entity エンティティ名
     * @throws BusinessComponentException SQLエラー
     */
    private void deleteEntity(SetupMonitorAreaMesrInfoCustTermBO bo, DBConnection conn, String entity)
                throws BusinessComponentException {

        //削除処理を行う
        where.clear();
        hintClause.clear();
        hintClause.setComment(HINT_DEL);
        where.stringColumn("A_TERM_ID").equal(bo.getTermId());        //端末管理ID(電文共通ヘッダ)
        where.intColumn("A_USERKBN_CD").equal(bo.getUserKbnCd());     //ユーザ区分CD(電文共通ヘッダ)

        try {
            //DELETE
            SimpleSQLExecuter.delete(conn, entity, where, hintClause);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 端末管理Enの、初期ロードフラグを更新する処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn   コネクション
     * @param userId   ユーザーID
     * @param bo       ビジネスオブジェクト
     * @throws BusinessComponentException SQLエラー
     */
    private void updateInitLoadFlg(DBConnection conn,
            String userId,
            SetupMonitorAreaMesrInfoCustTermBO bo)
            throws BusinessComponentException {
        where.clear();
        updClause.clear();
        hintClause.clear();

        if (MHH.isDebug()) {
            MHH.debug("初期ロードフラグを更新します。端末管理ＩＤ=[" + bo.getTermId() + "],ユーザ区分=[" + bo.getUserKbnCd() + "]");
        }

        hintClause.setComment(HINT_UPD);
        updClause.intColumn("A_INIT_LOAD_KBN_CD").setValue(InitLoadKbnCdConstants.ALL);     //初期ロード区分CD(2:全初期ロード)
        updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        updClause.stringColumn("A_REC_UPDATE_ID").setValue(userId);
        where.stringColumn("A_TERM_ID").equal(bo.getTermId());      //端末管理ID
        where.intColumn("A_USERKBN_CD").equal(bo.getUserKbnCd());   //ユーザ区分CD

        try {
            //UPDATE(端末管理)
            SimpleSQLExecuter.update(conn, "E_TERM", updClause, where, hintClause, true);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        //自センタが通常運用中の場合、対向センタも更新
        if (!bo.isSvreOperation()) {
            where.clear();
            updClause.clear();
            hintClause.clear();

            hintClause.setComment(HINT_UPD);
            updClause.intColumn("A_INIT_LOAD_KBN_CD").setValue(InitLoadKbnCdConstants.ALL); //初期ロード区分CD(2:全初期ロード)
            updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
            updClause.stringColumn("A_REC_UPDATE_ID").setValue(userId);
            where.stringColumn("A_TERM_ID").equal(bo.getTermId());      //端末管理ID
            where.intColumn("A_USERKBN_CD").equal(bo.getUserKbnCd());   //ユーザ区分CD

            try {
                //UPDATE(端末管理)
                SimpleSQLExecuter.update(conn, "E_TERM@" + dbLinkNm,
                        updClause, where, hintClause, true);
            } catch (SQLException e) {
                throw new BusinessComponentException(e.getMessage(), e);
            }
        }
    }

    /**
     * <p>[概 要] 端末管理Enの、個別監視フラグを更新する処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn   コネクション
     * @param userId ユーザーID
     * @param bo     ビジネスオブジェクト
     * @param kansiFlg 監視フラグ
     * @param termPosCd 端末状態
     * @param entity   エンティティ
     * @throws BusinessComponentException SQLエラー
     */
    private void updateKansiFlg(DBConnection conn, String userId
                                  , SetupMonitorAreaMesrInfoCustTermBO bo, int kansiFlg, int termPosCd, String entity)
                                                  throws BusinessComponentException {
        where.clear();
        updClause.clear();
        hintClause.clear();

        hintClause.setComment(HINT_UPD);
        updClause.intColumn("A_KANSI_FLG").setValue(kansiFlg);
        updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        updClause.stringColumn("A_REC_UPDATE_ID").setValue(userId);
        if (termPosCd != 0) {
            updClause.intColumn("A_TERM_POS_CD").setValue(termPosCd);
        }
        where.stringColumn("A_TERM_ID").equal(bo.getTermId());      //端末管理ID
        where.intColumn("A_USERKBN_CD").equal(bo.getUserKbnCd());   //ユーザ区分CD

        try {
            //UPDATE(端末管理)
            SimpleSQLExecuter.update(conn, entity, updClause, where, hintClause, true);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }


    /**
     * <p>[概 要] 対象設定用監視区域設定を登録する処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo        ビジネスオブジェクト
     * @param conn      コネクション
     * @param userId    ユーザーID
     * @param entity    エンティティ名
     * @param dbLinkFlg DBリンクフラグ
     * @throws BusinessComponentException SQLエラー
     */
    private void insertTsKanArea(SetupMonitorAreaMesrInfoCustTermBO bo, DBConnection conn,
                                   String userId, String entity, int dbLinkFlg)
                                                  throws BusinessComponentException {

        SetupMonitorAreaMesrInfoCustTermBO row = null;

        //CWK2-0089 SI3 修正開始
//        for (int i = 0; i < bo.getDetail().size(); i++) {

//            //登録する行を１件取得
//            row = (SetupMonitorAreaMesrInfoCustTermBO)bo.getDetail().get(i);
//            insClause.clear();
//            hintClause.clear();
//            hintClause.setComment(HINT_INS);
//            try {

//                //シーケンスを取得
//                SetupMonitorAreaMesrInfoCustTermBO seqBo = new SetupMonitorAreaMesrInfoCustTermBO();
//                seqBo.setSeq("A_TS_KAN_AREA_ID_SEQ");
//                if (dbLinkFlg == DBLINK_ON) {
//                    seqBo.setDbLinkNm("@" + dbLinkNm);
//                } else {
//                    seqBo.setDbLinkNm(null);
//                }
//                    SelectSetupMonitorAreaMesrInfoCustTermSeqDAO bilDao
//                    = new SelectSetupMonitorAreaMesrInfoCustTermSeqDAO(userId);
//                List seqList = (List)bilDao.select(conn, seqBo);
//                insClause.longColumn("A_TS_KAN_AREA_ID").setValue(Long.parseLong(seqList.get(0).toString()));
//                //登録するカラムをセット
//                insClause.stringColumn("A_TERM_ID").setValue(bo.getTermId());         //端末管理ID
//                insClause.intColumn("A_USERKBN_CD").setValue(bo.getUserKbnCd());      //ユーザ区分CD
//                insClause.intColumn("A_SITEN_CD").setValue(row.getSitenCd());         //ブロック支店CD
//                insClause.intColumn("A_EIGYO_CD").setValue(row.getEigyoCd());         //県域支店CD
//                insClause.intColumn("A_SC_CD").setValue(row.getScCd());               //サービスセンタCD
//                insClause.intColumn("A_SETTEI_CD").setValue(row.getSetteiCd());       //設定状況CD
//                insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
//                insClause.stringColumn("A_REC_UPDATE_ID").setValue(userId);

//                //INSERT
//                SimpleSQLExecuter.insert(conn, entity, insClause, hintClause);
//            } catch (SQLException e) {
//                throw new BusinessComponentException(e.getMessage(), e);
//            }
//        }

        try {

            for (int i = 0; i < bo.getDetail().size(); i++) {

                //登録する行を１件取得
                row = (SetupMonitorAreaMesrInfoCustTermBO)bo.getDetail().get(i);
                insClause.clear();
                hintClause.clear();
                hintClause.setComment(HINT_INS);

                //シーケンスを取得
                SetupMonitorAreaMesrInfoCustTermBO seqBo = new SetupMonitorAreaMesrInfoCustTermBO();
                seqBo.setSeq("A_TS_KAN_AREA_ID_SEQ");
                if (dbLinkFlg == DBLINK_ON) {
                    seqBo.setDbLinkNm("@" + dbLinkNm);
                } else {
                    seqBo.setDbLinkNm(null);
                }
                    SelectSetupMonitorAreaMesrInfoCustTermSeqDAO bilDao
                    = new SelectSetupMonitorAreaMesrInfoCustTermSeqDAO(userId);
                List seqList = (List)bilDao.select(conn, seqBo);
                insClause.longColumn("A_TS_KAN_AREA_ID").setValue(Long.parseLong(seqList.get(0).toString()));
                //登録するカラムをセット
                insClause.stringColumn("A_TERM_ID").setValue(bo.getTermId());         //端末管理ID
                insClause.intColumn("A_USERKBN_CD").setValue(bo.getUserKbnCd());      //ユーザ区分CD
                insClause.intColumn("A_SITEN_CD").setValue(row.getSitenCd());         //ブロック支店CD
                insClause.intColumn("A_EIGYO_CD").setValue(row.getEigyoCd());         //県域支店CD
                insClause.intColumn("A_SC_CD").setValue(row.getScCd());               //サービスセンタCD
                insClause.intColumn("A_SETTEI_CD").setValue(row.getSetteiCd());       //設定状況CD
                insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
                insClause.stringColumn("A_REC_UPDATE_ID").setValue(userId);

                //INSERT
                SimpleSQLExecuter.insert(conn, entity, insClause, hintClause);
            }
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
        //CWK2-0089 SI3 修正終了
    }


    /**
     * <p>[概 要] 対象設定用監視資産管理会社を登録する処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo     ビジネスオブジェクト
     * @param conn   コネクション
     * @param userId ユーザーID
     * @param entity エンティティ名
     * @param dbLinkFlg dbリンクフラグ
     * @throws BusinessComponentException SQLエラー
     */
    private void insertTsKanSisn(SetupMonitorAreaMesrInfoCustTermBO bo,
                                    DBConnection conn,
                                    String userId,
                                    String entity,
                                    int dbLinkFlg)
                     throws BusinessComponentException {

        SetupMonitorAreaMesrInfoCustTermBO row = null;

        //CWK2-0089 SI3 修正開始
//        for (int i = 0; i < bo.getBildetail().size(); i++) {

//            //登録する行を１件取得
//            row = (SetupMonitorAreaMesrInfoCustTermBO)bo.getBildetail().get(i);
//            insClause.clear();
//            hintClause.clear();
//            hintClause.setComment(HINT_INS);

//            try {
//                //シーケンスを取得
//                SetupMonitorAreaMesrInfoCustTermBO seqBo = new SetupMonitorAreaMesrInfoCustTermBO();
//                seqBo.setSeq("A_TS_KAN_SISN_ID_SEQ");
//               if (dbLinkFlg == DBLINK_ON) {
//                    seqBo.setDbLinkNm("@" + dbLinkNm);
//                } else {
//                    seqBo.setDbLinkNm(null);
//                }
//                SelectSetupMonitorAreaMesrInfoCustTermSeqDAO bilDao
//                    = new SelectSetupMonitorAreaMesrInfoCustTermSeqDAO(userId);
//                List seqList = (List)bilDao.select(conn, seqBo);
//                insClause.longColumn("A_TS_KAN_SISN_ID").setValue(Long.parseLong(seqList.get(0).toString()));
//                //登録するカラムをセット
//                insClause.stringColumn("A_TERM_ID").setValue(bo.getTermId());         //端末管理ID
//                insClause.intColumn("A_USERKBN_CD").setValue(bo.getUserKbnCd());      //ユーザ区分CD
//                insClause.intColumn("A_SISNKAI_SBT").setValue(bo.getSisnkaiSbt());    //資産管理会社識別
//                insClause.intColumn("A_SISNKAI_CD").setValue(row.getSisnkaiCd());     //資産管理会社CD
//                insClause.intColumn("A_SETTEI_CD").setValue(row.getSetteiCd());       //設定状況CD
//                insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
//                insClause.stringColumn("A_REC_UPDATE_ID").setValue(userId);

//                //INSERT
//                SimpleSQLExecuter.insert(conn, entity, insClause, hintClause);
//            } catch (SQLException e) {
//                throw new BusinessComponentException(e.getMessage(), e);
//            }
//        }

        try {

            for (int i = 0; i < bo.getBildetail().size(); i++) {

                //登録する行を１件取得
                row = (SetupMonitorAreaMesrInfoCustTermBO)bo.getBildetail().get(i);
                insClause.clear();
                hintClause.clear();
                hintClause.setComment(HINT_INS);

                //シーケンスを取得
                SetupMonitorAreaMesrInfoCustTermBO seqBo = new SetupMonitorAreaMesrInfoCustTermBO();
                seqBo.setSeq("A_TS_KAN_SISN_ID_SEQ");
                if (dbLinkFlg == DBLINK_ON) {
                    seqBo.setDbLinkNm("@" + dbLinkNm);
                } else {
                    seqBo.setDbLinkNm(null);
                }
                SelectSetupMonitorAreaMesrInfoCustTermSeqDAO bilDao
                    = new SelectSetupMonitorAreaMesrInfoCustTermSeqDAO(userId);
                List seqList = (List)bilDao.select(conn, seqBo);
                insClause.longColumn("A_TS_KAN_SISN_ID").setValue(Long.parseLong(seqList.get(0).toString()));
                //登録するカラムをセット
                insClause.stringColumn("A_TERM_ID").setValue(bo.getTermId());         //端末管理ID
                insClause.intColumn("A_USERKBN_CD").setValue(bo.getUserKbnCd());      //ユーザ区分CD
                insClause.intColumn("A_SISNKAI_SBT").setValue(bo.getSisnkaiSbt());    //資産管理会社識別
                insClause.intColumn("A_SISNKAI_CD").setValue(row.getSisnkaiCd());     //資産管理会社CD
                insClause.intColumn("A_SETTEI_CD").setValue(row.getSetteiCd());       //設定状況CD
                insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
                insClause.stringColumn("A_REC_UPDATE_ID").setValue(userId);

                //INSERT
                SimpleSQLExecuter.insert(conn, entity, insClause, hintClause);
            }
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
        //CWK2-0089 SI3 修正終了
    }

    /**
     * <p>[概 要] 対象設定用監視ビル設定を登録する処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo     ビジネスオブジェクト
     * @param conn   コネクション
     * @param userId ユーザーID
     * @param entity エンティティ名
     * @param dbLinkFlg dbリンクフラグ
     * @throws BusinessComponentException SQLエラー
     */
    private void insertTsKanBill(SetupMonitorAreaMesrInfoCustTermBO bo,
                                    DBConnection conn, String userId,
                                    String entity,
                                    int dbLinkFlg)
                     throws BusinessComponentException {

        SetupMonitorAreaMesrInfoCustTermBO row = null;

        //CWK2-0089 SI3 修正開始
//        for (int i = 0; i < bo.getBilKodetail().size(); i++) {

//            //登録する行を１件取得
//            row = (SetupMonitorAreaMesrInfoCustTermBO)bo.getBilKodetail().get(i);
//            insClause.clear();
//            hintClause.clear();
//            hintClause.setComment(HINT_INS);

//            try {
//                //シーケンスを取得
//                SetupMonitorAreaMesrInfoCustTermBO seqBo = new SetupMonitorAreaMesrInfoCustTermBO();
//                seqBo.setSeq("A_TS_KAN_BILL_ID_SEQ");
//                if (dbLinkFlg == DBLINK_ON) {
//                    seqBo.setDbLinkNm("@" + dbLinkNm);
//                } else {
//                    seqBo.setDbLinkNm(null);
//                }
//                    SelectSetupMonitorAreaMesrInfoCustTermSeqDAO bilDao
//                    = new SelectSetupMonitorAreaMesrInfoCustTermSeqDAO(userId);
//                List seqList = (List)bilDao.select(conn, seqBo);
//                insClause.longColumn("A_TS_KAN_BILL_ID").setValue(Long.parseLong(seqList.get(0).toString()));
//                //登録するカラムをセット
//                insClause.stringColumn("A_TERM_ID").setValue(bo.getTermId());         //端末管理ID
//                insClause.intColumn("A_USERKBN_CD").setValue(bo.getUserKbnCd());      //ユーザ区分CD
//                insClause.intColumn("A_SITEN_CD").setValue(row.getSitenCd());         //ブロック支店CD
//                insClause.intColumn("A_EIGYO_CD").setValue(row.getEigyoCd());         //県域支店CD
//                insClause.intColumn("A_SC_CD").setValue(row.getScCd());               //サービスセンタCD
//                insClause.stringColumn("A_BILL_ID").setValue(row.getBillId());        //ビルID
//                insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
//                insClause.stringColumn("A_REC_UPDATE_ID").setValue(userId);

//                //INSERT
//                SimpleSQLExecuter.insert(conn, entity, insClause, hintClause);
//            } catch (SQLException e) {
//                throw new BusinessComponentException(e.getMessage(), e);
//            }
//        }

        try {

            for (int i = 0; i < bo.getBilKodetail().size(); i++) {

                //登録する行を１件取得
                row = (SetupMonitorAreaMesrInfoCustTermBO)bo.getBilKodetail().get(i);
                insClause.clear();
                hintClause.clear();
                hintClause.setComment(HINT_INS);

                //シーケンスを取得
                SetupMonitorAreaMesrInfoCustTermBO seqBo = new SetupMonitorAreaMesrInfoCustTermBO();
                seqBo.setSeq("A_TS_KAN_BILL_ID_SEQ");
                if (dbLinkFlg == DBLINK_ON) {
                    seqBo.setDbLinkNm("@" + dbLinkNm);
                } else {
                    seqBo.setDbLinkNm(null);
                }
                    SelectSetupMonitorAreaMesrInfoCustTermSeqDAO bilDao
                    = new SelectSetupMonitorAreaMesrInfoCustTermSeqDAO(userId);
                List seqList = (List)bilDao.select(conn, seqBo);
                insClause.longColumn("A_TS_KAN_BILL_ID").setValue(Long.parseLong(seqList.get(0).toString()));
                //登録するカラムをセット
                insClause.stringColumn("A_TERM_ID").setValue(bo.getTermId());         //端末管理ID
                insClause.intColumn("A_USERKBN_CD").setValue(bo.getUserKbnCd());      //ユーザ区分CD
                insClause.intColumn("A_SITEN_CD").setValue(row.getSitenCd());         //ブロック支店CD
                insClause.intColumn("A_EIGYO_CD").setValue(row.getEigyoCd());         //県域支店CD
                insClause.intColumn("A_SC_CD").setValue(row.getScCd());               //サービスセンタCD
                insClause.stringColumn("A_BILL_ID").setValue(row.getBillId());        //ビルID
                insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
                insClause.stringColumn("A_REC_UPDATE_ID").setValue(userId);

                //INSERT
                SimpleSQLExecuter.insert(conn, entity, insClause, hintClause);
            }
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
        //CWK2-0089 SI3 修正終了
    }

    /**
     * <p>[概 要] 対象設定用監視設備資産管理会社を登録する処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo     ビジネスオブジェクト
     * @param conn   コネクション
     * @param userId ユーザーID
     * @param entity エンティティ名
     * @param dbLinkFlg dbリンクフラグ
     * @throws BusinessComponentException SQLエラー
     */
    private void insertTsKanSetSisn(SetupMonitorAreaMesrInfoCustTermBO bo,
                                    DBConnection conn, String userId,
                                    String entity,
                                    int dbLinkFlg)
                     throws BusinessComponentException {

        SetupMonitorAreaMesrInfoCustTermBO row = null;

        //CWK2-0089 SI3 修正開始
//        for (int i = 0; i < bo.getEquipdetail().size(); i++) {

//            //登録する行を１件取得
//            row = (SetupMonitorAreaMesrInfoCustTermBO)bo.getEquipdetail().get(i);
//            insClause.clear();
//            hintClause.clear();
//            hintClause.setComment(HINT_INS);

//            try {
//                //シーケンスを取得
//                SetupMonitorAreaMesrInfoCustTermBO seqBo = new SetupMonitorAreaMesrInfoCustTermBO();
//                seqBo.setSeq("A_TS_KAN_SET_SISN_ID_SEQ");
//                if (dbLinkFlg == DBLINK_ON) {
//                    seqBo.setDbLinkNm("@" + dbLinkNm);
//                } else {
//                    seqBo.setDbLinkNm(null);
//                }
//                    SelectSetupMonitorAreaMesrInfoCustTermSeqDAO bilDao
//                    = new SelectSetupMonitorAreaMesrInfoCustTermSeqDAO(userId);
//                List seqList = (List)bilDao.select(conn, seqBo);
//                insClause.longColumn("A_TS_KAN_SET_SISN_ID").setValue(Long.parseLong(seqList.get(0).toString()));
//                //登録するカラムをセット
//                insClause.stringColumn("A_TERM_ID").setValue(bo.getTermId());         //端末管理ID
//                insClause.intColumn("A_USERKBN_CD").setValue(bo.getUserKbnCd());      //ユーザ区分CD
//               insClause.intColumn("A_SISNKAI_CD").setValue(row.getSisnkaiCd());     //資産管理会社CD
//                insClause.intColumn("A_SETTEI_CD").setValue(row.getSetteiCd());       //設定状況CD
//                insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
//                insClause.stringColumn("A_REC_UPDATE_ID").setValue(userId);

//                //INSERT
//                SimpleSQLExecuter.insert(conn, entity, insClause, hintClause);
//            } catch (SQLException e) {
//              throw new BusinessComponentException(e.getMessage(), e);
//            }
//        }

        try {

            for (int i = 0; i < bo.getEquipdetail().size(); i++) {

                // 登録する行を１件取得
                row = (SetupMonitorAreaMesrInfoCustTermBO) bo.getEquipdetail().get(i);
                insClause.clear();
                hintClause.clear();
                hintClause.setComment(HINT_INS);

                //シーケンスを取得
                SetupMonitorAreaMesrInfoCustTermBO seqBo = new SetupMonitorAreaMesrInfoCustTermBO();
                seqBo.setSeq("A_TS_KAN_SET_SISN_ID_SEQ");
                if (dbLinkFlg == DBLINK_ON) {
                    seqBo.setDbLinkNm("@" + dbLinkNm);
                } else {
                    seqBo.setDbLinkNm(null);
                }
                    SelectSetupMonitorAreaMesrInfoCustTermSeqDAO bilDao
                    = new SelectSetupMonitorAreaMesrInfoCustTermSeqDAO(userId);
                List seqList = (List)bilDao.select(conn, seqBo);
                insClause.longColumn("A_TS_KAN_SET_SISN_ID").setValue(Long.parseLong(seqList.get(0).toString()));
                //登録するカラムをセット
                insClause.stringColumn("A_TERM_ID").setValue(bo.getTermId());         //端末管理ID
                insClause.intColumn("A_USERKBN_CD").setValue(bo.getUserKbnCd());      //ユーザ区分CD
                insClause.intColumn("A_SISNKAI_CD").setValue(row.getSisnkaiCd());     //資産管理会社CD
                insClause.intColumn("A_SETTEI_CD").setValue(row.getSetteiCd());       //設定状況CD
                insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
                insClause.stringColumn("A_REC_UPDATE_ID").setValue(userId);

                // INSERT
                SimpleSQLExecuter.insert(conn, entity, insClause, hintClause);
            }
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
        // CWK2-0089 SI3 修正終了
    }

    /**
     * <p>[概 要] 対象設定用監視区域設定Enまたは対象設定用ビル設定Enより、登録件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo         ビジネスオブジェクト
     * @param conn       コネクション
     * @param entity     エンティティ
     * @return int
     * @throws BusinessComponentException SQLエラー
     */
    private int selectTsAreaOrBilCount(SetupMonitorAreaMesrInfoCustTermBO bo,
                                         DBConnection conn,
                                         String entity)
                                        throws BusinessComponentException {

        int count = 0;
        where.clear();
        hintClause.clear();
        hintClause.setComment(HINT_SEL);

        where.stringColumn("A_TERM_ID").equal(bo.getTermId());      //端末管理ID
        where.intColumn("A_USERKBN_CD").equal(bo.getUserKbnCd());   //ユーザ区分CD

        try {
            count = SimpleSQLExecuter.selectCount(conn, entity, where, hintClause);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        //取得件数を返却
        return count;
    }


}

/*
 * $Log: SetupMonitorAreaMesrInfoCustTermEntBC.java,v $
 * Revision 1.7  2017/06/27 10:29:39  t.tagashira
 * 修正をもとの状態へ戻す。
 * 製造レビュー＿コメント票（様式）V4 - 全国端末区域設定.xls No4-8の対応
 *
 */

package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.setuptarget.setupalarmconfirmmesrinfocustterm;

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
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.InsertClause;
import jp.co.ntt_f.ops.base.util.db.OrderByClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.InsertOppositeTsKaareaDAO;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.InsertSetupAlarmConfirmMesrInfoCustTermBilNmlDAO;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.InsertSetupAlarmConfirmMesrInfoCustTermBilViewDAO;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.MesrTerminalBO;
import jp.co.ntt_f.ops.common.constants.InitLoadKbnCdConstants;
//III-V1-5-1 削除行
//import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.SetteiCdAllValConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.setuptarget.setupalarmconfirmmesrinfocustterm.SetupAlarmConfirmMesrInfoCustTermBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 警報確認設定(災対・情報表示・お客様監視)登録ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2006/02/17 CWK2-0089 SI3 対応。<br>
 *            2008/06/10 故障管理ID:0000380 変更。<br>
 *            2017/05/12 III-V1-5-1 対応。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 木下 章子
 * @author 2006/02/17 瀧宮 善正 CWK2-0089 SI3 リソ－ス改善
 * @author 2008/06/10 阿部 雄太 故障管理ID:0000380 対応
 * @author 2017/05/12 飯島 健一 III-V1-5-1 変更。
 */
public final class SetupAlarmConfirmMesrInfoCustTermEntBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * 実行機能名です。
     */
    // III-V1-5-1 修正行
//    private static final String FUNCTION_NAME = "SETUP_ALARM_CONFIRM_MUSR_INFO_CUST_TERM_ENT_BC";
    private static final String FUNCTION_NAME = "警報確認設定(災対・情報表示・お客様監視)登録機能";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SetupAlarmConfirmMesrInfoCustTermEntBC.class);

    /**
     * プログラム名です。
     */
    private static final String PGNAME = "SetupAlarmConfirmMesrInfoCustTermEntBC";

    /**
     * DBLINK 無を表す定数です。
     */
    private static final int DBLINK_OFF = 0;

    /**
     * DBLINK 有を表す定数です。
     */
    private static final int DBLINK_ON = 1;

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
     * ヒント句 (INSERT) です。
     */
    private String hintCommentIns = DBUtil.createInsHintComment(PGNAME);

    /**
     * ヒント句 (UPDATE) です。
     */
    private String hintCommentUpd = DBUtil.createUpdHintComment(PGNAME);

    /**
     * ヒント句 (SELECT) です。
     */
    private String hintCommentSel = DBUtil.createSelHintComment(PGNAME);

    /**
     * ヒント句 (DELETE) です。
     */
    private String hintCommentDel = DBUtil.createDelHintComment(PGNAME);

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
    public SetupAlarmConfirmMesrInfoCustTermEntBC(BusinessComponentContext context) {
        super(context);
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
        SetupAlarmConfirmMesrInfoCustTermBO resMessage = new SetupAlarmConfirmMesrInfoCustTermBO();
        resMessage = (SetupAlarmConfirmMesrInfoCustTermBO)req;

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + resMessage.toString());
        }

        if (req != null) {
            resMessage.setUserId(req.getUserId());
        }

        // DBリンク名称を取得
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        // III-V1-5-1 修正行
        //dbLinkNm = dscProxy.getEastAndWestDbLinkName();
        dbLinkNm = conn.getDbLinkName();


        // 初期ロードチェック
        // 変更FLGを初期化する
        boolean changeFlg = false;

        // 対象設定用確認区域設定での差異をチェックする
        changeFlg = differenceCheckTsKanArea(resMessage, conn);

        // 対象設定用確認区域設定 変更ありの場合
        if (changeFlg) {
            // 端末管理を更新する(初期ロード区分)
            updateInitLoadFlg(conn, req.getPersonalUserId(), resMessage);
        }


        // 対象設定用確認区域設定 変更なしの場合
        if (!changeFlg) {

            // 対象設定用確認ビル設定での差異をチェックする
            changeFlg = differenceCheckTsKakBill(resMessage, conn);

            // 対象設定用確認ビル設定 変更ありの場合
            if (changeFlg) {
                // 端末管理を更新する(初期ロード区分)
                updateInitLoadFlg(conn, req.getPersonalUserId(), resMessage);
            }
        }

        List entryInfo = new ArrayList();
        List clientInfo = new ArrayList();

        // 対象設定用確認ビル設定 変更なしの場合
        if (!changeFlg) {

            // 対象設定用確認資産管理会社の登録されている情報を取得する
            entryInfo = selectSisnkaiCd(resMessage, conn, "E_TS_KAKU_SISN");

            for (int i = 0; i < resMessage.getBildetail().size(); i++) {
                SetupAlarmConfirmMesrInfoCustTermBO bo = new SetupAlarmConfirmMesrInfoCustTermBO();
                bo = (SetupAlarmConfirmMesrInfoCustTermBO)resMessage.getBildetail().get(i);
                clientInfo.add(Integer.toString(bo.getSisnkaiCd()));
            }

            changeFlg = differenceCheck(entryInfo, clientInfo);
            // 対象設定用確認資産管理会社 変更ありの場合
            if (changeFlg) {
                // 端末管理を更新する(初期ロード区分)
                updateInitLoadFlg(conn, req.getPersonalUserId(), resMessage);
            }
        }

        //対象設定用確認資産管理会社 変更なしの場合
        if (!changeFlg) {
            //対象設定用確認設備資産管理会社の登録されている情報を取得する
            entryInfo = selectSisnkaiCd(resMessage, conn, "E_TS_KAKU_SET_SISN");
            //変更FLGを初期化する
            changeFlg = false;
            clientInfo = new ArrayList();
            for (int i = 0; i < resMessage.getEquipdetail().size(); i++) {
                SetupAlarmConfirmMesrInfoCustTermBO bo = new SetupAlarmConfirmMesrInfoCustTermBO();
                bo = (SetupAlarmConfirmMesrInfoCustTermBO)resMessage.getEquipdetail().get(i);
                clientInfo.add(Integer.toString(bo.getSisnkaiCd()));
            }

            changeFlg = differenceCheck(entryInfo, clientInfo);

            if (changeFlg) {
                //端末管理を更新する(初期ロード区分)
                updateInitLoadFlg(conn, req.getPersonalUserId(), resMessage);
            }
        }

        //対象設定用確認設備資産管理会社 変更なしの場合
        if (!changeFlg) {
            //監視警報種別の登録されている情報を取得する
            entryInfo = selectSbtCd(resMessage, conn, "E_KANSI_KEIHOSBT", 0);
            //変更FLGを初期化する
            changeFlg = false;
            clientInfo = new ArrayList();
            if (MHH.isDebug()) {
                MHH.debug("監視警報区分:1:" + resMessage.getKeihousbtDetail());
            }
            for (int i = 0; i < resMessage.getKeihousbtDetail().size(); i++) {
                SetupAlarmConfirmMesrInfoCustTermBO bo = new SetupAlarmConfirmMesrInfoCustTermBO();
                bo = (SetupAlarmConfirmMesrInfoCustTermBO)resMessage.getKeihousbtDetail().get(i);
                clientInfo.add(Integer.toString(bo.getKeihousbtCd()));
            }

            if (MHH.isDebug()) {
                MHH.debug("監視警報区分:2");
            }
            changeFlg = differenceCheck(entryInfo, clientInfo);

            if (changeFlg) {
                //端末管理を更新する(初期ロード区分)
                updateInitLoadFlg(conn, req.getPersonalUserId(), resMessage);
            }
        }

        //変更なしの場合
        if (!changeFlg) {
            //監視端子種別を取得
            entryInfo = selectSbtCd(resMessage, conn, "E_KANSI_TIKISBT", 1);
            //変更FLGを初期化する
            changeFlg = false;
            clientInfo = new ArrayList();
            for (int i = 0; i < resMessage.getTikitansisbtDetail().size(); i++) {
                SetupAlarmConfirmMesrInfoCustTermBO bo = new SetupAlarmConfirmMesrInfoCustTermBO();
                bo = (SetupAlarmConfirmMesrInfoCustTermBO)resMessage.getTikitansisbtDetail().get(i);
                clientInfo.add(Integer.toString(bo.getKeihousbtCd()));
            }

            changeFlg = differenceCheck(entryInfo, clientInfo);

            if (changeFlg) {
                //端末管理を更新する(初期ロード区分)
                updateInitLoadFlg(conn, req.getPersonalUserId(), resMessage);
            }
        }
        // 確認設定情報クリア判定フラグ取得
        boolean isEnt = (resMessage.getDetail().size() + resMessage.getBilKodetail().size() > 0);

        //対象設定用確認区域設定を削除する
        deleteEntity(resMessage, conn, "E_TS_KAKU_AREA");
        if (isEnt) {
            //対象設定用確認区域設定を登録する
            insertTsKakuArea(resMessage, conn, req.getPersonalUserId(), "E_TS_KAKU_AREA", DBLINK_OFF);
        }

        //対象設定用確認資産管理会社を削除する
        deleteEntity(resMessage, conn, "E_TS_KAKU_SISN");
        if (isEnt) {
            //対象設定用確認資産管理会社を登録する
            insertTsKakuSisn(resMessage, conn, req.getPersonalUserId(), "E_TS_KAKU_SISN", DBLINK_OFF);
        }

        //対象設定用確認ビル設定を削除する
        deleteEntity(resMessage, conn, "E_TS_KAKU_BILL");
        if (isEnt) {
            //対象設定用確認ビル設定を登録する
            insertTsKakuBill(resMessage, conn, req.getPersonalUserId(), "E_TS_KAKU_BILL", DBLINK_OFF);
        }

        //対象設定用確認設備資産管理会社を削除する
        deleteEntity(resMessage, conn, "E_TS_KAKU_SET_SISN");
        if (isEnt) {
            //対象設定用確認設備資産管理会社を登録する
            insertTsKakuSetSisn(resMessage, conn, req.getPersonalUserId(), "E_TS_KAKU_SET_SISN", DBLINK_OFF);
        }

        //監視警報種別を削除する
        deleteEntity(resMessage, conn, "E_KANSI_KEIHOSBT");
        if (isEnt) {
            //監視警報種別を登録する
            insertKansiKeihosbt(resMessage, conn, req.getPersonalUserId(), "E_KANSI_KEIHOSBT", DBLINK_OFF);
        }

        // 監視端子種別を削除する
        deleteEntity(resMessage, conn, "E_KANSI_TIKISBT");
        if (isEnt) {
            // 監視端子種別を登録する
            insertKansiTikisbt(resMessage, conn, req.getPersonalUserId(), "E_KANSI_TIKISBT", DBLINK_OFF);
        }

        //故障管理ID:0000380 削除開始
        // 対象設定用個別確認区域を削除する
        //deleteEntity(resMessage, conn, "E_TS_KAAREA");
        //if (isEnt) {
            //対象設定用個別確認区域を登録する
        //    insertTsKaArea(resMessage, conn, req.getPersonalUserId(), DBLINK_OFF);
        //}
        //故障管理ID:0000380 削除終了

        //通常運用中の場合
        if (!resMessage.isSvreOperation()) {
            dblinkFlg = new Boolean(true);
            //対象設定用確認区域設定を削除する
            deleteEntity(resMessage, conn, "E_TS_KAKU_AREA"
                    + "@" + dbLinkNm);
            if (isEnt) {
                //対象設定用確認区域設定を登録する
                insertTsKakuArea(resMessage, conn, req.getPersonalUserId(), "E_TS_KAKU_AREA"
                        + "@" + dbLinkNm , DBLINK_ON);
            }

            //対象設定用確認資産管理会社を削除する
            deleteEntity(resMessage, conn, "E_TS_KAKU_SISN"
            + "@" + dbLinkNm);
            if (isEnt) {
                //対象設定用確認資産管理会社を登録する
                insertTsKakuSisn(resMessage, conn, req.getPersonalUserId(), "E_TS_KAKU_SISN"
                        + "@" + dbLinkNm, DBLINK_ON);
            }

            //対象設定用確認ビル設定を削除する
            deleteEntity(resMessage, conn, "E_TS_KAKU_BILL"
            + "@" + dbLinkNm);
            if (isEnt) {
                //対象設定用確認ビル設定を登録する
                insertTsKakuBill(resMessage, conn, req.getPersonalUserId(), "E_TS_KAKU_BILL"
                        + "@" + dbLinkNm, DBLINK_ON);
            }

            //対象設定用確認設備資産管理会社を削除する
            deleteEntity(resMessage, conn, "E_TS_KAKU_SET_SISN"
            + "@" + dbLinkNm);
            if (isEnt) {
                //対象設定用確認設備資産管理会社を登録する
                insertTsKakuSetSisn(resMessage, conn, req.getPersonalUserId(), "E_TS_KAKU_SET_SISN"
                        + "@" + dbLinkNm, DBLINK_ON);
            }

            //監視警報種別を削除する
            deleteEntity(resMessage, conn, "E_KANSI_KEIHOSBT"
            + "@" + dbLinkNm);
            if (isEnt) {
                //監視警報種別を登録する
                insertKansiKeihosbt(resMessage, conn, req.getPersonalUserId(), "E_KANSI_KEIHOSBT"
                + "@" + dbLinkNm, DBLINK_ON);
            }

            //監視端子種別を削除する
            deleteEntity(resMessage, conn, "E_KANSI_TIKISBT"
            + "@" + dbLinkNm);
            if (isEnt) {
                //監視端子種別を登録する
                insertKansiTikisbt(resMessage, conn, req.getPersonalUserId(), "E_KANSI_TIKISBT"
                + "@" + dbLinkNm, DBLINK_ON);
            }

            // 故障管理ID:0000380 削除開始
            //対象設定用個別確認区域を削除する
            //deleteEntity(resMessage, conn, "E_TS_KAAREA"
            //+ "@" + dbLinkNm);
            //if (isEnt) {
                //対象設定用個別確認区域を登録する
            //    insertOppositeTsKaArea(resMessage, conn, req.getPersonalUserId());
            //}
            // 故障管理ID:0000380 削除開始
        }

        //故障管理ID:0000380 追加開始
        //対象設定用個別確認区域を削除する
        deleteEntity(resMessage, conn, "E_TS_KAAREA");
        if (isEnt) {
            // 対象設定用個別確認区域を登録する
            insertTsKaArea(resMessage, conn, req.getPersonalUserId(), DBLINK_OFF);
        }

        //通常運用中の場合
        if (!resMessage.isSvreOperation()) {
            dblinkFlg = new Boolean(true);
            //対象設定用個別確認区域を削除する
            deleteEntity(resMessage, conn, "E_TS_KAAREA"
            + "@" + dbLinkNm);
            if (isEnt) {
                //対象設定用個別確認区域を登録する
                insertOppositeTsKaArea(resMessage, conn, req.getPersonalUserId());
            }
        }
        // 故障管理ID:0000380 追加終了

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 応答電文" + resMessage.toString());
        }

        //返信用電文のセット
        context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resMessage);

    }

    /**
     * <p>[概 要] パラメータで指定されたエンティティに対して削除処理を行います。</p>
     * <p>[詳 細] 端末管理ID、ユーザ区分CDの条件で削除する場合、このメソッドを使用します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    bo     ビジネスオブジェクト
     * @param    conn   コネクション
     * @param    entity エンティティ名
     * @throws   BusinessComponentException SQLエラー
     */
    private void deleteEntity(SetupAlarmConfirmMesrInfoCustTermBO bo, DBConnection conn, String entity)
                throws BusinessComponentException {

        //削除処理を行う
        where.clear();
        hintClause.clear();
        hintClause.setComment(hintCommentDel);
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
     * <p>[概 要] 監視警報種別,監視端子種別エンティティの取得を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    bo     ビジネスオブジェクト
     * @param    conn   コネクション
     * @param    entity エンティティ名
     * @param    sbt    エンティティ種別
     * @return   監視警報種別ＣＤリストまたは、監視端子種別ＣＤリスト
     * @throws BusinessComponentException SQLエラー
     */
    private List selectSbtCd(SetupAlarmConfirmMesrInfoCustTermBO bo, DBConnection conn, String entity, int sbt)
                throws BusinessComponentException {

        List entryInfo = new ArrayList();
        HashMap data = null;

        selClause.clear();
        where.clear();
        hintClause.clear();
        ordClause.clear();
        hintClause.setComment(hintCommentSel);
        // 項目
        if (sbt == 0) {
            selClause.column("A_KEIHOUSBT_CD");          //警報種別ＣＤ
        } else if (sbt == 1) {
            selClause.column("A_TIKITANSISBT_CD");       //地気端子種別ＣＤ
        }
        // 検索条件
        where.stringColumn("A_TERM_ID").equal(bo.getTermId());
        where.intColumn("A_USERKBN_CD").equal(bo.getUserKbnCd());

        try {
            // 処理実行
            Iterator it
               = SimpleSQLExecuter.select(conn, entity, selClause, where, ordClause, hintClause).iterator();
            while (it.hasNext()) {
                data = (HashMap)it.next();
                if (sbt == 0) {
                    entryInfo.add(data.get("A_KEIHOUSBT_CD").toString());
                } else if (sbt == 1) {
                    entryInfo.add(data.get("A_TIKITANSISBT_CD").toString());
                }
            }

            return entryInfo;
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 画面情報とＤＢの区域情報との差分を判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    bo     ビジネスオブジェクト
     * @param    conn   コネクション
     * @return   判定結果 差分があれば true、なければ false
     * @throws   BusinessComponentException SQLエラー
     */
    private boolean differenceCheckTsKanArea(SetupAlarmConfirmMesrInfoCustTermBO bo, DBConnection conn)
                throws BusinessComponentException {

        // ＤＢ情報取得
        List entryInfo = selectTsKanArea(bo, conn);
        HashMap data;
        // 画面情報取得
        List clientInfo = bo.getDetail();
        SetupAlarmConfirmMesrInfoCustTermBO inpData;

        if (clientInfo.size() != entryInfo.size()) {
            MHH.debug("対象設定用確認区域設定で差異（件数）を発見");
            return true;
        }
        Iterator it = entryInfo.iterator();
        int cursor = 0;

        while (it.hasNext()) {
            data = (HashMap)it.next();
            inpData = (SetupAlarmConfirmMesrInfoCustTermBO)clientInfo.get(cursor++);

            // サービスセンタＣＤ
            int scCd = ((BigDecimal)data.get("A_SC_CD")).intValue();
            if (scCd != inpData.getScCd()) {
                // 差異があればフラグを真にする
                if (MHH.isDebug()) {
                    MHH.debug("対象設定用確認区域設定で差異（サービスセンタＣＤ）を発見");
                }
                return true;
            }
            // サービスセンタＣＤが"０"の場合のみ、以下の判定を行う
            if (scCd != SetteiCdAllValConstants.ALL_VAL) {
                continue;
            }

            // 県域支店ＣＤ
            int eigyoCd = ((BigDecimal)data.get("A_EIGYO_CD")).intValue();
            if (eigyoCd != inpData.getEigyoCd()) {
                // 差異があればフラグを真にする
                if (MHH.isDebug()) {
                    MHH.debug("対象設定用確認区域設定で差異（県域支店）を発見");
                }
                return true;
            }
            // 県域支店ＣＤが"０"の場合のみ、以下の判定を行う
            if (eigyoCd != SetteiCdAllValConstants.ALL_VAL) {
                continue;
            }

            // ブロック支店
            if (((BigDecimal)data.get("A_SITEN_CD")).intValue() != inpData.getSitenCd()) {
                // 差異があればフラグを真にする
                if (MHH.isDebug()) {
                    MHH.debug("対象設定用確認区域設定で差異（ブロック支店ＣＤ）を発見");
                }
                return true;
            }

        }
        return false;
    }

    /**
     * <p>[概 要] 対象設定用確認区域設定エンティティより、区域情報の取得を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    bo     ビジネスオブジェクト
     * @param    conn   コネクション
     * @return   区域情報リスト
     * @throws   BusinessComponentException SQLエラー
     */
    private List selectTsKanArea(SetupAlarmConfirmMesrInfoCustTermBO bo, DBConnection conn)
                throws BusinessComponentException {

        List entryInfo = new ArrayList();

        selClause.clear();
        where.clear();
        hintClause.clear();
        ordClause.clear();
        hintClause.setComment(hintCommentSel);

        // 項目
        selClause.column("A_SITEN_CD");                          //ブロック支店CD
        selClause.column("A_EIGYO_CD");                          //県域CD
        selClause.column("A_SC_CD");                             //サービスセンタCD
        // 検索条件
        where.stringColumn("A_TERM_ID").equal(bo.getTermId());        //端末管理ID(電文共通ヘッダ)
        where.intColumn("A_USERKBN_CD").equal(bo.getUserKbnCd());     //ユーザ区分CD(電文共通ヘッダ)
        // オーダ
        ordClause.column("A_SITEN_CD");                          //ブロック支店CD
        ordClause.column("A_EIGYO_CD");                          //県域CD
        ordClause.column("A_SC_CD");                             //サービスセンタCD

        try {
            // 処理実行
            entryInfo = (List)SimpleSQLExecuter.select(conn, "E_TS_KAKU_AREA", selClause, where, ordClause, hintClause);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
        return entryInfo;
    }

    /**
     * <p>[概 要] 画面情報とＤＢのビル情報との差分を判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    bo     ビジネスオブジェクト
     * @param    conn   コネクション
     * @return   判定結果 差分があれば true、なければ false
     * @throws   BusinessComponentException SQLエラー
     */
    private boolean differenceCheckTsKakBill(SetupAlarmConfirmMesrInfoCustTermBO bo, DBConnection conn)
                throws BusinessComponentException {

        // ＤＢ情報取得
        List entryInfo = selectTsKakBill(bo, conn);
        HashMap data;
        // 画面情報取得
        List clientInfo = bo.getBilKodetail();
        SetupAlarmConfirmMesrInfoCustTermBO inpData;

        if (clientInfo.size() != entryInfo.size()) {
            // 差異があればフラグを真にする
            if (MHH.isDebug()) {
                MHH.debug("対象設定用確認ビル設定で差異（件数）を発見");
            }
            return true;
        }
        Iterator it = entryInfo.iterator();
        int cursor = 0;

        while (it.hasNext()) {
            data = (HashMap)it.next();
            inpData = (SetupAlarmConfirmMesrInfoCustTermBO)clientInfo.get(cursor++);

            // ビルＩＤ
            String billId = ((String)data.get("A_BILL_ID")).trim();
            if (!billId.equals(inpData.getBillId())) {
                // 差異があればフラグを真にする
                if (MHH.isDebug()) {
                    MHH.debug("対象設定用確認ビル設定で差異（ビルＩＤ）を発見");
                }
                return true;
            }

        }
        return false;
    }

    /**
     * <p>[概 要] 対象設定用確認ビル設定エンティティより、ビル情報の取得を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    bo     ビジネスオブジェクト
     * @param    conn   コネクション
     * @return   ビル情報リスト
     * @throws   BusinessComponentException SQLエラー
     */
    private List selectTsKakBill(SetupAlarmConfirmMesrInfoCustTermBO bo, DBConnection conn)
                throws BusinessComponentException {

        List entryInfo = new ArrayList();

        selClause.clear();
        where.clear();
        hintClause.clear();
        ordClause.clear();
        hintClause.setComment(hintCommentSel);

        // 項目
        selClause.column("A_BILL_ID");                           //ビルCD
        // 検索条件
        where.stringColumn("A_TERM_ID").equal(bo.getTermId());        //端末管理ID(電文共通ヘッダ)
        where.intColumn("A_USERKBN_CD").equal(bo.getUserKbnCd());     //ユーザ区分CD(電文共通ヘッダ)
        // オーダ
        ordClause.column("A_SITEN_CD");                          //ブロック支店CD
        ordClause.column("A_EIGYO_CD");                          //県域CD
        ordClause.column("A_SC_CD");                             //サービスセンタCD
        ordClause.column("A_BILL_ID");                           //ビルCD

        try {
            // 処理実行
            entryInfo = (List)SimpleSQLExecuter.select(conn, "E_TS_KAKU_BILL", selClause, where, ordClause, hintClause);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
        return entryInfo;
    }

    /**
     * <p>[概 要] 指定されたエンティティより、資産管理会社の取得を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    bo     ビジネスオブジェクト
     * @param    conn   コネクション
     * @param    entity エンティティ
     * @return   資産管理会社ＣＤリスト
     * @throws   BusinessComponentException SQLエラー
     */
    private List selectSisnkaiCd(SetupAlarmConfirmMesrInfoCustTermBO bo, DBConnection conn, String entity)
                throws BusinessComponentException {

        List entryInfo = new ArrayList();
        HashMap data = null;

        selClause.clear();
        where.clear();
        hintClause.clear();
        ordClause.clear();
        hintClause.setComment(hintCommentSel);
        // 項目
        selClause.column("A_SISNKAI_CD");                             //資産管理会社CD
        // 検索条件
        where.stringColumn("A_TERM_ID").equal(bo.getTermId());        //端末管理ID(電文共通ヘッダ)
        where.intColumn("A_USERKBN_CD").equal(bo.getUserKbnCd());     //ユーザ区分CD(電文共通ヘッダ)

        try {
            // 処理実行
            Iterator it
                = SimpleSQLExecuter.select(conn, entity, selClause, where, ordClause, hintClause).iterator();

            while (it.hasNext()) {
                data = (HashMap)it.next();
                entryInfo.add(data.get("A_SISNKAI_CD").toString());

            }

            if (MHH.isDebug()) {
                MHH.debug(entity + "：" + entryInfo.toString());
            }

            return entryInfo;
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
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
                                     SetupAlarmConfirmMesrInfoCustTermBO bo)
                                                  throws BusinessComponentException {
        where.clear();
        updClause.clear();
        hintClause.clear();

        hintClause.setComment(hintCommentUpd);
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

            hintClause.setComment(hintCommentUpd);
            updClause.intColumn("A_INIT_LOAD_KBN_CD").setValue(InitLoadKbnCdConstants.ALL); //初期ロード区分CD(2:全初期ロード)
            updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
            updClause.stringColumn("A_REC_UPDATE_ID").setValue(userId);
            where.stringColumn("A_TERM_ID").equal(bo.getTermId());      //端末管理ID
            where.intColumn("A_USERKBN_CD").equal(bo.getUserKbnCd());   //ユーザ区分CD

            try {
                dblinkFlg = new Boolean(true);
                //UPDATE(端末管理)
                SimpleSQLExecuter.update(conn, "E_TERM@" + dbLinkNm,
                        updClause, where, hintClause, true);
            } catch (SQLException e) {
                throw new BusinessComponentException(e.getMessage(), e);
            }
        }
    }

    /**
     * <p>[概 要] 対象設定用確認区域設定に登録する処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    bo        ビジネスオブジェクト
     * @param    conn      コネクション
     * @param    userId    ユーザーID
     * @param    entity    エンティティ名
     * @param    dbLinkFlg DBリンクフラグ
     * @throws   BusinessComponentException SQLエラー
     */
    private void insertTsKakuArea(SetupAlarmConfirmMesrInfoCustTermBO bo, DBConnection conn,
                                   String userId, String entity, int dbLinkFlg)
            throws BusinessComponentException {

        SetupAlarmConfirmMesrInfoCustTermBO row = null;

        //CWK2-0089 SI3 修正開始
//        for (int i = 0; i < bo.getDetail().size(); i++) {

//            //登録する行を１件取得
//            row = (SetupAlarmConfirmMesrInfoCustTermBO)bo.getDetail().get(i);
//            insClause.clear();
//            hintClause.clear();
//            hintClause.setComment(hintCommentIns);
//            try {

//                //シーケンスを取得
//                SetupAlarmConfirmMesrInfoCustTermBO seqBo = new SetupAlarmConfirmMesrInfoCustTermBO();
//                seqBo.setSeq("A_TS_KAKU_AREA_ID_SEQ");
//                if (dbLinkFlg == DBLINK_ON) {
//                    seqBo.setDbLinkNm("@" + dbLinkNm);
//                } else {
//                    seqBo.setDbLinkNm(null);
//                }
//                SelectSetupAlarmConfirmMesrInfoCustTermSeqDAO bilDao
//                    = new SelectSetupAlarmConfirmMesrInfoCustTermSeqDAO(userId);
//                List seqList = (List)bilDao.select(conn, seqBo);
//                insClause.longColumn("A_TS_KAKU_AREA_ID").setValue(Long.parseLong(seqList.get(0).toString()));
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
                row = (SetupAlarmConfirmMesrInfoCustTermBO)bo.getDetail().get(i);
                insClause.clear();
                hintClause.clear();
                hintClause.setComment(hintCommentIns);

                //シーケンスを取得
                SetupAlarmConfirmMesrInfoCustTermBO seqBo = new SetupAlarmConfirmMesrInfoCustTermBO();
                seqBo.setSeq("A_TS_KAKU_AREA_ID_SEQ");
                if (dbLinkFlg == DBLINK_ON) {
                    seqBo.setDbLinkNm("@" + dbLinkNm);
                } else {
                    seqBo.setDbLinkNm(null);
                }
                SelectSetupAlarmConfirmMesrInfoCustTermSeqDAO bilDao
                    = new SelectSetupAlarmConfirmMesrInfoCustTermSeqDAO(userId);
                List seqList = (List)bilDao.select(conn, seqBo);
                insClause.longColumn("A_TS_KAKU_AREA_ID").setValue(Long.parseLong(seqList.get(0).toString()));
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
     * <p>[概 要] 対象設定用確認資産管理会社に登録する処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    bo     ビジネスオブジェクト
     * @param    conn   コネクション
     * @param    userId ユーザーID
     * @param    entity エンティティ名
     * @param    dbLinkFlg dbリンクフラグ
     * @throws   BusinessComponentException SQLエラー
     */
    private void insertTsKakuSisn(SetupAlarmConfirmMesrInfoCustTermBO bo,
                                    DBConnection conn,
                                    String userId,
                                    String entity,
                                    int dbLinkFlg)
            throws BusinessComponentException {

        SetupAlarmConfirmMesrInfoCustTermBO row = null;

        //CWK2-0089 SI3 修正開始
//        for (int i = 0; i < bo.getBildetail().size(); i++) {

//            //登録する行を１件取得
//            row = (SetupAlarmConfirmMesrInfoCustTermBO)bo.getBildetail().get(i);
//            insClause.clear();
//            hintClause.clear();
//            hintClause.setComment(hintCommentIns);

//            try {
//                //シーケンスを取得
//                SetupAlarmConfirmMesrInfoCustTermBO seqBo = new SetupAlarmConfirmMesrInfoCustTermBO();
//                seqBo.setSeq("A_TS_KAKU_SISN_ID_SEQ");
//                if (dbLinkFlg == DBLINK_ON) {
//                    seqBo.setDbLinkNm("@" + dbLinkNm);
//                } else {
//                    seqBo.setDbLinkNm(null);
//                }
//                SelectSetupAlarmConfirmMesrInfoCustTermSeqDAO bilDao
//                    = new SelectSetupAlarmConfirmMesrInfoCustTermSeqDAO(userId);
//                List seqList = (List)bilDao.select(conn, seqBo);
//                insClause.longColumn("A_TS_KAKU_SISN_ID").setValue(Long.parseLong(seqList.get(0).toString()));
//                //登録するカラムをセット
//                insClause.stringColumn("A_TERM_ID").setValue(bo.getTermId());         //端末管理ID
//                insClause.intColumn("A_USERKBN_CD").setValue(bo.getUserKbnCd());      //ユーザ区分CD
//                insClause.intColumn("A_SISNKAI_SBT").setValue(bo.getSisnkaiSbt());    //資産管理会社識別
//                insClause.intColumn("A_SISNKAI_CD").setValue(row.getSisnkaiCd());     //資産管理会社CD
//                insClause.intColumn("A_SETTEI_CD").setValue(row.getSetteiCd());       //設定状況CD
//                insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
//                insClause.stringColumn("A_REC_UPDATE_ID").setValue(userId);

//                //INSERT
//               SimpleSQLExecuter.insert(conn, entity, insClause, hintClause);

//            } catch (SQLException e) {
//                throw new BusinessComponentException(e.getMessage(), e);
//            }
//        }

        try {

            for (int i = 0; i < bo.getBildetail().size(); i++) {

                //登録する行を１件取得
                row = (SetupAlarmConfirmMesrInfoCustTermBO)bo.getBildetail().get(i);
                insClause.clear();
                hintClause.clear();
                hintClause.setComment(hintCommentIns);

                //シーケンスを取得
                SetupAlarmConfirmMesrInfoCustTermBO seqBo = new SetupAlarmConfirmMesrInfoCustTermBO();
                seqBo.setSeq("A_TS_KAKU_SISN_ID_SEQ");
                if (dbLinkFlg == DBLINK_ON) {
                    seqBo.setDbLinkNm("@" + dbLinkNm);
                } else {
                    seqBo.setDbLinkNm(null);
                }
                SelectSetupAlarmConfirmMesrInfoCustTermSeqDAO bilDao
                    = new SelectSetupAlarmConfirmMesrInfoCustTermSeqDAO(userId);
                List seqList = (List)bilDao.select(conn, seqBo);
                insClause.longColumn("A_TS_KAKU_SISN_ID").setValue(Long.parseLong(seqList.get(0).toString()));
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
     * <p>[概 要] 対象設定用確認ビル設定に登録する処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    bo     ビジネスオブジェクト
     * @param    conn   コネクション
     * @param    userId ユーザーID
     * @param    entity エンティティ名
     * @param    dbLinkFlg dbリンクフラグ
     * @throws   BusinessComponentException SQLエラー
     */
    private void insertTsKakuBill(SetupAlarmConfirmMesrInfoCustTermBO bo,
                                    DBConnection conn, String userId,
                                    String entity,
                                    int dbLinkFlg)
            throws BusinessComponentException {

        SetupAlarmConfirmMesrInfoCustTermBO row = null;

        //CWK2-0089 SI3 修正開始
//        for (int i = 0; i < bo.getBilKodetail().size(); i++) {

//            //登録する行を１件取得
//            row = (SetupAlarmConfirmMesrInfoCustTermBO)bo.getBilKodetail().get(i);
//            insClause.clear();
//            hintClause.clear();
//            hintClause.setComment(hintCommentIns);

//            try {
//                //シーケンスを取得
//                SetupAlarmConfirmMesrInfoCustTermBO seqBo = new SetupAlarmConfirmMesrInfoCustTermBO();
//                seqBo.setSeq("A_TS_KAKU_BILL_ID_SEQ");
//                if (dbLinkFlg == DBLINK_ON) {
//                    seqBo.setDbLinkNm("@" + dbLinkNm);
//                } else {
//                    seqBo.setDbLinkNm(null);
//                }
//                SelectSetupAlarmConfirmMesrInfoCustTermSeqDAO bilDao
//                    = new SelectSetupAlarmConfirmMesrInfoCustTermSeqDAO(userId);
//                List seqList = (List)bilDao.select(conn, seqBo);
//                insClause.longColumn("A_TS_KAKU_BILL_ID").setValue(Long.parseLong(seqList.get(0).toString()));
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
                row = (SetupAlarmConfirmMesrInfoCustTermBO)bo.getBilKodetail().get(i);
                insClause.clear();
                hintClause.clear();
                hintClause.setComment(hintCommentIns);

                //シーケンスを取得
                SetupAlarmConfirmMesrInfoCustTermBO seqBo = new SetupAlarmConfirmMesrInfoCustTermBO();
                seqBo.setSeq("A_TS_KAKU_BILL_ID_SEQ");
                if (dbLinkFlg == DBLINK_ON) {
                    seqBo.setDbLinkNm("@" + dbLinkNm);
                } else {
                    seqBo.setDbLinkNm(null);
                }
                SelectSetupAlarmConfirmMesrInfoCustTermSeqDAO bilDao
                    = new SelectSetupAlarmConfirmMesrInfoCustTermSeqDAO(userId);
                List seqList = (List)bilDao.select(conn, seqBo);
                insClause.longColumn("A_TS_KAKU_BILL_ID").setValue(Long.parseLong(seqList.get(0).toString()));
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
     * <p>[概 要] 対象設定用確認設備資産管理会社に登録する処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    bo     ビジネスオブジェクト
     * @param    conn   コネクション
     * @param    userId ユーザーID
     * @param    entity エンティティ名
     * @param    dbLinkFlg dbリンクフラグ
     * @throws   BusinessComponentException SQLエラー
     */
    private void insertTsKakuSetSisn(SetupAlarmConfirmMesrInfoCustTermBO bo,
                                    DBConnection conn, String userId,
                                    String entity,
                                    int dbLinkFlg)
            throws BusinessComponentException {

        SetupAlarmConfirmMesrInfoCustTermBO row = null;

        //CWK2-0089 SI3 修正開始
//        for (int i = 0; i < bo.getEquipdetail().size(); i++) {

//            //登録する行を１件取得
//            row = (SetupAlarmConfirmMesrInfoCustTermBO)bo.getEquipdetail().get(i);
//            insClause.clear();
//            hintClause.clear();
//            hintClause.setComment(hintCommentIns);

//            try {
//                //シーケンスを取得
//                SetupAlarmConfirmMesrInfoCustTermBO seqBo = new SetupAlarmConfirmMesrInfoCustTermBO();
//                seqBo.setSeq("A_TS_KAKU_SET_SISN_ID_SEQ");
//                if (dbLinkFlg == DBLINK_ON) {
//                    seqBo.setDbLinkNm("@" + dbLinkNm);
//                } else {
//                    seqBo.setDbLinkNm(null);
//                }
//                SelectSetupAlarmConfirmMesrInfoCustTermSeqDAO bilDao
//                    = new SelectSetupAlarmConfirmMesrInfoCustTermSeqDAO(userId);
//                List seqList = (List)bilDao.select(conn, seqBo);
//                insClause.longColumn("A_TS_KAKU_SET_SISN_ID").setValue(Long.parseLong(seqList.get(0).toString()));
//                //登録するカラムをセット
//                insClause.stringColumn("A_TERM_ID").setValue(bo.getTermId());         //端末管理ID
//                insClause.intColumn("A_USERKBN_CD").setValue(bo.getUserKbnCd());      //ユーザ区分CD
//                insClause.intColumn("A_SISNKAI_CD").setValue(row.getSisnkaiCd());     //資産管理会社CD
//                insClause.intColumn("A_SETTEI_CD").setValue(row.getSetteiCd());       //設定状況CD
//                insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
//                insClause.stringColumn("A_REC_UPDATE_ID").setValue(userId);

//                //INSERT
//                SimpleSQLExecuter.insert(conn, entity, insClause, hintClause);
//           } catch (SQLException e) {
//                throw new BusinessComponentException(e.getMessage(), e);
//            }
//        }

        try {

            for (int i = 0; i < bo.getEquipdetail().size(); i++) {

                //登録する行を１件取得
                row = (SetupAlarmConfirmMesrInfoCustTermBO)bo.getEquipdetail().get(i);
                insClause.clear();
                hintClause.clear();
                hintClause.setComment(hintCommentIns);

                //シーケンスを取得
                SetupAlarmConfirmMesrInfoCustTermBO seqBo = new SetupAlarmConfirmMesrInfoCustTermBO();
                seqBo.setSeq("A_TS_KAKU_SET_SISN_ID_SEQ");
                if (dbLinkFlg == DBLINK_ON) {
                    seqBo.setDbLinkNm("@" + dbLinkNm);
                } else {
                    seqBo.setDbLinkNm(null);
                }
                SelectSetupAlarmConfirmMesrInfoCustTermSeqDAO bilDao
                    = new SelectSetupAlarmConfirmMesrInfoCustTermSeqDAO(userId);
                List seqList = (List)bilDao.select(conn, seqBo);
                insClause.longColumn("A_TS_KAKU_SET_SISN_ID").setValue(Long.parseLong(seqList.get(0).toString()));
                //登録するカラムをセット
                insClause.stringColumn("A_TERM_ID").setValue(bo.getTermId());         //端末管理ID
                insClause.intColumn("A_USERKBN_CD").setValue(bo.getUserKbnCd());      //ユーザ区分CD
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
     * <p>[概 要] 監視警報種別に登録する処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    bo        ビジネスオブジェクト
     * @param    conn      コネクション
     * @param    userId    ユーザーID
     * @param    entity    エンティティ名
     * @param    dbLinkFlg dbリンクフラグ
     * @throws   BusinessComponentException SQLエラー
     */
    private void insertKansiKeihosbt(SetupAlarmConfirmMesrInfoCustTermBO bo,
                                      DBConnection conn,
                                      String userId,
                                      String entity,
                                      int dbLinkFlg)
            throws BusinessComponentException {

        SetupAlarmConfirmMesrInfoCustTermBO row = null;

        //CWK2-0089 SI3 修正開始
//        for (int i = 0; i < bo.getKeihousbtDetail().size(); i++) {

//            //登録する行を１件取得
//            row = (SetupAlarmConfirmMesrInfoCustTermBO)bo.getKeihousbtDetail().get(i);
//            insClause.clear();
//            hintClause.clear();
//            hintClause.setComment(hintCommentIns);

//            try {
//                //シーケンスを取得
//                SetupAlarmConfirmMesrInfoCustTermBO seqBo = new SetupAlarmConfirmMesrInfoCustTermBO();
//                seqBo.setSeq("A_KANSI_KEIHOSBT_ID_SEQ");
//                if (dbLinkFlg == DBLINK_ON) {
//                    dblinkFlg = new Boolean(true);
//                    seqBo.setDbLinkNm("@" + dbLinkNm);
//                } else {
//                    seqBo.setDbLinkNm(null);
//                }
//                    SelectSetupAlarmConfirmMesrInfoCustTermSeqDAO bilDao
//                    = new SelectSetupAlarmConfirmMesrInfoCustTermSeqDAO(userId);
//                List seqList = (List)bilDao.select(conn, seqBo);
//                insClause.longColumn("A_KANSI_KEIHOSBT_ID").setValue(Long.parseLong(seqList.get(0).toString()));
//                //登録するカラムをセット
//                insClause.stringColumn("A_TERM_ID").setValue(bo.getTermId());         //端末管理ID
//                insClause.intColumn("A_USERKBN_CD").setValue(bo.getUserKbnCd());      //ユーザ区分CD
//                insClause.intColumn("A_KEIHOUSBT_CD").setValue(row.getKeihousbtCd()); //警報種別CD
//                insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
//                insClause.stringColumn("A_REC_UPDATE_ID").setValue(userId);

//                //INSERT
//                SimpleSQLExecuter.insert(conn, entity, insClause, hintClause);
//            } catch (SQLException e) {
//                throw new BusinessComponentException(e.getMessage(), e);
//            }
//        }

        try {

            for (int i = 0; i < bo.getKeihousbtDetail().size(); i++) {

                //登録する行を１件取得
                row = (SetupAlarmConfirmMesrInfoCustTermBO)bo.getKeihousbtDetail().get(i);
                insClause.clear();
                hintClause.clear();
                hintClause.setComment(hintCommentIns);

                //シーケンスを取得
                SetupAlarmConfirmMesrInfoCustTermBO seqBo = new SetupAlarmConfirmMesrInfoCustTermBO();
                seqBo.setSeq("A_KANSI_KEIHOSBT_ID_SEQ");
                if (dbLinkFlg == DBLINK_ON) {
                    dblinkFlg = new Boolean(true);
                    seqBo.setDbLinkNm("@" + dbLinkNm);
                } else {
                    seqBo.setDbLinkNm(null);
                }
                SelectSetupAlarmConfirmMesrInfoCustTermSeqDAO bilDao
                = new SelectSetupAlarmConfirmMesrInfoCustTermSeqDAO(userId);
                List seqList = (List)bilDao.select(conn, seqBo);
                insClause.longColumn("A_KANSI_KEIHOSBT_ID").setValue(Long.parseLong(seqList.get(0).toString()));
                //登録するカラムをセット
                insClause.stringColumn("A_TERM_ID").setValue(bo.getTermId());         //端末管理ID
                insClause.intColumn("A_USERKBN_CD").setValue(bo.getUserKbnCd());      //ユーザ区分CD
                insClause.intColumn("A_KEIHOUSBT_CD").setValue(row.getKeihousbtCd()); //警報種別CD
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
     * <p>[概 要] 監視端子種別に登録する処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    bo        ビジネスオブジェクト
     * @param    conn      コネクション
     * @param    userId    ユーザーID
     * @param    entity    エンティティ名
     * @param    dbLinkFlg dbリンクフラグ
     * @throws   BusinessComponentException SQLエラー
     */
    private void insertKansiTikisbt(SetupAlarmConfirmMesrInfoCustTermBO bo,
                                      DBConnection conn,
                                      String userId,
                                      String entity,
                                      int dbLinkFlg)
            throws BusinessComponentException {

        SetupAlarmConfirmMesrInfoCustTermBO row = null;

        //CWK2-0089 SI3 修正開始
//        for (int i = 0; i < bo.getTikitansisbtDetail().size(); i++) {

//            //登録する行を１件取得
//            row = (SetupAlarmConfirmMesrInfoCustTermBO)bo.getTikitansisbtDetail().get(i);
//            insClause.clear();
//            hintClause.clear();
//            hintClause.setComment(hintCommentIns);

//            try {
//                //シーケンスを取得
//                SetupAlarmConfirmMesrInfoCustTermBO seqBo = new SetupAlarmConfirmMesrInfoCustTermBO();
//                seqBo.setSeq("A_KANSI_TIKISBT_ID_SEQ");
//                if (dbLinkFlg == DBLINK_ON) {
//                    dblinkFlg = new Boolean(true);
//                    seqBo.setDbLinkNm("@" + dbLinkNm);
//                } else {
//                    seqBo.setDbLinkNm(null);
//                }
//                SelectSetupAlarmConfirmMesrInfoCustTermSeqDAO bilDao
//                    = new SelectSetupAlarmConfirmMesrInfoCustTermSeqDAO(userId);
//                List seqList = (List)bilDao.select(conn, seqBo);
//                insClause.longColumn("A_KANSI_TIKISBT_ID").setValue(Long.parseLong(seqList.get(0).toString()));
//                //登録するカラムをセット
//                insClause.stringColumn("A_TERM_ID").setValue(bo.getTermId());
//                insClause.intColumn("A_USERKBN_CD").setValue(bo.getUserKbnCd());
//                insClause.intColumn("A_TIKITANSISBT_CD").setValue(row.getKeihousbtCd());
//                insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
//                insClause.stringColumn("A_REC_UPDATE_ID").setValue(userId);

//                //INSERT
//                SimpleSQLExecuter.insert(conn, entity, insClause, hintClause);
//            } catch (SQLException e) {
//                throw new BusinessComponentException(e.getMessage(), e);
//            }
//        }

        try {

            for (int i = 0; i < bo.getTikitansisbtDetail().size(); i++) {

                //登録する行を１件取得
                row = (SetupAlarmConfirmMesrInfoCustTermBO)bo.getTikitansisbtDetail().get(i);
                insClause.clear();
                hintClause.clear();
                hintClause.setComment(hintCommentIns);

                //シーケンスを取得
                SetupAlarmConfirmMesrInfoCustTermBO seqBo = new SetupAlarmConfirmMesrInfoCustTermBO();
                seqBo.setSeq("A_KANSI_TIKISBT_ID_SEQ");
                if (dbLinkFlg == DBLINK_ON) {
                    dblinkFlg = new Boolean(true);
                    seqBo.setDbLinkNm("@" + dbLinkNm);
                } else {
                    seqBo.setDbLinkNm(null);
                }
                SelectSetupAlarmConfirmMesrInfoCustTermSeqDAO bilDao
                    = new SelectSetupAlarmConfirmMesrInfoCustTermSeqDAO(userId);
                List seqList = (List)bilDao.select(conn, seqBo);
                insClause.longColumn("A_KANSI_TIKISBT_ID").setValue(Long.parseLong(seqList.get(0).toString()));
                //登録するカラムをセット
                insClause.stringColumn("A_TERM_ID").setValue(bo.getTermId());
                insClause.intColumn("A_USERKBN_CD").setValue(bo.getUserKbnCd());
                insClause.intColumn("A_TIKITANSISBT_CD").setValue(row.getKeihousbtCd());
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
     * <p>[概 要] 対象設定用個別確認区域に登録する処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    bo     ビジネスオブジェクト
     * @param    conn   コネクション
     * @param    personalUserId 個人ユーザーID
     * @throws   BusinessComponentException SQLエラー
     */
    private void insertOppositeTsKaArea(SetupAlarmConfirmMesrInfoCustTermBO bo,
                                    DBConnection               conn,
                                    String                     personalUserId)
                                                throws BusinessComponentException {
        // 共通ＤＡＯ用パラメータ設定
        MesrTerminalBO param = new MesrTerminalBO();
        param.setTermId(bo.getTermId());            // 端末管理ＩＤ
        param.setUserKbnCd(bo.getUserKbnCd());      // ユーザ区分ＣＤ
        param.setRecUpdateId(personalUserId);
        param.setDbLinkNmInsert("@" + dbLinkNm);

        InsertOppositeTsKaareaDAO insDao = new InsertOppositeTsKaareaDAO(FUNCTION_NAME, personalUserId);
        try {
            insDao.insert(conn, param);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

    }

    /**
     * <p>[概 要] 対象設定用個別確認区域に登録する処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    bo     ビジネスオブジェクト
     * @param    conn   コネクション
     * @param    personalUserId 個人ユーザーID
     * @param    dbLinkFlg dbリンクフラグ
     * @throws BusinessComponentException SQLエラー
     */
    private void insertTsKaArea(SetupAlarmConfirmMesrInfoCustTermBO bo,
                                 DBConnection               conn,
                                 String                     personalUserId,
                                 int                       dbLinkFlg)
                                                  throws BusinessComponentException {
        try {

            // 共通ＤＡＯ用パラメータ設定
            MesrTerminalBO param = new MesrTerminalBO();
            param.setTermId(bo.getTermId());            // 端末管理ＩＤ
            param.setUserKbnCd(bo.getUserKbnCd());      // ユーザ区分ＣＤ
            param.setOpcSbtCd(bo.getOpcSbtCd());        // 東西ＯＰＣ識別ＣＤ
            param.setSisnkaiSbt(bo.getSisnkaiSbt());    // 資産管理会社識別
            param.setSetteiCd(((SetupAlarmConfirmMesrInfoCustTermBO)bo.getBildetail().get(0)).getSetteiCd()); // 設定状況ＣＤ
            param.setRecUpdateId(personalUserId);

            //DBリンク
            if (dbLinkFlg == DBLINK_ON) {
                dblinkFlg = new Boolean(true);
                param.setDbLinkNmInsert("@" + dbLinkNm);
            } else {
                param.setDbLinkNmInsert("");
            }

            // 全国端末の場合、東西両方のスキーマを参照し、東スキーマの対象設定用個別確認区域に
            // レコードを登録
            if (bo.isAllAreasClientFlg()) {
                // III-V1-5-1 修正行
                //if (!bo.isSvreOperation()) {
                dblinkFlg = new Boolean(true);
                //全国で通常運用時(東西のセンタを参照)
                param.setDbLinkNm("@" + dbLinkNm);
                InsertSetupAlarmConfirmMesrInfoCustTermBilNmlDAO insDao
                = new InsertSetupAlarmConfirmMesrInfoCustTermBilNmlDAO(FUNCTION_NAME, personalUserId);
                insDao.insert(conn, param);
                // III-V1-5-1 削除開始
                //} else {
                //    //全国で激甚運用時の場合(VIEWを参照)
                //    InsertSetupAlarmConfirmMesrInfoCustTermBilViewDAO insDao
                //    = new InsertSetupAlarmConfirmMesrInfoCustTermBilViewDAO(FUNCTION_NAME, personalUserId);
                //    insDao.insert(conn, param);
                //}
                // III-V1-5-1 削除終了
            } else {
                //全国以外(自センタを参照)
                param.setDbLinkNm(null);
                InsertSetupAlarmConfirmMesrInfoCustTermBilNmlDAO insDao
                = new InsertSetupAlarmConfirmMesrInfoCustTermBilNmlDAO(FUNCTION_NAME, personalUserId);
                insDao.insert(conn, param);
            }
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }


    /**
     * <p>[概 要] 差分チェックを行います。</p>
     * <p>[詳 細] パラメータの登録情報と画面情報を比較し、差分があるかどうかをチェックします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    entryInfo   登録情報
     * @param    clientInfo  画面情報
     * @return   変更フラグ
     */
     private boolean differenceCheck(List entryInfo, List clientInfo) {
         //フラグを初期化
         boolean changeFlg = false;
         boolean equalFlg  = false;  //同一のものがあるかどうか確認するフラグ（あればtrue）
         for (int i = 0; i < entryInfo.size(); i++) {
             equalFlg  = false;
             for (int j = 0; j < clientInfo.size(); j++) {

                 if (entryInfo.get(i).toString().equals(clientInfo.get(j).toString())) {
                     equalFlg = true;
                     break;
                 }
             }
             if (!equalFlg) {
                 changeFlg =  true;
             }
         }

         equalFlg  = false;
         for (int i = 0; i < clientInfo.size(); i++) {
             equalFlg  = false;
             for (int j = 0; j < entryInfo.size(); j++) {

                 if (clientInfo.get(i).toString().equals(entryInfo.get(j).toString())) {
                     equalFlg = true;
                     break;
                 }
             }
             if (!equalFlg) {
                 changeFlg = true;
             }
         }

         return changeFlg;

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

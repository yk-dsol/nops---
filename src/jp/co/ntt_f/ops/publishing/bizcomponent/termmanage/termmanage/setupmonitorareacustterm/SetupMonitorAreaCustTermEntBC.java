package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.setupmonitorareacustterm;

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
// III-V1-5-1 修正行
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
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupmonitorareacustterm.SetupMonitorAreaCustTermBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 監視区域設定(お客様端末)登録処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2006/02/17 CWK2-0089 SI3 対応。<br>
 *            2017/06/27 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.6 $</p>
 * @author 木下 章子
 * @author 2006/2/17 瀧宮 善正 CWK2-0089 SI3 リソ－ス改善
 * @author 2017/06/27 田頭 翼 III-V1-5-1 変更
 */
public final class SetupMonitorAreaCustTermEntBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupMonitorAreaCustTermEntBC.java,v 1.6 2017/06/28 00:23:25 t.tagashira Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SETUP_MONITOR_AREA_CUST_TERM_ENT_BC";

    /**
     * プログラム名です。
     */
    private static final String PGNAME = "SetupMonitorAreaCustTermEntBC";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SetupMonitorAreaCustTermEntBC.class);

    /**
     * DBLINK 無を表す定数です。
     */
    private static final int DBLINK_OFF = 0;

    /**
     * DBLINK 有を表す定数です。
     */
    private static final int DBLINK_ON = 1;

    /**
     * エンティティ警報種別 を表す定数です。
     */
    private static final int ENTITY_SYUBETU_KEIHOU = 0;

    /**
     * エンティティ地気端子種別 を表す定数です。
     */
    private static final int ENTITY_SYUBETU_TIKITANSI = 1;

    /**
     * UPDATEカラムです。
     */
    private UpdateClause updClause = new UpdateClause();

    /**
     * ヒントカラムです。
     */
    private HintClause hintClause = new HintClause();

    /**
     * 条件カラムです。
     */
    private WhereClause where = new WhereClause();

    /**
     * セレクトカラムです。
     */
    private SelectClause selClause = new SelectClause();

    /**
     * INSERTカラムです。
     */
    private InsertClause insClause = new InsertClause();

    /**
     * ORDER BYカラムです。
     */
    private OrderByClause ordClause = new OrderByClause();

    /**
     * ヒント句 (SELECT) です。
     */
    private String hintCommentSelect = DBUtil.createSelHintComment(PGNAME);

    /**
     * ヒント句 (UPDATE) です。
     */
    private String hintCommentUpdate = DBUtil.createUpdHintComment(PGNAME);

    /**
     * ヒント句 (INSERT) です。
     */
    private String hintCommentInsert = DBUtil.createInsHintComment(PGNAME);

    /**
     * ヒント句 (DELETE) です。
     */
    private String hintCommentDelete = DBUtil.createDelHintComment(PGNAME);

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
    public SetupMonitorAreaCustTermEntBC(BusinessComponentContext context) {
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

        // コネクションの取得
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
        AbstractCsMessage req = (AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // 電文返信用BOの作成
        SetupMonitorAreaCustTermBO resMessage = (SetupMonitorAreaCustTermBO)req;

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + resMessage.toString());
        }

        if (req != null) {
            resMessage.setUserId(req.getPersonalUserId());
        }

        // III-V1-5-1 修正開始
        //DBリンク名称を取得
        //DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        //dbLinkNm = dscProxy.getEastAndWestDbLinkName();
        dbLinkNm = conn.getDbLinkName();
        // III-V1-5-1 修正終了

        if (resMessage.isTasSysFlg()) {
            //他社資産設定削除処理を行う
            deleteEntity1(resMessage, conn, "E_TAS_SIS");
            //他社資産エンジン設定解除 削除処理を行う
            deleteEntity1(resMessage, conn, "E_TAS_SISENG_KAI");
        }

        List entryInfo;
        List clientInfo;
        //変更FLGを初期化する
        boolean changeFlg = false;

        //お客様用監視設備資産管理会社
        entryInfo = selectCustmerEntity(resMessage, conn, "E_OK_KAN_SET_SISN");
        clientInfo = new ArrayList();
        for (int i = 0; i < resMessage.getEquipdetail().size(); i++) {
            SetupMonitorAreaCustTermBO bo = (SetupMonitorAreaCustTermBO)resMessage.getEquipdetail().get(i);
            clientInfo.add(Integer.toString(bo.getSisnkaiCd()));
        }

        changeFlg = differenceCheck(entryInfo, clientInfo);

        if (changeFlg) {
            if (MHH.isDebug()) {
                MHH.debug("端末管理を更新する(初期ロード区分):" + "お客様用監視設備資産管理会社変更ありの場合");
            }
            //端末管理を更新する(初期ロード区分)
            updateInitLoadFlg(conn, req.getPersonalUserId(), resMessage.getTermManageId(), resMessage);
        }

        //変更なしの場合
        if (!changeFlg) {
            //監視警報種別を取得
            entryInfo = selectMonitorEntity(resMessage, conn, "E_KANSI_KEIHOSBT", ENTITY_SYUBETU_KEIHOU);
            clientInfo = new ArrayList();
            for (int i = 0; i < resMessage.getKeihousbtDetail().size(); i++) {
                SetupMonitorAreaCustTermBO bo = (SetupMonitorAreaCustTermBO)resMessage.getKeihousbtDetail().get(i);
                clientInfo.add(Integer.toString(bo.getKeihousbtCd()));
            }
            if (MHH.isDebug()) {
                MHH.debug("監視警報種別：entryInfo：" + entryInfo + "clientInfo" + clientInfo);
            }
            changeFlg = differenceCheck(entryInfo, clientInfo);

            if (changeFlg) {
                if (MHH.isDebug()) {
                    MHH.debug("端末管理を更新する(初期ロード区分):" + "監視警報種別変更ありの場合");
                }
                //端末管理を更新する(初期ロード区分)
                updateInitLoadFlg(conn, req.getPersonalUserId(), resMessage.getTermManageId(), resMessage);
            }
        }

        //変更なしの場合
        if (!changeFlg) {
            //監視端子種別を取得
            entryInfo = selectMonitorEntity(resMessage, conn, "E_KANSI_TIKISBT", ENTITY_SYUBETU_TIKITANSI);
            clientInfo = new ArrayList();
            for (int i = 0; i < resMessage.getTikitaisisbtDetail().size(); i++) {
                SetupMonitorAreaCustTermBO bo = (SetupMonitorAreaCustTermBO)resMessage.getTikitaisisbtDetail().get(i);
                clientInfo.add(Integer.toString(bo.getKeihousbtCd()));
            }
            if (MHH.isDebug()) {
                MHH.debug("監視端子種別：entryInfo：" + entryInfo + "clientInfo" + clientInfo);
            }
            changeFlg = differenceCheck(entryInfo, clientInfo);

            if (changeFlg) {
                if (MHH.isDebug()) {
                    MHH.debug("端末管理を更新する(初期ロード区分):" + "監視端子種別変更ありの場合");
                }
                //端末管理を更新する(初期ロード区分)
                updateInitLoadFlg(conn, req.getPersonalUserId(), resMessage.getTermManageId(), resMessage);
            }
        }

        //お客様用監視区域設定を削除する
        deleteEntity1(resMessage, conn, "E_OK_KAN_AREA");
        //お客様用監視区域設定を登録する
        insertOkKanArea(resMessage, conn, req.getPersonalUserId(), "E_OK_KAN_AREA", DBLINK_OFF);

        //お客様用ビル資産会社を削除する
        deleteEntity1(resMessage, conn, "E_OK_BILL_SISN");
        //お客様用ビル資産会社を登録する
        insertOkBillSisn(resMessage, conn, req.getPersonalUserId(), "E_OK_BILL_SISN", DBLINK_OFF);

        //お客様用監視設備資産管理会社を削除する
        deleteEntity1(resMessage, conn, "E_OK_KAN_SET_SISN");
        //お客様用監視設備資産管理会社を登録する
        insertOkKanSetSisn(resMessage, conn, req.getPersonalUserId(), "E_OK_KAN_SET_SISN", DBLINK_OFF);

        //監視警報種別を削除する
        deleteEntity2(resMessage, conn, "E_KANSI_KEIHOSBT");
        //監視警報種別を登録する
        insertKansiKeihosbt(resMessage, conn, req.getPersonalUserId(), "E_KANSI_KEIHOSBT", DBLINK_OFF);

        //監視端子種別を削除する
        deleteEntity2(resMessage, conn, "E_KANSI_TIKISBT");
        //監視端子種別を登録する
        insertKansiTikisbt(resMessage, conn, req.getPersonalUserId(), "E_KANSI_TIKISBT", DBLINK_OFF);

        //自センタが通常運用中の場合、対向センタも更新
        if (!resMessage.isOperationFlg()) {
            dblinkFlg = new Boolean(true);
            //他社資産設定削除処理を行う
            deleteEntity1(resMessage, conn, "E_TAS_SIS@" + dbLinkNm);
            //他社資産エンジン設定解除 削除処理を行う
            deleteEntity1(resMessage, conn, "E_TAS_SISENG_KAI@" + dbLinkNm);

            //お客様用監視区域設定を削除する
            deleteEntity1(resMessage, conn, "E_OK_KAN_AREA@" + dbLinkNm);
            //お客様用監視区域設定を登録する
            insertOkKanArea(resMessage, conn, req.getPersonalUserId(), "E_OK_KAN_AREA@" + dbLinkNm, DBLINK_ON);

            //お客様用ビル資産会社を削除する
            deleteEntity1(resMessage, conn, "E_OK_BILL_SISN@" + dbLinkNm);
            //お客様用ビル資産会社を登録する
            insertOkBillSisn(resMessage, conn, req.getPersonalUserId(), "E_OK_BILL_SISN@" + dbLinkNm, DBLINK_ON);

            //お客様用監視設備資産管理会社を削除する
            deleteEntity1(resMessage, conn, "E_OK_KAN_SET_SISN@" + dbLinkNm);
            //お客様用監視設備資産管理会社を登録する
            insertOkKanSetSisn(resMessage, conn, req.getPersonalUserId(), "E_OK_KAN_SET_SISN@" + dbLinkNm, DBLINK_ON);

            //監視警報種別を削除する
            deleteEntity2(resMessage, conn, "E_KANSI_KEIHOSBT@" + dbLinkNm);
            //監視警報種別を登録する
            insertKansiKeihosbt(resMessage, conn, req.getPersonalUserId(), "E_KANSI_KEIHOSBT@" + dbLinkNm, DBLINK_ON);

            //監視端子種別を削除する
            deleteEntity2(resMessage, conn, "E_KANSI_TIKISBT@" + dbLinkNm);
            //監視端子種別を登録する
            insertKansiTikisbt(resMessage, conn, req.getPersonalUserId(), "E_KANSI_TIKISBT@" + dbLinkNm, DBLINK_ON);
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "応答電文" +  resMessage.toString());
        }

        //返信用電文のセット
        context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resMessage);
        context.put("IP_ADDRESS", selectIpAddress(conn, req.getPersonalUserId(), resMessage, "E_TERM"));
    }

    /**
     * <p>[概 要] 他社資産設定関連エンティティの削除を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo     ビジネスオブジェクト
     * @param conn   コネクション
     * @param entity エンティティ名
     * @throws BusinessComponentException SQLエラー
     */
    private void deleteEntity1(SetupMonitorAreaCustTermBO bo, DBConnection conn, String entity)
                throws BusinessComponentException {

        //他社資産設定削除処理を行う
        where.clear();
        hintClause.clear();
        hintClause.setComment(hintCommentDelete);
        where.stringColumn("A_TERM_ID").equal(bo.getTermManageId());

        try {
            //DELETE
            SimpleSQLExecuter.delete(conn, entity, where, hintClause);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] エンティティの削除を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 削除キーは端末管理ID, ユーザ区分CDです。</p>
     * @param bo     ビジネスオブジェクト
     * @param conn   コネクション
     * @param entity エンティティ名
     * @throws BusinessComponentException SQLエラー
     */
    private void deleteEntity2(SetupMonitorAreaCustTermBO bo, DBConnection conn, String entity)
                throws BusinessComponentException {

        //エンティティの削除を行う
        where.clear();
        hintClause.clear();
        hintClause.setComment(hintCommentDelete);
        where.stringColumn("A_TERM_ID").equal(bo.getTermManageId());
        where.intColumn("A_USERKBN_CD").equal(UserDivCdConstants.CUSTOMER_USER);

        try {
            //DELETE
            SimpleSQLExecuter.delete(conn, entity, where, hintClause);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] お客様関連エンティティの取得を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo     ビジネスオブジェクト
     * @param conn   コネクション
     * @param entity エンティティ名
     * @return 資産管理会社CDのリストコレクション
     * @throws BusinessComponentException SQLエラー
     */
    private List selectCustmerEntity(SetupMonitorAreaCustTermBO bo, DBConnection conn, String entity)
                throws BusinessComponentException {

        List entryInfo = new ArrayList();
        HashMap data = null;

        selClause.clear();
        where.clear();
        hintClause.clear();
        ordClause.clear();
        hintClause.setComment(hintCommentSelect);
        // 項目
        selClause.column("A_SISNKAI_CD");          //資産管理会社CD
        // 検索条件
        where.stringColumn("A_TERM_ID").equal(bo.getTermManageId());
        if (MHH.isDebug()) {
            MHH.debug("selectCustmerEntity start");
        }

        try {
            // 処理実行
            Iterator it
                = SimpleSQLExecuter.select(conn, entity, selClause, where, ordClause, hintClause).iterator();

            while (it.hasNext()) {
                data = (HashMap)it.next();
                entryInfo.add(data.get("A_SISNKAI_CD").toString());

                if (MHH.isDebug()) {
                    MHH.debug(entryInfo.toString());
                }
            }

            return entryInfo;
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 監視警報種別,監視端子種別エンティティの取得を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo     ビジネスオブジェクト
     * @param conn   コネクション
     * @param entity エンティティ名
     * @param sbt    エンティティ種別
     * @return 警報種別ＣＤ 又は 地気端子種別ＣＤ のリストコレクション
     * @throws BusinessComponentException SQLエラー
     */
    private List selectMonitorEntity(SetupMonitorAreaCustTermBO bo, DBConnection conn, String entity, int sbt)
                throws BusinessComponentException {

        List entryInfo = new ArrayList();
        HashMap data = null;

        selClause.clear();
        where.clear();
        hintClause.clear();
        ordClause.clear();
        hintClause.setComment(hintCommentSelect);
        // 項目
        if (sbt == ENTITY_SYUBETU_KEIHOU) {
            selClause.column("A_KEIHOUSBT_CD");          //警報種別ＣＤ
        } else if (sbt == ENTITY_SYUBETU_TIKITANSI) {
            selClause.column("A_TIKITANSISBT_CD");       //地気端子種別ＣＤ
        }
        // 検索条件
        where.stringColumn("A_TERM_ID").equal(bo.getTermManageId());
        where.intColumn("A_USERKBN_CD").equal(UserDivCdConstants.CUSTOMER_USER);

        try {
            // 処理実行
            Iterator it
               = SimpleSQLExecuter.select(conn, entity, selClause, where, ordClause, hintClause).iterator();
            while (it.hasNext()) {
                data = (HashMap)it.next();
                if (sbt == ENTITY_SYUBETU_KEIHOU) {
                    entryInfo.add(data.get("A_KEIHOUSBT_CD").toString());
                } else if (sbt == ENTITY_SYUBETU_TIKITANSI) {
                    entryInfo.add(data.get("A_TIKITANSISBT_CD").toString());
                }
            }

            return entryInfo;
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 端末管理Enの、初期ロードフラグを更新する処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn   コネクション
     * @param userId ユーザーID
     * @param termId 端末管理ID
     * @param bo     ビジネスオブジェクト
     * @throws BusinessComponentException SQLエラー
     */
    private void updateInitLoadFlg(DBConnection conn, String userId, String termId, SetupMonitorAreaCustTermBO bo)
                                                  throws BusinessComponentException {
        where.clear();
        updClause.clear();
        hintClause.clear();

        hintClause.setComment(hintCommentUpdate);
        updClause.intColumn("A_INIT_LOAD_KBN_CD").setValue(InitLoadKbnCdConstants.ALL);     //初期ロード区分CD(2:全初期ロード)
        updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        updClause.stringColumn("A_REC_UPDATE_ID").setValue(userId);
        where.stringColumn("A_TERM_ID").equal(termId);                             //端末管理ID
        where.intColumn("A_USERKBN_CD").equal(UserDivCdConstants.CUSTOMER_USER);   //ユーザ区分ＣＤ

        try {
            //UPDATE(端末管理)
            SimpleSQLExecuter.update(conn, "E_TERM", updClause, where, hintClause, true);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        //自センタが通常運用中の場合、対向センタも更新
        if (!bo.isOperationFlg()) {
            where.clear();
            updClause.clear();
            hintClause.clear();

            hintClause.setComment(hintCommentUpdate);
            updClause.intColumn("A_INIT_LOAD_KBN_CD").setValue(InitLoadKbnCdConstants.ALL); //初期ロード区分CD(2:全初期ロード)
            updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
            updClause.stringColumn("A_REC_UPDATE_ID").setValue(userId);
            where.stringColumn("A_TERM_ID").equal(termId);   //端末管理ID
            where.intColumn("A_USERKBN_CD").equal(UserDivCdConstants.CUSTOMER_USER);   //ユーザ区分ＣＤ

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
     * <p>[概 要] 端末管理EnのIPアドレス取得処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn   コネクション
     * @param userId ユーザーID
     * @param bo     ビジネスオブジェクト
     * @param entity    エンティティ
     * @return IPアドレス
     * @throws BusinessComponentException SQLエラー
     */
    private String selectIpAddress(DBConnection conn
                                , String userId
                                , SetupMonitorAreaCustTermBO bo
                                , String entity)
                                                  throws BusinessComponentException {
        String ipAddress = null;
        where.clear();
        selClause.clear();
        hintClause.clear();

        hintClause.setComment(hintCommentSelect);
        selClause.column("A_IP_ADDRESS");
        where.stringColumn("A_TERM_ID").equal(bo.getTermManageId());               //端末管理ID
        where.intColumn("A_USERKBN_CD").equal(UserDivCdConstants.CUSTOMER_USER);   //ユーザ区分ＣＤ

        try { // 処理実行
            Iterator it
            = SimpleSQLExecuter.select(conn, entity, selClause, where, hintClause).iterator();

            while (it.hasNext()) {
                ipAddress = ((HashMap)it.next()).get("A_IP_ADDRESS").toString();
            }

            return ipAddress;
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] お客様用監視区域設定を登録する処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo     ビジネスオブジェクト
     * @param conn   コネクション
     * @param userId ユーザーID
     * @param entity エンティティ名
     * @param dbLinkFlg DBリンクフラグ
     * @throws BusinessComponentException SQLエラー
     */
    private void insertOkKanArea(SetupMonitorAreaCustTermBO bo,
                                   DBConnection conn,
                                   String userId,
                                   String entity,
                                   int dbLinkFlg)
                                   throws BusinessComponentException {

        SetupMonitorAreaCustTermBO row = null;

        //CWK2-0089 SI3 修正開始
//        for (int i = 0; i < bo.getDetail().size(); i++) {

//            //登録する行を１件取得
//           row = (SetupMonitorAreaCustTermBO)bo.getDetail().get(i);
//            insClause.clear();
//            hintClause.clear();
//            hintClause.setComment(hintCommentInsert);
//            try {

//                //シーケンスを取得
//                SetupMonitorAreaCustTermBO seqBo = new SetupMonitorAreaCustTermBO();
//                seqBo.setSeq("A_OK_KAN_AREA_ID_SEQ");
//                if (dbLinkFlg == DBLINK_ON) {
//                    dblinkFlg = new Boolean(true);
//                    seqBo.setDbLinkNm("@" + dbLinkNm);
//                }
//                SelectSetupMonitorAreaCustTermSeqDAO bilDao
//                    = new SelectSetupMonitorAreaCustTermSeqDAO(userId);
//                List seqList = (List)bilDao.select(conn, seqBo);
//                insClause.longColumn("A_OK_KAN_AREA_ID").setValue(Long.parseLong(seqList.get(0).toString()));
//                //登録するカラムをセット
//                insClause.stringColumn("A_TERM_ID").setValue(bo.getTermManageId());
//                insClause.intColumn("A_SITEN_CD").setValue(row.getSitenCd());
//                insClause.intColumn("A_EIGYO_CD").setValue(row.getEigyoCd());
//                insClause.intColumn("A_SC_CD").setValue(row.getScCd());
//                insClause.stringColumn("A_BILL_ID").setValue(row.getBillId());
//                insClause.intColumn("A_SETTEI_CD").setValue(row.getSetteiCd());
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
                row = (SetupMonitorAreaCustTermBO)bo.getDetail().get(i);
                insClause.clear();
                hintClause.clear();
                hintClause.setComment(hintCommentInsert);

                //シーケンスを取得
                SetupMonitorAreaCustTermBO seqBo = new SetupMonitorAreaCustTermBO();
                seqBo.setSeq("A_OK_KAN_AREA_ID_SEQ");
                if (dbLinkFlg == DBLINK_ON) {
                    dblinkFlg = new Boolean(true);
                    seqBo.setDbLinkNm("@" + dbLinkNm);
                }
                SelectSetupMonitorAreaCustTermSeqDAO bilDao
                    = new SelectSetupMonitorAreaCustTermSeqDAO(userId);
                List seqList = (List)bilDao.select(conn, seqBo);
                insClause.longColumn("A_OK_KAN_AREA_ID").setValue(Long.parseLong(seqList.get(0).toString()));
                //登録するカラムをセット
                insClause.stringColumn("A_TERM_ID").setValue(bo.getTermManageId());
                insClause.intColumn("A_SITEN_CD").setValue(row.getSitenCd());
                insClause.intColumn("A_EIGYO_CD").setValue(row.getEigyoCd());
                insClause.intColumn("A_SC_CD").setValue(row.getScCd());
                insClause.stringColumn("A_BILL_ID").setValue(row.getBillId());
                insClause.intColumn("A_SETTEI_CD").setValue(row.getSetteiCd());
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
     * <p>[概 要] お客様用ビル資産会社を登録する処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo     ビジネスオブジェクト
     * @param conn   コネクション
     * @param userId ユーザーID
     * @param entity エンティティ名
     * @param dbLinkFlg dbリンクフラグ
     * @throws BusinessComponentException SQLエラー
     */
    private void insertOkBillSisn(SetupMonitorAreaCustTermBO bo,
                                    DBConnection conn, String userId,
                                    String entity,
                                    int dbLinkFlg)
                     throws BusinessComponentException {

        SetupMonitorAreaCustTermBO row = null;
        //CWK2-0089 SI3 修正開始
//        for (int i = 0; i < bo.getBildetail().size(); i++) {

//            //登録する行を１件取得
//            row = (SetupMonitorAreaCustTermBO)bo.getBildetail().get(i);
//            insClause.clear();
//            hintClause.clear();
//            hintClause.setComment(hintCommentInsert);

//            try {
//                //シーケンスを取得
//                SetupMonitorAreaCustTermBO seqBo = new SetupMonitorAreaCustTermBO();
//                seqBo.setSeq("A_OK_BILL_SISN_ID_SEQ");
//                if (dbLinkFlg == DBLINK_ON) {
//                    dblinkFlg = new Boolean(true);
//                    seqBo.setDbLinkNm("@" + dbLinkNm);
//                }
//                SelectSetupMonitorAreaCustTermSeqDAO bilDao
//                    = new SelectSetupMonitorAreaCustTermSeqDAO(userId);
//                List seqList = (List)bilDao.select(conn, seqBo);
//                insClause.longColumn("A_OK_BILL_SISN_ID").setValue(Long.parseLong(seqList.get(0).toString()));
//                //登録するカラムをセット
//                insClause.stringColumn("A_TERM_ID").setValue(bo.getTermManageId());
//                insClause.intColumn("A_SISNKAI_CD").setValue(row.getSisnkaiCd());
//                insClause.intColumn("A_SETTEI_CD").setValue(row.getSetteiCd());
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
                row = (SetupMonitorAreaCustTermBO)bo.getBildetail().get(i);
                insClause.clear();
                hintClause.clear();
                hintClause.setComment(hintCommentInsert);

                //シーケンスを取得
                SetupMonitorAreaCustTermBO seqBo = new SetupMonitorAreaCustTermBO();
                seqBo.setSeq("A_OK_BILL_SISN_ID_SEQ");
                if (dbLinkFlg == DBLINK_ON) {
                    dblinkFlg = new Boolean(true);
                    seqBo.setDbLinkNm("@" + dbLinkNm);
                }
                SelectSetupMonitorAreaCustTermSeqDAO bilDao
                    = new SelectSetupMonitorAreaCustTermSeqDAO(userId);
                List seqList = (List)bilDao.select(conn, seqBo);
                insClause.longColumn("A_OK_BILL_SISN_ID").setValue(Long.parseLong(seqList.get(0).toString()));
                //登録するカラムをセット
                insClause.stringColumn("A_TERM_ID").setValue(bo.getTermManageId());
                insClause.intColumn("A_SISNKAI_CD").setValue(row.getSisnkaiCd());
                insClause.intColumn("A_SETTEI_CD").setValue(row.getSetteiCd());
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
     * <p>[概 要] お客様用監視設備資産管理会社を登録する処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo     ビジネスオブジェクト
     * @param conn   コネクション
     * @param userId ユーザーID
     * @param entity エンティティ名
     * @param dbLinkFlg dbリンクフラグ
     * @throws BusinessComponentException SQLエラー
     */
    private void insertOkKanSetSisn(SetupMonitorAreaCustTermBO bo,
                                     DBConnection conn,
                                     String userId,
                                     String entity,
                                     int dbLinkFlg)
                                     throws BusinessComponentException {

        SetupMonitorAreaCustTermBO row = null;

        //CWK2-0089 SI3 修正開始
//        for (int i = 0; i < bo.getEquipdetail().size(); i++) {

//            //登録する行を１件取得
//            row = (SetupMonitorAreaCustTermBO)bo.getEquipdetail().get(i);
//            insClause.clear();
//            hintClause.clear();
//            hintClause.setComment(hintCommentInsert);

//            try {
//                //シーケンスを取得
//                SetupMonitorAreaCustTermBO seqBo = new SetupMonitorAreaCustTermBO();
//                seqBo.setSeq("A_OK_KAN_SET_SISN_ID_SEQ");
//                if (dbLinkFlg == DBLINK_ON) {
//                    dblinkFlg = new Boolean(true);
//                    seqBo.setDbLinkNm("@" + dbLinkNm);
//                }
//                    SelectSetupMonitorAreaCustTermSeqDAO bilDao
//                    = new SelectSetupMonitorAreaCustTermSeqDAO(userId);
//                List seqList = (List)bilDao.select(conn, seqBo);
//                insClause.longColumn("A_OK_KAN_SET_SISN_ID").setValue(Long.parseLong(seqList.get(0).toString()));
//                //登録するカラムをセット
//                insClause.stringColumn("A_TERM_ID").setValue(bo.getTermManageId());
//                insClause.intColumn("A_SISNKAI_CD").setValue(row.getSisnkaiCd());
//                insClause.intColumn("A_SETTEI_CD").setValue(row.getSetteiCd());
//                insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
//                insClause.stringColumn("A_REC_UPDATE_ID").setValue(userId);

//                //INSERT
//                SimpleSQLExecuter.insert(conn, entity, insClause, hintClause);
//            } catch (SQLException e) {
//                throw new BusinessComponentException(e.getMessage(), e);
//            }
//        }

        try {

            for (int i = 0; i < bo.getEquipdetail().size(); i++) {

                //登録する行を１件取得
                row = (SetupMonitorAreaCustTermBO)bo.getEquipdetail().get(i);
                insClause.clear();
                hintClause.clear();
                hintClause.setComment(hintCommentInsert);

                //シーケンスを取得
                SetupMonitorAreaCustTermBO seqBo = new SetupMonitorAreaCustTermBO();
                seqBo.setSeq("A_OK_KAN_SET_SISN_ID_SEQ");
                if (dbLinkFlg == DBLINK_ON) {
                    dblinkFlg = new Boolean(true);
                    seqBo.setDbLinkNm("@" + dbLinkNm);
                }
                    SelectSetupMonitorAreaCustTermSeqDAO bilDao
                    = new SelectSetupMonitorAreaCustTermSeqDAO(userId);
                List seqList = (List)bilDao.select(conn, seqBo);
                insClause.longColumn("A_OK_KAN_SET_SISN_ID").setValue(Long.parseLong(seqList.get(0).toString()));
                //登録するカラムをセット
                insClause.stringColumn("A_TERM_ID").setValue(bo.getTermManageId());
                insClause.intColumn("A_SISNKAI_CD").setValue(row.getSisnkaiCd());
                insClause.intColumn("A_SETTEI_CD").setValue(row.getSetteiCd());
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
     * <p>[概 要] 監視警報種別を登録する処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo        ビジネスオブジェクト
     * @param conn      コネクション
     * @param userId    ユーザーID
     * @param entity    エンティティ名
     * @param dbLinkFlg dbリンクフラグ
     * @throws BusinessComponentException SQLエラー
     */
    private void insertKansiKeihosbt(SetupMonitorAreaCustTermBO bo,
                                      DBConnection conn,
                                      String userId,
                                      String entity,
                                      int dbLinkFlg)
                                      throws BusinessComponentException {

        SetupMonitorAreaCustTermBO row = null;

        //CWK2-0089 SI3 修正開始
//        for (int i = 0; i < bo.getKeihousbtDetail().size(); i++) {

//            //登録する行を１件取得
//            row = (SetupMonitorAreaCustTermBO)bo.getKeihousbtDetail().get(i);
//            insClause.clear();
//            hintClause.clear();
//            hintClause.setComment(hintCommentInsert);

//            try {
//                //シーケンスを取得
//                SetupMonitorAreaCustTermBO seqBo = new SetupMonitorAreaCustTermBO();
//                seqBo.setSeq("A_KANSI_KEIHOSBT_ID_SEQ");
//                if (dbLinkFlg == DBLINK_ON) {
//                    dblinkFlg = new Boolean(true);
//                    seqBo.setDbLinkNm("@" + dbLinkNm);
//                }
//                SelectSetupMonitorAreaCustTermSeqDAO bilDao
//                    = new SelectSetupMonitorAreaCustTermSeqDAO(userId);
//                List seqList = (List)bilDao.select(conn, seqBo);
//                insClause.longColumn("A_KANSI_KEIHOSBT_ID").setValue(Long.parseLong(seqList.get(0).toString()));
//                //登録するカラムをセット
//                insClause.stringColumn("A_TERM_ID").setValue(bo.getTermManageId());
//                insClause.intColumn("A_USERKBN_CD").setValue(UserDivCdConstants.CUSTOMER_USER);
//                insClause.intColumn("A_KEIHOUSBT_CD").setValue(row.getKeihousbtCd());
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
                row = (SetupMonitorAreaCustTermBO)bo.getKeihousbtDetail().get(i);
                insClause.clear();
                hintClause.clear();
                hintClause.setComment(hintCommentInsert);

                //シーケンスを取得
                SetupMonitorAreaCustTermBO seqBo = new SetupMonitorAreaCustTermBO();
                seqBo.setSeq("A_KANSI_KEIHOSBT_ID_SEQ");
                if (dbLinkFlg == DBLINK_ON) {
                    dblinkFlg = new Boolean(true);
                    seqBo.setDbLinkNm("@" + dbLinkNm);
                }
                SelectSetupMonitorAreaCustTermSeqDAO bilDao
                    = new SelectSetupMonitorAreaCustTermSeqDAO(userId);
                List seqList = (List)bilDao.select(conn, seqBo);
                insClause.longColumn("A_KANSI_KEIHOSBT_ID").setValue(Long.parseLong(seqList.get(0).toString()));
                //登録するカラムをセット
                insClause.stringColumn("A_TERM_ID").setValue(bo.getTermManageId());
                insClause.intColumn("A_USERKBN_CD").setValue(UserDivCdConstants.CUSTOMER_USER);
                insClause.intColumn("A_KEIHOUSBT_CD").setValue(row.getKeihousbtCd());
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
     * <p>[概 要] 監視端子種別を登録する処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo        ビジネスオブジェクト
     * @param conn      コネクション
     * @param userId    ユーザーID
     * @param entity    エンティティ名
     * @param dbLinkFlg dbリンクフラグ
     * @throws BusinessComponentException SQLエラー
     */
    private void insertKansiTikisbt(SetupMonitorAreaCustTermBO bo,
                                      DBConnection conn,
                                      String userId,
                                      String entity,
                                      int dbLinkFlg)
                                                  throws BusinessComponentException {

        SetupMonitorAreaCustTermBO row = null;

        //CWK2-0089 SI3 修正開始
//        for (int i = 0; i < bo.getTikitaisisbtDetail().size(); i++) {

//            //登録する行を１件取得
//            row = (SetupMonitorAreaCustTermBO)bo.getTikitaisisbtDetail().get(i);
//            insClause.clear();
//            hintClause.clear();
//            hintClause.setComment(hintCommentInsert);

//            try {
//                //シーケンスを取得
//                SetupMonitorAreaCustTermBO seqBo = new SetupMonitorAreaCustTermBO();
//                seqBo.setSeq("A_KANSI_TIKISBT_ID_SEQ");
//                if (dbLinkFlg == DBLINK_ON) {
//                    dblinkFlg = new Boolean(true);
//                    seqBo.setDbLinkNm("@" + dbLinkNm);
//                }
//                SelectSetupMonitorAreaCustTermSeqDAO bilDao
//                    = new SelectSetupMonitorAreaCustTermSeqDAO(userId);
//                List seqList = (List)bilDao.select(conn, seqBo);
//                insClause.longColumn("A_KANSI_TIKISBT_ID").setValue(Long.parseLong(seqList.get(0).toString()));
//                //登録するカラムをセット
//                insClause.stringColumn("A_TERM_ID").setValue(bo.getTermManageId());
//                insClause.intColumn("A_USERKBN_CD").setValue(UserDivCdConstants.CUSTOMER_USER);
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

            for (int i = 0; i < bo.getTikitaisisbtDetail().size(); i++) {

                //登録する行を１件取得
                row = (SetupMonitorAreaCustTermBO)bo.getTikitaisisbtDetail().get(i);
                insClause.clear();
                hintClause.clear();
                hintClause.setComment(hintCommentInsert);

                //シーケンスを取得
                SetupMonitorAreaCustTermBO seqBo = new SetupMonitorAreaCustTermBO();
                seqBo.setSeq("A_KANSI_TIKISBT_ID_SEQ");
                if (dbLinkFlg == DBLINK_ON) {
                    dblinkFlg = new Boolean(true);
                    seqBo.setDbLinkNm("@" + dbLinkNm);
                }
                SelectSetupMonitorAreaCustTermSeqDAO bilDao
                    = new SelectSetupMonitorAreaCustTermSeqDAO(userId);
                List seqList = (List)bilDao.select(conn, seqBo);
                insClause.longColumn("A_KANSI_TIKISBT_ID").setValue(Long.parseLong(seqList.get(0).toString()));
                //登録するカラムをセット
                insClause.stringColumn("A_TERM_ID").setValue(bo.getTermManageId());
                insClause.intColumn("A_USERKBN_CD").setValue(UserDivCdConstants.CUSTOMER_USER);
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
     * <p>[概 要] 差分チェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param  entryInfo   登録情報
     * @param  clientInfo  画面情報
     * @return 差分チェックのフラグ
     */
    private boolean differenceCheck(List entryInfo, List clientInfo) {
        //フラグを初期化
        boolean changeFlg = false;
        boolean equalFlg  = false;  //同一のものがあるかどうか確認するフラグ（あればtrue）
        for (int i = 0; i < entryInfo.size(); i++) {
            equalFlg  = false;  //フラグ初期化
            for (int j = 0; j < clientInfo.size(); j++) {
                //同一のものがあればフラグを立てる
                if (entryInfo.get(i).toString().equals(clientInfo.get(j).toString())) {
                    equalFlg = true;
                    break;
                }
            }
            if (!equalFlg) {
                //同一のものがある場合
                changeFlg =  true;
            }
        }

        equalFlg  = false;  //同一のものがあるかどうか確認するフラグ（あればtrue）
        for (int i = 0; i < clientInfo.size(); i++) {
            equalFlg  = false;  //フラグ初期化
            for (int j = 0; j < entryInfo.size(); j++) {
                //同一のものがあればフラグを立てる
                if (clientInfo.get(i).toString().equals(entryInfo.get(j).toString())) {
                    equalFlg = true;
                    break;
                }
            }
            if (!equalFlg) {
                //同一のものがある場合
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
 * $Log: SetupMonitorAreaCustTermEntBC.java,v $
 * Revision 1.6  2017/06/28 00:23:25  t.tagashira
 * 製造レビュー＿コメント票（様式）V4 - DBLinkを2つにする対応.xls No9の対応
 *
 */

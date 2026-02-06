package jp.co.ntt_f.ops.common.bizcomponent.eventhistory;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
// CWK2-0092FC2 削除行
//import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
// CWK2-0092FC2 削除行
//import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// CWK2-0251PT2 削除行
//import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 操作履歴に登録する各履歴ID取得処理のコンポーネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/06/06 CWK2-0110PT2 対応。
 *            2006/07/21 CWK2-0251PT2 対応。
 *            2006/09/11 CWK2-0092FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.5 $</p>
 * @author 田尻 秀信 初版
 * @author 2006/06/06 山口 優 CWK2-0110PT2 有効終了日時対応
 * @author 2006/07/21 山口 優 CWK2-0251PT2 項目自動設定対応
 * @author 2006/09/11 山口 優 CWK2-0092FC2 ログ出力対応
 */
public final class EventHistoryRIdGetBC extends AbstractBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EventHistoryRIdGetBC.java,v 1.5 2017/06/26 09:36:03 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "操作履歴登録用履歴ID取得";

    // CWK2-0092FC2 削除開始
//    /**
//     * 各処理の開始時に出力するログのメッセージIDです。
//     */
//    private static final String INFO_START = "LZ00106";
//
//    /**
//     * 各処理の終了時に出力するログのメッセージIDです。
//     */
//    private static final String INFO_END = "LZ00107";
    // CWK2-0092FC2 削除終了

    /**
     * DBLINKフラグのキーです。
     */
    public static final String DBLINK_FLG = "DBLINK_FLG";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(EventHistoryRIdGetBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public EventHistoryRIdGetBC(BusinessComponentContext componentContext) {
        super(componentContext);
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

    // CWK2-0092FC2 削除開始
//    /**
//     * <p>[概 要] 初期処理を行います。</p>
//     * <p>[詳 細] 開始ログを出力します。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param context 共有オブジェクト格納オブジェクト
//     * @throws BusinessComponentException 初期処理実行に失敗した場合
//     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
//     */
//    protected void init(BusinessComponentContext context)
//    throws BusinessComponentException, EscapeBusinessComponentException {
//
//        AbstractCsMessage req = (AbstractCsMessage) context
//            .get(EventHistoryManageBO.EVENT_HISTORY_MANAGE_KEY);
//
//        // 開始ログ
//        InformationLogHelper infoLogHelper = new InformationLogHelper();
//        infoLogHelper.setExecutorName(FUNCTION_NAME);
//        infoLogHelper.setUserId(req.getUserId());
//        infoLogHelper.setMessageId(INFO_START);
//        infoLogHelper.setMessageValues(new Object[]{FUNCTION_NAME});
//        infoLogHelper.writeLog();
//
//    }
    // CWK2-0092FC2 削除終了

    /**
     * <p>[概 要] イベント履歴管理機能を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
    throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("Start " + this.getClass().getName());
        }

        // 操作履歴登録パラメータ取得
        EventHistoryManageBO req =
            (EventHistoryManageBO) context.get(EventHistoryManageBO.EVENT_HISTORY_MANAGE_KEY);

        // 返却用操作履歴登録パラメータ
        EventHistoryManageBO manageBO = req;

        // DBLink名称取得
        String dbLink = req.getDblinkNm();
        if (MHH.isDebug()) {
            // CWK2-0251PT2 追加行
            MHH.debug("操作履歴登録パラメータ設定前：" + req.toString());
            MHH.debug("DBLink名称 = " + dbLink);
        }

        try {

            // ＤＢコネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // ＤＢリンク設定がある場合、DBLINK_FLGを設定する
            if (dbLink != null) {
                // DBLinkフラグ
                context.put(DBLINK_FLG, Boolean.valueOf(true));
            }
            if (MHH.isDebug()) {
                MHH.debug("DBLinkフラグ =" + context.get(DBLINK_FLG));
            }

            // CWK2-0251PT2 修正開始
//            // ブロック支店、県域、サービスセンタ、ビルの履歴ＩＤ、資産管理会社ＣＤ（ビル）の取得処理。
//            selectRidGetSiten(conn, manageBO);
//            // 資産管理会社履歴ＩＤ（ビル）の取得処理。
//            selectRidGetSisnkaiBill(conn, manageBO);
//            // 資産管理会社履歴ＩＤ（装置）の取得処理。
//            selectRidGetSisnkaiSoti(conn, manageBO);
//            // 監視装置履歴ＩＤの取得処理。
//            selectRidGetSoti(conn, manageBO);
            // 監視装置情報の取得処理。
            selectRidGetSoti(conn, manageBO);
            // ブロック支店、県域、サービスセンタ、ビルの、資産管理会社（ビル）情報の取得処理。
            selectRidGetSiten(conn, manageBO);
            // 資産管理会社（ビル）情報の取得処理。
            selectRidGetSisnkaiBill(conn, manageBO);
            // 資産管理会社（設備）情報の取得処理。
            selectRidGetSisnkaiSoti(conn, manageBO);
            // CWK2-0251PT2 修正終了

        } catch (SQLException e) {
            // データベース異常
            // ※ログは基盤で出力
            throw new BusinessComponentException(e.getMessage(), e);
        }

        // コンテキストに登録します。
        context.put(EventHistoryManageBO.EVENT_HISTORY_MANAGE_KEY, manageBO);

        if (MHH.isDebug()) {
            // CWK2-0251PT2 追加行
            MHH.debug("操作履歴登録パラメータ設定後：" + req.toString());
            MHH.debug("End " + this.getClass().getName());
        }
    }

    /**
     * <p>[概 要] ブロック支店、県域、サービスセンタ、ビル、資産管理会社（ビル）情報取得処理。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param manageBO 操作履歴登録パラメータ
     * @throws SQLException データベースアクセスエラーの場合
     */
    private void selectRidGetSiten(
            DBConnection conn, EventHistoryManageBO manageBO) throws SQLException {

        // CWK2-0251PT2 修正開始
//        // ブロック支店CDが設定、ブロック支店履歴IDが未設定の場合に処理実行します。
//        if (manageBO.getSitenCd() != NullValueConstants.INT_NULL
//                && manageBO.getSitenRid() == NullValueConstants.LONG_NULL) {
//            // 検索
//            ISelectDataAccessObject dao = new EventHistoryRidGetSitenDAO();
//            List list = (List)dao.select(conn, manageBO);
//
//            if (list != null && !list.isEmpty()) {
//                // 1件目のみ取得します。
//                Map row = (Map)list.get(0);
//
//                if (row.get(EventHistoryManageBO.SITEN_RID_KEY) != null) {
//                    // 返却結果がNULLで無い場合、ブロック支店履歴ＩＤを設定します。
//                    manageBO.setSitenRid(((Long)row.get(EventHistoryManageBO.SITEN_RID_KEY)).longValue());
//                }
//                if (row.get(EventHistoryManageBO.EIGYO_RID_KEY) != null) {
//                    // 返却結果がNULLで無い場合、県域支店履歴ＩＤを設定します。
//                    manageBO.setEigyoRid(((Long)row.get(EventHistoryManageBO.EIGYO_RID_KEY)).longValue());
//                }
//                if (row.get(EventHistoryManageBO.SC_RID_KEY) != null) {
//                    // 返却結果がNULLで無い場合、サービスセンタ履歴ＩＤを設定します。
//                    manageBO.setScRid(((Long)row.get(EventHistoryManageBO.SC_RID_KEY)).longValue());
//                }
//                if (row.get(EventHistoryManageBO.BILL_RID_KEY) != null) {
//                    // 返却結果がNULLで無い場合、ビル履歴ＩＤを設定します。
//                    manageBO.setBillRid(((Long)row.get(EventHistoryManageBO.BILL_RID_KEY)).longValue());
//                }
//                // CWK2-0110PT2 追加開始
//                if (row.get(EventHistoryManageBO.SISNKAI_CD_KEY) != null) {
//                    // 返却結果がNULLで無い場合、資産管理会社ＣＤ（ビル）を設定します。
//                    manageBO.setSisnkaiBiCd(((Integer)row.get(EventHistoryManageBO.SISNKAI_CD_KEY)).intValue());
//                }
//                // CWK2-0110PT2 追加終了
//            }
//        }
        // 検索
        ISelectDataAccessObject dao = new EventHistoryRidGetSitenDAO();
        List list = (List)dao.select(conn, manageBO);

        if (list != null && !list.isEmpty()) {
            // 1件目のみ取得します。
            Map row = (Map)list.get(0);

            // ブロック支店
            if (row.get(EventHistoryManageBO.SITEN_CD_KEY) != null) {
                // ブロック支店ＣＤを設定します。
                manageBO.setSitenCd(((Integer)row.get(EventHistoryManageBO.SITEN_CD_KEY)).intValue());
            }
            if (row.get(EventHistoryManageBO.SITEN_RID_KEY) != null) {
                // ブロック支店履歴ＩＤを設定します。
                manageBO.setSitenRid(((Long)row.get(EventHistoryManageBO.SITEN_RID_KEY)).longValue());
            }
            // 県域支店
            if (row.get(EventHistoryManageBO.EIGYO_CD_KEY) != null) {
                // 県域支店ＣＤを設定します。
                manageBO.setEigyoCd(((Integer)row.get(EventHistoryManageBO.EIGYO_CD_KEY)).intValue());
            }
            if (row.get(EventHistoryManageBO.EIGYO_RID_KEY) != null) {
                // 県域支店履歴ＩＤを設定します。
                manageBO.setEigyoRid(((Long)row.get(EventHistoryManageBO.EIGYO_RID_KEY)).longValue());
            }
            // サービスセンタ
            if (row.get(EventHistoryManageBO.SC_CD_KEY) != null) {
                // サービスセンタＣＤを設定します。
                manageBO.setScCd(((Integer)row.get(EventHistoryManageBO.SC_CD_KEY)).intValue());
            }
            if (row.get(EventHistoryManageBO.SC_RID_KEY) != null) {
                // サービスセンタ履歴ＩＤを設定します。
                manageBO.setScRid(((Long)row.get(EventHistoryManageBO.SC_RID_KEY)).longValue());
            }
            // ビル
            if (row.get(EventHistoryManageBO.BILL_ID_KEY) != null) {
                // ビルＩＤを設定します。
                manageBO.setBillId((String)row.get(EventHistoryManageBO.BILL_ID_KEY));
            }
            if (row.get(EventHistoryManageBO.BILL_RID_KEY) != null) {
                // ビル履歴ＩＤを設定します。
                manageBO.setBillRid(((Long)row.get(EventHistoryManageBO.BILL_RID_KEY)).longValue());
            }
            if (row.get(EventHistoryManageBO.SISNKAI_CD_KEY) != null) {
                // 資産管理会社ＣＤ（ビル）を設定します。
                manageBO.setSisnkaiBiCd(((Integer)row.get(EventHistoryManageBO.SISNKAI_CD_KEY)).intValue());
            }
        }
        // CWK2-0251PT2 修正終了
    }

    /**
     * <p>[概 要] 資産管理会社（ビル）情報取得処理。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param manageBO 操作履歴登録パラメータ
     * @throws SQLException データベースアクセスエラーの場合
     */
    private void selectRidGetSisnkaiBill(
            DBConnection conn, EventHistoryManageBO manageBO) throws SQLException {

        // CWK2-0251PT2 修正開始
//        // 資産管理会社ＣＤ（ビル）が設定、資産管理会社履歴ID（ビル）が未設定の場合に処理実行します。
//        if (manageBO.getSisnkaiBiCd() != NullValueConstants.INT_NULL
//                && manageBO.getSisnkaiBkRid() == NullValueConstants.LONG_NULL) {
//            // DAO引数用BOです。
//            EventHistoryManageBO reqDao = new EventHistoryManageBO(manageBO);
//            // 資産管理会社ＣＤ（ビル）を設定します。
//            reqDao.setSisnkaiCd(manageBO.getSisnkaiBiCd());
//            // DBリンク名を設定します。
//            reqDao.setDblinkNm(manageBO.getDblinkNm());
//
//            // 検索
//            ISelectDataAccessObject dao = new EventHistoryRidGetSisnkaiDAO();
//            List list = (List)dao.select(conn, reqDao);
//
//            if (list != null && !list.isEmpty()) {
//                // 1件目のみ取得します。
//                Map row = (Map)list.get(0);
//                // 返却結果がNULLで無い場合、資産管理会社履歴ＩＤ（ビル）を設定します。
//                if (row.get(EventHistoryManageBO.SISNKAI_RID_KEY) != null) {
//                    manageBO.setSisnkaiBkRid(((Long)row.get(EventHistoryManageBO.SISNKAI_RID_KEY)).longValue());
//                }
//            }
//        }
        // DAO引数用BOです。
        EventHistoryManageBO reqDao = new EventHistoryManageBO(manageBO);
        // 資産管理会社ＣＤ（ビル）を設定します。
        reqDao.setSisnkaiCd(manageBO.getSisnkaiBiCd());
        // 資産管理会社履歴ＩＤ（ビル）を設定します。
        reqDao.setSisnkaiRid(manageBO.getSisnkaiBkRid());
        // DBリンク名を設定します。
        reqDao.setDblinkNm(manageBO.getDblinkNm());

        // 検索
        ISelectDataAccessObject dao = new EventHistoryRidGetSisnkaiDAO();
        List list = (List)dao.select(conn, reqDao);

        if (list != null && !list.isEmpty()) {
            // 1件目のみ取得します。
            Map row = (Map)list.get(0);
            // 資産管理会社ＣＤ（ビル）を設定します。
            if (row.get(EventHistoryManageBO.SISNKAI_CD_KEY) != null) {
                manageBO.setSisnkaiBiCd(((Integer)row.get(EventHistoryManageBO.SISNKAI_CD_KEY)).intValue());
            }
            // 資産管理会社履歴ＩＤ（ビル）を設定します。
            if (row.get(EventHistoryManageBO.SISNKAI_RID_KEY) != null) {
                manageBO.setSisnkaiBkRid(((Long)row.get(EventHistoryManageBO.SISNKAI_RID_KEY)).longValue());
            }
        }
        // CWK2-0251PT2 修正終了
    }

    /**
     * <p>[概 要] 資産管理会社（設備）情報取得処理。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param manageBO 操作履歴登録パラメータ
     * @throws SQLException データベースアクセスエラーの場合
     */
    private void selectRidGetSisnkaiSoti(
            DBConnection conn, EventHistoryManageBO manageBO) throws SQLException {

        // CWK2-0251PT2 修正開始
//        // 資産管理会社ＣＤ（装置・混在）が設定、資産管理会社履歴ID（装置）が未設定の場合に処理実行します。
//        if (manageBO.getSisnkaiSotaCd() != NullValueConstants.INT_NULL
//                && manageBO.getSisnkaiSoRid() == NullValueConstants.LONG_NULL) {
//            // DAO引数用BOです。
//            EventHistoryManageBO reqDao = new EventHistoryManageBO(manageBO);
//            // 資産管理会社ＣＤ（装置・混在）を設定します。
//            reqDao.setSisnkaiCd(manageBO.getSisnkaiSotaCd());
//            // 資産管理事業所ＣＤを設定します。
//            reqDao.setSisnjgshCd(manageBO.getSisnjgshCd());
//            // DBリンク名を設定します。
//            reqDao.setDblinkNm(manageBO.getDblinkNm());
//
//            // 検索
//            ISelectDataAccessObject dao = new EventHistoryRidGetSisnkaiDAO();
//            List list = (List)dao.select(conn, reqDao);
//
//            if (list != null && !list.isEmpty()) {
//                // 1件目のみ取得します。
//                Map row = (Map)list.get(0);
//
//                // 返却結果がNULLで無い場合、資産管理会社履歴ＩＤ（装置）を設定します。
//                if (row.get(EventHistoryManageBO.SISNKAI_RID_KEY) != null) {
//                    manageBO.setSisnkaiSoRid(((Long)row.get(EventHistoryManageBO.SISNKAI_RID_KEY)).longValue());
//                }
//                // 返却結果がNULLで無い場合、資産管理事業所履歴ＩＤを設定します。
//                if (row.get(EventHistoryManageBO.SISNJGSH_RID_KEY) != null) {
//                    manageBO.setSisnjgshRid(((Long)row.get(EventHistoryManageBO.SISNJGSH_RID_KEY)).longValue());
//                }
//            }
//        }
        // DAO引数用BOです。
        EventHistoryManageBO reqDao = new EventHistoryManageBO(manageBO);
        // 資産管理会社ＣＤ（装置・混在）を設定します。
        reqDao.setSisnkaiCd(manageBO.getSisnkaiSotaCd());
        // 資産管理会社履歴ＩＤ（装置・混在）を設定します。
        reqDao.setSisnkaiRid(manageBO.getSisnkaiSoRid());
        // 資産管理事業所ＣＤを設定します。
        reqDao.setSisnjgshCd(manageBO.getSisnjgshCd());
        // 資産管理事業所履歴ＩＤを設定します。
        reqDao.setSisnjgshRid(manageBO.getSisnjgshRid());
        // DBリンク名を設定します。
        reqDao.setDblinkNm(manageBO.getDblinkNm());

        // 検索
        ISelectDataAccessObject dao = new EventHistoryRidGetSisnkaiDAO();
        List list = (List)dao.select(conn, reqDao);

        if (list != null && !list.isEmpty()) {
            // 1件目のみ取得します。
            Map row = (Map)list.get(0);

            // 資産管理会社ＣＤ（装置）を設定します。
            if (row.get(EventHistoryManageBO.SISNKAI_CD_KEY) != null) {
                manageBO.setSisnkaiSotaCd(((Integer)row.get(EventHistoryManageBO.SISNKAI_CD_KEY)).intValue());
            }
            // 資産管理会社履歴ＩＤ（装置）を設定します。
            if (row.get(EventHistoryManageBO.SISNKAI_RID_KEY) != null) {
                manageBO.setSisnkaiSoRid(((Long)row.get(EventHistoryManageBO.SISNKAI_RID_KEY)).longValue());
            }
            // 資産管理事業所ＣＤを設定します。
            if (row.get(EventHistoryManageBO.SISNJGSH_CD_KEY) != null) {
                manageBO.setSisnjgshCd(((Integer)row.get(EventHistoryManageBO.SISNJGSH_CD_KEY)).intValue());
            }
            // 資産管理事業所履歴ＩＤを設定します。
            if (row.get(EventHistoryManageBO.SISNJGSH_RID_KEY) != null) {
                manageBO.setSisnjgshRid(((Long)row.get(EventHistoryManageBO.SISNJGSH_RID_KEY)).longValue());
            }
        }
        // CWK2-0251PT2 修正終了
    }

    /**
     * <p>[概 要] 監視装置情報取得処理。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param manageBO 操作履歴登録パラメータ
     * @throws SQLException データベースアクセスエラーの場合
     */
    private void selectRidGetSoti(
            DBConnection conn, EventHistoryManageBO manageBO) throws SQLException {

        // CWK2-0251PT2 修正開始
//        // 監視装置IDが設定、監視装置履歴IDが未設定の場合に処理実行します。
//        if (manageBO.getSotiId() != null
//                && manageBO.getKsouchiRid() == NullValueConstants.LONG_NULL) {
//            // DAO引数用BOです。
//            EventHistoryManageBO reqDao = new EventHistoryManageBO(manageBO);
//            // 監視装置履歴ＩＤを設定します。
//            reqDao.setSotiId(manageBO.getSotiId());
//            // DBリンク名を設定します。
//            reqDao.setDblinkNm(manageBO.getDblinkNm());
//
//            // 検索
//            ISelectDataAccessObject dao = new EventHistoryRidGetSotiDAO();
//            List list = (List)dao.select(conn, reqDao);
//
//            if (list != null && !list.isEmpty()) {
//                // 1件目のみ取得します。
//                Map row = (Map)list.get(0);
//
//                if (row.get(EventHistoryManageBO.SOTI_RID_KEY) != null) {
//                    // 監視装置履歴ＩＤを設定します。
//                    manageBO.setKsouchiRid(((Long)row.get(EventHistoryManageBO.SOTI_RID_KEY)).longValue());
//                }
//
//            }
//        }
        // 検索
        ISelectDataAccessObject dao = new EventHistoryRidGetSotiDAO();
        List list = (List)dao.select(conn, manageBO);

        if (list != null && !list.isEmpty()) {
            // 1件目のみ取得します。
            Map row = (Map)list.get(0);
            if (row.get(EventHistoryManageBO.SOTI_ID_KEY) != null) {
                // 監視装置ＩＤを設定します。
                manageBO.setSotiId((String)row.get(EventHistoryManageBO.SOTI_ID_KEY));
            }
            if (row.get(EventHistoryManageBO.SOTI_RID_KEY) != null) {
                // 監視装置履歴ＩＤを設定します。
                manageBO.setKsouchiRid(((Long)row.get(EventHistoryManageBO.SOTI_RID_KEY)).longValue());
            }
            if (row.get(EventHistoryManageBO.BILL_ID_KEY) != null) {
                // ビルＩＤを設定します。
                manageBO.setBillId((String)row.get(EventHistoryManageBO.BILL_ID_KEY));
            }
            if (row.get(EventHistoryManageBO.FLOOR_CD_KEY) != null) {
                // 設置フロアＣＤを設定します。
                manageBO.setFloorCd(((Integer)row.get(EventHistoryManageBO.FLOOR_CD_KEY)).intValue());
            }
            if (row.get(EventHistoryManageBO.SISNJGSH_CD_KEY) != null) {
                // 資産管理事業所ＣＤを設定します。
                manageBO.setSisnjgshCd(((Integer)row.get(EventHistoryManageBO.SISNJGSH_CD_KEY)).intValue());
            }
        }
        // CWK2-0251PT2 修正終了
    }

    // CWK2-0092FC2 削除開始
//    /**
//     * <p>[概 要] 終了処理を行います。</p>
//     * <p>[詳 細] 終了ログを出力します。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param context 共有オブジェクト格納オブジェクト
//     * @throws BusinessComponentException 終了処理の実行に失敗した場合
//     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
//     */
//    protected void fin(BusinessComponentContext context)
//            throws BusinessComponentException, EscapeBusinessComponentException {
//
//        AbstractCsMessage req = (AbstractCsMessage) context
//                        .get(EventHistoryManageBO.EVENT_HISTORY_MANAGE_KEY);
//
//        // 終了ログ
//        InformationLogHelper infoLogHelper = new InformationLogHelper();
//        infoLogHelper.setExecutorName(FUNCTION_NAME);
//        infoLogHelper.setUserId(req.getUserId());
//        infoLogHelper.setMessageId(INFO_END);
//        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
//        infoLogHelper.writeLog();
//    }
    // CWK2-0092FC2 削除終了
}

/*
 * $Log: EventHistoryRIdGetBC.java,v $
 * Revision 1.5  2017/06/26 09:36:03  chin
 * III-V1-5-1 変更 コーディング完了(DBLink復元)
 *
 */

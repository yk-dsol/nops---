package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.dispmonitorarea;

import java.sql.SQLException;
import java.util.ArrayList;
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
//CWK2-0158MA 削除行
//import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.KansiFlagConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.dispmonitorarea.DispMonitorAreaBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.ntt_f.ops.publishing.common.services.util.PublishingUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 監視区域表示機能初期処理のビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/03/27 CWK2-0042SP 対応。
 *            2006/09/21 CWK2-0158MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 後藤 正樹
 * @author 2006/03/27 上間 祐芳 CWK2-0042SP 非統制端末の基本監視区域表示廃止
 * @author 2006/09/21 重井 真   CWK2-0158MA 故障対応
 */
public final class DispMonitorAreaInitBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DispMonitorAreaInitBC.java,v 1.3 2017/06/26 09:48:59 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "DISP_MONITOR_AREA_INIT_BC";

    /**
     * 1件も取得できなかった場合,
     * 東西の激甚フラグが共に1または0でない場合のダイアログメッセージIDです。
     */
    private static final String NOTHING_DATA = "CB19001";

    /**
     * プログラム名です。
     */
    private static final String PGNAME = "DispMonitorAreaInitBC";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL =
        DBUtil.createSelHintComment(PGNAME);

    /**
     * 個別監視の場合のDAOを呼び出すためのキーです。
     */
    private static final int INDIVIDUAL = 1;

    /**
     * 基本監視の場合のDAOを呼び出すためのキーです。
     */
    private static final int BASIC = 2;

    /**
     * お客様監視端末の場合のDAOを呼び出すためのキーです。
     */
    private static final int CUSTOMER = 3;

    /**
     * 個別監視（監視パターン設定）の場合のDAOを呼び出すためのキーです。
     */
    private static final int INDIVIDUAL_PTN = 4;

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(DispMonitorAreaInitBC.class);

    /**
     * <p>[概 要] DBLINKアクセスを制限する為のフラグです。 </p>
     * <p>[詳 細] 1:両センタ 2:自センタ 3:対向センタ</p>
     * <p>[備 考] 特にありません。</p>
     */
    private int opcSbtFlg = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public DispMonitorAreaInitBC(BusinessComponentContext context) {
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
            if (MHH.isDebug()) {
                MHH.debug("Start:" + FUNCTION_NAME);
            }

            //コネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
            //リクエストメッセージを取得
            AbstractCsMessage req = (AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
            //BOを作成
            DispMonitorAreaBO resMessage = new DispMonitorAreaBO();
            resMessage = (DispMonitorAreaBO)req;

            //詳細行格納ワークコレクションを作成
            List workDetail = new ArrayList();

            //CWK2-0042SP 追加開始
            //検索結果が0件でもエラーとしない(非統制端末の基本監視区域表示やお客さま端末の区域表示)
            boolean resultIsZeroOk = true;
            //CWK2-0042SP 追加終了

            //監視端末ユーザの場合
            if (UserDivCdConstants.MONITORING_TERMINAL_USER == resMessage.getUserKbnCd()) {

                //ユーザ区分と端末共通情報の端末管理IDをもとに
                //個別監視フラグを取得
                int kansiFlg = getTermInfo(conn, resMessage).getKansiFlg();

                //個別監視の場合
                if (KansiFlagConstants.INDIVIDUAL == kansiFlg) {
                    workDetail = getSetUpArea(context, conn, resMessage, INDIVIDUAL);

                    //CWK2-0042SP 追加開始
                    resultIsZeroOk = false;
                    //CWK2-0042SP 追加終了

                //CWK2-0042SP 修正開始
                ////基本監視の場合
                //} else if (KansiFlagConstants.BASIC == kansiFlg) {
                //    workDetail = getSetUpArea(context, conn, resMessage, BASIC);
                //CWK2-0042SP 修正終了
                }
            //統制措置者端末ユーザの場合
            } else if (UserDivCdConstants.REGULATION_TERMINAL_USER == resMessage.getUserKbnCd()) {

                //統制措置端末ユーザの場合でも監視設定状況表示（お客様端末）から遷移した場合は、
                //お客様情報を表示する。
                if (DispMonitorAreaBO.DISP_MONITOR_SETUP_STTN_CUST_TERM_ON == resMessage.getCutomerFlg()) {

                    if (MHH.isDebug()) {
                        MHH.debug("統制措置者端末ユーザで、監視設定状況表示画面から遷移(お客様情報を表示)");
                    }

                    workDetail = getSetUpArea(context, conn, resMessage, CUSTOMER);

                } else {

                    // 監視パターン設定画面から呼ばれた場合
                    if (resMessage.getKansipCd() != null) {

                        // 個別監視か、基本監視かを判定します。
                        if (isIndividual(conn, resMessage)) {

                            // 監視パターンＣＤ、端末グループＩＤを元に区域情報を表示します。
                            workDetail = getSetUpArea(context, conn, resMessage, INDIVIDUAL_PTN);

                            //CWK2-0042SP 追加開始
                            resultIsZeroOk = false;
                            //CWK2-0042SP 追加終了

                        //CWK2-0042SP 修正開始
                        //} else {
                        //    // 基本監視の場合
                        //    workDetail = getSetUpArea(context, conn, resMessage, BASIC);
                        } else {
                            int userKbn = getTermInfo(conn, resMessage).getSelectedUserKbnCd();
                            if (UserDivCdConstants.REGULATION_TERMINAL_USER == userKbn) {
                                // 基本監視かつ選択された端末が統制端末の場合
                                workDetail = getSetUpArea(context, conn, resMessage, BASIC);

                                //CWK2-0042SP 追加開始
                                resultIsZeroOk = false;
                                //CWK2-0042SP 追加終了

                            }
                        // CWK2-0042SP 修正終了
                        }

                    } else {

                        //ユーザ区分と監視状況表示画面で選択された端末管理IDをもとに
                        //選択された端末の個別監視フラグとユーザ区分コードを取得
                        DispMonitorAreaBO termInfo = getTermInfo(conn, resMessage);
                        int kansiFlg = termInfo.getKansiFlg();
                        int userKbn  = termInfo.getSelectedUserKbnCd();

                        //個別監視の場合
                        if (KansiFlagConstants.INDIVIDUAL == kansiFlg) {

                            workDetail = getSetUpArea(context, conn, resMessage, INDIVIDUAL);

                            //CWK2-0042SP 追加開始
                            resultIsZeroOk = false;
                            //CWK2-0042SP 追加終了

                        //CWK2-0042SP 修正開始
                        ////基本監視の場合
                        //} else if (KansiFlagConstants.BASIC == kansiFlg) {
                        //基本監視かつ選択された端末が統制端末の場合
                        } else if (KansiFlagConstants.BASIC == kansiFlg
                                && UserDivCdConstants.REGULATION_TERMINAL_USER == userKbn) {
                        //CWK2-0042SP 修正終了
                            //取得したユーザ区分をビジネスオブジェクトに詰め替える
                            resMessage.setSelectedUserKbnCd(userKbn);
                            workDetail = getSetUpArea(context, conn, resMessage, BASIC);

                            //CWK2-0042SP 追加開始
                            resultIsZeroOk = false;
                            //CWK2-0042SP 追加終了
                        }
                    }
                }
            }

            //テーブル詳細に結果を設定
            resMessage.setDetailTree(workDetail);

            //CWK2-0042SP 修正開始
            //0件でも監視設定状況表示（お客様端末）から遷移した場合はエラーにしない。
            //if (workDetail.size() == 0
            //        && !(DispMonitorAreaBO.DISP_MONITOR_SETUP_STTN_CUST_TERM_ON == resMessage.getCutomerFlg())) {
            //取得件数が0件かつresultIsZeroOK=falseの時、0件エラーとする。
            if (workDetail.size() == 0 && !resultIsZeroOk) {
            //CWK2-0042SP 修正終了
                //取得件数が0件の場合
                resMessage.setDialogMessageId(NOTHING_DATA);
                resMessage.setDialogMessage(MessageHandlerUtil.getMessage(NOTHING_DATA));
                resMessage.setProcessResult(ProcessResultConstants.ERROR);
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resMessage);
                //CWK2-0158MA 削除行
                //writeFatalLog(resMessage);
                throw new EscapeBusinessComponentException();
            }

            //コンテキストに結果をセット
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resMessage);

            if (MHH.isDebug()) {
                MHH.debug("監視区域表示画面初期情報取得処理応答電文" + resMessage.toString());
                MHH.debug("End  :" + FUNCTION_NAME);
            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 個別監視か基本監視かを判定します。</p>
     * <p>[詳 細] 監視パターンＣＤ、端末グループＩＤをキーに監視区域を検索します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクション
     * @param bo ビジネスオブジェクト
     * @return 個別監視なら true, 基本監視なら false
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private boolean isIndividual (DBConnection conn, DispMonitorAreaBO bo) throws SQLException {

        HintClause   hintClause   = new HintClause();
        WhereClause  whereClause  = new WhereClause();

        //初期化
        whereClause.clear();
        hintClause.clear();
        hintClause.setComment(DBUtil.createSelHintComment(this.getClass().getName()));

        whereClause.stringColumn("A_KANSIP_CD").equal(bo.getKansipCd());
        whereClause.longColumn("A_TERM_GID").equal(bo.getTermGid());

        // 設定状況CDが全表示のデータをカウントします。
        int cnt = SimpleSQLExecuter.selectCount(conn, "E_KANSI_AREA", whereClause, hintClause);

        return cnt > 0;

    }

    /**
     * <p>[概 要] 個別監視フラグを取得します。</p>
     * <p>[詳 細] ユーザ区分、端末管理ID(画面間パラメータ or 端末共通情報)をキーに端末管理Enから取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクション
     * @param bo ビジネスオブジェクト
     * @return 個別監視フラグ
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private DispMonitorAreaBO getTermInfo (DBConnection conn, DispMonitorAreaBO bo) throws SQLException {

        //DAO戻り値用のIteratorオブジェクト
        Iterator result = null;
        //メソッド戻り値用のビジネスオブジェクト
        DispMonitorAreaBO resultbo = new DispMonitorAreaBO();

        /*
         * 端末管理情報取得DAO
         */
        DispMonitorAreaTermInfoDAO termInfoDao =
            new DispMonitorAreaTermInfoDAO(bo.getPersonalUserId());

        //情報取得
        result = termInfoDao.select(conn, bo).iterator();

        while (result.hasNext()) {
            resultbo = (DispMonitorAreaBO)result.next();
        }

        if (MHH.isDebug()) {
            MHH.debug("取得した個別監視フラグ:" + resultbo.getKansiFlg());
            MHH.debug("取得したユーザ区分CD  :" + resultbo.getSelectedUserKbnCd());
        }

        return resultbo;

    }

    /**
     * <p>[概 要] DAOを呼び出して取得データを返却します。</p>
     * <p>[詳 細] 呼び出し元で設定した判定フラグによって、基本監視、個別監視、お客様監視端末用のデータを取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param conn コネクション
     * @param resMessage ビジネスオブジェクト
     * @param key 取得DAO判別フラグ
     * @return DAOからの戻り値
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private List getSetUpArea(BusinessComponentContext context, DBConnection conn,
            DispMonitorAreaBO resMessage, int key) throws SQLException, EscapeBusinessComponentException {

        // 戻り値用のListオブジェクト
        List workDetail = new ArrayList();
        // DAO戻り値用のIteratorオブジェクト
        Iterator result = null;
        // 東西激甚フラグ状態判定フラグ
        boolean opcSvreFlg = PublishingUtil.isSvreOpretion();

        // 個別監視の場合
        if (INDIVIDUAL == key) {

            /*
             * 監視区域一覧取得DAO
             */
            DispMonitorAreaInfoNormalIndividualDAO areaInfoDao =
                new DispMonitorAreaInfoNormalIndividualDAO(resMessage.getPersonalUserId(), opcSvreFlg);

            if (MHH.isDebug()) {
                MHH.debug("個別監視用監視区域一覧取得DAO呼び出し");
            }
            //結果一覧取得
            result = areaInfoDao.select(conn, resMessage).iterator();

            while (result.hasNext()) {
                workDetail.add(result.next());
            }
        // 基本監視の場合
        } else if (BASIC == key) {

            /*
             * 監視区域一覧取得DAO
             */
            DispMonitorAreaInfoNormalBasicDAO areaInfoDao =
                new DispMonitorAreaInfoNormalBasicDAO(resMessage.getPersonalUserId(), opcSvreFlg);

            if (MHH.isDebug()) {
                MHH.debug("基本監視用監視区域一覧取得DAO呼び出し");
            }
            //結果一覧取得
            result = areaInfoDao.select(conn, resMessage).iterator();

            while (result.hasNext()) {
                workDetail.add(result.next());
            }
        // お客様監視端末の場合
        } else if (CUSTOMER == key) {

            //東西の激甚フラグが共に0(通常時)の場合
            if (!opcSvreFlg) {

                int opcFlg = getCustOpcFlg(conn, resMessage); //DBLINKアクセスを制限するフラグを取得
                if (opcFlg == NullValueConstants.INT_NULL) {
                    return workDetail;
                }
                if (opcFlg == 1 || opcFlg == 3) { //両センタまたは対向センタの場合はDBLINKフラグを立てる
                    dblinkFlg = new Boolean(true);
                }

                /*
                 * 監視区域一覧取得DAO(お客様端末,通常運用)
                 */
                DispMonitorAreaInfoCustomerNormalDAO areaInfoDao =
                    new DispMonitorAreaInfoCustomerNormalDAO(resMessage.getPersonalUserId(), opcFlg);

                if (MHH.isDebug()) {
                    MHH.debug("お客様監視端末用(通常運用)監視区域一覧取得DAO呼び出し");
                }
                //結果一覧取得
                result = areaInfoDao.select(conn, resMessage).iterator();
            } else {

                /*
                 * 監視区域一覧取得DAO(お客様端末,激甚運用)
                 */
                DispMonitorAreaInfoCustomerSvreDAO areaInfoDao =
                    new DispMonitorAreaInfoCustomerSvreDAO(resMessage.getPersonalUserId());

                if (MHH.isDebug()) {
                    MHH.debug("お客様監視端末用(激甚)監視区域一覧取得DAO呼び出し");
                }
                //結果一覧取得
                result = areaInfoDao.select(conn, resMessage).iterator();
            }

            while (result.hasNext()) {
                workDetail.add(result.next());
            }

        // 個別監視（監視パターン設定）の場合
        } else if (INDIVIDUAL_PTN == key) {

            /*
             * 監視区域一覧取得DAO
             */
            DispMonitorAreaInfoPtnIndividualDAO areaInfoDao =
                new DispMonitorAreaInfoPtnIndividualDAO(resMessage.getPersonalUserId(), opcSvreFlg);

            if (MHH.isDebug()) {
                MHH.debug("個別監視用監視区域（監視パターン設定）一覧取得DAO呼び出し");
            }
            //結果一覧取得
            result = areaInfoDao.select(conn, resMessage).iterator();

            while (result.hasNext()) {
                workDetail.add(result.next());
            }
        }

        return workDetail;
    }

    /**
     * <p>[概 要] DBLINKアクセスを制限する為のフラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクション
     * @param bo ビジネスオブジェクト
     * @return アクセスフラグ
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private int getCustOpcFlg(DBConnection conn, DispMonitorAreaBO bo) throws SQLException {

        //通常運用時に冗長的なDBLINKアクセスを制限するために東西OPC識別CDをチェックする
        SelectDispMonitorAreaCheckCustOpcsbtDAO checkOpc = new SelectDispMonitorAreaCheckCustOpcsbtDAO(
             bo.getPersonalUserId());
        // DAO戻り値用のIteratorオブジェクト
        Iterator checkResult = checkOpc.select(conn, bo).iterator();
        // 戻り値用のListオブジェクト
        List checkList = new ArrayList();
        while (checkResult.hasNext()) {
            checkList.add(checkResult.next());
        }

        int opcSbtCd = 0;
        if (checkList.size() != 0) {
            opcSbtCd = ((DispMonitorAreaBO)checkList.get(0)).getCheckOpcSbt();
        } else {
            return opcSbtFlg;
        }

        if (checkList.size() == 2) { //両センタにデータがある場合
            opcSbtFlg = 1;
        } else if (checkList.size() == 1 && opcSbtCd == 1) {
            if (bo.getOpcSbtCd() == OpsSbtCdConstants.EAST) {
                opcSbtFlg = 2; //自センタのみにデータがある場合
            } else {
                opcSbtFlg = 3; //対向センタのみにデータがある場合
            }
        } else if (checkList.size() == 1 && opcSbtCd == 2) {
            if (bo.getOpcSbtCd() == OpsSbtCdConstants.WEST) {
                opcSbtFlg = 2; //自センタのみにデータがある場合
            } else {
                opcSbtFlg = 3; //対向センタのみにデータがある場合
            }
        }
        if (MHH.isDebug()) {
            MHH.debug("DBLINKアクセスを制限する為のフラグ:" + opcSbtFlg);
        }
        return opcSbtFlg;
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
     * <p>[履 歴] CWK2-0158MA 対応により削除。</p>
     * @param bo 共有オブジェクト格納オブジェクト
     */
//    private void writeFatalLog(DispMonitorAreaBO bo) {
//        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
//        logHelper.setExecutorName(FUNCTION_NAME);
//        logHelper.setUserId(bo.getPersonalUserId());
//        logHelper.setMessageId(bo.getDialogMessageId());
//        logHelper.writeLog();
//    }
}

/*
 * $Log: DispMonitorAreaInitBC.java,v $
 * Revision 1.3  2017/06/26 09:48:59  chin
 * III-V1-5-1 変更 コーディング完了(DBLink復元)
 *
 */
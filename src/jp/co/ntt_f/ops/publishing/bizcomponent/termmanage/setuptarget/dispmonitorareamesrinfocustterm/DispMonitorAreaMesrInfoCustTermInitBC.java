package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.setuptarget.dispmonitorareamesrinfocustterm;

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
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.KansiFlagConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
//CWK2-0163SI3,CWK2-0166SI3修正開始
//import jp.co.ntt_f.ops.common.constants.SetteiCdConstants;
//CWK2-0163SI3,CWK2-0166SI3修正終了
import jp.co.ntt_f.ops.message.cs.termmanage.setuptarget.dispmonitorareamesrinfocustterm.DispMonitorAreaMesrInfoCustTermBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.ntt_f.ops.publishing.common.services.util.PublishingUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 監視区域表示(災対・情報表示・お客様監視)画面初期表示情報取得ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/03/10 CWK2-0163SI3 対応。
 *            2006/03/10 CWK2-0166SI3 対応。
 *            2006/03/27 CWK2-0044SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 八木橋 学
 * @author 2006/03/10 瀧宮 善正 CWK2-0163SI3 性能改善
 * @author 2006/03/10 瀧宮 善正 CWK2-0166SI3 性能改善
 * @author 2006/03/27 上間 祐芳 CWK2-0044SP 非統制端末の基本監視区域表示廃止(全国が基本監視のみ)
 * @see AbstractPublishingBC
 */
public final class DispMonitorAreaMesrInfoCustTermInitBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DispMonitorAreaMesrInfoCustTermInitBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "DISP_MONITOR_AREA_MESR_INFO_CUST_TERM_INIT_BC";

    /**
     * プログラム名です。
     */
    private static final String PGNAME = "DispMonitorAreaMesrInfoCustTermInitBC";

    /**
     * 1件も取得できなかった場合のダイアログメッセージIDです。
     */
    private static final String NOTHING_DATA = "CB16001";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment(PGNAME);

    /**
     * <p>[概 要] DBLINKアクセスを制限する為のフラグです。 </p>
     * <p>[詳 細] 1:両センタ 2:自センタ 3:対向センタ</p>
     * <p>[備 考] 特にありません。</p>
     */
    private int opcSbtFlg = NullValueConstants.INT_NULL;

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(DispMonitorAreaMesrInfoCustTermInitBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public DispMonitorAreaMesrInfoCustTermInitBC(BusinessComponentContext context) {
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
            DispMonitorAreaMesrInfoCustTermBO resMessage = new DispMonitorAreaMesrInfoCustTermBO();
            resMessage = (DispMonitorAreaMesrInfoCustTermBO)req;
            //詳細行格納ワークコレクションを作成
            List workDetail = new ArrayList();

            //ユーザ区分と端末共通情報の端末管理IDをもとに
            //個別監視フラグを取得
            int kansiFlg = getTermInfo(conn, resMessage).getKansiFlg();

            //CWK2-0163SI3,CWK2-0166SI3 修正開始
//            //設定状況CDを取得
//            int setCd = getStatusCd(conn, resMessage).getSetupStatusCd();

//            //ツリーデータを取得
//            if (kansiFlg == KansiFlagConstants.INDIVIDUAL
//                          && (setCd == SetteiCdConstants.ALL
//                               || setCd == SetteiCdConstants.INDIVIDUAL
//                               || setCd == SetteiCdConstants.EXBIZ_EQUIP_ON)
//                           ) {

//                //個別監視区域取得
//                workDetail = getSetUpArea(conn, resMessage, setCd);
//            } else {
//                //基本監視区域取得
//                workDetail = getSetUpBasicArea(conn, resMessage);
//            }

            //ツリーデータを取得
            if (kansiFlg == KansiFlagConstants.INDIVIDUAL) {
                //個別監視区域取得
                workDetail = getSetUpArea(conn, resMessage);
            } else {
                //基本監視区域取得
                workDetail = getSetUpBasicArea(conn, resMessage);
            }
            //CWK2-0163SI3,CWK2-0166SI3 修正終了

            //ツリーデータを電文に設定
            resMessage.setDetailTree(workDetail);

            //監視フラグをセット
            resMessage.setKansiFlg(kansiFlg);
            //コンテキストに結果をセット
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resMessage);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 個別監視フラグを取得します。</p>
     * <p>[詳 細] ユーザ区分、端末管理ID(画面間パラメータ)をキーに端末管理Enから取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクション
     * @param bo ビジネスオブジェクト
     * @return int 個別監視フラグ
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private DispMonitorAreaMesrInfoCustTermBO getTermInfo (DBConnection conn, DispMonitorAreaMesrInfoCustTermBO bo)
            throws SQLException {

        //メソッド戻り値用のビジネスオブジェクト
        DispMonitorAreaMesrInfoCustTermBO resultbo = new DispMonitorAreaMesrInfoCustTermBO();

        SelectClause selClause = new SelectClause();
        WhereClause where = new WhereClause();
        OrderByClause ordClause = new OrderByClause();
        HintClause hintClauseSel = new HintClause();
        selClause.clear();
        where.clear();
        hintClauseSel.clear();
        HashMap data = null;
        // 項目
        selClause.setDistinct(true);
        selClause.column("A_KANSI_FLG");
        // 検索条件
        where.stringColumn("A_TERM_ID").equal(bo.getTermId());
        where.intColumn("A_USERKBN_CD").equal(bo.getUserKbnCd());
        hintClauseSel.setComment(HINT_SEL);
        // 処理実行
        Iterator it = SimpleSQLExecuter.select(conn, "E_TERM", selClause, where, ordClause, hintClauseSel).iterator();
        while (it.hasNext()) {
            data = (HashMap)it.next();
            resultbo.setKansiFlg(Integer.parseInt(data.get("A_KANSI_FLG").toString()));
        }
        if (MHH.isDebug()) {
            // 1:個別監視 2:基本監視
            MHH.debug("個別監視フラグ: " + resultbo.getKansiFlg());
        }
        return resultbo;
    }

    /**
     * <p>[概 要] 設定状況CDを取得します。</p>
     * <p>[詳 細] ユーザ区分、端末管理ID(画面間パラメータ)をキーに端末管理Enから取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0163SI3,CWK2-0166SI3対応により削除。</p>
     * @param conn コネクション
     * @param bo ビジネスオブジェクト
     * @return int 個別監視フラグ
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
//    private DispMonitorAreaMesrInfoCustTermBO getStatusCd(DBConnection conn, DispMonitorAreaMesrInfoCustTermBO bo)
//                                                                                                throws SQLException {
//        //メソッド戻り値用のビジネスオブジェクト
//        DispMonitorAreaMesrInfoCustTermBO resultbo = new DispMonitorAreaMesrInfoCustTermBO();

//        SelectClause selClause = new SelectClause();
//        WhereClause where = new WhereClause();
//        OrderByClause ordClause = new OrderByClause();
//        HintClause hintClauseSel = new HintClause();
//        selClause.clear();
//        where.clear();
//        hintClauseSel.clear();
//        HashMap data = null;
//        // 項目
//        selClause.setDistinct(true);
//        selClause.column("A_SETTEI_CD");
//        // 検索条件
//        where.stringColumn("A_TERM_ID").equal(bo.getTermId());
//        where.intColumn("A_USERKBN_CD").equal(bo.getUserKbnCd());
//        hintClauseSel.setComment(HINT_SEL);
//        // 処理実行
//        Iterator it = SimpleSQLExecuter.select(conn, "E_TS_KAN_SET_SISN", selClause,
//                                                where, ordClause, hintClauseSel).iterator();
//        while (it.hasNext()) {
//            data = (HashMap)it.next();
//            resultbo.setSetupStatusCd(Integer.parseInt(data.get("A_SETTEI_CD").toString()));
//        }
//        if (MHH.isDebug()) {
//            MHH.debug("設定状況CD: " + resultbo.getSetupStatusCd());
//        }
//        return resultbo;
//    }

    /**
     * <p>[概 要] DAOを呼び出して取得データを返却します。</p>
     * <p>[詳 細] 個別監視が割り振られていない場合の基本監視区域を取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクション
     * @param resMessage ビジネスオブジェクト
     * @return List DAOからの戻り値
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private List getSetUpBasicArea(DBConnection conn, DispMonitorAreaMesrInfoCustTermBO resMessage)
    throws SQLException, EscapeBusinessComponentException {

        // チェック用のListオブジェクト
        List workDetail = new ArrayList();
        // チェック用のIteratorオブジェクト
        Iterator workIt = null;

        //戻り値用のListオブジェクト
        List resultDetail = new ArrayList();
        // DAO戻り値用のIteratorオブジェクト
        Iterator infoResult = null;

        /*
         * 対象に基本監視区域が割り振られているかチェックする情報を取得
         */
        SelectDispMonitorAreaMesrInfoCustTermNmlBasicCheckDAO areaCheckInfoDao =
            new SelectDispMonitorAreaMesrInfoCustTermNmlBasicCheckDAO(resMessage.getPersonalUserId());

        //チェック結果一覧取得
        workIt = areaCheckInfoDao.select(conn, resMessage).iterator();

        while (workIt.hasNext()) {
            workDetail.add(workIt.next());
        }

        if (workDetail.size() != 0) {
            //1件目のデータ取得
            DispMonitorAreaMesrInfoCustTermBO firstData = (DispMonitorAreaMesrInfoCustTermBO)workDetail.get(0);

            if (firstData.getBlockCd() != 0) {
                //1件目のブロック支店CDが0以外の場合
                if (MHH.isDebug()) {
                    MHH.debug("ブロック支店CDが0以外での基本監視区域取得");
                }
                if (!PublishingUtil.isSvreOpretion()) {
                    //通常時
                    for (int i = 0; i < workDetail.size(); i++) {
                        SelectDispMonitorAreaMesrInfoCustTermNmlBasicDAO areaInfoDao =
                            new SelectDispMonitorAreaMesrInfoCustTermNmlBasicDAO(resMessage.getPersonalUserId(),
                                                                                  resMessage.getOpcSbtCd());

                        DispMonitorAreaMesrInfoCustTermBO workBo = (DispMonitorAreaMesrInfoCustTermBO)workDetail.get(i);
                        //対向センタにアクセスする場合はDBLINKフラグを立てる
                        if (resMessage.getOpcSbtCd() != workBo.getOpcCd()) {
                            dblinkFlg = new Boolean(true);
                        }

                        infoResult = areaInfoDao.select(conn, workBo).iterator();
                        while (infoResult.hasNext()) {
                            resultDetail.add(infoResult.next());
                        }
                    }
                } else {
                    //激甚時
                    for (int i = 0; i < workDetail.size(); i++) {
                        SelectDispMonitorAreaMesrInfoCustTermSevBasicDAO areaInfoDao =
                            new SelectDispMonitorAreaMesrInfoCustTermSevBasicDAO(resMessage.getPersonalUserId());

                        infoResult =
                            areaInfoDao.select(conn, (DispMonitorAreaMesrInfoCustTermBO)workDetail.get(i)).iterator();
                        while (infoResult.hasNext()) {
                            resultDetail.add(infoResult.next());
                        }
                    }
                }
            //CWK2-0044SP 修正開始
            //} else {
            //    //1件目のブロック支店CDが0の場合（ブロック支店CDが0の時のレコードは1件しかない）
            //    //通常時
            //    if (MHH.isDebug()) {
            //        MHH.debug("ブロック支店CDが0での基本監視区域取得");
            //    }
            //    if (!PublishingUtil.isSvreOpretion()) {
            //
            //        SelectDispMonitorAreaMesrInfoCustTermNmlZeroBasicDAO areaInfoDao =
            //            new SelectDispMonitorAreaMesrInfoCustTermNmlZeroBasicDAO(resMessage.getPersonalUserId(),
            //                                                                      resMessage.getOpcSbtCd());
            //
            //        dblinkFlg = new Boolean(true);
            //
            //        infoResult =
            //            areaInfoDao.select(conn, (DispMonitorAreaMesrInfoCustTermBO)workDetail.get(0)).iterator();
            //        while (infoResult.hasNext()) {
            //            resultDetail.add(infoResult.next());
            //        }
            //
            //    } else {
            //    //激甚時
            //
            //        SelectDispMonitorAreaMesrInfoCustTermSevZeroBasicDAO areaInfoDao =
            //            new SelectDispMonitorAreaMesrInfoCustTermSevZeroBasicDAO(resMessage.getPersonalUserId());
            //
            //        infoResult =
            //            areaInfoDao.select(conn, (DispMonitorAreaMesrInfoCustTermBO)workDetail.get(0)).iterator();
            //        while (infoResult.hasNext()) {
            //            resultDetail.add(infoResult.next());
            //        }
            //
            //   }
            //CWK2-0044SP 修正終了
            }
        }
        return resultDetail;
    }

    /**
     * <p>[概 要] DAOを呼び出して取得データを返却します。</p>
     * <p>[詳 細] 個別監視用のデータを取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0163SI3,CWK2-0166SI3対応により削除。</p>
     * @param conn コネクション
     * @param resMessage ビジネスオブジェクト
     * @param setCd 設定状況CD
     * @return List DAOからの戻り値
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
//    private List getSetUpArea(DBConnection conn, DispMonitorAreaMesrInfoCustTermBO resMessage, int setCd)
//                                            throws SQLException, EscapeBusinessComponentException {

//        // 戻り値用のListオブジェクト
//        List workDetail = new ArrayList();
//        // DAO戻り値用のIteratorオブジェクト
//        Iterator result = null;

//            if (setCd == SetteiCdConstants.ALL) {
//                //全設定の場合
//                if (!PublishingUtil.isSvreOpretion()) {
//                    //東西の激甚フラグが共に0(通常時)の場合

//                    int opcFlg = getCustOpcFlg(conn, resMessage); //DBLINKアクセスを制限するフラグを取得
//                    if (opcFlg == NullValueConstants.INT_NULL) {
//                        return workDetail;
//                    }
//                    if (opcFlg == 1 || opcFlg == 3) { //両センタまたは対向センタの場合はDBLINKフラグを立てる
//                        dblinkFlg = new Boolean(true);
//                    }
//                    //全設定の個別監視区域取得
//                    SelectDispMonitorAreaMesrInfoCustTermNmlAllIndDAO areaInfoDao =
//                        new SelectDispMonitorAreaMesrInfoCustTermNmlAllIndDAO(resMessage.getPersonalUserId(), opcFlg);

//                    //結果一覧取得
//                    result = areaInfoDao.select(conn, resMessage).iterator();
//                } else {
//                    //激甚時
//                    //全設定の個別監視区域取得
//                    SelectDispMonitorAreaMesrInfoCustTermSevAllIndDAO areaInfoDao =
//                        new SelectDispMonitorAreaMesrInfoCustTermSevAllIndDAO(resMessage.getPersonalUserId());

//                    //結果一覧取得
//                    result = areaInfoDao.select(conn, resMessage).iterator();
//                }

//                while (result.hasNext()) {
//                    workDetail.add(result.next());
//                }
//            } else if (setCd == SetteiCdConstants.INDIVIDUAL) {
//                //個別設定の場合
//                if (!PublishingUtil.isSvreOpretion()) {

//                    int opcFlg = getCustOpcFlg(conn, resMessage); //DBLINKアクセスを制限するフラグを取得
//                    if (opcFlg == NullValueConstants.INT_NULL) {
//                        return workDetail;
//                    }
//                    if (opcFlg == 1 || opcFlg == 3) { //両センタまたは対向センタの場合はDBLINKフラグを立てる
//                        dblinkFlg = new Boolean(true);
//                    }

//                    //東西の激甚フラグが共に0(通常時)の場合
//                    //個別設定の個別監視区域取得
//                    SelectDispMonitorAreaMesrInfoCustTermNmlIndIndDAO areaInfoDao =
//                        new SelectDispMonitorAreaMesrInfoCustTermNmlIndIndDAO(resMessage.getPersonalUserId(), opcFlg);
//                    //結果一覧取得
//                    result = areaInfoDao.select(conn, resMessage).iterator();
//                } else {
//                    //激甚時
//                    //個別設定の個別監視区域取得
//                    SelectDispMonitorAreaMesrInfoCustTermSevIndIndDAO areaInfoDao =
//                        new SelectDispMonitorAreaMesrInfoCustTermSevIndIndDAO(resMessage.getPersonalUserId());

//                    //結果一覧取得
//                    result = areaInfoDao.select(conn, resMessage).iterator();
//                }

//                while (result.hasNext()) {
//                    workDetail.add(result.next());
//                }
//            } else if (setCd == SetteiCdConstants.EXBIZ_EQUIP_ON) {
//                //業拡設備有りビル設定の場合
//                if (!PublishingUtil.isSvreOpretion()) {
//                    //東西の激甚フラグが共に0(通常時)の場合

//                    int opcFlg = getCustOpcFlg(conn, resMessage); //DBLINKアクセスを制限するフラグを取得
//                    if (opcFlg == NullValueConstants.INT_NULL) {
//                        return workDetail;
//                    }
//                    if (opcFlg == 1 || opcFlg == 3) { //両センタまたは対向センタの場合はDBLINKフラグを立てる
//                        dblinkFlg = new Boolean(true);
//                    }

//                    //全設定の個別監視区域取得
//                    SelectDispMonitorAreaMesrInfoCustTermNmlGyoIndDAO areaInfoDao =
//                        new SelectDispMonitorAreaMesrInfoCustTermNmlGyoIndDAO(resMessage.getPersonalUserId(),
//                                                                                 resMessage.getOpcSbtCd(), opcFlg);
//                    //結果一覧取得
//                    result = areaInfoDao.select(conn, resMessage).iterator();
//                } else {
//                    //激甚時
//                    //全設定の個別監視区域取得
//                    SelectDispMonitorAreaMesrInfoCustTermSevGyoIndDAO areaInfoDao =
//                        new SelectDispMonitorAreaMesrInfoCustTermSevGyoIndDAO(resMessage.getPersonalUserId());

//                    //結果一覧取得
//                    result = areaInfoDao.select(conn, resMessage).iterator();
//                }

//                while (result.hasNext()) {
//                    workDetail.add(result.next());
//                }
//            }
//        return workDetail;
//    }

    /**
     * <p>[概 要] DAOを呼び出して取得データを返却します。</p>
     * <p>[詳 細] 個別監視用のデータを取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0163SI3,CWK2-0166SI3対応により追加。</p>
     * @param conn コネクション
     * @param resMessage ビジネスオブジェクト
     * @return List DAOからの戻り値
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private List getSetUpArea(DBConnection conn, DispMonitorAreaMesrInfoCustTermBO resMessage)
                                            throws SQLException, EscapeBusinessComponentException {

        // 戻り値用のListオブジェクト
        List workDetail = new ArrayList();
        // DAO戻り値用のIteratorオブジェクト
        Iterator result = null;

        if (!PublishingUtil.isSvreOpretion()) {
            //東西の激甚フラグが共に0(通常時)の場合

            int opcFlg = getCustOpcFlg(conn, resMessage); //DBLINKアクセスを制限するフラグを取得
            if (opcFlg == NullValueConstants.INT_NULL) {
                return workDetail;
            }
            if (opcFlg == 1 || opcFlg == 3) { //両センタまたは対向センタの場合はDBLINKフラグを立てる
                dblinkFlg = new Boolean(true);
            }
            //全設定の個別監視区域取得
            SelectDispMonitorAreaMesrInfoCustTermNmlAllIndDAO areaInfoDao =
                new SelectDispMonitorAreaMesrInfoCustTermNmlAllIndDAO(resMessage.getPersonalUserId(), opcFlg);

            //結果一覧取得
                result = areaInfoDao.select(conn, resMessage).iterator();
        } else {
            //激甚時
            //全設定の個別監視区域取得
            SelectDispMonitorAreaMesrInfoCustTermSevAllIndDAO areaInfoDao =
                new SelectDispMonitorAreaMesrInfoCustTermSevAllIndDAO(resMessage.getPersonalUserId());

            //結果一覧取得
            result = areaInfoDao.select(conn, resMessage).iterator();
        }

        while (result.hasNext()) {
            workDetail.add(result.next());
        }
        return workDetail;
    }

    /**
     * <p>[概 要] DBLINKアクセスを制限する為のフラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクション
     * @param bo ビジネスオブジェクト
     * @return opcSbtFlg
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private int getCustOpcFlg(DBConnection conn, DispMonitorAreaMesrInfoCustTermBO bo)
    throws SQLException {

        //通常運用時に冗長的なDBLINKアクセスを制限するために東西OPC識別CDをチェックする
        SelectDispMonitorAreaMesrInfoCustTermCheckOpcsbtDAO checkOpc =
            new SelectDispMonitorAreaMesrInfoCustTermCheckOpcsbtDAO(bo.getPersonalUserId());

        // DAO戻り値用のIteratorオブジェクト
        Iterator checkResult = checkOpc.select(conn, bo).iterator();
        // 戻り値用のListオブジェクト
        List checkList = new ArrayList();
        while (checkResult.hasNext()) {
            checkList.add(checkResult.next());
        }

        int opcSbtCd = 0;
        if (checkList.size() != 0) {
            opcSbtCd = ((DispMonitorAreaMesrInfoCustTermBO)checkList.get(0)).getCheckOpcSbt();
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
     * @param bo 共有オブジェクト格納オブジェクト
     */
    private void writeFatalLog(DispMonitorAreaMesrInfoCustTermBO bo) {
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(bo.getPersonalUserId());
        logHelper.setMessageId(bo.getDialogMessageId());
        logHelper.writeLog();
    }
}

/*
 * $Log: DispMonitorAreaMesrInfoCustTermInitBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

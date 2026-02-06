package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.gensttnlist.gensttnlist;

// CWK2-0225 PT 追加行
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Comparator;
// CWK2-0225 PT 追加行
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.TreeMap;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
// CWK2-0225 PT 追加開始
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
// CWK2-0225 PT 追加終了
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// CWK2-0225 PT 追加行
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.message.cs.monitoring.gensttn.gensttnlist.BilAsstManageCoListBO;
import jp.co.ntt_f.ops.message.cs.monitoring.gensttn.gensttnlist.BilListBO;
import jp.co.ntt_f.ops.message.cs.monitoring.gensttn.gensttnlist.EquipAsstManageCoListBO;
import jp.co.ntt_f.ops.message.cs.monitoring.gensttn.gensttnlist.GenSttnListReqMsgBO;
import jp.co.ntt_f.ops.message.cs.monitoring.gensttn.gensttnlist.GenSttnListRsltMsgBO;
import jp.co.ntt_f.ops.message.cs.monitoring.gensttn.gensttnlist.PreregiListBO;
import jp.co.ntt_f.ops.message.cs.monitoring.gensttn.gensttnlist.ServcntListBO;
import jp.co.ntt_f.ops.message.cs.monitoring.gensttn.gensttnlist.SitenListBO;
// CWK2-0225 PT 追加行
import jp.co.ntt_f.ops.common.constants.MonitoringProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
// CWK2-0225 PT 削除行
//import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.common.constants.KansiFlagConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] フィルタリング情報取得コンポーネントです。</p>
 * <p>[詳 細] フィルタリング情報取得を担うクラスです。
 * <p>        各DAOクラスを呼び出し、検索結果を返します。</p>
 * <p>[備 考] フィルタリング情報取得トランザクションクラスから呼び出されます。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/3/6 CWK2-0225 PT 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大畑 康一
 * @author 2006/3/6 橋本 浩一 CWK2-0225 PT バグ修正
 */
public class FilteringInfoBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FilteringInfoBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "フィルタリング情報取得処理ビジネスコンポーネント";

    // CWK2-0225 PT 追加開始
    /**
     * ヒント句（検索）です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment("FilteringInfoBC");
    // CWK2-0225 PT 追加終了

    /**
     * 画面用のエラーメッセージＩＤ（該当データ無し）です。
     */
    private static final String NODATA_ERROR = "CZ00106";

    /**
     * エラーメッセージＩＤ（該当データ無し）です。
     */
    private static final String NODATA_ERROR_LOG = "LZ00108";

    /**
     * 画面用のエラーメッセージＩＤ（システム異常）です。
     */
    private static final String SYSTEM_ERROR = "CZ00102";

    /**
     * エラーメッセージＩＤ（DB不整合）です。
     */
    private static final String DB_CONSIS_ERROR_LOG = "LZ00109";

    /**
     * 画面用のエラーメッセージＩＤ（不正電文）です。
     */
    private static final String MESSAGE_ERROR = "CZ00105";

    /**
     * 画面用のエラーメッセージＩＤ（パラメータ異常）です。
     */
    private static final String PARAM_ERROR = "LZ00111";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(FilteringInfoBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public FilteringInfoBC(BusinessComponentContext context) {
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
                MHH.debug("FilteringInfoBC.doMain: Start ");
            }

            // コネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // 要求電文の取得
            GenSttnListReqMsgBO req = (GenSttnListReqMsgBO) context
                                            .get(ICsMessage.REQUEST_MESSAGE_KEY);

            // 結果電文を生成
            GenSttnListRsltMsgBO rslt = new GenSttnListRsltMsgBO(req);

            // CWK2-0225 PT 修正開始
            // //------------------------------
            // // 端末管理情報取得処理
            // //------------------------------
            // // 端末管理情報取得条件生成
            // ETermInfoSrchBO eTermInfoSrchBO = new ETermInfoSrchBO();
            // eTermInfoSrchBO.setUserId(req.getUserId());     // ユーザID設定
            // eTermInfoSrchBO.setTermId(req.getTermId());     // 端末管理ID設定
            // eTermInfoSrchBO.setUserKbnCd(req.getUserKbnCd());   // ユーザ区分CD設定
            //
            // // 端末管理情報取得処理 呼び出し
            // List eTermInfoList = (List) new ETermGetDAO().select(conn, eTermInfoSrchBO);
            // ------------------------------
            // 端末管理情報取得処理
            // ------------------------------
            List eTermInfoList = new ArrayList();   // 端末管理情報取得結果格納変数
            // 端末管理情報取得処理 呼び出し
            termInfoGet(req, conn, eTermInfoList);
            // CWK2-0225 PT 修正終了

            // 取得結果が存在しない場合、例外
            if (eTermInfoList.size() < 1) {
                // CWK2-0225 PT 修正開始
                // throwNoDataException(context, req, rslt,
                //         new Object[] {"端末管理En", eTermInfoSrchBO.getTermId()});
                throwNoDataException(context, req, rslt,
                                        new Object[] {"端末管理En", req.getTermId()});
                // CWK2-0225 PT 修正終了
            }

            // 端末管理情報取得結果BO取り出し
            ETermInfoBO eTermInfoBO = (ETermInfoBO)eTermInfoList.get(0);

            // CWK2-0225 PT 修正開始
            // //--------------------------------
            // // ブロック支店CD(ユーザEn)取得処理
            // //--------------------------------
            // // ブロック支店CD取得検索条件生成
            // EUserInfoSrchBO eUserInfoSrchBO = new EUserInfoSrchBO();
            // eUserInfoSrchBO.setUserId(req.getUserId());     // ユーザID設定
            // eUserInfoSrchBO.setTermId(req.getTermId());     // 端末管理ID設定
            // eUserInfoSrchBO.setUserKbnCd(req.getUserKbnCd());     // ユーザ区分CD設定
            //
            // // ブロック支店CD取得処理 呼び出し
            // List eUserInfoList = (List) new EUserGetDAO().select(conn, eUserInfoSrchBO);
            // --------------------------------
            // ブロック支店CD(ユーザEn)取得処理
            // --------------------------------
            // ブロック支店CD取得検索条件生成
            EUserInfoSrchBO eUserInfoSrchBO = new EUserInfoSrchBO();
            eUserInfoSrchBO.setTermId(req.getTermId());     // 端末管理ID設定
            eUserInfoSrchBO.setUserKbnCd(req.getUserKbnCd());     // ユーザ区分CD設定

            // ブロック支店CD取得処理 呼び出し
            List eUserInfoList = (List) new EUserGetDAO(req.getUserId()).select(conn, eUserInfoSrchBO);
            // CWK2-0225 PT 修正終了

            // 取得結果が存在しない場合、例外
            if (eUserInfoList.size() < 1) {
                // CWK2-0225 PT 修正開始
                // throwNoDataException(context, req, rslt,
                //         new Object[] {"ユーザEn", eUserInfoSrchBO.getUserId()});
                // データ非存在時例外処
                throwNoDataException(context, req, rslt,
                                        new Object[] {"ユーザEn", req.getUserId()});
                // CWK2-0225 PT 修正終了

            // 2件以上存在した場合､例外
            } else if (eUserInfoList.size() > 1) {
                // DB不整合時例外処理
                throwDBConsistencyException(context, req, rslt,
                                            new Object[] {"ユーザEn",
                                                          "整合性違反",
                                                          "ユーザEn",
                                                          Integer.toString(eUserInfoSrchBO.getUserKbnCd())});
            }
            // ブロック支店CD取得結果BO取り出し
            EUserInfoBO eUserInfoBO = (EUserInfoBO)eUserInfoList.get(0);

            // ---------------------------------------
            // フィルタリング情報取得処理
            // ---------------------------------------
            List filteringInfoList = new ArrayList();   // フィルタリング情報結果格納変数

            // フィルタリング情報検索条件格納BO設定処理
            FilteringInfoSrchBO filteringInfoSrchBO = new FilteringInfoSrchBO();
            filteringInfoSrchBO.setUserId(req.getUserId());     // ユーザID設定
            filteringInfoSrchBO.setTermId(req.getTermId());     // 端末管理ID設定
            filteringInfoSrchBO.setOpsSbtCd(req.getOpcSbtCd()); // 東西OPC識別CD設定
            filteringInfoSrchBO.setUserKbnCd(req.getUserKbnCd());   // ユーザ区分CD設定

            // 1～10迄のパターンを判定し各SQL発行DAOを呼び出す
            // CWK2-0225 PT 修正開始
            // // まず東西で激甚フラグが別の為、東西で2つに分岐しそれぞれの激甚フラグを
            // // 見て処理を行っていく
            // if (req.getOpcSbtCd() == OpsSbtCdConstants.EAST) {
            //     // 東西OPC識別CDが東の場合
            //     if (MHH.isDebug()) {
            //         MHH.debug("東西OPC識別CD 東: getOpcSbtCd = " + req.getOpcSbtCd());
            //     }
            //
            //     // 東の場合の処理呼び出し
            //     filteringInfoList = doEastProcess(context,
            //                                       conn,
            //                                       req,
            //                                       rslt,
            //                                       filteringInfoSrchBO,
            //                                       eTermInfoBO,
            //                                       eUserInfoBO);
            //
            // } else if (req.getOpcSbtCd() == OpsSbtCdConstants.WEST) {
            //     // 東西識別CDが西の場合
            //     if (MHH.isDebug()) {
            //         MHH.debug("東西OPC識別CD 西: getOpcSbtCd = " + req.getOpcSbtCd());
            //     }
            //
            //     // 東の場合の処理呼び出し
            //     filteringInfoList = doWestProcess(context,
            //                                       conn,
            //                                       req,
            //                                       rslt,
            //                                       filteringInfoSrchBO,
            //                                       eTermInfoBO,
            //                                       eUserInfoBO);
            //
            // } else {
            //     // 東西OPC識別CDが条件に該当しなかった場合､例外
            //     if (MHH.isDebug()) {
            //         MHH.debug("東西OPC識別CD 例外: getOpcSbtCd = " + req.getOpcSbtCd());
            //     }
            //
            //     throwParameterException(context, req, rslt,
            //                             new Object[] {"東西OPC識別フラグ",
            //                                             Integer.toString(req.getOpcSbtCd())});
            // }
            //
            // // 取得結果が存在しなかった場合
            // if (filteringInfoList.isEmpty()) {
            //     throwDBConsistencyException(context, req, rslt,
            //                                 new Object[] {"フィルタリング情報",
            //                                               "フィルタリング情報"});
            // }
            if (req.getOpcSbtCd() == OpsSbtCdConstants.EAST
                    || req.getOpcSbtCd() == OpsSbtCdConstants.WEST) {
                // 東西OPC識別CDが東ないしは西の場合
                // フィルタリング情報作成処理呼び出し
                filteringInfoList = makeFilterInfo(context,
                                                  conn,
                                                  req,
                                                  rslt,
                                                  filteringInfoSrchBO,
                                                  eTermInfoBO,
                                                  eUserInfoBO);

            } else {
                // 東西OPC識別CDが条件に該当しなかった場合､例外
                if (MHH.isDebug()) {
                    MHH.debug("東西OPC識別CD 例外: getOpcSbtCd = " + req.getOpcSbtCd());
                }
                // パラメータ不正時例外処理
                throwParameterException(context, req, rslt,
                                        new Object[] {"東西OPC識別フラグ",
                                                        Integer.toString(req.getOpcSbtCd())});
            }

            // 取得結果が存在しなかった場合
            if (filteringInfoList.isEmpty()) {
                // 東西２アクセスの場合
                if (req.getTwoAccessFlag()) {
                    // ブロック支店リスト、県域支店リスト、サービスセンタリスト、
                    // ビルリスト、ビル資産管理会社リスト、設備資産管理会社リスト
                    // の結果として空のリストを設定する
                    rslt.setArrayBlockList(new ArrayList());
                    rslt.setArrayKenikiList(new ArrayList());
                    rslt.setArrayScList(new ArrayList());
                    rslt.setArrayBilList(new ArrayList());
                    rslt.setArrayBilAsstList(new ArrayList());
                    rslt.setArrayEquipAsstList(new ArrayList());
                    // 取得結果が存在しなかった場合でかつ、東西２アクセス時の例外処理を行なう
                    throwNoDataWarning(context, req, rslt,
                            new Object[] {"フィルタリング情報",
                                          "フィルタリング情報"});
                // 東西２アクセスでない場合
                } else {
                    // DB不整合時例外処理
                    throwDBConsistencyException(context, req, rslt,
                                                new Object[] {"フィルタリング情報",
                                                              "フィルタリング情報"});
                }
            }
            // CWK2-0225 PT 修正終了

            // 取得結果単一化処理呼び出し
            TreeMap[] wkMap = simplifyResult(filteringInfoList);
            // ワーク用ツリーマップ定義
            TreeMap sitenTm     = wkMap[0];    // ブロック支店マップ
            TreeMap preregiTm   = wkMap[1];    // 県域支店マップ
            TreeMap scTm        = wkMap[2];    // サービスセンタマップ
            TreeMap billTm      = wkMap[3];    // ビルマップ
            TreeMap billManTm   = wkMap[4];    // ビル資産管理会社マップ
            TreeMap equipManTm  = wkMap[5];    // 設備資産管理会社マップ

            // -------------------------
            // 結果電文設定処理
            // -------------------------
            ArrayList wkAl  = new ArrayList();  // ワーク用アレイリスト
            // ブロック支店リスト情報格納処理
            for (Iterator it = sitenTm.values().iterator(); it.hasNext();) {
                wkAl.add(it.next());
            }
            rslt.setArrayBlockList(wkAl);       // 結果電文にブロック支店リスト情報設定

            // 県域支店リスト情報格納処理
            wkAl = new ArrayList();
            for (Iterator it = preregiTm.values().iterator(); it.hasNext();) {
                wkAl.add(it.next());
            }
            rslt.setArrayKenikiList(wkAl);       // 結果電文に県域支店リスト情報設定

            // サービスセンタリスト情報格納処理
            wkAl = new ArrayList();
            for (Iterator it = scTm.values().iterator(); it.hasNext();) {
                wkAl.add(it.next());
            }
            rslt.setArrayScList(wkAl);      // 結果電文にサービスセンタリスト情報設定

            // ビルリスト情報格納処理
            wkAl = new ArrayList();
            for (Iterator it = billTm.values().iterator(); it.hasNext();) {
                wkAl.add(it.next());
            }
            rslt.setArrayBilList(wkAl);     // 結果電文にビルリスト情報設定

            // ビル資産管理会社リスト情報格納処理
            wkAl = new ArrayList();
            for (Iterator it = billManTm.values().iterator(); it.hasNext();) {
                wkAl.add(it.next());
            }
            rslt.setArrayBilAsstList(wkAl);     // 結果電文にビル資産管理会社リスト情報設定

            // 設備資産管理会社リスト情報格納処理
            wkAl = new ArrayList();
            for (Iterator it = equipManTm.values().iterator(); it.hasNext();) {
                wkAl.add(it.next());
            }
            rslt.setArrayEquipAsstList(wkAl);       // 結果電文にビル資産管理会社リスト情報設定

            // 処理ステータスを結果電文へ格納
            rslt.setProcessResult(ProcessResultConstants.NORMAL);

            // 結果電文をコンポーネントコンテキストに格納
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, rslt);

            if (MHH.isDebug()) {
                MHH.debug("FilteringInfoBC.doMain: End ");
            }

        } catch (BusinessComponentException e) {
            if (MHH.isDebug()) {
                MHH.debug("BusinessComponentException IN:doMain Error: " + e.toString());
            }
            throw e;
        } catch (EscapeBusinessComponentException e) {
            if (MHH.isDebug()) {
                MHH.debug("EscapeBusinessComponentException IN:doMain Error: " + e.toString());
            }
            throw e;
        } catch (Exception e) {
            if (MHH.isDebug()) {
                MHH.debug("Exception IN: Error:doMain " + e.toString());
            }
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

    /**
     * <p>[概 要] 端末管理情報取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0225 PT対応により追加。</p>
     * @param req 警報確認の要求電文
     * @param conn ＤＢコネクション
     * @param eTermInfoList 端末管理情報リスト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void termInfoGet(
            GenSttnListReqMsgBO req,
            DBConnection conn,
            List eTermInfoList)
    throws SQLException {

        SelectClause select = new SelectClause();
        WhereClause where = new WhereClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_SEL);

        // 監視端末種別ＣＤ
        select.column("A_KTERM_SBT");
        // 個別監視フラグ
        select.column("A_KANSI_FLG");

        // 端末管理ID
        where.stringColumn("A_TERM_ID").equal(req.getTermId());
        // ユーザ区分CD
        where.intColumn("A_USERKBN_CD").equal(req.getUserKbnCd());
        // 端末管理En
        Iterator it = SimpleSQLExecuter.select(conn, "E_TERM", select, where, hint).iterator();

        // 取得結果格納用BO
        ETermInfoBO resultBO;
        if (it.hasNext()) {
            HashMap map = (HashMap) it.next();
            resultBO = new ETermInfoBO();
            // 監視端末種別ＣＤ
            resultBO.setKtermSbt(((BigDecimal) map.get("A_KTERM_SBT")).intValue());
            // 個別監視フラグ
            resultBO.setKansiFlg(((BigDecimal) map.get("A_KANSI_FLG")).intValue());
            eTermInfoList.add(resultBO);
        }
    }

    /**
     * <p>[概 要] 基本監視エリア激甚時振り分け処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0225 PT対応により削除。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param conn DBコネクションオブジェクト
     * @param req 要求電文オブジェクト格納オブジェクト
     * @param rslt 結果電文オブジェクト格納オブジェクト
     * @param filteringInfoSrchBO フィルタリング情報検索条件格納オブジェクト
     * @param eUserInfoBO ブロック支店CD格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException DBエラーが発生した場合
     * @return フィルタリング情報
     */
//     private List selectKihonGekijin(BusinessComponentContext context,
//                                      DBConnection conn,
//                                      GenSttnListReqMsgBO req,
//                                      GenSttnListRsltMsgBO rslt,
//                                      FilteringInfoSrchBO filteringInfoSrchBO,
//                                      EUserInfoBO eUserInfoBO) throws BusinessComponentException,
//                                                                        EscapeBusinessComponentException,
//                                                                        SQLException {
//         if (MHH.isDebug()) {
//             MHH.debug("FilteringInfoBC.selectKihonGekijin: Start ");
//         }
//
//         // 戻り値オブジェクト定義
//         List rtnList = new ArrayList();
//
//        // ユーザ区分の判定
//        switch (req.getUserKbnCd()) {
//            case UserDivCdConstants.REGULATION_TERMINAL_USER:
//                // 統制措置者端末の場合(監視端末の場合と同様)
//            case UserDivCdConstants.MONITORING_TERMINAL_USER:
//                // 監視端末の場合
//                // 監視端末種別の判定は同様のパターンになるので実装しないでおく
//                if (MHH.isDebug()) {
//                    MHH.debug("ユーザ区分 統制措置/監視: getUserKbnCd = " + req.getUserKbnCd());
//                }
//
//                //---------------------
//                // SQLパターン2呼び出し
//                //---------------------
//                rtnList = (List) new FilteringInfoBasicSvreMonitorGetDAO().select(conn, filteringInfoSrchBO);
//
//                break;
//
//            case UserDivCdConstants.RESCUE_TERMINAL_USER:
//                // 災害対策用端末の場合(情報表示端末の場合と同様)
//            case UserDivCdConstants.INFO_TERMINAL_USER:
//                // 情報表示端末の場合(お客様監視端末の場合と同様)
//            case UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER:
//                // お客様監視端末の場合
//                if (MHH.isDebug()) {
//                    MHH.debug("ユーザ区分 災害/情報/お客様: getUserKbnCd = " + req.getUserKbnCd());
//                }
//
//                if (eUserInfoBO.getSitenCd() == 0) {
//                    // ブロック支店CDが0(null)の場合
//                    if (MHH.isDebug()) {
//                        MHH.debug("ブロック支店CD null: getSitenCd = " + eUserInfoBO.getSitenCd());
//                    }
//
//                    //---------------------
//                    // SQLパターン4呼び出し
//                    //---------------------
//                    rtnList = (List) new FilteringInfoBasicCustAllScGetDAO().select(conn, filteringInfoSrchBO);
//
//                    break;
//
//                } else {
//                    // ブロック支店CDが0(null)以外の場合
//                    if (MHH.isDebug()) {
//                        MHH.debug("ブロック支店CD null以外: getSitenCd = " + eUserInfoBO.getSitenCd());
//                    }
//
//                    //---------------------
//                    // SQLパターン3呼び出し
//                    //---------------------
//                    rtnList = (List) new FilteringInfoBasicCustScGetDAO().select(conn, filteringInfoSrchBO);
//
//                    break;
//
//            }
//
//            default:
//                throwParameterException(context, req, rslt,
//                                        new Object[] {"ユーザ区分CD",
//                                                      Integer.toString(req.getUserKbnCd())});
//
//        }
//
//        if (MHH.isDebug()) {
//            MHH.debug("FilteringInfoBC.selectKihonGekijin: End ");
//        }
//
//        return rtnList;
//
//    }

    /**
     * <p>[概 要] 基本監視エリア通常時・激甚時振り分け処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクションオブジェクト
     * @param context 共有オブジェクト格納オブジェクト
     * @param req 要求電文オブジェクト格納オブジェクト
     * @param rslt 結果電文オブジェクト格納オブジェクト
     * @param filteringInfoSrchBO フィルタリング情報検索条件格納オブジェクト
     * @param eUserInfoBO ブロック支店CD格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException DBエラーが発生した場合
     * @return フィルタリング情報
     */
    private List selectKihonTsuJyo(BusinessComponentContext context,
                                    DBConnection conn,
                                    GenSttnListReqMsgBO req,
                                    GenSttnListRsltMsgBO rslt,
                                    FilteringInfoSrchBO filteringInfoSrchBO,
                                    EUserInfoBO eUserInfoBO) throws BusinessComponentException,
                                                                     EscapeBusinessComponentException,
                                                                     SQLException {
        if (MHH.isDebug()) {
            MHH.debug("FilteringInfoBC.selectKihonTsuJyo: Start");
        }

        // 戻り値オブジェクト定義
        List rtnList = new ArrayList();

        // ユーザ区分の判定
        switch (req.getUserKbnCd()) {
            case UserDivCdConstants.REGULATION_TERMINAL_USER:
                // 統制措置者端末の場合(監視端末の場合と同様)
            case UserDivCdConstants.MONITORING_TERMINAL_USER:
                // 監視端末の場合
                // 監視端末種別の判定は同様のパターンになるので実装しないでおく
                if (MHH.isDebug()) {
                    MHH.debug("ユーザ区分 統制措置/監視: getUserKbnCd = " + req.getUserKbnCd());
                }

                // ---------------------
                // SQLパターン1呼び出し
                // ---------------------
                rtnList = (List) new FilteringInfoBasicNrmlMonitorGetDAO().select(conn, filteringInfoSrchBO);

                break;

            case UserDivCdConstants.RESCUE_TERMINAL_USER:
                // 災害対策用端末の場合(情報表示端末の場合と同様)
            case UserDivCdConstants.INFO_TERMINAL_USER:
                // 情報表示端末の場合(お客様監視端末の場合と同様)
            case UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER:
                // お客様監視端末の場合
                if (MHH.isDebug()) {
                    MHH.debug("ユーザ区分 災害/情報/お客様: getUserKbnCd = " + req.getUserKbnCd());
                }

                if (eUserInfoBO.getSitenCd() == 0) {
                    // ブロック支店CDが0(null)の場合
                    if (MHH.isDebug()) {
                        MHH.debug("ブロック支店CD null: getSitenCd = " + eUserInfoBO.getSitenCd());
                    }

                    // ---------------------
                    // SQLパターン4呼び出し
                    // ---------------------
                    // CWK2-0225 PT 修正開始
                    // rtnList = (List) new FilteringInfoBasicCustAllScGetDAO().select(conn, filteringInfoSrchBO);
                    rtnList =
                        (List) new FilteringInfoBasicCustAllScGetDAO(req.getUserId()).select(conn, filteringInfoSrchBO);
                    // CWK2-0225 PT 修正終了

                    break;

                } else {
                    // ブロック支店CDが0(null)以外の場合
                    if (MHH.isDebug()) {
                        MHH.debug("ブロック支店CD null以外: getSitenCd = " + eUserInfoBO.getSitenCd());
                    }

                    // ---------------------
                    // SQLパターン3呼び出し
                    // ---------------------
                    // CWK2-0225 PT 修正開始
                    // rtnList = (List) new FilteringInfoBasicCustScGetDAO().select(conn, filteringInfoSrchBO);
                    rtnList =
                        (List) new FilteringInfoBasicCustScGetDAO(req.getUserId()).select(conn, filteringInfoSrchBO);
                    // CWK2-0225 PT 修正終了

                    break;

                }

            default:
                // パラメータ不正時例外処理
                throwParameterException(context, req, rslt,
                                        new Object[] {"ユーザ区分CD",
                                                      Integer.toString(req.getUserKbnCd())});
            }

        if (MHH.isDebug()) {
            MHH.debug("FilteringInfoBC.selectKihonTsuJyo: End");
        }

        return rtnList;

    }

    /**
     * <p>[概 要] 個別監視エリア激甚時振り分け処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0225 PT対応により削除。</p>
     * @param conn DBコネクションオブジェクト
     * @param context 共有オブジェクト格納オブジェクト
     * @param req 要求電文オブジェクト格納オブジェクト
     * @param rslt 結果電文オブジェクト格納オブジェクト
     * @param filteringInfoSrchBO フィルタリング情報検索条件格納オブジェクト
     * @param eUserInfoBO ブロック支店CD格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException DBエラーが発生した場合
     * @return フィルタリング情報
     */
//    private List selectKobetsuGekijin(BusinessComponentContext context,
//                                       DBConnection conn,
//                                       GenSttnListReqMsgBO req,
//                                       GenSttnListRsltMsgBO rslt,
//                                       FilteringInfoSrchBO filteringInfoSrchBO,
//                                       EUserInfoBO eUserInfoBO) throws BusinessComponentException,
//                                                                        EscapeBusinessComponentException,
//                                                                        SQLException {
//
//        if (MHH.isDebug()) {
//            MHH.debug("FilteringInfoBC.selectKobetsuGekijin: Start");
//        }
//
//        // 戻り値オブジェクト定義
//        List rtnList = new ArrayList();
//
//        // ユーザ区分の判定
//        switch (req.getUserKbnCd()) {
//            case UserDivCdConstants.REGULATION_TERMINAL_USER:
//                // 統制措置者端末の場合(監視端末の場合と同様)
//            case UserDivCdConstants.MONITORING_TERMINAL_USER:
//                // 監視端末の場合
//                // 監視端末種別の判定は同様のパターンになるので実装しないでおく
//                if (MHH.isDebug()) {
//                    MHH.debug("ユーザ区分 統制措置/監視: getUserKbnCd = " + req.getUserKbnCd());
//                }
//
//                //---------------------
//                // SQLパターン6呼び出し
//                //---------------------
//                rtnList
//                    = (List) new FilteringInfoSeprtSvreMonitorGetDAO()
//                                                        .select(conn, filteringInfoSrchBO);
//
//                break;
//
//            case UserDivCdConstants.RESCUE_TERMINAL_USER:
//                // 災害対策用端末の場合(情報表示端末の場合と同様)
//            case UserDivCdConstants.INFO_TERMINAL_USER:
//                // 情報表示端末の場合(お客様監視端末の場合と同様)
//            case UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER:
//                // お客様監視端末の場合
//                if (MHH.isDebug()) {
//                    MHH.debug("ユーザ区分 災害/情報/お客様: getUserKbnCd = " + req.getUserKbnCd());
//                }
//
//                // 設定状況CDの判定処理
//                if (isTsKanAllSettei(conn, req)) {
//                    //全設定(設定状況CDが6)なら
//                    if (MHH.isDebug()) {
//                        MHH.debug("設定状況CD 全設定(6)");
//                    }
//
//                    //-----------------------------------------
//                    // SQLパターン8呼び出し
//                    // (仕様書上のSQLパターン7の亜種)呼び出し
//                    //-----------------------------------------
//                    rtnList
//                        = (List) new FilteringInfoSeprtDisastCustSttiGetDAO()
//                                                        .select(conn, filteringInfoSrchBO);
//
//                    break;
//                }
//
//                //-----------------------------------------
//                // SQLパターン7呼び出し
//                //-----------------------------------------
//                rtnList
//                    = (List) new FilteringInfoSeprtDisastCustGetDAO()
//                                                        .select(conn, filteringInfoSrchBO);
//
//                break;
//
//            case UserDivCdConstants.CUSTOMER_USER:
//                // お客様端末の場合
//                if (MHH.isDebug()) {
//                    MHH.debug("ユーザ区分 お客様端末: getUserKbnCd = " + req.getUserKbnCd());
//                }
//
//                // 設定状況CDの判定処理
//                if (isOkKanAllSettei(conn, req)) {
//                    //全設定(設定状況CDが6)なら
//                    if (MHH.isDebug()) {
//                        MHH.debug("設定状況CD 全設定(6)");
//                    }
//
//                    //-----------------------------------------
//                    // SQLパターン10呼び出し
//                    // (仕様書上のSQLパターン8の亜種)呼び出し
//                    //-----------------------------------------
//                    rtnList = (List) new FilteringInfoSeprtCustSttiGetDAO().select(conn, filteringInfoSrchBO);
//
//                    break;
//                }
//
//                //----------------------------------
//                // SQLパターン9呼び出し
//                // (仕様書上のSQLパターン8)
//                //----------------------------------
//                rtnList = (List) new FilteringInfoSeprtCustGetDAO().select(conn, filteringInfoSrchBO);
//
//                break;
//
//            default:
//                throwParameterException(context, req, rslt,
//                                        new Object[] {"ユーザ区分CD",
//                                                      Integer.toString(req.getUserKbnCd())});
//            }
//
//        if (MHH.isDebug()) {
//            MHH.debug("FilteringInfoBC.selectKobetsuGekijin: End");
//        }
//
//        return rtnList;
//
//    }

    /**
     * <p>[概 要] 個別監視エリア通常時・激甚時振り分け処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクションオブジェクト
     * @param context 共有オブジェクト格納オブジェクト
     * @param req 要求電文オブジェクト格納オブジェクト
     * @param rslt 結果電文オブジェクト格納オブジェクト
     * @param filteringInfoSrchBO フィルタリング情報検索条件格納オブジェクト
     * @param eUserInfoBO ブロック支店CD格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException DBエラーが発生した場合
     * @return フィルタリング情報
     */
    private List selectKobetsuTsuJyo(BusinessComponentContext context,
                                      DBConnection conn,
                                      GenSttnListReqMsgBO req,
                                      GenSttnListRsltMsgBO rslt,
                                      FilteringInfoSrchBO filteringInfoSrchBO,
                                      EUserInfoBO eUserInfoBO) throws BusinessComponentException,
                                                                        EscapeBusinessComponentException,
                                                                        SQLException {
        if (MHH.isDebug()) {
            MHH.debug("FilteringInfoBC.selectKobetsuTsuJyo: Start");
        }

        // 戻り値オブジェクト定義
        List rtnList = new ArrayList();

        // ユーザ区分の判定
        switch (req.getUserKbnCd()) {
            case UserDivCdConstants.REGULATION_TERMINAL_USER:
                // 統制措置者端末の場合(監視端末の場合と同様)
            case UserDivCdConstants.MONITORING_TERMINAL_USER:
                // 監視端末の場合
                // 監視端末種別の判定は同様のパターンになるので実装しないでおく
                if (MHH.isDebug()) {
                    MHH.debug("ユーザ区分 統制措置/監視: getUserKbnCd = " + req.getUserKbnCd());
                }

                // ---------------------
                // SQLパターン5呼び出し
                // ---------------------
                rtnList = (List) new FilteringInfoSeprtNrmlMonitorGetDAO().select(conn, filteringInfoSrchBO);

                break;

            case UserDivCdConstants.RESCUE_TERMINAL_USER:
                // 災害対策用端末の場合(情報表示端末の場合と同様)
            case UserDivCdConstants.INFO_TERMINAL_USER:
                // 情報表示端末の場合(お客様監視端末の場合と同様)
            case UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER:
                // お客様監視端末の場合
                if (MHH.isDebug()) {
                    MHH.debug("ユーザ区分 災害/情報/お客様: getUserKbnCd = " + req.getUserKbnCd());
                }

                // 設定状況CDの判定処理
                if (isTsKanAllSettei(conn, req)) {
                    // 全設定(設定状況CDが6)なら
                    if (MHH.isDebug()) {
                        MHH.debug("設定状況CD 全設定(6)");
                    }

                    // -----------------------------------------
                    // SQLパターン8呼び出し
                    // (仕様書上のSQLパターン7の亜種)呼び出し
                    // -----------------------------------------
                    // CWK2-0225 PT 修正開始
                    // rtnList
                    // = (List) new FilteringInfoSeprtDisastCustSttiGetDAO()
                    //                                 .select(conn, filteringInfoSrchBO);
                    rtnList
                        = (List) new FilteringInfoSeprtDisastCustSttiGetDAO(req.getUserId())
                                                        .select(conn, filteringInfoSrchBO);
                    // CWK2-0225 PT 修正終了

                    break;
                }

                // ---------------------
                // SQLパターン7呼び出し
                // ---------------------
                // CWK2-0225 PT 修正開始
                // rtnList = (List) new FilteringInfoSeprtDisastCustGetDAO().select(conn, filteringInfoSrchBO);
                rtnList =
                    (List) new FilteringInfoSeprtDisastCustGetDAO(req.getUserId()).select(conn, filteringInfoSrchBO);
                // CWK2-0225 PT 修正終了

                break;

            case UserDivCdConstants.CUSTOMER_USER:
                // お客様端末の場合
                // お客様端末の場合
                if (MHH.isDebug()) {
                    MHH.debug("ユーザ区分 お客様端末: getUserKbnCd = " + req.getUserKbnCd());
                }

                // 設定状況CDの判定処理
                if (isOkKanAllSettei(conn, req)) {
                    // 全設定(設定状況CDが6)なら
                    if (MHH.isDebug()) {
                        MHH.debug("設定状況CD 全設定(6)");
                    }

                    // -----------------------------------------
                    // SQLパターン10呼び出し
                    // (仕様書上のSQLパターン8の亜種)呼び出し
                    // -----------------------------------------
                    // CWK2-0225 PT 修正開始
                    // rtnList
                    //     = (List) new FilteringInfoSeprtCustSttiGetDAO()
                    //                                 .select(conn, filteringInfoSrchBO);
                    rtnList
                        = (List) new FilteringInfoSeprtCustSttiGetDAO(req.getUserId())
                                                        .select(conn, filteringInfoSrchBO);
                    // CWK2-0225 PT 修正終了

                    break;
                }

                // ---------------------------
                // SQLパターン9呼び出し
                // (仕様書上のSQLパターン8)
                // ---------------------------
                // CWK2-0225 PT 修正開始
                // rtnList
                //     = (List) new FilteringInfoSeprtCustGetDAO().select(conn, filteringInfoSrchBO);
                rtnList
                    = (List) new FilteringInfoSeprtCustGetDAO(req.getUserId()).select(conn, filteringInfoSrchBO);
                // CWK2-0225 PT 修正終了

                break;

            default:
                // パラメータ不正時例外処理
                throwParameterException(context, req, rslt,
                                        new Object[] {"ユーザ区分CD",
                                                        Integer.toString(req.getUserKbnCd())});

        }

        if (MHH.isDebug()) {
            MHH.debug("FilteringInfoBC.selectKobetsuTsuJyo: End");
        }

        return rtnList;

    }

    /**
     * <p>[概 要] 設定状況判定処理です。</p>
     * <p>[詳 細] 対象設定用監視資産設備管理会社Enの設定状況CDが個別設定かを判定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクションオブジェクト
     * @param req 要求電文オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException DBエラーが発生した場合
     * @return 全設定の場合:true 全設定以外の場合:false
     */
    private boolean isTsKanAllSettei(DBConnection conn, GenSttnListReqMsgBO req)
                                                throws BusinessComponentException,
                                                        EscapeBusinessComponentException,
                                                        SQLException {

        if (MHH.isDebug()) {
            MHH.debug("FilteringInfoBC.isTsKanAllSettei: Start");
        }

        // 設定状況CD確認処理
        SetteiCdSrchBO setteiCdSrchBO = new SetteiCdSrchBO();
        // CWK2-0225 PT 削除行
        // setteiCdSrchBO.setUserId(req.getUserId());      // ユーザID設定
        setteiCdSrchBO.setTermId(req.getTermId());      // 端末管理ID設定
        setteiCdSrchBO.setUserKbnCd(req.getUserKbnCd());      // ユーザ区分CD設定
        // 設定状況CD取得処理呼び出し
        // CWK2-0225 PT 修正行
        // List wkList = (List) new ETsKanSisnGetDAO().select(conn, setteiCdSrchBO);
        List wkList = (List) new ETsKanSisnGetDAO(req.getUserId()).select(conn, setteiCdSrchBO);

        if (((SetteiCdBO) wkList.get(0)).getCountSetteiCd() > 0) {
            return true;
        }

        if (MHH.isDebug()) {
            MHH.debug("FilteringInfoBC.isTsKanAllSettei: End");
        }

        return false;

    }

    /**
     * <p>[概 要] 設定状況判定処理です。</p>
     * <p>[詳 細] お客様用監視資産設備管理会社Enの設定状況CDが個別設定かを判定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクションオブジェクト
     * @param req 要求電文オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException DBエラーが発生した場合
     * @return 全設定の場合:true 全設定以外の場合:false
     */
    private boolean isOkKanAllSettei(DBConnection conn, GenSttnListReqMsgBO req)
                                                throws BusinessComponentException,
                                                        EscapeBusinessComponentException,
                                                        SQLException {

        if (MHH.isDebug()) {
            MHH.debug("FilteringInfoBC.isOkKanAllSettei: Start");
        }

        // 設定状況CD確認処理
        SetteiCdSrchBO setteiCdSrchBO = new SetteiCdSrchBO();
        setteiCdSrchBO.setTermId(req.getTermId());      // 端末管理ID設定
        // 設定状況CD取得処理呼び出し
        // CWK2-0225 PT 修正行
        // List wkList = (List) new EOkKanSetSisnGetDAO().select(conn, setteiCdSrchBO);
        List wkList = (List) new EOkKanSetSisnGetDAO(req.getUserId()).select(conn, setteiCdSrchBO);

        if (((SetteiCdBO) wkList.get(0)).getCountSetteiCd() > 0) {
            return true;
        }

        if (MHH.isDebug()) {
            MHH.debug("FilteringInfoBC.isOkKanAllSettei: End");
        }

        return false;
    }

    /**
     * <p>[概 要] 取得結果単一化処理です。</p>
     * <p>[詳 細] 取得結果を単一化し、それぞれのキーで昇順にソートします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param filteringInfoList フィルタリング情報取得結果格納オブジェクト
     * @throws Exception エラーが発生した場合
     * @return 単一化されそれぞれのツリーマップに格納された取得結果
     */
    private TreeMap[] simplifyResult(List filteringInfoList) throws Exception {

        if (MHH.isDebug()) {
            MHH.debug("FilteringInfoBC.simplifyResult: Start ");
        }

        // --------------------------------------------
        // 取得結果を単一化し、キー順に並び替える処理
        // --------------------------------------------
        // ワーク用BO定義
        FilteringInfoBO     wkBO;           // フィルタリング情報BO
        SitenListBO         wkSitenBO;      // ブロック支店情報BO
        PreregiListBO       wkPreregiBO;    // 県域支店情報BO
        ServcntListBO       wkScBO;         // サービスセンタ情報BO
        BilListBO           wkBillBO;       // ビル情報BO
        BilAsstManageCoListBO   wkBillManBO;  // ビル資産管理会社情報BO
        EquipAsstManageCoListBO wkEquipManBO; // 設備資産管理会社情報BO

        // ワーク用ツリーマップ定義
        TreeMap sitenTm     = new TreeMap();    // ブロック支店マップ
        TreeMap preregiTm   = new TreeMap();    // 県域支店マップ
        TreeMap scTm        = new TreeMap();    // サービスセンタマップ
        TreeMap billTm      = new TreeMap(new BillListComparator());    // ビルマップ
        TreeMap billManTm   = new TreeMap();    // ビル資産管理会社マップ
        TreeMap equipManTm  = new TreeMap();    // 設備資産管理会社マップ

        for (Iterator it = filteringInfoList.iterator(); it.hasNext();) {

            wkBO = (FilteringInfoBO) it.next();     // DB問い合わせ取得結果のフィルタリング情報

            // ブロック支店情報処理
            wkSitenBO = new SitenListBO();
            wkSitenBO.setSitenCd(wkBO.getSitenCd());    // ブロック支店CD
            wkSitenBO.setSitenNm(wkBO.getSitenNm());    // ブロック支店名称

            // ブロック支店CDをキーにしてツリーマップに格納
            if (wkSitenBO.getSitenCd() != 0) {
                // nullでなければ格納する
                sitenTm.put(new Integer(wkSitenBO.getSitenCd()), wkSitenBO);
            }

            // 県域支店情報処理
            wkPreregiBO = new PreregiListBO();
            wkPreregiBO.setSitenCd(wkBO.getSitenCd());  // ブロック支店CD
            wkPreregiBO.setEigyoCd(wkBO.getEigyoCd());  // 県域支店Cd
            wkPreregiBO.setEigyoNm(wkBO.getEigyoNm());  // 県域支店名称

            // 県域支店CDをキーにしてツリーマップに格納
            if (wkPreregiBO.getEigyoCd() != 0) {
                // nullでなければ格納する
                preregiTm.put(new Integer(wkPreregiBO.getEigyoCd()), wkPreregiBO);
            }

            // サービスセンタ情報処理
            wkScBO = new ServcntListBO();
            wkScBO.setSitenCd(wkBO.getSitenCd());   // ブロック支店CD
            wkScBO.setEigyoCd(wkBO.getEigyoCd());   // 県域支店CD
            wkScBO.setScCd(wkBO.getScCd());         // サービスセンタCD
            wkScBO.setScNm(wkBO.getScNm());         // サービスセンタ名称

            // サービスセンタCDをキーにしてツリーマップに格納
            if (wkScBO.getScCd() != 0) {
                // nullでなければ格納する
                scTm.put(new Integer(wkScBO.getScCd()), wkScBO);
            }

            // ビル情報処理
            wkBillBO = new BilListBO();
            wkBillBO.setSitenCd(wkBO.getSitenCd()); // ブロック支店CD
            wkBillBO.setEigyoCd(wkBO.getEigyoCd()); // 県域支店CD
            wkBillBO.setScCd(wkBO.getScCd());       // サービスセンタCD
            wkBillBO.setBillId(wkBO.getBillId());   // ビルID
            wkBillBO.setBillNm(wkBO.getBillNm());   // ビル名称
            wkBillBO.setBillKnm(wkBO.getBillKnm());   // ビル読み仮名

            // コンパレータの実装をキーにしてツリーマップに格納
            if (wkBillBO.getBillId() != null) {
                // nullでなければ格納する
                billTm.put(wkBillBO, wkBillBO);
            }

            // ビル資産管理会社情報処理
            wkBillManBO = new BilAsstManageCoListBO();
            wkBillManBO.setSisnkaiCd(wkBO.getBillSisnkaiCd());  // ビル資産管理会社CD
            wkBillManBO.setSisnkaiNm(wkBO.getBillSisnkaiNm());  // ビル資産管理会社名称

            // ビル資産管理会社CDをキーにしてツリーマップに格納
            if (wkBillManBO.getSisnkaiCd() != 0) {
                // nullでなければ格納する
                billManTm.put(new Integer(wkBillManBO.getSisnkaiCd()), wkBillManBO);
            }

            // 設備資産管理会社情報処理
            wkEquipManBO = new EquipAsstManageCoListBO();
            wkEquipManBO.setSisnkaiCd(wkBO.getEquipSisnkaiCd());    // 設備資産管理会社CD
            wkEquipManBO.setSisnkaiNm(wkBO.getEquipSisnkaiNm());    // 設備資産管理会社名称

            // 設備資産管理会社CDをキーにしてツリーマップに格納
            if (wkEquipManBO.getSisnkaiCd() != 0) {
                // nullでなければ格納する
                equipManTm.put(new Integer(wkEquipManBO.getSisnkaiCd()), wkEquipManBO);
            }

        }

        if (MHH.isDebug()) {
            MHH.debug("FilteringInfoBC.simplifyResult: End ");
        }

        return new TreeMap[] {sitenTm, preregiTm, scTm, billTm, billManTm, equipManTm};

    }

    /**
     * <p>[概 要] フィルタリング情報作成処理です。</p>
     * <p>[詳 細] フィルタリング情報作成の実行を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0225 PT対応により追加。</p>
     * @param conn DBコネクションオブジェクト
     * @param context 共有オブジェクト格納オブジェクト
     * @param req 要求電文オブジェクト格納オブジェクト
     * @param rslt 結果電文オブジェクト格納オブジェクト
     * @param filteringInfoSrchBO フィルタリング情報検索条件格納オブジェクト
     * @param eTermInfoBO 端末管理情報格納オブジェクト
     * @param eUserInfoBO ブロック支店CD格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException DBエラーが発生した場合
     * @return 単一化されそれぞれのツリーマップを格納したリスト
     */
    private List makeFilterInfo(BusinessComponentContext context,
                                DBConnection conn,
                                GenSttnListReqMsgBO req,
                                GenSttnListRsltMsgBO rslt,
                                FilteringInfoSrchBO filteringInfoSrchBO,
                                ETermInfoBO eTermInfoBO,
                                EUserInfoBO eUserInfoBO) throws BusinessComponentException,
                                                                 EscapeBusinessComponentException,
                                                                 SQLException {
        if (MHH.isDebug()) {
            MHH.debug("FilteringInfoBC.makeFilterInfo: Start ");
        }


        List filteringInfoList = new ArrayList();   // フィルタリング情報結果格納変数

        if (eTermInfoBO.getKansiFlg() == KansiFlagConstants.BASIC) {
            // 個別監視フラグが基本の場合
            if (MHH.isDebug()) {
                MHH.debug("個別監視フラグ 基本: getKansiFlg = " + eTermInfoBO.getKansiFlg());
            }
            filteringInfoList = selectKihonTsuJyo(context,
                                                  conn,
                                                  req,
                                                  rslt,
                                                  filteringInfoSrchBO,
                                                  eUserInfoBO);

        } else if (eTermInfoBO.getKansiFlg() == KansiFlagConstants.INDIVIDUAL) {
            // 個別監視フラグが個別の場合
            if (MHH.isDebug()) {
                MHH.debug("個別監視フラグ 個別: getKansiFlg = " + eTermInfoBO.getKansiFlg());
            }
            filteringInfoList = selectKobetsuTsuJyo(context,
                                                    conn,
                                                    req,
                                                    rslt,
                                                    filteringInfoSrchBO,
                                                    eUserInfoBO);

        } else {
            // 個別監視フラグが条件に該当しなかった場合、例外
            if (MHH.isDebug()) {
                MHH.debug("個別監視フラグ 例外: getKansiFlg = " + eTermInfoBO.getKansiFlg());
            }
            throwDBConsistencyException(context, req, rslt,
                    new Object[] {"個別監視フラグ",
                                   Integer.toString(eTermInfoBO.getKansiFlg()),
                                  "端末管理En"});
        }

        if (MHH.isDebug()) {
            MHH.debug("FilteringInfoBC.makeFilterInfo: End ");
        }

        return filteringInfoList;

    }

    /**
     * <p>[概 要] 東パターン振り分け処理です。</p>
     * <p>[詳 細] 東の場合の処理分岐ロジックを行います。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0225 PT対応により削除。</p>
     * @param conn DBコネクションオブジェクト
     * @param context 共有オブジェクト格納オブジェクト
     * @param req 要求電文オブジェクト格納オブジェクト
     * @param rslt 結果電文オブジェクト格納オブジェクト
     * @param filteringInfoSrchBO フィルタリング情報検索条件格納オブジェクト
     * @param eTermInfoBO 端末管理情報格納オブジェクト
     * @param eUserInfoBO ブロック支店CD格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException DBエラーが発生した場合
     * @return 単一化されそれぞれのツリーマップに格納された取得結果
     */
//    private List doEastProcess(BusinessComponentContext context,
//                                DBConnection conn,
//                                GenSttnListReqMsgBO req,
//                                GenSttnListRsltMsgBO rslt,
//                                FilteringInfoSrchBO filteringInfoSrchBO,
//                                ETermInfoBO eTermInfoBO,
//                                EUserInfoBO eUserInfoBO) throws BusinessComponentException,
//                                                                 EscapeBusinessComponentException,
//                                                                 SQLException {
//        if (MHH.isDebug()) {
//            MHH.debug("FilteringInfoBC.doEastProcess: Start ");
//        }
//
//
//        List filteringInfoList = new ArrayList();   // フィルタリング情報結果格納変数
//
//        if (eTermInfoBO.getKansiFlg() == KansiFlagConstants.BASIC) {
//            // 個別監視フラグが基本の場合
//            if (MHH.isDebug()) {
//                MHH.debug("個別監視フラグ 基本: getKansiFlg = " + eTermInfoBO.getKansiFlg());
//            }
//
//            if (req.getEastSvreFlag() == GekijinFlgConstants.SEVERE_OPERATION) {
//                // 東激甚フラグが激甚運用中の場合
//                if (MHH.isDebug()) {
//                    MHH.debug("東激甚フラグ 激甚: getEastSvreFlag = " + req.getEastSvreFlag());
//                }
//
//                filteringInfoList = selectKihonGekijin(context,
//                                                       conn,
//                                                       req,
//                                                       rslt,
//                                                       filteringInfoSrchBO,
//                                                       eUserInfoBO);
//
//            } else {
//                // 激甚フラグが激甚運用中以外の場合
//                // (激甚以外の状態は全て通常運用として扱う、データが取れれば正常として扱う、
//                //  取れなければDBエラーなどでクライアントに返るだけ)
//                if (MHH.isDebug()) {
//                    MHH.debug("東激甚フラグ 激甚以外: getEastSvreFlag = " + req.getEastSvreFlag());
//                }
//
//                filteringInfoList = selectKihonTsuJyo(context,
//                                                      conn,
//                                                      req,
//                                                      rslt,
//                                                      filteringInfoSrchBO,
//                                                      eUserInfoBO);
//            }
//
//        } else if (eTermInfoBO.getKansiFlg() == KansiFlagConstants.INDIVIDUAL) {
//            // 個別監視フラグが個別の場合
//            if (MHH.isDebug()) {
//                MHH.debug("個別監視フラグ 個別: getKansiFlg = " + eTermInfoBO.getKansiFlg());
//            }
//
//            if (req.getEastSvreFlag() == GekijinFlgConstants.SEVERE_OPERATION) {
//                // 東激甚フラグが激甚運用中の場合
//                if (MHH.isDebug()) {
//                    MHH.debug("東激甚フラグ 激甚: getEastSvreFlag = " + req.getEastSvreFlag());
//                }
//
//                filteringInfoList = selectKobetsuGekijin(context,
//                                                         conn,
//                                                         req,
//                                                         rslt,
//                                                         filteringInfoSrchBO,
//                                                         eUserInfoBO);
//
//            } else {
//                // 激甚フラグが激甚運用中以外の場合
//                // (激甚以外の状態は全て通常運用として扱う、データが取れれば正常として扱う、
//                //  取れなければDBエラーなどでクライアントに返るだけ)
//                if (MHH.isDebug()) {
//                    MHH.debug("東激甚フラグ 激甚以外: getEastSvreFlag = " + req.getEastSvreFlag());
//                }
//
//                filteringInfoList = selectKobetsuTsuJyo(context,
//                                                        conn,
//                                                        req,
//                                                        rslt,
//                                                        filteringInfoSrchBO,
//                                                        eUserInfoBO);
//
//            }
//
//        } else {
//            // 個別監視フラグが条件に該当しなかった場合、例外
//            if (MHH.isDebug()) {
//                MHH.debug("個別監視フラグ 例外: getKansiFlg = " + eTermInfoBO.getKansiFlg());
//            }
//            throwDBConsistencyException(context, req, rslt,
//                    new Object[] {"個別監視フラグ",
//                                   Integer.toString(eTermInfoBO.getKansiFlg()),
//                                  "端末管理En"});
//        }
//
//        if (MHH.isDebug()) {
//            MHH.debug("FilteringInfoBC.doEastProcess: End ");
//        }
//
//        return filteringInfoList;
//
//    }
//

    /**
     * <p>[概 要] 西パターン振り分け処理です。</p>
     * <p>[詳 細] 西の場合の処理分岐ロジックを行います。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0225 PT対応により削除。</p>
     * @param conn DBコネクションオブジェクト
     * @param context 共有オブジェクト格納オブジェクト
     * @param req 要求電文オブジェクト格納オブジェクト
     * @param rslt 結果電文オブジェクト格納オブジェクト
     * @param filteringInfoSrchBO フィルタリング情報検索条件格納オブジェクト
     * @param eTermInfoBO 端末管理情報格納オブジェクト
     * @param eUserInfoBO ブロック支店CD格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException DBエラーが発生した場合
     * @return 単一化されそれぞれのツリーマップに格納された取得結果
     */
//    private List doWestProcess(BusinessComponentContext context,
//                                DBConnection conn,
//                                GenSttnListReqMsgBO req,
//                                GenSttnListRsltMsgBO rslt,
//                                FilteringInfoSrchBO filteringInfoSrchBO,
//                                ETermInfoBO eTermInfoBO,
//                                EUserInfoBO eUserInfoBO) throws BusinessComponentException,
//                                                                 EscapeBusinessComponentException,
//                                                                 SQLException {
//
//        if (MHH.isDebug()) {
//            MHH.debug("FilteringInfoBC.doWestProcess: Start ");
//        }
//
//        List filteringInfoList = new ArrayList();   // フィルタリング情報結果格納変数
//
//        if (eTermInfoBO.getKansiFlg() == KansiFlagConstants.BASIC) {
//            // 個別監視フラグが基本の場合
//            if (MHH.isDebug()) {
//                MHH.debug("個別監視フラグ 基本: getKansiFlg = " + eTermInfoBO.getKansiFlg());
//            }
//
//            if (req.getWestSvreFlag() == GekijinFlgConstants.SEVERE_OPERATION) {
//                // 西激甚フラグが激甚運用中の場合
//                if (MHH.isDebug()) {
//                    MHH.debug("西激甚フラグ 激甚: getWestSvreFlag = " + req.getWestSvreFlag());
//                }
//
//                filteringInfoList = selectKihonGekijin(context,
//                                                       conn,
//                                                       req,
//                                                       rslt,
//                                                       filteringInfoSrchBO,
//                                                       eUserInfoBO);
//
//            } else {
//                // 激甚フラグが激甚運用中以外の場合
//                // (激甚以外の状態は全て通常運用として扱う、データが取れれば正常として扱う、
//                //  取れなければDBエラーなどでクライアントに返るだけ)
//                if (MHH.isDebug()) {
//                    MHH.debug("西激甚フラグ 激甚以外: getWestSvreFlag = " + req.getWestSvreFlag());
//                }
//
//                filteringInfoList = selectKihonTsuJyo(context,
//                                                      conn,
//                                                      req,
//                                                      rslt,
//                                                      filteringInfoSrchBO,
//                                                      eUserInfoBO);
//            }
//
//        } else if (eTermInfoBO.getKansiFlg() == KansiFlagConstants.INDIVIDUAL) {
//            // 個別監視フラグが個別の場合
//            if (MHH.isDebug()) {
//                MHH.debug("個別監視フラグ 個別: getKansiFlg = " + eTermInfoBO.getKansiFlg());
//            }
//
//            if (req.getWestSvreFlag() == GekijinFlgConstants.SEVERE_OPERATION) {
//                // 西激甚フラグが激甚運用中の場合
//                if (MHH.isDebug()) {
//                    MHH.debug("西激甚フラグ 激甚: getWestSvreFlag = " + req.getWestSvreFlag());
//                }
//
//                filteringInfoList = selectKobetsuGekijin(context,
//                                                         conn,
//                                                         req,
//                                                         rslt,
//                                                         filteringInfoSrchBO,
//                                                         eUserInfoBO);
//
//            } else {
//                // 激甚フラグが激甚運用中以外の場合
//                // (激甚以外の状態は全て通常運用として扱う、データが取れれば正常として扱う、
//                //  取れなければDBエラーなどでクライアントに返るだけ)
//                if (MHH.isDebug()) {
//                    MHH.debug("西激甚フラグ 激甚以外: getWestSvreFlag = " + req.getWestSvreFlag());
//                }
//
//                filteringInfoList = selectKobetsuTsuJyo(context,
//                                                        conn,
//                                                        req,
//                                                        rslt,
//                                                        filteringInfoSrchBO,
//                                                        eUserInfoBO);
//
//            }
//
//        } else {
//            // 条件に該当しなかった場合、例外
//            if (MHH.isDebug()) {
//                MHH.debug("個別監視フラグ 例外: getKansiFlg = " + eTermInfoBO.getKansiFlg());
//            }
//
//            throwDBConsistencyException(context, req, rslt,
//                       new Object[] {"個別監視フラグ",
//                                      Integer.toString(eTermInfoBO.getKansiFlg()),
//                                     "端末管理En"});
//        }
//
//        if (MHH.isDebug()) {
//            MHH.debug("FilteringInfoBC.doWestProcess: End ");
//        }
//
//        return filteringInfoList;
//
//    }

    /**
     * <p>[概 要] データ非存在時例外処理です。</p>
     * <p>[詳 細] データが存在しなかった場合のログ出力、エラー電文生成、例外構築を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param req 要求電文オブジェクト格納オブジェクト
     * @param rslt 結果電文オブジェクト格納オブジェクト
     * @param parms ログメッセージ出力引数
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void throwNoDataException(BusinessComponentContext context,
                                        GenSttnListReqMsgBO req,
                                        GenSttnListRsltMsgBO rslt,
                                        Object[] parms) throws EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("FilteringInfoBC.throwNoDataException: Start ");
        }

        // ログ出力
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(NODATA_ERROR_LOG);
        logHelper.setMessageValues(parms);
        logHelper.writeLog();

        // エラー情報を結果電文へ格納
        rslt.setDialogMessageId(NODATA_ERROR);
        rslt.setDialogMessage(MessageHandlerUtil.getMessage(NODATA_ERROR));
        rslt.setProcessResult(ProcessResultConstants.ERROR);

        // 結果電文をコンポーネントコンテキストに格納
        context.put(ICsMessage.RESPONSE_MESSAGE_KEY, rslt);

        if (MHH.isDebug()) {
            MHH.debug("FilteringInfoBC.throwNoDataException: End ");
        }

        throw new EscapeBusinessComponentException();

    }

    /**
     * <p>[概 要] DB不整合時例外処理です。</p>
     * <p>[詳 細] DBの整合性がとれていない場合のログ出力、エラー電文生成、例外構築を行います。</p>
     * <p>[備 考] クライアントにはシステム異常のエラーとしてメッセージを返します。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param req 要求電文オブジェクト格納オブジェクト
     * @param rslt 結果電文オブジェクト格納オブジェクト
     * @param parms ログメッセージ出力引数
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void throwDBConsistencyException(BusinessComponentContext context,
                                               GenSttnListReqMsgBO req,
                                               GenSttnListRsltMsgBO rslt,
                                               Object[] parms) throws EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("FilteringInfoBC.throwDBConsistencyException: Start ");
        }

        // ログ出力
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(DB_CONSIS_ERROR_LOG);
        logHelper.setMessageValues(parms);
        logHelper.writeLog();

        // エラー情報を結果電文へ格納
        rslt.setDialogMessageId(SYSTEM_ERROR);
        rslt.setDialogMessage(MessageHandlerUtil.getMessage(SYSTEM_ERROR));
        rslt.setProcessResult(ProcessResultConstants.ERROR);

        // 結果電文をコンポーネントコンテキストに格納
        context.put(ICsMessage.RESPONSE_MESSAGE_KEY, rslt);

        if (MHH.isDebug()) {
            MHH.debug("FilteringInfoBC.throwDBConsistencyException: End ");
        }

        throw new EscapeBusinessComponentException();

    }

    /**
     * <p>[概 要] 取得結果が存在しなかった場合でかつ、東西２アクセス時例外処理です。</p>
     * <p>[詳 細] DBの整合性がとれていない場合の警告ログ出力、全国端末で該当データ無し電文生成、例外構築を行います。</p>
     * <p>[備 考] クライアントには該当データ無しのエラーとしてメッセージを返します。</p>
     * <p>[履 歴] CWK2-0225 PT対応により追加。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param req 要求電文オブジェクト格納オブジェクト
     * @param rslt 結果電文オブジェクト格納オブジェクト
     * @param parms ログメッセージ出力引数
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void throwNoDataWarning(BusinessComponentContext context,
                                               GenSttnListReqMsgBO req,
                                               GenSttnListRsltMsgBO rslt,
                                               Object[] parms) throws EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("FilteringInfoBC.throwNoDataWarning: Start ");
        }

        // 警告ログ出力
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(NODATA_ERROR_LOG);
        logHelper.setMessageValues(parms);
        logHelper.writeLog();

        // エラー情報を結果電文へ格納
        rslt.setDialogMessageId(NODATA_ERROR);
        rslt.setDialogMessage(MessageHandlerUtil.getMessage(NODATA_ERROR));
        // 処理結果として全国端末で該当データ無し
        rslt.setProcessResult(MonitoringProcessResultConstants.ALL_TERM_NO_DATA_FOUND);

        // 結果電文をコンポーネントコンテキストに格納
        context.put(ICsMessage.RESPONSE_MESSAGE_KEY, rslt);

        if (MHH.isDebug()) {
            MHH.debug("FilteringInfoBC.throwNoDataWarning: End ");
        }

        throw new EscapeBusinessComponentException();

    }

    /**
     * <p>[概 要] パラメータ不正時例外処理です。</p>
     * <p>[詳 細] 電文のパラメータが不正だった場合のログ出力、エラー電文生成、例外構築を行います。</p>
     * <p>[備 考] クライアントにはシステム異常のエラーとしてメッセージを返します。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param req 要求電文オブジェクト格納オブジェクト
     * @param rslt 結果電文オブジェクト格納オブジェクト
     * @param parms ログメッセージ出力引数
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void throwParameterException(BusinessComponentContext context,
                                        GenSttnListReqMsgBO req,
                                        GenSttnListRsltMsgBO rslt,
                                        Object[] parms) throws EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("FilteringInfoBC.throwParameterException: Start ");
        }

        // ログ出力
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(PARAM_ERROR);
        logHelper.setMessageValues(parms);
        logHelper.writeLog();

        // エラー情報を結果電文へ格納
        rslt.setDialogMessageId(MESSAGE_ERROR);
        rslt.setDialogMessage(MessageHandlerUtil.getMessage(MESSAGE_ERROR));
        rslt.setProcessResult(ProcessResultConstants.ERROR);

        // 結果電文をコンポーネントコンテキストに格納
        context.put(ICsMessage.RESPONSE_MESSAGE_KEY, rslt);

        if (MHH.isDebug()) {
            MHH.debug("FilteringInfoBC.throwParameterException: End ");
        }

        throw new EscapeBusinessComponentException();

    }

    /**
     * <p>[概 要] DBから取得したビル情報の並べ替えを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] ビル情報を格納するツリーマップで使用するコンパレータです。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 大畑 康一
     */
    private class BillListComparator implements Comparator {

        /**
         * <p>[概 要] 順序付けのために2つのBilListBOを比較します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param o1 比較対象の最初のオブジェクト
         * @param o2 比較対象の2番目のオブジェクト
         * @return 比較結果
         */
        public int compare(Object o1, Object o2) {
            BilListBO bo1 = (BilListBO) o1;
            BilListBO bo2 = (BilListBO) o2;
            // ビル読み仮名で比較(null値の場合は、空文字に変換し比較)
            int result = StringUtil.toEmptyString(bo1.getBillKnm()).compareTo(
                    StringUtil.toEmptyString(bo2.getBillKnm()));
            if (result == 0) {
                // ビル読み仮名が同じ場合、ビルIDで比較
                result = bo1.getBillId().compareTo(bo2.getBillId());
            }

            return result;
        }

    }

}

/*
 * $Log: FilteringInfoBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

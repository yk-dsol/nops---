package jp.co.ntt_f.ops.operation.bizcomponent.eventhistory.eventhistorysrch.eventhistorysrch;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.AbstractLogHelper;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.common.bizcomponent.monitorcooperdat.SComBillDataBO;
import jp.co.ntt_f.ops.common.bizcomponent.monitorcooperdat.SComBillDataDAO;
import jp.co.ntt_f.ops.common.bizcomponent.monitorcooperdat.SComMonitoringAreaBC;
import jp.co.ntt_f.ops.common.bizcomponent.monitorcooperdat.SComMonitoringAreaBO;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComDBAccessBO;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComDBAccessDAO;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.KansiFlagConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.TaiouSotiSbtCdConstants;
// CWK2-0059MA 削除行
//import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.message.cs.common.SComMonitorCooperDataBO;
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchReqBO;
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchResBO;
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchTeisuuBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandler;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] イベント履歴検索設定用コンボボックス表示処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/11 CWK2-0247SI4 対応。
 *            2006/05/22 CWK2-0109SP  対応。
 *            2006/06/13 CWK2-0153FC  対応。
 *            2006/07/31 CWK2-0059MA  対応。
 *            2006/09/11 CWK2-0092FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 俊輝 初版
 * @author 2006/05/11 山口 優 CWK2-0247SI4 監視区域情報取得時のバグ改修
 * @author 2006/05/22 山口 優 CWK2-0109SP  画面表示件数閾値対応
 * @author 2006/06/13 山口 優 CWK2-0153FC  コンボリスト作成時バグ対応
 * @author 2006/07/31 山口 優 CWK2-0059MA  5000件随時読込み対応
 * @author 2006/09/11 山口 優 CWK2-0092FC2 対応
 */
public class EventHistorySrchCmbBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EventHistorySrchCmbBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(EventHistorySrchCmbBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "イベント履歴検索設定用コンボボックス表示処理";

    /**
     * ヒント句です。
     */
    private static final String HINT_SEL = DBUtil.createSelHint("", "EventHistorySrchCmbBC");

    // CWK2-0059MA 削除開始
//    // CWK2-0109SP 追加開始
//    /**
//     * 汎用コードマスタ取得失敗時のメッセージIDです。
//     */
//    private static final String MULTIPURP_CODE_ERROR_MSG = "LZ00120";
//    // CWK2-0109SP 追加終了
    // CWK2-0059MA 削除終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public EventHistorySrchCmbBC(BusinessComponentContext context) {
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

        // 要求電文の取得
        EventHistorySrchReqBO req = (EventHistorySrchReqBO) context
                .get(ICsMessage.REQUEST_MESSAGE_KEY);

        // レスポンスBO
        EventHistorySrchResBO res = new EventHistorySrchResBO(req);
        try {
            // コネクションの取得をします。
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // 検索種別
            int initFlg = req.getInitFlg();
            String srchType = req.getSrchType();
            String sitenFlg = srchType.substring(0, 1);
            String eigyoFlg = srchType.substring(1, 2);
            String scFlg    = srchType.substring(2, 3);
            String billFlg  = srchType.substring(3, 4);
            String floorFlg = srchType.substring(4, 5);
            String equipFlg = srchType.substring(5, 6);
            String sisanFlg = srchType.substring(6, 7);
            String sijmsFlg = srchType.substring(7, 8);
            String sotiGnFlg = srchType.substring(8, 9);

            // 監視区域情報BOを生成します。
            SComMonitoringAreaBO areaBO = new SComMonitoringAreaBO(req);
            // 個別監視フラグ
            areaBO.setKansiFlg(KansiFlagConstants.BASIC);
            // 激甚状態フラグ
            areaBO.setGekijinFlg(req.getGekijinFlg());
            // ブロック支店存在フラグ
            areaBO.setSitenFlg(req.getSitenFlg());

            // 全国フラグの設定
            areaBO.setAllOpcFlg(req.getAllAreasClient());

            // 現用でないデータ検索フラグの設定
            areaBO.setInvalidDataGetFlg(true);

            // エリア情報をセット
            areaBO.setSitenCd(req.getSitenCd());
            areaBO.setEigyoCd(req.getEigyoCd());
            areaBO.setScCd(req.getScCd());
            SComMonitoringAreaBO areaResBO = null;

            if (!sitenFlg.equals(EventHistorySrchReqBO.SEARCH_TYPE_0)
                    || !eigyoFlg.equals(EventHistorySrchReqBO.SEARCH_TYPE_0)
                    || !scFlg.equals(EventHistorySrchReqBO.SEARCH_TYPE_0)) {
                context.put(ICsMessage.REQUEST_MESSAGE_KEY, areaBO);
                SComMonitoringAreaBC co = new SComMonitoringAreaBC(context);
                co.action();

                // 結果電文をコンポーネントコンテキストに格納
                areaResBO = (SComMonitoringAreaBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
            }

            if (areaResBO != null) {
                // エリア情報の取得
                if (!sitenFlg.equals(EventHistorySrchReqBO.SEARCH_TYPE_0)) {
                    setSitenList(res, areaResBO.getSitenList());
                    // コンボボックスの検索数が１件の場合
                    if (res.getAreaResultList() != null && res.getAreaResultList().size() == 1) {
                        eigyoFlg = EventHistorySrchReqBO.SEARCH_TYPE_1;
                        // CWK2-0247SI4 追加開始
                        req.setSitenCd(Integer.parseInt(
                            ((HashMap)res.getAreaResultList().get(0)).get(EventHistorySrchResBO.SITEN_CD).toString()));
                        // CWK2-0247SI4 追加終了
                    }
                }

                // 県域情報の取得
                if (!eigyoFlg.equals(EventHistorySrchReqBO.SEARCH_TYPE_0)) {
                    setEigyoCdList(res, areaResBO.getEigyoList());
                    // コンボボックスの検索数が１件の場合
                    if (res.getPreRegResultList() != null && res.getPreRegResultList().size() == 1) {
                        scFlg = EventHistorySrchReqBO.SEARCH_TYPE_1;
                        // CWK2-0247SI4 追加開始
                        req.setEigyoCd(Integer.parseInt(((HashMap)res.getPreRegResultList().get(0))
                                .get(EventHistorySrchResBO.EIGYO_CD).toString()));
                        // CWK2-0247SI4 追加終了
                    }
                }
                // サービスセンタの取得
                if (!scFlg.equals(EventHistorySrchReqBO.SEARCH_TYPE_0)) {
                    setServCntInfoList(res, areaResBO.getScList());
                    // コンボボックスの検索数が１件の場合
                    if (res.getServCntResultList() != null && res.getServCntResultList().size() == 1) {
                        billFlg = EventHistorySrchReqBO.SEARCH_TYPE_1;
                        req.setScCd(Integer.parseInt(
                            ((HashMap)res.getServCntResultList().get(0)).get(EventHistorySrchResBO.SC_CD).toString()));
                    }
                }
            }

            // ビルリストの取得
            if (!billFlg.equals(EventHistorySrchReqBO.SEARCH_TYPE_0)) {
                // 共通検索BOクラスのインスタンスを作成します。
                SComMonitorCooperDataBO cooperBo = new SComMonitorCooperDataBO(req);
                cooperBo.setSitenKeyCd(req.getSitenCd());
                cooperBo.setEigyoKeyCd(req.getEigyoCd());
                cooperBo.setScKeyCd(req.getScCd());
                cooperBo.setInvalidDataGetFlg(true);
                setBillList(conn, res, cooperBo);
                // コンボボックスの検索数が１件の場合
                if (res.getBilResultList() != null && res.getBilResultList().size() == 1) {
                    floorFlg = EventHistorySrchReqBO.SEARCH_TYPE_1;
                    req.setBillId(
                        ((HashMap)res.getBilResultList().get(0)).get(EventHistorySrchResBO.BILL_ID).toString());
                }
            }

            // フロアの取得
            if (!floorFlg.equals(EventHistorySrchReqBO.SEARCH_TYPE_0)) {
                setFloorInfoByBillId(conn, res, req.getBillId());
                // コンボボックスの検索数が１件の場合
                if (res.getFloorResultList() != null && res.getFloorResultList().size() == 1) {
                    equipFlg = EventHistorySrchReqBO.SEARCH_TYPE_1;
                    req.setFloorCd(Integer.parseInt(
                        ((HashMap)res.getFloorResultList().get(0)).get(EventHistorySrchResBO.FLOOR_CD).toString()));
                }
            }

            // 設備・号器の取得
            if (!equipFlg.equals(EventHistorySrchReqBO.SEARCH_TYPE_0)) {
                setEquipInfoByFloor(conn, req, res);
            }

            // 資産管理会社の取得
            if (!sisanFlg.equals(EventHistorySrchReqBO.SEARCH_TYPE_0)) {
                setMngCompAll(conn, res);
                // コンボボックスの検索数が１件の場合
                if (res.getMngCompResultList() != null && res.getMngCompResultList().size() == 1) {
                    sijmsFlg = EventHistorySrchReqBO.SEARCH_TYPE_1;
                    req.setSisnkaiCd(Integer.parseInt(
                        ((HashMap)res.getMngCompResultList().get(0)).get(EventHistorySrchResBO.SISNKAI_CD).toString()));
                }
            }

            // 資産管理事務所の取得
            if (!sijmsFlg.equals(EventHistorySrchReqBO.SEARCH_TYPE_0)) {
                setMngOffice(conn, res, req.getSisnkaiCd());
            }

            // 設備群の取得
            if (!sotiGnFlg.equals(EventHistorySrchReqBO.SEARCH_TYPE_0)) {
                res.setEquiGroupResultList((
                        new EventHistorySrchEquipGroupDAO()).getList(conn));
            }

            // 初期表示の場合のみ下記のリストを取得します。
            if (initFlg == 0) {
                // 故障小区分リスト
                res.setTroubleSKbnResultList((new EventHistorySrchEventCombDAO())
                        .getList(conn, EventHistorySrchTeisuuBO.ALARM, EventHistorySrchTeisuuBO.TROUBLE));
                // しきい値小区分リスト
                res.setSikiSKbnResultList((new EventHistorySrchEventCombDAO())
                        .getList(conn, EventHistorySrchTeisuuBO.ALARM, EventHistorySrchTeisuuBO.THRESHOLD));
                // 通信異常小区分リスト
                res.setCommErrSKbnResultList((new EventHistorySrchEventCombDAO())
                        .getList(conn, EventHistorySrchTeisuuBO.ALARM, EventHistorySrchTeisuuBO.COMM_ERROR));
                // 対応中、小区分リスト
                res.setSupportMSKbnResultList((new EventHistorySrchEventCombDAO())
                        .getList(conn, EventHistorySrchTeisuuBO.SUPPORT, null));
                // 連絡配信小区分リスト
                res.setContactSKbnResultList((new EventHistorySrchEventCombDAO())
                        .getList(conn, EventHistorySrchTeisuuBO.CONTACT, EventHistorySrchTeisuuBO.TEL_FAX_MAIL));
                // 遠隔制御中区分リスト
                res.setRemoteMKbnResultList((new EventHistorySrchEventCombDAO())
                        .getList(conn, EventHistorySrchTeisuuBO.REMOTE, null));
                // 操作中区分リスト
                res.setEventMKbnResultList((new EventHistorySrchEventCombDAO())
                        .getList(conn, EventHistorySrchTeisuuBO.OPERA, null));

                // CWK2-0059MA 削除開始
//                // イベント履歴表示閾値
//                // CWK2-0109SP 修正行
////                res.setCountDataMax(setMaxSelCount(conn));
//                res.setCountDataMax(setMultiCodeProp(context, conn, MultipurpCodeManager.EVENT_HISTORY_MAXDATA,
//                        EventHistorySrchResBO.SEARCH_DATA_MAX));
//
//                // CWK2-0109SP 追加開始
//                // 画面表示件数閾値
//                res.setCountDispLimit(setMultiCodeProp(context, conn, MultipurpCodeManager.DISP_LIMIT_COUNT,
//                        EventHistorySrchResBO.DISP_LIMIT_CNT));
//                // CWK2-0109SP 追加終了
                // CWK2-0059MA 削除終了
            }

            // コンボボックス選択区分
            StringBuffer sbfSrchType = new StringBuffer();
                sbfSrchType.append(sitenFlg).append(eigyoFlg).append(scFlg).append(billFlg).append(floorFlg);
                sbfSrchType.append(equipFlg).append(sisanFlg).append(sijmsFlg).append(sotiGnFlg);

            // コンボボックス選択区分
            res.setSrchType(sbfSrchType.toString());

            // 検索結果が存在すれば、正常
            res.setProcessResult(ProcessResultConstants.NORMAL);
        } catch (EscapeBusinessComponentException e) {
            throw e;
        } catch (Exception e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } finally {
            context.put(ICsMessage.REQUEST_MESSAGE_KEY, req);
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
        }
    }

    /**
     * <p>[概 要] 設備・号器情報を返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param req リクエストメッセージオブジェクト
     * @param res レスポンスメッセージオブジェクト
     * @throws SQLException DB操作失敗時
     */
    private void setEquipInfoByFloor(DBConnection conn, EventHistorySrchReqBO req,
            EventHistorySrchResBO res) throws SQLException {
        String billIds = "";
        String billId = req.getBillId();
        int floorCd = req.getFloorCd();

        if (billId == null || billId.length() == 0) {
            // サービスセンタで設備を検索します。
            billIds = "SELECT "
            + " A_BILL_ID "
            + " FROM E_KIKIBILL "
            + " WHERE "
            + " A_SITEN_CD = " + req.getSitenCd()
            + " AND A_EIGYO_CD = " + req.getEigyoCd()
            + " AND A_SC_CD = " + req.getScCd()
            + " AND A_GENYOU_FLG =  " + GenyouFlgConstants.FLAG_ON + " ";
        } else {
            billIds = " '" + billId + "' ";
        }

        String sql = "SELECT " + HINT_SEL
            + " " + TaiouSotiSbtCdConstants.E_SOTI + " AS TAIOU_SOTI_SHUBETU_CODE, "
            + " A.A_GENYOU_FLG AS A_GENYOU_FLG, "
            + " A.A_YUKO_FROM_DT AS A_YUKO_FROM_DT, "
            + " A.A_YUKO_END_DT AS A_YUKO_END_DT, "
            + " A.A_BILL_ID AS A_BILL_ID, "
            + " A.A_FLOOR_CD AS A_FLOOR_CD, "
            + " A.A_SOTI_ID AS A_SOTI_ID, "
            + " A.A_SOT_NM1 AS A_SOT_NM1, "
            + " A.A_SOT_NM2 AS A_SOT_NM2, "
            + " A.A_GOKI AS A_GOKI "
            + " FROM E_SOTI A "            // 監視装置
            + " WHERE A.A_BILL_ID IN (" + billIds + ") "
            + " AND (A.A_GENYOU_FLG = 1 "
            // CWK2-0153FC 修正行
//            + "OR (A.A_YUKO_FROM_DT < A.A_YUKO_END_DT AND A.A_YUKO_FROM_DT < sysdate))";
            + "OR A.A_YUKO_FROM_DT < SYSDATE)";

            if (floorCd != NullValueConstants.INT_NULL) {
                sql = sql + " AND A.A_FLOOR_CD = " + floorCd + " ";
            }

        sql = sql
            + " UNION ALL "
            + " SELECT "
            + " " + TaiouSotiSbtCdConstants.E_XFER + " AS TAIOU_SOTI_SHUBETU_CODE, "
            + " A.A_GENYOU_FLG AS A_GENYOU_FLG, "
            + " A.A_YUKO_FROM_DT AS A_YUKO_FROM_DT, "
            + " A.A_YUKO_END_DT AS A_YUKO_END_DT, "
            + " A.A_BILL_ID AS A_BILL_ID, "
            + " A.A_FLOOR_CD AS A_FLOOR_CD, "
            + " A.A_XFER_ID AS A_SOTI_ID, "
            + " A.A_XFER_CNM AS A_SOT_NM1, "
            + " A.A_XFER_KNM AS A_SOT_NM2, "
            + " A.A_GOKI AS A_GOKI "
            + " FROM E_XFER A "            // 情報転送装置
            + " WHERE A.A_BILL_ID IN (" + billIds + ") "
            + " AND (A.A_GENYOU_FLG = 1 "
            // CWK2-0153FC 修正行
//            + "OR (A.A_YUKO_FROM_DT < A.A_YUKO_END_DT AND A.A_YUKO_FROM_DT < sysdate))";
            + "OR A.A_YUKO_FROM_DT < SYSDATE)";

            if (floorCd != NullValueConstants.INT_NULL) {
                sql = sql + " AND A.A_FLOOR_CD = " + floorCd + " ";
            }

        sql = sql
            + " UNION ALL "
            + " SELECT "
            + " " + TaiouSotiSbtCdConstants.E_XFERUNIT + " AS TAIOU_SOTI_SHUBETU_CODE, "
            + " A.A_GENYOU_FLG AS A_GENYOU_FLG, "
            + " A.A_YUKO_FROM_DT AS A_YUKO_FROM_DT, "
            + " A.A_YUKO_END_DT AS A_YUKO_END_DT, "
            + " A.A_BILL_ID AS A_BILL_ID, "
            + " A.A_FLOOR_CD AS A_FLOOR_CD, "
            + " A.A_XFERUNIT_ID AS A_SOTI_ID, "
            + " A.A_XFERUNIT_CNM AS A_SOT_NM1, "
            + " A.A_XFERUNIT_KNM AS A_SOT_NM2, "
            + " A.A_GOKI AS A_GOKI "
            + " FROM E_XFERUNIT A "        // 情報転送装置ユニット
            + " WHERE A.A_BILL_ID IN (" + billIds + ") "
            + " AND (A.A_GENYOU_FLG = 1 "
            // CWK2-0153FC 修正行
//                + "OR (A.A_YUKO_FROM_DT < A.A_YUKO_END_DT AND A.A_YUKO_FROM_DT < sysdate))";
            + " OR A.A_YUKO_FROM_DT < SYSDATE)";

            if (floorCd != NullValueConstants.INT_NULL) {
                sql = sql + " AND A.A_FLOOR_CD = " + floorCd + " ";
            }

        sql = sql
            + " UNION ALL "
            + " SELECT "
            + " " + TaiouSotiSbtCdConstants.E_CENTER_DIV + " AS TAIOU_SOTI_SHUBETU_CODE, "
            + " A.A_GENYOU_FLG AS A_GENYOU_FLG, "
            + " A.A_YUKO_FROM_DT AS A_YUKO_FROM_DT, "
            + " A.A_YUKO_END_DT AS A_YUKO_END_DT, "
            + " A.A_BILL_ID AS A_BILL_ID, "
            + " A.A_FLOOR_CD AS A_FLOOR_CD, "
            + " A.A_CENTER_DIV_ID AS A_SOTI_ID, "
            + " A.A_CENTER_DIV_C_NM AS A_SOT_NM1, "
            + " A.A_CENTER_DIV_K_NM AS A_SOT_NM2, "
            + " A.A_GOKI AS A_GOKI "
            + " FROM E_CENTER_DIV A "      // センタ接続装置
            + " WHERE A.A_BILL_ID IN (" + billIds + ") "
            + " AND (A.A_GENYOU_FLG = 1 "
            // CWK2-0153FC 修正行
//            + "OR (A.A_YUKO_FROM_DT < A.A_YUKO_END_DT AND A.A_YUKO_FROM_DT < sysdate))";
            + " OR A.A_YUKO_FROM_DT < SYSDATE)";

            if (floorCd != NullValueConstants.INT_NULL) {
                sql = sql + " AND A.A_FLOOR_CD = " + floorCd + " ";
            }

        sql = sql
            + " UNION ALL "
            + " SELECT "
            + " " + TaiouSotiSbtCdConstants.E_KANNIRE + " AS TAIOU_SOTI_SHUBETU_CODE, "
            + " A.A_GENYOU_FLG AS A_GENYOU_FLG, "
            + " A.A_YUKO_FROM_DT AS A_YUKO_FROM_DT, "
            + " A.A_YUKO_END_DT AS A_YUKO_END_DT, "
            + " A.A_BILL_ID AS A_BILL_ID, "
            + " A.A_FLOOR_CD AS A_FLOOR_CD, "
            + " A.A_KANNIRE_ID AS A_SOTI_ID, "
            + " A.A_KANNIRE_CNM AS A_SOT_NM1, "
            + " A.A_KANNIRE_KNM AS A_SOT_NM2, "
            + " A.A_GOKI AS A_GOKI "
            + " FROM E_KANNIRE A "         // 簡易RE
            + " WHERE A.A_BILL_ID IN (" + billIds + ") "
            + " AND (A.A_GENYOU_FLG = 1 "
            // CWK2-0153FC 修正行
//            + "OR (A.A_YUKO_FROM_DT < A.A_YUKO_END_DT AND A.A_YUKO_FROM_DT < sysdate))";
            + " OR A.A_YUKO_FROM_DT < SYSDATE)";

            if (floorCd != NullValueConstants.INT_NULL) {
                sql = sql + " AND A.A_FLOOR_CD = " + floorCd + " ";
            }

        sql = sql
            + " ORDER BY A_SOTI_ID,A_GENYOU_FLG DESC,TAIOU_SOTI_SHUBETU_CODE,A_YUKO_FROM_DT DESC ";

        SComDBAccessDAO dao = new SComDBAccessDAO();
        SComDBAccessBO bo = new SComDBAccessBO();
        bo.setSql(sql);

        // 検索処理実行
        dao.select(conn, bo);
        List rstList = bo.getResultList();
        List newList = new ArrayList();
        Set sotiSet = new HashSet();
        if (rstList != null && rstList.size() > 0) {
            for (int i = 0; i < rstList.size(); i++) {
                Map wkMap = (Map)rstList.get(i);
                String sotiId = (String) wkMap.get("A_SOTI_ID");

                if (!sotiSet.contains(sotiId)) {
                    sotiSet.add(sotiId);
                    Map newMap = new HashMap();
                    String sotNm1 = (String)wkMap.get("A_SOT_NM1");
                    String sotNm2 = (String)wkMap.get("A_SOT_NM2");
                    String goki = "";
                    if (wkMap.get("A_GOKI") != null) {
                        goki = String.valueOf(wkMap.get("A_GOKI"));
                    }

                    String sotNmGoki = StringUtil.toEmptyString(sotNm1) + " " + StringUtil.toEmptyString(sotNm2);
                    sotNmGoki = StringUtil.rightPadding(sotNmGoki, " ", 85)
                            + " " + StringUtil.leftPadding(StringUtil.toEmptyString(goki), " ", 4);

                    newMap.put(EventHistorySrchResBO.SOTI_NM1, sotNmGoki);
                    newMap.put(EventHistorySrchResBO.SOTI_ID, sotiId);
                    newList.add(newMap);
                }
            }
            // 装置の重複を取り除きます。
            res.setSetubiResultList(newList);
        }
    }

    /**
     * <p>[概 要] フロア情報を返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param res 返却用メッセージオブジェクト
     * @param billId ビルID
     * @throws SQLException DB操作失敗時
     */
    private void setFloorInfoByBillId(DBConnection conn, EventHistorySrchResBO res,
            String billId) throws SQLException {

            String sql = "SELECT "  + HINT_SEL
            + " A.A_FLOOR_CD AS A_FLOOR_CD, "
            + " B.A_FLOOR_NM AS A_FLOOR_NM "
            + " FROM E_SOTI A, E_STFOOR B "            // 監視装置
            + " WHERE B.A_FLOOR_CD(+) = A.A_FLOOR_CD "
            + " AND A.A_BILL_ID = '" + billId + "' "
            + " UNION "
            + " SELECT "
            + " A.A_FLOOR_CD AS A_FLOOR_CD, "
            + " B.A_FLOOR_NM AS A_FLOOR_NM "
            + " FROM E_XFER A, E_STFOOR B "            // 情報転送装置
            + " WHERE B.A_FLOOR_CD(+) = A.A_FLOOR_CD "
            + " AND A.A_BILL_ID = '" + billId + "' "
            + " UNION "
            + " SELECT "
            + " A.A_FLOOR_CD AS A_FLOOR_CD, "
            + " B.A_FLOOR_NM AS A_FLOOR_NM "
            + " FROM E_XFERUNIT A, E_STFOOR B "        // 情報転送装置ユニット
            + " WHERE B.A_FLOOR_CD(+) = A.A_FLOOR_CD "
            + " AND A.A_BILL_ID = '" + billId + "' "
            + " UNION "
            + " SELECT "
            + " A.A_FLOOR_CD AS A_FLOOR_CD, "
            + " B.A_FLOOR_NM AS A_FLOOR_NM "
            + " FROM E_CENTER_DIV A, E_STFOOR B "      // センタ接続装置
            + " WHERE B.A_FLOOR_CD(+) = A.A_FLOOR_CD "
            + " AND A.A_BILL_ID = '" + billId + "' "
            + " UNION "
            + " SELECT "
            + " A.A_FLOOR_CD AS A_FLOOR_CD, "
            + " B.A_FLOOR_NM AS A_FLOOR_NM "
            + " FROM E_KANNIRE A, E_STFOOR B "         // 簡易RE
            + " WHERE B.A_FLOOR_CD(+) = A.A_FLOOR_CD "
            + " AND A.A_BILL_ID = '" + billId + "' "
            + " ORDER BY A_FLOOR_CD ";

        SComDBAccessDAO dao = new SComDBAccessDAO();
        SComDBAccessBO bo = new SComDBAccessBO();
        bo.setSql(sql);

        // 検索処理実行
        dao.select(conn, bo);
        res.setFloorResultList(bo.getResultList());
    }


    /**
     * <p>[概 要] 資産管理会社情報（条件なし、現用の全て）を返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param res 返却用メッセージオブジェクト
     * @throws SQLException DB操作失敗時
     */
    private void setMngCompAll(DBConnection conn, EventHistorySrchResBO res) throws SQLException {
        String sql = "SELECT "  + HINT_SEL
        + " A_SISNKAI_CD, "
        + " A_SISNKAI_NM "
        + " FROM E_SISNKAI "
        + " WHERE A_SISNKAI_RID IN "
        + "(SELECT TO_NUMBER(SUBSTR(MAX(TO_CHAR(A_GENYOU_FLG) "
        + "|| TO_CHAR(A_YUKO_FROM_DT,'YYYYMMDDHH24MISS') "
        // CWK2-0153FC 修正行
//        + "|| TO_CHAR(A_SISNKAI_RID)),16)) As A_SISNKAI_RID "
        + "|| TO_CHAR(A_SISNKAI_RID, '0000000000000000')),16)) As A_SISNKAI_RID "
        + "FROM E_SISNKAI WHERE A_GENYOU_FLG = 1 "
        // CWK2-0153FC 修正行
//        + "OR (A_YUKO_FROM_DT < A_YUKO_END_DT AND A_YUKO_FROM_DT < sysdate) "
        + "OR A_YUKO_FROM_DT < SYSDATE "
        + "GROUP BY A_SISNKAI_CD) "
        + " ORDER BY A_SISNKAI_CD ";

        SComDBAccessDAO dao = new SComDBAccessDAO();
        SComDBAccessBO bo = new SComDBAccessBO();
        bo.setSql(sql);

        // 検索処理実行
        dao.select(conn, bo);
        res.setMngCompResultList(bo.getResultList());
    }


    /**
     * <p>[概 要] 資産管理事業所情報を返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param res 返却用メッセージオブジェクト
     * @param sisanKCd 資産管理会社コード
     * @throws SQLException DB操作失敗時
     */
    private void setMngOffice(DBConnection conn, EventHistorySrchResBO res, int sisanKCd) throws SQLException {

        String sql = "SELECT "  + HINT_SEL
        + " A_SISNJGSH_CD, "
        + " A_SISNJGSH_NM "
        + " FROM E_SISNJGSH "
        + " WHERE A_SISNKAI_CD = " + sisanKCd + " "
        + " AND A_SISNJGSH_RID IN "
        + "(SELECT TO_NUMBER(SUBSTR(MAX(TO_CHAR(A_GENYOU_FLG) "
        + "|| TO_CHAR(A_YUKO_FROM_DT,'YYYYMMDDHH24MISS') "
        // CWK2-0153FC 修正行
//        + "|| TO_CHAR(A_SISNJGSH_RID)),16)) As A_SISNJGSH_RID "
        + "|| TO_CHAR(A_SISNJGSH_RID, '0000000000000000')),16)) As A_SISNJGSH_RID "
        + "FROM E_SISNJGSH WHERE A_GENYOU_FLG = 1 "
        // CWK2-0153FC 修正行
//        + "OR (A_YUKO_FROM_DT < A_YUKO_END_DT AND A_YUKO_FROM_DT < sysdate) "
        + "OR A_YUKO_FROM_DT < SYSDATE "
        + "GROUP BY A_SISNJGSH_CD) "
        + " ORDER BY A_SISNJGSH_CD ";

        SComDBAccessDAO dao = new SComDBAccessDAO();
        SComDBAccessBO bo = new SComDBAccessBO();
        bo.setSql(sql);

        // 検索処理実行
        dao.select(conn, bo);
        res.setEquipMngOfficeResultList(bo.getResultList());
    }

    /**
     * <p>[概 要] ビル情報を返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param req リクエストメッセージオブジェクト
     * @param res 返却用メッセージオブジェクト
     * @throws SQLException DB操作失敗時
     */
    private void setBillList(DBConnection conn, EventHistorySrchResBO res,
            SComMonitorCooperDataBO req) throws SQLException {

        // 検索実行
        SComBillDataDAO dao = new SComBillDataDAO();
        SComBillDataBO billData = dao.getResult(conn, req);

        String code;
        String view;

        // 取得した結果を返却用メッセージにセットする
        List result = billData.getResult();
        List rtn = new ArrayList();
        if (result != null && result.size() > 0) {
            for (int index = 0; index < result.size(); index++) {
                code = billData.getBillId(index);
                view = billData.getBuildingName(index);

                HashMap row = new HashMap();
                row.put(EventHistorySrchResBO.BILL_ID, code);
                row.put(EventHistorySrchResBO.BILL_NM, view);
                rtn.add(row);
            }
        }
        res.setBilResultList(rtn);
    }

    /**
     * <p>[概 要] サービスセンタ情報を返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param res 返却用メッセージオブジェクト
     * @param dataList データリスト
     */
    private void setServCntInfoList(EventHistorySrchResBO res, List dataList) {

        List rtn = new ArrayList();
        if (dataList != null && dataList.size() > 0) {
            for (int index = 0; index < dataList.size(); index++) {
                Map wkMap = (Map) dataList.get(index);
                Map row = new HashMap();
                row.put(EventHistorySrchResBO.EIGYO_CD, wkMap.get(SComMonitoringAreaBO.EIGYO_CD));
                row.put(EventHistorySrchResBO.SC_CD, wkMap.get(SComMonitoringAreaBO.SC_CD));
                row.put(EventHistorySrchResBO.SC_NM, wkMap.get(SComMonitoringAreaBO.SC_NM));
                rtn.add(row);
            }
        }
        res.setServCntResultList(rtn);
    }

    /**
     * <p>[概 要] 県域情報を返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param res 返却用メッセージオブジェクト
     * @param dataList データリスト
     */
    private void setEigyoCdList(EventHistorySrchResBO res, List dataList) {

        // 取得した結果を返却用メッセージにセットする
        List rtn = new ArrayList();
        if (dataList != null && dataList.size() > 0) {
            for (int index = 0; index < dataList.size(); index++) {
                Map wkMap = (Map) dataList.get(index);
                Map row = new HashMap();
                row.put(EventHistorySrchResBO.EIGYO_CD, wkMap.get(SComMonitoringAreaBO.EIGYO_CD));
                row.put(EventHistorySrchResBO.EIGYO_NM, wkMap.get(SComMonitoringAreaBO.EIGYO_NM));
                rtn.add(row);
            }
        }
        res.setPreRegResultList(rtn);
    }

    /**
     * <p>[概 要] ブロック支店情報を返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param res 返却用メッセージオブジェクト
     * @param dataList データリスト
     */
    private void setSitenList(EventHistorySrchResBO res, List dataList) {

        // 取得した結果を返却用メッセージにセットする
        List rtn = new ArrayList();
        if (dataList != null && dataList.size() > 0) {
            for (int index = 0; index < dataList.size(); index++) {
                Map wkMap = (Map) dataList.get(index);
                Map row = new HashMap();
                row.put(EventHistorySrchResBO.SITEN_CD, wkMap.get(SComMonitoringAreaBO.SITEN_CD));
                row.put(EventHistorySrchResBO.SITEN_NM, wkMap.get(SComMonitoringAreaBO.SITEN_NM));
                row.put(EventHistorySrchResBO.OPSSBT_CD, wkMap.get(SComMonitoringAreaBO.OPSSBT_CD));
                rtn.add(row);
            }
        }
        res.setAreaResultList(rtn);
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
     * <p>[概 要] ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param logLevel ログレベル
     * @param msgId ログ出力メッセージID
     * @param msgValues ログ出力編集パラメータ
     */
    private void writeLog(BusinessComponentContext context, int logLevel, String msgId, Object[] msgValues) {
        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        AbstractLogHelper logHelper = null;
        if (logLevel == MessageHandler.FATAL) {
            logHelper = new FatalErrorLogHelper();
        } else if (logLevel == MessageHandler.ERROR) {
            logHelper = new ErrorLogHelper();
        } else if (logLevel == MessageHandler.WARNING) {
            logHelper = new WarningLogHelper();
        } else if (logLevel == MessageHandler.INFO) {
            logHelper = new InformationLogHelper();
        } else {
            return;
        }
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(msgId);
        if (msgValues != null) {
            logHelper.setMessageValues(msgValues);
        }
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 検索結果の閾値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] CWK2-0109SP対応により削除。</p>
     * @param conn コネクションオブジェクト
     * @return 取得した閾値
     * @throws SQLException DB操作失敗時
     */
//    private int setMaxSelCount(DBConnection conn) throws SQLException {
//
//        StringBuffer sbSql = new StringBuffer();
//
//        sbSql.append("SELECT ").append(HINT_SEL);
//        sbSql.append(" A_CODE_PROP1 As MAX_COUNT ");
//        sbSql.append(" FROM E_MULTIPURP_CODE ");
//        sbSql.append(" WHERE A_MULTCODE_ID = ");
//        sbSql.append("'").append(MultipurpCodeManager.EVENT_HISTORY_MAXDATA).append("'");
//
//        SComDBAccessDAO dao = new SComDBAccessDAO();
//        SComDBAccessBO bo = new SComDBAccessBO();
//        bo.setSql(sbSql.toString());
//        sbSql = null;
//
//        // 定数1000の値を設定します。
//        int rtnInt = EventHistorySrchResBO.SEARCH_DATA_MAX;
//        // 検索処理実行
//        dao.select(conn, bo);
//        List rsltList = bo.getResultList();
//        if (rsltList != null && rsltList.size() > 0) {
//            Map wkMap = (Map) rsltList.get(0);
//            if (wkMap != null && wkMap.get("MAX_COUNT") != null) {
//                rtnInt = Integer.parseInt((String)wkMap.get("MAX_COUNT"));
//            }
//        }
//        if (MHH.isDebug()) {
//            MHH.debug("イベント履歴検索閾値 ＝ [" + rtnInt + "]");
//        }
//        return rtnInt;
//    }

    // CWK2-0059MA 削除開始
//    /**
//     * <p>[概 要] 検索結果の閾値を返します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] CWK2-0059MA対応により削除。</p>
//     * @param context 共有オブジェクト格納オブジェクト
//     * @param conn コネクションオブジェクト
//     * @param multiCodeId 汎用コードID
//     * @param defaultMultiCodeProp 閾値(デフォルト値)
//     * @return 取得した閾値
//     * @throws SQLException DB操作失敗時
//     */
//    private int setMultiCodeProp(BusinessComponentContext context, DBConnection conn,
//            String multiCodeId, int defaultMultiCodeProp) throws SQLException {
//
//        // デフォルト値を設定します。
//        int rtnInt = defaultMultiCodeProp;
//
//        // コード値
//        String codeProp = "1";
//
//        boolean blnErrFlg = false;
//        try {
//            // 汎用コードマスタクラスを使用して閾値を取得します。
//            String rtnStr = MultipurpCodeManager.getMultipurpCode(conn, multiCodeId, codeProp,
//                    MultipurpCodeManager.CODE_PROP1);
//
//            if (rtnStr != null) {
//                rtnInt = Integer.parseInt(rtnStr);
//            } else {
//                blnErrFlg = true;
//            }
//            if (rtnInt <= 0) {
//                rtnInt = defaultMultiCodeProp;
//                blnErrFlg = true;
//            }
//
//        } catch (SQLException se) {
//            throw se;
//        } catch (Exception e) {
//            blnErrFlg = true;
//        }
//        // ワーニングログ出力判断
//        if (blnErrFlg) {
//            writeLog(context, MessageHandler.WARNING, MULTIPURP_CODE_ERROR_MSG, new String[] {multiCodeId});
//        }
//
//        if (MHH.isDebug()) {
//            MHH.debug("イベント履歴検索閾値 ＝ [" + rtnInt + "]");
//        }
//        return rtnInt;
//    }
    // CWK2-0059MA 削除終了

    /**
     * <p>[概 要] ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param logLevel ログレベル
     * @param msgId ログ出力メッセージID
     */
    private void writeLog(BusinessComponentContext context, int logLevel, String msgId) {
        writeLog(context, logLevel, msgId, null);
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {
        if (MHH.isDebug()) {
            MHH.debug(getFunctionName() + " ###### 処理開始 #####");
            MHH.debug("req:" + context.get(ICsMessage.REQUEST_MESSAGE_KEY));
        }
    }

    /**
     * <p>[概 要] 入力チェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 入力チェック実行に失敗した場合
     * @throws EscapeBusinessComponentException 入力チェック実行に失敗した場合
     */
    protected void validate(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {
        if (MHH.isDebug()) {
            MHH.debug(getFunctionName() + " ###### 入力チェック #####");
        }
    }

    // CWK2-0092FC2 削除開始
//    /**
//     * <p>[概 要] 例外発生時の処理を実行します。</p>
//     * <p>[詳 細] 例外発生時の処理を行います。</p>
//     * <p>[備 考] CWK2-0092FC2 対応により削除。</p>
//     * @param context 共有オブジェクト格納オブジェクト
//     * @param e Exceptionから派生した例外
//     * @throws BusinessComponentException 例外発生時処理の実行に失敗した場合
//     * @throws EscapeBusinessComponentException 例外発生時処理の実行に失敗した場合
//     */
//    protected void doCatch(BusinessComponentContext context, Exception e)
//            throws BusinessComponentException, EscapeBusinessComponentException {
//        // CWK2-0059MA 追加開始
//        if (e != null && e instanceof EscapeBusinessComponentException) {
//            return;
//        }
//        // CWK2-0059MA 追加終了
//        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
//        ErrorLogHelper logHelper = new ErrorLogHelper();
//        logHelper.setExecutorName(FUNCTION_NAME);
//        logHelper.setUserId(req.getUserId());
//        logHelper.setException(e);
//        logHelper.writeLog();
//    }
    // CWK2-0092FC2 削除終了

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {
        if (MHH.isDebug()) {
            MHH.debug("res:" + context.get(ICsMessage.RESPONSE_MESSAGE_KEY));
            MHH.debug(getFunctionName() + " ###### 処理終了 #####");
        }
    }
}

/*
 * $Log: EventHistorySrchCmbBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
package jp.co.ntt_f.ops.operation.bizcomponent.support.supportbasic.supportinfosearchcondsetupinit;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.*;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.db.IDataSourceController;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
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
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.message.cs.common.SComMonitorCooperDataBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportInfoListComboBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportInfoReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportInfoResBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportInfoSearchBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 対応情報検索条件設定画面の初期化用ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/06/13 CWK2-0153FC 対応。
 *            2007.01/09 v2_2-32変更。</p>
 *            2008/02/19 v3_2-35 変更。</p>
 *            2017/06/01 III-V1-5-1 変更。</p>
 *            2020/08/18 CWIII-1489 対応</p>
 * <p>Copyright(c) 2005,2020 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 唐 俊輝 初版
 * @author 2006/06/13 山口 優 CWK2-0153FC コンボリスト作成時バグ対応
 * @author 2007/01/09 田中 正晃 v2_2-32変更。
 * @author 2008/02/19 阿部 雄太 v3_2-35 変更
 * @author 2017/06/01 陳 ろ III-V1-5-1 変更。
 * @author 2020/08/18 鈴木 蒼也 CWIII-1489 対応
 */
public class SupportInfoSearchCondSetupInitBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportInfoSearchCondSetupInitBC.java,v 1.2 2017/06/01 00:50:58 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "対応情報検索条件設定画面初期化用BC";

    /**
     * 検索結果件数の閾値です。
     */
    private static final int MAX_SEL_COUNT = 1;

    /**
     * SupportInfoSearchCondSetupInitBCの機能 ID です。
     */
    private static final String SUPPORT_INFO_SRCH_SET_FUNCTION_ID = "F010100";

    /**
     * ヒント句です。
     */
    private static final String HINT_SEL = DBUtil.createSelHint("", "SupportInfoSearchCondSetupInitBC");

    // v3_2-35 追加開始
    /**
     * 対応分類名称取得部(Primary)のヒント句です。
     */
    private static final String HINT_SEL2
         = DBUtil.createSelHint("INDEX(P_TAIO E_TAIOUBUNRUI_MEI_P)", "SupportInfoSearchCondSetupInitBC");

    /**
     * 対応分類名称取得部(Secondary)のヒント句です。
     */
    private static final String HINT_SEL3
         = DBUtil.createSelHint("INDEX(S_TAIO E_TAIOUBUNRUI_MEI_P)", "SupportInfoSearchCondSetupInitBC");
    // v3_2-35 追加終了

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SupportInfoSearchCondSetupInitBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext リクエストオブジェクト
     */
    public SupportInfoSearchCondSetupInitBC(BusinessComponentContext componentContext) {
            super(componentContext);
    }

    /**
     * <p>[概 要] RMIの機能を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context リクエストオブジェクト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    protected void doMain(BusinessComponentContext context)
    throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("=>初期処理 start");
        }

        // コネクションの取得をします。
        DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

        // パラメータの取得
        AbstractCsMessage message = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // リクエストＢＯ
        SupportInfoReqBO reqBO = (SupportInfoReqBO) message;
        // レスポンスＢＯ
        SupportInfoResBO resBO = new SupportInfoResBO(reqBO);
        // 検索条件ＢＯを取得する
        SupportInfoSearchBO req = reqBO.getSearchBO();

        // コンボボックスリストＢＯ
        SupportInfoListComboBO res = new SupportInfoListComboBO();
        try {
            // 初期表示の場合のみ下記のリストを取得します。
            if (reqBO.getInitFlg()) {
                // 情報区分
                res.setJyohoKbnResultList(getMasterInfoByKey(conn, SupportInfoListComboBO.JOHOKBN_CD,
                        SupportInfoListComboBO.JOHOKBN_NM, "E_JOHOKBN"));
                // SC引継情報
                setScHikitugi(conn, res);
                // v2_2-32 追加行
                setOpcHyoji(conn, res);
                // v3_2-35 追加行
                // III-V1-5-1 変更行
                //setTaiobunrui(conn, reqBO.isAllOpcFlg(), res);
                setTaiobunrui(conn, reqBO, res);
                // v3_2-35 削除開始
                // 対応分類
                //res.setTaiouBnruiResultList(getMasterInfoByKey(conn, SupportInfoListComboBO.TAIOUBUNRUI_CD,
                //        SupportInfoListComboBO.TAIOUBUNRUI_NM, "E_TAIO_BUNRUI"));
                // v3_2-35 削除終了
                // 停電原因
                res.setTeidenResultList(getMasterInfoByKey(conn, SupportInfoListComboBO.TIDEN_GEIN_CD,
                        SupportInfoListComboBO.TIDEN_GEIN, "E_TIDEN_GAIN"));
                // ０報連絡状態
                res.setZerohoList(getMasterInfoByKey(conn, SupportInfoListComboBO.ZEROHOU_CD,
                        SupportInfoListComboBO.ZEROHOU_NM, "E_ZEROHOU"));
                // 修理措置状態
                res.setSyuuriList(getMasterInfoByKey(conn, SupportInfoListComboBO.SYUURI_CD,
                        SupportInfoListComboBO.SYUURI_NM, "E_SYUURI"));
                // 電力会社連絡状態
                res.setRendenList(getMasterInfoByKey(conn, SupportInfoListComboBO.REN_DEN_CD,
                        SupportInfoListComboBO.REN_DEN_NM, "E_REN_DEN"));
                // 終報連絡状態
                res.setRenendList(getMasterInfoByKey(conn, SupportInfoListComboBO.REN_END_CD,
                        SupportInfoListComboBO.REN_END_NM, "E_REN_END"));
                // 駆付要請状態
                res.setKaketukeReList(getMasterInfoByKey(conn, SupportInfoListComboBO.KAKETUKE_RE_CD,
                        SupportInfoListComboBO.KAKETUKE_RE_NM, "E_KAKETUKE_RE"));
                // 最終検査状態
                res.setEkensaList(getMasterInfoByKey(conn, SupportInfoListComboBO.EKNSA_CD,
                        SupportInfoListComboBO.EKNSA_NM, "E_EKNSA"));
                // 駆付状態
                res.setKaketukeList(getMasterInfoByKey(conn, SupportInfoListComboBO.KAKETUKE_CD,
                        SupportInfoListComboBO.KAKETUKE_NM, "E_KAKETUKE"));
                // 検索結果の閾値
                setMaxSelCount(conn, resBO);
            }

            // 検索タイプ
            String srchType = reqBO.getSrchType();
            if (srchType == null || srchType.length() == 0) {
                srchType = getSrchTypeBySrchBo(req);
            }
            // エリア～資産事業所のコンボ連動処理
            String sitenFlg = srchType.substring(0, 1);
            String eigyoFlg = srchType.substring(1, 2);
            String scFlg    = srchType.substring(2, 3);
            String billFlg  = srchType.substring(3, 4);
            String floorFlg = srchType.substring(4, 5);
            String equipFlg = srchType.substring(5, 6);
            String sisanFlg = srchType.substring(6, 7);
            String sijmsFlg = srchType.substring(7, 8);

            // 監視区域情報BOを生成します。
            SComMonitoringAreaBO areaBO = new SComMonitoringAreaBO(reqBO);
            // 個別監視フラグ
            areaBO.setKansiFlg(KansiFlagConstants.BASIC);
            // 激甚状態フラグ
            areaBO.setGekijinFlg(reqBO.getGekijinFlg());
            // ブロック支店存在フラグ
            areaBO.setSitenFlg(reqBO.getSitenFlg());

            // 全国フラグの設定
            areaBO.setAllOpcFlg(reqBO.isAllOpcFlg());

            // 現用でないデータ検索フラグの設定
            areaBO.setInvalidDataGetFlg(true);

            // エリア情報をセット
            areaBO.setSitenCd(req.getSitenCd());
            areaBO.setEigyoCd(req.getEigyoCd());
            areaBO.setScCd(req.getScCd());

            // エリア～ＳＣまでのリストを一括で取ります。
            SComMonitoringAreaBO areaResBO = null;
            if (!sitenFlg.equals(SupportInfoReqBO.SEARCH_TYPE_OFF)
                    || !eigyoFlg.equals(SupportInfoReqBO.SEARCH_TYPE_OFF)
                    || !scFlg.equals(SupportInfoReqBO.SEARCH_TYPE_OFF)) {
                context.put(ICsMessage.REQUEST_MESSAGE_KEY, areaBO);
                SComMonitoringAreaBC co = new SComMonitoringAreaBC(context);
                co.action();

                // 結果電文をコンポーネントコンテキストに格納
                areaResBO = (SComMonitoringAreaBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
            }

            if (areaResBO != null) {
                // エリア情報の取得
                if (!sitenFlg.equals(SupportInfoReqBO.SEARCH_TYPE_OFF)) {
                    setSitenList(res, areaResBO.getSitenList());
                }

                // 県域情報の取得
                if (!eigyoFlg.equals(SupportInfoReqBO.SEARCH_TYPE_OFF)) {
                    setEigyoCdList(res, areaResBO.getEigyoList());
                }

                // サービスセンタの取得
                if (!scFlg.equals(SupportInfoReqBO.SEARCH_TYPE_OFF)) {
                    setServCntInfoList(res, areaResBO.getScList());
                }

                // 個別監視フラグをセットします。
                resBO.setKansiFlg(areaResBO.getKansiFlg());
            }

            // ビルリストの取得
            if (!billFlg.equals(SupportInfoReqBO.SEARCH_TYPE_OFF)) {
                // 共通検索BOクラスのインスタンスを作成します。
                SComMonitorCooperDataBO cooperBo = new SComMonitorCooperDataBO(reqBO);
                cooperBo.setSitenKeyCd(req.getSitenCd());
                cooperBo.setEigyoKeyCd(req.getEigyoCd());
                cooperBo.setScKeyCd(req.getScCd());
                cooperBo.setInvalidDataGetFlg(true);
                setBillList(conn, res, cooperBo);
            }

            // フロアの取得
            if (!floorFlg.equals(SupportInfoReqBO.SEARCH_TYPE_OFF)) {
                setFloorInfoByBillId(conn, res, req.getBillId());
            }

            // 設備・号器の取得
            if (!equipFlg.equals(SupportInfoReqBO.SEARCH_TYPE_OFF)) {
                setEquipInfoByFloor(conn, req, res);
            }

            // 資産管理会社の取得
            if (!sisanFlg.equals(SupportInfoReqBO.SEARCH_TYPE_OFF)) {
                setMngCompAll(conn, res);
            }

            // 資産管理事務所の取得
            if (!sijmsFlg.equals(SupportInfoReqBO.SEARCH_TYPE_OFF)) {
                setMngOffice(conn, res, req.getSisnkaiCd());
            }

            // 検索結果が存在すれば、正常
            resBO.setComboData(res);
            resBO.setProcessResult(ProcessResultConstants.NORMAL);

            if (MHH.isDebug()) {
                MHH.debug("=>初期処理 end");
            }
        } catch (EscapeBusinessComponentException e) {
            throw e;
        } catch (Exception e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } finally {
            context.put(ICsMessage.REQUEST_MESSAGE_KEY, reqBO);
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBO);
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
    private void setEquipInfoByFloor(DBConnection conn, SupportInfoSearchBO req,
            SupportInfoListComboBO res) throws SQLException {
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
            + "OR A.A_YUKO_FROM_DT < SYSDATE)";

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
            + "OR A.A_YUKO_FROM_DT < SYSDATE)";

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
            + "OR A.A_YUKO_FROM_DT < SYSDATE)";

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

                    newMap.put(SupportInfoListComboBO.SOT_NM1, sotNmGoki);
                    newMap.put(SupportInfoListComboBO.SOTI_ID, sotiId);
                    newList.add(newMap);
                }
            }

            // 装置の重複を取り除きます。
            res.setSetubiGoukiCntResultList(newList);
        }
    }

    /**
     * <p>[概 要] マスタ情報取得メソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param selectCd セレクトコード情報
     * @param selectNm セレクト名称情報
     * @param selectTble セレクトテーブル情報
     * @return 検索結果
     * @throws SQLException DB操作失敗時
     */
    private List getMasterInfoByKey(DBConnection conn, String selectCd,
            String selectNm, String selectTble) throws SQLException {

        String sql = "SELECT "  + HINT_SEL
        +  selectCd + ", "
        +  selectNm
        + " FROM " +  selectTble + " ";

        if ("E_TIDEN_GAIN".equals(selectTble)) {
            // 停電原因が「0：（初期値）」のものは検索対象に含めない
            sql = sql + " WHERE A_TIDEN_GEIN_CD <> 0 ";
        }

        sql = sql + " ORDER BY " +  selectCd;

        SComDBAccessDAO dao = new SComDBAccessDAO();
        SComDBAccessBO bo = new SComDBAccessBO();
        bo.setSql(sql);

        // 検索処理実行
        dao.select(conn, bo);
        return bo.getResultList();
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
    private void setFloorInfoByBillId(DBConnection conn, SupportInfoListComboBO res,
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
        res.setFloorCntResultList(bo.getResultList());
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
    private void setMngOffice(DBConnection conn, SupportInfoListComboBO res, int sisanKCd) throws SQLException {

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
        res.setSisanJResultList(bo.getResultList());
    }

    /**
     * <p>[概 要]資産管理会社情報（条件なし、現用の全て）を返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param res 返却用メッセージオブジェクト
     * @throws SQLException DB操作失敗時
     */
    private void setMngCompAll(DBConnection conn, SupportInfoListComboBO res) throws SQLException {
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
        res.setSisanKResultList(bo.getResultList());
    }

    /**
     * <p>[概 要] SC引継ぎ情報を返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param res 返却用メッセージオブジェクト
     * @throws SQLException DB操作失敗時
     */
    private void setScHikitugi(DBConnection conn, SupportInfoListComboBO res) throws SQLException {

        String sql = "SELECT "  + HINT_SEL
        + " A_CODE_PROP As A_SC_HIKITUGI_CD, "
        + " A_CODE_PROP_NM As A_SC_HIKITUGI_NM "
        + " FROM E_MULTIPURP_CODE "
        + " WHERE A_MULTCODE_ID = '" + MultipurpCodeManager.SC_TRANSFER_FLG + "'"
        + " ORDER BY A_SC_HIKITUGI_CD ";

        SComDBAccessDAO dao = new SComDBAccessDAO();
        SComDBAccessBO bo = new SComDBAccessBO();
        bo.setSql(sql);

        // 検索処理実行
        dao.select(conn, bo);
        res.setScHikitugiList(bo.getResultList());
    }

    /**
     * <p>[概 要] OPC表示情報を返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-32追加。</p>
     * @param conn コネクションオブジェクト
     * @param res 返却用メッセージオブジェクト
     * @throws SQLException DB操作失敗時
     */
    private void setOpcHyoji(DBConnection conn, SupportInfoListComboBO res) throws SQLException {
        String sql = "SELECT "  + HINT_SEL
        + " A_CODE_PROP As A_OPC_CD, "
        + " A_CODE_PROP_NM As A_OPC_NM "
        + " FROM E_MULTIPURP_CODE "
        + " WHERE A_MULTCODE_ID = '" + MultipurpCodeManager.OPC_HYOJI_FLG + "'"
        + " ORDER BY A_HYOUJI_NO ";

        SComDBAccessDAO dao = new SComDBAccessDAO();
        SComDBAccessBO bo = new SComDBAccessBO();
        bo.setSql(sql);

        // 検索処理実行
        dao.select(conn, bo);
        res.setOpcList(bo.getResultList());
    }

    /**
     * <p>[概 要] 対応分類名称表示情報を返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v3_2-35 追加</p>
     * <p>[履 歴] 2017/06/01 III-V1-5-1 変更。</p>
     * @param conn コネクションオブジェクト
     * @param req リクエストオブジェクト
     * @param res 返却用メッセージオブジェクト
     * @throws SQLException DB操作失敗時
     */
    // III-V1-5-1 変更行
    //private void setTaiobunrui(DBConnection conn,
                                //boolean allopcflg,
                                //SupportInfoReqBO req,
                                //SupportInfoListComboBO res)
                                //throws SQLException {
    private void setTaiobunrui(DBConnection conn, SupportInfoReqBO req,
            SupportInfoListComboBO res) throws SQLException {

        // 東西 OPC 識別 CD はデータベース接続機能から取得する
        IDataSourceController opc = DataSourceControllerProxy.getInstance();
        String sql;

        // III-V1-5-1 変更行
        //if (allopcflg) {
        if (req.isAllOpcFlg()) {
            sql = "SELECT "
            // CWIII-1489 変更行
            //+ " OPC * 1000 + A_TAIOUBUNRUI_CD A_TAIOUBUNRUI_CD, "
            + " OPC * 10000 + A_TAIOUBUNRUI_CD A_TAIOUBUNRUI_CD, "
            + " A_TAIOUBUNRUI_NM "
            + " FROM ( "
            + " SELECT " + HINT_SEL2
            + " " + opc.getPrimaryOpcSbtCd() + " OPC , "
            + " P_TAIO.A_TAIOUBUNRUI_CD, "
            + " P_TAIO.A_TAIOUBUNRUI_NM, "
            + " P_TAIO.A_TAIOUBUNRUI_YUSEN "
            + " FROM " + opc.getPrimarySchema() + ".E_TAIOUBUNRUI_MEI P_TAIO"
            + " UNION ALL "
            + " SELECT " + HINT_SEL3
            + " " + opc.getSecondaryOpcSbtCd() + " OPC , "
            + " S_TAIO.A_TAIOUBUNRUI_CD, "
            + " S_TAIO.A_TAIOUBUNRUI_NM, "
            + " S_TAIO.A_TAIOUBUNRUI_YUSEN "
            + " FROM " + opc.getSecondarySchema() + ".E_TAIOUBUNRUI_MEI S_TAIO"
            + " ORDER BY OPC,A_TAIOUBUNRUI_YUSEN "
            + ")";
        } else {
            sql = "SELECT "  + HINT_SEL2
            // III-V1-5-1 変更行
            //+ " " + opc.getPrimaryOpcSbtCd() + " * 1000 + P_TAIO.A_TAIOUBUNRUI_CD A_TAIOUBUNRUI_CD, "
            // CWIII-1489 変更行
            //+ " " + req.getOpcSbtCd() + " * 1000 + P_TAIO.A_TAIOUBUNRUI_CD A_TAIOUBUNRUI_CD, "
            + " " + req.getOpcSbtCd() + " * 10000 + P_TAIO.A_TAIOUBUNRUI_CD A_TAIOUBUNRUI_CD, "
            + " P_TAIO.A_TAIOUBUNRUI_NM "
            + " FROM E_TAIOUBUNRUI_MEI P_TAIO"
            + " ORDER BY P_TAIO.A_TAIOUBUNRUI_YUSEN ";
        }

     SComDBAccessDAO dao = new SComDBAccessDAO();
     SComDBAccessBO bo = new SComDBAccessBO();
     bo.setSql(sql);

     // 検索処理実行
     dao.select(conn, bo);

     res.setTaiouBnruiResultList(bo.getResultList());
   }

    /**
     * <p>[概 要] 検索結果の閾値を返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param resBO レスポンスＢＯ
     */
    private void setMaxSelCount(DBConnection conn, SupportInfoResBO resBO) {
        // 汎用マスタで設定する場合、汎用マスタから検索する
        int rtnInt = MAX_SEL_COUNT;
        resBO.setMaxSelCount(rtnInt);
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
    private void setBillList(DBConnection conn, SupportInfoListComboBO res,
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
                row.put(SupportInfoListComboBO.BILL_ID, code);
                row.put(SupportInfoListComboBO.BILL_NM, view);
                rtn.add(row);
            }
        }
        res.setBillCntResultList(rtn);
    }

    /**
     * <p>[概 要] ビル情報を返却用メッセージにセットします（個別監視エリア用）。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param res 返却用メッセージオブジェクト
     * @param dataList データリスト
     */
    private void setBillAreaList(SupportInfoListComboBO res, List dataList) {

        List rtn = new ArrayList();
        if (dataList != null && dataList.size() > 0) {
            for (int index = 0; index < dataList.size(); index++) {
                Map wkMap = (Map) dataList.get(index);
                Map row = new HashMap();
                row.put(SupportInfoListComboBO.BILL_ID, wkMap.get(SComMonitoringAreaBO.BILL_ID));
                row.put(SupportInfoListComboBO.BILL_NM, wkMap.get(SComMonitoringAreaBO.BILL_NM));
                rtn.add(row);
            }
        }
        res.setBillCntResultList(rtn);
    }

    /**
     * <p>[概 要] サービスセンタ情報を返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param res 返却用メッセージオブジェクト
     * @param dataList データリスト
     */
    private void setServCntInfoList(SupportInfoListComboBO res, List dataList) {

        List rtn = new ArrayList();
        if (dataList != null && dataList.size() > 0) {
            for (int index = 0; index < dataList.size(); index++) {
                Map wkMap = (Map) dataList.get(index);
                Map row = new HashMap();
                row.put(SupportInfoListComboBO.EIGYO_CD, wkMap.get(SComMonitoringAreaBO.EIGYO_CD));
                row.put(SupportInfoListComboBO.SC_CD, wkMap.get(SComMonitoringAreaBO.SC_CD));
                row.put(SupportInfoListComboBO.SC_NM, wkMap.get(SComMonitoringAreaBO.SC_NM));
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
    private void setEigyoCdList(SupportInfoListComboBO res, List dataList) {

        // 取得した結果を返却用メッセージにセットする
        List rtn = new ArrayList();
        if (dataList != null && dataList.size() > 0) {
            for (int index = 0; index < dataList.size(); index++) {
                Map wkMap = (Map) dataList.get(index);
                Map row = new HashMap();
                row.put(SupportInfoListComboBO.EIGYO_CD, wkMap.get(SComMonitoringAreaBO.EIGYO_CD));
                row.put(SupportInfoListComboBO.EIGYO_NM, wkMap.get(SComMonitoringAreaBO.EIGYO_NM));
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
    private void setSitenList(SupportInfoListComboBO res, List dataList) {

        // 取得した結果を返却用メッセージにセットする
        List rtn = new ArrayList();
        if (dataList != null && dataList.size() > 0) {
            for (int index = 0; index < dataList.size(); index++) {
                Map wkMap = (Map) dataList.get(index);
                Map row = new HashMap();
                row.put(SupportInfoListComboBO.SITEN_CD, wkMap.get(SComMonitoringAreaBO.SITEN_CD));
                row.put(SupportInfoListComboBO.SITEN_NM, wkMap.get(SComMonitoringAreaBO.SITEN_NM));
                row.put(SupportInfoListComboBO.OPSSBT_CD, wkMap.get(SComMonitoringAreaBO.OPSSBT_CD));
                rtn.add(row);
            }
        }
        res.setAreaResultList(rtn);
    }

    /**
     * <p>[概 要] データBOで画面コンボボックスの検索タイプを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param srchBo 検索条件BO
     * @return 検索タイプ
     */
    private String getSrchTypeBySrchBo(SupportInfoSearchBO srchBo) {
        // 検索フラグ
        String[] srchFlg = {"", "", "", "", "", "", "", ""};
        String srchType = "";
        for (int i = 0; i < srchFlg.length; i++) {
            srchFlg[i] = SupportInfoReqBO.SEARCH_TYPE_OFF;
        }

        // ブロック支店検索
        srchFlg[0] = SupportInfoReqBO.SEARCH_TYPE_ON;
        int wkInt = NullValueConstants.INT_NULL;
        if (srchBo != null) {
            wkInt = srchBo.getSitenCd();
            if (wkInt != NullValueConstants.INT_NULL) {
                srchFlg[1] = SupportInfoReqBO.SEARCH_TYPE_ON;
            }
            wkInt = srchBo.getEigyoCd();
            if (wkInt != NullValueConstants.INT_NULL) {
                srchFlg[2] = SupportInfoReqBO.SEARCH_TYPE_ON;
            }
            wkInt = srchBo.getScCd();
            if (wkInt != NullValueConstants.INT_NULL) {
                srchFlg[3] = SupportInfoReqBO.SEARCH_TYPE_ON;
            }
            String wkStr = srchBo.getBillId();
            if (wkStr != null && wkStr.trim().length() > 0) {
                srchFlg[4] = SupportInfoReqBO.SEARCH_TYPE_ON;
            }
            wkInt = srchBo.getFloorCd();
            if (wkInt != NullValueConstants.INT_NULL) {
                srchFlg[5] = SupportInfoReqBO.SEARCH_TYPE_ON;
            }
            srchFlg[6] = SupportInfoReqBO.SEARCH_TYPE_ON;
            // 資産管理事務所
            wkInt = srchBo.getSisnkaiCd();
            if (wkInt != NullValueConstants.INT_NULL) {
                srchFlg[7] = SupportInfoReqBO.SEARCH_TYPE_ON;
            }
        }
        // 検索タイプを生成します。
        for (int j = 0; j < srchFlg.length; j++) {
            srchType = srchType + srchFlg[j];
        }
        return srchType;
    }

    /**
     * <p>[概 要] 実行機能名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }
}

/*
 * $Log: SupportInfoSearchCondSetupInitBC.java,v $
 * Revision 1.2  2017/06/01 00:50:58  chin
 * III-V1-5-1 変更 コーディング完了
 *
 */
package jp.co.ntt_f.ops.operation.bizcomponent.support.alarm.systemalarmsetup;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.AbstractLogHelper;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.common.bizcomponent.alarm.SComAlarmInfoListDAO;
import jp.co.ntt_f.ops.common.bizcomponent.alarm.SComAlarmKindListDAO;
import jp.co.ntt_f.ops.common.bizcomponent.alarm.SComCorrespondProgListDAO;
import jp.co.ntt_f.ops.common.bizcomponent.alarm.SComEstabKindListDAO;
import jp.co.ntt_f.ops.common.bizcomponent.alarm.SComKeiSokuInfoDAO;
import jp.co.ntt_f.ops.common.bizcomponent.alarm.SComKeihoSikibetsuDAO;
import jp.co.ntt_f.ops.common.bizcomponent.monitorcooperdat.SComBillDataBO;
import jp.co.ntt_f.ops.common.bizcomponent.monitorcooperdat.SComBillDataDAO;
import jp.co.ntt_f.ops.common.bizcomponent.monitorcooperdat.SComEquipDataBC;
import jp.co.ntt_f.ops.common.bizcomponent.monitorcooperdat.SComEquipDataBO;
import jp.co.ntt_f.ops.common.bizcomponent.monitorcooperdat.SComFloorDataBC;
import jp.co.ntt_f.ops.common.bizcomponent.monitorcooperdat.SComFloorDataBO;
import jp.co.ntt_f.ops.common.bizcomponent.monitorcooperdat.SComMonitoringAreaBC;
import jp.co.ntt_f.ops.common.bizcomponent.monitorcooperdat.SComMonitoringAreaBO;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComNoticeTermListDAO;
import jp.co.ntt_f.ops.common.constants.AlmStEdFlgConstants;
import jp.co.ntt_f.ops.common.constants.KansiFlagConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.common.SComMonitorCooperDataBO;
import jp.co.ntt_f.ops.message.cs.support.alarm.systemalarmsetup.SystemAlarmSetupReqBO;
import jp.co.ntt_f.ops.message.cs.support.alarm.systemalarmsetup.SystemAlarmSetupResBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.coresssharesrch.SupaheadSearchListGetResBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandler;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] システムアラーム設定画面表示の業務ロジッククラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/09/11 CWK2-0092FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 俊輝 初版
 * @author 2006/09/11 山口 優 CWK2-0092FC2 対応
 */
public class SystemAlarmSetupInitBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SystemAlarmSetupInitBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(SystemAlarmSetupInitBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "システムアラーム設定画面表示業務ロジッククラス";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "SystemAlarmSetupInitBC";

    /**
     * 半角スペースです。
     */
    private static final String SPACE_HAN = " ";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SystemAlarmSetupInitBC(BusinessComponentContext context) {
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

        if (MHH.isDebug()) {
            MHH.debug("*** システムアラーム設定初期検索処理実行 SystemAlarmSetupInitBC ***");
        }

        // 要求電文の取得
        SystemAlarmSetupReqBO req = (SystemAlarmSetupReqBO) context
                .get(ICsMessage.REQUEST_MESSAGE_KEY);

        // レスポンスBO
        SystemAlarmSetupResBO res = new SystemAlarmSetupResBO(req);

        try {
            // コネクションの取得をします。
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // ビル検索BOクラスのインスタンスを作成します。
            SComMonitorCooperDataBO cooperBo = new SComMonitorCooperDataBO(req);

            // 東西識別コード
            cooperBo.setOpssbtCd(req.getOpssbtCd());

            // 検索種別
            int initFlg = req.getInitFlg();
            String srchType = req.getSrchType();
            String sitenFlg = srchType.substring(0, 1);
            String eigyoFlg = srchType.substring(1, 2);
            String scFlg = srchType.substring(2, 3);
            String billFlg = srchType.substring(3, 4);
            String floorFlg = srchType.substring(4, 5);
            String equipFlg = srchType.substring(5, 6);
            String sisanFlg = srchType.substring(6, 7);
            String sotiGnFlg = srchType.substring(7, 8);
            String sotiKndGnFlg = srchType.substring(8, 9);

            // 東西識別コード（エリア検索範囲用）
            if (req.getOpssbtCd() != NullValueConstants.INT_NULL) {
                cooperBo.setOpssbtCd(req.getOpssbtCd());
            }

            // 監視区域情報BOを生成します。
            SComMonitoringAreaBO areaBO = new SComMonitoringAreaBO(req);
            // 個別監視フラグ
            areaBO.setKansiFlg(KansiFlagConstants.BASIC);
            // 激甚状態フラグ
            areaBO.setGekijinFlg(req.getGekijinFlg());
            // ブロック支店存在フラグ
            areaBO.setSitenFlg(req.getSitenFlg());
            // 全国フラグの設定
            areaBO.setAllOpcFlg(req.isAllAreasClient());
            // 現用でないデータ検索フラグの設定
            areaBO.setInvalidDataGetFlg(false);

            // エリア情報をセット
            areaBO.setSitenCd(req.getSitenCd());
            areaBO.setEigyoCd(req.getEigyoCd());
            areaBO.setScCd(req.getScCd());

            // エリア～ＳＣまでのリストを一括で取ります。
            SComMonitoringAreaBO areaResBO = null;
            if (!sitenFlg.equals(SystemAlarmSetupReqBO.SEARCH_TYPE_0)
                    || !eigyoFlg.equals(SystemAlarmSetupReqBO.SEARCH_TYPE_0)
                    || !scFlg.equals(SystemAlarmSetupReqBO.SEARCH_TYPE_0)) {
                context.put(ICsMessage.REQUEST_MESSAGE_KEY, areaBO);
                SComMonitoringAreaBC co = new SComMonitoringAreaBC(context);
                co.action();

                // 結果電文をコンポーネントコンテキストに格納
                areaResBO = (SComMonitoringAreaBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
            }

            // エリア情報の取得
            if (!sitenFlg.equals(SystemAlarmSetupReqBO.SEARCH_TYPE_0)) {
                setBlockBranch(res, areaResBO.getSitenList());
            }

            // 県域情報の取得
            if (!eigyoFlg.equals(SystemAlarmSetupReqBO.SEARCH_TYPE_0)) {
                setEigyoCdList(res, areaResBO.getEigyoList());
            }

            // サービスセンタの取得
            if (!scFlg.equals(SystemAlarmSetupReqBO.SEARCH_TYPE_0)) {
                setServCntInfoList(res, areaResBO.getScList());
            }

            // 共通検索BOクラスのインスタンスを作成します。
            cooperBo.setSitenKeyCd(req.getSitenCd());
            cooperBo.setEigyoKeyCd(req.getEigyoCd());
            cooperBo.setScKeyCd(req.getScCd());
            cooperBo.setInvalidDataGetFlg(false);

            // ビルの取得
            cooperBo.setScKeyCd(req.getScCd());
            if (!billFlg.equals(SystemAlarmSetupReqBO.SEARCH_TYPE_0)) {
                setBillList(conn, res, cooperBo);
            }

            // フロアの取得
            cooperBo.setBillKeyId(req.getBillId());
            if (!floorFlg.equals(SystemAlarmSetupReqBO.SEARCH_TYPE_0)) {
                SComFloorDataBO floorBo = new SComFloorDataBO(cooperBo);
                setFloorList(conn, res, floorBo, context);
            }

            // 設備・号器の取得
            cooperBo.setFloorKeyCd(req.getFloorCd());
            if (!equipFlg.equals(SystemAlarmSetupReqBO.SEARCH_TYPE_0)) {
                SComEquipDataBO equipBO = new SComEquipDataBO(cooperBo);
                setEquipList(conn, res, equipBO, context);
            }

            // 資産管理会社の取得
            if (!sisanFlg.equals(SystemAlarmSetupReqBO.SEARCH_TYPE_0)) {
                SystemAlarmSetupReqBO sisanBO = new SystemAlarmSetupReqBO(req);

                // 対応装置種別コードの取得
                int taiouKindCd = NullValueConstants.INT_NULL;
                if (sisanFlg.equals(SystemAlarmSetupReqBO.SEARCH_TYPE_2)) {
                    taiouKindCd = getTaiouKindCd(res, req);
                } else {
                    taiouKindCd = req.getTaiouKind();
                }
                if (taiouKindCd != NullValueConstants.INT_NULL) {
                    sisanBO.setSotiId(req.getSotiId());
                    sisanBO.setTaiouKind(taiouKindCd);
                }
                sisanBO.setSisnkaiCd(req.getSisnkaiCd());
                List sisanKaiList = (new SystemAlarmSetupPortMngDAO()).getList(
                        conn, sisanBO);
                res.setMngCompResultList(sisanKaiList);
            }

            // 設備群の取得
            if (!sotiGnFlg.equals(SystemAlarmSetupReqBO.SEARCH_TYPE_0)) {
                SystemAlarmSetupReqBO sotiGnBO = new SystemAlarmSetupReqBO(req);

                // 対応装置種別コードの取得
                int taiouKindCd = NullValueConstants.INT_NULL;
                if (sisanFlg.equals(SystemAlarmSetupReqBO.SEARCH_TYPE_2)) {
                    taiouKindCd = getTaiouKindCd(res, req);
                } else {
                    taiouKindCd = req.getTaiouKind();
                }
                sotiGnBO.setSotiId(req.getSotiId());
                sotiGnBO.setTaiouKind(taiouKindCd);
                sotiGnBO.setSotignCd(req.getSotignCd());
                List sotiGnList = (new SystemAlarmSetupEquipGroupDAO())
                        .getList(conn, sotiGnBO);
                res.setEquiGroupResultList(sotiGnList);
            }

            // 設備種別群の取得
            if (!sotiKndGnFlg.equals(SystemAlarmSetupReqBO.SEARCH_TYPE_0)) {
                SystemAlarmSetupReqBO sotiKndGnBO = new SystemAlarmSetupReqBO(
                        req);
                sotiKndGnBO.setSotiId(req.getSotiId());
                sotiKndGnBO.setTaiouKind(req.getTaiouKind());
                sotiKndGnBO.setSotignCd(req.getSotignCd());
                List sotiKndGnList = (new SystemAlarmSetupEquipKindGrDAO())
                        .getList(conn, sotiKndGnBO);
                res.setEquiKndGroupResultList(sotiKndGnList);
            }

            // 初期表示の場合のみ、下記のリストを取得します。
            if (initFlg == 0) {
                // 通知端末
                List termKindList = (new SComNoticeTermListDAO()).getList(conn);
                res.setTermIdResultList(termKindList);
                // 設定種別
                List seteiSyubetuList = (new SComEstabKindListDAO())
                        .getList(conn);
                res.setSeteiSyubetuResultList(seteiSyubetuList);
                // 対応進捗
                List taiouShintyoku = (new SComCorrespondProgListDAO())
                        .getList(conn);
                res.setTaiouSyintyokuResultList(taiouShintyoku);

                // 警報種別CD
                res.setSetItem11ResultList((new SComAlarmKindListDAO())
                        .getList(conn));

                // 対応進捗区分CD
                res.setSetItem14ResultList(taiouShintyoku);

                // 警報内容CD
                List keihoInfo = (new SComAlarmInfoListDAO()).getList(conn);
                res.setSetItem21ResultList(keihoInfo);

                // 計測内容CD
                res.setSetItem22ResultList((new SComKeiSokuInfoDAO())
                        .getList(conn));

                // 警報内容CD（マクロ）
                res.setSetItem23ResultList(keihoInfo);

                // 固定値（開始／完了）
                List item24List = new ArrayList();
                Map item24Map = new HashMap();
                item24Map.put(SystemAlarmSetupResBO.CD, Integer
                        .toString(AlmStEdFlgConstants.FLG_KAISHI));
                item24Map.put(SystemAlarmSetupResBO.NM, "開始");
                item24List.add(item24Map);

                item24Map = new HashMap();
                item24Map.put(SystemAlarmSetupResBO.CD, Integer
                        .toString(AlmStEdFlgConstants.FLG_KANRYO));
                item24Map.put(SystemAlarmSetupResBO.NM, "完了");
                item24List.add(item24Map);
                res.setSetItem24ResultList(item24List);

                // 警報識別詳細内容
                res.setSetItem3ResultList((new SComKeihoSikibetsuDAO())
                        .getList(conn));
            }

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
     * @param res 返却用メッセージオブジェクト
     * @return 検索結果
     * @param context 共有オブジェクト格納オブジェクト
     * @throws SQLException DB操作失敗時
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private boolean setEquipList(DBConnection conn, SystemAlarmSetupResBO res,
            SComEquipDataBO req, BusinessComponentContext context)
            throws SQLException, BusinessComponentException,
            EscapeBusinessComponentException {
        boolean noDataFound = false;

        // 検索実行
        // 結果電文をコンポーネントコンテキストに格納
        context.put(ICsMessage.REQUEST_MESSAGE_KEY, req);
        SComEquipDataBC co = new SComEquipDataBC(context);
        co.action();

        // 結果電文をコンポーネントコンテキストに格納
        SComEquipDataBO equipData = (SComEquipDataBO) context
                .get(ICsMessage.RESPONSE_MESSAGE_KEY);

        String code;
        String view;
        String sotNm1;
        String sotNm2;
        String goki;
        String setubi;
        Integer taiou;

        // 取得した結果を返却用メッセージにセットする
        List result = equipData.getResult();
        List rtn = new ArrayList();
        if (result != null && result.size() > 0) {
            noDataFound = false;
            for (int index = 0; index < result.size(); index++) {

                code = equipData.getSoutiId(index);
                taiou = new Integer(equipData.getTaiouSotisbtCd(index));

                // 設備・号器の編集
                sotNm1 = equipData.getSotNm1(index);
                sotNm2 = StringUtil.toEmptyString(equipData.getSotNm2(index));
                goki = Integer.toString(equipData.getGoki(index));

                setubi = StringUtil.rightPadding((sotNm1 + SPACE_HAN + sotNm2), SPACE_HAN, 62);
                goki = StringUtil.leftPadding(goki, SPACE_HAN, 4);

                view = setubi + goki;

                HashMap row = new HashMap();
                row.put(SystemAlarmSetupResBO.SOTI_ID, code);
                row.put(SystemAlarmSetupResBO.SOTI_GOKI, view);
                row.put(SystemAlarmSetupResBO.TAIOU_SOTI_SHUBETU_CODE, taiou);
                rtn.add(row);
            }
        } else {
            noDataFound = true;
        }
        res.setSetubiResultList(rtn);
        return noDataFound;
    }

    /**
     * <p>[概 要] フロア情報を返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param req リクエストメッセージオブジェクト
     * @param res 返却用メッセージオブジェクト
     * @param context 共有オブジェクト格納オブジェクト
     * @return 検索結果
     * @throws SQLException DB操作失敗時
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private boolean setFloorList(DBConnection conn, SystemAlarmSetupResBO res,
            SComFloorDataBO req, BusinessComponentContext context)
            throws SQLException, BusinessComponentException,
            EscapeBusinessComponentException {

        boolean noDataFound = false;

        //メッセージID格納

        // 結果電文をコンポーネントコンテキストに格納
        context.put(ICsMessage.REQUEST_MESSAGE_KEY, req);
        SComFloorDataBC co = new SComFloorDataBC(context);
        co.action();

        // 結果電文をコンポーネントコンテキストに格納
        SComFloorDataBO floorData = (SComFloorDataBO) context
                .get(ICsMessage.RESPONSE_MESSAGE_KEY);

        Integer code;
        String view;

        // 取得した結果を返却用メッセージにセットする
        List result = floorData.getResult();
        List rtn = new ArrayList();
        if (result != null && result.size() > 0) {
            noDataFound = false;
            for (int index = 0; index < result.size(); index++) {

                code = new Integer(floorData.getFloorCd(index));
                view = floorData.getFloorNm(index);

                HashMap row = new HashMap();
                row.put(SystemAlarmSetupResBO.FLOOR_CD, code);
                row.put(SystemAlarmSetupResBO.FLOOR_NM, view);
                rtn.add(row);
            }
        } else {
            noDataFound = true;
        }
        res.setFloorResultList(rtn);
        return noDataFound;
    }

    /**
     * <p>[概 要] ビル情報を返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param req リクエストメッセージオブジェクト
     * @param res 返却用メッセージオブジェクト
     * @return 検索結果
     * @throws SQLException DB操作失敗時
     */
    private boolean setBillList(DBConnection conn, SystemAlarmSetupResBO res,
            SComMonitorCooperDataBO req) throws SQLException {

        boolean noDataFound = false;

        // 検索実行
        SComBillDataDAO dao = new SComBillDataDAO();
        SComBillDataBO billData = dao.getResult(conn, req);

        String code;
        String view;

        // 取得した結果を返却用メッセージにセットする
        List result = billData.getResult();
        List rtn = new ArrayList();
        if (result != null && result.size() > 0) {
            noDataFound = false;
            for (int index = 0; index < result.size(); index++) {
                code = billData.getBillId(index).trim();
                view = billData.getBuildingName(index);

                HashMap row = new HashMap();
                row.put(SystemAlarmSetupResBO.BILL_ID, code);
                row.put(SystemAlarmSetupResBO.BILL_NM, view);
                rtn.add(row);
            }
        } else {
            noDataFound = true;
        }
        res.setBilResultList(rtn);
        return noDataFound;
    }

    /**
     * <p>[概 要] サービスセンタ情報を返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param res 返却用メッセージオブジェクト
     * @param dataList データリスト
     */
    private void setServCntInfoList(SystemAlarmSetupResBO res, List dataList) {

        List rtn = new ArrayList();
        if (dataList != null && dataList.size() > 0) {
            for (int index = 0; index < dataList.size(); index++) {
                Map wkMap = (Map) dataList.get(index);
                Map row = new HashMap();
                row.put(SupaheadSearchListGetResBO.EIGYO_CD, wkMap.get(SComMonitoringAreaBO.EIGYO_CD));
                row.put(SupaheadSearchListGetResBO.SC_CD, wkMap.get(SComMonitoringAreaBO.SC_CD));
                row.put(SupaheadSearchListGetResBO.SC_NM, wkMap.get(SComMonitoringAreaBO.SC_NM));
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
    private void setEigyoCdList(SystemAlarmSetupResBO res, List dataList) {

        // 取得した結果を返却用メッセージにセットする
        List rtn = new ArrayList();
        if (dataList != null && dataList.size() > 0) {
            for (int index = 0; index < dataList.size(); index++) {
                Map wkMap = (Map) dataList.get(index);
                Map row = new HashMap();
                row.put(SupaheadSearchListGetResBO.EIGYO_CD, wkMap.get(SComMonitoringAreaBO.EIGYO_CD));
                row.put(SupaheadSearchListGetResBO.EIGYO_NM, wkMap.get(SComMonitoringAreaBO.EIGYO_NM));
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
    private void setBlockBranch(SystemAlarmSetupResBO res, List dataList) {

        // 取得した結果を返却用メッセージにセットする
        List rtn = new ArrayList();
        if (dataList != null && dataList.size() > 0) {
            for (int index = 0; index < dataList.size(); index++) {
                Map wkMap = (Map) dataList.get(index);
                Map row = new HashMap();
                row.put(SupaheadSearchListGetResBO.SITEN_CD, wkMap.get(SComMonitoringAreaBO.SITEN_CD));
                row.put(SupaheadSearchListGetResBO.SITEN_NM, wkMap.get(SComMonitoringAreaBO.SITEN_NM));
                row.put(SupaheadSearchListGetResBO.OPSSBT_CD, wkMap.get(SComMonitoringAreaBO.OPSSBT_CD));
                rtn.add(row);
            }
        }
        res.setAreaResultList(rtn);
    }

    /**
     * <p>[概 要] 検索条件をクリアする。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param resBo 返却用メッセージオブジェクト
     * @param reqBo リクエストメッセージオブジェクト
     * @return 対応装置種別CD
     */
    private int getTaiouKindCd(SystemAlarmSetupResBO resBo,
            SystemAlarmSetupReqBO reqBo) {
        int taiouKindCd = NullValueConstants.INT_NULL;
        String keySotiId = null;
        List sotiList = resBo.getSetubiResultList();

        if (sotiList != null && sotiList.size() > 0
                && reqBo.getSotiId() != null) {
            keySotiId = reqBo.getSotiId().trim();
            for (int i = 0; i < sotiList.size(); i++) {
                Map wkmap = (Map) sotiList.get(i);
                String sotiId = (String) wkmap
                        .get(SystemAlarmSetupResBO.SOTI_ID);
                if (sotiId != null && keySotiId.equals(sotiId.trim())) {
                    String strTaiouCd = wkmap.get(
                            SystemAlarmSetupResBO.TAIOU_SOTI_SHUBETU_CODE)
                            .toString();
                    taiouKindCd = Integer.parseInt(strTaiouCd);
                    break;
                }
            }
        }
        return taiouKindCd;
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
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context) throws BusinessComponentException,
            EscapeBusinessComponentException {
        if (MHH.isDebug()) {
            MHH.debug("Start [" + CLASS_NAME + "] " + FUNCTION_NAME);
            MHH.debug("req:" + context.get(ICsMessage.REQUEST_MESSAGE_KEY));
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
//    protected void doCatch(BusinessComponentContext context, Exception e) throws BusinessComponentException,
//            EscapeBusinessComponentException {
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
    protected void fin(BusinessComponentContext context) throws BusinessComponentException,
            EscapeBusinessComponentException {
        if (MHH.isDebug()) {
            MHH.debug("res:" + context.get(ICsMessage.RESPONSE_MESSAGE_KEY));
            MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }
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
}

/*
 * $Log: SystemAlarmSetupInitBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
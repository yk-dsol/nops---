package jp.co.ntt_f.ops.operation.bizcomponent.general.bilsrch.bilsrch;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.monitorcooperdat.SComBlockDataBO;
import jp.co.ntt_f.ops.common.bizcomponent.monitorcooperdat.SComBlockDataDAO;
import jp.co.ntt_f.ops.common.bizcomponent.monitorcooperdat.SComMonitoringAreaBC;
import jp.co.ntt_f.ops.common.bizcomponent.monitorcooperdat.SComMonitoringAreaBO;
import jp.co.ntt_f.ops.common.bizcomponent.monitorcooperdat.SComPortManageCompDAO;
import jp.co.ntt_f.ops.common.bizcomponent.monitorcooperdat.SComPortManageCompDataBO;
import jp.co.ntt_f.ops.common.bizcomponent.monitorcooperdat.SComPreregiDataBO;
import jp.co.ntt_f.ops.common.bizcomponent.monitorcooperdat.SComPreregiDataDAO;
import jp.co.ntt_f.ops.common.bizcomponent.monitorcooperdat.SComServcntDataBO;
import jp.co.ntt_f.ops.common.bizcomponent.monitorcooperdat.SComServcntDataDAO;
import jp.co.ntt_f.ops.common.constants.KansiFlagConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.common.SComMonitorCooperDataBO;
import jp.co.ntt_f.ops.message.cs.general.bilsrch.bilsrch.BilDataReqBO;
import jp.co.ntt_f.ops.message.cs.general.bilsrch.bilsrch.BilDataResBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] ビル情報検索初期処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/03/03 v2_2-49 修正。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 俊輝
 * @author 田中 正晃 v2_2-49 修正
 */
public class BilSrchInitBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BilSrchInitBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 検索結果がゼロ件だった場合のメッセージIDです。
     */
    private static final String SEARCH_RESULT_ZERO = "CZ00106";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ビル情報検索初期処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(BilSrchInitBC.class);

    /**
     * ブロック支店CDです。
     */
    private int areaCd = NullValueConstants.INT_NULL;

    /**
     * 県域支店CDです。
     */
    private int preRegCd = NullValueConstants.INT_NULL;

    /**
     * サービスセンタCDです。
     */
    private int servCntCd = NullValueConstants.INT_NULL;

    /**
     * 東西OPC判別フラグです。
     */
    private int weOpcFlg = NullValueConstants.INT_NULL;

    /**
     * 検索種別です。
     */
    private String srchType = null;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考]特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public BilSrchInitBC(BusinessComponentContext context) {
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

        // リクエストBO
        BilDataReqBO req = null;
        // レスポンスBO
        BilDataResBO res = null;

        boolean result = false;

        try {
            // コネクションの取得をします。
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);
            // 電文からリクエストBOを取得します。
            req = (BilDataReqBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
            res = new BilDataResBO(req);

            // 入力データを取得します。
            srchType = req.getSrchType();
            areaCd = req.getSitenCd();
            preRegCd = req.getEigyoCd();
            servCntCd = req.getScCd();

            // 入力条件を結果メッセージに返します。
            res.setSrchType(srchType);
            res.setSitenCd(areaCd);
            res.setEigyoCd(preRegCd);
            res.setScCd(servCntCd);
            res.setSisnkaiCd(req.getSisnkaiCd());
            res.setBillNm(req.getBillNm());

            weOpcFlg = req.getWeOpcFlg();
            if (weOpcFlg == BilDataReqBO.WEOPC_FLG_INDIVIDUAL
                    || weOpcFlg == BilDataReqBO.WEOPC_FLG_BASIC) {
                // 東西OPC判別フラグが個別、基本の場合

                // コンテキストに登録します。
                context.put(ICsMessage.REQUEST_MESSAGE_KEY, getSComMonitoringAreaBO(req));

                // 個別監視区域情報取得処理を呼び出します。
                SComMonitoringAreaBC sbc = new SComMonitoringAreaBC(context);
                sbc.action();

                // 共通クラスからの返却値を取得します。
                SComMonitoringAreaBO areaResBo = (SComMonitoringAreaBO)context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

                // 結果メッセージに検索パターンをセットします。
                res.setSrchPattern(areaResBo.getSrchPattern());

                // エリア情報を取得します。
                result = getSComMonitoringArea(conn, res, req, areaResBo);

            } else {
                // 東西OPC判別フラグが個別、基本以外の場合

                // エリア情報を取得します。
                result = getSComMonitorCooperData(conn, res, req);
            }

            if (!result) {
                // エラー電文
                res.setDialogMessageId(SEARCH_RESULT_ZERO);
                res.setDialogMessage(MessageHandlerUtil
                        .getMessage(SEARCH_RESULT_ZERO));
                res.setProcessResult(BilDataResBO.RESULT_NO_AREA_DATA);

                // エラー電文セット(コンポーネントコンテキスト)
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
                throw new EscapeBusinessComponentException();
            }

            // 検索結果が存在すれば、正常
            res.setProcessResult(ProcessResultConstants.NORMAL);
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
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
     * <p>[概 要] 共通機能を使用して情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param req リクエストメッセージオブジェクト
     * @param res 返却用メッセージオブジェクト
     * @return 検索結果
     * @throws SQLException SQL例外
     */
    private boolean getSComMonitorCooperData(DBConnection conn, BilDataResBO res,
            BilDataReqBO req) throws SQLException {

        boolean noDataFound = false;

        // ビル検索BOクラスのインスタンスを作成します。
        SComMonitorCooperDataBO cooperBo = new SComMonitorCooperDataBO();

        // 業拡フラグのセット
        cooperBo.setGykknsFlg(req.getGyokakuFlg());

        // 東西OPC識別CDのセット
        int opssbtCd = NullValueConstants.INT_NULL;
        if (weOpcFlg == BilDataReqBO.WEOPC_FLG_EAST || weOpcFlg == BilDataReqBO.WEOPC_FLG_WEST) {
            opssbtCd = weOpcFlg;
        }
        cooperBo.setOpssbtCd(opssbtCd);

        // ブロック支店CD
        int sitenCd = req.getSitenCd();
        // 県域支店CD
        int eigyoCd = req.getEigyoCd();
        // サービスセンタCD
        int scCd = req.getScCd();

        String sitenFlg = srchType.substring(0, 1);
        String eigyoFlg = srchType.substring(1, 2);
        String scFlg = srchType.substring(2, 3);
        String ssankaiFlg = srchType.substring(3, 4);

        // エリア情報の取得
        if (!sitenFlg.equals("0")) {
            // ブロック支店CDのセット
            // v2_2-49 削除行
            //cooperBo.setSitenKeyCd(sitenCd);
            noDataFound = setBlockBranch(conn, res, cooperBo);
        }

        // 取得できない場合、エラーを返します。
        if (noDataFound) {
            // エラーを返します。
            return false;
        }

        // 県域情報の取得
        if (!eigyoFlg.equals("0")) {
            // 検索条件（ブロックCD、県域CD、サービスセンタCD）のクリア
            clearSrchInfo(cooperBo);
            // ブロック支店CDのセット
            cooperBo.setSitenKeyCd(sitenCd);
            setPreregi(conn, res, cooperBo);
        }

        // サービスセンタの取得
        if (!scFlg.equals("0")) {
            // 検索条件（ブロックCD、県域CD、サービスセンタCD）のクリア
            clearSrchInfo(cooperBo);
            // ブロック支店CDのセット
            cooperBo.setSitenKeyCd(sitenCd);
            if (scFlg.equals("2")) {
                // 県域支店CDのセット
                cooperBo.setEigyoKeyCd(eigyoCd);
            }
            setServcnt(conn, res, cooperBo);
        }

        // 資産管理会社の取得
        if (!ssankaiFlg.equals("0")) {
            clearSrchInfo(cooperBo);
            // ブロック支店CDのセット
            cooperBo.setSitenKeyCd(sitenCd);
            if (ssankaiFlg.equals("2")) {
                // 県域支店CDのセット
                cooperBo.setEigyoKeyCd(eigyoCd);
            } else if (ssankaiFlg.equals("3")) {
                // 県域支店CDのセット
                cooperBo.setEigyoKeyCd(eigyoCd);
                // サービスセンタCDのセット
                cooperBo.setScKeyCd(scCd);
            }
            setMngComp(conn, res, cooperBo);
        }

        // 正常終了を返します。
        return true;
    }


    /**
     * <p>[概 要] 資産管理会社情報を返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param req リクエストメッセージオブジェクト
     * @param res 返却用メッセージオブジェクト
     * @return 検索結果
     * @throws SQLException DB操作失敗時
     */
    private boolean setMngComp(DBConnection conn, BilDataResBO res,
            SComMonitorCooperDataBO req) throws SQLException {

        boolean noDataFound = false;
        // 検索実行
        SComPortManageCompDAO mngCompDao = new SComPortManageCompDAO();
        SComPortManageCompDataBO mngCompBo = mngCompDao.getResult(conn, req);

        Integer mngCompCd;
        String mngCompNm;

        // 取得した結果を返却用メッセージにセットする。
        List result = mngCompBo.getResult();
        List rtn = new ArrayList();
        if (result != null && result.size() > 0) {
            noDataFound = false;
            for (int index = 0; index < result.size(); index++) {
                mngCompCd = new Integer(mngCompBo.getSisnkaiCd(index));
                mngCompNm = mngCompBo.getSisnkaiNm(index);

                HashMap row = new HashMap();
                row.put(BilDataResBO.SISNKAI_CD, mngCompCd);
                row.put(BilDataResBO.SISNKAI_NM, mngCompNm);
                rtn.add(row);
            }
        } else {
            noDataFound = true;
        }
        res.setMngCompResultList(rtn);
        return noDataFound;
    }


    /**
     * <p>[概 要] サービスセンタ情報を返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param req リクエストメッセージオブジェクト
     * @param res 返却用メッセージオブジェクト
     * @return 検索結果
     * @throws SQLException DB操作失敗時
     */
    private boolean setServcnt(DBConnection conn, BilDataResBO res,
            SComMonitorCooperDataBO req) throws SQLException {

        boolean noDataFound = false;
        // 検索実行
        SComServcntDataDAO dao = new SComServcntDataDAO();
        SComServcntDataBO servcntData = dao.getResult(conn, req);

        Integer eigyoCd;
        Integer servcntCd;
        String servcntNm;

        // 取得した結果を返却用メッセージにセットする。
        List result = servcntData.getResult();
        List rtn = new ArrayList();
        HashMap wkMap = null;
        if (result != null && result.size() > 0) {
            noDataFound = false;
            for (int index = 0; index < result.size(); index++) {
                wkMap = (HashMap) result.get(index);
                eigyoCd = (Integer) wkMap.get(SComServcntDataBO.EIGYO_CD);

                servcntCd = new Integer(servcntData.getScCd(index));
                servcntNm = servcntData.getScNm(index);

                HashMap row = new HashMap();
                row.put(BilDataResBO.EIGYO_CD, eigyoCd);
                row.put(BilDataResBO.SC_CD, servcntCd);
                row.put(BilDataResBO.SC_NM, servcntNm);
                rtn.add(row);
            }
        } else {
            noDataFound = true;
        }
        res.setServCntResultList(rtn);
        return noDataFound;
    }


    /**
     * <p>[概 要] 県域情報を返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param req リクエストメッセージオブジェクト
     * @param res 返却用メッセージオブジェクト
     * @return 検索結果
     * @throws SQLException DB操作失敗時
     */
    private boolean setPreregi(DBConnection conn, BilDataResBO res,
            SComMonitorCooperDataBO req) throws SQLException {

        boolean noDataFound = false;
        // 検索実行
        SComPreregiDataDAO dao = new SComPreregiDataDAO();
        SComPreregiDataBO preregiData = dao.getResult(conn, req);

        Integer eigyoCd;
        String eigyoNm;

        // 取得した結果を返却用メッセージにセットする。
        List result = preregiData.getResult();
        List rtn = new ArrayList();
        if (result != null && result.size() > 0) {
            noDataFound = false;
            for (int index = 0; index < result.size(); index++) {
                eigyoCd = new Integer(preregiData.getEigyoCd(index));
                eigyoNm = preregiData.getEigyoNm(index);

                HashMap row = new HashMap();
                row.put(BilDataResBO.EIGYO_CD, eigyoCd);
                row.put(BilDataResBO.EIGYO_NM, eigyoNm);
                rtn.add(row);
            }
        } else {
            noDataFound = true;
        }
        res.setPreRegResultList(rtn);
        return noDataFound;
    }


    /**
     * <p>[概 要] ブロック支店情報を返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param req リクエストメッセージオブジェクト
     * @param res 返却用メッセージオブジェクト
     * @return 検索結果
     * @throws SQLException DB操作失敗時
     */
    private boolean setBlockBranch(DBConnection conn, BilDataResBO res,
            SComMonitorCooperDataBO req) throws SQLException {

        boolean noDataFound = false;
        // 検索実行
        SComBlockDataDAO dao = new SComBlockDataDAO();
        SComBlockDataBO blockData = dao.getResult(conn, req);

        Integer sitenCode;
        Integer opsSbtCd;
        String sitenName;

        // 取得した結果を返却用メッセージにセットする。
        List result = blockData.getResult();
        List rtn = new ArrayList();
        if (result != null && result.size() > 0) {
            noDataFound = false;
            for (int index = 0; index < result.size(); index++) {
                sitenCode = new Integer(blockData.getSitenCd(index));
                opsSbtCd = new Integer(blockData.getOpssbtCd(index));
                sitenName = blockData.getSitenNm(index);

                HashMap row = new HashMap();
                row.put(BilDataResBO.SITEN_CD, sitenCode);
                row.put(BilDataResBO.OPSSBT_CD, opsSbtCd);
                row.put(BilDataResBO.SITEN_NM, sitenName);
                rtn.add(row);
            }
        } else {
            noDataFound = true;
        }
        res.setAreaResultList(rtn);
        return noDataFound;
    }


    /**
     * <p>[概 要] エリア情報取得用BOを使用して情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req リクエストメッセージオブジェクト
     * @return ビル検索BO
     */
    private SComMonitoringAreaBO getSComMonitoringAreaBO(BilDataReqBO req) {

        // 監視区域情報取得用BOを生成します。
        SComMonitoringAreaBO areaBo = new SComMonitoringAreaBO(req);

        // 全国フラグのセット
        areaBo.setAllOpcFlg(req.isAllOpcFlg());
        // 履歴対象フラグのセット
        areaBo.setInvalidDataGetFlg(req.isHistoryTargetFlg());

        // 個別監視フラグのセット
        int kanshiFlg = NullValueConstants.INT_NULL;
        if (weOpcFlg == BilDataReqBO.WEOPC_FLG_INDIVIDUAL) {
            kanshiFlg = KansiFlagConstants.INDIVIDUAL;
        } else {
            kanshiFlg = KansiFlagConstants.BASIC;
        }
        areaBo.setKansiFlg(kanshiFlg);

        // 業拡フラグのセット
        areaBo.setGykknsFlg(req.getGyokakuFlg());
        // 激甚状態のセット
        areaBo.setGekijinFlg(req.getGekijinFlg());
        // ブロック支店存在フラグのセット
        areaBo.setSitenFlg(req.getSitenFlg());
        // ブロック支店CDのセット
        areaBo.setSitenCd(req.getSitenCd());
        // 県域支店CDのセット
        areaBo.setEigyoCd(req.getEigyoCd());
        // サービスセンタCDのセット
        areaBo.setScCd(req.getScCd());

        if (MHH.isDebug()) {
            MHH.debug("###### エリア情報取得用BO ###### = " + areaBo.toString());
        }

        return areaBo;
    }


    /**
     * <p>[概 要] 監視区域情報のデータを使用して情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param res 返却用メッセージオブジェクト
     * @param req リクエストメッセージオブジェクト
     * @param areaResBo 監視区域情報のレスポンスメッセージオブジェクト
     * @return 検索結果
     * @throws SQLException SQL例外
     */
    private boolean getSComMonitoringArea(DBConnection conn, BilDataResBO res,
            BilDataReqBO req, SComMonitoringAreaBO areaResBo) throws SQLException {

        boolean noDataFound = false;

        String sitenFlg = srchType.substring(0, 1);
        String eigyoFlg = srchType.substring(1, 2);
        String scFlg = srchType.substring(2, 3);
        String ssankaiFlg = srchType.substring(3, 4);

        // エリア情報の取得
        noDataFound = false;
        if (!sitenFlg.equals("0")) {
            noDataFound = setBlockBranchArea(res, areaResBo);
        }

        // 取得できない場合、エラーを返します。
        if (noDataFound) {
            // エラーを返します。
            return false;
        }

        // 県域情報の取得
        if (!eigyoFlg.equals("0")) {
            setPreregiArea(res, areaResBo);
        }

        // サービスセンタの取得
        if (!scFlg.equals("0")) {
            setServcntArea(res, areaResBo);
        }

        // 資産管理会社の取得
        if (!ssankaiFlg.equals("0")) {
            setMngCompArea(conn, res, req, areaResBo);
        }

        // 正常終了を返します。
        return true;
    }


    /**
     * <p>[概 要] 資産管理会社情報を返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param res 返却用メッセージオブジェクト
     * @param req リクエストメッセージオブジェクト
     * @param areaResBo 監視区域情報のレスポンスメッセージオブジェクト
     * @throws SQLException DB操作失敗時
     * @return 検索結果
     */
    private boolean setMngCompArea(DBConnection conn, BilDataResBO res,
            BilDataReqBO req, SComMonitoringAreaBO areaResBo) throws SQLException {

        boolean noDataFound = false;

        // 取得格納クラス生成
        AsstManageCOInfoSrchInMonitorAreaBO bo = new AsstManageCOInfoSrchInMonitorAreaBO();
        bo.setGyokakuFlg(req.getGyokakuFlg());
        bo.setSitenCd(req.getSitenCd());
        bo.setEigyoCd(req.getEigyoCd());
        bo.setScCd(req.getScCd());
        bo.setTermId(req.getTermId());
        bo.setUserKbnCd(req.getUserKbnCd());
        bo.setHistoryTargetFlg(req.isHistoryTargetFlg());
        bo.setSrchPattern(areaResBo.getSrchPattern());

        // 検索処理実行
        AsstManageCOInfoSrchInMonitorAreaDAO dao = new AsstManageCOInfoSrchInMonitorAreaDAO(req.getUserId());
        List result = (List) dao.select(conn, bo);
        if (result.size() <= 0) {
            // 該当データ無しの場合
            noDataFound = true;
        }
        res.setMngCompResultList(result);

        return noDataFound;
    }


    /**
     * <p>[概 要] サービスセンタ情報を返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param res 返却用メッセージオブジェクト
     * @param areaResBo 監視区域情報のレスポンスメッセージオブジェクト
     * @return 検索結果
     */
    private boolean setServcntArea(BilDataResBO res,
            SComMonitoringAreaBO areaResBo) {

        boolean noDataFound = false;

        // 返却値取得用
        Integer servcntCd;
        String servcntNm;
        Integer eigyoCd;
        Integer sitenCode;


        // 取得した結果を返却用メッセージにセットする。
        List list = areaResBo.getScList();
        List rtn = new ArrayList();
        if (list != null && list.size() > 0) {
            noDataFound = false;
            for (int index = 0; index < list.size(); index++) {
                // 共通処理からの返却値
                HashMap areaRow = (HashMap)list.get(index);
                sitenCode = (Integer)areaRow.get(SComMonitoringAreaBO.SITEN_CD);
                eigyoCd = (Integer)areaRow.get(SComMonitoringAreaBO.EIGYO_CD);
                servcntCd = (Integer)areaRow.get(SComMonitoringAreaBO.SC_CD);
                servcntNm = (String)areaRow.get(SComMonitoringAreaBO.SC_NM);

                if (areaCd == NullValueConstants.INT_NULL
                        || areaCd == sitenCode.intValue()) {
                    // 返却用メッセージ
                    HashMap row = new HashMap();
                    row.put(BilDataResBO.EIGYO_CD, eigyoCd);
                    row.put(BilDataResBO.SC_CD, servcntCd);
                    row.put(BilDataResBO.SC_NM, servcntNm);
                    rtn.add(row);
                }
            }
        } else {
            noDataFound = true;
        }
        res.setServCntResultList(rtn);
        return noDataFound;
    }


    /**
     * <p>[概 要] 県域情報を返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param res 返却用メッセージオブジェクト
     * @param areaResBo 監視区域情報のレスポンスメッセージオブジェクト
     * @return 検索結果
     */
    private boolean setPreregiArea(BilDataResBO res,
            SComMonitoringAreaBO areaResBo) {

        boolean noDataFound = false;

        // 返却値取得用
        Integer eigyoCd;
        String eigyoNm;

        // 取得した結果を返却用メッセージにセットする。
        List list = areaResBo.getEigyoList();
        List rtn = new ArrayList();
        if (list != null && list.size() > 0) {
            noDataFound = false;
            for (int index = 0; index < list.size(); index++) {
                // 共通処理からの返却値
                HashMap areaRow = (HashMap)list.get(index);
                eigyoCd = (Integer)areaRow.get(SComMonitoringAreaBO.EIGYO_CD);
                eigyoNm = (String)areaRow.get(SComMonitoringAreaBO.EIGYO_NM);

                // 返却用メッセージ
                HashMap row = new HashMap();
                row.put(BilDataResBO.EIGYO_CD, eigyoCd);
                row.put(BilDataResBO.EIGYO_NM, eigyoNm);
                rtn.add(row);
            }
        } else {
            noDataFound = true;
        }
        res.setPreRegResultList(rtn);
        return noDataFound;
    }


    /**
     * <p>[概 要] ブロック支店情報を返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param res 返却用メッセージオブジェクト
     * @param areaResBo 監視区域情報のレスポンスメッセージオブジェクト
     * @return 検索結果
     */
    private boolean setBlockBranchArea(BilDataResBO res,
            SComMonitoringAreaBO areaResBo) {

        boolean noDataFound = false;

        // 返却値取得用
        Integer sitenCode;
        Integer opsSbtCd;
        String sitenName;

        // 取得した結果を返却用メッセージにセットする。
        List list = areaResBo.getSitenList();
        List rtn = new ArrayList();
        if (list != null && list.size() > 0) {
            noDataFound = false;
            for (int index = 0; index < list.size(); index++) {
                // 共通処理からの返却値
                HashMap areaRow = (HashMap)list.get(index);
                sitenCode = (Integer)areaRow.get(SComMonitoringAreaBO.SITEN_CD);
                opsSbtCd = (Integer)areaRow.get(SComMonitoringAreaBO.OPSSBT_CD);
                sitenName = (String)areaRow.get(SComMonitoringAreaBO.SITEN_NM);

                // 返却用メッセージ
                HashMap row = new HashMap();
                row.put(BilDataResBO.SITEN_CD, sitenCode);
                row.put(BilDataResBO.OPSSBT_CD, opsSbtCd);
                row.put(BilDataResBO.SITEN_NM, sitenName);
                rtn.add(row);
            }
        } else {
            noDataFound = true;
        }
        res.setAreaResultList(rtn);
        return noDataFound;
    }


    /**
     * <p>[概 要] 検索条件をクリアする。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param cooperBo 監視装置連係情報取得用BO
     */
    private void clearSrchInfo(SComMonitorCooperDataBO cooperBo) {
        cooperBo.setSitenKeyCd(NullValueConstants.INT_NULL);
        cooperBo.setEigyoKeyCd(NullValueConstants.INT_NULL);
        cooperBo.setScKeyCd(NullValueConstants.INT_NULL);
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
    protected void init(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {
        if (MHH.isDebug()) {
            MHH.debug(getFunctionName() + " ###### 処理開始 #####");
            MHH.debug("req:" + context.get(ICsMessage.REQUEST_MESSAGE_KEY));
        }
    }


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
 * $Log: BilSrchInitBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */

package jp.co.ntt_f.ops.operation.bizcomponent.support.supportbasic.coresssharesrch;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.OrderByClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.common.bizcomponent.monitorcooperdat.SComBillDataBO;
import jp.co.ntt_f.ops.common.bizcomponent.monitorcooperdat.SComBillDataDAO;
import jp.co.ntt_f.ops.common.bizcomponent.monitorcooperdat.SComBlockDataBO;
import jp.co.ntt_f.ops.common.bizcomponent.monitorcooperdat.SComBlockDataDAO;
import jp.co.ntt_f.ops.common.bizcomponent.monitorcooperdat.SComEquipDataBC;
import jp.co.ntt_f.ops.common.bizcomponent.monitorcooperdat.SComEquipDataBO;
import jp.co.ntt_f.ops.common.bizcomponent.monitorcooperdat.SComFloorDataBC;
import jp.co.ntt_f.ops.common.bizcomponent.monitorcooperdat.SComFloorDataBO;
import jp.co.ntt_f.ops.common.bizcomponent.monitorcooperdat.SComPreregiDataBO;
import jp.co.ntt_f.ops.common.bizcomponent.monitorcooperdat.SComPreregiDataDAO;
import jp.co.ntt_f.ops.common.bizcomponent.monitorcooperdat.SComServcntDataBO;
import jp.co.ntt_f.ops.common.bizcomponent.monitorcooperdat.SComServcntDataDAO;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.SophiaRenrakuKbnCdConstants;
import jp.co.ntt_f.ops.message.cs.common.SComMonitorCooperDataBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.coresssharesrch.CoressShareSrchKeyGetReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.coresssharesrch.CoressShareSrchKeyGetResBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 対応先検索のKey情報取得用ビジネスコンポーネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/06/01 CWK2-0297 SI4 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/06/01 森 美也子 CWK2-0297 SI4 対応
 */
public class CoressShareSrchKeyGetBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CoressShareSrchKeyGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 検索結果がゼロ件だった場合のメッセージIDです。
     */
    private static final String SEARCH_RESULT_ZERO = "CZ00013";

    /**
     * プログラム名です。
     */
    private static final String PGNAME = "CoressShareSrchKeyGetBC";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment(PGNAME);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "対応先検索のKey情報取得用BC";

    /**
     * 汎用コードIDです。
     */
    private static final String HANYOU_ID = "003008";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(CoressShareSrchKeyGetBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public CoressShareSrchKeyGetBC(BusinessComponentContext context) {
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
            MHH.debug("*** + " + getFunctionName() + "実行 (CoressShareSrchKeyGetBC) ***");
        }

        // 要求電文の取得
        CoressShareSrchKeyGetReqBO req = (CoressShareSrchKeyGetReqBO) context
                .get(ICsMessage.REQUEST_MESSAGE_KEY);

        // レスポンスBO
        CoressShareSrchKeyGetResBO res = new CoressShareSrchKeyGetResBO(req);

        String srchType = "";

        boolean noDataFound = false;

        try {
            // コネクションの取得をします。
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // ビル検索BOクラスのインスタンスを作成します。
            SComMonitorCooperDataBO cooperBo = new SComMonitorCooperDataBO(req);

            // 東西識別コード
            cooperBo.setOpssbtCd(req.getOpssbtCd());

            // 検索種別
            int initFlg = req.getInitFlg();
            if (initFlg == 0) {
                //連絡先区分を取得します。
                setRenrakusaki(conn, res);
            }
            srchType = req.getSrchType();
            String sitenFlg = srchType.substring(0, 1);
            String eigyoFlg = srchType.substring(1, 2);
            String scFlg = srchType.substring(2, 3);
            String billFlg = srchType.substring(3, 4);
            String floorFlg = srchType.substring(4, 5);
            String equipFlg = srchType.substring(5, 6);

            //エリア情報の取得処理です。
            noDataFound = false;
            if (!sitenFlg.equals("0")) {
                noDataFound = setBlockBranch(conn, res, cooperBo);
            }

            //エリア情報がない場合
            if (noDataFound) {
                // エラー電文
                res.setDialogMessageId(SEARCH_RESULT_ZERO);
                res.setDialogMessage(MessageHandlerUtil.getMessage(SEARCH_RESULT_ZERO));
                res.setProcessResult(ProcessResultConstants.ERROR);

                // エラー電文セット(コンポーネントコンテキスト)
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
                throw new EscapeBusinessComponentException();
            }

            // 県域情報の取得
            cooperBo.setSitenKeyCd(req.getSitenCd());
            if (!eigyoFlg.equals(CoressShareSrchKeyGetReqBO.SEARCH_TYPE_0)) {
                setPreregi(conn, res, cooperBo);
            }

            // サービスセンタの取得
            cooperBo.setEigyoKeyCd(req.getEigyoCd());
            if (!scFlg.equals(CoressShareSrchKeyGetReqBO.SEARCH_TYPE_0)) {
                setServcnt(conn, res, cooperBo);
            }

            // ビルの取得
            cooperBo.setScKeyCd(req.getScCd());
            if (!billFlg.equals(CoressShareSrchKeyGetReqBO.SEARCH_TYPE_0)) {
                setBillList(conn, res, cooperBo);
            }

            // フロアの取得
            cooperBo.setBillKeyId(req.getBillId());
            if (!floorFlg.equals(CoressShareSrchKeyGetReqBO.SEARCH_TYPE_0)) {
                SComFloorDataBO floorBo = new SComFloorDataBO(cooperBo);
                setFloorList(res, floorBo, context);
            }

            // 設備・号器の取得
            cooperBo.setFloorKeyCd(req.getFloorCd());
            if (!equipFlg.equals(CoressShareSrchKeyGetReqBO.SEARCH_TYPE_0)) {
                SComEquipDataBO equipBO = new SComEquipDataBO(cooperBo);
                setEquipList(res, equipBO, context);
            }

            // 検索結果が存在すれば、正常
            res.setProcessResult(ProcessResultConstants.NORMAL);
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 連絡先区分を返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param res リクエストメッセージオブジェクト
     * @return 検索結果
     * @throws SQLException DB操作失敗時
     */
    private boolean setRenrakusaki(DBConnection conn,
            CoressShareSrchKeyGetResBO res) throws SQLException {

        boolean noDataFound = true;

        SelectClause selClause = new SelectClause();
        WhereClause where = new WhereClause();
        OrderByClause ordClause = new OrderByClause();
        HintClause hintClauseSel = new HintClause();

        //ヒント句です。
        hintClauseSel.setComment(HINT_SEL);

        //SELECT文の項目です。
        selClause.setDistinct(true);
        selClause.column(CoressShareSrchKeyGetResBO.CODE_PROP1);
        selClause.column(CoressShareSrchKeyGetResBO.CODE_PROP3);
        selClause.column("A_HYOUJI_NO");
        //検索条件です。
        where.stringColumn("A_MULTCODE_ID").equal(HANYOU_ID);
        where.intColumn("A_HYOUJI_NO").notEqual(SophiaRenrakuKbnCdConstants.CUSTOMER);
        //取得順序です。
        ordClause.column("A_HYOUJI_NO").asc();

        //検索を開始します。
        Iterator it = SimpleSQLExecuter.select(conn, "E_MULTIPURP_CODE", selClause,
                                                               where, ordClause, hintClauseSel).iterator();

        HashMap itReslt = new HashMap();
        List renrakuResltList = new ArrayList();

        while (it.hasNext()) {
            noDataFound = false;
            itReslt = (HashMap)it.next();
            HashMap renrakuReslt = new HashMap();
            renrakuReslt.put(CoressShareSrchKeyGetResBO.CODE_PROP1, itReslt.get(CoressShareSrchKeyGetResBO.CODE_PROP1));
            renrakuReslt.put(CoressShareSrchKeyGetResBO.CODE_PROP3, itReslt.get(CoressShareSrchKeyGetResBO.CODE_PROP3));
            renrakuResltList.add(renrakuReslt);
        }
        //連絡区分を格納します。
        res.setRenrakuKbnList(renrakuResltList);

        return noDataFound;
    }

    /**
     * <p>[概 要] ブロック支店情報を返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param res リクエストメッセージオブジェクト
     * @param req 返却用メッセージオブジェクト
     * @return 検索結果
     * @throws SQLException DB操作失敗時
     */
    private boolean setBlockBranch(DBConnection conn, CoressShareSrchKeyGetResBO res,
                                                    SComMonitorCooperDataBO req) throws SQLException {

        boolean noDataFound = false;

        //検索実行
        SComBlockDataDAO dao = new SComBlockDataDAO();
        SComBlockDataBO blockData = dao.getResult(conn, req);

        Integer sitenCode;
        Integer opsSbtCd;
        String sitenName;

        //取得した結果を返却用メッセージにセットする
        List result = blockData.getResult();
        List rtn = new ArrayList();

        if (result != null && result.size() > 0) {
            noDataFound = false;
            for (int index = 0; index < result.size(); index++) {
                sitenCode = new Integer(blockData.getSitenCd(index));
                opsSbtCd = new Integer(blockData.getOpssbtCd(index));
                sitenName = blockData.getSitenNm(index);
                HashMap row = new HashMap();
                row.put(CoressShareSrchKeyGetResBO.SITEN_CD, sitenCode);
                row.put(CoressShareSrchKeyGetResBO.OPSSBT_CD, opsSbtCd);
                row.put(CoressShareSrchKeyGetResBO.SITEN_NM, sitenName);
                rtn.add(row);
           }
        } else {
            noDataFound = true;
        }
        res.setSiteList(rtn);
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
    private boolean setBillList(DBConnection conn, CoressShareSrchKeyGetResBO res,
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

                if (MHH.isDebug()) {
                    MHH.debug("ビルID[" + code + "],ビル名称[" + view + "]");
                }

                HashMap row = new HashMap();
                row.put(CoressShareSrchKeyGetResBO.BILL_ID, code);
                row.put(CoressShareSrchKeyGetResBO.BILL_NM, view);
                rtn.add(row);
            }
        } else {
            noDataFound = true;
        }
        res.setBillList(rtn);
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
    private boolean setServcnt(DBConnection conn, CoressShareSrchKeyGetResBO res,
            SComMonitorCooperDataBO req) throws SQLException {

        boolean noDataFound = false;
        // 検索実行
        SComServcntDataDAO dao = new SComServcntDataDAO();
        SComServcntDataBO servcntData = dao.getResult(conn, req);

        Integer servcntCd;
        String servcntNm;
        Integer eigyoCd;

        // 取得した結果を返却用メッセージにセットする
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

                if (MHH.isDebug()) {
                    MHH.debug("サービスセンタコード[" + servcntCd + "],サービスセンタ名称["
                        + servcntNm + "]");
                }

                HashMap row = new HashMap();
                row.put(CoressShareSrchKeyGetResBO.EIGYO_CD, eigyoCd);
                row.put(CoressShareSrchKeyGetResBO.SC_CD, servcntCd);
                row.put(CoressShareSrchKeyGetResBO.SC_NM, servcntNm);
                rtn.add(row);
            }
        } else {
            noDataFound = true;
        }
        res.setScList(rtn);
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
    private boolean setPreregi(DBConnection conn, CoressShareSrchKeyGetResBO res,
            SComMonitorCooperDataBO req) throws SQLException {
        boolean noDataFound = false;
        // 検索実行
        SComPreregiDataDAO dao = new SComPreregiDataDAO();
        SComPreregiDataBO preregiData = dao.getResult(conn, req);

        Integer eigyoCd;
        String eigyoNm;

        // 取得した結果を返却用メッセージにセットする
        List result = preregiData.getResult();
        List rtn = new ArrayList();
        if (result != null && result.size() > 0) {
            noDataFound = false;
            for (int index = 0; index < result.size(); index++) {
                eigyoCd = new Integer(preregiData.getEigyoCd(index));
                eigyoNm = preregiData.getEigyoNm(index);
                if (MHH.isDebug()) {
                    MHH.debug("県域支店コード[" + eigyoCd + "],県域支店名称[" + eigyoNm + "]");
                }

                HashMap row = new HashMap();
                row.put(CoressShareSrchKeyGetResBO.EIGYO_CD, eigyoCd);
                row.put(CoressShareSrchKeyGetResBO.EIGYO_NM, eigyoNm);
                rtn.add(row);
            }
        } else {
            noDataFound = true;
        }
        res.setEigyoList(rtn);
        return noDataFound;
    }

    /**
     * <p>[概 要] 設備・号器情報を返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req リクエストメッセージオブジェクト
     * @param res 返却用メッセージオブジェクト
     * @return 検索結果
     * @param context 共有オブジェクト格納オブジェクト
     * @throws SQLException DB操作失敗時
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private boolean setEquipList(CoressShareSrchKeyGetResBO res,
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
        Integer goki;
        Integer taiou;

        // 取得した結果を返却用メッセージにセットする
        List result = equipData.getResult();
        List rtn = new ArrayList();
        if (result != null && result.size() > 0) {
            noDataFound = false;
            for (int index = 0; index < result.size(); index++) {

                code = equipData.getSoutiId(index).trim();
                String sotNm1 = equipData.getSotNm1(index);
                String sotNm2 = equipData.getSotNm2(index);
                goki = new Integer(equipData.getGoki(index));
                taiou = new Integer(equipData.getTaiouSotisbtCd(index));
                sotNm1 = sotNm1 == null ? "" : sotNm1;
                sotNm2 = sotNm2 == null ? "" : sotNm2;

                String sotNmGoki = sotNm1 + " " + sotNm2;
                String strGoki = "";
                if (goki != null) {
                    strGoki = String.valueOf(goki);
                }
                sotNmGoki = StringUtil.rightPadding(sotNmGoki, " ", 61)
                        + " " + StringUtil.leftPadding(strGoki, " ", 4);

                HashMap row = new HashMap();
                row.put(CoressShareSrchKeyGetResBO.SOTI_ID, code);
                row.put(CoressShareSrchKeyGetResBO.SOTI_NAME1, sotNmGoki);
                row.put(CoressShareSrchKeyGetResBO.GOKI, goki);
                row.put(CoressShareSrchKeyGetResBO.TAIOU_SOTI_SHUBETU_CODE, taiou);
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
     * @param req リクエストメッセージオブジェクト
     * @param res 返却用メッセージオブジェクト
     * @param context 共有オブジェクト格納オブジェクト
     * @return 検索結果
     * @throws SQLException DB操作失敗時
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private boolean setFloorList(CoressShareSrchKeyGetResBO res,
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
        SComFloorDataBO floorData = (SComFloorDataBO)context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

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

                if (MHH.isDebug()) {
                    MHH.debug("フロアID[" + code + "],フロア名称[" + view + "]");
                }

                HashMap row = new HashMap();
                row.put(CoressShareSrchKeyGetResBO.FLOOR_CD, code);
                row.put(CoressShareSrchKeyGetResBO.FLOOR_NM, view);
                rtn.add(row);
            }
        } else {
            noDataFound = true;
        }
        res.setFloorList(rtn);
        return noDataFound;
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
 * $Log: CoressShareSrchKeyGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
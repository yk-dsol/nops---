package jp.co.ntt_f.ops.operation.bizcomponent.contact.contactlist.contactlist;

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
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.SophiaRenrakuKbnCdConstants;
import jp.co.ntt_f.ops.message.cs.common.SComMonitorCooperDataBO;
import jp.co.ntt_f.ops.message.cs.contact.contactlist.contactlist.ContactListKeyGetBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.eventhistory.eventhistorydisp.eventhistorydisp.EventDispBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 連絡先一覧コンボボックス情報取得ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 白石 昌照
 */
public class ContactListKeyGetBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ContactListKeyGetBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 検索結果がゼロ件だった場合のメッセージIDです。
     */
    private static final String SEARCH_RESULT_ZERO = "CZ00013";

    /**
     * プログラム名です。
     */
    private static final String PGNAME = "ContactListKeyGetBC";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment(PGNAME);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "連絡先一覧コンボボックス情報取得ビジネスコンポーネント";

    /**
     * 汎用コードIDです。
     */
    private static final String HANYOU_ID = "003008";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(EventDispBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public ContactListKeyGetBC(BusinessComponentContext context) {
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

        //リクエストレスポンスBOのインスタンスです。
        ContactListKeyGetBO contactkeyBo = null;

        int sitenCd = NullValueConstants.INT_NULL;
        int eigyoCd = NullValueConstants.INT_NULL;
        int scCd = NullValueConstants.INT_NULL;
        String billId = null;
        String sotiId = null;
        int floorCd = NullValueConstants.INT_NULL;

        String srchType = "";

        boolean noDataFound = false;

        try {
            //コネクションの取得をします。
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            //電文からリクエストBOを取得
            contactkeyBo = (ContactListKeyGetBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

            sitenCd = contactkeyBo.getSitenCd();
            eigyoCd = contactkeyBo.getEigyoCd();
            scCd = contactkeyBo.getScCd();
            billId = contactkeyBo.getBillId();
            sotiId = contactkeyBo.getSotiId();
            floorCd = contactkeyBo.getFloorCd();

            srchType = contactkeyBo.getSrchType();

            //コンボボックス情報取得用BOです。
            SComMonitorCooperDataBO cooperBo = new SComMonitorCooperDataBO();

            //コンボ情報取得BOに東西OPC区分を渡します。
            cooperBo.setOpssbtCd(contactkeyBo.getOpssbtCd());

            String sitenFlg = srchType.substring(0, 1);
            String eigyoFlg = srchType.substring(1, 2);
            String scFlg = srchType.substring(2, 3);
            String billFlg = srchType.substring(3, 4);
            String floorFlg = srchType.substring(4, 5);
            String setuGoukiFlg = srchType.substring(5, 6);

            //エリア情報の取得処理です。
            noDataFound = false;
            if (!sitenFlg.equals("0")) {
                noDataFound = setBlockBranch(conn, contactkeyBo, cooperBo);
            }

            //エリア情報がない場合
            if (noDataFound) {
                // エラー電文
                contactkeyBo.setDialogMessageId(SEARCH_RESULT_ZERO);
                contactkeyBo.setDialogMessage(MessageHandlerUtil.getMessage(SEARCH_RESULT_ZERO));
                contactkeyBo.setProcessResult(SEARCH_RESULT_ZERO);

                // エラー電文セット(コンポーネントコンテキスト)
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, contactkeyBo);
                throw new EscapeBusinessComponentException();
            }

            //県域情報の取得
            if (!eigyoFlg.equals("0")) {
                clearSrchInfo(cooperBo);
                cooperBo.setSitenKeyCd(sitenCd);
                setPreregi(conn, contactkeyBo, cooperBo);
            }

            //サービスセンタの取得
            if (!scFlg.equals("0")) {
                clearSrchInfo(cooperBo);
                cooperBo.setSitenKeyCd(sitenCd);
                cooperBo.setEigyoKeyCd(eigyoCd);
                setServcnt(conn, contactkeyBo, cooperBo);
            }

            //ビルの取得
            if (!billFlg.equals("0")) {
                clearSrchInfo(cooperBo);
                cooperBo.setSitenKeyCd(sitenCd);
                cooperBo.setEigyoKeyCd(eigyoCd);
                cooperBo.setScKeyCd(scCd);

                setBillcnt(conn, contactkeyBo, cooperBo);
            }

            //フロアの取得
            if (!floorFlg.equals("0")) {
                clearSrchInfo(cooperBo);
                cooperBo.setBillKeyId(billId);

                SComFloorDataBO equipDataBo = new SComFloorDataBO(cooperBo);
                setFloorcnt(conn, contactkeyBo, equipDataBo, context);
            }

            //設備･号器の取得
            if (!setuGoukiFlg.equals("0")) {
                clearSrchInfo(cooperBo);
                cooperBo.setFloorKeyCd(floorCd);
                cooperBo.setBillKeyId(billId);
                if (setuGoukiFlg.equals("2")) {
                    cooperBo.setSotiKeyId(sotiId);
                }
                SComEquipDataBO equipDataBo = new SComEquipDataBO(cooperBo);
                setSetubiGoukicnt(conn, contactkeyBo, equipDataBo, context);
            }

            //連絡先区分を取得します。
            SelectClause selClause = new SelectClause();
            WhereClause where = new WhereClause();
            OrderByClause ordClause = new OrderByClause();
            HintClause hintClauseSel = new HintClause();

            //ヒント句です。
            hintClauseSel.setComment(HINT_SEL);

            //SELECT文の項目です。
            selClause.setDistinct(true);
            selClause.column(ContactListKeyGetBO.CODE_PROP1);
            selClause.column(ContactListKeyGetBO.CODE_PROP3);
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
                itReslt = (HashMap)it.next();
                HashMap renrakuReslt = new HashMap();
                renrakuReslt.put(ContactListKeyGetBO.CODE_PROP1, itReslt.get(ContactListKeyGetBO.CODE_PROP1));
                renrakuReslt.put(ContactListKeyGetBO.CODE_PROP3, itReslt.get(ContactListKeyGetBO.CODE_PROP3));
                renrakuResltList.add(renrakuReslt);
            }
            //連絡区分を格納します。
            contactkeyBo.setRenrakuKbnCntResultList(renrakuResltList);

            //対応基本番号を取得します。
            String taiouId = contactkeyBo.getTaiouId();
            String taiouNumBer = null;
            if (taiouId != null) {

                selClause.clear();
                where.clear();

                //SELECT文の項目です。
                selClause.setDistinct(true);
                selClause.column(ContactListKeyGetBO.TAIOU_NO);
                where.longColumn("A_TAIOU_ID").equal(Long.parseLong(taiouId));

                //検索を開始します。
                Iterator it1 = SimpleSQLExecuter.select(conn, "E_TAIOU", selClause,
                                                                         where, hintClauseSel).iterator();
                itReslt.clear();

                if (it1.hasNext()) {
                    itReslt = (HashMap)it1.next();
                    taiouNumBer = String.valueOf(itReslt.get(ContactListKeyGetBO.TAIOU_NO));
                }
            }

            //対応番号を格納します。
            contactkeyBo.setTaiouNo(taiouNumBer);

            //検索結果が存在すれば、正常
            contactkeyBo.setProcessResult(ProcessResultConstants.NORMAL);
            //検索結果を戻します。
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, contactkeyBo);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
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
    private boolean setBlockBranch(DBConnection conn, ContactListKeyGetBO res,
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
                row.put(ContactListKeyGetBO.SITEN_CD, sitenCode);
                row.put(ContactListKeyGetBO.OPSSBT_CD, opsSbtCd);
                row.put(ContactListKeyGetBO.SITEN_NM, sitenName);
                rtn.add(row);
           }
        } else {
            noDataFound = true;
        }
        res.setAreaResultList(rtn);
        return noDataFound;
    }

    /**
     * <p>[概 要] 県域情報を返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param res リクエストメッセージオブジェクト
     * @param req 返却用メッセージオブジェクト
     * @return 検索結果
     * @throws SQLException DB操作失敗時
     */
    private boolean setPreregi(DBConnection conn, ContactListKeyGetBO res,
                                                SComMonitorCooperDataBO req) throws SQLException {

        boolean noDataFound = false;

        //検索実行
        SComPreregiDataDAO dao = new SComPreregiDataDAO();
        SComPreregiDataBO preregiData = dao.getResult(conn, req);

        Integer eigyoCd;
        String eigyoNm;

        //取得した結果を返却用メッセージにセットする
        List result = preregiData.getResult();
        List rtn = new ArrayList();

        if (result != null && result.size() > 0) {
            noDataFound = false;
            for (int index = 0; index < result.size(); index++) {
                eigyoCd = new Integer(preregiData.getEigyoCd(index));
                eigyoNm = preregiData.getEigyoNm(index);
                HashMap row = new HashMap();
                row.put(ContactListKeyGetBO.EIGYO_CD, eigyoCd);
                row.put(ContactListKeyGetBO.EIGYO_NM, eigyoNm);
                rtn.add(row);
            }
        } else {
            noDataFound = true;
        }
        res.setPreRegResultList(rtn);
        return noDataFound;
    }

    /**
     * <p>[概 要] サービスセンタ情報を返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param res リクエストメッセージオブジェクト
     * @param req 返却用メッセージオブジェクト
     * @return 検索結果
     * @throws SQLException DB操作失敗時
     */
    private boolean setServcnt(DBConnection conn, ContactListKeyGetBO res,
                                                SComMonitorCooperDataBO req) throws SQLException {

        boolean noDataFound = false;
        // 検索実行
        SComServcntDataDAO dao = new SComServcntDataDAO();
        SComServcntDataBO servcntData = dao.getResult(conn, req);

        Integer servcntCd;
        String servcntNm;
        Integer eigyoCd;

        //取得した結果を返却用メッセージにセットする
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
                row.put(ContactListKeyGetBO.EIGYO_CD, eigyoCd);
                row.put(ContactListKeyGetBO.SC_CD, servcntCd);
                row.put(ContactListKeyGetBO.SC_NM, servcntNm);
                rtn.add(row);
            }
        } else {
            noDataFound = true;
        }
        res.setServCntResultList(rtn);
        return noDataFound;
    }

    /**
     * <p>[概 要] ビルID情報を返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param res リクエストメッセージオブジェクト
     * @param req 返却用メッセージオブジェクト
     * @return 検索結果
     * @throws SQLException DB操作失敗時
     */
    private boolean setBillcnt(DBConnection conn, ContactListKeyGetBO res,
                                                SComMonitorCooperDataBO req) throws SQLException {

        boolean noDataFound = false;
        // 検索実行
        SComBillDataDAO dao = new SComBillDataDAO();
        SComBillDataBO billcntData = dao.getResult(conn, req);

        String billcntId;
        String billcntNm;

        //取得した結果を返却用メッセージにセットする
        List result = billcntData.getResult();
        List rtn = new ArrayList();

        if (result != null && result.size() > 0) {
            noDataFound = false;
            for (int index = 0; index < result.size(); index++) {

                billcntId = billcntData.getBillId(index);
                billcntNm = billcntData.getBuildingName(index);

                HashMap row = new HashMap();

                row.put(ContactListKeyGetBO.BILL_ID, billcntId);
                row.put(ContactListKeyGetBO.BILL_NM, billcntNm);
                rtn.add(row);
            }
        } else {
            noDataFound = true;
        }
        res.setBillCntResultList(rtn);
        return noDataFound;
    }
    /**
     * <p>[概 要] フロアCD情報を返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param res リクエストメッセージオブジェクト
     * @param req 返却用メッセージオブジェクト
     * @param context 共有オブジェクト格納オブジェクト
     * @return 検索結果
     * @throws EscapeBusinessComponentException
     * @throws BusinessComponentException
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private boolean setFloorcnt(DBConnection conn, ContactListKeyGetBO res,
                                  SComFloorDataBO req, BusinessComponentContext context)
                                  throws BusinessComponentException, EscapeBusinessComponentException {

        boolean noDataFound = false;
        // 結果電文をコンポーネントコンテキストに格納
        context.put(ICsMessage.REQUEST_MESSAGE_KEY, req);
        SComFloorDataBC co = new SComFloorDataBC(context);
        co.action();

        // 結果電文をコンポーネントコンテキストに格納
        SComFloorDataBO floorData = (SComFloorDataBO)context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

        Integer floorCd;
        String floorNm = "";

        //取得した結果を返却用メッセージにセットする
        List result = floorData.getResult();
        List rtn = new ArrayList();

        if (result != null && result.size() > 0) {
            noDataFound = false;
            for (int index = 0; index < result.size(); index++) {

                floorCd = new Integer(floorData.getFloorCd(index));
                floorNm = floorData.getFloorNm(index);

                HashMap row = new HashMap();
                row.put(ContactListKeyGetBO.FLOOR_NM, floorNm);
                row.put(ContactListKeyGetBO.FLOOR_CD, floorCd);

                rtn.add(row);

            }
        } else {
            noDataFound = true;
        }

        res.setFloorCntResultList(rtn);
        return noDataFound;
    }

    /**
     * <p>[概 要] 設備号器情報を返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param res リクエストメッセージオブジェクト
     * @param req 返却用メッセージオブジェクト
     * @param context 共有オブジェクト格納オブジェクト
     * @return 検索結果
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private boolean setSetubiGoukicnt(DBConnection conn, ContactListKeyGetBO res, SComEquipDataBO req,
                                        BusinessComponentContext context)
                                        throws BusinessComponentException, EscapeBusinessComponentException {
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

        // 取得した結果を返却用メッセージにセットする
        List result = equipData.getResult();
        List rtn = new ArrayList();
        if (result != null && result.size() > 0) {
            noDataFound = false;
            for (int index = 0; index < result.size(); index++) {

                code = equipData.getSoutiId(index);
                String sotNm1 = equipData.getSotNm1(index);
                String sotNm2 = equipData.getSotNm2(index);
                goki = new Integer(equipData.getGoki(index));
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
                row.put(ContactListKeyGetBO.SOTI_ID, code);
                row.put(ContactListKeyGetBO.SETUBI_GOUKI, sotNmGoki);
                row.put(ContactListKeyGetBO.GOKI, goki);
                rtn.add(row);
            }
        } else {
            noDataFound = true;
        }
        res.setSetubiGoukiCntResultList(rtn);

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
        cooperBo.setBillKeyId(null);
        cooperBo.setFloorKeyCd(NullValueConstants.INT_NULL);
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
 * $Log: ContactListKeyGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */

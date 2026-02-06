package jp.co.ntt_f.ops.common.bizcomponent.monitorcooperdat;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.common.SComMonitorCooperDataBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] コンボボックス連動処理のビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 平野 学
 */
public class SComMonitorCooperDataBC extends AbstractBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComMonitorCooperDataBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名を格納し、返却します。
     */
    private static final String FUNCTION_NAME = "コンボボックス連動";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(SComMonitorCooperDataBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext リクエストオブジェクト
     */
    public SComMonitorCooperDataBC(BusinessComponentContext componentContext) {
        super(componentContext);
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

    /**
     * <p>[概 要] メーカ検索を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context リクエストオブジェクト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        try {
            // パラメータの取得
            SComMonitorCooperDataBO req = (SComMonitorCooperDataBO) context
                    .get(ICsMessage.REQUEST_MESSAGE_KEY);
            if (MHH.isDebug()) {
                MHH.debug(req.toString());
            }

            // コネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // このビジネスコンポーネントからの返却用BOの作成
            SComMonitorCooperDataBO res = new SComMonitorCooperDataBO(req);
            if (MHH.isDebug()) {
                MHH.debug("SComMonitorCooperDataBC#doMain:res" + res.toString());
            }

            // 取得モードによる処理の分岐
            String getMode = req.getGetMode();
            if (getMode != null) {

                if (getMode.equals(SComMonitorCooperDataBO.GET_MODE_BLOCK_BRANCH)
                    || getMode.equals(SComMonitorCooperDataBO.GET_MODE_BLOCK_BRANCH_EXT)) {
                    // 取得モード：ブロック支店
                    res.setSitenKeyCd(req.getSitenKeyCd());
                    res = setBlockBranch(conn, res);

                } else if (getMode
                        .equals(SComMonitorCooperDataBO.GET_MODE_PREREGI)) {
                    // 取得モード：県域
                    res.setSitenKeyCd(req.getSitenKeyCd());
                    res.setEigyoKeyCd(req.getEigyoKeyCd());
                    res = setPreregi(conn, res);

                } else if (getMode
                        .equals(SComMonitorCooperDataBO.GET_MODE_SERVICE_CENTER)) {
                    // 取得モード：サービスセンタ
                    res.setSitenKeyCd(req.getSitenKeyCd());
                    res.setEigyoKeyCd(req.getEigyoKeyCd());
                    res.setScKeyCd(req.getScKeyCd());
                    res = setServcnt(conn, res);

                } else if (getMode
                        .equals(SComMonitorCooperDataBO.GET_MODE_BUILDING)) {
                    // 取得モード：ビル
                    res.setSitenKeyCd(req.getSitenKeyCd());
                    res.setEigyoKeyCd(req.getEigyoKeyCd());
                    res.setScKeyCd(req.getScKeyCd());
                    res.setBillKeyId(req.getBillKeyId());
                    res = setBuilding(conn, res);
                } else if (getMode
                        .equals(SComMonitorCooperDataBO.GET_MODE_FLOOR)) {
                    // 取得モード：フロア
                    res.setSitenKeyCd(req.getSitenKeyCd());
                    res.setEigyoKeyCd(req.getEigyoKeyCd());
                    res.setScKeyCd(req.getScKeyCd());
                    res.setBillKeyId(req.getBillKeyId());
                    res.setFloorKeyCd(req.getFloorKeyCd());
                    res.setGetMode(SComMonitorCooperDataBO.GET_MODE_FLOOR);
                    res = setFloor(conn, res);
                } else if (getMode
                        .equals(SComMonitorCooperDataBO.GET_MODE_EQUIP)) {
                    // 取得モード：監視設備
                    res.setSitenKeyCd(req.getSitenKeyCd());
                    res.setEigyoKeyCd(req.getEigyoKeyCd());
                    res.setScKeyCd(req.getScKeyCd());
                    res.setBillKeyId(req.getBillKeyId());
                    res.setFloorKeyCd(req.getFloorKeyCd());
                    res = setEquip(conn, res);
                } else if (getMode
                        .equals(SComMonitorCooperDataBO.MODE_INFO_DIVISION)) {
                    // 取得モード：情報区分
                    res = setCombo(conn, res);
                } else if (getMode
                        .equals(SComMonitorCooperDataBO.MODE_SC_TRACKING_OVER)) {
                    // 取得モード：ＳＣ引継
                    res = setCombo(conn, res);
                } else if (getMode
                        .equals(SComMonitorCooperDataBO.MODE_ASSETS_CONTROL_CAMPANY)) {
                    // 取得モード：資産管理会社
                    res = setCombo(conn, res);
                } else if (getMode
                        .equals(SComMonitorCooperDataBO.MODE_ASSETS_CONTROL_ENTERPRISE)) {
                    // 取得モード：資産管理事業所
                    res = setCombo(conn, res);
                } else if (getMode
                        .equals(SComMonitorCooperDataBO.MODE_SUPPORT_CLASSIFICATION)) {
                    // 取得モード：対応分類
                    res = setCombo(conn, res);
                } else if (getMode
                        .equals(SComMonitorCooperDataBO.MODE_BLACKOUT_CAUSE)) {
                    // 取得モード：停電原因
                    res = setCombo(conn, res);
                } else if (getMode
                        .equals(SComMonitorCooperDataBO.MODE_0REPORT_CONTACT)) {
                    // 取得モード：０報連絡
                    res = setCombo(conn, res);
                } else if (getMode
                        .equals(SComMonitorCooperDataBO.MODE_ELECTRIC_POWER_COMPANY_CONTACT)) {
                    // 取得モード：電力会社連絡
                    res = setCombo(conn, res);
                } else if (getMode
                        .equals(SComMonitorCooperDataBO.MODE_HASTEN_DEMAND)) {
                    // 取得モード：駆付要請
                    res = setCombo(conn, res);
                } else if (getMode
                        .equals(SComMonitorCooperDataBO.MODE_HASTEN)) {
                    // 取得モード：駆付
                    res = setCombo(conn, res);
                } else if (getMode
                        .equals(SComMonitorCooperDataBO.MODE_REPAIR_MEASURE)) {
                    // 取得モード：修理・措置
                    res = setCombo(conn, res);
                } else if (getMode
                        .equals(SComMonitorCooperDataBO.MODE_END_REPORT_CONTACT)) {
                    // 取得モード：終報連絡
                    res = setCombo(conn, res);
                } else if (getMode
                        .equals(SComMonitorCooperDataBO.MODE_LAST_INSPECT)) {
                    // 取得モード：最終検査
                    res = setCombo(conn, res);
                } else if (getMode
                        .equals(SComMonitorCooperDataBO.MODE_JOHO_SBT)) {
                    // 取得モード：情報種別
                    res = setCombo(conn, res);
                } else if (getMode
                        .equals(SComMonitorCooperDataBO.MODE_TAIOU_YUSEN)) {
                    // 取得モード：対応優先
                    res = setCombo(conn, res);
                } else if (getMode
                        .equals(SComMonitorCooperDataBO.MODE_KEIHOU_SBT)) {
                    // 取得モード：警報種別
                    res = setCombo(conn, res);
                } else if (getMode
                        .equals(SComMonitorCooperDataBO.MODE_TAIOU_JYOUTAI)) {
                    // 取得モード：警報種別
                    res = setCombo(conn, res);
                }
            }

            // BusinessComponentContextにBOを登録します。
            res.setProcessResult(ProcessResultConstants.NORMAL);
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

    }

    /**
     * <p>[概 要] フロア情報を返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param res 返却用メッセージオブジェクト
     * @return 返却用メッセージオブジェクト
     * @throws SQLException DB操作失敗時
     * @throws BusinessComponentException 例外
     * @throws EscapeBusinessComponentException 例外
     */
    private SComMonitorCooperDataBO setFloor(DBConnection conn,
            SComMonitorCooperDataBO res) throws SQLException,
            BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("SComMonitorCooperDataBC#setFloor is CALLED");
            MHH.debug("[フロア情報を取得する:setFloor]res = " + res.toString());
        }

        BusinessComponentContext ctx = getBusinessComponentContext();
        SComFloorDataBC floorBc = new SComFloorDataBC(ctx);
        ctx.put(IBusinessComponent.DB_CONNECTION_KEY, conn);
        SComFloorDataBO floorBo = new SComFloorDataBO(res);
        if (MHH.isDebug()) {
            MHH.debug("[フロア情報を取得する:floorBo]" + floorBo.toString());
        }
        ctx.put(ICsMessage.REQUEST_MESSAGE_KEY, floorBo);

        // フロア情報検索の実行（戻り値はContextにセットされている）
        floorBc.action();

        // 取得した値のコピー
        SComFloorDataBO returnValue = (SComFloorDataBO) ctx.get(ICsMessage.RESPONSE_MESSAGE_KEY);
        transMessage(res, returnValue);

        return res;
    }

    /**
     * <p>[概 要] 監視装置情報を返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param res 返却用メッセージオブジェクト
     * @return 返却用メッセージオブジェクト
     * @throws SQLException DB操作失敗時
     * @throws BusinessComponentException 例外
     * @throws EscapeBusinessComponentException 例外
     */
    private SComMonitorCooperDataBO setEquip(DBConnection conn,
            SComMonitorCooperDataBO res) throws SQLException,
            BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("SComMonitorCooperDataBC#setEquip is CALLED");
        }

        BusinessComponentContext ctx = getBusinessComponentContext();
        SComEquipDataBC equipBc = new SComEquipDataBC(ctx);
        ctx.put(IBusinessComponent.DB_CONNECTION_KEY, conn);
        ctx.put(ICsMessage.REQUEST_MESSAGE_KEY, new SComEquipDataBO(res));

        // 監視装置検索の実行（戻り値はContextにセットされている）
        equipBc.action();

        // 取得した値のコピー
        SComEquipDataBO returnValue = (SComEquipDataBO) ctx.get(ICsMessage.RESPONSE_MESSAGE_KEY);
        transMessage(res, returnValue);

        return res;
    }

    /**
     * <p>[概 要] SComMonitorCooperDataBOの適切なフィールドにSComFloorDataBOの値をコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param monitorCooper SComMonitorCooperBOオブジェクト
     * @param floor 返却用メッセージオブジェクト
     * @return int コピーしたデータの件数
     */
    private int transMessage(SComMonitorCooperDataBO monitorCooper, SComFloorDataBO floor) {

        List records = floor.getResult();
        int result = 0;

        //Integer floorCd;
        String floorCd = null;
        String floorNm = null;

        monitorCooper.setGetMode(SComMonitorCooperDataBO.GET_MODE_FLOOR);

        for (Iterator it = records.iterator(); it.hasNext();) {
            HashMap row = (HashMap) it.next();
            HashMap cooperHash = new HashMap();

            if (row.get(SComFloorDataBO.FLOOR_CODE) != null) {
                floorCd = row.get(SComFloorDataBO.FLOOR_CODE).toString();
            }
            if (row.get(SComFloorDataBO.FLOOR_NAME) != null) {
                floorNm = row.get(SComFloorDataBO.FLOOR_NAME).toString();
            }

            cooperHash.put(SComMonitorCooperDataBO.FLOOR_CODE, floorCd);
            cooperHash.put(SComMonitorCooperDataBO.FLOOR_NAME, floorNm);

            if (MHH.isDebug()) {
                MHH.debug(
                        "SComMonitorCooperDataBC#transMessage:設置フロアＣＤ=" + floorCd
                        + ",フロア名称=" + floorNm);
            }
            monitorCooper.addResult(row);
            result++;
        }
        return result;
    }

    /**
     * <p>[概 要] SComMonitorCooperDataBOの適切なフィールドにSComEquipDataBOの値をコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param monitorCooper SComMonitorCooperBOオブジェクト
     * @param equip 返却用メッセージオブジェクト
     * @return int コピーしたデータの件数
     */
    private int transMessage(SComMonitorCooperDataBO monitorCooper, SComEquipDataBO equip) {

        List records = equip.getResult();
        int result = 0;

        String soutiId = null;
        Integer soutiShubetuCd = null;
        String soutiName1 = null;
        String soutiName2 = null;
        Integer goki = null;

        for (Iterator it = records.iterator(); it.hasNext();) {
            HashMap row = (HashMap) it.next();
            HashMap cooperHash = new HashMap();

            soutiId = (String) row.get(SComEquipDataBO.SOUTI_ID);
            soutiShubetuCd = (Integer) row.get(SComEquipDataBO.TAIOU_SOTI_SHUBETU_CODE);
            soutiName1 = (String) row.get(SComEquipDataBO.SOTI_NAME1);
            soutiName2 = (String) row.get(SComEquipDataBO.SOTI_NAME2);
            goki = (Integer) row.get(SComEquipDataBO.GOKI);

            cooperHash.put(SComMonitorCooperDataBO.SOTI_ID, soutiId);
            cooperHash.put(SComMonitorCooperDataBO.TAIOU_SOTI_SHUBETU_CODE, soutiShubetuCd);
            cooperHash.put(SComMonitorCooperDataBO.SOTI_NAME1, soutiName1);
            cooperHash.put(SComMonitorCooperDataBO.SOTI_NAME2, soutiName2);
            cooperHash.put(SComMonitorCooperDataBO.GOKI, goki);

            if (MHH.isDebug()) {
                MHH.debug(
                        "監視装置ＩＤ=" + soutiId
                        + ",装置種別ＣＤ=" + soutiShubetuCd
                        + ",監視装置名称（共有）=" + soutiName1
                        + ",監視装置名称（個別）=" + soutiName2
                        + ",号器=" + goki);
            }
            monitorCooper.addResult(row);
            result++;
        }
        return result;
    }

    /**
     * <p>[概 要] ビル情報を返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param res 返却用メッセージオブジェクト
     * @return 返却用メッセージオブジェクト
     * @throws SQLException DB操作失敗時
     */
    private SComMonitorCooperDataBO setBuilding(DBConnection conn,
            SComMonitorCooperDataBO res) throws SQLException {

        // 検索実行
        SComBillDataDAO dao = new SComBillDataDAO();
        SComBillDataBO buildingData = dao.getResult(conn, res);

        String buildingId;
        String buildingNm;
        String buildingKNm;
        Integer buildingRankCd;
        String buildingRank;

        // 取得した結果を返却用メッセージにセットする
        res.clearResult();
        List result = buildingData.getResult();

        for (int index = 0; index < result.size(); index++) {

            buildingId = buildingData.getBillId(index);
            buildingNm = buildingData.getBuildingName(index);
            buildingKNm = buildingData.getBillKnm(index);
            buildingRankCd = buildingData.getBlrankCd(index);
            buildingRank = buildingData.getBuildingRank(index);

            String msg = "ビルＩＤ[" + buildingId + "]" + ",ビル名称[" + buildingNm
                    + "]" + ",ビル仮名名称[" + buildingKNm + "]" + ",ビルランクＣＤ["
                    + buildingRankCd + "]" + ",ビルランク[" + buildingRank + "]"
                    + "";
            if (MHH.isDebug()) {
                MHH.debug(msg);
            }

            HashMap row = new HashMap();
            row.put(SComMonitorCooperDataBO.BUILDING_ID, buildingId);
            row.put(SComMonitorCooperDataBO.BUILDING_NAME, buildingNm);
            row.put(SComMonitorCooperDataBO.BUILDING_KANA_NAME, buildingKNm);
            row.put(SComMonitorCooperDataBO.BUILDING_RANK_CODE, buildingRankCd);
            row.put(SComMonitorCooperDataBO.BUILDING_RANK, buildingRank);
            res.addResult(row);
        }

        return res;
    }

    /**
     * <p>[概 要] サービスセンタ情報を返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param res 返却用メッセージオブジェクト
     * @return 返却用メッセージオブジェクト
     * @throws SQLException DB操作失敗時
     */
    private SComMonitorCooperDataBO setServcnt(DBConnection conn,
            SComMonitorCooperDataBO res) throws SQLException {

        // 検索実行
        SComServcntDataDAO dao = new SComServcntDataDAO();
        SComServcntDataBO servcntData = dao.getResult(conn, res);

        Integer servcntCd;
        String servcntNm;

        // 取得した結果を返却用メッセージにセットする
        res.clearResult();
        List result = servcntData.getResult();
        for (int index = 0; index < result.size(); index++) {
            servcntCd = new Integer(servcntData.getScCd(index));
            servcntNm = servcntData.getScNm(index);
            if (MHH.isDebug()) {
                MHH.debug("サービスセンタコード[" + servcntCd + "],サービスセンタ名称[" + servcntNm
                        + "]");
            }

            HashMap row = new HashMap();
            row.put(SComMonitorCooperDataBO.SC_CODE, servcntCd);
            row.put(SComMonitorCooperDataBO.SC_NAME, servcntNm);
            res.addResult(row);
        }

        return res;
    }

    /**
     * <p>[概 要] 県域情報を返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param res 返却用メッセージオブジェクト
     * @return 返却用メッセージオブジェクト
     * @throws SQLException DB操作失敗時
     */
    private SComMonitorCooperDataBO setPreregi(DBConnection conn,
            SComMonitorCooperDataBO res) throws SQLException {

        // 検索実行
        SComPreregiDataDAO dao = new SComPreregiDataDAO();
        SComPreregiDataBO preregiData = dao.getResult(conn, res);

        Integer eigyoCd;
        String eigyoNm;

        // 取得した結果を返却用メッセージにセットする
        res.clearResult();
        List result = preregiData.getResult();
        for (int index = 0; index < result.size(); index++) {
            eigyoCd = new Integer(preregiData.getEigyoCd(index));
            eigyoNm = preregiData.getEigyoNm(index);
            if (MHH.isDebug()) {
                MHH.debug("県域支店コード[" + eigyoCd + "],県域支店名称[" + eigyoNm + "]");
            }

            HashMap row = new HashMap();
            row.put(SComMonitorCooperDataBO.EIGYO_CODE, eigyoCd);
            row.put(SComMonitorCooperDataBO.EIGYO_NAME, eigyoNm);
            res.addResult(row);
        }

        return res;
    }

    /**
     * <p>[概 要] ブロック支店情報を返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param res 返却用メッセージオブジェクト
     * @return 返却用メッセージオブジェクト
     * @throws SQLException DB操作失敗時
     */
    private SComMonitorCooperDataBO setBlockBranch(DBConnection conn,
            SComMonitorCooperDataBO res) throws SQLException {

        // 検索実行
        SComBlockDataDAO dao = new SComBlockDataDAO();
        SComBlockDataBO blockData = dao.getResult(conn, res);

        Integer sitenCode;
        Integer opsSbtCd;
        String sitenName;
        Integer genyouFlg;

        // 取得した結果を返却用メッセージにセットする
        res.clearResult();
        List result = blockData.getResult();
        for (int index = 0; index < result.size(); index++) {
            sitenCode = new Integer(blockData.getSitenCd(index));
            opsSbtCd = new Integer(blockData.getOpssbtCd(index));
            sitenName = blockData.getSitenNm(index);
            genyouFlg = new Integer(blockData.getGenyouFlg(index));
            if (MHH.isDebug()) {
                MHH.debug("支店コード[" + sitenCode + "],東西区分["
                        + opsSbtCd + "],支店名[" + sitenName + "],現用フラグ[" + genyouFlg + "]");
            }

            HashMap row = new HashMap();
            row.put(SComMonitorCooperDataBO.SITEN_CODE, sitenCode);
            row.put(SComMonitorCooperDataBO.OPSSBT_CD, opsSbtCd);
            row.put(SComMonitorCooperDataBO.SITEN_NAME, sitenName);
            row.put(SComMonitorCooperDataBO.GENYOU_FLG, genyouFlg);
            res.addResult(row);
        }

        return res;
    }

    /**
     * <p>[概 要] コンボ情報を返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param res 返却用メッセージオブジェクト
     * @return 返却用メッセージオブジェクト
     * @throws SQLException DB操作失敗時
     * @throws EscapeBusinessComponentException 例外
     * @throws BusinessComponentException 例外
     */
    private SComMonitorCooperDataBO setCombo(DBConnection conn,
            SComMonitorCooperDataBO res)
            throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        // パラメータとなるBOの設定
        SComSupportGeneralDataGetBO comboBo = new SComSupportGeneralDataGetBO(res);
        comboBo.setMode(Integer.parseInt(res.getGetMode()));

        BusinessComponentContext ctx = getBusinessComponentContext();
        SComSupportGeneralDataGetBC comboBc = new SComSupportGeneralDataGetBC(ctx);
        ctx.put(IBusinessComponent.DB_CONNECTION_KEY, conn);
        ctx.put(ICsMessage.REQUEST_MESSAGE_KEY, (comboBo));

        comboBc.action();
        comboBo = (SComSupportGeneralDataGetBO) ctx.get(ICsMessage.RESPONSE_MESSAGE_KEY);

        transMessage(res, comboBo);

        return res;

    }

    /**
     * <p>[概 要] SComMonitorCooperDataBOの適切なフィールドにSComEquipDataBOの値をコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param monitorCooper SComMonitorCooperBOオブジェクト
     * @param comboBo 返却用メッセージオブジェクト
     * @return int コピーしたデータの件数
     */
    private int transMessage(SComMonitorCooperDataBO monitorCooper, SComSupportGeneralDataGetBO comboBo) {

        List records = comboBo.getResult();
        int result = 0;

        String mode = null;
        String code = null;
        String view = null;

        for (Iterator it = records.iterator(); it.hasNext();) {
            HashMap row = (HashMap) it.next();
            HashMap cooperHash = new HashMap();

            mode = row.get(SComSupportGeneralDataGetBO.KEY_MODE).toString();
            code = row.get(SComSupportGeneralDataGetBO.KEY_CODE).toString();
            view = row.get(SComSupportGeneralDataGetBO.KEY_VALUE).toString();

            cooperHash.put(SComMonitorCooperDataBO.KEY_MODE, mode);
            cooperHash.put(SComMonitorCooperDataBO.COMBO_CODE, code);
            cooperHash.put(SComMonitorCooperDataBO.COMBO_VIEW, view);

            monitorCooper.addResult(cooperHash);
            if (MHH.isDebug()) {
                MHH.debug("SComMonitorCooperDataBC#transMessage"
                        + "row.toString()=" + row.toString());
            }
            result++;
        }
        return result;
    }
}

/*
 * $Log: SComMonitorCooperDataBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

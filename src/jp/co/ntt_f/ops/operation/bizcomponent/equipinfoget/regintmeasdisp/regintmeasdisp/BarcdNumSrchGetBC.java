package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdisp;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.EngineFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.SotiIfCdConstants;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.BarcdEquipInfoGetRsltBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.EquipInfoBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.IBilInfo;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.IReceptEquipInfoGetBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.IReceptEquipInfoGetRsltBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.InstBilInfoBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.ListInfoBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.ReceptEquipInfoBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.SupplyInfoGetRsltBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.ListInfoBO.CdComparator;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.ListInfoBO.NmComparator;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] バーコード番号検索処理ビジネスコンポネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/02 CWK2-0044 PT3 対応。
 *            2006/09/12 CWK2-0122 MA 対応。
 *            2006/09/14 CWK2-0159 MA 対応。
 *            2006/11/17 CWK2-0016 S後 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2006/08/02 伊藤 正顕 CWK2-0044 PT3 故障改修
 * @author 2006/09/12 野崎 啓史 CWK2-0122 MA 故障対応
 * @author 2006/09/14 野崎 啓史 CWK2-0159 MA 故障対応
 * @author 2006/11/17 野崎 啓史 CWK2-0016 S後 故障対応
 */
public class BarcdNumSrchGetBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BarcdNumSrchGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(BarcdNumSrchGetBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "バーコード番号検索処理ビジネスコンポネント";

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "BarcdNumSrchGetBC";

    /**
     * バーコード番号検索処理実行パラメータのバインドキーです。
     * <code>BarcdNumSrchGetBC</code> を実行する際は
     * <code>BusinessComponentContext</code> に
     * このバインドキーで必ず設定する必要があります。
     */
    static final String REQUEST_BO_KEY = "BarcdNumSrchGetBO";

    /**
     * バーコード番号検索処理のバインドキーです。
     * <code>BarcdNumSrchGetBC</code> を実行する際は <code>BusinessComponentContext</code>
     * にこのバインドキーで必ず設定する必要があります。
     */
    static final String RESPONSE_BO_KEY = "BarcdNumSrchGetRsltBO";

    /**
     * 検索結果が該当データなしの場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_CC01001 = "CC01001";

    // CWK2-0159MA 追加開始
    /**
     * 監視装置を表す装置群CDです。
     */
    private static final int SOTIGN_CD_MONITORING_EQUIP = 17;
    // CWK2-0159MA 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext ビジネスコンポネントコンテキスト
     */
    public BarcdNumSrchGetBC(BusinessComponentContext componentContext) {

        super(componentContext);
    }


    /**
     * <p>[概 要] バーコード番号検索処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        try {

            // バーコード番号検索処理実行パラメータを取得
            IReceptEquipInfoGetBO requestBO = (IReceptEquipInfoGetBO)context.get(REQUEST_BO_KEY);

            // バーコード番号検索処理結果を取得
            IReceptEquipInfoGetRsltBO responseBO = (IReceptEquipInfoGetRsltBO)context.get(RESPONSE_BO_KEY);

            // DBコネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // 資産管理会社条件要否フラグ
            boolean sisnkaiFlg = isNeededSisnkai(conn, requestBO);
            requestBO.setNeededSisnkai(sisnkaiFlg);

            //CWK2-0044PT3 追加開始
            if (!requestBO.isRedispCtrlFlg() || requestBO.isEquipChangeFlg()) {
                // 再表示制御処理以外 または 設備変更有り の場合
            //CWK2-0044PT3 追加終了

            // バーコード設備情報取得
            BarcdEquipInfoGetDAO barcdEquipGetDAO = new BarcdEquipInfoGetDAO(requestBO.getUserId());
            List barcdEquipList = (List)barcdEquipGetDAO.select(conn, requestBO);
            if (barcdEquipList.isEmpty()) {
                // 該当データなしの場合
                AbstractCsMessage responseMessage = (AbstractCsMessage)responseBO;
                responseMessage.setProcessResult(IReceptEquipInfoGetRsltBO.PROCESS_RESULT_NO_EQUIP);
                responseMessage.setDialogMessageId(MESSAGE_ID_CC01001);
                responseMessage.setDialogMessage(MessageHandlerUtil.getMessage(MESSAGE_ID_CC01001));
                responseBO.setNeededSisnkai(sisnkaiFlg);
                // 設置ビル情報
                InstBilInfoBO bilInfoBO = new InstBilInfoBO();
                bilInfoBO.setSitenNm("？？？？？");
                bilInfoBO.setEigyoNm("？？？？？");
                bilInfoBO.setScNm("？？？？？？？？？？");
                bilInfoBO.setBillNm("？？？？？？？？？？？？");
                bilInfoBO.setBillKnm("？？？？？？？？？？？？？？？？？？？？？？？？？？？？？？");
                bilInfoBO.setSisnkaiNm("？？？？？？？？？？？？？？？？？？？？");
                bilInfoBO.setEngineNm("？？？？？");
                responseBO.setInstBilInfoBO(bilInfoBO);

                // 処理終了
                throw new EscapeBusinessComponentException();
            }

            // 設置ビル情報取得
            InstBilInfoBO instBilBO = ((BarcdEquipInfoGetRsltBO)barcdEquipList.get(0)).getInstBilInfoBO();
            if (MHH.isDebug()) {
                MHH.debug("バーコード設備情報取得結果 ビル情報[0]：" + instBilBO);
            }
            // バーコード検索で取得したビルコードを設定する。
            requestBO.setBillId(instBilBO.getBillId());
            // エンジン有無、エンジン有無名称設定
            if (requestBO.isCustomerUser()) {
                // お客様端末の場合
                // エンジン有無取得

                int engineFlg = getEngineFlg(conn, requestBO);
                if (MHH.isDebug()) {
                    MHH.debug("エンジン有無：" + engineFlg);
                }
                // エンジン有無名称取得
                String engineNm = getEngineNm(conn, engineFlg);
                if (MHH.isDebug()) {
                    MHH.debug("エンジン有無名称：" + engineNm);
                }
                instBilBO.setEngineFlg(engineFlg);
                instBilBO.setEngineNm(engineNm);
            }

            // CWK2-0122MA 追加開始
            // CWK2-0016S後 修正行
            //if (!requestBO.isRedispCtrlFlg() && !requestBO.isCustomerUser()) {
            if (!requestBO.isCustomerUser()) {

                // 設置ビル情報取得
                EquipCompareDataExistCheckDAO equipCheckDAO = new EquipCompareDataExistCheckDAO(requestBO.getUserId());
                List equipCompCheckList = (List)(equipCheckDAO.select(conn, requestBO));
                boolean equipComp = ((Boolean)equipCompCheckList.get(0)).booleanValue();
                if (MHH.isDebug()) {
                    MHH.debug("設備比較用データ存在有無：" + equipComp);
                }
                instBilBO.setEquipComp(equipComp);
            }
            // CWK2-0122MA 追加終了

            // 供給先情報取得
            SupplyInfoGetDAO supplyGetDAO = new SupplyInfoGetDAO(requestBO.getUserId());
            List supplyList = (List)supplyGetDAO.select(conn, requestBO);

            // 返却パラメータ設定
            setResponse(responseBO, sisnkaiFlg, barcdEquipList, supplyList);

            // CWK2-0016S後 修正開始
            } else if (!requestBO.isCustomerUser()) {

                InstBilInfoBO instBilBO = new InstBilInfoBO();
                // 設置ビル情報取得
                EquipCompareDataExistCheckDAO equipCheckDAO = new EquipCompareDataExistCheckDAO(requestBO.getUserId());
                List equipCompCheckList = (List)(equipCheckDAO.select(conn, requestBO));
                boolean equipComp = ((Boolean)equipCompCheckList.get(0)).booleanValue();
                if (MHH.isDebug()) {
                    MHH.debug("設備比較用データ存在有無：" + equipComp);
                }
                instBilBO.setEquipComp(equipComp);

                // 処理結果
                ((AbstractCsMessage)responseBO).setProcessResult(ProcessResultConstants.NORMAL);

                // 設置ビル情報設定
                responseBO.setInstBilInfoBO(instBilBO);
            // CWK2-0016S後 追加終了
            //CWK2-0044PT3 追加開始
            }
            //CWK2-0044PT3 追加終了
        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "終了");
        }
    }


    /**
     * <p>[概 要] 資産管理会社条件の要否を判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param requestBO バーコード番号検索処理実行パラメータ
     * @return 資産管理会社条件要の場合はtrue、資産管理会社条件不要の場合はfalse
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private boolean isNeededSisnkai(DBConnection conn, IReceptEquipInfoGetBO requestBO) throws SQLException {

        boolean sisnkaiFlg;

        if (requestBO.isCustomerUser()) {
            // お客様端末の場合
            OkKanSetSisnSrchDAO okKanSetSisnSrchDAO = new OkKanSetSisnSrchDAO(requestBO.getUserId());
            if (!okKanSetSisnSrchDAO.select(conn, requestBO).isEmpty()) {
                // 該当データありの場合
                sisnkaiFlg = false;        // 資産管理会社条件不要
            } else {
                // 該当データなしの場合
                sisnkaiFlg = true;         // 資産管理会社条件要
            }
        } else {
            // お客様端末以外の場合
            sisnkaiFlg = false;            // 資産管理会社条件不要
        }

        return sisnkaiFlg;
    }


    /**
     * <p>[概 要] エンジン有無を取得して返します。</p>
     * <p>[詳 細] 自ビルENG設置情報、他ビルENG設置情報を取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param requestBO バーコード番号検索処理実行パラメータ
     * @return エンジン有無
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private int getEngineFlg(DBConnection conn, IReceptEquipInfoGetBO requestBO) throws SQLException {

        int engineFlg = NullValueConstants.INT_NULL;

        // 自ビルENG設置情報取得(お客様端末)
        ThisBilEngInstInfoGetDAO thisBilEngGetDAO = new ThisBilEngInstInfoGetDAO(requestBO.getUserId());
        List thisBilEngList = (List)thisBilEngGetDAO.select(conn, requestBO);
        if (!thisBilEngList.isEmpty()) {
            // 該当データありの場合

            ThisBilEngInstInfoGetRsltBO rsltBO = (ThisBilEngInstInfoGetRsltBO) thisBilEngList.get(0);
            if (rsltBO.getBillOyaId() == null) {
                // 親ビルIDが未設定の場合
                engineFlg = EngineFlgConstants.EXIST;
            } else {
                // 親ビルIDが設定されている場合
                return EngineFlgConstants.EXIST_COMMON;
            }

        }

        // 他ビルENG設置情報取得(お客様端末)
        OtherBilEngInstInfoGetDAO otherBilEngGetDAO = new OtherBilEngInstInfoGetDAO(requestBO.getUserId());
        if (!otherBilEngGetDAO.select(conn, requestBO).isEmpty()) {
            // 該当データありの場合

            if (engineFlg == EngineFlgConstants.EXIST) {
                // エンジン有無が有の場合
                return EngineFlgConstants.EXIST_COMMON;
            } else {
                // エンジン有無が有以外の場合
                return EngineFlgConstants.NONE_COMMON;
            }
        } else {
            // 該当データなしの場合

            if (engineFlg == EngineFlgConstants.EXIST) {
                // エンジン有無が有の場合
                return EngineFlgConstants.EXIST;
            } else {
                // エンジン有無が有以外の場合
                return EngineFlgConstants.NONE;
            }
        }
    }


    /**
     * <p>[概 要] エンジン有無名称を取得して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param engineFlg エンジン有無
     * @return エンジン有無名称。取得できなかった場合は「？」埋めの文字列
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private String getEngineNm(DBConnection conn, int engineFlg) throws SQLException {

        String engineNm;

        // エンジン有無名称取得
        SelectClause selClause = new SelectClause();
        selClause.column("A_ENGINE_NM");

        WhereClause where = new WhereClause();
        where.intColumn("A_ENGINE_FLG").equal(engineFlg);

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createSelHintComment(PG_NAME));

        Iterator it = SimpleSQLExecuter.select(conn, "E_ENGINE", selClause, where, hint).iterator();
        if (it.hasNext()) {
            // 該当データありの場合
            engineNm = (String)((HashMap)it.next()).get("A_ENGINE_NM");
        } else {
            // 該当データなしの場合
            engineNm = "？？？？？";
        }

        return engineNm;
    }


    /**
     * <p>[概 要] バーコード番号検索処理結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] リスト情報は重複を省いてソートした結果を設定します。</p>
     * @param responseBO バーコード番号検索処理結果
     * @param sisnkaiFlg 資産管理会社条件要否フラグ
     * @param barcdEquipList バーコード設備情報取得結果
     * @param supplyList 供給先情報取得結果
     */
    private void setResponse(IReceptEquipInfoGetRsltBO responseBO, boolean sisnkaiFlg,
                               List barcdEquipList, List supplyList) {

        // 処理結果
        ((AbstractCsMessage)responseBO).setProcessResult(ProcessResultConstants.NORMAL);

        // 資産管理会社条件要否
        responseBO.setNeededSisnkai(sisnkaiFlg);

        // 設置ビル情報設定
        responseBO.setInstBilInfoBO(((BarcdEquipInfoGetRsltBO)barcdEquipList.get(0)).getInstBilInfoBO());

        // バーコード設備情報取得結果件数取得
        int barcdCnt = barcdEquipList.size();

        // 収容設備情報(M系)
        ReceptEquipInfoBO[] mSeriesBO = new ReceptEquipInfoBO[barcdCnt];
        // フロアリスト情報
        List floorListList = new ArrayList();
        // 資産管理会社リスト情報
        List coListList = new ArrayList();
        // 設備群リスト情報
        List equipListList = new ArrayList();

        for (int i = 0; i < barcdCnt; i++) {

            // バーコード設備情報取得結果取得
            BarcdEquipInfoGetRsltBO barcdBO = ((BarcdEquipInfoGetRsltBO)barcdEquipList.get(i));

            if (MHH.isDebug()) {
                MHH.debug("バーコード設備情報取得結果[" + i + "]：" + barcdBO);
            }

            // 収容設備情報(M系)
            mSeriesBO[i] = new ReceptEquipInfoBO();
            if (barcdBO.getDispEquipInfoBO().getSotiIfCd() == SotiIfCdConstants.SNMP) {
                // 設備I/F種別CDがSNMP装置の場合
                mSeriesBO[i].setClassType(ReceptEquipInfoBO.CLASS_TYPE_22);
            } else {
                // 設備I/F種別CDがSNMP装置以外の場合
                mSeriesBO[i].setClassType(ReceptEquipInfoBO.CLASS_TYPE_21);
            }

            // センタ接続装置情報
            EquipInfoBO centerEquipBO = createBillEquipInfo(barcdBO.getInstBilInfoBO());
            mSeriesBO[i].setCenterConnectEquipInfoBO(centerEquipBO);

            // 情報転送装置情報
            EquipInfoBO infoEquipBO = createBillEquipInfo(barcdBO.getInstBilInfoBO());
            mSeriesBO[i].setInfoTransEquipInfoBO(infoEquipBO);

            // 情報転送装置ユニット情報
            EquipInfoBO infoEquipUnitBO = createBillEquipInfo(barcdBO.getInstBilInfoBO());
            mSeriesBO[i].setInfoTransEquipUnitInfoBO(infoEquipUnitBO);

            // 監視装置情報
            EquipInfoBO monitorEquipBO = new EquipInfoBO();
            monitorEquipBO.setDivId(barcdBO.getDispEquipInfoBO().getDivId());
            monitorEquipBO.setFloorCd(barcdBO.getDispEquipInfoBO().getFloorCd());
            monitorEquipBO.setFloorNm(barcdBO.getDispEquipInfoBO().getFloorNm());
            monitorEquipBO.setKikiCd(barcdBO.getDispEquipInfoBO().getKikiCd());
            monitorEquipBO.setDivNm1(barcdBO.getDispEquipInfoBO().getDivNm1());
            monitorEquipBO.setDivNm2(barcdBO.getDispEquipInfoBO().getDivNm2());
            monitorEquipBO.setGoki(barcdBO.getDispEquipInfoBO().getGoki());
            mSeriesBO[i].setMonitorEquipInfoBO(monitorEquipBO);

            // 表示装置情報
            mSeriesBO[i].setDispEquipInfoBO(barcdBO.getDispEquipInfoBO());

            if (barcdBO.getDispEquipInfoBO().getFloorCd() != NullValueConstants.INT_NULL) {
                // フロアリスト情報
                ListInfoBO floorListBO = new ListInfoBO();
                floorListBO.setCd(barcdBO.getDispEquipInfoBO().getFloorCd());
                floorListBO.setNm(barcdBO.getDispEquipInfoBO().getFloorNm());
                floorListList.add(floorListBO);
            }

            if (barcdBO.getDispEquipInfoBO().getSisnkaiCd() != NullValueConstants.INT_NULL) {
                // 資産管理会社リスト情報
                ListInfoBO coListBO = new ListInfoBO();
                coListBO.setCd(barcdBO.getDispEquipInfoBO().getSisnkaiCd());
                coListBO.setNm(barcdBO.getDispEquipInfoBO().getSisnkaiNm());
                coListList.add(coListBO);
            }

            // CWK2-0159MA 修正開始
            //if (barcdBO.getDispEquipInfoBO().getSotignCd() != NullValueConstants.INT_NULL) {
            if (barcdBO.getDispEquipInfoBO().getSotignCd() != NullValueConstants.INT_NULL
                    && barcdBO.getDispEquipInfoBO().getSotignCd() != SOTIGN_CD_MONITORING_EQUIP) {
            // CWK2-0159MA 修正終了
                // 設備群リスト情報
                ListInfoBO equipListBO = new ListInfoBO();
                equipListBO.setCd(barcdBO.getDispEquipInfoBO().getSotignCd());
                equipListBO.setNm(barcdBO.getDispEquipInfoBO().getSotignNm());
                equipListList.add(equipListBO);
            }

        }

        // 収容設備情報(M系)設定
        responseBO.setReceptEquipInfoMSeriesGetRsltBO(mSeriesBO);

        if (!floorListList.isEmpty()) {
            // フロアリスト情報設定
            responseBO.setFloorListInfoBO(sortListInfo(floorListList, ListInfoBO.SORT_KEY_CD));
        }
        if (!coListList.isEmpty()) {
            // 資産管理会社リスト情報設定
            responseBO.setAsstManageCOListInfoBO(sortListInfo(coListList, ListInfoBO.SORT_KEY_NM));
        }
        if (!equipListList.isEmpty()) {
            // 設備群リスト情報
            responseBO.setEquipGroupListInfoBO(sortListInfo(equipListList, ListInfoBO.SORT_KEY_NM));
        }
        if (!supplyList.isEmpty()) {
            // 供給先情報設定
            responseBO.setSupplyInfoBO((SupplyInfoGetRsltBO[])supplyList.toArray
                                        (new SupplyInfoGetRsltBO[supplyList.size()]));
        }

        // 供給先情報取得結果件数取得
        int supplyCnt = supplyList.size();
        // 供給先リスト情報
        List supplyListList = new ArrayList();

        for (int i = 0; i < supplyCnt; i++) {
            // 供給先情報取得
            SupplyInfoGetRsltBO rsltBO = (SupplyInfoGetRsltBO)supplyList.get(i);
            // 供給先リスト情報
            if (rsltBO.getKyokyuCd() != NullValueConstants.INT_NULL) {
                ListInfoBO supplyListBO = new ListInfoBO();
                supplyListBO.setCd(rsltBO.getKyokyuCd());
                supplyListBO.setNm(rsltBO.getKyokyuNm());
                supplyListList.add(supplyListBO);
            }
        }
        if (!supplyListList.isEmpty()) {
            // 供給先リスト情報設定
            responseBO.setSupplyListInfoBO(sortListInfo(supplyListList, ListInfoBO.SORT_KEY_NM));
        }

    }


    /**
     * <p>[概 要] 装置情報のビル情報のみを作成して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billInfoBO 設置ビル情報
     * @return 装置情報
     */
    private EquipInfoBO createBillEquipInfo(InstBilInfoBO billInfoBO) {

        EquipInfoBO equipBO = new EquipInfoBO();
        equipBO.setBillDiv(IBilInfo.BILL_DIV_THIS);
        equipBO.setBillId(billInfoBO.getBillId());
        equipBO.setBillNm(billInfoBO.getBillNm());
        equipBO.setBillKnm(billInfoBO.getBillKnm());
        equipBO.setBlrankCd(billInfoBO.getBlrankCd());
        equipBO.setSitenCd(billInfoBO.getSitenCd());
        equipBO.setEigyoCd(billInfoBO.getEigyoCd());
        equipBO.setScCd(billInfoBO.getScCd());

        return equipBO;
    }


    /**
     * <p>[概 要] 指定されたリスト情報のリストから重複要素を省いてソートした結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] リスト情報のCDの重複を要素の重複とみなします。</p>
     * @param listInfoList リスト情報
     * @param sortKey ソートするキー
     * @return ソートされたリスト情報の配列。指定されたリスト情報が空の場合はnull
     */
    private ListInfoBO[] sortListInfo(List listInfoList, int sortKey) {

        if (listInfoList.isEmpty()) {
            return null;
        }

        // 重複を排除
        Map map = new HashMap();
        for (Iterator it = listInfoList.iterator(); it.hasNext();) {
            ListInfoBO listBO = (ListInfoBO)it.next();
            map.put(new Integer(listBO.getCd()), listBO);
        }

        // 配列に変換
        ListInfoBO[] listInfoBO = (ListInfoBO[])map.values().toArray(new ListInfoBO[map.size()]);

        Comparator comparator = null;
        if (sortKey == ListInfoBO.SORT_KEY_CD) {
            // CDでソート
            comparator = new CdComparator();
        } else if (sortKey == ListInfoBO.SORT_KEY_NM) {
            // 名称でソート
            comparator = new NmComparator();
        }

        Arrays.sort(listInfoBO, comparator);

        return listInfoBO;

    }


    /**
     * <p>[概 要] 機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機能名
     */
    public String getFunctionName() {

        return FUNCTION_NAME;
    }
}

/*
 * $Log: BarcdNumSrchGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
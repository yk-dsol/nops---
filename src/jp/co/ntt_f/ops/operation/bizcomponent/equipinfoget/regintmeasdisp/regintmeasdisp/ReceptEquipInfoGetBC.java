package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdisp;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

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
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.common.constants.EngineFlgConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.DispEquipInfoBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.EquipInfoBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.IBilInfo;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.IEquipInfo;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.IReceptEquipInfoGetBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.IReceptEquipInfoGetRsltBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.InstBilInfoBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.ListInfoBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.ReceptEquipGokiListInfoBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.ReceptEquipInfoBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.SupplyInfoGetRsltBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.ListInfoBO.CdComparator;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.ListInfoBO.NmComparator;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 収容設備情報取得処理ビジネスコンポネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/11 CWK2-0172 SI4 対応。
 *            2006/08/02 CWK2-0044 PT3 対応。
 *            2006/09/12 CWK2-0122 MA 対応。
 *            2006/09/14 CWK2-0159 MA 対応。
 *            2006/11/17 CWK2-0016 S後 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2006/05/11 伊藤 正顕 CWK2-0172 SI4 故障改修
 * @author 2006/08/02 伊藤 正顕 CWK2-0044 PT3 故障改修
 * @author 2006/09/12 野崎 啓史 CWK2-0122 MA 故障対応
 * @author 2006/09/14 野崎 啓史 CWK2-0159 MA 故障対応
 * @author 2006/11/17 野崎 啓史 CWK2-0016 S後 故障対応
 */
public class ReceptEquipInfoGetBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ReceptEquipInfoGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(ReceptEquipInfoGetBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "収容設備情報取得処理ビジネスコンポネント";

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "ReceptEquipInfoGetBC";

    /**
     * 収容設備情報取得処理実行パラメータのバインドキーです。
     * <code>ReceptEquipInfoGetBC</code> を実行する際は
     * <code>BusinessComponentContext</code> に
     * このバインドキーで必ず設定する必要があります。
     */
    static final String REQUEST_BO_KEY = "ReceptEquipInfoGetBO";

    /**
     * 収容設備情報取得処理結果のバインドキーです。
     * <code>ReceptEquipInfoGetBC</code> を実行する際は <code>BusinessComponentContext</code>
     * にこのバインドキーで必ず設定する必要があります。
     */
    static final String RESPONSE_BO_KEY = "ReceptEquipInfoGetRsltBO";

    /**
     * ビル情報取得で該当データがなく「ビル」エンティティに存在する場合のメッセージIDです。
     */
    private static final String MESSAGE_ID_CC01002 = "CC01002";

    /**
     * ビル情報取得で該当データがなく「ビル」エンティティに存在しない場合のメッセージIDです。
     */
    private static final String MESSAGE_ID_CC01010 = "CC01010";

    /**
     * 収容設備一覧取得で該当データがない場合のメッセージIDです。
     */
    private static final String MESSAGE_ID_CC01001 = "CC01001";

    /**
     * 「全収容単位」を表す収容装置・号器です。
     */
    private static final String RECEPT_EQUIP_GOKI_ALL = "全収容単位";

    /**
     * 「全SNMP設備」を表す収容装置・号器です。
     */
    private static final String RECEPT_EQUIP_GOKI_SNMP = "全ＳＮＭＰ設備";

    /**
     * 「B系収容なし」を表す収容装置・号器です。
     */
    private static final String RECEPT_EQUIP_GOKI_NO_BSERIES = "Ｂ系収容なし";
    /**
     * 半角スペースです。
     */
    private static final String SPACE_HAN = " ";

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
    public ReceptEquipInfoGetBC(BusinessComponentContext componentContext) {

        super(componentContext);
    }


    /**
     * <p>[概 要] 収容設備情報取得処理を実行します。</p>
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

            // 収容設備一覧取得処理実行パラメータを取得
            IReceptEquipInfoGetBO requestBO = (IReceptEquipInfoGetBO)context.get(REQUEST_BO_KEY);

            // 収容設備一覧取得処理結果を取得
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

            // ビル情報取得
            BilInfoGetDAO bilGetDAO = new BilInfoGetDAO(requestBO.getUserId());
            List billList = (List)bilGetDAO.select(conn, requestBO);
            if (billList.isEmpty()) {
                // 該当データなしの場合
                if (isExistingBill(conn, requestBO.getBillId())) {
                    // 「ビル」エンティティに存在する場合
                    AbstractCsMessage responseMessage = (AbstractCsMessage)responseBO;
                    responseMessage.setProcessResult(IReceptEquipInfoGetRsltBO.PROCESS_RESULT_NO_BILL);
                    responseMessage.setDialogMessageId(MESSAGE_ID_CC01002);
                    responseMessage.setDialogMessage(MessageHandlerUtil.getMessage(MESSAGE_ID_CC01002));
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
                } else {
                    // 「ビル」エンティティに存在しない場合
                    AbstractCsMessage responseMessage = (AbstractCsMessage)responseBO;
                    responseMessage.setProcessResult(IReceptEquipInfoGetRsltBO.PROCESS_RESULT_NO_BILL);
                    responseMessage.setDialogMessageId(MESSAGE_ID_CC01010);
                    responseMessage.setDialogMessage(MessageHandlerUtil.getMessage(MESSAGE_ID_CC01010));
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
                }
                // 処理終了
                throw new EscapeBusinessComponentException();
            }

            if (MHH.isDebug()) {
                MHH.debug("ビル情報[0]：" + billList.get(0));
            }

            // エンジン有無、エンジン有無名称設定
            if (requestBO.isCustomerUser()) {
                // お客様端末の場合
                // 設置ビル情報取得
                InstBilInfoBO instBilBO = (InstBilInfoBO)billList.get(0);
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
                InstBilInfoBO instBilBO = (InstBilInfoBO)billList.get(0);
                EquipCompareDataExistCheckDAO equipCheckDAO = new EquipCompareDataExistCheckDAO(requestBO.getUserId());
                List equipCompCheckList = (List)(equipCheckDAO.select(conn, requestBO));
                boolean equipComp = ((Boolean)equipCompCheckList.get(0)).booleanValue();
                if (MHH.isDebug()) {
                    MHH.debug("設備比較用データ存在有無：" + equipComp);
                }
                instBilBO.setEquipComp(equipComp);
            }
            // CWK2-0122MA 追加終了

            // 収容設備一覧(M系)取得
            ReceptEquipInfoMSeriesGetDAO mSeriesGetDAO = new ReceptEquipInfoMSeriesGetDAO(requestBO.getUserId());
            List mSeriesList = (List)mSeriesGetDAO.select(conn, requestBO);
            if (!mSeriesList.isEmpty()) {
                // 該当データありの場合

                // 情報転送装置、情報転送装置ユニットの装置情報取得
                XferEquipAndXFerunitEquipInfoDAO xferEquipInfoDAO =
                    new XferEquipAndXFerunitEquipInfoDAO(requestBO.getUserId());
                List xferEquipInfoList = (List)xferEquipInfoDAO.select(conn, requestBO);

                ReceptEquipInfoBO receptEquipInfoBO = null; // 収容設備一覧(M系)情報
                XferEquipAndXFerunitEquipInfoBO xferEquipInfoBO = null; // 情報転送装置、情報転送装置ユニットの装置情報
                for (int i = 0; i < xferEquipInfoList.size(); i++) {

                    xferEquipInfoBO = (XferEquipAndXFerunitEquipInfoBO)xferEquipInfoList.get(i);

                    for (int j = 0; j < mSeriesList.size(); j++) {

                        receptEquipInfoBO = (ReceptEquipInfoBO)mSeriesList.get(j);

                        DispEquipInfoBO dispEquipInfoBO = receptEquipInfoBO.getDispEquipInfoBO();

                        if ((xferEquipInfoBO.getSotiId()).equals(dispEquipInfoBO.getDivId())) {
                            // 装置IDが一致する場合

                            // 表示装置情報
                            dispEquipInfoBO.setSotignCd(xferEquipInfoBO.getSotignCd()); // 装置群CD
                            dispEquipInfoBO.setSotignNm(xferEquipInfoBO.getSotignNm()); // 装置群名称
                            dispEquipInfoBO.setUnitSu(xferEquipInfoBO.getUnitSu()); // ユニット数
                            dispEquipInfoBO.setUnitSyuMdt(xferEquipInfoBO.getUnitSyuMdt()); // ユニット数取得日時
                            dispEquipInfoBO.setSotiIfCd(xferEquipInfoBO.getSotiIfCd()); // 設備I/F種別

                            // 監視装置情報
                            EquipInfoBO monitorEquipInfoBO = receptEquipInfoBO.getMonitorEquipInfoBO();
                            monitorEquipInfoBO.setDivId(xferEquipInfoBO.getSotiId()); // 装置ID
                            monitorEquipInfoBO.setFloorCd(xferEquipInfoBO.getFloorCd()); // 設置フロアCD
                            monitorEquipInfoBO.setFloorNm(xferEquipInfoBO.getFloorNm()); // 設置フロア名称
                            monitorEquipInfoBO.setKikiCd(xferEquipInfoBO.getKikiCd()); // 機器品名CD
                            monitorEquipInfoBO.setDivNm1(xferEquipInfoBO.getSotNm1()); // 装置名称（共有）
                            monitorEquipInfoBO.setDivNm2(xferEquipInfoBO.getSotNm2()); // 装置名称（個別）
                            monitorEquipInfoBO.setGoki(xferEquipInfoBO.getGoki()); // 号器
                        }
                    }
                }
            }

            //CWK2-0172SI4 修正開始
//            // 収容設備一覧(B系)取得
//            ReceptEquipInfoBSeriesGetDAO bSeriesGetDAO = new ReceptEquipInfoBSeriesGetDAO(requestBO.getUserId());
//            List bSeriesList = (List)bSeriesGetDAO.select(conn, requestBO);
//
//            List noBSeriesList = new ArrayList();
//            if (!bSeriesList.isEmpty()) {
//                // 該当データありの場合
//                // 収容設備一覧(B系収容なし)取得
//                ReceptEquipInfoNoBSeriesGetDAO noBSeriesGetDAO
//                                            = new ReceptEquipInfoNoBSeriesGetDAO(requestBO.getUserId());
//                noBSeriesList = (List)noBSeriesGetDAO.select(conn, requestBO);
//            }

            List bSeriesList = new ArrayList();
            List noBSeriesList = new ArrayList();
            if (!requestBO.isCustomerUser()) {
                // お客様端末以外の場合

                // 収容設備一覧(B系)取得
                ReceptEquipInfoBSeriesGetDAO bSeriesGetDAO = new ReceptEquipInfoBSeriesGetDAO(requestBO.getUserId());
                bSeriesList = (List)bSeriesGetDAO.select(conn, requestBO);

                if (!bSeriesList.isEmpty()) {
                    // 該当データありの場合
                    // 収容設備一覧(B系収容なし)取得
                    ReceptEquipInfoNoBSeriesGetDAO noBSeriesGetDAO
                                                = new ReceptEquipInfoNoBSeriesGetDAO(requestBO.getUserId());
                    noBSeriesList = (List)noBSeriesGetDAO.select(conn, requestBO);
                }
            }
            //CWK2-0172SI4 修正終了

            if (mSeriesList.isEmpty() && bSeriesList.isEmpty()) {
                // 収容設備一覧(M系)取得、収容設備一覧(B系)取得の結果が該当データなしの場合
                AbstractCsMessage responseMessage = (AbstractCsMessage)responseBO;
                responseMessage.setProcessResult(IReceptEquipInfoGetRsltBO.PROCESS_RESULT_NO_EQUIP);
                responseMessage.setDialogMessageId(MESSAGE_ID_CC01001);
                responseMessage.setDialogMessage(MessageHandlerUtil.getMessage(MESSAGE_ID_CC01001));
                responseBO.setNeededSisnkai(sisnkaiFlg);
                // 設置ビル情報設定
                responseBO.setInstBilInfoBO((InstBilInfoBO)billList.get(0));

                // 処理終了
                throw new EscapeBusinessComponentException();

            }

            // 供給先情報取得
            SupplyInfoGetDAO supplyGetDAO = new SupplyInfoGetDAO(requestBO.getUserId());
            List supplyList = (List)supplyGetDAO.select(conn, requestBO);

            // 返却パラメータ設定
            setResponse(responseBO, sisnkaiFlg, billList, mSeriesList, bSeriesList, noBSeriesList, supplyList);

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
     * <p>[概 要] 指定されたビル ID のビルが「ビル」エンティティに存在するかどうかの判定を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param billId ビルID
     * @return 指定されたビル ID のビルが「ビル」エンティティに存在する場合 true 存在しない場合 false
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private boolean isExistingBill(DBConnection conn, String billId)
        throws SQLException {

        // ビル情報存在チェック
        SelectClause selClause = new SelectClause();
        selClause.column("A_BILL_ID");

        WhereClause where = new WhereClause();
        where.stringColumn("A_BILL_ID").equal(billId);
        where.intColumn("A_GENYOU_FLG").equal(GenyouFlgConstants.FLAG_ON);

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createSelHintComment(PG_NAME));

        Collection collection = SimpleSQLExecuter.select(conn, "E_KIKIBILL",
            selClause, where, hint);
        return !(collection == null || collection.isEmpty());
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
     * <p>[概 要] 収容設備一覧取得処理結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] リスト情報は重複を省いてソートした結果を設定します。</p>
     * @param responseBO 収容設備一覧取得処理結果
     * @param sisnkaiFlg 資産管理会社条件要否フラグ
     * @param billList ビル情報取得取得結果
     * @param mSeriesList 収容設備一覧(M系)取得結果
     * @param bSeriesList 収容設備一覧(B系)取得結果
     * @param noBSeriesList 収容設備一覧(B系収容なし)取得結果
     * @param supplyList 供給先情報取得結果
     */
    private void setResponse(IReceptEquipInfoGetRsltBO responseBO, boolean sisnkaiFlg, List billList,
                               List mSeriesList, List bSeriesList, List noBSeriesList, List supplyList) {

        // 処理結果
        ((AbstractCsMessage)responseBO).setProcessResult(ProcessResultConstants.NORMAL);

        // 資産管理会社条件要否
        responseBO.setNeededSisnkai(sisnkaiFlg);

        // 設置ビル情報設定
        responseBO.setInstBilInfoBO((InstBilInfoBO)billList.get(0));

        if (!mSeriesList.isEmpty()) {
            // 収容設備情報(M系)設定
            responseBO.setReceptEquipInfoMSeriesGetRsltBO((ReceptEquipInfoBO[])mSeriesList.toArray
                                                          (new ReceptEquipInfoBO[mSeriesList.size()]));
        }
        if (!bSeriesList.isEmpty()) {
            // 収容設備情報(B系)設定
            responseBO.setReceptEquipInfoBSeriesGetRsltBO(createEquipInfoBSeries(bSeriesList, mSeriesList));
            // 収容設備情報(B系収容なし)設定
            responseBO.setReceptEquipInfoNoBSeriesGetRsltBO(createEquipInfoNoBSeries(noBSeriesList, mSeriesList));
        }

        int mSize = mSeriesList.size();
        // フロアリスト情報
        List floorListList = new ArrayList();
        // 資産管理会社リスト情報
        List coListList = new ArrayList();
        // 設備群リスト情報
        List equipListList = new ArrayList();

        for (int i = 0; i < mSize; i++) {

            ReceptEquipInfoBO mSeries = (ReceptEquipInfoBO)mSeriesList.get(i);

            // 表示装置情報取得
            DispEquipInfoBO dispEquipBO = mSeries.getDispEquipInfoBO();

            if (dispEquipBO.getFloorCd() != NullValueConstants.INT_NULL) {
                // フロアリスト情報
                ListInfoBO floorListBO = new ListInfoBO();
                floorListBO.setCd(dispEquipBO.getFloorCd());
                floorListBO.setNm(dispEquipBO.getFloorNm());
                floorListList.add(floorListBO);
            }

            if (dispEquipBO.getSisnkaiCd() != NullValueConstants.INT_NULL) {
                // 資産管理会社リスト情報
                ListInfoBO coListBO = new ListInfoBO();
                coListBO.setCd(dispEquipBO.getSisnkaiCd());
                coListBO.setNm(dispEquipBO.getSisnkaiNm());
                coListList.add(coListBO);
            }

            // CWK2-0159MA 修正開始
            //if (dispEquipBO.getSotignCd() != NullValueConstants.INT_NULL) {
            if (dispEquipBO.getSotignCd() != NullValueConstants.INT_NULL
                    && dispEquipBO.getSotignCd() != SOTIGN_CD_MONITORING_EQUIP) {
            // CWK2-0159MA 修正終了
                // 設備群リスト情報
                ListInfoBO equipListBO = new ListInfoBO();
                equipListBO.setCd(dispEquipBO.getSotignCd());
                equipListBO.setNm(dispEquipBO.getSotignNm());
                equipListList.add(equipListBO);
            }
        }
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
        if (!mSeriesList.isEmpty()) {
            // 収容装置・号器リスト情報(M系)設定
            responseBO.setReceptEquipGokiListInfoMSeriesBO(createEquipGokiMSeries(mSeriesList));
        }
        if (!bSeriesList.isEmpty()) {
            // 収容装置・号器リスト情報(B系)設定
            responseBO.setReceptEquipGokiListInfoBSeriesBO(createEquipGokiBSeries(bSeriesList));
        }

    }

    /**
     * <p>[概 要] 収容設備情報(B系)を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bSeriesList 収容設備一覧(B系)情報のリスト
     * @param mSeriesList 収容設備一覧(M系)情報のリスト
     * @return 収容設備情報(B系)の配列
     */
    private ReceptEquipInfoBO[] createEquipInfoBSeries(List bSeriesList, List mSeriesList) {

        List equipInfoBSeriesList = new ArrayList();

        for (int i = 0, bSize = bSeriesList.size(); i < bSize; i++) {

            ReceptEquipInfoBSeriesGetRsltBO bSeries = (ReceptEquipInfoBSeriesGetRsltBO)bSeriesList.get(i);

            if (MHH.isDebug()) {
                MHH.debug("収容設備一覧(B系)[" + i + "]：" + bSeries);
            }

            if (bSeries.getBSeriesClassType() == IEquipInfo.CLASS_TYPE_RE) {
                // B系階層種別が「簡易RE」の場合

                ReceptEquipInfoBO equipInfoBSeries = new ReceptEquipInfoBO();
                // B系階層種別
                equipInfoBSeries.setClassType(bSeries.getBSeriesClassType());
                // 簡易RE装置情報
                equipInfoBSeries.setBkupREInfoBO(bSeries.getBkupREInfoBO());
                // 表示装置情報（簡易RE装置情報）
                equipInfoBSeries.setDispEquipInfoBO(bSeries.getBkupREInfoBO());

                equipInfoBSeriesList.add(equipInfoBSeries);

            } else {
                // B系階層種別が「簡易RE」以外の場合

                // 装置ID取得
                String equipId = bSeries.getEquipId();
                if (equipId == null) {
                    continue;
                }

                // 収容設備一覧(M系)情報をサーチ
                for (int j = 0, mSize = mSeriesList.size(); j < mSize; j++) {

                    ReceptEquipInfoBO mSeries = (ReceptEquipInfoBO) mSeriesList.get(j);

                    EquipInfoBO equipInfo = null;
                    if (bSeries.getEquipType() == ReceptEquipInfoBSeriesGetRsltBO.EQUIP_TYPE_INFO) {
                        // 設備種類が「情報転送装置」の場合
                        // 情報転送装置情報を取得
                        equipInfo = mSeries.getInfoTransEquipInfoBO();

                    } else if (bSeries.getEquipType() == ReceptEquipInfoBSeriesGetRsltBO.EQUIP_TYPE_SNMP) {
                        // 設備種類が「SNMP監視装置ID」の場合
                        // 監視装置情報を取得
                        equipInfo = mSeries.getMonitorEquipInfoBO();
                    }

                    if (equipId.equals(equipInfo.getDivId())) {
                        // 収容設備一覧(M系)情報の装置IDと一致

                        ReceptEquipInfoBO equipInfoBSeries = new ReceptEquipInfoBO();
                        // B系階層種別
                        equipInfoBSeries.setClassType(mSeries.getClassType());
                        // 簡易RE装置情報
                        equipInfoBSeries.setBkupREInfoBO(bSeries.getBkupREInfoBO());  // 収容設備一覧(B系)取得結果から設定
                        // 情報転送装置情報
                        equipInfoBSeries.setInfoTransEquipInfoBO(mSeries.getInfoTransEquipInfoBO());
                        // 情報転送装置ユニット情報
                        equipInfoBSeries.setInfoTransEquipUnitInfoBO(mSeries.getInfoTransEquipUnitInfoBO());
                        // 監視装置情報
                        equipInfoBSeries.setMonitorEquipInfoBO(mSeries.getMonitorEquipInfoBO());
                        // 表示装置情報
                        equipInfoBSeries.setDispEquipInfoBO(mSeries.getDispEquipInfoBO());

                        equipInfoBSeriesList.add(equipInfoBSeries);
                    }
                }
            }
        }

        return (ReceptEquipInfoBO[])equipInfoBSeriesList.toArray
                                                  (new ReceptEquipInfoBO[equipInfoBSeriesList.size()]);

    }


    /**
     * <p>[概 要] 収容設備情報(B系収容なし)を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param noBSeriesList 収容設備一覧(B系収容なし)情報のリスト
     * @param mSeriesList 収容設備一覧(M系)情報のリスト
     * @return 収容設備情報(B系収容なし)の配列
     */
    private ReceptEquipInfoBO[] createEquipInfoNoBSeries(List noBSeriesList, List mSeriesList) {

        List equipInfoNoBSeriesList = new ArrayList();

        for (int i = 0, size = noBSeriesList.size(); i < size; i++) {

            ReceptEquipInfoNoBSeriesGetRsltBO noBSeries
                                            = (ReceptEquipInfoNoBSeriesGetRsltBO)noBSeriesList.get(i);

            if (MHH.isDebug()) {
                MHH.debug("収容設備情報(B系収容なし)[" + i + "]：" + noBSeries);
            }

            // 装置ID取得
            String equipId = noBSeries.getDivId();

            // 収容設備一覧(M系)情報をサーチ
            for (int j = 0, mSize = mSeriesList.size(); j < mSize; j++) {

                ReceptEquipInfoBO mSeries = (ReceptEquipInfoBO)mSeriesList.get(j);

                EquipInfoBO equipInfo = null;
                if (noBSeries.getEquipKind() == ReceptEquipInfoNoBSeriesGetRsltBO.EQUIP_KIND_INFO) {
                    // 設備種類が「情報転送装置」の場合
                    // 情報転送装置情報を取得
                    equipInfo = mSeries.getInfoTransEquipInfoBO();

                } else if (noBSeries.getEquipKind() == ReceptEquipInfoNoBSeriesGetRsltBO.EQUIP_KIND_SNMP) {
                    // 設備種類が「SNMP監視装置」の場合
                    // 監視装置情報を取得
                    equipInfo = mSeries.getMonitorEquipInfoBO();
                }

                if (equipId.equals(equipInfo.getDivId())) {
                    // 収容設備一覧(M系)情報の装置IDと一致

                    ReceptEquipInfoBO equipInfoNoBSeries = new ReceptEquipInfoBO();
                    // M系階層種別
                    equipInfoNoBSeries.setClassType(mSeries.getClassType());
                    // センタ接続装置情報
                    equipInfoNoBSeries.setCenterConnectEquipInfoBO(mSeries.getCenterConnectEquipInfoBO());
                    // 情報転送装置情報
                    equipInfoNoBSeries.setInfoTransEquipInfoBO(mSeries.getInfoTransEquipInfoBO());
                    // 情報転送装置ユニット情報
                    equipInfoNoBSeries.setInfoTransEquipUnitInfoBO(mSeries.getInfoTransEquipUnitInfoBO());
                    // 監視装置情報
                    equipInfoNoBSeries.setMonitorEquipInfoBO(mSeries.getMonitorEquipInfoBO());
                    // 表示装置情報
                    equipInfoNoBSeries.setDispEquipInfoBO(mSeries.getDispEquipInfoBO());

                    equipInfoNoBSeriesList.add(equipInfoNoBSeries);
                }
            }

        }

        return (ReceptEquipInfoBO[])equipInfoNoBSeriesList.toArray
                                            (new ReceptEquipInfoBO[equipInfoNoBSeriesList.size()]);

    }


    /**
     * <p>[概 要] 収容装置・号器リスト情報(M系)を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param mSeriesList 収容設備一覧(M系)情報のリスト
     * @return 収容装置・号器リスト情報(M系)の配列
     */
    private ReceptEquipGokiListInfoBO[] createEquipGokiMSeries(List mSeriesList) {

        // センタ接続装置情報リスト情報のリスト
        List centerList = new ArrayList();
        // 情報転送装置情報(自ビル)リスト情報のリスト
        List thisBillList = new ArrayList();
        // 情報転送装置情報(他ビル)リスト情報のリスト
        List otherBillList = new ArrayList();

        // 収容設備一覧(M系)情報ごとの処理
        for (int i = 0, size = mSeriesList.size(); i < size; i++) {

            ReceptEquipInfoBO mSeries = (ReceptEquipInfoBO)mSeriesList.get(i);

            if (MHH.isDebug()) {
                MHH.debug("収容設備一覧(M系)[" + i + "]：" + mSeries);
            }

            ReceptEquipGokiListInfoBO equipGokiBO = new ReceptEquipGokiListInfoBO();
            EquipInfoBO mEquipBO = null;

            int type = mSeries.getClassType();
            if (type == ReceptEquipInfoBO.CLASS_TYPE_1 || type == ReceptEquipInfoBO.CLASS_TYPE_2) {
                // センタ接続装置から取得
                mEquipBO = mSeries.getCenterConnectEquipInfoBO();

                if (mEquipBO.getBillDiv() == IBilInfo.BILL_DIV_THIS) {
                    // 自ビルの場合

                    // 収容種別
                    equipGokiBO.setReceptKind(ReceptEquipGokiListInfoBO.RECEPT_KIND_CENTER_ALL);
                    // 収容装置・号器
                    equipGokiBO.setReceptEquipGoki(getEquipGokiString(mEquipBO) + "（全て）");
                    // センタ接続装置情報用リストに追加
                    centerList.add(equipGokiBO);
                    // その他の情報を設定
                    setEquipGoki(equipGokiBO, mEquipBO);

                    equipGokiBO = new ReceptEquipGokiListInfoBO();
                    // 収容種別
                    equipGokiBO.setReceptKind(ReceptEquipGokiListInfoBO.RECEPT_KIND_CENTER_CHOKU);
                    // 収容装置・号器
                    equipGokiBO.setReceptEquipGoki(getEquipGokiString(mEquipBO) + "直収");
                    // センタ接続装置情報用リストに追加
                    centerList.add(equipGokiBO);
                    // その他の情報を設定
                    setEquipGoki(equipGokiBO, mEquipBO);
                }
            }

            // 情報転送装置から取得
            mEquipBO = mSeries.getInfoTransEquipInfoBO();

            if (mEquipBO.getBillDiv() == IBilInfo.BILL_DIV_THIS) {
                // 自ビルの場合
                if ((type >= ReceptEquipInfoBO.CLASS_TYPE_5 && type <= ReceptEquipInfoBO.CLASS_TYPE_8)
                 || (type >= ReceptEquipInfoBO.CLASS_TYPE_12 && type <= ReceptEquipInfoBO.CLASS_TYPE_15)) {
                    // 情報転送装置(RE)の場合
                    // 収容種別
                    equipGokiBO.setReceptKind(ReceptEquipGokiListInfoBO.RECEPT_KIND_INFO_RE);

                } else if ((type >= ReceptEquipInfoBO.CLASS_TYPE_9 && type <= ReceptEquipInfoBO.CLASS_TYPE_11)
                         || (type >= ReceptEquipInfoBO.CLASS_TYPE_16 && type <= ReceptEquipInfoBO.CLASS_TYPE_18)) {
                    // 情報転送装置(仮想RE)の場合
                    // 収容種別
                    equipGokiBO.setReceptKind(ReceptEquipGokiListInfoBO.RECEPT_KIND_INFO_VIRTUAL_RE);

                } else {
                    // 上記以外の場合
                    continue;
                }

                // 収容装置・号器
                equipGokiBO.setReceptEquipGoki(getEquipGokiString(mEquipBO));
                // 情報転送装置情報(自ビル)用リストに追加
                thisBillList.add(equipGokiBO);
                // その他の情報を設定
                setEquipGoki(equipGokiBO, mEquipBO);

            } else if (mEquipBO.getBillDiv() == IBilInfo.BILL_DIV_OTHER) {
                // 他ビルの場合
                if ((type >= ReceptEquipInfoBO.CLASS_TYPE_1 && type <= ReceptEquipInfoBO.CLASS_TYPE_8)
                 || (type >= ReceptEquipInfoBO.CLASS_TYPE_12 && type <= ReceptEquipInfoBO.CLASS_TYPE_15)) {
                    // 情報転送装置(RE)の場合
                    // 収容種別
                    equipGokiBO.setReceptKind(ReceptEquipGokiListInfoBO.RECEPT_KIND_INFO_RE);
                } else if ((type >= ReceptEquipInfoBO.CLASS_TYPE_9 && type <= ReceptEquipInfoBO.CLASS_TYPE_11)
                         || (type >= ReceptEquipInfoBO.CLASS_TYPE_16 && type <= ReceptEquipInfoBO.CLASS_TYPE_18)) {
                    // 情報転送装置(仮想RE)の場合
                    // 収容種別
                    equipGokiBO.setReceptKind(ReceptEquipGokiListInfoBO.RECEPT_KIND_INFO_VIRTUAL_RE);

                } else {
                    // 上記以外の場合
                    continue;
                }

                // 収容装置・号器
                equipGokiBO.setReceptEquipGoki(getEquipGokiString(mEquipBO));
                // 情報転送装置情報(他ビル)用リストに追加
                otherBillList.add(equipGokiBO);
                // その他の情報を設定
                setEquipGoki(equipGokiBO, mEquipBO);
            }
        }

        List equipGokiList = new ArrayList();

        ReceptEquipGokiListInfoBO equipGokiBO = new ReceptEquipGokiListInfoBO();
        equipGokiBO.setReceptKind(ReceptEquipGokiListInfoBO.RECEPT_KIND_ALL);
        equipGokiBO.setReceptEquipGoki(RECEPT_EQUIP_GOKI_ALL);
        equipGokiList.add(equipGokiBO);

        // センタ接続装置情報リスト情報設定
        equipGokiList.addAll(sortEquipGokiList(centerList));
        // 情報転送装置情報(自ビル)リスト情報設定
        equipGokiList.addAll(sortEquipGokiList(thisBillList));

        equipGokiBO = new ReceptEquipGokiListInfoBO();
        equipGokiBO.setReceptKind(ReceptEquipGokiListInfoBO.RECEPT_KIND_SNMP);
        equipGokiBO.setReceptEquipGoki(RECEPT_EQUIP_GOKI_SNMP);
        equipGokiList.add(equipGokiBO);

        // 情報転送装置情報(他ビル)リスト情報設定
        setOtherBillList(otherBillList, equipGokiList);

        if (MHH.isDebug()) {
            MHH.debug("収容装置・号器リスト情報(M系)：" + equipGokiList);
        }
        return (ReceptEquipGokiListInfoBO[]) equipGokiList.toArray
                                    (new ReceptEquipGokiListInfoBO[equipGokiList.size()]);

    }


    /**
     * <p>[概 要] 収容装置・号器リスト情報(M系)にセンタ接続装置、または情報転送装置の情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param equipGokiBO 収容装置・号器リスト情報(M系)
     * @param mEquipBO 収容設備一覧(M系)情報
     */
    private void setEquipGoki(ReceptEquipGokiListInfoBO equipGokiBO, EquipInfoBO mEquipBO) {

        // ビル区分
        equipGokiBO.setBillDiv(mEquipBO.getBillDiv());
        // ビルID
        equipGokiBO.setBillId(mEquipBO.getBillId());
        // ビル名称
        equipGokiBO.setBillNm(mEquipBO.getBillNm());

        // ビル読み仮名称
        String billKnm = mEquipBO.getBillKnm();
        if (billKnm != null) {
            equipGokiBO.setBillKnm(billKnm);
        } else {
            // 未設定の場合は、ソート順が最後尾の文字列を代入
            char[] billKnmMaxValue = new char[60];
            for (int i = 0; i < 60; i++) {
                billKnmMaxValue[i] = Character.MAX_VALUE;
            }
            equipGokiBO.setBillKnm(new String(billKnmMaxValue));
        }

        // ビルランクCD
        equipGokiBO.setBlrankCd(mEquipBO.getBlrankCd());
        // ブロック支店CD
        equipGokiBO.setSitenCd(mEquipBO.getSitenCd());
        // 県域支店CD
        equipGokiBO.setEigyoCd(mEquipBO.getEigyoCd());
        // サービスセンタCD
        equipGokiBO.setScCd(mEquipBO.getScCd());
        // 装置ID
        equipGokiBO.setDivId(mEquipBO.getDivId());
        // 以下、ソートキー
        // 設置フロアCD
        equipGokiBO.setFloorCd(mEquipBO.getFloorCd());
        // 機器品名CD
        equipGokiBO.setKikiCd(mEquipBO.getKikiCd());
        // 号器
        equipGokiBO.setGoki(mEquipBO.getGoki());
    }


    /**
     * <p>[概 要] 収容装置・号器リスト情報(B系)を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bSeriesList 収容設備一覧(B系)情報のリスト
     * @return 収容装置・号器リスト情報(B系)の配列
     */
    private ReceptEquipGokiListInfoBO[] createEquipGokiBSeries(List bSeriesList) {

        // 簡易RE情報(自ビル)リスト情報のリスト
        List thisBillList = new ArrayList();
        // 簡易RE情報(他ビル)リスト情報のリスト
        List otherBillList = new ArrayList();

        // 収容設備一覧(B系)情報ごとの処理
        for (int i = 0, size = bSeriesList.size(); i < size; i++) {

            ReceptEquipInfoBSeriesGetRsltBO bSeries = (ReceptEquipInfoBSeriesGetRsltBO)bSeriesList.get(i);
            if (MHH.isDebug()) {
                MHH.debug("収容設備一覧(B系)[" + i + "]：" + bSeries);
            }
            ReceptEquipGokiListInfoBO equipGokiBO = new ReceptEquipGokiListInfoBO();
            EquipInfoBO bEquipBO = null;

            bEquipBO = bSeries.getBkupREInfoBO();
            // 収容種別
            equipGokiBO.setReceptKind(ReceptEquipGokiListInfoBO.RECEPT_KIND_SIMPLE_RE);
            // 収容装置・号器
            equipGokiBO.setReceptEquipGoki(getEquipGokiString(bEquipBO));
            // ビル区分
            equipGokiBO.setBillDiv(bEquipBO.getBillDiv());
            // ビルID
            equipGokiBO.setBillId(bEquipBO.getBillId());
            // ビル名称
            equipGokiBO.setBillNm(bEquipBO.getBillNm());

            // ビル読み仮名称
            String billKnm = bEquipBO.getBillKnm();
            if (billKnm != null) {
                equipGokiBO.setBillKnm(billKnm);
            } else {
                // 未設定の場合は、ソート順が最後尾の文字列を代入
                char[] billKnmMaxValue = new char[60];
                for (int j = 0; i < 60; i++) {
                    billKnmMaxValue[j] = Character.MAX_VALUE;
                }
                equipGokiBO.setBillKnm(new String(billKnmMaxValue));
            }

            // ビルランクCD
            equipGokiBO.setBlrankCd(bEquipBO.getBlrankCd());
            // ブロック支店CD
            equipGokiBO.setSitenCd(bEquipBO.getSitenCd());
            // 県域支店CD
            equipGokiBO.setEigyoCd(bEquipBO.getEigyoCd());
            // サービスセンタCD
            equipGokiBO.setScCd(bEquipBO.getScCd());
            // 簡易REID
            equipGokiBO.setDivId(bEquipBO.getDivId());
            // 以下、ソートキー
            // 設置フロアCD
            equipGokiBO.setFloorCd(bEquipBO.getFloorCd());
            // 機器品名CD
            equipGokiBO.setKikiCd(bEquipBO.getKikiCd());
            // 号器
            equipGokiBO.setGoki(bEquipBO.getGoki());

            if (bEquipBO.getBillDiv() == IBilInfo.BILL_DIV_THIS) {
                // 自ビルの場合
                // 情報転送装置情報(自ビル)用リストに追加
                thisBillList.add(equipGokiBO);

            } else if (bEquipBO.getBillDiv() == IBilInfo.BILL_DIV_OTHER) {
                // 他ビルの場合
                // 情報転送装置情報(他ビル)用リストに追加
                otherBillList.add(equipGokiBO);

            }

        }

        List equipGokiList = new ArrayList();

        ReceptEquipGokiListInfoBO equipGokiBO = new ReceptEquipGokiListInfoBO();
        equipGokiBO.setReceptKind(ReceptEquipGokiListInfoBO.RECEPT_KIND_ALL);
        equipGokiBO.setReceptEquipGoki(RECEPT_EQUIP_GOKI_ALL);
        equipGokiList.add(equipGokiBO);

        // 簡易RE情報(自ビル)リスト情報設定
        equipGokiList.addAll(sortEquipGokiList(thisBillList));

        equipGokiBO = new ReceptEquipGokiListInfoBO();
        equipGokiBO.setReceptKind(ReceptEquipGokiListInfoBO.RECEPT_KIND_NO_BSERIES);
        equipGokiBO.setReceptEquipGoki(RECEPT_EQUIP_GOKI_NO_BSERIES);
        equipGokiList.add(equipGokiBO);

        // 簡易RE情報(他ビル)リスト情報設定
        setOtherBillList(otherBillList, equipGokiList);

        if (MHH.isDebug()) {
            MHH.debug("収容装置・号器リスト情報(B系)：" + equipGokiList);
        }
        return (ReceptEquipGokiListInfoBO[]) equipGokiList.toArray
                                    (new ReceptEquipGokiListInfoBO[equipGokiList.size()]);

    }


    /**
     * <p>[概 要] 収容装置・号器リスト情報の他ビル(区切り)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param otherBillInfo 収容装置・号器リスト情報(他ビル)
     * @param equipGokiList 収容装置・号器リスト情報(M系)、または収容装置・号器リスト情報(B系)
     */
    private void setOtherBillList(List otherBillInfo, List equipGokiList) {

        ReceptEquipGokiListInfoBO equipGokiBO;
        String prevBillNm = null;

        // ソート
        List otherBillSet = sortEquipGokiList(otherBillInfo);
        for (Iterator it = otherBillSet.iterator(); it.hasNext();) {
            ReceptEquipGokiListInfoBO listBO = (ReceptEquipGokiListInfoBO)it.next();
            if (prevBillNm == null || !prevBillNm.equals(listBO.getBillNm())) {
                // 最初のレコード、または一つ前のビル名称と異なる場合
                // 「他ビル(区切り)」設定
                equipGokiBO = new ReceptEquipGokiListInfoBO();
                // 収容種別
                equipGokiBO.setReceptKind(ReceptEquipGokiListInfoBO.RECEPT_KIND_OTHER_BILL);
                // 収容装置・号器
                equipGokiBO.setReceptEquipGoki("（" + listBO.getBillNm() + "）");
                // ビル区分
                equipGokiBO.setBillDiv(listBO.getBillDiv());
                // ビルID
                equipGokiBO.setBillId(listBO.getBillId());
                // ビル名称
                equipGokiBO.setBillNm(listBO.getBillNm());
                // ビル読み仮名称
                equipGokiBO.setBillKnm(listBO.getBillKnm());
                // ビルランクCD
                equipGokiBO.setBlrankCd(listBO.getBlrankCd());
                // ブロック支店CD
                equipGokiBO.setSitenCd(listBO.getSitenCd());
                // 県域支店CD
                equipGokiBO.setEigyoCd(listBO.getEigyoCd());
                // サービスセンタCD
                equipGokiBO.setScCd(listBO.getScCd());

                equipGokiList.add(equipGokiBO);
            }
            // 他ビルリスト情報設定
            equipGokiList.add(listBO);
            // ビル名称を保持
            prevBillNm = listBO.getBillNm();
        }
    }


    /**
     * <p>[概 要] 収容装置・号器リスト情報の設備・号器の文字列を編集して返します。</p>
     * <p>[詳 細] 設置フロアCDは10バイトまで、号器は4バイトまで、号器までは73バイトまで
     *            右側に空白を埋めて補整します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param equipBO 装置情報
     * @return 設備・号器
     */
    private String getEquipGokiString(EquipInfoBO equipBO) {

        return StringUtil.rightPadding
                (StringUtil.rightPadding(equipBO.getFloorNm(), SPACE_HAN, 10)
                + SPACE_HAN
                + equipBO.getDivNm1()
                + SPACE_HAN
                + StringUtil.toEmptyString(equipBO.getDivNm2())
                , SPACE_HAN, 73)
                + StringUtil.leftPadding(String.valueOf(equipBO.getGoki()), SPACE_HAN, 4);
    }


    /**
     * <p>[概 要] 指定された収容装置・号器リスト情報のリストから重複要素を省いてソートした結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 収容種別、ビルID、装置IDの重複を要素の重複とみなします。</p>
     * @param equipGokiList 収容装置・号器リスト情報のリスト
     * @return ソートされた収容装置・号器リスト情報のリスト
     */
    private List sortEquipGokiList(List equipGokiList) {

        // 重複を排除
        Set set = new HashSet(equipGokiList);

        List list = new ArrayList(set);
        Collections.sort(list);

        return list;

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
 * $Log: ReceptEquipInfoGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
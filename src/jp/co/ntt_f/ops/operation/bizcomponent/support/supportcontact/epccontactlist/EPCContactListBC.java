package jp.co.ntt_f.ops.operation.bizcomponent.support.supportcontact.epccontactlist;

import java.rmi.RemoteException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.db.OrderByClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.supportcontact.SComContactHeaderGet2DAO;
import jp.co.ntt_f.ops.common.bizcomponent.supportcontact.SComContactHeaderGetDAO;
import jp.co.ntt_f.ops.common.constants.KansiFlagConstants;
//CW22-0171SI 削除行
//import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.RenHaisnSbtConstants;
import jp.co.ntt_f.ops.common.constants.SupportRenrakuKbnCdConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.common.SComContactHeaderGetResBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.epccontactlist.EPCContactListReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.epccontactlist.EPCContactListResBO;
//SW22-0158SI 削除開始
//import jp.co.ntt_f.ops.operation.bizcomponent.support.supportcontact.common.SupportBasicExistCheckBC;
//import jp.co.ntt_f.ops.operation.bizcomponent.support.supportcontact.common.SupportBasicExistCheckBO;
//SW22-0158SI 削除終了
import jp.co.ntt_f.ops.operation.bizcomponent.support.supportcontact.common.itemname.ItemNameGetBO;
import jp.co.ntt_f.ops.operation.bizcomponent.support.supportcontact.common.itemname.ItemNameGetDAO;
import jp.co.ntt_f.ops.operation.bizcomponent.support.supportcontact.common.renhaisn.RenHaisnInfoGetBO;
import jp.co.ntt_f.ops.operation.bizcomponent.support.supportcontact.common.renhaisn.RenHaisnInfoGetDAO;
import jp.co.ntt_f.ops.sophia.operation.rmi.support.EPCContactListSophiaReqBO;
import jp.co.ntt_f.ops.sophia.operation.rmi.support.EPCContactListSophiaResBO;
import jp.co.ntt_f.ops.sophia.operation.rmi.support.IEPCContactListRMI;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 電力会社連絡先一覧のビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/03/31 CWK2-0343 PT  対応。
 *            2006/04/24 CWK2-0135 SI4 対応。
 *            2006/04/29 CWK2-0193 SI4 対応。
 *            2006/05/01 CWK2-0216 SI4 対応。
 *            2006/05/01 CWK2-0206 SI4 対応。
 *            2006/05/01 CWK2-0211 SI4 対応。
 *            2006/06/06 CWK2-0134 PT2 対応。
 *            2006/08/10 CWK2-0077 MA  対応。
 *            2007/02/05 v2_2-18,25 変更。
 *            2007/03/09 SW22-0158SI 修正。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 俊輝 初版
 * @author 2006/03/31 内海 淳 CWK2-0343PT 対応
 * @author 2006/04/24 辻本 雅章 CWK2-0135SI4 対応
 * @author 2006/04/29 辻本 雅章 CWK2-0193 SI4 バグ改修
 * @author 2006/05/01 辻本 雅章 CWK2-0216 SI4 対応
 * @author 2006/05/09 武正 貴嗣 CWK2-0206 SI4 対応
 * @author 2006/05/09 武正 貴嗣 CWK2-0211 SI4 対応
 * @author 2006/06/06 武正 貴嗣 CWK2-0134 PT2 対応
 * @author 2006/08/10 武正 貴嗣 CWK2-0077 MA  対応
 * @author 2007/02/05 田中 正晃 v2_2-18,25 変更
 * @author 2007/03/09 寺下 真理子 CW22-0158SI 修正
 * @author 2007/03/15 寺下 真理子 CW22-0171SI 修正
 */
public class EPCContactListBC extends AbstractBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EPCContactListBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名を格納し、返却します。
     */
    private static final String FUNCTION_NAME = "電力会社連絡先一覧BC";

    /**
     * 検索結果がゼロ件だった場合のメッセージIDです。
     */
    private static final String SEARCH_RESULT_ZERO = "CZ00013";

    /**
     * タイマー不正の場合、ダイアログのメッセージＩＤです。
     */
    private static final String TIMER_ERROR_DIALOG = "CZ00114";

    /**
     * 汎用コードマスタタイマ設定値のコード値です。
     */
    private static final String A_CODE_PROP_TIMER = "2";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(EPCContactListBC.class);

    /**
     * プログラム名です。
     */
    private static final String PGNAME = "EPCContactListBC";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment(PGNAME);
    /**
     * ヒント句です。
     */
    private static final String HINT_SEL2 = DBUtil.createSelHint("", PGNAME);

    /**
     * 対応情報一覧の機能 ID です。
     */
    private static final String SUPPORT_INFO_LIST_GAMEN_ID = "F010300";

    /**
     * 監視対象エリア外重要対応情報一覧の機能 ID です。
     */
    private static final String MONITOR_OUT_AREA_GAMEN_ID = "F010400";

    // CWK2-0206 SI4 CWK2-0211 SI4 修正開始
    /**
     * 対応情報が他端末に削除されたときのメッセージID です。
     */
    private static final String DEL_TAIOU = "CZ00121";
    // CWK2-0206 SI4 CWK2-0211 SI4 修正終了

    /**
     * Ｃ／Ｓ間リクエストメッセージです。
     */
    private EPCContactListReqBO csRequest = null;

    /**
     * Ｃ／Ｓ間レスポンスメッセージです。
     */
    private EPCContactListResBO csResponse = null;

    // CWK2-0134 PT2 追加開始
    /**
     * 対応情報詳細の機能 ID です。
     */
    private static final String SUPPORTINFO = "F010500";

    /**
     * 警報確認詳細画面の画面IDです。
     */
    private static final String CONFIRMALARMDETAIL = "A010200";

    /**
     * 故障発生状況一覧画面の画面IDです。
     */
    private static final String TRBLGENSTTNLIST = "A020100";

    /**
     * 故障発生状況一覧(フィルタリング)画面の画面IDです。
     */
    private static final String TRBLGENSTTNLISTFILTER = "A020200";

    // v2_2-18 追加開始
    /**
     * 停電監視画面の画面IDです。
     */
    private static final String POWERFAILMNG = "A280100";
    // v2_2-18 追加終了
    // v2_2-18 削除開始
    ///**
    // * 停電発生状況一覧画面の画面IDです。
    // */
    //private static final String POWERFAILGENSTTNLIST = "A020300";

    ///**
    // * 停電発生状況一覧(フィルタリング)画面の画面IDです。
    // */
    //private static final String POWERFAILGENSTTNLISTFILTER = "A020400";
    // v2_2-18 削除終了

    /**
     * 通信異常発生状況一覧画面の画面IDです。
     */
    private static final String COMMTRBLGENSTTNLIST = "A020500";

    /**
     * 通信異常発生状況一覧(フィルタリング)画面の画面IDです。
     */
    private static final String COMMTRBLGENSTTNLISTFILTER = "A020600";

    /**
     * B系警報状況一覧画面の画面IDです。
     */
    private static final String BKUPALARMGENSTTNLIST = "A020700";

    /**
     *  B系警報状況一覧(フィルタリング)画面の画面IDです。
     */
    private static final String BKUPALARMGENSTTNLISTFILTER = "A020800";

    /**
     * ビル状況詳細画面の画面IDです。
     */
    private static final String BILSTTNDETAIL = "A021200";
    // CWK2-0134 PT2 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext リクエストオブジェクト
     */
    public EPCContactListBC(BusinessComponentContext componentContext) {
        super(componentContext);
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
            // コネクションの取得をします。
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // 対応基本ＩＤを取得しＢＯに設定
            //v2_2-25 修正開始
            //csRequest.setTaiouId(getTaiouIdFromCsMessage());
            csRequest.setTaiouId(getTaiouIdFromCsMessage(conn));
            //v2_2-25 修正終了

            // ヘッダー情報取得処理しＢＯに設定
            csResponse.setHeader(setHeadInfo(conn));

            // パラメータ指定の警報情報を取得する
            Map paramAlarmInfo = getParamAlarmInfo(conn);

            // エリアに存在するビルから警報情報を取得する
            Map areaAlarmInfo = getAreaAlarmInfo(conn);

            //CW22-0158SI 修正開始
            //v2_2-25 削除開始
            // 警報と対応基本のひもづけ
            //setAlarmTaiouRelation(areaAlarmInfo);
            //v2_2-25 削除終了
            setAlarmTaiouRelation(areaAlarmInfo);
            //CW22-0158SI 修正終了

            // ビルIDのリストを作成
            List billIdList = getBillIdList(paramAlarmInfo, areaAlarmInfo);

            // SOPHIAから連絡先情報を取得
            List sophiaResultList = getSophiaInfo(billIdList);

            // 連絡配信情報を取得
            Map renHaisnInfo = getRenHaisnInfo(conn, sophiaResultList, paramAlarmInfo, areaAlarmInfo);

            // 画面表示用に情報を編集
            editResBO(csResponse, sophiaResultList, renHaisnInfo, paramAlarmInfo, areaAlarmInfo);

            // 正常完了
            csResponse.setProcessResult(ProcessResultConstants.NORMAL);

        } catch (EscapeBusinessComponentException e) {
            throw e;

        } catch (Exception e) {
            throw new BusinessComponentException(e.getMessage(), e);

        } finally {
            context.put(ICsMessage.REQUEST_MESSAGE_KEY, csRequest);
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, csResponse);
        }
    }

    /**
     * <p>[概 要] ヘッダー情報を返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @return 検索結果
     * @throws SQLException DB操作失敗時
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private Map setHeadInfo(DBConnection conn)
        throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        // ヘッダを取得しない場合は空のオブジェクトを返す。
//        if (!csRequest.getIsSelHeader()) {
        if ((csRequest.getTaiouId() != NullValueConstants.LONG_NULL
                || csRequest.getTaiouId() == NullValueConstants.LONG_NULL
                && csRequest.getKeihoId() == NullValueConstants.LONG_NULL)
            && !csRequest.getIsSelHeader()) {
            return new HashMap();
        }

        if (MHH.isDebug()) {
            MHH.debug("ヘッダ情報取得処理 start");
        }

        BusinessComponentContext context = getBusinessComponentContext();
        // エラーメッセージ格納領域
        String errCode = "";

        // 簡易SQL
        SelectClause selClause = new SelectClause();
        WhereClause where = new WhereClause();
        OrderByClause ordClause = new OrderByClause();
        HintClause hintClauseSel = new HintClause();

        // ヒント句です。
        hintClauseSel.setComment(HINT_SEL);

        // 対応基本ID、警報IDがそれぞれ無い場合のフラグ
        boolean isNoneAsTaiouAndKeihouID = false;

        /*
         * ヘッダ情報の取得
         */
        // ヘッダーデータを取得するためのBOです。
        SComContactHeaderGetResBO sreq = new SComContactHeaderGetResBO(csRequest);

        // ヘッダー情報検索結果
        Collection headResult = null;
        // ヘッダ情報格納マップ
        Map headMap = null;

        // 対応基本ＩＤの有無により、検索方法を切り替える
        if (csRequest.getTaiouId() != NullValueConstants.LONG_NULL) {
            // 対応IDがあれば、対応IDでヘッダー情報を取得します。

            // 検索条件をセットします。
            sreq = new SComContactHeaderGetResBO(csRequest);
            sreq.setTaiouId(Long.toString(csRequest.getTaiouId()));

            //DAOを生成します。
            ISelectDataAccessObject headDao = new SComContactHeaderGetDAO();

            //DAOを実行します。
            headResult = headDao.select(conn, sreq);

            if (MHH.isDebug()) {
                MHH.debug("ヘッダ情報をレスポンスに設定");
                MHH.debug("ヘッダ情報検索結果 = " + headResult.toString());
            }

            // CWK2-0206 SI4 CWK2-0211 SI4 修正開始
            // 対応基本IDで取得したデータが存在するかチェックをする。
            if (headResult.iterator().hasNext()) {
                Map wkHeadMap = (Map) headResult.iterator().next();
                // 対応基本Noが取得できていなければエラーとする。
                if (wkHeadMap.get(SComContactHeaderGetResBO.TAIOU_NO) == null) {
                    csResponse.setDialogMessageId(DEL_TAIOU);
                    csResponse.setDialogMessage(MessageHandlerUtil.getMessage(DEL_TAIOU));
                    csResponse.setProcessResult(ProcessResultConstants.ERROR);
                    // エラー電文セット(コンポーネントコンテキスト)
                    context.put(ICsMessage.RESPONSE_MESSAGE_KEY, csResponse);
                    throw new EscapeBusinessComponentException();
                }
            }
            // CWK2-0206 SI4 CWK2-0211 SI4 修正終了
        // 警報ＩＤの有無により、検索方法を切り替える
        } else if (csRequest.getKeihoId() != NullValueConstants.LONG_NULL) {
            // 対応IDがなければ、警報IDでヘッダー情報を取得します。

            // 検索条件をセットします。
            sreq = new SComContactHeaderGetResBO(csRequest);
            sreq.setKeihoId(csRequest.getKeihoId());

            // DAOを生成します。
            SComContactHeaderGet2DAO headDao2 = new SComContactHeaderGet2DAO();
            headResult = headDao2.select(conn, sreq);

            if (MHH.isDebug()) {
                MHH.debug("ヘッダ情報をレスポンスに設定");
                MHH.debug("ヘッダ情報検索結果 = " + headResult.toString());
            }

        } else {
            // 対応ID、警報IDがともに無い場合でヘッダー情報を取得します。
            isNoneAsTaiouAndKeihouID = true;
            ItemNameGetBO itemNameGetBo = new ItemNameGetBO();

            // 検索条件をセットします。
            itemNameGetBo.setBillId(csRequest.getBillId());             // ビルID
            itemNameGetBo.setSitenCd((short)csRequest.getSitenCd());    // エリア支店CD
            itemNameGetBo.setEigyoCd((short)csRequest.getEigyoCd());    // 県域支店CD
            itemNameGetBo.setSCCd((short)csRequest.getScCd());          // サービスセンターCD

            // DAOを生成します。
            ItemNameGetDAO dao = new ItemNameGetDAO(csRequest.getUserId());
            headResult = dao.select(conn, itemNameGetBo);

            if (MHH.isDebug()) {
                MHH.debug("ヘッダ情報をレスポンスに設定");
                MHH.debug("ヘッダ情報検索結果 = " + headResult.toString());
            }
        }

        if (headResult == null || headResult.isEmpty()) {
            // ヘッダ情報が取得できなかった場合は空のマップを設定します。
            headMap = new HashMap();

        } else {
            //取得したヘッダ情報を取得する。
            headMap = (Map) headResult.iterator().next();

            //取得したヘッダ情報から資産管理会社名称を取得する。
            if (!isNoneAsTaiouAndKeihouID) {
                // 資産管理会社（設備）履歴ＩＤ
                String sisanID = (String) headMap.get(SComContactHeaderGetResBO.SISNKAI_SO_RID);
                if (sisanID != null && sisanID.length() > 0) {
                    selClause.clear();
                    where.clear();
                    ordClause.clear();

                    //SELECT文の項目です。
                    selClause.setDistinct(true);
                    selClause.column("A_SISNKAI_NM");

                    //検索条件です。
                    where.longColumn("A_SISNKAI_RID").equal(Long.parseLong(sisanID));

                    //SQL文を発行します。
                    Collection sisanResult = SimpleSQLExecuter.select(conn,
                                                                      "E_SISNKAI",
                                                                      selClause,
                                                                      where,
                                                                      hintClauseSel);
                    if (sisanResult != null && !sisanResult.isEmpty()) {
                        Map sisanMap = (Map) sisanResult.iterator().next();
                        headMap.put(SComContactHeaderGetResBO.SISNKAI_SO_NM, sisanMap.get("A_SISNKAI_NM"));
                    }
                }
            }

        }
        // ヘッダ情報格納領域に対応基本ＩＤを設定
        if (csRequest.getTaiouId() != NullValueConstants.LONG_NULL) {
            headMap.put(SComContactHeaderGetResBO.TAIOU_ID, Long.toString(csRequest.getTaiouId()));
        }

        /*
         * リフレッシュタイマー値を取得します。
         */
        String strTimer = null;
        if (csRequest.getTimerFlg() == 0) {
            // 汎用コードマスタクラスを使用してタイマー値を取得します。
            strTimer = MultipurpCodeManager.getMultipurpCode(conn,
                                                             MultipurpCodeManager.SCR_REFLESH_VALUE,
                                                             A_CODE_PROP_TIMER,
                                                             MultipurpCodeManager.CODE_PROP1);

            // 取得したタイマー値の妥当性をチェック
            if (strTimer != null && strTimer.length() > 0) {
                try {
                    int intTimer = Integer.parseInt(strTimer);
                    // ヘッダ情報格納領域にリフレッシュタイマーを設定
                    if (intTimer > 0) {
                        if (MHH.isDebug()) {
                            MHH.debug("連絡系画面タイマ値:" + strTimer);
                        }
                        headMap.put(SComContactHeaderGetResBO.TIMER, Integer.toString(intTimer));
                    } else {
                        // エラーを設定
                        errCode = TIMER_ERROR_DIALOG;

                    }
                } catch (NumberFormatException e) {
                    // エラーを設定
                    errCode = TIMER_ERROR_DIALOG;

                }
            } else {
                // エラーを設定
                errCode = TIMER_ERROR_DIALOG;

            }
        }

        /*
         * エラーの判定
         */
        if (errCode != null && errCode.length() > 0) {
            csResponse.setDialogMessageId(errCode);
            csResponse.setDialogMessage(MessageHandlerUtil.getMessage(errCode));
            if (errCode.equals(SEARCH_RESULT_ZERO)) {
                csResponse.setProcessResult(EPCContactListResBO.RESULT_NO_HEADER_DATA);
            } else if (errCode.equals(TIMER_ERROR_DIALOG)) {
                csResponse.setProcessResult(EPCContactListResBO.RESULT_NO_TIMER_DATA);
            } else {
                csResponse.setProcessResult(ProcessResultConstants.ERROR);
            }

            // エラー電文セット(コンポーネントコンテキスト)
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, csResponse);
            throw new EscapeBusinessComponentException();
        }

        if (MHH.isDebug()) {
            MHH.debug("ヘッダ情報" + headMap);
        }

        if (MHH.isDebug()) {
            MHH.debug("ヘッダ情報取得処理 end");
        }
        return headMap;
    }

    /**
     * <p>[概 要] 監視対象ビルリストを取得します。</p>
     * <p>[詳 細] 指定された監視エリアのビルリストを取得します。
     * パラメータにより、基本監視エリアか個別監視エリアかを決定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param kansiFlg 個別監視フラグ
     * @return 検索結果
     * @throws SQLException DB操作失敗時
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private List getMonitorTargetBillId(int kansiFlg)
        throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug((kansiFlg == KansiFlagConstants.INDIVIDUAL ? "個別" : "基本")
                        + "監視エリア内ビルリスト取得処理 start");
        }

        BusinessComponentContext context = getBusinessComponentContext();
        List rtnList = new ArrayList();

        // 監視区域情報BOを生成します。
        EPCContactListAreaGetBO areaBO = new EPCContactListAreaGetBO(csRequest);

        if (MHH.isDebug()) {
            if (kansiFlg == KansiFlagConstants.INDIVIDUAL) {
                MHH.debug("個別監視取得 = " + kansiFlg);
            } else {
                MHH.debug("基本監視取得 = " + kansiFlg);
            }
        }

        // 個別監視フラグを設定します。
        areaBO.setKansiFlg(kansiFlg);
        // 激甚状態フラグ
        areaBO.setGekijinFlg(csRequest.getGekijinFlg());
        // ブロック支店存在フラグ
        areaBO.setSitenFlg(csRequest.getSitenFlg());
        // 業拡用監視フラグ
        areaBO.setGykknsFlg(csRequest.getGykknsFlg());

        // ビルリストを取ります。
        // CWK2-0077 MA 修正開始
//        context.put(ICsMessage.REQUEST_MESSAGE_KEY, areaBO);
        context.put(EPCContactListAreaGetBO.PARAM_REQUEST_KEY, areaBO);
        // CWK2-0077 MA 修正終了
        EPCContactListAreaGetBC co = new EPCContactListAreaGetBC(context);
        co.action();

        // 結果電文をコンポーネントコンテキストに格納
        // CWK2-0077 MA 修正開始
//        EPCContactListAreaGetBO areaResBO = (EPCContactListAreaGetBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
        EPCContactListAreaGetBO areaResBO =
            (EPCContactListAreaGetBO) context.get(EPCContactListAreaGetBO.PARAM_RESPONSE_KEY);
        // CWK2-0077 MA 修正終了
        if (areaResBO != null) {
            List billList = null;
            if (areaResBO.getKansiFlg() == KansiFlagConstants.INDIVIDUAL) {
                billList = areaResBO.getBillList();
            } else {
                // サービスセンタを取得します。
                billList = areaResBO.getScList();
            }
            // ビル情報リストを編集します。
            if (billList != null && billList.size() > 0) {
                for (int i = 0; i < billList.size(); i++) {
                    Map wkMap = (Map)billList.get(i);
                    Map newMap = new HashMap();
                    newMap.put(EPCContactListResBO.SITEN_CD, wkMap.get(EPCContactListAreaGetBO.SITEN_CD));
                    newMap.put(EPCContactListResBO.EIGYO_CD, wkMap.get(EPCContactListAreaGetBO.EIGYO_CD));
                    newMap.put(EPCContactListResBO.SC_CD, wkMap.get(EPCContactListAreaGetBO.SC_CD));
                    newMap.put(EPCContactListResBO.BILL_ID, wkMap.get(EPCContactListAreaGetBO.BILL_ID));
                    rtnList.add(newMap);
                }
            }
        }

        if (MHH.isDebug()) {
            MHH.debug((kansiFlg == KansiFlagConstants.INDIVIDUAL ? "個別" : "基本")
                        + "監視エリア内ビルリスト取得処理 end");
        }
        return rtnList;
    }

    /**
     * <p>[概 要] ビル詳細情報を取得します。</p>
     * <p>[詳 細] 基本監視エリアと個別監視エリアのビルリストから対象のビルリストを抽出し、ビルの詳細情報Mapを取得します。
     * ビル詳細情報MapにはビルIDをキーとした、ビルの詳細情報を表すMapが保持されています。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @return ビル情報詳細Map
     * @throws SQLException DB操作失敗時
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合* @throws SQLException DB操作失敗時
     */
    private Map getAreaAlarmInfo(DBConnection conn)
        throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        /*
         * 監視エリアに属する停電警報発生中のビルIDを取得
         */
        List billListBasic = getMonitorTargetBillId(KansiFlagConstants.BASIC);
        List billListIndiv = getMonitorTargetBillId(KansiFlagConstants.INDIVIDUAL);


        if (MHH.isDebug()) {
            MHH.debug("ビル詳細情報取得処理 start");
        }

        // 検索用のリストです。
        List targetBillList = null;
        // 除外ビルIDリストです。
        List exBillIdList = null;
        // 除外リスト存在フラグ
        boolean exBillExistFlg = false;
        // 呼び出し元画面ID
        String gamenId = csRequest.getGamenId();

        // DAOに渡すリクエストBOです。
        EPCContactListReqBO req = new EPCContactListReqBO(csRequest);

        /*
         * 呼び出し元画面に応じて、必要なビルリストを抽出
         */
        if (MHH.isDebug()) {
            MHH.debug("呼び出し元画面ID = " + gamenId);
        }
        // CWK2-0135 SI4 修正開始
        // 画面IDが null 値ということも考えられる。
//        if (gamenId.equals(SUPPORT_INFO_LIST_GAMEN_ID)) {
        // CWK2-0134 PT2 修正開始
//        if (SUPPORT_INFO_LIST_GAMEN_ID.equals(gamenId)) {
        if (SUPPORT_INFO_LIST_GAMEN_ID.equals(gamenId)  // 対応情報一覧
         || CONFIRMALARMDETAIL.equals(gamenId)          // 警報確認詳細
         || TRBLGENSTTNLIST.equals(gamenId)             // 故障発生状況一覧
         || TRBLGENSTTNLISTFILTER.equals(gamenId)       // 故障発生状況一覧（フィルタ）
         // v2_2-25 変更開始
         || POWERFAILMNG.equals(gamenId)                // 停電監視画面
         //|| POWERFAILGENSTTNLIST.equals(gamenId)        // 停電発生状況一覧
         //|| POWERFAILGENSTTNLISTFILTER.equals(gamenId)  // 停電発生状況一覧（フィルタ）
         // v2_2-25 変更終了
         || COMMTRBLGENSTTNLIST.equals(gamenId)         // 通信異常発生状況一覧
         || COMMTRBLGENSTTNLISTFILTER.equals(gamenId)   // 通信異常発生状況一覧（フィルタ）
         || BKUPALARMGENSTTNLIST.equals(gamenId)        // B系警報発生状況一覧
         || BKUPALARMGENSTTNLISTFILTER.equals(gamenId)  // B系警報発生状況一覧（フィルタ）
         || BILSTTNDETAIL.equals(gamenId)               // ビル状況詳細
         || SUPPORTINFO.equals(gamenId)) {              // 対応情報詳細
        // CWK2-0134 PT2 修正終了
        // CWK2-0135 SI4 修正終了
            // 対応情報一覧画面から呼ばれた場合
            if (billListIndiv != null && billListIndiv.size() > 0) {
                // 個別監視エリアにビルが存在する場合は、個別監視エリアのビルを対象とする
                targetBillList = billListIndiv;
            } else {
                // 個別監視エリアにビルが存在しない場合は、基本監視エリアのビルを対象とする
                targetBillList = billListBasic;
            }

        // CWK2-0135 SI4 修正開始
//        } else if (gamenId.equals(MONITOR_OUT_AREA_GAMEN_ID)) {
        } else if (MONITOR_OUT_AREA_GAMEN_ID.equals(gamenId)) {
        // CWK2-0135 SI4 修正終了
            // 監視対象エリア外重要対応情報一覧画面から呼ばれた場合です。
            targetBillList = billListBasic;
            // 除外用ビルリストを生成します。
            exBillIdList = new ArrayList();
            // 除外用ビルリストを作成します。
            Iterator itr = billListIndiv.iterator();

            while (itr.hasNext()) {
                HashMap wkmap = (HashMap)itr.next();
                String billId = (String) wkmap.get(EPCContactListResBO.BILL_ID);
                exBillIdList.add(billId.trim());
            }
        } else  {
            // その他の場合（対応情報検索一覧）から呼ばれた場合
            targetBillList = billListBasic;
        }

        // 除外ビルリスト存在フラグを更新
        exBillExistFlg = (exBillIdList != null && exBillIdList.size() > 0);
        if (MHH.isDebug()) {
            MHH.debug("除外ビルリスト = " + exBillIdList);
        }

        // リクエストにビル情報を設定します。
        req.setSrchInfo(targetBillList);

        /*
         * 警報詳細情報を取得
         */
        // 返却用ビル情報詳細
        Map billInfoMap = new HashMap();
        if (targetBillList != null && targetBillList.size() > 0) {
            //DAOを生成します。
            ISelectDataAccessObject dao = new EPCContactListGetBillInfoDAO();

            // DAOを実行してビル情報詳細を取得
            Collection result = dao.select(conn, req);

            // ビル情報が取得できる場合、設定します。
            if (result != null && !result.isEmpty()) {
                // 画面表示用ビル情報MAPです。
                Iterator itara = result.iterator();
                for (int i = 0; i < result.size(); i++) {
                    Map resultRecord = (Map) itara.next();
                    String resultBillId = (String) resultRecord.get(EPCContactListResBO.BILL_ID);

                    // 除外ビルリストがある場合は、そのビルを除外します。
                    if (exBillExistFlg) {
                        // ビルが除外リストにあるかどうか。
                        boolean exFlg = false;
                        // 除外用ビルリストを作成します。
                        Iterator itr = exBillIdList.iterator();
                        while (itr.hasNext()) {
                            String exBillId = (String)itr.next();
                            // 検索結果のビルIDと除外ビルIDを比較
                            if (resultBillId.trim().equals(exBillId)) {
                                exFlg = true;
                                break;
                            }
                        }

                        // 除外ビルリストに存在する場合、追加処理を行わない
                        if (exFlg) {
                            continue;
                        }
                    }
                    // ビル情報MAPに追加します。
                    billInfoMap.put(resultBillId.trim(), resultRecord);
                }
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("ビル詳細情報取得処理 end");
        }
        return billInfoMap;
    }

    /**
     * <p>[概 要] 警報情報と対応基本情報のひもづけを行います。</p>
     * <p>[詳 細] ・対応基本の存在チェックは以下のように行われます。
     * １、リクエスト情報に対応基本IDが存在しているか。
     * ２、警報履歴にひもづく対応基本が存在するか。
     * 上記のチェックの結果対応基本が存在していない場合NullValueConstants.LONG_NULLを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarmInfo 警報情報
     * @throws SQLException DB操作失敗時
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void setAlarmTaiouRelation(Map alarmInfo)
        throws SQLException, BusinessComponentException, EscapeBusinessComponentException {
        /*
         * 取得した警報情報に対応基本をひも付ける
         */
        Iterator ite = alarmInfo.keySet().iterator();
        while (ite.hasNext()) {
            // ビルIDを取得
            String billId = (String)ite.next();

            // 取得した警報情報からレコードを取得
            Map record = (Map)alarmInfo.get(billId);
            //CW22-0158SI 修正開始
            //警報情報及び対応基本IDの取得条件修正により
            //対応基本IDを取り直す必要がなくなったため、キャストだけ行う。
            //long keihoId = new Long((String)record.get(EPCContactListResBO.KEIHO_ID)).longValue();
            //Long taiouId = new Long(getTaiouId(billId, keihoId, null, csRequest.getUserId()));

            Long taiouId = null;
            if (record.get(EPCContactListResBO.TAIOU_ID) == null) {
                taiouId = new Long(NullValueConstants.LONG_NULL);
            } else {
                taiouId = new Long((String)record.get(EPCContactListResBO.TAIOU_ID));
            }

            //CW22-0158SI 修正終了
            record.put(EPCContactListResBO.TAIOU_ID, taiouId);
        }
    }

    /**
     * <p>[概 要] 対応基本の存在チェックを行い。存在した場合対応基本IDを返します。</p>
     * <p>[詳 細] ・対応基本の存在チェックは以下のように行われます。
     * １、リクエスト情報に対応基本IDが存在しているか。
     * ２、警報履歴にひもづく対応基本が存在するか。
     * 上記のチェックの結果対応基本が存在していない場合NullValueConstants.LONG_NULLを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn 共有オブジェクト格納オブジェクト
     * @return 対応基本ＩＤ
     * @throws SQLException DB操作失敗時
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    //v2_2-25 修正開始
    //private long getTaiouIdFromCsMessage()
    private long getTaiouIdFromCsMessage(DBConnection conn)
    //v2_2-25 修正終了
        throws SQLException, BusinessComponentException, EscapeBusinessComponentException {
        if (MHH.isDebug()) {
            MHH.debug("対応基本存在チェック start");
        }

        // 返却用対応基本ID
        long taiouId = NullValueConstants.LONG_NULL;

        if (csRequest.getTaiouId() != NullValueConstants.LONG_NULL) {
            // リクエストBOに対応基本IDが設定されている場合
            if (MHH.isDebug()) {
                MHH.debug("リクエスト内で既に対応基本ＩＤが指定されています。");
            }
            taiouId = csRequest.getTaiouId();

        } else {
            // 対応基本IDが存在しない場合
            if (MHH.isDebug()) {
                MHH.debug("リクエストに対応基本ＩＤが存在しません、警報ＩＤから対応基本ＩＤを求めます。");
            }

            // v2_2-25 追加開始
            //taiouId = getTaiouId(csRequest.getBillId(),
            //                     csRequest.getKeihoId(),
            //                     csRequest.getSotiId(),
            //                     csRequest.getUserId());

            //CW22-0158SI 修正開始
            // 警報ＩＤが存在する場合は警報ＩＤで対応ＩＤを取得する
            //if (csRequest.getKeihoId() != NullValueConstants.LONG_NULL) {
            //    SComContactHeaderGet2DAO selDao = new SComContactHeaderGet2DAO();
            //    SComContactHeaderGetResBO req = new SComContactHeaderGetResBO();
            //    req.setKeihoId(csRequest.getKeihoId());
            //    req.setUserId(csRequest.getUserId());
            //    Long tempTaiouId = selDao.selectTaiou(conn, req);
            //    if (tempTaiouId != null) {
            //        taiouId = tempTaiouId.longValue();
            //    }
            //}
            taiouId = getTaiouId(conn,
                                 csRequest.getKeihoId(),
                                 csRequest.getUserId());
            //CW22-0158SI 修正終了
            // v2_2-25 追加終了
        }

        if (MHH.isDebug()) {
            MHH.debug("対応基本ID = " + taiouId);
            MHH.debug("対応基本存在チェック end");
        }
        return taiouId;
    }

    /**
     * <p>[概 要] 警報ＩＤから対応基本ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param keihoId 警報ID
     * @param userId ユーザID
     * @return 対応基本ＩＤ
     * @throws SQLException DB操作失敗時
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    //CW22-0158SI 修正開始
    //private long getTaiouId(String billId, long keihoId, String sotiId, String userId)
    //CW22-0158SI 修正終了
    private long getTaiouId(DBConnection conn, long keihoId, String userId)
        throws SQLException, BusinessComponentException, EscapeBusinessComponentException {
        //CW22-0158SI 修正開始
        // 返却用対応基本ID
        //long taiouId = NullValueConstants.LONG_NULL;
        //BusinessComponentContext context = getBusinessComponentContext();
        //SupportBasicExistCheckBC bc = new SupportBasicExistCheckBC(context);
        //SupportBasicExistCheckBO bo = new SupportBasicExistCheckBO();

        // 対応基本存在チェック用ＢＯの作成
        //bo.setBillId(billId);
        //bo.setKeihoId(keihoId);
        //bo.setSotiId(sotiId);
        //bo.setUserId(userId);

        // 存在チェックＢＣを実行し対応基本ＩＤを取得する
        //context.put(SupportBasicExistCheckBO.PARAM_KEY, bo);
        //bc.action();
        //taiouId = ((SupportBasicExistCheckBO)context.get(SupportBasicExistCheckBO.PARAM_KEY)).getTaiouId();

        long taiouId = NullValueConstants.LONG_NULL;

        // 警報ＩＤが存在する場合は警報ＩＤで対応ＩＤを取得する
        if (keihoId != NullValueConstants.LONG_NULL) {
            SComContactHeaderGet2DAO selDao = new SComContactHeaderGet2DAO();
            SComContactHeaderGetResBO req = new SComContactHeaderGetResBO();
            req.setKeihoId(keihoId);
            req.setUserId(userId);
            Long tempTaiouId = selDao.selectTaiou(conn, req);
            if (tempTaiouId != null) {
                taiouId = tempTaiouId.longValue();
            }
        }
        //CW22-0158SI 修正終了

        return taiouId;
    }

    /**
     * <p>[概 要] 警報情報を取得します。</p>
     * <p>[詳 細] 対応基本IDにひもづく対応基本から、ビル情報を取得します。
     * 対応基本が存在しない場合は警報履歴からビル情報を取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @return 対応基本IDが存在する場合は関連するビル情報　対応基本IDが存在しない場合はnull
     * @throws SQLException DB操作失敗時
     */
    private Map getParamAlarmInfo(DBConnection conn) throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("指定警報情報取得処理 start");
            MHH.debug("ビルID = " + csRequest.getBillId());
            MHH.debug("警報ID = " + csRequest.getKeihoId());
            MHH.debug("対応基本ID = " + csRequest.getTaiouId());
        }

        // 画面表示用警報情報MAPです。
        Map alarmMap = null;
        // 検索結果格納領域
        Collection result = null;

        /*
         * 対応基本ＩＤの有無によって検索方法を切替る
         */
        if (csRequest.getTaiouId() != NullValueConstants.LONG_NULL) {
            if (MHH.isDebug()) {
                MHH.debug("対応基本からビル情報を取得します。");
            }
            // 対応基本IDが存在している場合、対応基本からビル情報を取得
            ISelectDataAccessObject dao = new EPCContactListGetDetailInfoDAO();
            // 検索実行
            result = dao.select(conn, csRequest);
            // ビル情報が取得できる場合、設定します。
            if (result != null && !result.isEmpty()) {
                Iterator itara = result.iterator();
                alarmMap = (Map)itara.next();
            }

        } else if (csRequest.getKeihoId() != NullValueConstants.LONG_NULL) {
            if (MHH.isDebug()) {
                MHH.debug("警報履歴からビル情報を取得します。");
            }
            // 対応基本IDが存在していない場合、警報履歴からビル情報を取得
            EPCContactListGetAlarmInfoDAO dao = new EPCContactListGetAlarmInfoDAO();
            // 検索実行
            result = dao.select(conn, csRequest);
            // ビル情報が取得できる場合、設定します。
            if (result != null && !result.isEmpty()) {
                Iterator itara = result.iterator();
                alarmMap = (Map)itara.next();
            }
        } else if (csRequest.getBillId() != null) {
            // ビルＩＤのみが存在する場合
            if (MHH.isDebug()) {
                MHH.debug("ビル情報のみを検索します。");
            }
        }

        //CW22-0171SI 削除開始
        ///*
        // * 警報種別CDが停電以外の場合
        // */
        //if (alarmMap != null) {
        //    // 検索結果が存在する場合
        //    Integer keihouSbtCd = (Integer)alarmMap.get(EPCContactListResBO.KEIHOUSBT_CD);
        //    if (keihouSbtCd != null  && keihouSbtCd.intValue() != KeihouSbtCdConstants.POWER_FAILURE) {
        //        // 停電警報以外は発生日時と復旧日時は表示しない
        //        alarmMap.remove(EPCContactListResBO.HATU_DT);
        //        alarmMap.remove(EPCContactListResBO.HUKU_DT);
        //        //CWK2-0343PT 追加開始
        //        alarmMap.remove(EPCContactListResBO.KEIHODT_HA_SBT);
        //        alarmMap.remove(EPCContactListResBO.KEIHODT_FU_SBT);
        //        //CWK2-0343PT 追加終了
        //    }
        //}
        //CW22-0171SI 削除終了

        if (MHH.isDebug()) {
            MHH.debug("指定警報情報取得処理 end");
        }
        return alarmMap;
    }

    /**
     * <p>[概 要] sophia側の情報を返却用メッセージにセットします。</p>
     * <p>[詳 細] 渡されたビルIDより要求メッセージを作成し、sophiaから連絡先情報を取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billIdList Sophia側の情報取得のリクエストBO作成のためのビルIDリスト
     * @return SOPHIAのDB検索結果
     * @throws SQLException DB操作失敗時
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException
     */
    private List getSophiaInfo(List billIdList)
        throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        // ビルIDが空なら処理を行わない
        if (billIdList.isEmpty()) {
            return new ArrayList();
        }

        BusinessComponentContext context = getBusinessComponentContext();

        // リモートオブジェクト
        IEPCContactListRMI obj = null;

        // SOPHIAからのレスポンス
        EPCContactListSophiaResBO sophiaRes = new EPCContactListSophiaResBO();
        // SOPHIAへリクエスト
        EPCContactListSophiaReqBO sophiaReq = new EPCContactListSophiaReqBO();

        // 返却用リスト
        List returnList = null;

        // SOPHIAへのリクエストBOを作成します。
        sophiaReq.setOpcSbtCd(csRequest.getOpcSbtCd());
        sophiaReq.setUserId(csRequest.getUserId());
        sophiaReq.setBillList(billIdList);
        sophiaReq.setBillID(csRequest.getBillId());

        try {
            obj = (IEPCContactListRMI) getRemoteObject(IEPCContactListRMI.BIND_NAME);
            sophiaRes = (EPCContactListSophiaResBO) obj.getData(sophiaReq, sophiaRes);

        } catch (RemoteException e2) {
            throw new BusinessComponentException(e2.getMessage(), e2);
        }

        if (sophiaRes.getDialogMessageId() == null
                && sophiaRes.getDialogMessage() == null) {
            // エラーメッセージが設定されていなければ、リモート側は正常終了
            if (sophiaRes.getResultCount() > 0) {
                // 検索結果が存在すれば、正常
                returnList = sophiaRes.getResult();

            } else {
                // 連絡先情報が０件の場合です。
                returnList = new ArrayList();
            }
        } else {
            // リモート側でエラーが発生
            csResponse.setDialogMessageId(sophiaRes.getDialogMessageId());
            csResponse.setDialogMessage(sophiaRes.getDialogMessage());
            csResponse.setProcessResult(ProcessResultConstants.ERROR);

            // エラー電文セット(コンポーネントコンテキスト)
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, csResponse);
            throw new EscapeBusinessComponentException();
        }

        // リモートオブジェクトの結果を取得
        return returnList;
    }


    /**
     * <p>[概 要] 対象となる全てのビルIDを格納したリストを返します。</p>
     * <p>[詳 細] エリアから取得したビルＩＤとパラメータ指定のビルＩＤが含まれるビルIDリストを作成し返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param paramInfo パラメータから取得した警報情報
     * @param areaInfo エリアから取得した警報情報
     * @return ビルIDのリスト
     */
    private List getBillIdList(Map paramInfo, Map areaInfo) {
        List billIdList = new ArrayList();
        // マップからすべてのキー（ビルID）を取得しリストに追加
        Iterator ite = areaInfo.keySet().iterator();
        while (ite.hasNext()) {
            // リストにビルIDを追加
            billIdList.add(ite.next());
        }
        // 選択したビルの警報情報が存在する場合は、ビルIDのリストに追加する。
        if (paramInfo != null && paramInfo.get(EPCContactListResBO.BILL_ID) != null) {
            String pBillId = ((String)paramInfo.get(EPCContactListResBO.BILL_ID)).trim();
            billIdList.add(pBillId);
            if (MHH.isDebug()) {
                MHH.debug("パラメータ指定の警報情報から取得したビルID[" + pBillId + "]を連絡先情報取得のキーとして追加します。");
                StringBuffer sb = new StringBuffer();
                for (int i = 0; i < billIdList.size(); i++) {
                    sb.append(billIdList.get(i)).append(" ");
                }
                MHH.debug("連絡先取得のためのビルID = [" + sb.toString() + "]");
            }
        }
        return billIdList;
    }

    /**
     * <p>[概 要] 連絡情報配信情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param sophiaResultList SOPHIA連絡先情報
     * @param paramAlarmInfo パラメータ指定による警報情報
     * @param areaAlarmInfo エリア取得警報情報
     * @return 連絡配信情報
     * @throws SQLException DB操作失敗時
     */
    private Map getRenHaisnInfo(DBConnection conn, List sophiaResultList, Map paramAlarmInfo, Map areaAlarmInfo)
        throws SQLException {

        // 返却用連絡情報配信マップ
        Map renHaisnInfo = new HashMap();
        if (!sophiaResultList.isEmpty()) {
            // CWK2-0193 SI4 修正開始
            // パラメータ指定情報による検索条件の設定
            String paramBillId = null;
            if (paramAlarmInfo != null) {
                paramBillId = ((String) paramAlarmInfo.get(EPCContactListResBO.BILL_ID));

            }
            // CWK2-0193 SI4 修正終了

            // 連絡・配信情報を取得します。
            RenHaisnInfoGetBO contactInfoGetReq = new RenHaisnInfoGetBO();

            // ユーザID
            contactInfoGetReq.setUserId(csRequest.getUserId());
            // 連絡区分
            contactInfoGetReq.setRenrakuKbn(SupportRenrakuKbnCdConstants.EPC);
            // 対応基本IDと連絡先IDをセットで検索条件として設定
            for (int i = 0; i < sophiaResultList.size(); i++) {
                Map sophiaResultRecord = (Map) sophiaResultList.get(i);

                /*
                 * SOPHIAからの検索結果から情報取得
                 */
                // SOPHIA検索結果から連絡先に対応するビルIDを取得
                String keyBillId = sophiaResultRecord.get(EPCContactListResBO.BILL_ID).toString().trim();
                // SOPHIA検索結果から連絡先IDを取得
                String conditionRenrakuId = sophiaResultRecord.get(EPCContactListResBO.RENRAKU_KEY).toString();

                // CWK20193 SI4 修正開始
                // パラメータ指定ビルの連絡先情報検索条件を設定する。
                if (paramBillId != null && keyBillId.equals(paramBillId.trim())) {
                    // 検索条件を追加
                    contactInfoGetReq.addConditions(new Long(csRequest.getTaiouId()), conditionRenrakuId);
                }
                // CWK20193 SI4 修正終了

                /*
                 * エリア取得情報による検索条件を設定
                 */
                // 連絡先にひもづくビルIDで、警報情報検索結果からレコード取得
                Map record = (Map)areaAlarmInfo.get(keyBillId);
                if (record == null) {
                    continue;
                }
                // 取得したレコードから対応基本IDを取得
                Long contidionTaiouId = (Long)record.get(EPCContactListResBO.TAIOU_ID);
                // 検索条件を追加
                contactInfoGetReq.addConditions(contidionTaiouId, conditionRenrakuId);

                // CWK2-0193 SI4 修正開始
//                /*
//                 * パラメータ指定情報による検索条件の設定
//                 */
//                String billId = null;
//                if (paramAlarmInfo != null) {
//                    billId = ((String)paramAlarmInfo.get(EPCContactListResBO.BILL_ID));
//
//                }
//                if (paramBillId != null && keyBillId.equals(paramBillId.trim())) {
//                    // 検索条件を追加
//                    contactInfoGetReq.addConditions(new Long(csRequest.getTaiouId()), conditionRenrakuId);
//                }
                // CWK2-0193 SI4 修正終了

            }

            // 連絡情報を取得
            contactInfoGetReq.setRenHaisnSbtCd(RenHaisnSbtConstants.REN_DEN);
            renHaisnInfo.putAll(getContactInfo(conn, contactInfoGetReq));
            // 配信情報を取得
            contactInfoGetReq.setRenHaisnSbtCd(RenHaisnSbtConstants.INFO_PUBLISH);
            renHaisnInfo.putAll(getContactInfo(conn, contactInfoGetReq));
        }
        return renHaisnInfo;
    }

    /**
     * <p>[概 要] 連絡情報配信情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param req リクエストメッセージオブジェクト
     * @return 連絡配信情報
     * @throws SQLException DB操作失敗時
     */
    private Map getContactInfo(DBConnection conn, RenHaisnInfoGetBO req)
        throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("停電情報取得処理 start");
            MHH.debug("連絡情報配信種別CD " + req.getRenHaisnSbtCd());
        }

        Map contactMap = new HashMap();
        // ビルIDと連絡先KEYを保持したリストを取得
        List contactList = req.getConditions();

        if (contactList != null && contactList.size() > 0) {
            // CWK2-0216 SI4 修正開始
//            //DAOを生成します。
//            ISelectDataAccessObject dao = new RenHaisnInfoGetDAO(req.getUserId());
//
//            // DAOを実行します。
//            Collection result = dao.select(conn, req);
//            Iterator itara = result.iterator();
//
//            // 情報が取得できなかったら、エラーにする。
//            String taiouId = null;
//            String renrakuKey = null;
//            if (result != null && !result.isEmpty()) {
//                for (int i = 0; i < result.size(); i++) {
//                    Map wkmap = (Map) itara.next();
//
//                    if (wkmap.containsKey(EPCContactListResBO.TAIOU_ID)
//                            && wkmap.containsKey(EPCContactListResBO.RENRAKU_KEY)) {
//                        renrakuKey = wkmap.get(EPCContactListResBO.RENRAKU_KEY).toString().trim();
//                        if (wkmap.get(EPCContactListResBO.TAIOU_ID) != null) {
//                            taiouId = wkmap.get(EPCContactListResBO.TAIOU_ID).toString().trim();
//                        } else {
//                            taiouId = "";
//                        }
//                        // 連絡・配信情報MAPに追加します。
//                        contactMap.put(renrakuKey + "&" + taiouId + "&" + req.getRenHaisnSbtCd(), wkmap);
//                    }
//                }
//            }

            // 対応基本ＩＤ、連絡ＩＤ（両方ともＮＵＬＬでない）が存在する場合、
            // 情報配信情報を取得する。
            if (checkConditions(req)) {
                //DAOを生成します。
                ISelectDataAccessObject dao = new RenHaisnInfoGetDAO(req.getUserId());

                // DAOを実行します。
                Collection result = dao.select(conn, req);
                Iterator itara = result.iterator();

                // 情報が取得できなかったら、エラーにする。
                String taiouId = null;
                String renrakuKey = null;
                if (result != null && !result.isEmpty()) {
                    for (int i = 0; i < result.size(); i++) {
                        Map wkmap = (Map) itara.next();

                        if (wkmap.containsKey(EPCContactListResBO.TAIOU_ID)
                                && wkmap.containsKey(EPCContactListResBO.RENRAKU_KEY)) {
                            renrakuKey = wkmap.get(EPCContactListResBO.RENRAKU_KEY).toString().trim();
                            if (wkmap.get(EPCContactListResBO.TAIOU_ID) != null) {
                                taiouId = wkmap.get(EPCContactListResBO.TAIOU_ID).toString().trim();
                            } else {
                                taiouId = "";
                            }
                            // 連絡・配信情報MAPに追加します。
                            contactMap.put(renrakuKey + "&" + taiouId + "&" + req.getRenHaisnSbtCd(), wkmap);
                        }
                    }
                }

            }
            // CWK2-0216 SI4 修正終了
        }
        if (MHH.isDebug()) {
            MHH.debug("停電情報取得処理 end");
        }

        return contactMap;
    }

//    /**
//     * <p>[概 要] 連絡情報配信情報を取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param conn コネクションオブジェクト
//     * @param req リクエストメッセージオブジェクト
//     * @param contactMap マップ
//     * @param keihoKbn  連絡情報配信種別
//     * @throws SQLException DB操作失敗時
//     */
//    private void getContactInfo(DBConnection conn, RenHaisnInfoGetBO req, Map contactMap, int keihoKbn)
//        throws SQLException {
//
//        if (MHH.isDebug()) {
//            MHH.debug("停電情報取得処理 start");
//            MHH.debug("連絡情報配信種別CD " + keihoKbn);
//        }
//        // ビルIDと連絡先KEYを保持したリストを取得
//        List contactList = req.getConditions();
//
//        if (contactList != null && contactList.size() > 0) {
//            //DAOを生成します。
//            ISelectDataAccessObject dao = new RenHaisnInfoGetDAO(req.getUserId());
//
//            // DAOを実行します。
//            // 連絡配信識別CDをセットします。
//            req.setRenHaisnSbtCd(keihoKbn);
//            Collection result = dao.select(conn, req);
//            Iterator itara = result.iterator();
//
//            // 情報が取得できなかったら、エラーにする。
//            if (result != null && !result.isEmpty()) {
//                for (int i = 0; i < result.size(); i++) {
//                    Map wkmap = (Map) itara.next();
//
//                    if (wkmap.containsKey(EPCContactListResBO.TAIOU_ID)) {
//                        String taiouId = wkmap.get(EPCContactListResBO.TAIOU_ID).toString().trim();
//                        // 連絡・配信情報MAPに追加します。
//                        contactMap.put(taiouId + "&" + keihoKbn, wkmap);
//                    }
//                }
//            }
//        }
//        if (MHH.isDebug()) {
//            MHH.debug("停電情報取得処理 end");
//        }
//    }

//
//    /**
//     * <p>[概 要] 停電情報を取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param conn コネクションオブジェクト
//     * @param req リクエストメッセージオブジェクト
//     * @param contactMap マップ
//     * @param keihoKbn  警報
//     * @throws SQLException DB操作失敗時
//     */
//    private void getContactInfo(DBConnection conn, EPCContactListReqBO req, Map contactMap, int keihoKbn)
//        throws SQLException {
//
//        if (MHH.isDebug()) {
//            MHH.debug("停電情報取得処理 start");
//            MHH.debug("連絡情報配信種別CD " + keihoKbn);
//        }
//        // ビルIDと連絡先KEYを保持したリストを取得
//        List contactList = req.getContactList();
//
//        if (contactList != null && contactList.size() > 0) {
//            //DAOを生成します。
//            ISelectDataAccessObject dao = new EPCContactListGetContactInfoDAO();
//
//            // DAOを実行します。
//            // 連絡配信識別CDをセットします。
//            req.setKeihoSibtCd(keihoKbn);
//            Collection result = dao.select(conn, req);
//            Iterator itara = result.iterator();
//
//            // 情報が取得できなかったら、エラーにする。
//            if (result != null && !result.isEmpty()) {
//                for (int i = 0; i < result.size(); i++) {
//                    Map wkmap = (Map) itara.next();
//
//                    if (wkmap.containsKey(EPCContactListResBO.TAIOU_ID)) {
//                        String taiouId = wkmap.get(EPCContactListResBO.TAIOU_ID).toString().trim();
//                        // 連絡・配信情報MAPに追加します。
//                        contactMap.put(taiouId + "&" + keihoKbn, wkmap);
//                    }
//                }
//            }
//        }
//        if (MHH.isDebug()) {
//            MHH.debug("停電情報取得処理 end");
//        }
//    }

    /**
     * <p>[概 要] 各処理で取得した処理結果を統合し、レスポンスメッセージにセットします。</p>
     * <p>[詳 細] パラメータ指定のビルID、SOPHIAの検索結果、連絡・配信情報検索結果、警報情報をもとに
     * 処理結果をレスポンスBOに設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param res 返却用メッセージオブジェクト
     * @param sophiaContactResult SOPHIAから検索した連絡先情報
     * @param contactInfo 連絡配信情報
     * @param paramBillRecord パラメータ指定によって得られたビル詳細情報
     * @param areaBillRecord 監視対象エリア内に属するビル詳細情報
     * @throws SQLException DB操作失敗時
     */
    private void editResBO(EPCContactListResBO res, List sophiaContactResult,
                             Map contactInfo, Map paramBillRecord, Map areaBillRecord)
        throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("レスポンス情報編集処理 start");
//            MHH.debug("■contactInfo■" + contactInfo.toString());
//            MHH.debug("■paramBillRecord■" + paramBillRecord.toString());
//            MHH.debug("■areaBillRecord■" + areaBillRecord.toString());
        }

        // 編集後の連絡先情報
        List areaBillEditRecordList = new ArrayList();
        // 編集後の指定ビルの情報
        Map paramBillEditRecord = null;
        //CW22-0171SI 修正開始
        // パラメータビルの警報種別ＣＤを取得
        //int paramKeihouSbtCd = NullValueConstants.INT_NULL;
        String paramKeihouID = null;

        int count = 0;
        //CW22-0171SI　修正終了

        String paramBillId = null;

        /*
         * パラメータ指定ビル情報を取得
         */
        //CW22-0171SI 修正開始
        //if (paramBillRecord != null && paramBillRecord.get(EPCContactListResBO.KEIHOUSBT_CD) != null) {
        if (paramBillRecord != null) {
        //CW22-0171SI 修正終了
            // ビルID
            paramBillId = (String)paramBillRecord.get(EPCContactListResBO.BILL_ID);
            // 警報種別
            //CW22-0171SI 修正開始
            //paramKeihouSbtCd = ((Integer)paramBillRecord.get(EPCContactListResBO.KEIHOUSBT_CD)).intValue();
            paramKeihouID = (String)paramBillRecord.get(EPCContactListResBO.KEIHO_ID);
            //CW22-0171SI 修正終了
        }

        if (!sophiaContactResult.isEmpty()) {

            for (int i = 0; i < sophiaContactResult.size(); i++) {
                // 連絡情報マップ
                Map renrakuMap = null;
                // 配信情報マップ
                Map haishinMap = null;
                // SOPHIAの連絡先検索結果から、連絡先レコードを返却用編集レコードとして一件取り出す
                Map retEditRecord = (Map) sophiaContactResult.get(i);
                // SOPHIAのレコードからビルIDを取得
                String billId = retEditRecord.get(EPCContactListResBO.BILL_ID).toString().trim();

                /*
                 * パラメータから取得したビル情報と連絡先情報、連絡・配信情報履歴を結びつける
                 */
                if (paramBillId != null && paramBillId.length() > 0
                        && paramBillId.trim().equals(billId)) {
                    // パラメータで受け取ったビルIDと連絡先情報内のビルIDが一致した場合
                    if (paramBillRecord != null && paramBillEditRecord == null) {
                        // パラメータ指定されたビルIDに関連する詳細情報を格納

                        Map retEditRecordCopy = new HashMap(retEditRecord);
                        // 編集レコードに連絡・情報配信を追加
                        if (paramBillRecord.get(EPCContactListResBO.TAIOU_ID) != null) {
                            // パラメータ指定のビルにひもづく対応基本IDが取得できた場合
                            String paramBillTaiouId = null;
                            if (paramBillRecord.get(EPCContactListResBO.TAIOU_ID) != null
                                    && Long.parseLong(paramBillRecord.get(EPCContactListResBO.TAIOU_ID).toString())
                                        != NullValueConstants.LONG_NULL) {
                                paramBillTaiouId = paramBillRecord.get(EPCContactListResBO.TAIOU_ID).toString().trim();
                            } else {
                                paramBillTaiouId = "";
                            }
                            String paramRenrakuKey = null;
                            if (paramBillRecord.get(EPCContactListResBO.BILL_ID) != null) {
                                paramRenrakuKey = getRenrakuKey(
                                        paramBillRecord.get(EPCContactListResBO.BILL_ID).toString().trim(),
                                        sophiaContactResult);
                            } else {
                                paramRenrakuKey = "";
                            }
                            renrakuMap = (Map)contactInfo.get(paramRenrakuKey
                                    + "&" + paramBillTaiouId
                                    + "&" + RenHaisnSbtConstants.REN_DEN);
                            haishinMap = (Map)contactInfo.get(paramRenrakuKey
                                    + "&" + paramBillTaiouId
                                    + "&" + RenHaisnSbtConstants.INFO_PUBLISH);
                            if (MHH.isDebug()) {
                                MHH.debug("■renrakuMap■【" + paramRenrakuKey
                                        + "&" + paramBillTaiouId
                                        + "&" + RenHaisnSbtConstants.REN_DEN + "】");
                                if (renrakuMap != null) {
                                    MHH.debug("■renrakuMap■" + renrakuMap.toString());
                                }
                                MHH.debug("■haishinMap■【" + paramRenrakuKey
                                        + "&" + paramBillTaiouId
                                        + "&" + RenHaisnSbtConstants.INFO_PUBLISH + "】");
                                if (haishinMap != null) {
                                    MHH.debug("■haishinMap■" + haishinMap.toString());
                                }
                            }
                            // 連絡・配信情報をレコードにセット
                            retEditRecordCopy.put(EPCContactListResBO.RENRAKU, renrakuMap);
                            retEditRecordCopy.put(EPCContactListResBO.HAISHIN, haishinMap);
                        }

                        retEditRecordCopy.put(billId, paramBillRecord);
                        paramBillEditRecord = retEditRecordCopy;
                    }
                    //CW22-0171SI 削除開始
                    //if (paramKeihouSbtCd == KeihouSbtCdConstants.POWER_FAILURE) {
                    //    continue;
                    //}
                    //CW22-0171SI 削除終了
                }

                /*
                 * エリアから取得したビル情報と連絡先情報、連絡・配信情報履歴を結びつける
                 */
                if (areaBillRecord != null && areaBillRecord.get(billId) != null) {
                    // 連絡先情報の中のビルIDでビル詳細を取得し、連絡先情報と関連づける

                    Map retEditRecordCopy = (Map)areaBillRecord.get(billId);

                    //CW22-0171SI 追加開始
                    //パラメータ警報情報とエリア警報情報が同じビルであれば、エリア警報情報は表示しない。
                    if (paramBillRecord != null) {
                        if (paramBillId != null && paramBillId.equals(billId)) {
                            String areaKeihouID = (String)retEditRecordCopy.get(EPCContactListResBO.KEIHO_ID);
                            if (areaKeihouID != null && paramKeihouID != null && paramKeihouID.equals(areaKeihouID)) {
                                //ビルIDが同じかつ警報IDが同じなら同一データとみなしエリアの情報を表示しない。
                                continue;
                            }

                            //sophiaからは同じビルIDを複数渡しても、同じビルIDのデータはまとめて1件として返される。
                            if (count == 0) {
                                count++;
                                continue;
                            }
                        }
                    }
                    //CW22-0171SI 追加終了

                    // 編集レコードに連絡・情報配信を追加
                    if (retEditRecordCopy.get(EPCContactListResBO.TAIOU_ID) != null) {

                        // エリアから取得した停電ビルにひもづく対応基本IDが取得できた場合
                        String areaBillTaiouId = null;
                        if (retEditRecordCopy.get(EPCContactListResBO.TAIOU_ID) != null
                                && Long.parseLong(retEditRecordCopy.get(EPCContactListResBO.TAIOU_ID).toString())
                                    != NullValueConstants.LONG_NULL) {
                            areaBillTaiouId = retEditRecordCopy.get(EPCContactListResBO.TAIOU_ID).toString().trim();
                        } else {
                            areaBillTaiouId = "";
                        }
                        String paramRenrakuKey = null;
                        if (retEditRecordCopy.get(EPCContactListResBO.BILL_ID) != null) {
                            paramRenrakuKey = getRenrakuKey(
                                    retEditRecordCopy.get(EPCContactListResBO.BILL_ID).toString().trim(),
                                    sophiaContactResult);
                        } else {
                            paramRenrakuKey = "";
                        }
                        renrakuMap = (Map)contactInfo.get(paramRenrakuKey
                                + "&" + areaBillTaiouId
                                + "&" + RenHaisnSbtConstants.REN_DEN);
                        haishinMap = (Map)contactInfo.get(paramRenrakuKey
                                + "&" + areaBillTaiouId
                                + "&" + RenHaisnSbtConstants.INFO_PUBLISH);
                        if (MHH.isDebug()) {
                            MHH.debug("■renrakuMap■【" + paramRenrakuKey
                                    + "&" + areaBillTaiouId
                                    + "&" + RenHaisnSbtConstants.REN_DEN + "】");
                            if (renrakuMap != null) {
                                MHH.debug("■renrakuMap■" + renrakuMap.toString());
                            }
                            MHH.debug("■haishinMap■【" + paramRenrakuKey
                                    + "&" + areaBillTaiouId
                                    + "&" + RenHaisnSbtConstants.INFO_PUBLISH + "】");
                            if (haishinMap != null) {
                                MHH.debug("■haishinMap■" + haishinMap.toString());
                            }
                        }

                        // 連絡・配信情報をレコードにセット
                        retEditRecord.put(EPCContactListResBO.RENRAKU, renrakuMap);
                        retEditRecord.put(EPCContactListResBO.HAISHIN, haishinMap);
                    }

                    // 編集用レコードにビル詳細情報を付加
                    retEditRecord.put(billId, areaBillRecord.get(billId));
                    // クライアント返却用リストに格納
                    areaBillEditRecordList.add(retEditRecord);
                }
            }
        }
        // 編集後の情報をレスポンスBOにセットします。
        res.setResult(areaBillEditRecordList);
        res.setBillInfo(paramBillEditRecord);

        if (MHH.isDebug()) {
            MHH.debug("レスポンス情報編集処理 end");
        }
    }

    /**
     * <p>[概 要] 連絡先キーを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param strBillId ビルＩＤ
     * @param sophiaContactResult 連絡先情報一覧
     * @return 連絡先キー
     */
    private String getRenrakuKey(String strBillId, List sophiaContactResult) {
        String strReturn = "";
        String strSophiaBillId = null;
        if (sophiaContactResult != null) {
            for (int i = 0; i < sophiaContactResult.size(); i++) {
                strSophiaBillId = ((Map)sophiaContactResult.get(i)).get(EPCContactListResBO.BILL_ID).toString().trim();
                if (strSophiaBillId != null
                        && strSophiaBillId.equals(strBillId)) {
                    strReturn =
                        ((Map)sophiaContactResult.get(i)).get(EPCContactListResBO.RENRAKU_KEY).toString().trim();
                    break;
                }
            }
        }
        return strReturn;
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

        // リクエストBOを宣言します。
        csRequest = (EPCContactListReqBO)context
                .get(ICsMessage.REQUEST_MESSAGE_KEY);
        // レスポンスBOを宣言します。
        csResponse = new EPCContactListResBO(csRequest);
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

    /**
     * <p>[概 要] 連絡・配信情報の検索条件の存在チェックを行います。</p>
     * <p>[詳 細] 対応基本ＩＤと連絡先ＩＤが両方ＮＵＬＬの場合は適切な条件と判定しません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0216 SI4 バグ修正により追加。</p>
     * @param bo 連絡情報配信検索情報
     * @return チェック結果
     */
    private boolean checkConditions(RenHaisnInfoGetBO bo) {
        // 初期値 : false
        boolean chkFlg = false;

        // 検索条件が存在するかをチェックする。
        if (bo.hasConditions()) {
            // BOより検索条件List
            List conditionsList = bo.getConditions();
            Object[] conditions = null;
            for (int i = 0; i < conditionsList.size(); i++) {
                // 検索条件を取得する。
                conditions = (Object[]) conditionsList.get(i);
                // 対応基本IDを検索条件に追加

                // 対応ＩＤ
                Long taiouId = (Long) conditions[RenHaisnInfoGetBO.INDEX_TAIOU_ID];
                // 連絡ＩＤ
                String renrakuId = (String) conditions[RenHaisnInfoGetBO.INDEX_RENRAKU_ID];
                // 対応基本ＩＤ、連絡ＩＤの判定を行う。
                // 一度でも検索条件として成立すればTRUE
                chkFlg |= checkCondition(taiouId, renrakuId);

                if (chkFlg) {
                    // チェックＯＫならばチェックループをブレイクする。
                    break;
                }
            }
        }
        return chkFlg;
    }

    /**
     * <p>[概 要] 検索条件.対応基本ＩＤ、連絡ＩＤを判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0216 SI4 バグ修正により追加。</p>
     * @param taiouId 対応基本ＩＤ
     * @param renrakuId 連絡ＩＤ
     * @return 判定結果
     */
    private boolean checkCondition(Long taiouId, String renrakuId) {
        // １．連絡ＩＤがNULLでない
        // ２．対応基本ＩＤがNULLでない
        return renrakuId != null
                && (taiouId != null && taiouId.longValue() != NullValueConstants.LONG_NULL);
    }
}

/*
 * $Log: EPCContactListBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

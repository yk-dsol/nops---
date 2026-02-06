package jp.co.ntt_f.ops.common.bizcomponent.supportbasic;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
//CWK2-0118SI3 追加
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
// CWK2-0092FC2 削除行
//import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.OrderByClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
//CWK2-0176PT2 削除
//import jp.co.ntt_f.ops.base.util.log.AbstractLogHelper;
// CWK2-0092FC2 削除行
//import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
//CWK2-0176PT2 削除開始
//import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
//import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
//CWK2-0176PT2 削除終了
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
//CWK2-0176PT2 削除
//import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.common.bizcomponent.monitorcooperdat.SComBillDataBO;
import jp.co.ntt_f.ops.common.bizcomponent.monitorcooperdat.SComBillDataDAO;
import jp.co.ntt_f.ops.common.bizcomponent.monitorcooperdat.SComMonitoringAreaBC;
import jp.co.ntt_f.ops.common.bizcomponent.monitorcooperdat.SComMonitoringAreaBO;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
//CWK2-0176PT2 追加
import jp.co.ntt_f.ops.common.constants.GykFlgConstants;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
//CWK2-0176PT2 追加
import jp.co.ntt_f.ops.common.constants.JohoKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.KansiFlagConstants;
//CWK2-0028MA 追加
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.SupportInfoReqSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.TaiouSotiSbtCdConstants;
import jp.co.ntt_f.ops.message.cs.common.SComMonitorCooperDataBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportEntryBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportEntryComboBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportEntryReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportEntryResBO;
//CWK2-0176PT2 削除
//import jp.co.nttcom.parts.io.MessageHandler;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 対応情報登録／変更画面初期表示ビジネスロジッククラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[履 歴] 2006/03/07 CWK2-0118SI3 対応。
 *            2006/06/30 CWK2-0176PT2 対応。
 *            2006/07/25 CWK2-0004MA  対応。
 *            2006/07/31 CWK2-0028MA  対応。
 *            2006/09/11 CWK2-0092FC2 対応。
 *            2008/02/19 v3_2-035 変更。
 *            2012/09/28 CWII-1655 SIバグ修正</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7, WebLogic 10.3.5</p>
 * <p>Copyright(c) 2005,2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 俊輝 初版
 * @author 2006/03/07 内海 淳 CWK2-0118SI3 対応
 * @author 2006/06/30 内海 淳 CWK2-0176PT2 対応
 * @author 2006/07/25 内海 淳 CWK2-0004MA  対応
 * @author 2006/07/31 内海 淳 CWK2-0028MA  対応
 * @author 2006/09/11 山口 優 CWK2-0092FC2 対応
 * @author 2008/02/19 李 哲換 v3_2-035 変更
 * @author 2012/09/28 水野 陽一 CWII-1655 SIバグ修正
 */
public class SComSupportEntryInitBC
        extends AbstractBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComSupportEntryInitBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "対応情報登録／変更画面初期表示ビジネスロジック";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "SComSupportEntryInitBC";

    /**
     * ヒント句です。
     */
    private static final String HINT_SEL = DBUtil.createSelHint("", "SComSupportEntryInitBC");

    /**
     * メッセージ出力です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SComSupportEntryInitBC.class);

    /**
     * 検索結果が削除された場合のメッセージIDです。
     */
    private static final String SEARCH_RESULT_DEL = "CZ00121";

    /**
     * 発生警報データがゼロ件だった場合のメッセージIDです。
     */
    private static final String SEARCH_RESULT_NO_KEIHOU = "CF16012";

    /**
     * 対応情報登録(ＢＬ・業拡[監視対象])の機能IDです。
     */
    private static final String BLEXBIZ_REG_ON_FUCTION_ID = "F010601";

    //CWK2-0176PT2 削除開始
    ///**
    // * 対応情報登録(ＢＬ[監視対象外])の機能IDです。
    // */
    //private static final String BL_REG_OFF_FUCTION_ID = "F010603";
    //CWK2-0176PT2 削除終了

    //CWK2-0176PT2 削除開始
    ///**
    // * 対応情報登録(業拡[監視対象外])の機能IDです。
    // */
    //private static final String EXBIZ_REG_OFF_FUCTION_ID = "F010605";
    //CWK2-0176PT2 削除終了

    /**
     * 対応情報変更(ＢＬ・業拡[監視対象])の機能IDです。
     */
    private static final String BLEXBIZ_CHG_ON_FUCTION_ID = "F010607";

    //CWK2-0176PT2 削除開始
    ///**
    // * 対応情報変更(ＢＬ[監視対象外])の機能IDです。
    // */
    //private static final String BL_CHG_OFF_FUCTION_ID = "F010609";
    //CWK2-0176PT2 削除終了

    //CWK2-0176PT2 削除開始
    ///**
    // * 対応情報変更(業拡[監視対象外])の機能IDです。
    // */
    //private static final String EXBIZ_CHG_OFF_FUCTION_ID = "F010611";
    //CWK2-0176PT2 削除終了

    /**
     * 監視装置を示す対応装置種別コードです。
     */
    public static final int TAIOU_SOUTI_SHUBETU_EQUIP = 1;

    /**
     * センタ接続装置を示す対応装置種別コードです。
     */
    public static final int TAIOU_SOUTI_SHUBETU_CENTER_CONNECT = 2;

    /**
     * 情報転送装置を示す対応装置種別コードです。
     */
    public static final int TAIOU_SOUTI_SHUBETU_INFO_TRANS = 3;

    /**
     * 情報転送装置ユニットを示す対応装置種別コードです。
     */
    public static final int TAIOU_SOUTI_SHUBETU_INFO_TRANS_UNIT = 4;

    /**
     * 簡易ＲＥを示す対応装置種別コードです。
     */
    public static final int TAIOU_SOUTI_SHUBETU_BKUP_RE = 5;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context リクエストオブジェクト
     */
    public SComSupportEntryInitBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 対応基本・履歴情報ステータス変更・削除を行います。</p>
     * <p>[詳 細] レコード件数0だった場合は、登録処理を行いません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context リクエストオブジェクト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    protected void doMain(BusinessComponentContext context) throws BusinessComponentException,
            EscapeBusinessComponentException {

        // 電文からリクエストBOを取得します
        SupportEntryReqBO reqBO = (SupportEntryReqBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        // レスポンスBO生成します
        SupportEntryResBO resBO = new SupportEntryResBO(reqBO);

        try {
            // 遷移元画面によって、処理の分岐
            int reqSbtCd = reqBO.getReqSbtCd();
            if (reqSbtCd == SupportInfoReqSbtCdConstants.UPDATE
                    || reqSbtCd == SupportInfoReqSbtCdConstants.INSERT) {
                // 対応基本登録・変更画面
                setTaiouBasicInitData(context, reqBO, resBO);
            } else if (reqSbtCd == SupportInfoReqSbtCdConstants.UPDATE_R
                    || reqSbtCd == SupportInfoReqSbtCdConstants.INSERT_R) {
                // 対応履歴登録・変更画面
                setTaiouHistoryInitData(context, reqBO, resBO);
            }

            resBO.setProcessResult(ProcessResultConstants.NORMAL);
        } catch (EscapeBusinessComponentException e) {
            return;
        } catch (Exception e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } finally {
            context.put(ICsMessage.REQUEST_MESSAGE_KEY, reqBO);
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBO);
        }
    }

    /**
     * <p>[概 要] 対応基本登録・変更画面の初期表示データを検索します。</p>
     * <p>[詳 細] レコード件数0だった場合は、登録処理を行いません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context リクエストオブジェクト
     * @param reqBO リクエストメッセージオブジェクト
     * @param resBO 返却用メッセージオブジェクト
     * @throws SQLException DB操作失敗時
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void setTaiouBasicInitData(BusinessComponentContext context,
            SupportEntryReqBO reqBO, SupportEntryResBO resBO)
            throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        // 対応情報初期表示コンボボックスBOを作成します。
        SupportEntryComboBO res = new SupportEntryComboBO();

        // 対応情報初期表示データを取得します。
        SupportEntryBO req = new SupportEntryBO();
        if (reqBO.getEntryData() != null) {
            req = reqBO.getEntryData();
            resBO.setEntryData(req);
        }

        // コネクションの取得をします。
        DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

        // 警報IDからまたは対応IDからデータを取得します
        SupportEntryBO wkData = null;
        // 警報IDを取得します
        if (reqBO.getKeihoId() != NullValueConstants.LONG_NULL) {
            // 警報IDで初期データを取得します
            wkData = getEntryDataByKeihoId(conn, reqBO.getKeihoId());
            if (wkData == null) {
                // エラー電文
                resBO.setDialogMessageId(SEARCH_RESULT_NO_KEIHOU);
                resBO.setDialogMessage(MessageHandlerUtil.getMessage(SEARCH_RESULT_NO_KEIHOU));
                resBO.setProcessResult(ProcessResultConstants.ERROR);

                // エラー電文セット(コンポーネントコンテキスト)
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBO);
                // 終了
                throw new EscapeBusinessComponentException();
            }
        } else if (reqBO.getTaiouId() != NullValueConstants.LONG_NULL) {
            // 対応IDで初期データを取得します
            wkData = getEntryDataByTaiouId(conn, reqBO.getTaiouId());
            if (wkData == null) {
                // エラー電文
                resBO.setDialogMessageId(SEARCH_RESULT_DEL);
                resBO.setDialogMessage(MessageHandlerUtil.getMessage(SEARCH_RESULT_DEL));
                resBO.setProcessResult(ProcessResultConstants.ERROR);

                // エラー電文セット(コンポーネントコンテキスト)
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBO);
                // 終了
                throw new EscapeBusinessComponentException();
            }
        }
        if (wkData != null) {
            //　名称検索（表示用）
            setRidNms(conn, wkData);
            req = wkData;
            resBO.setEntryData(wkData);
        }

        // 機能IDを取得します。
        String fctId = reqBO.getSenderFunctionId();

        // 検索タイプを生成します。
        String srchType = reqBO.getSrchType();
        if (srchType == null || srchType.length() == 0) {
            srchType = getSrchTypeByDataBO(req, fctId);
        }

        // 初期表示の場合のみ下記のリストを取得します。
        if (reqBO.getInitFlg()) {
            // 情報種別
            res.setJyohoSbtResultList(getMasterInfoByKey(conn, SupportEntryComboBO.JOHOSBT_CD,
                    SupportEntryComboBO.JOHOSBT_NM, "E_JOHOSBT"));
            // 情報区分
            res.setJyohoKbnResultList(getMasterInfoByKey(conn, SupportEntryComboBO.JOHOKBN_CD,
                    SupportEntryComboBO.JOHOKBN_NM, "E_JOHOKBN"));
            // 対応優先度
            res.setTaiouUsenResultList(getMasterInfoByKey(conn, SupportEntryComboBO.TAIOU_YUSEN_CD,
                    SupportEntryComboBO.TAIOU_YUSEN_NM, "E_TAIYO_YSEN"));
            // 警報種別
            res.setKeihouSbtResultList(getMasterInfoByKey(conn, SupportEntryComboBO.KEIHOUSBT_CD,
                    SupportEntryComboBO.KEIHOUSBT_NM, "E_KEIHOUSBT"));
            // 対応分類
            res.setTaiouBnriResultList(getMasterInfoByKey(conn, SupportEntryComboBO.TAIOUBUNRUI_CD,
                    SupportEntryComboBO.TAIOUBUNRUI_NM, "E_TAIO_BUNRUI"));
            // 停電原因
            res.setTeidenResultList(getMasterInfoByKey(conn, SupportEntryComboBO.TIDEN_GEIN_CD,
                    SupportEntryComboBO.TIDEN_GEIN, "E_TIDEN_GAIN"));

            // 資産管理会社の取得
            setMngCompAll(conn, res);
        }

        // 検索種別
        String sitenFlg = srchType.substring(0, 1);
        String eigyoFlg = srchType.substring(1, 2);
        String scFlg = srchType.substring(2, 3);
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

        // エリア情報をセット
        areaBO.setSitenCd(req.getSitenCd());
        areaBO.setEigyoCd(req.getEigyoCd());
        areaBO.setScCd(req.getScCd());

        // エリア～ＳＣまでのリストを一括で取ります。
        SComMonitoringAreaBO areaResBO = null;
        if (!sitenFlg.equals(SupportEntryReqBO.SEARCH_TYPE_OFF)
                || !eigyoFlg.equals(SupportEntryReqBO.SEARCH_TYPE_OFF)
                || !scFlg.equals(SupportEntryReqBO.SEARCH_TYPE_OFF)) {
            context.put(ICsMessage.REQUEST_MESSAGE_KEY, areaBO);
            SComMonitoringAreaBC co = new SComMonitoringAreaBC(context);
            co.action();

            // 結果電文をコンポーネントコンテキストに格納
            areaResBO = (SComMonitoringAreaBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
        }

        if (areaResBO != null) {
            // エリア情報の取得
            if (!sitenFlg.equals(SupportEntryReqBO.SEARCH_TYPE_OFF)) {
                setSitenList(res, areaResBO.getSitenList());
            }

            // 県域情報の取得
            if (!eigyoFlg.equals(SupportEntryReqBO.SEARCH_TYPE_OFF)) {
                setEigyoCdList(res, areaResBO.getEigyoList());
            }

            // サービスセンタの取得
            if (!scFlg.equals(SupportEntryReqBO.SEARCH_TYPE_OFF)) {
                setServCntInfoList(res, areaResBO.getScList());
            }

            // 個別監視フラグをセットします。
            resBO.setKansiFlg(areaResBO.getKansiFlg());
        }

        // ビルリストの取得
        if (!billFlg.equals(SupportEntryReqBO.SEARCH_TYPE_OFF)) {
            // 共通検索BOクラスのインスタンスを作成します。
            SComMonitorCooperDataBO cooperBo = new SComMonitorCooperDataBO(reqBO);
            cooperBo.setSitenKeyCd(req.getSitenCd());
            cooperBo.setEigyoKeyCd(req.getEigyoCd());
            cooperBo.setScKeyCd(req.getScCd());
            setBillList(conn, res, cooperBo);
        }

        // フロアの取得
        if (!floorFlg.equals(SupportEntryReqBO.SEARCH_TYPE_OFF)) {
            setFloorInfoByBillId(conn, res, req.getBillId());
        }

        // 設備・号器の取得
        if (!equipFlg.equals(SupportEntryReqBO.SEARCH_TYPE_OFF)) {
            setEquipInfoByFloor(conn, res, req.getBillId(), req.getFloorCd());
        }

        // 資産管理会社の取得
        if (!sisanFlg.equals(SupportEntryReqBO.SEARCH_TYPE_OFF)) {
            // 設備で資産管理会社を決めます
            int sotiSbtCd = req.getTaiouSotiSbtCd();
            if (sotiSbtCd == NullValueConstants.INT_NULL) {
                List setubiList = res.getSetubiGoukiCntResultList();
                String sotiId = req.getSotiId();
                if (setubiList != null && setubiList.size() > 0) {
                    for (int i = 0; i < setubiList.size(); i++) {
                        Map wkMap = (Map) setubiList.get(i);
                        String newSotiId = (String) wkMap.get(SupportEntryComboBO.SOTI_ID);
                        if (sotiId != null && sotiId.equals(newSotiId.substring(1))) {
                            sotiId = newSotiId;
                            sotiSbtCd = Integer.parseInt(newSotiId.substring(0, 1));
                            break;
                        }
                    }
                }
            }
            if (sotiSbtCd != NullValueConstants.INT_NULL) {
                setMngCompBySotiId(conn, resBO, req.getSotiId());
            }
        }

        // 資産管理事務所の取得
        if (!sijmsFlg.equals(SupportEntryReqBO.SEARCH_TYPE_OFF)) {
            setMngOffice(conn, res, req.getSisnkaiSotaCd());
        }

        // 検索結果が存在すれば、正常
        resBO.setComboData(res);
    }

    /**
     * <p>[概 要] 対応履歴登録・変更画面の初期表示データを検索します。</p>
     * <p>[詳 細] レコード件数0だった場合は、登録処理を行いません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context リクエストオブジェクト
     * @param reqBO リクエストメッセージオブジェクト
     * @param resBO 返却用メッセージオブジェクト
     * @throws SQLException DB操作失敗時
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void setTaiouHistoryInitData(BusinessComponentContext context,
            SupportEntryReqBO reqBO, SupportEntryResBO resBO)
            throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        // 対応情報初期表示コンボボックスBOを作成します。
        SupportEntryComboBO res = new SupportEntryComboBO();

        // コネクションの取得をします。
        DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

        // 対応IDまたは対応履歴IDからデータを取得します
        SupportEntryBO wkData = null;

        if (reqBO.getTaiouRid() != NullValueConstants.LONG_NULL) {
            // 対応履歴IDで初期データを取得します
            wkData = getEntryDataByTaiouRId(conn, wkData, reqBO.getTaiouRid());
            if (wkData == null) {
                // エラー電文
                resBO.setDialogMessageId(SEARCH_RESULT_DEL);
                resBO.setDialogMessage(MessageHandlerUtil.getMessage(SEARCH_RESULT_DEL));
                resBO.setProcessResult(ProcessResultConstants.ERROR);

                // エラー電文セット(コンポーネントコンテキスト)
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBO);
                // 終了
                throw new EscapeBusinessComponentException();
            }
            //　名称検索（表示用）
            if (wkData != null) {
                setRidNms(conn, wkData);
                resBO.setEntryData(wkData);
            }
        } else if (reqBO.getTaiouId() != NullValueConstants.LONG_NULL) {
            // 対応基本IDあれば、対応基本のデータを検索します。
            // 対応IDで初期データを取得します
            wkData = getEntryDataByTaiouId(conn, reqBO.getTaiouId());
            if (wkData == null) {
                // エラー電文
                resBO.setDialogMessageId(SEARCH_RESULT_DEL);
                resBO.setDialogMessage(MessageHandlerUtil.getMessage(SEARCH_RESULT_DEL));
                resBO.setProcessResult(ProcessResultConstants.ERROR);

                // エラー電文セット(コンポーネントコンテキスト)
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBO);
                // 終了
                throw new EscapeBusinessComponentException();
            }
            //　名称検索（表示用）
            if (wkData != null) {
                setRidNms(conn, wkData);
                SupportEntryBO resData = new SupportEntryBO();
                resData.setTaiouId(wkData.getTaiouId());
                resData.setTaiouNo(wkData.getTaiouNo());
                resData.setSitenCd(wkData.getSitenCd());
                resData.setEigyoCd(wkData.getEigyoCd());
                resData.setScCd(wkData.getScCd());
                resData.setBillId(wkData.getBillId());
                resData.setBillTaNm(wkData.getBillTaNm());
                resData.setFloorCd(wkData.getFloorCd());
                resData.setFloorTaNm(wkData.getFloorTaNm());
                resData.setTaiouSotiSbtCd(wkData.getTaiouSotiSbtCd());
                resData.setSotiId(wkData.getSotiId());
                resData.setTaiouSotNm(wkData.getTaiouSotNm());
                resData.setSotNm2(wkData.getSotNm2());
                resData.setGoki(wkData.getGoki());
                resData.setSisnkaiSotaCd(wkData.getSisnkaiSotaCd());
                resData.setSisnkaiTaNm(wkData.getSisnkaiTaNm());
                resData.setSisnjgshCd(wkData.getSisnjgshCd());
                resData.setSisnjgshNm(wkData.getSisnjgshNm());
                resData.setSitenNm(wkData.getSitenNm());
                resData.setEigyoNm(wkData.getEigyoNm());
                resData.setScNm(wkData.getScNm());
                resBO.setEntryData(resData);
                resBO.setWkData(wkData);
            }
        }

        // コンボボックスBOの作成
        // マスタ情報検索
        List supportTypeList = (new SComSupportTypeListDAO()).getList(conn);
        List contactMethodList = (new SComContactMethodListDAO()).getList(conn);
        List contactResultList = (new SComContactResultListDAO()).getList(conn);
        List nGFactorList = (new SComNGFactorListDAO()).getList(conn);

        res.setSupportTypeList(supportTypeList);
        res.setContactMethodList(contactMethodList);
        res.setContactResultList(contactResultList);
        res.setNGFactorList(nGFactorList);

        // 検索結果が存在すれば、正常
        resBO.setComboData(res);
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
     * <p>[概 要] 設備・号器情報を返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param res 返却用メッセージオブジェクト
     * @param billId ビルID
     * @param floorCd フロアCD
     * @throws SQLException DB操作失敗時
     */
    private void setEquipInfoByFloor(DBConnection conn, SupportEntryComboBO res,
            String billId, int floorCd) throws SQLException {

        String sql = "SELECT " + HINT_SEL
            + " " + TaiouSotiSbtCdConstants.E_SOTI + " AS TAIOU_SOTI_SHUBETU_CODE, "
            + " A.A_SOTI_ID AS A_SOTI_ID, "
            + " A.A_SOT_NM1 AS A_SOT_NM1, "
            + " A.A_SOT_NM2 AS A_SOT_NM2, "
            + " A.A_GOKI AS A_GOKI "
            + " FROM E_SOTI A "            // 監視装置
            + " WHERE A.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
            + " AND A.A_BILL_ID = '" + billId + "' "
            + " AND A.A_FLOOR_CD = " + floorCd + " "

            + " UNION ALL "
            + " SELECT "
            + " " + TaiouSotiSbtCdConstants.E_CENTER_DIV + " AS TAIOU_SOTI_SHUBETU_CODE, "
            + " A.A_CENTER_DIV_ID AS A_SOTI_ID, "
            + " A.A_CENTER_DIV_C_NM AS A_SOT_NM1, "
            + " A.A_CENTER_DIV_K_NM AS A_SOT_NM2, "
            + " A.A_GOKI AS A_GOKI "
            + " FROM E_CENTER_DIV A "      // センタ接続装置
            + " WHERE A.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
            + " AND A.A_BILL_ID = '" + billId + "' "
            + " AND A.A_FLOOR_CD = " + floorCd + " "

            + " UNION ALL "
            + " SELECT "
            + " " + TaiouSotiSbtCdConstants.E_XFER + " AS TAIOU_SOTI_SHUBETU_CODE, "
            + " A.A_XFER_ID AS A_SOTI_ID, "
            + " A.A_XFER_CNM AS A_SOT_NM1, "
            + " A.A_XFER_KNM AS A_SOT_NM2, "
            + " A.A_GOKI AS A_GOKI "
            + " FROM E_XFER A "            // 情報転送装置
            + " WHERE A.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
            + " AND A.A_BILL_ID = '" + billId + "' "
            + " AND A.A_FLOOR_CD = " + floorCd + " "

            + " UNION ALL "
            + " SELECT "
            + " " + TaiouSotiSbtCdConstants.E_XFERUNIT + " AS TAIOU_SOTI_SHUBETU_CODE, "
            + " A.A_XFERUNIT_ID AS A_SOTI_ID, "
            + " A.A_XFERUNIT_CNM AS A_SOT_NM1, "
            + " A.A_XFERUNIT_KNM AS A_SOT_NM2, "
            + " A.A_GOKI AS A_GOKI "
            + " FROM E_XFERUNIT A "        // 情報転送装置ユニット
            + " WHERE A.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
            + " AND A.A_BILL_ID = '" + billId + "' "
            + " AND A.A_FLOOR_CD = " + floorCd + " "

            + " UNION ALL "
            + " SELECT "
            + " " + TaiouSotiSbtCdConstants.E_KANNIRE + " AS TAIOU_SOTI_SHUBETU_CODE, "
            + " A.A_KANNIRE_ID AS A_SOTI_ID, "
            + " A.A_KANNIRE_CNM AS A_SOT_NM1, "
            + " A.A_KANNIRE_KNM AS A_SOT_NM2, "
            + " A.A_GOKI AS A_GOKI "
            + " FROM E_KANNIRE A "         // 簡易RE
            + " WHERE A.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
            + " AND A.A_BILL_ID = '" + billId + "' "
            + " AND A.A_FLOOR_CD = " + floorCd + " "
            + " ORDER BY A_SOTI_ID,TAIOU_SOTI_SHUBETU_CODE ";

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
                    String taiousbtCd = String.valueOf(wkMap.get("TAIOU_SOTI_SHUBETU_CODE"));
                    String sotNm1 = (wkMap.get("A_SOT_NM1") == null) ? "" : (String)wkMap.get("A_SOT_NM1");
                    String sotNm2 = (wkMap.get("A_SOT_NM2") == null) ? "" : (String)wkMap.get("A_SOT_NM2");
                    String sotNmGoki = sotNm1 + sotNm2;
                    if (sotNm1.length() > 0 && sotNm2.length() > 0) {
                        sotNmGoki = sotNm1 + " " + sotNm2;
                    }
                    String goki = "";
                    if (wkMap.get("A_GOKI") != null) {
                        goki = String.valueOf(wkMap.get("A_GOKI"));
                    }
                    sotNmGoki = StringUtil.rightPadding(sotNmGoki, " ", 65 - goki.length()) + " " + goki;

                    newMap.put(SupportEntryComboBO.SOT_NM1, sotNmGoki);
                    String sotisbtCd = taiousbtCd + sotiId;
                    newMap.put(SupportEntryComboBO.SOTI_ID, sotisbtCd);
                    newList.add(newMap);
                }
            }
        }
        res.setSetubiGoukiCntResultList(newList);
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
    private void setFloorInfoByBillId(DBConnection conn, SupportEntryComboBO res,
            String billId) throws SQLException {

        String sql = "SELECT "  + HINT_SEL
            + " A.A_FLOOR_CD AS A_FLOOR_CD, "
            + " B.A_FLOOR_NM AS A_FLOOR_NM "
            + " FROM E_SOTI A, E_STFOOR B "            // 監視装置
            + " WHERE A.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
            + " AND B.A_FLOOR_CD(+) = A.A_FLOOR_CD "
            + " AND A.A_BILL_ID = '" + billId + "' "
            + " UNION "
            + " SELECT "
            + " A.A_FLOOR_CD AS A_FLOOR_CD, "
            + " B.A_FLOOR_NM AS A_FLOOR_NM "
            + " FROM E_XFER A, E_STFOOR B "            // 情報転送装置
            + " WHERE A.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
            + " AND B.A_FLOOR_CD(+) = A.A_FLOOR_CD "
            + " AND A.A_BILL_ID = '" + billId + "' "
            + " UNION "
            + " SELECT "
            + " A.A_FLOOR_CD AS A_FLOOR_CD, "
            + " B.A_FLOOR_NM AS A_FLOOR_NM "
            + " FROM E_XFERUNIT A, E_STFOOR B "        // 情報転送装置ユニット
            + " WHERE A.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
            + " AND B.A_FLOOR_CD(+) = A.A_FLOOR_CD "
            + " AND A.A_BILL_ID = '" + billId + "' "
            + " UNION "
            + " SELECT "
            + " A.A_FLOOR_CD AS A_FLOOR_CD, "
            + " B.A_FLOOR_NM AS A_FLOOR_NM "
            + " FROM E_CENTER_DIV A, E_STFOOR B "      // センタ接続装置
            + " WHERE A.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
            + " AND B.A_FLOOR_CD(+) = A.A_FLOOR_CD "
            + " AND A.A_BILL_ID = '" + billId + "' "
            + " UNION "
            + " SELECT "
            + " A.A_FLOOR_CD AS A_FLOOR_CD, "
            + " B.A_FLOOR_NM AS A_FLOOR_NM "
            + " FROM E_KANNIRE A, E_STFOOR B "         // 簡易RE
            + " WHERE A.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
            + " AND B.A_FLOOR_CD(+) = A.A_FLOOR_CD "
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
    private void setMngOffice(DBConnection conn, SupportEntryComboBO res, int sisanKCd) throws SQLException {

        String sql = "SELECT "  + HINT_SEL
        + " A_SISNJGSH_CD, "
        + " A_SISNJGSH_NM "
        + " FROM E_SISNJGSH "
        + " WHERE A_SISNKAI_CD = " + sisanKCd + " "
        + " AND A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        + " ORDER BY A_SISNJGSH_CD ";

        SComDBAccessDAO dao = new SComDBAccessDAO();
        SComDBAccessBO bo = new SComDBAccessBO();
        bo.setSql(sql);

        // 検索処理実行
        dao.select(conn, bo);
        res.setSisanJResultList(bo.getResultList());
    }

    /**
     * <p>[概 要] 資産管理会社情報を返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param res 返却用メッセージオブジェクト
     * @param sotiId 装置ID
     * @throws SQLException DB操作失敗時
     */
    private void setMngCompBySotiId(DBConnection conn, SupportEntryResBO res,
            String sotiId) throws SQLException {

        String sql = "";
        String tableName = "";
        String fildName = "";

        // 監視装置があるかどうか
        if (sotiId != null && sotiId.trim().length() > 0) {
            int taiouKind = Integer.parseInt(sotiId.substring(0, 1));
            // 対応装置種別ＣＤによって、SQL文を決めます。
            if (taiouKind == TAIOU_SOUTI_SHUBETU_EQUIP) {
                // 監視装置
                tableName = "E_SOTI";
                fildName = "A_SOTI_ID";
            } else if (taiouKind == TAIOU_SOUTI_SHUBETU_CENTER_CONNECT) {
                // センタ接続装置
                tableName = "E_CENTER_DIV";
                fildName = "A_CENTER_DIV_ID";
            } else if (taiouKind == TAIOU_SOUTI_SHUBETU_INFO_TRANS) {
                // 情報転送装置
                tableName = "E_XFER";
                fildName = "A_XFER_ID";
            } else if (taiouKind == TAIOU_SOUTI_SHUBETU_INFO_TRANS_UNIT) {
                // 情報転送装置ユニット
                tableName = "E_XFERUNIT";
                fildName = "A_XFERUNIT_ID";
            } else if (taiouKind == TAIOU_SOUTI_SHUBETU_BKUP_RE) {
                // 簡易ＲＥ
                tableName = "E_KANNIRE";
                fildName = "A_KANNIRE_ID";
            }
            sql = "SELECT " + HINT_SEL + " A.A_SISNKAI_CD, " + " A.A_SISNJGSH_CD, "
                    + " B.A_SISNKAI_NM, " + " B.A_GYK_FLG, " + " C.A_SISNJGSH_NM "
                    + " FROM " + tableName + " A," + " E_SISNKAI B, " + " E_SISNJGSH C "
                    + " WHERE A.A_SISNKAI_CD = B.A_SISNKAI_CD "
                    + " AND A.A_SISNJGSH_CD = C.A_SISNJGSH_CD(+) "
                    + " AND A.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
                    + " AND B.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
                    + " AND C.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
                    + " AND A." + fildName + " = '" + sotiId.substring(1) + "' ";
        } else {
            return;
        }
        sql = sql + " ORDER BY A_SISNKAI_CD ";

        SComDBAccessDAO dao = new SComDBAccessDAO();
        SComDBAccessBO bo = new SComDBAccessBO();
        bo.setSql(sql);
        // 検索処理実行
        dao.select(conn, bo);
        Map wkMap = null;
        if (bo.getResultList() != null && bo.getResultList().size() > 0) {
            wkMap = (Map) bo.getResultList().get(0);
        }
        SupportEntryBO dataBO = res.getEntryData();
        if (dataBO != null && wkMap != null) {
            dataBO.setSisnkaiSotaCd(transObj2Int(wkMap.get("A_SISNKAI_CD")));
            dataBO.setSisnjgshCd(transObj2Int(wkMap.get("A_SISNJGSH_CD")));
            res.setEntryData(dataBO);
        }
    }

    /**
     * <p>[概 要]資産管理会社情報（条件なし、現用の全て）を返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param res 返却用メッセージオブジェクト
     * @throws SQLException DB操作失敗時
     */
    private void setMngCompAll(DBConnection conn, SupportEntryComboBO res) throws SQLException {
        String sql = "SELECT "  + HINT_SEL
        + " A_SISNKAI_CD, "
        + " A_SISNKAI_NM, "
        + " A_GYK_FLG "
        + " FROM E_SISNKAI "
        + " WHERE A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
        + " ORDER BY A_SISNKAI_CD ";

        SComDBAccessDAO dao = new SComDBAccessDAO();
        SComDBAccessBO bo = new SComDBAccessBO();
        bo.setSql(sql);

        // 検索処理実行
        dao.select(conn, bo);
        res.setSisanKResultList(bo.getResultList());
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
    private void setBillList(DBConnection conn, SupportEntryComboBO res,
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
                row.put(SupportEntryComboBO.BILL_ID, code);
                row.put(SupportEntryComboBO.BILL_NM, view);
                rtn.add(row);
            }
        }
        res.setBillCntResultList(rtn);
    }

    //CWK2-0176PT2 削除開始
    ///**
    // * <p>[概 要] ビル情報を返却用メッセージにセットします（個別監視エリア用）。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param res 返却用メッセージオブジェクト
    // * @param dataList データリスト
    // */
    //private void setBillAreaList(SupportEntryComboBO res, List dataList) {
    //
    //    List rtn = new ArrayList();
    //    if (dataList != null && dataList.size() > 0) {
    //        for (int index = 0; index < dataList.size(); index++) {
    //            Map wkMap = (Map) dataList.get(index);
    //            Map row = new HashMap();
    //            row.put(SupportEntryComboBO.BILL_ID, wkMap.get(SComMonitoringAreaBO.BILL_ID));
    //            row.put(SupportEntryComboBO.BILL_NM, wkMap.get(SComMonitoringAreaBO.BILL_NM));
    //            rtn.add(row);
    //        }
    //    }
    //    res.setBillCntResultList(rtn);
    //}
    //CWK2-0176PT2 削除終了

    /**
     * <p>[概 要] サービスセンタ情報を返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param res 返却用メッセージオブジェクト
     * @param dataList データリスト
     */
    private void setServCntInfoList(SupportEntryComboBO res, List dataList) {

        List rtn = new ArrayList();
        if (dataList != null && dataList.size() > 0) {
            for (int index = 0; index < dataList.size(); index++) {
                Map wkMap = (Map) dataList.get(index);
                Map row = new HashMap();
                row.put(SupportEntryComboBO.EIGYO_CD, wkMap.get(SComMonitoringAreaBO.EIGYO_CD));
                row.put(SupportEntryComboBO.SC_CD, wkMap.get(SComMonitoringAreaBO.SC_CD));
                row.put(SupportEntryComboBO.SC_NM, wkMap.get(SComMonitoringAreaBO.SC_NM));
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
    private void setEigyoCdList(SupportEntryComboBO res, List dataList) {

        // 取得した結果を返却用メッセージにセットする
        List rtn = new ArrayList();
        if (dataList != null && dataList.size() > 0) {
            for (int index = 0; index < dataList.size(); index++) {
                Map wkMap = (Map) dataList.get(index);
                Map row = new HashMap();
                row.put(SupportEntryComboBO.EIGYO_CD, wkMap.get(SComMonitoringAreaBO.EIGYO_CD));
                row.put(SupportEntryComboBO.EIGYO_NM, wkMap.get(SComMonitoringAreaBO.EIGYO_NM));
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
    private void setSitenList(SupportEntryComboBO res, List dataList) {

        // 取得した結果を返却用メッセージにセットする
        List rtn = new ArrayList();
        if (dataList != null && dataList.size() > 0) {
            for (int index = 0; index < dataList.size(); index++) {
                Map wkMap = (Map) dataList.get(index);
                Map row = new HashMap();
                row.put(SupportEntryComboBO.SITEN_CD, wkMap.get(SComMonitoringAreaBO.SITEN_CD));
                row.put(SupportEntryComboBO.SITEN_NM, wkMap.get(SComMonitoringAreaBO.SITEN_NM));
                row.put(SupportEntryComboBO.OPSSBT_CD, wkMap.get(SComMonitoringAreaBO.OPSSBT_CD));
                rtn.add(row);
            }
        }
        res.setAreaResultList(rtn);
    }

    /**
     * <p>[概 要] 警報IDで初期表示データを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param keihouId 警報ID
     * @return データBO
     * @throws SQLException DB操作失敗時
     */
    //CWK2-0118SI3 修正開始
    //private SupportEntryBO getEntryDataByKeihoId(DBConnection conn, long keihouId)
    //        throws SQLException {
    //
    //    String sql = "SELECT "  + HINT_SEL
    //    + " A_KHAFU_DT, "
    //    + " A_TAIOCYU_FLG,"
    //    + " A_SITEN_CD,"
    //    + " A_EIGYO_CD,"
    //    + " A_SC_CD,"
    //    + " A_BILL_ID,"
    //    + " A_FLOOR_CD,"
    //    + " A_FLOOR_NM,"
    //    + " A_SOTI_ID,"
    //    + " A_SISNKAI_BK_RID,"
    //    + " A_SISNKAI_SO_CD,"
    //    + " A_SISNJGSH_CD,"
    //    + " A_KEIHO_ID,"
    //    + " A_KEIHOU_CD,"
    //    + " A_KEIHOU_NM,"
    //    + " A_KEIHOUSBT_CD,"
    //    + " A_TAIOUBUNRUI_CD,"
    //    + " A_KEIHO_SIBT_CD,"
    //    + " A_KEIHO_SIST_CD,"
    //    + " A_HE_HU_FLG "
    //
    //    + " FROM E_KEIHOR "
    //    + " WHERE A_KEIHO_ID = " + keihouId + " "
    //    + " OR A_GEN_ID = " + keihouId
    //    + " OR A_RECV_ID = " + keihouId
    //    + " ORDER BY A_KEIHO_ID ";
    //
    //    SComDBAccessDAO dao = new SComDBAccessDAO();
    //    SComDBAccessBO bo = new SComDBAccessBO();
    //    bo.setSql(sql);
    //
    //    // 検索処理実行
    //    dao.select_event(conn, bo);
    //    SupportEntryBO rtnData = null;
    //    List result = bo.getResultList();
    //    if (result != null && result.size() > 0) {
    //        rtnData = setDetailByKeihoId(result);
    //    }
    //
    //    // 取得した結果を返却用メッセージにセットする
    //    return rtnData;
    //}
    private SupportEntryBO getEntryDataByKeihoId(DBConnection conn, long keihouId)
            throws SQLException {
        SupportEntryBO rtnData = new SupportEntryBO();
        Map mapData = null;
        int hehuFlg = NullValueConstants.INT_NULL;
        //CWK2-0176PT2 追加開始
        long sisnKaiSoRid = NullValueConstants.LONG_NULL;
        //CWK2-0176PT2 追加終了

        if (conn == null || keihouId == NullValueConstants.LONG_NULL) {
            return null;
        }

        // 警報履歴検索
        mapData = getKeihoRInfo(conn, keihouId);
        if (mapData == null) {
            // 警報履歴情報に存在しない場合
            return null;
        }

        // 発生復旧判定
        hehuFlg = Integer.parseInt(mapData.get("A_HE_HU_FLG").toString());
        if (hehuFlg == HeHuFlgConstants.GENERATING) {
            // 発生警報時
            if (MHH.isDebug()) {
                MHH.debug("######## 発生警報検索");
            }
            // 発生警報情報設定
            setKeihouRInfo(rtnData, mapData, hehuFlg);
            //CWK2-0028MA 修正開始
            ////CWK2-0176PT2 追加開始
            //sisnKaiSoRid = transObj2Long(mapData.get("A_SISNKAI_SO_RID"));
            ////CWK2-0176PT2 追加終了
            if (transObj2Int(mapData.get("A_KEIHOUSBT_CD")) == KeihouSbtCdConstants.POWER_FAILURE) {
                if (MHH.isDebug()) {
                    MHH.debug("警報情報が停電の場合、資産管理会社（ビル）を使用し、業拡判定を行う。");
                }
                sisnKaiSoRid = transObj2Long(mapData.get("A_SISNKAI_BK_RID"));
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("警報情報が停電以外の場合、資産管理会社（装置）を使用し、業拡判定を行う。");
                }
                sisnKaiSoRid = transObj2Long(mapData.get("A_SISNKAI_SO_RID"));
            }
            //CWK2-0028MA 修正終了
            // 復旧警報検索
            if (mapData.get("A_RECV_ID") != null) {
                mapData = getKeihoRInfo(conn, Long.parseLong(mapData.get("A_RECV_ID").toString()));
                if (MHH.isDebug()) {
                    MHH.debug("######## 復旧警報検索");
                }
                if (mapData != null) {
                    // 復旧警報情報設定
                    setKeihouRInfo(rtnData, mapData, HeHuFlgConstants.RESTORATION);
                }
            }
        } else if (hehuFlg == HeHuFlgConstants.RESTORATION) {
            // 復旧警報時
            if (MHH.isDebug()) {
                MHH.debug("######## 復旧警報検索");
            }
            // 復旧警報情報設定
            setKeihouRInfo(rtnData, mapData, hehuFlg);
            // 発生警報検索
            if (mapData.get("A_GEN_ID") != null) {
                mapData = getKeihoRInfo(conn, Long.parseLong(mapData.get("A_GEN_ID").toString()));
                if (MHH.isDebug()) {
                    MHH.debug("######## 発生警報検索");
                }
                if (mapData != null) {
                    // 発生警報情報設定
                    setKeihouRInfo(rtnData, mapData, HeHuFlgConstants.GENERATING);
                    //CWK2-0028MA 修正開始
                    ////CWK2-0176PT2 追加開始
                    //sisnKaiSoRid = transObj2Long(mapData.get("A_SISNKAI_SO_RID"));
                    ////CWK2-0176PT2 追加終了
                    if (transObj2Int(mapData.get("A_KEIHOUSBT_CD")) == KeihouSbtCdConstants.POWER_FAILURE) {
                        if (MHH.isDebug()) {
                            MHH.debug("警報情報が停電の場合、資産管理会社（ビル）を使用し、業拡判定を行う。");
                        }
                        sisnKaiSoRid = transObj2Long(mapData.get("A_SISNKAI_BK_RID"));
                    } else {
                        if (MHH.isDebug()) {
                            MHH.debug("警報情報が停電以外の場合、資産管理会社（装置）を使用し、業拡判定を行う。");
                        }
                        sisnKaiSoRid = transObj2Long(mapData.get("A_SISNKAI_SO_RID"));
                    }
                    //CWK2-0028MA 修正終了
                }
            }
        }

        //CWK2-0176PT2 追加開始
        if (sisnKaiSoRid != NullValueConstants.LONG_NULL) {
            // 資産管理会社ＣＤより業拡判定を行い、情報区分を設定する。
            rtnData.setJohokbnCd(getJotoKbn(conn, sisnKaiSoRid));
        }
        //CWK2-0176PT2 追加終了

        return rtnData;
    }
    //CWK2-0118SI3 修正終了

    //CWK2-0118SI3 追加開始
    /**
     * <p>[概 要] 警報履歴Enより警報履歴情報の取得を行う。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0118SI3対応のため追加</p>
     * @param conn コネクションオブジェクト
     * @param keihoId 警報ＩＤ
     * @return データBO
     * @throws SQLException DB操作失敗時
     */
    private Map getKeihoRInfo(DBConnection conn, long keihoId)
            throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("###### 警報履歴の検索処理開始: " + keihoId);
        }

        // SELECT
        SelectClause selClause = new SelectClause();
        WhereClause where = new WhereClause();
        HashMap data = null; // 取得データ
        HintClause hintClauseSel = new HintClause();
        hintClauseSel.setAccessPath("INDEX(E_KEIHOR E_KEIHOR_P)");
        hintClauseSel.setComment(DBUtil.createSelHintComment(CLASS_NAME));

        selClause.clear();
        where.clear();
        // 項目
        selClause.setDistinct(true);

        selClause.column("A_KHAFU_DT");
        selClause.column("A_TAIOCYU_FLG");
        selClause.column("A_SITEN_CD");
        selClause.column("A_EIGYO_CD");
        selClause.column("A_SC_CD");
        //CWK2-0004MA 追加開始
        selClause.column("A_SITEN_RID");
        selClause.column("A_EIGYO_RID");
        selClause.column("A_SC_RID");
        //CWK2-0004MA 追加終了
        selClause.column("A_BILL_ID");
        selClause.column("A_FLOOR_CD");
        selClause.column("A_FLOOR_NM");
        selClause.column("A_SOTI_ID");
        selClause.column("A_SISNKAI_BK_RID");
        selClause.column("A_SISNKAI_SO_CD");
        //CWK2-0176PT2 追加開始
        selClause.column("A_SISNKAI_SO_RID");
        //CWK2-0176PT2 追加終了
        selClause.column("A_SISNJGSH_CD");
        selClause.column("A_KEIHO_ID");
        selClause.column("A_KEIHOU_CD");
        selClause.column("A_KEIHOU_NM");
        selClause.column("A_KEIHOUSBT_CD");
        selClause.column("A_TAIOUBUNRUI_CD");
        selClause.column("A_KEIHO_SIBT_CD");
        selClause.column("A_KEIHO_SIST_CD");
        selClause.column("A_HE_HU_FLG");
        selClause.column("A_GEN_ID");
        selClause.column("A_RECV_ID");
        //v3_2-035 追加行
        //対応分類名称
        selClause.column("A_TAIOUBUNRUI_NM");

        // 検索条件
        where.longColumn("A_KEIHO_ID").equal(keihoId);

        // 処理実行
        Iterator it = SimpleSQLExecuter.select(conn, "E_KEIHOR", selClause, where, hintClauseSel).iterator();

        if (it.hasNext()) {
            data = (HashMap)it.next();

            if (MHH.isDebug()) {
                MHH.debug("#####取得レコードあり");
                MHH.debug("data = " + data.toString());
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("#####取得レコードなし");
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("###### 警報履歴の検索処理終了");
        }
        return data;
    }
    //CWK2-0118SI3 追加終了

    //CWK2-0118SI3 追加開始
    /**
     * <p>[概 要] 警報履歴情報を対応情報に設定する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 発生・復旧毎に 設定値を切り替えて設定する。</p>
     * <p>[履 歴] CWK2-0118SI3対応のため追加</p>
     * @param supportEntryBO 対応情報
     * @param mapData 警報履歴情報
     * @param hehuFlg 発生復旧フラグ
     */
    private void setKeihouRInfo(SupportEntryBO supportEntryBO, Map mapData, int hehuFlg) {
        if (HeHuFlgConstants.GENERATING == hehuFlg) {
            supportEntryBO.setHatuDt(transObj2Tms(mapData.get("A_KHAFU_DT")));
            supportEntryBO.setHeHuFlg(hehuFlg);
            supportEntryBO.setTaiocyuFlg(transObj2Int(mapData.get("A_TAIOCYU_FLG")));
            supportEntryBO.setSitenCd(transObj2Int(mapData.get("A_SITEN_CD")));
            supportEntryBO.setEigyoCd(transObj2Int(mapData.get("A_EIGYO_CD")));
            supportEntryBO.setScCd(transObj2Int(mapData.get("A_SC_CD")));
            //CWK2-0004MA 追加開始
            supportEntryBO.setSitenRid(transObj2Long(mapData.get("A_SITEN_RID")));
            supportEntryBO.setEigyoRid(transObj2Long(mapData.get("A_EIGYO_RID")));
            supportEntryBO.setScRid(transObj2Long(mapData.get("A_SC_RID")));
            //CWK2-0004MA 追加終了
            supportEntryBO.setBillId((String)mapData.get("A_BILL_ID"));
            supportEntryBO.setFloorCd(transObj2Int(mapData.get("A_FLOOR_CD")));
            supportEntryBO.setFloorTaNm((String)mapData.get("A_FLOOR_NM"));
            supportEntryBO.setSotiId((String)mapData.get("A_SOTI_ID"));
            supportEntryBO.setSisnkaiSotaCd(transObj2Int(mapData.get("A_SISNKAI_SO_CD")));
            supportEntryBO.setSisnjgshCd(transObj2Int(mapData.get("A_SISNJGSH_CD")));
            supportEntryBO.setKeihoId(transObj2Long(mapData.get("A_KEIHO_ID")));
            supportEntryBO.setKeihouCd(transObj2Int(mapData.get("A_KEIHOU_CD")));
            supportEntryBO.setKeihouTaNm((String)mapData.get("A_KEIHOU_NM"));
            supportEntryBO.setKeihousbtCd(transObj2Int(mapData.get("A_KEIHOUSBT_CD")));
            supportEntryBO.setKeihoSibtCd(transObj2Int(mapData.get("A_KEIHO_SIBT_CD")));
            supportEntryBO.setKeihoSistCd(transObj2Int(mapData.get("A_KEIHO_SIST_CD")));
            supportEntryBO.setTaioubunruiCd(transObj2Int(mapData.get("A_TAIOUBUNRUI_CD")));
            supportEntryBO.setSisnkaiBkRid(transObj2Long(mapData.get("A_SISNKAI_BK_RID")));
            //v3_2-035 追加行
            //対応分類名称を設定
            supportEntryBO.setTaioubunruiNm((String)mapData.get("A_TAIOUBUNRUI_NM"));
        } else if (HeHuFlgConstants.RESTORATION == hehuFlg) {
            supportEntryBO.setHukuDt(transObj2Tms(mapData.get("A_KHAFU_DT")));
        }
    }
    //CWK2-0118SI3 追加終了

    //CWK2-0176PT2 追加開始
    /**
     * <p>[概 要] 情報区分の取得を行う。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param sisnKaiSoRid 装置資産管理会社
     * @return 情報区分ＣＤ
     * @throws SQLException DB操作失敗時
     */
    private int getJotoKbn(DBConnection conn, long sisnKaiSoRid) throws SQLException {
        if (MHH.isDebug()) {
            MHH.debug("###### 装置資産管理会社の検索処理開始: " + sisnKaiSoRid);
        }

        int johoKbn = NullValueConstants.INT_NULL;
        // SELECT
        SelectClause selClause = new SelectClause();
        WhereClause where = new WhereClause();
        HashMap data = null; // 取得データ
        HintClause hintClauseSel = new HintClause();
        hintClauseSel.setAccessPath("INDEX(E_SISNKAI E_SISNKAI_P)");
        hintClauseSel.setComment(DBUtil.createSelHintComment(CLASS_NAME));

        selClause.clear();
        where.clear();
        // 項目
        selClause.setDistinct(true);

        selClause.column("A_GYK_FLG");

        // 検索条件
        where.longColumn("A_SISNKAI_RID").equal(sisnKaiSoRid);

        // 処理実行
        Iterator it = SimpleSQLExecuter.select(conn, "E_SISNKAI", selClause, where, hintClauseSel).iterator();

        if (it.hasNext()) {
            data = (HashMap)it.next();

            if (MHH.isDebug()) {
                MHH.debug("#####取得レコードあり");
            }
            int gykFlg = transObj2Int(data.get("A_GYK_FLG"));
            if (gykFlg != NullValueConstants.INT_NULL) {
                if (gykFlg == GykFlgConstants.FLAG_ON) {
                    johoKbn = JohoKbnCdConstants.EXBIZ_MONITOR_ON;
                } else if (gykFlg == GykFlgConstants.FLAG_OFF) {
                    johoKbn = JohoKbnCdConstants.BL_MONITOR_ON;
                }
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("#####取得レコードなし");
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("###### 装置資産管理会社の検索処理終了");
        }
        return johoKbn;
    }
    //CWK2-0176PT2 追加終了

    /**
     * <p>[概 要] 対応基本IDで初期表示データを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param taiouId 対応ID
     * @return データBO
     * @throws SQLException DB操作失敗時
     */
    private SupportEntryBO getEntryDataByTaiouId(DBConnection conn,  long taiouId)
            throws SQLException {

        SupportEntryBO rtnData = null;
        // 検索実行
        // シンプルSQLのインスタンスです。
        SelectClause selClause = new SelectClause();
        // シンプルSQLのインスタンスです。
        WhereClause where = new WhereClause();
        // シンプルSQLのインスタンスです。
        OrderByClause ordClause = new OrderByClause();
        // シンプルSQLのインスタンスです。
        HintClause hintClauseSel = new HintClause();
        hintClauseSel.setComment(DBUtil.createSelHintComment(CLASS_NAME));

        // SELECT項目です。
        //selClause.setDistinct(true);
        selClause.column("A_TAIOU_ID");
        selClause.column("A_TAIOU_NO");
        selClause.column("A_JOHOSBT_CD");
        selClause.column("A_JOHOKBN_CD");
        selClause.column("A_TAIOU_JYOUTAI");
        selClause.column("A_TAIOCYU_FLG");
        selClause.column("A_TCARD_UM_FLG");
        selClause.column("A_TAIOU_YUSEN_CD");
        selClause.column("A_JOHOSBT_FLG");
        selClause.column("A_HA_SITEN_CD");
        selClause.column("A_TAIOU_HAKKOU_KNM");
        selClause.column("A_TAIOU_HAKKOU_BNM");
        selClause.column("A_USER_ID");
        selClause.column("A_TAIOU_HAKKOU_NM");
        selClause.column("A_HA_USERKBN_CD");
        selClause.column("A_TAIOU_HAKKOU_MDT");
        selClause.column("A_TAIOU_END_KNM");
        selClause.column("A_TAIOU_END_BNM");
        selClause.column("A_TAIOU_END_NM");
        selClause.column("A_TAIOU_KAN_MDT");
        selClause.column("A_SITEN_CD");
        selClause.column("A_EIGYO_CD");
        selClause.column("A_SC_CD");
        //CWK2-0004MA 追加開始
        selClause.column("A_SITEN_RID");
        selClause.column("A_EIGYO_RID");
        selClause.column("A_SC_RID");
        //CWK2-0004MA 追加終了
        selClause.column("A_BILL_ID");
        selClause.column("A_BILL_TA_NM");
        selClause.column("A_FLOOR_CD");
        selClause.column("A_FLOOR_TA_NM");
        selClause.column("A_TAIOU_SOTISBT_CD");
        selClause.column("A_SOTI_ID");
        selClause.column("A_TAIOU_SOT_NM");
        selClause.column("A_SOT_NM2");
        selClause.column("A_GOKI");
        selClause.column("A_SISNKAI_SOTA_CD");
        selClause.column("A_SISNKAI_TA_NM");
        selClause.column("A_SISNJGSH_CD");
        selClause.column("A_SISNJGSH_NM");
        selClause.column("A_HATU_DT");
        selClause.column("A_HUKU_DT");
        selClause.column("A_KEIHO_ID");
        selClause.column("A_KEIHOU_CD");
        selClause.column("A_KEIHOU_TA_NM");
        selClause.column("A_KEIHOUSBT_CD");
        selClause.column("A_KEIHOUSBT_NM");
        selClause.column("A_KEIHO_SIBT_CD");
        selClause.column("A_KEIHO_SIST_CD");
        selClause.column("A_TAIOUBUNRUI_CD");
        selClause.column("A_TAIOUBUNRUI_NM");
        selClause.column("A_TIDEN_GEIN_CD");
        selClause.column("A_SYUKEI_KBN");
        selClause.column("A_KIJI_400");
        // ビル資産管理会社履歴IDを取得します。
        selClause.column("A_SISNKAI_BK_RID");

        // where句の作成
        where.longColumn("A_TAIOU_ID").equal(taiouId);
        // order句の作成
        ordClause.column("A_TAIOU_ID");

        List result = (List)SimpleSQLExecuter.select(conn, "E_TAIOU", selClause, where, ordClause, hintClauseSel);
        // 取得した結果を返却用メッセージにセットする

        // インスタンス消去
        selClause.clear();
        where.clear();
        ordClause.clear();
        hintClauseSel.clear();
        if (result != null && result.size() > 0) {
            rtnData = setDetailSrchInfo((Map)result.get(0));
        }

        // 取得した結果を返却用メッセージにセットする
        return rtnData;
    }

    /**
     * <p>[概 要] エリア名称情報の取得を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param dataBo データBO
     * @throws SQLException SQL例外
     */
    private void setRidNms(DBConnection conn, SupportEntryBO dataBo)  throws SQLException {

        // ブロック支店履歴ID、県域支店履歴ID検索、サービスセンター履歴ID検索
        //CWK2-0004MA 修正開始
        //String sql = "SELECT " + HINT_SEL
        //        + "A.A_SITEN_RID,A.A_SITEN_NM, "
        //        + "B.A_EIGYO_RID,B.A_EIGYO_NM, "
        //        + "C.A_SC_RID,C.A_SC_NM "
        //        + "FROM E_SITEN A,E_EIGYO B,E_SC C, "
        //        + "(SELECT " + dataBo.getSitenCd() + " As A_SITEN_CD," + dataBo.getEigyoCd()
        //        + " As A_EIGYO_CD ," + dataBo.getScCd() + " As A_SC_CD FROM DUAL) D "
        //        + "WHERE A.A_SITEN_CD(+) = D.A_SITEN_CD "
        //        + "AND B.A_SITEN_CD(+) = D.A_SITEN_CD "
        //        + "AND B.A_EIGYO_CD(+) = D.A_EIGYO_CD "
        //        + "AND C.A_SITEN_CD(+) = D.A_SITEN_CD "
        //        + "AND C.A_EIGYO_CD(+) = D.A_EIGYO_CD "
        //        + "AND C.A_SC_CD(+) = D.A_SC_CD ";
        String sql = "SELECT " + HINT_SEL
                + "A.A_SITEN_RID,A.A_SITEN_NM, "
                + "B.A_EIGYO_RID,B.A_EIGYO_NM, "
                + "C.A_SC_RID,C.A_SC_NM "
                + "FROM E_SITEN A,E_EIGYO B,E_SC C, "
                + "(SELECT "
                    + dataBo.getSitenRid() + " As A_SITEN_RID,"
                    + dataBo.getEigyoRid() + " As A_EIGYO_RID ,"
                    + dataBo.getScRid() + " As A_SC_RID FROM DUAL) D "
                + "WHERE A.A_SITEN_RID(+) = D.A_SITEN_RID "
                + "AND B.A_EIGYO_RID(+) = D.A_EIGYO_RID "
                + "AND C.A_SC_RID(+) = D.A_SC_RID ";
        //CWK2-0004MA 修正終了

        SComDBAccessDAO dao = new SComDBAccessDAO();
        SComDBAccessBO bo = new SComDBAccessBO();
        bo.setSql(sql);
        // 検索処理実行
        dao.select(conn, bo);

        List list = bo.getResultList();
        if (list != null && !list.isEmpty()) {
            Map wkMap = (Map)list.get(0);
            dataBo.setSitenNm((String)wkMap.get("A_SITEN_NM"));
            dataBo.setEigyoNm((String)wkMap.get("A_EIGYO_NM"));
            dataBo.setScNm((String)wkMap.get("A_SC_NM"));
        }
    }

    /**
     * <p>[概 要] 検索結果からデータBOを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param srchDataMap 編集元データ
     * @return 結果BO
     */
    private SupportEntryBO setDetailSrchInfo(Map srchDataMap) {

        SupportEntryBO dataBo = new SupportEntryBO();
        Map wkMap = srchDataMap;
        dataBo.setTaiouId(transObj2Long(wkMap.get("A_TAIOU_ID")));
        dataBo.setTaiouNo((String)wkMap.get("A_TAIOU_NO"));
        dataBo.setJohosbtCd(transObj2Int(wkMap.get("A_JOHOSBT_CD")));
        dataBo.setJohokbnCd(transObj2Int(wkMap.get("A_JOHOKBN_CD")));
        dataBo.setTaiouJyoutai(transObj2Int(wkMap.get("A_TAIOU_JYOUTAI")));
        dataBo.setTaiocyuFlg(transObj2Int(wkMap.get("A_TAIOCYU_FLG")));
        dataBo.setTcardUmFlg(transObj2Int(wkMap.get("A_TCARD_UM_FLG")));
        dataBo.setTaiouYusenCd(transObj2Int(wkMap.get("A_TAIOU_YUSEN_CD")));
        dataBo.setJohosbtFlg(transObj2Int(wkMap.get("A_JOHOSBT_FLG")));
        dataBo.setHaSitenCd(transObj2Int(wkMap.get("A_HA_SITEN_CD")));
        dataBo.setTaiouHakkouKnm((String)wkMap.get("A_TAIOU_HAKKOU_KNM"));
        dataBo.setTaiouHakkouBnm((String)wkMap.get("A_TAIOU_HAKKOU_BNM"));
        dataBo.setUserId((String)wkMap.get("A_USER_ID"));
        dataBo.setTaiouHakkouNm((String)wkMap.get("A_TAIOU_HAKKOU_NM"));
        dataBo.setHaUserkbnCd(transObj2Int(wkMap.get("A_HA_USERKBN_CD")));
        dataBo.setTaiouHakkouMdt(transObj2Tms(wkMap.get("A_TAIOU_HAKKOU_MDT")));
        dataBo.setTaiouEndKnm((String)wkMap.get("A_TAIOU_END_KNM"));
        dataBo.setTaiouEndBnm((String)wkMap.get("A_TAIOU_END_BNM"));
        dataBo.setTaiouEndNm((String)wkMap.get("A_TAIOU_END_NM"));
        dataBo.setTaiouKanMdt(transObj2Tms(wkMap.get("A_TAIOU_KAN_MDT")));
        dataBo.setSitenCd(transObj2Int(wkMap.get("A_SITEN_CD")));
        dataBo.setEigyoCd(transObj2Int(wkMap.get("A_EIGYO_CD")));
        dataBo.setScCd(transObj2Int(wkMap.get("A_SC_CD")));
        //CWK2-0004MA 追加開始
        dataBo.setSitenRid(transObj2Long(wkMap.get("A_SITEN_RID")));
        dataBo.setEigyoRid(transObj2Long(wkMap.get("A_EIGYO_RID")));
        dataBo.setScRid(transObj2Long(wkMap.get("A_SC_RID")));
        //CWK2-0004MA 追加終了
        dataBo.setBillId((String)wkMap.get("A_BILL_ID"));
        dataBo.setBillTaNm((String)wkMap.get("A_BILL_TA_NM"));
        dataBo.setFloorCd(transObj2Int(wkMap.get("A_FLOOR_CD")));
        dataBo.setFloorTaNm((String)wkMap.get("A_FLOOR_TA_NM"));
        dataBo.setTaiouSotiSbtCd(transObj2Int(wkMap.get("A_TAIOU_SOTISBT_CD")));
        dataBo.setSotiId((String)wkMap.get("A_SOTI_ID"));
        dataBo.setTaiouSotNm((String)wkMap.get("A_TAIOU_SOT_NM"));
        dataBo.setSotNm2((String)wkMap.get("A_SOT_NM2"));
        dataBo.setGoki(transObj2Int(wkMap.get("A_GOKI")));
        dataBo.setSisnkaiSotaCd(transObj2Int(wkMap.get("A_SISNKAI_SOTA_CD")));
        dataBo.setSisnkaiTaNm((String)wkMap.get("A_SISNKAI_TA_NM"));
        dataBo.setSisnjgshCd(transObj2Int(wkMap.get("A_SISNJGSH_CD")));
        dataBo.setSisnjgshNm((String)wkMap.get("A_SISNJGSH_NM"));
        dataBo.setHatuDt(transObj2Tms(wkMap.get("A_HATU_DT")));
        dataBo.setHukuDt(transObj2Tms(wkMap.get("A_HUKU_DT")));
        dataBo.setKeihoId(transObj2Long(wkMap.get("A_KEIHO_ID")));
        dataBo.setKeihouCd(transObj2Int(wkMap.get("A_KEIHOU_CD")));
        dataBo.setKeihouTaNm((String)wkMap.get("A_KEIHOU_TA_NM"));
        dataBo.setKeihousbtCd(transObj2Int(wkMap.get("A_KEIHOUSBT_CD")));
        dataBo.setKeihousbtNm((String)wkMap.get("A_KEIHOUSBT_NM"));
        dataBo.setKeihoSibtCd(transObj2Int(wkMap.get("A_KEIHO_SIBT_CD")));
        dataBo.setKeihoSistCd(transObj2Int(wkMap.get("A_KEIHO_SIST_CD")));
        dataBo.setTaioubunruiCd(transObj2Int(wkMap.get("A_TAIOUBUNRUI_CD")));
        dataBo.setTaioubunruiNm((String)wkMap.get("A_TAIOUBUNRUI_NM"));
        dataBo.setTidenGeinCd(transObj2Int(wkMap.get("A_TIDEN_GEIN_CD")));
        dataBo.setSyukeiKbn((String)wkMap.get("A_SYUKEI_KBN"));
        dataBo.setKiji400((String)wkMap.get("A_KIJI_400"));
        // ビル資産管理会社履歴IDを取得します。
        dataBo.setSisnkaiBkRid(transObj2Long(wkMap.get("A_SISNKAI_BK_RID")));

        return dataBo;
    }
    /**
     * <p>[概 要] 検索結果からデータBOを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param srchDataMap 編集元データ
     * @param basicBo 対応基本情報
     * @return 結果BO
     */
    private SupportEntryBO setHistoryDetailSrchInfo(Map srchDataMap, SupportEntryBO basicBo) {

        SupportEntryBO dataBo = new SupportEntryBO();
        Map wkMap = srchDataMap;
        if (basicBo != null) {
            dataBo = basicBo;
        }

        // 対応履歴の項目（基本情報あれば、上書きします）
        dataBo.setTaiouId(transObj2Long(wkMap.get("A_TAIOU_ID")));
        dataBo.setTaiouNo((String)wkMap.get("A_TAIOU_NO"));
        dataBo.setHaSitenCd(transObj2Int(wkMap.get("A_HA_SITEN_CD")));
        dataBo.setUserId((String)wkMap.get("A_USER_ID"));

        // 以下の項目は対応履歴ですべてNULLだった場合、対応基本から取得する
        if (wkMap.get("A_SITEN_CD") != null
                || wkMap.get("A_EIGYO_CD") != null
                || wkMap.get("A_SC_CD") != null
                || (wkMap.get("A_BILL_ID") != null
                    && !"".equals(wkMap.get("A_BILL_ID").toString().trim()))
                || wkMap.get("A_BILL_TA_NM") != null
                || wkMap.get("A_FLOOR_CD") != null
                || wkMap.get("A_FLOOR_TA_NM") != null
                || wkMap.get("A_TAIOU_SOTISBT_CD") != null
                || (wkMap.get("A_SOTI_ID") != null
                    && !"".equals(wkMap.get("A_SOTI_ID").toString().trim()))
                || wkMap.get("A_TAIOU_SOT_NM") != null
                || wkMap.get("A_SOT_NM2") != null
                || wkMap.get("A_GOKI") != null) {
                    dataBo.setSitenCd(transObj2Int(wkMap.get("A_SITEN_CD")));
                    dataBo.setEigyoCd(transObj2Int(wkMap.get("A_EIGYO_CD")));
                    dataBo.setScCd(transObj2Int(wkMap.get("A_SC_CD")));
                    //CWK2-0004MA 追加開始
                    dataBo.setSitenRid(transObj2Long(wkMap.get("A_SITEN_RID")));
                    dataBo.setEigyoRid(transObj2Long(wkMap.get("A_EIGYO_RID")));
                    dataBo.setScRid(transObj2Long(wkMap.get("A_SC_RID")));
                    //CWK2-0004MA 追加終了
                    dataBo.setBillId((String)wkMap.get("A_BILL_ID"));
                    dataBo.setBillTaNm((String)wkMap.get("A_BILL_TA_NM"));
                    dataBo.setFloorCd(transObj2Int(wkMap.get("A_FLOOR_CD")));
                    dataBo.setFloorTaNm((String)wkMap.get("A_FLOOR_TA_NM"));
                    //CWK2-0004MA 修正開始
                    //dataBo.setSitenCd(transObj2Int(wkMap.get("A_TAIOU_SOTISBT_CD")));
                    dataBo.setTaiouSotiSbtCd(transObj2Int(wkMap.get("A_TAIOU_SOTISBT_CD")));
                    //CWK2-0004MA 修正終了
                    dataBo.setSotiId((String)wkMap.get("A_SOTI_ID"));
                    dataBo.setTaiouSotNm((String)wkMap.get("A_TAIOU_SOT_NM"));
                    dataBo.setSotNm2((String)wkMap.get("A_SOT_NM2"));
                    dataBo.setGoki(transObj2Int(wkMap.get("A_GOKI")));
        } else {
            dataBo.setSitenCd(transObj2Int(wkMap.get("B_SITEN_CD")));
            dataBo.setEigyoCd(transObj2Int(wkMap.get("B_EIGYO_CD")));
            dataBo.setScCd(transObj2Int(wkMap.get("B_SC_CD")));
            //CWK2-0004MA 追加開始
            dataBo.setSitenRid(transObj2Long(wkMap.get("B_SITEN_RID")));
            dataBo.setEigyoRid(transObj2Long(wkMap.get("B_EIGYO_RID")));
            dataBo.setScRid(transObj2Long(wkMap.get("B_SC_RID")));
            //CWK2-0004MA 追加終了
            dataBo.setBillId((String)wkMap.get("B_BILL_ID"));
            dataBo.setBillTaNm((String)wkMap.get("B_BILL_TA_NM"));
            dataBo.setFloorCd(transObj2Int(wkMap.get("B_FLOOR_CD")));
            dataBo.setFloorTaNm((String)wkMap.get("B_FLOOR_TA_NM"));
            //CWK2-0004MA 修正開始
            //dataBo.setSitenCd(transObj2Int(wkMap.get("B_TAIOU_SOTISBT_CD")));
            dataBo.setTaiouSotiSbtCd(transObj2Int(wkMap.get("B_TAIOU_SOTISBT_CD")));
            //CWK2-0004MA 修正終了
            dataBo.setSotiId((String)wkMap.get("B_SOTI_ID"));
            dataBo.setTaiouSotNm((String)wkMap.get("B_TAIOU_SOT_NM"));
            dataBo.setSotNm2((String)wkMap.get("B_SOT_NM2"));
            dataBo.setGoki(transObj2Int(wkMap.get("B_GOKI")));
        }

        dataBo.setSisnkaiSotaCd(transObj2Int(wkMap.get("A_SISNKAI_SOTA_CD")));
        dataBo.setSisnkaiTaNm((String)wkMap.get("A_SISNKAI_TA_NM"));
        dataBo.setSisnjgshCd(transObj2Int(wkMap.get("A_SISNJGSH_CD")));
        dataBo.setSisnjgshNm((String)wkMap.get("A_SISNJGSH_NM"));
        dataBo.setKeihouCd(transObj2Int(wkMap.get("A_KEIHOU_CD")));
        dataBo.setKeihouTaNm((String)wkMap.get("A_KEIHOU_TA_NM"));
        dataBo.setKeihousbtCd(transObj2Int(wkMap.get("A_KEIHOUSBT_CD")));
        dataBo.setKeihoSibtCd(transObj2Int(wkMap.get("A_KEIHO_SIBT_CD")));
        dataBo.setKeihoSistCd(transObj2Int(wkMap.get("A_KEIHO_SIST_CD")));
        dataBo.setTaioubunruiCd(transObj2Int(wkMap.get("A_TAIOUBUNRUI_CD")));

        // 対応履歴の専有項目
        dataBo.setTaiouRid(transObj2Long(wkMap.get("A_TAIOU_RID")));
        dataBo.setTaiouMdt(transObj2Tms(wkMap.get("A_TAIOU_MDT")));
        dataBo.setTaiouKbn(transObj2Int(wkMap.get("A_TAIOU_KBN")));
        dataBo.setTaiouNaiyo((String)wkMap.get("A_TAIOU_NAIYO"));
        dataBo.setRenrakusCd(transObj2Int(wkMap.get("A_RENRAKUS_CD")));
        dataBo.setRenrakuDom(transObj2Int(wkMap.get("A_RENRAKU_DOM")));
        dataBo.setRenrakuKeka(transObj2Int(wkMap.get("A_RENRAKU_KEKA")));
        dataBo.setJisya((String)wkMap.get("A_JISYA"));
        dataBo.setJibmn((String)wkMap.get("A_JIBMN"));
        dataBo.setTaiouNm((String)wkMap.get("A_TAIOU_NM"));
        dataBo.setAudiCompNm((String)wkMap.get("A_AUDI_COMP_NM"));
        dataBo.setAudiBumnNm((String)wkMap.get("A_AUDI_BUMN_NM"));
        dataBo.setAudiTaioTaNm((String)wkMap.get("A_AUDI_TAIO_TA_NM"));
        dataBo.setAudiTel((String)wkMap.get("A_AUDI_TEL"));
        dataBo.setHeHuFlg(transObj2Int(wkMap.get("A_HE_HU_FLG")));
        // CWII-1655 SI 修正行
        // dataBo.setRenHaisnSId(transObj2Int(wkMap.get("A_REN_HAISN_S_ID")));
        dataBo.setRenHaisnSId(transObj2Long(wkMap.get("A_REN_HAISN_S_ID")));
        dataBo.setNgYouin((String)wkMap.get("A_NG_YOUIN"));
        return dataBo;
    }

    //CWK2-0118SI3 削除開始
    ///**
    // * <p>[概 要] 検索結果からデータBOを作成します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <p>[履 歴] CWK2-0118SI3対応のため削除</p>
    // * @param srchDataList 編集元データ
    // * @return 結果BO
    // */
    //private SupportEntryBO setDetailByKeihoId(List srchDataList) {
    //
    //    SupportEntryBO dataBo = null;
    //    if (srchDataList != null && srchDataList.size() > 0) {
    //        dataBo = new SupportEntryBO();
    //        boolean isExistFlg = false;
    //        for (int i = 0; i < srchDataList.size(); i++) {
    //            Map wkMap = (Map) srchDataList.get(i);
    //
    //            // 発生・復旧フラグで発生・復旧日時を判定します。
    //            int hehuFlg = transObj2Int(wkMap.get("A_HE_HU_FLG"));
    //            if (!isExistFlg && hehuFlg == HeHuFlgConstants.GENERATING) {
    //                dataBo.setHatuDt(transObj2Tms(wkMap.get("A_KHAFU_DT")));
    //                dataBo.setHeHuFlg(hehuFlg);
    //                // 対応中フラグ
    //                dataBo.setTaiocyuFlg(transObj2Int(wkMap.get("A_TAIOCYU_FLG")));
    //                dataBo.setSitenCd(transObj2Int(wkMap.get("A_SITEN_CD")));
    //                dataBo.setEigyoCd(transObj2Int(wkMap.get("A_EIGYO_CD")));
    //                dataBo.setScCd(transObj2Int(wkMap.get("A_SC_CD")));
    //                dataBo.setBillId((String)wkMap.get("A_BILL_ID"));
    //                dataBo.setFloorCd(transObj2Int(wkMap.get("A_FLOOR_CD")));
    //                dataBo.setFloorTaNm((String)wkMap.get("A_FLOOR_NM"));
    //                dataBo.setSotiId((String)wkMap.get("A_SOTI_ID"));
    //                dataBo.setSisnkaiSotaCd(transObj2Int(wkMap.get("A_SISNKAI_SO_CD")));
    //                dataBo.setSisnjgshCd(transObj2Int(wkMap.get("A_SISNJGSH_CD")));
    //                dataBo.setKeihoId(transObj2Long(wkMap.get("A_KEIHO_ID")));
    //                dataBo.setKeihouCd(transObj2Int(wkMap.get("A_KEIHOU_CD")));
    //                dataBo.setKeihouTaNm((String)wkMap.get("A_KEIHOU_NM"));
    //                dataBo.setKeihousbtCd(transObj2Int(wkMap.get("A_KEIHOUSBT_CD")));
    //                dataBo.setKeihoSibtCd(transObj2Int(wkMap.get("A_KEIHO_SIBT_CD")));
    //                dataBo.setKeihoSistCd(transObj2Int(wkMap.get("A_KEIHO_SIST_CD")));
    //                dataBo.setTaioubunruiCd(transObj2Int(wkMap.get("A_TAIOUBUNRUI_CD")));
    //                // ビル資産管理会社履歴IDを取得します。
    //                dataBo.setSisnkaiBkRid(transObj2Long(wkMap.get("A_SISNKAI_BK_RID")));
    //
    //                isExistFlg = true;
    //            } else if (hehuFlg == HeHuFlgConstants.RESTORATION) {
    //                dataBo.setHukuDt(transObj2Tms(wkMap.get("A_KHAFU_DT")));
    //            }
    //        }
    //        if (!isExistFlg) {
    //            dataBo = null;
    //        }
    //    }
    //
    //    return dataBo;
    //}
    //CWK2-0118SI3 削除終了

    /**
     * <p>[概 要] 対応履歴IDで初期表示データを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param basicBo 対応基本情報
     * @param taiouRId 対応履歴ID
     * @return データBO
     * @throws SQLException DB操作失敗時
     */
    private SupportEntryBO getEntryDataByTaiouRId(DBConnection conn,  SupportEntryBO basicBo, long taiouRId)
            throws SQLException {

        SupportEntryBO rtnData = null;

        // SELECT項目です。
        String sql = "SELECT "  + HINT_SEL
         + "A.A_TAIOU_ID, "
         + "A.A_HA_SITEN_CD, "
         + "A.A_USER_ID, "
         + "A.A_SITEN_CD, "
         + "A.A_EIGYO_CD, "
         + "A.A_SC_CD, "
         //CWK2-0004MA 追加開始
         + "A.A_SITEN_RID, "
         + "A.A_EIGYO_RID, "
         + "A.A_SC_RID, "
         //CWK2-0004MA 追加終了
         + "A.A_BILL_ID, "
         + "A.A_BILL_TA_NM, "
         + "A.A_FLOOR_CD, "
         + "A.A_FLOOR_TA_NM, "
         + "A.A_SOTI_ID, "
         + "A.A_TAIOU_SOT_NM, "
         + "A.A_SOT_NM2, "
         + "A.A_GOKI, "
         + "A.A_SISNKAI_SOTA_CD, "
         + "A.A_SISNKAI_TA_NM, "
         + "A.A_SISNJGSH_CD, "
         + "A.A_SISNJGSH_NM, "
         + "A.A_KEIHOU_CD, "
         + "A.A_KEIHOU_TA_NM, "
         + "A.A_KEIHOUSBT_CD, "
         + "A.A_KEIHO_SIBT_CD, "
         + "A.A_KEIHO_SIST_CD, "
         + "A.A_TAIOUBUNRUI_CD, "
         + "A.A_TAIOU_RID, "
         + "A.A_TAIOU_MDT, "
         + "A.A_TAIOU_KBN, "
         + "A.A_TAIOU_NAIYO, "
         + "A.A_RENRAKUS_CD, "
         + "A.A_RENRAKU_DOM, "
         + "A.A_RENRAKU_KEKA, "
         + "A.A_JISYA, "
         + "A.A_JIBMN, "
         + "A.A_TAIOU_NM, "
         + "A.A_AUDI_COMP_NM, "
         + "A.A_AUDI_BUMN_NM, "
         + "A.A_AUDI_TAIO_TA_NM, "
         + "A.A_AUDI_TEL, "
         + "A.A_HE_HU_FLG, "
         + "A.A_REN_HAISN_S_ID, "
         + "A.A_NG_YOUIN, "
         + "A.A_TAIOU_SOTISBT_CD, "
         + "B.A_TAIOU_NO, "
         + "B.A_SITEN_CD  B_SITEN_CD, "
         + "B.A_EIGYO_CD  B_EIGYO_CD, "
         + "B.A_SC_CD  B_SC_CD, "
         //CWK2-0004MA 追加開始
         + "B.A_SITEN_RID B_SITEN_RID, "
         + "B.A_EIGYO_RID B_EIGYO_RID, "
         + "B.A_SC_RID B_SC_RID, "
         //CWK2-0004MA 追加終了
         + "B.A_BILL_ID  B_BILL_ID, "
         + "B.A_BILL_TA_NM  B_BILL_TA_NM, "
         + "B.A_FLOOR_CD  B_FLOOR_CD, "
         + "B.A_FLOOR_TA_NM  B_FLOOR_TA_NM, "
         + "B.A_TAIOU_SOTISBT_CD  B_TAIOU_SOTISBT_CD, "
         + "B.A_SOTI_ID  B_SOTI_ID, "
         + "B.A_TAIOU_SOT_NM  B_TAIOU_SOT_NM, "
         + "B.A_SOT_NM2  B_SOT_NM2, "
         + "B.A_GOKI  B_GOKI "
         + " FROM E_TAIOUR A, E_TAIOU B "
         + " WHERE A.A_TAIOU_RID = " + taiouRId + " "
         + " AND A.A_TAIOU_ID = B.A_TAIOU_ID ";
        SComDBAccessDAO dao = new SComDBAccessDAO();
        SComDBAccessBO bo = new SComDBAccessBO();
        bo.setSql(sql);

        // 検索処理実行
        dao.select_event(conn, bo);
        List result = bo.getResultList();
        if (result != null && result.size() > 0) {
            rtnData = setHistoryDetailSrchInfo((Map)result.get(0), basicBo);
            rtnData.setTempFileNum(getRelationFlieNum(conn, taiouRId));
        }
        // 取得した結果を返却用メッセージにセットする
        return rtnData;
    }

    /**
     * <p>[概 要] 関連ファイル数を返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param taiouRId 対応履歴ID
     * @return 関連ファイル数
     * @throws SQLException DB操作失敗時
     */
    private int getRelationFlieNum(DBConnection conn, long taiouRId) throws SQLException {

        int rtn = 0;
        // シンプルSQLのインスタンスです。
        SelectClause selClause = new SelectClause();

        // シンプルSQLのインスタンスです。
        WhereClause where = new WhereClause();

        // シンプルSQLのインスタンスです。
        OrderByClause ordClause = new OrderByClause();

        // シンプルSQLのインスタンスです。
        HintClause hintClauseSel = new HintClause();

        // SELECT項目です。
        selClause.setDistinct(true);
        selClause.column("A_TAIOU_TENP_RID");
        where.longColumn("A_TAIOU_RID").equal(taiouRId);
        ordClause.column("A_TAIOU_TENP_RID");
        List result = (List)SimpleSQLExecuter.select(conn, "E_TAIO_TENP", selClause, where, ordClause, hintClauseSel);
        // インスタンス消去
        selClause.clear();
        where.clear();
        ordClause.clear();
        hintClauseSel.clear();
        if (result != null && result.size() > 0) {
            rtn = result.size();
        }
        return rtn;
    }

    /**
     * <p>[概 要] データBOで画面コンボボックスの検索タイプを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataBO データBO
     * @param functionId 機能ID
     * @return 検索タイプ
     */
    private String getSrchTypeByDataBO(SupportEntryBO dataBO, String functionId) {

        // 検索フラグ
        String[] srchFlg = {"", "", "", "", "", "", "", ""};
        String srchType = "";
        for (int i = 0; i < srchFlg.length; i++) {
            srchFlg[i] = SupportEntryReqBO.SEARCH_TYPE_OFF;
        }

        // ブロック支店検索
        srchFlg[0] = SupportEntryReqBO.SEARCH_TYPE_ON;
        int wkInt = NullValueConstants.INT_NULL;
        if (dataBO != null) {
            if (!functionId.equals(BLEXBIZ_CHG_ON_FUCTION_ID)) {
                wkInt = dataBO.getSitenCd();
                if (wkInt != NullValueConstants.INT_NULL) {
                    srchFlg[1] = SupportEntryReqBO.SEARCH_TYPE_ON;
                }
                wkInt = dataBO.getEigyoCd();
                if (wkInt != NullValueConstants.INT_NULL) {
                    srchFlg[2] = SupportEntryReqBO.SEARCH_TYPE_ON;
                }
                wkInt = dataBO.getScCd();
                if (wkInt != NullValueConstants.INT_NULL) {
                    srchFlg[3] = SupportEntryReqBO.SEARCH_TYPE_ON;
                }
            }

            // 機能IDを取得します。
            if (functionId.equals(BLEXBIZ_REG_ON_FUCTION_ID)) {
                String wkStr = dataBO.getBillId();
                // BL業拡対象（登録）の場合、フロアを検索します。
                if (wkStr != null && wkStr.trim().length() > 0) {
                    srchFlg[4] = SupportEntryReqBO.SEARCH_TYPE_ON;
                }

                // BL業拡対象（登録・変更）の場合、設備を検索します。
                wkInt = dataBO.getFloorCd();
                if (wkInt != NullValueConstants.INT_NULL) {
                    srchFlg[5] = SupportEntryReqBO.SEARCH_TYPE_ON;
                }
                // 設備が存在、資産管理会社が存在しない場合
                wkStr = dataBO.getSotiId();
                wkInt = dataBO.getSisnkaiSotaCd();
                if (wkStr != null && wkStr.length() > 0
                        && wkInt == NullValueConstants.INT_NULL) {
                    // 資産会社を検索します。
                    srchFlg[6] = SupportEntryReqBO.SEARCH_TYPE_ON;
                }
            }

            // 資産管理事務所
            wkInt = dataBO.getSisnkaiSotaCd();
            if (wkInt != NullValueConstants.INT_NULL) {
                srchFlg[7] = SupportEntryReqBO.SEARCH_TYPE_ON;
            }
        }

        // 検索タイプを生成します。
        for (int j = 0; j < srchFlg.length; j++) {
            srchType = srchType + srchFlg[j];
        }
        return srchType;
    }

    //CWK2-0176PT2 削除開始
    ///**
    // * <p>[概 要] 装置IDから装置種別を取得します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param sotiId 装置ID
    // * @param sotiList 装置情報リスト
    // * @return 編集済みデータ
    // */
    //private String getSotiIdAndTaiouKind(String sotiId, List sotiList) {
    //
    //    String rtnStr = null;
    //    for (int i = 0; i < sotiList.size(); i++) {
    //        Map wkMap = (Map)sotiList.get(i);
    //        String view = (String)wkMap.get("A_SOTI_ID");
    //        if (view != null && view.trim().length() > 0) {
    //            view = view.trim();
    //            if (view.substring(1).equals(sotiId.trim())) {
    //                rtnStr = view;
    //                break;
    //            }
    //        }
    //    }
    //    return rtnStr;
    //}
    //CWK2-0176PT2 削除終了

    /**
     * <p>[概 要] Objectからintへ変換する関数です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param obj 編集元データ
     * @return 編集済みデータ
     */
    private int transObj2Int(Object obj) {
        int rtnInt = NullValueConstants.INT_NULL;
        if (obj != null) {
            rtnInt = Integer.parseInt(obj.toString());
        }
        return rtnInt;
    }

    /**
     * <p>[概 要] Objectからlongへ変換する関数です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param obj 編集元データ
     * @return 編集済みデータ
     */
    private long transObj2Long(Object obj) {
        long rtnLong = NullValueConstants.LONG_NULL;
        if (obj != null) {
            rtnLong = Long.parseLong(obj.toString());
        }
        return rtnLong;
    }

    /**
     * <p>[概 要] ObjectからTimestampへ変換する関数です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param obj 編集元データ
     * @return 編集済みデータ
     */
    private Timestamp transObj2Tms(Object obj) {
        return (obj == null) ? null : (new Timestamp(((java.util.Date) obj)
                .getTime()));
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
//        //CWK2-0028MA 追加開始
//        if (e != null && e instanceof EscapeBusinessComponentException) {
//            return;
//        }
//        //CWK2-0028MA 追加終了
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

    //CWK2-0176PT2 削除開始
    ///**
    // * <p>[概 要] ログを出力します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param context 共有オブジェクト格納オブジェクト
    // * @param logLevel ログレベル
    // * @param msgId ログ出力メッセージID
    // * @param msgValues ログ出力編集パラメータ
    // */
    //private void writeLog(BusinessComponentContext context, int logLevel, String msgId, Object[] msgValues) {
    //    AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
    //    AbstractLogHelper logHelper = null;
    //    if (logLevel == MessageHandler.FATAL) {
    //        logHelper = new FatalErrorLogHelper();
    //    } else if (logLevel == MessageHandler.ERROR) {
    //        logHelper = new ErrorLogHelper();
    //    } else if (logLevel == MessageHandler.WARNING) {
    //        logHelper = new WarningLogHelper();
    //    } else if (logLevel == MessageHandler.INFO) {
    //        logHelper = new InformationLogHelper();
    //    } else {
    //        return;
    //    }
    //    logHelper.setExecutorName(FUNCTION_NAME);
    //    logHelper.setUserId(req.getUserId());
    //    logHelper.setMessageId(msgId);
    //    if (msgValues != null) {
    //        logHelper.setMessageValues(msgValues);
    //    }
    //    logHelper.writeLog();
    //}
    //CWK2-0176PT2 削除終了

    //CWK2-0176PT2 削除開始
    ///**
    // * <p>[概 要] ログを出力します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param context 共有オブジェクト格納オブジェクト
    // * @param logLevel ログレベル
    // * @param msgId ログ出力メッセージID
    // */
    //private void writeLog(BusinessComponentContext context, int logLevel, String msgId) {
    //    writeLog(context, logLevel, msgId, null);
    //}
    //CWK2-0176PT2 削除終了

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
 * $Log: SComSupportEntryInitBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

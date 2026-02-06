package jp.co.ntt_f.ops.operation.bizcomponent.support.supportcontact.common;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.monitorcooperdat.SComEquipDataBC;
import jp.co.ntt_f.ops.common.bizcomponent.monitorcooperdat.SComEquipDataBO;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComSupportBasicEntryBC;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComWarningHistoryBC;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComWarningHistoryBO;
import jp.co.ntt_f.ops.common.constants.JohoKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.JohosbtCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OpcHyoujiFlgConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.SupportInfoReqSbtCdConstants;
import jp.co.ntt_f.ops.message.cs.support.common.SComSupportBasicEntryBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 対応基本情報の登録（警報ＩＤ契機）を行うビジネスコンポーネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/11 CWK2-0145 SI4 新規作成。
 *            2006/09/19 CWK2-0170MA 対応。
 *            2007/04/10 CW22-0253SI 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/05/11 辻本 雅章 CWK2-0145 SI4 対応により新規作成
 * @author 2006/09/19 武正 貴嗣 CWK2-0170 MA 対応
 * @author 2007/04/10 松島 寿   CW22-0253SI  対応
 */
public class SupportBasicEntryFromKeihoBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportBasicEntryFromKeihoBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "対応基本情報登録（警報ＩＤ契機）ビジネスコンポーネントクラス";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "SupportBasicEntryFromKeihoBC";

    /**
     * 開始ログのメッセージ ID です。
     */
    private static final String START_MESSAGE = "LZ00106";

    /**
     * 終了ログのメッセージ ID です。
     */
    private static final String END_MESSAGE = "LZ00107";

//    /**
//     * システム異常ログのメッセージ ID です。
//     */
//    private static final String SYSTEM_ERROR = "LZ00104";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SELECT = DBUtil.createSelHintComment("SupportBasicEntryFromKeihoBC");

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SupportBasicEntryFromKeihoBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SupportBasicEntryFromKeihoBC(BusinessComponentContext context) {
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

        // 開始ログ
        writeLog(context, START_MESSAGE);

        // 登録リクエスト情報
        SupportBasicEntryFromKeihoReqBO req
                = (SupportBasicEntryFromKeihoReqBO) context.get(
                        SupportBasicEntryFromKeihoReqBO.CONTEXT_KEY);

        // レスポンス情報
        SupportBasicEntryFromKeihoResBO res = null;

        // 警報履歴検索処理（キー：警報ID）
        SComWarningHistoryBO wHistoryRes = searchWarningHistory(context, req);

        // 警報履歴検索処理が異常終了でないかを判定する。
        if (wHistoryRes != null
                && !ProcessResultConstants.ERROR.equals(wHistoryRes.getProcessResult())) {

            // 異常でない場合処理を続行する。
            // ○正常フロー
            try {
                // 対応基本登録処理のパラメータを設定する。
                SComSupportBasicEntryBO basicEntBO
                        = getSComSupportBasicEntry(req, wHistoryRes, context);

                context.put(ICsMessage.REQUEST_MESSAGE_KEY, basicEntBO);
                // (共通クラス）対応基本追加処理。
                SComSupportBasicEntryBC scomsbeBc = new SComSupportBasicEntryBC(context);
                scomsbeBc.action();
                // 共通クラスからの返却値を取得します。
                SComSupportBasicEntryBO scomSEResBo
                        = (SComSupportBasicEntryBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

                // 対応IDをレスポンスに設定します。
                // レスポンスBOを設定します。
                res = new SupportBasicEntryFromKeihoResBO(req);
                res.setProcessResult(ProcessResultConstants.NORMAL);
                res.setTaiouId(scomSEResBo.getTaiouId());

            } catch (SQLException e) {
                if (MHH.isDebug()) {
                    MHH.debug("対応基本追加、対応履歴処理用のリクエストＢＯ生成時にエラーが発生しました（対応登録失敗）。");
                }
                // 対応IDをレスポンスに設定します。
                // レスポンスBOを設定します。
                res = new SupportBasicEntryFromKeihoResBO(req);
                res.setProcessResult(ProcessResultConstants.ERROR);
                res.setTaiouId(NullValueConstants.LONG_NULL);
            }
        } else {
            // 異常終了の場合
            res = new SupportBasicEntryFromKeihoResBO(wHistoryRes);
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);

            // SComWarningHistoryBC でエラーハンドリングは行っている。
            throw new EscapeBusinessComponentException();
        }

        // コンテキスト設定（レスポンス）
        context.put(SupportBasicEntryFromKeihoResBO.CONTEXT_KEY, res);

        // 終了ログ
        writeLog(context, END_MESSAGE);
    }

    /**
     * <p>[概 要] 警報履歴検索処理を行います。</p>
     * <p>[詳 細] 警報ＩＤをキーにして、対応基本登録を行うために警報履歴検索処理を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト情報
     * @param req 対応基本情報の登録ＢＯ
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @return 警報履歴情報取得情報
     */
    private SComWarningHistoryBO searchWarningHistory(
            BusinessComponentContext context,
            SupportBasicEntryFromKeihoReqBO req)
                throws BusinessComponentException,
                        EscapeBusinessComponentException {
        // リクエスト情報（警報ＩＤ）
        //CWK2-0170MA 修正開始
        //SComWarningHistoryBO wHistoryReq = new SComWarningHistoryBO();
        SComWarningHistoryBO wHistoryReq = new SComWarningHistoryBO(req);
        //CWK2-0170MA 修正終了
        wHistoryReq.setKeihoId(req.getKeihoId());

        context.put(ICsMessage.REQUEST_MESSAGE_KEY, wHistoryReq);

        // ＢＣ実行
        SComWarningHistoryBC wHistory = new SComWarningHistoryBC(context);
        wHistory.action();

        // 警報履歴検索結果
        SComWarningHistoryBO wHistoryRes
                = (SComWarningHistoryBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
        return wHistoryRes;
    }

    /**
     * <p>[概 要] 対応基本追加、対応履歴処理用のリクエストＢＯを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req リクエストＢＯ
     * @param res 警報履歴レスポンスＢＯ
     * @param context 共有オブジェクト格納オブジェクト
     * @return 対応基本追加、対応履歴処理用のリクエストＢＯ
     * @throws SQLException ＤＢエラー
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    public SComSupportBasicEntryBO getSComSupportBasicEntry(
            SupportBasicEntryFromKeihoReqBO req,
            SComWarningHistoryBO res,
            BusinessComponentContext context)
                throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        // コネクションの取得
        DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

        // SComContactEntryReqBOのインスタンスを生成します。
        SComSupportBasicEntryBO basicEntBO = new SComSupportBasicEntryBO(req);

        // 自社名称を設定します。
        basicEntBO.setJisya(req.getJisya());
        // 自部門名称を設定します。
        basicEntBO.setJiBmn(req.getJiBmn());
        // 対応者名称を設定します。
        basicEntBO.setTaiouNm(req.getTaiouNm());

        // ユーザ(ブロックCD)を設定します。
        basicEntBO.setHaSitenCd(req.getHaSitenCd());
        // 発行者ユーザ区分コードを設定します。
        basicEntBO.setHaUserKbnCd(req.getHaUserKbnCd());

        // 対応情報要求種別CDを設定します。
        basicEntBO.setReqSbtCd(SupportInfoReqSbtCdConstants.INSERT);
        // 共通クラスの呼び出し元を設定します。
        // CW22-0253SI 変更行
        //basicEntBO.setCallOrigin(SComSupportBasicEntryBO.CALL_ORIGIN_SYSTEM);
        basicEntBO.setCallOrigin(SComSupportBasicEntryBO.CALL_ORIGIN_EVENT);
        // CW22-0253SI 追加行
        // 対応発行者を設定します。
        basicEntBO.setTaiouHakkouNm(req.getPersonalUserName());
        // ユーザIDを設定します。
        basicEntBO.setUserId(req.getUserId());
        // ユーザ区分を設定します。
        basicEntBO.setUserKbn(req.getUserKbnCd());
        // 情報区分CDを設定します。
        basicEntBO.setJohokbnCd(JohoKbnCdConstants.BL_MONITOR_ON);
        // 情報種別CDを設定します。
        basicEntBO.setJohosbtCd(JohosbtCdConstants.ALARM);
        // 対応優先度はＡＰＩにて判定する。
        // ブロック支店CDを設定します。
        basicEntBO.setSitenCd(res.getSitenCd());
        // 県域支店CDを設定します。
        basicEntBO.setEigyoCd(res.getEigyoCd());
        // サービスセンタCDを設定します。
        basicEntBO.setScCd(res.getScCd());
        // ビルIDを設定します。
        basicEntBO.setBillId(res.getBillId());
        // ビル名称を設定します。
        basicEntBO.setBillNm(getBillNm(res.getBillRid(), conn));
        // 設置フロアCDを設定します。
        basicEntBO.setFloorCd(res.getFloorCd());
        // 設置フロア名称を設定します。
        basicEntBO.setFloorNm(res.getFloorNm());
        // 監視装置IDを設定します。
        basicEntBO.setSotiId(res.getSotiId());
        // 装置情報を取得します。
        SComEquipDataBO sotiInfo = getSotiInfo(res, conn, context);
        if (sotiInfo.getResult().size() > 0) {
            // 対応装置名称（共有）を設定します。
            if (sotiInfo.getSotNm1(0) != null) {
                basicEntBO.setTaiouSotNm(sotiInfo.getSotNm1(0));
            }
            // 対応装置名称（個別）を設定します。
            if (sotiInfo.getSotNm2(0) != null) {
                basicEntBO.setSotNm2(sotiInfo.getSotNm2(0));
            }
            // 号器を設定します。
            if (sotiInfo.getGoki(0) != NullValueConstants.INT_NULL) {
                basicEntBO.setGoki(sotiInfo.getGoki(0));
            }
        }
        // 警報IDを設定します。
        basicEntBO.setKeihoId(res.getKeihoId());
        // 警報種別CDを設定します。
        basicEntBO.setKeihousbtCd(res.getKeihousbtCd());
        // 警報識別CDを設定します。
        basicEntBO.setKeihoSibtCd(res.getKeihoSibtCd());
        // 警報識別詳細CDを設定します。
        basicEntBO.setKeihoSistCd(res.getKeihoSistCd());
        // 警報内容CDを設定します。
        basicEntBO.setKeihouCd(res.getKeihouCd());
        // 警報内容名称を設定します。
        basicEntBO.setKeihouNm(res.getKeihouNm());
        // 対応分類CDを設定します。
        basicEntBO.setTaioubunruiCd(res.getTaioubunruiCd());
        // 資産管理会社CDを設定します。
        basicEntBO.setSisnkaiSoCd(res.getSisnkaiSoCd());
        // 資産管理事業所CDを設定します。
        basicEntBO.setSisnjgshCd(res.getSisnjgshCd());
        // 資産管理事業所名称を設定します。
        basicEntBO.setSisnjgshNm(getSisnjgshNm(res.getSisnjgshRid(), conn));
        // 発生日時を設定します。
        basicEntBO.setHatuDt(res.getKhafuDt());
        // 警報日時種別を設定します。
        basicEntBO.setKeihodtSbt(res.getKeihodtSbt());
        // ブロック支店履歴IDを設定します。
        basicEntBO.setSitenRid(res.getSitenRid());
        // 県域支店履歴IDを設定します。
        basicEntBO.setEigyoRid(res.getEigyoRid());
        // サービスセンタ履歴IDを設定します。
        basicEntBO.setScRid(res.getScRid());
        // ビル履歴IDを設定します。
        basicEntBO.setBillRid(res.getBillRid());
        // ビルランクCDを設定します。
        basicEntBO.setBlrankCd(res.getBlrankCd());
        // 監視装置履歴IDを設定します。
        basicEntBO.setKsouchiRid(res.getKsouchiRid());
        // 資産管理会社履歴ID(ビル)を設定します。
        basicEntBO.setSisnkaiBkRid(res.getSisnkaiBkRid());
        // 警報種別名称を設定します。
        basicEntBO.setKeihousbtNm(res.getKeihousbtNm());
        // 対応分類名称を設定します。
        basicEntBO.setTaioubunruiNm(res.getTaioubunruiNm());
        // 資産管理会社履歴ID(装置)を設定します。
        basicEntBO.setSisnkaiSoRid(res.getSisnkaiSoRid());
        // 資産管理事業本部CDを設定します。
        basicEntBO.setSisnjghbCd(res.getSisnjghbCd());
        // 資産管理事業部CDを設定します。
        basicEntBO.setSisnjgbuCd(res.getSisnjgbuCd());
        // 資産管理事業所履歴IDを設定します。
        basicEntBO.setSisnjgshRid(res.getSisnjgshRid());
        // ユニット数を設定します。
        basicEntBO.setUnitSu(res.getUnitSu());
        // 発生･復旧フラグを設定します。
        basicEntBO.setHeHuFlg(res.getHeHuFlg());
        // 東西OPS識別CDを設定します。
        basicEntBO.setOpcSbtCd(res.getOpcSbtCd());
        // CWK2-0170 MA 削除開始
//        // 発行者ユーザ区分を設定します。
//        basicEntBO.setHaUserKbnCd(req.getUserKbnCd());
        // CWK2-0170 MA 削除終了
        // 新設中試験モードフラグを設定します。
        basicEntBO.setSinsetuFlg(res.getSinsetuFlg());
        // 停電マスクフラグを設定します。
        basicEntBO.setTidenmskFlg(res.getTidenmskFlg());
        // 停電マスク中フラグを設定します。
        basicEntBO.setTidenmskcFlg(res.getTidenmskcFlg());
        // 警報マスクフラグを設定します。
        basicEntBO.setKeihoMskFlg(res.getKeihoMskFlg());
        // 警報マスク中フラグを設定します。
        basicEntBO.setKeihoMskcFlg(res.getKeihoMskcFlg());
        // B系マスク中フラグを設定します。
        basicEntBO.setBkeiFlg(res.getBkeiFlg());
        // RE試験中フラグを設定します。
        basicEntBO.setResikenFlg(res.getResikenFlg());
        // 装置試験中フラグを設定します。
        basicEntBO.setSikenFlg(res.getSikenFlg());
        // 遠隔試験中フラグを設定します。
        basicEntBO.setEnsikenFlg(res.getEnsikenFlg());
        // 通信異常マスク中フラグを設定します。
        basicEntBO.setTushincFlg(res.getTushincFlg());
        // 放電マスク中フラグを設定します。
        basicEntBO.setHoudenFlg(res.getHoudenFlg());
        // 診断グループ識別を設定します。
        basicEntBO.setShindanG(res.getShindanG());
        // 警報計測値グループIDを設定します。
        basicEntBO.setKeihoKeisokutiGrpId(res.getKeisokuGid());
        // ＯＰＣ表示区分を設定します（表示）。
        basicEntBO.setOpcHyoujiFlg(OpcHyoujiFlgConstants.HYOUJI);

        if (MHH.isDebug()) {
            MHH.debug("対応基本登録リクエスト:" + basicEntBO.toString());
        }

        return basicEntBO;
    }

    /**
     * <p>[概 要] ビル名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billRid ビル履歴ID
     * @param conn DBコネクション
     * @return ビル名称
     * @throws SQLException DBエラー
     */
    private String getBillNm(long billRid, DBConnection conn)
        throws SQLException {

        // 戻り値
        String billNm = null;

        // SQLの戻り値を格納します。
        List result = null;

        // ヒント句の設定をします。
        HintClause hintClauseSel = new HintClause();
        hintClauseSel.setComment(HINT_SELECT);

        // where節です。
        WhereClause whereClause = new WhereClause();
        whereClause.clear();
        whereClause.longColumn("A_BILL_RID").equal(billRid);

        // select節です。
        SelectClause selClause = new SelectClause();
        selClause.clear();
        selClause.column("A_BILL_NM");

        // 検索を実行します。
        result = (List)SimpleSQLExecuter.select(conn, "E_KIKIBILL", selClause, whereClause, hintClauseSel);

        if (result != null && result.size() > 0) {
            billNm = (String)((Map)result.get(0)).get("A_BILL_NM");
        }
        return billNm;

    }

    /**
     * <p>[概 要] 装置情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param res 警報履歴レスポンスBo
     * @param conn DBコネクション
     * @param context 共有オブジェクト格納オブジェクト
     * @return 装置情報
     * @throws SQLException DBエラー
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private SComEquipDataBO getSotiInfo(SComWarningHistoryBO res, DBConnection conn,
            BusinessComponentContext context)
    throws SQLException, EscapeBusinessComponentException, BusinessComponentException {

        // パラメータ設定
        SComEquipDataBO sotiInfo = new SComEquipDataBO();

        sotiInfo.setSitenCd(res.getSitenCd());
        sotiInfo.setEigyoCd(res.getEigyoCd());
        sotiInfo.setScCd(res.getScCd());
        sotiInfo.setBillId(res.getBillId());
        sotiInfo.setFloorCd(res.getFloorCd());
        sotiInfo.setSoutiId(res.getSotiId());

        // 検索実行
        context.put(ICsMessage.REQUEST_MESSAGE_KEY, sotiInfo);
        SComEquipDataBC co = new SComEquipDataBC(context);
        co.action();

        // 結果電文をコンポーネントコンテキストに格納
        SComEquipDataBO resData = (SComEquipDataBO) context
                .get(ICsMessage.RESPONSE_MESSAGE_KEY);

        return resData;

    }

    /**
     * <p>[概 要] 資産管理事業所名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sisnjgshRid 資産管理事業所履歴ID
     * @param conn DBコネクション
     * @return 資産管理事業所名称
     * @throws SQLException DBエラー
     */
    private String getSisnjgshNm(long sisnjgshRid, DBConnection conn)
        throws SQLException {

        // 戻り値
        String billNm = null;

        // SQLの戻り値を格納します。
        List result = null;

        // ヒント句の設定をします。
        HintClause hintClauseSel = new HintClause();
        hintClauseSel.setComment(HINT_SELECT);

        // where節です。
        WhereClause whereClause = new WhereClause();
        whereClause.clear();
        whereClause.longColumn("A_SISNJGSH_RID").equal(sisnjgshRid);

        // select節です。
        SelectClause selClause = new SelectClause();
        selClause.clear();
        selClause.column("A_SISNJGSH_NM");

        // 検索を実行します。
        result = (List)SimpleSQLExecuter.select(conn, "E_SISNJGSH", selClause, whereClause, hintClauseSel);

        if (result != null && result.size() > 0) {
            billNm = (String)((Map)result.get(0)).get("A_SISNJGSH_NM");
        }
        return billNm;

    }

//    /**
//     * <p>[概 要] 異常ログを出力します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param messageId メッセージＩＤ
//     * @param userId ユーザＩＤ
//     */
//    private void writeFatalLog(String messageId, String userId) {
//        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
//        logHelper.setExecutorName(FUNCTION_NAME);
//        logHelper.setUserId(userId);
//        logHelper.setMessageId(messageId);
//        logHelper.writeLog();
//    }

    /**
     * <p>[概 要] 情報ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param messageId メッセージID
     */
    private void writeLog(BusinessComponentContext context,
            String messageId) {
        InformationLogHelper logHelper = new InformationLogHelper();
        String[] valuse = new String[] {CLASS_NAME};
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setMessageValues(valuse);
        logHelper.setMessageId(messageId);
        logHelper.writeLog();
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
 * $Log: SupportBasicEntryFromKeihoBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
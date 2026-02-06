package jp.co.ntt_f.ops.common.bizcomponent.supportbasic;

import java.sql.SQLException;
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
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.monitorcooperdat.SComEquipDataBC;
import jp.co.ntt_f.ops.common.bizcomponent.monitorcooperdat.SComEquipDataBO;
import jp.co.ntt_f.ops.common.constants.JohoKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.JohosbtCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
//CWK2-0140SP 追加
import jp.co.ntt_f.ops.common.constants.OpcHyoujiFlgConstants;
import jp.co.ntt_f.ops.common.constants.SupportInfoReqSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.TaiouYusenCdConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.message.cs.support.common.SComSupportBasicEntryBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 対応情報作成判定クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/04/28 CWK2-0140SP 対応。
 *            2006/09/15 CWK2-0170MA 対応。
 *            2007/04/11 CW22-0253SI 対応。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田尻 秀信 初版
 * @author 2006/04/28 内海 淳 CWK2-0140SP 対応
 * @author 2006/09/15 武正 貴嗣 CWK2-0170MA 対応
 * @author 2007/04/11 松島 寿 CW22-0253SI 対応
 */
public class SComSupportBasicCheckBC extends AbstractBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComSupportBasicCheckBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "対応情報作成判定クラス";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "SComSupportBasicCheckBC";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SComSupportBasicCheckBC.class);

    /**
     * 監視系の場合の画面IDです。
     */
    private static final String[] KANSHI_GAMEN_ID = {"F010500"};

    /**
     * 開始ログのメッセージ ID です。
     */
    private static final String START_MESSAGE = "LZ00106";

    /**
     * 終了ログのメッセージ ID です。
     */
    private static final String END_MESSAGE = "LZ00107";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHintComment("SComSupportBasicCheckBC");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SComSupportBasicCheckBC(BusinessComponentContext context) {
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

        // 開始ログを出力する
        writeLog(context, FUNCTION_NAME, START_MESSAGE, CLASS_NAME);

        // リクエストBOです。
        SComSupportBasicCheckBO req = (SComSupportBasicCheckBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // レスポンスBOです。
        SComSupportBasicCheckBO res = new SComSupportBasicCheckBO();

        try {
            // コネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // 共通部品用リクエストBO(対応基本追加、対応履歴)です。
            SComSupportBasicEntryBO scomSEReqBo = null;

            // 対応基本IDがなく、祖父画面が監視系の場合、対応基本情報作成、対応基本履歴作成処理を行います。
            if (checkTaiouId(req) && (req.isTaiouGamenFlg() || checkDispId(req)) && checkUserKbn(req)) {
                if (MHH.isDebug()) {
                    MHH.debug("対応基本発行をします："
                            + "対応基本ＩＤ = " + req.getTaiouId()
                            + "画面ＩＤ = " + req.getGamenId()
                            + "ユーザ区分ＣＤ = " + req.getUserKbnCd()
                            + "対応画面フラグ = " + req.isTaiouGamenFlg()
                    );
                }
                // 警報履歴検索処理のBOを設定します。
                SComWarningHistoryBO scomwhReqBo = new SComWarningHistoryBO(req);
                // 警報IDを設定します。
                scomwhReqBo.setKeihoId(req.getKeihoId());
                // コンテキストに登録します。
                context.put(ICsMessage.REQUEST_MESSAGE_KEY, scomwhReqBo);
                // (共通クラス）警報履歴検索処理を呼び出します。
                SComWarningHistoryBC scomwhBc = new SComWarningHistoryBC(context);
                scomwhBc.action();
                // 共通クラスからの返却値を取得します。
                scomwhReqBo = (SComWarningHistoryBO)context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
                if (MHH.isDebug()) {
                    MHH.debug("警報履歴検索レスポンス:" + scomwhReqBo.toString());
                }

                // (共通クラス）対応基本追加処理のBO作成をします。
                scomSEReqBo = getSComSupportBasicEntry(req, scomwhReqBo, conn, context);
                // コンテキストに登録します。
                context.put(ICsMessage.REQUEST_MESSAGE_KEY, scomSEReqBo);
                // (共通クラス）対応基本追加処理を呼び出します。
                SComSupportBasicEntryBC scomsbeBc = new SComSupportBasicEntryBC(context);
                scomsbeBc.action();
                // 共通クラスからの返却値を取得します。
                scomSEReqBo = (SComSupportBasicEntryBO)context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

                // 対応IDをレスポンスに設定します。
                // レスポンスBOを設定します。
                res.setTaiouId(scomSEReqBo.getTaiouId());
                // コンテキストに登録します。
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("対応基本発行はありません："
                            + "対応基本ＩＤ = " + req.getTaiouId()
                            + "画面ＩＤ = " + req.getGamenId()
                            + "ユーザ区分ＣＤ = " + req.getUserKbnCd()
                            + "対応画面フラグ = " + req.isTaiouGamenFlg()
                    );
                }
                // 対応IDをレスポンスに設定します。
                // レスポンスBOを設定します。
                res.setTaiouId(NullValueConstants.LONG_NULL);
                // コンテキストに登録します。
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
            }
        } catch (SQLException e) {
            new BusinessComponentException(e.getMessage(), e);
        } catch (EscapeBusinessComponentException e) {
            new BusinessComponentException(e.getMessage(), e);
        } catch (BusinessComponentException e) {
            new BusinessComponentException(e.getMessage(), e);
        } finally {
            // 終了ログを出力する
            writeLog(context, FUNCTION_NAME, END_MESSAGE, CLASS_NAME);
        }
    }

    /**
     * <p>[概 要] 対応基本IDのチェック処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req リクエストBO
     * @return true/false
     */
    public boolean checkTaiouId(SComSupportBasicCheckBO req) {

        // 返却値です。
        boolean result = false;
        // 対応基本ID取得します。
        long taiouId = req.getTaiouId();
        // 警報ID取得します。
        long keihoId = req.getKeihoId();

        // 対応基本IDがない場合、trueを返します。
        if (taiouId == NullValueConstants.LONG_NULL && keihoId != NullValueConstants.LONG_NULL) {
            result = true;
        }

        return result;
    }

    /**
     * <p>[概 要] 祖父画面のチェック処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req リクエストBO
     * @return true/false
     */
    public boolean checkDispId(SComSupportBasicCheckBO req) {

        // 返却値です。
        boolean result = false;
        // 祖父画面取得します。
        String gamenId = req.getGamenId();

        if (!req.isTaiouGamenFlg()) {
            // 対応画面フラグがtrueで無い場合は、falseを返します。
            result = false;
        } else if (gamenId == null) {
            // 画面IDが設定されていない場合はfalseを返します。
            result = false;
        } else {
            for (int i = 0; i < KANSHI_GAMEN_ID.length; i++) {
                if (gamenId.equals(KANSHI_GAMEN_ID[i])) {
                    // 祖父画面が監視系の場合、trueを返します。
                    result = true;
                    break;
                }
            }
        }
        return result;
    }

    /**
     * <p>[概 要] 端末チェックのチェック処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req リクエストBO
     * @return true/false
     */
    public boolean checkUserKbn(SComSupportBasicCheckBO req) {

        // 返却値です。
        boolean result = false;
        // ユーザ区分コードを取得します。
        int userKbnCd = req.getUserKbnCd();

        // 「監視端末ユーザ」または「統制措置端末ユーザ」または
        // 「お客様監視端末ユーザ」の場合は、対応基本情報の発行可能です。
        if (userKbnCd == UserDivCdConstants.MONITORING_TERMINAL_USER
                || userKbnCd == UserDivCdConstants.REGULATION_TERMINAL_USER
                || userKbnCd == UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER) {
            result = true;
        } else {
            result = false;
        }
        return result;
    }

    /**
     * <p>[概 要] 対応基本追加、対応履歴処理用のリクエストBOを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req リクエストBO
     * @param res 警報履歴レスポンスBo
     * @param conn DBコネクション
     * @param context 共有オブジェクト格納オブジェクト
     * @return 対応基本追加、対応履歴処理用のリクエストBO
     * @throws SQLException DBエラー
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    public SComSupportBasicEntryBO getSComSupportBasicEntry(SComSupportBasicCheckBO req, SComWarningHistoryBO res,
            DBConnection conn, BusinessComponentContext context)
    throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        // SComContactEntryReqBOのインスタンスを生成します。
        SComSupportBasicEntryBO scomSBEReqBo = new SComSupportBasicEntryBO(req);

        // 対応基本IDを設定します。
        scomSBEReqBo.setTaiouId(req.getTaiouId());

        // 自社名称を設定します。
        scomSBEReqBo.setJisya(req.getJisya());
        // 自部門名称を設定します。
        scomSBEReqBo.setJiBmn(req.getJiBmn());
        // 対応者名称を設定します。
        scomSBEReqBo.setTaiouNm(req.getTaiouNm());

        // ユーザ(ブロックCD)を設定します。
        scomSBEReqBo.setHaSitenCd(req.getHaSitenCd());
        // 発行者ユーザ区分コードを設定します。
        scomSBEReqBo.setHaUserKbnCd(req.getHaUserKbnCd());

        // 対応情報要求種別CDを設定します。
        scomSBEReqBo.setReqSbtCd(SupportInfoReqSbtCdConstants.INSERT);
        // 共通クラスの呼び出し元を設定します。
        // CW22-0253SI 変更行
        //scomSBEReqBo.setCallOrigin(SComSupportBasicEntryBO.CALL_ORIGIN_SYSTEM);
        scomSBEReqBo.setCallOrigin(SComSupportBasicEntryBO.CALL_ORIGIN_EVENT);
        // CW22-0253SI 追加行
        // 対応発行者を設定します。
        scomSBEReqBo.setTaiouHakkouNm(req.getPersonalUserName());
        // ユーザIDを設定します。
        scomSBEReqBo.setUserId(req.getUserId());
        // ユーザ区分を設定します。
        scomSBEReqBo.setUserKbn(req.getUserKbnCd());
        // 情報区分CDを設定します。
        scomSBEReqBo.setJohokbnCd(JohoKbnCdConstants.BL_MONITOR_ON);
        // 情報種別CDを設定します。
        scomSBEReqBo.setJohosbtCd(JohosbtCdConstants.ALARM);
        // 対応優先度を設定します。
        // 対応優先度は対応登録APIにて警報種別等の判定により取得するので削除。
        scomSBEReqBo.setTaiouYusenCd(TaiouYusenCdConstants.GENERAL);
        // ブロック支店CDを設定します。
        scomSBEReqBo.setSitenCd(res.getSitenCd());
        // 県域支店CDを設定します。
        scomSBEReqBo.setEigyoCd(res.getEigyoCd());
        // サービスセンタCDを設定します。
        scomSBEReqBo.setScCd(res.getScCd());
        // ビルIDを設定します。
        scomSBEReqBo.setBillId(res.getBillId());
        // ビル名称を設定します。
        scomSBEReqBo.setBillNm(getBillNm(res.getBillRid(), conn));
        // 設置フロアCDを設定します。
        scomSBEReqBo.setFloorCd(res.getFloorCd());
        // 設置フロア名称を設定します。
        scomSBEReqBo.setFloorNm(res.getFloorNm());
        // 監視装置IDを設定します。
        scomSBEReqBo.setSotiId(res.getSotiId());
        // 装置情報を取得します。
        SComEquipDataBO sotiInfo = getSotiInfo(res, conn, context);
        if (sotiInfo.getResult().size() > 0) {
            // 対応装置名称（共有）を設定します。
            if (sotiInfo.getSotNm1(0) != null) {
                scomSBEReqBo.setTaiouSotNm(sotiInfo.getSotNm1(0));
            }
            // 対応装置名称（個別）を設定します。
            if (sotiInfo.getSotNm2(0) != null) {
                scomSBEReqBo.setSotNm2(sotiInfo.getSotNm2(0));
            }
            // 号器を設定します。
            if (sotiInfo.getGoki(0) != NullValueConstants.INT_NULL) {
                scomSBEReqBo.setGoki(sotiInfo.getGoki(0));
            }
        }
        // 警報IDを設定します。
        scomSBEReqBo.setKeihoId(res.getKeihoId());
        // 警報種別CDを設定します。
        scomSBEReqBo.setKeihousbtCd(res.getKeihousbtCd());
        // 警報識別CDを設定します。
        scomSBEReqBo.setKeihoSibtCd(res.getKeihoSibtCd());
        // 警報識別詳細CDを設定します。
        scomSBEReqBo.setKeihoSistCd(res.getKeihoSistCd());
        // 警報内容CDを設定します。
        scomSBEReqBo.setKeihouCd(res.getKeihouCd());
        // 警報内容名称を設定します。
        scomSBEReqBo.setKeihouNm(res.getKeihouNm());
        // 対応分類CDを設定します。
        scomSBEReqBo.setTaioubunruiCd(res.getTaioubunruiCd());
        // 資産管理会社CDを設定します。
        scomSBEReqBo.setSisnkaiSoCd(res.getSisnkaiSoCd());
        // 資産管理事業所CDを設定します。
        scomSBEReqBo.setSisnjgshCd(res.getSisnjgshCd());
        // 資産管理事業所名称を設定します。
        scomSBEReqBo.setSisnjgshNm(getSisnjgshNm(res.getSisnjgshRid(), conn));
        // 発生日時を設定します。
        scomSBEReqBo.setHatuDt(res.getKhafuDt());
        // 警報日時種別を設定します。
        scomSBEReqBo.setKeihodtSbt(res.getKeihodtSbt());
        // ブロック支店履歴IDを設定します。
        scomSBEReqBo.setSitenRid(res.getSitenRid());
        // 県域支店履歴IDを設定します。
        scomSBEReqBo.setEigyoRid(res.getEigyoRid());
        // サービスセンタ履歴IDを設定します。
        scomSBEReqBo.setScRid(res.getScRid());
        // ビル履歴IDを設定します。
        scomSBEReqBo.setBillRid(res.getBillRid());
        // ビルランクCDを設定します。
        scomSBEReqBo.setBlrankCd(res.getBlrankCd());
        // 監視装置履歴IDを設定します。
        scomSBEReqBo.setKsouchiRid(res.getKsouchiRid());
        // 資産管理会社履歴ID(ビル)を設定します。
        scomSBEReqBo.setSisnkaiBkRid(res.getSisnkaiBkRid());
        // 警報種別名称を設定します。
        scomSBEReqBo.setKeihousbtNm(res.getKeihousbtNm());
        // 対応分類名称を設定します。
        scomSBEReqBo.setTaioubunruiNm(res.getTaioubunruiNm());
        // 資産管理会社履歴ID(装置)を設定します。
        scomSBEReqBo.setSisnkaiSoRid(res.getSisnkaiSoRid());
        // 資産管理事業本部CDを設定します。
        scomSBEReqBo.setSisnjghbCd(res.getSisnjghbCd());
        // 資産管理事業部CDを設定します。
        scomSBEReqBo.setSisnjgbuCd(res.getSisnjgbuCd());
        // 資産管理事業所履歴IDを設定します。
        scomSBEReqBo.setSisnjgshRid(res.getSisnjgshRid());
        // ユニット数を設定します。
        scomSBEReqBo.setUnitSu(res.getUnitSu());
        // 発生･復旧フラグを設定します。
        scomSBEReqBo.setHeHuFlg(res.getHeHuFlg());
        // 東西OPS識別CDを設定します。
        scomSBEReqBo.setOpcSbtCd(res.getOpcSbtCd());
        // CWK2-0170 MA 削除開始
//        // 発行者ユーザ区分を設定します。
//        scomSBEReqBo.setHaUserKbnCd(req.getUserKbnCd());
        // CWK2-0170 MA 削除終了
        // 新設中試験モードフラグを設定します。
        scomSBEReqBo.setSinsetuFlg(res.getSinsetuFlg());
        // 停電マスクフラグを設定します。
        scomSBEReqBo.setTidenmskFlg(res.getTidenmskFlg());
        // 停電マスク中フラグを設定します。
        scomSBEReqBo.setTidenmskcFlg(res.getTidenmskcFlg());
        // 警報マスクフラグを設定します。
        scomSBEReqBo.setKeihoMskFlg(res.getKeihoMskFlg());
        // 警報マスク中フラグを設定します。
        scomSBEReqBo.setKeihoMskcFlg(res.getKeihoMskcFlg());
        // B系マスク中フラグを設定します。
        scomSBEReqBo.setBkeiFlg(res.getBkeiFlg());
        // RE試験中フラグを設定します。
        scomSBEReqBo.setResikenFlg(res.getResikenFlg());
        // 装置試験中フラグを設定します。
        scomSBEReqBo.setSikenFlg(res.getSikenFlg());
        // 遠隔試験中フラグを設定します。
        scomSBEReqBo.setEnsikenFlg(res.getEnsikenFlg());
        // 通信異常マスク中フラグを設定します。
        scomSBEReqBo.setTushincFlg(res.getTushincFlg());
        // 放電マスク中フラグを設定します。
        scomSBEReqBo.setHoudenFlg(res.getHoudenFlg());
        // 診断グループ識別を設定します。
        scomSBEReqBo.setShindanG(res.getShindanG());
        // 警報計測値グループIDを設定します。
        scomSBEReqBo.setKeihoKeisokutiGrpId(res.getKeisokuGid());
        //CWK2-0140SP 追加開始
        // ＯＰＣ表示区分を設定します。
        scomSBEReqBo.setOpcHyoujiFlg(OpcHyoujiFlgConstants.HYOUJI);     // 表示設定
        //CWK2-0140SP 追加終了

        if (MHH.isDebug()) {
            MHH.debug("対応基本登録リクエスト:" + scomSBEReqBo.toString());
        }

        return scomSBEReqBo;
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
        hintClauseSel.setComment(HINT);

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
        hintClauseSel.setComment(HINT);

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
     * <p>[概 要] 情報ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param functionName 実行機能名。
     * @param messageId　メッセージＩＤ
     * @param className　クラスの名
     */
    public void writeLog(BusinessComponentContext context, String functionName, String messageId, String className) {
        InformationLogHelper logHelper = new InformationLogHelper();
        String[] valuse = new String[1];
        valuse[0] = className;
        logHelper.setExecutorName(functionName);
        logHelper.setMessageValues(valuse);
        logHelper.setMessageId(messageId);
        logHelper.writeLog();
    }
}

/*
 * $Log: SComSupportBasicCheckBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

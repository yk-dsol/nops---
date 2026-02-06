package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl;

import java.sql.SQLException;
// CWK2-0168 SI4 追加開始
import java.sql.Timestamp;
// CWK2-0168 SI4 追加終了
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoMskPosFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoMskcFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.ReSikenFlgConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.AbstractMACSAirconRemoteCtrlRequestMsgBO;
// CWK2-0083 SP 追加開始
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.CtrlReqStatGroup;
// CWK2-0083 SP 追加終了
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.MACSAirconCtrlRsltGroup;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.OpeStatKomokuGroup;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.SeigyoKomokuGroup;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.TemptSetupManageGroup;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
// v3_2-365 追加開始
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.common.SingularInfoUmGetBO;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.common.SingularInfoUmGetUtil;
// v3_2-365 追加終了
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] ＭＡＣＳ遠隔制御設定画面初期処理ビジネスコンポーネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] 2006/05/09 CWK2-0168 SI4 対応。</p>
 * <p>[履 歴] 2006/05/19 CWK2-0083 SP 対応。</p>
 * <p>[履 歴] 2006/08/08 CWK2-0042MA 対応。</p>
 * <p>[履 歴] 2006/09/08 CWK2-0174 PT2 対応。</p>
 * <p>[履 歴] 2007/12/10 v3_2-365 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 * @author 2006/05/09 梅崎 聡 CWK2-0168 SI4 故障対応
 * @author 2006/05/19 梅崎 聡 CWK2-0083 SP 故障対応
 * @author 2006/08/08 伊藤 正顕 CWK2-0042 MA 故障対応
 * @author 2006/09/08 瀧宮 善正 CWK2-0174 PT2 故障対応
 * @author 2007/12/10 原口 雅則 v3_2-365 変更
 */
public final class MACSAirconScrInitDispBC
        extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MACSAirconScrInitDispBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＭＡＣＳ空調遠隔制御";

    /**
     * 該当データ無しの場合に出力する画面用メッセージIDです。
     */
    private static final String NODATA_MESSAGE = "CZ00106";

    /**
     * 選択設備異常により、制御が実行できない場合に出力する画面用メッセージＩＤです。
     */
    public static final String SOTI_ABNORMAl_ERROR = "CD04012";

    /**
     * MACS空調制御エラーの場合に出力する画面用メッセージID(エラー内容="シリアル制御不可")です。
     */
    private static final String CTRL_ERROR_MESSAGE1 = "CD04017";

    //CWK2-0042MA 追加開始
    /**
     * 制御依頼設備に警告が発生した場合に出力する画面用メッセージIDです。
     */
    private static final String REQUEST_EQUIPCTRL_WARNING = "CD04018";
    //CWK2-0042MA 追加終了
    /**
     * ビル・設備関連データ無しの場合に出力する画面用メッセージID(起動元区分="画面初期表示")です。
     */
    private static final String BILLEQUIPRELINFO_NODATA_MESSAGE1 = "CD04019";

    /**
     * ビル・設備関連データ無しの場合に出力する画面用メッセージID(起動元区分="画面初期表示"以外)です。
     */
    private static final String BILLEQUIPRELINFO_NODATA_MESSAGE2 = "CD04020";

    /**
     * 汎用コードマスタコード値【タイマ間隔(運転状態取得(遠隔制御))】です。
     */
    private static final String CODEPROP_TIMEINT_OPESTATGET = "22";

    /**
     * 汎用コードマスタコード値【タイマ間隔(MACS空調温度設定値取得))】です。
     */
    private static final String CODEPROP_TIMEINT_TEMPTSETUPVAL = "40";

    /**
     * 汎用コードマスタコード値【遠隔制御項目(運転)】です。
     */
    private static final String CODEPROP_SEIGYOKOMOKU_OPERATION = "3";

    /**
     * デフォルトの運転状態取得タイマー間隔です。
     */
    private static final int DEFAULT_OPESTATGET_TIMERINT = 15;

    /**
     * デフォルトのMACS空調温度設定値取得タイマー間隔です。
     */
    private static final int DEFAULT_TEMPTSETUPVAL_TIMERINT = 15;

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment("MACSAirconScrInitDispBC");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(MACSAirconScrInitDispBC.class);


    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンポネントコンテキスト
     */
    public MACSAirconScrInitDispBC(BusinessComponentContext context) {

        super(context);
    }


    //--------------------------------------------------------------------------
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

        ReqMACSAirconScrInitDispParamBO reqBO =
            (ReqMACSAirconScrInitDispParamBO)
            context.get(ReqMACSAirconScrInitDispParamBO.PARAM_KEY);

        if (MHH.isDebug()) {
            MHH.debug("画面初期処理（開始）");
            MHH.debug(reqBO.toString());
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

        ReplyMACSAirconScrInitDispParamBO replyBO =
            (ReplyMACSAirconScrInitDispParamBO)
            context.get(ReplyMACSAirconScrInitDispParamBO.PARAM_KEY);

        if (MHH.isDebug()) {
            MHH.debug("画面初期処理（終了）");
            MHH.debug(replyBO.toString());
        }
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

        // DBコネクション
        DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);
        // 共通パラメータ（要求）
        AbstractMACSAirconRemoteCtrlComponentReqParamBO reqCommonBO =
            (AbstractMACSAirconRemoteCtrlComponentReqParamBO)
            context.get(ReqMACSAirconScrInitDispParamBO.PARAM_KEY);
        // 共通パラメータ（応答）
        AbstractMACSAirconRemoteCtrlComponentReplyParamBO replyCommonBO =
            (AbstractMACSAirconRemoteCtrlComponentReplyParamBO)
            context.get(ReplyMACSAirconScrInitDispParamBO.PARAM_KEY);
        // 個別パラメータ（要求）
        ReqMACSAirconScrInitDispParamBO reqBO =
            (ReqMACSAirconScrInitDispParamBO)
            context.get(ReqMACSAirconScrInitDispParamBO.PARAM_KEY);
        // 個別パラメータ（応答）
        ReplyMACSAirconScrInitDispParamBO replyBO =
            (ReplyMACSAirconScrInitDispParamBO)
            context.get(ReplyMACSAirconScrInitDispParamBO.PARAM_KEY);

        try {
            // ユーザID
            String userId = reqCommonBO.getUserId();
            // 監視装置ID
            String sotiId = reqBO.getSotiId();
            // 起動元区分
            int startKbn = reqBO.getStartKbn();
            // CWK2-0168 SI4 追加開始
            // 前回取得日時
            Timestamp beforeGetTime = reqBO.getBeforeGetTime();
            // CWK2-0168 SI4 追加終了

            // CWK2-0083 SP 修正開始
//          // ビル・設備関連情報の取得格納オブジェクト
//          BillEquipRelInfoGetBO billEquipRelInfoGetBO = new BillEquipRelInfoGetBO();
//          // 監視装置ID
//          billEquipRelInfoGetBO.setSotiId(sotiId);
//          // ビル・設備関連情報の取得 ⇒ 設定
//          this.setBillEquipRelInfo(conn, userId, startKbn, billEquipRelInfoGetBO,
//                          replyCommonBO, replyBO);
//
//          // 警報関係情報の取得 ⇒ 設定
//          this.setAlarmRelInfo(conn, sotiId, replyBO);
//
            if (startKbn != AbstractMACSAirconRemoteCtrlRequestMsgBO.STARTKBN_OPESTATGETSTATION) {
                // 起動元区分が"運転状態取得常駐(2)"以外

                // ビル・設備関連情報の取得格納オブジェクト
                BillEquipRelInfoGetBO billEquipRelInfoGetBO = new BillEquipRelInfoGetBO();
                // 監視装置ID
                billEquipRelInfoGetBO.setSotiId(sotiId);
                // ビル・設備関連情報の取得 ⇒ 設定
                this.setBillEquipRelInfo(conn, userId, startKbn, billEquipRelInfoGetBO,
                                replyCommonBO, replyBO);

                // 警報関係情報の取得 ⇒ 設定
                this.setAlarmRelInfo(conn, sotiId, replyBO);

                // v3_2-365 追加開始
                // 特異情報有無の取得 ⇒ 設定
                this.setSingularInfoUm(conn, userId, replyBO);
                // v3_2-365 追加終了
            }
            // CWK2-0083 SP 修正終了

            if (startKbn == AbstractMACSAirconRemoteCtrlRequestMsgBO.STARTKBN_INITSCRDISP) {
                // 起動元区分が"画面初期表示(0)"

                // 温度設定値表示関係情報の取得格納オブジェクト
                TemptSetupValDispRelInfoGetBO temptSetupValDispRelInfoGetBO = new TemptSetupValDispRelInfoGetBO();
                // 監視装置ID
                temptSetupValDispRelInfoGetBO.setSotiId(sotiId);
                // 温度設定値表示関係情報の取得 ⇒ 設定
                this.setTemptSetupValDispRelInfo(conn, userId,
                                temptSetupValDispRelInfoGetBO, replyCommonBO, replyBO);

                // 運転状態取得タイマ間隔の取得 ⇒ 設定
                this.setOpeStatGetTimeInt(conn, replyBO);

                // MACS空調温度設定値取得タイマ間隔の取得 ⇒ 設定
                this.setTemptSetupValTimeInt(conn, replyBO);

                // 遠隔制御項目の取得 ⇒ 設定
                this.setSeigyoKomoku(conn, replyCommonBO, replyBO);

                // MACS装置判定区分の取得 ⇒ 設定
                this.setMacsSotiKbn(conn, replyCommonBO, replyBO);

                // 運転状態項目の取得 ⇒ 設定
                this.setOpeStatKomoku(conn, replyCommonBO, replyBO);

            // CWK2-0083 SP 修正開始
//          } else if (startKbn == AbstractMACSAirconRemoteCtrlRequestMsgBO.STARTKBN_ACTBUTTONPUSH
//                          || startKbn == AbstractMACSAirconRemoteCtrlRequestMsgBO.STARTKBN_OPESTATGETSTATION) {
            }
            if (startKbn == AbstractMACSAirconRemoteCtrlRequestMsgBO.STARTKBN_ACTBUTTONPUSH
                            || startKbn == AbstractMACSAirconRemoteCtrlRequestMsgBO.STARTKBN_OPESTATGETSTATION) {
            // CWK2-0083 SP 修正終了
                // 起動元区分が"実行ボタン押下(1)" or "運転状態取得常駐(2)"

                // シリアル制御結果の取得格納オブジェクト
                MACSAirconRemoteCtrlResultSerialCtrlGetBO remoteCtrlResultGetBO
                        = new MACSAirconRemoteCtrlResultSerialCtrlGetBO();
                // 監視装置ID
                remoteCtrlResultGetBO.setSotiId(sotiId);
                // CWK2-0168 SI4 追加開始
                // 前回取得日時
                remoteCtrlResultGetBO.setBeforeGetTime(beforeGetTime);
                // CWK2-0168 SI4 追加終了

                // シリアル制御結果の取得 ⇒ 設定
                this.setRemoteCtrlResult(conn, userId, remoteCtrlResultGetBO,
                                replyCommonBO, replyBO);
            }

            // CWK2-0083 SP 追加開始
            if (startKbn != AbstractMACSAirconRemoteCtrlRequestMsgBO.STARTKBN_INITSCRDISP) {
                // 起動元区分が"画面初期表示(0)"以外

                //CWK2-0174PT2 修正開始
//                long youkyukId = reqBO.getYoukyukId();
//
//                // MURE要求中情報の取得 ⇒ 設定
//                this.setMUREReqInfoResult(conn, userId, youkyukId, replyBO);

                // MURE要求中情報の取得格納オブジェクト
                MUREReqInfoGetBO mureReqInfoGetBO = new MUREReqInfoGetBO();

                // 監視装置ID
                mureReqInfoGetBO.setSotiId(sotiId);

                // MURE要求中情報の取得 ⇒ 設定
                this.setMUREReqInfoResult(conn, userId, mureReqInfoGetBO, replyBO);
                //CWK2-0174PT2 修正終了
            }
            // CWK2-0083 SP 追加終了

            // 共通パラメータ（応答）に処理結果"正常"を設定
            replyCommonBO.setProcessResult(ProcessResultConstants.NORMAL);
        } catch (SQLException e) {
            // データベースアクセスエラー
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (EscapeBusinessComponentException e) {
            // 業務ロジック実行エラー
            throw e;
        }

        // 共通パラメータ（応答）に処理結果"正常"を設定
        replyCommonBO.setProcessResult(ProcessResultConstants.NORMAL);
    }


    /**
     * <p>[概 要] 警報関係情報を設定します。</p>
     * <p>[詳 細] 警報関係情報を取得し、応答パラメータに設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param sotiId 監視装置ID
     * @param replyBO 個別パラメータ（応答）
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void setAlarmRelInfo(DBConnection conn, String sotiId, ReplyMACSAirconScrInitDispParamBO replyBO)
            throws SQLException {

        // 各Clauseの生成
        WhereClause whereClause = new WhereClause();
        HintClause hintClauseSel = new HintClause();
        // ヒント句設定
        hintClauseSel.setComment(HINT_SEL);

        /* 入局中チェック */
        int reSikenFlg = ReSikenFlgConstants.FLAG_OFF;
        String billId = replyBO.getBillId();
        // 検索条件
        whereClause.stringColumn("A_BILL_ID").equal(billId);
        whereClause.intColumn("A_KEIHOUSBT_CD").equal(KeihouSbtCdConstants.RE_TESTING);
        // 処理実行
        int reSikenCount = SimpleSQLExecuter.selectCount(conn, "E_KEIHO", whereClause, hintClauseSel);
        if (reSikenCount > 0) {
            reSikenFlg = ReSikenFlgConstants.FLAG_ON;
        }
        replyBO.setBillDisp1(reSikenFlg);

        /* 警報マスク中チェック */
        int keihoMskcFlg = KeihoMskcFlgConstants.NOMAL;
        // 検索条件
        whereClause.clear();
        whereClause.stringColumn("A_BILL_ID").equal(billId);
        whereClause.intColumn("A_KEIHO_MASK_POS_FLG").equal(KeihoMskPosFlgConstants.FLG_MSK);
        // 処理実行
        int keihoMskcCount = SimpleSQLExecuter.selectCount(conn, "E_SOTI_POS_MNG", whereClause, hintClauseSel);
        if (keihoMskcCount > 0) {
            keihoMskcFlg = KeihoMskcFlgConstants.MASK;
        }
        replyBO.setBillDisp2(keihoMskcFlg);
    }


    /**
     * <p>[概 要] ビル・設備関連情報を設定します。</p>
     * <p>[詳 細] ビル・設備関連情報を取得し、応答パラメータに設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param userId ユーザID
     * @param startKbn 起動元区分
     * @param reqBO ビル・設備関連情報の取得格納オブジェクト
     * @param replyCommonBO 共通パラメータ（応答）
     * @param replyBO 個別パラメータ（応答）
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void setBillEquipRelInfo(DBConnection conn, String userId, int startKbn,
            BillEquipRelInfoGetBO reqBO,
            AbstractMACSAirconRemoteCtrlComponentReplyParamBO replyCommonBO,
            ReplyMACSAirconScrInitDispParamBO replyBO)
            throws SQLException, EscapeBusinessComponentException {

        // ビル・設備関連情報の取得
        BillEquipRelInfoGetDAO dao = new BillEquipRelInfoGetDAO(userId);
        List list = (List) dao.select(conn, reqBO);
        if (list.size() > 0) {
            reqBO = (BillEquipRelInfoGetBO) list.get(0);

            replyBO.setSitenCd(reqBO.getSitenCd());
            replyBO.setEigyoCd(reqBO.getEigyoCd());
            replyBO.setScCd(reqBO.getScCd());
            replyBO.setBillId(reqBO.getBillId());
            replyBO.setBillNm(reqBO.getBillNm());
            replyBO.setBillKnm(reqBO.getBillKnm());
            replyBO.setBlrankCd(reqBO.getBlrankCd());
            replyBO.setSisnkaiBiCd(reqBO.getSisnkaiBiCd());
            replyBO.setSitenNm(reqBO.getSitenNm());
            replyBO.setEigyoNm(reqBO.getEigyoNm());
            replyBO.setScNm(reqBO.getScNm());
            replyBO.setSisnkaiBiNm(reqBO.getSisnkaiBiNm());
            replyBO.setSisnkaiSoNm(reqBO.getSisnkaiSoNm());
            replyBO.setBlrank(reqBO.getBlrank());
            replyBO.setSotiId(reqBO.getSotiId());
            replyBO.setSotNm1(reqBO.getSotNm1());
            replyBO.setSotNm2(reqBO.getSotNm2());
            replyBO.setGoki(reqBO.getGoki());
            replyBO.setKikiCd(reqBO.getKikiCd());
            replyBO.setSotikbnCd(reqBO.getSotikbnCd());
            replyBO.setFloorCd(reqBO.getFloorCd());
            replyBO.setSotignCd(reqBO.getSotignCd());
            replyBO.setSisnkaiSoCd(reqBO.getSisnkaiSoCd());
            replyBO.setSisnjgshCd(reqBO.getSisnjgshCd());
            replyBO.setFloorNm(reqBO.getFloorNm());
            replyBO.setSotignNm(reqBO.getSotignNm());
            replyBO.setSisnjgshNm(reqBO.getSisnjgshNm());

        } else {
            //  該当データ無しの場合
            // エラー情報を設定
            if (startKbn == AbstractMACSAirconRemoteCtrlRequestMsgBO.STARTKBN_INITSCRDISP) {
                // 起動元区分が"画面初期表示(0)"
                replyCommonBO.setDialogMessageId(BILLEQUIPRELINFO_NODATA_MESSAGE1);
                replyCommonBO.setDialogMessage(MessageHandlerUtil.getMessage(BILLEQUIPRELINFO_NODATA_MESSAGE1));

            } else {
                // 起動元区分が"画面初期表示(0)"以外
                replyCommonBO.setDialogMessageId(BILLEQUIPRELINFO_NODATA_MESSAGE2);
                replyCommonBO.setDialogMessage(MessageHandlerUtil.getMessage(BILLEQUIPRELINFO_NODATA_MESSAGE2));
            }
            throw new EscapeBusinessComponentException();
        }
    }


    /**
     * <p>[概 要] 温度設定値表示関係情報を設定します。</p>
     * <p>[詳 細] 温度設定値表示関係情報を取得し、応答パラメータに設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param userId ユーザID
     * @param reqBO 温度設定値表示関係情報の取得格納オブジェクト
     * @param replyCommonBO 共通パラメータ（応答）
     * @param replyBO 個別パラメータ（応答）
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void setTemptSetupValDispRelInfo(DBConnection conn, String userId,
            TemptSetupValDispRelInfoGetBO reqBO,
            AbstractMACSAirconRemoteCtrlComponentReplyParamBO replyCommonBO,
            ReplyMACSAirconScrInitDispParamBO replyBO)
            throws SQLException, EscapeBusinessComponentException {

        // 温度設定値表示関係情報の取得
        TemptSetupValDispRelInfoGetDAO dao = new TemptSetupValDispRelInfoGetDAO(userId);
        List list = (List) dao.select(conn, reqBO);
        if (list.size() > 0) {
            TemptSetupManageGroup[] resultArray = new TemptSetupManageGroup[list.size()];
            for (int record = 0; record < list.size(); record++) {
                TemptSetupManageGroup result = new TemptSetupManageGroup();

                TemptSetupValDispRelInfoGetBO temptSetupValDispRelInfoGetBO
                        = (TemptSetupValDispRelInfoGetBO) list.get(record);
                // 吸･吹フラグ
                result.setSuHuFlg(temptSetupValDispRelInfoGetBO.getSuHuFlg());
                // 下限値
                result.setLowlim(temptSetupValDispRelInfoGetBO.getLowlim());
                // 上限値
                result.setHiglim(temptSetupValDispRelInfoGetBO.getHiglim());
                resultArray[record] = result;
            }

            // 温度設定値繰り返し数
            replyBO.setTemptSetupManageGroupNum(resultArray.length);
            // 温度設定値情報
            replyBO.setTemptSetupManageGroup(resultArray);
        } else {
            //  該当データ無しの場合
            // エラー情報を設定
            replyCommonBO.setDialogMessageId(NODATA_MESSAGE);
            replyCommonBO.setDialogMessage(
                            MessageHandlerUtil.getMessage(NODATA_MESSAGE));
            throw new EscapeBusinessComponentException();
        }
    }


    /**
     * <p>[概 要] 運転状態取得タイマ間隔を設定します。</p>
     * <p>[詳 細] 運転状態取得タイマ間隔を取得し、応答パラメータに設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param replyBO 個別パラメータ（応答）
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void setOpeStatGetTimeInt(DBConnection conn,
            ReplyMACSAirconScrInitDispParamBO replyBO)
            throws SQLException {

        // 運転状態取得タイマ間隔の取得
        int timeInt = MultipurpCodeManager.getTimerProperty(conn,
                        MultipurpCodeManager.CONTROL_FUNC_GET_INTERVAL,
                        CODEPROP_TIMEINT_OPESTATGET,
                        MultipurpCodeManager.CODE_PROP1,
                        DEFAULT_OPESTATGET_TIMERINT);

        replyBO.setUntnJyotaiSyutokuTimer(timeInt);
    }


    /**
     * <p>[概 要] MACS空調温度設定値取得タイマ間隔を設定します。</p>
     * <p>[詳 細] MACS空調温度設定値取得タイマ間隔を取得し、応答パラメータに設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param replyBO 個別パラメータ（応答）
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void setTemptSetupValTimeInt(DBConnection conn,
            ReplyMACSAirconScrInitDispParamBO replyBO)
            throws SQLException {

        // MACS空調温度設定値取得タイマ間隔の取得
        int timeInt = MultipurpCodeManager.getTimerProperty(conn,
                        MultipurpCodeManager.CONTROL_FUNC_GET_INTERVAL,
                        CODEPROP_TIMEINT_TEMPTSETUPVAL,
                        MultipurpCodeManager.CODE_PROP1,
                        DEFAULT_TEMPTSETUPVAL_TIMERINT);

        replyBO.setOndoJyohoSyutoku(timeInt);
    }


    /**
     * <p>[概 要] 遠隔制御項目を設定します。</p>
     * <p>[詳 細] 遠隔制御項目を取得し、応答パラメータに設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param replyCommonBO 共通パラメータ（応答）
     * @param replyBO 個別パラメータ（応答）
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void setSeigyoKomoku(DBConnection conn,
            AbstractMACSAirconRemoteCtrlComponentReplyParamBO replyCommonBO,
            ReplyMACSAirconScrInitDispParamBO replyBO) throws SQLException,
            EscapeBusinessComponentException {

        // 遠隔制御項目の取得
        Iterator it = MultipurpCodeManager.getMultipurpCodeIt(conn,
                        MultipurpCodeManager.REMOTE_CTRL_ITEM);
        if (it != null) {
            List list = new ArrayList();
            while (it.hasNext()) {
                HashMap data = (HashMap) it.next();
                String codeProp = (String) data.get(MultipurpCodeManager.CODE_PROP);
                if ((CODEPROP_SEIGYOKOMOKU_OPERATION).compareTo(codeProp) <= 0) {
                    // コード値が"運転(3)"以上の場合
                    SeigyoKomokuGroup group = new SeigyoKomokuGroup();
                    group.setSeigyokomokuVal(codeProp);
                    group.setSeigyokomoku((String) data.get(MultipurpCodeManager.CODE_PROP_NM));
                    group.setSeigyokomokuCd1((String) data.get(MultipurpCodeManager.CODE_PROP1));
                    group.setSeigyokomokuCd2((String) data.get(MultipurpCodeManager.CODE_PROP2));
                    list.add(group);
                }
            }
            replyBO.setSeigyoKomokuGroup((SeigyoKomokuGroup[]) list.toArray(new SeigyoKomokuGroup[0]));
        } else {
            //  該当データ無しの場合
            // エラー情報を設定
            replyCommonBO.setDialogMessageId(NODATA_MESSAGE);
            replyCommonBO.setDialogMessage(
                            MessageHandlerUtil.getMessage(NODATA_MESSAGE));
            throw new EscapeBusinessComponentException();
        }
    }


    /**
     * <p>[概 要] MACS装置判定区分を設定します。</p>
     * <p>[詳 細] MACS装置判定区分を取得し、応答パラメータに設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param replyCommonBO 共通パラメータ（応答）
     * @param replyBO 個別パラメータ（応答）
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void setMacsSotiKbn(DBConnection conn,
            AbstractMACSAirconRemoteCtrlComponentReplyParamBO replyCommonBO,
            ReplyMACSAirconScrInitDispParamBO replyBO)
            throws SQLException, EscapeBusinessComponentException {

        // 応答パラメータより装置区分CDを取得
        int sotikbnCd = replyBO.getSotikbnCd();

        // MACS装置判定区分の取得
        String macsSotiKbn = MultipurpCodeManager.getMultipurpCode(conn,
                        MultipurpCodeManager.MACS_EQUIPMENT_JUDGE_KBN,
                        Integer.toString(sotikbnCd), MultipurpCodeManager.CODE_PROP1);
        if (macsSotiKbn != null) {
            replyBO.setMacsSotiKbn(macsSotiKbn);
        } else {
            //  該当データ無しの場合
            // エラー情報を設定
            replyCommonBO.setDialogMessageId(NODATA_MESSAGE);
            replyCommonBO.setDialogMessage(
                            MessageHandlerUtil.getMessage(NODATA_MESSAGE));
            throw new EscapeBusinessComponentException();
        }
    }


    /**
     * <p>[概 要] 運転状態項目を設定します。</p>
     * <p>[詳 細] 運転状態項目を取得し、応答パラメータに設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param replyCommonBO 共通パラメータ（応答）
     * @param replyBO 個別パラメータ（応答）
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void setOpeStatKomoku(DBConnection conn,
            AbstractMACSAirconRemoteCtrlComponentReplyParamBO replyCommonBO,
            ReplyMACSAirconScrInitDispParamBO replyBO)
            throws SQLException, EscapeBusinessComponentException {

        // 運転状態項目の取得
        Iterator it = MultipurpCodeManager.getMultipurpCodeIt(conn, MultipurpCodeManager.OPE_STAT_ITEM);
        if (it != null) {
            List list = new ArrayList();
            while (it.hasNext()) {
                HashMap data = (HashMap) it.next();
                OpeStatKomokuGroup group = new OpeStatKomokuGroup();
                group.setUntenJyotaiKomokuCd((String) data.get(MultipurpCodeManager.CODE_PROP));
                group.setUntenJyotaiNm((String) data.get(MultipurpCodeManager.CODE_PROP_NM));
                group.setDispTargetSeigyoKomokuCd((String) data.get(MultipurpCodeManager.CODE_PROP2));
                list.add(group);
            }
            replyBO.setOpeStatKomokuGroup((OpeStatKomokuGroup[]) list.toArray(new OpeStatKomokuGroup[0]));
        } else {
            //  該当データ無しの場合
            // エラー情報を設定
            replyCommonBO.setDialogMessageId(NODATA_MESSAGE);
            replyCommonBO.setDialogMessage(
                            MessageHandlerUtil.getMessage(NODATA_MESSAGE));
            throw new EscapeBusinessComponentException();
        }
    }


    /**
     * <p>[概 要] シリアル制御結果を設定します。</p>
     * <p>[詳 細] シリアル制御結果を取得し、応答パラメータに設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param userId ユーザID
     * @param reqBO シリアル制御結果の取得格納オブジェクト
     * @param replyCommonBO 共通パラメータ（応答）
     * @param replyBO 個別パラメータ（応答）
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void setRemoteCtrlResult(DBConnection conn, String userId,
            MACSAirconRemoteCtrlResultSerialCtrlGetBO reqBO,
            AbstractMACSAirconRemoteCtrlComponentReplyParamBO replyCommonBO,
            ReplyMACSAirconScrInitDispParamBO replyBO)
            throws SQLException, EscapeBusinessComponentException {

        // シリアル制御結果の取得
        MACSAirconRemoteCtrlResultSerialCtrlGetDAO dao
                = new MACSAirconRemoteCtrlResultSerialCtrlGetDAO(userId);
        List serialCtrlList = (List) dao.select(conn, reqBO);
        if (serialCtrlList.size() > 0) {
            List groupList = new ArrayList();

            String unitNo = "  ";
            //CWK2-0042MA 追加開始
            Timestamp time = null;
            //CWK2-0042MA 追加終了
            for (int i = 0; i < serialCtrlList.size(); i++) {
                MACSAirconRemoteCtrlResultSerialCtrlGetBO result
                        = (MACSAirconRemoteCtrlResultSerialCtrlGetBO) serialCtrlList.get(i);
                MACSAirconCtrlRsltGroup group = new MACSAirconCtrlRsltGroup();

                //CWK2-0042MA 削除開始
//                // 同一ユニット番号の場合は処理を行わない
//                if (!unitNo.equals(result.getUnitNo())) {
                //CWK2-0042MA 削除終了

                    // シリアル制御エラーの場合
                    if (result.getErrorCd().equals(ErrorCdConstants.SERIAL_CONTROL_IMPOSSIBLE)) {

                        //CWK2-0042MA 追加開始
                        // 同一ユニット番号の場合は処理を行わない
                        if (!unitNo.equals(result.getUnitNo())) {
                        //CWK2-0042MA 追加終了

                            // MACS空調制御結果
                            group.setMacsSeigyok(result.getErrorCd());
                            // MACS空調遠隔制御結果ID
                            group.setMacsSeigyokId(result.getMacsSeigyokId());
                            // 時計情報
                            group.setTime(result.getTime());
                            // MACS空調制御エラー内容
                            String[] messageNaiyo = {result.getZoneNo(), result.getUnitNo(),
                                    result.getSeigyofukainfoNm()};
                            String errorNaiyo = MessageHandlerUtil.getMessage(
                                    CTRL_ERROR_MESSAGE1, messageNaiyo);
                            group.setMacsSeigyoErrorNaiyo(errorNaiyo);
                            groupList.add(group);

                        //CWK2-0042MA 追加開始
                        unitNo = result.getUnitNo();
                        }
                        //CWK2-0042MA 追加終了

                    // MURE無応答の場合
                    } else if (result.getErrorCd().equals(ErrorCdConstants.MURE_RES_NONE)) {
                        // MACS空調制御結果
                        group.setMacsSeigyok(result.getErrorCd());
                        // MACS空調遠隔制御結果ID
                        group.setMacsSeigyokId(result.getMacsSeigyokId());
                        String errorNaiyo = MessageHandlerUtil.getMessage(
                                SOTI_ABNORMAl_ERROR, new String[]{result.getMessageNyu()});
                        group.setMacsSeigyoErrorNaiyo(errorNaiyo);
                        groupList.add(group);

                    //CWK2-0042MA 追加開始
                    // 上記以外の場合
                    } else {

                        // MACS空調制御結果
                        group.setMacsSeigyok(result.getErrorCd());
                        // MACS空調遠隔制御結果ID
                        group.setMacsSeigyokId(result.getMacsSeigyokId());
                        String errorNaiyo = MessageHandlerUtil.getMessage(
                                REQUEST_EQUIPCTRL_WARNING, new String[]{result.getMessageNyu()});
                        group.setMacsSeigyoErrorNaiyo(errorNaiyo);
                        groupList.add(group);
                    //CWK2-0042MA 追加終了

                    }

                    //CWK2-0042MA 修正開始
//                    // CWK2-0168 SI4 追加開始
//                    replyBO.setBeforeGetTime(result.getTime());
//                    // CWK2-0168 SI4 追加終了
                    if (time == null || time.compareTo(result.getTime()) < 0) {
                        time = result.getTime();
                    }
                    //CWK2-0042MA 修正終了

                    //CWK2-0042MA 削除開始
//                    unitNo = result.getUnitNo();
//                }
                    //CWK2-0042MA 削除終了
            }
            //CWK2-0042MA 追加開始
            // 取得レコードの最新時計情報を設定
            replyBO.setBeforeGetTime(time);
            //CWK2-0042MA 追加終了

            // MACS空調制御結果情報
            replyBO.setMacsAirconCtrlRsltGroup((MACSAirconCtrlRsltGroup[])
                    groupList.toArray(new MACSAirconCtrlRsltGroup[0]));
            // MACS空調制御結果情報繰り返し数
            replyBO.setMacsAirconCtrlRsltGroupNum(groupList.size());
        }

        // CWK2-0168 SI4 追加開始
        // 前回実行日時
        if (replyBO.getBeforeGetTime() == null) {
            // 前回実行日時を取得できない場合
            if (reqBO.getBeforeGetTime() == null) {
                // 前回実行日時（検索条件）がNULLの場合
                replyBO.setBeforeGetTime(new Timestamp(System.currentTimeMillis()));
            } else {
                // 前回実行日時（検索条件）が上記以外の場合
                replyBO.setBeforeGetTime(reqBO.getBeforeGetTime());
            }
        //CWK2-0042MA 追加開始
        } else {
            // 前回実行日時を取得できない場合
            if (reqBO.getBeforeGetTime() != null) {
                if (reqBO.getBeforeGetTime().compareTo(replyBO.getBeforeGetTime()) > 0) {
                    replyBO.setBeforeGetTime(reqBO.getBeforeGetTime());
                }
            }
        //CWK2-0042MA 追加終了
        }
        // CWK2-0168 SI4 追加終了
    }


    /**
     * <p>[概 要] MURE要求中情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @param conn DBConnectionオブジェクト
     * @param userId ユーザID
     * @param reqBO MURE要求中情報の取得格納オブジェクト
     * @param replyBO 個別パラメータ（応答）
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    //CWK2-0174PT2 修正開始
//    private void setMUREReqInfoResult(DBConnection conn, String userId, long youkyukId,
//            ReplyMACSAirconScrInitDispParamBO replyBO)
//            throws SQLException, EscapeBusinessComponentException {
    private void setMUREReqInfoResult(DBConnection conn, String userId, MUREReqInfoGetBO reqBO,
            ReplyMACSAirconScrInitDispParamBO replyBO)
            throws SQLException, EscapeBusinessComponentException {
    //CWK2-0174PT2 修正終了

        //CWK2-0174PT2 修正開始
        // MURE要求中情報の取得
//        MUREReqInfoGetBO bo = new MUREReqInfoGetBO();

//        // 要求管理ID
//        bo.setYoukyukId(youkyukId);
        //CWK2-0174PT2 修正終了

        MUREReqInfoGetDAO dao = new MUREReqInfoGetDAO(userId);

        //CWK2-0174PT2 修正開始
//        List mureReqInfoList = (List) dao.select(conn, bo);
        List mureReqInfoList = (List) dao.select(conn, reqBO);
        //CWK2-0174PT2 修正終了

        if (mureReqInfoList.size() > 0) {
            List groupList = new ArrayList();

            //CWK2-0174PT2 追加開始
            replyBO.setCtrlReqStatFlg(true);
            //CWK2-0174PT2 追加終了

            for (int i = 0; i < mureReqInfoList.size(); i++) {
                MUREReqInfoGetBO result = (MUREReqInfoGetBO) mureReqInfoList.get(i);
                CtrlReqStatGroup group = new CtrlReqStatGroup();

                group.setZoneNo(result.getZoneNo());
                group.setUnitNo(result.getUnitNo());
                group.setContlKbn(result.getContlKbn());
                //CWK2-0174PT2 修正開始
                group.setErrorCd(result.getErrorCd());
                group.setOndoSet(result.getOndoSet());
                //CWK2-0174PT2 修正終了

                groupList.add(group);
            }

            // MACS空調制御結果情報
            replyBO.setCtrlReqStatGroup((CtrlReqStatGroup[])
                    groupList.toArray(new CtrlReqStatGroup[0]));
        }
    }

    /**
     * <p>[概 要] 特異情報有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/12/10 v3_2-365 追加。</p>
     * @param conn ＤＢコネクション
     * @param userId ユーザID
     * @param replyBO 個別パラメータ（応答）
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void setSingularInfoUm(DBConnection conn,
            String userId,
            ReplyMACSAirconScrInitDispParamBO replyBO)
    throws SQLException {

        // パラメータ生成
        SingularInfoUmGetBO bo = new SingularInfoUmGetBO();
        bo.setUserId(userId);
        bo.setEigyoCd(replyBO.getEigyoCd());
        bo.setScCd(replyBO.getScCd());
        bo.setBillId(replyBO.getBillId());
        bo.setSotiId(replyBO.getSotiId());

        // ビル特異情報有無を取得する
        replyBO.setBillTokuiUmFlg(SingularInfoUmGetUtil.getBillSingularInfoUm(conn, bo));
        // 設備特異情報有無を取得する
        replyBO.setSotiTokuiUmFlg(SingularInfoUmGetUtil.getEquipSingularInfoUm(conn, bo));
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
 * $Log: MACSAirconScrInitDispBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

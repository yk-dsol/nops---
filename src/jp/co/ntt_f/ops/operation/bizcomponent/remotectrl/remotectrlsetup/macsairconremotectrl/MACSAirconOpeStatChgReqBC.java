package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.rmi.AbstractRmiCheckBusinessComponent;
import jp.co.ntt_f.ops.common.constants.ContlKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.HWebFlgConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrloutsdconnect.MacsAirconRemoteCtrlAcceptBC;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrloutsdconnect.MacsAirconSerialCtrlReplyBO;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrloutsdconnect.MacsAirconSerialCtrlReqBO;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrloutsdconnect.MacsAirconSerialCtrlReqGroup;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrloutsdconnect.MacsAirconSerialCtrlReqGroupGroup;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 空調運転状態変更要求処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] 2006/2/24 CWK2-0089 SI3 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 * @author 2006/2/24 藤本 薫 CWK2-0089 SI3 JTEST改善
 */
public final class MACSAirconOpeStatChgReqBC
        extends AbstractRmiCheckBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MACSAirconOpeStatChgReqBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＭＡＣＳ空調遠隔制御";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(MACSAirconOpeStatChgReqBC.class);

    /**
     * 制御項目が実行できない場合に出力する画面用メッセージＩＤです。
     */
    public static final String CTRL_EXECUTE_ERROR = "CD04003";

    /**
     * 選択している制御が実行できない場合に出力する画面用メッセージＩＤです。
     */
    public static final String CTRL_EXECUTE_UNABLE = "CD04015";

    /**
     * 該当データ無しの場合に出力する画面用メッセージＩＤです。
     */
    public static final String NODATA_ERROR = "CZ00106";

    /**
     * 遠隔制御項目CD（運転）です。
     */
    public static final String REMOTE_CTRL_ITEM_CD_OPERATION = "3";

    /**
     * 遠隔制御項目CD（停止）です。
     */
        public static final String REMOTE_CTRL_ITEM_CD_STOP = "4";

    /**
     * 遠隔制御項目CD（リセット）です。
     */
    public static final String REMOTE_CTRL_ITEM_CD_RESET = "5";


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MACSAirconOpeStatChgReqBC(BusinessComponentContext context) {

        super(context);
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

        ReqMACSAirconOpeStatChgReqParamBO reqBO
                = (ReqMACSAirconOpeStatChgReqParamBO)
                context.get(ReqMACSAirconOpeStatChgReqParamBO.PARAM_KEY);

        if (MHH.isDebug()) {
            MHH.debug("空調運転状態変更要求処理（開始）");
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

        ReplyMACSAirconOpeStatChgReqParamBO replyBO
                = (ReplyMACSAirconOpeStatChgReqParamBO)
                context.get(ReplyMACSAirconOpeStatChgReqParamBO.PARAM_KEY);

        if (MHH.isDebug()) {
            MHH.debug("空調運転状態変更要求処理（終了）");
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
        AbstractMACSAirconRemoteCtrlComponentReqParamBO reqCommonBO
                = (AbstractMACSAirconRemoteCtrlComponentReqParamBO)
                context.get(ReqMACSAirconOpeStatChgReqParamBO.PARAM_KEY);
        // 共通パラメータ（応答）
        AbstractMACSAirconRemoteCtrlComponentReplyParamBO replyCommonBO
                = (AbstractMACSAirconRemoteCtrlComponentReplyParamBO)
                context.get(ReplyMACSAirconOpeStatChgReqParamBO.PARAM_KEY);
        // 個別パラメータ（要求）
        ReqMACSAirconOpeStatChgReqParamBO reqBO
                = (ReqMACSAirconOpeStatChgReqParamBO)
                context.get(ReqMACSAirconOpeStatChgReqParamBO.PARAM_KEY);

        /*
         * 制御項目コード取得
         */
        setRemoteCtrlItemCd(reqBO, context);

        /*
         * 制御項目存在チェック
         */
        // CWK2-0089 SI3 修正開始
        try {
            for (int i = 0; i < reqBO.getOpeStatCtrlGroupNum() && i < reqBO.getOpeStatCtrlGroup().length; i++) {
                // conditionBO
                CtrlItemExistConfirmBO ctrlItemExistConfirmBO = new CtrlItemExistConfirmBO();
                // 監視装置ID
                ctrlItemExistConfirmBO.setSotiId(reqBO.getSotiId());
                // 制御項目CD
                ctrlItemExistConfirmBO.setSeigyokomokuCd(reqBO.getOpeStatCtrlGroup()[i].getSeigyokomokuCd());

                List resultList = null;

                // DAO
                CtrlItemExistConfirmDAO ctrlItemExistConfirmDAO
                        = new CtrlItemExistConfirmDAO(reqCommonBO.getUserId());
                resultList = (List) ctrlItemExistConfirmDAO.select(conn, ctrlItemExistConfirmBO);

                // エラー判定
                if (resultList.size() <= 0) {
                    // 取得できなかった場合
                    // 保守Web識別フラグ
                    if (reqBO.getHwebFlg() == HWebFlgConstants.FLAG_ON) {
                        // 保守支援Ｗｅｂの場合
                        // ステータス（異常）
                        replyCommonBO.setStatus(
                                AbstractMACSAirconRemoteCtrlComponentReplyParamBO.STAT_ERROR);
                        // エラー内容（システム異常）
                        replyCommonBO.setErrorNaiyo(
                                AbstractMACSAirconRemoteCtrlComponentReplyParamBO.ERRORNAIYO_SYSTEMERROR);
                        throw new EscapeBusinessComponentException();
                    } else {
                        // 上記以外（設備監視）
                        // 処理結果（異常）
                        replyCommonBO.setProcessResult(ProcessResultConstants.ERROR);
                        // メッセージＩＤ（CD04015）
                        replyCommonBO.setDialogMessageId(CTRL_EXECUTE_UNABLE);
                        // メッセージ
                        replyCommonBO.setDialogMessage(MessageHandlerUtil.getMessage(CTRL_EXECUTE_UNABLE));
                        return;
                    }
                }
            }

            /*
             * ＭＡＣＳ空調遠隔制御（外部接続）
             * 空調運転状態変更要求電文
             */
            MacsAirconSerialCtrlReqBO macsAirconSerialCtrlReqBO = new MacsAirconSerialCtrlReqBO();
            // 東西OPC識別CD
            macsAirconSerialCtrlReqBO.setOpcSbtCd(reqCommonBO.getOpcSbtCd());
            // ユーザID
            macsAirconSerialCtrlReqBO.setUserId(reqCommonBO.getUserId());
            // 個人ユーザID
            macsAirconSerialCtrlReqBO.setPersonalUserId(reqCommonBO.getPersonalUserId());
            // 個人氏名（漢字）
            macsAirconSerialCtrlReqBO.setPersonalUserName(reqCommonBO.getPersonalUserName());
            // 会社名
            macsAirconSerialCtrlReqBO.setCompanyNm(reqCommonBO.getCompanyNm());
            // 部署名
            macsAirconSerialCtrlReqBO.setBusyoNm(reqCommonBO.getBusyoNm());
            // 端末管理ID
            macsAirconSerialCtrlReqBO.setTermId(reqCommonBO.getTermId());
            // ユーザ区分CD
            macsAirconSerialCtrlReqBO.setUserKbnCd(reqCommonBO.getUserKbnCd());
            // 送信元機能ID
            macsAirconSerialCtrlReqBO.setSenderFunctionId(reqCommonBO.getSenderFunctionId());
            // 送信元機能名
            macsAirconSerialCtrlReqBO.setSenderFunctionName(reqCommonBO.getSenderFunctionName());
            // 送信元IPアドレス
            macsAirconSerialCtrlReqBO.setSenderIpAddress(reqCommonBO.getSenderIpAddress());
            // 振分区分（ＭＡＣＳ空調シリアル制御要求）
            macsAirconSerialCtrlReqBO.setDistrbDiv(MacsAirconSerialCtrlReqBO.DISTRB_DIV);
            // 装置区分ＣＤ
            macsAirconSerialCtrlReqBO.setSotikbnCd(reqBO.getSotikbnCd());
            // 要求管理ＩＤ
            macsAirconSerialCtrlReqBO.setYoukyukId(reqBO.getYoukyukId());
            // 監視装置ＩＤ
            macsAirconSerialCtrlReqBO.setSotiId(reqBO.getSotiId());
            // 保守Web識別フラグ
            macsAirconSerialCtrlReqBO.setHwebFlg(reqBO.getHwebFlg());
            // 制御区分（シリアルＭＡＣＳ）
            macsAirconSerialCtrlReqBO.setContlKbn(ContlKbnCdConstants.SERIAL_MACS);
            // デバイスフラグ
            macsAirconSerialCtrlReqBO.setDivSbtFlag(reqBO.getDivSbtFlag());
            // グループ
            macsAirconSerialCtrlReqBO.setGroup(getZoneInfoGroup(reqBO, context));
            // ゾーン情報繰り返し数
            macsAirconSerialCtrlReqBO.setZoneInfoNum(macsAirconSerialCtrlReqBO.getGroup().length);
            context.put(MacsAirconSerialCtrlReqBO.PARAM_KEY, macsAirconSerialCtrlReqBO);

            try {
                // コンポーネント実行
                MacsAirconRemoteCtrlAcceptBC macsAirconRemoteCtrlAcceptBC
                        = new MacsAirconRemoteCtrlAcceptBC(context);
                macsAirconRemoteCtrlAcceptBC.action();
            } catch (EscapeBusinessComponentException e) {
                throw new BusinessComponentException(e.getMessage(), e);
            }

            // 空調運転状態変更応答電文
            MacsAirconSerialCtrlReplyBO macsAirconSerialCtrlReplyBO
                    = (MacsAirconSerialCtrlReplyBO) context.get(MacsAirconSerialCtrlReplyBO.PARAM_KEY);

            // 処理結果
            if (!MacsAirconSerialCtrlReplyBO.STATUS_NORMAL.equals(macsAirconSerialCtrlReplyBO.getStatus())) {
                // （異常）の場合
               doHandleError(macsAirconSerialCtrlReplyBO, context);

                throw new EscapeBusinessComponentException();
            }

            // 制御結果の登録
            for (int i = 0; i < reqBO.getOpeStatCtrlGroupNum() && i < reqBO.getOpeStatCtrlGroup().length; i++) {
                /*
                 * ＭＡＣＳ空調遠隔制御設定を取得
                 */
                // conditionBO
                MACSAirconRemoteCtrlSetupGetBO macsAirconRemoteCtrlSetupGetBO
                        = new MACSAirconRemoteCtrlSetupGetBO();
                // 要求管理ID
                macsAirconRemoteCtrlSetupGetBO.setYoukyukId(reqBO.getYoukyukId());
                // ゾーン番号
                macsAirconRemoteCtrlSetupGetBO.setZoneNo(reqBO.getOpeStatCtrlGroup()[i].getZoneNo());
                // ユニット番号
                macsAirconRemoteCtrlSetupGetBO.setUnitNo(reqBO.getOpeStatCtrlGroup()[i].getUnitNo());

                List resultList = null;

                // DAO
                MACSAirconRemoteCtrlSetupGetDAO macsAirconRemoteCtrlSetupGetDAO
                        = new MACSAirconRemoteCtrlSetupGetDAO(reqCommonBO.getUserId());
                resultList = (List) macsAirconRemoteCtrlSetupGetDAO.select(conn, macsAirconRemoteCtrlSetupGetBO);

                // エラー判定
                if (resultList.size() <= 0) {
                    // 取得できなかった場合
                    // 保守Web識別フラグ
                    if (reqBO.getHwebFlg() == HWebFlgConstants.FLAG_ON) {
                        // 保守支援Ｗｅｂの場合
                        // ステータス（異常）
                        replyCommonBO.setStatus(
                                AbstractMACSAirconRemoteCtrlComponentReplyParamBO.STAT_ERROR);
                        // エラー内容（システム異常）
                        replyCommonBO.setErrorNaiyo(
                                AbstractMACSAirconRemoteCtrlComponentReplyParamBO.ERRORNAIYO_SYSTEMERROR);
                    } else {
                        // 上記以外（設備監視）
                        // 処理結果（異常）
                        replyCommonBO.setProcessResult(ProcessResultConstants.ERROR);
                        // メッセージＩＤ（CZ00106）
                        replyCommonBO.setDialogMessageId(NODATA_ERROR);
                        // メッセージ
                        replyCommonBO.setDialogMessage(MessageHandlerUtil.getMessage(NODATA_ERROR));
                    }

                    throw new EscapeBusinessComponentException();
                }

                // result
                MACSAirconRemoteCtrlSetupGetBO resultBO = (MACSAirconRemoteCtrlSetupGetBO) resultList.get(0);

                /*
                 * ＭＡＣＳ空調遠隔制御結果の登録
                 */
                // conditionBO
                MACSAirconRemoteCtrlResultEntryBO macsAirconRemoteCtrlResultEntryBO
                        = new MACSAirconRemoteCtrlResultEntryBO();
                // MACS空調遠隔制御結果ID（シーケンスより取得）
                macsAirconRemoteCtrlResultEntryBO.setMacsSeigyokId(
                        OracleSequenceGenerator.nextLongValue(conn, "A_MACS_SEIGYOK_ID_SEQ"));
                // MACS空調遠隔制御設定ID
                macsAirconRemoteCtrlResultEntryBO.setMacsSeigyosId(resultBO.getMacsSeigyosId());
                // レコード更新者
                macsAirconRemoteCtrlResultEntryBO.setRecUpdateId(reqCommonBO.getUserId());

                // DAO
                MACSAirconRemoteCtrlResultEntryDAO macsAirconRemoteCtrlResultEntryDAO
                        = new MACSAirconRemoteCtrlResultEntryDAO(reqCommonBO.getUserId());
                macsAirconRemoteCtrlResultEntryDAO.insert(conn, macsAirconRemoteCtrlResultEntryBO);
            }

            // 個別パラメータ（応答）
            // なし

            // 共通パラメータ（応答）
            // 処理結果（正常）
            replyCommonBO.setProcessResult(ProcessResultConstants.NORMAL);
            // ステータス（正常）
            replyCommonBO.setStatus(AbstractMACSAirconRemoteCtrlComponentReplyParamBO.STAT_SUCCESS);
            // エラー内容（システム異常）
            replyCommonBO.setErrorNaiyo(
                    AbstractMACSAirconRemoteCtrlComponentReplyParamBO.ERRORNAIYO_SUCCESS);

        } catch (SQLException e) {
            // データベースアクセスエラー

            throw new BusinessComponentException(e.getMessage(), e);
        }
        // CWK2-0089 SI3 修正終了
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
     * <p>[概 要] エラー時の処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param replyBO 空調運転状態変更応答電文
     * @param context コンテキスト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void doHandleError(MacsAirconSerialCtrlReplyBO replyBO, BusinessComponentContext context)
            throws BusinessComponentException {

        // 共通パラメータ（応答）
        AbstractMACSAirconRemoteCtrlComponentReplyParamBO replyCommonBO
                = (AbstractMACSAirconRemoteCtrlComponentReplyParamBO)
                context.get(ReplyMACSAirconOpeStatChgReqParamBO.PARAM_KEY);
        // 個別パラメータ（要求）
        ReqMACSAirconOpeStatChgReqParamBO reqBO
                = (ReqMACSAirconOpeStatChgReqParamBO)
                context.get(ReqMACSAirconOpeStatChgReqParamBO.PARAM_KEY);

        // 保守Web識別フラグ
        if (reqBO.getHwebFlg() == HWebFlgConstants.FLAG_ON) {
            // （保守支援Ｗｅｂ）の場合
            // ステータス（異常）
            replyCommonBO.setStatus(
                    AbstractMACSAirconRemoteCtrlComponentReplyParamBO.STAT_ERROR);
            // エラー内容（システム異常）
            replyCommonBO.setErrorNaiyo(
                    AbstractMACSAirconRemoteCtrlComponentReplyParamBO.ERRORNAIYO_SYSTEMERROR);
        } else {
            // （設備監視）の場合
            // 処理結果（異常）
            replyCommonBO.setProcessResult(ProcessResultConstants.ERROR);
            // メッセージＩＤ（CD04003）
            replyCommonBO.setDialogMessageId(CTRL_EXECUTE_ERROR);
            // メッセージ
            replyCommonBO.setDialogMessage(MessageHandlerUtil.getMessage(CTRL_EXECUTE_ERROR));
        }
    }


    /**
     * <p>[概 要] 制御項目CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqBO 個別パラメータ（要求）
     * @param context コンテキスト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void setRemoteCtrlItemCd(ReqMACSAirconOpeStatChgReqParamBO reqBO,
            BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        // DBコネクション
        DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);
        // 共通パラメータ（応答）
        AbstractMACSAirconRemoteCtrlComponentReplyParamBO replyCommonBO
                = (AbstractMACSAirconRemoteCtrlComponentReplyParamBO)
                context.get(ReplyMACSAirconOpeStatChgReqParamBO.PARAM_KEY);

        /*
         * 制御項目、制御項目コードを取得
         */
        String[] itemNm = new String[3];
        int[] itemCd = new int[3];
        int[] itemCdMax = new int[3];
        int[] itemCdMin = new int[3];

        Iterator multipurpCodeManagerIT = null;
        try {
        // 汎用コードマネージャー
        multipurpCodeManagerIT
                = MultipurpCodeManager.getMultipurpCodeIt(conn, MultipurpCodeManager.REMOTE_CTRL_ITEM);
        } catch (SQLException e) {
            // データベースアクセスエラー

            throw new BusinessComponentException(e.getMessage(), e);
        }

        // エラー判定
        if (multipurpCodeManagerIT != null) {
            // 取得できた場合
            while (multipurpCodeManagerIT.hasNext()) {
                HashMap map = (HashMap) multipurpCodeManagerIT.next();
                // 遠隔制御項目CD
                if (REMOTE_CTRL_ITEM_CD_OPERATION
                        .equals(map.get(MultipurpCodeManager.CODE_PROP))) {
                    // （運転）の場合
                    // 遠隔制御項目
                    itemNm[0] = (String) map.get(MultipurpCodeManager.CODE_PROP_NM);
                    // 遠隔制御項目CD
                    itemCd[0] = Integer.parseInt((String) map.get(MultipurpCodeManager.CODE_PROP));
                    // 制御項目CD（最小値）
                    itemCdMin[0] = Integer.parseInt((String) map.get(MultipurpCodeManager.CODE_PROP1));
                    // 制御項目CD（最大値）
                    itemCdMax[0] = Integer.parseInt((String) map.get(MultipurpCodeManager.CODE_PROP2));
                } else if (REMOTE_CTRL_ITEM_CD_STOP
                        .equals(map.get(MultipurpCodeManager.CODE_PROP))) {
                    // （停止）の場合
                    // 遠隔制御項目
                    itemNm[1] = (String) map.get(MultipurpCodeManager.CODE_PROP_NM);
                    // 遠隔制御項目CD
                    itemCd[1] = Integer.parseInt((String) map.get(MultipurpCodeManager.CODE_PROP));
                    // 制御項目CD（最小値）
                    itemCdMin[1] = Integer.parseInt((String) map.get(MultipurpCodeManager.CODE_PROP1));
                    // 制御項目CD（最大値）
                    itemCdMax[1] = Integer.parseInt((String) map.get(MultipurpCodeManager.CODE_PROP2));
                } else if (REMOTE_CTRL_ITEM_CD_RESET
                        .equals(map.get(MultipurpCodeManager.CODE_PROP))) {
                    // （リセット）の場合
                    // 遠隔制御項目
                    itemNm[2] = (String) map.get(MultipurpCodeManager.CODE_PROP_NM);
                    // 遠隔制御項目CD
                    itemCd[2] = Integer.parseInt((String) map.get(MultipurpCodeManager.CODE_PROP));
                    // 制御項目CD（最小値）
                    itemCdMin[2] = Integer.parseInt((String) map.get(MultipurpCodeManager.CODE_PROP1));
                    // 制御項目CD（最大値）
                    itemCdMax[2] = Integer.parseInt((String) map.get(MultipurpCodeManager.CODE_PROP2));
                }
            }
        } else {
            // 取得できなかった場合
            // 保守Web識別フラグ
            if (reqBO.getHwebFlg() == HWebFlgConstants.FLAG_ON) {
                // 保守支援Ｗｅｂの場合
                // ステータス（異常）
                replyCommonBO.setStatus(
                        AbstractMACSAirconRemoteCtrlComponentReplyParamBO.STAT_ERROR);
                // エラー内容（システム異常）
                replyCommonBO.setErrorNaiyo(
                        AbstractMACSAirconRemoteCtrlComponentReplyParamBO.ERRORNAIYO_SYSTEMERROR);
            } else {
                // 上記以外（設備監視）
                // 処理結果（異常）
                replyCommonBO.setProcessResult(ProcessResultConstants.ERROR);
                // メッセージＩＤ（CZ00106）
                replyCommonBO.setDialogMessageId(NODATA_ERROR);
                // メッセージ
                replyCommonBO.setDialogMessage(MessageHandlerUtil.getMessage(NODATA_ERROR));
            }

            throw new EscapeBusinessComponentException();
        }

        for (int i = 0; i < reqBO.getOpeStatCtrlGroupNum()
                && i < reqBO.getOpeStatCtrlGroup().length; i++) {
            // 保守Web識別フラグ
            if (reqBO.getHwebFlg() == HWebFlgConstants.FLAG_ON) {
                // （保守支援Ｗｅｂ）の場合
                // 制御項目
                int cd = reqBO.getOpeStatCtrlGroup()[i].getSeigyokomokuCd();
                for (int j = 0; j < 3; j++) {
                    // 運転、停止、リセットの制御項目
                    if (cd >= itemCdMin[j] && cd <= itemCdMax[j]) {
                        reqBO.getOpeStatCtrlGroup()[i].setSeigyokomoku(itemNm[j]);
                    }
                }
            } else {
                // （設備監視）の場合
                // 制御項目CD
                int cd = reqBO.getOpeStatCtrlGroup()[i].getSeigyokomokuCd();
                int unitNo = Integer.parseInt(reqBO.getOpeStatCtrlGroup()[i].getUnitNo());
                for (int j = 0; j < 3; j++) {
                    // 運転、停止、リセットの遠隔制御項目CD
                    if (itemCd[j] == cd) {
                        reqBO.getOpeStatCtrlGroup()[i].setSeigyokomokuCd(itemCdMin[j] + unitNo - 1);
                    }
                }
            }
        }
    }


    /**
     * <p>[概 要] ゾーン情報繰り返しを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqBO 個別パラメータ（要求）
     * @param context コンテキスト
     * @return ゾーン情報繰り返し
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private MacsAirconSerialCtrlReqGroup[] getZoneInfoGroup(ReqMACSAirconOpeStatChgReqParamBO reqBO,
            BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        // ゾーン情報の繰り返し
        List zoneList = new ArrayList();
        List unitList = new ArrayList();
        MacsAirconSerialCtrlReqGroup zoneInfo = null;
        MacsAirconSerialCtrlReqGroupGroup unitInfo = null;
        String prevZoneNo = null;
        OpeStatCtrlGroup[] opeStatCtrlGroup = reqBO.getOpeStatCtrlGroup();
        for (int i = 0; i < reqBO.getOpeStatCtrlGroupNum() && i < opeStatCtrlGroup.length; i++) {
            // ゾーン情報
            if (!opeStatCtrlGroup[i].getZoneNo().equals(prevZoneNo)) {
                // 前回と違う場合
                // 前回ありの場合
                if (zoneInfo != null) {
                    // ユニット情報繰り返し
                    zoneInfo.setGroup((MacsAirconSerialCtrlReqGroupGroup[])
                            unitList.toArray(new MacsAirconSerialCtrlReqGroupGroup[0]));
                    // ユニット情報繰り返し数
                    zoneInfo.setUnitInfoNum(zoneInfo.getGroup().length);

                    zoneList.add(zoneInfo);
                }
                zoneInfo = new MacsAirconSerialCtrlReqGroup();
                // ゾーン番号
                zoneInfo.setZoneNo(opeStatCtrlGroup[i].getZoneNo());

                prevZoneNo = opeStatCtrlGroup[i].getZoneNo();
                unitList = new ArrayList();
            }
            // ユニット情報
            unitInfo = new MacsAirconSerialCtrlReqGroupGroup();
            // ユニット番号
            unitInfo.setUnitNo(opeStatCtrlGroup[i].getUnitNo());
            // 制御項目
            unitInfo.setSeigyokomoku(opeStatCtrlGroup[i].getSeigyokomoku());
            // 制御・リレー番号
            unitInfo.setSeigyoRelayNo(opeStatCtrlGroup[i].getSeigyokomokuCd());

            unitList.add(unitInfo);
        }
        // ユニット情報
        zoneInfo.setGroup((MacsAirconSerialCtrlReqGroupGroup[])
                unitList.toArray(new MacsAirconSerialCtrlReqGroupGroup[0]));
        // ユニット情報繰り返し数
        zoneInfo.setUnitInfoNum(zoneInfo.getGroup().length);

        zoneList.add(zoneInfo);

        return (MacsAirconSerialCtrlReqGroup[]) zoneList.toArray(new MacsAirconSerialCtrlReqGroup[0]);
    }
}
/*
 * $Log: MACSAirconOpeStatChgReqBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

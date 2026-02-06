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
import jp.co.ntt_f.ops.common.constants.ContlKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.HWebFlgConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.UntnCdConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrloutsdconnect.AirconTemptSetupValChgReplyBO;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrloutsdconnect.AirconTemptSetupValChgReqBO;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrloutsdconnect.AirconTemptSetupValChgReqGroup;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrloutsdconnect.AirconTemptSetupValChgReqGroupGroup;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrloutsdconnect.MacsAirconRemoteCtrlAcceptBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 温度設定値変更要求処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] 2006/2/24 CWK2-0089 SI3 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 * @author 2006/2/24 藤本 薫 CWK2-0089 SI3 JTEST改善
 */
public final class MACSAirconTemptSetupValChgReqBC
        extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MACSAirconTemptSetupValChgReqBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＭＡＣＳ空調遠隔制御";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(MACSAirconTemptSetupValChgReqBC.class);

    /**
     * 制御項目が取得できない場合に出力する画面用メッセージＩＤです。
     */
    public static final String CODE_PROP_GET_ERROR = "CZ00106";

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
     * 遠隔制御項目（遠隔制御）です。
     */
    private static final String CODE_PROP_REMOTE_CTRL = "2";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext コンポネントコンテキスト
     */
    public MACSAirconTemptSetupValChgReqBC(BusinessComponentContext componentContext) {

        super(componentContext);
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

        ReqMACSAirconTemptSetupValChgReqParamBO reqBO
                = (ReqMACSAirconTemptSetupValChgReqParamBO)
                context.get(ReqMACSAirconTemptSetupValChgReqParamBO.PARAM_KEY);

        if (MHH.isDebug()) {
            MHH.debug("温度設定値変更要求処理（開始）");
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

        ReplyMACSAirconTemptSetupValChgReqParamBO replyBO
                = (ReplyMACSAirconTemptSetupValChgReqParamBO)
                context.get(ReplyMACSAirconTemptSetupValChgReqParamBO.PARAM_KEY);

        if (MHH.isDebug()) {
            MHH.debug("温度設定値変更要求処理（終了）");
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

        // ＤＢコネクション
        DBConnection conn
                = (DBConnection) context.get(DB_CONNECTION_KEY);
        // 共通パラメータ（要求）
        AbstractMACSAirconRemoteCtrlComponentReqParamBO reqCommonBO
                = (AbstractMACSAirconRemoteCtrlComponentReqParamBO)
                context.get(ReqMACSAirconTemptSetupValChgReqParamBO.PARAM_KEY);
        // 共通パラメータ（応答）
        AbstractMACSAirconRemoteCtrlComponentReplyParamBO replyCommonBO
                = (AbstractMACSAirconRemoteCtrlComponentReplyParamBO)
                context.get(ReplyMACSAirconTemptSetupValChgReqParamBO.PARAM_KEY);
        // 個別パラメータ（要求）
        ReqMACSAirconTemptSetupValChgReqParamBO reqBO
                = (ReqMACSAirconTemptSetupValChgReqParamBO)
                context.get(ReqMACSAirconTemptSetupValChgReqParamBO.PARAM_KEY);

        /*
         * 遠隔制御項目、制御番号の取得
         */
        // 汎用コードマスタマネージャー
        String[] seigyokomokuSeigyoNo = getSeigyokomokuSeigyoNo(reqBO, reqCommonBO, replyCommonBO, conn);
        // 遠隔制御項目
        String seigyokomoku = seigyokomokuSeigyoNo[0];
        // 制御番号
        String seigyoNo = seigyokomokuSeigyoNo[1];

        /*
         * ＭＡＣＳ空調遠隔制御（外部接続）機能
         * ＭＡＣＳ空調温度設定値変更要求電文
         */
        AirconTemptSetupValChgReqBO airconTemptSetupValChgReqBO = new AirconTemptSetupValChgReqBO();
        // 東西OPC識別CD
        airconTemptSetupValChgReqBO.setOpcSbtCd(reqCommonBO.getOpcSbtCd());
        // ユーザID
        airconTemptSetupValChgReqBO.setUserId(reqCommonBO.getUserId());
        // 個人ユーザID
        airconTemptSetupValChgReqBO.setPersonalUserId(reqCommonBO.getPersonalUserId());
        // 個人氏名（漢字）
        airconTemptSetupValChgReqBO.setPersonalUserName(reqCommonBO.getPersonalUserName());
        // 会社名
        airconTemptSetupValChgReqBO.setCompanyNm(reqCommonBO.getCompanyNm());
        // 部署名
        airconTemptSetupValChgReqBO.setBusyoNm(reqCommonBO.getBusyoNm());
        // 端末管理ID
        airconTemptSetupValChgReqBO.setTermId(reqCommonBO.getTermId());
        // ユーザ区分CD
        airconTemptSetupValChgReqBO.setUserKbnCd(reqCommonBO.getUserKbnCd());
        // 送信元機能ID
        airconTemptSetupValChgReqBO.setSenderFunctionId(reqCommonBO.getSenderFunctionId());
        // 送信元機能名
        airconTemptSetupValChgReqBO.setSenderFunctionName(reqCommonBO.getSenderFunctionName());
        // 送信元IPアドレス
        airconTemptSetupValChgReqBO.setSenderIpAddress(reqCommonBO.getSenderIpAddress());
        // 振分区分（空調温度設定値変更要求）
        airconTemptSetupValChgReqBO.setDistrbDiv(AirconTemptSetupValChgReqBO.DISTRB_DIV);
        // 装置区分CD
        airconTemptSetupValChgReqBO.setSotikbnCd(reqBO.getSotikbnCd());
        // 要求管理ID
        airconTemptSetupValChgReqBO.setYoukyukId(reqBO.getYoukyukId());
        // 監視装置ID
        airconTemptSetupValChgReqBO.setSotiId(reqBO.getSotiId());
        // 保守支援Web識別フラグ
        airconTemptSetupValChgReqBO.setHwebFlg(reqBO.getHwebFlg());
        // 制御区分（温度変更）
        airconTemptSetupValChgReqBO.setContlKbn(ContlKbnCdConstants.TEMPT_CHANGE);
        // デバイスフラグ
        airconTemptSetupValChgReqBO.setDivSbtFlag(reqBO.getDivSbtFlag());
        // ゾーン情報
        airconTemptSetupValChgReqBO.setGroup(
                getZoneInfoGroup(reqBO.getTemptSetupValGroup(), seigyokomoku, seigyoNo));
        // ゾーン情報繰り返し数
        airconTemptSetupValChgReqBO.setZoneInfoNum(airconTemptSetupValChgReqBO.getGroup().length);
        context.put(AirconTemptSetupValChgReqBO.PARAM_KEY, airconTemptSetupValChgReqBO);

        try {
            // コンポーネント実行
            MacsAirconRemoteCtrlAcceptBC macsAirconRemoteCtrlAcceptBC
                    = new MacsAirconRemoteCtrlAcceptBC(context);
            macsAirconRemoteCtrlAcceptBC.action();

        } catch (EscapeBusinessComponentException e) {

            throw new BusinessComponentException(e.getMessage(), e);
        }

        // ＭＡＣＳ空調温度設定値変更応答電文
        AirconTemptSetupValChgReplyBO airconTemptSetupValChgReplyBO
                = (AirconTemptSetupValChgReplyBO) context.get(AirconTemptSetupValChgReplyBO.PARAM_KEY);

        // エラー判定
        if (!AirconTemptSetupValChgReplyBO.STATUS_NORMAL.equals(airconTemptSetupValChgReplyBO.getStatus())) {
            doHandleError(airconTemptSetupValChgReplyBO, context);

            throw new EscapeBusinessComponentException();
        }

        // 制御結果の登録
        // CWK2-0089 SI3 修正開始
        try {
            for (int i = 0; i < reqBO.getTemptSetupValInfoNum() && i < reqBO.getTemptSetupValGroup().length; i++) {
                /*
                 * ＭＡＣＳ空調遠隔制御設定を取得
                 */
                // conditionBO
                MACSAirconRemoteCtrlSetupGetBO macsAirconRemoteCtrlSetupGetBO
                        = new MACSAirconRemoteCtrlSetupGetBO();
                // 要求管理ID
                macsAirconRemoteCtrlSetupGetBO.setYoukyukId(reqBO.getYoukyukId());
                // ゾーン番号
                macsAirconRemoteCtrlSetupGetBO.setZoneNo(reqBO.getTemptSetupValGroup()[i].getZoneNo());
                // ユニット番号
                macsAirconRemoteCtrlSetupGetBO.setUnitNo(reqBO.getTemptSetupValGroup()[i].getUnitNo());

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

                // エラー判定
                // なし
            }

        } catch (SQLException e) {
            // データベースアクセスエラー

            throw new BusinessComponentException(e.getMessage(), e);
        }
        // CWK2-0089 SI3 修正終了

        // 個別パラメータ（応答）
        // なし

        // 共通パラメータ（応答）
        // 処理結果（正常）
        replyCommonBO.setProcessResult(ProcessResultConstants.NORMAL);
        // ステータス（正常）
        replyCommonBO.setStatus(AbstractMACSAirconRemoteCtrlComponentReplyParamBO.STAT_SUCCESS);
        // エラー内容（正常）
        replyCommonBO.setErrorNaiyo(AbstractMACSAirconRemoteCtrlComponentReplyParamBO.ERRORNAIYO_SUCCESS);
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


    /**
     * <p>[概 要] エラー時の処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param replyBO 空調運転状態変更応答電文
     * @param context コンテキスト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void doHandleError(AirconTemptSetupValChgReplyBO replyBO, BusinessComponentContext context)
            throws BusinessComponentException {

        // 共通パラメータ（応答）
        AbstractMACSAirconRemoteCtrlComponentReplyParamBO replyCommonBO
                = (AbstractMACSAirconRemoteCtrlComponentReplyParamBO)
                context.get(ReplyMACSAirconTemptSetupValChgReqParamBO.PARAM_KEY);
        // 個別パラメータ（要求）
        ReqMACSAirconTemptSetupValChgReqParamBO reqBO
                = (ReqMACSAirconTemptSetupValChgReqParamBO)
                context.get(ReqMACSAirconTemptSetupValChgReqParamBO.PARAM_KEY);

        // 保守Web識別フラグ
        if (reqBO.getHwebFlg() == HWebFlgConstants.FLAG_ON) {
            // （保守支援Ｗｅｂ）の場合
            // 共通パラメータ（応答）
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
     * <p>[概 要] 制御項目、制御番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 取得できなかった場合、空の配列を返します。</p>
     * @param reqBO 個別パラメータ（要求）
     * @param reqCommonBO 共通パラメータ（要求）
     * @param replyCommonBO 共通パラメータ（応答）
     * @param conn ＤＢコネクション
     * @return 文字列の配列（１番目に制御項目、２番目に制御番号）
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private String[] getSeigyokomokuSeigyoNo(ReqMACSAirconTemptSetupValChgReqParamBO reqBO,
            AbstractMACSAirconRemoteCtrlComponentReqParamBO reqCommonBO,
            AbstractMACSAirconRemoteCtrlComponentReplyParamBO replyCommonBO,
            DBConnection conn)
            throws BusinessComponentException, EscapeBusinessComponentException {

        String[] result = new String[2];

        Iterator multipurpCodeManagerIT = null;
        try {
            // 汎用コードマネージャー
            multipurpCodeManagerIT = MultipurpCodeManager.getMultipurpCodeIt(
                    conn, MultipurpCodeManager.REMOTE_CTRL_ITEM);
        } catch (SQLException e) {
            // データベースアクセスエラー

            throw new BusinessComponentException(e.getMessage(), e);
        }

        // 結果
        if (multipurpCodeManagerIT != null) {
            // 取得できた場合
            while (multipurpCodeManagerIT.hasNext()) {
                HashMap data = (HashMap) multipurpCodeManagerIT.next();
                // コード値
                if (CODE_PROP_REMOTE_CTRL.equals(data.get(MultipurpCodeManager.CODE_PROP))) {
                    // （遠隔制御）の場合
                    // コード名称
                    result[0] = ((String) data.get(MultipurpCodeManager.CODE_PROP_NM));
                    // コード属性１
                    result[1] = ((String) data.get(MultipurpCodeManager.CODE_PROP1));

                    break;
                }
            }
        } else {
            // 取得できなかった場合
            if (reqBO.getHwebFlg() == HWebFlgConstants.FLAG_ON) {
                // （保守支援Ｗｅｂ）の場合
                // ステータス（異常）
                replyCommonBO.setStatus(
                        AbstractMACSAirconRemoteCtrlComponentReplyParamBO.STAT_ERROR);
                // エラー内容（システム異常）
                replyCommonBO.setErrorNaiyo(
                        AbstractMACSAirconRemoteCtrlComponentReplyParamBO.ERRORNAIYO_SYSTEMERROR);
            } else {
                // 上記以外（設備監視）の場合
                // 処理結果（異常）
                replyCommonBO.setProcessResult(ProcessResultConstants.ERROR);
                // メッセージID（CZ00106）
                replyCommonBO.setDialogMessageId(CODE_PROP_GET_ERROR);
                // メッセージ
                replyCommonBO.setDialogMessage(
                        MessageHandlerUtil.getMessage(CODE_PROP_GET_ERROR));
            }

            throw new EscapeBusinessComponentException();
        }

        return result;
    }


    /**
     * <p>[概 要] ゾーン情報繰り返しを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param temptSetupValGroup 温度設定値情報
     * @param seigyokomoku 制御項目
     * @param seigyoNo 制御番号
     * @return ゾーン情報繰り返し
     */
    private AirconTemptSetupValChgReqGroup[] getZoneInfoGroup(
            TemptSetupValGroup[] temptSetupValGroup, String seigyokomoku, String seigyoNo) {

        // ゾーン情報の繰り返し
        List zoneList = new ArrayList();
        List unitList = new ArrayList();
        AirconTemptSetupValChgReqGroup zoneInfo = null;
        AirconTemptSetupValChgReqGroupGroup unitInfo = null;
        String prevZoneNo = null;
        for (int i = 0; temptSetupValGroup != null && i < temptSetupValGroup.length; i++) {
            // ゾーン情報
            if (!temptSetupValGroup[i].getZoneNo().equals(prevZoneNo)) {
                // 前回と違う場合
                // 前回ゾーン番号
                if (zoneInfo != null) {
                    // 前回ありの場合
                    // ユニット情報繰り返し
                    zoneInfo.setGroup((AirconTemptSetupValChgReqGroupGroup[])
                            unitList.toArray(new AirconTemptSetupValChgReqGroupGroup[0]));
                    // ユニット情報繰り返し数
                    zoneInfo.setUnitInfoNum(zoneInfo.getGroup().length);

                    zoneList.add(zoneInfo);
                }
                zoneInfo = new AirconTemptSetupValChgReqGroup();
                // ゾーン番号
                zoneInfo.setZoneNo(temptSetupValGroup[i].getZoneNo());

                prevZoneNo = temptSetupValGroup[i].getZoneNo();
                unitList = new ArrayList();
            }
            // ユニット情報
            unitInfo = new AirconTemptSetupValChgReqGroupGroup();
            // ユニット番号
            unitInfo.setUnitNo(temptSetupValGroup[i].getUnitNo());
            // 遠隔制御項目
            unitInfo.setSeigyokomoku(seigyokomoku);
            // 制御番号
            unitInfo.setSeigyoNo(Integer.parseInt(seigyoNo));
            // 運転モードコード
            if (temptSetupValGroup[i].getUntnCd() == UntnCdConstants.IN_PRIORITY) {
                // （吸込み温度優先モード）の場合
                // 温度設定値（吸込み温度設定値）
                unitInfo.setOndoSet(temptSetupValGroup[i].getOndoSetS());
            } else {
                // 上記以外（吹出し温度設定モード）の場合
                // 温度設定値（吹出し温度設定値）
                unitInfo.setOndoSet(temptSetupValGroup[i].getOndoSetH());
            }
            // 温度設定値変更フラグ
            unitInfo.setOndoSetChgFlg(temptSetupValGroup[i].getOndoFlg());

            unitList.add(unitInfo);
        }
        // ユニット情報
        zoneInfo.setGroup((AirconTemptSetupValChgReqGroupGroup[])
                unitList.toArray(new AirconTemptSetupValChgReqGroupGroup[0]));
        // ユニット情報繰り返し数
        zoneInfo.setUnitInfoNum(zoneInfo.getGroup().length);

        zoneList.add(zoneInfo);

        return (AirconTemptSetupValChgReqGroup[]) zoneList.toArray(new AirconTemptSetupValChgReqGroup[0]);
    }
}
/*
 * $Log: MACSAirconTemptSetupValChgReqBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

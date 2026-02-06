package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.constants.UketukeCdConstants;
import jp.co.ntt_f.ops.common.constants.UntnCdConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
//CWK2-0025FC2 追加行
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;

/**
 * <p>[概 要] 温度設定値変更要求編集処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] 2006/08/10 CWK2-0025 FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 * @author 2006/08/10 野崎 啓史 CWK2-0025 FC2 故障対応
 */
public final class MACSAirconTemptSetupValChgReqEditBC
        extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MACSAirconTemptSetupValChgReqEditBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＭＡＣＳ空調遠隔制御";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(MACSAirconTemptSetupValChgReqEditBC.class);

    /**
     * 制御ができない場合に出力するメッセージＩＤです。
     */
    public static final String CONTROL_IMPOSSIBLE = "LD04002";

    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext コンポネントコンテキスト
     */
    public MACSAirconTemptSetupValChgReqEditBC(BusinessComponentContext componentContext) {

        super(componentContext);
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

        ReqMACSAirconTemptSetupValChgReqEditParamBO reqBO
                = (ReqMACSAirconTemptSetupValChgReqEditParamBO)
                context.get(ReqMACSAirconTemptSetupValChgReqEditParamBO.PARAM_KEY);

        if (MHH.isDebug()) {
            MHH.debug("温度設定値変更要求編集処理（開始）");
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

        ReplyMACSAirconTemptSetupValChgReqEditParamBO replyBO
                = (ReplyMACSAirconTemptSetupValChgReqEditParamBO)
                context.get(ReplyMACSAirconTemptSetupValChgReqEditParamBO.PARAM_KEY);

        if (MHH.isDebug()) {
            MHH.debug("温度設定値変更要求編集処理（終了）");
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
                context.get(ReqMACSAirconTemptSetupValChgReqEditParamBO.PARAM_KEY);
        // 共通パラメータ（応答）
        AbstractMACSAirconRemoteCtrlComponentReplyParamBO replyCommonBO
                = (AbstractMACSAirconRemoteCtrlComponentReplyParamBO)
                context.get(ReplyMACSAirconTemptSetupValChgReqEditParamBO.PARAM_KEY);
        // 個別パラメータ（要求）
        ReqMACSAirconTemptSetupValChgReqEditParamBO reqBO
                = (ReqMACSAirconTemptSetupValChgReqEditParamBO)
                context.get(ReqMACSAirconTemptSetupValChgReqEditParamBO.PARAM_KEY);
        // 個別パラメータ（応答）
        ReplyMACSAirconTemptSetupValChgReqEditParamBO replyBO
                = (ReplyMACSAirconTemptSetupValChgReqEditParamBO)
                context.get(ReplyMACSAirconTemptSetupValChgReqEditParamBO.PARAM_KEY);

        try {
            /*
             * 保守支援温度情報取得の取得
             */
            int roopCnt = Integer.parseInt(reqBO.getRoopCount());
            List groupList = new ArrayList();
            String prevZoneNo = null;
            for (int i = 0; i < roopCnt && i < reqBO.getZoneNo().length; i++) {

                List resultList = null;
                if (!reqBO.getZoneNo()[i].equals(prevZoneNo)) {
                    // ゾーン番号が前回と違う場合
                    // conditionBO
                    MainteSupportTemptInfoGetBO conditionBO = new MainteSupportTemptInfoGetBO();
                    // 温度グループID
                    conditionBO.setOndgId(reqBO.getOndgId());
                    // 監視装置ID
                    conditionBO.setSotiId(reqBO.getSotiId());
                    // ゾーン番号
                    conditionBO.setCondZoneNo(reqBO.getZoneNo()[i]);

                    // DAO
                    MainteSupportTemptInfoGetDAO dao
                        = new MainteSupportTemptInfoGetDAO(reqCommonBO.getUserId());
                    resultList = (List) dao.select(conn, conditionBO);

                    for (int j = 0; j < resultList.size(); j++) {
                        MainteSupportTemptInfoGetBO resultBO = (MainteSupportTemptInfoGetBO) resultList.get(j);

                        // エラーCD
                        if (!ErrorCdConstants.NORMAL.equals(resultBO.getErrorCd())) {
                            // 正常以外の場合
                            // ステータス（異常）
                            replyCommonBO.setStatus(
                                    AbstractMACSAirconRemoteCtrlComponentReplyParamBO.STAT_ERROR);
                            // エラー内容（システム異常）
                            replyCommonBO.setErrorNaiyo(
                                    AbstractMACSAirconRemoteCtrlComponentReplyParamBO.ERRORNAIYO_SYSTEMERROR);
                            // ログ出力
                            // CWK2-0025FC2 修正開始
                            //writeErrorLog(FUNCTION_NAME, reqBO.getUserId(),
                            //      reqBO.getSotiId(), resultBO.getZoneNo(), resultBO.getUnitNo(), CONTROL_IMPOSSIBLE);
                            writeInformationLog(FUNCTION_NAME, reqBO.getUserId(),
                                    reqBO.getSotiId(), resultBO.getZoneNo(), resultBO.getUnitNo(), CONTROL_IMPOSSIBLE);
                            // CWK2-0025FC2 修正終了

                            throw new EscapeBusinessComponentException();
                        }

                        // 受付結果CD
                        if (resultBO.getUketukeCd() != UketukeCdConstants.NORMAL) {
                            // 受付結果CDが正常以外の場合
                            // ステータス（異常）
                            replyCommonBO.setStatus(
                                    AbstractMACSAirconRemoteCtrlComponentReplyParamBO.STAT_ERROR);
                            // エラー内容（システム異常）
                            replyCommonBO.setErrorNaiyo(
                                    AbstractMACSAirconRemoteCtrlComponentReplyParamBO.ERRORNAIYO_SYSTEMERROR);
                            // ログ出力
                            // CWK2-0025FC2 修正開始
                            //writeErrorLog(FUNCTION_NAME, reqBO.getUserId(),
                            //      reqBO.getSotiId(), resultBO.getZoneNo(), resultBO.getUnitNo(), CONTROL_IMPOSSIBLE);
                            writeInformationLog(FUNCTION_NAME, reqBO.getUserId(),
                                    reqBO.getSotiId(), resultBO.getZoneNo(), resultBO.getUnitNo(), CONTROL_IMPOSSIBLE);
                            // CWK2-0025FC2 修正終了

                            throw new EscapeBusinessComponentException();
                        }

                        TemptSetupValGroup group = new TemptSetupValGroup();
                        // 運転モードCD
                        group.setUntnCd(resultBO.getUntnCd());
                        // ゾーン番号
                        group.setZoneNo(resultBO.getZoneNo());
                        // ユニット番号
                        group.setUnitNo(resultBO.getUnitNo());
                        // 温度設定値変更フラグ（変更無し）
                        group.setOndoFlg(ReqMACSAirconTemptSetupValChgReqParamBO.OND_FLG_OFF);

                        groupList.add(group);
                    }

                    // ゾーン番号を保持
                    prevZoneNo = reqBO.getZoneNo()[i];
                }
            }

            /*
             * 要求パラメータ編集
             */
            String groupZoneNo = null;
            String groupUnitNo = null;
            String reqZoneNo = reqBO.getZoneNo()[0];
            String reqUnitNo = reqBO.getUnitNo()[0];
            int j = 0;
            for (int i = 0; i < groupList.size(); i++) {
                TemptSetupValGroup group = (TemptSetupValGroup) groupList.get(i);
                groupZoneNo = group.getZoneNo();
                groupUnitNo = group.getUnitNo();

                // 要求パラメータ
                while (j < roopCnt) {
                    reqZoneNo = reqBO.getZoneNo()[j];
                    int compZoneNo = groupZoneNo.compareTo(reqZoneNo);
                    reqUnitNo = StringUtil.leftPadding(reqBO.getUnitNo()[j], "0", 2);
                    int compUnitNo = groupUnitNo.compareTo(reqUnitNo);

                    if (compZoneNo == 0 && compUnitNo == 0) {
                        // ゾーン番号、ユニット番号が同一（要求パラメータ、要求電文の双方にレコード一致）の場合
                        // 温度設定値
                        if (group.getUntnCd() == UntnCdConstants.IN_PRIORITY) {
                            // （吸い込み優先）の場合
                            group.setOndoSetS(reqBO.getOndoSet()[j]);
                        } else {
                            // 上記以外（吹き出し優先）の場合
                            group.setOndoSetH(reqBO.getOndoSet()[j]);
                        }
                        // 温度設定値変更フラグ（変更有り）
                        group.setOndoFlg(ReqMACSAirconTemptSetupValChgReqParamBO.OND_FLG_ON);
                    } else if (compZoneNo < 0 || (compZoneNo == 0 && compUnitNo < 0)) {
                        // 要求電文のゾーン番号、ユニット番号が大きい（要求電文にあり）場合
                        break;
                    } else if (compZoneNo > 0 || (compZoneNo == 0 && compUnitNo > 0)) {
                        // 要求電文のゾーン番号、ユニット番号が小さい（要求パラメータにレコード無し）場合
                        // ステータス（異常）
                        replyCommonBO.setStatus(
                                AbstractMACSAirconRemoteCtrlComponentReplyParamBO.STAT_ERROR);
                        // エラー内容（システム異常）
                        replyCommonBO.setErrorNaiyo(
                                AbstractMACSAirconRemoteCtrlComponentReplyParamBO.ERRORNAIYO_SYSTEMERROR);
                        // ログ出力
                        // CWK2-0025FC2 修正開始
                        //writeErrorLog(FUNCTION_NAME, reqBO.getUserId(),
                        //        reqBO.getSotiId(), reqBO.getZoneNo()[j], reqBO.getUnitNo()[j], CONTROL_IMPOSSIBLE);
                        writeInformationLog(FUNCTION_NAME, reqBO.getUserId(),
                                reqBO.getSotiId(), reqBO.getZoneNo()[j], reqBO.getUnitNo()[j], CONTROL_IMPOSSIBLE);
                        // CWK2-0025FC2 修正終了

                        throw new EscapeBusinessComponentException();
                    }

                    j++;
                }
            }

            // 温度設定値情報繰り返し数
            replyBO.setTemptSetupValInfoNum(groupList.size());
            // 温度設定値情報
            replyBO.setTemptSetupValGroup((TemptSetupValGroup[]) groupList.toArray(new TemptSetupValGroup[0]));
        } catch (SQLException e) {
            // データベースアクセスエラー

            throw new BusinessComponentException(e.getMessage(), e);
        }

        // ステータス（正常）
        replyCommonBO.setStatus(
                AbstractMACSAirconRemoteCtrlComponentReplyParamBO.STAT_SUCCESS);
        // エラー内容（正常）
        replyCommonBO.setErrorNaiyo(
                AbstractMACSAirconRemoteCtrlComponentReplyParamBO.ERRORNAIYO_SUCCESS);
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
     * <p>[概 要] 処理異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザＩＤ
     * @param sotiId 監視装置ID
     * @param zoneNo ゾーン番号
     * @param unitNo MACS空調ユニット番号
     * @param messageId メッセージＩＤ
     */
    protected void writeErrorLog(String functionName, String userId,
            String sotiId, String zoneNo, String unitNo, String messageId) {

        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(new String[] {sotiId, zoneNo, unitNo});
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 情報ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0025 FC2 対応により追加。</p>
     * @param functionName 実行機能名
     * @param userId ユーザＩＤ
     * @param sotiId 監視装置ID
     * @param zoneNo ゾーン番号
     * @param unitNo MACS空調ユニット番号
     * @param messageId メッセージＩＤ
     */
    protected void writeInformationLog(String functionName, String userId,
            String sotiId, String zoneNo, String unitNo, String messageId) {

        InformationLogHelper logHelper = new InformationLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(new String[] {sotiId, zoneNo, unitNo});
        logHelper.writeLog();
    }
}
/*
 * $Log: MACSAirconTemptSetupValChgReqEditBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

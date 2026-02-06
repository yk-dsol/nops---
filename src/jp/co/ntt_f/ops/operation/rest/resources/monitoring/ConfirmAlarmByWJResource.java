package jp.co.ntt_f.ops.operation.rest.resources.monitoring;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.rest.IRestMessage;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.operation.bizcomponent.monitoring.confirmalarm.confirmalarmdetail.ConfirmAlarmReceiveByWJBT;
import jp.co.ntt_f.ops.operation.common.constants.ConfirmAlarmReqConstants;
import jp.co.ntt_f.ops.operation.common.constants.ConfirmAlarmResultConstants;
import jp.co.ntt_f.ops.operation.rest.common.AbstractResource;
import jp.co.ntt_f.ops.operation.rest.common.UnmarshalObject;
import jp.co.ntt_f.ops.operation.rest.common.constants.RestConstants;
import jp.co.ntt_f.ops.operation.rest.common.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.operation.rest.common.util.log.RestInformationLogHelper;
import jp.co.ntt_f.ops.operation.rest.exception.RestException;
import jp.co.ntt_f.ops.operation.rest.message.ReqConfirmAlarmByWJ;
import jp.co.ntt_f.ops.operation.rest.message.ResConfirmAlarmByWJ;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

import java.text.SimpleDateFormat;
import java.util.Date;

import javax.servlet.http.HttpServletResponse;
import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.CacheControl;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.Response.Status;

/**
 * <p>[概 要] WJシステムの警報確認（消込）要求受信用リソースクラスです。</p>
 * <p>[詳 細] WJシステムの警報確認（消込）要求を受信用のリソースクラスを定義します。</p>
 * <p>[備 考] Jerseyのリソーススキャナーからスキャンされます。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1</p>
 * <p>Copyright(c) 2021 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * 
 * @author 陳 ろ
 */
@Path("confirm_alarm")
public class ConfirmAlarmByWJResource extends AbstractResource {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "WJシステムの警報確認（消込）要求受信用リソース";

    /**
     * 開始ログのメッセージ ID です。
     */
    private static final String START_MESSAGE = "LZ00106";

    /**
     * 終了ログのメッセージ ID です。
     */
    private static final String END_MESSAGE = "LZ00107";

    /**
     * システムエラーの場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String SYSTEM_ERROR_LOG = "LZ00104";

    /**
     * WJシステムの警報確認（消込）要求内容出力用のメッセージ ID です。
     */
    private static final String REQUEST_MESSAGE = "LA04001";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH =
            MessageHandlerUtil.getMessageHandlingHelper(ConfirmAlarmByWJResource.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ConfirmAlarmByWJResource() {
        super();
    }

    /**
     * <p>[概 要] WJシステムの警報確認（消込）要求を処理するメソッドです。</p>
     * <p>[詳 細] WJシステムの警報確認（消込）要求(Json)をPOJOクラスに変換し、
     *            ビジネストランザクションを実行します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param inJsonString WJシステムの警報確認（消込）要求
     * @return WJシステムへの警報確認（消込）応答
     */
    @Override
    @POST
    @Produces(RestConstants.MEDIA_TYPE_JSON_UTF8)
    @Consumes(MediaType.APPLICATION_JSON)
    public Response doPost(String inJsonString) {
        writeInfoLog(START_MESSAGE, new String[] {FUNCTION_NAME});

        BusinessComponentContext context = new BusinessComponentContext();
        ReqConfirmAlarmByWJ req = new ReqConfirmAlarmByWJ();
        ResConfirmAlarmByWJ res = new ResConfirmAlarmByWJ();
        int responseCode = HttpServletResponse.SC_OK;
        try {
            // WJシステムの警報確認（消込）要求(Json)をPOJOクラスに変換
            req = UnmarshalObject.<ReqConfirmAlarmByWJ>outputPojoFromJsonString(
                    inJsonString, ReqConfirmAlarmByWJ.class);

            // RESTログ出力
            writeRestInfoLog(REQUEST_MESSAGE,
                    new String[] {
                            // 警報確認要求ID
                            "requestId：" + req.getRequestId() +
                            // 東西OPC識別CD
                            ", opcSbtCd：" + req.getOpcSbtCd() +
                            // ユーザID
                            ", userId：" + req.getUserId() +
                            // ユーザ名称
                            ", userName：" + req.getUserName() +
                            // ユーザ区分CD
                            ", userKbnCd：" + req.getUserKbnCd() +
                            // 端末IPアドレス
                            ", ipAddress：" + req.getIpAddress() +
                            // 確認決定日時
                            ", kakuninDate：" + req.getKakuninDate() +
                            // ビルID
                            ", billId：" + req.getBillId() +
                            // ビル名称(混在)
                            ", billTaNm：" + req.getBillTaNm() +
                            // 警報数
                            ", keihoCnt：" + req.getKeihoInfoList().size()
                            }
            );

            // WJシステムの警報確認（消込）要求から要求IDとユーザIDを取得し、
            // WJシステムへの警報確認（消込）応答に設定
            res.setRequestId(req.getRequestId());
            res.setUserId(req.getUserId());

            // WJシステムの警報確認（消込）要求、WJシステムへの警報確認（消込）応答をコンテキストに設定
            context.put(IRestMessage.REQUEST_MESSAGE_KEY, req);
            context.put(IRestMessage.RESPONSE_MESSAGE_KEY, res);

            try {
                // WJシステムの警報確認（消込）要求ビジネストランザクションを実行
                ConfirmAlarmReceiveByWJBT bt = new ConfirmAlarmReceiveByWJBT(context);
                bt.action();

                // フォーマットエラー時のレスポンスコードを設定
                if ((ConfirmAlarmResultConstants.FORMAT_ERROR).equals(res.getErrorCd())) {
                    responseCode = HttpServletResponse.SC_BAD_REQUEST;
                }
            } catch (BusinessComponentException e) {
                // ビジネストランザクション内で処理済み
                // システムエラー時のレスポンスコードを設定
                responseCode = HttpServletResponse.SC_INTERNAL_SERVER_ERROR;
            } catch (EscapeBusinessComponentException e) {
                // ビジネストランザクション内で処理済み
                // システムエラー時のレスポンスコードを設定
                responseCode = HttpServletResponse.SC_INTERNAL_SERVER_ERROR;
            }
        } catch (RestException e) {
            // 処理ステータス(1:異常)、エラー内容(1:フォーマットエラー)を結果電文へ格納
            res.setStatus(ConfirmAlarmResultConstants.ABNORMAL);
            res.setErrorCd(ConfirmAlarmResultConstants.FORMAT_ERROR);
            context.put(IRestMessage.RESPONSE_MESSAGE_KEY, res);
            // リクエスト変換失敗時のレスポンスコードを設定
            responseCode = HttpServletResponse.SC_BAD_REQUEST;
            writeErrorLog(e);
        } 

        // コンテキストからWJシステムからの警報確認（消込）応答を取得
        res = (ResConfirmAlarmByWJ) context.get(IRestMessage.RESPONSE_MESSAGE_KEY);
        // 処理日時を結果電文へ格納
        Date date = new Date();
        SimpleDateFormat sdf =
                new SimpleDateFormat(ConfirmAlarmReqConstants.DATE_FORMAT);
        String sysDate = sdf.format(date);
        res.setSysDate(sysDate);

        // WJシステムへの応答を生成
        Response response = getResponse(res, responseCode);

        writeInfoLog(END_MESSAGE, new String[] {FUNCTION_NAME});
        return response;
    }

    /**
     * <p>[概 要] WJシステムへの応答を生成するメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param res 警報確認（消込）応答
     * @param responseCode レスポンスコード
     * @return WJシステムへの応答
     */
    private Response getResponse(ResConfirmAlarmByWJ res, int responseCode) {
        // レスポンスヘッダ用のキャッシュコントロールを生成
        CacheControl cacheControl = new CacheControl();
        cacheControl.setNoStore(true);
        cacheControl.setMaxAge(0);

        // レスポンスを生成
        switch (responseCode) {
            case HttpServletResponse.SC_BAD_REQUEST:
                return Response.status(Status.BAD_REQUEST).entity(res)
                        .cacheControl(cacheControl)
                        .header(RestConstants.HEADER_VARY_NAME,
                                RestConstants.HEADER_VARY_ACCEPT_ENCODING)
                        .header(RestConstants.HEADER_VERSION_NAME,
                                RestConstants.HEADER_VERSION_V1)
                        .type(RestConstants.MEDIA_TYPE_JSON_UTF8).build();
            case HttpServletResponse.SC_INTERNAL_SERVER_ERROR:
                // 処理ステータス(1:異常)、エラー内容(9:システム異常)を結果電文へ格納
                res.setStatus(ConfirmAlarmResultConstants.ABNORMAL);
                res.setErrorCd(ConfirmAlarmResultConstants.SYS_ERROR);
                return Response.status(Status.INTERNAL_SERVER_ERROR).entity(res)
                        .cacheControl(cacheControl)
                        .header(RestConstants.HEADER_VARY_NAME,
                                RestConstants.HEADER_VARY_ACCEPT_ENCODING)
                        .header(RestConstants.HEADER_VERSION_NAME,
                                RestConstants.HEADER_VERSION_V1)
                        .type(RestConstants.MEDIA_TYPE_JSON_UTF8).build();
            default:
                return Response.status(Status.OK).entity(res).cacheControl(cacheControl)
                        .header(RestConstants.HEADER_VARY_NAME,
                                RestConstants.HEADER_VARY_ACCEPT_ENCODING)
                        .header(RestConstants.HEADER_VERSION_NAME,
                                RestConstants.HEADER_VERSION_V1)
                        .type(RestConstants.MEDIA_TYPE_JSON_UTF8).build();
        }
    }

    /**
     * <p>[概 要] 情報ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @param messageId メッセージID
     * @param message メッセージ内容
     */
    private void writeInfoLog(String messageId, String[] message) {
        InformationLogHelper logHelper = new InformationLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(message);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] REST情報ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @param messageId メッセージID
     * @param message メッセージ内容
     */
    private void writeRestInfoLog(String messageId, String[] message) {
        RestInformationLogHelper logHelper = new RestInformationLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(message);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @param e 異常ログの出力原因となった例外
     */
    private void writeErrorLog(Exception e) {
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setMessageId(SYSTEM_ERROR_LOG);
        logHelper.setException(e);
        logHelper.writeLog();
    }
}

/*
 * $Log$
 */

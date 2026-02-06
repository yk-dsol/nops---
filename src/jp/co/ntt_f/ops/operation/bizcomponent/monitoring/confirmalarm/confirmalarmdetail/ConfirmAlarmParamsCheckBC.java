package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.confirmalarm.confirmalarmdetail;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.message.rest.IRestMessage;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorymanage.eventhistorymanage.MoniterinigEventHistoryBO;
import jp.co.ntt_f.ops.message.cs.monitoring.confirmalarm.confirmalarmdetail.ConfirmAlarmBO;
import jp.co.ntt_f.ops.message.cs.monitoring.confirmalarm.confirmalarmdetail.ConfirmAlarmDetailBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.common.constants.ConfirmAlarmReqConstants;
import jp.co.ntt_f.ops.operation.common.constants.ConfirmAlarmResultConstants;
import jp.co.ntt_f.ops.operation.common.util.misc.OperationUtil;
import jp.co.ntt_f.ops.operation.rest.message.ConfirmAlarmInfoBO;
import jp.co.ntt_f.ops.operation.rest.message.ReqConfirmAlarmByWJ;
import jp.co.ntt_f.ops.operation.rest.message.ResConfirmAlarmByWJ;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

import java.io.UnsupportedEncodingException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * <p>[概 要] 警報確認（消込）要求のパラメータチェック処理実行コンポーネントです。</p>
 * <p>[詳 細] 警報確認（消込）要求のパラメータチェック処理実行を担うクラスです。</p>
 * <p>[備 考] WJシステムの警報確認（消込）要求受信処理トランザクションクラスから呼び出されます。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>Copyright(c) 2021 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 陳 ろ
 */
public class ConfirmAlarmParamsCheckBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報確認（消込）要求のパラメータチェック処理";

    /**
     * フォーマットエラーの場合に出力するINFOログのメッセージＩＤです。
     */
    private static final String FORMAT_ERROR_INFO_LOG = "LA00037";

    /**
     * フォーマットチェック異常の場合に出力するINFOログのメッセージ内容です。
     */
    private static final String FORMAT_CHECK_ABNORMAL = "警報確認（消込）要求電文のフォーマットチェック異常です。";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH =
            MessageHandlerUtil.getMessageHandlingHelper(ConfirmAlarmParamsCheckBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public ConfirmAlarmParamsCheckBC(BusinessComponentContext context) {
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
        if (MHH.isDebug()) {
            MHH.debug("[Start] " + this.getClass().getName());
        }

        // WJシステムからの警報確認（消込）要求
        ReqConfirmAlarmByWJ req =
                (ReqConfirmAlarmByWJ) context.get(IRestMessage.REQUEST_MESSAGE_KEY);
        // WJシステムへの警報確認（消込）応答
        ResConfirmAlarmByWJ res =
                (ResConfirmAlarmByWJ) context.get(IRestMessage.RESPONSE_MESSAGE_KEY);

        try {
            // パラメータチェック処理を行う
            // チェック異常の場合、処理ステータス(1:異常)、エラー内容(1:フォーマットエラー)を結果電文へ格納
            if (!paramsCheck(req)) {
                res.setStatus(ConfirmAlarmResultConstants.ABNORMAL);
                res.setErrorCd(ConfirmAlarmResultConstants.FORMAT_ERROR);
                return;
            }

            // 各パラメータを警報確認の要求電文（DB更新用）に詰め直す
            ConfirmAlarmBO confirmAlarmBO = new ConfirmAlarmBO();
            // 電文ID
            confirmAlarmBO.setMessageId(ConfirmAlarmBO.CONFIRM_MESSAGE_ID);
            // 東西OPC識別CD
            confirmAlarmBO.setOpcSbtCd(Integer.parseInt(req.getOpcSbtCd()));
            // ユーザID
            confirmAlarmBO.setUserId(req.getUserId());
            // 個人ユーザID
            confirmAlarmBO.setPersonalUserId(req.getUserId());
            // ユーザ名（個人ユーザ名）
            confirmAlarmBO.setPersonalUserName(req.getUserName());
            // 会社
            confirmAlarmBO.setCompanyNm(req.getCompanyNm());
            // 部署
            confirmAlarmBO.setBusyoNm(req.getBusyoNm());
            // 端末管理ID
            confirmAlarmBO
                    .setTermId(OperationUtil.getZeroFillIpaddress(req.getIpAddress()));
            // ユーザ区分CD
            confirmAlarmBO.setUserKbnCd(Integer.parseInt(req.getUserKbnCd()));
            // 送信元機能ID
            confirmAlarmBO.setSenderFunctionId(ConfirmAlarmReqConstants.FUNCTION_ID);
            // 送信元機能名
            confirmAlarmBO.setSenderFunctionName(ConfirmAlarmReqConstants.FUNCTION_NAME);
            // 端末IPアドレス
            confirmAlarmBO.setSenderIpAddress(req.getIpAddress());
            // 警報確認日時
            confirmAlarmBO.setSysDate(req.getKakuninDate());
            // ビルID
            confirmAlarmBO.setBuildID(req.getBillId());

            List<ConfirmAlarmDetailBO> detailList = new ArrayList<ConfirmAlarmDetailBO>();
            List<MoniterinigEventHistoryBO> eventList =
                    new ArrayList<MoniterinigEventHistoryBO>();
            List<ConfirmAlarmInfoBO> tempList = req.getKeihoInfoList();
            for (int i = 0; i < tempList.size(); i++) {
                // 警報情報を取得
                ConfirmAlarmInfoBO confirmAlarmInfoBO =
                        (ConfirmAlarmInfoBO) tempList.get(i);

                // 警報確認情報に詰め替え
                if (Integer.parseInt(confirmAlarmInfoBO
                        .getGenRestFlg()) == HeHuFlgConstants.RESTORATION) {
                    // 復旧警報確認の場合、発生警報確認情報を生成する
                    ConfirmAlarmDetailBO genConfirmAlarmDetailBO =
                            new ConfirmAlarmDetailBO();
                    // 発生警報ID
                    genConfirmAlarmDetailBO
                            .setAlarmID(Long.parseLong(confirmAlarmInfoBO.getGenId()));
                    // 発生警報ID（警報キャッシュ更新時に使用）
                    genConfirmAlarmDetailBO
                            .setGenId(Long.parseLong(confirmAlarmInfoBO.getGenId()));
                    // 発生/復旧フラグ（発生）
                    genConfirmAlarmDetailBO.setGenRestFlg(HeHuFlgConstants.GENERATING);
                    // 警報種別名称
                    genConfirmAlarmDetailBO
                            .setAlarmKindNM(confirmAlarmInfoBO.getKeihoSbtNm());
                    // 監視装置名称
                    genConfirmAlarmDetailBO.setSotiId(confirmAlarmInfoBO.getSotiId());
                    // 発行者ブロック支店CD
                    genConfirmAlarmDetailBO.setSitenCd(NullValueConstants.INT_NULL);
                    detailList.add(genConfirmAlarmDetailBO);

                    // 復旧警報確認の場合、復旧警報確認情報を生成する
                    ConfirmAlarmDetailBO confirmAlarmDetailBO =
                            new ConfirmAlarmDetailBO();
                    // 警報ID
                    confirmAlarmDetailBO
                            .setAlarmID(Long.parseLong(confirmAlarmInfoBO.getKeihoId()));
                    // 発生警報ID（警報キャッシュ更新時に使用）
                    confirmAlarmDetailBO
                            .setGenId(Long.parseLong(confirmAlarmInfoBO.getGenId()));
                    // 発生/復旧フラグ
                    confirmAlarmDetailBO.setGenRestFlg(
                            Integer.parseInt(confirmAlarmInfoBO.getGenRestFlg()));
                    // 警報種別名称
                    confirmAlarmDetailBO
                            .setAlarmKindNM(confirmAlarmInfoBO.getKeihoSbtNm());
                    // 監視装置名称
                    confirmAlarmDetailBO.setSotiId(confirmAlarmInfoBO.getSotiId());
                    // 発行者ブロック支店CD
                    confirmAlarmDetailBO.setSitenCd(NullValueConstants.INT_NULL);
                    detailList.add(confirmAlarmDetailBO);
                } else {
                    // 発生警報確認の場合、発生警報確認情報のみ生成する
                    ConfirmAlarmDetailBO confirmAlarmDetailBO =
                            new ConfirmAlarmDetailBO();
                    // 警報ID
                    confirmAlarmDetailBO
                            .setAlarmID(Long.parseLong(confirmAlarmInfoBO.getKeihoId()));
                    // 発生警報ID（警報キャッシュ更新時に使用）
                    confirmAlarmDetailBO
                            .setGenId(Long.parseLong(confirmAlarmInfoBO.getKeihoId()));
                    // 発生/復旧フラグ
                    confirmAlarmDetailBO.setGenRestFlg(
                            Integer.parseInt(confirmAlarmInfoBO.getGenRestFlg()));
                    // 警報種別名称
                    confirmAlarmDetailBO
                            .setAlarmKindNM(confirmAlarmInfoBO.getKeihoSbtNm());
                    // 監視装置名称
                    confirmAlarmDetailBO.setSotiId(confirmAlarmInfoBO.getSotiId());
                    // 発行者ブロック支店CD
                    confirmAlarmDetailBO.setSitenCd(NullValueConstants.INT_NULL);
                    detailList.add(confirmAlarmDetailBO);
                }

                // イベント履歴情報の詰め替え
                MoniterinigEventHistoryBO eventHistoryBO =
                        new MoniterinigEventHistoryBO();
                // イベント内容を設定
                eventHistoryBO.setEventNaiyo(ConfirmAlarmReqConstants.EVENT_MESSAGE);
                // 項番IDを設定
                eventHistoryBO.setItemNumId(MoniterinigEventHistoryBO.ITEMNUMID_OTHER);
                // ブロック支店CDを設定
                eventHistoryBO
                        .setSitenCd(Integer.parseInt(confirmAlarmInfoBO.getSitenCd()));
                // 県域支店CDを設定
                eventHistoryBO
                        .setEigyoCd(Integer.parseInt(confirmAlarmInfoBO.getEigyoCd()));
                // サービスセンタCDを設定
                eventHistoryBO.setScCd(Integer.parseInt(confirmAlarmInfoBO.getScCd()));
                // ビルIDを設定
                eventHistoryBO.setBillId(req.getBillId());
                // ビル名称
                eventHistoryBO.setBillTaNm(req.getBillTaNm());
                // 資産管理会社CD(ビル)
                eventHistoryBO.setSisnkaiBiCd(
                        Integer.parseInt(confirmAlarmInfoBO.getSisnkaiBiCd()));
                // 資産管理会社CD(装置・混在)
                eventHistoryBO.setSisnkaiSotaCd(
                        Integer.parseInt(confirmAlarmInfoBO.getSisnkaiSotaCd()));
                // 資産管理会社名称(混在)
                eventHistoryBO.setSisnkaiTaNm(confirmAlarmInfoBO.getSisnkaiTaNm());
                // 資産管理事業所CD
                eventHistoryBO.setSisnjgshCd(
                        Integer.parseInt(confirmAlarmInfoBO.getSisnjgshCd()));
                // 設置フロアCD
                eventHistoryBO
                        .setFloorCd(Integer.parseInt(confirmAlarmInfoBO.getFloorCd()));
                // 設置フロア名称
                eventHistoryBO.setFloorNm(confirmAlarmInfoBO.getFloorNm());
                // 監視装置IDを設定
                eventHistoryBO.setSotiId(confirmAlarmInfoBO.getSotiId());
                // 警報種別名称
                eventHistoryBO.setKeihousbtNm(confirmAlarmInfoBO.getKeihoSbtNm());
                // 警報内容名称
                eventHistoryBO.setKeihouNm(confirmAlarmInfoBO.getKeihouNm());
                // 対応分類名称
                eventHistoryBO.setTaioubunruiNm(confirmAlarmInfoBO.getTaioubunruiNm());
                eventList.add(eventHistoryBO);

            }

            confirmAlarmBO.setDetailList(detailList);
            confirmAlarmBO.setEventList(eventList);

            // 警報確認の要求電文（DB更新用）をコンポーネントコンテキストに格納
            context.put(ICsMessage.REQUEST_MESSAGE_KEY, confirmAlarmBO);

            // 処理ステータス(0:正常)、エラー内容(0:正常)を結果電文へ格納
            res.setStatus(ConfirmAlarmResultConstants.NORMAL);
            res.setErrorCd(ConfirmAlarmResultConstants.NORMAL);
        } catch (NumberFormatException e) {
            // 処理ステータス(1:異常)、エラー内容(1:フォーマットエラー)を結果電文へ格納
            res.setStatus(ConfirmAlarmResultConstants.ABNORMAL);
            res.setErrorCd(ConfirmAlarmResultConstants.FORMAT_ERROR);
            writeInfoLog(req.getUserId(),
                    new String[] {FORMAT_CHECK_ABNORMAL + "{" + e.getMessage() + "}"});
        } catch (Exception e) {
            // 処理ステータス(1:異常)、エラー内容(9:システム異常)を結果電文へ格納
            res.setStatus(ConfirmAlarmResultConstants.ABNORMAL);
            res.setErrorCd(ConfirmAlarmResultConstants.SYS_ERROR);
            throw new BusinessComponentException(e.getMessage(), e);
        } finally {
            // 結果電文をコンポーネントコンテキストに格納
            context.put(IRestMessage.RESPONSE_MESSAGE_KEY, res);
            if (MHH.isDebug()) {
                MHH.debug("[End]   " + this.getClass().getName());
            }
        }
    }

    /**
     * <p>[概 要] WJシステムからの警報確認（消込）要求のパラメータチェックするメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req WJシステムからの警報確認（消込）要求
     * @return true:チェック正常 false:チェック異常
     */
    private boolean paramsCheck(ReqConfirmAlarmByWJ req) {
        if (MHH.isDebug()) {
            MHH.debug("ConfirmAlarmParamsCheckBC paramsCheck Start");
        }
        String message = null;
        try {
            // 警報確認要求ID
            if (req.getRequestId() == null || req.getRequestId().isEmpty()
                    || req.getRequestId().length() > 16) {
                message = "requestId = " + req.getRequestId();
                return false;
            }
            // 東西OPC識別CD
            if (req.getOpcSbtCd() == null || req.getOpcSbtCd().isEmpty() || !(Integer
                    .parseInt(req.getOpcSbtCd()) == OpsSbtCdConstants.EAST
                    || Integer.parseInt(req.getOpcSbtCd()) == OpsSbtCdConstants.WEST)) {
                message = "opcSbtCd = " + req.getOpcSbtCd();
                return false;
            }
            // ユーザID
            if (req.getUserId() == null || req.getUserId().isEmpty()
                    || req.getUserId().length() > 15) {
                message = "userId = " + req.getUserId();
                return false;
            }
            // ユーザ名
            if (req.getUserName() == null || req.getUserName().isEmpty()
                    || lengthByte(req.getUserName()) > 30) {
                message = "userName = " + req.getUserName();
                return false;
            }
            // 会社
            if (req.getCompanyNm() != null && lengthByte(req.getCompanyNm()) > 40) {
                message = "companyNm = " + req.getCompanyNm();
                return false;
            }
            // 部署
            if (req.getBusyoNm() != null && lengthByte(req.getBusyoNm()) > 60) {
                message = "busyoNm = " + req.getBusyoNm();
                return false;
            }
            // 端末IPアドレス
            if (req.getIpAddress() == null || req.getIpAddress().isEmpty()
                    || req.getIpAddress().length() > 39) {
                message = "ipAddress = " + req.getIpAddress();
                return false;
            }
            // ユーザ区分CD
            if (req.getUserKbnCd() == null || req.getUserKbnCd().isEmpty()
                    || req.getUserKbnCd().length() > 2) {
                message = "userKbnCd = " + req.getUserKbnCd();
                return false;
            }
            // 警報確認日時
            if (req.getKakuninDate() == null || req.getKakuninDate().isEmpty()
                    || req.getKakuninDate().length() > 14) {
                message = "kakuninDate = " + req.getKakuninDate();
                return false;
            } else {
                SimpleDateFormat sdf =
                        new SimpleDateFormat(ConfirmAlarmReqConstants.DATE_FORMAT);
                Date date = sdf.parse(req.getKakuninDate());
            }
            // ビルID
            if (req.getBillId() == null || req.getBillId().isEmpty()
                    || req.getBillId().length() > 32) {
                message = "billId = " + req.getBillId();
                return false;
            }
            // ビル名称
            if (req.getBillTaNm() == null || req.getBillTaNm().isEmpty()
                    || lengthByte(req.getBillTaNm()) > 40) {
                message = "billTaNm = " + req.getBillTaNm();
                return false;
            }

            // 警報情報リスト
            List<ConfirmAlarmInfoBO> tempList = req.getKeihoInfoList();
            if (tempList == null || tempList.size() == 0) {
                message = "警報情報リストに警報情報が存在しません。";
                return false;
            }
            for (int i = 0; i < tempList.size(); i++) {
                ConfirmAlarmInfoBO bo = (ConfirmAlarmInfoBO) tempList.get(i);

                // 警報ID
                if (bo.getKeihoId() == null || bo.getKeihoId().isEmpty()
                        || bo.getKeihoId().length() > 16) {
                    message = "keihoId = " + bo.getKeihoId();
                    return false;
                }
                // 発生/復旧フラグ
                if (bo.getGenRestFlg() == null || bo.getGenRestFlg().isEmpty() || !(Integer
                        .parseInt(bo.getGenRestFlg()) == HeHuFlgConstants.RESTORATION
                        || Integer.parseInt(
                                bo.getGenRestFlg()) == HeHuFlgConstants.GENERATING)) {
                    message = "genRestFlg = " + bo.getGenRestFlg();
                    return false;
                }
                // 発生警報ID（警報キャッシュ更新時に使用）
                if (bo.getGenId() != null && bo.getGenId().length() > 16) {
                    message = "genId = " + bo.getGenId();
                    return false;
                } else if (Integer
                        .parseInt(bo.getGenRestFlg()) == HeHuFlgConstants.RESTORATION
                        && (bo.getGenId() == null || bo.getGenId().isEmpty())) {
                    message = "genId = " + bo.getGenId();
                    return false;
                }
                // 警報種別CD
                if (bo.getKeihoSbtCd() == null || bo.getKeihoSbtCd().isEmpty()
                        || bo.getKeihoSbtCd().length() > 3) {
                    message = "keihoSbtCd = " + bo.getKeihoSbtCd();
                    return false;
                }
                if (Integer.parseInt(
                        bo.getKeihoSbtCd()) == KeihouSbtCdConstants.POWER_FAILURE
                        || Integer.parseInt(bo.getKeihoSbtCd()) > KeihouSbtCdConstants.ST
                        || Integer.parseInt(
                                bo.getKeihoSbtCd()) < KeihouSbtCdConstants.SMJ) {
                    message = "keihoSbtCd = " + bo.getKeihoSbtCd();
                    return false;
                }
                // 警報種別名称
                if (bo.getKeihoSbtNm() == null || bo.getKeihoSbtNm().isEmpty()
                        || lengthByte(bo.getKeihoSbtNm()) > 10) {
                    message = "keihoSbtNm = " + bo.getKeihoSbtNm();
                    return false;
                }
                // 警報内容名称
                if (bo.getKeihouNm() == null || bo.getKeihouNm().isEmpty()
                        || lengthByte(bo.getKeihouNm()) > 30) {
                    message = "keihouNm = " + bo.getKeihouNm();
                    return false;
                }
                // 対応分類名称
                if (bo.getTaioubunruiNm() != null
                        && lengthByte(bo.getTaioubunruiNm()) > 30) {
                    message = "taioubunruiNm = " + bo.getTaioubunruiNm();
                    return false;
                }
                // 監視装置ID
                if (bo.getSotiId() == null || bo.getSotiId().isEmpty()
                        || bo.getSotiId().length() > 32) {
                    message = "sotiId = " + bo.getSotiId();
                    return false;
                }
                // 設置フロアCD
                if (bo.getFloorCd() == null || bo.getFloorCd().isEmpty()
                        || bo.getFloorCd().length() > 3) {
                    message = "floorCd = " + bo.getFloorCd();
                    return false;
                }
                // 設置フロア名称
                if (bo.getFloorNm() == null || bo.getFloorNm().isEmpty()
                        || lengthByte(bo.getFloorNm()) > 10) {
                    message = "floorNm = " + bo.getFloorNm();
                    return false;
                }
                // ブロック支店CDを設定
                if (bo.getSitenCd() == null || bo.getSitenCd().isEmpty()
                        || bo.getSitenCd().length() > 2) {
                    message = "sitenCd = " + bo.getSitenCd();
                    return false;
                }
                // 県域支店CDを設定
                if (bo.getEigyoCd() == null || bo.getEigyoCd().isEmpty()
                        || bo.getEigyoCd().length() > 3) {
                    message = "eigyoCd = " + bo.getEigyoCd();
                    return false;
                }
                // サービスセンタCDを設定
                if (bo.getScCd() == null || bo.getScCd().isEmpty()
                        || bo.getScCd().length() > 3) {
                    message = "scCd = " + bo.getScCd();
                    return false;
                }
                // 資産管理事業所CD
                if (bo.getSisnjgshCd() == null || bo.getSisnjgshCd().isEmpty()
                        || bo.getSisnjgshCd().length() > 6) {
                    message = "sisnjgshCd = " + bo.getSisnjgshCd();
                    return false;
                }
                // 資産管理会社CD(ビル)
                if (bo.getSisnkaiBiCd() == null || bo.getSisnkaiBiCd().isEmpty()
                        || bo.getSisnkaiBiCd().length() > 2) {
                    message = "sisnkaiBiCd = " + bo.getSisnkaiBiCd();
                    return false;
                }
                // 資産管理会社CD(装置・混在)
                if (bo.getSisnkaiSotaCd() == null || bo.getSisnkaiSotaCd().isEmpty()
                        || bo.getSisnkaiSotaCd().length() > 8) {
                    message = "sisnkaiSotaCd = " + bo.getSisnkaiSotaCd();
                    return false;
                }
                // 資産管理会社名称(混在)
                if (bo.getSisnkaiTaNm() == null || bo.getSisnkaiTaNm().isEmpty()
                        || lengthByte(bo.getSisnkaiTaNm()) > 60) {
                    message = "sisnkaiTaNm = " + bo.getSisnkaiTaNm();
                    return false;
                }
            }
            return true;
        } catch (ParseException e) {
            message = e.getMessage();
            return false;
        } catch (NumberFormatException e) {
            message = e.getMessage();
            return false;
        } finally {
            if (message != null) {
                writeInfoLog(req.getUserId(),
                        new String[] {FORMAT_CHECK_ABNORMAL + "{" + message + "}"});
            }
            if (MHH.isDebug()) {
                MHH.debug("ConfirmAlarmParamsCheckBC paramsCheck End");
            }
        }
    }

    /**
     * <p>[概 要] 文字列のバイト数を返します。</p>
     * <p>[詳 細] 文字エンコーディングはMS932です</p>
     * <p>[備 考] 特にありません。</p>
     * @param s 文字列
     * @return 文字列のバイト数
     */
    private int lengthByte(String s) {
        int length = 0;
        try {
            length = s.getBytes("MS932").length;
        } catch (UnsupportedEncodingException e) {
            // 起こりえないので処理しない
        }
        return length;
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
     * @param userId ユーザID
     * @param message メッセージ内容
     */
    private void writeInfoLog(String userId, String[] message) {
        InformationLogHelper logHelper = new InformationLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setMessageId(FORMAT_ERROR_INFO_LOG);
        logHelper.setUserId(userId);
        logHelper.setMessageValues(message);
        logHelper.writeLog();
    }
}

/*
 * $Log$
 */

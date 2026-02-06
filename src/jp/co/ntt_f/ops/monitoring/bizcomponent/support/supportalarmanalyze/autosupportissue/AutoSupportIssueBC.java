package jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.autosupportissue;

//CWK2-0018SP 削除開始
//import java.util.regex.Matcher;
//import java.util.regex.Pattern;
//CWK2-0018SP 削除終了

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
//CWK2-0018SP 追加
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
//CWK2-0018SP 削除開始
//import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
//import jp.co.ntt_f.ops.common.constants.JohosbtCdConstants;
//import jp.co.ntt_f.ops.common.constants.NullValueConstants;
//import jp.co.ntt_f.ops.common.constants.SupportInfoReqSbtCdConstants;
//import jp.co.ntt_f.ops.common.constants.TaiouKbnConstants;
//import jp.co.ntt_f.ops.message.cs.support.common.SComSupportBasicEntryBO;
//CWK2-0018SP 削除終了
import jp.co.ntt_f.ops.monitoring.bizcomponent.base.AbstractMonitoringBusinessComponent;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.supportalarmanalyze.EditInfoAlarmBO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.supportalarmanalyze.SupportAlarmAnalyzeLogUtil;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.supportbasic.SComSupportBasicEntryAutoBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 対応自動発行処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 対応側警報分析機能で自動発行対象と判定された警報に対しての対応情報の発行を行う</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/05/09 CWK2-0018SP,CWK2-0035SI4 対応。
 *            2006/06/28 CWK2-0161SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 邊 煕福 初版
 * @author 2006/05/09 内海 淳 CWK2-0018SP,CWK2-0035SI4 対応
 * @author 2006/06/28 藤本 勇人 CWK2-0161SP 対応
 */
public class AutoSupportIssueBC extends AbstractMonitoringBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AutoSupportIssueBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "対応自動発行処理";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(AutoSupportIssueBC.class);

    /**
     * クラスの名です。
     */
    private static final String CLASSNAME = "AutoSupportIssueBC";

    /**
     * 電文異常ログのメッセージ ID です。
     */
    private static final String BO_ERROR = "LZ00105";

    /**
     * 開始ログのメッセージ ID です。
     */
    private static final String START = "LZ00106";

    /**
     * 終了ログのメッセージ ID です。
     */
    private static final String END = "LZ00107";

    //CWK2-0018SP 追加開始
    /**
     * システム異常ログのメッセージID です。
     */
    private static final String SYSTEM_ERROR = "LZ00104";
    //CWK2-0018SP 追加終了

    //CWK2-0018SP 追加開始
    /**
     * 排他エラーメッセージIDです。
     */
    // CWK2-0161SP 修正開始
    //private static final String LOCK_ERROR = "CZ00120";
    private static final String LOCK_ERROR = "LF15001";
    // CWK2-0161SP 修正終了
    //CWK2-0018SP 追加終了

    //CWK2-0018SP 削除開始
    ///**
    // * 呼び出し元です。
    // */
    //private static final int CALL_ORIGIN_SYSTEM = 1;
    //CWK2-0018SP 削除終了

    //CWK2-0018SP 削除開始
    ///**
    // * 対応発行者です。
    // */
    //private static final String USERNAME = "システム自動";
    //CWK2-0018SP 削除終了

    //CWK2-0018SP 追加開始
    /**
     * リトライカウントです。
     */
    private static final int RETRY_COUNT = 3;
    //CWK2-0018SP 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AutoSupportIssueBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public AutoSupportIssueBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 業務処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        SupportAlarmAnalyzeLogUtil log = new SupportAlarmAnalyzeLogUtil();
        // 開始ログを出力する
        log.writeStartLog(context, FUNCTION_NAME, START, CLASSNAME);

        if (context.get(ICsMessage.REQUEST_MESSAGE_KEY) instanceof EditInfoAlarmBO) {

            // 配信警報情報パラメータを取得。
            EditInfoAlarmBO resBo = null;

            // 自動発行機能を起動する
            SComSupportBasicEntryAutoBC autoBc = new SComSupportBasicEntryAutoBC(context);
            // データコネクション
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            int retryCnt = 0;
            for (;;) {
                if (MHH.isDebug()) {
                    MHH.debug("### 繰り返し登録処理 " + (retryCnt + 1) + " 回目");
                }
                try {
                    // 対応登録処理実行
                    autoBc.action();

                    // 正常終了時は繰り返し処理を抜ける。
                    break;
                } catch (BusinessComponentException e) {
                    resBo = (EditInfoAlarmBO)context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
                    if (resBo.getErrorNaiyoLock()) {
                        if (MHH.isDebug()) {
                            MHH.debug("### 繰り返し登録処理 " + (retryCnt + 1) + " 回目 排他エラー");
                        }
                        // ロールバック処理
                        try {
                            conn.rollback();
                        } catch (SQLException se) {
                            // 異常処理
                            throw new BusinessComponentException(se.getMessage(), se);
                        }
                        // リトライカウント
                        if (++retryCnt == RETRY_COUNT) {
                            // ログ出力
                            // CWK2-0161SP 修正開始
                            // writeWarningLog(resBo.getUserId(), LOCK_ERROR, e);
                            String [] bindMsg = {"E_TAIOU"};
                            ErrorLogHelper logHelper = new ErrorLogHelper();
                            logHelper.setExecutorName(FUNCTION_NAME);
                            logHelper.setMessageId(LOCK_ERROR);
                            logHelper.setMessageValues(bindMsg);
                            logHelper.setException(e);
                            logHelper.writeLog();
                            // CWK2-0161SP 修正終了
                            break;
                        }
                        // 排他エラー時、リトライ間隔1000ミリ秒空けて再登録する。
                        try {
                            Thread.sleep(1000);
                        } catch (InterruptedException ie) {
                            // 異常処理
                            throw new BusinessComponentException(ie.getMessage(), ie);
                        }
                        // 排他エラー時は、繰り返し処理を続行する。
                        continue;
                    } else {
                        if (MHH.isDebug()) {
                            MHH.debug("### 繰り返し登録処理 " + (retryCnt + 1) + " 回目 その他エラー");
                        }
                        // その他のエラーの場合は、そのままエラーを throw する。
                        throw e;
                    }
                } catch (EscapeBusinessComponentException e) {
                    if (MHH.isDebug()) {
                        MHH.debug("### 繰り返し登録処理 " + (retryCnt + 1) + " 回目 その他エラー");
                    }
                    throw e;
                }
            }

            //CWK2-0018SP 削除開始
            //SComSupportBasicEntryBO scomSupportBo = new SComSupportBasicEntryBO(editBo);
            //SComSupportBasicEntryBO resBo = new SComSupportBasicEntryBO();
            //
            //// ビジネスオブジェクトの設定
            //// 対応情報要求種別CD
            //scomSupportBo.setReqSbtCd(SupportInfoReqSbtCdConstants.INSERT); // 1=登録
            //// 共通クラスの呼び出し元
            //scomSupportBo.setCallOrigin(CALL_ORIGIN_SYSTEM);
            //// 情報種別CD
            //scomSupportBo.setJohosbtCd(JohosbtCdConstants.ALARM);
            //// ブロック支店ＣＤ
            //if (isNumeric(editBo.getSitenCd())) {
            //    scomSupportBo.setSitenCd(Integer.parseInt(editBo.getSitenCd()));
            //} else {
            //    scomSupportBo.setSitenCd(NullValueConstants.INT_NULL);
            //}
            //// 県域支店ＣＤ
            //if (isNumeric(editBo.getEigyoCd())) {
            //    scomSupportBo.setEigyoCd(Integer.parseInt(editBo.getEigyoCd()));
            //} else {
            //    scomSupportBo.setEigyoCd(NullValueConstants.INT_NULL);
            //}
            //// サービスセンタＣＤ
            //if (isNumeric(editBo.getScCd())) {
            //    scomSupportBo.setScCd(Integer.parseInt(editBo.getScCd()));
            //} else {
            //    scomSupportBo.setScCd(NullValueConstants.INT_NULL);
            //}
            //// ビルＩＤ
            //scomSupportBo.setBillId(editBo.getBillId());
            //// 監視装置ＩＤ
            //scomSupportBo.setSotiId(editBo.getSotiId());
            //// 警報ＩＤ
            //if (isNumeric(editBo.getMacroKeihoId())) {
            //    scomSupportBo.setKeihoId(Long.parseLong(editBo.getMacroKeihoId()));
            //} else {
            //    scomSupportBo.setKeihoId(NullValueConstants.LONG_NULL);
            //}
            //// 警報種別ＣＤ
            //if (isNumeric(editBo.getKeihousbtCd())) {
            //    scomSupportBo.setKeihousbtCd(Integer.parseInt(editBo.getKeihousbtCd()));
            //} else {
            //    scomSupportBo.setKeihousbtCd(NullValueConstants.INT_NULL);
            //}
            //// 警報内容ＣＤ
            //if (isNumeric(editBo.getKeihouCd())) {
            //    scomSupportBo.setKeihouCd(Integer.parseInt(editBo.getKeihouCd()));
            //} else {
            //    scomSupportBo.setKeihouCd(NullValueConstants.INT_NULL);
            //}
            //// 警報内容名称
            //scomSupportBo.setKeihouNm(editBo.getKeihouNm());
            //// 対応分類ＣＤ
            //if (isNumeric(editBo.getTaioubunruiCd())) {
            //    scomSupportBo.setTaioubunruiCd(Integer.parseInt(editBo.getTaioubunruiCd()));
            //} else {
            //    scomSupportBo.setTaioubunruiCd(NullValueConstants.INT_NULL);
            //}
            //// 対応分類名称
            //scomSupportBo.setTaioubunruiNm(editBo.getTaioubunruiNm());
            //// ブロック支店履歴ＩＤ
            //if (isNumeric(editBo.getSitenRid())) {
            //    scomSupportBo.setSitenRid(Long.parseLong(editBo.getSitenRid()));
            //} else {
            //    scomSupportBo.setSitenRid(NullValueConstants.LONG_NULL);
            //}
            //// 県域支店履歴ＩＤ
            //if (isNumeric(editBo.getEigyoRid())) {
            //    scomSupportBo.setEigyoRid(Long.parseLong(editBo.getEigyoRid()));
            //} else {
            //    scomSupportBo.setEigyoRid(NullValueConstants.LONG_NULL);
            //}
            //// サービスセンタ履歴ＩＤ
            //if (isNumeric(editBo.getScRid())) {
            //    scomSupportBo.setScRid(Long.parseLong(editBo.getScRid()));
            //} else {
            //    scomSupportBo.setScRid(NullValueConstants.LONG_NULL);
            //}
            //// ビル履歴ＩＤ
            //if (isNumeric(editBo.getBillRid())) {
            //    scomSupportBo.setBillRid(Long.parseLong(editBo.getBillRid()));
            //} else {
            //    scomSupportBo.setBillRid(NullValueConstants.LONG_NULL);
            //}
            //// ビルランクＣＤ
            //if (isNumeric(editBo.getBlbankCd())) {
            //    scomSupportBo.setBlrankCd(Integer.parseInt(editBo.getBlbankCd()));
            //} else {
            //    scomSupportBo.setBlrankCd(NullValueConstants.INT_NULL);
            //}
            //// 監視装置履歴ＩＤ
            //if (isNumeric(editBo.getKsouchiRid())) {
            //    scomSupportBo.setKsouchiRid(Long.parseLong(editBo.getKsouchiRid()));
            //} else {
            //    scomSupportBo.setKsouchiRid(NullValueConstants.LONG_NULL);
            //}
            //// 資産管理会社履歴ＩＤ（ビル）
            //if (isNumeric(editBo.getSisnkaiBkRid())) {
            //    scomSupportBo.setSisnkaiBkRid(Long.parseLong(editBo.getSisnkaiBkRid()));
            //} else {
            //    scomSupportBo.setSisnkaiBkRid(NullValueConstants.LONG_NULL);
            //}
            //// 資産管理事業本部ＣＤ
            //if (isNumeric(editBo.getSisnjghbCd())) {
            //    scomSupportBo.setSisnjghbCd(Integer.parseInt(editBo.getSisnjghbCd()));
            //} else {
            //    scomSupportBo.setSisnjghbCd(NullValueConstants.INT_NULL);
            //}
            //// 資産管理事業部ＣＤ
            //if (isNumeric(editBo.getSisnjgbuCd())) {
            //    scomSupportBo.setSisnjgbuCd(Integer.parseInt(editBo.getSisnjgbuCd()));
            //} else {
            //    scomSupportBo.setSisnjgbuCd(NullValueConstants.INT_NULL);
            //}
            //// 資産管理事業所履歴ＩＤ
            //if (isNumeric(editBo.getSisnjgshRid())) {
            //    scomSupportBo.setSisnjgshRid(Long.parseLong(editBo.getSisnjgshRid()));
            //} else {
            //    scomSupportBo.setSisnjgshRid(NullValueConstants.LONG_NULL);
            //}
            //// 資産管理会社CD
            //if (isNumeric(editBo.getSisnkaiSoCd())) {
            //    scomSupportBo.setSisnkaiSoCd(Integer.parseInt(editBo.getSisnkaiSoCd()));
            //} else {
            //    scomSupportBo.setSisnkaiSoCd(NullValueConstants.INT_NULL);
            //}
            //// 資産管理事業所CD
            //if (isNumeric(editBo.getSisnjgshCd())) {
            //    scomSupportBo.setSisnjgshCd(Integer.parseInt(editBo.getSisnjgshCd()));
            //} else {
            //    scomSupportBo.setSisnjgshCd(NullValueConstants.INT_NULL);
            //}
            //// ユニット数
            //if (isNumeric(editBo.getUnitSu())) {
            //    scomSupportBo.setUnitSu(Integer.parseInt(editBo.getUnitSu()));
            //} else {
            //    scomSupportBo.setUnitSu(NullValueConstants.INT_NULL);
            //}
            //// 発生・復旧フラグ
            //if (isNumeric(editBo.getHeHuFlg())) {
            //    scomSupportBo.setHeHuFlg(Integer.parseInt(editBo.getHeHuFlg()));
            //} else {
            //    scomSupportBo.setHeHuFlg(NullValueConstants.INT_NULL);
            //}
            //// 設置フロアＣＤ
            //if (isNumeric(editBo.getFloorCd())) {
            //    scomSupportBo.setFloorCd(Integer.parseInt(editBo.getFloorCd()));
            //} else {
            //    scomSupportBo.setFloorCd(NullValueConstants.INT_NULL);
            //}
            //// 共有フラグ
            //if (isNumeric(editBo.getKyoyuFlg())) {
            //    scomSupportBo.setKyoyuFlg(Integer.parseInt(editBo.getKyoyuFlg()));
            //} else {
            //    scomSupportBo.setKyoyuFlg(NullValueConstants.INT_NULL);
            //}
            //// 警報識別ＣＤ
            //if (isNumeric(editBo.getKeihoSibtCd())) {
            //    scomSupportBo.setKeihoSibtCd(Integer.parseInt(editBo.getKeihoSibtCd()));
            //} else {
            //    scomSupportBo.setKeihoSibtCd(NullValueConstants.INT_NULL);
            //}
            //// 警報識別詳細ＣＤ
            //if (isNumeric(editBo.getKeihoSistCd())) {
            //    scomSupportBo.setKeihoSistCd(Integer.parseInt(editBo.getKeihoSistCd()));
            //} else {
            //    scomSupportBo.setKeihoSistCd(NullValueConstants.INT_NULL);
            //}
            //// 対応発行者
            //scomSupportBo.setTaiouHakkouNm(USERNAME);
            //// 対応発行者
            //scomSupportBo.setUserId(USERNAME);
            //// 対応発行者
            //scomSupportBo.setPersonalUserId(USERNAME);
            //
            //if (isNumeric(editBo.getHeHuFlg())) {
            //    if (HeHuFlgConstants.GENERATING == Integer.parseInt(editBo.getHeHuFlg())) {
            //        // 発生日時
            //        scomSupportBo.setHatuDt(editBo.getTime());
            //    } else {
            //        // 復旧日時
            //        scomSupportBo.setHukuDt(editBo.getTime());
            //    }
            //}
            //
            //// 対応区分ＣＤ
            //if (isNumeric(editBo.getHeHuFlg())) {
            //    if (HeHuFlgConstants.GENERATING == Integer.parseInt(editBo.getHeHuFlg())) {
            //        // 警報発生
            //        scomSupportBo.setTaiouKbn(TaiouKbnConstants.ALARM_GEN);
            //    } else {
            //        // 警報復旧
            //        scomSupportBo.setTaiouKbn(TaiouKbnConstants.ALARM_REST);
            //    }
            //}
            //
            //// Boの格納
            //context.put(ICsMessage.REQUEST_MESSAGE_KEY, scomSupportBo);
            //
            //// 対応基本情報発行のビジネスコンポーネントを起動。
            //SComSupportBasicEntryAutoBC sComSupportBC = new SComSupportBasicEntryAutoBC(context);
            //sComSupportBC.action();
            //CWK2-0018SP 削除終了
            //CWK2-0035SI4 削除開始
            //// イベント履歴情報登録用に返却情報の設定を行う。
            //resBo = (SComSupportBasicEntryBO)context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
            //setEventHistoryData(scomSupportBo, resBo);
            //context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBo);
            //CWK2-0035SI4 削除終了

        } else {
            // 不正電文受信ログを出力する。
            log.writeFatalLog(context, FUNCTION_NAME, BO_ERROR);
        }

        // 終了ログを出力する。
        log.writeEndLog(context, FUNCTION_NAME, END, CLASSNAME);

    }

    //CWK2-0018SP 削除開始
    ///**
    // * <p>[概 要] 指定文字列が数値型判定です。</p>
    // * <p>[詳 細] 指定文字列が数値型に変換可能かを判定する。</p>
    // * <p>[備 考] true:変更可
    // *            false:変更不可</p>
    // * <p>[履 歴] CWK2-0018SP対応により削除。</p>
    // * @param strValue 指定文字列
    // * @return 判定結果
    // */
    //private static boolean isNumeric(String strValue) {
    //
    //    if (strValue == null ||  strValue.equals("")) {
    //        return false;
    //    }
    //    Pattern pattern = Pattern.compile("\\d+");
    //    Matcher matcher = pattern.matcher(strValue);
    //    return matcher.matches();
    //}
    //CWK2-0018SP 削除終了

    //CWK2-0035SI4 削除開始
    ///**
    // * <p>[概 要] イベント履歴登録情報の再設定処理を行う機能です。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <p>[履 歴] CWK2-0035SI4対応により削除。</p>
    // * @param reqBo リクエストパラメータ
    // * @param resBo レスポンスパラメータ
    // */
    //public void setEventHistoryData(SComSupportBasicEntryBO reqBo, SComSupportBasicEntryBO resBo) {
    //
    //    if (reqBo == null || resBo == null) {
    //        // どちらかのパラメータクラスが設定されていない場合は、処理を抜ける。
    //        return;
    //    }
    //    try {
    //        resBo.setSitenCd(reqBo.getSitenCd());
    //        resBo.setSitenRid(reqBo.getSitenRid());
    //        resBo.setEigyoCd(reqBo.getEigyoCd());
    //        resBo.setEigyoRid(reqBo.getEigyoRid());
    //        resBo.setScCd(reqBo.getScCd());
    //        resBo.setScRid(reqBo.getScRid());
    //        resBo.setBillId(reqBo.getBillId());
    //        resBo.setBillRid(reqBo.getBillRid());
    //        resBo.setBillNm(reqBo.getBillNm());
    //        // 資産管理会社ＣＤ（ビル）
    //        resBo.setSisnkaiBkRid(reqBo.getSisnkaiBkRid());
    //        resBo.setFloorCd(reqBo.getFloorCd());
    //        resBo.setFloorNm(reqBo.getFloorNm());
    //        // 設置フロア名称（混在）
    //        resBo.setSotiId(reqBo.getSotiId());
    //        resBo.setKsouchiRid(reqBo.getKsouchiRid());
    //        resBo.setTaiouSotNm(reqBo.getTaiouSotNm());
    //        resBo.setSisnkaiSoCd(reqBo.getSisnkaiSoCd());
    //        resBo.setSisnkaiSoRid(reqBo.getSisnkaiSoRid());
    //        resBo.setSisnkaiTaNm(reqBo.getSisnkaiTaNm());
    //        resBo.setSisnjgshCd(reqBo.getSisnjgshCd());
    //        resBo.setSisnjgshRid(reqBo.getSisnjgshRid());
    //        resBo.setKeihousbtNm(reqBo.getKeihousbtNm());
    //        resBo.setKeihouNm(reqBo.getKeihouNm());
    //        resBo.setTaioubunruiNm(reqBo.getTaioubunruiNm());
    //    } catch (Exception e) {
    //        if (MHH.isDebug()) {
    //            MHH.debug("パラメータ再設定時異常");
    //        }
    //    }
    //}
    //CWK2-0035SI4 削除終了

    //CWK2-0018SP 追加開始
    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0018SP対応により追加。</p>
     * @param userId ユーザＩＤ
     * @param messageId メッセージＩＤ
     * @param e 警告ログの出力原因となった例外
     */
    private void writeWarningLog(String userId, String messageId, Exception e) {
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(userId);
        logHelper.setMessageId(messageId);
        logHelper.setException(e);
        logHelper.writeLog();
    }
    //CWK2-0018SP 追加終了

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
 * $Log: AutoSupportIssueBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

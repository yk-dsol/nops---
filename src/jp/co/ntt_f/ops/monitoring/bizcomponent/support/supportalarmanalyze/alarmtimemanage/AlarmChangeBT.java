package jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.alarmtimemanage;

import java.io.Serializable;
import java.net.InetAddress;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.message.timer.ITimeoutMessage;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.db.IDataSourceController;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.bizcomponent.eventhistory.EventHistoryManageBO;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComSupportEventInfoBO;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComSupportEventInfoGetBC;
import jp.co.ntt_f.ops.common.constants.AlmSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.util.db.EventHistoryUtil;
import jp.co.ntt_f.ops.common.util.db.OpcStateManager;
import jp.co.ntt_f.ops.message.cs.support.alarm.alarmnotice.AlarmNoticeDelBO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.supportalarmanalyze.SupportAlarmAnalyzeLogUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] アラームタイムアウト管理機能ビジネストランザクションです。</p>
 * <p>[詳 細] 警報契機の設定に該当するアラームタイマ情報を登録する。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/08/17 CWK2-0030MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 邊 煕福
 * @author 2005/08/17 藤本 勇人 CWK2-0030MA 対応
 */
public class AlarmChangeBT extends AbstractBusinessTransactionComponent implements Serializable {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmChangeBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "アラームタイムアウト管理機能";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(AlarmChangeBT.class);

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * 接続の取得に失敗した場合に出力するシステム異常ログのメッセージ ID です。
     */
    private static final String CONNECTION_TIMEOUT_ERROR = "LZ00112";

    /**
     * 開始ログのメッセージID です。
     */
    private static final String START = "LZ00106";

    /**
     * 終了ログのメッセージID です。
     */
    private static final String END = "LZ00107";

    /**
     * クラスの名です。
     */
    private static final String CLASSNAME = "AlarmChangeBT";

    // CWK2-0030MA 追加開始
    /**
     * 機能のメッセージ ID です。
     */
    private static final String MESSAGEID_TUTI = "BF4106";

    /**
     * ユーザＩＤ です。
     */
    private static final String USERNAME = "システム自動";

    // CWK2-0030MA 追加終了
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] タイムアウトによって起動されるビジネストランザクションは
     *            コンストラクタ経由でコンテキストを受け取らないので、
     *            デフォルトコンストラクタのみ定義します。</p>
     */
    public AlarmChangeBT() {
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
     * <p>[概 要] タイマアウト処理のトランザクションを管理します。</p>
     * <p>[詳 細] データベース接続の取得・解放とビジネスコンポーネントの起動を
     *            行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        SupportAlarmAnalyzeLogUtil log = new SupportAlarmAnalyzeLogUtil();
        // 開始ログを出力する
        log.writeStartLog(context, FUNCTION_NAME, START, CLASSNAME);

        /*
         * コンテキストからタイムアウト電文を取得し、さらにタイムアウト電文から
         * 東西 OPC 識別コードとユーザ ID を取得します。
         */
        AlarmTimeoutBO message
            = (AlarmTimeoutBO)context.get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);

        int opcSbtCd = message.getOpcSbtCd();

        IDataSourceController dsc = DataSourceControllerProxy.getInstance();
        DBConnection conn = null;

        try {
            conn = dsc.getDBConnection(opcSbtCd);

            if (conn == null) {     // ※5
                log.writeFatalLog(context, FUNCTION_NAME, CONNECTION_TIMEOUT_ERROR);

                throw new EscapeBusinessComponentException();
            } else if (OpcStateManager.getGekijinFlg(conn, message.getOpcSbtCd())
                    == GekijinFlgConstants.CHANGE_DELIVERY) {
                // 激甚エラー

                WarningLogHelper logHelper = new WarningLogHelper();
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setUserId(message.getUserId());
                logHelper.setMessageId("LZ00118");
                logHelper.writeLog();

                // レスポンスをコンテキストに登録
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, message);
                throw new EscapeBusinessComponentException();

            }

            context.put(DB_CONNECTION_KEY, conn);

            IBusinessComponent bc = new AlarmTimeoutBC(context);
            bc.action();
            // CWK2-0030MA 追加開始
            // イベント履歴設定情報
            SComSupportEventInfoBO eventBo = null;

            AlarmTimeoutBO resBo = (AlarmTimeoutBO)context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

            if (resBo != null) {
                if (MHH.isDebug()) {
                    MHH.debug("イベント履歴登録情報：" + resBo.toString());
                }
                eventBo = new SComSupportEventInfoBO();
                eventBo.setOpcSbtCd(resBo.getOpcSbtCd());
                eventBo.setTaiouId(resBo.getTaiouId());
                eventBo = getSupportEventInfo(eventBo, context);
            }
            // CWK2-0030MA 追加終了
            conn.commit();
            // CWK2-0030MA 追加開始
            conn.close();
            conn = null;

            if (eventBo != null) {
                EventHistoryManageBO bo = new EventHistoryManageBO();
                bo.setOpcSbtCd(message.getOpcSbtCd());
                bo.setLogTraceKey(message.getLogTraceKey());
                bo.setUserId(USERNAME);
                bo.setPersonalUserId(USERNAME);
                bo.setPersonalUserName(USERNAME);
                //IPアドレスの設定（自ホストのＩＰアドレス）
                String ipAddress = AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS);
                if (ipAddress != null && ipAddress.length() > 0) {
                    // 上記で取得できない場合は、自ホストのIPアドレスを取得する。
                    bo.setSenderIpAddress(ipAddress);
                } else {
                    // 上記で取得できない場合は、JavaAPIより 自ホストのIPアドレスを取得する。
                    bo.setSenderIpAddress(getMyIpAddress());
                }
                // システムアラームの場合
                bo.setMessageId(MESSAGEID_TUTI);                            // 電文ＩＤ
                bo.setItemNumId(EventHistoryManageBO.ITEMNUMID_OTHER);      // 項番ＩＤ

                // イベント履歴管理機能実行
                bo.setSitenCd(eventBo.getSitenCd());                            // ブロック支店ＣＤ
                bo.setSitenRid(eventBo.getSitenRid());                          // ブロック支店履歴ＩＤ
                bo.setEigyoCd(eventBo.getEigyoCd());                            // 県域支店ＣＤ
                bo.setEigyoRid(eventBo.getEigyoRid());                          // 県域支店履歴ＩＤ
                bo.setScCd(eventBo.getScCd());                                  // サービスセンタＣＤ
                bo.setScRid(eventBo.getScRid());                                // サービスセンタ履歴ＩＤ
                bo.setBillId(eventBo.getBillId());                              // ビルＩＤ
                bo.setBillRid(eventBo.getBillRid());                            // ビル履歴ＩＤ
                bo.setBillTaNm(eventBo.getBillTaNm());                          // ビル名称（混在）
                bo.setFloorCd(eventBo.getFloorCd());                            // 設置フロアＣＤ
                bo.setFloorTaNm(eventBo.getFloorTaNm());                        // 設置フロア名称（混在）
                bo.setSotiId(eventBo.getSotiId());                              // 監視装置ＩＤ
                bo.setKsouchiRid(eventBo.getKsouchiRid());                      // 監視装置履歴ＩＤ
                bo.setTaiouSotNm(eventBo.getTaiouSotNm());                      // 対応装置名称
                bo.setSisnkaiBiCd(eventBo.getSisnkaiBkCd());                    // 資産管理会社ＣＤ（ビル）
                bo.setSisnkaiBkRid(eventBo.getSisnkaiBkRid());                  // 資産管理会社履歴ＩＤ（ビル）
                bo.setSisnkaiSotaCd(eventBo.getSisnkaiSotaCd());                // 資産管理会社ＣＤ（装置・混在）
                bo.setSisnkaiSoRid(eventBo.getSisnkaiSoRid());                  // 資産管理会社履歴ＩＤ（装置）
                bo.setSisnkaiTaNm(eventBo.getSisnkaiTaNm());                    // 資産管理会社名称（混在）
                bo.setSisnjgshCd(eventBo.getSisnjgshCd());                      // 資産管理事業所ＣＤ
                bo.setSisnjgshRid(eventBo.getSisnjgshRid());                    // 資産管理事業所履歴ＩＤ
                bo.setKeihouNm(eventBo.getKeihouNm());                          // 警報内容名称
                bo.setKeihousbtNm(eventBo.getKeihousbtNm());                    // 警報種別名称
                bo.setTaioubunruiNm(eventBo.getTaioubunruiNm());                // 対応分類名称
                // 使用する内容置換文字列
                bo.setEventContentsValues(new String[]{resBo.getAlmNm(), eventBo.getTaiouNo()});
                EventHistoryUtil.addEventHistory(bo);
            }
            // CWK2-0030MA 追加終了
        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (BusinessComponentException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            throw e;
        } catch (EscapeBusinessComponentException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new EscapeBusinessComponentException();
                }
            }
            throw e;
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    writeWarningLog(context, e);
                }
            }

            // 終了ログを出力する。
            log.writeEndLog(context, FUNCTION_NAME, END, CLASSNAME);
        }

    }

    // CWK2-0030 MA 追加開始
    /**
     * <p>[概 要] 対応基本情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] CWK2-0030 MA 対応により追加。</p>
     * @param eventBo 操作履歴登録情報
     * @param context 共有オブジェクト格納オブジェクト
     * @return 操作履歴登録用対応基本情報
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private SComSupportEventInfoBO getSupportEventInfo(SComSupportEventInfoBO eventBo, BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        context.put(SComSupportEventInfoBO.REQUEST_MESSAGE_KEY, eventBo);
        SComSupportEventInfoGetBC eventBc = new SComSupportEventInfoGetBC(context);
        eventBc.action();
        return (SComSupportEventInfoBO)context.get(SComSupportEventInfoBO.RESPONSE_MESSAGE_KEY);
    }
    // CWK2-0030 MA 追加終了

    // CWK2-0030 MA 追加開始
    /**
     * <p>[概 要] 自端末のIPAddressの取得を行う。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自端末のIPAddress
     */
    private static String getMyIpAddress() {

        String strIpAddress = null;
        try {
            strIpAddress = InetAddress.getLocalHost().getHostAddress();
        } catch (Exception e) {
            if (MHH.isDebug()) {
                MHH.debug("□自端末のIPアドレスの取得に失敗しました。");
            }
            strIpAddress = null;
        }
        return strIpAddress;
    }
    // CWK2-0030 MA 追加終了

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param e 警告ログの出力原因となった例外
     */
    private void writeWarningLog(BusinessComponentContext context, Exception e) {
        AbstractNodeMessage req =
            (AbstractNodeMessage) context.get(IEisMessage.RECEIVED_MESSAGE_KEY);
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(RELEASE_ERROR);
        logHelper.setException(e);
        logHelper.writeLog();
    }

}

/*
 * $Log: AlarmChangeBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

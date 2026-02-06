package jp.co.ntt_f.ops.operation.bizcomponent.support.alarm.alarmnotice;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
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
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] アラーム設定削除のトランザクションコンポーネントです。</p>
 * <p>[詳 細] AlarmNoticeDelBCを呼び出すBTです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/17 CWK2-0030MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 李 昭連
 * @author 2005/08/17 藤本 勇人 CWK2-0030MA 対応
 */
public class AlarmNoticeDelBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmNoticeDelBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "アラーム設定削除トランザクション";

    /**
     * デバッグログの出力を行うための MessageHandlingHelperです。
     */
    private static final MessageHandlingHelper MHH
    = MessageHandlerUtil.getMessageHandlingHelper(AlarmNoticeDelBT.class);

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージＩＤです。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String CONNECTION_TIMEOUT_ERROR = "LZ00112";

    /**
     * 接続の取得に失敗した場合に出力する画面用のメッセージ ID です。
     */
    private static final String C_CONNECTION_TIMEOUT_ERROR = "CZ00108";

    /**
     * 開始ログのメッセージ ID です。
     */
    private static final String START_MESSAGE = "LZ00106";

    /**
     * 終了ログのメッセージ ID です。
     */
    private static final String END_MESSAGE = "LZ00107";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "AlarmNoticeDelBT";

    /**
     * 機能のメッセージIDです。
     */
    // CWK2-0030MA修正開始
    //private static final String MESSAGEID_SYSTEM = "BF4101";
    private static final String MESSAGEID_SYSTEM = "BF4106";
    // CWK2-0030MA修正終了

    /**
     * 機能のメッセージIDです。
     */
    private static final String MESSAGEID_TERM = "AF4105";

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
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AlarmNoticeDelBT() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public AlarmNoticeDelBT(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] トランザクションのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        // 開始ログを出力する
        writeLog(context, START_MESSAGE, new String[]{FUNCTION_NAME});

        if (MHH.isDebug()) {
            MHH.debug("Start [" + CLASS_NAME + "] " + FUNCTION_NAME);
            MHH.debug("req:" + context.get(ICsMessage.REQUEST_MESSAGE_KEY));
        }

        // データソースコントローラの取得
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();

        // データコネクション
        DBConnection conn = null;

        // CWK2-0030MA 追加開始
        // 結果電文
        AlarmNoticeDelBO resBo;
        // イベント履歴設定情報
        SComSupportEventInfoBO eventBo = null;
        // CWK2-0030MA 追加終了

        // 要求電文の取得
        AlarmNoticeDelBO req = (AlarmNoticeDelBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        try {
            // コネクションの取得
            conn = dscProxy.getDBConnection(req.getOpcSbtCd());

            if (conn == null) {
                writeFatalLog(context);
                // エラー情報を結果電文へ格納
                req.setDialogMessageId(C_CONNECTION_TIMEOUT_ERROR);
                req.setDialogMessage(MessageHandlerUtil.getMessage(C_CONNECTION_TIMEOUT_ERROR));
                req.setProcessResult(ProcessResultConstants.ERROR);
                // 結果電文をコンポーネントコンテキストに格納
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, req);
                throw new EscapeBusinessComponentException();
            } else if (OpcStateManager.getGekijinFlg(conn, req.getOpcSbtCd())
                    == GekijinFlgConstants.CHANGE_DELIVERY) {
                // 激甚エラー

                WarningLogHelper logHelper = new WarningLogHelper();
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setUserId(req.getUserId());
                logHelper.setMessageId("LZ00118");
                logHelper.writeLog();

                // エラーメッセージの設定
                req.setDialogMessageId("CZ00116");
                req.setDialogMessage(MessageHandlerUtil.getMessage("CZ00116"));
                req.setProcessResult(ProcessResultConstants.ERROR);

                // レスポンスをコンテキストに登録
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, req);
                throw new EscapeBusinessComponentException();
            }

            // コネクションの格納
            context.put(DB_CONNECTION_KEY, conn);
            // 検索処理実行
            AlarmNoticeDelBC bc = new AlarmNoticeDelBC(context);

            bc.action();
            // CWK2-0030MA 追加開始
            resBo = (AlarmNoticeDelBO)context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

            if (resBo != null
                    && resBo.getProcessResult() != ProcessResultConstants.ERROR
                    && resBo.getResultCount() > 0
                    && req.getTaiouId() != NullValueConstants.LONG_NULL) {
                eventBo = new SComSupportEventInfoBO(resBo);
                eventBo.setTaiouId(req.getTaiouId());
                eventBo = getSupportEventInfo(eventBo, context);
            }
            // CWK2-0030MA 追加終了
            // コミット
            conn.commit();
            conn.close();
            conn = null;

            // CWK2-0030MA 修正開始
            // イベント履歴登録
            //EventHistoryManageBO bo = new EventHistoryManageBO(req);
            //
            //// アラーム種別が端末アラーム（０）の場合
            //if (AlmSbtCdConstants.CD_ALM == req.getAlmSbt()) {
            //    bo.setMessageId(MESSAGEID_TERM);                            // 電文ＩＤ
            //// アラーム種別がシステムアラーム（１）の場合
            //} else {
            //    bo.setMessageId(MESSAGEID_SYSTEM);                          // 電文ＩＤ
            //}
            //bo.setItemNumId(EventHistoryManageBO.ITEMNUMID_DELETE);         // 項番ＩＤ
            //
            //EventHistoryUtil.addEventHistory(bo);
            // イベント履歴登録
            if (eventBo != null) {
                EventHistoryManageBO bo = new EventHistoryManageBO(req);
                // システムアラームの場合
                if (req.getAlmSbt() == AlmSbtCdConstants.CD_SYSTEM) {
                    bo.setMessageId(MESSAGEID_SYSTEM);                          // 電文ＩＤ
                    bo.setItemNumId(EventHistoryManageBO.ITEMNUMID_DELETE);     // 項番ＩＤ
                // 端末アラームの場合
                } else {
                    bo.setMessageId(MESSAGEID_TERM);                            // 電文ＩＤ
                    bo.setItemNumId(EventHistoryManageBO.ITEMNUMID_DELETE);     // 項番ＩＤ
                }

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
                bo.setEventContentsValues(new String[]{req.getAlmNm(), eventBo.getTaiouNo()});
                EventHistoryUtil.addEventHistory(bo);
            }
            // CWK2-0030MA 修正終了

        } catch (EscapeBusinessComponentException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            throw e;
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
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    writeWarningLog(context, e);
                }
            }
        }

        // 終了ログを出力する
        writeLog(context, END_MESSAGE, new String[]{FUNCTION_NAME});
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

    /**
     * <p>[概 要] 異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    private void writeFatalLog(BusinessComponentContext context) {

        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        AbstractCsMessage req = (AbstractCsMessage) context
                        .get(ICsMessage.REQUEST_MESSAGE_KEY);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(CONNECTION_TIMEOUT_ERROR);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @param e 警告ログの出力原因となった例外
     */
    private void writeWarningLog(BusinessComponentContext context, Exception e) {

        AbstractCsMessage req = (AbstractCsMessage) context
                        .get(ICsMessage.REQUEST_MESSAGE_KEY);
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(RELEASE_ERROR);
        logHelper.setException(e);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 情報ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param msgId ログ出力メッセージID
     * @param msgValues メッセージ編集パラメータ
     */
    public void writeLog(BusinessComponentContext context, String msgId, Object[] msgValues) {
        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        InformationLogHelper logHelper = new InformationLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(msgId);
        logHelper.setMessageValues(msgValues);
        logHelper.writeLog();
    }
}

/*
 * $Log: AlarmNoticeDelBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

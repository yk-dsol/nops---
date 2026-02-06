package jp.co.ntt_f.ops.operation.bizcomponent.eventhistory.eventhistorydisp.eventhistorydisp;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Iterator;
// CWK2-0097 MA 追加行
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.bizcomponent.eventhistory.EventHistoryManageBO;
// CWK2-0097 MA 追加開始
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComSupportEventInfoBO;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComSupportEventInfoGetBC;
// CWK2-0097 MA 追加終了
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.util.db.EventHistoryUtil;
import jp.co.ntt_f.ops.common.util.db.OpcStateManager;
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorydisp.eventhistorydisp.SupportInfoEntryChgBO;
import jp.co.ntt_f.ops.message.cs.support.common.SComSupportBasicEntryBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] イベント履歴情報表示のビジネストランザクションクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/16 CWK2-0097 MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田尻 秀信
 * @author 2006/08/16 山口 優 CWK2-0097 MA 操作履歴対応
 */
public class EventDispBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EventDispBT.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "イベント履歴対応履歴登録ビジネストランザクションクラス";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "EventDispBT";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(EventDispBT.class);

    /**
     * 開始ログのメッセージ ID です。
     */
    private static final String START_MESSAGE = "LZ00106";

    /**
     * 終了ログのメッセージ ID です。
     */
    private static final String END_MESSAGE = "LZ00107";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージ ID です。
     */
    private static final String CONNECTION_TIMEOUT_ERROR = "LZ00112";

    /**
     * 接続の取得に失敗した場合に出力する画面用のメッセージ ID です。
     */
    private static final String C_CONNECTION_TIMEOUT_ERROR = "CZ00108";

    /**
     * 機能のメッセージ ID です。
     */
    private static final String MESSAGEID = "BF06001";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public EventDispBT(BusinessComponentContext context) {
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

        // 開始ログを出力します。
        writeLog(context, FUNCTION_NAME, START_MESSAGE, CLASS_NAME);

        // データソースコントローラの取得します。
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        // データコネクションを宣言します。
        DBConnection conn = null;
        // リクエストオブジェクトを取得します。
        SupportInfoEntryChgBO req = (SupportInfoEntryChgBO)
                            context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        try {
            // コネクションを取得します。
            conn = dscProxy.getDBConnection(req.getOpcSbtCd());
            if (conn == null) {
                writeFatalLog(context);
                // エラー電文を取得します。
                SupportInfoEntryChgBO res = new SupportInfoEntryChgBO(
                    (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY));

                // エラーメッセージの設定します。
                res.setDialogMessageId(C_CONNECTION_TIMEOUT_ERROR);
                res.setDialogMessage(
                    MessageHandlerUtil.getMessage(C_CONNECTION_TIMEOUT_ERROR));
                res.setProcessResult(ProcessResultConstants.ERROR);

                // レスポンスをコンテキストに登録します。
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
                throw new EscapeBusinessComponentException();

            } else if (OpcStateManager.getGekijinFlg(conn, req.getOpcSbtCd())
                    == GekijinFlgConstants.CHANGE_DELIVERY) {
                // 激甚エラー

                WarningLogHelper logHelper = new WarningLogHelper();
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setUserId(req.getUserId());
                logHelper.setMessageId("LZ00118");
                logHelper.writeLog();

                // エラー電文
                SupportInfoEntryChgBO res =
                    new SupportInfoEntryChgBO((AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY));
                // エラーメッセージの設定
                res.setDialogMessageId("CZ00116");
                res.setDialogMessage(MessageHandlerUtil.getMessage("CZ00116"));
                res.setProcessResult(ProcessResultConstants.ERROR);

                // レスポンスをコンテキストに登録
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
                throw new EscapeBusinessComponentException();
            }

            // コネクションを格納します。
            context.put(DB_CONNECTION_KEY, conn);

            // 登録成功件数です。
            int successCount = 0;
            // 登録失敗件数です。
            int failureCount = 0;

            // 処理結果を格納するBO
            SupportInfoEntryChgBO res = null;
            // 対応履歴登録処理を実行します。
            IBusinessComponent ebc = new EventDispBC(context);

            // 対応履歴登録のリストを取得します。
            Iterator itr = req.getSComSupportBasicEntryBOList().iterator();
            // CWK2-0097 MA 追加開始
            // 操作履歴登録情報用のリストです。
            List eventBoList = new ArrayList();
            // CWK2-0097 MA 追加終了
            // 件数分ループします。
            while (itr.hasNext()) {
                // CWK2-0097 MA 修正開始
//                // １件のみに再設定
//                req.setSComSupportBasicEntryBO((SComSupportBasicEntryBO)itr.next());
                SComSupportBasicEntryBO entryBo = (SComSupportBasicEntryBO)itr.next();
                // 操作履歴用のＢＯを取得します。
                EventHistoryManageBO manageBo = getEventBo(entryBo);
                // １件のみに再設定
                req.setSComSupportBasicEntryBO(entryBo);
                // CWK2-0097 MA 修正終了

                // 対応履歴登録処理
                ebc.action();

                res = (SupportInfoEntryChgBO)context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

                // 処理が成功した場合
                if (res.getSuccessCount() == 1) {
                    // CWK2-0097 MA 追加開始
                    // 処理が成功した場合、操作履歴出力用ＢＯリストに設定を行います。
                    eventBoList.add(manageBo);
                    // CWK2-0097 MA 追加終了
                    successCount++;
                    conn.commit();
                } else {
                    failureCount++;
                    conn.rollback();
                }
            }

            // 処理結果格納
            res = (SupportInfoEntryChgBO)context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
            // 成功件数を設定します。
            res.setSuccessCount(successCount);
            // 失敗件数を設定します。
            res.setFailureCount(failureCount);

            // CWK2-0097 MA 追加開始
            SComSupportBasicEntryBO reqBo = (SComSupportBasicEntryBO)(req.getSComSupportBasicEntryBOList()).get(0);
            SComSupportEventInfoBO eventBo = null;
            if (reqBo.getProcessResult() != ProcessResultConstants.ERROR
                    && reqBo.getTaiouId() != NullValueConstants.LONG_NULL) {
                eventBo = new SComSupportEventInfoBO(reqBo);
                eventBo.setTaiouId(reqBo.getTaiouId());
                eventBo = getSupportEventInfo(eventBo, context);
            }
            conn.commit();
            // CWK2-0097 MA 追加終了
            conn.close();
            conn = null;

            res = new SupportInfoEntryChgBO((AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY));

            // CWK2-0097 MA 修正開始
//            if (res.getProcessResult() != ProcessResultConstants.ERROR) {
//                if (req.getSComSupportBasicEntryBOList() != null) {
//
//                    ArrayList reqList = req.getSComSupportBasicEntryBOList();
//
//                    for (int i = 0; i < reqList.size(); i++) {
//
//                        if (reqList.get(i) instanceof SComSupportBasicEntryBO) {
//
//                            SComSupportBasicEntryBO scomReqBo = (SComSupportBasicEntryBO) reqList.get(i);
//
//                            // イベント履歴管理機能実行
//                            EventHistoryManageBO bo = new EventHistoryManageBO(req);
//
//                            bo.setMessageId(MESSAGEID);
//                            bo.setItemNumId(EventHistoryManageBO.ITEMNUMID_INSERT);
//                            if (scomReqBo.getSotiId() != null) {
//                                bo.setSotiId(scomReqBo.getSotiId());
//                            }
//                            if (scomReqBo.getSitenCd() != NullValueConstants.INT_NULL) {
//                                bo.setSitenCd(scomReqBo.getSitenCd());
//                            }
//                            if (scomReqBo.getEigyoCd() != NullValueConstants.INT_NULL) {
//                                bo.setEigyoCd(scomReqBo.getEigyoCd());
//                            }
//                            if (scomReqBo.getScCd() != NullValueConstants.INT_NULL) {
//                                bo.setScCd(scomReqBo.getScCd());
//                            }
//                            if (scomReqBo.getBillId() != null) {
//                                bo.setBillId(scomReqBo.getBillId());
//                            }
//                            if (scomReqBo.getFloorCd() != NullValueConstants.INT_NULL) {
//                                bo.setFloorCd(scomReqBo.getFloorCd());
//                            }
//                            if (scomReqBo.getSisnkaiSoCd() != NullValueConstants.INT_NULL) {
//                                bo.setSisnkaiSotaCd(scomReqBo.getSisnkaiSoCd());
//                            }
//                            if (scomReqBo.getSisnjgshCd() != NullValueConstants.INT_NULL) {
//                                bo.setSisnjgshCd(scomReqBo.getSisnjgshCd());
//                            }
//                            if (scomReqBo.getBillNm() != null) {
//                                bo.setBillTaNm(scomReqBo.getBillNm());                        // ビル名称（混在）
//                            }
//                            if (scomReqBo.getFloorNm() != null) {
//                                bo.setFloorNm(scomReqBo.getFloorNm());                        // 設置フロア名称
//                            }
//                            if (scomReqBo.getSisnkaiTaNm() != null) {
//                                bo.setSisnkaiTaNm(scomReqBo.getSisnkaiTaNm());                // 設備資産会社（資産管理会社名称（混在））
//                            }
//                            if (scomReqBo.getSisnjgshNm() != null) {
//                                bo.setSisnkaiTaNm(scomReqBo.getSisnjgshNm());                 // 設備資産事業所
//                            }
//                            if (scomReqBo.getKeihousbtNm() != null) {
//                                bo.setKeihousbtNm(scomReqBo.getKeihousbtNm());                // 警報種別名称
//                            }
//                            if (scomReqBo.getKeihouNm() != null) {
//                                bo.setKeihouNm(scomReqBo.getKeihouNm());                      // 警報内容
//                            }
//
//                            if (scomReqBo.getTaioubunruiNm() != null) {
//                                bo.setTaioubunruiNm(scomReqBo.getTaioubunruiNm());            // 対応分類名称
//                            }
//                            if (scomReqBo.getTaiouSotNm() != null) {
//                                bo.setTaiouSotNm(scomReqBo.getTaiouSotNm());                  // 対応装置名称
//                            }
//                            if (scomReqBo.getSisnkaiBkRid() != NullValueConstants.LONG_NULL) {
//                                bo.setSisnkaiBkRid(scomReqBo.getSisnkaiBkRid());              // ビル資産管理会社履歴ID
//                            }
//
//                            EventHistoryUtil.addEventHistory(bo);
//                        }
//                    }
//                }
//            }
            if (eventBo != null && eventBoList != null && !eventBoList.isEmpty()) {

                for (int i = 0; i < eventBoList.size(); i++) {
                    EventHistoryManageBO bo = (EventHistoryManageBO)eventBoList.get(i);

                    bo.setMessageId(MESSAGEID);
                    bo.setItemNumId(EventHistoryManageBO.ITEMNUMID_INSERT);

                    if (bo.getSitenCd() == NullValueConstants.INT_NULL) {
                        bo.setSitenCd(eventBo.getSitenCd());                // ブロック支店ＣＤ
                        bo.setSitenRid(eventBo.getSitenRid());              // ブロック支店履歴ＩＤ
                        bo.setEigyoCd(eventBo.getEigyoCd());                // 県域支店ＣＤ
                        bo.setEigyoRid(eventBo.getEigyoRid());              // 県域支店履歴ＩＤ
                        bo.setScCd(eventBo.getScCd());                      // サービスセンタＣＤ
                        bo.setScRid(eventBo.getScRid());                    // サービスセンタ履歴ＩＤ
                        bo.setBillId(eventBo.getBillId());                  // ビルＩＤ
                        bo.setBillRid(eventBo.getBillRid());                // ビル履歴ＩＤ
                        bo.setBillTaNm(eventBo.getBillTaNm());              // ビル名称（混在）
                        bo.setFloorCd(eventBo.getFloorCd());                // 設置フロアＣＤ
                        bo.setFloorTaNm(eventBo.getFloorTaNm());            // 設置フロア名称（混在）
                        bo.setSotiId(eventBo.getSotiId());                  // 監視装置ＩＤ
                        bo.setKsouchiRid(eventBo.getKsouchiRid());          // 監視装置履歴ＩＤ
                        bo.setTaiouSotNm(eventBo.getTaiouSotNm());          // 対応装置名称
                        bo.setSisnkaiBiCd(eventBo.getSisnkaiBkCd());        // 資産管理会社ＣＤ（ビル）
                        bo.setSisnkaiBkRid(eventBo.getSisnkaiBkRid());      // 資産管理会社履歴ＩＤ（ビル）
                        bo.setSisnkaiSotaCd(eventBo.getSisnkaiSotaCd());    // 資産管理会社ＣＤ（装置・混在）
                        bo.setSisnkaiSoRid(eventBo.getSisnkaiSoRid());      // 資産管理会社履歴ＩＤ（装置）
                        bo.setSisnkaiTaNm(eventBo.getSisnkaiTaNm());        // 資産管理会社名称（混在）
                        bo.setSisnjgshCd(eventBo.getSisnjgshCd());          // 資産管理事業所ＣＤ
                        bo.setSisnjgshRid(eventBo.getSisnjgshRid());        // 資産管理事業所履歴ＩＤ
                        bo.setKeihouNm(eventBo.getKeihouNm());              // 警報内容名称
                        bo.setKeihousbtNm(eventBo.getKeihousbtNm());        // 警報種別名称
                        bo.setTaioubunruiNm(eventBo.getTaioubunruiNm());    // 対応分類名称
                    }
                    bo.setEventContentsValues(new String[]{eventBo.getTaiouNo()});
                    EventHistoryUtil.addEventHistory(bo);
                }
            }
            // CWK2-0097 MA 修正終了

            //終了ログを出力します。
            writeLog(context, FUNCTION_NAME, END_MESSAGE, CLASS_NAME);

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
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            throw e;
        } catch (Exception e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            throw new BusinessComponentException(e.getMessage(), e);
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    writeWarningLog(context, e);
                }
            }
        }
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

    // CWK2-0097 MA 追加開始
    /**
     * <p>[概 要] 対応基本情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] CWK2-0097 MA 対応により追加。</p>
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

    /**
     * <p>[概 要] 対応履歴登録情報を操作履歴登録情報に設定を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] CWK2-0097 MA 対応により追加。</p>
     * @param entryBo 対応履歴登録情報
     * @return 操作履歴登録情報
     */
    private EventHistoryManageBO getEventBo(SComSupportBasicEntryBO entryBo) {
        EventHistoryManageBO eventBo = new EventHistoryManageBO(entryBo);
        eventBo.setSitenCd(entryBo.getSitenCd());                // ブロック支店ＣＤ
        eventBo.setSitenRid(entryBo.getSitenRid());              // ブロック支店履歴ＩＤ
        eventBo.setEigyoCd(entryBo.getEigyoCd());                // 県域支店ＣＤ
        eventBo.setEigyoRid(entryBo.getEigyoRid());              // 県域支店履歴ＩＤ
        eventBo.setScCd(entryBo.getScCd());                      // サービスセンタＣＤ
        eventBo.setScRid(entryBo.getScRid());                    // サービスセンタ履歴ＩＤ
        eventBo.setBillId(entryBo.getBillId());                  // ビルＩＤ
        eventBo.setBillRid(entryBo.getBillRid());                // ビル履歴ＩＤ
        eventBo.setBillTaNm(entryBo.getBillNm());                // ビル名称（混在）
        eventBo.setFloorCd(entryBo.getFloorCd());                // 設置フロアＣＤ
        eventBo.setFloorTaNm(entryBo.getFloorNm());              // 設置フロア名称（混在）
        eventBo.setSotiId(entryBo.getSotiId());                  // 監視装置ＩＤ
        eventBo.setKsouchiRid(entryBo.getKsouchiRid());          // 監視装置履歴ＩＤ
        eventBo.setTaiouSotNm(entryBo.getTaiouSotNm());          // 対応装置名称
        eventBo.setSisnkaiBiCd(entryBo.getSisnkaiBiCd());        // 資産管理会社ＣＤ（ビル）
        eventBo.setSisnkaiBkRid(entryBo.getSisnkaiBkRid());      // 資産管理会社履歴ＩＤ（ビル）
        eventBo.setSisnkaiSotaCd(entryBo.getSisnkaiSoCd());      // 資産管理会社ＣＤ（装置・混在）
        eventBo.setSisnkaiSoRid(entryBo.getSisnkaiSoRid());      // 資産管理会社履歴ＩＤ（装置）
        eventBo.setSisnkaiTaNm(entryBo.getSisnkaiTaNm());        // 資産管理会社名称（混在）
        eventBo.setSisnjgshCd(entryBo.getSisnjgshCd());          // 資産管理事業所ＣＤ
        eventBo.setSisnjgshRid(entryBo.getSisnjgshRid());        // 資産管理事業所履歴ＩＤ
        eventBo.setKeihouNm(entryBo.getKeihouNm());              // 警報内容名称
        eventBo.setKeihousbtNm(entryBo.getKeihousbtNm());        // 警報種別名称
        eventBo.setTaioubunruiNm(entryBo.getTaioubunruiNm());    // 対応分類名称

        return eventBo;
    }
    // CWK2-0097 MA 追加終了

    /**
     * <p>[概 要] 異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    private void writeFatalLog(BusinessComponentContext context) {
        AbstractCsMessage req = (AbstractCsMessage)
                            context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(CONNECTION_TIMEOUT_ERROR);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param e 警告ログの出力原因となった例外
     */
    private void writeWarningLog(BusinessComponentContext context, Exception e) {
        AbstractCsMessage req = (AbstractCsMessage)
                            context.get(ICsMessage.REQUEST_MESSAGE_KEY);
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
     * @param functionName 実行機能名
     * @param messageId メッセージID
     * @param className クラス名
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
 * $Log: EventDispBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */

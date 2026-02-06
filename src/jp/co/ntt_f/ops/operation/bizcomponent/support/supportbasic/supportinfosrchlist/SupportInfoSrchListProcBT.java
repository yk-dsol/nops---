package jp.co.ntt_f.ops.operation.bizcomponent.support.supportbasic.supportinfosrchlist;

import java.sql.SQLException;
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
// CWK2-0092FC2 削除行
//import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.bizcomponent.eventhistory.EventHistoryManageBO;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.util.db.EventHistoryUtil;
import jp.co.ntt_f.ops.common.util.db.OpcStateManager;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportBasicOutputBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportInfoReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportInfoResBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 対応検索一覧更新のトランザクション制御クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/07/27 CWK2-0027MA  対応。
 *            2006/09/11 CWK2-0092FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 宋 万発 初版
 * @author 2006/07/27 内海 淳 CWK2-0027MA  対応
 * @author 2006/09/11 山口 優 CWK2-0092FC2 対応
 */
public class SupportInfoSrchListProcBT
        extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportInfoSrchListProcBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "対応検索一覧更新のトランザクション制御";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "SupportInfoSrchListProcBT";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SupportInfoSrchListProcBT.class);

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
    private static final String MESSAGEID = "BF0100";

    //CWK2-0027MA 削除開始
    ///**
    // * 機能のメッセージ ID です。
    // */
    //private static final String MESSAGEID_API = "BF05070";
    //CWK2-0027MA 削除終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SupportInfoSrchListProcBT(BusinessComponentContext context) {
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
    protected void doMain(BusinessComponentContext context) throws BusinessComponentException,
            EscapeBusinessComponentException {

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
        // リクエストオブジェクトを取得
        SupportInfoReqBO req = (SupportInfoReqBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        try {
            // コネクションの取得
            conn = dscProxy.getDBConnection(req.getOpcSbtCd());
            if (conn == null) {
                writeFatalLog(context, CONNECTION_TIMEOUT_ERROR, null);
                //エラー電文
                SupportInfoResBO res = new SupportInfoResBO((AbstractCsMessage)
                        context.get(ICsMessage.REQUEST_MESSAGE_KEY));

                // エラーメッセージの設定
                res.setDialogMessageId(C_CONNECTION_TIMEOUT_ERROR);
                res.setDialogMessage(MessageHandlerUtil.getMessage(C_CONNECTION_TIMEOUT_ERROR));
                res.setProcessResult(ProcessResultConstants.ERROR);

                // レスポンスをコンテキストに登録
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
                throw new EscapeBusinessComponentException();

            } else if (OpcStateManager.getGekijinFlg(conn, req.getOpcSbtCd())
                    == GekijinFlgConstants.CHANGE_DELIVERY) {
                if (req.getTaiouIdList() == null || req.getTaiouIdList().length == 0) {
                    req.setSrvGekijinFlg(GekijinFlgConstants.CHANGE_DELIVERY);
                } else {
                    req.setSrvGekijinFlg(GekijinFlgConstants.CHANGE_DELIVERY);

                    // コネクションの格納
                    context.put(DB_CONNECTION_KEY, conn);
                    // ビジネスコンポーネント
                    IBusinessComponent bc = null;

                    // 更新処理実行
                    bc = new SupportInfoSrchListProcBC(context);
                    bc.action();

                    conn.commit();
                    conn.close();
                    conn = null;

                    // 激甚エラー
                    WarningLogHelper logHelper = new WarningLogHelper();
                    logHelper.setExecutorName(FUNCTION_NAME);
                    logHelper.setUserId(req.getUserId());
                    logHelper.setMessageId("LZ00118");
                    logHelper.writeLog();

                    // エラー電文
                    SupportInfoResBO res = (SupportInfoResBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

                    // エラーメッセージの設定
                    res.setDialogMessageId("CZ00116");
                    res.setDialogMessage(MessageHandlerUtil.getMessage("CZ00116"));
                    res.setProcessResult(ProcessResultConstants.ERROR);

                    // レスポンスをコンテキストに登録
                    context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
                    throw new EscapeBusinessComponentException();
                }
            }
            // コネクションの格納
            context.put(DB_CONNECTION_KEY, conn);
            // ビジネスコンポーネント
            IBusinessComponent bc = null;

            // 更新処理実行
            bc = new SupportInfoSrchListProcBC(context);
            bc.action();

            conn.commit();
            conn.close();
            conn = null;

            SupportInfoResBO resBo = (SupportInfoResBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
            /*
             *  ▼激甚の場合は本来はエラーで画面に戻っているはずなので操作履歴登録はしません。
             */
            if (resBo.getProcessResult() != ProcessResultConstants.ERROR
                    && GekijinFlgConstants.CHANGE_DELIVERY != req.getSrvGekijinFlg()) {
                // イベント履歴登録処理
                List lstOk = resBo.getOkList();
                SupportBasicOutputBO[] lstBo = resBo.getTaiouDataList();
                SupportBasicOutputBO dataBo = null;
                // 結果、正常終了情報に関してのみ イベント履歴に書き込む。
                if (lstOk != null && lstOk.size() > 0
                        && lstBo != null && lstBo.length > 0) {
                    //CWK2-0027MA 修正開始
                    //// 記事一括更新
                    //if (req.getReqSbtCd() == SupportInfoReqBO.REQ_SBT_TAIOU_KIJI) {
                    //    for (int i = 0; i < lstOk.size(); i++) {
                    //        EventHistoryManageBO bo = new EventHistoryManageBO(req);
                    //        dataBo = getTaiouData(((Long)lstOk.get(i)).longValue(), lstBo);
                    //        if (dataBo == null) {
                    //            dataBo = new SupportBasicOutputBO();
                    //        }
                    //
                    //        bo.setMessageId(MESSAGEID_API);
                    //        bo.setItemNumId(EventHistoryManageBO.ITEMNUMID_UPDATE);
                    //        bo.setSitenCd(dataBo.getSitenCd());
                    //        bo.setEigyoCd(dataBo.getEigyoCd());
                    //        bo.setScCd(dataBo.getScCd());
                    //        bo.setScRid(dataBo.getScRid());
                    //        bo.setBillId(dataBo.getBillId());
                    //        bo.setBillTaNm(dataBo.getBillTaNm());
                    //        bo.setFloorCd(dataBo.getFloorCd());
                    //        bo.setFloorTaNm(dataBo.getFloorTaNm());
                    //        bo.setSotiId(dataBo.getSotiId());
                    //        bo.setTaiouSotNm(dataBo.getTaiouSotNm());
                    //        bo.setSisnkaiSotaCd(dataBo.getSisnkaiSotaCd());
                    //        bo.setSisnjgshCd(dataBo.getSisnjgshCd());
                    //        bo.setSisnkaiTaNm(dataBo.getSisnkaiTaNm());
                    //        bo.setKeihouNm(dataBo.getKeihouTaNm());
                    //        bo.setTaioubunruiNm(dataBo.getTaioubunruiNm());
                    //        bo.setKeihousbtNm(dataBo.getKeihousbtNm());
                    //        // ビル資産管理会社履歴IDを設定します。
                    //        bo.setSisnkaiBkRid(dataBo.getSisnkaiBkRid());
                    //
                    //        EventHistoryUtil.addEventHistory(bo);
                    //    }
                    //// 対応削除
                    //} else if (req.getReqSbtCd() == SupportInfoReqBO.REQ_SBT_TAIOU_DEL) {
                    // 対応削除
                    if (req.getReqSbtCd() == SupportInfoReqBO.REQ_SBT_TAIOU_DEL) {
                    //CWK2-0027MA 修正終了
                        for (int i = 0; i < lstOk.size(); i++) {
                            EventHistoryManageBO bo = new EventHistoryManageBO(req);
                            dataBo = getTaiouData(((Long)lstOk.get(i)).longValue(), lstBo);
                            if (dataBo == null) {
                                dataBo = new SupportBasicOutputBO();
                            }

                            bo.setMessageId(MESSAGEID);
                            bo.setItemNumId(EventHistoryManageBO.ITEMNUMID_DELETE);
                            //CWK2-0027MA 修正開始
                            //bo.setSitenCd(dataBo.getSitenCd());
                            //bo.setEigyoCd(dataBo.getEigyoCd());
                            //bo.setScCd(dataBo.getScCd());
                            //bo.setScRid(dataBo.getScRid());
                            //bo.setBillId(dataBo.getBillId());
                            //bo.setBillTaNm(dataBo.getBillTaNm());
                            bo.setSitenCd(dataBo.getSitenCd());
                            bo.setSitenRid(dataBo.getSitenRid());
                            bo.setEigyoCd(dataBo.getEigyoCd());
                            bo.setEigyoRid(dataBo.getEigyoRid());
                            bo.setScCd(dataBo.getScCd());
                            bo.setScRid(dataBo.getScRid());
                            bo.setBillId(dataBo.getBillId());
                            bo.setBillRid(dataBo.getBillRid());
                            bo.setBillTaNm(dataBo.getBillTaNm());
                            bo.setFloorCd(dataBo.getFloorCd());
                            bo.setFloorTaNm(dataBo.getFloorTaNm());
                            bo.setSotiId(dataBo.getSotiId());
                            bo.setKsouchiRid(dataBo.getKsouchiRid());
                            bo.setTaiouSotNm(dataBo.getTaiouSotNm());
                            bo.setSisnkaiSotaCd(dataBo.getSisnkaiSotaCd());
                            bo.setSisnkaiSoRid(dataBo.getSisnkaiSoRid());
                            bo.setSisnjgshCd(dataBo.getSisnjgshCd());
                            bo.setSisnjgshRid(dataBo.getSisnjgshRid());
                            bo.setSisnkaiTaNm(dataBo.getSisnkaiTaNm());
                            bo.setKeihouNm(dataBo.getKeihouTaNm());
                            bo.setTaioubunruiNm(dataBo.getTaioubunruiNm());
                            bo.setKeihousbtNm(dataBo.getKeihousbtNm());
                            bo.setSisnkaiBiCd(dataBo.getSisnkaiCd());
                            bo.setSisnkaiBkRid(dataBo.getSisnkaiBkRid());
                            bo.setEventContentsValues(new String[] {dataBo.getTaiouNo()});
                            //CWK2-0027MA 修正終了

                            EventHistoryUtil.addEventHistory(bo);
                        }
                    // 対応完了
                    } else if (req.getReqSbtCd() == SupportInfoReqBO.REQ_SBT_TAIOU_END) {
                        for (int i = 0; i < lstOk.size(); i++) {
                            EventHistoryManageBO bo = new EventHistoryManageBO(req);
                            dataBo = getTaiouData(((Long)lstOk.get(i)).longValue(), lstBo);
                            if (dataBo == null) {
                                dataBo = new SupportBasicOutputBO();
                            }

                            bo.setMessageId(MESSAGEID);
                            bo.setItemNumId(EventHistoryManageBO.ITEMNUMID_INSERT);
                            //CWK2-0027MA 修正開始
                            //bo.setSitenCd(dataBo.getSitenCd());
                            //bo.setEigyoCd(dataBo.getEigyoCd());
                            //bo.setScCd(dataBo.getScCd());
                            //bo.setScRid(dataBo.getScRid());
                            //bo.setBillId(dataBo.getBillId());
                            //bo.setBillTaNm(dataBo.getBillTaNm());
                            bo.setSitenCd(dataBo.getSitenCd());
                            bo.setSitenRid(dataBo.getSitenRid());
                            bo.setEigyoCd(dataBo.getEigyoCd());
                            bo.setEigyoRid(dataBo.getEigyoRid());
                            bo.setScCd(dataBo.getScCd());
                            bo.setScRid(dataBo.getScRid());
                            bo.setBillId(dataBo.getBillId());
                            bo.setBillRid(dataBo.getBillRid());
                            bo.setBillTaNm(dataBo.getBillTaNm());
                            bo.setFloorCd(dataBo.getFloorCd());
                            bo.setFloorTaNm(dataBo.getFloorTaNm());
                            bo.setSotiId(dataBo.getSotiId());
                            bo.setKsouchiRid(dataBo.getKsouchiRid());
                            bo.setTaiouSotNm(dataBo.getTaiouSotNm());
                            bo.setSisnkaiSotaCd(dataBo.getSisnkaiSotaCd());
                            bo.setSisnkaiSoRid(dataBo.getSisnkaiSoRid());
                            bo.setSisnjgshCd(dataBo.getSisnjgshCd());
                            bo.setSisnjgshRid(dataBo.getSisnjgshRid());
                            bo.setSisnkaiTaNm(dataBo.getSisnkaiTaNm());
                            bo.setKeihouNm(dataBo.getKeihouTaNm());
                            bo.setTaioubunruiNm(dataBo.getTaioubunruiNm());
                            bo.setKeihousbtNm(dataBo.getKeihousbtNm());
                            bo.setSisnkaiBiCd(dataBo.getSisnkaiCd());
                            bo.setSisnkaiBkRid(dataBo.getSisnkaiBkRid());
                            bo.setEventContentsValues(new String[] {dataBo.getTaiouNo()});
                            //CWK2-0027MA 修正終了

                            EventHistoryUtil.addEventHistory(bo);
                        }
                    // 再対応
                    } else if (req.getReqSbtCd() == SupportInfoReqBO.REQ_SBT_TAIOU_REDO) {
                        for (int i = 0; i < lstOk.size(); i++) {
                            EventHistoryManageBO bo = new EventHistoryManageBO(req);
                            dataBo = getTaiouData(((Long)lstOk.get(i)).longValue(), lstBo);
                            if (dataBo == null) {
                                dataBo = new SupportBasicOutputBO();
                            }

                            bo.setMessageId(MESSAGEID);
                            bo.setItemNumId(EventHistoryManageBO.ITEMNUMID_UPDATE);
                            //CWK2-0027MA 修正開始
                            //bo.setSitenCd(dataBo.getSitenCd());
                            //bo.setEigyoCd(dataBo.getEigyoCd());
                            //bo.setScCd(dataBo.getScCd());
                            //bo.setScRid(dataBo.getScRid());
                            //bo.setBillId(dataBo.getBillId());
                            //bo.setBillTaNm(dataBo.getBillTaNm());
                            bo.setSitenCd(dataBo.getSitenCd());
                            bo.setSitenRid(dataBo.getSitenRid());
                            bo.setEigyoCd(dataBo.getEigyoCd());
                            bo.setEigyoRid(dataBo.getEigyoRid());
                            bo.setScCd(dataBo.getScCd());
                            bo.setScRid(dataBo.getScRid());
                            bo.setBillId(dataBo.getBillId());
                            bo.setBillRid(dataBo.getBillRid());
                            bo.setBillTaNm(dataBo.getBillTaNm());
                            bo.setFloorCd(dataBo.getFloorCd());
                            bo.setFloorTaNm(dataBo.getFloorTaNm());
                            bo.setSotiId(dataBo.getSotiId());
                            bo.setKsouchiRid(dataBo.getKsouchiRid());
                            bo.setTaiouSotNm(dataBo.getTaiouSotNm());
                            bo.setSisnkaiSotaCd(dataBo.getSisnkaiSotaCd());
                            bo.setSisnkaiSoRid(dataBo.getSisnkaiSoRid());
                            bo.setSisnjgshCd(dataBo.getSisnjgshCd());
                            bo.setSisnjgshRid(dataBo.getSisnjgshRid());
                            bo.setSisnkaiTaNm(dataBo.getSisnkaiTaNm());
                            bo.setKeihouNm(dataBo.getKeihouTaNm());
                            bo.setTaioubunruiNm(dataBo.getTaioubunruiNm());
                            bo.setKeihousbtNm(dataBo.getKeihousbtNm());
                            bo.setSisnkaiBiCd(dataBo.getSisnkaiCd());
                            bo.setSisnkaiBkRid(dataBo.getSisnkaiBkRid());
                            bo.setEventContentsValues(new String[] {dataBo.getTaiouNo()});
                            //CWK2-0027MA 修正終了

                            EventHistoryUtil.addEventHistory(bo);
                        }
                    }
                }
            }
        } catch (EscapeBusinessComponentException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            throw e;
        } catch (BusinessComponentException e) {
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
                    writeWarningLog(context, RELEASE_ERROR, e);
                }
            }

            if (MHH.isDebug()) {
                MHH.debug("res:" + context.get(ICsMessage.RESPONSE_MESSAGE_KEY));
                MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
            }

            // 終了ログを出力する
            writeLog(context, END_MESSAGE, new String[]{FUNCTION_NAME});
        }
    }

    // CWK2-0092FC2 削除開始
//    /**
//     * <p>[概 要] 例外発生時の処理を実行します。</p>
//     * <p>[詳 細] 例外発生時の処理を行います。</p>
//     * <p>[備 考] CWK2-0092FC2 対応により削除。</p>
//     * @param context 共有オブジェクト格納オブジェクト
//     * @param e Exceptionから派生した例外
//     * @throws BusinessComponentException 例外発生時処理の実行に失敗した場合
//     * @throws EscapeBusinessComponentException 例外発生時処理の実行に失敗した場合
//     */
//    protected void doCatch(BusinessComponentContext context, Exception e) throws BusinessComponentException,
//            EscapeBusinessComponentException {
//        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
//        ErrorLogHelper logHelper = new ErrorLogHelper();
//        logHelper.setExecutorName(FUNCTION_NAME);
//        logHelper.setUserId(req.getUserId());
//        logHelper.setException(e);
//        logHelper.writeLog();
//    }
    // CWK2-0092FC2 削除終了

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
     * <p>[概 要] 異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param msgId ログ出力メッセージID
     * @param e 警告ログの出力原因となった例外
     */
    private void writeFatalLog(BusinessComponentContext context, String msgId, Exception e) {
        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(msgId);
        logHelper.setException(e);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param msgId ログ出力メッセージID
     * @param e 警告ログの出力原因となった例外
     */
    private void writeWarningLog(BusinessComponentContext context, String msgId, Exception e) {
        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(msgId);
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

    /**
     * <p>[概 要] 対応情報リストから、指定された対応情報の取得を行う。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param lngTaiouId 対応情報ＩＤ
     * @param lstBo 対応情報の配列
     * @return 対応情報
     */
    public SupportBasicOutputBO getTaiouData(long lngTaiouId, SupportBasicOutputBO[] lstBo) {

        SupportBasicOutputBO dataBo = null;
        // 設定された対応情報リスト分繰り返す。
        for (int i = 0; i < lstBo.length; i++) {
            dataBo = lstBo[i];
            if (dataBo.getTaiouId() == lngTaiouId) {
                return dataBo;
            }
        }
        return null;
    }
}

/*
 * $Log: SupportInfoSrchListProcBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

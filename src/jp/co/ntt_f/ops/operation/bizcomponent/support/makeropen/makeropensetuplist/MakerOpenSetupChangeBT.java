package jp.co.ntt_f.ops.operation.bizcomponent.support.makeropen.makeropensetuplist;

import java.sql.SQLException;
import java.util.HashMap;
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
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.bizcomponent.eventhistory.EventHistoryManageBO;
// CWK2-0029MA 追加開始
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComSupportEventInfoBO;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComSupportEventInfoGetBC;
// CWK2-0029MA 追加終了
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
// CWK2-0029MA 追加行
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.util.db.EventHistoryUtil;
import jp.co.ntt_f.ops.common.util.db.OpcStateManager;
import jp.co.ntt_f.ops.message.cs.support.makeropen.makeropensetuplist.MakerOpenSetupChangeBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] メーカ公開設定情報変更ビジネストランザクションです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/03 CWK2-0029MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩
 * @author 2006/08/03 山口 優 CWK2-0029MA 操作履歴項目設定対応
 */
public class MakerOpenSetupChangeBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MakerOpenSetupChangeBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名を格納し、返却します。
     */
    private static final String FUNCTION_NAME = "メーカ公開設定情報変更ビジネストランザクション";

    /**
     * 実行機能IDです。
     */
    private static final String FUNCTION_ID = "F05100";

    /**
     * 機能のメッセージ ID です。
     */
    private static final String MESSAGEID = "BF5100";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(MakerOpenSetupChangeBT.class);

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
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MakerOpenSetupChangeBT(BusinessComponentContext context) {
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

        // データソースコントローラの取得
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        // データコネクション
        DBConnection conn = null;
        // リクエストオブジェクトを取得
        MakerOpenSetupChangeBO req = (MakerOpenSetupChangeBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        try {
            // コネクションの取得
            conn = dscProxy.getDBConnection(req.getOpcSbtCd());
            if (conn == null) {
                writeFatalLog(context);
                // エラー電文
                MakerOpenSetupChangeBO res =
                    new MakerOpenSetupChangeBO((AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY));

                // エラーメッセージの設定
                res.setDialogMessageId(C_CONNECTION_TIMEOUT_ERROR);
                res.setDialogMessage(MessageHandlerUtil.getMessage(C_CONNECTION_TIMEOUT_ERROR));
                res.setProcessResult(ProcessResultConstants.ERROR);

                // レスポンスをコンテキストに登録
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
                MakerOpenSetupChangeBO res =
                    new MakerOpenSetupChangeBO((AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY));
                // エラーメッセージの設定
                res.setDialogMessageId("CZ00116");
                res.setDialogMessage(MessageHandlerUtil.getMessage("CZ00116"));
                res.setProcessResult(ProcessResultConstants.ERROR);

                // レスポンスをコンテキストに登録
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
                throw new EscapeBusinessComponentException();
            }

            // コネクションの格納
            context.put(DB_CONNECTION_KEY, conn);
            // 登録処理実行
            IBusinessComponent ibc = new MakerOpenSetupChangeBC(context);
            ibc.action();
            // CWK2-0029MA 追加開始
            MakerOpenSetupChangeBO resBo = (MakerOpenSetupChangeBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
            SComSupportEventInfoBO eventBo = null;
            if (resBo.getProcessResult() != ProcessResultConstants.ERROR
                    && req.getTaiouId() != NullValueConstants.LONG_NULL) {
                eventBo = new SComSupportEventInfoBO(resBo);
                eventBo.setTaiouId(resBo.getTaiouId());
                eventBo = getSupportEventInfo(eventBo, context);
            }
            // CWK2-0029MA 追加終了
            conn.commit();

            conn.close();
            conn = null;

            // CWK2-0029MA 修正開始
//            EventHistoryManageBO bo = new EventHistoryManageBO(req);
//
//            bo.setMessageId(MESSAGEID);
//
//            if (req.getChangeDiv() == MakerOpenSetupChangeBO.ENTRY) {
//                bo.setItemNumId(EventHistoryManageBO.ITEMNUMID_INSERT);
//
//                // メーカ公開設定情報レコードのリスト
//                List list = req.getRecordList();
//                // 1レコードを表すMAP
//                HashMap record = null;
//                // イベント履歴の登録
//                for (int i = 0; i < list.size(); i++) {
//                    record = (HashMap)list.get(i);
//                    bo.setEventContentsValues(
//                            new String[]{(String) record.get(MakerOpenSetupChangeBO.MAKER_NM_KEY)}); // 置換文字列
//                    EventHistoryUtil.addEventHistory(bo);
//                }
//
//            } else if (req.getChangeDiv() == MakerOpenSetupChangeBO.DELETE) {
//                bo.setItemNumId(EventHistoryManageBO.ITEMNUMID_DELETE);
//                EventHistoryUtil.addEventHistory(bo);
//            }
            if (eventBo != null) {
                // 設定パラメータ
                EventHistoryManageBO bo = new EventHistoryManageBO(req);
                bo.setMessageId(MESSAGEID);                         // 電文ＩＤ
                // 項番ＩＤ
                if (req.getChangeDiv() == MakerOpenSetupChangeBO.ENTRY) {
                    bo.setItemNumId(EventHistoryManageBO.ITEMNUMID_INSERT);
                } else if (req.getChangeDiv() == MakerOpenSetupChangeBO.DELETE) {
                    bo.setItemNumId(EventHistoryManageBO.ITEMNUMID_DELETE);
                }
                bo.setUserkbnNm(resBo.getUserId());                 // ユーザ区分名称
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

                // メーカ公開設定情報レコードのリスト
                List list = req.getRecordList();
                // 1レコードを表すMAP
                HashMap record = null;
                // イベント履歴の登録
                for (int i = 0; i < list.size(); i++) {
                    record = (HashMap)list.get(i);
                    // 使用する内容置換文字列
                    bo.setEventContentsValues(
                        new String[]{eventBo.getTaiouNo(), (String) record.get(MakerOpenSetupChangeBO.MAKER_NM_KEY)});
                    EventHistoryUtil.addEventHistory(bo);
                }
            }
            // CWK2-0029MA 修正終了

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
    }

    // CWK2-0029MA 追加開始
    /**
     * <p>[概 要] 対応基本情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] CWK2-0029MA 対応により追加。</p>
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
    // CWK2-0029MA 追加終了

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
}

/*
 * $Log: MakerOpenSetupChangeBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

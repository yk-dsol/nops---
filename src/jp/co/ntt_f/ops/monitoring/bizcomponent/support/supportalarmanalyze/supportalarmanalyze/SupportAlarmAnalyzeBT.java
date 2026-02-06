package jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.supportalarmanalyze;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
//CWK2-0001SP 削除開始
//import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
//import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
//CWK2-0001SP 削除終了
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
//v3_2-035 追加開始
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.db.HintClause;
//v3_2-035 追加終了
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
//CWK2-0012PT2 追加
import jp.co.ntt_f.ops.common.constants.AutoTaioFlgConstants;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
//v3_2-035 追加開始
import jp.co.ntt_f.ops.common.constants.GyoukakuFlgConstants;
import jp.co.ntt_f.ops.common.constants.MbFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
//v3_2-035 追加終了
//v2_2-23 追加
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.util.db.OpcStateManager;
import jp.co.ntt_f.ops.message.eis.node.items.AutoDevFlg;
//CWK2-0012PT2 追加
//v3_2-035 変更行
//import jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.systemalarmmanage.SystemAlarmManageBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.NoticeInfoManage.NoticeInfoManage.NoticeInfoManagementBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.autosupportissue.AutoSupportIssueBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.autosupportpublish.AutoSupportPublishBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 対応警報分析機能ビジネストランザクションです。</p>
 * <p>[詳 細] 監視装置から通知された警報情報を分析する。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/03/20 CWK2-0001SP 対応。
 *            2006/05/09 CWK2-0018SP 対応。
 *            2006/05/26 CWK2-0012PT2 対応。
 *            2006/06/28 CWK2-0161SP 対応。
 *            2006/12/27 v2_2-23 対応。
 *            2007/04/13 CW22-0294SI 対応。
 *            2007/12/28 v3_2-035 変更。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 邊 煕福 初版
 * @author 2006/03/20 内海 淳 CWK2-0001SP 対応
 * @author 2006/05/09 藤本 勇人 CWK2-0018SP
 * @author 2006/05/26 藤本 勇人 CWK2-0012PT2
 * @author 2006/06/28 藤本 勇人 CWK2-0161SP 対応
 * @author 2006/12/27 寺下 真理子 v2_2-23 対応
 * @author 2007/04/12 寺下 真理子 CW22-0294SI 対応
 * @author 2007/12/28 山田 直樹 v3_2-035 対応
 */
public class SupportAlarmAnalyzeBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportAlarmAnalyzeBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名。
     */
    private static final String FUNCTION_NAME = "対応警報分析機能";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SupportAlarmAnalyzeBT.class);

    /**
     * データベース異常ログのメッセージID です。
     */
    private static final String DB_ERROR = "LZ00101";

    /**
     * 電文異常ログのメッセージID です。
     */
    private static final String BO_ERROR = "LZ00105";

    /**
     * 開始ログのメッセージID です。
     */
    private static final String START = "LZ00106";

    /**
     * 終了ログのメッセージID です。
     */
    private static final String END = "LZ00107";

    /**
     * システム異常ログのメッセージID です。
     */
    private static final String SYSTEM_ERROR = "LZ00104";

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージID です。
     */
    private static final String CONNECTION_TIMEOUT_ERROR = "LZ00112";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * クラスの名です。
     */
    private static final String CLASSNAME = "SupportAlarmAnalyzeBT";

    //CWK2-0018SP 追加開始
    /**
     * 機能進捗(初期/システムアラーム完了)
     */
    private static final int TRAN_STAT_INIT = 0;

    /**
     * 機能進捗(自動発行完了)
     */
    private static final int TRAN_STAT_ISSUE_CMP = 1;

    /**
     * 機能進捗(自動配信完了)
     */
    private static final int TRAN_STAT_PUBLISH_CMP = 2;

    /**
     * トランザクションポイント（警報）です。
     * 警報配列のトランザクション進捗を管理します。
     */
    private int tranPointAlarm = 0;

    /**
     * トランザクションポイント（機能）です。
     * 機能進捗を管理します。
     */
    private int tranPointFunc = 0;

    //CWK2-0018SP 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SupportAlarmAnalyzeBT(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                throws BusinessComponentException, EscapeBusinessComponentException {

        SupportAlarmAnalyzeLogUtil log = new SupportAlarmAnalyzeLogUtil();
        // 開始ログを出力する
        log.writeStartLog(context, FUNCTION_NAME, START, CLASSNAME);

        //CWK2-0001SP 修正
        //if (context.get(ICsMessage.REQUEST_MESSAGE_KEY) instanceof EditInfoAlarmBO) {
        if (context.get(ICsMessage.REQUEST_MESSAGE_KEY) instanceof EditInfoAlarmListBO) {

            DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
            // データコネクション
            DBConnection conn = null;
            //CWK2-0001SP 修正開始
            //EditInfoAlarmBO editInfoBo = (EditInfoAlarmBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
            EditInfoAlarmListBO editInfoListBo = (EditInfoAlarmListBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
            List lstAlarmInfo = null;
            EditInfoAlarmBO editInfoBo = null;
            //CWK2-0001SP 修正終了

            try {
                // コネクションの取得
                //CWK2-0001SP 修正
                //conn = dscProxy.getDBConnection(editInfoBo.getOpcSbtCd());
                conn = dscProxy.getDBConnection(editInfoListBo.getOpcSbtCd());
                if (conn == null) {
                    log.writeFatalLog(context, FUNCTION_NAME, CONNECTION_TIMEOUT_ERROR);

                    throw new EscapeBusinessComponentException();
                //CWK2-0001SP 修正開始
                //} else if (OpcStateManager.getGekijinFlg(conn, editInfoBo.getOpcSbtCd())
                } else if (OpcStateManager.getGekijinFlg(conn, editInfoListBo.getOpcSbtCd())
                        == GekijinFlgConstants.CHANGE_DELIVERY) {
                    // 激甚エラー

                    WarningLogHelper logHelper = new WarningLogHelper();
                    logHelper.setExecutorName(FUNCTION_NAME);
                    //CWK2-0001SP 修正開始
                    //logHelper.setUserId(editInfoBo.getUserId());
                    logHelper.setUserId(editInfoListBo.getUserId());
                    logHelper.setMessageId("LZ00118");
                    logHelper.writeLog();

                    // エラー電文
                    //CWK2-0001SP 修正
                    //EditInfoAlarmBO res =
                    //    new EditInfoAlarmBO((AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY));
                    EditInfoAlarmListBO res =
                        new EditInfoAlarmListBO((AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY));
                    //CWK2-0001SP 修正
                    // エラーメッセージの設定
                    res.setDialogMessageId("CZ00116");
                    res.setDialogMessage(MessageHandlerUtil.getMessage("CZ00116"));
                    res.setProcessResult(ProcessResultConstants.ERROR);

                    // レスポンスをコンテキストに登録
                    context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
                    throw new EscapeBusinessComponentException();

                }

                //CWK2-0001SP 追加開始
                lstAlarmInfo = editInfoListBo.getAlarmInfoList();

                if (MHH.isDebug()) {
                    MHH.debug("■■■ 対応警報分析グループ ■■■");
                    MHH.debug("■■■ 総Ｇ件数：" + lstAlarmInfo.size() + " ■■■");
                }

                // コネクションの格納
                context.put(DB_CONNECTION_KEY, conn);

                //CWK2-0018SP 追加開始
                // トランザクションポイントの初期化
                if (!dbProblemRetryFlg) {
                    tranPointAlarm = 0;
                    tranPointFunc = TRAN_STAT_INIT;
                }
                //CWK2-0018SP 追加終了

                //CWK2-0018SP 修正開始
                //for (int i = 0; i < lstAlarmInfo.size(); i++) {
                //    editInfoBo = (EditInfoAlarmBO)lstAlarmInfo.get(i);
                for (; tranPointAlarm < lstAlarmInfo.size(); tranPointAlarm++) {
                    editInfoBo = (EditInfoAlarmBO)lstAlarmInfo.get(tranPointAlarm);
                //CWK2-0018SP 修正終了
                    if (MHH.isDebug()) {
                        MHH.debug("■■■ 対応警報分析 ■■■");
                        MHH.debug("■■■ (№" + (tranPointAlarm + 1) + ") ■■■");
                        MHH.debug("■■■ (tranPointFunc:" + tranPointFunc + ") ■■■");
                    }

                    //CW22-0294 削除開始
                    //v2_2-23 追加開始
                    //対応自動発行実行判定用のフラグです。
                    //対応自動発行を実行した際にtrueにします。
                    //boolean exectionFlg = false;
                    //v2_2-23 追加終了
                    //CW22-0294 削除終了

                    //CWK2-0018SP 追加開始
                    // 警報の２次解析及び、自動発行処理を行う。
                    // 自動発行のトランザクション開始
                    // DB障害以外のエラーの場合は、ログ出力後継続して自動配信処理を実行
                    if (tranPointFunc == TRAN_STAT_INIT) {

                        try {
                            // ビジネスオブジェクトの格納
                            context.put(ICsMessage.REQUEST_MESSAGE_KEY, editInfoBo);
                            // BC実行
                            SupportAlarmAnalyzeBC bc = new SupportAlarmAnalyzeBC(context);
                            bc.action();

                            //CWK2-0012PT2 削除
                            //// 自動発行処理のコミット
                            //conn.commit();

                        //CWK2-0012PT2 削除開始
                        //} catch (SQLException e1) {
                        //    log.writeWarningLog(e1, getFunctionName(), SYSTEM_ERROR);
                        //    if (conn != null) {
                        //        try {
                        //            conn.rollback();
                        //        } catch (SQLException rbEx) {
                        //            throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                        //        }
                        //    }
                        //    if (isCauseDbProblem(e1)) {
                        //        throw new BusinessComponentException(e1.getMessage(), e1);
                        //    }
                        //CWK2-0012PT2 削除終了
                        } catch (EscapeBusinessComponentException e1) {
                            // CWK2-0161SP 削除開始
                            // log.writeWarningLog(e1, getFunctionName(), SYSTEM_ERROR);
                            // CWK2-0161SP 削除終了
                            if (conn != null) {
                                try {
                                    conn.rollback();
                                } catch (SQLException rbEx) {
                                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                                }
                            }
                            if (isCauseDbProblem(e1)) {
                                throw new BusinessComponentException(e1.getMessage(), e1);
                            }
                            //CWK2-0012PT2 追加
                            // 分析失敗の警報は処理継続しない
                            tranPointFunc = TRAN_STAT_INIT;
                            continue;
                        } catch (BusinessComponentException e1) {
                            // CWK2-0161SP 修正開始
                            //log.writeWarningLog(e1, getFunctionName(), SYSTEM_ERROR);
                            writeFatalLog(context, e1, getFunctionName(), SYSTEM_ERROR);
                            // CWK2-0161SP 修正終了
                            if (conn != null) {
                                try {
                                    conn.rollback();
                                } catch (SQLException rbEx) {
                                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                                }
                            }
                            if (isCauseDbProblem(e1)) {
                                throw e1;
                            }
                            //CWK2-0012PT2 追加
                            // 分析失敗の警報は処理継続しない
                            tranPointFunc = TRAN_STAT_INIT;
                            continue;
                        } catch (Exception e1) {
                            // CWK2-0161SP 修正開始
                            // log.writeWarningLog(e1, getFunctionName(), SYSTEM_ERROR);
                            writeFatalLog(context, e1, getFunctionName(), SYSTEM_ERROR);
                            // CWK2-0161SP 修正終了
                            if (conn != null) {
                                try {
                                    conn.rollback();
                                } catch (SQLException rbEx) {
                                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                                }
                            }
                            if (isCauseDbProblem(e1)) {
                                throw new BusinessComponentException(e1.getMessage(), e1);
                            }
                            //CWK2-0012PT2 追加
                            // 分析失敗の警報は処理継続しない
                            tranPointFunc = TRAN_STAT_INIT;
                            continue;
                        }

                        //CWK2-0012PT2 追加開始 SupportAlarmAnalyzeBCより処理タイミング移行
                        try {
                            // ビジネスオブジェクトの格納
                            context.put(ICsMessage.REQUEST_MESSAGE_KEY, editInfoBo);

                            // 対応基本IDがNULLかつ自動発行設定がONである警報分析対象の警報は自動発行処理実行
                            // 復旧警報は条件に関係なく復旧日時更新のため自動発行処理実行

                            //v2_2-23 修正開始
                            //if (editInfoBo.getTaiouId() == NullValueConstants.LONG_NULL
                            //        && editInfoBo.getAutoTaioFlg() == AutoTaioFlgConstants.AUTO_SUPPORT
                            //        && editInfoBo.getAlarmAnalyzeFlg()
                            //        || editInfoBo.getHeHuFlg() == HeHuFlgConstants.RESTORATION) {

                            //ただし、対応基本IDは停電以外のときのみ判定する。
                            boolean taiouIdFlg = true;
                            if (editInfoBo.getKeihousbtCd() != KeihouSbtCdConstants.POWER_FAILURE
                                    && editInfoBo.getTaiouId() != NullValueConstants.LONG_NULL) {
                                taiouIdFlg = false;
                            }
                            if (taiouIdFlg
                                    && editInfoBo.getAutoTaioFlg() == AutoTaioFlgConstants.AUTO_SUPPORT
                                    && editInfoBo.getAlarmAnalyzeFlg()
                                    || editInfoBo.getHeHuFlg() == HeHuFlgConstants.RESTORATION) {
                            //v2_2-23 修正終了

                                // ビジネスオブジェクトの格納
                                context.put(ICsMessage.REQUEST_MESSAGE_KEY, editInfoBo);
                                // 自動発行機能を起動する
                                AutoSupportIssueBC autoSupportBc = new AutoSupportIssueBC(context);
                                autoSupportBc.action();

                                //CW22-0294SI 削除開始
                                //v2_2-23 追加開始
                                //自動発行機能を実行したので、trueにします。
                                //exectionFlg = true;
                                //v2_2-23 追加終了
                                //CW22-0294SI 削除終了

                            }

                            // 自動発行処理のコミット
                            conn.commit();
                            // CWK2-0161SP 追加開始
                            // コミット成功時、対応基本を採番している場合は、BOの対応基本IDに反映する。
                            if (editInfoBo.getTaiouIdTmp() != NullValueConstants.LONG_NULL) {
                                editInfoBo.setTaiouId(editInfoBo.getTaiouIdTmp());
                            }
                            // CWK2-0161SP 追加終了
                        } catch (SQLException e1) {
                            // CWK2-0161SP 修正開始
                            // log.writeWarningLog(e1, getFunctionName(), SYSTEM_ERROR);
                            writeFatalLog(context, e1, getFunctionName(), SYSTEM_ERROR);
                            // CWK2-0161SP 修正終了
                            if (conn != null) {
                                try {
                                    conn.rollback();
                                } catch (SQLException rbEx) {
                                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                                }
                            }
                            if (isCauseDbProblem(e1)) {
                                throw new BusinessComponentException(e1.getMessage(), e1);
                            }
                        } catch (EscapeBusinessComponentException e1) {
                            // CWK2-0161SP 削除開始
                            // log.writeWarningLog(e1, getFunctionName(), SYSTEM_ERROR);
                            // CWK2-0161SP 削除終了
                            if (conn != null) {
                                try {
                                    conn.rollback();
                                } catch (SQLException rbEx) {
                                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                                }
                            }
                            if (isCauseDbProblem(e1)) {
                                throw new BusinessComponentException(e1.getMessage(), e1);
                            }
                        } catch (BusinessComponentException e1) {
                            // CWK2-0161SP 修正開始
                            // log.writeWarningLog(e1, getFunctionName(), SYSTEM_ERROR);
                            writeFatalLog(context, e1, getFunctionName(), SYSTEM_ERROR);
                            // CWK2-0161SP 修正終了
                            if (conn != null) {
                                try {
                                    conn.rollback();
                                } catch (SQLException rbEx) {
                                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                                }
                            }
                            if (isCauseDbProblem(e1)) {
                                throw e1;
                            }
                        } catch (Exception e1) {
                            // CWK2-0161SP 修正開始
                            // log.writeWarningLog(e1, getFunctionName(), SYSTEM_ERROR);
                            writeFatalLog(context, e1, getFunctionName(), SYSTEM_ERROR);
                            // CWK2-0161SP 修正終了
                            if (conn != null) {
                                try {
                                    conn.rollback();
                                } catch (SQLException rbEx) {
                                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                                }
                            }
                            if (isCauseDbProblem(e1)) {
                                throw new BusinessComponentException(e1.getMessage(), e1);
                            }
                        }
                        //CWK2-0012PT2 追加終了

                        // 自動発行処理完了
                        tranPointFunc = TRAN_STAT_ISSUE_CMP;

                    }

                    // 自動配信処理
                    if (tranPointFunc == TRAN_STAT_ISSUE_CMP) {

                        // ビジネスオブジェクトの格納
                        context.put(ICsMessage.REQUEST_MESSAGE_KEY, editInfoBo);

                        //CWK2-0012PT2 追加開始 SupportAlarmAnalyzeBCより処理タイミング移行
                        try {

                            // 直近の対応基本取得を行う
                            SupportBasicSearchBC supportBasicSearch = new SupportBasicSearchBC(context);
                            supportBasicSearch.action();

                        } catch (EscapeBusinessComponentException e1) {
                            // CWK2-0161SP 削除開始
                            // log.writeWarningLog(e1, getFunctionName(), SYSTEM_ERROR);
                            // CWK2-0161SP 削除終了
                            if (conn != null) {
                                try {
                                    conn.rollback();
                                } catch (SQLException rbEx) {
                                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                                }
                            }
                            if (isCauseDbProblem(e1)) {
                                throw new BusinessComponentException(e1.getMessage(), e1);
                            }
                            // 分析失敗の警報は処理継続しない
                            tranPointFunc = TRAN_STAT_INIT;
                            continue;
                        } catch (BusinessComponentException e1) {
                            // CWK2-0161SP 修正開始
                            // log.writeWarningLog(e1, getFunctionName(), SYSTEM_ERROR);
                            writeFatalLog(context, e1, getFunctionName(), SYSTEM_ERROR);
                            // CWK2-0161SP 修正終了
                            if (conn != null) {
                                try {
                                    conn.rollback();
                                } catch (SQLException rbEx) {
                                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                                }
                            }
                            if (isCauseDbProblem(e1)) {
                                throw e1;
                            }
                            // 分析失敗の警報は処理継続しない
                            tranPointFunc = TRAN_STAT_INIT;
                            continue;
                        } catch (Exception e1) {
                            // CWK2-0161SP 修正開始
                            // log.writeWarningLog(e1, getFunctionName(), SYSTEM_ERROR);
                            writeFatalLog(context, e1, getFunctionName(), SYSTEM_ERROR);
                            // CWK2-0161SP 修正終了
                            if (conn != null) {
                                try {
                                    conn.rollback();
                                } catch (SQLException rbEx) {
                                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                                }
                            }
                            if (isCauseDbProblem(e1)) {
                                throw new BusinessComponentException(e1.getMessage(), e1);
                            }
                            // 分析失敗の警報は処理継続しない
                            tranPointFunc = TRAN_STAT_INIT;
                            continue;
                        }
                        // CWK2-0012PT2 追加終了

                        // 警報分析結果TRUEかつ自動配信設定がONの場合実行
                        if (editInfoBo.getAlarmAnalyzeFlg()
                                && editInfoBo.getAutoDelivFlg() == AutoDevFlg.TARGET.getValue()) {

                            // 対応自動配信処理を起動する
                            // トランザクション管理は委譲する
                            AutoSupportPublishBC autoPublish = new AutoSupportPublishBC(context);
                            autoPublish.action();
                        }

                        // 自動配信処理完了
                        tranPointFunc = TRAN_STAT_PUBLISH_CMP;

                    }

                    // システムアラーム配信処理
                    if (tranPointFunc == TRAN_STAT_PUBLISH_CMP) {

                        //v2_2-23 修正開始
                        //// 警報分析結果TRUEかつ対応基本が存在する発生警報に対し処理を行う
                        //if (editInfoBo.getAlarmAnalyzeFlg()
                        //        && editInfoBo.getTaiouId() != NullValueConstants.LONG_NULL
                        //        && editInfoBo.getHeHuFlg() == HeHuFlgConstants.GENERATING) {
                        // 対応自動発行を実行かつ対応基本が存在する発生警報に対し処理を行う
                        //CW22-0294SI 修正開始
                        //if (exectionFlg
                        //        && editInfoBo.getTaiouId() != NullValueConstants.LONG_NULL
                        //        && editInfoBo.getHeHuFlg() == HeHuFlgConstants.GENERATING) {
                        // v3_2-035 変更開始
                        //if (editInfoBo.getAlarmAnalyzeFlg()
                        //        && editInfoBo.getAutoTaioFlg() == AutoTaioFlgConstants.AUTO_SUPPORT
                        //        && editInfoBo.getTaiouId() != NullValueConstants.LONG_NULL
                        //        && editInfoBo.getHeHuFlg() == HeHuFlgConstants.GENERATING) {
                        if (isCallAlarmManage(conn, editInfoBo)) {
                        // v3_2-035 変更終了
                        //CW22-0294SI 修正開始
                        //v2_2-23 修正終了

                            try {
                                // ビジネスオブジェクトの格納
                                context.put(ICsMessage.REQUEST_MESSAGE_KEY, editInfoBo);
                                // アラーム管理機能を起動する
                                // v3_2-035 変更開始
                                //SystemAlarmManageBC sysAlarmManageBc = new SystemAlarmManageBC(context);
                                //sysAlarmManageBc.action();
                                NoticeInfoManagementBC noticeManageBc = new NoticeInfoManagementBC(context);
                                noticeManageBc.action();

                                // アラーム管理処理のコミット
                                conn.commit();
                                // v3_2-035 変更終了

                            } catch (SQLException e1) {
                                // CWK2-0161SP 修正開始
                                // log.writeWarningLog(e1, getFunctionName(), SYSTEM_ERROR);
                                writeFatalLog(context, e1, getFunctionName(), SYSTEM_ERROR);
                                // CWK2-0161SP 修正終了
                                if (conn != null) {
                                    try {
                                        conn.rollback();
                                    } catch (SQLException rbEx) {
                                        throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                                    }
                                }
                                if (isCauseDbProblem(e1)) {
                                    throw new BusinessComponentException(e1.getMessage(), e1);
                                }
                            } catch (EscapeBusinessComponentException e1) {
                                // CWK2-0161SP 削除開始
                                // log.writeWarningLog(e1, getFunctionName(), SYSTEM_ERROR);
                                // CWK2-0161SP 削除終了
                                if (conn != null) {
                                    try {
                                        conn.rollback();
                                    } catch (SQLException rbEx) {
                                        throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                                    }
                                }
                                if (isCauseDbProblem(e1)) {
                                    throw new BusinessComponentException(e1.getMessage(), e1);
                                }
                            } catch (BusinessComponentException e1) {
                                // CWK2-0161SP 修正開始
                                // log.writeWarningLog(e1, getFunctionName(), SYSTEM_ERROR);
                                writeFatalLog(context, e1, getFunctionName(), SYSTEM_ERROR);
                                // CWK2-0161SP 修正終了
                                if (conn != null) {
                                    try {
                                        conn.rollback();
                                    } catch (SQLException rbEx) {
                                        throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                                    }
                                }
                                if (isCauseDbProblem(e1)) {
                                    throw e1;
                                }
                            } catch (Exception e1) {
                                // CWK2-0161SP 修正開始
                                // log.writeWarningLog(e1, getFunctionName(), SYSTEM_ERROR);
                                writeFatalLog(context, e1, getFunctionName(), SYSTEM_ERROR);
                                // CWK2-0161SP 修正終了
                                if (conn != null) {
                                    try {
                                        conn.rollback();
                                    } catch (SQLException rbEx) {
                                        throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                                    }
                                }
                                if (isCauseDbProblem(e1)) {
                                    throw new BusinessComponentException(e1.getMessage(), e1);
                                }
                            }
                        }

                        // システムアラーム処理完了
                        tranPointFunc = TRAN_STAT_INIT;

                    }

                }
                //CWK2-0018SP 削除開始
                //    try {
                ////CWK2-0001SP 追加終了
                //
                //        // ビジネスオブジェクトの格納
                //        context.put(ICsMessage.REQUEST_MESSAGE_KEY, editInfoBo);
                //        //CWK2-0001SP 削除開始
                //        //// コネクションの格納
                //        //context.put(DB_CONNECTION_KEY, conn);
                //        //CWK2-0001SP 削除終了
                //        // BC実行
                //        SupportAlarmAnalyzeBC bc = new SupportAlarmAnalyzeBC(context);
                //        bc.action();
                //        conn.commit();
                ////CWK2-0001SP 追加開始
                //    } catch (BusinessComponentException e) {
                //        log.writeWarningLog(e, getFunctionName(), SYSTEM_ERROR);
                //        if (conn != null) {
                //            try {
                //                if (MHH.isDebug()) {
                //                    MHH.debug("■■BusinessComponentException rollback処理");
                //                }
                //                conn.rollback();
                //            } catch (SQLException es) {
                //                log.writeWarningLog(es, getFunctionName(), SYSTEM_ERROR);
                //            }
                //        }
                //    } catch (EscapeBusinessComponentException e) {
                //        log.writeWarningLog(e, getFunctionName(), SYSTEM_ERROR);
                //        if (conn != null) {
                //            try {
                //                if (MHH.isDebug()) {
                //                    MHH.debug("■■EscapeBusinessComponentException rollback処理");
                //                }
                //                conn.rollback();
                //            } catch (SQLException es) {
                //                log.writeWarningLog(es, getFunctionName(), SYSTEM_ERROR);
                //            }
                //        }
                //    } catch (Exception e) {
                //        log.writeWarningLog(e, getFunctionName(), SYSTEM_ERROR);
                //        if (conn != null) {
                //            try {
                //                if (MHH.isDebug()) {
                //                    MHH.debug("■■Exception rollback処理");
                //                }
                //                conn.rollback();
                //            } catch (SQLException es) {
                //                log.writeWarningLog(es, getFunctionName(), SYSTEM_ERROR);
                //            }
                //        }
                //    }
                //}
                ////CWK2-0001SP 追加終了
                //CWK2-0018SP 削除終了

            //CWK2-0001SP 修正開始
            //} catch (BusinessComponentException e) {
            //    if (conn != null) {
            //        try {
            //            if (MHH.isDebug()) {
            //                MHH.debug("■■BusinessComponentException rollback処理");
            //            }
            //            conn.rollback();
            //        } catch (SQLException es) {
            //            throw new BusinessComponentException(es.getMessage(), es);
            //        }
            //    }
            //    throw e;
            //} catch (EscapeBusinessComponentException e) {
            //    if (conn != null) {
            //        try {
            //            if (MHH.isDebug()) {
            //                MHH.debug("■■EscapeBusinessComponentException rollback処理");
            //            }
            //            conn.rollback();
            //        } catch (SQLException es) {
            //            throw new EscapeBusinessComponentException();
            //        }
            //    }
            //    throw e;
            //} catch (Exception e) {
            //    if (conn != null) {
            //        try {
            //            if (MHH.isDebug()) {
            //                MHH.debug("■■Exception rollback処理");
            //            }
            //            conn.rollback();
            //        } catch (SQLException es) {
            //            throw new BusinessComponentException(es.getMessage(), es);
            //        }
            //    }
            //    throw new BusinessComponentException(e.getMessage(), e);
            //CWK2-0018SP 追加開始
            } catch (BusinessComponentException e) {
                throw e;
            //CWK2-0018SP 修正終了
            } catch (EscapeBusinessComponentException e) {
                throw e;
            } catch (Exception e) {
                // CWK2-0161SP 修正開始
                // log.writeWarningLog(e, getFunctionName(), SYSTEM_ERROR);
                writeFatalLog(context, e, getFunctionName(), SYSTEM_ERROR);
                // CWK2-0161SP 修正終了
                throw new BusinessComponentException(e.getMessage(), e);
            //CWK2-0001SP 修正終了
            } finally {
                context.put(ICsMessage.REQUEST_MESSAGE_KEY, editInfoListBo);
                if (conn != null) {
                    try {
                        conn.close();
                        conn = null;
                    } catch (SQLException e) {
                        //CWK2-0001SP 修正
                        //writeWarningLog(context, e);
                        log.writeWarningLog(e, getFunctionName(), RELEASE_ERROR);
                    }
                }

                // 終了ログを出力する。
                log.writeEndLog(context, FUNCTION_NAME, END, CLASSNAME);
            }
        } else {
            // 不正電文受信ログを出力する。
            log.writeFatalLog(context, FUNCTION_NAME, BO_ERROR);

            // 終了ログを出力する。
            log.writeEndLog(context, FUNCTION_NAME, END, CLASSNAME);
        }
    }


    //CWK2-0001SP 削除開始
    ///**
    // * <p>[概 要] 警告ログを出力します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <p>[履 歴] CWK2-0001SP対応により削除。</p>
    // * @param context 共有オブジェクト格納オブジェクト
    // * @param e 警告ログの出力原因となった例外
    // */
    //private void writeWarningLog(BusinessComponentContext context, Exception e) {
    //    AbstractNodeMessage req =
    //        (AbstractNodeMessage) context.get(IEisMessage.RECEIVED_MESSAGE_KEY);
    //    WarningLogHelper logHelper = new WarningLogHelper();
    //    logHelper.setExecutorName(FUNCTION_NAME);
    //    logHelper.setUserId(req.getUserId());
    //    logHelper.setMessageId(RELEASE_ERROR);
    //    logHelper.setException(e);
    //    logHelper.writeLog();
    //}
    //CWK2-0001SP 削除終了

    /**
     * <p>[概 要] アラーム管理機能の呼び出し判定をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v3_2-035 追加</p>
     * @param conn ＤＢコネクション
     * @param editInfoBo 対応警報情報
     * @return true アラーム管理機能を呼び出す。
     *          false アラーム管理機能を呼び出さない。
     * @throws SQLException SQL例外の場合
     */
    private boolean isCallAlarmManage(DBConnection conn , EditInfoAlarmBO editInfoBo) throws SQLException {

        // 警報種別がＳＭＪ，ＭＪ、通信異常、停電、ＭＮ，ＳＴのいずれかの場合
        if (editInfoBo.getKeihousbtCd() == KeihouSbtCdConstants.SMJ
                || editInfoBo.getKeihousbtCd() == KeihouSbtCdConstants.MJ
                || editInfoBo.getKeihousbtCd() == KeihouSbtCdConstants.COMM_TROUBLE
                || editInfoBo.getKeihousbtCd() == KeihouSbtCdConstants.POWER_FAILURE
                || editInfoBo.getKeihousbtCd() == KeihouSbtCdConstants.MN
                || editInfoBo.getKeihousbtCd() == KeihouSbtCdConstants.ST) {

            // 業務規制以外の場合
            if (editInfoBo.getKeihoSistCd() != KeihoSistCdConstants.BIZ_RGLT) {
                // Ｍ系警報の場合
                if (editInfoBo.getMbFlg() == MbFlgConstants.M) {
                    //装置の資産管理会社が業拡対象外の場合
                    if (isSotiGyokaku(conn, editInfoBo)) {
                        if (MHH.isDebug()) {
                            MHH.debug("アラーム管理機能を呼び出します。");
                        }
                        return true;
                    }
                }
            }
        }
        if (MHH.isDebug()) {
            MHH.debug("アラーム管理機能を呼び出しません。");
        }
        return false;
    }

    /**
     * <p>[概 要] 警報の装置の資産管理会社の業拡判定をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v3_2-035 追加</p>
     * @param conn ＤＢコネクション
     * @param editInfoBo アラーム情報
     * @return true 業拡対象外
     *          false 業拡対象
     * @throws SQLException SQL例外の場合
     */
    private boolean isSotiGyokaku(DBConnection conn , EditInfoAlarmBO editInfoBo) throws SQLException {

        HintClause hint = new HintClause();
        hint.setComment("INDEX(E_SISNKAI E_SISNKAI_P) <ks:" + CLASSNAME + ".java:sel>");

        WhereClause where = new WhereClause();
        where.longColumn("A_SISNKAI_RID").equal(editInfoBo.getSisnkaiSoRid());
        where.intColumn("A_GYK_FLG").equal(GyoukakuFlgConstants.FLAG_OFF);

        int count = SimpleSQLExecuter.selectCount(conn, "E_SISNKAI", where, hint);

        if (MHH.isDebug()) {
            MHH.debug("装置業拡対象外資産数：" + count);
        }
        return count > 0;
    }

    //CWK2-0161SP 追加開始
    /**
     * <p>[概 要] Fatalログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0161SP対応により追加。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param e 出力原因となった例外
     * @param functionName 機能名称
     * @param messageId メッセージＩＤ
     */
    private void writeFatalLog(BusinessComponentContext context, Exception e,
            String functionName, String messageId) {

        AbstractCsMessage req = (AbstractCsMessage)
        context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(messageId);
        logHelper.setException(e);
        logHelper.writeLog();

    }
    //CWK2-0161SP 追加終了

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
 * $Log: SupportAlarmAnalyzeBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

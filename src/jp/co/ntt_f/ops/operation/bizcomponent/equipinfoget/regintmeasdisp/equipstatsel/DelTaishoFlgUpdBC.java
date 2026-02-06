package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.equipstatsel;

import java.sql.SQLException;
import java.util.Collection;
import java.util.Iterator;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.DelTaishoFlgConstants;
import jp.co.ntt_f.ops.common.constants.SnapSbtConstants;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.equipstatsel.DelTaishoFlgUpdReqMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.equipstatsel.DelTaishoFlgUpdRsltMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 削除対象フラグ更新処理ビジネスコンポネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] J2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 */
public class DelTaishoFlgUpdBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DelTaishoFlgUpdBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(DelTaishoFlgUpdBC.class);

    /**
     * 削除対象外レコードの件数が３件以上（一時）の場合
     */
    private static final String MESSAGE_ID_CC02003 = "CC02003";

    /**
     * 削除対象外レコードの件数が４件以上（停電）の場合
     */
    private static final String MESSAGE_ID_CC02004 = "CC02004";

    /**
     * 他端末から更新済みの場合
     */
    private static final String MESSAGE_ID_CZ00017 = "CZ00017";

    /**
     * 保護／保護解除の場合
     */
    private static final String MESSAGE_ID_CZ00015 = "CZ00015";

    /**
     * メッセージ埋め込み文字（記録の保護）です。
     */
    private static final String[] MESSAGE_STR_HOGO = {"記録の保護"};

    /**
     * メッセージ埋め込み文字（記録の保護解除）です。
     */
    private static final String[] MESSAGE_STR_HOGOKAIJO = {"記録の保護解除"};

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "削除対象フラグ更新処理ビジネスコンポネント";

    /**
     * エラーコード（排他中エラー）です。
     */
    private static final int ERROR_CODE_EXCLUSION = 54;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext ビジネスコンポネントコンテキスト
     */
    public DelTaishoFlgUpdBC(BusinessComponentContext componentContext) {

        super(componentContext);
    }


    /**
     * <p>[概 要] 削除対象フラグ更新処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext componentContext)
                    throws BusinessComponentException,
                    EscapeBusinessComponentException {

        MHH.debug("削除対象フラグ更新処理開始");

        // 削除対象フラグ更新要求電文取得
        DelTaishoFlgUpdReqMsgBO requestBO = (DelTaishoFlgUpdReqMsgBO) componentContext
                        .get(ICsMessage.REQUEST_MESSAGE_KEY);

        // 削除対象フラグ更新結果電文取得
        DelTaishoFlgUpdRsltMsgBO responseBO = (DelTaishoFlgUpdRsltMsgBO) componentContext
                        .get(ICsMessage.RESPONSE_MESSAGE_KEY);

        try {

            // ＤＢコネクションの取得
            DBConnection conn = (DBConnection) componentContext
                            .get(DB_CONNECTION_KEY);

            // select データアクセスオブジェクト
            ISelectDataAccessObject selectDAO = null;

            // select 結果のコレクション
            Collection result = null;

            Iterator recode = null;

            if (requestBO.getHogoKbn() == DelTaishoFlgConstants.FLAG_OFF) {
                // 保護区分が“削除対象外”の場合

                // データアクセスオブジェクトの作成
                selectDAO = new DelTaishoFlgUpdChkDAO(requestBO.getUserId());

                // パラメータの作成
                SnapGroupManageSrchBO paramBO = new SnapGroupManageSrchBO();
                paramBO.setBillId(requestBO.getBillId());
                paramBO.setUserId(requestBO.getUserId());
                paramBO.setSnapSbt(requestBO.getSnapSbt());

                if (MHH.isDebug()) {
                    MHH.debug("削除対象外レコードの件数取得実行パラメータ [" + paramBO.toString() + "]");
                }

                MHH.debug("削除対象外レコードの件数取得 開始");

                // 削除対象外レコードの件数取得実行
                result = selectDAO.select(conn, paramBO);

                MHH.debug("削除対象外レコードの件数取得 終了");

                if (MHH.isDebug()) {
                    MHH.debug("削除対象外レコードの件数取得結果 [" + result.toString() + "]");
                }

                if (result != null && 0 < result.size()) {
                    recode = result.iterator();

                    DelTaishoFlgUpdChkRsltBO rec = (DelTaishoFlgUpdChkRsltBO) recode.next();

                    int snapGNum = rec.getSnapGCount();

                    if (requestBO.getSnapSbt().equals(SnapSbtConstants.TEMP)) {
                        // スナップ種別が“一時”の場合

                        if (snapGNum >= 3) {
                            // 削除対象外レコードの件数が３件以上の場合
                            // 警告情報を結果電文へ格納
                            responseBO.setDialogMessageId(MESSAGE_ID_CC02003);
                            responseBO.setDialogMessage(MessageHandlerUtil
                                            .getMessage(MESSAGE_ID_CC02003));
                            responseBO.setProcessResult(ProcessResultConstants.ERROR);
                            // 結果電文をコンポーネントコンテキストに格納
                            componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY,
                                            responseBO);
                            // 失敗
                            throw new EscapeBusinessComponentException();
                        }
                    } else if (requestBO.getSnapSbt().equals(SnapSbtConstants.POWER_FAIL)) {
                        // スナップ種別が“停電”の場合

                        if (snapGNum >= 4) {
                            // 削除対象外レコードの件数が４件以上の場合
                            // 警告情報を結果電文へ格納
                            responseBO.setDialogMessageId(MESSAGE_ID_CC02004);
                            responseBO.setDialogMessage(MessageHandlerUtil
                                            .getMessage(MESSAGE_ID_CC02004));
                            responseBO.setProcessResult(ProcessResultConstants.ERROR);
                            // 結果電文をコンポーネントコンテキストに格納
                            componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY,
                                            responseBO);
                            // 失敗
                            throw new EscapeBusinessComponentException();
                        }
                    }
                } else {
                    // ０件の場合
                    throw new BusinessComponentException("no data");
                }
            }

            // データアクセスオブジェクトの作成
            selectDAO = new DelTaishoFlgGetDAO(requestBO.getUserId());

            // パラメータの作成
            SnapGroupManageSrchBO paramBO = new SnapGroupManageSrchBO();
            paramBO.setSnapGId(requestBO.getSnapGId());

            if (MHH.isDebug()) {
                MHH.debug("削除対象フラグ取得実行パラメータ [" + paramBO.toString() + "]");
            }

            MHH.debug("削除対象フラグ取得 開始");

            // 削除対象フラグの取得実行
            result = selectDAO.select(conn, paramBO);

            MHH.debug("削除対象フラグ取得 終了");

            if (MHH.isDebug()) {
                MHH.debug("削除対象フラグ取得結果 " + result.toString());
            }

            if (result != null && 0 < result.size()) {
                recode = result.iterator();

                DelTaishoFlgGetRsltBO rec = (DelTaishoFlgGetRsltBO) recode.next();

                int delTaishoFlg = rec.getDelTaishoFlg();
                if (delTaishoFlg == requestBO.getHogoKbn()) {
                    // 削除対象フラグがパラメータの保護区分と同じ場合
                    MHH.debug("削除対象フラグがパラメータの保護区分と同じ");

                    // 警告情報を結果電文へ格納
                    responseBO.setDialogMessageId(MESSAGE_ID_CZ00017);
                    responseBO.setDialogMessage(MessageHandlerUtil
                                    .getMessage(MESSAGE_ID_CZ00017));
                    responseBO.setProcessResult(ProcessResultConstants.ERROR);
                    // 結果電文をコンポーネントコンテキストに格納
                    componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY,
                                    responseBO);
                    // 失敗
                    throw new EscapeBusinessComponentException();
                }
            } else {
                // ０件の場合
                MHH.debug("削除対象フラグ取得結果が０件");

                // 警告情報を結果電文へ格納
                responseBO.setDialogMessageId(MESSAGE_ID_CZ00017);
                responseBO.setDialogMessage(MessageHandlerUtil
                                .getMessage(MESSAGE_ID_CZ00017));
                responseBO.setProcessResult(ProcessResultConstants.ERROR);
                // 結果電文をコンポーネントコンテキストに格納
                componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY,
                                responseBO);
                // 失敗
                throw new EscapeBusinessComponentException();
            }


            MHH.debug("スナップグループ管理（削除対象フラグ）の更新");

            UpdateClause updClause = new UpdateClause();
            WhereClause where = new WhereClause();
            HintClause hintClauseUpd = new HintClause();

            // スナップグループ管理の更新（Simple SQL）
            updClause.clear();
            where.clear();
            // 更新値
            updClause.intColumn("A_DEL_TAISHO_FLG").setValue(requestBO.getHogoKbn());
            updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
            updClause.stringColumn("A_REC_UPDATE_ID").setValue(requestBO.getPersonalUserId());
            // 更新条件
            where.longColumn("A_SNAP_GID").equal(requestBO.getSnapGId());
            // 処理実行
            int count = 0;
            count = SimpleSQLExecuter.update(conn, "E_SNAP_G", updClause, where,
                            hintClauseUpd, false);
            if (count == 0) {
                // ０件の場合
                throw new BusinessComponentException("no data");
            }


            String message;
            if (requestBO.getHogoKbn() == DelTaishoFlgConstants.FLAG_OFF) {
                // 保護区分が“削除対象外”の場合
                message = MessageHandlerUtil.getMessage(MESSAGE_ID_CZ00015, MESSAGE_STR_HOGO);
            } else {
                // 保護区分が“削除対象”の場合
                message = MessageHandlerUtil.getMessage(MESSAGE_ID_CZ00015, MESSAGE_STR_HOGOKAIJO);
            }
            // 結果情報を結果電文へ格納
            responseBO.setDialogMessageId(MESSAGE_ID_CZ00015);
            responseBO.setDialogMessage(message);
            responseBO.setProcessResult(ProcessResultConstants.NORMAL);
            // 結果電文をコンポーネントコンテキストに格納
            componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY,
                            responseBO);


        } catch (SQLException e) {
            // データベース異常

            if (e.getErrorCode() == ERROR_CODE_EXCLUSION) {
                // 排他中の場合
                MHH.debug("排他中エラー");

                // 警告情報を結果電文へ格納
                responseBO.setDialogMessageId(MESSAGE_ID_CZ00017);
                responseBO.setDialogMessage(MessageHandlerUtil
                                .getMessage(MESSAGE_ID_CZ00017));
                responseBO.setProcessResult(ProcessResultConstants.ERROR);
                // 結果電文をコンポーネントコンテキストに格納
                componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY,
                                responseBO);
                // 失敗
                throw new EscapeBusinessComponentException();
            } else {
                throw new BusinessComponentException(e.getMessage(), e);
            }
        }

        MHH.debug("削除対象フラグ更新処理終了");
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

}

/*
 * $Log: DelTaishoFlgUpdBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
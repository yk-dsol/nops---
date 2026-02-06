package jp.co.ntt_f.ops.operation.bizcomponent.support.troublecard.troublecardlist;

import java.rmi.RemoteException;
import java.sql.SQLException;
//CWK2-0019PT2 削除
//import java.util.ArrayList;
//CWK2-0019PT2 追加
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.message.sophia.AbstractSophiaResponseMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
//CWK2-0019PT2 追加開始
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
//CWK2-0019PT2 追加終了
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
//CWK2-0019PT2 追加開始
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
//CWK2-0019PT2 追加終了
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.TaiouSotiSbtCdConstants;
import jp.co.ntt_f.ops.message.cs.support.troublecard.troublecardlist.TroubleCardListGetBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
//CWK2-0019PT2 削除開始
//import jp.co.ntt_f.ops.operation.bizcomponent.support.common.equipmonitorequipjudge.SComEquipMonitorEquipJudgeBC;
//import jp.co.ntt_f.ops.operation.bizcomponent.support.common.equipmonitorequipjudge.SComEquipMonitorEquipJudgeBO;
//CWK2-0019PT2 削除終了
import jp.co.ntt_f.ops.sophia.operation.rmi.support.ITroubleCardListRMI;
import jp.co.ntt_f.ops.sophia.operation.rmi.support.SophiaTroubleCardListGetReqBO;
import jp.co.ntt_f.ops.sophia.operation.rmi.support.SophiaTroubleCardListGetResBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 故障カード一覧情報取得ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/06/29 CWK2-0019PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩 初版
 * @author 2006/06/29 内海 淳 CWK2-0019PT2 対応
 */
public class TroubleCardListInitListBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TroubleCardListInitListBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "故障カード一覧情報取得ビジネスコンポーネント";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(TroubleCardListInitListBC.class);

    //CWK2-0019PT2 追加開始
    /**
     * ヒント句です。
     */
    private static final String HINT_SOTI =
            DBUtil.createSelHintComment("TroubleCardListInitListBC");
    //CWK2-0019PT2 追加終了

    //CWK2-0019PT2 追加開始
    /**
     * ヒント句です。
     */
    private static final String HINT_CENTER_DIV =
            DBUtil.createSelHintComment("TroubleCardListInitListBC");
    //CWK2-0019PT2 追加終了

    //CWK2-0019PT2 追加開始
    /**
     * ヒント句です。
     */
    private static final String HINT_XFER =
            DBUtil.createSelHintComment("TroubleCardListInitListBC");
    //CWK2-0019PT2 追加終了

    //CWK2-0019PT2 追加開始
    /**
     * ヒント句です。
     */
    private static final String HINT_XFERUNIT =
            DBUtil.createSelHintComment("TroubleCardListInitListBC");
    //CWK2-0019PT2 追加終了

    //CWK2-0019PT2 追加開始
    /**
     * ヒント句です。
     */
    private static final String HINT_KANNIRE =
            DBUtil.createSelHintComment("TroubleCardListInitListBC");
    //CWK2-0019PT2 追加終了

    //CWK2-0019PT2 追加開始
    /**
     * 検索結果がゼロ件だった場合のメッセージIDです。
     */
    private static final String SEARCH_RESULT_ZERO = "CF31005";
    //CWK2-0019PT2 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext リクエストオブジェクト
     */
    public TroubleCardListInitListBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] ビジネスロジックを実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newContext リクエストオブジェクト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    protected void doMain(BusinessComponentContext newContext)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("TroubleCardListInitListBC#doMain start");
        }

        // CS間メッセージ
        TroubleCardListGetBO csMessage = (TroubleCardListGetBO)newContext.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // データコネクション
        DBConnection conn = (DBConnection)newContext.get(DB_CONNECTION_KEY);

        try {

            /*
             * 対応基本情報関連済み故障カード情報取得処理
             */
            List relationChkResult                    = null;

            if (csMessage.getRelatedFdcList() == null) {
                SupportBasicRelationChkDAO relationChkDao = new SupportBasicRelationChkDAO();
                SupportBasicRelationChkBO relationChkBo   = new SupportBasicRelationChkBO(csMessage);
                // BO生成
                relationChkBo.setTaiouId(csMessage.getTaiouId());
                // DAOを実行
                relationChkResult = (List)relationChkDao.select(conn, relationChkBo);

            } else {
                relationChkResult = csMessage.getRelatedFdcList();
            }
            // デバッグログ出力
            if (MHH.isDebug()) {
                MHH.debug("対応基本情報関連済み故障カード情報取得処理 実行結果レコード");
                for (int i = 0; i < relationChkResult.size(); i++) {
                    Map record = (Map)relationChkResult.get(i);
                    Object[] keys = record.keySet().toArray();
                    StringBuffer strb = new StringBuffer();
                    strb.append("◆RECORD:").append(i + 1).append("\t");
                    for (int j = 0; j < keys.length; j++) {
                       strb.append("【").append(keys[j])
                           .append(" : ")
                           .append(record.get(keys[j]))
                           .append("】");
                    }
                    MHH.debug(strb.toString());
                }
            }

            /*
             * Sophiaから故障カード情報を取得
             */
            // RMIの機能を呼び出し、SOPHIA側での処理の結果を取得
            SophiaTroubleCardListGetResBO sophiaResponse = getSophiaData(newContext, csMessage, relationChkResult);
            // SOPHIA側処理のエラーチェック
            csMessage = (TroubleCardListGetBO)checkSophiaResponse(csMessage, sophiaResponse);
            // デバッグログ出力
            if (MHH.isDebug()) {
                List lst = csMessage.getResult();
                MHH.debug("RMI取得結果レコード");
                for (int i = 0; i < lst.size(); i++) {
                    Map record = (Map)lst.get(i);
                    Object[] keys = record.keySet().toArray();
                    StringBuffer strb = new StringBuffer();
                    strb.append("◆RECORD:").append(i + 1).append("\t");
                    for (int j = 0; j < keys.length; j++) {
                       strb.append("【").append(keys[j])
                           .append(" : ")
                           .append(record.get(keys[j]))
                           .append("】");
                    }
                    MHH.debug(strb.toString());
                }
            }

            // SOPHIAの検索結果リストをCS間メッセージに設定する。
            csMessage.setResult(sophiaResponse.getResult());

            // エラー判定
            if (csMessage.getResult().size() == 0) {
                // 検索結果が0件の場合はダイアログ非表示
                csMessage.setProcessResult(ProcessResultConstants.NORMAL);
                // レスポンスをコンテキストに登録
                newContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, csMessage);
            } else {
                csMessage.setProcessResult(ProcessResultConstants.NORMAL);
                // レスポンスをコンテキストに登録
                newContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, csMessage);
            }


        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } finally {
            if (MHH.isDebug()) {
                MHH.debug("TroubleCardListInitListBC#doMain end");
            }
        }
    }

    /**
     * <p>[概 要] RMIの機能を呼び出し、結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @param csMessage CS間メッセージ
     * @param relatedFdc 関連済み故障カード情報
     * @return CS間レスポンス
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    private SophiaTroubleCardListGetResBO getSophiaData(BusinessComponentContext context,
                            TroubleCardListGetBO csMessage, List relatedFdc)
                            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("TroubleCardListInitListBC#getSophiaData start");
        }
        //リモートオブジェクトの取得
        ITroubleCardListRMI obj = null;
        //リモートオブジェクトの実行結果
        AbstractSophiaResponseMessage sophiaResult = null;

        //CWK2-0019PT2 修正開始
        //// 設備監視側装置判定処理結果を取得
        //SComEquipMonitorEquipJudgeBO equipJudgeBO = getSComEquipMonitorEquipJudgeBO(context, csMessage);
        //
        //// 設備ID取得
        //String setubiId = (String)equipJudgeBO.getSetubiIdList().get(0);
        //
        //Integer intTaiouSotiSbtCd = (Integer)equipJudgeBO.getTaiouSotisbtCdList().get(0);
        //
        //if (intTaiouSotiSbtCd.equals(new Integer(TaiouSotiSbtCdConstants.E_SOTI))) {
        //
        //    // SOPHIAリクエストに共通部品に設定した設備IDを設定する。
        //    setubiId = csMessage.getKansiSetubiId();
        //}
        // 設備ID取得
        String setubiId = getSetubiId(context, csMessage);
        //CWK2-0019PT2 修正終了
        // SOPHIAへのリクエスト
        SophiaTroubleCardListGetReqBO sophiaReqMessage = new SophiaTroubleCardListGetReqBO();
        // SOPHIAからのレスポンス
        SophiaTroubleCardListGetResBO sophiaResMessage = new SophiaTroubleCardListGetResBO();

        // CS間リクエストをSOPHIAリクエストへ設定する。
        sophiaReqMessage.setSotiId(csMessage.getKansiSetubiId());
        sophiaReqMessage.setTaiouId(csMessage.getTaiouId());
        sophiaReqMessage.setSetubiId(setubiId);
        sophiaReqMessage.setTaiouSotisbtCd(csMessage.getTaiouSotisbtCd());
        sophiaReqMessage.setEigyoCd(csMessage.getEigyoCd());
        sophiaReqMessage.setOpcSbtCd(csMessage.getOpcSbtCd());
        sophiaReqMessage.setUserId(csMessage.getUserId());
        sophiaReqMessage.setRelatedFdcList(relatedFdc);

        if (MHH.isDebug()) {
            MHH.debug("SOPHIA故障カード一覧情報取得リクエスト：" + sophiaReqMessage);
        }

        try {
            // リモートインターフェースを取得
            obj = (ITroubleCardListRMI)getRemoteObject(ITroubleCardListRMI.BIND_NAME);
            // リモートからデータを取得
            sophiaResult = obj.getData(sophiaReqMessage, sophiaResMessage);
        } catch (RemoteException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        sophiaResMessage = (SophiaTroubleCardListGetResBO)sophiaResult;

        if (MHH.isDebug()) {
            MHH.debug("TroubleCardListInitListBC#getSophiaData end");
        }
        return sophiaResMessage;
    }

    //CWK2-0019PT2 削除開始
    ///**
    // * <p>[概 要] 設備監視側装置判定処理結果を取得して返します。</p>
    // * <p>[詳 細] 設備監視側装置判定処理を実行します。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param context コンテキスト
    // * @param csMessage CS間メッセージ
    // * @return 設備監視側装置判定処理結果
    // * @throws BusinessComponentException コンポーネント実行例外
    // * @throws EscapeBusinessComponentException コンポーネント実行例外
    // */
    //private SComEquipMonitorEquipJudgeBO getSComEquipMonitorEquipJudgeBO
    //                    (BusinessComponentContext context, TroubleCardListGetBO csMessage)
    //        throws BusinessComponentException, EscapeBusinessComponentException {
    //
    //    // 設備監視側装置判定処理パラメータを設定
    //    SComEquipMonitorEquipJudgeBO paramBO = new SComEquipMonitorEquipJudgeBO();
    //    List sotiIdList = new ArrayList();
    //    sotiIdList.add(csMessage.getKansiSetubiId());
    //    paramBO.setSotiIdList(sotiIdList);
    //    context.put(SComEquipMonitorEquipJudgeBO.PARAM_KEY, paramBO);
    //
    //    // 設備監視側装置判定処理実行
    //    new SComEquipMonitorEquipJudgeBC(context).action();
    //
    //    // 設備監視側装置判定処理結果を取得
    //    return (SComEquipMonitorEquipJudgeBO)context.get(SComEquipMonitorEquipJudgeBO.PARAM_KEY);
    //
    //}
    //CWK2-0019PT2 削除終了

    //CWK2-0019PT2 追加開始
    /**
     * <p>[概 要] 装置ＩＤを取得して返却します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @param csMessage CS間メッセージ
     * @return 設備監視側装置判定処理結果
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    private String getSetubiId(BusinessComponentContext context, TroubleCardListGetBO csMessage)
            throws BusinessComponentException, EscapeBusinessComponentException {

        String returnSetubiId = null;
        String kansiSetubiId = csMessage.getKansiSetubiId();
        try {
            //コネクションの取得をします。
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            SelectClause selClause = new SelectClause();
            WhereClause where = new WhereClause();
            HintClause hintClauseSel = new HintClause();

            // 警報情報取得
            if (csMessage.getTaiouSotisbtCd() == TaiouSotiSbtCdConstants.E_SOTI) {
                // 監視装置
                if (MHH.isDebug()) {
                    MHH.debug("#### 監視装置検索");
                }
                hintClauseSel.setComment(HINT_SOTI);
                hintClauseSel.setAccessPath("INDEX(E_SOTI E_SOTI_N1)");
                selClause.column("A_SOTI_ID");
                where.stringColumn("A_SOTI_ID").equal(kansiSetubiId);
                where.intColumn("A_GENYOU_FLG").equal(GenyouFlgConstants.FLAG_ON);
                Iterator itl =
                    SimpleSQLExecuter.select(conn, "E_SOTI", selClause, where, hintClauseSel).iterator();
                if (!itl.hasNext()) {
                    // 現用の情報が存在しない場合。
                    if (MHH.isDebug()) {
                        MHH.debug("#### 現用なし");
                    }

                    throw new EscapeBusinessComponentException();
                }
                if (MHH.isDebug()) {
                    MHH.debug("#### 現用あり");
                }
            } else if (csMessage.getTaiouSotisbtCd() == TaiouSotiSbtCdConstants.E_CENTER_DIV) {
                // センタ接続装置
                if (MHH.isDebug()) {
                    MHH.debug("#### センタ接続装置検索");
                }
                hintClauseSel.setComment(HINT_CENTER_DIV);
                hintClauseSel.setAccessPath("INDEX(E_CENTER_DIV E_CENTER_DIV_N1)");
                selClause.column("A_SETUBI_ID");
                selClause.column("A_CENTER_DIV_ID");
                where.stringColumn("A_CENTER_DIV_ID").equal(kansiSetubiId);
                where.intColumn("A_GENYOU_FLG").equal(GenyouFlgConstants.FLAG_ON);
                Iterator itl =
                    SimpleSQLExecuter.select(conn, "E_CENTER_DIV", selClause, where, hintClauseSel).iterator();
                if (itl.hasNext()) {
                    Map record = (Map)itl.next();
                    // 警報種別CD設定
                    returnSetubiId = (String)record.get("A_SETUBI_ID");
                    if (MHH.isDebug()) {
                        MHH.debug("#### 現用あり:" + returnSetubiId);
                    }
                } else {
                    // 現用の情報が存在しない場合。
                    if (MHH.isDebug()) {
                        MHH.debug("#### 現用なし");
                    }

                    throw new EscapeBusinessComponentException();
                }
            } else if (csMessage.getTaiouSotisbtCd() == TaiouSotiSbtCdConstants.E_XFER) {
                // 情報転送装置
                if (MHH.isDebug()) {
                    MHH.debug("#### 情報転送装置検索");
                }
                hintClauseSel.setComment(HINT_XFER);
                hintClauseSel.setAccessPath("INDEX(E_XFER E_XFER_N7)");
                selClause.column("A_SETUBI_ID");
                selClause.column("A_XFER_ID");
                where.stringColumn("A_XFER_ID").equal(kansiSetubiId);
                where.intColumn("A_GENYOU_FLG").equal(GenyouFlgConstants.FLAG_ON);
                Iterator itl =
                    SimpleSQLExecuter.select(conn, "E_XFER", selClause, where, hintClauseSel).iterator();
                if (itl.hasNext()) {
                    Map record = (Map)itl.next();
                    // 警報種別CD設定
                    returnSetubiId = (String)record.get("A_SETUBI_ID");
                    if (MHH.isDebug()) {
                        MHH.debug("#### 現用あり:" + returnSetubiId);
                    }
                } else {
                    // 現用の情報が存在しない場合。
                    if (MHH.isDebug()) {
                        MHH.debug("#### 現用なし");
                    }

                    throw new EscapeBusinessComponentException();
                }
            } else if (csMessage.getTaiouSotisbtCd() == TaiouSotiSbtCdConstants.E_XFERUNIT) {
                // 情報転送装置ユニット
                if (MHH.isDebug()) {
                    MHH.debug("#### 情報転送装置ユニット検索");
                }
                hintClauseSel.setComment(HINT_XFERUNIT);
                hintClauseSel.setAccessPath("INDEX(E_XFERUNIT E_XFERUNIT_N1)");
                selClause.column("A_SETUBI_ID");
                selClause.column("A_XFERUNIT_ID");
                where.stringColumn("A_XFERUNIT_ID").equal(kansiSetubiId);
                where.intColumn("A_GENYOU_FLG").equal(GenyouFlgConstants.FLAG_ON);
                Iterator itl =
                    SimpleSQLExecuter.select(conn, "E_XFERUNIT", selClause, where, hintClauseSel).iterator();
                if (itl.hasNext()) {
                    Map record = (Map)itl.next();
                    // 警報種別CD設定
                    returnSetubiId = (String)record.get("A_SETUBI_ID");
                    if (MHH.isDebug()) {
                        MHH.debug("#### 現用あり:" + returnSetubiId);
                    }
                } else {
                    // 現用の情報が存在しない場合。
                    if (MHH.isDebug()) {
                        MHH.debug("#### 現用なし");
                    }

                    throw new EscapeBusinessComponentException();
                }
            } else if (csMessage.getTaiouSotisbtCd() == TaiouSotiSbtCdConstants.E_KANNIRE) {
                // 簡易ＲＥ
                if (MHH.isDebug()) {
                    MHH.debug("#### 簡易ＲＥ検索");
                }
                hintClauseSel.setComment(HINT_KANNIRE);
                hintClauseSel.setAccessPath("INDEX(E_KANNIRE E_KANNIRE_N1)");
                selClause.column("A_SETUBI_ID");
                selClause.column("A_KANNIRE_ID");
                where.stringColumn("A_KANNIRE_ID").equal(kansiSetubiId);
                where.intColumn("A_GENYOU_FLG").equal(GenyouFlgConstants.FLAG_ON);
                Iterator itl =
                    SimpleSQLExecuter.select(conn, "E_KANNIRE", selClause, where, hintClauseSel).iterator();
                if (itl.hasNext()) {
                    Map record = (Map)itl.next();
                    // 警報種別CD設定
                    returnSetubiId = (String)record.get("A_SETUBI_ID");
                    if (MHH.isDebug()) {
                        MHH.debug("#### 現用あり:" + returnSetubiId);
                    }
                } else {
                    // 現用の情報が存在しない場合。
                    if (MHH.isDebug()) {
                        MHH.debug("#### 現用なし");
                    }

                    throw new EscapeBusinessComponentException();
                }
            }
        } catch (EscapeBusinessComponentException e) {
            // エラー電文
            csMessage.setDialogMessageId(SEARCH_RESULT_ZERO);
            csMessage.setDialogMessage(MessageHandlerUtil.getMessage(SEARCH_RESULT_ZERO));
            csMessage.setProcessResult(ProcessResultConstants.ERROR);
            csMessage.setMessageKind(DialogConstants.MESSAGE_KIND_INFORMATION);
            // レスポンスをコンテキストに登録
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, csMessage);

            throw e;
        } catch (SQLException e) {
            // データベースアクセスエラー
            throw new BusinessComponentException(e.getMessage(), e);
        }

        // 設備監視側装置判定を返却
        return returnSetubiId;
    }
    //CWK2-0019PT2 追加終了

    /**
     * <p>[概 要] SOPHIA側処理の結果のエラーチェックを行います。</p>
     * <p>[詳 細] SOPHIA側のエラーを判定し、CS間メッセージに処理結果を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param csMessage CS間メッセージ
     * @param sophiaResponse SOPHIA応答メッセージ
     * @return CS間レスポンス
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    private AbstractCsMessage checkSophiaResponse(AbstractCsMessage csMessage,
                                                   AbstractSophiaResponseMessage sophiaResponse)
            throws EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("TroubleCardListInitListBC#checkSophiaResponse start");
        }

        // SOPHIA側の結果のエラーチェック
        if (sophiaResponse.getDialogMessageId() != null ||  sophiaResponse.getDialogMessage() != null) {

            if (MHH.isDebug()) {
                MHH.debug("SOPHIA側でエラーが発生しています。");
            }
            csMessage.setDialogMessageId(sophiaResponse.getDialogMessageId());
            csMessage.setDialogMessage(sophiaResponse.getDialogMessage());
            csMessage.setProcessResult(ProcessResultConstants.ERROR);
            this.getBusinessComponentContext().put(ICsMessage.RESPONSE_MESSAGE_KEY, csMessage);
            throw new EscapeBusinessComponentException();
        }

        if (MHH.isDebug()) {
            MHH.debug("TroubleCardListInitListBC#checkSophiaResponse end");
        }
        return csMessage;
    }

    /**
     * <p>[概 要] 実行機能名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }
}

/*
 * $Log: TroubleCardListInitListBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

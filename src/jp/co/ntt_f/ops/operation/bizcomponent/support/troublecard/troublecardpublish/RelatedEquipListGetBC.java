package jp.co.ntt_f.ops.operation.bizcomponent.support.troublecard.troublecardpublish;

import java.rmi.RemoteException;
//CWK2-0019PT2 追加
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
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.message.sophia.AbstractSophiaResponseMessage;
//CWK2-0019PT2 追加開始
import jp.co.ntt_f.ops.base.util.db.DBConnection;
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
import jp.co.ntt_f.ops.message.cs.support.troublecard.troublecardpublish.RelatedEquipListReqBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
//CWK2-0019PT2 削除開始
//import jp.co.ntt_f.ops.operation.bizcomponent.support.common.equipmonitorequipjudge.SComEquipMonitorEquipJudgeBC;
//import jp.co.ntt_f.ops.operation.bizcomponent.support.common.equipmonitorequipjudge.SComEquipMonitorEquipJudgeBO;
//CWK2-0019PT2 削除終了
import jp.co.ntt_f.ops.sophia.operation.rmi.support.ITroubleCardPublishRMI;
import jp.co.ntt_f.ops.sophia.operation.rmi.support.RelatedEquipListSophiaReqBO;
import jp.co.ntt_f.ops.sophia.operation.rmi.support.RelatedEquipListSophiaResBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] ＦＤＣ発行（設備選択）のビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/06/29 CWK2-0019PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩 初版
 * @author 2006/06/29 内海 淳 CWK2-0019PT2 対応
 */
public class RelatedEquipListGetBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RelatedEquipListGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "FDC発行（設備選択）ビジネスコンポーネント";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(RelatedEquipListGetBC.class);

    /**
     * CS間リクエストメッセージです。
     */
    private RelatedEquipListReqBO req = null;

    /**
     * CS間レスポンスメッセージです。
     */
    private RelatedEquipListReqBO res = null;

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
    public RelatedEquipListGetBC(BusinessComponentContext componentContext) {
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

        // CS間リクエストメッセージ
        req = (RelatedEquipListReqBO)newContext.get(ICsMessage.REQUEST_MESSAGE_KEY);

        // CS間レスポンスメッセージ (リクエストメッセージと共用)
        res = req;

        // RMIの機能を呼び出す
        res = getSophiaData(newContext);

        if (MHH.isDebug()) {
            List lst = res.getResult();
            for (int i = 0; i < lst.size(); i++) {
                Map record = (Map)lst.get(i);
                Object[] data = record.keySet().toArray();
                MHH.debug("【RECORD:" + i + "】");
                for (int j = 0; j < data.length; j++) {
                    MHH.debug("=>" + data[j] + ":" + record.get(data[j]));
                }
            }
        }
        // エラー判定
        if (res.getResult().size() == 0) {
            // 検索結果が0件の場合はダイアログ非表示
            res.setProcessResult(ProcessResultConstants.NORMAL);
            // レスポンスをコンテキストに登録
            newContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
        } else {
            res.setProcessResult(ProcessResultConstants.NORMAL);
            // レスポンスをコンテキストに登録
            newContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
        }
    }

    /**
     * <p>[概 要] RMIの機能を呼び出し、結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @return CS間レスポンス
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    private RelatedEquipListReqBO getSophiaData(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        //リモートオブジェクトの取得
        ITroubleCardPublishRMI obj = null;
        //リモートオブジェクトの実行結果
        AbstractSophiaResponseMessage result = null;

        // SOPHIAへのリクエスト
        RelatedEquipListSophiaReqBO sreq = new RelatedEquipListSophiaReqBO();
        // SOPHIAからのレスポンス
        RelatedEquipListSophiaResBO sres = new RelatedEquipListSophiaResBO();

        // CS間リクエストをSOPHIAリクエストへ設定する。
        sreq.setKansiSetubiId(req.getKansiSetubiId());
        sreq.setTaiouId(req.getTaiouId());
        sreq.setTaiouSotisbtCd(req.getTaiouSotisbtCd());
        sreq.setEigyoCd(req.getEigyoCd());
        sreq.setOpcSbtCd(req.getOpcSbtCd());
        sreq.setUserId(req.getUserId());

        //CWK2-0019PT2 修正開始
        //// 設備監視側装置判定処理のパラメータ
        //SComEquipMonitorEquipJudgeBO paramBo = new SComEquipMonitorEquipJudgeBO();
        //List sotiIdList = new ArrayList();
        //sotiIdList.add(req.getKansiSetubiId());
        //paramBo.setSotiIdList(sotiIdList);
        //context.put(SComEquipMonitorEquipJudgeBO.PARAM_KEY, paramBo);
        //// 設備監視側装置判定処理実行
        //SComEquipMonitorEquipJudgeBC bc = new SComEquipMonitorEquipJudgeBC(context);
        //bc.action();
        //// 設備監視側装置判定結果を受け取る
        //SComEquipMonitorEquipJudgeBO recvBo =
        //    (SComEquipMonitorEquipJudgeBO)context.get(SComEquipMonitorEquipJudgeBO.PARAM_KEY);
        //// 設備IDを取得する。
        //List setubiIdList = recvBo.getSetubiIdList();
        //Integer intTaiouSotiSbtCd = (Integer)recvBo.getTaiouSotisbtCdList().get(0);
        //
        //if (!intTaiouSotiSbtCd.equals(new Integer(TaiouSotiSbtCdConstants.E_SOTI))) {
        //
        //    String setubiId = setubiIdList.get(0).toString();
        //    // SOPHIAリクエストに設備IDを設定する。
        //    sreq.setSetubiId(setubiId);
        //
        //} else {
        //    // SOPHIAリクエストに共通部品に設定した設備IDを設定する。
        //    sreq.setSetubiId(req.getKansiSetubiId());
        //
        //}
        // 設備ID取得
        String setubiId = getSetubiId(context, req);

        if (req.getTaiouSotisbtCd() != TaiouSotiSbtCdConstants.E_SOTI) {
            // SOPHIAリクエストに設備IDを設定する。
            sreq.setSetubiId(setubiId);
        } else {
            // SOPHIAリクエストに共通部品に設定した設備IDを設定する。
            sreq.setSetubiId(req.getKansiSetubiId());
        }
        //CWK2-0019PT2 修正終了

        if (MHH.isDebug()) {
            MHH.debug("ＦＤＣ発行（設備選択）の要求電文：" + sreq.toString());
        }

        try {
            // リモートインターフェースを取得
            obj = (ITroubleCardPublishRMI)getRemoteObject(ITroubleCardPublishRMI.BIND_NAME);
            // リモートからデータを取得
            result = obj.getData(sreq, sres);
        } catch (RemoteException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
        sres = (RelatedEquipListSophiaResBO)result;

        // 例外処理
        if (sres.getDialogMessageId() == null &&  sres.getDialogMessage() == null) {
            // エラーメッセージが設定されていなければ、リモート側は正常終了
            // SOPHIAのレスポンスをCS間レスポンスへデータを移す。
            res.setResult(sres.getResult());
            res.setProcessResult(ProcessResultConstants.NORMAL);

        } else {
            //エラー電文
            res.setDialogMessageId(sres.getDialogMessageId());
            res.setDialogMessage(sres.getDialogMessage());
            res.setProcessResult(ProcessResultConstants.ERROR);
            super.getBusinessComponentContext().put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
            throw new EscapeBusinessComponentException();
        }

        return res;
    }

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
    private String getSetubiId(BusinessComponentContext context, RelatedEquipListReqBO csMessage)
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
 * $Log: RelatedEquipListGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

package jp.co.ntt_f.ops.operation.bizcomponent.support.supportcontact.custcontactlistofequip;

import java.rmi.RemoteException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.message.sophia.AbstractSophiaResponseMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.RenEndCdConstants;
import jp.co.ntt_f.ops.common.constants.TaiouSotiSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.ZerohouCdConstants;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.common.SComContactHeaderGetResBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.custcontactlistofequip.CustContactListOfEquipReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.custcontactlistofequip.CustContactListOfEquipResBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.support.common.equipmonitorequipjudge.SComEquipMonitorEquipJudgeBC;
import jp.co.ntt_f.ops.operation.bizcomponent.support.common.equipmonitorequipjudge.SComEquipMonitorEquipJudgeBO;
import jp.co.ntt_f.ops.sophia.operation.rmi.support.CustContactListOfEquipSophiaReqBO;
import jp.co.ntt_f.ops.sophia.operation.rmi.support.CustContactListOfEquipSophiaResBO;
import jp.co.ntt_f.ops.sophia.operation.rmi.support.ICustContactListOfEquipRMI;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] お客様連絡先一覧（設備）のトランスビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/4/5 前田 淳子 CWK2-0166 PT 対応。
 *            2006/4/28 辻本 雅章 CWK2-0119 SI4 故障対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 白石 昌照
 * @author 2006/4/5 前田 淳子 CWK2-0166 PT 故障対応
 * @author 2006/4/28 辻本 雅章 CWK2-0119 SI4 故障対応
 */
public class CustContactListOfEquipTranceBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CustContactListOfEquipTranceBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名を格納し、返却します。
     */
    private static final String FUNCTION_NAME = "お客様連絡先一覧(設備)トランスビジネスコンポーネント";

    /**
     * システムエラー時のメッセージIDです。
     */
    private static final String SYSTEM_ERROR = "CZ00102";

    /**
     * Sophiaのデータが無い場合です。
     */
    public static final String RESULT_NO_SOPHIA_DATA = "AE01";

    /**
     * 異常です。
     */
    public static final String ERROR = "9999";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(CustContactListOfEquipTranceBC.class);

    /**
     * ヒント句 です。
     */
    private static final String HINT = DBUtil.createSelHintComment("CustContactListOfEquipTranceBC");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext リクエストオブジェクト
     */
    public CustContactListOfEquipTranceBC(BusinessComponentContext componentContext) {
            super(componentContext);
    }

    /**
     * <p>[概 要] RMIの機能を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context リクエストオブジェクト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    protected void doMain(BusinessComponentContext context)
    throws BusinessComponentException, EscapeBusinessComponentException {

        //CS間リクエストメッセージ
        CustContactListOfEquipReqBO req = (CustContactListOfEquipReqBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        //CS間レスポンスメッセージ (共通ヘッダをリクエストからコピー)
        CustContactListOfEquipResBO res = new CustContactListOfEquipResBO(req);
        //SOPHIAからのレスポンス
        CustContactListOfEquipSophiaResBO sres = new CustContactListOfEquipSophiaResBO();

        // データコネクション
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
        //リモートオブジェクトの取得
        ICustContactListOfEquipRMI obj = null;
        //リモートオブジェクトのメソッドの実行結果
        AbstractSophiaResponseMessage result;

        try {
            // 共通クラス(設備監視側装置判定処理)
            SComEquipMonitorEquipJudgeBO equipJudgeReqBo = editEquipJudgeBO(req);
            context.put(SComEquipMonitorEquipJudgeBO.PARAM_KEY, equipJudgeReqBo);

            // 共通クラス(設備監視側装置判定処理)を行う。
            SComEquipMonitorEquipJudgeBC equipJudgeBc = new SComEquipMonitorEquipJudgeBC(context);
            equipJudgeBc.action();

            // レスポンスパラメータを受け取る。
            SComEquipMonitorEquipJudgeBO equipJudgeResBo =
                (SComEquipMonitorEquipJudgeBO) context.get(SComEquipMonitorEquipJudgeBO.PARAM_KEY);

            // CWK2-0166 PT 修正開始
            ////対応種別ＣＤがnullもしくは0の場合はシステムエラーにします。
            // 対応種別ＣＤがnullの場合はシステムエラーにします。
            // CWK2-0166 PT 修正終了
            if (equipJudgeResBo.getTaiouSotisbtCdList().size() == 0) {
                //エラー電文
                res.setDialogMessageId(SYSTEM_ERROR);
                res.setDialogMessage(MessageHandlerUtil.getMessage(SYSTEM_ERROR));
                res.setProcessResult(ERROR);
                // エラー電文セット(コンポーネントコンテキスト)
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
                throw new EscapeBusinessComponentException();
            // CWK2-0166 PT 修正開始
            //}
            // 対応種別ＣＤが0の場合は以下の処理を行いません。
            } else if (equipJudgeResBo.getTaiouSotisbtCdList().get(0).toString().equals(
                    Integer.toString(TaiouSotiSbtCdConstants.YET))) {
                res.setProcessResult(ProcessResultConstants.NORMAL);
                context.put(CustContactListOfEquipSophiaResBO.SOPHIA_RES_BO, res);
                return;
            }
            // CWK2-0166 PT 修正終了

            if (MHH.isDebug()) {
                MHH.debug("監視装置ID：" + equipJudgeResBo.getSotiIdList().get(0));
                MHH.debug("設備装置ID：" + equipJudgeResBo.getSetubiIdList().get(0));
                MHH.debug("対応装置種別CD：" + equipJudgeResBo.getTaiouSotisbtCdList().get(0));
            }

            //SOPHIAへのリクエストメッセージ
            CustContactListOfEquipSophiaReqBO sreq = editEquipSophiaReqBO(conn, req, equipJudgeResBo);

            obj = (ICustContactListOfEquipRMI)getRemoteObject(ICustContactListOfEquipRMI.BIND_NAME);
            result = obj.getData(sreq, sres);

            sres = (CustContactListOfEquipSophiaResBO)result;

            // 実行区分を取得
            int execKbn = req.getExecKbn();

            // エラーメッセージが設定されていなければ、リモート側は正常終了
            if (sres.getDialogMessageId() == null &&  sres.getDialogMessage() == null) {
                // 実行区分がタイマーの時は０件でもエラーにしない
                if (sres.getResultCount() > 0 || execKbn == 1) {

                    //検索結果が存在すれば、正常
                    res.setProcessResult(ProcessResultConstants.NORMAL);
                    res.setResult(sres.getResult());
                    //０報件数を設定します。
                    res.setZerohouCount(sres.getZerohouCount());

                    context.put(CustContactListOfEquipSophiaResBO.SOPHIA_RES_BO, res);
                } else {
                    // 検索結果が0件の場合はダイアログ非表示
                    res.setProcessResult(ProcessResultConstants.NORMAL);
                    res.setResult(sres.getResult());
                    //０報件数を設定します。
                    res.setZerohouCount(sres.getZerohouCount());

                    context.put(CustContactListOfEquipSophiaResBO.SOPHIA_RES_BO, res);
                }
            } else {
                //リモート側でエラーの場合
                //エラー電文
                res.setDialogMessageId(sres.getDialogMessageId());
                res.setDialogMessage(sres.getDialogMessage());
                res.setProcessResult(ProcessResultConstants.ERROR);
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
                throw new EscapeBusinessComponentException();
            }
        } catch (RemoteException e1) {
            throw new BusinessComponentException(e1.getMessage(), e1);
        } catch (SQLException e2) {
            throw new BusinessComponentException(e2.getMessage(), e2);
        }
    }

    /**
     * <p>[概 要] 共通クラス(設備監視側装置判定処理)を行うためのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req お客様連絡先設備リクエスト情報
     * @return 共通クラス(設備監視側装置判定処理)
     */
    private SComEquipMonitorEquipJudgeBO editEquipJudgeBO(CustContactListOfEquipReqBO req) {

        // 返却するBO
        SComEquipMonitorEquipJudgeBO obo = new SComEquipMonitorEquipJudgeBO();

        List sotiList = new ArrayList();
        sotiList.add(req.getSotiId());      // 監視装置ID
        obo.setSotiIdList(sotiList);

        return obo;
    }

    /**
     * <p>[概 要] Sophiaリクエストパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req リクエスト情報
     * @param equipJudgeResBo 共通クラス設備監視側装置判定情報
     * @return Sophiaリクエスト情報
     * @throws SQLException SQLエラー
     */
    private CustContactListOfEquipSophiaReqBO editEquipSophiaReqBO(
            DBConnection conn, CustContactListOfEquipReqBO req, SComEquipMonitorEquipJudgeBO equipJudgeResBo)
        throws SQLException {

        // Sophiaリクエスト情報
        CustContactListOfEquipSophiaReqBO sreq = new CustContactListOfEquipSophiaReqBO();

        // 設定パラメータ（対応装置種別CD）
        String taiouSotiSbtCd = equipJudgeResBo.getTaiouSotisbtCdList().get(0).toString();

        //CS間リクエストをSOPHIAへのリクエストへ設定します。
        sreq.setBlocSitenCD(req.getSitenCd());          // ブロック支店CD
        sreq.setKenikiSitenCD(req.getEigyoCd());        // 県域支店CD
        sreq.setScCD(req.getScCd());                    // サービスセンタCD
        sreq.setOpcSbtCd(req.getOpcSbtCd());            // 東西OPC種別CD
        sreq.setUserId(req.getUserId());                // ユーザID
        sreq.setBillId(req.getBillId());                // ビルID
        sreq.setTaiouSotisbtCd(taiouSotiSbtCd);         // 対応装置種別CD
        // CWK2-0166 PT 追加開始
        // 対応装置種別CDが1:監視装置の場合
        if (taiouSotiSbtCd.equals(Integer.toString(TaiouSotiSbtCdConstants.E_SOTI))) {
        // CWK2-0166 PT 追加終了
            sreq.setKansiSoutiID(req.getSotiId());          // 監視装置ID
        // CWK2-0166 PT 追加開始
        // 対応装置種別CDが1:監視装置以外の場合
        } else {
            sreq.setKansiSoutiID(equipJudgeResBo.getSetubiIdList().get(0).toString());    // 設備ID
        }

        if (MHH.isDebug()) {
            MHH.debug("Sophiaリクエスト情報：監視装置ID：" + sreq.getKansiSoutiID());
            MHH.debug("Sophiaリクエスト情報：対応装置種別CD：" + sreq.getTaiouSotisbtCd());
        }
        // CWK2-0166 PT 追加終了

        // リクエスト情報に対応基本IDが存在する場合
        // CWK2-0119 SI4 修正開始
//        if (req.getTaiouId() != null && !req.getTaiouId().equals("")) {
//            //対応基本の更新対象のレコード件数を取得します。
//            sreq.setUpdateTaiouCount(getUpdateTaiouCount(conn, req));
//        }
        // CWK2-0119 SI4 修正終了
        return sreq;
    }

    /**
     * <p>[概 要] 対応基本の更新対象のレコード件数を取得します。</p>
     * <p>[詳 細] ０報・終報連絡必要数更新が必要かどうかを取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0119 SI4 対応により削除。</p>
     * @param conn DBコネクション
     * @param reqBo リクエストBO
     * @return 設定状況CD
     * @throws SQLException SQL例外  コンポーネント実行例外
     */
//    private int getUpdateTaiouCount(DBConnection conn, CustContactListOfEquipReqBO reqBo)
//        throws SQLException {
//
//            WhereClause where        = new WhereClause();
//            HintClause hintClauseSel = new HintClause();
//            int result =  0;
//            where.clear();
//
//            hintClauseSel.setComment(HINT);
//            where.longColumn("A_TAIOU_ID").equal(Long.parseLong(reqBo.getTaiouId()));
//            // 以下の条件の場合、更新対象とします。
//            // ０報・終報連絡必要数が０
//            where.intColumn("A_ZEROHOU_SU").equal(0);
//            // ０報連絡状態ＣＤ:未実施（初期状態）
//            where.intColumn("A_ZEROHOU_CD").equal(ZerohouCdConstants.YET);
//            // 終報連絡状態ＣＤ:未実施（初期状態）
//            where.intColumn("A_REN_END_CD").equal(RenEndCdConstants.YET);
//
//            // 処理実行
//            result = SimpleSQLExecuter.selectCount(conn, "E_TAIOU", where, hintClauseSel);
//            return result;
//    }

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
 * $Log: CustContactListOfEquipTranceBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

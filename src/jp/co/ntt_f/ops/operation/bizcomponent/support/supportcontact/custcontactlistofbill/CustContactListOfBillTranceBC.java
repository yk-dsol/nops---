package jp.co.ntt_f.ops.operation.bizcomponent.support.supportcontact.custcontactlistofbill;

import java.rmi.RemoteException;
//CWK2-0156 PT2 削除開始
//import java.sql.SQLException;
//import java.util.ArrayList;
//CWK2-0156 PT2 削除終了

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
//CWK2-0156 PT2 削除開始
//import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
//CWK2-0156 PT2 削除終了
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.message.sophia.AbstractSophiaResponseMessage;
//CWK2-0156 PT2 削除開始
//import jp.co.ntt_f.ops.base.util.db.DBConnection;
//import jp.co.ntt_f.ops.base.util.db.DBUtil;
//import jp.co.ntt_f.ops.base.util.db.HintClause;
//import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
//import jp.co.ntt_f.ops.base.util.db.WhereClause;
//CWK2-0156 PT2 削除終了
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
//CWK2-0156 PT2 削除開始
//import jp.co.ntt_f.ops.common.constants.RenEndCdConstants;
//import jp.co.ntt_f.ops.common.constants.ZerohouCdConstants;
//CWK2-0156 PT2 削除終了
import jp.co.ntt_f.ops.message.cs.support.supportcontact.custcontactlistofbill.CustContactListOfBillReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.custcontactlistofbill.CustContactListOfBillResBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
//CWK2-0156 PT2 削除開始
//import jp.co.ntt_f.ops.operation.bizcomponent.support.common.equipmonitorequipjudge.SComEquipMonitorEquipJudgeBC;
//import jp.co.ntt_f.ops.operation.bizcomponent.support.common.equipmonitorequipjudge.SComEquipMonitorEquipJudgeBO;
//CWK2-0156 PT2 削除終了
import jp.co.ntt_f.ops.sophia.operation.rmi.support.CustContactListOfBillSophiaReqBO;
import jp.co.ntt_f.ops.sophia.operation.rmi.support.CustContactListOfBillSophiaResBO;
import jp.co.ntt_f.ops.sophia.operation.rmi.support.ICustContactListOfBillRMI;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] お客様連絡先一覧（ビル）のトランスビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/28 辻本 雅章 CWK2-0119 SI4 故障対応。
 *            2006/06/10 武正 貴嗣 CWK2-0156 PT2 故障対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 白石 昌照
 * @author 2006/04/28 辻本 雅章 CWK2-0119 SI4 故障対応
 * @author 2006/06/10 武正 貴嗣 CWK2-0156 PT2 故障対応
 */
public class CustContactListOfBillTranceBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CustContactListOfBillTranceBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名を格納し、返却します。
     */
    private static final String FUNCTION_NAME = "お客様連絡先一覧(ビル)トランスビジネスコンポーネント";

    // CWK2-0156 PT2 削除開始
//    /**
//     * システムエラー時のメッセージIDです。
//     */
//    private static final String SYSTEM_ERROR = "CZ00102";
    // CWK2-0156 PT2 削除終了

    /**
     * Sophiaデータが無い場合です。
     */
    public static final String RESULT_NO_SOPHIA_DATA = "AE01";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(CustContactListOfBillTranceBC.class);

    // CWK2-0156 PT2 削除開始
//    /**
//     * ヒント句です。
//     */
//    private static final String HINT = DBUtil.createSelHintComment("CustContactListOfBillTranceBC");
    // CWK2-0156 PT2 削除終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext リクエストオブジェクト
     */
    public CustContactListOfBillTranceBC(BusinessComponentContext componentContext) {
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

//      CWK2-0156 PT2 削除開始
//        // データコネクション
//        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
//      CWK2-0156 PT2 削除終了
        //リモートオブジェクトの取得
        ICustContactListOfBillRMI obj = null;
        //リモートオブジェクトのメソッドの実行結果
        AbstractSophiaResponseMessage result;

        try {
            //CS間リクエストメッセージ
            CustContactListOfBillReqBO req = (CustContactListOfBillReqBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
            //CS間レスポンスメッセージ (共通ヘッダをリクエストからコピー)
            CustContactListOfBillResBO res = new CustContactListOfBillResBO(req);

            // CWK2-0156 PT2 削除開始
//            // 対応装置種別コード
//            String taiouSbtCd = null;
//            ArrayList lstSoti = new ArrayList();
//            ArrayList lstTaio = new ArrayList();
//            if (req.getSotiId() != null) {
//                SComEquipMonitorEquipJudgeBO boSCEMEJ = new SComEquipMonitorEquipJudgeBO();
//                lstSoti.add(req.getSotiId());
//                boSCEMEJ.setSotiIdList(lstSoti);
//
//                context.put(SComEquipMonitorEquipJudgeBO.PARAM_KEY, boSCEMEJ);
//
//                /* 共通部品 SComEquipMonitorEquipJudgeBC で 対応装置種別コードの取得 */
//                IBusinessComponent ibcSCEMEJ = new SComEquipMonitorEquipJudgeBC(context);
//                ibcSCEMEJ.action();
//
//                /* 共通部品 SComEquipMonitorEquipJudgeBC の結果取得 */
//                boSCEMEJ = (SComEquipMonitorEquipJudgeBO) context.get(SComEquipMonitorEquipJudgeBO.PARAM_KEY);
//                lstTaio = (ArrayList) boSCEMEJ.getTaiouSotisbtCdList();
//
//                // 対応装置種別コードリストが0件の場合はシステムエラーにします。
//                if (lstTaio.size() == 0) {
//                    // エラー電文
//                    res.setDialogMessageId(SYSTEM_ERROR);
//                    res.setDialogMessage(MessageHandlerUtil.getMessage(SYSTEM_ERROR));
//                    res.setProcessResult(SYSTEM_ERROR);
//                    // エラー電文セット(コンポーネントコンテキスト)
//                    context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
//                    throw new EscapeBusinessComponentException();
//                }
//                // 対応装置種別ＣＤを取得
//                taiouSbtCd = ((Integer)lstTaio.get(0)).toString();
//
//                if (MHH.isDebug()) {
//                    MHH.debug("対応装置種別ＣＤ：" + taiouSbtCd);
//                }
//            }
            // CWK2-0156 PT2 削除終了
            //SOPHIAへのリクエストメッセージ
            CustContactListOfBillSophiaReqBO sreq = new CustContactListOfBillSophiaReqBO();

            //CS間リクエストをSOPHIAへのリクエストへ設定します。
            sreq.setBlocSitenCD(req.getSitenCd());
            sreq.setBillId(req.getBillId());
            sreq.setKenikiSitenCD(req.getEigyoCd());
            sreq.setScCD(req.getScCd());
            sreq.setOpcSbtCd(req.getOpcSbtCd());
            sreq.setUserId(req.getUserId());
            // CWK2-0156 PT2 削除開始
//            sreq.setKansiSoutiID(req.getSotiId());
//            sreq.setTaiouSotisbtCd(taiouSbtCd);
            // CWK2-0156 PT2 削除終了

            // CWK2-0119 SI4 修正開始
            //対応基本IDがある場合です。
//            if (req.getTaiouId() != null && !req.getTaiouId().equals("")) {
//                //対応基本の更新対象のレコード件数を取得します。
//                sreq.setUpdateTaiouCount(getUpdateTaiouCount(conn, req));
//            }
            // CWK2-0119 SI4 修正終了

            //SOPHIAからのレスポンス
            CustContactListOfBillSophiaResBO sres = new CustContactListOfBillSophiaResBO();

            obj = (ICustContactListOfBillRMI)getRemoteObject(ICustContactListOfBillRMI.BIND_NAME);
            result = obj.getData(sreq, sres);

            sres = (CustContactListOfBillSophiaResBO)result;

            //実行区分を取得
            int execKbn = req.getExecKbn();

            //エラーメッセージが設定されていなければ、リモート側は正常終了
            if (sres.getDialogMessageId() == null &&  sres.getDialogMessage() == null) {

                //実行区分がタイマーの時は０件でもエラーにしない
                if (sres.getResultCount() > 0 || execKbn == 1) {
                    //検索結果が存在すれば、正常
                    res.setProcessResult(ProcessResultConstants.NORMAL);
                    res.setResult(sres.getResult());
                    //０報件数を設定します。
                    res.setZerohouCount(sres.getZerohouCount());

                    context.put(CustContactListOfBillSophiaResBO.SOPHIA_RES_BO, res);
                } else {
                    // 検索結果が0件の場合はダイアログ非表示
                    res.setProcessResult(ProcessResultConstants.NORMAL);
                    res.setResult(sres.getResult());
                    //０報件数を設定します。
                    res.setZerohouCount(sres.getZerohouCount());

                    context.put(CustContactListOfBillSophiaResBO.SOPHIA_RES_BO, res);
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
        // CWK2-0119 SI4 修正開始（SQLExceptionのキャッチ削除）
//        } catch (SQLException e2) {
//            throw new BusinessComponentException(e2.getMessage(), e2);
        // CWK2-0119 SI4 修正終了
        }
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
//    private int getUpdateTaiouCount(DBConnection conn, CustContactListOfBillReqBO reqBo)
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
 * $Log: CustContactListOfBillTranceBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

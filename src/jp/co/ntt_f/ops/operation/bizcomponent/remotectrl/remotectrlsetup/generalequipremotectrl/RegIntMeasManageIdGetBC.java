package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.generalequipremotectrl;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.HWebFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.AbstractGeneralEquipRemoteCtrlReqMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.GeneralEquipRemoteCtrlDialogMsgSetter;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.IReplyRegIntMeasStartParamBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.IReplyRemoteCtrlStartParamBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.IReqRegIntMeasStartParamBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.IReqScrInitInfoGetParamBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdispoutsdconnect.RegIntMeasDispStartReqMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdispoutsdconnect.RegIntMeasDispStartReqMsgGroup;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdispoutsdconnect.RegIntMeasManageIdGetReqBC;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdispoutsdconnect.RegIntMeasManageIdGetReplyMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdispoutsdconnect.RegIntMeasManageIdGetReplyMsgGroup;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdispoutsdconnect.RegIntMeasManageIdGetReqMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 定間隔計測管理ＩＤ取得要求処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] 2006/04/11 伊藤正顕 CWK2-0012SP対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 * @author 2006/04/11 伊藤正顕 CWK2-0012SP 故障改修
 */
public final class RegIntMeasManageIdGetBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasManageIdGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "定間隔計測管理ＩＤ取得要求処理";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment("RegIntMeasManageIdGetBC");

    /**
     * 対象情報転送装置数です。
     */
    private static final int TARGET_XFER_CNT = 1;

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(RegIntMeasManageIdGetBC.class);


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public RegIntMeasManageIdGetBC(BusinessComponentContext context) {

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

        // クライアント要求電文（共通ヘッダ）の取得
        AbstractGeneralEquipRemoteCtrlReqMsgBO commonHeader =
            (AbstractGeneralEquipRemoteCtrlReqMsgBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // ユーザＩＤ
        String userId = commonHeader.getUserId();
        // 画面ＩＤ
        String gamenId = commonHeader.getGamenId();

        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("***** " + FUNCTION_NAME + "(START) ***** [" + commonHeader.toString() + "]");
        }

        // 定間隔計測開始要求パラメータの取得
        IReqRegIntMeasStartParamBO reqParam =
            (IReqRegIntMeasStartParamBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        String sotiId = reqParam.getSotiId(); // 監視装置ＩＤ

        // 定間隔計測開始応答パラメータの取得
        IReplyRegIntMeasStartParamBO replyParam =
            (IReplyRegIntMeasStartParamBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

        // 画面初期情報取得要求パラメータの取得より、起動元区分を取得
        IReqScrInitInfoGetParamBO reqScrInitInfoGetParam =
            (IReqScrInitInfoGetParamBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        int startKbn = reqScrInitInfoGetParam.getStartKbn();

        //CWK2-0012SP 追加開始
        int keisokutansiFlg = IReplyRegIntMeasStartParamBO.KEISOKUTANSI_FLG_OFF;
        boolean requestLimitFlg = false;
        //CWK2-0012SP 追加終了
        long youkyukId = NullValueConstants.LONG_NULL;

        if (startKbn == AbstractGeneralEquipRemoteCtrlReqMsgBO.STARTKBN_SCRINITDISP) {
            // 画面初期表示処理の場合
            // 遠隔制御開始応答パラメータより、要求管理ＩＤを取得
            IReplyRemoteCtrlStartParamBO replyRemoteCtrlStartParam =
                (IReplyRemoteCtrlStartParamBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
            youkyukId = replyRemoteCtrlStartParam.getYoukyukId();

        } else {
            // 上記以外の場合
            // 定間隔計測開始要求パラメータより取得
            youkyukId = reqParam.getYoukyukId();

            //CWK2-0012SP 追加開始
            // クライアントからの要求電文として定間隔計測開始応答パラメータの取得
            IReplyRegIntMeasStartParamBO replyRegIntMeasStartParam =
                (IReplyRegIntMeasStartParamBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
            keisokutansiFlg = replyRegIntMeasStartParam.getKeisokuTansiFlg();
            requestLimitFlg = replyRegIntMeasStartParam.getRequestLimitFlg();
            //CWK2-0012SP 追加終了
        }

        try {
            //CWK2-0012SP 追加開始
            if (!requestLimitFlg) {
                // 要求制限有無フラグOFFの場合
                if (keisokutansiFlg == IReplyRegIntMeasStartParamBO.KEISOKUTANSI_FLG_OFF) {
                    // 計測端子有無フラグOFFの場合
            //CWK2-0012SP 追加終了

                    // コネクションの取得
                    DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

                    // 定間隔計測開始要求必須情報の取得（Simple）
                    Iterator it = this.getIndispensableInfo(conn, sotiId);

                    if (it.hasNext()) {
                        HashMap data = (HashMap) it.next();
                        String billId = (String) data.get("A_BILL_ID");
                        String xferId = (String) data.get("A_XFER_ID");

                        // 定間隔計測開始条件取得格納クラス生成
                        RegIntMeasStartCondGetBO regIntMeasStartCondGetBO = new RegIntMeasStartCondGetBO();
                        regIntMeasStartCondGetBO.setSotiId(sotiId);

                        // 定間隔計測開始条件取得処理の実行★DAO★
                        RegIntMeasStartCondGetDAO regIntMeasStartCondGetDAO = new RegIntMeasStartCondGetDAO(
                                        userId);
                        List regIntMeasStartCondList = (List) regIntMeasStartCondGetDAO.select(
                                        conn, regIntMeasStartCondGetBO);
                        int keisokuIdCount = ((BigDecimal) regIntMeasStartCondList.get(0)).intValue();
                        if (keisokuIdCount > 0) {
                            // 計測ＩＤが存在する場合

                            // 定間隔計測管理ＩＤ取得要求電文を生成
                            RegIntMeasManageIdGetReqMsgBO regIntMeasManageIdGetReqMsgBO
                                = new RegIntMeasManageIdGetReqMsgBO(commonHeader);
                            regIntMeasManageIdGetReqMsgBO.setGamenId(gamenId); // 画面ＩＤ
                            regIntMeasManageIdGetReqMsgBO.setHwebFlg(HWebFlgConstants.FLAG_OFF); // 保守Web識別フラグ
                            regIntMeasManageIdGetReqMsgBO.setBillId(billId); // ビルＩＤ
                            regIntMeasManageIdGetReqMsgBO.setRemoteCtrlReqManageId(youkyukId); // 要求管理ＩＤ

                            // コンポーネントコンテキストに定間隔計測表示(外部接続)機能宛て要求電文をセット
                            context.put(RegIntMeasManageIdGetReqMsgBO.PARAM_KEY,
                                            regIntMeasManageIdGetReqMsgBO);

                            // ログ出力
                            if (MHH.isDebug()) {
                                MHH.debug("***** 定間隔計測管理ＩＤ取得要求電文 ***** ["
                                                + regIntMeasManageIdGetReqMsgBO.toString() + "]");
                            }

                            // 定間隔計測表示(外部接続)機能 定間隔計測管理ＩＤ取得処理実行
                            RegIntMeasManageIdGetReqBC regIntMeasManageIdGetReqBC = new RegIntMeasManageIdGetReqBC(
                                            context);
                            regIntMeasManageIdGetReqBC.action();

                            // コンポーネントコンテキストから定間隔計測表示(外部接続)機能差出応答電文を抽出
                            RegIntMeasManageIdGetReplyMsgBO regIntMeasManageIdGetReplyMsgBO =
                               (RegIntMeasManageIdGetReplyMsgBO) context.get(RegIntMeasManageIdGetReplyMsgBO.PARAM_KEY);

                            // ログ出力
                            if (MHH.isDebug()) {
                                MHH.debug("***** 定間隔計測管理ＩＤ取得応答電文 ***** ["
                                                + regIntMeasManageIdGetReplyMsgBO.toString() + "]");
                            }

                            //CWK2-0012SP 修正開始
//                            int processResult = regIntMeasManageIdGetReplyMsgBO.getStatus();
//                            if (processResult == RegIntMeasManageIdGetReplyMsgBO.STATUS_NORMAL) {
//                                // 処理結果が正常の場合
                            int status = regIntMeasManageIdGetReplyMsgBO.getStatus();
                            if (status == RegIntMeasManageIdGetReplyMsgBO.STATUS_NORMAL) {
                                // ステータスが正常の場合
                            //CWK2-0012SP 修正終了

                                // 対象情報転送装置数の取得
                                int targetXferCnt = regIntMeasManageIdGetReplyMsgBO.getGroupNum();
                                // 対象情報転送装置情報の取得
                                RegIntMeasManageIdGetReplyMsgGroup[] targetXferInfo =
                                    regIntMeasManageIdGetReplyMsgBO.getGroupList();

                                // 定間隔計測開始要求必須情報で取得した情報転送装置ＩＤに該当する情報転送装置ＩＤを検索し、
                                // それに紐づくID払出処理結果、定間隔計測管理ＩＤを取得
                                int idExpenProcResult = NullValueConstants.INT_NULL;
                                long teikankId = NullValueConstants.LONG_NULL;
                                for (int i = 0; i < targetXferCnt; i++) {
                                    if (xferId != null && xferId.equals(targetXferInfo[i].getXferId())) {
                                        idExpenProcResult = targetXferInfo[i].getIdExpenProcResult();
                                        teikankId = targetXferInfo[i].getTeikanKid();
                                    }
                                }

                                if (teikankId != NullValueConstants.LONG_NULL) {
                                    // 定間隔計測管理ＩＤの取得結果有りの場合
                                    if (idExpenProcResult == RegIntMeasManageIdGetReplyMsgBO.PROCRESULT_NORMAL
                                         || idExpenProcResult == RegIntMeasManageIdGetReplyMsgBO.PROCRESULT_DEMANDING) {
                                        // ID払出処理結果が"正常"、または"既に要求"の場合
                                        // 定間隔計測表示開始要求電文を生成
                                        RegIntMeasDispStartReqMsgBO regIntMeasDispStartReqMsgBO =
                                            new RegIntMeasDispStartReqMsgBO(commonHeader);
                                        regIntMeasDispStartReqMsgBO.setBillId(billId); // ビルＩＤ

                                        // 対象情報転送装置情報
                                        RegIntMeasDispStartReqMsgGroup[] group =
                                            new RegIntMeasDispStartReqMsgGroup[targetXferCnt];
                                        for (int i = 0; i < targetXferCnt; i++) {
                                            group[i] = new RegIntMeasDispStartReqMsgGroup();
                                            // 定間隔計測状態種別
                                            int statKind;
                                            int procResult = targetXferInfo[i].getIdExpenProcResult();
                                            if (procResult == RegIntMeasManageIdGetReplyMsgBO.PROCRESULT_NORMAL) {
                                                statKind = procResult;
                                            } else {
                                                statKind = RegIntMeasManageIdGetReplyMsgBO.PROCRESULT_DEMANDING;
                                            }
                                            group[i].setStatKind(statKind);
                                            // 定間隔計測管理ID
                                            group[i].setTeikanKid(targetXferInfo[i].getTeikanKid());
                                            // 監視装置ID
                                            group[i].setSotiId(targetXferInfo[i].getSotiId());
                                            // 情報転送装置ID
                                            group[i].setXferId(targetXferInfo[i].getXferId());
                                        }
                                        regIntMeasDispStartReqMsgBO.setGroupList(group);

                                        // コンポーネントコンテキストに定間隔計測表示(外部接続)機能宛て要求電文をセット
                                        context.put(RegIntMeasDispStartReqMsgBO.PARAM_KEY,
                                                        regIntMeasDispStartReqMsgBO);

                                        // 定間隔計測開始応答パラメータの編集
                                        replyParam.setTeikankId(teikankId);
                                        replyParam.setKeisokuTansiFlg(IReplyRegIntMeasStartParamBO.KEISOKUTANSI_FLG_ON);
                                        // 定間隔計測開始応答パラメータをコンポーネントコンテキストに格納
                                        context.put(ICsMessage.RESPONSE_MESSAGE_KEY, replyParam);

                                    } else {
                                        // 上記以外の場合

                                        // エラー情報をクライアント応答電文へ格納
                                        GeneralEquipRemoteCtrlDialogMsgSetter.setDialogMessage(
                                                        context,
                                                        GeneralEquipRemoteCtrlDialogMsgSetter.SOTI_NODATA_ERROR,
                                                        ProcessResultConstants.ERROR);

                                        throw new EscapeBusinessComponentException();
                                    }
                                } else {
                                    // 定間隔計測管理ＩＤの取得結果無しの場合

                                    // エラー情報をクライアント応答電文へ格納
                                    GeneralEquipRemoteCtrlDialogMsgSetter.setDialogMessage(
                                                    context,
                                                    GeneralEquipRemoteCtrlDialogMsgSetter.SOTI_NODATA_ERROR,
                                                    ProcessResultConstants.ERROR);

                                    throw new EscapeBusinessComponentException();
                                }

                            //CWK2-0012SP 修正開始
//                            } else if (processResult == RegIntMeasManageIdGetReplyMsgBO.STATUS_ERROR) {
//                                // 処理結果が異常の場合
//                                // エラー情報をクライアント応答電文へ格納
//                                GeneralEquipRemoteCtrlDialogMsgSetter.setDialogMessage(
//                                                context,
//                                                GeneralEquipRemoteCtrlDialogMsgSetter.SOTI_NODATA_ERROR,
//                                                ProcessResultConstants.ERROR);
    //
//                                throw new EscapeBusinessComponentException();

                            } else if (status == RegIntMeasManageIdGetReplyMsgBO.STATUS_ERROR) {
                                // ステータスが異常の場合

                                int errorNaiyo = regIntMeasManageIdGetReplyMsgBO.getErrorNaiyo();
                                if (errorNaiyo == RegIntMeasManageIdGetReplyMsgBO.PROCRESULT_DISPLAY_LIMIT
                                        || errorNaiyo == RegIntMeasManageIdGetReplyMsgBO.PROCRESULT_REQUEST_LIMIT) {
                                    // 処理結果が「表示数制限エラー」、「要求数制限エラー」の場合

                                    replyParam.setRequestLimitFlg(true);
                                    replyParam.setRequestLimitErrorNaiyo(MessageHandlerUtil.getMessage(
                                            GeneralEquipRemoteCtrlDialogMsgSetter.REQUEST_LIMIT_ERROR));

                                    if (errorNaiyo == RegIntMeasManageIdGetReplyMsgBO.PROCRESULT_REQUEST_LIMIT) {
                                        // 処理結果が「要求数制限エラー」の場合のみ
                                        replyParam.setKeisokuTansiFlg(IReplyRegIntMeasStartParamBO.KEISOKUTANSI_FLG_ON);
                                    }
                                } else {
                                    // 処理結果が上記以外の場合

                                    // エラー情報をクライアント応答電文へ格納
                                    GeneralEquipRemoteCtrlDialogMsgSetter.setDialogMessage(
                                                    context,
                                                    GeneralEquipRemoteCtrlDialogMsgSetter.SOTI_NODATA_ERROR,
                                                    ProcessResultConstants.ERROR);

                                    throw new EscapeBusinessComponentException();
                                }
                            //CWK2-0012SP 修正終了
                            }
                        } else {
                            // 計測ＩＤが存在しない場合

                            // 定間隔計測開始応答パラメータの編集
                            replyParam.setKeisokuTansiFlg(IReplyRegIntMeasStartParamBO.KEISOKUTANSI_FLG_OFF);
                            // 定間隔計測開始応答パラメータをコンポーネントコンテキストに格納
                            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, replyParam);
                        }
                    } else {
                        // ０件の場合

                        // 定間隔計測開始応答パラメータの編集
                        replyParam.setKeisokuTansiFlg(IReplyRegIntMeasStartParamBO.KEISOKUTANSI_FLG_OFF);
                        // 定間隔計測開始応答パラメータをコンポーネントコンテキストに格納
                        context.put(ICsMessage.RESPONSE_MESSAGE_KEY, replyParam);

                        // エラー情報をクライアント応答電文へ格納
                        GeneralEquipRemoteCtrlDialogMsgSetter.setDialogMessage(context,
                                        GeneralEquipRemoteCtrlDialogMsgSetter.SOTI_NODATA_ERROR,
                                        ProcessResultConstants.NORMAL);

                    }
                }
           //CWK2-0012SP 追加開始
            } else {
                replyParam.setRequestLimitFlg(requestLimitFlg);
                replyParam.setRequestLimitErrorNaiyo(
                        MessageHandlerUtil.getMessage(GeneralEquipRemoteCtrlDialogMsgSetter.REQUEST_LIMIT_ERROR));
            }
            //CWK2-0012SP 追加終了
        } catch (SQLException e) {

            throw new BusinessComponentException(e.getMessage(), e);
        } finally {

            // ログ出力
            if (MHH.isDebug()) {
                AbstractCsMessage reply = (AbstractCsMessage) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
                MHH.debug("***** " + FUNCTION_NAME + "(END) ***** [" + reply.toString() + "]");
            }
        }
    }


    /**
     * <p>[概 要] 定間隔計測開始要求必須情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param sotiId 監視装置ＩＤ
     * @return 定間隔計測開始要求必須情報
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private Iterator getIndispensableInfo(DBConnection conn, String sotiId)
                    throws SQLException {

        // 各Clauseの生成
        SelectClause selClause = new SelectClause();
        WhereClause where = new WhereClause();
        HintClause hintClauseSel = new HintClause();
        // ヒント句設定
        hintClauseSel.setComment(HINT_SEL);
        // 項目
        selClause.column("A_BILL_ID");
        selClause.column("A_XFER_ID");
        // 検索条件
        where.stringColumn("A_SOTI_ID").equal(sotiId);
        where.intColumn("A_GENYOU_FLG").equal(GenyouFlgConstants.FLAG_ON);
        // 処理実行
        Iterator it = SimpleSQLExecuter.select(conn, "E_SOTI", selClause, where,
                        hintClauseSel).iterator();
        return it;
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
}

/*
 * $Log: RegIntMeasManageIdGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

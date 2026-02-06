package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.generalequipremotectrl;

//CWK2-0007FC 削除開始
//import java.math.BigDecimal;
//CWK2-0007FC 削除終了
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Iterator;
//CWK2-0007FC 削除開始
//import java.util.List;
//CWK2-0007FC 削除終了
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.rmi.IRmiMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.HWebFlgConstants;
//CWK2-0007FC 追加開始
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
//CWK2-0007FC 追加終了
//CWK2-0007FC 削除開始
//import jp.co.ntt_f.ops.common.constants.SikenFlgConstants;
//CWK2-0007FC 削除終了
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.generalequipremotectrloutsdconnect.GeneralEquipRemoteCtrlReqAcceptReplyBO;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.generalequipremotectrloutsdconnect.GeneralEquipRemoteCtrlReqAcceptBC;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.generalequipremotectrloutsdconnect.GeneralEquipRemoteCtrlReqAcceptReqBO;
import jp.co.ntt_f.ops.operation.rmi.remotoctrl.ReqDoGeneralEquipRemoteCtrl;
import jp.co.ntt_f.ops.operation.rmi.remotoctrl.ResDoGeneralEquipRemoteCtrl;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 一般設備遠隔制御依頼（保守支援Webシステム）処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[履 歴] 2006/5/24 CWK2-0007FC 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 * @author 2006/5/24 伊藤 正顕 CWK2-0007FC 故障対応
 */
public final class GeneralEquipRemoteCtrlReqMainteSupportBC extends
                AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GeneralEquipRemoteCtrlReqMainteSupportBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "一般設備遠隔制御依頼（保守支援Webシステム）処理";

    /**
     * 実行機能IDです。
     */
    private static final String FUNCTION_ID = "D0104";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment("GeneralEquipRemoteCtrlReqMainteSupportBC");

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(GeneralEquipRemoteCtrlReqMainteSupportBC.class);


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public GeneralEquipRemoteCtrlReqMainteSupportBC(BusinessComponentContext context) {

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

        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("***** " + FUNCTION_NAME + "(START) *****");
        }

        // コネクションの取得
        DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

        // RMI要求電文の取得
        ReqDoGeneralEquipRemoteCtrl req = (ReqDoGeneralEquipRemoteCtrl) context.get(IRmiMessage.REQUEST_MESSAGE_KEY);
        // RMI応答電文の取得
        ResDoGeneralEquipRemoteCtrl reply = (ResDoGeneralEquipRemoteCtrl) context.get(IRmiMessage.RESPONSE_MESSAGE_KEY);

        try {
            String userId = req.getUserId(); // ユーザＩＤ
            long youkyukId = Long.parseLong(req.getYoukyukId()); // 要求管理ＩＤ

            // 保守支援Web接続取得項目の取得（Simple）
            Iterator sotiIt = this.getHwebConnItem(conn, youkyukId);
            HashMap data = null;
            String sotiId = null;
            if (sotiIt.hasNext()) {
                data = (HashMap) sotiIt.next();
                sotiId = (String) data.get("A_SOTI_ID");
            } else {
                // ０件の場合
                // RMI応答電文のシステム異常編集
                reply.editAsFatalErrorMessage();
                // コンポーネントコンテキストにRMI応答電文をセット
                context.put(IRmiMessage.RESPONSE_MESSAGE_KEY, reply);
                throw new EscapeBusinessComponentException();
            }

            // 一般設備遠隔制御要求受付要求電文の生成
            GeneralEquipRemoteCtrlReqAcceptReqBO generalEquipRemoteCtrlReqAcceptReqBO =
                new GeneralEquipRemoteCtrlReqAcceptReqBO();
            generalEquipRemoteCtrlReqAcceptReqBO.setSenderFunctionId(FUNCTION_ID); // 送信元機能ＩＤ
            generalEquipRemoteCtrlReqAcceptReqBO.setSenderFunctionName(FUNCTION_NAME); // 送信元機能名
            generalEquipRemoteCtrlReqAcceptReqBO.setSenderIpAddress(req.getIpAddress()); // ＩＰアドレス(共通)
            generalEquipRemoteCtrlReqAcceptReqBO.setOpcSbtCd(Integer.parseInt(req.getOpcSbtCd())); // 東西OPC識別ＣＤ(共通)
            generalEquipRemoteCtrlReqAcceptReqBO.setUserId(userId); // ユーザＩＤ(共通)
            generalEquipRemoteCtrlReqAcceptReqBO.setPersonalUserId(req.getUserId()); // 個人ユーザＩＤ(共通)
            generalEquipRemoteCtrlReqAcceptReqBO.setPersonalUserName(req.getUserName()); // ユーザ名称(共通)
            generalEquipRemoteCtrlReqAcceptReqBO.setCompanyNm(req.getCompanyNm()); // ユーザ所属会社名(共通)
            generalEquipRemoteCtrlReqAcceptReqBO.setBusyoNm(req.getBusyoNm()); // ユーザ所属部署名(共通)
            generalEquipRemoteCtrlReqAcceptReqBO.setTermId(req.getSessionId()); // 端末管理ＩＤ(共通)
            generalEquipRemoteCtrlReqAcceptReqBO.setHWebFlg(HWebFlgConstants.FLAG_ON); // 保守Web識別フラグ
            generalEquipRemoteCtrlReqAcceptReqBO.setContlKbn(Integer.parseInt(req.getReConctFlag())); // 制御区分
            generalEquipRemoteCtrlReqAcceptReqBO.setSeigyoRelayNo(Integer.parseInt(req.getSeigyoKomoku())); // 制御・リレー番号
            generalEquipRemoteCtrlReqAcceptReqBO.setYoukyukId(youkyukId); // 要求管理ＩＤ
            generalEquipRemoteCtrlReqAcceptReqBO.setSotiId(sotiId); // 監視装置ＩＤ
            generalEquipRemoteCtrlReqAcceptReqBO.setCompulActFlg(Integer.parseInt(req.getCompulActFlag())); // 強制実行フラグ
            generalEquipRemoteCtrlReqAcceptReqBO.setDivSbtFlg(Integer.parseInt(req.getDivSbtFlag())); // デバイス識別フラグ
            generalEquipRemoteCtrlReqAcceptReqBO.setSessionId(req.getSessionId()); // セッションＩＤ
            generalEquipRemoteCtrlReqAcceptReqBO.setGamenId(req.getFrameId()); // 画面ＩＤ

            //CWK2-0007FC 修正開始
//            // 遠隔制御事前チェック格納クラス生成
//            RemoteCtrlBeforeBO remoteCtrlBeforeBO = new RemoteCtrlBeforeBO();
//            remoteCtrlBeforeBO.setYoukyukId(generalEquipRemoteCtrlReqAcceptReqBO.getYoukyukId());
//
//            // 遠隔制御事前チェック
//            RemoteCtrlBeforeDAO remoteCtrlBeforeDAO = new RemoteCtrlBeforeDAO(userId);
//            List remoteCtrlBeforeList = (List) remoteCtrlBeforeDAO.select(conn,
//                            remoteCtrlBeforeBO);
//            if (remoteCtrlBeforeList.size() > 0) {
//                if (remoteCtrlBeforeList.contains(new BigDecimal(SikenFlgConstants.FLAG_ON))) {
//                    // 装置試験中フラグに試験中が含まれる場合
//                    // RMI応答電文のシステム異常編集
//                    reply.editAsFatalErrorMessage();
//                    throw new EscapeBusinessComponentException();
//                }
//            } else {
//                // 該当データ無しの場合
//                // エラー情報をクライアント応答電文へ格納
//                // RMI応答電文のシステム異常編集
//                reply.editAsFatalErrorMessage();
//                throw new EscapeBusinessComponentException();
//            }

            // 遠隔制御事前チェック（Simple）
            boolean checkResult = this.checkRemoteCtrlBefore(conn, sotiId);
            if (checkResult) {
                // チェック結果「true」の場合

                // エラー情報をクライアント応答電文へ格納
                // RMI応答電文のシステム異常編集
                reply.editAsFatalErrorMessage();
                throw new EscapeBusinessComponentException();
            }
            //CWK2-0007FC 修正終了

            // コンポーネントコンテキストへ一般設備遠隔制御要求電文をセット
            context.put(GeneralEquipRemoteCtrlReqAcceptReqBO.PARAM_KEY,
                            generalEquipRemoteCtrlReqAcceptReqBO);

            // ログ出力
            if (MHH.isDebug()) {
                MHH.debug("***** 一般設備遠隔制御要求受付要求電文 *****");
                MHH.debug(generalEquipRemoteCtrlReqAcceptReqBO.toString());
            }

            // 一般設備遠隔制御(外部接続)機能 一般設備遠隔制御要求受付処理実行
            GeneralEquipRemoteCtrlReqAcceptBC generalEquipRemoteCtrlReqAcceptBC = new GeneralEquipRemoteCtrlReqAcceptBC(
                            context);
            generalEquipRemoteCtrlReqAcceptBC.action();

            // コンポーネントコンテキストから一般設備遠隔制御(外部接続)機能差出応答電文を抽出
            GeneralEquipRemoteCtrlReqAcceptReplyBO generalEquipRemoteCtrlReqAcceptReplyBO =
                (GeneralEquipRemoteCtrlReqAcceptReplyBO) context.get(GeneralEquipRemoteCtrlReqAcceptReplyBO.PARAM_KEY);

            // ログ出力
            if (MHH.isDebug()) {
                MHH.debug("***** 一般設備遠隔制御要求受付応答電文 *****");
                MHH.debug(generalEquipRemoteCtrlReqAcceptReplyBO.toString());
            }

            String status = generalEquipRemoteCtrlReqAcceptReplyBO.getStatus();
            if (status.equals(GeneralEquipRemoteCtrlReqAcceptReplyBO.STATUS_NORMAL)) {
                // 結果ステータスが正常の場合

                // RMI応答電文へ遠隔制御設定ＩＤをセット
                reply.setEnkseId(GeneralEquipRemoteCtrlMainteSupportBT.longToString(
                                generalEquipRemoteCtrlReqAcceptReplyBO.getEnkseId()));
                // コンポーネントコンテキストにRMI応答電文をセット
                context.put(IRmiMessage.RESPONSE_MESSAGE_KEY, reply);
            } else if (status.equals(GeneralEquipRemoteCtrlReqAcceptReplyBO.STATUS_COMPULACT)) {
                // 結果ステータスが強制実行の場合

                // 状態区分の取得
                int statusKbn = generalEquipRemoteCtrlReqAcceptReplyBO.getStatusKbn();
                // RMI応答電文の異常編集
                reply.setStat(ResDoGeneralEquipRemoteCtrl.STAT_ERROR); // ステータス
                reply.setErrorNaiyo(Integer.toString(statusKbn)); // エラー内容
                // コンポーネントコンテキストにRMI応答電文をセット
                context.put(IRmiMessage.RESPONSE_MESSAGE_KEY, reply);
                throw new EscapeBusinessComponentException();
            }
            // ログ出力
            if (MHH.isDebug()) {
                MHH.debug("***** " + FUNCTION_NAME + "(END) *****");
            }
        } catch (SQLException e) {
            // ログ出力
            if (MHH.isDebug()) {
                MHH.debug("***** " + FUNCTION_NAME + "(ERROR) *****");
            }
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (EscapeBusinessComponentException e) {
            reply = (ResDoGeneralEquipRemoteCtrl) context.get(IRmiMessage.RESPONSE_MESSAGE_KEY);
            if (!(ResDoGeneralEquipRemoteCtrl.STAT_ERROR).equals(reply.getStat())) {
                // RMI応答電文のシステム異常編集
                reply.editAsFatalErrorMessage();
                // コンポーネントコンテキストにRMI応答電文をセット
                context.put(IRmiMessage.RESPONSE_MESSAGE_KEY, reply);
            }
            // ログ出力
            if (MHH.isDebug()) {
                MHH.debug("***** " + FUNCTION_NAME + "(ERROR) *****");
            }
            throw e;
        }
    }


    /**
     * <p>[概 要] 遠隔制御事前チェック処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0007FC 故障対応により追加。</p>
     * @param conn DBコネクション
     * @param sotiId  監視装置ID
     * @return チェック結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private boolean checkRemoteCtrlBefore(DBConnection conn, String sotiId) throws SQLException {

        WhereClause where = new WhereClause();
        where.stringColumn("A_SOTI_ID").equal(sotiId);
        where.intColumn("A_KEIHO_SIBT_CD").equal(KeihoSibtCdConstants.CHANGE_GROUND);
        where.intColumn("A_KEIHOUSBT_CD").equal(KeihouSbtCdConstants.DT);
        HintClause hint = new HintClause();
        hint.setComment(HINT_SEL);
        int count = SimpleSQLExecuter.selectCount(conn, "E_KEIHO", where, hint);

        return count > 0;
    }


    /**
     * <p>[概 要] 保守支援Web接続項目を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param youkyukId 要求管理ＩＤ
     * @return 保守支援Web接続項目
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private Iterator getHwebConnItem(DBConnection conn, long youkyukId)
                    throws SQLException {

        // 各Clauseの生成
        SelectClause selClause = new SelectClause();
        WhereClause where = new WhereClause();
        HintClause hintClauseSel = new HintClause();
        // ヒント句設定
        hintClauseSel.setComment(HINT_SEL);
        // 項目
        selClause.column("A_SOTI_ID");
        // 検索条件
        where.longColumn("A_YOUKYUK_ID").equal(youkyukId);
        where.intColumn("A_YOUKYU_SBT").equal(YoukyuSbtConstants.REMOTE_CONTROL);
        // 処理実行
        Iterator it = SimpleSQLExecuter.select(conn, "E_REQUEST", selClause, where,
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
 * $Log: GeneralEquipRemoteCtrlReqMainteSupportBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

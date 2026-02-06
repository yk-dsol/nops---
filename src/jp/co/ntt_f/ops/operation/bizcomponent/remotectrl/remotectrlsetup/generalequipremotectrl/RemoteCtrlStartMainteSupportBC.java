package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.generalequipremotectrl;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.rmi.AbstractRmiRequestMessage;
import jp.co.ntt_f.ops.base.message.rmi.IRmiMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ContlKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.DivSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.HWebFlgConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.remotectrlsetupoutsdconnect.RemoteCtrlSetupStartReplyBO;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.remotectrlsetupoutsdconnect.RemoteCtrlSetupStartReqBO;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.remotectrlsetupoutsdconnect.RemoteCtrlStartReqBC;
import jp.co.ntt_f.ops.operation.rmi.remotoctrl.ReqDoGeneralEquipRemoteCtrl;
import jp.co.ntt_f.ops.operation.rmi.remotoctrl.ReqStartRemoteCtrl;
import jp.co.ntt_f.ops.operation.rmi.remotoctrl.ResDoGeneralEquipRemoteCtrl;
import jp.co.ntt_f.ops.operation.rmi.remotoctrl.ResStartRemoteCtrl;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 遠隔制御開始要求（保守支援Webシステム）処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public final class RemoteCtrlStartMainteSupportBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemoteCtrlStartMainteSupportBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "遠隔制御開始（保守支援Webシステム）処理";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment("RemoteCtrlStartMainteSupportBC");

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(RemoteCtrlStartMainteSupportBC.class);


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public RemoteCtrlStartMainteSupportBC(BusinessComponentContext context) {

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

        // RMI要求電文の取得
        AbstractRmiRequestMessage req = (AbstractRmiRequestMessage) context.get(IRmiMessage.REQUEST_MESSAGE_KEY);

        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("***** " + FUNCTION_NAME + "(START) ***** [" + req.toString() + "]");
        }

        if (req instanceof ReqStartRemoteCtrl) {
            // 遠隔制御開始要求の場合

            // 遠隔制御開始要求の遠隔制御開始要求処理
            this.startRemoteCtrlRemoteCtrlStart(context);

        } else if (req instanceof ReqDoGeneralEquipRemoteCtrl) {
            // 一般設備遠隔制御要求の場合

            // 一般設備遠隔制御要求の遠隔制御開始要求処理
            this.doGeneralEquipRemoteCtrlRemoteCtrlStart(context);
        }
    }


    /**
     * <p>[概 要] 遠隔制御開始要求の遠隔制御開始要求処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void startRemoteCtrlRemoteCtrlStart(BusinessComponentContext context) throws BusinessComponentException,
                    EscapeBusinessComponentException {

        // 遠隔制御開始要求電文の取得
        ReqStartRemoteCtrl req = (ReqStartRemoteCtrl) context.get(IRmiMessage.REQUEST_MESSAGE_KEY);
        // 遠隔制御開始応答電文の取得
        ResStartRemoteCtrl reply = (ResStartRemoteCtrl) context.get(IRmiMessage.RESPONSE_MESSAGE_KEY);

        try {

            // 遠隔制御開始要求電文を生成
            RemoteCtrlSetupStartReqBO remoteCtrlSetupStartReqBO = new RemoteCtrlSetupStartReqBO();
            remoteCtrlSetupStartReqBO.setSenderFunctionName(FUNCTION_NAME); // 送信元機能名(共通)
            remoteCtrlSetupStartReqBO.setSenderIpAddress(req.getIpAddress()); // ＩＰアドレス(共通)
            remoteCtrlSetupStartReqBO.setOpcSbtCd(Integer.parseInt(req.getOpcSbtCd())); // 東西OPC識別ＣＤ(共通)
            remoteCtrlSetupStartReqBO.setUserId(req.getUserId()); // ユーザＩＤ(共通)
            remoteCtrlSetupStartReqBO.setPersonalUserId(req.getUserId()); // 個人ユーザＩＤ(共通)
            remoteCtrlSetupStartReqBO.setPersonalUserName(req.getUserName()); // ユーザ名称(共通)
            remoteCtrlSetupStartReqBO.setCompanyNm(req.getCompanyNm()); // ユーザ所属会社名(共通)
            remoteCtrlSetupStartReqBO.setBusyoNm(req.getBusyoNm()); // ユーザ所属部署名(共通)
            remoteCtrlSetupStartReqBO.setJissiKaiNm(req.getCompanyNm()); // 実施者所属会社名称
            remoteCtrlSetupStartReqBO.setJissiBunmNm(req.getBusyoNm()); // 実施者所属部署名称
            remoteCtrlSetupStartReqBO.setJissiNm(req.getUserName()); // 実施者名
            remoteCtrlSetupStartReqBO.setJissiId(req.getUserId()); // 実施者ＩＤ
            remoteCtrlSetupStartReqBO.setHWebFlg(HWebFlgConstants.FLAG_ON); // 保守Web識別フラグ
            remoteCtrlSetupStartReqBO.setSotiId(req.getSotiId()); // 監視装置ＩＤ
            remoteCtrlSetupStartReqBO.setContlKbn(ContlKbnCdConstants.INITIAL_VALUE); // 制御区分
            remoteCtrlSetupStartReqBO.setSeigyoRelayNo(
                            RemoteCtrlSetupStartReqBO.SEIGYORELAYNO_IINITIAL_VALUE); // 制御・リレー番号(初期値)
            remoteCtrlSetupStartReqBO.setSeigyoKomoku(
                            RemoteCtrlSetupStartReqBO.SEIGYOKOMOKU_IINITIAL_VALUE); // 遠隔制御項目(初期値)
            remoteCtrlSetupStartReqBO.setDivSbtFlg(DivSbtFlgConstants.INITIAL_VALUE); // デバイス識別フラグ
            remoteCtrlSetupStartReqBO.setSessionId(req.getSessionId()); // セッションＩＤ
            remoteCtrlSetupStartReqBO.setGamenId(req.getFrameId()); // 画面ＩＤ
            // コンポーネントコンテキストへ遠隔制御開始要求電文をセット
            context.put(RemoteCtrlSetupStartReqBO.PARAM_KEY, remoteCtrlSetupStartReqBO);

            // ログ出力
            if (MHH.isDebug()) {
                MHH.debug("***** 遠隔制御設定開始要求電文 ***** [" + remoteCtrlSetupStartReqBO.toString() + "]");
            }

            // 遠隔制御設定(外部接続)機能 遠隔制御開始要求処理実行
            RemoteCtrlStartReqBC remoteCtrlStartReqBC = new RemoteCtrlStartReqBC(context);
            remoteCtrlStartReqBC.action();

            // コンポーネントコンテキストから遠隔制御設定(外部接続)機能差出応答電文を抽出
            RemoteCtrlSetupStartReplyBO remoteCtrlSetupStartReplyBO =
                (RemoteCtrlSetupStartReplyBO) context.get(RemoteCtrlSetupStartReplyBO.PARAM_KEY);

            // ログ出力
            if (MHH.isDebug()) {
                MHH.debug("***** 遠隔制御設定開始応答電文 ***** [" + remoteCtrlSetupStartReplyBO.toString() + "]");
            }

            String status = remoteCtrlSetupStartReplyBO.getStatus();
            int statusKbn = remoteCtrlSetupStartReplyBO.getStatusKbn();
            if (status.equals(RemoteCtrlSetupStartReplyBO.STATUS_NORMAL)) {
                // 処理ステータスが正常の場合

                reply.setYoukyukId(RemoteCtrlStartMainteSupportBT.longToString(
                                remoteCtrlSetupStartReplyBO.getYoukyukId())); // 要求管理ＩＤ
                reply.setEnkseId(RemoteCtrlStartMainteSupportBT.longToString(
                                remoteCtrlSetupStartReplyBO.getEnkseId())); // 遠隔制御設定ＩＤ
                // コンポーネントコンテキストにRMI応答電文をセット
                context.put(IRmiMessage.RESPONSE_MESSAGE_KEY, reply);

            } else if (status.equals(RemoteCtrlSetupStartReplyBO.STATUS_ERROR)) {
                // 処理ステータスが異常の場合

                // エラー情報をRMI応答電文へ格納
                reply.setStat(ResStartRemoteCtrl.STAT_ERROR);
                reply.setErrorNaiyo(Integer.toString(statusKbn));
                // コンポーネントコンテキストにRMI応答電文をセット
                context.put(IRmiMessage.RESPONSE_MESSAGE_KEY, reply);
                throw new EscapeBusinessComponentException();
            }
            // ログ出力
            if (MHH.isDebug()) {
                MHH.debug("***** " + FUNCTION_NAME + "(END) ***** [" + reply.toString() + "]");
            }
        } catch (EscapeBusinessComponentException e) {

            if (!(ResStartRemoteCtrl.STAT_ERROR).equals(reply.getStat())) {
                // RMI応答電文のシステム異常編集
                reply.editAsFatalErrorMessage();
                // コンポーネントコンテキストにRMI応答電文をセット
                context.put(IRmiMessage.RESPONSE_MESSAGE_KEY, reply);
            }
            // ログ出力
            if (MHH.isDebug()) {
                MHH.debug("***** " + FUNCTION_NAME + "(ERROR) ***** [" + reply.toString() + "]");
            }
            throw e;
        }
    }


    /**
     * <p>[概 要] 一般設備遠隔制御要求の遠隔制御開始要求処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void doGeneralEquipRemoteCtrlRemoteCtrlStart(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        // コネクションの取得
        DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

        // 遠隔制御開始要求電文の取得
        ReqDoGeneralEquipRemoteCtrl req = (ReqDoGeneralEquipRemoteCtrl) context.get(IRmiMessage.REQUEST_MESSAGE_KEY);
        // 遠隔制御開始応答電文の取得
        ResDoGeneralEquipRemoteCtrl reply = (ResDoGeneralEquipRemoteCtrl) context.get(IRmiMessage.RESPONSE_MESSAGE_KEY);

        String userId = req.getUserId(); // ユーザＩＤ
        long youkyukId = Long.parseLong(req.getYoukyukId()); // 要求管理ＩＤ

        try {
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

            // 遠隔制御設定の存在チェック条件格納オブジェクトを生成
            RemoteCtrlExistCheckBO remoteCtrlExistCheckBO = new RemoteCtrlExistCheckBO();
            remoteCtrlExistCheckBO.setSotiId(sotiId);
            // 遠隔制御設定の存在チェック実行
            RemoteCtrlExistCheckDAO remoteCtrlExistCheckDAO = new RemoteCtrlExistCheckDAO(userId);
            List remoteCtrlExistCheckList = (List) remoteCtrlExistCheckDAO.select(conn, remoteCtrlExistCheckBO);
            int count = ((BigDecimal) remoteCtrlExistCheckList.get(0)).intValue();

            if (count == 0) {
                // ０件の場合
                // 遠隔制御開始要求電文を生成
                RemoteCtrlSetupStartReqBO remoteCtrlSetupStartReqBO = new RemoteCtrlSetupStartReqBO();
                remoteCtrlSetupStartReqBO.setSenderFunctionName(FUNCTION_NAME); // 送信元機能名(共通)
                remoteCtrlSetupStartReqBO.setSenderIpAddress(req.getIpAddress()); // ＩＰアドレス(共通)
                remoteCtrlSetupStartReqBO.setOpcSbtCd(Integer.parseInt(req.getOpcSbtCd())); // 東西OPC識別ＣＤ(共通)
                remoteCtrlSetupStartReqBO.setUserId(userId); // ユーザＩＤ(共通)
                remoteCtrlSetupStartReqBO.setPersonalUserName(req.getUserName()); // ユーザ名称(共通)
                remoteCtrlSetupStartReqBO.setCompanyNm(req.getCompanyNm()); // ユーザ所属会社名(共通)
                remoteCtrlSetupStartReqBO.setBusyoNm(req.getFrameId()); // ユーザ所属部署名(共通)
                remoteCtrlSetupStartReqBO.setJissiKaiNm(req.getCompanyNm()); // 実施者所属会社名称
                remoteCtrlSetupStartReqBO.setJissiBunmNm(req.getBusyoNm()); // 実施者所属部署名称
                remoteCtrlSetupStartReqBO.setJissiNm(req.getUserName()); // 実施者名
                remoteCtrlSetupStartReqBO.setJissiId(userId); // 実施者ＩＤ
                remoteCtrlSetupStartReqBO.setHWebFlg(HWebFlgConstants.FLAG_ON); // 保守Web識別フラグ
                remoteCtrlSetupStartReqBO.setSotiId(sotiId); // 監視装置ＩＤ
                remoteCtrlSetupStartReqBO.setContlKbn(ContlKbnCdConstants.INITIAL_VALUE); // 制御区分
                remoteCtrlSetupStartReqBO.setSeigyoRelayNo(
                                RemoteCtrlSetupStartReqBO.SEIGYORELAYNO_IINITIAL_VALUE); // 制御・リレー番号(初期値)
                remoteCtrlSetupStartReqBO.setSeigyoKomoku(
                                RemoteCtrlSetupStartReqBO.SEIGYOKOMOKU_IINITIAL_VALUE); // 遠隔制御項目(初期値)
                remoteCtrlSetupStartReqBO.setDivSbtFlg(DivSbtFlgConstants.INITIAL_VALUE); // デバイス識別フラグ
                remoteCtrlSetupStartReqBO.setSessionId(req.getSessionId()); // セッションＩＤ
                remoteCtrlSetupStartReqBO.setGamenId(req.getFrameId()); // 画面ＩＤ
                remoteCtrlSetupStartReqBO.setYoukyukId(youkyukId); // 要求管理ＩＤ
                // コンポーネントコンテキストへ遠隔制御開始要求電文をセット
                context.put(RemoteCtrlSetupStartReqBO.PARAM_KEY, remoteCtrlSetupStartReqBO);

                // ログ出力
                if (MHH.isDebug()) {
                    MHH.debug("***** 遠隔制御設定開始要求電文 ***** [" + remoteCtrlSetupStartReqBO.toString() + "]");
                }

                // 遠隔制御設定(外部接続)機能 遠隔制御開始要求処理実行
                RemoteCtrlStartReqBC remoteCtrlStartReqBC = new RemoteCtrlStartReqBC(context);
                remoteCtrlStartReqBC.action();

                // コンポーネントコンテキストから遠隔制御設定(外部接続)機能差出応答電文を抽出
                RemoteCtrlSetupStartReplyBO remoteCtrlSetupStartReplyBO =
                    (RemoteCtrlSetupStartReplyBO) context.get(RemoteCtrlSetupStartReplyBO.PARAM_KEY);

                // ログ出力
                if (MHH.isDebug()) {
                    MHH.debug("***** 遠隔制御設定開始応答電文 ***** [" + remoteCtrlSetupStartReplyBO.toString() + "]");
                }

                String status = remoteCtrlSetupStartReplyBO.getStatus();
                int statusKbn = remoteCtrlSetupStartReplyBO.getStatusKbn();
                if (status.equals(RemoteCtrlSetupStartReplyBO.STATUS_NORMAL)) {
                    // 処理ステータスが正常の場合

                    reply.setEnkseId(RemoteCtrlStartMainteSupportBT.longToString(
                                    remoteCtrlSetupStartReplyBO.getEnkseId())); // 遠隔制御設定ＩＤ
                    // コンポーネントコンテキストにRMI応答電文をセット
                    context.put(IRmiMessage.RESPONSE_MESSAGE_KEY, reply);

                } else if (status.equals(RemoteCtrlSetupStartReplyBO.STATUS_ERROR)) {
                    // 処理ステータスが異常の場合

                    // エラー情報をRMI応答電文へ格納
                    reply.setStat(ResStartRemoteCtrl.STAT_ERROR);
                    reply.setErrorNaiyo(Integer.toString(statusKbn));
                    // コンポーネントコンテキストにRMI応答電文をセット
                    context.put(IRmiMessage.RESPONSE_MESSAGE_KEY, reply);
                    throw new EscapeBusinessComponentException();
                }
            }

            // ログ出力
            if (MHH.isDebug()) {
                MHH.debug("***** " + FUNCTION_NAME + "(END) ***** [" + reply.toString() + "]");
            }
        } catch (SQLException e) {

            throw new BusinessComponentException(e.getMessage(), e);
        } catch (EscapeBusinessComponentException e) {

            if (!(ResDoGeneralEquipRemoteCtrl.STAT_ERROR).equals(reply.getStat())) {
                // RMI応答電文のシステム異常編集
                reply.editAsFatalErrorMessage();
                // コンポーネントコンテキストにRMI応答電文をセット
                context.put(IRmiMessage.RESPONSE_MESSAGE_KEY, reply);
            }
            // ログ出力
            if (MHH.isDebug()) {
                MHH.debug("***** " + FUNCTION_NAME + "(ERROR) ***** [" + reply.toString() + "]");
            }
            throw e;
        }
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
    private Iterator getHwebConnItem(DBConnection conn, long youkyukId) throws SQLException {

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
        Iterator it = SimpleSQLExecuter.select(conn, "E_REQUEST", selClause, where, hintClauseSel).iterator();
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
 * $Log: RemoteCtrlStartMainteSupportBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

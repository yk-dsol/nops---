package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.generalequipremotectrl;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.rmi.AbstractRmiRequestMessage;
import jp.co.ntt_f.ops.base.message.rmi.AbstractRmiResponseMessage;
import jp.co.ntt_f.ops.base.message.rmi.IRmiMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.SotiIfCdConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
//III-V1-5-1 削除行
//import jp.co.ntt_f.ops.common.util.db.OpcStateManager;
//III-V1-5-1 追加行
import jp.co.ntt_f.ops.common.util.db.OperatingSiteStateManager;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.rmi.remotoctrl.ReqDoGeneralEquipRemoteCtrl;
import jp.co.ntt_f.ops.operation.rmi.remotoctrl.ReqEndRemoteCtrl;
import jp.co.ntt_f.ops.operation.rmi.remotoctrl.ReqStartRemoteCtrl;
import jp.co.ntt_f.ops.operation.rmi.remotoctrl.ResStartRemoteCtrl;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 保守支援電文確認処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8</p>
 * <p>[履 歴] 2006/08/17 CWK2-0034 FC2 対応。<br>
 *            2017/05/15 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.4 $</p>
 * @author 伊藤 正顕
 * @author 2006/08/17 野崎 啓史 CWK2-0034 FC2 故障対応
 * @author 2017/05/15 李 恵真 III-V1-5-1 変更
 */
final class MainteSupportMsgConfirmBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MainteSupportMsgConfirmBC.java,v 1.4 2017/05/24 05:37:02 h-lee Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "保守支援電文確認処理";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment("MainteSupportMsgConfirmBC");

    /**
     * WHERE句格納オブジェクトです。
     */
    private WhereClause where = new WhereClause();

    /**
     * HINT句格納オブジェクトです。
     */
    private HintClause hintClauseSel = new HintClause();

    /**
     * RMI応答電文です。
     */
    private AbstractRmiResponseMessage reply = null;

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(MainteSupportMsgConfirmBC.class);


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    MainteSupportMsgConfirmBC(BusinessComponentContext context) {

        super(context);
    }


    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 入力電文内容チェックを行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("▼▼保守支援電文確認処理 開始▼▼");
        }
        // RMI要求電文の取得
        AbstractRmiRequestMessage message = (AbstractRmiRequestMessage) context.get(IRmiMessage.REQUEST_MESSAGE_KEY);
        // RMI応答電文の取得
        reply = (AbstractRmiResponseMessage) context.get(IRmiMessage.RESPONSE_MESSAGE_KEY);

        try {
            // コネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // ヒント句設定
            hintClauseSel.setComment(HINT_SEL);

            if (message instanceof ReqStartRemoteCtrl) {
                // 遠隔制御開始要求電文の場合
                ReqStartRemoteCtrl req = (ReqStartRemoteCtrl) message;

                // ユーザＩＤ
                String userId = req.getUserId();

                // III-V1-5-1 変更開始
                //// 激甚状態チェック
                //String opcSbtCd = req.getOpcSbtCd();
                //opcSbtCdCheck(conn, userId, opcSbtCd);
                // 運用状態チェック
                opcSbtCdCheck(conn, userId);
                // III-V1-5-1 変更終了

                // 監視装置ＩＤチェック
                String sotiId = req.getSotiId();
                sotiIdCheck(conn, userId, sotiId);

                // 情報取得フラグチェック
                String infoGetFlag = req.getInfoGetFlag();
                infoGetFlagCheck(userId, infoGetFlag);

            } else if (message instanceof ReqDoGeneralEquipRemoteCtrl) {
                // 一般設備遠隔制御要求電文の場合
                ReqDoGeneralEquipRemoteCtrl req = (ReqDoGeneralEquipRemoteCtrl) message;

                // ユーザＩＤ
                String userId = req.getUserId();

                // III-V1-5-1 変更開始
                //// 激甚状態チェック
                //String opcSbtCd = req.getOpcSbtCd();
                //opcSbtCdCheck(conn, userId, opcSbtCd);
                // 運用状態チェック
                opcSbtCdCheck(conn, userId);
                // III-V1-5-1 変更終了

                // 要求管理ＩＤチェック
                String youkyukId = req.getYoukyukId();
                youkyukIdCheck(conn, userId, youkyukId);

                // ＲＥ／装置識別フラグチェック
                String reConctFlag = req.getReConctFlag();
                reConctFlagCheck(userId, reConctFlag);

                // 遠隔制御項目番号チェック
                String seigyoKomoku = req.getSeigyoKomoku();
                seigyoKomokuCheck(userId, seigyoKomoku);

                // 強制フラグチェック
                String compulActFlag = req.getCompulActFlag();
                compulActFlagCheck(userId, compulActFlag);

                // デバイスフラグチェック
                String divSbtFlag = req.getDivSbtFlag();
                divSbtFlagCheck(userId, divSbtFlag);

                // [ＲＥ／装置識別フラグ + 遠隔制御項目番号]チェック
                reConctFlagSeigyoKomokuCheck(conn, userId, reConctFlag, youkyukId,
                                seigyoKomoku);

            } else if (message instanceof ReqEndRemoteCtrl) {
                // 遠隔制御終了要求電文の場合
                ReqEndRemoteCtrl req = (ReqEndRemoteCtrl) message;

                // ユーザＩＤ
                String userId = req.getUserId();

                // III-V1-5-1 変更開始
                //// 激甚状態チェック
                //String opcSbtCd = req.getOpcSbtCd();
                //opcSbtCdCheck(conn, userId, opcSbtCd);
                // 運用状態チェック
                opcSbtCdCheck(conn, userId);
                // III-V1-5-1 変更終了

                // 要求管理ＩＤチェック
                String youkyukId = req.getYoukyukId();
                youkyukIdCheck(userId, youkyukId);

                // 遠隔制御設定ＩＤチェック
                String enkseId = req.getEnkseId();
                enkseIdCheck(userId, enkseId);

                // [要求管理ＩＤ + 遠隔制御設定ＩＤ]チェック
                youkyukIdsotiIdCheck(conn, userId, youkyukId, enkseId);

            } else {
                if (!(message instanceof ReqEndRemoteCtrl)) {
                    GeneralEquipRemoteCtrlLogUtil.writeErrorLog(FUNCTION_NAME,
                                    message.getUserId(),
                                    GeneralEquipRemoteCtrlLogUtil.MESSAGE_ERROR);
                    throw new EscapeBusinessComponentException();
                }
            }
            if (MHH.isDebug()) {
                MHH.debug("▲▲保守支援電文確認処理 終了▲▲");
            }
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (EscapeBusinessComponentException e) {

            // RMI応答電文をコンポーネントコンテキストに格納
            context.put(IRmiMessage.RESPONSE_MESSAGE_KEY, reply);
            throw e;
        }
    }

// III-V1-5-1 変更開始
//    /**
//     * <p>[概 要] 東西ＯＰＣ識別ＣＤの入力チェックを行います。</p>
//     * <p>[詳 細] ①激甚状態チェック を行います。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param conn ＤＢコネクション
//     * @param userId ユーザＩＤ
//     * @param opcSbtCd 東西ＯＰＣ識別ＣＤ
//     * @throws SQLException データベースアクセスエラーが発生した場合
//     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
//     */
//    private void opcSbtCdCheck(DBConnection conn, String userId, String opcSbtCd)
//                    throws SQLException, EscapeBusinessComponentException {
//
//        // 激甚状態を取得
//        int gekijin = OpcStateManager.getGekijinFlg(conn, Integer.parseInt(opcSbtCd));
//        if ((gekijin == GekijinFlgConstants.CHANGE_DELIVERY)
//                || (gekijin == GekijinFlgConstants.RETURN_RECEIPT)) {
//            // 激甚状態が「切り替え・引渡し中」もしくは、「切り戻し・引き取り中」の場合
//
//            // システム異常情報をRMI応答電文へ格納
//            reply.editAsFatalErrorMessage();
//
//            // エラーログ出力
//            // CWK2-0034FC2 修正開始
//            //GeneralEquipRemoteCtrlLogUtil.writeErrorLog(FUNCTION_NAME, userId,
//            //                GeneralEquipRemoteCtrlLogUtil.GEKIJIN_ERROR);
//            GeneralEquipRemoteCtrlLogUtil.writeInfoLog(FUNCTION_NAME, userId,
//                            GeneralEquipRemoteCtrlLogUtil.GEKIJIN_ERROR);
//            // CWK2-0034FC2 修正終了
//            throw new EscapeBusinessComponentException();
//        }
//    }


    /**
     * <p>[概 要] 東西ＯＰＣ識別ＣＤの入力チェックを行います。</p>
     * <p>[詳 細] ①運用状態チェック を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param userId ユーザＩＤ
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @throws EscapeBusinessComponentException 自サーバが運用中サイトサーバではない場合
     */
    private void opcSbtCdCheck(DBConnection conn, String userId)
            throws SQLException, EscapeBusinessComponentException {

        // 運用中サイトチェック
        boolean isOperatingSite = OperatingSiteStateManager.isOperatingSite(conn);
        if(!isOperatingSite) {
            // 自サーバが運用中サイトサーバではない場合

            // システム異常情報をRMI応答電文へ格納
            reply.editAsFatalErrorMessage();

            GeneralEquipRemoteCtrlLogUtil.writeInfoLog(FUNCTION_NAME, userId,
                    GeneralEquipRemoteCtrlLogUtil.GEKIJIN_ERROR);

            throw new EscapeBusinessComponentException();

        }
    }
 // III-V1-5-1 変更終了


    /**
     * <p>[概 要] 監視装置ＩＤの入力チェックを行います。</p>
     * <p>[詳 細] ①必須チェック、②桁数チェック、③存在チェック を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param userId ユーザＩＤ
     * @param sotiId 監視装置ＩＤ
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void sotiIdCheck(DBConnection conn, String userId, String sotiId)
                    throws SQLException, EscapeBusinessComponentException {

        boolean errorFlg = false;
        if ((sotiId == null) || (sotiId.length() != 32)) {
            errorFlg = true;

            // システム異常情報をRMI応答電文へ格納
            reply.editAsFatalErrorMessage();
        } else {
            // 監視装置エンティティ存在チェック（Simple）
            // 検索条件
            where.clear();
            where.stringColumn("A_SOTI_ID").equal(sotiId);
            where.intColumn("A_SOTI_IF_CD").notEqual(SotiIfCdConstants.SNMP);
            where.intColumn("A_GENYOU_FLG").equal(GenyouFlgConstants.FLAG_ON);
            // 処理実行
            int sotiCount = SimpleSQLExecuter.selectCount(conn, "E_SOTI", where,
                            hintClauseSel);
            if (sotiCount == 0) {
                errorFlg = true;

                // エラー情報をRMI応答電文へ格納
                // ステータスに異常を設定
                ((ResStartRemoteCtrl) reply).setStat(ResStartRemoteCtrl.STAT_ERROR);
                // エラー内容に対象監視装置なしを設定
                ((ResStartRemoteCtrl) reply).setErrorNaiyo(ResStartRemoteCtrl.ERRORNAIYO_NO_TARGET);
            }
        }

        if (errorFlg) {
            GeneralEquipRemoteCtrlLogUtil.writeErrorLog(FUNCTION_NAME, userId,
                            GeneralEquipRemoteCtrlLogUtil.PARAMETER_SET_ERROR,
                            new String[] {"ResStartRemoteCtrl", "sotiId = " + sotiId});
            throw new EscapeBusinessComponentException();
        }
    }


    /**
     * <p>[概 要] 情報取得フラグの入力チェックを行います。</p>
     * <p>[詳 細] ①必須チェック、②範囲チェック を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     * @param infoGetFlag 情報取得フラグ
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void infoGetFlagCheck(String userId, String infoGetFlag)
                    throws EscapeBusinessComponentException {

        if (infoGetFlag == null
                        || !infoGetFlag.equals(ReqStartRemoteCtrl.INFOGETFLAG_REGULAR_INTERVALS_MEASUREMENT)) {
            GeneralEquipRemoteCtrlLogUtil.writeErrorLog(FUNCTION_NAME, userId,
                            GeneralEquipRemoteCtrlLogUtil.PARAMETER_SET_ERROR,
                            new String[] {"ResStartRemoteCtrl",
                                            "infoGetFlag = " + infoGetFlag});

            // システム異常情報をRMI応答電文へ格納
            reply.editAsFatalErrorMessage();
            throw new EscapeBusinessComponentException();
        }
    }


    /**
     * <p>[概 要] 要求管理ＩＤの入力チェックを行います。</p>
     * <p>[詳 細] ①必須チェック、②桁数チェック、③属性チェック ④存在チェック を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param userId ユーザＩＤ
     * @param youkyukId 要求管理ＩＤ
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void youkyukIdCheck(DBConnection conn, String userId, String youkyukId)
                    throws SQLException, EscapeBusinessComponentException {

        boolean errorFlg = false;
        try {
            if ((youkyukId == null) || (youkyukId.length() != 16)) {
                errorFlg = true;
            } else {
                // 要求管理エンティティ存在チェック（Simple）
                // 検索条件
                where.clear();
                where.longColumn("A_YOUKYUK_ID").equal(Long.parseLong(youkyukId));
                where.intColumn("A_YOUKYU_SBT").equal(YoukyuSbtConstants.REMOTE_CONTROL);
                // 処理実行
                int requestCount = SimpleSQLExecuter.selectCount(conn, "E_REQUEST",
                                where, hintClauseSel);
                if (requestCount == 0) {
                    errorFlg = true;
                }
            }
        } catch (NumberFormatException e) {
            errorFlg = true;
        }
        if (errorFlg) {
            GeneralEquipRemoteCtrlLogUtil.writeErrorLog(FUNCTION_NAME, userId,
                            GeneralEquipRemoteCtrlLogUtil.PARAMETER_SET_ERROR,
                            new String[] {"ResDoGeneralEquipRemoteCtrl",
                                            "youkyukId = " + youkyukId});

            // システム異常情報をRMI応答電文へ格納
            reply.editAsFatalErrorMessage();
            throw new EscapeBusinessComponentException();
        }
    }


    /**
     * <p>[概 要] ＲＥ／装置識別フラグの入力チェックを行います。</p>
     * <p>[詳 細] ①必須チェック、②範囲チェック を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     * @param reConctFlag ＲＥ／装置識別フラグ
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void reConctFlagCheck(String userId, String reConctFlag)
                    throws EscapeBusinessComponentException {

        if (reConctFlag == null
                        || (!reConctFlag.equals(ReqDoGeneralEquipRemoteCtrl.RECONCTFLAG_RELAY)
                                        && !reConctFlag.equals(ReqDoGeneralEquipRemoteCtrl.RECONCTFLAG_SERIAL))) {
            GeneralEquipRemoteCtrlLogUtil.writeErrorLog(FUNCTION_NAME, userId,
                            GeneralEquipRemoteCtrlLogUtil.PARAMETER_SET_ERROR,
                            new String[] {"ResDoGeneralEquipRemoteCtrl",
                                            "reConctFlag = " + reConctFlag});

            // システム異常情報をRMI応答電文へ格納
            reply.editAsFatalErrorMessage();
            throw new EscapeBusinessComponentException();
        }
    }


    /**
     * <p>[概 要] 遠隔制御項目番号の入力チェックを行います。</p>
     * <p>[詳 細] ①必須チェック、②桁数チェック ③属性チェック を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     * @param seigyoKomoku 遠隔制御項目番号
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void seigyoKomokuCheck(String userId, String seigyoKomoku)
                    throws EscapeBusinessComponentException {

        boolean errorFlg = false;
        try {
            if ((seigyoKomoku == null) || (seigyoKomoku.length() > 2)) {
                errorFlg = true;
            }
            Integer.parseInt(seigyoKomoku);
        } catch (NumberFormatException e) {
            errorFlg = true;
        }
        if (errorFlg) {
            GeneralEquipRemoteCtrlLogUtil.writeErrorLog(FUNCTION_NAME, userId,
                            GeneralEquipRemoteCtrlLogUtil.PARAMETER_SET_ERROR,
                            new String[] {"ResDoGeneralEquipRemoteCtrl",
                                            "seigyoKomoku = " + seigyoKomoku});

            // システム異常情報をRMI応答電文へ格納
            reply.editAsFatalErrorMessage();
            throw new EscapeBusinessComponentException();
        }
    }


    /**
     * <p>[概 要] 強制フラグの入力チェックを行います。</p>
     * <p>[詳 細] ①必須チェック、②範囲チェック を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     * @param compulActFlag 強制フラグ
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void compulActFlagCheck(String userId, String compulActFlag)
                    throws EscapeBusinessComponentException {

        if (compulActFlag == null
                        || !(compulActFlag.equals(ReqDoGeneralEquipRemoteCtrl.COMPULACTFLAG_NORMAL)
                          || compulActFlag.equals(ReqDoGeneralEquipRemoteCtrl.COMPULACTFLAG_COMPUL))) {
            GeneralEquipRemoteCtrlLogUtil.writeErrorLog(FUNCTION_NAME, userId,
                            GeneralEquipRemoteCtrlLogUtil.PARAMETER_SET_ERROR,
                            new String[] {"ResDoGeneralEquipRemoteCtrl",
                                            "compulActFlag = " + compulActFlag});

            // システム異常情報をRMI応答電文へ格納
            reply.editAsFatalErrorMessage();
            throw new EscapeBusinessComponentException();
        }
    }


    /**
     * <p>[概 要] デバイスフラグの入力チェックを行います。</p>
     * <p>[詳 細] ①必須チェック、②桁数チェック ③属性チェック を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     * @param divSbtFlag デバイスフラグ
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void divSbtFlagCheck(String userId, String divSbtFlag)
                    throws EscapeBusinessComponentException {

        boolean errorFlg = false;
        try {
            if ((divSbtFlag == null) || (divSbtFlag.length() != 1)) {
                errorFlg = true;
            }
            Integer.parseInt(divSbtFlag);
        } catch (NumberFormatException e) {
            errorFlg = true;
        }
        if (errorFlg) {
            GeneralEquipRemoteCtrlLogUtil.writeErrorLog(FUNCTION_NAME, userId,
                            GeneralEquipRemoteCtrlLogUtil.PARAMETER_SET_ERROR,
                            new String[] {"ResDoGeneralEquipRemoteCtrl",
                                            "divSbtFlag = " + divSbtFlag});

            // システム異常情報をRMI応答電文へ格納
            reply.editAsFatalErrorMessage();
            throw new EscapeBusinessComponentException();
        }
    }


    /**
     * <p>[概 要] [ＲＥ／装置識別フラグ + 遠隔制御項目番号]の入力チェックを行います。</p>
     * <p>[詳 細] ①存在チェック を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param userId ユーザＩＤ
     * @param reConctFlag ＲＥ／装置識別フラグ
     * @param youkyukId 要求管理ＩＤ
     * @param seigyoKomoku 遠隔制御項目番号
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void reConctFlagSeigyoKomokuCheck(DBConnection conn, String userId,
                    String reConctFlag, String youkyukId, String seigyoKomoku)
                    throws SQLException, EscapeBusinessComponentException {

        // 遠隔制御項目番号の存在チェック
        SeigyoKomokuCheckBO seigyoKomokuCheckBO = new SeigyoKomokuCheckBO();
        seigyoKomokuCheckBO.setReConctFlag(reConctFlag);
        seigyoKomokuCheckBO.setYoukyukId(youkyukId);
        seigyoKomokuCheckBO.setSeigyoKomoku(seigyoKomoku);

        // 処理実行★DAO★
        SeigyoKomokuCheckDAO seigyoKomokuCheckDAO = new SeigyoKomokuCheckDAO(userId);
        List seigyoKomokuList = (List) seigyoKomokuCheckDAO.select(conn,
                        seigyoKomokuCheckBO);
        int seigyoKomokuCount = ((BigDecimal) seigyoKomokuList.get(0)).intValue();
        if (seigyoKomokuCount == 0) {
            GeneralEquipRemoteCtrlLogUtil.writeErrorLog(FUNCTION_NAME, userId,
                            GeneralEquipRemoteCtrlLogUtil.PARAMETER_SET_ERROR,
                            new String[] {
                                            "ResDoGeneralEquipRemoteCtrl",
                                            "reConctFlag = " + reConctFlag
                                                            + ", seigyoKomoku = "
                                                            + seigyoKomoku});

            // システム異常情報をRMI応答電文へ格納
            reply.editAsFatalErrorMessage();
            throw new EscapeBusinessComponentException();
        }
    }


    /**
     * <p>[概 要] 要求管理ＩＤの入力チェックを行います。</p>
     * <p>[詳 細] ①必須チェック、②桁数チェック ③属性チェック を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     * @param youkyukId 要求管理ＩＤ
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void youkyukIdCheck(String userId, String youkyukId)
                    throws EscapeBusinessComponentException {

        boolean errorFlg = false;
        try {
            if ((youkyukId == null) || (youkyukId.length() != 16)) {
                errorFlg = true;
            }
            Long.parseLong(youkyukId);
        } catch (NumberFormatException e) {
            errorFlg = true;
        }
        if (errorFlg) {
            GeneralEquipRemoteCtrlLogUtil.writeErrorLog(FUNCTION_NAME, userId,
                            GeneralEquipRemoteCtrlLogUtil.PARAMETER_SET_ERROR,
                            new String[] {"ReqEndRemoteCtrl", "youkyukId = " + youkyukId});

            // システム異常情報をRMI応答電文へ格納
            reply.editAsFatalErrorMessage();
            throw new EscapeBusinessComponentException();
        }
    }


    /**
     * <p>[概 要] 遠隔制御設定ＩＤの入力チェックを行います。</p>
     * <p>[詳 細] ①必須チェック、②桁数チェック ③属性チェック を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     * @param enkseId 遠隔制御設定ＩＤ
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void enkseIdCheck(String userId, String enkseId)
                    throws EscapeBusinessComponentException {

        boolean errorFlg = false;
        try {
            if ((enkseId == null) || (enkseId.length() != 16)) {
                errorFlg = true;
            }
            Long.parseLong(enkseId);
        } catch (NumberFormatException e) {
            errorFlg = true;
        }
        if (errorFlg) {
            GeneralEquipRemoteCtrlLogUtil.writeErrorLog(FUNCTION_NAME, userId,
                            GeneralEquipRemoteCtrlLogUtil.PARAMETER_SET_ERROR,
                            new String[] {"ReqEndRemoteCtrl", "enkseId = " + enkseId});

            // システム異常情報をRMI応答電文へ格納
            reply.editAsFatalErrorMessage();
            throw new EscapeBusinessComponentException();
        }
    }


    /**
     * <p>[概 要] [要求管理ＩＤ + 遠隔制御設定ＩＤ]の入力チェックを行います。</p>
     * <p>[詳 細] ①存在チェック を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param userId ユーザＩＤ
     * @param youkyukId 要求管理ＩＤ
     * @param enkseId 遠隔制御設定ＩＤ
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void youkyukIdsotiIdCheck(DBConnection conn, String userId, String youkyukId,
                    String enkseId) throws SQLException, EscapeBusinessComponentException {

        // 要求管理エンティティ存在チェック（Simple）
        // 検索条件
        where.clear();
        where.longColumn("A_YOUKYUK_ID").equal(Long.parseLong(youkyukId));
        where.longColumn("A_ENKSE_ID").equal(Long.parseLong(enkseId));
        where.intColumn("A_YOUKYU_SBT").equal(YoukyuSbtConstants.REMOTE_CONTROL);
        // 処理実行
        int requestCount = SimpleSQLExecuter.selectCount(conn, "E_REQUEST", where,
                        hintClauseSel);
        if (requestCount == 0) {
            GeneralEquipRemoteCtrlLogUtil.writeErrorLog(FUNCTION_NAME, userId,
                            GeneralEquipRemoteCtrlLogUtil.PARAMETER_SET_ERROR,
                            new String[] {
                                            "ReqEndRemoteCtrl",
                                            "youkyukId = " + youkyukId + ", enkseId = "
                                                            + enkseId});

            // システム異常情報をRMI応答電文へ格納
            reply.editAsFatalErrorMessage();
            throw new EscapeBusinessComponentException();
        }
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
 * $Log: MainteSupportMsgConfirmBC.java,v $
 * Revision 1.4  2017/05/24 05:37:02  h-lee
 * III-V1-5-1 変更CDレビュー反映（1.JavaDocのインデント修正)
 *
 */

package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.generalequipremotectrl;

//CWK2-0007FC 削除開始
//import java.math.BigDecimal;
//CWK2-0007FC 削除終了
import java.sql.SQLException;
//CWK2-0007FC 削除開始
//import java.util.List;
//CWK2-0007FC 削除終了
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
//CWK2-0007FC 追加開始
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
//CWK2-0007FC 追加終了
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.DivSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.HWebFlgConstants;
//CWK2-0007FC 追加開始
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
//CWK2-0007FC 追加終了
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.SikenFlgConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.AbstractGeneralEquipRemoteCtrlReqMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.GeneralEquipRemoteCtrlDialogMsgSetter;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.IReplyGeneralEquipRemoteCtrlParamBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.IReqGeneralEquipRemoteCtrlParamBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.generalequipremotectrloutsdconnect.GeneralEquipRemoteCtrlReqAcceptReplyBO;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.generalequipremotectrloutsdconnect.GeneralEquipRemoteCtrlReqAcceptBC;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.generalequipremotectrloutsdconnect.GeneralEquipRemoteCtrlReqAcceptReqBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 一般設備遠隔制御依頼処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] 2006/5/24 CWK2-0007FC 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 * @author 2006/5/24 伊藤 正顕 CWK2-0007FC 故障対応
 */
public final class GeneralEquipRemoteCtrlReqBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GeneralEquipRemoteCtrlReqBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "一般設備遠隔制御依頼処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(GeneralEquipRemoteCtrlReqBC.class);

    //CWK2-0007FC 追加開始
    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment("GeneralEquipRemoteCtrlReqBC");
    //CWK2-0007FC 追加終了

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public GeneralEquipRemoteCtrlReqBC(BusinessComponentContext context) {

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
        //CWK2-0007FC 削除開始
//        // ユーザＩＤ
//        String userId = commonHeader.getUserId();
        //CWK2-0007FC 削除終了

        // 画面ＩＤ
        String gamenId = commonHeader.getGamenId();

        // 一般設備遠隔制御要求パラメータの取得
        IReqGeneralEquipRemoteCtrlParamBO reqParam =
            (IReqGeneralEquipRemoteCtrlParamBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("***** " + FUNCTION_NAME + "(START) ***** [" + commonHeader.toString() + "]");
        }
        try {
            // コネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // 一般設備遠隔制御要求受付要求電文の生成
            GeneralEquipRemoteCtrlReqAcceptReqBO generalEquipRemoteCtrlReqAcceptReqBO =
                new GeneralEquipRemoteCtrlReqAcceptReqBO(commonHeader);
            generalEquipRemoteCtrlReqAcceptReqBO.setSenderFunctionName(FUNCTION_NAME); // 送信元機能名(共通)
            generalEquipRemoteCtrlReqAcceptReqBO.setHWebFlg(HWebFlgConstants.FLAG_OFF); // 保守Web識別フラグ
            generalEquipRemoteCtrlReqAcceptReqBO.setContlKbn(reqParam.getContlKbn()); // 制御区分
            generalEquipRemoteCtrlReqAcceptReqBO.setSeigyoRelayNo(reqParam.getSeigyoRelayNo()); // 制御・リレー番号
            generalEquipRemoteCtrlReqAcceptReqBO.setYoukyukId(reqParam.getYoukyukId()); // 要求管理ＩＤ
            generalEquipRemoteCtrlReqAcceptReqBO.setCompulActFlg(reqParam.getCompulActFlg()); // 強制実行フラグ
            generalEquipRemoteCtrlReqAcceptReqBO.setDivSbtFlg(DivSbtFlgConstants.INITIAL_VALUE); // デバイス識別フラグ(初期値)
            generalEquipRemoteCtrlReqAcceptReqBO.setGamenId(gamenId); // 画面ＩＤ
            generalEquipRemoteCtrlReqAcceptReqBO.setSotiId(reqParam.getSotiId()); // 監視装置ＩＤ

            //CWK2-0007FC 削除開始
//            // 遠隔制御事前チェック格納クラス生成
//            RemoteCtrlBeforeBO remoteCtrlBeforeBO = new RemoteCtrlBeforeBO();
//            remoteCtrlBeforeBO.setYoukyukId(reqParam.getYoukyukId());
            //CWK2-0007FC 削除終了

            // 装置試験中フラグ
            int sikenFlg = SikenFlgConstants.FLAG_OFF;

            //CWK2-0007FC 修正開始
//            // 遠隔制御事前チェック処理の実行★DAO★
//            RemoteCtrlBeforeDAO remoteCtrlBeforeDAO = new RemoteCtrlBeforeDAO(userId);
//            List remoteCtrlBeforeList = (List) remoteCtrlBeforeDAO.select(conn,
//                            remoteCtrlBeforeBO);
//            if (remoteCtrlBeforeList.size() > 0) {
//
//                if (remoteCtrlBeforeList.contains(new BigDecimal(SikenFlgConstants.FLAG_ON))) {
//                    // 装置試験中フラグに試験中が含まれる場合
//                    // エラー情報をクライアント応答電文へ格納
//                    GeneralEquipRemoteCtrlDialogMsgSetter.setDialogMessage(context,
//                                    GeneralEquipRemoteCtrlDialogMsgSetter.LOCAL_TEST_ERROR,
//                                    ProcessResultConstants.ERROR);
//                    throw new EscapeBusinessComponentException();
//                }
//            } else {
//                // 該当データ無しの場合
//                // エラー情報をクライアント応答電文へ格納
//                GeneralEquipRemoteCtrlDialogMsgSetter.setDialogMessage(context,
//                                GeneralEquipRemoteCtrlDialogMsgSetter.NODATA_ERROR,
//                                ProcessResultConstants.ERROR);
//                throw new EscapeBusinessComponentException();
//            }

            // 遠隔制御事前チェック処理の実行
            boolean checkResult = this.checkRemoteCtrlBefore(conn, reqParam.getSotiId());
            if (checkResult) {
                // チェック結果「true」の場合

                IReplyGeneralEquipRemoteCtrlParamBO replyParam =
                    (IReplyGeneralEquipRemoteCtrlParamBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
                replyParam.setSikenFlg(SikenFlgConstants.FLAG_ON);

                // コンポーネントコンテキストに一般設備遠隔制御応答パラメータをセット
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, replyParam);

                // エラー情報をクライアント応答電文へ格納
                GeneralEquipRemoteCtrlDialogMsgSetter.setDialogMessage(context,
                                GeneralEquipRemoteCtrlDialogMsgSetter.LOCAL_TEST_ERROR,
                                ProcessResultConstants.ERROR);
                throw new EscapeBusinessComponentException();
            }
            //CWK2-0007FC 修正終了

            // コンポーネントコンテキストへ一般設備遠隔制御要求電文をセット
            context.put(GeneralEquipRemoteCtrlReqAcceptReqBO.PARAM_KEY,
                            generalEquipRemoteCtrlReqAcceptReqBO);
            // ログ出力
            if (MHH.isDebug()) {
                MHH.debug("***** 一般設備遠隔制御要求受付要求電文 ***** [" + generalEquipRemoteCtrlReqAcceptReqBO.toString() + "]");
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
                MHH.debug("***** 一般設備遠隔制御要求受付応答電文 ***** [" + generalEquipRemoteCtrlReqAcceptReplyBO.toString() + "]");
            }

            String status = generalEquipRemoteCtrlReqAcceptReplyBO.getStatus();
            if (status.equals(GeneralEquipRemoteCtrlReqAcceptReplyBO.STATUS_NORMAL)) {
                // 結果ステータスが正常の場合
                IReplyGeneralEquipRemoteCtrlParamBO replyParam =
                    (IReplyGeneralEquipRemoteCtrlParamBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
                replyParam.setSikenFlg(sikenFlg);
                replyParam.setEnkseId(generalEquipRemoteCtrlReqAcceptReplyBO.getEnkseId());
                replyParam.setCompulActFlg(IReplyGeneralEquipRemoteCtrlParamBO.COMPULACTFLAG_NORMAL);
                // コンポーネントコンテキストに一般設備遠隔制御応答パラメータをセット
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, replyParam);
            } else if (status.equals(GeneralEquipRemoteCtrlReqAcceptReplyBO.STATUS_COMPULACT)) {
                // 結果ステータスが強制実行の場合
                IReplyGeneralEquipRemoteCtrlParamBO replyParam =
                    (IReplyGeneralEquipRemoteCtrlParamBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
                replyParam.setCompulActFlg(IReplyGeneralEquipRemoteCtrlParamBO.COMPULACTFLAG_COMPUL);
                // コンポーネントコンテキストに一般設備遠隔制御応答パラメータをセット
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, replyParam);

                // 状態区分名称を取得
                String statusKbnNm = MultipurpCodeManager.getMultipurpCode(conn,
                                MultipurpCodeManager.EQUIPMENT_STATUS,
                                Integer.toString(generalEquipRemoteCtrlReqAcceptReplyBO.getStatusKbn()),
                                MultipurpCodeManager.CODE_PROP_NM);

                // エラー情報をクライアント応答電文へ格納
                GeneralEquipRemoteCtrlDialogMsgSetter.setDialogMessage(context,
                                GeneralEquipRemoteCtrlDialogMsgSetter.COMPUL_ACT_CONFIRM,
                                new String[]{statusKbnNm},
                                ProcessResultConstants.ERROR);
                throw new EscapeBusinessComponentException();
            }

        } catch (SQLException e) {

            throw new BusinessComponentException(e.getMessage(), e);
        } catch (EscapeBusinessComponentException e) {
            AbstractCsMessage reply = (AbstractCsMessage) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
            String processResult = reply.getProcessResult();
            if (!(ProcessResultConstants.ERROR).equals(processResult)) {
                // エラー情報をクライアント応答電文へ格納
                GeneralEquipRemoteCtrlDialogMsgSetter.setDialogMessage(context,
                                GeneralEquipRemoteCtrlDialogMsgSetter.CTRL_EXECUTE_ERROR,
                                ProcessResultConstants.ERROR);
            }

            throw e;
        } finally {

            // ログ出力
            if (MHH.isDebug()) {
                AbstractCsMessage reply = (AbstractCsMessage) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
                MHH.debug("***** " + FUNCTION_NAME + "(END) ***** [" + reply.toString() + "]");
            }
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
 * $Log: GeneralEquipRemoteCtrlReqBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

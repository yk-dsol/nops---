package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.generalequipremotectrl;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.HashMap;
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
import jp.co.ntt_f.ops.common.constants.HWebFlgConstants;
import jp.co.ntt_f.ops.common.constants.IraiStsCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.AbstractGeneralEquipRemoteCtrlReqMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.GeneralEquipRemoteCtrlDialogMsgSetter;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.IReplyRemoteCtrlEndParamBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.IReqRemoteCtrlEndParamBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.remotectrlsetupoutsdconnect.RemoteCtrlEndReqBC;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.remotectrlsetupoutsdconnect.RemoteCtrlSetupEndReqBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 一般設備遠隔制御終了処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public final class GeneralEquipRemoteCtrlEndReqBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GeneralEquipRemoteCtrlEndReqBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "一般設備遠隔制御終了処理";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment("GeneralEquipRemoteCtrlEndReqBC");

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(GeneralEquipRemoteCtrlEndReqBC.class);


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public GeneralEquipRemoteCtrlEndReqBC(BusinessComponentContext context) {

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

        // 遠隔制御終了要求パラメータの取得
        IReqRemoteCtrlEndParamBO reqParam = (IReqRemoteCtrlEndParamBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // 再処理フラグの取得
        int reProcFlg = reqParam.getReProcFlg();
        // 要求管理ＩＤの取得
        long youkyukId = reqParam.getYoukyukId();
        // 遠隔制御設定ＩＤの取得
        long enkseId = reqParam.getEnkseId();

        // 遠隔制御終了応答パラメータの取得
        IReplyRemoteCtrlEndParamBO replyParam =
            (IReplyRemoteCtrlEndParamBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
        // 制御依頼グループＩＤ
        long seigyoGid = NullValueConstants.LONG_NULL;

        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("***** " + FUNCTION_NAME + "(START) ***** [" + commonHeader.toString() + "]");
        }

        try {
            // コネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            if (reProcFlg == IReqRemoteCtrlEndParamBO.REPROCFLG_FIRST) {
                // 再処理フラグが１回目の場合

                // 制御依頼情報残チェック処理の実行
                List list = this.ctrlReqInfoRemainder(conn, youkyukId);
                int count = list.size(); // 制御依頼グループID件数
                if (count > 0) {
                    // 制御依頼グループＩＤを設定
                    seigyoGid = ((BigDecimal)((HashMap)list.get(0)).get("A_SEIGYO_GID")).longValue();
                    replyParam.setSeigyoGid(seigyoGid);
                    // 閉じる確認フラグを設定
                    replyParam.setCloseFlg(IReplyRemoteCtrlEndParamBO.CLOSEFLG_ON);

                    // コンポーネントコンテキストに一般設備遠隔制御応答パラメータをセット
                    context.put(ICsMessage.RESPONSE_MESSAGE_KEY, replyParam);

                    // エラー情報をクライアント応答電文へ格納
                    GeneralEquipRemoteCtrlDialogMsgSetter.setDialogMessage(
                                    context,
                                    GeneralEquipRemoteCtrlDialogMsgSetter.INFO_REMAIN_ERROR,
                                    null,
                                    ProcessResultConstants.ERROR);
                    throw new EscapeBusinessComponentException();
                } else {
                    // 該当データ無しの場合
                    reProcFlg = IReqRemoteCtrlEndParamBO.REPROCFLG_SECOND;
                }
            }

            if (reProcFlg == IReqRemoteCtrlEndParamBO.REPROCFLG_SECOND) {
                // 再処理フラグが２回目の場合

                // 制御依頼グループＩＤの取得
                seigyoGid = reqParam.getSeigyoGid();

                // 制御依頼情報削除の条件格納クラス生成
                CtrlReqInfoDeleteBO ctrlReqInfoDeleteBO = new CtrlReqInfoDeleteBO();
                ctrlReqInfoDeleteBO.setSeigyoGid(seigyoGid);

                // 制御依頼情報削除処理の実行★DAO★
                CtrlReqInfoDeleteDAO ctrlReqInfoDeleteDAO = new CtrlReqInfoDeleteDAO(userId);
                ctrlReqInfoDeleteDAO.delete(conn, ctrlReqInfoDeleteBO);

                // 遠隔制御終了要求電文の生成
                RemoteCtrlSetupEndReqBO remoteCtrlSetupEndReqBO = new RemoteCtrlSetupEndReqBO(
                                commonHeader);
                remoteCtrlSetupEndReqBO.setHWebFlg(HWebFlgConstants.FLAG_OFF); // 保守Web識別フラグ
                remoteCtrlSetupEndReqBO.setEnkseId(enkseId); // 遠隔制御設定ＩＤ
                remoteCtrlSetupEndReqBO.setGamenId(gamenId); // 画面ＩＤ
                context.put(RemoteCtrlSetupEndReqBO.PARAM_KEY, remoteCtrlSetupEndReqBO);

                // ログ出力
                if (MHH.isDebug()) {
                    MHH.debug("***** 遠隔制御終了要求電文 ***** [" + remoteCtrlSetupEndReqBO.toString() + "]");
                }

                // 遠隔制御設定(外部接続)機能 遠隔制御終了要求処理実行
                RemoteCtrlEndReqBC remoteCtrlEndReqBC = new RemoteCtrlEndReqBC(context);
                remoteCtrlEndReqBC.action();
            }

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
     * <p>[概 要] 制御依頼情報残チェック処理（Simple）を実行します。</p>
     * <p>[詳 細] 制御依頼件数を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データベースコネクション
     * @param youkyukId 要求管理ＩＤ
     * @return 制御依頼グループＩＤ
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private List ctrlReqInfoRemainder(DBConnection conn, long youkyukId) throws SQLException {

        // 各Clauseの生成
        SelectClause selClause = new SelectClause();
        WhereClause where = new WhereClause();
        HintClause hintClauseSel = new HintClause();
        // ヒント句設定
        hintClauseSel.setComment(HINT_SEL);

        // 制御依頼グループIDの検索（Simple）
        // 項目
        selClause.column("A_SEIGYO_GID");
        // 検索条件
        where.longColumn("A_YOUKYUK_ID").equal(youkyukId);
        where.intColumn("A_IRAI_STS_CD").equal(IraiStsCdConstants.CONNECTION);

        // 処理実行
        List list = (List) SimpleSQLExecuter.select(conn, "E_SEIGYO_REQ", selClause, where, hintClauseSel);

        return list;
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
 * $Log: GeneralEquipRemoteCtrlEndReqBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

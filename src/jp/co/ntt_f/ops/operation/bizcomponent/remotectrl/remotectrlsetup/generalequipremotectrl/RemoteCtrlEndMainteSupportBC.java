package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.generalequipremotectrl;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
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
import jp.co.ntt_f.ops.common.constants.IraiStsCdConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.remotectrlsetupoutsdconnect.RemoteCtrlEndReqBC;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.remotectrlsetupoutsdconnect.RemoteCtrlSetupEndReqBO;
import jp.co.ntt_f.ops.operation.rmi.remotoctrl.ReqEndRemoteCtrl;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 遠隔制御終了要求（保守支援Webシステム）処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public final class RemoteCtrlEndMainteSupportBC extends
                AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemoteCtrlEndMainteSupportBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "遠隔制御終了要求（保守支援Webシステム）処理";

    /**
     * 実行機能IDです。
     */
    private static final String FUNCTION_ID = "D0104";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment("RemoteCtrlEndMainteSupportBC");

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(RemoteCtrlEndMainteSupportBC.class);


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public RemoteCtrlEndMainteSupportBC(BusinessComponentContext context) {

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
        ReqEndRemoteCtrl req = (ReqEndRemoteCtrl) context.get(IRmiMessage.REQUEST_MESSAGE_KEY);

        try {
            // ユーザＩＤの取得
            String userId = req.getUserId();
            // 要求管理ＩＤの取得
            String youkyukId = req.getYoukyukId();
            // 遠隔制御設定ＩＤの取得
            String enkseId = req.getEnkseId();

            // 制御依頼情報残チェック処理の実行
            List list = this.ctrlReqInfoRemainder(conn, Long.parseLong(youkyukId));
            if (list.size() > 0) {
                // 制御依頼グループＩＤを取得
                BigDecimal seigyoGid = (BigDecimal) ((HashMap) list.get(0)).get("A_SEIGYO_GID");

                // 制御依頼情報削除の条件格納クラス生成
                CtrlReqInfoDeleteBO ctrlReqInfoDeleteBO = new CtrlReqInfoDeleteBO();
                ctrlReqInfoDeleteBO.setSeigyoGid(seigyoGid.longValue());

                // 制御依頼情報削除処理の実行★DAO★
                CtrlReqInfoDeleteDAO ctrlReqInfoDeleteDAO = new CtrlReqInfoDeleteDAO(
                                userId);
                ctrlReqInfoDeleteDAO.delete(conn, ctrlReqInfoDeleteBO);
            }

            // 遠隔制御終了要求電文の生成
            RemoteCtrlSetupEndReqBO remoteCtrlSetupEndReqBO = new RemoteCtrlSetupEndReqBO();
            remoteCtrlSetupEndReqBO.setSenderFunctionId(FUNCTION_ID); // 送信元機能ＩＤ(共通)
            remoteCtrlSetupEndReqBO.setSenderFunctionName(FUNCTION_NAME); // 送信元機能名(共通)
            remoteCtrlSetupEndReqBO.setSenderIpAddress(req.getIpAddress()); // ＩＰアドレス(共通)
            remoteCtrlSetupEndReqBO.setOpcSbtCd(Integer.parseInt(req.getOpcSbtCd())); // 東西OPC識別ＣＤ(共通)
            remoteCtrlSetupEndReqBO.setUserId(userId); // ユーザＩＤ(共通)
            remoteCtrlSetupEndReqBO.setPersonalUserId(userId); // 個人ユーザＩＤ(共通)
            remoteCtrlSetupEndReqBO.setPersonalUserName(req.getUserName()); // ユーザ名称(共通)
            remoteCtrlSetupEndReqBO.setCompanyNm(req.getCompanyNm()); // ユーザ所属会社名(共通)
            remoteCtrlSetupEndReqBO.setBusyoNm(req.getBusyoNm()); // ユーザ所属部署名(共通)
            remoteCtrlSetupEndReqBO.setTermId(req.getSessionId()); // 端末管理ＩＤ(共通)
            remoteCtrlSetupEndReqBO.setHWebFlg(HWebFlgConstants.FLAG_ON); // 保守Web識別フラグ
            remoteCtrlSetupEndReqBO.setEnkseId(Long.parseLong(enkseId)); // 遠隔制御設定ＩＤ
            remoteCtrlSetupEndReqBO.setBootKbn(RemoteCtrlSetupEndReqBO.STARTKBN_HWEB_ACCEPT); // 起動元区分
            remoteCtrlSetupEndReqBO.setReProcFlg(RemoteCtrlSetupEndReqBO.REPROC_FLG_SECOND); // 再処理フラグ
            remoteCtrlSetupEndReqBO.setSessionId(req.getSessionId()); // セッションＩＤ
            remoteCtrlSetupEndReqBO.setGamenId(req.getFrameId()); // 画面ＩＤ

            // コンポーネントコンテキストへ遠隔制御終了要求電文をセット
            context.put(RemoteCtrlSetupEndReqBO.PARAM_KEY, remoteCtrlSetupEndReqBO);

            // 遠隔制御設定(外部接続)機能 遠隔制御終了要求処理実行
            RemoteCtrlEndReqBC remoteCtrlEndReqBC = new RemoteCtrlEndReqBC(context);
            remoteCtrlEndReqBC.action();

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
    private List ctrlReqInfoRemainder(DBConnection conn, long youkyukId)
                    throws SQLException {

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
        List list = (List) SimpleSQLExecuter.select(conn, "E_SEIGYO_REQ", selClause,
                        where, hintClauseSel);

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
 * $Log: RemoteCtrlEndMainteSupportBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

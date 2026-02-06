package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.generalequipremotectrl;

import java.sql.SQLException;
import java.util.Iterator;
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
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdispoutsdconnect.RegIntMeasEndReqBC;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdispoutsdconnect.RegIntMeasDispEndReqMsgBO;
import jp.co.ntt_f.ops.operation.rmi.remotoctrl.ReqEndRemoteCtrl;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 定間隔計測終了（保守支援Webシステム）処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public final class RegIntMeasEndMainteSupportBC extends
                AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasEndMainteSupportBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "定間隔計測終了（保守支援Webシステム）処理";

    /**
     * 実行機能IDです。
     */
    private static final String FUNCTION_ID = "D0104";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment("RegIntMeasEndMainteSupportBC");

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(RegIntMeasEndMainteSupportBC.class);


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public RegIntMeasEndMainteSupportBC(BusinessComponentContext context) {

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
            String userId = req.getUserId(); // ユーザＩＤ
            long youkyukId = Long.parseLong(req.getYoukyukId()); // 要求管理ＩＤ

            // 保守支援Web接続項目の取得（Simple）
            Iterator teikankIt = this.getHwebConnItem(conn, youkyukId);

            if (teikankIt.hasNext()) {
                // 定間隔計測表示終了要求電文を生成
                RegIntMeasDispEndReqMsgBO regIntMeasDispEndReqMsgBO = new RegIntMeasDispEndReqMsgBO();
                regIntMeasDispEndReqMsgBO.setSenderFunctionId(FUNCTION_ID); // 送信元機能ＩＤ(共通)
                regIntMeasDispEndReqMsgBO.setSenderFunctionName(FUNCTION_NAME); // 送信元機能名(共通)
                regIntMeasDispEndReqMsgBO.setTermId(req.getSessionId()); // 端末管理ＩＤ(共通)
                regIntMeasDispEndReqMsgBO.setSenderIpAddress(req.getIpAddress()); // ＩＰアドレス(共通)
                regIntMeasDispEndReqMsgBO.setOpcSbtCd(Integer.parseInt(req.getOpcSbtCd())); // 東西OPC識別ＣＤ(共通)
                regIntMeasDispEndReqMsgBO.setUserId(userId); // ユーザＩＤ(共通)
                regIntMeasDispEndReqMsgBO.setPersonalUserId(req.getUserId()); // 個人ユーザＩＤ(共通)
                regIntMeasDispEndReqMsgBO.setPersonalUserName(req.getUserName()); // ユーザ名称(共通)
                regIntMeasDispEndReqMsgBO.setCompanyNm(req.getCompanyNm()); // ユーザ所属会社名(共通)
                regIntMeasDispEndReqMsgBO.setBusyoNm(req.getBusyoNm()); // ユーザ所属部署名(共通)
                regIntMeasDispEndReqMsgBO.setHwebFlg(HWebFlgConstants.FLAG_ON); // 保守Web識別フラグ
                regIntMeasDispEndReqMsgBO.setSessionId(req.getSessionId()); // セッションＩＤ
                regIntMeasDispEndReqMsgBO.setGamenId(req.getFrameId()); // 画面ＩＤ

                // コンポーネントコンテキストに定間隔計測表示(外部接続)機能宛て要求電文をセット
                context.put(RegIntMeasDispEndReqMsgBO.PARAM_KEY,
                                regIntMeasDispEndReqMsgBO);

                // ログ出力
                if (MHH.isDebug()) {
                    MHH.debug("***** 定間隔計測終了要求電文 *****");
                    MHH.debug(regIntMeasDispEndReqMsgBO.toString());
                }

                // 定間隔計測表示(外部接続)機能 定間隔計測終了要求処理実行
                RegIntMeasEndReqBC regIntMeasEndReqBC = new RegIntMeasEndReqBC(
                                context);
                regIntMeasEndReqBC.action();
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
    private Iterator getHwebConnItem(DBConnection conn, long youkyukId)
                    throws SQLException {

        // 各Clauseの生成
        SelectClause selClause = new SelectClause();
        WhereClause where = new WhereClause();
        HintClause hintClauseSel = new HintClause();
        // ヒント句設定
        hintClauseSel.setComment(HINT_SEL);
        // 項目
        selClause.column("A_TEIKAN_KID");
        // 検索条件
        where.longColumn("A_YOKYUP_ID").equal(youkyukId);
        where.intColumn("A_YOUKYU_SBT").equal(YoukyuSbtConstants.REG_INT_MEASUREMENT);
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
 * $Log: RegIntMeasEndMainteSupportBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

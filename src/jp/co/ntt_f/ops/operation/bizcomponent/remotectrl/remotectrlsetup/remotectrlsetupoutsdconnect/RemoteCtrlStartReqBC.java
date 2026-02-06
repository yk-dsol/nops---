package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.remotectrlsetupoutsdconnect;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Iterator;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
//CWK2-0133FC2 削除開始
//import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
//CWK2-0133FC2 削除終了
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
//CWK2-0133FC2 追加開始
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
//CWK2-0133FC2 追加終了
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.EquipStatManageDistrbBC;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.RemoteCtrlSetupIdExpenReplyBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.RemoteCtrlSetupIdExpenReqBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 遠隔制御設定開始要求処理コンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] 2006/09/12 CWK2-0133FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕 初版
 * @author 2006/09/12 内海 淳 CWK2-0133FC2 対応
 */
public class RemoteCtrlStartReqBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemoteCtrlStartReqBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "遠隔制御設定開始要求処理";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment("RemoteCtrlStartReqBC");

    /**
     * 該当データ無しの場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String NODATA_ERROR = "LZ00108";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(RemoteCtrlStartReqBC.class);


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public RemoteCtrlStartReqBC(BusinessComponentContext context) {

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

        try {
            // 遠隔制御開始要求電文の取得
            RemoteCtrlSetupStartReqBO remoteCtrlSetupStartReqBO =
                (RemoteCtrlSetupStartReqBO) context.get(RemoteCtrlSetupStartReqBO.PARAM_KEY);

            String sotiId = remoteCtrlSetupStartReqBO.getSotiId(); // 監視装置ＩＤ

            // コネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // 遠隔制御設定ＩＤ払出要求電文の生成
            RemoteCtrlSetupIdExpenReqBO remoteCtrlSetupIdExpenReqBO = new RemoteCtrlSetupIdExpenReqBO(
                            remoteCtrlSetupStartReqBO);
            remoteCtrlSetupIdExpenReqBO.setUserId(remoteCtrlSetupStartReqBO.getJissiId()); // 制御用ユーザＩＤ
            remoteCtrlSetupIdExpenReqBO.setYoukyuSbt(YoukyuSbtConstants.REMOTE_CONTROL); // 遠隔制御
            remoteCtrlSetupIdExpenReqBO.setProcSbt(RemoteCtrlSetupIdExpenReqBO.PROCSBT_ENTRY); // 登録
            remoteCtrlSetupIdExpenReqBO.setJissiKaiNm(remoteCtrlSetupStartReqBO.getJissiKaiNm()); // 制御用会社名称
            remoteCtrlSetupIdExpenReqBO.setJissiBunmNm(remoteCtrlSetupStartReqBO.getJissiBunmNm()); // 制御用部署名称
            remoteCtrlSetupIdExpenReqBO.setJissiNm(remoteCtrlSetupStartReqBO.getJissiNm()); // 制御用担当者名
            remoteCtrlSetupIdExpenReqBO.setHwebFlg(remoteCtrlSetupStartReqBO.getHWebFlg()); // 保守Web識別フラグ
            remoteCtrlSetupIdExpenReqBO.setSotiId(sotiId); // 監視装置ＩＤ
            remoteCtrlSetupIdExpenReqBO.setContlKbn(remoteCtrlSetupStartReqBO.getContlKbn()); // 制御区分
            remoteCtrlSetupIdExpenReqBO.setSeigyoRelayNo(remoteCtrlSetupStartReqBO.getSeigyoRelayNo()); // 制御・リレー番号
            remoteCtrlSetupIdExpenReqBO.setSeigyokomoku(remoteCtrlSetupStartReqBO.getSeigyoKomoku()); // 遠隔制御項目
            remoteCtrlSetupIdExpenReqBO.setDivSbtFlg(remoteCtrlSetupStartReqBO.getDivSbtFlg()); // デバイス識別フラグ
            remoteCtrlSetupIdExpenReqBO.setGamenId(remoteCtrlSetupStartReqBO.getGamenId()); // 画面ＩＤ
            remoteCtrlSetupIdExpenReqBO.setSessionId(remoteCtrlSetupStartReqBO.getSessionId()); // セッションＩＤ
            remoteCtrlSetupIdExpenReqBO.setUserkbnNm(remoteCtrlSetupStartReqBO.getTermSbtNm()); // 端末種別名称
            remoteCtrlSetupIdExpenReqBO.setYoukyukId(remoteCtrlSetupStartReqBO.getYoukyukId()); // 要求管理ＩＤ

            context.put(RemoteCtrlSetupIdExpenReqBO.PARAM_KEY,
                            remoteCtrlSetupIdExpenReqBO);

            // ログ出力
            if (MHH.isDebug()) {
                MHH.debug("***** 遠隔制御設定ＩＤ払出要求電文 *****");
                MHH.debug(remoteCtrlSetupIdExpenReqBO.toString());
            }

            // 設備状態管理機能 設備状態管理振分処理へ
            EquipStatManageDistrbBC equipStatManageDistrbBC = new EquipStatManageDistrbBC(
                            context);
            equipStatManageDistrbBC.action();

            // 遠隔制御設定ＩＤ払出応答電文の取得
            RemoteCtrlSetupIdExpenReplyBO remoteCtrlSetupIdExpenReplyBO =
                (RemoteCtrlSetupIdExpenReplyBO) context.get(RemoteCtrlSetupIdExpenReplyBO.PARAM_KEY);

            // ログ出力
            if (MHH.isDebug()) {
                MHH.debug("***** 遠隔制御設定ＩＤ払出応答電文 *****");
                MHH.debug(remoteCtrlSetupIdExpenReplyBO.toString());
            }

            // 遠隔制御開始応答要求電文の生成
            RemoteCtrlSetupStartReplyBO remoteCtrlSetupStartReplyBO = new RemoteCtrlSetupStartReplyBO(
                            remoteCtrlSetupStartReqBO);

            int procResult = remoteCtrlSetupIdExpenReplyBO.getProcResult(); // 処理結果
            long enkseId = remoteCtrlSetupIdExpenReplyBO.getEnkseId(); // 遠隔制御設定ＩＤ
            if (procResult == RemoteCtrlSetupIdExpenReplyBO.PROCRESULT_NORMAL) {
                // 処理結果が正常の場合

                // 要求管理ＩＤの検索（Simple）
                Iterator it = this.searchYoukyukId(conn, enkseId, sotiId);
                long youkyukId = NullValueConstants.LONG_NULL;
                HashMap data = null;
                if (it.hasNext()) {
                    data = (HashMap) it.next();
                    youkyukId = ((BigDecimal) data.get("A_YOUKYUK_ID")).longValue();
                } else {
                    // ０件の場合
                    // ログ出力
                    writeErrorLog(remoteCtrlSetupStartReqBO.getUserId(), new String[] {
                                    "E_REQUEST a",
                                    "a.A_ENKSE_ID = " + enkseId + ",a.A_SOTI_ID = "
                                                    + sotiId});
                    // ログ出力
                    if (MHH.isDebug()) {
                        MHH.debug("***** " + FUNCTION_NAME + "(ERROR) *****");
                    }
                    throw new EscapeBusinessComponentException();
                }
                remoteCtrlSetupStartReplyBO.setStatus(RemoteCtrlSetupStartReplyBO.STATUS_NORMAL); // 正常終了
                remoteCtrlSetupStartReplyBO.setEnkseId(enkseId); // 遠隔制御設定ＩＤ
                remoteCtrlSetupStartReplyBO.setYoukyukId(youkyukId); // 要求管理ＩＤ
                remoteCtrlSetupStartReplyBO.setStatusKbn(procResult); // 状態区分

            } else {
                // 処理結果が異常の場合
                remoteCtrlSetupStartReplyBO.setStatus(RemoteCtrlSetupStartReplyBO.STATUS_ERROR); // 異常終了
                remoteCtrlSetupStartReplyBO.setStatusKbn(procResult); // 状態区分
            }
            // コンポーネントコンテキストへ遠隔制御設定開始応答電文を設定
            context.put(RemoteCtrlSetupStartReplyBO.PARAM_KEY,
                            remoteCtrlSetupStartReplyBO);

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
     * <p>[概 要] 要求管理ＩＤの検索を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param enkseId 遠隔制御設定ＩＤ
     * @param sotiId 監視装置ＩＤ
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private Iterator searchYoukyukId(DBConnection conn, long enkseId, String sotiId)
                    throws SQLException {

        // 各Clauseの生成
        SelectClause selClause = new SelectClause();
        WhereClause where = new WhereClause();
        HintClause hintClauseSel = new HintClause();
        // ヒント句設定
        hintClauseSel.setComment(HINT_SEL);
        // 要求管理ＩＤの検索（Simple）
        // 項目
        selClause.column("A_YOUKYUK_ID");
        // 検索条件
        where.longColumn("A_ENKSE_ID").equal(enkseId);
        where.stringColumn("A_SOTI_ID").equal(sotiId);
        where.intColumn("A_YOUKYU_SBT").equal(YoukyuSbtConstants.REMOTE_CONTROL);
        // 処理実行
        Iterator it = SimpleSQLExecuter.select(conn, "E_REQUEST", selClause, where,
                        hintClauseSel).iterator();

        return it;

    }


    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     * @param msgValues 埋め込む文字
     */
    private void writeErrorLog(String userId, String[] msgValues) {

        //CWK2-0133FC2 修正開始
        //ErrorLogHelper logHelper = new ErrorLogHelper();
        WarningLogHelper logHelper = new WarningLogHelper();
        //CWK2-0133FC2 修正終了
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(userId);
        logHelper.setMessageId(NODATA_ERROR);
        logHelper.setMessageValues(msgValues);
        logHelper.writeLog();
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
 * $Log: RemoteCtrlStartReqBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

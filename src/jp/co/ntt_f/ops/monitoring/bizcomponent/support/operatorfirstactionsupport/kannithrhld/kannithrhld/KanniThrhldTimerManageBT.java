package jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.kannithrhld.kannithrhld;

// III-V1-5-1 削除行
//import java.math.BigDecimal;
import java.sql.SQLException;
// III-V1-5-1 削除開始
//import java.util.Iterator;
//import java.util.Map;
// III-V1-5-1 削除終了

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.base.message.timer.ITimeoutMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
// III-V1-5-1 削除開始
//import jp.co.ntt_f.ops.base.util.db.HintClause;
//import jp.co.ntt_f.ops.base.util.db.SelectClause;
//import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
// III-V1-5-1 削除終了
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.common.AbstractOperatorFirstActionBT;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.monitoring.common.message.TimeoutInfoBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 簡易しきい値管理のビジネストランザクションです。</p>
 * <p>[詳 細] 簡易しきい値の逸脱通知や終了通知を行う処理のビジネストランザクションを実装します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2007/12/18 v3_2-35 新規<br>
 *            2017/06/21 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2007,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.7 $</p>
 * @author 2007/12/18 米谷 幸城 初版
 * @author 2017/06/21 陳 ろ III-V1-5-1 変更
 */
public final class KanniThrhldTimerManageBT extends AbstractOperatorFirstActionBT {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KanniThrhldTimerManageBT.java,v 1.7 2017/06/28 01:45:47 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = FunctionConstants.KANNI_THRHLD_TIMER_MANAGE_NM;

    // III-V1-5-1 削除開始
    ///**
     //* SimpleSQLExecuterで実行するSQLのヒント句です。
     //*/
    //private static final String HINT = DBUtil.createSelHintComment("KanniThrhldTimerManageBT");

    ///**
     //* SimpleSQLExecuterで実行するSQLのアクセスパスです。
     //*/
    //private static final String ACCESSPATH_EW_OPC = "INDEX(E_EW_OPC E_EW_OPC_P)";

    ///**
     //* 東西OPC状態テーブルのテーブル名です。
     //*/
    //private static final String EW_OPC_TABLE_NAME = "E_EW_OPC";
    // III-V1-5-1 削除終了

    /**
     * システムエラー時のメッセージID
     */
    private static final String SYSTEM_ERROR = "LZ00104";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(KanniThrhldTimerManageBT.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public KanniThrhldTimerManageBT() {
        super(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public KanniThrhldTimerManageBT(BusinessComponentContext context) {
        super(context);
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

    /**
     * <p>[概 要] 業務処理を実行します。</p>
     * <p>[詳 細] データベース接続の取得とビジネスコンポーネントの実行を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/21 III-V1-5-1 変更。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("▼" + FUNCTION_NAME + " 開始▼");
        }
        // 各種変数宣言
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        // III-V1-5-1 変更行
        //DBConnection pConn = null;
        DBConnection conn = null;
        // III-V1-5-1 削除行
        //DBConnection sConn = null; // セカンダリ

        try {
            // III-V1-5-1 変更開始
            //// プライマリのＤＢコネクションを元に簡易しきい値管理BC処理を実行します。
            //// データベース接続機能からプライマリのＤＢコネクションを取得し、
            //// コンテキストに設定します。
            //pConn = dscProxy.getPrimaryDBConnection();
            //if (pConn == null) {
                //// データベース接続の取得に失敗した場合はログを出力します。
                //writeFatalErrorLog(CONNECTION_TIMEOUT_ERROR);
                //throw new EscapeBusinessComponentException();
            //}

            //// プライマリDBコネクション、東西OPC識別CDをコンテキストに設定し、簡易しきい値管理BCを呼び出します。
            //context.put(DB_CONNECTION_KEY, pConn);
            
            // 簡易しきい値管理BC処理を実行します。
            // タイムアウト電文から東西OPC識別CDを取得し、
            // 東西OPC識別CDを元にDBコネクションを取得します。
            TimeoutInfoBO timeoutMsg = (TimeoutInfoBO)context.get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);
            int opcSbtCd = timeoutMsg.getOpcSbtCd();
            conn = dscProxy.getDBConnection(opcSbtCd);

            if (conn == null) {
                // データベース接続の取得に失敗した場合はログを出力します。
                writeFatalErrorLog(CONNECTION_TIMEOUT_ERROR);
                throw new EscapeBusinessComponentException();
            }

            // DBコネクション、東西OPC識別CDをコンテキストに設定し、簡易しきい値管理BCを呼び出します。
            context.put(DB_CONNECTION_KEY, conn);
            // III-V1-5-1 変更終了
            // III-V1-5-1 削除行
            //context.put(IBusinessComponent.OPC_SBT_CD_KEY, new Integer(dscProxy.getPrimaryOpcSbtCd()));
            context.put(IBusinessComponent.OPC_SBT_CD_KEY, new Integer(opcSbtCd));
            IBusinessComponent pBC = new KanniThrhldTimerManageBC(context);
            pBC.action();

            // III-V1-5-1 変更行
            // 処理が正常終了した場合、コミット
            //pConn.commit();
            conn.commit();

            // III-V1-5-1 削除開始
            //// 激甚状態を取得し激甚運用中の場合、セカンダリＤＢコネクションを元に
            //// 再度簡易しきい値管理BC処理を実行します。
            //// ヒント句を設定します。
            //HintClause hint = new HintClause();
            //hint.clear();
            //hint.setAccessPath(ACCESSPATH_EW_OPC);
            //hint.setComment(HINT);

            //// SELECT項目を設定します。
            //SelectClause select = new SelectClause();
            //select.clear();
            //select.column("A_GEKIJIN_FLG");

            //// SQLを実行し、激甚状態を取得します。
            //Iterator resultIt =
                //SimpleSQLExecuter.select(pConn, EW_OPC_TABLE_NAME, select, hint).iterator();
            //if (resultIt.hasNext()) {
                //// 1件目の激甚状態フラグを取得し、激甚運用中かどうかを判定する
                //BigDecimal resultGekijinFlg = (BigDecimal)((Map)resultIt.next()).get("A_GEKIJIN_FLG");
                //int gekijinFlg = resultGekijinFlg.intValue();
                //if (gekijinFlg == GekijinFlgConstants.SEVERE_OPERATION) {

                    //// 激甚運用中の場合、セカンダリDBコネクションを取得し、
                    //// 再度簡易しきい値管理BC処理を実行する。
                    //sConn = dscProxy.getSecondaryDBConnection();
                    //if (sConn == null) {
                        //// データベース接続の取得に失敗した場合はログを出力します。
                        //writeFatalErrorLog(CONNECTION_TIMEOUT_ERROR);
                        //throw new EscapeBusinessComponentException();
                    //}

                    //// セカンダリDBコネクション、東西OPC識別CDをコンテキストに設定し、
                    //// 簡易しきい値管理BCを呼び出します。
                    //context.put(DB_CONNECTION_KEY, sConn);
                    //context.put(IBusinessComponent.OPC_SBT_CD_KEY,
                            //new Integer(dscProxy.getSecondaryOpcSbtCd()));
                    //IBusinessComponent sBC = new KanniThrhldTimerManageBC(context);
                    //sBC.action();

                    //// 処理が正常終了した場合、コミット
                    //sConn.commit();
                //}
            //} else {
                //// 東西OPC状態テーブルにデータ未登録の場合、LZ00104(予期せぬエラー)
                //writeFatalErrorLog(SYSTEM_ERROR);
                //throw new EscapeBusinessComponentException();
            //}
            // III-V1-5-1 削除終了
            // III-V1-5-1 追加開始
            if (MHH.isDebug()) {
                MHH.debug("▼" + FUNCTION_NAME + " 終了▼");
            }
            // III-V1-5-1 追加終了
        } catch (SQLException ex) {
            // III-V1-5-1 変更行
            // トランザクションをロールバックします。
            //rollbackDBConnectionWng(pConn);
            rollbackDBConnectionWng(conn);
            // III-V1-5-1 削除行
            //rollbackDBConnectionWng(sConn);

            // LZ00101メッセージを警告レベルで出力します。
            writeWarningLog(DB_ACCESS_ERROR, new String[]{ex.getSQLState()}, ex);

            throw new BusinessComponentException(ex.getMessage(), ex);

        } catch (BusinessComponentException ex) {
            // III-V1-5-1 変更行
            // トランザクションをロールバックします。
            //rollbackDBConnectionWng(pConn);
            rollbackDBConnectionWng(conn);
            // III-V1-5-1 削除行
            //rollbackDBConnectionWng(sConn);

            // LZ00104メッセージをエラーレベルで出力します。
            writeErrorLog(SYSTEM_ERROR, ex);

            throw ex;

        } catch (EscapeBusinessComponentException ex) {
            // III-V1-5-1 変更行
            // トランザクションをロールバックします。
            //rollbackDBConnectionWng(pConn);
            rollbackDBConnectionWng(conn);
            // III-V1-5-1 削除行
            //rollbackDBConnectionWng(sConn);

            throw ex;

        } finally {
            // III-V1-5-1 変更行
            // DBコネクションをクローズ
            //closeDBConnection(pConn);
            closeDBConnection(conn);
            // III-V1-5-1 削除行
            //closeDBConnection(sConn);
        }
    }
}

/*
 * $Log: KanniThrhldTimerManageBT.java,v $
 * Revision 1.7  2017/06/28 01:45:47  chin
 * III-V1-5-1 変更 CDレビュー反映（debuglog追加）
 *
 */

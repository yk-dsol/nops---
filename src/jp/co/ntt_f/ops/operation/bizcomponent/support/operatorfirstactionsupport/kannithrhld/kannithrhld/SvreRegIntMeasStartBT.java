package jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.kannithrhld.kannithrhld;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
// III-V1-5-1 追加開始
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
// III-V1-5-1 追加終了
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.support.common.operatorfirstactionsupport.AbstractOperatorFirstActionBT;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] サイト切替切戻時定間隔計測開始のビジネストランザクションです。</p>
 * <p>[詳 細] サイト切替切戻時に、簡易しきい値監視設備の定間隔計測開始要求を行う</p>
 * <p>        ビジネストランザクションを実装します。東西両方分実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2007/12/28 v3_2-35 新規</p>
 * <p>[履 歴] 2017/07/24 2017/05/26 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2007,2016 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 2007/12/28 米谷 幸城 初版
 * @author 2017/07/24 飯島 健一 III-V1-5-1 変更
 */
public final class SvreRegIntMeasStartBT extends AbstractOperatorFirstActionBT {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SvreRegIntMeasStartBT.java,v 1.3 2017/07/25 04:22:14 k-iijima Exp $";

    /**
     * 実行機能名です。
     */
    // III-V1-5-1 修正行
    //private static final String FUNCTION_NAME = "激甚時定間隔計測開始機能";
    private static final String FUNCTION_NAME = "サイト切替切戻時定間隔計測開始機能";

    // III-V1-5-1 削除開始
    ///**
    // * システムイベント設定ファイルのパラメータ：激甚イベントフラグのパラメータ名です。
    // */
    //static final String SVRE_EVENT_FLG = "SVRE_EVENT_FLG";
    //
    ///**
    // * 激甚切戻イベント時の激甚イベントフラグのパラメータ設定値です。
    // */
    //static final String SVRE_EVENT_KIRIMODOSI = "90";
    //
    ///**
    // * 激甚切替イベント時の激甚イベントフラグのパラメータ設定値です。
    // */
    //static final String SVRE_EVENT_KIRIKAE = "1";
    // III-V1-5-1 削除終了

    /**
     * パラメータ不正時のメッセージID
     */
    private static final String PARAMETER_ERROR = "LZ00111";

    /**
     * システムエラー時のメッセージID
     */
    private static final String SYSTEM_ERROR = "LZ00104";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SvreRegIntMeasStartBT.class);

    // III-V1-5-1 追加開始
    /**
     * 東のコミット済みフラグ
     */
    private boolean eBlnCommitted = false;

    /**
     * 西のコミット済みフラグ
     */
    private boolean wBlnCommitted = false;
    // III-V1-5-1 追加終了

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SvreRegIntMeasStartBT() {
        super(null);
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
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("▼" + FUNCTION_NAME + " 開始▼");
        }

        // III-V1-5-1 追加開始
        // DB障害によるリトライ時の場合
        if (dbProblemRetryFlg) {
            if (eBlnCommitted && wBlnCommitted) {
                ErrorLogHelper logHelper = new ErrorLogHelper();
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setMessageId("LA00014");
                logHelper.writeLog();
                throw new EscapeBusinessComponentException();
            }
            InformationLogHelper logHelper = new InformationLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setMessageId("LA00013");
            logHelper.writeLog();
        }
        // III-V1-5-1 追加終了

        // データソースコントローラの生成
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();

        // III-V1-5-1 削除開始
        //// コンテキストから激甚イベントフラグを取得します。
        //String svreEventFlg = (String)context.get(SVRE_EVENT_FLG);
        //if (MHH.isDebug()) {
        //    MHH.debug(" 激甚イベントフラグ=" + svreEventFlg);
        //}
        //
        //// 激甚イベントフラグが1(切替イベント)の場合、セカンダリOPC識別を取得します。
        //int opcSbtCd;
        //if (svreEventFlg != null && svreEventFlg.equals(SVRE_EVENT_KIRIKAE)) {
        //    opcSbtCd = dscProxy.getSecondaryOpcSbtCd();
        //
        //// 激甚イベントフラグが90(切戻イベント)の場合、プライマリOPC識別を取得します。
        //} else if (svreEventFlg != null && svreEventFlg.equals(SVRE_EVENT_KIRIMODOSI)) {
        //    opcSbtCd = dscProxy.getPrimaryOpcSbtCd();
        //
        //// パラメータ設定が不正な場合
        //} else {
        //    writeErrorLog(PARAMETER_ERROR, new String[] {SVRE_EVENT_FLG, svreEventFlg});
        //    throw new EscapeBusinessComponentException();
        //}
        // III-V1-5-1 削除終了

        DBConnection conn = null;
        try {
            // III-V1-5-1 追加開始
            if (!eBlnCommitted) {
                MHH.debug("東側の処理を実行します。");
                // III-V1-5-1 追加終了
                // III-V1-5-1 修正行
                // プライマリDBコネクション（東）を取得
                //conn = dscProxy.getDBConnection(opcSbtCd);
                conn = dscProxy.getPrimaryDBConnection();
                if (conn == null) {
                    // データベース接続の取得に失敗した場合はログを出力します。
                    writeFatalErrorLog(CONNECTION_TIMEOUT_ERROR);
                    throw new EscapeBusinessComponentException();
                }
                // コネクションをコンテキストに設定
                context.put(DB_CONNECTION_KEY, conn);
                // OPC識別コードをコンテキストに設定
                // III-V1-5-1 修正行
                //context.put(IBusinessComponent.OPC_SBT_CD_KEY, new Integer(opcSbtCd));
                context.put(IBusinessComponent.OPC_SBT_CD_KEY, new Integer(OpsSbtCdConstants.EAST));
    
                // サイト切替切戻時定間隔計測開始処理を実行する。
                IBusinessComponent bc = new SvreRegIntMeasStartBC(context);
                bc.action();
    
                // 処理が正常終了した場合、コミットし、コミット済みフラグを「コミット済み」に設定する
                conn.commit();
                // III-V1-5-1 追加開始
                eBlnCommitted = true;
                conn.close();
                conn = null;
            }
            if (!wBlnCommitted) {
                MHH.debug("西側の処理を実行します。");
                // セカンダリDBコネクション（西）を取得
                conn = dscProxy.getSecondaryDBConnection();
                if (conn == null) {
                    // データベース接続の取得に失敗した場合はログを出力します。
                    writeFatalErrorLog(CONNECTION_TIMEOUT_ERROR);
                    throw new EscapeBusinessComponentException();
                }
                // コネクションをコンテキストに設定
                context.put(DB_CONNECTION_KEY, conn);
                // OPC識別コードをコンテキストに設定
                context.put(IBusinessComponent.OPC_SBT_CD_KEY, new Integer(OpsSbtCdConstants.WEST));
    
                // サイト切替切戻時定間隔計測開始処理を実行する。
                IBusinessComponent bc = new SvreRegIntMeasStartBC(context);
                bc.action();
    
                // 処理が正常終了した場合、コミットしコミット済みフラグを「コミット済み」に設定する
                conn.commit();
                wBlnCommitted = true;
                conn.close();
                conn = null;
            }
            // III-V1-5-1 追加終了
        } catch (SQLException ex) {

            // トランザクションをロールバックします。
            rollbackDBConnectionWng(conn);

            // LZ00101メッセージを警告レベルで出力します。
            writeWarningLog(DB_ACCESS_ERROR, new String[]{ex.getSQLState()});

            throw new BusinessComponentException(ex.getMessage(), ex);
        } catch (BusinessComponentException ex) {

            // トランザクションをロールバックします。
            rollbackDBConnectionWng(conn);

            // LZ00104メッセージをエラーレベルで出力します。
            writeErrorLog(SYSTEM_ERROR);

            throw ex;
        } catch (EscapeBusinessComponentException ex) {

            // トランザクションをロールバックします。
            rollbackDBConnectionWng(conn);

            throw ex;
        } finally {

            // コネクションのクローズを行う。
            closeDBConnection(conn);
        }
    }
}

/*
 * $Log: SvreRegIntMeasStartBT.java,v $
 * Revision 1.3  2017/07/25 04:22:14  k-iijima
 * III-V1-5-1コーディング コメント反映
 *
 */

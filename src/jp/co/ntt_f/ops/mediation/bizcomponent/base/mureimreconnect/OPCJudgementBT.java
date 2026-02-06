package jp.co.ntt_f.ops.mediation.bizcomponent.base.mureimreconnect;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.db.IDataSourceController;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.mediation.base.services.eis.mure.MureCommonInfo;

/**
 * <p>[概 要] 東西 OPC 判定処理です。</p>
 * <p>[詳 細] doMain メソッドのメソッド説明を参照して下さい。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class OPCJudgementBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OPCJudgementBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "東西OPC判定処理";

    /**
     * リトライポイントです。
     */
    private int retryPoint = 0;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OPCJudgementBT() {
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public OPCJudgementBT(BusinessComponentContext context) {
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
     * <p>[概 要] 東西 OPC 判定処理を実行します。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>MURE/IMRE が東西どちらの OPC で管理されているのかを判定します。</li>
     * <li>判定そのものは MURE/IMRE の IP アドレスをキーにセンタ接続装置テーブルを
     *     検索し、レコードが存在するかどうかで行います。</li>
     * <li>検索対象のセンタ接続装置テーブルのスキーマについては、プライマリ
     *     データソースのスキーマ、セカンダリデータソースのスキーマの順で試行します。
     *     なお、レコードを取得できた場合はその時点で試行を打ち切ります。</li>
     * <li>最終的にレコードを取得できたデータソースに関連付けられている東西 OPC
     *     識別 CD を採用します。なお、レコードを取得できなかった場合はプライマリ
     *     データソースに関連付けられている東西 OPC 識別 CD を採用します。</li>
     * <li>この処理で取得したセンタ接続装置 ID と東西 OPC 識別 CD については
     *     コンテキストに設定されている MURE/IMRE 共通情報に保存します。</li>
     * </ol>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中止する場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException
    {

        MureCommonInfo mureInfo
            = (MureCommonInfo)context.get(MureCommonInfo.BINDING_KEY);

        if (retryPoint == 0) {
            getCenterConnectEquipInfo(true, context);

            if (mureInfo.isManaged()) {
                return;
            }
        }

        if (!dbProblemRetryFlg) {
            // 後続の処理でデータベースアクセスエラーが発生してトランザクションが
            // 再試行された場合に前述の処理はスキップするように内部状態を更新する
            retryPoint = 1;
        }

        getCenterConnectEquipInfo(false, context);

        if (!mureInfo.isManaged()) {
            IDataSourceController dsc = DataSourceControllerProxy.getInstance();
            mureInfo.setOpcSbtCd(dsc.getPrimaryOpcSbtCd());
        }

    }

    /**
     * <p>[概 要] センタ接続装置情報を取得します。</p>
     * <p>[詳 細] センタ接続装置情報取得処理を実行します。使用するデータソースに
     *            ついては引数から決定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param usesPrimaryDataSource プライマリデータソースを使用するなら true、そうでなければ false
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中止する場合
     */
    private void getCenterConnectEquipInfo(
        boolean usesPrimaryDataSource,
        BusinessComponentContext context
    )   throws BusinessComponentException, EscapeBusinessComponentException
    {

        IDataSourceController dsc = DataSourceControllerProxy.getInstance();
        DBConnection conn = null;

        try {
            if (usesPrimaryDataSource) {
                conn = dsc.getPrimaryDBConnection();
            } else {
                conn = dsc.getSecondaryDBConnection();
            }
        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        } catch (IllegalStateException isEx) {
            if (usesPrimaryDataSource) {
                throw new BusinessComponentException(isEx.getMessage(), isEx);
            } else {
                return;
            }
        }

        if (conn == null) {
            writeFatalErrorLog();
            throw new EscapeBusinessComponentException();
        }

        context.put(DB_CONNECTION_KEY, conn);

        IBusinessComponent bc = new CenterConnectEquipInfoGetBC(context);

        try {
            bc.action();
            conn.commit();
        } catch (SQLException sqlEx) {
            try {
                conn.rollback();
            } catch (SQLException rbEx) {
                throw new BusinessComponentException(rbEx.getMessage(), rbEx);
            }
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        } catch (BusinessComponentException bizEx) {
            try {
                conn.rollback();
            } catch (SQLException rbEx) {
                throw new BusinessComponentException(rbEx.getMessage(), rbEx);
            }
            throw bizEx;
        } catch (EscapeBusinessComponentException escEx) {
            try {
                conn.rollback();
            } catch (SQLException rbEx) {
                throw new EscapeBusinessComponentException();
            }
            throw escEx;
        } finally {
            try {
                conn.close();
            } catch (SQLException closeEx) {
                writeWarningLog(closeEx);
            }
        }

        MureCommonInfo info = (MureCommonInfo)context.get(MureCommonInfo.BINDING_KEY);

        // センタ接続装置情報を取得できた場合は現在のデータソースに関連付けられている
        // 東西 OPC 識別 CD を取得し、MURE/IMRE 共通情報に設定する
        if (info.isManaged()) {
            if (usesPrimaryDataSource) {
                info.setOpcSbtCd(dsc.getPrimaryOpcSbtCd());
            } else {
                info.setOpcSbtCd(dsc.getSecondaryOpcSbtCd());
            }
        }

    }

    /**
     * <p>[概 要] システム異常ログを出力します。</p>
     * <p>[詳 細] データベースコネクションを取得できなかった場合のシステム異常ログを
     *            出力します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void writeFatalErrorLog() {

        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setMessageId("LZ00112");
        logHelper.writeLog();

    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] データベースコネクションのクローズに失敗した場合の警告ログを
     *            出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sqlEx データベースコネクションのクローズ時に発生した例外
     */
    private void writeWarningLog(SQLException sqlEx) {

        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setMessageId("LZ00110");
        logHelper.setException(sqlEx);
        logHelper.writeLog();

    }

}

/*
 * $Log: OPCJudgementBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

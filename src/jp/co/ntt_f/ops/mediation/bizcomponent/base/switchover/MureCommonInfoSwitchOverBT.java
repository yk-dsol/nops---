package jp.co.ntt_f.ops.mediation.bizcomponent.base.switchover;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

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
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.mediation.base.services.eis.measurement.MeasurementStationedPathManager;
import jp.co.ntt_f.ops.mediation.base.services.eis.monitoring.MonitoringStationedPathManager;
import jp.co.ntt_f.ops.mediation.base.services.eis.mure.MureCommonInfo;
import jp.co.ntt_f.ops.mediation.base.services.eis.mure.MureCommonInfoHolder;

/**
 * <p>[概 要] MURE/IMRE 共通情報引継処理です。</p>
 * <p>[詳 細] コンテキストの設定内容に基づいて、障害サーバが収容していた全ての
 *            センタ接続装置の MURE/IMRE 共通情報を新たに生成してキャッシュします。
 *            このビジネスコンポーネントが依存するコンテキストの設定内容については
 *            以下を参照して下さい。</p>
 * <b>このビジネスコンポーネントが依存するコンテキストの設定内容</b>
 * <table border="1" width="95%">
 *     <tr>
 *         <th width="40%">キー</th>
 *         <th width="15%">値の型</th>
 *         <th>値の説明</th>
 *     </tr>
 *     <tr>
 *         <td>IBusinessComponent.HOST_ADDRESS_KEY</td>
 *         <td>String</td>
 *         <td>障害サーバの IP アドレス</td>
 *     </tr>
 *     <tr>
 *         <td>IBusinessComponent.GEKIJIN_FLG_KEY</td>
 *         <td>Integer</td>
 *         <td>現在の激甚状態</td>
 *     </tr>
 * </table>
 * <p>[備 考] 激甚運用中は激甚センタが収容している被災センタ側のセンタ接続装置も
 *            引継対象とします。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class MureCommonInfoSwitchOverBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MureCommonInfoSwitchOverBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "MURE/IMRE共通情報引継処理";

    /**
     * リトライポイントです。
     */
    private int retryPoint = 0;

    /**
     * 引継対象となる MURE/IMRE 共通情報のリストです。
     */
    private List mureInfoList = new ArrayList();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MureCommonInfoSwitchOverBT() {
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public MureCommonInfoSwitchOverBT(BusinessComponentContext context) {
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
     * <p>[概 要] MURE/IMRE 共通情報引継処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中止する場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException
    {

        String hostAddress = (String)context.get(HOST_ADDRESS_KEY);

        IDataSourceController dsc = DataSourceControllerProxy.getInstance();
        int primaryOpcSbtCd = dsc.getPrimaryOpcSbtCd();
        int secondaryOpcSbtCd = dsc.getSecondaryOpcSbtCd();

        if (retryPoint == 0) {
            // 障害サーバで収容していたセンタ接続装置のうち、激甚センタ側で
            // 管理されているセンタ接続装置について MURE/IMRE 共通情報を生成する
            createMureCommonInfo(primaryOpcSbtCd, hostAddress);
        }

        if (!dbProblemRetryFlg) {
            // 後続の処理でデータベースアクセスエラーが発生してトランザクションが
            // 再試行された場合に前述の処理はスキップするように内部状態を更新する
            retryPoint = 1;
        }

        Integer gekijinFlg = (Integer)context.get(GEKIJIN_FLG_KEY);

        // 激甚運用中の場合のみ、障害サーバで収容していたセンタ接続装置のうち、
        // 被災センタ側で管理されているセンタ接続装置について MURE/IMRE 共通情報を
        // 生成する
        if (gekijinFlg.intValue() == GekijinFlgConstants.SEVERE_OPERATION) {
            createMureCommonInfo(secondaryOpcSbtCd, hostAddress);
        }

        MureCommonInfoHolder holder = MureCommonInfoHolder.getInstance();
        int size = mureInfoList.size();

        // この処理で生成した全ての MURE/IMRE 共通情報をキャッシュする
        for (int i = 0; i < size; i++) {
            MureCommonInfo mureInfo = (MureCommonInfo)mureInfoList.get(i);
            holder.put(mureInfo);
        }

    }

    /**
     * <p>[概 要] 障害サーバで収容していたセンタ接続装置について MURE/IMRE 共通情報を
     *            生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param opcSbtCd 東西 OPC 識別 CD
     * @param hostAddress 障害サーバの IP アドレス
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中止する場合
     */
    private void createMureCommonInfo(int opcSbtCd, String hostAddress)
        throws BusinessComponentException, EscapeBusinessComponentException
    {

        // 障害サーバで収容していたセンタ接続装置を取得する
        List list = getCenterConnectEquip(opcSbtCd, hostAddress);
        int size = list.size();

        MureCommonInfoHolder holder = MureCommonInfoHolder.getInstance();

        MonitoringStationedPathManager monitoringManager
            = MonitoringStationedPathManager.getInstance();

        MeasurementStationedPathManager measurementManager
            = MeasurementStationedPathManager.getInstance();

        String ipAddress = null;
        String centerDivId = null;
        String monitoringClientId = null;
        String measurementClientId = null;

        // 取得したセンタ接続装置全てについて MURE/IMRE 共通情報を生成する
        for (int i = 0; i < size; i++) {
            CenterConnectEquipGetBO bo = (CenterConnectEquipGetBO)list.get(i);

            ipAddress = bo.getIpAddress();
            centerDivId = bo.getCenterDivId();
            monitoringClientId = null;
            measurementClientId = null;

            MureCommonInfo oldMureInfo = holder.get(ipAddress);

            if (oldMureInfo != null) {
                // 一度でも MURE/IMRE 共通情報がキャッシュされている場合は
                // 最初に取得した常駐パスクライアント ID を引き継ぐ
                monitoringClientId = oldMureInfo.getMonitoringClientId();
                measurementClientId = oldMureInfo.getMeasurementClientId();
            } else {
                // まだ MURE/IMRE 共通情報がキャッシュされていない場合は
                // 常駐パスクライアント ID を新たに取得する
                monitoringClientId = monitoringManager.nextClientId();
                measurementClientId = measurementManager.nextClientId();
            }

            MureCommonInfo mureInfo = new MureCommonInfo();
            mureInfo.setIpAddress(ipAddress);
            mureInfo.setCenterDivId(centerDivId);
            mureInfo.setOpcSbtCd(opcSbtCd);
            mureInfo.setMonitoringClientId(monitoringClientId);
            mureInfo.setMeasurementClientId(measurementClientId);

            // 生成した MURE/IMRE 共通情報をリストへ保存する
            mureInfoList.add(mureInfo);
        }

    }

    /**
     * <p>[概 要] センタ接続装置取得処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param opcSbtCd 東西 OPC 識別 CD
     * @param hostAddress 障害サーバの IP アドレス
     * @return センタ接続装置取得処理のビジネスオブジェクトを格納したリスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中止する場合
     */
    private List getCenterConnectEquip(int opcSbtCd, String hostAddress)
        throws BusinessComponentException, EscapeBusinessComponentException
    {

        IDataSourceController dsc = DataSourceControllerProxy.getInstance();
        DBConnection conn = null;
        List list = null;

        try {
            conn = dsc.getDBConnection(opcSbtCd);

            if (conn == null) {
                FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setMessageId("LZ00112");
                logHelper.writeLog();
                throw new EscapeBusinessComponentException();
            }

            BusinessComponentContext context = new BusinessComponentContext();
            context.put(DB_CONNECTION_KEY, conn);
            context.put(HOST_ADDRESS_KEY, hostAddress);

            IBusinessComponent bc = new CenterConnectEquipGetBC(context);
            bc.action();

            list = (List)context.get(CenterConnectEquipGetBO.MAPPING_KEY);

            conn.commit();
        } catch (SQLException sqlEx) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rbEx) {
                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                }
            }
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        } catch (BusinessComponentException bizEx) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rbEx) {
                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                }
            }
            throw bizEx;
        } catch (EscapeBusinessComponentException escEx) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rbEx) {
                    throw new EscapeBusinessComponentException();
                }
            }
            throw escEx;
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException closeEx) {
                    writeWarningLog(closeEx);
                }
            }
        }

        return list;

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
 * $Log: MureCommonInfoSwitchOverBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

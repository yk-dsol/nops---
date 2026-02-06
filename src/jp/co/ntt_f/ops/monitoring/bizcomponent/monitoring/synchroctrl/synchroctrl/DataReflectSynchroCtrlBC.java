package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.synchroctrl.synchroctrl;

import java.sql.SQLException;
import java.util.Collection;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSaFlgConstants;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.common.constants.DataSasbtCdConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] データ反映処理同期制御処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西田 淳
 */
public final class DataReflectSynchroCtrlBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DataReflectSynchroCtrlBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "データ反映処理同期制御処理";

    /**
     * DB検索結果なしのメッセージIDです。
     */
    private static final String NO_DB = "LZ00108";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(DataReflectSynchroCtrlBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public DataReflectSynchroCtrlBC(BusinessComponentContext context) {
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

        // コネクションの取得
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // データ作成要求管理テーブル格納電文の取得
        DataSakuseiBO dataSakuseiBO
            = (DataSakuseiBO)context.get(DataSakuseiBO.DATASAKUSEI_MESSAGE_KEY);
        if (MHH.isDebug()) {
            MHH.debug("データ反映処理同期制御処理が受信した電文: " + dataSakuseiBO);
        }

        // 【ロックパフォーマンス測定用】
        String strThisThreadName = null;
        long lngCurrTime = 0;
        if (MHH.isDebug()) {
            strThisThreadName = Thread.currentThread().getName();
            lngCurrTime = System.currentTimeMillis();
            MHH.debug("▲SynchroCtrl開始-3[" + strThisThreadName + "]");
        }

        SynchroCtrlLockGetBO synchroCtrlLockGetBO
            = getSynchroCtrlLockGetBO(conn, dataSakuseiBO);
        if (synchroCtrlLockGetBO == null || synchroCtrlLockGetBO.getBillId() == null) {

            String tableName = "E_SOTI, ES_SOTI";
            String key = "E_SOTI.A_SOTI_ID = " + dataSakuseiBO.getDataSatblId()
                       + ", E_SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
                       + ", ES_SOTI.A_SOTI_ID = " + dataSakuseiBO.getDataSatblId()
                       + ", ES_SOTI.A_DATA_SA_ID = " + dataSakuseiBO.getDataSaId()
                       + ", ES_SOTI.A_DATA_SA_FLG = " + DataSaFlgConstants.INSERT;
            String[] messageValues = new String[]{tableName, key};
            writeErrorLog(NO_DB, messageValues);
            dataSakuseiBO.setErrorNaiyo(MessageHandlerUtil.getMessage(NO_DB, messageValues));
            throw new EscapeBusinessComponentException();
        }

        try {
            SynchroCtrlLockGetDAO synchroCtrlLockGetDAO
                = new SynchroCtrlLockGetDAO(null);
            SynchroCtrlBillLockGetDAO synchroCtrlBillLockGetDAO
                = new SynchroCtrlBillLockGetDAO(null);
            synchroCtrlLockGetDAO.select(conn, synchroCtrlLockGetBO);
            synchroCtrlBillLockGetDAO.select(conn, synchroCtrlLockGetBO);
            if (MHH.isDebug()) {
                MHH.debug("対象ビルＩＤ");
                MHH.debug(synchroCtrlLockGetBO.toString());
            }
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        // 【ロックパフォーマンス測定用】
        if (MHH.isDebug()) {
            MHH.debug("▲SynchroCtrl終了-3[" + strThisThreadName + "] "
                    + (System.currentTimeMillis() - lngCurrTime) + "mSec");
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

    /**
     * <p>[概 要] 同期制御ロック取得情報を返します。</p>
     * <p>[詳 細] 返却される同期制御ロック取得情報には
     *            データ作成要求管理テーブル格納電文の
     *            データ作成識別に応じた適切なビルIDが
     *            設定されています。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクション
     * @param dataSakuseiBO データ作成要求管理テーブル格納電文
     * @return 同期制御ロック取得情報
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private SynchroCtrlLockGetBO getSynchroCtrlLockGetBO(
            DBConnection conn, DataSakuseiBO dataSakuseiBO)
            throws BusinessComponentException {
        // ビルの場合
        if (dataSakuseiBO.getDataSasbtCd() == DataSasbtCdConstants.BILL_EN) {
            SynchroCtrlLockGetBO ret = new SynchroCtrlLockGetBO();
            ret.setBillId(dataSakuseiBO.getDataSatblId());
            return ret;
        } else {
            AbstractSelectDAO dao;
            // ＲＥの場合
            if (dataSakuseiBO.getDataSasbtCd() == DataSasbtCdConstants.RE_EN) {
                dao = new XferBuildingGetDAO(null);
            // ＳＮＭＰの場合
            } else if (dataSakuseiBO.getDataSasbtCd() == DataSasbtCdConstants.SNMP_EN) {
                dao = new SotiBuildingGetDAO(null);
            } else {
                return null;
            }
            try {
                Collection result = dao.select(conn, dataSakuseiBO);
                if (result.iterator().hasNext()) {
                    return (SynchroCtrlLockGetBO)result.iterator().next();
                }
                return null;
            } catch (SQLException e) {
                throw new BusinessComponentException(e.getMessage(), e);
            }
        }
    }
}

/*
 * $Log: DataReflectSynchroCtrlBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
